package BeautyVerse;

import java.util.Scanner; 
public class TestStore {

	public static void main(String[] args) {
		 
		Scanner input  = new Scanner (System.in);
		//items 
		//item1 Lipstick
		StoreItem item1 = new StoreItem(); 
		item1.setNumber(1);  item1.setQuantity(25);
		item1.setName("Lipstick"); item1.setPrice(45.0);

		//item2 Foundation
		StoreItem item2 = new StoreItem(); 
		item2.setNumber(2);  item2.setQuantity(33);
		item2.setName("Foundation"); item2.setPrice(68.5);

		//item3 Mascara
		StoreItem item3 = new StoreItem(); 
		item3.setNumber(3);  item3.setQuantity(20);
		item3.setName("Mascara"); item3.setPrice(32.0);

		//item4 Eyeshadow
		StoreItem item4 = new StoreItem(); 
		item4.setNumber(4);  item4.setQuantity(8);
		item4.setName("Eyeshadow"); item4.setPrice(55.0);

		//item5 Moisturizer
		StoreItem item5 = new StoreItem(); 
		item5.setNumber(5);  item5.setQuantity(10);
		item5.setName("Moisturizer"); item5.setPrice(42.5);

		
		boolean isthereAnyItemAvaliable = false; 
		int option; 

		System.out.println("******************************************************");
		System.out.println("*   *      *  *****  *       ****   ****    **  **   *");
		System.out.println("*   *      *  *      *      *      *    *  *  **  *  *");
		System.out.println("*   *      *  ****   *      *      *    *  *  **  *  *");
		System.out.println("*   *  **  *  *      *      *      *    *  *      *  *");
		System.out.println("*   *  **  *  *      *      *      *    *  *      *  *");
		System.out.println("*    **  **   *****  *****   ****   ****   *      *  *");
		System.out.println("******************************************************");
		System.out.println("*               Welcome to BeautyVerse               *");
		System.out.println("******************************************************");

		if (item1.getQuantity() > 0 || item2.getQuantity()> 0 ||  item3.getQuantity() > 0 ||
		item4.getQuantity()> 0  || item5.getQuantity()> 0 )
		isthereAnyItemAvaliable = true; 

		do 
		{
		//print menu. 
		System.out.println();

		System.out.println("######################################################");
		System.out.println("#                     Main Menu                      #");
		System.out.println("######################################################");


		System.out.println("1. Customer");
		System.out.println("2. Store owner ");
		System.out.println("3. Exit ");
		System.out.print("Please select your role or enter 3 to exit: ");
		option =input.nextInt(); 
		System.out.println();

		
		switch ( option) 
		{
		case 1 : //coustomer 
		
		int customerOption = 0 ;
		System.out.println("*********Welcome to the Self-Checkout portal*********");

		while ( isthereAnyItemAvaliable && customerOption!=6 && customerOption!=7 ){
		  System.out.println();
		  System.out.println("#####################################################");
		  System.out.println("#                   Customer Menu                   #");
		  System.out.println("#####################################################");

		 item1.printInfo(); item2.printInfo(); item3.printInfo(); 
		 item4.printInfo();  item5.printInfo(); 
		  System.out.println("6. Checkout");
		  System.out.println("7. Cancel");
		  System.out.print("Choose an item (1-7): "); 
		  customerOption= input.nextInt();
		  System.out.println();
		  int quantity = -1 ; 
		  // Quantity input validation 
		  while (customerOption >= 1 && customerOption <= 5 && quantity < 0 ) {
		     System.out.print("Enter quantity: ");
		     quantity = input.nextInt();
		     if( quantity<=0)
		        System.out.println("The quantity must be a positive number! ");
		   }
		      
		  switch (customerOption) {

		     case 1:
		        if (item1.reserve(quantity) == false)
		         System.out.println("Insufficient quantity!");
		         else 
		        System.out.println("Item added to cart.");
		      break;
		     case 2:
		       if (item2.reserve(quantity) == false)
		         System.out.println("Insufficient quantity!");
		         else 
		        System.out.println("Item added to cart."); 
		        break;
		     case 3:
		       if (item3.reserve(quantity) == false)
		         System.out.println("Insufficient quantity!");
		         else 
		        System.out.println("Item added to cart.");
		       break; 
		     case 4:
		        if (item4.reserve(quantity) == false)
		         System.out.println("Insufficient quantity!");
		         else 
		        System.out.println("Item added to cart."); 
		        break;
		     case 5:
		     if (item5.reserve(quantity) == false)
		         System.out.println("Insufficient quantity!");
		         else 
		        System.out.println("Item added to cart.");
		        break;

		     case 6: 

		        //print the invoice 
		        System.out.println("Thank you for shopping at BeautyVerse.\nThe following is your invoice:");
		        for (int i =0 ; i < 45; i++) 
		           System.out.print("-");
		        System.out.printf("\n|%-10.10s|%-10.10s|%-10.10s|%-10.10s|\n", "ID", "Name", "qunatity" , "unit price");  
		        for (int i =0 ; i < 45; i++) 
		           System.out.print("-");
		        System.out.println();

		        double total = 0 ; 

		        if (item1.getReserved() >0)
		        { item1.printReserved();
		        total += item1.getTotalCost() ; 
		          item1.sell();
		        }
		        if ( item2.getReserved() >0)
		       { item2.printReserved();
		        total += item2.getTotalCost() ;
		          item2.sell();
		        }
		        if ( item3.getReserved() >0)
		       { item3.printReserved();
		        total += item3.getTotalCost() ;
		          item3.sell();
		        }
		         if ( item4.getReserved() >0)
		       { item4.printReserved();
		        total += item4.getTotalCost() ;
		          item4.sell();
		        }
		          if ( item5.getReserved() >0)
		       { item5.printReserved();
		        total += item5.getTotalCost() ;
		          item5.sell();
		        }
		          
		        for (int i =0 ; i < 45; i++) 
		           System.out.print("-");
		        System.out.println(); 
		        
		        System.out.printf("|%-32s|%10.2f|\n", "Total:" , total);
		        for (int i =0 ; i < 45; i++) 
		           System.out.print("-");
		        System.out.println();


		      isthereAnyItemAvaliable = false; 

		      if (item1.getQuantity() > 0 || item2.getQuantity()> 0 ||  item3.getQuantity() > 0 ||
		item4.getQuantity()> 0  || item5.getQuantity()> 0 )
		isthereAnyItemAvaliable = true; 


		        break ; 

		     case 7: 
		        System.out.println( "Thank you for visiting BeautyVerse "); 
		        item1.cancel(); item2.cancel(); item3.cancel();
		        item4.cancel(); item5.cancel(); 
		        break; 
		     default : 
		        System.out.println( " ( Invalid option ) "); 
		  }    
		}

		break; 
		case 2 ://owner
	
		int ownerOption = 0 ;
		System.out.println("*********Welcome to the store owner portal*********");

		while ( ownerOption!=3  ) {
		  System.out.println();

		  System.out.println("######################################################");
		  System.out.println("#                  Store owner Menu                  #");
		  System.out.println("######################################################");

		  System.out.println("1. View Total Profit");
		  System.out.println("2. View Most Popular Item");
		  System.out.println("3. Return to Main Menu");
		  System.out.print("Choose an option (1-3): "); 
		  ownerOption = input.nextInt(); 
		  System.out.println();                  

		  if(  ownerOption ==1 )
		     System.out.printf("Total Profit: %.2f SAR\n" , StoreItem.TotalProfit);
		  else if(  ownerOption ==2)
		  {
		   System.out.println ("The most popular item is :");
		   
		  if( StoreItem.TotalProfit == 0 )
		   System.out.println ("no item is sold  :");
		   else
		     if ( item1.sold >  item2.sold && item1.sold > item3.sold && item1.sold  > item4.sold  && item1.sold >item5.sold)
		        System.out.printf("Item Id: %-10d \nItemName: %-10.10s \n#of sold items: %-10d\n", item1.getNumber(), item1.getName() ,item1.sold  ); 
		     else if ( item2.sold > item3.sold && item2.sold  > item4.sold  && item2.sold >item5.sold)
		        System.out.printf("Item Id: %-10d \nItemName: %-10.10s \n#of sold items: %-10d\n", item2.getNumber(), item2.getName() ,item2.sold ); 
		     else if ( item3.sold  > item4.sold  && item3.sold >item5.sold)
		        System.out.printf("Item Id: %-10d \nItemName: %-10.10s \n#of sold items: %-10d\n", item3.getNumber(), item3.getName() ,item3.sold  ); 
		     else if (  item4.sold >item5.sold)
		        System.out.printf("Item Id: %-10d \nItemName: %-10.10s \n#of sold items: %-10d\n", item4.getNumber(), item4.getName() ,item4.sold  ); 
		     else
		        System.out.printf("Item Id: %-10d \nItemName: %-10.10s \n#of sold items: %-10d\n", item5.getNumber(), item5.getName() ,item5.sold ); 
		  }
		  else if (ownerOption ==3) 
		     System.out.println( " Thank you, see you again "); 
		  else 
		     System.out.println( " Invalid option please try again  "); 
		}
		break;  // out of owner  
		case 3:  System.out.println( " Thank you for using BeautyVerse System "); 
		break ; 
		default: 
		System.out.println("Invalid option of main menu: Try again"); 
		} 
		}while ( option != 3) ; 
		}
		}