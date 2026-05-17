package tests;

import java.util.*;

import modelo.*;

public class TextAgendaCitas {

	public static void main(String[] args) {
		
		String[] array = { "Fuerte dolor abdominal" };
		CitaMedica cita;
		AgendaCitas agenda;

		try {
			cita = new CitaMedica((byte) 1, "987655", "Felipe Rodríguez",
					new HashSet<String>(Arrays.asList(array)), EnumEspecialistas.APARATO_DIGESTIVO,
					new GregorianCalendar(2026, 05, 22, 12, 30, 54));

			System.out.println(cita);

			agenda = new AgendaCitas();
			agenda.añadeCita(cita);
			agenda.añadeCita(new CitaMedica((byte) 0, "32322", "María López",
					new HashSet<String>(Arrays.asList(array)), EnumEspecialistas.CARDIOLOGIA,
					new GregorianCalendar(2026, 05, 22, 9, 12, 45)));
			
			System.out.println(agenda);
			
		} catch (Exception e) {

			e.printStackTrace();
			
		}

	}

}
