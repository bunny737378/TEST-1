package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class nh3 implements qh3 {
    public final String a;

    public nh3(String str) {
        str.getClass();
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof nh3) && e77.i(this.a, ((nh3) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("Country(code=", this.a, ")");
    }
}
