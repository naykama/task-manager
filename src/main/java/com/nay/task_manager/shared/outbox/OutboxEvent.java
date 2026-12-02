package com.nay.task_manager.shared.outbox;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "outbox_events")
@NoArgsConstructor
@Builder
@Setter
@Getter
@AllArgsConstructor
public class OutboxEvent {

    public enum OutboxStatus { PENDING, SENT }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String aggregateType;
    private String aggregateId;
    private String eventType;
    @Column(columnDefinition = "TEXT")
    private String payload;
    @Enumerated(EnumType.STRING)
    private OutboxStatus status; // PENDING, SENT
    private LocalDateTime createdAt;
}
