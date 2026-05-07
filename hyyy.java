<!-- JAVASCRIPT -->
  <script>
    // Custom cursor animation
    const cursor = document.getElementById('cursor');
    const ring   = document.getElementById('cursorRing');
    let mx = 0, my = 0, rx = 0, ry = 0;

    document.addEventListener('mousemove', e => { mx = e.clientX; my = e.clientY; });

    function animCursor() {
      cursor.style.transform = `translate(${mx - 6}px, ${my - 6}px)`;
      rx += (mx - rx) * 0.12;
      ry += (my - ry) * 0.12;
      ring.style.transform = `translate(${rx - 20}px, ${ry - 20}px)`;
      requestAnimationFrame(animCursor);
    }
    animCursor();

    // Scroll fade-in
    const obs = new IntersectionObserver(entries => {
      entries.forEach((e, i) => {
        if (e.isIntersecting) setTimeout(() => e.target.classList.add('visible'), i * 80);
      });
    }, { threshold: 0.1 });
    document.querySelectorAll('.fade-up').forEach(el => obs.observe(el));

    // Cursor expand on hover
    document.querySelectorAll('button, a, .service-card, .testi-card').forEach(el => {
      el.addEventListener('mouseenter', () => {
        ring.style.width  = '64px';
        ring.style.height = '64px';
        ring.style.borderColor = 'rgba(200,255,0,0.6)';
      });
      el.addEventListener('mouseleave', () => {
        ring.style.width  = '40px';
        ring.style.height = '40px';
        ring.style.borderColor = 'rgba(200,255,0,1)';
      });
    });
  </script>
