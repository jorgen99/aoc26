#!/bin/bash
set -euo pipefail

cd "$(dirname "$0")"

# The year comes from the project directory (aoc26 -> 26), not from the
# calendar, so the script still works when solving a year's puzzles later.
YEAR=$(basename "$PWD" | sed -n 's/^aoc\([0-9][0-9]\)$/\1/p')
if [[ -z "$YEAR" ]]; then
    echo "Could not derive the year from directory '$(basename "$PWD")', expected aocYY" >&2
    exit 1
fi

DATE=$(printf "%02d" "$((10#${1:-$(date +"%d")}))")

# using an array is a mac zsh workaround
if [[ "$(uname)" == "Darwin" ]]; then
    SED_OPT=(-i '')
else
    SED_OPT=(-i)
fi

SRC_DIR=src/jorgen/aoc${YEAR}
TEST_DIR=test/jorgen/aoc${YEAR}
NEW_SRC=${SRC_DIR}/dec${DATE}.clj
NEW_TEST=${TEST_DIR}/dec${DATE}_test.clj

for f in "$NEW_SRC" "$NEW_TEST"; do
    if [[ -e "$f" ]]; then
        echo "$f already exists" >&2
        exit 1
    fi
done

mkdir -p "$SRC_DIR" "$TEST_DIR" resources

cp "${SRC_DIR}/dec_template.txt" "$NEW_SRC"
cp "${TEST_DIR}/dec_template_test.txt" "$NEW_TEST"
sed "${SED_OPT[@]}" -e "s/__YEAR__/${YEAR}/g" -e "s/__DAY__/${DATE}/g" "$NEW_SRC" "$NEW_TEST"

touch resources/dec${DATE}{_sample,_input}.txt
