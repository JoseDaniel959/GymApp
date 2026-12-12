# GymApp

GymApp es un proyecto de que gestiona usarios de tipo aprediz, entrenador y datos asociados a los entrenamientos.
Este es una aplicación de solo Spring Framework construida con el gestor de dependencias Maven.

## Tecnologías Usadas

| **Nombre de Tecnologias** | **Version** |
|-------------|---------|
|OpenJDK | 25.0.5.1 |
|Apache Maven|  3.8.7|
|spring-boot-starter-parent| 4.2.0|
|spring-boot-starter-webmvc| 4.2.0|
|spring-boot-starter-tomcat-runtime|4.2.0|
|spring-boot-starter-validation|4.2.0|
|spring-boot-starter-actuator|4.2.0|
|micrometer-registry-prometheus|1.18.0|
|spring-boot-starter-aspectj|4.2.0|
|postgresql|42.7.15|
|JUnit| 5.11.0 |

## Pasos para correr el proyecto

Para poder correr el proyecto es necesario tener lo siguiente instalado

1. Instalar la version del java OpenJDK  25.0.5.1
2. Instalar la versión de Maven 3.8.7
3. Tener instalado la versión de Postgres 16.15
4. Realizado lo anterior, debe de crear la base de datos usando postgres. En el siguiente ejemplo
se muestra la creación en consola usando linux y psql

```console
postgres=# CREATE DATABASE gymapp;
```

Una vez tenga lo anterior instalado debe de ejecutar los siguientes comandos 
dentro de la carpeta del proyecto:


1. Este comando instala las dependencias del proyecto

```console
user:~$/GymApp mvn install
```
2. El siguiente comando se encarga de ejecutar el proyecto con el perfil "local"

```console
user:~$/GymApp mvn spring-boot:run -Dspring-boot.run.profiles=local
```

## Health Endpoints

Se utiliza la dependencia actuator para implementar Custom endpoints para la aplicación. Para
revisar los endpoints de actuator se debe de ir a la siguiente URL

```bash
http://localhost:8080/GymApp/actuator/health
```

Los siguientes endpoints son custom

**Health endpoints**
```bash
# Endpoint para revisar latencia de la base de datos
http://localhost:8080/GymApp/actuator/health/databaseLatency

#Endpoint para revisar el uso de memoria de la aplicación
http://localhost:8080/GymApp/actuator/health/memory
```

**Custom Prometheus**
En el siguiente link se puede revisar los logs de prometeus que vienen por default y también los 
2 custom asociados a las clases ``ExceptionMetricsAspect.java`` y `ServiceMetricsAspect.java`.

```bash
http://localhost:8080/GymApp/actuator/prometheus
```
