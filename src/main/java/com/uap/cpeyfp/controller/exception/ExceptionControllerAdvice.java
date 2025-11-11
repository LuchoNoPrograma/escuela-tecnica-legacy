package com.uap.cpeyfp.controller.exception;

import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.time.LocalDateTime;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;

import com.uap.cpeyfp.controller.api.ErrorApiDto;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.log4j.Log4j2;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
@Log4j2
public class ExceptionControllerAdvice {

    public static ResponseEntity<ErrorApiDto> handleException(HttpServletRequest request, int status, Exception ex) {
        log.error("Mensaje: ".concat(ex.getMessage()));
        log.error("Causa: ".concat(ex.getCause() != null ? ex.getCause().toString() : ""));
        StringWriter sw = new StringWriter();
        PrintWriter pw = new PrintWriter(sw);
        ex.printStackTrace(pw);
        String stackTrace = sw.toString();

        ErrorApiDto errorApiDto = new ErrorApiDto(LocalDateTime.now().toString(), status, ex.getMessage(), stackTrace, ex.getLocalizedMessage() != null ? ex.getLocalizedMessage() : "", request.getRequestURI());
        return ResponseEntity.status(status).body(errorApiDto);
    }

    @ExceptionHandler(FileNotFoundException.class)
    public ResponseEntity<ErrorApiDto> archivoNoEncontrado(HttpServletRequest request,FileNotFoundException ex){
        log.error("-- ARCHIVO NO ENCONTRADO --");
        return handleException(request, 204, ex);
    }

    /*@ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorApiDto> handleAllExceptions(HttpServletRequest request, Exception ex) {
        log.error("-- EXCEPCION NO ESPECIFICADA --");

        return handleException(request, 500, ex);
    }

    @ExceptionHandler(MalformedJwtException.class)
    public ResponseEntity<ErrorApiDto> handleMalformedJwtException(HttpServletRequest request, MalformedJwtException ex) {
        log.error("-- EXCEPCION DE TOKEN MAL FORMADO --");
        return handleException(request, 401, ex);
    }

    @ExceptionHandler(ExpiredJwtException.class)
    public ResponseEntity<ErrorApiDto> handleExpiredJwtException(HttpServletRequest request, ExpiredJwtException ex) {
        log.error("-- EXCEPCION DE TOKEN EXPIRADO --");
        return handleException(request, 401, ex);
    }

    @ExceptionHandler(SignatureException.class)
    public ResponseEntity<ErrorApiDto> handleSignatureException(HttpServletRequest request, SignatureException ex) {
        log.error("-- EXCEPCION DE FIRMA DEL TOKEN --");
        return handleException(request, 401, ex);
    }

    @ExceptionHandler(UnsupportedJwtException.class)
    public ResponseEntity<ErrorApiDto> handleUnsupportedJwtException(HttpServletRequest request, UnsupportedJwtException ex) {
        log.error("-- EXCEPCION DE TOKEN NO SOPORTADO --");
        return handleException(request, 401, ex);
    }
*/   /* @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<String> handleHttpRequestMethodNotSupportedException(Exception ex){
        log.error("-- METODO NO SOPORTADO --");
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.METHOD_NOT_ALLOWED);
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<String> handleMethodArgumentTypeMismatchException(Exception ex){
        ErrorResponse
        log.error("-- ERROR EN ARGUMENTOS DE METODOS --");
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<String> handleEntityNotFoundException(Exception ex){
        log.error("-- EXCEPCION DE ENTIDAD NO ENCONTRADA--");
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> handleIllegalArgumentException(Exception ex){
        log.error("-- EXCEPCION DE ARGUMENTOS INVALIDOS --");
        log.error(ex.getCause());
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(NumberFormatException.class)
    public ResponseEntity<ErrorDto> handleNumberFormatException(NumberFormatException ex) {
        ErrorDto error = new ErrorDto(400, "El valor proporcionado no es válido.");
        return ResponseEntity.badRequest().body(error);
    }

    @ExceptionHandler(MissingServletRequestParameterException.class)
    public ResponseEntity<?> handleMissingParams(MissingServletRequestParameterException ex) {
        String paramName = ex.getParameterName();
        String errorMsg = "El parámetro requerido '" + paramName + "' no está presente";
        ErrorDto error = new ErrorDto(400, errorMsg);
        return ResponseEntity.badRequest().body(error);
    }*/
}
