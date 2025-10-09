package Taller;

public class Main {

    public static void main(String[] args) {

        
        Volador ave = new Ave("LOLO", 5, "Loro");
        Volador avion = new Avion("737-200", "Boeing", "Alexis Ibath");

        
        ControladorVuelo control1 = new ControladorVuelo(ave);
        ControladorVuelo control2 = new ControladorVuelo(avion);

        
        System.out.println("=== Información del vuelo ===");
        control1.iniciarVuelo(); 
        control2.iniciarVuelo(); 

        
        System.out.println("\nEsta ave se llama Piolín y hace así:");
        ((Ave)ave).emitirSonido(); 

        System.out.println("\nEl avión modelo 737-200 de Boeing está siendo pilotado por Roger Herrera.");
    }
}

