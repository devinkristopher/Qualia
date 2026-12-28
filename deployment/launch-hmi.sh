#!/usr/bin/env bash

set -euo pipefail

ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
cd "$ROOT"

DISPLAY_NAME="${DISPLAY:-:0}"
SOURCE_AUTH="${XAUTHORITY:-$HOME/.Xauthority}"

if [[ ! -r "$SOURCE_AUTH" ]]; then
    echo "ERROR: Display authentication file unavailable."
    exit 1
fi

AUTH_FILE=$(mktemp /tmp/qualia-xauth.XXXXXX)
trap 'rm -f "$AUTH_FILE"' EXIT

chmod 600 "$AUTH_FILE"

xauth -f "$SOURCE_AUTH" nlist "$DISPLAY_NAME" | \
    sed 's/^..../ffff/' | \
    xauth -f "$AUTH_FILE" nmerge -

if [[ ! -s "$AUTH_FILE" ]]; then
    echo "ERROR: Could not obtain display credentials."
    exit 1
fi

sudo env \
    QUALIA_UID="$(id -u)" \
    QUALIA_GID="$(id -g)" \
    QUALIA_DISPLAY="$DISPLAY_NAME" \
    QUALIA_XAUTH_FILE="$AUTH_FILE" \
    COMPOSE_PROFILES="${COMPOSE_PROFILES:-}" \
    docker compose up --no-build
