package ucentral.edu.co.manejadorSalon.entidades;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Table(name = "salones")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity

public class Salon {
    @Id
    private long codigo;

    private Integer numSalon;
    private Integer capacidadMax;
    private String profesorAsignado;
}
