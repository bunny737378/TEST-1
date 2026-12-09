package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class t6d {
    public final mx6 a;
    public final mx6 b;
    public final deb c;
    public final deb d;

    public t6d(mx6 mx6Var, mx6 mx6Var2, deb debVar, deb debVar2) {
        mx6Var.getClass();
        mx6Var2.getClass();
        this.a = mx6Var;
        this.b = mx6Var2;
        this.c = debVar;
        this.d = debVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t6d)) {
            return false;
        }
        t6d t6dVar = (t6d) obj;
        return e77.i(this.a, t6dVar.a) && e77.i(this.b, t6dVar.b) && this.c.equals(t6dVar.c) && this.d.equals(t6dVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + fk2.d(this.b, this.a.hashCode() * 31, 31)) * 31);
    }

    public final String toString() {
        return "Saved(movieOrder=" + this.a + ", showOrder=" + this.b + ", movieHidden=" + this.c + ", showHidden=" + this.d + ")";
    }
}
