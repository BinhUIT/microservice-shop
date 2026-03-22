package vn.edu.uit.msshop.product.product.application.dto.command;

import lombok.Builder;
import vn.edu.uit.msshop.product.product.domain.model.ProductId;
import vn.edu.uit.msshop.product.product.domain.model.ProductImageKeys;

@Builder
public record ReOrderProductImageCommand(ProductId id, ProductImageKeys keys) {

}
