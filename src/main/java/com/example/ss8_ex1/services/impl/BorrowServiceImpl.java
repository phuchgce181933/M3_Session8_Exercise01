package com.example.ss8_ex1.services.impl;

import com.example.ss8_ex1.models.dtos.req.BorrowCreateDTO;
import com.example.ss8_ex1.models.entities.Borrow;
import com.example.ss8_ex1.repositories.BorrowRepository;
import com.example.ss8_ex1.services.BorrowService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BorrowServiceImpl implements BorrowService {

    private final BorrowRepository borrowRepository;

    @Override
    public void createBorrow(BorrowCreateDTO dto) {

        Borrow borrow = new Borrow();

        borrow.setUsername(dto.getUsername());
        borrow.setBookId(dto.getBookId());

        borrowRepository.save(borrow);

    }

}