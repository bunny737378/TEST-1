package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class sp2 extends jz1 {
    public final String e;

    public sp2(String str) {
        str.getClass();
        this.e = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof sp2) && e77.i(this.e, ((sp2) obj).e);
    }

    public final String f0() {
        return this.e;
    }

    public final int hashCode() {
        return this.e.hashCode();
    }

    public final String toString() {
        return lra.p("Season(backendId=", this.e, ")");
    }
}
