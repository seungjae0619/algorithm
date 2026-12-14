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

`baekjoon/_template`을 복사해서 문제 폴더를 만든다.

```bash
cp -r baekjoon/_template baekjoon/1000_A+B
```

예제마다 입력은 `input/in1.txt`, `input/in2.txt` …, 정답 출력은 `output/out1.txt`, `output/out2.txt` …에 넣고 테스트한다.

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
