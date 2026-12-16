FROM node:20-alpine AS deps
WORKDIR /app
COPY package*.json ./
RUN npm install --omit=dev
FROM node:20-alpine
WORKDIR /app
COPY --from=deps /app/node_modules node_modules
COPY src src
COPY docs docs
USER node
EXPOSE 3000
HEALTHCHECK CMD wget -qO- http://localhost:3000/health || exit 1
CMD ["node","src/index.js"]
