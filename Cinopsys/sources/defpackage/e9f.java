package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class e9f {
    public static final d9f Companion = new d9f();
    public final String a;

    public /* synthetic */ e9f(int i, String str) {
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
        return (obj instanceof e9f) && e77.i(this.a, ((e9f) obj).a);
    }

    public final int hashCode() {
        String str = this.a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return lra.p("SimklEditMemoErrorCode(code=", this.a, ")");
    }
}
