package BeautyVerse;


public class StoreItem {
	private int number  ;
	private int quantity ; 
	private String name ; 
	private double price ;
	public static double  TotalProfit ; 
	private int reserved; 
	public int sold ;

	public boolean isAvaliable(int soldQuatity){
	    if( quantity - reserved >=  soldQuatity )
	        return true; 
	    else
	        return false; 
	}

	public boolean  reserve(int soldQuantity){
	    if( isAvaliable ( soldQuantity)  ){
	     reserved = reserved +   soldQuantity ; 
	    return true; }
	    else
	    return false; 
	}

	public void  sell(){
	    TotalProfit = TotalProfit + getTotalCost() ; 
	    sold = sold + reserved ; 
	    quantity = quantity - reserved ; 
	    reserved = 0 ; 
	}

	public void  cancel()
	{ reserved = 0 ; }
	public double getTotalCost ()
	{ return reserved * price ; } 
	public void printInfo()
	{
	    System.out.printf("%-3d %-10.10s %10.2f SAR   (Quantity:%3d)\n",
	            number , name , price , quantity - reserved  );
	  
	}

	public void  printReserved(){
	System.out.printf("|%-10d|%-10.10s|%-10d|%-10.2f|\n", number, name, reserved , price);    
	}

	//setters

	    public void setNumber(int n) {
	        number = n;
	    }

	    public void setQuantity(int quantity) {
	        this.quantity = quantity;
	    }

	    public void setName(String name) {
	        this.name = name;
	    }

	    public void setPrice(double price) {
	        this.price = price;
	    }

	//getters

	    public int getNumber() {
	        return number;
	    }

	    public int getQuantity() {
	        return quantity;
	    }

	    public String getName() {
	        return name;
	    }

	    public double getPrice() {
	        return price;
	    }

	    public int getReserved() {
	        return reserved;
	    }

}