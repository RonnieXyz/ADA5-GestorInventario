/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestorinventario;

/**
 *
 * @author rolan
 */

public class GestorInventario {

    /**
     * Calcula el precio final de un producto aplicando un descuento.
     * Si el cliente es frecuente, recibe un descuento adicional del 5%.
     *
     * @param precioBase precio original del producto
     * @param porcentajeDescuento porcentaje de descuento (entre 0 y 100)
     * @param esClienteFrecuente indica si el cliente es frecuente
     * @return precio final después de aplicar los descuentos
     * @throws IllegalArgumentException si el precio es negativo o el
     * descuento está fuera del rango permitido
     */
    public double calcularPrecioFinal(
            double precioBase,
            double porcentajeDescuento,
            boolean esClienteFrecuente) {

        if (precioBase < 0) {
            throw new IllegalArgumentException(
                    "El precio no puede ser negativo");
        }

        // Corrección 1: validar que el descuento esté entre 0 y 100.
        if (porcentajeDescuento < 0
                || porcentajeDescuento > 100) {
            throw new IllegalArgumentException(
                    "El descuento debe estar entre 0 y 100");
        }

        double descuento =
                precioBase * (porcentajeDescuento / 100);

        double total = precioBase - descuento;

        if (esClienteFrecuente) {
            total = total - (total * 0.05);
        }

        return total;
    }

    /**
     * Comprueba si existe suficiente stock para atender una solicitud.
     *
     * @param stockActual cantidad disponible en inventario
     * @param cantidadSolicitada cantidad que se desea retirar
     * @return true si hay suficiente stock; false en caso contrario
     */
    public boolean hayStockSuficiente(
            int stockActual,
            int cantidadSolicitada) {

        if (stockActual < 0 || cantidadSolicitada <= 0) {
            return false;
        }

        // Corrección 2: aceptar también cuando ambas cantidades son iguales.
        return stockActual >= cantidadSolicitada;
    }

    /**
     * Genera un código de lote utilizando la categoría y el número.
     *
     * @param categoria nombre de la categoría del producto
     * @param numero número identificador del lote
     * @return código de lote en formato CATEGORIA-NUMERO o null si los
     * datos no son válidos
     */
    public String generarCodigoLote(
            String categoria,
            int numero) {

        // Corrección 3: rechazar números de lote menores o iguales a cero.
        if (categoria == null || categoria.isBlank()
                || numero <= 0) {
            return null;
        }

        return categoria.trim().toUpperCase() + "-" + numero;
    }
}

