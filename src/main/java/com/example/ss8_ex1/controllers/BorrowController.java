package com.example.ss8_ex1.controllers;

import com.example.ss8_ex1.models.dtos.req.BorrowCreateDTO;
import com.example.ss8_ex1.models.wrapper.ApiResponse;
import com.example.ss8_ex1.services.BorrowService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/borrows")
@RequiredArgsConstructor
public class BorrowController {

    private final BorrowService borrowService;

    @PostMapping
    public ApiResponse<String> createBorrow(
            @RequestBody @Valid BorrowCreateDTO dto
    ) {

        borrowService.createBorrow(dto);

        return new ApiResponse<>(
                HttpStatus.CREATED.value(),
                "Tạo phiếu mượn thành công",
                null
        );

    }

}