package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qsi implements x30 {
    public final String b;

    public qsi(String str) {
        this.b = str;
    }

    public final String a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof qsi) {
            return this.b.equals(((qsi) obj).b);
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return lra.p("UrlAnnotation(url=", this.b, ")");
    }
}
