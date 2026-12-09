package defpackage;

import java.io.Serializable;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public abstract class ihf {
    public static final ai2 a = d26.o(ehf.z, new hnd(16), "SimklRetry");
    public static final ai2 b = d26.o(ygf.z, new hnd(17), "SimklAuth");
    public static final ai2 c = d26.o(bhf.z, new hnd(18), "SimklCommonQuery");
    public static final ai2 d = d26.o(chf.z, new hnd(19), "SimklRateLimit");
    public static final ai2 e = d26.o(zgf.z, new hnd(20), "SimklCdnQuery");
    public static final Set f = ze0.f1(new Integer[]{400, 429});

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Serializable a(ln6 ln6Var, String str, la3 la3Var) throws Throwable {
        ghf ghfVar;
        Serializable acdVar;
        if (la3Var instanceof ghf) {
            ghfVar = (ghf) la3Var;
            int i = ghfVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                ghfVar.x = i - Integer.MIN_VALUE;
            } else {
                ghfVar = new ghf(la3Var);
            }
        } else {
            ghfVar = new ghf(la3Var);
        }
        Object objS = ghfVar.w;
        int i2 = ghfVar.x;
        try {
            if (i2 == 0) {
                d26.N(objS);
                up6 up6VarD = ln6Var.d();
                ghfVar.v = str;
                ghfVar.x = 1;
                objS = leg.S(up6VarD, g52.a, ghfVar);
                jc3 jc3Var = jc3.q;
                if (objS == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                str = ghfVar.v;
                d26.N(objS);
            }
            acdVar = Boolean.valueOf(xcg.K0((CharSequence) objS, str, false));
        } catch (Throwable th) {
            acdVar = new acd(th);
        }
        Throwable thA = dcd.a(acdVar);
        if (thA == null || !(thA instanceof CancellationException)) {
            return acdVar instanceof acd ? Boolean.FALSE : acdVar;
        }
        throw thA;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005d A[Catch: all -> 0x00a1, TRY_ENTER, TryCatch #0 {all -> 0x00a1, blocks: (B:13:0x002d, B:28:0x007d, B:25:0x005d, B:29:0x0087), top: B:37:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0077  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [hhf, ja3] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v2, types: [hhf] */
    /* JADX WARN: Type inference failed for: r1v3, types: [oqc] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0077 -> B:28:0x007d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object b(defpackage.oqc r19, long r20, defpackage.la3 r22) {
        /*
            r0 = r22
            boolean r1 = r0 instanceof defpackage.hhf
            if (r1 == 0) goto L15
            r1 = r0
            hhf r1 = (defpackage.hhf) r1
            int r2 = r1.A
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.A = r2
            goto L1a
        L15:
            hhf r1 = new hhf
            r1.<init>(r0)
        L1a:
            java.lang.Object r0 = r1.z
            int r2 = r1.A
            mqc r3 = defpackage.mqc.a
            r4 = 0
            r5 = 2
            r6 = 1
            r7 = 1000(0x3e8, double:4.94E-321)
            if (r2 == 0) goto L49
            if (r2 == r6) goto L38
            if (r2 != r5) goto L32
            oqc r1 = r1.v
            defpackage.d26.N(r0)     // Catch: java.lang.Throwable -> La1
            goto L99
        L32:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r0)
            return r4
        L38:
            long r9 = r1.y
            long r11 = r1.x
            long r13 = r1.w
            oqc r2 = r1.v
            defpackage.d26.N(r0)     // Catch: java.lang.Throwable -> L46
            r0 = r1
            r1 = r2
            goto L7d
        L46:
            r0 = move-exception
            r1 = r2
            goto La2
        L49:
            defpackage.d26.N(r0)
            long r9 = r20 / r7
            r0 = r1
            r11 = r9
            r13 = r11
            r1 = r19
            r9 = r20
        L55:
            r15 = 0
            int r2 = (r15 > r11 ? 1 : (r15 == r11 ? 0 : -1))
            jc3 r15 = defpackage.jc3.q
            if (r2 >= 0) goto L87
            n5g r2 = r1.a     // Catch: java.lang.Throwable -> La1
            lqc r5 = new lqc     // Catch: java.lang.Throwable -> La1
            r5.<init>(r13, r11)     // Catch: java.lang.Throwable -> La1
            r2.n(r4, r5)     // Catch: java.lang.Throwable -> La1
            r0.v = r1     // Catch: java.lang.Throwable -> La1
            r0.w = r9     // Catch: java.lang.Throwable -> La1
            r0.x = r13     // Catch: java.lang.Throwable -> La1
            r0.y = r11     // Catch: java.lang.Throwable -> La1
            r0.A = r6     // Catch: java.lang.Throwable -> La1
            java.lang.Object r2 = defpackage.bf3.p(r7, r0)     // Catch: java.lang.Throwable -> La1
            if (r2 == r15) goto L98
            r17 = r13
            r13 = r9
            r9 = r11
            r11 = r17
        L7d:
            r15 = -1
            long r9 = r9 + r15
            r17 = r11
            r11 = r9
            r9 = r13
            r13 = r17
            goto L55
        L87:
            long r5 = r9 % r7
            r0.v = r1     // Catch: java.lang.Throwable -> La1
            r0.w = r9     // Catch: java.lang.Throwable -> La1
            r0.x = r13     // Catch: java.lang.Throwable -> La1
            r2 = 2
            r0.A = r2     // Catch: java.lang.Throwable -> La1
            java.lang.Object r0 = defpackage.bf3.p(r5, r0)     // Catch: java.lang.Throwable -> La1
            if (r0 != r15) goto L99
        L98:
            return r15
        L99:
            n5g r0 = r1.a
            r0.n(r4, r3)
            woi r0 = defpackage.woi.a
            return r0
        La1:
            r0 = move-exception
        La2:
            n5g r1 = r1.a
            r1.n(r4, r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ihf.b(oqc, long, la3):java.lang.Object");
    }

    public static final void c(nli nliVar, String str, String str2) {
        ((Map) nliVar.i.q).remove(str);
        nliVar.i.i(str, cj2.f(str2, false));
    }
}
