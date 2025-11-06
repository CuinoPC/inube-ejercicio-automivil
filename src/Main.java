import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        List<Automoviles> automoviles = new ArrayList<>();
        automoviles.add(new Automoviles("Nissan", "March", 2024));
        automoviles.add(new Automoviles("Nissan", "Versa", 2025));
        automoviles.add(new Automoviles("Nissan", "Sentra", 2020));
        automoviles.add(new Automoviles("Nissan", "Sentra", 2018));
        automoviles.add(new Automoviles("Nissan", "Versa", 2015));
        automoviles.add(new Automoviles("Nissan", "Versa", 2016));

        System.out.println("Lista de automoviles: ");
        automoviles.forEach(System.out::println);

        System.out.println("\nEstos son los modelos versa que tenemos: ");
        automoviles.stream()
                .filter(a -> a.getModelo().equals("Versa"))
                .forEach(System.out::println);

        Automoviles a1 = new Sentra("Nissan", "Sentra", 2025);
        System.out.println("\nSENTRA");
        System.out.println(a1);
        a1.tipoCombustible();

        Automoviles a2 = new Volkswagen("Virtus", "volkswagen", 2025);
        System.out.println("\nVolkswagen");
        System.out.println(a2);
        a2.tipoCombustible();





    }
}