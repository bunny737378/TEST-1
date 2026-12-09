package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class tad {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;

    public tad(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = f5;
        this.f = f6;
        this.g = f7;
        this.h = f8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tad)) {
            return false;
        }
        tad tadVar = (tad) obj;
        return Float.compare(this.a, tadVar.a) == 0 && Float.compare(this.b, tadVar.b) == 0 && Float.compare(this.c, tadVar.c) == 0 && Float.compare(this.d, tadVar.d) == 0 && Float.compare(this.e, tadVar.e) == 0 && Float.compare(this.f, tadVar.f) == 0 && Float.compare(this.g, tadVar.g) == 0 && Float.compare(this.h, tadVar.h) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.h) + fk2.b(this.g, fk2.b(this.f, fk2.b(this.e, fk2.b(this.d, fk2.b(this.c, fk2.b(this.b, Float.hashCode(this.a) * 31, 31), 31), 31), 31), 961), 31);
    }

    public final String toString() {
        StringBuilder sbT = cg5.t("ResolvedGlassOptics(refractionStrength=", this.a, ", refractionFoldStrength=", this.b, ", refractionHeightPx=");
        tb2.z(sbT, this.c, ", refractionScalePx=", this.d, ", depth=");
        tb2.z(sbT, this.e, ", blurRadiusPx=", this.f, ", progressive=null, refractionDetailIntensity=");
        sbT.append(this.g);
        sbT.append(", edgeRefractionWidthPx=");
        sbT.append(this.h);
        sbT.append(")");
        return sbT.toString();
    }
}
