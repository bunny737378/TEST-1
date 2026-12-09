package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class m5l extends gok {
    private static final m5l zzo;
    private int zzb;
    private String zzd;
    private String zze;
    private String zzf;
    private long zzg;
    private String zzh;
    private String zzi;
    private String zzj;
    private long zzk;
    private apk zzl;
    private apk zzm;
    private String zzn;

    static {
        m5l m5lVar = new m5l();
        zzo = m5lVar;
        gok.o(m5l.class, m5lVar);
    }

    public m5l() {
        apk apkVar = apk.t;
        this.zzl = apkVar;
        this.zzm = apkVar;
        this.zzd = "";
        this.zze = "";
        this.zzf = "";
        this.zzh = "";
        this.zzi = "";
        this.zzj = "";
        this.zzn = "";
    }

    public static k5l Y() {
        return (k5l) zzo.j();
    }

    public static m5l Z() {
        return zzo;
    }

    public final /* synthetic */ void A() {
        this.zzb &= -65;
        this.zzj = zzo.zzj;
    }

    public final /* synthetic */ void B(long j) {
        this.zzb |= 128;
        this.zzk = j;
    }

    public final apk C() {
        apk apkVar = this.zzl;
        if (apkVar.q) {
            return apkVar;
        }
        apk apkVarC = apkVar.c();
        this.zzl = apkVarC;
        return apkVarC;
    }

    public final apk D() {
        apk apkVar = this.zzm;
        if (apkVar.q) {
            return apkVar;
        }
        apk apkVarC = apkVar.c();
        this.zzm = apkVarC;
        return apkVarC;
    }

    public final /* synthetic */ void E(String str) {
        this.zzb |= 256;
        this.zzn = str;
    }

    public final /* synthetic */ void F() {
        this.zzb &= -257;
        this.zzn = zzo.zzn;
    }

    public final boolean G() {
        return (this.zzb & 1) != 0;
    }

    public final String H() {
        return this.zzd;
    }

    public final boolean I() {
        return (this.zzb & 2) != 0;
    }

    public final String J() {
        return this.zze;
    }

    public final boolean K() {
        return (this.zzb & 4) != 0;
    }

    public final String L() {
        return this.zzf;
    }

    public final boolean M() {
        return (this.zzb & 8) != 0;
    }

    public final long N() {
        return this.zzg;
    }

    public final boolean O() {
        return (this.zzb & 16) != 0;
    }

    public final String P() {
        return this.zzh;
    }

    public final boolean Q() {
        return (this.zzb & 32) != 0;
    }

    public final String R() {
        return this.zzi;
    }

    public final boolean S() {
        return (this.zzb & 64) != 0;
    }

    public final String T() {
        return this.zzj;
    }

    public final boolean U() {
        return (this.zzb & 128) != 0;
    }

    public final long V() {
        return this.zzk;
    }

    public final boolean W() {
        return (this.zzb & 256) != 0;
    }

    public final String X() {
        return this.zzn;
    }

    public final /* synthetic */ void a0(String str) {
        this.zzb |= 1;
        this.zzd = str;
    }

    public final /* synthetic */ void b0() {
        this.zzb &= -2;
        this.zzd = zzo.zzd;
    }

    public final /* synthetic */ void c0(String str) {
        this.zzb |= 2;
        this.zze = str;
    }

    public final /* synthetic */ void d0() {
        this.zzb &= -3;
        this.zze = zzo.zze;
    }

    public final /* synthetic */ void e0(String str) {
        this.zzb |= 4;
        this.zzf = str;
    }

    @Override // defpackage.gok
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            ypk ypkVar = ypk.u;
            return new lpk(zzo, "\u0004\u000b\u0000\u0001\u0001\u000b\u000b\u0002\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005ဈ\u0004\u0006ဈ\u0005\u0007ဈ\u0006\bဂ\u0007\t2\n2\u000bဈ\b", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", new zok(ypkVar, ypkVar, ""), "zzm", new zok(ypkVar, ypkVar, ""), "zzn"});
        }
        if (i2 == 3) {
            return new m5l();
        }
        if (i2 == 4) {
            return new k5l(zzo);
        }
        if (i2 == 5) {
            return zzo;
        }
        if (i2 != 6) {
            return null;
        }
        return gok.m(m5l.class);
    }

    public final /* synthetic */ void t() {
        this.zzb &= -5;
        this.zzf = zzo.zzf;
    }

    public final /* synthetic */ void u(long j) {
        this.zzb |= 8;
        this.zzg = j;
    }

    public final /* synthetic */ void v(String str) {
        this.zzb |= 16;
        this.zzh = str;
    }

    public final /* synthetic */ void w() {
        this.zzb &= -17;
        this.zzh = zzo.zzh;
    }

    public final /* synthetic */ void x(String str) {
        this.zzb |= 32;
        this.zzi = str;
    }

    public final /* synthetic */ void y() {
        this.zzb &= -33;
        this.zzi = zzo.zzi;
    }

    public final /* synthetic */ void z(String str) {
        this.zzb |= 64;
        this.zzj = str;
    }
}
