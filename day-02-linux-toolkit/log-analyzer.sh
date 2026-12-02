
#!/bin/bash

set -euo pipefail

LOG_FILE="${1:-app.log}"
REPORT_FILE="error-report.txt"

if [ ! -f "$LOG_FILE" ]; then
    echo "Log file not found: $LOG_FILE" >&2
    exit 1
fi

grep -i "error" "$LOG_FILE" |
sort |
uniq -c |
sort -rn |
head -5 > "$REPORT_FILE"

echo "Analysis completed!"
echo "Report saved to $REPORT_FILE"
cat "$REPORT_FILE"
