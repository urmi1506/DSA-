package Trees;

import java.util.ArrayList;
import java.util.List;

class ListNode {
        int data;
        ListNode left, right;

        ListNode(int data) {
            this.data = data;
            left = right = null;
        }
    }
public class RightViewBT {
    public static List<Integer> rightSideView(ListNode root) {
        List<Integer> res =new ArrayList<>();
        rightView(root , res , 0);
        
    return res;        
    }
    public static void rightView(ListNode curr , List<Integer> res , int currLevel){
        if(curr == null) return;
        
        //Root -- right -- left
        if(currLevel == res.size()) {
            res.add(curr.data);
        }
        rightView(curr.right , res ,currLevel + 1);
        rightView(curr.left , res , currLevel+1);
    }
    public static void main(String[] args) {
        ListNode root = new ListNode(1);
        root.left = new ListNode(2);
        root.right = new ListNode(3);
        root.right.right = new ListNode(4);
        root.left.right = new ListNode(5);
        root.right.right.right = new ListNode(6);

        System.out.println(rightSideView(root));
    }
}
