package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class di0 {
    public final hoe a;
    public final gi0 b;

    public di0(hoe hoeVar, gi0 gi0Var) {
        this.a = hoeVar;
        this.b = gi0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof di0)) {
            return false;
        }
        di0 di0Var = (di0) obj;
        return this.a.equals(di0Var.a) && this.b.equals(di0Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
