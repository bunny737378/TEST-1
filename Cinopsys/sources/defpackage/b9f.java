package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class b9f {
    public static final a9f Companion = new a9f();
    public final ugf a;
    public final e9f b;

    public /* synthetic */ b9f(int i, ugf ugfVar, e9f e9fVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = ugfVar;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = e9fVar;
        }
    }

    public final e9f a() {
        return this.b;
    }

    public final ugf b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b9f)) {
            return false;
        }
        b9f b9fVar = (b9f) obj;
        return e77.i(this.a, b9fVar.a) && e77.i(this.b, b9fVar.b);
    }

    public final int hashCode() {
        ugf ugfVar = this.a;
        int iHashCode = (ugfVar == null ? 0 : ugfVar.hashCode()) * 31;
        e9f e9fVar = this.b;
        return iHashCode + (e9fVar != null ? e9fVar.hashCode() : 0);
    }

    public final String toString() {
        return "SimklEditMemoError(request=" + this.a + ", error=" + this.b + ")";
    }
}
