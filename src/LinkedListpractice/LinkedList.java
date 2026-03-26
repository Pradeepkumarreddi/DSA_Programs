package LinkedListpractice;
class Node{
	int data;
	Node next;//since the next element is also a node it should be refer as  Node
	public Node(int data) {
		this.data=data;
		next=null;
	}
	
}


public class LinkedList {
	Node head=null;
	public void add(int data) {
		Node newNode=new Node(data);
		Node current=head;
		//it refers that the first Node 
		//but here every node we are adding will be referring to head we should not do that so we checks if the head is null then only we 
		//we refer head to newNode
		if(head==null) {
		head=newNode;
		}
		//if condition is failed that means already the first node is there and it is referred to head so 
		//next we have to do is current ref/next should be the next node
		//we need current to refer to the next address
		else {
			//when we did this only second node address will be stored int first node so now we add another node it again refers to same
			current.next=newNode;
			
		}
		
	}

}
