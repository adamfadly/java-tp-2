#!/bin/bash
# =============================================================
# run.sh — Script untuk menjalankan tiap pertanyaan
# Penggunaan: ./run.sh [1|2|3|4|5|all]
# =============================================================

set -e

ROOT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
BUILD_DIR="$ROOT_DIR/build"

GREEN='\033[0;32m'
CYAN='\033[0;36m'
YELLOW='\033[1;33m'
RED='\033[0;31m'
NC='\033[0m' # No Color

print_header() {
    echo ""
    echo -e "${CYAN}========================================"
    echo -e "  $1"
    echo -e "========================================${NC}"
}

compile_question() {
    local q=$1
    local pkg="question$q"
    local src_dir="$ROOT_DIR/question-$q"

    echo -e "${YELLOW}  Mengkompilasi question-$q...${NC}"
    mkdir -p "$BUILD_DIR/$pkg"
    "$JAVAC_BIN" -d "$BUILD_DIR" "$src_dir"/*.java
    echo -e "${GREEN}  Kompilasi berhasil.${NC}"
}

run_question() {
    local q=$1
    local pkg="question$q"

    print_header "PERTANYAAN $q"
    compile_question "$q"
    echo ""
    "$JAVA_BIN" -cp "$BUILD_DIR" "$pkg.Main"
}

# Cari Java — verifikasi binary benar-benar bisa dijalankan, bukan stub macOS
find_java() {
    # Prioritas: JAVA_HOME env, lalu cari javac di lokasi umum
    if [ -n "$JAVA_HOME" ] && [ -x "$JAVA_HOME/bin/java" ]; then
        echo "$JAVA_HOME/bin"
        return
    fi
    # Cari javac yang bisa dieksekusi (bukan stub /usr/bin/java macOS)
    JAVAC_PATH=$(find /Users /Library /opt /usr/local -name "javac" -type f 2>/dev/null \
        | grep -v "\.class" | head -5 | while read p; do
            "$p" -version &>/dev/null && echo "$(dirname "$p")" && break
        done)
    echo "$JAVAC_PATH"
}

JAVA_DIR=$(find_java)

if [ -z "$JAVA_DIR" ]; then
    echo -e "${RED}[ERROR] Java JDK tidak ditemukan. Pastikan JDK 17+ terinstall.${NC}"
    echo "  Unduh dari: https://adoptium.net"
    exit 1
fi

JAVA_BIN="$JAVA_DIR/java"
JAVAC_BIN="$JAVA_DIR/javac"

JAVA_VERSION=$("$JAVA_BIN" -version 2>&1 | head -1 | cut -d'"' -f2 | cut -d'.' -f1)
echo -e "${GREEN}  Menggunakan Java $JAVA_VERSION dari: $JAVA_DIR${NC}"

mkdir -p "$BUILD_DIR"

case "${1:-help}" in
    1) run_question 1 ;;
    2) run_question 2 ;;
    3) run_question 3 ;;
    4) run_question 4 ;;
    5) run_question 5 ;;
    all)
        for i in 1 2 3 4 5; do
            run_question "$i"
            echo ""
        done
        ;;
    clean)
        rm -rf "$BUILD_DIR"
        echo -e "${GREEN}Build directory dibersihkan.${NC}"
        ;;
    help|*)
        echo ""
        echo -e "${CYAN}Penggunaan: ./run.sh [OPSI]${NC}"
        echo ""
        echo "  ./run.sh 1     — Jalankan Pertanyaan 1 (Inheritance & Encapsulation)"
        echo "  ./run.sh 2     — Jalankan Pertanyaan 2 (Polymorphism)"
        echo "  ./run.sh 3     — Jalankan Pertanyaan 3 (Abstract Class & Interface)"
        echo "  ./run.sh 4     — Jalankan Pertanyaan 4 (Exception Handling & Pattern Matching)"
        echo "  ./run.sh 5     — Jalankan Pertanyaan 5 (Lambda, Sealed Class, Final Class)"
        echo "  ./run.sh all   — Jalankan semua pertanyaan"
        echo "  ./run.sh clean — Hapus hasil build"
        echo ""
        ;;
esac
