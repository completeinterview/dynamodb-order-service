package com.completeinterview.orders.service;

import com.completeinterview.orders.model.Order;
import org.springframework.stereotype.Service;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbTable;
import software.amazon.awssdk.enhanced.dynamodb.Key;

import java.util.List;

/**
 * All four CRUD operations against the Orders table.
 * Each method is a one-liner thanks to the enhanced client.
 */
@Service
public class OrderService {

    private final DynamoDbTable<Order> ordersTable;

    public OrderService(DynamoDbTable<Order> ordersTable) {
        this.ordersTable = ordersTable;
    }

    // CREATE (and full overwrite): save an order.
    public Order create(Order order) {
        ordersTable.putItem(order);
        return order;
    }

    // READ: fetch one order by its partition key. Returns null if not found.
    public Order get(String orderId) {
        return ordersTable.getItem(Key.builder().partitionValue(orderId).build());
    }

    // UPDATE: write changed fields for an existing order.
    public Order update(Order order) {
        return ordersTable.updateItem(order);
    }

    // DELETE: remove an order by its partition key.
    public void delete(String orderId) {
        ordersTable.deleteItem(Key.builder().partitionValue(orderId).build());
    }

    // LIST: read every order (a Scan — fine for a demo, costly on big tables).
    public List<Order> list() {
        return ordersTable.scan().items().stream().toList();
    }
}
