package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class mra extends jn4 {
    public int s;
    public int u;
    public int w;
    public jra[] r = new jra[16];
    public int[] t = new int[16];
    public Object[] v = new Object[16];

    public final void k0() {
        this.s = 0;
        this.u = 0;
        Arrays.fill(this.v, 0, this.w, (Object) null);
        this.w = 0;
    }

    public final void l0(dd0 dd0Var, cvf cvfVar, hta htaVar, kra kraVar) {
        if (this.s != 0) {
            hj2 hj2Var = new hj2(this);
            mra mraVar = (mra) hj2Var.d;
            while (true) {
                jra jraVar = mraVar.r[hj2Var.a];
                nu5 nu5VarB = jraVar.b(hj2Var);
                dd0 dd0Var2 = dd0Var;
                cvf cvfVar2 = cvfVar;
                hta htaVar2 = htaVar;
                kra kraVar2 = kraVar;
                try {
                    jraVar.a(hj2Var, dd0Var2, cvfVar2, htaVar2, kraVar2);
                    int i = hj2Var.a;
                    int i2 = mraVar.s;
                    if (i >= i2) {
                        break;
                    }
                    jra jraVar2 = mraVar.r[i];
                    hj2Var.b += jraVar2.a;
                    hj2Var.c += jraVar2.b;
                    int i3 = i + 1;
                    hj2Var.a = i3;
                    if (i3 >= i2) {
                        break;
                    }
                    dd0Var = dd0Var2;
                    cvfVar = cvfVar2;
                    htaVar = htaVar2;
                    kraVar = kraVar2;
                } catch (Throwable th) {
                    if (kraVar2 == null) {
                        throw th;
                    }
                    yy1.G(th, new zi9(nu5VarB, cvfVar2, kraVar2, (byte) 4));
                    throw th;
                }
            }
        }
        k0();
    }

    public final boolean m0() {
        return this.s == 0;
    }

    public final void n0(jra jraVar) {
        int i = this.s;
        jra[] jraVarArr = this.r;
        if (i == jraVarArr.length) {
            jra[] jraVarArr2 = new jra[(i > 1024 ? 1024 : i) + i];
            System.arraycopy(jraVarArr, 0, jraVarArr2, 0, i);
            this.r = jraVarArr2;
        }
        int i2 = this.u;
        int i3 = jraVar.a;
        int i4 = jraVar.b;
        int i5 = i2 + i3;
        int[] iArr = this.t;
        int length = iArr.length;
        if (i5 > length) {
            int i6 = (length > 1024 ? 1024 : length) + length;
            if (i6 >= i5) {
                i5 = i6;
            }
            int[] iArr2 = new int[i5];
            ze0.y0(0, 0, length, iArr, iArr2);
            this.t = iArr2;
        }
        int i7 = this.w + i4;
        Object[] objArr = this.v;
        int length2 = objArr.length;
        if (i7 > length2) {
            int i8 = (length2 <= 1024 ? length2 : 1024) + length2;
            if (i8 >= i7) {
                i7 = i8;
            }
            Object[] objArr2 = new Object[i7];
            System.arraycopy(objArr, 0, objArr2, 0, length2);
            this.v = objArr2;
        }
        jra[] jraVarArr3 = this.r;
        int i9 = this.s;
        this.s = i9 + 1;
        jraVarArr3[i9] = jraVar;
        this.u += jraVar.a;
        this.w += i4;
    }
}
