
import java.io.*;
import java.net.*;

// [Mã câu hỏi (qCode): cgH9e51l].  Một chương trình server cho phép kết nối qua giao thức TCP tại cổng 2209 (hỗ trợ thời gian giao tiếp tối đa cho mỗi yêu cầu là 5 giây). Yêu cầu là xây dựng một chương trình client tương tác với server sử dụng các luồng đối tượng (ObjectOutputStream/ObjectInputStream) để gửi/nhận và chuẩn hóa thông tin địa chỉ của khách hàng.
// Biết rằng lớp TCP.Address có các thuộc tính (id int, code String, addressLine String, city String, postalCode String) và trường dữ liệu private static final long serialVersionUID = 20180801L.
// a. Gửi đối tượng là một chuỗi gồm mã sinh viên và mã câu hỏi với định dạng "studentCode;qCode". Ví dụ: "B15DCCN999;A1B2C3D4"
// b. Nhận một đối tượng là thể hiện của lớp TCP.Address từ server. Thực hiện chuẩn hóa thông tin addressLine bằng cách:
// •	Chuẩn hóa addressLine: Viết hoa chữ cái đầu mỗi từ, in thường các chữ còn lại, loại bỏ ký tự đặc biệt và khoảng trắng thừa (ví dụ: "123 nguyen!!! van cu" → "123 Nguyen Van Cu") 
// •	Chuẩn hóa postalCode: Chỉ giữ lại số và ký tự "-" ví dụ: "123-456"
// c. Gửi đối tượng đã được chuẩn hóa thông tin địa chỉ lên server.
// d. Đóng kết nối và kết thúc chương trình.
public class cgH9e51l_TCP_Object_Stream{
    public static void main(String[] args) throws IOException,ClassNotFoundException {
        String IP = "203.162.10.109";
        int PORT = 2209;
        Socket socket = new Socket(IP,PORT);
        ObjectInputStream ois = new ObjectInputStream(socket.getInputStream());
        ObjectOutputStream oos = new ObjectOutputStream(socket.getOutputStream());
        String mess = "B22DCCN194;cgH9e51l";
        oos.writeObject(mess);
        oos.flush();
        Object ro = ois.readObject();
        Address address = (Address) ro;
        String clean = address.addressLine.replaceAll("[^a-zA-Z0-9\\s]", "")  ;
        clean = clean.replaceAll("\\s+","").trim();
        String []words = clean.split("\\s+");
        StringBuilder res = new StringBuilder();
        for (int i=0;i<words.length;i++){
            if(!words[i].isEmpty()){
                if(i>0) res.append(" ");
                res.append(words[i].substring(0, 1).toUpperCase())
                  .append(words[i].substring(1).toLowerCase());
            }
        }
        address.addressLine = res.toString();
        
    }
}