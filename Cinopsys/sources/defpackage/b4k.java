package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class b4k {
    public final h1k a;
    public final zmh b;
    public final hhi c;
    public final rji d;
    public final rji e;

    public b4k(h1k h1kVar, zmh zmhVar, hhi hhiVar) {
        h1kVar.getClass();
        zmhVar.getClass();
        hhiVar.getClass();
        this.a = h1kVar;
        this.b = zmhVar;
        this.c = hhiVar;
        this.d = new rji(8, 300000L);
        this.e = new rji(8, 300000L);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0026  */
    /* JADX WARN: Code duplicated, block: B:18:0x0032 A[PHI: r0
      0x0032: PHI (r0v23 java.lang.String) = (r0v2 java.lang.String), (r0v25 java.lang.String) binds: [B:17:0x0030, B:13:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    public static nx4 a(lij lijVar, umh umhVar) {
        String strM;
        String str;
        String strF;
        Integer num;
        Double dA;
        String strF2;
        String strQ;
        Integer numI = lijVar.i();
        if (numI != null) {
            int iIntValue = numI.intValue();
            Integer numK = lijVar.k();
            if (numK != null) {
                int iIntValue2 = numK.intValue();
                if (umhVar == null || (strM = umhVar.e()) == null) {
                    strM = lijVar.m();
                    if (strM != null || xcg.X0(strM)) {
                        str = null;
                    } else {
                        str = strM;
                    }
                } else {
                    if (xcg.X0(strM)) {
                        strM = null;
                    }
                    if (strM == null) {
                        strM = lijVar.m();
                        if (strM != null) {
                        }
                        str = null;
                    } else {
                        str = strM;
                    }
                }
                String strB = lijVar.b();
                ea8 ea8VarH = (strB == null || (strQ = bgd.q(strB)) == null) ? null : h(strQ);
                if (umhVar == null || (strF = umhVar.h()) == null) {
                    strF = bgd.f(lijVar.l());
                }
                String str2 = strF;
                Long lE = lijVar.e();
                String strValueOf = lE != null ? String.valueOf(lE.longValue()) : null;
                if (strValueOf == null) {
                    strValueOf = "";
                }
                String str3 = strValueOf;
                Integer numJ = lijVar.j();
                if (numJ != null) {
                    num = numJ;
                } else if (umhVar != null) {
                    numJ = umhVar.g();
                    num = numJ;
                } else {
                    num = null;
                }
                String str4 = (umhVar == null || (strF2 = umhVar.f()) == null || xcg.X0(strF2)) ? null : strF2;
                dfj dfjVarD = lijVar.d();
                Double d = (dfjVarD == null || (dA = dfjVarD.a()) == null || dA.doubleValue() <= 0.0d) ? null : dA;
                dfj dfjVarD2 = lijVar.d();
                return new nx4(iIntValue, iIntValue2, ea8VarH, d, num, dfjVarD2 != null ? dfjVarD2.b() : null, str, str2, str3, str4);
            }
        }
        return null;
    }

    public static ea8 h(String str) {
        Object acdVar;
        try {
            acdVar = ca8.b(ea8.Companion, str);
        } catch (Throwable th) {
            acdVar = new acd(th);
        }
        if (acdVar instanceof acd) {
            acdVar = null;
        }
        return (ea8) acdVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(int i, int i2, la3 la3Var, String str) {
        s3k s3kVar;
        Object next;
        List listA;
        Object next2;
        if (la3Var instanceof s3k) {
            s3kVar = (s3k) la3Var;
            int i3 = s3kVar.z;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                s3kVar.z = i3 - Integer.MIN_VALUE;
            } else {
                s3kVar = new s3k(this, la3Var);
            }
        } else {
            s3kVar = new s3k(this, la3Var);
        }
        Object objK = s3kVar.x;
        int i4 = s3kVar.z;
        if (i4 == 0) {
            d26.N(objK);
            s3kVar.v = i;
            s3kVar.w = i2;
            s3kVar.z = 1;
            objK = k(str, s3kVar);
            Object obj = jc3.q;
            if (objK == obj) {
                return obj;
            }
        } else {
            if (i4 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = s3kVar.w;
            i = s3kVar.v;
            d26.N(objK);
        }
        Iterator it = ((z0k) objK).a().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Integer numG = ((y0k) next).b().g();
            if (numG != null && numG.intValue() == i) {
                break;
            }
        }
        y0k y0kVar = (y0k) next;
        if (y0kVar != null && (listA = y0kVar.a()) != null) {
            Iterator it2 = listA.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
                Integer numI = ((lij) next2).i();
                if (numI != null && numI.intValue() == i2) {
                    break;
                }
            }
            lij lijVar = (lij) next2;
            if (lijVar != null) {
                return lijVar.e();
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable c(String str, la3 la3Var) {
        t3k t3kVar;
        int i;
        if (la3Var instanceof t3k) {
            t3kVar = (t3k) la3Var;
            int i2 = t3kVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                t3kVar.x = i2 - Integer.MIN_VALUE;
            } else {
                t3kVar = new t3k(this, la3Var);
            }
        } else {
            t3kVar = new t3k(this, la3Var);
        }
        Object objK = t3kVar.v;
        int i3 = t3kVar.x;
        if (i3 == 0) {
            d26.N(objK);
            t3kVar.x = 1;
            objK = k(str, t3kVar);
            jc3 jc3Var = jc3.q;
            if (objK == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objK);
        }
        List listA = ((z0k) objK).a();
        ArrayList arrayList = new ArrayList();
        Iterator it = listA.iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            Integer numG = ((y0k) next).b().g();
            if ((numG != null ? numG.intValue() : 0) > 0) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            List listA2 = ((y0k) obj).a();
            ArrayList arrayList3 = new ArrayList();
            Iterator it2 = listA2.iterator();
            while (it2.hasNext()) {
                nx4 nx4VarA = a((lij) it2.next(), null);
                if (nx4VarA != null) {
                    arrayList3.add(nx4VarA);
                }
            }
            vl2.x0(arrayList2, arrayList3);
        }
        return arrayList2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(String str, la3 la3Var) {
        u3k u3kVar;
        k3b k3bVar;
        if (la3Var instanceof u3k) {
            u3kVar = (u3k) la3Var;
            int i = u3kVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                u3kVar.x = i - Integer.MIN_VALUE;
            } else {
                u3kVar = new u3k(this, la3Var);
            }
        } else {
            u3kVar = new u3k(this, la3Var);
        }
        Object objK = u3kVar.v;
        int i2 = u3kVar.x;
        if (i2 == 0) {
            d26.N(objK);
            u3kVar.x = 1;
            objK = k(str, u3kVar);
            Object obj = jc3.q;
            if (objK == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objK);
        }
        List<y0k> listA = ((z0k) objK).a();
        ArrayList arrayList = new ArrayList();
        for (y0k y0kVar : listA) {
            Integer numG = y0kVar.b().g();
            if (numG != null) {
                Integer num = new Integer(numG.intValue());
                List listN1 = ql2.n1(y0kVar.a(), new i7j((byte) 10));
                ArrayList arrayList2 = new ArrayList();
                Iterator it = listN1.iterator();
                while (it.hasNext()) {
                    nx4 nx4VarA = a((lij) it.next(), null);
                    if (nx4VarA != null) {
                        arrayList2.add(nx4VarA);
                    }
                }
                k3bVar = new k3b(num, arrayList2);
            } else {
                k3bVar = null;
            }
            if (k3bVar != null) {
                arrayList.add(k3bVar);
            }
        }
        return jk8.b0(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(String str, la3 la3Var) {
        v3k v3kVar;
        if (la3Var instanceof v3k) {
            v3kVar = (v3k) la3Var;
            int i = v3kVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                v3kVar.x = i - Integer.MIN_VALUE;
            } else {
                v3kVar = new v3k(this, la3Var);
            }
        } else {
            v3kVar = new v3k(this, la3Var);
        }
        Object objB = v3kVar.v;
        int i2 = v3kVar.x;
        ja3 ja3Var = null;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(objB);
            v3kVar.x = 1;
            objB = this.e.b(str, false, new r3k(this, str, ja3Var, (byte) 0), v3kVar);
            if (objB != jc3Var) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                d26.N(objB);
                return objB;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(objB);
        x0k x0kVar = (x0k) objB;
        z0k z0kVarB = x0kVar.b();
        vkj vkjVarE = x0kVar.a().e();
        v3kVar.x = 2;
        Object objF = this.a.f(z0kVarB, vkjVarE, v3kVar);
        return objF == jc3Var ? jc3Var : objF;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00c8, code lost:
    
        if (r2 == r9) goto L48;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(java.lang.String r22, defpackage.la3 r23) {
        /*
            Method dump skipped, instruction units count: 304
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b4k.f(java.lang.String, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(bfa bfaVar, la3 la3Var) {
        x3k x3kVar;
        if (la3Var instanceof x3k) {
            x3kVar = (x3k) la3Var;
            int i = x3kVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                x3kVar.x = i - Integer.MIN_VALUE;
            } else {
                x3kVar = new x3k(this, la3Var);
            }
        } else {
            x3kVar = new x3k(this, la3Var);
        }
        Object objJ = x3kVar.v;
        int i2 = x3kVar.x;
        try {
            if (i2 == 0) {
                d26.N(objJ);
                x3kVar.x = 1;
                objJ = bfaVar.j(x3kVar);
                Object obj = jc3.q;
                if (objJ == obj) {
                    return obj;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objJ);
            }
            return ((pbd) objJ).d;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0133 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:107:0x0117 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:0x01d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:112:0x01c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:0x0178 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x0168 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:42:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:45:0x00db  */
    /* JADX WARN: Code duplicated, block: B:49:0x00eb A[LOOP:0: B:47:0x00e5->B:49:0x00eb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:53:0x011d  */
    /* JADX WARN: Code duplicated, block: B:62:0x0147  */
    /* JADX WARN: Code duplicated, block: B:69:0x0158  */
    /* JADX WARN: Code duplicated, block: B:72:0x0160  */
    /* JADX WARN: Code duplicated, block: B:73:0x0162  */
    /* JADX WARN: Code duplicated, block: B:75:0x016a  */
    /* JADX WARN: Code duplicated, block: B:85:0x019b  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code duplicated, block: B:93:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:95:0x01c7  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object i(int i, la3 la3Var, Integer num, String str) {
        y3k y3kVar;
        Integer num2;
        int i2;
        String str2;
        Object obj;
        Object next;
        y0k y0kVar;
        rmh rmhVar;
        String str3;
        int i3;
        int i4;
        String str4;
        y0k y0kVar2;
        List listA;
        int iQ;
        LinkedHashMap linkedHashMap;
        ArrayList arrayList;
        String str5;
        String str6;
        int i5;
        int size;
        int i6;
        int i7;
        ea8 ea8VarB;
        String strB;
        ArrayList arrayList2;
        int size2;
        ea8 ea8VarH;
        ea8 ea8VarB2;
        String strQ;
        String strD;
        String strC;
        nx4 nx4VarA;
        if (la3Var instanceof y3k) {
            y3kVar = (y3k) la3Var;
            int i8 = y3kVar.B;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                y3kVar.B = i8 - Integer.MIN_VALUE;
            } else {
                y3kVar = new y3k(this, la3Var);
            }
        } else {
            y3kVar = new y3k(this, la3Var);
        }
        y3k y3kVar2 = y3kVar;
        Object objG = y3kVar2.z;
        int i9 = y3kVar2.B;
        Object[] objArr = 0;
        Object obj2 = jc3.q;
        if (i9 == 0) {
            d26.N(objG);
            y3kVar2.v = str;
            num2 = num;
            y3kVar2.w = num2;
            i2 = i;
            y3kVar2.y = i2;
            y3kVar2.B = 1;
            Object objK = k(str, y3kVar2);
            if (objK != obj2) {
                str2 = str;
                obj = objK;
            }
            return obj2;
        }
        if (i9 == 1) {
            int i10 = y3kVar2.y;
            Integer num3 = y3kVar2.w;
            str2 = y3kVar2.v;
            d26.N(objG);
            obj = objG;
            num2 = num3;
            i2 = i10;
        } else {
            if (i9 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i4 = y3kVar2.y;
            y0kVar2 = y3kVar2.x;
            str4 = y3kVar2.v;
            d26.N(objG);
        }
        rmhVar = (rmh) objG;
        i3 = i4;
        y0kVar = y0kVar2;
        str3 = str4;
        if (rmhVar != null) {
            listA = rmhVar.a();
        } else {
            listA = null;
        }
        if (listA == null) {
            listA = mp4.q;
        }
        iQ = kk8.Q(rl2.t0(listA, 10));
        if (iQ < 16) {
            iQ = 16;
        }
        linkedHashMap = new LinkedHashMap(iQ);
        for (Object obj3 : listA) {
            linkedHashMap.put(new Integer(((umh) obj3).b()), obj3);
        }
        List<lij> listN1 = ql2.n1(y0kVar.a(), new i7j((byte) 11));
        arrayList = new ArrayList();
        for (lij lijVar : listN1) {
            nx4VarA = a(lijVar, (umh) linkedHashMap.get(lijVar.i()));
            if (nx4VarA != null) {
                arrayList.add(nx4VarA);
            }
        }
        if (rmhVar != null || (strC = rmhVar.c()) == null || xcg.X0(strC)) {
            str5 = null;
        } else {
            str5 = strC;
        }
        if (rmhVar != null || (strD = rmhVar.d()) == null || xcg.X0(strD)) {
            str6 = null;
        } else {
            str6 = strD;
        }
        i5 = 0;
        if (arrayList.isEmpty()) {
            i6 = 0;
        } else {
            size = arrayList.size();
            i6 = 0;
            i7 = 0;
            while (i7 < size) {
                Object obj4 = arrayList.get(i7);
                i7++;
                ea8VarB = ((nx4) obj4).b();
                if (ea8VarB != null) {
                    gu3 gu3Var = gu3.a;
                    if (ea8VarB.compareTo(gu3.N()) <= 0 && (i6 = i6 + 1) < 0) {
                        bn1.a0();
                        throw null;
                    }
                }
            }
        }
        Integer num4 = new Integer(i6);
        Long lD = y0kVar.b().d();
        String strValueOf = lD != null ? String.valueOf(lD.longValue()) : null;
        strB = y0kVar.b().b();
        if (strB != null || (strQ = bgd.q(strB)) == null || (ea8VarH = h(strQ)) == null) {
            arrayList2 = new ArrayList();
            size2 = arrayList.size();
            while (i5 < size2) {
                Object obj5 = arrayList.get(i5);
                i5++;
                ea8VarB2 = ((nx4) obj5).b();
                if (ea8VarB2 != null) {
                    arrayList2.add(ea8VarB2);
                }
            }
            ea8VarH = (ea8) ql2.Z0(arrayList2);
        }
        return new sud(str3, i3, str5, str6, (String) null, arrayList, num4, strValueOf, ea8VarH, 512);
        Iterator it = ((z0k) obj).a().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Integer numG = ((y0k) next).b().g();
            if (numG != null && numG.intValue() == i2) {
                break;
            }
        }
        y0kVar = (y0k) next;
        if (y0kVar == null) {
            w46.g(hi2.c(404));
            return null;
        }
        if (num2 != null) {
            int iIntValue = num2.intValue();
            y3kVar2.v = str2;
            y3kVar2.w = null;
            y3kVar2.x = y0kVar;
            y3kVar2.y = i2;
            y3kVar2.B = 2;
            objG = g(new bfa(this, iIntValue, i2, objArr == true ? 1 : 0, (byte) 2), y3kVar2);
            if (objG != obj2) {
                i4 = i2;
                str4 = str2;
                y0kVar2 = y0kVar;
                rmhVar = (rmh) objG;
                i3 = i4;
                y0kVar = y0kVar2;
                str3 = str4;
            }
            return obj2;
        }
        rmhVar = null;
        str3 = str2;
        i3 = i2;
        if (rmhVar != null) {
            listA = rmhVar.a();
        } else {
            listA = null;
        }
        if (listA == null) {
            listA = mp4.q;
        }
        iQ = kk8.Q(rl2.t0(listA, 10));
        if (iQ < 16) {
            iQ = 16;
        }
        linkedHashMap = new LinkedHashMap(iQ);
        while (r1.hasNext()) {
            linkedHashMap.put(new Integer(((umh) obj3).b()), obj3);
        }
        List<lij> listN2 = ql2.n1(y0kVar.a(), new i7j((byte) 11));
        arrayList = new ArrayList();
        while (r1.hasNext()) {
            nx4VarA = a(lijVar, (umh) linkedHashMap.get(lijVar.i()));
            if (nx4VarA != null) {
                arrayList.add(nx4VarA);
            }
        }
        if (rmhVar != null) {
            str5 = null;
        } else {
            str5 = null;
        }
        if (rmhVar != null) {
            str6 = null;
        } else {
            str6 = null;
        }
        i5 = 0;
        if (arrayList.isEmpty()) {
            i6 = 0;
        } else {
            size = arrayList.size();
            i6 = 0;
            i7 = 0;
            while (i7 < size) {
                Object obj6 = arrayList.get(i7);
                i7++;
                ea8VarB = ((nx4) obj6).b();
                if (ea8VarB != null) {
                    gu3 gu3Var2 = gu3.a;
                    if (ea8VarB.compareTo(gu3.N()) <= 0) {
                        continue;
                    }
                }
            }
        }
        Integer num5 = new Integer(i6);
        Long lD2 = y0kVar.b().d();
        String strValueOf2 = lD2 != null ? String.valueOf(lD2.longValue()) : null;
        strB = y0kVar.b().b();
        if (strB != null) {
            arrayList2 = new ArrayList();
            size2 = arrayList.size();
            while (i5 < size2) {
                Object obj7 = arrayList.get(i5);
                i5++;
                ea8VarB2 = ((nx4) obj7).b();
                if (ea8VarB2 != null) {
                    arrayList2.add(ea8VarB2);
                }
            }
            ea8VarH = (ea8) ql2.Z0(arrayList2);
        } else {
            arrayList2 = new ArrayList();
            size2 = arrayList.size();
            while (i5 < size2) {
                Object obj8 = arrayList.get(i5);
                i5++;
                ea8VarB2 = ((nx4) obj8).b();
                if (ea8VarB2 != null) {
                    arrayList2.add(ea8VarB2);
                }
            }
            ea8VarH = (ea8) ql2.Z0(arrayList2);
        }
        return new sud(str3, i3, str5, str6, (String) null, arrayList, num5, strValueOf2, ea8VarH, 512);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(int i, la3 la3Var, String str) {
        z3k z3kVar;
        Object next;
        if (la3Var instanceof z3k) {
            z3kVar = (z3k) la3Var;
            int i2 = z3kVar.y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                z3kVar.y = i2 - Integer.MIN_VALUE;
            } else {
                z3kVar = new z3k(this, la3Var);
            }
        } else {
            z3kVar = new z3k(this, la3Var);
        }
        Object objB = z3kVar.w;
        int i3 = z3kVar.y;
        byte b = 1;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(objB);
            z3kVar.v = i;
            z3kVar.y = 1;
            objB = this.d.b(str, false, new r3k(this, str, ja3Var, b), z3kVar);
            jc3 jc3Var = jc3.q;
            if (objB == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = z3kVar.v;
            d26.N(objB);
        }
        Iterator it = ((Iterable) objB).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Integer numG = ((lzj) next).g();
            if (numG != null && numG.intValue() == i) {
                break;
            }
        }
        lzj lzjVar = (lzj) next;
        if (lzjVar != null) {
            return lzjVar.d();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k(String str, la3 la3Var) {
        a4k a4kVar;
        if (la3Var instanceof a4k) {
            a4kVar = (a4k) la3Var;
            int i = a4kVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                a4kVar.x = i - Integer.MIN_VALUE;
            } else {
                a4kVar = new a4k(this, la3Var);
            }
        } else {
            a4kVar = new a4k(this, la3Var);
        }
        Object objB = a4kVar.v;
        int i2 = a4kVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(objB);
            a4kVar.x = 1;
            objB = this.e.b(str, false, new r3k(this, str, ja3Var, (byte) 0), a4kVar);
            jc3 jc3Var = jc3.q;
            if (objB == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objB);
        }
        return ((x0k) objB).b();
    }
}
