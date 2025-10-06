package lab2;

public class Home {
	// instance variables
	private String firstName;
    private String lastName;
    private int footage;
    private double dwelling;
    private double contents;
    private double liability;
    private double commission;
    
    // constructors
    public Home() {
    		this.firstName = "";
    		this.lastName = "";
    		this.footage = 0;
    		this.dwelling = 0.0;
    		this.contents = 0.0;
    		this.liability = 0.0;
    		this.commission = 0.0;
    }
    
    public Home(String firstName, String lastName, int squareFootage, double dwelling, double contents, double liability) {
		this.firstName = firstName;
		this.lastName = lastName;
		this.footage = squareFootage;
		this.dwelling = dwelling;
		this.contents = contents;
		this.liability = liability;
		this.commission = 0.0;
    }
    
    // set methods
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public void setFootage(int squareFootage) { this.footage = squareFootage; }
    public void setDwelling(double dwelling) { this.dwelling = dwelling; }
    public void setContents(double contents) { this.contents = contents; }
    public void setLiability(double liability) { this.liability = liability; }
    
    // get methods
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public int getFootage() { return footage; }
    public double getDwelling() { return dwelling; }
    public double getContents() { return contents; }
    public double getLiability() { return liability; }
    public double getCommission() { return commission; }
    
    // compute commission
    public void computeCommission() {
        this.commission = (liability * 0.30) + ( (dwelling + contents) * 0.20);
    }

    // toString/Print method
    @Override
    public String toString() {
        return "Home Policy\n-----------" +
               "\nName: " + firstName + " " + lastName +
               "\nFootage: " + footage +
               String.format("\nDwelling: $%,.2f", dwelling) +
               String.format("\nContents: $%,.2f", contents) +
               String.format("\nLiability: $%,.2f", liability) +
               String.format("\nCommission: $%,.2f\n", commission);
    }
    
}
