# Qualia: Development Roadmap

## Phase 0: Recovery and Consolidation

- Preserve historical development snapshots.
- Establish an authoritative working repository.
- Restore basic application functionality.
- Document architecture and development history.
- Verify backups and repository integrity.

## Phase 1: Reorientation and Study

- Revisit original Java implementations.
- Review data structures and object-oriented design.
- Revisit Graphics2D mathematics and geometry.
- Study concurrency and event-driven programming.
- Understand existing code before replacing it.
- Use AI assistance primarily for explanation,
  debugging, hints and code review.

## Phase 2: Development Infrastructure

- Establish a reproducible Java build.
- Organize source files and dependencies.
- Introduce automated testing.
- Implement simulated telemetry.
- Establish GitHub Actions CI.

## Phase 3: HMI Modernization

- Profile rendering performance.
- Reduce unnecessary repainting and allocations.
- Improve responsive component scaling.
- Create an interactive component gallery.
- Support manual, simulated and live telemetry modes.
- Preserve the original visual design where practical.

## Phase 4: Messaging Infrastructure

- Reconcile the archived Mac messaging implementation.
- Complete priority-based message ordering.
- Implement message consumption and scheduling.
- Complete filesystem event processing.
- Integrate notifications with BladeStack.
- Evaluate thread safety and service lifecycle.

## Phase 5: Automotive Integration

- Improve Python-OBD telemetry acquisition.
- Measure end-to-end telemetry latency.
- Improve UDP serialization and reception.
- Record and replay telemetry for repeatable testing.
- Establish containerized Raspberry Pi deployment.
- Evaluate a dedicated Raspberry Pi system image.

## Phase 6: Intelligent HMI

- Infer transmission gear from vehicle telemetry.
- Explore shift-point prediction.
- Investigate vehicle telemetry anomaly detection.
- Integrate model-generated informational messages
  with the notification subsystem.
- Evaluate model accuracy and runtime performance.

Machine learning features will remain informational
and will not control vehicle systems.

## Development Principles

- Preserve historical branches.
- Understand before refactoring.
- Measure before optimizing.
- Separate reusable components from applications.
- Favor reproducible experiments.
- Maintain documentation alongside implementation.
- Use AI to strengthen developer understanding,
  not merely to maximize code generation.

## Scheduling

Spring 2027 is the intended development restart.

The phases describe a proposed progression rather
than fixed deadlines or academic commitments.
