package modelo;

import java.io.*;
import java.util.*;

public class AgendaCitas extends LinkedList<CitaMedica> {

	private static final long serialVersionUID = 1880498985540600319L;
	
	private String cadena;
	private float totalRecaudado;
	
	public AgendaCitas(LinkedList<CitaMedica> citas) {
		
		this.addAll(citas);
		
		this.totalRecaudado = 0;
	}
	
	public AgendaCitas() {
		
		this(new LinkedList<CitaMedica>());
	}
	
	public boolean añadeCita(CitaMedica c) {
		
		return this.add(c);
	}
	
	public float totalRecaudado() {
		
		for(CitaMedica cita : this) {
			
			totalRecaudado += cita.getPrecio();
		}
		
		return totalRecaudado;
	}

	public static String[] motivosArchivo() {
		
		String[] motivos = new String[15];

		BufferedReader br;
		
		try {
			
			br = new BufferedReader(new FileReader(new File("./src/modelo/MotivosConsulta.txt")));
			
			for (int i = 0; i < motivos.length; i++) {
				
				motivos[i] = br.readLine();
			}
			
		} catch (IOException e1) {
			
			e1.printStackTrace();
		}
		
		return motivos;
	}
	
	@Override
	public String toString() {
		
		cadena = this.getClass().getSimpleName();
		
		for(CitaMedica cita : this) {
			
			cadena += "\n\t" + cita;
			totalRecaudado += cita.getPrecio();
		}

		return cadena + "\nTotal Recaudado: " + totalRecaudado;
	}
}
