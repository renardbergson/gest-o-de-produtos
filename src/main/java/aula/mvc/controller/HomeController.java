package aula.mvc.controller;

import aula.mvc.model.Product;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@Controller
public class HomeController {
    private final ArrayList<Product> products = new ArrayList<>();
    private int idCounter = 1;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("products", products);
        model.addAttribute("product", new Product());
        return "/product";
    }

    @PostMapping("/product/save")
    public String save(@ModelAttribute Product product) {
        Product productToEdit = products.stream()
                .filter(p -> p.getId().equals(product.getId()))
                .findFirst()
                .orElse(null);
        if(product.getId() == null) {
            product.setId(idCounter++);
            products.add(product);
            System.out.println("Product added: " + product);
        } else {
            int index = products.indexOf(productToEdit);
            products.set(index, product);
            System.out.println("Product edited: " + product);
        }
        return "redirect:/";
    }

    @GetMapping("/product/edit/{id}") // path variable
    public String edit(@PathVariable int id, Model model) {
        Product product = products.stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .orElse(null);
        model.addAttribute("product", product);
        model.addAttribute("products", products);
        return "/product";
    }

    @PostMapping("/product/delete")
    public String delete(@RequestParam int id) {
        Product productToRemove = products.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElse(null);
        products.remove(productToRemove);
        if(productToRemove != null) {
            System.out.println("Produto excluido: " + productToRemove);
        }
        return "redirect:/";
    }
}
