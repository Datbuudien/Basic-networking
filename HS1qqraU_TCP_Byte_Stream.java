// [Mã câu hỏi (qCode): HS1qqraU].  Một chương trình server hỗ trợ kết nối qua giao thức TCP tại cổng 2206 (hỗ trợ thời gian giao tiếp tối đa cho mỗi yêu cầu là 5s). Yêu cầu xây dựng chương trình client thực hiện kết nối tới server sử dụng luồng byte dữ liệu (InputStream/OutputStream) để trao đổi thông tin theo thứ tự:
// a. Gửi mã sinh viên và mã câu hỏi theo định dạng "studentCode;qCode".
// Ví dụ: "B16DCCN999;D45EFA12"
// b. Nhận dữ liệu từ server là một chuỗi các số nguyên được phân tách bởi ký tự ",".
// Ví dụ: "10,5,15,20,25,30,35"
// c. Xác định hai số trong dãy có tổng gần nhất với gấp đôi giá trị trung bình của toàn bộ dãy. Gửi thông điệp lên server theo định dạng "num1,num2" (với num1 < num2)
// Ví dụ: Với dãy "10,5,15,20,25,30,35", gấp đôi giá trị trung bình là 40, hai số có tổng gần nhất là 15 và 25. Gửi lên server chuỗi "15,25".
// d. Đóng kết nối và kết thúc chương trình.


import java.io.*;
import java.net.*;
public class HS1qqraU_TCP_Byte_Stream{
    public static void main(String[] args) throws IOException {
        String IP = "203.162.10.109";
        int PORT = 2206;
        Socket socket = new Socket(IP,PORT); 
        InputStream ip = socket.getInputStream();
        OutputStream op = socket.getOutputStream();
        String mess = "B22DCCN194;HS1qqraU";
        op.write(mess.getBytes());
        op.flush();
        byte[] buffer = new byte[1024];
        int bytesRead = ip.read(buffer);
        if(bytesRead != -1){
            String data = new String(buffer,0,bytesRead);
            String [] numbers = data.split(",");
            int [] a = new int[numbers.length];
            long sum = 0;
            for(int i=0;i<numbers.length;i++){
                a[i]=Integer.parseInt(numbers[i]);
            }
            for (int i=0;i<numbers.length;i++){
                sum = sum +a[i];
            }
            int res =(int) (sum/numbers.length)*2;
            String temp = solve(a,res);
            op.write(temp.getBytes());
            op.flush();
        }    
        
        socket.close();     
    }
    public static String solve(int[] a, int avg ){
        int minDiff = Integer.MAX_VALUE;
        int min1=0;
        int min2=0;
        int n = a.length;
        for (int i=0;i<n-1;i++){
            for(int j=i+1;j<n;j++){
                int sum = a[i]+a[j];
                if(Math.abs(sum-avg)  < minDiff ){
                    minDiff = Math.abs(sum-avg);
                    min1=Math.min(a[i],a[j]);
                    min2=Math.max(a[i],a[j]);
                }
            }
        }
        return min1+","+min2;
    }
}