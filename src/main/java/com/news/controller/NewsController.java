package com.news.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.news.model.News;
import com.news.sevice.CategoryService;
import com.news.sevice.NewsService;

@Controller
@RequestMapping("/news")
public class NewsController {

    @Autowired
    private NewsService newsService;

    @Autowired
    private CategoryService categoryService;

    @GetMapping
    public String listNews(Model model) {
        model.addAttribute("newsList", newsService.getAllNews());
        model.addAttribute("categories", categoryService.getAllCategories());
        return "news/list";
    }

    @GetMapping("/category/{categoryId}")
    public String newsByCategory(@PathVariable Long categoryId, Model model) {
        model.addAttribute("newsList", newsService.getNewsByCategory(categoryId));
        model.addAttribute("categories", categoryService.getAllCategories());
        model.addAttribute("selectedCategory", categoryService.getCategoryById(categoryId));
        return "news/list";
    }

    @GetMapping("/view/{id}")
    public String viewNews(@PathVariable Long id, Model model) {
        model.addAttribute("news", newsService.getNewsById(id));
        return "news/view";
    }

    @GetMapping("/add")
    public String addNewsForm(Model model) {
        model.addAttribute("news", new News());
        model.addAttribute("categories", categoryService.getAllCategories());
        return "news/form";
    }

    @PostMapping("/save")
    public String saveNews(@Valid @ModelAttribute News news,
                           BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("categories", categoryService.getAllCategories());
            return "news/form";
        }
        newsService.saveNews(news);
        return "redirect:/news";
    }

    @GetMapping("/edit/{id}")
    public String editNewsForm(@PathVariable Long id, Model model) {
        model.addAttribute("news", newsService.getNewsById(id));
        model.addAttribute("categories", categoryService.getAllCategories());
        return "news/form";
    }

    @GetMapping("/delete/{id}")
    public String deleteNews(@PathVariable Long id) {
        newsService.deleteNews(id);
        return "redirect:/news";
    }
}
