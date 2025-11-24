package psa.finanzas.domain;

public class RecursoHoras {
	
	 private String idRecurso;
	 private String idRol;
	 private double horas;

	 public RecursoHoras(String idRecurso, String idRol, double horas ) {
		 this.idRecurso = idRecurso;
		 this.idRol = idRol;
		 this.horas = horas;
	 }

	 public String getIdRecurso() {
		 return idRecurso;
	 }

	 public String getIdRol() {
		 return idRol;
	 }

	 public double getHoras() {
		 return horas;
	 }
	 
}
