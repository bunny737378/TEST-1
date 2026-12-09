package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class mae {
    public final vae a;
    public final zc0 b;

    public mae(vae vaeVar, zc0 zc0Var) {
        this.a = vaeVar;
        this.b = zc0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mae)) {
            return false;
        }
        mae maeVar = (mae) obj;
        return this.a.equals(maeVar.a) && this.b.equals(maeVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + (oz4.t.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SessionEvent(eventType=" + oz4.t + ", sessionData=" + this.a + ", applicationInfo=" + this.b + ')';
    }
}
