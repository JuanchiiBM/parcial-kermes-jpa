package ar.edu.utn.frba.ddsi.kermes.models.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "juego_preguntas")
// la PK es la misma FK a juego.id: un juego tiene a lo sumo una fila acá
@PrimaryKeyJoinColumn(name = "juego_id")
@Getter
@Setter
@NoArgsConstructor
public class JuegoPreguntas extends Juego {
  private Integer cantidadPreguntas;
  private Integer segundosPorPregunta;
}
