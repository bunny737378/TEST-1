package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class c5l extends gok {
    private static final c5l zzi;
    private int zzb;
    private int zzg;
    private String zzd = "";
    private String zze = "";
    private String zzf = "";
    private String zzh = "";

    static {
        c5l c5lVar = new c5l();
        zzi = c5lVar;
        gok.o(c5l.class, c5lVar);
    }

    public static c5l v() {
        return zzi;
    }

    @Override // defpackage.gok
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new lpk(zzi, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004င\u0003\u0005ဈ\u0004", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new c5l();
        }
        if (i2 == 4) {
            return new c3l(zzi);
        }
        if (i2 == 5) {
            return zzi;
        }
        if (i2 != 6) {
            return null;
        }
        return gok.m(c5l.class);
    }

    public final int t() {
        return this.zzg;
    }

    public final String u() {
        return this.zzh;
    }
}
