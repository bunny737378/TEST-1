package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class p5l extends a1l {
    private static final p5l zzb;
    private int zzd = 0;
    private Object zze;

    static {
        p5l p5lVar = new p5l();
        zzb = p5lVar;
        a1l.f(p5l.class, p5lVar);
    }

    public static n5l q() {
        return (n5l) zzb.k();
    }

    public static p5l r() {
        return zzb;
    }

    public static /* synthetic */ void s(String str, p5l p5lVar) {
        str.getClass();
        p5lVar.zzd = 3;
        p5lVar.zze = str;
    }

    @Override // defpackage.a1l
    public final Object j(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new v3l(zzb, "\u0000\u0006\u0001\u0000\u0001\u0006\u0006\u0000\u0000\u0000\u0001?\u0000\u00023\u0000\u0003Ȼ\u0000\u0004:\u0000\u0005<\u0000\u0006<\u0000", new Object[]{"zze", "zzd", m4l.class, q2l.class});
        }
        if (i2 == 3) {
            return new p5l();
        }
        if (i2 == 4) {
            return new n5l(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
