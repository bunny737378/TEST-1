package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class hn9 {
    public static final hb7 e = dtk.b(new mn6(25));
    public final p6b a;
    public final mb5 b;
    public final v4a c;
    public final ef8 d;

    public hn9(p6b p6bVar) {
        wc7 wc7Var = mb5.q;
        wc7Var.getClass();
        this.a = p6bVar;
        this.b = wc7Var;
        this.c = new v4a();
        this.d = new ef8("MirrorOutbox");
    }

    public final Object a(String str, String str2, la3 la3Var) {
        Object objG = g(new zi9(this, str, str2, (byte) 1), la3Var);
        return objG == jc3.q ? objG : woi.a;
    }

    public final boolean b(p6b p6bVar) {
        pn3 pn3VarY = this.b.y(p6bVar);
        return pn3VarY != null && pn3VarY.b;
    }

    public final p6b c(String str) {
        return this.a.e(str + ".progress");
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:26:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:28:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:29:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:32:0x00df  */
    /* JADX WARN: Code duplicated, block: B:34:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:37:0x0109  */
    /* JADX WARN: Code duplicated, block: B:40:0x012b  */
    /* JADX WARN: Code duplicated, block: B:43:0x0134  */
    /* JADX WARN: Code duplicated, block: B:44:0x0137  */
    /* JADX WARN: Code duplicated, block: B:45:0x013a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x012b -> B:41:0x012e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x0134 -> B:42:0x0131). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:45:0x013a
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object d(long r24, long r26, defpackage.vi r28, defpackage.la3 r29) {
        /*
            Method dump skipped, instruction units count: 320
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hn9.d(long, long, vi, la3):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    public final String e(p6b p6bVar) {
        ?? r0;
        qyc qycVarM = bn1.m(this.b.E(p6bVar));
        String th = null;
        try {
            dp1 dp1Var = qycVarM.t;
            dp1Var.i0(qycVarM.q);
            String strN = dp1Var.N();
            try {
                qycVarM.close();
            } catch (Throwable th2) {
                th = th2;
            }
            r0 = th;
            th = strN;
        } catch (Throwable th3) {
            try {
                qycVarM.close();
                r0 = th3;
            } catch (Throwable th4) {
                gq4.G(th3, th4);
                r0 = th3;
            }
        }
        if (r0 == 0) {
            return th;
        }
        throw r0;
    }

    public final p6b f(String str) {
        return this.a.e(str + ".json");
    }

    public final Object g(et5 et5Var, ja3 ja3Var) {
        ay3 ay3Var = xc4.a;
        return i53.T(gx3.u, new ub2((byte) 4, null, this, et5Var), ja3Var);
    }

    public final void h(p6b p6bVar, String str) throws Throwable {
        mb5 mb5Var = this.b;
        p6b p6bVar2 = this.a;
        mb5Var.g(p6bVar2);
        p6b p6bVarE = p6bVar2.e(p6bVar.b().concat(".tmp"));
        pyc pycVarL = bn1.l(mb5Var.B(p6bVarE, false));
        try {
            pycVarL.I(str);
            try {
                pycVarL.close();
                th = null;
            } catch (Throwable th) {
                th = th;
            }
        } catch (Throwable th2) {
            th = th2;
            try {
                pycVarL.close();
            } catch (Throwable th3) {
                gq4.G(th, th3);
            }
        }
        if (th != null) {
            throw th;
        }
        mb5Var.c(p6bVarE, p6bVar);
    }
}
