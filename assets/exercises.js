/*
 * Reusable exercise widgets for lessons. Include with:
 *   <script src="../assets/exercises.js" defer></script>
 *
 * 1. Multiple choice  — <div class="exercise mcq" data-correct="IDX"> (0-based)
 *      <div class="options"><button>…</button>…</div>
 *      <p class="why">explanation shown after a correct answer or 2 misses</p>
 *
 * 2. Fill the blanks — <div class="exercise fill"> containing
 *      <input data-accept="REGEX" data-show="model answer">
 *    Whitespace is stripped from the learner's input before matching, and the
 *    regex is anchored (^…$), so write patterns without spaces.
 *    Add <button class="btn primary" data-action="check"> and
 *        <button class="btn" data-action="reveal">.
 *
 * 3. Write code       — <div class="exercise write"> containing a <textarea>,
 *      <script type="application/json" class="checks">[{"re":"…","msg":"…"}]</script>,
 *      <ul class="checklist"></ul> and <div class="solution">…</div>.
 *    Code is whitespace-stripped before each regex test. The solution unlocks
 *    after the first check. Drafts are kept in localStorage when available.
 */
(function () {
  const squash = s => s.replace(/\s+/g, "");

  function store(key, val) {
    try {
      if (val === undefined) return localStorage.getItem(key);
      localStorage.setItem(key, val);
    } catch (e) { return null; }
  }

  function initMcq(box) {
    const correct = Number(box.dataset.correct);
    const buttons = [...box.querySelectorAll(".options button")];
    const why = box.querySelector(".why");
    let misses = 0;
    buttons.forEach((b, i) => b.addEventListener("click", () => {
      if (box.dataset.done) return;
      if (i === correct) {
        b.classList.add("right");
        box.dataset.done = "1";
        why && why.classList.add("show");
      } else {
        b.classList.add("wrong");
        misses++;
        if (misses >= 2) {
          buttons[correct].classList.add("right");
          box.dataset.done = "1";
          why && why.classList.add("show");
        }
      }
    }));
  }

  function initFill(box) {
    const inputs = [...box.querySelectorAll("input[data-accept]")];
    const score = box.querySelector(".score");
    inputs.forEach(inp => {
      if (!inp.size || inp.size === 20) inp.size = Math.max(4, (inp.dataset.show || "").length + 1);
      inp.setAttribute("autocomplete", "off");
      inp.setAttribute("spellcheck", "false");
    });
    const check = () => {
      let ok = 0;
      inputs.forEach(inp => {
        const re = new RegExp("^(?:" + inp.dataset.accept + ")$");
        const good = re.test(squash(inp.value));
        inp.classList.toggle("right", good);
        inp.classList.toggle("wrong", !good);
        if (good) ok++;
      });
      if (score) score.textContent = ok + " / " + inputs.length + " đúng" + (ok === inputs.length ? " — tuyệt!" : "");
    };
    box.querySelectorAll("[data-action=check]").forEach(b => b.addEventListener("click", check));
    box.querySelectorAll("[data-action=reveal]").forEach(b => b.addEventListener("click", () => {
      inputs.forEach(inp => { if (!inp.classList.contains("right")) inp.value = inp.dataset.show || ""; });
      check();
    }));
    inputs.forEach(inp => inp.addEventListener("keydown", e => { if (e.key === "Enter") check(); }));
  }

  function initWrite(box, idx) {
    const ta = box.querySelector("textarea");
    const list = box.querySelector(".checklist");
    const sol = box.querySelector(".solution");
    const checks = JSON.parse(box.querySelector("script.checks").textContent);
    const key = "draft:" + location.pathname + ":" + idx;
    const saved = store(key);
    if (saved) ta.value = saved;
    ta.addEventListener("input", () => store(key, ta.value));
    ta.addEventListener("keydown", e => {
      if (e.key === "Tab") {
        e.preventDefault();
        const s = ta.selectionStart;
        ta.value = ta.value.slice(0, s) + "    " + ta.value.slice(ta.selectionEnd);
        ta.selectionStart = ta.selectionEnd = s + 4;
      }
    });
    const revealBtn = box.querySelector("[data-action=solution]");
    if (revealBtn) revealBtn.style.display = "none";
    box.querySelectorAll("[data-action=check]").forEach(b => b.addEventListener("click", () => {
      const code = squash(ta.value);
      list.innerHTML = "";
      let ok = 0;
      checks.forEach(c => {
        const li = document.createElement("li");
        const good = new RegExp(c.re).test(code);
        li.className = good ? "ok" : "ko";
        li.textContent = c.msg;
        list.appendChild(li);
        if (good) ok++;
      });
      const sum = document.createElement("li");
      sum.className = "score";
      sum.textContent = ok + " / " + checks.length + " tiêu chí. Bộ kiểm tra chỉ dò mẫu, nên luôn so với lời giải.";
      list.appendChild(sum);
      if (revealBtn) revealBtn.style.display = "";
    }));
    if (revealBtn) revealBtn.addEventListener("click", () => sol.classList.toggle("show"));
  }

  document.addEventListener("DOMContentLoaded", () => {
    document.querySelectorAll(".mcq").forEach(initMcq);
    document.querySelectorAll(".fill").forEach(initFill);
    document.querySelectorAll(".write").forEach(initWrite);
  });
})();
