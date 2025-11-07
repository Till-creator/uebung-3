package h3;

public class H3_main {
   public static void main (String [] args) {
	   int max = 5;
	   int fix = 2;
	   int wartend = 2;
	   boolean istVoll = true;
	   
	   int frei = max - fix;
	   
	   if (frei > 0 & wartend > 0) {
		   int zuteilen = frei;
		   if (wartend < frei) {
			   zuteilen = wartend;
		   }
		   fix = fix + zuteilen;
		   wartend = wartend - zuteilen;
	   }
	   
	   if (fix == max) {
		   istVoll = true;
	   } else {
		   istVoll = false;
	   }
	    
	   System.out.println("max = " + max);
	   System.out.println("fix = " + fix);
	   System.out.println("wartend = " + wartend);
	   System.out.println("istVoll = " + istVoll);
   }
}
