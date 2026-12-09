#!/bin/sh
DESTINO="$HOME/.saludUy"
IMAGENES="$HOME/saludUyImg"
BASE="$(cd "$(dirname "$0")" && pwd)"

mkdir -p "$DESTINO"
cp -f "$BASE"/config-saludUy/*.properties "$DESTINO"/

mkdir -p "$IMAGENES"
cp -rn "$BASE"/src/img/. "$IMAGENES"/

echo
echo "Configuracion copiada a $DESTINO"
echo "Imagenes copiadas a $IMAGENES"

#Esto para correr el script
#sh setup.sh
#chmod +x setup.sh
#./setup.sh

#Esto si pide permisos:
#chmod +x setup.sh
#./setup.sh

#Esto sin cambiar permisos:
#sh setup.sh
