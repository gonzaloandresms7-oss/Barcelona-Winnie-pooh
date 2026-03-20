
package barcelona;

public class Barcelona {
public String Nombre_club="Futbol Club Barcelona";
public int Año_fundacion=1899;
public int Champions=5;
public String Max_leyenda="Lionel Andrés Messi";
public boolean Primero_liga;

public Barcelona(String Nombre_club,String Max_leyenda,int Champions){
    this.Nombre_club=Nombre_club;
    this.Max_leyenda=Max_leyenda;
    this.Champions=Champions;
}
public Barcelona(String Nombre_club,String Max_leyenda,int Champions,int Año_fundacion){
    this.Nombre_club=Nombre_club;
    this.Max_leyenda=Max_leyenda;
    this.Champions=Champions;
    this.Año_fundacion=Año_fundacion;
}
public void gol(){
    System.out.println("Golazoooo");
}
public void victoria(){
    System.out.println("+3 puntos, ganaste el partido");
}
public void clasico(){
    System.out.println("Ganaste el clasico contra el Madrid");
}
public void himnno(){
    System.out.println("Tot el camp, és un clam, som la gent blaugrana...");
}
public void campeon(){
    this.Champions+=1;
    System.out.println("Felicidades haz ganado la champions league");
}
public void campeon(int Champions){
    this.Champions+=1;
    System.out.println("Felicidades haz ganado la champions league");
}
    public void setNombre_club(String Nombre_club) {
        this.Nombre_club = Nombre_club;
    }

    public void setAño_fundacion(int Año_fundacion) {
        this.Año_fundacion = Año_fundacion;
    }

    public void setChampions(int Champions) {
        this.Champions = Champions;
    }

    public void setMax_leyenda(String Max_leyenda) {
        this.Max_leyenda = Max_leyenda;
    }

    public String getNombre_club() {
        return Nombre_club;
    }

    public int getAño_fundacion() {
        return Año_fundacion;
    }

    public int getChampions() {
        return Champions;
    }

    public String getMax_leyenda() {
        return Max_leyenda;
    }
    
}
