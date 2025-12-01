package LovableProject.LearningProject.Entity;


import jakarta.persistence.Entity;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;


@FieldDefaults(level = AccessLevel.PRIVATE)
@Getter
@Setter
@Entity
public class Plan {

    Long id;
    String name;
    String stripe_price_id;
    Long max_projects;
    Long max_tokens_per_day;
    Long max_previews;
    boolean unlimited_ai;
    boolean active;
}
