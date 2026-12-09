package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class c13 {
    public final uu5 a;
    public o32 b;
    public boolean c;
    public int f;
    public int g;
    public int l;
    public final b57 d = new b57();
    public boolean e = true;
    public final ArrayList h = new ArrayList();
    public int i = -1;
    public int j = -1;
    public int k = -1;

    public c13(uu5 uu5Var, o32 o32Var) {
        this.a = uu5Var;
        this.b = o32Var;
    }

    public final void a() {
        c();
        ArrayList arrayList = this.h;
        if (bki.M(arrayList)) {
            bki.R(arrayList);
        } else {
            this.g++;
        }
    }

    public final void b() {
        int i = this.g;
        if (i > 0) {
            mra mraVar = this.b.g;
            mraVar.n0(hra.c);
            mraVar.t[mraVar.u - mraVar.r[mraVar.s - 1].a] = i;
            this.g = 0;
        }
        ArrayList arrayList = this.h;
        if (bki.M(arrayList)) {
            o32 o32Var = this.b;
            int size = arrayList.size();
            Object[] objArr = new Object[size];
            for (int i2 = 0; i2 < size; i2++) {
                objArr[i2] = arrayList.get(i2);
            }
            o32Var.getClass();
            if (size != 0) {
                mra mraVar2 = o32Var.g;
                mraVar2.n0(hqa.c);
                bv3.M(mraVar2, 0, objArr);
            }
            arrayList.clear();
        }
    }

    public final void c() {
        int i = this.l;
        if (i > 0) {
            int i2 = this.i;
            if (i2 >= 0) {
                b();
                mra mraVar = this.b.g;
                mraVar.n0(xqa.c);
                int i3 = mraVar.u - mraVar.r[mraVar.s - 1].a;
                int[] iArr = mraVar.t;
                iArr[i3] = i2;
                iArr[i3 + 1] = i;
                this.i = -1;
            } else {
                int i4 = this.k;
                int i5 = this.j;
                b();
                mra mraVar2 = this.b.g;
                mraVar2.n0(sqa.c);
                int i6 = mraVar2.u - mraVar2.r[mraVar2.s - 1].a;
                int[] iArr2 = mraVar2.t;
                iArr2[i6 + 1] = i4;
                iArr2[i6] = i5;
                iArr2[i6 + 2] = i;
                this.j = -1;
                this.k = -1;
            }
            this.l = 0;
        }
    }

    public final void d(boolean z) {
        yuf yufVar = this.a.H;
        int i = z ? yufVar.i : yufVar.g;
        int i2 = i - this.f;
        if (i2 < 0) {
            g13.a("Tried to seek backward");
        }
        if (i2 > 0) {
            mra mraVar = this.b.g;
            mraVar.n0(aqa.c);
            mraVar.t[mraVar.u - mraVar.r[mraVar.s - 1].a] = i2;
            this.f = i;
        }
    }

    public final void e() {
        yuf yufVar = this.a.H;
        if (yufVar.c > 0) {
            int i = yufVar.i;
            b57 b57Var = this.d;
            if (b57Var.a(-2) != i) {
                if (!this.c && this.e) {
                    d(false);
                    this.b.g.n0(nqa.c);
                    this.c = true;
                }
                if (i > 0) {
                    nu5 nu5VarA = yufVar.a(i);
                    b57Var.c(i);
                    d(false);
                    mra mraVar = this.b.g;
                    mraVar.n0(mqa.c);
                    bv3.M(mraVar, 0, nu5VarA);
                    this.c = true;
                }
            }
        }
    }

    public final void f(int i, int i2) {
        if (i2 > 0) {
            if (!(i >= 0)) {
                g13.a("Invalid remove index " + i);
            }
            if (this.i == i) {
                this.l += i2;
                return;
            }
            c();
            this.i = i;
            this.l = i2;
        }
    }
}
