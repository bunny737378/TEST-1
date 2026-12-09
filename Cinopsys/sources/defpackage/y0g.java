package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface y0g {
    default Object a(String str, ja3 ja3Var) {
        return new acd(new UnsupportedOperationException("Removing a follower is not supported on this backend"));
    }

    Object b(int i, int i2, ja3 ja3Var, String str);

    Object c(int i, int i2, ja3 ja3Var, String str);

    default Object d(la3 la3Var) {
        return woi.a;
    }

    default Object e(ja3 ja3Var) {
        return mp4.q;
    }

    oyc f();

    Object g(String str, la3 la3Var);

    default Object h(long j, ja3 ja3Var) {
        return new acd(new UnsupportedOperationException("No follow requests on this backend"));
    }

    default Object i(long j, ja3 ja3Var) {
        return new acd(new UnsupportedOperationException("No follow requests on this backend"));
    }

    oyc j();

    Object k(int i, int i2, ja3 ja3Var, String str);

    default Object l(ja3 ja3Var) {
        return mp4.q;
    }

    Object m(String str, la3 la3Var);

    Object n(String str, la3 la3Var);
}
