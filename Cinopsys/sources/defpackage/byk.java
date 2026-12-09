package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class byk extends a1l {
    private static final byk zzb;
    private int zzd;
    private ryk zze;
    private ryk zzf;
    private int zzg;

    static {
        byk bykVar = new byk();
        zzb = bykVar;
        a1l.f(byk.class, bykVar);
    }

    @Override // defpackage.a1l
    public final Object j(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new v3l(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003᠌\u0002", new Object[]{"zzd", "zze", "zzf", "zzg", tyk.b});
        }
        if (i2 == 3) {
            return new byk();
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
