package ENTITY;

public class QLBoPhan {
    private String MaBoPhan;
    private String TenBoPhan;
    private String GhiChu;

    public QLBoPhan() {
    }

    public QLBoPhan(String MaBoPhan, String TenBoPhan, String GhiChu) {
        this.MaBoPhan = MaBoPhan;
        this.TenBoPhan = TenBoPhan;
        this.GhiChu = GhiChu;
    }

    public String getMaBoPhan() {
        return MaBoPhan;
    }

    public void setMaBoPhan(String MaBoPhan) {
        this.MaBoPhan = MaBoPhan;
    }

    public String getTenBoPhan() {
        return TenBoPhan;
    }

    public void setTenBoPhan(String TenBoPhan) {
        this.TenBoPhan = TenBoPhan;
    }

    public String getGhiChu() {
        return GhiChu;
    }

    public void setGhiChu(String GhiChu) {
        this.GhiChu = GhiChu;
    }
}

