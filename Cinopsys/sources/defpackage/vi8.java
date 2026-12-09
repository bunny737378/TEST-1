package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class vi8 implements yk9 {
    public yk9[] a;

    @Override // defpackage.yk9
    public final uxc a(Class cls) {
        for (yk9 yk9Var : this.a) {
            if (yk9Var.b(cls)) {
                return yk9Var.a(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // defpackage.yk9
    public final boolean b(Class cls) {
        for (yk9 yk9Var : this.a) {
            if (yk9Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
