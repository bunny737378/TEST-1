package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class i3l extends gok {
    private static final i3l zzj;
    private int zzb;
    private int zzd;
    private String zze = "";
    private a3l zzf;
    private boolean zzg;
    private boolean zzh;
    private boolean zzi;

    static {
        i3l i3lVar = new i3l();
        zzj = i3lVar;
        gok.o(i3l.class, i3lVar);
    }

    public static g3l B() {
        return (g3l) zzj.j();
    }

    public final boolean A() {
        return this.zzi;
    }

    public final /* synthetic */ void C(String str) {
        this.zzb |= 2;
        this.zze = str;
    }

    @Override // defpackage.gok
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new lpk(zzj, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0003ဉ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new i3l();
        }
        if (i2 == 4) {
            return new g3l(zzj);
        }
        if (i2 == 5) {
            return zzj;
        }
        if (i2 != 6) {
            return null;
        }
        return gok.m(i3l.class);
    }

    public final boolean t() {
        return (this.zzb & 1) != 0;
    }

    public final int u() {
        return this.zzd;
    }

    public final String v() {
        return this.zze;
    }

    public final a3l w() {
        a3l a3lVar = this.zzf;
        return a3lVar == null ? a3l.B() : a3lVar;
    }

    public final boolean x() {
        return this.zzg;
    }

    public final boolean y() {
        return this.zzh;
    }

    public final boolean z() {
        return (this.zzb & 32) != 0;
    }
}
