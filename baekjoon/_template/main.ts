const input: string[] = require("fs")
  .readFileSync("/dev/stdin", "utf8")
  .trim()
  .split("\n");

const n = Number(input[0]);
// const arr = input[1].split(" ").map(Number);

console.log(n);
