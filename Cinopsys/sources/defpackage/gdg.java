package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class gdg extends qh4 {
    public final float a;
    public final float b;
    public final int c;
    public final int d;
    public final fw e;

    public gdg(float f, float f2, int i, int i2, fw fwVar, int i3) {
        f2 = (i3 & 2) != 0 ? 4.0f : f2;
        i = (i3 & 4) != 0 ? 0 : i;
        i2 = (i3 & 8) != 0 ? 0 : i2;
        fwVar = (i3 & 16) != 0 ? null : fwVar;
        this.a = f;
        this.b = f2;
        this.c = i;
        this.d = i2;
        this.e = fwVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gdg)) {
            return false;
        }
        gdg gdgVar = (gdg) obj;
        return this.a == gdgVar.a && this.b == gdgVar.b && this.c == gdgVar.c && this.d == gdgVar.d && e77.i(this.e, gdgVar.e);
    }

    public final int hashCode() {
        int iB = bjb.b(this.d, bjb.b(this.c, fk2.b(this.b, Float.hashCode(this.a) * 31, 31), 31), 31);
        fw fwVar = this.e;
        return iB + (fwVar != null ? fwVar.hashCode() : 0);
    }

    public final String toString() {
        String str;
        String str2 = "Unknown";
        int i = this.c;
        if (i == 0) {
            str = "Butt";
        } else if (i == 1) {
            str = "Round";
        } else {
            str = i == 2 ? "Square" : "Unknown";
        }
        int i2 = this.d;
        if (i2 == 0) {
            str2 = "Miter";
        } else if (i2 == 1) {
            str2 = "Round";
        } else if (i2 == 2) {
            str2 = "Bevel";
        }
        StringBuilder sbT = cg5.t("Stroke(width=", this.a, ", miter=", this.b, ", cap=");
        tb2.A(sbT, str, ", join=", str2, ", pathEffect=");
        sbT.append(this.e);
        sbT.append(")");
        return sbT.toString();
    }
}
