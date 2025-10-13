package ru.tearose.cardservice.model.dto;

import lombok.Data;
import lombok.experimental.Accessors;
import org.springframework.boot.autoconfigure.data.web.SpringDataWebProperties;

import java.util.List;

@Data
@Accessors(chain = true)
public class CardsRs extends SpringDataWebProperties.Pageable {

    private List<ClientCardDto> cards;
    private PaginationInfo pagination;
}
