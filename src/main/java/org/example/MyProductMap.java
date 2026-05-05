package org.example;
import java.util.LinkedList;
import java.util.List;

public class MyProductMap {

    private final int MAX_SIZE = 1_001;
    private List<Producto>[] hashTable;
    private int size;

    public MyProductMap() {
        hashTable = new List[MAX_SIZE];
        size = 0;
    }

    public void put(int codigo, String nombre, double precio) {
        Producto producto = new Producto(codigo, nombre, precio);

        int hashedKey = producto.hashCode();

        if  (hashTable[hashedKey] == null) {
            hashTable[hashedKey] = new LinkedList<Producto>();
        }

        for (Producto product : hashTable[hashedKey]) {
            if (product.getCodigo() == codigo) {
                product.setNombre(nombre);
                product.setPrecio(precio);
                return;
            }
        }

        hashTable[hashedKey].add(new Producto(codigo, nombre, precio));
    }

    public Producto get(int codigo) {
        int hashedKey = hash(codigo);

        if (hashTable[hashedKey] == null) {
            return null;
        }

        for (Producto product : hashTable[hashedKey]){
                if(product.getCodigo() == codigo){
                    return product;
                }
        }
        return null;
    }

    public void remove(int codigo) {
        int hashedKey = hash(codigo);

        if (hashTable[hashedKey] == null) {
            return;
        }

        for (Producto product : hashTable[hashedKey]){
            if (product.getCodigo() == codigo) {
                hashTable[hashedKey].remove(product);
                return;
            }
        }
    }

    public boolean containsKey (int codigo) {
        int hashedKey = hash(codigo);

        if (hashTable[hashedKey] == null) {
            return false;
        }
        for (Producto product : hashTable[hashedKey]){
            if (product.getCodigo() == codigo) {
                return true;
            }
        }
        return false;
    }

    public void printAll(){
        for  (List <Producto> l : hashTable){
            if (l != null){
                for (Producto product : l){
                    System.out.println(product);
                }
            }
        }
    }

    public int hash(int key){
        return key % hashTable.length;
    }
}
