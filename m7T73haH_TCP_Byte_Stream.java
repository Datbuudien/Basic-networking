// [Mã câu hỏi (qCode): m7T73haH].  Một chương trình server hỗ trợ kết nối qua giao thức TCP tại cổng 2206 (hỗ trợ thời gian giao tiếp tối đa cho mỗi yêu cầu là 5s). Yêu cầu xây dựng chương trình client thực hiện kết nối tới server sử dụng luồng byte dữ liệu (InputStream/OutputStream) để trao đổi thông tin theo thứ tự:
// a. Gửi mã sinh viên và mã câu hỏi theo định dạng "studentCode;qCode".
// Ví dụ: "B16DCCN999;C89DAB45"
// b. Nhận dữ liệu từ server là một chuỗi các số nguyên được phân tách bởi ký tự ",".
// Ví dụ: "8,4,2,10,5,6,1,3"
// c. Tính tổng của tất cả các số nguyên tố trong chuỗi và gửi kết quả lên server.
// Ví dụ: Với dãy "8,4,2,10,5,6,1,3", các số nguyên tố là 2, 5, 3, tổng là 10. Gửi lên server chuỗi "10".
// d. Đóng kết nối và kết thúc chương trình.
import java.io.*;
import java.net.*;
public class m7T73haH_TCP_Byte_Stream {
    public static void main(String [] nagska) throws IOException{
        String SERVER_HOST = "203.162.10.109";
        int SERVER_PORT = 2206;
        String qCode = "m7T73haH";
        String message = "B22DCCN194"+";"+qCode;
        Socket socket = new Socket(SERVER_HOST,SERVER_PORT);
        InputStream ip = socket.getInputStream();
        OutputStream os = socket.getOutputStream();
        os.write(message.getBytes());
        os.flush();
        byte[] buffer = new byte[1024];
        int bytesRead = ip.read(buffer);
        long sum =0;
        if(bytesRead!= -1){
            String data = new String(buffer,0,bytesRead);
            String[] numbers = data.split(",");
            for (String number : numbers){
                if(isPrime(Integer.parseInt(number))){
                    sum += Integer.parseInt(number);
                }
            }
            os.write(String.valueOf(sum).getBytes());
            os.flush();
            socket.close();
        }
    }
    public static boolean isPrime(int number){
        if(number <=1) return false;
        for(int i=2;i<=Math.sqrt(number);i++){
            if(number %i==0) return false;
        }
        return true;
    }
}