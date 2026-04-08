package com.pokeshop.pokeshop.infrastructure.message;

import com.pokeshop.pokeshop.domain.entity.messages.IDomainMessageEvent;
import com.pokeshop.pokeshop.domain.port.IDomainNotificationEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class PublishMessage implements IDomainNotificationEvent {

    @Override
    public void publishMessage(IDomainMessageEvent messageEvent) {
        log.info("Publish: {}", messageEvent.toString());
    }
}
