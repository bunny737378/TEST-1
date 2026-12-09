package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class ydl extends gok {
    private static final ydl zzd;
    private sok zzb = kpk.w;

    static {
        ydl ydlVar = new ydl();
        zzd = ydlVar;
        gok.o(ydl.class, ydlVar);
    }

    public static ydl u(byte[] bArr, aok aokVar) {
        return (ydl) gok.e(zzd, bArr, aokVar);
    }

    @Override // defpackage.gok
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new lpk(zzd, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"zzb"});
        }
        if (i2 == 3) {
            return new ydl();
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
        return gok.m(ydl.class);
    }

    public final List t() {
        return this.zzb;
    }
}
