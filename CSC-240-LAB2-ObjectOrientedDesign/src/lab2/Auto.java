package lab2;

public class Auto {
	// instance variables
	private String firstName;
	private String lastName;
	private String make;
	private String model;
	private double liability;
	private double collision;
	private double commission;
	
	// constructors
	public Auto() {
        this.firstName = "";
        this.lastName = "";
        this.make = "";
        this.model = "";
        this.liability = 0.0;
        this.collision = 0.0;
        this.commission = 0.0;
    }
	
	public Auto(String firstName, String lastName, String make, String model, double liability, double collision) {
		this.firstName = firstName;
		this.lastName = lastName;
		this.make = make;
		this.model = model;
		this.liability = liability;
		this.collision = collision;
		this.commission = 0.0;
	}
	
	// set methods
	public void setFirstName(String firstName) { this.firstName = firstName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public void setMake(String make) { this.make = make; }
    public void setModel(String model) { this.model = model; }
    public void setLiability(double liability) { this.liability = liability; }
    public void setCollision(double collision) { this.collision = collision; }
    
    // get methods
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getMake() { return make; }
    public String getModel() { return model; }
    public double getLiability() { return liability; }
    public double getCollision() { return collision; }
    public double getCommission() { return commission; }

    // compute commission
	public void computeCommission() {
		this.commission =  (liability + collision) * 0.30;
	}
	
	// toString/print method
	@Override
	public String toString() {
		return "Auto Policy\n-----------" +
	               "\nName: " + firstName + " " + lastName +
	               "\nMake: " + make +
	               "\nModel: " + model +
	               String.format("\nLiability: $%,.2f", liability) +
	               String.format("\nCollision: $%,.2f", collision) +
	               String.format("\nCommission: $%,.2f\n", commission);
	}
}