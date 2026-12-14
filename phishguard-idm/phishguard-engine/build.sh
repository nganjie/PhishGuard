#!/bin/sh
# Compile le runtime (src/, écrit à la main) et le code généré (src-gen/, Acceleo).
set -e
rm -rf bin && mkdir -p bin
javac -encoding UTF-8 -Xlint:all,-this-escape -d bin $(find src src-gen -name '*.java')
echo "Compilation OK -> bin/"
echo "Démo console : java -cp bin cm.enspd.phishguard.app.Demo"
echo "API + page   : java -cp bin cm.enspd.phishguard.app.ServeurAnalyse 8080"
echo "Parité JSON  : java -cp bin cm.enspd.phishguard.app.TestParite"
echo "Moteur JSON  : java -Dphishguard.politique=src-gen/politiques/ProtectionCameroun.json -cp bin cm.enspd.phishguard.app.Demo"
