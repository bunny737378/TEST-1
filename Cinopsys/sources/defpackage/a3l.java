package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class a3l extends gok {
    private static final a3l zzh;
    private int zzb;
    private n3l zzd;
    private f3l zze;
    private boolean zzf;
    private String zzg = "";

    static {
        a3l a3lVar = new a3l();
        zzh = a3lVar;
        gok.o(a3l.class, a3lVar);
    }

    public static a3l B() {
        return zzh;
    }

    public final String A() {
        return this.zzg;
    }

    public final /* synthetic */ void C(String str) {
        this.zzb |= 8;
        this.zzg = str;
    }

    @Override // defpackage.gok
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new lpk(zzh, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဇ\u0002\u0004ဈ\u0003", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new a3l();
        }
        if (i2 == 4) {
            return new x2l(zzh);
        }
        if (i2 == 5) {
            return zzh;
        }
        if (i2 != 6) {
            return null;
        }
        return gok.m(a3l.class);
    }

    public final boolean t() {
        return (this.zzb & 1) != 0;
    }

    public final n3l u() {
        n3l n3lVar = this.zzd;
        return n3lVar == null ? n3l.A() : n3lVar;
    }

    public final boolean v() {
        return (this.zzb & 2) != 0;
    }

    public final f3l w() {
        f3l f3lVar = this.zze;
        return f3lVar == null ? f3l.C() : f3lVar;
    }

    public final boolean x() {
        return (this.zzb & 4) != 0;
    }

    public final boolean y() {
        return this.zzf;
    }

    public final boolean z() {
        return (this.zzb & 8) != 0;
    }
}
