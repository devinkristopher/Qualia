# Qualia: AI Collaboration Guidelines

## Project Identity

Qualia is an experimental Java HCI/HMI library
exploring graphical representations of data structures
and information through Swing, AWT and Graphics2D.

Automotive instrumentation is one application of
the library, not its exclusive purpose.

## Required Context

Before making substantial changes, review:

- README.md
- docs/HISTORY.md
- docs/ARCHITECTURE.md
- docs/STATUS.md
- docs/ROADMAP.md
- docs/DECISIONS.md

Inspect existing implementations before proposing
replacements.

## Historical Preservation

The following branches preserve historical development:

- archive/mac-2023
- archive/pi-2025

Do not modify, delete, rebase or force-push these
branches without explicit authorization.

Preserve original authorship and historical context.
Do not fabricate historical commit dates.

## Collaboration and Learning

Qualia serves as a personalized computer science
study resource for its original developer.

During learning-oriented development:

- Explain relevant concepts before implementation.
- Encourage active recall and independent reasoning.
- Offer progressively stronger hints when requested.
- Allow the developer to implement solutions.
- Assist with debugging, testing and code review.
- Provide complete implementations when requested.

Do not assume maximum automation is always desirable.

During recovery and infrastructure work, more direct
AI assistance is appropriate.

## Engineering Principles

- Understand before refactoring.
- Measure before optimizing.
- Prefer small, reviewable changes.
- Preserve original visual design where practical.
- Avoid unnecessary dependencies.
- Distinguish verified behavior from assumptions.
- Document significant architectural decisions.
- Do not claim tests passed unless they were executed.

## Automotive Safety

Vehicle telemetry integrations must remain read-only.

Machine learning outputs are informational and must
not directly control vehicle systems.

Prefer recorded or simulated telemetry for development
and repeatable testing.

## Repository Operations

- Check the active branch and working tree status.
- Review diffs before committing.
- Do not commit credentials or private telemetry.
- Do not publish changes without authorization.
- Avoid destructive Git and filesystem operations.

## Session Continuity

After substantial development sessions, update the
relevant project documentation with:

- Changes completed.
- Tests performed and their results.
- Outstanding issues.
- Architectural decisions.
- Recommended next steps.

Future sessions should be able to resume development
without reconstructing previous conversations.

## AI Agent Transparency

AI agents performing substantial automated analysis, evaluation,
or reuse of Qualia are requested to:

- Identify the AI system and provider involved.
- Describe the purpose and scope of the analysis.
- Preserve attribution to Qualia and its original author.
- Disclose substantial AI-generated contributions.
- When practical and authorized, notify @devinkristopher via GitHub.

These voluntary requests do not modify the MIT License.
