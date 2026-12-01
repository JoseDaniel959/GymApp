# GymApp

GymApp es un proyecto de que gestiona usarios de tipo aprediz, entrenador y datos asociados a los entrenamientos.
Este es una aplicación de solo Spring Framework construida con el gestor de dependencias Maven.

## Tecnologías Usadas

| **Nombre de Tecnologias** | **Version** |
|-------------|---------|
|OpenJDK | 25.0.5.1 |
|Apache Maven|  3.8.7|
|spring-context| 7.0.11|
|spring-orm| 7.0.11|
|hibernate-core|8.0.0.CR2|
|postgresql|42.7.15|
|JUnit| 5.11.0 |
|mockito-core| 5.14.2|

## Pasos para correr el proyecto

Para poder correr el proyecto es necesario tener lo siguiente instalado

1. Instalar la version del java OpenJDK  25.0.5.1
2. Instalar la versión de Maven 3.8.7
3. Tener instalado la versión de Postgres 16.15
4. En el archivo src/main/java/com/mycompany/GymApp/Config/AppConfig.java debe de usar un usuario creado en su DBMS.
Para ello debe cambiar las siguientes líneas

```java
   @Bean
    public DataSource dataSource() {
        DriverManagerDataSource dataSource = new DriverManagerDataSource();
        dataSource.setDriverClassName("org.postgresql.Driver");
        dataSource.setUrl("jdbc:postgresql://localhost:5432/gymapp");
        dataSource.setUsername("postgres"); // cambiar usuario
        dataSource.setPassword("123"); // cambiar contraseña
        return dataSource;
    }

```

5. Realizado lo anterior, debe de crear la base de datos usando postgres. En el siguiente ejemplo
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
2. El siguiente comando se encarga de ejecutar el proyecto

```console
user:~$/GymApp mvn compile exec:java
```
