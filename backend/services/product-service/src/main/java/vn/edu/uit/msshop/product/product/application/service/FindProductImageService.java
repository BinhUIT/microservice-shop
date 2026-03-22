package vn.edu.uit.msshop.product.product.application.service;
import java.util.List;

import org.springframework.stereotype.Service;
import vn.edu.uit.msshop.product.product.application.port.out.LoadProductPort;
import vn.edu.uit.msshop.product.product.domain.model.ProductId;
import vn.edu.uit.msshop.product.product.application.dto.query.ProductImageView;
import vn.edu.uit.msshop.product.product.application.exception.ProductNotFoundException;
import vn.edu.uit.msshop.product.product.application.port.in.FindProductImageUseCase;
import lombok.RequiredArgsConstructor;
import vn.edu.uit.msshop.product.product.application.mapper.ProductViewMapper;
@Service
@RequiredArgsConstructor
public class FindProductImageService implements FindProductImageUseCase {
    private final LoadProductPort loadPort;
    private final ProductViewMapper mapper;
    public List<ProductImageView> findProductImages(ProductId id) {
        final var p = loadPort.loadById(id).orElseThrow(()-> new ProductNotFoundException(id));
        return p.getImageKeys().values().stream().map(item->mapper.toView(p,item)).toList();
    }
}
