import java.util.ArrayList;
class ListNode {
    int val;
    ListNode next;
    ListNode() {}
    ListNode(int val) { this.val = val; }
    ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }
    //@Override
    //public String toString() {
    //    System.out.print("[" + val);
    //    if (this instanceof ListNode) {
    //        System.out.print("," + next.val);
    //    }
    //    return "]";
    //}
}
class Solution1 {
    public static void main(String[] args) {
        // LinkedList l1: [2,4,3]
        ListNode l1 = new ListNode(2);
        ListNode l11 = new ListNode(4);
	l1.next = l11;
	ListNode l12 = new ListNode(3);
	l11.next = l12;
        // LinkedList l2: [5,6,4]
	ListNode l2 = new ListNode(5);
	ListNode l21 = new ListNode(6);
	l2.next = l21;
	ListNode l22 = new ListNode(4);
	l21.next = l22;
        ListNode newListNode = addTwoNumbers(l1, l2);
        System.out.print("\n");
        System.out.print("[" + newListNode.val);
        newListNode = newListNode.next;
        while (newListNode != null) {
            System.out.print("," + newListNode.val);
            newListNode = newListNode.next;
        }
        System.out.print("]\n");
    }
    public static ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        int count1 = 0;
        int count2 = 0;
        int officialCount = 0;
        int loopCount = 0;
        int lowerBound;
        ArrayList<Integer> num1 = new ArrayList<>();
        ArrayList<Integer> num2 = new ArrayList<>();
        ArrayList<Integer> limitList;
        while (l1 != null) {
            num1.add(l1.val);
            l1 = l1.next;
            count1 += 1;
        }
        officialCount = count1;
        lowerBound = count1;
        limitList = num1;
        while (l2 != null) {
            num2.add(l2.val);
            l2 = l2.next;
            count2 += 1;
        }
        if (count2 < count1) {
            lowerBound = count2;
        }
        else if (count2 > count1) {
            officialCount = count2;
            limitList = num2;
        }
        ArrayList<Integer> sum = new ArrayList<>();
        boolean prevGreaterThanOrEqualTo10 = false;
        int value1;
        int value2 = 1;
        while (officialCount > 0) {
            if (loopCount < lowerBound) {
                // Max sum is 18
                if (num1.get(loopCount) + num2.get(loopCount) >= 9 && prevGreaterThanOrEqualTo10) {
                    if (num1.get(loopCount) + num2.get(loopCount) == 9) {
                        sum.set(loopCount, 0);
                    }
                    else {
                        value1 = (num1.get(loopCount) + num2.get(loopCount)) % 10;
                        sum.set(loopCount, value1 + sum.get(loopCount));
                    }
                    sum.add(value2);
                }
                else if (num1.get(loopCount) + num2.get(loopCount) >= 10) {
                    value1 = (num1.get(loopCount) + num2.get(loopCount)) % 10;
                    sum.add(value1);
                    sum.add(value2);
                    prevGreaterThanOrEqualTo10 = true;
                }
                else {
                    value1 = num1.get(loopCount) + num2.get(loopCount);
                    if (prevGreaterThanOrEqualTo10) {
                        sum.set(loopCount, value1 + sum.get(loopCount));
                    }
                    else {
                        sum.add(value1);
                    }
                    prevGreaterThanOrEqualTo10 = false;
                }
            }
	    // Logic rearrangement
            else if (prevGreaterThanOrEqualTo10) {
                if (limitList.get(loopCount) == 9) {
                    sum.set(loopCount, 0);
                    sum.add(value2);
                }
                else {
                    value1 = limitList.get(loopCount) + sum.get(loopCount);
                    sum.set(loopCount, value1);
                    prevGreaterThanOrEqualTo10 = false;
                }
            }
            else {
                value1 = limitList.get(loopCount);
                sum.add(value1);
            }
            loopCount += 1;
            officialCount -= 1;          
        }
        ListNode newListNode = new ListNode();
        ListNode head = newListNode;
        for (int i = 0; i < sum.size(); i += 1) {
            newListNode.val = sum.get(i);
            if (i < sum.size() - 1) {
                newListNode.next = new ListNode();
                newListNode = newListNode.next;
            }
        }
        newListNode = head;
        return newListNode;
    }
}
