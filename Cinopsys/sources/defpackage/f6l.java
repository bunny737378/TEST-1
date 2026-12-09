package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class f6l extends gok {
    private static final f6l zzd;
    private sok zzb = kpk.w;

    static {
        f6l f6lVar = new f6l();
        zzd = f6lVar;
        gok.o(f6l.class, f6lVar);
    }

    public static f6l u() {
        return zzd;
    }

    @Override // defpackage.gok
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new lpk(zzd, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzb", c6l.class});
        }
        if (i2 == 3) {
            return new f6l();
        }
        if (i2 == 4) {
            return new c3l(zzd);
        }
        if (i2 == 5) {
            return zzd;
        }
        if (i2 != 6) {
            return null;
        }
        return gok.m(f6l.class);
    }

    public final List t() {
        return this.zzb;
    }
}
