package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class x09 implements b19 {
    public final String a;

    public x09(String str) {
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
        return (obj instanceof x09) && e77.i(this.a, ((x09) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("Found(playId=", this.a, ")");
    }
}
