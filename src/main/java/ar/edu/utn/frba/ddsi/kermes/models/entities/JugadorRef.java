package ar.edu.utn.frba.ddsi.kermes.models.entities;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

// referencia al visitante del Servicio I: no es FK, es una copia embebida en la partida
@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class JugadorRef {
  private Long pasaporteId;
  private String codigoQR;
  private String apodo;
}
