package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class z97 extends fy1 {
    public final da7 A;

    public z97(ja3 ja3Var, da7 da7Var) {
        super(1, ja3Var);
        this.A = da7Var;
    }

    @Override // defpackage.fy1
    public final String C() {
        return "AwaitContinuation";
    }

    @Override // defpackage.fy1
    public final Throwable r(da7 da7Var) {
        Throwable thB;
        Object objA0 = this.A.a0();
        if (!(objA0 instanceof ba7) || (thB = ((ba7) objA0).b()) == null) {
            return objA0 instanceof vv2 ? ((vv2) objA0).a : da7Var.z();
        }
        return thB;
    }
}
