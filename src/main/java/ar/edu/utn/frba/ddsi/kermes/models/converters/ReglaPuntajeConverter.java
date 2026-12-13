package ar.edu.utn.frba.ddsi.kermes.models.converters;

import ar.edu.utn.frba.ddsi.kermes.models.entities.PorAciertos;
import ar.edu.utn.frba.ddsi.kermes.models.entities.PorNivel;
import ar.edu.utn.frba.ddsi.kermes.models.entities.PorTiempo;
import ar.edu.utn.frba.ddsi.kermes.models.entities.ReglaPuntaje;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter
public class ReglaPuntajeConverter implements AttributeConverter<ReglaPuntaje, String> {

  @Override
  public String convertToDatabaseColumn(ReglaPuntaje regla) {
    if (regla == null) return null;
    return switch (regla) {
      case PorTiempo r -> "POR_TIEMPO";
      case PorAciertos r -> "POR_ACIERTOS";
      case PorNivel r -> "POR_NIVEL";
      default -> throw new IllegalArgumentException("Regla de puntaje desconocida: " + regla.getClass());
    };
  }

  @Override
  public ReglaPuntaje convertToEntityAttribute(String valor) {
    if (valor == null) return null;
    return switch (valor) {
      case "POR_TIEMPO" -> new PorTiempo();
      case "POR_ACIERTOS" -> new PorAciertos();
      case "POR_NIVEL" -> new PorNivel();
      default -> throw new IllegalArgumentException("Regla de puntaje desconocida: " + valor);
    };
  }
}
