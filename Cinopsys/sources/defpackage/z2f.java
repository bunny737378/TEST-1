package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class z2f {
    public static final y2f Companion = new y2f();
    public final c3f a;
    public final f3f b;

    public /* synthetic */ z2f(int i, c3f c3fVar, f3f f3fVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = c3fVar;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = f3fVar;
        }
    }

    public final c3f a() {
        return this.a;
    }

    public final f3f b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z2f)) {
            return false;
        }
        z2f z2fVar = (z2f) obj;
        return e77.i(this.a, z2fVar.a) && e77.i(this.b, z2fVar.b);
    }

    public final int hashCode() {
        c3f c3fVar = this.a;
        int iHashCode = (c3fVar == null ? 0 : c3fVar.hashCode()) * 31;
        f3f f3fVar = this.b;
        return iHashCode + (f3fVar != null ? f3fVar.hashCode() : 0);
    }

    public final String toString() {
        return "SimklAddStatus(request=" + this.a + ", response=" + this.b + ")";
    }
}
