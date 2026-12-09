package defpackage;

import android.graphics.Path;
import android.os.Build;

/* JADX INFO: loaded from: classes2.dex */
public final class y3g {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final boolean h;

    public y3g(float f, float f2, float f3, float f4, float f5, float f6, float f7, boolean z) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = f5;
        this.f = f6;
        this.g = f7;
        this.h = z;
    }

    public static final ub3 b(y3g y3gVar, float f) {
        return f == 0.0f ? ub3.c : new ub3(f, y3gVar.g);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final uua a() {
        boolean z;
        boolean z2 = this.h;
        float f = this.d;
        float f2 = this.c;
        float f3 = this.f;
        float f4 = this.e;
        if (z2 || Build.VERSION.SDK_INT < 28) {
            return new tua(ayc.i(qgl.g(0L, (((long) Float.floatToRawIntBits(this.a)) << 32) | (((long) Float.floatToRawIntBits(this.b)) & 4294967295L)), (((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L), (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L), (((long) Float.floatToRawIntBits(f4)) << 32) | (((long) Float.floatToRawIntBits(f4)) & 4294967295L), (((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f3)) & 4294967295L)));
        }
        float f5 = this.a;
        float f6 = this.b;
        lhd lhdVarG0 = z6e.g0(f5, f6, null, bn1.O(b(this, f4), b(this, f3), b(this, f2), b(this, f)), f5 / 2.0f, f6 / 2.0f, 4);
        Path path = new Path();
        pw7 pw7Var = lhdVarG0.c;
        path.rewind();
        int iB = pw7Var.b();
        boolean z3 = true;
        int i = 0;
        while (i < iB) {
            rh3 rh3Var = (rh3) pw7Var.get(i);
            if (z3) {
                float[] fArr = rh3Var.a;
                path.moveTo(fArr[0], fArr[1]);
                z = false;
            } else {
                z = z3;
            }
            float[] fArr2 = rh3Var.a;
            path.cubicTo(fArr2[2], fArr2[3], fArr2[4], fArr2[5], rh3Var.a(), rh3Var.b());
            i++;
            z3 = z;
        }
        path.close();
        return new rua(new ew(path));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y3g)) {
            return false;
        }
        y3g y3gVar = (y3g) obj;
        return Float.compare(this.a, y3gVar.a) == 0 && Float.compare(this.b, y3gVar.b) == 0 && Float.compare(this.c, y3gVar.c) == 0 && Float.compare(this.d, y3gVar.d) == 0 && Float.compare(this.e, y3gVar.e) == 0 && Float.compare(this.f, y3gVar.f) == 0 && Float.compare(this.g, y3gVar.g) == 0 && this.h == y3gVar.h;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.h) + fk2.b(this.g, fk2.b(this.f, fk2.b(this.e, fk2.b(this.d, fk2.b(this.c, fk2.b(this.b, Float.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbT = cg5.t("OutlineKey(width=", this.a, ", height=", this.b, ", topLeft=");
        tb2.z(sbT, this.c, ", topRight=", this.d, ", bottomRight=");
        tb2.z(sbT, this.e, ", bottomLeft=", this.f, ", smoothing=");
        sbT.append(this.g);
        sbT.append(", circular=");
        sbT.append(this.h);
        sbT.append(")");
        return sbT.toString();
    }
}
