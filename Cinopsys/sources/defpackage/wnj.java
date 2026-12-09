package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class wnj {
    public static final Set a = ze0.f1(new wh9[]{wh9.t, wh9.u, wh9.v, wh9.w, wh9.z});

    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    public static nmj a(za8 za8Var) {
        String str;
        za8Var.getClass();
        String strX1 = xcg.x1(100, xcg.y1(za8Var.e).toString());
        String str2 = za8Var.f;
        if (str2 != null) {
            String strX2 = xcg.x1(2000, str2);
            if (xcg.X0(strX2)) {
                str = null;
            } else {
                str = strX2;
            }
        } else {
            str = null;
        }
        String str3 = za8Var.g;
        str3.getClass();
        if (!str3.equals("public") && !str3.equals("friends")) {
            str3 = "private";
        }
        return new nmj(strX1, str, str3, Boolean.valueOf(za8Var.i), za8Var.j, za8Var.k);
    }

    public static boolean b(s6k s6kVar) {
        s6kVar.getClass();
        String str = s6kVar.f;
        if (str != null) {
            return xcg.K0(str, "already", true) || xcg.K0(str, "nothing to remove", true);
        }
        return false;
    }

    public static boolean c(wh9 wh9Var) {
        wh9Var.getClass();
        return a.contains(wh9Var);
    }

    public static o6k d(List list) {
        list.getClass();
        return new o6k(e(list, wh9.t), e(list, wh9.u), e(list, wh9.v), e(list, wh9.w), e(list, wh9.z), (Boolean) null, 32);
    }

    public static final ArrayList e(List list, wh9 wh9Var) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((vtg) obj).c == wh9Var) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            Long lJ0 = edg.J0(((vtg) obj2).d);
            if (lJ0 != null) {
                arrayList2.add(lJ0);
            }
        }
        List listY1 = ql2.y1(ql2.C1(arrayList2));
        ArrayList arrayList3 = new ArrayList(rl2.t0(listY1, 10));
        Iterator it = listY1.iterator();
        while (it.hasNext()) {
            arrayList3.add(new v6k(Long.valueOf(((Number) it.next()).longValue()), null, null, null, null, null, null, 254));
        }
        if (arrayList3.isEmpty()) {
            return null;
        }
        return arrayList3;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:101:0x015c  */
    /* JADX WARN: Code duplicated, block: B:103:0x0160  */
    /* JADX WARN: Code duplicated, block: B:104:0x0165  */
    /* JADX WARN: Code duplicated, block: B:107:0x016d  */
    /* JADX WARN: Code duplicated, block: B:109:0x0174  */
    /* JADX WARN: Code duplicated, block: B:112:0x017d  */
    /* JADX WARN: Code duplicated, block: B:117:0x018a  */
    /* JADX WARN: Code duplicated, block: B:27:0x005f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0067  */
    /* JADX WARN: Code duplicated, block: B:32:0x006a  */
    /* JADX WARN: Code duplicated, block: B:33:0x006d  */
    /* JADX WARN: Code duplicated, block: B:34:0x0070  */
    /* JADX WARN: Code duplicated, block: B:37:0x007b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x007d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x007f  */
    /* JADX WARN: Code duplicated, block: B:40:0x0082  */
    /* JADX WARN: Code duplicated, block: B:41:0x0084  */
    /* JADX WARN: Code duplicated, block: B:43:0x0088  */
    /* JADX WARN: Code duplicated, block: B:44:0x008b  */
    /* JADX WARN: Code duplicated, block: B:45:0x008d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x008f  */
    /* JADX WARN: Code duplicated, block: B:47:0x0092  */
    /* JADX WARN: Code duplicated, block: B:50:0x009f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00a1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:58:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00c8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:62:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:71:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:73:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:74:0x0104  */
    /* JADX WARN: Code duplicated, block: B:77:0x0109  */
    /* JADX WARN: Code duplicated, block: B:78:0x0110  */
    /* JADX WARN: Code duplicated, block: B:81:0x0116  */
    /* JADX WARN: Code duplicated, block: B:82:0x011f  */
    /* JADX WARN: Code duplicated, block: B:84:0x0125  */
    /* JADX WARN: Code duplicated, block: B:87:0x0135  */
    /* JADX WARN: Code duplicated, block: B:90:0x013b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:92:0x0140  */
    /* JADX WARN: Code duplicated, block: B:95:0x0146  */
    /* JADX WARN: Code duplicated, block: B:96:0x0149  */
    /* JADX WARN: Code duplicated, block: B:98:0x014d  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static xrj f(wmj wmjVar) {
        wh9 wh9Var;
        wh9 wh9Var2;
        unj unjVar;
        int iOrdinal;
        String str;
        int iOrdinal2;
        int iOrdinal3;
        Object obj;
        String str2;
        Integer numG0;
        String strConcat;
        String strX1;
        vkj vkjVar;
        Integer num;
        String str3;
        Integer numValueOf;
        Integer num2;
        Integer num3;
        String strValueOf;
        String str4;
        Long l;
        long jLongValue;
        Integer num4;
        Integer num5;
        Long l2;
        Long l3;
        Object obj2;
        wmjVar.getClass();
        String str5 = wmjVar.i;
        Integer num6 = wmjVar.h;
        String string = wmjVar.d;
        Integer num7 = wmjVar.g;
        Long l4 = wmjVar.b;
        if (l4 != null) {
            long jLongValue2 = l4.longValue();
            String str6 = wmjVar.a;
            if (str6 != null) {
                switch (str6.hashCode()) {
                    case -1544438277:
                        if (str6.equals("episode")) {
                            wh9Var = wh9.w;
                            wh9Var2 = wh9Var;
                            unjVar = wmjVar.p;
                            if (unjVar == null) {
                                unjVar = wmjVar.q;
                            }
                            iOrdinal = wh9Var2.ordinal();
                            if (iOrdinal == 0) {
                                str = wmjVar.l;
                            } else if (iOrdinal != 1) {
                                str = wmjVar.n;
                            } else {
                                str = wmjVar.m;
                            }
                            iOrdinal2 = wh9Var2.ordinal();
                            if (iOrdinal2 != 2) {
                                if (iOrdinal2 != 3) {
                                    if (iOrdinal2 == 6) {
                                        str5 = wmjVar.k;
                                    }
                                } else if (unjVar != null || (str5 = unjVar.d) == null) {
                                    str5 = wmjVar.j;
                                }
                            } else if (str5 == null) {
                                if (unjVar != null) {
                                    str5 = unjVar.d;
                                } else {
                                    str5 = null;
                                }
                            }
                            String strValueOf2 = String.valueOf(jLongValue2);
                            iOrdinal3 = wh9Var2.ordinal();
                            if (iOrdinal3 != 2) {
                                if (iOrdinal3 != 3) {
                                    if (iOrdinal3 == 6) {
                                        string = wmjVar.e;
                                    }
                                } else if (string == null) {
                                    if (num7 == null) {
                                        obj2 = "";
                                    } else {
                                        obj2 = num7;
                                    }
                                    string = xcg.y1("Episode " + obj2).toString();
                                }
                            } else if (string == null) {
                                if (num7 != null) {
                                    obj = num7;
                                } else if (num6 == null) {
                                    obj = "";
                                } else {
                                    obj = num6;
                                }
                                string = xcg.y1("Season " + obj).toString();
                            }
                            if (string == null) {
                                str2 = "";
                            } else {
                                str2 = string;
                            }
                            if (str != null) {
                                numG0 = edg.G0(10, xcg.x1(4, str));
                            } else {
                                numG0 = null;
                            }
                            if (str5 != null) {
                                strConcat = "https://image.tmdb.org/t/p/w500".concat(str5);
                            } else {
                                strConcat = null;
                            }
                            String str7 = wmjVar.f;
                            if (str != null) {
                                strX1 = xcg.x1(10, str);
                            } else {
                                strX1 = null;
                            }
                            vkjVar = wmjVar.c;
                            if (vkjVar != null) {
                                num = vkjVar.a;
                                str3 = vkjVar.b;
                            } else {
                                num = null;
                                str3 = null;
                            }
                            if (vkjVar != null || (l3 = vkjVar.c) == null) {
                                numValueOf = null;
                            } else {
                                numValueOf = Integer.valueOf((int) l3.longValue());
                            }
                            if (wh9Var2 == wh9.v || num7 == null) {
                                num2 = num6;
                            } else {
                                num2 = num7;
                            }
                            if (wh9Var2 == wh9.w) {
                                num3 = num7;
                            } else {
                                num3 = null;
                            }
                            if (unjVar != null || (l2 = unjVar.a) == null) {
                                strValueOf = null;
                            } else {
                                strValueOf = String.valueOf(l2.longValue());
                            }
                            if (unjVar != null) {
                                str4 = unjVar.b;
                            } else {
                                str4 = null;
                            }
                            String str8 = wmjVar.r;
                            l = wmjVar.s;
                            if (l != null) {
                                jLongValue = l.longValue();
                            } else {
                                jLongValue = 0;
                            }
                            long j = jLongValue;
                            String str9 = wmjVar.t;
                            if (wh9Var2 == wh9.t || (num5 = wmjVar.o) == null || num5.intValue() <= 0) {
                                num4 = null;
                            } else {
                                num4 = num5;
                            }
                            return new xrj(wh9Var2, strValueOf2, str2, numG0, strConcat, str7, strX1, num, str3, numValueOf, num2, num3, strValueOf, str4, str8, j, str9, num4);
                        }
                        break;
                    case -991716523:
                        if (str6.equals("person")) {
                            wh9Var = wh9.z;
                            wh9Var2 = wh9Var;
                            unjVar = wmjVar.p;
                            if (unjVar == null) {
                                unjVar = wmjVar.q;
                            }
                            iOrdinal = wh9Var2.ordinal();
                            if (iOrdinal == 0) {
                                str = wmjVar.l;
                            } else if (iOrdinal != 1) {
                                str = wmjVar.n;
                            } else {
                                str = wmjVar.m;
                            }
                            iOrdinal2 = wh9Var2.ordinal();
                            if (iOrdinal2 != 2) {
                                if (iOrdinal2 != 3) {
                                    if (iOrdinal2 == 6) {
                                        str5 = wmjVar.k;
                                    }
                                } else if (unjVar != null) {
                                    str5 = wmjVar.j;
                                } else {
                                    str5 = wmjVar.j;
                                }
                            } else if (str5 == null) {
                                if (unjVar != null) {
                                    str5 = unjVar.d;
                                } else {
                                    str5 = null;
                                }
                            }
                            String strValueOf3 = String.valueOf(jLongValue2);
                            iOrdinal3 = wh9Var2.ordinal();
                            if (iOrdinal3 != 2) {
                                if (iOrdinal3 != 3) {
                                    if (iOrdinal3 == 6) {
                                        string = wmjVar.e;
                                    }
                                } else if (string == null) {
                                    if (num7 == null) {
                                        obj2 = "";
                                    } else {
                                        obj2 = num7;
                                    }
                                    string = xcg.y1("Episode " + obj2).toString();
                                }
                            } else if (string == null) {
                                if (num7 != null) {
                                    obj = num7;
                                } else if (num6 == null) {
                                    obj = "";
                                } else {
                                    obj = num6;
                                }
                                string = xcg.y1("Season " + obj).toString();
                            }
                            if (string == null) {
                                str2 = "";
                            } else {
                                str2 = string;
                            }
                            if (str != null) {
                                numG0 = edg.G0(10, xcg.x1(4, str));
                            } else {
                                numG0 = null;
                            }
                            if (str5 != null) {
                                strConcat = "https://image.tmdb.org/t/p/w500".concat(str5);
                            } else {
                                strConcat = null;
                            }
                            String str10 = wmjVar.f;
                            if (str != null) {
                                strX1 = xcg.x1(10, str);
                            } else {
                                strX1 = null;
                            }
                            vkjVar = wmjVar.c;
                            if (vkjVar != null) {
                                num = vkjVar.a;
                                str3 = vkjVar.b;
                            } else {
                                num = null;
                                str3 = null;
                            }
                            if (vkjVar != null) {
                                numValueOf = null;
                            } else {
                                numValueOf = null;
                            }
                            if (wh9Var2 == wh9.v) {
                                num2 = num6;
                            } else {
                                num2 = num6;
                            }
                            if (wh9Var2 == wh9.w) {
                                num3 = num7;
                            } else {
                                num3 = null;
                            }
                            if (unjVar != null) {
                                strValueOf = null;
                            } else {
                                strValueOf = null;
                            }
                            if (unjVar != null) {
                                str4 = unjVar.b;
                            } else {
                                str4 = null;
                            }
                            String str11 = wmjVar.r;
                            l = wmjVar.s;
                            if (l != null) {
                                jLongValue = l.longValue();
                            } else {
                                jLongValue = 0;
                            }
                            long j2 = jLongValue;
                            String str12 = wmjVar.t;
                            if (wh9Var2 == wh9.t) {
                                num4 = null;
                            } else {
                                num4 = null;
                            }
                            return new xrj(wh9Var2, strValueOf3, str2, numG0, strConcat, str10, strX1, num, str3, numValueOf, num2, num3, strValueOf, str4, str11, j2, str12, num4);
                        }
                        break;
                    case -906335517:
                        if (str6.equals("season")) {
                            wh9Var = wh9.v;
                            wh9Var2 = wh9Var;
                            unjVar = wmjVar.p;
                            if (unjVar == null) {
                                unjVar = wmjVar.q;
                            }
                            iOrdinal = wh9Var2.ordinal();
                            if (iOrdinal == 0) {
                                str = wmjVar.l;
                            } else if (iOrdinal != 1) {
                                str = wmjVar.n;
                            } else {
                                str = wmjVar.m;
                            }
                            iOrdinal2 = wh9Var2.ordinal();
                            if (iOrdinal2 != 2) {
                                if (iOrdinal2 != 3) {
                                    if (iOrdinal2 == 6) {
                                        str5 = wmjVar.k;
                                    }
                                } else if (unjVar != null) {
                                    str5 = wmjVar.j;
                                } else {
                                    str5 = wmjVar.j;
                                }
                            } else if (str5 == null) {
                                if (unjVar != null) {
                                    str5 = unjVar.d;
                                } else {
                                    str5 = null;
                                }
                            }
                            String strValueOf4 = String.valueOf(jLongValue2);
                            iOrdinal3 = wh9Var2.ordinal();
                            if (iOrdinal3 != 2) {
                                if (iOrdinal3 != 3) {
                                    if (iOrdinal3 == 6) {
                                        string = wmjVar.e;
                                    }
                                } else if (string == null) {
                                    if (num7 == null) {
                                        obj2 = "";
                                    } else {
                                        obj2 = num7;
                                    }
                                    string = xcg.y1("Episode " + obj2).toString();
                                }
                            } else if (string == null) {
                                if (num7 != null) {
                                    obj = num7;
                                } else if (num6 == null) {
                                    obj = "";
                                } else {
                                    obj = num6;
                                }
                                string = xcg.y1("Season " + obj).toString();
                            }
                            if (string == null) {
                                str2 = "";
                            } else {
                                str2 = string;
                            }
                            if (str != null) {
                                numG0 = edg.G0(10, xcg.x1(4, str));
                            } else {
                                numG0 = null;
                            }
                            if (str5 != null) {
                                strConcat = "https://image.tmdb.org/t/p/w500".concat(str5);
                            } else {
                                strConcat = null;
                            }
                            String str13 = wmjVar.f;
                            if (str != null) {
                                strX1 = xcg.x1(10, str);
                            } else {
                                strX1 = null;
                            }
                            vkjVar = wmjVar.c;
                            if (vkjVar != null) {
                                num = vkjVar.a;
                                str3 = vkjVar.b;
                            } else {
                                num = null;
                                str3 = null;
                            }
                            if (vkjVar != null) {
                                numValueOf = null;
                            } else {
                                numValueOf = null;
                            }
                            if (wh9Var2 == wh9.v) {
                                num2 = num6;
                            } else {
                                num2 = num6;
                            }
                            if (wh9Var2 == wh9.w) {
                                num3 = num7;
                            } else {
                                num3 = null;
                            }
                            if (unjVar != null) {
                                strValueOf = null;
                            } else {
                                strValueOf = null;
                            }
                            if (unjVar != null) {
                                str4 = unjVar.b;
                            } else {
                                str4 = null;
                            }
                            String str14 = wmjVar.r;
                            l = wmjVar.s;
                            if (l != null) {
                                jLongValue = l.longValue();
                            } else {
                                jLongValue = 0;
                            }
                            long j3 = jLongValue;
                            String str15 = wmjVar.t;
                            if (wh9Var2 == wh9.t) {
                                num4 = null;
                            } else {
                                num4 = null;
                            }
                            return new xrj(wh9Var2, strValueOf4, str2, numG0, strConcat, str13, strX1, num, str3, numValueOf, num2, num3, strValueOf, str4, str14, j3, str15, num4);
                        }
                        break;
                    case 3529469:
                        if (str6.equals("show")) {
                            wh9Var = wh9.u;
                            wh9Var2 = wh9Var;
                            unjVar = wmjVar.p;
                            if (unjVar == null) {
                                unjVar = wmjVar.q;
                            }
                            iOrdinal = wh9Var2.ordinal();
                            if (iOrdinal == 0) {
                                str = wmjVar.l;
                            } else if (iOrdinal != 1) {
                                str = wmjVar.n;
                            } else {
                                str = wmjVar.m;
                            }
                            iOrdinal2 = wh9Var2.ordinal();
                            if (iOrdinal2 != 2) {
                                if (iOrdinal2 != 3) {
                                    if (iOrdinal2 == 6) {
                                        str5 = wmjVar.k;
                                    }
                                } else if (unjVar != null) {
                                    str5 = wmjVar.j;
                                } else {
                                    str5 = wmjVar.j;
                                }
                            } else if (str5 == null) {
                                if (unjVar != null) {
                                    str5 = unjVar.d;
                                } else {
                                    str5 = null;
                                }
                            }
                            String strValueOf5 = String.valueOf(jLongValue2);
                            iOrdinal3 = wh9Var2.ordinal();
                            if (iOrdinal3 != 2) {
                                if (iOrdinal3 != 3) {
                                    if (iOrdinal3 == 6) {
                                        string = wmjVar.e;
                                    }
                                } else if (string == null) {
                                    if (num7 == null) {
                                        obj2 = "";
                                    } else {
                                        obj2 = num7;
                                    }
                                    string = xcg.y1("Episode " + obj2).toString();
                                }
                            } else if (string == null) {
                                if (num7 != null) {
                                    obj = num7;
                                } else if (num6 == null) {
                                    obj = "";
                                } else {
                                    obj = num6;
                                }
                                string = xcg.y1("Season " + obj).toString();
                            }
                            if (string == null) {
                                str2 = "";
                            } else {
                                str2 = string;
                            }
                            if (str != null) {
                                numG0 = edg.G0(10, xcg.x1(4, str));
                            } else {
                                numG0 = null;
                            }
                            if (str5 != null) {
                                strConcat = "https://image.tmdb.org/t/p/w500".concat(str5);
                            } else {
                                strConcat = null;
                            }
                            String str16 = wmjVar.f;
                            if (str != null) {
                                strX1 = xcg.x1(10, str);
                            } else {
                                strX1 = null;
                            }
                            vkjVar = wmjVar.c;
                            if (vkjVar != null) {
                                num = vkjVar.a;
                                str3 = vkjVar.b;
                            } else {
                                num = null;
                                str3 = null;
                            }
                            if (vkjVar != null) {
                                numValueOf = null;
                            } else {
                                numValueOf = null;
                            }
                            if (wh9Var2 == wh9.v) {
                                num2 = num6;
                            } else {
                                num2 = num6;
                            }
                            if (wh9Var2 == wh9.w) {
                                num3 = num7;
                            } else {
                                num3 = null;
                            }
                            if (unjVar != null) {
                                strValueOf = null;
                            } else {
                                strValueOf = null;
                            }
                            if (unjVar != null) {
                                str4 = unjVar.b;
                            } else {
                                str4 = null;
                            }
                            String str17 = wmjVar.r;
                            l = wmjVar.s;
                            if (l != null) {
                                jLongValue = l.longValue();
                            } else {
                                jLongValue = 0;
                            }
                            long j4 = jLongValue;
                            String str18 = wmjVar.t;
                            if (wh9Var2 == wh9.t) {
                                num4 = null;
                            } else {
                                num4 = null;
                            }
                            return new xrj(wh9Var2, strValueOf5, str2, numG0, strConcat, str16, strX1, num, str3, numValueOf, num2, num3, strValueOf, str4, str17, j4, str18, num4);
                        }
                        break;
                    case 104087344:
                        if (str6.equals("movie")) {
                            wh9Var = wh9.t;
                            wh9Var2 = wh9Var;
                            unjVar = wmjVar.p;
                            if (unjVar == null) {
                                unjVar = wmjVar.q;
                            }
                            iOrdinal = wh9Var2.ordinal();
                            if (iOrdinal == 0) {
                                str = wmjVar.l;
                            } else if (iOrdinal != 1) {
                                str = wmjVar.n;
                            } else {
                                str = wmjVar.m;
                            }
                            iOrdinal2 = wh9Var2.ordinal();
                            if (iOrdinal2 != 2) {
                                if (iOrdinal2 != 3) {
                                    if (iOrdinal2 == 6) {
                                        str5 = wmjVar.k;
                                    }
                                } else if (unjVar != null) {
                                    str5 = wmjVar.j;
                                } else {
                                    str5 = wmjVar.j;
                                }
                            } else if (str5 == null) {
                                if (unjVar != null) {
                                    str5 = unjVar.d;
                                } else {
                                    str5 = null;
                                }
                            }
                            String strValueOf6 = String.valueOf(jLongValue2);
                            iOrdinal3 = wh9Var2.ordinal();
                            if (iOrdinal3 != 2) {
                                if (iOrdinal3 != 3) {
                                    if (iOrdinal3 == 6) {
                                        string = wmjVar.e;
                                    }
                                } else if (string == null) {
                                    if (num7 == null) {
                                        obj2 = "";
                                    } else {
                                        obj2 = num7;
                                    }
                                    string = xcg.y1("Episode " + obj2).toString();
                                }
                            } else if (string == null) {
                                if (num7 != null) {
                                    obj = num7;
                                } else if (num6 == null) {
                                    obj = "";
                                } else {
                                    obj = num6;
                                }
                                string = xcg.y1("Season " + obj).toString();
                            }
                            if (string == null) {
                                str2 = "";
                            } else {
                                str2 = string;
                            }
                            if (str != null) {
                                numG0 = edg.G0(10, xcg.x1(4, str));
                            } else {
                                numG0 = null;
                            }
                            if (str5 != null) {
                                strConcat = "https://image.tmdb.org/t/p/w500".concat(str5);
                            } else {
                                strConcat = null;
                            }
                            String str19 = wmjVar.f;
                            if (str != null) {
                                strX1 = xcg.x1(10, str);
                            } else {
                                strX1 = null;
                            }
                            vkjVar = wmjVar.c;
                            if (vkjVar != null) {
                                num = vkjVar.a;
                                str3 = vkjVar.b;
                            } else {
                                num = null;
                                str3 = null;
                            }
                            if (vkjVar != null) {
                                numValueOf = null;
                            } else {
                                numValueOf = null;
                            }
                            if (wh9Var2 == wh9.v) {
                                num2 = num6;
                            } else {
                                num2 = num6;
                            }
                            if (wh9Var2 == wh9.w) {
                                num3 = num7;
                            } else {
                                num3 = null;
                            }
                            if (unjVar != null) {
                                strValueOf = null;
                            } else {
                                strValueOf = null;
                            }
                            if (unjVar != null) {
                                str4 = unjVar.b;
                            } else {
                                str4 = null;
                            }
                            String str110 = wmjVar.r;
                            l = wmjVar.s;
                            if (l != null) {
                                jLongValue = l.longValue();
                            } else {
                                jLongValue = 0;
                            }
                            long j5 = jLongValue;
                            String str111 = wmjVar.t;
                            if (wh9Var2 == wh9.t) {
                                num4 = null;
                            } else {
                                num4 = null;
                            }
                            return new xrj(wh9Var2, strValueOf6, str2, numG0, strConcat, str19, strX1, num, str3, numValueOf, num2, num3, strValueOf, str4, str110, j5, str111, num4);
                        }
                        break;
                }
            }
        }
        return null;
    }

    public static List g(List list, List list2) {
        String str;
        list.getClass();
        if (list2.isEmpty()) {
            return mp4.q;
        }
        if (list.size() == 1) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            vtg vtgVar = (vtg) obj;
            if (!list2.isEmpty()) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    s6k s6kVar = (s6k) it.next();
                    String str2 = s6kVar.a;
                    int iOrdinal = vtgVar.c.ordinal();
                    if (iOrdinal == 0) {
                        str = "movies";
                    } else if (iOrdinal == 1) {
                        str = "shows";
                    } else if (iOrdinal != 2) {
                        str = iOrdinal != 3 ? "people" : "episodes";
                    } else {
                        str = "seasons";
                    }
                    if (e77.i(str2, str) && e77.i(s6kVar.b, edg.J0(vtgVar.d))) {
                        arrayList.add(obj);
                        break;
                    }
                }
            }
        }
        return arrayList;
    }

    public static sdd h(List list) {
        list.getClass();
        return new sdd(ql2.D0(list, 5000));
    }

    public static String i(long j) {
        return tb2.m("https://wetrakr.com/lists/", j);
    }

    public static nmj j(z48 z48Var) {
        z48Var.getClass();
        String strX1 = xcg.x1(100, xcg.y1(z48Var.b).toString());
        String str = z48Var.c;
        if (str == null) {
            str = "";
        }
        String strX2 = xcg.x1(2000, str);
        String str2 = z48Var.d;
        str2.getClass();
        if (!str2.equals("public") && !str2.equals("friends")) {
            str2 = "private";
        }
        String str3 = str2;
        Boolean boolValueOf = Boolean.valueOf(z48Var.f);
        if (!z48Var.i) {
            boolValueOf = null;
        }
        return new nmj(strX1, strX2, str3, boolValueOf, z48Var.g, z48Var.h);
    }
}
