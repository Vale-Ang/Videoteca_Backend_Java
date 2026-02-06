package com.televideocom.videoteca.errors;

import lombok.Data;

@Data
public class BadRequestException extends Exception{
    private String message = "Accesso negato";

    public BadRequestException() {
        super();
    }

    public BadRequestException(String message) {
        super(message);
        this.message= message;
    }

    public BadRequestException(String message, Throwable innerException){
        super(message, innerException);
        this.message= message;
    }
}
