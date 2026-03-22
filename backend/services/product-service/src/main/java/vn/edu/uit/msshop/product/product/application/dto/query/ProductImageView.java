package vn.edu.uit.msshop.product.product.application.dto.query;
import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ProductImageView {
    private UUID id;
    private String key;
    private long version;
}
