import math
import os
import socket
import time

HOST = os.getenv("QUALIA_HOST", "hmi")
PORT = int(os.getenv("QUALIA_PORT", "5090"))
INTERVAL = 0.5

def main():
    start = time.monotonic()

    print(f"Simulated telemetry target: {HOST}:{PORT}", flush=True)

    with socket.socket(socket.AF_INET, socket.SOCK_DGRAM) as sock:
        while True:
            elapsed = time.monotonic() - start

            # Repeatable acceleration/deceleration cycle.
            phase = elapsed * 2 * math.pi / 30
            throttle = (1 - math.cos(phase)) / 2

            mph = round(65 * throttle)
            rpm = round(800 + 2500 * throttle)

            try:
                sock.sendto(f"{mph} mph".encode(), (HOST, PORT))
                sock.sendto(f"{rpm} rpm".encode(), (HOST, PORT))
            except OSError as exc:
                print(f"Telemetry delivery failed: {exc}", flush=True)

            time.sleep(INTERVAL)

if __name__ == "__main__":
    main()
