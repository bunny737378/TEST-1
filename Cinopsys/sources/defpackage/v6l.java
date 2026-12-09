package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class v6l extends gok {
    private static final v6l zzj;
    private int zzb;
    private long zzf;
    private float zzg;
    private double zzh;
    private String zzd = "";
    private String zze = "";
    private sok zzi = kpk.w;

    static {
        v6l v6lVar = new v6l();
        zzj = v6lVar;
        gok.o(v6l.class, v6lVar);
    }

    public static t6l F() {
        return (t6l) zzj.j();
    }

    public final float A() {
        return this.zzg;
    }

    public final boolean B() {
        return (this.zzb & 16) != 0;
    }

    public final double C() {
        return this.zzh;
    }

    public final List D() {
        return this.zzi;
    }

    public final int E() {
        return this.zzi.size();
    }

    public final /* synthetic */ void G(String str) {
        Objects.requireNonNull(str);
        this.zzb |= 1;
        this.zzd = str;
    }

    public final /* synthetic */ void H(String str) {
        Objects.requireNonNull(str);
        this.zzb |= 2;
        this.zze = str;
    }

    public final /* synthetic */ void I() {
        this.zzb &= -3;
        this.zze = zzj.zze;
    }

    public final /* synthetic */ void J(long j) {
        this.zzb |= 4;
        this.zzf = j;
    }

    public final /* synthetic */ void K() {
        this.zzb &= -5;
        this.zzf = 0L;
    }

    public final /* synthetic */ void L(double d) {
        this.zzb |= 16;
        this.zzh = d;
    }

    public final /* synthetic */ void M() {
        this.zzb &= -17;
        this.zzh = 0.0d;
    }

    public final void N(v6l v6lVar) {
        sok sokVarN = this.zzi;
        if (!((jnk) sokVarN).q) {
            sokVarN = sokVarN.n(sokVarN.size() << 1);
            this.zzi = sokVarN;
        }
        sokVarN.add(v6lVar);
    }

    public final void O(ArrayList arrayList) {
        sok sokVarN = this.zzi;
        if (!((jnk) sokVarN).q) {
            sokVarN = sokVarN.n(sokVarN.size() << 1);
            this.zzi = sokVarN;
        }
        eok.b(arrayList, sokVarN);
    }

    public final void P() {
        this.zzi = kpk.w;
    }

    @Override // defpackage.gok
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new lpk(zzj, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဂ\u0002\u0004ခ\u0003\u0005က\u0004\u0006\u001b", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", v6l.class});
        }
        if (i2 == 3) {
            return new v6l();
        }
        if (i2 == 4) {
            return new t6l(zzj);
        }
        if (i2 == 5) {
            return zzj;
        }
        if (i2 != 6) {
            return null;
        }
        return gok.m(v6l.class);
    }

    public final boolean t() {
        return (this.zzb & 1) != 0;
    }

    public final String u() {
        return this.zzd;
    }

    public final boolean v() {
        return (this.zzb & 2) != 0;
    }

    public final String w() {
        return this.zze;
    }

    public final boolean x() {
        return (this.zzb & 4) != 0;
    }

    public final long y() {
        return this.zzf;
    }

    public final boolean z() {
        return (this.zzb & 8) != 0;
    }
}
