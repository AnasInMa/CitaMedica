package vista;

import java.awt.*;

import javax.swing.*;
import javax.swing.border.*;

import controlador.Controlador;
import modelo.AgendaCitas;
import modelo.EnumEspecialistas;

public class Vista extends JPanel{

	private static final long serialVersionUID = -5752211613049689258L;
	
	private JRadioButton rbNormal, rbUrgente;
	private JComboBox<Byte> cbPrioridad;
	private JComboBox<String> cbEspecialidad, cbHoras;
	private JTextField tfSS, tfNombrePaciente;
	private JButton bAñadir, bCancelar, bVerLista;
	private JList<String> listaMotivos;
	
	public Vista() {
		
		this.setBorder(new EmptyBorder(15,10,15,10));
		this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
		
		this.iniciaComponentes();
		
		this.add(panelDatosCita());
		this.add(panelMotivosCita());
		this.add(panelOperaciones());
	}
	
	private void iniciaComponentes() {
		
		ButtonGroup bg = new ButtonGroup();
		bg.add(rbNormal = new JRadioButton("Normal"));
		bg.add(rbUrgente = new JRadioButton("Urgente"));
		
		this.rbNormal.setSelected(true);
		
		Byte[] prioridades = {1,2,3};
		this.cbPrioridad = new JComboBox<Byte>(prioridades);
		this.cbPrioridad.setEnabled(false);
		
		this.cbEspecialidad = new JComboBox<String>(EnumEspecialistas.getTitulos());
		
		this.tfSS = new JTextField(12);
		this.tfNombrePaciente = new JTextField(12);
		
		String[] horas = new String[13];
		
		for (int i = 0; i < horas.length; i++) {
			
			horas[i] = i + 8 + ":00";
		}
		
		this.cbHoras = new JComboBox<String>(horas);
		
		this.bAñadir = new JButton("Añadir cita");
		this.bCancelar = new JButton("Cancelar");
		this.bVerLista = new JButton("Ver lista citas");
	}

	public void control(Controlador c) {
		
		this.rbNormal.addActionListener(c);
		this.rbUrgente.addActionListener(c);
		
		this.bAñadir.addActionListener(c);
		this.bCancelar.addActionListener(c);
		this.bVerLista.addActionListener(c);
	}
	
	private JPanel panelDatosCita() {
		
		JPanel panel = new JPanel();
		panel.setLayout(new GridBagLayout());
		panel.setBorder(new TitledBorder("Datos cita"));

		añadeGBCIzquierdo(panel);
		añadeGBCDerecho(panel);
		
		return panel;
	}
	
	private void añadeGBCIzquierdo(JPanel panel) {

		GridBagConstraints gbc = new GridBagConstraints();
		gbc.anchor = GridBagConstraints.EAST;
		
		gbc.gridx = 0;
		gbc.gridy = 0;
		panel.add(new JLabel("Tipo de cita: "), gbc);
		
		gbc.gridx = 0;
		gbc.gridy = 1;
		panel.add(new JLabel("Prioridad: "), gbc);
		
		gbc.gridx = 0;
		gbc.gridy = 2;
		panel.add(new JLabel("Especialidad: "), gbc);
		
		gbc.gridx = 0;
		gbc.gridy = 3;
		panel.add(new JLabel("Nº Seguridad Social: "), gbc);
		
		gbc.gridx = 0;
		gbc.gridy = 4;
		panel.add(new JLabel("Nombre paciente: "), gbc);
		
		gbc.gridx = 0;
		gbc.gridy = 5;
		panel.add(new JLabel("Hora visita: "), gbc);
	}
	
	private void añadeGBCDerecho(JPanel panel) {

		GridBagConstraints gbc = new GridBagConstraints();
		gbc.anchor = GridBagConstraints.WEST;
		gbc.insets = new Insets(3, 5, 3, 0);
		
		JPanel panelRB = new JPanel();
		panelRB.add(rbNormal);
		panelRB.add(rbUrgente);
		
		gbc.gridx = 1;
		gbc.gridy = 0;
		panel.add(panelRB, gbc);
		
		gbc.gridx = 1;
		gbc.gridy = 1;
		panel.add(cbPrioridad, gbc);
		
		gbc.gridx = 1;
		gbc.gridy = 2;
		panel.add(cbEspecialidad, gbc);
		
		gbc.gridx = 1;
		gbc.gridy = 3;
		panel.add(tfSS, gbc);
		
		gbc.gridx = 1;
		gbc.gridy = 4;
		panel.add(tfNombrePaciente, gbc);
		
		gbc.gridx = 1;
		gbc.gridy = 5;
		panel.add(cbHoras, gbc);
	}
	
	private JPanel panelMotivosCita() {
		
		JPanel panel = new JPanel();
		panel.setBorder(new TitledBorder("Motivos para solicitar cita1"));
		
		listaMotivos = new JList<String>(AgendaCitas.motivosArchivo());
		
		JScrollPane sp = new JScrollPane(listaMotivos);
		sp.setPreferredSize(new Dimension(180,80));
		
		panel.add(sp);
		
		return panel;
	}
	
	private JPanel panelOperaciones() {
		
		JPanel panel = new JPanel();
		panel.setBorder(new TitledBorder("Operaciones permitidas"));
		
		panel.add(bAñadir);
		panel.add(bCancelar);
		panel.add(bVerLista);
		
		return panel;
	}

	/**
	 * Getters y setters
	 * @return
	 */
	public JRadioButton getRbNormal() {
		return rbNormal;
	}

	public JRadioButton getRbUrgente() {
		return rbUrgente;
	}

	public JComboBox<Byte> getCbPrioridad() {
		return cbPrioridad;
	}

	public JComboBox<String> getCbEspecialidad() {
		return cbEspecialidad;
	}

	public JComboBox<String> getCbHoras() {
		return cbHoras;
	}

	public JTextField getTfSS() {
		return tfSS;
	}

	public JTextField getTfNombrePaciente() {
		return tfNombrePaciente;
	}

	public JButton getbAñadir() {
		return bAñadir;
	}

	public JButton getbCancelar() {
		return bCancelar;
	}

	public JButton getbVerLista() {
		return bVerLista;
	}

	public JList<String> getListaMotivos() {
		return listaMotivos;
	}
}
