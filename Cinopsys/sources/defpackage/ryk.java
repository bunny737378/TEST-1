package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ryk extends a1l {
    private static final ryk zzb;
    private int zzd;
    private String zze = "";

    static {
        ryk rykVar = new ryk();
        zzb = rykVar;
        a1l.f(ryk.class, rykVar);
    }

    @Override // defpackage.a1l
    public final Object j(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new v3l(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new ryk();
        }
        if (i2 == 4) {
            return new vxk(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
