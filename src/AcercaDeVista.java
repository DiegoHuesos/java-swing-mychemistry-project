/**@author DIEGO HERNANDEZ DELGADO
 * Fecha de entrega: 05/12/2018
 * Proyecto final de Algoritmos y Programas I:
 * --------------"MyChemistry-------------- */

/**LIBRERIAS IMPORTADAS PARA PODER CONSTRUIR LA INTERFAZ GRAFICA DE USUARIO */
import java.awt.*;
import javax.swing.*;
import javax.swing.border.Border;


/**CLASE A_CERCA_DE_VISTA*/
public class AcercaDeVista extends JFrame{

	/**ATRIBUTOS DE LA CLASE A_CERCA_DE_VISTA*/
	public static final long serialVersionUID=1l;
	ImageIcon imgLupa;
	protected JButton masInfo;
	protected JButton regresar;
	protected JLabel lblMyChemistry;
	protected JLabel lblFondo;
	private JLabel nombre;
	private JLabel projecto;
	private JLabel fecha;

	/**METODO CONSTRUCTOR DE LA CLASE A_CERCA_DE_VISTA*/
	public AcercaDeVista(String title){
		super(title);
		this.setBounds(180, 135, 930, 618);
		this.setResizable(false);


		this.setDefaultCloseOperation(EXIT_ON_CLOSE);
		getContentPane().setLayout(null);

		/**BUTTON: MENU (REGRESAR)*/
		regresar = new JButton("Menu ");
		regresar.setFont(new Font("Lucida Grande", Font.PLAIN, 16));
		regresar.setBounds(33, 21, 112, 44);
		getContentPane().add(regresar);

		/**BOTON: MAS_INFO*/
		masInfo = new JButton("Trabajo Escrito");
		masInfo.setFont(new Font("Lucida Grande", Font.PLAIN, 16));
		masInfo.setBounds(368, 258, 188, 44);
		getContentPane().add(masInfo);
		Border bf= BorderFactory.createLineBorder(new Color(83), 3);
		this.repaint();
		ImageIcon imgLogo= new ImageIcon(this.getClass().getResource("/Images/logo-ITAM.png"));
		this.repaint();

		/**LABEL: NOMBRE*/
		nombre = new JLabel("Diego Hernandez Delgado");
		nombre.setForeground(Color.WHITE);
		nombre.setFont(new Font("Adobe Gothic Std", Font.PLAIN, 30));
		nombre.setBounds(295, 428, 484, 83);
		getContentPane().add(nombre);

		/**LABEL: PROYECTO FINAL*/
		projecto = new JLabel("Proyecto final: Algoritmos y Programas I");
		projecto.setForeground(Color.WHITE);
		projecto.setFont(new Font("Adobe Gothic Std", Font.PLAIN, 20));
		projecto.setBounds(295, 116, 551, 61);
		getContentPane().add(projecto);

		/**LABEL: FECHA DE ENTREGA*/
		fecha = new JLabel("05-12-2018");
		fecha.setForeground(Color.WHITE);
		fecha.setFont(new Font("Adobe Gothic Std", Font.PLAIN, 30));
		fecha.setBounds(697, 499, 211, 97);
		getContentPane().add(fecha);

		/**LABEL: MY_CHEMESTRY (PIE DE PAGINA)*/
		lblMyChemistry = new JLabel("My Chemistry");
		lblMyChemistry.setForeground(Color.WHITE);
		lblMyChemistry.setFont(new Font("Adobe Gothic Std", Font.PLAIN, 50));
		lblMyChemistry.setBounds(305, 21, 451, 124);
		getContentPane().add(lblMyChemistry);

		/**LABEL: FONDO*/
		lblFondo = new JLabel("");
		lblFondo.setBounds(0, 0, 930, 596);
		getContentPane().add(lblFondo);
		ImageIcon imgFondo= new ImageIcon(this.getClass().getResource("/Images/o.jpg"));
		Icon icon= new ImageIcon(imgFondo.getImage().getScaledInstance(lblFondo.getWidth(), lblFondo.getHeight(), Image.SCALE_DEFAULT));
		lblFondo.setIcon(icon);
		setVisible(true);
	}


	/**CLASE MAIN PARA REALIZAR TEST (PRUBEA) DE LA CLASE*/
	public static void main (String [] args){
		new AcercaDeVista("AcercaDeVista Test MyChemistry");
	}
}
