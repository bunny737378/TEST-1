package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class r7l extends gok {
    private static final r7l zzg;
    private rok zzb;
    private rok zzd;
    private sok zze;
    private sok zzf;

    static {
        r7l r7lVar = new r7l();
        zzg = r7lVar;
        gok.o(r7l.class, r7lVar);
    }

    public r7l() {
        yok yokVar = yok.w;
        this.zzb = yokVar;
        this.zzd = yokVar;
        kpk kpkVar = kpk.w;
        this.zze = kpkVar;
        this.zzf = kpkVar;
    }

    public static p7l B() {
        return (p7l) zzg.j();
    }

    public static r7l C() {
        return zzg;
    }

    public final int A() {
        return this.zzf.size();
    }

    public final void D(List list) {
        List list2 = this.zzb;
        boolean z = ((jnk) list2).q;
        List list3 = list2;
        if (!z) {
            yok yokVar = (yok) list2;
            yok yokVarN = yokVar.n(yokVar.size() << 1);
            this.zzb = yokVarN;
            list3 = yokVarN;
        }
        eok.b(list, list3);
    }

    public final void E() {
        this.zzb = yok.w;
    }

    public final void F(List list) {
        List list2 = this.zzd;
        boolean z = ((jnk) list2).q;
        List list3 = list2;
        if (!z) {
            yok yokVar = (yok) list2;
            yok yokVarN = yokVar.n(yokVar.size() << 1);
            this.zzd = yokVarN;
            list3 = yokVarN;
        }
        eok.b(list, list3);
    }

    public final void G() {
        this.zzd = yok.w;
    }

    public final void H(ArrayList arrayList) {
        sok sokVarN = this.zze;
        if (!((jnk) sokVarN).q) {
            sokVarN = sokVarN.n(sokVarN.size() << 1);
            this.zze = sokVarN;
        }
        eok.b(arrayList, sokVarN);
    }

    public final void I() {
        this.zze = kpk.w;
    }

    public final void J(List list) {
        sok sokVarN = this.zzf;
        if (!((jnk) sokVarN).q) {
            sokVarN = sokVarN.n(sokVarN.size() << 1);
            this.zzf = sokVarN;
        }
        eok.b(list, sokVarN);
    }

    public final void K() {
        this.zzf = kpk.w;
    }

    @Override // defpackage.gok
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new lpk(zzg, "\u0004\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0004\u0000\u0001\u0015\u0002\u0015\u0003\u001b\u0004\u001b", new Object[]{"zzb", "zzd", "zze", i6l.class, "zzf", t7l.class});
        }
        if (i2 == 3) {
            return new r7l();
        }
        if (i2 == 4) {
            return new p7l(zzg);
        }
        if (i2 == 5) {
            return zzg;
        }
        if (i2 != 6) {
            return null;
        }
        return gok.m(r7l.class);
    }

    public final List t() {
        return this.zzb;
    }

    public final int u() {
        return ((yok) this.zzb).size();
    }

    public final List v() {
        return this.zzd;
    }

    public final int w() {
        return ((yok) this.zzd).size();
    }

    public final sok x() {
        return this.zze;
    }

    public final int y() {
        return this.zze.size();
    }

    public final List z() {
        return this.zzf;
    }
}
