public class Main{
    public static void main(String[] args) {
        LinkedList<Integer> list = new LinkedList();
        list.append(4);//0
        list.append(2);//1
        list.append(3);//2
        System.out.println();
        list.showELements();
        System.out.println(list.additionOfAllElements());

    }
}