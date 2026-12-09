package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class tp2 extends jz1 {
    public final String e;

    public tp2(String str) {
        str.getClass();
        this.e = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof tp2) && e77.i(this.e, ((tp2) obj).e);
    }

    public final String f0() {
        return this.e;
    }

    public final int hashCode() {
        return this.e.hashCode();
    }

    public final String toString() {
        return lra.p("Show(backendId=", this.e, ")");
    }
}
