package secao11datahora;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;

public class ProgramDataHoraLocalParaGlobal {

    public static void main(String[] args) {

        LocalDate d04 = LocalDate.parse("2023-10-07");
        LocalDateTime d05 = LocalDateTime.parse("2023-10-07T17:01:00");
        Instant d06 = Instant.parse("2023-10-07T02:01:26Z");

//        Esse for aqui retorna uma lista de Zone ids disponveis

//        for (String s : ZoneId.getAvailableZoneIds()) {
//            System.out.println(s);
//        }

        // Converter data-hora global para local

        LocalDate res1 = LocalDate.ofInstant(d06, ZoneId.systemDefault());
        System.out.println("res1 = " + res1); // res1 = 2023-10-06

        LocalDate res2 = LocalDate.ofInstant(d06, ZoneId.of("Portugal"));
        System.out.println("res2 = " + res2); // res2 = 2023-10-07

        LocalDateTime res3 = LocalDateTime.ofInstant(d06, ZoneId.systemDefault());
        System.out.println("res3 = " + res3); // res3 = 2023-10-06T23:01:26

        LocalDateTime res4 = LocalDateTime.ofInstant(d06, ZoneId.of("Portugal"));
        System.out.println("res4 = " + res4); // res4 = 2023-10-07T03:01:26

        // Obter dados de uma data-hora local

        System.out.println("d04 dia = " + d04.getDayOfMonth()); // d04 dia = 7
        System.out.println("d04 mes = " + d04.getMonthValue()); // d04 mes = 10
        System.out.println("d04 ano = " + d04.getYear());// d04 ano = 2023

        System.out.println("d05 hora = " + d05.getHour()); // d05 hora = 17
        System.out.println("d05 minuto = " + d05.getMinute()); // d05 minuto = 1
        System.out.println("d05 segundo = " + d05.getSecond()); // d05 segundo = 0
    }
}
