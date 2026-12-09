package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zhf implements aif {
    public final String a;
    public final x3f b;

    public zhf(String str, x3f x3fVar) {
        str.getClass();
        this.a = str;
        this.b = x3fVar;
    }

    public final x3f a() {
        return this.b;
    }

    public final String b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zhf)) {
            return false;
        }
        zhf zhfVar = (zhf) obj;
        return e77.i(this.a, zhfVar.a) && e77.i(this.b, zhfVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        x3f x3fVar = this.b;
        return iHashCode + (x3fVar == null ? 0 : x3fVar.hashCode());
    }

    public final String toString() {
        return "Success(type=" + this.a + ", body=" + this.b + ")";
    }
}
