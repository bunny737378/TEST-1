package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class kyk extends a1l {
    private static final kyk zzb;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        kyk kykVar = new kyk();
        zzb = kykVar;
        a1l.f(kyk.class, kykVar);
    }

    public static kyk r(byte[] bArr) {
        return (kyk) a1l.o(zzb, bArr);
    }

    @Override // defpackage.a1l
    public final Object j(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new v3l(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new kyk();
        }
        if (i2 == 4) {
            return new vxk(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }

    public final int q() {
        return this.zze;
    }

    public final String s() {
        return this.zzf;
    }
}
