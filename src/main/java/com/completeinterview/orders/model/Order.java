package com.completeinterview.orders.model;

import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbAttribute;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbBean;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbPartitionKey;

/**
 * One row in our "Orders" table.
 *
 * @DynamoDbBean tells the enhanced client this class maps to a DynamoDB item.
 * @DynamoDbPartitionKey marks orderId as the table's partition key.
 * @DynamoDbAttribute maps a Java field to its attribute name in DynamoDB
 * (so the stored item uses "order_id", matching the course examples).
 */
@DynamoDbBean
public class Order {

    private String orderId;
    private String customerId;
    private Integer amount;
    private String currency;
    private String status;

    public Order() {
        // A no-argument constructor is required by the enhanced client.
    }

    @DynamoDbPartitionKey
    @DynamoDbAttribute("order_id")
    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    @DynamoDbAttribute("customer_id")
    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    @DynamoDbAttribute("amount")
    public Integer getAmount() {
        return amount;
    }

    public void setAmount(Integer amount) {
        this.amount = amount;
    }

    @DynamoDbAttribute("currency")
    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    @DynamoDbAttribute("status")
    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
