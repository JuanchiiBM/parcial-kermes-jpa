package ar.edu.utn.frba.ddsi.kermes.models.entities;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@DiscriminatorValue("PREGUNTAS")
@Getter
@Setter
@NoArgsConstructor
public class JuegoPreguntas extends Juego {
  private Integer cantidadPreguntas;
  private Integer segundosPorPregunta;
}
