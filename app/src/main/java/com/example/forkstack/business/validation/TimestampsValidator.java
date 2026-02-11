package com.example.forkstack.business.validation;
import com.example.forkstack.models.Timestamps;
public class TimestampsValidator {
    public void validate(Timestamps timestamps){
        if (timestamps == null) {
            throw new IllegalArgumentException("Timestamps cannot be null");
        }

        if (timestamps.getCreatedAt() == null){
            throw new IllegalArgumentException("createdAt cannot be null");
        }

        if (timestamps.getUpdatedAt() == null){
            throw new IllegalArgumentException("updatedAt cannot be null");
        }

        if (timestamps.getUpdatedAt().isBefore(timestamps.getCreatedAt())){
            throw new IllegalArgumentException("updatedAt cannot be before createdAt");
        }

        if (timestamps.getLastViewedAt() != null && timestamps.getLastViewedAt().isBefore(timestamps.getCreatedAt())){
            throw new IllegalArgumentException("lastViewedAt cannot be before createdAt");
        }
    }

}
