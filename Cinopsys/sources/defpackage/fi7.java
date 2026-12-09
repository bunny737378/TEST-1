package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class fi7 {
    public static final z04 a = bv3.b(1.0f);

    public static final t0b a(ci7 ci7Var) {
        gt gtVar = ci7Var.G;
        if (gtVar != null) {
            return gtVar;
        }
        throw lra.g("LayoutNode should be attached to an owner");
    }
}
