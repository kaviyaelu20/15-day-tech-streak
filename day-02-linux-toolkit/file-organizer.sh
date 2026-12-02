
#!/bin/bash

set -euo pipefail

TARGET_DIR="${1:-practice/organizer-demo}"

if [ ! -d "$TARGET_DIR" ]; then
    echo "Folder not found: $TARGET_DIR" >&2
    exit 1
fi

for file in "$TARGET_DIR"/*; do
    [ -f "$file" ] || continue

    ext="${file##*.}"
    ext="${ext,,}"

    case "$ext" in
        jpg|jpeg|png|gif)
            category="Images" ;;
        pdf|doc|docx|txt)
            category="Documents" ;;
        mp4|mov|mkv)
            category="Videos" ;;
        *)
            category="Others" ;;
    esac

    mkdir -p "$TARGET_DIR/$category"
    mv -- "$file" "$TARGET_DIR/$category/"

done

echo "Files organised successfully!"
