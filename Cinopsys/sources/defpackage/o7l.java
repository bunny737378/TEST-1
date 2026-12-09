package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class o7l extends a1l {
    private static final o7l zzb;
    private int zzd;
    private boolean zze;
    private boolean zzf;

    static {
        o7l o7lVar = new o7l();
        zzb = o7lVar;
        a1l.f(o7l.class, o7lVar);
    }

    @Override // defpackage.a1l
    public final Object j(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new v3l(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new o7l();
        }
        if (i2 == 4) {
            return new vxk((byte) 6);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
