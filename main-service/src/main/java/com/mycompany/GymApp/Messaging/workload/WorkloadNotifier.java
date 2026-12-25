package com.mycompany.GymApp.Messaging.workload;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Component;

import com.mycompany.GymApp.Client.CreateTrainerWorkloadRequestDTO;

@Component
public class WorkloadNotifier {
    private final JmsTemplate jmsTemplate;
    private final String queueName;

    public WorkloadNotifier(
            JmsTemplate jmsTemplate,
            @Value("${workload.queue.name}") String queueName) {
        this.jmsTemplate = jmsTemplate;
        this.queueName = queueName;
    }

    public void sendMessage(CreateTrainerWorkloadRequestDTO request) {
        jmsTemplate.convertAndSend(queueName, request);
    }
}
