package ar.edu.utn.frba.ddsi.kermes.models.entities;

import ar.edu.utn.frba.ddsi.kermes.models.enums.EstadoSincronizacion;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "partida",
    // una partida reenviada por la terminal trae el mismo codigoLocal: la base rechaza el segundo INSERT
    uniqueConstraints = @UniqueConstraint(name = "uk_partida_codigo_local", columnNames = "codigo_local"))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Partida {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(name = "codigo_local", nullable = false, updatable = false)
  private UUID codigoLocal;

  @Embedded
  @AttributeOverrides({
      @AttributeOverride(name = "pasaporteId", column = @Column(name = "jugador_pasaporte_id", nullable = false)),
      @AttributeOverride(name = "codigoQR", column = @Column(name = "jugador_codigo_qr", nullable = false)),
      @AttributeOverride(name = "apodo", column = @Column(name = "jugador_apodo"))
  })
  private JugadorRef jugador;

  @ManyToOne(optional = false)
  @JoinColumn(name = "terminal_id", nullable = false)
  private Terminal terminal;

  @ManyToOne(optional = false)
  @JoinColumn(name = "juego_id", nullable = false)
  private Juego juego;

  @Column(nullable = false)
  private LocalDateTime inicio;

  private LocalDateTime fin;

  private Integer puntaje;

  @Enumerated(EnumType.STRING)
  @Column(name = "estado_sync", nullable = false, length = 20)
  private EstadoSincronizacion estadoSync;

  @ManyToMany
  @JoinTable(name = "partida_logro",
      joinColumns = @JoinColumn(name = "partida_id"),
      inverseJoinColumns = @JoinColumn(name = "logro_id"),
      uniqueConstraints = @UniqueConstraint(name = "uk_partida_logro", columnNames = {"partida_id", "logro_id"}))
  private List<Logro> logros = new ArrayList<>();
}
