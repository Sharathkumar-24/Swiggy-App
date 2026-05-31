package fooddelivery.entity;

import jakarta.persistence.*;

@Entity
public class Orders {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    private int quantity;

    private double totalPrice;

    @ManyToOne
    private User user;

    @ManyToOne
    private MenuItem menuItem;

    @ManyToOne
    private User deliveryAgent;

    public Long getId() {

        return id;
    }

    public void setId(Long id) {

        this.id = id;
    }

    public OrderStatus getStatus() {

        return status;
    }

    public void setStatus(OrderStatus status) {

        this.status = status;
    }

    public int getQuantity() {

        return quantity;
    }

    public void setQuantity(int quantity) {

        this.quantity = quantity;
    }

    public double getTotalPrice() {

        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {

        this.totalPrice = totalPrice;
    }

    public User getUser() {

        return user;
    }

    public void setUser(User user) {

        this.user = user;
    }

    public MenuItem getMenuItem() {

        return menuItem;
    }

    public void setMenuItem(
            MenuItem menuItem) {

        this.menuItem = menuItem;
    }

    public User getDeliveryAgent() {

        return deliveryAgent;
    }

    public void setDeliveryAgent(
            User deliveryAgent) {

        this.deliveryAgent = deliveryAgent;
    }
}