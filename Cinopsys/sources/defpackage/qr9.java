package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface qr9 extends sr9 {
    @Override // defpackage.sr9
    default Object a(ut5 ut5Var, Object obj) {
        return ut5Var.p(obj, this);
    }

    @Override // defpackage.sr9
    default boolean f(gt5 gt5Var) {
        return ((Boolean) gt5Var.j(this)).booleanValue();
    }
}
