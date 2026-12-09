package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public interface ux5 extends vx5 {
    @Override // defpackage.vx5
    default Object a(ut5 ut5Var, Object obj) {
        return ut5Var.p(obj, this);
    }

    @Override // defpackage.vx5
    default boolean b(gt5 gt5Var) {
        return ((Boolean) gt5Var.j(this)).booleanValue();
    }

    @Override // defpackage.vx5
    default boolean c(et6 et6Var) {
        Map map = rj7.a;
        return Boolean.TRUE.booleanValue();
    }
}
