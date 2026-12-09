package defpackage;

import java.io.IOException;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class jm5 {
    public static final ef8 d = new ef8("FollowedPeopleBirthdayWorker");
    public final yia a;
    public final jbb b;
    public final zmh c;

    public jm5(yia yiaVar, jbb jbbVar, zmh zmhVar) {
        yiaVar.getClass();
        jbbVar.getClass();
        zmhVar.getClass();
        this.a = yiaVar;
        this.b = jbbVar;
        this.c = zmhVar;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00a6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Enum a(int i, la3 la3Var) {
        gm5 gm5Var;
        tkh tkhVar;
        String strG;
        String strE;
        int i2 = i;
        if (la3Var instanceof gm5) {
            gm5Var = (gm5) la3Var;
            int i3 = gm5Var.A;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                gm5Var.A = i3 - Integer.MIN_VALUE;
            } else {
                gm5Var = new gm5(this, la3Var);
            }
        } else {
            gm5Var = new gm5(this, la3Var);
        }
        Object objH = gm5Var.y;
        int i4 = gm5Var.A;
        fm5 fm5Var = fm5.t;
        fm5 fm5Var2 = fm5.q;
        fm5 fm5Var3 = fm5.u;
        ja3 ja3Var = null;
        ef8 ef8Var = d;
        jbb jbbVar = this.b;
        byte b = 1;
        jc3 jc3Var = jc3.q;
        try {
            if (i4 == 0) {
                d26.N(objH);
                zmh zmhVar = this.c;
                gm5Var.v = i2;
                gm5Var.A = 1;
                objH = zmhVar.h(i2, gm5Var, null, null);
                if (objH != jc3Var) {
                }
                return jc3Var;
            }
            if (i4 == 1) {
                i2 = gm5Var.v;
                d26.N(objH);
            } else if (i4 == 2) {
                i2 = gm5Var.v;
                strG = gm5Var.x;
                tkhVar = gm5Var.w;
                d26.N(objH);
                String str = strG;
                if (((Number) objH).intValue() > 0) {
                    return fm5Var2;
                }
                if (tkhVar != null || (strE = tkhVar.e()) == null || !(!xcg.X0(strE))) {
                    return fm5Var;
                }
                Integer num = new Integer(i2);
                String strE2 = tkhVar.e();
                if (strE2 == null) {
                    strE2 = "";
                }
                jgb jgbVar = new jgb((String) null, num, (String) null, (String) null, strE2, tkhVar.g(), tkhVar.d(), str, 27);
                gm5Var.w = null;
                gm5Var.x = null;
                gm5Var.v = i2;
                gm5Var.A = 3;
                if (jbbVar.a(jgbVar, gm5Var) == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i4 != 3) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                int i5 = gm5Var.v;
                d26.N(objH);
            }
            return fm5Var2;
            pbd pbdVar = (pbd) objH;
            tkhVar = (tkh) pbdVar.d;
            strG = dq4.g(pbdVar.a, tkhVar != null ? tkhVar.b() : null, pbdVar.a());
            if (strG == null) {
                return fm5Var3;
            }
            gm5Var.w = tkhVar;
            gm5Var.x = strG;
            gm5Var.v = i2;
            gm5Var.A = 2;
            objH = leg.M0(gm5Var, new hu4(strG, i2, ja3Var, b), jbbVar.a, false, true);
            if (objH != jc3Var) {
                String str2 = strG;
                if (((Number) objH).intValue() > 0) {
                    return fm5Var2;
                }
                if (tkhVar != null) {
                }
                return fm5Var;
            }
            return jc3Var;
        } catch (IOException e) {
            leg.X0(ef8Var.a, null, cg5.k(i2, "birthday check offline for ", ": ", e.getMessage()), false);
            return fm5Var3;
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception e3) {
            leg.X0(ef8Var.a, null, cg5.k(i2, "birthday check failed for ", ": ", e3.getMessage()), false);
            return fm5Var;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0065 A[PHI: r1 r3 r8 r9
      0x0065: PHI (r1v11 long) = (r1v4 long), (r1v13 long) binds: [B:16:0x0052, B:32:0x00c2] A[DONT_GENERATE, DONT_INLINE]
      0x0065: PHI (r3v4 hm5) = (r3v1 hm5), (r3v6 hm5) binds: [B:16:0x0052, B:32:0x00c2] A[DONT_GENERATE, DONT_INLINE]
      0x0065: PHI (r8v4 java.util.LinkedHashSet) = (r8v1 java.util.LinkedHashSet), (r8v6 java.util.LinkedHashSet) binds: [B:16:0x0052, B:32:0x00c2] A[DONT_GENERATE, DONT_INLINE]
      0x0065: PHI (r9v2 long) = (r9v0 long), (r9v3 long) binds: [B:16:0x0052, B:32:0x00c2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:19:0x0076  */
    /* JADX WARN: Code duplicated, block: B:23:0x008f  */
    /* JADX WARN: Code duplicated, block: B:28:0x00af  */
    /* JADX WARN: Code duplicated, block: B:30:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:35:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:37:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:40:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x0089 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00b2 -> B:31:0x00be). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00f0 -> B:41:0x00fc). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object b(long r21, defpackage.la3 r23) {
        /*
            Method dump skipped, instruction units count: 287
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jm5.b(long, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:21:0x006e  */
    /* JADX WARN: Code duplicated, block: B:25:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:28:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:30:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:31:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:39:0x0102  */
    /* JADX WARN: Code duplicated, block: B:40:0x0105  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x00b6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x0108 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x00e9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004a, code lost:
    
        if (r13 != r5) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00a2, code lost:
    
        if (r13 == r5) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a4, code lost:
    
        return r5;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x00a2 -> B:24:0x00a5). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.io.Serializable c(defpackage.la3 r13) {
        /*
            Method dump skipped, instruction units count: 269
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jm5.c(la3):java.io.Serializable");
    }
}
