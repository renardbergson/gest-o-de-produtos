package aula.mvc;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;

@Controller
public class HomeController {
//     private final ArrayList<String> products = new ArrayList<>();
    private final Product product = new Product();
    private final ArrayList<Product> products = new ArrayList<>();

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("message", "Hello World!");
        model.addAttribute("products", products);
        model.addAttribute("product", product);
        return "/product";
    }

//    @PostMapping("/product")
//    public String product(@RequestParam String product) {
//        System.out.println("Product added: " + product);
//        products.add(product);
//        return "redirect:/";
//    }

    @PostMapping("/product")
    public String product(@ModelAttribute Product product) {
        System.out.println("Product added: " + product);
        products.add(product);
        return "redirect:/";
    }

}
