package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class z7l extends a1l {
    private static final z7l zzb;
    private int zzd;
    private l1l zze = q3l.f();
    private String zzf = "";
    private boolean zzg;

    static {
        z7l z7lVar = new z7l();
        zzb = z7lVar;
        a1l.f(z7l.class, z7lVar);
    }

    public static z7l r() {
        return zzb;
    }

    public static /* synthetic */ void s(z7l z7lVar, boolean z) {
        z7lVar.zzd |= 2;
        z7lVar.zzg = z;
    }

    @Override // defpackage.a1l
    public final Object j(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new v3l(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဇ\u0001", new Object[]{"zzd", "zze", x7l.class, "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new z7l();
        }
        if (i2 == 4) {
            return new w7l();
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
