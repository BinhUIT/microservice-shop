package vn.edu.uit.msshop.product.product.application.port.in;
import vn.edu.uit.msshop.product.product.application.dto.command.AddImageCommand;
import vn.edu.uit.msshop.product.product.application.dto.query.ProductView;
public interface AddImageUseCase {
    public ProductView addImage(AddImageCommand command);
}
