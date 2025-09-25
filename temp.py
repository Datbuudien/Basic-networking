import socket

SERVER_IP = "203.162.10.109"
SERVER_PORT = 2206

# 1. Tạo socket TCP
sock = socket.socket(socket.AF_INET, socket.SOCK_STREAM)

try:
    # 2. Kết nối tới server
    sock.connect((SERVER_IP, SERVER_PORT))
    print(f"Đã kết nối tới server {SERVER_IP}:{SERVER_PORT}")

    # 3. Gửi dữ liệu
    studentCode = "B22DCCN194"
    qCode = "CHoMwTKc"
    initialMessage = f"{studentCode};{qCode}\n"
    sock.sendall(initialMessage.encode())
    print(f"Gửi: {initialMessage.strip()}")

    # 4. Nhận dữ liệu
    data = sock.recv(1024).decode().strip()
    print(f"Nhận: {data}")

    # 5. Tính tổng
    numbers = data.split("|")
    total = sum(int(num) for num in numbers if num.strip().isdigit())
    print(f"Tổng = {total}")

    # 6. Gửi kết quả
    result = f"{total}\n"
    sock.sendall(result.encode())
    print(f"Gửi tổng: {result.strip()}")

finally:
    # 7. Đóng kết nối
    sock.close()
    print("Đã đóng kết nối.")
