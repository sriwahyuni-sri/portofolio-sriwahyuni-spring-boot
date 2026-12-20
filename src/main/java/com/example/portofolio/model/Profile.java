package com.example.portofolio.model;

public class Profile {
    private String nama;
    private String nim;
    private String programStudi;
    private String fotoUrl;
    private String deskripsiSingkat;
    private String email;
    private String githubUrl;
    private String linkedinUrl;
    private String instagramUrl;

    public Profile(String nama, String nim, String programStudi, String fotoUrl,
                   String deskripsiSingkat, String email, String githubUrl, String linkedinUrl, String instagramUrl) {
        this.nama = nama;
        this.nim = nim;
        this.programStudi = programStudi;
        this.fotoUrl = fotoUrl;
        this.deskripsiSingkat = deskripsiSingkat;
        this.email = email;
        this.githubUrl = githubUrl;
        this.linkedinUrl = linkedinUrl;
        this.instagramUrl = instagramUrl;
    }

    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }
    public String getNim() { return nim; }
    public void setNim(String nim) { this.nim = nim; }
    public String getProgramStudi() { return programStudi; }
    public void setProgramStudi(String programStudi) { this.programStudi = programStudi; }
    public String getFotoUrl() { return fotoUrl; }
    public void setFotoUrl(String fotoUrl) { this.fotoUrl = fotoUrl; }
    public String getDeskripsiSingkat() { return deskripsiSingkat; }
    public void setDeskripsiSingkat(String deskripsiSingkat) { this.deskripsiSingkat = deskripsiSingkat; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getGithubUrl() { return githubUrl; }
    public void setGithubUrl(String githubUrl) { this.githubUrl = githubUrl; }
    public String getLinkedinUrl() { return linkedinUrl; }
    public void setLinkedinUrl(String linkedinUrl) { this.linkedinUrl = linkedinUrl; }
    public String getInstagramUrl() { return instagramUrl; }
    public void setInstagramUrl(String instagramUrl) { this.instagramUrl = instagramUrl; }
}