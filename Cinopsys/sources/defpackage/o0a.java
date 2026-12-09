package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class o0a {
    public final String a;
    public final String b;

    public o0a(String str, String str2) {
        str.getClass();
        str2.getClass();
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
        if (!(obj instanceof o0a)) {
            return false;
        }
        o0a o0aVar = (o0a) obj;
        return e77.i(this.a, o0aVar.a) && e77.i(this.b, o0aVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return bjb.q("MovieEntityTitleRow(backendId=", this.a, ", title=", this.b, ")");
    }
}
