package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class aa7 extends x97 {
    public final aa2 A;
    public final Object B;
    public final da7 y;
    public final ba7 z;

    public aa7(da7 da7Var, ba7 ba7Var, aa2 aa2Var, Object obj) {
        this.y = da7Var;
        this.z = ba7Var;
        this.A = aa2Var;
        this.B = obj;
    }

    @Override // defpackage.x97
    public final boolean m() {
        return false;
    }

    @Override // defpackage.x97
    public final void n(Throwable th) {
        aa2 aa2Var = this.A;
        aa2 aa2VarJ0 = da7.j0(aa2Var);
        da7 da7Var = this.y;
        ba7 ba7Var = this.z;
        Object obj = this.B;
        if (aa2VarJ0 == null || !da7Var.r0(ba7Var, aa2VarJ0, obj)) {
            ba7Var.q.e(new sw7(2), 2);
            aa2 aa2VarJ1 = da7.j0(aa2Var);
            if (aa2VarJ1 == null || !da7Var.r0(ba7Var, aa2VarJ1, obj)) {
                da7Var.k(da7Var.S(ba7Var, obj));
            }
        }
    }
}
