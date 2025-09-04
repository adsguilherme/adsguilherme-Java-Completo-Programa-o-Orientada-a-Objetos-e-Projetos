package secao13enumeracoesecomposicao;

import secao13enumeracoesecomposicao.entities.composition3.ClientComposition3;
import secao13enumeracoesecomposicao.entities.composition3.OrderComposition3;
import secao13enumeracoesecomposicao.entities.composition3.OrderItemComposition3;
import secao13enumeracoesecomposicao.entities.composition3.ProductComposition3;
import secao13enumeracoesecomposicao.entities.enums.OrderStatusComposition3;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Scanner;

public class ProgramComposition3 {

    public static void main(String[] args) throws ParseException {

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        Locale.setDefault(Locale.US);

        Scanner sc = new Scanner(System.in);

        System.out.println("# Enter client data #");
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Email: ");
        String email = sc.next();
        System.out.print("Birth date (DD/MM/YYYY): ");
        Date birthDate = sdf.parse(sc.next());

        ClientComposition3 client = new ClientComposition3(name, email, birthDate);

        System.out.println("# Enter order data #");
        System.out.print("Status: ");
        OrderStatusComposition3 status = OrderStatusComposition3.valueOf(sc.next());

        OrderComposition3 order = new OrderComposition3(new Date(), status, client);

        System.out.print("How many items to this order? ");
        int n = sc.nextInt();
        for (int i=1; i<=n; i++) {
            System.out.println("Enter #" + i + " item data:");
            System.out.print("Product name: ");
            sc.nextLine();
            String productName = sc.nextLine();
            System.out.print("Product price: ");
            double productPrice = sc.nextDouble();

            ProductComposition3 product = new ProductComposition3(productName, productPrice);

            System.out.print("Quantity: ");
            int quantity = sc.nextInt();

            OrderItemComposition3 it = new OrderItemComposition3(quantity, productPrice, product);

            OrderComposition3.addItem(it);
        }

        System.out.println();
        System.out.println("# ORDER SUMMARY #");
        System.out.println(order);

        sc.close();
    }
}
