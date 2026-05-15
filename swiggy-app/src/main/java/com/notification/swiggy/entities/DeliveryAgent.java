package com.notification.swiggy.entities;

import com.notification.swiggy.enums.AgentStatus;
import lombok.Data;
import lombok.ToString;

import java.util.UUID;

@Data
@ToString
public class DeliveryAgent {
    private String agentId;
    private String agentName;
    private String phoneNumber;
    private AgentStatus agentStatus;
    public DeliveryAgent(String agentName, String phoneNumber) {
        this.agentId = UUID.randomUUID().toString();
        this.agentName = agentName;
        this.phoneNumber = phoneNumber;
        this.agentStatus = AgentStatus.AVAILABLE;
    }
}
