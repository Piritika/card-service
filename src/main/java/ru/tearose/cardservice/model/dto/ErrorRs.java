package ru.tearose.cardservice.model.dto;

import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class ErrorRs {

    private Integer code;

    private String status;

    private String message;
}
