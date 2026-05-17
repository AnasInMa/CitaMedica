package modelo;

import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

public class CitaMedica {

	private byte prioridad;
	private String numSeguridadSocial, nombrePaciente;
	private Set<String> motivos;
	private EnumEspecialistas especialista;
	private Calendar fechaVisita;
	private float precio;
	private int horasVisita, minutosVisita, segundosVisita; 
	
	private static final short PRECIO_BASE, ES_ESPECIALISTA,
						PRIORIDAD1, PRIORIDAD2, PRIORIDAD3;
	
	static {
		
		PRECIO_BASE = 100;
		ES_ESPECIALISTA = 30;
		
		PRIORIDAD1 = 50;
		PRIORIDAD2 = 100;
		PRIORIDAD3 = 150;
	}
	
	public CitaMedica(byte prioridad, String numSeguridadSocial, String nombrePaciente, Set<String> motivos,
			EnumEspecialistas especialista, Calendar horaVisita) throws Exception {

		this.prioridad = prioridad;
		this.numSeguridadSocial = numSeguridadSocial;
		this.nombrePaciente = nombrePaciente;
		this.motivos = motivos;
		this.especialista = especialista;
		this.fechaVisita = horaVisita;
		
		this.horasVisita = this.fechaVisita.get(Calendar.HOUR_OF_DAY);
		this.minutosVisita = this.fechaVisita.get(Calendar.MINUTE);
		this.segundosVisita = this.fechaVisita.get(Calendar.SECOND);
		
		this.precio = this.precioCita();
	}
	
	public CitaMedica(String numSeguridadSocial, String nombrePaciente, Set<String> motivos,
			EnumEspecialistas especialista, Calendar horaVisita) throws Exception {
		
		this((byte) 0, numSeguridadSocial, nombrePaciente, motivos, especialista, horaVisita);
	}
	
	public float precioCita() throws Exception {
		
		float precio = PRECIO_BASE + (this.especialista != EnumEspecialistas.MEDICINA_GENERAL?  ES_ESPECIALISTA : 0);
		
		if(this.prioridad == 0) {
			
			return precio;
			
		} else if(this.prioridad == 1) {
			
			precio += PRIORIDAD1;
			
		} else if(this.prioridad == 2) {
			
			precio += PRIORIDAD2;
			
		} else if(this.prioridad == 3) {
			
			precio += PRIORIDAD3;
			
		} else {
			
			throw new Exception("ERROR. Prioridad de la cita no válida");
		}
		
		return precio;
				
	}

	public static Calendar convierteHoraStringACalendar(String horaString) {
		Calendar hora = Calendar.getInstance();
		SimpleDateFormat formatoHora = new SimpleDateFormat("HH:mm:ss", Locale.getDefault());
		Date horaDate = null;
		try {
			formatoHora.setLenient(false);
			horaDate = formatoHora.parse(horaString);
			hora.setTime(horaDate);
		} catch (ParseException e) {
			System.out.println("Formato de hora no válido");
		}
		return hora;
	}
	
	public static String toStringHora(Calendar hora) {
		DecimalFormat patron = new DecimalFormat("00");
		return patron.format(hora.get(Calendar.HOUR_OF_DAY))+":"+
		 patron.format(hora.get(Calendar.MINUTE))+":"+
		 patron.format(hora.get(Calendar.SECOND));
		}

	@Override
	public String toString() {

		return this.prioridad  + " - "
				+ this.horasVisita + ":" + this.minutosVisita + ":"+ this.segundosVisita
				+ " - " + this.numSeguridadSocial + " - " + this.nombrePaciente
				+ " - " + this.motivos + " - " + this.especialista.getTitulo() + " - " + this.precio;
	}

	public float getPrecio() {
		return precio;
	}
}
