package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class y5l extends a1l {
    private static final y5l zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private l6l zzh;
    private int zzi;

    static {
        y5l y5lVar = new y5l();
        zzb = y5lVar;
        a1l.f(y5l.class, y5lVar);
    }

    public static /* synthetic */ void q(y5l y5lVar, z7l z7lVar) {
        y5lVar.zzf = z7lVar;
        y5lVar.zze = 7;
    }

    public static /* synthetic */ void r(y5l y5lVar, c9l c9lVar) {
        y5lVar.zzf = c9lVar;
        y5lVar.zze = 6;
    }

    public static /* synthetic */ void s(y5l y5lVar, int i) {
        y5lVar.zzg = i - 1;
        y5lVar.zzd |= 1;
    }

    public static v5l t() {
        return (v5l) zzb.k();
    }

    public static y5l u(byte[] bArr) {
        return (y5l) a1l.o(zzb, bArr);
    }

    public static void w(y5l y5lVar, w6l w6lVar) {
        y5lVar.zzi = w6lVar.q;
        y5lVar.zzd |= 4;
    }

    public static /* synthetic */ void x(y5l y5lVar, l6l l6lVar) {
        y5lVar.zzh = l6lVar;
        y5lVar.zzd |= 2;
    }

    public static /* synthetic */ void y(y5l y5lVar, u7l u7lVar) {
        y5lVar.zzf = u7lVar;
        y5lVar.zze = 4;
    }

    @Override // defpackage.a1l
    public final Object j(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new v3l(zzb, "\u0004\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0004<\u0000\u0005᠌\u0002\u0006<\u0000\u0007<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", z5l.b, "zzh", u7l.class, "zzi", z5l.d, c9l.class, z7l.class});
        }
        if (i2 == 3) {
            return new y5l();
        }
        if (i2 == 4) {
            return new v5l(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }

    public final z7l v() {
        return this.zze == 7 ? (z7l) this.zzf : z7l.r();
    }
}
