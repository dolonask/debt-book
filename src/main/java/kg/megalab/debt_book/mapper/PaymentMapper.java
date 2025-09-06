package kg.megalab.debt_book.mapper;

import kg.megalab.debt_book.dto.PaymentDto;
import kg.megalab.debt_book.model.Payment;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper
public interface PaymentMapper {

    PaymentMapper INSTANCE = Mappers.getMapper(PaymentMapper.class);

    @Mapping(source = "amount", target = "payment")
    @Mapping(source = "id", target = "paymentId")
    PaymentDto paymentToPaymentDto(Payment payment);

}
