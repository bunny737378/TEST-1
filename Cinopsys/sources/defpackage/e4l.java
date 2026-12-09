package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class e4l extends gok {
    private static final e4l zzf;
    private int zzb;
    private String zzd = "";
    private String zze = "";

    static {
        e4l e4lVar = new e4l();
        zzf = e4lVar;
        gok.o(e4l.class, e4lVar);
    }

    @Override // defpackage.gok
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new lpk(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i2 == 3) {
            return new e4l();
        }
        if (i2 == 4) {
            return new c3l(zzf);
        }
        if (i2 == 5) {
            return zzf;
        }
        if (i2 != 6) {
            return null;
        }
        return gok.m(e4l.class);
    }

    public final String t() {
        return this.zzd;
    }
}
