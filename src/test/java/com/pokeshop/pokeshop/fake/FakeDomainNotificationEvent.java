package com.pokeshop.pokeshop.fake;

import com.pokeshop.pokeshop.domain.entity.messages.IDomainMessageEvent;
import com.pokeshop.pokeshop.domain.port.IDomainNotificationEvent;
import lombok.extern.slf4j.Slf4j;
import java.util.ArrayList;
import java.util.List;

@Slf4j
public class FakeDomainNotificationEvent implements IDomainNotificationEvent {

    private final static List<IDomainMessageEvent> publishedMessages = new ArrayList<>();

    @Override
    public void publishMessage(IDomainMessageEvent messageEvent) {
        publishedMessages.add(messageEvent);
        log.info("Notify message: {}", messageEvent.toString());
    }

    public static List<IDomainMessageEvent> getPublishedMessages() {
        return publishedMessages;
    }

    public static void reset() {
        publishedMessages.clear();
    }
}
