package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class m4l extends a1l {
    private static final m4l zzb;
    private y2l zzd = y2l.t;

    static {
        m4l m4lVar = new m4l();
        zzb = m4lVar;
        a1l.f(m4l.class, m4lVar);
    }

    public static g4l q() {
        return (g4l) zzb.k();
    }

    public static y2l r(m4l m4lVar) {
        y2l y2lVar = m4lVar.zzd;
        if (y2lVar.q) {
            return y2lVar;
        }
        y2l y2lVarB = y2lVar.b();
        m4lVar.zzd = y2lVarB;
        return y2lVarB;
    }

    @Override // defpackage.a1l
    public final Object j(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new v3l(zzb, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"zzd", j4l.a});
        }
        if (i2 == 3) {
            return new m4l();
        }
        if (i2 == 4) {
            return new g4l(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
