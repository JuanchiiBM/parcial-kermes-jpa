package ar.edu.utn.frba.ddsi.kermes.models.entities;

public class PorAciertos implements ReglaPuntaje {
  @Override
  public Integer calcular(Integer segundos, Integer aciertos, Integer nivel) {
    return aciertos;
  }
}
