package mk_project.mk.entity;

import com.fasterxml.jackson.annotation.JsonInclude;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;

@Entity
public class PJ {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String nombre;
    
    private int vida;

	private int ataque;

	private int resistencia;

	private String ataques_elementales;
    
	
    private String url_imagen;
    
    @OneToOne
    @JoinColumn(name = "Habilidad_ID")
    @JsonInclude // <--- ¡Añade esta línea!
    private Hablities habilidad;

	@ManyToOne
	@JoinColumn(name="Aldea_ID")
	private Aldea aldea; 
	
	public PJ () {
    	super();
    }
    
    public PJ(String nombre, int vida, int ataque, int resistencia, String ataques_elementales, String url_imagen) {
    	super();
    	this.nombre = nombre;
    	this.vida = vida;
		this.ataque = ataque;
		this.resistencia = resistencia;
		this.ataques_elementales = ataques_elementales;
    	this.url_imagen = url_imagen;
    }
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getvida() {
		return vida;
	}
	public void setvida(int vida) {
		this.vida = vida;
	}

	public int getataque() {
		return ataque;
	}
	public void setataque(int ataque) {
		this.ataque = ataque;
	}
	
	public int getresistencia() {
		return resistencia;
	}
	public void setresistencia(int resistencia) {
		this.resistencia = resistencia;
	}

	public String getataques_elementales() {
		return ataques_elementales;
	}

	public void setataques_elementales(String ataques_elementales) {
		this.ataques_elementales = ataques_elementales;
	}

	public String getUrl_imagen() {
		return url_imagen;
	}

	public void setUrl_imagen(String url_imagen) {
		this.url_imagen = url_imagen;
	}

	public void setAldea(Aldea aldea) {
        this.aldea = aldea; 
    }

    public Aldea getAldea() {
        return this.aldea;
    }

	public Hablities getHabilidad() {
    return this.habilidad;
}
	public void setHabilidad(Hablities habilidad) {
    this.habilidad = habilidad;
}
}