import obd
import socket

# set up obd
#connection = obd.OBD()
#speed_cmd = obd.commands.SPEED
#speed_response = connection.query(speed_cmd)

# set up socket
local_IP = "127.0.0.1"
local_port = 4010
buffer_size = 1024

# convert speed to mph and send via socket
#print(speed_response.value.to("mph"))

udp_server_socket = socket.socket(family=socket.AF_INET, type=socket.SOCK_DGRAM)
udp_server_socket.bind((local_IP, local_port))

#udp_server_socket.sendto(tx_msg, (local_IP, local_port))

while True:
    data, addr = udp_server_socket.recvfrom(1024)
    print("testpy2 received message: %s" % data)
