package producto;
//fdsfsdfsdfsdffs
// Borrar public
//gfdgfgd
class Producto {
	float precio;// Atributo precio

	float calcularPrecioDescontado(float precio_inic, float porcentaje_descuento) {
		/*
		 * Este método se usa para, a partir del precio inicial del producto y su
		 * porcentaje de descuento, obtener el precio ya descontado
		 */
//jdshfisafibf
		float descuento, precio_final;
		descuento = precio_inic * porcentaje_descuento / 100;
		precio_final = precio_inic - descuento;
		return precio_final;
	}

	public static void main(String args[]) {

		Producto pr;
		float rebajado;

		pr = new Producto();
		pr.precio = 5;
		System.out.println(pr.precio);
		rebajado = pr.calcularPrecioDescontado(5, 10);
		System.out.println(rebajado);
	}
}
