package defpackage;

import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class uva {
    public final wv0 a;
    public final vp9 b;
    public final mmg c;
    public final wu4 d;
    public final mua e;
    public final zsg f;
    public final k9f g;
    public final jt8 h;
    public final ef8 i;

    public uva(wv0 wv0Var, vp9 vp9Var, mmg mmgVar, wu4 wu4Var, mua muaVar, zsg zsgVar, k9f k9fVar, jt8 jt8Var) {
        wv0Var.getClass();
        mmgVar.getClass();
        wu4Var.getClass();
        muaVar.getClass();
        zsgVar.getClass();
        k9fVar.getClass();
        jt8Var.getClass();
        this.a = wv0Var;
        this.b = vp9Var;
        this.c = mmgVar;
        this.d = wu4Var;
        this.e = muaVar;
        this.f = zsgVar;
        this.g = k9fVar;
        this.h = jt8Var;
        this.i = new ef8("OutsideMirror");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object j(rm9 rm9Var, Map map, vu9 vu9Var, la3 la3Var) {
        tva tvaVar;
        rm9 rm9Var2;
        rm9 rm9Var3;
        rm9 rm9Var4;
        if (la3Var instanceof tva) {
            tvaVar = (tva) la3Var;
            int i = tvaVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                tvaVar.y = i - Integer.MIN_VALUE;
            } else {
                tvaVar = new tva(la3Var);
            }
        } else {
            tvaVar = new tva(la3Var);
        }
        Object objJ = tvaVar.x;
        int i2 = tvaVar.y;
        if (i2 == 0) {
            d26.N(objJ);
            lv4 lv4Var = (lv4) map.get(new k3b(new Integer(rm9Var.b), new Integer(rm9Var.c)));
            if (lv4Var == null) {
                rm9Var2 = rm9Var;
            } else {
                Integer num = rm9Var.a;
                if (num == null) {
                    num = lv4Var.f;
                }
                Integer num2 = num;
                String str = rm9Var.e;
                if (str == null) {
                    str = lv4Var.i;
                }
                String str2 = str;
                Long lQ = rm9Var.f;
                if (lQ == null) {
                    lQ = dr4.q(lv4Var.h);
                }
                rm9Var2 = rm9Var;
                rm9Var = rm9.a(rm9Var2, num2, null, str2, lQ, null, 78);
            }
            if (rm9Var.h()) {
                return rm9Var;
            }
            tvaVar.v = rm9Var2;
            tvaVar.w = rm9Var;
            tvaVar.y = 1;
            objJ = vu9Var.j(tvaVar);
            Object obj = jc3.q;
            if (objJ == obj) {
                return obj;
            }
            rm9Var3 = rm9Var;
            rm9Var4 = rm9Var2;
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            rm9 rm9Var5 = tvaVar.w;
            rm9 rm9Var6 = tvaVar.v;
            d26.N(objJ);
            rm9Var3 = rm9Var5;
            rm9Var4 = rm9Var6;
        }
        kt4 kt4Var = (kt4) ((Map) objJ).get(new k3b(new Integer(rm9Var4.b), new Integer(rm9Var4.c)));
        if (kt4Var == null) {
            return rm9Var3;
        }
        String str3 = rm9Var3.e;
        if (str3 == null) {
            str3 = kt4Var.c;
        }
        String str4 = str3;
        Long l = rm9Var3.f;
        if (l == null) {
            l = kt4Var.d;
        }
        return rm9.a(rm9Var3, null, null, str4, l, null, 79);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ce A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:51:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.lang.Object, uva] */
    /* JADX WARN: Type inference failed for: r15v0, types: [gt5] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11, types: [gt5] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v9 */
    public final Object a(boolean z, gt5 gt5Var, la3 la3Var) throws Throwable {
        kva kvaVar;
        boolean z2;
        ?? r3;
        ?? r4;
        ?? r5;
        boolean z3;
        o1d o1dVar;
        Throwable th;
        boolean z4;
        boolean z5;
        o1d o1dVar2;
        Object objJ;
        Object obj;
        oca ocaVar;
        lb1 lb1Var;
        oca ocaVar2;
        lb1 lb1Var2;
        if (la3Var instanceof kva) {
            kvaVar = (kva) la3Var;
            int i = kvaVar.C;
            if ((i & Integer.MIN_VALUE) != 0) {
                kvaVar.C = i - Integer.MIN_VALUE;
            } else {
                kvaVar = new kva(this, la3Var);
            }
        } else {
            kvaVar = new kva(this, la3Var);
        }
        kva kvaVar2 = kvaVar;
        Object objD = kvaVar2.A;
        int i2 = kvaVar2.C;
        boolean z6 = true;
        ja3 ja3Var = null;
        jc3 jc3Var = jc3.q;
        try {
            if (i2 == 0) {
                d26.N(objD);
                if (z) {
                    il2 il2Var = new il2(this, ja3Var, (byte) 6);
                    kvaVar2.w = (ojg) gt5Var;
                    kvaVar2.v = z;
                    kvaVar2.C = 1;
                    objD = d("copy the library before the pull", il2Var, kvaVar2);
                    if (objD != jc3Var) {
                        z2 = z;
                        r4 = gt5Var;
                    }
                } else {
                    z2 = z;
                    r3 = gt5Var;
                    z6 = false;
                    r5 = r3;
                    z3 = z2;
                    o1dVar = new o1d();
                    kvaVar2.w = null;
                    kvaVar2.x = o1dVar;
                    kvaVar2.v = z3;
                    kvaVar2.z = z6;
                    kvaVar2.C = 2;
                    objJ = r5.j(kvaVar2);
                    if (objJ != jc3Var) {
                        z4 = z3;
                        z5 = z6;
                        o1dVar2 = o1dVar;
                        obj = objJ;
                        o1dVar2.q = (chc) obj;
                        ocaVar2 = oca.t;
                        lb1Var2 = new lb1(z5, (Object) this, (Object) o1dVar2, ja3Var, (byte) 6);
                        kvaVar2.w = null;
                        kvaVar2.x = null;
                        kvaVar2.y = obj;
                        kvaVar2.v = z4;
                        kvaVar2.z = z5;
                        kvaVar2.C = 3;
                        if (i53.T(ocaVar2, lb1Var2, kvaVar2) != jc3Var) {
                            return obj;
                        }
                    }
                }
                return jc3Var;
            }
            if (i2 == 1) {
                z2 = kvaVar2.v;
                gt5 gt5Var2 = (gt5) kvaVar2.w;
                d26.N(objD);
                r4 = gt5Var2;
            } else {
                if (i2 != 2) {
                    if (i2 == 3) {
                        Object obj2 = kvaVar2.y;
                        d26.N(objD);
                        return obj2;
                    }
                    if (i2 != 4) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Throwable th2 = (Throwable) kvaVar2.y;
                    d26.N(objD);
                    throw th2;
                }
                boolean z7 = kvaVar2.z;
                boolean z8 = kvaVar2.v;
                o1d o1dVar3 = kvaVar2.x;
                try {
                    d26.N(objD);
                    obj = objD;
                    z5 = z7;
                    z4 = z8;
                    o1dVar2 = o1dVar3;
                    try {
                        o1dVar2.q = (chc) obj;
                        ocaVar2 = oca.t;
                        lb1Var2 = new lb1(z5, (Object) this, (Object) o1dVar2, ja3Var, (byte) 6);
                        kvaVar2.w = null;
                        kvaVar2.x = null;
                        kvaVar2.y = obj;
                        kvaVar2.v = z4;
                        kvaVar2.z = z5;
                        kvaVar2.C = 3;
                        if (i53.T(ocaVar2, lb1Var2, kvaVar2) != jc3Var) {
                            return obj;
                        }
                        return jc3Var;
                    } catch (Throwable th3) {
                        th = th3;
                        ocaVar = oca.t;
                        lb1Var = new lb1(z5, (Object) this, (Object) o1dVar2, ja3Var, (byte) 6);
                        kvaVar2.w = ja3Var;
                        kvaVar2.x = ja3Var;
                        kvaVar2.y = th;
                        kvaVar2.v = z4;
                        kvaVar2.z = z5;
                        kvaVar2.C = 4;
                        if (i53.T(ocaVar, lb1Var, kvaVar2) != jc3Var) {
                            throw th;
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    z5 = z7;
                    z4 = z8;
                    o1dVar2 = o1dVar3;
                    ocaVar = oca.t;
                    lb1Var = new lb1(z5, (Object) this, (Object) o1dVar2, ja3Var, (byte) 6);
                    kvaVar2.w = ja3Var;
                    kvaVar2.x = ja3Var;
                    kvaVar2.y = th;
                    kvaVar2.v = z4;
                    kvaVar2.z = z5;
                    kvaVar2.C = 4;
                    if (i53.T(ocaVar, lb1Var, kvaVar2) != jc3Var) {
                        throw th;
                    }
                    return jc3Var;
                }
            }
            kvaVar2.w = null;
            kvaVar2.x = o1dVar;
            kvaVar2.v = z3;
            kvaVar2.z = z6;
            kvaVar2.C = 2;
            objJ = r5.j(kvaVar2);
            if (objJ != jc3Var) {
                z4 = z3;
                z5 = z6;
                o1dVar2 = o1dVar;
                obj = objJ;
                o1dVar2.q = (chc) obj;
                ocaVar2 = oca.t;
                lb1Var2 = new lb1(z5, (Object) this, (Object) o1dVar2, ja3Var, (byte) 6);
                kvaVar2.w = null;
                kvaVar2.x = null;
                kvaVar2.y = obj;
                kvaVar2.v = z4;
                kvaVar2.z = z5;
                kvaVar2.C = 3;
                if (i53.T(ocaVar2, lb1Var2, kvaVar2) != jc3Var) {
                    return obj;
                }
            }
        } catch (Throwable th5) {
            th = th5;
            z4 = z3;
            z5 = z6;
            o1dVar2 = o1dVar;
            ocaVar = oca.t;
            lb1Var = new lb1(z5, (Object) this, (Object) o1dVar2, ja3Var, (byte) 6);
            kvaVar2.w = ja3Var;
            kvaVar2.x = ja3Var;
            kvaVar2.y = th;
            kvaVar2.v = z4;
            kvaVar2.z = z5;
            kvaVar2.C = 4;
            if (i53.T(ocaVar, lb1Var, kvaVar2) != jc3Var) {
                throw th;
            }
            return jc3Var;
        }
        r5 = r4;
        r3 = r4;
        if (!e77.i(objD, Boolean.TRUE)) {
            z6 = false;
            r5 = r3;
        }
        z3 = z2;
        o1dVar = new o1d();
        return jc3Var;
    }

    /* JADX WARN: Code duplicated, block: B:358:0x096f  */
    /* JADX WARN: Code duplicated, block: B:360:0x097d  */
    /* JADX WARN: Code duplicated, block: B:378:0x0a10  */
    /* JADX WARN: Code duplicated, block: B:382:0x0a2f  */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v18, types: [awa] */
    /* JADX WARN: Type inference failed for: r15v27 */
    /* JADX WARN: Type inference failed for: r18v1, types: [awa] */
    /* JADX WARN: Type inference failed for: r18v14 */
    /* JADX WARN: Type inference failed for: r18v27 */
    /* JADX WARN: Type inference failed for: r18v6, types: [awa] */
    /* JADX WARN: Type inference failed for: r21v0 */
    /* JADX WARN: Type inference failed for: r21v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r21v6 */
    /* JADX WARN: Type inference failed for: r22v1 */
    /* JADX WARN: Type inference failed for: r22v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r22v3 */
    /* JADX WARN: Type inference failed for: r22v4 */
    /* JADX WARN: Type inference failed for: r26v0 */
    /* JADX WARN: Type inference failed for: r26v1 */
    /* JADX WARN: Type inference failed for: r26v2 */
    /* JADX WARN: Type inference failed for: r3v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v53 */
    /* JADX WARN: Type inference failed for: r3v54, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v55, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v87 */
    /* JADX WARN: Type inference failed for: r4v104 */
    /* JADX WARN: Type inference failed for: r4v61, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v65 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17, types: [int] */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v4, types: [awa] */
    /* JADX WARN: Type inference failed for: r5v46 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:379:0x0a28 -> B:381:0x0a2b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:382:0x0a2f -> B:381:0x0a2b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object b(defpackage.k3b r47, defpackage.la3 r48) {
        /*
            Method dump skipped, instruction units count: 2617
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uva.b(k3b, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable c(String str, la3 la3Var) {
        mva mvaVar;
        if (la3Var instanceof mva) {
            mvaVar = (mva) la3Var;
            int i = mvaVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                mvaVar.x = i - Integer.MIN_VALUE;
            } else {
                mvaVar = new mva(this, la3Var);
            }
        } else {
            mvaVar = new mva(this, la3Var);
        }
        Object objJ = mvaVar.v;
        int i2 = mvaVar.x;
        if (i2 == 0) {
            d26.N(objJ);
            mvaVar.x = 1;
            objJ = this.d.j(str, mvaVar);
            jc3 jc3Var = jc3.q;
            if (objJ == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objJ);
        }
        Iterable iterable = (Iterable) objJ;
        int iQ = kk8.Q(rl2.t0(iterable, 10));
        if (iQ < 16) {
            iQ = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iQ);
        for (Object obj : iterable) {
            lv4 lv4Var = (lv4) obj;
            linkedHashMap.put(new k3b(new Integer(lv4Var.c), new Integer(lv4Var.d)), obj);
        }
        return linkedHashMap;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(String str, gt5 gt5Var, la3 la3Var) {
        nva nvaVar;
        if (la3Var instanceof nva) {
            nvaVar = (nva) la3Var;
            int i = nvaVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                nvaVar.y = i - Integer.MIN_VALUE;
            } else {
                nvaVar = new nva(this, la3Var);
            }
        } else {
            nvaVar = new nva(this, la3Var);
        }
        Object obj = nvaVar.w;
        int i2 = nvaVar.y;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                String str2 = nvaVar.v;
                d26.N(obj);
                return obj;
            }
            d26.N(obj);
            nvaVar.v = str;
            nvaVar.y = 1;
            Object objJ = gt5Var.j(nvaVar);
            Object obj2 = jc3.q;
            return objJ == obj2 ? obj2 : objJ;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            leg.X0(this.i.a, null, this.a + ": could not " + str + ": " + e2.getMessage(), false);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0063  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(chc chcVar, la3 la3Var) {
        ova ovaVar;
        if (la3Var instanceof ova) {
            ovaVar = (ova) la3Var;
            int i = ovaVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                ovaVar.x = i - Integer.MIN_VALUE;
            } else {
                ovaVar = new ova(this, la3Var);
            }
        } else {
            ovaVar = new ova(this, la3Var);
        }
        Object objV = ovaVar.v;
        int i2 = ovaVar.x;
        if (i2 == 0) {
            d26.N(objV);
            if (!chcVar.d && chcVar.c == 0 && !chcVar.g && !chcVar.f) {
                ovaVar.x = 1;
                zsg zsgVar = this.f;
                objV = bf3.v(new jog(zsgVar.a.b(), zsgVar, this.a, (byte) 9), ovaVar);
                jc3 jc3Var = jc3.q;
                if (objV == jc3Var) {
                    return jc3Var;
                }
            }
            return Boolean.valueOf(z);
        }
        if (i2 != 1) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(objV);
        boolean z = ((Boolean) objV).booleanValue() ? false : true;
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0063  */
    /* JADX WARN: Code duplicated, block: B:28:0x0067  */
    /* JADX WARN: Code duplicated, block: B:33:0x007a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006f, code lost:
    
        if (r8 == r6) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(defpackage.la3 r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof defpackage.pva
            if (r0 == 0) goto L13
            r0 = r8
            pva r0 = (defpackage.pva) r0
            int r1 = r0.x
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.x = r1
            goto L18
        L13:
            pva r0 = new pva
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.v
            int r1 = r0.x
            wv0 r2 = r7.a
            r3 = 3
            r4 = 2
            r5 = 1
            jc3 r6 = defpackage.jc3.q
            if (r1 == 0) goto L3e
            if (r1 == r5) goto L3a
            if (r1 == r4) goto L36
            if (r1 != r3) goto L2f
            defpackage.d26.N(r8)
            goto L72
        L2f:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r7)
            r7 = 0
            return r7
        L36:
            defpackage.d26.N(r8)
            goto L5b
        L3a:
            defpackage.d26.N(r8)
            goto L4b
        L3e:
            defpackage.d26.N(r8)
            r0.x = r5
            mua r8 = r7.e
            java.lang.Object r8 = r8.c(r2, r0)
            if (r8 == r6) goto L71
        L4b:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L7a
            r0.x = r4
            java.lang.Object r8 = r7.g(r0)
            if (r8 == r6) goto L71
        L5b:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L7a
            wv0 r8 = defpackage.wv0.w
            if (r2 != r8) goto L7b
            r0.x = r3
            jt8 r7 = r7.h
            java.lang.Object r8 = r7.c(r0)
            if (r8 != r6) goto L72
        L71:
            return r6
        L72:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r7 = r8.booleanValue()
            if (r7 != 0) goto L7b
        L7a:
            r5 = 0
        L7b:
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r5)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uva.f(la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0079  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(la3 la3Var) {
        qva qvaVar;
        Long l;
        long j;
        if (la3Var instanceof qva) {
            qvaVar = (qva) la3Var;
            int i = qvaVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                qvaVar.y = i - Integer.MIN_VALUE;
            } else {
                qvaVar = new qva(this, la3Var);
            }
        } else {
            qvaVar = new qva(this, la3Var);
        }
        Object objB = qvaVar.w;
        int i2 = qvaVar.y;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(objB);
            qvaVar.y = 1;
            objB = this.c.b(skg.t0, qvaVar);
            if (objB != jc3Var) {
            }
            return jc3Var;
        }
        if (i2 == 1) {
            d26.N(objB);
        } else {
            if (i2 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = qvaVar.v;
            d26.N(objB);
        }
        return Boolean.valueOf(j >= ((Number) objB).longValue());
        nmg nmgVar = (nmg) objB;
        if (nmgVar == null || (l = nmgVar.c) == null) {
            return Boolean.FALSE;
        }
        long jLongValue = l.longValue();
        qvaVar.v = jLongValue;
        qvaVar.y = 2;
        zsg zsgVar = this.f;
        objB = bf3.v(new aog(zsgVar.a.b(), zsgVar, this.a, (byte) 8), qvaVar);
        if (objB != jc3Var) {
            j = jLongValue;
            return Boolean.valueOf(j >= ((Number) objB).longValue());
        }
        return jc3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(la3 la3Var, ym9 ym9Var, String str) {
        rva rvaVar;
        if (la3Var instanceof rva) {
            rvaVar = (rva) la3Var;
            int i = rvaVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                rvaVar.x = i - Integer.MIN_VALUE;
            } else {
                rvaVar = new rva(this, la3Var);
            }
        } else {
            rvaVar = new rva(this, la3Var);
        }
        Object objD = rvaVar.v;
        int i2 = rvaVar.x;
        if (i2 == 0) {
            d26.N(objD);
            if (this.a == wv0.v && !ym9Var.v) {
                String strP = bjb.p("read Simkl's episodes of ", ym9Var.e);
                gt5 hrVar = new hr(this, str, ym9Var, null, (byte) 10);
                rvaVar.x = 1;
                objD = d(strP, hrVar, rvaVar);
                Object obj = jc3.q;
                if (objD == obj) {
                    return obj;
                }
            }
            return np4.q;
        }
        if (i2 != 1) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(objD);
        Map map = (Map) objD;
        if (map != null) {
            return map;
        }
        return np4.q;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0078  */
    /* JADX WARN: Code duplicated, block: B:24:0x0092  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0092 -> B:25:0x0097). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object i(defpackage.ym9 r25, java.util.Map r26, defpackage.vu9 r27, defpackage.la3 r28) {
        /*
            Method dump skipped, instruction units count: 295
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uva.i(ym9, java.util.Map, vu9, la3):java.lang.Object");
    }
}
