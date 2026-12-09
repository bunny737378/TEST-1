package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class at6 {
    public static final at6 a;

    static {
        bt6 bt6Var = bt6.a;
        a = new at6();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof at6)) {
            return false;
        }
        bt6 bt6Var = bt6.a;
        return true;
    }

    public final int hashCode() {
        return bt6.a.hashCode();
    }

    public final String toString() {
        return "Identity(" + bt6.a + ')';
    }
}
