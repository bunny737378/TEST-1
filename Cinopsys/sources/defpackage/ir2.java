package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ir2 implements mr2 {
    public final String a;

    public ir2(String str) {
        str.getClass();
        this.a = str;
    }

    public final String a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ir2) && e77.i(this.a, ((ir2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("Movie(backendId=", this.a, ")");
    }
}
