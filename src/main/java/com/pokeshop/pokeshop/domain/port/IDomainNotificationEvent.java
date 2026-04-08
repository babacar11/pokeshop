package com.pokeshop.pokeshop.domain.port;

import com.pokeshop.pokeshop.domain.entity.messages.IDomainMessageEvent;

public interface IDomainNotificationEvent {

    void publishMessage (IDomainMessageEvent messageEvent);
}
