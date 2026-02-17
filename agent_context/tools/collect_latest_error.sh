#!/usr/bin/env bash
set -euo pipefail
LOG_IN="${1:-../logs/app.log}"
OUT="${2:-agent_context/logs/latest_error.log}"

mkdir -p "$(dirname "$OUT")"

# naive extraction: last 250 lines (good enough for learning)
tail -n 250 "$LOG_IN" > "$OUT"
echo "Wrote $OUT from $LOG_IN"
