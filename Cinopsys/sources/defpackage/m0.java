package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m0 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;

    public /* synthetic */ m0(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0210 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:108:0x0212  */
    /* JADX WARN: Code duplicated, block: B:111:0x0219  */
    /* JADX WARN: Code duplicated, block: B:139:0x02bf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:140:0x02c1 A[Catch: all -> 0x02f7, LOOP:6: B:126:0x0289->B:140:0x02c1, LOOP_END, TryCatch #1 {, blocks: (B:119:0x0266, B:121:0x0276, B:123:0x027c, B:126:0x0289, B:128:0x0294, B:130:0x029e, B:132:0x02a4, B:134:0x02ad, B:136:0x02b6, B:137:0x02b9, B:140:0x02c1, B:149:0x02e6, B:141:0x02c5, B:142:0x02cb, B:144:0x02d1, B:146:0x02d9, B:148:0x02e2), top: B:200:0x0266 }] */
    /* JADX WARN: Code duplicated, block: B:210:0x0197 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:223:0x02e6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x0192 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x0194 A[LOOP:3: B:62:0x015e->B:75:0x0194, LOOP_END] */
    /* JADX WARN: Instruction removed from duplicated block: B:111:0x0219, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v19 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r5v14, types: [java.lang.Object[], java.util.Set[]] */
    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        hkd hkdVar;
        Object objF1;
        char c = 7;
        ?? D = 0;
        s32Var = null;
        s32Var = null;
        s32Var = null;
        s32 s32Var = null;
        u97 u97Var = null;
        int i = 1;
        switch (this.q) {
            case 0:
                o0 o0Var = (o0) this.t;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    o0Var.a(0, uu5Var);
                } else {
                    uu5Var.b0();
                }
                return woi.a;
            case 1:
                xqd xqdVar = (xqd) this.t;
                i53.A(xqdVar.h1(), null, null, new l3(xqdVar, ((Float) obj).floatValue(), ((Float) obj2).floatValue(), null), 3);
                return Boolean.TRUE;
            case 2:
                ys ysVar = (ys) this.t;
                lg8 lg8Var = (lg8) obj;
                bl6 bl6Var = (bl6) obj2;
                qak qakVar = ysVar.G;
                if (qakVar == null) {
                    sak insetsWatcher = ysVar.J.getInsetsWatcher();
                    insetsWatcher.getClass();
                    qakVar = new qak(insetsWatcher);
                    ysVar.G = qakVar;
                }
                qakVar.c(lg8Var, bl6Var);
                return woi.a;
            case 3:
                gt5 gt5Var = (gt5) this.t;
                String str = (String) obj;
                str.getClass();
                gt5Var.j(new sz7((String) D, str, (String) obj2, i));
                return woi.a;
            case 4:
                ((Integer) obj2).getClass();
                ((v03) this.t).a(nal.K(1), (uu5) obj);
                return woi.a;
            case 5:
                uu5 uu5Var2 = (uu5) this.t;
                sr9 sr9Var = (sr9) obj;
                sr9 sr9VarE0 = (qr9) obj2;
                if (sr9VarE0 instanceof z03) {
                    vt5 vt5Var = ((z03) sr9VarE0).q;
                    bki.h(3, vt5Var);
                    sr9VarE0 = v7h.e0(uu5Var2, (sr9) vt5Var.g(pr9.q, uu5Var2, 0));
                }
                return sr9Var.K(sr9VarE0);
            case 6:
                bkd bkdVar = (bkd) obj;
                List list = (List) ((ut5) this.t).p(bkdVar, obj2);
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    Object obj3 = list.get(i2);
                    if (obj3 != null && (hkdVar = bkdVar.t) != null && !hkdVar.c(obj3)) {
                        throw new IllegalArgumentException(("item at index " + i2 + " can't be saved: " + obj3).toString());
                    }
                }
                if (list.isEmpty()) {
                    return null;
                }
                return new ArrayList(list);
            case 7:
                p0d p0dVar = (p0d) this.t;
                Set set = (Set) obj;
                synchronized (p0dVar.d) {
                    if (((j0d) p0dVar.v.getValue()).compareTo(j0d.w) >= 0) {
                        z3a z3aVar = p0dVar.i;
                        if (set instanceof fod) {
                            z3a z3aVar2 = ((fod) set).q;
                            Object[] objArr = z3aVar2.b;
                            long[] jArr = z3aVar2.a;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                int i3 = 0;
                                while (true) {
                                    long j = jArr[i3];
                                    if ((((~j) << c) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i4 = 8 - ((~(i3 - length)) >>> 31);
                                        for (int i5 = 0; i5 < i4; i5++) {
                                            if ((j & 255) < 128) {
                                                Object obj4 = objArr[(i3 << 3) + i5];
                                                if (!(obj4 instanceof x5g) || ((x5g) obj4).e(1)) {
                                                    z3aVar.a(obj4);
                                                }
                                            }
                                            j >>= 8;
                                        }
                                        if (i4 == 8) {
                                            if (i3 != length) {
                                                i3++;
                                                c = 7;
                                            }
                                        }
                                    } else if (i3 != length) {
                                        i3++;
                                        c = 7;
                                    }
                                }
                            }
                        } else {
                            for (Object obj5 : set) {
                                if (!(obj5 instanceof x5g) || ((x5g) obj5).e(1)) {
                                    z3aVar.a(obj5);
                                }
                            }
                        }
                        D = p0dVar.D();
                    }
                    break;
                }
                if (D != 0) {
                    ((fy1) D).f(woi.a);
                }
                return woi.a;
            case 8:
                ljd ljdVar = (ljd) this.t;
                int iIntValue2 = ((Integer) obj).intValue();
                wb3 wb3Var = (wb3) obj2;
                xb3 key = wb3Var.getKey();
                wb3 wb3VarR = ljdVar.w.R(key);
                if (key == akd.H) {
                    u97 u97Var2 = (u97) wb3VarR;
                    u97 parent = (u97) wb3Var;
                    while (parent != null) {
                        if (parent == u97Var2 || !(parent instanceof bpd)) {
                            u97Var = parent;
                            if (u97Var == u97Var2) {
                                throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + u97Var + ", expected child of " + u97Var2 + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
                            }
                            if (u97Var2 != null) {
                                iIntValue2++;
                            }
                        } else {
                            z92 z92Var = (z92) gf0.a.getObjectVolatile((bpd) parent, da7.t);
                            parent = z92Var != null ? z92Var.getParent() : null;
                        }
                    }
                    if (u97Var == u97Var2) {
                        throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + u97Var + ", expected child of " + u97Var2 + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
                    }
                    if (u97Var2 != null) {
                        iIntValue2++;
                    }
                } else if (wb3Var != wb3VarR) {
                    iIntValue2 = Integer.MIN_VALUE;
                } else {
                    iIntValue2++;
                }
                return Integer.valueOf(iIntValue2);
            case 9:
                ((Integer) obj2).getClass();
                nal.b((oae) this.t, (uu5) obj, nal.K(1));
                return woi.a;
            case 10:
                fsf fsfVar = (fsf) this.t;
                uu5 uu5Var3 = (uu5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    fsfVar.b.a(0, uu5Var3);
                } else {
                    uu5Var3.b0();
                }
                return woi.a;
            case 11:
                ksf ksfVar = (ksf) this.t;
                Set set2 = (Set) obj;
                synchronized (ksfVar.q) {
                    z3a z3aVar3 = ksfVar.v;
                    if (z3aVar3 != null) {
                        Object[] objArr2 = z3aVar3.b;
                        long[] jArr2 = z3aVar3.a;
                        int length2 = jArr2.length - 2;
                        if (length2 >= 0) {
                            int i6 = 0;
                            while (true) {
                                long j2 = jArr2[i6];
                                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i7 = 8 - ((~(i6 - length2)) >>> 31);
                                    int i8 = 0;
                                    while (true) {
                                        if (i8 < i7) {
                                            if ((j2 & 255) >= 128 || !set2.contains(objArr2[(i6 << 3) + i8])) {
                                                j2 >>= 8;
                                                i8++;
                                            } else {
                                                s32Var = ksfVar.x;
                                            }
                                        } else if (i7 == 8) {
                                            if (i6 != length2) {
                                                i6++;
                                            }
                                        }
                                    }
                                } else if (i6 != length2) {
                                    i6++;
                                }
                            }
                        }
                    } else if (ql2.E0(set2, ksfVar.t)) {
                        s32Var = ksfVar.x;
                    }
                }
                if (s32Var != null) {
                    s32Var.j(woi.a);
                }
                return woi.a;
            case 12:
                pzf pzfVar = (pzf) this.t;
                Set set3 = (Set) obj;
                AtomicReference atomicReference = pzfVar.b;
                while (true) {
                    Object obj6 = atomicReference.get();
                    if (obj6 == null) {
                        objF1 = set3;
                    } else if (obj6 instanceof Set) {
                        objF1 = bn1.O(new Set[]{obj6, set3});
                    } else {
                        if (!(obj6 instanceof List)) {
                            throw tb2.f("Unexpected notification");
                        }
                        objF1 = ql2.f1((Collection) obj6, bn1.N(set3));
                    }
                    do {
                        if (atomicReference.compareAndSet(obj6, objF1)) {
                            if (pzfVar.c()) {
                                pzfVar.a.j(new qs7(pzfVar, (byte) 26));
                            }
                            return woi.a;
                        }
                    } while (atomicReference.get() == obj6);
                }
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                nli nliVar = (nli) this.t;
                String str2 = (String) obj;
                List list2 = (List) obj2;
                str2.getClass();
                list2.getClass();
                nliVar.i.f(str2, list2);
                return woi.a;
            case 14:
                ((mn6) this.t).j(obj);
                return woi.a;
            case 15:
                mna mnaVar = (mna) this.t;
                String str3 = (String) obj;
                List list3 = (List) obj2;
                woi woiVar = woi.a;
                str3.getClass();
                list3.getClass();
                if (!str3.equalsIgnoreCase("Content-Length") && !str3.equalsIgnoreCase("Content-Type")) {
                    if (cwi.a.contains(str3)) {
                        Iterator it = list3.iterator();
                        while (it.hasNext()) {
                            mnaVar.p(str3, (String) it.next());
                        }
                    } else {
                        mnaVar.p(str3, ql2.R0(list3, str3.equalsIgnoreCase("Cookie") ? "; " : ",", null, null, null, 62));
                    }
                }
                return woiVar;
            case 16:
                return new r47(((long) ((pg1) this.t).a(0, (int) (((a57) obj).a >> 32), (eh7) obj2)) << 32);
            case 17:
                return new r47(((long) ((qg1) this.t).a(0, (int) (((a57) obj).a & 4294967295L))) & 4294967295L);
            default:
                return new r47(((um) this.t).a(0L, ((a57) obj).a, (eh7) obj2));
        }
    }

    public /* synthetic */ m0(Object obj, int i, byte b) {
        this.q = b;
        this.t = obj;
    }
}
