package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class nyk extends a1l {
    private static final nyk zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private String zzg = "";
    private String zzh = "";
    private String zzi = "";
    private String zzj = "";

    static {
        nyk nykVar = new nyk();
        zzb = nykVar;
        a1l.f(nyk.class, nykVar);
    }

    public static myk q() {
        return (myk) zzb.k();
    }

    public static /* synthetic */ void r(nyk nykVar, String str) {
        nykVar.zzd |= 4;
        nykVar.zzg = str;
    }

    public static /* synthetic */ void s(nyk nykVar, String str) {
        str.getClass();
        nykVar.zzd |= 16;
        nykVar.zzi = str;
    }

    public static /* synthetic */ void t(nyk nykVar, String str) {
        str.getClass();
        nykVar.zzd |= 32;
        nykVar.zzj = str;
    }

    public static /* synthetic */ void u(nyk nykVar) {
        nykVar.zzd |= 8;
        nykVar.zzh = "9.1.0";
    }

    public static /* synthetic */ void v(nyk nykVar) {
        nykVar.zzd |= 1;
        nykVar.zze = 24;
    }

    @Override // defpackage.a1l
    public final Object j(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new v3l(zzb, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဈ\u0005", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i2 == 3) {
            return new nyk();
        }
        if (i2 == 4) {
            return new myk(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
