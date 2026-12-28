/**@author DIEGO HERNANDEZ DELGADO
 * Fecha de entrega: 05/12/2018
 * Proyecto final de Algoritmos y Programas I:
 * --------------"MyChemistry-------------- */

/**LIBRERIAS IMPORTADAS PARA PODER ESCUCHAR EVENTOS DE ALGUNA ACCION EN PANTALLA Y EJECUTAR UNA FUNCION */
import java.awt.event.ActionListener;

import javax.swing.JOptionPane;

import java.awt.event.ActionEvent;

/**CLASE ACERCA_DE_CONTROLADOR*/
public class AcercaDeControlador extends AcercaDeVista{
	final static long serialVersionUID=1l;

	/**METODO CONSTRUCTOR DE LA CLASE A_CERCA_DE_CONTROLADOR*/
	public AcercaDeControlador(String title){
		super(title);

		regresar.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent ae){
				dispose();
				new IndexControlador("IndexMyChemistry");
			}
		});


		masInfo.addActionListener(e -> Documentos.abrir(this, "informe.pdf"));
	}

	/**CLASE MAIN PARA REALIZAR TEST (PRUBEA) DE LA CLASE*/
	public static void main(String[] args){
		new AcercaDeControlador("ACercaDeControlador Test MyChemistry");
	}
}
