package com.example.testtaskitk.exceptions;

import com.example.testtaskitk.dto.ErrorResponseDto;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.io.PrintWriter;
import java.io.StringWriter;

@RestControllerAdvice
public class RestControllerAdvisor {

    @ExceptionHandler(InsufficientFundsException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponseDto handleInsufficientFundsException(InsufficientFundsException e) {
        return buildErrorResponseDto(e, HttpStatus.BAD_REQUEST);
    }


    @ExceptionHandler(NegativeAmountException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponseDto handleNegativeAmountException(NegativeAmountException e) {
        return buildErrorResponseDto(e, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(NullAmountException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponseDto handleNullAmountException(NullAmountException e) {
        return buildErrorResponseDto(e, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(NullOperationType.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponseDto handleNullOperationType(NullOperationType e) {
        return buildErrorResponseDto(e, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(UnknownTypeOfOperation.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponseDto handleUnknownTypeOfOperation(UnknownTypeOfOperation e) {
        return buildErrorResponseDto(e, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(WalletNotFoundException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponseDto handleWalletNotFoundException(WalletNotFoundException e) {
        return buildErrorResponseDto(e, HttpStatus.BAD_REQUEST);
    }


    private ErrorResponseDto buildErrorResponseDto(Exception e, HttpStatus status) {

        ErrorResponseDto errorResponseDto = new ErrorResponseDto();

        errorResponseDto.setError(status.getReasonPhrase());
        errorResponseDto.setMessage(e.getMessage());
        errorResponseDto.setStatus(HttpStatus.BAD_REQUEST.value());
        errorResponseDto.setStacktrace(getStackTrace(e));

        return errorResponseDto;
    }

    String getStackTrace(Throwable throwable) {
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter, true);
        throwable.printStackTrace(printWriter);
        return stringWriter.getBuffer().toString();
    }




}
