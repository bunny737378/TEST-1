package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class q8j {
    public static final p8j Companion = new p8j();
    public final long a;
    public final String b;

    public /* synthetic */ q8j(int i, long j, String str) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, o8j.a.e());
            throw null;
        }
        this.a = j;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q8j)) {
            return false;
        }
        q8j q8jVar = (q8j) obj;
        return this.a == q8jVar.a && e77.i(this.b, q8jVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WebBillingPrice(amountMicros=");
        sb.append(this.a);
        sb.append(", currency=");
        return tb2.p(sb, this.b, ')');
    }
}
