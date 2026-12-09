package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class nj1 implements pj1 {
    public final String a;

    public nj1(String str) {
        str.getClass();
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof nj1) && e77.i(this.a, ((nj1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("Unblock(key=", this.a, ")");
    }
}
