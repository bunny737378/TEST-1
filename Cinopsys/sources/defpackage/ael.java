package defpackage;

import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class ael extends gok {
    private static final ael zzk;
    private int zzb;
    private boolean zze;
    private int zzg;
    private boolean zzh;
    private boolean zzi;
    private boolean zzj;
    private String zzd = "";
    private sok zzf = kpk.w;

    static {
        ael aelVar = new ael();
        zzk = aelVar;
        gok.o(ael.class, aelVar);
    }

    public static ael v(InputStream inputStream, aok aokVar) throws vok {
        gok gokVarD = gok.d(zzk, gj2.G(inputStream), aokVar);
        gok.r(gokVarD);
        return (ael) gokVarD;
    }

    @Override // defpackage.gok
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new lpk(zzk, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003\u001a\u0004᠌\u0002\u0005ဇ\u0003\u0006ဇ\u0005\u0007ဇ\u0004", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", dnk.a, "zzh", "zzj", "zzi"});
        }
        if (i2 == 3) {
            return new ael();
        }
        if (i2 == 4) {
            return new c3l(zzk);
        }
        if (i2 == 5) {
            return zzk;
        }
        if (i2 != 6) {
            return null;
        }
        return gok.m(ael.class);
    }

    public final String t() {
        return this.zzd;
    }

    public final boolean u() {
        return this.zze;
    }
}
