package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class s6b extends l7b {
    public final float c;
    public final float d;
    public final float e;
    public final boolean f;
    public final boolean g;
    public final float h;
    public final float i;

    public s6b(float f, float f2, float f3, boolean z, boolean z2, float f4, float f5) {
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
        if (!(obj instanceof s6b)) {
            return false;
        }
        s6b s6bVar = (s6b) obj;
        return Float.compare(this.c, s6bVar.c) == 0 && Float.compare(this.d, s6bVar.d) == 0 && Float.compare(this.e, s6bVar.e) == 0 && this.f == s6bVar.f && this.g == s6bVar.g && Float.compare(this.h, s6bVar.h) == 0 && Float.compare(this.i, s6bVar.i) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.i) + fk2.b(this.h, tb2.d(tb2.d(fk2.b(this.e, fk2.b(this.d, Float.hashCode(this.c) * 31, 31), 31), 31, this.f), 31, this.g), 31);
    }

    public final String toString() {
        StringBuilder sbT = cg5.t("ArcTo(horizontalEllipseRadius=", this.c, ", verticalEllipseRadius=", this.d, ", theta=");
        sbT.append(this.e);
        sbT.append(", isMoreThanHalf=");
        sbT.append(this.f);
        sbT.append(", isPositiveArc=");
        sbT.append(this.g);
        sbT.append(", arcStartX=");
        sbT.append(this.h);
        sbT.append(", arcStartY=");
        return bvc.k(sbT, this.i, ")");
    }
}
