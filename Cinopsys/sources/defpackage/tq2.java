package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class tq2 extends vq2 {
    public final String a;

    public tq2(String str) {
        str.getClass();
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof tq2) && e77.i(this.a, ((tq2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("Spoiler(content=", this.a, ")");
    }
}
