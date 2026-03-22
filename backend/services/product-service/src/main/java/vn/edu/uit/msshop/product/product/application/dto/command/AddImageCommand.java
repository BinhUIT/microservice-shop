package vn.edu.uit.msshop.product.product.application.dto.command;

import lombok.Builder;
import vn.edu.uit.msshop.product.product.domain.model.ProductId;
import vn.edu.uit.msshop.product.product.domain.model.ProductImageKey;
@Builder
public record AddImageCommand(ProductImageKey key, ProductId id) {
    
}
