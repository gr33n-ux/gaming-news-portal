package com.gamingportal.controller;

import com.gamingportal.service.CommentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ModerationController {

    private final CommentService commentService;

    public ModerationController(CommentService commentService) {
        this.commentService = commentService;
    }

    @GetMapping("/admin/moderation")
    public String moderationPage(Model model) {
        model.addAttribute("latestComments", commentService.getLatestComments());
        return "moderation";
    }
}