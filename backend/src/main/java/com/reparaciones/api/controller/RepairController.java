package com.reparaciones.api.controller;

import com.reparaciones.api.dto.RepairInDto;
import com.reparaciones.api.dto.RepairOutDto;
import com.reparaciones.api.exception.ErrorResponse;
import com.reparaciones.api.exception.RepairNotFoundException;
import com.reparaciones.api.service.RepairService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin(origins = "*")
public class RepairController {

    @Autowired
    private RepairService repairService;

    @GetMapping("/repairs")
    public ResponseEntity<List<RepairOutDto>> getAllRepairs() {
        return ResponseEntity.ok(repairService.findAll());
    }

    @GetMapping("/repairs/{id}")
    public ResponseEntity<RepairOutDto> getRepairById(@PathVariable long id) {
        RepairOutDto repair = repairService.findById(id);
        return ResponseEntity.ok(repair);
    }

    @PostMapping("/repairs")
    public ResponseEntity<RepairOutDto> addRepair(@Valid @RequestBody RepairInDto repairInDto) {
        RepairOutDto newRepair = repairService.add(repairInDto);
        return new ResponseEntity<>(newRepair, HttpStatus.CREATED);
    }

    @PutMapping("/repairs/{id}")
    public ResponseEntity<RepairOutDto> updateRepair(@PathVariable long id,
            @Valid @RequestBody RepairInDto repairInDto) {
        RepairOutDto repairModificado = repairService.modify(id, repairInDto);
        return ResponseEntity.ok(repairModificado);
    }

    @DeleteMapping("/repairs/{id}")
    public ResponseEntity<Void> deleteRepair(@PathVariable long id) {
        repairService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleInternalServerError(Exception ex) {
        ErrorResponse errorResponse = ErrorResponse.generalError(500, "Internal Server Error", ex.getMessage());
        return new ResponseEntity<>(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(RepairNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleRepairNotFound(RepairNotFoundException ex) {
        ErrorResponse errorResponse = ErrorResponse.notFound(ex.getMessage());
        return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationException(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach(error -> {
            String fieldName = ((FieldError) error).getField();
            String message = error.getDefaultMessage();
            errors.put(fieldName, message);
        });

        ErrorResponse errorResponse = ErrorResponse.validationError(errors);
        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }
}
