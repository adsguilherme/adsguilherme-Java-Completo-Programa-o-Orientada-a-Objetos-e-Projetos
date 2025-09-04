// Criando exceções personalizadas

package secao15estruturatrycatch.model.exceptions;

public class DomainException extends Exception {

    public DomainException(String msg) {
        super(msg);
    }
}
