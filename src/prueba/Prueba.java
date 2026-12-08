package prueba;

public class Prueba {
	
	private int id;
    private String nombre;
    private boolean activo;

    public Prueba(int id, String nombre, boolean activo) {
        this.id = id;
        this.nombre = nombre;
        this.activo = activo;
    }

    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getNombre() {
        return nombre;
    }
    
   
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public boolean isActivo() {
        return activo;
    }
    
    public void setActivo(boolean activo) {
        this.activo = activo;
    }
    
	public static void main(String[] args) {
        System.out.println("Proyecto Semana Seis en adelante iniciado con éxito.");
   
       
    }

}
