package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class tb3 implements id7 {
    public static final tb3 a = new tb3();
    public static final id7 b;
    public static final i9e c;

    static {
        id7 id7VarSerializer = rb3.Companion.serializer();
        b = id7VarSerializer;
        c = id7VarSerializer.e();
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        return (sb3) jv3Var.e(b);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        ((sb3) obj).getClass();
    }

    @Override // defpackage.id7
    public final i9e e() {
        return c;
    }
}
