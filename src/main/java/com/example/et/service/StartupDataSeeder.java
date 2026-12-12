package com.example.et.service;

import com.example.et.model.core.Bank;
import com.example.et.model.core.PaymentMode;
import com.example.et.model.core.SystemCategory;
import com.example.et.repo.BankRepo;
import com.example.et.repo.PaymentModeRepo;
import com.example.et.repo.SysCategoryRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class StartupDataSeeder implements CommandLineRunner {
    private final PaymentModeRepo paymentModeRepo;
    private final BankRepo bankRepo;
    private final SysCategoryRepo sysCategoryRepo;

    @Override
    public void run(String... args) {
        if (paymentModeRepo.count() == 0) {
            paymentModeRepo.saveAll(List.of(
                    PaymentMode.builder().name("Cash").build(),
                    PaymentMode.builder().name("Debit Card").build(),
                    PaymentMode.builder().name("Credit Card").build(),
                    PaymentMode.builder().name("UPI / NetBanking").build()
            ));
        }

        if (bankRepo.count() == 0) {
            bankRepo.saveAll(List.of(
                    Bank.builder().name("State Bank of India").build(),
                    Bank.builder().name("HDFC Bank").build(),
                    Bank.builder().name("ICICI Bank").build(),
                    Bank.builder().name("Axis Bank").build(),
                    Bank.builder().name("Punjab National Bank").build(),
                    Bank.builder().name("Kotak Mahindra Bank").build()
            ));
        }

        if (sysCategoryRepo.count() == 0) {
            sysCategoryRepo.saveAll(List.of(
                    SystemCategory.builder().name("Groceries").build(),
                    SystemCategory.builder().name("Dining Out").build(),
                    SystemCategory.builder().name("Rent/EMI").build(),
                    SystemCategory.builder().name("Utilities (Electricity/Water)").build(),
                    SystemCategory.builder().name("Fuel/Transportation").build(),
                    SystemCategory.builder().name("Health & Medical").build(),
                    SystemCategory.builder().name("Shopping (Clothing/Electronics)").build(),
                    SystemCategory.builder().name("Entertainment & OTT").build(),
                    SystemCategory.builder().name("Food & Snacks").build(),
                    SystemCategory.builder().name("Miscellaneous").build()
            ));
        }
    }
}
