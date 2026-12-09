package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class rp2 extends jz1 {
    public final String e;

    public rp2(String str) {
        str.getClass();
        this.e = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof rp2) && e77.i(this.e, ((rp2) obj).e);
    }

    public final String f0() {
        return this.e;
    }

    public final int hashCode() {
        return this.e.hashCode();
    }

    public final String toString() {
        return lra.p("Movie(backendId=", this.e, ")");
    }
}
