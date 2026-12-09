package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class w44 {
    public final wv0 a;
    public final mv9 b;
    public final wu4 c;
    public final ate d;
    public final ew5 e;
    public final yg3 f;
    public final stb g;
    public final w1j h;
    public final gw0 i;
    public final ac3 j;
    public final v4a k;
    public volatile k3b l;
    public final v4a m;
    public volatile k3b n;

    public w44(wv0 wv0Var, mv9 mv9Var, wu4 wu4Var, ate ateVar, ew5 ew5Var, yg3 yg3Var, stb stbVar, w1j w1jVar, gw0 gw0Var, ac3 ac3Var) {
        wv0Var.getClass();
        mv9Var.getClass();
        wu4Var.getClass();
        ateVar.getClass();
        ew5Var.getClass();
        yg3Var.getClass();
        stbVar.getClass();
        w1jVar.getClass();
        gw0Var.getClass();
        ac3Var.getClass();
        this.a = wv0Var;
        this.b = mv9Var;
        this.c = wu4Var;
        this.d = ateVar;
        this.e = ew5Var;
        this.f = yg3Var;
        this.g = stbVar;
        this.h = w1jVar;
        this.i = gw0Var;
        this.j = ac3Var;
        this.k = new v4a();
        this.m = new v4a();
    }

    public static String a(int i, int i2, String str, String str2) {
        StringBuilder sb = new StringBuilder();
        if (str != null) {
            sb.append(str);
            sb.append(" - ");
        }
        if (str2 == null) {
            str2 = lt4.x(i, i2);
        }
        sb.append(str2);
        return sb.toString();
    }

    public static Object e(w44 w44Var, y9h y9hVar, int i, la3 la3Var) {
        return i53.T(w44Var.j, new n44(w44Var, y9hVar, i, null, (byte) 0), la3Var);
    }

    public static Object f(w44 w44Var, y9h y9hVar, int i, la3 la3Var) {
        return i53.T(w44Var.j, new n44(w44Var, y9hVar, i, null, (byte) 1), la3Var);
    }

    public static Object i(w44 w44Var, y9h y9hVar, int i, xs9 xs9Var, ojg ojgVar) {
        return i53.T(w44Var.j, new r44(w44Var, y9hVar, xs9Var, i, null, (byte) 0), ojgVar);
    }

    public static Object j(w44 w44Var, y9h y9hVar, int i, xs9 xs9Var, ojg ojgVar) {
        return i53.T(w44Var.j, new r44(w44Var, y9hVar, xs9Var, i, null, (byte) 1), ojgVar);
    }

    public static Object k(w44 w44Var, y9h y9hVar, int i, xs9 xs9Var, ojg ojgVar) {
        return i53.T(w44Var.j, new r44(w44Var, y9hVar, xs9Var, i, null, (byte) 2), ojgVar);
    }

    public static k3b l(y9h y9hVar) {
        if (y9hVar instanceof v9h) {
            return new k3b(null, null);
        }
        if (!(y9hVar instanceof w9h)) {
            if (!(y9hVar instanceof x9h)) {
                qp3.c();
                return null;
            }
            of5 of5Var = vah.b;
            vah vahVarO = bf3.o();
            int i = ((x9h) y9hVar).a;
            return new k3b(rn3.t(new ea8(i, 1, 1), vahVarO).toString(), rn3.t(new ea8(i + 1, 1, 1), vahVarO).toString());
        }
        of5 of5Var2 = vah.b;
        vah vahVarO2 = bf3.o();
        w9h w9hVar = (w9h) y9hVar;
        int i2 = w9hVar.a;
        int i3 = w9hVar.b;
        egk egkVar = new egk(i2, i3);
        int iLengthOfMonth = egkVar.lengthOfMonth();
        if (1 <= iLengthOfMonth) {
            iLengthOfMonth = 1;
        }
        String string = rn3.t(new ea8(i2, i3, iLengthOfMonth), vahVarO2).toString();
        egk egkVarA = egkVar.a(1);
        int i4 = egkVarA.q;
        int i5 = egkVarA.t;
        int iLengthOfMonth2 = egkVarA.lengthOfMonth();
        return new k3b(string, rn3.t(new ea8(i4, i5, 1 > iLengthOfMonth2 ? iLengthOfMonth2 : 1), vahVarO2).toString());
    }

    public static gf5 m(ff5 ff5Var) {
        String str;
        String str2 = ff5Var.b;
        String str3 = ff5Var.c;
        boolean zI = e77.i(str2, "movie");
        String string = ff5Var.e;
        if (!zI) {
            if (string == null) {
                Integer num = ff5Var.i;
                int iIntValue = num != null ? num.intValue() : 0;
                Integer num2 = ff5Var.j;
                string = lt4.x(iIntValue, num2 != null ? num2.intValue() : 0);
            }
            StringBuilder sb = new StringBuilder();
            String str4 = ff5Var.h;
            if (str4 != null) {
                sb.append(str4);
                sb.append(" - ");
            }
            sb.append(string);
            string = sb.toString();
        } else if (string == null) {
            string = "";
        }
        return new gf5((zI || (str = ff5Var.f) == null) ? str3 : str, string, ff5Var.l, ff5Var.m, ff5Var.k, zI, zI ? ff5Var.d : ff5Var.g, o7g.j0(ff5Var.o, ff5Var.n));
    }

    /* JADX WARN: Code duplicated, block: B:37:0x009e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(int i, la3 la3Var) throws Throwable {
        g44 g44Var;
        v4a v4aVar;
        v4a v4aVar2;
        v4a v4aVar3;
        List list;
        if (la3Var instanceof g44) {
            g44Var = (g44) la3Var;
            int i2 = g44Var.z;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                g44Var.z = i2 - Integer.MIN_VALUE;
            } else {
                g44Var = new g44(this, la3Var);
            }
        } else {
            g44Var = new g44(this, la3Var);
        }
        Object objT = g44Var.x;
        jc3 jc3Var = jc3.q;
        int i3 = g44Var.z;
        byte b = 0;
        ja3 ja3Var = null;
        try {
            if (i3 == 0) {
                d26.N(objT);
                v4aVar = this.k;
                g44Var.w = v4aVar;
                g44Var.v = i;
                g44Var.z = 1;
                if (v4aVar.c(g44Var) != jc3Var) {
                }
                return jc3Var;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    i = g44Var.v;
                    v4aVar2 = g44Var.w;
                    try {
                        d26.N(objT);
                        this.l = new k3b(new Integer(i), (List) objT);
                        list = (List) objT;
                        v4aVar = v4aVar2;
                        v4aVar.g(null);
                        return list;
                    } catch (Throwable th) {
                        th = th;
                        v4aVar2.g(null);
                        throw th;
                    }
                }
                i = g44Var.v;
                v4aVar3 = g44Var.w;
                try {
                    d26.N(objT);
                    ay3 ay3Var = xc4.a;
                    h44 h44Var = new h44((List) objT, ja3Var, b);
                    g44Var.w = v4aVar3;
                    g44Var.v = i;
                    g44Var.z = 3;
                    objT = i53.T(ay3Var, h44Var, g44Var);
                    if (objT != jc3Var) {
                        v4aVar2 = v4aVar3;
                        this.l = new k3b(new Integer(i), (List) objT);
                        list = (List) objT;
                        v4aVar = v4aVar2;
                        v4aVar.g(null);
                        return list;
                    }
                    return jc3Var;
                } catch (Throwable th2) {
                    th = th2;
                    v4aVar2 = v4aVar3;
                    v4aVar2.g(null);
                    throw th;
                }
            }
            i = g44Var.v;
            v4a v4aVar4 = g44Var.w;
            d26.N(objT);
            v4aVar = v4aVar4;
            k3b k3bVar = this.l;
            if (k3bVar != null) {
                if (((Number) k3bVar.q).intValue() != i) {
                    k3bVar = null;
                }
                if (k3bVar != null) {
                    list = (List) k3bVar.t;
                }
                v4aVar.g(null);
                return list;
            }
            ac3 ac3Var = this.j;
            i44 i44Var = new i44(this, i, ja3Var, b);
            g44Var.w = v4aVar;
            g44Var.v = i;
            g44Var.z = 2;
            Object objT2 = i53.T(ac3Var, i44Var, g44Var);
            if (objT2 != jc3Var) {
                v4aVar3 = v4aVar;
                objT = objT2;
                ay3 ay3Var2 = xc4.a;
                h44 h44Var2 = new h44((List) objT, ja3Var, b);
                g44Var.w = v4aVar3;
                g44Var.v = i;
                g44Var.z = 3;
                objT = i53.T(ay3Var2, h44Var2, g44Var);
                if (objT != jc3Var) {
                    v4aVar2 = v4aVar3;
                    this.l = new k3b(new Integer(i), (List) objT);
                    list = (List) objT;
                    v4aVar = v4aVar2;
                    v4aVar.g(null);
                    return list;
                }
            }
            return jc3Var;
        } catch (Throwable th3) {
            th = th3;
            v4aVar2 = v4aVar;
            v4aVar2.g(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object c(y9h y9hVar, int i, ea8 ea8Var, zd9 zd9Var, la3 la3Var) throws Throwable {
        j44 j44Var;
        ea8 ea8Var2;
        y9h y9hVar2;
        zd9 zd9Var2;
        int i2;
        if (la3Var instanceof j44) {
            j44Var = (j44) la3Var;
            int i3 = j44Var.B;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                j44Var.B = i3 - Integer.MIN_VALUE;
            } else {
                j44Var = new j44(this, la3Var);
            }
        } else {
            j44Var = new j44(this, la3Var);
        }
        Object obj = j44Var.z;
        int i4 = j44Var.B;
        Object obj2 = jc3.q;
        if (i4 == 0) {
            d26.N(obj);
            j44Var.v = y9hVar;
            ea8Var2 = ea8Var;
            j44Var.w = ea8Var2;
            j44Var.x = zd9Var;
            j44Var.y = i;
            j44Var.B = 1;
            Object objB = b(i, j44Var);
            if (objB != obj2) {
                y9hVar2 = y9hVar;
                zd9Var2 = zd9Var;
                obj = objB;
                i2 = i;
            }
        }
        if (i4 != 1) {
            if (i4 == 2) {
                d26.N(obj);
                return obj;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        i2 = j44Var.y;
        zd9 zd9Var3 = j44Var.x;
        ea8Var2 = j44Var.w;
        y9h y9hVar3 = j44Var.v;
        d26.N(obj);
        zd9Var2 = zd9Var3;
        y9hVar2 = y9hVar3;
        ea8 ea8Var3 = ea8Var2;
        ay3 ay3Var = xc4.a;
        xh xhVar = new xh((List) obj, zd9Var2, y9hVar2, ea8Var3, null, (byte) 5);
        j44Var.v = null;
        j44Var.w = null;
        j44Var.x = null;
        j44Var.y = i2;
        j44Var.B = 2;
        Object objT = i53.T(ay3Var, xhVar, j44Var);
        return objT == obj2 ? obj2 : objT;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0082  */
    /* JADX WARN: Code duplicated, block: B:34:0x0084 A[Catch: all -> 0x00a0, TryCatch #0 {all -> 0x00a0, blocks: (B:13:0x002b, B:31:0x007c, B:35:0x008e, B:34:0x0084), top: B:45:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(int i, la3 la3Var) throws Throwable {
        m44 m44Var;
        v4a v4aVar;
        v4a v4aVar2;
        Integer num;
        y25 y25Var;
        int i2;
        Integer num2;
        if (la3Var instanceof m44) {
            m44Var = (m44) la3Var;
            int i3 = m44Var.z;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                m44Var.z = i3 - Integer.MIN_VALUE;
            } else {
                m44Var = new m44(this, la3Var);
            }
        } else {
            m44Var = new m44(this, la3Var);
        }
        Object obj = m44Var.x;
        jc3 jc3Var = jc3.q;
        int i4 = m44Var.z;
        byte b = 1;
        ja3 ja3Var = null;
        try {
            if (i4 == 0) {
                d26.N(obj);
                v4aVar = this.m;
                m44Var.w = v4aVar;
                m44Var.v = i;
                m44Var.z = 1;
                if (v4aVar.c(m44Var) != jc3Var) {
                }
                return jc3Var;
            }
            if (i4 != 1) {
                if (i4 != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i = m44Var.v;
                v4aVar2 = m44Var.w;
                try {
                    d26.N(obj);
                    y25Var = (y25) obj;
                    i2 = y25Var.a;
                    if (i2 == 0) {
                        num2 = null;
                    } else {
                        num2 = new Integer((y25Var.b * 100) / i2);
                    }
                    this.n = new k3b(new Integer(i), num2);
                    v4aVar = v4aVar2;
                    num = num2;
                    v4aVar.g(null);
                    return num;
                } catch (Throwable th) {
                    th = th;
                    v4aVar2.g(null);
                    throw th;
                }
            }
            i = m44Var.v;
            v4a v4aVar3 = m44Var.w;
            d26.N(obj);
            v4aVar = v4aVar3;
            k3b k3bVar = this.n;
            if (k3bVar != null) {
                if (((Number) k3bVar.q).intValue() != i) {
                    k3bVar = null;
                }
                if (k3bVar != null) {
                    num = (Integer) k3bVar.t;
                }
                v4aVar.g(null);
                return num;
            }
            ac3 ac3Var = this.j;
            i44 i44Var = new i44(this, i, ja3Var, b);
            m44Var.w = v4aVar;
            m44Var.v = i;
            m44Var.z = 2;
            Object objT = i53.T(ac3Var, i44Var, m44Var);
            if (objT != jc3Var) {
                v4aVar2 = v4aVar;
                obj = objT;
                y25Var = (y25) obj;
                i2 = y25Var.a;
                if (i2 == 0) {
                    num2 = null;
                } else {
                    num2 = new Integer((y25Var.b * 100) / i2);
                }
                this.n = new k3b(new Integer(i), num2);
                v4aVar = v4aVar2;
                num = num2;
                v4aVar.g(null);
                return num;
            }
            return jc3Var;
        } catch (Throwable th2) {
            th = th2;
            v4aVar2 = v4aVar;
            v4aVar2.g(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x009e  */
    /* JADX WARN: Code duplicated, block: B:29:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:31:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:34:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:42:0x00de  */
    /* JADX WARN: Code duplicated, block: B:44:0x0100 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x0102  */
    /* JADX WARN: Code duplicated, block: B:46:0x0105  */
    /* JADX WARN: Code duplicated, block: B:49:0x0116  */
    /* JADX WARN: Code duplicated, block: B:50:0x011f  */
    /* JADX WARN: Code duplicated, block: B:52:0x0125  */
    /* JADX WARN: Code duplicated, block: B:53:0x012f  */
    /* JADX WARN: Code duplicated, block: B:56:0x013e  */
    /* JADX WARN: Code duplicated, block: B:58:0x0160  */
    /* JADX WARN: Code duplicated, block: B:60:0x0164 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x0166  */
    /* JADX WARN: Code duplicated, block: B:62:0x0169  */
    /* JADX WARN: Code duplicated, block: B:65:0x017a  */
    /* JADX WARN: Code duplicated, block: B:66:0x0183  */
    /* JADX WARN: Code duplicated, block: B:68:0x0189  */
    /* JADX WARN: Code duplicated, block: B:69:0x0193  */
    /* JADX WARN: Code duplicated, block: B:72:0x01a0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [ja3] */
    /* JADX WARN: Type inference failed for: r12v3 */
    public final Object g(int i, la3 la3Var, String str, String str2) {
        o44 o44Var;
        int i2;
        String str3;
        String str4;
        ju9 ju9Var;
        int i3;
        vt4 vt4Var;
        gse gseVar;
        Object objM0;
        vt4 vt4Var2;
        ju9 ju9Var2;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        Integer num;
        String str12;
        String str13;
        String str14;
        String str15;
        Integer num2;
        if (la3Var instanceof o44) {
            o44Var = (o44) la3Var;
            int i4 = o44Var.C;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                o44Var.C = i4 - Integer.MIN_VALUE;
            } else {
                o44Var = new o44(this, la3Var);
            }
        } else {
            o44Var = new o44(this, la3Var);
        }
        Object objM1 = o44Var.A;
        int i5 = o44Var.C;
        byte b = 1;
        Integer num3 = 0;
        Integer num4 = null;
        jc3 jc3Var = jc3.q;
        if (i5 == 0) {
            d26.N(objM1);
            o44Var.v = str;
            o44Var.w = str2;
            o44Var.z = i;
            o44Var.C = 1;
            objM1 = leg.M0(o44Var, new xu9(str, str2, i, num3, (byte) 3), this.b.a, true, false);
            if (objM1 != jc3Var) {
                i2 = i;
                str3 = str;
                str4 = str2;
            }
            return jc3Var;
        }
        if (i5 == 1) {
            int i6 = o44Var.z;
            String str16 = o44Var.w;
            str3 = o44Var.v;
            d26.N(objM1);
            i2 = i6;
            str4 = str16;
        } else {
            if (i5 == 2) {
                i3 = o44Var.z;
                ju9Var = o44Var.x;
                d26.N(objM1);
                vt4Var = (vt4) objM1;
                if (vt4Var != null) {
                    String str17 = vt4Var.a;
                    o44Var.v = null;
                    o44Var.w = null;
                    o44Var.x = ju9Var;
                    o44Var.y = vt4Var;
                    o44Var.z = i3;
                    o44Var.C = 3;
                    objM0 = leg.M0(o44Var, new sse(str17, num3, b), this.d.a, true, false);
                    if (objM0 != jc3Var) {
                        objM1 = objM0;
                        vt4Var2 = vt4Var;
                        ju9Var2 = ju9Var;
                    }
                    return jc3Var;
                }
                gseVar = null;
                if (ju9Var != null) {
                    str5 = ju9Var.f;
                } else {
                    str5 = null;
                }
                if (vt4Var != null) {
                    str6 = vt4Var.e;
                } else {
                    str6 = null;
                }
                if (str5 == null) {
                    str7 = str6;
                    if (str7 == null) {
                        return null;
                    }
                    if (gseVar != null) {
                        str8 = gseVar.c;
                    } else {
                        str8 = null;
                    }
                    String strA = a(vt4Var.b, vt4Var.c, str8, vt4Var.d);
                    String str18 = vt4Var.a;
                    if (gseVar != null) {
                        str9 = gseVar.d;
                        str10 = gseVar.e;
                    } else {
                        str9 = null;
                        str10 = null;
                    }
                    if (gseVar != null) {
                        Integer num5 = gseVar.b;
                        str11 = gseVar.g;
                        num = num5;
                        num3 = gseVar.h;
                    } else {
                        str11 = null;
                        num = null;
                    }
                    return new gf5(str18, strA, str9, str10, str7, false, num, o7g.j0(num3, str11));
                }
                if (str6 == null) {
                    return new gf5(ju9Var.a, ju9Var.c, ju9Var.d, ju9Var.e, str5, true, ju9Var.b, o7g.j0(ju9Var.i, ju9Var.h));
                }
                if (str5.compareTo(str6) <= 0) {
                    return new gf5(ju9Var.a, ju9Var.c, ju9Var.d, ju9Var.e, str5, true, ju9Var.b, o7g.j0(ju9Var.i, ju9Var.h));
                }
                if (gseVar != null) {
                    str12 = gseVar.c;
                } else {
                    str12 = null;
                }
                String strA2 = a(vt4Var.b, vt4Var.c, str12, vt4Var.d);
                String str19 = vt4Var.a;
                if (gseVar != null) {
                    str13 = gseVar.d;
                    str14 = gseVar.e;
                } else {
                    str13 = null;
                    str14 = null;
                }
                if (gseVar != null) {
                    Integer num6 = gseVar.b;
                    str15 = gseVar.g;
                    num2 = num6;
                    num4 = gseVar.h;
                } else {
                    str15 = null;
                    num2 = null;
                }
                return new gf5(str19, strA2, str13, str14, str6, false, num2, o7g.j0(num4, str15));
            }
            if (i5 != 3) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            vt4Var2 = o44Var.y;
            ju9Var2 = o44Var.x;
            d26.N(objM1);
        }
        gse gseVar2 = (gse) objM1;
        vt4Var = vt4Var2;
        gseVar = gseVar2;
        ju9Var = ju9Var2;
        if (ju9Var != null) {
            str5 = ju9Var.f;
        } else {
            str5 = null;
        }
        if (vt4Var != null) {
            str6 = vt4Var.e;
        } else {
            str6 = null;
        }
        if (str5 == null) {
            str7 = str6;
            if (str7 == null) {
                return null;
            }
            if (gseVar != null) {
                str8 = gseVar.c;
            } else {
                str8 = null;
            }
            String strA3 = a(vt4Var.b, vt4Var.c, str8, vt4Var.d);
            String str110 = vt4Var.a;
            if (gseVar != null) {
                str9 = gseVar.d;
                str10 = gseVar.e;
            } else {
                str9 = null;
                str10 = null;
            }
            if (gseVar != null) {
                Integer num7 = gseVar.b;
                str11 = gseVar.g;
                num = num7;
                num3 = gseVar.h;
            } else {
                str11 = null;
                num = null;
            }
            return new gf5(str110, strA3, str9, str10, str7, false, num, o7g.j0(num3, str11));
        }
        if (str6 == null) {
            return new gf5(ju9Var.a, ju9Var.c, ju9Var.d, ju9Var.e, str5, true, ju9Var.b, o7g.j0(ju9Var.i, ju9Var.h));
        }
        if (str5.compareTo(str6) <= 0) {
            return new gf5(ju9Var.a, ju9Var.c, ju9Var.d, ju9Var.e, str5, true, ju9Var.b, o7g.j0(ju9Var.i, ju9Var.h));
        }
        if (gseVar != null) {
            str12 = gseVar.c;
        } else {
            str12 = null;
        }
        String strA4 = a(vt4Var.b, vt4Var.c, str12, vt4Var.d);
        String str111 = vt4Var.a;
        if (gseVar != null) {
            str13 = gseVar.d;
            str14 = gseVar.e;
        } else {
            str13 = null;
            str14 = null;
        }
        if (gseVar != null) {
            Integer num8 = gseVar.b;
            str15 = gseVar.g;
            num2 = num8;
            num4 = gseVar.h;
        } else {
            str15 = null;
            num2 = null;
        }
        return new gf5(str111, strA4, str13, str14, str6, false, num2, o7g.j0(num4, str15));
        ju9 ju9Var3 = (ju9) objM1;
        o44Var.v = null;
        o44Var.w = null;
        o44Var.x = ju9Var3;
        o44Var.z = i2;
        o44Var.C = 2;
        Object objM2 = leg.M0(o44Var, new b7(str3, str4, i2, (ja3) num3, (byte) 12), this.c.a, true, false);
        if (objM2 != jc3Var) {
            ju9Var = ju9Var3;
            objM1 = objM2;
            i3 = i2;
            vt4Var = (vt4) objM1;
            if (vt4Var != null) {
                String str112 = vt4Var.a;
                o44Var.v = null;
                o44Var.w = null;
                o44Var.x = ju9Var;
                o44Var.y = vt4Var;
                o44Var.z = i3;
                o44Var.C = 3;
                objM0 = leg.M0(o44Var, new sse(str112, num3, b), this.d.a, true, false);
                if (objM0 != jc3Var) {
                    objM1 = objM0;
                    vt4Var2 = vt4Var;
                    ju9Var2 = ju9Var;
                    gse gseVar3 = (gse) objM1;
                    vt4Var = vt4Var2;
                    gseVar = gseVar3;
                    ju9Var = ju9Var2;
                }
            } else {
                gseVar = null;
            }
            if (ju9Var != null) {
                str5 = ju9Var.f;
            } else {
                str5 = null;
            }
            if (vt4Var != null) {
                str6 = vt4Var.e;
            } else {
                str6 = null;
            }
            if (str5 == null) {
                str7 = str6;
                if (str7 == null) {
                    return null;
                }
                if (gseVar != null) {
                    str8 = gseVar.c;
                } else {
                    str8 = null;
                }
                String strA5 = a(vt4Var.b, vt4Var.c, str8, vt4Var.d);
                String str113 = vt4Var.a;
                if (gseVar != null) {
                    str9 = gseVar.d;
                    str10 = gseVar.e;
                } else {
                    str9 = null;
                    str10 = null;
                }
                if (gseVar != null) {
                    Integer num9 = gseVar.b;
                    str11 = gseVar.g;
                    num = num9;
                    num3 = gseVar.h;
                } else {
                    str11 = null;
                    num = null;
                }
                return new gf5(str113, strA5, str9, str10, str7, false, num, o7g.j0(num3, str11));
            }
            if (str6 == null) {
                return new gf5(ju9Var.a, ju9Var.c, ju9Var.d, ju9Var.e, str5, true, ju9Var.b, o7g.j0(ju9Var.i, ju9Var.h));
            }
            if (str5.compareTo(str6) <= 0) {
                return new gf5(ju9Var.a, ju9Var.c, ju9Var.d, ju9Var.e, str5, true, ju9Var.b, o7g.j0(ju9Var.i, ju9Var.h));
            }
            if (gseVar != null) {
                str12 = gseVar.c;
            } else {
                str12 = null;
            }
            String strA6 = a(vt4Var.b, vt4Var.c, str12, vt4Var.d);
            String str114 = vt4Var.a;
            if (gseVar != null) {
                str13 = gseVar.d;
                str14 = gseVar.e;
            } else {
                str13 = null;
                str14 = null;
            }
            if (gseVar != null) {
                Integer num10 = gseVar.b;
                str15 = gseVar.g;
                num2 = num10;
                num4 = gseVar.h;
            } else {
                str15 = null;
                num2 = null;
            }
            return new gf5(str114, strA6, str13, str14, str6, false, num2, o7g.j0(num4, str15));
        }
        return jc3Var;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x009e  */
    /* JADX WARN: Code duplicated, block: B:29:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:31:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:34:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:42:0x00de  */
    /* JADX WARN: Code duplicated, block: B:44:0x0100 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x0102  */
    /* JADX WARN: Code duplicated, block: B:46:0x0105  */
    /* JADX WARN: Code duplicated, block: B:49:0x0116  */
    /* JADX WARN: Code duplicated, block: B:50:0x011f  */
    /* JADX WARN: Code duplicated, block: B:52:0x0125  */
    /* JADX WARN: Code duplicated, block: B:53:0x012f  */
    /* JADX WARN: Code duplicated, block: B:56:0x013e  */
    /* JADX WARN: Code duplicated, block: B:58:0x0160  */
    /* JADX WARN: Code duplicated, block: B:60:0x0164 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x0166  */
    /* JADX WARN: Code duplicated, block: B:62:0x0169  */
    /* JADX WARN: Code duplicated, block: B:65:0x017a  */
    /* JADX WARN: Code duplicated, block: B:66:0x0183  */
    /* JADX WARN: Code duplicated, block: B:68:0x0189  */
    /* JADX WARN: Code duplicated, block: B:69:0x0193  */
    /* JADX WARN: Code duplicated, block: B:72:0x01a0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [ja3] */
    /* JADX WARN: Type inference failed for: r12v3 */
    public final Object h(int i, la3 la3Var, String str, String str2) {
        q44 q44Var;
        int i2;
        String str3;
        String str4;
        ju9 ju9Var;
        int i3;
        vt4 vt4Var;
        gse gseVar;
        Object objM0;
        vt4 vt4Var2;
        ju9 ju9Var2;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        Integer num;
        String str12;
        String str13;
        String str14;
        String str15;
        Integer num2;
        if (la3Var instanceof q44) {
            q44Var = (q44) la3Var;
            int i4 = q44Var.C;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                q44Var.C = i4 - Integer.MIN_VALUE;
            } else {
                q44Var = new q44(this, la3Var);
            }
        } else {
            q44Var = new q44(this, la3Var);
        }
        Object objM1 = q44Var.A;
        int i5 = q44Var.C;
        byte b = 1;
        Integer num3 = 0;
        Integer num4 = null;
        jc3 jc3Var = jc3.q;
        if (i5 == 0) {
            d26.N(objM1);
            q44Var.v = str;
            q44Var.w = str2;
            q44Var.z = i;
            q44Var.C = 1;
            objM1 = leg.M0(q44Var, new xu9(str, str2, i, num3, (byte) 6), this.b.a, true, false);
            if (objM1 != jc3Var) {
                i2 = i;
                str3 = str;
                str4 = str2;
            }
            return jc3Var;
        }
        if (i5 == 1) {
            int i6 = q44Var.z;
            String str16 = q44Var.w;
            str3 = q44Var.v;
            d26.N(objM1);
            i2 = i6;
            str4 = str16;
        } else {
            if (i5 == 2) {
                i3 = q44Var.z;
                ju9Var = q44Var.x;
                d26.N(objM1);
                vt4Var = (vt4) objM1;
                if (vt4Var != null) {
                    String str17 = vt4Var.a;
                    q44Var.v = null;
                    q44Var.w = null;
                    q44Var.x = ju9Var;
                    q44Var.y = vt4Var;
                    q44Var.z = i3;
                    q44Var.C = 3;
                    objM0 = leg.M0(q44Var, new sse(str17, num3, b), this.d.a, true, false);
                    if (objM0 != jc3Var) {
                        objM1 = objM0;
                        vt4Var2 = vt4Var;
                        ju9Var2 = ju9Var;
                    }
                    return jc3Var;
                }
                gseVar = null;
                if (ju9Var != null) {
                    str5 = ju9Var.f;
                } else {
                    str5 = null;
                }
                if (vt4Var != null) {
                    str6 = vt4Var.e;
                } else {
                    str6 = null;
                }
                if (str5 == null) {
                    str7 = str6;
                    if (str7 == null) {
                        return null;
                    }
                    if (gseVar != null) {
                        str8 = gseVar.c;
                    } else {
                        str8 = null;
                    }
                    String strA = a(vt4Var.b, vt4Var.c, str8, vt4Var.d);
                    String str18 = vt4Var.a;
                    if (gseVar != null) {
                        str9 = gseVar.d;
                        str10 = gseVar.e;
                    } else {
                        str9 = null;
                        str10 = null;
                    }
                    if (gseVar != null) {
                        Integer num5 = gseVar.b;
                        str11 = gseVar.g;
                        num = num5;
                        num3 = gseVar.h;
                    } else {
                        str11 = null;
                        num = null;
                    }
                    return new gf5(str18, strA, str9, str10, str7, false, num, o7g.j0(num3, str11));
                }
                if (str6 == null) {
                    return new gf5(ju9Var.a, ju9Var.c, ju9Var.d, ju9Var.e, str5, true, ju9Var.b, o7g.j0(ju9Var.i, ju9Var.h));
                }
                if (str5.compareTo(str6) >= 0) {
                    return new gf5(ju9Var.a, ju9Var.c, ju9Var.d, ju9Var.e, str5, true, ju9Var.b, o7g.j0(ju9Var.i, ju9Var.h));
                }
                if (gseVar != null) {
                    str12 = gseVar.c;
                } else {
                    str12 = null;
                }
                String strA2 = a(vt4Var.b, vt4Var.c, str12, vt4Var.d);
                String str19 = vt4Var.a;
                if (gseVar != null) {
                    str13 = gseVar.d;
                    str14 = gseVar.e;
                } else {
                    str13 = null;
                    str14 = null;
                }
                if (gseVar != null) {
                    Integer num6 = gseVar.b;
                    str15 = gseVar.g;
                    num2 = num6;
                    num4 = gseVar.h;
                } else {
                    str15 = null;
                    num2 = null;
                }
                return new gf5(str19, strA2, str13, str14, str6, false, num2, o7g.j0(num4, str15));
            }
            if (i5 != 3) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            vt4Var2 = q44Var.y;
            ju9Var2 = q44Var.x;
            d26.N(objM1);
        }
        gse gseVar2 = (gse) objM1;
        vt4Var = vt4Var2;
        gseVar = gseVar2;
        ju9Var = ju9Var2;
        if (ju9Var != null) {
            str5 = ju9Var.f;
        } else {
            str5 = null;
        }
        if (vt4Var != null) {
            str6 = vt4Var.e;
        } else {
            str6 = null;
        }
        if (str5 == null) {
            str7 = str6;
            if (str7 == null) {
                return null;
            }
            if (gseVar != null) {
                str8 = gseVar.c;
            } else {
                str8 = null;
            }
            String strA3 = a(vt4Var.b, vt4Var.c, str8, vt4Var.d);
            String str110 = vt4Var.a;
            if (gseVar != null) {
                str9 = gseVar.d;
                str10 = gseVar.e;
            } else {
                str9 = null;
                str10 = null;
            }
            if (gseVar != null) {
                Integer num7 = gseVar.b;
                str11 = gseVar.g;
                num = num7;
                num3 = gseVar.h;
            } else {
                str11 = null;
                num = null;
            }
            return new gf5(str110, strA3, str9, str10, str7, false, num, o7g.j0(num3, str11));
        }
        if (str6 == null) {
            return new gf5(ju9Var.a, ju9Var.c, ju9Var.d, ju9Var.e, str5, true, ju9Var.b, o7g.j0(ju9Var.i, ju9Var.h));
        }
        if (str5.compareTo(str6) >= 0) {
            return new gf5(ju9Var.a, ju9Var.c, ju9Var.d, ju9Var.e, str5, true, ju9Var.b, o7g.j0(ju9Var.i, ju9Var.h));
        }
        if (gseVar != null) {
            str12 = gseVar.c;
        } else {
            str12 = null;
        }
        String strA4 = a(vt4Var.b, vt4Var.c, str12, vt4Var.d);
        String str111 = vt4Var.a;
        if (gseVar != null) {
            str13 = gseVar.d;
            str14 = gseVar.e;
        } else {
            str13 = null;
            str14 = null;
        }
        if (gseVar != null) {
            Integer num8 = gseVar.b;
            str15 = gseVar.g;
            num2 = num8;
            num4 = gseVar.h;
        } else {
            str15 = null;
            num2 = null;
        }
        return new gf5(str111, strA4, str13, str14, str6, false, num2, o7g.j0(num4, str15));
        ju9 ju9Var3 = (ju9) objM1;
        q44Var.v = null;
        q44Var.w = null;
        q44Var.x = ju9Var3;
        q44Var.z = i2;
        q44Var.C = 2;
        Object objM2 = leg.M0(q44Var, new b7(str3, str4, i2, (ja3) num3, (byte) 14), this.c.a, true, false);
        if (objM2 != jc3Var) {
            ju9Var = ju9Var3;
            objM1 = objM2;
            i3 = i2;
            vt4Var = (vt4) objM1;
            if (vt4Var != null) {
                String str112 = vt4Var.a;
                q44Var.v = null;
                q44Var.w = null;
                q44Var.x = ju9Var;
                q44Var.y = vt4Var;
                q44Var.z = i3;
                q44Var.C = 3;
                objM0 = leg.M0(q44Var, new sse(str112, num3, b), this.d.a, true, false);
                if (objM0 != jc3Var) {
                    objM1 = objM0;
                    vt4Var2 = vt4Var;
                    ju9Var2 = ju9Var;
                    gse gseVar3 = (gse) objM1;
                    vt4Var = vt4Var2;
                    gseVar = gseVar3;
                    ju9Var = ju9Var2;
                }
            } else {
                gseVar = null;
            }
            if (ju9Var != null) {
                str5 = ju9Var.f;
            } else {
                str5 = null;
            }
            if (vt4Var != null) {
                str6 = vt4Var.e;
            } else {
                str6 = null;
            }
            if (str5 == null) {
                str7 = str6;
                if (str7 == null) {
                    return null;
                }
                if (gseVar != null) {
                    str8 = gseVar.c;
                } else {
                    str8 = null;
                }
                String strA5 = a(vt4Var.b, vt4Var.c, str8, vt4Var.d);
                String str113 = vt4Var.a;
                if (gseVar != null) {
                    str9 = gseVar.d;
                    str10 = gseVar.e;
                } else {
                    str9 = null;
                    str10 = null;
                }
                if (gseVar != null) {
                    Integer num9 = gseVar.b;
                    str11 = gseVar.g;
                    num = num9;
                    num3 = gseVar.h;
                } else {
                    str11 = null;
                    num = null;
                }
                return new gf5(str113, strA5, str9, str10, str7, false, num, o7g.j0(num3, str11));
            }
            if (str6 == null) {
                return new gf5(ju9Var.a, ju9Var.c, ju9Var.d, ju9Var.e, str5, true, ju9Var.b, o7g.j0(ju9Var.i, ju9Var.h));
            }
            if (str5.compareTo(str6) >= 0) {
                return new gf5(ju9Var.a, ju9Var.c, ju9Var.d, ju9Var.e, str5, true, ju9Var.b, o7g.j0(ju9Var.i, ju9Var.h));
            }
            if (gseVar != null) {
                str12 = gseVar.c;
            } else {
                str12 = null;
            }
            String strA6 = a(vt4Var.b, vt4Var.c, str12, vt4Var.d);
            String str114 = vt4Var.a;
            if (gseVar != null) {
                str13 = gseVar.d;
                str14 = gseVar.e;
            } else {
                str13 = null;
                str14 = null;
            }
            if (gseVar != null) {
                Integer num10 = gseVar.b;
                str15 = gseVar.g;
                num2 = num10;
                num4 = gseVar.h;
            } else {
                str15 = null;
                num2 = null;
            }
            return new gf5(str114, strA6, str13, str14, str6, false, num2, o7g.j0(num4, str15));
        }
        return jc3Var;
    }
}
