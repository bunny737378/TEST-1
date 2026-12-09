package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class l60 extends n60 {
    public final String a;
    public final Throwable b;

    public l60(String str, Throwable th) {
        str.getClass();
        this.a = str;
        this.b = th;
    }

    public final String a() {
        return this.a;
    }

    public final Throwable b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l60)) {
            return false;
        }
        l60 l60Var = (l60) obj;
        return e77.i(this.a, l60Var.a) && e77.i(this.b, l60Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Throwable th = this.b;
        return iHashCode + (th == null ? 0 : th.hashCode());
    }

    public final String toString() {
        return "Error(message=" + this.a + ", throwable=" + this.b + ")";
    }

    public /* synthetic */ l60(String str) {
        this(str, null);
    }
}
