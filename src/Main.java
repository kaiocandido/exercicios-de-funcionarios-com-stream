import entities.Funcionarios;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("Qual a pasta: ");
        String path = sc.next();

        try (BufferedReader br = new BufferedReader(new FileReader(path))){
            List<Funcionarios> list = new ArrayList<>();
            String line = br.readLine();

            while (line != null) {
                String[] fileds = line.split(",");
                list.add(new Funcionarios(fileds[0], fileds[1], Double.parseDouble(fileds[2])));
                line = br.readLine();
            }

                System.out.println("Enter salary:");
                double salary = sc.nextDouble();

                System.out.println("Email of people whose salary is more than " + salary + ":" );
                Comparator<String> compMail = (s1, s2 ) -> s1.toUpperCase().compareTo(s2.toUpperCase());
                List<String> emails = list.stream().filter(p -> p.getSalario() > salary).map(Funcionarios::getEmail).sorted(compMail).toList();
                emails.forEach(System.out::println);


                System.out.println("Sum of salary of people whose name starts with 'M': ");
                Comparator<String> comp = (s1, s2 ) -> s1.toUpperCase().compareTo(s2.toUpperCase());
                //List<String> namesNew = list.stream().filter(p -> p.getName().startsWith("M")).map(Funcionarios::getName).sorted(comp.reversed()).toList();
                List<String> namesNew = list.stream().filter(p -> p.getName().charAt(0) == 'M').map(Funcionarios::getName).sorted(comp).toList();

                namesNew.forEach(System.out::println);


        }catch (IOException e){
            System.out.println(e.getMessage());
        }
    }
}