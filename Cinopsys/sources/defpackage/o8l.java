package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class o8l extends gok {
    private static final o8l zzf;
    private int zzb;
    private sok zzd = kpk.w;
    private f8l zze;

    static {
        o8l o8lVar = new o8l();
        zzf = o8lVar;
        gok.o(o8l.class, o8lVar);
    }

    @Override // defpackage.gok
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new lpk(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000", new Object[]{"zzb", "zzd", s8l.class, "zze"});
        }
        if (i2 == 3) {
            return new o8l();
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
        return gok.m(o8l.class);
    }

    public final List t() {
        return this.zzd;
    }

    public final f8l u() {
        f8l f8lVar = this.zze;
        return f8lVar == null ? f8l.v() : f8lVar;
    }
}
