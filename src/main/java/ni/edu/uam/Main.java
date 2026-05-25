package ni.edu.uam;

import ni.edu.uam.Modelos.Producto;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
public class Main {
    public static void main(String[] args) {
//        Set<String> productos = new HashSet<>();
//        productos.add( " Mouse");
//        productos.add(" Teclado");
//        productos.add( " Auriculares");
//
//        for ( String  p : productos ){
//            System.out.println(p);
//        }
        Set<Producto> catalogo = new HashSet<>();
        Producto cafe = new Producto("Presto libra ", 350, 50);
        Producto Teclado = new Producto("Teclado logitech ", 500, 1);
        Producto Camara = new Producto("Sony", 30000, 4);
        Producto papa = new Producto("papa ", 450, 2);
        Producto Auricular = new Producto("Auricular ", 350, 50);
        Producto manzana = new Producto("manzana ", 500, 1);
        Producto Telefono = new Producto(" Telefono", 30000, 4);
        Producto Computadora = new Producto("Computadora", 450, 2);
        Producto Monitor = new Producto("Monitor ", 350, 50);
        Producto Maniqui = new Producto("Maniqui ", 500, 1);
        Producto Carro = new Producto("Carro", 30000, 4);
        Producto Lengua_en_salsa = new Producto("Lengua_en_salsa ", 450, 2);

        catalogo.add(cafe);
        catalogo.add(Teclado);
        catalogo.add(papa);
        catalogo.add(Camara);
        catalogo.add(Auricular);
        catalogo.add(manzana);
        catalogo.add(Telefono);
        catalogo.add(Maniqui);
        catalogo.add(Carro);
        catalogo.add(Computadora);
        catalogo.add(Lengua_en_salsa);
        catalogo.add(Monitor);

//        for (Producto p : catalogo) {
//            if (p.getPrecio() > 100 && p.getPrecio() < 1000) {
//                System.out.println(p.getNombre());
//            }
//        }


        List<Producto> listaProductos = new ArrayList<>(catalogo);
        int n = listaProductos.size();
        boolean hubocambio;
        for (int i = 0; i < n - 1; i++) {
            hubocambio = false;
            for (int j = 0; j < n - i - 1; j++) {
                if (listaProductos.get(j).getPrecio() > listaProductos.get(j + 1).getPrecio()) {
                    Producto temp = listaProductos.get(j);
                    listaProductos.set(j, listaProductos.get(j + 1));
                    listaProductos.set(j + 1, temp);

                    hubocambio = true;
                }

            }
            if (!hubocambio ) break;
        }
        System.out.println("Catálogo Ordenado por Precio (Menor a Mayor)");
        for (Producto p : listaProductos) {
            System.out.println(p.getNombre() + " -> $" + p.getPrecio());

        }

    }
}
