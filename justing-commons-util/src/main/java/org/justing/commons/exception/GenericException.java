package org.justing.commons.exception;

/**
 * 通用的exception
 **/
public class GenericException extends RuntimeException {

    private String code;
    private String message;

    public GenericException(){
        super();
    }

    public GenericException(String code, String message) {
        super(message);
        this.code = code;
        this.message = message;
    }

    public GenericException(String code, String message, Throwable cause){
        super(message, cause);
        this.code = code;
        this.message = message;
    }

    public GenericException(Throwable cause) {
        super(cause);
    }

}
