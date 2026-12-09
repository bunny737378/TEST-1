package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class lh1 extends ph1 {
    public final String a;

    public lh1(String str) {
        str.getClass();
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof lh1) && e77.i(this.a, ((lh1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("Error(message=", this.a, ")");
    }
}
