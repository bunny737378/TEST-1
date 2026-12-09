package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class hod {
    public final mt0 a;
    public float d;
    public float e;
    public float g;
    public float h;
    public final ArrayList b = new ArrayList();
    public float c = 1.0f;
    public float f = 1.0f;
    public final ArrayList i = new ArrayList();

    public hod(mt0 mt0Var) {
        this.a = mt0Var;
    }

    public static ht0 C(float f, float f2, int i, int i2, hod hodVar) {
        return hodVar.j(50.0f, f, 50.0f, f2, Float.valueOf(0.0f), Integer.valueOf(i), Float.valueOf(1.0f), Integer.valueOf(i2));
    }

    public static void a(hod hodVar, float[] fArr, int i, float f, ht0 ht0Var, int i2) {
        if ((i2 & 4) != 0) {
            f = 1.0f;
        }
        if ((i2 & 8) != 0) {
            ht0Var = null;
        }
        float f2 = (i2 & 16) == 0 ? 0.8f : 1.0f;
        hodVar.getClass();
        god godVar = new god(hodVar);
        godVar.i(fArr, true, f2);
        hodVar.b.add(new du0(godVar.c(), i, 0.0f, f, ht0Var));
    }

    public static void b(hod hodVar, float f, float f2, float f3, int i, float f4, ht0 ht0Var, int i2) {
        if ((i2 & 16) != 0) {
            f4 = 1.0f;
        }
        float f5 = f4;
        if ((i2 & 32) != 0) {
            ht0Var = null;
        }
        hodVar.d(f, f2, f3, f3, i, f5, ht0Var);
    }

    public static /* synthetic */ void e(hod hodVar, float f, float f2, float f3, float f4, int i, float f5, ht0 ht0Var, int i2) {
        if ((i2 & 32) != 0) {
            f5 = 1.0f;
        }
        hodVar.d(f, f2, f3, f4, i, f5, (i2 & 64) != 0 ? null : ht0Var);
    }

    public static /* synthetic */ void g(hod hodVar, int i, float f, ht0 ht0Var, gt5 gt5Var, int i2) {
        if ((i2 & 2) != 0) {
            f = 1.0f;
        }
        if ((i2 & 4) != 0) {
            ht0Var = null;
        }
        hodVar.f(i, f, ht0Var, gt5Var);
    }

    public static void i(hod hodVar, int i, int i2, float f, ht0 ht0Var, gt5 gt5Var, int i3) {
        float f2 = (i3 & 8) != 0 ? 1.0f : 0.92f;
        if ((i3 & 16) != 0) {
            ht0Var = null;
        }
        ht0 ht0Var2 = ht0Var;
        hodVar.getClass();
        god godVar = new god(hodVar);
        gt5Var.j(godVar);
        float[] fArrC = godVar.c();
        ArrayList arrayList = hodVar.b;
        arrayList.add(new du0(fArrC, i, 0.0f, f2, ht0Var2));
        arrayList.add(new du0(fArrC, i2, f * hodVar.B(), f2, null));
    }

    public static void o(god godVar, float f, float f2, float f3, float f4, float f5) {
        godVar.getClass();
        float f6 = f5 * 0.44770002f;
        float f7 = f + f5;
        godVar.e(f7, f2);
        float f8 = f + f3;
        float f9 = f8 - f5;
        godVar.d(f9, f2);
        float f10 = f8 - f6;
        float f11 = f2 + f6;
        float f12 = f2 + f5;
        godVar.b(f10, f2, f8, f11, f8, f12);
        float f13 = f2 + f4;
        float f14 = f13 - f5;
        godVar.d(f8, f14);
        float f15 = f13 - f6;
        godVar.b(f8, f15, f10, f13, f9, f13);
        godVar.d(f7, f13);
        float f16 = f + f6;
        godVar.b(f16, f13, f, f15, f, f14);
        godVar.d(f, f12);
        godVar.b(f, f11, f16, f2, f7, f2);
        godVar.m();
    }

    public static void p(hod hodVar, float[] fArr, float f, int i, float f2, ht0 ht0Var, int i2) {
        if ((i2 & 8) != 0) {
            f2 = 1.0f;
        }
        if ((i2 & 16) != 0) {
            ht0Var = null;
        }
        hodVar.getClass();
        hodVar.f(i, f2, ht0Var, new z12(fArr, f, (byte) 9));
    }

    public static void q(hod hodVar, float f, float f2, float f3, float f4, float f5, int i, float f6, ht0 ht0Var, int i2) {
        if ((i2 & 64) != 0) {
            f6 = 1.0f;
        }
        if ((i2 & 128) != 0) {
            ht0Var = null;
        }
        hodVar.getClass();
        god godVar = new god(hodVar);
        o(godVar, f, f2, f3, f4, f5);
        hodVar.b.add(new du0(godVar.c(), i, 0.0f, f6, ht0Var));
    }

    public static k3b u(Number[] numberArr) {
        int length = numberArr.length / 2;
        float[] fArr = new float[length];
        for (int i = 0; i < length; i++) {
            fArr[i] = numberArr[i << 1].floatValue();
        }
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = numberArr[(i2 << 1) + 1].intValue();
        }
        return new k3b(fArr, iArr);
    }

    public static void v(hod hodVar, float f, float f2, float f3, int i, float f4, ht0 ht0Var, int i2) {
        float f5 = (i2 & 16) != 0 ? 1.0f : 0.85f;
        float f6 = (i2 & 32) != 0 ? 0.48f : 0.45f;
        float f7 = (i2 & 64) != 0 ? 0.0f : f4;
        ht0 ht0Var2 = (i2 & 128) != 0 ? null : ht0Var;
        hodVar.getClass();
        float[] fArr = new float[20];
        for (int i3 = 0; i3 < 10; i3++) {
            float f8 = i3 % 2 == 0 ? f3 : f3 * f6;
            int i4 = i3 << 1;
            double d = (((i3 * 36.0f) + ((-90.0f) + f7)) * 3.1415927f) / 180.0f;
            fArr[i4] = (((float) Math.cos(d)) * f8) + f;
            fArr[i4 + 1] = (f8 * ((float) Math.sin(d))) + f2;
        }
        hodVar.f(i, f5, ht0Var2, new z12(fArr, f3 * 0.14f, (byte) 9));
    }

    public static /* synthetic */ void x(hod hodVar, int i, float f, float f2, ht0 ht0Var, gt5 gt5Var, int i2) {
        if ((i2 & 4) != 0) {
            f2 = 1.0f;
        }
        float f3 = f2;
        if ((i2 & 8) != 0) {
            ht0Var = null;
        }
        hodVar.w(i, f, f3, ht0Var, gt5Var);
    }

    public final float A(float f, float f2) {
        return (this.f * f2) + (this.d * f) + this.h;
    }

    public final float B() {
        return (float) Math.sqrt(Math.abs((this.c * this.f) - (this.d * this.e)));
    }

    public final void c(float f, float f2, float f3, float f4, float f5, float f6) {
        float f7 = this.c;
        float f8 = this.e;
        float f9 = (f8 * f2) + (f7 * f);
        float f10 = this.d;
        float f11 = this.f;
        float f12 = (f2 * f11) + (f * f10);
        float f13 = (f8 * f4) + (f7 * f3);
        float f14 = (f4 * f11) + (f3 * f10);
        float f15 = (f8 * f6) + (f7 * f5) + this.g;
        float f16 = (f11 * f6) + (f10 * f5) + this.h;
        this.c = f9;
        this.d = f12;
        this.e = f13;
        this.f = f14;
        this.g = f15;
        this.h = f16;
    }

    public final void d(float f, float f2, float f3, float f4, int i, float f5, ht0 ht0Var) {
        god godVar = new god(this);
        godVar.f(f, f2, f3, f4);
        this.b.add(new du0(godVar.c(), i, 0.0f, f5, ht0Var));
    }

    public final void f(int i, float f, ht0 ht0Var, gt5 gt5Var) {
        god godVar = new god(this);
        gt5Var.j(godVar);
        this.b.add(new du0(godVar.c(), i, 0.0f, f, ht0Var));
    }

    public final ht0 h(float f, float f2, float f3, float f4, int i) {
        return l(f, f2, f3, Float.valueOf(0.0f), Integer.valueOf(dbg.B(i, f4)), Float.valueOf(1.0f), Integer.valueOf(dbg.B(i, 0.0f)));
    }

    public final ht0 j(float f, float f2, float f3, float f4, Number... numberArr) {
        k3b k3bVarU = u(numberArr);
        float[] fArr = (float[]) k3bVarU.q;
        return new ht0(false, z(f, f2), A(f, f2), z(f3, f4), A(f3, f4), 0.0f, (int[]) k3bVarU.t, fArr);
    }

    public final void k(float f, float f2, float f3, float f4, float f5, float f6, int i) {
        x(this, i, f5, f6, null, new it0(f, f2, f3, f4, (byte) 8), 8);
    }

    public final ht0 l(float f, float f2, float f3, Number... numberArr) {
        k3b k3bVarU = u(numberArr);
        float[] fArr = (float[]) k3bVarU.q;
        return new ht0(true, z(f, f2), A(f, f2), 0.0f, 0.0f, B() * f3, (int[]) k3bVarU.t, fArr);
    }

    public final void m() {
        ArrayList arrayList = this.i;
        Object objRemove = arrayList.remove(arrayList.size() - 1);
        objRemove.getClass();
        float[] fArr = (float[]) objRemove;
        this.c = fArr[0];
        this.d = fArr[1];
        this.e = fArr[2];
        this.f = fArr[3];
        this.g = fArr[4];
        this.h = fArr[5];
    }

    public final void n(float f, float f2, float f3) {
        double d = (f * 3.1415927f) / 180.0f;
        float fCos = (float) Math.cos(d);
        float fSin = (float) Math.sin(d);
        c(fCos, fSin, -fSin, fCos, (fSin * f3) + (f2 - (fCos * f2)), (f3 - (f2 * fSin)) - (f3 * fCos));
    }

    public final void r() {
        this.i.add(new float[]{this.c, this.d, this.e, this.f, this.g, this.h});
    }

    public final void s(float f, float f2, float f3, float f4) {
        c(f, 0.0f, 0.0f, f2, f3 - (f * f3), f4 - (f2 * f4));
    }

    public final void t(float f, float f2, float f3, float f4, int i) {
        g(this, i, f4, null, new y22(f, f2, f3, (byte) 1), 4);
    }

    public final void w(int i, float f, float f2, ht0 ht0Var, gt5 gt5Var) {
        god godVar = new god(this);
        gt5Var.j(godVar);
        this.b.add(new du0(godVar.c(), i, B() * f, f2, ht0Var));
    }

    public final void y(float f, float f2) {
        c(1.0f, 0.0f, 0.0f, 1.0f, f, f2);
    }

    public final float z(float f, float f2) {
        return (this.e * f2) + (this.c * f) + this.g;
    }
}
