package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class fr3 implements qyf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fr3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.qyf
    public final float a(float f, float f2) {
        switch (this.a) {
            case 0:
                return 0.0f;
            default:
                float fAbs = Math.abs(f2);
                List list = ((do7) this.b).h().n;
                int i = 0;
                if (!list.isEmpty()) {
                    int size = list.size();
                    int size2 = list.size();
                    int i2 = 0;
                    while (i < size2) {
                        i2 += ((xn7) list.get(i)).p;
                        i++;
                    }
                    i = i2 / size;
                }
                float f3 = fAbs - i;
                return Math.signum(f2) * (f3 >= 0.0f ? f3 : 0.0f);
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0090  */
    @Override // defpackage.qyf
    public final float b(float f) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((fr3) obj).b(f);
            default:
                do7 do7Var = (do7) obj;
                List list = do7Var.h().n;
                int size = list.size();
                float f2 = Float.POSITIVE_INFINITY;
                float f3 = Float.NEGATIVE_INFINITY;
                for (int i = 0; i < size; i++) {
                    xn7 xn7Var = (xn7) list.get(i);
                    xn7 xn7Var2 = xn7Var != null ? xn7Var : null;
                    if (xn7Var2 == null || !xn7Var2.v) {
                        int iH = yg7.H(do7Var.h());
                        int i2 = -do7Var.h().o;
                        int i3 = do7Var.h().s;
                        int i4 = xn7Var.p;
                        int i5 = xn7Var.o;
                        int i6 = do7Var.h().q;
                        float f4 = i5 - ((((iH - i2) - i3) / 2) - (i4 / 2));
                        if (f4 <= 0.0f && f4 > f3) {
                            f3 = f4;
                        }
                        if (f4 >= 0.0f && f4 < f2) {
                            f2 = f4;
                        }
                    }
                }
                int iA = yg7.A(f, ((wn7) do7Var.e.getValue()).i);
                if (iA == 0) {
                    if (Math.abs(f2) <= Math.abs(f3)) {
                        f3 = f2;
                    }
                } else if (iA == 1) {
                    f3 = f2;
                } else if (iA != 2) {
                    f3 = 0.0f;
                }
                if (f3 == Float.POSITIVE_INFINITY || f3 == Float.NEGATIVE_INFINITY) {
                    return 0.0f;
                }
                return f3;
        }
    }
}
