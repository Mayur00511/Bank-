import java.util.*;
class BankPorgram
{
	    static String name ; //null
		static  String email ; //null
		static String address ; //null
		static double bal ; //0.0
		static int pin ; //0
		static String contact ;//0
		static long adhar ; //0
		static String panCard ; //null
		static long accountNumber = 1234_1234_1234L;
		static String ifscCode = "LCF0009211";
		static ArrayList<String> statement = new ArrayList<String>();
		public static void main(String[] args) 
	{ 
		Scanner sc = new Scanner(System.in);
		welcomeloop:
			for (; ; )
			{
			System.out.println();
			System.out.println( "        WELCOME");
			System.out.println("       LAXMI CHIT FUND");
			System.out.println();
			System.out.println( "1. Create Account");
			System.out.println( "2. Exsisting User");
			System.out.println();
			System.out.println("Enter your optin : ");
			switch (sc.nextInt())
			{
			case 1:{
			System.out.println();
			System.out.println(  " CREATE ACCOUNT");
			sc.nextLine();
			System.out.println(" USername : ");
			name = sc.nextLine();
			System.out.println("Email : ");
			email = sc.next();
			System.out.println("Address : ");
			sc.nextLine();
			address = sc.nextLine();
			System.out.println( " Adhar Number : ");
			adhar = sc.nextLong();
			System.out.println( "Pan Number");
			panCard = sc.next();
			System.out.println(" Contact Number : ");
			contact = sc.next();
			System.out.println( " Pin : ");
			pin = sc.nextInt();
			System.out.println("Enter an amount (Deposit) : ");
			bal = sc.nextDouble();
			statement.add("Deposit : "+bal+"rs (Account Creation)");
			System.out.println();
			System.out.println("ACCOUNT CREATED SUCCESSFULLY");
			System.out.println();
            break;
			}
			case 2:{
				if (name == null)
				{
				System.out.println();
				System.out.println("CREATE YOUR ACCOUNT FIRST");
				break;
				}
				System.out.println();
				System.out.println(" LOGIN");
				for(int i =3;i>=1;i--)
				{
				System.out.println();
				System.out.println("Username/phone :");
				String cred1 = new Scanner(System.in).next();
				System.out.println(" Pin :");
				int cred2 = new Scanner(System.in).nextInt();
				System.out.println();
				if((cred1.equals(name)||cred1.equals(contact))&&cred2==pin)
					{
					homepage:
						for (; ; )
						{
				System.out.println();
				System.out.println(" HOME PAGE");
				System.out.println("");
				System.out.println("1. Deposite Amount ");
				System.out.println("2. Withdraw Amount");
				System.out.println("3. Check Balance");	
				System.out.println("4. Statement");
			    System.out.println("5. Loan");
				System.out.println("6. Profile");
		        System.out.println("7. Logout");
				System.out.println();
				System.out.println("Enter your option : ");
			    int opt = new Scanner(System.in).nextInt();
				System.out.println("");	
				switch(opt)
			      {
				case 1:{
				System.out.println(" DEPOSIT MODULE");
				System.out.println();
				System.out.println(" Enter your amount ");
				double depAmt = new Scanner(System.in).nextDouble();
				bal += depAmt; //balance updated
				System.out.println(" Amount Deposited SUCCESSFULLY");
				statement.add("Deposit : "+depAmt+"rs" );
				break;
				}
				case 2:{
				System.out.println(" WITHDRAW MODULE");
				System.out.println();
				System.out.println(" Enter your amount ");
				double withAmt = new Scanner(System.in).nextDouble();
				System.out.println(" Enter your pin : ");
			    int pin1 = new Scanner(System.in).nextInt();
				if (pin1==pin){
				   if (withAmt<=bal)
					{
					   bal -= withAmt;
					   System.out.println(" Amount Debited SUCCESSFULLY");
				      statement.add("Debited : "+withAmt+"rs");
					}
					else{
					System.out.println("INSUFFICIENT FUNDS");
					}
				}
				else{
                System.out.println("Invalid pin");
				}
				break;
				}
				case 3:{
				System.out.println("CHECK BALANCE MODULE");
				for (int j=3;j>=1;j--)
					{
				System.out.println();
				System.out.println("Enter your pin : ");
				int pin1 = new Scanner(System.in).nextInt();
				if (pin==pin1){
				System.out.println(" Your account balance is : "+bal);
				continue homepage;
				}else{
				System.out.println("INVALID PIN");
				System.out.println("Attemp left :"+(j-1));
				}
					}
				System.out.println("ITS NOT YOUR ACCOUNT");
				System.out.println("ACCOUNT BLOCKED FOR 24 HOURES");
				System.exit(0);
				break;
				}
				case 4:{
		        System.out.println("STATEMENT MODULE");
			    System.out.println();
				for (String s : statement){
			    System.out.println(s);
				}
				
				break;
				}
				case 5:{
				System.out.println("LOAN MODULE");
				break;
				}
				case 6:{
				System.out.println("PROFILE MODULE");
			    System.out.println("Username :"+name);
				break;
				}
				case 7:{
			     System.out.println("THANK U VISIT AGAIN");
				 System.exit(0);// terminate the excusion 
				}
				default:{
				System.out.println("INVALID OPTION");
				break;
				}
				  }
						}
					}else{
				System.out.println("INVALID CRED");
				System.out.println("Attempt left : "+(i-1));
					}
				}
				System.out.println("THANK U & NEVER VISIT AGIAN");
				System.out.println("Your Account is Deactivited for 48 hours ");
				System.exit(0);
			}
			default :{
			System.out.println("INVALID OPTION");
			break;
			}
			}
			}
	}
}
													
					
				
				  
				
				
				
		




				
				
