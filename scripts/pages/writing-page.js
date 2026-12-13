'use strict';

// Writing-only behavior, independent of the event and account storage.
(() => {
  const key = 'owl-read-v1';
  const all = (selector, root = document) => [...root.querySelectorAll(selector)];
  const one = (selector, root = document) => root.querySelector(selector);
  const reduced = window.matchMedia('(prefers-reduced-motion: reduce)');
  const clamp = (value) => Math.min(1, Math.max(0, value));
  const load = () => {
    try {
      const value = JSON.parse(localStorage.getItem(key) || '[]');
      return new Set(Array.isArray(value) ? value.filter((id) => typeof id === 'string') : []);
    } catch { return new Set(); }
  };
  let read = load();
  let render = () => {};
  function setRead(id, value) {
    if (read.has(id) === value) return;
    if (value) read.add(id); else read.delete(id);
    try { localStorage.setItem(key, JSON.stringify([...read])); } catch { /* In-memory progress remains usable. */ }
    render();
  }
  window.addEventListener('storage', (event) => { if (event.key === key || event.key === null) { read = load(); render(); } });
  window.addEventListener('pageshow', (event) => { if (event.persisted) { read = load(); render(); } });

  const menu = one('.w-menu');
  document.addEventListener('click', (event) => { if (menu?.open && !menu.contains(event.target)) menu.open = false; });
  document.addEventListener('keydown', (event) => { if (event.key === 'Escape' && menu?.open) { menu.open = false; one('summary', menu).focus(); } });

  // Each tab group supports the same keyboard interaction as its pointer controls.
  function tabs(root, selector, select) {
    const buttons = all(selector, root);
    function activate(button) {
      buttons.forEach((item) => { item.setAttribute('aria-selected', String(item === button)); item.tabIndex = item === button ? 0 : -1; });
      select(button);
    }
    buttons.forEach((button, index) => {
      button.tabIndex = button.getAttribute('aria-selected') === 'true' ? 0 : -1;
      button.addEventListener('click', () => activate(button));
      button.addEventListener('keydown', (event) => {
        const next = { ArrowLeft: (index - 1 + buttons.length) % buttons.length, ArrowRight: (index + 1) % buttons.length, Home: 0, End: buttons.length - 1 }[event.key];
        if (next === undefined) return;
        event.preventDefault(); activate(buttons[next]); buttons[next].focus();
      });
    });
  }
  function hop(owl) {
    owl.classList.remove('bob', 'hop'); void owl.offsetWidth; owl.classList.add('hop');
  }
  function replay(el, animationClass) {
    el.classList.remove(animationClass);
    void el.offsetWidth;
    el.classList.add(animationClass);
  }
  function rise(el) {
    replay(el, 'rise');
  }
  // Release the entrance transform after the animation so hover transforms work.
  document.addEventListener('animationend', (event) => {
    if (event.animationName === 'owl-rise') event.target.classList.remove('rise');
  });
  if (document.body.dataset.writing === 'index') {
    const cards = all('[data-card]').map((el) => ({ el, ids: JSON.parse(el.dataset.ids), topic: el.dataset.topic, isCase: el.dataset.case === 'true' }));
    const topics = ['All Topics', ...new Set(cards.filter((card) => !card.isCase).map((card) => card.topic))];
    const dots = all('[data-dot]');
    const query = one('[data-search]');
    let topic = 0, filter = 'all', previous = dots.filter((dot) => read.has(dot.dataset.dot)).length;
    let partyTimer, previousTopic = -1;
    const isDone = (card) => card.ids.every((id) => read.has(id));
    function confetti() {
      if (reduced.matches) return;
      const box = one('.w-confetti'); box.replaceChildren();
      for (let i = 0; i < 18; i += 1) {
        const particle = document.createElement('span'); const angle = i / 18 * Math.PI * 2; const distance = 90 + i % 3 * 40;
        particle.style.setProperty('--cx', `${Math.round(Math.cos(angle) * distance)}px`);
        particle.style.setProperty('--cy', `${Math.round(Math.sin(angle) * distance - 30)}px`);
        particle.style.setProperty('--cr', `${(i % 2 ? 1 : -1) * (120 + i * 17)}deg`);
        particle.style.setProperty('--confetti', ['var(--w-coral)', 'var(--w-teal)', 'var(--w-sky)', 'var(--w-navy)'][i % 4]); box.append(particle);
      }
      clearTimeout(partyTimer); partyTimer = setTimeout(() => box.replaceChildren(), 1800);
    }
    render = () => {
      const text = query.value.trim().toLowerCase(); let count = 0, visible = 0;
      const done = dots.filter((dot) => read.has(dot.dataset.dot)).length;
      dots.forEach((dot) => {
        const complete = read.has(dot.dataset.dot);
        if (complete && !dot.classList.contains('is-read')) replay(one('svg', dot), 'stamp');
        if (!complete) one('svg', dot).classList.remove('stamp');
        dot.classList.toggle('is-read', complete);
      });
      one('[data-list-progress]').textContent = done === dots.length ? 'Every section read. The owl is impressed.' : `${done} of ${dots.length} sections read`;
      if (done > previous) { hop(one('[data-hero-owl]')); if (done === dots.length) confetti(); } previous = done;
      const heading = one('[data-topic-label]');
      if (topic !== previousTopic) { heading.textContent = topics[topic]; rise(heading); previousTopic = topic; }
      all('[data-cycle]').forEach((button) => { const delta = Number(button.dataset.cycle); button.setAttribute('aria-label', `${delta < 0 ? 'Previous' : 'Next'} topic: ${topics[(topic + delta + topics.length) % topics.length]}`); });
      let shownArticles = 0;
      cards.forEach((card) => {
        const complete = isDone(card); const { el } = card;
        const matches = card.isCase ? topic === 0 && !text : (topic === 0 || card.topic === topics[topic]) && (!text || `${one('h3', el).textContent} ${one('.w-card-copy > p:not(.owl-label)', el).textContent}`.toLowerCase().includes(text));
        if (!card.isCase && matches && complete) count += 1;
        const shown = matches && (filter === 'all' || (filter === 'read') === complete);
        const wasHidden = el.hidden;
        el.hidden = !shown;
        if (shown) {
          visible += 1;
          const index = card.isCase ? 0 : ++shownArticles;
          el.style.setProperty('--d', `${Math.min(index, 8) * 60}ms`);
          if (wasHidden) rise(el);
        }
        el.classList.toggle('is-read', complete);
        const alarm = one('[data-alarm]', el); alarm?.setAttribute('aria-label', complete ? 'Read' : 'Not read yet');
        one('use', alarm)?.setAttribute('href', `../assets/icons.svg#alarm-${complete ? 'on' : 'off'}`);
      });
      one('[data-filter="read"]').textContent = `Read (${count})`;
      one('[data-empty]').hidden = visible > 0;
      one('#panel-cards').setAttribute('aria-labelledby', `tab-${filter}`);
    };
    all('[data-cycle]').forEach((button) => button.addEventListener('click', () => { topic = (topic + Number(button.dataset.cycle) + topics.length) % topics.length; render(); }));
    query.addEventListener('input', render);
    tabs(document, '[data-filter]', (button) => { filter = button.dataset.filter; render(); });
  } else {
    const story = one('.w-story'); const chapters = all('[data-chapter]'); const noun = story.dataset.noun;
    const hero = one('.w-story-hero'); const buttons = all('[data-read]'); let wasComplete = false;
    render = () => {
      const done = chapters.filter((chapter) => read.has(chapter.dataset.chapter)).length;
      buttons.forEach((button) => {
        const complete = read.has(button.dataset.read);
        const changed = button.getAttribute('aria-pressed') !== String(complete);
        button.setAttribute('aria-pressed', String(complete));
        one('span', button).textContent = complete ? 'Read' : 'Mark as read';
        if (complete && changed) replay(one('svg', button), 'stamp');
        if (!complete) one('svg', button).classList.remove('stamp');
      });
      all('[data-jump]').forEach((link) => { const complete = read.has(link.dataset.jump); link.classList.toggle('is-read', complete); one('.w-jump-check', link).hidden = !complete; });
      one('[data-story-progress]').textContent = `${done} / ${chapters.length} read`;
      one('[data-end-progress]').textContent = `${done} of ${chapters.length} ${noun}s read`;
      const complete = done === chapters.length;
      one('#story-end').textContent = complete ? 'Every section read. The owl is impressed.' : 'Keep going';
      if (complete && !wasComplete) hop(one('[data-end-owl]')); wasComplete = complete;
    };
    buttons.forEach((button) => button.addEventListener('click', () => setRead(button.dataset.read, !read.has(button.dataset.read))));
    if ('IntersectionObserver' in window) {
      const spotlight = new IntersectionObserver((entries) => entries.forEach((entry) => entry.target.dataset.on = String(entry.isIntersecting)), { rootMargin: '-40% 0px -40% 0px' });
      all('.story-p').forEach((paragraph) => spotlight.observe(paragraph));
      const finish = new IntersectionObserver((entries) => entries.forEach((entry) => { if (entry.isIntersecting) setRead(entry.target.dataset.finish, true); }));
      all('[data-finish]').forEach((end) => finish.observe(end));
    }
    let frameId = 0;
    function frame() {
      frameId = 0; const viewport = innerHeight; const box = story.getBoundingClientRect();
      story.style.setProperty('--sp', clamp(-box.top / Math.max(1, box.height - viewport)).toFixed(4));
      if (!reduced.matches) hero.style.setProperty('--hp', clamp(scrollY / viewport).toFixed(3));
      let active = 0;
      chapters.forEach((chapter, i) => {
        const rect = chapter.getBoundingClientRect(); if (rect.top < viewport * .45) active = i;
        if (!reduced.matches && rect.bottom > -200 && rect.top < viewport + 200) chapter.style.setProperty('--p', clamp((viewport - rect.top) / (viewport + rect.height)).toFixed(3));
      });
      one('[data-active-title]').textContent = `${String(active + 1).padStart(2,'0')} · ${one('h2', chapters[active]).textContent}`;
    }
    const queue = () => { if (!frameId) frameId = requestAnimationFrame(frame); };
    window.addEventListener('scroll', queue, { passive: true }); window.addEventListener('resize', queue, { passive: true }); frame();
    function tilt(el, book = false) {
      const target = book ? el.closest('.w-cover') : el;
      const move = (event) => {
        if (reduced.matches) return;
        const rect = target.getBoundingClientRect(); const x = (event.clientX - rect.left) / rect.width - .5; const y = (event.clientY - rect.top) / rect.height - .5;
        if (book) { el.style.setProperty('--ry', `${x * 40}deg`); el.style.setProperty('--rx', `${-y * 30}deg`); }
        else el.style.transform = `perspective(800px) rotateY(${x * 14}deg) rotateX(${-y * 10}deg)`;
      };
      const reset = () => { el.style.removeProperty('--ry'); el.style.removeProperty('--rx'); el.style.removeProperty('transform'); };
      target.addEventListener('pointermove', move, { passive: true });
      target.addEventListener('pointerdown', (event) => { if (event.pointerType === 'touch') move(event); }, { passive: true });
      target.addEventListener('pointerleave', reset);
      target.addEventListener('pointercancel', reset);
      target.addEventListener('pointerup', (event) => { if (event.pointerType === 'touch') reset(); });
    }
    tilt(one('[data-book]'), true); all('.w-phone').forEach((phone) => tilt(phone));
    const platform = one('[data-platform]');
    function animate(el, delay) {
      [...el.children].forEach((child, i) => child.style.setProperty('--pop-delay', `${i * delay}ms`));
      replay(el, 'pop');
    }
    if (platform) animate(one('#platform-panel'), 45);
    if (platform) tabs(platform, '[data-platform-tab]', (button) => {
      const selected = button.dataset.platformTab; const browser = selected === 'browser';
      platform.classList.toggle('browser', browser); one('.w-switch', platform).classList.toggle('browser', browser);
      all('[data-platform-text]', platform).forEach((p) => p.textContent = p.dataset[selected]);
      const panel = one('#platform-panel'); panel.setAttribute('aria-labelledby', button.id); animate(panel, 45);
    });
    const ladder = one('[data-ladder]');
    if (ladder) animate(one('#ladder-panel'), 70);
    if (ladder) tabs(ladder, '[data-step]', (button) => {
      one('[data-step-android]', ladder).textContent = button.dataset.android; one('[data-step-browser]', ladder).textContent = button.dataset.browser;
      const panel = one('#ladder-panel'); panel.setAttribute('aria-labelledby', button.id); animate(panel, 70);
    });
  }
  render();
})();
