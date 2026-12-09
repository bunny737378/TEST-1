package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class dse {
    public final String a;
    public final String b;

    public dse(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dse)) {
            return false;
        }
        dse dseVar = (dse) obj;
        return e77.i(this.a, dseVar.a) && e77.i(this.b, dseVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return bjb.q("ShowWatchedAt(backendId=", this.a, ", watchedAt=", this.b, ")");
    }
}
