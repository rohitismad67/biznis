package com.example.demo.controller;

import com.example.demo.entity.RFQ;
import com.example.demo.service.RFQService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rfqs")
@RequiredArgsConstructor
public class RFQController {
    private final RFQService rfqService;

    @GetMapping
    public List<RFQ> getAllRfqs() {
        return rfqService.getAllRfqs();
    }

    @PostMapping
    public RFQ createRfq(@RequestBody RFQ rfq) {
        return rfqService.saveRfq(rfq);
    }
}
