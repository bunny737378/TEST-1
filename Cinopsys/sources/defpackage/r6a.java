package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class r6a {
    public final lw3 a;
    public final mx3 b;

    public r6a(lw3 lw3Var, mx3 mx3Var) {
        this.a = lw3Var;
        this.b = mx3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r6a)) {
            return false;
        }
        r6a r6aVar = (r6a) obj;
        return this.a == r6aVar.a && this.b == r6aVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "NavigationPreferences(defaultBottomTab=" + this.a + ", defaultMediaTab=" + this.b + ")";
    }

    public /* synthetic */ r6a() {
        this(lw3.t, mx3.t);
    }
}
