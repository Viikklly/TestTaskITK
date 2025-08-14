# Используем официальный образ OpenJDK 17 на Alpine (легкий и оптимальный для продакшена)
FROM openjdk:17-jdk-alpine

# Устанавливаем рабочую директорию внутри контейнера
WORKDIR /app

# Копируем jar-файл приложения в контейнер
COPY target/testTaskITK-0.0.1-SNAPSHOT.jar app.jar

# Проброс порта (тот что у вас в приложении)
EXPOSE 8080

# Команда запуска Spring Boot приложения
ENTRYPOINT ["java", "-jar", "app.jar"]
