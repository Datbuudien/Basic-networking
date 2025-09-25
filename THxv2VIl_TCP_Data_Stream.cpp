#include <iostream>
#include <string>
#include <winsock2.h>
#include <ws2tcpip.h>
#pragma comment(lib, "ws2_32.lib")

using namespace std;

// Gửi writeUTF (giống Java DataOutputStream.writeUTF)
void writeUTF(SOCKET sock, const string &msg) {
    // độ dài UTF-8 (Java dùng unsigned short)
    uint16_t len = htons((uint16_t)msg.size());
    send(sock, (char*)&len, 2, 0);
    send(sock, msg.c_str(), (int)msg.size(), 0);
}

// Đọc UTF (Java DataInputStream.readUTF)
string readUTF(SOCKET sock) {
    uint16_t len;
    recv(sock, (char*)&len, 2, MSG_WAITALL);
    len = ntohs(len);

    string msg(len, '\0');
    recv(sock, &msg[0], len, MSG_WAITALL);
    return msg;
}

// Gửi số int kiểu Java (big-endian)
void writeInt(SOCKET sock, int value) {
    uint32_t netVal = htonl(value);
    send(sock, (char*)&netVal, 4, 0);
}

// Đọc số int kiểu Java (big-endian)
int readInt(SOCKET sock) {
    uint32_t netVal;
    recv(sock, (char*)&netVal, 4, MSG_WAITALL);
    return ntohl(netVal);
}

int main() {
    const char* SERVER_IP = "203.162.10.109";
    const int SERVER_PORT = 2207;

    // Khởi tạo Winsock
    WSADATA wsaData;
    if (WSAStartup(MAKEWORD(2, 2), &wsaData) != 0) {
        cerr << "WSAStartup failed\n";
        return 1;
    }

    SOCKET sock = socket(AF_INET, SOCK_STREAM, 0);
    if (sock == INVALID_SOCKET) {
        cerr << "Socket creation failed\n";
        WSACleanup();
        return 1;
    }

    sockaddr_in serverAddr{};
    serverAddr.sin_family = AF_INET;
    serverAddr.sin_port = htons(SERVER_PORT);
    serverAddr.sin_addr.s_addr = inet_addr(SERVER_IP);

    if (connect(sock, (sockaddr*)&serverAddr, sizeof(serverAddr)) == SOCKET_ERROR) {
        cerr << "Connection failed\n";
        closesocket(sock);
        WSACleanup();
        return 1;
    }

    // 1. Gửi "studentCode;qCode"
    string studentCode = "B22DCCN194";
    string qCode = "THxv2VIl";
    string message = studentCode + ";" + qCode;
    writeUTF(sock, message);

    // 2. Nhận hai số nguyên
    int a = readInt(sock);
    int b = readInt(sock);
    cout << "Nhận từ server: a=" << a << ", b=" << b << endl;

    // 3. Tính toán
    int sum = a + b;
    int product = a * b;

    // 4. Gửi kết quả
    writeInt(sock, sum);
    writeInt(sock, product);
    cout << "Đã gửi sum=" << sum << ", product=" << product << endl;

    closesocket(sock);
    WSACleanup();
    return 0;
}
