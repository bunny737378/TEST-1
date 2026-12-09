package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class b5l extends gok {
    private static final b5l zzf;
    private int zzb;
    private String zzd = "";
    private String zze = "";

    static {
        b5l b5lVar = new b5l();
        zzf = b5lVar;
        gok.o(b5l.class, b5lVar);
    }

    @Override // defpackage.gok
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new lpk(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i2 == 3) {
            return new b5l();
        }
        if (i2 == 4) {
            return new z4l(zzf);
        }
        if (i2 == 5) {
            return zzf;
        }
        if (i2 != 6) {
            return null;
        }
        return gok.m(b5l.class);
    }

    public final String t() {
        return this.zzd;
    }

    public final String u() {
        return this.zze;
    }

    public final /* synthetic */ void v(String str) {
        this.zzb |= 1;
        this.zzd = str;
    }

    public final /* synthetic */ void w(String str) {
        this.zzb |= 2;
        this.zze = str;
    }
}
