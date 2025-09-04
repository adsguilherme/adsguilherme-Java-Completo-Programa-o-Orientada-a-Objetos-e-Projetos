package secao11datahora;

import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public class ProgramCalculosComDataHora {

    public static void main(String[] args) {

        LocalDate d04 = LocalDate.parse("2023-10-14");
        LocalDateTime d05 = LocalDateTime.parse("2023-10-14T17:01:30");
        Instant d06 = Instant.parse("2023-10-14T02:01:26Z");

        LocalDate pastWeekLocalDate = d04.minusDays(7);
        LocalDate nextWeekLocalDate = d04.plusDays(10);

        System.out.println("pastWeekLocalDate = " + pastWeekLocalDate); // pastWeekLocalDate = 2023-10-07
        System.out.println("nextWeekLocalDate = " + nextWeekLocalDate); // nextWeekLocalDate = 2023-10-24

        LocalDateTime pastWeekLocalDateTime = d05.minusDays(7); // pastWeekLocalDateTime = 2023-10-07T17:01:30
        LocalDateTime nextWeekLocalDateTime = d05.plusDays(10).plusHours(1).plusMinutes(10); // nextWeekLocalDateTime = 2023-10-24T18:11:30

        System.out.println("pastWeekLocalDateTime = " + pastWeekLocalDateTime);
        System.out.println("nextWeekLocalDateTime = " + nextWeekLocalDateTime);

        Instant pastWeekInstant = d06.minus(7, ChronoUnit.DAYS);
        Instant nextWeekInstant = d06.plus(10, ChronoUnit.DAYS);

        System.out.println("pastWeekInstant = " + pastWeekInstant); // pastWeekInstant = 2023-10-07T02:01:26Z
        System.out.println("nextWeekInstant = " + nextWeekInstant); // nextWeekInstant = 2023-10-24T02:01:26Z

        // Duracao

        // Duration t1 = Duration.between(pastWeekLocalDate.atTime(0,0), d04.atTime(0,0));
        // O atTimeatTime(0,0) nao seria adequado, entao podemos usar o atStartOfDay()
        Duration t1 = Duration.between(pastWeekLocalDate.atStartOfDay(), d04.atStartOfDay());
        Duration t2 = Duration.between(pastWeekLocalDateTime, d05);
        Duration t3 = Duration.between(pastWeekInstant, d06);

        System.out.println("t1 dias = " + t1.toDays()); // t1 dias = 7
        System.out.println("t2 dias = " + t2.toDays()); // t2 dias = 7
        System.out.println("t3 dias = " + t3.toDays()); // t3 dias = 7

        // Aqui o calculo ira retornar negativo, devido a ordem do calculo das datas
        Duration t4 = Duration.between(d06, pastWeekInstant);
        System.out.println("t4 dias = " + t4.toDays()); // t4 dias = -7

    }
}
