package obrero;

public class usoSueldoObrero {
	public static void main(String[] args) {
        // Crear objeto Obrero con datos iniciales
        SueldoObrero obrero = new SueldoObrero(101, "Carlos Pérez", 40, 25.0);

        // Mostrar datos iniciales
        listado(obrero);

        // Modificar atributos: +8 horas, -1.5% tarifa
        obrero.setHorasTrabajadas(obrero.getHorasTrabajadas() + 8);
        obrero.setTarifaPorHora(obrero.getTarifaPorHora() * 0.985); // 1.5% menos

        // Mostrar datos actualizados
        System.out.println("\n-- Después de la modificación --");
        listado(obrero);
    }

    // Método listado
    public static void listado(SueldoObrero o) {
        System.out.println("----- DATOS DEL OBRERO -----");
        System.out.println("Código: " + o.getCodigo());
        System.out.println("Nombre: " + o.getNombre());
        System.out.println("Horas trabajadas: " + o.getHorasTrabajadas());
        System.out.println("Tarifa por hora: S/ " + o.getTarifaPorHora());
        System.out.println("Sueldo bruto: S/ " + o.calcularSueldoBruto());
        System.out.println("Descuento AFP: S/ " + o.calcularDescuentoAFP());
        System.out.println("Descuento EPS: S/ " + o.calcularDescuentoEPS());
        System.out.println("Sueldo neto: S/ " + o.calcularSueldoNeto());
        System.out.println("-----------------------------\n");
    }
}
