
public class ExceptionHandling {

	public ExceptionHandling() {
		// TODO Auto-generated constructor stub
	}

	 public static void main(String[] args){
		// TODO Auto-generated method stub
         try 
         {
        	System.out.println("Statement 1");
        	System.out.println("Statement 2");
        	System.out.println("Statement 3");
         }
         catch(Exception ex)
         {
        	 System.out.println(10/0);
         }
         finally
         {
        	 System.out.println("Statement finally"); 
         }
	}

}
