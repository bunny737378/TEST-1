package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class zk7 {
    public final int a;
    public final yk7[] b;
    public final pq6 c;
    public final List d;
    public final int e;
    public final int f;
    public final int g;

    public zk7(int i, yk7[] yk7VarArr, pq6 pq6Var, List list, int i2) {
        this.a = i;
        this.b = yk7VarArr;
        this.c = pq6Var;
        this.d = list;
        this.e = i2;
        int iMax = 0;
        for (yk7 yk7Var : yk7VarArr) {
            iMax = Math.max(iMax, yk7Var.n);
        }
        this.f = iMax;
        int i3 = iMax + this.e;
        this.g = i3 >= 0 ? i3 : 0;
    }

    public final yk7[] a(int i, int i2, int i3) {
        yk7[] yk7VarArr = this.b;
        int length = yk7VarArr.length;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (i4 < length) {
            yk7 yk7Var = yk7VarArr[i4];
            int i7 = i5 + 1;
            int i8 = (int) ((x56) this.d.get(i5)).a;
            yk7Var.n(i, ((int[]) this.c.u)[i6], i2, i3, this.a, i6);
            i6 += i8;
            i4++;
            i5 = i7;
        }
        return yk7VarArr;
    }
}
