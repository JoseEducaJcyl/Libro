//Clase Main con el metodo main para ejecutar el codigo
public class Main {
    public static void main(String[] args) {
        //Declaramos un nuevo objeto de la clase Libro
        Libro l1 = new Libro();
        //A traves del setter, le asignamos los valores
        l1.setTitulo("Titulo 1");
        l1.setAutor("Autor 1");
        l1.setAnio(2000);
        //Mostramos los valores del objeto a traves del println y el metodo toString
        System.out.println(l1.toString());
    }
}
