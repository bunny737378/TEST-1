package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class aa2 extends x97 implements z92 {
    public final da7 y;

    public aa2(da7 da7Var) {
        this.y = da7Var;
    }

    @Override // defpackage.z92
    public final boolean b(Throwable th) {
        return l().L(th);
    }

    @Override // defpackage.z92
    public final u97 getParent() {
        return l();
    }

    @Override // defpackage.x97
    public final boolean m() {
        return true;
    }

    @Override // defpackage.x97
    public final void n(Throwable th) {
        this.y.F(l());
    }
}
