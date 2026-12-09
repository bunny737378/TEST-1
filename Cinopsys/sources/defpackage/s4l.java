package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class s4l extends gok {
    private static final s4l zzv;
    private int zzb;
    private long zzd;
    private String zze = "";
    private int zzf;
    private sok zzg;
    private sok zzh;
    private sok zzi;
    private String zzj;
    private boolean zzk;
    private sok zzl;
    private sok zzm;
    private String zzn;
    private String zzo;
    private i4l zzp;
    private v4l zzq;
    private c5l zzr;
    private y4l zzs;
    private u4l zzt;
    private nok zzu;

    static {
        s4l s4lVar = new s4l();
        zzv = s4lVar;
        gok.o(s4l.class, s4lVar);
    }

    public s4l() {
        kpk kpkVar = kpk.w;
        this.zzg = kpkVar;
        this.zzh = kpkVar;
        this.zzi = kpkVar;
        this.zzj = "";
        this.zzl = kpkVar;
        this.zzm = kpkVar;
        this.zzn = "";
        this.zzo = "";
        this.zzu = hok.w;
    }

    public static q4l M() {
        return (q4l) zzv.j();
    }

    public static s4l N() {
        return zzv;
    }

    public final int A() {
        return this.zzh.size();
    }

    public final o4l B(int i) {
        return (o4l) this.zzh.get(i);
    }

    public final List C() {
        return this.zzi;
    }

    public final List D() {
        return this.zzl;
    }

    public final int E() {
        return this.zzl.size();
    }

    public final sok F() {
        return this.zzm;
    }

    public final String G() {
        return this.zzn;
    }

    public final boolean H() {
        return (this.zzb & 128) != 0;
    }

    public final i4l I() {
        i4l i4lVar = this.zzp;
        return i4lVar == null ? i4l.z() : i4lVar;
    }

    public final boolean J() {
        return (this.zzb & 512) != 0;
    }

    public final c5l K() {
        c5l c5lVar = this.zzr;
        return c5lVar == null ? c5l.v() : c5lVar;
    }

    public final nok L() {
        return this.zzu;
    }

    public final void O(int i, b5l b5lVar) {
        sok sokVarN = this.zzg;
        if (!((jnk) sokVarN).q) {
            sokVarN = sokVarN.n(sokVarN.size() << 1);
            this.zzg = sokVarN;
        }
        sokVarN.set(i, b5lVar);
    }

    public final void P(int i, o4l o4lVar) {
        sok sokVarN = this.zzh;
        if (!((jnk) sokVarN).q) {
            sokVarN = sokVarN.n(sokVarN.size() << 1);
            this.zzh = sokVarN;
        }
        sokVarN.set(i, o4lVar);
    }

    public final void Q() {
        this.zzi = kpk.w;
    }

    public final void R() {
        this.zzl = kpk.w;
    }

    @Override // defpackage.gok
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new lpk(zzv, "\u0004\u0012\u0000\u0001\u0001\u0014\u0012\u0000\u0006\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003င\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007ဈ\u0003\bဇ\u0004\t\u001b\n\u001b\u000bဈ\u0005\u000eဈ\u0006\u000fဉ\u0007\u0010ဉ\b\u0011ဉ\t\u0012ဉ\n\u0013ဉ\u000b\u0014+", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", b5l.class, "zzh", o4l.class, "zzi", r2l.class, "zzj", "zzk", "zzl", o8l.class, "zzm", l4l.class, "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt", "zzu"});
        }
        if (i2 == 3) {
            return new s4l();
        }
        if (i2 == 4) {
            return new q4l(zzv);
        }
        if (i2 == 5) {
            return zzv;
        }
        if (i2 != 6) {
            return null;
        }
        return gok.m(s4l.class);
    }

    public final boolean t() {
        return (this.zzb & 1) != 0;
    }

    public final long u() {
        return this.zzd;
    }

    public final boolean v() {
        return (this.zzb & 2) != 0;
    }

    public final String w() {
        return this.zze;
    }

    public final sok x() {
        return this.zzg;
    }

    public final int y() {
        return this.zzg.size();
    }

    public final b5l z(int i) {
        return (b5l) this.zzg.get(i);
    }
}
