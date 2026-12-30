package in.tajdar.ims.mapper;

import org.springframework.context.annotation.Configuration;

import in.tajdar.ims.dto.productdto.ProductRequest;
import in.tajdar.ims.dto.productdto.ProductResponse;
import in.tajdar.ims.entity.Product;
@Configuration
public class ProductMapper {

    public Product toEntity(ProductRequest req) {
        return Product.builder()
                .sku(req.sku())
                .name(req.name())
                .category(req.category())
                .buyPrice(req.buyPrice())
                .sellPrice(req.sellPrice())
                .quantity(req.quantity())
                .reorderLevel(req.reorderLevel())
                .build();
    }

    public ProductResponse toResponse(Product p) {
        return new ProductResponse(
                p.getId(),
                p.getSku(),
                p.getName(),
                p.getCategory(),
                p.getBuyPrice(),
                p.getSellPrice(),
                p.getQuantity(),
                p.getReorderLevel(),
                p.getQuantity() <= p.getReorderLevel()
        );
    }
}
