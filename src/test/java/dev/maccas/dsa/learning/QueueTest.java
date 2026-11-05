package dev.maccas.dsa.learning;
import java.util.NoSuchElementException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.NoSuchElementException;
import java.sql.Time;


public class QueueTest {
    
    @Test
    public void queueNuevaEstaVacia(){

        Queue nuevo = new Queue();

        assertTrue(nuevo.isEmpty());
    }

    @Test
    public void enqueueAumentaElTamanio(){

        Queue nuevo = new Queue();

        nuevo.enqueue(2);

        assertEquals(1, nuevo.size());
    }

    @Test
    public void dequeueRespetaOrdenFIFO(){
    
        Queue nuevo = new Queue();

        nuevo.enqueue(2);
        nuevo.enqueue(4);
        nuevo.enqueue(3);

        assertEquals(2, nuevo.dequeue());
        assertEquals(3, nuevo.dequeue());
        assertEquals(4, nuevo.dequeue());
    }

       

    @Test
    public void peekNoEliminaElemento(){
    
        Queue nuevo = new Queue();

        nuevo.enqueue(2);
        nuevo.enqueue(4);
        nuevo.enqueue(3);

        assertEquals(2, nuevo.peek());
        assertEquals(2, nuevo.peek());
        assertEquals(4, nuevo.size());
    }

    @Test
    public void secuenciaMixtaCoherente(){

        Queue nuevo = new Queue();
        assertTrue(nuevo.isEmpty());
        
        nuevo.enqueue(2);
        nuevo.enqueue(3);
        nuevo.enqueue(4);

        assertEquals(2, nuevo.peek());
        assertEquals(2, nuevo.peek());
        assertEquals(3, nuevo.size());

        nuevo.enqueue(20);
        assertEquals(2, nuevo.dequeue());
        assertEquals(3, nuevo.dequeue());
        assertEquals(4, nuevo.peek());
        assertEquals(2, nuevo.size());

        assertTrue(nuevo.size() > 0);
        nuevo.enqueue(60);
        nuevo.enqueue(50);
        nuevo.enqueue(40);
        nuevo.enqueue(30);

        assertEquals(4, nuevo.peek());
        assertEquals(6, nuevo.size());
    }
}
