# Qualia: Architecture

## Design Philosophy

Qualia explores the natural graphical representation
of abstract data structures and information.

Rather than relying exclusively on existing widgets,
Qualia implements custom interface components using
Java AWT, Swing and Graphics2D.

Components are designed around proportional geometry
and adaptable layouts.

## Presentation Components

| Component | Responsibility |
| --- | --- |
| Display | Base display abstraction |
| Blade | Individual information component |
| BladeStack | Stacked information presentation |
| GaugePanel | Radial instrumentation |
| HMIFillBar | Proportional scalar visualization |
| HMILiveGraph | Dynamic data visualization |
| Sacramento | Apple Watch-inspired clock |

## Messaging Architecture

Preserved in archive/mac-2023.

The intended notification pipeline is:

    External application or service
                |
          JSON message file
                |
          NIO WatchService
                |
           Message model
                |
           PriorityQueue
                |
         BladeStackService
                |
            BladeStack

This architecture separates information acquisition,
message ordering and graphical presentation.

The implementation remains an unfinished prototype
and has not been integrated into restoration.

## Automotive Architecture

Preserved in archive/pi-2025 and restoration.

    Vehicle ECU
        |
      OBD-II
        |
    STN1110 USB interface
        |
    Python-OBD
        |
    UDP localhost:5090
        |
    Java telemetry receiver
        |
    GaugePanel

Python handles vehicle telemetry acquisition.
Java handles graphical presentation.

The restored Java HMI compiles without external
Java dependencies.

## Computer Science Concepts

- Object-oriented programming and inheritance
- Lists, stacks, queues and priority ordering
- Event-driven programming
- Concurrent execution
- Interprocess communication
- Network sockets and serialization
- Trigonometry and coordinate transformations
- Graphics rendering and proportional geometry
- Performance profiling and optimization

## Architectural Boundaries

The automotive dashboard is one application of Qualia,
not the entirety of the library.

Future development should preserve the distinction
between reusable HMI components, information services
and application-specific integrations.

Machine learning integrations are planned extensions,
not dependencies of the original architecture.
