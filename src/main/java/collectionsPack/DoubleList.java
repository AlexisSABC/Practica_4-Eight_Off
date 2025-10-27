package collectionsPack;

public class DoubleList<T> {
    //Atributos de Lita Doble
    private DoubleNode<T> start;

    //Insertar inicio
    public void addStart(T data){
        DoubleNode<T> n = new DoubleNode<>(data);
        n.setNext(start);
        n.setPrevious(null);

        if(start != null){
            start.setPrevious(n);
        }

        start = n;
    }

    //Insertar final
    public void addEnd(T data){
        DoubleNode<T> n = new DoubleNode<>(data);
        n.setNext(null);

        if(start == null){
            n.setPrevious(start);
            start = n;
        }else{
            DoubleNode<T> r = start;
            while(r.getNext() != null){
                r = r.getNext();
            }
            r.setNext(n);
            n.setPrevious(r);
        }
    }

    //Eliminar inicio
    public T removeStart(){
        T deleted = null;

        if(start == null){
            System.out.println("Lista vacia");
        }else{
            if(start.getNext() == null){
                deleted = start.getData();
                start = null;
            }else{
                start = start.getNext();
                start.setPrevious(null);
            }
        }

        return deleted;
    }

    //Eliminar final
    public T removeEnd(){
        T deleted = null;

        if(start == null){
            System.out.println("Lista vacia");
        }else{
            if(start.getNext() == null){
                deleted = start.getData();
                start = null;
            }else{
                DoubleNode<T> r = start;
                while(r.getNext() != null){
                    r = r.getNext();
                }
                deleted = r.getData();
                r.getPrevious().setNext(null);
            }
        }

        return deleted;
    }

    //Recorrer lista
    @Override
    public String toString(){
        String allData = "";

        if(start == null){
            System.out.println("Lista Vacia");
            allData = null;
        }else{
            DoubleNode<T> r = start;
            while(r != null){
                allData = allData + r.getData() + "\n";
                r = r.getNext();
            }
        }

        return allData;
    }

    //Obtener longitud
    public int size(){
        int size = 0;

        DoubleNode<T> n = start;
        while (n != null) {
            size++;
            n = n.getNext();
        }

        return size;
    }

    //Obtener elementos especifico
    public T get(int index){
        T item = null;

        if((index >= 0) && (index < size())){
            DoubleNode<T> n = start;
            for(int i = 0; i < index; i++){
                n = n.getNext();
            }
            item = n.getData();
        }

        return item;
    }
}