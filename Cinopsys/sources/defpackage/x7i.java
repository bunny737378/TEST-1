package defpackage;

import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class x7i implements u4d {
    public final x9i a;
    public final ef8 b;
    public final Set c;

    public x7i(x9i x9iVar) {
        x9iVar.getClass();
        this.a = x9iVar;
        this.b = new ef8("TraktListDetailSrc");
        this.c = ze0.f1(new String[]{"rank", "added", "title", "released", "runtime", "popularity", "percentage", "votes", "my_rating", "watched", "collected"});
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static pz7 f(d0i d0iVar) {
        zwh zwhVar;
        String str;
        yyh yyhVar;
        yyh yyhVar2;
        bzh bzhVar;
        bzh bzhVar2;
        h3i h3iVar;
        p8i p8iVar;
        String str2;
        yyh yyhVar3;
        yyh yyhVar4;
        bzh bzhVar3;
        bzh bzhVar4;
        String str3;
        String strA;
        l1i l1iVar;
        String str4;
        String strA2;
        String str5 = d0iVar.e;
        hai haiVar = d0iVar.g;
        if (str5 != null) {
            switch (str5.hashCode()) {
                case -1544438277:
                    if (!str5.equals("episode") || (zwhVar = d0iVar.i) == null) {
                        return null;
                    }
                    int i = zwhVar.b;
                    yyh yyhVar5 = zwhVar.f;
                    String strValueOf = String.valueOf(yyhVar5.a);
                    wh9 wh9Var = wh9.w;
                    String strC = zwhVar.d;
                    if (strC == null) {
                        strC = bjb.C(i, "Episode ");
                    }
                    String str6 = strC;
                    Integer num = haiVar != null ? haiVar.b : null;
                    String strB = (haiVar == null || (bzhVar2 = haiVar.u) == null) ? null : bzhVar2.b();
                    String strA3 = (haiVar == null || (bzhVar = haiVar.u) == null) ? null : bzhVar.a();
                    String str7 = zwhVar.g;
                    if (str7 != null) {
                        str = str7;
                    } else if (haiVar != null) {
                        str7 = haiVar.e;
                        str = str7;
                    } else {
                        str = null;
                    }
                    return new pz7(strValueOf, wh9Var, false, str6, num, strB, strA3, str, zwhVar.i, zwhVar.l, d0iVar.a, d0iVar.c, null, haiVar != null ? haiVar.v : null, yyhVar5.c, yyhVar5.d, yyhVar5.b, yyhVar5.e, Integer.valueOf(zwhVar.a), Integer.valueOf(i), (haiVar == null || (yyhVar2 = haiVar.c) == null) ? null : String.valueOf(yyhVar2.a), (haiVar == null || (yyhVar = haiVar.c) == null) ? null : yyhVar.d, haiVar != null ? haiVar.a : null, 4100);
                case -991716523:
                    if (!str5.equals("person") || (h3iVar = d0iVar.j) == null) {
                        return null;
                    }
                    yyh yyhVar6 = h3iVar.b;
                    String strValueOf2 = String.valueOf(yyhVar6.a);
                    wh9 wh9Var2 = wh9.z;
                    String str8 = h3iVar.a;
                    k3i k3iVar = h3iVar.l;
                    return new pz7(strValueOf2, wh9Var2, false, str8, null, k3iVar != null ? k3iVar.b() : null, null, null, null, null, d0iVar.a, d0iVar.c, null, null, yyhVar6.c, yyhVar6.d, yyhVar6.b, null, null, null, null, null, null, 8261636);
                case -906335517:
                    if (str5.equals("season") && (p8iVar = d0iVar.h) != null) {
                        int i2 = p8iVar.a;
                        yyh yyhVar7 = p8iVar.b;
                        String strValueOf3 = String.valueOf(yyhVar7.a);
                        wh9 wh9Var3 = wh9.v;
                        String strC2 = p8iVar.g;
                        if (strC2 == null) {
                            strC2 = bjb.C(i2, "Season ");
                        }
                        String str9 = strC2;
                        Integer num2 = haiVar != null ? haiVar.b : null;
                        String strB2 = (haiVar == null || (bzhVar4 = haiVar.u) == null) ? null : bzhVar4.b();
                        String strA4 = (haiVar == null || (bzhVar3 = haiVar.u) == null) ? null : bzhVar3.a();
                        String str10 = p8iVar.h;
                        if (str10 != null) {
                            str2 = str10;
                        } else if (haiVar != null) {
                            str10 = haiVar.e;
                            str2 = str10;
                        } else {
                            str2 = null;
                        }
                        return new pz7(strValueOf3, wh9Var3, false, str9, num2, strB2, strA4, str2, p8iVar.c, p8iVar.i, d0iVar.a, d0iVar.c, null, haiVar != null ? haiVar.v : null, yyhVar7.c, yyhVar7.d, yyhVar7.b, yyhVar7.e, Integer.valueOf(i2), null, (haiVar == null || (yyhVar4 = haiVar.c) == null) ? null : String.valueOf(yyhVar4.a), (haiVar == null || (yyhVar3 = haiVar.c) == null) ? null : yyhVar3.d, haiVar != null ? haiVar.a : null, 528388);
                    }
                    break;
                case 3529469:
                    if (str5.equals("show") && haiVar != null) {
                        bzh bzhVar5 = haiVar.u;
                        yyh yyhVar8 = haiVar.c;
                        String strValueOf4 = String.valueOf(yyhVar8.a);
                        wh9 wh9Var4 = wh9.u;
                        String str11 = haiVar.a;
                        Integer num3 = haiVar.b;
                        if (bzhVar5 != null) {
                            String strB3 = bzhVar5.b();
                            strA = bzhVar5.a();
                            str3 = strB3;
                        } else {
                            str3 = null;
                            strA = null;
                        }
                        return new pz7(strValueOf4, wh9Var4, false, str11, num3, str3, strA, haiVar.e, haiVar.k, haiVar.w, d0iVar.a, d0iVar.c, null, haiVar.v, yyhVar8.c, yyhVar8.d, yyhVar8.b, yyhVar8.e, null, null, null, null, null, 8130564);
                    }
                    break;
                case 104087344:
                    if (str5.equals("movie") && (l1iVar = d0iVar.f) != null) {
                        bzh bzhVar6 = l1iVar.u;
                        yyh yyhVar9 = l1iVar.c;
                        String strValueOf5 = String.valueOf(yyhVar9.a);
                        wh9 wh9Var5 = wh9.t;
                        String str12 = l1iVar.a;
                        Integer num4 = l1iVar.b;
                        if (bzhVar6 != null) {
                            String strB4 = bzhVar6.b();
                            strA2 = bzhVar6.a();
                            str4 = strB4;
                        } else {
                            str4 = null;
                            strA2 = null;
                        }
                        return new pz7(strValueOf5, wh9Var5, false, str12, num4, str4, strA2, l1iVar.e, l1iVar.k, l1iVar.w, d0iVar.a, d0iVar.c, null, l1iVar.v, yyhVar9.c, yyhVar9.d, yyhVar9.b, null, null, null, null, null, null, 8261636);
                    }
                    break;
            }
        }
        return null;
    }

    public static e28 g(m4i m4iVar, String str) {
        xzh xzhVar = m4iVar.n;
        String strValueOf = String.valueOf(xzhVar.a);
        String str2 = xzhVar.b;
        String str3 = m4iVar.a;
        String str4 = m4iVar.b;
        String str5 = m4iVar.c;
        String str6 = m4iVar.d;
        int i = m4iVar.k;
        String str7 = m4iVar.i;
        String str8 = m4iVar.j;
        Integer num = m4iVar.m;
        int iIntValue = num != null ? num.intValue() : 0;
        Integer num2 = m4iVar.l;
        int iIntValue2 = num2 != null ? num2.intValue() : 0;
        Boolean bool = m4iVar.f;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : true;
        Boolean bool2 = m4iVar.e;
        return new e28(null, strValueOf, str2, str3, str4, str5, str6, i, false, false, str, null, false, null, str7, str8, iIntValue, iIntValue2, zBooleanValue, bool2 != null ? bool2.booleanValue() : false, m4iVar.g, m4iVar.h, false, false, 62923264);
    }

    @Override // defpackage.u4d
    public final Set a() {
        return this.c;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x009a, code lost:
    
        if (r2 != r6) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00c7, code lost:
    
        if (r2 == r6) goto L31;
     */
    @Override // defpackage.u4d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(java.lang.String r17, int r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, defpackage.la3 r22) {
        /*
            Method dump skipped, instruction units count: 371
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x7i.b(java.lang.String, int, java.lang.String, java.lang.String, java.lang.String, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    @Override // defpackage.u4d
    public final Object c(String str, ja3 ja3Var) {
        t7i t7iVar;
        if (ja3Var instanceof t7i) {
            t7iVar = (t7i) ja3Var;
            int i = t7iVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                t7iVar.x = i - Integer.MIN_VALUE;
            } else {
                t7iVar = new t7i(this, (la3) ja3Var);
            }
        } else {
            t7iVar = new t7i(this, (la3) ja3Var);
        }
        Object objE = t7iVar.v;
        int i2 = t7iVar.x;
        ef8 ef8Var = this.b;
        try {
            if (i2 == 0) {
                d26.N(objE);
                x9i x9iVar = this.a;
                t7iVar.x = 1;
                objE = x9iVar.e(str, t7iVar);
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
            boolean zA = pbdVar.a();
            int i3 = pbdVar.a;
            if (zA) {
                tzh tzhVar = (tzh) pbdVar.d;
                return rqh.I(tzhVar != null ? tzhVar.a : null);
            }
            ef8Var.b("Failed to fetch featured people: " + i3);
            return new acd(new Exception(q7b.W(i3)));
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            leg.g0(ef8Var.a, "Error fetching featured people", e2);
            return new acd(e2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    @Override // defpackage.u4d
    public final Object d(String str, la3 la3Var) {
        u7i u7iVar;
        String str2;
        String str3;
        if (la3Var instanceof u7i) {
            u7iVar = (u7i) la3Var;
            int i = u7iVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                u7iVar.z = i - Integer.MIN_VALUE;
            } else {
                u7iVar = new u7i(this, la3Var);
            }
        } else {
            u7iVar = new u7i(this, la3Var);
        }
        u7i u7iVar2 = u7iVar;
        Object objE = u7iVar2.x;
        int i2 = u7iVar2.z;
        ef8 ef8Var = this.b;
        Object obj = jc3.q;
        try {
            if (i2 == 0) {
                d26.N(objE);
                if (xcg.K0(str, "/", false)) {
                    List listM1 = xcg.m1(str, new String[]{"/"}, 2);
                    str2 = (String) listM1.get(0);
                    str3 = (String) listM1.get(1);
                    x9i x9iVar = this.a;
                    u7iVar2.v = str2;
                    u7iVar2.w = str3;
                    u7iVar2.z = 1;
                    bm2 bm2Var = x9iVar.a;
                    objE = bm2Var.e(qo6.b, "users/{id}/lists/{list_id}", new sq3(str2, str3, (byte) 25), new s9i(bm2Var, (byte) 13), u7iVar2);
                    if (objE != obj) {
                    }
                } else {
                    u7iVar2.z = 3;
                    Object objE2 = e(str, u7iVar2);
                    if (objE2 != obj) {
                        return objE2;
                    }
                }
            }
            if (i2 != 1) {
                if (i2 == 2 || i2 == 3) {
                    d26.N(objE);
                    return ((dcd) objE).q;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str3 = u7iVar2.w;
            str2 = u7iVar2.v;
            d26.N(objE);
            pbd pbdVar = (pbd) objE;
            Object obj2 = pbdVar.d;
            int i3 = pbdVar.a;
            m4i m4iVar = (m4i) obj2;
            if (pbdVar.a() && m4iVar != null) {
                return g(m4iVar, str2);
            }
            if (!pbdVar.a() && i3 != 404) {
                ef8Var.b("Failed to fetch public list info: " + i3);
                return new acd(new Exception(q7b.W(i3)));
            }
            u7iVar2.v = null;
            u7iVar2.w = null;
            u7iVar2.z = 2;
            Object objE3 = e(str3, u7iVar2);
            return objE3 != obj ? objE3 : obj;
        } catch (Exception e) {
            leg.g0(ef8Var.a, "Error fetching public list info", e);
            return new acd(e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object e(String str, la3 la3Var) {
        w7i w7iVar;
        String str2;
        String strA;
        if (la3Var instanceof w7i) {
            w7iVar = (w7i) la3Var;
            int i = w7iVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                w7iVar.x = i - Integer.MIN_VALUE;
            } else {
                w7iVar = new w7i(this, la3Var);
            }
        } else {
            w7iVar = new w7i(this, la3Var);
        }
        w7i w7iVar2 = w7iVar;
        Object objE = w7iVar2.v;
        int i2 = w7iVar2.x;
        if (i2 == 0) {
            d26.N(objE);
            w7iVar2.x = 1;
            bm2 bm2Var = this.a.a;
            objE = bm2Var.e(qo6.b, "lists/{id}", new i9i(str, (byte) 15), new t9i(bm2Var, (byte) 6), w7iVar2);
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
        Object obj = pbdVar.d;
        int i3 = pbdVar.a;
        nzh nzhVar = (nzh) obj;
        if (!pbdVar.a() || nzhVar == null) {
            if (pbdVar.a()) {
                return new acd(new Exception("List not found"));
            }
            this.b.b("Failed to fetch public list info: " + i3);
            return new acd(new Exception(q7b.W(i3)));
        }
        xzh xzhVar = nzhVar.o;
        oei oeiVar = nzhVar.p;
        String strValueOf = String.valueOf(xzhVar.a);
        String str3 = xzhVar.b;
        String str4 = nzhVar.a;
        String str5 = nzhVar.b;
        String str6 = nzhVar.c;
        String str7 = nzhVar.d;
        Integer num = nzhVar.l;
        int iIntValue = num != null ? num.intValue() : 0;
        boolean zI = e77.i(nzhVar.e, "official");
        if (oeiVar != null) {
            String str8 = oeiVar.a;
            strA = oeiVar.a();
            str2 = str8;
        } else {
            str2 = null;
            strA = null;
        }
        boolean z = oeiVar != null && (oeiVar.e || oeiVar.f);
        String str9 = nzhVar.j;
        String str10 = nzhVar.k;
        Integer num2 = nzhVar.n;
        int iIntValue2 = num2 != null ? num2.intValue() : 0;
        Integer num3 = nzhVar.m;
        int iIntValue3 = num3 != null ? num3.intValue() : 0;
        Boolean bool = nzhVar.g;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : true;
        Boolean bool2 = nzhVar.f;
        return new e28(null, strValueOf, str3, str4, str5, str6, str7, iIntValue, false, zI, str2, strA, z, null, str9, str10, iIntValue2, iIntValue3, zBooleanValue, bool2 != null ? bool2.booleanValue() : false, nzhVar.h, nzhVar.i, false, false, 62922752);
    }
}
