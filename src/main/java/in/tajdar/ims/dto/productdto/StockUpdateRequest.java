package in.tajdar.ims.dto.productdto;

import jakarta.validation.constraints.NotNull;

public record StockUpdateRequest(@NotNull Integer change) {

}
