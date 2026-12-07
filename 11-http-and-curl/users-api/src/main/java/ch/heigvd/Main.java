package ch.heigvd;

import ch.heigvd.auth.AuthController;
import ch.heigvd.users.User;
import ch.heigvd.users.UsersController;
import io.javalin.Javalin;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public class Main {
  public static final int PORT = 8080;

  public static void main(String[] args) {
    // This will serve as our database
    ConcurrentMap<Integer, User> users = new ConcurrentHashMap<>();

    // Controllers
    AuthController authController = new AuthController(users);
    UsersController usersController = new UsersController(users);

    Javalin app =
        Javalin.create(
            config -> {
              // Auth routes
              config.routes.post("/login", authController::login);
              config.routes.post("/logout", authController::logout);
              config.routes.get("/profile", authController::profile);

              // Users routes
              config.routes.post("/users", usersController::create);
              config.routes.get("/users", usersController::getMany);
              config.routes.get("/users/{id}", usersController::getOne);
              config.routes.put("/users/{id}", usersController::update);
              config.routes.delete("/users/{id}", usersController::delete);
            });

    app.start(PORT);
  }
}
