package s21.service;


import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.admin.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.ExecutionException;

@Service
@Slf4j
public class KafkaTopicManager {

    private AdminClient adminClient;

    @Value("${spring.kafka.bootstrap-servers}")
    private String servers;

    @Value("${spring.application.kafka.topics.count-events}")
    private String countEventTopic;
    @Value("${spring.application.kafka.topics.price-events}")
    private String priceEventTopic;
    @Value("${spring.application.kafka.topics.dead-letter-queue}")
    private String dlq;

    @PostConstruct
    public void initTopic() {
        Properties properties = new Properties();
        properties.put(AdminClientConfig.BOOTSTRAP_SERVERS_CONFIG, servers);
        this.adminClient = AdminClient.create(properties);

        createDefaultTopic();
    }

    private void createDefaultTopic() {
        List<String> topics = new ArrayList<>(Arrays.asList(countEventTopic, priceEventTopic, dlq));
        for (String t : topics) {
            createTopicIfNotExist(t, 3, (short) 1);
        }
    }

    public void createTopicIfNotExist(String topicName, int numPartitions, short replicationFactor) {
        try {
            if (topicExists(topicName)) {
                log.warn("Topic '{}' already exists. Checking parameters...", topicName);
                validateTopicConfig(topicName, numPartitions, replicationFactor);
                return;
            }
            NewTopic newTopic = new NewTopic(topicName, numPartitions, replicationFactor);
            adminClient.createTopics(Collections.singleton(newTopic)).all().get();
            log.info("Topic '{}' created successfully (Partitions: {}, Replication: {})",
                    topicName, numPartitions, replicationFactor);
        } catch (InterruptedException | ExecutionException e) {
            log.error("Failed to create topic '{}'", topicName, e);
            Thread.currentThread().interrupt();
        }

    }

    /**
     * Проверяет существование топика.
     */
    public boolean topicExists(String topicName) throws ExecutionException, InterruptedException {
        return adminClient.listTopics().names().get().contains(topicName);
    }

    /**
     * Проверяет конфигурацию существующего топика.
     */
    private void validateTopicConfig(String topicName, int expectedPartitions, short expectedReplication)
            throws ExecutionException, InterruptedException {

        DescribeTopicsResult describeResult = adminClient.describeTopics(Collections.singletonList(topicName));
        TopicDescription description = describeResult.topicNameValues().get(topicName).get();

        if (description.partitions().size() != expectedPartitions) {
            log.error("Topic '{}' exists but has {} partitions (expected {})",
                    topicName, description.partitions().size(), expectedPartitions);
        }

        short actualReplication = (short) description.partitions().getFirst().replicas().size();
        if (actualReplication != expectedReplication) {
            log.error("Topic '{}' has replication factor {} (expected {})",
                    topicName, actualReplication, expectedReplication);
        }
    }

    /**
     * Закрывает AdminClient при уничтожении бина.
     */
    @PreDestroy
    public void close() {
        if (adminClient != null) {
            adminClient.close();
            log.info("Kafka AdminClient closed");
        }
    }




}
