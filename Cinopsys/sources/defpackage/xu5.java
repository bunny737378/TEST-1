package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class xu5 {
    public final ArrayList a;
    public final int b;
    public int c;
    public final ArrayList d;
    public final a3a e;
    public final zj7 f;

    public xu5(int i, ArrayList arrayList) {
        this.a = arrayList;
        this.b = i;
        if (i < 0) {
            gpb.a("Invalid start index");
        }
        this.d = new ArrayList();
        a3a a3aVar = new a3a();
        int size = arrayList.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            qd7 qd7Var = (qd7) this.a.get(i3);
            int i4 = qd7Var.c;
            int i5 = qd7Var.d;
            a3aVar.j(i4, new b66(i3, i2, i5));
            i2 += i5;
        }
        this.e = a3aVar;
        this.f = e77.H(ip7.q, new lw0(this, (byte) 6));
    }

    public final boolean a(int i, int i2) {
        b66 b66Var;
        int i3;
        int i4;
        a3a a3aVar = this.e;
        b66 b66Var2 = (b66) a3aVar.b(i);
        if (b66Var2 == null) {
            return false;
        }
        int i5 = b66Var2.b;
        int i6 = i2 - b66Var2.c;
        b66Var2.c = i2;
        if (i6 == 0) {
            return true;
        }
        Object[] objArr = a3aVar.c;
        long[] jArr = a3aVar.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i7 = 0;
        while (true) {
            long j = jArr[i7];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i8 = 8 - ((~(i7 - length)) >>> 31);
                for (int i9 = 0; i9 < i8; i9++) {
                    if ((255 & j) < 128 && (i3 = (b66Var = (b66) objArr[(i7 << 3) + i9]).b) >= i5 && b66Var != b66Var2 && (i4 = i3 + i6) >= 0) {
                        b66Var.b = i4;
                    }
                    j >>= 8;
                }
                if (i8 != 8) {
                    return true;
                }
            }
            if (i7 == length) {
                return true;
            }
            i7++;
        }
    }
}
