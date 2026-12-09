package defpackage;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.graphics.Point;
import android.graphics.Rect;
import android.inputmethodservice.InputMethodService;
import android.os.Build;
import android.view.Display;
import android.view.WindowManager;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Currency;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class bgd implements dgd, h6g, f2h, fnd, xak, qnb, sk9, x54 {
    public static final vbd O;
    public static final bgd P;
    public final /* synthetic */ byte q;
    public static final bgd t = new bgd(0);
    public static final bgd u = new bgd(1);
    public static final bgd v = new bgd(2);
    public static final vm4 w = new vm4(12);
    public static final vm4 x = new vm4(13);
    public static final vm4 y = new vm4(14);
    public static final vm4 z = new vm4(15);
    public static final vm4 A = new vm4(16);
    public static final bgd B = new bgd(4);
    public static final /* synthetic */ bgd C = new bgd(5);
    public static final bgd D = new bgd(9);
    public static final bgd E = new bgd(10);
    public static final bgd F = new bgd(11);
    public static final bgd G = new bgd(12);
    public static final bgd H = new bgd(13);
    public static final bgd I = new bgd(14);
    public static final vm4 J = new vm4(22);
    public static final vm4 K = new vm4(23);
    public static final vbd L = new vbd((byte) 21);
    public static final bgd M = new bgd(17);
    public static final bgd N = new bgd(18);
    public static final bgd Q = new bgd(22);
    public static final bgd R = new bgd(24);
    public static final bgd S = new bgd(25);

    static {
        byte b = 21;
        O = new vbd(b);
        P = new bgd(b);
    }

    public /* synthetic */ bgd(byte b) {
        this.q = b;
    }

    public static boolean A(gfj gfjVar) {
        String str;
        gfjVar.getClass();
        return (!e77.i(gfjVar.a, "movie") || gfjVar.b == null || (str = gfjVar.i) == null || xcg.X0(str)) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x007e  */
    public static ArrayList B(long j, List list) {
        byte b;
        Long l;
        Integer numH0;
        Object acdVar;
        ArrayList arrayListW = tb2.w(list);
        Iterator it = list.iterator();
        while (true) {
            b = 2;
            if (!it.hasNext()) {
                break;
            }
            fqf fqfVar = (fqf) it.next();
            String str = fqfVar.l;
            k3b k3bVar = null;
            if (str != null) {
                List listM1 = xcg.m1(str, new String[]{"/"}, 6);
                if (listM1.size() != 3 || (numH0 = edg.H0((String) listM1.get(0))) == null) {
                    l = null;
                } else {
                    int iIntValue = numH0.intValue();
                    Integer numH1 = edg.H0((String) listM1.get(1));
                    if (numH1 != null) {
                        int iIntValue2 = numH1.intValue();
                        Integer numH2 = edg.H0((String) listM1.get(2));
                        if (numH2 != null) {
                            try {
                                acdVar = Long.valueOf(new ea8(numH2.intValue(), iIntValue, iIntValue2).q.toEpochDay());
                            } catch (Throwable th) {
                                acdVar = new acd(th);
                            }
                            if (acdVar instanceof acd) {
                                acdVar = null;
                            }
                            l = (Long) acdVar;
                        } else {
                            l = null;
                        }
                    } else {
                        l = null;
                    }
                }
            } else {
                l = null;
            }
            if (l != null) {
                long jLongValue = j - l.longValue();
                if (0 <= jLongValue && jLongValue <= 30) {
                    k3bVar = new k3b(fqfVar, l);
                }
            }
            if (k3bVar != null) {
                arrayListW.add(k3bVar);
            }
        }
        List listN1 = ql2.n1(arrayListW, new y8f(b));
        ArrayList arrayList = new ArrayList(rl2.t0(listN1, 10));
        Iterator it2 = listN1.iterator();
        while (it2.hasNext()) {
            arrayList.add((fqf) ((k3b) it2.next()).q);
        }
        return arrayList;
    }

    public static String C(Object... objArr) {
        return wj7.X(edg.v0("v1|tracklogs|".concat(ze0.U0(62, objArr))));
    }

    public static String D(List list) {
        ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(b0((gfj) it.next()));
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (!e77.i((String) obj, "unknown")) {
                arrayList2.add(obj);
            }
        }
        String str = (String) ql2.U0(arrayList2);
        return str == null ? "unknown" : str;
    }

    public static List E(List list) {
        ArrayList arrayListW = tb2.w(list);
        for (Object obj : list) {
            fqf fqfVar = (fqf) obj;
            if (e77.i(fqfVar.q, "ended")) {
                Integer num = fqfVar.n;
                int iIntValue = num != null ? num.intValue() : 0;
                if (20 <= iIntValue && iIntValue < 101) {
                    Double dV = v(fqfVar);
                    if ((dV != null ? dV.doubleValue() : 0.0d) >= 8.0d) {
                        arrayListW.add(obj);
                    }
                }
            }
        }
        return ql2.n1(arrayListW, new y8f((byte) 3));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static wh9 F(String str) {
        if (str == null) {
            return null;
        }
        switch (str.hashCode()) {
            case -1544438277:
                if (str.equals("episode")) {
                    return wh9.w;
                }
                return null;
            case -991716523:
                if (str.equals("person")) {
                    return wh9.z;
                }
                return null;
            case -906335517:
                if (str.equals("season")) {
                    return wh9.v;
                }
                return null;
            case 3529469:
                if (str.equals("show")) {
                    return wh9.u;
                }
                return null;
            case 104087344:
                if (str.equals("movie")) {
                    return wh9.t;
                }
                return null;
            default:
                return null;
        }
    }

    public static List G(List list) {
        list.getClass();
        return ql2.n1(list, new y8f((byte) 4));
    }

    public static n0a H(long j, vkj vkjVar, String str) {
        String str2;
        String strValueOf = String.valueOf(j);
        String str3 = null;
        Integer num = vkjVar != null ? vkjVar.a : null;
        if (vkjVar != null && (str2 = vkjVar.b) != null && !xcg.X0(str2)) {
            str3 = str2;
        }
        return new n0a(strValueOf, num, str3, (String) null, "", (Integer) null, (d3j) null, (Integer) null, (Double) null, str, (String) null, (String) null, 0L, (Integer) null, (Double) null, (String) null, (Long) null, 0, false, false, 2096081);
    }

    public static x1j J(gfj gfjVar) {
        gfjVar.getClass();
        String strB0 = b0(gfjVar);
        k3b k3bVarW = leg.W(strB0);
        Integer num = (Integer) k3bVarW.q;
        Integer num2 = (Integer) k3bVarW.t;
        String str = gfjVar.i;
        if (str == null) {
            str = "";
        }
        String strValueOf = String.valueOf(gfjVar.b);
        vkj vkjVar = gfjVar.c;
        Integer num3 = vkjVar != null ? vkjVar.a : null;
        gu3 gu3Var = gu3.a;
        return new x1j(str, strB0, "watch", "movie", strValueOf, num3, null, null, null, null, null, null, null, null, null, num, num2, gu3.A(), se6.q, null, 15794049);
    }

    public static if9 K(buj bujVar) {
        bujVar.getClass();
        Long l = bujVar.a;
        String strConcat = null;
        if (l == null) {
            return null;
        }
        String strValueOf = String.valueOf(l.longValue());
        String str = bujVar.c;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        String str3 = bujVar.h;
        String str4 = (str3 == null || xcg.X0(str3)) ? null : str3;
        String str5 = bujVar.i;
        if (str5 != null) {
            if (xcg.X0(str5)) {
                str5 = null;
            }
            if (str5 != null) {
                strConcat = "https://image.tmdb.org/t/p/w185".concat(str5);
            }
        }
        return new if9(strValueOf, str2, str4, strConcat, (String) null, (Integer) null, 48);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0113  */
    /* JADX WARN: Code duplicated, block: B:107:0x0124  */
    /* JADX WARN: Code duplicated, block: B:57:0x008d  */
    /* JADX WARN: Code duplicated, block: B:60:0x0092  */
    /* JADX WARN: Code duplicated, block: B:62:0x0098  */
    /* JADX WARN: Code duplicated, block: B:64:0x009b  */
    /* JADX WARN: Code duplicated, block: B:65:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:93:0x0102  */
    public static teb L(buj bujVar) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String strConcat;
        zi8 zi8Var;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        Integer num;
        vkj vkjVar = bujVar.b;
        Long l = bujVar.a;
        if (l == null) {
            return null;
        }
        long jLongValue = l.longValue();
        String strValueOf = String.valueOf(jLongValue);
        String str15 = bujVar.c;
        if (str15 == null) {
            str15 = "";
        }
        String str16 = str15;
        String str17 = bujVar.d;
        String str18 = (str17 == null || xcg.X0(str17)) ? null : str17;
        String str19 = bujVar.e;
        String str20 = (str19 == null || xcg.X0(str19)) ? null : str19;
        String str21 = bujVar.f;
        String str22 = (str21 == null || xcg.X0(str21)) ? null : str21;
        String str23 = bujVar.g;
        String str24 = (str23 == null || xcg.X0(str23)) ? null : str23;
        String str25 = bujVar.j;
        String str26 = (str25 == null || xcg.X0(str25)) ? null : str25;
        Integer num2 = bujVar.k;
        if (num2 != null && num2.intValue() == 1) {
            str2 = "female";
        } else {
            if (num2 == null || num2.intValue() != 2) {
                if (num2 == null || num2.intValue() != 3) {
                    str = null;
                } else {
                    str2 = "non-binary";
                }
                str3 = bujVar.h;
                if (str3 != null || xcg.X0(str3)) {
                    str4 = null;
                } else {
                    str4 = str3;
                }
                str5 = bujVar.i;
                if (str5 == null) {
                    strConcat = null;
                } else {
                    if (xcg.X0(str5)) {
                        str5 = null;
                    }
                    if (str5 != null) {
                        strConcat = "https://image.tmdb.org/t/p/w185".concat(str5);
                    } else {
                        strConcat = null;
                    }
                }
                zi8Var = new zi8();
                zi8Var.put(zs6.A, String.valueOf(jLongValue));
                if (vkjVar != null && (num = vkjVar.a) != null) {
                }
                if (vkjVar != null && (str14 = vkjVar.b) != null) {
                    if (xcg.X0(str14)) {
                        str14 = null;
                    }
                    if (str14 != null) {
                        zi8Var.put(zs6.u, str14);
                    }
                }
                zi8 zi8VarB = zi8Var.b();
                if (vkjVar != null || (str13 = vkjVar.g) == null || xcg.X0(str13)) {
                    str6 = null;
                } else {
                    str6 = str13;
                }
                if (vkjVar != null || (str12 = vkjVar.f) == null || xcg.X0(str12)) {
                    str7 = null;
                } else {
                    str7 = str12;
                }
                if (vkjVar != null || (str11 = vkjVar.e) == null || xcg.X0(str11)) {
                    str8 = null;
                } else {
                    str8 = str11;
                }
                if (vkjVar != null || (str10 = vkjVar.d) == null || xcg.X0(str10)) {
                    str9 = null;
                } else {
                    str9 = str10;
                }
                return new teb(strValueOf, str16, str18, str20, str22, str24, str26, str, str4, strConcat, zi8VarB, new rzf(184, str6, str7, str8, null, null, str9));
            }
            str2 = "male";
        }
        str = str2;
        str3 = bujVar.h;
        if (str3 != null) {
            str4 = null;
        } else {
            str4 = null;
        }
        str5 = bujVar.i;
        if (str5 == null) {
            strConcat = null;
        } else {
            if (xcg.X0(str5)) {
                str5 = null;
            }
            if (str5 != null) {
                strConcat = "https://image.tmdb.org/t/p/w185".concat(str5);
            } else {
                strConcat = null;
            }
        }
        zi8Var = new zi8();
        zi8Var.put(zs6.A, String.valueOf(jLongValue));
        if (vkjVar != null) {
        }
        if (vkjVar != null) {
            if (xcg.X0(str14)) {
                str14 = null;
            }
            if (str14 != null) {
                zi8Var.put(zs6.u, str14);
            }
        }
        zi8 zi8VarB2 = zi8Var.b();
        if (vkjVar != null) {
            str6 = null;
        } else {
            str6 = null;
        }
        if (vkjVar != null) {
            str7 = null;
        } else {
            str7 = null;
        }
        if (vkjVar != null) {
            str8 = null;
        } else {
            str8 = null;
        }
        if (vkjVar != null) {
            str9 = null;
        } else {
            str9 = null;
        }
        return new teb(strValueOf, str16, str18, str20, str22, str24, str26, str, str4, strConcat, zi8VarB2, new rzf(184, str6, str7, str8, null, null, str9));
    }

    public static String M(String str) {
        if (str != null) {
            if (xcg.X0(str)) {
                str = null;
            }
            if (str != null) {
                return "https://image.tmdb.org/t/p/w500".concat(str);
            }
        }
        return null;
    }

    public static String N(String str) {
        if (str != null) {
            if (xcg.X0(str)) {
                str = null;
            }
            if (str != null) {
                return "https://image.tmdb.org/t/p/w92".concat(str);
            }
        }
        return null;
    }

    public static ArrayList O(List list, n6f n6fVar) {
        ArrayList arrayListW = tb2.w(list);
        for (Object obj : list) {
            Integer numA = fmf.a(((fqf) obj).o);
            if ((numA != null ? numA.intValue() : Integer.MAX_VALUE) <= 90) {
                arrayListW.add(obj);
            }
        }
        return arrayListW;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static znd P() {
        rg1 rg1Var = xe8.y;
        x3g x3gVar = hqe.a;
        y3a y3aVar = hqe.b;
        jy1 jy1Var = s73.a;
        Object objG = y3aVar.g(jy1Var);
        if (objG == null) {
            objG = new y3a();
            y3aVar.m(jy1Var, objG);
        }
        y3a y3aVar2 = (y3a) objG;
        Object objG2 = y3aVar2.g(rg1Var);
        if (objG2 == null) {
            objG2 = new znd(jy1Var);
            y3aVar2.m(rg1Var, objG2);
        }
        return (znd) objG2;
    }

    public static xzd Q(int i, Long l, String str) {
        str.getClass();
        return new xzd(0L, str, i, l != null ? String.valueOf(l.longValue()) : null, null, null, null, false, null, null, null, null, null, 32753);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x007a  */
    /* JADX WARN: Code duplicated, block: B:40:0x0091  */
    /* JADX WARN: Code duplicated, block: B:68:0x0106  */
    public static ze R(muj mujVar, long j) {
        suj sujVar;
        String strConcat;
        String strConcat2;
        puj pujVar;
        Integer num;
        String strX;
        if (e77.i(mujVar.a, "playing") && (sujVar = mujVar.e) != null) {
            String str = sujVar.b;
            Long l = sujVar.a;
            if (l != null) {
                long jLongValue = l.longValue();
                Long l2 = mujVar.d;
                if (l2 != null) {
                    if (l2.longValue() <= 0) {
                        l2 = null;
                    }
                    if (l2 != null) {
                        long jLongValue2 = l2.longValue() * 1000;
                        double d = jLongValue2;
                        Double d2 = mujVar.c;
                        long jS = j - ((long) ((d * zsk.s(d2 != null ? d2.doubleValue() : 0.0d, 0.0d, 100.0d)) / 100.0d));
                        long j2 = jS + jLongValue2;
                        if (j2 > j) {
                            wv0 wv0Var = wv0.x;
                            String strValueOf = String.valueOf(jLongValue);
                            String str2 = str == null ? "" : str;
                            String str3 = sujVar.d;
                            if (str3 == null) {
                                strConcat = null;
                            } else {
                                if (xcg.X0(str3)) {
                                    str3 = null;
                                }
                                if (str3 != null) {
                                    strConcat = "https://image.tmdb.org/t/p/w500".concat(str3);
                                } else {
                                    strConcat = null;
                                }
                            }
                            String str4 = sujVar.e;
                            if (str4 == null) {
                                strConcat2 = null;
                            } else {
                                if (xcg.X0(str4)) {
                                    str4 = null;
                                }
                                if (str4 != null) {
                                    strConcat2 = "https://image.tmdb.org/t/p/w780".concat(str4);
                                } else {
                                    strConcat2 = null;
                                }
                            }
                            Integer numValueOf = Integer.valueOf((int) (jLongValue2 / 60000));
                            vkj vkjVar = sujVar.c;
                            Integer num2 = vkjVar != null ? vkjVar.a : null;
                            y62 y62Var = y62.t;
                            ze zeVar = new ze(wv0Var, strValueOf, "movie", str2, strConcat, strConcat2, jS, j2, numValueOf, null, null, null, num2, y62Var, null, "scrobble", 19968);
                            String str5 = mujVar.b;
                            if (e77.i(str5, "movie")) {
                                if (str != null && (!xcg.X0(str))) {
                                    return zeVar;
                                }
                            } else if (e77.i(str5, "episode") && (pujVar = mujVar.f) != null && (num = pujVar.b) != null) {
                                int iIntValue = num.intValue();
                                Integer num3 = pujVar.c;
                                if (num3 != null) {
                                    int iIntValue2 = num3.intValue();
                                    Long l3 = pujVar.a;
                                    if (l3 != null) {
                                        String strValueOf2 = String.valueOf(l3.longValue());
                                        String str6 = pujVar.d;
                                        if (str6 == null) {
                                            strX = lt4.x(iIntValue, iIntValue2);
                                        } else {
                                            strX = xcg.X0(str6) ? null : str6;
                                            if (strX == null) {
                                                strX = lt4.x(iIntValue, iIntValue2);
                                            }
                                        }
                                        String str7 = strX;
                                        String strValueOf3 = String.valueOf(jLongValue);
                                        strValueOf2.getClass();
                                        return new ze(wv0Var, strValueOf2, "episode", str7, strConcat, strConcat2, jS, j2, numValueOf, strValueOf3, num, num3, num2, y62Var, zeVar.o, "scrobble");
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    public static cze T(long j, vkj vkjVar) {
        String str;
        Long l;
        String strValueOf = String.valueOf(j);
        Integer numValueOf = null;
        Integer num = vkjVar != null ? vkjVar.a : null;
        if (vkjVar == null || (str = vkjVar.b) == null || xcg.X0(str)) {
            str = null;
        }
        if (vkjVar != null && (l = vkjVar.c) != null) {
            long jLongValue = l.longValue();
            if (0 > jLongValue || jLongValue >= 2147483648L) {
                l = null;
            }
            if (l != null) {
                numValueOf = Integer.valueOf((int) l.longValue());
            }
        }
        return new cze(strValueOf, num, str, numValueOf, null, "", null, null, false, false, null, null, null, null, 0, null, null, null, null, 0L, null, null, null, 0, null, null, null, false, -95, 3);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002f  */
    /* JADX WARN: Code duplicated, block: B:20:0x0044  */
    /* JADX WARN: Code duplicated, block: B:23:0x0049  */
    /* JADX WARN: Code duplicated, block: B:24:0x0056  */
    /* JADX WARN: Code duplicated, block: B:30:0x0063  */
    /* JADX WARN: Code duplicated, block: B:33:0x0078  */
    /* JADX WARN: Code duplicated, block: B:35:0x007c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0086  */
    /* JADX WARN: Code duplicated, block: B:40:0x0090  */
    public static qh9 U(r2k r2kVar, String str) {
        wh9 wh9Var;
        wh9 wh9Var2;
        String strQ;
        String str2;
        Integer numG0;
        String str3;
        String str4;
        Integer num;
        Integer num2;
        List list;
        String str5;
        r2kVar.getClass();
        String str6 = r2kVar.j;
        str.getClass();
        Long l = r2kVar.b;
        if (l != null) {
            long jLongValue = l.longValue();
            String str7 = r2kVar.a;
            if (e77.i(str7, "movie")) {
                wh9Var2 = wh9.t;
            } else {
                if (e77.i(str7, "show")) {
                    wh9Var2 = wh9.u;
                } else {
                    wh9Var = null;
                }
                if (wh9Var != null) {
                    if (wh9Var != wh9.t && (str5 = r2kVar.k) != null) {
                        str6 = str5;
                    }
                    strQ = q(str6);
                    String strValueOf = String.valueOf(jLongValue);
                    str2 = r2kVar.d;
                    if (str2 == null) {
                        str2 = "";
                    }
                    String str8 = str2;
                    if (strQ != null) {
                        numG0 = edg.G0(10, xcg.x1(4, strQ));
                    } else {
                        numG0 = null;
                    }
                    str3 = r2kVar.e;
                    if (str3 != null || xcg.X0(str3)) {
                        str4 = null;
                    } else {
                        str4 = str3;
                    }
                    String strM = M(r2kVar.h);
                    String strF = f(r2kVar.i);
                    zi8 zi8VarW = W(r2kVar);
                    num = r2kVar.l;
                    if (num == null) {
                        List list2 = r2kVar.m;
                        num2 = list2 != null ? (Integer) ql2.M0(list2) : null;
                    } else {
                        num2 = num;
                    }
                    String strL = l(r2kVar, str);
                    list = r2kVar.n;
                    if (list == null) {
                        list = mp4.q;
                    }
                    return new qh9(strValueOf, wh9Var, str8, numG0, str4, strM, strF, null, false, zi8VarW, num2, strL, strQ, list, null, null, r2kVar.u, 49152);
                }
            }
            wh9Var = wh9Var2;
            if (wh9Var != null) {
                if (wh9Var != wh9.t) {
                    str6 = str5;
                }
                strQ = q(str6);
                String strValueOf2 = String.valueOf(jLongValue);
                str2 = r2kVar.d;
                if (str2 == null) {
                    str2 = "";
                }
                String str9 = str2;
                if (strQ != null) {
                    numG0 = edg.G0(10, xcg.x1(4, strQ));
                } else {
                    numG0 = null;
                }
                str3 = r2kVar.e;
                if (str3 != null) {
                    str4 = null;
                } else {
                    str4 = null;
                }
                String strM2 = M(r2kVar.h);
                String strF2 = f(r2kVar.i);
                zi8 zi8VarW2 = W(r2kVar);
                num = r2kVar.l;
                if (num == null) {
                    List list3 = r2kVar.m;
                    num2 = list3 != null ? (Integer) ql2.M0(list3) : null;
                } else {
                    num2 = num;
                }
                String strL2 = l(r2kVar, str);
                list = r2kVar.n;
                if (list == null) {
                    list = mp4.q;
                }
                return new qh9(strValueOf2, wh9Var, str9, numG0, str4, strM2, strF2, null, false, zi8VarW2, num2, strL2, strQ, list, null, null, r2kVar.u, 49152);
            }
        }
        return null;
    }

    public static zi8 W(r2k r2kVar) {
        Long l;
        String str;
        Integer num;
        r2kVar.getClass();
        zi8 zi8Var = new zi8();
        vkj vkjVar = r2kVar.c;
        if (vkjVar != null && (num = vkjVar.a) != null) {
        }
        if (vkjVar != null && (str = vkjVar.b) != null) {
            if (xcg.X0(str)) {
                str = null;
            }
            if (str != null) {
            }
        }
        if (vkjVar != null && (l = vkjVar.c) != null) {
            zi8Var.put(zs6.w, String.valueOf(l.longValue()));
        }
        return zi8Var.b();
    }

    public static List X(List list) {
        ArrayList arrayListW = tb2.w(list);
        for (Object obj : list) {
            if (w((fqf) obj) >= 500) {
                arrayListW.add(obj);
            }
        }
        return ql2.n1(arrayListW, new y8f((byte) 5));
    }

    public static void Y(List list) {
        list.getClass();
    }

    public static Integer Z(Double d) {
        if (d != null) {
            if (d.doubleValue() < 0.5d) {
                d = null;
            }
            if (d != null) {
                return Integer.valueOf(zsk.u(ul8.Q(d.doubleValue()), 1, 10));
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    public static Double a0(Double d) {
        Double dValueOf;
        if (d == null) {
            dValueOf = null;
        } else {
            if (d.doubleValue() < 0.5d) {
                d = null;
            }
            if (d != null) {
                dValueOf = Double.valueOf(((double) ul8.Q(d.doubleValue() * 10.0d)) / 10.0d);
            } else {
                dValueOf = null;
            }
        }
        if (dValueOf == null || dValueOf.doubleValue() % 1.0d == 0.0d) {
            return null;
        }
        return dValueOf;
    }

    public static String b0(gfj gfjVar) {
        String str;
        gfjVar.getClass();
        if (e77.i(gfjVar.k, Boolean.TRUE) || (str = gfjVar.j) == null) {
            return "unknown";
        }
        if (xcg.X0(str)) {
            str = null;
        }
        return str != null ? str : "unknown";
    }

    public static String f(String str) {
        if (str != null) {
            if (xcg.X0(str)) {
                str = null;
            }
            if (str != null) {
                return "https://image.tmdb.org/t/p/w780".concat(str);
            }
        }
        return null;
    }

    public static azj g(wh9 wh9Var, String str, Integer num, Integer num2, String str2) {
        wh9Var.getClass();
        str.getClass();
        Long lI0 = edg.I0(10, str);
        if (lI0 == null) {
            return null;
        }
        long jLongValue = lI0.longValue();
        int iOrdinal = wh9Var.ordinal();
        if (iOrdinal == 0) {
            return new azj(new izj(jLongValue), (izj) null, (dzj) null, str2, 6);
        }
        if ((iOrdinal != 1 && iOrdinal != 3) || num == null || num2 == null) {
            return null;
        }
        return new azj((izj) null, new izj(jLongValue), new dzj(num.intValue(), num2.intValue()), str2, 1);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0063  */
    public static ArrayList i(List list) {
        byte b;
        Long lI0;
        String str;
        ArrayList arrayListW = tb2.w(list);
        Iterator it = list.iterator();
        while (true) {
            b = 0;
            if (!it.hasNext()) {
                break;
            }
            fqf fqfVar = (fqf) it.next();
            String str2 = fqfVar.w;
            if (str2 == null || xcg.X0(str2)) {
                lI0 = null;
            } else {
                Pattern patternCompile = Pattern.compile("\\$([0-9,]+)");
                patternCompile.getClass();
                Matcher matcher = patternCompile.matcher(str2);
                matcher.getClass();
                ol8 ol8VarO = s06.O(matcher, 0, str2);
                String strB0 = (ol8VarO == null || (str = (String) ((ml8) ol8VarO.a()).get(1)) == null) ? null : edg.B0(str, ",", "", false);
                if (strB0 == null || (lI0 = edg.I0(10, strB0)) == null || lI0.longValue() <= 0) {
                    lI0 = null;
                }
            }
            k3b k3bVar = lI0 != null ? new k3b(fqfVar, Long.valueOf(lI0.longValue())) : null;
            if (k3bVar != null) {
                arrayListW.add(k3bVar);
            }
        }
        List listN1 = ql2.n1(arrayListW, new y8f(b));
        ArrayList arrayList = new ArrayList(rl2.t0(listN1, 10));
        Iterator it2 = listN1.iterator();
        while (it2.hasNext()) {
            arrayList.add((fqf) ((k3b) it2.next()).q);
        }
        return arrayList;
    }

    public static ArrayList j(String str, List list) {
        ArrayList arrayListW = tb2.w(list);
        for (Object obj : list) {
            if (e77.i(((fqf) obj).i, str)) {
                arrayListW.add(obj);
            }
        }
        return arrayListW;
    }

    public static List k(List list) {
        list.getClass();
        return ql2.n1(list, new tle(new rv2(k5a.q), (byte) 1));
    }

    public static String l(r2k r2kVar, String str) {
        List list;
        Object obj;
        Object obj2;
        str.getClass();
        if (r2kVar != null && (list = r2kVar.v) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj3 : list) {
                String str2 = ((eaj) obj3).b;
                if (str2 != null && !xcg.X0(str2)) {
                    arrayList.add(obj3);
                }
            }
            int size = arrayList.size();
            int i = 0;
            int i2 = 0;
            do {
                if (i2 >= size) {
                    obj = null;
                    break;
                }
                obj = arrayList.get(i2);
                i2++;
            } while (!edg.x0(((eaj) obj).a, str, true));
            eaj eajVar = (eaj) obj;
            if (eajVar == null) {
                int size2 = arrayList.size();
                do {
                    if (i >= size2) {
                        obj2 = null;
                        break;
                    }
                    obj2 = arrayList.get(i);
                    i++;
                } while (!edg.x0(((eaj) obj2).a, "US", true));
                eajVar = (eaj) obj2;
            }
            if (eajVar != null) {
                return eajVar.b;
            }
        }
        return null;
    }

    public static id9 m(t0k t0kVar) {
        k3k k3kVar = t0kVar.a;
        return new id9(k3kVar != null ? k3kVar.c : null, null, null, t0kVar.b, t0kVar.c, true);
    }

    public static uyg o(t8j t8jVar) throws yjc {
        sqb sqbVarA;
        xbb xbbVarD0;
        uqb uqbVar;
        uqb uqbVar2;
        String str;
        Locale locale = Locale.getDefault();
        locale.getClass();
        t8jVar.getClass();
        String str2 = t8jVar.e;
        Map map = t8jVar.f;
        if (str2 == null) {
            str2 = (String) ql2.J0(map.keySet());
        }
        z8j z8jVar = (z8j) map.get(str2);
        if (z8jVar == null) {
            throw new yjc(new ujc(wjc.ProductNotAvailableForPurchaseError, "No purchase option found for product " + t8jVar.a), null);
        }
        q8j q8jVar = z8jVar.a;
        if (q8jVar != null) {
            long j = q8jVar.a;
            String str3 = q8jVar.b;
            str3.getClass();
            Currency currency = Currency.getInstance(str3);
            int defaultFractionDigits = currency.getDefaultFractionDigits();
            if (defaultFractionDigits < 0) {
                defaultFractionDigits = 0;
            }
            double dDoubleValue = BigDecimal.valueOf(j / 1000000.0d).setScale(defaultFractionDigits, RoundingMode.FLOOR).doubleValue();
            NumberFormat currencyInstance = NumberFormat.getCurrencyInstance(locale);
            currencyInstance.setCurrency(currency);
            currencyInstance.setMaximumFractionDigits(defaultFractionDigits);
            currencyInstance.setMinimumFractionDigits(defaultFractionDigits);
            String str4 = currencyInstance.format(dDoubleValue);
            str4.getClass();
            xbbVarD0 = null;
            uqbVar2 = null;
            uqbVar = null;
            sqbVarA = new sqb(j, str4, str3);
        } else {
            n8j n8jVar = z8jVar.b;
            if ((n8jVar != null ? n8jVar.a : null) == null) {
                throw new yjc(new ujc(wjc.ProductNotAvailableForPurchaseError, "Base price is required for test subscription products"), null);
            }
            q8j q8jVar2 = n8jVar.a;
            sqbVarA = fcb.A(q8jVar2.a, q8jVar2.b, locale);
            String str5 = n8jVar.b;
            xbbVarD0 = str5 != null ? vbb.d0(str5) : null;
            n8j n8jVar2 = z8jVar.c;
            uqb uqbVar3 = (n8jVar2 != null ? n8jVar2.b : null) != null ? new uqb(vbb.d0(n8jVar2.b), d1d.FINITE_RECURRING, Integer.valueOf(n8jVar2.c), fcb.A(0L, n8jVar.a.b, locale)) : null;
            n8j n8jVar3 = z8jVar.d;
            if ((n8jVar3 != null ? n8jVar3.a : null) == null || (str = n8jVar3.b) == null) {
                uqbVar = null;
            } else {
                q8j q8jVar3 = n8jVar3.a;
                uqbVar = new uqb(vbb.d0(str), d1d.FINITE_RECURRING, Integer.valueOf(n8jVar3.c), fcb.A(q8jVar3.a, q8jVar3.b, locale));
            }
            uqbVar2 = uqbVar3;
        }
        String str6 = t8jVar.a;
        String str7 = t8jVar.c;
        String str8 = t8jVar.d;
        if (str8 == null) {
            str8 = "";
        }
        return new uyg(str6, str7, str7, str8, sqbVarA, xbbVarD0, uqbVar2, uqbVar, null);
    }

    public static final ArrayList p(ArrayList arrayList, Set set) {
        if9 if9VarK;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (ql2.E0(set, ((zgj) obj).e)) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            zgj zgjVar = (zgj) obj2;
            buj bujVar = zgjVar.k;
            if9 if9VarA = null;
            if (bujVar != null && (if9VarK = K(bujVar)) != null) {
                if9VarA = if9.a(if9.a(if9VarK, null, null, 59), null, zgjVar.e, 47);
            }
            if (if9VarA != null) {
                arrayList3.add(if9VarA);
            }
        }
        return arrayList3;
    }

    public static String q(String str) {
        if (str != null) {
            if (str.length() < 10) {
                str = null;
            }
            if (str != null) {
                return xcg.x1(10, str);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x005c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x005e  */
    public static ka4 r(kmj kmjVar) {
        String str;
        String str2;
        qmj qmjVar;
        kmjVar.getClass();
        Long l = kmjVar.a;
        if (l == null) {
            return null;
        }
        long jLongValue = l.longValue();
        soj sojVar = kmjVar.r;
        yoj yojVar = sojVar != null ? sojVar.b : null;
        String strValueOf = String.valueOf(jLongValue);
        String str3 = kmjVar.b;
        if (str3 == null) {
            str3 = "";
        }
        String str4 = str3;
        String str5 = kmjVar.c;
        String str6 = (str5 == null || xcg.X0(str5)) ? null : str5;
        String str7 = kmjVar.d;
        Integer num = kmjVar.i;
        int iIntValue = (num == null && (num = kmjVar.h) == null) ? 0 : num.intValue();
        tmj tmjVar = kmjVar.s;
        Integer num2 = (tmjVar == null || (qmjVar = tmjVar.a) == null) ? null : qmjVar.a;
        if (yojVar != null && (str2 = yojVar.b) != null) {
            if (xcg.X0(str2)) {
                str2 = null;
            }
            str = str2 != null ? str2 : yojVar != null ? yojVar.a : null;
        }
        Iterable<wmj> iterable = kmjVar.j;
        if (iterable == null) {
            iterable = mp4.q;
        }
        ArrayList arrayList = new ArrayList();
        for (wmj wmjVar : iterable) {
            String str8 = wmjVar.i;
            if (str8 == null) {
                str8 = wmjVar.j;
            }
            String strM = M(str8);
            if (strM != null) {
                arrayList.add(strM);
            }
        }
        return new ka4(strValueOf, null, str4, str6, str7, iIntValue, num2, str, null, arrayList);
    }

    public static lv4 s(gfj gfjVar) {
        Long l;
        String str;
        gfjVar.getClass();
        vkj vkjVar = gfjVar.c;
        String strValueOf = String.valueOf(gfjVar.d);
        Integer num = gfjVar.g;
        int iIntValue = num != null ? num.intValue() : 0;
        Integer num2 = gfjVar.h;
        int iIntValue2 = num2 != null ? num2.intValue() : 0;
        Long l2 = gfjVar.b;
        String strValueOf2 = null;
        String strValueOf3 = l2 != null ? String.valueOf(l2.longValue()) : null;
        Integer num3 = vkjVar != null ? vkjVar.a : null;
        String str2 = (vkjVar == null || (str = vkjVar.b) == null || xcg.X0(str)) ? null : str;
        if (vkjVar != null && (l = vkjVar.c) != null) {
            strValueOf2 = String.valueOf(l.longValue());
        }
        return new lv4(strValueOf, iIntValue, iIntValue2, strValueOf3, num3, str2, null, null, false, null, null, null, null, null, null, 0, null, strValueOf2, null, 3932033);
    }

    public static x1j t(gfj gfjVar, Integer num) {
        String strB0 = b0(gfjVar);
        k3b k3bVarW = leg.W(strB0);
        Integer num2 = (Integer) k3bVarW.q;
        Integer num3 = (Integer) k3bVarW.t;
        String str = gfjVar.i;
        if (str == null) {
            str = "";
        }
        String strValueOf = String.valueOf(gfjVar.b);
        vkj vkjVar = gfjVar.c;
        Integer num4 = vkjVar != null ? vkjVar.a : null;
        String strValueOf2 = String.valueOf(gfjVar.d);
        Integer num5 = gfjVar.g;
        Integer num6 = gfjVar.h;
        gu3 gu3Var = gu3.a;
        return new x1j(str, strB0, "watch", "episode", strValueOf, num4, null, null, strValueOf2, null, num5, num6, null, null, num, num2, num3, gu3.A(), se6.q, null, 15754625);
    }

    public static s25 u(r2k r2kVar) {
        Double d;
        Double d2;
        Integer num;
        Integer num2;
        n0k n0kVar;
        n0k n0kVar2;
        q0k q0kVar = r2kVar.s;
        qaj qajVar = (q0kVar == null || (n0kVar2 = q0kVar.b) == null) ? null : n0kVar2.a;
        qaj qajVar2 = (q0kVar == null || (n0kVar = q0kVar.a) == null) ? null : n0kVar.a;
        if (qajVar != null) {
            d = qajVar.b;
            if (d == null) {
                d = qajVar.a;
            }
        } else {
            d = null;
        }
        Double d3 = (d == null || d.doubleValue() <= 0.0d) ? null : d;
        if (qajVar2 != null) {
            d2 = qajVar2.b;
            if (d2 == null) {
                d2 = qajVar2.a;
            }
        } else {
            d2 = null;
        }
        return new s25(d3, null, null, (d2 == null || d2.doubleValue() <= 0.0d) ? null : d2, null, null, null, null, null, null, (qajVar == null || (num2 = qajVar.d) == null || num2.intValue() <= 0) ? null : num2, (qajVar2 == null || (num = qajVar2.d) == null || num.intValue() <= 0) ? null : num, null, null, null, null, 62454);
    }

    public static Double v(fqf fqfVar) {
        wkf wkfVar;
        wkf wkfVar2;
        wkf wkfVar3;
        Double d;
        iqf iqfVar = fqfVar.f;
        if (iqfVar != null && (wkfVar3 = iqfVar.a) != null && (d = wkfVar3.a) != null) {
            return d;
        }
        Double d2 = (iqfVar == null || (wkfVar2 = iqfVar.b) == null) ? null : wkfVar2.a;
        if (d2 != null) {
            return d2;
        }
        if (iqfVar == null || (wkfVar = iqfVar.c) == null) {
            return null;
        }
        return wkfVar.a;
    }

    public static int w(fqf fqfVar) {
        Integer num;
        wkf wkfVar;
        wkf wkfVar2;
        wkf wkfVar3;
        iqf iqfVar = fqfVar.f;
        if (iqfVar == null || (wkfVar3 = iqfVar.a) == null || (num = wkfVar3.b) == null) {
            num = null;
            Integer num2 = (iqfVar == null || (wkfVar2 = iqfVar.b) == null) ? null : wkfVar2.b;
            if (num2 != null) {
                return num2.intValue();
            }
            if (iqfVar != null && (wkfVar = iqfVar.c) != null) {
                num = wkfVar.b;
            }
            if (num == null) {
                return 0;
            }
        }
        return num.intValue();
    }

    public static List x(List list) {
        ArrayList arrayListW = tb2.w(list);
        for (Object obj : list) {
            fqf fqfVar = (fqf) obj;
            Integer num = fqfVar.r;
            if ((num != null ? num.intValue() : 0) > 2000) {
                Double dV = v(fqfVar);
                if ((dV != null ? dV.doubleValue() : 0.0d) >= 7.5d && w(fqfVar) >= 500) {
                    arrayListW.add(obj);
                }
            }
        }
        return ql2.n1(arrayListW, new y8f((byte) 1));
    }

    public static Map y(List list) {
        ArrayList arrayListW = tb2.w(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            gfj gfjVar = (gfj) it.next();
            Long l = gfjVar.d;
            k3b k3bVar = null;
            if (l != null) {
                long jLongValue = l.longValue();
                vkj vkjVar = gfjVar.e;
                if (vkjVar != null) {
                    k3bVar = new k3b(Long.valueOf(jLongValue), vkjVar);
                }
            }
            if (k3bVar != null) {
                arrayListW.add(k3bVar);
            }
        }
        return jk8.b0(arrayListW);
    }

    public static boolean z(gfj gfjVar) {
        String str;
        gfjVar.getClass();
        return (!e77.i(gfjVar.a, "episode") || gfjVar.b == null || gfjVar.d == null || gfjVar.g == null || gfjVar.h == null || (str = gfjVar.i) == null || xcg.X0(str)) ? false : true;
    }

    public final void S(Context context, String str, String str2, Integer num, Integer num2) {
        String strC;
        context.getClass();
        str.getClass();
        String str3 = bne.a;
        if (str2 == null && num == null) {
            strC = num2 != null ? bjb.C(num2.intValue(), "https://www.themoviedb.org/person/") : null;
        } else {
            String str4 = bne.a;
            Object obj = str2;
            if (str2 == null) {
                obj = num;
            }
            strC = str4 + "/people/" + obj;
        }
        if (strC != null) {
            str = lra.p(str, "\n", strC);
        }
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.TEXT", str);
        context.startActivity(Intent.createChooser(intent, null));
    }

    @Override // defpackage.xak
    public final tak b(Context context, x04 x04Var) {
        kn1 kn1Var;
        Context baseContext = context;
        while (true) {
            if (!(baseContext instanceof ContextWrapper)) {
                baseContext = context;
                break;
            }
            if (!(baseContext instanceof Activity) && !(baseContext instanceof InputMethodService)) {
                ContextWrapper contextWrapper = (ContextWrapper) baseContext;
                if (contextWrapper.getBaseContext() == null) {
                    break;
                }
                baseContext = contextWrapper.getBaseContext();
                baseContext.getClass();
            } else {
                break;
            }
        }
        if (baseContext instanceof Activity) {
            Activity activity = (Activity) baseContext;
            kn1.b.getClass();
            int i = Build.VERSION.SDK_INT;
            if (i >= 30) {
                kn1Var = ln1.q;
            } else if (i >= 29) {
                kn1Var = g.B;
            } else {
                kn1Var = i >= 28 ? g.A : g.z;
            }
            return new tak(new dn1(kn1Var.a(activity)), x04Var.e(activity));
        }
        if (!(baseContext instanceof InputMethodService) && !(baseContext instanceof Application)) {
            ds.i("Must provide a UiContext or Application Context");
            return null;
        }
        Object systemService = context.getSystemService("window");
        systemService.getClass();
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        defaultDisplay.getClass();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        return new tak(new Rect(0, 0, point.x, point.y), x04Var.e(context));
    }

    @Override // defpackage.fnd
    public final Object c(Object obj) {
        b4h b4hVar;
        List list = (List) obj;
        Object obj2 = list.get(0);
        obj2.getClass();
        String str = (String) obj2;
        Object obj3 = list.get(1);
        obj3.getClass();
        int iIntValue = ((Integer) obj3).intValue();
        Object obj4 = list.get(2);
        obj4.getClass();
        int iIntValue2 = ((Integer) obj4).intValue();
        Object obj5 = list.get(3);
        Object obj6 = list.get(4);
        if (obj6 != null) {
            Object objJ = ((gt5) u5h.e.u).j(obj6);
            objJ.getClass();
            b4hVar = new b4h((u5h) objJ, str.length());
        } else {
            b4hVar = null;
        }
        b4h b4hVar2 = b4hVar;
        long jC = ual.c(iIntValue, iIntValue2);
        obj5.getClass();
        return new y3h(str, jC, hoe.V(obj5), b4hVar2);
    }

    @Override // defpackage.qnb
    public final long d(long j, long j2, w47 w47Var, eh7 eh7Var) {
        byte b = this.q;
        w47Var.getClass();
        eh7Var.getClass();
        switch (b) {
            case 26:
                int i = (int) (j2 >> 32);
                int iE = ((w47Var.e() / 2) + w47Var.a) - (i / 2);
                int i2 = ((int) (j >> 32)) - i;
                if (i2 < 0) {
                    i2 = 0;
                }
                int iU = zsk.u(iE, 0, i2);
                int i3 = (w47Var.b - ((int) (j2 & 4294967295L))) - 12;
                return (((long) iU) << 32) | (((long) (i3 >= 0 ? i3 : 0)) & 4294967295L);
            default:
                int i4 = w47Var.a;
                int i5 = ((int) (j >> 32)) - ((int) (j2 >> 32));
                if (i5 < 0) {
                    i5 = 0;
                }
                int iU2 = zsk.u(i4, 0, i5);
                int i6 = (w47Var.b - ((int) (j2 & 4294967295L))) - 8;
                if (i6 < 0) {
                    i6 = w47Var.d + 8;
                }
                return (((long) iU2) << 32) | (((long) i6) & 4294967295L);
        }
    }

    @Override // defpackage.fnd
    public final Object e(bkd bkdVar, Object obj) {
        Object objP;
        y3h y3hVar = (y3h) obj;
        b4h b4hVar = y3hVar.c().t;
        if (b4hVar != null) {
            objP = ((ut5) u5h.e.t).p(bkdVar, b4hVar.a);
        } else {
            objP = null;
        }
        String string = y3hVar.c().u.toString();
        long j = y3hVar.c().v;
        int i = h5h.c;
        return bn1.O(string, Integer.valueOf((int) (j >> 32)), Integer.valueOf((int) (y3hVar.c().v & 4294967295L)), hoe.W(bkdVar, y3hVar.a), objP);
    }

    @Override // defpackage.sk9
    public final boolean n(uj9 uj9Var) {
        return false;
    }

    public final String toString() {
        switch (this.q) {
            case 9:
                return "SingleLineCodepointTransformation";
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return "TextFieldLineLimits.SingleLine";
            default:
                return super.toString();
        }
    }

    @Override // defpackage.sk9
    public final void a(uj9 uj9Var, boolean z2) {
    }
}
