package com.example.ss8_ex1.controllers;


import com.example.ss8_ex1.models.dtos.req.BookCreateDTO;
import com.example.ss8_ex1.models.dtos.req.BookUpdateStockDTO;
import com.example.ss8_ex1.models.dtos.res.BookResponse;
import com.example.ss8_ex1.models.wrapper.ApiResponse;
import com.example.ss8_ex1.services.BookService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ApiResponse<BookResponse> createBook(
            @ModelAttribute @Valid BookCreateDTO dto
    ) {

        BookResponse response = bookService.createBook(dto);

        return new ApiResponse<>(
                HttpStatus.CREATED.value(),
                "Tạo sách thành công",
                response
        );
    }

    @PatchMapping("/update/{id}")
    public ApiResponse<BookResponse> updateBook(
            @PathVariable Long id,
            @RequestBody @Valid BookUpdateStockDTO dto
    ) {

        BookResponse response = bookService.updateBook(id, dto);

        return new ApiResponse<>(
                HttpStatus.OK.value(),
                "Cập nhật thành công",
                response
        );
    }

    @GetMapping("/{id}")
    public ApiResponse<BookResponse> findBook(
            @PathVariable Long id
    ) {

        BookResponse response = bookService.findById(id);

        return new ApiResponse<>(
                HttpStatus.OK.value(),
                "Lấy thông tin thành công",
                response
        );
    }

}