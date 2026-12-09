// [포트폴리오 꾸미기] 상세 페이지 : 카드 스크롤 등장 애니메이션
(function () {
    var items = document.querySelectorAll('.reveal');
    if (!('IntersectionObserver' in window)) {
        items.forEach(function (n) { n.classList.add('is-visible'); });
        return;
    }
    var io = new IntersectionObserver(function (entries) {
        entries.forEach(function (e) {
            if (e.isIntersecting) {
                var t = e.target;
                t.classList.add('is-visible');
                io.unobserve(t);
                setTimeout(function () { t.style.transitionDelay = '0s'; }, 1000); // 이후 hover 는 지연 없이
            }
        });
    }, { threshold: 0.12 });
    items.forEach(function (n, idx) {
        n.style.transitionDelay = (idx % 2) * 0.12 + 's';
        io.observe(n);
    });
})();
