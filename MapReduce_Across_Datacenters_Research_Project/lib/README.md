# Legacy dependencies (not bundled)

The original Eclipse project referenced these external libraries from an absolute
Windows `Jarfiles` folder. They were used for the compile check, but are intentionally
not committed here. Obtain each from a trusted, license-compliant source and verify
checksums before use.

- Hadoop 0.18.0 core, examples, test, tools
- commons-cli 2.0-SNAPSHOT
- commons-codec 1.3
- commons-httpclient 3.0.1
- commons-logging 1.0.4 and commons-logging-api 1.0.4
- commons-net 1.4.1
- jcommon 1.0.14 and jfreechart 1.0.13
- jets3t 0.6.0, jetty 5.1.4, kfs 0.1.3
- log4j 1.2.13, slf4j-api 1.4.3, slf4j-log4j12 1.4.3
- mysql-connector-java 5.1.18, oro 2.0.8, rs2xml, servlet-api,
  xmlenc 0.52, junit 3.8.1, AbsoluteLayout

Do not expose database passwords, cluster credentials, or private endpoints in Git.
