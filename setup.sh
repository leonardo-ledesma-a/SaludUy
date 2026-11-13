#!/bin/sh
DESTINO="$HOME/.saludUy"
ORIGEN="$(cd "$(dirname "$0")" && pwd)/config-saludUy"

mkdir -p "$DESTINO"
cp -f "$ORIGEN"/*.properties "$DESTINO"/

echo
echo "Configuracion copiada a $DESTINO"
sh setup.sh
chmod +x setup.sh
./setup.sh

#Esto si pide permisos:
#chmod +x setup.sh
#./setup.sh

#Esto sin cambiar permisos:
#sh setup.sh*/
