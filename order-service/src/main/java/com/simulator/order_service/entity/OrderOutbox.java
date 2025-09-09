package com.simulator.order_service.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.Instant;
import java.util.Map;

@Getter
@Setter
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "order_outbox")
public class OrderOutbox {
    @Id
    @ColumnDefault("nextval('order_outbox_id_seq')")
    @Column(name = "id", nullable = false)
    private Long id;

    @jakarta.validation.constraints.NotNull
    @Column(name = "order_id", nullable = false)
    private Long orderId;

    @jakarta.validation.constraints.Size(max = 50)
    @jakarta.validation.constraints.NotNull
    @Column(name = "event_type", nullable = false, length = 50)
    private String eventType;

    @jakarta.validation.constraints.NotNull
    @Column(name = "payload", nullable = false)
    @JdbcTypeCode(SqlTypes.JSON)
    private Map<String, Object> payload;

    @ColumnDefault("false")
    @Column(name = "published")
    private Boolean published;

    @ColumnDefault("now()")
    @Column(name = "created_at")
    private Instant createdAt;

}