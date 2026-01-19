package assessment;import java.lang.classfile.instruction.SwitchCase;
import java.lang.invoke.StringConcatFactory;

public class PointsCalculator {
	public static int calculate(String membershipTier,double totalSpend ) {
		int points=0;
		int factor=(int) (totalSpend/100);

		switch (membershipTier.toUpperCase()) {
		
		case "GOLD": 
			points=factor*10;
			if(totalSpend>500) {
				points+=50;
		}
			break;
			
		case "SILVER": 
			points=factor*5;
			if(totalSpend>500) {
				points+=20;
		}
			break;
			
		case "REGULAR": 
			points=factor*2;
			break;
			
		default:
			throw new IllegalArgumentException("Unexpected value: " + membershipTier);
		}
		return points;
		
	}
	
	public static void main(String[] args) {
		System.out.println(calculate("Gold", 750));  //120  
        System.out.println(calculate("Silver", 550)); //45
        System.out.println(calculate("Regular", 320)); //6
        System.out.println(calculate("Gold", 90));    //0
        System.out.println(calculate("Titanium", 80)); //exception
  
	}

}
