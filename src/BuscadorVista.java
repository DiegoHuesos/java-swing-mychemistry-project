/**@author DIEGO HERNÁNDEZ DELGADO
 * Fecha de entrega: 05/12/2018
 * Proyecto final de Algoritmos y Programas I:
 * --------------"MyChemistry-------------- */

/**LIBRERÍAS IMPORTADAS PARA PODER CONSTRUIR LA INTERFAZ GRÁFICA DE USUARIO */
import javax.swing.*;
import java.awt.*;


/**CLASE BUSCADOR_VISTA*/
public class BuscadorVista extends JFrame {

	/**ATRIBUTOS O ELEMENTOS DEL FRAME*/
	private static final long serialVersionUID = 1L;
	BuscadorElementos app;
	protected JButton help;
	protected JButton regresar;
	protected JButton buscar;
	protected JButton borrar;
	protected JLabel lblMyChemistry;
	protected JLabel lblFondo;
	protected JTextField campo;
	protected JLabel frage;
	protected JRadioButton porSimbolo, porNombre, porNumAtomico, porNumOxid, porPeriodo, porGrupo, porDescubridor, porAnio;
	protected ButtonGroup bg;
	protected JTextArea areaRes;


	/**METODO CONSTRUCTOR DE BUSCADOR_VISTA*/
	public BuscadorVista(String title){
		super(title);
		this.setBounds(180, 135, 930, 618);
		this.setResizable(false);
		this.setDefaultCloseOperation(EXIT_ON_CLOSE);
		app= new BuscadorElementos();

		/**TEXT_AREA areaRes*/
		areaRes = new JTextArea();
		areaRes.setFont(new Font("Lucida Grande", Font.BOLD, 18));
		areaRes.setForeground(Color.WHITE);
		areaRes.setBackground(new Color(0,0,0,0));
		areaRes.setOpaque(false);
		areaRes.setBounds(283, 258, 507, 309);
		getContentPane().add(areaRes);


		/**BOTÓN REGRESAR*/
		regresar = new JButton(" Menu");
		regresar.setFont(new Font("Lucida Grande", Font.PLAIN, 16));
		regresar.setBounds(16, 23, 119, 49);
		getContentPane().add(regresar);

		/**BOTÓN HELP*/
		getContentPane().setLayout(null);
		help = new JButton("Ayuda");
		help.setFont(new Font("Lucida Grande", Font.PLAIN, 16));
		help.setBounds(809, 19, 99, 49);
		getContentPane().add(help);

		/**LABEL PREGUNTA (FRAGE) "Buscar elemento por:"*/
		frage = new JLabel("Buscar elemento por:");
		frage.setForeground(Color.WHITE);
		frage.setFont(new Font("Adobe Gothic Std", Font.PLAIN, 34));
		frage.setBounds(261, 16, 366, 67);
		getContentPane().add(frage);

		/**TEXT_FIELD CAMPO*/
		campo = new JTextField();
		campo.setFont(new Font("Lucida Grande", Font.PLAIN, 18));
		campo.setToolTipText("");
		campo.setHorizontalAlignment(SwingConstants.CENTER);
		campo.setForeground(Color.WHITE);
		campo.setBackground(Color.BLACK);
		campo.setBounds(283, 153, 284, 49);
		getContentPane().add(campo);
		campo.setColumns(10);

		/**BOTÓN BORRAR*/
		borrar = new JButton("Borrar");
		borrar.setFont(new Font("Lucida Grande", Font.PLAIN, 17));
		borrar.setBounds(579, 157, 119, 43);
		getContentPane().add(borrar);

		/**BOTÓN BUSCAR*/
		buscar = new JButton("Buscar");
		buscar.setFont(new Font("Lucida Grande", Font.PLAIN, 17));
		buscar.setBounds(370, 203, 111, 43);
		getContentPane().add(buscar);

		/**LABEL PIE DE PAGINA MY_CHEMESTRY */
		lblMyChemistry = new JLabel("My Chemistry");
		lblMyChemistry.setForeground(new Color(255, 255, 255));
		lblMyChemistry.setFont(new Font("Adobe Gothic Std", Font.PLAIN, 34));
		lblMyChemistry.setBounds(668, 512, 322, 84);
		getContentPane().add(lblMyChemistry);


		/**BUTTON GROUP */
		bg= new ButtonGroup();

		/**RADIO BUTTON:  POR_NOMBRE*/
		porNombre = new JRadioButton("nombre");
		porNombre.setSelected(true);
		bg.add(porNombre);
		porNombre.setForeground(Color.WHITE);
		porNombre.setFont(new Font("Lucida Grande", Font.BOLD, 18));
		porNombre.setBounds(172, 79, 111, 21);
		porNombre.setBackground(new Color(0,0,0,0));
		porNombre.setOpaque(false);
		getContentPane().add(porNombre);

		/**RADIO BUTTON:  POR_SIMBOLO*/
		porSimbolo = new JRadioButton("simbolo");
		bg.add(porSimbolo);
		porSimbolo.setForeground(Color.BLACK);
		porSimbolo.setFont(new Font("Lucida Grande", Font.BOLD, 18));
		porSimbolo.setBounds(317, 75, 123, 29);
		porSimbolo.setBackground(new Color(0,0,0,0));
		porSimbolo.setOpaque(false);
		getContentPane().add(porSimbolo);

		/**RADIO BUTTON:  POR_NUM_ATOMICO*/
		porNumAtomico = new JRadioButton("num. atomico");
		bg.add(porNumAtomico);
		porNumAtomico.setForeground(Color.BLACK);
		porNumAtomico.setFont(new Font("Lucida Grande", Font.BOLD, 18));
		porNumAtomico.setBounds(458, 75, 169, 29);
		porNumAtomico.setBackground(new Color(0,0,0,0));
		porNumAtomico.setOpaque(false);
		getContentPane().add(porNumAtomico);

		/**RADIO BUTTON:  POR_NUM_OXID*/
		porNumOxid = new JRadioButton("valencia");
		bg.add(porNumOxid);
		porNumOxid.setForeground(Color.BLACK);
		porNumOxid.setFont(new Font("Lucida Grande", Font.BOLD, 18));
		porNumOxid.setBounds(648, 75, 119, 29);
		porNumOxid.setBackground(new Color(0,0,0,0));
		porNumOxid.setOpaque(false);
		getContentPane().add(porNumOxid);

		/**RADIO BUTTON:  POR_PERIODO*/
		porPeriodo = new JRadioButton("periodo");
		bg.add(porPeriodo);
		porPeriodo.setForeground(Color.WHITE);
		porPeriodo.setFont(new Font("Lucida Grande", Font.BOLD, 18));
		porPeriodo.setBounds(160, 112, 111, 29);
		porPeriodo.setBackground(new Color(0,0,0,0));
		porPeriodo.setOpaque(false);
		getContentPane().add(porPeriodo);

		/**RADIO BUTTON:  POR_GRUPO*/
		porGrupo = new JRadioButton("grupo");
		bg.add(porGrupo);
		porGrupo.setForeground(Color.BLACK);
		porGrupo.setFont(new Font("Lucida Grande", Font.BOLD, 18));
		porGrupo.setBounds(339, 112, 99, 29);
		porGrupo.setBackground(new Color(0,0,0,0));
		porGrupo.setOpaque(false);
		getContentPane().add(porGrupo);

		/**RADIO BUTTON:  POR_DESCUBRIDOR*/
		porDescubridor = new JRadioButton("descubridor");
		bg.add(porDescubridor);
		porDescubridor.setForeground(Color.BLACK);
		porDescubridor.setFont(new Font("Lucida Grande", Font.BOLD, 18));
		porDescubridor.setBounds(484, 112, 155, 29);
		porDescubridor.setBackground(new Color(0,0,0,0));
		porDescubridor.setOpaque(false);
		getContentPane().add(porDescubridor);

		/**RADIO BUTTON:  POR_ANIO*/
		porAnio = new JRadioButton("anio");
		bg.add(porAnio);
		porAnio.setForeground(Color.BLACK);
		porAnio.setFont(new Font("Lucida Grande", Font.BOLD, 18));
		porAnio.setBounds(668, 112, 99, 29);
		porAnio.setBackground(new Color(0,0,0,0));
		porAnio.setOpaque(false);
		getContentPane().add(porAnio);


		/**LABEL FONDO*/
		lblFondo = new JLabel("");
		lblFondo.setBounds(0, -22, this.getWidth(), this.getHeight());
		getContentPane().add(lblFondo);
		ImageIcon imgFondo= new ImageIcon(this.getClass().getResource("/Images/blue.jpg"));
		Icon icon= new ImageIcon(imgFondo.getImage().getScaledInstance(lblFondo.getWidth(), lblFondo.getHeight(), Image.SCALE_DEFAULT));
		lblFondo.setIcon(icon);

		setVisible(true);


	}

	/**CLASE MAIN PARA REALIZAR TEST (PRUBEA) DE LA CLASE*/
	public static void main(String[] args){
		new BuscadorVista("BuscadorVista Test MyChemistry");
	}
}
