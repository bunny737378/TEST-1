package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class ee8 implements id7 {
    public static final ee8 a = new ee8();
    public static final aw7 b;
    public static final i9e c;

    static {
        aw7 aw7VarK = rn3.k(od8.Companion.serializer(), uwi.a);
        b = aw7VarK;
        c = aw7VarK.c;
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        return (Map) b.c(jv3Var);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        ((Map) obj).getClass();
    }

    @Override // defpackage.id7
    public final i9e e() {
        return c;
    }
}
