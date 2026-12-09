package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class v2j {
    public final wv0 a;
    public final ydi b;
    public final w1j c;
    public final mv9 d;
    public final ate e;
    public final wu4 f;
    public final rud g;
    public final utg h;
    public final ahd i;
    public final h4d j;
    public final zsg k;
    public final q0b l;
    public final t0d m;
    public final ac3 n;
    public final ef8 o;

    public v2j(wv0 wv0Var, ydi ydiVar, w1j w1jVar, mv9 mv9Var, ate ateVar, wu4 wu4Var, rud rudVar, utg utgVar, ahd ahdVar, h4d h4dVar, zsg zsgVar, q0b q0bVar, t0d t0dVar, ac3 ac3Var) {
        wv0Var.getClass();
        ydiVar.getClass();
        w1jVar.getClass();
        mv9Var.getClass();
        ateVar.getClass();
        wu4Var.getClass();
        rudVar.getClass();
        utgVar.getClass();
        ahdVar.getClass();
        h4dVar.getClass();
        zsgVar.getClass();
        q0bVar.getClass();
        t0dVar.getClass();
        ac3Var.getClass();
        this.a = wv0Var;
        this.b = ydiVar;
        this.c = w1jVar;
        this.d = mv9Var;
        this.e = ateVar;
        this.f = wu4Var;
        this.g = rudVar;
        this.h = utgVar;
        this.i = ahdVar;
        this.j = h4dVar;
        this.k = zsgVar;
        this.l = q0bVar;
        this.m = t0dVar;
        this.n = ac3Var;
        this.o = new ef8("WatchHistoryRepo");
    }

    public static x1j q(mui muiVar) {
        ixh ixhVar;
        yyh yyhVar;
        yyh yyhVar2;
        String str = muiVar.b;
        gu3 gu3Var = gu3.a;
        long jA = gu3.A();
        Long lK = gu3.K(str);
        if (lK != null && lK.longValue() > jA + 60000) {
            return null;
        }
        String strZ = gu3.z(muiVar.b);
        k3b k3bVarW = leg.W(strZ);
        Integer num = (Integer) k3bVarW.q;
        Integer num2 = (Integer) k3bVarW.t;
        String str2 = muiVar.d;
        boolean zI = e77.i(str2, "movie");
        se6 se6Var = se6.q;
        if (zI) {
            l1i l1iVar = muiVar.e;
            if (l1iVar != null) {
                yyh yyhVar3 = l1iVar.c;
                return new x1j(muiVar.h, strZ, muiVar.c, "movie", String.valueOf(yyhVar3.a), yyhVar3.d, l1iVar.a, l1iVar.b, null, null, null, null, l1iVar.f, null, null, num, num2, 0L, se6Var, null, 16047617);
            }
        } else if (e77.i(str2, "episode") && (ixhVar = muiVar.f) != null) {
            fxh fxhVar = ixhVar.d;
            hai haiVar = muiVar.g;
            Integer num3 = fxhVar.a;
            if (num3 != null) {
                int iIntValue = num3.intValue();
                String str3 = muiVar.h;
                String str4 = muiVar.c;
                String strValueOf = String.valueOf(iIntValue);
                Integer num4 = fxhVar.d;
                String str5 = ixhVar.c;
                String strValueOf2 = (haiVar == null || (yyhVar2 = haiVar.c) == null) ? null : String.valueOf(yyhVar2.a);
                Integer num5 = (haiVar == null || (yyhVar = haiVar.c) == null) ? null : yyhVar.d;
                String str6 = haiVar != null ? haiVar.a : null;
                int i = ixhVar.a;
                int i2 = ixhVar.b;
                Integer num6 = ixhVar.f;
                bzh bzhVar = ixhVar.h;
                return new x1j(str3, strZ, str4, "episode", strValueOf, num4, str5, null, strValueOf2, str6, Integer.valueOf(i), Integer.valueOf(i2), num6, bzhVar != null ? bzhVar.c() : null, num5, num, num2, 0L, se6Var, null, 15990785);
            }
        }
        return null;
    }

    public static String u(List list) {
        Object next;
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!iaf.g((String) next));
        String str = (String) next;
        return str == null ? (String) ql2.M0(list) : str;
    }

    public static String z(String str) {
        return str.length() >= 16 ? str.substring(0, 16) : str;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable A(ArrayList arrayList, la3 la3Var) {
        u2j u2jVar;
        if (la3Var instanceof u2j) {
            u2jVar = (u2j) la3Var;
            int i = u2jVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                u2jVar.y = i - Integer.MIN_VALUE;
            } else {
                u2jVar = new u2j(this, la3Var);
            }
        } else {
            u2jVar = new u2j(this, la3Var);
        }
        Object objO = u2jVar.w;
        int i2 = u2jVar.y;
        int i3 = 0;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(objO);
            ArrayList arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                arrayList2.add(String.valueOf(((Number) ((k3b) obj).t).longValue()));
            }
            sbe sbeVar = new sbe(this, ja3Var, (byte) 29);
            u2jVar.v = arrayList;
            u2jVar.y = 1;
            objO = ul8.o(arrayList2, 900, sbeVar, u2jVar);
            jc3 jc3Var = jc3.q;
            if (objO == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            arrayList = u2jVar.v;
            d26.N(objO);
        }
        Set setD1 = ql2.D1((Iterable) objO);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size2 = arrayList.size();
        while (i3 < size2) {
            Object obj2 = arrayList.get(i3);
            i3++;
            k3b k3bVar = (k3b) obj2;
            Object obj3 = k3bVar.q;
            String strValueOf = String.valueOf(((Number) k3bVar.t).longValue());
            if (!setD1.contains(strValueOf)) {
                Object je0Var = linkedHashMap.get(obj3);
                if (je0Var == null) {
                    je0Var = new je0();
                    linkedHashMap.put(obj3, je0Var);
                }
                ((je0) je0Var).addLast(strValueOf);
            }
        }
        return linkedHashMap;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0095  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, la3 la3Var) {
        a2j a2jVar;
        String str2;
        String str3;
        mv9 mv9Var;
        int iIntValue;
        String str4;
        if (la3Var instanceof a2j) {
            a2jVar = (a2j) la3Var;
            int i = a2jVar.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                a2jVar.A = i - Integer.MIN_VALUE;
            } else {
                a2jVar = new a2j(this, la3Var);
            }
        } else {
            a2jVar = new a2j(this, la3Var);
        }
        Object objM0 = a2jVar.y;
        int i2 = a2jVar.A;
        mv9 mv9Var2 = this.d;
        w1j w1jVar = this.c;
        ja3 ja3Var = null;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(objM0);
            a2jVar.v = str;
            a2jVar.A = 1;
            objM0 = leg.M0(a2jVar, new o1j(str, ja3Var, (byte) 9), w1jVar.a, true, false);
            if (objM0 != jc3Var) {
            }
        }
        if (i2 == 1) {
            str = a2jVar.v;
            d26.N(objM0);
        } else {
            if (i2 == 2) {
                str2 = a2jVar.v;
                d26.N(objM0);
                if (((Number) objM0).intValue() <= 0) {
                    a2jVar.v = str2;
                    a2jVar.w = mv9Var2;
                    a2jVar.x = str2;
                    a2jVar.A = 3;
                    objM0 = w1jVar.b(str2, a2jVar);
                    if (objM0 != jc3Var) {
                        str3 = str2;
                        mv9Var = mv9Var2;
                        iIntValue = ((Number) objM0).intValue();
                        a2jVar.v = str3;
                        a2jVar.w = null;
                        a2jVar.x = null;
                        a2jVar.A = 4;
                        if (mv9Var.B(iIntValue, a2jVar, str2) != jc3Var) {
                            str4 = str3;
                        }
                    }
                }
            }
            if (i2 == 3) {
                str2 = a2jVar.x;
                mv9Var = a2jVar.w;
                str3 = a2jVar.v;
                d26.N(objM0);
                iIntValue = ((Number) objM0).intValue();
                a2jVar.v = str3;
                a2jVar.w = null;
                a2jVar.x = null;
                a2jVar.A = 4;
                if (mv9Var.B(iIntValue, a2jVar, str2) != jc3Var) {
                    str4 = str3;
                }
            }
            if (i2 != 4) {
                if (i2 == 5) {
                    d26.N(objM0);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str4 = a2jVar.v;
            d26.N(objM0);
        }
        a2jVar.v = null;
        a2jVar.A = 5;
        return mv9Var2.p(str4, a2jVar) == jc3Var ? jc3Var : woiVar;
        if (!((Boolean) objM0).booleanValue()) {
            wh9 wh9Var = wh9.t;
            a2jVar.v = str;
            a2jVar.A = 2;
            objM0 = this.h.b(rmg.u, wh9Var, str, a2jVar);
            if (objM0 != jc3Var) {
                str2 = str;
                if (((Number) objM0).intValue() <= 0) {
                    a2jVar.v = str2;
                    a2jVar.w = mv9Var2;
                    a2jVar.x = str2;
                    a2jVar.A = 3;
                    objM0 = w1jVar.b(str2, a2jVar);
                    if (objM0 != jc3Var) {
                        str3 = str2;
                        mv9Var = mv9Var2;
                        iIntValue = ((Number) objM0).intValue();
                        a2jVar.v = str3;
                        a2jVar.w = null;
                        a2jVar.x = null;
                        a2jVar.A = 4;
                        if (mv9Var.B(iIntValue, a2jVar, str2) != jc3Var) {
                            str4 = str3;
                            a2jVar.v = null;
                            a2jVar.A = 5;
                            if (mv9Var2.p(str4, a2jVar) == jc3Var) {
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0093  */
    /* JADX WARN: Code duplicated, block: B:33:0x009f A[PHI: r1 r2
      0x009f: PHI (r1v3 java.lang.String) = (r1v2 java.lang.String), (r1v7 java.lang.String) binds: [B:32:0x009d, B:20:0x004d] A[DONT_GENERATE, DONT_INLINE]
      0x009f: PHI (r2v15 java.lang.Object) = (r2v14 java.lang.Object), (r2v1 java.lang.Object) binds: [B:32:0x009d, B:20:0x004d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:35:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object b(String str, la3 la3Var) {
        b2j b2jVar;
        String str2 = str;
        if (la3Var instanceof b2j) {
            b2jVar = (b2j) la3Var;
            int i = b2jVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                b2jVar.y = i - Integer.MIN_VALUE;
            } else {
                b2jVar = new b2j(this, la3Var);
            }
        } else {
            b2jVar = new b2j(this, la3Var);
        }
        Object objM0 = b2jVar.w;
        int i2 = b2jVar.y;
        rmg rmgVar = rmg.u;
        byte b = 0;
        utg utgVar = this.h;
        ja3 ja3Var = null;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(objM0);
            b2jVar.v = str2;
            b2jVar.y = 1;
            objM0 = leg.M0(b2jVar, new o1j(str2, ja3Var, (byte) 10), this.c.a, true, false);
            if (objM0 != jc3Var) {
            }
        }
        if (i2 == 1) {
            str2 = b2jVar.v;
            d26.N(objM0);
        } else {
            if (i2 == 2) {
                str2 = b2jVar.v;
                d26.N(objM0);
                if (((Number) objM0).intValue() <= 0) {
                    wh9 wh9Var = wh9.u;
                    b2jVar.v = str2;
                    b2jVar.y = 3;
                    objM0 = utgVar.b(rmgVar, wh9Var, str2, b2jVar);
                    if (objM0 != jc3Var) {
                        if (((Number) objM0).intValue() <= 0) {
                            b2jVar.v = str2;
                            b2jVar.y = 4;
                            if (leg.M0(b2jVar, new bu4(str2, ja3Var, b), this.f.a, false, true) != jc3Var) {
                            }
                        }
                    }
                }
            }
            if (i2 == 3) {
                str2 = b2jVar.v;
                d26.N(objM0);
                if (((Number) objM0).intValue() <= 0) {
                    b2jVar.v = str2;
                    b2jVar.y = 4;
                    if (leg.M0(b2jVar, new bu4(str2, ja3Var, b), this.f.a, false, true) != jc3Var) {
                    }
                }
            }
            if (i2 != 4) {
                if (i2 == 5) {
                    d26.N(objM0);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str2 = b2jVar.v;
            d26.N(objM0);
        }
        b2jVar.v = null;
        b2jVar.y = 5;
        return this.e.x(str2, b2jVar) == jc3Var ? jc3Var : woiVar;
        if (!((Boolean) objM0).booleanValue()) {
            wh9 wh9Var2 = wh9.w;
            b2jVar.v = str2;
            b2jVar.y = 2;
            objM0 = utgVar.b(rmgVar, wh9Var2, str2, b2jVar);
            if (objM0 != jc3Var) {
                if (((Number) objM0).intValue() <= 0) {
                    wh9 wh9Var3 = wh9.u;
                    b2jVar.v = str2;
                    b2jVar.y = 3;
                    objM0 = utgVar.b(rmgVar, wh9Var3, str2, b2jVar);
                    if (objM0 != jc3Var) {
                        if (((Number) objM0).intValue() <= 0) {
                            b2jVar.v = str2;
                            b2jVar.y = 4;
                            if (leg.M0(b2jVar, new bu4(str2, ja3Var, b), this.f.a, false, true) != jc3Var) {
                                b2jVar.v = null;
                                b2jVar.y = 5;
                                if (this.e.x(str2, b2jVar) == jc3Var) {
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(la3 la3Var) {
        c2j c2jVar;
        if (la3Var instanceof c2j) {
            c2jVar = (c2j) la3Var;
            int i = c2jVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                c2jVar.x = i - Integer.MIN_VALUE;
            } else {
                c2jVar = new c2j(this, la3Var);
            }
        } else {
            c2jVar = new c2j(this, la3Var);
        }
        Object objM0 = c2jVar.v;
        int i2 = c2jVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(objM0);
            c2jVar.x = 1;
            byte b = 2;
            objM0 = leg.M0(c2jVar, new mtg(b, ja3Var, b), this.c.a, false, true);
            jc3 jc3Var = jc3.q;
            if (objM0 == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objM0);
        }
        ((Number) objM0).intValue();
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0171  */
    /* JADX WARN: Code duplicated, block: B:43:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:46:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x01ca -> B:20:0x00b6). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object d(java.lang.String r18, java.util.Collection r19, defpackage.la3 r20) {
        /*
            Method dump skipped, instruction units count: 654
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v2j.d(java.lang.String, java.util.Collection, la3):java.lang.Object");
    }

    public final Object e(String str, la3 la3Var) {
        return leg.M0(la3Var, new bu4(str, null, (byte) 8), this.c.a, false, true);
    }

    public final Object f(String str, ojg ojgVar) {
        Object objC = this.c.c(str, ojgVar);
        return objC == jc3.q ? objC : woi.a;
    }

    public final Object g(String str, la3 la3Var) {
        return leg.M0(la3Var, new o1j(str, null, (byte) 1), this.c.a, true, false);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(String str, la3 la3Var) throws co6 {
        e2j e2jVar;
        if (la3Var instanceof e2j) {
            e2jVar = (e2j) la3Var;
            int i = e2jVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                e2jVar.y = i - Integer.MIN_VALUE;
            } else {
                e2jVar = new e2j(this, la3Var);
            }
        } else {
            e2jVar = new e2j(this, la3Var);
        }
        Object objA = e2jVar.w;
        int i2 = e2jVar.y;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(objA);
            int iF = this.j.f();
            f2j f2jVar = new f2j(this, str, ja3Var, (byte) 0);
            e2jVar.v = str;
            e2jVar.y = 1;
            objA = ayc.A(iF, f2jVar, e2jVar);
            jc3 jc3Var = jc3.q;
            if (objA == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = e2jVar.v;
            d26.N(objA);
        }
        z1b z1bVar = (z1b) objA;
        if (z1bVar instanceof y1b) {
            return ((y1b) z1bVar).a();
        }
        if (!(z1bVar instanceof x1b)) {
            qp3.c();
            return null;
        }
        throw ((x1b) z1bVar).c("Trakt history fetch failed for movie " + str);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(String str, la3 la3Var) throws co6 {
        g2j g2jVar;
        if (la3Var instanceof g2j) {
            g2jVar = (g2j) la3Var;
            int i = g2jVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                g2jVar.y = i - Integer.MIN_VALUE;
            } else {
                g2jVar = new g2j(this, la3Var);
            }
        } else {
            g2jVar = new g2j(this, la3Var);
        }
        Object objA = g2jVar.w;
        int i2 = g2jVar.y;
        ja3 ja3Var = null;
        byte b = 1;
        if (i2 == 0) {
            d26.N(objA);
            int iF = this.j.f();
            f2j f2jVar = new f2j(this, str, ja3Var, b);
            g2jVar.v = str;
            g2jVar.y = 1;
            objA = ayc.A(iF, f2jVar, g2jVar);
            jc3 jc3Var = jc3.q;
            if (objA == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = g2jVar.v;
            d26.N(objA);
        }
        z1b z1bVar = (z1b) objA;
        if (z1bVar instanceof y1b) {
            return ((y1b) z1bVar).a();
        }
        if (!(z1bVar instanceof x1b)) {
            qp3.c();
            return null;
        }
        throw ((x1b) z1bVar).c("Trakt history fetch failed for show " + str);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x008b, code lost:
    
        if (r1 == r9) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object j(int r19, int r20, defpackage.la3 r21, java.lang.String r22, java.lang.String r23) {
        /*
            r18 = this;
            r0 = r18
            r1 = r21
            boolean r2 = r1 instanceof defpackage.h2j
            if (r2 == 0) goto L18
            r2 = r1
            h2j r2 = (defpackage.h2j) r2
            int r3 = r2.B
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L18
            int r3 = r3 - r4
            r2.B = r3
        L16:
            r3 = r2
            goto L1e
        L18:
            h2j r2 = new h2j
            r2.<init>(r0, r1)
            goto L16
        L1e:
            java.lang.Object r1 = r3.z
            int r2 = r3.B
            r6 = 0
            r7 = 2
            r8 = 1
            jc3 r9 = defpackage.jc3.q
            if (r2 == 0) goto L47
            if (r2 == r8) goto L37
            if (r2 != r7) goto L31
            defpackage.d26.N(r1)
            goto L8e
        L31:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r0)
            return r6
        L37:
            int r2 = r3.y
            int r4 = r3.x
            java.lang.String r5 = r3.w
            java.lang.String r10 = r3.v
            defpackage.d26.N(r1)
            r14 = r2
            r13 = r4
            r15 = r5
            r12 = r10
            goto L6b
        L47:
            defpackage.d26.N(r1)
            r4 = r22
            r3.v = r4
            r5 = r23
            r3.w = r5
            r1 = r19
            r3.x = r1
            r2 = r20
            r3.y = r2
            r3.B = r8
            java.lang.Object r10 = r0.l(r1, r2, r3, r4, r5)
            if (r10 == r9) goto L8d
            r13 = r19
            r14 = r20
            r12 = r22
            r15 = r23
            r1 = r10
        L6b:
            java.lang.String r1 = (java.lang.String) r1
            if (r1 != 0) goto L97
            r3.v = r6
            r3.w = r6
            r3.x = r13
            r3.y = r14
            r3.B = r7
            w1j r0 = r0.c
            tgd r0 = r0.a
            i7 r11 = new i7
            r16 = 0
            r17 = 11
            r11.<init>(r12, r13, r14, r15, r16, r17)
            r1 = 0
            java.lang.Object r1 = defpackage.leg.M0(r3, r11, r0, r8, r1)
            if (r1 != r9) goto L8e
        L8d:
            return r9
        L8e:
            java.util.List r1 = (java.util.List) r1
            java.lang.Object r0 = defpackage.ql2.M0(r1)
            java.lang.String r0 = (java.lang.String) r0
            return r0
        L97:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v2j.j(int, int, la3, java.lang.String, java.lang.String):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x006c, code lost:
    
        if (r15 == r4) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object k(java.lang.String r12, java.lang.String r13, java.lang.String r14, defpackage.la3 r15) {
        /*
            r11 = this;
            boolean r0 = r15 instanceof defpackage.i2j
            if (r0 == 0) goto L13
            r0 = r15
            i2j r0 = (defpackage.i2j) r0
            int r1 = r0.A
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.A = r1
            goto L18
        L13:
            i2j r0 = new i2j
            r0.<init>(r11, r15)
        L18:
            java.lang.Object r15 = r0.y
            int r1 = r0.A
            r2 = 2
            r3 = 1
            jc3 r4 = defpackage.jc3.q
            if (r1 == 0) goto L3e
            if (r1 == r3) goto L31
            if (r1 != r2) goto L2a
            defpackage.d26.N(r15)
            goto L6f
        L2a:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r11)
            r11 = 0
            return r11
        L31:
            java.lang.String r14 = r0.x
            java.lang.String r13 = r0.w
            java.lang.String r12 = r0.v
            defpackage.d26.N(r15)
        L3a:
            r6 = r12
            r7 = r13
            r8 = r14
            goto L50
        L3e:
            defpackage.d26.N(r15)
            r0.v = r12
            r0.w = r13
            r0.x = r14
            r0.A = r3
            java.lang.Object r15 = r11.m(r12, r13, r14, r0)
            if (r15 != r4) goto L3a
            goto L6e
        L50:
            java.lang.String r15 = (java.lang.String) r15
            if (r15 != 0) goto L78
            r9 = 0
            r0.v = r9
            r0.w = r9
            r0.x = r9
            r0.A = r2
            w1j r11 = r11.c
            tgd r11 = r11.a
            m1j r5 = new m1j
            r10 = 0
            r5.<init>(r6, r7, r8, r9, r10)
            r12 = 0
            java.lang.Object r15 = defpackage.leg.M0(r0, r5, r11, r3, r12)
            if (r15 != r4) goto L6f
        L6e:
            return r4
        L6f:
            java.util.List r15 = (java.util.List) r15
            java.lang.Object r11 = defpackage.ql2.M0(r15)
            java.lang.String r11 = (java.lang.String) r11
            return r11
        L78:
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v2j.k(java.lang.String, java.lang.String, java.lang.String, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object l(int i, int i2, la3 la3Var, String str, String str2) {
        j2j j2jVar;
        if (la3Var instanceof j2j) {
            j2jVar = (j2j) la3Var;
            int i3 = j2jVar.y;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                j2jVar.y = i3 - Integer.MIN_VALUE;
            } else {
                j2jVar = new j2j(this, la3Var);
            }
        } else {
            j2jVar = new j2j(this, la3Var);
        }
        Object objM0 = j2jVar.w;
        int i4 = j2jVar.y;
        if (i4 == 0) {
            d26.N(objM0);
            j2jVar.v = this;
            j2jVar.y = 1;
            objM0 = leg.M0(j2jVar, new i7(str, i, i2, str2, (ja3) null, (byte) 12), this.c.a, true, false);
            jc3 jc3Var = jc3.q;
            if (objM0 == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i4 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = j2jVar.v;
            d26.N(objM0);
        }
        this.getClass();
        return u((List) objM0);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object m(String str, String str2, String str3, la3 la3Var) {
        k2j k2jVar;
        if (la3Var instanceof k2j) {
            k2jVar = (k2j) la3Var;
            int i = k2jVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                k2jVar.y = i - Integer.MIN_VALUE;
            } else {
                k2jVar = new k2j(this, la3Var);
            }
        } else {
            k2jVar = new k2j(this, la3Var);
        }
        Object objM0 = k2jVar.w;
        int i2 = k2jVar.y;
        if (i2 == 0) {
            d26.N(objM0);
            k2jVar.v = this;
            k2jVar.y = 1;
            objM0 = leg.M0(k2jVar, new m1j(str, str2, str3, null, (byte) 1), this.c.a, true, false);
            jc3 jc3Var = jc3.q;
            if (objM0 == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = k2jVar.v;
            d26.N(objM0);
        }
        this.getClass();
        return u((List) objM0);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object n(String str, la3 la3Var) {
        l2j l2jVar;
        if (la3Var instanceof l2j) {
            l2jVar = (l2j) la3Var;
            int i = l2jVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                l2jVar.x = i - Integer.MIN_VALUE;
            } else {
                l2jVar = new l2j(this, la3Var);
            }
        } else {
            l2jVar = new l2j(this, la3Var);
        }
        Object objM0 = l2jVar.v;
        int i2 = l2jVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(objM0);
            l2jVar.x = 1;
            objM0 = leg.M0(l2jVar, new sse(str, ja3Var, (byte) 27), this.c.a, true, false);
            jc3 jc3Var = jc3.q;
            if (objM0 == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objM0);
        }
        return Boolean.valueOf(((Number) objM0).intValue() > 0);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0077, code lost:
    
        if (r12 == r7) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o(defpackage.x1j r11, defpackage.la3 r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof defpackage.m2j
            if (r0 == 0) goto L13
            r0 = r12
            m2j r0 = (defpackage.m2j) r0
            int r1 = r0.y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.y = r1
            goto L18
        L13:
            m2j r0 = new m2j
            r0.<init>(r10, r12)
        L18:
            java.lang.Object r12 = r0.w
            int r1 = r0.y
            r2 = 0
            woi r3 = defpackage.woi.a
            w1j r10 = r10.c
            r4 = 2
            r5 = 0
            r6 = 1
            jc3 r7 = defpackage.jc3.q
            if (r1 == 0) goto L3c
            if (r1 == r6) goto L36
            if (r1 != r4) goto L30
            defpackage.d26.N(r12)
            goto L7a
        L30:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r10)
            return r5
        L36:
            x1j r11 = r0.v
            defpackage.d26.N(r12)
            goto L62
        L3c:
            defpackage.d26.N(r12)
            gu3 r12 = defpackage.gu3.a
            long r8 = defpackage.gu3.A()
            r12 = 16515071(0xfbffff, float:2.3142544E-38)
            x1j r12 = defpackage.x1j.a(r11, r5, r8, r12)
            r0.v = r11
            r0.y = r6
            tgd r1 = r10.a
            ttg r8 = new ttg
            r9 = 11
            r8.<init>(r9, r5, r10, r12)
            java.lang.Object r12 = defpackage.leg.M0(r0, r8, r1, r2, r6)
            if (r12 == r7) goto L60
            r12 = r3
        L60:
            if (r12 == r7) goto L79
        L62:
            java.lang.String r11 = r11.j
            if (r11 == 0) goto L83
            r0.v = r5
            r0.y = r4
            tgd r10 = r10.a
            bu4 r12 = new bu4
            r1 = 12
            r12.<init>(r11, r5, r1)
            java.lang.Object r12 = defpackage.leg.M0(r0, r12, r10, r2, r6)
            if (r12 != r7) goto L7a
        L79:
            return r7
        L7a:
            java.lang.Number r12 = (java.lang.Number) r12
            int r10 = r12.intValue()
            defpackage.s06.k(r10)
        L83:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v2j.o(x1j, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00af  */
    /* JADX WARN: Code duplicated, block: B:36:0x00cc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:? A[LOOP:0: B:29:0x00a9->B:39:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x007f, code lost:
    
        if (r12.z(r14, r0) != r6) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object p(java.util.ArrayList r13, defpackage.la3 r14) {
        /*
            Method dump skipped, instruction units count: 208
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v2j.p(java.util.ArrayList, la3):java.lang.Object");
    }

    public final c83 r(int i, String str) {
        w1j w1jVar = this.c;
        w1jVar.getClass();
        return jn4.D(w1jVar.a, new String[]{"watch_history", "movies", "shows", "media_cache", "episodes"}, new nud(str, i, (ja3) null, (byte) 26));
    }

    public final c83 s(int i) {
        return jn4.D(this.c.a, new String[]{"watch_history", "movies", "shows", "media_cache", "episodes"}, new qya(i, null, (byte) 1));
    }

    public final c83 t(int i, String str) {
        w1j w1jVar = this.c;
        w1jVar.getClass();
        return jn4.D(w1jVar.a, new String[]{"watch_history", "movies", "shows", "media_cache", "episodes"}, new nud(str, i, (ja3) null, (byte) 28));
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0122  */
    /* JADX WARN: Code duplicated, block: B:49:0x012a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:55:0x0148  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x013f, code lost:
    
        if (b(r4, r9) == r14) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x015d, code lost:
    
        if (a(r0, r9) == r14) goto L57;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object v(long r21, defpackage.ze r23, defpackage.la3 r24) {
        /*
            Method dump skipped, instruction units count: 355
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v2j.v(long, ze, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:199:0x04b4 A[Catch: Exception -> 0x056b, CancellationException -> 0x0577, TRY_LEAVE, TryCatch #3 {Exception -> 0x056b, blocks: (B:197:0x04ae, B:199:0x04b4), top: B:277:0x04ae }] */
    /* JADX WARN: Code duplicated, block: B:205:0x04de  */
    /* JADX WARN: Code duplicated, block: B:211:0x0508 A[Catch: Exception -> 0x050f, CancellationException -> 0x0517, TRY_LEAVE, TryCatch #42 {CancellationException -> 0x0517, Exception -> 0x050f, blocks: (B:209:0x0502, B:211:0x0508), top: B:324:0x0502 }] */
    /* JADX WARN: Code duplicated, block: B:295:0x04d3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:322:0x04e1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:339:? A[LOOP:0: B:277:0x04ae->B:339:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:118:0x033e -> B:301:0x0344). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:140:0x0375 -> B:292:0x037a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:181:0x046f -> B:247:0x0585). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:196:0x04ab -> B:277:0x04ae). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:220:0x0543 -> B:308:0x0549). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:246:0x0581 -> B:247:0x0585). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:254:0x05a2 -> B:255:0x05a3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:89:0x0286 -> B:292:0x037a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:95:0x02b5 -> B:297:0x02b8). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object w(defpackage.la3 r21) {
        /*
            Method dump skipped, instruction units count: 1498
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v2j.w(la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object x(la3 la3Var) {
        t2j t2jVar;
        if (la3Var instanceof t2j) {
            t2jVar = (t2j) la3Var;
            int i = t2jVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                t2jVar.x = i - Integer.MIN_VALUE;
            } else {
                t2jVar = new t2j(this, la3Var);
            }
        } else {
            t2jVar = new t2j(this, la3Var);
        }
        Object objI = t2jVar.v;
        int i2 = t2jVar.x;
        if (i2 == 0) {
            d26.N(objI);
            t2jVar.x = 1;
            objI = this.c.i(t2jVar);
            jc3 jc3Var = jc3.q;
            if (objI == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objI);
        }
        ((Number) objI).intValue();
        return woi.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [ja3] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    public final Object y(List list, ojg ojgVar) {
        ?? y1jVar;
        String str;
        Integer num;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            y1jVar = 0;
            y1jVar = 0;
            y1jVar = 0;
            y1jVar = 0;
            y1jVar = 0;
            if (!it.hasNext()) {
                break;
            }
            x1j x1jVar = (x1j) it.next();
            if (e77.i(x1jVar.e, "episode") && (str = x1jVar.j) != null && (num = x1jVar.l) != null) {
                int iIntValue = num.intValue();
                Integer num2 = x1jVar.m;
                if (num2 != null) {
                    int iIntValue2 = num2.intValue();
                    String str2 = x1jVar.o;
                    if (str2 != null) {
                        y1jVar = new y1j(str, iIntValue, iIntValue2, str2);
                    }
                }
            }
            if (y1jVar != 0) {
                arrayList.add(y1jVar);
            }
        }
        if (!arrayList.isEmpty()) {
            Object objA = this.i.a(ojgVar, new wb5((byte) 2, (ja3) y1jVar, (Object) arrayList, (Object) this));
            if (objA == jc3.q) {
                return objA;
            }
        }
        return woi.a;
    }
}
