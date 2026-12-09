package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class d6l extends a1l {
    private static final d6l zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private int zzh;

    static {
        d6l d6lVar = new d6l();
        zzb = d6lVar;
        a1l.f(d6l.class, d6lVar);
    }

    public static /* synthetic */ void q(d6l d6lVar, int i) {
        d6lVar.zzg = i - 1;
        d6lVar.zzd |= 1;
    }

    public static b6l r() {
        return (b6l) zzb.k();
    }

    public static void u(d6l d6lVar, w6l w6lVar) {
        d6lVar.zzh = w6lVar.q;
        d6lVar.zzd |= 2;
    }

    public static /* synthetic */ void v(d6l d6lVar, u7l u7lVar) {
        d6lVar.zzf = u7lVar;
        d6lVar.zze = 2;
    }

    public static /* synthetic */ void w(d6l d6lVar, z7l z7lVar) {
        d6lVar.zzf = z7lVar;
        d6lVar.zze = 4;
    }

    public static /* synthetic */ void x(d6l d6lVar, c9l c9lVar) {
        d6lVar.zzf = c9lVar;
        d6lVar.zze = 3;
    }

    @Override // defpackage.a1l
    public final Object j(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new v3l(zzb, "\u0004\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005᠌\u0001", new Object[]{"zzf", "zze", "zzd", "zzg", z5l.b, u7l.class, c9l.class, z7l.class, "zzh", z5l.d});
        }
        if (i2 == 3) {
            return new d6l();
        }
        if (i2 == 4) {
            return new b6l();
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }

    public final z7l t() {
        return this.zze == 4 ? (z7l) this.zzf : z7l.r();
    }
}
