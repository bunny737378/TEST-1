package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class x8f implements y84 {
    public final s5f a;
    public final w7f b;
    public final l0f c;
    public final rji d;
    public final List e;
    public final List f;
    public final ArrayList g;

    public x8f(s5f s5fVar, w7f w7fVar, l0f l0fVar) {
        s5fVar.getClass();
        w7fVar.getClass();
        l0fVar.getClass();
        this.a = s5fVar;
        this.b = w7fVar;
        this.c = l0fVar;
        this.d = new rji(1800000L);
        this.e = bn1.O(tv1.q, tv1.t, tv1.u);
        this.f = bn1.O(ew1.t, ew1.u);
        this.g = ql2.d1(bx1.w, bx1.u);
    }

    public static ea8 n(f5f f5fVar) {
        Object acdVar;
        try {
            o37 o37Var = o37.u;
            String str = f5fVar.b;
            if (str == null) {
                return null;
            }
            o37 o37VarJ = rn3.J(str);
            of5 of5Var = vah.b;
            acdVar = rn3.b0(o37VarJ, bf3.o()).a();
        } catch (Throwable th) {
            acdVar = new acd(th);
        }
        return (ea8) (acdVar instanceof acd ? null : acdVar);
    }

    public static List o(ArrayList arrayList, Collection collection) {
        if (arrayList.isEmpty()) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            Iterable iterable = ((l5f) it.next()).t;
            if (iterable == null) {
                iterable = mp4.q;
            }
            vl2.x0(arrayList2, iterable);
        }
        HashSet hashSet = new HashSet();
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            String lowerCase = ((String) obj).toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            hashSet.add(lowerCase);
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            String lowerCase2 = ((String) obj2).toLowerCase(Locale.ROOT);
            lowerCase2.getClass();
            if (hashSet.contains(lowerCase2)) {
                arrayList3.add(obj2);
            }
        }
        return arrayList3;
    }

    @Override // defpackage.y84
    public final List a() {
        return this.g;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0088 A[LOOP:0: B:24:0x0082->B:26:0x0088, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:39:0x00df A[LOOP:2: B:37:0x00d9->B:39:0x00df, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:42:0x00ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x00a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [x8f] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v3 */
    @Override // defpackage.y84
    public final Object b(ja3 ja3Var) {
        u8f u8fVar;
        o5f[] o5fVarArr;
        ?? r1;
        ?? r8;
        Object[] objArr;
        Object[] objArr2;
        ArrayList arrayList;
        Iterator it;
        ArrayList arrayList2;
        int size;
        ArrayList arrayList3;
        String str;
        if (ja3Var instanceof u8f) {
            u8fVar = (u8f) ja3Var;
            int i = u8fVar.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                u8fVar.A = i - Integer.MIN_VALUE;
            } else {
                u8fVar = new u8f(this, (la3) ja3Var);
            }
        } else {
            u8fVar = new u8f(this, (la3) ja3Var);
        }
        Object objP = u8fVar.y;
        int i2 = u8fVar.A;
        int i3 = 0;
        ?? r5 = 1;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(objP);
            o5fVarArr = new o5f[2];
            u8fVar.v = o5fVarArr;
            u8fVar.w = o5fVarArr;
            u8fVar.x = false;
            u8fVar.A = 1;
            objP = p("tv", u8fVar);
            if (objP != jc3Var) {
                r1 = 0;
                r8 = o5fVarArr;
            }
            return jc3Var;
        }
        if (i2 == 1) {
            boolean z = u8fVar.x;
            o5f[] o5fVarArr2 = u8fVar.w;
            o5f[] o5fVarArr3 = u8fVar.v;
            d26.N(objP);
            r8 = o5fVarArr2;
            o5fVarArr = o5fVarArr3;
            r1 = z;
        } else {
            if (i2 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            boolean z2 = u8fVar.x;
            objArr = u8fVar.w;
            objArr2 = u8fVar.v;
            d26.N(objP);
            r5 = z2;
        }
        objArr[r5] = objP;
        List listO = bn1.O(objArr2);
        arrayList = new ArrayList();
        it = listO.iterator();
        while (it.hasNext()) {
            vl2.x0(arrayList, ((o5f) it.next()).b.values());
        }
        arrayList2 = new ArrayList();
        size = arrayList.size();
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            str = ((l5f) obj).r;
            if (str != null || xcg.X0(str)) {
                str = null;
            }
            if (str != null) {
                arrayList2.add(str);
            }
        }
        List<String> listM1 = ql2.m1(ql2.y1(ql2.C1(arrayList2)));
        arrayList3 = new ArrayList(rl2.t0(listM1, 10));
        for (String str2 : listM1) {
            arrayList3.add(new oa4(str2.hashCode(), str2, null));
        }
        return arrayList3;
        r8[r1] = objP;
        u8fVar.v = o5fVarArr;
        u8fVar.w = o5fVarArr;
        u8fVar.x = true;
        u8fVar.A = 2;
        objP = p("anime", u8fVar);
        if (objP != jc3Var) {
            objArr = o5fVarArr;
            objArr2 = objArr;
            objArr[r5] = objP;
            List listO2 = bn1.O(objArr2);
            arrayList = new ArrayList();
            it = listO2.iterator();
            while (it.hasNext()) {
                vl2.x0(arrayList, ((o5f) it.next()).b.values());
            }
            arrayList2 = new ArrayList();
            size = arrayList.size();
            while (i3 < size) {
                Object obj2 = arrayList.get(i3);
                i3++;
                str = ((l5f) obj2).r;
                if (str != null) {
                    str = null;
                } else {
                    str = null;
                }
                if (str != null) {
                    arrayList2.add(str);
                }
            }
            List<String> listM2 = ql2.m1(ql2.y1(ql2.C1(arrayList2)));
            arrayList3 = new ArrayList(rl2.t0(listM2, 10));
            while (r10.hasNext()) {
                arrayList3.add(new oa4(str2.hashCode(), str2, null));
            }
            return arrayList3;
        }
        return jc3Var;
    }

    @Override // defpackage.y84
    public final Object c(ii iiVar) {
        return l(bn1.O("tv", "anime"), iiVar);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x022f  */
    /* JADX WARN: Code duplicated, block: B:104:0x0235  */
    /* JADX WARN: Code duplicated, block: B:109:0x00ef A[EDGE_INSN: B:109:0x00ef->B:32:0x00ef BREAK  A[LOOP:0: B:24:0x00cd->B:111:0x00cd], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:0x00eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:112:0x00cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:0x0238 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:28:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:34:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:36:0x0111  */
    /* JADX WARN: Code duplicated, block: B:38:0x0115  */
    /* JADX WARN: Code duplicated, block: B:55:0x016b  */
    /* JADX WARN: Code duplicated, block: B:56:0x016d  */
    /* JADX WARN: Code duplicated, block: B:58:0x0173  */
    /* JADX WARN: Code duplicated, block: B:60:0x0185  */
    /* JADX WARN: Code duplicated, block: B:61:0x0188  */
    /* JADX WARN: Code duplicated, block: B:63:0x018c  */
    /* JADX WARN: Code duplicated, block: B:65:0x0190  */
    /* JADX WARN: Code duplicated, block: B:66:0x0193  */
    /* JADX WARN: Code duplicated, block: B:68:0x0196 A[PHI: r0
      0x0196: PHI (r0v17 java.lang.Long) = (r0v16 java.lang.Long), (r0v41 java.lang.Long) binds: [B:62:0x018a, B:67:0x0194] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:70:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.y84
    public final Object d(ew1 ew1Var, String str, int i, rc5 rc5Var, la3 la3Var) {
        t8f t8fVar;
        ea8 ea8VarC;
        ew1 ew1Var2;
        rc5 rc5Var2;
        ea8 ea8Var;
        byte b;
        List list;
        ea8 ea8Var2;
        ew1 ew1Var3;
        rc5 rc5Var3;
        ea8 ea8Var3;
        List listO;
        List listO2;
        ArrayList arrayList;
        Iterator it;
        boolean zHasNext;
        List list2;
        ArrayList arrayList2;
        int size;
        int i2;
        f5f f5fVar;
        l5f l5fVar;
        ea8 ea8VarN;
        cw1 cw1Var;
        Long l;
        String str2;
        String strA;
        cw1 cw1Var2;
        wkf wkfVar;
        String str3;
        xaf xafVar;
        String str4;
        List listM1;
        Integer numH0;
        Object acdVar;
        Object next;
        List list3;
        byte b2 = i;
        if (la3Var instanceof t8f) {
            t8fVar = (t8f) la3Var;
            int i3 = t8fVar.D;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                t8fVar.D = i3 - Integer.MIN_VALUE;
            } else {
                t8fVar = new t8f(this, la3Var);
            }
        } else {
            t8fVar = new t8f(this, la3Var);
        }
        Object obj = t8fVar.B;
        int i4 = t8fVar.D;
        int i5 = 3;
        Serializable serializable = jc3.q;
        if (i4 == 0) {
            d26.N(obj);
            ea8 ea8VarB = ca8.b(ea8.Companion, str);
            ea8VarC = ia8.c(ea8VarB, new zq3(0, 0, b2 - 1, 3));
            ew1Var2 = ew1Var;
            t8fVar.v = ew1Var2;
            rc5Var2 = rc5Var;
            t8fVar.w = rc5Var2;
            t8fVar.x = ea8VarB;
            t8fVar.y = ea8VarC;
            t8fVar.A = b2;
            t8fVar.D = 1;
            Serializable serializableM = m("movie_release", ea8VarB, ea8VarC, t8fVar);
            if (serializableM != serializable) {
                ea8Var = ea8VarB;
                obj = serializableM;
                b = b2;
            }
            return serializable;
        }
        if (i4 == 1) {
            byte b3 = t8fVar.A;
            ea8VarC = t8fVar.y;
            ea8 ea8Var4 = t8fVar.x;
            rc5Var2 = t8fVar.w;
            ew1 ew1Var4 = t8fVar.v;
            d26.N(obj);
            ea8Var = ea8Var4;
            ew1Var2 = ew1Var4;
            b = b3;
        } else {
            if (i4 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            list = t8fVar.z;
            ea8Var2 = t8fVar.y;
            ea8Var3 = t8fVar.x;
            rc5Var3 = t8fVar.w;
            ew1Var3 = t8fVar.v;
            d26.N(obj);
        }
        Collection collectionValues = ((o5f) obj).b.values();
        listO = o(dr4.Z(rc5Var3.a), collectionValues);
        listO2 = o(dr4.A(rc5Var3.a), collectionValues);
        arrayList = new ArrayList();
        it = list.iterator();
        while (true) {
            zHasNext = it.hasNext();
            list2 = mp4.q;
            if (zHasNext) {
                break;
            }
            next = it.next();
            list3 = ((l5f) ((k3b) next).t).t;
            if (list3 != null) {
                list2 = list3;
            }
            if (dr4.D(list2, listO, listO2)) {
                arrayList.add(next);
            }
        }
        arrayList2 = new ArrayList();
        size = arrayList.size();
        i2 = 0;
        while (i2 < size) {
            int i6 = i2 + 1;
            k3b k3bVar = (k3b) arrayList.get(i2);
            f5fVar = (f5f) k3bVar.q;
            l5fVar = (l5f) k3bVar.t;
            if (ew1Var3 == ew1.u) {
                str4 = l5fVar.s;
                if (str4 != null) {
                    listM1 = xcg.m1(str4, new String[]{"/"}, 6);
                    if (listM1.size() == i5 || (numH0 = edg.H0((String) listM1.get(0))) == null) {
                        ea8VarN = null;
                    } else {
                        int iIntValue = numH0.intValue();
                        Integer numH1 = edg.H0((String) listM1.get(1));
                        if (numH1 != null) {
                            int iIntValue2 = numH1.intValue();
                            Integer numH2 = edg.H0((String) listM1.get(2));
                            if (numH2 != null) {
                                try {
                                    acdVar = new ea8(numH2.intValue(), iIntValue, iIntValue2);
                                } catch (Throwable th) {
                                    acdVar = new acd(th);
                                }
                                if (acdVar instanceof acd) {
                                    acdVar = null;
                                }
                                ea8VarN = (ea8) acdVar;
                            } else {
                                ea8VarN = null;
                            }
                        } else {
                            ea8VarN = null;
                        }
                    }
                } else {
                    ea8VarN = null;
                }
            } else {
                ea8VarN = n(f5fVar);
            }
            if (ea8VarN != null) {
                ea8Var3.getClass();
                ea8Var2.getClass();
                int i7 = ka8.v;
                if (k2a.B(ea8Var3, ea8Var2).contains(ea8VarN)) {
                    l = f5fVar.a;
                    if (l != null) {
                        long jLongValue = l.longValue();
                        str2 = l5fVar.a;
                        xaf xafVar2 = l5fVar.f;
                        if (str2 != null || (strA = wl6.a(str2)) == null) {
                            cw1Var2 = null;
                        } else {
                            String string = ea8VarN.toString();
                            String strValueOf = String.valueOf(jLongValue);
                            Integer numG0 = (xafVar2 == null || (str3 = xafVar2.d) == null) ? null : edg.G0(10, str3);
                            gu3 gu3Var = gu3.a;
                            Integer numG = gu3.G(l5fVar.g);
                            Integer numValueOf = Integer.valueOf(numG != null ? numG.intValue() : ea8VarN.q.getYear());
                            String str5 = xafVar2 != null ? xafVar2.c : null;
                            String strY = c6e.Y(yaf.t, l5fVar.d, zaf.t);
                            String strY2 = c6e.Y(yaf.u, l5fVar.e, zaf.u);
                            String strZ = cz1.Z(string);
                            String str6 = strZ == null ? string : strZ;
                            iqf iqfVar = l5fVar.k;
                            Double d = (iqfVar == null || (wkfVar = iqfVar.a) == null) ? null : wkfVar.a;
                            z1d z1dVar = fmf.a;
                            Integer numA = fmf.a(l5fVar.n);
                            List list4 = l5fVar.t;
                            cw1Var2 = new cw1(strValueOf, numG0, strA, numValueOf, str5, strY, strY2, (String) null, string, str6, d, numA, (String) null, list4 == null ? list2 : list4, (List) null, 43008);
                        }
                    } else {
                        xafVar = l5fVar.f;
                        if (xafVar != null) {
                            l = xafVar.a;
                        } else {
                            l = null;
                        }
                        if (l != null) {
                            long jLongValue2 = l.longValue();
                            str2 = l5fVar.a;
                            xaf xafVar3 = l5fVar.f;
                            if (str2 != null) {
                                cw1Var2 = null;
                            } else {
                                cw1Var2 = null;
                            }
                        } else {
                            cw1Var2 = null;
                        }
                    }
                    cw1Var = cw1Var2;
                } else {
                    cw1Var = null;
                }
            } else {
                cw1Var = null;
            }
            if (cw1Var != null) {
                arrayList2.add(cw1Var);
            }
            i2 = i6;
            i5 = 3;
        }
        return arrayList2;
        List list5 = (List) obj;
        t8fVar.v = ew1Var2;
        t8fVar.w = rc5Var2;
        t8fVar.x = ea8Var;
        t8fVar.y = ea8VarC;
        t8fVar.z = list5;
        t8fVar.A = b;
        t8fVar.D = 2;
        Object objP = p("movie_release", t8fVar);
        if (objP != serializable) {
            obj = objP;
            list = list5;
            ea8Var2 = ea8VarC;
            ew1Var3 = ew1Var2;
            rc5Var3 = rc5Var2;
            ea8Var3 = ea8Var;
            Collection collectionValues2 = ((o5f) obj).b.values();
            listO = o(dr4.Z(rc5Var3.a), collectionValues2);
            listO2 = o(dr4.A(rc5Var3.a), collectionValues2);
            arrayList = new ArrayList();
            it = list.iterator();
            while (true) {
                zHasNext = it.hasNext();
                list2 = mp4.q;
                if (zHasNext) {
                    break;
                    break;
                }
                next = it.next();
                list3 = ((l5f) ((k3b) next).t).t;
                if (list3 != null) {
                    list2 = list3;
                }
                if (dr4.D(list2, listO, listO2)) {
                    arrayList.add(next);
                }
            }
            arrayList2 = new ArrayList();
            size = arrayList.size();
            i2 = 0;
            while (i2 < size) {
                int i8 = i2 + 1;
                k3b k3bVar2 = (k3b) arrayList.get(i2);
                f5fVar = (f5f) k3bVar2.q;
                l5fVar = (l5f) k3bVar2.t;
                if (ew1Var3 == ew1.u) {
                    str4 = l5fVar.s;
                    if (str4 != null) {
                        listM1 = xcg.m1(str4, new String[]{"/"}, 6);
                        if (listM1.size() == i5) {
                            ea8VarN = null;
                        } else {
                            ea8VarN = null;
                        }
                    } else {
                        ea8VarN = null;
                    }
                } else {
                    ea8VarN = n(f5fVar);
                }
                if (ea8VarN != null) {
                    ea8Var3.getClass();
                    ea8Var2.getClass();
                    int i9 = ka8.v;
                    if (k2a.B(ea8Var3, ea8Var2).contains(ea8VarN)) {
                        cw1Var = null;
                    } else {
                        l = f5fVar.a;
                        if (l != null) {
                            long jLongValue3 = l.longValue();
                            str2 = l5fVar.a;
                            xaf xafVar4 = l5fVar.f;
                            if (str2 != null) {
                                cw1Var2 = null;
                            } else {
                                cw1Var2 = null;
                            }
                        } else {
                            xafVar = l5fVar.f;
                            if (xafVar != null) {
                                l = xafVar.a;
                            } else {
                                l = null;
                            }
                            if (l != null) {
                                long jLongValue4 = l.longValue();
                                str2 = l5fVar.a;
                                xaf xafVar5 = l5fVar.f;
                                if (str2 != null) {
                                    cw1Var2 = null;
                                } else {
                                    cw1Var2 = null;
                                }
                            } else {
                                cw1Var2 = null;
                            }
                        }
                        cw1Var = cw1Var2;
                    }
                } else {
                    cw1Var = null;
                }
                if (cw1Var != null) {
                    arrayList2.add(cw1Var);
                }
                i2 = i8;
                i5 = 3;
            }
            return arrayList2;
        }
        return serializable;
    }

    @Override // defpackage.y84
    public final Object e(ii iiVar) {
        return l(bn1.N("movie_release"), iiVar);
    }

    @Override // defpackage.y84
    public final List f() {
        return this.e;
    }

    @Override // defpackage.y84
    public final List g() {
        return this.f;
    }

    @Override // defpackage.y84
    public final int h() {
        return 365;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0055, code lost:
    
        if (r10 != r6) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0068, code lost:
    
        if (r10 != r6) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0075, code lost:
    
        if (r10 == r6) goto L38;
     */
    @Override // defpackage.y84
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object i(java.lang.String r8, defpackage.tv1 r9, defpackage.ja3 r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof defpackage.v8f
            if (r0 == 0) goto L13
            r0 = r10
            v8f r0 = (defpackage.v8f) r0
            int r1 = r0.x
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.x = r1
            goto L1a
        L13:
            v8f r0 = new v8f
            la3 r10 = (defpackage.la3) r10
            r0.<init>(r7, r10)
        L1a:
            java.lang.Object r10 = r0.v
            int r1 = r0.x
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            if (r1 == 0) goto L3c
            if (r1 == r4) goto L38
            if (r1 == r3) goto L34
            if (r1 != r2) goto L2e
            defpackage.d26.N(r10)     // Catch: java.lang.Exception -> L7d java.util.concurrent.CancellationException -> L7e
            goto L6a
        L2e:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r7)
            return r5
        L34:
            defpackage.d26.N(r10)     // Catch: java.lang.Exception -> L7d java.util.concurrent.CancellationException -> L7e
            goto L78
        L38:
            defpackage.d26.N(r10)     // Catch: java.lang.Exception -> L7d java.util.concurrent.CancellationException -> L7e
            goto L57
        L3c:
            defpackage.d26.N(r10)
            int r9 = r9.ordinal()     // Catch: java.lang.Exception -> L7d java.util.concurrent.CancellationException -> L7e
            r10 = 4
            r1 = 0
            w7f r7 = r7.b
            jc3 r6 = defpackage.jc3.q
            if (r9 == 0) goto L6f
            if (r9 == r4) goto L62
            if (r9 != r3) goto L5c
            r0.x = r4     // Catch: java.lang.Exception -> L7d java.util.concurrent.CancellationException -> L7e
            java.lang.Object r10 = r7.p(r0, r8, r1)     // Catch: java.lang.Exception -> L7d java.util.concurrent.CancellationException -> L7e
            if (r10 == r6) goto L77
        L57:
            nv9 r10 = (defpackage.nv9) r10     // Catch: java.lang.Exception -> L7d java.util.concurrent.CancellationException -> L7e
            java.lang.String r7 = r10.d     // Catch: java.lang.Exception -> L7d java.util.concurrent.CancellationException -> L7e
            return r7
        L5c:
            wv2 r7 = new wv2     // Catch: java.lang.Exception -> L7d java.util.concurrent.CancellationException -> L7e
            r7.<init>()     // Catch: java.lang.Exception -> L7d java.util.concurrent.CancellationException -> L7e
            throw r7     // Catch: java.lang.Exception -> L7d java.util.concurrent.CancellationException -> L7e
        L62:
            r0.x = r2     // Catch: java.lang.Exception -> L7d java.util.concurrent.CancellationException -> L7e
            java.lang.Object r10 = defpackage.w73.j(r7, r8, r4, r0, r10)     // Catch: java.lang.Exception -> L7d java.util.concurrent.CancellationException -> L7e
            if (r10 == r6) goto L77
        L6a:
            cte r10 = (defpackage.cte) r10     // Catch: java.lang.Exception -> L7d java.util.concurrent.CancellationException -> L7e
            java.lang.String r7 = r10.d     // Catch: java.lang.Exception -> L7d java.util.concurrent.CancellationException -> L7e
            return r7
        L6f:
            r0.x = r3     // Catch: java.lang.Exception -> L7d java.util.concurrent.CancellationException -> L7e
            java.lang.Object r10 = defpackage.w73.j(r7, r8, r1, r0, r10)     // Catch: java.lang.Exception -> L7d java.util.concurrent.CancellationException -> L7e
            if (r10 != r6) goto L78
        L77:
            return r6
        L78:
            cte r10 = (defpackage.cte) r10     // Catch: java.lang.Exception -> L7d java.util.concurrent.CancellationException -> L7e
            java.lang.String r7 = r10.d     // Catch: java.lang.Exception -> L7d java.util.concurrent.CancellationException -> L7e
            return r7
        L7d:
            return r5
        L7e:
            r7 = move-exception
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x8f.i(java.lang.String, tv1, ja3):java.lang.Object");
    }

    @Override // defpackage.y84
    public final int j() {
        gu3 gu3Var = gu3.a;
        ea8 ea8VarN = gu3.N();
        ea8 ea8VarC = ia8.c(ea8VarN, new zq3(0, 4, 0, 5));
        return (int) (tl8.A(new ea8(ea8VarC.q.getYear(), ea8VarC.c()), new zq3(0, 0, 1, 3)).q.toEpochDay() - ea8VarN.q.toEpochDay());
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0216  */
    /* JADX WARN: Code duplicated, block: B:103:0x0229  */
    /* JADX WARN: Code duplicated, block: B:104:0x022b  */
    /* JADX WARN: Code duplicated, block: B:106:0x022f  */
    /* JADX WARN: Code duplicated, block: B:107:0x0231  */
    /* JADX WARN: Code duplicated, block: B:112:0x024f  */
    /* JADX WARN: Code duplicated, block: B:114:0x0265  */
    /* JADX WARN: Code duplicated, block: B:116:0x0269  */
    /* JADX WARN: Code duplicated, block: B:117:0x026c  */
    /* JADX WARN: Code duplicated, block: B:119:0x0270 A[PHI: r9
      0x0270: PHI (r9v7 java.lang.Long) = (r9v6 java.lang.Long), (r9v15 java.lang.Long) binds: [B:113:0x0263, B:118:0x026e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:121:0x027a  */
    /* JADX WARN: Code duplicated, block: B:122:0x027d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:123:0x027f  */
    /* JADX WARN: Code duplicated, block: B:125:0x028f  */
    /* JADX WARN: Code duplicated, block: B:128:0x0296  */
    /* JADX WARN: Code duplicated, block: B:176:0x036c  */
    /* JADX WARN: Code duplicated, block: B:181:0x017d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:183:0x0152 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:185:0x01ac A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:187:0x01da A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:188:0x01da A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:198:0x0206 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:199:0x020a A[EDGE_INSN: B:199:0x020a->B:99:0x020a BREAK  A[LOOP:2: B:91:0x01ea->B:200:0x01ea], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:201:0x01ea A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:204:0x023f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:206:0x0214 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:208:0x0370 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:211:0x024d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:214:0x0116 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:216:0x00f8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:220:0x0144 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:34:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:36:0x010a  */
    /* JADX WARN: Code duplicated, block: B:37:0x0113  */
    /* JADX WARN: Code duplicated, block: B:43:0x0129  */
    /* JADX WARN: Code duplicated, block: B:45:0x0141  */
    /* JADX WARN: Code duplicated, block: B:51:0x0158  */
    /* JADX WARN: Code duplicated, block: B:53:0x0169  */
    /* JADX WARN: Code duplicated, block: B:54:0x016b  */
    /* JADX WARN: Code duplicated, block: B:59:0x018d  */
    /* JADX WARN: Code duplicated, block: B:61:0x01a2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x01a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:65:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:69:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:72:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:78:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:89:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:93:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:95:0x01ff  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v30 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v9, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v0, types: [byte, int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [byte] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r20v0 */
    /* JADX WARN: Type inference failed for: r20v1, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r20v2 */
    /* JADX WARN: Type inference failed for: r23v0 */
    /* JADX WARN: Type inference failed for: r23v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r23v2 */
    /* JADX WARN: Type inference failed for: r33v0 */
    /* JADX WARN: Type inference failed for: r33v1, types: [java.lang.Double] */
    /* JADX WARN: Type inference failed for: r33v2 */
    /* JADX WARN: Type inference failed for: r41v0 */
    /* JADX WARN: Type inference failed for: r41v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r41v2 */
    /* JADX WARN: Type inference failed for: r44v0, types: [x8f] */
    /* JADX WARN: Type inference failed for: r9v10, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v29 */
    @Override // defpackage.y84
    public final Object k(tv1 tv1Var, bx1 bx1Var, String str, int i, rc5 rc5Var, la3 la3Var) {
        s8f s8fVar;
        ea8 ea8VarC;
        bx1 bx1Var2;
        rc5 rc5Var2;
        String str2;
        ea8 ea8Var;
        ?? r1;
        boolean z;
        ea8 ea8Var2;
        List list;
        bx1 bx1Var3;
        ea8 ea8Var3;
        rc5 rc5Var3;
        Collection collectionValues;
        List listO;
        List listO2;
        j$.util.Collection collection;
        boolean zIsEmpty;
        HashSet hashSet;
        Iterator it;
        ArrayList arrayList;
        ?? r12;
        String str3;
        Integer numValueOf;
        Long l;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int size;
        int i2;
        ArrayList arrayList4;
        int size2;
        int i3;
        List list2;
        ArrayList arrayList5;
        int size3;
        int i4;
        ArrayList arrayList6;
        int size4;
        int i5;
        l5f l5fVar;
        Long l2;
        String str4;
        String str5;
        String str6;
        ?? R;
        String strA;
        String str7;
        ?? r41;
        String str8;
        Object ev1Var;
        wkf wkfVar;
        String str9;
        xaf xafVar;
        Object obj;
        l5f l5fVar2;
        String str10;
        boolean zContains;
        Object obj2;
        List list3;
        Object obj3;
        f5f f5fVar;
        i5f i5fVar;
        int iOrdinal;
        Integer num;
        Integer num2;
        Integer num3;
        ea8 ea8VarN;
        boolean zContains2;
        ?? r2 = i;
        if (la3Var instanceof s8f) {
            s8fVar = (s8f) la3Var;
            int i6 = s8fVar.F;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                s8fVar.F = i6 - Integer.MIN_VALUE;
            } else {
                s8fVar = new s8f(this, la3Var);
            }
        } else {
            s8fVar = new s8f(this, la3Var);
        }
        Object obj4 = s8fVar.D;
        int i7 = s8fVar.F;
        int i8 = 2;
        Long l3 = null;
        jc3 jc3Var = jc3.q;
        if (i7 == 0) {
            d26.N(obj4);
            String str11 = tv1Var == tv1.q ? "tv" : "anime";
            ea8 ea8VarB = ca8.b(ea8.Companion, str);
            ea8VarC = ia8.c(ea8VarB, new zq3(0, 0, r2 - 1, 3));
            bx1Var2 = bx1Var;
            s8fVar.v = bx1Var2;
            rc5Var2 = rc5Var;
            s8fVar.w = rc5Var2;
            s8fVar.x = str11;
            s8fVar.y = ea8VarB;
            s8fVar.z = ea8VarC;
            s8fVar.B = r2;
            s8fVar.F = 1;
            Serializable serializableM = m(str11, ea8VarB, ea8VarC, s8fVar);
            if (serializableM != jc3Var) {
                str2 = str11;
                ea8Var = ea8VarB;
                obj4 = serializableM;
                r1 = r2;
            }
            return jc3Var;
        }
        if (i7 == 1) {
            byte b = s8fVar.B;
            ea8VarC = s8fVar.z;
            ea8 ea8Var4 = s8fVar.y;
            String str12 = s8fVar.x;
            rc5Var2 = s8fVar.w;
            bx1 bx1Var4 = s8fVar.v;
            d26.N(obj4);
            str2 = str12;
            ea8Var = ea8Var4;
            bx1Var2 = bx1Var4;
            r1 = b;
        } else {
            if (i7 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = s8fVar.C;
            list = s8fVar.A;
            ea8Var2 = s8fVar.z;
            ea8Var3 = s8fVar.y;
            rc5Var3 = s8fVar.w;
            bx1Var3 = s8fVar.v;
            d26.N(obj4);
        }
        collectionValues = ((o5f) obj4).b.values();
        listO = o(dr4.Z(rc5Var3.a), collectionValues);
        listO2 = o(dr4.A(rc5Var3.a), collectionValues);
        collection = rc5Var3.b;
        zIsEmpty = ((k0) collection).isEmpty();
        r12 = collection;
        if (!zIsEmpty) {
            hashSet = new HashSet();
            it = collectionValues.iterator();
            while (it.hasNext()) {
                str3 = ((l5f) it.next()).r;
                if (str3 != null) {
                    numValueOf = Integer.valueOf(str3.hashCode());
                } else {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    hashSet.add(numValueOf);
                }
            }
            arrayList = new ArrayList();
            for (Object obj5 : collection) {
                Long l4 = l3;
                if (hashSet.contains(Integer.valueOf(((Number) obj5).intValue()))) {
                    arrayList.add(obj5);
                }
                l3 = l4;
            }
            r12 = arrayList;
        }
        l = l3;
        arrayList2 = new ArrayList();
        for (Object obj6 : list) {
            ea8VarN = n((f5f) ((k3b) obj6).q);
            if (ea8VarN == null) {
                zContains2 = false;
            } else {
                ea8Var3.getClass();
                ea8Var2.getClass();
                int i9 = ka8.v;
                zContains2 = k2a.B(ea8Var3, ea8Var2).contains(ea8VarN);
            }
            if (zContains2) {
                arrayList2.add(obj6);
            }
        }
        arrayList3 = new ArrayList();
        size = arrayList2.size();
        i2 = 0;
        while (i2 < size) {
            obj3 = arrayList2.get(i2);
            i2++;
            f5fVar = (f5f) ((k3b) obj3).q;
            i5fVar = f5fVar.d;
            iOrdinal = bx1Var3.ordinal();
            if (iOrdinal == 0) {
                arrayList3.add(obj3);
            } else if (iOrdinal != 1) {
                if (iOrdinal != i8) {
                    if (iOrdinal != 3) {
                        if (iOrdinal != 4) {
                            qp3.c();
                            return l;
                        }
                    } else if (f5fVar.c != null) {
                        arrayList3.add(obj3);
                    }
                } else if (i5fVar == null && (num3 = i5fVar.b) != null && num3.intValue() == 1) {
                    arrayList3.add(obj3);
                }
            } else if (i5fVar == null && (num = i5fVar.b) != null && num.intValue() == 1 && (z || ((num2 = i5fVar.a) != null && num2.intValue() == 1))) {
                arrayList3.add(obj3);
            }
            i8 = 2;
        }
        arrayList4 = new ArrayList();
        size2 = arrayList3.size();
        i3 = 0;
        while (true) {
            list2 = mp4.q;
            if (i3 < size2) {
                break;
            }
            obj2 = arrayList3.get(i3);
            i3++;
            list3 = ((l5f) ((k3b) obj2).t).t;
            if (list3 != null) {
                list2 = list3;
            }
            if (dr4.D(list2, listO, listO2)) {
                arrayList4.add(obj2);
            }
        }
        arrayList5 = new ArrayList();
        size3 = arrayList4.size();
        i4 = 0;
        while (i4 < size3) {
            obj = arrayList4.get(i4);
            i4++;
            l5fVar2 = (l5f) ((k3b) obj).t;
            if (r12.isEmpty()) {
                zContains = true;
            } else {
                str10 = l5fVar2.r;
                if (str10 == null) {
                    zContains = false;
                } else {
                    zContains = r12.contains(Integer.valueOf(str10.hashCode()));
                }
            }
            if (zContains) {
                arrayList5.add(obj);
            }
        }
        arrayList6 = new ArrayList();
        size4 = arrayList5.size();
        i5 = 0;
        while (i5 < size4) {
            Object obj7 = arrayList5.get(i5);
            i5++;
            k3b k3bVar = (k3b) obj7;
            f5f f5fVar2 = (f5f) k3bVar.q;
            l5fVar = (l5f) k3bVar.t;
            l2 = f5fVar2.a;
            i5f i5fVar2 = f5fVar2.d;
            if (l2 != null) {
                long jLongValue = l2.longValue();
                str4 = l5fVar.a;
                xaf xafVar2 = l5fVar.f;
                R = str4;
                if (str4 == null) {
                    R = l;
                } else if (z) {
                    v30 v30Var = (v30) this.c.j.q.getValue();
                    str5 = l5fVar.b;
                    str6 = str5;
                    if (str5 == null) {
                        str6 = str4;
                    }
                    R = q6e.R(v30Var, str6, str4);
                }
                if (R != 0 || (strA = wl6.a(R)) == null || (str7 = f5fVar2.b) == null || i5fVar2 == null) {
                    ev1Var = l;
                } else {
                    Integer num4 = i5fVar2.b;
                    Integer num5 = i5fVar2.a;
                    String strValueOf = String.valueOf(jLongValue);
                    ?? G0 = (xafVar2 == null || (str9 = xafVar2.d) == null) ? l : edg.G0(10, str9);
                    gu3 gu3Var = gu3.a;
                    Integer numG = gu3.G(l5fVar.g);
                    ?? r23 = xafVar2 != null ? xafVar2.c : l;
                    String strY = c6e.Y(yaf.t, l5fVar.d, zaf.t);
                    String strY2 = c6e.Y(yaf.u, l5fVar.e, zaf.u);
                    int iIntValue = num5 != null ? num5.intValue() : 1;
                    if (num4 != null) {
                        int iIntValue2 = num4.intValue();
                        String str13 = i5fVar2.c;
                        String strA0 = cz1.a0(str7);
                        String str14 = strA0 == null ? str7 : strA0;
                        iqf iqfVar = l5fVar.k;
                        ?? r33 = (iqfVar == null || (wkfVar = iqfVar.a) == null) ? l : wkfVar.a;
                        vw1 vw1VarB0 = cz1.b0(str7);
                        z1d z1dVar = fmf.a;
                        Integer numA = fmf.a(l5fVar.n);
                        List list4 = l5fVar.t;
                        List list5 = list4 == null ? list2 : list4;
                        Integer num6 = l5fVar.p;
                        String str15 = l5fVar.r;
                        Integer num7 = f5fVar2.c;
                        rx4.t.getClass();
                        rx4 rx4VarJ = er4.j(num7);
                        if (rx4VarJ != null) {
                            str8 = rx4VarJ.q;
                        } else {
                            if (num4.intValue() == 1) {
                                str8 = (z || (num5 != null && num5.intValue() == 1)) ? "series_premiere" : "season_premiere";
                            } else {
                                r41 = l;
                            }
                            ev1Var = new ev1(strValueOf, (Integer) G0, strA, numG, (String) r23, strY, strY2, (String) null, iIntValue, iIntValue2, str13, (String) null, str7, str14, (Double) r33, vw1VarB0, numA, (String) null, list5, num6, str15, (List) null, (String) r41, 4489216);
                        }
                        r41 = str8;
                        ev1Var = new ev1(strValueOf, (Integer) G0, strA, numG, (String) r23, strY, strY2, (String) null, iIntValue, iIntValue2, str13, (String) null, str7, str14, (Double) r33, vw1VarB0, numA, (String) null, list5, num6, str15, (List) null, (String) r41, 4489216);
                    } else {
                        ev1Var = l;
                    }
                }
            } else {
                xafVar = l5fVar.f;
                if (xafVar != null) {
                    l2 = xafVar.a;
                } else {
                    l2 = l;
                }
                if (l2 != null) {
                    long jLongValue2 = l2.longValue();
                    str4 = l5fVar.a;
                    xaf xafVar3 = l5fVar.f;
                    R = str4;
                    if (str4 == null) {
                        R = l;
                    } else if (z) {
                        v30 v30Var2 = (v30) this.c.j.q.getValue();
                        str5 = l5fVar.b;
                        str6 = str5;
                        if (str5 == null) {
                            str6 = str4;
                        }
                        R = q6e.R(v30Var2, str6, str4);
                    }
                    if (R != 0) {
                        ev1Var = l;
                    } else {
                        ev1Var = l;
                    }
                } else {
                    ev1Var = l;
                }
            }
            if (ev1Var != null) {
                arrayList6.add(ev1Var);
            }
        }
        return arrayList6;
        String str16 = str2;
        List list6 = (List) obj4;
        boolean zI = e77.i(str16, "anime");
        s8fVar.v = bx1Var2;
        s8fVar.w = rc5Var2;
        s8fVar.x = null;
        s8fVar.y = ea8Var;
        s8fVar.z = ea8VarC;
        s8fVar.A = list6;
        s8fVar.B = r1;
        s8fVar.C = zI;
        s8fVar.F = 2;
        Object objP = p(str16, s8fVar);
        if (objP != jc3Var) {
            obj4 = objP;
            z = zI;
            ea8Var2 = ea8VarC;
            list = list6;
            bx1Var3 = bx1Var2;
            ea8Var3 = ea8Var;
            rc5Var3 = rc5Var2;
            collectionValues = ((o5f) obj4).b.values();
            listO = o(dr4.Z(rc5Var3.a), collectionValues);
            listO2 = o(dr4.A(rc5Var3.a), collectionValues);
            collection = rc5Var3.b;
            zIsEmpty = ((k0) collection).isEmpty();
            r12 = collection;
            if (!zIsEmpty) {
                hashSet = new HashSet();
                it = collectionValues.iterator();
                while (it.hasNext()) {
                    str3 = ((l5f) it.next()).r;
                    if (str3 != null) {
                        numValueOf = Integer.valueOf(str3.hashCode());
                    } else {
                        numValueOf = null;
                    }
                    if (numValueOf != null) {
                        hashSet.add(numValueOf);
                    }
                }
                arrayList = new ArrayList();
                while (r8.hasNext()) {
                    Long l5 = l3;
                    if (hashSet.contains(Integer.valueOf(((Number) obj5).intValue()))) {
                        arrayList.add(obj5);
                    }
                    l3 = l5;
                }
                r12 = arrayList;
            }
            l = l3;
            arrayList2 = new ArrayList();
            while (r4.hasNext()) {
                ea8VarN = n((f5f) ((k3b) obj6).q);
                if (ea8VarN == null) {
                    zContains2 = false;
                } else {
                    ea8Var3.getClass();
                    ea8Var2.getClass();
                    int i10 = ka8.v;
                    zContains2 = k2a.B(ea8Var3, ea8Var2).contains(ea8VarN);
                }
                if (zContains2) {
                    arrayList2.add(obj6);
                }
            }
            arrayList3 = new ArrayList();
            size = arrayList2.size();
            i2 = 0;
            while (i2 < size) {
                obj3 = arrayList2.get(i2);
                i2++;
                f5fVar = (f5f) ((k3b) obj3).q;
                i5fVar = f5fVar.d;
                iOrdinal = bx1Var3.ordinal();
                if (iOrdinal == 0) {
                    arrayList3.add(obj3);
                } else if (iOrdinal != 1) {
                    if (iOrdinal != i8) {
                        if (iOrdinal != 3) {
                            if (iOrdinal != 4) {
                                qp3.c();
                                return l;
                            }
                        } else if (f5fVar.c != null) {
                            arrayList3.add(obj3);
                        }
                    } else if (i5fVar == null) {
                    }
                } else if (i5fVar == null) {
                }
                i8 = 2;
            }
            arrayList4 = new ArrayList();
            size2 = arrayList3.size();
            i3 = 0;
            while (true) {
                list2 = mp4.q;
                if (i3 < size2) {
                    break;
                    break;
                }
                obj2 = arrayList3.get(i3);
                i3++;
                list3 = ((l5f) ((k3b) obj2).t).t;
                if (list3 != null) {
                    list2 = list3;
                }
                if (dr4.D(list2, listO, listO2)) {
                    arrayList4.add(obj2);
                }
            }
            arrayList5 = new ArrayList();
            size3 = arrayList4.size();
            i4 = 0;
            while (i4 < size3) {
                obj = arrayList4.get(i4);
                i4++;
                l5fVar2 = (l5f) ((k3b) obj).t;
                if (r12.isEmpty()) {
                    zContains = true;
                } else {
                    str10 = l5fVar2.r;
                    if (str10 == null) {
                        zContains = false;
                    } else {
                        zContains = r12.contains(Integer.valueOf(str10.hashCode()));
                    }
                }
                if (zContains) {
                    arrayList5.add(obj);
                }
            }
            arrayList6 = new ArrayList();
            size4 = arrayList5.size();
            i5 = 0;
            while (i5 < size4) {
                Object obj8 = arrayList5.get(i5);
                i5++;
                k3b k3bVar2 = (k3b) obj8;
                f5f f5fVar3 = (f5f) k3bVar2.q;
                l5fVar = (l5f) k3bVar2.t;
                l2 = f5fVar3.a;
                i5f i5fVar3 = f5fVar3.d;
                if (l2 != null) {
                    long jLongValue3 = l2.longValue();
                    str4 = l5fVar.a;
                    xaf xafVar4 = l5fVar.f;
                    R = str4;
                    if (str4 == null) {
                        R = l;
                    } else if (z) {
                        v30 v30Var3 = (v30) this.c.j.q.getValue();
                        str5 = l5fVar.b;
                        str6 = str5;
                        if (str5 == null) {
                            str6 = str4;
                        }
                        R = q6e.R(v30Var3, str6, str4);
                    }
                    if (R != 0) {
                        ev1Var = l;
                    } else {
                        ev1Var = l;
                    }
                } else {
                    xafVar = l5fVar.f;
                    if (xafVar != null) {
                        l2 = xafVar.a;
                    } else {
                        l2 = l;
                    }
                    if (l2 != null) {
                        long jLongValue4 = l2.longValue();
                        str4 = l5fVar.a;
                        xaf xafVar5 = l5fVar.f;
                        R = str4;
                        if (str4 == null) {
                            R = l;
                        } else if (z) {
                            v30 v30Var4 = (v30) this.c.j.q.getValue();
                            str5 = l5fVar.b;
                            str6 = str5;
                            if (str5 == null) {
                                str6 = str4;
                            }
                            R = q6e.R(v30Var4, str6, str4);
                        }
                        if (R != 0) {
                            ev1Var = l;
                        } else {
                            ev1Var = l;
                        }
                    } else {
                        ev1Var = l;
                    }
                }
                if (ev1Var != null) {
                    arrayList6.add(ev1Var);
                }
            }
            return arrayList6;
        }
        return jc3Var;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0041  */
    /* JADX WARN: Code duplicated, block: B:19:0x0058 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0056 -> B:20:0x0059). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.io.Serializable l(java.util.List r5, defpackage.la3 r6) {
        /*
            Method dump skipped, instruction units count: 216
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x8f.l(java.util.List, la3):java.io.Serializable");
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:36:0x013d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x013d -> B:37:0x0142). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x015b -> B:38:0x0144). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.io.Serializable m(java.lang.String r16, defpackage.ea8 r17, defpackage.ea8 r18, defpackage.la3 r19) {
        /*
            Method dump skipped, instruction units count: 447
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x8f.m(java.lang.String, ea8, ea8, la3):java.io.Serializable");
    }

    public final Object p(String str, la3 la3Var) {
        return this.d.b(bjb.p("rolling/", str), false, new c8((byte) 23, null, this, str), la3Var);
    }
}
