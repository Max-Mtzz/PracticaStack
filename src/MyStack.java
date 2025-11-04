public interface MyStack<T> { //Convertir  a generico
      
void push(T value);

T pop();
T peek();
boolean isEmpty();
int size();
void clear();
void printStack();


}