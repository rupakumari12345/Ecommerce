<<<<<<< HEAD
package com.chs.model;
=======
package com.chs.module;
>>>>>>> 5219237c89596dcb636cc74bf53c36d55b02ef54

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.data.annotation.Id;
<<<<<<< HEAD

import java.time.LocalDateTime;

@Data
public class Order {
    @Id
    @NotNull
    public String orderId;
    private String customerId;

=======
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@Document(collection = "orders")
public class Order {
    @NotNull
    public String orderId;
    private String customerId;
//    @NotEmpty(message = "Enter product")
//    public String product;
>>>>>>> 5219237c89596dcb636cc74bf53c36d55b02ef54
    @NotEmpty(message = "Enter order Number")
    public String orderNumber;
    @NotEmpty(message = "Enter shipping address")
    public String shippingAddress;
<<<<<<< HEAD
    @NotNull(message = "Enter Order Date")
    private LocalDateTime orderDate;
=======
//    @NotNull(message = "Enter Order Date")
//    private LocalDateTime orderDate;
>>>>>>> 5219237c89596dcb636cc74bf53c36d55b02ef54
    @NotNull(message = "Enter total Amount")
    private Integer totalAmount;
    @NotNull(message = "Enter payment method")
    private String paymentMethod;
<<<<<<< HEAD

    public Order(String customerId, String orderNumber, String shippingAddress, LocalDateTime orderDate , Integer totalAmount, String paymentMethod) {
        this.customerId = customerId;
        this.orderNumber = orderNumber;
        this.shippingAddress = shippingAddress;
        this.orderDate = orderDate;
        this.totalAmount = totalAmount;
        this.paymentMethod = paymentMethod;


    }
    public Order(){

    }
=======
    private List<Product> productList = new ArrayList<>();

    // Constructor

>>>>>>> 5219237c89596dcb636cc74bf53c36d55b02ef54
}
