package defpackage;

import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class f7l extends a1l {
    private static final f7l zzb;
    private int zzd;
    private int zzf;
    private l6l zzi;
    private boolean zzj;
    private boolean zzk;
    private p8l zzl;
    private String zze = "";
    private j1l zzg = d1l.i();
    private l1l zzh = q3l.f();

    static {
        f7l f7lVar = new f7l();
        zzb = f7lVar;
        a1l.f(f7l.class, f7lVar);
    }

    public static b7l q() {
        return (b7l) zzb.k();
    }

    public static void s(f7l f7lVar, w6l w6lVar) {
        RandomAccess randomAccess = f7lVar.zzg;
        if (!((ezk) randomAccess).e()) {
            d1l d1lVar = (d1l) randomAccess;
            f7lVar.zzg = d1lVar.g(d1lVar.size() << 1);
        }
        ((d1l) f7lVar.zzg).l(w6lVar.q);
    }

    public static /* synthetic */ void t(f7l f7lVar, l6l l6lVar) {
        f7lVar.zzi = l6lVar;
        f7lVar.zzd |= 4;
    }

    public static /* synthetic */ void u(f7l f7lVar) {
        f7lVar.zzd |= 1;
        f7lVar.zze = "ProxyBillingBroadcastReceiver";
    }

    public static /* synthetic */ void v(f7l f7lVar, p8l p8lVar) {
        f7lVar.zzl = p8lVar;
        f7lVar.zzd |= 32;
    }

    public static /* synthetic */ void w(f7l f7lVar, int i) {
        f7lVar.zzf = i - 1;
        f7lVar.zzd |= 2;
    }

    @Override // defpackage.a1l
    public final Object j(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new v3l(zzb, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0002\u0000\u0001ဈ\u0000\u0002᠌\u0001\u0003ࠬ\u0004\u001b\u0005ဉ\u0002\u0006ဇ\u0003\u0007ဇ\u0004\bဉ\u0005", new Object[]{"zzd", "zze", "zzf", tyk.c, "zzg", z5l.d, "zzh", g8l.class, "zzi", "zzj", "zzk", "zzl"});
        }
        if (i2 == 3) {
            return new f7l();
        }
        if (i2 == 4) {
            return new b7l();
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
