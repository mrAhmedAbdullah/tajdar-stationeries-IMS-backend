package in.tajdar.ims.rest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import in.tajdar.ims.dto.productdto.ProductRequest;
import in.tajdar.ims.dto.productdto.ProductResponse;
import in.tajdar.ims.entity.Product;
import in.tajdar.ims.service.ProductService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

	private ProductService productService;
	@Autowired
	public ProductController(ProductService productService) {
		this.productService = productService;
	}
	
	@GetMapping
	public List<ProductResponse> getAll(){
		return productService.getAllProducts();
	}
	
	@PostMapping
	public ResponseEntity<ProductResponse> create(@RequestBody ProductRequest request) {
        return ResponseEntity.ok(productService.addProduct(request));
    }
	@GetMapping("/low-stock")
	public List<ProductResponse> lowStock(){
		return productService.getLowStockProducts();
	}
	
	@PatchMapping("/{id}/stock")
    public ResponseEntity<ProductResponse> updateStock(@PathVariable Long id, @RequestParam int change) {
        return ResponseEntity.ok(productService.updateStock(id, change));
    }
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> delete(@PathVariable Long id){
		return 
		productService.deleteProduct(id) ? ResponseEntity.ok("Deleted") : ResponseEntity.status(HttpStatus.NOT_FOUND).body("Not Found");
	}
	
}
