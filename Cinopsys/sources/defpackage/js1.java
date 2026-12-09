package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface js1 extends ls1 {
    default void a(Throwable th) {
        Object acdVar;
        ja3 ja3VarD = d();
        if (th != null) {
            acdVar = new acd(th);
        } else {
            ls1.a.getClass();
            acdVar = woi.a;
        }
        ja3VarD.f(acdVar);
    }

    default void b() {
        ja3 ja3VarD = d();
        ls1.a.getClass();
        ja3VarD.f(woi.a);
    }

    Throwable c();

    ja3 d();
}
