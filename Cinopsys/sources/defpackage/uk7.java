package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class uk7 {
    public final pq6 a;
    public final int b;
    public final int c;
    public final tk7 d;
    public final gl7 e;
    public final /* synthetic */ pq6 f;

    public uk7(pq6 pq6Var, int i, int i2, tk7 tk7Var, gl7 gl7Var) {
        this.f = pq6Var;
        this.a = pq6Var;
        this.b = i;
        this.c = i2;
        this.d = tk7Var;
        this.e = gl7Var;
    }

    public final long a(int i, int i2) {
        int i3;
        pq6 pq6Var = this.a;
        int[] iArr = (int[]) pq6Var.t;
        if (i2 == 1) {
            i3 = iArr[i];
        } else {
            int i4 = (i2 + i) - 1;
            int[] iArr2 = (int[]) pq6Var.u;
            i3 = (iArr2[i4] + iArr[i4]) - iArr2[i];
        }
        if (i3 < 0) {
            i3 = 0;
        }
        return ual.D(i3);
    }

    public final zk7 b(int i) {
        xv2 xv2VarB = this.e.b(i);
        int i2 = xv2VarB.t;
        List list = (List) xv2VarB.u;
        int size = list.size();
        int i3 = 0;
        int i4 = (size == 0 || i2 + size == this.b) ? 0 : this.c;
        yk7[] yk7VarArr = new yk7[size];
        int i5 = 0;
        while (i3 < size) {
            int i6 = (int) ((x56) list.get(i3)).a;
            int i7 = i4;
            yk7 yk7VarA0 = this.d.a0(i2 + i3, i5, i6, i7, a(i5, i6));
            i5 += i6;
            yk7VarArr[i3] = yk7VarA0;
            i3++;
            i4 = i7;
        }
        return new zk7(i, yk7VarArr, this.f, list, i4);
    }
}
