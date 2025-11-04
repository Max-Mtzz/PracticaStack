import java.util.Arrays;

public class ArrayStack<T> implements MyStack<T> {
     
    private Object[] data;
    private int Top; 

    public ArrayStack(){ 
          this(10);
    }

    public ArrayStack(int initialCapacity){
         this.data = new Object[initialCapacity];
         // Top se inicializa en 0 por defecto
    }
    
    @Override
    public void push(T value) {
        // CORRECCIÓN 1: Verificar capacidad ANTES de insertar
        addCapacity(); 
        this.data[Top++]=value; 
    }

    @Override
    public T pop() {
        if(isEmpty()){
            System.out.println("No hay elementos en la Stack");
            return null;
        }
        T value = (T) data[--Top]; 
        data[Top] = null;
        return value;
    }

    @Override
    public T peek() {
        if (isEmpty()) {
            System.out.println("La pila esta vacia no puedes retonar un elemento mi amor");
            return null;
        }
        // CORRECCIÓN 2: El elemento superior está en (Top - 1)
        return (T) data[Top - 1]; 
    }

    @Override
    public boolean isEmpty() {
        return Top == 0;
    }

    @Override
    public int size() {
       return Top;
    }

    @Override
    public void clear() {
        for (int i = 0; i < Top; i++) {
            data[i] = null;
        }
        // CORRECCIÓN 3: Resetear el contador
        Top = 0; 
    }
    
    public void addCapacity(){
        if (Top == data.length) { 
            int newCap = data.length*2;
            data = Arrays.copyOf(data, newCap);
        }
    }

    @Override
    public void printStack() {
        if (isEmpty()) {
            System.out.println("No hay elementos en la lista");
            return;
        }
        for (int i = Top - 1 ; i >= 0 ; i-- ) {
            System.out.println(data[i]);
        }
    }

   
    public static boolean isPalindrome(String text) {
        
        //  Limpiar el String
        String cleanedText = text.replaceAll("[^a-zA-ZáéíóúÁÉÍÓÚñÑ]", "").toLowerCase();

        if (cleanedText.length() <= 1) {
            return true;
        }

        // 2. Crear la pila
        MyStack<Character> stack = new ArrayStack<>(cleanedText.length());

        // 3. Empujar (Push) todos los caracteres a la pila
        for (int i = 0; i < cleanedText.length(); i++) {
            stack.push(cleanedText.charAt(i));
        }

        // 4. Sacar (Pop) y comparar
        for (int i = 0; i < cleanedText.length(); i++) {
            char originalChar = cleanedText.charAt(i);
            char stackChar = stack.pop();

            if (originalChar != stackChar) {
                return false;
            }
        }

        // Si el bucle termina, es un palíndromo
        return true;
    }
}