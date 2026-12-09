package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface dd0 {
    default void C(ut5 ut5Var, Object obj) {
        ut5Var.p(y(), obj);
    }

    void a(int i, Object obj);

    void b(Object obj);

    default void e() {
        Object objY = y();
        g03 g03Var = objY instanceof g03 ? (g03) objY : null;
        if (g03Var != null) {
            g03Var.i();
        }
    }

    void g(int i, int i2, int i3);

    void h(int i, int i2);

    void p();

    void v(int i, Object obj);

    Object y();

    default void w() {
    }
}
