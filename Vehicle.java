import java.time.Year;

public class Vehicle
{
    public String brandName;
    public String modelName;
    public double price;
    public String color;
    private String mfgCode;
    private String regNo;
    public Year mfgYear;

    // Setter and Getter methods
    public void setMfgCode(String mCode)
    {
        mfgCode = mCode;
    }

    public String getMfgCode()
    {
        return mfgCode;
    }

    public void setRegNo(String rNo)
    {
        regNo = rNo;
    }

    public String getRegNo()
    {
        return regNo;
    }

    // Default Constructor
    public Vehicle()
    {
        brandName = "Hyundai";
        modelName = "i10";
        color = "Silver";
        price = 500000.99;
        mfgCode = "HYN12345";
        regNo = "HYN98765";
        mfgYear = Year.of(2020);
    }

    // Constructor 1
    public Vehicle(String brandName, String modelName, double price, String mfgCode)
    {
        this.brandName = brandName;
        this.modelName = modelName;
        this.price = price;
        this.color = "Black";
        this.mfgCode = mfgCode;
        this.regNo = "Not Registered";
        this.mfgYear = Year.of(2023);
    }

    // Constructor 2
    public Vehicle(String modelName, double price, String regNo)
    {
        this.brandName = "Unknown";
        this.modelName = modelName;
        this.price = price;
        this.color = "White";
        this.regNo = regNo;
        this.mfgCode = "NA";
        this.mfgYear = Year.of(2022);
    }

    // Full Constructor
    public Vehicle(String brandName, String modelName, double price,
                   String color, String mfgCode, String regNo, Year mfgYear)
    {
        this.brandName = brandName;
        this.modelName = modelName;
        this.price = price;
        this.color = color;
        this.mfgCode = mfgCode;
        this.regNo = regNo;
        this.mfgYear = mfgYear;
    }

    // Copy Constructor
    public Vehicle(Vehicle v)
    {
        brandName = v.brandName;
        modelName = v.modelName;
        price = v.price;
        color = v.color;
        mfgCode = v.mfgCode;    
        regNo = v.regNo;
        mfgYear = v.mfgYear;
    }

    // Methods
    public void start(int initSp)
    {
        System.out.println("I've started with an initial speed of " + initSp);
    }

    public void stop()
    {
        System.out.println("That was a nice ride!");
    }

    public void drive(int initGear, int initSp, int tgtSp)
    {
        if (initGear != 1)
            System.out.println("I need to change the gear to 1");

        if (initSp < 20)
            System.out.println("That is the ideal speed to start with.");
        else
            System.out.println("Be careful!");

        if (tgtSp > 200)
            System.out.println("Look out for cops!");
        else
            System.out.println("You are within the ideal speed range.");
    }

    // Modified mileage calculation based on fuel type
    public double calcTripMileage(double noOfKms, double fuelUsed, String fuelType)
    {
        double mileage = noOfKms / fuelUsed;

        if (fuelType.equalsIgnoreCase("Diesel"))
            mileage = mileage * 1.10;
        else if (fuelType.equalsIgnoreCase("Electric"))
            mileage = mileage * 1.25;
        else if (fuelType.equalsIgnoreCase("Petrol"))
            mileage = mileage;
        else
            System.out.println("Unknown fuel type. Using default calculation.");

        return mileage;
    }
}
