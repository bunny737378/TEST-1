package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class bb9 {
    public final int a;
    public final List b;
    public final long c;
    public final Object d;
    public final qg1 e;
    public final eh7 f;
    public final boolean g = false;
    public final int h;
    public final int[] i;
    public int j;
    public int k;

    public bb9(int i, int i2, List list, long j, Object obj, qg1 qg1Var, eh7 eh7Var) {
        this.a = i;
        this.b = list;
        this.c = j;
        this.d = obj;
        this.e = qg1Var;
        this.f = eh7Var;
        int size = list.size();
        int iMax = 0;
        for (int i3 = 0; i3 < size; i3++) {
            lib libVar = (lib) list.get(i3);
            iMax = Math.max(iMax, !this.g ? libVar.t : libVar.q);
        }
        this.h = iMax;
        this.i = new int[this.b.size() << 1];
        this.k = Integer.MIN_VALUE;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0019  */
    public final void a(int i) {
        this.j += i;
        int[] iArr = this.i;
        int length = iArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (this.g) {
                if (i2 % 2 == 1) {
                    iArr[i2] = iArr[i2] + i;
                }
            } else if (i2 % 2 == 0) {
                iArr[i2] = iArr[i2] + i;
            }
        }
    }

    public final void b(int i, int i2, int i3) {
        int i4;
        this.j = i;
        boolean z = this.g;
        this.k = z ? i3 : i2;
        List list = this.b;
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            lib libVar = (lib) list.get(i5);
            int i6 = i5 << 1;
            int[] iArr = this.i;
            if (z) {
                iArr[i6] = lra.d(1.0f, this.f != eh7.q ? 0.0f * (-1.0f) : 0.0f, (i2 - libVar.q) / 2.0f);
                iArr[i6 + 1] = i;
                i4 = libVar.t;
            } else {
                iArr[i6] = i;
                int i7 = i6 + 1;
                qg1 qg1Var = this.e;
                if (qg1Var == null) {
                    throw cg5.c("null verticalAlignment");
                }
                iArr[i7] = qg1Var.a(libVar.t, i3);
                i4 = libVar.q;
            }
            i += i4;
        }
    }
}
