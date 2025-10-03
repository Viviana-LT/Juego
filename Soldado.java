public class Soldado {
    private String nombre;
    private int nivelAtaque;
    private int nivelDefenza;
    private int nivelVida;
    private int vidaActual;
    private int velocidad;
    private String actitud;
    private boolean vive;

    private int fila;
    private int columna;
    private int ejercito;
    public Soldado(String nombre, int vidaActual, int fila, int columna, int ejercito) {
        this.nombre = nombre;
        this.vidaActual = vidaActual;
        this.fila = fila;
        this.columna = columna;
        this.ejercito = ejercito;
    }
    public Soldado(){
        nombre="No hay nombre";
    }
    public Soldado(String nombre, String actitud, int vidaActual, boolean vive, int velocidad){
        this.nombre=nombre;
        this.actitud=actitud;
        this.vidaActual=vidaActual;
        this.vive=vive;
        this.velocidad=velocidad;
    }

    public void atacar(){
        if(vive){
            actitud="ofensiva";
            avanzar();
        }
    }
    public void defender(){
        if(vive){
            actitud="defensiva";
            velocidad=0;
        }
    }
    public void avanzar(){
        velocidad++;
    }
    public void retroceder(){
        if (velocidad>0){
            velocidad=0;
            actitud="defeniva";
        }if (velocidad==0){
            velocidad--;
        }
    }
    public void serAtacado(){
        vidaActual--;
        if(vidaActual==0){
            vive=false;
        }
    }
    public void huir(){
        velocidad+=2;
    }
    public int SetVidaActual() {
        return vidaActual;
    }
    public int getVidaActual() {
        return vidaActual;
    }

    public String getNombre() {
        return nombre;
    }
    
    public int getFila() {
        return fila;
    }
    public int getColumna() {
        return columna;
    }
    public int getEjercito() {
        return ejercito;
    }
    public String toString() {
        return nombre + " -> Vida: "+vidaActual+" -- Actitud: "+actitud+" -- Vive?: "+vive+" -- Velocidad: "+velocidad+
        " -- Pos:["+fila+", "+columna+"]";
    }

}
