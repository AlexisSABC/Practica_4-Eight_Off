package collectionsPack;

public class DoubleNode<T> {
    //Atributos
    private T data;
    private DoubleNode<T> previous;
    private DoubleNode<T> next;

    //Crear DoubleNode
    public DoubleNode(T data){
        this.data = data;
        this.previous = null;
        this.next = null;
    }

    //Getters
    public T getData(){
        return this.data;
    }

    public DoubleNode<T> getPrevious(){
        return this.previous;
    }

    public DoubleNode<T> getNext(){
        return this.next;
    }

    //Setters
    public void setData(T data){
        this.data = data;
    }

    public void setPrevious(DoubleNode<T> previous){
        this.previous = previous;
    }

    public void setNext(DoubleNode<T> next){
        this.next = next;
    }
}
