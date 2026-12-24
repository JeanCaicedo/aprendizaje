# Primeros comandos de Docker

```bash
docker run ubuntu echo "Hello World"   # descarga la imagen si falta y ejecuta el comando
docker ps                              # contenedores activos
docker ps -a                           # todos, también los detenidos
docker pull busybox                    # descargar una imagen
docker image ls                        # imágenes locales
docker version                         # versión del cliente y del servidor
docker info --format "{{json .}}"      # datos del servicio en JSON
```

`docker info format ...`, sin los guiones, da el error `"docker info" accepts no arguments`.
