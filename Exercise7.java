//CALCULATE FACTORIAL OF A NON-NEGATIVE NUMBER USING LOOP. TREAT 0! = 1

public class Exercise7 {
   public static void main(String[] args) {
    int fact = 1;
    for(int i = 5; i>=1; i--){
      fact= i*fact;
   }
   System.out.println(fact);
}
}
