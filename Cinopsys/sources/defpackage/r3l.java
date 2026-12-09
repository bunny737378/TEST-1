package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class r3l extends gok {
    private static final r3l zzg;
    private int zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        r3l r3lVar = new r3l();
        zzg = r3lVar;
        gok.o(r3l.class, r3lVar);
    }

    @Override // defpackage.gok
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new lpk(zzg, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003᠌\u0002", new Object[]{"zzb", "zzd", d3l.e, "zze", d3l.d, "zzf", d3l.f});
        }
        if (i2 == 3) {
            return new r3l();
        }
        if (i2 == 4) {
            return new c3l(zzg);
        }
        if (i2 == 5) {
            return zzg;
        }
        if (i2 != 6) {
            return null;
        }
        return gok.m(r3l.class);
    }

    public final int t() {
        int iQ = qsh.Q(this.zzd);
        if (iQ == 0) {
            return 1;
        }
        return iQ;
    }

    public final int u() {
        int i;
        int i2 = this.zze;
        if (i2 != 0) {
            i = 2;
            if (i2 != 1) {
                i = i2 != 2 ? 0 : 3;
            }
        } else {
            i = 1;
        }
        if (i == 0) {
            return 1;
        }
        return i;
    }
}
