package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class g8l extends a1l {
    private static final g8l zzb;
    private int zzd;
    private int zzf;
    private l1l zze = q3l.w;
    private String zzg = "";

    static {
        g8l g8lVar = new g8l();
        zzb = g8lVar;
        a1l.f(g8l.class, g8lVar);
    }

    @Override // defpackage.a1l
    public final Object j(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new v3l(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001a\u0002င\u0000\u0003ဈ\u0001", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new g8l();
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
