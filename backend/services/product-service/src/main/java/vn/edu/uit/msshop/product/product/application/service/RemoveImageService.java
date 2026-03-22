package vn.edu.uit.msshop.product.product.application.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import vn.edu.uit.msshop.product.product.application.dto.command.RemoveImageCommand;
import vn.edu.uit.msshop.product.product.application.exception.ProductNotFoundException;
import vn.edu.uit.msshop.product.product.application.port.in.RemoveImageUseCase;
import vn.edu.uit.msshop.product.product.application.port.out.LoadProductPort;
import vn.edu.uit.msshop.product.product.application.port.out.UpdateProductPort;
import vn.edu.uit.msshop.product.product.domain.model.Product;
import vn.edu.uit.msshop.product.product.domain.model.ProductImageKey;
import vn.edu.uit.msshop.product.product.domain.model.ProductImageKeys;

@Service
@RequiredArgsConstructor
public class RemoveImageService implements RemoveImageUseCase {
    private final LoadProductPort loadPort;
    private final UpdateProductPort updatePort;

    @Override
    public void removeImage(RemoveImageCommand command) {
        final var product  = loadPort.loadById(command.id()).orElseThrow(()->new ProductNotFoundException(command.id()));
        final var keys = product.getImageKeys();
        final var newKeys = removeByKey(keys, command.key());
        final var toSave = applyNewImageKeys(newKeys, product);
        updatePort.update(toSave);
    }
    private ProductImageKeys removeByKey(ProductImageKeys keys, ProductImageKey key){
        List<ProductImageKey> listKeys = new ArrayList<>(keys.values());
        ProductImageKey toDelete = null;
        for(ProductImageKey k: listKeys) {
            if(k.value().equals(key.value())) {
                toDelete = k;
                break;
            }
        }
        listKeys.remove(toDelete);
        return new ProductImageKeys(listKeys);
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
