package com.example.Friday.Repo; // ✅ Ensure this matches your project structure

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.Friday.Entity.Feedback; // ✅ Corrected import path for Feedback entity

public interface FeedbackRepository extends JpaRepository<Feedback, Long> {
}