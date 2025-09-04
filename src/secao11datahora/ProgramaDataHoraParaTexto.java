package secao11datahora;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

public class ProgramaDataHoraParaTexto {

    public static void main(String[] args) {

        LocalDate d04 = LocalDate.parse("2023-10-07");
        LocalDateTime d05 = LocalDateTime.parse("2023-10-07T17:01:00");
        Instant d06 = Instant.parse("2023-10-07T02:01:00Z");

        DateTimeFormatter fmt1 = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        System.out.println("d04 = " + d04); // d04 = 07/10/2023
        System.out.println("d04 = " + d04.format(fmt1)); // d04 = 07/10/2023
        System.out.println("d04 = " + fmt1.format(d04)); // d04 = 07/10/2023
        System.out.println("d04 = " + d04.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))); // d04 = 07/10/2023

        DateTimeFormatter fmt2 = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        System.out.println("d05 = " + d05); // d05 = 2023-10-07T17:01
        System.out.println("d05 = " + d05.format(fmt1)); // d05 = 07/10/2023
        System.out.println("d05 = " + d05.format(fmt2)); // d05 = 07/10/2023 17:01

        DateTimeFormatter fmt3 = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm").withZone(ZoneId.systemDefault());

        System.out.println("d06 = " + d06); // d06 = 2023-10-07T02:01:00Z
        System.out.println("d06 = " + fmt3.format(d06)); // d06 = 06/10/2023 23:01

        DateTimeFormatter fmt4 = DateTimeFormatter.ISO_DATE_TIME; // Formatos existentes na documentacao do java
        DateTimeFormatter fmt5 = DateTimeFormatter.ISO_INSTANT; // Formatos existentes na documentacao do java

        System.out.println("d06 = " + fmt5.format(d06)); // d06 = 2023-10-07T02:01:00Z
    }
}
