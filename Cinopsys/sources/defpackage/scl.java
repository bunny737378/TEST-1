package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class scl extends gok {
    private static final scl zze;
    private int zzb;
    private boolean zzd;

    static {
        scl sclVar = new scl();
        zze = sclVar;
        gok.o(scl.class, sclVar);
    }

    public static scl t() {
        return zze;
    }

    @Override // defpackage.gok
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new lpk(zze, "\u0004\u0001\u0000\u0001\u0003\u0003\u0001\u0000\u0000\u0000\u0003ဇ\u0000", new Object[]{"zzb", "zzd"});
        }
        if (i2 == 3) {
            return new scl();
        }
        if (i2 == 4) {
            return new c3l((byte) 23);
        }
        if (i2 == 5) {
            return zze;
        }
        if (i2 != 6) {
            return null;
        }
        return gok.m(scl.class);
    }
}
