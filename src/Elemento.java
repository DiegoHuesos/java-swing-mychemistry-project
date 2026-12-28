/**@author DIEGO HERNÁNDEZ DELGADO
 * Fecha de entrega: 05/12/2018
 * Proyecto final de Algoritmos y Programas I:
 * --------------"MyChemistry-------------- */

/**CLASE IMPORTADA: ArrayList para utilizar listas.*/
import java.util.ArrayList;

/**CLASE ELEMENTO*/
public class Elemento {

	/**ATRIBUTOS*/
	private int numAtomico;
	private String simbolo;
	private String nombre;
	private ArrayList<Integer> numOxid;
	private double pesoAtomico;
	private int periodo;
	private int grupo;
	private double densidad;
	private double puntoFusion;
	private double puntoEbullision;
	private String anioDescubrimiento;
	private String descubridor;

	/**MÉTODO CONSTRUCTOR DE LA CLASE ELEMENTO*/
	public Elemento(int numAtomico, String simbolo, String nombre, ArrayList<Integer> numOxid,
			double pesoAtomico, int periodo, int grupo, double densidad, double puntoFusion,
			double puntoEbullision, String anioDescubrimiento, String descubridor){
		this.numAtomico=numAtomico;
		this.simbolo=simbolo;
		this.nombre=nombre;
		this.numOxid=numOxid;
		this.pesoAtomico=pesoAtomico;
		this.periodo=periodo;
		this.grupo=grupo;
		this.densidad=densidad;
		this.puntoFusion=puntoFusion;
		this.puntoEbullision=puntoEbullision;
		this.anioDescubrimiento=anioDescubrimiento;
		this.descubridor=descubridor;
	}



	/**FUNCIONALIDAD MÍNIMA REQUERIDA*/

	/**EQUALS: @param Elemento otro*/
	public boolean equals(Elemento otro){
		boolean resp=false;
		if(this.numAtomico==otro.numAtomico)
			resp=true;
		return resp;
	}
	/**COMPARE_TO: @param Elemento otro*/
	public int compareTo(Elemento otro){
		int resp=0;
		if(this.numAtomico < otro.numAtomico)
			resp=-1;
		if(this.numAtomico > otro.numAtomico)
			resp=1;
		return resp;
	}
	/**TO_STRING*/
	public String toString(){
		StringBuilder sb = new StringBuilder();
		sb.append("          "+this.nombre.toUpperCase()+"\n");
		sb.append("   Numero atomico:   "+this.numAtomico+"\n");
		sb.append("   Simbolo quimico:  "+this.simbolo+"\n");
		sb.append("   Numero oxidacion:  "+this.numOxid.toString()+"\n");
		sb.append("   Peso atomico:     "+this.pesoAtomico+"\n");
		sb.append("   Periodo:          "+this.periodo+"\n");
		sb.append("   Grupo:            "+this.grupo+"\n");
		sb.append("   Densidad:         "+this.densidad+"\n");
		sb.append("   Punto de fusion:  "+this.puntoFusion+"\n");
		sb.append("   Punto ebullision: "+this.puntoEbullision+"\n");
		sb.append("   Anio descubrimiento:"+this.anioDescubrimiento+"\n");
		sb.append("   Descubridor:      "+this.descubridor+"\n");
		return sb.toString();
	}

	/**GETTERS DE LA CLASE ELEMENTO*/
	public int getNumAtomico() {
		return numAtomico;
	}

	public String getSimbolo() {
		return this.simbolo;
	}

	public String getNombre() {
		return nombre;
	}

	public ArrayList<Integer> getNumOxid() {
		return numOxid;
	}

	public double getPesoAtomico() {
		return pesoAtomico;
	}

	public int getPeriodo() {
		return periodo;
	}

	public int getGrupo() {
		return grupo;
	}

	public double getDensidad() {
		return densidad;
	}

	public double getPuntoFusion() {
		return puntoFusion;
	}

	public double getPuntoEbullision() {
		return puntoEbullision;
	}

	public String getAnioDescubrimiento() {
		return anioDescubrimiento;
	}

	public String getDescubridor() {
		return descubridor;
	}

}
