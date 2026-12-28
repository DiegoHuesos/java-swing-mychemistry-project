/**@author DIEGO HERNANDEZ DELGADO
 * Fecha de entrega: 05/12/2018
 * Proyecto final de Algoritmos y Programas I:
 * --------------"MyChemistry-------------- */

/**LIBRERIAS IMPORTADAS PARA PODER CONSTRUIR LA INTERFAZ GRAFICA DE USUARIO */
import javax.swing.*;
import java.awt.*;


/**CLASE BALANCEADOR_VISTA*/
public class BalanceadorVista extends JFrame {

	/**ATRIBUTOS O ELEMENTOS DEL FRAME*/
	private static final long serialVersionUID = 1L;
	ImageIcon imgLupa;
	protected JButton help;
	protected JButton regresar;
	protected JButton balancear;
	protected JButton borrar;
	protected JLabel lblMyChemistry;
	protected JLabel lblFondo;
	protected JTextField campo;
	protected JLabel resultado;
	private JLabel lblUtilizaLosSignos;


	/**METODO CONSTRUCTOR DE BALANCEADOR_VISTA*/
	public BalanceadorVista(String title){
		super(title);

		this.setBounds(180, 135, 930, 618);
		this.setResizable(false);


		this.setDefaultCloseOperation(EXIT_ON_CLOSE);
		getContentPane().setLayout(null);

		/**BUTTON: HELP (AYUDA) */
		help = new JButton("Ayuda");
		help.setFont(new Font("Lucida Grande", Font.PLAIN, 15));
		help.setBounds(811, 16, 88, 40);
		getContentPane().add(help);

		/**TITULO: BALANCEADOR_QUIMICO */
		JLabel lblBalenaceador = new JLabel("Balanceador quimico");
		lblBalenaceador.setForeground(new Color(255, 255, 255));
		lblBalenaceador.setFont(new Font("Adobe Gothic Std", Font.BOLD, 40));
		lblBalenaceador.setBounds(255, 51, 459, 77);
		getContentPane().add(lblBalenaceador);

		/**LABEL: INSTRUCCION_1 */
		lblUtilizaLosSignos = new JLabel("Utiliza los signos de \"=\"  y  \"+\" segun corresponda:");
		lblUtilizaLosSignos.setForeground(new Color(255, 255, 255));
		lblUtilizaLosSignos.setFont(new Font("Adobe Gothic Std", Font.PLAIN, 18));
		lblUtilizaLosSignos.setBounds(255, 158, 434, 53);
		getContentPane().add(lblUtilizaLosSignos);

		/**LABEL: INSTRUCCION_2 */
		JLabel lblEscribeLaReaccin = new JLabel("Escribe la reaccion con mayusculas y minusculas.");
		lblEscribeLaReaccin.setForeground(new Color(255, 255, 255));
		lblEscribeLaReaccin.setFont(new Font("Adobe Gothic Std", Font.PLAIN, 18));
		lblEscribeLaReaccin.setBounds(255, 131, 420, 53);
		getContentPane().add(lblEscribeLaReaccin);

		/**LABEL: RESULTADO*/
		resultado = new JLabel("");
		resultado.setHorizontalAlignment(SwingConstants.CENTER);
		resultado.setForeground(Color.WHITE);
		resultado.setFont(new Font("Adobe Gothic Std", Font.PLAIN, 38));
		resultado.setBounds(29, 374, 870, 88);
		getContentPane().add(resultado);

		/**CAMPO DE TEXTO */
		campo = new JTextField();
		campo.setFont(new Font("Lucida Grande", Font.PLAIN, 24));
		campo.setToolTipText("");
		campo.setHorizontalAlignment(SwingConstants.CENTER);
		campo.setForeground(Color.WHITE);
		campo.setBackground(Color.BLACK);
		campo.setBounds(130, 196, 668, 66);
		getContentPane().add(campo);
		campo.setColumns(10);

		/**BUTTON: REGRESAR*/
		regresar = new JButton(" Menu  ");
		regresar.setFont(new Font("Lucida Grande", Font.PLAIN, 15));
		regresar.setBounds(15, 16, 119, 40);
		getContentPane().add(regresar);

		/**BUTTON: BALANCEAR*/
		balancear = new JButton("Balancear");
		balancear.setFont(new Font("Lucida Grande", Font.PLAIN, 20));
		balancear.setBounds(561, 274, 145, 40);
		getContentPane().add(balancear);

		/**BUTTON: BORRAR*/
		borrar = new JButton("Borrar");
		borrar.setFont(new Font("Lucida Grande", Font.PLAIN, 20));
		borrar.setBounds(287, 274, 119, 40);
		getContentPane().add(borrar);

		/**LABEL: MY_CHEMISTRY (PIE DE PAGINA)*/
		lblMyChemistry = new JLabel("My Chemistry");
		lblMyChemistry.setForeground(new Color(0, 0, 0));
		lblMyChemistry.setFont(new Font("Adobe Gothic Std", Font.PLAIN, 30));
		lblMyChemistry.setBounds(683, 513, 241, 77);
		getContentPane().add(lblMyChemistry);

		/**FONDO: LBL_FONDO */
		lblFondo = new JLabel("");
		lblFondo.setBounds(0, -10, this.getWidth(), this.getHeight());
		getContentPane().add(lblFondo);
		ImageIcon imgFondo= new ImageIcon(this.getClass().getResource("/Images/balance.jpg"));
		Icon icon= new ImageIcon(imgFondo.getImage().getScaledInstance(lblFondo.getWidth(), lblFondo.getHeight(), Image.SCALE_DEFAULT));
		lblFondo.setIcon(icon);
		setVisible(true);

	}

	/**CLASE MAIN PARA REALIZAR TEST (PRUBEA) DE LA CLASE*/
	public static void main(String[] args){
		new BalanceadorVista("BalancedorVista Test MyChemistry");
	}
}
