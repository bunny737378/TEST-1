package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class gxf implements kxf {
    public final bxf a;
    public final String b;

    public gxf(bxf bxfVar, String str) {
        str.getClass();
        this.a = bxfVar;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gxf)) {
            return false;
        }
        gxf gxfVar = (gxf) obj;
        return this.a == gxfVar.a && e77.i(this.b, gxfVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Range(field=" + this.a + ", text=" + this.b + ")";
    }
}
