package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import com.cinopsys.movieshows.R;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class jt4 extends f78 {
    public final /* synthetic */ byte c;
    public final boolean d;
    public final String e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jt4(byte b, boolean z) {
        super((byte) 3);
        this.c = b;
        switch (b) {
            case 1:
                super((byte) 3);
                this.d = z;
                this.e = z ? "anime" : "shows";
                break;
            default:
                this.d = z;
                this.e = z ? "anime" : "shows";
                break;
        }
    }

    public static oj8 B(String str) {
        if (str.length() < 16) {
            return null;
        }
        gu3 gu3Var = gu3.a;
        o37 o37VarE = gu3.E(str);
        if (o37VarE == null) {
            return null;
        }
        of5 of5Var = vah.b;
        return new oj8(o37VarE, rn3.b0(o37VarE, bf3.o()).a(), (byte) 12);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x02b7 A[Catch: Exception -> 0x02a6, TryCatch #2 {Exception -> 0x02a6, blocks: (B:95:0x029f, B:100:0x02b1, B:102:0x02b7, B:108:0x02dc, B:110:0x02e5, B:103:0x02c1, B:105:0x02c5, B:107:0x02d0, B:106:0x02ca), top: B:132:0x029f }] */
    /* JADX WARN: Code duplicated, block: B:103:0x02c1 A[Catch: Exception -> 0x02a6, TryCatch #2 {Exception -> 0x02a6, blocks: (B:95:0x029f, B:100:0x02b1, B:102:0x02b7, B:108:0x02dc, B:110:0x02e5, B:103:0x02c1, B:105:0x02c5, B:107:0x02d0, B:106:0x02ca), top: B:132:0x029f }] */
    /* JADX WARN: Code duplicated, block: B:105:0x02c5 A[Catch: Exception -> 0x02a6, TryCatch #2 {Exception -> 0x02a6, blocks: (B:95:0x029f, B:100:0x02b1, B:102:0x02b7, B:108:0x02dc, B:110:0x02e5, B:103:0x02c1, B:105:0x02c5, B:107:0x02d0, B:106:0x02ca), top: B:132:0x029f }] */
    /* JADX WARN: Code duplicated, block: B:106:0x02ca A[Catch: Exception -> 0x02a6, TryCatch #2 {Exception -> 0x02a6, blocks: (B:95:0x029f, B:100:0x02b1, B:102:0x02b7, B:108:0x02dc, B:110:0x02e5, B:103:0x02c1, B:105:0x02c5, B:107:0x02d0, B:106:0x02ca), top: B:132:0x029f }] */
    /* JADX WARN: Code duplicated, block: B:110:0x02e5 A[Catch: Exception -> 0x02a6, TRY_LEAVE, TryCatch #2 {Exception -> 0x02a6, blocks: (B:95:0x029f, B:100:0x02b1, B:102:0x02b7, B:108:0x02dc, B:110:0x02e5, B:103:0x02c1, B:105:0x02c5, B:107:0x02d0, B:106:0x02ca), top: B:132:0x029f }] */
    /* JADX WARN: Code duplicated, block: B:117:0x034c  */
    /* JADX WARN: Code duplicated, block: B:118:0x0357  */
    /* JADX WARN: Code duplicated, block: B:136:0x0217 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:143:0x0390 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x0102  */
    /* JADX WARN: Code duplicated, block: B:35:0x0114 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x0116  */
    /* JADX WARN: Code duplicated, block: B:38:0x0139  */
    /* JADX WARN: Code duplicated, block: B:41:0x0143  */
    /* JADX WARN: Code duplicated, block: B:43:0x0147  */
    /* JADX WARN: Code duplicated, block: B:45:0x0164  */
    /* JADX WARN: Code duplicated, block: B:50:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:54:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:56:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:58:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:59:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:62:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:64:0x0207  */
    /* JADX WARN: Code duplicated, block: B:66:0x020d  */
    /* JADX WARN: Code duplicated, block: B:72:0x0232  */
    /* JADX WARN: Code duplicated, block: B:75:0x024f  */
    /* JADX WARN: Code duplicated, block: B:77:0x0259  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:81:0x0273  */
    /* JADX WARN: Code duplicated, block: B:84:0x027e  */
    /* JADX WARN: Code duplicated, block: B:88:0x028a A[Catch: Exception -> 0x02a9, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Exception -> 0x02a9, blocks: (B:82:0x0275, B:88:0x028a), top: B:130:0x0275 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0296  */
    /* JADX WARN: Code duplicated, block: B:93:0x0299  */
    /* JADX WARN: Code duplicated, block: B:99:0x02ac  */
    /* JADX WARN: Instruction removed from duplicated block: B:110:0x02e5, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v10, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v11, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v17 */
    /* JADX WARN: Type inference failed for: r15v19, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v24 */
    /* JADX WARN: Type inference failed for: r15v25 */
    /* JADX WARN: Type inference failed for: r15v6, types: [java.lang.CharSequence, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v8, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r31v0 */
    /* JADX WARN: Type inference failed for: r31v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r31v2 */
    /* JADX WARN: Type inference failed for: r39v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    public static Serializable C(jt4 jt4Var, l7k l7kVar, int i, la3 la3Var) {
        gt4 gt4Var;
        wu4 wu4Var;
        l7k l7kVar2;
        int i2;
        jt4 jt4Var2;
        boolean z;
        v30 v30Var;
        String string;
        Enum enumT;
        v30 v30Var2;
        wu4 wu4Var2;
        String str;
        int iOrdinal;
        v30 v30Var3;
        l7k l7kVar3;
        jt4 jt4Var3;
        List list;
        int i3;
        v30 v30Var4;
        List listQ1;
        String strM;
        String string2;
        Object objQ;
        String str2;
        jt4 jt4Var4;
        String str3;
        int i4;
        l7k l7kVar4;
        List list2;
        ArrayList arrayList;
        Iterator it;
        ?? r8;
        Object next;
        int i5;
        jv1 jv1Var;
        oj8 oj8VarB;
        ja3 ja3Var;
        ?? H;
        String str4;
        boolean zEquals;
        ?? r9;
        String strR;
        String str5;
        List list3;
        String str6;
        v30 v30Var5;
        int i6;
        String strX1;
        Integer num;
        ?? ValueOf;
        oj8 oj8VarB2;
        String strX2;
        String strJ;
        ea8 ea8VarB;
        String str7;
        if (la3Var instanceof gt4) {
            gt4Var = (gt4) la3Var;
            int i7 = gt4Var.H;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                gt4Var.H = i7 - Integer.MIN_VALUE;
            } else {
                gt4Var = new gt4(jt4Var, la3Var);
            }
        } else {
            gt4Var = new gt4(jt4Var, la3Var);
        }
        Object objM0 = gt4Var.F;
        jc3 jc3Var = jc3.q;
        int i8 = gt4Var.H;
        byte b = 4;
        int i9 = 3;
        int i10 = 0;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        int i11 = 1;
        ja3 ja3Var2 = null;
        if (i8 != 0) {
            if (i8 == 1) {
                z = gt4Var.E;
                i2 = gt4Var.D;
                wu4Var = gt4Var.x;
                l7kVar2 = gt4Var.w;
                jt4Var2 = gt4Var.v;
                d26.N(objM0);
            } else {
                if (i8 == 2) {
                    z = gt4Var.E;
                    i2 = gt4Var.D;
                    str = gt4Var.z;
                    v30Var2 = gt4Var.y;
                    wu4 wu4Var3 = gt4Var.x;
                    l7k l7kVar5 = gt4Var.w;
                    jt4 jt4Var5 = gt4Var.v;
                    d26.N(objM0);
                    wu4Var2 = wu4Var3;
                    l7kVar2 = l7kVar5;
                    jt4Var2 = jt4Var5;
                    iOrdinal = ((uv1) objM0).ordinal();
                    if (iOrdinal == 0) {
                        gt4Var.v = jt4Var2;
                        gt4Var.w = l7kVar2;
                        gt4Var.x = null;
                        gt4Var.y = v30Var2;
                        gt4Var.z = null;
                        gt4Var.D = i2;
                        gt4Var.E = z;
                        gt4Var.H = 3;
                        objM0 = leg.M0(gt4Var, new f7(str, z ? 1 : 0, ja3Var2, b), wu4Var2.a, true, false);
                        if (objM0 != jc3Var) {
                            v30Var3 = v30Var2;
                            l7kVar3 = l7kVar2;
                            jt4Var3 = jt4Var2;
                            list = (List) objM0;
                            int i12 = i2;
                            boolean z5 = z;
                            i3 = i12;
                            v30Var4 = v30Var3;
                            listQ1 = ql2.q1(list, 15);
                            gu3 gu3Var = gu3.a;
                            strM = gu3.M();
                            string2 = ia8.c(gu3.N(), new zq3(z4 ? 1 : 0, z3 ? 1 : 0, i11, i9)).toString();
                            ht4 ht4Var = new ht4(l7kVar3, ja3Var2, z2 ? 1 : 0);
                            gt4Var.v = jt4Var3;
                            gt4Var.w = l7kVar3;
                            gt4Var.x = null;
                            gt4Var.y = v30Var4;
                            gt4Var.z = null;
                            gt4Var.A = listQ1;
                            gt4Var.B = strM;
                            gt4Var.C = string2;
                            gt4Var.D = i3;
                            gt4Var.E = z5;
                            gt4Var.H = 5;
                            ef8 ef8Var = xf2.a;
                            objQ = bv3.q(gt4Var, new c0((byte) 21, ja3Var2, listQ1, ht4Var));
                            if (objQ != jc3Var) {
                                str2 = strM;
                                jt4Var4 = jt4Var3;
                                objM0 = objQ;
                                str3 = string2;
                            }
                        }
                    } else {
                        if (iOrdinal != 1) {
                            qp3.c();
                            return null;
                        }
                        gu3 gu3Var2 = gu3.a;
                        String strI = gu3.I();
                        gt4Var.v = jt4Var2;
                        gt4Var.w = l7kVar2;
                        gt4Var.x = null;
                        gt4Var.y = v30Var2;
                        gt4Var.z = null;
                        gt4Var.D = i2;
                        gt4Var.E = z;
                        gt4Var.H = 4;
                        objM0 = leg.M0(gt4Var, new j7(z ? 1 : 0, (ja3) null, str, strI), wu4Var2.a, true, false);
                        if (objM0 != jc3Var) {
                            v30Var3 = v30Var2;
                            l7kVar3 = l7kVar2;
                            jt4Var3 = jt4Var2;
                            list = (List) objM0;
                            int i13 = i2;
                            boolean z6 = z;
                            i3 = i13;
                            v30Var4 = v30Var3;
                            listQ1 = ql2.q1(list, 15);
                            gu3 gu3Var3 = gu3.a;
                            strM = gu3.M();
                            string2 = ia8.c(gu3.N(), new zq3(z4 ? 1 : 0, z3 ? 1 : 0, i11, i9)).toString();
                            ht4 ht4Var2 = new ht4(l7kVar3, ja3Var2, z2 ? 1 : 0);
                            gt4Var.v = jt4Var3;
                            gt4Var.w = l7kVar3;
                            gt4Var.x = null;
                            gt4Var.y = v30Var4;
                            gt4Var.z = null;
                            gt4Var.A = listQ1;
                            gt4Var.B = strM;
                            gt4Var.C = string2;
                            gt4Var.D = i3;
                            gt4Var.E = z6;
                            gt4Var.H = 5;
                            ef8 ef8Var2 = xf2.a;
                            objQ = bv3.q(gt4Var, new c0((byte) 21, ja3Var2, listQ1, ht4Var2));
                            if (objQ != jc3Var) {
                                str2 = strM;
                                jt4Var4 = jt4Var3;
                                objM0 = objQ;
                                str3 = string2;
                            }
                        }
                    }
                    return jc3Var;
                }
                if (i8 == 3) {
                    z = gt4Var.E;
                    i2 = gt4Var.D;
                    v30Var3 = gt4Var.y;
                    l7kVar3 = gt4Var.w;
                    jt4Var3 = gt4Var.v;
                    d26.N(objM0);
                    list = (List) objM0;
                    int i14 = i2;
                    boolean z7 = z;
                    i3 = i14;
                    v30Var4 = v30Var3;
                    listQ1 = ql2.q1(list, 15);
                    gu3 gu3Var4 = gu3.a;
                    strM = gu3.M();
                    string2 = ia8.c(gu3.N(), new zq3(z4 ? 1 : 0, z3 ? 1 : 0, i11, i9)).toString();
                    ht4 ht4Var3 = new ht4(l7kVar3, ja3Var2, z2 ? 1 : 0);
                    gt4Var.v = jt4Var3;
                    gt4Var.w = l7kVar3;
                    gt4Var.x = null;
                    gt4Var.y = v30Var4;
                    gt4Var.z = null;
                    gt4Var.A = listQ1;
                    gt4Var.B = strM;
                    gt4Var.C = string2;
                    gt4Var.D = i3;
                    gt4Var.E = z7;
                    gt4Var.H = 5;
                    ef8 ef8Var3 = xf2.a;
                    objQ = bv3.q(gt4Var, new c0((byte) 21, ja3Var2, listQ1, ht4Var3));
                    if (objQ != jc3Var) {
                        str2 = strM;
                        jt4Var4 = jt4Var3;
                        objM0 = objQ;
                        str3 = string2;
                    }
                    return jc3Var;
                }
                if (i8 == 4) {
                    z = gt4Var.E;
                    i2 = gt4Var.D;
                    v30Var3 = gt4Var.y;
                    l7kVar3 = gt4Var.w;
                    jt4Var3 = gt4Var.v;
                    d26.N(objM0);
                    list = (List) objM0;
                    int i15 = i2;
                    boolean z8 = z;
                    i3 = i15;
                    v30Var4 = v30Var3;
                    listQ1 = ql2.q1(list, 15);
                    gu3 gu3Var5 = gu3.a;
                    strM = gu3.M();
                    string2 = ia8.c(gu3.N(), new zq3(z4 ? 1 : 0, z3 ? 1 : 0, i11, i9)).toString();
                    ht4 ht4Var4 = new ht4(l7kVar3, ja3Var2, z2 ? 1 : 0);
                    gt4Var.v = jt4Var3;
                    gt4Var.w = l7kVar3;
                    gt4Var.x = null;
                    gt4Var.y = v30Var4;
                    gt4Var.z = null;
                    gt4Var.A = listQ1;
                    gt4Var.B = strM;
                    gt4Var.C = string2;
                    gt4Var.D = i3;
                    gt4Var.E = z8;
                    gt4Var.H = 5;
                    ef8 ef8Var4 = xf2.a;
                    objQ = bv3.q(gt4Var, new c0((byte) 21, ja3Var2, listQ1, ht4Var4));
                    if (objQ != jc3Var) {
                        str2 = strM;
                        jt4Var4 = jt4Var3;
                        objM0 = objQ;
                        str3 = string2;
                    }
                    return jc3Var;
                }
                if (i8 != 5) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i3 = gt4Var.D;
                str3 = gt4Var.C;
                str2 = gt4Var.B;
                listQ1 = gt4Var.A;
                v30Var4 = gt4Var.y;
                l7kVar3 = gt4Var.w;
                jt4Var4 = gt4Var.v;
                d26.N(objM0);
            }
            i4 = i3;
            l7kVar4 = l7kVar3;
            list2 = (List) objM0;
            arrayList = new ArrayList();
            it = listQ1.iterator();
            r8 = "";
            while (it.hasNext()) {
                next = it.next();
                i5 = i10 + 1;
                if (i10 < 0) {
                    ?? r39 = ja3Var2;
                    bn1.b0();
                    throw r39;
                }
                jv1Var = (jv1) next;
                String str8 = jv1Var.o;
                jt4Var4.getClass();
                oj8VarB = B(str8);
                ja3Var = ja3Var2;
                if (oj8VarB != null) {
                    H = ((ea8) oj8VarB.u).toString();
                } else {
                    H = xcg.x1(10, jv1Var.o);
                }
                try {
                    if (H.equals(str2)) {
                        H = l7kVar4.a.getString(R.string.widget_today);
                    } else if (H.equals(str3)) {
                        H = l7kVar4.a.getString(R.string.widget_tomorrow);
                    } else {
                        try {
                            gu3 gu3Var6 = gu3.a;
                            str4 = str3;
                            try {
                                H = gu3.h(ca8.b(ea8.Companion, H), gu3.H());
                            } catch (Exception unused) {
                            }
                        } catch (Exception unused2) {
                            str4 = str3;
                        }
                        H.getClass();
                        zEquals = H.equals(r8);
                        r9 = r8;
                        if (!zEquals) {
                            arrayList.add(new a8k(H));
                            r9 = H;
                        }
                        Iterator it2 = it;
                        String strN = lra.n(jv1Var.k, jv1Var.l, jv1Var.a, "|", "|");
                        if (v30Var4 != null || (strR = q6e.R(v30Var4, jv1Var.c, jv1Var.y)) == null) {
                            strR = jv1Var.c;
                        }
                        Bitmap bitmap = (Bitmap) list2.get(i10);
                        String strA = l7kVar4.f.a(jv1Var.e);
                        str5 = jv1Var.o;
                        oj8VarB2 = B(str5);
                        if (oj8VarB2 != null) {
                            list3 = list2;
                            try {
                                strX2 = ((ea8) oj8VarB2.u).toString();
                            } catch (Exception unused3) {
                                str6 = strR;
                                v30Var5 = v30Var4;
                                i6 = 10;
                                strX1 = xcg.x1(i6, str5);
                                String str9 = jv1Var.a;
                                int i16 = jv1Var.k;
                                int i17 = jv1Var.l;
                                String str10 = jv1Var.m;
                                String str11 = strX1;
                                String str12 = jv1Var.x;
                                jt4 jt4Var6 = jt4Var4;
                                String str13 = str2;
                                StringBuilder sbT = tb2.t("cinopsys://progress/", jt4Var4.e, "/calendar?show=", str9, "&season=");
                                sbT.append(i16);
                                sbT.append("&episode=");
                                sbT.append(i17);
                                qv4 qv4VarS = xuh.s(l7kVar4, i4, str9, i16, i17, str10, str12, sbT.toString());
                                wv0 wv0Var = l7kVar4.d;
                                String str14 = jv1Var.a;
                                num = jv1Var.b;
                                if (num != null) {
                                    ValueOf = String.valueOf(num.intValue());
                                } else {
                                    ValueOf = ja3Var;
                                }
                                arrayList.add(new z7k(strN, str6, bitmap, strA, str11, qv4VarS, rv3.a("show", wv0Var, str14, ValueOf, null, false, 240)));
                                jt4Var4 = jt4Var6;
                                str3 = str4;
                                ja3Var2 = ja3Var;
                                i10 = i5;
                                it = it2;
                                list2 = list3;
                                v30Var4 = v30Var5;
                                str2 = str13;
                                r8 = r9;
                            }
                        } else {
                            list3 = list2;
                            i6 = 10;
                            try {
                                strX2 = xcg.x1(10, str5);
                            } catch (Exception unused4) {
                                str6 = strR;
                                v30Var5 = v30Var4;
                                strX1 = xcg.x1(i6, str5);
                            }
                        }
                        if (oj8VarB2 != null) {
                            gu3 gu3Var7 = gu3.a;
                            str6 = strR;
                            try {
                                o37 o37Var = (o37) oj8VarB2.t;
                                if (gu3.c) {
                                    str7 = "HH:mm";
                                } else {
                                    str7 = "h:mm a";
                                }
                                v30Var5 = v30Var4;
                                try {
                                    strJ = gu3.j(o37Var, str7);
                                } catch (Exception unused5) {
                                    i6 = 10;
                                    strX1 = xcg.x1(i6, str5);
                                }
                            } catch (Exception unused6) {
                                v30Var5 = v30Var4;
                                i6 = 10;
                                strX1 = xcg.x1(i6, str5);
                                String str15 = jv1Var.a;
                                int i18 = jv1Var.k;
                                int i19 = jv1Var.l;
                                String str16 = jv1Var.m;
                                String str17 = strX1;
                                String str18 = jv1Var.x;
                                jt4 jt4Var7 = jt4Var4;
                                String str19 = str2;
                                StringBuilder sbT2 = tb2.t("cinopsys://progress/", jt4Var4.e, "/calendar?show=", str15, "&season=");
                                sbT2.append(i18);
                                sbT2.append("&episode=");
                                sbT2.append(i19);
                                qv4 qv4VarS2 = xuh.s(l7kVar4, i4, str15, i18, i19, str16, str18, sbT2.toString());
                                wv0 wv0Var2 = l7kVar4.d;
                                String str110 = jv1Var.a;
                                num = jv1Var.b;
                                if (num != null) {
                                    ValueOf = String.valueOf(num.intValue());
                                } else {
                                    ValueOf = ja3Var;
                                }
                                arrayList.add(new z7k(strN, str6, bitmap, strA, str17, qv4VarS2, rv3.a("show", wv0Var2, str110, ValueOf, null, false, 240)));
                                jt4Var4 = jt4Var7;
                                str3 = str4;
                                ja3Var2 = ja3Var;
                                i10 = i5;
                                it = it2;
                                list2 = list3;
                                v30Var4 = v30Var5;
                                str2 = str19;
                                r8 = r9;
                            }
                        } else {
                            str6 = strR;
                            v30Var5 = v30Var4;
                            strJ = "";
                        }
                        if (strX2.equals(str2)) {
                            strX1 = l7kVar4.a.getString(R.string.widget_today);
                        } else {
                            gu3 gu3Var8 = gu3.a;
                            if (oj8VarB2 != null) {
                                ea8VarB = (ea8) oj8VarB2.u;
                            } else {
                                ea8VarB = ca8.b(ea8.Companion, strX2);
                            }
                            strX1 = gu3.h(ea8VarB, gu3.b("MMMEEEd", "EEE, MMM d"));
                        }
                        strX1.getClass();
                        if (strJ.length() > 0) {
                            strX1 = strX1 + l7kVar4.a.getString(R.string.widget_time_separator) + strJ;
                        }
                        String str111 = jv1Var.a;
                        int i110 = jv1Var.k;
                        int i111 = jv1Var.l;
                        String str112 = jv1Var.m;
                        String str113 = strX1;
                        String str114 = jv1Var.x;
                        jt4 jt4Var8 = jt4Var4;
                        String str115 = str2;
                        StringBuilder sbT3 = tb2.t("cinopsys://progress/", jt4Var4.e, "/calendar?show=", str111, "&season=");
                        sbT3.append(i110);
                        sbT3.append("&episode=");
                        sbT3.append(i111);
                        qv4 qv4VarS3 = xuh.s(l7kVar4, i4, str111, i110, i111, str112, str114, sbT3.toString());
                        wv0 wv0Var3 = l7kVar4.d;
                        String str116 = jv1Var.a;
                        num = jv1Var.b;
                        if (num != null) {
                            ValueOf = String.valueOf(num.intValue());
                        } else {
                            ValueOf = ja3Var;
                        }
                        arrayList.add(new z7k(strN, str6, bitmap, strA, str113, qv4VarS3, rv3.a("show", wv0Var3, str116, ValueOf, null, false, 240)));
                        jt4Var4 = jt4Var8;
                        str3 = str4;
                        ja3Var2 = ja3Var;
                        i10 = i5;
                        it = it2;
                        list2 = list3;
                        v30Var4 = v30Var5;
                        str2 = str115;
                        r8 = r9;
                    }
                    oj8VarB2 = B(str5);
                    if (oj8VarB2 != null) {
                        list3 = list2;
                        strX2 = ((ea8) oj8VarB2.u).toString();
                    } else {
                        list3 = list2;
                        i6 = 10;
                        strX2 = xcg.x1(10, str5);
                    }
                    if (oj8VarB2 != null) {
                        gu3 gu3Var9 = gu3.a;
                        str6 = strR;
                        o37 o37Var2 = (o37) oj8VarB2.t;
                        if (gu3.c) {
                            str7 = "HH:mm";
                        } else {
                            str7 = "h:mm a";
                        }
                        v30Var5 = v30Var4;
                        strJ = gu3.j(o37Var2, str7);
                    } else {
                        str6 = strR;
                        v30Var5 = v30Var4;
                        strJ = "";
                    }
                    if (strX2.equals(str2)) {
                        strX1 = l7kVar4.a.getString(R.string.widget_today);
                    } else {
                        gu3 gu3Var10 = gu3.a;
                        if (oj8VarB2 != null) {
                            ea8VarB = (ea8) oj8VarB2.u;
                        } else {
                            ea8VarB = ca8.b(ea8.Companion, strX2);
                        }
                        strX1 = gu3.h(ea8VarB, gu3.b("MMMEEEd", "EEE, MMM d"));
                    }
                    strX1.getClass();
                    if (strJ.length() > 0) {
                        strX1 = strX1 + l7kVar4.a.getString(R.string.widget_time_separator) + strJ;
                    }
                } catch (Exception unused7) {
                    list3 = list2;
                }
                str4 = str3;
                H.getClass();
                zEquals = H.equals(r8);
                r9 = r8;
                if (!zEquals) {
                    arrayList.add(new a8k(H));
                    r9 = H;
                }
                Iterator it3 = it;
                String strN2 = lra.n(jv1Var.k, jv1Var.l, jv1Var.a, "|", "|");
                if (v30Var4 != null) {
                    strR = jv1Var.c;
                } else {
                    strR = jv1Var.c;
                }
                Bitmap bitmap2 = (Bitmap) list2.get(i10);
                String strA2 = l7kVar4.f.a(jv1Var.e);
                str5 = jv1Var.o;
                String str117 = jv1Var.a;
                int i112 = jv1Var.k;
                int i113 = jv1Var.l;
                String str118 = jv1Var.m;
                String str119 = strX1;
                String str1110 = jv1Var.x;
                jt4 jt4Var9 = jt4Var4;
                String str1111 = str2;
                StringBuilder sbT4 = tb2.t("cinopsys://progress/", jt4Var4.e, "/calendar?show=", str117, "&season=");
                sbT4.append(i112);
                sbT4.append("&episode=");
                sbT4.append(i113);
                qv4 qv4VarS4 = xuh.s(l7kVar4, i4, str117, i112, i113, str118, str1110, sbT4.toString());
                wv0 wv0Var4 = l7kVar4.d;
                String str1112 = jv1Var.a;
                num = jv1Var.b;
                if (num != null) {
                    ValueOf = String.valueOf(num.intValue());
                } else {
                    ValueOf = ja3Var;
                }
                arrayList.add(new z7k(strN2, str6, bitmap2, strA2, str119, qv4VarS4, rv3.a("show", wv0Var4, str1112, ValueOf, null, false, 240)));
                jt4Var4 = jt4Var9;
                str3 = str4;
                ja3Var2 = ja3Var;
                i10 = i5;
                it = it3;
                list2 = list3;
                v30Var4 = v30Var5;
                str2 = str1111;
                r8 = r9;
            }
            return arrayList;
        }
        d26.N(objM0);
        wu4Var = (wu4) l7kVar.g.h.b();
        boolean z9 = jt4Var.d;
        if (z9) {
            oyc oycVar = ((l0f) l7kVar.g.a.U.getValue()).j;
            gt4Var.v = jt4Var;
            gt4Var.w = l7kVar;
            gt4Var.x = wu4Var;
            gt4Var.D = i;
            gt4Var.E = z9;
            gt4Var.H = 1;
            Object objV = bf3.v(oycVar, gt4Var);
            if (objV != jc3Var) {
                jt4Var2 = jt4Var;
                z = z9;
                objM0 = objV;
                l7kVar2 = l7kVar;
                i2 = i;
            }
        } else {
            l7kVar2 = l7kVar;
            i2 = i;
            jt4Var2 = jt4Var;
            z = z9;
            v30Var = null;
            gu3 gu3Var11 = gu3.a;
            string = rn3.t(gu3.N(), gu3.J()).toString();
            gt4Var.v = jt4Var2;
            gt4Var.w = l7kVar2;
            gt4Var.x = wu4Var;
            gt4Var.y = v30Var;
            gt4Var.z = string;
            gt4Var.D = i2;
            gt4Var.E = z;
            gt4Var.H = 2;
            enumT = q6e.t(l7kVar2, i2, gt4Var);
            if (enumT != jc3Var) {
                v30Var2 = v30Var;
                objM0 = enumT;
                wu4Var2 = wu4Var;
                str = string;
                iOrdinal = ((uv1) objM0).ordinal();
                if (iOrdinal == 0) {
                    gt4Var.v = jt4Var2;
                    gt4Var.w = l7kVar2;
                    gt4Var.x = null;
                    gt4Var.y = v30Var2;
                    gt4Var.z = null;
                    gt4Var.D = i2;
                    gt4Var.E = z;
                    gt4Var.H = 3;
                    objM0 = leg.M0(gt4Var, new f7(str, z ? 1 : 0, ja3Var2, b), wu4Var2.a, true, false);
                    if (objM0 != jc3Var) {
                        v30Var3 = v30Var2;
                        l7kVar3 = l7kVar2;
                        jt4Var3 = jt4Var2;
                        list = (List) objM0;
                        int i114 = i2;
                        boolean z10 = z;
                        i3 = i114;
                        v30Var4 = v30Var3;
                        listQ1 = ql2.q1(list, 15);
                        gu3 gu3Var12 = gu3.a;
                        strM = gu3.M();
                        string2 = ia8.c(gu3.N(), new zq3(z4 ? 1 : 0, z3 ? 1 : 0, i11, i9)).toString();
                        ht4 ht4Var5 = new ht4(l7kVar3, ja3Var2, z2 ? 1 : 0);
                        gt4Var.v = jt4Var3;
                        gt4Var.w = l7kVar3;
                        gt4Var.x = null;
                        gt4Var.y = v30Var4;
                        gt4Var.z = null;
                        gt4Var.A = listQ1;
                        gt4Var.B = strM;
                        gt4Var.C = string2;
                        gt4Var.D = i3;
                        gt4Var.E = z10;
                        gt4Var.H = 5;
                        ef8 ef8Var5 = xf2.a;
                        objQ = bv3.q(gt4Var, new c0((byte) 21, ja3Var2, listQ1, ht4Var5));
                        if (objQ != jc3Var) {
                            str2 = strM;
                            jt4Var4 = jt4Var3;
                            objM0 = objQ;
                            str3 = string2;
                            i4 = i3;
                            l7kVar4 = l7kVar3;
                            list2 = (List) objM0;
                            arrayList = new ArrayList();
                            it = listQ1.iterator();
                            r8 = "";
                            while (it.hasNext()) {
                                next = it.next();
                                i5 = i10 + 1;
                                if (i10 < 0) {
                                    ?? r310 = ja3Var2;
                                    bn1.b0();
                                    throw r310;
                                }
                                jv1Var = (jv1) next;
                                String str20 = jv1Var.o;
                                jt4Var4.getClass();
                                oj8VarB = B(str20);
                                ja3Var = ja3Var2;
                                if (oj8VarB != null) {
                                    H = ((ea8) oj8VarB.u).toString();
                                } else {
                                    H = xcg.x1(10, jv1Var.o);
                                }
                                if (H.equals(str2)) {
                                    H = l7kVar4.a.getString(R.string.widget_today);
                                } else if (H.equals(str3)) {
                                    H = l7kVar4.a.getString(R.string.widget_tomorrow);
                                } else {
                                    gu3 gu3Var13 = gu3.a;
                                    str4 = str3;
                                    H = gu3.h(ca8.b(ea8.Companion, H), gu3.H());
                                    H.getClass();
                                    zEquals = H.equals(r8);
                                    r9 = r8;
                                    if (!zEquals) {
                                        arrayList.add(new a8k(H));
                                        r9 = H;
                                    }
                                    Iterator it4 = it;
                                    String strN3 = lra.n(jv1Var.k, jv1Var.l, jv1Var.a, "|", "|");
                                    if (v30Var4 != null) {
                                        strR = jv1Var.c;
                                    } else {
                                        strR = jv1Var.c;
                                    }
                                    Bitmap bitmap3 = (Bitmap) list2.get(i10);
                                    String strA3 = l7kVar4.f.a(jv1Var.e);
                                    str5 = jv1Var.o;
                                    oj8VarB2 = B(str5);
                                    if (oj8VarB2 != null) {
                                        list3 = list2;
                                        strX2 = ((ea8) oj8VarB2.u).toString();
                                    } else {
                                        list3 = list2;
                                        i6 = 10;
                                        strX2 = xcg.x1(10, str5);
                                    }
                                    if (oj8VarB2 != null) {
                                        gu3 gu3Var14 = gu3.a;
                                        str6 = strR;
                                        o37 o37Var3 = (o37) oj8VarB2.t;
                                        if (gu3.c) {
                                            str7 = "HH:mm";
                                        } else {
                                            str7 = "h:mm a";
                                        }
                                        v30Var5 = v30Var4;
                                        strJ = gu3.j(o37Var3, str7);
                                    } else {
                                        str6 = strR;
                                        v30Var5 = v30Var4;
                                        strJ = "";
                                    }
                                    if (strX2.equals(str2)) {
                                        strX1 = l7kVar4.a.getString(R.string.widget_today);
                                    } else {
                                        gu3 gu3Var15 = gu3.a;
                                        if (oj8VarB2 != null) {
                                            ea8VarB = (ea8) oj8VarB2.u;
                                        } else {
                                            ea8VarB = ca8.b(ea8.Companion, strX2);
                                        }
                                        strX1 = gu3.h(ea8VarB, gu3.b("MMMEEEd", "EEE, MMM d"));
                                    }
                                    strX1.getClass();
                                    if (strJ.length() > 0) {
                                        strX1 = strX1 + l7kVar4.a.getString(R.string.widget_time_separator) + strJ;
                                    }
                                    String str1113 = jv1Var.a;
                                    int i115 = jv1Var.k;
                                    int i116 = jv1Var.l;
                                    String str1114 = jv1Var.m;
                                    String str1115 = strX1;
                                    String str1116 = jv1Var.x;
                                    jt4 jt4Var10 = jt4Var4;
                                    String str1117 = str2;
                                    StringBuilder sbT5 = tb2.t("cinopsys://progress/", jt4Var4.e, "/calendar?show=", str1113, "&season=");
                                    sbT5.append(i115);
                                    sbT5.append("&episode=");
                                    sbT5.append(i116);
                                    qv4 qv4VarS5 = xuh.s(l7kVar4, i4, str1113, i115, i116, str1114, str1116, sbT5.toString());
                                    wv0 wv0Var5 = l7kVar4.d;
                                    String str1118 = jv1Var.a;
                                    num = jv1Var.b;
                                    if (num != null) {
                                        ValueOf = String.valueOf(num.intValue());
                                    } else {
                                        ValueOf = ja3Var;
                                    }
                                    arrayList.add(new z7k(strN3, str6, bitmap3, strA3, str1115, qv4VarS5, rv3.a("show", wv0Var5, str1118, ValueOf, null, false, 240)));
                                    jt4Var4 = jt4Var10;
                                    str3 = str4;
                                    ja3Var2 = ja3Var;
                                    i10 = i5;
                                    it = it4;
                                    list2 = list3;
                                    v30Var4 = v30Var5;
                                    str2 = str1117;
                                    r8 = r9;
                                }
                                str4 = str3;
                                H.getClass();
                                zEquals = H.equals(r8);
                                r9 = r8;
                                if (!zEquals) {
                                    arrayList.add(new a8k(H));
                                    r9 = H;
                                }
                                Iterator it5 = it;
                                String strN4 = lra.n(jv1Var.k, jv1Var.l, jv1Var.a, "|", "|");
                                if (v30Var4 != null) {
                                    strR = jv1Var.c;
                                } else {
                                    strR = jv1Var.c;
                                }
                                Bitmap bitmap4 = (Bitmap) list2.get(i10);
                                String strA4 = l7kVar4.f.a(jv1Var.e);
                                str5 = jv1Var.o;
                                oj8VarB2 = B(str5);
                                if (oj8VarB2 != null) {
                                    list3 = list2;
                                    strX2 = ((ea8) oj8VarB2.u).toString();
                                } else {
                                    list3 = list2;
                                    i6 = 10;
                                    strX2 = xcg.x1(10, str5);
                                }
                                if (oj8VarB2 != null) {
                                    gu3 gu3Var16 = gu3.a;
                                    str6 = strR;
                                    o37 o37Var4 = (o37) oj8VarB2.t;
                                    if (gu3.c) {
                                        str7 = "HH:mm";
                                    } else {
                                        str7 = "h:mm a";
                                    }
                                    v30Var5 = v30Var4;
                                    strJ = gu3.j(o37Var4, str7);
                                } else {
                                    str6 = strR;
                                    v30Var5 = v30Var4;
                                    strJ = "";
                                }
                                if (strX2.equals(str2)) {
                                    strX1 = l7kVar4.a.getString(R.string.widget_today);
                                } else {
                                    gu3 gu3Var17 = gu3.a;
                                    if (oj8VarB2 != null) {
                                        ea8VarB = (ea8) oj8VarB2.u;
                                    } else {
                                        ea8VarB = ca8.b(ea8.Companion, strX2);
                                    }
                                    strX1 = gu3.h(ea8VarB, gu3.b("MMMEEEd", "EEE, MMM d"));
                                }
                                strX1.getClass();
                                if (strJ.length() > 0) {
                                    strX1 = strX1 + l7kVar4.a.getString(R.string.widget_time_separator) + strJ;
                                }
                                String str1119 = jv1Var.a;
                                int i117 = jv1Var.k;
                                int i118 = jv1Var.l;
                                String str11110 = jv1Var.m;
                                String str11111 = strX1;
                                String str11112 = jv1Var.x;
                                jt4 jt4Var11 = jt4Var4;
                                String str11113 = str2;
                                StringBuilder sbT6 = tb2.t("cinopsys://progress/", jt4Var4.e, "/calendar?show=", str1119, "&season=");
                                sbT6.append(i117);
                                sbT6.append("&episode=");
                                sbT6.append(i118);
                                qv4 qv4VarS6 = xuh.s(l7kVar4, i4, str1119, i117, i118, str11110, str11112, sbT6.toString());
                                wv0 wv0Var6 = l7kVar4.d;
                                String str11114 = jv1Var.a;
                                num = jv1Var.b;
                                if (num != null) {
                                    ValueOf = String.valueOf(num.intValue());
                                } else {
                                    ValueOf = ja3Var;
                                }
                                arrayList.add(new z7k(strN4, str6, bitmap4, strA4, str11111, qv4VarS6, rv3.a("show", wv0Var6, str11114, ValueOf, null, false, 240)));
                                jt4Var4 = jt4Var11;
                                str3 = str4;
                                ja3Var2 = ja3Var;
                                i10 = i5;
                                it = it5;
                                list2 = list3;
                                v30Var4 = v30Var5;
                                str2 = str11113;
                                r8 = r9;
                            }
                            return arrayList;
                        }
                    }
                } else {
                    if (iOrdinal != 1) {
                        qp3.c();
                        return null;
                    }
                    gu3 gu3Var18 = gu3.a;
                    String strI2 = gu3.I();
                    gt4Var.v = jt4Var2;
                    gt4Var.w = l7kVar2;
                    gt4Var.x = null;
                    gt4Var.y = v30Var2;
                    gt4Var.z = null;
                    gt4Var.D = i2;
                    gt4Var.E = z;
                    gt4Var.H = 4;
                    objM0 = leg.M0(gt4Var, new j7(z ? 1 : 0, (ja3) null, str, strI2), wu4Var2.a, true, false);
                    if (objM0 != jc3Var) {
                        v30Var3 = v30Var2;
                        l7kVar3 = l7kVar2;
                        jt4Var3 = jt4Var2;
                        list = (List) objM0;
                        int i119 = i2;
                        boolean z11 = z;
                        i3 = i119;
                        v30Var4 = v30Var3;
                        listQ1 = ql2.q1(list, 15);
                        gu3 gu3Var19 = gu3.a;
                        strM = gu3.M();
                        string2 = ia8.c(gu3.N(), new zq3(z4 ? 1 : 0, z3 ? 1 : 0, i11, i9)).toString();
                        ht4 ht4Var6 = new ht4(l7kVar3, ja3Var2, z2 ? 1 : 0);
                        gt4Var.v = jt4Var3;
                        gt4Var.w = l7kVar3;
                        gt4Var.x = null;
                        gt4Var.y = v30Var4;
                        gt4Var.z = null;
                        gt4Var.A = listQ1;
                        gt4Var.B = strM;
                        gt4Var.C = string2;
                        gt4Var.D = i3;
                        gt4Var.E = z11;
                        gt4Var.H = 5;
                        ef8 ef8Var6 = xf2.a;
                        objQ = bv3.q(gt4Var, new c0((byte) 21, ja3Var2, listQ1, ht4Var6));
                        if (objQ != jc3Var) {
                            str2 = strM;
                            jt4Var4 = jt4Var3;
                            objM0 = objQ;
                            str3 = string2;
                            i4 = i3;
                            l7kVar4 = l7kVar3;
                            list2 = (List) objM0;
                            arrayList = new ArrayList();
                            it = listQ1.iterator();
                            r8 = "";
                            while (it.hasNext()) {
                                next = it.next();
                                i5 = i10 + 1;
                                if (i10 < 0) {
                                    ?? r311 = ja3Var2;
                                    bn1.b0();
                                    throw r311;
                                }
                                jv1Var = (jv1) next;
                                String str21 = jv1Var.o;
                                jt4Var4.getClass();
                                oj8VarB = B(str21);
                                ja3Var = ja3Var2;
                                if (oj8VarB != null) {
                                    H = ((ea8) oj8VarB.u).toString();
                                } else {
                                    H = xcg.x1(10, jv1Var.o);
                                }
                                if (H.equals(str2)) {
                                    H = l7kVar4.a.getString(R.string.widget_today);
                                } else if (H.equals(str3)) {
                                    H = l7kVar4.a.getString(R.string.widget_tomorrow);
                                } else {
                                    gu3 gu3Var110 = gu3.a;
                                    str4 = str3;
                                    H = gu3.h(ca8.b(ea8.Companion, H), gu3.H());
                                    H.getClass();
                                    zEquals = H.equals(r8);
                                    r9 = r8;
                                    if (!zEquals) {
                                        arrayList.add(new a8k(H));
                                        r9 = H;
                                    }
                                    Iterator it6 = it;
                                    String strN5 = lra.n(jv1Var.k, jv1Var.l, jv1Var.a, "|", "|");
                                    if (v30Var4 != null) {
                                        strR = jv1Var.c;
                                    } else {
                                        strR = jv1Var.c;
                                    }
                                    Bitmap bitmap5 = (Bitmap) list2.get(i10);
                                    String strA5 = l7kVar4.f.a(jv1Var.e);
                                    str5 = jv1Var.o;
                                    oj8VarB2 = B(str5);
                                    if (oj8VarB2 != null) {
                                        list3 = list2;
                                        strX2 = ((ea8) oj8VarB2.u).toString();
                                    } else {
                                        list3 = list2;
                                        i6 = 10;
                                        strX2 = xcg.x1(10, str5);
                                    }
                                    if (oj8VarB2 != null) {
                                        gu3 gu3Var111 = gu3.a;
                                        str6 = strR;
                                        o37 o37Var5 = (o37) oj8VarB2.t;
                                        if (gu3.c) {
                                            str7 = "HH:mm";
                                        } else {
                                            str7 = "h:mm a";
                                        }
                                        v30Var5 = v30Var4;
                                        strJ = gu3.j(o37Var5, str7);
                                    } else {
                                        str6 = strR;
                                        v30Var5 = v30Var4;
                                        strJ = "";
                                    }
                                    if (strX2.equals(str2)) {
                                        strX1 = l7kVar4.a.getString(R.string.widget_today);
                                    } else {
                                        gu3 gu3Var112 = gu3.a;
                                        if (oj8VarB2 != null) {
                                            ea8VarB = (ea8) oj8VarB2.u;
                                        } else {
                                            ea8VarB = ca8.b(ea8.Companion, strX2);
                                        }
                                        strX1 = gu3.h(ea8VarB, gu3.b("MMMEEEd", "EEE, MMM d"));
                                    }
                                    strX1.getClass();
                                    if (strJ.length() > 0) {
                                        strX1 = strX1 + l7kVar4.a.getString(R.string.widget_time_separator) + strJ;
                                    }
                                    String str11115 = jv1Var.a;
                                    int i1110 = jv1Var.k;
                                    int i1111 = jv1Var.l;
                                    String str11116 = jv1Var.m;
                                    String str11117 = strX1;
                                    String str11118 = jv1Var.x;
                                    jt4 jt4Var12 = jt4Var4;
                                    String str11119 = str2;
                                    StringBuilder sbT7 = tb2.t("cinopsys://progress/", jt4Var4.e, "/calendar?show=", str11115, "&season=");
                                    sbT7.append(i1110);
                                    sbT7.append("&episode=");
                                    sbT7.append(i1111);
                                    qv4 qv4VarS7 = xuh.s(l7kVar4, i4, str11115, i1110, i1111, str11116, str11118, sbT7.toString());
                                    wv0 wv0Var7 = l7kVar4.d;
                                    String str111110 = jv1Var.a;
                                    num = jv1Var.b;
                                    if (num != null) {
                                        ValueOf = String.valueOf(num.intValue());
                                    } else {
                                        ValueOf = ja3Var;
                                    }
                                    arrayList.add(new z7k(strN5, str6, bitmap5, strA5, str11117, qv4VarS7, rv3.a("show", wv0Var7, str111110, ValueOf, null, false, 240)));
                                    jt4Var4 = jt4Var12;
                                    str3 = str4;
                                    ja3Var2 = ja3Var;
                                    i10 = i5;
                                    it = it6;
                                    list2 = list3;
                                    v30Var4 = v30Var5;
                                    str2 = str11119;
                                    r8 = r9;
                                }
                                str4 = str3;
                                H.getClass();
                                zEquals = H.equals(r8);
                                r9 = r8;
                                if (!zEquals) {
                                    arrayList.add(new a8k(H));
                                    r9 = H;
                                }
                                Iterator it7 = it;
                                String strN6 = lra.n(jv1Var.k, jv1Var.l, jv1Var.a, "|", "|");
                                if (v30Var4 != null) {
                                    strR = jv1Var.c;
                                } else {
                                    strR = jv1Var.c;
                                }
                                Bitmap bitmap6 = (Bitmap) list2.get(i10);
                                String strA6 = l7kVar4.f.a(jv1Var.e);
                                str5 = jv1Var.o;
                                oj8VarB2 = B(str5);
                                if (oj8VarB2 != null) {
                                    list3 = list2;
                                    strX2 = ((ea8) oj8VarB2.u).toString();
                                } else {
                                    list3 = list2;
                                    i6 = 10;
                                    strX2 = xcg.x1(10, str5);
                                }
                                if (oj8VarB2 != null) {
                                    gu3 gu3Var113 = gu3.a;
                                    str6 = strR;
                                    o37 o37Var6 = (o37) oj8VarB2.t;
                                    if (gu3.c) {
                                        str7 = "HH:mm";
                                    } else {
                                        str7 = "h:mm a";
                                    }
                                    v30Var5 = v30Var4;
                                    strJ = gu3.j(o37Var6, str7);
                                } else {
                                    str6 = strR;
                                    v30Var5 = v30Var4;
                                    strJ = "";
                                }
                                if (strX2.equals(str2)) {
                                    strX1 = l7kVar4.a.getString(R.string.widget_today);
                                } else {
                                    gu3 gu3Var114 = gu3.a;
                                    if (oj8VarB2 != null) {
                                        ea8VarB = (ea8) oj8VarB2.u;
                                    } else {
                                        ea8VarB = ca8.b(ea8.Companion, strX2);
                                    }
                                    strX1 = gu3.h(ea8VarB, gu3.b("MMMEEEd", "EEE, MMM d"));
                                }
                                strX1.getClass();
                                if (strJ.length() > 0) {
                                    strX1 = strX1 + l7kVar4.a.getString(R.string.widget_time_separator) + strJ;
                                }
                                String str111111 = jv1Var.a;
                                int i1112 = jv1Var.k;
                                int i1113 = jv1Var.l;
                                String str111112 = jv1Var.m;
                                String str111113 = strX1;
                                String str111114 = jv1Var.x;
                                jt4 jt4Var13 = jt4Var4;
                                String str111115 = str2;
                                StringBuilder sbT8 = tb2.t("cinopsys://progress/", jt4Var4.e, "/calendar?show=", str111111, "&season=");
                                sbT8.append(i1112);
                                sbT8.append("&episode=");
                                sbT8.append(i1113);
                                qv4 qv4VarS8 = xuh.s(l7kVar4, i4, str111111, i1112, i1113, str111112, str111114, sbT8.toString());
                                wv0 wv0Var8 = l7kVar4.d;
                                String str111116 = jv1Var.a;
                                num = jv1Var.b;
                                if (num != null) {
                                    ValueOf = String.valueOf(num.intValue());
                                } else {
                                    ValueOf = ja3Var;
                                }
                                arrayList.add(new z7k(strN6, str6, bitmap6, strA6, str111113, qv4VarS8, rv3.a("show", wv0Var8, str111116, ValueOf, null, false, 240)));
                                jt4Var4 = jt4Var13;
                                str3 = str4;
                                ja3Var2 = ja3Var;
                                i10 = i5;
                                it = it7;
                                list2 = list3;
                                v30Var4 = v30Var5;
                                str2 = str111115;
                                r8 = r9;
                            }
                            return arrayList;
                        }
                    }
                }
            }
        }
        return jc3Var;
        v30Var = (v30) objM0;
        gu3 gu3Var115 = gu3.a;
        string = rn3.t(gu3.N(), gu3.J()).toString();
        gt4Var.v = jt4Var2;
        gt4Var.w = l7kVar2;
        gt4Var.x = wu4Var;
        gt4Var.y = v30Var;
        gt4Var.z = string;
        gt4Var.D = i2;
        gt4Var.E = z;
        gt4Var.H = 2;
        enumT = q6e.t(l7kVar2, i2, gt4Var);
        if (enumT != jc3Var) {
            v30Var2 = v30Var;
            objM0 = enumT;
            wu4Var2 = wu4Var;
            str = string;
            iOrdinal = ((uv1) objM0).ordinal();
            if (iOrdinal == 0) {
                gt4Var.v = jt4Var2;
                gt4Var.w = l7kVar2;
                gt4Var.x = null;
                gt4Var.y = v30Var2;
                gt4Var.z = null;
                gt4Var.D = i2;
                gt4Var.E = z;
                gt4Var.H = 3;
                objM0 = leg.M0(gt4Var, new f7(str, z ? 1 : 0, ja3Var2, b), wu4Var2.a, true, false);
                if (objM0 != jc3Var) {
                    v30Var3 = v30Var2;
                    l7kVar3 = l7kVar2;
                    jt4Var3 = jt4Var2;
                    list = (List) objM0;
                    int i1114 = i2;
                    boolean z12 = z;
                    i3 = i1114;
                    v30Var4 = v30Var3;
                    listQ1 = ql2.q1(list, 15);
                    gu3 gu3Var116 = gu3.a;
                    strM = gu3.M();
                    string2 = ia8.c(gu3.N(), new zq3(z4 ? 1 : 0, z3 ? 1 : 0, i11, i9)).toString();
                    ht4 ht4Var7 = new ht4(l7kVar3, ja3Var2, z2 ? 1 : 0);
                    gt4Var.v = jt4Var3;
                    gt4Var.w = l7kVar3;
                    gt4Var.x = null;
                    gt4Var.y = v30Var4;
                    gt4Var.z = null;
                    gt4Var.A = listQ1;
                    gt4Var.B = strM;
                    gt4Var.C = string2;
                    gt4Var.D = i3;
                    gt4Var.E = z12;
                    gt4Var.H = 5;
                    ef8 ef8Var7 = xf2.a;
                    objQ = bv3.q(gt4Var, new c0((byte) 21, ja3Var2, listQ1, ht4Var7));
                    if (objQ != jc3Var) {
                        str2 = strM;
                        jt4Var4 = jt4Var3;
                        objM0 = objQ;
                        str3 = string2;
                        i4 = i3;
                        l7kVar4 = l7kVar3;
                        list2 = (List) objM0;
                        arrayList = new ArrayList();
                        it = listQ1.iterator();
                        r8 = "";
                        while (it.hasNext()) {
                            next = it.next();
                            i5 = i10 + 1;
                            if (i10 < 0) {
                                ?? r312 = ja3Var2;
                                bn1.b0();
                                throw r312;
                            }
                            jv1Var = (jv1) next;
                            String str22 = jv1Var.o;
                            jt4Var4.getClass();
                            oj8VarB = B(str22);
                            ja3Var = ja3Var2;
                            if (oj8VarB != null) {
                                H = ((ea8) oj8VarB.u).toString();
                            } else {
                                H = xcg.x1(10, jv1Var.o);
                            }
                            if (H.equals(str2)) {
                                H = l7kVar4.a.getString(R.string.widget_today);
                            } else if (H.equals(str3)) {
                                H = l7kVar4.a.getString(R.string.widget_tomorrow);
                            } else {
                                gu3 gu3Var117 = gu3.a;
                                str4 = str3;
                                H = gu3.h(ca8.b(ea8.Companion, H), gu3.H());
                                H.getClass();
                                zEquals = H.equals(r8);
                                r9 = r8;
                                if (!zEquals) {
                                    arrayList.add(new a8k(H));
                                    r9 = H;
                                }
                                Iterator it8 = it;
                                String strN7 = lra.n(jv1Var.k, jv1Var.l, jv1Var.a, "|", "|");
                                if (v30Var4 != null) {
                                    strR = jv1Var.c;
                                } else {
                                    strR = jv1Var.c;
                                }
                                Bitmap bitmap7 = (Bitmap) list2.get(i10);
                                String strA7 = l7kVar4.f.a(jv1Var.e);
                                str5 = jv1Var.o;
                                oj8VarB2 = B(str5);
                                if (oj8VarB2 != null) {
                                    list3 = list2;
                                    strX2 = ((ea8) oj8VarB2.u).toString();
                                } else {
                                    list3 = list2;
                                    i6 = 10;
                                    strX2 = xcg.x1(10, str5);
                                }
                                if (oj8VarB2 != null) {
                                    gu3 gu3Var118 = gu3.a;
                                    str6 = strR;
                                    o37 o37Var7 = (o37) oj8VarB2.t;
                                    if (gu3.c) {
                                        str7 = "HH:mm";
                                    } else {
                                        str7 = "h:mm a";
                                    }
                                    v30Var5 = v30Var4;
                                    strJ = gu3.j(o37Var7, str7);
                                } else {
                                    str6 = strR;
                                    v30Var5 = v30Var4;
                                    strJ = "";
                                }
                                if (strX2.equals(str2)) {
                                    strX1 = l7kVar4.a.getString(R.string.widget_today);
                                } else {
                                    gu3 gu3Var119 = gu3.a;
                                    if (oj8VarB2 != null) {
                                        ea8VarB = (ea8) oj8VarB2.u;
                                    } else {
                                        ea8VarB = ca8.b(ea8.Companion, strX2);
                                    }
                                    strX1 = gu3.h(ea8VarB, gu3.b("MMMEEEd", "EEE, MMM d"));
                                }
                                strX1.getClass();
                                if (strJ.length() > 0) {
                                    strX1 = strX1 + l7kVar4.a.getString(R.string.widget_time_separator) + strJ;
                                }
                                String str111117 = jv1Var.a;
                                int i1115 = jv1Var.k;
                                int i1116 = jv1Var.l;
                                String str111118 = jv1Var.m;
                                String str111119 = strX1;
                                String str1111110 = jv1Var.x;
                                jt4 jt4Var14 = jt4Var4;
                                String str1111111 = str2;
                                StringBuilder sbT9 = tb2.t("cinopsys://progress/", jt4Var4.e, "/calendar?show=", str111117, "&season=");
                                sbT9.append(i1115);
                                sbT9.append("&episode=");
                                sbT9.append(i1116);
                                qv4 qv4VarS9 = xuh.s(l7kVar4, i4, str111117, i1115, i1116, str111118, str1111110, sbT9.toString());
                                wv0 wv0Var9 = l7kVar4.d;
                                String str1111112 = jv1Var.a;
                                num = jv1Var.b;
                                if (num != null) {
                                    ValueOf = String.valueOf(num.intValue());
                                } else {
                                    ValueOf = ja3Var;
                                }
                                arrayList.add(new z7k(strN7, str6, bitmap7, strA7, str111119, qv4VarS9, rv3.a("show", wv0Var9, str1111112, ValueOf, null, false, 240)));
                                jt4Var4 = jt4Var14;
                                str3 = str4;
                                ja3Var2 = ja3Var;
                                i10 = i5;
                                it = it8;
                                list2 = list3;
                                v30Var4 = v30Var5;
                                str2 = str1111111;
                                r8 = r9;
                            }
                            str4 = str3;
                            H.getClass();
                            zEquals = H.equals(r8);
                            r9 = r8;
                            if (!zEquals) {
                                arrayList.add(new a8k(H));
                                r9 = H;
                            }
                            Iterator it9 = it;
                            String strN8 = lra.n(jv1Var.k, jv1Var.l, jv1Var.a, "|", "|");
                            if (v30Var4 != null) {
                                strR = jv1Var.c;
                            } else {
                                strR = jv1Var.c;
                            }
                            Bitmap bitmap8 = (Bitmap) list2.get(i10);
                            String strA8 = l7kVar4.f.a(jv1Var.e);
                            str5 = jv1Var.o;
                            oj8VarB2 = B(str5);
                            if (oj8VarB2 != null) {
                                list3 = list2;
                                strX2 = ((ea8) oj8VarB2.u).toString();
                            } else {
                                list3 = list2;
                                i6 = 10;
                                strX2 = xcg.x1(10, str5);
                            }
                            if (oj8VarB2 != null) {
                                gu3 gu3Var1110 = gu3.a;
                                str6 = strR;
                                o37 o37Var8 = (o37) oj8VarB2.t;
                                if (gu3.c) {
                                    str7 = "HH:mm";
                                } else {
                                    str7 = "h:mm a";
                                }
                                v30Var5 = v30Var4;
                                strJ = gu3.j(o37Var8, str7);
                            } else {
                                str6 = strR;
                                v30Var5 = v30Var4;
                                strJ = "";
                            }
                            if (strX2.equals(str2)) {
                                strX1 = l7kVar4.a.getString(R.string.widget_today);
                            } else {
                                gu3 gu3Var1111 = gu3.a;
                                if (oj8VarB2 != null) {
                                    ea8VarB = (ea8) oj8VarB2.u;
                                } else {
                                    ea8VarB = ca8.b(ea8.Companion, strX2);
                                }
                                strX1 = gu3.h(ea8VarB, gu3.b("MMMEEEd", "EEE, MMM d"));
                            }
                            strX1.getClass();
                            if (strJ.length() > 0) {
                                strX1 = strX1 + l7kVar4.a.getString(R.string.widget_time_separator) + strJ;
                            }
                            String str1111113 = jv1Var.a;
                            int i1117 = jv1Var.k;
                            int i1118 = jv1Var.l;
                            String str1111114 = jv1Var.m;
                            String str1111115 = strX1;
                            String str1111116 = jv1Var.x;
                            jt4 jt4Var15 = jt4Var4;
                            String str1111117 = str2;
                            StringBuilder sbT10 = tb2.t("cinopsys://progress/", jt4Var4.e, "/calendar?show=", str1111113, "&season=");
                            sbT10.append(i1117);
                            sbT10.append("&episode=");
                            sbT10.append(i1118);
                            qv4 qv4VarS10 = xuh.s(l7kVar4, i4, str1111113, i1117, i1118, str1111114, str1111116, sbT10.toString());
                            wv0 wv0Var10 = l7kVar4.d;
                            String str1111118 = jv1Var.a;
                            num = jv1Var.b;
                            if (num != null) {
                                ValueOf = String.valueOf(num.intValue());
                            } else {
                                ValueOf = ja3Var;
                            }
                            arrayList.add(new z7k(strN8, str6, bitmap8, strA8, str1111115, qv4VarS10, rv3.a("show", wv0Var10, str1111118, ValueOf, null, false, 240)));
                            jt4Var4 = jt4Var15;
                            str3 = str4;
                            ja3Var2 = ja3Var;
                            i10 = i5;
                            it = it9;
                            list2 = list3;
                            v30Var4 = v30Var5;
                            str2 = str1111117;
                            r8 = r9;
                        }
                        return arrayList;
                    }
                }
            } else {
                if (iOrdinal != 1) {
                    qp3.c();
                    return null;
                }
                gu3 gu3Var120 = gu3.a;
                String strI3 = gu3.I();
                gt4Var.v = jt4Var2;
                gt4Var.w = l7kVar2;
                gt4Var.x = null;
                gt4Var.y = v30Var2;
                gt4Var.z = null;
                gt4Var.D = i2;
                gt4Var.E = z;
                gt4Var.H = 4;
                objM0 = leg.M0(gt4Var, new j7(z ? 1 : 0, (ja3) null, str, strI3), wu4Var2.a, true, false);
                if (objM0 != jc3Var) {
                    v30Var3 = v30Var2;
                    l7kVar3 = l7kVar2;
                    jt4Var3 = jt4Var2;
                    list = (List) objM0;
                    int i1119 = i2;
                    boolean z13 = z;
                    i3 = i1119;
                    v30Var4 = v30Var3;
                    listQ1 = ql2.q1(list, 15);
                    gu3 gu3Var1112 = gu3.a;
                    strM = gu3.M();
                    string2 = ia8.c(gu3.N(), new zq3(z4 ? 1 : 0, z3 ? 1 : 0, i11, i9)).toString();
                    ht4 ht4Var8 = new ht4(l7kVar3, ja3Var2, z2 ? 1 : 0);
                    gt4Var.v = jt4Var3;
                    gt4Var.w = l7kVar3;
                    gt4Var.x = null;
                    gt4Var.y = v30Var4;
                    gt4Var.z = null;
                    gt4Var.A = listQ1;
                    gt4Var.B = strM;
                    gt4Var.C = string2;
                    gt4Var.D = i3;
                    gt4Var.E = z13;
                    gt4Var.H = 5;
                    ef8 ef8Var8 = xf2.a;
                    objQ = bv3.q(gt4Var, new c0((byte) 21, ja3Var2, listQ1, ht4Var8));
                    if (objQ != jc3Var) {
                        str2 = strM;
                        jt4Var4 = jt4Var3;
                        objM0 = objQ;
                        str3 = string2;
                        i4 = i3;
                        l7kVar4 = l7kVar3;
                        list2 = (List) objM0;
                        arrayList = new ArrayList();
                        it = listQ1.iterator();
                        r8 = "";
                        while (it.hasNext()) {
                            next = it.next();
                            i5 = i10 + 1;
                            if (i10 < 0) {
                                ?? r313 = ja3Var2;
                                bn1.b0();
                                throw r313;
                            }
                            jv1Var = (jv1) next;
                            String str23 = jv1Var.o;
                            jt4Var4.getClass();
                            oj8VarB = B(str23);
                            ja3Var = ja3Var2;
                            if (oj8VarB != null) {
                                H = ((ea8) oj8VarB.u).toString();
                            } else {
                                H = xcg.x1(10, jv1Var.o);
                            }
                            if (H.equals(str2)) {
                                H = l7kVar4.a.getString(R.string.widget_today);
                            } else if (H.equals(str3)) {
                                H = l7kVar4.a.getString(R.string.widget_tomorrow);
                            } else {
                                gu3 gu3Var1113 = gu3.a;
                                str4 = str3;
                                H = gu3.h(ca8.b(ea8.Companion, H), gu3.H());
                                H.getClass();
                                zEquals = H.equals(r8);
                                r9 = r8;
                                if (!zEquals) {
                                    arrayList.add(new a8k(H));
                                    r9 = H;
                                }
                                Iterator it10 = it;
                                String strN9 = lra.n(jv1Var.k, jv1Var.l, jv1Var.a, "|", "|");
                                if (v30Var4 != null) {
                                    strR = jv1Var.c;
                                } else {
                                    strR = jv1Var.c;
                                }
                                Bitmap bitmap9 = (Bitmap) list2.get(i10);
                                String strA9 = l7kVar4.f.a(jv1Var.e);
                                str5 = jv1Var.o;
                                oj8VarB2 = B(str5);
                                if (oj8VarB2 != null) {
                                    list3 = list2;
                                    strX2 = ((ea8) oj8VarB2.u).toString();
                                } else {
                                    list3 = list2;
                                    i6 = 10;
                                    strX2 = xcg.x1(10, str5);
                                }
                                if (oj8VarB2 != null) {
                                    gu3 gu3Var1114 = gu3.a;
                                    str6 = strR;
                                    o37 o37Var9 = (o37) oj8VarB2.t;
                                    if (gu3.c) {
                                        str7 = "HH:mm";
                                    } else {
                                        str7 = "h:mm a";
                                    }
                                    v30Var5 = v30Var4;
                                    strJ = gu3.j(o37Var9, str7);
                                } else {
                                    str6 = strR;
                                    v30Var5 = v30Var4;
                                    strJ = "";
                                }
                                if (strX2.equals(str2)) {
                                    strX1 = l7kVar4.a.getString(R.string.widget_today);
                                } else {
                                    gu3 gu3Var1115 = gu3.a;
                                    if (oj8VarB2 != null) {
                                        ea8VarB = (ea8) oj8VarB2.u;
                                    } else {
                                        ea8VarB = ca8.b(ea8.Companion, strX2);
                                    }
                                    strX1 = gu3.h(ea8VarB, gu3.b("MMMEEEd", "EEE, MMM d"));
                                }
                                strX1.getClass();
                                if (strJ.length() > 0) {
                                    strX1 = strX1 + l7kVar4.a.getString(R.string.widget_time_separator) + strJ;
                                }
                                String str1111119 = jv1Var.a;
                                int i11110 = jv1Var.k;
                                int i11111 = jv1Var.l;
                                String str11111110 = jv1Var.m;
                                String str11111111 = strX1;
                                String str11111112 = jv1Var.x;
                                jt4 jt4Var16 = jt4Var4;
                                String str11111113 = str2;
                                StringBuilder sbT11 = tb2.t("cinopsys://progress/", jt4Var4.e, "/calendar?show=", str1111119, "&season=");
                                sbT11.append(i11110);
                                sbT11.append("&episode=");
                                sbT11.append(i11111);
                                qv4 qv4VarS11 = xuh.s(l7kVar4, i4, str1111119, i11110, i11111, str11111110, str11111112, sbT11.toString());
                                wv0 wv0Var11 = l7kVar4.d;
                                String str11111114 = jv1Var.a;
                                num = jv1Var.b;
                                if (num != null) {
                                    ValueOf = String.valueOf(num.intValue());
                                } else {
                                    ValueOf = ja3Var;
                                }
                                arrayList.add(new z7k(strN9, str6, bitmap9, strA9, str11111111, qv4VarS11, rv3.a("show", wv0Var11, str11111114, ValueOf, null, false, 240)));
                                jt4Var4 = jt4Var16;
                                str3 = str4;
                                ja3Var2 = ja3Var;
                                i10 = i5;
                                it = it10;
                                list2 = list3;
                                v30Var4 = v30Var5;
                                str2 = str11111113;
                                r8 = r9;
                            }
                            str4 = str3;
                            H.getClass();
                            zEquals = H.equals(r8);
                            r9 = r8;
                            if (!zEquals) {
                                arrayList.add(new a8k(H));
                                r9 = H;
                            }
                            Iterator it11 = it;
                            String strN10 = lra.n(jv1Var.k, jv1Var.l, jv1Var.a, "|", "|");
                            if (v30Var4 != null) {
                                strR = jv1Var.c;
                            } else {
                                strR = jv1Var.c;
                            }
                            Bitmap bitmap10 = (Bitmap) list2.get(i10);
                            String strA10 = l7kVar4.f.a(jv1Var.e);
                            str5 = jv1Var.o;
                            oj8VarB2 = B(str5);
                            if (oj8VarB2 != null) {
                                list3 = list2;
                                strX2 = ((ea8) oj8VarB2.u).toString();
                            } else {
                                list3 = list2;
                                i6 = 10;
                                strX2 = xcg.x1(10, str5);
                            }
                            if (oj8VarB2 != null) {
                                gu3 gu3Var1116 = gu3.a;
                                str6 = strR;
                                o37 o37Var10 = (o37) oj8VarB2.t;
                                if (gu3.c) {
                                    str7 = "HH:mm";
                                } else {
                                    str7 = "h:mm a";
                                }
                                v30Var5 = v30Var4;
                                strJ = gu3.j(o37Var10, str7);
                            } else {
                                str6 = strR;
                                v30Var5 = v30Var4;
                                strJ = "";
                            }
                            if (strX2.equals(str2)) {
                                strX1 = l7kVar4.a.getString(R.string.widget_today);
                            } else {
                                gu3 gu3Var1117 = gu3.a;
                                if (oj8VarB2 != null) {
                                    ea8VarB = (ea8) oj8VarB2.u;
                                } else {
                                    ea8VarB = ca8.b(ea8.Companion, strX2);
                                }
                                strX1 = gu3.h(ea8VarB, gu3.b("MMMEEEd", "EEE, MMM d"));
                            }
                            strX1.getClass();
                            if (strJ.length() > 0) {
                                strX1 = strX1 + l7kVar4.a.getString(R.string.widget_time_separator) + strJ;
                            }
                            String str11111115 = jv1Var.a;
                            int i11112 = jv1Var.k;
                            int i11113 = jv1Var.l;
                            String str11111116 = jv1Var.m;
                            String str11111117 = strX1;
                            String str11111118 = jv1Var.x;
                            jt4 jt4Var17 = jt4Var4;
                            String str11111119 = str2;
                            StringBuilder sbT12 = tb2.t("cinopsys://progress/", jt4Var4.e, "/calendar?show=", str11111115, "&season=");
                            sbT12.append(i11112);
                            sbT12.append("&episode=");
                            sbT12.append(i11113);
                            qv4 qv4VarS12 = xuh.s(l7kVar4, i4, str11111115, i11112, i11113, str11111116, str11111118, sbT12.toString());
                            wv0 wv0Var12 = l7kVar4.d;
                            String str111111110 = jv1Var.a;
                            num = jv1Var.b;
                            if (num != null) {
                                ValueOf = String.valueOf(num.intValue());
                            } else {
                                ValueOf = ja3Var;
                            }
                            arrayList.add(new z7k(strN10, str6, bitmap10, strA10, str11111117, qv4VarS12, rv3.a("show", wv0Var12, str111111110, ValueOf, null, false, 240)));
                            jt4Var4 = jt4Var17;
                            str3 = str4;
                            ja3Var2 = ja3Var;
                            i10 = i5;
                            it = it11;
                            list2 = list3;
                            v30Var4 = v30Var5;
                            str2 = str11111119;
                            r8 = r9;
                        }
                        return arrayList;
                    }
                }
            }
        }
        return jc3Var;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0091  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006c, code lost:
    
        if (r13 != r6) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object D(defpackage.jt4 r10, defpackage.l7k r11, int r12, defpackage.la3 r13) {
        /*
            boolean r0 = r13 instanceof defpackage.bfc
            if (r0 == 0) goto L13
            r0 = r13
            bfc r0 = (defpackage.bfc) r0
            int r1 = r0.A
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.A = r1
            goto L18
        L13:
            bfc r0 = new bfc
            r0.<init>(r10, r13)
        L18:
            java.lang.Object r13 = r0.y
            int r1 = r0.A
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            jc3 r6 = defpackage.jc3.q
            if (r1 == 0) goto L4b
            if (r1 == r4) goto L3e
            if (r1 == r3) goto L34
            if (r1 != r2) goto L2e
            defpackage.d26.N(r13)
            return r13
        L2e:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r10)
            return r5
        L34:
            int r10 = r0.x
            l7k r11 = r0.w
            jt4 r12 = r0.v
            defpackage.d26.N(r13)
            goto L94
        L3e:
            int r12 = r0.x
            l7k r10 = r0.w
            jt4 r11 = r0.v
            defpackage.d26.N(r13)
            r9 = r11
            r11 = r10
            r10 = r9
            goto L6e
        L4b:
            defpackage.d26.N(r13)
            boolean r13 = r10.d
            if (r13 == 0) goto L71
            ea0 r13 = r11.g
            fa0 r13 = r13.a
            ne4 r13 = r13.U
            java.lang.Object r13 = r13.getValue()
            l0f r13 = (defpackage.l0f) r13
            oyc r13 = r13.j
            r0.v = r10
            r0.w = r11
            r0.x = r12
            r0.A = r4
            java.lang.Object r13 = defpackage.bf3.v(r13, r0)
            if (r13 == r6) goto Lb2
        L6e:
            v30 r13 = (defpackage.v30) r13
            goto L72
        L71:
            r13 = r5
        L72:
            ea0 r1 = r11.g
            iqh r1 = r1.e()
            boolean r4 = r10.d
            o69 r7 = new o69
            r8 = 25
            r7.<init>(r13, r8)
            r0.v = r10
            r0.w = r11
            r0.x = r12
            r0.A = r3
            r13 = 15
            java.lang.Object r13 = r1.a(r4, r13, r7, r0)
            if (r13 == r6) goto Lb2
            r9 = r12
            r12 = r10
            r10 = r9
        L94:
            java.util.List r13 = (java.util.List) r13
            cfc r1 = new cfc
            r1.<init>(r11, r10, r12, r5)
            r0.v = r5
            r0.w = r5
            r0.x = r10
            r0.A = r2
            ef8 r10 = defpackage.xf2.a
            c0 r10 = new c0
            r11 = 21
            r10.<init>(r11, r5, r13, r1)
            java.lang.Object r10 = defpackage.bv3.q(r0, r10)
            if (r10 != r6) goto Lb3
        Lb2:
            return r6
        Lb3:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jt4.D(jt4, l7k, int, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object E(jt4 jt4Var, l7k l7kVar, int i, la3 la3Var) {
        it4 it4Var;
        jt4 jt4Var2;
        Context context;
        int i2;
        if (la3Var instanceof it4) {
            it4Var = (it4) la3Var;
            int i3 = it4Var.z;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                it4Var.z = i3 - Integer.MIN_VALUE;
            } else {
                it4Var = new it4(jt4Var, la3Var);
            }
        } else {
            it4Var = new it4(jt4Var, la3Var);
        }
        Object obj = it4Var.x;
        int i4 = it4Var.z;
        if (i4 == 0) {
            d26.N(obj);
            Context context2 = l7kVar.a;
            it4Var.v = jt4Var;
            it4Var.w = context2;
            it4Var.z = 1;
            Enum enumT = q6e.t(l7kVar, i, it4Var);
            jc3 jc3Var = jc3.q;
            if (enumT == jc3Var) {
                return jc3Var;
            }
            jt4Var2 = jt4Var;
            context = context2;
            obj = enumT;
        } else {
            if (i4 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            context = it4Var.w;
            jt4Var2 = it4Var.v;
            d26.N(obj);
        }
        if (obj == uv1.v) {
            i2 = R.string.widget_calendar_recent;
        } else {
            i2 = jt4Var2.d ? R.string.widget_anime_calendar_label : R.string.widget_shows_calendar_label;
        }
        String string = context.getString(i2);
        string.getClass();
        return string;
    }

    @Override // defpackage.f78
    public final Object A(l7k l7kVar, int i, ja3 ja3Var) {
        switch (this.c) {
            case 0:
                return E(this, l7kVar, i, (la3) ja3Var);
            default:
                String string = l7kVar.a.getString(this.d ? R.string.widget_anime_progress_label : R.string.widget_shows_progress_label);
                string.getClass();
                return string;
        }
    }

    @Override // defpackage.f78
    public final String w(l7k l7kVar) {
        byte b = this.c;
        int i = R.string.widget_empty_anime_unsupported;
        boolean z = this.d;
        l7kVar.getClass();
        switch (b) {
            case 0:
                Context context = l7kVar.a;
                if (z) {
                    wv0 wv0Var = l7kVar.d;
                    wv0Var.getClass();
                    int iOrdinal = wv0Var.ordinal();
                    if (iOrdinal != 0) {
                        if (iOrdinal == 1) {
                            i = R.string.widget_empty_anime_calendar;
                        } else if (iOrdinal != 2 && iOrdinal != 3) {
                            qp3.c();
                            return null;
                        }
                    }
                } else {
                    i = R.string.widget_empty_shows_calendar;
                }
                String string = context.getString(i);
                string.getClass();
                return string;
            default:
                Context context2 = l7kVar.a;
                if (z) {
                    wv0 wv0Var2 = l7kVar.d;
                    wv0Var2.getClass();
                    int iOrdinal2 = wv0Var2.ordinal();
                    if (iOrdinal2 != 0) {
                        if (iOrdinal2 == 1) {
                            i = R.string.widget_empty_anime_progress;
                        } else if (iOrdinal2 != 2 && iOrdinal2 != 3) {
                            qp3.c();
                            return null;
                        }
                    }
                } else {
                    i = R.string.widget_empty_shows_progress;
                }
                String string2 = context2.getString(i);
                string2.getClass();
                return string2;
        }
    }

    @Override // defpackage.f78
    public final boolean x() {
        switch (this.c) {
            case 0:
                return true;
            default:
                return super.x();
        }
    }

    @Override // defpackage.f78
    public final String y() {
        switch (this.c) {
            case 0:
                return lra.p("cinopsys://progress/", this.e, "/calendar");
            default:
                return lra.p("cinopsys://progress/", this.e, "/watching");
        }
    }

    @Override // defpackage.f78
    public final Object z(l7k l7kVar, int i, ja3 ja3Var) {
        switch (this.c) {
            case 0:
                return C(this, l7kVar, i, (la3) ja3Var);
            default:
                return D(this, l7kVar, i, (la3) ja3Var);
        }
    }
}
