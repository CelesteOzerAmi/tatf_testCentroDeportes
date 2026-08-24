package org.example.centro_deporte;
import org.example.centro_deporte.manager.CentroDeporte;
import org.junit.jupiter.api.*;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class CentroDeDeporteTest {
    CentroDeporte centroDeporte;
    List<String> deportesList;

    @BeforeAll
    public static void setTestSuite(){
        System.out.println("Iniciando test suite");
    }

    @AfterAll
    public static void endTestSuite(){
        System.out.println("Finalizando test suite");
    }

    @BeforeEach
    public void setCentroDeporte(){
        centroDeporte = new CentroDeporte();
    }

    @AfterEach
    public void resetDeportesList(){
        if (deportesList != null) {
            deportesList.clear();
        }
    }

    // obtenerDeportes //
    @Tag("passed")
    @Test
    @DisplayName("Obtener todos los deportes")
    public void obtenerDeportesTest(){
        deportesList = centroDeporte.obtenerDeportes();
        assertFalse(deportesList.isEmpty());
    }

    // obtenerDeportes(letra) //
    @Tag("failed")
    @Test
    @DisplayName("Obtener deportes por letra")
    public void obtenerDeportesLetraTest(){
        deportesList = centroDeporte.obtenerDeportes("A");
        assertFalse(deportesList.isEmpty());
    }

    @Tag("passed")
    @Test
    @DisplayName("Obtener deportes por letra CORREGIDO")
    public void obtenerDeportesCorregidoTest(){
        deportesList = centroDeporte.obtenerDeportesCorregido("A");
        assertFalse(deportesList.isEmpty());
    }

    // crearDeporte //
    @Tag("passed")
    @Test
    @DisplayName("Crear deporte")
    public void crearDeporteTest(){
        centroDeporte.crearDeporte("Nuevo deporte");
        deportesList = centroDeporte.obtenerDeportes();
        assertTrue(deportesList.contains("Nuevo deporte[DEPORTE]"));

    }

    // modificarDeporte //
    @Tag("failed")
    @Test
    @DisplayName("Modificar deporte")
    public void modificarDeporteTest(){
        centroDeporte.modificarDeporte("Atletismo", "Acrobacias");
        deportesList = centroDeporte.obtenerDeportes();
        assertTrue(deportesList.contains("Acrobacias"));
        assertFalse(deportesList.contains("Atletismo"));
    }


    @Tag("passed")
    @Test
    @DisplayName("Modificar deporte CORREGIDO")
    public void modificarDeporteCorregidoTest(){
        centroDeporte.modificarDeporteCorregido("Atletismo", "Acrobacias");
        deportesList = centroDeporte.obtenerDeportes();
        assertTrue(deportesList.contains("Acrobacias"));
        assertFalse(deportesList.contains("Atletismo"));
    }

    // eliminarDeporte //
    @Tag("failed")
    @Test
    @DisplayName("Eliminar deporte")
    public void eliminarDeporteTest(){
        centroDeporte.eliminarDeporte("Esgrima");
        deportesList = centroDeporte.obtenerDeportes();
        assertFalse(deportesList.contains("Esgrima"));
    }

    @Tag("passed")
    @Test
    @DisplayName("Eliminar deporte CORREGIDO")
    public void eliminarDeporteCorregidoTest(){
        centroDeporte.eliminarDeporteCorregido("Esgrima");
        deportesList = centroDeporte.obtenerDeportes();
        assertFalse(deportesList.contains("Esgrima"));
    }

}
