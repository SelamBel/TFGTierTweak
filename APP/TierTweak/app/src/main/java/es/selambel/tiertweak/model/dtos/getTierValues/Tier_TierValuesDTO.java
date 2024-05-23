package es.selambel.tiertweak.model.dtos.getTierValues;

import java.time.LocalDateTime;

public class Tier_TierValuesDTO {
    private String name;
    private LocalDateTime date_creation;

    public Tier_TierValuesDTO() {
    }

    public Tier_TierValuesDTO(String name, LocalDateTime date_creation) {
        this.name = name;
        this.date_creation = date_creation;
    }

    @Override
    public String toString() {
        return "Tier_TierValuesDTO{" +
                "name='" + name + '\'' +
                ", date_creation=" + date_creation +
                '}';
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDateTime getDate_creation() {
        return date_creation;
    }

    public void setDate_creation(LocalDateTime date_creation) {
        this.date_creation = date_creation;
    }
}
