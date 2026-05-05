package org.example;

public class Main {
    static void main() {
        MyProductMap mapa = new MyProductMap();

        mapa.put(1,  "Cereal",     22.50);
        mapa.put(2,  "Papas",  10.00);
        mapa.put(3,  "Sal",    15.50);
        mapa.put(4,  "Papel",    45.00);
        mapa.put(5,  "Leche",     25.10);
        mapa.put(11, "Manzana",     9.50);
        mapa.put(21, "Huevos",    18.00);

        System.out.println("Búsqueda de productos");
        System.out.println(mapa.get(1));
        System.out.println(mapa.get(11));
        System.out.println(mapa.get(21));
        System.out.println("\nBúsqueda de producto NO existente ");
        System.out.println(mapa.get(99));

        System.out.println("\ncontainsKey ");
        System.out.println("Existe key 3? " + mapa.containsKey(3));
        System.out.println("Existe key 50? " + mapa.containsKey(50));

        System.out.println("\nActualizar producto existente (key=2)");
        mapa.put(2, "Frijoles", 20.00);
        System.out.println(mapa.get(2));

        System.out.println("\nEliminar producto");
        mapa.remove(4);
        mapa.remove(99);

        mapa.printAll();
    }
}

/*
Análisis
1.	¿Qué es una colisión?
Es cuando dos claves o keys producen el mismo índice al aplical la función hash.

2.	¿Cómo la resolvió en su implementación?
Con una linkedList para que con cada colisión el nuevo elemento se agregue al final de
la lista.

3.	¿Cuál es la complejidad promedio de búsqueda?
O(1)

4.	¿Qué pasaría si la tabla se llena demasiado?
Baja el rendimiento ya que las listas de cada índice crecen mucho.

 */
