package ar.edu.utn.frba.ddsi.kermes.models.entities;

import ar.edu.utn.frba.ddsi.kermes.models.converters.ReglaPuntajeConverter;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "juego")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "tipo_juego", discriminatorType = DiscriminatorType.STRING, length = 20)
@Getter
@Setter
@NoArgsConstructor
public abstract class Juego {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false)
  private String nombre;

  @Column(name = "nombre_stand", nullable = false)
  private String nombreStand;

  @Column(name = "color_hex", length = 7)
  private String colorHex;

  @Column(name = "puntaje_maximo")
  private Integer puntajeMaximo;

  @Convert(converter = ReglaPuntajeConverter.class)
  @Column(name = "regla", nullable = false, length = 20)
  private ReglaPuntaje regla;
}
