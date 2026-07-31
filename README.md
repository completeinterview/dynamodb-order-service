# DynamoDB Orders Service

A small Spring Boot app that stores orders in **Amazon DynamoDB**. Built step by step in the DynamoDB course — this branch covers **Section 2, Chapter 7: creating the table and CRUD operations**.

## Prerequisites

1. **Java 17+** and **Maven** installed.
2. An **AWS account** with an IAM user scoped to a table named `Orders`
   (see the course's **Section 2, Chapter 6** *Getting Started: AWS Account & IAM User* guide).
3. An **`Orders` table** created in the AWS Console with:
   - Partition key: `order_id` (String)
   - Capacity: Provisioned, 5 RCU / 5 WCU (stays inside the free tier)

## Setup

```bash
cp .env.example .env
# then edit .env with your real AWS region and keys
```

`.env` is git-ignored — never commit it.

## Run

```bash
mvn spring-boot:run
```

The app starts on `http://localhost:8080`.

## Try the CRUD endpoints

```bash
# CREATE
curl -X POST http://localhost:8080/orders \
  -H "Content-Type: application/json" \
  -d '{"orderId":"ORD-2024-8842","customerId":"CUST-7391","amount":1180,"currency":"INR","status":"DELIVERED"}'

# READ
curl http://localhost:8080/orders/ORD-2024-8842

# UPDATE
curl -X PUT http://localhost:8080/orders/ORD-2024-8842 \
  -H "Content-Type: application/json" \
  -d '{"customerId":"CUST-7391","amount":1180,"currency":"INR","status":"REFUNDED"}'

# LIST
curl http://localhost:8080/orders

# DELETE
curl -X DELETE http://localhost:8080/orders/ORD-2024-8842
```

## Clean up (avoid any charges)

When you're done, delete the `Orders` table in the AWS Console, and deactivate
the IAM access keys. See the course's *Cleaning Up to Avoid Bills* guide.
