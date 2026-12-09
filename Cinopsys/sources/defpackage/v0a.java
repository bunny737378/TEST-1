package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class v0a {
    public final String a;
    public final String b;

    public v0a(String str, String str2) {
        str.getClass();
        this.a = str;
        this.b = str2;
    }

    public final String a() {
        return this.a;
    }

    public final String b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v0a)) {
            return false;
        }
        v0a v0aVar = (v0a) obj;
        return e77.i(this.a, v0aVar.a) && e77.i(this.b, v0aVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return bjb.q("MovieResolveCandidate(backendId=", this.a, ", imdbId=", this.b, ")");
    }
}
