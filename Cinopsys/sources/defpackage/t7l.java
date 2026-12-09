package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class t7l extends gok {
    private static final t7l zzf;
    private int zzb;
    private int zzd;
    private rok zze = yok.w;

    static {
        t7l t7lVar = new t7l();
        zzf = t7lVar;
        gok.o(t7l.class, t7lVar);
    }

    public static s7l y() {
        return (s7l) zzf.j();
    }

    public final void A(List list) {
        List list2 = this.zze;
        boolean z = ((jnk) list2).q;
        List list3 = list2;
        if (!z) {
            yok yokVar = (yok) list2;
            yok yokVarN = yokVar.n(yokVar.size() << 1);
            this.zze = yokVarN;
            list3 = yokVarN;
        }
        eok.b(list, list3);
    }

    @Override // defpackage.gok
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new lpk(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001င\u0000\u0002\u0014", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i2 == 3) {
            return new t7l();
        }
        if (i2 == 4) {
            return new s7l(zzf);
        }
        if (i2 == 5) {
            return zzf;
        }
        if (i2 != 6) {
            return null;
        }
        return gok.m(t7l.class);
    }

    public final boolean t() {
        return (this.zzb & 1) != 0;
    }

    public final int u() {
        return this.zzd;
    }

    public final List v() {
        return this.zze;
    }

    public final int w() {
        return ((yok) this.zze).size();
    }

    public final long x(int i) {
        return ((yok) this.zze).d(i);
    }

    public final /* synthetic */ void z(int i) {
        this.zzb |= 1;
        this.zzd = i;
    }
}
