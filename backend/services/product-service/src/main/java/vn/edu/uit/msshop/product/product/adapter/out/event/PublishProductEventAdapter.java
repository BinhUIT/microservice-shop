package vn.edu.uit.msshop.product.product.adapter.out.event;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;
import vn.edu.uit.msshop.product.product.application.port.out.PublishProductEventPort;
import vn.edu.uit.msshop.product.product.domain.event.ProductCreated;
import vn.edu.uit.msshop.product.product.domain.event.ProductUpdated;
import vn.edu.uit.msshop.product.product.domain.event.images.ImageDeleted;

@Component
@RequiredArgsConstructor
public class PublishProductEventAdapter implements PublishProductEventPort {
    private final KafkaTemplate<String, ImageDeleted> imageDeleteTemplate;
    private static String IMAGE_DELETE_TOPIC="image-deleted-topic";
    @Override
    public void publish(ProductCreated event) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void publish(ProductUpdated event) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void publishDeleteImageEvent(ImageDeleted event) {
        Message message= MessageBuilder.withPayload(event).setHeader(KafkaHeaders.TOPIC,IMAGE_DELETE_TOPIC).build();
        imageDeleteTemplate.send(message);
    }

}
