package Exception;
import java.util.*;
// public class age {
//     public static void main(String []args){
//             int age=16;
// try{
//        if(age<18){
//             throw new ArithmeticException("age error");
//         }
//     }
//     catch(ArithmeticException e){
//         System.out.println(e);
//     }
//     // System.out.println("age is allowed");
//     // System.out.println("hey");
//     // System.out.println("hello");
//  }
// }
public class age {
        static void fun(){    
        int age=16;
            if(age<18){
                throw new ArithmeticException("age error");
            }
            System.out.println("age is allowed");
        }
     public static void main(String args[]){
        try{
            fun();
        }
        catch(ArithmeticException e){
            System.out.println(e);
        }
        System.out.println("hey");
    }
}