# Qualia: Development History

## Original Vision

Qualia began as an experimental Java HCI/HMI library
exploring the natural visual representation of data
structures using AWT, Swing and Graphics2D.

The project explored relationships between abstract
data models and graphical interface components.

Original components included:

- Blade and BladeStack: stacked information displays.
- GaugePanel: proportional radial instrumentation.
- HMIFillBar: scalar value visualization.
- HMILiveGraph: dynamic graph visualization.
- Sacramento: an Apple Watch-inspired clock.

## 2023 Development

Development expanded into an event-driven messaging
architecture featuring custom Message, MessageQueue
and BladeStackService classes.

Java PriorityQueue and NIO WatchService were used
to explore prioritized, filesystem-driven notifications.

The messaging subsystem remained an unfinished prototype.

The last original published Git commit was 5dee341,
dated April 2023.

## 2024-2025 Raspberry Pi Development

Qualia evolved into an experimental automotive HMI
running on Raspberry Pi hardware.

Python-OBD acquired vehicle telemetry through an
STN1110 interface and transmitted speed information
to the Java application over UDP port 5090.

Live vehicle speed was successfully displayed.
Rendering efficiency and telemetry latency remained
areas requiring further investigation.

## December 2026: Project Mnemosyne

Historical development artifacts were recovered from:

- The original GitHub repository.
- Local iCloud development directories.
- An earlier Eclipse project.
- Raspberry Pi SD card storage.
- Visual Studio Code local history.

The divergent development snapshots were preserved
as separate Git branches:

- main: original published history.
- archive/mac-2023: unpublished messaging development.
- archive/pi-2025: Raspberry Pi development.
- restoration: functional recovery baseline.

The restoration branch was successfully compiled
with Java 21 targeting and no external Java libraries.

Native macOS execution and simulated speed telemetry
at 45 MPH were verified.

A Git bundle was created, checksummed and independently
restored. Git integrity checks completed successfully.

## Spring 2027

The recovered project will serve as both a development
platform and a personalized computer science study aid.

Future work will emphasize understanding and extending
the original architecture, reproducible development,
performance measurement and intelligent HMI applications.
