package defpackage;

import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class l7l extends a1l {
    private static final l7l zzb;
    private int zzd;
    private int zzh;
    private long zzi;
    private long zzj;
    private boolean zzk;
    private int zzl;
    private int zzm;
    private long zzn;
    private int zzs;
    private String zze = "";
    private String zzf = "";
    private String zzg = "";
    private String zzo = "";
    private String zzp = "";
    private String zzq = "";
    private String zzr = "";

    static {
        l7l l7lVar = new l7l();
        zzb = l7lVar;
        a1l.f(l7l.class, l7lVar);
    }

    public static h7l A() {
        return (h7l) zzb.k();
    }

    public static /* synthetic */ void B(l7l l7lVar, int i) {
        l7lVar.zzd |= 128;
        l7lVar.zzl = i;
    }

    public static /* synthetic */ void C(l7l l7lVar, int i) {
        l7lVar.zzd |= 256;
        l7lVar.zzm = i;
    }

    public static /* synthetic */ void D(l7l l7lVar, int i) {
        l7lVar.zzd |= 8;
        l7lVar.zzh = i;
    }

    public static /* synthetic */ void E(l7l l7lVar, long j) {
        l7lVar.zzd |= 16;
        l7lVar.zzi = j;
    }

    public static /* synthetic */ void F(l7l l7lVar, long j) {
        l7lVar.zzd |= 32;
        l7lVar.zzj = j;
    }

    public static /* synthetic */ void q(l7l l7lVar) {
        l7lVar.zzd |= 512;
        l7lVar.zzn = 926300087L;
    }

    public static /* synthetic */ void r(l7l l7lVar, String str) {
        str.getClass();
        l7lVar.zzd |= 4;
        l7lVar.zzg = str;
    }

    public static /* synthetic */ void s(l7l l7lVar) {
        String str = Build.BRAND;
        str.getClass();
        l7lVar.zzd |= 1024;
        l7lVar.zzo = str;
    }

    public static /* synthetic */ void t(l7l l7lVar) {
        String str = Build.FINGERPRINT;
        str.getClass();
        l7lVar.zzd |= 8192;
        l7lVar.zzr = str;
    }

    public static /* synthetic */ void u(l7l l7lVar) {
        String str = Build.MANUFACTURER;
        str.getClass();
        l7lVar.zzd |= 4096;
        l7lVar.zzq = str;
    }

    public static /* synthetic */ void v(l7l l7lVar) {
        String str = Build.MODEL;
        str.getClass();
        l7lVar.zzd |= 2048;
        l7lVar.zzp = str;
    }

    public static /* synthetic */ void w(l7l l7lVar, int i) {
        l7lVar.zzd |= 16384;
        l7lVar.zzs = i;
    }

    public static /* synthetic */ void x(l7l l7lVar) {
        l7lVar.zzd |= 64;
        l7lVar.zzk = false;
    }

    public static /* synthetic */ void y(l7l l7lVar) {
        l7lVar.zzd |= 1;
        l7lVar.zze = "9.1.0";
    }

    public static /* synthetic */ void z(l7l l7lVar, String str) {
        l7lVar.zzd |= 2;
        l7lVar.zzf = str;
    }

    @Override // defpackage.a1l
    public final Object j(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new v3l(zzb, "\u0004\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0002\u0003င\u0003\u0004ဂ\u0004\u0005ဈ\u0001\u0006ဂ\u0005\u0007ဇ\u0006\bင\u0007\tင\b\nဂ\t\u000bဈ\n\fဈ\u000b\rဈ\f\u000eဈ\r\u000fင\u000e", new Object[]{"zzd", "zze", "zzg", "zzh", "zzi", "zzf", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs"});
        }
        if (i2 == 3) {
            return new l7l();
        }
        if (i2 == 4) {
            return new h7l(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
