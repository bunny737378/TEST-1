package defpackage;

import java.io.Serializable;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class d82 {
    public final wv0 a;
    public final Map b;
    public final o72 c;
    public final bug d;
    public final gw0 e;
    public final ate f;
    public final mv9 g;
    public final v2j h;
    public final ef8 i;
    public final oyc j;

    public d82(wv0 wv0Var, Map map, o72 o72Var, bug bugVar, gw0 gw0Var, ate ateVar, mv9 mv9Var, v2j v2jVar) {
        wv0Var.getClass();
        o72Var.getClass();
        bugVar.getClass();
        gw0Var.getClass();
        ateVar.getClass();
        mv9Var.getClass();
        v2jVar.getClass();
        this.a = wv0Var;
        this.b = map;
        this.c = o72Var;
        this.d = bugVar;
        this.e = gw0Var;
        this.f = ateVar;
        this.g = mv9Var;
        this.h = v2jVar;
        this.i = new ef8("CheckInRepository");
        this.j = o72Var.c;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(wv0 wv0Var, ze zeVar, la3 la3Var) throws Throwable {
        q72 q72Var;
        wh9 wh9Var;
        Integer num;
        String str;
        Integer num2;
        if (la3Var instanceof q72) {
            q72Var = (q72) la3Var;
            int i = q72Var.B;
            if ((i & Integer.MIN_VALUE) != 0) {
                q72Var.B = i - Integer.MIN_VALUE;
            } else {
                q72Var = new q72(this, la3Var);
            }
        } else {
            q72Var = new q72(this, la3Var);
        }
        Object obj = q72Var.z;
        int i2 = q72Var.B;
        if (i2 == 0) {
            d26.N(obj);
            String str2 = zeVar.c;
            String str3 = zeVar.b;
            boolean zI = e77.i(str2, "episode");
            if (zI) {
                wv0 wv0Var2 = wv0.v;
                String str4 = zeVar.j;
                if (wv0Var == wv0Var2) {
                    if (str4 == null) {
                        return null;
                    }
                } else if (str4 != null) {
                }
                str3 = str4;
            }
            wh9 wh9Var2 = zI ? wh9.w : wh9.t;
            Integer num3 = zeVar.k;
            Integer num4 = zeVar.l;
            q72Var.v = wh9Var2;
            q72Var.w = str3;
            q72Var.x = num3;
            q72Var.y = num4;
            q72Var.B = 1;
            Serializable serializableK = k(zeVar, q72Var);
            Serializable serializable = jc3.q;
            if (serializableK == serializable) {
                return serializable;
            }
            wh9Var = wh9Var2;
            num = num3;
            str = str3;
            num2 = num4;
            obj = serializableK;
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Integer num5 = q72Var.y;
            Integer num6 = q72Var.x;
            String str5 = q72Var.w;
            wh9 wh9Var3 = q72Var.v;
            d26.N(obj);
            num2 = num5;
            num = num6;
            str = str5;
            wh9Var = wh9Var3;
        }
        return new cag(wh9Var, str, num, num2, (Integer) obj);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:38:0x00be  */
    /* JADX WARN: Code duplicated, block: B:40:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:49:0x010b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x0124  */
    /* JADX WARN: Code duplicated, block: B:57:0x017b  */
    /* JADX WARN: Code duplicated, block: B:59:0x018e  */
    /* JADX WARN: Code duplicated, block: B:62:0x0195  */
    /* JADX WARN: Code duplicated, block: B:64:0x01ac A[PHI: r11
      0x01ac: PHI (r11v27 ze) = (r11v24 ze), (r11v24 ze), (r11v28 ze) binds: [B:61:0x0193, B:63:0x01aa, B:13:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:66:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:71:0x01e5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:72:0x01e6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Instruction removed from duplicated block: B:38:0x00be, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:55:0x0124, please report this as an issue */
    public final Object b(l82 l82Var, la3 la3Var) throws Throwable {
        r72 r72Var;
        ze zeVar;
        wv0 wv0Var;
        y01 y01Var;
        y01 y01Var2;
        wv0 wv0Var2;
        wh9 wh9Var;
        String strA;
        Object objI;
        cag cagVar;
        Object objI2;
        Object obj;
        ze zeVar2;
        Integer numE;
        if (la3Var instanceof r72) {
            r72Var = (r72) la3Var;
            int i = r72Var.C;
            if ((i & Integer.MIN_VALUE) != 0) {
                r72Var.C = i - Integer.MIN_VALUE;
            } else {
                r72Var = new r72(this, la3Var);
            }
        } else {
            r72Var = new r72(this, la3Var);
        }
        Object obj2 = r72Var.A;
        int i2 = r72Var.C;
        woi woiVar = woi.a;
        o72 o72Var = this.c;
        Object obj3 = jc3.q;
        switch (i2) {
            case 0:
                d26.N(obj2);
                zeVar = (ze) this.j.q.getValue();
                Map map = this.b;
                wv0Var = this.a;
                et5 et5Var = (et5) map.get(wv0Var);
                y01Var = et5Var != null ? (y01) et5Var.b() : null;
                if (y01Var != null) {
                    if ((zeVar != null ? zeVar.n : null) != y62.u) {
                        if (zeVar == null) {
                            r72Var.v = l82Var;
                            r72Var.w = wv0Var;
                            r72Var.x = null;
                            r72Var.y = y01Var;
                            r72Var.C = 2;
                            if (o72Var.b(r72Var) != obj3) {
                                wv0Var2 = wv0Var;
                                if (l82Var != null) {
                                    Set set = gw0.b;
                                    if (!this.e.b(wv0Var2, ty1.H0, null)) {
                                        return new acd(new IllegalStateException("Cannot cancel a " + wv0Var2 + " check-in this app did not start"));
                                    }
                                    if (e77.i(l82Var.b(), "episode")) {
                                        wh9Var = wh9.w;
                                    } else {
                                        wh9Var = wh9.t;
                                    }
                                    strA = l82Var.a();
                                    if (strA == null) {
                                        strA = "0";
                                    }
                                    cag cagVar2 = new cag(wh9Var, strA);
                                    r72Var.v = null;
                                    r72Var.w = null;
                                    r72Var.x = null;
                                    r72Var.y = null;
                                    r72Var.C = 3;
                                    objI = y01Var.i(cagVar2, r72Var);
                                    if (objI != obj3) {
                                        return objI;
                                    }
                                }
                                return woiVar;
                            }
                        } else {
                            r72Var.v = null;
                            r72Var.w = wv0Var;
                            r72Var.x = zeVar;
                            r72Var.y = y01Var;
                            r72Var.C = 4;
                            Object objA = a(wv0Var, zeVar, r72Var);
                            if (objA != obj3) {
                                y01 y01Var3 = y01Var;
                                obj2 = objA;
                                y01Var2 = y01Var3;
                                cagVar = (cag) obj2;
                                if (cagVar == null) {
                                    String str = zeVar.b;
                                    String str2 = zeVar.c;
                                    this.i.b("ScrobbleStop aborted: could not build request; backend=" + wv0Var + ", backendId=" + str + ", showBackendId=" + zeVar.j + ", mediaType=" + str2);
                                    return new acd(new IllegalStateException("Cannot build stop request for " + wv0Var + " " + str2 + " — missing showBackendId"));
                                }
                                r72Var.v = null;
                                r72Var.w = wv0Var;
                                r72Var.x = zeVar;
                                r72Var.y = null;
                                r72Var.z = cagVar;
                                r72Var.C = 5;
                                objI2 = y01Var2.i(cagVar, r72Var);
                                if (objI2 != obj3) {
                                    ze zeVar3 = zeVar;
                                    obj = objI2;
                                    zeVar2 = zeVar3;
                                    if (obj instanceof acd) {
                                        numE = cagVar.e();
                                        r72Var.v = null;
                                        r72Var.w = null;
                                        r72Var.x = zeVar2;
                                        r72Var.y = null;
                                        r72Var.z = null;
                                        r72Var.C = 6;
                                        if (f(wv0Var, zeVar2, numE, r72Var) != obj3) {
                                            r72Var.v = null;
                                            r72Var.w = null;
                                            r72Var.x = null;
                                            r72Var.y = null;
                                            r72Var.z = null;
                                            r72Var.C = 7;
                                            if (j(zeVar2, r72Var) != obj3) {
                                                r72Var.v = null;
                                                r72Var.w = null;
                                                r72Var.x = null;
                                                r72Var.y = null;
                                                r72Var.z = null;
                                                r72Var.C = 8;
                                                if (o72Var.b(r72Var) != obj3) {
                                                    return woiVar;
                                                }
                                            }
                                        }
                                    } else {
                                        r72Var.v = null;
                                        r72Var.w = null;
                                        r72Var.x = null;
                                        r72Var.y = null;
                                        r72Var.z = null;
                                        r72Var.C = 7;
                                        if (j(zeVar2, r72Var) != obj3) {
                                            r72Var.v = null;
                                            r72Var.w = null;
                                            r72Var.x = null;
                                            r72Var.y = null;
                                            r72Var.z = null;
                                            r72Var.C = 8;
                                            if (o72Var.b(r72Var) != obj3) {
                                                return woiVar;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    return obj3;
                }
                r72Var.v = null;
                r72Var.w = null;
                r72Var.x = null;
                r72Var.y = null;
                r72Var.C = 1;
                if (o72Var.b(r72Var) == obj3) {
                    return obj3;
                }
                return woiVar;
            case 1:
            case 8:
                d26.N(obj2);
                return woiVar;
            case 2:
                y01 y01Var4 = r72Var.y;
                wv0Var2 = r72Var.w;
                l82 l82Var2 = r72Var.v;
                d26.N(obj2);
                y01Var = y01Var4;
                l82Var = l82Var2;
                if (l82Var != null) {
                    Set set2 = gw0.b;
                    if (!this.e.b(wv0Var2, ty1.H0, null)) {
                        return new acd(new IllegalStateException("Cannot cancel a " + wv0Var2 + " check-in this app did not start"));
                    }
                    if (e77.i(l82Var.b(), "episode")) {
                        wh9Var = wh9.w;
                    } else {
                        wh9Var = wh9.t;
                    }
                    strA = l82Var.a();
                    if (strA == null) {
                        strA = "0";
                    }
                    cag cagVar3 = new cag(wh9Var, strA);
                    r72Var.v = null;
                    r72Var.w = null;
                    r72Var.x = null;
                    r72Var.y = null;
                    r72Var.C = 3;
                    objI = y01Var.i(cagVar3, r72Var);
                    if (objI != obj3) {
                        return objI;
                    }
                    return obj3;
                }
                return woiVar;
            case 3:
                d26.N(obj2);
                return ((dcd) obj2).q;
            case 4:
                y01Var2 = r72Var.y;
                zeVar = r72Var.x;
                wv0Var = r72Var.w;
                d26.N(obj2);
                cagVar = (cag) obj2;
                if (cagVar == null) {
                    String str3 = zeVar.b;
                    String str4 = zeVar.c;
                    this.i.b("ScrobbleStop aborted: could not build request; backend=" + wv0Var + ", backendId=" + str3 + ", showBackendId=" + zeVar.j + ", mediaType=" + str4);
                    return new acd(new IllegalStateException("Cannot build stop request for " + wv0Var + " " + str4 + " — missing showBackendId"));
                }
                r72Var.v = null;
                r72Var.w = wv0Var;
                r72Var.x = zeVar;
                r72Var.y = null;
                r72Var.z = cagVar;
                r72Var.C = 5;
                objI2 = y01Var2.i(cagVar, r72Var);
                if (objI2 != obj3) {
                    ze zeVar4 = zeVar;
                    obj = objI2;
                    zeVar2 = zeVar4;
                    if (obj instanceof acd) {
                        numE = cagVar.e();
                        r72Var.v = null;
                        r72Var.w = null;
                        r72Var.x = zeVar2;
                        r72Var.y = null;
                        r72Var.z = null;
                        r72Var.C = 6;
                        if (f(wv0Var, zeVar2, numE, r72Var) != obj3) {
                            r72Var.v = null;
                            r72Var.w = null;
                            r72Var.x = null;
                            r72Var.y = null;
                            r72Var.z = null;
                            r72Var.C = 7;
                            if (j(zeVar2, r72Var) != obj3) {
                                r72Var.v = null;
                                r72Var.w = null;
                                r72Var.x = null;
                                r72Var.y = null;
                                r72Var.z = null;
                                r72Var.C = 8;
                                if (o72Var.b(r72Var) != obj3) {
                                    return woiVar;
                                }
                            }
                        }
                    } else {
                        r72Var.v = null;
                        r72Var.w = null;
                        r72Var.x = null;
                        r72Var.y = null;
                        r72Var.z = null;
                        r72Var.C = 7;
                        if (j(zeVar2, r72Var) != obj3) {
                            r72Var.v = null;
                            r72Var.w = null;
                            r72Var.x = null;
                            r72Var.y = null;
                            r72Var.z = null;
                            r72Var.C = 8;
                            if (o72Var.b(r72Var) != obj3) {
                                return woiVar;
                            }
                        }
                    }
                }
                return obj3;
            case 5:
                cag cagVar4 = r72Var.z;
                ze zeVar5 = r72Var.x;
                wv0Var = r72Var.w;
                d26.N(obj2);
                Object obj4 = ((dcd) obj2).q;
                cagVar = cagVar4;
                zeVar2 = zeVar5;
                obj = obj4;
                if (obj instanceof acd) {
                    numE = cagVar.e();
                    r72Var.v = null;
                    r72Var.w = null;
                    r72Var.x = zeVar2;
                    r72Var.y = null;
                    r72Var.z = null;
                    r72Var.C = 6;
                    if (f(wv0Var, zeVar2, numE, r72Var) != obj3) {
                        r72Var.v = null;
                        r72Var.w = null;
                        r72Var.x = null;
                        r72Var.y = null;
                        r72Var.z = null;
                        r72Var.C = 7;
                        if (j(zeVar2, r72Var) != obj3) {
                            r72Var.v = null;
                            r72Var.w = null;
                            r72Var.x = null;
                            r72Var.y = null;
                            r72Var.z = null;
                            r72Var.C = 8;
                            if (o72Var.b(r72Var) != obj3) {
                                return woiVar;
                            }
                        }
                    }
                } else {
                    r72Var.v = null;
                    r72Var.w = null;
                    r72Var.x = null;
                    r72Var.y = null;
                    r72Var.z = null;
                    r72Var.C = 7;
                    if (j(zeVar2, r72Var) != obj3) {
                        r72Var.v = null;
                        r72Var.w = null;
                        r72Var.x = null;
                        r72Var.y = null;
                        r72Var.z = null;
                        r72Var.C = 8;
                        if (o72Var.b(r72Var) != obj3) {
                            return woiVar;
                        }
                    }
                }
                return obj3;
            case 6:
                zeVar2 = r72Var.x;
                d26.N(obj2);
                r72Var.v = null;
                r72Var.w = null;
                r72Var.x = null;
                r72Var.y = null;
                r72Var.z = null;
                r72Var.C = 7;
                if (j(zeVar2, r72Var) != obj3) {
                    r72Var.v = null;
                    r72Var.w = null;
                    r72Var.x = null;
                    r72Var.y = null;
                    r72Var.z = null;
                    r72Var.C = 8;
                    if (o72Var.b(r72Var) != obj3) {
                        return woiVar;
                    }
                }
                return obj3;
            case 7:
                d26.N(obj2);
                r72Var.v = null;
                r72Var.w = null;
                r72Var.x = null;
                r72Var.y = null;
                r72Var.z = null;
                r72Var.C = 8;
                if (o72Var.b(r72Var) != obj3) {
                    return obj3;
                }
                return woiVar;
            default:
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0093  */
    /* JADX WARN: Code duplicated, block: B:34:0x009e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00a8, code lost:
    
        if (r10.c.b(r0) == r7) goto L36;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(defpackage.la3 r11) throws java.lang.Throwable {
        /*
            r10 = this;
            boolean r0 = r11 instanceof defpackage.s72
            if (r0 == 0) goto L13
            r0 = r11
            s72 r0 = (defpackage.s72) r0
            int r1 = r0.B
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.B = r1
            goto L18
        L13:
            s72 r0 = new s72
            r0.<init>(r10, r11)
        L18:
            java.lang.Object r11 = r0.z
            int r1 = r0.B
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            jc3 r7 = defpackage.jc3.q
            if (r1 == 0) goto L4e
            if (r1 == r5) goto L42
            if (r1 == r4) goto L3c
            if (r1 == r3) goto L38
            if (r1 != r2) goto L32
            defpackage.d26.N(r11)
            goto Lab
        L32:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r10)
            return r6
        L38:
            defpackage.d26.N(r11)
            goto L9e
        L3c:
            ze r1 = r0.v
            defpackage.d26.N(r11)
            goto L94
        L42:
            ze r1 = r0.y
            wv0 r5 = r0.x
            d82 r8 = r0.w
            ze r9 = r0.v
            defpackage.d26.N(r11)
            goto L81
        L4e:
            defpackage.d26.N(r11)
            oyc r11 = r10.j
            n5g r11 = r11.q
            java.lang.Object r11 = r11.getValue()
            r1 = r11
            ze r1 = (defpackage.ze) r1
            if (r1 == 0) goto L9e
            y62 r11 = r1.n
            y62 r8 = defpackage.y62.u
            if (r11 == r8) goto L9e
            java.util.Map r11 = r10.b
            wv0 r8 = r10.a
            boolean r11 = r11.containsKey(r8)
            if (r11 == 0) goto L9e
            r0.v = r1
            r0.w = r10
            r0.x = r8
            r0.y = r1
            r0.B = r5
            java.io.Serializable r11 = r10.k(r1, r0)
            if (r11 == r7) goto Laa
            r9 = r1
            r5 = r8
            r8 = r10
        L81:
            java.lang.Integer r11 = (java.lang.Integer) r11
            r0.v = r9
            r0.w = r6
            r0.x = r6
            r0.y = r6
            r0.B = r4
            java.lang.Object r11 = r8.f(r5, r1, r11, r0)
            if (r11 == r7) goto Laa
            r1 = r9
        L94:
            r0.v = r6
            r0.B = r3
            java.lang.Object r11 = r10.j(r1, r0)
            if (r11 == r7) goto Laa
        L9e:
            r0.v = r6
            r0.B = r2
            o72 r10 = r10.c
            java.lang.Object r10 = r10.b(r0)
            if (r10 != r7) goto Lab
        Laa:
            return r7
        Lab:
            woi r10 = defpackage.woi.a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d82.c(la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:49:0x015a  */
    /* JADX WARN: Code duplicated, block: B:52:0x0179  */
    /* JADX WARN: Code duplicated, block: B:53:0x0191  */
    /* JADX WARN: Code duplicated, block: B:55:0x01de  */
    /* JADX WARN: Code duplicated, block: B:58:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:59:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:63:0x0245 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Type inference failed for: r12v6, types: [java.lang.Long, java.lang.String] */
    public final Object d(String str, String str2, String str3, String str4, String str5, Integer num, int i, int i2, String str6, Integer num2, la3 la3Var) {
        t72 t72Var;
        Integer num3;
        wv0 wv0Var;
        y01 y01Var;
        String str7;
        String str8;
        String str9;
        Integer num4;
        int i3;
        String str10;
        String str11;
        int i4;
        String str12;
        String str13;
        Integer numZ;
        Object objH;
        String str14;
        int i5;
        String str15;
        y01 y01Var2;
        int i6;
        String str16;
        String str17;
        Integer num5;
        wv0 wv0Var2;
        String str18;
        String str19;
        Integer num6;
        boolean zBooleanValue;
        int i7;
        Integer num7;
        Integer num8;
        Object objG;
        String str20;
        int i8;
        String str21;
        String str22;
        String str23;
        String str24;
        c72 b72Var;
        String str25;
        String str26;
        Integer num9;
        String str27;
        Integer num10;
        String str28;
        String str29;
        boolean z;
        Object objH2;
        if (la3Var instanceof t72) {
            t72Var = (t72) la3Var;
            int i9 = t72Var.L;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                t72Var.L = i9 - Integer.MIN_VALUE;
            } else {
                t72Var = new t72(this, la3Var);
            }
        } else {
            t72Var = new t72(this, la3Var);
        }
        Object obj = t72Var.J;
        int i10 = t72Var.L;
        Object obj2 = jc3.q;
        if (i10 != 0) {
            if (i10 == 1) {
                num3 = null;
                int i11 = t72Var.H;
                int i12 = t72Var.G;
                str7 = t72Var.E;
                y01Var = t72Var.D;
                wv0Var = t72Var.C;
                String str30 = t72Var.B;
                num4 = t72Var.A;
                String str31 = t72Var.z;
                str12 = t72Var.y;
                String str32 = t72Var.x;
                str11 = t72Var.w;
                str13 = t72Var.v;
                d26.N(obj);
                i3 = i11;
                i4 = i12;
                str8 = str32;
                str10 = str30;
                str9 = str31;
            } else {
                if (i10 == 2) {
                    num3 = null;
                    int i13 = t72Var.H;
                    int i14 = t72Var.G;
                    num5 = t72Var.F;
                    str17 = t72Var.E;
                    y01Var2 = t72Var.D;
                    wv0Var2 = t72Var.C;
                    str10 = t72Var.B;
                    num6 = t72Var.A;
                    str15 = t72Var.z;
                    str19 = t72Var.y;
                    String str33 = t72Var.x;
                    str18 = t72Var.w;
                    str16 = t72Var.v;
                    d26.N(obj);
                    str14 = str33;
                    i6 = i14;
                    i5 = i13;
                    zBooleanValue = ((Boolean) obj).booleanValue();
                    i7 = !zBooleanValue ? 1 : 0;
                    if (zBooleanValue) {
                        Integer num11 = num5;
                        Integer num12 = num6;
                        g82 g82Var = new g82(wh9.w, str17, new Integer(i6), new Integer(i5), str10, num11, num12);
                        num7 = num11;
                        num8 = num12;
                        t72Var.v = str16;
                        t72Var.w = str18;
                        t72Var.x = str14;
                        t72Var.y = str19;
                        t72Var.z = str15;
                        t72Var.A = num8;
                        t72Var.B = null;
                        t72Var.C = wv0Var2;
                        t72Var.D = null;
                        t72Var.E = null;
                        t72Var.F = num7;
                        t72Var.G = i6;
                        t72Var.H = i5;
                        t72Var.I = i7;
                        t72Var.L = 3;
                        objG = y01Var2.g(g82Var, t72Var);
                        if (objG != obj2) {
                            str20 = str16;
                            i8 = i7;
                            obj = objG;
                            str21 = str18;
                            str22 = str15;
                            str23 = str19;
                            str24 = str14;
                        }
                    } else {
                        ?? r12 = num3;
                        b72Var = new b72(7, r12, r12, r12);
                        str25 = str14;
                        str26 = str16;
                        num9 = num5;
                        str27 = str18;
                        num10 = num6;
                        str28 = str15;
                        str29 = str19;
                        if (i7 != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        w4g w4gVar = new w4g(str26, str25, str29, str28, num10, true, str27, new Integer(i6), new Integer(i5), num9);
                        t72Var.v = null;
                        t72Var.w = null;
                        t72Var.x = null;
                        t72Var.y = null;
                        t72Var.z = null;
                        t72Var.A = null;
                        t72Var.B = null;
                        t72Var.C = null;
                        t72Var.D = null;
                        t72Var.E = null;
                        t72Var.F = null;
                        t72Var.G = i6;
                        t72Var.H = i5;
                        t72Var.I = i7;
                        t72Var.L = 4;
                        objH2 = h(b72Var, z, wv0Var2, w4gVar, t72Var);
                        if (objH2 != obj2) {
                            return objH2;
                        }
                    }
                    return obj2;
                }
                if (i10 != 3) {
                    if (i10 == 4) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i8 = t72Var.I;
                i5 = t72Var.H;
                i6 = t72Var.G;
                num7 = t72Var.F;
                wv0Var2 = t72Var.C;
                num8 = t72Var.A;
                str22 = t72Var.z;
                str23 = t72Var.y;
                str24 = t72Var.x;
                str21 = t72Var.w;
                str20 = t72Var.v;
                d26.N(obj);
            }
            c72 c72Var = (c72) obj;
            i7 = i8;
            str27 = str21;
            num9 = num7;
            str26 = str20;
            num10 = num8;
            str28 = str22;
            str29 = str23;
            str25 = str24;
            b72Var = c72Var;
            if (i7 != 0) {
                z = true;
            } else {
                z = false;
            }
            w4g w4gVar2 = new w4g(str26, str25, str29, str28, num10, true, str27, new Integer(i6), new Integer(i5), num9);
            t72Var.v = null;
            t72Var.w = null;
            t72Var.x = null;
            t72Var.y = null;
            t72Var.z = null;
            t72Var.A = null;
            t72Var.B = null;
            t72Var.C = null;
            t72Var.D = null;
            t72Var.E = null;
            t72Var.F = null;
            t72Var.G = i6;
            t72Var.H = i5;
            t72Var.I = i7;
            t72Var.L = 4;
            objH2 = h(b72Var, z, wv0Var2, w4gVar2, t72Var);
            if (objH2 != obj2) {
                return obj2;
            }
            return objH2;
        }
        num3 = null;
        d26.N(obj);
        Map map = this.b;
        wv0Var = this.a;
        et5 et5Var = (et5) map.get(wv0Var);
        if (et5Var == null || (y01Var = (y01) et5Var.b()) == null) {
            return new m82(new xd9("No orchestrator for " + wv0Var));
        }
        int iOrdinal = wv0Var.ordinal();
        if (iOrdinal == 0) {
            str7 = str;
        } else {
            if (iOrdinal != 1 && iOrdinal != 2 && iOrdinal != 3) {
                qp3.c();
                return null;
            }
            str7 = str2;
        }
        if (num2 == null) {
            t72Var.v = str;
            t72Var.w = str2;
            str8 = str3;
            t72Var.x = str8;
            t72Var.y = str4;
            str9 = str5;
            t72Var.z = str9;
            num4 = num;
            t72Var.A = num4;
            str10 = str6;
            t72Var.B = str10;
            t72Var.C = wv0Var;
            t72Var.D = y01Var;
            t72Var.E = str7;
            t72Var.G = i;
            i3 = i2;
            t72Var.H = i3;
            t72Var.L = 1;
            Object objK = this.f.k(str2, t72Var);
            if (objK != obj2) {
                str11 = str2;
                i4 = i;
                str12 = str4;
                str13 = str;
                obj = objK;
            }
        } else {
            str8 = str3;
            str9 = str5;
            num4 = num;
            i3 = i2;
            str10 = str6;
            str11 = str2;
            i4 = i;
            str12 = str4;
            str13 = str;
            numZ = num2;
            t72Var.v = str13;
            t72Var.w = str11;
            t72Var.x = str8;
            t72Var.y = str12;
            t72Var.z = str9;
            t72Var.A = num4;
            t72Var.B = str10;
            t72Var.C = wv0Var;
            t72Var.D = y01Var;
            t72Var.E = str7;
            t72Var.F = numZ;
            t72Var.G = i4;
            t72Var.H = i3;
            t72Var.L = 2;
            objH = y01Var.h(t72Var);
            if (objH != obj2) {
                Integer num13 = numZ;
                obj = objH;
                str14 = str8;
                i5 = i3;
                str15 = str9;
                y01Var2 = y01Var;
                i6 = i4;
                str16 = str13;
                str17 = str7;
                num5 = num13;
                Integer num14 = num4;
                wv0Var2 = wv0Var;
                str18 = str11;
                str19 = str12;
                num6 = num14;
                zBooleanValue = ((Boolean) obj).booleanValue();
                i7 = !zBooleanValue ? 1 : 0;
                if (zBooleanValue) {
                    ?? r13 = num3;
                    b72Var = new b72(7, r13, r13, r13);
                    str25 = str14;
                    str26 = str16;
                    num9 = num5;
                    str27 = str18;
                    num10 = num6;
                    str28 = str15;
                    str29 = str19;
                    if (i7 != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    w4g w4gVar3 = new w4g(str26, str25, str29, str28, num10, true, str27, new Integer(i6), new Integer(i5), num9);
                    t72Var.v = null;
                    t72Var.w = null;
                    t72Var.x = null;
                    t72Var.y = null;
                    t72Var.z = null;
                    t72Var.A = null;
                    t72Var.B = null;
                    t72Var.C = null;
                    t72Var.D = null;
                    t72Var.E = null;
                    t72Var.F = null;
                    t72Var.G = i6;
                    t72Var.H = i5;
                    t72Var.I = i7;
                    t72Var.L = 4;
                    objH2 = h(b72Var, z, wv0Var2, w4gVar3, t72Var);
                    if (objH2 != obj2) {
                        return objH2;
                    }
                } else {
                    Integer num15 = num5;
                    Integer num16 = num6;
                    g82 g82Var2 = new g82(wh9.w, str17, new Integer(i6), new Integer(i5), str10, num15, num16);
                    num7 = num15;
                    num8 = num16;
                    t72Var.v = str16;
                    t72Var.w = str18;
                    t72Var.x = str14;
                    t72Var.y = str19;
                    t72Var.z = str15;
                    t72Var.A = num8;
                    t72Var.B = null;
                    t72Var.C = wv0Var2;
                    t72Var.D = null;
                    t72Var.E = null;
                    t72Var.F = num7;
                    t72Var.G = i6;
                    t72Var.H = i5;
                    t72Var.I = i7;
                    t72Var.L = 3;
                    objG = y01Var2.g(g82Var2, t72Var);
                    if (objG != obj2) {
                        str20 = str16;
                        i8 = i7;
                        obj = objG;
                        str21 = str18;
                        str22 = str15;
                        str23 = str19;
                        str24 = str14;
                        c72 c72Var2 = (c72) obj;
                        i7 = i8;
                        str27 = str21;
                        num9 = num7;
                        str26 = str20;
                        num10 = num8;
                        str28 = str22;
                        str29 = str23;
                        str25 = str24;
                        b72Var = c72Var2;
                        if (i7 != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        w4g w4gVar4 = new w4g(str26, str25, str29, str28, num10, true, str27, new Integer(i6), new Integer(i5), num9);
                        t72Var.v = null;
                        t72Var.w = null;
                        t72Var.x = null;
                        t72Var.y = null;
                        t72Var.z = null;
                        t72Var.A = null;
                        t72Var.B = null;
                        t72Var.C = null;
                        t72Var.D = null;
                        t72Var.E = null;
                        t72Var.F = null;
                        t72Var.G = i6;
                        t72Var.H = i5;
                        t72Var.I = i7;
                        t72Var.L = 4;
                        objH2 = h(b72Var, z, wv0Var2, w4gVar4, t72Var);
                        if (objH2 != obj2) {
                            return objH2;
                        }
                    }
                }
            }
        }
        return obj2;
        cze czeVar = (cze) obj;
        numZ = czeVar != null ? czeVar.z() : num3;
        t72Var.v = str13;
        t72Var.w = str11;
        t72Var.x = str8;
        t72Var.y = str12;
        t72Var.z = str9;
        t72Var.A = num4;
        t72Var.B = str10;
        t72Var.C = wv0Var;
        t72Var.D = y01Var;
        t72Var.E = str7;
        t72Var.F = numZ;
        t72Var.G = i4;
        t72Var.H = i3;
        t72Var.L = 2;
        objH = y01Var.h(t72Var);
        if (objH != obj2) {
            Integer num17 = numZ;
            obj = objH;
            str14 = str8;
            i5 = i3;
            str15 = str9;
            y01Var2 = y01Var;
            i6 = i4;
            str16 = str13;
            str17 = str7;
            num5 = num17;
            Integer num18 = num4;
            wv0Var2 = wv0Var;
            str18 = str11;
            str19 = str12;
            num6 = num18;
            zBooleanValue = ((Boolean) obj).booleanValue();
            i7 = !zBooleanValue ? 1 : 0;
            if (zBooleanValue) {
                ?? r14 = num3;
                b72Var = new b72(7, r14, r14, r14);
                str25 = str14;
                str26 = str16;
                num9 = num5;
                str27 = str18;
                num10 = num6;
                str28 = str15;
                str29 = str19;
                if (i7 != 0) {
                    z = true;
                } else {
                    z = false;
                }
                w4g w4gVar5 = new w4g(str26, str25, str29, str28, num10, true, str27, new Integer(i6), new Integer(i5), num9);
                t72Var.v = null;
                t72Var.w = null;
                t72Var.x = null;
                t72Var.y = null;
                t72Var.z = null;
                t72Var.A = null;
                t72Var.B = null;
                t72Var.C = null;
                t72Var.D = null;
                t72Var.E = null;
                t72Var.F = null;
                t72Var.G = i6;
                t72Var.H = i5;
                t72Var.I = i7;
                t72Var.L = 4;
                objH2 = h(b72Var, z, wv0Var2, w4gVar5, t72Var);
                if (objH2 != obj2) {
                    return objH2;
                }
            } else {
                Integer num19 = num5;
                Integer num110 = num6;
                g82 g82Var3 = new g82(wh9.w, str17, new Integer(i6), new Integer(i5), str10, num19, num110);
                num7 = num19;
                num8 = num110;
                t72Var.v = str16;
                t72Var.w = str18;
                t72Var.x = str14;
                t72Var.y = str19;
                t72Var.z = str15;
                t72Var.A = num8;
                t72Var.B = null;
                t72Var.C = wv0Var2;
                t72Var.D = null;
                t72Var.E = null;
                t72Var.F = num7;
                t72Var.G = i6;
                t72Var.H = i5;
                t72Var.I = i7;
                t72Var.L = 3;
                objG = y01Var2.g(g82Var3, t72Var);
                if (objG != obj2) {
                    str20 = str16;
                    i8 = i7;
                    obj = objG;
                    str21 = str18;
                    str22 = str15;
                    str23 = str19;
                    str24 = str14;
                    c72 c72Var3 = (c72) obj;
                    i7 = i8;
                    str27 = str21;
                    num9 = num7;
                    str26 = str20;
                    num10 = num8;
                    str28 = str22;
                    str29 = str23;
                    str25 = str24;
                    b72Var = c72Var3;
                    if (i7 != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    w4g w4gVar6 = new w4g(str26, str25, str29, str28, num10, true, str27, new Integer(i6), new Integer(i5), num9);
                    t72Var.v = null;
                    t72Var.w = null;
                    t72Var.x = null;
                    t72Var.y = null;
                    t72Var.z = null;
                    t72Var.A = null;
                    t72Var.B = null;
                    t72Var.C = null;
                    t72Var.D = null;
                    t72Var.E = null;
                    t72Var.F = null;
                    t72Var.G = i6;
                    t72Var.H = i5;
                    t72Var.I = i7;
                    t72Var.L = 4;
                    objH2 = h(b72Var, z, wv0Var2, w4gVar6, t72Var);
                    if (objH2 != obj2) {
                        return objH2;
                    }
                }
            }
        }
        return obj2;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0113  */
    /* JADX WARN: Code duplicated, block: B:39:0x0123  */
    /* JADX WARN: Code duplicated, block: B:40:0x012a  */
    /* JADX WARN: Code duplicated, block: B:42:0x014d  */
    /* JADX WARN: Code duplicated, block: B:45:0x0161  */
    /* JADX WARN: Code duplicated, block: B:46:0x0164  */
    /* JADX WARN: Code duplicated, block: B:50:0x01a6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object e(la3 la3Var, Integer num, Integer num2, String str, String str2, String str3, String str4, String str5) {
        u72 u72Var;
        wv0 wv0Var;
        y01 y01Var;
        String str6;
        String str7;
        String str8;
        String str9;
        Integer num3;
        String str10;
        wv0 wv0Var2;
        y01 y01Var2;
        Integer num4;
        y01 y01Var3;
        Object objH;
        Integer num5;
        wv0 wv0Var3;
        boolean zBooleanValue;
        int i;
        Integer num6;
        wv0 wv0Var4;
        int i2;
        Integer num7;
        String str11;
        String str12;
        String str13;
        String str14;
        c72 b72Var;
        boolean z;
        Object objH2;
        if (la3Var instanceof u72) {
            u72Var = (u72) la3Var;
            int i3 = u72Var.H;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                u72Var.H = i3 - Integer.MIN_VALUE;
            } else {
                u72Var = new u72(this, la3Var);
            }
        } else {
            u72Var = new u72(this, la3Var);
        }
        Object objG = u72Var.F;
        int i4 = u72Var.H;
        Object obj = jc3.q;
        if (i4 != 0) {
            if (i4 == 1) {
                y01Var3 = u72Var.C;
                wv0Var = u72Var.B;
                str8 = u72Var.A;
                num3 = u72Var.z;
                str6 = u72Var.y;
                str9 = u72Var.x;
                str7 = u72Var.w;
                str10 = u72Var.v;
                d26.N(objG);
            } else {
                if (i4 == 2) {
                    num5 = u72Var.D;
                    y01Var2 = u72Var.C;
                    wv0Var3 = u72Var.B;
                    String str15 = u72Var.A;
                    Integer num8 = u72Var.z;
                    String str16 = u72Var.y;
                    String str17 = u72Var.x;
                    String str18 = u72Var.w;
                    String str19 = u72Var.v;
                    d26.N(objG);
                    str10 = str19;
                    str8 = str15;
                    num3 = num8;
                    str6 = str16;
                    str9 = str17;
                    str7 = str18;
                    zBooleanValue = ((Boolean) objG).booleanValue();
                    i = !zBooleanValue ? 1 : 0;
                    if (zBooleanValue) {
                        vh9 vh9Var = wh9.Companion;
                        g82 g82Var = new g82(num5, num3, str10, str8);
                        u72Var.v = str10;
                        u72Var.w = str7;
                        u72Var.x = str9;
                        u72Var.y = str6;
                        u72Var.z = num3;
                        u72Var.A = null;
                        u72Var.B = wv0Var3;
                        u72Var.C = null;
                        u72Var.D = num5;
                        u72Var.E = i;
                        u72Var.H = 3;
                        objG = y01Var2.g(g82Var, u72Var);
                        if (objG != obj) {
                            num6 = num5;
                            wv0Var4 = wv0Var3;
                            i2 = i;
                            num7 = num3;
                            str11 = str6;
                            str12 = str9;
                            str13 = str7;
                            str14 = str10;
                        }
                    } else {
                        b72Var = new b72(7, null, null, null);
                        if (i != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        w4g w4gVar = new w4g(num3, num5, str10, str7, str9, str6);
                        u72Var.v = null;
                        u72Var.w = null;
                        u72Var.x = null;
                        u72Var.y = null;
                        u72Var.z = null;
                        u72Var.A = null;
                        u72Var.B = null;
                        u72Var.C = null;
                        u72Var.D = null;
                        u72Var.E = i;
                        u72Var.H = 4;
                        objH2 = h(b72Var, z, wv0Var3, w4gVar, u72Var);
                        if (objH2 != obj) {
                            return objH2;
                        }
                    }
                    return obj;
                }
                if (i4 != 3) {
                    if (i4 == 4) {
                        d26.N(objG);
                        return objG;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i2 = u72Var.E;
                num6 = u72Var.D;
                wv0Var4 = u72Var.B;
                num7 = u72Var.z;
                str11 = u72Var.y;
                str12 = u72Var.x;
                str13 = u72Var.w;
                str14 = u72Var.v;
                d26.N(objG);
            }
            b72Var = (c72) objG;
            i = i2;
            num5 = num6;
            str10 = str14;
            str7 = str13;
            str9 = str12;
            str6 = str11;
            num3 = num7;
            wv0Var3 = wv0Var4;
            if (i != 0) {
                z = true;
            } else {
                z = false;
            }
            w4g w4gVar2 = new w4g(num3, num5, str10, str7, str9, str6);
            u72Var.v = null;
            u72Var.w = null;
            u72Var.x = null;
            u72Var.y = null;
            u72Var.z = null;
            u72Var.A = null;
            u72Var.B = null;
            u72Var.C = null;
            u72Var.D = null;
            u72Var.E = i;
            u72Var.H = 4;
            objH2 = h(b72Var, z, wv0Var3, w4gVar2, u72Var);
            if (objH2 != obj) {
                return obj;
            }
            return objH2;
        }
        d26.N(objG);
        Map map = this.b;
        wv0Var = this.a;
        et5 et5Var = (et5) map.get(wv0Var);
        if (et5Var == null || (y01Var = (y01) et5Var.b()) == null) {
            return new m82(new xd9("No orchestrator for " + wv0Var));
        }
        if (num2 == null) {
            u72Var.v = str;
            u72Var.w = str2;
            u72Var.x = str3;
            str6 = str4;
            u72Var.y = str6;
            u72Var.z = num;
            u72Var.A = str5;
            u72Var.B = wv0Var;
            u72Var.C = y01Var;
            u72Var.H = 1;
            Object objE = this.g.e(str, u72Var);
            if (objE != obj) {
                y01Var3 = y01Var;
                objG = objE;
                str10 = str;
                str7 = str2;
                str8 = str5;
                str9 = str3;
                num3 = num;
            }
        } else {
            str6 = str4;
            str7 = str2;
            str8 = str5;
            str9 = str3;
            num3 = num;
            str10 = str;
            wv0Var2 = wv0Var;
            y01Var2 = y01Var;
            num4 = num2;
            u72Var.v = str10;
            u72Var.w = str7;
            u72Var.x = str9;
            u72Var.y = str6;
            u72Var.z = num3;
            u72Var.A = str8;
            u72Var.B = wv0Var2;
            u72Var.C = y01Var2;
            u72Var.D = num4;
            u72Var.H = 2;
            objH = y01Var2.h(u72Var);
            if (objH != obj) {
                wv0 wv0Var5 = wv0Var2;
                num5 = num4;
                objG = objH;
                wv0Var3 = wv0Var5;
                zBooleanValue = ((Boolean) objG).booleanValue();
                i = !zBooleanValue ? 1 : 0;
                if (zBooleanValue) {
                    b72Var = new b72(7, null, null, null);
                    if (i != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    w4g w4gVar3 = new w4g(num3, num5, str10, str7, str9, str6);
                    u72Var.v = null;
                    u72Var.w = null;
                    u72Var.x = null;
                    u72Var.y = null;
                    u72Var.z = null;
                    u72Var.A = null;
                    u72Var.B = null;
                    u72Var.C = null;
                    u72Var.D = null;
                    u72Var.E = i;
                    u72Var.H = 4;
                    objH2 = h(b72Var, z, wv0Var3, w4gVar3, u72Var);
                    if (objH2 != obj) {
                        return objH2;
                    }
                } else {
                    vh9 vh9Var2 = wh9.Companion;
                    g82 g82Var2 = new g82(num5, num3, str10, str8);
                    u72Var.v = str10;
                    u72Var.w = str7;
                    u72Var.x = str9;
                    u72Var.y = str6;
                    u72Var.z = num3;
                    u72Var.A = null;
                    u72Var.B = wv0Var3;
                    u72Var.C = null;
                    u72Var.D = num5;
                    u72Var.E = i;
                    u72Var.H = 3;
                    objG = y01Var2.g(g82Var2, u72Var);
                    if (objG != obj) {
                        num6 = num5;
                        wv0Var4 = wv0Var3;
                        i2 = i;
                        num7 = num3;
                        str11 = str6;
                        str12 = str9;
                        str13 = str7;
                        str14 = str10;
                        b72Var = (c72) objG;
                        i = i2;
                        num5 = num6;
                        str10 = str14;
                        str7 = str13;
                        str9 = str12;
                        str6 = str11;
                        num3 = num7;
                        wv0Var3 = wv0Var4;
                        if (i != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        w4g w4gVar4 = new w4g(num3, num5, str10, str7, str9, str6);
                        u72Var.v = null;
                        u72Var.w = null;
                        u72Var.x = null;
                        u72Var.y = null;
                        u72Var.z = null;
                        u72Var.A = null;
                        u72Var.B = null;
                        u72Var.C = null;
                        u72Var.D = null;
                        u72Var.E = i;
                        u72Var.H = 4;
                        objH2 = h(b72Var, z, wv0Var3, w4gVar4, u72Var);
                        if (objH2 != obj) {
                            return objH2;
                        }
                    }
                }
            }
        }
        return obj;
        n0a n0aVar = (n0a) objG;
        if (n0aVar != null) {
            num4 = n0aVar.c;
            wv0 wv0Var6 = wv0Var;
            y01Var2 = y01Var3;
            wv0Var2 = wv0Var6;
        } else {
            wv0 wv0Var7 = wv0Var;
            y01Var2 = y01Var3;
            wv0Var2 = wv0Var7;
            num4 = null;
        }
        u72Var.v = str10;
        u72Var.w = str7;
        u72Var.x = str9;
        u72Var.y = str6;
        u72Var.z = num3;
        u72Var.A = str8;
        u72Var.B = wv0Var2;
        u72Var.C = y01Var2;
        u72Var.D = num4;
        u72Var.H = 2;
        objH = y01Var2.h(u72Var);
        if (objH != obj) {
            wv0 wv0Var8 = wv0Var2;
            num5 = num4;
            objG = objH;
            wv0Var3 = wv0Var8;
            zBooleanValue = ((Boolean) objG).booleanValue();
            i = !zBooleanValue ? 1 : 0;
            if (zBooleanValue) {
                b72Var = new b72(7, null, null, null);
                if (i != 0) {
                    z = true;
                } else {
                    z = false;
                }
                w4g w4gVar5 = new w4g(num3, num5, str10, str7, str9, str6);
                u72Var.v = null;
                u72Var.w = null;
                u72Var.x = null;
                u72Var.y = null;
                u72Var.z = null;
                u72Var.A = null;
                u72Var.B = null;
                u72Var.C = null;
                u72Var.D = null;
                u72Var.E = i;
                u72Var.H = 4;
                objH2 = h(b72Var, z, wv0Var3, w4gVar5, u72Var);
                if (objH2 != obj) {
                    return objH2;
                }
            } else {
                vh9 vh9Var3 = wh9.Companion;
                g82 g82Var3 = new g82(num5, num3, str10, str8);
                u72Var.v = str10;
                u72Var.w = str7;
                u72Var.x = str9;
                u72Var.y = str6;
                u72Var.z = num3;
                u72Var.A = null;
                u72Var.B = wv0Var3;
                u72Var.C = null;
                u72Var.D = num5;
                u72Var.E = i;
                u72Var.H = 3;
                objG = y01Var2.g(g82Var3, u72Var);
                if (objG != obj) {
                    num6 = num5;
                    wv0Var4 = wv0Var3;
                    i2 = i;
                    num7 = num3;
                    str11 = str6;
                    str12 = str9;
                    str13 = str7;
                    str14 = str10;
                    b72Var = (c72) objG;
                    i = i2;
                    num5 = num6;
                    str10 = str14;
                    str7 = str13;
                    str9 = str12;
                    str6 = str11;
                    num3 = num7;
                    wv0Var3 = wv0Var4;
                    if (i != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    w4g w4gVar6 = new w4g(num3, num5, str10, str7, str9, str6);
                    u72Var.v = null;
                    u72Var.w = null;
                    u72Var.x = null;
                    u72Var.y = null;
                    u72Var.z = null;
                    u72Var.A = null;
                    u72Var.B = null;
                    u72Var.C = null;
                    u72Var.D = null;
                    u72Var.E = i;
                    u72Var.H = 4;
                    objH2 = h(b72Var, z, wv0Var3, w4gVar6, u72Var);
                    if (objH2 != obj) {
                        return objH2;
                    }
                }
            }
        }
        return obj;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    public final Object f(wv0 wv0Var, ze zeVar, Integer num, la3 la3Var) {
        v72 v72Var;
        String str;
        String str2;
        wv0 wv0Var2 = wv0Var;
        if (la3Var instanceof v72) {
            v72Var = (v72) la3Var;
            int i = v72Var.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                v72Var.z = i - Integer.MIN_VALUE;
            } else {
                v72Var = new v72(this, la3Var);
            }
        } else {
            v72Var = new v72(this, la3Var);
        }
        Object objB = v72Var.x;
        int i2 = v72Var.z;
        woi woiVar = woi.a;
        if (i2 == 0) {
            d26.N(objB);
            if (zeVar != null) {
                String str3 = zeVar.b;
                boolean zI = e77.i(zeVar.c, "episode");
                str = (!zI || (str2 = zeVar.j) == null) ? str3 : str2;
                vtg vtgVar = new vtg(rmg.d0, zI ? wh9.w : wh9.t, str, zeVar.k, zeVar.l, num != null ? String.valueOf(num.intValue()) : null, null, null, null, 0L, null, null, null, null, false, 262017);
                v72Var.v = wv0Var2;
                v72Var.w = str;
                v72Var.z = 1;
                objB = this.d.b(wv0Var2, vtgVar, v72Var);
                jc3 jc3Var = jc3.q;
                if (objB == jc3Var) {
                    return jc3Var;
                }
            }
            return woiVar;
        }
        if (i2 != 1) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        String str4 = v72Var.w;
        wv0 wv0Var3 = v72Var.v;
        d26.N(objB);
        str = str4;
        wv0Var2 = wv0Var3;
        if (!((Boolean) objB).booleanValue()) {
            leg.X0(this.i.a, null, "scrobbleStop retry dropped for " + wv0Var2 + " (not authed) — backendId=" + str, false);
            try {
                vc7 vc7Var = ef8.b;
                gjb.a.a(new IllegalStateException("scrobbleStop retry dropped on auth lapse: backend=" + wv0Var2));
            } catch (Throwable unused) {
            }
        }
        return woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(la3 la3Var) {
        w72 w72Var;
        et5 et5Var;
        y01 y01Var;
        if (la3Var instanceof w72) {
            w72Var = (w72) la3Var;
            int i = w72Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                w72Var.x = i - Integer.MIN_VALUE;
            } else {
                w72Var = new w72(this, la3Var);
            }
        } else {
            w72Var = new w72(this, la3Var);
        }
        Object objA = w72Var.v;
        int i2 = w72Var.x;
        if (i2 == 0) {
            d26.N(objA);
            Set set = gw0.b;
            gw0 gw0Var = this.e;
            wv0 wv0Var = this.a;
            if (gw0Var.b(wv0Var, ty1.H0, null) && (et5Var = (et5) this.b.get(wv0Var)) != null && (y01Var = (y01) et5Var.b()) != null) {
                w72Var.x = 1;
                objA = y01Var.a(w72Var);
                jc3 jc3Var = jc3.q;
                if (objA == jc3Var) {
                    return jc3Var;
                }
            }
            return e7j.a;
        }
        if (i2 != 1) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(objA);
        g7j g7jVar = (g7j) objA;
        if (g7jVar != null) {
            return g7jVar;
        }
        return e7j.a;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:45:0x0129  */
    /* JADX WARN: Code duplicated, block: B:61:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00e4, code lost:
    
        if (n(r3, r11, r4, r13, r5, r6) == r10) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(defpackage.c72 r22, boolean r23, defpackage.wv0 r24, defpackage.w4g r25, defpackage.la3 r26) {
        /*
            Method dump skipped, instruction units count: 392
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d82.h(c72, boolean, wv0, w4g, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0094  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0057, code lost:
    
        if (r8 != r6) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0088, code lost:
    
        if (r8 == r6) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object i(defpackage.la3 r8, java.lang.String r9, java.lang.String r10, boolean r11) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r8 instanceof defpackage.y72
            if (r0 == 0) goto L13
            r0 = r8
            y72 r0 = (defpackage.y72) r0
            int r1 = r0.A
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.A = r1
            goto L18
        L13:
            y72 r0 = new y72
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.y
            int r1 = r0.A
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            jc3 r6 = defpackage.jc3.q
            if (r1 == 0) goto L42
            if (r1 == r4) goto L3e
            if (r1 == r3) goto L34
            if (r1 != r2) goto L2e
            defpackage.d26.N(r8)     // Catch: java.lang.Throwable -> L96
            goto L8b
        L2e:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r7)
            return r5
        L34:
            boolean r11 = r0.v
            d82 r7 = r0.x
            java.lang.String r9 = r0.w
            defpackage.d26.N(r8)     // Catch: java.lang.Throwable -> L96
            goto L72
        L3e:
            defpackage.d26.N(r8)     // Catch: java.lang.Throwable -> L96
            goto L59
        L42:
            defpackage.d26.N(r8)
            if (r11 == 0) goto L62
            if (r10 == 0) goto L94
            ate r7 = r7.f     // Catch: java.lang.Throwable -> L96
            r0.w = r5     // Catch: java.lang.Throwable -> L96
            r0.x = r5     // Catch: java.lang.Throwable -> L96
            r0.v = r11     // Catch: java.lang.Throwable -> L96
            r0.A = r4     // Catch: java.lang.Throwable -> L96
            java.lang.Object r8 = r7.k(r10, r0)     // Catch: java.lang.Throwable -> L96
            if (r8 == r6) goto L8a
        L59:
            cze r8 = (defpackage.cze) r8     // Catch: java.lang.Throwable -> L96
            if (r8 == 0) goto L94
            java.lang.Integer r7 = r8.u()     // Catch: java.lang.Throwable -> L96
            goto L9d
        L62:
            mv9 r8 = r7.g     // Catch: java.lang.Throwable -> L96
            r0.w = r9     // Catch: java.lang.Throwable -> L96
            r0.x = r7     // Catch: java.lang.Throwable -> L96
            r0.v = r11     // Catch: java.lang.Throwable -> L96
            r0.A = r3     // Catch: java.lang.Throwable -> L96
            java.lang.Object r8 = r8.e(r9, r0)     // Catch: java.lang.Throwable -> L96
            if (r8 == r6) goto L8a
        L72:
            n0a r8 = (defpackage.n0a) r8     // Catch: java.lang.Throwable -> L96
            if (r8 == 0) goto L7a
            java.lang.Integer r8 = r8.o     // Catch: java.lang.Throwable -> L96
            if (r8 != 0) goto L9c
        L7a:
            ate r7 = r7.f     // Catch: java.lang.Throwable -> L96
            r0.w = r5     // Catch: java.lang.Throwable -> L96
            r0.x = r5     // Catch: java.lang.Throwable -> L96
            r0.v = r11     // Catch: java.lang.Throwable -> L96
            r0.A = r2     // Catch: java.lang.Throwable -> L96
            java.lang.Object r8 = r7.k(r9, r0)     // Catch: java.lang.Throwable -> L96
            if (r8 != r6) goto L8b
        L8a:
            return r6
        L8b:
            cze r8 = (defpackage.cze) r8     // Catch: java.lang.Throwable -> L96
            if (r8 == 0) goto L94
            java.lang.Integer r7 = r8.u()     // Catch: java.lang.Throwable -> L96
            goto L9d
        L94:
            r7 = r5
            goto L9d
        L96:
            r7 = move-exception
            acd r8 = new acd
            r8.<init>(r7)
        L9c:
            r7 = r8
        L9d:
            java.lang.Throwable r8 = defpackage.dcd.a(r7)
            if (r8 == 0) goto La8
            boolean r7 = r8 instanceof java.util.concurrent.CancellationException
            if (r7 != 0) goto Lb4
            r7 = r5
        La8:
            java.lang.Integer r7 = (java.lang.Integer) r7
            if (r7 == 0) goto Lb3
            int r8 = r7.intValue()
            if (r8 <= 0) goto Lb3
            r5 = r7
        Lb3:
            return r5
        Lb4:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d82.i(la3, java.lang.String, java.lang.String, boolean):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(ze zeVar, la3 la3Var) throws Throwable {
        z72 z72Var;
        Long l;
        long j;
        Object acdVar;
        if (la3Var instanceof z72) {
            z72Var = (z72) la3Var;
            int i = z72Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                z72Var.y = i - Integer.MIN_VALUE;
            } else {
                z72Var = new z72(this, la3Var);
            }
        } else {
            z72Var = new z72(this, la3Var);
        }
        Object objV = z72Var.w;
        int i2 = z72Var.y;
        if (i2 == 0) {
            d26.N(objV);
            if (zeVar.a == wv0.u && (l = zeVar.o) != null) {
                long jLongValue = l.longValue();
                try {
                    v2j v2jVar = this.h;
                    z72Var.v = jLongValue;
                    z72Var.y = 1;
                    objV = v2jVar.v(jLongValue, zeVar, z72Var);
                    jc3 jc3Var = jc3.q;
                    if (objV == jc3Var) {
                        return jc3Var;
                    }
                    j = jLongValue;
                } catch (Throwable th) {
                    th = th;
                    j = jLongValue;
                    acdVar = new acd(th);
                }
            }
            return woi.a;
        }
        if (i2 != 1) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        j = z72Var.v;
        try {
            d26.N(objV);
        } catch (Throwable th2) {
            th = th2;
            acdVar = new acd(th);
        }
        acdVar = (Boolean) objV;
        acdVar.getClass();
        if (!(acdVar instanceof acd)) {
        }
        Throwable thA = dcd.a(acdVar);
        if (thA != null) {
            if (thA instanceof CancellationException) {
                throw thA;
            }
            this.i.b(b3.l(j, "Failed to remove mirrored check-in play ", ": ", thA.getMessage()));
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0086  */
    /* JADX WARN: Code duplicated, block: B:45:0x0088  */
    /* JADX WARN: Code duplicated, block: B:48:0x008d  */
    /* JADX WARN: Code duplicated, block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0058, code lost:
    
        if (r7 != r1) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x006d, code lost:
    
        if (r7 == r1) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.io.Serializable k(defpackage.ze r6, defpackage.la3 r7) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r7 instanceof defpackage.a82
            if (r0 == 0) goto L13
            r0 = r7
            a82 r0 = (defpackage.a82) r0
            int r1 = r0.x
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.x = r1
            goto L18
        L13:
            a82 r0 = new a82
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.v
            int r1 = r0.x
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L33
            if (r1 == r3) goto L2f
            if (r1 != r2) goto L29
            defpackage.d26.N(r7)     // Catch: java.lang.Throwable -> L79
            goto L70
        L29:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r5)
            return r4
        L2f:
            defpackage.d26.N(r7)     // Catch: java.lang.Throwable -> L79
            goto L5a
        L33:
            defpackage.d26.N(r7)
            java.lang.Integer r7 = r6.m
            if (r7 == 0) goto L44
            int r5 = r7.intValue()
            java.lang.Integer r6 = new java.lang.Integer
            r6.<init>(r5)
            return r6
        L44:
            boolean r7 = r6.b()     // Catch: java.lang.Throwable -> L79
            jc3 r1 = defpackage.jc3.q
            if (r7 == 0) goto L63
            java.lang.String r6 = r6.j     // Catch: java.lang.Throwable -> L79
            if (r6 == 0) goto L77
            ate r5 = r5.f     // Catch: java.lang.Throwable -> L79
            r0.x = r3     // Catch: java.lang.Throwable -> L79
            java.lang.Object r7 = r5.k(r6, r0)     // Catch: java.lang.Throwable -> L79
            if (r7 == r1) goto L6f
        L5a:
            cze r7 = (defpackage.cze) r7     // Catch: java.lang.Throwable -> L79
            if (r7 == 0) goto L77
            java.lang.Integer r5 = r7.z()     // Catch: java.lang.Throwable -> L79
            goto L80
        L63:
            mv9 r5 = r5.g     // Catch: java.lang.Throwable -> L79
            java.lang.String r6 = r6.b     // Catch: java.lang.Throwable -> L79
            r0.x = r2     // Catch: java.lang.Throwable -> L79
            java.lang.Object r7 = r5.e(r6, r0)     // Catch: java.lang.Throwable -> L79
            if (r7 != r1) goto L70
        L6f:
            return r1
        L70:
            n0a r7 = (defpackage.n0a) r7     // Catch: java.lang.Throwable -> L79
            if (r7 == 0) goto L77
            java.lang.Integer r5 = r7.c     // Catch: java.lang.Throwable -> L79
            goto L80
        L77:
            r5 = r4
            goto L80
        L79:
            r5 = move-exception
            acd r6 = new acd
            r6.<init>(r5)
            r5 = r6
        L80:
            java.lang.Throwable r6 = defpackage.dcd.a(r5)
            if (r6 != 0) goto L88
            r4 = r5
            goto L8c
        L88:
            boolean r5 = r6 instanceof java.util.concurrent.CancellationException
            if (r5 != 0) goto L8d
        L8c:
            return r4
        L8d:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d82.k(ze, la3):java.io.Serializable");
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0139  */
    /* JADX WARN: Code duplicated, block: B:33:0x0141  */
    /* JADX WARN: Code duplicated, block: B:34:0x0148  */
    /* JADX WARN: Code duplicated, block: B:36:0x014c  */
    /* JADX WARN: Code duplicated, block: B:38:0x0154  */
    /* JADX WARN: Code duplicated, block: B:40:0x015b  */
    /* JADX WARN: Code duplicated, block: B:43:0x0162  */
    /* JADX WARN: Code duplicated, block: B:45:0x0167  */
    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x019b, code lost:
    
        if (r40.c.d(r21, r6) == r11) goto L48;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object l(defpackage.wv0 r41, java.lang.String r42, java.lang.String r43, java.lang.String r44, java.lang.String r45, java.lang.Integer r46, boolean r47, java.lang.String r48, java.lang.Integer r49, java.lang.Integer r50, java.lang.Integer r51, java.lang.String r52, java.lang.String r53, java.lang.Long r54, defpackage.y62 r55, defpackage.la3 r56) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 417
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d82.l(wv0, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, boolean, java.lang.String, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.String, java.lang.String, java.lang.Long, y62, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0066  */
    /* JADX WARN: Code duplicated, block: B:29:0x0069 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x006b  */
    /* JADX WARN: Code duplicated, block: B:31:0x006e  */
    /* JADX WARN: Code duplicated, block: B:34:0x0073  */
    /* JADX WARN: Code duplicated, block: B:36:0x007d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object m(ze zeVar, la3 la3Var) {
        c82 c82Var;
        boolean z;
        y62 y62Var;
        if (la3Var instanceof c82) {
            c82Var = (c82) la3Var;
            int i = c82Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                c82Var.y = i - Integer.MIN_VALUE;
            } else {
                c82Var = new c82(this, la3Var);
            }
        } else {
            c82Var = new c82(this, la3Var);
        }
        Object objF = c82Var.w;
        int i2 = c82Var.y;
        o72 o72Var = this.c;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(objF);
            c82Var.v = zeVar;
            c82Var.y = 1;
            objF = o72Var.f(c82Var);
            if (objF != jc3Var) {
            }
            return jc3Var;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                d26.N(objF);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        zeVar = c82Var.v;
        d26.N(objF);
        ze zeVar2 = (ze) objF;
        if (zeVar2 == null) {
            if (z) {
                if (zeVar2 != null) {
                    y62Var = zeVar2.n;
                } else {
                    y62Var = null;
                }
                if (y62Var == y62.t) {
                    c82Var.v = null;
                    c82Var.y = 2;
                    if (o72Var.d(zeVar, c82Var) == jc3Var) {
                        return jc3Var;
                    }
                }
            } else {
                c82Var.v = null;
                c82Var.y = 2;
                if (o72Var.d(zeVar, c82Var) == jc3Var) {
                    return jc3Var;
                }
            }
        } else if (zeVar2.a == zeVar.a) {
            z = e77.i(zeVar2.c, zeVar.c) && e77.i(zeVar2.b, zeVar.b);
            if (z) {
                c82Var.v = null;
                c82Var.y = 2;
                if (o72Var.d(zeVar, c82Var) == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (zeVar2 != null) {
                    y62Var = zeVar2.n;
                } else {
                    y62Var = null;
                }
                if (y62Var == y62.t) {
                    c82Var.v = null;
                    c82Var.y = 2;
                    if (o72Var.d(zeVar, c82Var) == jc3Var) {
                        return jc3Var;
                    }
                }
            }
        }
        return woiVar;
    }

    public final Object n(b7j b7jVar, String str, String str2, y62 y62Var, Long l, la3 la3Var) {
        Long l2;
        zwh zwhVarC;
        String strB;
        String strD;
        yyh yyhVar;
        yyh yyhVar2;
        bzh bzhVar;
        bzh bzhVar2;
        bzh bzhVar3;
        Object objD;
        String strB2;
        String str3;
        bzh bzhVar4;
        bzh bzhVar5;
        Long l3;
        gu3 gu3Var = gu3.a;
        Long lK = gu3.K(b7jVar.g());
        long jLongValue = lK != null ? lK.longValue() : gu3.A();
        Long lK2 = gu3.K(b7jVar.d());
        long jLongValue2 = lK2 != null ? lK2.longValue() : 3600000 + jLongValue;
        ze zeVar = (ze) this.j.q.getValue();
        Integer numH = b7jVar.h();
        ze zeVar2 = null;
        String strY = numH != null ? ul8.Y(numH.intValue()) : null;
        y62 y62Var2 = y62.q;
        boolean z = zeVar != null && zeVar.a == wv0.u && zeVar.n == y62Var2 && (strY == null || e77.i(zeVar.b, strY));
        y62 y62Var3 = z ? y62Var2 : y62Var;
        if (l == null) {
            l2 = (zeVar == null || (l3 = zeVar.o) == null || !z) ? null : l3;
        } else {
            l2 = l;
        }
        if (b7jVar.j()) {
            l1i l1iVarE = b7jVar.e();
            if (l1iVarE != null) {
                yyh yyhVar3 = l1iVarE.c;
                String strA = null;
                wv0 wv0Var = wv0.u;
                String strValueOf = String.valueOf(yyhVar3.a);
                String str4 = l1iVarE.a;
                if (str == null) {
                    l1i l1iVarE2 = b7jVar.e();
                    strB2 = (l1iVarE2 == null || (bzhVar5 = l1iVarE2.u) == null) ? null : bzhVar5.b();
                } else {
                    strB2 = str;
                }
                if (str2 == null) {
                    l1i l1iVarE3 = b7jVar.e();
                    if (l1iVarE3 != null && (bzhVar4 = l1iVarE3.u) != null) {
                        strA = bzhVar4.a();
                    }
                    str3 = strA;
                } else {
                    str3 = str2;
                }
                zeVar2 = new ze(wv0Var, strValueOf, "movie", str4, strB2, str3, jLongValue, jLongValue2, l1iVarE.f, null, null, null, yyhVar3.d, y62Var3, l2, b7jVar.a(), 3584);
            }
        } else if (!b7jVar.i() || (zwhVarC = b7jVar.c()) == null) {
            zeVar2 = null;
        } else {
            int i = zwhVarC.b;
            int i2 = zwhVarC.a;
            wv0 wv0Var2 = wv0.u;
            String strValueOf2 = String.valueOf(zwhVarC.f.a);
            String strX = zwhVarC.d;
            if (strX == null) {
                strX = lt4.x(i2, i);
            }
            if (str == null) {
                hai haiVarF = b7jVar.f();
                strB = (haiVarF == null || (bzhVar3 = haiVarF.u) == null) ? null : bzhVar3.b();
            } else {
                strB = str;
            }
            if (str2 == null) {
                zwh zwhVarC2 = b7jVar.c();
                strD = (zwhVarC2 == null || (bzhVar2 = zwhVarC2.r) == null) ? null : bzhVar2.d();
                if (strD == null) {
                    hai haiVarF2 = b7jVar.f();
                    strD = (haiVarF2 == null || (bzhVar = haiVarF2.u) == null) ? null : bzhVar.a();
                }
            } else {
                strD = str2;
            }
            Integer num = zwhVarC.h;
            hai haiVarF3 = b7jVar.f();
            String strValueOf3 = (haiVarF3 == null || (yyhVar2 = haiVarF3.c) == null) ? null : String.valueOf(yyhVar2.a);
            Integer num2 = new Integer(i2);
            Integer num3 = new Integer(i);
            hai haiVarF4 = b7jVar.f();
            zeVar2 = new ze(wv0Var2, strValueOf2, "episode", strX, strB, strD, jLongValue, jLongValue2, num, strValueOf3, num2, num3, (haiVarF4 == null || (yyhVar = haiVarF4.c) == null) ? null : yyhVar.d, y62Var3, l2, b7jVar.a());
        }
        return (zeVar2 == null || (objD = this.c.d(zeVar2, la3Var)) != jc3.q) ? woi.a : objD;
    }
}
