package SOLID;

interface CustomerDiscount {
    double getDiscount();
}

class RegularCustomer implements CustomerDiscount {
    @Override
    public double getDiscount() {
        return 0.0;
    }
}

class LoyalCustomer implements CustomerDiscount {
    @Override
    public double getDiscount() {
        return 10.0;
    }
}

class VipCustomer implements CustomerDiscount {
    @Override
    public double getDiscount() {
        return 20.0;
    }
}

class PartnerCustomer implements CustomerDiscount {
    @Override
    public double getDiscount() {
        return 15.0;
    }
}

class DiscountService {
    public void applyDiscount(CustomerDiscount customer) {
        System.out.println("Знижка для клієнта: " + customer.getDiscount() + "%");
    }
}

public class Task2_OCP {
    public static void main(String[] args) {
        DiscountService service = new DiscountService();

        service.applyDiscount(new RegularCustomer());
        service.applyDiscount(new LoyalCustomer());
        service.applyDiscount(new VipCustomer());
        service.applyDiscount(new PartnerCustomer()); // новий клієнт працює одразу
    }
}