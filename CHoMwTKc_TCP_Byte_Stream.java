/*[Mã câu hỏi (qCode): CHoMwTKc].  Một chương trình server hỗ trợ kết nối qua giao thức TCP tại cổng 2206 (hỗ trợ thời gian giao tiếp tối đa cho mỗi yêu cầu là 5s). 
Yêu cầu xây dựng chương trình client thực hiện kết nối tới server trên sử dụng luồng byte dữ liệu (InputStream/OutputStream) để trao đổi thông tin theo thứ tự: 
a.	Gửi mã sinh viên và mã câu hỏi theo định dạng "studentCode;qCode". Ví dụ: "B16DCCN999;C64967DD"
b.	Nhận dữ liệu từ server là một chuỗi gồm các giá trị nguyên được phân tách với nhau bằng  "|"
Ex: 2|5|9|11
c.	Thực hiện tìm giá trị tổng của các số nguyên trong chuỗi và gửi lên server
Ex: 27
d.	Đóng kết nối và kết thúc */
import java.io.*;
import java.net.*;
public class CHoMwTKc_TCP_Byte_Stream {
    private static final String SERVER_HOST = "203.162.10.109"; // thay bằng Config.SERVER_HOST nếu bạn có sẵn
    private static final int SERVER_PORT = 2206;

    public static void main(String[] args) throws IOException {
        Socket socket = new Socket(SERVER_HOST,SERVER_PORT);
        InputStream ip = socket.getInputStream();
        OutputStream os = socket.getOutputStream();
        String qCode = "CHoMwTKc";
        String message = "B22DCCN194"+";"+qCode;
        os.write(message.getBytes());
        os.flush();
        byte[] buffer = new byte[1024];
        int bytesRead = ip.read(buffer);
        if(bytesRead!=-1){
            String data = new String(buffer,0,bytesRead);
            String[] numbers = data.split("\\|");
            int sum = 0;
            for (String number : numbers){
                sum = sum + Integer.parseInt(number);
            }
            os.write(String.valueOf(sum).getBytes());
            os.flush();
        }
        socket.close();
    }
        
}