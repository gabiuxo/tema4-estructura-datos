public class queque<E>{
    //atributos
    final int capacity = 10;
    private int size = 0;
    private E[] data; //arreglo para almacenar los elementos

    public void push(E value) {
        if (this.size == this.capacity) {
            System.out.println("Pila llena");
            return;
        }
        // almacenar el vlaue en la casilla actual
        this.data[this.size] = value;
        // incrementar el tamaño de la pila
        this.size++;
    }
    public E pop() {
        if (this.size == 0) {
            System.out.println("Pila vacia");
            return null;
        }
        // decrementar el tamaño de la pila
        this.size--;
        // retornar el valor de la casilla actual
        return this.data[this.size];
    }
    public E peek(){
        if (this.size == 0) {
            System.out.println("Pila vacia");
            return null;
        }
        return this.data[this.size - 1];
    }
}
