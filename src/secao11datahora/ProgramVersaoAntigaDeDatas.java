package secao11datahora;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.util.Date;
import java.util.TimeZone;

public class ProgramVersaoAntigaDeDatas {

    public static void main(String[] args) throws ParseException {

        SimpleDateFormat sdf1 = new SimpleDateFormat("dd/MM/yyyy");
        SimpleDateFormat sdf2 = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        SimpleDateFormat sdf3 = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        sdf3.setTimeZone(TimeZone.getTimeZone("GMT"));

        Date y1 = sdf1.parse("13/10/2023");
        Date y2 = sdf2.parse("13/10/2023 15:42:07");

        System.out.println("y1 = " + y1); // y1 = Fri Oct 13 00:00:00 BRT 2023
        System.out.println("y2 = " + y2); // y2 = Fri Oct 13 15:42:07 BRT 2023

        System.out.println("y1 = " + sdf1.format(y1)); // y1 = 13/10/2023
        System.out.println("y2 = " + sdf2.format(y2)); // y2 = 13/10/2023 15:42:07

        // Data e Hora atual - Forma 1
        Date x1 = new Date();
        System.out.println("x1 = " + sdf2.format(x1)); // x1 = 13/10/2023 17:49:11

        // Data e Hora atual - Forma 2
        Date x2 = new Date(System.currentTimeMillis());
        System.out.println("x2 = " + sdf2.format(x2)); // x1 = 13/10/2023 17:49:11

        // Um objeto Date internamente armazena o numero de milissegundos desde a meia noite do dia Il de janeiro de 1970 GMT (UTC)
        Date x3 = new Date(0);
        System.out.println("x3 = " + sdf2.format(x3)); // x3 = 31/12/1969 21:00:00 (Aqui imprimiu  assim, pois estamos com horario -3 GMT

        // Data no formato ISO 8601 no padrao UTC
        Date y3 = Date.from(Instant.parse("2018-06-25T15:42:07Z"));
        System.out.println("y3 = " + sdf2.format(y3)); // y3 = 25/06/2018 12:42:07 (horario local -3 GMT)
        System.out.println("y3 = " + sdf3.format(y3)); // y3 = 25/06/2018 15:42:07 (horario GMT)
    }
}
