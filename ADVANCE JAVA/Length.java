 /*public class Length {
    public static void main(String[] args) {
        String str = "Hello, World!";
        int length = str.length();
        System.out.println("Length of the string: " + length);
    } 
    
}*/
public class Length {
    public static void main(String[] args) {
        String str = null;
        int length = str.length();
       
    
    try{
        
        System.out.println("Length of the string: " + length);
    }
    catch(NullPointerException e){
        System.out.println("String is null, cannot determine length.");
    }
}
}   
