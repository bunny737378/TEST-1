package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class yee implements pfe {
    public final wv0 a;
    public final i4 b;

    public yee(wv0 wv0Var, i4 i4Var) {
        this.a = wv0Var;
        this.b = i4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yee)) {
            return false;
        }
        yee yeeVar = (yee) obj;
        return this.a == yeeVar.a && this.b == yeeVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "SetServiceAccent(backend=" + this.a + ", theme=" + this.b + ")";
    }
}
