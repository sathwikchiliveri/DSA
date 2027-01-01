package Exception;
class Exception{
public static void main(String args[]){
    int a[]={1,2,3};
    String s=null;
try{
    // System.out.println(10/0);
    // System.out.println(a[3]);
    System.out.println(s.length());
}catch(NullPointerException e){
    System.out.println(e);  
}
catch(ArrayIndexOutOfBoundsException e){
    System.out.println(e);  
}
catch(ArithmeticException e){
    System.out.println(e);  
    System.out.println("Exception handled");
}
System.out.println("hey");
}
}
