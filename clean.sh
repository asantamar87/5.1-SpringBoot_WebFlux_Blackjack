#!/bin/bash

# 1️⃣ Eliminar carpeta de compilación (build)
rm -rf build/

# 2️⃣ Limpiar duplicados en src/test
if [ -d "src/test/java/org/itacademy/blackjackapi/itacademy" ]; then
    mv src/test/java/org/itacademy/blackjackapi/itacademy/blackjackapi/* src/test/java/org/itacademy/blackjackapi/
    rm -rf src/test/java/org/itacademy/blackjackapi/itacademy/
fi

# 3️⃣ Eliminar recursos duplicados en build (si existen)
rm -rf build/resources/

# 4️⃣ Opcional: revisar duplicados de entidades
echo "Revisa manualmente los duplicados de Player.java y Game.java en entity/mongo y entity/mysql"

# 5️⃣ Limpiar archivos temporales de Gradle si existen
rm -rf .gradle/
rm -rf out/
rm -rf tmp/

echo "Limpieza completada. El proyecto ahora solo contiene código fuente, recursos y tests limpios."
