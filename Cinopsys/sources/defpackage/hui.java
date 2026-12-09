package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class hui {
    public final gt5 a;
    public final gt5 b;

    public hui(gt5 gt5Var, gt5 gt5Var2) {
        this.a = gt5Var;
        this.b = gt5Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hui)) {
            return false;
        }
        hui huiVar = (hui) obj;
        return this.a.equals(huiVar.a) && this.b.equals(huiVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Request(onReceive=" + this.a + ", onError=" + this.b + ')';
    }
}
