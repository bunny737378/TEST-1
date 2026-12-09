package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class m1h {
    public static final m1h f = new m1h(false, 9205357640488583168L, 0.0f, xad.q, false);
    public final boolean a;
    public final long b;
    public final float c;
    public final xad d;
    public final boolean e;

    public m1h(boolean z, long j, float f2, xad xadVar, boolean z2) {
        this.a = z;
        this.b = j;
        this.c = f2;
        this.d = xadVar;
        this.e = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m1h)) {
            return false;
        }
        m1h m1hVar = (m1h) obj;
        return this.a == m1hVar.a && rma.c(this.b, m1hVar.b) && Float.compare(this.c, m1hVar.c) == 0 && this.d == m1hVar.d && this.e == m1hVar.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + ((this.d.hashCode() + fk2.b(this.c, bjb.d(Boolean.hashCode(this.a) * 31, 31, this.b), 31)) * 31);
    }

    public final String toString() {
        String strK = rma.k(this.b);
        StringBuilder sb = new StringBuilder("TextFieldHandleState(visible=");
        sb.append(this.a);
        sb.append(", position=");
        sb.append(strK);
        sb.append(", lineHeight=");
        sb.append(this.c);
        sb.append(", direction=");
        sb.append(this.d);
        sb.append(", handlesCrossed=");
        return lra.r(sb, this.e, ")");
    }
}
