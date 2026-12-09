# whoami with host-based routing

This [whoami](https://github.com/traefik/whoami) example shows how to access the
whoami server with Traefik
[`Host`](https://doc.traefik.io/traefik/routing/routers/#rule) rule on the
virtual machine with Docker and Docker Compose.

## Prerequisites

The [Traefik](../02-traefik) example must be running.

### Update the `.env` file

Update the [`.env`](.env) file with your own value:

- `WHOAMI_FULLY_QUALIFIED_DOMAIN_NAME`: the domain name of your virtual machine

## Run the example

### Access whoami

Start the containers on the virtual machine:

```sh
# Start the containers
docker compose up -d
```

Open your browser and go to the domain name of your virtual machine with the
`http` protocol, for example `http://<domain name>`.

You should notice that the request is automatically redirected to the `https`
protocol. This is because the Traefik container is configured to redirect all
requests to the `https` protocol.

The page is secured with the certificate that Traefik obtained for the domain
name in the previous example, and a lock icon should be displayed in the address
bar.

You should now be able to access whoami with a valid HTTPS certificate.
