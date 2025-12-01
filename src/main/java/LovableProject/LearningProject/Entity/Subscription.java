package LovableProject.LearningProject.Entity;

import jakarta.persistence.Entity;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.time.Instant;



@FieldDefaults(level = AccessLevel.PRIVATE)
@Getter
@Setter
@Entity
public class Subscription {

    Long id;
    User user;
    Plan plan;

    String stripe_subscription_id;
    String status;
    Instant current_period_Start;
    Instant current_period_end;
    boolean cancel_at_period_end;

    Instant Created_At;
    Instant Updated_At;


}
