package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class t52 implements u52 {
    public final String a;

    public t52(String str) {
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
        return (obj instanceof t52) && e77.i(this.a, ((t52) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("UpdateMessage(message=", this.a, ")");
    }
}
