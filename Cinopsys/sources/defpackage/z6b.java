package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class z6b extends l7b {
    public final float c;
    public final float d;
    public final float e;
    public final float f;

    public z6b(float f, float f2, float f3, float f4) {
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
        if (!(obj instanceof z6b)) {
            return false;
        }
        z6b z6bVar = (z6b) obj;
        return Float.compare(this.c, z6bVar.c) == 0 && Float.compare(this.d, z6bVar.d) == 0 && Float.compare(this.e, z6bVar.e) == 0 && Float.compare(this.f, z6bVar.f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f) + fk2.b(this.e, fk2.b(this.d, Float.hashCode(this.c) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbT = cg5.t("ReflectiveCurveTo(x1=", this.c, ", y1=", this.d, ", x2=");
        sbT.append(this.e);
        sbT.append(", y2=");
        sbT.append(this.f);
        sbT.append(")");
        return sbT.toString();
    }
}
