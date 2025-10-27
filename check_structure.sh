#!/bin/bash

echo "=== Comprovant estructura del projecte blackjackapi ==="

# Carpeta base
BASE="src/main/java/org/itacademy/blackjackapi"

# Llistat de carpetes
folders=(
  "$BASE/config"
  "$BASE/controller"
  "$BASE/dto"
  "$BASE/entity/mongo"
  "$BASE/entity/mysql"
  "$BASE/exception"
  "$BASE/mapper"
  "$BASE/repository/mongo"
  "$BASE/repository/mysql"
  "$BASE/service"
)

# Llistat de fitxers
files=(
  "$BASE/config/MongoConfig.java"
  "$BASE/config/MySQLR2dbcConfig.java"
  "$BASE/config/SwaggerConfig.java"

  "$BASE/controller/GameController.java"
  "$BASE/controller/PlayerController.java"
  "$BASE/controller/RankingController.java"

  "$BASE/dto/GameDTO.java"
  "$BASE/dto/PlayerDTO.java"
  "$BASE/dto/PlayDTO.java"

  "$BASE/entity/mongo/Game.java"
  "$BASE/entity/mongo/Player.java"

  "$BASE/entity/mysql/PlayerRanking.java"

  "$BASE/exception/GlobalExceptionHandler.java"
  "$BASE/exception/NotFoundException.java"

  "$BASE/mapper/GameMapper.java"
  "$BASE/mapper/PlayerMapper.java"

  "$BASE/repository/mongo/GameRepository.java"
  "$BASE/repository/mongo/PlayerRepository.java"

  "$BASE/repository/mysql/PlayerRankingRepository.java"

  "$BASE/service/GameService.java"
  "$BASE/service/PlayerService.java"
  "$BASE/service/RankingService.java"
)

# Comprovació de carpetes
echo "Carpetes:"
for folder in "${folders[@]}"; do
  if [ -d "$folder" ]; then
    echo "✅ $folder"
  else
    echo "❌ $folder NO EXISTEIX"
  fi
done

echo ""
# Comprovació de fitxers
echo "Fitxers:"
for file in "${files[@]}"; do
  if [ -f "$file" ]; then
    echo "✅ $file"
  else
    echo "❌ $file NO EXISTEIX"
  fi
done

echo ""
echo "=== Comprovació finalitzada ==="
