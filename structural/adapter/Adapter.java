package structural.adapter;

public class Adapter implements TypeCCharger {
    private RoundPinCharger roundPinCharger;
    public Adapter(RoundPinCharger roundPinCharger) {
        this.roundPinCharger = roundPinCharger;
    }
    @Override
    public void chargeLaptop() {
        System.out.println("Adapter converts round pin to C type...");
        roundPinCharger.chargeWithRoundPin();
    }
    
}
