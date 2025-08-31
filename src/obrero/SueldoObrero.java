package obrero;

public class SueldoObrero {
	// Atributos privados
    private int codigo;
    private String nombre;
    private int horasTrabajadas;
    private double tarifaPorHora;
    
    // Métodos constructores
    public SueldoObrero() {
	}
	
	public SueldoObrero(int codigo, String nombre, int horasTrabajadas, double tarifaPorHora) {
		this.codigo = codigo;
		this.nombre = nombre;
		this.horasTrabajadas = horasTrabajadas;
		this.tarifaPorHora = tarifaPorHora;
	}

	// Métodos set/get
	public int getCodigo() {
		return codigo;
	}

	public void setCodigo(int codigo) {
		this.codigo = codigo;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getHorasTrabajadas() {
		return horasTrabajadas;
	}

	public void setHorasTrabajadas(int horasTrabajadas) {
		this.horasTrabajadas = horasTrabajadas;
	}

	public double getTarifaPorHora() {
		return tarifaPorHora;
	}

	public void setTarifaPorHora(double tarifaPorHora) {
		this.tarifaPorHora = tarifaPorHora;
	}
	
	// Método para calcular el sueldo bruto
	 public double calcularSueldoBruto() {
	        return horasTrabajadas * tarifaPorHora;
	    }
	
    // Método para calcular el descuento AFP (10%)
    public double calcularDescuentoAFP() {
        return calcularSueldoBruto() * 0.10;
    }

	// Método para calcular descuento EPS (5%) - Aporte a seguro de salud.
    public double calcularDescuentoEPS() {
        return calcularSueldoBruto() * 0.05;
    }

    // Sueldo neto
    public double calcularSueldoNeto() {
        return calcularSueldoBruto() - calcularDescuentoAFP() - calcularDescuentoEPS();
    }
}
