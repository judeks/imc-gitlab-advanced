package tech.chillo.imc;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Document
public class Imc {
    @Id
    private String id;
    private double poids;
    private double taille;
    private double value;
    private String advice;
    private String name;
    private String email;
}