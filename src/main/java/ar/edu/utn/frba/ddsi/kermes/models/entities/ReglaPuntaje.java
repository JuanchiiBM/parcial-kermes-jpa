package ar.edu.utn.frba.ddsi.kermes.models.entities;

// Strategy sin estado: no es entidad, se persiste como texto con ReglaPuntajeConverter
public interface ReglaPuntaje {
  Integer calcular(Integer segundos, Integer aciertos, Integer nivel);
}
