package com.saraswaticlasses.repository;

import com.saraswaticlasses.model.Notice;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NoticeRepository
extends JpaRepository<Notice, Integer> {
}