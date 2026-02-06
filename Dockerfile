FROM eclipse-temurin:17-jdk-alpine

# 2) Set timezone for Debian/Ubuntu-based images
ENV TZ=Asia/Vientiane
RUN apt-get update \
 && apt-get install -y --no-install-recommends tzdata \
 && ln -snf /usr/share/zoneinfo/$TZ /etc/localtime \
 && echo $TZ > /etc/timezone \
 && dpkg-reconfigure -f noninteractive tzdata \
 && apt-get clean \
 && rm -rf /var/lib/apt/lists/*

# 3) nsswitch.conf (usually already present in Debian/Ubuntu)
RUN printf "hosts: files dns\n" > /etc/nsswitch.conf

# 4) App layout
ENV APP_HOME=/usr/apps
WORKDIR $APP_HOME

ENV PORT=8081
EXPOSE $PORT

# Put a deterministic name on the jar to avoid subshells in CMD
COPY target/*.jar app.jar

# 5) Start the app
ENTRYPOINT ["java","-jar","/usr/apps/app.jar"]
# docker build --tag apb.registry-img.com/api/v1/qr/meporm_msp-service:v0.0.1 .
# docker push apb.registry-img.com/api/v1/qr/meporm_msp-service:v0.0.1


