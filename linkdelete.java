class Solution
{
    static void linkdelete(Node head, int M, int N)
    {
        // your code here
        int countM=0,countN=0;
        Node prev=null;
        Node curr=head;
        while(curr!=null)
        {
            Node ref=curr.next;
            countM++;
            if(countM==M)
            {
                while(ref!=null && countN<N)
                {
                    countN++;
                    ref=ref.next;
                }
                countM=0;
                countN=0;
            }
            prev=curr;
            curr.next=ref;
            curr=curr.next;
        }
    }
}
