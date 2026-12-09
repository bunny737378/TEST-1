package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class o84 implements w84 {
    public final String a;

    public o84(String str) {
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
        return (obj instanceof o84) && e77.i(this.a, ((o84) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("EnrichOverview(backendId=", this.a, ")");
    }
}
