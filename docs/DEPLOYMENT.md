# Qualia Deployment

## Validated platform

- Raspberry Pi 3 Model B+ Rev 1.3
- Debian 13 Trixie
- Linux ARM64
- OpenJDK 21.0.13.1
- Docker Engine 29.10.2
- Docker Compose 5.8.1
- Wayland desktop with XWayland

## Rendering compatibility investigation

December 28, 2026 — Project Mnemosyne.

The initial containerized Qualia deployment successfully
created a Swing window, but its contents remained grey.

The issue was reproduced using the same application
running natively and an independent minimal Swing and
Java2D rendering probe.

A native X11 application rendered successfully.

Disabling XRender and MIT-SHM did not resolve the problem.

The following environment variable resolved rendering
in both the Java2D probe and the containerized Qualia HMI:

    _JAVA_AWT_WM_NONREPARENTING=1

This result is consistent with AWT compatibility issues
in non-reparenting window managers. Applications launched
through SSH or Docker may not inherit the environment
of the graphical desktop session.

Reference:
https://github.com/raspberrypi-ui/labwc-latest/blob/master/docs/environment

No modifications to the original Qualia rendering
implementation were required.

## Build

    docker build -t qualia-hmi:dev .

## Launch on Raspberry Pi

Ensure that the graphical session is active and the
application image is available locally.

    ./deployment/launch-hmi.sh

The launcher creates a temporary Xauthority credential
and passes it to Docker Compose using a read-only mount.

The HMI runs as a non-root user with Linux capabilities
removed and privilege escalation restricted.

UDP port 5090 is published on the host loopback interface.

A host Java installation is not required for containerized
operation. Native Java was installed during troubleshooting.

## Pending work

- Automated host bootstrap
- Continuous integration and ARM64 image publishing
- Python OBD-II telemetry service
- Simulated telemetry service
- Automatic graphical-session startup
- Display scaling and repaint optimization
- Automated rendering diagnostics

## Verified container deployment milestone

December 28, 2026.

The Qualia HMI was successfully launched on a Raspberry
Pi 3 Model B+ using Docker Compose and OpenJDK 21.

A simulated UDP datagram containing "45 mph" was sent
to port 5090 on the Raspberry Pi. The dashboard visibly
updated to display 45 MPH.

This verifies the container build, graphical integration,
launcher, Compose networking, and MPH telemetry reception.

Physical OBD-II connectivity and RPM telemetry remain
pending validation.
