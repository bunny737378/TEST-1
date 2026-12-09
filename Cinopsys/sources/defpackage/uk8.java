package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class uk8 extends wk8 {
    public final String a;
    public final Exception b;

    public uk8(String str) {
        this.a = str;
        this.b = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uk8)) {
            return false;
        }
        uk8 uk8Var = (uk8) obj;
        return e77.i(this.a, uk8Var.a) && e77.i(this.b, uk8Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Exception exc = this.b;
        return iHashCode + (exc == null ? 0 : exc.hashCode());
    }

    public final String toString() {
        return "Error(message=" + this.a + ", cause=" + this.b + ")";
    }

    public uk8(Exception exc, String str) {
        this.a = str;
        this.b = exc;
    }
}
