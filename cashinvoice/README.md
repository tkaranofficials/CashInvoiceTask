
## **Setup and Run Instructions**

### **Prerequisites**

* Java **17**
* Maven
* Apache **ActiveMQ**

### **Steps to Run**

1. **Start Apache ActiveMQ**

    * Broker URL:

      ```
      tcp://localhost:61616
      ```
    * Admin Console:

      ```
      http://localhost:8161
      ```

2. **Build the project**

   ```bash
   mvn clean package
   ```

3. **Run the application**

   ```bash
   mvn spring-boot:run
   ```

4. Application will start on:

   ```
   http://localhost:8080
   ```

---

## **API Usage Examples**

### **Create Order**

**Endpoint**

```
POST /api/orders
```

**Request Body**

```json
{
  "customerId": "CUST1001",
  "product": "Laptop",
  "amount": 75000
}
```

**Behavior**

* Generates a unique `orderId`
* Generates `createdAt` using the current timestamp
* Stores order in **in-memory storage**
* Writes order as a JSON file to `input/orders` directory

---

### **Get Orders by Customer**

**Endpoint**

```
GET /api/orders?customerId=CUST1001
```

**Description**

* Fetches all orders for the given customer
* Data is returned from in-memory storage

---

## **Camel Routes Explanation**

### **FileToQueueRoute**

* Monitors the directory:

  ```
  input/orders
  ```
* Reads order JSON files created by the REST API
* Converts JSON into `Order` object
* Validates required order fields
* Sends valid orders to **ActiveMQ queue `ORDER.CREATED.QUEUE`**
* Moves invalid files to `error/orders`

---

### **OrderConsumerRoute**

* Listens to **ActiveMQ queue `ORDER.CREATED.QUEUE`**
* Converts JSON message back into `Order`
* Logs processed order details

---

## **Implementation Notes**

* No database is used (in-memory storage only)
* Apache Camel is used for file-based integration and messaging
* ActiveMQ is used for asynchronous order processing
* Implementation strictly follows assignment requirements

---


