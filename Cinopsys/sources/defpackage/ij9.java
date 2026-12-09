package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class ij9 {
    public final qt6 a;
    public final Map b;

    public ij9(qt6 qt6Var, Map map) {
        this.a = qt6Var;
        this.b = i53.Q(map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ij9)) {
            return false;
        }
        ij9 ij9Var = (ij9) obj;
        return e77.i(this.a, ij9Var.a) && e77.i(this.b, ij9Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Value(image=" + this.a + ", extras=" + this.b + ")";
    }
}
