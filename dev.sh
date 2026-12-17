#!/usr/bin/sh
./gradlew -q installDist && ./app/build/install/kenku/bin/kenku "$@"
