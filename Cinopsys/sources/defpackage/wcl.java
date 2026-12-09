package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class wcl extends gok {
    private static final wcl zzf;
    private int zzb;
    private String zzd = "";
    private long zze;

    static {
        wcl wclVar = new wcl();
        zzf = wclVar;
        gok.o(wcl.class, wclVar);
    }

    public static wcl v() {
        return zzf;
    }

    @Override // defpackage.gok
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new lpk(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i2 == 3) {
            return new wcl();
        }
        if (i2 == 4) {
            return new c3l((byte) 25);
        }
        if (i2 == 5) {
            return zzf;
        }
        if (i2 != 6) {
            return null;
        }
        return gok.m(wcl.class);
    }

    public final String t() {
        return this.zzd;
    }

    public final long u() {
        return this.zze;
    }
}
