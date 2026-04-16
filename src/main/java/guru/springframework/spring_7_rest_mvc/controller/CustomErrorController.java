package guru.springframework.spring_7_rest_mvc.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.transaction.TransactionSystemException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@ControllerAdvice
public class CustomErrorController {

    @ExceptionHandler(TransactionSystemException.class)
    public ResponseEntity handleJPAExceptions(TransactionSystemException exception) {

//        List errorList = exception.getFieldErrors().stream()
//                .map(fieldError -> {
//                    Map<String, String> errorMap = new HashMap<>();
//                    errorMap.put(fieldError.getField(), fieldError.getDefaultMessage());
//                    return errorMap;
//                }).collect(Collectors.toList());
//
//        System.out.println(errorList);
        return ResponseEntity.badRequest().build();
    }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity handleException(MethodArgumentNotValidException exception) {

        List errorList = exception.getFieldErrors().stream()
                .map(fieldError -> {
                    Map<String, String> errorMap = new HashMap<>();
                    errorMap.put(fieldError.getField(), fieldError.getDefaultMessage());
                    return errorMap;
                }).collect(Collectors.toList());

        System.out.println(errorList);
        return ResponseEntity.badRequest().body(errorList);
    }
}
