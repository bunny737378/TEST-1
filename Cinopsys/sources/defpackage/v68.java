package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class v68 {
    public final int a;
    public final int b;
    public final boolean c;
    public final long d;
    public final int e;
    public final int f;
    public final Throwable g;

    public /* synthetic */ v68(int i, int i2, boolean z, long j, int i3, int i4, Throwable th, int i5) {
        this(i, i2, (i5 & 4) != 0 ? false : z, (i5 & 8) != 0 ? 0L : j, (i5 & 16) != 0 ? 0 : i3, (i5 & 32) != 0 ? 0 : i4, (i5 & 64) != 0 ? null : th);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v68)) {
            return false;
        }
        v68 v68Var = (v68) obj;
        return this.a == v68Var.a && this.b == v68Var.b && this.c == v68Var.c && this.d == v68Var.d && this.e == v68Var.e && this.f == v68Var.f && e77.i(this.g, v68Var.g);
    }

    public final int hashCode() {
        int iB = bjb.b(this.f, bjb.b(this.e, bjb.d(tb2.d(bjb.b(this.b, Integer.hashCode(this.a) * 31, 31), 31, this.c), 31, this.d), 31), 31);
        Throwable th = this.g;
        return iB + (th == null ? 0 : th.hashCode());
    }

    public final String toString() {
        StringBuilder sbS = cg5.s(this.a, this.b, "ListSyncResult(synced=", ", failed=", ", rateLimited=");
        sbS.append(this.c);
        sbS.append(", retryAfterMs=");
        sbS.append(this.d);
        lra.C(sbS, ", listsImported=", this.e, ", itemsImported=", this.f);
        sbS.append(", failureThrowable=");
        sbS.append(this.g);
        sbS.append(")");
        return sbS.toString();
    }

    public v68(int i, int i2, boolean z, long j, int i3, int i4, Throwable th) {
        this.a = i;
        this.b = i2;
        this.c = z;
        this.d = j;
        this.e = i3;
        this.f = i4;
        this.g = th;
    }
}
