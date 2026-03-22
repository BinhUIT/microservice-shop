package vn.edu.uit.msshop.product.product.adapter.in.web.request;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Getter;
import java.util.UUID;
import lombok.Setter;
import java.util.List;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ReOrderProductImageRequest {
    private UUID productId;
    private List<String> keys;
}
