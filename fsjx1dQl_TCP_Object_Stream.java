// [Mã câu hỏi (qCode): fsjx1dQl].  Một chương trình server cho phép kết nối qua giao thức TCP tại cổng 2209 (hỗ trợ thời gian giao tiếp tối đa cho mỗi yêu cầu là 5 giây). Yêu cầu là xây dựng một chương trình client tương tác với server sử dụng các luồng đối tượng (ObjectOutputStream/ObjectInputStream) theo kịch bản dưới đây:

// Biết lớp TCP.Product gồm các thuộc tính (id int, name String, price double, int discount) và private static final long serialVersionUID = 20231107;

// a. Gửi đối tượng là một chuỗi gồm mã sinh viên và mã câu hỏi với định dạng "studentCode;qCode". Ví dụ: "B15DCCN999;1E08CA31"

// b. Nhận một đối tượng là thể hiện của lớp TCP.Product từ server.

// c. Tính toán giá trị giảm giá theo price theo nguyên tắc: Giá trị giảm giá (discount) bằng tổng các chữ số trong phần nguyên của giá sản phẩm (price). Thực hiện gán giá trị cho thuộc tính discount và gửi lên đối tượng nhận được lên server.

// d. Đóng kết nối và kết thúc chương trình.
import java.io.*;
import java.net.*;

public class fsjx1dQl_TCP_Object_Stream{
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        String IP = "203.162.10.109";
        int PORT = 2209;
        Socket socket = new Socket(IP,PORT);
        ObjectInputStream oip = new ObjectInputStream(socket.getInputStream());
        ObjectOutputStream oos = new ObjectOutputStream(socket.getOutputStream());
        String qCode = "fsjx1dQl";
        String mess = "B22DCCN194"+";"+qCode;
        oos.writeObject(mess);
        oos.flush();
        Object receivedObject = oip.readObject();
        TCP.Product product = (TCP.Product) receivedObject;
        int res = solve(product.getPrice());
        product.setDiscount(res);
        oos.writeObject(product);
        oos.flush();
        socket.close();
    }
    public static int solve(double price){
        int n = (int) price;
        int sum = 0; 
        while(n>0){
            sum = sum + n%10;
            n=n/10;
        }
        return sum;
    }
}