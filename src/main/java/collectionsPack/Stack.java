package collectionsPack;

public class Stack<T> {
    //Atributos de Pila
    private T[] stack;
    private int top;
    private int size;

    //Constructor que define longitud de pila
    public Stack(int size){
        stack = (T[]) new Object[size];
        top = -1;
        this.size = size;
    }

    //Agregar elemento a la pila
    public void push(T item){
        if(isFull()){
            System.out.println("Overflow");
        }else{
            top++;
            stack[top] = item;
        }
    }

    //Eliminar el ultimo elemento de la pila
    public T pop(){
        T item = null;

        if(isEmpty()){
            System.out.println("Underflow");
        }else{
            item = stack[top];
            top--;
        }

        return item;
    }

    //Ver el ultimo elemento de la pila sin eliminarlo
    public T peek(){
        T item = null;

        if(isEmpty() == false){
            item = stack[top];
        }

        return item;
    }

    //Agregar pila de elementos
    public void addAll(Stack<T> external){
        for(int i = 0; i < external.getSize(); i++){
            push(external.stack[i]);
        }
    }

    //Obtener elementos sin eliminarlos
    public T getItem(int position){
        if((position < 0) || (position > top)){
            return null;
        }

        return stack[position];
    }

    //Determinar si la pila esta llena
    private boolean isFull(){
        return top == (stack.length - 1);
    }

    //Determinar si la pila esta vacia
    public boolean isEmpty(){
        return top == -1;
    }

    //Devolver longitud de la pila
    public int getSize(){
        return top + 1;
    }
}