package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zk0 {
    public final un9 a;
    public final mx6 b;

    public zk0(un9 un9Var, mx6 mx6Var) {
        un9Var.getClass();
        mx6Var.getClass();
        this.a = un9Var;
        this.b = mx6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zk0)) {
            return false;
        }
        zk0 zk0Var = (zk0) obj;
        return this.a == zk0Var.a && e77.i(this.b, zk0Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "AttentionSection(reason=" + this.a + ", rows=" + this.b + ")";
    }
}
