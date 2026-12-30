package in.tajdar.ims.dto.productdto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

public record ProductRequest(
	@NotBlank String sku,
    @NotBlank String name,
    @NotBlank String category,
    @NotNull @DecimalMin("0.0") BigDecimal buyPrice,
    @NotNull @DecimalMin("0.0") BigDecimal sellPrice,
    @NotNull @Min(0) Integer quantity,
    @NotNull @Min(0) Integer reorderLevel
){}
