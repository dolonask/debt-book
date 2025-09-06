package kg.megalab.debt_book.mapper;

import kg.megalab.debt_book.dto.DebtDto;
import kg.megalab.debt_book.model.Debt;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import org.w3c.dom.stylesheets.LinkStyle;

import java.util.List;

@Mapper
public interface DebtMapper {

    DebtMapper INSTANCE = Mappers.getMapper(DebtMapper.class);

    DebtDto debtToDebtDto(Debt debt);
    List<DebtDto> debtsToDebtDtos(List<Debt> debts);
}
