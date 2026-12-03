#!/usr/bin/env bash
# Raccourcis du projet. Usage : ./run.sh <commande> [arguments]
cd "$(dirname "$0")"

case "$1" in
  start)    ./mvnw spring-boot:run ;;
  qualif)   ./mvnw spring-boot:run -Dspring-boot.run.profiles=qualif ;;
  test)     ./mvnw test ;;
  unit)     ./mvnw -Dtest=TacheServiceTest test ;;
  e2e)      ./mvnw -Dtest=TachesE2ETest test ;;
  one)      ./mvnw -Dtest="$2" test ;;
  package)  ./mvnw package -DskipTests ;;
  codegen)  ./pw.sh codegen http://localhost:8080 ;;
  trace)    ./pw.sh show-trace "target/traces/$2.zip" ;;
  *)
    echo "Commandes : start, qualif, test, unit, e2e, one <Classe#methode>,"
    echo "            package, codegen, trace <nomDuTest>"
    ;;
esac