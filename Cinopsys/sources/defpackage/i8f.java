package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class i8f {
    public static final h8f Companion = new h8f();
    public final String a;

    public /* synthetic */ i8f(int i, String str) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
    }

    public final String a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i8f) && e77.i(this.a, ((i8f) obj).a);
    }

    public final int hashCode() {
        String str = this.a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return lra.p("SimklCustomListTimestamps(all=", this.a, ")");
    }
}
