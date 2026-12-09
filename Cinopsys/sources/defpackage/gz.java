package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class gz extends p42 {
    public final /* synthetic */ byte u;
    public final /* synthetic */ ViewGroup v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gz(ViewGroup viewGroup, byte b) {
        super(1);
        this.u = b;
        this.v = viewGroup;
    }

    @Override // defpackage.p42
    public final hak c(hak hakVar, List list) {
        byte b = this.u;
        ViewGroup viewGroup = this.v;
        switch (b) {
            case 0:
                return ((hzi) viewGroup).l(hakVar);
            default:
                u64 u64Var = (u64) viewGroup;
                if (u64Var.F) {
                    return hakVar;
                }
                View childAt = u64Var.getChildAt(0);
                int iMax = Math.max(0, childAt.getLeft());
                int iMax2 = Math.max(0, childAt.getTop());
                int iMax3 = Math.max(0, u64Var.getWidth() - childAt.getRight());
                int iMax4 = Math.max(0, u64Var.getHeight() - childAt.getBottom());
                return (iMax == 0 && iMax2 == 0 && iMax3 == 0 && iMax4 == 0) ? hakVar : hakVar.a.r(iMax, iMax2, iMax3, iMax4);
        }
    }

    @Override // defpackage.p42
    public final j27 d(n9k n9kVar, j27 j27Var) {
        byte b = this.u;
        ViewGroup viewGroup = this.v;
        switch (b) {
            case 0:
                b27 b27Var = (b27) ((hzi) viewGroup).R.Y.d;
                if (!b27Var.w0.F) {
                    return j27Var;
                }
                long J = bv3.J(b27Var.Y(0L));
                int i = (int) (J >> 32);
                if (i < 0) {
                    i = 0;
                }
                int i2 = (int) (J & 4294967295L);
                if (i2 < 0) {
                    i2 = 0;
                }
                long jA = i53.t(b27Var).a();
                int i3 = (int) (jA >> 32);
                int i4 = (int) (jA & 4294967295L);
                long j = b27Var.u;
                long J2 = bv3.J(b27Var.Y((((long) Float.floatToRawIntBits((int) (j >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (j & 4294967295L))) & 4294967295L)));
                int i5 = i3 - ((int) (J2 >> 32));
                if (i5 < 0) {
                    i5 = 0;
                }
                int i6 = i4 - ((int) (J2 & 4294967295L));
                int i7 = i6 >= 0 ? i6 : 0;
                return (i == 0 && i2 == 0 && i5 == 0 && i7 == 0) ? j27Var : new j27(kz.k((u27) j27Var.t, i, i2, i5, i7), kz.k((u27) j27Var.u, i, i2, i5, i7), (byte) 29);
            default:
                u64 u64Var = (u64) viewGroup;
                if (u64Var.F) {
                    return j27Var;
                }
                View childAt = u64Var.getChildAt(0);
                int iMax = Math.max(0, childAt.getLeft());
                int iMax2 = Math.max(0, childAt.getTop());
                int iMax3 = Math.max(0, u64Var.getWidth() - childAt.getRight());
                int iMax4 = Math.max(0, u64Var.getHeight() - childAt.getBottom());
                if (iMax == 0 && iMax2 == 0 && iMax3 == 0 && iMax4 == 0) {
                    return j27Var;
                }
                u27 u27VarB = u27.b(iMax, iMax2, iMax3, iMax4);
                int i8 = u27VarB.a;
                u27 u27Var = (u27) j27Var.t;
                int i9 = u27VarB.b;
                int i10 = u27VarB.c;
                int i11 = u27VarB.d;
                return new j27(hak.a(u27Var, i8, i9, i10, i11), hak.a((u27) j27Var.u, i8, i9, i10, i11), (byte) 29);
        }
    }
}
