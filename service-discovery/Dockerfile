# syntax=docker/dockerfile:experimental
ARG PROJECT=service-discovery

FROM eclipse-temurin:21-jdk AS build

ARG PROJECT

WORKDIR /workspace/app

COPY . .

RUN --mount=type=cache,target=/root/.gradle ./gradlew ${PROJECT}:build -x test

RUN mkdir -p ${PROJECT}/build/dependency && (cd ${PROJECT}/build/dependency; jar -xf ../libs/*.jar)

FROM eclipse-temurin:21-jre-alpine AS runtime

ARG PROJECT

ARG DEPENDENCY=/workspace/app/${PROJECT}/build/dependency

RUN addgroup -S nonroot && adduser -S nonroot -G nonroot

VOLUME /tmp

COPY --from=build ${DEPENDENCY}/BOOT-INF/lib /app/lib

COPY --from=build ${DEPENDENCY}/META-INF /app/META-INF

COPY --from=build ${DEPENDENCY}/BOOT-INF/classes /app

USER nonroot

ENTRYPOINT ["java","-cp","app:app/lib/*","com.challenge.service_discovery.ServiceDiscoveryApplication"]