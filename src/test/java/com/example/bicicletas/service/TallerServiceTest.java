package com.example.bicicletas.service;

import com.example.bicicletas.model.Bicicleta;
import com.example.bicicletas.model.Cliente;
import com.example.bicicletas.model.EstadoOrden;
import com.example.bicicletas.model.Mecanico;
import com.example.bicicletas.model.OrdenServicio;
import com.example.bicicletas.repository.DataStore;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TallerServiceTest {
    private TallerService service;

    @BeforeEach
    void setUp() {
        System.setProperty("bicicletas.persistence.enabled", "false");
        DataStore.reset();
        service = new TallerService();
    }

    @AfterEach
    void tearDown() {
        DataStore.reset();
        System.clearProperty("bicicletas.persistence.enabled");
    }

    @Test
    void registrarClienteValido() {
        Cliente cliente = service.registrarCliente("Juan Perez", "ID-12345", "3001234567", "Calle 10 # 15-30");

        assertNotNull(cliente);
        assertEquals(1, service.listarClientes().size());
        assertEquals("ID-12345", service.listarClientes().getFirst().getIdentificacion());
    }

    @Test
    void registrarClienteDuplicadoLanzaError() {
        service.registrarCliente("Juan Perez", "ID-12345", "3001234567", "Calle 10 # 15-30");

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> service.registrarCliente("Ana Perez", "ID-12345", "3011234567", "Calle 11 # 20-40")
        );

        assertTrue(ex.getMessage().contains("identificacion"));
    }

    @Test
    void registrarMecanicoConCodigoDuplicadoLanzaError() {
        service.registrarMecanico("Carlos Ruiz", "General", "MEC-001");

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> service.registrarMecanico("Pedro Ruiz", "General", "MEC-001")
        );

        assertTrue(ex.getMessage().contains("codigo"));
    }

    @Test
    void telefonoInvalidoLanzaError() {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> service.registrarCliente("Juan Perez", "ID-12345", "abc123", "Calle 10 # 15-30")
        );

        assertTrue(ex.getMessage().contains("telefono"));
    }

    @Test
    void crearOrdenIniciaEnPendiente() {
        Cliente cliente = service.registrarCliente("Juan Perez", "ID-12345", "3001234567", "Calle 10 # 15-30");
        Bicicleta bicicleta = service.registrarBicicleta("SER-001", "Trek", "MTB", "Negro", LocalDate.now().getYear(), cliente);
        Mecanico mecanico = service.registrarMecanico("Carlos Ruiz", "General", "MEC-001");

        OrdenServicio orden = service.crearOrden(
                LocalDate.now(),
                bicicleta,
                mecanico,
                "Mantenimiento preventivo",
                "Cadena desgastada",
                "Cambio de cadena",
                120000
        );

        assertEquals(EstadoOrden.PENDIENTE, orden.getEstado());
    }

    @Test
    void actualizarEstadoConTransicionValida() {
        Cliente cliente = service.registrarCliente("Juan Perez", "ID-12345", "3001234567", "Calle 10 # 15-30");
        Bicicleta bicicleta = service.registrarBicicleta("SER-001", "Trek", "MTB", "Negro", LocalDate.now().getYear(), cliente);
        Mecanico mecanico = service.registrarMecanico("Carlos Ruiz", "General", "MEC-001");
        OrdenServicio orden = service.crearOrden(
                LocalDate.now(),
                bicicleta,
                mecanico,
                "Mantenimiento preventivo",
                "Cadena desgastada",
                "Cambio de cadena",
                120000
        );

        service.actualizarEstadoOrden(orden, EstadoOrden.EN_PROCESO);
        assertEquals(EstadoOrden.EN_PROCESO, orden.getEstado());

        service.actualizarEstadoOrden(orden, EstadoOrden.FINALIZADO);
        assertEquals(EstadoOrden.FINALIZADO, orden.getEstado());
    }

    @Test
    void actualizarEstadoConTransicionInvalidaLanzaError() {
        Cliente cliente = service.registrarCliente("Juan Perez", "ID-12345", "3001234567", "Calle 10 # 15-30");
        Bicicleta bicicleta = service.registrarBicicleta("SER-001", "Trek", "MTB", "Negro", LocalDate.now().getYear(), cliente);
        Mecanico mecanico = service.registrarMecanico("Carlos Ruiz", "General", "MEC-001");
        OrdenServicio orden = service.crearOrden(
                LocalDate.now(),
                bicicleta,
                mecanico,
                "Mantenimiento preventivo",
                "Cadena desgastada",
                "Cambio de cadena",
                120000
        );

        assertThrows(
                IllegalStateException.class,
                () -> service.actualizarEstadoOrden(orden, EstadoOrden.FINALIZADO)
        );
    }
}
