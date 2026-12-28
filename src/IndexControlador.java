/**@author DIEGO HERNANDEZ DELGADO
 * Fecha de entrega: 05/12/2018
 * Proyecto final de Algoritmos y Programas I:
 * --------------"MyChemistry-------------- */

/**LIBRERIAS IMPORTADAS PARA PODER ESCUCHAR EVENTOS DE ALGUNA ACCION EN PANTALLA Y EJECUTAR UNA FUNCION */
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import java.awt.event.ActionEvent;

/**CLASE INDEX_CONTROLADOR*/
public class IndexControlador extends IndexVista{

	public static final long serialVersionUID=1l;

	public IndexControlador (String title){
		super(title);

		btnBuscar.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent ae){
				dispose();
				new BuscadorControlador("Buscador MyChemistry");
			}
		});
		btnBalancear.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent ae){
				dispose();
				new BalanceadorControlador("Balanceador MyChemistry");
			}
		});
		btnInfo.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent ae){
				dispose();
				new AcercaDeControlador("A cerca de MyChemistry");
			}
		});

		help.addActionListener(e -> Documentos.abrir(this, "manual.pdf"));
	}

	/**CLASE MAIN PARA REALIZAR TEST (PRUBEA) DE LA CLASE*/
	public static void main(String[] args){
		new IndexControlador("IndexControlador MyChemistry Test");
	}
}
