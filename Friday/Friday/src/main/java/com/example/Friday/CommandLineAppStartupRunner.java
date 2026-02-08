package com.example.Friday; // ✅ Ensure package matches your project structure

import com.example.Friday.Entity.Feedback; // ✅ Updated import for Entity
import com.example.Friday.Repo.FeedbackRepository; // ✅ Updated import for Repository
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class CommandLineAppStartupRunner implements CommandLineRunner {

    private final FeedbackRepository feedbackRepository;

    public CommandLineAppStartupRunner(FeedbackRepository feedbackRepository) {
        this.feedbackRepository = feedbackRepository;
    }

    @Override
    public void run(String... args) {
        if (feedbackRepository.count() == 0) {
            feedbackRepository.save(new Feedback("Alice", "Great service!", 5));
            feedbackRepository.save(new Feedback("Bob", "Could be better.", 3));
            feedbackRepository.save(new Feedback("Charlie", "Loved it!", 4));
            System.out.println("✅ Sample feedback data inserted.");
        }

        List<Feedback> feedbackList = feedbackRepository.findAll();
        System.out.println("----- 📝 User Feedback Data -----");
        feedbackList.forEach(feedback ->
            System.out.println("ID: " + feedback.getId() + 
                               ", User: " + feedback.getUsername() + 
                               ", Comment: " + feedback.getComment() + 
                               ", Rating: " + feedback.getRating())
        );
    }
}
