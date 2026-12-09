package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class n2l extends gok {
    private static final n2l zzi;
    private int zzb;
    private boolean zze;
    private long zzg;
    private long zzh;
    private String zzd = "";
    private String zzf = "";

    static {
        n2l n2lVar = new n2l();
        zzi = n2lVar;
        gok.o(n2l.class, n2lVar);
    }

    public static l2l t() {
        return (l2l) zzi.j();
    }

    @Override // defpackage.gok
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new lpk(zzi, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005ဂ\u0004", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new n2l();
        }
        if (i2 == 4) {
            return new l2l(zzi);
        }
        if (i2 == 5) {
            return zzi;
        }
        if (i2 != 6) {
            return null;
        }
        return gok.m(n2l.class);
    }

    public final /* synthetic */ void u(String str) {
        this.zzb |= 1;
        this.zzd = str;
    }

    public final /* synthetic */ void v() {
        this.zzb |= 2;
        this.zze = true;
    }

    public final /* synthetic */ void w(String str) {
        this.zzb |= 4;
        this.zzf = str;
    }

    public final /* synthetic */ void x(long j) {
        this.zzb |= 8;
        this.zzg = j;
    }

    public final /* synthetic */ void y(long j) {
        this.zzb |= 16;
        this.zzh = j;
    }
}
