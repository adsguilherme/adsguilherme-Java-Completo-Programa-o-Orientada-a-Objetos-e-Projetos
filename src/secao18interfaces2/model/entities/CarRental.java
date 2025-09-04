package secao18interfaces2.model.entities;

import java.time.LocalDateTime;

public class CarRental {

    private LocalDateTime start;
    private LocalDateTime finish;
    private Vehicule veihcule;
    private Invoice invoice;
    public CarRental() {
    }

    public CarRental(LocalDateTime start, LocalDateTime finish, Vehicule veihcule) {
        this.start = start;
        this.finish = finish;
        this.veihcule = veihcule;
    }

    public LocalDateTime getStart() {
        return start;
    }

    public void setStart(LocalDateTime start) {
        this.start = start;
    }

    public LocalDateTime getFinish() {
        return finish;
    }

    public void setFinish(LocalDateTime finish) {
        this.finish = finish;
    }

    public Vehicule getVeihcule() {
        return veihcule;
    }

    public void setVeihcule(Vehicule veihcule) {
        this.veihcule = veihcule;
    }

    public Invoice getInvoice() {
        return invoice;
    }

    public void setInvoice(Invoice invoice) {
        this.invoice = invoice;
    }
}
