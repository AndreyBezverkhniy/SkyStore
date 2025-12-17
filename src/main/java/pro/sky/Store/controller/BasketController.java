package pro.sky.Store.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import pro.sky.Store.service.BasketService;

import java.util.List;

@RestController
public class BasketController {
    private final BasketService basketService;

    public BasketController(BasketService basketService) {
        this.basketService = basketService;
    }

    @GetMapping("/order/add")
    List<Integer> addProductsById(@RequestParam("id") List<Integer> ids) {
        return basketService.addProductsById(ids);
    }

    @GetMapping("/order/get")
    List<Integer> getBasket() {
        return basketService.getBasket();
    }
}
