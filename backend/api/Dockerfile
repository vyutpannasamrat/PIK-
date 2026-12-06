FROM node:24-alpine
WORKDIR /app
COPY package.json ./
COPY src ./src
RUN addgroup -S pik && adduser -S pik -G pik
USER pik
EXPOSE 8080
HEALTHCHECK --interval=30s --timeout=5s --start-period=5s CMD wget -qO- http://127.0.0.1:8080/api/v1/health || exit 1
CMD ["node", "src/server.mjs"]
