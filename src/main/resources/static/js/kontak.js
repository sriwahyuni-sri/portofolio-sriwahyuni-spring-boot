document.addEventListener("DOMContentLoaded", () => {
    const maps = [];

    // 1. Inisialisasi Peta Leaflet untuk setiap riwayat pendidikan
    if (typeof L !== "undefined") {
        document.querySelectorAll(".edu-map").forEach((el) => {
            const lat = parseFloat(el.getAttribute("data-lat"));
            const lng = parseFloat(el.getAttribute("data-lng"));
            const title = el.getAttribute("data-title") || "Lokasi Pendidikan";

            if (!Number.isNaN(lat) && !Number.isNaN(lng)) {
                const map = L.map(el.id, { scrollWheelZoom: false }).setView([lat, lng], 15);
                L.tileLayer("https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png", {
                    attribution: "&copy; OpenStreetMap contributors"
                }).addTo(map);
                L.marker([lat, lng]).addTo(map).bindPopup(`<strong>${title}</strong>`).openPopup();
                maps.push(map);
            }
        });
    }

    // Toggle tampilkan/sembunyikan peta
    document.querySelectorAll("[data-map-toggle]").forEach((btn) => {
        btn.addEventListener("click", () => {
            const boxId = btn.getAttribute("data-map-toggle");
            const box = document.getElementById(boxId);
            if (!box) return;
            const isHidden = box.classList.toggle("is-hidden");
            btn.textContent = isHidden ? "Tampilkan Peta" : "Sembunyikan Peta";
            if (!isHidden) {
                setTimeout(() => maps.forEach((m) => m.invalidateSize()), 160);
            }
        });
    });

    // 2. Scroll Reveal Animation
    const observer = new IntersectionObserver((entries) => {
        entries.forEach((entry) => {
            if (entry.isIntersecting) {
                entry.target.classList.add("visible");
                entry.target.querySelectorAll(".progress-fill").forEach((bar) => {
                    const targetWidth = bar.getAttribute("data-width");
                    setTimeout(() => { bar.style.width = targetWidth; }, 150);
                });
                maps.forEach((m) => setTimeout(() => m.invalidateSize(), 250));
            }
        });
    }, { threshold: 0.12 });

    document.querySelectorAll(".reveal").forEach((el) => observer.observe(el));

    // 3. Filter Experience (Semua / Organisasi / Kepanitiaan)
    const tabBtns = document.querySelectorAll(".tab-btn[data-filter]");
    const expCards = document.querySelectorAll(".exp-card[data-category]");
    tabBtns.forEach((btn) => {
        btn.addEventListener("click", () => {
            const filter = btn.getAttribute("data-filter");
            tabBtns.forEach((b) => b.classList.toggle("active", b === btn));
            expCards.forEach((card) => {
                const match = filter === "ALL" || card.getAttribute("data-category") === filter;
                card.style.display = match ? "" : "none";
            });
        });
    });

    // 4. Copy Email to Clipboard
    const copyBtn = document.getElementById("copyEmailBtn");
    if (copyBtn) {
        copyBtn.addEventListener("click", async () => {
            const email = copyBtn.getAttribute("data-email") || "";
            if (!email) return;
            try {
                await navigator.clipboard.writeText(email);
                const prev = copyBtn.textContent;
                copyBtn.textContent = "Email Tersalin ✓";
                setTimeout(() => { copyBtn.textContent = prev; }, 1800);
            } catch (_) {
                copyBtn.textContent = email;
            }
        });
    }

    // 5. Case Study Modal
    const modal = document.getElementById("caseStudyModal");
    document.querySelectorAll("[data-open-cs]").forEach((btn) => {
        btn.addEventListener("click", () => {
            document.getElementById("csTitle").textContent = btn.getAttribute("data-title") || "";
            document.getElementById("csTech").textContent = btn.getAttribute("data-tech") || "";
            document.getElementById("csProblem").textContent = btn.getAttribute("data-problem") || "";
            document.getElementById("csSolution").textContent = btn.getAttribute("data-solution") || "";
            document.getElementById("csChallenge").textContent = btn.getAttribute("data-challenge") || "";
            document.getElementById("csImpact").textContent = btn.getAttribute("data-impact") || "";
            modal?.classList.add("is-open");
            modal?.setAttribute("aria-hidden", "false");
        });
    });
    document.querySelectorAll("[data-close-modal]").forEach((el) => {
        el.addEventListener("click", () => {
            modal?.classList.remove("is-open");
            modal?.setAttribute("aria-hidden", "true");
        });
    });

    // 6. Highlight menu navigasi aktif saat scroll
    const navPills = document.querySelectorAll(".nav-pill");
    const sectionIds = ["about-me", "my-journey", "experience", "keahlian", "projects", "contact-me"];

    const updateActiveNav = () => {
        let currentId = sectionIds[0];
        sectionIds.forEach((id) => {
            const sec = document.getElementById(id);
            if (sec && sec.getBoundingClientRect().top <= 180) {
                currentId = id;
            }
        });
        navPills.forEach((pill) => {
            pill.classList.toggle("active", pill.getAttribute("href") === "#" + currentId);
        });
    };

    window.addEventListener("scroll", updateActiveNav, { passive: true });
    updateActiveNav();

    // 7. Submit Formulir Kontak ke POST /api/contact
    const form = document.getElementById("contactForm");
    const statusBox = document.getElementById("formStatus");

    form.addEventListener("submit", async (e) => {
        e.preventDefault();
        statusBox.textContent = "Mengirim pesan...";
        statusBox.classList.remove("error");

        const payload = {
            nama: document.getElementById("nama").value.trim(),
            email: document.getElementById("email").value.trim(),
            pesan: document.getElementById("pesan").value.trim()
        };

        try {
            const res = await fetch("/api/contact", {
                method: "POST",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify(payload)
            });

            const data = await res.json();
            if (res.ok) {
                statusBox.textContent = "✔ " + data.message;
                form.reset();
            } else {
                statusBox.textContent = "✖ Gagal mengirim. Periksa kembali isian nama, email, dan pesan.";
                statusBox.classList.add("error");
            }
        } catch (err) {
            statusBox.textContent = "✖ Terjadi kesalahan jaringan.";
            statusBox.classList.add("error");
        }
    });
});

const slides = document.querySelectorAll(".bg-slide");
if (slides.length > 1) {
    let currentSlide = 0;
    setInterval(() => {
        slides[currentSlide].classList.remove("active");
        currentSlide = (currentSlide + 1) % slides.length;
        slides[currentSlide].classList.add("active");
    }, 5000);
}
