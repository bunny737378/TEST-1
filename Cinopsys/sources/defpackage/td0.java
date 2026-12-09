package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface td0 extends qh7 {
    xa9 G0(ud0 ud0Var, sa9 sa9Var, long j);

    @Override // defpackage.qh7
    default xa9 c(ab9 ab9Var, sa9 sa9Var, long j) {
        lib libVarI = sa9Var.I(j);
        return ab9Var.a0(libVarI.q, libVarI.t, np4.q, new r20(libVarI, (byte) 1));
    }

    boolean r(long j);

    default boolean w0(pg8 pg8Var) {
        return false;
    }
}
