package defpackage;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.Layout;
import android.text.TextPaint;
import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class k2a {
    public static jw6 a;
    public static jw6 b;
    public static jw6 c;
    public static jw6 d;
    public static jw6 e;

    public static boolean A(i2d i2dVar, Object obj) {
        if (i2dVar == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return i2dVar.b().equals(((Map) obj).entrySet());
        }
        return false;
    }

    public static ka8 B(ea8 ea8Var, ea8 ea8Var2) {
        ea8Var2.getClass();
        return new ka8(ea8Var, ea8Var2);
    }

    public static final String C(bea beaVar, uu5 uu5Var) {
        int i;
        beaVar.getClass();
        String str = beaVar.f;
        if (str != null) {
            uu5Var.i0(977694343);
            uu5Var.r(false);
            return str;
        }
        uu5Var.i0(977694622);
        switch (beaVar.b.ordinal()) {
            case 0:
                i = R.string.comment_type_movie;
                break;
            case 1:
                i = R.string.comment_type_show;
                break;
            case 2:
                i = R.string.comment_type_season;
                break;
            case 3:
                i = R.string.comment_type_episode;
                break;
            case 4:
            case 5:
                i = R.string.unknown_title;
                break;
            case 6:
                i = R.string.search_result_type_person;
                break;
            default:
                qp3.c();
                return null;
        }
        String strD0 = ual.d0(i, uu5Var);
        uu5Var.r(false);
        return strD0;
    }

    public static final int D(Layout layout, int i, boolean z) {
        if (i <= 0) {
            return 0;
        }
        if (i >= layout.getText().length()) {
            return layout.getLineCount() - 1;
        }
        int lineForOffset = layout.getLineForOffset(i);
        int lineStart = layout.getLineStart(lineForOffset);
        int lineEnd = layout.getLineEnd(lineForOffset);
        if (lineStart != i) {
            return (lineEnd != i || z) ? lineForOffset : lineForOffset + 1;
        }
        return z ? lineForOffset - 1 : lineForOffset;
    }

    public static final jw6 E() {
        jw6 jw6Var = b;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("AutoMirrored.Filled.List", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVar = new q6b();
        q6bVar.j(3.0f, 13.0f);
        q6bVar.g(2.0f);
        q6bVar.o(-2.0f);
        ee6.o(q6bVar, 3.0f, 11.0f, 2.0f);
        cg5.B(q6bVar, 3.0f, 17.0f, 2.0f, -2.0f);
        ee6.o(q6bVar, 3.0f, 15.0f, 2.0f);
        q6bVar.j(3.0f, 9.0f);
        q6bVar.g(2.0f);
        q6bVar.h(5.0f, 7.0f);
        ee6.o(q6bVar, 3.0f, 7.0f, 2.0f);
        cg5.B(q6bVar, 7.0f, 13.0f, 14.0f, -2.0f);
        ee6.o(q6bVar, 7.0f, 11.0f, 2.0f);
        cg5.B(q6bVar, 7.0f, 17.0f, 14.0f, -2.0f);
        ee6.o(q6bVar, 7.0f, 15.0f, 2.0f);
        q6bVar.j(7.0f, 7.0f);
        q6bVar.o(2.0f);
        q6bVar.g(14.0f);
        cg5.x(q6bVar, 21.0f, 7.0f, 7.0f, 7.0f);
        iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        b = jw6VarB;
        return jw6VarB;
    }

    public static final jw6 F() {
        jw6 jw6Var = e;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Rounded.MovieFilter", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVarE = cg5.e(21.5f, 4.0f, 18.0f, 4.0f);
        q6bVarE.i(1.74f, 2.61f);
        q6bVarE.e(0.11f, 0.17f, -0.01f, 0.39f, -0.21f, 0.39f);
        q6bVarE.g(-2.0f);
        q6bVarE.e(-0.33f, 0.0f, -0.65f, -0.17f, -0.83f, -0.45f);
        q6bVarE.h(15.0f, 4.0f);
        q6bVarE.g(-2.0f);
        q6bVarE.i(1.74f, 2.61f);
        q6bVarE.e(0.11f, 0.17f, -0.01f, 0.39f, -0.21f, 0.39f);
        q6bVarE.g(-2.0f);
        q6bVarE.e(-0.33f, 0.0f, -0.65f, -0.17f, -0.83f, -0.45f);
        q6bVarE.h(10.0f, 4.0f);
        q6bVarE.h(8.0f, 4.0f);
        q6bVarE.i(1.74f, 2.61f);
        q6bVarE.e(0.11f, 0.17f, -0.01f, 0.39f, -0.21f, 0.39f);
        q6bVarE.g(-2.0f);
        q6bVarE.e(-0.33f, 0.0f, -0.64f, -0.17f, -0.83f, -0.45f);
        q6bVarE.h(5.0f, 4.0f);
        q6bVarE.h(4.0f, 4.0f);
        q6bVarE.e(-1.1f, 0.0f, -1.99f, 0.9f, -1.99f, 2.0f);
        q6bVarE.h(2.0f, 18.0f);
        q6bVarE.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        q6bVarE.g(16.0f);
        q6bVarE.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        q6bVarE.h(22.0f, 4.5f);
        q6bVarE.e(0.0f, -0.28f, -0.22f, -0.5f, -0.5f, -0.5f);
        lra.y(q6bVarE, 11.25f, 15.25f, 10.0f, 18.0f);
        q6bVarE.i(-1.25f, -2.75f);
        q6bVarE.h(6.0f, 14.0f);
        q6bVarE.i(2.75f, -1.25f);
        q6bVarE.h(10.0f, 10.0f);
        q6bVarE.i(1.25f, 2.75f);
        q6bVarE.h(14.0f, 14.0f);
        q6bVarE.i(-2.75f, 1.25f);
        q6bVarE.c();
        q6bVarE.j(16.94f, 11.94f);
        q6bVarE.h(16.0f, 14.0f);
        q6bVarE.i(-0.94f, -2.06f);
        q6bVarE.h(13.0f, 11.0f);
        q6bVarE.i(2.06f, -0.94f);
        q6bVarE.h(16.0f, 8.0f);
        q6bVarE.i(0.94f, 2.06f);
        q6bVarE.h(19.0f, 11.0f);
        q6bVarE.i(-2.06f, 0.94f);
        q6bVarE.c();
        iw6.a(iw6Var, q6bVarE.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        e = jw6VarB;
        return jw6VarB;
    }

    public static final String G(bea beaVar, uu5 uu5Var) {
        beaVar.getClass();
        int i = beaVar.e;
        int i2 = beaVar.d;
        wh9 wh9Var = beaVar.b;
        if (wh9Var == wh9.w && i2 >= 0 && i >= 0) {
            uu5Var.i0(1481768130);
            uu5Var.r(false);
            return lt4.x(i2, i);
        }
        if (wh9Var != wh9.v || i2 < 0) {
            uu5Var.i0(-1309673597);
            uu5Var.r(false);
            return null;
        }
        uu5Var.i0(1481771795);
        String strT = ez1.T(i2, uu5Var);
        uu5Var.r(false);
        return strT;
    }

    public static final void H(o1d o1dVar, ArrayList arrayList) {
        if (!((List) o1dVar.q).isEmpty()) {
            int size = ((List) o1dVar.q).size();
            Object obj = o1dVar.q;
            if (size >= 2) {
                arrayList.add(new nj9(ql2.y1((Iterable) obj)));
            } else {
                Iterator it = ((Iterable) obj).iterator();
                while (it.hasNext()) {
                    arrayList.add(new oj9((ne6) it.next()));
                }
            }
        }
        o1dVar.q = new ArrayList();
    }

    public static boolean I(TextPaint textPaint, String str) {
        return textPaint.hasGlyph(str);
    }

    public static int J(Object... objArr) {
        return Arrays.hashCode(objArr);
    }

    public static final boolean K(Long l, long j) {
        return l != null && l.longValue() >= j - 300000;
    }

    public static final void L(yo7 yo7Var, int[] iArr, int[] iArr2) {
        ze0.I0(-1, 0, 6, iArr);
        ze0.I0(Integer.MIN_VALUE, 0, 6, iArr2);
        List list = yo7Var.n;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ap7 ap7Var = (ap7) list.get(i);
            int i2 = ap7Var.e;
            long j = ap7Var.v;
            dsa dsaVar = yo7Var.v;
            long j2 = ap7Var.w;
            int i3 = dsaVar == dsa.q ? ((int) (j2 & 4294967295L)) + ((int) (j & 4294967295L)) : ((int) (j2 >> 32)) + ((int) (j >> 32));
            if (i3 > iArr2[i2]) {
                iArr[i2] = ap7Var.a;
                iArr2[i2] = i3;
            }
        }
    }

    public static final pw7 M(ypa ypaVar, wt5 wt5Var) {
        pw7 pw7VarW = bn1.w();
        String strC = vpa.c(ypaVar);
        if (strC != null) {
            pw7VarW.add(new cz2(-1206041679, true, new bda(strC, (byte) 5)));
        }
        String strA = vpa.a(ypaVar);
        if (strA != null) {
            pw7VarW.add(new cz2(-1636119128, true, new bda(strA, (byte) 6)));
        }
        String str = ypaVar.d;
        if (str == null || xcg.X0(str)) {
            str = null;
        }
        if (str != null && wt5Var != null) {
            pw7VarW.add(new cz2(-696918508, true, new nd9((Object) ypaVar, (Object) str, (Object) wt5Var, (byte) 12)));
        }
        return bn1.n(pw7VarW);
    }

    public static final ArrayList N(ka4 ka4Var) {
        List list = ka4Var.j;
        ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new rqb(null, null, (String) it.next(), null));
        }
        return arrayList;
    }

    public static final String O(vtg vtgVar) {
        Integer num;
        vtgVar.getClass();
        Integer num2 = vtgVar.e;
        String str = vtgVar.d;
        int iOrdinal = vtgVar.c.ordinal();
        if (iOrdinal == 0) {
            return bjb.p("movie:", str);
        }
        if (iOrdinal == 1) {
            return str;
        }
        if (iOrdinal == 2) {
            if (num2 == null) {
                return null;
            }
            return str + ":" + num2.intValue();
        }
        if (iOrdinal != 3 || num2 == null || (num = vtgVar.f) == null) {
            return null;
        }
        return str + ":" + num2 + ":" + num;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final h8h P(rr9 rr9Var, gt5 gt5Var) {
        ci7 ci7VarS = rn3.S(rr9Var);
        int i = ci7VarS.t;
        c1d rectManager = ((gt) fi7.a(ci7VarS)).getRectManager();
        i8h i8hVar = rectManager.d;
        i8hVar.getClass();
        a3a a3aVar = i8hVar.a;
        h8h h8hVar = new h8h(i8hVar, i, rr9Var, gt5Var);
        Object objB = a3aVar.b(i);
        if (objB == null) {
            a3aVar.j(i, h8hVar);
            objB = h8hVar;
        }
        h8h h8hVar2 = (h8h) objB;
        if (h8hVar2 != h8hVar) {
            while (true) {
                h8h h8hVar3 = h8hVar2.d;
                if (h8hVar3 == null) {
                    break;
                }
                h8hVar2 = h8hVar3;
            }
            h8hVar2.d = h8hVar;
        }
        ci7 ci7VarS2 = rn3.S(rr9Var.q);
        if (ci7VarS2.y != -4) {
            px6 px6Var = rectManager.c;
            int iD = rectManager.d(ci7VarS2);
            long[] jArr = (long[]) px6Var.c;
            int i2 = iD + 2;
            jArr[i2] = (jArr[i2] & 8070450532247928831L) | (-8070450532247928832L);
        }
        rectManager.f = true;
        rectManager.j();
        return h8hVar;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0079  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object Q(cze czeVar, gt5 gt5Var, la3 la3Var) {
        qp9 qp9Var;
        cte cteVar;
        Integer numW;
        String str;
        Integer num;
        String strP;
        Integer numX;
        String str2;
        Integer num2;
        if (la3Var instanceof qp9) {
            qp9Var = (qp9) la3Var;
            int i = qp9Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                qp9Var.x = i - Integer.MIN_VALUE;
            } else {
                qp9Var = new qp9(la3Var);
            }
        } else {
            qp9Var = new qp9(la3Var);
        }
        Object objJ = qp9Var.w;
        int i2 = qp9Var.x;
        try {
            if (i2 == 0) {
                d26.N(objJ);
                if (czeVar != null && (num2 = czeVar.c) != null) {
                    return new pp9(num2.intValue(), czeVar.g, czeVar.i, czeVar.d, czeVar.e, czeVar.o);
                }
                qp9Var.v = czeVar;
                qp9Var.x = 1;
                objJ = gt5Var.j(qp9Var);
                Object obj = jc3.q;
                if (objJ == obj) {
                    return obj;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                czeVar = qp9Var.v;
                d26.N(objJ);
            }
            cteVar = (cte) objJ;
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception unused) {
            cteVar = null;
        }
        if (cteVar == null || (numW = h7e.W(cteVar)) == null) {
            return null;
        }
        int iIntValue = numW.intValue();
        if (czeVar == null || (str2 = czeVar.g) == null) {
            str = cteVar.b;
        } else {
            str = xcg.X0(str2) ? null : str2;
            if (str == null) {
                str = cteVar.b;
            }
        }
        String str3 = str;
        if (czeVar == null || (num = czeVar.i) == null) {
            num = cteVar.c;
        }
        Integer num3 = num;
        if (czeVar == null || (strP = czeVar.d) == null) {
            strP = h7e.P(cteVar);
        }
        String str4 = strP;
        if (czeVar == null || (numX = czeVar.e) == null) {
            numX = h7e.X(cteVar);
        }
        return new pp9(iIntValue, str3, num3, str4, numX, czeVar != null ? czeVar.o : cteVar.q);
    }

    public static final boolean R(Context context, String str, String str2) {
        Uri uri = Uri.parse(str);
        uri.getClass();
        Intent intent = new Intent("android.intent.action.VIEW", uri);
        if (str2 != null) {
            intent.setPackage(str2);
        }
        try {
            context.startActivity(intent);
            return true;
        } catch (ActivityNotFoundException unused) {
            return false;
        }
    }

    public static String S(String str) {
        return edg.E0(str, "http", false) ? str : "https://image.tmdb.org/t/p/w780".concat(str);
    }

    public static final eg T(ks8 ks8Var) {
        fs8 fs8Var;
        String str;
        ts8 ts8Var;
        Integer num;
        gg ggVar;
        String str2 = ks8Var.b;
        String str3 = ks8Var.d;
        if (!e77.i(str2, "watched") || (fs8Var = ks8Var.f) == null || (str = fs8Var.a) == null || (ts8Var = ks8Var.g) == null || (num = ts8Var.a) == null) {
            return null;
        }
        int iIntValue = num.intValue();
        String str4 = ks8Var.c;
        if (e77.i(str4, "movie")) {
            ggVar = gg.q;
        } else {
            ggVar = e77.i(str4, "episode") ? gg.u : gg.t;
        }
        gg ggVar2 = ggVar;
        String string = ks8Var.a;
        if (string == null) {
            String str5 = str3 == null ? "" : str3;
            StringBuilder sbN = b3.n("mdblist-", iIntValue, str, "-", "-");
            sbN.append(str5);
            string = sbN.toString();
        }
        String strB = fs8Var.b();
        if (strB == null) {
            strB = str;
        }
        fg fgVar = new fg(str, str, strB, fs8Var.c);
        String strValueOf = String.valueOf(iIntValue);
        String str6 = ts8Var.b;
        if (str6 == null) {
            str6 = "";
        }
        Integer num2 = ts8Var.c;
        String str7 = ts8Var.d;
        String strS = str7 != null ? S(str7) : null;
        String str8 = ts8Var.e;
        String strS2 = str8 != null ? S(str8) : null;
        Integer num3 = ts8Var.g;
        Integer num4 = ts8Var.h;
        String str9 = ts8Var.i;
        String str10 = str3 == null ? "" : str3;
        Double d2 = ks8Var.e;
        return new eg(string, fgVar, ggVar2, strValueOf, num, str6, num2, strS, strS2, num3, num4, str9, null, str10, d2 != null ? Integer.valueOf(ul8.Q(d2.doubleValue())) : null, null, 4096);
    }

    public static final mf9 U(h9i h9iVar) {
        List list = h9iVar.a;
        ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((e9i) it.next()).a);
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (!xcg.X0((String) obj)) {
                arrayList2.add(obj);
            }
        }
        mx6 mx6VarH0 = ayc.h0(arrayList2);
        List list2 = h9iVar.b;
        ArrayList arrayList3 = new ArrayList(rl2.t0(list2, 10));
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((e9i) it2.next()).a);
        }
        ArrayList arrayList4 = new ArrayList();
        int size2 = arrayList3.size();
        while (i < size2) {
            Object obj2 = arrayList3.get(i);
            i++;
            if (!xcg.X0((String) obj2)) {
                arrayList4.add(obj2);
            }
        }
        return new mf9(mx6VarH0, ayc.h0(arrayList4), h9iVar.d);
    }

    public static final rb9 V(nv9 nv9Var) {
        nv9Var.getClass();
        String str = nv9Var.a;
        Integer numB = gk7.B(nv9Var);
        String strS = gk7.s(nv9Var);
        wh9 wh9Var = wh9.t;
        String str2 = nv9Var.b;
        Integer num = nv9Var.c;
        String str3 = nv9Var.d;
        ea8 ea8Var = nv9Var.j;
        String string = ea8Var != null ? ea8Var.toString() : null;
        String str4 = nv9Var.e;
        String str5 = (String) ql2.M0(nv9Var.f);
        Integer num2 = nv9Var.i;
        List list = nv9Var.l;
        List list2 = !list.isEmpty() ? list : null;
        String strR0 = list2 != null ? ql2.R0(list2, ",", null, null, null, 62) : null;
        String str6 = nv9Var.n;
        List list3 = nv9Var.s;
        String strR1 = list3 != null ? ql2.R0(list3, ",", null, null, null, 62) : null;
        gu3 gu3Var = gu3.a;
        return new rb9(str, numB, strS, null, wh9Var, str2, num, str3, null, string, null, str4, str5, num2, strR0, str6, strR1, gu3.A(), 524305);
    }

    public static final rb9 W(cte cteVar) {
        cteVar.getClass();
        String str = cteVar.a;
        Integer numW = h7e.W(cteVar);
        String strP = h7e.P(cteVar);
        Integer numX = h7e.X(cteVar);
        wh9 wh9Var = wh9.u;
        String str2 = cteVar.b;
        Integer num = cteVar.c;
        String str3 = cteVar.d;
        String str4 = cteVar.m;
        ea8 ea8Var = cteVar.k;
        String string = ea8Var != null ? ea8Var.toString() : null;
        String str5 = cteVar.e;
        String str6 = (String) ql2.M0(cteVar.g);
        if (str6 == null) {
            str6 = cteVar.f;
        }
        Integer num2 = cteVar.j;
        List list = cteVar.o;
        List list2 = !list.isEmpty() ? list : null;
        String strR0 = list2 != null ? ql2.R0(list2, ",", null, null, null, 62) : null;
        String str7 = cteVar.w;
        List list3 = cteVar.B;
        String strR1 = list3 != null ? ql2.R0(list3, ",", null, null, null, 62) : null;
        gu3 gu3Var = gu3.a;
        return new rb9(str, numW, strP, numX, wh9Var, str2, num, str3, str4, null, string, str5, str6, num2, strR0, str7, strR1, gu3.A(), 524289);
    }

    public static final rb9 X(vjh vjhVar, String str, String str2) {
        vjhVar.getClass();
        str.getClass();
        str2.getClass();
        Integer numValueOf = Integer.valueOf(vjhVar.a);
        wh9 wh9Var = wh9.t;
        String str3 = vjhVar.c;
        Integer numI = vjhVar.i();
        String str4 = vjhVar.e;
        String str5 = vjhVar.g;
        String str6 = vjhVar.k;
        String strConcat = str6 != null ? "https://image.tmdb.org/t/p/w500".concat(str6) : null;
        String str7 = vjhVar.l;
        String strConcat2 = str7 != null ? "https://image.tmdb.org/t/p/w780".concat(str7) : null;
        Integer num = vjhVar.f;
        List listE = vjhVar.e();
        List list = !listE.isEmpty() ? listE : null;
        String strR0 = list != null ? ql2.R0(list, ",", null, null, null, 62) : null;
        String strA = vjhVar.a(str2);
        if (strA == null) {
            strA = vjhVar.a("US");
        }
        gu3 gu3Var = gu3.a;
        return new rb9(str, numValueOf, null, null, wh9Var, str3, numI, str4, null, str5, null, strConcat, strConcat2, num, strR0, strA, null, gu3.A(), 524313);
    }

    public static final rb9 Y(l1i l1iVar) {
        List list;
        List list2;
        String str;
        l1iVar.getClass();
        yyh yyhVar = l1iVar.c;
        String strValueOf = String.valueOf(yyhVar.a);
        Integer num = yyhVar.d;
        String str2 = yyhVar.c;
        wh9 wh9Var = wh9.t;
        String str3 = l1iVar.a;
        Integer num2 = l1iVar.b;
        String str4 = l1iVar.e;
        String str5 = l1iVar.w;
        bzh bzhVar = l1iVar.u;
        String strR0 = null;
        String strB = bzhVar != null ? bzhVar.b() : null;
        String strConcat = (bzhVar == null || (list2 = bzhVar.a) == null || (str = (String) ql2.M0(list2)) == null) ? null : "https://".concat(str);
        Integer num3 = l1iVar.f;
        List list3 = l1iVar.r;
        String strR1 = list3 != null ? ql2.R0(list3, ",", null, null, null, 62) : null;
        String str6 = l1iVar.z;
        vth vthVar = l1iVar.v;
        if (vthVar != null && (list = vthVar.a) != null) {
            strR0 = ql2.R0(list, ",", null, null, null, 62);
        }
        gu3 gu3Var = gu3.a;
        return new rb9(strValueOf, num, str2, null, wh9Var, str3, num2, str4, null, str5, null, strB, strConcat, num3, strR1, str6, strR0, gu3.A(), 524305);
    }

    public static final rb9 Z(hai haiVar) {
        List list;
        List list2;
        String str;
        haiVar.getClass();
        yyh yyhVar = haiVar.c;
        String strValueOf = String.valueOf(yyhVar.a);
        Integer num = yyhVar.d;
        String str2 = yyhVar.c;
        Integer num2 = yyhVar.e;
        wh9 wh9Var = wh9.u;
        String str3 = haiVar.a;
        Integer num3 = haiVar.b;
        String str4 = haiVar.e;
        String str5 = haiVar.A;
        String str6 = haiVar.w;
        bzh bzhVar = haiVar.u;
        String strR0 = null;
        String strB = bzhVar != null ? bzhVar.b() : null;
        String strConcat = (bzhVar == null || (list2 = bzhVar.a) == null || (str = (String) ql2.M0(list2)) == null) ? null : "https://".concat(str);
        Integer num4 = haiVar.f;
        List list3 = haiVar.r;
        String strR1 = list3 != null ? ql2.R0(list3, ",", null, null, null, 62) : null;
        String str7 = haiVar.y;
        vth vthVar = haiVar.v;
        if (vthVar != null && (list = vthVar.a) != null) {
            strR0 = ql2.R0(list, ",", null, null, null, 62);
        }
        gu3 gu3Var = gu3.a;
        return new rb9(strValueOf, num, str2, num2, wh9Var, str3, num3, str4, str5, null, str6, strB, strConcat, num4, strR1, str7, strR0, gu3.A(), 524289);
    }

    public static final void a(Set set, Set set2, gt5 gt5Var, uu5 uu5Var, int i) {
        k3b k3bVar;
        pr9 pr9Var;
        int i2;
        uu5 uu5Var2 = uu5Var;
        e00 e00Var = akd.w;
        e00 e00Var2 = akd.z;
        e00 e00Var3 = akd.x;
        e00 e00Var4 = akd.y;
        pg1 pg1Var = xe8.G;
        uu5Var2.k0(-119930815);
        int i3 = i | (uu5Var2.g(set) ? 4 : 2) | (uu5Var2.g(set2) ? 32 : 16) | (uu5Var2.i(gt5Var) ? 256 : 128);
        if (uu5Var2.Y(i3 & 1, (i3 & 147) != 146)) {
            pr9 pr9Var2 = pr9.q;
            sr9 sr9VarG0 = leg.G0(ttf.f(pr9Var2, 1.0f), 16.0f, 12.0f);
            bo2 bo2VarA = zn2.a(new ee0(12.0f, true, new ds()), pg1Var, uu5Var2, 6);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarG0);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z = uu5Var2.T;
            pr9 pr9Var3 = pr9Var2;
            za7 za7Var = ci7.l0;
            if (z) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var4, uu5Var2, bo2VarA);
            tl8.P(e00Var3, uu5Var2, scbVarM);
            tb2.x(iHashCode, uu5Var2, e00Var2, uu5Var2);
            tl8.P(e00Var, uu5Var2, sr9VarF0);
            uu5Var2.i0(947085017);
            for (ce6 ce6Var : cce.n0(set, set2)) {
                switch (ce6Var.ordinal()) {
                    case 0:
                        uu5Var2.i0(1826830810);
                        k3bVar = new k3b(rqh.z(), ual.d0(R.string.watched, uu5Var2));
                        uu5Var2.r(false);
                        break;
                    case 1:
                        uu5Var2.i0(1826834114);
                        k3bVar = new k3b(nal.o(), ual.d0(R.string.watchlist, uu5Var2));
                        uu5Var2.r(false);
                        break;
                    case 2:
                        uu5Var2.i0(1826837544);
                        k3bVar = new k3b(wj7.G(), ual.d0(R.string.profile_your_lists, uu5Var2));
                        uu5Var2.r(false);
                        break;
                    case 3:
                        uu5Var2.i0(1826841260);
                        k3bVar = new k3b(yy1.e0(), ual.d0(R.string.comments, uu5Var2));
                        uu5Var2.r(false);
                        break;
                    case 4:
                        uu5Var2.i0(1826845155);
                        k3bVar = new k3b(gq4.S(), ual.d0(R.string.favourites, uu5Var2));
                        uu5Var2.r(false);
                        break;
                    case 5:
                        uu5Var2.i0(1826848668);
                        k3bVar = new k3b(a7e.T0(), ual.d0(R.string.ratings, uu5Var2));
                        uu5Var2.r(false);
                        break;
                    case 6:
                        uu5Var2.i0(1826852100);
                        k3bVar = new k3b(gq4.S(), ual.d0(R.string.liked_lists, uu5Var2));
                        uu5Var2.r(false);
                        break;
                    default:
                        throw q8k.g(1826829484, uu5Var2, false);
                }
                jw6 jw6Var = (jw6) k3bVar.q;
                String str = (String) k3bVar.t;
                int i4 = i3;
                xhd xhdVarA = uhd.a(new ee0(12.0f, true, new ds()), xe8.E, uu5Var2, 54);
                int iHashCode2 = Long.hashCode(uu5Var2.U);
                scb scbVarM2 = uu5Var2.m();
                pr9 pr9Var4 = pr9Var3;
                sr9 sr9VarF1 = v7h.f0(uu5Var2, pr9Var4);
                u03.d.getClass();
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(za7Var);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(e00Var4, uu5Var2, xhdVarA);
                tl8.P(e00Var3, uu5Var2, scbVarM2);
                tb2.x(iHashCode2, uu5Var2, e00Var2, uu5Var2);
                tl8.P(e00Var, uu5Var2, sr9VarF1);
                za7 za7Var2 = za7Var;
                rs6.a(jw6Var, null, null, akd.n(uu5Var2).s, uu5Var2, 48, 4);
                bo2 bo2VarA2 = zn2.a(jn4.c, pg1Var, uu5Var2, 0);
                int iHashCode3 = Long.hashCode(uu5Var2.U);
                scb scbVarM3 = uu5Var2.m();
                sr9 sr9VarF2 = v7h.f0(uu5Var2, pr9Var4);
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(za7Var2);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(e00Var4, uu5Var2, bo2VarA2);
                tl8.P(e00Var3, uu5Var2, scbVarM3);
                tb2.x(iHashCode3, uu5Var2, e00Var2, uu5Var2);
                tl8.P(e00Var, uu5Var2, sr9VarF2);
                e00 e00Var5 = e00Var2;
                e00 e00Var6 = e00Var3;
                e00 e00Var7 = e00Var4;
                pg1 pg1Var2 = pg1Var;
                r4h.b(str, null, akd.n(uu5Var2).q, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var2).i, uu5Var, 0, 0, 131066);
                if (set2.contains(ce6Var)) {
                    uu5Var.i0(1917137457);
                    String strM = cg5.m(ual.d0(R.string.error_network, uu5Var), " · ", ual.d0(R.string.retry, uu5Var));
                    t5h t5hVar = akd.o(uu5Var).l;
                    long j = akd.n(uu5Var).a;
                    boolean zE = ((i4 & 896) == 256) | uu5Var.e(ce6Var.ordinal());
                    Object objT = uu5Var.T();
                    if (zE || objT == a13.a) {
                        objT = new ly9((Object) gt5Var, (Object) ce6Var, (byte) 8);
                        uu5Var.t0(objT);
                    }
                    sr9 sr9VarQ = ayc.q(pr9Var4, false, null, null, (et5) objT, 15);
                    pr9Var = pr9Var4;
                    i2 = i4;
                    r4h.b(strM, sr9VarQ, j, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var, 0, 0, 131064);
                    uu5Var2 = uu5Var;
                    uu5Var2.r(false);
                } else {
                    pr9Var = pr9Var4;
                    i2 = i4;
                    uu5Var.i0(1917554128);
                    r4h.b(ual.d0(R.string.profile_section_hidden_by_user, uu5Var), null, akd.n(uu5Var).s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var).l, uu5Var, 0, 0, 131066);
                    uu5Var2 = uu5Var;
                    uu5Var2.r(false);
                }
                uu5Var2.r(true);
                uu5Var2.r(true);
                i3 = i2;
                za7Var = za7Var2;
                pr9Var3 = pr9Var;
                e00Var3 = e00Var6;
                e00Var4 = e00Var7;
                e00Var2 = e00Var5;
                pg1Var = pg1Var2;
            }
            uu5Var2.r(false);
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new nd9((Object) set, (Object) set2, (Object) gt5Var, i, (byte) 13);
        }
    }

    public static String a0(i2d i2dVar) {
        int i = i2dVar.v;
        qgl.v(i, "size");
        StringBuilder sb = new StringBuilder((int) Math.min(((long) i) << 3, 1073741824L));
        sb.append('{');
        boolean z = true;
        for (Map.Entry entry : i2dVar.b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append(entry.getKey());
            sb.append('=');
            sb.append(entry.getValue());
            z = false;
        }
        sb.append('}');
        return sb.toString();
    }

    public static final void b(bu7 bu7Var, et5 et5Var, gt5 gt5Var, uu5 uu5Var, int i) {
        uu5 uu5Var2;
        bu7 bu7Var2;
        bu7Var.getClass();
        et5Var.getClass();
        gt5Var.getClass();
        uu5Var.k0(2079953038);
        int i2 = i | (uu5Var.i(bu7Var) ? 4 : 2) | (uu5Var.i(et5Var) ? 32 : 16) | (uu5Var.i(gt5Var) ? 256 : 128);
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            e4a e4aVarB = zsk.B(bu7Var.f, uu5Var);
            do7 do7VarA = fo7.a(0, 3, uu5Var);
            Object[] objArr = new Object[0];
            boolean zI = uu5Var.i(bu7Var);
            Object objT = uu5Var.T();
            if (zI || objT == a13.a) {
                yh yhVar = new yh(0, bu7Var, bu7.class, "loadMore", "loadMore()V", 0, (byte) 29);
                uu5Var.t0(yhVar);
                objT = yhVar;
            }
            uu5Var2 = uu5Var;
            bu7Var2 = bu7Var;
            v76.g(do7VarA, 3, objArr, null, (et5) ((fu5) objT), uu5Var2, 48, 8);
            ea6 ea6VarQ = n86.q(uu5Var2);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarV = v76.v(ttf.d(pr9Var, 1.0f), aab.o0(uu5Var2), null, 6);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarV);
            u03.d.getClass();
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(ci7.l0);
            } else {
                uu5Var2.w0();
            }
            tl8.P(akd.y, uu5Var2, wa9VarC);
            tl8.P(akd.x, uu5Var2, scbVarM);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF0);
            m26.b(ea6VarQ, do7VarA, ul8.N(2099037446, new a6(et5Var, (byte) 15), uu5Var2), hoe.R(ttf.d(pr9Var, 1.0f)), ul8.N(327648928, new og0(do7VarA, e4aVarB, gt5Var, bu7Var2), uu5Var2), uu5Var2, 24960);
            uu5Var2.r(true);
        } else {
            uu5Var2 = uu5Var;
            bu7Var2 = bu7Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new yd3(bu7Var2, et5Var, gt5Var, false, i, (byte) 21);
        }
    }

    public static final int b0(xk7 xk7Var) {
        boolean z = xk7Var.t == dsa.q;
        List list = xk7Var.p;
        if (list.isEmpty()) {
            return 0;
        }
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < list.size()) {
            yk7 yk7Var = (yk7) list.get(i);
            int i4 = z ? yk7Var.x : yk7Var.y;
            if (i4 == -1) {
                i++;
            } else {
                int iMax = 0;
                while (i < list.size()) {
                    yk7 yk7Var2 = (yk7) list.get(i);
                    if ((z ? yk7Var2.x : yk7Var2.y) != i4) {
                        break;
                    }
                    iMax = Math.max(iMax, (int) (z ? ((yk7) list.get(i)).v & 4294967295L : ((yk7) list.get(i)).v >> 32));
                    i++;
                }
                i2 += iMax;
                i3++;
            }
        }
        return (i2 / i3) + xk7Var.v;
    }

    public static final void c(n58 n58Var, boolean z, sr9 sr9Var, uu5 uu5Var, int i) {
        Object obj;
        String strE0;
        List list;
        String str;
        uu5 uu5Var2 = uu5Var;
        n58Var.getClass();
        int i2 = n58Var.a;
        int i3 = n58Var.b;
        uu5Var2.k0(-1177421435);
        int i4 = i | (uu5Var2.g(n58Var) ? 4 : 2) | 384;
        byte b2 = 0;
        if (uu5Var2.Y(i4 & 1, (i4 & 147) != 146)) {
            boolean zF = g06.f(uu5Var2);
            zk4 zk4Var = p6h.g;
            long j = ((hc2) uu5Var2.k(zk4Var)).i;
            boolean z2 = i3 > 0 && i2 == i3;
            zz zzVarB = b00.b(i3 == 0 ? 0.0f : i2 / i3, zF ? ayc.d0() : ayc.o0(400, 0, null, 6), "listCardFill", null, uu5Var2, 3072, 20);
            if (z2) {
                List listO = bn1.O(new wl2(-58617778080317440L), new wl2(-37470608950296576L));
                uu5Var2.i0(436413966);
                String strE1 = ual.e0(R.string.list_progress_complete, new Object[]{Integer.valueOf(i3)}, uu5Var2);
                uu5Var2.r(false);
                list = listO;
                strE0 = strE1;
            } else {
                List listO2 = bn1.O(new wl2(j), new wl2(rn3.G(j, -4294967296L, 0.38f)));
                uu5Var2.i0(436499371);
                strE0 = ual.e0(R.string.list_progress_summary, new Object[]{Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i3 == 0 ? 0 : (i2 * 100) / i3)}, uu5Var2);
                uu5Var2.r(false);
                list = listO2;
            }
            Integer num = n58Var.c;
            if (num == null || !z || z2) {
                num = null;
            }
            if (num == null) {
                uu5Var2.i0(436693523);
                uu5Var2.r(false);
                str = null;
            } else {
                uu5Var2.i0(436693524);
                String strE2 = ual.e0(n58Var.d ? R.string.list_progress_time_left_movies : R.string.list_progress_time_left, new Object[]{nxb.b(num.intValue(), true)}, uu5Var2);
                uu5Var2.r(false);
                str = strE2;
            }
            zk4 zk4Var2 = sl8.a;
            t5h t5hVarA = t5h.a(((pl8) uu5Var2.k(zk4Var2)).b.o, 0L, 0L, null, null, 0L, null, 0L, null, null, 0, 16777151);
            long j2 = ((hc2) uu5Var2.k(zk4Var)).g;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarJ0 = leg.J0(ttf.f(pr9Var, 1.0f), 0.0f, 6.0f, 0.0f, 0.0f, 13);
            Object objT = uu5Var2.T();
            if (objT == a13.a) {
                objT = new rw7(b2);
                uu5Var2.t0(objT);
            }
            sr9 sr9VarB = a8e.b(sr9VarJ0, true, (gt5) objT);
            bo2 bo2VarA = zn2.a(new ee0(4.0f, true, new ds()), xe8.G, uu5Var2, 6);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarB);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z3 = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z3) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var2, bo2VarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF0);
            String str2 = strE0;
            sr9 sr9VarH = ttf.h(ttf.f(pr9Var, 1.0f), 6.0f);
            jhd jhdVar = khd.a;
            sr9 sr9VarW = v76.w(dtk.g(sr9VarH, jhdVar), wl2.c(0.1f, ((pl8) uu5Var2.k(zk4Var2)).a.q), qt.e);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarW);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, wa9VarC);
            tl8.P(e00Var2, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF1);
            tn1.a(0, uu5Var2, v76.v(dtk.g(ttf.f(ttf.c(pr9Var, 1.0f), zsk.t(((Number) zzVarB.getValue()).floatValue(), 0.0f, 1.0f)), jhdVar), new fv7(list, null, 0L, 9187343239835811840L), null, 6));
            uu5Var2.r(true);
            sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
            xhd xhdVarA = uhd.a(jn4.g, xe8.D, uu5Var2, 54);
            int iHashCode3 = Long.hashCode(uu5Var2.U);
            scb scbVarM3 = uu5Var2.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var2, sr9VarF);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, xhdVarA);
            tl8.P(e00Var2, uu5Var2, scbVarM3);
            tb2.x(iHashCode3, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF2);
            if (1.0f <= 0.0d) {
                h17.a("invalid weight; must be greater than zero");
            }
            xj7 xj7Var = new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, false);
            xhd xhdVarA2 = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
            int iHashCode4 = Long.hashCode(uu5Var2.U);
            scb scbVarM4 = uu5Var2.m();
            sr9 sr9VarF3 = v7h.f0(uu5Var2, xj7Var);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, xhdVarA2);
            tl8.P(e00Var2, uu5Var2, scbVarM4);
            tb2.x(iHashCode4, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF3);
            if (z2) {
                uu5Var2.i0(1870421883);
                rs6.a(ul8.A(), null, ttf.p(pr9Var, 12.0f), -58617778080317440L, uu5Var, 432, 0);
                ayc.k(uu5Var, ttf.t(pr9Var, 3.0f));
                uu5Var.r(false);
            } else {
                uu5Var2.i0(1870575643);
                uu5Var2.r(false);
            }
            r4h.b(str2, null, j2, null, 0L, null, po5.y, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVarA, uu5Var, 1572864, 0, 131002);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
            if (str != null) {
                b3.r(8.0f, 216431281, uu5Var2, uu5Var2, pr9Var);
                if (1.0f <= 0.0d) {
                    h17.a("invalid weight; must be greater than zero");
                }
                r4h.b(str, new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, false), j2, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVarA, uu5Var, 0, 0, 131064);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(216590807);
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
            uu5Var2.r(true);
            obj = pr9Var;
        } else {
            uu5Var2.b0();
            obj = sr9Var;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new kd0((Object) n58Var, z, obj, i, (byte) 6);
        }
    }

    public static final boolean c0(x1j x1jVar, Set set) {
        String str;
        List listM0;
        Integer num;
        set.getClass();
        Integer num2 = x1jVar.l;
        String str2 = x1jVar.j;
        if (str2 == null) {
            listM0 = bn1.N("movie:" + x1jVar.f);
        } else {
            String str3 = null;
            if (num2 == null || (num = x1jVar.m) == null) {
                str = null;
            } else {
                str = str2 + ":" + num2 + ":" + num;
            }
            if (num2 != null) {
                str3 = str2 + ":" + num2.intValue();
            }
            listM0 = ze0.M0(new String[]{str, str3, str2});
        }
        if (listM0.isEmpty()) {
            return false;
        }
        Iterator it = listM0.iterator();
        while (it.hasNext()) {
            if (set.contains((String) it.next())) {
                return true;
            }
        }
        return false;
    }

    public static final void d(sr9 sr9Var, long j, long j2, du7 du7Var, cz2 cz2Var, uu5 uu5Var, int i) {
        cz2 cz2Var2;
        long j3;
        long j4;
        du7 du7Var2;
        int i2;
        du7 du7Var3;
        long j5;
        long j6;
        uu5Var.k0(331386280);
        int i3 = i | (uu5Var.g(sr9Var) ? 4 : 2) | 11408;
        if (uu5Var.Y(i3 & 1, (74899 & i3) != 74898)) {
            uu5Var.d0();
            if ((i & 1) == 0 || uu5Var.D()) {
                long jE = dn2.e(34, uu5Var);
                long jB = dn2.b(jE, uu5Var);
                WeakHashMap weakHashMap = mak.w;
                i2 = i3 & (-58353);
                du7Var3 = new du7(new toi(e9e.j(uu5Var).g, e9e.j(uu5Var).b), 57);
                j5 = jE;
                j6 = jB;
            } else {
                uu5Var.b0();
                i2 = i3 & (-58353);
                j5 = j;
                j6 = j2;
                du7Var3 = du7Var;
            }
            uu5Var.s();
            cz2Var2 = cz2Var;
            gjg.a(sr9Var, null, j5, j6, 0.0f, 0.0f, null, ul8.N(-812545661, new kj4((Object) du7Var3, (Object) cz2Var2, (byte) 27), uu5Var), uu5Var, (i2 & 14) | 12582912, 114);
            j4 = j6;
            du7Var2 = du7Var3;
            j3 = j5;
        } else {
            cz2Var2 = cz2Var;
            uu5Var.b0();
            j3 = j;
            j4 = j2;
            du7Var2 = du7Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new g7a(sr9Var, j3, j4, du7Var2, cz2Var2, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0199  */
    /* JADX WARN: Code duplicated, block: B:59:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:60:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:64:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:68:0x0201  */
    public static final void e(final boolean z, final et5 et5Var, final cz2 cz2Var, sr9 sr9Var, boolean z2, final cz2 cz2Var2, boolean z3, b7a b7aVar, uu5 uu5Var, final int i) {
        b7a b7aVar2;
        uu5 uu5Var2;
        sr9 sr9Var2;
        final boolean z4;
        final boolean z5;
        boolean z6;
        boolean z7;
        cz2 cz2VarN;
        jy1 jy1Var;
        et5 et5Var2;
        boolean zG;
        Object objT;
        fje fjeVarB;
        byte b2;
        boolean zG2;
        Object objT2;
        boolean zG3;
        Object objT3;
        uu5Var.k0(-1620317701);
        int i2 = i | (uu5Var.h(z) ? 4 : 2) | (uu5Var.i(et5Var) ? 32 : 16) | 1600512 | (uu5Var.g(b7aVar) ? 8388608 : 4194304) | 100663296;
        byte b3 = 1;
        if (uu5Var.Y(i2 & 1, (38347923 & i2) != 38347922)) {
            uu5Var.d0();
            if ((i & 1) == 0 || uu5Var.D()) {
                sr9Var2 = pr9.q;
                z6 = true;
                z7 = true;
            } else {
                uu5Var.b0();
                sr9Var2 = sr9Var;
                z6 = z2;
                z7 = z3;
            }
            uu5Var.s();
            uu5Var.i0(253276704);
            Object objT4 = uu5Var.T();
            jy1 jy1Var2 = a13.a;
            if (objT4 == jy1Var2) {
                objT4 = tb2.h(uu5Var);
            }
            c3a c3aVar = (c3a) objT4;
            uu5Var.r(false);
            id5 id5VarI0 = jn4.i0(3, uu5Var);
            boolean z8 = z7;
            cz2 cz2VarN2 = ul8.N(206057749, new sg0(b7aVar, z, z6, id5VarI0, cz2Var2, z7, cz2Var), uu5Var);
            if (cz2Var2 == null) {
                uu5Var.i0(254194272);
                uu5Var.r(false);
                cz2VarN = null;
            } else {
                uu5Var.i0(254194273);
                cz2VarN = ul8.N(-2056532825, new zf(b7aVar, z, z6, id5VarI0, cz2Var2), uu5Var);
                uu5Var.r(false);
            }
            cz2 cz2Var3 = cz2VarN;
            boolean z9 = z6;
            b7aVar2 = b7aVar;
            sr9 sr9VarV = ttf.v(ttf.b(u6e.g0(sr9Var2, z, c3aVar, null, z9, new hgd(4), et5Var), 0.0f, 56.0f, 1), 80.0f, 0.0f, 2);
            wa9 wa9VarC = tn1.c(xe8.y, true);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarV);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, wa9VarC);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            zz zzVarB = b00.b(z ? 1.0f : 0.0f, jn4.i0(3, uu5Var), null, null, uu5Var, 0, 28);
            zz zzVarB2 = b00.b(z ? 1.0f : 0.0f, jn4.i0(1, uu5Var), null, null, uu5Var, 0, 28);
            w04 w04Var = (w04) uu5Var.k(x13.e);
            boolean zG4 = uu5Var.g(w04Var);
            Object objT5 = uu5Var.T();
            if (zG4) {
                jy1Var = jy1Var2;
            } else {
                jy1Var = jy1Var2;
                if (objT5 == jy1Var) {
                }
                et5Var2 = (et5) objT5;
                zG = uu5Var.g(c3aVar) | uu5Var.g(et5Var2);
                objT = uu5Var.T();
                if (zG || objT == jy1Var) {
                    objT = new ik8(c3aVar, et5Var2);
                    uu5Var.t0(objT);
                }
                ik8 ik8Var = (ik8) objT;
                if (cz2Var2 != null) {
                    uu5Var.i0(-1825536046);
                    fjeVarB = kje.b(6, uu5Var);
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(-1825440690);
                    fjeVarB = kje.b(6, uu5Var);
                    uu5Var.r(false);
                }
                cz2 cz2VarN3 = ul8.N(455696046, new kj4((Object) fjeVarB, (Object) ik8Var, (byte) 28), uu5Var);
                b2 = 8;
                cz2 cz2VarN4 = ul8.N(2137606782, new nd9(zzVarB, b7aVar2, fjeVarB, b2), uu5Var);
                zG2 = uu5Var.g(zzVarB);
                objT2 = uu5Var.T();
                if (zG2 || objT2 == jy1Var) {
                    objT2 = new e6(zzVarB, (byte) 7);
                    uu5Var.t0(objT2);
                }
                et5 et5Var3 = (et5) objT2;
                zG3 = uu5Var.g(zzVarB2);
                objT3 = uu5Var.T();
                if (zG3 || objT3 == jy1Var) {
                    objT3 = new e6(zzVarB2, b2);
                    uu5Var.t0(objT3);
                }
                f(cz2VarN3, cz2VarN4, cz2VarN2, cz2Var3, z8, et5Var3, (et5) objT3, uu5Var, 25014);
                uu5Var2 = uu5Var;
                uu5Var2.r(true);
                z5 = z8;
                z4 = z9;
            }
            objT5 = new pq(w04Var, b3);
            uu5Var.t0(objT5);
            et5Var2 = (et5) objT5;
            zG = uu5Var.g(c3aVar) | uu5Var.g(et5Var2);
            objT = uu5Var.T();
            if (zG) {
                objT = new ik8(c3aVar, et5Var2);
                uu5Var.t0(objT);
            } else {
                objT = new ik8(c3aVar, et5Var2);
                uu5Var.t0(objT);
            }
            ik8 ik8Var2 = (ik8) objT;
            if (cz2Var2 != null) {
                uu5Var.i0(-1825536046);
                fjeVarB = kje.b(6, uu5Var);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-1825440690);
                fjeVarB = kje.b(6, uu5Var);
                uu5Var.r(false);
            }
            cz2 cz2VarN5 = ul8.N(455696046, new kj4((Object) fjeVarB, (Object) ik8Var2, (byte) 28), uu5Var);
            b2 = 8;
            cz2 cz2VarN6 = ul8.N(2137606782, new nd9(zzVarB, b7aVar2, fjeVarB, b2), uu5Var);
            zG2 = uu5Var.g(zzVarB);
            objT2 = uu5Var.T();
            if (zG2) {
                objT2 = new e6(zzVarB, (byte) 7);
                uu5Var.t0(objT2);
            } else {
                objT2 = new e6(zzVarB, (byte) 7);
                uu5Var.t0(objT2);
            }
            et5 et5Var4 = (et5) objT2;
            zG3 = uu5Var.g(zzVarB2);
            objT3 = uu5Var.T();
            if (zG3) {
                objT3 = new e6(zzVarB2, b2);
                uu5Var.t0(objT3);
            } else {
                objT3 = new e6(zzVarB2, b2);
                uu5Var.t0(objT3);
            }
            f(cz2VarN5, cz2VarN6, cz2VarN2, cz2Var3, z8, et5Var4, (et5) objT3, uu5Var, 25014);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
            z5 = z8;
            z4 = z9;
        } else {
            b7aVar2 = b7aVar;
            uu5Var2 = uu5Var;
            uu5Var2.b0();
            sr9Var2 = sr9Var;
            z4 = z2;
            z5 = z3;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            final b7a b7aVar3 = b7aVar2;
            final sr9 sr9Var3 = sr9Var2;
            f0dVarW.d = new ut5(z, et5Var, cz2Var, sr9Var3, z4, cz2Var2, z5, b7aVar3, i) { // from class: h7a
                public final /* synthetic */ boolean q;
                public final /* synthetic */ et5 t;
                public final /* synthetic */ cz2 u;
                public final /* synthetic */ sr9 v;
                public final /* synthetic */ boolean w;
                public final /* synthetic */ cz2 x;
                public final /* synthetic */ boolean y;
                public final /* synthetic */ b7a z;

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(196993);
                    k2a.e(this.q, this.t, this.u, this.v, this.w, this.x, this.y, this.z, (uu5) obj, iK);
                    return woi.a;
                }
            };
        }
    }

    public static final void f(cz2 cz2Var, cz2 cz2Var2, cz2 cz2Var3, cz2 cz2Var4, boolean z, et5 et5Var, et5 et5Var2, uu5 uu5Var, int i) {
        int i2;
        boolean z2;
        cz2 cz2Var5 = cz2Var4;
        boolean z3 = z;
        uu5Var.k0(-759267492);
        if ((i & 6) == 0) {
            i2 = (uu5Var.i(cz2Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.i(cz2Var2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.i(cz2Var3) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var.i(cz2Var5) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= uu5Var.h(z3) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= uu5Var.i(et5Var) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= uu5Var.i(et5Var2) ? 1048576 : 524288;
        }
        if (uu5Var.Y(i2 & 1, (599187 & i2) != 599186)) {
            j5 j5Var = new j5((byte) 5);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarJ = qt.J(pr9Var, j5Var);
            int i3 = 57344 & i2;
            boolean z4 = ((i2 & 3670016) == 1048576) | ((i2 & 7168) == 2048) | (i3 == 16384);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (z4 || objT == jy1Var) {
                objT = new i7a(cz2Var5, et5Var2, z3);
                uu5Var.t0(objT);
            }
            wa9 wa9Var = (wa9) objT;
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarJ);
            u03.d.getClass();
            uu5Var.m0();
            boolean z5 = uu5Var.T;
            za7 za7Var = ci7.l0;
            if (z5) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var, wa9Var);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            int i4 = i2;
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var, numValueOf);
            tl8.K(uu5Var);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var, sr9VarF0);
            cz2Var.p(uu5Var, Integer.valueOf(i4 & 14));
            cz2Var2.p(uu5Var, Integer.valueOf((i4 >> 3) & 14));
            sr9 sr9VarM = f81.m(pr9Var, "icon");
            rg1 rg1Var = xe8.u;
            wa9 wa9VarC = tn1.c(rg1Var, false);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarM);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, wa9VarC);
            tl8.P(e00Var2, uu5Var, scbVarM2);
            tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF1);
            fk2.t((i4 >> 6) & 14, cz2Var3, uu5Var, true);
            if (cz2Var4 != null) {
                uu5Var.i0(773116085);
                sr9 sr9VarM2 = f81.m(pr9Var, "label");
                boolean z6 = (i3 == 16384) | ((i4 & 458752) == 131072);
                Object objT2 = uu5Var.T();
                if (z6 || objT2 == jy1Var) {
                    z3 = z;
                    objT2 = new ep2((byte) 3, et5Var, z3);
                    uu5Var.t0(objT2);
                } else {
                    z3 = z;
                }
                sr9 sr9VarZ = ick.Z(sr9VarM2, (gt5) objT2);
                wa9 wa9VarC2 = tn1.c(rg1Var, false);
                int iHashCode3 = Long.hashCode(uu5Var.U);
                scb scbVarM3 = uu5Var.m();
                sr9 sr9VarF2 = v7h.f0(uu5Var, sr9VarZ);
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(za7Var);
                } else {
                    uu5Var.w0();
                }
                tl8.P(e00Var, uu5Var, wa9VarC2);
                tl8.P(e00Var2, uu5Var, scbVarM3);
                tb2.x(iHashCode3, uu5Var, e00Var3, uu5Var);
                tl8.P(e00Var4, uu5Var, sr9VarF2);
                cz2Var5 = cz2Var4;
                z2 = true;
                bjb.v((i4 >> 9) & 14, cz2Var5, uu5Var, true, false);
            } else {
                cz2Var5 = cz2Var4;
                z3 = z;
                z2 = true;
                uu5Var.i0(773387087);
                uu5Var.r(false);
            }
            uu5Var.r(z2);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new d7a(cz2Var, cz2Var2, cz2Var3, cz2Var5, z3, et5Var, et5Var2, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0061  */
    /* JADX WARN: Code duplicated, block: B:29:0x0064  */
    /* JADX WARN: Code duplicated, block: B:32:0x006f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0072  */
    /* JADX WARN: Code duplicated, block: B:36:0x0080  */
    /* JADX WARN: Code duplicated, block: B:37:0x0082  */
    /* JADX WARN: Code duplicated, block: B:40:0x008a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x008c  */
    /* JADX WARN: Code duplicated, block: B:44:0x0091  */
    /* JADX WARN: Code duplicated, block: B:45:0x0098  */
    /* JADX WARN: Code duplicated, block: B:47:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:52:? A[RETURN, SYNTHETIC] */
    public static final void g(bea beaVar, et5 et5Var, et5 et5Var2, sr9 sr9Var, boolean z, et5 et5Var3, et5 et5Var4, uu5 uu5Var, int i, int i2) {
        boolean z2;
        int i3;
        int i4;
        int i5;
        boolean z3;
        sr9 sr9Var2;
        boolean z4;
        f0d f0dVarW;
        pr9 pr9Var;
        sr9 sr9VarH;
        beaVar.getClass();
        et5Var.getClass();
        et5Var2.getClass();
        uu5Var.k0(1619575421);
        int i6 = (uu5Var.g(beaVar) ? 4 : 2) | i | (uu5Var.i(et5Var) ? 32 : 16) | (uu5Var.i(et5Var2) ? 256 : 128);
        int i7 = i6 | 3072;
        int i8 = i2 & 16;
        if (i8 == 0) {
            if ((i & 24576) == 0) {
                z2 = z;
                i7 |= uu5Var.h(z2) ? 16384 : 8192;
            }
            if (uu5Var.i(et5Var3)) {
                i3 = 131072;
            } else {
                i3 = 65536;
            }
            int i9 = i7 | i3;
            if (uu5Var.i(et5Var4)) {
                i4 = 1048576;
            } else {
                i4 = 524288;
            }
            i5 = i9 | i4;
            if ((599187 & i5) != 599186) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (uu5Var.Y(i5 & 1, z3)) {
                if (i8 != 0) {
                    z2 = false;
                }
                pr9Var = pr9.q;
                if (z2) {
                    sr9VarH = ttf.f(pr9Var, 1.0f);
                } else {
                    sr9VarH = ttf.h(ttf.t(pr9Var, 260.0f), 156.0f);
                }
                boolean z5 = z2;
                gjg.a(ayc.q(sr9VarH, false, null, null, et5Var, 15), new z3g(12.0f, 12.0f, 12.0f, 12.0f), ((pl8) uu5Var.k(sl8.a)).a.G, 0L, 0.0f, 0.0f, null, ul8.N(-264660990, new ob(z5, (Object) beaVar, (Object) et5Var2, (Object) et5Var3, (Object) et5Var4, (byte) 20), uu5Var), uu5Var, 12582912, 120);
                sr9Var2 = pr9Var;
                z4 = z5;
            } else {
                uu5Var.b0();
                sr9Var2 = sr9Var;
                z4 = z2;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new vo2(beaVar, et5Var, et5Var2, sr9Var2, z4, et5Var3, et5Var4, i, i2);
            }
        }
        i7 = i6 | 27648;
        z2 = z;
        if (uu5Var.i(et5Var3)) {
            i3 = 131072;
        } else {
            i3 = 65536;
        }
        int i10 = i7 | i3;
        if (uu5Var.i(et5Var4)) {
            i4 = 1048576;
        } else {
            i4 = 524288;
        }
        i5 = i10 | i4;
        if ((599187 & i5) != 599186) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (uu5Var.Y(i5 & 1, z3)) {
            if (i8 != 0) {
                z2 = false;
            }
            pr9Var = pr9.q;
            if (z2) {
                sr9VarH = ttf.f(pr9Var, 1.0f);
            } else {
                sr9VarH = ttf.h(ttf.t(pr9Var, 260.0f), 156.0f);
            }
            boolean z6 = z2;
            gjg.a(ayc.q(sr9VarH, false, null, null, et5Var, 15), new z3g(12.0f, 12.0f, 12.0f, 12.0f), ((pl8) uu5Var.k(sl8.a)).a.G, 0L, 0.0f, 0.0f, null, ul8.N(-264660990, new ob(z6, (Object) beaVar, (Object) et5Var2, (Object) et5Var3, (Object) et5Var4, (byte) 20), uu5Var), uu5Var, 12582912, 120);
            sr9Var2 = pr9Var;
            z4 = z6;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
            z4 = z2;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new vo2(beaVar, et5Var, et5Var2, sr9Var2, z4, et5Var3, et5Var4, i, i2);
        }
    }

    public static final void h(String str, String str2, et5 et5Var, uu5 uu5Var, int i) {
        uu5 uu5Var2 = uu5Var;
        str.getClass();
        str2.getClass();
        et5Var.getClass();
        uu5Var2.k0(-824440472);
        int i2 = i | (uu5Var2.g(str) ? 4 : 2) | (uu5Var2.g(str2) ? 32 : 16) | (uu5Var2.i(et5Var) ? 256 : 128);
        if (uu5Var2.Y(i2 & 1, (i2 & 147) != 146)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarI0 = leg.I0(56.0f, 12.0f, 16.0f, 12.0f, ayc.q(ttf.f(pr9Var, 1.0f), false, null, null, et5Var, 15));
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarI0);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z) {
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
            xj7 xj7VarH = bvc.h(uu5Var2, sr9VarF0, e00Var4, 1.0f, true);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, xj7VarH);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, bo2VarA);
            tl8.P(e00Var2, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF1);
            zk4 zk4Var = sl8.a;
            r4h.b(str, null, ((pl8) uu5Var2.k(zk4Var)).a.q, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.k, uu5Var, i2 & 14, 0, 131066);
            r4h.b(str2, null, ((pl8) uu5Var.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.l, uu5Var, (i2 >> 3) & 14, 0, 131066);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
            rs6.a(as4.M(), null, ttf.p(pr9Var, 20.0f), ((pl8) uu5Var2.k(zk4Var)).a.s, uu5Var2, 48, 0);
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new kja(str, str2, et5Var, i, (byte) 0);
        }
    }

    public static final void i(et5 et5Var, et5 et5Var2, gce gceVar, rja rjaVar, uu5 uu5Var, int i) {
        rja rjaVar2;
        final rja rjaVar3;
        et5 et5Var3;
        uu5 uu5Var2 = uu5Var;
        et5Var.getClass();
        et5Var2.getClass();
        uu5Var2.k0(890138520);
        byte b2 = 2;
        byte b3 = 4;
        int i2 = i | (uu5Var2.i(et5Var) ? 4 : 2) | (uu5Var2.i(et5Var2) ? 32 : 16) | (uu5Var2.e(gceVar == null ? -1 : gceVar.ordinal()) ? 256 : 128) | 1024;
        final byte b4 = 1;
        final byte b5 = 0;
        if (uu5Var2.Y(i2 & 1, (i2 & 1171) != 1170)) {
            uu5Var2.d0();
            if ((i & 1) == 0 || uu5Var2.D()) {
                wzi wziVarA = zl9.a(uu5Var2);
                pzi pziVarR = d26.R(r1d.a(rja.class), wziVarA, null, (szi) uu5Var2.k(zl9.a), v76.I(wziVarA), uu5Var);
                uu5Var2 = uu5Var;
                rjaVar3 = (rja) pziVarR;
            } else {
                uu5Var2.b0();
                rjaVar3 = rjaVar;
            }
            uu5Var2.s();
            e4a e4aVarB = zsk.B(rjaVar3.h, uu5Var2);
            Context context = (Context) uu5Var2.k(st.b);
            pg pgVar = new pg(b2);
            boolean zI = uu5Var2.i(rjaVar3);
            Object objT = uu5Var2.T();
            jy1 jy1Var = a13.a;
            if (zI || objT == jy1Var) {
                objT = new ija(rjaVar3, b5);
                uu5Var2.t0(objT);
            }
            ti8 ti8VarA0 = qgl.a0(pgVar, (gt5) objT, uu5Var2);
            ns7 ns7Var = (ns7) uu5Var2.k(ua8.a);
            boolean zI2 = uu5Var2.i(rjaVar3) | uu5Var2.i(ns7Var);
            Object objT2 = uu5Var2.T();
            if (zI2 || objT2 == jy1Var) {
                objT2 = new fu6((Object) ns7Var, (Object) rjaVar3, (byte) 24);
                uu5Var2.t0(objT2);
            }
            jn4.c(ns7Var, (gt5) objT2, uu5Var2);
            if (((mja) e4aVarB.getValue()).l) {
                uu5Var2.i0(989660815);
                boolean zI3 = uu5Var2.i(rjaVar3);
                Object objT3 = uu5Var2.T();
                if (zI3 || objT3 == jy1Var) {
                    objT3 = new et5() { // from class: lja
                        @Override // defpackage.et5
                        public final Object b() {
                            byte b6 = b5;
                            woi woiVar = woi.a;
                            rja rjaVar4 = rjaVar3;
                            switch (b6) {
                                case 0:
                                    rjaVar4.f();
                                    break;
                                default:
                                    rjaVar4.e();
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    uu5Var2.t0(objT3);
                }
                et5 et5Var4 = (et5) objT3;
                boolean zI4 = uu5Var2.i(rjaVar3) | uu5Var2.i(context);
                Object objT4 = uu5Var2.T();
                if (zI4 || objT4 == jy1Var) {
                    objT4 = new ly9(rjaVar3, context, b3);
                    uu5Var2.t0(objT4);
                }
                gk7.i(et5Var4, (et5) objT4, 0, 0, uu5Var2, 0, 12);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(990086538);
                uu5Var2.r(false);
            }
            boolean zI5 = uu5Var2.i(context);
            Object objT5 = uu5Var2.T();
            byte b6 = 3;
            if (zI5 || objT5 == jy1Var) {
                objT5 = new zf2(context, b6);
                uu5Var2.t0(objT5);
            }
            et5 et5Var5 = (et5) objT5;
            if (((mja) e4aVarB.getValue()).n) {
                uu5Var2.i0(990407140);
                boolean zI6 = uu5Var2.i(rjaVar3);
                Object objT6 = uu5Var2.T();
                if (zI6 || objT6 == jy1Var) {
                    objT6 = new et5() { // from class: lja
                        @Override // defpackage.et5
                        public final Object b() {
                            byte b7 = b4;
                            woi woiVar = woi.a;
                            rja rjaVar4 = rjaVar3;
                            switch (b7) {
                                case 0:
                                    rjaVar4.f();
                                    break;
                                default:
                                    rjaVar4.e();
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    uu5Var2.t0(objT6);
                }
                et5 et5Var6 = (et5) objT6;
                boolean zI7 = uu5Var2.i(rjaVar3) | uu5Var2.g(et5Var5);
                Object objT7 = uu5Var2.T();
                if (zI7 || objT7 == jy1Var) {
                    objT7 = new ly9((Object) rjaVar3, (Object) et5Var5, (byte) 5);
                    uu5Var2.t0(objT7);
                }
                et5Var3 = et5Var5;
                gk7.i(et5Var6, (et5) objT7, R.string.notification_exact_alarm_title, R.string.notification_exact_alarm_description, uu5Var2, 0, 0);
                uu5Var2.r(false);
            } else {
                et5Var3 = et5Var5;
                uu5Var2.i0(990781930);
                uu5Var2.r(false);
            }
            do7 do7VarA = fo7.a(0, 3, uu5Var2);
            rja rjaVar4 = rjaVar3;
            m26.b(n86.q(uu5Var2), do7VarA, ul8.N(-1750427034, new a6(et5Var, (byte) 17), uu5Var2), v76.w(ttf.d(pr9.q, 1.0f), ((pl8) uu5Var2.k(sl8.a)).a.n, qt.e), ul8.N(-922600820, new w31(rjaVar4, ti8VarA0, et5Var2, et5Var3, context, gceVar, do7VarA, e4aVarB), uu5Var2), uu5Var2, 24960);
            rjaVar2 = rjaVar4;
        } else {
            uu5Var.b0();
            rjaVar2 = rjaVar;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new pm5(et5Var, et5Var2, gceVar, rjaVar2, i);
        }
    }

    public static final void j(sja sjaVar, gt5 gt5Var, uu5 uu5Var, int i) {
        sja sjaVar2;
        gt5 gt5Var2;
        uu5 uu5Var2 = uu5Var;
        sjaVar.getClass();
        gt5Var.getClass();
        uu5Var2.k0(1141415317);
        int i2 = i | (uu5Var2.e(sjaVar.ordinal()) ? 4 : 2) | (uu5Var2.i(gt5Var) ? 32 : 16);
        if (uu5Var2.Y(i2 & 1, (i2 & 19) != 18)) {
            Object objT = uu5Var2.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = tl8.B(Boolean.FALSE);
                uu5Var2.t0(objT);
            }
            e4a e4aVar = (e4a) objT;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
            be0 be0Var = jn4.c;
            pg1 pg1Var = xe8.G;
            bo2 bo2VarA = zn2.a(be0Var, pg1Var, uu5Var2, 0);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarF);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var2, bo2VarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF0);
            sr9 sr9VarF2 = ttf.f(pr9Var, 1.0f);
            Object objT2 = uu5Var2.T();
            if (objT2 == jy1Var) {
                objT2 = new my9(e4aVar, (byte) 10);
                uu5Var2.t0(objT2);
            }
            sr9 sr9VarF1 = leg.F0(ayc.q(sr9VarF2, false, null, null, (et5) objT2, 15), 16.0f);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF3 = v7h.f0(uu5Var2, sr9VarF1);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, xhdVarA);
            tl8.P(e00Var2, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF3);
            jw6 jw6VarL = jn4.L();
            zk4 zk4Var = sl8.a;
            rs6.a(jw6VarL, null, ttf.p(pr9Var, 24.0f), ((pl8) uu5Var2.k(zk4Var)).a.s, uu5Var2, 48, 0);
            xj7 xj7VarH = fk2.h(pr9Var, 16.0f, uu5Var2, 1.0f, true);
            bo2 bo2VarA2 = zn2.a(be0Var, pg1Var, uu5Var2, 0);
            int iHashCode3 = Long.hashCode(uu5Var2.U);
            scb scbVarM3 = uu5Var2.m();
            sr9 sr9VarF4 = v7h.f0(uu5Var2, xj7VarH);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, bo2VarA2);
            tl8.P(e00Var2, uu5Var2, scbVarM3);
            tb2.x(iHashCode3, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF4);
            r4h.b(ual.d0(R.string.settings_when_to_notify, uu5Var2), null, ((pl8) uu5Var2.k(zk4Var)).a.q, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.j, uu5Var, 0, 0, 131066);
            r4h.b(y(sjaVar, uu5Var), null, ((hc2) uu5Var.k(p6h.g)).i, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.l, uu5Var, 0, 0, 131066);
            uu5Var.r(true);
            rs6.a(gq4.R(), null, a7e.J0(ttf.p(pr9Var, 24.0f), ((Boolean) e4aVar.getValue()).booleanValue(), uu5Var), ((pl8) uu5Var.k(zk4Var)).a.s, uu5Var, 48, 0);
            uu5Var.r(true);
            sjaVar2 = sjaVar;
            gt5Var2 = gt5Var;
            ul8.f(((Boolean) e4aVar.getValue()).booleanValue(), null, qr4.d(null, 15).a(qr4.f(ayc.o0(200, 0, null, 6), 0.0f, 2)), qr4.m(null, 15).a(qr4.g(ayc.o0(120, 0, et9.a, 2), 0.0f, 2)), null, ul8.N(-941095289, new qa0((byte) 15, gt5Var2, (Object) sjaVar2, (Object) e4aVar), uu5Var), uu5Var, 1572870, 18);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
        } else {
            sjaVar2 = sjaVar;
            gt5Var2 = gt5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new jja(sjaVar2, gt5Var2, i, (byte) 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:59:0x009f  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:70:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:72:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:74:0x010a  */
    /* JADX WARN: Code duplicated, block: B:75:0x010c  */
    /* JADX WARN: Code duplicated, block: B:79:0x0117  */
    /* JADX WARN: Code duplicated, block: B:82:0x0137  */
    /* JADX WARN: Code duplicated, block: B:84:0x0175  */
    /* JADX WARN: Code duplicated, block: B:87:0x017e  */
    /* JADX WARN: Code duplicated, block: B:89:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:? A[RETURN, SYNTHETIC] */
    public static final void k(final String str, final String str2, final int i, final long j, final et5 et5Var, final boolean z, boolean z2, uu5 uu5Var, final int i2, final int i3) {
        int i4;
        final boolean z3;
        int i5;
        boolean z4;
        f0d f0dVarW;
        boolean z5;
        boolean z6;
        Object objT;
        jy1 jy1Var;
        Object objT2;
        f0d f0dVarW2;
        uu5Var.k0(-458556829);
        if ((i2 & 6) == 0) {
            i4 = (uu5Var.g(str) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= uu5Var.g(str2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= uu5Var.e(i) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= uu5Var.f(j) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= uu5Var.i(et5Var) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i4 |= uu5Var.h(z) ? 131072 : 65536;
        }
        int i6 = i3 & 64;
        if (i6 == 0) {
            if ((1572864 & i2) == 0) {
                z3 = z2;
                i4 |= uu5Var.h(z3) ? 1048576 : 524288;
            }
            i5 = i4;
            if ((599187 & i5) != 599186) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (uu5Var.Y(i5 & 1, z4)) {
                if (i6 != 0) {
                    z5 = false;
                } else {
                    z5 = z3;
                }
                if (z) {
                    uu5Var.i0(1424700465);
                    int i7 = i5 >> 3;
                    wj7.g(str, i, et5Var, null, false, z5, str2, uu5Var, (i5 & 14) | (i7 & 112) | ((i5 >> 6) & 896) | (i7 & 458752) | ((i5 << 15) & 3670016), 24);
                    uu5Var.r(false);
                    f0dVarW2 = uu5Var.w();
                    if (f0dVarW2 != null) {
                        final byte b2 = 0;
                        final boolean z7 = z5;
                        f0dVarW2.d = new ut5() { // from class: qpa
                            @Override // defpackage.ut5
                            public final Object p(Object obj, Object obj2) {
                                byte b3 = b2;
                                woi woiVar = woi.a;
                                int i8 = i2;
                                switch (b3) {
                                    case 0:
                                        ((Integer) obj2).getClass();
                                        int iK = nal.K(i8 | 1);
                                        k2a.k(str, str2, i, j, et5Var, z, z7, (uu5) obj, iK, i3);
                                        break;
                                    default:
                                        ((Integer) obj2).getClass();
                                        int iK2 = nal.K(i8 | 1);
                                        k2a.k(str, str2, i, j, et5Var, z, z7, (uu5) obj, iK2, i3);
                                        break;
                                }
                                return woiVar;
                            }
                        };
                        return;
                    }
                    return;
                }
                uu5Var.i0(1424836927);
                uu5Var.r(false);
                if ((i5 & 112) == 32) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                objT = uu5Var.T();
                jy1Var = a13.a;
                if (z6 || objT == jy1Var) {
                    objT = new bj9(str2, (byte) 1);
                    uu5Var.t0(objT);
                }
                sr9 sr9VarB = a8e.b(pr9.q, false, (gt5) objT);
                jhd jhdVar = khd.a;
                long jC = wl2.c(0.12f, j);
                objT2 = uu5Var.T();
                if (objT2 == jy1Var) {
                    objT2 = tb2.h(uu5Var);
                }
                gjg.c(et5Var, sr9VarB, false, jhdVar, jC, j, 0.0f, 0.0f, null, (c3a) objT2, ul8.N(-627007378, new rpa(i, j, str, z5), uu5Var), uu5Var, ((i5 >> 12) & 14) | 805306368 | ((i5 << 6) & 458752), 452);
                z3 = z5;
            } else {
                uu5Var.b0();
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                final byte b3 = 1;
                f0dVarW.d = new ut5() { // from class: qpa
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        byte b4 = b3;
                        woi woiVar = woi.a;
                        int i8 = i2;
                        switch (b4) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iK = nal.K(i8 | 1);
                                k2a.k(str, str2, i, j, et5Var, z, z3, (uu5) obj, iK, i3);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iK2 = nal.K(i8 | 1);
                                k2a.k(str, str2, i, j, et5Var, z, z3, (uu5) obj, iK2, i3);
                                break;
                        }
                        return woiVar;
                    }
                };
            }
        }
        i4 |= 1572864;
        z3 = z2;
        i5 = i4;
        if ((599187 & i5) != 599186) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (uu5Var.Y(i5 & 1, z4)) {
            if (i6 != 0) {
                z5 = false;
            } else {
                z5 = z3;
            }
            if (z) {
                uu5Var.i0(1424700465);
                int i8 = i5 >> 3;
                wj7.g(str, i, et5Var, null, false, z5, str2, uu5Var, (i5 & 14) | (i8 & 112) | ((i5 >> 6) & 896) | (i8 & 458752) | ((i5 << 15) & 3670016), 24);
                uu5Var.r(false);
                f0dVarW2 = uu5Var.w();
                if (f0dVarW2 != null) {
                    final byte b4 = 0;
                    final boolean z8 = z5;
                    f0dVarW2.d = new ut5() { // from class: qpa
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            byte b5 = b4;
                            woi woiVar = woi.a;
                            int i9 = i2;
                            switch (b5) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iK = nal.K(i9 | 1);
                                    k2a.k(str, str2, i, j, et5Var, z, z8, (uu5) obj, iK, i3);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iK2 = nal.K(i9 | 1);
                                    k2a.k(str, str2, i, j, et5Var, z, z8, (uu5) obj, iK2, i3);
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    return;
                }
                return;
            }
            uu5Var.i0(1424836927);
            uu5Var.r(false);
            if ((i5 & 112) == 32) {
                z6 = true;
            } else {
                z6 = false;
            }
            objT = uu5Var.T();
            jy1Var = a13.a;
            if (z6) {
                objT = new bj9(str2, (byte) 1);
                uu5Var.t0(objT);
            } else {
                objT = new bj9(str2, (byte) 1);
                uu5Var.t0(objT);
            }
            sr9 sr9VarB2 = a8e.b(pr9.q, false, (gt5) objT);
            jhd jhdVar2 = khd.a;
            long jC2 = wl2.c(0.12f, j);
            objT2 = uu5Var.T();
            if (objT2 == jy1Var) {
                objT2 = tb2.h(uu5Var);
            }
            gjg.c(et5Var, sr9VarB2, false, jhdVar2, jC2, j, 0.0f, 0.0f, null, (c3a) objT2, ul8.N(-627007378, new rpa(i, j, str, z5), uu5Var), uu5Var, ((i5 >> 12) & 14) | 805306368 | ((i5 << 6) & 458752), 452);
            z3 = z5;
        } else {
            uu5Var.b0();
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            final byte b5 = 1;
            f0dVarW.d = new ut5() { // from class: qpa
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    byte b6 = b5;
                    woi woiVar = woi.a;
                    int i9 = i2;
                    switch (b6) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iK = nal.K(i9 | 1);
                            k2a.k(str, str2, i, j, et5Var, z, z3, (uu5) obj, iK, i3);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iK2 = nal.K(i9 | 1);
                            k2a.k(str, str2, i, j, et5Var, z, z3, (uu5) obj, iK2, i3);
                            break;
                    }
                    return woiVar;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x019c  */
    /* JADX WARN: Code duplicated, block: B:104:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x007f  */
    /* JADX WARN: Code duplicated, block: B:49:0x0083  */
    /* JADX WARN: Code duplicated, block: B:51:0x0086  */
    /* JADX WARN: Code duplicated, block: B:53:0x008e  */
    /* JADX WARN: Code duplicated, block: B:54:0x0091  */
    /* JADX WARN: Code duplicated, block: B:58:0x009f  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:65:0x00af  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:78:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:83:0x00d7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:92:0x0118  */
    /* JADX WARN: Code duplicated, block: B:93:0x011e  */
    /* JADX WARN: Code duplicated, block: B:96:0x0142  */
    /* JADX WARN: Code duplicated, block: B:98:0x014c  */
    public static final void l(final ypa ypaVar, final boolean z, final boolean z2, final wt5 wt5Var, sr9 sr9Var, float f, uu5 uu5Var, final int i, final int i2) {
        int i3;
        sr9 sr9Var2;
        int i4;
        float f2;
        int i5;
        byte b2;
        boolean z3;
        final sr9 sr9Var3;
        final float f3;
        f0d f0dVarW;
        ut5 ut5Var;
        pr9 pr9Var;
        final sr9 sr9Var4;
        final float f4;
        String strC;
        String str;
        String strA;
        String str2;
        float f5;
        ypaVar.getClass();
        uu5Var.k0(562480751);
        if ((i & 6) == 0) {
            i3 = (uu5Var.i(ypaVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= uu5Var.h(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= uu5Var.h(z2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= (i & 4096) == 0 ? uu5Var.g(wt5Var) : uu5Var.i(wt5Var) ? 2048 : 1024;
        }
        int i6 = i2 & 16;
        if (i6 == 0) {
            if ((i & 24576) == 0) {
                sr9Var2 = sr9Var;
                i3 |= uu5Var.g(sr9Var2) ? 16384 : 8192;
            }
            i4 = i2 & 32;
            if (i4 != 0) {
                if ((196608 & i) == 0) {
                    f2 = f;
                    if (uu5Var.d(f2)) {
                        i5 = 131072;
                    } else {
                        i5 = 65536;
                    }
                    i3 |= i5;
                }
                b2 = 1;
                if ((74899 & i3) != 74898) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (uu5Var.Y(i3 & 1, z3)) {
                    pr9Var = pr9.q;
                    if (i6 != 0) {
                        sr9Var4 = pr9Var;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if (i4 != 0) {
                        f4 = 0.0f;
                    } else {
                        f4 = f2;
                    }
                    strC = vpa.c(ypaVar);
                    str = null;
                    if (!z) {
                        strC = null;
                    }
                    strA = vpa.a(ypaVar);
                    if (!z2) {
                        strA = null;
                    }
                    str2 = ypaVar.d;
                    if (str2 != null && !xcg.X0(str2) && wt5Var != null) {
                        str = str2;
                    }
                    if (strC != null && strA == null && str == null) {
                        f0dVarW = uu5Var.w();
                        if (f0dVarW == null) {
                            return;
                        }
                        final byte b3 = 1;
                        ut5Var = new ut5() { // from class: ppa
                            @Override // defpackage.ut5
                            public final Object p(Object obj, Object obj2) {
                                byte b4 = b3;
                                woi woiVar = woi.a;
                                int i7 = i;
                                switch (b4) {
                                    case 0:
                                        ((Integer) obj2).getClass();
                                        int iK = nal.K(i7 | 1);
                                        k2a.l(ypaVar, z, z2, wt5Var, sr9Var4, f4, (uu5) obj, iK, i2);
                                        break;
                                    default:
                                        ((Integer) obj2).getClass();
                                        int iK2 = nal.K(i7 | 1);
                                        k2a.l(ypaVar, z, z2, wt5Var, sr9Var4, f4, (uu5) obj, iK2, i2);
                                        break;
                                }
                                return woiVar;
                            }
                        };
                    } else {
                        sr9 sr9Var5 = sr9Var4;
                        f5 = f4;
                        sr9 sr9VarF = ttf.f(sr9Var5, 1.0f);
                        bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
                        int iHashCode = Long.hashCode(uu5Var.U);
                        scb scbVarM = uu5Var.m();
                        sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarF);
                        u03.d.getClass();
                        uu5Var.m0();
                        if (uu5Var.T) {
                            uu5Var.l(ci7.l0);
                        } else {
                            uu5Var.w0();
                        }
                        tl8.P(akd.y, uu5Var, bo2VarA);
                        tl8.P(akd.x, uu5Var, scbVarM);
                        tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
                        tl8.K(uu5Var);
                        tl8.P(akd.w, uu5Var, sr9VarF0);
                        if (cf4.b(f5, 0.0f) > 0) {
                            bvc.p(f5, -1653018765, uu5Var, uu5Var, pr9Var);
                        } else {
                            uu5Var.i0(296070045);
                        }
                        uu5Var.r(false);
                        String str3 = strC;
                        f2 = f5;
                        dq4.a(ttf.f(pr9Var, 1.0f), new ee0(8.0f, true, new cc(xe8.H, b2)), new ee0(8.0f, true, new ds()), null, 0, 0, ul8.N(1443463562, new tg0((Object) str3, (Object) strA, (Object) str, (Object) wt5Var, (Object) ypaVar, (byte) 8), uu5Var), uu5Var, 1573302, 56);
                        uu5Var.r(true);
                        sr9Var3 = sr9Var5;
                    }
                    f0dVarW.d = ut5Var;
                }
                uu5Var.b0();
                sr9Var3 = sr9Var2;
                f3 = f2;
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    final byte b4 = 0;
                    ut5Var = new ut5() { // from class: ppa
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            byte b5 = b4;
                            woi woiVar = woi.a;
                            int i7 = i;
                            switch (b5) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iK = nal.K(i7 | 1);
                                    k2a.l(ypaVar, z, z2, wt5Var, sr9Var3, f3, (uu5) obj, iK, i2);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iK2 = nal.K(i7 | 1);
                                    k2a.l(ypaVar, z, z2, wt5Var, sr9Var3, f3, (uu5) obj, iK2, i2);
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    f0dVarW.d = ut5Var;
                }
            }
            i3 |= 196608;
            f2 = f;
            b2 = 1;
            if ((74899 & i3) != 74898) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (uu5Var.Y(i3 & 1, z3)) {
                pr9Var = pr9.q;
                if (i6 != 0) {
                    sr9Var4 = pr9Var;
                } else {
                    sr9Var4 = sr9Var2;
                }
                if (i4 != 0) {
                    f4 = 0.0f;
                } else {
                    f4 = f2;
                }
                strC = vpa.c(ypaVar);
                str = null;
                if (!z) {
                    strC = null;
                }
                strA = vpa.a(ypaVar);
                if (!z2) {
                    strA = null;
                }
                str2 = ypaVar.d;
                if (str2 != null) {
                    str = str2;
                }
                if (strC != null) {
                }
                sr9 sr9Var6 = sr9Var4;
                f5 = f4;
                sr9 sr9VarF2 = ttf.f(sr9Var6, 1.0f);
                bo2 bo2VarA2 = zn2.a(jn4.c, xe8.G, uu5Var, 0);
                int iHashCode2 = Long.hashCode(uu5Var.U);
                scb scbVarM2 = uu5Var.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarF2);
                u03.d.getClass();
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(ci7.l0);
                } else {
                    uu5Var.w0();
                }
                tl8.P(akd.y, uu5Var, bo2VarA2);
                tl8.P(akd.x, uu5Var, scbVarM2);
                tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode2));
                tl8.K(uu5Var);
                tl8.P(akd.w, uu5Var, sr9VarF1);
                if (cf4.b(f5, 0.0f) > 0) {
                    bvc.p(f5, -1653018765, uu5Var, uu5Var, pr9Var);
                } else {
                    uu5Var.i0(296070045);
                }
                uu5Var.r(false);
                String str4 = strC;
                f2 = f5;
                dq4.a(ttf.f(pr9Var, 1.0f), new ee0(8.0f, true, new cc(xe8.H, b2)), new ee0(8.0f, true, new ds()), null, 0, 0, ul8.N(1443463562, new tg0((Object) str4, (Object) strA, (Object) str, (Object) wt5Var, (Object) ypaVar, (byte) 8), uu5Var), uu5Var, 1573302, 56);
                uu5Var.r(true);
                sr9Var3 = sr9Var6;
            } else {
                uu5Var.b0();
                sr9Var3 = sr9Var2;
            }
            f3 = f2;
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                final byte b5 = 0;
                ut5Var = new ut5() { // from class: ppa
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        byte b6 = b5;
                        woi woiVar = woi.a;
                        int i7 = i;
                        switch (b6) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iK = nal.K(i7 | 1);
                                k2a.l(ypaVar, z, z2, wt5Var, sr9Var3, f3, (uu5) obj, iK, i2);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iK2 = nal.K(i7 | 1);
                                k2a.l(ypaVar, z, z2, wt5Var, sr9Var3, f3, (uu5) obj, iK2, i2);
                                break;
                        }
                        return woiVar;
                    }
                };
                f0dVarW.d = ut5Var;
            }
        }
        i3 |= 24576;
        sr9Var2 = sr9Var;
        i4 = i2 & 32;
        if (i4 != 0) {
            if ((196608 & i) == 0) {
                f2 = f;
                if (uu5Var.d(f2)) {
                    i5 = 131072;
                } else {
                    i5 = 65536;
                }
                i3 |= i5;
            }
            b2 = 1;
            if ((74899 & i3) != 74898) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (uu5Var.Y(i3 & 1, z3)) {
                pr9Var = pr9.q;
                if (i6 != 0) {
                    sr9Var4 = pr9Var;
                } else {
                    sr9Var4 = sr9Var2;
                }
                if (i4 != 0) {
                    f4 = 0.0f;
                } else {
                    f4 = f2;
                }
                strC = vpa.c(ypaVar);
                str = null;
                if (!z) {
                    strC = null;
                }
                strA = vpa.a(ypaVar);
                if (!z2) {
                    strA = null;
                }
                str2 = ypaVar.d;
                if (str2 != null) {
                    str = str2;
                }
                if (strC != null) {
                }
                sr9 sr9Var7 = sr9Var4;
                f5 = f4;
                sr9 sr9VarF3 = ttf.f(sr9Var7, 1.0f);
                bo2 bo2VarA3 = zn2.a(jn4.c, xe8.G, uu5Var, 0);
                int iHashCode3 = Long.hashCode(uu5Var.U);
                scb scbVarM3 = uu5Var.m();
                sr9 sr9VarF4 = v7h.f0(uu5Var, sr9VarF3);
                u03.d.getClass();
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(ci7.l0);
                } else {
                    uu5Var.w0();
                }
                tl8.P(akd.y, uu5Var, bo2VarA3);
                tl8.P(akd.x, uu5Var, scbVarM3);
                tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode3));
                tl8.K(uu5Var);
                tl8.P(akd.w, uu5Var, sr9VarF4);
                if (cf4.b(f5, 0.0f) > 0) {
                    bvc.p(f5, -1653018765, uu5Var, uu5Var, pr9Var);
                } else {
                    uu5Var.i0(296070045);
                }
                uu5Var.r(false);
                String str5 = strC;
                f2 = f5;
                dq4.a(ttf.f(pr9Var, 1.0f), new ee0(8.0f, true, new cc(xe8.H, b2)), new ee0(8.0f, true, new ds()), null, 0, 0, ul8.N(1443463562, new tg0((Object) str5, (Object) strA, (Object) str, (Object) wt5Var, (Object) ypaVar, (byte) 8), uu5Var), uu5Var, 1573302, 56);
                uu5Var.r(true);
                sr9Var3 = sr9Var7;
            } else {
                uu5Var.b0();
                sr9Var3 = sr9Var2;
            }
            f3 = f2;
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                final byte b6 = 0;
                ut5Var = new ut5() { // from class: ppa
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        byte b7 = b6;
                        woi woiVar = woi.a;
                        int i7 = i;
                        switch (b7) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iK = nal.K(i7 | 1);
                                k2a.l(ypaVar, z, z2, wt5Var, sr9Var3, f3, (uu5) obj, iK, i2);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iK2 = nal.K(i7 | 1);
                                k2a.l(ypaVar, z, z2, wt5Var, sr9Var3, f3, (uu5) obj, iK2, i2);
                                break;
                        }
                        return woiVar;
                    }
                };
                f0dVarW.d = ut5Var;
            }
        }
        i3 |= 196608;
        f2 = f;
        b2 = 1;
        if ((74899 & i3) != 74898) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (uu5Var.Y(i3 & 1, z3)) {
            pr9Var = pr9.q;
            if (i6 != 0) {
                sr9Var4 = pr9Var;
            } else {
                sr9Var4 = sr9Var2;
            }
            if (i4 != 0) {
                f4 = 0.0f;
            } else {
                f4 = f2;
            }
            strC = vpa.c(ypaVar);
            str = null;
            if (!z) {
                strC = null;
            }
            strA = vpa.a(ypaVar);
            if (!z2) {
                strA = null;
            }
            str2 = ypaVar.d;
            if (str2 != null) {
                str = str2;
            }
            if (strC != null) {
            }
            sr9 sr9Var8 = sr9Var4;
            f5 = f4;
            sr9 sr9VarF5 = ttf.f(sr9Var8, 1.0f);
            bo2 bo2VarA4 = zn2.a(jn4.c, xe8.G, uu5Var, 0);
            int iHashCode4 = Long.hashCode(uu5Var.U);
            scb scbVarM4 = uu5Var.m();
            sr9 sr9VarF6 = v7h.f0(uu5Var, sr9VarF5);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, bo2VarA4);
            tl8.P(akd.x, uu5Var, scbVarM4);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode4));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF6);
            if (cf4.b(f5, 0.0f) > 0) {
                bvc.p(f5, -1653018765, uu5Var, uu5Var, pr9Var);
            } else {
                uu5Var.i0(296070045);
            }
            uu5Var.r(false);
            String str6 = strC;
            f2 = f5;
            dq4.a(ttf.f(pr9Var, 1.0f), new ee0(8.0f, true, new cc(xe8.H, b2)), new ee0(8.0f, true, new ds()), null, 0, 0, ul8.N(1443463562, new tg0((Object) str6, (Object) strA, (Object) str, (Object) wt5Var, (Object) ypaVar, (byte) 8), uu5Var), uu5Var, 1573302, 56);
            uu5Var.r(true);
            sr9Var3 = sr9Var8;
        } else {
            uu5Var.b0();
            sr9Var3 = sr9Var2;
        }
        f3 = f2;
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            final byte b7 = 0;
            ut5Var = new ut5() { // from class: ppa
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    byte b8 = b7;
                    woi woiVar = woi.a;
                    int i7 = i;
                    switch (b8) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iK = nal.K(i7 | 1);
                            k2a.l(ypaVar, z, z2, wt5Var, sr9Var3, f3, (uu5) obj, iK, i2);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iK2 = nal.K(i7 | 1);
                            k2a.l(ypaVar, z, z2, wt5Var, sr9Var3, f3, (uu5) obj, iK2, i2);
                            break;
                    }
                    return woiVar;
                }
            };
            f0dVarW.d = ut5Var;
        }
    }

    public static final void m(String str, boolean z, uu5 uu5Var, int i, int i2) {
        boolean z2;
        uu5Var.k0(-2036048401);
        int i3 = i | (uu5Var.g(str) ? 4 : 2);
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= uu5Var.h(z) ? 32 : 16;
        }
        boolean z3 = false;
        if (uu5Var.Y(i3 & 1, (i3 & 19) != 18)) {
            if (i4 == 0) {
                z3 = z;
            }
            Context context = (Context) uu5Var.k(st.b);
            String strD0 = ual.d0(R.string.nuvio_not_installed, uu5Var);
            String strD1 = ual.d0(R.string.brand_nuvio, uu5Var);
            String strD2 = ual.d0(R.string.open_in_nuvio, uu5Var);
            boolean zI = uu5Var.i(context) | ((i3 & 14) == 4) | uu5Var.g(strD0);
            Object objT = uu5Var.T();
            if (zI || objT == a13.a) {
                objT = new spa(context, str, strD0, (byte) 1);
                uu5Var.t0(objT);
            }
            k(strD1, strD2, R.drawable.ic_nuvio, -51070253525893120L, (et5) objT, z3, false, uu5Var, ((i3 << 12) & 458752) | 3072, 64);
            z2 = z3;
        } else {
            uu5Var.b0();
            z2 = z;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new tpa(str, z2, i, i2, (byte) 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0056  */
    /* JADX WARN: Code duplicated, block: B:29:0x0058  */
    /* JADX WARN: Code duplicated, block: B:32:0x0061 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x0063  */
    /* JADX WARN: Code duplicated, block: B:34:0x0065  */
    /* JADX WARN: Code duplicated, block: B:37:0x0077  */
    /* JADX WARN: Code duplicated, block: B:40:0x0086  */
    /* JADX WARN: Code duplicated, block: B:43:0x009c  */
    /* JADX WARN: Code duplicated, block: B:44:0x009f  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:51:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:56:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:58:0x0124  */
    /* JADX WARN: Code duplicated, block: B:61:0x012e  */
    /* JADX WARN: Code duplicated, block: B:63:? A[RETURN, SYNTHETIC] */
    public static final void n(ypa ypaVar, String str, wt5 wt5Var, boolean z, uu5 uu5Var, int i, int i2) {
        boolean z2;
        int i3;
        boolean z3;
        boolean z4;
        f0d f0dVarW;
        boolean z5;
        Context context;
        Object objT;
        Object obj;
        hc3 hc3Var;
        Object objT2;
        e4a e4aVar;
        String strD0;
        elb elbVar;
        boolean z6;
        boolean z7;
        boolean zI;
        Object objT3;
        uu5Var.k0(745911960);
        int i4 = (uu5Var.i(ypaVar) ? 4 : 2) | i | (uu5Var.g(str) ? 32 : 16) | (uu5Var.g(wt5Var) ? 256 : 128);
        int i5 = i2 & 8;
        if (i5 == 0) {
            if ((i & 3072) == 0) {
                z2 = z;
                i4 |= uu5Var.h(z2) ? 2048 : 1024;
            }
            i3 = i4;
            if ((i3 & 1171) != 1170) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (uu5Var.Y(i3 & 1, z3)) {
                if (i5 != 0) {
                    z5 = false;
                } else {
                    z5 = z2;
                }
                context = (Context) uu5Var.k(st.b);
                objT = uu5Var.T();
                obj = a13.a;
                if (objT == obj) {
                    objT = jn4.B(uu5Var);
                    uu5Var.t0(objT);
                }
                hc3Var = (hc3) objT;
                objT2 = uu5Var.T();
                if (objT2 == obj) {
                    objT2 = tl8.B(Boolean.FALSE);
                    uu5Var.t0(objT2);
                }
                e4aVar = (e4a) objT2;
                strD0 = ual.d0(R.string.plex_not_found, uu5Var);
                if (ypaVar.a) {
                    elbVar = elb.q;
                } else {
                    elbVar = elb.t;
                }
                String strD1 = ual.d0(R.string.brand_plex, uu5Var);
                String strD2 = ual.d0(R.string.open_in_plex, uu5Var);
                boolean zBooleanValue = ((Boolean) e4aVar.getValue()).booleanValue();
                boolean zI2 = uu5Var.i(hc3Var);
                if ((i3 & 896) != 256) {
                    z6 = false;
                } else {
                    z6 = true;
                }
                boolean z8 = zI2 | z6;
                if ((i3 & 112) == 32) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                zI = z8 | z7 | uu5Var.i(ypaVar) | uu5Var.e(elbVar.ordinal()) | uu5Var.i(context) | uu5Var.g(strD0);
                objT3 = uu5Var.T();
                if (zI || objT3 == obj) {
                    objT3 = new bj(hc3Var, e4aVar, wt5Var, str, ypaVar, elbVar, context, strD0);
                    uu5Var.t0(objT3);
                }
                boolean z9 = z5;
                k(strD1, strD2, R.drawable.ic_plex, -7423846676168704L, (et5) objT3, z9, zBooleanValue, uu5Var, ((i3 << 6) & 458752) | 3072, 0);
                z4 = z9;
            } else {
                uu5Var.b0();
                z4 = z2;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new upa(ypaVar, str, wt5Var, z4, i, i2);
            }
        }
        i4 |= 3072;
        z2 = z;
        i3 = i4;
        if ((i3 & 1171) != 1170) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (uu5Var.Y(i3 & 1, z3)) {
            if (i5 != 0) {
                z5 = false;
            } else {
                z5 = z2;
            }
            context = (Context) uu5Var.k(st.b);
            objT = uu5Var.T();
            obj = a13.a;
            if (objT == obj) {
                objT = jn4.B(uu5Var);
                uu5Var.t0(objT);
            }
            hc3Var = (hc3) objT;
            objT2 = uu5Var.T();
            if (objT2 == obj) {
                objT2 = tl8.B(Boolean.FALSE);
                uu5Var.t0(objT2);
            }
            e4aVar = (e4a) objT2;
            strD0 = ual.d0(R.string.plex_not_found, uu5Var);
            if (ypaVar.a) {
                elbVar = elb.q;
            } else {
                elbVar = elb.t;
            }
            String strD3 = ual.d0(R.string.brand_plex, uu5Var);
            String strD4 = ual.d0(R.string.open_in_plex, uu5Var);
            boolean zBooleanValue2 = ((Boolean) e4aVar.getValue()).booleanValue();
            boolean zI3 = uu5Var.i(hc3Var);
            if ((i3 & 896) != 256) {
                z6 = false;
            } else {
                z6 = true;
            }
            boolean z10 = zI3 | z6;
            if ((i3 & 112) == 32) {
                z7 = true;
            } else {
                z7 = false;
            }
            zI = z10 | z7 | uu5Var.i(ypaVar) | uu5Var.e(elbVar.ordinal()) | uu5Var.i(context) | uu5Var.g(strD0);
            objT3 = uu5Var.T();
            if (zI) {
                objT3 = new bj(hc3Var, e4aVar, wt5Var, str, ypaVar, elbVar, context, strD0);
                uu5Var.t0(objT3);
            } else {
                objT3 = new bj(hc3Var, e4aVar, wt5Var, str, ypaVar, elbVar, context, strD0);
                uu5Var.t0(objT3);
            }
            boolean z11 = z5;
            k(strD3, strD4, R.drawable.ic_plex, -7423846676168704L, (et5) objT3, z11, zBooleanValue2, uu5Var, ((i3 << 6) & 458752) | 3072, 0);
            z4 = z11;
        } else {
            uu5Var.b0();
            z4 = z2;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new upa(ypaVar, str, wt5Var, z4, i, i2);
        }
    }

    public static final void o(String str, boolean z, uu5 uu5Var, int i, int i2) {
        boolean z2;
        uu5Var.k0(174383717);
        int i3 = i | (uu5Var.g(str) ? 4 : 2);
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= uu5Var.h(z) ? 32 : 16;
        }
        if (uu5Var.Y(i3 & 1, (i3 & 19) != 18)) {
            boolean z3 = i4 != 0 ? false : z;
            Context context = (Context) uu5Var.k(st.b);
            String strD0 = ual.d0(R.string.stremio_not_installed, uu5Var);
            String strD1 = ual.d0(R.string.brand_stremio, uu5Var);
            String strD2 = ual.d0(R.string.open_in_stremio, uu5Var);
            boolean zI = uu5Var.i(context) | ((i3 & 14) == 4) | uu5Var.g(strD0);
            Object objT = uu5Var.T();
            if (zI || objT == a13.a) {
                objT = new spa(context, str, strD0, (byte) 0);
                uu5Var.t0(objT);
            }
            boolean z4 = z3;
            k(strD1, strD2, R.drawable.ic_stremio, -33111839915114496L, (et5) objT, z4, false, uu5Var, ((i3 << 12) & 458752) | 3072, 64);
            z2 = z4;
        } else {
            uu5Var.b0();
            z2 = z;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new tpa(str, z2, i, i2, (byte) 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:284:0x0563  */
    /* JADX WARN: Code duplicated, block: B:289:0x057c  */
    /* JADX WARN: Code duplicated, block: B:291:0x0589  */
    /* JADX WARN: Code duplicated, block: B:293:0x0590  */
    /* JADX WARN: Code duplicated, block: B:299:0x05ed  */
    /* JADX WARN: Code duplicated, block: B:304:0x0648  */
    /* JADX WARN: Code duplicated, block: B:307:0x0672  */
    /* JADX WARN: Code duplicated, block: B:309:0x0676  */
    /* JADX WARN: Code duplicated, block: B:312:0x0681  */
    /* JADX WARN: Code duplicated, block: B:317:0x06a9  */
    /* JADX WARN: Code duplicated, block: B:323:0x06ed  */
    /* JADX WARN: Code duplicated, block: B:325:0x06f3  */
    /* JADX WARN: Code duplicated, block: B:326:0x0709  */
    /* JADX WARN: Code duplicated, block: B:329:0x0719  */
    /* JADX WARN: Code duplicated, block: B:330:0x071c  */
    /* JADX WARN: Code duplicated, block: B:334:0x0725 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:335:0x0727  */
    /* JADX WARN: Code duplicated, block: B:337:0x072b  */
    /* JADX WARN: Code duplicated, block: B:340:0x0739  */
    /* JADX WARN: Code duplicated, block: B:342:0x0741  */
    /* JADX WARN: Code duplicated, block: B:346:0x074e  */
    /* JADX WARN: Code duplicated, block: B:347:0x0751  */
    /* JADX WARN: Code duplicated, block: B:351:0x075a  */
    /* JADX WARN: Code duplicated, block: B:358:0x07ad  */
    /* JADX WARN: Code duplicated, block: B:359:0x07b5  */
    /* JADX WARN: Code duplicated, block: B:362:0x07ed  */
    /* JADX WARN: Code duplicated, block: B:363:0x07f0  */
    /* JADX WARN: Code duplicated, block: B:366:0x07f9  */
    /* JADX WARN: Code duplicated, block: B:367:0x07fc  */
    /* JADX WARN: Code duplicated, block: B:370:0x0804  */
    /* JADX WARN: Code duplicated, block: B:371:0x0807  */
    /* JADX WARN: Code duplicated, block: B:374:0x081e  */
    /* JADX WARN: Code duplicated, block: B:375:0x0821  */
    /* JADX WARN: Code duplicated, block: B:378:0x082c  */
    /* JADX WARN: Code duplicated, block: B:379:0x082f  */
    /* JADX WARN: Code duplicated, block: B:382:0x0839  */
    /* JADX WARN: Code duplicated, block: B:383:0x083c  */
    /* JADX WARN: Code duplicated, block: B:386:0x084d  */
    /* JADX WARN: Code duplicated, block: B:387:0x0850  */
    /* JADX WARN: Code duplicated, block: B:390:0x0861  */
    /* JADX WARN: Code duplicated, block: B:391:0x0864  */
    /* JADX WARN: Code duplicated, block: B:394:0x0872  */
    /* JADX WARN: Code duplicated, block: B:395:0x0875  */
    /* JADX WARN: Code duplicated, block: B:398:0x0893  */
    /* JADX WARN: Code duplicated, block: B:399:0x0896  */
    /* JADX WARN: Code duplicated, block: B:402:0x089d  */
    /* JADX WARN: Code duplicated, block: B:403:0x08a0  */
    /* JADX WARN: Code duplicated, block: B:406:0x08aa  */
    /* JADX WARN: Code duplicated, block: B:407:0x08ad  */
    /* JADX WARN: Code duplicated, block: B:410:0x08b8  */
    /* JADX WARN: Code duplicated, block: B:411:0x08bb  */
    /* JADX WARN: Code duplicated, block: B:414:0x08c8  */
    /* JADX WARN: Code duplicated, block: B:415:0x08cb  */
    /* JADX WARN: Code duplicated, block: B:418:0x0908  */
    /* JADX WARN: Code duplicated, block: B:419:0x090b  */
    /* JADX WARN: Code duplicated, block: B:422:0x0917  */
    /* JADX WARN: Code duplicated, block: B:423:0x091a  */
    /* JADX WARN: Code duplicated, block: B:426:0x0929  */
    /* JADX WARN: Code duplicated, block: B:427:0x092c  */
    /* JADX WARN: Code duplicated, block: B:430:0x0938  */
    /* JADX WARN: Code duplicated, block: B:431:0x093b  */
    /* JADX WARN: Code duplicated, block: B:434:0x0943  */
    /* JADX WARN: Code duplicated, block: B:435:0x0946  */
    /* JADX WARN: Code duplicated, block: B:438:0x094e  */
    /* JADX WARN: Code duplicated, block: B:439:0x0951  */
    /* JADX WARN: Code duplicated, block: B:442:0x0961  */
    /* JADX WARN: Code duplicated, block: B:443:0x0964  */
    /* JADX WARN: Code duplicated, block: B:446:0x096c  */
    /* JADX WARN: Code duplicated, block: B:449:0x0973  */
    /* JADX WARN: Code duplicated, block: B:450:0x0990  */
    /* JADX WARN: Code duplicated, block: B:454:0x0a18  */
    /* JADX WARN: Code duplicated, block: B:457:0x0a4e  */
    /* JADX WARN: Code duplicated, block: B:460:0x0a98  */
    /* JADX WARN: Code duplicated, block: B:461:0x0a9c  */
    /* JADX WARN: Code duplicated, block: B:464:0x0ab7  */
    /* JADX WARN: Code duplicated, block: B:465:0x0acc  */
    /* JADX WARN: Code duplicated, block: B:467:0x0adc  */
    /* JADX WARN: Code duplicated, block: B:470:0x0ae3  */
    /* JADX WARN: Code duplicated, block: B:471:0x0ae7  */
    /* JADX WARN: Code duplicated, block: B:475:0x0af9  */
    /* JADX WARN: Code duplicated, block: B:479:0x0b37  */
    /* JADX WARN: Code duplicated, block: B:481:0x0b47  */
    /* JADX WARN: Code duplicated, block: B:483:0x0b57  */
    /* JADX WARN: Code duplicated, block: B:486:0x0b5c  */
    /* JADX WARN: Code duplicated, block: B:490:0x0b6e  */
    /* JADX WARN: Code duplicated, block: B:494:0x0bae  */
    /* JADX WARN: Code duplicated, block: B:496:0x0bb2  */
    /* JADX WARN: Code duplicated, block: B:499:0x0bd3  */
    /* JADX WARN: Code duplicated, block: B:500:0x0bd6  */
    /* JADX WARN: Code duplicated, block: B:503:0x0bdf A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:505:0x0be6  */
    /* JADX WARN: Code duplicated, block: B:508:0x0bfc  */
    /* JADX WARN: Code duplicated, block: B:511:0x0c1c  */
    /* JADX WARN: Code duplicated, block: B:512:0x0c2a  */
    /* JADX WARN: Code duplicated, block: B:514:0x0c36  */
    /* JADX WARN: Code duplicated, block: B:516:0x0c3d  */
    /* JADX WARN: Code duplicated, block: B:518:0x0c41  */
    /* JADX WARN: Code duplicated, block: B:519:0x0c44  */
    /* JADX WARN: Code duplicated, block: B:522:0x0c4c  */
    /* JADX WARN: Code duplicated, block: B:525:0x0c56 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:527:0x0c5d  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void p(final fta ftaVar, final String str, final et5 et5Var, final et5 et5Var2, et5 et5Var3, final et5 et5Var4, final ut5 ut5Var, final ut5 ut5Var2, final wt5 wt5Var, final vt5 vt5Var, final ut5 ut5Var3, final et5 et5Var5, final et5 et5Var6, final et5 et5Var7, final et5 et5Var8, final et5 et5Var9, final et5 et5Var10, final gt5 gt5Var, final et5 et5Var11, final gt5 gt5Var2, final et5 et5Var12, final gt5 gt5Var3, final et5 et5Var13, final et5 et5Var14, final gt5 gt5Var4, final gt5 gt5Var5, sr9 sr9Var, qnc qncVar, fj3 fj3Var, uu5 uu5Var, final int i) {
        et5 et5Var15;
        fta ftaVar2;
        String str2;
        gt5 gt5Var6;
        final sr9 sr9Var2;
        final qnc qncVar2;
        final fj3 fj3Var2;
        int i2;
        qnc qncVar3;
        int i3;
        fj3 fj3Var3;
        sr9 sr9Var3;
        e4a e4aVar;
        sui suiVar;
        boolean z;
        boolean zH;
        Object objT;
        pw7 pw7VarW;
        final boolean zBooleanValue;
        float fY0;
        boolean zG;
        Object objT2;
        float fY1;
        float fY2;
        boolean zD;
        Object objT3;
        float f;
        final d5g d5gVar;
        boolean z2;
        Object objT4;
        e4a e4aVar2;
        boolean zH2;
        Object objT5;
        boolean z3;
        do7 do7Var;
        wl2 wl2Var;
        String str3;
        wl2 wl2VarA;
        long j;
        int i4;
        boolean z4;
        Object objT6;
        String str4;
        mv0 mv0VarY;
        String strB;
        String str5;
        int i5;
        boolean z5;
        Object objT7;
        e4a e4aVar3;
        ea6 ea6VarQ;
        final eu0 eu0VarQ;
        sui suiVar2;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        int i6;
        boolean z20;
        boolean z21;
        boolean z22;
        boolean z23;
        boolean z24;
        boolean z25;
        boolean z26;
        boolean z27;
        Object objT8;
        jy1 jy1Var;
        jy1 jy1Var2;
        float f2;
        final e4a e4aVar4;
        eu0 eu0Var;
        uu5 uu5Var2;
        uu5 uu5Var3;
        ea6 ea6Var;
        String str6;
        uu5 uu5Var4;
        l1i l1iVar;
        boolean zG2;
        Object objT9;
        jy1 jy1Var3;
        qnc qncVar4;
        Object objF;
        Object objT10;
        jy1 jy1Var4;
        e4a e4aVar5;
        sui suiVar3;
        fj3 fj3Var4;
        qnc qncVar5;
        hai haiVar;
        boolean zG3;
        Object objT11;
        jy1 jy1Var5;
        Object objT12;
        jy1 jy1Var6;
        sui suiVar4;
        String str7;
        boolean z28;
        Object objT13;
        jy1 jy1Var7;
        e4a e4aVar6;
        Object objT14;
        ltc ltcVar;
        boolean z29;
        boolean z30;
        boolean z31;
        Object objT15;
        wl2 wl2VarE;
        ftaVar.getClass();
        boolean z32 = ftaVar.l;
        boolean z33 = ftaVar.b;
        sui suiVar5 = ftaVar.j;
        str.getClass();
        et5Var.getClass();
        et5Var2.getClass();
        ut5Var.getClass();
        ut5Var2.getClass();
        vt5Var.getClass();
        ut5Var3.getClass();
        uu5Var.k0(-541119159);
        int i7 = i | (uu5Var.g(ftaVar) ? 4 : 2) | (uu5Var.g(str) ? 32 : 16) | (uu5Var.i(et5Var) ? 256 : 128) | (uu5Var.i(et5Var2) ? 2048 : 1024) | (uu5Var.i(et5Var3) ? 16384 : 8192) | (uu5Var.i(et5Var4) ? 131072 : 65536) | (uu5Var.i(ut5Var) ? 1048576 : 524288) | (uu5Var.i(ut5Var2) ? 8388608 : 4194304) | (uu5Var.i(wt5Var) ? 67108864 : 33554432) | (uu5Var.i(vt5Var) ? 536870912 : 268435456);
        int i8 = (uu5Var.i(ut5Var3) ? 4 : 2) | (uu5Var.i(et5Var5) ? 32 : 16) | (uu5Var.i(et5Var6) ? 256 : 128) | (uu5Var.i(et5Var7) ? 2048 : 1024) | (uu5Var.i(et5Var8) ? 16384 : 8192) | (uu5Var.i(et5Var9) ? 131072 : 65536) | (uu5Var.i(et5Var10) ? 1048576 : 524288) | (uu5Var.i(gt5Var) ? 8388608 : 4194304) | (uu5Var.i(et5Var11) ? 67108864 : 33554432) | (uu5Var.i(gt5Var2) ? 536870912 : 268435456);
        int i9 = (uu5Var.i(et5Var12) ? (char) 4 : (char) 2) | (uu5Var.i(gt5Var3) ? ' ' : (char) 16) | (uu5Var.i(et5Var13) ? (char) 256 : (char) 128) | (uu5Var.i(et5Var14) ? (char) 2048 : (char) 1024) | (uu5Var.i(gt5Var4) ? (char) 16384 : (char) 8192) | (uu5Var.i(gt5Var5) ? (char) 0 : (char) 0) | 39321600;
        if (uu5Var.Y(i7 & 1, ((i7 & 306783379) == 306783378 && (i8 & 306783379) == 306783378 && (i9 & 38347923) == 38347922) ? false : true)) {
            uu5Var.d0();
            int i10 = i & 1;
            pr9 pr9Var = pr9.q;
            if (i10 == 0 || uu5Var.D()) {
                wzi wziVarA = zl9.a(uu5Var);
                zk4 zk4Var = zl9.a;
                i2 = 0;
                qncVar3 = (qnc) d26.R(r1d.a(qnc.class), wziVarA, null, (szi) uu5Var.k(zk4Var), v76.I(wziVarA), uu5Var);
                wzi wziVarA2 = zl9.a(uu5Var);
                i3 = i9 & (-264241153);
                fj3Var3 = (fj3) d26.R(r1d.a(fj3.class), wziVarA2, null, (szi) uu5Var.k(zk4Var), v76.I(wziVarA2), uu5Var);
                sr9Var3 = pr9Var;
            } else {
                uu5Var.b0();
                i3 = i9 & (-264241153);
                sr9Var3 = sr9Var;
                qncVar3 = qncVar;
                fj3Var3 = fj3Var;
                i2 = 0;
            }
            int i11 = i3;
            uu5Var.s();
            WeakHashMap weakHashMap = mak.w;
            final float fD = nal.c(e9e.j(uu5Var).f, uu5Var).d() + 56.0f + 0.0f;
            Object[] objArr = new Object[i2];
            pq6 pq6Var = do7.w;
            Object objT16 = uu5Var.T();
            jy1 jy1Var8 = a13.a;
            if (objT16 == jy1Var8) {
                objT16 = new gq9((byte) 6);
                uu5Var.t0(objT16);
            }
            do7 do7Var2 = (do7) bf3.Y(objArr, pq6Var, (et5) objT16, uu5Var, 384);
            Object objT17 = uu5Var.T();
            if (objT17 == jy1Var8) {
                objT17 = jn4.B(uu5Var);
                uu5Var.t0(objT17);
            }
            final hc3 hc3Var = (hc3) objT17;
            Object objT18 = uu5Var.T();
            if (objT18 == jy1Var8) {
                objT18 = tl8.B(Boolean.FALSE);
                uu5Var.t0(objT18);
            }
            final e4a e4aVar7 = (e4a) objT18;
            Object objT19 = uu5Var.T();
            ja3 ja3Var = null;
            if (objT19 == jy1Var8) {
                objT19 = tl8.B(null);
                uu5Var.t0(objT19);
            }
            final e4a e4aVar8 = (e4a) objT19;
            Object objT20 = uu5Var.T();
            if (objT20 == jy1Var8) {
                objT20 = tl8.B(null);
                uu5Var.t0(objT20);
            }
            e4a e4aVar9 = (e4a) objT20;
            wzi wziVarA3 = zl9.a(uu5Var);
            final tj2 tj2Var = (tj2) d26.R(r1d.a(tj2.class), wziVarA3, null, (szi) uu5Var.k(zl9.a), v76.I(wziVarA3), uu5Var);
            final e4a e4aVarB = zsk.B(tj2Var.c, uu5Var);
            Object[] objArr2 = new Object[i2];
            Object objT21 = uu5Var.T();
            byte b2 = 7;
            if (objT21 == jy1Var8) {
                objT21 = new gq9(b2);
                uu5Var.t0(objT21);
            }
            final e4a e4aVar10 = (e4a) bf3.W(objArr2, (et5) objT21, uu5Var, 48);
            Object[] objArr3 = new Object[0];
            Object objT22 = uu5Var.T();
            if (objT22 == jy1Var8) {
                objT22 = new gq9((byte) 8);
                uu5Var.t0(objT22);
            }
            final e4a e4aVar11 = (e4a) bf3.W(objArr3, (et5) objT22, uu5Var, 48);
            final boolean z34 = ftaVar.g || !ftaVar.u.isEmpty();
            boolean z35 = ftaVar.d || !ftaVar.m.isEmpty();
            boolean z36 = ftaVar.c || !ftaVar.n.isEmpty();
            boolean z37 = ftaVar.f || !ftaVar.o.isEmpty();
            boolean z38 = ftaVar.h || !ftaVar.s.isEmpty();
            boolean z39 = (!ftaVar.q && ftaVar.p.isEmpty() && ftaVar.r == null) ? false : true;
            boolean z40 = ftaVar.i || !ftaVar.x.isEmpty();
            boolean zH3 = uu5Var.h(z33) | uu5Var.h(z34) | uu5Var.h(z35) | uu5Var.h(z36) | uu5Var.h(z37) | uu5Var.h(z38) | uu5Var.h(z39) | uu5Var.h(z40) | uu5Var.h(ftaVar.e) | uu5Var.g(ftaVar.w) | uu5Var.h(ftaVar.O) | uu5Var.g(ftaVar.J) | uu5Var.h(ftaVar.L) | uu5Var.h(z32);
            Object objT23 = uu5Var.T();
            if (zH3 || objT23 == jy1Var8) {
                pw7 pw7VarW2 = bn1.w();
                if (ftaVar.b || ftaVar.l) {
                    pw7VarW2.add(cyb.t);
                }
                if (ftaVar.O && (ftaVar.g || !ftaVar.u.isEmpty())) {
                    pw7VarW2.add(cyb.y);
                }
                if (ftaVar.d || !ftaVar.m.isEmpty()) {
                    pw7VarW2.add(cyb.A);
                }
                if (ftaVar.c || !ftaVar.n.isEmpty()) {
                    pw7VarW2.add(cyb.B);
                }
                if (ftaVar.f || !ftaVar.o.isEmpty()) {
                    pw7VarW2.add(cyb.C);
                }
                if (ftaVar.h || !ftaVar.s.isEmpty()) {
                    pw7VarW2.add(cyb.D);
                }
                if (ftaVar.q || !ftaVar.p.isEmpty() || ftaVar.r != null) {
                    pw7VarW2.add(cyb.E);
                }
                if (ftaVar.L && !ftaVar.J.isEmpty()) {
                    pw7VarW2.add(cyb.J);
                }
                if (ftaVar.e || !ftaVar.w.isEmpty()) {
                    pw7VarW2.add(cyb.G);
                }
                if (ftaVar.i || !ftaVar.x.isEmpty()) {
                    pw7VarW2.add(cyb.H);
                }
                objT23 = bn1.n(pw7VarW2);
                uu5Var.t0(objT23);
            }
            final List list = (List) objT23;
            Object objT24 = uu5Var.T();
            if (objT24 == jy1Var8) {
                objT24 = tl8.B(null);
                uu5Var.t0(objT24);
            }
            e4a e4aVar12 = (e4a) objT24;
            cyb cybVar = (cyb) e4aVar12.getValue();
            boolean zI = uu5Var.i(list);
            Object objT25 = uu5Var.T();
            if (zI || objT25 == jy1Var8) {
                objT25 = new t6a((byte) 4, ja3Var, list, e4aVar12);
                uu5Var.t0(objT25);
            }
            jn4.i(list, cybVar, (ut5) objT25, uu5Var);
            Object objT26 = uu5Var.T();
            if (objT26 == jy1Var8) {
                objT26 = tl8.B(Boolean.FALSE);
                uu5Var.t0(objT26);
            }
            final e4a e4aVar13 = (e4a) objT26;
            float f3 = list.size() <= 1 ? 0.0f : 48.0f;
            ze zeVar = ftaVar.I;
            boolean z41 = (zeVar == null || ze.c(zeVar)) ? false : true;
            if (suiVar5 != null) {
                suiVar5.getClass();
                suiVar = suiVar5;
                e4aVar = e4aVar12;
                z = true;
                boolean z42 = uh7.Z(suiVar.h) != null || suiVar.i != null || suiVar.l || suiVar.m != null || !suiVar.n.isEmpty() || !suiVar.o.isEmpty();
                if (z33 && !z32) {
                    z = false;
                }
                zH = uu5Var.h(z41) | uu5Var.h(z);
                float f4 = f3;
                objT = uu5Var.T();
                if (zH || objT == jy1Var8) {
                    pw7VarW = bn1.w();
                    pw7VarW.add("hero");
                    if (z41) {
                        pw7VarW.add("active_checkin");
                    }
                    if (z) {
                        pw7VarW.add(q7b.d);
                    }
                    objT = bn1.n(pw7VarW);
                    uu5Var.t0(objT);
                }
                final List list2 = (List) objT;
                zBooleanValue = ((Boolean) uu5Var.k(n86.a)).booleanValue();
                float f5 = fD + f4 + 0.0f;
                w04 w04Var = (w04) uu5Var.k(x13.e);
                final boolean z43 = z39;
                fY0 = w04Var.y0(f5);
                Float fValueOf = Float.valueOf(fY0);
                final boolean z44 = z38;
                zG = uu5Var.g(do7Var2) | uu5Var.d(fY0) | uu5Var.i(list);
                objT2 = uu5Var.T();
                if (zG || objT2 == jy1Var8) {
                    objT2 = new uw3(do7Var2, fY0, list, e4aVar13, e4aVar, null);
                    uu5Var.t0(objT2);
                }
                jn4.j(do7Var2, list, fValueOf, (ut5) objT2, uu5Var);
                uu5Var.i0(-324264385);
                fY1 = w04Var.y0(n7b.Y(uu5Var) + 44.0f + 0.0f + 12.0f + 0.0f);
                uu5Var.v();
                fY2 = w04Var.y0(32.0f);
                zD = uu5Var.d(fY1) | uu5Var.d(r28) | uu5Var.d(fY2);
                objT3 = uu5Var.T();
                if (!zD || objT3 == jy1Var8) {
                    f = r28;
                    objT3 = gzf.a(new zsa(do7Var2, fY1, r28, fY2, (byte) 0));
                    uu5Var.t0(objT3);
                } else {
                    f = fY0;
                }
                d5gVar = (d5g) objT3;
                if (((Number) d5gVar.getValue()).floatValue() < 0.5f) {
                    z2 = z;
                } else {
                    z2 = false;
                }
                n7b.g(0, uu5Var, z2);
                objT4 = uu5Var.T();
                if (objT4 == jy1Var8) {
                    objT4 = tl8.B(Boolean.FALSE);
                    uu5Var.t0(objT4);
                }
                e4aVar2 = (e4a) objT4;
                Boolean boolValueOf = Boolean.valueOf(z41);
                zH2 = uu5Var.h(z41) | uu5Var.g(do7Var2);
                objT5 = uu5Var.T();
                if (!zH2 || objT5 == jy1Var8) {
                    boolean z45 = z41;
                    objT5 = new dta(z45, do7Var2, e4aVar2, null, (byte) 0);
                    z3 = z45;
                    do7Var = do7Var2;
                    wl2Var = null;
                    uu5Var.t0(objT5);
                } else {
                    z3 = z41;
                    do7Var = do7Var2;
                    wl2Var = null;
                }
                jn4.h((ut5) objT5, uu5Var, boolValueOf);
                str3 = (String) ql2.M0(ftaVar.z);
                if (str3 != null || (wl2VarE = nn2.e(str3)) == null) {
                    wl2VarA = wl2Var;
                } else {
                    wl2VarA = wl2.a(rn3.G(-66403793578754048L, wl2VarE.a, 0.6f));
                }
                if (wl2VarA == null) {
                    uu5Var.i0(-324210976);
                    j = ((pl8) uu5Var.k(sl8.a)).a.H;
                    uu5Var.v();
                } else {
                    uu5Var.i0(-324216308);
                    uu5Var.v();
                    j = wl2VarA.a;
                }
                i4 = i7 & 14;
                if (i4 == 4) {
                    z4 = z;
                } else {
                    z4 = false;
                }
                objT6 = uu5Var.T();
                if (z4 || objT6 == jy1Var8) {
                    if (suiVar != null || (str4 = suiVar.d) == null) {
                        str4 = str;
                    }
                    ftaVar.getClass();
                    str4.getClass();
                    mv0VarY = yg7.y(ftaVar, str4);
                    if (mv0VarY != null) {
                        strB = gub.b(ftaVar.R, mv0VarY);
                    } else {
                        strB = null;
                    }
                    objT6 = strB;
                    uu5Var.t0(objT6);
                }
                str5 = (String) objT6;
                i5 = i7 & 112;
                if (i5 == 32) {
                    z5 = z;
                } else {
                    z5 = false;
                }
                objT7 = uu5Var.T();
                if (z5 || objT7 == jy1Var8) {
                    objT7 = tl8.B(wl2Var);
                    uu5Var.t0(objT7);
                }
                e4aVar3 = (e4a) objT7;
                if (((String) e4aVar3.getValue()) == null && str5 != null) {
                    e4aVar3.setValue(str5);
                }
                final String str8 = (String) e4aVar3.getValue();
                ea6VarQ = n86.q(uu5Var);
                eu0VarQ = pyk.q(uu5Var);
                suiVar2 = suiVar;
                sr9 sr9VarD = ttf.d(sr9Var3, 1.0f);
                final boolean z46 = z36;
                wa9 wa9VarC = tn1.c(xe8.u, false);
                int iHashCode = Long.hashCode(ayc.D(uu5Var));
                u13 u13VarB = uu5Var.B();
                sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarD);
                u03.d.getClass();
                uu5Var.m0();
                if (uu5Var.F()) {
                    uu5Var.l(ci7.l0);
                } else {
                    uu5Var.w0();
                }
                tl8.P(akd.y, uu5Var, wa9VarC);
                tl8.P(akd.x, uu5Var, u13VarB);
                tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
                tl8.K(uu5Var);
                tl8.P(akd.w, uu5Var, sr9VarF0);
                sr9 sr9VarL = n86.l(pyk.i(ttf.d(pr9Var, 1.0f), eu0VarQ), ea6VarQ, 0.0f, uu5Var);
                s1b s1bVarM = leg.M(0.0f, 0.0f, 0.0f, 100.0f, 7);
                if (i4 == 4) {
                    z6 = z;
                } else {
                    z6 = false;
                }
                if ((i8 & 112) == 32) {
                    z7 = z;
                } else {
                    z7 = false;
                }
                boolean z47 = z6 | z7;
                if ((i8 & 896) == 256) {
                    z8 = z;
                } else {
                    z8 = false;
                }
                boolean zG4 = z47 | z8 | uu5Var.g(str8) | uu5Var.f(j) | uu5Var.g(eu0VarQ);
                if ((i8 & 7168) == 2048) {
                    z9 = z;
                } else {
                    z9 = false;
                }
                boolean z48 = zG4 | z9;
                if ((i8 & 57344) == 16384) {
                    z10 = z;
                } else {
                    z10 = false;
                }
                boolean z49 = z48 | z10;
                if ((i8 & 458752) == 131072) {
                    z11 = z;
                } else {
                    z11 = false;
                }
                boolean zH4 = z49 | z11 | uu5Var.h(z42) | uu5Var.h(z3);
                if ((i11 & 14) == 4) {
                    z12 = z;
                } else {
                    z12 = false;
                }
                boolean zH5 = zH4 | z12 | uu5Var.h(z);
                if ((i8 & 3670016) == 1048576) {
                    z13 = z;
                } else {
                    z13 = false;
                }
                boolean z50 = zH5 | z13;
                if ((i8 & 29360128) == 8388608) {
                    z14 = z;
                } else {
                    z14 = false;
                }
                boolean zH6 = z50 | z14 | uu5Var.h(z34) | uu5Var.g(e4aVarB) | uu5Var.i(tj2Var);
                if ((i8 & 14) == 4) {
                    z15 = z;
                } else {
                    z15 = false;
                }
                boolean z51 = zH6 | z15;
                if (i5 == 32) {
                    z16 = z;
                } else {
                    z16 = false;
                }
                boolean z52 = z51 | z16;
                if ((i7 & 3670016) == 1048576) {
                    z17 = z;
                } else {
                    z17 = false;
                }
                boolean z53 = z52 | z17;
                if ((i7 & 29360128) == 8388608) {
                    z18 = z;
                } else {
                    z18 = false;
                }
                boolean z54 = z53 | z18;
                if ((i7 & 234881024) == 67108864) {
                    z19 = z;
                } else {
                    z19 = false;
                }
                boolean zH7 = z54 | z19 | uu5Var.h(z35) | uu5Var.g(e4aVar10) | uu5Var.h(z46) | uu5Var.g(e4aVar11) | uu5Var.h(z37) | uu5Var.h(z44);
                i6 = i8 & 1879048192;
                if (i6 == 536870912) {
                    z20 = z;
                } else {
                    z20 = false;
                }
                boolean z55 = zH7 | z20;
                if ((i11 & 458752) == 131072) {
                    z21 = z;
                } else {
                    z21 = false;
                }
                boolean zH8 = z55 | z21 | uu5Var.h(z43);
                if ((i11 & 112) == 32) {
                    z22 = z;
                } else {
                    z22 = false;
                }
                boolean z56 = zH8 | z22;
                final boolean z57 = z;
                if ((i11 & 896) == 256) {
                    z23 = z;
                } else {
                    z23 = false;
                }
                boolean z58 = z56 | z23;
                if ((i11 & 7168) == 2048) {
                    z24 = z;
                } else {
                    z24 = false;
                }
                boolean z59 = z58 | z24;
                if ((i7 & 1879048192) == 536870912) {
                    z25 = z;
                } else {
                    z25 = false;
                }
                boolean z60 = z59 | z25;
                final boolean z61 = z40;
                boolean zH9 = z60 | uu5Var.h(z61);
                if ((i11 & 57344) == 16384) {
                    z26 = z;
                } else {
                    z26 = false;
                }
                z27 = zH9 | z26;
                objT8 = uu5Var.T();
                if (z27) {
                    jy1Var = jy1Var8;
                } else {
                    jy1Var = jy1Var8;
                    if (objT8 == jy1Var) {
                        uu5Var2 = uu5Var;
                        jy1Var2 = jy1Var;
                        eu0Var = eu0VarQ;
                        e4aVar4 = e4aVar9;
                        f2 = 0.0f;
                    }
                    gt5 gt5Var7 = (gt5) objT8;
                    final do7 do7Var3 = do7Var;
                    gk7.b(sr9VarL, do7Var3, s1bVarM, null, null, null, false, null, null, gt5Var7, uu5Var2, 384, 0, 1016);
                    uu5Var3 = uu5Var2;
                    if (zBooleanValue || ((Number) d5gVar.getValue()).floatValue() <= f2) {
                        ea6Var = ea6VarQ;
                        uu5Var3.i0(-117038401);
                        uu5Var3.v();
                    } else {
                        uu5Var3.i0(-117162370);
                        ea6Var = ea6VarQ;
                        m26.a(ea6Var, do7Var3, h8e.k(ttf.h(ttf.f(pr9Var, 1.0f), f5), ((Number) d5gVar.getValue()).floatValue()), uu5Var3, 0);
                        uu5Var3.v();
                    }
                    final e4a e4aVar14 = e4aVar;
                    final float f6 = f;
                    m26.h(ea6Var, false, ul8.N(-862212828, new ut5() { // from class: cta
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            String str9;
                            long jC;
                            boolean z62;
                            uu5 uu5Var5 = (uu5) obj;
                            int iIntValue = ((Integer) obj2).intValue();
                            if (uu5Var5.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                                fta ftaVar3 = ftaVar;
                                sui suiVar6 = ftaVar3.j;
                                if (suiVar6 == null || (str9 = suiVar6.b) == null) {
                                    str9 = "User";
                                }
                                String str10 = suiVar6 != null ? suiVar6.c : null;
                                boolean z63 = ftaVar3.M;
                                rl5 rl5Var = ftaVar3.A;
                                boolean z64 = ftaVar3.E;
                                boolean z65 = zBooleanValue;
                                d5g d5gVar2 = d5gVar;
                                long jC2 = 0;
                                if (z65) {
                                    uu5Var5.i0(342180239);
                                    uu5Var5.r(false);
                                    jC = 0;
                                } else {
                                    uu5Var5.i0(342181978);
                                    jC = wl2.c(((Number) d5gVar2.getValue()).floatValue(), ((pl8) uu5Var5.k(sl8.a)).a.n);
                                    uu5Var5.r(false);
                                }
                                float fFloatValue = ((Number) d5gVar2.getValue()).floatValue();
                                Object objT27 = uu5Var5.T();
                                jy1 jy1Var9 = a13.a;
                                if (objT27 == jy1Var9) {
                                    objT27 = new my9(e4aVar7, (byte) 11);
                                    uu5Var5.t0(objT27);
                                }
                                fcb.f(str9, str10, et5Var, et5Var2, null, rl5Var, et5Var5, et5Var6, z64, jC, fFloatValue, (et5) objT27, z63, et5Var4, uu5Var5, 0);
                                if (((Number) d5gVar2.getValue()).floatValue() > 0.0f) {
                                    uu5Var5.i0(2017937771);
                                    e4a e4aVar15 = e4aVar14;
                                    cyb cybVar2 = (cyb) e4aVar15.getValue();
                                    hc3 hc3Var2 = hc3Var;
                                    boolean zI2 = uu5Var5.i(hc3Var2);
                                    List list3 = list2;
                                    boolean zI3 = zI2 | uu5Var5.i(list3);
                                    List list4 = list;
                                    boolean zI4 = zI3 | uu5Var5.i(list4);
                                    do7 do7Var4 = do7Var3;
                                    boolean zG5 = zI4 | uu5Var5.g(do7Var4);
                                    float f7 = f6;
                                    boolean zD2 = zG5 | uu5Var5.d(f7);
                                    Object objT28 = uu5Var5.T();
                                    if (zD2 || objT28 == jy1Var9) {
                                        vsa vsaVar = new vsa(hc3Var2, e4aVar15, e4aVar13, list3, list4, do7Var4, f7, (byte) 0);
                                        uu5Var5.t0(vsaVar);
                                        objT28 = vsaVar;
                                    }
                                    gt5 gt5Var8 = (gt5) objT28;
                                    sr9 sr9VarK = h8e.k(leg.J0(ttf.f(pr9.q, 1.0f), 0.0f, fD, 0.0f, 0.0f, 13), ((Number) d5gVar2.getValue()).floatValue());
                                    if (z65) {
                                        uu5Var5.i0(2018368733);
                                        z62 = false;
                                    } else {
                                        z62 = false;
                                        uu5Var5.i0(2018440343);
                                        jC2 = wl2.c(0.9f, ((pl8) uu5Var5.k(sl8.a)).a.n);
                                    }
                                    uu5Var5.r(z62);
                                    lyb.n(list4, cybVar2, gt5Var8, sr9VarK, null, jC2, uu5Var5, 0, 16);
                                    uu5Var5.r(z62);
                                } else {
                                    uu5Var5.i0(2018571070);
                                    uu5Var5.r(false);
                                }
                            } else {
                                uu5Var5.b0();
                            }
                            return woi.a;
                        }
                    }, uu5Var), uu5Var, 384, 2);
                    if (suiVar2 != null) {
                        str6 = suiVar2.c;
                    } else {
                        str6 = wl2Var;
                    }
                    pyk.d(eu0Var, str6, null, ev6.d, null, uu5Var, 24960);
                    uu5Var4 = uu5Var;
                    uu5Var4.u();
                    l1iVar = (l1i) e4aVar8.getValue();
                    if (l1iVar == null) {
                        uu5Var4.i0(-1438021078);
                        uu5Var4.v();
                        suiVar3 = suiVar2;
                        e4aVar5 = e4aVar7;
                        fj3Var4 = fj3Var3;
                        qncVar5 = qncVar3;
                        jy1Var4 = jy1Var2;
                    } else {
                        uu5Var4.i0(-1438021077);
                        zG2 = uu5Var4.g(l1iVar);
                        objT9 = uu5Var4.T();
                        if (zG2) {
                            jy1Var3 = jy1Var2;
                        } else {
                            jy1Var3 = jy1Var2;
                            if (objT9 == jy1Var3) {
                                objF = objT9;
                                qncVar4 = qncVar3;
                            }
                            snc sncVar = (snc) objF;
                            objT10 = uu5Var4.T();
                            if (objT10 == jy1Var3) {
                                objT10 = new my9(e4aVar8, (byte) 12);
                                uu5Var4.t0(objT10);
                            }
                            jy1Var4 = jy1Var3;
                            e4aVar5 = e4aVar7;
                            suiVar3 = suiVar2;
                            fj3Var4 = fj3Var3;
                            qncVar5 = qncVar4;
                            roc.a(sncVar, qncVar5, (et5) objT10, null, null, null, fj3Var4, null, null, null, null, null, null, uu5Var, 384, 0, 8120);
                            uu5Var4 = uu5Var;
                            uu5Var4.v();
                        }
                        qncVar4 = qncVar3;
                        objF = qncVar4.f(l1iVar);
                        uu5Var4.t0(objF);
                        snc sncVar2 = (snc) objF;
                        objT10 = uu5Var4.T();
                        if (objT10 == jy1Var3) {
                            objT10 = new my9(e4aVar8, (byte) 12);
                            uu5Var4.t0(objT10);
                        }
                        jy1Var4 = jy1Var3;
                        e4aVar5 = e4aVar7;
                        suiVar3 = suiVar2;
                        fj3Var4 = fj3Var3;
                        qncVar5 = qncVar4;
                        roc.a(sncVar2, qncVar5, (et5) objT10, null, null, null, fj3Var4, null, null, null, null, null, null, uu5Var, 384, 0, 8120);
                        uu5Var4 = uu5Var;
                        uu5Var4.v();
                    }
                    haiVar = (hai) e4aVar4.getValue();
                    if (haiVar == null) {
                        uu5Var4.i0(-1437700817);
                        uu5Var4.v();
                        jy1Var6 = jy1Var4;
                    } else {
                        uu5Var4.i0(-1437700816);
                        zG3 = uu5Var4.g(haiVar);
                        objT11 = uu5Var4.T();
                        if (zG3) {
                            jy1Var5 = jy1Var4;
                        } else {
                            jy1Var5 = jy1Var4;
                            if (objT11 == jy1Var5) {
                            }
                            snc sncVar3 = (snc) objT11;
                            objT12 = uu5Var4.T();
                            if (objT12 == jy1Var5) {
                                objT12 = new my9(e4aVar4, (byte) 13);
                                uu5Var4.t0(objT12);
                            }
                            jy1Var6 = jy1Var5;
                            roc.a(sncVar3, qncVar5, (et5) objT12, null, null, null, fj3Var4, null, null, null, null, null, null, uu5Var, 384, 0, 8120);
                            uu5Var4 = uu5Var;
                            uu5Var4.v();
                        }
                        objT11 = qncVar5.g(haiVar);
                        uu5Var4.t0(objT11);
                        snc sncVar4 = (snc) objT11;
                        objT12 = uu5Var4.T();
                        if (objT12 == jy1Var5) {
                            objT12 = new my9(e4aVar4, (byte) 13);
                            uu5Var4.t0(objT12);
                        }
                        jy1Var6 = jy1Var5;
                        roc.a(sncVar4, qncVar5, (et5) objT12, null, null, null, fj3Var4, null, null, null, null, null, null, uu5Var, 384, 0, 8120);
                        uu5Var4 = uu5Var;
                        uu5Var4.v();
                    }
                    tl8.b(fj3Var4, uu5Var4, 0);
                    boolean zBooleanValue2 = ((Boolean) e4aVar5.getValue()).booleanValue();
                    suiVar4 = suiVar3;
                    if (suiVar4 != null || (str7 = suiVar4.b) == null) {
                        str7 = "User";
                    }
                    String strE0 = ual.e0(R.string.block_title, new Object[]{str7}, uu5Var4);
                    String strD0 = ual.d0(R.string.block_body, uu5Var4);
                    String strD1 = ual.d0(R.string.block_confirm, uu5Var4);
                    if ((i7 & 57344) == 16384) {
                        z28 = z;
                    } else {
                        z28 = false;
                    }
                    objT13 = uu5Var4.T();
                    jy1Var7 = jy1Var6;
                    if (!z28 || objT13 == jy1Var7) {
                        et5Var15 = et5Var3;
                        e4aVar6 = e4aVar5;
                        objT13 = new pa0(et5Var15, e4aVar6, (byte) 20);
                        uu5Var4.t0(objT13);
                    } else {
                        et5Var15 = et5Var3;
                        e4aVar6 = e4aVar5;
                    }
                    et5 et5Var16 = (et5) objT13;
                    objT14 = uu5Var4.T();
                    if (objT14 == jy1Var7) {
                        objT14 = new my9(e4aVar6, (byte) 14);
                        uu5Var4.t0(objT14);
                    }
                    cz1.v(zBooleanValue2, false, strE0, strD0, et5Var16, (et5) objT14, null, strD1, uu5Var, 196656, 64);
                    ftaVar2 = ftaVar;
                    ltcVar = ftaVar2.G;
                    if (ltcVar == null) {
                        uu5Var.i0(-1436819425);
                        uu5Var.v();
                        str2 = str;
                        gt5Var6 = gt5Var2;
                    } else {
                        uu5Var.i0(-1436819424);
                        if ((r5 & 234881024) == 67108864) {
                            z29 = z;
                        } else {
                            z29 = false;
                        }
                        if (i6 == 536870912) {
                            z30 = z;
                        } else {
                            z30 = false;
                        }
                        boolean z62 = z29 | z30;
                        if (i5 != 32) {
                            z = false;
                        }
                        z31 = z62 | z;
                        objT15 = uu5Var.T();
                        if (!z31 || objT15 == jy1Var7) {
                            str2 = str;
                            gt5Var6 = gt5Var2;
                            objT15 = new lp2(et5Var11, gt5Var6, str2);
                            uu5Var.t0(objT15);
                        } else {
                            str2 = str;
                            gt5Var6 = gt5Var2;
                        }
                        vbb.B(ltcVar, et5Var11, (ut5) objT15, null, uu5Var, (i8 >> 21) & 112);
                        uu5Var.v();
                    }
                    fj3Var2 = fj3Var4;
                    sr9Var2 = sr9Var3;
                    qncVar2 = qncVar5;
                }
                final boolean z63 = z3;
                jy1Var2 = jy1Var;
                final boolean z64 = z42;
                final boolean z65 = z35;
                f2 = 0.0f;
                final long j2 = j;
                final boolean z66 = z37;
                e4aVar4 = e4aVar9;
                gt5 gt5Var8 = new gt5() { // from class: ata
                    @Override // defpackage.gt5
                    public final Object j(Object obj) {
                        int i12;
                        e4a e4aVar15;
                        e4a e4aVar16;
                        e4a e4aVar17;
                        gt5 gt5Var9;
                        gt5 gt5Var10;
                        String str9;
                        mn7 mn7Var = (mn7) obj;
                        mn7Var.getClass();
                        final fta ftaVar3 = ftaVar;
                        final String str10 = str8;
                        final long j3 = j2;
                        final eu0 eu0Var2 = eu0VarQ;
                        final et5 et5Var17 = et5Var5;
                        final et5 et5Var18 = et5Var6;
                        final et5 et5Var19 = et5Var7;
                        final et5 et5Var20 = et5Var8;
                        final et5 et5Var21 = et5Var9;
                        final boolean z67 = z64;
                        vt5 vt5Var2 = new vt5() { // from class: ssa
                            @Override // defpackage.vt5
                            public final Object g(Object obj2, Object obj3, Object obj4) {
                                uu5 uu5Var5 = (uu5) obj3;
                                int iIntValue = ((Integer) obj4).intValue();
                                ((rl7) obj2).getClass();
                                if (uu5Var5.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    fta ftaVar4 = ftaVar3;
                                    sui suiVar6 = ftaVar4.j;
                                    cz2 cz2VarN = null;
                                    String str11 = suiVar6 != null ? suiVar6.c : null;
                                    if (ftaVar4.E) {
                                        uu5Var5.i0(-1960401440);
                                        cz2VarN = ul8.N(1582148676, new nd9((Object) ftaVar4, (Object) et5Var17, (Object) et5Var18, (byte) 15), uu5Var5);
                                        uu5Var5.r(false);
                                    } else {
                                        uu5Var5.i0(-1960063292);
                                        uu5Var5.r(false);
                                    }
                                    String str12 = str11;
                                    n7b.r(str10, j3, str12, null, false, null, cz2VarN, null, null, eu0Var2, null, false, ul8.N(1765086265, new wg2((Object) ftaVar4, (Object) et5Var19, (Object) et5Var20, (Object) et5Var21, z67, (byte) 5), uu5Var5), uu5Var5, 27648, 384, 3488);
                                } else {
                                    uu5Var5.b0();
                                }
                                return woi.a;
                            }
                        };
                        fta ftaVar4 = ftaVar3;
                        int i13 = 2;
                        mn7.t0(mn7Var, "hero", new cz2(587859274, true, vt5Var2), 2);
                        if (z63) {
                            mn7.t0(mn7Var, "active_checkin", new cz2(-981672283, true, new k08((Object) ftaVar4, (Object) et5Var12, (byte) 12)), 2);
                        }
                        if (z57) {
                            mn7.t0(mn7Var, "stats", new cz2(525349660, true, new qa0((Object) ftaVar4, et5Var10, gt5Var, (byte) 16)), 2);
                        }
                        boolean z68 = ftaVar4.O;
                        List list3 = ftaVar4.w;
                        boolean z69 = ftaVar4.e;
                        mx6 mx6Var = ftaVar4.J;
                        tj2 tj2Var2 = tj2Var;
                        ut5 ut5Var4 = ut5Var3;
                        String str11 = str;
                        e4a e4aVar18 = e4aVarB;
                        ut5 ut5Var5 = ut5Var;
                        ut5 ut5Var6 = ut5Var2;
                        wt5 wt5Var2 = wt5Var;
                        if (z68 && z34) {
                            i13 = 2;
                            mn7.t0(mn7Var, "history", new cz2(321105693, true, new f93(tj2Var2, ftaVar4, ut5Var4, str11, e4aVar18, ut5Var5, ut5Var6, wt5Var2)), 2);
                        }
                        boolean z70 = z65;
                        e4a e4aVar19 = e4aVar4;
                        e4a e4aVar20 = e4aVar8;
                        if (z70) {
                            e4aVar15 = e4aVar19;
                            tsa tsaVar = new tsa(ftaVar4, e4aVar10, tj2Var2, ut5Var4, str11, ut5Var5, ut5Var6, e4aVar18, e4aVar15, e4aVar20, (byte) 0);
                            ftaVar4 = ftaVar4;
                            tj2Var2 = tj2Var2;
                            ut5Var4 = ut5Var4;
                            str11 = str11;
                            e4aVar18 = e4aVar18;
                            i12 = 2;
                            mn7.t0(mn7Var, "watched", new cz2(116861726, true, tsaVar), 2);
                        } else {
                            i12 = i13;
                            e4aVar15 = e4aVar19;
                        }
                        if (z46) {
                            e4a e4aVar21 = e4aVar18;
                            String str12 = str11;
                            ut5 ut5Var7 = ut5Var4;
                            tj2 tj2Var3 = tj2Var2;
                            fta ftaVar5 = ftaVar4;
                            tsa tsaVar2 = new tsa(ftaVar5, e4aVar11, tj2Var3, ut5Var7, str12, ut5Var5, ut5Var6, e4aVar21, e4aVar15, e4aVar20, (byte) 1);
                            ftaVar4 = ftaVar5;
                            tj2Var2 = tj2Var3;
                            ut5Var4 = ut5Var7;
                            str11 = str12;
                            e4aVar18 = e4aVar21;
                            i12 = 2;
                            mn7.t0(mn7Var, "watchlist", new cz2(-87382241, true, tsaVar2), 2);
                        }
                        if (z66) {
                            e4a e4aVar22 = e4aVar15;
                            usa usaVar = new usa(tj2Var2, ftaVar4, ut5Var4, str11, e4aVar18, ut5Var5, ut5Var6, e4aVar22, e4aVar20);
                            e4aVar17 = e4aVar22;
                            e4aVar16 = e4aVar20;
                            mn7.t0(mn7Var, "collection", new cz2(-291626208, true, usaVar), i12);
                        } else {
                            e4aVar16 = e4aVar20;
                            e4aVar17 = e4aVar15;
                        }
                        boolean z71 = z44;
                        gt5 gt5Var11 = gt5Var5;
                        if (z71) {
                            gt5Var9 = gt5Var11;
                            mn7.t0(mn7Var, "ratings", new cz2(-495870175, true, new usa(tj2Var2, ftaVar4, gt5Var2, str11, e4aVar18, ut5Var5, ut5Var6, gt5Var11, wt5Var2)), i12);
                        } else {
                            gt5Var9 = gt5Var11;
                        }
                        if (z43) {
                            mn7.t0(mn7Var, "favourites", new cz2(-700114142, true, new tsa(tj2Var2, ftaVar4, gt5Var3, str11, e4aVar18, et5Var13, ut5Var5, ut5Var6, e4aVar17, e4aVar16)), i12);
                        }
                        if (!ftaVar4.L || mx6Var.isEmpty()) {
                            gt5Var10 = gt5Var9;
                        } else {
                            tj2 tj2Var4 = tj2Var2;
                            fta ftaVar6 = ftaVar4;
                            e4a e4aVar23 = e4aVar18;
                            gt5 gt5Var12 = gt5Var9;
                            tg0 tg0Var = new tg0((byte) 10, e4aVar23, (Object) tj2Var4, (Object) et5Var14, (Object) gt5Var12, (Object) ftaVar6);
                            tj2Var2 = tj2Var4;
                            gt5Var10 = gt5Var12;
                            e4aVar18 = e4aVar23;
                            ftaVar4 = ftaVar6;
                            mn7.t0(mn7Var, "comments", new cz2(-904358109, true, tg0Var), i12);
                        }
                        if (z69 == 0 && list3.isEmpty()) {
                            str9 = str11;
                        } else {
                            str9 = str11;
                            mn7.t0(mn7Var, "lists", new cz2(-1108602076, true, new mi9((Object) tj2Var2, (Object) ftaVar4, (Object) ut5Var4, (Object) str9, (Object) e4aVar18, (Object) vt5Var, (byte) 1)), i12);
                        }
                        if (z61) {
                            mn7.t0(mn7Var, "liked_lists", new cz2(926111368, true, new tg0(tj2Var2, ftaVar4, gt5Var10, str9, e4aVar18)), i12);
                        }
                        if (!ftaVar4.Q.isEmpty() || !ftaVar4.S.isEmpty()) {
                            mn7.t0(mn7Var, "hidden_sections", new cz2(721867401, true, new k08((Object) ftaVar4, (Object) gt5Var4, (byte) 11)), i12);
                        }
                        boolean z72 = false;
                        boolean z73 = ftaVar4.b || ftaVar4.g || ftaVar4.d || ftaVar4.c || ftaVar4.f || ftaVar4.q || z69 || ftaVar4.K || ftaVar4.h || ftaVar4.i;
                        boolean z74 = ftaVar4.u.isEmpty() && ftaVar4.m.isEmpty() && ftaVar4.n.isEmpty() && ftaVar4.o.isEmpty() && ftaVar4.p.isEmpty() && list3.isEmpty() && ((k0) mx6Var).isEmpty() && ftaVar4.s.isEmpty() && ftaVar4.x.isEmpty();
                        h3j h3jVar = ftaVar4.k;
                        if (h3jVar.d == 0 && h3jVar.f == 0 && h3jVar.g == 0) {
                            z72 = true;
                        }
                        if (!z73 && z74 && z72) {
                            mn7.t0(mn7Var, null, new cz2(517623434, true, new t6((Object) ftaVar4, (byte) 24)), 3);
                        }
                        return woi.a;
                    }
                };
                uu5Var2 = uu5Var;
                eu0Var = eu0VarQ;
                uu5Var2.t0(gt5Var8);
                objT8 = gt5Var8;
                gt5 gt5Var9 = (gt5) objT8;
                final do7 do7Var4 = do7Var;
                gk7.b(sr9VarL, do7Var4, s1bVarM, null, null, null, false, null, null, gt5Var9, uu5Var2, 384, 0, 1016);
                uu5Var3 = uu5Var2;
                if (zBooleanValue) {
                    ea6Var = ea6VarQ;
                    uu5Var3.i0(-117038401);
                    uu5Var3.v();
                } else {
                    ea6Var = ea6VarQ;
                    uu5Var3.i0(-117038401);
                    uu5Var3.v();
                }
                final e4a e4aVar15 = e4aVar;
                final float f7 = f;
                m26.h(ea6Var, false, ul8.N(-862212828, new ut5() { // from class: cta
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        String str9;
                        long jC;
                        boolean z67;
                        uu5 uu5Var5 = (uu5) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        if (uu5Var5.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                            fta ftaVar3 = ftaVar;
                            sui suiVar6 = ftaVar3.j;
                            if (suiVar6 == null || (str9 = suiVar6.b) == null) {
                                str9 = "User";
                            }
                            String str10 = suiVar6 != null ? suiVar6.c : null;
                            boolean z68 = ftaVar3.M;
                            rl5 rl5Var = ftaVar3.A;
                            boolean z69 = ftaVar3.E;
                            boolean z610 = zBooleanValue;
                            d5g d5gVar2 = d5gVar;
                            long jC2 = 0;
                            if (z610) {
                                uu5Var5.i0(342180239);
                                uu5Var5.r(false);
                                jC = 0;
                            } else {
                                uu5Var5.i0(342181978);
                                jC = wl2.c(((Number) d5gVar2.getValue()).floatValue(), ((pl8) uu5Var5.k(sl8.a)).a.n);
                                uu5Var5.r(false);
                            }
                            float fFloatValue = ((Number) d5gVar2.getValue()).floatValue();
                            Object objT27 = uu5Var5.T();
                            jy1 jy1Var9 = a13.a;
                            if (objT27 == jy1Var9) {
                                objT27 = new my9(e4aVar7, (byte) 11);
                                uu5Var5.t0(objT27);
                            }
                            fcb.f(str9, str10, et5Var, et5Var2, null, rl5Var, et5Var5, et5Var6, z69, jC, fFloatValue, (et5) objT27, z68, et5Var4, uu5Var5, 0);
                            if (((Number) d5gVar2.getValue()).floatValue() > 0.0f) {
                                uu5Var5.i0(2017937771);
                                e4a e4aVar16 = e4aVar15;
                                cyb cybVar2 = (cyb) e4aVar16.getValue();
                                hc3 hc3Var2 = hc3Var;
                                boolean zI2 = uu5Var5.i(hc3Var2);
                                List list3 = list2;
                                boolean zI3 = zI2 | uu5Var5.i(list3);
                                List list4 = list;
                                boolean zI4 = zI3 | uu5Var5.i(list4);
                                do7 do7Var5 = do7Var4;
                                boolean zG5 = zI4 | uu5Var5.g(do7Var5);
                                float f8 = f7;
                                boolean zD2 = zG5 | uu5Var5.d(f8);
                                Object objT28 = uu5Var5.T();
                                if (zD2 || objT28 == jy1Var9) {
                                    vsa vsaVar = new vsa(hc3Var2, e4aVar16, e4aVar13, list3, list4, do7Var5, f8, (byte) 0);
                                    uu5Var5.t0(vsaVar);
                                    objT28 = vsaVar;
                                }
                                gt5 gt5Var10 = (gt5) objT28;
                                sr9 sr9VarK = h8e.k(leg.J0(ttf.f(pr9.q, 1.0f), 0.0f, fD, 0.0f, 0.0f, 13), ((Number) d5gVar2.getValue()).floatValue());
                                if (z610) {
                                    uu5Var5.i0(2018368733);
                                    z67 = false;
                                } else {
                                    z67 = false;
                                    uu5Var5.i0(2018440343);
                                    jC2 = wl2.c(0.9f, ((pl8) uu5Var5.k(sl8.a)).a.n);
                                }
                                uu5Var5.r(z67);
                                lyb.n(list4, cybVar2, gt5Var10, sr9VarK, null, jC2, uu5Var5, 0, 16);
                                uu5Var5.r(z67);
                            } else {
                                uu5Var5.i0(2018571070);
                                uu5Var5.r(false);
                            }
                        } else {
                            uu5Var5.b0();
                        }
                        return woi.a;
                    }
                }, uu5Var), uu5Var, 384, 2);
                if (suiVar2 != null) {
                    str6 = suiVar2.c;
                } else {
                    str6 = wl2Var;
                }
                pyk.d(eu0Var, str6, null, ev6.d, null, uu5Var, 24960);
                uu5Var4 = uu5Var;
                uu5Var4.u();
                l1iVar = (l1i) e4aVar8.getValue();
                if (l1iVar == null) {
                    uu5Var4.i0(-1438021078);
                    uu5Var4.v();
                    suiVar3 = suiVar2;
                    e4aVar5 = e4aVar7;
                    fj3Var4 = fj3Var3;
                    qncVar5 = qncVar3;
                    jy1Var4 = jy1Var2;
                } else {
                    uu5Var4.i0(-1438021077);
                    zG2 = uu5Var4.g(l1iVar);
                    objT9 = uu5Var4.T();
                    if (zG2) {
                        jy1Var3 = jy1Var2;
                        if (objT9 == jy1Var3) {
                            objF = objT9;
                            qncVar4 = qncVar3;
                        }
                        snc sncVar5 = (snc) objF;
                        objT10 = uu5Var4.T();
                        if (objT10 == jy1Var3) {
                            objT10 = new my9(e4aVar8, (byte) 12);
                            uu5Var4.t0(objT10);
                        }
                        jy1Var4 = jy1Var3;
                        e4aVar5 = e4aVar7;
                        suiVar3 = suiVar2;
                        fj3Var4 = fj3Var3;
                        qncVar5 = qncVar4;
                        roc.a(sncVar5, qncVar5, (et5) objT10, null, null, null, fj3Var4, null, null, null, null, null, null, uu5Var, 384, 0, 8120);
                        uu5Var4 = uu5Var;
                        uu5Var4.v();
                    } else {
                        jy1Var3 = jy1Var2;
                    }
                    qncVar4 = qncVar3;
                    objF = qncVar4.f(l1iVar);
                    uu5Var4.t0(objF);
                    snc sncVar6 = (snc) objF;
                    objT10 = uu5Var4.T();
                    if (objT10 == jy1Var3) {
                        objT10 = new my9(e4aVar8, (byte) 12);
                        uu5Var4.t0(objT10);
                    }
                    jy1Var4 = jy1Var3;
                    e4aVar5 = e4aVar7;
                    suiVar3 = suiVar2;
                    fj3Var4 = fj3Var3;
                    qncVar5 = qncVar4;
                    roc.a(sncVar6, qncVar5, (et5) objT10, null, null, null, fj3Var4, null, null, null, null, null, null, uu5Var, 384, 0, 8120);
                    uu5Var4 = uu5Var;
                    uu5Var4.v();
                }
                haiVar = (hai) e4aVar4.getValue();
                if (haiVar == null) {
                    uu5Var4.i0(-1437700817);
                    uu5Var4.v();
                    jy1Var6 = jy1Var4;
                } else {
                    uu5Var4.i0(-1437700816);
                    zG3 = uu5Var4.g(haiVar);
                    objT11 = uu5Var4.T();
                    if (zG3) {
                        jy1Var5 = jy1Var4;
                        if (objT11 == jy1Var5) {
                        }
                        snc sncVar7 = (snc) objT11;
                        objT12 = uu5Var4.T();
                        if (objT12 == jy1Var5) {
                            objT12 = new my9(e4aVar4, (byte) 13);
                            uu5Var4.t0(objT12);
                        }
                        jy1Var6 = jy1Var5;
                        roc.a(sncVar7, qncVar5, (et5) objT12, null, null, null, fj3Var4, null, null, null, null, null, null, uu5Var, 384, 0, 8120);
                        uu5Var4 = uu5Var;
                        uu5Var4.v();
                    } else {
                        jy1Var5 = jy1Var4;
                    }
                    objT11 = qncVar5.g(haiVar);
                    uu5Var4.t0(objT11);
                    snc sncVar8 = (snc) objT11;
                    objT12 = uu5Var4.T();
                    if (objT12 == jy1Var5) {
                        objT12 = new my9(e4aVar4, (byte) 13);
                        uu5Var4.t0(objT12);
                    }
                    jy1Var6 = jy1Var5;
                    roc.a(sncVar8, qncVar5, (et5) objT12, null, null, null, fj3Var4, null, null, null, null, null, null, uu5Var, 384, 0, 8120);
                    uu5Var4 = uu5Var;
                    uu5Var4.v();
                }
                tl8.b(fj3Var4, uu5Var4, 0);
                boolean zBooleanValue3 = ((Boolean) e4aVar5.getValue()).booleanValue();
                suiVar4 = suiVar3;
                if (suiVar4 != null) {
                    str7 = "User";
                } else {
                    str7 = "User";
                }
                String strE1 = ual.e0(R.string.block_title, new Object[]{str7}, uu5Var4);
                String strD2 = ual.d0(R.string.block_body, uu5Var4);
                String strD3 = ual.d0(R.string.block_confirm, uu5Var4);
                if ((i7 & 57344) == 16384) {
                    z28 = z;
                } else {
                    z28 = false;
                }
                objT13 = uu5Var4.T();
                jy1Var7 = jy1Var6;
                if (z28) {
                    et5Var15 = et5Var3;
                    e4aVar6 = e4aVar5;
                    objT13 = new pa0(et5Var15, e4aVar6, (byte) 20);
                    uu5Var4.t0(objT13);
                } else {
                    et5Var15 = et5Var3;
                    e4aVar6 = e4aVar5;
                    objT13 = new pa0(et5Var15, e4aVar6, (byte) 20);
                    uu5Var4.t0(objT13);
                }
                et5 et5Var17 = (et5) objT13;
                objT14 = uu5Var4.T();
                if (objT14 == jy1Var7) {
                    objT14 = new my9(e4aVar6, (byte) 14);
                    uu5Var4.t0(objT14);
                }
                cz1.v(zBooleanValue3, false, strE1, strD2, et5Var17, (et5) objT14, null, strD3, uu5Var, 196656, 64);
                ftaVar2 = ftaVar;
                ltcVar = ftaVar2.G;
                if (ltcVar == null) {
                    uu5Var.i0(-1436819425);
                    uu5Var.v();
                    str2 = str;
                    gt5Var6 = gt5Var2;
                } else {
                    uu5Var.i0(-1436819424);
                    if ((r5 & 234881024) == 67108864) {
                        z29 = z;
                    } else {
                        z29 = false;
                    }
                    if (i6 == 536870912) {
                        z30 = z;
                    } else {
                        z30 = false;
                    }
                    boolean z67 = z29 | z30;
                    if (i5 != 32) {
                        z = false;
                    }
                    z31 = z67 | z;
                    objT15 = uu5Var.T();
                    if (z31) {
                        str2 = str;
                        gt5Var6 = gt5Var2;
                        objT15 = new lp2(et5Var11, gt5Var6, str2);
                        uu5Var.t0(objT15);
                    } else {
                        str2 = str;
                        gt5Var6 = gt5Var2;
                        objT15 = new lp2(et5Var11, gt5Var6, str2);
                        uu5Var.t0(objT15);
                    }
                    vbb.B(ltcVar, et5Var11, (ut5) objT15, null, uu5Var, (i8 >> 21) & 112);
                    uu5Var.v();
                }
                fj3Var2 = fj3Var4;
                sr9Var2 = sr9Var3;
                qncVar2 = qncVar5;
            } else {
                e4aVar = e4aVar12;
                suiVar = suiVar5;
                z = true;
            }
            if (z33) {
            }
            zH = uu5Var.h(z41) | uu5Var.h(z);
            float f8 = f3;
            objT = uu5Var.T();
            if (zH) {
                pw7VarW = bn1.w();
                pw7VarW.add("hero");
                if (z41) {
                    pw7VarW.add("active_checkin");
                }
                if (z) {
                    pw7VarW.add(q7b.d);
                }
                objT = bn1.n(pw7VarW);
                uu5Var.t0(objT);
            } else {
                pw7VarW = bn1.w();
                pw7VarW.add("hero");
                if (z41) {
                    pw7VarW.add("active_checkin");
                }
                if (z) {
                    pw7VarW.add(q7b.d);
                }
                objT = bn1.n(pw7VarW);
                uu5Var.t0(objT);
            }
            final List list3 = (List) objT;
            zBooleanValue = ((Boolean) uu5Var.k(n86.a)).booleanValue();
            float f9 = fD + f8 + 0.0f;
            w04 w04Var2 = (w04) uu5Var.k(x13.e);
            final boolean z410 = z39;
            fY0 = w04Var2.y0(f9);
            Float fValueOf2 = Float.valueOf(fY0);
            final boolean z411 = z38;
            zG = uu5Var.g(do7Var2) | uu5Var.d(fY0) | uu5Var.i(list);
            objT2 = uu5Var.T();
            if (zG) {
                objT2 = new uw3(do7Var2, fY0, list, e4aVar13, e4aVar, null);
                uu5Var.t0(objT2);
            } else {
                objT2 = new uw3(do7Var2, fY0, list, e4aVar13, e4aVar, null);
                uu5Var.t0(objT2);
            }
            jn4.j(do7Var2, list, fValueOf2, (ut5) objT2, uu5Var);
            uu5Var.i0(-324264385);
            fY1 = w04Var2.y0(n7b.Y(uu5Var) + 44.0f + 0.0f + 12.0f + 0.0f);
            uu5Var.v();
            fY2 = w04Var2.y0(32.0f);
            zD = uu5Var.d(fY1) | uu5Var.d(r28) | uu5Var.d(fY2);
            objT3 = uu5Var.T();
            if (zD) {
                f = r28;
                objT3 = gzf.a(new zsa(do7Var2, fY1, r28, fY2, (byte) 0));
                uu5Var.t0(objT3);
            } else {
                f = r28;
                objT3 = gzf.a(new zsa(do7Var2, fY1, r28, fY2, (byte) 0));
                uu5Var.t0(objT3);
            }
            d5gVar = (d5g) objT3;
            if (((Number) d5gVar.getValue()).floatValue() < 0.5f) {
                z2 = z;
            } else {
                z2 = false;
            }
            n7b.g(0, uu5Var, z2);
            objT4 = uu5Var.T();
            if (objT4 == jy1Var8) {
                objT4 = tl8.B(Boolean.FALSE);
                uu5Var.t0(objT4);
            }
            e4aVar2 = (e4a) objT4;
            Boolean boolValueOf2 = Boolean.valueOf(z41);
            zH2 = uu5Var.h(z41) | uu5Var.g(do7Var2);
            objT5 = uu5Var.T();
            if (zH2) {
                boolean z412 = z41;
                objT5 = new dta(z412, do7Var2, e4aVar2, null, (byte) 0);
                z3 = z412;
                do7Var = do7Var2;
                wl2Var = null;
                uu5Var.t0(objT5);
            } else {
                boolean z413 = z41;
                objT5 = new dta(z413, do7Var2, e4aVar2, null, (byte) 0);
                z3 = z413;
                do7Var = do7Var2;
                wl2Var = null;
                uu5Var.t0(objT5);
            }
            jn4.h((ut5) objT5, uu5Var, boolValueOf2);
            str3 = (String) ql2.M0(ftaVar.z);
            if (str3 != null) {
                wl2VarA = wl2Var;
            } else {
                wl2VarA = wl2Var;
            }
            if (wl2VarA == null) {
                uu5Var.i0(-324210976);
                j = ((pl8) uu5Var.k(sl8.a)).a.H;
                uu5Var.v();
            } else {
                uu5Var.i0(-324216308);
                uu5Var.v();
                j = wl2VarA.a;
            }
            i4 = i7 & 14;
            if (i4 == 4) {
                z4 = z;
            } else {
                z4 = false;
            }
            objT6 = uu5Var.T();
            if (z4) {
                if (suiVar != null) {
                    str4 = str;
                } else {
                    str4 = str;
                }
                ftaVar.getClass();
                str4.getClass();
                mv0VarY = yg7.y(ftaVar, str4);
                if (mv0VarY != null) {
                    strB = gub.b(ftaVar.R, mv0VarY);
                } else {
                    strB = null;
                }
                objT6 = strB;
                uu5Var.t0(objT6);
            } else {
                if (suiVar != null) {
                    str4 = str;
                } else {
                    str4 = str;
                }
                ftaVar.getClass();
                str4.getClass();
                mv0VarY = yg7.y(ftaVar, str4);
                if (mv0VarY != null) {
                    strB = gub.b(ftaVar.R, mv0VarY);
                } else {
                    strB = null;
                }
                objT6 = strB;
                uu5Var.t0(objT6);
            }
            str5 = (String) objT6;
            i5 = i7 & 112;
            if (i5 == 32) {
                z5 = z;
            } else {
                z5 = false;
            }
            objT7 = uu5Var.T();
            if (z5) {
                objT7 = tl8.B(wl2Var);
                uu5Var.t0(objT7);
            } else {
                objT7 = tl8.B(wl2Var);
                uu5Var.t0(objT7);
            }
            e4aVar3 = (e4a) objT7;
            if (((String) e4aVar3.getValue()) == null) {
                e4aVar3.setValue(str5);
            }
            final String str9 = (String) e4aVar3.getValue();
            ea6VarQ = n86.q(uu5Var);
            eu0VarQ = pyk.q(uu5Var);
            suiVar2 = suiVar;
            sr9 sr9VarD2 = ttf.d(sr9Var3, 1.0f);
            final boolean z414 = z36;
            wa9 wa9VarC2 = tn1.c(xe8.u, false);
            int iHashCode2 = Long.hashCode(ayc.D(uu5Var));
            u13 u13VarB2 = uu5Var.B();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarD2);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.F()) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, wa9VarC2);
            tl8.P(akd.x, uu5Var, u13VarB2);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode2));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF1);
            sr9 sr9VarL2 = n86.l(pyk.i(ttf.d(pr9Var, 1.0f), eu0VarQ), ea6VarQ, 0.0f, uu5Var);
            s1b s1bVarM2 = leg.M(0.0f, 0.0f, 0.0f, 100.0f, 7);
            if (i4 == 4) {
                z6 = z;
            } else {
                z6 = false;
            }
            if ((i8 & 112) == 32) {
                z7 = z;
            } else {
                z7 = false;
            }
            boolean z415 = z6 | z7;
            if ((i8 & 896) == 256) {
                z8 = z;
            } else {
                z8 = false;
            }
            boolean zG5 = z415 | z8 | uu5Var.g(str9) | uu5Var.f(j) | uu5Var.g(eu0VarQ);
            if ((i8 & 7168) == 2048) {
                z9 = z;
            } else {
                z9 = false;
            }
            boolean z416 = zG5 | z9;
            if ((i8 & 57344) == 16384) {
                z10 = z;
            } else {
                z10 = false;
            }
            boolean z417 = z416 | z10;
            if ((i8 & 458752) == 131072) {
                z11 = z;
            } else {
                z11 = false;
            }
            boolean zH10 = z417 | z11 | uu5Var.h(z42) | uu5Var.h(z3);
            if ((i11 & 14) == 4) {
                z12 = z;
            } else {
                z12 = false;
            }
            boolean zH11 = zH10 | z12 | uu5Var.h(z);
            if ((i8 & 3670016) == 1048576) {
                z13 = z;
            } else {
                z13 = false;
            }
            boolean z510 = zH11 | z13;
            if ((i8 & 29360128) == 8388608) {
                z14 = z;
            } else {
                z14 = false;
            }
            boolean zH12 = z510 | z14 | uu5Var.h(z34) | uu5Var.g(e4aVarB) | uu5Var.i(tj2Var);
            if ((i8 & 14) == 4) {
                z15 = z;
            } else {
                z15 = false;
            }
            boolean z511 = zH12 | z15;
            if (i5 == 32) {
                z16 = z;
            } else {
                z16 = false;
            }
            boolean z512 = z511 | z16;
            if ((i7 & 3670016) == 1048576) {
                z17 = z;
            } else {
                z17 = false;
            }
            boolean z513 = z512 | z17;
            if ((i7 & 29360128) == 8388608) {
                z18 = z;
            } else {
                z18 = false;
            }
            boolean z514 = z513 | z18;
            if ((i7 & 234881024) == 67108864) {
                z19 = z;
            } else {
                z19 = false;
            }
            boolean zH13 = z514 | z19 | uu5Var.h(z35) | uu5Var.g(e4aVar10) | uu5Var.h(z414) | uu5Var.g(e4aVar11) | uu5Var.h(z37) | uu5Var.h(z411);
            i6 = i8 & 1879048192;
            if (i6 == 536870912) {
                z20 = z;
            } else {
                z20 = false;
            }
            boolean z515 = zH13 | z20;
            if ((i11 & 458752) == 131072) {
                z21 = z;
            } else {
                z21 = false;
            }
            boolean zH14 = z515 | z21 | uu5Var.h(z410);
            if ((i11 & 112) == 32) {
                z22 = z;
            } else {
                z22 = false;
            }
            boolean z516 = zH14 | z22;
            final boolean z517 = z;
            if ((i11 & 896) == 256) {
                z23 = z;
            } else {
                z23 = false;
            }
            boolean z518 = z516 | z23;
            if ((i11 & 7168) == 2048) {
                z24 = z;
            } else {
                z24 = false;
            }
            boolean z519 = z518 | z24;
            if ((i7 & 1879048192) == 536870912) {
                z25 = z;
            } else {
                z25 = false;
            }
            boolean z68 = z519 | z25;
            final boolean z69 = z40;
            boolean zH15 = z68 | uu5Var.h(z69);
            if ((i11 & 57344) == 16384) {
                z26 = z;
            } else {
                z26 = false;
            }
            z27 = zH15 | z26;
            objT8 = uu5Var.T();
            if (z27) {
                jy1Var = jy1Var8;
                if (objT8 == jy1Var) {
                    uu5Var2 = uu5Var;
                    jy1Var2 = jy1Var;
                    eu0Var = eu0VarQ;
                    e4aVar4 = e4aVar9;
                    f2 = 0.0f;
                }
                gt5 gt5Var10 = (gt5) objT8;
                final do7 do7Var5 = do7Var;
                gk7.b(sr9VarL2, do7Var5, s1bVarM2, null, null, null, false, null, null, gt5Var10, uu5Var2, 384, 0, 1016);
                uu5Var3 = uu5Var2;
                if (zBooleanValue) {
                    ea6Var = ea6VarQ;
                    uu5Var3.i0(-117038401);
                    uu5Var3.v();
                } else {
                    ea6Var = ea6VarQ;
                    uu5Var3.i0(-117038401);
                    uu5Var3.v();
                }
                final e4a e4aVar16 = e4aVar;
                final float f10 = f;
                m26.h(ea6Var, false, ul8.N(-862212828, new ut5() { // from class: cta
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        String str10;
                        long jC;
                        boolean z610;
                        uu5 uu5Var5 = (uu5) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        if (uu5Var5.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                            fta ftaVar3 = ftaVar;
                            sui suiVar6 = ftaVar3.j;
                            if (suiVar6 == null || (str10 = suiVar6.b) == null) {
                                str10 = "User";
                            }
                            String str11 = suiVar6 != null ? suiVar6.c : null;
                            boolean z611 = ftaVar3.M;
                            rl5 rl5Var = ftaVar3.A;
                            boolean z612 = ftaVar3.E;
                            boolean z613 = zBooleanValue;
                            d5g d5gVar2 = d5gVar;
                            long jC2 = 0;
                            if (z613) {
                                uu5Var5.i0(342180239);
                                uu5Var5.r(false);
                                jC = 0;
                            } else {
                                uu5Var5.i0(342181978);
                                jC = wl2.c(((Number) d5gVar2.getValue()).floatValue(), ((pl8) uu5Var5.k(sl8.a)).a.n);
                                uu5Var5.r(false);
                            }
                            float fFloatValue = ((Number) d5gVar2.getValue()).floatValue();
                            Object objT27 = uu5Var5.T();
                            jy1 jy1Var9 = a13.a;
                            if (objT27 == jy1Var9) {
                                objT27 = new my9(e4aVar7, (byte) 11);
                                uu5Var5.t0(objT27);
                            }
                            fcb.f(str10, str11, et5Var, et5Var2, null, rl5Var, et5Var5, et5Var6, z612, jC, fFloatValue, (et5) objT27, z611, et5Var4, uu5Var5, 0);
                            if (((Number) d5gVar2.getValue()).floatValue() > 0.0f) {
                                uu5Var5.i0(2017937771);
                                e4a e4aVar17 = e4aVar16;
                                cyb cybVar2 = (cyb) e4aVar17.getValue();
                                hc3 hc3Var2 = hc3Var;
                                boolean zI2 = uu5Var5.i(hc3Var2);
                                List list4 = list3;
                                boolean zI3 = zI2 | uu5Var5.i(list4);
                                List list5 = list;
                                boolean zI4 = zI3 | uu5Var5.i(list5);
                                do7 do7Var6 = do7Var5;
                                boolean zG6 = zI4 | uu5Var5.g(do7Var6);
                                float f11 = f10;
                                boolean zD2 = zG6 | uu5Var5.d(f11);
                                Object objT28 = uu5Var5.T();
                                if (zD2 || objT28 == jy1Var9) {
                                    vsa vsaVar = new vsa(hc3Var2, e4aVar17, e4aVar13, list4, list5, do7Var6, f11, (byte) 0);
                                    uu5Var5.t0(vsaVar);
                                    objT28 = vsaVar;
                                }
                                gt5 gt5Var11 = (gt5) objT28;
                                sr9 sr9VarK = h8e.k(leg.J0(ttf.f(pr9.q, 1.0f), 0.0f, fD, 0.0f, 0.0f, 13), ((Number) d5gVar2.getValue()).floatValue());
                                if (z613) {
                                    uu5Var5.i0(2018368733);
                                    z610 = false;
                                } else {
                                    z610 = false;
                                    uu5Var5.i0(2018440343);
                                    jC2 = wl2.c(0.9f, ((pl8) uu5Var5.k(sl8.a)).a.n);
                                }
                                uu5Var5.r(z610);
                                lyb.n(list5, cybVar2, gt5Var11, sr9VarK, null, jC2, uu5Var5, 0, 16);
                                uu5Var5.r(z610);
                            } else {
                                uu5Var5.i0(2018571070);
                                uu5Var5.r(false);
                            }
                        } else {
                            uu5Var5.b0();
                        }
                        return woi.a;
                    }
                }, uu5Var), uu5Var, 384, 2);
                if (suiVar2 != null) {
                    str6 = suiVar2.c;
                } else {
                    str6 = wl2Var;
                }
                pyk.d(eu0Var, str6, null, ev6.d, null, uu5Var, 24960);
                uu5Var4 = uu5Var;
                uu5Var4.u();
                l1iVar = (l1i) e4aVar8.getValue();
                if (l1iVar == null) {
                    uu5Var4.i0(-1438021078);
                    uu5Var4.v();
                    suiVar3 = suiVar2;
                    e4aVar5 = e4aVar7;
                    fj3Var4 = fj3Var3;
                    qncVar5 = qncVar3;
                    jy1Var4 = jy1Var2;
                } else {
                    uu5Var4.i0(-1438021077);
                    zG2 = uu5Var4.g(l1iVar);
                    objT9 = uu5Var4.T();
                    if (zG2) {
                        jy1Var3 = jy1Var2;
                        if (objT9 == jy1Var3) {
                            objF = objT9;
                            qncVar4 = qncVar3;
                        }
                        snc sncVar9 = (snc) objF;
                        objT10 = uu5Var4.T();
                        if (objT10 == jy1Var3) {
                            objT10 = new my9(e4aVar8, (byte) 12);
                            uu5Var4.t0(objT10);
                        }
                        jy1Var4 = jy1Var3;
                        e4aVar5 = e4aVar7;
                        suiVar3 = suiVar2;
                        fj3Var4 = fj3Var3;
                        qncVar5 = qncVar4;
                        roc.a(sncVar9, qncVar5, (et5) objT10, null, null, null, fj3Var4, null, null, null, null, null, null, uu5Var, 384, 0, 8120);
                        uu5Var4 = uu5Var;
                        uu5Var4.v();
                    } else {
                        jy1Var3 = jy1Var2;
                    }
                    qncVar4 = qncVar3;
                    objF = qncVar4.f(l1iVar);
                    uu5Var4.t0(objF);
                    snc sncVar10 = (snc) objF;
                    objT10 = uu5Var4.T();
                    if (objT10 == jy1Var3) {
                        objT10 = new my9(e4aVar8, (byte) 12);
                        uu5Var4.t0(objT10);
                    }
                    jy1Var4 = jy1Var3;
                    e4aVar5 = e4aVar7;
                    suiVar3 = suiVar2;
                    fj3Var4 = fj3Var3;
                    qncVar5 = qncVar4;
                    roc.a(sncVar10, qncVar5, (et5) objT10, null, null, null, fj3Var4, null, null, null, null, null, null, uu5Var, 384, 0, 8120);
                    uu5Var4 = uu5Var;
                    uu5Var4.v();
                }
                haiVar = (hai) e4aVar4.getValue();
                if (haiVar == null) {
                    uu5Var4.i0(-1437700817);
                    uu5Var4.v();
                    jy1Var6 = jy1Var4;
                } else {
                    uu5Var4.i0(-1437700816);
                    zG3 = uu5Var4.g(haiVar);
                    objT11 = uu5Var4.T();
                    if (zG3) {
                        jy1Var5 = jy1Var4;
                        if (objT11 == jy1Var5) {
                        }
                        snc sncVar11 = (snc) objT11;
                        objT12 = uu5Var4.T();
                        if (objT12 == jy1Var5) {
                            objT12 = new my9(e4aVar4, (byte) 13);
                            uu5Var4.t0(objT12);
                        }
                        jy1Var6 = jy1Var5;
                        roc.a(sncVar11, qncVar5, (et5) objT12, null, null, null, fj3Var4, null, null, null, null, null, null, uu5Var, 384, 0, 8120);
                        uu5Var4 = uu5Var;
                        uu5Var4.v();
                    } else {
                        jy1Var5 = jy1Var4;
                    }
                    objT11 = qncVar5.g(haiVar);
                    uu5Var4.t0(objT11);
                    snc sncVar12 = (snc) objT11;
                    objT12 = uu5Var4.T();
                    if (objT12 == jy1Var5) {
                        objT12 = new my9(e4aVar4, (byte) 13);
                        uu5Var4.t0(objT12);
                    }
                    jy1Var6 = jy1Var5;
                    roc.a(sncVar12, qncVar5, (et5) objT12, null, null, null, fj3Var4, null, null, null, null, null, null, uu5Var, 384, 0, 8120);
                    uu5Var4 = uu5Var;
                    uu5Var4.v();
                }
                tl8.b(fj3Var4, uu5Var4, 0);
                boolean zBooleanValue4 = ((Boolean) e4aVar5.getValue()).booleanValue();
                suiVar4 = suiVar3;
                if (suiVar4 != null) {
                    str7 = "User";
                } else {
                    str7 = "User";
                }
                String strE2 = ual.e0(R.string.block_title, new Object[]{str7}, uu5Var4);
                String strD4 = ual.d0(R.string.block_body, uu5Var4);
                String strD5 = ual.d0(R.string.block_confirm, uu5Var4);
                if ((i7 & 57344) == 16384) {
                    z28 = z;
                } else {
                    z28 = false;
                }
                objT13 = uu5Var4.T();
                jy1Var7 = jy1Var6;
                if (z28) {
                    et5Var15 = et5Var3;
                    e4aVar6 = e4aVar5;
                    objT13 = new pa0(et5Var15, e4aVar6, (byte) 20);
                    uu5Var4.t0(objT13);
                } else {
                    et5Var15 = et5Var3;
                    e4aVar6 = e4aVar5;
                    objT13 = new pa0(et5Var15, e4aVar6, (byte) 20);
                    uu5Var4.t0(objT13);
                }
                et5 et5Var18 = (et5) objT13;
                objT14 = uu5Var4.T();
                if (objT14 == jy1Var7) {
                    objT14 = new my9(e4aVar6, (byte) 14);
                    uu5Var4.t0(objT14);
                }
                cz1.v(zBooleanValue4, false, strE2, strD4, et5Var18, (et5) objT14, null, strD5, uu5Var, 196656, 64);
                ftaVar2 = ftaVar;
                ltcVar = ftaVar2.G;
                if (ltcVar == null) {
                    uu5Var.i0(-1436819425);
                    uu5Var.v();
                    str2 = str;
                    gt5Var6 = gt5Var2;
                } else {
                    uu5Var.i0(-1436819424);
                    if ((r5 & 234881024) == 67108864) {
                        z29 = z;
                    } else {
                        z29 = false;
                    }
                    if (i6 == 536870912) {
                        z30 = z;
                    } else {
                        z30 = false;
                    }
                    boolean z610 = z29 | z30;
                    if (i5 != 32) {
                        z = false;
                    }
                    z31 = z610 | z;
                    objT15 = uu5Var.T();
                    if (z31) {
                        str2 = str;
                        gt5Var6 = gt5Var2;
                        objT15 = new lp2(et5Var11, gt5Var6, str2);
                        uu5Var.t0(objT15);
                    } else {
                        str2 = str;
                        gt5Var6 = gt5Var2;
                        objT15 = new lp2(et5Var11, gt5Var6, str2);
                        uu5Var.t0(objT15);
                    }
                    vbb.B(ltcVar, et5Var11, (ut5) objT15, null, uu5Var, (i8 >> 21) & 112);
                    uu5Var.v();
                }
                fj3Var2 = fj3Var4;
                sr9Var2 = sr9Var3;
                qncVar2 = qncVar5;
            } else {
                jy1Var = jy1Var8;
            }
            final boolean z611 = z3;
            jy1Var2 = jy1Var;
            final boolean z612 = z42;
            final boolean z613 = z35;
            f2 = 0.0f;
            final long j3 = j;
            final boolean z614 = z37;
            e4aVar4 = e4aVar9;
            gt5 gt5Var11 = new gt5() { // from class: ata
                @Override // defpackage.gt5
                public final Object j(Object obj) {
                    int i12;
                    e4a e4aVar17;
                    e4a e4aVar18;
                    e4a e4aVar19;
                    gt5 gt5Var12;
                    gt5 gt5Var13;
                    String str10;
                    mn7 mn7Var = (mn7) obj;
                    mn7Var.getClass();
                    final fta ftaVar3 = ftaVar;
                    final String str11 = str9;
                    final long j4 = j3;
                    final eu0 eu0Var2 = eu0VarQ;
                    final et5 et5Var19 = et5Var5;
                    final et5 et5Var110 = et5Var6;
                    final et5 et5Var111 = et5Var7;
                    final et5 et5Var20 = et5Var8;
                    final et5 et5Var21 = et5Var9;
                    final boolean z615 = z612;
                    vt5 vt5Var2 = new vt5() { // from class: ssa
                        @Override // defpackage.vt5
                        public final Object g(Object obj2, Object obj3, Object obj4) {
                            uu5 uu5Var5 = (uu5) obj3;
                            int iIntValue = ((Integer) obj4).intValue();
                            ((rl7) obj2).getClass();
                            if (uu5Var5.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                                fta ftaVar4 = ftaVar3;
                                sui suiVar6 = ftaVar4.j;
                                cz2 cz2VarN = null;
                                String str12 = suiVar6 != null ? suiVar6.c : null;
                                if (ftaVar4.E) {
                                    uu5Var5.i0(-1960401440);
                                    cz2VarN = ul8.N(1582148676, new nd9((Object) ftaVar4, (Object) et5Var19, (Object) et5Var110, (byte) 15), uu5Var5);
                                    uu5Var5.r(false);
                                } else {
                                    uu5Var5.i0(-1960063292);
                                    uu5Var5.r(false);
                                }
                                String str13 = str12;
                                n7b.r(str11, j4, str13, null, false, null, cz2VarN, null, null, eu0Var2, null, false, ul8.N(1765086265, new wg2((Object) ftaVar4, (Object) et5Var111, (Object) et5Var20, (Object) et5Var21, z615, (byte) 5), uu5Var5), uu5Var5, 27648, 384, 3488);
                            } else {
                                uu5Var5.b0();
                            }
                            return woi.a;
                        }
                    };
                    fta ftaVar4 = ftaVar3;
                    int i13 = 2;
                    mn7.t0(mn7Var, "hero", new cz2(587859274, true, vt5Var2), 2);
                    if (z611) {
                        mn7.t0(mn7Var, "active_checkin", new cz2(-981672283, true, new k08((Object) ftaVar4, (Object) et5Var12, (byte) 12)), 2);
                    }
                    if (z517) {
                        mn7.t0(mn7Var, "stats", new cz2(525349660, true, new qa0((Object) ftaVar4, et5Var10, gt5Var, (byte) 16)), 2);
                    }
                    boolean z616 = ftaVar4.O;
                    List list4 = ftaVar4.w;
                    boolean z617 = ftaVar4.e;
                    mx6 mx6Var = ftaVar4.J;
                    tj2 tj2Var2 = tj2Var;
                    ut5 ut5Var4 = ut5Var3;
                    String str12 = str;
                    e4a e4aVar110 = e4aVarB;
                    ut5 ut5Var5 = ut5Var;
                    ut5 ut5Var6 = ut5Var2;
                    wt5 wt5Var2 = wt5Var;
                    if (z616 && z34) {
                        i13 = 2;
                        mn7.t0(mn7Var, "history", new cz2(321105693, true, new f93(tj2Var2, ftaVar4, ut5Var4, str12, e4aVar110, ut5Var5, ut5Var6, wt5Var2)), 2);
                    }
                    boolean z70 = z613;
                    e4a e4aVar111 = e4aVar4;
                    e4a e4aVar20 = e4aVar8;
                    if (z70) {
                        e4aVar17 = e4aVar111;
                        tsa tsaVar = new tsa(ftaVar4, e4aVar10, tj2Var2, ut5Var4, str12, ut5Var5, ut5Var6, e4aVar110, e4aVar17, e4aVar20, (byte) 0);
                        ftaVar4 = ftaVar4;
                        tj2Var2 = tj2Var2;
                        ut5Var4 = ut5Var4;
                        str12 = str12;
                        e4aVar110 = e4aVar110;
                        i12 = 2;
                        mn7.t0(mn7Var, "watched", new cz2(116861726, true, tsaVar), 2);
                    } else {
                        i12 = i13;
                        e4aVar17 = e4aVar111;
                    }
                    if (z414) {
                        e4a e4aVar21 = e4aVar110;
                        String str13 = str12;
                        ut5 ut5Var7 = ut5Var4;
                        tj2 tj2Var3 = tj2Var2;
                        fta ftaVar5 = ftaVar4;
                        tsa tsaVar2 = new tsa(ftaVar5, e4aVar11, tj2Var3, ut5Var7, str13, ut5Var5, ut5Var6, e4aVar21, e4aVar17, e4aVar20, (byte) 1);
                        ftaVar4 = ftaVar5;
                        tj2Var2 = tj2Var3;
                        ut5Var4 = ut5Var7;
                        str12 = str13;
                        e4aVar110 = e4aVar21;
                        i12 = 2;
                        mn7.t0(mn7Var, "watchlist", new cz2(-87382241, true, tsaVar2), 2);
                    }
                    if (z614) {
                        e4a e4aVar22 = e4aVar17;
                        usa usaVar = new usa(tj2Var2, ftaVar4, ut5Var4, str12, e4aVar110, ut5Var5, ut5Var6, e4aVar22, e4aVar20);
                        e4aVar19 = e4aVar22;
                        e4aVar18 = e4aVar20;
                        mn7.t0(mn7Var, "collection", new cz2(-291626208, true, usaVar), i12);
                    } else {
                        e4aVar18 = e4aVar20;
                        e4aVar19 = e4aVar17;
                    }
                    boolean z71 = z411;
                    gt5 gt5Var14 = gt5Var5;
                    if (z71) {
                        gt5Var12 = gt5Var14;
                        mn7.t0(mn7Var, "ratings", new cz2(-495870175, true, new usa(tj2Var2, ftaVar4, gt5Var2, str12, e4aVar110, ut5Var5, ut5Var6, gt5Var14, wt5Var2)), i12);
                    } else {
                        gt5Var12 = gt5Var14;
                    }
                    if (z410) {
                        mn7.t0(mn7Var, "favourites", new cz2(-700114142, true, new tsa(tj2Var2, ftaVar4, gt5Var3, str12, e4aVar110, et5Var13, ut5Var5, ut5Var6, e4aVar19, e4aVar18)), i12);
                    }
                    if (!ftaVar4.L || mx6Var.isEmpty()) {
                        gt5Var13 = gt5Var12;
                    } else {
                        tj2 tj2Var4 = tj2Var2;
                        fta ftaVar6 = ftaVar4;
                        e4a e4aVar23 = e4aVar110;
                        gt5 gt5Var15 = gt5Var12;
                        tg0 tg0Var = new tg0((byte) 10, e4aVar23, (Object) tj2Var4, (Object) et5Var14, (Object) gt5Var15, (Object) ftaVar6);
                        tj2Var2 = tj2Var4;
                        gt5Var13 = gt5Var15;
                        e4aVar110 = e4aVar23;
                        ftaVar4 = ftaVar6;
                        mn7.t0(mn7Var, "comments", new cz2(-904358109, true, tg0Var), i12);
                    }
                    if (z617 == 0 && list4.isEmpty()) {
                        str10 = str12;
                    } else {
                        str10 = str12;
                        mn7.t0(mn7Var, "lists", new cz2(-1108602076, true, new mi9((Object) tj2Var2, (Object) ftaVar4, (Object) ut5Var4, (Object) str10, (Object) e4aVar110, (Object) vt5Var, (byte) 1)), i12);
                    }
                    if (z69) {
                        mn7.t0(mn7Var, "liked_lists", new cz2(926111368, true, new tg0(tj2Var2, ftaVar4, gt5Var13, str10, e4aVar110)), i12);
                    }
                    if (!ftaVar4.Q.isEmpty() || !ftaVar4.S.isEmpty()) {
                        mn7.t0(mn7Var, "hidden_sections", new cz2(721867401, true, new k08((Object) ftaVar4, (Object) gt5Var4, (byte) 11)), i12);
                    }
                    boolean z72 = false;
                    boolean z73 = ftaVar4.b || ftaVar4.g || ftaVar4.d || ftaVar4.c || ftaVar4.f || ftaVar4.q || z617 || ftaVar4.K || ftaVar4.h || ftaVar4.i;
                    boolean z74 = ftaVar4.u.isEmpty() && ftaVar4.m.isEmpty() && ftaVar4.n.isEmpty() && ftaVar4.o.isEmpty() && ftaVar4.p.isEmpty() && list4.isEmpty() && ((k0) mx6Var).isEmpty() && ftaVar4.s.isEmpty() && ftaVar4.x.isEmpty();
                    h3j h3jVar = ftaVar4.k;
                    if (h3jVar.d == 0 && h3jVar.f == 0 && h3jVar.g == 0) {
                        z72 = true;
                    }
                    if (!z73 && z74 && z72) {
                        mn7.t0(mn7Var, null, new cz2(517623434, true, new t6((Object) ftaVar4, (byte) 24)), 3);
                    }
                    return woi.a;
                }
            };
            uu5Var2 = uu5Var;
            eu0Var = eu0VarQ;
            uu5Var2.t0(gt5Var11);
            objT8 = gt5Var11;
            gt5 gt5Var12 = (gt5) objT8;
            final do7 do7Var6 = do7Var;
            gk7.b(sr9VarL2, do7Var6, s1bVarM2, null, null, null, false, null, null, gt5Var12, uu5Var2, 384, 0, 1016);
            uu5Var3 = uu5Var2;
            if (zBooleanValue) {
                ea6Var = ea6VarQ;
                uu5Var3.i0(-117038401);
                uu5Var3.v();
            } else {
                ea6Var = ea6VarQ;
                uu5Var3.i0(-117038401);
                uu5Var3.v();
            }
            final e4a e4aVar17 = e4aVar;
            final float f11 = f;
            m26.h(ea6Var, false, ul8.N(-862212828, new ut5() { // from class: cta
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    String str10;
                    long jC;
                    boolean z615;
                    uu5 uu5Var5 = (uu5) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    if (uu5Var5.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                        fta ftaVar3 = ftaVar;
                        sui suiVar6 = ftaVar3.j;
                        if (suiVar6 == null || (str10 = suiVar6.b) == null) {
                            str10 = "User";
                        }
                        String str11 = suiVar6 != null ? suiVar6.c : null;
                        boolean z616 = ftaVar3.M;
                        rl5 rl5Var = ftaVar3.A;
                        boolean z617 = ftaVar3.E;
                        boolean z618 = zBooleanValue;
                        d5g d5gVar2 = d5gVar;
                        long jC2 = 0;
                        if (z618) {
                            uu5Var5.i0(342180239);
                            uu5Var5.r(false);
                            jC = 0;
                        } else {
                            uu5Var5.i0(342181978);
                            jC = wl2.c(((Number) d5gVar2.getValue()).floatValue(), ((pl8) uu5Var5.k(sl8.a)).a.n);
                            uu5Var5.r(false);
                        }
                        float fFloatValue = ((Number) d5gVar2.getValue()).floatValue();
                        Object objT27 = uu5Var5.T();
                        jy1 jy1Var9 = a13.a;
                        if (objT27 == jy1Var9) {
                            objT27 = new my9(e4aVar7, (byte) 11);
                            uu5Var5.t0(objT27);
                        }
                        fcb.f(str10, str11, et5Var, et5Var2, null, rl5Var, et5Var5, et5Var6, z617, jC, fFloatValue, (et5) objT27, z616, et5Var4, uu5Var5, 0);
                        if (((Number) d5gVar2.getValue()).floatValue() > 0.0f) {
                            uu5Var5.i0(2017937771);
                            e4a e4aVar18 = e4aVar17;
                            cyb cybVar2 = (cyb) e4aVar18.getValue();
                            hc3 hc3Var2 = hc3Var;
                            boolean zI2 = uu5Var5.i(hc3Var2);
                            List list4 = list3;
                            boolean zI3 = zI2 | uu5Var5.i(list4);
                            List list5 = list;
                            boolean zI4 = zI3 | uu5Var5.i(list5);
                            do7 do7Var7 = do7Var6;
                            boolean zG6 = zI4 | uu5Var5.g(do7Var7);
                            float f12 = f11;
                            boolean zD2 = zG6 | uu5Var5.d(f12);
                            Object objT28 = uu5Var5.T();
                            if (zD2 || objT28 == jy1Var9) {
                                vsa vsaVar = new vsa(hc3Var2, e4aVar18, e4aVar13, list4, list5, do7Var7, f12, (byte) 0);
                                uu5Var5.t0(vsaVar);
                                objT28 = vsaVar;
                            }
                            gt5 gt5Var13 = (gt5) objT28;
                            sr9 sr9VarK = h8e.k(leg.J0(ttf.f(pr9.q, 1.0f), 0.0f, fD, 0.0f, 0.0f, 13), ((Number) d5gVar2.getValue()).floatValue());
                            if (z618) {
                                uu5Var5.i0(2018368733);
                                z615 = false;
                            } else {
                                z615 = false;
                                uu5Var5.i0(2018440343);
                                jC2 = wl2.c(0.9f, ((pl8) uu5Var5.k(sl8.a)).a.n);
                            }
                            uu5Var5.r(z615);
                            lyb.n(list5, cybVar2, gt5Var13, sr9VarK, null, jC2, uu5Var5, 0, 16);
                            uu5Var5.r(z615);
                        } else {
                            uu5Var5.i0(2018571070);
                            uu5Var5.r(false);
                        }
                    } else {
                        uu5Var5.b0();
                    }
                    return woi.a;
                }
            }, uu5Var), uu5Var, 384, 2);
            if (suiVar2 != null) {
                str6 = suiVar2.c;
            } else {
                str6 = wl2Var;
            }
            pyk.d(eu0Var, str6, null, ev6.d, null, uu5Var, 24960);
            uu5Var4 = uu5Var;
            uu5Var4.u();
            l1iVar = (l1i) e4aVar8.getValue();
            if (l1iVar == null) {
                uu5Var4.i0(-1438021078);
                uu5Var4.v();
                suiVar3 = suiVar2;
                e4aVar5 = e4aVar7;
                fj3Var4 = fj3Var3;
                qncVar5 = qncVar3;
                jy1Var4 = jy1Var2;
            } else {
                uu5Var4.i0(-1438021077);
                zG2 = uu5Var4.g(l1iVar);
                objT9 = uu5Var4.T();
                if (zG2) {
                    jy1Var3 = jy1Var2;
                    if (objT9 == jy1Var3) {
                        objF = objT9;
                        qncVar4 = qncVar3;
                    }
                    snc sncVar13 = (snc) objF;
                    objT10 = uu5Var4.T();
                    if (objT10 == jy1Var3) {
                        objT10 = new my9(e4aVar8, (byte) 12);
                        uu5Var4.t0(objT10);
                    }
                    jy1Var4 = jy1Var3;
                    e4aVar5 = e4aVar7;
                    suiVar3 = suiVar2;
                    fj3Var4 = fj3Var3;
                    qncVar5 = qncVar4;
                    roc.a(sncVar13, qncVar5, (et5) objT10, null, null, null, fj3Var4, null, null, null, null, null, null, uu5Var, 384, 0, 8120);
                    uu5Var4 = uu5Var;
                    uu5Var4.v();
                } else {
                    jy1Var3 = jy1Var2;
                }
                qncVar4 = qncVar3;
                objF = qncVar4.f(l1iVar);
                uu5Var4.t0(objF);
                snc sncVar14 = (snc) objF;
                objT10 = uu5Var4.T();
                if (objT10 == jy1Var3) {
                    objT10 = new my9(e4aVar8, (byte) 12);
                    uu5Var4.t0(objT10);
                }
                jy1Var4 = jy1Var3;
                e4aVar5 = e4aVar7;
                suiVar3 = suiVar2;
                fj3Var4 = fj3Var3;
                qncVar5 = qncVar4;
                roc.a(sncVar14, qncVar5, (et5) objT10, null, null, null, fj3Var4, null, null, null, null, null, null, uu5Var, 384, 0, 8120);
                uu5Var4 = uu5Var;
                uu5Var4.v();
            }
            haiVar = (hai) e4aVar4.getValue();
            if (haiVar == null) {
                uu5Var4.i0(-1437700817);
                uu5Var4.v();
                jy1Var6 = jy1Var4;
            } else {
                uu5Var4.i0(-1437700816);
                zG3 = uu5Var4.g(haiVar);
                objT11 = uu5Var4.T();
                if (zG3) {
                    jy1Var5 = jy1Var4;
                    if (objT11 == jy1Var5) {
                    }
                    snc sncVar15 = (snc) objT11;
                    objT12 = uu5Var4.T();
                    if (objT12 == jy1Var5) {
                        objT12 = new my9(e4aVar4, (byte) 13);
                        uu5Var4.t0(objT12);
                    }
                    jy1Var6 = jy1Var5;
                    roc.a(sncVar15, qncVar5, (et5) objT12, null, null, null, fj3Var4, null, null, null, null, null, null, uu5Var, 384, 0, 8120);
                    uu5Var4 = uu5Var;
                    uu5Var4.v();
                } else {
                    jy1Var5 = jy1Var4;
                }
                objT11 = qncVar5.g(haiVar);
                uu5Var4.t0(objT11);
                snc sncVar16 = (snc) objT11;
                objT12 = uu5Var4.T();
                if (objT12 == jy1Var5) {
                    objT12 = new my9(e4aVar4, (byte) 13);
                    uu5Var4.t0(objT12);
                }
                jy1Var6 = jy1Var5;
                roc.a(sncVar16, qncVar5, (et5) objT12, null, null, null, fj3Var4, null, null, null, null, null, null, uu5Var, 384, 0, 8120);
                uu5Var4 = uu5Var;
                uu5Var4.v();
            }
            tl8.b(fj3Var4, uu5Var4, 0);
            boolean zBooleanValue5 = ((Boolean) e4aVar5.getValue()).booleanValue();
            suiVar4 = suiVar3;
            if (suiVar4 != null) {
                str7 = "User";
            } else {
                str7 = "User";
            }
            String strE3 = ual.e0(R.string.block_title, new Object[]{str7}, uu5Var4);
            String strD6 = ual.d0(R.string.block_body, uu5Var4);
            String strD7 = ual.d0(R.string.block_confirm, uu5Var4);
            if ((i7 & 57344) == 16384) {
                z28 = z;
            } else {
                z28 = false;
            }
            objT13 = uu5Var4.T();
            jy1Var7 = jy1Var6;
            if (z28) {
                et5Var15 = et5Var3;
                e4aVar6 = e4aVar5;
                objT13 = new pa0(et5Var15, e4aVar6, (byte) 20);
                uu5Var4.t0(objT13);
            } else {
                et5Var15 = et5Var3;
                e4aVar6 = e4aVar5;
                objT13 = new pa0(et5Var15, e4aVar6, (byte) 20);
                uu5Var4.t0(objT13);
            }
            et5 et5Var19 = (et5) objT13;
            objT14 = uu5Var4.T();
            if (objT14 == jy1Var7) {
                objT14 = new my9(e4aVar6, (byte) 14);
                uu5Var4.t0(objT14);
            }
            cz1.v(zBooleanValue5, false, strE3, strD6, et5Var19, (et5) objT14, null, strD7, uu5Var, 196656, 64);
            ftaVar2 = ftaVar;
            ltcVar = ftaVar2.G;
            if (ltcVar == null) {
                uu5Var.i0(-1436819425);
                uu5Var.v();
                str2 = str;
                gt5Var6 = gt5Var2;
            } else {
                uu5Var.i0(-1436819424);
                if ((r5 & 234881024) == 67108864) {
                    z29 = z;
                } else {
                    z29 = false;
                }
                if (i6 == 536870912) {
                    z30 = z;
                } else {
                    z30 = false;
                }
                boolean z615 = z29 | z30;
                if (i5 != 32) {
                    z = false;
                }
                z31 = z615 | z;
                objT15 = uu5Var.T();
                if (z31) {
                    str2 = str;
                    gt5Var6 = gt5Var2;
                    objT15 = new lp2(et5Var11, gt5Var6, str2);
                    uu5Var.t0(objT15);
                } else {
                    str2 = str;
                    gt5Var6 = gt5Var2;
                    objT15 = new lp2(et5Var11, gt5Var6, str2);
                    uu5Var.t0(objT15);
                }
                vbb.B(ltcVar, et5Var11, (ut5) objT15, null, uu5Var, (i8 >> 21) & 112);
                uu5Var.v();
            }
            fj3Var2 = fj3Var4;
            sr9Var2 = sr9Var3;
            qncVar2 = qncVar5;
        } else {
            et5Var15 = et5Var3;
            ftaVar2 = ftaVar;
            str2 = str;
            gt5Var6 = gt5Var2;
            uu5Var.b0();
            sr9Var2 = sr9Var;
            qncVar2 = qncVar;
            fj3Var2 = fj3Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            final fta ftaVar3 = ftaVar2;
            final String str10 = str2;
            final gt5 gt5Var13 = gt5Var6;
            final et5 et5Var20 = et5Var15;
            f0dVarW.g(new ut5(str10, et5Var, et5Var2, et5Var20, et5Var4, ut5Var, ut5Var2, wt5Var, vt5Var, ut5Var3, et5Var5, et5Var6, et5Var7, et5Var8, et5Var9, et5Var10, gt5Var, et5Var11, gt5Var13, et5Var12, gt5Var3, et5Var13, et5Var14, gt5Var4, gt5Var5, sr9Var2, qncVar2, fj3Var2, i) { // from class: rsa
                public final /* synthetic */ wt5 A;
                public final /* synthetic */ vt5 B;
                public final /* synthetic */ ut5 C;
                public final /* synthetic */ et5 D;
                public final /* synthetic */ et5 E;
                public final /* synthetic */ et5 F;
                public final /* synthetic */ et5 G;
                public final /* synthetic */ et5 H;
                public final /* synthetic */ et5 I;
                public final /* synthetic */ gt5 J;
                public final /* synthetic */ et5 K;
                public final /* synthetic */ gt5 L;
                public final /* synthetic */ et5 M;
                public final /* synthetic */ gt5 N;
                public final /* synthetic */ et5 O;
                public final /* synthetic */ et5 P;
                public final /* synthetic */ gt5 Q;
                public final /* synthetic */ gt5 R;
                public final /* synthetic */ sr9 S;
                public final /* synthetic */ qnc T;
                public final /* synthetic */ fj3 U;
                public final /* synthetic */ String t;
                public final /* synthetic */ et5 u;
                public final /* synthetic */ et5 v;
                public final /* synthetic */ et5 w;
                public final /* synthetic */ et5 x;
                public final /* synthetic */ ut5 y;
                public final /* synthetic */ ut5 z;

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(1);
                    k2a.p(this.q, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, this.I, this.J, this.K, this.L, this.M, this.N, this.O, this.P, this.Q, this.R, this.S, this.T, this.U, (uu5) obj, iK);
                    return woi.a;
                }
            });
        }
    }

    public static final boolean q(d5g d5gVar, String str) {
        return !((Set) d5gVar.getValue()).contains(str);
    }

    public static final void r(int i, et5 et5Var, uu5 uu5Var, String str, boolean z) {
        long j;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(407928779);
        int i2 = i | (uu5Var.g(str) ? 4 : 2) | (uu5Var2.h(z) ? 32 : 16) | (uu5Var2.i(et5Var) ? 256 : 128);
        if (uu5Var2.Y(i2 & 1, (i2 & 147) != 146)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarG0 = leg.G0(ayc.q(b3.h(12.0f, 12.0f, 12.0f, 12.0f, ttf.f(pr9Var, 1.0f)), false, null, null, et5Var, 15), 12.0f, 12.0f);
            xhd xhdVarA = uhd.a(jn4.g, xe8.E, uu5Var2, 54);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarG0);
            u03.d.getClass();
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(ci7.l0);
            } else {
                uu5Var2.w0();
            }
            tl8.P(akd.y, uu5Var2, xhdVarA);
            tl8.P(akd.x, uu5Var2, scbVarM);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF0);
            zk4 zk4Var = sl8.a;
            t5h t5hVar = ((pl8) uu5Var2.k(zk4Var)).b.k;
            if (z) {
                uu5Var2.i0(-1985060902);
                j = ((pl8) uu5Var2.k(zk4Var)).a.a;
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(-1984990408);
                j = ((pl8) uu5Var2.k(zk4Var)).a.q;
                uu5Var2.r(false);
            }
            r4h.b(str, null, j, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var, i2 & 14, 0, 131066);
            uu5Var2 = uu5Var;
            if (z) {
                uu5Var2.i0(-1984869105);
                rs6.a(ez1.t(), ual.d0(R.string.item_selected, uu5Var2), ttf.p(pr9Var, 20.0f), ((hc2) uu5Var2.k(p6h.g)).i, uu5Var2, 0, 0);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(-1984601637);
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new mv1((byte) 4, i, et5Var, str, z);
        }
    }

    public static final sui s(fs8 fs8Var) {
        String str = fs8Var.a;
        if (str == null) {
            return null;
        }
        String strB = fs8Var.b();
        if (strB == null) {
            strB = str;
        }
        return new sui(str, strB, fs8Var.c, str, false, false, null, null, null, null, false, 32752);
    }

    public static final List t(List list, int i, rmg rmgVar, int i2, gt5 gt5Var) {
        vtg vtgVar = (vtg) list.get(i);
        String str = (String) gt5Var.j(vtgVar);
        if (str == null) {
            return bn1.N(vtgVar);
        }
        ArrayList arrayListR = bn1.R(vtgVar);
        while (true) {
            i++;
            if (i >= list.size() || arrayListR.size() >= i2) {
                break;
            }
            vtg vtgVar2 = (vtg) list.get(i);
            if (vtgVar2.b != rmgVar || !e77.i(gt5Var.j(vtgVar2), str)) {
                break;
            }
            arrayListR.add(vtgVar2);
        }
        return arrayListR;
    }

    public static final v4b u(List list) {
        o1d o1dVar = new o1d();
        mp4 mp4Var = mp4.q;
        o1dVar.q = new v4b(mp4Var, mp4Var);
        ArrayList arrayList = new ArrayList();
        Iterator it = new sdd(list).iterator();
        while (true) {
            ListIterator listIterator = (ListIterator) ((qdd) it).t;
            if (!listIterator.hasPrevious()) {
                v(o1dVar, arrayList);
                return (v4b) o1dVar.q;
            }
            v4b v4bVar = (v4b) listIterator.previous();
            if (v4bVar.b.isEmpty()) {
                arrayList.add(v4bVar.a);
            } else {
                v(o1dVar, arrayList);
                o1dVar.q = x(v4bVar, (v4b) o1dVar.q);
            }
        }
    }

    public static final void v(o1d o1dVar, ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        pw7 pw7VarW = bn1.w();
        Iterator it = new rdd(arrayList).iterator();
        while (true) {
            ListIterator listIterator = (ListIterator) ((qdd) it).t;
            if (!listIterator.hasPrevious()) {
                o1dVar.q = x(new v4b(bn1.n(pw7VarW), mp4.q), (v4b) o1dVar.q);
                arrayList.clear();
                return;
            }
            pw7VarW.addAll((List) listIterator.previous());
        }
    }

    public static final v4b w(List list, ArrayList arrayList, ArrayList arrayList2, v4b v4bVar) {
        List list2 = v4bVar.a;
        u4b u4bVar = (u4b) ql2.M0(list2);
        pw7 pw7VarW = bn1.w();
        pw7VarW.addAll(list);
        if (arrayList == null) {
            pw7VarW.addAll(list2);
        } else if (u4bVar instanceof lka) {
            pw7VarW.add(new lka(ql2.f1(arrayList, ((lka) u4bVar).a)));
            int i = 1;
            int size = list2.size() - 1;
            if (1 <= size) {
                while (true) {
                    pw7VarW.add(list2.get(i));
                    if (i == size) {
                        break;
                    }
                    i++;
                }
            }
        } else {
            pw7VarW.add(new lka(arrayList));
            pw7VarW.addAll(list2);
        }
        pw7VarW.addAll(arrayList2);
        return new v4b(bn1.n(pw7VarW), v4bVar.b);
    }

    public static final v4b x(v4b v4bVar, v4b v4bVar2) {
        List listN;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = null;
        for (u4b u4bVar : v4bVar.a) {
            if (u4bVar instanceof lka) {
                if (arrayList3 != null) {
                    arrayList3.addAll(((lka) u4bVar).a);
                } else {
                    arrayList3 = new ArrayList(((lka) u4bVar).a);
                }
            } else if (u4bVar instanceof foi) {
                arrayList2.add(u4bVar);
            } else {
                if (arrayList3 != null) {
                    arrayList.add(new lka(arrayList3));
                    arrayList.addAll(arrayList2);
                    arrayList2.clear();
                    arrayList3 = null;
                }
                arrayList.add(u4bVar);
            }
        }
        List list = v4bVar.b;
        ArrayList arrayList4 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            v4b v4bVarX = x((v4b) it.next(), v4bVar2);
            if (v4bVarX.a.isEmpty()) {
                listN = v4bVarX.b;
                if (listN.isEmpty()) {
                    listN = bn1.N(v4bVarX);
                }
            } else {
                listN = bn1.N(v4bVarX);
            }
            vl2.x0(arrayList4, listN);
        }
        boolean zIsEmpty = arrayList4.isEmpty();
        List list2 = arrayList4;
        if (zIsEmpty) {
            if (!v4bVar2.a.isEmpty()) {
                return w(arrayList, arrayList3, arrayList2, v4bVar2);
            }
            list2 = v4bVar2.b;
        }
        if ((arrayList3 != null || arrayList.isEmpty()) && (list2 == null || !list2.isEmpty())) {
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                if (ql2.M0(((v4b) it2.next()).a) instanceof lka) {
                    ArrayList arrayList5 = new ArrayList(rl2.t0(list2, 10));
                    Iterator it3 = list2.iterator();
                    while (it3.hasNext()) {
                        arrayList5.add(w(mp4.q, arrayList3, arrayList2, (v4b) it3.next()));
                    }
                    return new v4b(arrayList, arrayList5);
                }
            }
        }
        if (arrayList3 != null) {
            arrayList.add(new lka(arrayList3));
        }
        arrayList.addAll(arrayList2);
        return new v4b(arrayList, list2);
    }

    public static final String y(sja sjaVar, uu5 uu5Var) {
        int i;
        int i2;
        switch (sjaVar.ordinal()) {
            case 0:
                i = R.string.settings_notify_1d_before;
                i2 = 1527615734;
                break;
            case 1:
                i = R.string.settings_notify_3h_before;
                i2 = 1527618678;
                break;
            case 2:
                i = R.string.settings_notify_1h_before;
                i2 = 1527621622;
                break;
            case 3:
                i = R.string.settings_notify_30min_before;
                i2 = 1527624665;
                break;
            case 4:
                i = R.string.settings_notify_when_available;
                i2 = 1527627707;
                break;
            case 5:
                i = R.string.settings_notify_3h_after;
                i2 = 1527630773;
                break;
            case 6:
                i = R.string.settings_notify_1d_after;
                i2 = 1527633621;
                break;
            default:
                throw q8k.g(1527614620, uu5Var, false);
        }
        return cg5.l(uu5Var, i2, i, uu5Var, false);
    }

    public static boolean z(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }
}
