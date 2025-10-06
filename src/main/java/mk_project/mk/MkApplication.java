package mk_project.mk;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import mk_project.mk.entity.Aldea;
import mk_project.mk.entity.Hablities;
import mk_project.mk.entity.PJ;



@SpringBootApplication
public class MkApplication {

	public static void main(String[] args) {
		SpringApplication.run(MkApplication.class, args);
	}
	
	
	 public void run(String... args) throws Exception {
	        
		 	Aldea aldea1 = new Aldea("Netherrealm", "netherrealm.png");
    		Aldea aldea2 = new Aldea("Earthrealm", "earthrealm.png");
    		Aldea aldea3 = new Aldea("Outworld", "outworld.png");

	        Hablities hab1 = new Hablities("Ice Ball", "Hielo", 250, "ice_ball.png");        // Sub-Zero
    		Hablities hab2 = new Hablities("Spear", "Fuego", 220, "spear.png");             // Scorpion
   			Hablities hab3 = new Hablities("Ice Blast", "Hielo", 230, "ice_blast.png");     // Cyber Sub-Zero
    		Hablities hab4 = new Hablities("Blade of Olympus", "Divino", 350, "blade.png"); // Kratos
    		Hablities hab5 = new Hablities("Shadow Slide", "Sombra", 270, "shadow.png");    // Noob Saibot
    		Hablities hab6 = new Hablities("Smoke Cloud", "Humo", 180, "smoke.png");        // Smoke
    		Hablities hab7 = new Hablities("Hat Toss", "Cuchilla", 240, "hat_toss.png");     // Kung Lao
    		Hablities hab8 = new Hablities("Electric Fly", "Electrico", 260, "fly.png");    // Raiden
    		Hablities hab9 = new Hablities("Blade Spark", "Fuerza", 210, "blade_spark.png"); // Baraka
    		Hablities hab10 = new Hablities("Fireball", "Fuego", 235, "fireball.png");      // Liu Kang


	        PJ pj1 = new PJ("Sub-Zero", 91356, 850, 90111, "Hielo", "subzero.jpg");
	        pj1.setAldea(aldea2);

	        PJ pj2 = new PJ("Scorpion", 90678, 880, 85111, "Fuego", "scorpion.jpg");
	        pj2.setAldea(aldea1);

	        PJ pj3 = new PJ("Cyber Sub-Zero", 88735, 800, 84111, "Hielo", "cybersubzero.jpg");
	        pj3.setAldea(aldea2);

	        PJ pj4 = new PJ("Kratos", 100000, 950, 90111, "Fuego", "kratos.jpg");
	        pj4.setAldea(aldea3);

	        PJ pj5 = new PJ("Noob Saibot", 95988, 1000, 90111, "Teletransportación", "noobsaibot.jpg");
	        pj5.setAldea(aldea1);

	        PJ pj6 = new PJ("Smoke", 87632, 800, 82111, "Humo", "smoke.jpg");
	        pj6.setAldea(aldea2);

	        PJ pj7 = new PJ("Kung Lao", 90000, 980, 95111, "Agilidad", "kunglao.jpg");
	        pj7.setAldea(aldea2);

	        PJ pj8 = new PJ("Raiden", 92000, 900, 94111, "Electricidad", "raiden.jpg");
	        pj8.setAldea(aldea2);

	        PJ pj9 = new PJ("Baraka", 89533, 806, 85111, "Fuerza", "baraka.jpg");
	        pj9.setAldea(aldea3);

	        PJ pj10 = new PJ("Liu Kang", 93256, 808, 87111, "Fuego", "liukang.jpg");
	        pj10.setAldea(aldea2);
	        
	        
	        pj1.setHabilidad(hab1);
   			pj2.setHabilidad(hab2);
    		pj3.setHabilidad(hab3);
    		pj4.setHabilidad(hab4);
    		pj5.setHabilidad(hab5);
    		pj6.setHabilidad(hab6);
    		pj7.setHabilidad(hab7);
    		pj8.setHabilidad(hab8);
    		pj9.setHabilidad(hab9);
    		pj10.setHabilidad(hab10);

	        System.out.println("Personaje: " + pj1.getNombre() 
	                + " | Aldea: " + pj1.getAldea().getNombre() 
	                + " | Habilidad: " + hab1.getNombre());

	        System.out.println("Personaje: " + pj2.getNombre() 
	                + " | Aldea: " + pj2.getAldea().getNombre() 
	                + " | Habilidad: " + hab2.getNombre());
	    }
	
}
