package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class r2l extends gok {
    private static final r2l zzi;
    private int zzb;
    private int zzd;
    private sok zze;
    private sok zzf;
    private boolean zzg;
    private boolean zzh;

    static {
        r2l r2lVar = new r2l();
        zzi = r2lVar;
        gok.o(r2l.class, r2lVar);
    }

    public r2l() {
        kpk kpkVar = kpk.w;
        this.zze = kpkVar;
        this.zzf = kpkVar;
    }

    public final v2l A(int i) {
        return (v2l) this.zzf.get(i);
    }

    public final void B(int i, i3l i3lVar) {
        sok sokVarN = this.zze;
        if (!((jnk) sokVarN).q) {
            sokVarN = sokVarN.n(sokVarN.size() << 1);
            this.zze = sokVarN;
        }
        sokVarN.set(i, i3lVar);
    }

    public final void C(int i, v2l v2lVar) {
        sok sokVarN = this.zzf;
        if (!((jnk) sokVarN).q) {
            sokVarN = sokVarN.n(sokVarN.size() << 1);
            this.zzf = sokVarN;
        }
        sokVarN.set(i, v2lVar);
    }

    @Override // defpackage.gok
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new lpk(zzi, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001\u0005ဇ\u0002", new Object[]{"zzb", "zzd", "zze", i3l.class, "zzf", v2l.class, "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new r2l();
        }
        if (i2 == 4) {
            return new p2l(zzi);
        }
        if (i2 == 5) {
            return zzi;
        }
        if (i2 != 6) {
            return null;
        }
        return gok.m(r2l.class);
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
        return this.zze.size();
    }

    public final i3l x(int i) {
        return (i3l) this.zze.get(i);
    }

    public final sok y() {
        return this.zzf;
    }

    public final int z() {
        return this.zzf.size();
    }
}
