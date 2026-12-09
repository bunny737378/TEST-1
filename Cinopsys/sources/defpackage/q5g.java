package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class q5g {
    public final String a;
    public final String b;

    public q5g(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!q5g.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        q5g q5gVar = (q5g) obj;
        return this.a.equals(q5gVar.a) && this.b.equals(q5gVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return this.a + ": " + this.b;
    }
}
