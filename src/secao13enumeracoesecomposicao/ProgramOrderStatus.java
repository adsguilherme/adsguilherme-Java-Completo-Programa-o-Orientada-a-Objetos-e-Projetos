package secao13enumeracoesecomposicao;

import secao13enumeracoesecomposicao.entities.enums.OrderStatus;

import java.util.Date;

public class ProgramOrderStatus {

    public static void main(String[] args) {

        Order order = new Order(1080, new Date(), OrderStatus.PENDING_PAYMENT);

        System.out.println(order); // Order{id=1080, moment=Sat Oct 28 12:44:33 BRT 2023, status=PENDING_PAYMENT}

        // Conversao de String para enum
        OrderStatus os1 = OrderStatus.DELIVERED;
        OrderStatus os2 = OrderStatus.valueOf("DELIVERED");

        System.out.println(os1); // DELIVERED
        System.out.println(os2); // DELIVERED
    }
}
