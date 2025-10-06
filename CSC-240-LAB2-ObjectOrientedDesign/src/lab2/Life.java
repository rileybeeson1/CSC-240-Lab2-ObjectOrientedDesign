package lab2;

public class Life {
	// instance variables
	private String firstName;
    private String lastName;
    private int age;
    private double term;
    private double commission;
    
    // constructors
    public Life() {
        this.firstName = "";
        this.lastName = "";
        this.age = 0;
        this.term = 0.0;
        this.commission = 0.0;
    }
    
    public Life(String firstName, String lastName, int age, double term) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.term = term;
        this.commission = 0.0;
    }
    
    // set methods
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public void setAge(int age) { this.age = age; }
    public void setTerm(double term) { this.term = term; }
    
    // get methods
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public int getAge() { return age; }
    public double getTerm() { return term; }
    public double getCommission() { return commission; }
    
    // compute commission
    public void computeCommission() {
        commission = term * 0.20;
    }
    
    // toString/Print method
    @Override
    public String toString() {
        return "Life Policy\n-----------" +
               "\nName: " + firstName + " " + lastName +
               "\nAge: " + age +
               String.format("\nTerm: $%,.2f", term) +
               String.format("\nCommission: $%,.2f\n", commission);
    }


}
