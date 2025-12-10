package com.rabbitmq;// package com.rabbitmq;

import com.dtos.SyncEvent;
import com.entities.UserShadow;
import com.repositories.UserShadowRepository;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class SyncListener {

    private final UserShadowRepository userShadowRepository;

    public SyncListener(UserShadowRepository userShadowRepository) {
        this.userShadowRepository = userShadowRepository;
    }

    @RabbitListener(queues = "${app.sync.queue}")
    @Transactional
    public void onSyncEvent(SyncEvent event) {

        if (!"USER_CREATED".equals(event.getEventType())) {
            return;
        }

        if (userShadowRepository.existsById(event.getUserId())) {
            return;
        }

        UserShadow u = new UserShadow();
        u.setId(event.getUserId());
        u.setUsername(event.getUsername());

        userShadowRepository.save(u);

        System.out.println("SYNC: user " + event.getUserId() + " salvat în device-service");
    }
}
