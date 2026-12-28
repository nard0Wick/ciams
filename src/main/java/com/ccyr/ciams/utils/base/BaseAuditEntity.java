package com.ccyr.ciams.utils.base;

import java.time.Instant;

import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import jakarta.persistence.Column;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;

@MappedSuperclass 
@EntityListeners(AuditingEntityListener.class)
public class BaseAuditEntity extends SuperBaseAuditEntity{
    @LastModifiedDate 
    @Column(name = "updated_at", nullable = false, updatable = true)
    private Instant updatedAt;

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
    }

    
}
