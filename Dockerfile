FROM debian:trixie-slim AS build

RUN apt-get update && \
    apt-get install -y --no-install-recommends \
        openjdk-21-jdk-headless && \
    rm -rf /var/lib/apt/lists/*

WORKDIR /src

COPY qualia/eve/hmi/metaphor/*.java ./

RUN mkdir -p /build/classes && \
    javac --release 21 -d /build/classes *.java

FROM debian:trixie-slim AS runtime

RUN apt-get update && \
    apt-get install -y --no-install-recommends \
        openjdk-21-jre \
        fonts-dejavu-core && \
    rm -rf /var/lib/apt/lists/*

WORKDIR /app/qualia

COPY --from=build /build/classes /app/classes

COPY qualia/eve/hmi/metaphor/resources \
     eve/hmi/metaphor/resources

EXPOSE 5090/udp

ENTRYPOINT ["java", "-cp", "/app/classes", "eve.hmi.metaphor.Main"]
