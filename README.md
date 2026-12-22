# 코딩 테스트 공부

## 자료구조 & 알고리즘 공부를 위한 라이브러리

## 코딩테스트 사이트

- leetcode
- programmers
- baekjoon

## 코딩테스트 사용 언어

- javascript
- python3
- java (주언어)
- typescript

## 문제 난이도

- 백준 실버 등급 이상
- 프로그래머스 LEVEL 1 이상

## 백준 풀이 방법

문제 번호로 폴더를 만든다. 문제 설명(`README.md`)과 예제 입출력이 자동으로 생성된다.

```bash
baekjoon/new.py 1000            # README + input/ + output/ + Main.java
baekjoon/new.py 1000 py ts      # 지정한 언어의 풀이 템플릿만 복사 (py | java | ts)
baekjoon/new.py 1000 -f         # 이미 있는 README·예제 파일 덮어쓰기 (풀이 파일은 안 건드림)
```

예제 입력은 `input/in1.txt`, `input/in2.txt` …, 정답 출력은 `output/out1.txt`, `output/out2.txt` …에 저장된다. 직접 만든 테스트를 추가하려면 같은 규칙으로 `in6.txt` / `out6.txt`처럼 넣으면 된다.

```bash
cd baekjoon/1000_A+B
../test.sh          # 폴더에 있는 모든 언어 풀이 테스트
../test.sh py       # 특정 언어만 (py | java | ts)
```

예제 하나만 직접 실행할 때:

```bash
python3 main.py < input/in1.txt
java Main.java < input/in1.txt
npx tsx main.ts < input/in1.txt
```

### 제출 시 주의

- **Java**: 클래스 이름은 `Main`, `package` 선언 금지
- **TypeScript**: 입력은 `require("fs").readFileSync("/dev/stdin", "utf8")`로 읽는다
- 처음 클론한 후에는 `npm install` (TS 타입 정의용)
