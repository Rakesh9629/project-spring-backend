package com.example.Friday.Controller; // ✅ Ensure package structure matches your project

import com.example.Friday.Entity.Feedback; // ✅ Correct import
import com.example.Friday.Service.FeedbackService; // ✅ Correct import
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/feedback")
@CrossOrigin(origins = "*") // ✅ Allows frontend requests (remove if unnecessary)
public class FeedbackController {

    @Autowired
    private FeedbackService feedbackService;

    // ✅ GET all feedbacks
    @GetMapping
    public List<Feedback> getAlFeedbacks() {
		return null;
        	
    }

    // ✅ GET feedback by ID
    @GetMapping("/{id}")
    public Optional<Feedback> getFeedbackById(@PathVariable Long id) {
        return feedbackService.getFeedbackById(id);
    }

    // ✅ CREATE new feedback
    @PostMapping
    public Feedback createFeedback(@RequestBody Feedback feedback) {
        return feedbackService.saveFeedback(feedback);
    }

    // ✅ UPDATE feedback
    @PutMapping("/{id}")
    public Feedback updateFeedback(@PathVariable Long id, @RequestBody Feedback feedbackDetails) {
        return feedbackService.updateFeedback(id, feedbackDetails);
    }

    // ✅ DELETE feedback
    @DeleteMapping("/{id}")
    public String deleteFeedback(@PathVariable Long id) {
        feedbackService.deleteFeedback(id);
        return "Feedback deleted successfully!";
    }
}
