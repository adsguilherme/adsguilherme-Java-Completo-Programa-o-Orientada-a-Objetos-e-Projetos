package secao11datahora;

import java.text.SimpleDateFormat;
import java.time.Instant;
import java.util.Calendar;
import java.util.Date;

public class ProgramManipulandoDateComCalender {

    public static void main(String[] args) {

        // Declaracao
        SimpleDateFormat sdf1 = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        Date d1 = Date.from(Instant.parse("2018-06-25T15:42:07Z"));
        System.out.println(sdf1.format(d1)); // 25/06/2018 12:42:07

        // Somando uma unidade de tempo
        Calendar cal1 = Calendar.getInstance();
        cal1.setTime(d1);
        cal1.add(Calendar.HOUR_OF_DAY, 4);
        d1 = cal1.getTime();

        System.out.println(sdf1.format(d1)); // 25/06/2018 16:42:07

        // Declaracao
        SimpleDateFormat sdf2 = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        Date d2 = Date.from(Instant.parse("2018-06-25T15:42:07Z"));
        System.out.println(sdf2.format(d2));

        // Obtendo uma unidade de tempo
        Calendar cal2 = Calendar.getInstance();
        cal2.setTime(d2);
        int minutes = cal2.get(Calendar.MINUTE);
        int month = 1 + cal2.get(Calendar.MONTH); // Como inicia em ZERO sem o 1 + ir retornar month 5

        System.out.println("Minutes: " + minutes); // Minutes: 42
        System.out.println("Month: " + month); // Month: 6
    }
}
