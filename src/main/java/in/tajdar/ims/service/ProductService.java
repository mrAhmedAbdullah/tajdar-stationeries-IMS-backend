package in.tajdar.ims.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import in.tajdar.ims.dto.productdto.ProductRequest;
import in.tajdar.ims.dto.productdto.ProductResponse;
import in.tajdar.ims.entity.Product;
import in.tajdar.ims.exception.ResourceNotFoundException;
import in.tajdar.ims.mapper.ProductMapper;
import in.tajdar.ims.repo.ProductRepo;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductService {

	private final ProductRepo productRepository;
	private final ProductMapper mapper;

	public List<ProductResponse> getAllProducts() {
		return productRepository.findAll().stream()
				.map(mapper::toResponse)
				.toList();
	}

	@Transactional
	public ProductResponse addProduct(ProductRequest request) {
		if(productRepository.findBySku(request.sku()).isPresent()){
			throw new IllegalArgumentException("SKU already exists");
		}
		Product saved = productRepository.save(mapper.toEntity(request));
		return mapper.toResponse(saved);
	}

	@Transactional
	public ProductResponse updateStock(Long id, int quantityChange) {
		Product product = productRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
		int newQty = product.getQuantity() + quantityChange;
		if (newQty < 0) {
			throw new IllegalArgumentException("Insufficient stock for: " + product.getName());
		}
		product.setQuantity(newQty);
		return mapper.toResponse(productRepository.save(product));
	}

	public List<ProductResponse> getLowStockProducts() {
		return productRepository.findAll().stream().filter(p -> p.getQuantity() <= p.getReorderLevel()).map(mapper::toResponse).toList();
	}

	
	@Transactional
	public boolean deleteProduct(Long id) {
		if(!productRepository.existsById(id)) throw new ResourceNotFoundException("Product Not Found with ID: "+id);
		try {
			productRepository.deleteById(id);
		}catch(RuntimeException ex) {
			return false;
		}
		return true;
	}
}