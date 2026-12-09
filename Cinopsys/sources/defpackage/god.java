package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class god {
    public float[] a = new float[32];
    public int b;
    public boolean c;
    public final /* synthetic */ hod d;

    public god(hod hodVar) {
        this.d = hodVar;
    }

    public static /* synthetic */ void j(god godVar, float[] fArr, float f, int i) {
        boolean z = (i & 2) != 0;
        if ((i & 4) != 0) {
            f = 1.0f;
        }
        godVar.i(fArr, z, f);
    }

    public static final float k(boolean z, float[] fArr, int i, int i2) {
        return z ? fArr[(((i2 % i) + i) % i) << 1] : fArr[zsk.u(i2, 0, i - 1) << 1];
    }

    public static final float l(boolean z, float[] fArr, int i, int i2) {
        return z ? fArr[((((i2 % i) + i) % i) << 1) + 1] : fArr[(zsk.u(i2, 0, i - 1) << 1) + 1];
    }

    public final void a(float f, float f2, float f3, float f4, float f5) {
        int iCeil = (int) Math.ceil(Math.abs(f5) / 90.0f);
        int i = iCeil < 1 ? 1 : iCeil;
        float f6 = f5 / i;
        int i2 = 0;
        float f7 = f4;
        while (i2 < i) {
            float f8 = f7 + f6;
            float f9 = (f7 * 3.1415927f) / 180.0f;
            float f10 = (3.1415927f * f8) / 180.0f;
            float fTan = ((float) Math.tan((f10 - f9) / 4.0f)) * 1.3333334f;
            double d = f9;
            float fCos = (((float) Math.cos(d)) * f3) + f;
            float fSin = (((float) Math.sin(d)) * f3) + f2;
            double d2 = f10;
            float fCos2 = (((float) Math.cos(d2)) * f3) + f;
            float fSin2 = (((float) Math.sin(d2)) * f3) + f2;
            if (i2 == 0) {
                if (this.c) {
                    d(fCos, fSin);
                } else {
                    e(fCos, fSin);
                }
            }
            float f11 = fTan * f3;
            b(fCos - (((float) Math.sin(d)) * f11), (((float) Math.cos(d)) * f11) + fSin, (((float) Math.sin(d2)) * f11) + fCos2, fSin2 - (f11 * ((float) Math.cos(d2))), fCos2, fSin2);
            i2++;
            f7 = f8;
        }
    }

    public final void b(float f, float f2, float f3, float f4, float f5, float f6) {
        g(3.0f);
        hod hodVar = this.d;
        g(hodVar.z(f, f2));
        g(hodVar.A(f, f2));
        g(hodVar.z(f3, f4));
        g(hodVar.A(f3, f4));
        g(hodVar.z(f5, f6));
        g(hodVar.A(f5, f6));
    }

    public final float[] c() {
        return Arrays.copyOf(this.a, this.b);
    }

    public final void d(float f, float f2) {
        g(1.0f);
        hod hodVar = this.d;
        g(hodVar.z(f, f2));
        g(hodVar.A(f, f2));
    }

    public final void e(float f, float f2) {
        g(0.0f);
        hod hodVar = this.d;
        g(hodVar.z(f, f2));
        g(hodVar.A(f, f2));
        this.c = true;
    }

    public final void f(float f, float f2, float f3, float f4) {
        float f5 = f + f3;
        e(f5, f2);
        float f6 = f4 * 0.5523f;
        float f7 = f2 + f6;
        float f8 = 0.5523f * f3;
        float f9 = f + f8;
        float f10 = f2 + f4;
        b(f5, f7, f9, f10, f, f10);
        float f11 = f - f8;
        float f12 = f - f3;
        b(f11, f10, f12, f7, f12, f2);
        float f13 = f2 - f6;
        float f14 = f2 - f4;
        b(f12, f13, f11, f14, f, f14);
        b(f9, f14, f5, f13, f5, f2);
        m();
    }

    public final void g(float f) {
        int i = this.b;
        float[] fArrCopyOf = this.a;
        if (i == fArrCopyOf.length) {
            fArrCopyOf = Arrays.copyOf(fArrCopyOf, i << 1);
            this.a = fArrCopyOf;
        }
        int i2 = this.b;
        this.b = i2 + 1;
        fArrCopyOf[i2] = f;
    }

    public final void h(float f, float f2, float f3, float f4) {
        g(2.0f);
        hod hodVar = this.d;
        g(hodVar.z(f, f2));
        g(hodVar.A(f, f2));
        g(hodVar.z(f3, f4));
        g(hodVar.A(f3, f4));
    }

    public final void i(float[] fArr, boolean z, float f) {
        fArr.getClass();
        int length = fArr.length / 2;
        int i = 0;
        if (!this.c || z) {
            e(k(z, fArr, length, 0), l(z, fArr, length, 0));
        } else {
            d(k(z, fArr, length, 0), l(z, fArr, length, 0));
        }
        int i2 = z ? length : length - 1;
        float f2 = f / 6.0f;
        while (i < i2) {
            int i3 = i + 1;
            int i4 = i - 1;
            float fK = k(z, fArr, length, i) + ((k(z, fArr, length, i3) - k(z, fArr, length, i4)) * f2);
            float fL = ((l(z, fArr, length, i3) - l(z, fArr, length, i4)) * f2) + l(z, fArr, length, i);
            int i5 = i + 2;
            b(fK, fL, k(z, fArr, length, i3) - ((k(z, fArr, length, i5) - k(z, fArr, length, i)) * f2), l(z, fArr, length, i3) - ((l(z, fArr, length, i5) - l(z, fArr, length, i)) * f2), k(z, fArr, length, i3), l(z, fArr, length, i3));
            i = i3;
        }
        if (z) {
            m();
        }
    }

    public final void m() {
        g(4.0f);
        this.c = false;
    }
}
