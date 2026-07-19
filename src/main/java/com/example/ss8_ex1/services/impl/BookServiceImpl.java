package com.example.ss8_ex1.services.impl;



import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import com.example.ss8_ex1.exceptions.ResourceNotFoundException;
import com.example.ss8_ex1.models.dtos.req.BookCreateDTO;
import com.example.ss8_ex1.models.dtos.req.BookUpdateStockDTO;
import com.example.ss8_ex1.models.dtos.res.BookResponse;
import com.example.ss8_ex1.models.entities.Book;
import com.example.ss8_ex1.repositories.BookRepository;
import com.example.ss8_ex1.services.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;

    private final Cloudinary cloudinary;

    @Override
    public BookResponse createBook(BookCreateDTO dto) {

        try {

            Map uploadResult = cloudinary.uploader().upload(
                    dto.getCoverImage().getBytes(),
                    ObjectUtils.emptyMap()
            );

            String imageUrl = uploadResult.get("secure_url").toString();

            Book book = new Book();

            book.setTitle(dto.getTitle());
            book.setAuthor(dto.getAuthor());
            book.setStock(dto.getStock());
            book.setCoverUrl(imageUrl);

            Book saved = bookRepository.save(book);

            return new BookResponse(
                    saved.getId(),
                    saved.getTitle(),
                    saved.getAuthor(),
                    saved.getStock(),
                    saved.getCoverUrl()
            );

        } catch (IOException e) {
            throw new RuntimeException("Upload ảnh thất bại");
        }

    }



    @Override
    public BookResponse updateBook(Long id, BookUpdateStockDTO dto) {

        Book book = bookRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Không tìm thấy sách có id = " + id));

        book.setStock(dto.getStock());

        Book saved = bookRepository.save(book);

        return new BookResponse(
                saved.getId(),
                saved.getTitle(),
                saved.getAuthor(),
                saved.getStock(),
                saved.getCoverUrl()
        );

    }

    @Override
    public BookResponse findById(Long id) {

        Book book = bookRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Không tìm thấy sách có id = " + id));

        return new BookResponse(
                book.getId(),
                book.getTitle(),
                book.getAuthor(),
                book.getStock(),
                book.getCoverUrl()
        );

    }

}
