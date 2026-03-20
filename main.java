
package barcelona;

public class main {
    public static void main(String[] args) {
        Barcelona barca = new Barcelona("FC Barcelona", "Messi", 5);
        winniepoo exterior = new winniepoo();
        winniepoo.WinniePooh pooh = exterior.new WinniePooh("Pooh", "Miel");
        System.out.println("Club: " + barca.getNombre_club());
        System.out.println("Comida favorita de Pooh: " + pooh.getComidaFavorita());
    }
}