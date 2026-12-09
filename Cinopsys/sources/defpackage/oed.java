package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class oed implements id7 {
    public static final oed a = new oed();
    public static final crb b = y47.b;

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        return Integer.valueOf(mn2.a(jv3Var.u()));
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        ((Number) obj).intValue();
        throw new IllegalStateException("Serialization is not implemented as it is not (yet) needed.");
    }

    @Override // defpackage.id7
    public final i9e e() {
        return b;
    }
}
