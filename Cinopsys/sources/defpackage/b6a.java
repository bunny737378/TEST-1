package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class b6a {
    public final int a;
    public final float b;
    public final float c;
    public final float d;
    public final long e;

    public b6a(int i, float f, float f2, float f3, long j) {
        this.a = i;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = j;
    }

    public final float a() {
        return this.b;
    }

    public final int b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && b6a.class == obj.getClass()) {
            b6a b6aVar = (b6a) obj;
            return this.c == b6aVar.c && this.d == b6aVar.d && this.b == b6aVar.b && this.a == b6aVar.a && this.e == b6aVar.e;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + bjb.b(this.a, fk2.b(this.b, fk2.b(this.d, Float.hashCode(this.c) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbT = cg5.t("NavigationEvent(touchX=", this.c, ", touchY=", this.d, ", progress=");
        sbT.append(this.b);
        sbT.append(", swipeEdge=");
        sbT.append(this.a);
        sbT.append(", frameTimeMillis=");
        return cg5.q(sbT, this.e, ")");
    }
}
