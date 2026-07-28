public class Estudiante {
    private String nombre;
    private String carne;
    private int edad;
    private int peso;
    private int estatura;

    Estudiante(){

    }

    public Estudiante(String nombre, String carne){
        this.nombre=nombre;
        this.carne=carne;
    }

    public Estudiante(String nombre){
        this.nombre=nombre;
    }

    public void saludar (){
        System.out.println("Hola mi nombre es " + this.nombre );
    }

    //GET y SET
    public String getCarne() {
        return carne;
    }

    public void setCarne(String carne) {
        this.carne = carne;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
