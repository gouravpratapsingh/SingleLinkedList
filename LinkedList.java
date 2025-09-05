public class LinkedList<T>{
    static {
        System.out.println("Linked list is created");
    }
    //initial size pof list
    private static int total=0;

    // class to create a node
    static class Node<T>{
        private T data;
        private Node next;
        public Node(T data) {
            this.data = data;
        }
    }
    private static Node first;

    // method to append the new node
    public void append(T data){
        total++;
        Node node = new Node(data);
        // case 1: if list is empty
        if (first==null){
            first = node;
            System.out.println("Element added successfully.");
            return;
        }
        // case 2: if list is not empty
        Node last=first;
        while(last.next!=null){
            last=last.next;
        }
        last.next=node;
        System.out.println("Element added successfully");
    }

    // method to print all element present in the list
    public void showELements(){
        System.out.println("Displaying Elements");
        System.out.println("===================");
        if (first==null){
            System.out.println("List is empty");
            return;
        }
        Node cur = first;
        System.out.print(cur.data);
        while(cur.next!=null){
            cur=cur.next;
            System.out.print("->"+cur.data);
        }
        System.out.println();
    }

    // method to get the size of the list
    public int size(){
        return total;
    }

    // method to check the presence of the element
    public boolean contains(T data){
        if (first==null){
            System.out.println("List is empty...");
            return false;
        }
        Node cur = first;
        while (cur.next!=null){
            if (cur.data==data) {
                System.out.println("Element is present in the list...");
                return true;
            }
            cur= cur.next;
        }
        System.out.println("Element is not present in the list...");
        return false;
    }

    // method to delete the element
    public boolean delete(T data){
        // if list is empty
        if (first==null){
            System.out.println("List is empty.");
            return false;
        }
        Node cur=first;
        Node pre=null;
        //to iterate and point to the node which holds the element
        while (cur!=null){
            if (cur.data==data){
                break;
            }
            pre=cur;
            cur=cur.next;
        }
        if (cur==null){
            return false;
        }

        //if element is present at the first
        if (first.data==data){
            System.out.println("First element");
            first=first.next;
            return true;
        }

        //if node is present at the last
        if (cur.next==null){
            pre.next=null;
            return true;
        }

        //if element is not first and the last element
        pre.next=cur.next;
        cur.next=null;
        return true;
    }

    // method to add the element in the list on the given index
    public boolean append(int index , T data){
        //if index is last
        if(index==size()){
            append(data);
            return true;
        }
        // if index is greater than size and smaller than 0
        if (index>(size()+1)||index<0)
            return false;
        // if index is 0
        if (index==0){
            addFirst(data);
            return true;
        }
        // if index is neither first or nor last
        Node pre = first;
        for (int i=1;i<index;i++){
            pre=pre.next;
        }
        Node node = new Node(data);
        Node cur=pre.next;
        pre.next=node;
        node.next=cur;
        return true;
    }

    // method to add the element at the first position
    public boolean addFirst(T data){
        if (first==null){
            append(data);
            return true;
        }
        Node node = new Node(data);
        Node cur=first;
        first=node;
        node.next=cur;
        return true;
    }

    // to remove the element by the index
    public boolean remove(int index) {

        if (first == null) {
            return false;
        }
        // for index 0
        if (index==0){
            first=first.next;
            return true;
        }

        if (index<0||index>(size()+1)){
            throw new IndexOutOfBoundsException("index :"+index+", size :"+size());
        }
        Node pre=first;
        for (int i=1;i<index;i++){
            pre=pre.next;
        }
        Node cur= pre.next;
        pre.next=cur.next;
        return true;
    }

    // to get the element by the index
    public T get(int index) {
        if (index<0||index>=size()){
            throw new IndexOutOfBoundsException("Given index :"+index+", size :"+size());
        }
        Node pre=first;
        for (int i= 0;i<index;i++){
            pre=pre.next;
        }
        return (T) pre.data;
    }

    // to replace the element by the index
    public T replace(int index, T data){
        if (first==null)
            throw new NullPointerException();
        if (index<0||index>=size()){
            throw new IndexOutOfBoundsException();
        }
        Node pre =first;
        for (int i=0;i<index;i++){
            pre=pre.next;
        }
        pre.data=data;
        return data;
    }

    // to replace the old data of the node with the new data
    public T set(T oldelement, T newElement){
        if (first==null)
            throw new NullPointerException();
        if (!contains(oldelement))
            throw new NullPointerException();
        Node pre=first;
        while (pre.data != oldelement){
            pre=pre.next;
        }
        pre.data=newElement;
        return oldelement;
    }

    public int additionOfAllElements(){
        int res =0,i=1;
        Node cur = first;
        while (cur!=null){
            res += (int)cur.data * i;
            i*=10;
            cur=cur.next;
        }
        return res;
    }
}