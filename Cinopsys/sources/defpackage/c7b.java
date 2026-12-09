package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class c7b extends l7b {
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;

    public c7b(float f, float f2, float f3, float f4, float f5, float f6) {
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
        if (!(obj instanceof c7b)) {
            return false;
        }
        c7b c7bVar = (c7b) obj;
        return Float.compare(this.c, c7bVar.c) == 0 && Float.compare(this.d, c7bVar.d) == 0 && Float.compare(this.e, c7bVar.e) == 0 && Float.compare(this.f, c7bVar.f) == 0 && Float.compare(this.g, c7bVar.g) == 0 && Float.compare(this.h, c7bVar.h) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.h) + fk2.b(this.g, fk2.b(this.f, fk2.b(this.e, fk2.b(this.d, Float.hashCode(this.c) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbT = cg5.t("RelativeCurveTo(dx1=", this.c, ", dy1=", this.d, ", dx2=");
        tb2.z(sbT, this.e, ", dy2=", this.f, ", dx3=");
        sbT.append(this.g);
        sbT.append(", dy3=");
        sbT.append(this.h);
        sbT.append(")");
        return sbT.toString();
    }
}
