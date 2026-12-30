package in.tajdar.ims.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import in.tajdar.ims.entity.Product;

public interface ProductRepo extends JpaRepository<Product, Long> {
	Optional<Product> findBySku(String sku);
}
