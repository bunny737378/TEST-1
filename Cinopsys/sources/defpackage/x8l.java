package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class x8l extends a1l {
    private static final x8l zzb;
    private int zzd;
    private int zze;

    static {
        x8l x8lVar = new x8l();
        zzb = x8lVar;
        a1l.f(x8l.class, x8lVar);
    }

    public static x8l r() {
        return zzb;
    }

    @Override // defpackage.a1l
    public final Object j(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new v3l(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", tyk.g});
        }
        if (i2 == 3) {
            return new x8l();
        }
        if (i2 == 4) {
            return new vxk((byte) 9);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
