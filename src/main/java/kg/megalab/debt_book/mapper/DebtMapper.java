package kg.megalab.debt_book.mapper;

import kg.megalab.debt_book.dto.DebtDto;
import kg.megalab.debt_book.model.Debt;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface DebtMapper {

    DebtMapper INSTANCE = Mappers.getMapper(DebtMapper.class);

    DebtDto debtToDebtDto(Debt debt);
}
