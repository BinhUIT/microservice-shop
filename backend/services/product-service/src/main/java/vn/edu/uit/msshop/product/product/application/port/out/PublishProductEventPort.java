package vn.edu.uit.msshop.product.product.application.port.out;

import vn.edu.uit.msshop.product.product.domain.event.ProductCreated;
import vn.edu.uit.msshop.product.product.domain.event.ProductUpdated;
import vn.edu.uit.msshop.product.product.domain.event.images.ImageDeleted;

public interface PublishProductEventPort {
    void publish(
            final ProductCreated event);

    void publish(
            final ProductUpdated event);
     public void publishDeleteImageEvent(ImageDeleted event);
}
