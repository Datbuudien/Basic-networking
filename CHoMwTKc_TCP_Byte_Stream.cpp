#include <iostream>
#include <string>
#include <sstream>
#include <vector>
#include <winsock2.h>   // Winsock
#include <ws2tcpip.h>   // inet_addr, etc.
#pragma comment(lib, "ws2_32.lib")

using namespace std;

int main() {
    const char* SERVER_IP = "203.162.10.109";
    const int SERVER_PORT = 2206;

    // 1. Khởi tạo Winsock
    WSADATA wsaData;
    if (WSAStartup(MAKEWORD(2, 2), &wsaData) != 0) {
        cerr << "WSAStartup failed.\n";
        return 1;
    }

    // 2. Tạo socket
    SOCKET sock = socket(AF_INET, SOCK_STREAM, 0);
    if (sock == INVALID_SOCKET) {
        cerr << "Socket error\n";
        WSACleanup();
        return 1;
    }

    // 3. Thiết lập địa chỉ server
    sockaddr_in serverAddr{};
    serverAddr.sin_family = AF_INET;
    serverAddr.sin_port = htons(SERVER_PORT);
    serverAddr.sin_addr.s_addr = inet_addr(SERVER_IP); 

    // 4. Kết nối tới server
    if (connect(sock, (sockaddr*)&serverAddr, sizeof(serverAddr)) == SOCKET_ERROR) {
        cerr << "Connect error\n";
        closesocket(sock);
        WSACleanup();
        return 1;
    }
    cout << "Đã kết nối tới server " << SERVER_IP << ":" << SERVER_PORT << endl;

    // 5. Gửi dữ liệu
    string studentCode = "B22DCCN194";
    string qCode = "CHoMwTKc";
    string initialMessage = studentCode + ";" + qCode + "\n";
    send(sock, initialMessage.c_str(), (int)initialMessage.size(), 0);

    // 6. Nhận dữ liệu
    char buffer[1024];
    memset(buffer, 0, sizeof(buffer));
    int bytesReceived = recv(sock, buffer, sizeof(buffer) - 1, 0);
    if (bytesReceived <= 0) {
        cerr << "Không nhận được dữ liệu từ server\n";
        closesocket(sock);
        WSACleanup();
        return 1;
    }
    string data(buffer);
    cout << "Nhận: " << data << endl;

    // 7. Tính tổng
    stringstream ss(data);
    string token;
    int sum = 0;
    while (getline(ss, token, '|')) {
        if (!token.empty()) sum += stoi(token);
    }
    cout << "Tổng = " << sum << endl;

    // 8. Gửi kết quả
    string result = to_string(sum) + "\n";
    send(sock, result.c_str(), (int)result.size(), 0);

    // 9. Đóng kết nối
    closesocket(sock);
    WSACleanup();
    cout << "Đã đóng kết nối.\n";

    return 0;
}
