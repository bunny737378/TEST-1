package defpackage;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class px6 {
    public final /* synthetic */ byte a;
    public int b;
    public Object c;
    public Object d;

    /* JADX WARN: Code duplicated, block: B:26:0x00d9  */
    public px6(u47 u47Var, ayc aycVar) {
        Object hx3Var;
        this.a = (byte) 2;
        px6 px6VarE = aycVar.E();
        int i = u47Var.q;
        if (i < 0) {
            m17.c("negative nearestRange.first");
        }
        int iMin = Math.min(u47Var.t, px6VarE.b - 1);
        if (iMin < i) {
            l3a l3aVar = qka.a;
            l3aVar.getClass();
            this.d = l3aVar;
            this.c = new Object[0];
            this.b = 0;
            return;
        }
        int i2 = (iMin - i) + 1;
        this.c = new Object[i2];
        this.b = i;
        l3a l3aVar2 = new l3a(i2);
        h4a h4aVar = (h4a) px6VarE.c;
        if (i < 0 || i >= px6VarE.b) {
            m17.e("Index " + i + ", size " + px6VarE.b);
        }
        if (iMin < 0 || iMin >= px6VarE.b) {
            m17.e("Index " + iMin + ", size " + px6VarE.b);
        }
        if (iMin < i) {
            m17.a("toIndex (" + iMin + ") should be not smaller than fromIndex (" + i + ")");
        }
        int iK = ul8.k(i, h4aVar);
        int i3 = ((t67) h4aVar.q[iK]).a;
        while (i3 <= iMin) {
            t67 t67Var = (t67) h4aVar.q[iK];
            gt5 key = t67Var.c.getKey();
            int i4 = t67Var.a;
            int iMax = Math.max(i, i4);
            int iMin2 = Math.min(iMin, (t67Var.b + i4) - 1);
            if (iMax <= iMin2) {
                while (true) {
                    if (key != null) {
                        hx3Var = key.j(Integer.valueOf(iMax - i4));
                        hx3Var = hx3Var == null ? new hx3(iMax) : hx3Var;
                    }
                    l3aVar2.g(iMax, hx3Var);
                    ((Object[]) this.c)[iMax - this.b] = hx3Var;
                    iMax = iMax != iMin2 ? iMax + 1 : iMax;
                }
            }
            i3 += t67Var.b;
            iK++;
        }
        this.d = l3aVar2;
    }

    public final void a(int i, bm7 bm7Var) {
        if (i < 0) {
            m17.a("size should be >=0");
        }
        if (i == 0) {
            return;
        }
        t67 t67Var = new t67(this.b, i, bm7Var);
        this.b += i;
        ((h4a) this.c).b(t67Var);
    }

    public final i2d b(boolean z) {
        ox6 ox6Var;
        ox6 ox6Var2;
        if (z && (ox6Var2 = (ox6) this.d) != null) {
            throw ox6Var2.a();
        }
        i2d i2dVarA = i2d.a(this.b, (Object[]) this.c, this);
        if (!z || (ox6Var = (ox6) this.d) == null) {
            return i2dVarA;
        }
        throw ox6Var.a();
    }

    public final t67 c(int i) {
        if (i < 0 || i >= this.b) {
            m17.e("Index " + i + ", size " + this.b);
        }
        t67 t67Var = (t67) this.d;
        if (t67Var != null) {
            int i2 = t67Var.a;
            if (i < t67Var.b + i2 && i2 <= i) {
                return t67Var;
            }
        }
        h4a h4aVar = (h4a) this.c;
        t67 t67Var2 = (t67) h4aVar.q[ul8.k(i, h4aVar)];
        this.d = t67Var2;
        return t67Var2;
    }

    public final int d(Object obj) {
        l3a l3aVar = (l3a) this.d;
        int iD = l3aVar.d(obj);
        if (iD >= 0) {
            return l3aVar.c[iD];
        }
        return -1;
    }

    public final Object e(int i) {
        Object[] objArr = (Object[]) this.c;
        int i2 = i - this.b;
        if (i2 < 0 || i2 >= objArr.length) {
            return null;
        }
        return objArr[i2];
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int f(int i, int i2, int i3, int i4, int i5, int i6, int i7, boolean z, boolean z2, boolean z3) {
        int i8 = i & 33554431;
        long[] jArr = (long[]) this.c;
        int i9 = this.b;
        int i10 = i9 + 3;
        this.b = i10;
        int length = jArr.length;
        if (length <= i10) {
            int iMax = Math.max(length << 1, i10);
            this.c = Arrays.copyOf(jArr, iMax);
            this.d = Arrays.copyOf((long[]) this.d, iMax);
        }
        long[] jArr2 = (long[]) this.c;
        jArr2[i9] = (((long) i2) << 32) | (((long) i3) & 4294967295L);
        jArr2[i9 + 1] = (((long) i4) << 32) | (((long) i5) & 4294967295L);
        int i11 = i6 & 33554431;
        jArr2[i9 + 2] = ((z3 ? 1L : 0L) << 63) | ((z2 ? 1L : 0L) << 62) | ((z ? 1L : 0L) << 61) | 1152921504606846976L | (((long) i11) << 25) | ((long) (i & 33554431));
        if (i6 == -1) {
            return i9;
        }
        if ((i7 != -4) == false) {
            j17.c("Inserted child " + i8 + " without valid parent index");
        }
        int i12 = i7 + 2;
        long j = jArr2[i12];
        if (!((((int) j) & 33554431) == i11)) {
            j17.c("Inserted child " + i8 + " without valid parent index or parent " + i11 + " not found");
        }
        jArr2[i12] = (j & (-1151795604700004353L)) | (((long) Math.min((i9 - i7) / 3, 1023)) << 50);
        return i9;
    }

    public final void g(Object obj, Object obj2) {
        int i = (this.b + 1) << 1;
        Object[] objArrCopyOf = (Object[]) this.c;
        if (i > objArrCopyOf.length) {
            objArrCopyOf = Arrays.copyOf(objArrCopyOf, qx6.b(objArrCopyOf.length, i));
            this.c = objArrCopyOf;
        }
        if (obj == null) {
            vbd.s(bjb.o("null key in entry: null=", obj2));
            return;
        }
        if (obj2 == null) {
            vbd.s(bjb.m(obj, "null value in entry: ", "=null"));
            return;
        }
        int i2 = this.b;
        int i3 = i2 << 1;
        objArrCopyOf[i3] = obj;
        objArrCopyOf[i3 + 1] = obj2;
        this.b = i2 + 1;
    }

    public final void h(i2d i2dVar) {
        Set setEntrySet = i2dVar.entrySet();
        int size = (setEntrySet.size() + this.b) << 1;
        Object[] objArr = (Object[]) this.c;
        if (size > objArr.length) {
            this.c = Arrays.copyOf(objArr, qx6.b(objArr.length, size));
        }
        for (Map.Entry entry : (f2d) setEntrySet) {
            g(entry.getKey(), entry.getValue());
        }
    }

    public final void i(int i, int i2, int i3, long j) {
        long j2;
        char c;
        int i4;
        char c2 = '2';
        if ((((int) (j >> 50)) & 1023) > 0) {
            long j3 = -1125899873288193L;
            int i5 = 33554431;
            char c3 = 25;
            long[] jArr = (long[]) this.c;
            long[] jArr2 = (long[]) this.d;
            int i6 = this.b;
            jArr2[0] = (j & (-1125899873288193L)) | (((long) (i & 33554431)) << 25);
            int i7 = 1;
            while (i7 > 0) {
                i7--;
                long j4 = jArr2[i7];
                int i8 = ((int) j4) & i5;
                int i9 = ((int) (j4 >> c3)) & i5;
                int i10 = ((int) (j4 >> c2)) & 1023;
                int i11 = i10 == 1023 ? i6 : (i10 * 3) + i9;
                if (i9 < 0) {
                    return;
                }
                while (i9 < i6 - 2 && i9 <= i11) {
                    int i12 = i9 + 2;
                    long j5 = jArr[i12];
                    char c4 = c2;
                    int i13 = i5;
                    if ((((int) (j5 >> c3)) & i13) == i8) {
                        long j6 = jArr[i9];
                        int i14 = i9 + 1;
                        j2 = j3;
                        long j7 = jArr[i14];
                        c = c3;
                        i4 = i11;
                        jArr[i9] = (((long) (((int) (j6 >> 32)) + i2)) << 32) | (((long) (((int) j6) + i3)) & 4294967295L);
                        jArr[i14] = (((long) (((int) (j7 >> 32)) + i2)) << 32) | (((long) (((int) j7) + i3)) & 4294967295L);
                        jArr[i12] = (((j5 >> 63) & 1) << 60) | j5;
                        if ((((int) (j5 >> c4)) & 1023) > 0) {
                            jArr2[i7] = (j5 & j2) | (((long) ((i9 + 3) & i13)) << c);
                            i7++;
                        }
                    } else {
                        j2 = j3;
                        c = c3;
                        i4 = i11;
                    }
                    i9 += 3;
                    i11 = i4;
                    c3 = c;
                    i5 = i13;
                    c2 = c4;
                    j3 = j2;
                }
                c3 = c3;
                i5 = i5;
                c2 = c2;
                j3 = j3;
            }
        }
    }

    public final String toString() {
        switch (this.a) {
            case 6:
                StringBuilder sb = new StringBuilder();
                if (((dgc) this.c) == dgc.u) {
                    sb.append("HTTP/1.0");
                } else {
                    sb.append("HTTP/1.1");
                }
                sb.append(' ');
                sb.append(this.b);
                sb.append(' ');
                sb.append((String) this.d);
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public px6(dgc dgcVar, int i, String str) {
        this.a = (byte) 6;
        this.c = dgcVar;
        this.b = i;
        this.d = str;
    }

    public /* synthetic */ px6(byte b) {
        this.a = b;
    }

    public px6() {
        this.a = (byte) 1;
        this.c = new h4a(0, new t67[16]);
    }

    public px6(j4d j4dVar, List list, eqc eqcVar, int i) {
        this.a = (byte) 5;
        j4dVar.getClass();
        this.c = j4dVar;
        this.d = new fsc(list, eqcVar);
        this.b = i;
    }

    public px6(int i) {
        this.a = (byte) 0;
        this.c = new Object[i << 1];
        this.b = 0;
    }
}
