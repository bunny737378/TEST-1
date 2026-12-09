package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class nb3 implements ux5 {
    public final d74 a;

    public nb3(d74 d74Var) {
        this.a = d74Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof nb3) && this.a == ((nb3) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "CornerRadiusModifier(radius=" + this.a + ')';
    }
}
