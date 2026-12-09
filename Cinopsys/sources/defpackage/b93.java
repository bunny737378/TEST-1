package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class b93 implements c93 {
    public final x73 a;
    public final boolean b;

    public b93(x73 x73Var, boolean z) {
        this.a = x73Var;
        this.b = z;
    }

    public final boolean a() {
        return this.b;
    }

    public final x73 b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b93)) {
            return false;
        }
        b93 b93Var = (b93) obj;
        return this.a == b93Var.a && this.b == b93Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "SetEnabled(type=" + this.a + ", enabled=" + this.b + ")";
    }
}
