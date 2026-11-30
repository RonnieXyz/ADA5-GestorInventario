/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestorinventario;

/**
 *
 * @author rolan
 */
// Librerias necesarias para las pruebas


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GestorInventarioTest {

    private GestorInventario gestor;

    @BeforeEach
    void setUp() {
        gestor = new GestorInventario();
    }

    // PRUEBAS DE calcularPrecioFinal

    @Test
    void calcularPrecioFinalSinDescuento() {
        // Arrange
        double precio = 100.0;
        double descuento = 0.0;

        // Act
        double resultado = gestor.calcularPrecioFinal(
                precio, descuento, false);

        // Assert
        assertEquals(100.0, resultado, 0.001);
    }

    @Test
    void calcularPrecioFinalConDescuentoDelCienPorCiento() {
        // Arrange
        double precio = 100.0;
        double descuento = 100.0;

        // Act
        double resultado = gestor.calcularPrecioFinal(
                precio, descuento, false);

        // Assert
        assertEquals(0.0, resultado, 0.001);
    }

    @Test
    void calcularPrecioFinalConClienteFrecuente() {
        // Arrange
        double precio = 100.0;
        double descuento = 10.0;

        // Act
        double resultado = gestor.calcularPrecioFinal(
                precio, descuento, true);

        // Assert
        assertEquals(85.5, resultado, 0.001);
    }

    @Test
    void calcularPrecioFinalRechazaDescuentoNegativo() {
        // Arrange
        double precio = 100.0;
        double descuento = -10.0;

        // Act y Assert
        assertThrows(IllegalArgumentException.class,
                () -> gestor.calcularPrecioFinal(
                        precio, descuento, false));
    }

    @Test
    void calcularPrecioFinalRechazaDescuentoMayorAlCien() {
        // Arrange
        double precio = 100.0;
        double descuento = 110.0;

        // Act y Assert
        assertThrows(IllegalArgumentException.class,
                () -> gestor.calcularPrecioFinal(
                        precio, descuento, false));
    }

    @Test
    void calcularPrecioFinalRechazaPrecioNegativo() {
        // Arrange
        double precio = -100.0;

        // Act y Assert
        assertThrows(IllegalArgumentException.class,
                () -> gestor.calcularPrecioFinal(
                        precio, 10.0, false));
    }

    // PRUEBAS DE hayStockSuficiente

    @Test
    void hayStockSuficienteCuandoExisteMasStock() {
        // Arrange
        int stock = 20;
        int solicitado = 10;

        // Act
        boolean resultado = gestor.hayStockSuficiente(
                stock, solicitado);

        // Assert
        assertTrue(resultado);
    }

    @Test
    void hayStockSuficienteCuandoStockEsExacto() {
        // Arrange
        int stock = 10;
        int solicitado = 10;

        // Act
        boolean resultado = gestor.hayStockSuficiente(
                stock, solicitado);

        // Assert
        assertTrue(resultado);
    }

    @Test
    void hayStockInsuficienteCuandoFaltanProductos() {
        // Arrange
        int stock = 5;
        int solicitado = 10;

        // Act
        boolean resultado = gestor.hayStockSuficiente(
                stock, solicitado);

        // Assert
        assertFalse(resultado);
    }

    @Test
    void hayStockSuficienteRechazaStockNegativo() {
        // Arrange
        int stock = -5;
        int solicitado = 3;

        // Act
        boolean resultado = gestor.hayStockSuficiente(
                stock, solicitado);

        // Assert
        assertFalse(resultado);
    }

    @Test
    void hayStockSuficienteRechazaCantidadCero() {
        // Arrange
        int stock = 10;
        int solicitado = 0;

        // Act
        boolean resultado = gestor.hayStockSuficiente(
                stock, solicitado);

        // Assert
        assertFalse(resultado);
    }

    // PRUEBAS DE generarCodigoLote

    @Test
    void generarCodigoLoteConCategoriaValida() {
        // Arrange
        String categoria = "electronica";
        int numero = 25;

        // Act
        String resultado = gestor.generarCodigoLote(
                categoria, numero);

        // Assert
        assertEquals("ELECTRONICA-25", resultado);
    }

    @Test
    void generarCodigoLoteEliminaEspaciosDeCategoria() {
        // Arrange
        String categoria = "  alimentos  ";
        int numero = 10;

        // Act
        String resultado = gestor.generarCodigoLote(
                categoria, numero);

        // Assert
        assertEquals("ALIMENTOS-10", resultado);
    }

    @Test
    void generarCodigoLoteRechazaCategoriaNula() {
        // Arrange
        String categoria = null;

        // Act
        String resultado = gestor.generarCodigoLote(
                categoria, 10);

        // Assert
        assertNull(resultado);
    }

    @Test
    void generarCodigoLoteRechazaCategoriaVacia() {
        // Arrange
        String categoria = "   ";

        // Act
        String resultado = gestor.generarCodigoLote(
                categoria, 10);

        // Assert
        assertNull(resultado);
    }

    @Test
    void generarCodigoLoteRechazaNumeroNegativo() {
        // Arrange
        String categoria = "electronica";

        // Act
        String resultado = gestor.generarCodigoLote(
                categoria, -5);

        // Assert
        assertNull(resultado);
    }

    @Test
    void generarCodigoLoteRechazaNumeroCero() {
        // Arrange
        String categoria = "electronica";

        // Act
        String resultado = gestor.generarCodigoLote(
                categoria, 0);

        // Assert
        assertNull(resultado);
    }
}
