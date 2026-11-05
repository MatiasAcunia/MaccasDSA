package dev.maccas.dsa.learning;
import java.util.NoSuchElementException;

class NodoQueue {
    public int dato;
    public NodoQueue sig;

    public NodoQueue(int dato){

        this.dato = dato;
        this.sig = null;
    }
};

class Queue {
    private NodoQueue top;
    private NodoQueue end;
    private int tam;

    Queue(){

        this.top = null;
        this.end = null;
        this.tam = 0;
    }

    void enqueue(int dato){

        NodoQueue nuevo = new NodoQueue(dato);
        nuevo.sig = this.end;
        if(this.end != null) {
        
            this.end = nuevo;
       }else{

            this.end = nuevo;
            this.top = nuevo;
       }
        this.tam++; 
    }

    int dequeue(){

        if (this.top != null){

            int temp = this.top.dato;
            this.top = this.top.sig;
            this.tam--;
            return temp;
        }else {

            throw new NoSuchElementException("La queue está vacía");

        }
    }
    
    int peek(){

        if (this.top != null){

            return this.top.dato;
        }else {

            throw new NoSuchElementException("La queue está vacía");
        }
    }

    boolean isEmpty(){

        return (this.top == null);
    }

    int size(){

        return this.tam;
    }
}
