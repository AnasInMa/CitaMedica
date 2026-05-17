package tests;

import java.util.*;

import modelo.*;

public class TestCitaMedica {

	public static void main(String[] args) {

		String[] array = { "Fuerte dolor abdominal" };

		try {
			CitaMedica cita = new CitaMedica((byte) 1, "987655", "Felipe Rodríguez",
					new HashSet<String>(Arrays.asList(array)), EnumEspecialistas.APARATO_DIGESTIVO,
					new GregorianCalendar(2026, 05, 22, 12, 30, 54));

			System.out.println(cita);

		} catch (Exception e) {

			e.printStackTrace();
		}

	}

}
