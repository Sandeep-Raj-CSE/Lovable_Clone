package LovableProject.LearningProject.Entity;

import jakarta.persistence.Entity;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.time.Instant;


// this will take care of private of all the user entity
@FieldDefaults(level = AccessLevel.PRIVATE)
@Getter
@Setter
@Entity
public class User {



    private Long id;
    private String email;
    private String password_hash;
    private String name;
    private String avatar_url;
    private String provider;
    private String provider_id;
    private boolean email_verfied;
    private String stripe_customer_Id;
    private Instant created_At;
    private Instant updated_At;
    private Instant deleted_At;

}
