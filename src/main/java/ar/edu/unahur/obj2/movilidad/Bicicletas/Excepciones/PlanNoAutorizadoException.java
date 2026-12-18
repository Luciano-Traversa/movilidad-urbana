package ar.edu.unahur.obj2.movilidad.Bicicletas.Excepciones;


public class PlanNoAutorizadoException extends RuntimeException {
    public PlanNoAutorizadoException(String message) {
        super(message);
    }
}
