package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class q6l extends gok {
    private static final q6l zzf;
    private int zzb;
    private String zzd = "";
    private long zze;

    static {
        q6l q6lVar = new q6l();
        zzf = q6lVar;
        gok.o(q6l.class, q6lVar);
    }

    @Override // defpackage.gok
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new lpk(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i2 == 3) {
            return new q6l();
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
        return gok.m(q6l.class);
    }
}
