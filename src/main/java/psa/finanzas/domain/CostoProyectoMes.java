package psa.finanzas.domain;
import java.util.List;

public class CostoProyectoMes {
	
	private Proyecto proyecto;
	private List<CostoMes> costoMes;
	private double costoTotal;
	
	public CostoProyectoMes(Proyecto proyecto, List<CostoMes> costoMes, double costoTotal ) {
		this.proyecto = proyecto;
		this.costoMes = costoMes;
		this.costoTotal = costoTotal;
	}

	public Proyecto getProyecto() {
		return proyecto;
	}

	public List<CostoMes> getCostoMes() {
		return costoMes;
	}

	public double getCostoTotal() {
		return costoTotal;
	}
	
	
}
