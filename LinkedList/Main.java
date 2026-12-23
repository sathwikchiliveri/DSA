package LinkedList;
class node{
    int data;
    node add;
    node(int n){
        this.data=n;
        this.add=null;
    }
}
class LinkedList{
     node root;
    
    void add(int n){
         node p = new node(n);
        this.root=p;
       p.add=null;
        }
        void insertFirst(int data){
            node n1=new node(data);
           n1.add=root;
            root=n1;    
        }
        
        void insertLast(int data){
            node nl= new node(data);
            if(root==null){
                root=nl;
                return;
            }
            node x=root;
            while(x.add!=null){
                x=x.add;
            }
            x.add=nl;
            
        }
        int count(int target){ 
            int c=0;
            node x=root;
            if(root==null){
                return -1;
            }
            while(x!=null){
                if(x.data==target){ 
                c++;
                }   
                 x=x.add;

            }
       return c;}
       void removeFirst(){
        if(root==null){
            return ;
        }
        
       node x=root;
         root=root.add;
         x.add=null;   
    }
       void length(){
           int l=1;
           node x=root;
           while(x!=null){
               l++;
               x=x.add;
         }
         System.out.println(l);
       }
       
       void display(){
           node x=root;
           while(x!=null){
               System.out.print(x.data+" ");
               x=x.add;
           }
           System.out.println();
       }
       void search(int key){
        node x =root;
        while(x.data==key){
            System.out.println(key+"exists");
            return;
        }
        x=x.add;

       System.out.println(key+"notexists");
    }
    void remove(int index){
              if(index==0){
            node x=root;
                root=x.add;
                x.add=null;
                return;
              }
              node x=root;
        while(index>=1){
           x=x.add;

            index=index-1;
        }
        node temp =x.add;
        x.add=temp.add;
       temp.add=null;
    }
      void removed(int data){
        if(root.data==data){
          node x=root;
          root=root.add;
          x.add=null;
        }
        node x=root;
       while(x.add!=null){
        if(x.add.data==data){
            node temp=x.add;
            x.add=temp.add;
            temp.add=null;
        }
    }
    x=x.add;

    }
    void Selectionsort(){
        for(node i=root;i.add!=null;i=i.add){
            for(node j=i.add;j!=null;j=j.add){
                if(i.data>j.data){
                    int t=i.data;
                    i.data=j.data;
                    j.data=t;
                }
            }
        }
    }
    
    void Bubblesort(){
    
    }
    void Insertionsort(){

    }
    void insertposition(int k,int data){
       node x=root;
       if(k==0){
        node n=new node(data);
        n.add=root;
        root=n;
        return;
       }
       while(k>1){
         x=x.add;
         k=k-1;
       }
     node n =new node(data);
     n.add=x.add;
     x.add=n; 
     return;   
    }
    void CircularLL(){
        if(root==null){
            return;
        }
        node x=root;        
        while(x.add!=null){
            x=x.add;
        }
        x.add=root;
    
    }
}

public class Main
{
	public static void main(String[] args) {
	 LinkedList l = new LinkedList();
	 l.add(10);
	l.insertLast(20);
	 l.insertFirst(5);
     l.insertFirst(40);
     l.insertFirst(56);
	//  l.display();
	//  l.count(10);
	//  l.length();
     //l.search(5);
     //l.remove(2);
     l.Selectionsort();
    //  l.display();
     
	//  l.insertposition(0,4);
    //l.removeFirst();
    //  l.removed(20);
    // l.CircularLL();
    //  l.display();
    //  l.remove(0);
    // System.out.println( l.count(1));
    l.display();
	}
}
