package structural.adapter;

public class Laptop implements TypeCCharger {

    private TypeCCharger charger;
    
    public Laptop(TypeCCharger charger){
        this.charger=charger;
    }

    @Override
    public void chargeLaptop() {
        System.err.println("Laptop is charging!!");
       charger.chargeLaptop();
    }
    
}
