package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class i6l extends gok {
    private static final i6l zzf;
    private int zzb;
    private int zzd;
    private long zze;

    static {
        i6l i6lVar = new i6l();
        zzf = i6lVar;
        gok.o(i6l.class, i6lVar);
    }

    public static g6l x() {
        return (g6l) zzf.j();
    }

    @Override // defpackage.gok
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new lpk(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ဂ\u0001", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i2 == 3) {
            return new i6l();
        }
        if (i2 == 4) {
            return new g6l(zzf);
        }
        if (i2 == 5) {
            return zzf;
        }
        if (i2 != 6) {
            return null;
        }
        return gok.m(i6l.class);
    }

    public final boolean t() {
        return (this.zzb & 1) != 0;
    }

    public final int u() {
        return this.zzd;
    }

    public final boolean v() {
        return (this.zzb & 2) != 0;
    }

    public final long w() {
        return this.zze;
    }

    public final /* synthetic */ void y(int i) {
        this.zzb |= 1;
        this.zzd = i;
    }

    public final /* synthetic */ void z(long j) {
        this.zzb |= 2;
        this.zze = j;
    }
}
