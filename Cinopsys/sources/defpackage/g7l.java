package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class g7l extends gok {
    private static final g7l zzh;
    private int zzb;
    private sok zzd = kpk.w;
    private String zze = "";
    private String zzf = "";
    private int zzg;

    static {
        g7l g7lVar = new g7l();
        zzh = g7lVar;
        gok.o(g7l.class, g7lVar);
    }

    public static e7l A() {
        return (e7l) zzh.j();
    }

    public static e7l B(g7l g7lVar) {
        eok eokVarJ = zzh.j();
        eokVarJ.f(g7lVar);
        return (e7l) eokVarJ;
    }

    public final /* synthetic */ void C(int i, k7l k7lVar) {
        I();
        this.zzd.set(i, k7lVar);
    }

    public final /* synthetic */ void D(k7l k7lVar) {
        I();
        this.zzd.add(k7lVar);
    }

    public final void E(ArrayList arrayList) {
        I();
        eok.b(arrayList, this.zzd);
    }

    public final void F() {
        this.zzd = kpk.w;
    }

    public final /* synthetic */ void G(String str) {
        Objects.requireNonNull(str);
        this.zzb |= 1;
        this.zze = str;
    }

    public final /* synthetic */ void H(String str) {
        Objects.requireNonNull(str);
        this.zzb |= 2;
        this.zzf = str;
    }

    public final void I() {
        sok sokVar = this.zzd;
        if (((jnk) sokVar).q) {
            return;
        }
        this.zzd = sokVar.n(sokVar.size() << 1);
    }

    @Override // defpackage.gok
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new lpk(zzh, "\u0004\u0004\u0000\u0001\u0001\t\u0004\u0000\u0001\u0000\u0001\u001b\u0007ဈ\u0000\bဈ\u0001\t᠌\u0002", new Object[]{"zzb", "zzd", k7l.class, "zze", "zzf", "zzg", d3l.j});
        }
        if (i2 == 3) {
            return new g7l();
        }
        if (i2 == 4) {
            return new e7l(zzh);
        }
        if (i2 == 5) {
            return zzh;
        }
        if (i2 != 6) {
            return null;
        }
        return gok.m(g7l.class);
    }

    public final List t() {
        return this.zzd;
    }

    public final int u() {
        return this.zzd.size();
    }

    public final k7l v(int i) {
        return (k7l) this.zzd.get(i);
    }

    public final boolean w() {
        return (this.zzb & 1) != 0;
    }

    public final String x() {
        return this.zze;
    }

    public final boolean y() {
        return (this.zzb & 2) != 0;
    }

    public final String z() {
        return this.zzf;
    }
}
