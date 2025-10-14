package com.microservice.email.Repositories;

import com.microservice.email.models.EmailModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface IEmailRepository extends JpaRepository<EmailModel, UUID> {
}
