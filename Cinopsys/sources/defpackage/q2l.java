package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class q2l extends a1l {
    private static final q2l zzb;
    private l1l zzd = q3l.w;

    static {
        q2l q2lVar = new q2l();
        zzb = q2lVar;
        a1l.f(q2l.class, q2lVar);
    }

    @Override // defpackage.a1l
    public final Object j(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new v3l(zzb, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", p5l.class});
        }
        if (i2 == 3) {
            return new q2l();
        }
        if (i2 == 4) {
            return new vxk(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
