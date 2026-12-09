package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class cgi {
    public final r0h a;
    public final ni1 b;

    public cgi(r0h r0hVar, ni1 ni1Var) {
        this.a = r0hVar;
        this.b = ni1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof cgi) {
            cgi cgiVar = (cgi) obj;
            return this.a.equals(cgiVar.a) && this.b == cgiVar.b;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "TransformedText(text=" + ((Object) this.a) + ", offsetMapping=" + this.b + ")";
    }
}
