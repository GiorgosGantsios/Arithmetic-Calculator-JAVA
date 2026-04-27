package ce326.hw1;
import java.lang.Math;
public class BinaryTree{
        Node root;                                                      // binary tree class contains only a root (node)

        // BINARY TREE CONSTRUCTOR
        public BinaryTree(Node root){
            this.root = root;
        }

        // return string value of left child then right child then parent recursively
        public String printPostFix(Node curr){
            if(curr == null)
                return "";
            
            return printPostFix(curr.left)+ printPostFix(curr.right) + " " + curr.data ;
        }

        // Build todot string recursively
        public String makeToDot(Node curr){
            int hash = curr.hashCode();
            String dotStr = "\n    "+ String.valueOf(hash) + " [label= \""+ curr.data + "\"]";

            if(curr.left != null){
                dotStr += "\n    " + String.valueOf(curr.hashCode()) + " -- " + String.valueOf(curr.left.hashCode()) + makeToDot(curr.left);
            }
            if(curr.right != null){
                dotStr += "\n    " + String.valueOf(curr.hashCode()) + " -- " + String.valueOf(curr.right.hashCode()) + makeToDot(curr.right);
            }
            return dotStr;
        }

        // Compute result of subtree recursively
        public double compute(Node curr){
            
            if(curr.isLeaf())
                return Double.parseDouble(curr.data);
            
            switch(curr.data) {
                case "+":
                    return compute(curr.left) + compute(curr.right);

                case "-":
                    return compute(curr.left) - compute(curr.right);

                case "*":
                case "x":
                    return compute(curr.left) * compute(curr.right);
                
                case "/":
                    return  compute(curr.left) / compute(curr.right);
                
                case "^":
                    return Math.pow(compute(curr.left), compute(curr.right));
                  
                default:
                return 0;
              }
        }
}