package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class c9l extends a1l {
    private static final c9l zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private long zzg;
    private boolean zzh;
    private int zzi;
    private int zzj;

    static {
        c9l c9lVar = new c9l();
        zzb = c9lVar;
        a1l.f(c9l.class, c9lVar);
    }

    public static z8l q() {
        return (z8l) zzb.k();
    }

    public static /* synthetic */ void r(c9l c9lVar, boolean z) {
        c9lVar.zzd |= 8;
        c9lVar.zzh = z;
    }

    public static /* synthetic */ void s(c9l c9lVar) {
        c9lVar.zzd |= 16;
        c9lVar.zzi = 0;
    }

    public static /* synthetic */ void t(c9l c9lVar, long j) {
        c9lVar.zzd |= 4;
        c9lVar.zzg = j;
    }

    public static /* synthetic */ void u(c9l c9lVar, int i) {
        c9lVar.zzd |= 32;
        c9lVar.zzj = i;
    }

    public static /* synthetic */ void v(c9l c9lVar) {
        c9lVar.zzd |= 2;
        c9lVar.zzf = true;
    }

    @Override // defpackage.a1l
    public final Object j(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new v3l(zzb, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003ဂ\u0002\u0004ဇ\u0003\u0005င\u0004\u0006င\u0005", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i2 == 3) {
            return new c9l();
        }
        if (i2 == 4) {
            return new z8l(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
