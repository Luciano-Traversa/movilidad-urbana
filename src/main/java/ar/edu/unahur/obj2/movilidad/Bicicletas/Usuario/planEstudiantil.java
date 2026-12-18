package ar.edu.unahur.obj2.movilidad.Bicicletas.Usuario;

import ar.edu.unahur.obj2.movilidad.Bicicletas.Excepciones.PlanNoAutorizadoException;

public class planEstudiantil implements Plan {
    public Double aplicarDescuento(double base) { return base * 0.70;} 
     @Override public void validarPara(Usuario u) {
        if (!u.esEstudiante()) {
            throw new PlanNoAutorizadoException("El plan Estudiantil es exclusivo para estudiantes");
        }
    }
}
