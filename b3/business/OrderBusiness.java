package b3.business;
import b3.entity.Order;
import b3.entity.OrderStatus;
import java.util.*;
import java.util.stream.Collectors;

public class OrderBusiness {
    private static List<Order> orders = new ArrayList<>();
    public static void addOrder(Scanner scanner) {
        System.out.println("Nhập số lượng đơn hàng muốn thêm:");
        int n = 0;
        try {
            n = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.err.println("Nhập số nguyên.");
            return;
        }
        for (int i = 0; i < n; i++) {
            System.out.println("Nhập thông tin đơn hàng thứ " + (i + 1) + ":");
            Order order = new Order();
            order.inputData(scanner);
            orders.add(order);
            System.out.println("Thêm thành công!");
        }
    }
    public static void displayOrders() {
        if (orders.isEmpty()) {
            System.out.println("Danh sách trống.");
            return;
        }
        System.out.println("--- DANH SÁCH ĐƠN HÀNG (Giá giảm dần) ---");
        orders.sort((o1, o2) -> Float.compare(o2.getOrderAmount(), o1.getOrderAmount()));
        orders.forEach(System.out::println);
    }
    public static void updateOrderStatus(Scanner scanner) {
        System.out.println("Nhập mã đơn hàng cần cập nhật trạng thái:");
        int id = Integer.parseInt(scanner.nextLine());
        Order found = findById(id);
        if (found != null) {
            OrderStatus current = found.getStatus();
            if (current == OrderStatus.PENDING) {
                found.setStatus(OrderStatus.SHIPPED);
                System.out.println("Đã chuyển trạng thái sang SHIPPED.");
            } else if (current == OrderStatus.SHIPPED) {
                found.setStatus(OrderStatus.DELIVERED);
                System.out.println("Đã chuyển trạng thái sang DELIVERED.");
            } else {
                System.err.println("Đơn hàng đã giao (Delivered), không thể cập nhật thêm.");
            }
        } else {
            System.err.println("Không tìm thấy mã đơn hàng.");
        }
    }
    public static void deleteOrder(Scanner scanner) {
        System.out.println("Nhập mã đơn hàng cần xóa:");
        int id = Integer.parseInt(scanner.nextLine());
        Order found = findById(id);
        if (found != null) {
            if (found.getStatus() == OrderStatus.PENDING) {
                orders.remove(found);
                System.out.println("Đã xóa đơn hàng thành công.");
            } else {
                System.err.println("Chỉ được xóa đơn hàng ở trạng thái PENDING.");
            }
        } else {
            System.err.println("Không tìm thấy mã đơn hàng.");
        }
    }
    public static void searchByCustomerName(Scanner scanner) {
        System.out.println("Nhập tên khách hàng cần tìm:");
        String keyword = scanner.nextLine().toLowerCase();
        List<Order> result = orders.stream()
                .filter(o -> o.getCustomerName().toLowerCase().contains(keyword))
                .collect(Collectors.toList());
        if (result.isEmpty()) {
            System.out.println("Không tìm thấy đơn hàng nào.");
        } else {
            result.forEach(System.out::println);
        }
    }
    public static void statTotalOrders() {
        System.out.println("Tổng số lượng đơn hàng: " + orders.size());
    }
    public static void statRevenue() {
        double revenue = orders.stream()
                .filter(o -> o.getStatus() == OrderStatus.DELIVERED)
                .mapToDouble(Order::getOrderAmount)
                .sum();
        System.out.printf("Tổng doanh thu thực tế (Delivered): %.2f\n", revenue);
    }
    public static void statCountByStatus() {
        Map<OrderStatus, Long> stats = orders.stream()
                .collect(Collectors.groupingBy(Order::getStatus, Collectors.counting()));

        System.out.println("--- THỐNG KÊ THEO TRẠNG THÁI ---");
        stats.forEach((status, count) -> System.out.println(status + ": " + count));
    }
    public static void findMaxOrder() {
        Optional<Order> maxOrder = orders.stream()
                .max(Comparator.comparingDouble(Order::getOrderAmount));

        if (maxOrder.isPresent()) {
            System.out.println("Đơn hàng có giá trị lớn nhất:");
            System.out.println(maxOrder.get());
        } else {
            System.out.println("Danh sách trống.");
        }
    }
    private static Order findById(int id) {
        for (Order o : orders) {
            if (o.getOrderId() == id) return o;
        }
        return null;
    }
}