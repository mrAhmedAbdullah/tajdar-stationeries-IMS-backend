package in.tajdar.ims.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import in.tajdar.ims.dto.productdto.ProductResponse;
import in.tajdar.ims.entity.Product;
import in.tajdar.ims.repo.ProductRepo;

@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {
	@Mock
	private ProductRepo repo;
	
	@InjectMocks
	private ProductService service;
	
	@Test
	void updateStock_shouldDecreaseQuantity() {
		Product pen = Product.builder()
				.id(1L).name("Gel Pen").sku("PEN-01")
				.buyPrice(new BigDecimal("5.00")).sellPrice(new BigDecimal("10.00"))
				.category("PEN").quantity(50).reorderLevel(10).build();
		when(repo.findById(1L)).thenReturn(Optional.of(pen));
		when(repo.save(any(Product.class))).thenAnswer(i->i.getArgument(0));
		
		ProductResponse updated = service.updateStock(1L, -15);
		assertEquals(35, updated.quantity());
		verify(repo,times(1)).save(pen);
		
	}
	@Test
    void updateStock_shouldThrowWhenInsufficientStock() {
        Product notebook = Product.builder()
                .id(2L).sku("NB-01").name("A4 Notebook")
                .quantity(5).reorderLevel(10).build();

        when(repo.findById(2L)).thenReturn(Optional.of(notebook));

        assertThrows(IllegalArgumentException.class, () -> service.updateStock(2L, -10));
        verify(repo, never()).save(any());
    }
}
