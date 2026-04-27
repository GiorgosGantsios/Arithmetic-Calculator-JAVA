package ce326.hw1;
import java.util.regex.*;

// import org.omg.CORBA.SystemException;


public class Inspector {

    String inputInfix;

    // CLASS CONSTRUCTOR
    public Inspector(String inputInfix){
        this.inputInfix = inputInfix;
    }

    // index is first char belongng to an operand
    public static int spotNextCharNotOperand(String myString, int index){
        char temp;
        int j;

        for(j=index+1; j<myString.length(); j++){                                   // start from next char
            temp = myString.charAt(j);          

            if(!Character.isDigit(temp) && temp != '.' )                            // return last char index in operand
                return j-1;         

        }           

        return j-1;                                                                 // return last character
    }           

    // Constraint 1,2 pair parenthesis          
    public void hasImmatchingParenthesis(String inputInfix){            
        int countOpen = 0;          
        int countClose = 0;                                                         // count instancesof '(' in input string
        int i;
        char temp;
        boolean constraint1Violation;                                               // occurs when open parenthesis are more
        boolean constraint2Violation = false;

        for(i = 0; i < inputInfix.length(); i++){
            temp = inputInfix.charAt(i);

            if(temp == '(')                                                         // parenthesis balance is affected
                countOpen ++;
            else if(temp == ')')
                countClose ++;
            else                                                                    // balance is not change so continue
                continue;               

            if(countClose > countOpen){             
                constraint2Violation = true;                                        // if close parenthesis are more than opened at any point
                break;              
            }               
        }               

            constraint1Violation = (countOpen > countClose);                        // if open parenthesis are more only at the end of the string
            
            if(constraint1Violation){
                System.out.println("[ERROR] Not closing opened parenthesis");
                System.exit(1);
            }

            if(constraint2Violation){
                System.out.println("[ERROR] Closing unopened parenthesis");
                System.exit(1);
            }
            return;
    }

    // Constraint 3 find invalid character in given string
    public void hasInvalidCharacter(String inputInfix){
        
        Pattern invalidChars = Pattern.compile("[^\\d|\\+\\-\\*\\/\\^\\.\\(\\)\\s\\t|x]");
        Matcher matcher = invalidChars.matcher(inputInfix);
        
        if(matcher.find()){
            System.out.println("[ERROR] Invalid character");
            System.exit(1);                                                         // exit if spot any error
        }
        return;
    }

    // Constraint 4 find consequtive operands without operator inbetween
    public void hasConsequtiveOperands(String inputInfix){
        char temp;
        int i, j;
        boolean operandFlag = false;

        for(i=0; i<inputInfix.length(); i++){
            temp = inputInfix.charAt(i);
            
            if(Character.isDigit(temp)){                                            // temp is digit
                if(operandFlag){
                    System.out.println("[ERROR] Consecutive operands");
                    System.exit(1);
                
                }
                
                j = spotNextCharNotOperand(inputInfix, i);
                
                if(j == -1)                                                         //it means the operand continues by the end of the string, so no violation
                    return;

                i = j;                                                              // skip operand's characters 
                operandFlag = true;                                                 // last element was operand, next operand means violation
            }
            
            if(CharID.isOperator(temp) || temp == '(' || temp == ')')               // temp is part of operator or is a parenthesis
                operandFlag = false;                                                // flag is deleted, operand is now allowed without violation
        }
        
        return;
    }

    // Constraint 5 has operator in the start or the end of the given input
    public void hasEdgeOperators(String inputInfix){
        char tempStart, tempEnd;
        boolean startSafeFlag = false;                                              // flags that indicate an operand is found  
        boolean endSafeFlag = false;                                                // in start or end, so operators are allowed
        int i;
        int size = inputInfix.length()-1;

        for(i = 0; i < size; i++){
            tempStart = inputInfix.charAt(i);
            tempEnd = inputInfix.charAt(size - i);

            if(Character.isDigit(tempStart) || tempStart == '(' || tempStart == ')')    // if any of these chars are before operator, operator is not starting edge
                startSafeFlag = true;
            if(Character.isDigit(tempEnd) || tempEnd == '(' || tempEnd == ')')      // if any of these chars are after operator, operator is not ending edge
                endSafeFlag = true;

            if(startSafeFlag && endSafeFlag)                                        // if both ends of string are not operators
                return;

            if(!startSafeFlag && CharID.isOperator(tempStart)){                     // if operator is found before operand or parenthesis at start
                System.out.println("[ERROR] Starting or ending with operator");
                System.exit(1);
            }

            if(!endSafeFlag && CharID.isOperator(tempEnd)){                         // if operator is found after operand or parenthesis at the end
                System.out.println("[ERROR] Starting or ending with operator");
                System.exit(1);
            }
            
        }

        return;
    }

    // Constraint 6 has consequtive operators without operands inbetween
    public void hasConsequtiveOperators(String inputInfix){
        char temp;
        int i;
        boolean operatorFlag = false;

        for(i = 0; i < inputInfix.length(); i++){                                   // scan expression and find an operator
            temp = inputInfix.charAt(i);

            if(CharID.isOperator(temp)){                                            // if found just one raise flag
                if(operatorFlag){                                                   // if flag is up exit with error
                    System.out.println("[ERROR] Consecutive operators");
                    System.exit(1);
                }

                operatorFlag = true;
            }
            
            if(CharID.isValidChar(temp) && !CharID.isOperator(temp) && !CharID.isWhiteChar(temp))
                operatorFlag  = false;                                              // if found operand or parenthesis flag goes down
        }

        return;

    }

    // Constraint 7 has form: '(' 'operator'  or 'operator' ')'
    public void hasOperatorNexttoParenthesis(String inputInfix){

        Pattern pOpen = Pattern.compile("\\(\\s*[\\+\\-\\*|x\\/\\^]");              // any operator after opening parenthesis
        Matcher mOpen = pOpen.matcher(inputInfix);
        Pattern pClose = Pattern.compile("\\s*[\\+\\-\\*|x\\/\\^]\\)");             // any operator before closing parenthesis
        Matcher mClose = pClose.matcher(inputInfix);

        if(mOpen.find()){
            System.out.println("[ERROR] Operator appears after opening parenthesis");
            System.exit(1);
        }
        else if(mClose.find()){
            System.out.println("[ERROR] Operator appears before closing parenthesis");
            System.exit(1);
        }

        return;
    }

    // Constraint 8 has ')' '(' without operands or operators inbetween
    public void hasOpenCloseParenthesis(String inputInfix){
        
        Pattern p = Pattern.compile("\\)\\s*\\(");                                      // only white chars between ')' '('
        Matcher m = p.matcher(inputInfix);

        if(m.find()){
            System.out.println("[ERROR] ')' appears before opening parenthesis");
            System.exit(1);
        }
        
        return;
    }

    // Constraints 9 and 10 has form '(' 'operand' or 'operand' ')'
    public void hasOperandNexttoParenthesis(String inputInfix){
        
        Pattern pOpen = Pattern.compile("\\d\\s*\\(");                                  // any amount of white chars between digits and '('
        Matcher mOpen = pOpen.matcher(inputInfix);
        Pattern pClose = Pattern.compile("\\)\\s*\\d");                                 // any amount of white chars between ')' and digits
        Matcher mClose = pClose.matcher(inputInfix);

        if(mOpen.find()){
            System.out.println("[ERROR] Operand before opening parenthesis");
            System.exit(1);
        }
        else if(mClose.find()){
            System.out.println("[ERROR] Operand after closing parenthesis");
            System.exit(1);
        }
         
        return;
    }

    // Top level function that calls every function
    public void review(){
        hasEdgeOperators(this.inputInfix);
        hasImmatchingParenthesis(this.inputInfix);
        hasInvalidCharacter(this.inputInfix);
        hasConsequtiveOperands(this.inputInfix);
        hasConsequtiveOperators(this.inputInfix);
        hasOperatorNexttoParenthesis(this.inputInfix);
        hasOpenCloseParenthesis(this.inputInfix);
        hasOperandNexttoParenthesis(this.inputInfix);
        return;
    }
}