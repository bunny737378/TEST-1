package defpackage;

import android.app.Activity;
import android.content.Context;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class ey6 {
    public final by6 a;
    public final y90 b;
    public final fc0 c;
    public final y9e d;
    public final n5g e;
    public final oyc f;

    public ey6(Context context, by6 by6Var, y90 y90Var, fc0 fc0Var) {
        context.getClass();
        by6Var.getClass();
        y90Var.getClass();
        fc0Var.getClass();
        this.a = by6Var;
        this.b = y90Var;
        this.c = fc0Var;
        Context applicationContext = context.getApplicationContext();
        this.d = new y9e(new u3l(applicationContext != null ? applicationContext : context));
        n5g n5gVarA = o5g.a(null);
        this.e = n5gVarA;
        this.f = rn3.s(n5gVarA);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(Activity activity, fji fjiVar, la3 la3Var) {
        cy6 cy6Var;
        if (la3Var instanceof cy6) {
            cy6Var = (cy6) la3Var;
            int i = cy6Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                cy6Var.y = i - Integer.MIN_VALUE;
            } else {
                cy6Var = new cy6(this, la3Var);
            }
        } else {
            cy6Var = new cy6(this, la3Var);
        }
        Object objA = cy6Var.w;
        int i2 = cy6Var.y;
        Object obj = jc3.q;
        if (i2 == 0) {
            d26.N(objA);
            vc7 vc7Var = ef8.b;
            Objects.toString(fjiVar);
            cy6Var.v = activity;
            cy6Var.y = 1;
            objA = this.a.a(fjiVar, cy6Var);
            if (objA != obj) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                d26.N(objA);
                return objA;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        activity = cy6Var.v;
        d26.N(objA);
        vdd vddVar = (vdd) objA;
        if (vddVar instanceof tdd) {
            cy6Var.v = null;
            cy6Var.y = 2;
            Object objB = b(activity, cy6Var);
            return objB == obj ? obj : objB;
        }
        if (vddVar instanceof udd) {
            vc7 vc7Var2 = ef8.b;
            return zdd.a;
        }
        qp3.c();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0080, code lost:
    
        if (r10.d("2.2.114", r0) == r8) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(android.app.Activity r10, defpackage.la3 r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof defpackage.dy6
            if (r0 == 0) goto L13
            r0 = r11
            dy6 r0 = (defpackage.dy6) r0
            int r1 = r0.y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.y = r1
            goto L18
        L13:
            dy6 r0 = new dy6
            r0.<init>(r9, r11)
        L18:
            java.lang.Object r11 = r0.w
            int r1 = r0.y
            y9e r2 = r9.d
            r3 = 3
            r4 = 2
            r5 = 1
            java.lang.String r6 = "InAppReviewManager"
            r7 = 0
            jc3 r8 = defpackage.jc3.q
            if (r1 == 0) goto L42
            if (r1 == r5) goto L3c
            if (r1 == r4) goto L38
            if (r1 != r3) goto L32
            defpackage.d26.N(r11)     // Catch: java.lang.Exception -> L83 java.util.concurrent.CancellationException -> L90
            goto L8b
        L32:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r9)
            return r7
        L38:
            defpackage.d26.N(r11)     // Catch: java.lang.Exception -> L92 java.util.concurrent.CancellationException -> Lbb
            goto L6d
        L3c:
            android.app.Activity r10 = r0.v
            defpackage.d26.N(r11)     // Catch: java.lang.Exception -> L92 java.util.concurrent.CancellationException -> Lbb
            goto L58
        L42:
            defpackage.d26.N(r11)
            vc7 r11 = defpackage.ef8.b     // Catch: java.lang.Exception -> L92 java.util.concurrent.CancellationException -> Lbb
            nfl r11 = r2.u()     // Catch: java.lang.Exception -> L92 java.util.concurrent.CancellationException -> Lbb
            r11.getClass()     // Catch: java.lang.Exception -> L92 java.util.concurrent.CancellationException -> Lbb
            r0.v = r10     // Catch: java.lang.Exception -> L92 java.util.concurrent.CancellationException -> Lbb
            r0.y = r5     // Catch: java.lang.Exception -> L92 java.util.concurrent.CancellationException -> Lbb
            java.lang.Object r11 = defpackage.v7h.K(r11, r0)     // Catch: java.lang.Exception -> L92 java.util.concurrent.CancellationException -> Lbb
            if (r11 == r8) goto L82
        L58:
            xdd r11 = (defpackage.xdd) r11     // Catch: java.lang.Exception -> L92 java.util.concurrent.CancellationException -> Lbb
            vc7 r1 = defpackage.ef8.b     // Catch: java.lang.Exception -> L92 java.util.concurrent.CancellationException -> Lbb
            nfl r10 = r2.q(r10, r11)     // Catch: java.lang.Exception -> L92 java.util.concurrent.CancellationException -> Lbb
            r10.getClass()     // Catch: java.lang.Exception -> L92 java.util.concurrent.CancellationException -> Lbb
            r0.v = r7     // Catch: java.lang.Exception -> L92 java.util.concurrent.CancellationException -> Lbb
            r0.y = r4     // Catch: java.lang.Exception -> L92 java.util.concurrent.CancellationException -> Lbb
            java.lang.Object r11 = defpackage.v7h.K(r10, r0)     // Catch: java.lang.Exception -> L92 java.util.concurrent.CancellationException -> Lbb
            if (r11 == r8) goto L82
        L6d:
            java.lang.Void r11 = (java.lang.Void) r11     // Catch: java.lang.Exception -> L92 java.util.concurrent.CancellationException -> Lbb
            y90 r10 = r9.b     // Catch: java.lang.Exception -> L83 java.util.concurrent.CancellationException -> L90
            fc0 r9 = r9.c     // Catch: java.lang.Exception -> L83 java.util.concurrent.CancellationException -> L90
            r9.getClass()     // Catch: java.lang.Exception -> L83 java.util.concurrent.CancellationException -> L90
            java.lang.String r9 = "2.2.114"
            r0.v = r7     // Catch: java.lang.Exception -> L83 java.util.concurrent.CancellationException -> L90
            r0.y = r3     // Catch: java.lang.Exception -> L83 java.util.concurrent.CancellationException -> L90
            java.lang.Object r9 = r10.d(r9, r0)     // Catch: java.lang.Exception -> L83 java.util.concurrent.CancellationException -> L90
            if (r9 != r8) goto L8b
        L82:
            return r8
        L83:
            r9 = move-exception
            vc7 r10 = defpackage.ef8.b
            java.lang.String r10 = "Could not record the review prompt"
            defpackage.leg.g0(r6, r10, r9)
        L8b:
            vc7 r9 = defpackage.ef8.b
            aed r9 = defpackage.aed.a
            return r9
        L90:
            r9 = move-exception
            throw r9
        L92:
            r9 = move-exception
            boolean r10 = r9 instanceof defpackage.wdd
            if (r10 == 0) goto L9b
            r10 = r9
            wdd r10 = (defpackage.wdd) r10
            goto L9c
        L9b:
            r10 = r7
        L9c:
            if (r10 == 0) goto Lae
            int r10 = r10.a()
            r11 = -1
            if (r10 != r11) goto Lae
            vc7 r10 = defpackage.ef8.b
            java.lang.String r10 = "Error requesting review: Play Store not available"
            r11 = 0
            defpackage.leg.X0(r6, r7, r10, r11)
            goto Lb5
        Lae:
            vc7 r10 = defpackage.ef8.b
            java.lang.String r10 = "Error requesting review"
            defpackage.leg.g0(r6, r10, r9)
        Lb5:
            ydd r10 = new ydd
            r10.<init>(r9)
            return r10
        Lbb:
            r9 = move-exception
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ey6.b(android.app.Activity, la3):java.lang.Object");
    }
}
