# Qualia
An open-source Java UI library featuring HCI/HMI elements and tools. Written in Java, it is primarily based on the existing AWT and Swing libraries.

# Elements

# GaugePanel
The GaugePanel is a radial gauge that offers a classic needle, a corresponding outer fill level, corresponding digital value off-gauge, and a secondary digital value on the top center of the gauge.  It offers a redline zone that is always visible from the fill line.  One example of this usage is on modern vehicles where the instrument cluster shows the speedometer and the tachometer on the same display unit.
The GaugePanel is designed to accomodate and adapt to any parent that can contain a JPanel.  Because the GaugePanel is drawn in ratios and proportions, it will automatically resize and scale with its parent container.

# Known Issues:
- General: CPU consumption due to repainting with Graphics2D.
- GaugePanel: RPM label may cut off part of the 'M' depending on the parent container the JPanel is in.
- GaugePanel: The MPH value does not scale properly at extremely large sizes (again, likely a parent container resizing issue).

## Project Restoration

In December 2026, Qualia was recovered through
Project Mnemosyne in preparation for renewed
development in Spring 2027.

Qualia explores natural graphical representations
of data structures and information using Java AWT,
Swing and Graphics2D.

The automotive dashboard represents one application
of this broader HCI/HMI library.

### Historical Development Branches

| Branch | Purpose |
| --- | --- |
| main | Original published development history |
| archive/mac-2023 | Historical messaging architecture |
| archive/pi-2025 | Historical automotive integration |
| restoration | Functional recovery baseline |

### Quick Start

Requirements:

- JDK 21 or newer
- Graphical desktop environment
- Python 3 for simulated telemetry

From the repository root:

```sh
BUILD_DIR=$(mktemp -d /tmp/qualia-build.XXXXXX)

javac --release 21 \
    -d "$BUILD_DIR" \
    qualia/eve/hmi/metaphor/*.java

cd qualia
java -cp "$BUILD_DIR" eve.hmi.metaphor.Main
```

The restored Java HMI does not require external
Java libraries. Compilation was verified using
JDK 23 targeting Java 21.

### Simulated Telemetry

With the Java application running, execute the
following in a separate terminal:

```sh
python3 - <<'PY'
import socket

with socket.socket(socket.AF_INET, socket.SOCK_DGRAM) as sock:
    sock.sendto(b"45.0 mph", ("127.0.0.1", 5090))
PY
```

The speedometer should display 45 MPH.

Manual speed and RPM sliders are intentionally
disabled in the recovered automotive implementation.

### Documentation

- [Development History](docs/HISTORY.md)
- [Architecture](docs/ARCHITECTURE.md)
- [Project Status](docs/STATUS.md)
- [Development Roadmap](docs/ROADMAP.md)
- [Architecture Decisions](docs/DECISIONS.md)
- [AI Collaboration Guidelines](AGENTS.md)

### Current Development Status

Historical source recovery and basic functional
restoration have been completed.

Further development will focus on programming
fluency, reproducible builds, rendering performance,
messaging infrastructure and intelligent HMI
applications.

## Source Provenance

This repository contains the restored development snapshot
of Qualia. The original development history and archival
branches are preserved separately.

The Phosphor icon theme uses original, procedurally generated
Graphics2D assets.
