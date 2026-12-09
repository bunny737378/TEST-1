package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class udd extends vdd {
    public final String a;

    public udd(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof udd) && this.a.equals(((udd) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("NotEligible(reason=", this.a, ")");
    }
}
