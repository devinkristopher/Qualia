import obd
import socket

# set up obd
connection = obd.OBD()
speed_cmd = obd.commands.SPEED
speed_response = connection.query(speed_cmd)

# set up socket
local_IP = "127.0.0.1"
local_port = 4010
buffer_size = 1024

# convert speed to mph and send via socket
print(speed_response.value.to("mph"))
