package ar.edu.utn.frba.ddsi.kermes.models.entities;

import ar.edu.utn.frba.ddsi.kermes.models.converters.ReglaPuntajeConverter;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "juego")
@Inheritance(strategy = InheritanceType.JOINED)
@Getter
@Setter
@NoArgsConstructor
public abstract class Juego {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false)
  private String nombre;

  // stand del Servicio II (otra base): se guarda el id sin FK
  @Column(name = "stand_id", nullable = false)
  private Long standId;

  @Column(name = "stand_nombre", nullable = false)
  private String standNombre;

  @Column(name = "color_hex", length = 7)
  private String colorHex;

  @Column(name = "puntaje_maximo")
  private Integer puntajeMaximo;

  @Convert(converter = ReglaPuntajeConverter.class)
  @Column(name = "regla", nullable = false, length = 20)
  private ReglaPuntaje regla;
}
