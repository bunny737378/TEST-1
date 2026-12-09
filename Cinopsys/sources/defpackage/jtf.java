package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class jtf implements qtf {
    public static final itf Companion = new itf();
    public final dli a;
    public final dli b;

    public /* synthetic */ jtf(int i, dli dliVar, dli dliVar2) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = dliVar;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = dliVar2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jtf)) {
            return false;
        }
        jtf jtfVar = (jtf) obj;
        return e77.i(this.a, jtfVar.a) && e77.i(this.b, jtfVar.b);
    }

    public final int hashCode() {
        dli dliVar = this.a;
        int iHashCode = (dliVar == null ? 0 : Integer.hashCode(dliVar.q)) * 31;
        dli dliVar2 = this.b;
        return iHashCode + (dliVar2 != null ? Integer.hashCode(dliVar2.q) : 0);
    }

    public final String toString() {
        return "Fill(min=" + this.a + ", max=" + this.b + ')';
    }

    public jtf() {
        this.a = null;
        this.b = null;
    }
}
