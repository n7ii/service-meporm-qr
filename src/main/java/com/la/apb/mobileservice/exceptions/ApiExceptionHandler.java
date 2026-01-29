
package com.la.apb.mobileservice.exceptions;

import brave.Tracer;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.la.apb.mobileservice.model.default_res.HeaderRes;
import com.la.apb.mobileservice.model.default_res.ResultRes;
import com.la.apb.mobileservice.model.default_res.StatusTrans;

import io.micrometer.core.lang.NonNullApi;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.web.servlet.error.ErrorController;
import org.springframework.core.MethodParameter;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.HttpMediaTypeNotSupportedException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.ServletRequestBindingException;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.NoHandlerFoundException;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import javax.naming.ServiceUnavailableException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.validation.ConstraintViolationException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


@Slf4j
@ControllerAdvice
@NonNullApi
public class ApiExceptionHandler extends ResponseEntityExceptionHandler implements ErrorController, ResponseBodyAdvice<Object> {
    private final Tracer tracer;
    public static final String ERROR_PATH = "/error-path";
    private final InitializeResponseEx initializeResponseEx;

    @Autowired
    public ApiExceptionHandler(Tracer tracer, InitializeResponseEx initializeResponseEx) {
        this.tracer = tracer;
        this.initializeResponseEx = initializeResponseEx;
    }

    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(
            MethodArgumentNotValidException exception,
            HttpHeaders headers, HttpStatus status, WebRequest request) {

        Map<String, Object> errors = new HashMap<>();
        List<String> errorMessages = exception.getBindingResult().getFieldErrors().stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .collect(Collectors.toList());
        errors.put("errors", errorMessages);

        log.error("Method Argument Exception : " + exception.getBindingResult());
//        String message = "Exception Method Argument Handling => " + exception.getErrorCount();
        return new ResponseEntity<>(initializeResponseEx.errorMessageCustom("V" + status.value(), errors.toString()), HttpStatus.OK);
    }

    @Override
    protected ResponseEntity<Object> handleMissingServletRequestParameter(
            MissingServletRequestParameterException exception, HttpHeaders headers,
            HttpStatus status, WebRequest request) {

        log.error("Method Argument Exception : " + exception.getMessage());
        String errorMsg = exception.getParameterName() + " parameter is missing";
        return new ResponseEntity<>(initializeResponseEx.errorMessageCustom("E" + HttpStatus.BAD_REQUEST.value(), errorMsg), HttpStatus.OK);
    }

    @Override
    protected ResponseEntity<Object> handleHttpRequestMethodNotSupported(
            HttpRequestMethodNotSupportedException exception, HttpHeaders headers, HttpStatus status, WebRequest request) {
        String message = "Method Not Allowed";
        log.error(message + " :" + exception.getMessage());
        return new ResponseEntity<>(initializeResponseEx.errorMessageCustom("E" + HttpStatus.METHOD_NOT_ALLOWED.value(), message), HttpStatus.OK);
    }

    @Override
    protected ResponseEntity<Object> handleHttpMediaTypeNotSupported(
            HttpMediaTypeNotSupportedException exception, HttpHeaders headers,
            HttpStatus status, WebRequest request) {
        String errorMsg = "Unsupported Media Type";
        log.error("Unsupported Media Type: " + exception.getMessage());
        return new ResponseEntity<>(initializeResponseEx.errorMessageCustom("E" + HttpStatus.UNSUPPORTED_MEDIA_TYPE.value(), errorMsg), HttpStatus.OK);
    }

    @Override
    protected ResponseEntity<Object> handleNoHandlerFoundException(
            NoHandlerFoundException exception, HttpHeaders headers,
            HttpStatus status, WebRequest request) {
        String message = "Please check your path request";
        log.error("Message Ex Path Request : " + exception.getMessage());
        return new ResponseEntity<>(initializeResponseEx.errorMessageCustom("E" + status.value(), message), HttpStatus.OK);
    }

    @Override
    protected ResponseEntity<Object> handleServletRequestBindingException(
            ServletRequestBindingException exception,
            HttpHeaders headers, HttpStatus status, WebRequest request) {
        String message = "Request body is invalid";
        log.error("Message Ex body Request : " + exception.getMessage());
        return new ResponseEntity<>(initializeResponseEx.errorMessageCustom("E" + status.value(), message), HttpStatus.OK);
    }

    @Override
    public boolean supports(final MethodParameter returnType, final Class<? extends HttpMessageConverter<?>> converterType) {
        return true;
    }

    @Override
    public Object beforeBodyWrite(final Object body,
                                  final MethodParameter returnType,
                                  final MediaType selectedContentType,
                                  final Class<? extends HttpMessageConverter<?>> selectedConverterType,
                                  final ServerHttpRequest request,
                                  final ServerHttpResponse response) {
        response.getHeaders().add("Cache-Control", "no-cache, no-store, must-revalidate");
        response.getHeaders().add("Pragma", "no-cache");
        response.getHeaders().add("Expires", "0");
        response.getHeaders().add("X-Client-TraceId", tracer.currentSpan().context().traceIdString());
        response.getHeaders().add("X-Client-SpanId", tracer.currentSpan().context().spanIdString());
        log.info("Response body = {}", body);
        return body;
    }

    @ExceptionHandler(ConstraintViolationException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ResponseBody
    protected ResponseEntity<Object> onConstraintValidationException(ConstraintViolationException e) {
        log.error("Method Argument Exception Handling : " + e.getMessage());
        String message = "Request body is invalid";
        return buildResponseEntity("E400", message);
    }

    @ExceptionHandler(NullPointerException.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    @ResponseBody
    public final ResponseEntity<Object> handleNullPointerException(NullPointerException exception, WebRequest request) {
        log.error("Null Pointer {}", exception.getMessage());
        String message = "Internal Server Error";
        return buildResponseEntity("I500", message);
    }

    @ExceptionHandler(NotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ResponseBody
    protected ResponseEntity<Object> handleEntityNotFound(NotFoundException ex) {
        log.error("Custom Not Found Ex: " + ex.getMessage());
        return buildResponseEntity("E404", ex.getMessage());
    }

    @ExceptionHandler(OverLimitException.class)
    @ResponseStatus(HttpStatus.NOT_MODIFIED)
    @ResponseBody
    protected ResponseEntity<Object> handleOverLimitException(OverLimitException ex) {
        log.error("Custom Over Limit Ex: " + ex.getMessage());
        return buildResponseEntity("EO01", ex.getMessage());
    }

    @ExceptionHandler(NotSupportException.class)
    @ResponseStatus(HttpStatus.NOT_ACCEPTABLE)
    @ResponseBody
    protected ResponseEntity<Object> notSupportException(NotSupportException e) {
        log.error("Not Support: " + e.getMessage());
        return buildResponseEntity("E406", e.getMessage());
    }

    @ExceptionHandler(JsonProcessingException.class)
    @ResponseStatus(HttpStatus.NOT_ACCEPTABLE)
    @ResponseBody
    protected ResponseEntity<Object> handleJsonProcessing(JsonProcessingException ex) {
        log.error("Json Process Ex: " + ex.getMessage());
        return buildResponseEntity("E002", ex.getMessage());
    }

    @ExceptionHandler(AlreadyExistsException.class)
    @ResponseStatus(HttpStatus.BAD_GATEWAY)
    @ResponseBody
    protected ResponseEntity<Object> handleAlreadyExists(AlreadyExistsException ex) {
        log.error("Already exists Ex: " + ex.getMessage());
        return buildResponseEntity("E003", ex.getMessage());
    }

    @ExceptionHandler(AccessDeniedException.class)
    @ResponseStatus(HttpStatus.NOT_ACCEPTABLE)
    @ResponseBody
    protected ResponseEntity<Object> handleAccessDeniedRequest(AccessDeniedException ex) {
        log.info("Access denied: " + ex.getMessage());
        return buildResponseEntity("E401", ex.getMessage());
    }

    @ExceptionHandler(TimeOutException.class)
    @ResponseStatus(HttpStatus.REQUEST_TIMEOUT)
    @ResponseBody
    protected ResponseEntity<Object> timeOutException(TimeOutException e) {
        log.error("Timeout Exp Handling: " + e.getMessage());
        return buildResponseEntity("E408", e.getMessage());
    }

    @ExceptionHandler(ValidationException.class)
    @ResponseStatus(HttpStatus.REQUEST_TIMEOUT)
    @ResponseBody
    protected ResponseEntity<Object> validationException(ValidationException e) {
        log.error("Validation Exp Handling: " + e.getMessage());
        return buildResponseEntity("VE99", e.getMessage());
    }

    @ExceptionHandler(ServiceUnavailableException.class)
    @ResponseStatus(HttpStatus.SERVICE_UNAVAILABLE)
    @ResponseBody
    protected ResponseEntity<Object> handleEntityServiceUnavailable(ServiceUnavailableException ex) {
        log.error("Service Unavailable Ex: " + ex.getMessage());
        return buildResponseEntity("E503", ex.getMessage());
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Object> handle(Exception exception, HttpServletRequest request, HttpServletResponse response) {
        log.error("Exception ST " + exception.getMessage());
        String message = "Internal Server Error";
        return buildResponseEntity("E500", message);
    }

    @RequestMapping(ERROR_PATH)
    public ResponseEntity<Object> notFound404() {
        return buildResponseEntity("E999", "No mapping");
    }

    private ResponseEntity<Object> buildResponseEntity(String code, String message) {
        ResultRes<?> res = new ResultRes<>();
        res.setBody(null);
        res.setHeader(new HeaderRes(code, message, StatusTrans.ERROR.getValue(), tracer.currentSpan().context().traceIdString()));
        return new ResponseEntity<>(res, HttpStatus.OK);
    }
}

