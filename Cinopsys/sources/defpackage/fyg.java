package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class fyg {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;

    public fyg(float f, float f2, float f3, float f4, float f5, float f6) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = f5;
        this.f = f6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fyg)) {
            return false;
        }
        fyg fygVar = (fyg) obj;
        return Float.compare(this.a, fygVar.a) == 0 && Float.compare(this.b, fygVar.b) == 0 && Float.compare(this.c, fygVar.c) == 0 && Float.compare(this.d, fygVar.d) == 0 && Float.compare(this.e, fygVar.e) == 0 && Float.compare(this.f, fygVar.f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f) + fk2.b(this.e, fk2.b(this.d, fk2.b(this.c, fk2.b(this.b, Float.hashCode(this.a) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbT = cg5.t("Targets(neutral=", this.a, ", seriesLo=", this.b, ", seriesHi=");
        tb2.z(sbT, this.c, ", wideHi=", this.d, ", emphasis=");
        sbT.append(this.e);
        sbT.append(", accentText=");
        sbT.append(this.f);
        sbT.append(")");
        return sbT.toString();
    }
}
