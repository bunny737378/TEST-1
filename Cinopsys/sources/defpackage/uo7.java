package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class uo7 extends znk {
    public final boolean t;
    public final po7 u;
    public final om7 v;
    public final j27 w;
    public final /* synthetic */ vo7 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uo7(vo7 vo7Var, boolean z, po7 po7Var, om7 om7Var, j27 j27Var) {
        super((byte) 2);
        this.x = vo7Var;
        this.t = z;
        this.u = po7Var;
        this.v = om7Var;
        this.w = j27Var;
    }

    public final ap7 a0(int i, long j) {
        int i2;
        po7 po7Var = this.u;
        Object objA = po7Var.a(i);
        Object objC = po7Var.b.C(i);
        j27 j27Var = this.w;
        int[] iArr = (int[]) j27Var.u;
        int length = iArr.length;
        int i3 = (int) (j >> 32);
        int i4 = length - 1;
        if (i3 <= i4) {
            i4 = i3;
        }
        int i5 = ((int) (j & 4294967295L)) - i3;
        int i6 = length - i4;
        if (i5 > i6) {
            i5 = i6;
        }
        if (i5 == 1) {
            i2 = iArr[i4];
        } else {
            int[] iArr2 = (int[]) j27Var.t;
            int i7 = (i4 + i5) - 1;
            i2 = (iArr2[i7] + iArr[i7]) - iArr2[i4];
        }
        long jD = this.t ? ual.D(i2) : ual.C(i2);
        List listR = r(this.v, i, jD);
        vo7 vo7Var = this.x;
        return new ap7(i, objA, listR, vo7Var.f, vo7Var.l, i4, i5, vo7Var.j, vo7Var.k, objC, vo7Var.a.r, jD);
    }

    @Override // defpackage.znk
    public final pm7 p(int i, int i2, int i3, long j) {
        po7 po7Var = this.u;
        Object objA = po7Var.a(i);
        Object objC = po7Var.b.C(i);
        List listR = r(this.v, i, j);
        vo7 vo7Var = this.x;
        return new ap7(i, objA, listR, vo7Var.f, vo7Var.l, i2, i3, vo7Var.j, vo7Var.k, objC, vo7Var.a.r, j);
    }
}
