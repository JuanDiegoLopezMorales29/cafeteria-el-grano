package co.cue.cafeteria.producto;

import java.util.List;

public record ResumenInventario(int productos, int unidades, long valorInventario, int agotados) {

    public static ResumenInventario de(List<Producto> lista) {
        int unidades = 0;
        long valorInventario = 0;
        int agotados = 0;
        for (Producto p : lista) {
            unidades += p.getStock();
            valorInventario += (long) p.getPrecio() * p.getStock();
            if (!p.isDisponible()) {
                agotados++;
            }
        }
        return new ResumenInventario(lista.size(), unidades, valorInventario, agotados);
    }
}
