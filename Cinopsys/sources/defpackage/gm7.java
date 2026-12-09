package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class gm7 {
    public g63 b;
    public int c;
    public int d;
    public int f;
    public int g;
    public final /* synthetic */ im7 h;
    public fm7[] a = bn1.d;
    public int e = 1;

    public gm7(im7 im7Var) {
        this.h = im7Var;
    }

    public static void b(gm7 gm7Var, pm7 pm7Var, hc3 hc3Var, f56 f56Var, int i, int i2, boolean z) {
        gm7Var.h.getClass();
        long jG = pm7Var.g(0);
        gm7Var.a(pm7Var, hc3Var, f56Var, i, i2, (int) (!z ? jG & 4294967295L : jG >> 32));
    }

    public final void a(pm7 pm7Var, hc3 hc3Var, f56 f56Var, int i, int i2, int i3) {
        fm7[] fm7VarArr;
        fm7[] fm7VarArr2 = this.a;
        int length = fm7VarArr2.length;
        int i4 = 0;
        while (true) {
            if (i4 >= length) {
                this.f = i;
                this.g = i2;
                break;
            } else {
                fm7 fm7Var = fm7VarArr2[i4];
                if (fm7Var != null && fm7Var.g) {
                    break;
                } else {
                    i4++;
                }
            }
        }
        int size = pm7Var.e().size();
        int length2 = this.a.length;
        while (true) {
            fm7VarArr = this.a;
            if (size >= length2) {
                break;
            }
            fm7 fm7Var2 = fm7VarArr[size];
            if (fm7Var2 != null) {
                fm7Var2.d();
            }
            size++;
        }
        if (fm7VarArr.length != pm7Var.e().size()) {
            this.a = (fm7[]) Arrays.copyOf(this.a, pm7Var.e().size());
        }
        this.b = new g63(pm7Var.d());
        this.c = i3;
        this.d = pm7Var.h();
        this.e = pm7Var.b();
        int size2 = pm7Var.e().size();
        for (int i5 = 0; i5 < size2; i5++) {
            Object objO = ((lib) pm7Var.e().get(i5)).O();
            tl7 tl7Var = objO instanceof tl7 ? (tl7) objO : null;
            fm7[] fm7VarArr3 = this.a;
            if (tl7Var == null) {
                fm7 fm7Var3 = fm7VarArr3[i5];
                if (fm7Var3 != null) {
                    fm7Var3.d();
                }
                this.a[i5] = null;
            } else {
                fm7 fm7Var4 = fm7VarArr3[i5];
                if (fm7Var4 == null) {
                    fm7Var4 = new fm7(hc3Var, f56Var, new bf0(this.h, (byte) 29));
                    this.a[i5] = fm7Var4;
                }
                fm7Var4.d = tl7Var.G;
                fm7Var4.e = tl7Var.H;
                fm7Var4.f = tl7Var.I;
            }
        }
    }
}
