package vn.edu.uit.msshop.product.product.adapter.in.web;

import org.springframework.kafka.annotation.KafkaHandler;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import lombok.RequiredArgsConstructor;
import vn.edu.uit.msshop.product.product.application.port.in.AddImageUseCase;
import vn.edu.uit.msshop.product.product.adapter.in.web.mapper.ProductWebMapper;
import vn.edu.uit.msshop.product.product.domain.event.images.ImageRemoveSuccess;
@Component
@KafkaListener(topics="image-topic", groupId="image-group")
@RequiredArgsConstructor
public class ProductEventListener {
    private final AddImageUseCase addImageUseCase;
    private final ProductWebMapper mapper;
    @KafkaHandler
    public void onImageRemove(ImageRemoveSuccess event) {
        final var command = mapper.toCommand(event);
        addImageUseCase.addImage(command);
    }
}
