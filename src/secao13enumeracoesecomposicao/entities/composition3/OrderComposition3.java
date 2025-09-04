package secao13enumeracoesecomposicao.entities.composition3;

import secao13enumeracoesecomposicao.entities.enums.OrderStatusComposition3;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
public class OrderComposition3 {

    private static SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
    private Date moment;
    private OrderStatusComposition3 status;

    private ClientComposition3 client;

    private static final List<OrderItemComposition3> items = new ArrayList<OrderItemComposition3>();

    public OrderComposition3() {

    }

    public OrderComposition3(Date moment, OrderStatusComposition3 status, ClientComposition3 client) {
        this.moment = moment;
        this.status = status;
        this.client = client;
    }

    public Date getMoment() {
        return moment;
    }

    public void setMoment(Date moment) {
        this.moment = moment;
    }

    public OrderStatusComposition3 getStatus() {
        return status;
    }

    public void setStatus(OrderStatusComposition3 status) {
        this.status = status;
    }

    public ClientComposition3 getClient() {
        return client;
    }

    public void setClient(ClientComposition3 client) {
        this.client = client;
    }

//    public List<OrderItemComposition3> getItems() {
//        return items;
//    }

    public static void addItem(OrderItemComposition3 item) {
        items.add(item);
    }

    public void removeItem(OrderItemComposition3 item) {
        items.remove(item);
    }

//    public void setItems(List<OrderItemComposition3> items) {
//        this.items = items;
//    }

    public double total() {
        double sum = 0.0;

        for (OrderItemComposition3 it : items) {
            sum += it.subTotal();
        }
        return sum;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Order moment: ");
        sb.append(sdf.format(moment) + "\n");
        sb.append("Order status: ");
        sb.append(status + "\n");
        sb.append("Client: ");
        sb.append(client + "\n");
        sb.append("Order items:\n");
        for (OrderItemComposition3 item : items) {
            sb.append(item + "\n");
        }
        sb.append("Total price: $");
        sb.append(String.format("%.2f", total()));
        return sb.toString();
    }
}
