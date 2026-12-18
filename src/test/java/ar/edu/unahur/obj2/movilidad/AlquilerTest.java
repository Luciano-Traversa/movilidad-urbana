package ar.edu.unahur.obj2.movilidad;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ar.edu.unahur.obj2.movilidad.Bicicletas.BicicletaComun;
import ar.edu.unahur.obj2.movilidad.Bicicletas.BicicletaElectrica;
import ar.edu.unahur.obj2.movilidad.Bicicletas.MonopatinElectrico;
import ar.edu.unahur.obj2.movilidad.Bicicletas.Alquiler.Alquiler;
import ar.edu.unahur.obj2.movilidad.Bicicletas.Excepciones.UsuarioSinAlquileresException;
import ar.edu.unahur.obj2.movilidad.Bicicletas.MediosDePago.Efectivo;
import ar.edu.unahur.obj2.movilidad.Bicicletas.MediosDePago.MedioDePago;
import ar.edu.unahur.obj2.movilidad.Bicicletas.MediosDePago.TarjetaDeCredito;
import ar.edu.unahur.obj2.movilidad.Bicicletas.Usuario.Usuario;

public class AlquilerTest {
    private Usuario ana;                 
    private Usuario luis;                
    private BicicletaComun bici;
    private BicicletaElectrica electrica;
    private MonopatinElectrico monopatin;
    private MedioDePago efectivo;
    private MedioDePago tarjeta;

    @BeforeEach
    void setUp() {
        ana = new Usuario("Ana", false);
        luis = new Usuario("Luis", true);
        bici = new BicicletaComun("B1", 40);
        electrica = new BicicletaElectrica("E1", 50);
        monopatin = new MonopatinElectrico("M1", 100);
        efectivo = new Efectivo();
        tarjeta = new TarjetaDeCredito();
    }

    @Test
    void biciComunCobra_TarifaPorMinutos() {
        Alquiler a = bici.alquilar(ana, 30, efectivo);
        assertEquals(1200.0, a.getImporte());
        assertEquals("ALQ-BIC-1", a.getComprobante());
    }

    @Test
    void biciElectrica_SumaCargoFijo_Y_ConsumeBateria() {
        Alquiler a = electrica.alquilar(ana, 20, efectivo);
        assertEquals(1300.0, a.getImporte());            // 50*20 + 300
        assertEquals(80, electrica.getBateria());
    }

    // Historiales
    @Test
    void elContadorEsPorVehiculo() {
        bici.alquilar(ana, 10, efectivo);
        Alquiler segundo = bici.alquilar(ana, 10, efectivo);
        Alquiler otro = electrica.alquilar(ana, 10, efectivo);
        assertEquals("ALQ-BIC-2", segundo.getComprobante());
        assertEquals("ALQ-ELE-1", otro.getComprobante());
    }

    @Test
    void usuarioSinAlquileresTieneCostoCeroYNoPuedeVerHistorial() {
        assertEquals(0.0, ana.costoTotal());
        assertThrows(UsuarioSinAlquileresException.class, () -> ana.getHistorial());
    }

}
