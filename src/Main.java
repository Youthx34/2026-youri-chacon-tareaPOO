void main() {
    int[] notas = {90, 75, 88, 60};
    double[] precios= {10.5, 11.3, 10.6};

    double suma = 0;
    for (int i = 0; i < notas.length; i++) {
        suma += notas[i];
    }
    double promedio = suma / notas.length;
    System.out.println("Promedio: " + promedio);

    Estudiante alumno1 = new Estudiante("JP", "0909-07-9358");
    Estudiante alumno2 = new Estudiante("Zamboni", "0909-25-920");
    Estudiante alumno3 = new Estudiante("Bryan");
    Estudiante alumno4 = new Estudiante();

    alumno4.setNombre("Julio");
    alumno4.setCarne("0909-25-8984");

    alumno1.saludar();
    alumno2.saludar();
    alumno3.saludar();
    alumno4.saludar();
}


