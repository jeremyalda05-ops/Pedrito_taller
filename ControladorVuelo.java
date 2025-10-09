package Taller;

public class ControladorVuelo {
	private Volador volador; 

    public ControladorVuelo(Volador volador) {
        this.volador = volador;
    }

    public void iniciarVuelo() {
        volador.volar();
    }

}
