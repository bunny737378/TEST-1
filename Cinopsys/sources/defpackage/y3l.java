package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class y3l extends gok {
    private static final y3l zzf;
    private int zzb;
    private int zzd;
    private int zze;

    static {
        y3l y3lVar = new y3l();
        zzf = y3lVar;
        gok.o(y3l.class, y3lVar);
    }

    @Override // defpackage.gok
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            d3l d3lVar = d3l.e;
            return new lpk(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzb", "zzd", d3lVar, "zze", d3lVar});
        }
        if (i2 == 3) {
            return new y3l();
        }
        if (i2 == 4) {
            return new c3l(zzf);
        }
        if (i2 == 5) {
            return zzf;
        }
        if (i2 != 6) {
            return null;
        }
        return gok.m(y3l.class);
    }

    public final int t() {
        int iQ = qsh.Q(this.zzd);
        if (iQ == 0) {
            return 1;
        }
        return iQ;
    }

    public final int u() {
        int iQ = qsh.Q(this.zze);
        if (iQ == 0) {
            return 1;
        }
        return iQ;
    }
}
