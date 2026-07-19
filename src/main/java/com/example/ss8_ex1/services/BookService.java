package com.example.ss8_ex1.services;

import com.example.ss8_ex1.models.dtos.req.BookCreateDTO;
import com.example.ss8_ex1.models.dtos.req.BookUpdateStockDTO;
import com.example.ss8_ex1.models.dtos.res.BookResponse;

public interface BookService {

    BookResponse createBook(BookCreateDTO dto);

    BookResponse updateBook(Long id, BookUpdateStockDTO dto);

    BookResponse findById(Long id);

}
