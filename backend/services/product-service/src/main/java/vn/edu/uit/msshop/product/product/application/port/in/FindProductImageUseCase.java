
package vn.edu.uit.msshop.product.product.application.port.in;
import vn.edu.uit.msshop.product.product.application.dto.query.ProductImageView;
import vn.edu.uit.msshop.product.product.domain.model.ProductId;
import java.util.List;
public interface FindProductImageUseCase {
    public List<ProductImageView> findProductImages(ProductId id);
}
