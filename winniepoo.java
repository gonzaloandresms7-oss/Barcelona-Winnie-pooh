
package barcelona;

public class winniepoo {

public class WinniePooh {
    private String nombre;
    private String comidaFavorita;
    private int nivelHambre;
    private boolean feliz;
    private double peso;

    // --- CONSTRUCTOR ---
    public WinniePooh(String nombre, String comidaFavorita) {
        this.nombre = nombre;
        this.comidaFavorita = comidaFavorita;
        this.nivelHambre = 5;
        this.feliz = true;
        this.peso = 20.5;
    }

    // --- SOBRECARGA DE CONSTRUCTOR ---
    public WinniePooh(String nombre, String comidaFavorita, int nivelHambre, double peso) {
        this.nombre = nombre;
        this.comidaFavorita = comidaFavorita;
        this.nivelHambre = nivelHambre;
        this.peso = peso;
        this.feliz = true;
    }

    // --- GETTERS & SETTERS ---
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public int getNivelHambre() { return nivelHambre; }
    public void setNivelHambre(int nivelHambre) { this.nivelHambre = nivelHambre; }

        public void setComidaFavorita(String comidaFavorita) {
            this.comidaFavorita = comidaFavorita;
        }

        public void setFeliz(boolean feliz) {
            this.feliz = feliz;
        }

        public void setPeso(double peso) {
            this.peso = peso;
        }

        public String getComidaFavorita() {
            return comidaFavorita;
        }

        public boolean isFeliz() {
            return feliz;
        }

        public double getPeso() {
            return peso;
        }

    // --- MÉTODOS ---
    public void comer() {
        nivelHambre--;
        System.out.println(nombre + " está comiendo miel 🍯");
    }

    public void comer(String comida) {
        System.out.println(nombre + " está comiendo " + comida);
    }

    public void dormir() {
        System.out.println(nombre + " está durmiendo 😴");
    }

    public void jugar() {
        System.out.println(nombre + " está jugando");
    }

    public void mostrarInfo() {
        System.out.println(nombre + " ama la " + comidaFavorita);
    }
    }   
}