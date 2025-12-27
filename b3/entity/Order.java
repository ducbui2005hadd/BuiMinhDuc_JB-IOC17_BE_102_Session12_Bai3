package b3.entity;
import java.util.Scanner;
import java.util.regex.Pattern;

public class Order {
    private int orderId;
    private String customerName;
    private String phoneNumber;
    private String address;
    private float orderAmount;
    private OrderStatus status;
    private static int idCounter = 1;
    public Order() {
        this.orderId = idCounter++;
        this.status = OrderStatus.PENDING; // Mặc định là Pending
    }
    public Order(int orderId, String customerName, String phoneNumber, String address, float orderAmount, OrderStatus status) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.orderAmount = orderAmount;
        this.status = status;
    }
    public int getOrderId() {
        return orderId;
    }
    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }
    public String getCustomerName() {
        return customerName;
    }
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }
    public String getPhoneNumber() {
        return phoneNumber;
    }
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }
    public float getOrderAmount() {
        return orderAmount;
    }
    public void setOrderAmount(float orderAmount) {
        this.orderAmount = orderAmount;
    }
    public OrderStatus getStatus() {
        return status;
    }
    public void setStatus(OrderStatus status) {
        this.status = status;
    }
    public void inputData(Scanner scanner) {
        while (true) {
            System.out.println("Nhập tên khách hàng (6-100 ký tự):");
            String name = scanner.nextLine().trim();
            if (name.length() >= 6 && name.length() <= 100) {
                this.customerName = name;
                break;
            } else {
                System.err.println("Tên phải từ 6 đến 100 ký tự.");
            }
        }
        while (true) {
            System.out.println("Nhập số điện thoại (VN, 10 số):");
            String phone = scanner.nextLine().trim();
            if (Pattern.matches("^0\\d{9}$", phone)) {
                this.phoneNumber = phone;
                break;
            } else {
                System.err.println("Số điện thoại không hợp lệ.");
            }
        }
        while (true) {
            System.out.println("Nhập địa chỉ giao hàng:");
            String addr = scanner.nextLine().trim();
            if (!addr.isEmpty()) {
                this.address = addr;
                break;
            } else {
                System.err.println("Địa chỉ không được để trống.");
            }
        }
        while (true) {
            System.out.println("Nhập giá trị đơn hàng (> 0):");
            try {
                float amount = Float.parseFloat(scanner.nextLine());
                if (amount > 0) {
                    this.orderAmount = amount;
                    break;
                } else {
                    System.err.println("Giá trị phải lớn hơn 0.");
                }
            } catch (NumberFormatException e) {
                System.err.println("Vui lòng nhập số thực.");
            }
        }
        this.status = OrderStatus.PENDING;
    }
    @Override
    public String toString() {
        return String.format("ID: %d | Khách: %-15s | SĐT: %-10s | ĐC: %-15s | Giá: %-10.2f | Status: %s",
                orderId, customerName, phoneNumber, address, orderAmount, status);
    }
}