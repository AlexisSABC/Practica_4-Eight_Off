package collectionsPack;

public class DoubleCircleList<T> {
    //Atributos
    private DoubleNode<T> start;
    private DoubleNode<T> end;

    //Agregar al inicio
    public void addStart(T data){
        DoubleNode<T> n = new DoubleNode<>(data);
        if(start == null){
            start = n;
            end = n;

            n.setNext(start);
            n.setPrevious(start);
        }else{
            n.setNext(start);
            start.setPrevious(n);
            start = n;
            end.setNext(start);
            n.setPrevious(end);
        }
    }

    //Agregar al final
    public void addEnd(T data){
        DoubleNode<T> n = new DoubleNode<>(data);
        if(start == null){
            start = n;
            end = n;

            n.setNext(start);
            n.setPrevious(start);
        }else{
            n.setNext(start);
            start.setPrevious(n);
            end.setNext(n);
            n.setPrevious(end);
            end = n;
        }
    }

    //Eliminar de inicio
    public T removeStart(){
        T data = null;
        if(start == null){
            System.out.println("Lista Vacia");
        }else{
            if(start == end){
                data = start.getData();
                start = null;
                end = null;
            }else{
                data = start.getData();
                end.setNext(start.getNext());
                start = start.getNext();
                start.setPrevious(end);
            }
        }
        return data;
    }

    //Eliminar de final
    public T removeEnd(){
        T data = null;
        if(start == null){
            System.out.println("Lista Vacia");
        }else{
            if(start == end){
                data = start.getData();
                start = null;
                end = null;
            }else{
                data = end.getData();
                DoubleNode<T> r = end.getPrevious();
                r.setNext(start);
                start.setPrevious(r);
                end = r;
            }
        }
        return data;
    }

    //Eliminar un elemento cualquiera
    public T remove(int index){
        T data = null;

        if(start != null){
            DoubleNode<T> n = start;
            for(int i = 0; i <= index; i++){
                //Elemento encontrado
                if(i == index){
                    data = n.getData();
                    if(n.getNext() == n){
                        start = null;
                    }else{
                        n.getPrevious().setNext(n.getNext());
                        n.getNext().setPrevious(n.getPrevious());
                        if(n == start){
                            start = n.getNext();
                        }
                    }
                }

                //Tomar siguiente elemento
                n = n.getNext();
            }
        }

        return data;
    }

    //Obtener longitud de lista
    public int size(){
        int size = 0;

        if(start != null){
            DoubleNode<T> n = start;
            do {
                size++;
                n = n.getNext();
            } while (n != start);
        }

        return size;
    }

    @Override
    public String toString(){
        String allData = "";

        if(start != null){
            DoubleNode<T> n = start;
            do {
                allData = allData + n.getData();
                n = n.getNext();
                if (n != start) {
                    allData = allData + "\n";
                }
            } while (n != start);
        }

        return allData + "";
    }
}
