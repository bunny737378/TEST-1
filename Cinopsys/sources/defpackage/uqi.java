package defpackage;

import com.cinopsys.movieshows.core.database.db.CinopsysDatabase;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class uqi {
    public static final hb7 b = dtk.b(new n4i(11));
    public final Map a;

    public uqi(Map map) {
        map.getClass();
        this.a = map;
    }

    public static /* synthetic */ Object e(uqi uqiVar, wv0 wv0Var, String str, ym9 ym9Var, un9 un9Var, vm9 vm9Var, ojg ojgVar, int i) {
        if ((i & 16) != 0) {
            vm9Var = null;
        }
        vm9 vm9Var2 = vm9Var;
        gu3 gu3Var = gu3.a;
        return uqiVar.d(wv0Var, str, ym9Var, un9Var, vm9Var2, gu3.A(), ojgVar);
    }

    public final Object a(wv0 wv0Var, String str, ojg ojgVar) {
        Object objM0 = leg.M0(ojgVar, new sse(str, null, (byte) 20), c(wv0Var).a, false, true);
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        if (objM0 != jc3Var) {
            objM0 = woiVar;
        }
        return objM0 == jc3Var ? objM0 : woiVar;
    }

    public final Object b(wv0 wv0Var, Collection collection, la3 la3Var) {
        boolean zIsEmpty = collection.isEmpty();
        woi woiVar = woi.a;
        if (!zIsEmpty) {
            nqi nqiVarC = c(wv0Var);
            List listY1 = ql2.y1(collection);
            nqiVarC.getClass();
            StringBuilder sb = new StringBuilder();
            sb.append("DELETE FROM unsynced_item WHERE item_key IN (");
            String strQ = lra.q(")", sb, listY1);
            Object objM0 = leg.M0(la3Var, new mud(strQ, listY1, null, (byte) 21), nqiVarC.a, false, true);
            jc3 jc3Var = jc3.q;
            if (objM0 != jc3Var) {
                objM0 = woiVar;
            }
            if (objM0 == jc3Var) {
                return objM0;
            }
        }
        return woiVar;
    }

    public final nqi c(wv0 wv0Var) {
        return ((CinopsysDatabase) jk8.R(wv0Var, this.a)).R();
    }

    /* JADX WARN: Code duplicated, block: B:102:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:105:0x02b3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x0205  */
    /* JADX WARN: Code duplicated, block: B:68:0x020c  */
    /* JADX WARN: Code duplicated, block: B:73:0x021a  */
    /* JADX WARN: Code duplicated, block: B:75:0x021e  */
    /* JADX WARN: Code duplicated, block: B:77:0x0225  */
    /* JADX WARN: Code duplicated, block: B:79:0x0229  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:80:0x022c  */
    /* JADX WARN: Code duplicated, block: B:82:0x0230  */
    /* JADX WARN: Code duplicated, block: B:83:0x0235  */
    /* JADX WARN: Code duplicated, block: B:85:0x0238  */
    /* JADX WARN: Code duplicated, block: B:86:0x023b  */
    /* JADX WARN: Code duplicated, block: B:88:0x023f  */
    /* JADX WARN: Code duplicated, block: B:90:0x0246  */
    /* JADX WARN: Code duplicated, block: B:93:0x024c  */
    /* JADX WARN: Code duplicated, block: B:94:0x0253  */
    /* JADX WARN: Code duplicated, block: B:96:0x0257  */
    /* JADX WARN: Code duplicated, block: B:97:0x025e  */
    /* JADX WARN: Type inference failed for: r5v13, types: [ja3, java.lang.String, nqi, oqi, un9, vm9, ym9] */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public final Object d(wv0 wv0Var, String str, ym9 ym9Var, un9 un9Var, vm9 vm9Var, long j, la3 la3Var) {
        pqi pqiVar;
        nqi nqiVarC;
        vm9 vm9Var2;
        String str2;
        Object obj;
        long j2;
        un9 un9Var2;
        ym9 ym9Var2;
        oqi oqiVar;
        String strName;
        woi woiVar;
        un9 un9Var3;
        int iG;
        Integer num;
        jc3 jc3Var;
        boolean z;
        Integer num2;
        nqi nqiVar;
        String str3;
        String str4;
        String str5;
        oqi oqiVar2;
        qb9 qb9VarY;
        String strM;
        Integer num3;
        String str6;
        nqi nqiVar2;
        String str7;
        boolean z2;
        String str8;
        String str9;
        long j3;
        String strI;
        boolean z3;
        Integer numL;
        un9 un9Var4;
        Integer num4;
        Integer numJ;
        Integer num5;
        int iB;
        long jC;
        String strName2;
        oqi oqiVar3;
        long j4;
        ?? r5;
        Object objM0;
        if (la3Var instanceof pqi) {
            pqiVar = (pqi) la3Var;
            int i = pqiVar.M;
            if ((i & Integer.MIN_VALUE) != 0) {
                pqiVar.M = i - Integer.MIN_VALUE;
            } else {
                pqiVar = new pqi(this, la3Var);
            }
        } else {
            pqiVar = new pqi(this, la3Var);
        }
        Object objM1 = pqiVar.K;
        int i2 = pqiVar.M;
        un9 un9Var5 = un9.u;
        woi woiVar2 = woi.a;
        jc3 jc3Var2 = jc3.q;
        if (i2 != 0) {
            if (i2 == 1) {
                long j5 = pqiVar.H;
                nqi nqiVar3 = pqiVar.z;
                vm9Var2 = pqiVar.y;
                un9Var2 = pqiVar.x;
                ym9Var2 = pqiVar.w;
                str2 = pqiVar.v;
                d26.N(objM1);
                j2 = j5;
                obj = objM1;
                nqiVarC = nqiVar3;
            } else if (i2 == 2) {
                int i3 = pqiVar.J;
                z = pqiVar.I;
                long j6 = pqiVar.H;
                nqiVar = pqiVar.G;
                Integer num6 = pqiVar.F;
                str5 = pqiVar.E;
                String str10 = pqiVar.D;
                String str11 = pqiVar.C;
                String str12 = pqiVar.B;
                oqi oqiVar4 = pqiVar.A;
                nqi nqiVar4 = pqiVar.z;
                vm9 vm9Var3 = pqiVar.y;
                un9 un9Var6 = pqiVar.x;
                ym9 ym9Var3 = pqiVar.w;
                String str13 = pqiVar.v;
                d26.N(objM1);
                nqiVarC = nqiVar4;
                un9Var3 = un9Var5;
                woiVar = woiVar2;
                str4 = str12;
                num2 = num6;
                iG = i3;
                str3 = str10;
                strName = str11;
                ym9Var2 = ym9Var3;
                str2 = str13;
                jc3Var = jc3Var2;
                oqiVar2 = oqiVar4;
                j2 = j6;
                vm9Var2 = vm9Var3;
                un9Var2 = un9Var6;
                z2 = z;
                str9 = (String) objM1;
                str8 = str5;
                str6 = str3;
                oqiVar = oqiVar2;
                str7 = str4;
                num3 = num2;
                nqiVarC = nqiVar;
                nqiVar2 = nqiVarC;
                int i4 = iG;
                String str14 = str2;
                j3 = j2;
                String str15 = strName;
                String strC = b.c(ym9.Companion.serializer(), ym9Var2);
                if (oqiVar != null) {
                    strI = oqiVar.i();
                } else {
                    strI = null;
                }
                if (oqiVar == null && oqiVar.k()) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (oqiVar != null) {
                    numL = oqiVar.l();
                } else {
                    numL = null;
                }
                un9Var4 = un9Var3;
                if (un9Var2 != un9Var4) {
                    num4 = numL;
                } else {
                    num4 = null;
                }
                if (oqiVar != null) {
                    numJ = oqiVar.j();
                } else {
                    numJ = null;
                }
                if (un9Var2 != un9Var4) {
                    num5 = numJ;
                } else {
                    num5 = null;
                }
                if (oqiVar != null) {
                    iB = oqiVar.b();
                } else {
                    iB = 0;
                }
                int i5 = iB + 1;
                if (oqiVar != null) {
                    jC = oqiVar.c();
                } else {
                    jC = j3;
                }
                if (vm9Var2 != null) {
                    strName2 = vm9Var2.name();
                } else {
                    strName2 = null;
                }
                oqiVar3 = new oqi(str14, str7, str15, str6, z2, i4, str8, num3, str9, strC, strI, z3, i5, jC, j3, num4, num5, strName2);
                j4 = j3;
                r5 = 0;
                pqiVar.v = null;
                pqiVar.w = null;
                pqiVar.x = null;
                pqiVar.y = null;
                pqiVar.z = nqiVar2;
                pqiVar.A = null;
                pqiVar.B = null;
                pqiVar.C = null;
                pqiVar.D = null;
                pqiVar.E = null;
                pqiVar.F = null;
                pqiVar.G = null;
                pqiVar.H = j4;
                pqiVar.M = 3;
                if (nqiVarC.a(oqiVar3, pqiVar) == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 3) {
                    if (i2 == 4) {
                        d26.N(objM1);
                        return woiVar2;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                long j7 = pqiVar.H;
                nqiVar2 = pqiVar.z;
                d26.N(objM1);
                j4 = j7;
                woiVar = woiVar2;
                jc3Var = jc3Var2;
                r5 = 0;
            }
            pqiVar.v = r5;
            pqiVar.w = r5;
            pqiVar.x = r5;
            pqiVar.y = r5;
            pqiVar.z = r5;
            pqiVar.A = r5;
            pqiVar.H = j4;
            pqiVar.M = 4;
            objM0 = leg.M0(pqiVar, new mqi(r5, (byte) 2), nqiVar2.a, false, true);
            if (objM0 != jc3Var) {
                objM0 = woiVar;
            }
            if (objM0 == jc3Var) {
                return jc3Var;
            }
            return woiVar;
        }
        d26.N(objM1);
        un9Var.getClass();
        if (un9Var != un9Var5 && un9Var != un9.w && un9Var != un9.v) {
            return woiVar2;
        }
        nqiVarC = c(wv0Var);
        pqiVar.v = str;
        pqiVar.w = ym9Var;
        pqiVar.x = un9Var;
        vm9Var2 = vm9Var;
        pqiVar.y = vm9Var2;
        pqiVar.z = nqiVarC;
        pqiVar.H = j;
        pqiVar.M = 1;
        Object objM2 = leg.M0(pqiVar, new sse(str, null, (byte) 21), nqiVarC.a, true, false);
        if (objM2 == jc3Var2) {
            return jc3Var2;
        }
        str2 = str;
        obj = objM2;
        j2 = j;
        un9Var2 = un9Var;
        ym9Var2 = ym9Var;
        oqiVar = (oqi) obj;
        String strName3 = ym9Var2.d().name();
        strName = un9Var2.name();
        String strName4 = ym9Var2.e().name();
        woiVar = woiVar2;
        boolean zJ = ym9Var2.j();
        un9Var3 = un9Var5;
        iG = ym9Var2.g();
        String strF = ym9Var2.f();
        if (xcg.X0(strF)) {
            strF = oqiVar != null ? oqiVar.p() : null;
            if (strF == null) {
                strF = "";
            }
        }
        String str16 = strF;
        Integer numH = ym9Var2.h();
        if (numH != null) {
            num = numH;
        } else if (oqiVar != null) {
            numH = oqiVar.r();
            num = numH;
        } else {
            num = null;
        }
        if (oqiVar == null || (strM = oqiVar.m()) == null) {
            pqiVar.v = str2;
            pqiVar.w = ym9Var2;
            pqiVar.x = un9Var2;
            pqiVar.y = vm9Var2;
            pqiVar.z = nqiVarC;
            pqiVar.A = oqiVar;
            pqiVar.B = strName3;
            pqiVar.C = strName;
            pqiVar.D = strName4;
            pqiVar.E = str16;
            pqiVar.F = num;
            pqiVar.G = nqiVarC;
            pqiVar.H = j2;
            pqiVar.I = zJ;
            pqiVar.J = iG;
            Integer num7 = num;
            pqiVar.M = 2;
            CinopsysDatabase cinopsysDatabase = (CinopsysDatabase) this.a.get(ym9Var2.e());
            if (cinopsysDatabase == null || (qb9VarY = cinopsysDatabase.y()) == null) {
                objM1 = null;
            } else {
                objM1 = leg.M0(pqiVar, new g16(ym9Var2.g(), (Object) qb9VarY, (Enum) (ym9Var2.j() ? wh9.t : wh9.u), (ja3) null, (byte) 1), qb9VarY.a, true, false);
            }
            jc3Var = jc3Var2;
            if (objM1 == jc3Var) {
                return jc3Var;
            }
            z = zJ;
            num2 = num7;
            nqiVar = nqiVarC;
            str3 = strName4;
            str4 = strName3;
            str5 = str16;
            oqiVar2 = oqiVar;
            z2 = z;
            str9 = (String) objM1;
            str8 = str5;
            str6 = str3;
            oqiVar = oqiVar2;
            str7 = str4;
            num3 = num2;
            nqiVarC = nqiVar;
            nqiVar2 = nqiVarC;
        } else {
            num3 = num;
            str6 = strName4;
            nqiVar2 = nqiVarC;
            str7 = strName3;
            z2 = zJ;
            str8 = str16;
            str9 = strM;
            jc3Var = jc3Var2;
        }
        int i6 = iG;
        String str17 = str2;
        j3 = j2;
        String str18 = strName;
        String strC2 = b.c(ym9.Companion.serializer(), ym9Var2);
        if (oqiVar != null) {
            strI = oqiVar.i();
        } else {
            strI = null;
        }
        if (oqiVar == null) {
            z3 = false;
        } else {
            z3 = false;
        }
        if (oqiVar != null) {
            numL = oqiVar.l();
        } else {
            numL = null;
        }
        un9Var4 = un9Var3;
        if (un9Var2 != un9Var4) {
            num4 = numL;
        } else {
            num4 = null;
        }
        if (oqiVar != null) {
            numJ = oqiVar.j();
        } else {
            numJ = null;
        }
        if (un9Var2 != un9Var4) {
            num5 = numJ;
        } else {
            num5 = null;
        }
        if (oqiVar != null) {
            iB = oqiVar.b();
        } else {
            iB = 0;
        }
        int i7 = iB + 1;
        if (oqiVar != null) {
            jC = oqiVar.c();
        } else {
            jC = j3;
        }
        if (vm9Var2 != null) {
            strName2 = vm9Var2.name();
        } else {
            strName2 = null;
        }
        oqiVar3 = new oqi(str17, str7, str18, str6, z2, i6, str8, num3, str9, strC2, strI, z3, i7, jC, j3, num4, num5, strName2);
        j4 = j3;
        r5 = 0;
        pqiVar.v = null;
        pqiVar.w = null;
        pqiVar.x = null;
        pqiVar.y = null;
        pqiVar.z = nqiVar2;
        pqiVar.A = null;
        pqiVar.B = null;
        pqiVar.C = null;
        pqiVar.D = null;
        pqiVar.E = null;
        pqiVar.F = null;
        pqiVar.G = null;
        pqiVar.H = j4;
        pqiVar.M = 3;
        if (nqiVarC.a(oqiVar3, pqiVar) == jc3Var) {
            return jc3Var;
        }
        pqiVar.v = r5;
        pqiVar.w = r5;
        pqiVar.x = r5;
        pqiVar.y = r5;
        pqiVar.z = r5;
        pqiVar.A = r5;
        pqiVar.H = j4;
        pqiVar.M = 4;
        objM0 = leg.M0(pqiVar, new mqi(r5, (byte) 2), nqiVar2.a, false, true);
        if (objM0 != jc3Var) {
            objM0 = woiVar;
        }
        if (objM0 == jc3Var) {
            return jc3Var;
        }
        return woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0091  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:? A[LOOP:0: B:25:0x008b->B:35:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0058, code lost:
    
        if (r10 != r5) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(defpackage.wv0 r8, java.util.List r9, defpackage.la3 r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof defpackage.qqi
            if (r0 == 0) goto L13
            r0 = r10
            qqi r0 = (defpackage.qqi) r0
            int r1 = r0.A
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.A = r1
            goto L18
        L13:
            qqi r0 = new qqi
            r0.<init>(r7, r10)
        L18:
            java.lang.Object r10 = r0.y
            int r1 = r0.A
            r2 = 2
            r3 = 1
            r4 = 0
            jc3 r5 = defpackage.jc3.q
            if (r1 == 0) goto L3d
            if (r1 == r3) goto L35
            if (r1 != r2) goto L2f
            java.util.Iterator r7 = r0.x
            nqi r8 = r0.w
            defpackage.d26.N(r10)
            goto L8b
        L2f:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r7)
            return r4
        L35:
            nqi r7 = r0.w
            java.util.List r9 = r0.v
            defpackage.d26.N(r10)
            goto L5a
        L3d:
            defpackage.d26.N(r10)
            nqi r7 = r7.c(r8)
            r0.v = r9
            r0.w = r7
            r0.A = r3
            tgd r8 = r7.a
            pse r10 = new pse
            r1 = 29
            r10.<init>(r4, r1)
            r1 = 0
            java.lang.Object r10 = defpackage.leg.M0(r0, r10, r8, r3, r1)
            if (r10 == r5) goto La5
        L5a:
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            java.util.Set r8 = defpackage.ql2.D1(r10)
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.util.Iterator r9 = r9.iterator()
        L69:
            boolean r1 = r9.hasNext()
            if (r1 == 0) goto L84
            java.lang.Object r1 = r9.next()
            r3 = r1
            oqi r3 = (defpackage.oqi) r3
            java.lang.String r3 = r3.f()
            boolean r3 = r8.contains(r3)
            if (r3 != 0) goto L69
            r10.add(r1)
            goto L69
        L84:
            java.util.Iterator r8 = r10.iterator()
            r6 = r8
            r8 = r7
            r7 = r6
        L8b:
            boolean r9 = r7.hasNext()
            if (r9 == 0) goto La6
            java.lang.Object r9 = r7.next()
            oqi r9 = (defpackage.oqi) r9
            r0.v = r4
            r0.w = r8
            r0.x = r7
            r0.A = r2
            java.lang.Object r9 = r8.a(r9, r0)
            if (r9 != r5) goto L8b
        La5:
            return r5
        La6:
            woi r7 = defpackage.woi.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uqi.f(wv0, java.util.List, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:24:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:26:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:28:0x00bd A[PHI: r2
      0x00bd: PHI (r2v16 java.lang.String) = (r2v8 java.lang.String), (r2v17 java.lang.String) binds: [B:30:0x00c1, B:27:0x00bb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:29:0x00bf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:31:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:39:0x00de  */
    /* JADX WARN: Code duplicated, block: B:40:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x010e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public final Object g(wv0 wv0Var, int i, boolean z, String str, String str2, Integer num, la3 la3Var) {
        rqi rqiVar;
        nqi nqiVarC;
        String str3;
        Object objM0;
        String str4;
        Integer num2;
        int i2;
        boolean z2;
        String str5;
        String str6;
        nqi nqiVar;
        Iterator it;
        Integer num3;
        oqi oqiVar;
        String strM;
        String str7;
        String strP;
        Integer numR;
        Integer num4;
        oqi oqiVarA;
        int i3 = i;
        boolean z3 = z;
        if (la3Var instanceof rqi) {
            rqiVar = (rqi) la3Var;
            int i4 = rqiVar.E;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                rqiVar.E = i4 - Integer.MIN_VALUE;
            } else {
                rqiVar = new rqi(this, la3Var);
            }
        } else {
            rqiVar = new rqi(this, la3Var);
        }
        Object obj = rqiVar.C;
        int i5 = rqiVar.E;
        jc3 jc3Var = jc3.q;
        if (i5 == 0) {
            d26.N(obj);
            nqiVarC = c(wv0Var);
            rqiVar.v = str;
            str3 = str2;
            rqiVar.w = str3;
            rqiVar.x = num;
            rqiVar.y = nqiVarC;
            rqiVar.A = i3;
            rqiVar.B = z3;
            rqiVar.E = 1;
            objM0 = leg.M0(rqiVar, new fl0(i3, z3, (ja3) null), nqiVarC.a, true, false);
            if (objM0 != jc3Var) {
                str4 = str;
                num2 = num;
            }
            return jc3Var;
        }
        if (i5 == 1) {
            boolean z4 = rqiVar.B;
            int i6 = rqiVar.A;
            nqiVarC = rqiVar.y;
            Integer num5 = rqiVar.x;
            String str8 = rqiVar.w;
            str4 = rqiVar.v;
            d26.N(obj);
            z3 = z4;
            i3 = i6;
            objM0 = obj;
            num2 = num5;
            str3 = str8;
        } else {
            if (i5 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z2 = rqiVar.B;
            i2 = rqiVar.A;
            it = rqiVar.z;
            nqiVar = rqiVar.y;
            num3 = rqiVar.x;
            str6 = rqiVar.w;
            str5 = rqiVar.v;
            d26.N(obj);
        }
        while (it.hasNext()) {
            oqiVar = (oqi) it.next();
            strM = oqiVar.m();
            if (strM == null) {
                if (xcg.X0(strM)) {
                    strM = null;
                }
                if (strM != null) {
                    str7 = strM;
                } else if (str5 == null) {
                    strM = oqiVar.m();
                    str7 = strM;
                } else {
                    str7 = str5;
                }
            } else if (str5 == null) {
                strM = oqiVar.m();
                str7 = strM;
            } else {
                str7 = str5;
            }
            strP = oqiVar.p();
            if (xcg.X0(strP)) {
                if (str6 == null) {
                    strP = "";
                } else {
                    strP = str6;
                }
            }
            String str9 = strP;
            numR = oqiVar.r();
            if (numR == null) {
                num4 = num3;
            } else {
                num4 = numR;
            }
            oqiVarA = oqi.a(oqiVar, str9, num4, str7, null, null, false, null, null, 261695);
            if (!oqiVarA.equals(oqiVar)) {
                rqiVar.v = str5;
                rqiVar.w = str6;
                rqiVar.x = num3;
                rqiVar.y = nqiVar;
                rqiVar.z = it;
                rqiVar.A = i2;
                rqiVar.B = z2;
                rqiVar.E = 2;
                if (nqiVar.a(oqiVarA, rqiVar) == jc3Var) {
                    return jc3Var;
                }
            }
        }
        return woi.a;
        boolean z5 = z3;
        i2 = i3;
        z2 = z5;
        str5 = str4;
        str6 = str3;
        nqiVar = nqiVarC;
        it = ((Iterable) objM0).iterator();
        num3 = num2;
        while (it.hasNext()) {
            oqiVar = (oqi) it.next();
            strM = oqiVar.m();
            if (strM == null) {
                if (xcg.X0(strM)) {
                    strM = null;
                }
                if (strM != null) {
                    str7 = strM;
                } else if (str5 == null) {
                    strM = oqiVar.m();
                    str7 = strM;
                } else {
                    str7 = str5;
                }
            } else if (str5 == null) {
                strM = oqiVar.m();
                str7 = strM;
            } else {
                str7 = str5;
            }
            strP = oqiVar.p();
            if (xcg.X0(strP)) {
                if (str6 == null) {
                    strP = "";
                } else {
                    strP = str6;
                }
            }
            String str10 = strP;
            numR = oqiVar.r();
            if (numR == null) {
                num4 = num3;
            } else {
                num4 = numR;
            }
            oqiVarA = oqi.a(oqiVar, str10, num4, str7, null, null, false, null, null, 261695);
            if (!oqiVarA.equals(oqiVar)) {
                rqiVar.v = str5;
                rqiVar.w = str6;
                rqiVar.x = num3;
                rqiVar.y = nqiVar;
                rqiVar.z = it;
                rqiVar.A = i2;
                rqiVar.B = z2;
                rqiVar.E = 2;
                if (nqiVar.a(oqiVarA, rqiVar) == jc3Var) {
                    return jc3Var;
                }
            }
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object h(wv0 wv0Var, String str, ym9 ym9Var, la3 la3Var) {
        sqi sqiVar;
        nqi nqiVarC;
        ym9 ym9Var2;
        Object objM0;
        if (la3Var instanceof sqi) {
            sqiVar = (sqi) la3Var;
            int i = sqiVar.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                sqiVar.A = i - Integer.MIN_VALUE;
            } else {
                sqiVar = new sqi(this, la3Var);
            }
        } else {
            sqiVar = new sqi(this, la3Var);
        }
        Object obj = sqiVar.y;
        int i2 = sqiVar.A;
        ja3 ja3Var = null;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(obj);
            nqiVarC = c(wv0Var);
            ym9Var2 = ym9Var;
            sqiVar.v = ym9Var2;
            sqiVar.w = nqiVarC;
            sqiVar.A = 1;
            objM0 = leg.M0(sqiVar, new sse(str, ja3Var, (byte) 21), nqiVarC.a, true, false);
            if (objM0 != jc3Var) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            oqi oqiVar = sqiVar.x;
            d26.N(obj);
            return oqiVar;
        }
        nqiVarC = sqiVar.w;
        ym9 ym9Var3 = sqiVar.v;
        d26.N(obj);
        objM0 = obj;
        ym9Var2 = ym9Var3;
        oqi oqiVar2 = (oqi) objM0;
        if (oqiVar2 == null) {
            return null;
        }
        oqi oqiVarA = oqi.a(oqiVar2, null, null, null, b.c(ym9.Companion.serializer(), ym9Var2), null, false, null, null, 261631);
        sqiVar.v = null;
        sqiVar.w = null;
        sqiVar.x = oqiVarA;
        sqiVar.A = 2;
        return nqiVarC.a(oqiVarA, sqiVar) == jc3Var ? jc3Var : oqiVarA;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x010f  */
    /* JADX WARN: Code duplicated, block: B:39:0x012b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:? A[LOOP:0: B:32:0x0109->B:41:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public final Object i(wv0 wv0Var, int i, boolean z, cn9 cn9Var, Collection collection, la3 la3Var) {
        tqi tqiVar;
        cn9 cn9Var2;
        nqi nqiVar;
        Object obj;
        Collection collection2;
        int i2;
        boolean z2;
        ArrayList arrayList;
        nqi nqiVar2;
        Iterator it;
        oqi oqiVar;
        int i3 = i;
        boolean z3 = z;
        if (la3Var instanceof tqi) {
            tqiVar = (tqi) la3Var;
            int i4 = tqiVar.E;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                tqiVar.E = i4 - Integer.MIN_VALUE;
            } else {
                tqiVar = new tqi(this, la3Var);
            }
        } else {
            tqiVar = new tqi(this, la3Var);
        }
        Object obj2 = tqiVar.C;
        int i5 = tqiVar.E;
        int i6 = 0;
        jc3 jc3Var = jc3.q;
        if (i5 == 0) {
            d26.N(obj2);
            nqi nqiVarC = c(wv0Var);
            cn9Var2 = cn9Var;
            tqiVar.v = cn9Var2;
            tqiVar.w = collection;
            tqiVar.x = nqiVarC;
            tqiVar.A = i3;
            tqiVar.B = z3;
            tqiVar.E = 1;
            Object objM0 = leg.M0(tqiVar, new fl0(i3, z3, (ja3) null), nqiVarC.a, true, false);
            if (objM0 != jc3Var) {
                nqiVar = nqiVarC;
                obj = objM0;
                collection2 = collection;
            }
            return jc3Var;
        }
        if (i5 == 1) {
            boolean z4 = tqiVar.B;
            int i7 = tqiVar.A;
            nqi nqiVar3 = tqiVar.x;
            collection2 = tqiVar.w;
            cn9 cn9Var3 = tqiVar.v;
            d26.N(obj2);
            z3 = z4;
            i3 = i7;
            obj = obj2;
            cn9Var2 = cn9Var3;
            nqiVar = nqiVar3;
        } else {
            if (i5 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z2 = tqiVar.B;
            i2 = tqiVar.A;
            it = tqiVar.z;
            arrayList = tqiVar.y;
            nqiVar2 = tqiVar.x;
            Collection collection3 = tqiVar.w;
            d26.N(obj2);
        }
        while (it.hasNext()) {
            oqiVar = (oqi) it.next();
            tqiVar.v = null;
            tqiVar.w = null;
            tqiVar.x = nqiVar2;
            tqiVar.y = arrayList;
            tqiVar.z = it;
            tqiVar.A = i2;
            tqiVar.B = z2;
            tqiVar.E = 2;
            if (nqiVar2.a(oqiVar, tqiVar) == jc3Var) {
                return jc3Var;
            }
        }
        return arrayList;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : (Iterable) obj) {
            oqi oqiVar2 = (oqi) obj3;
            if (e77.i(oqiVar2.n(), "NOT_FOUND") && (collection2 == null || collection2.contains(oqiVar2.f()))) {
                arrayList2.add(obj3);
            }
        }
        ArrayList arrayList3 = new ArrayList(rl2.t0(arrayList2, 10));
        int size = arrayList2.size();
        while (i6 < size) {
            Object obj4 = arrayList2.get(i6);
            i6++;
            arrayList3.add(oqi.a((oqi) obj4, null, null, null, null, cn9Var2.a(), cn9Var2.d(), cn9Var2.c(), cn9Var2.b(), 160767));
        }
        boolean z5 = z3;
        i2 = i3;
        z2 = z5;
        arrayList = arrayList3;
        nqiVar2 = nqiVar;
        it = arrayList3.iterator();
        while (it.hasNext()) {
            oqiVar = (oqi) it.next();
            tqiVar.v = null;
            tqiVar.w = null;
            tqiVar.x = nqiVar2;
            tqiVar.y = arrayList;
            tqiVar.z = it;
            tqiVar.A = i2;
            tqiVar.B = z2;
            tqiVar.E = 2;
            if (nqiVar2.a(oqiVar, tqiVar) == jc3Var) {
                return jc3Var;
            }
        }
        return arrayList;
    }
}
