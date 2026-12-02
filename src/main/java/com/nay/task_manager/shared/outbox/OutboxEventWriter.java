package com.nay.task_manager.shared.outbox;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import tools.jackson.databind.json.JsonMapper;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class OutboxEventWriter {
    private final OutboxEventRepository outboxRepository;
    private final JsonMapper jsonMapper;

    public void write(String aggregateType, Object aggregateId, String eventType, Object payload) {
        OutboxEvent event = OutboxEvent.builder()
                .aggregateType(aggregateType)
                .aggregateId(aggregateId.toString())
                .eventType(eventType)
                .payload(jsonMapper.writeValueAsString(payload))
                .status(OutboxEvent.OutboxStatus.PENDING)
                .createdAt(LocalDateTime.now())
                .build();
        outboxRepository.save(event);
    }
}
