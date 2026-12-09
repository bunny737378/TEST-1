package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class b7b extends l7b {
    public final float c;
    public final float d;
    public final float e;
    public final boolean f;
    public final boolean g;
    public final float h;
    public final float i;

    public b7b(float f, float f2, float f3, boolean z, boolean z2, float f4, float f5) {
        super(3);
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = z;
        this.g = z2;
        this.h = f4;
        this.i = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b7b)) {
            return false;
        }
        b7b b7bVar = (b7b) obj;
        return Float.compare(this.c, b7bVar.c) == 0 && Float.compare(this.d, b7bVar.d) == 0 && Float.compare(this.e, b7bVar.e) == 0 && this.f == b7bVar.f && this.g == b7bVar.g && Float.compare(this.h, b7bVar.h) == 0 && Float.compare(this.i, b7bVar.i) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.i) + fk2.b(this.h, tb2.d(tb2.d(fk2.b(this.e, fk2.b(this.d, Float.hashCode(this.c) * 31, 31), 31), 31, this.f), 31, this.g), 31);
    }

    public final String toString() {
        StringBuilder sbT = cg5.t("RelativeArcTo(horizontalEllipseRadius=", this.c, ", verticalEllipseRadius=", this.d, ", theta=");
        sbT.append(this.e);
        sbT.append(", isMoreThanHalf=");
        sbT.append(this.f);
        sbT.append(", isPositiveArc=");
        sbT.append(this.g);
        sbT.append(", arcStartDx=");
        sbT.append(this.h);
        sbT.append(", arcStartDy=");
        return bvc.k(sbT, this.i, ")");
    }
}
