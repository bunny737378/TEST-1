package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ez8 {
    public final String a;
    public final long b;
    public final pbd c;

    public ez8(String str, long j, pbd pbdVar) {
        str.getClass();
        this.a = str;
        this.b = j;
        this.c = pbdVar;
    }

    public final long a() {
        return this.b;
    }

    public final pbd b() {
        return this.c;
    }

    public final String c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ez8) {
            ez8 ez8Var = (ez8) obj;
            return e77.i(this.a, ez8Var.a) && this.b == ez8Var.b && this.c == ez8Var.c;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + bjb.d(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return "CachedProfile(slug=" + this.a + ", at=" + this.b + ", response=" + this.c + ")";
    }
}
