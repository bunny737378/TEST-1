package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class r6l extends a1l {
    private static final r6l zzb;

    static {
        r6l r6lVar = new r6l();
        zzb = r6lVar;
        a1l.f(r6l.class, r6lVar);
    }

    public static r6l r() {
        return zzb;
    }

    @Override // defpackage.a1l
    public final Object j(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new v3l(zzb, "\u0004\u0000", null);
        }
        if (i2 == 3) {
            return new r6l();
        }
        byte b = 5;
        if (i2 == 4) {
            return new vxk(b);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
