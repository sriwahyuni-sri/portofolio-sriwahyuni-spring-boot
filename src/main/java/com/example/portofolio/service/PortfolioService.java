package com.example.portofolio.service;

import com.example.portofolio.model.*;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class PortfolioService {

    private final Profile profile;
    private final List<Education> educations = new ArrayList<>();
    private final List<Experience> experiences = new ArrayList<>();
    private final List<Skill> skills = new ArrayList<>();
    private final List<Project> projects = new ArrayList<>();
    private final List<ContactMessage> messages = new ArrayList<>();

    private final AtomicLong projectIdGen = new AtomicLong(1);
    private final AtomicLong messageIdGen = new AtomicLong(1);

    public PortfolioService() {
        this.profile = new Profile(
                "Sri Wahyuni",
                "202515026 • Angkatan 2025",
                "D4 Teknologi Rekayasa Perangkat Lunak",
                "/img/pp1.jpeg",
                "Mahasiswa D4 Teknologi Rekayasa Perangkat Lunak yang berfokus pada pengembangan backend Java/Spring Boot, antarmuka web, serta pengujian REST API menggunakan HTTPie, dan berpengalaman dalam kepanitiaan serta organisasi kampus.",
                "sriwahyunish1202@gmail.com",
                "https://github.com/sriwahyuni-sri",
                "https://www.linkedin.com/in/sriwahyuni-wahsri",
                "https://www.instagram.com/wahssriy"
        );

        educations.add(new Education(
                "Politeknik Kelapa Sawit Citra Widya Edukasi",
                "D4 Teknologi Rekayasa Perangkat Lunak",
                "Sep 2025 - Sekarang",
                "Fokus pada rekayasa perangkat lunak, REST API, dan inovasi teknologi kampus.",
                "Jl. Gapura No. 8, Cibuntu, Cibitung, Kabupaten Bekasi 17520, Jawa Barat",
                -6.2654,
                107.0998,
                "Politeknik+Kelapa+Sawit+Citra+Widya+Edukasi+Bekasi"
        ));
        educations.add(new Education(
                "SMA Negeri 1 Lubuk Basung",
                "Informatika, Matematika, Fisika, Ekonomi, Bahasa Inggris",
                "Jul 2022 - 2025",
                "Mengembangkan dasar logika, sains, kepemimpinan OSIS, dan dokumentasi multimedia.",
                "Lubuk Basung, Kabupaten Agam, Sumatera Barat",
                -0.2147,
                100.0029,
                "SMA+Negeri+1+Lubuk+Basung+Agam"
        ));

        experiences.add(new Experience(
                "Staf Kewirausahaan (Kwu)",
                "HIMA TRPL",
                "2025 – Sekarang",
                "ORGANISASI",
                List.of(
                        "Mendorong inisiatif kreatif lintas divisi yang menghasilkan pendapatan berkelanjutan."
                )
        ));
        experiences.add(new Experience(
                "Koordinator Kewirausahaan",
                "OSIS",
                "Masa SMA",
                "ORGANISASI",
                List.of(
                        "Merancang dan mengeksekusi program kerja kewirausahaan serta kegiatan kesiswaan sekolah."
                )
        ));
        experiences.add(new Experience(
                "Sekretaris 2",
                "SMANSA Multimedia",
                "Masa SMA",
                "ORGANISASI",
                List.of(
                        "Mengelola administrasi, dokumentasi, dan publikasi visual pada berbagai agenda sekolah."
                )
        ));
        experiences.add(new Experience(
                "Anggota Divisi Humas & Sponsorship",
                "TRPL NETTAS 2026",
                "2026",
                "KEPANITIAAN",
                List.of(
                        "Menjalin kerja sama sponsor dan mitra eksternal untuk mendukung pendanaan acara."
                )
        ));
        experiences.add(new Experience(
                "Anggota Divisi Acara (MC & Moderator)",
                "PEMIRA Politeknik Kelapa Sawit Citra Widya Edukasi 2026",
                "2026",
                "KEPANITIAAN",
                List.of(
                        "Menyusun konsep, rundown, dan tata tertib debat bersama panelis serta Bawaslu kampus.",
                        "Memandu jalannya orasi dan debat kandidat secara tertib dan komunikatif."
                )
        ));
        experiences.add(new Experience(
                "Anggota Divisi Fungame",
                "Matrikulasi TRPL 2026",
                "2026",
                "KEPANITIAAN",
                List.of(
                        "Merancang dan memandu sesi permainan interaktif untuk adaptasi mahasiswa baru."
                )
        ));
        experiences.add(new Experience(
                "Anggota Divisi Dana Usaha",
                "Acara NETTAS 2025 (TRPL)",
                "2025",
                "KEPANITIAAN",
                List.of(
                        "Mendukung penggalangan dana acara melalui proyek usaha."
                )
        ));

        skills.add(new Skill(1L, "Design Grafis", "intermediate", 83));
        skills.add(new Skill(2L, "Photography", "intermediate", 80));
        skills.add(new Skill(3L, "HTML, CSS & Thymeleaf", "intermediate", 78));
        skills.add(new Skill(4L, "Microsoft Office Suite ", "advanced", 90));
        skills.add(new Skill(5L, "Git & GitHub", "intermediate", 80));
        skills.add(new Skill(6L, "Public Speaking", "advanced", 85));

        projects.add(new Project(
                projectIdGen.getAndIncrement(),
                "Sistem Smart Pemira Poltek CWE",
                "Platform E-Voting modern berbasis web yang mengedepankan privasi pemilih mutlak (Zero-Knowledge), auditabilitas kriptografi waktu-nyata (SHA-256 Hash Chaining), dan integritas hukum pemilihan mahasiswa di lingkungan kampus Politeknik Kelapa Sawit Citra Widya Edukasi.",
                "Next.js, Tailwind css, Prisma orm, Turso, Typesript"
        ));
        projects.add(new Project(
                projectIdGen.getAndIncrement(),
                "Sistem Manajemen Inventori Minimarket (Java OOP)",
                "Aplikasi pengelolaan inventori minimarket berbasis Java dengan pendekatan Object-Oriented Programming (OOP) yang memodelkan entitas barang, personel, dan staf melalui kelas terpisah (Barang, person, staff, dan main). Dirancang sebagai fondasi pencatatan stok dan peran pengguna dengan dokumentasi awal",
                "Java, VS Code, OOP"
        ));
        projects.add(new Project(
                projectIdGen.getAndIncrement(),
                "Portofolio Scrapbook Interaktif",
                "Web portofolio pribadi dengan glassmorphism, filter organisasi/panitia, dan case study modal.",
                "Spring Boot, Thymeleaf, CSS Glassmorphism, JS"
        ));
    }

    public Profile getProfile() { return profile; }
    public List<Education> getEducations() { return educations; }
    public List<Experience> getExperiences() { return experiences; }
    public List<Skill> getSkills() { return skills; }
    public List<Project> getProjects() { return projects; }

    public Optional<Project> getProjectById(Long id) {
        return projects.stream().filter(p -> p.getId().equals(id)).findFirst();
    }

    public Project addProject(Project project) {
        project.setId(projectIdGen.getAndIncrement());
        projects.add(project);
        return project;
    }

    public Optional<Project> updateProject(Long id, Project updated) {
        return getProjectById(id).map(existing -> {
            existing.setJudul(updated.getJudul());
            existing.setDeskripsi(updated.getDeskripsi());
            existing.setTeknologi(updated.getTeknologi());
            return existing;
        });
    }

    public boolean deleteProject(Long id) {
        return projects.removeIf(p -> p.getId().equals(id));
    }

    public ContactMessage saveMessage(ContactMessage message) {
        message.setId(messageIdGen.getAndIncrement());
        messages.add(message);
        return message;
    }

        public List<ContactMessage> getMessages() {
        return messages;
    }

}
