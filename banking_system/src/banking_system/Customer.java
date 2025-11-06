package banking_system;

public class Customer {
    private String customerId;
    private String name;
    private String address;
    private String phone;
    

    public Customer(String customerId, String name, String address,String phone) {
        this.customerId = customerId;
        this.name = name;
        this.address = address;
       
        this.phone = phone;   }

    public String getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    
    public String getPhone() {
        return phone;
    }

    public void displayCustomerDetails() {
        System.out.println("Customer ID   : " + customerId);
        System.out.println("Name          : " + name);
        System.out.println("Address       : " + address);
        System.out.println("Phone         : " + phone);
    }
}

