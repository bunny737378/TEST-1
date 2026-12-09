package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class gga implements id7 {
    public static final gga a = new gga();
    public static final fga b = fga.a;

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        throw new o9e("'kotlin.Nothing' does not have instances");
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        ((Void) obj).getClass();
        throw new o9e("'kotlin.Nothing' cannot be serialized");
    }

    @Override // defpackage.id7
    public final i9e e() {
        return b;
    }
}
