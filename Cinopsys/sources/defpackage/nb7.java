package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class nb7 implements id7 {
    public static final nb7 a = new nb7();
    public static final k9e b = zsk.j("kotlinx.serialization.json.JsonNull", n9e.E, new i9e[0]);

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        e9e.e(jv3Var);
        if (jv3Var.x()) {
            throw new ua7(zsk.G("Expected 'null' literal", -1, null, null, null));
        }
        return mb7.INSTANCE;
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        ((mb7) obj).getClass();
        e9e.f(yp4Var);
        yp4Var.e();
    }

    @Override // defpackage.id7
    public final i9e e() {
        return b;
    }
}
