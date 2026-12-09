package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class y4l extends gok {
    private static final y4l zzf;
    private int zzb;
    private String zzd = "";
    private String zze = "";

    static {
        y4l y4lVar = new y4l();
        zzf = y4lVar;
        gok.o(y4l.class, y4lVar);
    }

    @Override // defpackage.gok
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new lpk(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i2 == 3) {
            return new y4l();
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
        return gok.m(y4l.class);
    }
}
