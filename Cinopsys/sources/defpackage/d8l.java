package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class d8l extends a1l {
    private static final d8l zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private l7l zzg;
    private o7l zzh;

    static {
        d8l d8lVar = new d8l();
        zzb = d8lVar;
        a1l.f(d8l.class, d8lVar);
    }

    public static /* synthetic */ void q(d8l d8lVar, r8l r8lVar) {
        d8lVar.zzf = r8lVar;
        d8lVar.zze = 8;
    }

    public static /* synthetic */ void r(d8l d8lVar, x8l x8lVar) {
        d8lVar.zzf = x8lVar;
        d8lVar.zze = 4;
    }

    public static a8l s() {
        return (a8l) zzb.k();
    }

    public static /* synthetic */ void t(d8l d8lVar, y5l y5lVar) {
        d8lVar.zzf = y5lVar;
        d8lVar.zze = 2;
    }

    public static /* synthetic */ void u(d8l d8lVar, d6l d6lVar) {
        d8lVar.zzf = d6lVar;
        d8lVar.zze = 3;
    }

    public static /* synthetic */ void v(d8l d8lVar, r6l r6lVar) {
        r6lVar.getClass();
        d8lVar.zzf = r6lVar;
        d8lVar.zze = 7;
    }

    public static /* synthetic */ void w(d8l d8lVar, f7l f7lVar) {
        d8lVar.zzf = f7lVar;
        d8lVar.zze = 5;
    }

    public static /* synthetic */ void x(d8l d8lVar, l7l l7lVar) {
        l7lVar.getClass();
        d8lVar.zzg = l7lVar;
        d8lVar.zzd |= 1;
    }

    @Override // defpackage.a1l
    public final Object j(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new v3l(zzb, "\u0004\b\u0001\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဉ\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006ဉ\u0001\u0007<\u0000\b<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", y5l.class, d6l.class, x8l.class, f7l.class, "zzh", r6l.class, r8l.class});
        }
        if (i2 == 3) {
            return new d8l();
        }
        if (i2 == 4) {
            return new a8l(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
