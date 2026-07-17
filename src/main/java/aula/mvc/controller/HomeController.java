package aula.mvc.controller;

import aula.mvc.model.Product;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.ArrayList;

@Controller
public class HomeController {
    private final ArrayList<Product> products = new ArrayList<>();

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("products", products);
        model.addAttribute("product", new Product(this.products.size() + 1));
        return "/product";
    }

    @PostMapping("/product/save")
    public String product(@ModelAttribute Product product) {
        System.out.println("Product added: " + product);
        products.add(product);
        return "redirect:/";
    }

}
