class Node
{
    String data;
    Node next;
    Node(String data)
    {
        this.data=data;
        this.next=null;
    }
}
public class linked1 {
    private Node head;
    private Node currNode;
    public linked1()
    {
        this.head=null;
    }

    public static void main(String args[])
{
    linked1 list=new linked1();
    list.addfirst("a");
    list.addfirst("is");
    list.printList();
    list.addLast("This");
    list.printList();


}
public void addfirst(String data)
{
    Node newNode=new Node(data);
    if(head == null)
    {
        head=newNode;
        return;

    }
    newNode.next=head;
    head=newNode;

}
public void addLast(String data)
{
    Node newNode=new Node(data);
    if(head ==null)
    {
        head=newNode;
        return;
    }
    while(currNode.next!=null)
    {
        currNode=currNode.next;
        
    }
    currNode=currNode.next;

}

public void printList()
{
    if(head==null){
        System.out.println("List is Empty");
        return;
    }
    Node currNode=head;
    while(currNode!=null)
    {
        System.out.println(currNode.data+"->");
        currNode=currNode.next;
    
    }
}
}




