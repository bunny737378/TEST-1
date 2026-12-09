package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class u4l extends gok {
    private static final u4l zzd;
    private sok zzb = kpk.w;

    static {
        u4l u4lVar = new u4l();
        zzd = u4lVar;
        gok.o(u4l.class, u4lVar);
    }

    @Override // defpackage.gok
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new lpk(zzd, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"zzb"});
        }
        if (i2 == 3) {
            return new u4l();
        }
        if (i2 == 4) {
            return new c3l(zzd);
        }
        if (i2 == 5) {
            return zzd;
        }
        if (i2 != 6) {
            return null;
        }
        return gok.m(u4l.class);
    }
}
