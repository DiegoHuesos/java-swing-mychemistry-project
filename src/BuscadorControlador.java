/**@author DIEGO HERNANDEZ DELGADO
 * Fecha de entrega: 05/12/2018
 * Proyecto final de Algoritmos y Programas I:
 * --------------"MyChemistry-------------- */

/**LIBRERIAS IMPORTADAS PARA PODER ESCUCHAR EVENTOS DE ALGUNA ACCION EN PANTALLA Y EJECUTAR UNA FUNCION */
import java.awt.event.ActionListener;

import javax.swing.JOptionPane;

import java.awt.event.ActionEvent;

/**CLASE BUSCADOR_CONTROLADOR*/
public class BuscadorControlador extends BuscadorVista{

	private static final long serialVersionUID = 1L;

	public BuscadorControlador (String title){
		super(title);

		buscar.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent ae){
				String txt = campo.getText().trim();
                if (txt.isEmpty()) {
                    areaRes.setText("Escribe un valor para buscar.");
                    areaRes.setVisible(true);
                    return;
                }
				String res="";

				try{
					if(porNombre.isSelected()){
						res=app.buscarPorNombre(txt);
					}
					if(porSimbolo.isSelected()){
						res=app.buscarPorSimbolo(txt);
					}
					if(porNumAtomico.isSelected()){
						res=app.buscarPorNumAtomico(txt);
					}
					if(porNumOxid.isSelected()){
						res=app.buscarPorNumOxid(txt);
					}
					if(porPeriodo.isSelected()){
						res=app.buscarPorPeriodo(txt);
					}
					if(porGrupo.isSelected()){
						res=app.buscarPorGrupo(txt);
					}
					if(porAnio.isSelected()){
						res=app.buscarPorAnio(txt);
					}
					if(porDescubridor.isSelected()){
						res=app.buscarPorDescubridor(txt);
					}
					if(res.equals(""))
						res="No se encontró el elemento.";
					areaRes.setText(res);
					areaRes.setVisible(true);
				}catch(NumberFormatException e){
					JOptionPane.showMessageDialog(null, "No se encontró el elemento.\nVerifica el valor y el filtro de búsqueda.");
				}
			}
		});
		borrar.addActionListener(new ActionListener(){
			public void actionPerformed (ActionEvent ae){
				campo.setText("");
				areaRes.setText("");
				areaRes.setVisible(false);
			}
		});
		regresar.addActionListener(new ActionListener(){
			public void actionPerformed (ActionEvent ae){
				dispose();
				new IndexControlador("Index MyChemistry");
			}
		});
		help.addActionListener(e -> Documentos.abrir(this, "manual.pdf"));
	}


	/**CLASE MAIN PARA REALIZAR TEST (PRUBEA) DE LA CLASE*/
	public static void main(String[] args){
		new BuscadorControlador("BuscadorControlador Test MyChemistry");
	}
}
