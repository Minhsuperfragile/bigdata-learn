// Self-test a lesson's exercises: node tools/test-lesson.js lessons/000X-*.html
// - every fill <input>: its data-show answer must satisfy its data-accept regex
// - every write exercise: the code in its .solution <pre> must pass all its checks
// - every mcq: data-correct must point at an existing option
const fs = require("fs");
const decode = s => s.replace(/<[^>]+>/g, "").replace(/&lt;/g, "<").replace(/&gt;/g, ">")
  .replace(/&quot;/g, '"').replace(/&#39;/g, "'").replace(/&amp;/g, "&");
const sq = s => s.replace(/\s+/g, "");
let fails = 0;
for (const f of process.argv.slice(2)) {
  const h = fs.readFileSync(f, "utf8");
  const inputs = [...h.matchAll(/<input[^>]*data-accept=(['"])(.*?)\1[^>]*data-show=(['"])(.*?)\3/g)];
  for (const m of inputs) {
    const acc = decode(m[2]), show = decode(m[4]);
    if (!new RegExp("^(?:" + acc + ")$").test(sq(show))) { fails++; console.log(f, "FILL", acc, "rejects", show); }
  }
  const writes = [...h.matchAll(/class="checks">([\s\S]*?)<\/script>[\s\S]*?<div class="solution">\s*<pre>([\s\S]*?)<\/pre>/g)];
  writes.forEach((m, i) => {
    const checks = JSON.parse(m[1]), code = sq(decode(m[2]));
    checks.forEach(c => { if (!new RegExp(c.re).test(code)) { fails++; console.log(f, "WRITE#" + i, "solution fails:", c.msg); } });
  });
  const mcqs = [...h.matchAll(/class="exercise mcq" data-correct="(\d+)">([\s\S]*?)<\/div>\s*<p class="why">/g)];
  mcqs.forEach((m, i) => {
    const n = (m[2].match(/<button>/g) || []).length;
    if (+m[1] >= n) { fails++; console.log(f, "MCQ#" + i, "bad data-correct"); }
  });
  console.log(f + ": " + inputs.length + " fills, " + writes.length + " writes, " + mcqs.length + " mcqs checked");
}
process.exit(fails ? 1 : 0);
