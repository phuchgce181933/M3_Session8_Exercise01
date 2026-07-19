package com.example.ss8_ex1.models.dtos.req;

import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BookUpdateStockDTO {

    @Min(value = 0, message = "Stock phải lớn hơn hoặc bằng 0")
    private Integer stock;
}
