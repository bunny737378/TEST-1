package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class t78 {
    public final fjk a;
    public final String b;

    public t78(fjk fjkVar, String str) {
        this.a = fjkVar;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t78)) {
            return false;
        }
        t78 t78Var = (t78) obj;
        return this.a == t78Var.a && this.b.equals(t78Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (System.identityHashCode(this.a) * 31);
    }
}
