# MapReduce Across Datacenters — archival research project

## What this project appears to implement

This is a legacy Java Swing + Hadoop MapReduce prototype for running a workload across
three data-center configurations and comparing reported execution times. The source
contains a slot-allocation workflow (map/reduce slot counts and borrowing), HDFS input
loading, MapReduce jobs, and a Swing evaluation screen that plots execution times.

The main source package is `cloudmapreduce`.

## Main flow (inferred from the source)

1. `start.java` — application entry / input selection UI.
2. `LoadHDFS2.java` — uploads the selected workload/input into HDFS.
3. `SlotAllocation.java` — assigns map and reduce slot counts and persists them in
   `slots.txt`.
4. `Slotchecking.java` — checks requested map slots (`jobslots.txt`) and attempts
   to borrow capacity from reduce slots.
5. `MappingProcess.java`, `MapJob.java`, `MapAndReduceJob.java`, and the
   `WordCount*.java` classes — prepare and execute MapReduce work.
6. `Frame6.java` — exposes three data-center run actions and records execution times.
7. `Eval.java` — displays an execution-time comparison chart.

This is a source-based interpretation, not a verified end-to-end runtime trace.
The old project contains hard-coded HDFS paths and environment-specific assumptions.

## Repository layout

- `src/cloudmapreduce/` — Java application and MapReduce classes.
- `src/dataset/` — census input, preprocessed sample, and field notes.
- `Map1.txt` ... `Map5.txt` — sample workload/data-center inputs from the original project.
- `slots.txt`, `jobslots.txt` — sample slot configuration and requested slot count.

## Build status

The Java sources were compiled successfully with `javac 21` against the legacy JAR
dependencies supplied in the original upload. Those JARs are deliberately not bundled
here: several are very old, have licensing/security implications, and should not be
blindly committed to a public repository. This does **not** establish that the system
runs end-to-end: a compatible Hadoop 0.18 cluster/HDFS setup and correct configuration
are still required.

See `docs/BUILD_AND_LIMITATIONS.md` and `lib/README.md`.

## Academic use

This can be a useful archival project for a master's portfolio if you present it
accurately as a legacy prototype and explain the architecture, scheduling idea,
evaluation method, limitations, and what you personally implemented. Do not claim
production readiness, a real multi-cloud deployment, or performance improvements
unless you can reproduce and document the measurements.

Before making the repository public, review dataset provenance, remove credentials
and private hostnames, and confirm you have rights to redistribute the source and
data. The provided sample appears to contain census-style population data; document
its original source and license before publishing it.

## Suggested next steps

1. Confirm which of the duplicate variants in the uploaded Eclipse workspaces is the
   authoritative final version.
2. Recover the original paper/report or project specification and map each claim to code.
3. Replace hard-coded paths and add a reproducible local/simulated test harness.
4. Add architecture diagrams, experiment methodology, raw results, and limitations.
5. Modernize Hadoop integration separately rather than silently rewriting the original.
