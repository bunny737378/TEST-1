package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class l6l extends a1l {
    private static final l6l zzb;
    private int zzd;
    private int zze;
    private int zzg;
    private int zzi;
    private int zzj;
    private String zzf = "";
    private String zzh = "";

    static {
        l6l l6lVar = new l6l();
        zzb = l6lVar;
        a1l.f(l6l.class, l6lVar);
    }

    public static /* synthetic */ void q(l6l l6lVar, int i) {
        l6lVar.zzd |= 1;
        l6lVar.zze = i;
    }

    public static e6l r() {
        return (e6l) zzb.k();
    }

    public static /* synthetic */ void s(l6l l6lVar, String str) {
        l6lVar.zzd |= 8;
        l6lVar.zzh = str;
    }

    public static /* synthetic */ void t(l6l l6lVar, String str) {
        str.getClass();
        l6lVar.zzd |= 2;
        l6lVar.zzf = str;
    }

    public static /* synthetic */ void u(l6l l6lVar, int i) {
        l6lVar.zzd |= 32;
        l6lVar.zzj = i;
    }

    public static /* synthetic */ void v(l6l l6lVar, int i) {
        l6lVar.zzd |= 16;
        l6lVar.zzi = i;
    }

    public static void w(l6l l6lVar, int i) {
        l6lVar.zzg = q8k.c(i);
        l6lVar.zzd |= 4;
    }

    @Override // defpackage.a1l
    public final Object j(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new v3l(zzb, "\u0004\u0006\u0000\u0001\u0001\b\u0006\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0004᠌\u0002\u0005ဈ\u0003\u0007င\u0004\bင\u0005", new Object[]{"zzd", "zze", "zzf", "zzg", z5l.c, "zzh", "zzi", "zzj"});
        }
        if (i2 == 3) {
            return new l6l();
        }
        if (i2 == 4) {
            return new e6l(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
