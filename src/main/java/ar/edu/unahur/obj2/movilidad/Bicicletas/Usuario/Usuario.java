package ar.edu.unahur.obj2.movilidad.Bicicletas.Usuario;

import java.util.ArrayList;
import java.util.List;

import ar.edu.unahur.obj2.movilidad.Bicicletas.Alquiler.Alquiler;
import ar.edu.unahur.obj2.movilidad.Bicicletas.Excepciones.UsuarioSinAlquileresException;

public class Usuario {
    private final String nombre;
    private final boolean estudiante;
    private Plan plan = new PlanCasual();
    private final List<Alquiler> historial = new ArrayList<>();

    public Usuario(String nombre, boolean estudiante) {
        this.nombre = nombre;
        this.estudiante = estudiante;
    }

    public String getNombre() { return nombre; }
    public boolean esEstudiante() { return estudiante; }

    public void cambiarPlan(Plan nuevo) {
        nuevo.validarPara(this);      
        this.plan = nuevo;
    }

    public double aplicarDescuentoDelPlan(double importeBase) {
        return plan.aplicarDescuento(importeBase);
    }

    public void registrar(Alquiler alquiler) { historial.add(alquiler); }

    public List<Alquiler> getHistorial() {
        if (historial.isEmpty()) {
            throw new UsuarioSinAlquileresException("El usuario no tiene ningún alquiler registrado");
        }
        return List.copyOf(historial);
    }

    public double costoTotal() {
        return historial.stream().mapToDouble(Alquiler::getImporte).sum();
    }
}

