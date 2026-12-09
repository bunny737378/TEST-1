package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class apb {
    public final String a;
    public final double b;

    public apb(String str, double d) {
        str.getClass();
        this.a = str;
        this.b = d;
    }

    public final String a() {
        return this.a;
    }

    public final double b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof apb)) {
            return false;
        }
        apb apbVar = (apb) obj;
        return e77.i(this.a, apbVar.a) && Double.compare(this.b, apbVar.b) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "PreciseRating(backendId=" + this.a + ", rating=" + this.b + ")";
    }
}
