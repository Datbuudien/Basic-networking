// [Mã câu hỏi (qCode): THxv2VIl].  Một chương trình máy chủ cho phép kết nối qua TCP tại cổng 2207 (hỗ trợ thời gian liên lạc tối đa cho mỗi yêu cầu là 5s), yêu cầu xây dựng chương trình (tạm gọi là client) thực hiện kết nối tới server tại cổng 2207, sử dụng luồng byte dữ liệu (DataInputStream/DataOutputStream) để trao đổi thông tin theo thứ tự: 
// a.	Gửi chuỗi là mã sinh viên và mã câu hỏi theo định dạng "studentCode;qCode". Ví dụ: "B15DCCN999;1D25ED92"
// b.	Nhận lần lượt hai số nguyên a và b từ server
// c.	Thực hiện tính toán tổng, tích và gửi lần lượt từng giá trị theo đúng thứ tự trên lên server
// d.	Đóng kết nối và kết thúc
import java.io.*;
import java.net.*;
public class THxv2VIl_TCP_Data_Stream {
    public static void main(String[] args) {
        String SERVER_HOST = "203.162.10.109";
        int SERVER_PORT = 2207;

        try (Socket socket = new Socket(SERVER_HOST, SERVER_PORT)) {
            DataInputStream dis = new DataInputStream(socket.getInputStream());
            DataOutputStream dos = new DataOutputStream(socket.getOutputStream());

            // 1. Gửi "studentCode;qCode"
            String studentCode = "B22DCCN194";
            String qCode = "THxv2VIl";
            dos.writeUTF(studentCode + ";" + qCode);
            dos.flush();

            // 2. Nhận hai số nguyên a, b
            int a = dis.readInt();
            int b = dis.readInt();
            System.out.println("Nhận từ server: a=" + a + ", b=" + b);

            // 3. Tính tổng và tích
            int sum = a + b;
            int product = a * b;

            // 4. Gửi kết quả
            dos.writeInt(sum);
            dos.writeInt(product);
            dos.flush();

            System.out.println("Đã gửi sum=" + sum + ", product=" + product);

            socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}