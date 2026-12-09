package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class ms0 {
    public static final ef8 e = new ef8("AvailabilityCheckStep");
    public final wv0 a;
    public final is0 b;
    public final fha c;
    public final Context d;

    public ms0(wv0 wv0Var, is0 is0Var, fha fhaVar, Context context) {
        wv0Var.getClass();
        is0Var.getClass();
        fhaVar.getClass();
        context.getClass();
        this.a = wv0Var;
        this.b = is0Var;
        this.c = fhaVar;
        this.d = context;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object a(String str, la3 la3Var) {
        js0 js0Var;
        qt6 qt6Var;
        Context context = this.d;
        if (la3Var instanceof js0) {
            js0Var = (js0) la3Var;
            int i = js0Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                js0Var.y = i - Integer.MIN_VALUE;
            } else {
                js0Var = new js0(this, la3Var);
            }
        } else {
            js0Var = new js0(this, la3Var);
        }
        Object objB = js0Var.w;
        int i2 = js0Var.y;
        try {
            if (i2 == 0) {
                d26.N(objB);
                hv6 hv6Var = new hv6(context);
                hv6Var.c = str;
                ov6.a(hv6Var);
                kv6 kv6VarA = hv6Var.a();
                bzc bzcVarA = nsf.a(context);
                js0Var.v = str;
                js0Var.y = 1;
                objB = bzcVarA.b(kv6VarA, js0Var);
                jc3 jc3Var = jc3.q;
                if (objB == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                str = js0Var.v;
                d26.N(objB);
            }
            lfg lfgVar = objB instanceof lfg ? (lfg) objB : null;
            if (lfgVar == null || (qt6Var = lfgVar.a) == null) {
                return null;
            }
            return qgl.n0(qt6Var);
        } catch (Exception e2) {
            ef8 ef8Var = e;
            ef8Var.getClass();
            leg.X0(ef8Var.a, e2, "Failed to load bitmap from " + str, true);
            return null;
        }
    }

    public final void b(int i, aha ahaVar) {
        try {
            oha.b(this.d).c(i, ahaVar.a());
        } catch (SecurityException e2) {
            ef8 ef8Var = e;
            ef8Var.getClass();
            leg.g0(ef8Var.a, "No permission to show availability notification", e2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0062  */
    /* JADX WARN: Code duplicated, block: B:27:0x0081  */
    /* JADX WARN: Code duplicated, block: B:33:0x009c  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e0 A[LOOP:1: B:39:0x00da->B:41:0x00e0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:44:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:45:0x010d  */
    /* JADX WARN: Code duplicated, block: B:52:0x0098 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x0097 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x0175 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x006f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x005c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0053, code lost:
    
        if (r3 != r7) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(android.content.Context r25, defpackage.la3 r26) {
        /*
            Method dump skipped, instruction units count: 382
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ms0.c(android.content.Context, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:30:0x009f  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:38:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:47:0x0174  */
    /* JADX WARN: Code duplicated, block: B:49:0x0179  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x007c, code lost:
    
        if (r1 != r10) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(defpackage.cs0 r19, java.lang.String r20, defpackage.la3 r21) {
        /*
            Method dump skipped, instruction units count: 397
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ms0.d(cs0, java.lang.String, la3):java.lang.Object");
    }
}
