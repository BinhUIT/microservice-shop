package vn.edu.uit.msshop.product.product.application.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import vn.edu.uit.msshop.product.product.application.dto.command.AddImageCommand;
import vn.edu.uit.msshop.product.product.application.dto.query.ProductView;
import vn.edu.uit.msshop.product.product.application.mapper.ProductViewMapper;
import vn.edu.uit.msshop.product.product.application.port.in.AddImageUseCase;
import vn.edu.uit.msshop.product.product.application.port.out.LoadProductPort;
import vn.edu.uit.msshop.product.product.application.port.out.UpdateProductPort;
import vn.edu.uit.msshop.product.product.domain.model.Product;
import vn.edu.uit.msshop.product.product.domain.model.ProductImageKey;
import vn.edu.uit.msshop.product.product.domain.model.ProductImageKeys;

@Service
@RequiredArgsConstructor
public class AddImageService implements AddImageUseCase {
    private final LoadProductPort loadPort;
    private final UpdateProductPort updatePort;
    private final ProductViewMapper mapper;
    @Override
    public ProductView addImage(AddImageCommand command) {
        final var product = loadPort.loadById(command.id());
        if(product.isEmpty()) {
            // ban su kien
        }
        final var p = product.get();
        final var toUpdate = addImage(command.key(),p);
        final var result = updatePort.update(toUpdate);
        return mapper.toView(result);
        


    }
    private Product addImage(ProductImageKey key, Product p) {
        List<ProductImageKey> keys = new ArrayList<>(p.getImageKeys().values());
        keys.add(key);
         return new Product(
                p.getId(),
                p.getName(),
                p.getCategoryId(),
                p.getBrandId(),
                p.getPriceRange(),
                p.getSoldCount(),
                p.getRating(),
                p.getConfiguration(),
                new ProductImageKeys(keys),
                p.getVersion());
    }

}
