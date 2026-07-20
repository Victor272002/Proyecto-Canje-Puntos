package proyectocanjepuntoscompleto;


public class Arco {
    private String destino;
    private double tasaCambio;
    private double pesoTransformado;

    // Constructor
    public Arco(String destino, double tasaCambio) {
        this.destino = destino;
        this.tasaCambio = tasaCambio;
        // Transformación matemática para Bellman-Ford
        this.pesoTransformado = -Math.log(tasaCambio);
    }

   

    public String getDestino() {
        return this.destino;
    }

    public double getTasaCambio() {
        return this.tasaCambio;
    }

    public double getPesoTransformado() {
        return this.pesoTransformado;
    }


    public void setDestino(String destino) {
        this.destino = destino;
    }

    public void setTasaCambio(double tasaCambio) {
        this.tasaCambio = tasaCambio;
        // Si se modifica la tasa, se actualiza automáticamente el peso logarítmico
        this.pesoTransformado = -Math.log(tasaCambio);
    }

    public void setPesoTransformado(double pesoTransformado) {
        this.pesoTransformado = pesoTransformado;
    }
}