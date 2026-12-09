package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class hw3 extends iw3 {
    public final String a;

    public hw3(String str) {
        str.getClass();
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof hw3) && e77.i(this.a, ((hw3) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("ShowDetail(backendId=", this.a, ")");
    }
}
