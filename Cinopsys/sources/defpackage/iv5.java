package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class iv5 implements yk9 {
    public static final iv5 b = new iv5(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ iv5(byte b2) {
        this.a = b2;
    }

    @Override // defpackage.yk9
    public final uxc a(Class cls) {
        switch (this.a) {
            case 0:
                if (!pv5.class.isAssignableFrom(cls)) {
                    ds.i("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (uxc) pv5.d(cls.asSubclass(pv5.class)).c(3);
                } catch (Exception e) {
                    fn2.h("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // defpackage.yk9
    public final boolean b(Class cls) {
        switch (this.a) {
            case 0:
                return pv5.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
