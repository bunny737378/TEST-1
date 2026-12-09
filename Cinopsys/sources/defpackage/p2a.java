package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public abstract class p2a {
    public static final wt1 a;
    public static final wt1 b;

    static {
        byte[] bArrZ = rn3.Z("\r\n", g52.a);
        a = new wt1(bArrZ, 0, bArrZ.length);
        b = new wt1(new byte[]{45, 45});
    }

    public static final void a(m1d m1dVar, byte[] bArr, byte b2) throws IOException {
        int i = m1dVar.q;
        if (i >= bArr.length) {
            w46.k("Failed to parse multipart: boundary shouldn't be longer than 70 characters");
        } else {
            m1dVar.q = i + 1;
            bArr[i] = b2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:68:0x0189  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x01a7, code lost:
    
        if (r5.e(r6) == r11) goto L72;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object b(defpackage.wt1 r29, defpackage.zs1 r30, defpackage.zt1 r31, defpackage.ho6 r32, long r33, defpackage.la3 r35) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 454
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p2a.b(wt1, zs1, zt1, ho6, long, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:34:0x006e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0077 A[LOOP:0: B:35:0x0075->B:36:0x0077, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:37:0x0081  */
    /* JADX WARN: Code duplicated, block: B:39:0x0085  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object c(zs1 zs1Var, la3 la3Var) throws Throwable {
        n2a n2aVar;
        Throwable th;
        n42 n42Var;
        tka tkaVar;
        ArrayList arrayList;
        char[] cArr;
        int size;
        int i;
        if (la3Var instanceof n2a) {
            n2aVar = (n2a) la3Var;
            int i2 = n2aVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                n2aVar.x = i2 - Integer.MIN_VALUE;
            } else {
                n2aVar = new n2a(la3Var);
            }
        } else {
            n2aVar = new n2a(la3Var);
        }
        Object obj = n2aVar.w;
        int i3 = n2aVar.x;
        if (i3 == 0) {
            d26.N(obj);
            n42 n42Var2 = new n42();
            try {
                n2aVar.v = n42Var2;
                n2aVar.x = 1;
                Set set = to6.a;
                wpc wpcVar = new wpc((byte) 2);
                wpcVar.t = 0;
                wpcVar.u = 0;
                Object objC = to6.c(zs1Var, n42Var2, wpcVar, n2aVar);
                jc3 jc3Var = jc3.q;
                if (objC == jc3Var) {
                    return jc3Var;
                }
                obj = objC;
                n42Var = n42Var2;
            } catch (Throwable th2) {
                th = th2;
                n42Var = n42Var2;
                tkaVar = n42Var.q;
                arrayList = n42Var.t;
                if (arrayList != null) {
                    n42Var.u = null;
                    size = arrayList.size();
                    for (i = 0; i < size; i++) {
                        tkaVar.U(arrayList.get(i));
                    }
                } else {
                    cArr = n42Var.u;
                    if (cArr != null) {
                        tkaVar.U(cArr);
                    }
                    n42Var.u = null;
                }
                n42Var.w = true;
                n42Var.t = null;
                n42Var.v = null;
                n42Var.y = 0;
                n42Var.x = 0;
                throw th;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n42Var = n2aVar.v;
            try {
                d26.N(obj);
            } catch (Throwable th3) {
                th = th3;
                tkaVar = n42Var.q;
                arrayList = n42Var.t;
                if (arrayList != null) {
                    n42Var.u = null;
                    size = arrayList.size();
                    while (i < size) {
                        tkaVar.U(arrayList.get(i));
                    }
                } else {
                    cArr = n42Var.u;
                    if (cArr != null) {
                        tkaVar.U(cArr);
                    }
                    n42Var.u = null;
                }
                n42Var.w = true;
                n42Var.t = null;
                n42Var.v = null;
                n42Var.y = 0;
                n42Var.x = 0;
                throw th;
            }
        }
        ho6 ho6Var = (ho6) obj;
        if (ho6Var != null) {
            return ho6Var;
        }
        throw new EOFException("Failed to parse multipart headers: unexpected end of stream");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object d(zs1 zs1Var, wt1 wt1Var, la3 la3Var) {
        o2a o2aVar;
        if (la3Var instanceof o2a) {
            o2aVar = (o2a) la3Var;
            int i = o2aVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                o2aVar.x = i - Integer.MIN_VALUE;
            } else {
                o2aVar = new o2a(la3Var);
            }
        } else {
            o2aVar = new o2a(la3Var);
        }
        Object objB0 = o2aVar.w;
        int i2 = o2aVar.x;
        if (i2 == 0) {
            d26.N(objB0);
            o2aVar.v = wt1Var;
            o2aVar.x = 1;
            objB0 = v76.b0(zs1Var, wt1Var, o2aVar);
            jc3 jc3Var = jc3.q;
            if (objB0 == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            wt1Var = o2aVar.v;
            d26.N(objB0);
        }
        return new Long(((Boolean) objB0).booleanValue() ? wt1Var.q.length : 0L);
    }
}
