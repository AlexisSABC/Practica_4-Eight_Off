package collectionsPack;

import logicPack.Card;

public class SimpleList<T> {
    private SimpleNode<T> start;

    public SimpleList(){
        start = null;
    }

    //Insertar dato al inicio
    public void addStart(T data){
        SimpleNode<T> n = new SimpleNode<>(data);
        n.setNext(start);
        start = n;
    }

    //Insertar dato al final
    public void addEnd(T data){
        SimpleNode<T> n = new SimpleNode<>(data);
        if(start == null){
            n.setNext(start);
            start = n;
        }else{
            SimpleNode<T> r = start;
            while(r.getNext() != null){
                r = r.getNext();
            }
            r.setNext(n);
            n.setNext(null);
        }
    }

    //Eliminar dato del inicio
    public T removeStart(){
        if(start == null){
            return null;
        }else{
            SimpleNode<T> n = start;
            start = start.getNext();
            return n.getData();
        }
    }

    //Eliminar dato del final
    public T removeEnd(){
        T item = null;
        if(start == null){
            return null;

        }else{
            if(start.getNext() == null){
                item = start.getData();
                start = null;
            }else{
                SimpleNode<T> r = start;
                SimpleNode<T> a = r;
                while(r.getNext() != null){
                    a = r;
                    r = r.getNext();
                }
                item = a.getNext().getData();
                a.setNext(null);
            }
        }

        return item;
    }

    //Eliminar un elemento de la lista
    public T remove(int index) {
        SimpleNode<T> current = start;
        T item = null;

        if (index == 0) {
            item = start.getData();
            start = start.getNext();
        } else {
            SimpleNode<T> prev = null;
            for (int i = 0; i < index; i++) {
                prev = current;
                current = current.getNext();
            }
            item = current.getData();
            prev.setNext(current.getNext());
        }

        return item;
    }

    //Devolver un elemento cualquiera
    public T getItem(int index){
        T item = null;

        if(start != null){
            SimpleNode<T> n = start;
            for(int i = 0; i <= index; i++){
                item = n.getData();
                n = n.getNext();
            }
        }

        return item;
    }

    //Devolver el dato del primer item
    public T getStart(){
        return start.getData();
    }

    //Devolver primer item
    public SimpleNode<T> getFirstNode(){
        return start;
    }

    //Longitud de lista
    public int size(){
        int size = 0;

        SimpleNode<T> n = start;
        while(n != null){
            size++;
            n = n.getNext();
        }

        return size;
    }

    @Override
    public String toString(){
        String allData = "";

        SimpleNode<T> n = start;
        while(n != null){
            allData =  allData + n.getData() + " ";
            n = n.getNext();
        }

        return allData;
    }
}