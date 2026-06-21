# blogging-platform-api

Simple RESTFul API for managing blog posts resource

## How to use

1. Clone the repo to your local machine
2. Run using an IDE (e.g. IntelliJ IDEA), or build into an executable .jar using tools such as Maven -
   `mvn clean install`
3. The website is accessible by default at `http://localhost:8080`
4. List of API URI:
    1. `POST /api/v1/posts` → Create post
    2. `PUT /api/v1/posts/{postId}` → Update post
    3. `DELETE /api/v1/posts/{postId}` → Delete post
    4. `GET /api/v1/posts/{postId}` → Get post
    5. `GET /api/v1/posts?term=<term>` -> Get posts with case-insensitive search functionality

## Tech Stacks

- Standard Java Library (JDK 25)
- Spring Boot v4.1.0 with the following dependencies:
    - spring-boot-starter-webmvc
    - spring-boot-starter-data-jpa & mysql-connector-j
    - spring-boot-starter-validation
    - lombok

## Project Idea

Ideas taken from roadmap.sh [blogging-platform-api](https://roadmap.sh/projects/blogging-platform-api) project