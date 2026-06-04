package com.reklam.reklam_ajansi.strategy;

public class FaturaHesaplayici {
    // İçinde bir strateji barındırır
    private IndirimStratejisi strateji;

    // Varsayılan olarak indirimsiz başlar
    public FaturaHesaplayici() {
        this.strateji = new IndirimYokStratejisi();
    }

    // Çalışma zamanında (Run-time) stratejiyi değiştirmemizi sağlar (Tak-Çıkar)
    public void setStrateji(IndirimStratejisi strateji) {
        this.strateji = strateji;
    }

    // Seçili stratejiye göre net ödenecek tutarı hesaplar
    public double netTutarHesapla(double tutar) {
        return strateji.indirimUygula(tutar);
    }
}