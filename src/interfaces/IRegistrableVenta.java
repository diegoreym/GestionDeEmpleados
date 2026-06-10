/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfaces;

import entidades.Venta;
import java.util.List;

public interface IRegistrableVenta {
    // Método abstracto que permitirá al GestorPersonal delegar la creación (Composición)
    void registrarVenta(String fecha, String cliente, double monto);
    List<Venta> getListaVentas();
}

