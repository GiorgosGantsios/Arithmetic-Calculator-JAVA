package ce326.hw1;
public class CharID {
    char myChar;

    // CONSTRUCTOR
    public CharID(char myChar){
        this.myChar = myChar;
    }

    // Boolean functions to show the type of character
    public static boolean isWhiteChar(char myChar){
        return (myChar == ' ' || myChar == '\t');
    }

    public static boolean isOperator(char myChar){
        return(myChar == '+' || myChar == '-' || myChar == '*' || myChar == 'x' || myChar == '/' || myChar == '^');
    }

    public static boolean isValidChar(char myChar){
        return(Character.isDigit(myChar) || isOperator(myChar) || isWhiteChar(myChar) || myChar == '(' || myChar == ')' || myChar == '.');
    }
    
}
