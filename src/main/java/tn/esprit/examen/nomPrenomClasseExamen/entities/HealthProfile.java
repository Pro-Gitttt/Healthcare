package tn.esprit.examen.nomPrenomClasseExamen.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import tn.esprit.examen.nomPrenomClasseExamen.entities.User;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
public class HealthProfile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double height;
    private Double weight;
    private Integer age;
    private String gender;
    private String medicalHistory;

    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;
}
