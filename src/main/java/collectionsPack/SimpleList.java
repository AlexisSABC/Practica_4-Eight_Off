package collectionsPack;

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

    @Override
    public String toString(){
        String allData = "";

        SimpleNode<T> n = start;
        while(n != null){
            allData =  allData + n.getData() + "\n";
            n = n.getNext();
        }

        return allData;
    }
}