package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class p8l extends a1l {
    private static final p8l zzb;
    private int zzd;
    private int zze;

    static {
        p8l p8lVar = new p8l();
        zzb = p8lVar;
        a1l.f(p8l.class, p8lVar);
    }

    public static l8l q() {
        return (l8l) zzb.k();
    }

    public static /* synthetic */ void r(p8l p8lVar, int i) {
        p8lVar.zze = i - 1;
        p8lVar.zzd |= 1;
    }

    @Override // defpackage.a1l
    public final Object j(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new v3l(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", tyk.f});
        }
        if (i2 == 3) {
            return new p8l();
        }
        if (i2 == 4) {
            return new l8l(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
