package mk_project.mk.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class Hablities {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String nombre;

	private String tipo;

	private int attack;
	
    private String url_imagen;

	@OneToOne
	private PJ Personaje;
	
    public Hablities () {
    	super();
    }
    
    public Hablities(String nombre, String tipo, int attack, String url_imagen) {
    	super();
    	this.nombre = nombre;
		this.tipo = tipo;
		this.attack = attack;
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

	public String gettipo() {
		return tipo;
	}

	public void setlugar_elementales(String tipo) {
		this.tipo = tipo;
	}

	public int getattack() {
		return attack;
	}
	
	public void setattack(int attack) {
		this.attack = attack;
	}
	
	public String getUrl_imagen() {
		return url_imagen;
	}

	public void setUrl_imagen(String url_imagen) {
		this.url_imagen = url_imagen;
	}

	public void setPersonaje(PJ pj1) {
		// TODO Auto-generated method stub
		
	}
}