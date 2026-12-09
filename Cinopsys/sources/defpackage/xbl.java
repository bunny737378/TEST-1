package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class xbl extends gok {
    private static final xbl zzk;
    private int zzb;
    private String zzd = "";
    private onk zze = onk.t;
    private String zzf = "";
    private sok zzg;
    private sok zzh;
    private boolean zzi;
    private long zzj;

    static {
        xbl xblVar = new xbl();
        zzk = xblVar;
        gok.o(xbl.class, xblVar);
    }

    public xbl() {
        kpk kpkVar = kpk.w;
        this.zzg = kpkVar;
        this.zzh = kpkVar;
    }

    public static vbl z() {
        return (vbl) zzk.j();
    }

    public final /* synthetic */ void A(String str) {
        Objects.requireNonNull(str);
        this.zzb |= 1;
        this.zzd = str;
    }

    public final /* synthetic */ void B(nnk nnkVar) {
        Objects.requireNonNull(nnkVar);
        this.zzb |= 2;
        this.zze = nnkVar;
    }

    public final /* synthetic */ void C(String str) {
        Objects.requireNonNull(str);
        this.zzb |= 4;
        this.zzf = str;
    }

    public final void D(bcl bclVar) {
        sok sokVarN = this.zzg;
        if (!((jnk) sokVarN).q) {
            sokVarN = sokVarN.n(sokVarN.size() << 1);
            this.zzg = sokVarN;
        }
        sokVarN.add(bclVar);
    }

    public final void E(String str) {
        Objects.requireNonNull(str);
        sok sokVarN = this.zzh;
        if (!((jnk) sokVarN).q) {
            sokVarN = sokVarN.n(sokVarN.size() << 1);
            this.zzh = sokVarN;
        }
        sokVarN.add(str);
    }

    public final /* synthetic */ void F(boolean z) {
        this.zzb |= 8;
        this.zzi = z;
    }

    public final /* synthetic */ void G(long j) {
        this.zzb |= 16;
        this.zzj = j;
    }

    @Override // defpackage.gok
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new lpk(zzk, "\u0004\u0007\u0000\u0001\u0001\t\u0007\u0000\u0002\u0000\u0001ဈ\u0002\u0002ဈ\u0000\u0003ည\u0001\u0004\u001b\u0005\u001a\bဇ\u0003\tဂ\u0004", new Object[]{"zzb", "zzf", "zzd", "zze", "zzg", bcl.class, "zzh", "zzi", "zzj"});
        }
        if (i2 == 3) {
            return new xbl();
        }
        if (i2 == 4) {
            return new vbl(zzk);
        }
        if (i2 == 5) {
            return zzk;
        }
        if (i2 != 6) {
            return null;
        }
        return gok.m(xbl.class);
    }

    public final String t() {
        return this.zzd;
    }

    public final boolean u() {
        return (this.zzb & 2) != 0;
    }

    public final onk v() {
        return this.zze;
    }

    public final String w() {
        return this.zzf;
    }

    public final sok x() {
        return this.zzg;
    }

    public final long y() {
        return this.zzj;
    }
}
