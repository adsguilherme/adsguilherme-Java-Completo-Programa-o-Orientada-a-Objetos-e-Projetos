package secao15estruturatrycatch.model.exceptions;

public class BusinessException extends RuntimeException{

    public BusinessException(String msg) {
        super(msg);
    }
}
