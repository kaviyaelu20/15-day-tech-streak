
#!/bin/bash

set -euo pipefail

SRC="${1:-$HOME/notes}"
DEST="$HOME/backups"
STAMP=$(date +%Y-%m-%d)

mkdir -p "$DEST"

if [ ! -d "$SRC" ]; then
    echo "Folder not found: $SRC" >&2
    exit 1
fi

tar -czf "$DEST/notes-$STAMP.tar.gz" -C "$SRC" .

echo "Backup saved to $DEST/notes-$STAMP.tar.gz"
