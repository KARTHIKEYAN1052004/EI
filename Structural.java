// Adapter Pattern Example: EU Plug to USA Socket

class EuropeanPlug {
    public String supplyPowerEU() {
        return "220V power";
    }
}

interface USASocket {
    String supplyPowerUSA();
}

class EuropeanToUSAAdapter implements USASocket {
    private EuropeanPlug plug;
    public EuropeanToUSAAdapter(EuropeanPlug plug) { this.plug = plug; }
    public String supplyPowerUSA() {
        return "Converted " + plug.supplyPowerEU() + " to 110V power";
    }
}

public class AdapterDemo {
    public static void main(String[] args) {
        EuropeanPlug euPlug = new EuropeanPlug();
        USASocket socket = new EuropeanToUSAAdapter(euPlug);
        System.out.println(socket.supplyPowerUSA());
    }
}