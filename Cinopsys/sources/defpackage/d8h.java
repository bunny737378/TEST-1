package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class d8h {
    public static final /* synthetic */ long b = gf0.a.objectFieldOffset(d8h.class.getDeclaredField("_size$volatile"));
    private volatile /* synthetic */ int _size$volatile;
    public hz4[] a;

    public final void a(hz4 hz4Var) {
        hz4Var.d((iz4) this);
        hz4[] hz4VarArr = this.a;
        if (hz4VarArr == null) {
            hz4VarArr = new hz4[4];
            this.a = hz4VarArr;
        } else if (b() >= hz4VarArr.length) {
            hz4VarArr = (hz4[]) Arrays.copyOf(hz4VarArr, b() << 1);
            this.a = hz4VarArr;
        }
        int iB = b();
        gf0.a.putIntVolatile(this, b, iB + 1);
        hz4VarArr[iB] = hz4Var;
        hz4Var.t = iB;
        d(iB);
    }

    public final int b() {
        return gf0.a.getIntVolatile(this, b);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0046  */
    /* JADX WARN: Code duplicated, block: B:13:0x0053  */
    /* JADX WARN: Code duplicated, block: B:15:0x0063  */
    /* JADX WARN: Code duplicated, block: B:18:0x0074 A[LOOP:0: B:9:0x003c->B:18:0x0074, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:21:0x0079 A[EDGE_INSN: B:21:0x0079->B:19:0x0079 BREAK  A[LOOP:0: B:9:0x003c->B:18:0x0074], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0079 A[EDGE_INSN: B:22:0x0079->B:19:0x0079 BREAK  A[LOOP:0: B:9:0x003c->B:18:0x0074], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:? A[SYNTHETIC] */
    public final hz4 c(int i) {
        int i2;
        int i3;
        Object[] objArr;
        int i4;
        Comparable comparable;
        Comparable comparable2;
        Comparable comparable3;
        Object obj;
        Object[] objArr2 = this.a;
        objArr2.getClass();
        gf0.a.putIntVolatile(this, b, b() - 1);
        if (i < b()) {
            e(i, b());
            int i5 = (i - 1) / 2;
            if (i <= 0) {
                while (true) {
                    i2 = i << 1;
                    i3 = i2 + 1;
                    if (i3 < b()) {
                        break;
                        break;
                    }
                    objArr = this.a;
                    objArr.getClass();
                    i4 = i2 + 2;
                    if (i4 < b()) {
                        comparable3 = objArr[i4];
                        comparable3.getClass();
                        obj = objArr[i3];
                        obj.getClass();
                        if (comparable3.compareTo(obj) >= 0) {
                            i4 = i3;
                        }
                    } else {
                        i4 = i3;
                    }
                    comparable = objArr[i];
                    comparable.getClass();
                    comparable2 = objArr[i4];
                    comparable2.getClass();
                    if (comparable.compareTo(comparable2) > 0) {
                        break;
                        break;
                    }
                    e(i, i4);
                    i = i4;
                }
            } else {
                hz4 hz4Var = objArr2[i];
                hz4Var.getClass();
                Object obj2 = objArr2[i5];
                obj2.getClass();
                if (hz4Var.compareTo(obj2) >= 0) {
                    while (true) {
                        i2 = i << 1;
                        i3 = i2 + 1;
                        if (i3 < b()) {
                            break;
                        }
                        objArr = this.a;
                        objArr.getClass();
                        i4 = i2 + 2;
                        if (i4 < b()) {
                            comparable3 = objArr[i4];
                            comparable3.getClass();
                            obj = objArr[i3];
                            obj.getClass();
                            if (comparable3.compareTo(obj) >= 0) {
                                i4 = i3;
                            }
                        } else {
                            i4 = i3;
                        }
                        comparable = objArr[i];
                        comparable.getClass();
                        comparable2 = objArr[i4];
                        comparable2.getClass();
                        if (comparable.compareTo(comparable2) > 0) {
                            break;
                        }
                        e(i, i4);
                        i = i4;
                    }
                } else {
                    e(i, i5);
                    d(i5);
                }
            }
        }
        hz4 hz4Var2 = objArr2[b()];
        hz4Var2.getClass();
        hz4Var2.d(null);
        hz4Var2.t = -1;
        objArr2[b()] = null;
        return hz4Var2;
    }

    public final void d(int i) {
        while (i > 0) {
            hz4[] hz4VarArr = this.a;
            hz4VarArr.getClass();
            int i2 = (i - 1) / 2;
            hz4 hz4Var = hz4VarArr[i2];
            hz4Var.getClass();
            hz4 hz4Var2 = hz4VarArr[i];
            hz4Var2.getClass();
            if (hz4Var.compareTo(hz4Var2) <= 0) {
                return;
            }
            e(i, i2);
            i = i2;
        }
    }

    public final void e(int i, int i2) {
        hz4[] hz4VarArr = this.a;
        hz4VarArr.getClass();
        hz4 hz4Var = hz4VarArr[i2];
        hz4Var.getClass();
        hz4 hz4Var2 = hz4VarArr[i];
        hz4Var2.getClass();
        hz4VarArr[i] = hz4Var;
        hz4VarArr[i2] = hz4Var2;
        hz4Var.t = i;
        hz4Var2.t = i2;
    }
}
