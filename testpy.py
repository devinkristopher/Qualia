import obd
import socket

# set up obd
connection = obd.OBD()
speed_cmd = obd.commands.SPEED
rpm_cmd = obd.commands.RPM

# set up socket
local_IP = "127.0.0.1"
local_port = 5090
buffer_size = 1024

# convert speed to mph and send via socket

while True:
    speed_response = connection.query(speed_cmd)
    rpm_response = connection.query(rpm_cmd)
    tx_msg = speed_response.value.to("mph")
    #tx_msg2 = rpm_response.value.to("rpm")
    tx_msg = str(tx_msg)
    #tx_msg2 = str(tx_msg2)
    tx_msg = tx_msg.encode()
    #tx_msg2 = tx_msg2.encode()
    udp_server_socket = socket.socket(family=socket.AF_INET, type=socket.SOCK_DGRAM)
    udp_server_socket.connect((local_IP, local_port))
    udp_server_socket.sendto(tx_msg, (local_IP, local_port))
    #udp_server_socket.sendto(tx_msg2, (local_IP, local_port))
