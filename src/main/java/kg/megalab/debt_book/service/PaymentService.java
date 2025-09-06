package kg.megalab.debt_book.service;

import kg.megalab.debt_book.dto.PaymentDto;
import kg.megalab.debt_book.dto.PaymentRequestDto;

public interface PaymentService {
    PaymentDto setPayment(PaymentRequestDto paymentRequestDto);
}
