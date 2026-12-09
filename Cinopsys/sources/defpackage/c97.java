package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class c97 {
    public final boolean a;
    public final int b;
    public final Throwable c;

    public c97(boolean z, int i, Throwable th) {
        this.a = z;
        this.b = i;
        this.c = th;
    }

    public final int a() {
        return this.b;
    }

    public final boolean b() {
        return this.a;
    }

    public final Throwable c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c97)) {
            return false;
        }
        c97 c97Var = (c97) obj;
        return this.a == c97Var.a && this.b == c97Var.b && e77.i(this.c, c97Var.c);
    }

    public final int hashCode() {
        int iB = bjb.b(this.b, Boolean.hashCode(this.a) * 31, 31);
        Throwable th = this.c;
        return iB + (th == null ? 0 : th.hashCode());
    }

    public final String toString() {
        return "ItemFetchOutcome(success=" + this.a + ", count=" + this.b + ", throwable=" + this.c + ")";
    }

    public /* synthetic */ c97(int i) {
        this(true, i, null);
    }
}
