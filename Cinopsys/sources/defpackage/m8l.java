package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class m8l extends gok {
    private static final m8l zzf;
    private int zzb;
    private String zzd = "";
    private sok zze = kpk.w;

    static {
        m8l m8lVar = new m8l();
        zzf = m8lVar;
        gok.o(m8l.class, m8lVar);
    }

    @Override // defpackage.gok
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new lpk(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b", new Object[]{"zzb", "zzd", "zze", s8l.class});
        }
        if (i2 == 3) {
            return new m8l();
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
        return gok.m(m8l.class);
    }

    public final String t() {
        return this.zzd;
    }

    public final List u() {
        return this.zze;
    }
}
