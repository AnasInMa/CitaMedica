package controlador;

import java.awt.event.*;
import java.io.*;
import java.util.HashSet;

import javax.swing.JOptionPane;

import modelo.AgendaCitas;
import modelo.CitaMedica;
import modelo.EnumEspecialistas;
import vista.Vista;

public class Controlador implements ActionListener{

	private Vista vista;
	private AgendaCitas agenda;
	private CitaMedica cita;
	
	public Controlador(Vista v) {
		
		vista = v;
		agenda = new AgendaCitas();
		
		vista.control(this);
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		
		if(e.getSource() == vista.getbAñadir()) {
			
			//System.out.println("añadir");
			this.añadir();
			
		} else if(e.getSource() == vista.getbCancelar()) {
			
			this.limpiar();
			
		} else if(e.getSource() == vista.getbVerLista()) {
			
			this.ver();
			
		} else if(e.getSource() == vista.getRbNormal()) {
			
			vista.getCbPrioridad().setEnabled(false);
			
		} else {
			
			vista.getCbPrioridad().setEnabled(true);
		}
	}
	
	private void añadir() {

		try (BufferedWriter bw = new BufferedWriter(new FileWriter(new File("./src/modelo/Citas.txt"), true))){
			
			cita = new CitaMedica((byte) vista.getCbPrioridad().getSelectedItem(), vista.getTfSS().getText(),
					vista.getTfNombrePaciente().getText(), new HashSet<String>(),
					EnumEspecialistas.buscaEspecialista(vista.getCbEspecialidad().getSelectedItem().toString()),
					CitaMedica.convierteHoraStringACalendar(vista.getCbHoras().getSelectedItem().toString() + ":33"));

			agenda.add(cita);

			bw.write(cita.toString());
			
			JOptionPane.showMessageDialog(vista, "Cita creada", "Informacion", JOptionPane.INFORMATION_MESSAGE);
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	private void limpiar() {
		
		vista.getRbNormal().setSelected(true);
		
		vista.getCbPrioridad().setEnabled(false);
		vista.getCbPrioridad().setSelectedIndex(0);
		
		vista.getCbHoras().setSelectedIndex(0);
		
		vista.getTfSS().setText("");
		
		vista.getTfNombrePaciente().setText("");
		
		vista.getCbEspecialidad().setSelectedIndex(0);
		
		vista.getListaMotivos().clearSelection();
	}
	
	private void ver() {
		
		
	}

}
