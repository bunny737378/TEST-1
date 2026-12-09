package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class v2l extends gok {
    private static final v2l zzl;
    private int zzb;
    private int zzd;
    private String zze = "";
    private sok zzf = kpk.w;
    private boolean zzg;
    private f3l zzh;
    private boolean zzi;
    private boolean zzj;
    private boolean zzk;

    static {
        v2l v2lVar = new v2l();
        zzl = v2lVar;
        gok.o(v2l.class, v2lVar);
    }

    public static t2l F() {
        return (t2l) zzl.j();
    }

    public final f3l A() {
        f3l f3lVar = this.zzh;
        return f3lVar == null ? f3l.C() : f3lVar;
    }

    public final boolean B() {
        return this.zzi;
    }

    public final boolean C() {
        return this.zzj;
    }

    public final boolean D() {
        return (this.zzb & 64) != 0;
    }

    public final boolean E() {
        return this.zzk;
    }

    public final /* synthetic */ void G(String str) {
        this.zzb |= 2;
        this.zze = str;
    }

    public final void H(int i, a3l a3lVar) {
        sok sokVarN = this.zzf;
        if (!((jnk) sokVarN).q) {
            sokVarN = sokVarN.n(sokVarN.size() << 1);
            this.zzf = sokVarN;
        }
        sokVarN.set(i, a3lVar);
    }

    @Override // defpackage.gok
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new lpk(zzl, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001င\u0000\u0002ဈ\u0001\u0003\u001b\u0004ဇ\u0002\u0005ဉ\u0003\u0006ဇ\u0004\u0007ဇ\u0005\bဇ\u0006", new Object[]{"zzb", "zzd", "zze", "zzf", a3l.class, "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i2 == 3) {
            return new v2l();
        }
        if (i2 == 4) {
            return new t2l(zzl);
        }
        if (i2 == 5) {
            return zzl;
        }
        if (i2 != 6) {
            return null;
        }
        return gok.m(v2l.class);
    }

    public final boolean t() {
        return (this.zzb & 1) != 0;
    }

    public final int u() {
        return this.zzd;
    }

    public final String v() {
        return this.zze;
    }

    public final sok w() {
        return this.zzf;
    }

    public final int x() {
        return this.zzf.size();
    }

    public final a3l y(int i) {
        return (a3l) this.zzf.get(i);
    }

    public final boolean z() {
        return (this.zzb & 8) != 0;
    }
}
