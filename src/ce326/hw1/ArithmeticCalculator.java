package ce326.hw1;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Scanner;

public class ArithmeticCalculator {
    BinaryTree generatedBinaryTree;
    double calculatedResult;
    BigDecimal roundedResult;

    public ArithmeticCalculator(String infix){
        Node myRoot = new Node(infix);
        
        this.generatedBinaryTree = new BinaryTree(myRoot);                                          // construct new binary tree,
        this.generatedBinaryTree.root.buildSubtreeRecursively(infix);                               // build required tree,
        this.calculatedResult = calculate();                                                        // calculate result,
        this.roundedResult = new BigDecimal(Double.toString(this.calculatedResult));                // round result with
        this.roundedResult = this.roundedResult.setScale(6, RoundingMode.HALF_UP);                  // 6 decimals precision
    }

    public String toDotString(){
        String dotStr = "graph ArithmeticExpressionTree { " + this.generatedBinaryTree.makeToDot(this.generatedBinaryTree.root) + "\n}";
        return dotStr;
    }

    @Override
    public String toString(){
        return this.generatedBinaryTree.printPostFix(this.generatedBinaryTree.root);                // call recursive postfix function for root
    }

    public double calculate(){
        return this.generatedBinaryTree.compute(this.generatedBinaryTree.root);                     // call recursive computing function for root
    }
    public static void main(String[] args){

        System.out.println("Expression: ");                                                         // request for expression
        // SCAN
        Scanner stringScanner = new Scanner(System.in);
        String infix = stringScanner.nextLine();                                                    // infix is the expression given by the user
        // END SCAN

        Inspector myInspector = new Inspector(infix);                                               // Create new Inspector Object for input expression
        myInspector.review();                                                                       // Call the Top level function that runs every check for the input

        ArithmeticCalculator myArithmeticCalculator = new ArithmeticCalculator(infix);              // Build tree given the expression

        // SCAN
        String option = stringScanner.nextLine();                                                   // option is given by the user
        stringScanner.close();
        // END SCAN

        // MENU
        switch (option) {
            case "-s":
                System.out.println("Postfix:"+ myArithmeticCalculator.toString()+"\n");             // Print the Postfix expression
            break;

            case "-c":
                System.out.println("Result: "+ myArithmeticCalculator.roundedResult);               // Print rounded calculated result
            break;

            case "-d":
                System.out.println(myArithmeticCalculator.toDotString());                           // print toDot string for graphviz
            break;
        
            default:
            break;
        }

        return;
    }
}
