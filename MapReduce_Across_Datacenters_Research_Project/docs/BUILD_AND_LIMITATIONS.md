# Build and limitations

## Compile check performed

All Java files in `src/cloudmapreduce/` compiled successfully with OpenJDK 21 using
the legacy dependency JARs from the supplied `Source code.zip` archive. The compiler
reported deprecation and unchecked-operation notes, but no compile errors.

This was a compile-only check. No Hadoop cluster was started, no HDFS job was run,
and no data-center execution-time result was reproduced.

## Legacy dependencies

The Eclipse `.classpath` in the original archive used absolute Windows paths such as
`D:/Nithya/.../Jarfiles/...`, so it cannot work on another machine without repair.
It referenced Hadoop 0.18.0 and old supporting libraries including Log4j 1.2.13,
JFreeChart 1.0.13, Jetty 5.1.4, Commons libraries, and MySQL Connector/J 5.1.18.

The binaries are not included in this curated source archive. See `lib/README.md`.

## Runtime requirements to investigate

- Hadoop 0.18.0-compatible Java runtime and cluster configuration.
- HDFS reachable from the machine running the application.
- Correct input/output paths and permissions.
- Any database service/configuration used by the original code.
- The original environment's three data-center endpoints or a documented simulation.

Do not assume current Hadoop releases are source- or binary-compatible with Hadoop 0.18.

## Technical limitations visible in the source

- Legacy `org.apache.hadoop.mapred` (old MapReduce API).
- Swing GUI tightly coupled to processing and file operations.
- Hard-coded HDFS paths under `/hadoop/mapred/system/`.
- Local working-directory files (`slots.txt`, `jobslots.txt`) used as state.
- Random slot initialization and simple map/reduce slot borrowing.
- Data-center runs and timing are triggered from GUI actions.
- Some classes are duplicated/near-duplicated (`WordCount`, `WordCount1`,
  `WordCount2`); determine whether these represent experiments or copy variants.
- Timing and evaluation need a controlled, repeatable methodology before publication.

## Recommended master's-project framing

Describe it as an early distributed scheduling / MapReduce resource-allocation
prototype. A strong academic presentation should include:
- problem statement and scheduling objective;
- architecture and control/data flow;
- slot allocation and borrowing policy;
- workload and dataset provenance;
- experimental setup and baselines;
- repeated measurements, variance, and statistical treatment;
- limitations and a clear distinction between implemented behavior and proposed work.
