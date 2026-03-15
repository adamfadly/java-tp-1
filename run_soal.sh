#!/usr/bin/env bash
set -euo pipefail

ROOT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
cd "$ROOT_DIR"

compile_all() {
  # Kompilasi seluruh source Java setiap kali script dijalankan.
  javac $(find src -name "*.java")
}

run_by_number() {
  local nomor="$1"

  case "$nomor" in
    1) java -cp src pertanyaan1.Question1PrimitiveVsNonPrimitive ;;
    2) java -cp src pertanyaan2.Question2StaticVsNonStatic ;;
    3) java -cp src pertanyaan3.Question3IfElseVsSwitch ;;
    4) java -cp src pertanyaan4.Question4ArrayVsArrayList ;;
    5) java -cp src pertanyaan5.Question5TwoSum ;;
    6) java -cp src pertanyaan6.Question6Palindrome ;;
    *)
      echo "Nomor soal tidak valid. Pilih 1 sampai 6."
      exit 1
      ;;
  esac
}

main() {
  local nomor="${1:-}"

  if [[ -z "$nomor" ]]; then
    echo "=== Launcher Tugas Java ==="
    echo "Pilih nomor soal yang ingin dijalankan (1-6):"
    read -r nomor
  fi

  compile_all
  run_by_number "$nomor"
}

main "$@"
