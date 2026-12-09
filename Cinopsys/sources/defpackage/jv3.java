package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface jv3 {
    byte A();

    short C();

    float D();

    double F();

    h13 c(i9e i9eVar);

    default Object e(id7 id7Var) {
        id7Var.getClass();
        return id7Var.c(this);
    }

    boolean h();

    char i();

    int p();

    jv3 r(i9e i9eVar);

    String u();

    int v(i9e i9eVar);

    long w();

    boolean x();
}
