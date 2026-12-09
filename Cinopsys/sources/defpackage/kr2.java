package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class kr2 implements mr2 {
    public final String a;

    public kr2(String str) {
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
        return (obj instanceof kr2) && e77.i(this.a, ((kr2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("Show(backendId=", this.a, ")");
    }
}
