public class alumno {
    Integer id;
    String nombre;
    double promedio;
    
    public Integer getid(){
        return id;
    }

    public void setid(Integer id){
        this.id = id;
    }
     
    public String getNombre(){
        return nombre;
    }

    public void setPromedio(double promedio){
        this.promedio = promedio;
    }
    
    public double getPromedio(){
        return promedio;
    }

    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return "alumno [id=" + id + ", nombre=" + nombre + ", promedio=" + promedio + "]";
    }

    

}
