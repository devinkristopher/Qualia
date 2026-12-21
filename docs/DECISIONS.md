# Qualia: Architecture Decision Record

## ADR-001: Preserve Divergent Development History

Date: December 21, 2026
Status: Accepted

Decision:
Preserve the Mac and Raspberry Pi development
snapshots as separate archival branches.

Rationale:
The snapshots represent different architectural
directions rather than successive complete versions.

Consequences:
Historical implementations remain accessible.
Reconciliation can occur without destroying provenance.

## ADR-002: Use Raspberry Pi Snapshot for Restoration

Date: December 21, 2026
Status: Accepted

Decision:
Base the restoration branch on archive/pi-2025.

Rationale:
This snapshot contains the most recent recovered
automotive integration and telemetry implementation.

Consequences:
The Mac messaging architecture remains available
for selective integration during future development.

## ADR-003: Remove Unused Java Dependencies

Date: December 21, 2026
Status: Accepted

Decision:
Remove the unused Jython import and unfinished
duplicate gauge implementation from restoration.

Rationale:
Neither is required for the restored Java HMI.

Consequences:
The HMI compiles without external Java libraries.
Original implementations remain in archival storage.

## ADR-004: Separate Telemetry and Presentation

Date: December 21, 2026
Status: Retained historical design

Decision:
Retain Python-OBD for telemetry acquisition and
Java for graphical presentation.

Rationale:
The original UDP integration provides a working
baseline and separates acquisition from rendering.

Consequences:
Both subsystems can be tested and optimized
independently.

The transport and serialization mechanisms may
be reconsidered after performance measurement.

## ADR-005: Preserve Qualia as a General HMI Library

Date: December 21, 2026
Status: Accepted

Decision:
Treat automotive instrumentation as an application
of Qualia rather than its exclusive purpose.

Rationale:
The original project explored graphical
representations of data structures and information.

Consequences:
Reusable HMI components should remain independent
of vehicle-specific integrations where practical.

## ADR-006: Separate Recovery from Modernization

Date: December 21, 2026
Status: Accepted

Decision:
Complete recovery and consolidation before
substantial feature development.

Rationale:
Project Mnemosyne prepares existing projects
for renewed development in Spring 2027.

Consequences:
Known defects and unfinished features are documented
rather than immediately resolved.

## ADR-007: Preserve Developer Learning

Date: December 21, 2026
Status: Accepted

Decision:
Use recovered source code as a personalized
computer science study resource.

Rationale:
Revisiting personally authored implementations
provides context for relearning technical concepts.

Consequences:
AI assistance should support comprehension,
active recall, debugging and deliberate practice.
Wholesale replacement of historical implementations
is discouraged without a demonstrated need.
