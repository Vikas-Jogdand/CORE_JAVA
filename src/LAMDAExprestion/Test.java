package LAMDAExprestion;

public class Test 
{
	public static void main(String args[])
	{
		
		  

	
		   
		        
		        
		        FTreturntype r1 = (a, b) -> {
		            int subs = a - b;
		            return subs;
		        };
		        
		        
		        FTreturntype h1 = (a, b) -> {
		            int adddi = a + b;
		            return adddi;
		        };
		        FTreturntype h2=(a,b)->{
		        	int multi=a*b;
		        	return multi;
		        };
		        
		        FTreturntype h3=(a,b)->{
		        	int divivalue=a/b;
		        	return divivalue;
		        };
		        FTreturntype h4=(a,b)->{
		        	int moduless=a%b;
		        	return moduless;
		        };
		        
		        int moduless =h4.opretion(100, 4);
		        System.out.println("moduless"+moduless);
		        
		        
		        int divivalue=h3.opretion(200, 5);
		        System.out.println("divition"    +  divivalue);
		        
		        
		        
		        int multivalue=h2.opretion(10, 30);
		        System.out.println("multipicatin"+multivalue);
		        
		        
		       
		        int addValue = h1.opretion(10, 22);
		        System.out.println("Addition: " + addValue);
		        
		        
		        int value = r1.opretion(10, 9);
		        System.out.println("Subtraction: " + value);
		    }
		}

	