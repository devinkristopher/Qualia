# Phosphor

Qualia's first named visual theme emulates a vacuum fluorescent display: warm-white
glyphs, a restrained mint halo, transparent backgrounds, no enclosing button shapes.

The eleven original glyphs are drawn procedurally with Java Graphics2D. They were
designed with AI assistance; no third-party icon files are used in their generation.
The visual concept was explored using a generated reference image; the production
glyphs are independently drawn geometric approximations, not crops of that image.

## Assets

The PNGs are located under `qualia/eve/hmi/metaphor/resources/img/phosphor/{40,80,256}/`.
The current Swing application uses the 40-pixel exports. Eight icons are used by
navigation controls; CPU, USB and information are available for future use.

Core: #F8FAEF. Halo: #62DA9B with variable alpha.

## Reproduce

From the repository root using JDK 21 or newer:

```sh
java -Djava.awt.headless=true tools/phosphor/GeneratePhosphor.java \
    qualia/eve/hmi/metaphor/resources/img/phosphor
```

For the restored application's documented launch, run from the inner `qualia`
directory. The icon paths resolve relative to that working directory. A
classpath-based resource loader and runtime theme switching are future work.

Historical archives retain the old assets; their ownership and redistribution
status remain unresolved. Replacement in the active tree does not remove
the old assets from Git history.
