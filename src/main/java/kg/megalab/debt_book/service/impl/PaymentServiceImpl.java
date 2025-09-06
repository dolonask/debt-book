package kg.megalab.debt_book.service.impl;

import jakarta.transaction.Transactional;
import kg.megalab.debt_book.dto.PaymentDto;
import kg.megalab.debt_book.dto.PaymentRequestDto;
import kg.megalab.debt_book.exception.InsufficientDebtAmountException;
import kg.megalab.debt_book.mapper.PaymentMapper;
import kg.megalab.debt_book.model.Debt;
import kg.megalab.debt_book.model.Payment;
import kg.megalab.debt_book.repo.PaymentRepo;
import kg.megalab.debt_book.service.DebtService;
import kg.megalab.debt_book.service.PaymentService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepo paymentRepo;
    private final DebtService debtService;
    private final PaymentMapper paymentMapper;

    public PaymentServiceImpl(PaymentRepo paymentRepo, DebtService debtService) {
        this.paymentRepo = paymentRepo;
        this.debtService = debtService;
        this.paymentMapper = PaymentMapper.INSTANCE;
    }

    @Transactional
    @Override
    public PaymentDto setPayment(PaymentRequestDto paymentRequestDto) {
        Debt debt = debtService.findDebtById(paymentRequestDto.getDebtId());

        if (paymentRequestDto.getPayment() > debt.getRemainingAmount())
            throw new InsufficientDebtAmountException();

        Payment payment = new Payment();
        payment.setPaymentDate(LocalDateTime.now());
        payment.setAmount(paymentRequestDto.getPayment());
        payment.setDebt(debt);

        payment = paymentRepo.save(payment);

        debt.setRemainingAmount(debt.getRemainingAmount() - payment.getAmount());

        debtService.save(debt);

        return paymentMapper.paymentToPaymentDto(payment);
    }
}
