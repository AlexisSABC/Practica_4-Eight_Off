package collectionsPack;

public class SimpleNode<T> {
    private T data;
    private SimpleNode<T> next;

    public SimpleNode(T data){
        this.data = data;
    }

    public T getData(){
        return data;
    }

    public void setNext(SimpleNode<T> next){
        this.next = next;
    }

    public SimpleNode<T> getNext(){
        return next;
    }
}