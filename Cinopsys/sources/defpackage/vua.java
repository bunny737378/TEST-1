package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class vua {
    public static final vua e = new vua(shg.a, shg.b);
    public static final vua f = new vua(w71.a, 2.0618556f);
    public final float[] a;
    public final float b;
    public final int c;
    public final float[] d;

    public vua(float[] fArr, float f2) {
        fArr.getClass();
        this.a = fArr;
        this.b = f2;
        this.c = fArr.length / 2;
        int length = fArr.length / 2;
        int i = 0;
        float f3 = 0.0f;
        int i2 = 0;
        while (i2 < length) {
            int i3 = i2 + 1;
            int i4 = i2 << 1;
            int i5 = (i3 % length) << 1;
            f3 += (fArr[i4] * fArr[i5 + 1]) - (fArr[i5] * fArr[i4 + 1]);
            i2 = i3;
        }
        float fSignum = Math.signum(f3);
        float[] fArr2 = new float[fArr.length];
        while (i < length) {
            int i6 = i + 1;
            int i7 = (i6 % length) << 1;
            int i8 = i << 1;
            float f4 = fArr[i7] - fArr[i8];
            int i9 = i8 + 1;
            float f5 = fArr[i7 + 1] - fArr[i9];
            Float fValueOf = Float.valueOf((float) Math.hypot(f4, f5));
            fValueOf = fValueOf.floatValue() <= 0.0f ? null : fValueOf;
            float fFloatValue = fValueOf != null ? fValueOf.floatValue() : 1.0f;
            fArr2[i8] = (f5 * fSignum) / fFloatValue;
            fArr2[i9] = ((-fSignum) * f4) / fFloatValue;
            i = i6;
        }
        this.d = fArr2;
    }
}
