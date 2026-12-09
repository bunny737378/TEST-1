package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class y6b extends l7b {
    public final float c;
    public final float d;
    public final float e;
    public final float f;

    public y6b(float f, float f2, float f3, float f4) {
        super(1);
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y6b)) {
            return false;
        }
        y6b y6bVar = (y6b) obj;
        return Float.compare(this.c, y6bVar.c) == 0 && Float.compare(this.d, y6bVar.d) == 0 && Float.compare(this.e, y6bVar.e) == 0 && Float.compare(this.f, y6bVar.f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f) + fk2.b(this.e, fk2.b(this.d, Float.hashCode(this.c) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbT = cg5.t("QuadTo(x1=", this.c, ", y1=", this.d, ", x2=");
        sbT.append(this.e);
        sbT.append(", y2=");
        sbT.append(this.f);
        sbT.append(")");
        return sbT.toString();
    }
}
