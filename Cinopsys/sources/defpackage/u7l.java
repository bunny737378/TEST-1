package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class u7l extends a1l {
    private static final u7l zzb;
    private int zzd;
    private int zze;

    static {
        u7l u7lVar = new u7l();
        zzb = u7lVar;
        a1l.f(u7l.class, u7lVar);
    }

    public static q7l q() {
        return (q7l) zzb.k();
    }

    public static /* synthetic */ void s(u7l u7lVar, int i) {
        u7lVar.zze = i - 1;
        u7lVar.zzd |= 1;
    }

    @Override // defpackage.a1l
    public final Object j(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new v3l(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", tyk.d});
        }
        if (i2 == 3) {
            return new u7l();
        }
        if (i2 == 4) {
            return new q7l();
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
