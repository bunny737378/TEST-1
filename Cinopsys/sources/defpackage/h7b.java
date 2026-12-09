package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class h7b extends l7b {
    public final float c;
    public final float d;
    public final float e;
    public final float f;

    public h7b(float f, float f2, float f3, float f4) {
        super(2);
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h7b)) {
            return false;
        }
        h7b h7bVar = (h7b) obj;
        return Float.compare(this.c, h7bVar.c) == 0 && Float.compare(this.d, h7bVar.d) == 0 && Float.compare(this.e, h7bVar.e) == 0 && Float.compare(this.f, h7bVar.f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f) + fk2.b(this.e, fk2.b(this.d, Float.hashCode(this.c) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbT = cg5.t("RelativeReflectiveCurveTo(dx1=", this.c, ", dy1=", this.d, ", dx2=");
        sbT.append(this.e);
        sbT.append(", dy2=");
        sbT.append(this.f);
        sbT.append(")");
        return sbT.toString();
    }
}
