package ar.edu.utn.frba.ddsi.kermes.models.entities;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@DiscriminatorValue("ARCADE")
@Getter
@Setter
@NoArgsConstructor
public class JuegoArcade extends Juego {
  private Integer vidas;
  private Double velocidadInicial;
}
