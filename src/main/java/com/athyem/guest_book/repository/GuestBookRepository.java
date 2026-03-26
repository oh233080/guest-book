package com.athyem.guest_book.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.athyem.guest_book.domain.GuestBook;

public interface GuestBookRepository extends JpaRepository<GuestBook, Integer>{

}
