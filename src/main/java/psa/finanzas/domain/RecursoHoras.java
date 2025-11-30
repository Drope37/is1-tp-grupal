package psa.finanzas.domain;

public class RecursoHoras {
	
	 private String idRecurso;
	 private double horas;
	 private String rolId;

	 public RecursoHoras(String idRecurso, double horas, String rolId ) {
		 this.idRecurso = idRecurso;
		 this.rolId = rolId;
		 this.horas = horas;
	 }

	 public String getIdRecurso() {
		 return idRecurso;
	 }

	 public String getIdRol() {
		 return rolId;
	 }

	 public double getHoras() {
		 return horas;
	 }
}
