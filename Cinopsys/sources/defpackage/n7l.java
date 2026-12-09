package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class n7l extends gok {
    private static final n7l zzf;
    private int zzb;
    private int zzd = 1;
    private sok zze = kpk.w;

    static {
        n7l n7lVar = new n7l();
        zzf = n7lVar;
        gok.o(n7l.class, n7lVar);
    }

    @Override // defpackage.gok
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new lpk(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001᠌\u0000\u0002\u001b", new Object[]{"zzb", "zzd", d3l.k, "zze", q6l.class});
        }
        if (i2 == 3) {
            return new n7l();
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
        return gok.m(n7l.class);
    }
}
