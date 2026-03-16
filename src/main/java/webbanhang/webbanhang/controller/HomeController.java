package webbanhang.webbanhang.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import webbanhang.webbanhang.entity.Product;
import webbanhang.webbanhang.service.CategoryService;
import webbanhang.webbanhang.service.ProductService;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Controller
public class HomeController {

    @Autowired
    private ProductService productService;

    @Autowired
    private CategoryService categoryService;

    @GetMapping("/")
    public String home(Model model) {
    List<Product> products = productService.getAllProducts();
    long totalProducts = products.size();
    long totalCategories = categoryService.getAllCategories().size();

    BigDecimal inventoryValue = products.stream()
        .map(Product::getPrice)
        .filter(price -> price != null)
        .reduce(BigDecimal.ZERO, BigDecimal::add);

    List<Map.Entry<String, Long>> topSources = products.stream()
        .collect(Collectors.groupingBy(
            p -> p.getCategory() != null ? p.getCategory().getName() : "Uncategorized",
            Collectors.counting()))
        .entrySet()
        .stream()
        .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
        .limit(3)
        .collect(Collectors.toList());

    List<Product> latestProducts = products.stream()
        .sorted(Comparator.comparing(Product::getId, Comparator.nullsLast(Long::compareTo)).reversed())
        .limit(5)
        .collect(Collectors.toList());

    model.addAttribute("totalProducts", totalProducts);
    model.addAttribute("totalCategories", totalCategories);
    model.addAttribute("inventoryValue", inventoryValue);
    model.addAttribute("topSources", topSources);
    model.addAttribute("latestProducts", latestProducts);
        return "index";
    }
}
