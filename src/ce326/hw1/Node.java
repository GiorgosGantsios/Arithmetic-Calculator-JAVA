package ce326.hw1;

public class Node{
    String data;                                    // a (binary) tree node contains a (sub)string and
    Node left;                                      // nodes to chlidren
    Node right;

    // NODE CONTSRUCTOR
    public Node(String newData){
        this.data = newData;
        this.left = null;
        this.right = null;
    }

    public boolean isLeaf(){
        return (this.left == null && this.right == null);
    }

    // build binary tree given expression recursively
    public void buildSubtreeRecursively(String expressionIn){
        
        if(expressionIn == null || expressionIn.equals(""))
            return;

        ExpressionSeperation mySeperator = new ExpressionSeperation(expressionIn);              // seperate given expression
        
        this.data = mySeperator.expressionRoot;
        
        if(mySeperator.expressionLeft != null && ! mySeperator.expressionLeft.equals("")){
            this.left = new Node(mySeperator.expressionLeft);                                   // give left expression to child
            this.left.buildSubtreeRecursively(mySeperator.expressionLeft);                      // build left subtree
        }

        if(mySeperator.expressionRight != null && ! mySeperator.expressionRight.equals("")){
            this.right = new Node(mySeperator.expressionRight);                                 // give right expression to child
            this.right.buildSubtreeRecursively(mySeperator.expressionRight);                    // build right subtree
        }

        return;
    }
}
