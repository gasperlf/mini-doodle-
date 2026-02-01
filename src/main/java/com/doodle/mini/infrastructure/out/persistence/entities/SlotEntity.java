package com.doodle.mini.infrastructure.out.persistence.entities;

import java.time.Instant;
import java.util.UUID;

import com.doodle.mini.domain.vo.SlotStatus;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Table(name = "slots")
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SlotEntity {

    @Id private UUID id;

    @NotNull private UUID calendarId;
    @NotNull private Instant startDate;

    @NotNull private Instant endDate;

    @Enumerated(EnumType.STRING)
    private SlotStatus status;

    private Instant createdAt;

    private Instant updatedAt;

    @Version private Long version;

    @PrePersist
    public void prePersist() {
        createdAt = Instant.now();
        updatedAt = Instant.now();
    }

    @PreUpdate
    public void preUpdate() {
        updatedAt = Instant.now();
    }
}
