package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class x7l extends a1l {
    private static final x7l zzb;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        x7l x7lVar = new x7l();
        zzb = x7lVar;
        a1l.f(x7l.class, x7lVar);
    }

    @Override // defpackage.a1l
    public final Object j(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new v3l(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", tyk.e, "zzf"});
        }
        if (i2 == 3) {
            return new x7l();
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
