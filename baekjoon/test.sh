#!/usr/bin/env bash
# 백준 예제 테스트: 문제 폴더의 input/inN.txt를 넣고 출력과 output/outN.txt를 비교한다.
#
# 사용법 (문제 폴더에서):  ../../test.sh [py|java|ts]
#        (어디서든):       baekjoon/test.sh <문제폴더> [py|java|ts]
# 언어를 생략하면 폴더에 있는 풀이 파일(main.py, Main.java, main.ts)을 모두 테스트한다.

set -u
ROOT="$(cd "$(dirname "$0")/.." && pwd)"

if [ $# -gt 0 ] && [ -d "$1" ]; then
  cd "$1" || exit 1
  shift
fi

LANGS="${1:-py java ts}"
EXPLICIT=$#

normalize() {
  awk '{ sub(/[ \t\r]+$/, ""); a[NR] = $0; if ($0 != "") last = NR }
       END { for (i = 1; i <= last; i++) print a[i] }' "$1"
}

TMP="$(mktemp -d)"
trap 'rm -rf "$TMP"' EXIT

ls input/in*.txt >/dev/null 2>&1 || { echo "input/in1.txt 같은 예제 입력 파일이 없습니다."; exit 1; }

pass=0
fail=0

for lang in $LANGS; do
  case "$lang" in
    py)   src=main.py ;;
    java) src=Main.java ;;
    ts)   src=main.ts ;;
    *)    echo "알 수 없는 언어: $lang (py|java|ts)"; exit 1 ;;
  esac

  if [ ! -f "$src" ]; then
    [ "$EXPLICIT" -gt 0 ] && echo "[$lang] $src 파일이 없습니다."
    continue
  fi

  if [ "$lang" = java ]; then
    if ! javac -encoding UTF-8 -d "$TMP/java" Main.java; then
      echo "[java] 컴파일 에러"
      fail=$((fail + 1))
      continue
    fi
  fi

  for n in $(ls input | sed -n 's/^in\(.*\)\.txt$/\1/p' | sort -n); do
    in_file="input/in$n.txt"
    out_file="output/out$n.txt"

    case "$lang" in
      py)   python3 main.py ;;
      java) java -cp "$TMP/java" Main ;;
      ts)   "$ROOT/node_modules/.bin/tsx" main.ts ;;
    esac < "$in_file" > "$TMP/actual" 2> "$TMP/stderr"
    code=$?

    if [ $code -ne 0 ]; then
      echo "[$lang] 예제 $n ❌ 런타임 에러 (exit $code)"
      sed 's/^/    /' "$TMP/stderr"
      fail=$((fail + 1))
    elif [ ! -f "$out_file" ]; then
      echo "[$lang] 예제 $n ⚠️  $out_file 없음 — 출력:"
      sed 's/^/    /' "$TMP/actual"
    elif diff <(normalize "$out_file") <(normalize "$TMP/actual") > /dev/null; then
      echo "[$lang] 예제 $n ✅ 통과"
      pass=$((pass + 1))
    else
      echo "[$lang] 예제 $n ❌ 실패"
      echo "  --- 기대 출력"
      normalize "$out_file" | sed 's/^/    /'
      echo "  --- 실제 출력"
      normalize "$TMP/actual" | sed 's/^/    /'
      fail=$((fail + 1))
    fi
  done
done

echo "통과 $pass / 실패 $fail"
[ $fail -eq 0 ]
