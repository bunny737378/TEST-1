package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class kaj {
    public static final jaj Companion = new jaj();
    public final String a;

    public /* synthetic */ kaj(int i, String str) {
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
        return (obj instanceof kaj) && e77.i(this.a, ((kaj) obj).a);
    }

    public final int hashCode() {
        String str = this.a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return lra.p("WetrakrApiError(error=", this.a, ")");
    }
}
