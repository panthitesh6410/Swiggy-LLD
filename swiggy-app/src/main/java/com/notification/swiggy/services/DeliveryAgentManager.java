package com.notification.swiggy.services;

import com.notification.swiggy.entities.DeliveryAgent;
import com.notification.swiggy.entities.Order;
import com.notification.swiggy.enums.AgentStatus;
import com.notification.swiggy.exceptions.DeliveryAgentsFoundFound;

import java.util.HashMap;
import java.util.Map;

public class DeliveryAgentManager {
    private DeliveryAgentManager(){}
    private static DeliveryAgentManager instance;
    public static DeliveryAgentManager getInstance(){
        if(instance == null){
            synchronized (DeliveryAgentManager.class){
                if(instance == null){
                    instance = new DeliveryAgentManager();
                }
            }
        }
        return instance;
    }

    private Map<String, DeliveryAgent> deliveryAgents;

    public void addDeliveryAgent(DeliveryAgent deliveryAgent){
        if(deliveryAgents == null){
            deliveryAgents = new HashMap<String, DeliveryAgent>();
        }
        deliveryAgents.put(deliveryAgent.getAgentId(), deliveryAgent);
    }

    public void assignDeliveryAgent(Order order) throws DeliveryAgentsFoundFound{
        java.util.Optional<DeliveryAgent> deliveryAgent = deliveryAgents.values().stream().filter(agent->agent.getAgentStatus().equals(AgentStatus.AVAILABLE)).findFirst();
        if(deliveryAgent.isEmpty()){
            throw new DeliveryAgentsFoundFound("No DeliveryAgent has been assigned to this Order");
        }
        DeliveryAgent agent = deliveryAgent.get();
        updateDeliveryAgentStatus(agent.getAgentId(), AgentStatus.NOT_AVAILABLE);
        OrderManager.getInstance().addAgentToOrder(order.getOrderId(), agent);
    }

    public void updateDeliveryAgentStatus(String agentId, AgentStatus status) throws DeliveryAgentsFoundFound {
        if(deliveryAgents.containsKey(agentId)){
            deliveryAgents.get(agentId).setAgentStatus(status);
            return;
        }
        throw new DeliveryAgentsFoundFound("No DeliveryAgent found for "+ agentId);
    }

}
