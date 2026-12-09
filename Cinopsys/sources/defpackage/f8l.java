package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class f8l extends gok {
    private static final f8l zzd;
    private sok zzb = kpk.w;

    static {
        f8l f8lVar = new f8l();
        zzd = f8lVar;
        gok.o(f8l.class, f8lVar);
    }

    public static f8l v() {
        return zzd;
    }

    @Override // defpackage.gok
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new lpk(zzd, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzb", m8l.class});
        }
        if (i2 == 3) {
            return new f8l();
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
        return gok.m(f8l.class);
    }

    public final List t() {
        return this.zzb;
    }

    public final int u() {
        return this.zzb.size();
    }
}
