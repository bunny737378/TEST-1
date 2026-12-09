package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class kpb extends k6a {
    public final Object a;
    public final long b;

    public kpb(long j, Object obj) {
        this.a = obj;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kpb)) {
            return false;
        }
        kpb kpbVar = (kpb) obj;
        return this.a.equals(kpbVar.a) && this.b == kpbVar.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "PredictiveBackHandlerInfo(owner=" + this.a + ", compositeKey=" + this.b + ')';
    }
}
