/**@author DIEGO HERNANDEZ DELGADO
 * Fecha de entrega: 05/12/2018
 * Proyecto final de Algoritmos y Programas I:
 * --------------"MyChemistry-------------- */

/**LIBRERIAS IMPORTADAS PARA PODER ESCUCHAR EVENTOS DE ALGUNA ACCIÓN EN PANTALLA Y EJECUTAR UNA FUNCION */
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import java.awt.event.ActionEvent;

/**CLASE BALANCEADOR_CONTROLADOR*/
public class BalanceadorControlador extends BalanceadorVista{

	private static final long serialVersionUID = 1L;

	public BalanceadorControlador(String title){
		super(title);
		balancear.addActionListener(new ActionListener(){
			public void actionPerformed (ActionEvent ae){
				try{
					Reaccion r = new Reaccion(campo.getText(), MyChemistry.motorSeleccionado());
					resultado.setText(r.getReaccionBalanceada());
				}
				catch(IllegalArgumentException e){
					resultado.setText(e.getMessage());
				}
			}
		});
		borrar.addActionListener(new ActionListener(){
			public void actionPerformed (ActionEvent ae){
				campo.setText("");
				resultado.setText("");
			}
		});
		regresar.addActionListener(new ActionListener(){
			public void actionPerformed (ActionEvent ae){
				dispose();
				new IndexControlador("IndexMyChemistry");
			}
		});
		help.addActionListener(e -> Documentos.abrir(this, "manual.pdf"));
	}


	/**CLASE MAIN PARA REALIZAR TEST (PRUBEA) DE LA CLASE*/
	public static void main(String[] args){
		new BalanceadorControlador("BalanceadorControlador Test MyChemistry");
	}

}
