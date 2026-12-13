#!/usr/bin/env bash
# Boots a headless dev server for one loader, lets it load every datapack file (recipes, loot tables, tags,
# worldgen, structures), then fails if the log contains load errors or a crash that mention the mod.
#
# Usage: scripts/validate-resources.sh <fabric|neoforge|forge> [timeout-seconds]
set -euo pipefail

loader="${1:?usage: $0 <fabric|neoforge|forge> [timeout-seconds]}"
timeout_seconds="${2:-900}"
case "$loader" in
  fabric) project=Fabric ;;
  neoforge) project=NeoForge ;;
  forge) project=Forge ;;
  *) echo "unknown loader: $loader" >&2; exit 2 ;;
esac

root="$(cd "$(dirname "$0")/.." && pwd)"
run_dir="$root/run/$loader"
log="$run_dir/logs/latest.log"
mkdir -p "$run_dir"
echo "eula=true" > "$run_dir/eula.txt"
# small, fast world; the nether is still generated at startup
cat > "$run_dir/server.properties" <<PROPS
online-mode=false
spawn-protection=0
view-distance=4
simulation-distance=4
PROPS
rm -f "$log"
# always start from a fresh world so saved registry ids from earlier runs cannot cause warnings
rm -rf "$run_dir/world"

# the dev server does not reliably exit after "stop", so run it in its own process group and kill it once done
setsid "$root/gradlew" -p "$root" ":$project:runServer" --args=nogui --console=plain > "$run_dir/gradle-run.log" 2>&1 < /dev/null &
pid=$!
cleanup() { kill -- -"$pid" 2>/dev/null || true; }
trap cleanup EXIT

result=timeout
for ((i = 0; i < timeout_seconds; i++)); do
  if [ -f "$log" ] && grep -q 'Done (' "$log"; then result=started; break; fi
  if ! kill -0 "$pid" 2>/dev/null; then result=exited; break; fi
  # a crashed dev server does not always exit, so look for the crash itself
  if grep -qE 'Exception in thread "main"|Uncaught exception in thread "main"|Crash report saved|Failed to start the minecraft server|Failed to load registries' \
      "$run_dir/gradle-run.log" "$log" 2>/dev/null; then result=crashed; break; fi
  sleep 1
done
cleanup
trap - EXIT
sleep 2

echo "server result: $result"
if [ "$result" != started ]; then
  tail -n 80 "$run_dir/gradle-run.log" >&2
  [ -f "$log" ] && tail -n 80 "$log" >&2
  exit 1
fi

# Errors are anything at WARN/ERROR level (or a parse failure) that names the mod's namespace.
pattern='(/(WARN|ERROR|FATAL)\]|Couldn.t (parse|load)|Failed to (parse|load)|Exception).*bygonenether|bygonenether.*(Couldn.t (parse|load)|Failed to (parse|load)|Unknown (registry|element)|Exception)'
# vanilla logs "No data fixer registered" for every modded entity type, but only when running in a development environment
ignore='No data fixer registered for bygonenether:'
if grep -nEi "$pattern" "$log" | grep -vF "$ignore"; then
  echo "resource validation failed for $loader, see $log" >&2
  exit 1
fi
echo "resource validation passed for $loader"
