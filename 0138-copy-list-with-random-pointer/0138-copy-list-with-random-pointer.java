/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node deepCopy(Node head1)
    {
        Node head2=new Node(-1);
        Node temp1=head1;
        Node temp2=head2;
        while(temp1!=null)
        {
            Node t=new Node(temp1.val);
            temp2.next=t;
            temp2=temp2.next;
            temp1=temp1.next;
        }
        return head2.next;
    }
    public void joinll(Node head1,Node head2)
    {
        Node t1=head1,t2=head2;
        Node d=new Node(-1);
        Node t=d;
        while(t2!=null)
        {
            t.next=t1;
            t1=t1.next;
            t=t.next;

            t.next=t2;
            t2=t2.next;
            t=t.next;
        }

    }
    public void ran(Node h1,Node h2)
    {
        Node t1=h1;
        Node t2=h2;
        while(t1!=null && t2!=null)
        {
            if(t1.random==null) t2.random=null;
            else t2.random=t1.random.next;
            t1=t1.next.next;
            if(t2.next!=null) t2=t2.next.next;
        }
    }
    public Node split(Node h1)
    {
        Node d1=new Node(-1);
        Node t1=d1;
        Node d2=new Node(-1);
        Node t2=d2;
        Node t=h1;
        while(t!=null)
        {
            t1.next=t;
            t=t.next;
            t1=t1.next;

            t2.next=t;
            t=t.next;
            t2=t2.next;
        }
        t1.next=null;
        return d2.next;
    }
    


    public Node copyRandomList(Node head) {
        Node head2=deepCopy(head);
        joinll(head,head2);
        ran(head,head2);
        return split(head);
    
    }
}