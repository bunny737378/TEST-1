package defpackage;

import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class gqj {
    public final erj a;
    public final l6k b;
    public final utg c;
    public final ya8 d;
    public final ob8 e;
    public final jt7 f;
    public final am5 g;
    public final ahd h;
    public final ef8 i;
    public final v4a j;
    public sv2 k;

    public gqj(erj erjVar, l6k l6kVar, utg utgVar, ya8 ya8Var, ob8 ob8Var, jt7 jt7Var, am5 am5Var, ahd ahdVar) {
        erjVar.getClass();
        l6kVar.getClass();
        utgVar.getClass();
        ya8Var.getClass();
        ob8Var.getClass();
        jt7Var.getClass();
        am5Var.getClass();
        ahdVar.getClass();
        this.a = erjVar;
        this.b = l6kVar;
        this.c = utgVar;
        this.d = ya8Var;
        this.e = ob8Var;
        this.f = jt7Var;
        this.g = am5Var;
        this.h = ahdVar;
        this.i = new ef8("WetrakrListPull");
        this.j = new v4a();
    }

    public static za8 d(za8 za8Var, kmj kmjVar) {
        String strK = kmjVar.k();
        if (strK == null) {
            strK = za8Var.e;
        }
        String str = strK;
        String strC = kmjVar.c();
        String str2 = (strC == null || xcg.X0(strC)) ? null : strC;
        String strP = kmjVar.p();
        if (strP == null) {
            strP = za8Var.g;
        }
        String str3 = strP;
        Boolean boolB = kmjVar.b();
        boolean zBooleanValue = boolB != null ? boolB.booleanValue() : za8Var.i;
        String strQ = kmjVar.q();
        if (strQ == null) {
            strQ = za8Var.j;
        }
        String str4 = strQ;
        String strR = kmjVar.r();
        if (strR == null) {
            strR = za8Var.k;
        }
        String str5 = strR;
        Set set = wnj.a;
        Long lD = kmjVar.d();
        String strI = wnj.i(lD != null ? lD.longValue() : 0L);
        Integer numF = kmjVar.f();
        int iIntValue = numF != null ? numF.intValue() : za8Var.m;
        String strH = kmjVar.h();
        if (strH == null) {
            gu3 gu3Var = gu3.a;
            strH = gu3.B();
        }
        return za8.a(za8Var, null, str, str2, str3, false, zBooleanValue, str4, str5, strI, iIntValue, strH, kmjVar.t(), qsh.x(kmjVar), null, 860303);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x006a A[PHI: r1 r2 r3 r8 r10 r11 r14
      0x006a: PHI (r1v11 java.lang.Object) = (r1v10 java.lang.Object), (r1v1 java.lang.Object) binds: [B:29:0x00d0, B:18:0x0059] A[DONT_GENERATE, DONT_INLINE]
      0x006a: PHI (r2v4 kpj) = (r2v3 kpj), (r2v2 kpj) binds: [B:29:0x00d0, B:18:0x0059] A[DONT_GENERATE, DONT_INLINE]
      0x006a: PHI (r3v7 za8) = (r3v6 za8), (r3v11 za8) binds: [B:29:0x00d0, B:18:0x0059] A[DONT_GENERATE, DONT_INLINE]
      0x006a: PHI (r8v3 long) = (r8v2 long), (r8v8 long) binds: [B:29:0x00d0, B:18:0x0059] A[DONT_GENERATE, DONT_INLINE]
      0x006a: PHI (r10v4 java.util.Iterator) = (r10v3 java.util.Iterator), (r10v12 java.util.Iterator) binds: [B:29:0x00d0, B:18:0x0059] A[DONT_GENERATE, DONT_INLINE]
      0x006a: PHI (r11v2 java.lang.Long) = (r11v1 java.lang.Long), (r11v5 java.lang.Long) binds: [B:29:0x00d0, B:18:0x0059] A[DONT_GENERATE, DONT_INLINE]
      0x006a: PHI (r14v2 kmj) = (r14v1 kmj), (r14v5 kmj) binds: [B:29:0x00d0, B:18:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:28:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:33:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00d0 -> B:19:0x006a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object a(defpackage.kmj r19, long r20, defpackage.la3 r22) {
        /*
            Method dump skipped, instruction units count: 311
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gqj.a(kmj, long, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:100:0x023b  */
    /* JADX WARN: Code duplicated, block: B:102:0x0240 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:107:0x025d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:108:0x025e  */
    /* JADX WARN: Code duplicated, block: B:28:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:30:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:32:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:34:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:36:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:38:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:42:0x0108  */
    /* JADX WARN: Code duplicated, block: B:44:0x0114  */
    /* JADX WARN: Code duplicated, block: B:46:0x0118  */
    /* JADX WARN: Code duplicated, block: B:48:0x0131  */
    /* JADX WARN: Code duplicated, block: B:51:0x013c  */
    /* JADX WARN: Code duplicated, block: B:53:0x0158  */
    /* JADX WARN: Code duplicated, block: B:56:0x0162  */
    /* JADX WARN: Code duplicated, block: B:59:0x016b  */
    /* JADX WARN: Code duplicated, block: B:62:0x0173  */
    /* JADX WARN: Code duplicated, block: B:65:0x017d  */
    /* JADX WARN: Code duplicated, block: B:66:0x0184  */
    /* JADX WARN: Code duplicated, block: B:69:0x018c  */
    /* JADX WARN: Code duplicated, block: B:72:0x0196  */
    /* JADX WARN: Code duplicated, block: B:75:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:76:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:79:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:80:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:83:0x01be  */
    /* JADX WARN: Code duplicated, block: B:84:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:88:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code duplicated, block: B:90:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:92:0x020f  */
    /* JADX WARN: Code duplicated, block: B:95:0x0216  */
    /* JADX WARN: Code duplicated, block: B:97:0x0231  */
    /* JADX WARN: Code duplicated, block: B:99:0x0237  */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01f0, code lost:
    
        if (r6.f(r16, r1) != r9) goto L87;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.kmj r38, long r39, boolean r41, defpackage.la3 r42) {
        /*
            Method dump skipped, instruction units count: 632
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gqj.b(kmj, long, boolean, la3):java.lang.Object");
    }

    public final v68 c(Exception exc, String str) {
        leg.X0(this.i.a, null, str, false);
        if (exc == null) {
            exc = new IllegalStateException(str);
        }
        return new v68(0, 1, false, 0L, 0, 0, exc, 60);
    }

    /* JADX WARN: Code duplicated, block: B:110:0x022a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:112:0x020c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:0x013c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:0x012b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x011c  */
    /* JADX WARN: Code duplicated, block: B:35:0x0131  */
    /* JADX WARN: Code duplicated, block: B:40:0x0154 A[Catch: o9e -> 0x0306, IOException -> 0x031c, PHI: r0 r2 r4 r5 r11
      0x0154: PHI (r0v17 java.lang.Object) = (r0v16 java.lang.Object), (r0v1 java.lang.Object) binds: [B:39:0x0152, B:23:0x00cf] A[DONT_GENERATE, DONT_INLINE]
      0x0154: PHI (r2v16 boolean) = (r2v14 boolean), (r2v19 boolean) binds: [B:39:0x0152, B:23:0x00cf] A[DONT_GENERATE, DONT_INLINE]
      0x0154: PHI (r4v7 boolean) = (r4v5 boolean), (r4v9 boolean) binds: [B:39:0x0152, B:23:0x00cf] A[DONT_GENERATE, DONT_INLINE]
      0x0154: PHI (r5v8 java.util.ArrayList) = (r5v5 java.util.ArrayList), (r5v11 java.util.ArrayList) binds: [B:39:0x0152, B:23:0x00cf] A[DONT_GENERATE, DONT_INLINE]
      0x0154: PHI (r11v4 java.util.Set) = (r11v2 java.util.Set), (r11v7 java.util.Set) binds: [B:39:0x0152, B:23:0x00cf] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #2 {IOException -> 0x031c, o9e -> 0x0306, blocks: (B:23:0x00cf, B:40:0x0154, B:38:0x0140), top: B:107:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:42:0x015e  */
    /* JADX WARN: Code duplicated, block: B:44:0x0165  */
    /* JADX WARN: Code duplicated, block: B:46:0x017d  */
    /* JADX WARN: Code duplicated, block: B:49:0x0187  */
    /* JADX WARN: Code duplicated, block: B:53:0x01a7 A[PHI: r2 r3 r4 r5 r11 r12
      0x01a7: PHI (r2v22 boolean) = (r2v20 boolean), (r2v23 boolean) binds: [B:48:0x0185, B:52:0x01a5] A[DONT_GENERATE, DONT_INLINE]
      0x01a7: PHI (r3v8 boolean) = (r3v6 boolean), (r3v9 boolean) binds: [B:48:0x0185, B:52:0x01a5] A[DONT_GENERATE, DONT_INLINE]
      0x01a7: PHI (r4v13 gpj) = (r4v11 gpj), (r4v14 gpj) binds: [B:48:0x0185, B:52:0x01a5] A[DONT_GENERATE, DONT_INLINE]
      0x01a7: PHI (r5v15 java.util.List) = (r5v12 java.util.List), (r5v16 java.util.List) binds: [B:48:0x0185, B:52:0x01a5] A[DONT_GENERATE, DONT_INLINE]
      0x01a7: PHI (r11v12 java.util.ArrayList) = (r11v8 java.util.ArrayList), (r11v13 java.util.ArrayList) binds: [B:48:0x0185, B:52:0x01a5] A[DONT_GENERATE, DONT_INLINE]
      0x01a7: PHI (r12v6 java.util.Set) = (r12v4 java.util.Set), (r12v7 java.util.Set) binds: [B:48:0x0185, B:52:0x01a5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:57:0x01c7 A[PHI: r2 r3 r4 r5 r11 r12
      0x01c7: PHI (r2v26 boolean) = (r2v23 boolean), (r2v28 boolean) binds: [B:52:0x01a5, B:56:0x01c5] A[DONT_GENERATE, DONT_INLINE]
      0x01c7: PHI (r3v12 boolean) = (r3v9 boolean), (r3v14 boolean) binds: [B:52:0x01a5, B:56:0x01c5] A[DONT_GENERATE, DONT_INLINE]
      0x01c7: PHI (r4v17 gpj) = (r4v14 gpj), (r4v19 gpj) binds: [B:52:0x01a5, B:56:0x01c5] A[DONT_GENERATE, DONT_INLINE]
      0x01c7: PHI (r5v19 java.util.List) = (r5v16 java.util.List), (r5v21 java.util.List) binds: [B:52:0x01a5, B:56:0x01c5] A[DONT_GENERATE, DONT_INLINE]
      0x01c7: PHI (r11v16 java.util.ArrayList) = (r11v13 java.util.ArrayList), (r11v18 java.util.ArrayList) binds: [B:52:0x01a5, B:56:0x01c5] A[DONT_GENERATE, DONT_INLINE]
      0x01c7: PHI (r12v11 java.util.Set) = (r12v7 java.util.Set), (r12v13 java.util.Set) binds: [B:52:0x01a5, B:56:0x01c5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:60:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:64:0x01fb A[PHI: r2 r3 r4 r5 r11 r12 r13
      0x01fb: PHI (r2v34 boolean) = (r2v25 boolean), (r2v35 boolean) binds: [B:59:0x01d7, B:63:0x01f9] A[DONT_GENERATE, DONT_INLINE]
      0x01fb: PHI (r3v20 boolean) = (r3v11 boolean), (r3v21 boolean) binds: [B:59:0x01d7, B:63:0x01f9] A[DONT_GENERATE, DONT_INLINE]
      0x01fb: PHI (r4v25 boolean) = (r4v16 boolean), (r4v26 boolean) binds: [B:59:0x01d7, B:63:0x01f9] A[DONT_GENERATE, DONT_INLINE]
      0x01fb: PHI (r5v27 gpj) = (r5v18 gpj), (r5v28 gpj) binds: [B:59:0x01d7, B:63:0x01f9] A[DONT_GENERATE, DONT_INLINE]
      0x01fb: PHI (r11v26 java.util.List) = (r11v15 java.util.List), (r11v27 java.util.List) binds: [B:59:0x01d7, B:63:0x01f9] A[DONT_GENERATE, DONT_INLINE]
      0x01fb: PHI (r12v18 java.util.ArrayList) = (r12v10 java.util.ArrayList), (r12v19 java.util.ArrayList) binds: [B:59:0x01d7, B:63:0x01f9] A[DONT_GENERATE, DONT_INLINE]
      0x01fb: PHI (r13v7 java.util.Set) = (r13v3 java.util.Set), (r13v8 java.util.Set) binds: [B:59:0x01d7, B:63:0x01f9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:68:0x0212  */
    /* JADX WARN: Code duplicated, block: B:70:0x021e  */
    /* JADX WARN: Code duplicated, block: B:71:0x0227  */
    /* JADX WARN: Code duplicated, block: B:75:0x0230  */
    /* JADX WARN: Code duplicated, block: B:77:0x024b  */
    /* JADX WARN: Code duplicated, block: B:80:0x0258  */
    /* JADX WARN: Code duplicated, block: B:81:0x0261  */
    /* JADX WARN: Code duplicated, block: B:83:0x027c  */
    /* JADX WARN: Code duplicated, block: B:86:0x028c  */
    /* JADX WARN: Code duplicated, block: B:88:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code duplicated, block: B:90:0x02b8 A[PHI: r1 r2 r3 r4 r5 r8
      0x02b8: PHI (r1v8 int) = (r1v6 int), (r1v6 int), (r1v9 int) binds: [B:85:0x028a, B:89:0x02b6, B:15:0x0041] A[DONT_GENERATE, DONT_INLINE]
      0x02b8: PHI (r2v42 boolean) = (r2v40 boolean), (r2v40 boolean), (r2v44 boolean) binds: [B:85:0x028a, B:89:0x02b6, B:15:0x0041] A[DONT_GENERATE, DONT_INLINE]
      0x02b8: PHI (r3v28 boolean) = (r3v26 boolean), (r3v26 boolean), (r3v29 boolean) binds: [B:85:0x028a, B:89:0x02b6, B:15:0x0041] A[DONT_GENERATE, DONT_INLINE]
      0x02b8: PHI (r4v33 boolean) = (r4v31 boolean), (r4v31 boolean), (r4v34 boolean) binds: [B:85:0x028a, B:89:0x02b6, B:15:0x0041] A[DONT_GENERATE, DONT_INLINE]
      0x02b8: PHI (r5v37 gpj) = (r5v34 gpj), (r5v34 gpj), (r5v39 gpj) binds: [B:85:0x028a, B:89:0x02b6, B:15:0x0041] A[DONT_GENERATE, DONT_INLINE]
      0x02b8: PHI (r8v5 java.util.Set) = (r8v4 java.util.Set), (r8v4 java.util.Set), (r8v10 java.util.Set) binds: [B:85:0x028a, B:89:0x02b6, B:15:0x0041] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:92:0x02bc  */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x019d, code lost:
    
        if (r0 != r7) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x01bd, code lost:
    
        if (r0 != r7) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x01f1, code lost:
    
        if (r0 != r7) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x02de, code lost:
    
        if (r9.b(r8, r6) == r7) goto L95;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(boolean r23, defpackage.la3 r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 846
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gqj.e(boolean, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00ee A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:52:0x010d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(boolean z, la3 la3Var) throws Throwable {
        npj npjVar;
        t4a t4aVar;
        k3b k3bVar;
        j1d j1dVar;
        sv2 sv2Var;
        j1d j1dVar2;
        Throwable th;
        oca ocaVar;
        i18 i18Var;
        Boolean boolValueOf;
        oca ocaVar2;
        i18 i18Var2;
        if (la3Var instanceof npj) {
            npjVar = (npj) la3Var;
            int i = npjVar.B;
            if ((i & Integer.MIN_VALUE) != 0) {
                npjVar.B = i - Integer.MIN_VALUE;
            } else {
                npjVar = new npj(this, la3Var);
            }
        } else {
            npjVar = new npj(this, la3Var);
        }
        Object obj = npjVar.z;
        int i2 = npjVar.B;
        Object obj2 = jc3.q;
        try {
            if (i2 == 0) {
                d26.N(obj);
                t4aVar = this.j;
                npjVar.w = t4aVar;
                npjVar.v = z;
                npjVar.B = 1;
                if (t4aVar.c(npjVar) != obj2) {
                }
                return obj2;
            }
            if (i2 == 1) {
                z = npjVar.v;
                t4aVar = (t4a) npjVar.w;
                d26.N(obj);
            } else {
                if (i2 == 2) {
                    d26.N(obj);
                    return obj;
                }
                if (i2 != 3) {
                    if (i2 == 4) {
                        Boolean bool = (Boolean) npjVar.y;
                        d26.N(obj);
                        return bool;
                    }
                    if (i2 != 5) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Throwable th2 = (Throwable) npjVar.y;
                    d26.N(obj);
                    throw th2;
                }
                z = npjVar.v;
                j1dVar = (j1d) npjVar.y;
                j1dVar2 = npjVar.x;
                sv2Var = (sv2) npjVar.w;
                try {
                    d26.N(obj);
                    j1dVar.q = ((Boolean) obj).booleanValue();
                    boolValueOf = Boolean.valueOf(j1dVar2.q);
                    ocaVar2 = oca.t;
                    i18Var2 = new i18(this, sv2Var, j1dVar2, (ja3) null);
                    npjVar.w = null;
                    npjVar.x = null;
                    npjVar.y = boolValueOf;
                    npjVar.v = z;
                    npjVar.B = 4;
                    if (i53.T(ocaVar2, i18Var2, npjVar) != obj2) {
                        return boolValueOf;
                    }
                    return obj2;
                } catch (Throwable th3) {
                    th = th3;
                    ocaVar = oca.t;
                    i18Var = new i18(this, sv2Var, j1dVar2, (ja3) null);
                    npjVar.w = null;
                    npjVar.x = null;
                    npjVar.y = th;
                    npjVar.v = z;
                    npjVar.B = 5;
                    if (i53.T(ocaVar, i18Var, npjVar) != obj2) {
                        throw th;
                    }
                }
            }
            sv2 sv2Var2 = this.k;
            if (sv2Var2 != null) {
                k3bVar = new k3b(null, sv2Var2);
            } else {
                sv2 sv2VarA = e77.a();
                this.k = sv2VarA;
                k3bVar = new k3b(sv2VarA, null);
            }
            t4aVar.g(null);
            sv2 sv2Var3 = (sv2) k3bVar.q;
            sv2 sv2Var4 = (sv2) k3bVar.t;
            if (sv2Var4 != null) {
                npjVar.w = null;
                npjVar.v = z;
                npjVar.B = 2;
                Object objC = sv2Var4.C(npjVar);
                if (objC != obj2) {
                    return objC;
                }
            } else {
                j1dVar = new j1d();
                try {
                    npjVar.w = sv2Var3;
                    npjVar.x = j1dVar;
                    npjVar.y = j1dVar;
                    npjVar.v = z;
                    npjVar.B = 3;
                    Object objH = h(z, npjVar);
                    if (objH != obj2) {
                        sv2Var = sv2Var3;
                        obj = objH;
                        j1dVar2 = j1dVar;
                        j1dVar.q = ((Boolean) obj).booleanValue();
                        boolValueOf = Boolean.valueOf(j1dVar2.q);
                        ocaVar2 = oca.t;
                        i18Var2 = new i18(this, sv2Var, j1dVar2, (ja3) null);
                        npjVar.w = null;
                        npjVar.x = null;
                        npjVar.y = boolValueOf;
                        npjVar.v = z;
                        npjVar.B = 4;
                        if (i53.T(ocaVar2, i18Var2, npjVar) != obj2) {
                            return boolValueOf;
                        }
                    }
                } catch (Throwable th4) {
                    sv2Var = sv2Var3;
                    j1dVar2 = j1dVar;
                    th = th4;
                    ocaVar = oca.t;
                    i18Var = new i18(this, sv2Var, j1dVar2, (ja3) null);
                    npjVar.w = null;
                    npjVar.x = null;
                    npjVar.y = th;
                    npjVar.v = z;
                    npjVar.B = 5;
                    if (i53.T(ocaVar, i18Var, npjVar) != obj2) {
                        throw th;
                    }
                }
            }
            return obj2;
        } catch (Throwable th5) {
            t4aVar.g(null);
            throw th5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:112:0x036e  */
    /* JADX WARN: Code duplicated, block: B:114:0x0376  */
    /* JADX WARN: Code duplicated, block: B:116:0x037e  */
    /* JADX WARN: Code duplicated, block: B:117:0x0389  */
    /* JADX WARN: Code duplicated, block: B:164:0x029b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x0221  */
    /* JADX WARN: Code duplicated, block: B:64:0x023e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:69:0x0257  */
    /* JADX WARN: Code duplicated, block: B:71:0x027f  */
    /* JADX WARN: Code duplicated, block: B:76:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v35, types: [java.util.ArrayList, java.util.Map, java.util.Set] */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:76:0x02c4 -> B:77:0x02d4). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object g(boolean r33, java.util.Set r34, boolean r35, defpackage.la3 r36) {
        /*
            Method dump skipped, instruction units count: 1252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gqj.g(boolean, java.util.Set, boolean, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:157:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:159:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:163:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:165:0x0314  */
    /* JADX WARN: Code duplicated, block: B:167:0x0317  */
    /* JADX WARN: Code duplicated, block: B:169:0x031b  */
    /* JADX WARN: Code duplicated, block: B:171:0x031e  */
    /* JADX WARN: Code duplicated, block: B:173:0x033c  */
    /* JADX WARN: Code duplicated, block: B:177:0x0354 A[LOOP:0: B:175:0x034e->B:177:0x0354, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:180:0x0374 A[LOOP:1: B:179:0x0372->B:180:0x0374, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:183:0x038e  */
    /* JADX WARN: Code duplicated, block: B:185:0x03af  */
    /* JADX WARN: Code duplicated, block: B:188:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:190:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:192:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:194:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:219:0x02e8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:29:0x00be  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:36:0x00db A[Catch: o9e -> 0x0418, IOException -> 0x0431, TRY_ENTER, TRY_LEAVE, TryCatch #1 {IOException -> 0x0431, blocks: (B:21:0x0090, B:36:0x00db, B:30:0x00bf), top: B:212:0x0036 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00de A[Catch: IOException -> 0x0414, o9e -> 0x0418, TRY_ENTER, TryCatch #0 {IOException -> 0x0414, blocks: (B:34:0x00d3, B:38:0x00de, B:41:0x00ef, B:31:0x00c1), top: B:210:0x00c1 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:43:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:46:0x010d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0124 A[LOOP:5: B:48:0x011e->B:50:0x0124, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:53:0x014e  */
    /* JADX WARN: Code duplicated, block: B:56:0x0163  */
    /* JADX WARN: Code duplicated, block: B:60:0x0173 A[LOOP:2: B:58:0x016d->B:60:0x0173, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:64:0x0192  */
    /* JADX WARN: Code duplicated, block: B:66:0x019e  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x03b0, code lost:
    
        if (r11 != r5) goto L187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x040e, code lost:
    
        if (r10.d(r6, r3) == r5) goto L197;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8, types: [java.util.ArrayList, java.util.HashSet, java.util.List, o37] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(boolean r34, defpackage.la3 r35) {
        /*
            Method dump skipped, instruction units count: 1122
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gqj.h(boolean, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable i(la3 la3Var) {
        qpj qpjVar;
        if (la3Var instanceof qpj) {
            qpjVar = (qpj) la3Var;
            int i = qpjVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                qpjVar.x = i - Integer.MIN_VALUE;
            } else {
                qpjVar = new qpj(this, la3Var);
            }
        } else {
            qpjVar = new qpj(this, la3Var);
        }
        Object objE = qpjVar.v;
        int i2 = qpjVar.x;
        if (i2 == 0) {
            d26.N(objE);
            qpjVar.x = 1;
            objE = this.a.e(qpjVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objE);
        }
        pbd pbdVar = (pbd) objE;
        if (!pbdVar.a()) {
            return null;
        }
        Iterable iterable = (List) pbdVar.d;
        if (iterable == null) {
            iterable = mp4.q;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (((kmj) obj).u()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0055 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:18:0x0056  */
    /* JADX WARN: Code duplicated, block: B:23:0x0069  */
    /* JADX WARN: Code duplicated, block: B:25:0x006d  */
    /* JADX WARN: Code duplicated, block: B:27:0x0080  */
    /* JADX WARN: Code duplicated, block: B:30:0x0087  */
    /* JADX WARN: Code duplicated, block: B:32:0x008b  */
    /* JADX WARN: Code duplicated, block: B:34:0x0097  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0056 -> B:19:0x0057). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object j(long r11, defpackage.la3 r13) {
        /*
            Method dump skipped, instruction units count: 203
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gqj.j(long, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object k(long j, la3 la3Var) {
        spj spjVar;
        String str = this.i.a;
        if (la3Var instanceof spj) {
            spjVar = (spj) la3Var;
            int i = spjVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                spjVar.y = i - Integer.MIN_VALUE;
            } else {
                spjVar = new spj(this, la3Var);
            }
        } else {
            spjVar = new spj(this, la3Var);
        }
        Object objB = spjVar.w;
        int i2 = spjVar.y;
        try {
            if (i2 == 0) {
                d26.N(objB);
                erj erjVar = this.a;
                spjVar.v = j;
                spjVar.y = 1;
                objB = erjVar.b(j, spjVar);
                jc3 jc3Var = jc3.q;
                if (objB == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                long j2 = spjVar.v;
                d26.N(objB);
            }
            pbd pbdVar = (pbd) objB;
            if (pbdVar.a()) {
                kmj kmjVar = (kmj) pbdVar.d;
                if (kmjVar != null) {
                    return new cpj(kmjVar);
                }
            } else {
                int i3 = pbdVar.a;
                if (i3 == 403 || i3 == 404) {
                    return dpj.a;
                }
            }
        } catch (IOException e) {
            leg.X0(str, null, b3.l(j, "Liked list ", " unreadable: ", e.getMessage()), false);
        } catch (o9e e2) {
            leg.X0(str, null, b3.l(j, "Liked list ", " unreadable: ", e2.getMessage()), false);
        }
        return epj.a;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object l(long j, int i, int i2, la3 la3Var) {
        tpj tpjVar;
        Integer numG0;
        if (la3Var instanceof tpj) {
            tpjVar = (tpj) la3Var;
            int i3 = tpjVar.z;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                tpjVar.z = i3 - Integer.MIN_VALUE;
            } else {
                tpjVar = new tpj(this, la3Var);
            }
        } else {
            tpjVar = new tpj(this, la3Var);
        }
        tpj tpjVar2 = tpjVar;
        Object objC = tpjVar2.x;
        int i4 = tpjVar2.z;
        int iIntValue = 1;
        try {
            if (i4 == 0) {
                d26.N(objC);
                erj erjVar = this.a;
                tpjVar2.v = j;
                tpjVar2.w = i;
                tpjVar2.z = 1;
                objC = erj.c(erjVar, j, i, i2, tpjVar2);
                jc3 jc3Var = jc3.q;
                if (objC == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i4 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i = tpjVar2.w;
                j = tpjVar2.v;
                d26.N(objC);
            }
            pbd pbdVar = (pbd) objC;
            boolean zA = pbdVar.a();
            ubd ubdVar = pbdVar.c;
            if (!zA) {
                return new hpj(bjb.s(fk2.p(i, j, "list ", " page "), ": HTTP ", pbdVar.a));
            }
            List list = (List) pbdVar.d;
            if (list == null) {
                list = mp4.q;
            }
            String strA = ubdVar.a("X-Pagination-Page-Count");
            if (strA != null && (numG0 = edg.G0(10, strA)) != null) {
                iIntValue = numG0.intValue();
            }
            String strA2 = ubdVar.a("X-Pagination-Item-Count");
            return new ipj(iIntValue, strA2 != null ? edg.G0(10, strA2) : null, list);
        } catch (IOException e) {
            return new hpj(tb2.q(fk2.p(i, j, "list ", " page "), ": ", e.getMessage()));
        } catch (o9e e2) {
            return new hpj(tb2.q(fk2.p(i, j, "list ", " page "), " unreadable: ", e2.getMessage()));
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object m(long j, la3 la3Var) {
        upj upjVar;
        if (la3Var instanceof upj) {
            upjVar = (upj) la3Var;
            int i = upjVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                upjVar.x = i - Integer.MIN_VALUE;
            } else {
                upjVar = new upj(this, la3Var);
            }
        } else {
            upjVar = new upj(this, la3Var);
        }
        upj upjVar2 = upjVar;
        Object objL = upjVar2.v;
        int i2 = upjVar2.x;
        if (i2 == 0) {
            d26.N(objL);
            upjVar2.x = 1;
            objL = l(j, 1, 4, upjVar2);
            Object obj = jc3.q;
            if (objL == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objL);
        }
        jpj jpjVar = (jpj) objL;
        if (jpjVar instanceof hpj) {
            return new wkj(((hpj) jpjVar).a());
        }
        if (jpjVar instanceof ipj) {
            return new xkj(((ipj) jpjVar).c());
        }
        qp3.c();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x035c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:101:0x035e  */
    /* JADX WARN: Code duplicated, block: B:103:0x0363  */
    /* JADX WARN: Code duplicated, block: B:106:0x036e  */
    /* JADX WARN: Code duplicated, block: B:109:0x0376  */
    /* JADX WARN: Code duplicated, block: B:112:0x0380  */
    /* JADX WARN: Code duplicated, block: B:115:0x038a  */
    /* JADX WARN: Code duplicated, block: B:118:0x0396  */
    /* JADX WARN: Code duplicated, block: B:121:0x039e  */
    /* JADX WARN: Code duplicated, block: B:124:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:127:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:130:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:133:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:136:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:139:0x03da  */
    /* JADX WARN: Code duplicated, block: B:142:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:148:0x0438  */
    /* JADX WARN: Code duplicated, block: B:157:0x030a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:161:0x02f5 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:165:0x0400 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:168:0x0346 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:179:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:180:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x01b0 A[LOOP:5: B:50:0x01aa->B:52:0x01b0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:56:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:60:0x020e A[LOOP:4: B:58:0x0208->B:60:0x020e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:63:0x0267  */
    /* JADX WARN: Code duplicated, block: B:66:0x027b  */
    /* JADX WARN: Code duplicated, block: B:67:0x027d  */
    /* JADX WARN: Code duplicated, block: B:69:0x0280 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:84:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:87:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code duplicated, block: B:95:0x032c A[LOOP:2: B:94:0x032a->B:95:0x032c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:98:0x0348  */
    /* JADX WARN: Instruction removed from duplicated block: B:52:0x01b0, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:60:0x020e, please report this as an issue */
    public final Object n(la3 la3Var, String str, List list, boolean z, boolean z2) {
        vpj vpjVar;
        boolean z3;
        ArrayList arrayList;
        int i;
        boolean z4;
        List list2;
        ArrayList arrayList2;
        LinkedHashMap linkedHashMap;
        String str2;
        int i2;
        HashSet hashSet;
        HashSet hashSet2;
        Iterator it;
        HashSet hashSet3;
        List list3;
        LinkedHashMap linkedHashMap2;
        HashSet hashSet4;
        boolean z5;
        String str3;
        ArrayList arrayList3;
        HashSet hashSet5;
        Iterator it2;
        boolean z6;
        jc3 jc3Var;
        int i3;
        List list4;
        String str4;
        HashSet hashSet6;
        boolean z7;
        HashSet hashSet7;
        LinkedHashMap linkedHashMap3;
        boolean z8;
        HashSet hashSet8;
        boolean z9;
        boolean z10;
        int i4;
        jc3 jc3Var2;
        List list5;
        List list6;
        String strB;
        ArrayList arrayList4;
        int size;
        int i5;
        ArrayList arrayList5;
        int size2;
        int i6;
        ArrayList arrayList6;
        int size3;
        int i7;
        wpj wpjVar;
        jc3 jc3Var3;
        List list7;
        ArrayList arrayList7;
        ArrayList arrayList8;
        xrj xrjVar;
        pb8 pb8Var;
        pb8 pb8VarA;
        long jI;
        String strD;
        String strH;
        String strE;
        String strJ;
        Integer numK;
        Integer numM;
        String strB2;
        Integer numN;
        Integer numL;
        Integer numA;
        String strF;
        String strG;
        xrj xrjVar2;
        String str5 = str;
        if (la3Var instanceof vpj) {
            vpjVar = (vpj) la3Var;
            int i8 = vpjVar.K;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                vpjVar.K = i8 - Integer.MIN_VALUE;
            } else {
                vpjVar = new vpj(this, la3Var);
            }
        } else {
            vpjVar = new vpj(this, la3Var);
        }
        vpj vpjVar2 = vpjVar;
        Object objS = vpjVar2.I;
        int i9 = vpjVar2.K;
        utg utgVar = this.c;
        jc3 jc3Var4 = jc3.q;
        if (i9 == 0) {
            d26.N(objS);
            Set set = wnj.a;
            ArrayList arrayList9 = new ArrayList();
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                xrj xrjVarF = wnj.f((wmj) it3.next());
                if (xrjVarF != null) {
                    arrayList9.add(xrjVarF);
                }
            }
            int size4 = list.size() - arrayList9.size();
            if (size4 > 0) {
                leg.X0(this.i.a, null, tb2.n("List ", str5, ": ", size4, " remote rows of a type this build does not know"), false);
            }
            vpjVar2.v = str5;
            vpjVar2.w = arrayList9;
            z3 = z;
            vpjVar2.F = z3;
            vpjVar2.G = z2;
            vpjVar2.H = size4;
            vpjVar2.K = 1;
            Object objC = this.e.c(str5, vpjVar2);
            if (objC != jc3Var4) {
                arrayList = arrayList9;
                objS = objC;
                i = size4;
                z4 = z2;
            }
            return jc3Var4;
        }
        if (i9 == 1) {
            int i10 = vpjVar2.H;
            z4 = vpjVar2.G;
            z3 = vpjVar2.F;
            ArrayList arrayList10 = vpjVar2.w;
            String str6 = vpjVar2.v;
            d26.N(objS);
            i = i10;
            str5 = str6;
            arrayList = arrayList10;
        } else {
            if (i9 == 2) {
                i2 = vpjVar2.H;
                z4 = vpjVar2.G;
                z3 = vpjVar2.F;
                hashSet = vpjVar2.z;
                linkedHashMap = vpjVar2.y;
                list2 = vpjVar2.x;
                arrayList2 = vpjVar2.w;
                str2 = vpjVar2.v;
                d26.N(objS);
                hashSet2 = new HashSet();
                it = ((Iterable) objS).iterator();
                while (it.hasNext()) {
                    ebb ebbVar = (ebb) it.next();
                    Iterator it4 = it;
                    hashSet2.add(ebbVar.b() + ":" + ebbVar.a());
                    it = it4;
                }
                vpjVar2.v = str2;
                vpjVar2.w = arrayList2;
                vpjVar2.x = list2;
                vpjVar2.y = linkedHashMap;
                vpjVar2.z = hashSet;
                vpjVar2.A = hashSet2;
                vpjVar2.F = z3;
                vpjVar2.G = z4;
                vpjVar2.H = i2;
                vpjVar2.K = 3;
                objS = utgVar.s(str2, vpjVar2);
                if (objS != jc3Var4) {
                    LinkedHashMap linkedHashMap4 = linkedHashMap;
                    hashSet3 = hashSet;
                    list3 = list2;
                    linkedHashMap2 = linkedHashMap4;
                    hashSet4 = hashSet2;
                    z5 = z3;
                    str3 = str2;
                    arrayList3 = arrayList2;
                    hashSet5 = new HashSet();
                    it2 = ((Iterable) objS).iterator();
                    while (it2.hasNext()) {
                        ebb ebbVar2 = (ebb) it2.next();
                        Iterator it5 = it2;
                        hashSet5.add(ebbVar2.b() + ":" + ebbVar2.a());
                        it2 = it5;
                        jc3Var4 = jc3Var4;
                    }
                    vpjVar2.v = str3;
                    vpjVar2.w = arrayList3;
                    vpjVar2.x = list3;
                    vpjVar2.y = linkedHashMap2;
                    vpjVar2.z = hashSet3;
                    vpjVar2.A = hashSet4;
                    vpjVar2.B = hashSet5;
                    vpjVar2.F = z5;
                    vpjVar2.G = z4;
                    vpjVar2.H = i2;
                    vpjVar2.K = 4;
                    z6 = false;
                    objS = leg.M0(vpjVar2, new sse(str3, null, (byte) 17), utgVar.a, true, false);
                    jc3Var = jc3Var4;
                    if (objS == jc3Var) {
                        return jc3Var;
                    }
                    HashSet hashSet9 = hashSet3;
                    i3 = i2;
                    list4 = list3;
                    str4 = str3;
                    hashSet6 = hashSet5;
                    z7 = z5;
                    hashSet7 = hashSet4;
                    linkedHashMap3 = linkedHashMap2;
                    z8 = z4;
                    hashSet8 = hashSet9;
                    if (((Number) objS).intValue() > 0) {
                        z9 = true;
                    } else {
                        z9 = z6;
                    }
                    if (z7) {
                        z10 = z9;
                        i4 = i3;
                        jc3Var2 = jc3Var;
                        list5 = mp4.q;
                    } else {
                        z10 = z9;
                        i4 = i3;
                        jc3Var2 = jc3Var;
                        list5 = mp4.q;
                    }
                    list6 = list5;
                    gu3 gu3Var = gu3.a;
                    strB = gu3.B();
                    arrayList4 = new ArrayList();
                    size = arrayList3.size();
                    i5 = 0;
                    while (i5 < size) {
                        Object obj = arrayList3.get(i5);
                        i5++;
                        xrjVar2 = (xrj) obj;
                        if (linkedHashMap3.containsKey(xrjVar2.c())) {
                        }
                    }
                    arrayList5 = new ArrayList(rl2.t0(arrayList4, 10));
                    size2 = arrayList4.size();
                    i6 = 0;
                    while (i6 < size2) {
                        Object obj2 = arrayList4.get(i6);
                        i6++;
                        arrayList5.add(((xrj) obj2).o(str4, strB));
                    }
                    arrayList6 = new ArrayList();
                    size3 = arrayList3.size();
                    i7 = 0;
                    while (i7 < size3) {
                        Object obj3 = arrayList3.get(i7);
                        i7++;
                        xrjVar = (xrj) obj3;
                        pb8Var = (pb8) linkedHashMap3.get(xrjVar.c());
                        if (pb8Var == null) {
                            pb8VarA = null;
                        } else {
                            if (z10) {
                                jI = pb8Var.o;
                            } else {
                                jI = xrjVar.i();
                            }
                            long j = jI;
                            strD = xrjVar.d();
                            if (strD == null) {
                                strD = pb8Var.p;
                            }
                            String str7 = strD;
                            strH = pb8Var.f;
                            if (strH == null) {
                                strH = xrjVar.h();
                            }
                            String str8 = strH;
                            strE = pb8Var.h;
                            if (strE == null) {
                                strE = xrjVar.e();
                            }
                            String str9 = strE;
                            strJ = pb8Var.j;
                            if (strJ == null) {
                                strJ = xrjVar.j();
                            }
                            String str10 = strJ;
                            numK = xrjVar.k();
                            if (numK == null) {
                                numK = pb8Var.k;
                            }
                            Integer num = numK;
                            numM = pb8Var.r;
                            if (numM == null) {
                                numM = xrjVar.m();
                            }
                            Integer num2 = numM;
                            strB2 = pb8Var.q;
                            if (strB2 == null) {
                                strB2 = xrjVar.b();
                            }
                            String str11 = strB2;
                            numN = pb8Var.t;
                            if (numN == null) {
                                numN = xrjVar.n();
                            }
                            Integer num3 = numN;
                            numL = pb8Var.l;
                            if (numL == null) {
                                numL = xrjVar.l();
                            }
                            Integer num4 = numL;
                            numA = pb8Var.m;
                            if (numA == null) {
                                numA = xrjVar.a();
                            }
                            Integer num5 = numA;
                            strF = pb8Var.v;
                            if (strF == null) {
                                strF = xrjVar.f();
                            }
                            String str12 = strF;
                            strG = pb8Var.x;
                            if (strG == null) {
                                strG = xrjVar.g();
                            }
                            pb8VarA = pb8.a(pb8Var, str8, str9, null, str10, num, num4, num5, j, str7, str11, num2, null, num3, false, str12, strG, 5513567);
                            if (pb8VarA.equals(linkedHashMap3.get(xrjVar.c()))) {
                                pb8VarA = null;
                            }
                        }
                        if (pb8VarA != null) {
                            arrayList6.add(pb8VarA);
                        }
                    }
                    wpjVar = new wpj(list6, arrayList6, this, arrayList5, str4, null);
                    vpjVar2.v = null;
                    vpjVar2.w = null;
                    vpjVar2.x = null;
                    vpjVar2.y = null;
                    vpjVar2.z = null;
                    vpjVar2.A = null;
                    vpjVar2.B = null;
                    vpjVar2.C = list6;
                    vpjVar2.D = arrayList5;
                    vpjVar2.E = arrayList6;
                    vpjVar2.F = z7;
                    vpjVar2.G = z8;
                    vpjVar2.H = i4;
                    vpjVar2.K = 5;
                    jc3Var3 = jc3Var2;
                    if (this.h.a(vpjVar2, wpjVar) == jc3Var3) {
                        return jc3Var3;
                    }
                    list7 = list6;
                    arrayList7 = arrayList6;
                    arrayList8 = arrayList5;
                }
                return jc3Var4;
            }
            if (i9 == 3) {
                i2 = vpjVar2.H;
                z4 = vpjVar2.G;
                z3 = vpjVar2.F;
                HashSet hashSet10 = vpjVar2.A;
                HashSet hashSet11 = vpjVar2.z;
                LinkedHashMap linkedHashMap5 = vpjVar2.y;
                List list8 = vpjVar2.x;
                arrayList2 = vpjVar2.w;
                str2 = vpjVar2.v;
                d26.N(objS);
                hashSet4 = hashSet10;
                list3 = list8;
                linkedHashMap2 = linkedHashMap5;
                hashSet3 = hashSet11;
                z5 = z3;
                str3 = str2;
                arrayList3 = arrayList2;
                hashSet5 = new HashSet();
                it2 = ((Iterable) objS).iterator();
                while (it2.hasNext()) {
                    ebb ebbVar3 = (ebb) it2.next();
                    Iterator it6 = it2;
                    hashSet5.add(ebbVar3.b() + ":" + ebbVar3.a());
                    it2 = it6;
                    jc3Var4 = jc3Var4;
                }
                vpjVar2.v = str3;
                vpjVar2.w = arrayList3;
                vpjVar2.x = list3;
                vpjVar2.y = linkedHashMap2;
                vpjVar2.z = hashSet3;
                vpjVar2.A = hashSet4;
                vpjVar2.B = hashSet5;
                vpjVar2.F = z5;
                vpjVar2.G = z4;
                vpjVar2.H = i2;
                vpjVar2.K = 4;
                z6 = false;
                objS = leg.M0(vpjVar2, new sse(str3, null, (byte) 17), utgVar.a, true, false);
                jc3Var = jc3Var4;
                if (objS == jc3Var) {
                    return jc3Var;
                }
                HashSet hashSet12 = hashSet3;
                i3 = i2;
                list4 = list3;
                str4 = str3;
                hashSet6 = hashSet5;
                z7 = z5;
                hashSet7 = hashSet4;
                linkedHashMap3 = linkedHashMap2;
                z8 = z4;
                hashSet8 = hashSet12;
                if (((Number) objS).intValue() > 0) {
                    z9 = true;
                } else {
                    z9 = z6;
                }
                if (z7) {
                    z10 = z9;
                    i4 = i3;
                    jc3Var2 = jc3Var;
                    list5 = mp4.q;
                } else {
                    z10 = z9;
                    i4 = i3;
                    jc3Var2 = jc3Var;
                    list5 = mp4.q;
                }
                list6 = list5;
                gu3 gu3Var2 = gu3.a;
                strB = gu3.B();
                arrayList4 = new ArrayList();
                size = arrayList3.size();
                i5 = 0;
                while (i5 < size) {
                    Object obj4 = arrayList3.get(i5);
                    i5++;
                    xrjVar2 = (xrj) obj4;
                    if (linkedHashMap3.containsKey(xrjVar2.c())) {
                    }
                }
                arrayList5 = new ArrayList(rl2.t0(arrayList4, 10));
                size2 = arrayList4.size();
                i6 = 0;
                while (i6 < size2) {
                    Object obj5 = arrayList4.get(i6);
                    i6++;
                    arrayList5.add(((xrj) obj5).o(str4, strB));
                }
                arrayList6 = new ArrayList();
                size3 = arrayList3.size();
                i7 = 0;
                while (i7 < size3) {
                    Object obj6 = arrayList3.get(i7);
                    i7++;
                    xrjVar = (xrj) obj6;
                    pb8Var = (pb8) linkedHashMap3.get(xrjVar.c());
                    if (pb8Var == null) {
                        pb8VarA = null;
                    } else {
                        if (z10) {
                            jI = pb8Var.o;
                        } else {
                            jI = xrjVar.i();
                        }
                        long j2 = jI;
                        strD = xrjVar.d();
                        if (strD == null) {
                            strD = pb8Var.p;
                        }
                        String str13 = strD;
                        strH = pb8Var.f;
                        if (strH == null) {
                            strH = xrjVar.h();
                        }
                        String str14 = strH;
                        strE = pb8Var.h;
                        if (strE == null) {
                            strE = xrjVar.e();
                        }
                        String str15 = strE;
                        strJ = pb8Var.j;
                        if (strJ == null) {
                            strJ = xrjVar.j();
                        }
                        String str16 = strJ;
                        numK = xrjVar.k();
                        if (numK == null) {
                            numK = pb8Var.k;
                        }
                        Integer num6 = numK;
                        numM = pb8Var.r;
                        if (numM == null) {
                            numM = xrjVar.m();
                        }
                        Integer num7 = numM;
                        strB2 = pb8Var.q;
                        if (strB2 == null) {
                            strB2 = xrjVar.b();
                        }
                        String str17 = strB2;
                        numN = pb8Var.t;
                        if (numN == null) {
                            numN = xrjVar.n();
                        }
                        Integer num8 = numN;
                        numL = pb8Var.l;
                        if (numL == null) {
                            numL = xrjVar.l();
                        }
                        Integer num9 = numL;
                        numA = pb8Var.m;
                        if (numA == null) {
                            numA = xrjVar.a();
                        }
                        Integer num10 = numA;
                        strF = pb8Var.v;
                        if (strF == null) {
                            strF = xrjVar.f();
                        }
                        String str18 = strF;
                        strG = pb8Var.x;
                        if (strG == null) {
                            strG = xrjVar.g();
                        }
                        pb8VarA = pb8.a(pb8Var, str14, str15, null, str16, num6, num9, num10, j2, str13, str17, num7, null, num8, false, str18, strG, 5513567);
                        if (pb8VarA.equals(linkedHashMap3.get(xrjVar.c()))) {
                            pb8VarA = null;
                        }
                    }
                    if (pb8VarA != null) {
                        arrayList6.add(pb8VarA);
                    }
                }
                wpjVar = new wpj(list6, arrayList6, this, arrayList5, str4, null);
                vpjVar2.v = null;
                vpjVar2.w = null;
                vpjVar2.x = null;
                vpjVar2.y = null;
                vpjVar2.z = null;
                vpjVar2.A = null;
                vpjVar2.B = null;
                vpjVar2.C = list6;
                vpjVar2.D = arrayList5;
                vpjVar2.E = arrayList6;
                vpjVar2.F = z7;
                vpjVar2.G = z8;
                vpjVar2.H = i4;
                vpjVar2.K = 5;
                jc3Var3 = jc3Var2;
                if (this.h.a(vpjVar2, wpjVar) == jc3Var3) {
                    return jc3Var3;
                }
                list7 = list6;
                arrayList7 = arrayList6;
                arrayList8 = arrayList5;
            } else if (i9 == 4) {
                int i11 = vpjVar2.H;
                boolean z11 = vpjVar2.G;
                boolean z12 = vpjVar2.F;
                HashSet hashSet13 = vpjVar2.B;
                HashSet hashSet14 = vpjVar2.A;
                HashSet hashSet15 = vpjVar2.z;
                LinkedHashMap linkedHashMap6 = vpjVar2.y;
                List list9 = vpjVar2.x;
                arrayList3 = vpjVar2.w;
                String str19 = vpjVar2.v;
                d26.N(objS);
                linkedHashMap3 = linkedHashMap6;
                z6 = false;
                z8 = z11;
                hashSet8 = hashSet15;
                i3 = i11;
                list4 = list9;
                str4 = str19;
                hashSet6 = hashSet13;
                z7 = z12;
                hashSet7 = hashSet14;
                jc3Var = jc3Var4;
                if (((Number) objS).intValue() > 0) {
                    z9 = true;
                } else {
                    z9 = z6;
                }
                if (z7 || i3 != 0) {
                    z10 = z9;
                    i4 = i3;
                    jc3Var2 = jc3Var;
                    list5 = mp4.q;
                } else {
                    ArrayList arrayList11 = new ArrayList();
                    Iterator it7 = list4.iterator();
                    while (it7.hasNext()) {
                        Object next = it7.next();
                        boolean z13 = z9;
                        pb8 pb8Var2 = (pb8) next;
                        Iterator it8 = it7;
                        jc3 jc3Var5 = jc3Var;
                        int i12 = i3;
                        String str20 = pb8Var2.c + ":" + pb8Var2.d;
                        if (!hashSet8.contains(str20) && (z8 || (!hashSet7.contains(str20) && pb8Var2.p != null))) {
                            arrayList11.add(next);
                        }
                        z9 = z13;
                        it7 = it8;
                        i3 = i12;
                        jc3Var = jc3Var5;
                    }
                    z10 = z9;
                    i4 = i3;
                    jc3Var2 = jc3Var;
                    list5 = arrayList11;
                }
                list6 = list5;
                gu3 gu3Var3 = gu3.a;
                strB = gu3.B();
                arrayList4 = new ArrayList();
                size = arrayList3.size();
                i5 = 0;
                while (i5 < size) {
                    Object obj7 = arrayList3.get(i5);
                    i5++;
                    xrjVar2 = (xrj) obj7;
                    if (linkedHashMap3.containsKey(xrjVar2.c()) && (z8 || !hashSet6.contains(xrjVar2.c()))) {
                        arrayList4.add(obj7);
                    }
                }
                arrayList5 = new ArrayList(rl2.t0(arrayList4, 10));
                size2 = arrayList4.size();
                i6 = 0;
                while (i6 < size2) {
                    Object obj8 = arrayList4.get(i6);
                    i6++;
                    arrayList5.add(((xrj) obj8).o(str4, strB));
                }
                arrayList6 = new ArrayList();
                size3 = arrayList3.size();
                i7 = 0;
                while (i7 < size3) {
                    Object obj9 = arrayList3.get(i7);
                    i7++;
                    xrjVar = (xrj) obj9;
                    pb8Var = (pb8) linkedHashMap3.get(xrjVar.c());
                    if (pb8Var == null) {
                        pb8VarA = null;
                    } else {
                        if (z10) {
                            jI = pb8Var.o;
                        } else {
                            jI = xrjVar.i();
                        }
                        long j3 = jI;
                        strD = xrjVar.d();
                        if (strD == null) {
                            strD = pb8Var.p;
                        }
                        String str110 = strD;
                        strH = pb8Var.f;
                        if (strH == null) {
                            strH = xrjVar.h();
                        }
                        String str111 = strH;
                        strE = pb8Var.h;
                        if (strE == null) {
                            strE = xrjVar.e();
                        }
                        String str112 = strE;
                        strJ = pb8Var.j;
                        if (strJ == null) {
                            strJ = xrjVar.j();
                        }
                        String str113 = strJ;
                        numK = xrjVar.k();
                        if (numK == null) {
                            numK = pb8Var.k;
                        }
                        Integer num11 = numK;
                        numM = pb8Var.r;
                        if (numM == null) {
                            numM = xrjVar.m();
                        }
                        Integer num12 = numM;
                        strB2 = pb8Var.q;
                        if (strB2 == null) {
                            strB2 = xrjVar.b();
                        }
                        String str114 = strB2;
                        numN = pb8Var.t;
                        if (numN == null) {
                            numN = xrjVar.n();
                        }
                        Integer num13 = numN;
                        numL = pb8Var.l;
                        if (numL == null) {
                            numL = xrjVar.l();
                        }
                        Integer num14 = numL;
                        numA = pb8Var.m;
                        if (numA == null) {
                            numA = xrjVar.a();
                        }
                        Integer num15 = numA;
                        strF = pb8Var.v;
                        if (strF == null) {
                            strF = xrjVar.f();
                        }
                        String str115 = strF;
                        strG = pb8Var.x;
                        if (strG == null) {
                            strG = xrjVar.g();
                        }
                        pb8VarA = pb8.a(pb8Var, str111, str112, null, str113, num11, num14, num15, j3, str110, str114, num12, null, num13, false, str115, strG, 5513567);
                        if (pb8VarA.equals(linkedHashMap3.get(xrjVar.c()))) {
                            pb8VarA = null;
                        }
                    }
                    if (pb8VarA != null) {
                        arrayList6.add(pb8VarA);
                    }
                }
                wpjVar = new wpj(list6, arrayList6, this, arrayList5, str4, null);
                vpjVar2.v = null;
                vpjVar2.w = null;
                vpjVar2.x = null;
                vpjVar2.y = null;
                vpjVar2.z = null;
                vpjVar2.A = null;
                vpjVar2.B = null;
                vpjVar2.C = list6;
                vpjVar2.D = arrayList5;
                vpjVar2.E = arrayList6;
                vpjVar2.F = z7;
                vpjVar2.G = z8;
                vpjVar2.H = i4;
                vpjVar2.K = 5;
                jc3Var3 = jc3Var2;
                if (this.h.a(vpjVar2, wpjVar) == jc3Var3) {
                    return jc3Var3;
                }
                list7 = list6;
                arrayList7 = arrayList6;
                arrayList8 = arrayList5;
            } else {
                if (i9 != 5) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                arrayList7 = vpjVar2.E;
                arrayList8 = vpjVar2.D;
                List list10 = (List) vpjVar2.C;
                d26.N(objS);
                list7 = list10;
            }
        }
        return new zxj(arrayList7.size() + list7.size() + arrayList8.size(), 4, null, true);
        list2 = (List) objS;
        int iQ = kk8.Q(rl2.t0(list2, 10));
        if (iQ < 16) {
            iQ = 16;
        }
        LinkedHashMap linkedHashMap7 = new LinkedHashMap(iQ);
        for (Iterator it9 = list2.iterator(); it9.hasNext(); it9 = it9) {
            Object next2 = it9.next();
            pb8 pb8Var3 = (pb8) next2;
            linkedHashMap7.put(pb8Var3.c + ":" + pb8Var3.d, next2);
        }
        HashSet hashSet16 = new HashSet();
        int size5 = arrayList.size();
        int i13 = 0;
        while (i13 < size5) {
            Object obj10 = arrayList.get(i13);
            i13++;
            hashSet16.add(((xrj) obj10).c());
        }
        vpjVar2.v = str5;
        vpjVar2.w = arrayList;
        vpjVar2.x = list2;
        vpjVar2.y = linkedHashMap7;
        vpjVar2.z = hashSet16;
        vpjVar2.F = z3;
        vpjVar2.G = z4;
        vpjVar2.H = i;
        vpjVar2.K = 2;
        Object objM = utgVar.m(str5, vpjVar2);
        if (objM != jc3Var4) {
            arrayList2 = arrayList;
            linkedHashMap = linkedHashMap7;
            str2 = str5;
            i2 = i;
            hashSet = hashSet16;
            objS = objM;
            hashSet2 = new HashSet();
            it = ((Iterable) objS).iterator();
            while (it.hasNext()) {
                ebb ebbVar4 = (ebb) it.next();
                Iterator it10 = it;
                hashSet2.add(ebbVar4.b() + ":" + ebbVar4.a());
                it = it10;
            }
            vpjVar2.v = str2;
            vpjVar2.w = arrayList2;
            vpjVar2.x = list2;
            vpjVar2.y = linkedHashMap;
            vpjVar2.z = hashSet;
            vpjVar2.A = hashSet2;
            vpjVar2.F = z3;
            vpjVar2.G = z4;
            vpjVar2.H = i2;
            vpjVar2.K = 3;
            objS = utgVar.s(str2, vpjVar2);
            if (objS != jc3Var4) {
                LinkedHashMap linkedHashMap8 = linkedHashMap;
                hashSet3 = hashSet;
                list3 = list2;
                linkedHashMap2 = linkedHashMap8;
                hashSet4 = hashSet2;
                z5 = z3;
                str3 = str2;
                arrayList3 = arrayList2;
                hashSet5 = new HashSet();
                it2 = ((Iterable) objS).iterator();
                while (it2.hasNext()) {
                    ebb ebbVar5 = (ebb) it2.next();
                    Iterator it11 = it2;
                    hashSet5.add(ebbVar5.b() + ":" + ebbVar5.a());
                    it2 = it11;
                    jc3Var4 = jc3Var4;
                }
                vpjVar2.v = str3;
                vpjVar2.w = arrayList3;
                vpjVar2.x = list3;
                vpjVar2.y = linkedHashMap2;
                vpjVar2.z = hashSet3;
                vpjVar2.A = hashSet4;
                vpjVar2.B = hashSet5;
                vpjVar2.F = z5;
                vpjVar2.G = z4;
                vpjVar2.H = i2;
                vpjVar2.K = 4;
                z6 = false;
                objS = leg.M0(vpjVar2, new sse(str3, null, (byte) 17), utgVar.a, true, false);
                jc3Var = jc3Var4;
                if (objS == jc3Var) {
                    return jc3Var;
                }
                HashSet hashSet17 = hashSet3;
                i3 = i2;
                list4 = list3;
                str4 = str3;
                hashSet6 = hashSet5;
                z7 = z5;
                hashSet7 = hashSet4;
                linkedHashMap3 = linkedHashMap2;
                z8 = z4;
                hashSet8 = hashSet17;
                if (((Number) objS).intValue() > 0) {
                    z9 = true;
                } else {
                    z9 = z6;
                }
                if (z7) {
                    z10 = z9;
                    i4 = i3;
                    jc3Var2 = jc3Var;
                    list5 = mp4.q;
                } else {
                    z10 = z9;
                    i4 = i3;
                    jc3Var2 = jc3Var;
                    list5 = mp4.q;
                }
                list6 = list5;
                gu3 gu3Var4 = gu3.a;
                strB = gu3.B();
                arrayList4 = new ArrayList();
                size = arrayList3.size();
                i5 = 0;
                while (i5 < size) {
                    Object obj11 = arrayList3.get(i5);
                    i5++;
                    xrjVar2 = (xrj) obj11;
                    if (linkedHashMap3.containsKey(xrjVar2.c())) {
                    }
                }
                arrayList5 = new ArrayList(rl2.t0(arrayList4, 10));
                size2 = arrayList4.size();
                i6 = 0;
                while (i6 < size2) {
                    Object obj12 = arrayList4.get(i6);
                    i6++;
                    arrayList5.add(((xrj) obj12).o(str4, strB));
                }
                arrayList6 = new ArrayList();
                size3 = arrayList3.size();
                i7 = 0;
                while (i7 < size3) {
                    Object obj13 = arrayList3.get(i7);
                    i7++;
                    xrjVar = (xrj) obj13;
                    pb8Var = (pb8) linkedHashMap3.get(xrjVar.c());
                    if (pb8Var == null) {
                        pb8VarA = null;
                    } else {
                        if (z10) {
                            jI = pb8Var.o;
                        } else {
                            jI = xrjVar.i();
                        }
                        long j4 = jI;
                        strD = xrjVar.d();
                        if (strD == null) {
                            strD = pb8Var.p;
                        }
                        String str116 = strD;
                        strH = pb8Var.f;
                        if (strH == null) {
                            strH = xrjVar.h();
                        }
                        String str117 = strH;
                        strE = pb8Var.h;
                        if (strE == null) {
                            strE = xrjVar.e();
                        }
                        String str118 = strE;
                        strJ = pb8Var.j;
                        if (strJ == null) {
                            strJ = xrjVar.j();
                        }
                        String str119 = strJ;
                        numK = xrjVar.k();
                        if (numK == null) {
                            numK = pb8Var.k;
                        }
                        Integer num16 = numK;
                        numM = pb8Var.r;
                        if (numM == null) {
                            numM = xrjVar.m();
                        }
                        Integer num17 = numM;
                        strB2 = pb8Var.q;
                        if (strB2 == null) {
                            strB2 = xrjVar.b();
                        }
                        String str1110 = strB2;
                        numN = pb8Var.t;
                        if (numN == null) {
                            numN = xrjVar.n();
                        }
                        Integer num18 = numN;
                        numL = pb8Var.l;
                        if (numL == null) {
                            numL = xrjVar.l();
                        }
                        Integer num19 = numL;
                        numA = pb8Var.m;
                        if (numA == null) {
                            numA = xrjVar.a();
                        }
                        Integer num110 = numA;
                        strF = pb8Var.v;
                        if (strF == null) {
                            strF = xrjVar.f();
                        }
                        String str1111 = strF;
                        strG = pb8Var.x;
                        if (strG == null) {
                            strG = xrjVar.g();
                        }
                        pb8VarA = pb8.a(pb8Var, str117, str118, null, str119, num16, num19, num110, j4, str116, str1110, num17, null, num18, false, str1111, strG, 5513567);
                        if (pb8VarA.equals(linkedHashMap3.get(xrjVar.c()))) {
                            pb8VarA = null;
                        }
                    }
                    if (pb8VarA != null) {
                        arrayList6.add(pb8VarA);
                    }
                }
                wpjVar = new wpj(list6, arrayList6, this, arrayList5, str4, null);
                vpjVar2.v = null;
                vpjVar2.w = null;
                vpjVar2.x = null;
                vpjVar2.y = null;
                vpjVar2.z = null;
                vpjVar2.A = null;
                vpjVar2.B = null;
                vpjVar2.C = list6;
                vpjVar2.D = arrayList5;
                vpjVar2.E = arrayList6;
                vpjVar2.F = z7;
                vpjVar2.G = z8;
                vpjVar2.H = i4;
                vpjVar2.K = 5;
                jc3Var3 = jc3Var2;
                if (this.h.a(vpjVar2, wpjVar) == jc3Var3) {
                    return jc3Var3;
                }
                list7 = list6;
                arrayList7 = arrayList6;
                arrayList8 = arrayList5;
                return new zxj(arrayList7.size() + list7.size() + arrayList8.size(), 4, null, true);
            }
        }
        return jc3Var4;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00c0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:35:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:38:0x00da  */
    /* JADX WARN: Code duplicated, block: B:40:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:43:0x0102 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0094, code lost:
    
        if (r1 != r14) goto L25;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o(defpackage.za8 r18, defpackage.kmj r19, long r20, boolean r22, defpackage.la3 r23) {
        /*
            Method dump skipped, instruction units count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gqj.o(za8, kmj, long, boolean, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0080, code lost:
    
        if (f(r13, r0) == r5) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object p(long r11, boolean r13, defpackage.la3 r14) {
        /*
            r10 = this;
            boolean r0 = r14 instanceof defpackage.ypj
            if (r0 == 0) goto L13
            r0 = r14
            ypj r0 = (defpackage.ypj) r0
            int r1 = r0.A
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.A = r1
            goto L18
        L13:
            ypj r0 = new ypj
            r0.<init>(r10, r14)
        L18:
            java.lang.Object r14 = r0.y
            int r1 = r0.A
            r2 = 0
            r3 = 2
            r4 = 1
            jc3 r5 = defpackage.jc3.q
            if (r1 == 0) goto L40
            if (r1 == r4) goto L35
            if (r1 != r3) goto L2f
            gu3 r10 = r0.x
            java.lang.Long r10 = (java.lang.Long) r10
            defpackage.d26.N(r14)
            goto L83
        L2f:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r10)
            return r2
        L35:
            boolean r13 = r0.w
            int r11 = r0.v
            long r11 = (long) r11
            gu3 r1 = r0.x
            defpackage.d26.N(r14)
            goto L56
        L40:
            defpackage.d26.N(r14)
            gu3 r1 = defpackage.gu3.a
            r0.x = r1
            int r14 = (int) r11
            r0.v = r14
            r0.w = r13
            r0.A = r4
            l6k r14 = r10.b
            java.lang.Object r14 = r14.k(r0)
            if (r14 == r5) goto L82
        L56:
            java.lang.String r14 = (java.lang.String) r14
            r1.getClass()
            java.lang.Long r14 = defpackage.gu3.K(r14)
            if (r14 == 0) goto L73
            gu3 r1 = defpackage.gu3.a
            long r6 = defpackage.gu3.A()
            long r8 = r14.longValue()
            long r6 = r6 - r8
            int r14 = (r6 > r11 ? 1 : (r6 == r11 ? 0 : -1))
            if (r14 >= 0) goto L73
            java.lang.Boolean r10 = java.lang.Boolean.FALSE
            return r10
        L73:
            r0.x = r2
            int r11 = (int) r11
            r0.v = r11
            r0.w = r13
            r0.A = r3
            java.lang.Object r10 = r10.f(r13, r0)
            if (r10 != r5) goto L83
        L82:
            return r5
        L83:
            java.lang.Boolean r10 = java.lang.Boolean.TRUE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gqj.p(long, boolean, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object q(ArrayList arrayList, HashSet hashSet, la3 la3Var) {
        zpj zpjVar;
        Iterator it;
        if (la3Var instanceof zpj) {
            zpjVar = (zpj) la3Var;
            int i = zpjVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                zpjVar.y = i - Integer.MIN_VALUE;
            } else {
                zpjVar = new zpj(this, la3Var);
            }
        } else {
            zpjVar = new zpj(this, la3Var);
        }
        Object obj = zpjVar.w;
        int i2 = zpjVar.y;
        boolean z = false;
        try {
            if (i2 == 0) {
                d26.N(obj);
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    if (!ql2.E0(hashSet, ((za8) obj2).c)) {
                        arrayList2.add(obj2);
                    }
                }
                it = arrayList2.iterator();
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                it = zpjVar.v;
                d26.N(obj);
            }
            while (it.hasNext()) {
                za8 za8Var = (za8) it.next();
                String str = za8Var.c;
                ya8 ya8Var = this.d;
                String str2 = za8Var.b;
                zpjVar.v = it;
                zpjVar.y = 1;
                Object objA = ya8Var.a(str2, zpjVar);
                jc3 jc3Var = jc3.q;
                if (objA == jc3Var) {
                    return jc3Var;
                }
            }
            z = true;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            leg.g0(this.i.a, "WeTrakr vanished-list sweep failed", e2);
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object r(String str, long j, boolean z, la3 la3Var) {
        aqj aqjVar;
        if (la3Var instanceof aqj) {
            aqjVar = (aqj) la3Var;
            int i = aqjVar.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                aqjVar.A = i - Integer.MIN_VALUE;
            } else {
                aqjVar = new aqj(this, la3Var);
            }
        } else {
            aqjVar = new aqj(this, la3Var);
        }
        Object objJ = aqjVar.y;
        int i2 = aqjVar.A;
        int i3 = 2;
        Object obj = jc3.q;
        if (i2 == 0) {
            d26.N(objJ);
            aqjVar.v = str;
            aqjVar.w = j;
            aqjVar.x = z;
            aqjVar.A = 1;
            objJ = j(j, aqjVar);
            if (objJ != obj) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                d26.N(objJ);
                return objJ;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        z = aqjVar.x;
        j = aqjVar.w;
        str = aqjVar.v;
        d26.N(objJ);
        long j2 = j;
        String str2 = str;
        boolean z2 = z;
        ykj ykjVar = (ykj) objJ;
        if (ykjVar instanceof wkj) {
            return new zxj(0, i3, ((wkj) ykjVar).a(), 0 == true ? 1 : 0);
        }
        if (!(ykjVar instanceof xkj)) {
            qp3.c();
            return null;
        }
        List listA = ((xkj) ykjVar).a();
        aqjVar.v = null;
        aqjVar.w = j2;
        aqjVar.x = z2;
        aqjVar.A = 2;
        Object objN = n(aqjVar, str2, listA, z2, false);
        return objN == obj ? obj : objN;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00b2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:32:0x00cf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:35:0x00e6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:42:0x010d  */
    /* JADX WARN: Code duplicated, block: B:53:0x0152  */
    /* JADX WARN: Code duplicated, block: B:54:0x0159  */
    /* JADX WARN: Code duplicated, block: B:59:0x0171  */
    /* JADX WARN: Code duplicated, block: B:60:0x0176  */
    /* JADX WARN: Code duplicated, block: B:62:0x0179  */
    /* JADX WARN: Code duplicated, block: B:64:0x0192  */
    /* JADX WARN: Code duplicated, block: B:67:0x019c  */
    /* JADX WARN: Code duplicated, block: B:68:0x019f  */
    /* JADX WARN: Code duplicated, block: B:69:0x01a1 A[PHI: r0 r2 r3 r7 r12 r13 r14 r15
      0x01a1: PHI (r0v17 byte) = (r0v13 byte), (r0v25 byte) binds: [B:61:0x0177, B:68:0x019f] A[DONT_GENERATE, DONT_INLINE]
      0x01a1: PHI (r2v20 boolean) = (r2v17 boolean), (r2v25 boolean) binds: [B:61:0x0177, B:68:0x019f] A[DONT_GENERATE, DONT_INLINE]
      0x01a1: PHI (r3v7 long) = (r3v3 long), (r3v10 long) binds: [B:61:0x0177, B:68:0x019f] A[DONT_GENERATE, DONT_INLINE]
      0x01a1: PHI (r7v15 kmj) = (r7v11 kmj), (r7v20 kmj) binds: [B:61:0x0177, B:68:0x019f] A[DONT_GENERATE, DONT_INLINE]
      0x01a1: PHI (r12v9 boolean) = (r12v7 boolean), (r12v14 boolean) binds: [B:61:0x0177, B:68:0x019f] A[DONT_GENERATE, DONT_INLINE]
      0x01a1: PHI (r13v9 boolean) = (r13v6 boolean), (r13v15 boolean) binds: [B:61:0x0177, B:68:0x019f] A[DONT_GENERATE, DONT_INLINE]
      0x01a1: PHI (r14v9 boolean) = (r14v6 boolean), (r14v13 boolean) binds: [B:61:0x0177, B:68:0x019f] A[DONT_GENERATE, DONT_INLINE]
      0x01a1: PHI (r15v5 za8) = (r15v2 za8), (r15v9 za8) binds: [B:61:0x0177, B:68:0x019f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:73:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:75:0x01d0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:76:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00c5, code lost:
    
        if (w(r15, r1, r5) != r10) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x01ea, code lost:
    
        if (w(r15, r7, r5) == r10) goto L78;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object s(defpackage.kmj r19, boolean r20, boolean r21, defpackage.la3 r22) {
        /*
            Method dump skipped, instruction units count: 530
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gqj.s(kmj, boolean, boolean, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object t(long j, la3 la3Var, String str) {
        cqj cqjVar;
        if (la3Var instanceof cqj) {
            cqjVar = (cqj) la3Var;
            int i = cqjVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                cqjVar.z = i - Integer.MIN_VALUE;
            } else {
                cqjVar = new cqj(this, la3Var);
            }
        } else {
            cqjVar = new cqj(this, la3Var);
        }
        cqj cqjVar2 = cqjVar;
        Object objM = cqjVar2.x;
        int i2 = cqjVar2.z;
        int i3 = 2;
        Object obj = jc3.q;
        if (i2 == 0) {
            d26.N(objM);
            cqjVar2.v = str;
            cqjVar2.w = j;
            cqjVar2.z = 1;
            objM = m(j, cqjVar2);
            if (objM != obj) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                d26.N(objM);
                return objM;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        j = cqjVar2.w;
        str = cqjVar2.v;
        d26.N(objM);
        ykj ykjVar = (ykj) objM;
        if (ykjVar instanceof wkj) {
            return new zxj(0, i3, ((wkj) ykjVar).a(), 0 == true ? 1 : 0);
        }
        if (!(ykjVar instanceof xkj)) {
            qp3.c();
            return null;
        }
        List listA = ((xkj) ykjVar).a();
        cqjVar2.v = null;
        cqjVar2.w = j;
        cqjVar2.z = 2;
        Object objN = n(cqjVar2, str, listA, true, true);
        return objN == obj ? obj : objN;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0056  */
    /* JADX WARN: Code duplicated, block: B:21:0x0068  */
    /* JADX WARN: Code duplicated, block: B:24:0x0075  */
    /* JADX WARN: Code duplicated, block: B:27:0x008f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x0090  */
    /* JADX WARN: Code duplicated, block: B:42:0x0062 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:? A[LOOP:0: B:15:0x0050->B:44:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0090 -> B:29:0x0098). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object u(java.util.List r11, boolean r12, java.util.Set r13, boolean r14, defpackage.la3 r15) {
        /*
            Method dump skipped, instruction units count: 237
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gqj.u(java.util.List, boolean, java.util.Set, boolean, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object v(ArrayList arrayList, HashSet hashSet, la3 la3Var) {
        eqj eqjVar;
        Iterator it;
        if (la3Var instanceof eqj) {
            eqjVar = (eqj) la3Var;
            int i = eqjVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                eqjVar.y = i - Integer.MIN_VALUE;
            } else {
                eqjVar = new eqj(this, la3Var);
            }
        } else {
            eqjVar = new eqj(this, la3Var);
        }
        Object obj = eqjVar.w;
        int i2 = eqjVar.y;
        if (i2 == 0) {
            ArrayList arrayListV = tb2.v(obj);
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj2 = arrayList.get(i3);
                i3++;
                za8 za8Var = (za8) obj2;
                if (!ql2.E0(hashSet, za8Var.c) && za8Var.r == null) {
                    arrayListV.add(obj2);
                }
            }
            it = arrayListV.iterator();
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = eqjVar.v;
            d26.N(obj);
        }
        while (it.hasNext()) {
            za8 za8VarA = za8.a((za8) it.next(), null, null, null, null, false, false, null, null, null, 0, null, false, "static", null, 917503);
            eqjVar.v = it;
            eqjVar.y = 1;
            Object objI = this.d.i(za8VarA, eqjVar);
            jc3 jc3Var = jc3.q;
            if (objI == jc3Var) {
                return jc3Var;
            }
        }
        return woi.a;
    }

    public final Object w(za8 za8Var, kmj kmjVar, bqj bqjVar) {
        String strX = qsh.x(kmjVar);
        if (!e77.i(za8Var.r, strX)) {
            Object objI = this.d.i(za8.a(za8Var, null, null, null, null, false, false, null, null, null, 0, null, kmjVar.t(), strX, null, 884735), bqjVar);
            if (objI == jc3.q) {
                return objI;
            }
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object x(kmj kmjVar, la3 la3Var) {
        fqj fqjVar;
        long j;
        kmj kmjVar2;
        String str = this.i.a;
        if (la3Var instanceof fqj) {
            fqjVar = (fqj) la3Var;
            int i = fqjVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                fqjVar.z = i - Integer.MIN_VALUE;
            } else {
                fqjVar = new fqj(this, la3Var);
            }
        } else {
            fqjVar = new fqj(this, la3Var);
        }
        Object objF = fqjVar.x;
        int i2 = fqjVar.z;
        if (i2 == 0) {
            d26.N(objF);
            Long lD = kmjVar.d();
            if (lD == null) {
                return kmjVar;
            }
            long jLongValue = lD.longValue();
            try {
                erj erjVar = this.a;
                fqjVar.v = kmjVar;
                fqjVar.w = jLongValue;
                fqjVar.z = 1;
                objF = erjVar.f(jLongValue, fqjVar);
                jc3 jc3Var = jc3.q;
                if (objF == jc3Var) {
                    return jc3Var;
                }
                kmjVar2 = kmjVar;
            } catch (IOException e) {
                e = e;
                j = jLongValue;
                leg.X0(str, null, b3.l(j, "List ", " detail unreadable: ", e.getMessage()), false);
            } catch (o9e e2) {
                e = e2;
                j = jLongValue;
                leg.X0(str, null, b3.l(j, "List ", " detail unreadable: ", e.getMessage()), false);
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = fqjVar.w;
            kmjVar2 = fqjVar.v;
            try {
                d26.N(objF);
            } catch (IOException e3) {
                e = e3;
                leg.X0(str, null, b3.l(j, "List ", " detail unreadable: ", e.getMessage()), false);
            } catch (o9e e4) {
                e = e4;
                leg.X0(str, null, b3.l(j, "List ", " detail unreadable: ", e.getMessage()), false);
            }
        }
        pbd pbdVar = (pbd) objF;
        if (pbdVar.a()) {
            kmj kmjVar3 = (kmj) pbdVar.d;
            return kmj.a(kmjVar2, kmjVar3 != null ? kmjVar3.b() : null);
        }
        return null;
    }
}
