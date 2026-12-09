package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class c6g implements e6g {
    public final String a;
    public final h6g b;

    public c6g(String str, h6g h6gVar) {
        this.a = str;
        this.b = h6gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c6g)) {
            return false;
        }
        c6g c6gVar = (c6g) obj;
        return this.a.equals(c6gVar.a) && this.b.equals(c6gVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Set(key=" + this.a + ", value=" + this.b + ')';
    }
}
