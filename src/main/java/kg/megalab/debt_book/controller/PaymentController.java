package kg.megalab.debt_book.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import kg.megalab.debt_book.dto.PaymentDto;
import kg.megalab.debt_book.dto.PaymentRequestDto;
import kg.megalab.debt_book.service.PaymentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payment")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping
    @Operation(summary = "Проведение платежа", description = "Погасит платеж по долгу")
    @ApiResponse(responseCode = "404", description = "Долг не найден")
    public ResponseEntity<?> setPayment(@RequestBody PaymentRequestDto paymentRequestDto){
        PaymentDto paymentDto = paymentService.setPayment(paymentRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(paymentDto);

    }
}
