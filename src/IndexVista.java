/**@author DIEGO HERNANDEZ DELGADO
 * Fecha de entrega: 05/12/2018
 * Proyecto final de Algoritmos y Programas I:
 * --------------"MyChemistry-------------- */

/**LIBRERIAS IMPORTADAS PARA PODER CONSTRUIR LA INTERFAZ GRAFICA DE USUARIO */
import javax.swing.*;
import java.awt.*;

/**CLASE INDEX_VISTA: Vista de la pagina principal*/
public class IndexVista extends JFrame {

	/**ATRIBUTOS O ELEMENTOS DEL FRAME*/
	private static final long serialVersionUID = 1L;
	ImageIcon imgLupa;
	JButton help;
	JButton btnInfo;
	JButton btnBalancear;
	JButton btnBuscar;
	JLabel lblMyChemistry;
	JLabel lblFondo;
	private JLabel lupa;
	private JLabel balanceImg;

	/**METODO CONSTRUCTOR DE INDEX_VISTA*/
	public IndexVista(String title){
		super(title);

		this.setBounds(180, 135, 930, 618);
		this.setResizable(false);
		this.setDefaultCloseOperation(EXIT_ON_CLOSE);
		getContentPane().setLayout(null);

		/**IMAGEN BALANZA*/
		balanceImg = new JLabel("");
		balanceImg.setBounds(591, 312, 127, 89);
		getContentPane().add(balanceImg);
		ImageIcon imgBal= new ImageIcon(this.getClass().getResource("/Images/bal.png"));
		Icon iconBal= new ImageIcon(imgBal.getImage().getScaledInstance(balanceImg.getWidth(), balanceImg.getHeight(), Image.SCALE_DEFAULT));
		balanceImg.setIcon(iconBal);
		this.repaint();

		/**IMAGEN LUPA*/
		lupa = new JLabel("");
		lupa.setBounds(209, 322, 90, 79);
		getContentPane().add(lupa);
		ImageIcon imgLupa= new ImageIcon(this.getClass().getResource("/Images/lup.png"));
		Icon iconLupa= new ImageIcon(imgLupa.getImage().getScaledInstance(lupa.getWidth(), lupa.getHeight(), Image.SCALE_DEFAULT));
		lupa.setIcon(iconLupa);
		this.repaint();

		/**BUTTON: BTN_INFO (ACERCA DE */
		btnInfo = new JButton("Acerca de");
		btnInfo.setFont(new Font("Lucida Grande", Font.PLAIN, 16));
		btnInfo.setBounds(22, 29, 127, 56);
		btnInfo.setForeground(new Color(153, 50, 204));
		getContentPane().add(btnInfo);

		/**BUTTON: HELP (AYUDA) */
		help = new JButton("Ayuda");
		help.setFont(new Font("Lucida Grande", Font.PLAIN, 16));
		help.setBounds(798, 29, 101, 56);
		help.setForeground(new Color(106, 90, 205));
		getContentPane().add(help);

		/**BUTTON: BTN_BALANCEAR*/
		btnBalancear = new JButton("Balancear reaccion");
		btnBalancear.setBounds(539, 413, 250, 56);
		btnBalancear.setFont(new Font("Lucida Grande", Font.PLAIN, 19));
		getContentPane().add(btnBalancear);

		/**BUTTON: btn_buscar*/
		btnBuscar = new JButton("Buscar elemento");
		btnBuscar.setBounds(144, 413, 241, 56);
		btnBuscar.setFont(new Font("Lucida Grande", Font.PLAIN, 19));
		getContentPane().add(btnBuscar);

		/**LABEL: LABEL_MY_CHEMESTRY */
		lblMyChemistry = new JLabel("My Chemistry");
		lblMyChemistry.setBounds(221, 155, 661, 146);
		lblMyChemistry.setForeground(Color.WHITE);
		lblMyChemistry.setFont(new Font("Adobe Gothic Std", Font.BOLD, 68));
		getContentPane().add(lblMyChemistry);

		/**FONDO: LBL_FONDO*/
		lblFondo = new JLabel("");
		lblFondo.setBounds(0, -12, 930, 608);
		getContentPane().add(lblFondo);
		ImageIcon imgFondo= new ImageIcon(this.getClass().getResource("/Images/colors.jpg"));
		Icon icon= new ImageIcon(imgFondo.getImage().getScaledInstance(lblFondo.getWidth(), lblFondo.getHeight(), Image.SCALE_DEFAULT));
		lblFondo.setIcon(icon);
		setVisible(true);
	}

	/**CLASE MAIN PARA REALIZAR TEST (PRUBEA) DE LA CLASE*/
	public static void main(String[] args){
		new IndexVista("IndexVista Test MyChemistry");
	}

}
