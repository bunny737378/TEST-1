package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class u5l extends gok {
    private static final u5l zzh;
    private int zzb;
    private int zzd;
    private r7l zze;
    private r7l zzf;
    private boolean zzg;

    static {
        u5l u5lVar = new u5l();
        zzh = u5lVar;
        gok.o(u5l.class, u5lVar);
    }

    public static t5l A() {
        return (t5l) zzh.j();
    }

    public final /* synthetic */ void B(int i) {
        this.zzb |= 1;
        this.zzd = i;
    }

    public final /* synthetic */ void C(r7l r7lVar) {
        this.zze = r7lVar;
        this.zzb |= 2;
    }

    public final /* synthetic */ void D(r7l r7lVar) {
        Objects.requireNonNull(r7lVar);
        this.zzf = r7lVar;
        this.zzb |= 4;
    }

    public final /* synthetic */ void E(boolean z) {
        this.zzb |= 8;
        this.zzg = z;
    }

    @Override // defpackage.gok
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new lpk(zzh, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဇ\u0003", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new u5l();
        }
        if (i2 == 4) {
            return new t5l(zzh);
        }
        if (i2 == 5) {
            return zzh;
        }
        if (i2 != 6) {
            return null;
        }
        return gok.m(u5l.class);
    }

    public final boolean t() {
        return (this.zzb & 1) != 0;
    }

    public final int u() {
        return this.zzd;
    }

    public final r7l v() {
        r7l r7lVar = this.zze;
        return r7lVar == null ? r7l.C() : r7lVar;
    }

    public final boolean w() {
        return (this.zzb & 4) != 0;
    }

    public final r7l x() {
        r7l r7lVar = this.zzf;
        return r7lVar == null ? r7l.C() : r7lVar;
    }

    public final boolean y() {
        return (this.zzb & 8) != 0;
    }

    public final boolean z() {
        return this.zzg;
    }
}
