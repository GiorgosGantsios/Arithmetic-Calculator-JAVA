package ce326.hw1;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ExpressionSeperation {
    
    String expressionIn;
    String expressionLeft;                                                                                  // string to the left child
    String expressionRoot;                                                                                  // string (usually operator) for the root of subtree
    String expressionRight;                                                                                 // string to the right child

    // CLASS CONSTRUCTOR                                
    public ExpressionSeperation(String expressionIn){                               
        int i;                              

        this.expressionIn = expressionIn;                               
        this.expressionRoot = null;                                                                         // initially it is null
        this.expressionLeft = null;                                                                         // if expression is has no operators we reached a leaf
        this.expressionRight =  null;
        
        if(expressionIn == null || expressionIn.equals(""))
            return;

        this.expressionRoot = removeOuterChars(expressionIn);                                               // in case it is a leaf (operand and no operators)

        if(hasOperator(this.expressionIn)){                                                                 // no operators means minimized expression is operand
            this.expressionRoot = removeOuterChars(expressionIn);                                           // initially it is the minimized expression
            i = locateLowestPrioOperand(this.expressionRoot);
            this.expressionLeft = this.expressionRoot.substring(0, i);
            this.expressionRight = this.expressionRoot.substring(i + 1, this.expressionRoot.length());
            this.expressionRoot = this.expressionRoot.substring(i, i + 1);
        }
    }

    public int skipParenthesis(String minimizedExpression, int closeIndex){
        char temp;
        int j;
        int closeCounter = 1;
        int openCounter = 0;

        for(j = closeIndex - 1; j >= 0; j--){
            temp = minimizedExpression.charAt(j);
            
            if(temp == '(')
                openCounter++;

            if(temp == ')')
                closeCounter++;

            if(closeCounter == openCounter)                                                                 // reached the end of the parenthesis that called
                return j;                                                                                   // the skipParenthesis, return '(' index
        }                               

        return j;                                                                                           // reached the end of the expression
    }


    // checks if given expression contains at least one operator
    public boolean hasOperator(String expression){
        Pattern p = Pattern.compile("[\\+\\-\\*\\/\\^|x]");                 // check if there are any operator left, if not then expression is operand
        Matcher m = p.matcher(expression);

        return m.find();
    }

    // checks if given expression is surronded by parenthesis
    public boolean hasOuterParenthesis(String expression){
        
        char temp;
        int i, openCounter, closeCounter;
        int firstopenIndex = expression.indexOf("(");
        int lastCloseIndex = expression.lastIndexOf(")");
        
        if(firstopenIndex == -1)                                                                            // if there is no '(' indexOf() method will return -1 so false
             return false;                              

        openCounter = 1;                                                                                    // we found first open parenthesis
        closeCounter = 0;

        if(firstopenIndex != 0){
            if(hasOperator(expression.substring(0, firstopenIndex)))
                return false;
        }

        if(lastCloseIndex != expression.length()-1){                                                        // check if last')' is in the end of the expression
            if(hasOperator(expression.substring(lastCloseIndex, expression.length())))
                return false;
        }

        for(i = firstopenIndex+1; i < lastCloseIndex; i++){                                                 // check if first close parenthesis pairs with the last one
            temp = expression.charAt(i);

            if(temp == '(')
                openCounter ++;
            else if(temp == ')')
                closeCounter ++;

            if(openCounter == closeCounter)                                                                 // if parenthesis balance has been established before the last parenthesis
                return false;                                                                               // it means first open parenthesis has been paired
        }                                                                                                   // so the expression has no outer parenthesis

        return true;
    }

    // removes beginPattern from the beggining of the expression and endPattern from the end
    // of the expression. In this case used to remove surronding parenthesis or white chars
    public String removeEdgePatterns(String expression, String beginPattern, String endPattern){
        String substr1 = expression;
        Pattern p = Pattern.compile(beginPattern);                                                          // check for begin patterns in the beggining of expression
        Matcher m = p.matcher(expression);
        Pattern p1= Pattern.compile(endPattern);                                                            // endPattern in the end of the expression
        Matcher m1;                             

        while(m.find()){                                
            substr1 = expression.substring(m.end());                                                        // trim beginPattern from the beggining of the string
            m1 = p1.matcher(substr1);                                                                       // check for endPattern in the end of trimmed string
            if(m1.find())
                return substr1.substring(0,m1.start());   
        }
        return substr1;                                                                                     // code never reach here due to '*' in Patterns p and p1
    }

    // this method is used to remove outermost white chars or parenthesis
    // that surrond the whole expression (if occuring)
    public String removeOuterChars(String expression){

        while(hasOuterParenthesis(expression)){                                                             // remove outer most parenthesis if expression is fully surrounded by at least a pair
            expression = removeEdgePatterns(expression, "^\\s*\\(\\s*", "\\s*\\)\\s*$");
        
        return expression;
        }
        return removeEdgePatterns(expression, "^\\s*", "\\s*$");
    }

    // find rigthmost element (used for operators) that is contained
    // in pattern and is not in parenthesis
    // This method is used to locate the lowest prioritized operator
    // of every priority tier in a minimized expression string
    public int findRigthMostPatternElem(String minimizedExpression, String pattern){

        char temp;
        int i;

        for(i = minimizedExpression.length()-1; i >= 0; i--){
            temp = minimizedExpression.charAt(i);

            if(temp == ')')                                                                                 // skip parenthesis
                i = skipParenthesis(minimizedExpression, i);                                

            if(pattern.contains(String.valueOf(temp)))                                                      // if temp is one of the operators in pattern
                return i;                                                                                   // return its index

        }

        return -1;
    }

    // find index of lowest priority operator
    public int locateLowestPrioOperand(String expression){
                                                                                                            // Called for minimized expression string is a string
        int i;                                                                                              // with no needless white chars or parenthesis
                                                                                                            // in the start or the end
        i = findRigthMostPatternElem(expression, "+-");
        if(i >-1)
            return i;

        i = findRigthMostPatternElem(expression, "*/x");                                            // find lowest priority operator of every
        if(i > -1)                                                                                          // priority tier
            return i;

        i = findRigthMostPatternElem(expression, "^");
        if(i > -1)
            return i;

        return -1;                                                                                          // -1 for failure
    }
}
