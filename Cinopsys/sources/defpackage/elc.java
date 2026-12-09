package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class elc {
    public final int a;
    public final int b;
    public final int c;
    public final boolean d;
    public final int e;

    public elc(boolean z, int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = z;
        this.e = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof elc)) {
            return false;
        }
        elc elcVar = (elc) obj;
        return this.a == elcVar.a && this.b == elcVar.b && this.c == elcVar.c && this.d == elcVar.d && this.e == elcVar.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + tb2.d(bjb.b(this.c, bjb.b(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31, this.d);
    }

    public final String toString() {
        StringBuilder sbS = cg5.s(this.a, this.b, "PushResult(synced=", ", failed=", ", cleanedUp=");
        bvc.y(sbS, this.c, ", needsRetry=", this.d, ", prunedAtRetryCap=");
        return bjb.r(sbS, this.e, ")");
    }

    public /* synthetic */ elc() {
        this(false, 0, 0, 0, 0);
    }
}
