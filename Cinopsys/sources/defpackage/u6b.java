package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class u6b extends l7b {
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;

    public u6b(float f, float f2, float f3, float f4, float f5, float f6) {
        super(2);
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = f4;
        this.g = f5;
        this.h = f6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u6b)) {
            return false;
        }
        u6b u6bVar = (u6b) obj;
        return Float.compare(this.c, u6bVar.c) == 0 && Float.compare(this.d, u6bVar.d) == 0 && Float.compare(this.e, u6bVar.e) == 0 && Float.compare(this.f, u6bVar.f) == 0 && Float.compare(this.g, u6bVar.g) == 0 && Float.compare(this.h, u6bVar.h) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.h) + fk2.b(this.g, fk2.b(this.f, fk2.b(this.e, fk2.b(this.d, Float.hashCode(this.c) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbT = cg5.t("CurveTo(x1=", this.c, ", y1=", this.d, ", x2=");
        tb2.z(sbT, this.e, ", y2=", this.f, ", x3=");
        sbT.append(this.g);
        sbT.append(", y3=");
        sbT.append(this.h);
        sbT.append(")");
        return sbT.toString();
    }
}
