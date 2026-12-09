package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class i4l extends gok {
    private static final i4l zzi;
    private int zzb;
    private sok zzd;
    private sok zze;
    private sok zzf;
    private boolean zzg;
    private sok zzh;

    static {
        i4l i4lVar = new i4l();
        zzi = i4lVar;
        gok.o(i4l.class, i4lVar);
    }

    public i4l() {
        kpk kpkVar = kpk.w;
        this.zzd = kpkVar;
        this.zze = kpkVar;
        this.zzf = kpkVar;
        this.zzh = kpkVar;
    }

    public static i4l z() {
        return zzi;
    }

    @Override // defpackage.gok
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new lpk(zzi, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0004\u0000\u0001\u001b\u0002\u001b\u0003\u001b\u0004ဇ\u0000\u0005\u001b", new Object[]{"zzb", "zzd", r3l.class, "zze", y3l.class, "zzf", e4l.class, "zzg", "zzh", r3l.class});
        }
        if (i2 == 3) {
            return new i4l();
        }
        if (i2 == 4) {
            return new c3l(zzi);
        }
        if (i2 == 5) {
            return zzi;
        }
        if (i2 != 6) {
            return null;
        }
        return gok.m(i4l.class);
    }

    public final List t() {
        return this.zzd;
    }

    public final List u() {
        return this.zze;
    }

    public final List v() {
        return this.zzf;
    }

    public final boolean w() {
        return (this.zzb & 1) != 0;
    }

    public final boolean x() {
        return this.zzg;
    }

    public final sok y() {
        return this.zzh;
    }
}
