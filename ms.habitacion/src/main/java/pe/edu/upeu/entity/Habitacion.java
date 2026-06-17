package pe.edu.upeu.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "habitacion")
public class Habitacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idhabitacion;

    @Column(nullable = false)
    private Long idhotel;

    @Column(nullable = false)
    private Long idcategoria;

    @Column(nullable = false, length = 20)
    private String numero;

    @Column(nullable = false)
    private Integer piso;

    @Column(nullable = false)
    private Integer capacidad;

    @Column(nullable = false)
    private Double precioNoche;

    @Column(nullable = false, length = 20)
    private String estado;

    public Long getIdhabitacion() {
        return idhabitacion;
    }

    public void setIdhabitacion(Long idhabitacion) {
        this.idhabitacion = idhabitacion;
    }

    public Long getIdhotel() {
        return idhotel;
    }

    public void setIdhotel(Long idhotel) {
        this.idhotel = idhotel;
    }

    public Long getIdcategoria() {
        return idcategoria;
    }

    public void setIdcategoria(Long idcategoria) {
        this.idcategoria = idcategoria;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public Integer getPiso() {
        return piso;
    }

    public void setPiso(Integer piso) {
        this.piso = piso;
    }

    public Integer getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(Integer capacidad) {
        this.capacidad = capacidad;
    }

    public Double getPrecioNoche() {
        return precioNoche;
    }

    public void setPrecioNoche(Double precioNoche) {
        this.precioNoche = precioNoche;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
