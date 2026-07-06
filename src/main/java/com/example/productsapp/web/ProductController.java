package com.example.productsapp.web;

import com.example.productsapp.entities.Product;
import com.example.productsapp.repositories.ProductRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ProductController {

    @Autowired
    private ProductRepository productRepository;

    @GetMapping(path = "/user/index")
    public String index(Model model,
                        @RequestParam(name = "page", defaultValue = "0") int page,
                        @RequestParam(name = "size", defaultValue = "5") int size,
                        @RequestParam(name = "keyword", defaultValue = "") String keyword) {
        Page<Product> pageProducts = productRepository.findByNameContains(keyword, PageRequest.of(page, size));
        
        model.addAttribute("listProducts", pageProducts.getContent());
        model.addAttribute("pages", new int[pageProducts.getTotalPages()]);
        model.addAttribute("currentPage", page);
        model.addAttribute("keyword", keyword);
        model.addAttribute("size", size);
        return "products";
    }

    @GetMapping(path = "/admin/delete")
    public String delete(@RequestParam(name = "id") Long id,
                         @RequestParam(name = "keyword", defaultValue = "") String keyword,
                         @RequestParam(name = "page", defaultValue = "0") int page) {
        productRepository.deleteById(id);
        return "redirect:/user/index?page=" + page + "&keyword=" + keyword;
    }

    @GetMapping(path = "/")
    public String home() {
        return "redirect:/user/index";
    }

    @GetMapping(path = "/admin/formProduct")
    public String formProduct(Model model) {
        model.addAttribute("product", new Product());
        return "formProduct";
    }

    @PostMapping(path = "/admin/save")
    public String save(Model model, 
                       @Valid Product product, 
                       BindingResult bindingResult,
                       @RequestParam(name = "page", defaultValue = "0") int page,
                       @RequestParam(name = "keyword", defaultValue = "") String keyword) {
        if (bindingResult.hasErrors()) {
            if (product.getId() != null) {
                model.addAttribute("page", page);
                model.addAttribute("keyword", keyword);
                return "editProduct";
            }
            return "formProduct";
        }
        productRepository.save(product);
        return "redirect:/user/index?page=" + page + "&keyword=" + keyword;
    }

    @GetMapping(path = "/admin/editProduct")
    public String editProduct(Model model, @RequestParam(name = "id") Long id,
                              @RequestParam(name = "keyword", defaultValue = "") String keyword,
                              @RequestParam(name = "page", defaultValue = "0") int page) {
        Product product = productRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Invalid product Id:" + id));
        model.addAttribute("product", product);
        model.addAttribute("keyword", keyword);
        model.addAttribute("page", page);
        return "editProduct";
    }
}
