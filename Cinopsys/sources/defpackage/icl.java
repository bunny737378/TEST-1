package defpackage;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class icl extends gok {
    private static final icl zzi;
    private int zzb;
    private long zzg;
    private apk zzh = apk.t;
    private String zzd = "";
    private onk zze = onk.t;
    private String zzf = "";

    static {
        icl iclVar = new icl();
        zzi = iclVar;
        gok.o(icl.class, iclVar);
    }

    public static icl A() {
        return zzi;
    }

    public static icl z(gj2 gj2Var, aok aokVar) throws vok {
        gok gokVarD = gok.d(zzi, gj2Var, aokVar);
        gok.r(gokVarD);
        return (icl) gokVarD;
    }

    @Override // defpackage.gok
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new lpk(zzi, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0001\u0000\u0000\u0001ဈ\u0000\u0002ည\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u00052", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", new zok(ypk.u, ypk.w, bcl.A())});
        }
        if (i2 == 3) {
            return new icl();
        }
        if (i2 == 4) {
            return new c3l(zzi);
        }
        if (i2 == 5) {
            return zzi;
        }
        if (i2 != 6) {
            return null;
        }
        return gok.m(icl.class);
    }

    public final String t() {
        return this.zzd;
    }

    public final onk u() {
        return this.zze;
    }

    public final String v() {
        return this.zzf;
    }

    public final long w() {
        return this.zzg;
    }

    public final int x() {
        return this.zzh.size();
    }

    public final Map y() {
        return Collections.unmodifiableMap(this.zzh);
    }
}
