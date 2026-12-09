package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class iw6 {
    public final String a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final long f;
    public final int g;
    public final boolean h;
    public final ArrayList i;
    public final hw6 j;
    public boolean k;

    public iw6(String str, float f, float f2, float f3, float f4, long j, int i, boolean z, int i2) {
        str = (i2 & 1) != 0 ? "" : str;
        long jE = (i2 & 32) != 0 ? rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u) : j;
        int i3 = (i2 & 64) != 0 ? 5 : i;
        boolean z2 = (i2 & 128) != 0 ? false : z;
        this.a = str;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
        this.f = jE;
        this.g = i3;
        this.h = z2;
        ArrayList arrayList = new ArrayList();
        this.i = arrayList;
        hw6 hw6Var = new hw6(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 1023);
        this.j = hw6Var;
        arrayList.add(hw6Var);
    }

    public static void a(iw6 iw6Var, ArrayList arrayList, int i, h1g h1gVar) {
        if (iw6Var.k) {
            j17.c("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
        }
        ((hw6) lra.m(1, iw6Var.i)).j.add(new cxi("", arrayList, i, h1gVar, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 0.0f, 1.0f, 0.0f));
    }

    public final jw6 b() {
        if (this.k) {
            j17.c("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
        }
        while (true) {
            ArrayList arrayList = this.i;
            if (arrayList.size() <= 1) {
                hw6 hw6Var = this.j;
                jw6 jw6Var = new jw6(this.a, this.b, this.c, this.d, this.e, new ywi(hw6Var.a, hw6Var.b, hw6Var.c, hw6Var.d, hw6Var.e, hw6Var.f, hw6Var.g, hw6Var.h, hw6Var.i, hw6Var.j), this.f, this.g, this.h);
                this.k = true;
                return jw6Var;
            }
            if (this.k) {
                j17.c("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
            }
            hw6 hw6Var2 = (hw6) arrayList.remove(arrayList.size() - 1);
            ((hw6) lra.m(1, arrayList)).j.add(new ywi(hw6Var2.a, hw6Var2.b, hw6Var2.c, hw6Var2.d, hw6Var2.e, hw6Var2.f, hw6Var2.g, hw6Var2.h, hw6Var2.i, hw6Var2.j));
        }
    }
}
