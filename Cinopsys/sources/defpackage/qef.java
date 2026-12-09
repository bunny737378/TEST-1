package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class qef implements w58 {
    public static final Set m = ze0.f1(new String[]{"max_items", "max_items_total", "premium_only", "list_error"});
    public final eff a;
    public final rpf b;
    public final utg c;
    public final ya8 d;
    public final ob8 e;
    public final ahd f;
    public final cof g;
    public final daf h;
    public final x58 i;
    public final ef8 j;
    public final hb7 k;
    public final v4a l;

    public qef(eff effVar, rpf rpfVar, utg utgVar, ya8 ya8Var, ob8 ob8Var, ahd ahdVar, cof cofVar, daf dafVar, x58 x58Var) {
        effVar.getClass();
        rpfVar.getClass();
        utgVar.getClass();
        ya8Var.getClass();
        ob8Var.getClass();
        ahdVar.getClass();
        cofVar.getClass();
        dafVar.getClass();
        x58Var.getClass();
        this.a = effVar;
        this.b = rpfVar;
        this.c = utgVar;
        this.d = ya8Var;
        this.e = ob8Var;
        this.f = ahdVar;
        this.g = cofVar;
        this.h = dafVar;
        this.i = x58Var;
        this.j = new ef8("SimklListSyncEngine");
        this.k = dtk.b(new n6f((byte) 5));
        this.l = new v4a();
    }

    public static ndf A(pbd pbdVar) {
        String strA = null;
        if (pbdVar.a == 429) {
            return new ndf(null, true);
        }
        if (!pbdVar.a()) {
            g4f g4fVar = h4f.Companion;
            v1 v1Var = pbdVar.e;
            String strA2 = v1Var != null ? v1Var.a() : null;
            g4fVar.getClass();
            h4f h4fVarA = g4f.a(strA2);
            if (h4fVarA != null) {
                strA = h4fVarA.a();
            }
        }
        return new ndf(strA, e77.i(strA, "rate_limit"));
    }

    public static krf G(String str, pb8 pb8Var) {
        Integer num;
        return new krf(114, edg.J0(str), null, pb8Var != null ? pb8Var.q : null, (pb8Var == null || (num = pb8Var.r) == null) ? null : String.valueOf(num.intValue()), null);
    }

    public static boolean l(za8 za8Var, z7f z7fVar) {
        Integer numA;
        if (!e77.i(z7fVar.l(), za8Var.o)) {
            return true;
        }
        cbf cbfVarA = z7fVar.a();
        return ((cbfVarA == null || (numA = cbfVarA.a()) == null) ? 0 : numA.intValue()) != za8Var.m;
    }

    public static jcf o(ArrayList arrayList, qie qieVar) {
        ArrayList arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (true) {
            Integer num = null;
            if (i2 >= size) {
                break;
            }
            Object obj = arrayList.get(i2);
            i2++;
            k3b k3bVar = (k3b) obj;
            wh9 wh9Var = (wh9) k3bVar.q;
            krf krfVar = (krf) k3bVar.t;
            if (qieVar != null) {
                num = (Integer) qieVar.b();
            }
            arrayList2.add(new k3b(wh9Var, new gcf(krfVar, num)));
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            if (((k3b) obj2).q == wh9.t) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = new ArrayList(rl2.t0(arrayList3, 10));
        int size3 = arrayList3.size();
        int i4 = 0;
        while (i4 < size3) {
            Object obj3 = arrayList3.get(i4);
            i4++;
            arrayList4.add((gcf) ((k3b) obj3).t);
        }
        if (arrayList4.isEmpty()) {
            arrayList4 = null;
        }
        ArrayList arrayList5 = new ArrayList();
        int size4 = arrayList2.size();
        int i5 = 0;
        while (i5 < size4) {
            Object obj4 = arrayList2.get(i5);
            i5++;
            if (((k3b) obj4).q == wh9.u) {
                arrayList5.add(obj4);
            }
        }
        ArrayList arrayList6 = new ArrayList(rl2.t0(arrayList5, 10));
        int size5 = arrayList5.size();
        while (i < size5) {
            Object obj5 = arrayList5.get(i);
            i++;
            arrayList6.add((gcf) ((k3b) obj5).t);
        }
        return new jcf(arrayList4, arrayList6.isEmpty() ? null : arrayList6);
    }

    public static ldf z(qef qefVar) {
        leg.X0(qefVar.j.a, null, "Simkl list write rate limited — leaving the op queued and ending the drain", false);
        return new ldf(0, 0, true);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object B(la3 la3Var, String str, List list) {
        kef kefVar;
        Iterator it;
        String str2;
        if (la3Var instanceof kef) {
            kefVar = (kef) la3Var;
            int i = kefVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                kefVar.z = i - Integer.MIN_VALUE;
            } else {
                kefVar = new kef(this, la3Var);
            }
        } else {
            kefVar = new kef(this, la3Var);
        }
        Object obj = kefVar.x;
        int i2 = kefVar.z;
        if (i2 == 0) {
            d26.N(obj);
            ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                bjb.x(((vtg) it2.next()).g(), arrayList);
            }
            it = ql2.D0(arrayList, 900).iterator();
            str2 = str;
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = kefVar.w;
            String str3 = kefVar.v;
            d26.N(obj);
            str2 = str3;
        }
        while (it.hasNext()) {
            List list2 = (List) it.next();
            kefVar.v = str2;
            kefVar.w = it;
            kefVar.z = 1;
            Object objW = this.c.w(kefVar, str2, list2);
            jc3 jc3Var = jc3.q;
            if (objW == jc3Var) {
                return jc3Var;
            }
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object C(ArrayList arrayList, idf idfVar, boolean z, um4 um4Var, la3 la3Var) throws Throwable {
        lef lefVar;
        Object acdVar;
        Iterator it;
        boolean z2;
        qef qefVar;
        if (la3Var instanceof lef) {
            lefVar = (lef) la3Var;
            int i = lefVar.B;
            if ((i & Integer.MIN_VALUE) != 0) {
                lefVar.B = i - Integer.MIN_VALUE;
            } else {
                lefVar = new lef(this, la3Var);
            }
        } else {
            lefVar = new lef(this, la3Var);
        }
        Object obj = lefVar.z;
        int i2 = lefVar.B;
        woi woiVar = woi.a;
        try {
            if (i2 == 0) {
                d26.N(obj);
                if (z && idfVar.a()) {
                    List listB = idfVar.b();
                    HashSet hashSet = new HashSet();
                    Iterator it2 = listB.iterator();
                    while (it2.hasNext()) {
                        hashSet.add(String.valueOf(((z7f) it2.next()).e()));
                    }
                    ArrayList arrayList2 = new ArrayList();
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj2 = arrayList.get(i3);
                        i3++;
                        za8 za8Var = (za8) obj2;
                        if (!ql2.E0(hashSet, za8Var.c) && !e77.i(za8Var.r, "favorite")) {
                            arrayList2.add(obj2);
                        }
                    }
                    it = arrayList2.iterator();
                    z2 = z;
                    qefVar = this;
                }
                return woiVar;
            }
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z2 = lefVar.y;
            it = lefVar.x;
            qefVar = lefVar.w;
            um4Var = lefVar.v;
            d26.N(obj);
            while (it.hasNext()) {
                za8 za8Var2 = (za8) it.next();
                ef8 ef8Var = qefVar.j;
                String str = za8Var2.c;
                ya8 ya8Var = qefVar.d;
                String str2 = za8Var2.b;
                lefVar.v = um4Var;
                lefVar.w = qefVar;
                lefVar.x = it;
                lefVar.y = z2;
                lefVar.B = 1;
                Object objA = ya8Var.a(str2, lefVar);
                jc3 jc3Var = jc3.q;
                if (objA == jc3Var) {
                    return jc3Var;
                }
            }
            acdVar = woiVar;
        } catch (Throwable th) {
            acdVar = new acd(th);
        }
        Throwable thA = dcd.a(acdVar);
        if (thA != null && (thA instanceof CancellationException)) {
            throw thA;
        }
        Throwable thA2 = dcd.a(acdVar);
        if (thA2 != null) {
            leg.g0(this.j.a, "Simkl vanished-list sweep failed", thA2);
            um4Var.b(thA2);
        }
        return woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:30:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:32:0x00cd A[PHI: r2 r3 r8 r10
      0x00cd: PHI (r2v11 za8) = (r2v8 za8), (r2v29 za8) binds: [B:27:0x00b2, B:31:0x00c8] A[DONT_GENERATE, DONT_INLINE]
      0x00cd: PHI (r3v6 z7f) = (r3v2 z7f), (r3v8 z7f) binds: [B:27:0x00b2, B:31:0x00c8] A[DONT_GENERATE, DONT_INLINE]
      0x00cd: PHI (r8v3 java.lang.String) = (r8v1 java.lang.String), (r8v5 java.lang.String) binds: [B:27:0x00b2, B:31:0x00c8] A[DONT_GENERATE, DONT_INLINE]
      0x00cd: PHI (r10v5 boolean) = (r10v1 boolean), (r10v7 boolean) binds: [B:27:0x00b2, B:31:0x00c8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:34:0x00de  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ef A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:37:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:38:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:49:0x014f  */
    /* JADX WARN: Code duplicated, block: B:51:0x0155  */
    /* JADX WARN: Code duplicated, block: B:54:0x0160 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x0162  */
    /* JADX WARN: Code duplicated, block: B:56:0x0165  */
    /* JADX WARN: Code duplicated, block: B:59:0x017d  */
    /* JADX WARN: Code duplicated, block: B:62:0x0185  */
    /* JADX WARN: Code duplicated, block: B:64:0x018f  */
    /* JADX WARN: Code duplicated, block: B:67:0x0197  */
    /* JADX WARN: Code duplicated, block: B:70:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:73:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:76:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:78:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:81:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x021d, code lost:
    
        if (r2 == r9) goto L86;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object D(defpackage.z7f r29, java.lang.String r30, boolean r31, defpackage.la3 r32) throws defpackage.mdf {
        /*
            Method dump skipped, instruction units count: 572
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qef.D(z7f, java.lang.String, boolean, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:51:0x0116  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0099, code lost:
    
        if (r12 != r9) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0143, code lost:
    
        if (r12 == r9) goto L58;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object E(defpackage.la3 r12, defpackage.za8 r13, defpackage.z7f r14, java.lang.String r15) throws defpackage.mdf {
        /*
            Method dump skipped, instruction units count: 420
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qef.E(la3, za8, z7f, java.lang.String):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:37:0x008d  */
    /* JADX WARN: Code duplicated, block: B:39:0x0093  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:61:0x00fe A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object F(la3 la3Var, za8 za8Var, z7f z7fVar, String str) {
        oef oefVar;
        z7f z7fVar2;
        String str2;
        String strA;
        String strA2;
        String str3;
        Boolean boolD;
        boolean zBooleanValue;
        String strJ;
        cbf cbfVarA;
        int iIntValue;
        String strL;
        String strK;
        String strF;
        za8 za8VarA;
        Integer numA;
        if (la3Var instanceof oef) {
            oefVar = (oef) la3Var;
            int i = oefVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                oefVar.z = i - Integer.MIN_VALUE;
            } else {
                oefVar = new oef(this, la3Var);
            }
        } else {
            oefVar = new oef(this, la3Var);
        }
        Object objD = oefVar.x;
        int i2 = oefVar.z;
        woi woiVar = woi.a;
        ya8 ya8Var = this.d;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(objD);
            String str4 = za8Var.b;
            z7fVar2 = z7fVar;
            oefVar.v = z7fVar2;
            str2 = str;
            oefVar.w = str2;
            oefVar.z = 1;
            objD = ya8Var.d(str4, oefVar);
            if (objD != jc3Var) {
            }
            return jc3Var;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                d26.N(objD);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        String str5 = oefVar.w;
        z7f z7fVar3 = oefVar.v;
        d26.N(objD);
        str2 = str5;
        z7fVar2 = z7fVar3;
        za8 za8Var2 = (za8) objD;
        if (za8Var2 != null) {
            String strG = z7fVar2.g();
            if (strG == null || (strA = wl6.a(strG)) == null) {
                strA = za8Var2.e;
            }
            String str6 = strA;
            fbf fbfVarC = z7fVar2.c();
            if (fbfVarC != null) {
                String strN = q6e.n(fbfVarC);
                if (strN != null) {
                    strA2 = wl6.a(strN);
                } else {
                    str3 = null;
                }
                boolD = z7fVar2.d();
                if (boolD != null) {
                    zBooleanValue = boolD.booleanValue();
                } else {
                    zBooleanValue = za8Var2.h;
                }
                boolean z = zBooleanValue;
                String strL2 = q6e.l(z7fVar2.i(), za8Var2.g);
                strJ = z7fVar2.j();
                if (strJ == null) {
                    strJ = za8Var2.d;
                }
                String str7 = strJ;
                String strP = q6e.p(z7fVar2, str2);
                cbfVarA = z7fVar2.a();
                if (cbfVarA != null || (numA = cbfVarA.a()) == null) {
                    iIntValue = za8Var2.m;
                } else {
                    iIntValue = numA.intValue();
                }
                int i3 = iIntValue;
                strL = z7fVar2.l();
                if (strL == null) {
                    strL = za8Var2.o;
                }
                String str8 = strL;
                boolean zM = q6e.m(z7fVar2);
                strK = z7fVar2.k();
                if (strK == null) {
                    strK = za8Var2.r;
                }
                String str9 = strK;
                strF = z7fVar2.f();
                if (strF == null) {
                    strF = za8Var2.s;
                }
                za8VarA = za8.a(za8Var2, str7, str6, str3, strL2, z, false, null, null, strP, i3, str8, zM, str9, strF, 599815);
                oefVar.v = null;
                oefVar.w = null;
                oefVar.z = 2;
                if (ya8Var.i(za8VarA, oefVar) == jc3Var) {
                    return jc3Var;
                }
            } else {
                strA2 = za8Var2.f;
            }
            str3 = strA2;
            boolD = z7fVar2.d();
            if (boolD != null) {
                zBooleanValue = boolD.booleanValue();
            } else {
                zBooleanValue = za8Var2.h;
            }
            boolean z2 = zBooleanValue;
            String strL3 = q6e.l(z7fVar2.i(), za8Var2.g);
            strJ = z7fVar2.j();
            if (strJ == null) {
                strJ = za8Var2.d;
            }
            String str10 = strJ;
            String strP2 = q6e.p(z7fVar2, str2);
            cbfVarA = z7fVar2.a();
            if (cbfVarA != null) {
                iIntValue = za8Var2.m;
            } else {
                iIntValue = za8Var2.m;
            }
            int i4 = iIntValue;
            strL = z7fVar2.l();
            if (strL == null) {
                strL = za8Var2.o;
            }
            String str11 = strL;
            boolean zM2 = q6e.m(z7fVar2);
            strK = z7fVar2.k();
            if (strK == null) {
                strK = za8Var2.r;
            }
            String str12 = strK;
            strF = z7fVar2.f();
            if (strF == null) {
                strF = za8Var2.s;
            }
            za8VarA = za8.a(za8Var2, str10, str6, str3, strL3, z2, false, null, null, strP2, i4, str11, zM2, str12, strF, 599815);
            oefVar.v = null;
            oefVar.w = null;
            oefVar.z = 2;
            if (ya8Var.i(za8VarA, oefVar) == jc3Var) {
                return jc3Var;
            }
        }
        return woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x02f8 A[LOOP:1: B:103:0x02f6->B:104:0x02f8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:107:0x0313  */
    /* JADX WARN: Code duplicated, block: B:108:0x0327  */
    /* JADX WARN: Code duplicated, block: B:110:0x032a  */
    /* JADX WARN: Code duplicated, block: B:115:0x0339  */
    /* JADX WARN: Code duplicated, block: B:119:0x034a  */
    /* JADX WARN: Code duplicated, block: B:121:0x036f  */
    /* JADX WARN: Code duplicated, block: B:127:0x0387  */
    /* JADX WARN: Code duplicated, block: B:134:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:136:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:137:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:141:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:143:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:145:0x0401  */
    /* JADX WARN: Code duplicated, block: B:147:0x0407  */
    /* JADX WARN: Code duplicated, block: B:148:0x0412  */
    /* JADX WARN: Code duplicated, block: B:150:0x0417  */
    /* JADX WARN: Code duplicated, block: B:151:0x041a  */
    /* JADX WARN: Code duplicated, block: B:154:0x0424  */
    /* JADX WARN: Code duplicated, block: B:160:0x045d  */
    /* JADX WARN: Code duplicated, block: B:165:0x0499  */
    /* JADX WARN: Code duplicated, block: B:168:0x04a1  */
    /* JADX WARN: Code duplicated, block: B:169:0x04a6  */
    /* JADX WARN: Code duplicated, block: B:173:0x02e0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:175:0x02d7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:179:0x0378 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:181:0x039a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:185:0x0385 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:193:0x0460 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:195:0x0245 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:197:0x022c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:202:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x013c A[LOOP:8: B:39:0x0136->B:41:0x013c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:45:0x016d  */
    /* JADX WARN: Code duplicated, block: B:53:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:55:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:58:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:61:0x0200  */
    /* JADX WARN: Code duplicated, block: B:63:0x0206  */
    /* JADX WARN: Code duplicated, block: B:64:0x0207 A[PHI: r0 r1 r2 r3 r6 r7 r8 r10
      0x0207: PHI (r0v21 java.util.List) = (r0v12 java.util.List), (r0v37 java.util.List) binds: [B:54:0x01c9, B:63:0x0206] A[DONT_GENERATE, DONT_INLINE]
      0x0207: PHI (r1v7 boolean) = (r1v5 boolean), (r1v31 boolean) binds: [B:54:0x01c9, B:63:0x0206] A[DONT_GENERATE, DONT_INLINE]
      0x0207: PHI (r2v10 boolean) = (r2v8 boolean), (r2v24 boolean) binds: [B:54:0x01c9, B:63:0x0206] A[DONT_GENERATE, DONT_INLINE]
      0x0207: PHI (r3v15 java.util.Set) = (r3v12 java.util.Set), (r3v23 java.util.Set) binds: [B:54:0x01c9, B:63:0x0206] A[DONT_GENERATE, DONT_INLINE]
      0x0207: PHI (r6v14 java.util.Set) = (r6v35 java.util.Set), (r6v36 java.util.Set) binds: [B:54:0x01c9, B:63:0x0206] A[DONT_GENERATE, DONT_INLINE]
      0x0207: PHI (r7v10 java.util.LinkedHashMap) = (r7v8 java.util.LinkedHashMap), (r7v13 java.util.LinkedHashMap) binds: [B:54:0x01c9, B:63:0x0206] A[DONT_GENERATE, DONT_INLINE]
      0x0207: PHI (r8v10 java.util.List) = (r8v8 java.util.List), (r8v38 java.util.List) binds: [B:54:0x01c9, B:63:0x0206] A[DONT_GENERATE, DONT_INLINE]
      0x0207: PHI (r10v13 java.lang.String) = (r10v11 java.lang.String), (r10v16 java.lang.String) binds: [B:54:0x01c9, B:63:0x0206] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:67:0x0217  */
    /* JADX WARN: Code duplicated, block: B:68:0x021b  */
    /* JADX WARN: Code duplicated, block: B:71:0x0232  */
    /* JADX WARN: Code duplicated, block: B:75:0x0249  */
    /* JADX WARN: Code duplicated, block: B:76:0x024e  */
    /* JADX WARN: Code duplicated, block: B:80:0x026c  */
    /* JADX WARN: Code duplicated, block: B:82:0x0274  */
    /* JADX WARN: Code duplicated, block: B:84:0x027e  */
    /* JADX WARN: Code duplicated, block: B:85:0x0286  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code duplicated, block: B:91:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:93:0x02bc A[PHI: r8
      0x02bc: PHI (r8v35 java.lang.Long) = (r8v34 java.lang.Long), (r8v36 java.lang.Long) binds: [B:90:0x02b4, B:92:0x02ba] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:98:0x02d4  */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0185, code lost:
    
        if (r0 != r13) goto L47;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:119:0x034a, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:41:0x013c, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object H(defpackage.la3 r54, java.lang.String r55, java.util.List r56, boolean r57, boolean r58) {
        /*
            Method dump skipped, instruction units count: 1198
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qef.H(la3, java.lang.String, java.util.List, boolean, boolean):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0115  */
    /* JADX WARN: Code duplicated, block: B:46:0x013a  */
    /* JADX WARN: Code duplicated, block: B:48:0x0142  */
    /* JADX WARN: Code duplicated, block: B:49:0x0145  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x013a -> B:47:0x0140). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object b(defpackage.vtg r17, java.util.List r18, java.util.Set r19, defpackage.za8 r20, java.lang.String r21, defpackage.la3 r22) {
        /*
            Method dump skipped, instruction units count: 394
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qef.b(vtg, java.util.List, java.util.Set, za8, java.lang.String, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:36:0x00db A[PHI: r1 r3 r10 r13 r14
      0x00db: PHI (r1v15 java.lang.Object) = (r1v14 java.lang.Object), (r1v1 java.lang.Object) binds: [B:35:0x00d9, B:21:0x0069] A[DONT_GENERATE, DONT_INLINE]
      0x00db: PHI (r3v6 za8) = (r3v5 za8), (r3v13 za8) binds: [B:35:0x00d9, B:21:0x0069] A[DONT_GENERATE, DONT_INLINE]
      0x00db: PHI (r10v3 java.util.Iterator) = (r10v2 java.util.Iterator), (r10v7 java.util.Iterator) binds: [B:35:0x00d9, B:21:0x0069] A[DONT_GENERATE, DONT_INLINE]
      0x00db: PHI (r13v3 java.lang.String) = (r13v2 java.lang.String), (r13v5 java.lang.String) binds: [B:35:0x00d9, B:21:0x0069] A[DONT_GENERATE, DONT_INLINE]
      0x00db: PHI (r14v2 z7f) = (r14v1 z7f), (r14v4 z7f) binds: [B:35:0x00d9, B:21:0x0069] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:38:0x00df  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:41:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:43:0x0108  */
    /* JADX WARN: Code duplicated, block: B:46:0x011d  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:? A[LOOP:0: B:30:0x00b0->B:56:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00d9 -> B:36:0x00db). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object c(defpackage.z7f r17, java.lang.String r18, defpackage.la3 r19) {
        /*
            Method dump skipped, instruction units count: 316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qef.c(z7f, java.lang.String, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:29:0x009b  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00d8, code lost:
    
        if (r4.i(r0, r10) == r14) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(defpackage.la3 r32, defpackage.za8 r33, defpackage.z7f r34, java.lang.String r35) {
        /*
            Method dump skipped, instruction units count: 222
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qef.d(la3, za8, z7f, java.lang.String):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(List list, la3 la3Var) {
        sdf sdfVar;
        Iterator it;
        if (la3Var instanceof sdf) {
            sdfVar = (sdf) la3Var;
            int i = sdfVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                sdfVar.y = i - Integer.MIN_VALUE;
            } else {
                sdfVar = new sdf(this, la3Var);
            }
        } else {
            sdfVar = new sdf(this, la3Var);
        }
        Object obj = sdfVar.w;
        int i2 = sdfVar.y;
        if (i2 == 0) {
            d26.N(obj);
            ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                bjb.x(((vtg) it2.next()).g(), arrayList);
            }
            it = ql2.D0(arrayList, 900).iterator();
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = sdfVar.v;
            d26.N(obj);
        }
        while (it.hasNext()) {
            List list2 = (List) it.next();
            sdfVar.v = it;
            sdfVar.y = 1;
            Object objE = this.c.e(list2, sdfVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x025b  */
    /* JADX WARN: Code duplicated, block: B:105:0x026d  */
    /* JADX WARN: Code duplicated, block: B:108:0x0274  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:39:0x00da  */
    /* JADX WARN: Code duplicated, block: B:48:0x010a  */
    /* JADX WARN: Code duplicated, block: B:50:0x011c  */
    /* JADX WARN: Code duplicated, block: B:53:0x0125  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:83:0x01d2 A[Catch: Exception -> 0x01f3, CancellationException -> 0x0272, TRY_ENTER, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x0272, blocks: (B:55:0x0135, B:56:0x0139, B:57:0x013c, B:58:0x0143, B:61:0x015d, B:63:0x0161, B:66:0x017a, B:68:0x017e, B:71:0x0197, B:73:0x019a, B:76:0x01b3, B:78:0x01b6, B:81:0x01cf, B:83:0x01d2, B:86:0x01eb, B:14:0x0049, B:17:0x005a, B:20:0x006b, B:23:0x007c, B:26:0x008d, B:29:0x009e), top: B:110:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x01e7  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:99:0x023d -> B:100:0x023e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object f(defpackage.la3 r24) {
        /*
            Method dump skipped, instruction units count: 684
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qef.f(la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a7, code lost:
    
        if (r5.x(r2, "error_waiting_for_list_creation", r13) != r11) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00fc, code lost:
    
        if (e(r14, r2) == r11) goto L46;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(java.util.List r14, defpackage.za8 r15, java.lang.String r16, java.lang.String r17, defpackage.la3 r18) {
        /*
            Method dump skipped, instruction units count: 261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qef.g(java.util.List, za8, java.lang.String, java.lang.String, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:82:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:84:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:85:0x01f8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:89:0x0202  */
    /* JADX WARN: Code duplicated, block: B:91:0x021b  */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x01f8, code lost:
    
        if (r17 != r5) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01fa, code lost:
    
        if (r6 == r5) goto L94;
     */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v15, types: [java.lang.String, java.util.ArrayList, java.util.HashSet, java.util.List, ya8] */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17, types: [java.lang.Object, java.lang.String, java.util.ArrayList, java.util.HashSet, java.util.List, ya8] */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(java.lang.String r19, java.util.List r20, defpackage.mcf r21, defpackage.la3 r22) {
        /*
            Method dump skipped, instruction units count: 577
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qef.h(java.lang.String, java.util.List, mcf, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(vtg vtgVar, String str, int i, String str2, la3 la3Var) {
        wdf wdfVar;
        if (la3Var instanceof wdf) {
            wdfVar = (wdf) la3Var;
            int i2 = wdfVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                wdfVar.x = i2 - Integer.MIN_VALUE;
            } else {
                wdfVar = new wdf(this, la3Var);
            }
        } else {
            wdfVar = new wdf(this, la3Var);
        }
        Object obj = wdfVar.v;
        int i3 = wdfVar.x;
        if (i3 == 0) {
            d26.N(obj);
            this.j.b(str + " failed (" + i + "): " + str2);
            long jG = vtgVar.g();
            if (str2 == null) {
                str2 = bjb.C(i, "HTTP ");
            }
            wdfVar.x = 1;
            Object objV = this.c.v(jG, wdfVar, str2);
            jc3 jc3Var = jc3.q;
            if (objV == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return new ldf(0, 1);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x005e  */
    /* JADX WARN: Code duplicated, block: B:19:0x007a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x007b  */
    /* JADX WARN: Code duplicated, block: B:51:0x0116  */
    /* JADX WARN: Code duplicated, block: B:58:0x012e  */
    /* JADX WARN: Code duplicated, block: B:60:0x0139  */
    /* JADX WARN: Code duplicated, block: B:65:0x0148  */
    /* JADX WARN: Code duplicated, block: B:67:0x014b  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x007b -> B:21:0x0082). Please report as a decompilation issue!!! */
    public final Object j(long j, int i, la3 la3Var) throws mdf {
        xdf xdfVar;
        long j2;
        ArrayList arrayList;
        xdf xdfVar2;
        m1d m1dVar;
        Integer num;
        boolean z;
        int iIntValue;
        int i2;
        boolean z2;
        int i3;
        ArrayList arrayList2;
        Object objB;
        jc3 jc3Var;
        int i4;
        Integer num2;
        ArrayList arrayList3;
        int iIntValue2;
        Integer numB;
        Integer numA;
        String str = this.j.a;
        if (la3Var instanceof xdf) {
            xdfVar = (xdf) la3Var;
            int i5 = xdfVar.D;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                xdfVar.D = i5 - Integer.MIN_VALUE;
            } else {
                xdfVar = new xdf(this, la3Var);
            }
        } else {
            xdfVar = new xdf(this, la3Var);
        }
        Object obj = xdfVar.B;
        int i6 = xdfVar.D;
        int i7 = 1;
        if (i6 == 0) {
            ArrayList arrayListV = tb2.v(obj);
            m1d m1dVar2 = new m1d();
            m1dVar2.q = 1;
            j2 = j;
            arrayList = arrayListV;
            xdfVar2 = xdfVar;
            m1dVar = m1dVar2;
            num = null;
            z = true;
            iIntValue = i;
            i3 = m1dVar.q;
            if (i3 <= 20) {
                xdfVar2.y = arrayList;
                xdfVar2.z = m1dVar;
                xdfVar2.A = num;
                xdfVar2.v = j2;
                xdfVar2.w = iIntValue;
                xdfVar2.x = z;
                xdfVar2.D = i7;
                arrayList2 = arrayList;
                objB = this.a.b(j2, i3, 500, xdfVar2);
                jc3Var = jc3.q;
                if (objB == jc3Var) {
                    return jc3Var;
                }
                i4 = iIntValue;
                obj = objB;
                num2 = num;
                xdfVar = xdfVar2;
                arrayList3 = arrayList2;
            } else {
                i2 = i7;
            }
            if (!arrayList.isEmpty() && iIntValue != 0) {
                vm4.n(fk2.p(iIntValue, j2, "Simkl list ", " returned no rows for "), " items");
                return null;
            }
            if (z) {
                leg.X0(str, null, bjb.k(j2, "Simkl list ", " stopped at the 20-page bound"), false);
            }
            if (num != null) {
                iIntValue = num.intValue();
            }
            if (!z || arrayList.size() < iIntValue) {
                z2 = 0;
            } else {
                z2 = i2;
            }
            if (z2 == 0) {
                StringBuilder sbP = fk2.p(arrayList.size(), j2, "Simkl list ", " read ");
                sbP.append(" of ");
                sbP.append(iIntValue);
                sbP.append(" items; deletions withheld");
                leg.X0(str, null, sbP.toString(), false);
            }
            return new kdf(arrayList, z2);
        }
        if (i6 != 1) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        z = xdfVar.x;
        i4 = xdfVar.w;
        j2 = xdfVar.v;
        num2 = xdfVar.A;
        m1d m1dVar3 = xdfVar.z;
        arrayList3 = xdfVar.y;
        d26.N(obj);
        m1dVar = m1dVar3;
        pbd pbdVar = (pbd) obj;
        c8f c8fVar = (c8f) pbdVar.d;
        if (pbdVar.a() || c8fVar == null) {
            w46.h(bjb.s(fk2.p(m1dVar.q, j2, "Simkl list ", " items page "), ": HTTP ", pbdVar.a));
            return null;
        }
        if (c8fVar.c()) {
            throw new mdf();
        }
        List listA = c8fVar.a();
        if (listA == null) {
            throw new IllegalStateException(("Simkl list " + j2 + " returned no items key").toString());
        }
        vl2.x0(arrayList3, listA);
        wcf wcfVarB = c8fVar.b();
        if (wcfVarB != null && (numA = wcfVarB.a()) != null) {
            num2 = numA;
        }
        wcf wcfVarB2 = c8fVar.b();
        if (wcfVarB2 == null || (numB = wcfVarB2.b()) == null) {
            i2 = i7;
            iIntValue2 = i2;
        } else {
            iIntValue2 = numB.intValue();
            i2 = i7;
        }
        if (m1dVar.q >= iIntValue2 || listA.isEmpty()) {
            z = false;
            iIntValue = i4;
            num = num2;
            arrayList = arrayList3;
        } else {
            m1dVar.q++;
            i7 = i2;
            iIntValue = i4;
            arrayList = arrayList3;
            xdfVar2 = xdfVar;
            num = num2;
            i3 = m1dVar.q;
            if (i3 <= 20) {
                xdfVar2.y = arrayList;
                xdfVar2.z = m1dVar;
                xdfVar2.A = num;
                xdfVar2.v = j2;
                xdfVar2.w = iIntValue;
                xdfVar2.x = z;
                xdfVar2.D = i7;
                arrayList2 = arrayList;
                objB = this.a.b(j2, i3, 500, xdfVar2);
                jc3Var = jc3.q;
                if (objB == jc3Var) {
                    return jc3Var;
                }
                i4 = iIntValue;
                obj = objB;
                num2 = num;
                xdfVar = xdfVar2;
                arrayList3 = arrayList2;
                pbd pbdVar2 = (pbd) obj;
                c8f c8fVar2 = (c8f) pbdVar2.d;
                if (pbdVar2.a()) {
                }
                w46.h(bjb.s(fk2.p(m1dVar.q, j2, "Simkl list ", " items page "), ": HTTP ", pbdVar2.a));
                return null;
            }
            i2 = i7;
        }
        if (!arrayList.isEmpty()) {
        }
        if (z) {
            leg.X0(str, null, bjb.k(j2, "Simkl list ", " stopped at the 20-page bound"), false);
        }
        if (num != null) {
            iIntValue = num.intValue();
        }
        if (z) {
            z2 = 0;
        } else {
            z2 = 0;
        }
        if (z2 == 0) {
            StringBuilder sbP2 = fk2.p(arrayList.size(), j2, "Simkl list ", " read ");
            sbP2.append(" of ");
            sbP2.append(iIntValue);
            sbP2.append(" items; deletions withheld");
            leg.X0(str, null, sbP2.toString(), false);
        }
        return new kdf(arrayList, z2);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0040  */
    /* JADX WARN: Code duplicated, block: B:19:0x0054 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0055  */
    /* JADX WARN: Code duplicated, block: B:23:0x0060  */
    /* JADX WARN: Code duplicated, block: B:25:0x0066  */
    /* JADX WARN: Code duplicated, block: B:27:0x0069  */
    /* JADX WARN: Code duplicated, block: B:29:0x006f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0071  */
    /* JADX WARN: Code duplicated, block: B:32:0x0074  */
    /* JADX WARN: Code duplicated, block: B:33:0x0079  */
    /* JADX WARN: Code duplicated, block: B:35:0x007c  */
    /* JADX WARN: Code duplicated, block: B:37:0x009d  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:46:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Instruction removed from duplicated block: B:35:0x007c, please report this as an issue */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0055 -> B:21:0x0058). Please report as a decompilation issue!!! */
    public final Object k(String str, la3 la3Var) {
        ydf ydfVar;
        ArrayList arrayListV;
        String str2;
        int i;
        Object objC;
        jc3 jc3Var;
        String str3;
        List listA;
        int iIntValue;
        Integer numB;
        o8f o8fVar;
        if (la3Var instanceof ydf) {
            ydfVar = (ydf) la3Var;
            int i2 = ydfVar.A;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ydfVar.A = i2 - Integer.MIN_VALUE;
            } else {
                ydfVar = new ydf(this, la3Var);
            }
        } else {
            ydfVar = new ydf(this, la3Var);
        }
        Object obj = ydfVar.y;
        int i3 = ydfVar.A;
        ef8 ef8Var = this.j;
        if (i3 == 0) {
            arrayListV = tb2.v(obj);
            str2 = str;
            i = 1;
            if (i <= 20) {
                leg.X0(ef8Var.a, null, "Simkl list index stopped at the 20-page bound", false);
                return new idf(arrayListV, false);
            }
            ydfVar.v = str2;
            ydfVar.w = arrayListV;
            ydfVar.x = i;
            ydfVar.A = 1;
            objC = eff.c(this.a, str2, i, ydfVar, 12);
            jc3Var = jc3.q;
            if (objC == jc3Var) {
                return jc3Var;
            }
            str3 = str2;
            obj = objC;
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = ydfVar.x;
            arrayListV = ydfVar.w;
            str3 = ydfVar.v;
            d26.N(obj);
        }
        pbd pbdVar = (pbd) obj;
        o8f o8fVar2 = (o8f) pbdVar.d;
        if (o8fVar2 == null) {
            listA = null;
        } else {
            if (!o8fVar2.c()) {
                return hdf.a;
            }
            if (pbdVar.a()) {
                o8fVar = o8fVar2;
            } else {
                o8fVar = null;
            }
            if (o8fVar != null) {
                listA = o8fVar.a();
            } else {
                listA = null;
            }
        }
        if (listA != null) {
            String str4 = "Simkl list index page " + i + " unreadable: HTTP " + pbdVar.a;
            ef8Var.b(str4);
            return arrayListV.isEmpty() ? new gdf(str4) : new idf(arrayListV, false);
        }
        vl2.x0(arrayListV, listA);
        wcf wcfVarB = o8fVar2.b();
        if (wcfVarB != null || (numB = wcfVarB.b()) == null) {
            iIntValue = 1;
        } else {
            iIntValue = numB.intValue();
        }
        if (i < iIntValue || listA.isEmpty()) {
            return new idf(arrayListV, true);
        }
        i++;
        str2 = str3;
        if (i <= 20) {
            leg.X0(ef8Var.a, null, "Simkl list index stopped at the 20-page bound", false);
            return new idf(arrayListV, false);
        }
        ydfVar.v = str2;
        ydfVar.w = arrayListV;
        ydfVar.x = i;
        ydfVar.A = 1;
        objC = eff.c(this.a, str2, i, ydfVar, 12);
        jc3Var = jc3.q;
        if (objC == jc3Var) {
            return jc3Var;
        }
        str3 = str2;
        obj = objC;
        pbd pbdVar2 = (pbd) obj;
        o8f o8fVar3 = (o8f) pbdVar2.d;
        if (o8fVar3 == null) {
            listA = null;
        } else {
            if (!o8fVar3.c()) {
                return hdf.a;
            }
            if (pbdVar2.a()) {
                o8fVar = o8fVar3;
            } else {
                o8fVar = null;
            }
            if (o8fVar != null) {
                listA = o8fVar.a();
            } else {
                listA = null;
            }
        }
        if (listA != null) {
            vl2.x0(arrayListV, listA);
            wcf wcfVarB2 = o8fVar3.b();
            if (wcfVarB2 != null) {
                iIntValue = 1;
            } else {
                iIntValue = 1;
            }
            if (i < iIntValue) {
            }
            return new idf(arrayListV, true);
        }
        String str5 = "Simkl list index page " + i + " unreadable: HTTP " + pbdVar2.a;
        ef8Var.b(str5);
        if (arrayListV.isEmpty()) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object m(z7f z7fVar, String str, la3 la3Var) {
        zdf zdfVar;
        z7f z7fVar2;
        String str2;
        Integer numA;
        String strN;
        if (la3Var instanceof zdf) {
            zdfVar = (zdf) la3Var;
            int i = zdfVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                zdfVar.z = i - Integer.MIN_VALUE;
            } else {
                zdfVar = new zdf(this, la3Var);
            }
        } else {
            zdfVar = new zdf(this, la3Var);
        }
        Object obj = zdfVar.x;
        int i2 = zdfVar.z;
        String strA = null;
        if (i2 == 0) {
            d26.N(obj);
            String string = bn1.Y().toString();
            gu3 gu3Var = gu3.a;
            String strB = gu3.B();
            String strValueOf = String.valueOf(z7fVar.e());
            String strJ = z7fVar.j();
            if (strJ == null) {
                strJ = String.valueOf(z7fVar.e());
            }
            String str3 = strJ;
            String strG = z7fVar.g();
            if (strG == null) {
                strG = "";
            }
            String strA2 = wl6.a(strG);
            fbf fbfVarC = z7fVar.c();
            if (fbfVarC != null && (strN = q6e.n(fbfVarC)) != null) {
                strA = wl6.a(strN);
            }
            String str4 = strA;
            String strL = q6e.l(z7fVar.i(), "private");
            Boolean boolD = z7fVar.d();
            int iIntValue = 0;
            boolean zBooleanValue = boolD != null ? boolD.booleanValue() : false;
            String strP = q6e.p(z7fVar, str);
            cbf cbfVarA = z7fVar.a();
            if (cbfVarA != null && (numA = cbfVarA.a()) != null) {
                iIntValue = numA.intValue();
            }
            int i3 = iIntValue;
            String strB2 = z7fVar.b();
            String str5 = strB2 == null ? strB : strB2;
            String strL2 = z7fVar.l();
            za8 za8Var = new za8(string, strValueOf, str3, strA2, str4, strL, zBooleanValue, false, null, null, strP, i3, str5, strL2 == null ? strB : strL2, q6e.m(z7fVar), z7fVar.k(), z7fVar.f(), 591617);
            z7fVar2 = z7fVar;
            zdfVar.v = z7fVar2;
            zdfVar.w = string;
            zdfVar.z = 1;
            Object objF = this.d.f(za8Var, zdfVar);
            jc3 jc3Var = jc3.q;
            if (objF == jc3Var) {
                return jc3Var;
            }
            str2 = string;
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str2 = zdfVar.w;
            z7f z7fVar3 = zdfVar.v;
            d26.N(obj);
            z7fVar2 = z7fVar3;
        }
        z7fVar2.getClass();
        return str2;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0095  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a8 A[PHI: r11 r12
      0x00a8: PHI (r11v6 boolean) = (r11v5 boolean), (r11v11 boolean) binds: [B:33:0x00a6, B:17:0x003b] A[DONT_GENERATE, DONT_INLINE]
      0x00a8: PHI (r12v13 java.lang.Object) = (r12v12 java.lang.Object), (r12v1 java.lang.Object) binds: [B:33:0x00a6, B:17:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:36:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00bf, code lost:
    
        if (r12 == r9) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object n(defpackage.la3 r12, java.lang.String r13, boolean r14) {
        /*
            Method dump skipped, instruction units count: 208
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qef.n(la3, java.lang.String, boolean):java.lang.Object");
    }

    public final String p(vtg vtgVar) {
        Object acdVar;
        String strN = vtgVar.n();
        if (strN == null) {
            return null;
        }
        try {
            acdVar = ((z38) this.k.b(z38.Companion.serializer(), strN)).b();
        } catch (Throwable th) {
            acdVar = new acd(th);
        }
        return (String) (acdVar instanceof acd ? null : acdVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object q(vtg vtgVar, String str, la3 la3Var) {
        bef befVar;
        if (la3Var instanceof bef) {
            befVar = (bef) la3Var;
            int i = befVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                befVar.y = i - Integer.MIN_VALUE;
            } else {
                befVar = new bef(this, la3Var);
            }
        } else {
            befVar = new bef(this, la3Var);
        }
        Object obj = befVar.w;
        int i2 = befVar.y;
        if (i2 == 0) {
            d26.N(obj);
            if (!e77.i(vtgVar.h(), "error_list_limit_reached_backend")) {
                this.i.a.l("error_list_limit_reached_backend");
            }
            List listN = bn1.N(new Long(vtgVar.g()));
            befVar.v = str;
            befVar.y = 1;
            Object objX = this.c.x(befVar, "error_list_limit_reached_backend", listN);
            jc3 jc3Var = jc3.q;
            if (objX == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = befVar.v;
            d26.N(obj);
        }
        leg.X0(this.j.a, null, bjb.p("CREATE_LIST refused: ", str), false);
        return new ldf(0, 0);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0249  */
    /* JADX WARN: Code duplicated, block: B:102:0x024d  */
    /* JADX WARN: Code duplicated, block: B:104:0x0255  */
    /* JADX WARN: Code duplicated, block: B:106:0x0282  */
    /* JADX WARN: Code duplicated, block: B:109:0x028b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:110:0x028c  */
    /* JADX WARN: Code duplicated, block: B:112:0x0298  */
    /* JADX WARN: Code duplicated, block: B:114:0x029e  */
    /* JADX WARN: Code duplicated, block: B:116:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:117:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:120:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:121:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:124:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:127:0x030a  */
    /* JADX WARN: Code duplicated, block: B:129:0x030f  */
    /* JADX WARN: Code duplicated, block: B:131:0x0319 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:138:0x0355  */
    /* JADX WARN: Code duplicated, block: B:140:0x035b  */
    /* JADX WARN: Code duplicated, block: B:144:0x037d  */
    /* JADX WARN: Code duplicated, block: B:146:0x0389  */
    /* JADX WARN: Code duplicated, block: B:151:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:153:0x03cc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:154:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:46:0x013a  */
    /* JADX WARN: Code duplicated, block: B:48:0x0140  */
    /* JADX WARN: Code duplicated, block: B:50:0x0159 A[PHI: r0 r2 r3
      0x0159: PHI (r0v52 java.lang.Object) = (r0v49 java.lang.Object), (r0v1 java.lang.Object) binds: [B:49:0x0157, B:28:0x00ab] A[DONT_GENERATE, DONT_INLINE]
      0x0159: PHI (r2v29 z48) = (r2v20 z48), (r2v34 z48) binds: [B:49:0x0157, B:28:0x00ab] A[DONT_GENERATE, DONT_INLINE]
      0x0159: PHI (r3v31 ??) = (r3v51 ??), (r3v52 ??) binds: [B:49:0x0157, B:28:0x00ab] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:52:0x015d  */
    /* JADX WARN: Code duplicated, block: B:56:0x0176  */
    /* JADX WARN: Code duplicated, block: B:58:0x017a  */
    /* JADX WARN: Code duplicated, block: B:62:0x0193  */
    /* JADX WARN: Code duplicated, block: B:64:0x0197  */
    /* JADX WARN: Code duplicated, block: B:68:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:70:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:73:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:76:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:78:0x01f6 A[Catch: all -> 0x020d, TRY_ENTER, TryCatch #1 {all -> 0x020d, blocks: (B:22:0x0082, B:80:0x020a, B:78:0x01f6), top: B:161:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code duplicated, block: B:94:0x022a  */
    /* JADX WARN: Code duplicated, block: B:97:0x0234  */
    /* JADX WARN: Code duplicated, block: B:99:0x0248 A[RETURN] */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x034a, code lost:
    
        if (r13.d(r2, r6) != r15) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0375, code lost:
    
        if (r13.v(r0, r6, "CREATE_LIST returned no list") != r15) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x03e6, code lost:
    
        if (r13.v(r0, r6, "CREATE_LIST probe failed") == r15) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00ea, code lost:
    
        if (r13.v(r7, r6, "Missing payload") != r15) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0131, code lost:
    
        if (r13.v(r7, r6, r0) == r15) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x016e, code lost:
    
        if (r13.d(r0, r6) != r15) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x018b, code lost:
    
        if (r13.d(r0, r6) != r15) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x01c2, code lost:
    
        if (r13.d(r0, r6) != r15) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0208, code lost:
    
        if (r0 != r15) goto L80;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:64:0x0197, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r18v0 */
    /* JADX WARN: Type inference failed for: r18v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r22v1 */
    /* JADX WARN: Type inference failed for: r23v0, types: [qef] */
    /* JADX WARN: Type inference failed for: r2v0, types: [vtg] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11, types: [vtg] */
    /* JADX WARN: Type inference failed for: r2v14, types: [vtg] */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v3, types: [vtg] */
    /* JADX WARN: Type inference failed for: r2v40 */
    /* JADX WARN: Type inference failed for: r2v44 */
    /* JADX WARN: Type inference failed for: r2v46 */
    /* JADX WARN: Type inference failed for: r2v47 */
    /* JADX WARN: Type inference failed for: r2v48 */
    /* JADX WARN: Type inference failed for: r2v49 */
    /* JADX WARN: Type inference failed for: r2v50 */
    /* JADX WARN: Type inference failed for: r2v51 */
    /* JADX WARN: Type inference failed for: r2v52 */
    /* JADX WARN: Type inference failed for: r2v53 */
    /* JADX WARN: Type inference failed for: r2v54 */
    /* JADX WARN: Type inference failed for: r2v55 */
    /* JADX WARN: Type inference failed for: r2v56 */
    /* JADX WARN: Type inference failed for: r2v57 */
    /* JADX WARN: Type inference failed for: r2v58 */
    /* JADX WARN: Type inference failed for: r2v59 */
    /* JADX WARN: Type inference failed for: r2v6, types: [vtg] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15, types: [za8] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v3, types: [int] */
    /* JADX WARN: Type inference failed for: r3v30, types: [vtg] */
    /* JADX WARN: Type inference failed for: r3v31, types: [vtg] */
    /* JADX WARN: Type inference failed for: r3v37 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v40 */
    /* JADX WARN: Type inference failed for: r3v42 */
    /* JADX WARN: Type inference failed for: r3v45 */
    /* JADX WARN: Type inference failed for: r3v46 */
    /* JADX WARN: Type inference failed for: r3v47 */
    /* JADX WARN: Type inference failed for: r3v48 */
    /* JADX WARN: Type inference failed for: r3v49 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v50 */
    /* JADX WARN: Type inference failed for: r3v51 */
    /* JADX WARN: Type inference failed for: r3v52 */
    /* JADX WARN: Type inference failed for: r3v6, types: [z48] */
    /* JADX WARN: Type inference failed for: r4v0, types: [ef8] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11, types: [vtg] */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15, types: [za8] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r4v37 */
    /* JADX WARN: Type inference failed for: r4v38 */
    /* JADX WARN: Type inference failed for: r4v39 */
    /* JADX WARN: Type inference failed for: r4v40 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v34 */
    /* JADX WARN: Type inference failed for: r5v35 */
    /* JADX WARN: Type inference failed for: r5v36 */
    /* JADX WARN: Type inference failed for: r5v37 */
    /* JADX WARN: Type inference failed for: r5v38 */
    /* JADX WARN: Type inference failed for: r5v39 */
    /* JADX WARN: Type inference failed for: r5v4, types: [za8] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v1, types: [vtg] */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17, types: [vtg] */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object r(defpackage.vtg r24, defpackage.la3 r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1048
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qef.r(vtg, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:41:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:43:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:45:0x0102  */
    /* JADX WARN: Code duplicated, block: B:50:0x011f  */
    /* JADX WARN: Code duplicated, block: B:54:0x0136  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006a, code lost:
    
        if (r12.v(r7, r6, "Missing payload") == r14) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a9, code lost:
    
        if (r12.v(r7, r6, r0) != r14) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x012e, code lost:
    
        if (r12.d(r0, r9) != r14) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0144, code lost:
    
        if (r12.d(r0, r6) == r14) goto L56;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object s(defpackage.vtg r18, defpackage.la3 r19) {
        /*
            Method dump skipped, instruction units count: 352
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qef.s(vtg, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:103:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:105:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:107:0x0321  */
    /* JADX WARN: Code duplicated, block: B:111:0x0330  */
    /* JADX WARN: Code duplicated, block: B:113:0x0335  */
    /* JADX WARN: Code duplicated, block: B:115:0x033b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:116:0x033d  */
    /* JADX WARN: Code duplicated, block: B:120:0x0371  */
    /* JADX WARN: Code duplicated, block: B:123:0x037d  */
    /* JADX WARN: Code duplicated, block: B:125:0x0381  */
    /* JADX WARN: Code duplicated, block: B:127:0x0399  */
    /* JADX WARN: Code duplicated, block: B:129:0x039d  */
    /* JADX WARN: Code duplicated, block: B:131:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:133:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:135:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:137:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:139:0x0406  */
    /* JADX WARN: Code duplicated, block: B:142:0x0427  */
    /* JADX WARN: Code duplicated, block: B:145:0x0433  */
    /* JADX WARN: Code duplicated, block: B:147:0x045e  */
    /* JADX WARN: Code duplicated, block: B:150:0x047c  */
    /* JADX WARN: Code duplicated, block: B:156:0x04a1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:165:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:166:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:167:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:168:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:169:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:170:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:171:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:42:0x010e  */
    /* JADX WARN: Code duplicated, block: B:45:0x011a  */
    /* JADX WARN: Code duplicated, block: B:47:0x012d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0137  */
    /* JADX WARN: Code duplicated, block: B:53:0x0142  */
    /* JADX WARN: Code duplicated, block: B:55:0x0145 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:67:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:71:0x01c8 A[LOOP:1: B:69:0x01c2->B:71:0x01c8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:75:0x0207  */
    /* JADX WARN: Code duplicated, block: B:80:0x0227  */
    /* JADX WARN: Code duplicated, block: B:84:0x0237  */
    /* JADX WARN: Code duplicated, block: B:86:0x024f  */
    /* JADX WARN: Code duplicated, block: B:89:0x0255  */
    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    /* JADX WARN: Code duplicated, block: B:92:0x025e  */
    /* JADX WARN: Code duplicated, block: B:94:0x0265  */
    /* JADX WARN: Code duplicated, block: B:97:0x027a A[LOOP:0: B:95:0x0274->B:97:0x027a, LOOP_END] */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23, types: [java.lang.Long, java.lang.String, java.lang.Throwable, java.util.LinkedHashMap, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v26, types: [java.lang.Long, java.lang.String, java.util.LinkedHashMap, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r7v6 java.lang.String, still in use, count: 2, list:
          (r7v6 java.lang.String) from 0x00f6: IF  (r7v6 java.lang.String) == (null java.lang.String)  -> B:164:? A[HIDDEN] (LINE:247)
          (r7v6 java.lang.String) from 0x00fa: PHI (r7 I:??) = (r7v1 java.lang.String), (r7v6 java.lang.String) binds: [B:38:0x00f9, B:163:0x00fa] A[DONT_GENERATE, DONT_INLINE]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    public final java.lang.Object t(java.util.List r21, boolean r22, defpackage.la3 r23) {
        /*
            Method dump skipped, instruction units count: 1218
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qef.t(java.util.List, boolean, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object u(la3 la3Var) throws Throwable {
        fef fefVar;
        v4a v4aVar;
        Throwable th;
        v4a v4aVar2;
        if (la3Var instanceof fef) {
            fefVar = (fef) la3Var;
            int i = fefVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                fefVar.y = i - Integer.MIN_VALUE;
            } else {
                fefVar = new fef(this, la3Var);
            }
        } else {
            fefVar = new fef(this, la3Var);
        }
        Object obj = fefVar.w;
        int i2 = fefVar.y;
        Object obj2 = jc3.q;
        try {
            if (i2 == 0) {
                d26.N(obj);
                v4aVar = this.l;
                fefVar.v = v4aVar;
                fefVar.y = 1;
                if (v4aVar.c(fefVar) != obj2) {
                }
                return obj2;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                v4aVar2 = fefVar.v;
                try {
                    d26.N(obj);
                    v68 v68Var = (v68) obj;
                    v4aVar2.g(null);
                    return v68Var;
                } catch (Throwable th2) {
                    th = th2;
                    v4aVar2.g(null);
                    throw th;
                }
            }
            v4a v4aVar3 = fefVar.v;
            d26.N(obj);
            v4aVar = v4aVar3;
            fefVar.v = v4aVar;
            fefVar.y = 2;
            Object objF = f(fefVar);
            if (objF != obj2) {
                v4a v4aVar4 = v4aVar;
                obj = objF;
                v4aVar2 = v4aVar4;
                v68 v68Var2 = (v68) obj;
                v4aVar2.g(null);
                return v68Var2;
            }
            return obj2;
        } catch (Throwable th3) {
            v4a v4aVar5 = v4aVar;
            th = th3;
            v4aVar2 = v4aVar5;
            v4aVar2.g(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:121:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:124:0x02f8 A[LOOP:0: B:122:0x02f2->B:124:0x02f8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:132:0x034a  */
    /* JADX WARN: Code duplicated, block: B:134:0x0350  */
    /* JADX WARN: Code duplicated, block: B:136:0x0356  */
    /* JADX WARN: Code duplicated, block: B:141:0x0384  */
    /* JADX WARN: Code duplicated, block: B:145:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:17:0x0059 A[PHI: r0 r1 r2 r3 r4 r8 r13 r18
      0x0059: PHI (r0v67 java.lang.Object) = (r0v66 java.lang.Object), (r0v1 java.lang.Object) binds: [B:126:0x0335, B:16:0x004c] A[DONT_GENERATE, DONT_INLINE]
      0x0059: PHI (r1v8 qef) = (r1v7 qef), (r1v0 qef) binds: [B:126:0x0335, B:16:0x004c] A[DONT_GENERATE, DONT_INLINE]
      0x0059: PHI (r2v42 java.util.Iterator) = (r2v40 java.util.Iterator), (r2v48 java.util.Iterator) binds: [B:126:0x0335, B:16:0x004c] A[DONT_GENERATE, DONT_INLINE]
      0x0059: PHI (r3v4 gef) = (r3v3 gef), (r3v2 gef) binds: [B:126:0x0335, B:16:0x004c] A[DONT_GENERATE, DONT_INLINE]
      0x0059: PHI (r4v28 m1d) = (r4v27 m1d), (r4v32 m1d) binds: [B:126:0x0335, B:16:0x004c] A[DONT_GENERATE, DONT_INLINE]
      0x0059: PHI (r8v3 java.lang.Long) = (r8v2 java.lang.Long), (r8v4 java.lang.Long) binds: [B:126:0x0335, B:16:0x004c] A[DONT_GENERATE, DONT_INLINE]
      0x0059: PHI (r13v22 vtg) = (r13v21 vtg), (r13v23 vtg) binds: [B:126:0x0335, B:16:0x004c] A[DONT_GENERATE, DONT_INLINE]
      0x0059: PHI (r18v7 utg) = (r18v6 utg), (r18v8 utg) binds: [B:126:0x0335, B:16:0x004c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:126:0x0335 -> B:17:0x0059). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object v(defpackage.vtg r21, defpackage.la3 r22) {
        /*
            Method dump skipped, instruction units count: 1048
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qef.v(vtg, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:40:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:43:0x0102  */
    /* JADX WARN: Code duplicated, block: B:46:0x010b  */
    /* JADX WARN: Code duplicated, block: B:48:0x010e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0110  */
    /* JADX WARN: Code duplicated, block: B:51:0x0123  */
    /* JADX WARN: Code duplicated, block: B:54:0x012c  */
    /* JADX WARN: Code duplicated, block: B:59:0x0153  */
    /* JADX WARN: Code duplicated, block: B:61:0x0158  */
    /* JADX WARN: Code duplicated, block: B:63:0x017b  */
    /* JADX WARN: Code duplicated, block: B:64:0x017e  */
    /* JADX WARN: Code duplicated, block: B:67:0x018d  */
    /* JADX WARN: Code duplicated, block: B:68:0x0190  */
    /* JADX WARN: Code duplicated, block: B:71:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:74:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:76:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:78:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:81:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:83:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0094, code lost:
    
        if (r14.v(r7, r6, "Missing payload") == r5) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00d6, code lost:
    
        if (r14.v(r3, r6, r0) != r5) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0148, code lost:
    
        if (r14.x(r6, "error_waiting_for_list_creation", r0) == r5) goto L56;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object w(defpackage.vtg r20, defpackage.la3 r21) {
        /*
            Method dump skipped, instruction units count: 670
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qef.w(vtg, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:114:0x0149 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:? A[LOOP:2: B:53:0x011f->B:116:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x00fb A[Catch: all -> 0x01db, TryCatch #3 {all -> 0x01db, blocks: (B:70:0x01a1, B:72:0x01a9, B:73:0x01ac, B:59:0x015f, B:61:0x0165, B:63:0x0175, B:65:0x017b, B:68:0x0183, B:74:0x01b4, B:53:0x011f, B:55:0x0125, B:58:0x014b, B:44:0x00ea, B:45:0x00f5, B:47:0x00fb, B:49:0x010c, B:51:0x0114, B:52:0x0118, B:41:0x00d0), top: B:101:0x00d0 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x0125 A[Catch: all -> 0x01db, TryCatch #3 {all -> 0x01db, blocks: (B:70:0x01a1, B:72:0x01a9, B:73:0x01ac, B:59:0x015f, B:61:0x0165, B:63:0x0175, B:65:0x017b, B:68:0x0183, B:74:0x01b4, B:53:0x011f, B:55:0x0125, B:58:0x014b, B:44:0x00ea, B:45:0x00f5, B:47:0x00fb, B:49:0x010c, B:51:0x0114, B:52:0x0118, B:41:0x00d0), top: B:101:0x00d0 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0165 A[Catch: all -> 0x01db, TryCatch #3 {all -> 0x01db, blocks: (B:70:0x01a1, B:72:0x01a9, B:73:0x01ac, B:59:0x015f, B:61:0x0165, B:63:0x0175, B:65:0x017b, B:68:0x0183, B:74:0x01b4, B:53:0x011f, B:55:0x0125, B:58:0x014b, B:44:0x00ea, B:45:0x00f5, B:47:0x00fb, B:49:0x010c, B:51:0x0114, B:52:0x0118, B:41:0x00d0), top: B:101:0x00d0 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0175 A[Catch: all -> 0x01db, TryCatch #3 {all -> 0x01db, blocks: (B:70:0x01a1, B:72:0x01a9, B:73:0x01ac, B:59:0x015f, B:61:0x0165, B:63:0x0175, B:65:0x017b, B:68:0x0183, B:74:0x01b4, B:53:0x011f, B:55:0x0125, B:58:0x014b, B:44:0x00ea, B:45:0x00f5, B:47:0x00fb, B:49:0x010c, B:51:0x0114, B:52:0x0118, B:41:0x00d0), top: B:101:0x00d0 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0181  */
    /* JADX WARN: Code duplicated, block: B:74:0x01b4 A[Catch: all -> 0x01db, TRY_LEAVE, TryCatch #3 {all -> 0x01db, blocks: (B:70:0x01a1, B:72:0x01a9, B:73:0x01ac, B:59:0x015f, B:61:0x0165, B:63:0x0175, B:65:0x017b, B:68:0x0183, B:74:0x01b4, B:53:0x011f, B:55:0x0125, B:58:0x014b, B:44:0x00ea, B:45:0x00f5, B:47:0x00fb, B:49:0x010c, B:51:0x0114, B:52:0x0118, B:41:0x00d0), top: B:101:0x00d0 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:86:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:91:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:93:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:94:0x01fe  */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x015f, code lost:
    
        defpackage.vl2.x0(r12, r0.b());
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x019f, code lost:
    
        if (r0 != r11) goto L70;
     */
    /* JADX WARN: Not initialized variable reg: 14, insn: 0x00a1: MOVE (r13 I:??[OBJECT, ARRAY]) = (r14 I:??[OBJECT, ARRAY]) (LINE:162), block:B:33:0x00a1 */
    /* JADX WARN: Path cross not found for [B:96:0x002b, B:34:0x00a4], limit reached: 115 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.util.List r19, boolean r20, boolean r21, defpackage.um4 r22, defpackage.la3 r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 523
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qef.x(java.util.List, boolean, boolean, um4, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:107:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:112:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:117:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:119:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:120:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:121:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:157:0x017b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:0x016a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x00df  */
    /* JADX WARN: Code duplicated, block: B:31:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:33:0x0101  */
    /* JADX WARN: Code duplicated, block: B:36:0x0113  */
    /* JADX WARN: Code duplicated, block: B:38:0x0126  */
    /* JADX WARN: Code duplicated, block: B:40:0x0139  */
    /* JADX WARN: Code duplicated, block: B:43:0x013f  */
    /* JADX WARN: Code duplicated, block: B:45:0x0145  */
    /* JADX WARN: Code duplicated, block: B:47:0x0148  */
    /* JADX WARN: Code duplicated, block: B:49:0x015b  */
    /* JADX WARN: Code duplicated, block: B:53:0x0170  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:93:0x025c  */
    /* JADX WARN: Code duplicated, block: B:96:0x0280  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v16, types: [idf, java.lang.String, java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r12v24 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r1v2, types: [qef] */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v37 */
    /* JADX WARN: Type inference failed for: r3v38 */
    /* JADX WARN: Type inference failed for: r3v39 */
    /* JADX WARN: Type inference failed for: r3v40 */
    /* JADX WARN: Type inference failed for: r3v41 */
    /* JADX WARN: Type inference failed for: r5v0, types: [rpf] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v18, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v8, types: [boolean] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:96:0x0280 -> B:97:0x0288). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object y(defpackage.la3 r25, java.lang.String r26, boolean r27, boolean r28) {
        /*
            Method dump skipped, instruction units count: 946
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qef.y(la3, java.lang.String, boolean, boolean):java.lang.Object");
    }
}
