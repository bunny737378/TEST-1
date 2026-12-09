package defpackage;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.concurrent.Executor;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes.dex */
public final class akd implements vw2, xb3, w1b, u1d, q9e, dz3, de0, ge0, qt1, ssh {
    public final /* synthetic */ byte q;
    public static final akd t = new akd(1);
    public static final /* synthetic */ akd u = new akd(2);
    public static final np2 v = new np2(6);
    public static final e00 w = new e00(19);
    public static final e00 x = new e00(20);
    public static final e00 y = new e00(21);
    public static final e00 z = new e00(22);
    public static final xd2 A = new xd2((byte) 7);
    public static final akd B = new akd(3);
    public static final akd C = new akd(4);
    public static final akd D = new akd(5);
    public static final akd E = new akd(6);
    public static final akd F = new akd(7);
    public static final qz4 G = new qz4(15);
    public static final /* synthetic */ akd H = new akd(9);
    public static final akd I = new akd(11);
    public static final akd J = new akd(12);
    public static final akd K = new akd(13);
    public static final akd L = new akd(14);
    public static final akd M = new akd(15);
    public static final akd N = new akd(16);
    public static final akd O = new akd(17);
    public static final eae P = new eae(null, null, null, null, null);
    public static final akd Q = new akd(18);
    public static final akd R = new akd(19);
    public static final akd S = new akd(20);

    public /* synthetic */ akd(byte b) {
        this.q = b;
    }

    public static boolean k(chc chcVar, boolean z2, elc elcVar) {
        return z2 && elcVar.e == 0 && chcVar != null && !chcVar.d && chcVar.c == 0;
    }

    public static i41 m(String str) {
        Object next;
        ws4 ws4Var = i41.x;
        g2 g2VarE = tb2.e(ws4Var, ws4Var);
        do {
            if (!g2VarE.hasNext()) {
                next = null;
                break;
            }
            next = g2VarE.next();
        } while (!((i41) next).q.equals(str));
        i41 i41Var = (i41) next;
        return i41Var == null ? i41.v : i41Var;
    }

    public static cn2 n(uu5 uu5Var) {
        return ((pl8) uu5Var.k(sl8.a)).a;
    }

    public static vki o(uu5 uu5Var) {
        return ((pl8) uu5Var.k(sl8.a)).b;
    }

    public static aob s(vtg vtgVar, rmg rmgVar) {
        String strN;
        Double dP0;
        vyh vyhVar = new vyh(ul8.c0(vtgVar.b()));
        rmg rmgVar2 = rmg.x;
        return new aob((rmgVar != rmgVar2 || (strN = vtgVar.n()) == null || (dP0 = ddg.p0(strN)) == null) ? null : Integer.valueOf((int) dP0.doubleValue()), rmgVar == rmgVar2 ? vtgVar.o() : null, rmgVar == rmg.S ? vtgVar.i() : null, rmgVar == rmg.u ? vtgVar.r() : null, (rmgVar == rmg.q || rmgVar == rmg.U) ? vtgVar.i() : null, vyhVar, null, 960);
    }

    @Override // defpackage.de0, defpackage.ge0
    public final float a() {
        return 0.0f;
    }

    @Override // defpackage.dz3
    public final boolean b(SSLSocket sSLSocket) {
        return edg.E0(sSLSocket.getClass().getName(), "com.google.android.gms.org.conscrypt.", false);
    }

    @Override // defpackage.qt1
    public final byte[] c(byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override // defpackage.q9e
    public final Object d() {
        return P;
    }

    @Override // defpackage.de0
    public final void e(w04 w04Var, int i, int[] iArr, eh7 eh7Var, int[] iArr2) {
        if (eh7Var == eh7.q) {
            jn4.Z(i, iArr, iArr2, false);
        } else {
            jn4.Z(i, iArr, iArr2, true);
        }
    }

    @Override // defpackage.q9e
    public final void f(Object obj, eoi eoiVar) throws IOException {
        eoiVar.q.write(edg.v0(ha7.d.c(eae.Companion.serializer(), (eae) obj)));
    }

    @Override // defpackage.vw2
    public final Object g(v70 v70Var) {
        Object objG = v70Var.g(new plc(ct7.class, Executor.class));
        objG.getClass();
        return e77.w((Executor) objG);
    }

    @Override // defpackage.q9e
    public final Object h(FileInputStream fileInputStream) throws rc3 {
        try {
            ga7 ga7Var = ha7.d;
            String strT0 = edg.t0(tl8.J(fileInputStream));
            ga7Var.getClass();
            return (eae) ga7Var.b(eae.Companion.serializer(), strT0);
        } catch (Exception e) {
            throw new rc3("Cannot parse session configs", e);
        }
    }

    @Override // defpackage.dz3
    public final b1g i(SSLSocket sSLSocket) {
        Class<?> cls = sSLSocket.getClass();
        Class<?> superclass = cls;
        while (!superclass.getSimpleName().equals("OpenSSLSocketImpl")) {
            superclass = superclass.getSuperclass();
            if (superclass == null) {
                throw new AssertionError("No OpenSSLSocketImpl superclass of socket of type " + cls);
            }
        }
        return new nx(superclass);
    }

    @Override // defpackage.ge0
    public final void l(w04 w04Var, int i, int[] iArr, int[] iArr2) {
        jn4.Z(i, iArr, iArr2, false);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object p(zsg zsgVar, wv0 wv0Var, la3 la3Var) {
        ahc ahcVar;
        if (la3Var instanceof ahc) {
            ahcVar = (ahc) la3Var;
            int i = ahcVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                ahcVar.x = i - Integer.MIN_VALUE;
            } else {
                ahcVar = new ahc(this, la3Var);
            }
        } else {
            ahcVar = new ahc(this, la3Var);
        }
        Object objV = ahcVar.v;
        int i2 = ahcVar.x;
        if (i2 == 0) {
            d26.N(objV);
            ahcVar.x = 1;
            objV = bf3.v(new jog(zsgVar.a.b(), zsgVar, wv0Var, (byte) 2), ahcVar);
            jc3 jc3Var = jc3.q;
            if (objV == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objV);
        }
        return Boolean.valueOf(((Number) objV).intValue() > 0);
    }

    public final int q(int i, int i2, int i3, int i4) {
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0081, code lost:
    
        if (r8.j0(r9, r7, r0) == r4) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object r(defpackage.zsg r8, defpackage.wv0 r9, defpackage.chc r10, defpackage.la3 r11) {
        /*
            r7 = this;
            boolean r0 = r11 instanceof defpackage.bhc
            if (r0 == 0) goto L13
            r0 = r11
            bhc r0 = (defpackage.bhc) r0
            int r1 = r0.A
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.A = r1
            goto L18
        L13:
            bhc r0 = new bhc
            r0.<init>(r7, r11)
        L18:
            java.lang.Object r7 = r0.y
            int r11 = r0.A
            r1 = 2
            r2 = 0
            r3 = 1
            jc3 r4 = defpackage.jc3.q
            if (r11 == 0) goto L3b
            if (r11 == r3) goto L31
            if (r11 != r1) goto L2b
            defpackage.d26.N(r7)
            goto L84
        L2b:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r7)
            return r2
        L31:
            chc r10 = r0.x
            wv0 r9 = r0.w
            zsg r8 = r0.v
            defpackage.d26.N(r7)
            goto L57
        L3b:
            defpackage.d26.N(r7)
            r0.v = r8
            r0.w = r9
            r0.x = r10
            r0.A = r3
            eo3 r7 = r8.a
            rg5 r7 = r7.b()
            jog r11 = new jog
            r11.<init>(r7, r8, r9, r1)
            java.lang.Object r7 = defpackage.bf3.v(r11, r0)
            if (r7 == r4) goto L83
        L57:
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            int r11 = r10.a
            boolean r5 = r10.d
            int r10 = r10.c
            r6 = 0
            if (r11 != 0) goto L6a
            if (r10 != 0) goto L6a
            if (r5 != 0) goto L6b
        L6a:
            r3 = r6
        L6b:
            if (r5 != 0) goto L71
            if (r10 != 0) goto L71
            r7 = r6
            goto L75
        L71:
            if (r3 != 0) goto L75
            int r7 = r7 + (-1)
        L75:
            r0.v = r2
            r0.w = r2
            r0.x = r2
            r0.A = r1
            java.lang.Object r7 = r8.j0(r9, r7, r0)
            if (r7 != r4) goto L84
        L83:
            return r4
        L84:
            woi r7 = defpackage.woi.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.akd.r(zsg, wv0, chc, la3):java.lang.Object");
    }

    public final String toString() {
        switch (this.q) {
            case 18:
                return "Start";
            case 25:
                return "Arrangement#SpaceEvenly";
            default:
                return super.toString();
        }
    }

    @Override // defpackage.w1b
    public final int j(om7 om7Var, int i) {
        return i;
    }
}
