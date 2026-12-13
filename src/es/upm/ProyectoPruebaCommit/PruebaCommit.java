package es.upm.ProyectoPruebaCommit;

public class PruebaCommit {

	public static void main(String[] args) {
		
		System.out.println("Probando segundo commit");
		
		System.out.println("Probando recorrer array");
		int[] numeros = {2, 5, 8, 10};
		for (int n : numeros) {
		    System.out.println(n);
		}
		
		int mayor = numeros[0];
		for (int n : numeros) {
		    if (n > mayor) {
		        mayor = n;
		    }
		}
		System.out.println("El numero mayor es: " + mayor);
		
		System.out.println("Probando recorrer string");
		String p = "prueba";
		for (int i=0; i<p.length(); i++){
			System.out.print(p.charAt(i));
		}
		
		System.out.println(factorial(4));
		System.out.println(sumar(5));
	
		int pos = busquedaBinaria(numeros, 8);
		System.out.println("Posicion del 8: " + pos);
		
		System.out.print("Probando imprimir");
		System.out.print(" sin salto de línea");
		
		System.out.println("Probando ordenacion");

		int[] desordenados = {9, 3, 7, 1, 5, 2};

		ordenarBurbuja(desordenados);

		System.out.print("Array ordenado: ");
		for (int n : desordenados) {
		    System.out.print(n + " ");
		}
		System.out.println();
	}
	
	public static int factorial(int n) {
	    if (n == 0) return 1; // Caso base
	    return n * factorial(n - 1); // Llamada recursiva
	}
	
	public static int sumar(int n) {
	    if (n == 0) {
	        return 0;
	    }
	    return n + sumar(n - 1);
	}
	
	public static int busquedaBinaria(int[] a, int x) {
	    int izq = 0, der = a.length - 1;

	    while (izq <= der) {
	        int medio = (izq + der) / 2;

	        if (a[medio] == x) return medio;
	        if (a[medio] < x) izq = medio + 1;
	        else der = medio - 1;
	    }
	    return -1;
	}
	
	public static void ordenarBurbuja(int[] a) {
	    for (int i = 0; i < a.length - 1; i++) {
	        for (int j = 0; j < a.length - 1 - i; j++) {
	            if (a[j] > a[j + 1]) {
	                int aux = a[j];
	                a[j] = a[j + 1];
	                a[j + 1] = aux;
	            }
	        }
	    }
	}
}
