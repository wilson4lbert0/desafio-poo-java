import com.desafio.dominio.Bootcamp;
import com.desafio.dominio.Curso;
import com.desafio.dominio.Dev;
import com.desafio.dominio.Mentoria;

import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {
        Curso curso1 = new Curso();
        curso1.setTitulo("Curso Java");
        curso1.setDescricao("Descriçao do Curso Java");
        curso1.setCargaHoraria(8);

        Curso curso2 = new Curso();
        curso2.setTitulo("Curso JS");
        curso2.setDescricao("Descriçao do Curso JS");
        curso2.setCargaHoraria(4);

        Mentoria mentoria1 = new Mentoria();
        mentoria1.setTitulo("Mentoria Java");
        mentoria1.setDescricao("Descrição da Mentoria Java");
        mentoria1.setData(LocalDate.now());

        /*
        System.out.println(curso1);
        System.out.println(curso2);
        System.out.println(mentoria1);
         */

        Bootcamp bootcamp = new Bootcamp();
        bootcamp.setNome("Bootcamp Java");
        bootcamp.setDescricao("Descriço do Bootcamp Java");
        bootcamp.getConteudos().add(curso1);
        bootcamp.getConteudos().add(curso2);
        bootcamp.getConteudos().add(mentoria1);

        Dev devWilson = new Dev();
        devWilson.setNome("Wilson");
        devWilson.inscreverBootcamp(bootcamp);
        System.out.println("Conteúdos inscritos: " + devWilson.getConteudosInscritos());
        devWilson.progredir();
        devWilson.progredir();
        System.out.println("Conteúdos concluidos: " + devWilson.getConteudosConcluidos());
        System.out.println("Conteúdos inscritos: " + devWilson.getConteudosInscritos());
        System.out.println("XP" + devWilson.calculcarTotalXP());

        System.out.println("-----------------------------------------------------------------");

        Dev devLavinia = new Dev();
        devLavinia.setNome("Lavinia");
        devLavinia.inscreverBootcamp(bootcamp);
        System.out.println("Conteúdos inscritos: " + devLavinia.getConteudosInscritos());
        devLavinia.progredir();
        devLavinia.progredir();
        devLavinia.progredir();
        System.out.println("Conteúdos concluidos: " + devLavinia.getConteudosConcluidos());
        System.out.println("Conteúdos inscritos: " + devLavinia.getConteudosInscritos());
        System.out.println("XP" + devLavinia.calculcarTotalXP());

    }

}
