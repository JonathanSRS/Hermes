1. Gerar o Jar: Em cada projeto
./gradlew clean bootJar

2. Criar Imagem
docker build -t hermes:1.0 .
docker build -t consumer-hermes:1.0 .

3. Executar docker compose
docker compose up -d