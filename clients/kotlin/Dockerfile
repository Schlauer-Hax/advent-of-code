FROM gradle:9-jdk21 AS build
ARG TARGETARCH
WORKDIR /app
COPY . .
RUN gradle "linkReleaseExecutableLinux$([ "$TARGETARCH" = arm64 ] && echo Arm64 || echo X64)" --no-daemon \
    && cp build/bin/linux*/releaseExecutable/aoc-kotlin.kexe /aoc-kotlin

FROM debian:stable-slim
COPY --from=build /aoc-kotlin /aoc-kotlin
CMD ["/aoc-kotlin"]
