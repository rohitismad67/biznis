package com.example.demo.repository;

import com.example.demo.entity.RFQ;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RFQRepository extends JpaRepository<RFQ, Long> {

    // To show only "Buy" or only "Sell" leads in the feed
    List<RFQ> findByTradeType(RFQ.TradeType tradeType);

    // For the "View Leads" city-based filtering
    List<RFQ> findByLocationCityIgnoreCase(String city);

    // To show a user their own posted leads
    List<RFQ> findByCreatorId(Long creatorId);
}
