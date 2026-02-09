package com.example.banking.controllers;

import com.example.banking.DTO.LoanProductRequestDTO;
import com.example.banking.DTO.LoanProductResponseDTO;
import com.example.banking.service.LoanProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/loan-products")
public class LoanProductController {

    @Autowired
    private LoanProductService loanProductService;

    @PostMapping
    public ResponseEntity<LoanProductResponseDTO> createLoanProduct(@RequestBody LoanProductRequestDTO requestDTO) {
        LoanProductResponseDTO responseDTO = loanProductService.createLoanProduct(requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }

    @GetMapping
    public ResponseEntity<List<LoanProductResponseDTO>> getLoanProducts() {
        List<LoanProductResponseDTO> loanProducts = loanProductService.getAllLoanProducts();
        return new ResponseEntity<>(loanProducts, HttpStatus.OK);
    }
}
