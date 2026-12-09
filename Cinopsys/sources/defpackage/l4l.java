package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class l4l extends gok {
    private static final l4l zzg;
    private int zzb;
    private String zzd = "";
    private sok zze = kpk.w;
    private boolean zzf;

    static {
        l4l l4lVar = new l4l();
        zzg = l4lVar;
        gok.o(l4l.class, l4lVar);
    }

    @Override // defpackage.gok
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new lpk(zzg, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b\u0003ဇ\u0001", new Object[]{"zzb", "zzd", "zze", y4l.class, "zzf"});
        }
        if (i2 == 3) {
            return new l4l();
        }
        if (i2 == 4) {
            return new c3l(zzg);
        }
        if (i2 == 5) {
            return zzg;
        }
        if (i2 != 6) {
            return null;
        }
        return gok.m(l4l.class);
    }

    public final String t() {
        return this.zzd;
    }
}
