package defpackage;

import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class n6l extends gok {
    private static final n6l zzl;
    private int zzb;
    private sok zzd = kpk.w;
    private String zze = "";
    private long zzf;
    private long zzg;
    private int zzh;
    private long zzi;
    private long zzj;
    private long zzk;

    static {
        n6l n6lVar = new n6l();
        zzl = n6lVar;
        gok.o(n6l.class, n6lVar);
    }

    public static k6l J() {
        return (k6l) zzl.j();
    }

    public final long A() {
        return this.zzf;
    }

    public final boolean B() {
        return (this.zzb & 4) != 0;
    }

    public final long C() {
        return this.zzg;
    }

    public final boolean D() {
        return (this.zzb & 8) != 0;
    }

    public final int E() {
        return this.zzh;
    }

    public final boolean F() {
        return (this.zzb & 32) != 0;
    }

    public final long G() {
        return this.zzj;
    }

    public final boolean H() {
        return (this.zzb & 64) != 0;
    }

    public final long I() {
        return this.zzk;
    }

    public final /* synthetic */ void K(int i, v6l v6lVar) {
        u();
        this.zzd.set(i, v6lVar);
    }

    public final /* synthetic */ void L(v6l v6lVar) {
        Objects.requireNonNull(v6lVar);
        u();
        this.zzd.add(v6lVar);
    }

    public final void M(Iterable iterable) {
        u();
        eok.b(iterable, this.zzd);
    }

    public final void N() {
        this.zzd = kpk.w;
    }

    public final /* synthetic */ void O(int i) {
        u();
        this.zzd.remove(i);
    }

    public final /* synthetic */ void P(String str) {
        Objects.requireNonNull(str);
        this.zzb |= 1;
        this.zze = str;
    }

    public final /* synthetic */ void Q(long j) {
        this.zzb |= 2;
        this.zzf = j;
    }

    public final /* synthetic */ void R(long j) {
        this.zzb |= 4;
        this.zzg = j;
    }

    public final /* synthetic */ void S(long j) {
        this.zzb |= 16;
        this.zzi = j;
    }

    public final /* synthetic */ void T(long j) {
        this.zzb |= 32;
        this.zzj = j;
    }

    @Override // defpackage.gok
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new lpk(zzl, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဂ\u0001\u0004ဂ\u0002\u0005င\u0003\u0006ဂ\u0004\u0007ဂ\u0005\bဂ\u0006", new Object[]{"zzb", "zzd", v6l.class, "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i2 == 3) {
            return new n6l();
        }
        if (i2 == 4) {
            return new k6l(zzl);
        }
        if (i2 == 5) {
            return zzl;
        }
        if (i2 != 6) {
            return null;
        }
        return gok.m(n6l.class);
    }

    public final /* synthetic */ void t(long j) {
        this.zzb |= 64;
        this.zzk = j;
    }

    public final void u() {
        sok sokVar = this.zzd;
        if (((jnk) sokVar).q) {
            return;
        }
        this.zzd = sokVar.n(sokVar.size() << 1);
    }

    public final List v() {
        return this.zzd;
    }

    public final int w() {
        return this.zzd.size();
    }

    public final v6l x(int i) {
        return (v6l) this.zzd.get(i);
    }

    public final String y() {
        return this.zze;
    }

    public final boolean z() {
        return (this.zzb & 2) != 0;
    }
}
