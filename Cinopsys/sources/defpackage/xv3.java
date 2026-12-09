package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class xv3 extends iw3 {
    public final wv0 a;
    public final String b;

    public xv3(wv0 wv0Var, String str) {
        this.a = wv0Var;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xv3)) {
            return false;
        }
        xv3 xv3Var = (xv3) obj;
        return this.a == xv3Var.a && this.b.equals(xv3Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "CrossBackendSwitch(targetBackend=" + this.a + ", pendingUri=" + this.b + ")";
    }
}
