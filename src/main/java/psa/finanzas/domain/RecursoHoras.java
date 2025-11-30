package psa.finanzas.domain;

public class RecursoHoras {
	
	 private String idRecurso;
	 private double horasdelMes;
	 private String rolId;

	 public RecursoHoras(String idRecurso, double horasdelMes, String rolId ) {
		 this.idRecurso = idRecurso;
		 this.rolId = rolId;
		 this.horasdelMes = horasdelMes;
	 }

	 public String getIdRecurso() {
		 return idRecurso;
	 }

	 public String getIdRol() {
		 return rolId;
	 }

	 public double getHoras() {
		 return horasdelMes;
	 }
}
