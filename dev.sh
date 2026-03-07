#!/usr/bin/env bash
set -euo pipefail

export SPRING_PROFILES_ACTIVE=dev

watch_dirs=(src/main/java src/main/resources)

compile_and_reload() {
  ./mvnw -DskipTests compile
  touch target/classes/.reload
}

latest_mtime() {
  if stat -f '%m' . >/dev/null 2>&1; then
    find "${watch_dirs[@]}" -type f -print0 | xargs -0 stat -f '%m' | sort -n | tail -1
  else
    find "${watch_dirs[@]}" -type f -print0 | xargs -0 stat -c '%Y' | sort -n | tail -1
  fi
}

last_mtime=0

watch_loop() {
  while true; do
    current_mtime="$(latest_mtime)"
    if [[ "${current_mtime:-0}" != "$last_mtime" ]]; then
      last_mtime="$current_mtime"
      compile_and_reload
    fi
    sleep 1
  done
}

watch_loop &
./mvnw spring-boot:run
