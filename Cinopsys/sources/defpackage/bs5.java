package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class bs5 {
    public final o85 a;
    public final mui b;

    public bs5(o85 o85Var, mui muiVar) {
        o85Var.getClass();
        muiVar.getClass();
        this.a = o85Var;
        this.b = muiVar;
    }

    public final mui a() {
        return this.b;
    }

    public final o85 b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bs5)) {
            return false;
        }
        bs5 bs5Var = (bs5) obj;
        return e77.i(this.a, bs5Var.a) && e77.i(this.b, bs5Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "FriendActivityItem(user=" + this.a + ", history=" + this.b + ")";
    }
}
