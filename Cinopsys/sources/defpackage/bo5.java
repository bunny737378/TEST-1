package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class bo5 implements zn5 {
    public final float[] a;
    public final float[] b;

    public bo5(float[] fArr, float[] fArr2) {
        if (fArr.length != fArr2.length || fArr.length == 0) {
            ds.i("Array lengths must match and be nonzero");
            throw null;
        }
        this.a = fArr;
        this.b = fArr2;
    }

    @Override // defpackage.zn5
    public final float a(float f) {
        return tl8.y(f, this.b, this.a);
    }

    @Override // defpackage.zn5
    public final float b(float f) {
        return tl8.y(f, this.a, this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof bo5)) {
            return false;
        }
        bo5 bo5Var = (bo5) obj;
        return Arrays.equals(this.a, bo5Var.a) && Arrays.equals(this.b, bo5Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + (Arrays.hashCode(this.a) * 31);
    }

    public final String toString() {
        String string = Arrays.toString(this.a);
        string.getClass();
        String string2 = Arrays.toString(this.b);
        string2.getClass();
        return "FontScaleConverter{fromSpValues=" + string + ", toDpValues=" + string2 + "}";
    }
}
