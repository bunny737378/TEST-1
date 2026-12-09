package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class qx6 {
    public Object[] a;
    public int b;
    public boolean c;

    public qx6(int i) {
        qgl.v(i, "initialCapacity");
        this.a = new Object[i];
        this.b = 0;
    }

    public static int b(int i, int i2) {
        if (i2 < 0) {
            ds.i("cannot store more than Integer.MAX_VALUE elements");
            return 0;
        }
        if (i2 <= i) {
            return i;
        }
        int iHighestOneBit = i + (i >> 1) + 1;
        if (iHighestOneBit < i2) {
            iHighestOneBit = Integer.highestOneBit(i2 - 1) << 1;
        }
        if (iHighestOneBit < 0) {
            return Integer.MAX_VALUE;
        }
        return iHighestOneBit;
    }

    public final void a(Object obj) {
        obj.getClass();
        Object[] objArr = this.a;
        int iB = b(objArr.length, this.b + 1);
        if (iB > objArr.length || this.c) {
            this.a = Arrays.copyOf(this.a, iB);
            this.c = false;
        }
        Object[] objArr2 = this.a;
        int i = this.b;
        this.b = i + 1;
        objArr2[i] = obj;
    }
}
