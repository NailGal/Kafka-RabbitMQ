package ru.netology.creditapplication.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.netology.creditapplication.model.CreditApplication;

public interface CreditApplicationRepository extends JpaRepository<CreditApplication, Long> {
}
