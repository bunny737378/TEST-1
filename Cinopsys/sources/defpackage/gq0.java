package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class gq0 {
    public final Object a;
    public final frb b;

    public gq0(Object obj, frb frbVar) {
        this.a = obj;
        this.b = frbVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof gq0)) {
            return false;
        }
        gq0 gq0Var = (gq0) obj;
        return this.a.equals(gq0Var.a) && this.b.equals(gq0Var.b);
    }

    public final int hashCode() {
        return ((((1000003 * 1000003) ^ this.a.hashCode()) * 1000003) ^ this.b.hashCode()) * (-721379959);
    }

    public final String toString() {
        return "Event{code=null, payload=" + this.a + ", priority=" + this.b + ", productData=null, eventContext=null}";
    }
}
