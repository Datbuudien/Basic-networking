import java.io.*;
import java.net.*;
import java.util.Arrays;
public class Client {
    private static int SERVER_POST = 2206;
    private static String SERVER_HOST = "203.162.10.109";
  
    public static void main(String[] args) throws IOException {
      Socket socket = new Socket(SERVER_HOST,SERVER_POST);
      InputStream ip = socket.getInputStream();
      OutputStream os = socket.getOutputStream();
  
      String qCode = "CHoMwTKc";
      String message = "B22DCCN194"+";" +qCode;
  
      os.write(message.getBytes());
      os.flush();
  
      byte[] buffer = new byte[1024];
      int bytesRead = ip.read(buffer);
      if(bytesRead!=-1) {
        String data = new String(buffer,0,bytesRead);
       System.out.println("Đã nhận dữ liệu từ server");
        String result = String.valueOf(process(data));
        os.write(result.getBytes());
        os.flush();
        System.out.println("Xử lý xong: "+result);
      }
  
      socket.close();
  
  
    }
  
    public static int process(String data){
      String[] arr = data.split("\\|");
      return Arrays.stream(arr).mapToInt(Integer::parseInt).sum();
    }
  
  }