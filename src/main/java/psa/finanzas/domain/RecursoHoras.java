package psa.finanzas.domain;

public class RecursoHoras {
	
	 private String idRecurso;
	 private double horasDelMes;
	 private String rolId;

	 public RecursoHoras(String idRecurso, double horasDelMes, String rolId ) {
		 this.idRecurso = idRecurso;
		 this.rolId = rolId;
		 this.horasDelMes = horasDelMes;
	 }

	 public String getIdRecurso() {
		 return idRecurso;
	 }

	 public String getIdRol() {
		 return rolId;
	 }

	 public double getHoras() {
		 return horasDelMes;
	 }
	 
}
