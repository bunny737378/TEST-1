package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.LocaleList;
import android.view.accessibility.AccessibilityManager;
import android.webkit.MimeTypeMap;
import com.cinopsys.movieshows.R;
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class gk7 {
    public static jw6 a;
    public static jw6 b;
    public static jw6 c;
    public static jw6 d;
    public static jw6 e;

    public static final String A(nv9 nv9Var) {
        nv9Var.getClass();
        return (String) nv9Var.v.get(zs6.z);
    }

    public static final Integer B(nv9 nv9Var) {
        nv9Var.getClass();
        String str = (String) nv9Var.v.get(zs6.v);
        if (str != null) {
            return edg.G0(10, str);
        }
        return null;
    }

    public static final yt6 C(String str) {
        return new yt6(0, wh9.z, dw6.t, 0, (String) null, str, (String) null, 88);
    }

    public static final boolean D(a99 a99Var) {
        String lowerCase;
        Set setF1 = ze0.f1(new String[]{"show", "tv", "series"});
        String str = a99Var.b;
        if (str != null) {
            lowerCase = str.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        } else {
            lowerCase = null;
        }
        return ql2.E0(setF1, lowerCase);
    }

    public static float E(float f, float f2, float f3) {
        return lra.c(f2, f, f3, f);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public static final Object F(l7k l7kVar, s0a s0aVar, String str, boolean z, la3 la3Var) {
        d1a d1aVar;
        String str2;
        String str3;
        boolean z2;
        String str4;
        l7k l7kVar2;
        s0a s0aVar2 = s0aVar;
        if (la3Var instanceof d1a) {
            d1aVar = (d1a) la3Var;
            int i = d1aVar.C;
            if ((i & Integer.MIN_VALUE) != 0) {
                d1aVar.C = i - Integer.MIN_VALUE;
            } else {
                d1aVar = new d1a(la3Var);
            }
        } else {
            d1aVar = new d1a(la3Var);
        }
        d1a d1aVar2 = d1aVar;
        Object objA = d1aVar2.B;
        int i2 = d1aVar2.C;
        if (i2 == 0) {
            d26.N(objA);
            String str5 = s0aVar2.a;
            String str6 = s0aVar2.n;
            if (str6 == null) {
                str6 = s0aVar2.c;
            }
            str2 = str6;
            wh9 wh9Var = wh9.t;
            Integer num = s0aVar2.b;
            String str7 = s0aVar2.o;
            d1aVar2.v = l7kVar;
            d1aVar2.w = s0aVar2;
            d1aVar2.x = str;
            d1aVar2.y = str5;
            d1aVar2.z = str2;
            d1aVar2.A = z;
            d1aVar2.C = 1;
            objA = l7kVar.a(wh9Var, num, str5, str7, l7kVar.i, l7kVar.j, d1aVar2);
            jc3 jc3Var = jc3.q;
            if (objA == jc3Var) {
                return jc3Var;
            }
            str3 = str;
            z2 = z;
            str4 = str5;
            l7kVar2 = l7kVar;
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            boolean z3 = d1aVar2.A;
            str2 = d1aVar2.z;
            String str8 = d1aVar2.y;
            String str9 = d1aVar2.x;
            s0a s0aVar3 = d1aVar2.w;
            l7kVar2 = d1aVar2.v;
            d26.N(objA);
            z2 = z3;
            str4 = str8;
            str3 = str9;
            s0aVar2 = s0aVar3;
        }
        String str10 = str2;
        Bitmap bitmap = (Bitmap) objA;
        String strA = l7kVar2.f.a(s0aVar2.k);
        String str11 = s0aVar2.r;
        String strX1 = str11 != null ? xcg.x1(160, str11) : null;
        wv0 wv0Var = l7kVar2.d;
        String str12 = s0aVar2.a;
        Integer num2 = s0aVar2.b;
        return new b8k(str4, str10, bitmap, str3, strA, strX1, z2, rv3.a("movie", wv0Var, str12, num2 != null ? String.valueOf(num2.intValue()) : null, null, false, 240));
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0056  */
    public static void G(c5d c5dVar) {
        ArrayList arrayList = c5dVar.c;
        if (!arrayList.isEmpty()) {
            int i = 0;
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        if (!(((on4) obj) instanceof yn4)) {
                            if (arrayList.size() != 1) {
                                pn4 pn4Var = new pn4();
                                vl2.x0(pn4Var.c, arrayList);
                                arrayList.clear();
                                arrayList.add(pn4Var);
                            }
                        }
                    }
                }
            }
            int size2 = arrayList.size();
            while (i < size2) {
                Object obj2 = arrayList.get(i);
                i++;
                on4 on4Var = (on4) obj2;
                on4Var.getClass();
                ArrayList arrayList2 = ((yn4) on4Var).c;
                if (arrayList2.size() != 1) {
                    pn4 pn4Var2 = new pn4();
                    vl2.x0(pn4Var2.c, arrayList2);
                    arrayList2.clear();
                    arrayList2.add(pn4Var2);
                }
            }
        } else if (arrayList.size() != 1) {
            pn4 pn4Var3 = new pn4();
            vl2.x0(pn4Var3.c, arrayList);
            arrayList.clear();
            arrayList.add(pn4Var3);
        }
        H(c5dVar);
        M(c5dVar, new c7a((byte) 12));
    }

    public static final void H(bo4 bo4Var) {
        ArrayList arrayList = bo4Var.c;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            on4 on4Var = (on4) obj;
            if (on4Var instanceof bo4) {
                H((bo4) on4Var);
            }
        }
        nb6 nb6Var = (nb6) bo4Var.b().a(av6.G, null);
        u74 u74Var = o74.a;
        if (((nb6Var != null ? nb6Var.a : u74Var) instanceof o74) && !arrayList.isEmpty()) {
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList.get(i3);
                i3++;
                nb6 nb6Var2 = (nb6) ((on4) obj2).b().a(av6.I, null);
                if ((nb6Var2 != null ? nb6Var2.a : null) instanceof f74) {
                    bo4Var.c(bo4Var.b().d(new nb6(f74.a)));
                    break;
                }
            }
        }
        u8k u8kVar = (u8k) bo4Var.b().a(av6.H, null);
        if (u8kVar != null) {
            u74Var = u8kVar.a;
        }
        if (!(u74Var instanceof o74) || arrayList.isEmpty()) {
            return;
        }
        int size3 = arrayList.size();
        while (i < size3) {
            Object obj3 = arrayList.get(i);
            i++;
            u8k u8kVar2 = (u8k) ((on4) obj3).b().a(av6.J, null);
            if ((u8kVar2 != null ? u8kVar2.a : null) instanceof f74) {
                bo4Var.c(a7e.L0(bo4Var.b()));
                return;
            }
        }
    }

    public static final yt6 I(int i) {
        return new yt6(i, wh9.z, dw6.t, 0, (String) null, (String) null, (String) null, 120);
    }

    public static final n58 J(za8 za8Var, Map map) {
        map.getClass();
        if (za8Var.p) {
            return null;
        }
        return (n58) map.get(za8Var.b);
    }

    public static final pz7 K(pb8 pb8Var) {
        pb8Var.getClass();
        return new pz7(pb8Var.d, pb8Var.c, pb8Var.u, pb8Var.e, pb8Var.g, pb8Var.f, null, pb8Var.h, pb8Var.i, pb8Var.j, Long.valueOf(pb8Var.o), pb8Var.n, pb8Var.k, null, pb8Var.q, pb8Var.r, pb8Var.s, pb8Var.t, pb8Var.l, pb8Var.m, pb8Var.v, pb8Var.w, pb8Var.x, 8256);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final yd9 L(Throwable th) {
        th.getClass();
        if ((th instanceof UnknownHostException) || (th instanceof ConnectException)) {
            return td9.a;
        }
        if (th instanceof SocketTimeoutException) {
            return wd9.a;
        }
        if ((th instanceof rq6) && ((rq6) th).a() == 404) {
            return ud9.a;
        }
        if (th instanceof bo6) {
            pbd pbdVar = ((bo6) th).q;
            return new vd9(pbdVar.a, pbdVar.b);
        }
        if (th instanceof co6) {
            co6 co6Var = (co6) th;
            return new vd9(co6Var.q, co6Var.t);
        }
        String message = th.getMessage();
        if (message == null) {
            message = "";
        }
        return new xd9(message);
    }

    public static final void M(bo4 bo4Var, c7a c7aVar) {
        ArrayList arrayList = bo4Var.c;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            int i3 = i + 1;
            if (i < 0) {
                bn1.b0();
                throw null;
            }
            on4 on4Var = (on4) c7aVar.j((on4) obj);
            arrayList.set(i, on4Var);
            if (on4Var instanceof bo4) {
                M((bo4) on4Var, c7aVar);
            }
            i = i3;
        }
    }

    public static final LinkedHashMap N(bo4 bo4Var) {
        ArrayList arrayList = bo4Var.c;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            int i3 = i + 1;
            if (i < 0) {
                bn1.b0();
                throw null;
            }
            on4 on4Var = (on4) obj;
            vx5 vx5VarB = on4Var.b();
            k3b k3bVar = vx5VarB.b(tw.I) ? (k3b) vx5VarB.a(av6.F, new k3b(null, tx5.a)) : new k3b(null, vx5VarB);
            le leVar = (le) k3bVar.q;
            vx5 vx5Var = (vx5) k3bVar.t;
            mc mcVar = leVar != null ? leVar.a : null;
            k3b k3bVar2 = mcVar instanceof rf7 ? new k3b(mcVar, vx5Var) : new k3b(null, vx5Var);
            if (on4Var instanceof bo4) {
                for (Map.Entry entry : N((bo4) on4Var).entrySet()) {
                    String str = (String) entry.getKey();
                    List list = (List) entry.getValue();
                    Object objU = linkedHashMap.get(str);
                    if (objU == null) {
                        objU = cg5.u(str, linkedHashMap);
                    }
                    ((List) objU).addAll(list);
                }
            }
            i = i3;
        }
        return linkedHashMap;
    }

    public static final String O(ku8 ku8Var, skg skgVar) {
        ku8Var.getClass();
        skgVar.getClass();
        switch (skgVar.ordinal()) {
            case 30:
                return ku8Var.b;
            case 31:
                return ku8Var.c;
            case 32:
                return ku8Var.d;
            case 33:
                return ku8Var.e;
            case 34:
                return ku8Var.a;
            case 35:
                return ku8Var.g;
            case 36:
                return ku8Var.h;
            case 37:
                return ku8Var.i;
            case 38:
                return ku8Var.j;
            default:
                return null;
        }
    }

    public static final ila P(ila ilaVar, nla nlaVar) {
        String str = ilaVar.a;
        String str2 = ilaVar.b;
        Map map = ilaVar.c;
        ArrayList arrayList = ilaVar.d;
        ArrayList arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            z0b z0bVar = (z0b) obj;
            hqb hqbVar = z0bVar.d;
            String str3 = hqbVar.t;
            gqb gqbVar = nlaVar != 0 ? new gqb(nlaVar.a, nlaVar.b) : hqbVar.u;
            String str4 = hqbVar.q;
            str4.getClass();
            hqb hqbVar2 = new hqb(str4, str3, gqbVar, hqbVar.v, hqbVar.w, hqbVar.x, hqbVar.y, hqbVar.z);
            arrayList2.add(new z0b(z0bVar.a, z0bVar.b, z0bVar.c.h(hqbVar2), hqbVar2, z0bVar.e));
        }
        return new ila(str, str2, map, arrayList2, ilaVar.e, ilaVar.f);
    }

    public static final void a(qx3 qx3Var, yz yzVar, c4b c4bVar, do7 do7Var, boolean z, uu5 uu5Var, int i) {
        int i2;
        uu5Var.k0(1498475342);
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(qx3Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? uu5Var.g(yzVar) : uu5Var.i(yzVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.g(c4bVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var.g(do7Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= uu5Var.h(z) ? 16384 : 8192;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 9363) != 9362)) {
            e4a e4aVarO = ez1.o(qx3Var.q, uu5Var);
            boolean z2 = (i2 & 7168) == 2048;
            Object objT = uu5Var.T();
            Object obj = a13.a;
            if (z2 || objT == obj) {
                objT = gzf.a(new i52(do7Var, (byte) 8));
                uu5Var.t0(objT);
            }
            d5g d5gVar = (d5g) objT;
            boolean z3 = ((ds7) e77.q((l5g) ((ns7) uu5Var.k(ua8.a)).h().k.getValue(), uu5Var).getValue()).compareTo(ds7.w) >= 0;
            AccessibilityManager accessibilityManager = (AccessibilityManager) ((Context) uu5Var.k(st.b)).getSystemService(AccessibilityManager.class);
            Object objT2 = uu5Var.T();
            if (objT2 == obj) {
                objT2 = tl8.B(Boolean.valueOf(accessibilityManager != null && accessibilityManager.isTouchExplorationEnabled()));
                uu5Var.t0(objT2);
            }
            e4a e4aVar = (e4a) objT2;
            boolean zI = uu5Var.i(accessibilityManager);
            Object objT3 = uu5Var.T();
            if (zI || objT3 == obj) {
                objT3 = new fu6((Object) accessibilityManager, (Object) e4aVar, (byte) 19);
                uu5Var.t0(objT3);
            }
            jn4.c(accessibilityManager, (gt5) objT3, uu5Var);
            boolean z4 = z && !((Boolean) e4aVarO.getValue()).booleanValue() && ((Boolean) d5gVar.getValue()).booleanValue() && z3 && !((Boolean) e4aVar.getValue()).booleanValue();
            Object objT4 = uu5Var.T();
            if (objT4 == obj) {
                objT4 = jn4.B(uu5Var);
                uu5Var.t0(objT4);
            }
            hc3 hc3Var = (hc3) objT4;
            Integer numValueOf = Integer.valueOf(qx3Var.p());
            Boolean boolValueOf = Boolean.valueOf(z4);
            boolean zI2 = ((i2 & 896) == 256) | ((i2 & 14) == 4) | uu5Var.i(yzVar) | uu5Var.h(z4) | uu5Var.i(hc3Var);
            Object objT5 = uu5Var.T();
            if (zI2 || objT5 == obj) {
                objT5 = new sw4(c4bVar, qx3Var, yzVar, z4, hc3Var, null);
                uu5Var.t0(objT5);
            }
            jn4.i(numValueOf, boolValueOf, (ut5) objT5, uu5Var);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new rf1((byte) 2, i, (Object) qx3Var, (Object) yzVar, (Object) c4bVar, (Object) do7Var, z);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x012a  */
    /* JADX WARN: Code duplicated, block: B:102:0x012d  */
    /* JADX WARN: Code duplicated, block: B:103:0x0134  */
    /* JADX WARN: Code duplicated, block: B:106:0x0139  */
    /* JADX WARN: Code duplicated, block: B:107:0x013e  */
    /* JADX WARN: Code duplicated, block: B:110:0x0153 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:111:0x0155  */
    /* JADX WARN: Code duplicated, block: B:114:0x0161  */
    /* JADX WARN: Code duplicated, block: B:117:0x0179  */
    /* JADX WARN: Code duplicated, block: B:119:0x017f  */
    /* JADX WARN: Code duplicated, block: B:125:0x018d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:126:0x018f  */
    /* JADX WARN: Code duplicated, block: B:129:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:132:0x0201  */
    /* JADX WARN: Code duplicated, block: B:134:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0066  */
    /* JADX WARN: Code duplicated, block: B:39:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x0072  */
    /* JADX WARN: Code duplicated, block: B:42:0x0075  */
    /* JADX WARN: Code duplicated, block: B:45:0x007b  */
    /* JADX WARN: Code duplicated, block: B:48:0x0085  */
    /* JADX WARN: Code duplicated, block: B:51:0x008e  */
    /* JADX WARN: Code duplicated, block: B:53:0x0092  */
    /* JADX WARN: Code duplicated, block: B:55:0x0095  */
    /* JADX WARN: Code duplicated, block: B:57:0x009d  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:70:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:79:0x00db  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:94:0x0118 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:95:0x011a  */
    /* JADX WARN: Code duplicated, block: B:96:0x011d  */
    /* JADX WARN: Code duplicated, block: B:99:0x0123  */
    public static final void b(sr9 sr9Var, do7 do7Var, s1b s1bVar, ge0 ge0Var, pg1 pg1Var, vw3 vw3Var, boolean z, vu vuVar, ix3 ix3Var, final gt5 gt5Var, uu5 uu5Var, final int i, final int i2, final int i3) {
        sr9 sr9Var2;
        int i4;
        do7 do7Var2;
        s1b s1bVar2;
        int i5;
        ge0 ge0Var2;
        int i6;
        int i7;
        boolean z2;
        int i8;
        int i9;
        boolean z3;
        final vw3 vw3Var2;
        final vu vuVar2;
        final sr9 sr9Var3;
        final do7 do7Var3;
        final s1b s1bVar3;
        final ge0 ge0Var3;
        final boolean z4;
        final pg1 pg1Var2;
        final ix3 ix3Var2;
        f0d f0dVarW;
        sr9 sr9Var4;
        do7 do7VarA;
        s1b s1bVar4;
        ge0 ge0Var4;
        ev3 ev3VarA;
        boolean zG;
        Object objT;
        vu vuVarB;
        boolean z5;
        Object objT2;
        vw3 vw3Var3;
        do7 do7Var4;
        int i10;
        ix3 ix3Var3;
        sr9 sr9Var5;
        s1b s1bVar5;
        pg1 pg1Var3;
        int i11;
        uu5Var.k0(2015069739);
        int i12 = i3 & 1;
        if (i12 != 0) {
            i4 = i | 6;
            sr9Var2 = sr9Var;
        } else if ((i & 6) == 0) {
            sr9Var2 = sr9Var;
            i4 = (uu5Var.g(sr9Var2) ? 4 : 2) | i;
        } else {
            sr9Var2 = sr9Var;
            i4 = i;
        }
        if ((i & 48) == 0) {
            if ((i3 & 2) == 0) {
                do7Var2 = do7Var;
                int i13 = uu5Var.g(do7Var2) ? 32 : 16;
                i4 |= i13;
            } else {
                do7Var2 = do7Var;
            }
            i4 |= i13;
        } else {
            do7Var2 = do7Var;
        }
        int i14 = i3 & 4;
        if (i14 == 0) {
            if ((i & 384) == 0) {
                s1bVar2 = s1bVar;
                i4 |= uu5Var.g(s1bVar2) ? 256 : 128;
            }
            i5 = i4 | 3072;
            if ((i & 24576) == 0) {
                if ((i3 & 16) == 0) {
                    ge0Var2 = ge0Var;
                    int i15 = uu5Var.g(ge0Var2) ? 16384 : 8192;
                    i5 |= i15;
                } else {
                    ge0Var2 = ge0Var;
                }
                i5 |= i15;
            } else {
                ge0Var2 = ge0Var;
            }
            i6 = 196608 | i5;
            if ((1572864 & i) == 0) {
                i6 = 720896 | i5;
            }
            i7 = i3 & 128;
            if (i7 != 0) {
                if ((12582912 & i) == 0) {
                    z2 = z;
                    if (uu5Var.h(z2)) {
                        i8 = 8388608;
                    } else {
                        i8 = 4194304;
                    }
                    i6 |= i8;
                }
                if ((100663296 & i) == 0) {
                    i6 |= 33554432;
                }
                if ((805306368 & i) == 0) {
                    i6 |= 268435456;
                }
                if ((i2 & 6) == 0) {
                    if (uu5Var.i(gt5Var)) {
                        i11 = 4;
                    } else {
                        i11 = 2;
                    }
                    i9 = i2 | i11;
                } else {
                    i9 = i2;
                }
                if ((i6 & 306783379) == 306783378 || (i9 & 3) != 2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (uu5Var.Y(i6 & 1, z3)) {
                    uu5Var.d0();
                    if ((i & 1) != 0 || uu5Var.D()) {
                        if (i12 != 0) {
                            sr9Var4 = pr9.q;
                        } else {
                            sr9Var4 = sr9Var2;
                        }
                        if ((i3 & 2) != 0) {
                            do7VarA = fo7.a(0, 3, uu5Var);
                            i6 &= -113;
                        } else {
                            do7VarA = do7Var2;
                        }
                        if (i14 != 0) {
                            s1bVar4 = new s1b(0.0f, 0.0f, 0.0f, 0.0f);
                        } else {
                            s1bVar4 = s1bVar2;
                        }
                        if ((i3 & 16) != 0) {
                            ge0Var4 = jn4.c;
                            i6 &= -57345;
                        } else {
                            ge0Var4 = ge0Var2;
                        }
                        pg1 pg1Var4 = xe8.G;
                        ev3VarA = r2g.a(uu5Var);
                        zG = uu5Var.g(ev3VarA);
                        objT = uu5Var.T();
                        Object obj = a13.a;
                        if (zG || objT == obj) {
                            objT = new vw3(ev3VarA);
                            uu5Var.t0(objT);
                        }
                        vw3 vw3Var4 = (vw3) objT;
                        if (i7 != 0) {
                            z2 = true;
                        }
                        vuVarB = dwa.b(uu5Var);
                        int i16 = ((((-238551041) & i6) >> 3) & 14) | 48;
                        z5 = (((i16 & 14) ^ 6) <= 4 && uu5Var.g(do7VarA)) || (i16 & 6) == 4;
                        objT2 = uu5Var.T();
                        if (z5 || objT2 == obj) {
                            objT2 = new ix3(new cc(do7VarA, (byte) 9));
                            uu5Var.t0(objT2);
                        }
                        vw3Var3 = vw3Var4;
                        do7Var4 = do7VarA;
                        i10 = i6 & (-2117599233);
                        ix3Var3 = (ix3) objT2;
                        sr9Var5 = sr9Var4;
                        s1bVar5 = s1bVar4;
                        pg1Var3 = pg1Var4;
                    } else {
                        uu5Var.b0();
                        if ((i3 & 2) != 0) {
                            i6 &= -113;
                        }
                        if ((i3 & 16) != 0) {
                            i6 &= -57345;
                        }
                        vw3Var3 = vw3Var;
                        vuVarB = vuVar;
                        sr9Var5 = sr9Var2;
                        do7Var4 = do7Var2;
                        s1bVar5 = s1bVar2;
                        ge0Var4 = ge0Var2;
                        i10 = i6 & (-2117599233);
                        pg1Var3 = pg1Var;
                        ix3Var3 = ix3Var;
                    }
                    boolean z6 = z2;
                    uu5Var.s();
                    c(sr9Var5, do7Var4, s1bVar5, true, vw3Var3, z6, vuVarB, pg1Var3, ge0Var4, null, null, ix3Var3, gt5Var, uu5Var, (i10 & 14) | 24576 | (i10 & 112) | (i10 & 896) | (i10 & 7168) | ((i10 >> 3) & 3670016) | ((i10 << 12) & 1879048192), ((i9 << 12) & 57344) | ((i10 >> 12) & 14), 6400);
                    vu vuVar3 = vuVarB;
                    vw3Var2 = vw3Var3;
                    ge0Var3 = ge0Var4;
                    vuVar2 = vuVar3;
                    pg1 pg1Var5 = pg1Var3;
                    z4 = z6;
                    pg1Var2 = pg1Var5;
                    s1bVar3 = s1bVar5;
                    ix3Var2 = ix3Var3;
                    do7Var3 = do7Var4;
                    sr9Var3 = sr9Var5;
                } else {
                    uu5Var.b0();
                    vw3Var2 = vw3Var;
                    vuVar2 = vuVar;
                    sr9Var3 = sr9Var2;
                    do7Var3 = do7Var2;
                    s1bVar3 = s1bVar2;
                    ge0Var3 = ge0Var2;
                    z4 = z2;
                    pg1Var2 = pg1Var;
                    ix3Var2 = ix3Var;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: dk7
                        @Override // defpackage.ut5
                        public final Object p(Object obj2, Object obj3) {
                            ((Integer) obj3).getClass();
                            int iK = nal.K(i | 1);
                            int iK2 = nal.K(i2);
                            gk7.b(sr9Var3, do7Var3, s1bVar3, ge0Var3, pg1Var2, vw3Var2, z4, vuVar2, ix3Var2, gt5Var, (uu5) obj2, iK, iK2, i3);
                            return woi.a;
                        }
                    };
                }
            }
            i6 |= 12582912;
            z2 = z;
            if ((100663296 & i) == 0) {
                i6 |= 33554432;
            }
            if ((805306368 & i) == 0) {
                i6 |= 268435456;
            }
            if ((i2 & 6) == 0) {
                if (uu5Var.i(gt5Var)) {
                    i11 = 4;
                } else {
                    i11 = 2;
                }
                i9 = i2 | i11;
            } else {
                i9 = i2;
            }
            if ((i6 & 306783379) == 306783378) {
                z3 = true;
            } else {
                z3 = true;
            }
            if (uu5Var.Y(i6 & 1, z3)) {
                uu5Var.d0();
                if ((i & 1) != 0) {
                    if (i12 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if ((i3 & 2) != 0) {
                        do7VarA = fo7.a(0, 3, uu5Var);
                        i6 &= -113;
                    } else {
                        do7VarA = do7Var2;
                    }
                    if (i14 != 0) {
                        s1bVar4 = new s1b(0.0f, 0.0f, 0.0f, 0.0f);
                    } else {
                        s1bVar4 = s1bVar2;
                    }
                    if ((i3 & 16) != 0) {
                        ge0Var4 = jn4.c;
                        i6 &= -57345;
                    } else {
                        ge0Var4 = ge0Var2;
                    }
                    pg1 pg1Var6 = xe8.G;
                    ev3VarA = r2g.a(uu5Var);
                    zG = uu5Var.g(ev3VarA);
                    objT = uu5Var.T();
                    Object obj2 = a13.a;
                    if (zG) {
                        objT = new vw3(ev3VarA);
                        uu5Var.t0(objT);
                    } else {
                        objT = new vw3(ev3VarA);
                        uu5Var.t0(objT);
                    }
                    vw3 vw3Var5 = (vw3) objT;
                    if (i7 != 0) {
                        z2 = true;
                    }
                    vuVarB = dwa.b(uu5Var);
                    int i17 = ((((-238551041) & i6) >> 3) & 14) | 48;
                    if (((i17 & 14) ^ 6) <= 4) {
                    }
                    objT2 = uu5Var.T();
                    if (z5) {
                        objT2 = new ix3(new cc(do7VarA, (byte) 9));
                        uu5Var.t0(objT2);
                    } else {
                        objT2 = new ix3(new cc(do7VarA, (byte) 9));
                        uu5Var.t0(objT2);
                    }
                    vw3Var3 = vw3Var5;
                    do7Var4 = do7VarA;
                    i10 = i6 & (-2117599233);
                    ix3Var3 = (ix3) objT2;
                    sr9Var5 = sr9Var4;
                    s1bVar5 = s1bVar4;
                    pg1Var3 = pg1Var6;
                } else {
                    if (i12 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if ((i3 & 2) != 0) {
                        do7VarA = fo7.a(0, 3, uu5Var);
                        i6 &= -113;
                    } else {
                        do7VarA = do7Var2;
                    }
                    if (i14 != 0) {
                        s1bVar4 = new s1b(0.0f, 0.0f, 0.0f, 0.0f);
                    } else {
                        s1bVar4 = s1bVar2;
                    }
                    if ((i3 & 16) != 0) {
                        ge0Var4 = jn4.c;
                        i6 &= -57345;
                    } else {
                        ge0Var4 = ge0Var2;
                    }
                    pg1 pg1Var7 = xe8.G;
                    ev3VarA = r2g.a(uu5Var);
                    zG = uu5Var.g(ev3VarA);
                    objT = uu5Var.T();
                    Object obj3 = a13.a;
                    if (zG) {
                        objT = new vw3(ev3VarA);
                        uu5Var.t0(objT);
                    } else {
                        objT = new vw3(ev3VarA);
                        uu5Var.t0(objT);
                    }
                    vw3 vw3Var6 = (vw3) objT;
                    if (i7 != 0) {
                        z2 = true;
                    }
                    vuVarB = dwa.b(uu5Var);
                    int i18 = ((((-238551041) & i6) >> 3) & 14) | 48;
                    if (((i18 & 14) ^ 6) <= 4) {
                    }
                    objT2 = uu5Var.T();
                    if (z5) {
                        objT2 = new ix3(new cc(do7VarA, (byte) 9));
                        uu5Var.t0(objT2);
                    } else {
                        objT2 = new ix3(new cc(do7VarA, (byte) 9));
                        uu5Var.t0(objT2);
                    }
                    vw3Var3 = vw3Var6;
                    do7Var4 = do7VarA;
                    i10 = i6 & (-2117599233);
                    ix3Var3 = (ix3) objT2;
                    sr9Var5 = sr9Var4;
                    s1bVar5 = s1bVar4;
                    pg1Var3 = pg1Var7;
                }
                boolean z7 = z2;
                uu5Var.s();
                c(sr9Var5, do7Var4, s1bVar5, true, vw3Var3, z7, vuVarB, pg1Var3, ge0Var4, null, null, ix3Var3, gt5Var, uu5Var, (i10 & 14) | 24576 | (i10 & 112) | (i10 & 896) | (i10 & 7168) | ((i10 >> 3) & 3670016) | ((i10 << 12) & 1879048192), ((i9 << 12) & 57344) | ((i10 >> 12) & 14), 6400);
                vu vuVar4 = vuVarB;
                vw3Var2 = vw3Var3;
                ge0Var3 = ge0Var4;
                vuVar2 = vuVar4;
                pg1 pg1Var8 = pg1Var3;
                z4 = z7;
                pg1Var2 = pg1Var8;
                s1bVar3 = s1bVar5;
                ix3Var2 = ix3Var3;
                do7Var3 = do7Var4;
                sr9Var3 = sr9Var5;
            } else {
                uu5Var.b0();
                vw3Var2 = vw3Var;
                vuVar2 = vuVar;
                sr9Var3 = sr9Var2;
                do7Var3 = do7Var2;
                s1bVar3 = s1bVar2;
                ge0Var3 = ge0Var2;
                z4 = z2;
                pg1Var2 = pg1Var;
                ix3Var2 = ix3Var;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: dk7
                    @Override // defpackage.ut5
                    public final Object p(Object obj4, Object obj5) {
                        ((Integer) obj5).getClass();
                        int iK = nal.K(i | 1);
                        int iK2 = nal.K(i2);
                        gk7.b(sr9Var3, do7Var3, s1bVar3, ge0Var3, pg1Var2, vw3Var2, z4, vuVar2, ix3Var2, gt5Var, (uu5) obj4, iK, iK2, i3);
                        return woi.a;
                    }
                };
            }
        }
        i4 |= 384;
        s1bVar2 = s1bVar;
        i5 = i4 | 3072;
        if ((i & 24576) == 0) {
            if ((i3 & 16) == 0) {
                ge0Var2 = ge0Var;
                if (uu5Var.g(ge0Var2)) {
                }
                i5 |= i15;
            } else {
                ge0Var2 = ge0Var;
            }
            i5 |= i15;
        } else {
            ge0Var2 = ge0Var;
        }
        i6 = 196608 | i5;
        if ((1572864 & i) == 0) {
            i6 = 720896 | i5;
        }
        i7 = i3 & 128;
        if (i7 != 0) {
            if ((12582912 & i) == 0) {
                z2 = z;
                if (uu5Var.h(z2)) {
                    i8 = 8388608;
                } else {
                    i8 = 4194304;
                }
                i6 |= i8;
            }
            if ((100663296 & i) == 0) {
                i6 |= 33554432;
            }
            if ((805306368 & i) == 0) {
                i6 |= 268435456;
            }
            if ((i2 & 6) == 0) {
                if (uu5Var.i(gt5Var)) {
                    i11 = 4;
                } else {
                    i11 = 2;
                }
                i9 = i2 | i11;
            } else {
                i9 = i2;
            }
            if ((i6 & 306783379) == 306783378) {
                z3 = true;
            } else {
                z3 = true;
            }
            if (uu5Var.Y(i6 & 1, z3)) {
                uu5Var.d0();
                if ((i & 1) != 0) {
                    if (i12 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if ((i3 & 2) != 0) {
                        do7VarA = fo7.a(0, 3, uu5Var);
                        i6 &= -113;
                    } else {
                        do7VarA = do7Var2;
                    }
                    if (i14 != 0) {
                        s1bVar4 = new s1b(0.0f, 0.0f, 0.0f, 0.0f);
                    } else {
                        s1bVar4 = s1bVar2;
                    }
                    if ((i3 & 16) != 0) {
                        ge0Var4 = jn4.c;
                        i6 &= -57345;
                    } else {
                        ge0Var4 = ge0Var2;
                    }
                    pg1 pg1Var9 = xe8.G;
                    ev3VarA = r2g.a(uu5Var);
                    zG = uu5Var.g(ev3VarA);
                    objT = uu5Var.T();
                    Object obj4 = a13.a;
                    if (zG) {
                        objT = new vw3(ev3VarA);
                        uu5Var.t0(objT);
                    } else {
                        objT = new vw3(ev3VarA);
                        uu5Var.t0(objT);
                    }
                    vw3 vw3Var7 = (vw3) objT;
                    if (i7 != 0) {
                        z2 = true;
                    }
                    vuVarB = dwa.b(uu5Var);
                    int i19 = ((((-238551041) & i6) >> 3) & 14) | 48;
                    if (((i19 & 14) ^ 6) <= 4) {
                    }
                    objT2 = uu5Var.T();
                    if (z5) {
                        objT2 = new ix3(new cc(do7VarA, (byte) 9));
                        uu5Var.t0(objT2);
                    } else {
                        objT2 = new ix3(new cc(do7VarA, (byte) 9));
                        uu5Var.t0(objT2);
                    }
                    vw3Var3 = vw3Var7;
                    do7Var4 = do7VarA;
                    i10 = i6 & (-2117599233);
                    ix3Var3 = (ix3) objT2;
                    sr9Var5 = sr9Var4;
                    s1bVar5 = s1bVar4;
                    pg1Var3 = pg1Var9;
                } else {
                    if (i12 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if ((i3 & 2) != 0) {
                        do7VarA = fo7.a(0, 3, uu5Var);
                        i6 &= -113;
                    } else {
                        do7VarA = do7Var2;
                    }
                    if (i14 != 0) {
                        s1bVar4 = new s1b(0.0f, 0.0f, 0.0f, 0.0f);
                    } else {
                        s1bVar4 = s1bVar2;
                    }
                    if ((i3 & 16) != 0) {
                        ge0Var4 = jn4.c;
                        i6 &= -57345;
                    } else {
                        ge0Var4 = ge0Var2;
                    }
                    pg1 pg1Var10 = xe8.G;
                    ev3VarA = r2g.a(uu5Var);
                    zG = uu5Var.g(ev3VarA);
                    objT = uu5Var.T();
                    Object obj5 = a13.a;
                    if (zG) {
                        objT = new vw3(ev3VarA);
                        uu5Var.t0(objT);
                    } else {
                        objT = new vw3(ev3VarA);
                        uu5Var.t0(objT);
                    }
                    vw3 vw3Var8 = (vw3) objT;
                    if (i7 != 0) {
                        z2 = true;
                    }
                    vuVarB = dwa.b(uu5Var);
                    int i110 = ((((-238551041) & i6) >> 3) & 14) | 48;
                    if (((i110 & 14) ^ 6) <= 4) {
                    }
                    objT2 = uu5Var.T();
                    if (z5) {
                        objT2 = new ix3(new cc(do7VarA, (byte) 9));
                        uu5Var.t0(objT2);
                    } else {
                        objT2 = new ix3(new cc(do7VarA, (byte) 9));
                        uu5Var.t0(objT2);
                    }
                    vw3Var3 = vw3Var8;
                    do7Var4 = do7VarA;
                    i10 = i6 & (-2117599233);
                    ix3Var3 = (ix3) objT2;
                    sr9Var5 = sr9Var4;
                    s1bVar5 = s1bVar4;
                    pg1Var3 = pg1Var10;
                }
                boolean z8 = z2;
                uu5Var.s();
                c(sr9Var5, do7Var4, s1bVar5, true, vw3Var3, z8, vuVarB, pg1Var3, ge0Var4, null, null, ix3Var3, gt5Var, uu5Var, (i10 & 14) | 24576 | (i10 & 112) | (i10 & 896) | (i10 & 7168) | ((i10 >> 3) & 3670016) | ((i10 << 12) & 1879048192), ((i9 << 12) & 57344) | ((i10 >> 12) & 14), 6400);
                vu vuVar5 = vuVarB;
                vw3Var2 = vw3Var3;
                ge0Var3 = ge0Var4;
                vuVar2 = vuVar5;
                pg1 pg1Var11 = pg1Var3;
                z4 = z8;
                pg1Var2 = pg1Var11;
                s1bVar3 = s1bVar5;
                ix3Var2 = ix3Var3;
                do7Var3 = do7Var4;
                sr9Var3 = sr9Var5;
            } else {
                uu5Var.b0();
                vw3Var2 = vw3Var;
                vuVar2 = vuVar;
                sr9Var3 = sr9Var2;
                do7Var3 = do7Var2;
                s1bVar3 = s1bVar2;
                ge0Var3 = ge0Var2;
                z4 = z2;
                pg1Var2 = pg1Var;
                ix3Var2 = ix3Var;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: dk7
                    @Override // defpackage.ut5
                    public final Object p(Object obj6, Object obj7) {
                        ((Integer) obj7).getClass();
                        int iK = nal.K(i | 1);
                        int iK2 = nal.K(i2);
                        gk7.b(sr9Var3, do7Var3, s1bVar3, ge0Var3, pg1Var2, vw3Var2, z4, vuVar2, ix3Var2, gt5Var, (uu5) obj6, iK, iK2, i3);
                        return woi.a;
                    }
                };
            }
        }
        i6 |= 12582912;
        z2 = z;
        if ((100663296 & i) == 0) {
            i6 |= 33554432;
        }
        if ((805306368 & i) == 0) {
            i6 |= 268435456;
        }
        if ((i2 & 6) == 0) {
            if (uu5Var.i(gt5Var)) {
                i11 = 4;
            } else {
                i11 = 2;
            }
            i9 = i2 | i11;
        } else {
            i9 = i2;
        }
        if ((i6 & 306783379) == 306783378) {
            z3 = true;
        } else {
            z3 = true;
        }
        if (uu5Var.Y(i6 & 1, z3)) {
            uu5Var.d0();
            if ((i & 1) != 0) {
                if (i12 != 0) {
                    sr9Var4 = pr9.q;
                } else {
                    sr9Var4 = sr9Var2;
                }
                if ((i3 & 2) != 0) {
                    do7VarA = fo7.a(0, 3, uu5Var);
                    i6 &= -113;
                } else {
                    do7VarA = do7Var2;
                }
                if (i14 != 0) {
                    s1bVar4 = new s1b(0.0f, 0.0f, 0.0f, 0.0f);
                } else {
                    s1bVar4 = s1bVar2;
                }
                if ((i3 & 16) != 0) {
                    ge0Var4 = jn4.c;
                    i6 &= -57345;
                } else {
                    ge0Var4 = ge0Var2;
                }
                pg1 pg1Var12 = xe8.G;
                ev3VarA = r2g.a(uu5Var);
                zG = uu5Var.g(ev3VarA);
                objT = uu5Var.T();
                Object obj6 = a13.a;
                if (zG) {
                    objT = new vw3(ev3VarA);
                    uu5Var.t0(objT);
                } else {
                    objT = new vw3(ev3VarA);
                    uu5Var.t0(objT);
                }
                vw3 vw3Var9 = (vw3) objT;
                if (i7 != 0) {
                    z2 = true;
                }
                vuVarB = dwa.b(uu5Var);
                int i111 = ((((-238551041) & i6) >> 3) & 14) | 48;
                if (((i111 & 14) ^ 6) <= 4) {
                }
                objT2 = uu5Var.T();
                if (z5) {
                    objT2 = new ix3(new cc(do7VarA, (byte) 9));
                    uu5Var.t0(objT2);
                } else {
                    objT2 = new ix3(new cc(do7VarA, (byte) 9));
                    uu5Var.t0(objT2);
                }
                vw3Var3 = vw3Var9;
                do7Var4 = do7VarA;
                i10 = i6 & (-2117599233);
                ix3Var3 = (ix3) objT2;
                sr9Var5 = sr9Var4;
                s1bVar5 = s1bVar4;
                pg1Var3 = pg1Var12;
            } else {
                if (i12 != 0) {
                    sr9Var4 = pr9.q;
                } else {
                    sr9Var4 = sr9Var2;
                }
                if ((i3 & 2) != 0) {
                    do7VarA = fo7.a(0, 3, uu5Var);
                    i6 &= -113;
                } else {
                    do7VarA = do7Var2;
                }
                if (i14 != 0) {
                    s1bVar4 = new s1b(0.0f, 0.0f, 0.0f, 0.0f);
                } else {
                    s1bVar4 = s1bVar2;
                }
                if ((i3 & 16) != 0) {
                    ge0Var4 = jn4.c;
                    i6 &= -57345;
                } else {
                    ge0Var4 = ge0Var2;
                }
                pg1 pg1Var13 = xe8.G;
                ev3VarA = r2g.a(uu5Var);
                zG = uu5Var.g(ev3VarA);
                objT = uu5Var.T();
                Object obj7 = a13.a;
                if (zG) {
                    objT = new vw3(ev3VarA);
                    uu5Var.t0(objT);
                } else {
                    objT = new vw3(ev3VarA);
                    uu5Var.t0(objT);
                }
                vw3 vw3Var10 = (vw3) objT;
                if (i7 != 0) {
                    z2 = true;
                }
                vuVarB = dwa.b(uu5Var);
                int i112 = ((((-238551041) & i6) >> 3) & 14) | 48;
                if (((i112 & 14) ^ 6) <= 4) {
                }
                objT2 = uu5Var.T();
                if (z5) {
                    objT2 = new ix3(new cc(do7VarA, (byte) 9));
                    uu5Var.t0(objT2);
                } else {
                    objT2 = new ix3(new cc(do7VarA, (byte) 9));
                    uu5Var.t0(objT2);
                }
                vw3Var3 = vw3Var10;
                do7Var4 = do7VarA;
                i10 = i6 & (-2117599233);
                ix3Var3 = (ix3) objT2;
                sr9Var5 = sr9Var4;
                s1bVar5 = s1bVar4;
                pg1Var3 = pg1Var13;
            }
            boolean z9 = z2;
            uu5Var.s();
            c(sr9Var5, do7Var4, s1bVar5, true, vw3Var3, z9, vuVarB, pg1Var3, ge0Var4, null, null, ix3Var3, gt5Var, uu5Var, (i10 & 14) | 24576 | (i10 & 112) | (i10 & 896) | (i10 & 7168) | ((i10 >> 3) & 3670016) | ((i10 << 12) & 1879048192), ((i9 << 12) & 57344) | ((i10 >> 12) & 14), 6400);
            vu vuVar6 = vuVarB;
            vw3Var2 = vw3Var3;
            ge0Var3 = ge0Var4;
            vuVar2 = vuVar6;
            pg1 pg1Var14 = pg1Var3;
            z4 = z9;
            pg1Var2 = pg1Var14;
            s1bVar3 = s1bVar5;
            ix3Var2 = ix3Var3;
            do7Var3 = do7Var4;
            sr9Var3 = sr9Var5;
        } else {
            uu5Var.b0();
            vw3Var2 = vw3Var;
            vuVar2 = vuVar;
            sr9Var3 = sr9Var2;
            do7Var3 = do7Var2;
            s1bVar3 = s1bVar2;
            ge0Var3 = ge0Var2;
            z4 = z2;
            pg1Var2 = pg1Var;
            ix3Var2 = ix3Var;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: dk7
                @Override // defpackage.ut5
                public final Object p(Object obj8, Object obj9) {
                    ((Integer) obj9).getClass();
                    int iK = nal.K(i | 1);
                    int iK2 = nal.K(i2);
                    gk7.b(sr9Var3, do7Var3, s1bVar3, ge0Var3, pg1Var2, vw3Var2, z4, vuVar2, ix3Var2, gt5Var, (uu5) obj8, iK, iK2, i3);
                    return woi.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0124  */
    /* JADX WARN: Code duplicated, block: B:102:0x012c  */
    /* JADX WARN: Code duplicated, block: B:104:0x0131  */
    /* JADX WARN: Code duplicated, block: B:107:0x0137  */
    /* JADX WARN: Code duplicated, block: B:109:0x013d  */
    /* JADX WARN: Code duplicated, block: B:113:0x0145  */
    /* JADX WARN: Code duplicated, block: B:115:0x014d  */
    /* JADX WARN: Code duplicated, block: B:122:0x0167  */
    /* JADX WARN: Code duplicated, block: B:125:0x0171  */
    /* JADX WARN: Code duplicated, block: B:130:0x0190  */
    /* JADX WARN: Code duplicated, block: B:132:0x0194  */
    /* JADX WARN: Code duplicated, block: B:134:0x0198  */
    /* JADX WARN: Code duplicated, block: B:135:0x019b  */
    /* JADX WARN: Code duplicated, block: B:137:0x019f  */
    /* JADX WARN: Code duplicated, block: B:138:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:140:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:141:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:155:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:175:0x0271  */
    /* JADX WARN: Code duplicated, block: B:178:0x0281  */
    /* JADX WARN: Code duplicated, block: B:181:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:182:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:194:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:196:0x02d5 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:198:0x02dc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:203:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:204:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:209:0x0302  */
    /* JADX WARN: Code duplicated, block: B:212:0x031c  */
    /* JADX WARN: Code duplicated, block: B:281:0x0430  */
    /* JADX WARN: Code duplicated, block: B:284:0x0453  */
    /* JADX WARN: Code duplicated, block: B:286:0x0457  */
    /* JADX WARN: Code duplicated, block: B:288:0x045c  */
    /* JADX WARN: Code duplicated, block: B:299:0x0483  */
    /* JADX WARN: Code duplicated, block: B:302:0x0488  */
    /* JADX WARN: Code duplicated, block: B:306:0x04a3  */
    /* JADX WARN: Code duplicated, block: B:308:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:312:0x04be  */
    /* JADX WARN: Code duplicated, block: B:316:0x050d  */
    /* JADX WARN: Code duplicated, block: B:319:0x051d  */
    /* JADX WARN: Code duplicated, block: B:321:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x0119  */
    /* JADX WARN: Code duplicated, block: B:98:0x011e  */
    /* JADX WARN: Instruction removed from duplicated block: B:125:0x0171, please report this as an issue */
    public static final void c(final sr9 sr9Var, do7 do7Var, final s1b s1bVar, final boolean z, final bg5 bg5Var, final boolean z2, final vu vuVar, pg1 pg1Var, ge0 ge0Var, qg1 qg1Var, de0 de0Var, final ix3 ix3Var, final gt5 gt5Var, uu5 uu5Var, final int i, final int i2, final int i3) {
        int i4;
        pg1 pg1Var2;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        boolean z3;
        do7 do7Var2;
        final ge0 ge0Var2;
        final qg1 qg1Var2;
        final de0 de0Var2;
        f0d f0dVarW;
        ge0 ge0Var3;
        qg1 qg1Var3;
        de0 de0Var3;
        int i11;
        pg1 pg1Var3;
        qg1 qg1Var4;
        int i12;
        e4a e4aVarN;
        byte b2;
        Object objT;
        boolean z4;
        jy1 jy1Var;
        fd7 fd7Var;
        boolean z5;
        Object objT2;
        Object objT3;
        hc3 hc3Var;
        f56 f56Var;
        int i13;
        boolean z6;
        boolean z7;
        Object objT4;
        jn7 jn7Var;
        jn7 jn7Var2;
        boolean z8;
        boolean zG;
        Object objT5;
        ym7 ym7Var;
        hi2 hi2Var;
        boolean zE;
        Object vn7Var;
        do7 do7Var3;
        uu5 uu5Var2;
        int i14;
        fd7 fd7Var2;
        ym7 ym7Var2;
        ge0 ge0Var4;
        dsa dsaVar;
        dsa dsaVar2;
        jy1 jy1Var2;
        boolean z9;
        sr9 sr9VarC0;
        boolean z10;
        Object objT6;
        boolean zE2;
        Object objT7;
        uu5Var.k0(-1073816885);
        if ((i & 6) == 0) {
            i4 = (uu5Var.g(sr9Var) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            i4 |= uu5Var.g(do7Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i4 |= uu5Var.g(s1bVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i4 |= uu5Var.h(false) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i4 |= uu5Var.h(z) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i4 |= uu5Var.g(bg5Var) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i4 |= uu5Var.h(z2) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i4 |= uu5Var.g(vuVar) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i4 |= 33554432;
        }
        int i15 = i3 & 512;
        if (i15 != 0) {
            i4 |= 805306368;
            pg1Var2 = pg1Var;
        } else {
            pg1Var2 = pg1Var;
            if ((i & 805306368) == 0) {
                i4 |= uu5Var.g(pg1Var2) ? 536870912 : 268435456;
            }
        }
        int i16 = i3 & 1024;
        if (i16 != 0) {
            i5 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i5 = i2 | (uu5Var.g(ge0Var) ? 4 : 2);
        } else {
            i5 = i2;
        }
        int i17 = i3 & 2048;
        if (i17 == 0) {
            if ((i2 & 48) == 0) {
                i5 |= uu5Var.g(qg1Var) ? 32 : 16;
            }
            i6 = i5;
            i7 = i4;
            i8 = i3 & 4096;
            if (i8 != 0) {
                i9 = i6 | 384;
            } else if ((i2 & 384) == 0) {
                i9 = i6 | (uu5Var.g(de0Var) ? 256 : 128);
            } else {
                i9 = i6;
            }
            if ((i2 & 3072) == 0) {
                i9 |= uu5Var.g(ix3Var) ? 2048 : 1024;
            }
            if ((i2 & 24576) == 0) {
                i9 |= uu5Var.i(gt5Var) ? 16384 : 8192;
            }
            i10 = i9;
            if ((i7 & 306783379) == 306783378 || (i10 & 9363) != 9362) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (uu5Var.Y(i7 & 1, z3)) {
                uu5Var.d0();
                if ((i & 1) != 0 || uu5Var.D()) {
                    int i18 = i7 & (-234881025);
                    if (i15 != 0) {
                        pg1Var2 = null;
                    }
                    if (i16 != 0) {
                        ge0Var3 = null;
                    } else {
                        ge0Var3 = ge0Var;
                    }
                    if (i17 != 0) {
                        qg1Var3 = null;
                    } else {
                        qg1Var3 = qg1Var;
                    }
                    if (i8 != 0) {
                        de0Var3 = null;
                    } else {
                        de0Var3 = de0Var;
                    }
                    de0 de0Var4 = de0Var3;
                    i11 = i18;
                    de0Var2 = de0Var4;
                    pg1Var3 = pg1Var2;
                    qg1Var4 = qg1Var3;
                } else {
                    uu5Var.b0();
                    i11 = i7 & (-234881025);
                    ge0Var3 = ge0Var;
                    de0Var2 = de0Var;
                    pg1Var3 = pg1Var2;
                    qg1Var4 = qg1Var;
                }
                uu5Var.s();
                i12 = i11 >> 3;
                int i19 = i12 & 14;
                int i20 = i19 | ((i10 >> 9) & 112);
                int i21 = i11;
                e4aVarN = tl8.N(gt5Var, uu5Var);
                b2 = 6;
                boolean z11 = (((i20 & 14) ^ 6) <= 4 && uu5Var.g(do7Var)) || (i20 & 6) == 4;
                objT = uu5Var.T();
                z4 = z11;
                jy1Var = a13.a;
                if (z4 || objT == jy1Var) {
                    rl7 rl7Var = new rl7();
                    rl7Var.a = new c4b(Integer.MAX_VALUE);
                    rl7Var.b = new c4b(Integer.MAX_VALUE);
                    xe8 xe8Var = xe8.W;
                    ss5 ss5Var = new ss5(e4aVarN, (byte) 9);
                    fsc fscVar = gzf.a;
                    objT = new on7(new m14(new u01((Object) new m14(ss5Var, xe8Var), (Object) do7Var, (Object) rl7Var, (byte) 24), xe8Var), d5g.class, "value", "getValue()Ljava/lang/Object;", 0, (byte) 0);
                    uu5Var.t0(objT);
                }
                fd7Var = (fd7) objT;
                int i22 = i21 >> 9;
                int i23 = i19 | (i22 & 112);
                z5 = ((((i23 & 14) ^ 6) <= 4 && uu5Var.g(do7Var)) || (i23 & 6) == 4) | ((((i23 & 112) ^ 48) <= 32 && uu5Var.h(z)) || (i23 & 48) == 32);
                objT2 = uu5Var.T();
                if (z5 || objT2 == jy1Var) {
                    objT2 = new dn7(do7Var, z);
                    uu5Var.t0(objT2);
                }
                bn7 bn7Var = (bn7) objT2;
                objT3 = uu5Var.T();
                if (objT3 == jy1Var) {
                    objT3 = jn4.B(uu5Var);
                    uu5Var.t0(objT3);
                }
                hc3Var = (hc3) objT3;
                f56Var = (f56) uu5Var.k(x13.d);
                boolean zBooleanValue = ((Boolean) uu5Var.k(x13.t)).booleanValue();
                i13 = i21 & 112;
                if (i13 == 32) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                z7 = z6 | ((((i10 & 7168) ^ 3072) <= 2048 && uu5Var.g(ix3Var)) || (i10 & 3072) == 2048);
                objT4 = uu5Var.T();
                if (z7 || objT4 == jy1Var) {
                    do7Var.getClass();
                    if (ix3Var != null && ix3Var == null) {
                        qp3.c();
                        return;
                    } else {
                        jn7Var = new jn7(ix3Var);
                        objT4 = jn7Var;
                        uu5Var.t0(objT4);
                    }
                }
                jn7Var2 = (jn7) objT4;
                if (i13 == 32) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                zG = z8 | uu5Var.g(jn7Var2);
                objT5 = uu5Var.T();
                if (zG || objT5 == jy1Var) {
                    do7Var.getClass();
                    jn7Var2.getClass();
                    objT5 = new ym7(new fu6((Object) jn7Var2, (Object) do7Var, (byte) 7));
                    uu5Var.t0(objT5);
                }
                ym7Var = (ym7) objT5;
                hi2Var = zBooleanValue ? null : bag.a;
                int i24 = i10 << 18;
                int i25 = (i21 & 65520) | (i22 & 3670016) | (i24 & 29360128) | (i24 & 234881024) | ((i10 << 27) & 1879048192);
                zE = ((((i25 & 112) ^ 48) <= 32 && uu5Var.g(do7Var)) || (i25 & 48) == 32) | ((((i25 & 896) ^ 384) <= 256 && uu5Var.g(s1bVar)) || (i25 & 384) == 256) | ((((i25 & 7168) ^ 3072) <= 2048 && uu5Var.h(false)) || (i25 & 3072) == 2048) | ((((57344 & i25) ^ 24576) <= 16384 && uu5Var.h(z)) || (i25 & 24576) == 16384) | uu5Var.e(0) | ((((i25 & 3670016) ^ 1572864) <= 1048576 && uu5Var.g(pg1Var3)) || (i25 & 1572864) == 1048576) | ((((i25 & 29360128) ^ 12582912) <= 8388608 && uu5Var.g(qg1Var4)) || (i25 & 12582912) == 8388608) | ((((i25 & 234881024) ^ 100663296) <= 67108864 && uu5Var.g(de0Var2)) || (i25 & 100663296) == 67108864) | ((((i25 & 1879048192) ^ 805306368) <= 536870912 && uu5Var.g(ge0Var3)) || (i25 & 805306368) == 536870912) | uu5Var.g(f56Var) | uu5Var.g(hi2Var) | uu5Var.g(ym7Var) | uu5Var.g(jn7Var2);
                Object objT8 = uu5Var.T();
                if (!zE || objT8 == jy1Var) {
                    do7Var3 = do7Var;
                    uu5Var2 = uu5Var;
                    i14 = 4;
                    ge0 ge0Var5 = ge0Var3;
                    vn7Var = new vn7(do7Var3, z, s1bVar, fd7Var, ge0Var5, de0Var2, hc3Var, f56Var, hi2Var, ym7Var, jn7Var2, pg1Var3, qg1Var4);
                    fd7Var2 = fd7Var;
                    ym7Var2 = ym7Var;
                    ge0Var4 = ge0Var5;
                    uu5Var2.t0(vn7Var);
                } else {
                    do7Var3 = do7Var;
                    ym7Var2 = ym7Var;
                    ge0Var4 = ge0Var3;
                    fd7Var2 = fd7Var;
                    i14 = 4;
                    vn7Var = objT8;
                    uu5Var2 = uu5Var;
                }
                nm7 nm7Var = (nm7) vn7Var;
                if (r4 != 0) {
                    dsaVar = dsa.q;
                } else {
                    dsaVar = dsa.t;
                }
                dsaVar2 = dsaVar;
                if (z2) {
                    uu5Var2.i0(-1157700608);
                    zE2 = ((((i12 & 14) ^ 6) <= i14 && uu5Var2.g(do7Var3)) || (i12 & 6) == i14) | uu5Var2.e(0);
                    objT7 = uu5Var2.T();
                    if (zE2) {
                        jy1Var2 = jy1Var;
                    } else {
                        jy1Var2 = jy1Var;
                        if (objT7 == jy1Var2) {
                        }
                        sr9VarC0 = s06.c0((in7) objT7, do7Var3.o, dsaVar2);
                        z9 = false;
                        uu5Var2.r(false);
                    }
                    objT7 = new in7(do7Var3);
                    uu5Var2.t0(objT7);
                    sr9VarC0 = s06.c0((in7) objT7, do7Var3.o, dsaVar2);
                    z9 = false;
                    uu5Var2.r(false);
                } else {
                    jy1Var2 = jy1Var;
                    z9 = false;
                    uu5Var2.i0(-1157271785);
                    uu5Var2.r(false);
                    sr9VarC0 = pr9.q;
                }
                z10 = i13 != 32 ? z9 : true;
                objT6 = uu5Var2.T();
                if (z10 || objT6 == jy1Var2) {
                    objT6 = new i52(do7Var3, b2);
                    uu5Var2.t0(objT6);
                }
                do7Var2 = do7Var3;
                bki.b(fd7Var2, i53.B(rn3.V(rn3.F(sr9Var.K(do7Var3.l).K(do7Var3.m), fd7Var2, bn7Var, dsaVar2, z2).K(sr9VarC0), do7Var3, dsaVar2, vuVar, z2, bg5Var, do7Var3.f, ul8.O(i22 & 126, (et5) objT6, uu5Var2, z)), do7Var2.n), ym7Var2, nm7Var, uu5Var2, 0);
                ge0Var2 = ge0Var4;
                qg1Var2 = qg1Var4;
                pg1Var2 = pg1Var3;
            } else {
                do7Var2 = do7Var;
                uu5Var.b0();
                ge0Var2 = ge0Var;
                qg1Var2 = qg1Var;
                de0Var2 = de0Var;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                final do7 do7Var4 = do7Var2;
                final pg1 pg1Var4 = pg1Var2;
                f0dVarW.d = new ut5() { // from class: pn7
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iK = nal.K(i | 1);
                        int iK2 = nal.K(i2);
                        gk7.c(sr9Var, do7Var4, s1bVar, z, bg5Var, z2, vuVar, pg1Var4, ge0Var2, qg1Var2, de0Var2, ix3Var, gt5Var, (uu5) obj, iK, iK2, i3);
                        return woi.a;
                    }
                };
            }
        }
        i5 |= 48;
        i6 = i5;
        i7 = i4;
        i8 = i3 & 4096;
        if (i8 != 0) {
            i9 = i6 | 384;
        } else if ((i2 & 384) == 0) {
            i9 = i6 | (uu5Var.g(de0Var) ? 256 : 128);
        } else {
            i9 = i6;
        }
        if ((i2 & 3072) == 0) {
            i9 |= uu5Var.g(ix3Var) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i9 |= uu5Var.i(gt5Var) ? 16384 : 8192;
        }
        i10 = i9;
        if ((i7 & 306783379) == 306783378) {
            z3 = true;
        } else {
            z3 = true;
        }
        if (uu5Var.Y(i7 & 1, z3)) {
            uu5Var.d0();
            if ((i & 1) != 0) {
                int i110 = i7 & (-234881025);
                if (i15 != 0) {
                    pg1Var2 = null;
                }
                if (i16 != 0) {
                    ge0Var3 = null;
                } else {
                    ge0Var3 = ge0Var;
                }
                if (i17 != 0) {
                    qg1Var3 = null;
                } else {
                    qg1Var3 = qg1Var;
                }
                if (i8 != 0) {
                    de0Var3 = null;
                } else {
                    de0Var3 = de0Var;
                }
                de0 de0Var5 = de0Var3;
                i11 = i110;
                de0Var2 = de0Var5;
                pg1Var3 = pg1Var2;
                qg1Var4 = qg1Var3;
            } else {
                int i111 = i7 & (-234881025);
                if (i15 != 0) {
                    pg1Var2 = null;
                }
                if (i16 != 0) {
                    ge0Var3 = null;
                } else {
                    ge0Var3 = ge0Var;
                }
                if (i17 != 0) {
                    qg1Var3 = null;
                } else {
                    qg1Var3 = qg1Var;
                }
                if (i8 != 0) {
                    de0Var3 = null;
                } else {
                    de0Var3 = de0Var;
                }
                de0 de0Var6 = de0Var3;
                i11 = i111;
                de0Var2 = de0Var6;
                pg1Var3 = pg1Var2;
                qg1Var4 = qg1Var3;
            }
            uu5Var.s();
            i12 = i11 >> 3;
            int i112 = i12 & 14;
            int i26 = i112 | ((i10 >> 9) & 112);
            int i27 = i11;
            e4aVarN = tl8.N(gt5Var, uu5Var);
            b2 = 6;
            if (((i26 & 14) ^ 6) <= 4) {
            }
            objT = uu5Var.T();
            z4 = z11;
            jy1Var = a13.a;
            if (z4) {
                rl7 rl7Var2 = new rl7();
                rl7Var2.a = new c4b(Integer.MAX_VALUE);
                rl7Var2.b = new c4b(Integer.MAX_VALUE);
                xe8 xe8Var2 = xe8.W;
                ss5 ss5Var2 = new ss5(e4aVarN, (byte) 9);
                fsc fscVar2 = gzf.a;
                objT = new on7(new m14(new u01((Object) new m14(ss5Var2, xe8Var2), (Object) do7Var, (Object) rl7Var2, (byte) 24), xe8Var2), d5g.class, "value", "getValue()Ljava/lang/Object;", 0, (byte) 0);
                uu5Var.t0(objT);
            } else {
                rl7 rl7Var3 = new rl7();
                rl7Var3.a = new c4b(Integer.MAX_VALUE);
                rl7Var3.b = new c4b(Integer.MAX_VALUE);
                xe8 xe8Var3 = xe8.W;
                ss5 ss5Var3 = new ss5(e4aVarN, (byte) 9);
                fsc fscVar3 = gzf.a;
                objT = new on7(new m14(new u01((Object) new m14(ss5Var3, xe8Var3), (Object) do7Var, (Object) rl7Var3, (byte) 24), xe8Var3), d5g.class, "value", "getValue()Ljava/lang/Object;", 0, (byte) 0);
                uu5Var.t0(objT);
            }
            fd7Var = (fd7) objT;
            int i28 = i27 >> 9;
            int i29 = i112 | (i28 & 112);
            z5 = ((((i29 & 14) ^ 6) <= 4 && uu5Var.g(do7Var)) || (i29 & 6) == 4) | ((((i29 & 112) ^ 48) <= 32 && uu5Var.h(z)) || (i29 & 48) == 32);
            objT2 = uu5Var.T();
            if (z5) {
                objT2 = new dn7(do7Var, z);
                uu5Var.t0(objT2);
            } else {
                objT2 = new dn7(do7Var, z);
                uu5Var.t0(objT2);
            }
            bn7 bn7Var2 = (bn7) objT2;
            objT3 = uu5Var.T();
            if (objT3 == jy1Var) {
                objT3 = jn4.B(uu5Var);
                uu5Var.t0(objT3);
            }
            hc3Var = (hc3) objT3;
            f56Var = (f56) uu5Var.k(x13.d);
            boolean zBooleanValue2 = ((Boolean) uu5Var.k(x13.t)).booleanValue();
            i13 = i27 & 112;
            if (i13 == 32) {
                z6 = true;
            } else {
                z6 = false;
            }
            z7 = z6 | ((((i10 & 7168) ^ 3072) <= 2048 && uu5Var.g(ix3Var)) || (i10 & 3072) == 2048);
            objT4 = uu5Var.T();
            if (z7) {
                do7Var.getClass();
                if (ix3Var != null) {
                    qp3.c();
                    return;
                }
                jn7Var = new jn7(ix3Var);
                objT4 = jn7Var;
                uu5Var.t0(objT4);
            } else {
                do7Var.getClass();
                if (ix3Var != null) {
                    qp3.c();
                    return;
                }
                jn7Var = new jn7(ix3Var);
                objT4 = jn7Var;
                uu5Var.t0(objT4);
            }
            jn7Var2 = (jn7) objT4;
            if (i13 == 32) {
                z8 = true;
            } else {
                z8 = false;
            }
            zG = z8 | uu5Var.g(jn7Var2);
            objT5 = uu5Var.T();
            if (zG) {
                do7Var.getClass();
                jn7Var2.getClass();
                objT5 = new ym7(new fu6((Object) jn7Var2, (Object) do7Var, (byte) 7));
                uu5Var.t0(objT5);
            } else {
                do7Var.getClass();
                jn7Var2.getClass();
                objT5 = new ym7(new fu6((Object) jn7Var2, (Object) do7Var, (byte) 7));
                uu5Var.t0(objT5);
            }
            ym7Var = (ym7) objT5;
            hi2Var = zBooleanValue2 ? null : bag.a;
            int i210 = i10 << 18;
            int i211 = (i27 & 65520) | (i28 & 3670016) | (i210 & 29360128) | (i210 & 234881024) | ((i10 << 27) & 1879048192);
            zE = ((((i211 & 112) ^ 48) <= 32 && uu5Var.g(do7Var)) || (i211 & 48) == 32) | ((((i211 & 896) ^ 384) <= 256 && uu5Var.g(s1bVar)) || (i211 & 384) == 256) | ((((i211 & 7168) ^ 3072) <= 2048 && uu5Var.h(false)) || (i211 & 3072) == 2048) | ((((57344 & i211) ^ 24576) <= 16384 && uu5Var.h(z)) || (i211 & 24576) == 16384) | uu5Var.e(0) | ((((i211 & 3670016) ^ 1572864) <= 1048576 && uu5Var.g(pg1Var3)) || (i211 & 1572864) == 1048576) | ((((i211 & 29360128) ^ 12582912) <= 8388608 && uu5Var.g(qg1Var4)) || (i211 & 12582912) == 8388608) | ((((i211 & 234881024) ^ 100663296) <= 67108864 && uu5Var.g(de0Var2)) || (i211 & 100663296) == 67108864) | ((((i211 & 1879048192) ^ 805306368) <= 536870912 && uu5Var.g(ge0Var3)) || (i211 & 805306368) == 536870912) | uu5Var.g(f56Var) | uu5Var.g(hi2Var) | uu5Var.g(ym7Var) | uu5Var.g(jn7Var2);
            Object objT9 = uu5Var.T();
            if (zE) {
                do7Var3 = do7Var;
                uu5Var2 = uu5Var;
                i14 = 4;
                ge0 ge0Var6 = ge0Var3;
                vn7Var = new vn7(do7Var3, z, s1bVar, fd7Var, ge0Var6, de0Var2, hc3Var, f56Var, hi2Var, ym7Var, jn7Var2, pg1Var3, qg1Var4);
                fd7Var2 = fd7Var;
                ym7Var2 = ym7Var;
                ge0Var4 = ge0Var6;
                uu5Var2.t0(vn7Var);
            } else {
                do7Var3 = do7Var;
                uu5Var2 = uu5Var;
                i14 = 4;
                ge0 ge0Var7 = ge0Var3;
                vn7Var = new vn7(do7Var3, z, s1bVar, fd7Var, ge0Var7, de0Var2, hc3Var, f56Var, hi2Var, ym7Var, jn7Var2, pg1Var3, qg1Var4);
                fd7Var2 = fd7Var;
                ym7Var2 = ym7Var;
                ge0Var4 = ge0Var7;
                uu5Var2.t0(vn7Var);
            }
            nm7 nm7Var2 = (nm7) vn7Var;
            if (r4 != 0) {
                dsaVar = dsa.q;
            } else {
                dsaVar = dsa.t;
            }
            dsaVar2 = dsaVar;
            if (z2) {
                uu5Var2.i0(-1157700608);
                zE2 = ((((i12 & 14) ^ 6) <= i14 && uu5Var2.g(do7Var3)) || (i12 & 6) == i14) | uu5Var2.e(0);
                objT7 = uu5Var2.T();
                if (zE2) {
                    jy1Var2 = jy1Var;
                    if (objT7 == jy1Var2) {
                    }
                    sr9VarC0 = s06.c0((in7) objT7, do7Var3.o, dsaVar2);
                    z9 = false;
                    uu5Var2.r(false);
                } else {
                    jy1Var2 = jy1Var;
                }
                objT7 = new in7(do7Var3);
                uu5Var2.t0(objT7);
                sr9VarC0 = s06.c0((in7) objT7, do7Var3.o, dsaVar2);
                z9 = false;
                uu5Var2.r(false);
            } else {
                jy1Var2 = jy1Var;
                z9 = false;
                uu5Var2.i0(-1157271785);
                uu5Var2.r(false);
                sr9VarC0 = pr9.q;
            }
            if (i13 != 32) {
            }
            objT6 = uu5Var2.T();
            if (z10) {
                objT6 = new i52(do7Var3, b2);
                uu5Var2.t0(objT6);
            } else {
                objT6 = new i52(do7Var3, b2);
                uu5Var2.t0(objT6);
            }
            do7Var2 = do7Var3;
            bki.b(fd7Var2, i53.B(rn3.V(rn3.F(sr9Var.K(do7Var3.l).K(do7Var3.m), fd7Var2, bn7Var2, dsaVar2, z2).K(sr9VarC0), do7Var3, dsaVar2, vuVar, z2, bg5Var, do7Var3.f, ul8.O(i28 & 126, (et5) objT6, uu5Var2, z)), do7Var2.n), ym7Var2, nm7Var2, uu5Var2, 0);
            ge0Var2 = ge0Var4;
            qg1Var2 = qg1Var4;
            pg1Var2 = pg1Var3;
        } else {
            do7Var2 = do7Var;
            uu5Var.b0();
            ge0Var2 = ge0Var;
            qg1Var2 = qg1Var;
            de0Var2 = de0Var;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            final do7 do7Var5 = do7Var2;
            final pg1 pg1Var5 = pg1Var2;
            f0dVarW.d = new ut5() { // from class: pn7
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(i | 1);
                    int iK2 = nal.K(i2);
                    gk7.c(sr9Var, do7Var5, s1bVar, z, bg5Var, z2, vuVar, pg1Var5, ge0Var2, qg1Var2, de0Var2, ix3Var, gt5Var, (uu5) obj, iK, iK2, i3);
                    return woi.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x010b  */
    /* JADX WARN: Code duplicated, block: B:103:0x0116  */
    /* JADX WARN: Code duplicated, block: B:107:0x011e  */
    /* JADX WARN: Code duplicated, block: B:109:0x0126  */
    /* JADX WARN: Code duplicated, block: B:110:0x0129  */
    /* JADX WARN: Code duplicated, block: B:112:0x012e  */
    /* JADX WARN: Code duplicated, block: B:115:0x013e  */
    /* JADX WARN: Code duplicated, block: B:118:0x0145  */
    /* JADX WARN: Code duplicated, block: B:121:0x014f  */
    /* JADX WARN: Code duplicated, block: B:123:0x015f  */
    /* JADX WARN: Code duplicated, block: B:137:0x017f A[PHI: r4 r5 r6 r7 r9 r11 r14 r15
      0x017f: PHI (r4v7 vu) = (r4v3 vu), (r4v1 vu), (r4v1 vu) binds: [B:162:0x01e5, B:135:0x017c, B:136:0x017e] A[DONT_GENERATE, DONT_INLINE]
      0x017f: PHI (r5v11 sr9) = (r5v6 sr9), (r5v3 sr9), (r5v3 sr9) binds: [B:162:0x01e5, B:135:0x017c, B:136:0x017e] A[DONT_GENERATE, DONT_INLINE]
      0x017f: PHI (r6v31 int) = (r6v24 int), (r6v34 int), (r6v35 int) binds: [B:162:0x01e5, B:135:0x017c, B:136:0x017e] A[DONT_GENERATE, DONT_INLINE]
      0x017f: PHI (r7v21 do7) = (r7v5 do7), (r7v2 do7), (r7v2 do7) binds: [B:162:0x01e5, B:135:0x017c, B:136:0x017e] A[DONT_GENERATE, DONT_INLINE]
      0x017f: PHI (r9v10 s1b) = (r9v5 s1b), (r9v2 s1b), (r9v2 s1b) binds: [B:162:0x01e5, B:135:0x017c, B:136:0x017e] A[DONT_GENERATE, DONT_INLINE]
      0x017f: PHI (r11v8 boolean) = (r11v4 boolean), (r11v2 boolean), (r11v2 boolean) binds: [B:162:0x01e5, B:135:0x017c, B:136:0x017e] A[DONT_GENERATE, DONT_INLINE]
      0x017f: PHI (r14v8 qg1) = (r14v5 qg1), (r14v3 qg1), (r14v3 qg1) binds: [B:162:0x01e5, B:135:0x017c, B:136:0x017e] A[DONT_GENERATE, DONT_INLINE]
      0x017f: PHI (r15v15 bg5) = (r15v8 bg5), (r15v7 bg5), (r15v7 bg5) binds: [B:162:0x01e5, B:135:0x017c, B:136:0x017e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:139:0x018b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:140:0x018d  */
    /* JADX WARN: Code duplicated, block: B:143:0x0194  */
    /* JADX WARN: Code duplicated, block: B:144:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:146:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:148:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:151:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:153:0x01c4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:154:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:157:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:160:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:163:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:165:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:167:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:172:0x0206 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:173:0x0208  */
    /* JADX WARN: Code duplicated, block: B:176:0x026d  */
    /* JADX WARN: Code duplicated, block: B:179:0x027f  */
    /* JADX WARN: Code duplicated, block: B:181:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:38:0x0068  */
    /* JADX WARN: Code duplicated, block: B:40:0x006c  */
    /* JADX WARN: Code duplicated, block: B:42:0x0072  */
    /* JADX WARN: Code duplicated, block: B:43:0x0075  */
    /* JADX WARN: Code duplicated, block: B:47:0x007c  */
    /* JADX WARN: Code duplicated, block: B:49:0x0084  */
    /* JADX WARN: Code duplicated, block: B:50:0x0087  */
    /* JADX WARN: Code duplicated, block: B:52:0x008b  */
    /* JADX WARN: Code duplicated, block: B:55:0x0093  */
    /* JADX WARN: Code duplicated, block: B:57:0x0097  */
    /* JADX WARN: Code duplicated, block: B:59:0x009a  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:71:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:77:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:82:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:83:0x00df  */
    /* JADX WARN: Code duplicated, block: B:87:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:89:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:91:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:92:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:95:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:98:0x0107  */
    public static final void d(sr9 sr9Var, do7 do7Var, s1b s1bVar, final de0 de0Var, qg1 qg1Var, bg5 bg5Var, boolean z, vu vuVar, ix3 ix3Var, final gt5 gt5Var, uu5 uu5Var, final int i, final int i2, final int i3) {
        sr9 sr9Var2;
        int i4;
        do7 do7VarA;
        s1b s1bVar2;
        int i5;
        de0 de0Var2;
        int i6;
        qg1 qg1Var2;
        int i7;
        bg5 bg5Var2;
        int i8;
        boolean z2;
        int i9;
        vu vuVarB;
        int i10;
        boolean z3;
        boolean z4;
        final vu vuVar2;
        final sr9 sr9Var3;
        final do7 do7Var2;
        final s1b s1bVar3;
        final boolean z5;
        final qg1 qg1Var3;
        final bg5 bg5Var3;
        final ix3 ix3Var2;
        f0d f0dVarW;
        boolean z6;
        int i11;
        int i12;
        Object objT;
        ix3 ix3Var3;
        sr9 sr9Var4;
        boolean z7;
        int i13;
        do7 do7Var3;
        s1b s1bVar4;
        qg1 qg1Var4;
        ev3 ev3VarA;
        boolean zG;
        Object objT2;
        int i14;
        int i15;
        int i16;
        uu5Var.k0(-903144185);
        int i17 = i3 & 1;
        if (i17 != 0) {
            i4 = i | 6;
            sr9Var2 = sr9Var;
        } else if ((i & 6) == 0) {
            sr9Var2 = sr9Var;
            i4 = (uu5Var.g(sr9Var2) ? 4 : 2) | i;
        } else {
            sr9Var2 = sr9Var;
            i4 = i;
        }
        if ((i & 48) == 0) {
            if ((i3 & 2) == 0) {
                do7VarA = do7Var;
                int i18 = uu5Var.g(do7VarA) ? 32 : 16;
                i4 |= i18;
            } else {
                do7VarA = do7Var;
            }
            i4 |= i18;
        } else {
            do7VarA = do7Var;
        }
        int i19 = i3 & 4;
        if (i19 == 0) {
            if ((i & 384) == 0) {
                s1bVar2 = s1bVar;
                i4 |= uu5Var.g(s1bVar2) ? 256 : 128;
            }
            if ((i3 & 8) != 0) {
                i4 |= 3072;
            } else if ((i & 3072) == 0) {
                if (uu5Var.h(false)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i4 |= i5;
            }
            if ((i & 24576) == 0) {
                de0Var2 = de0Var;
                if (uu5Var.g(de0Var2)) {
                    i16 = 16384;
                } else {
                    i16 = 8192;
                }
                i4 |= i16;
            } else {
                de0Var2 = de0Var;
            }
            i6 = i3 & 32;
            if (i6 != 0) {
                if ((196608 & i) == 0) {
                    qg1Var2 = qg1Var;
                    if (uu5Var.g(qg1Var2)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i4 |= i7;
                }
                if ((1572864 & i) == 0) {
                    if ((i3 & 64) == 0) {
                        bg5Var2 = bg5Var;
                        int i20 = uu5Var.g(bg5Var2) ? 1048576 : 524288;
                        i4 |= i20;
                    } else {
                        bg5Var2 = bg5Var;
                    }
                    i4 |= i20;
                } else {
                    bg5Var2 = bg5Var;
                }
                i8 = i3 & 128;
                if (i8 != 0) {
                    i4 |= 12582912;
                    z2 = z;
                } else {
                    z2 = z;
                    if ((i & 12582912) == 0) {
                        if (uu5Var.h(z2)) {
                            i9 = 8388608;
                        } else {
                            i9 = 4194304;
                        }
                        i4 |= i9;
                    }
                }
                if ((i & 100663296) == 0) {
                    if ((i3 & 256) == 0) {
                        vuVarB = vuVar;
                        int i21 = uu5Var.g(vuVarB) ? 67108864 : 33554432;
                        i4 |= i21;
                    } else {
                        vuVarB = vuVar;
                    }
                    i4 |= i21;
                } else {
                    vuVarB = vuVar;
                }
                if ((i & 805306368) == 0) {
                    if ((i3 & 512) == 0 || !uu5Var.g(ix3Var)) {
                        i15 = 268435456;
                    } else {
                        i15 = 536870912;
                    }
                    i4 |= i15;
                }
                if ((i2 & 6) == 0) {
                    if (uu5Var.i(gt5Var)) {
                        i14 = 4;
                    } else {
                        i14 = 2;
                    }
                    i10 = i2 | i14;
                } else {
                    i10 = i2;
                }
                z3 = true;
                if ((i4 & 306783379) == 306783378 || (i10 & 3) != 2) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (uu5Var.Y(i4 & 1, z4)) {
                    uu5Var.d0();
                    if ((i & 1) != 0 || uu5Var.D()) {
                        if (i17 != 0) {
                            sr9Var2 = pr9.q;
                        }
                        if ((i3 & 2) != 0) {
                            i4 &= -113;
                            z6 = false;
                            do7VarA = fo7.a(0, 3, uu5Var);
                        } else {
                            z6 = false;
                        }
                        if (i19 != 0) {
                            s1bVar2 = new s1b(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                        if (i6 != 0) {
                            qg1Var2 = xe8.D;
                        }
                        i11 = i3 & 64;
                        Object obj = a13.a;
                        if (i11 != 0) {
                            ev3VarA = r2g.a(uu5Var);
                            zG = uu5Var.g(ev3VarA);
                            objT2 = uu5Var.T();
                            if (zG || objT2 == obj) {
                                objT2 = new vw3(ev3VarA);
                                uu5Var.t0(objT2);
                            }
                            i4 &= -3670017;
                            bg5Var2 = (vw3) objT2;
                        }
                        if (i8 != 0) {
                            z2 = true;
                        }
                        if ((i3 & 256) != 0) {
                            i4 &= -234881025;
                            vuVarB = dwa.b(uu5Var);
                        }
                        if ((i3 & 512) != 0) {
                            i12 = ((i4 >> 3) & 14) | 48;
                            if ((((i12 & 14) ^ 6) > 4 || !uu5Var.g(do7VarA)) && (i12 & 6) != 4) {
                            }
                            objT = uu5Var.T();
                            if (z3 || objT == obj) {
                                objT = new ix3(new cc(do7VarA, (byte) 9));
                                uu5Var.t0(objT);
                            }
                            boolean z8 = z2;
                            ix3Var3 = (ix3) objT;
                            sr9Var4 = sr9Var2;
                            z7 = z8;
                            i13 = i4 & (-1879048193);
                            do7Var3 = do7VarA;
                            s1bVar4 = s1bVar2;
                            qg1Var4 = qg1Var2;
                        }
                        vu vuVar3 = vuVarB;
                        bg5 bg5Var4 = bg5Var2;
                        uu5Var.s();
                        int i22 = i13 >> 3;
                        c(sr9Var4, do7Var3, s1bVar4, false, bg5Var4, z7, vuVar3, null, null, qg1Var4, de0Var2, ix3Var3, gt5Var, uu5Var, (i13 & 14) | 24576 | (i13 & 112) | (i13 & 896) | (i13 & 7168) | (458752 & i22) | (3670016 & i22) | (i22 & 29360128), ((i13 >> 12) & 112) | ((i13 >> 6) & 896) | ((i13 >> 18) & 7168) | ((i10 << 12) & 57344), 1792);
                        s1bVar3 = s1bVar4;
                        z5 = z7;
                        vuVar2 = vuVar3;
                        qg1Var3 = qg1Var4;
                        ix3Var2 = ix3Var3;
                        do7Var2 = do7Var3;
                        bg5Var3 = bg5Var4;
                        sr9Var3 = sr9Var4;
                    } else {
                        uu5Var.b0();
                        if ((i3 & 2) != 0) {
                            i4 &= -113;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                        }
                        if ((i3 & 256) != 0) {
                            i4 &= -234881025;
                        }
                        if ((i3 & 512) != 0) {
                            i4 &= -1879048193;
                        }
                    }
                    sr9Var4 = sr9Var2;
                    i13 = i4;
                    do7Var3 = do7VarA;
                    s1bVar4 = s1bVar2;
                    z7 = z2;
                    qg1Var4 = qg1Var2;
                    ix3Var3 = ix3Var;
                    vu vuVar4 = vuVarB;
                    bg5 bg5Var5 = bg5Var2;
                    uu5Var.s();
                    int i23 = i13 >> 3;
                    c(sr9Var4, do7Var3, s1bVar4, false, bg5Var5, z7, vuVar4, null, null, qg1Var4, de0Var2, ix3Var3, gt5Var, uu5Var, (i13 & 14) | 24576 | (i13 & 112) | (i13 & 896) | (i13 & 7168) | (458752 & i23) | (3670016 & i23) | (i23 & 29360128), ((i13 >> 12) & 112) | ((i13 >> 6) & 896) | ((i13 >> 18) & 7168) | ((i10 << 12) & 57344), 1792);
                    s1bVar3 = s1bVar4;
                    z5 = z7;
                    vuVar2 = vuVar4;
                    qg1Var3 = qg1Var4;
                    ix3Var2 = ix3Var3;
                    do7Var2 = do7Var3;
                    bg5Var3 = bg5Var5;
                    sr9Var3 = sr9Var4;
                } else {
                    uu5Var.b0();
                    vuVar2 = vuVarB;
                    sr9Var3 = sr9Var2;
                    do7Var2 = do7VarA;
                    s1bVar3 = s1bVar2;
                    z5 = z2;
                    qg1Var3 = qg1Var2;
                    bg5Var3 = bg5Var2;
                    ix3Var2 = ix3Var;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: ek7
                        @Override // defpackage.ut5
                        public final Object p(Object obj2, Object obj3) {
                            ((Integer) obj3).getClass();
                            int iK = nal.K(i | 1);
                            int iK2 = nal.K(i2);
                            gk7.d(sr9Var3, do7Var2, s1bVar3, de0Var, qg1Var3, bg5Var3, z5, vuVar2, ix3Var2, gt5Var, (uu5) obj2, iK, iK2, i3);
                            return woi.a;
                        }
                    };
                }
            }
            i4 |= 196608;
            qg1Var2 = qg1Var;
            if ((1572864 & i) == 0) {
                if ((i3 & 64) == 0) {
                    bg5Var2 = bg5Var;
                    if (uu5Var.g(bg5Var2)) {
                    }
                    i4 |= i20;
                } else {
                    bg5Var2 = bg5Var;
                }
                i4 |= i20;
            } else {
                bg5Var2 = bg5Var;
            }
            i8 = i3 & 128;
            if (i8 != 0) {
                i4 |= 12582912;
                z2 = z;
            } else {
                z2 = z;
                if ((i & 12582912) == 0) {
                    if (uu5Var.h(z2)) {
                        i9 = 8388608;
                    } else {
                        i9 = 4194304;
                    }
                    i4 |= i9;
                }
            }
            if ((i & 100663296) == 0) {
                if ((i3 & 256) == 0) {
                    vuVarB = vuVar;
                    if (uu5Var.g(vuVarB)) {
                    }
                    i4 |= i21;
                } else {
                    vuVarB = vuVar;
                }
                i4 |= i21;
            } else {
                vuVarB = vuVar;
            }
            if ((i & 805306368) == 0) {
                if ((i3 & 512) == 0) {
                    i15 = 268435456;
                } else {
                    i15 = 268435456;
                }
                i4 |= i15;
            }
            if ((i2 & 6) == 0) {
                if (uu5Var.i(gt5Var)) {
                    i14 = 4;
                } else {
                    i14 = 2;
                }
                i10 = i2 | i14;
            } else {
                i10 = i2;
            }
            z3 = true;
            if ((i4 & 306783379) == 306783378) {
                z4 = true;
            } else {
                z4 = true;
            }
            if (uu5Var.Y(i4 & 1, z4)) {
                uu5Var.d0();
                if ((i & 1) != 0) {
                    if (i17 != 0) {
                        sr9Var2 = pr9.q;
                    }
                    if ((i3 & 2) != 0) {
                        i4 &= -113;
                        z6 = false;
                        do7VarA = fo7.a(0, 3, uu5Var);
                    } else {
                        z6 = false;
                    }
                    if (i19 != 0) {
                        s1bVar2 = new s1b(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                    if (i6 != 0) {
                        qg1Var2 = xe8.D;
                    }
                    i11 = i3 & 64;
                    Object obj2 = a13.a;
                    if (i11 != 0) {
                        ev3VarA = r2g.a(uu5Var);
                        zG = uu5Var.g(ev3VarA);
                        objT2 = uu5Var.T();
                        if (zG) {
                            objT2 = new vw3(ev3VarA);
                            uu5Var.t0(objT2);
                        } else {
                            objT2 = new vw3(ev3VarA);
                            uu5Var.t0(objT2);
                        }
                        i4 &= -3670017;
                        bg5Var2 = (vw3) objT2;
                    }
                    if (i8 != 0) {
                        z2 = true;
                    }
                    if ((i3 & 256) != 0) {
                        i4 &= -234881025;
                        vuVarB = dwa.b(uu5Var);
                    }
                    if ((i3 & 512) != 0) {
                        i12 = ((i4 >> 3) & 14) | 48;
                        z3 = ((i12 & 14) ^ 6) > 4 ? z6 : z6;
                        objT = uu5Var.T();
                        if (z3) {
                            objT = new ix3(new cc(do7VarA, (byte) 9));
                            uu5Var.t0(objT);
                        } else {
                            objT = new ix3(new cc(do7VarA, (byte) 9));
                            uu5Var.t0(objT);
                        }
                        boolean z9 = z2;
                        ix3Var3 = (ix3) objT;
                        sr9Var4 = sr9Var2;
                        z7 = z9;
                        i13 = i4 & (-1879048193);
                        do7Var3 = do7VarA;
                        s1bVar4 = s1bVar2;
                        qg1Var4 = qg1Var2;
                    } else {
                        sr9Var4 = sr9Var2;
                        i13 = i4;
                        do7Var3 = do7VarA;
                        s1bVar4 = s1bVar2;
                        z7 = z2;
                        qg1Var4 = qg1Var2;
                        ix3Var3 = ix3Var;
                    }
                } else {
                    if (i17 != 0) {
                        sr9Var2 = pr9.q;
                    }
                    if ((i3 & 2) != 0) {
                        i4 &= -113;
                        z6 = false;
                        do7VarA = fo7.a(0, 3, uu5Var);
                    } else {
                        z6 = false;
                    }
                    if (i19 != 0) {
                        s1bVar2 = new s1b(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                    if (i6 != 0) {
                        qg1Var2 = xe8.D;
                    }
                    i11 = i3 & 64;
                    Object obj3 = a13.a;
                    if (i11 != 0) {
                        ev3VarA = r2g.a(uu5Var);
                        zG = uu5Var.g(ev3VarA);
                        objT2 = uu5Var.T();
                        if (zG) {
                            objT2 = new vw3(ev3VarA);
                            uu5Var.t0(objT2);
                        } else {
                            objT2 = new vw3(ev3VarA);
                            uu5Var.t0(objT2);
                        }
                        i4 &= -3670017;
                        bg5Var2 = (vw3) objT2;
                    }
                    if (i8 != 0) {
                        z2 = true;
                    }
                    if ((i3 & 256) != 0) {
                        i4 &= -234881025;
                        vuVarB = dwa.b(uu5Var);
                    }
                    if ((i3 & 512) != 0) {
                        i12 = ((i4 >> 3) & 14) | 48;
                        if (((i12 & 14) ^ 6) > 4) {
                        }
                        objT = uu5Var.T();
                        if (z3) {
                            objT = new ix3(new cc(do7VarA, (byte) 9));
                            uu5Var.t0(objT);
                        } else {
                            objT = new ix3(new cc(do7VarA, (byte) 9));
                            uu5Var.t0(objT);
                        }
                        boolean z10 = z2;
                        ix3Var3 = (ix3) objT;
                        sr9Var4 = sr9Var2;
                        z7 = z10;
                        i13 = i4 & (-1879048193);
                        do7Var3 = do7VarA;
                        s1bVar4 = s1bVar2;
                        qg1Var4 = qg1Var2;
                    } else {
                        sr9Var4 = sr9Var2;
                        i13 = i4;
                        do7Var3 = do7VarA;
                        s1bVar4 = s1bVar2;
                        z7 = z2;
                        qg1Var4 = qg1Var2;
                        ix3Var3 = ix3Var;
                    }
                }
                vu vuVar5 = vuVarB;
                bg5 bg5Var6 = bg5Var2;
                uu5Var.s();
                int i24 = i13 >> 3;
                c(sr9Var4, do7Var3, s1bVar4, false, bg5Var6, z7, vuVar5, null, null, qg1Var4, de0Var2, ix3Var3, gt5Var, uu5Var, (i13 & 14) | 24576 | (i13 & 112) | (i13 & 896) | (i13 & 7168) | (458752 & i24) | (3670016 & i24) | (i24 & 29360128), ((i13 >> 12) & 112) | ((i13 >> 6) & 896) | ((i13 >> 18) & 7168) | ((i10 << 12) & 57344), 1792);
                s1bVar3 = s1bVar4;
                z5 = z7;
                vuVar2 = vuVar5;
                qg1Var3 = qg1Var4;
                ix3Var2 = ix3Var3;
                do7Var2 = do7Var3;
                bg5Var3 = bg5Var6;
                sr9Var3 = sr9Var4;
            } else {
                uu5Var.b0();
                vuVar2 = vuVarB;
                sr9Var3 = sr9Var2;
                do7Var2 = do7VarA;
                s1bVar3 = s1bVar2;
                z5 = z2;
                qg1Var3 = qg1Var2;
                bg5Var3 = bg5Var2;
                ix3Var2 = ix3Var;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: ek7
                    @Override // defpackage.ut5
                    public final Object p(Object obj4, Object obj5) {
                        ((Integer) obj5).getClass();
                        int iK = nal.K(i | 1);
                        int iK2 = nal.K(i2);
                        gk7.d(sr9Var3, do7Var2, s1bVar3, de0Var, qg1Var3, bg5Var3, z5, vuVar2, ix3Var2, gt5Var, (uu5) obj4, iK, iK2, i3);
                        return woi.a;
                    }
                };
            }
        }
        i4 |= 384;
        s1bVar2 = s1bVar;
        if ((i3 & 8) != 0) {
            i4 |= 3072;
        } else if ((i & 3072) == 0) {
            if (uu5Var.h(false)) {
                i5 = 2048;
            } else {
                i5 = 1024;
            }
            i4 |= i5;
        }
        if ((i & 24576) == 0) {
            de0Var2 = de0Var;
            if (uu5Var.g(de0Var2)) {
                i16 = 16384;
            } else {
                i16 = 8192;
            }
            i4 |= i16;
        } else {
            de0Var2 = de0Var;
        }
        i6 = i3 & 32;
        if (i6 != 0) {
            if ((196608 & i) == 0) {
                qg1Var2 = qg1Var;
                if (uu5Var.g(qg1Var2)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i4 |= i7;
            }
            if ((1572864 & i) == 0) {
                if ((i3 & 64) == 0) {
                    bg5Var2 = bg5Var;
                    if (uu5Var.g(bg5Var2)) {
                    }
                    i4 |= i20;
                } else {
                    bg5Var2 = bg5Var;
                }
                i4 |= i20;
            } else {
                bg5Var2 = bg5Var;
            }
            i8 = i3 & 128;
            if (i8 != 0) {
                i4 |= 12582912;
                z2 = z;
            } else {
                z2 = z;
                if ((i & 12582912) == 0) {
                    if (uu5Var.h(z2)) {
                        i9 = 8388608;
                    } else {
                        i9 = 4194304;
                    }
                    i4 |= i9;
                }
            }
            if ((i & 100663296) == 0) {
                if ((i3 & 256) == 0) {
                    vuVarB = vuVar;
                    if (uu5Var.g(vuVarB)) {
                    }
                    i4 |= i21;
                } else {
                    vuVarB = vuVar;
                }
                i4 |= i21;
            } else {
                vuVarB = vuVar;
            }
            if ((i & 805306368) == 0) {
                if ((i3 & 512) == 0) {
                    i15 = 268435456;
                } else {
                    i15 = 268435456;
                }
                i4 |= i15;
            }
            if ((i2 & 6) == 0) {
                if (uu5Var.i(gt5Var)) {
                    i14 = 4;
                } else {
                    i14 = 2;
                }
                i10 = i2 | i14;
            } else {
                i10 = i2;
            }
            z3 = true;
            if ((i4 & 306783379) == 306783378) {
                z4 = true;
            } else {
                z4 = true;
            }
            if (uu5Var.Y(i4 & 1, z4)) {
                uu5Var.d0();
                if ((i & 1) != 0) {
                    if (i17 != 0) {
                        sr9Var2 = pr9.q;
                    }
                    if ((i3 & 2) != 0) {
                        i4 &= -113;
                        z6 = false;
                        do7VarA = fo7.a(0, 3, uu5Var);
                    } else {
                        z6 = false;
                    }
                    if (i19 != 0) {
                        s1bVar2 = new s1b(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                    if (i6 != 0) {
                        qg1Var2 = xe8.D;
                    }
                    i11 = i3 & 64;
                    Object obj4 = a13.a;
                    if (i11 != 0) {
                        ev3VarA = r2g.a(uu5Var);
                        zG = uu5Var.g(ev3VarA);
                        objT2 = uu5Var.T();
                        if (zG) {
                            objT2 = new vw3(ev3VarA);
                            uu5Var.t0(objT2);
                        } else {
                            objT2 = new vw3(ev3VarA);
                            uu5Var.t0(objT2);
                        }
                        i4 &= -3670017;
                        bg5Var2 = (vw3) objT2;
                    }
                    if (i8 != 0) {
                        z2 = true;
                    }
                    if ((i3 & 256) != 0) {
                        i4 &= -234881025;
                        vuVarB = dwa.b(uu5Var);
                    }
                    if ((i3 & 512) != 0) {
                        i12 = ((i4 >> 3) & 14) | 48;
                        if (((i12 & 14) ^ 6) > 4) {
                        }
                        objT = uu5Var.T();
                        if (z3) {
                            objT = new ix3(new cc(do7VarA, (byte) 9));
                            uu5Var.t0(objT);
                        } else {
                            objT = new ix3(new cc(do7VarA, (byte) 9));
                            uu5Var.t0(objT);
                        }
                        boolean z11 = z2;
                        ix3Var3 = (ix3) objT;
                        sr9Var4 = sr9Var2;
                        z7 = z11;
                        i13 = i4 & (-1879048193);
                        do7Var3 = do7VarA;
                        s1bVar4 = s1bVar2;
                        qg1Var4 = qg1Var2;
                    } else {
                        sr9Var4 = sr9Var2;
                        i13 = i4;
                        do7Var3 = do7VarA;
                        s1bVar4 = s1bVar2;
                        z7 = z2;
                        qg1Var4 = qg1Var2;
                        ix3Var3 = ix3Var;
                    }
                } else {
                    if (i17 != 0) {
                        sr9Var2 = pr9.q;
                    }
                    if ((i3 & 2) != 0) {
                        i4 &= -113;
                        z6 = false;
                        do7VarA = fo7.a(0, 3, uu5Var);
                    } else {
                        z6 = false;
                    }
                    if (i19 != 0) {
                        s1bVar2 = new s1b(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                    if (i6 != 0) {
                        qg1Var2 = xe8.D;
                    }
                    i11 = i3 & 64;
                    Object obj5 = a13.a;
                    if (i11 != 0) {
                        ev3VarA = r2g.a(uu5Var);
                        zG = uu5Var.g(ev3VarA);
                        objT2 = uu5Var.T();
                        if (zG) {
                            objT2 = new vw3(ev3VarA);
                            uu5Var.t0(objT2);
                        } else {
                            objT2 = new vw3(ev3VarA);
                            uu5Var.t0(objT2);
                        }
                        i4 &= -3670017;
                        bg5Var2 = (vw3) objT2;
                    }
                    if (i8 != 0) {
                        z2 = true;
                    }
                    if ((i3 & 256) != 0) {
                        i4 &= -234881025;
                        vuVarB = dwa.b(uu5Var);
                    }
                    if ((i3 & 512) != 0) {
                        i12 = ((i4 >> 3) & 14) | 48;
                        if (((i12 & 14) ^ 6) > 4) {
                        }
                        objT = uu5Var.T();
                        if (z3) {
                            objT = new ix3(new cc(do7VarA, (byte) 9));
                            uu5Var.t0(objT);
                        } else {
                            objT = new ix3(new cc(do7VarA, (byte) 9));
                            uu5Var.t0(objT);
                        }
                        boolean z12 = z2;
                        ix3Var3 = (ix3) objT;
                        sr9Var4 = sr9Var2;
                        z7 = z12;
                        i13 = i4 & (-1879048193);
                        do7Var3 = do7VarA;
                        s1bVar4 = s1bVar2;
                        qg1Var4 = qg1Var2;
                    } else {
                        sr9Var4 = sr9Var2;
                        i13 = i4;
                        do7Var3 = do7VarA;
                        s1bVar4 = s1bVar2;
                        z7 = z2;
                        qg1Var4 = qg1Var2;
                        ix3Var3 = ix3Var;
                    }
                }
                vu vuVar6 = vuVarB;
                bg5 bg5Var7 = bg5Var2;
                uu5Var.s();
                int i25 = i13 >> 3;
                c(sr9Var4, do7Var3, s1bVar4, false, bg5Var7, z7, vuVar6, null, null, qg1Var4, de0Var2, ix3Var3, gt5Var, uu5Var, (i13 & 14) | 24576 | (i13 & 112) | (i13 & 896) | (i13 & 7168) | (458752 & i25) | (3670016 & i25) | (i25 & 29360128), ((i13 >> 12) & 112) | ((i13 >> 6) & 896) | ((i13 >> 18) & 7168) | ((i10 << 12) & 57344), 1792);
                s1bVar3 = s1bVar4;
                z5 = z7;
                vuVar2 = vuVar6;
                qg1Var3 = qg1Var4;
                ix3Var2 = ix3Var3;
                do7Var2 = do7Var3;
                bg5Var3 = bg5Var7;
                sr9Var3 = sr9Var4;
            } else {
                uu5Var.b0();
                vuVar2 = vuVarB;
                sr9Var3 = sr9Var2;
                do7Var2 = do7VarA;
                s1bVar3 = s1bVar2;
                z5 = z2;
                qg1Var3 = qg1Var2;
                bg5Var3 = bg5Var2;
                ix3Var2 = ix3Var;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: ek7
                    @Override // defpackage.ut5
                    public final Object p(Object obj6, Object obj7) {
                        ((Integer) obj7).getClass();
                        int iK = nal.K(i | 1);
                        int iK2 = nal.K(i2);
                        gk7.d(sr9Var3, do7Var2, s1bVar3, de0Var, qg1Var3, bg5Var3, z5, vuVar2, ix3Var2, gt5Var, (uu5) obj6, iK, iK2, i3);
                        return woi.a;
                    }
                };
            }
        }
        i4 |= 196608;
        qg1Var2 = qg1Var;
        if ((1572864 & i) == 0) {
            if ((i3 & 64) == 0) {
                bg5Var2 = bg5Var;
                if (uu5Var.g(bg5Var2)) {
                }
                i4 |= i20;
            } else {
                bg5Var2 = bg5Var;
            }
            i4 |= i20;
        } else {
            bg5Var2 = bg5Var;
        }
        i8 = i3 & 128;
        if (i8 != 0) {
            i4 |= 12582912;
            z2 = z;
        } else {
            z2 = z;
            if ((i & 12582912) == 0) {
                if (uu5Var.h(z2)) {
                    i9 = 8388608;
                } else {
                    i9 = 4194304;
                }
                i4 |= i9;
            }
        }
        if ((i & 100663296) == 0) {
            if ((i3 & 256) == 0) {
                vuVarB = vuVar;
                if (uu5Var.g(vuVarB)) {
                }
                i4 |= i21;
            } else {
                vuVarB = vuVar;
            }
            i4 |= i21;
        } else {
            vuVarB = vuVar;
        }
        if ((i & 805306368) == 0) {
            if ((i3 & 512) == 0) {
                i15 = 268435456;
            } else {
                i15 = 268435456;
            }
            i4 |= i15;
        }
        if ((i2 & 6) == 0) {
            if (uu5Var.i(gt5Var)) {
                i14 = 4;
            } else {
                i14 = 2;
            }
            i10 = i2 | i14;
        } else {
            i10 = i2;
        }
        z3 = true;
        if ((i4 & 306783379) == 306783378) {
            z4 = true;
        } else {
            z4 = true;
        }
        if (uu5Var.Y(i4 & 1, z4)) {
            uu5Var.d0();
            if ((i & 1) != 0) {
                if (i17 != 0) {
                    sr9Var2 = pr9.q;
                }
                if ((i3 & 2) != 0) {
                    i4 &= -113;
                    z6 = false;
                    do7VarA = fo7.a(0, 3, uu5Var);
                } else {
                    z6 = false;
                }
                if (i19 != 0) {
                    s1bVar2 = new s1b(0.0f, 0.0f, 0.0f, 0.0f);
                }
                if (i6 != 0) {
                    qg1Var2 = xe8.D;
                }
                i11 = i3 & 64;
                Object obj6 = a13.a;
                if (i11 != 0) {
                    ev3VarA = r2g.a(uu5Var);
                    zG = uu5Var.g(ev3VarA);
                    objT2 = uu5Var.T();
                    if (zG) {
                        objT2 = new vw3(ev3VarA);
                        uu5Var.t0(objT2);
                    } else {
                        objT2 = new vw3(ev3VarA);
                        uu5Var.t0(objT2);
                    }
                    i4 &= -3670017;
                    bg5Var2 = (vw3) objT2;
                }
                if (i8 != 0) {
                    z2 = true;
                }
                if ((i3 & 256) != 0) {
                    i4 &= -234881025;
                    vuVarB = dwa.b(uu5Var);
                }
                if ((i3 & 512) != 0) {
                    i12 = ((i4 >> 3) & 14) | 48;
                    if (((i12 & 14) ^ 6) > 4) {
                    }
                    objT = uu5Var.T();
                    if (z3) {
                        objT = new ix3(new cc(do7VarA, (byte) 9));
                        uu5Var.t0(objT);
                    } else {
                        objT = new ix3(new cc(do7VarA, (byte) 9));
                        uu5Var.t0(objT);
                    }
                    boolean z13 = z2;
                    ix3Var3 = (ix3) objT;
                    sr9Var4 = sr9Var2;
                    z7 = z13;
                    i13 = i4 & (-1879048193);
                    do7Var3 = do7VarA;
                    s1bVar4 = s1bVar2;
                    qg1Var4 = qg1Var2;
                } else {
                    sr9Var4 = sr9Var2;
                    i13 = i4;
                    do7Var3 = do7VarA;
                    s1bVar4 = s1bVar2;
                    z7 = z2;
                    qg1Var4 = qg1Var2;
                    ix3Var3 = ix3Var;
                }
            } else {
                if (i17 != 0) {
                    sr9Var2 = pr9.q;
                }
                if ((i3 & 2) != 0) {
                    i4 &= -113;
                    z6 = false;
                    do7VarA = fo7.a(0, 3, uu5Var);
                } else {
                    z6 = false;
                }
                if (i19 != 0) {
                    s1bVar2 = new s1b(0.0f, 0.0f, 0.0f, 0.0f);
                }
                if (i6 != 0) {
                    qg1Var2 = xe8.D;
                }
                i11 = i3 & 64;
                Object obj7 = a13.a;
                if (i11 != 0) {
                    ev3VarA = r2g.a(uu5Var);
                    zG = uu5Var.g(ev3VarA);
                    objT2 = uu5Var.T();
                    if (zG) {
                        objT2 = new vw3(ev3VarA);
                        uu5Var.t0(objT2);
                    } else {
                        objT2 = new vw3(ev3VarA);
                        uu5Var.t0(objT2);
                    }
                    i4 &= -3670017;
                    bg5Var2 = (vw3) objT2;
                }
                if (i8 != 0) {
                    z2 = true;
                }
                if ((i3 & 256) != 0) {
                    i4 &= -234881025;
                    vuVarB = dwa.b(uu5Var);
                }
                if ((i3 & 512) != 0) {
                    i12 = ((i4 >> 3) & 14) | 48;
                    if (((i12 & 14) ^ 6) > 4) {
                    }
                    objT = uu5Var.T();
                    if (z3) {
                        objT = new ix3(new cc(do7VarA, (byte) 9));
                        uu5Var.t0(objT);
                    } else {
                        objT = new ix3(new cc(do7VarA, (byte) 9));
                        uu5Var.t0(objT);
                    }
                    boolean z14 = z2;
                    ix3Var3 = (ix3) objT;
                    sr9Var4 = sr9Var2;
                    z7 = z14;
                    i13 = i4 & (-1879048193);
                    do7Var3 = do7VarA;
                    s1bVar4 = s1bVar2;
                    qg1Var4 = qg1Var2;
                } else {
                    sr9Var4 = sr9Var2;
                    i13 = i4;
                    do7Var3 = do7VarA;
                    s1bVar4 = s1bVar2;
                    z7 = z2;
                    qg1Var4 = qg1Var2;
                    ix3Var3 = ix3Var;
                }
            }
            vu vuVar7 = vuVarB;
            bg5 bg5Var8 = bg5Var2;
            uu5Var.s();
            int i26 = i13 >> 3;
            c(sr9Var4, do7Var3, s1bVar4, false, bg5Var8, z7, vuVar7, null, null, qg1Var4, de0Var2, ix3Var3, gt5Var, uu5Var, (i13 & 14) | 24576 | (i13 & 112) | (i13 & 896) | (i13 & 7168) | (458752 & i26) | (3670016 & i26) | (i26 & 29360128), ((i13 >> 12) & 112) | ((i13 >> 6) & 896) | ((i13 >> 18) & 7168) | ((i10 << 12) & 57344), 1792);
            s1bVar3 = s1bVar4;
            z5 = z7;
            vuVar2 = vuVar7;
            qg1Var3 = qg1Var4;
            ix3Var2 = ix3Var3;
            do7Var2 = do7Var3;
            bg5Var3 = bg5Var8;
            sr9Var3 = sr9Var4;
        } else {
            uu5Var.b0();
            vuVar2 = vuVarB;
            sr9Var3 = sr9Var2;
            do7Var2 = do7VarA;
            s1bVar3 = s1bVar2;
            z5 = z2;
            qg1Var3 = qg1Var2;
            bg5Var3 = bg5Var2;
            ix3Var2 = ix3Var;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: ek7
                @Override // defpackage.ut5
                public final Object p(Object obj8, Object obj9) {
                    ((Integer) obj9).getClass();
                    int iK = nal.K(i | 1);
                    int iK2 = nal.K(i2);
                    gk7.d(sr9Var3, do7Var2, s1bVar3, de0Var, qg1Var3, bg5Var3, z5, vuVar2, ix3Var2, gt5Var, (uu5) obj8, iK, iK2, i3);
                    return woi.a;
                }
            };
        }
    }

    public static final void e(sr9 sr9Var, do7 do7Var, s1b s1bVar, de0 de0Var, qg1 qg1Var, bg5 bg5Var, boolean z, vu vuVar, gt5 gt5Var, uu5 uu5Var, int i) {
        s1b s1bVar2;
        de0 de0Var2;
        qg1 qg1Var2;
        boolean z2;
        vu vuVar2;
        de0 de0Var3;
        int i2;
        s1b s1bVar3;
        qg1 qg1Var3;
        vu vuVarB;
        boolean z3;
        uu5Var.k0(-1884325601);
        int i3 = i | (uu5Var.g(sr9Var) ? 4 : 2) | (uu5Var.g(do7Var) ? 32 : 16) | 208256 | (uu5Var.g(bg5Var) ? 1048576 : 524288) | 46137344 | (uu5Var.i(gt5Var) ? 536870912 : 268435456);
        boolean z4 = true;
        if (uu5Var.Y(i3 & 1, (306783379 & i3) != 306783378)) {
            uu5Var.d0();
            if ((i & 1) == 0 || uu5Var.D()) {
                s1b s1bVar4 = new s1b(0.0f, 0.0f, 0.0f, 0.0f);
                de0Var3 = jn4.a;
                i2 = i3 & (-234938369);
                s1bVar3 = s1bVar4;
                qg1Var3 = xe8.D;
                vuVarB = dwa.b(uu5Var);
                z3 = true;
            } else {
                uu5Var.b0();
                de0Var3 = de0Var;
                qg1Var3 = qg1Var;
                z3 = z;
                i2 = i3 & (-234938369);
                s1bVar3 = s1bVar;
                vuVarB = vuVar;
            }
            uu5Var.s();
            int i4 = ((i2 >> 3) & 14) | 48;
            if ((((i4 & 14) ^ 6) <= 4 || !uu5Var.g(do7Var)) && (i4 & 6) != 4) {
                z4 = false;
            }
            Object objT = uu5Var.T();
            if (z4 || objT == a13.a) {
                objT = new ix3(new cc(do7Var, (byte) 9));
                uu5Var.t0(objT);
            }
            de0 de0Var4 = de0Var3;
            d(sr9Var, do7Var, s1bVar3, de0Var4, qg1Var3, bg5Var, z3, vuVarB, (ix3) objT, gt5Var, uu5Var, 268435454 & i2, (i2 >> 27) & 14, 0);
            qg1Var2 = qg1Var3;
            vuVar2 = vuVarB;
            de0Var2 = de0Var4;
            z2 = z3;
            s1bVar2 = s1bVar3;
        } else {
            uu5Var.b0();
            s1bVar2 = s1bVar;
            de0Var2 = de0Var;
            qg1Var2 = qg1Var;
            z2 = z;
            vuVar2 = vuVar;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new fk7(sr9Var, do7Var, s1bVar2, de0Var2, qg1Var2, bg5Var, z2, vuVar2, gt5Var, i);
        }
    }

    public static final void f(lhe lheVar, et5 et5Var, gt5 gt5Var, et5 et5Var2, et5 et5Var3, et5 et5Var4, sr9 sr9Var, uu5 uu5Var, int i) {
        sr9 sr9Var2;
        lheVar.getClass();
        et5Var.getClass();
        gt5Var.getClass();
        et5Var2.getClass();
        et5Var3.getClass();
        et5Var4.getClass();
        uu5Var.k0(-357509849);
        int i2 = i | (uu5Var.g(lheVar) ? 4 : 2) | (uu5Var.i(et5Var) ? 32 : 16) | (uu5Var.i(gt5Var) ? 256 : 128) | (uu5Var.i(et5Var2) ? 2048 : 1024) | (uu5Var.i(et5Var3) ? 16384 : 8192) | (uu5Var.i(et5Var4) ? 131072 : 65536);
        if (uu5Var.Y(i2 & 1, (599187 & i2) != 599186)) {
            String str = lheVar.U0;
            boolean z = !(str == null || xcg.X0(str));
            boolean zW0 = a7e.W0(uu5Var);
            sr9Var2 = sr9Var;
            gjg.a(ttf.f(sr9Var2, 1.0f), new z3g(16.0f, 16.0f, 16.0f, 16.0f), zW0 ? wl2.c(0.022f, -4294967296L) : wl2.c(0.012f, -72057594037927936L), 0L, 0.0f, 0.0f, h8e.c(1.0f, zW0 ? wl2.c(0.1f, -4294967296L) : wl2.c(0.09f, -72057594037927936L)), ul8.N(70363842, new pt0(et5Var, lheVar, et5Var2, et5Var3, z, et5Var4, gt5Var), uu5Var), uu5Var, 12582912, 56);
        } else {
            sr9Var2 = sr9Var;
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new t34(lheVar, et5Var, gt5Var, et5Var2, et5Var3, et5Var4, sr9Var2, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void g(mx6 mx6Var, v30 v30Var, do7 do7Var, au6 au6Var, sr9 sr9Var, uu5 uu5Var, int i) {
        uu5 uu5Var2 = uu5Var;
        mx6Var.getClass();
        v30Var.getClass();
        uu5Var2.k0(-1263478524);
        byte b2 = 2;
        int i2 = i | (uu5Var2.g(mx6Var) ? 4 : 2) | (uu5Var2.e(v30Var.ordinal()) ? 32 : 16) | (uu5Var2.g(do7Var) ? 256 : 128) | (uu5Var2.i(au6Var) ? 2048 : 1024) | (uu5Var2.g(sr9Var) ? 16384 : 8192);
        if (uu5Var2.Y(i2 & 1, (i2 & 9363) != 9362)) {
            int iB = ((k0) mx6Var).b();
            uu5Var2.f0(1272891340, Integer.valueOf(iB));
            int i3 = iB > 1 ? iB * 500 : 0;
            boolean zE = uu5Var2.e(iB);
            Object objT = uu5Var2.T();
            jy1 jy1Var = a13.a;
            if (zE || objT == jy1Var) {
                objT = new nl7(iB, b2);
                uu5Var2.t0(objT);
            }
            qx3 qx3VarB = w2b.b(i3, (et5) objT, uu5Var2, 0, 2);
            Object objT2 = uu5Var2.T();
            if (objT2 == jy1Var) {
                objT2 = bf3.a(0.0f);
                uu5Var2.t0(objT2);
            }
            yz yzVar = (yz) objT2;
            Object[] objArr = new Object[0];
            Object objT3 = uu5Var2.T();
            if (objT3 == jy1Var) {
                objT3 = new d79((byte) 23);
                uu5Var2.t0(objT3);
            }
            e4a e4aVar = (e4a) bf3.W(objArr, (et5) objT3, uu5Var2, 48);
            Object objT4 = uu5Var2.T();
            if (objT4 == jy1Var) {
                objT4 = tl8.B(Boolean.FALSE);
                uu5Var2.t0(objT4);
            }
            e4a e4aVar2 = (e4a) objT4;
            Object objT5 = uu5Var2.T();
            if (objT5 == jy1Var) {
                c4b c4bVar = new c4b(qx3VarB.p());
                uu5Var2.t0(c4bVar);
                objT5 = c4bVar;
            }
            c4b c4bVar2 = (c4b) objT5;
            int i4 = i2 << 3;
            a(qx3VarB, yzVar, c4bVar2, do7Var, (iB <= 1 || ((Boolean) e4aVar.getValue()).booleanValue() || ((Boolean) e4aVar2.getValue()).booleanValue()) ? false : true, uu5Var2, 448 | (i4 & 7168));
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9Var);
            u03.d.getClass();
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(ci7.l0);
            } else {
                uu5Var2.w0();
            }
            tl8.P(akd.y, uu5Var2, bo2VarA);
            tl8.P(akd.x, uu5Var2, scbVarM);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF0);
            Object objT6 = uu5Var2.T();
            if (objT6 == jy1Var) {
                objT6 = new vj3(e4aVar2, (byte) 19);
                uu5Var2.t0(objT6);
            }
            uu5Var2 = uu5Var2;
            k(qx3VarB, mx6Var, v30Var, au6Var, (gt5) objT6, uu5Var2, (i4 & 112) | 24576 | (i4 & 896) | (i2 & 7168));
            if (iB > 1) {
                uu5Var2.i0(-716473808);
                boolean zG = uu5Var2.g(qx3VarB) | uu5Var2.i(yzVar);
                Object objT7 = uu5Var2.T();
                byte b3 = 27;
                if (zG || objT7 == jy1Var) {
                    objT7 = new u01(c4bVar2, qx3VarB, yzVar, b3);
                    uu5Var2.t0(objT7);
                }
                et5 et5Var = (et5) objT7;
                boolean zBooleanValue = ((Boolean) e4aVar.getValue()).booleanValue();
                boolean zG2 = uu5Var2.g(e4aVar);
                Object objT8 = uu5Var2.T();
                if (zG2 || objT8 == jy1Var) {
                    objT8 = new ss5(e4aVar, b3);
                    uu5Var2.t0(objT8);
                }
                j(qx3VarB, iB, et5Var, zBooleanValue, (et5) objT8, uu5Var2, 0);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(-716309477);
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
            uu5Var2.r(false);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new kz0((Object) mx6Var, (Object) v30Var, (Object) do7Var, (Object) au6Var, (Object) sr9Var, i, (byte) 20);
        }
    }

    public static final void h(ne6 ne6Var, uu5 uu5Var, int i) {
        wh9 wh9Var;
        Integer num;
        uu5Var.k0(-944588735);
        int i2 = (uu5Var.i(ne6Var) ? 4 : 2) | i;
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            boolean zI = e77.i(ne6Var.d, "movie");
            if (zI) {
                wh9Var = wh9.t;
                num = ne6Var.f;
            } else {
                wh9Var = wh9.u;
                num = ne6Var.j;
            }
            qgl.a(e77.R(wh9Var, num, ne6Var.q, zI ? ne6Var.e : ne6Var.i, uu5Var, 0), null, v76.w(dtk.g(ttf.q(pr9.q, 26.0f, 39.0f), khd.b(5.0f)), ((pl8) uu5Var.k(sl8.a)).a.r, qt.e), s73.a, uu5Var, 1572912, 1976);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ze6(ne6Var, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003f  */
    /* JADX WARN: Code duplicated, block: B:21:0x0047  */
    /* JADX WARN: Code duplicated, block: B:22:0x004a  */
    /* JADX WARN: Code duplicated, block: B:26:0x0055  */
    /* JADX WARN: Code duplicated, block: B:27:0x0057  */
    /* JADX WARN: Code duplicated, block: B:30:0x0060  */
    /* JADX WARN: Code duplicated, block: B:32:0x0067  */
    /* JADX WARN: Code duplicated, block: B:41:0x007f  */
    /* JADX WARN: Code duplicated, block: B:43:0x0083  */
    /* JADX WARN: Code duplicated, block: B:46:0x008c  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:53:? A[RETURN, SYNTHETIC] */
    public static final void i(final et5 et5Var, final et5 et5Var2, int i, int i2, uu5 uu5Var, final int i3, final int i4) {
        int i5;
        int i6;
        int i7;
        boolean z;
        final int i8;
        final int i9;
        f0d f0dVarW;
        et5Var.getClass();
        et5Var2.getClass();
        uu5Var.k0(-148418755);
        int i10 = i3 | (uu5Var.i(et5Var) ? 4 : 2) | (uu5Var.i(et5Var2) ? 32 : 16);
        if ((i4 & 4) == 0) {
            i5 = i;
            int i11 = uu5Var.e(i5) ? 256 : 128;
            int i12 = i10 | i11;
            if ((i4 & 8) == 0) {
                i6 = i2;
                int i13 = uu5Var.e(i6) ? 2048 : 1024;
                i7 = i12 | i13;
                if ((i7 & 1171) != 1170) {
                    z = true;
                } else {
                    z = false;
                }
                if (uu5Var.Y(i7 & 1, z)) {
                    uu5Var.d0();
                    if ((i3 & 1) != 0 || uu5Var.D()) {
                        if ((i4 & 4) != 0) {
                            i7 &= -897;
                            i5 = R.string.notification_permission_title;
                        }
                        if ((i4 & 8) != 0) {
                            i7 &= -7169;
                            i6 = R.string.notification_permission_description;
                        }
                    } else {
                        uu5Var.b0();
                        if ((i4 & 4) != 0) {
                            i7 &= -897;
                        }
                        if ((i4 & 8) != 0) {
                            i7 &= -7169;
                        }
                    }
                    int i14 = i5;
                    int i15 = i6;
                    uu5Var.s();
                    qf2.a(et5Var, null, null, 0L, null, null, null, ul8.N(-1195922684, new qp5(i14, i15, et5Var, et5Var2), uu5Var), uu5Var, (i7 & 14) | 12582912, 126);
                    i9 = i14;
                    i8 = i15;
                } else {
                    uu5Var.b0();
                    i8 = i6;
                    i9 = i5;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5(et5Var2, i9, i8, i3, i4) { // from class: pha
                        public final /* synthetic */ et5 t;
                        public final /* synthetic */ int u;
                        public final /* synthetic */ int v;
                        public final /* synthetic */ byte w;

                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            this.w = i4;
                        }

                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iK = nal.K(1);
                            gk7.i(this.q, this.t, this.u, this.v, (uu5) obj, iK, this.w);
                            return woi.a;
                        }
                    };
                }
            }
            i6 = i2;
            i7 = i12 | i13;
            if ((i7 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var.Y(i7 & 1, z)) {
                uu5Var.d0();
                if ((i3 & 1) != 0) {
                    if ((i4 & 4) != 0) {
                        i7 &= -897;
                        i5 = R.string.notification_permission_title;
                    }
                    if ((i4 & 8) != 0) {
                        i7 &= -7169;
                        i6 = R.string.notification_permission_description;
                    }
                } else {
                    if ((i4 & 4) != 0) {
                        i7 &= -897;
                        i5 = R.string.notification_permission_title;
                    }
                    if ((i4 & 8) != 0) {
                        i7 &= -7169;
                        i6 = R.string.notification_permission_description;
                    }
                }
                int i16 = i5;
                int i17 = i6;
                uu5Var.s();
                qf2.a(et5Var, null, null, 0L, null, null, null, ul8.N(-1195922684, new qp5(i16, i17, et5Var, et5Var2), uu5Var), uu5Var, (i7 & 14) | 12582912, 126);
                i9 = i16;
                i8 = i17;
            } else {
                uu5Var.b0();
                i8 = i6;
                i9 = i5;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5(et5Var2, i9, i8, i3, i4) { // from class: pha
                    public final /* synthetic */ et5 t;
                    public final /* synthetic */ int u;
                    public final /* synthetic */ int v;
                    public final /* synthetic */ byte w;

                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        this.w = i4;
                    }

                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iK = nal.K(1);
                        gk7.i(this.q, this.t, this.u, this.v, (uu5) obj, iK, this.w);
                        return woi.a;
                    }
                };
            }
        }
        i5 = i;
        int i18 = i10 | i11;
        if ((i4 & 8) == 0) {
            i6 = i2;
            if (uu5Var.e(i6)) {
            }
            i7 = i18 | i13;
            if ((i7 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var.Y(i7 & 1, z)) {
                uu5Var.d0();
                if ((i3 & 1) != 0) {
                    if ((i4 & 4) != 0) {
                        i7 &= -897;
                        i5 = R.string.notification_permission_title;
                    }
                    if ((i4 & 8) != 0) {
                        i7 &= -7169;
                        i6 = R.string.notification_permission_description;
                    }
                } else {
                    if ((i4 & 4) != 0) {
                        i7 &= -897;
                        i5 = R.string.notification_permission_title;
                    }
                    if ((i4 & 8) != 0) {
                        i7 &= -7169;
                        i6 = R.string.notification_permission_description;
                    }
                }
                int i19 = i5;
                int i110 = i6;
                uu5Var.s();
                qf2.a(et5Var, null, null, 0L, null, null, null, ul8.N(-1195922684, new qp5(i19, i110, et5Var, et5Var2), uu5Var), uu5Var, (i7 & 14) | 12582912, 126);
                i9 = i19;
                i8 = i110;
            } else {
                uu5Var.b0();
                i8 = i6;
                i9 = i5;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5(et5Var2, i9, i8, i3, i4) { // from class: pha
                    public final /* synthetic */ et5 t;
                    public final /* synthetic */ int u;
                    public final /* synthetic */ int v;
                    public final /* synthetic */ byte w;

                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        this.w = i4;
                    }

                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iK = nal.K(1);
                        gk7.i(this.q, this.t, this.u, this.v, (uu5) obj, iK, this.w);
                        return woi.a;
                    }
                };
            }
        }
        i6 = i2;
        i7 = i18 | i13;
        if ((i7 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (uu5Var.Y(i7 & 1, z)) {
            uu5Var.d0();
            if ((i3 & 1) != 0) {
                if ((i4 & 4) != 0) {
                    i7 &= -897;
                    i5 = R.string.notification_permission_title;
                }
                if ((i4 & 8) != 0) {
                    i7 &= -7169;
                    i6 = R.string.notification_permission_description;
                }
            } else {
                if ((i4 & 4) != 0) {
                    i7 &= -897;
                    i5 = R.string.notification_permission_title;
                }
                if ((i4 & 8) != 0) {
                    i7 &= -7169;
                    i6 = R.string.notification_permission_description;
                }
            }
            int i111 = i5;
            int i112 = i6;
            uu5Var.s();
            qf2.a(et5Var, null, null, 0L, null, null, null, ul8.N(-1195922684, new qp5(i111, i112, et5Var, et5Var2), uu5Var), uu5Var, (i7 & 14) | 12582912, 126);
            i9 = i111;
            i8 = i112;
        } else {
            uu5Var.b0();
            i8 = i6;
            i9 = i5;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(et5Var2, i9, i8, i3, i4) { // from class: pha
                public final /* synthetic */ et5 t;
                public final /* synthetic */ int u;
                public final /* synthetic */ int v;
                public final /* synthetic */ byte w;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.w = i4;
                }

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(1);
                    gk7.i(this.q, this.t, this.u, this.v, (uu5) obj, iK, this.w);
                    return woi.a;
                }
            };
        }
    }

    public static final void j(final qx3 qx3Var, int i, final et5 et5Var, boolean z, et5 et5Var2, uu5 uu5Var, int i2) {
        Object obj;
        int i3;
        long j;
        qx3 qx3Var2 = qx3Var;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(728593573);
        int i4 = i2 | (uu5Var2.g(qx3Var2) ? 4 : 2) | (uu5Var2.e(i) ? 32 : 16) | (uu5Var2.i(et5Var) ? 256 : 128) | (uu5Var2.h(z) ? 2048 : 1024) | (uu5Var2.i(et5Var2) ? 16384 : 8192);
        if (uu5Var2.Y(i4 & 1, (i4 & 9363) != 9362)) {
            t8g t8gVar = (t8g) uu5Var2.k(w8g.a);
            long j2 = ((pl8) uu5Var2.k(sl8.a)).a.q;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
            xhd xhdVarA = uhd.a(jn4.e, xe8.E, uu5Var2, 54);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarF);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z2 = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z2) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var2, xhdVarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF0);
            ayc.k(uu5Var2, ttf.p(pr9Var, 48.0f));
            long j3 = j2;
            ee0 ee0Var = new ee0(5.0f, true, new ds());
            Object objT = uu5Var2.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = new md9((byte) 5);
                uu5Var2.t0(objT);
            }
            sr9 sr9VarA = a8e.a(pr9Var, (gt5) objT);
            jy1 jy1Var2 = jy1Var;
            xhd xhdVarA2 = uhd.a(ee0Var, xe8.D, uu5Var2, 6);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarA);
            uu5Var2.m0();
            pr9 pr9Var2 = pr9Var;
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, xhdVarA2);
            tl8.P(e00Var2, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF1);
            uu5Var2.i0(1414343589);
            int i5 = 0;
            while (i5 < i) {
                final boolean z3 = i5 == ((c4b) qx3Var2.e.u).h() % i;
                final long j4 = j3;
                jy1Var2 = jy1Var2;
                pr9 pr9Var3 = pr9Var2;
                sr9 sr9VarW = v76.w(dtk.g(ttf.q(pr9Var3, ((cf4) b00.a(z3 ? 24.0f : 6.0f, ayc.o0(200, 0, null, 6), "reelDot", uu5Var2, 384, 8).getValue()).q, 6.0f), khd.a), t8gVar.c, qt.e);
                boolean zH = uu5Var2.h(z3) | ((i4 & 14) == 4) | uu5Var2.f(j4) | ((i4 & 896) == 256);
                Object objT2 = uu5Var2.T();
                if (zH || objT2 == jy1Var2) {
                    i3 = i4;
                    obj = new gt5() { // from class: qi9
                        @Override // defpackage.gt5
                        public final Object j(Object obj2) {
                            ph4 ph4Var = (ph4) obj2;
                            ph4Var.getClass();
                            if (z3) {
                                qx3 qx3Var3 = qx3Var;
                                if (((c4b) qx3Var3.e.u).h() == qx3Var3.p()) {
                                    float fFloatValue = ((Number) et5Var.b()).floatValue() * Float.intBitsToFloat((int) (ph4Var.i() >> 32));
                                    float fIntBitsToFloat = Float.intBitsToFloat((int) (ph4Var.i() & 4294967295L));
                                    ph4.H0(ph4Var, j4, 0L, (((long) Float.floatToRawIntBits(fFloatValue)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L), 0.0f, null, 0, 122);
                                }
                            }
                            return woi.a;
                        }
                    };
                    j = j4;
                    uu5Var2.t0(obj);
                } else {
                    i3 = i4;
                    obj = objT2;
                    j = j4;
                }
                tn1.a(0, uu5Var2, bv3.r(sr9VarW, (gt5) obj));
                i5++;
                qx3Var2 = qx3Var;
                i4 = i3;
                t8gVar = t8gVar;
                pr9Var2 = pr9Var3;
                j3 = j;
            }
            uu5Var2.r(false);
            uu5Var2.r(true);
            ick.g(et5Var2, ttf.p(pr9Var2, 48.0f), false, null, null, null, ul8.N(1554054823, new x10((byte) 10, z), uu5Var2), uu5Var, ((i4 >> 12) & 14) | 1572912, 60);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new sg2(qx3Var, i, et5Var, z, et5Var2, i2);
        }
    }

    public static final void k(qx3 qx3Var, mx6 mx6Var, v30 v30Var, au6 au6Var, gt5 gt5Var, uu5 uu5Var, int i) {
        int i2;
        uu5Var.k0(1554927837);
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(qx3Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.g(mx6Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.e(v30Var.ordinal()) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var.i(au6Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= uu5Var.i(gt5Var) ? 16384 : 8192;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 9363) != 9362)) {
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                objT = jn4.B(uu5Var);
                uu5Var.t0(objT);
            }
            qt.a(ttf.f(pr9.q, 1.0f), null, ul8.N(-1534145101, new mi9((Object) gt5Var, (Object) qx3Var, (Object) mx6Var, (Object) v30Var, (Object) au6Var, objT, (byte) 0), uu5Var), uu5Var, 3078, 6);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new mz0((Object) qx3Var, (Object) mx6Var, (Object) v30Var, (qt5) au6Var, (Object) gt5Var, i, (byte) 3);
        }
    }

    public static final void l(kj9 kj9Var, v30 v30Var, et5 et5Var, et5 et5Var2, uu5 uu5Var, int i) {
        String strT;
        String str;
        w1 w1Var;
        long jC;
        boolean z;
        String strR0;
        String strT2;
        uu5Var.k0(938289722);
        int i2 = i | (uu5Var.g(kj9Var) ? 4 : 2) | (uu5Var.e(v30Var.ordinal()) ? 32 : 16) | (uu5Var.i(et5Var) ? 256 : 128) | (uu5Var.i(et5Var2) ? 2048 : 1024);
        if (uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            gj9 gj9Var = kj9Var.a;
            String strX0 = xg7.x0(gj9Var.a, gj9Var.g, uu5Var);
            String strA = x7g.a(xg7.y0(gj9Var.b, "EEEE, MMM d, yyyy", "yMMMEEEEd"));
            uu5Var.i0(-1987020713);
            int i3 = kj9Var.d;
            int i4 = kj9Var.e;
            Integer numValueOf = Integer.valueOf(i3);
            if (i3 <= 0) {
                numValueOf = null;
            }
            if (i4 == 1) {
                uu5Var.i0(-2094584769);
                ne6 ne6Var = (ne6) ql2.K0(kj9Var.g);
                String strC0 = xg7.C0(ne6Var, v30Var, uu5Var);
                String str2 = ne6Var.d;
                int size = gj9Var.c.size();
                if (e77.i(str2, "movie") || ne6Var.a()) {
                    uu5Var.i0(1733557002);
                    String strD0 = ual.d0(R.string.media_type_movie, uu5Var);
                    Integer num = ne6Var.h;
                    strR0 = ql2.R0(ze0.M0(new String[]{strD0, num != null ? String.valueOf(num.intValue()) : null}), " · ", null, null, null, 62);
                    uu5Var.r(false);
                } else if (size == 1) {
                    uu5Var.i0(1733558472);
                    strR0 = xg7.k0(ne6Var, uu5Var);
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(1733566026);
                    String strV = ual.V(R.plurals.streak_episode_count, size, new Object[]{Integer.valueOf(size)}, uu5Var);
                    if (numValueOf == null) {
                        uu5Var.i0(-2094100209);
                        uu5Var.r(false);
                        strT2 = null;
                    } else {
                        uu5Var.i0(-2094100208);
                        strT2 = lyb.t(numValueOf.intValue(), 2, 0, uu5Var, true);
                        uu5Var.r(false);
                    }
                    strR0 = ql2.R0(ze0.M0(new String[]{strV, strT2}), " · ", null, null, null, 62);
                    uu5Var.r(false);
                }
                if (strR0 == null || numValueOf == null || size <= 1 || e77.i(str2, "movie") || ne6Var.a()) {
                    uu5Var.i0(-2093660659);
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(-2093807847);
                    strR0 = xg7.G0(new String[]{ual.V(R.plurals.streak_episode_count, size, new Object[]{Integer.valueOf(size)}, uu5Var), lyb.t(numValueOf.intValue(), 2, 4, uu5Var, false)}, uu5Var);
                    uu5Var.r(false);
                }
                w1Var = new w1((Object) xg7.G0(new String[]{strC0, strR0}, uu5Var), (Object) ul8.N(-943252704, new df2(strC0, (byte) 9), uu5Var), (Object) null, (byte) 24);
                uu5Var.r(false);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-2093189397);
                uu5Var.r(false);
                String strV2 = ual.V(R.plurals.stats_titles_plural, i4, new Object[]{String.valueOf(i4)}, uu5Var);
                if (numValueOf == null) {
                    uu5Var.i0(-2093037777);
                    uu5Var.r(false);
                    strT = null;
                } else {
                    uu5Var.i0(-2093037776);
                    strT = lyb.t(numValueOf.intValue(), 2, 0, uu5Var, true);
                    uu5Var.r(false);
                }
                List listM0 = ze0.M0(new String[]{strV2, strT});
                if (numValueOf == null) {
                    uu5Var.i0(-2092930083);
                    uu5Var.r(false);
                    str = null;
                } else {
                    uu5Var.i0(-2092930082);
                    String strT3 = lyb.t(numValueOf.intValue(), 2, 4, uu5Var, false);
                    uu5Var.r(false);
                    str = strT3;
                }
                String[] strArr = (String[]) ((ArrayList) ze0.M0(new String[]{strV2, str})).toArray(new String[0]);
                w1 w1Var2 = new w1((Object) xg7.G0((String[]) Arrays.copyOf(strArr, strArr.length), uu5Var), (Object) ul8.N(506420421, new sd(listM0, (byte) 2), uu5Var), (Object) ul8.N(-1125067914, new pi9(kj9Var), uu5Var), (byte) 24);
                uu5Var.r(false);
                w1Var = w1Var2;
            }
            String strG0 = xg7.G0(new String[]{strX0, strA, (String) w1Var.t}, uu5Var);
            Object objT = uu5Var.T();
            Object obj = a13.a;
            if (objT == obj) {
                objT = tb2.h(uu5Var);
            }
            c3a c3aVar = (c3a) objT;
            et5 et5VarA = ki9.a(c3aVar, uu5Var);
            egc egcVar = sl8.a;
            boolean z2 = rn3.I(((pl8) uu5Var.k(egcVar)).a.n) < 0.5f;
            boolean zG = ((i2 & 896) == 256) | uu5Var.g(et5VarA);
            Object objT2 = uu5Var.T();
            if (zG || objT2 == obj) {
                objT2 = new tf(et5Var, et5VarA, (byte) 1);
                uu5Var.t0(objT2);
            }
            pr9 pr9Var = pr9.q;
            sr9 sr9VarH = b3.h(24.0f, 24.0f, 24.0f, 24.0f, ttf.f(ick.Z(pr9Var, (gt5) objT2), 1.0f));
            egc egcVar2 = w8g.a;
            long j = ((t8g) uu5Var.k(egcVar2)).n;
            dl6 dl6Var = qt.e;
            sr9 sr9VarW = v76.w(sr9VarH, j, dl6Var);
            long jC2 = 0;
            if (z2) {
                uu5Var.i0(-246669614);
                jC = wl2.c(0.1f, ((pl8) uu5Var.k(egcVar)).a.a);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-246668475);
                uu5Var.r(false);
                jC = 0;
            }
            sr9 sr9VarW2 = v76.w(sr9VarW, jC, dl6Var);
            if (z2) {
                uu5Var.i0(-246666715);
            } else {
                uu5Var.i0(-246665011);
                jC2 = wl2.c(0.1f, ((pl8) uu5Var.k(egcVar)).a.q);
            }
            uu5Var.r(false);
            sr9 sr9VarP = ayc.p(ual.d(sr9VarW2, 1.0f, jC2, new z3g(24.0f, 24.0f, 24.0f, 24.0f)), c3aVar, null, false, null, null, et5Var2, 28);
            boolean zG2 = uu5Var.g(strG0) | ((i2 & 7168) == 2048);
            Object objT3 = uu5Var.T();
            if (zG2 || objT3 == obj) {
                objT3 = new qb((byte) 2, et5Var2, strG0);
                uu5Var.t0(objT3);
            }
            sr9 sr9VarF0 = leg.F0(a8e.a(sr9VarP, (gt5) objT3), 8.0f);
            be0 be0Var = jn4.c;
            pg1 pg1Var = xe8.G;
            bo2 bo2VarA = zn2.a(be0Var, pg1Var, uu5Var, 0);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarF0);
            u03.d.getClass();
            uu5Var.m0();
            boolean z3 = uu5Var.T;
            et5 et5Var3 = ci7.l0;
            if (z3) {
                uu5Var.l(et5Var3);
            } else {
                uu5Var.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var, bo2VarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var, scbVarM);
            Integer numValueOf2 = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var, numValueOf2);
            tl8.K(uu5Var);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var, sr9VarF1);
            sr9 sr9VarW3 = v76.w(b3.h(16.0f, 16.0f, 16.0f, 16.0f, d26.f(1.7777778f, ttf.f(pr9Var, 1.0f), false)), ((t8g) uu5Var.k(egcVar2)).c, dl6Var);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var, sr9VarW3);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(et5Var3);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, wa9VarC);
            tl8.P(e00Var2, uu5Var, scbVarM2);
            tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF2);
            zr4.h(kj9Var.h, null, ttf.d(pr9Var, 1.0f), uu5Var, 432);
            uu5Var.r(true);
            sr9 sr9VarI0 = leg.I0(8.0f, 12.0f, 8.0f, 8.0f, ttf.f(pr9Var, 1.0f));
            xhd xhdVarA = uhd.a(new ee0(12.0f, true, new ds()), xe8.E, uu5Var, 54);
            int iHashCode3 = Long.hashCode(uu5Var.U);
            scb scbVarM3 = uu5Var.m();
            sr9 sr9VarF3 = v7h.f0(uu5Var, sr9VarI0);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(et5Var3);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, xhdVarA);
            tl8.P(e00Var2, uu5Var, scbVarM3);
            tb2.x(iHashCode3, uu5Var, e00Var3, uu5Var);
            sr9 sr9VarJ = ttf.j(bvc.h(uu5Var, sr9VarF3, e00Var4, 1.0f, true), 48.0f, 0.0f, 2);
            bo2 bo2VarA2 = zn2.a(new ee0(2.0f, true, new ds()), pg1Var, uu5Var, 6);
            int iHashCode4 = Long.hashCode(uu5Var.U);
            scb scbVarM4 = uu5Var.m();
            sr9 sr9VarF4 = v7h.f0(uu5Var, sr9VarJ);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(et5Var3);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, bo2VarA2);
            tl8.P(e00Var2, uu5Var, scbVarM4);
            tb2.x(iHashCode4, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF4);
            r4h.b(strX0, null, ((pl8) uu5Var.k(egcVar)).a.q, null, qt.D(22), null, po5.A, 0L, null, null, qt.D(27), 0, false, 0, 0, null, null, uu5Var, 1597440, 48, 260010);
            ((cz2) w1Var.u).g(do2.a, uu5Var, 6);
            uu5Var.r(true);
            cz2 cz2Var = (cz2) w1Var.v;
            if (cz2Var == null) {
                uu5Var.i0(-1072404007);
                z = false;
            } else {
                z = false;
                bvc.r(uu5Var, 1766521640, 0, cz2Var, uu5Var);
            }
            uu5Var.r(z);
            uu5Var.r(true);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new pm5((byte) 8, i, (Object) kj9Var, (Object) v30Var, (Object) et5Var, (Object) et5Var2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0074  */
    /* JADX WARN: Code duplicated, block: B:35:0x0083  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object m(ss7 ss7Var, ja3 ja3Var) throws Throwable {
        zs7 zs7Var;
        ss7 ss7Var2;
        o1d o1dVar;
        Throwable th;
        ms7 ms7Var;
        ms7 ms7Var2;
        if (ja3Var instanceof zs7) {
            zs7Var = (zs7) ja3Var;
            int i = zs7Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                zs7Var.y = i - Integer.MIN_VALUE;
            } else {
                zs7Var = new zs7(ja3Var);
            }
        } else {
            zs7Var = new zs7(ja3Var);
        }
        Object obj = zs7Var.x;
        int i2 = zs7Var.y;
        woi woiVar = woi.a;
        if (i2 != 0) {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            o1dVar = zs7Var.w;
            ss7Var2 = zs7Var.v;
            try {
                d26.N(obj);
                ms7Var2 = (ms7) o1dVar.q;
                if (ms7Var2 != null) {
                    ss7Var2.f(ms7Var2);
                }
                return woiVar;
            } catch (Throwable th2) {
                th = th2;
                ms7Var = (ms7) o1dVar.q;
                if (ms7Var != null) {
                    ss7Var2.f(ms7Var);
                }
                throw th;
            }
        }
        d26.N(obj);
        if (ss7Var.i.compareTo(ds7.v) >= 0) {
            return woiVar;
        }
        o1d o1dVar2 = new o1d();
        try {
            zs7Var.v = ss7Var;
            zs7Var.w = o1dVar2;
            zs7Var.y = 1;
            fy1 fy1Var = new fy1(1, ayc.J(zs7Var));
            fy1Var.w();
            at7 at7Var = new at7(fy1Var);
            o1dVar2.q = at7Var;
            ss7Var.a(at7Var);
            Object objT = fy1Var.t();
            jc3 jc3Var = jc3.q;
            if (objT == jc3Var) {
                return jc3Var;
            }
            ss7Var2 = ss7Var;
            o1dVar = o1dVar2;
            ms7Var2 = (ms7) o1dVar.q;
            if (ms7Var2 != null) {
                ss7Var2.f(ms7Var2);
            }
            return woiVar;
        } catch (Throwable th3) {
            ss7Var2 = ss7Var;
            o1dVar = o1dVar2;
            th = th3;
            ms7Var = (ms7) o1dVar.q;
            if (ms7Var != null) {
                ss7Var2.f(ms7Var);
            }
            throw th;
        }
    }

    public static qd8 n(qd8 qd8Var, qd8 qd8Var2) {
        if (qd8Var != null) {
            rd8 rd8Var = qd8Var.a;
            if (!qd8Var.c()) {
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                int i = 0;
                while (i < qd8Var2.a.a.size() + rd8Var.a.size()) {
                    Locale localeB = i < rd8Var.a.size() ? qd8Var.b(i) : qd8Var2.b(i - rd8Var.a.size());
                    if (localeB != null) {
                        linkedHashSet.add(localeB);
                    }
                    i++;
                }
                return qd8.e(new LocaleList((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()])));
            }
        }
        return qd8.b;
    }

    public static float o(float f, float f2, float f3, float f4, float f5) {
        return E(f, f2, Math.max(0.0f, Math.min(1.0f, f3 == f4 ? 0.0f : (f5 - f3) / (f4 - f3))));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object p(omb ombVar, o0h o0hVar, ja3 ja3Var) {
        dg8 dg8Var;
        if (ja3Var instanceof dg8) {
            dg8Var = (dg8) ja3Var;
            int i = dg8Var.w;
            if ((i & Integer.MIN_VALUE) != 0) {
                dg8Var.w = i - Integer.MIN_VALUE;
            } else {
                dg8Var = new dg8(ja3Var);
            }
        } else {
            dg8Var = new dg8(ja3Var);
        }
        Object obj = dg8Var.v;
        int i2 = dg8Var.w;
        ja3 ja3Var2 = null;
        if (i2 == 0) {
            d26.N(obj);
            iw1 iw1Var = new iw1((byte) 16, ja3Var2, (Object) ombVar, (Object) o0hVar);
            dg8Var.w = 1;
            Object objQ = bv3.q(dg8Var, iw1Var);
            jc3 jc3Var = jc3.q;
            if (objQ == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    public static final boolean q(int i, int i2) {
        return i == i2;
    }

    public static ybb r(List list, ea8 ea8Var, ea8 ea8Var2) {
        list.getClass();
        ea8Var2.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            wu3 wu3Var = (wu3) obj;
            if (wu3Var.a.compareTo(ea8Var) >= 0 && wu3Var.a.compareTo(ea8Var2) <= 0) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        int i = 0;
        int iB = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            iB += ((wu3) obj2).b();
        }
        int size2 = arrayList.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size2) {
            Object obj3 = arrayList.get(i4);
            i4++;
            i3 += ((wu3) obj3).d;
        }
        int size3 = arrayList.size();
        int i5 = 0;
        while (i5 < size3) {
            Object obj4 = arrayList.get(i5);
            i5++;
            i += ((wu3) obj4).e;
        }
        return new ybb(iB, i3, i);
    }

    public static final String s(nv9 nv9Var) {
        nv9Var.getClass();
        return (String) nv9Var.v.get(zs6.u);
    }

    public static final jw6 t() {
        jw6 jw6Var = a;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Filled.Link", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVarI = tb2.i(3.9f, 12.0f);
        q6bVarI.e(0.0f, -1.71f, 1.39f, -3.1f, 3.1f, -3.1f);
        q6bVarI.g(4.0f);
        q6bVarI.h(11.0f, 7.0f);
        q6bVarI.h(7.0f, 7.0f);
        q6bVarI.e(-2.76f, 0.0f, -5.0f, 2.24f, -5.0f, 5.0f);
        q6bVarI.m(2.24f, 5.0f, 5.0f, 5.0f);
        q6bVarI.g(4.0f);
        q6bVarI.o(-1.9f);
        q6bVarI.h(7.0f, 15.1f);
        q6bVarI.e(-1.71f, 0.0f, -3.1f, -1.39f, -3.1f, -3.1f);
        q6bVarI.c();
        q6bVarI.j(8.0f, 13.0f);
        q6bVarI.g(8.0f);
        q6bVarI.o(-2.0f);
        ee6.o(q6bVarI, 8.0f, 11.0f, 2.0f);
        cg5.B(q6bVarI, 17.0f, 7.0f, -4.0f, 1.9f);
        q6bVarI.g(4.0f);
        q6bVarI.e(1.71f, 0.0f, 3.1f, 1.39f, 3.1f, 3.1f);
        q6bVarI.m(-1.39f, 3.1f, -3.1f, 3.1f);
        q6bVarI.g(-4.0f);
        q6bVarI.h(13.0f, 17.0f);
        q6bVarI.g(4.0f);
        q6bVarI.e(2.76f, 0.0f, 5.0f, -2.24f, 5.0f, -5.0f);
        q6bVarI.m(-2.24f, -5.0f, -5.0f, -5.0f);
        q6bVarI.c();
        iw6.a(iw6Var, q6bVarI.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        a = jw6VarB;
        return jw6VarB;
    }

    public static final int u(k2b k2bVar) {
        return (int) (k2bVar.e == dsa.q ? k2bVar.i() & 4294967295L : k2bVar.i() >> 32);
    }

    public static String v(String str) {
        if (xcg.X0(str)) {
            return null;
        }
        String strV1 = xcg.v1(xcg.v1(str, '#'), '?');
        String strS1 = xcg.s1('.', xcg.s1('/', strV1, strV1), "");
        if (xcg.X0(strS1)) {
            return null;
        }
        String lowerCase = strS1.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        String str2 = (String) im9.a.get(lowerCase);
        return str2 == null ? MimeTypeMap.getSingleton().getMimeTypeFromExtension(lowerCase) : str2;
    }

    public static final jw6 w() {
        jw6 jw6Var = b;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Filled.Notifications", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVarI = tb2.i(12.0f, 22.0f);
        q6bVarI.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        q6bVarI.g(-4.0f);
        q6bVarI.e(0.0f, 1.1f, 0.89f, 2.0f, 2.0f, 2.0f);
        q6bVarI.c();
        q6bVarI.j(18.0f, 16.0f);
        q6bVarI.o(-5.0f);
        q6bVarI.e(0.0f, -3.07f, -1.64f, -5.64f, -4.5f, -6.32f);
        q6bVarI.h(13.5f, 4.0f);
        q6bVarI.e(0.0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f);
        q6bVarI.m(-1.5f, 0.67f, -1.5f, 1.5f);
        q6bVarI.o(0.68f);
        q6bVarI.d(7.63f, 5.36f, 6.0f, 7.92f, 6.0f, 11.0f);
        q6bVarI.o(5.0f);
        q6bVarI.i(-2.0f, 2.0f);
        q6bVarI.o(1.0f);
        q6bVarI.g(16.0f);
        q6bVarI.o(-1.0f);
        q6bVarI.i(-2.0f, -2.0f);
        q6bVarI.c();
        iw6.a(iw6Var, q6bVarI.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        b = jw6VarB;
        return jw6VarB;
    }

    public static final int x(zr9 zr9Var) {
        zr9Var.getClass();
        return zr9Var.ordinal() + 1;
    }

    public static final jw6 y() {
        jw6 jw6Var = d;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("AutoMirrored.Filled.OpenInNew", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVar = new q6b();
        q6bVar.j(19.0f, 19.0f);
        q6bVar.f(5.0f);
        q6bVar.n(5.0f);
        q6bVar.g(7.0f);
        q6bVar.n(3.0f);
        q6bVar.f(5.0f);
        q6bVar.e(-1.11f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        q6bVar.o(14.0f);
        q6bVar.e(0.0f, 1.1f, 0.89f, 2.0f, 2.0f, 2.0f);
        q6bVar.g(14.0f);
        q6bVar.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        q6bVar.o(-7.0f);
        q6bVar.g(-2.0f);
        q6bVar.o(7.0f);
        q6bVar.c();
        q6bVar.j(14.0f, 3.0f);
        q6bVar.o(2.0f);
        q6bVar.g(3.59f);
        q6bVar.i(-9.83f, 9.83f);
        q6bVar.i(1.41f, 1.41f);
        q6bVar.h(19.0f, 6.41f);
        q6bVar.n(10.0f);
        q6bVar.g(2.0f);
        q6bVar.n(3.0f);
        q6bVar.g(-7.0f);
        q6bVar.c();
        iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        d = jw6VarB;
        return jw6VarB;
    }

    public static final jw6 z() {
        jw6 jw6Var = e;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Outlined.Palette", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVarI = tb2.i(12.0f, 22.0f);
        q6bVarI.d(6.49f, 22.0f, 2.0f, 17.51f, 2.0f, 12.0f);
        q6bVarI.l(6.49f, 2.0f, 12.0f, 2.0f);
        q6bVarI.m(10.0f, 4.04f, 10.0f, 9.0f);
        q6bVarI.e(0.0f, 3.31f, -2.69f, 6.0f, -6.0f, 6.0f);
        q6bVarI.g(-1.77f);
        q6bVarI.e(-0.28f, 0.0f, -0.5f, 0.22f, -0.5f, 0.5f);
        q6bVarI.e(0.0f, 0.12f, 0.05f, 0.23f, 0.13f, 0.33f);
        q6bVarI.e(0.41f, 0.47f, 0.64f, 1.06f, 0.64f, 1.67f);
        q6bVarI.d(14.5f, 20.88f, 13.38f, 22.0f, 12.0f, 22.0f);
        q6bVarI.c();
        q6bVarI.j(12.0f, 4.0f);
        q6bVarI.e(-4.41f, 0.0f, -8.0f, 3.59f, -8.0f, 8.0f);
        q6bVarI.m(3.59f, 8.0f, 8.0f, 8.0f);
        q6bVarI.e(0.28f, 0.0f, 0.5f, -0.22f, 0.5f, -0.5f);
        q6bVarI.e(0.0f, -0.16f, -0.08f, -0.28f, -0.14f, -0.35f);
        q6bVarI.e(-0.41f, -0.46f, -0.63f, -1.05f, -0.63f, -1.65f);
        q6bVarI.e(0.0f, -1.38f, 1.12f, -2.5f, 2.5f, -2.5f);
        q6bVarI.f(16.0f);
        q6bVarI.e(2.21f, 0.0f, 4.0f, -1.79f, 4.0f, -4.0f);
        q6bVarI.d(20.0f, 7.14f, 16.41f, 4.0f, 12.0f, 4.0f);
        q6bVarI.c();
        iw6.a(iw6Var, q6bVarI.a, 0, h1gVar);
        h1g h1gVar2 = new h1g(-72057594037927936L);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new x6b(6.5f, 11.5f));
        arrayList.add(new f7b(-1.5f, 0.0f));
        arrayList.add(new b7b(1.5f, 1.5f, 0.0f, true, true, 3.0f, 0.0f));
        arrayList.add(new b7b(1.5f, 1.5f, 0.0f, true, true, -3.0f, 0.0f));
        iw6.a(iw6Var, arrayList, 0, h1gVar2);
        h1g h1gVar3 = new h1g(-72057594037927936L);
        ArrayList arrayList2 = new ArrayList(32);
        arrayList2.add(new x6b(9.5f, 7.5f));
        arrayList2.add(new f7b(-1.5f, 0.0f));
        arrayList2.add(new b7b(1.5f, 1.5f, 0.0f, true, true, 3.0f, 0.0f));
        arrayList2.add(new b7b(1.5f, 1.5f, 0.0f, true, true, -3.0f, 0.0f));
        iw6.a(iw6Var, arrayList2, 0, h1gVar3);
        h1g h1gVar4 = new h1g(-72057594037927936L);
        ArrayList arrayList3 = new ArrayList(32);
        arrayList3.add(new x6b(14.5f, 7.5f));
        arrayList3.add(new f7b(-1.5f, 0.0f));
        arrayList3.add(new b7b(1.5f, 1.5f, 0.0f, true, true, 3.0f, 0.0f));
        arrayList3.add(new b7b(1.5f, 1.5f, 0.0f, true, true, -3.0f, 0.0f));
        iw6.a(iw6Var, arrayList3, 0, h1gVar4);
        h1g h1gVar5 = new h1g(-72057594037927936L);
        ArrayList arrayList4 = new ArrayList(32);
        arrayList4.add(new x6b(17.5f, 11.5f));
        arrayList4.add(new f7b(-1.5f, 0.0f));
        arrayList4.add(new b7b(1.5f, 1.5f, 0.0f, true, true, 3.0f, 0.0f));
        arrayList4.add(new b7b(1.5f, 1.5f, 0.0f, true, true, -3.0f, 0.0f));
        iw6.a(iw6Var, arrayList4, 0, h1gVar5);
        jw6 jw6VarB = iw6Var.b();
        e = jw6VarB;
        return jw6VarB;
    }
}
