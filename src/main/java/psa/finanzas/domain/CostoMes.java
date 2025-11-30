package psa.finanzas.domain;

public class CostoMes {

	 private String mes;
	 private double costo;
	 
	 public String getMes() {
		return mes;
	}

	 public double getCosto() {
		 return costo;
	 }

	 public CostoMes(String mes, double costo) {
		 this.mes = mes;
		 this.costo = costo;
	 }

}
