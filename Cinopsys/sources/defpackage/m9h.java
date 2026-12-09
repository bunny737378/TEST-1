package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public interface m9h {
    void C(Integer num);

    Integer D();

    void F(Integer num);

    Integer b();

    default void c(fv3 fv3Var) {
        h(fv3Var != null ? Integer.valueOf(fv3Var.a(9)) : null);
    }

    en d();

    void g(Integer num);

    void h(Integer num);

    Integer j();

    void m(Integer num);

    default fv3 p() {
        Integer numQ = q();
        if (numQ != null) {
            return new fv3(numQ.intValue(), 9);
        }
        return null;
    }

    Integer q();

    Integer s();

    void v(en enVar);
}
