package modelo;

public enum EnumEspecialistas {

	MEDICINA_GENERAL("Medicina General"),
	CARDIOLOGIA("Cardiología"),
	APARATO_DIGESTIVO("Aparato digestivo"),
	MEDICINA_INTERNA("Medicina interna");
	
	private String titulo;
	
	private EnumEspecialistas(String titulo) {
		
		this.titulo = titulo;
	}
	
	public static String[] getTitulos() {
		
		String[] titulos = new String[EnumEspecialistas.values().length];
		int cont = 0;
		
		for(EnumEspecialistas especialista: EnumEspecialistas.values()) {
			
			titulos[cont] = especialista.getTitulo();
			
			cont++;
		}
		
		return titulos;
	}
	
	public static EnumEspecialistas buscaEspecialista(String texto) {
		
		EnumEspecialistas[] especialistas = EnumEspecialistas.values();
		
		EnumEspecialistas descuentoAux = null;
		
		for(int i = 0; i < especialistas.length; i++) {
			
			if(especialistas[i].getTitulo().equalsIgnoreCase(texto)) {
				
				descuentoAux = especialistas[i];
			}
		}
		
		return descuentoAux;
	}

	public String getTitulo() {
		return titulo;
	}
}
