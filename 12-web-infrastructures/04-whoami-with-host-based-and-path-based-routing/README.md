# whoami with host-based and path-based routing

This [whoami](https://github.com/traefik/whoami) example shows how to access the
whoami server with Traefik
[`Host`](https://doc.traefik.io/traefik/routing/routers/#rule) and
[`PathPrefix`](https://doc.traefik.io/traefik/routing/routers/#rule) rules on
the virtual machine with Docker and Docker Compose.

## Prerequisites

The [Traefik](../02-traefik) example must be running.

### Update the `.env` file

Update the [`.env`](.env) file with your own value:

- `WHOAMI_FULLY_QUALIFIED_DOMAIN_NAME`: the domain name of your virtual machine

## Run the example

Start the containers on the virtual machine:

```sh
# Start the containers
docker compose up -d
```

Open your browser and go to `https://<domain name>/whoami` to access whoami.
