package vn.edu.uit.msshop.product.product.application.service;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import vn.edu.uit.msshop.product.product.application.dto.command.ReOrderProductImageCommand;
import vn.edu.uit.msshop.product.product.application.exception.ProductNotFoundException;
import vn.edu.uit.msshop.product.product.application.port.in.ReOrderProductImageUseCase;
import vn.edu.uit.msshop.product.product.application.port.out.LoadProductPort;
import vn.edu.uit.msshop.product.product.application.port.out.UpdateProductPort;
import vn.edu.uit.msshop.product.product.domain.model.Product;
import vn.edu.uit.msshop.product.product.domain.model.ProductImageKey;
import vn.edu.uit.msshop.product.product.domain.model.ProductImageKeys;

@Service
@RequiredArgsConstructor
public class ReOrderProductImageService implements ReOrderProductImageUseCase {
    private final LoadProductPort loadPort;
    private final UpdateProductPort updatePort;
    @Override
    public void reOrder(ReOrderProductImageCommand command) {
        final var product  = loadPort.loadById(command.id()).orElseThrow(()->new ProductNotFoundException(command.id()));
        if(!isSameList(product.getImageKeys(), command.keys())) throw new RuntimeException("Ivalid keys list");
        final var toSave = applyNewImageKeys(command.keys(), product);
        updatePort.update(toSave);
    }

    private boolean isSameList(ProductImageKeys keys1, ProductImageKeys keys2) {
        for(ProductImageKey k: keys1.values()) {
            ProductImageKey result = null;
            for(ProductImageKey k2: keys2.values()) {
                if(k.value().equals(k2.value())) {
                    result = k2;
                }
            }
            if(result==null) return false;
        }
        return keys1.values().size() == keys2.values().size();
    }
    private Product applyNewImageKeys(ProductImageKeys keys, Product p) {
         return new Product(
                p.getId(),
                p.getName(),
                p.getCategoryId(),
                p.getBrandId(),
                p.getPriceRange(),
                p.getSoldCount(),
                p.getRating(),
                p.getConfiguration(),
                keys,
                p.getVersion());
    }


}
