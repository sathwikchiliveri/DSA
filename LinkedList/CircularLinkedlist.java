package LinkedList;
class node{
    int data;
    node next;
    node root;
    node(int n){
        this.data=n;
        this.next=root;
    }
}
class CircularLinkedlist{
    node root;
    void add(int data){
          node n =new node(data);
          root=n;
          n.next=root;
      return;
    }
    void display(){
        node x=root;
        if(x==null){
      System.out.println("empty");
        return;}
        do{
            System.out.print(x.data+" ");
            x=x.next;
        }
        while(x!=root);
        System.out.println();
    }
   
    void insert(int data){
        if(root==null){
            node n =new node(data);
            root=n;
            n.next=root;
        
        return;}
        node x=root;
        while(x.next!=root){
            x=x.next;
        }
        node n =new node(data);
            x.next=n;
            n.next=root;
    }
    void insertpos(int idx,int data){
        if(idx==0){
            node x=root;
            node n =new node(data);
            n.next=x;
            while(x.next!=root){
             x=x.next;
            }
            x.next=n;
            root=n;
        return;
    }
        node x=root;
        node n=new node(data);
        while(idx>1){
            x=x.next;
           idx=idx-1;
        }
        node temp=x.next;
          x.next=n;
          n.next=temp;
    }
        void deletepos(int idx){
        node x =root;
            if(idx==0){
                if(root==null){
                    return;
                }
                if(root.next==root){
                    root=null;
                    return;
                }
                while(x.next!=root){
                    x=x.next;
                }
                x.next=root.next;
            root=root.next;
            return;
            }
            
            while(idx>1&&x.next!=root){
                x=x.next;
                idx=idx-1;
            }
            if(x.next!=root){
            x.next=x.next.next;
            }
        }
    public static void main(String []args){
        CircularLinkedlist l= new CircularLinkedlist();
        l.add(10);
        //  System.out.println(l.root.data);
        //  System.out.println(l.root.next.data);"
        l.insert(20);
        l.display();
        l.insertpos(0,5);
        l.display();
        l.insertpos(2, 15);
        l.display();
        l.insertpos(3,18);
        l.display();
        l.deletepos(0);
        l.display();
        l.deletepos(2);
        l.display();
    }

}