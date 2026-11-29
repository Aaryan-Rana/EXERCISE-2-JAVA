//GIVEN MARKS FROM 0 TO 100 PRINT GRADE USING ELSE IF LADDER DEFINE AND DOCUMENT GRADE RANGES

public class Exercise4 {
    public static void main(String[] args) {
        for(int i = 0; i<=100 ; i++){
            if (i<26) {
                System.out.println("D grade");
            }
            else if (i<51) {
                System.out.println("C grade");
                
            }
            else if (i<76) {
                System.out.println("B grade");
                
            }
            else if (i<101) {
                System.out.println("A grade");
                
            }
        }
        
    }
    
}
