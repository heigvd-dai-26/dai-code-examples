# HTTP and curl

Code example for [chapter 11, HTTP &
curl](https://heigvd-dai-26.github.io/chapters/11-http-and-curl.html).

[`users-api`](users-api) is the API built at the end of the chapter with
[Javalin](https://javalin.io/): a simple CRUD API to manage users, with a login,
a logout and a profile that use a cookie. Its endpoints are documented in
[`API.md`](users-api/API.md).

## Usage

Build and start the application from the `users-api` directory:

```sh
mvn clean package
java -jar target/users-api-1.0-SNAPSHOT.jar
```

The server listens on port 8080. In another terminal, create a user and list the
users with curl:

```sh
curl -i \
  -X POST \
  -H "Content-Type: application/json" \
  -d '{"firstName":"Emmy","lastName":"Noether","email":"emmy.noether@example.com","password":"secret"}' \
  http://localhost:8080/users

curl -i http://localhost:8080/users
```

The users are kept in memory: they are lost when the application stops.
