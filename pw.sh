#!/usr/bin/env bash
# Lance l'outil en ligne de commande de Playwright avec les arguments reçus
cd "$(dirname "$0")"
./mvnw -q test-compile exec:java -e \
    -Dexec.mainClass=com.microsoft.playwright.CLI \
    -Dexec.classpathScope=test \
    -Dexec.args="$*"