package in.tajdar.ims.dto.productdto;

import java.math.BigDecimal;

public record ProductResponse(Long id,
        String sku,
        String name,
        String category,
        BigDecimal buyPrice,
        BigDecimal sellPrice,
        Integer quantity,
        Integer reorderLevel,
        boolean lowStock) {

}
