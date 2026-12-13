package ar.edu.utn.frba.ddsi.kermes.models.entities;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "terminal")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Terminal {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false, unique = true, length = 50)
  private String codigo;

  // stand del Servicio II (otra base): se guarda el id sin FK
  @Column(name = "stand_id", nullable = false)
  private Long standId;

  @Column(name = "stand_nombre", nullable = false)
  private String standNombre;

  @Column(name = "ultima_sincronizacion")
  private LocalDateTime ultimaSincronizacion;
}
