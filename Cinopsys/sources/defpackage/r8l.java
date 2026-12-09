package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class r8l extends a1l {
    private static final r8l zzb;
    private int zzd;
    private l6l zze;
    private long zzf;

    static {
        r8l r8lVar = new r8l();
        zzb = r8lVar;
        a1l.f(r8l.class, r8lVar);
    }

    public static q8l q() {
        return (q8l) zzb.k();
    }

    public static /* synthetic */ void s(r8l r8lVar, l6l l6lVar) {
        r8lVar.zze = l6lVar;
        r8lVar.zzd |= 1;
    }

    public static /* synthetic */ void t(r8l r8lVar, long j) {
        r8lVar.zzd |= 2;
        r8lVar.zzf = j;
    }

    @Override // defpackage.a1l
    public final Object j(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new v3l(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new r8l();
        }
        if (i2 == 4) {
            return new q8l();
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
