package vn.edu.uit.msshop.product.product.adapter.in.web.response;
import java.util.UUID;
public record ProductImageResponse(
    UUID id,
    String imageURL,
    long version
) {

}
