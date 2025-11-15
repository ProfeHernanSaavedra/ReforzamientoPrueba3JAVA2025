
package modelo;

/**
 *
 * @author Papá
 */
public class Libro {
    
    private String codigo,nombre,formato,categoria,autor;
    private int pagina ;
    private boolean nuevo;

    public Libro() {
    }

    public Libro(String codigo, String nombre, String formato, String categoria, String autor, int pagina, boolean nuevo) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.formato = formato;
        this.categoria = categoria;
        this.autor = autor;
        this.pagina = pagina;
        this.nuevo = nuevo;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getFormato() {
        return formato;
    }

    public void setFormato(String formato) {
        this.formato = formato;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getPagina() {
        return pagina;
    }

    public void setPagina(int pagina) {
        this.pagina = pagina;
    }

    public boolean isNuevo() {
        return nuevo;
    }

    public void setNuevo(boolean nuevo) {
        this.nuevo = nuevo;
    }

    @Override
    public String toString() {
        return "Libro{" + "codigo=" + codigo + ", nombre=" + nombre + ", formato=" + formato + ", categoria=" + categoria + ", autor=" + autor + ", pagina=" + pagina + ", nuevo=" + nuevo + '}';
    }
    
    
    
}
