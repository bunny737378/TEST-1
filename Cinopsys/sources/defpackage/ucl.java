package defpackage;

import java.io.FileInputStream;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ucl extends gok {
    private static final ook zzk = new gyk((byte) 15);
    private static final ucl zzq;
    private int zzb;
    private boolean zze;
    private long zzg;
    private sok zzh;
    private sok zzi;
    private nok zzj;
    private wcl zzl;
    private boolean zzm;
    private boolean zzn;
    private scl zzo;
    private boolean zzp;
    private onk zzd = onk.t;
    private String zzf = "";

    static {
        ucl uclVar = new ucl();
        zzq = uclVar;
        gok.o(ucl.class, uclVar);
    }

    public ucl() {
        kpk kpkVar = kpk.w;
        this.zzh = kpkVar;
        this.zzi = kpkVar;
        this.zzj = hok.w;
    }

    public static ucl H(FileInputStream fileInputStream, aok aokVar) throws vok {
        gok gokVarD = gok.d(zzq, gj2.G(fileInputStream), aokVar);
        gok.r(gokVarD);
        return (ucl) gokVarD;
    }

    public static tcl I() {
        return (tcl) zzq.j();
    }

    public static ucl J() {
        return zzq;
    }

    public final pok A() {
        return new pok(this.zzj, zzk);
    }

    public final boolean B() {
        return (this.zzb & 16) != 0;
    }

    public final wcl C() {
        wcl wclVar = this.zzl;
        return wclVar == null ? wcl.v() : wclVar;
    }

    public final boolean D() {
        return this.zzm;
    }

    public final boolean E() {
        return this.zzn;
    }

    public final scl F() {
        scl sclVar = this.zzo;
        return sclVar == null ? scl.t() : sclVar;
    }

    public final boolean G() {
        return this.zzp;
    }

    public final /* synthetic */ void K(long j) {
        this.zzb |= 8;
        this.zzg = j;
    }

    @Override // defpackage.gok
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new lpk(zzq, "\u0004\f\u0000\u0001\u0001\r\f\u0000\u0003\u0000\u0001ည\u0000\u0002ဇ\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005\u001a\u0006\u001a\u0007ࠬ\bဉ\u0004\nဇ\u0005\u000bဇ\u0006\fဉ\u0007\rဇ\b", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", dnk.a, "zzl", "zzm", "zzn", "zzo", "zzp"});
        }
        if (i2 == 3) {
            return new ucl();
        }
        if (i2 == 4) {
            return new tcl();
        }
        if (i2 == 5) {
            return zzq;
        }
        if (i2 != 6) {
            return null;
        }
        return gok.m(ucl.class);
    }

    public final boolean t() {
        return (this.zzb & 1) != 0;
    }

    public final onk u() {
        return this.zzd;
    }

    public final boolean v() {
        return this.zze;
    }

    public final String w() {
        return this.zzf;
    }

    public final long x() {
        return this.zzg;
    }

    public final sok y() {
        return this.zzh;
    }

    public final List z() {
        return this.zzi;
    }
}
