// Online Java Compiler
// Use this editor to write, compile and run your Java code online

class Main {
    public static void main(String[] args) {
        // System.out.println("Try programiz.pro");
        // String s = "Raj";
        // System.out.println(s.length());
        
        // access
        // char arr[] = {'r', 'a', 'j'};
        // System.out.println(arr[0]);
        // System.out.println(arr[1]);
        // System.out.println(arr[2]);
        
        //traverse
        // String s = "raj";
        // for(int i=0; i<s.length(); i++){
        //     System.out.println(s.charAt(i));
        // }
        
        // subtring
        // String s = "STRIVER";
        // System.out.println(s.substring(2, 5));
        
        // change in string
        String s = "raj";
        char[] arr = s.toCharArray(); // convert to char array
        arr[0] = 'A'; // change first character
        s = new String(arr); // convert back to string
        System.out.println(s);
        
    }
}