//SalesController.java
package com.lickees.controller;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.lickees.entity.PaymentMode;
import com.lickees.entity.Product;
import com.lickees.entity.Sale;
import com.lickees.entity.SaleItem;
import com.lickees.repository.ProductRepository;
import com.lickees.repository.SaleRepository;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:5173")
public class SalesController {

    @Autowired
    private ProductRepository productRepo;

    @Autowired
    private SaleRepository saleRepo;

    // 1️⃣ Load Menu
    @GetMapping("/products")
    public List<Product> getMenu() {
        return productRepo.findAll();
    }

    // 2️⃣ Save Sale (Backend Calculates Total)
    @PostMapping("/sale")
    public Sale createSale(@RequestBody Sale sale) {

        double total = 0;

        for (SaleItem item : sale.getItems()) {
            total += item.getPriceAtSale() * item.getQuantity();
        }

        sale.setTotalAmount(total);
        sale.setSaleDate(LocalDateTime.now());

        return saleRepo.save(sale);
    }

    // 3️⃣ Daily Stats
    @GetMapping("/stats/daily")
    public Map<String, Double> getDailyStats() {

        LocalDateTime start = LocalDate.now().atStartOfDay();
        LocalDateTime end = LocalDate.now().atTime(LocalTime.MAX);

        Double total = saleRepo.getTotalSales(start, end);
        Double cash = saleRepo.getTotalByMode(PaymentMode.CASH, start, end);
        Double upi = saleRepo.getTotalByMode(PaymentMode.UPI, start, end);

        return Map.of(
                "totalSales", total,
                "cashAmount", cash,
                "upiAmount", upi
        );
    }

    // 4️⃣ Monthly Stats
    @GetMapping("/stats/monthly")
    public Map<String, Object> getMonthlyStats(
            @RequestParam int year,
            @RequestParam int month) {

        LocalDateTime start = LocalDate.of(year, month, 1).atStartOfDay();
        LocalDateTime end = start.plusMonths(1).minusSeconds(1);

        Double total = saleRepo.getTotalSales(start, end);
        Double cash = saleRepo.getTotalByMode(PaymentMode.CASH, start, end);
        Double upi = saleRepo.getTotalByMode(PaymentMode.UPI, start, end);

        List<Object[]> productStats =
                saleRepo.getProductWiseStats(start, end);

        return Map.of(
                "totalSales", total,
                "cashAmount", cash,
                "upiAmount", upi,
                "productBreakdown", productStats
        );
    }
}
