package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class w2f {
    public static final v2f Companion = new v2f();
    public final String a;
    public final mqf b;
    public final a4f c;
    public final rgf d;
    public final l8f e;

    public /* synthetic */ w2f(int i, String str, mqf mqfVar, a4f a4fVar, rgf rgfVar, l8f l8fVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = mqfVar;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = a4fVar;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = rgfVar;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = l8fVar;
        }
    }

    public final a4f a() {
        return this.c;
    }

    public final l8f b() {
        return this.e;
    }

    public final rgf c() {
        return this.d;
    }

    public final mqf d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w2f)) {
            return false;
        }
        w2f w2fVar = (w2f) obj;
        return e77.i(this.a, w2fVar.a) && e77.i(this.b, w2fVar.b) && e77.i(this.c, w2fVar.c) && e77.i(this.d, w2fVar.d) && e77.i(this.e, w2fVar.e);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        mqf mqfVar = this.b;
        int iHashCode2 = (iHashCode + (mqfVar == null ? 0 : mqfVar.hashCode())) * 31;
        a4f a4fVar = this.c;
        int iHashCode3 = (iHashCode2 + (a4fVar == null ? 0 : a4fVar.hashCode())) * 31;
        rgf rgfVar = this.d;
        int iHashCode4 = (iHashCode3 + (rgfVar == null ? 0 : rgfVar.hashCode())) * 31;
        l8f l8fVar = this.e;
        return iHashCode4 + (l8fVar != null ? l8fVar.hashCode() : 0);
    }

    public final String toString() {
        return "SimklActivitiesDto(all=" + this.a + ", tvShows=" + this.b + ", anime=" + this.c + ", movies=" + this.d + ", customLists=" + this.e + ")";
    }
}
