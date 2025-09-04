package secao11datahora;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;

public class ProgramaDataHora {

    public static void main(String[] args) {

        LocalDate d01 = LocalDate.now();
        LocalDateTime d02 = LocalDateTime.now();
        Instant d03 = Instant.now();

        LocalDate d04 = LocalDate.parse("2023-10-07");
        LocalDateTime d05 = LocalDateTime.parse("2023-10-07T17:01:00");
        Instant d06 = Instant.parse("2023-10-07T17:01:00Z");
        // Instant d07 = Instant.parse("2023-10-07T17:01:00-03:00"); // Esse exemplo funciona no Java 17

        // Forma de fazer para funcionar no Java 11
        String dataHoraString = "2023-10-07T17:01:00-03:00";
        OffsetDateTime offsetDateTime = OffsetDateTime.parse(dataHoraString);
        Instant d07 = offsetDateTime.toInstant();

        DateTimeFormatter fmt1 = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate d08 = LocalDate.parse("07/10/2023", fmt1);

        DateTimeFormatter fmt2 = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        LocalDateTime d09 = LocalDateTime.parse("07/10/2023 01:30", fmt2);

        LocalDate d10 = LocalDate.of(2023, 10, 8);
        LocalDateTime d11 = LocalDateTime.of(2023, 10, 8, 1, 30);

        System.out.println("d01 = " + d01); // 2023-10-07
        System.out.println("d02 = " + d02); // 2023-10-07T16:24:03.395779
        System.out.println("d03 = " + d03); // 2023-10-07T19:42:27.136811Z (o Z reprsenta horario GMT)
        System.out.println("d04 = " + d04); // 2023-10-07
        System.out.println("d05 = " + d05); // 2023-10-07T17:01
        System.out.println("d06 = " + d06); // 2023-10-07T17:01:00Z
        // System.out.println("d07 = " + d07); // 2023-10-07T20:01
        System.out.println("d07 = " + d07); // 2023-10-07T20:01:00Z
        System.out.println("d08 = " + d08); // 2023-10-07
        System.out.println("d09 = " + d09); // 2023-10-07T01:30
        System.out.println("d10 = " + d10); // 2023-10-08
        System.out.println("d11 = " + d11); // 2023-10-08T01:30
    }
}
