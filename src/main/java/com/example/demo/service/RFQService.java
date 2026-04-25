package com.example.demo.service;

import com.example.demo.entity.RFQ;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.RFQRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RFQService {

    private final RFQRepository rfqRepository;

    @Transactional
    public RFQ postRfq(Long creatorId, Long productId, RFQ.TradeType tradeType, String quantity, String targetPrice, String locationCity) {
        RFQ rfq = new RFQ();
        rfq.setCreatorId(creatorId);
        rfq.setProductId(productId);
        rfq.setTradeType(tradeType);
        rfq.setQuantity(new BigDecimal(quantity));
        rfq.setTargetPrice(new BigDecimal(targetPrice));
        rfq.setLocationCity(locationCity);
        rfq.setStatus(RFQ.Status.OPEN);
        rfq.setCreatedAt(OffsetDateTime.now());
        return rfqRepository.save(rfq);
    }

    public List<RFQ> getAllLeads() {
        return rfqRepository.findAll().stream()
                .filter(r -> r.getDeletedAt() == null)
                .toList();
    }

    public List<RFQ> getLeadsByType(RFQ.TradeType tradeType) {
        return rfqRepository.findByTradeType(tradeType).stream()
                .filter(r -> r.getDeletedAt() == null)
                .toList();
    }

    public RFQ getById(Long id) {
        return rfqRepository.findById(id)
                .filter(r -> r.getDeletedAt() == null)
                .orElseThrow(() -> new ResourceNotFoundException("Lead not found with id: " + id));
    }

    @Transactional
    public void deleteRfq(Long id) {
        RFQ rfq = getById(id);
        rfq.setDeletedAt(OffsetDateTime.now());
        rfqRepository.save(rfq);
    }
}
