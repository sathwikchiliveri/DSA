import java.util.*;
public class firstrepeatingelement
{
	public static void main(String[] args) {
	int []arr={1,2,3,4,5,1,6,7,8};
	HashSet<Integer> set = new HashSet<>();
	boolean flag=true;
	for(int i:arr)
	if(set.contains(i)){
	   flag=false;
	    System.out.println(i +  "is the repeating element");
	   break;
	}else
	  set.add(i);
	  System.out.println(set);
	  if(flag){
	      System.out.println("no duplicates exists an array");
	  }  
	}
}
