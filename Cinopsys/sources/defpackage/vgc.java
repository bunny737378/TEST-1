package defpackage;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final class vgc {
    public static final xt1 b = new xt1(Arrays.copyOf(new byte[]{42}, 1));
    public static final List c = bn1.N("*");
    public static final vgc d = new vgc(new ih0((byte) 0));
    public final ih0 a;

    public vgc(ih0 ih0Var) {
        this.a = ih0Var;
    }

    public static List b(String str) {
        List listL1 = xcg.l1(str, new char[]{'.'}, 6);
        return e77.i(ql2.S0(listL1), "") ? ql2.H0(listL1) : listL1;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002b  */
    public final String a(String str) {
        String strT;
        String strT2;
        String strT3;
        List listL1;
        List listL2;
        int size;
        int size2;
        String unicode = IDN.toUnicode(str);
        unicode.getClass();
        List listB = b(unicode);
        ih0 ih0Var = this.a;
        AtomicBoolean atomicBoolean = (AtomicBoolean) ih0Var.a;
        if (atomicBoolean.get() || !atomicBoolean.compareAndSet(false, true)) {
            try {
                ((CountDownLatch) ih0Var.b).await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        } else {
            boolean z = false;
            while (true) {
                try {
                    try {
                        ih0Var.k();
                        break;
                    } catch (Throwable th) {
                        if (z) {
                            Thread.currentThread().interrupt();
                        }
                        throw th;
                    }
                } catch (InterruptedIOException unused2) {
                    Thread.interrupted();
                    z = true;
                } catch (IOException e) {
                    ih0Var.e = e;
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
        if (((xt1) ih0Var.c) == null) {
            StringBuilder sb = new StringBuilder("Unable to load ");
            sb.append(ih0Var.f);
            sb.append(" resource.");
            IllegalStateException illegalStateException = new IllegalStateException(sb.toString());
            illegalStateException.initCause((IOException) ih0Var.e);
            throw illegalStateException;
        }
        int size3 = listB.size();
        xt1[] xt1VarArr = new xt1[size3];
        for (int i = 0; i < size3; i++) {
            xt1 xt1Var = xt1.v;
            xt1VarArr[i] = pp6.m((String) listB.get(i));
        }
        int i2 = 0;
        while (true) {
            if (i2 >= size3) {
                strT = null;
                break;
            }
            xt1 xt1Var2 = (xt1) ih0Var.c;
            if (xt1Var2 == null) {
                e77.X("bytes");
                throw null;
            }
            strT = dbb.t(xt1Var2, xt1VarArr, i2);
            if (strT != null) {
                break;
            }
            i2++;
        }
        if (size3 <= 1) {
            strT2 = null;
            break;
        }
        xt1[] xt1VarArr2 = (xt1[]) xt1VarArr.clone();
        int length = xt1VarArr2.length - 1;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                strT2 = null;
                break;
            }
            xt1VarArr2[i3] = b;
            xt1 xt1Var3 = (xt1) ih0Var.c;
            if (xt1Var3 == null) {
                e77.X("bytes");
                throw null;
            }
            strT2 = dbb.t(xt1Var3, xt1VarArr2, i3);
            if (strT2 != null) {
                break;
            }
            i3++;
        }
        if (strT2 == null) {
            strT3 = null;
            break;
        }
        int i4 = size3 - 1;
        int i5 = 0;
        while (true) {
            if (i5 >= i4) {
                strT3 = null;
                break;
            }
            xt1 xt1Var4 = (xt1) ih0Var.d;
            if (xt1Var4 == null) {
                e77.X("exceptionBytes");
                throw null;
            }
            strT3 = dbb.t(xt1Var4, xt1VarArr, i5);
            if (strT3 != null) {
                break;
            }
            i5++;
        }
        if (strT3 != null) {
            listL2 = xcg.l1("!".concat(strT3), new char[]{'.'}, 6);
        } else {
            List listL3 = mp4.q;
            if (strT != null) {
                listL1 = xcg.l1(strT, new char[]{'.'}, 6);
            } else if (strT2 == null) {
                listL2 = c;
            } else {
                listL1 = listL3;
            }
            if (strT2 != null) {
                listL3 = xcg.l1(strT2, new char[]{'.'}, 6);
            }
            listL2 = listL1.size() > listL3.size() ? listL1 : listL3;
        }
        if (listB.size() == listL2.size() && ((String) listL2.get(0)).charAt(0) != '!') {
            return null;
        }
        if (((String) listL2.get(0)).charAt(0) == '!') {
            size = listB.size();
            size2 = listL2.size();
        } else {
            size = listB.size();
            size2 = listL2.size() + 1;
        }
        return d9e.U(d9e.P(new df0(b(str), (byte) 1), size - size2), ".");
    }
}
