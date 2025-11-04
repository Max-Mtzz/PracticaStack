public class App {
    public static void main(String[] args) throws Exception {
        
    
        System.out.println("--- Prueba de Stack ---");
        ArrayStack<Integer> myStack = new ArrayStack<>();
        myStack.push(2);
        myStack.push(3);
        myStack.push(1);
        myStack.printStack(); 
        myStack.clear();
        System.out.println("------------------------------");
        myStack.printStack(); 

        System.out.println("\n--- Prueba de Palindromos ---");

        String p1 = "Anita lava la tina";
        String p2 = "Hola";
        String p3 = "A man, a plan, a canal: Panama";
        String p4 = "No lemon, no melon";

    
        System.out.println("'" + p1 + "' -> " + ArrayStack.isPalindrome(p1)); // true
        System.out.println("'" + p2 + "' -> " + ArrayStack.isPalindrome(p2)); // false
        System.out.println("'" + p3 + "' -> " + ArrayStack.isPalindrome(p3)); // true
        System.out.println("'" + p4 + "' -> " + ArrayStack.isPalindrome(p4)); // true
    }

    
}