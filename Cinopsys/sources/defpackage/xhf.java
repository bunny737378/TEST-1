package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class xhf {
    public final int a;
    public final boolean b;

    public xhf(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public final boolean a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xhf)) {
            return false;
        }
        xhf xhfVar = (xhf) obj;
        return this.a == xhfVar.a && this.b == xhfVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "RatingsPullResult(count=" + this.a + ", clearsSkipped=" + this.b + ")";
    }
}
