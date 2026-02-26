public class Libro {

    private String Titulo;
    private String Autor;
    private int CantDisponible;

    public Libro(String Titulo, String Autor, int CantDisponible) {
        this.Titulo = Titulo;
        this.Autor = Autor;
        this.CantDisponible = CantDisponible;
    }

    public String getTitulo() {
        return Titulo;
    }

    public void setTitulo(String titulo) {
        Titulo = titulo;
    }

    public int getCantDisponible() {
        return CantDisponible;
    }

    public void setCantDisponible(int cantDisponible) {
        CantDisponible = cantDisponible;
    }

    public boolean PrestarLibro(int CantidadSolicitada){

        if(CantidadSolicitada<=CantDisponible){
            CantDisponible -= CantidadSolicitada;
            return true;
        }else{
            return false;
        }
    }

    public String MostrarInformacion(){
        return Titulo + " disponible " + CantDisponible;
    }
}

