# Qualia: Project Status

Last updated: December 21, 2026

## Development Phase

Historical recovery and functional restoration.

Modernization has been deferred until Spring 2027.

## Repository Baselines

| Branch | Recovery baseline |
| --- | --- |
| main | 5dee341 |
| archive/mac-2023 | 13517a7 |
| archive/pi-2025 | 15bb178 |
| restoration | 9746951 |

Historical branches should remain unchanged.

## Verified Functionality

- Java HMI compilation using JDK 23 targeting Java 21.
- Compilation without external Java libraries.
- Native macOS application execution.
- UDP telemetry reception on port 5090.
- Simulated vehicle speed displayed at 45 MPH.
- Git bundle creation and checksum verification.
- Independent repository restoration from Git bundle.
- Successful Git object integrity verification.

## Known Issues

### Rendering

- High CPU consumption from Graphics2D repainting.
- Potentially unnecessary component creation during painting.
- RPM label clipping at certain dimensions.
- MPH label scaling at large dimensions.
- Rendering performance has not been benchmarked.

### Telemetry

- Manual sliders were intentionally disabled during
  historical Raspberry Pi deployment development.
- UDP packet parsing requires further review.
- RPM reception has not been independently verified.
- Historical latency during vehicle operation remains
  unresolved.
- Live vehicle integration has not been retested.

### Messaging

The Mac development snapshot contains an unfinished
notification subsystem.

Outstanding work includes:

- Message priority comparison.
- Queue consumption.
- Filesystem event processing.
- WatchService lifecycle management.
- Scheduled message delivery.
- Integration with BladeStack.

### Build and Deployment

- Maven configuration is incomplete.
- Reproducible build tooling is not yet established.
- Automated testing is not yet established.
- Docker deployment remains planned.
- Raspberry Pi compatibility requires retesting.

## Preserved Recovery Artifacts

Stored outside the canonical working repository:

- Original Raspberry Pi disk image.
- Raspberry Pi home directory archive.
- Original Eclipse project.
- Original Mac Git working tree.
- Original Raspberry Pi Git working tree.
- Visual Studio Code history and workspace metadata.
- Verified Git recovery bundle.

## Outstanding Recovery Tasks

- Inspect recovered MessagesDBTool.java snapshot.
- Inventory historical launch scripts and packaged builds.
- Confirm asset ownership and licensing.
- Complete publication review.
- Publish selected branches to GitHub.
- Refresh recovery bundle after documentation.
- Establish an independent off-device backup.

## Completion Criteria

Recovery is considered complete when the project is
consolidated, documented, recoverable and ready to
resume without repeating historical investigation.

Completing unfinished application features is outside
the scope of the recovery phase.
