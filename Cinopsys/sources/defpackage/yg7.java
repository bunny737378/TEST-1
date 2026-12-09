package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import com.cinopsys.movieshows.R;
import com.cinopsys.movieshows.data.worker.LocalBackupWorker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public abstract class yg7 {
    public static jw6 a;
    public static jw6 b;
    public static jw6 c;
    public static jw6 d;
    public static jw6 e;
    public static jw6 f;

    public static final int A(float f2, w04 w04Var) {
        if (Math.abs(f2) < w04Var.y0(400.0f)) {
            return 0;
        }
        return f2 > 0.0f ? 1 : 2;
    }

    public static void B(Context context) {
        context.getClass();
        gck gckVarE = gck.e(context);
        gckVarE.getClass();
        gckVarE.a("local_backup");
        LocalBackupWorker.k.getClass();
    }

    public static final boolean C(Map map, Map.Entry entry) {
        map.getClass();
        Object obj = map.get(entry.getKey());
        if (obj != null) {
            return obj.equals(entry.getValue());
        }
        return entry.getValue() == null && map.containsKey(entry.getKey());
    }

    public static final umd D(pq6 pq6Var, ss7 ss7Var, String str, Bundle bundle) {
        tmd tmdVar;
        pq6Var.getClass();
        ss7Var.getClass();
        Bundle bundleO = pq6Var.o(str);
        if (bundleO != null) {
            bundle = bundleO;
        }
        if (bundle == null) {
            tmdVar = new tmd();
        } else {
            ClassLoader classLoader = tmd.class.getClassLoader();
            classLoader.getClass();
            bundle.setClassLoader(classLoader);
            zi8 zi8Var = new zi8(bundle.size());
            for (String str2 : bundle.keySet()) {
                str2.getClass();
                zi8Var.put(str2, bundle.get(str2));
            }
            tmdVar = new tmd(zi8Var.b());
        }
        umd umdVar = new umd(str, tmdVar);
        umdVar.g(pq6Var, ss7Var);
        f0(pq6Var, ss7Var);
        return umdVar;
    }

    public static final Object E(hb7 hb7Var, id7 id7Var, qyc qycVar) {
        hb7Var.getClass();
        id7Var.getClass();
        up1 up1Var = new up1(new sna(qycVar), ib7.u.f(16384), hb7Var.a);
        try {
            Object objE = new ubg(hb7Var, rq7.OBJ, up1Var, id7Var.e(), null).e(id7Var);
            up1Var.r();
            return objE;
        } finally {
            up1Var.G();
        }
    }

    public static final void F(hb7 hb7Var, id7 id7Var, Object obj, pyc pycVar) {
        hb7Var.getClass();
        id7Var.getClass();
        nal.m(hb7Var, new vjk(pycVar), id7Var, obj);
    }

    public static final jw6 G() {
        jw6 jw6Var = b;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Filled.Lightbulb", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVarI = tb2.i(9.0f, 21.0f);
        q6bVarI.e(0.0f, 0.5f, 0.4f, 1.0f, 1.0f, 1.0f);
        q6bVarI.g(4.0f);
        q6bVarI.e(0.6f, 0.0f, 1.0f, -0.5f, 1.0f, -1.0f);
        q6bVarI.o(-1.0f);
        q6bVarI.h(9.0f, 20.0f);
        q6bVarI.o(1.0f);
        q6bVarI.c();
        q6bVarI.j(12.0f, 2.0f);
        q6bVarI.d(8.1f, 2.0f, 5.0f, 5.1f, 5.0f, 9.0f);
        q6bVarI.e(0.0f, 2.4f, 1.2f, 4.5f, 3.0f, 5.7f);
        q6bVarI.h(8.0f, 17.0f);
        q6bVarI.e(0.0f, 0.5f, 0.4f, 1.0f, 1.0f, 1.0f);
        q6bVarI.g(6.0f);
        q6bVarI.e(0.6f, 0.0f, 1.0f, -0.5f, 1.0f, -1.0f);
        q6bVarI.o(-2.3f);
        q6bVarI.e(1.8f, -1.3f, 3.0f, -3.4f, 3.0f, -5.7f);
        q6bVarI.e(0.0f, -3.9f, -3.1f, -7.0f, -7.0f, -7.0f);
        q6bVarI.c();
        iw6.a(iw6Var, q6bVarI.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        b = jw6VarB;
        return jw6VarB;
    }

    public static final int H(wn7 wn7Var) {
        return (int) (wn7Var.r == dsa.q ? wn7Var.i() & 4294967295L : wn7Var.i() >> 32);
    }

    public static final boolean I(String str) {
        String lowerCase;
        String string;
        if (str == null || (string = xcg.y1(str).toString()) == null) {
            lowerCase = null;
        } else {
            lowerCase = string.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        }
        if (lowerCase == null) {
            return false;
        }
        int iHashCode = lowerCase.hashCode();
        if (iHashCode == -1130967641) {
            return lowerCase.equals("active_patron");
        }
        if (iHashCode != 111277) {
            return iHashCode == 116765 && lowerCase.equals("vip");
        }
        return lowerCase.equals("pro");
    }

    public static final int J(yk7 yk7Var, dsa dsaVar) {
        return dsaVar == dsa.q ? yk7Var.x : yk7Var.y;
    }

    public static sa3 K(v4b v4bVar, CharSequence charSequence, sa3 sa3Var) throws n4b {
        String string;
        charSequence.getClass();
        sa3Var.getClass();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayListR = bn1.R(new q4b(sa3Var, v4bVar, 0));
        while (true) {
            q4b q4bVar = (q4b) vl2.B0(arrayListR);
            if (q4bVar != null) {
                sa3 sa3Var2 = (sa3) q4bVar.a.a();
                int iIntValue = q4bVar.c;
                v4b v4bVar2 = q4bVar.b;
                List list = v4bVar2.a;
                List list2 = v4bVar2.b;
                int size = list.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        if (!list2.isEmpty()) {
                            int size2 = list2.size() - 1;
                            if (size2 < 0) {
                                break;
                            }
                            while (true) {
                                int i2 = size2 - 1;
                                arrayListR.add(new q4b(sa3Var2, (v4b) list2.get(size2), iIntValue));
                                if (i2 >= 0) {
                                    size2 = i2;
                                }
                            }
                        } else {
                            if (iIntValue != charSequence.length()) {
                                arrayList.add(new m4b(iIntValue, bi.z));
                                break;
                            }
                            return sa3Var2;
                        }
                    } else {
                        Object objA = ((u4b) v4bVar2.a.get(i)).a(sa3Var2, charSequence, iIntValue);
                        if (!(objA instanceof Integer)) {
                            if (objA instanceof m4b) {
                                arrayList.add((m4b) objA);
                                break;
                            }
                            qp3.i("Unexpected parse result: ", objA);
                            return null;
                        }
                        iIntValue = ((Number) objA).intValue();
                        i++;
                    }
                }
            } else {
                if (arrayList.size() > 1) {
                    ul2.w0(arrayList, new c49((byte) 13));
                }
                if (arrayList.size() == 1) {
                    string = "Position " + ((m4b) arrayList.get(0)).a + ": " + ((String) ((m4b) arrayList.get(0)).b.b());
                } else {
                    StringBuilder sb = new StringBuilder(arrayList.size() * 33);
                    ql2.Q0(arrayList, sb, ", ", new wva((byte) 9), 56);
                    string = sb.toString();
                }
                throw new n4b(string);
            }
        }
    }

    public static int L(mh7 mh7Var, og8 og8Var, sa9 sa9Var, int i) {
        return mh7Var.c(new k77(og8Var, og8Var.getLayoutDirection()), new fx3(sa9Var, db9.t, eb9.t, (byte) 1), h63.b(0, i, 0, 0, 13)).a();
    }

    public static int M(mh7 mh7Var, og8 og8Var, sa9 sa9Var, int i) {
        return mh7Var.c(new k77(og8Var, og8Var.getLayoutDirection()), new fx3(sa9Var, db9.t, eb9.q, (byte) 1), h63.b(0, 0, 0, i, 7)).b();
    }

    public static int N(mh7 mh7Var, og8 og8Var, sa9 sa9Var, int i) {
        return mh7Var.c(new k77(og8Var, og8Var.getLayoutDirection()), new fx3(sa9Var, db9.q, eb9.t, (byte) 1), h63.b(0, i, 0, 0, 13)).a();
    }

    public static int O(mh7 mh7Var, og8 og8Var, sa9 sa9Var, int i) {
        return mh7Var.c(new k77(og8Var, og8Var.getLayoutDirection()), new fx3(sa9Var, db9.q, eb9.q, (byte) 1), h63.b(0, 0, 0, i, 7)).b();
    }

    public static ym8 P(int i, String str) {
        vm8 vm8Var = new vm8(new ca9(Integer.valueOf(i)), null, null);
        if (str == null || xcg.X0(str)) {
            str = null;
        }
        return new ym8(vm8Var, (vm8) null, str, 2);
    }

    public static final String Q(int i, uu5 uu5Var, String str) {
        boolean z = (((i & 14) ^ 6) > 4 && uu5Var.g(str)) || (i & 6) == 4;
        Object objT = uu5Var.T();
        if (z || objT == a13.a) {
            objT = str != null ? cz1.u0(str) : null;
            uu5Var.t0(objT);
        }
        String str2 = (String) objT;
        if (str2 == null) {
            uu5Var.i0(590907981);
            uu5Var.r(false);
            return null;
        }
        uu5Var.i0(590907982);
        String strE0 = ual.e0(R.string.subtitle_hidden_on, new Object[]{str2}, uu5Var);
        uu5Var.r(false);
        return strE0;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0044  */
    /* JADX WARN: Code duplicated, block: B:18:0x0058 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x0059  */
    /* JADX WARN: Code duplicated, block: B:22:0x0060  */
    /* JADX WARN: Code duplicated, block: B:24:0x0066  */
    /* JADX WARN: Code duplicated, block: B:26:0x0069  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0059 -> B:20:0x005c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object R(int r7, defpackage.gt5[] r8, defpackage.la3 r9) {
        /*
            boolean r0 = r9 instanceof defpackage.kp9
            if (r0 == 0) goto L13
            r0 = r9
            kp9 r0 = (defpackage.kp9) r0
            int r1 = r0.A
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.A = r1
            goto L18
        L13:
            kp9 r0 = new kp9
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.z
            int r1 = r0.A
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L39
            if (r1 != r3) goto L33
            int r7 = r0.x
            int r8 = r0.w
            int r1 = r0.v
            java.lang.Object[] r4 = r0.y
            gt5[] r4 = (defpackage.gt5[]) r4
            defpackage.d26.N(r9)
            r6 = r1
            r1 = r8
            r8 = r6
            goto L5c
        L33:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r7)
            return r2
        L39:
            defpackage.d26.N(r9)
            int r9 = r8.length
            r1 = 0
            r6 = r8
            r8 = r7
            r7 = r9
            r9 = r6
        L42:
            if (r1 >= r7) goto L76
            r4 = r9[r1]
            r0.y = r9
            r0.v = r8
            r0.w = r1
            r0.x = r7
            r0.A = r3
            java.lang.Object r4 = r4.j(r0)
            jc3 r5 = defpackage.jc3.q
            if (r4 != r5) goto L59
            return r5
        L59:
            r6 = r4
            r4 = r9
            r9 = r6
        L5c:
            java.lang.Integer r9 = (java.lang.Integer) r9
            if (r9 == 0) goto L73
            int r5 = r9.intValue()
            if (r5 != r8) goto L67
            r9 = r2
        L67:
            if (r9 == 0) goto L73
            int r7 = r9.intValue()
            java.lang.Integer r8 = new java.lang.Integer
            r8.<init>(r7)
            return r8
        L73:
            int r1 = r1 + r3
            r9 = r4
            goto L42
        L76:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yg7.R(int, gt5[], la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0091 A[FALL_THROUGH] */
    public static boolean S(bod bodVar) {
        char cJ;
        if (bodVar.d()) {
            if (!bodVar.h('<')) {
                int i = 0;
                boolean z = true;
                while (bodVar.d()) {
                    char cJ2 = bodVar.j();
                    if (cJ2 != ' ') {
                        if (cJ2 == '\\') {
                            bodVar.g();
                            char cJ3 = bodVar.j();
                            switch (cJ3) {
                                default:
                                    switch (cJ3) {
                                        default:
                                            switch (cJ3) {
                                                case '[':
                                                case '\\':
                                                case ']':
                                                case '^':
                                                case '_':
                                                case '`':
                                                    break;
                                                default:
                                                    switch (cJ3) {
                                                        case '{':
                                                        case '|':
                                                        case '}':
                                                        case '~':
                                                            break;
                                                        default:
                                                            continue;
                                                    }
                                                    break;
                                            }
                                        case ':':
                                        case ';':
                                        case '<':
                                        case '=':
                                        case '>':
                                        case '?':
                                        case '@':
                                            bodVar.g();
                                            break;
                                    }
                                case '!':
                                case '\"':
                                case '#':
                                case '$':
                                case '%':
                                case '&':
                                case '\'':
                                case '(':
                                case ')':
                                case '*':
                                case '+':
                                case ',':
                                case '-':
                                case '.':
                                case '/':
                                    bodVar.g();
                                    break;
                            }
                        } else if (cJ2 == '(') {
                            i++;
                            if (i <= 32) {
                                bodVar.g();
                            }
                        } else if (cJ2 != ')') {
                            if (!Character.isISOControl(cJ2)) {
                                bodVar.g();
                            }
                        } else {
                            if (i == 0) {
                                return true;
                            }
                            i--;
                            bodVar.g();
                        }
                        z = false;
                    }
                    return !z;
                }
                return true;
            }
            while (bodVar.d() && (cJ = bodVar.j()) != '\n' && cJ != '<') {
                if (cJ == '>') {
                    bodVar.g();
                    return true;
                }
                if (cJ == '\\') {
                    bodVar.g();
                    char cJ4 = bodVar.j();
                    switch (cJ4) {
                        case '!':
                        case '\"':
                        case '#':
                        case '$':
                        case '%':
                        case '&':
                        case '\'':
                        case '(':
                        case ')':
                        case '*':
                        case '+':
                        case ',':
                        case '-':
                        case '.':
                        case '/':
                            bodVar.g();
                            break;
                        default:
                            switch (cJ4) {
                                case ':':
                                case ';':
                                case '<':
                                case '=':
                                case '>':
                                case '?':
                                case '@':
                                    bodVar.g();
                                    break;
                                default:
                                    switch (cJ4) {
                                        case '[':
                                        case '\\':
                                        case ']':
                                        case '^':
                                        case '_':
                                        case '`':
                                            bodVar.g();
                                            break;
                                        default:
                                            switch (cJ4) {
                                                case '{':
                                                case '|':
                                                case '}':
                                                case '~':
                                                    break;
                                                default:
                                                    continue;
                                            }
                                            bodVar.g();
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                } else {
                    bodVar.g();
                }
            }
        }
        return false;
    }

    public static boolean T(bod bodVar) {
        while (bodVar.d()) {
            switch (bodVar.j()) {
                case '[':
                    return false;
                case '\\':
                    bodVar.g();
                    char cJ = bodVar.j();
                    switch (cJ) {
                        case '!':
                        case '\"':
                        case '#':
                        case '$':
                        case '%':
                        case '&':
                        case '\'':
                        case '(':
                        case ')':
                        case '*':
                        case '+':
                        case ',':
                        case '-':
                        case '.':
                        case '/':
                            bodVar.g();
                            break;
                        default:
                            switch (cJ) {
                                case ':':
                                case ';':
                                case '<':
                                case '=':
                                case '>':
                                case '?':
                                case '@':
                                    bodVar.g();
                                    break;
                                default:
                                    switch (cJ) {
                                        case '[':
                                        case '\\':
                                        case ']':
                                        case '^':
                                        case '_':
                                        case '`':
                                            bodVar.g();
                                            break;
                                        default:
                                            switch (cJ) {
                                                case '{':
                                                case '|':
                                                case '}':
                                                case '~':
                                                    break;
                                                default:
                                                    continue;
                                            }
                                            bodVar.g();
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
                case ']':
                    return true;
                default:
                    bodVar.g();
                    break;
            }
        }
        return true;
    }

    public static boolean U(bod bodVar, char c2) {
        while (bodVar.d()) {
            char cJ = bodVar.j();
            if (cJ == '\\') {
                bodVar.g();
                char cJ2 = bodVar.j();
                switch (cJ2) {
                    case '!':
                    case '\"':
                    case '#':
                    case '$':
                    case '%':
                    case '&':
                    case '\'':
                    case '(':
                    case ')':
                    case '*':
                    case '+':
                    case ',':
                    case '-':
                    case '.':
                    case '/':
                        bodVar.g();
                        break;
                    default:
                        switch (cJ2) {
                            case ':':
                            case ';':
                            case '<':
                            case '=':
                            case '>':
                            case '?':
                            case '@':
                                bodVar.g();
                                break;
                            default:
                                switch (cJ2) {
                                    case '[':
                                    case '\\':
                                    case ']':
                                    case '^':
                                    case '_':
                                    case '`':
                                        bodVar.g();
                                        break;
                                    default:
                                        switch (cJ2) {
                                            case '{':
                                            case '|':
                                            case '}':
                                            case '~':
                                                break;
                                            default:
                                                continue;
                                        }
                                        bodVar.g();
                                        break;
                                }
                                break;
                        }
                        break;
                }
            } else {
                if (cJ == c2) {
                    return true;
                }
                if (c2 == ')' && cJ == '(') {
                    return false;
                }
                bodVar.g();
            }
        }
        return true;
    }

    public static void V(Context context, i41 i41Var, x05 x05Var) {
        long j;
        context.getClass();
        i41Var.getClass();
        x05Var.getClass();
        int iOrdinal = i41Var.ordinal();
        if (iOrdinal == 0) {
            j = 1;
        } else if (iOrdinal == 1) {
            j = 7;
        } else {
            if (iOrdinal != 2) {
                qp3.c();
                return;
            }
            j = 30;
        }
        ncb ncbVar = (ncb) ((mcb) new mcb(LocalBackupWorker.class, j, TimeUnit.DAYS).g(1L, TimeUnit.HOURS)).b();
        gck gckVarE = gck.e(context);
        gckVarE.getClass();
        gckVarE.c("local_backup", x05Var, ncbVar);
        ef8 ef8Var = LocalBackupWorker.k;
        x05Var.toString();
        ef8Var.getClass();
    }

    public static n49 W(wh9 wh9Var, int i, Integer num, Integer num2, double d2) {
        wh9Var.getClass();
        int iOrdinal = wh9Var.ordinal();
        if (iOrdinal == 0) {
            return new n49(new vm8(new ca9(Integer.valueOf(i)), null, null), (vm8) null, Float.valueOf((float) d2), 2);
        }
        if (iOrdinal == 1 || iOrdinal == 3) {
            return new n49((vm8) null, new vm8(new ca9(Integer.valueOf(i)), num, num2), Float.valueOf((float) d2), 1);
        }
        return null;
    }

    public static n49 X(vtg vtgVar) {
        vtgVar.getClass();
        Integer numH0 = edg.H0(vtgVar.d);
        if (numH0 == null) {
            return null;
        }
        return W(vtgVar.c, numH0.intValue(), vtgVar.e, vtgVar.f, 0.0d);
    }

    public static ym8 Y(int i, String str) {
        vm8 vm8Var = new vm8(new ca9(Integer.valueOf(i)), null, null);
        if (str == null || xcg.X0(str)) {
            str = null;
        }
        return new ym8((vm8) null, vm8Var, str, 1);
    }

    public static boolean Z(Integer num, Integer num2, k3b k3bVar) {
        if (num == null || num2 == null) {
            return false;
        }
        return e77.i(k3bVar, new k3b(num, num2));
    }

    public static final void a(String str, boolean z, et5 et5Var, et5 et5Var2, uu5 uu5Var, int i) {
        int i2;
        Object obj;
        uu5Var.k0(1235342763);
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.h(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.i(et5Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            obj = et5Var2;
            i2 |= uu5Var.i(obj) ? 2048 : 1024;
        } else {
            obj = et5Var2;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            boolean z2 = ((i2 & 112) == 32) | ((i2 & 896) == 256);
            Object objT = uu5Var.T();
            if (z2 || objT == a13.a) {
                objT = new k20((byte) 9, et5Var, z);
                uu5Var.t0(objT);
            }
            qf2.a((et5) objT, null, null, 0L, null, null, null, ul8.N(-2019886716, new w52((Object) str, z, (Object) et5Var, obj, (byte) 3), uu5Var), uu5Var, 12582912, 126);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new sg2((Object) str, z, (Object) et5Var, (Object) et5Var2, i, (byte) 4);
        }
    }

    public static final long a0(long j, long j2) {
        if (!e6h.d(j2)) {
            ds.i(lra.p("The multiplier must be in em, but was ", e6h.e(j2), "."));
            return 0L;
        }
        if (e6h.d(j)) {
            ds.r(lra.p("Cannot convert Em to Px when style.fontSize is Em (", e6h.e(j2), "). Please declare the style.fontSize with Sp units instead."));
            return 0L;
        }
        long j3 = j & 1095216660480L;
        if (j3 != 0) {
            float fC = e6h.c(j2);
            qt.f(j);
            return qt.M(e6h.c(j) * fC, j3);
        }
        long jD = qt.D(14);
        float fC2 = e6h.c(j2);
        qt.f(jD);
        return qt.M(e6h.c(jD) * fC2, 1095216660480L & jD);
    }

    public static final void b(final qw7 qw7Var, final boolean z, uu5 uu5Var, final int i) {
        int i2;
        final byte b2;
        boolean z2;
        String strL;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(868200777);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? uu5Var2.g(qw7Var) : uu5Var2.i(qw7Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var2.h(z) ? 32 : 16;
        }
        final byte b3 = 0;
        if (uu5Var2.Y(i2 & 1, (i2 & 19) != 18)) {
            zk4 zk4Var = sl8.a;
            long j = ((pl8) uu5Var2.k(zk4Var)).a.s;
            uu5Var2.i0(1117295731);
            pw7 pw7VarW = bn1.w();
            boolean z3 = qw7Var.d;
            int i3 = qw7Var.i;
            if (z3 && z) {
                uu5Var2.i0(-652067740);
                pw7VarW.add(ual.d0(R.string.private_label, uu5Var2));
            } else {
                uu5Var2.i0(1260777865);
            }
            uu5Var2.r(false);
            String str = qw7Var.f;
            if (str != null) {
                pw7VarW.add(str);
            }
            pw7 pw7VarN = bn1.n(pw7VarW);
            uu5Var2.r(false);
            String strR0 = ql2.R0(pw7VarN, " · ", null, null, null, 62);
            if (strR0.length() == 0 && !z3 && i3 == 0) {
                f0d f0dVarW = uu5Var2.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: o38
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            byte b4 = b3;
                            woi woiVar = woi.a;
                            int i4 = i;
                            boolean z4 = z;
                            qw7 qw7Var2 = qw7Var;
                            uu5 uu5Var3 = (uu5) obj;
                            ((Integer) obj2).getClass();
                            int i5 = i4 | 1;
                            switch (b4) {
                                case 0:
                                    yg7.b(qw7Var2, z4, uu5Var3, nal.K(i5));
                                    break;
                                default:
                                    yg7.b(qw7Var2, z4, uu5Var3, nal.K(i5));
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    return;
                }
                return;
            }
            xhd xhdVarA = uhd.a(new ee0(3.0f, true, new ds()), xe8.E, uu5Var2, 54);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF0 = v7h.f0(uu5Var2, pr9Var);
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
            if (z3) {
                uu5Var2.i0(-954678368);
                jw6 jw6VarQ = uh7.Q();
                if (z) {
                    uu5Var2.i0(-954574984);
                    z2 = false;
                    uu5Var2.r(false);
                    strL = null;
                } else {
                    z2 = false;
                    strL = cg5.l(uu5Var2, -1693360373, R.string.private_label, uu5Var2, false);
                }
                rs6.a(jw6VarQ, strL, ttf.p(pr9Var, 12.0f), j, uu5Var2, 384, 0);
                j = j;
                uu5Var2.r(z2);
            } else {
                z2 = false;
                uu5Var2.i0(-954425315);
                uu5Var2.r(false);
            }
            r4h.b(strR0, new xj7(1.0f, z2), j, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.l, uu5Var, 0, 24960, 110584);
            uu5Var2 = uu5Var;
            if (i3 > 0) {
                uu5Var2.i0(-954130288);
                r4h.b(" · ", null, j, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.l, uu5Var, 6, 0, 131066);
                uu5Var2 = uu5Var;
                wj7.k(i3, 0, uu5Var2, null);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(-953994787);
                uu5Var2.r(false);
            }
            b2 = 1;
            uu5Var2.r(true);
        } else {
            b2 = 1;
            uu5Var2.b0();
        }
        f0d f0dVarW2 = uu5Var2.w();
        if (f0dVarW2 != null) {
            f0dVarW2.d = new ut5() { // from class: o38
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    byte b4 = b2;
                    woi woiVar = woi.a;
                    int i4 = i;
                    boolean z4 = z;
                    qw7 qw7Var2 = qw7Var;
                    uu5 uu5Var3 = (uu5) obj;
                    ((Integer) obj2).getClass();
                    int i5 = i4 | 1;
                    switch (b4) {
                        case 0:
                            yg7.b(qw7Var2, z4, uu5Var3, nal.K(i5));
                            break;
                        default:
                            yg7.b(qw7Var2, z4, uu5Var3, nal.K(i5));
                            break;
                    }
                    return woiVar;
                }
            };
        }
    }

    public static final String b0(ne6 ne6Var) {
        ne6Var.getClass();
        String str = ne6Var.i;
        String str2 = ne6Var.e;
        if (e77.i(ne6Var.d, "movie")) {
            return bjb.p("movie_", str2);
        }
        if (str == null) {
            return bjb.p("episode_", str2);
        }
        return ne6Var.a() ? bjb.p("film_", str) : bjb.p("show_", str);
    }

    public static final void c(et5 et5Var, et5 et5Var2, uu5 uu5Var, int i) {
        uu5Var.k0(-1998256154);
        int i2 = (uu5Var.i(et5Var2) ? 32 : 16) | i;
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            qf2.a(et5Var, null, null, 0L, null, null, null, ul8.N(1662767533, new k08(et5Var, (qt5) et5Var2, (byte) 10), uu5Var), uu5Var, 12582918, 126);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ra0((byte) 4, i, et5Var, et5Var2);
        }
    }

    public static final String c0(rvb rvbVar) {
        String str = rvbVar.l ? "show" : "movie";
        Object obj = rvbVar.i;
        if (obj == null) {
            obj = rvbVar.a;
        }
        return str + ":" + obj;
    }

    public static final void d(int i, uu5 uu5Var, sr9 sr9Var) {
        uu5 uu5Var2;
        uu5Var.k0(-1377441182);
        int i2 = (uu5Var.g(sr9Var) ? 4 : 2) | i;
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            zk4 zk4Var = sl8.a;
            long j = ((pl8) uu5Var.k(zk4Var)).a.q;
            z3g z3gVar = new z3g(8.0f, 8.0f, 8.0f, 8.0f);
            sr9 sr9VarD = ual.d(v76.w(dtk.g(sr9Var, z3gVar), rn3.u(wl2.c(0.09f, j), ((pl8) uu5Var.k(zk4Var)).a.I), qt.e), 1.0f, wl2.c(0.16f, j), z3gVar);
            wa9 wa9VarC = tn1.c(xe8.y, false);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarD);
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
            uu5Var2 = uu5Var;
            rs6.a(k2a.E(), null, ttf.p(pr9.q, 20.0f), ((pl8) uu5Var.k(zk4Var)).a.s, uu5Var2, 48, 0);
            uu5Var2.r(true);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new db(sr9Var, i, (byte) 8);
        }
    }

    public static final nv9 d0(qh9 qh9Var) {
        return new nv9(qh9Var.a, qh9Var.c, qh9Var.d, qh9Var.e, qh9Var.f, bn1.P(qh9Var.g), qh9Var.h, null, qh9Var.k, null, null, qh9Var.n, mp4.q, qh9Var.l, null, null, null, null, null, null, null, qh9Var.j, null, null, null, null, null, null, 265289728);
    }

    /* JADX WARN: Code duplicated, block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x0076  */
    /* JADX WARN: Code duplicated, block: B:42:0x0078  */
    /* JADX WARN: Code duplicated, block: B:45:0x0081 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x0083  */
    /* JADX WARN: Code duplicated, block: B:47:0x0085  */
    /* JADX WARN: Code duplicated, block: B:50:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:51:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:59:0x012e  */
    /* JADX WARN: Code duplicated, block: B:60:0x0132  */
    /* JADX WARN: Code duplicated, block: B:63:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:64:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:70:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:73:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:74:0x020e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x0210  */
    /* JADX WARN: Code duplicated, block: B:77:0x023f  */
    /* JADX WARN: Code duplicated, block: B:78:0x0243  */
    /* JADX WARN: Code duplicated, block: B:81:0x0256  */
    /* JADX WARN: Code duplicated, block: B:82:0x0285  */
    /* JADX WARN: Code duplicated, block: B:85:0x02da  */
    /* JADX WARN: Code duplicated, block: B:86:0x0320  */
    /* JADX WARN: Code duplicated, block: B:88:0x0332  */
    /* JADX WARN: Code duplicated, block: B:91:0x0348  */
    /* JADX WARN: Code duplicated, block: B:93:0x0352  */
    /* JADX WARN: Code duplicated, block: B:95:0x0365  */
    /* JADX WARN: Code duplicated, block: B:98:0x036f  */
    public static final void e(int i, int i2, et5 et5Var, et5 et5Var2, uu5 uu5Var, qw7 qw7Var, sr9 sr9Var) {
        int i3;
        et5 et5Var3;
        et5 et5Var4;
        boolean z;
        et5 et5Var5;
        f0d f0dVarW;
        et5 et5Var6;
        l76 l76Var;
        boolean zI;
        Object objT;
        et5 et5Var7;
        int i4;
        boolean z2;
        za7 za7Var;
        e00 e00Var;
        e00 e00Var2;
        e00 e00Var3;
        e00 e00Var4;
        pr9 pr9Var;
        int i5;
        String str;
        String str2;
        int i6;
        sr9 sr9Var2;
        boolean z3;
        boolean z4;
        n58 n58Var;
        uu5 uu5Var2 = uu5Var;
        qw7 qw7Var2 = qw7Var;
        int i7 = qw7Var2.i;
        String str3 = qw7Var2.j;
        et5Var.getClass();
        uu5Var2.k0(-1858144736);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? uu5Var.g(qw7Var) : uu5Var.i(qw7Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            et5Var3 = et5Var;
            i3 |= uu5Var2.i(et5Var3) ? 32 : 16;
        } else {
            et5Var3 = et5Var;
        }
        if ((i & 384) == 0) {
            i3 |= uu5Var2.g(sr9Var) ? 256 : 128;
        }
        int i8 = i2 & 8;
        if (i8 == 0) {
            if ((i & 3072) == 0) {
                et5Var4 = et5Var2;
                i3 |= uu5Var2.i(et5Var4) ? 2048 : 1024;
            }
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var2.Y(i3 & 1, z)) {
                if (i8 != 0) {
                    et5Var6 = null;
                } else {
                    et5Var6 = et5Var4;
                }
                z3g z3gVar = new z3g(12.0f, 12.0f, 12.0f, 12.0f);
                l76Var = (l76) uu5Var2.k(x13.h);
                k3b k3bVarD0 = qgl.d0(0, 1, uu5Var2);
                c3a c3aVar = (c3a) k3bVarD0.q;
                sr9 sr9Var3 = (sr9) k3bVarD0.t;
                long j = akd.n(uu5Var2).I;
                sr9 sr9VarG = dtk.g(sr9Var.K(sr9Var3), z3gVar);
                dl6 dl6Var = qt.e;
                sr9 sr9VarW = v76.w(sr9VarG, j, dl6Var);
                tz6 tz6Var = (tz6) uu5Var2.k(pz6.a);
                if (et5Var6 == null) {
                    uu5Var2.i0(1844374268);
                    i4 = 0;
                    uu5Var2.r(false);
                    et5Var7 = null;
                } else {
                    uu5Var2.i0(1844374269);
                    zI = uu5Var2.i(l76Var) | uu5Var2.g(et5Var6);
                    objT = uu5Var2.T();
                    if (zI || objT == a13.a) {
                        objT = new vg0(l76Var, et5Var6, (byte) 10);
                        uu5Var2.t0(objT);
                    }
                    et5Var7 = (et5) objT;
                    i4 = 0;
                    uu5Var2.r(false);
                }
                et5 et5Var8 = et5Var6;
                sr9 sr9VarR = ayc.r(sr9VarW, c3aVar, tz6Var, false, null, null, et5Var7, et5Var3, 444);
                be0 be0Var = jn4.c;
                pg1 pg1Var = xe8.G;
                bo2 bo2VarA = zn2.a(be0Var, pg1Var, uu5Var2, i4);
                int iHashCode = Long.hashCode(uu5Var2.U);
                scb scbVarM = uu5Var2.m();
                sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarR);
                u03.d.getClass();
                uu5Var2.m0();
                z2 = uu5Var2.T;
                za7Var = ci7.l0;
                if (z2) {
                    uu5Var2.l(za7Var);
                } else {
                    uu5Var2.w0();
                }
                e00Var = akd.y;
                tl8.P(e00Var, uu5Var2, bo2VarA);
                e00Var2 = akd.x;
                tl8.P(e00Var2, uu5Var2, scbVarM);
                Integer numValueOf = Integer.valueOf(iHashCode);
                e00Var3 = akd.z;
                tl8.P(e00Var3, uu5Var2, numValueOf);
                tl8.K(uu5Var2);
                e00Var4 = akd.w;
                tl8.P(e00Var4, uu5Var2, sr9VarF0);
                pr9Var = pr9.q;
                int i9 = i3;
                qt.a(leg.F0(v76.w(ttf.f(pr9Var, 1.0f), akd.n(uu5Var2).F, dl6Var), 8.0f), null, ul8.N(624645332, new t6((Object) qw7Var2, (byte) 21), uu5Var2), uu5Var2, 3072, 6);
                sr9 sr9VarG0 = leg.G0(ttf.f(pr9Var, 1.0f), 10.0f, 8.0f);
                bo2 bo2VarA2 = zn2.a(new ee0(2.0f, true, new ds()), pg1Var, uu5Var2, 6);
                int iHashCode2 = Long.hashCode(uu5Var2.U);
                scb scbVarM2 = uu5Var2.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarG0);
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(za7Var);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(e00Var, uu5Var2, bo2VarA2);
                tl8.P(e00Var2, uu5Var2, scbVarM2);
                tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
                tl8.P(e00Var4, uu5Var2, sr9VarF1);
                i5 = i9 & 14;
                g(qw7Var, akd.o(uu5Var2).i, 2, uu5Var2, i5 | 384, 0);
                str = qw7Var.e;
                if (str != null || xcg.X0(str)) {
                    str2 = null;
                } else {
                    str2 = str;
                }
                if (str3 != null) {
                    uu5Var2.i0(1571754877);
                    i(48, uu5Var2, str3);
                    z3 = false;
                    uu5Var2.r(false);
                    qw7Var2 = qw7Var;
                    i6 = 48;
                    sr9Var2 = null;
                } else if (str2 != null) {
                    uu5Var2.i0(1479872037);
                    xhd xhdVarA = uhd.a(new ee0(3.0f, true, new ds()), xe8.E, uu5Var2, 54);
                    int iHashCode3 = Long.hashCode(uu5Var2.U);
                    scb scbVarM3 = uu5Var2.m();
                    sr9 sr9VarF2 = v7h.f0(uu5Var2, pr9Var);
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
                    if (qw7Var.d) {
                        uu5Var2.i0(-1653190478);
                        i6 = 48;
                        qw7Var2 = qw7Var;
                        rs6.a(uh7.Q(), ual.d0(R.string.private_label, uu5Var2), ttf.p(pr9Var, 12.0f), akd.n(uu5Var2).s, uu5Var2, 384, 0);
                        uu5Var2 = uu5Var2;
                        z4 = false;
                        uu5Var2.r(false);
                    } else {
                        qw7Var2 = qw7Var;
                        i6 = 48;
                        z4 = false;
                        uu5Var2.i0(-1652860173);
                        uu5Var2.r(false);
                    }
                    r4h.b(ual.e0(R.string.list_by_user, new Object[]{str2}, uu5Var2), new xj7(1.0f, z4), akd.n(uu5Var2).s, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, akd.o(uu5Var2).l, uu5Var, 0, 24960, 110584);
                    uu5Var2 = uu5Var;
                    if (i7 > 0) {
                        uu5Var2.i0(-1652379363);
                        r4h.b(" · ", null, akd.n(uu5Var2).s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var2).l, uu5Var, 6, 0, 131066);
                        uu5Var2 = uu5Var;
                        sr9Var2 = null;
                        z3 = false;
                        wj7.k(i7, 0, uu5Var2, null);
                        uu5Var2.r(false);
                    } else {
                        sr9Var2 = null;
                        z3 = false;
                        uu5Var2.i0(-1652173709);
                        uu5Var2.r(false);
                    }
                    uu5Var2.r(true);
                    uu5Var2.r(z3);
                } else {
                    qw7Var2 = qw7Var;
                    i6 = 48;
                    sr9Var2 = null;
                    z3 = false;
                    uu5Var2.i0(1571797275);
                    b(qw7Var2, false, uu5Var2, i5 | 48);
                    uu5Var2.r(false);
                }
                n58Var = qw7Var2.k;
                if (n58Var == null) {
                    uu5Var2.i0(1481155963);
                } else {
                    uu5Var2.i0(1481155964);
                    k2a.c(n58Var, z3, sr9Var2, uu5Var2, i6);
                }
                uu5Var2.r(z3);
                uu5Var2.r(true);
                uu5Var2.r(true);
                et5Var5 = et5Var8;
            } else {
                uu5Var2.b0();
                et5Var5 = et5Var4;
            }
            f0dVarW = uu5Var2.w();
            if (f0dVarW != null) {
                f0dVarW.d = new n38(qw7Var2, et5Var, sr9Var, et5Var5, i, i2);
            }
        }
        i3 |= 3072;
        et5Var4 = et5Var2;
        if ((i3 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (uu5Var2.Y(i3 & 1, z)) {
            if (i8 != 0) {
                et5Var6 = null;
            } else {
                et5Var6 = et5Var4;
            }
            z3g z3gVar2 = new z3g(12.0f, 12.0f, 12.0f, 12.0f);
            l76Var = (l76) uu5Var2.k(x13.h);
            k3b k3bVarD1 = qgl.d0(0, 1, uu5Var2);
            c3a c3aVar2 = (c3a) k3bVarD1.q;
            sr9 sr9Var4 = (sr9) k3bVarD1.t;
            long j2 = akd.n(uu5Var2).I;
            sr9 sr9VarG2 = dtk.g(sr9Var.K(sr9Var4), z3gVar2);
            dl6 dl6Var2 = qt.e;
            sr9 sr9VarW2 = v76.w(sr9VarG2, j2, dl6Var2);
            tz6 tz6Var2 = (tz6) uu5Var2.k(pz6.a);
            if (et5Var6 == null) {
                uu5Var2.i0(1844374268);
                i4 = 0;
                uu5Var2.r(false);
                et5Var7 = null;
            } else {
                uu5Var2.i0(1844374269);
                zI = uu5Var2.i(l76Var) | uu5Var2.g(et5Var6);
                objT = uu5Var2.T();
                if (zI) {
                    objT = new vg0(l76Var, et5Var6, (byte) 10);
                    uu5Var2.t0(objT);
                } else {
                    objT = new vg0(l76Var, et5Var6, (byte) 10);
                    uu5Var2.t0(objT);
                }
                et5Var7 = (et5) objT;
                i4 = 0;
                uu5Var2.r(false);
            }
            et5 et5Var9 = et5Var6;
            sr9 sr9VarR2 = ayc.r(sr9VarW2, c3aVar2, tz6Var2, false, null, null, et5Var7, et5Var3, 444);
            be0 be0Var2 = jn4.c;
            pg1 pg1Var2 = xe8.G;
            bo2 bo2VarA3 = zn2.a(be0Var2, pg1Var2, uu5Var2, i4);
            int iHashCode4 = Long.hashCode(uu5Var2.U);
            scb scbVarM4 = uu5Var2.m();
            sr9 sr9VarF3 = v7h.f0(uu5Var2, sr9VarR2);
            u03.d.getClass();
            uu5Var2.m0();
            z2 = uu5Var2.T;
            za7Var = ci7.l0;
            if (z2) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            e00Var = akd.y;
            tl8.P(e00Var, uu5Var2, bo2VarA3);
            e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM4);
            Integer numValueOf2 = Integer.valueOf(iHashCode4);
            e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf2);
            tl8.K(uu5Var2);
            e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF3);
            pr9Var = pr9.q;
            int i10 = i3;
            qt.a(leg.F0(v76.w(ttf.f(pr9Var, 1.0f), akd.n(uu5Var2).F, dl6Var2), 8.0f), null, ul8.N(624645332, new t6((Object) qw7Var2, (byte) 21), uu5Var2), uu5Var2, 3072, 6);
            sr9 sr9VarG1 = leg.G0(ttf.f(pr9Var, 1.0f), 10.0f, 8.0f);
            bo2 bo2VarA4 = zn2.a(new ee0(2.0f, true, new ds()), pg1Var2, uu5Var2, 6);
            int iHashCode5 = Long.hashCode(uu5Var2.U);
            scb scbVarM5 = uu5Var2.m();
            sr9 sr9VarF4 = v7h.f0(uu5Var2, sr9VarG1);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, bo2VarA4);
            tl8.P(e00Var2, uu5Var2, scbVarM5);
            tb2.x(iHashCode5, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF4);
            i5 = i10 & 14;
            g(qw7Var, akd.o(uu5Var2).i, 2, uu5Var2, i5 | 384, 0);
            str = qw7Var.e;
            if (str != null) {
                str2 = null;
            } else {
                str2 = null;
            }
            if (str3 != null) {
                uu5Var2.i0(1571754877);
                i(48, uu5Var2, str3);
                z3 = false;
                uu5Var2.r(false);
                qw7Var2 = qw7Var;
                i6 = 48;
                sr9Var2 = null;
            } else if (str2 != null) {
                uu5Var2.i0(1479872037);
                xhd xhdVarA2 = uhd.a(new ee0(3.0f, true, new ds()), xe8.E, uu5Var2, 54);
                int iHashCode6 = Long.hashCode(uu5Var2.U);
                scb scbVarM6 = uu5Var2.m();
                sr9 sr9VarF5 = v7h.f0(uu5Var2, pr9Var);
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(za7Var);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(e00Var, uu5Var2, xhdVarA2);
                tl8.P(e00Var2, uu5Var2, scbVarM6);
                tb2.x(iHashCode6, uu5Var2, e00Var3, uu5Var2);
                tl8.P(e00Var4, uu5Var2, sr9VarF5);
                if (qw7Var.d) {
                    uu5Var2.i0(-1653190478);
                    i6 = 48;
                    qw7Var2 = qw7Var;
                    rs6.a(uh7.Q(), ual.d0(R.string.private_label, uu5Var2), ttf.p(pr9Var, 12.0f), akd.n(uu5Var2).s, uu5Var2, 384, 0);
                    uu5Var2 = uu5Var2;
                    z4 = false;
                    uu5Var2.r(false);
                } else {
                    qw7Var2 = qw7Var;
                    i6 = 48;
                    z4 = false;
                    uu5Var2.i0(-1652860173);
                    uu5Var2.r(false);
                }
                r4h.b(ual.e0(R.string.list_by_user, new Object[]{str2}, uu5Var2), new xj7(1.0f, z4), akd.n(uu5Var2).s, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, akd.o(uu5Var2).l, uu5Var, 0, 24960, 110584);
                uu5Var2 = uu5Var;
                if (i7 > 0) {
                    uu5Var2.i0(-1652379363);
                    r4h.b(" · ", null, akd.n(uu5Var2).s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var2).l, uu5Var, 6, 0, 131066);
                    uu5Var2 = uu5Var;
                    sr9Var2 = null;
                    z3 = false;
                    wj7.k(i7, 0, uu5Var2, null);
                    uu5Var2.r(false);
                } else {
                    sr9Var2 = null;
                    z3 = false;
                    uu5Var2.i0(-1652173709);
                    uu5Var2.r(false);
                }
                uu5Var2.r(true);
                uu5Var2.r(z3);
            } else {
                qw7Var2 = qw7Var;
                i6 = 48;
                sr9Var2 = null;
                z3 = false;
                uu5Var2.i0(1571797275);
                b(qw7Var2, false, uu5Var2, i5 | 48);
                uu5Var2.r(false);
            }
            n58Var = qw7Var2.k;
            if (n58Var == null) {
                uu5Var2.i0(1481155963);
            } else {
                uu5Var2.i0(1481155964);
                k2a.c(n58Var, z3, sr9Var2, uu5Var2, i6);
            }
            uu5Var2.r(z3);
            uu5Var2.r(true);
            uu5Var2.r(true);
            et5Var5 = et5Var9;
        } else {
            uu5Var2.b0();
            et5Var5 = et5Var4;
        }
        f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new n38(qw7Var2, et5Var, sr9Var, et5Var5, i, i2);
        }
    }

    public static final uoe e0(nu8 nu8Var, String str) {
        Long l;
        nu8Var.getClass();
        str.getClass();
        String str2 = nu8Var.k;
        if (str2 != null) {
            String str3 = !xcg.X0(str2) ? str2 : null;
            if (str3 != null && !str3.equalsIgnoreCase(str) && !nu8Var.n() && (l = nu8Var.a) != null) {
                String strValueOf = String.valueOf(l.longValue());
                String str4 = nu8Var.b;
                if (str4 == null) {
                    str4 = "";
                }
                String str5 = str4;
                String str6 = nu8Var.l;
                String str7 = nu8Var.d;
                String str8 = (str7 == null || xcg.X0(str7)) ? null : str7;
                Integer num = nu8Var.e;
                int iIntValue = num != null ? num.intValue() : 0;
                List list = nu8Var.m;
                if (list == null) {
                    list = mp4.q;
                }
                return new uoe(strValueOf, str5, str3, str3, str6, str8, iIntValue, false, false, list, null, nu8Var.n, 1408);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x032c  */
    /* JADX WARN: Code duplicated, block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x0074  */
    /* JADX WARN: Code duplicated, block: B:42:0x0076  */
    /* JADX WARN: Code duplicated, block: B:45:0x007f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x0081  */
    /* JADX WARN: Code duplicated, block: B:47:0x0084  */
    /* JADX WARN: Code duplicated, block: B:50:0x0096  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:59:0x0115  */
    /* JADX WARN: Code duplicated, block: B:60:0x0119  */
    /* JADX WARN: Code duplicated, block: B:63:0x013e  */
    /* JADX WARN: Code duplicated, block: B:65:0x0142  */
    /* JADX WARN: Code duplicated, block: B:68:0x018d  */
    /* JADX WARN: Code duplicated, block: B:69:0x0191  */
    /* JADX WARN: Code duplicated, block: B:74:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:76:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:77:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:82:0x0235  */
    /* JADX WARN: Code duplicated, block: B:84:0x0238  */
    /* JADX WARN: Code duplicated, block: B:85:0x0243  */
    /* JADX WARN: Code duplicated, block: B:87:0x029c  */
    /* JADX WARN: Code duplicated, block: B:89:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:92:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:93:0x02be  */
    /* JADX WARN: Code duplicated, block: B:96:0x0300  */
    /* JADX WARN: Code duplicated, block: B:97:0x030b  */
    /* JADX WARN: Code duplicated, block: B:99:0x0322  */
    public static final void f(int i, int i2, et5 et5Var, et5 et5Var2, uu5 uu5Var, qw7 qw7Var, sr9 sr9Var) {
        int i3;
        et5 et5Var3;
        sr9 sr9Var2;
        boolean z;
        sr9 sr9Var3;
        f0d f0dVarW;
        sr9 sr9Var4;
        l76 l76Var;
        boolean zI;
        Object objT;
        et5 et5Var4;
        boolean z2;
        za7 za7Var;
        boolean z3;
        String str;
        boolean z4;
        String str2;
        int i4;
        String str3;
        n58 n58Var;
        boolean z5;
        uu5 uu5Var2 = uu5Var;
        qw7 qw7Var2 = qw7Var;
        String str4 = qw7Var2.j;
        et5Var.getClass();
        uu5Var2.k0(-1405208548);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? uu5Var.g(qw7Var) : uu5Var.i(qw7Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            et5Var3 = et5Var;
            i3 |= uu5Var2.i(et5Var3) ? 32 : 16;
        } else {
            et5Var3 = et5Var;
        }
        if ((i & 384) == 0) {
            i3 |= uu5Var2.i(et5Var2) ? 256 : 128;
        }
        int i5 = i2 & 8;
        if (i5 == 0) {
            if ((i & 3072) == 0) {
                sr9Var2 = sr9Var;
                i3 |= uu5Var2.g(sr9Var2) ? 2048 : 1024;
            }
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var2.Y(i3 & 1, z)) {
                if (i5 != 0) {
                    sr9Var4 = pr9.q;
                } else {
                    sr9Var4 = sr9Var2;
                }
                l76Var = (l76) uu5Var2.k(x13.h);
                sr9 sr9VarF = ttf.f(sr9Var4, 1.0f);
                if (et5Var2 == null) {
                    uu5Var2.i0(478738912);
                    uu5Var2.r(false);
                    et5Var4 = null;
                } else {
                    uu5Var2.i0(478738913);
                    zI = uu5Var2.i(l76Var) | uu5Var2.g(et5Var2);
                    objT = uu5Var2.T();
                    if (zI || objT == a13.a) {
                        objT = new vg0(l76Var, et5Var2, (byte) 9);
                        uu5Var2.t0(objT);
                    }
                    et5Var4 = (et5) objT;
                    uu5Var2.r(false);
                }
                sr9 sr9VarG0 = leg.G0(ayc.s(sr9VarF, false, null, null, null, et5Var4, et5Var3, 239), 16.0f, 10.0f);
                xhd xhdVarA = uhd.a(new ee0(14.0f, true, new ds()), xe8.E, uu5Var2, 54);
                int iHashCode = Long.hashCode(uu5Var2.U);
                scb scbVarM = uu5Var2.m();
                sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarG0);
                u03.d.getClass();
                uu5Var2.m0();
                z2 = uu5Var2.T;
                za7Var = ci7.l0;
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
                sr9 sr9Var5 = sr9Var4;
                List list = qw7Var2.b;
                if (str4 != null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                v(list, 56.0f, 112.0f, null, null, z3, uu5Var, 3504);
                uu5Var2 = uu5Var;
                xj7 xj7Var = new xj7(1.0f, true);
                bo2 bo2VarA = zn2.a(new ee0(2.0f, true, new ds()), xe8.G, uu5Var2, 6);
                int iHashCode2 = Long.hashCode(uu5Var2.U);
                scb scbVarM2 = uu5Var2.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var2, xj7Var);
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
                int i6 = i3 & 14;
                g(qw7Var, akd.o(uu5Var2).h, 0, uu5Var2, i6, 4);
                qw7Var2 = qw7Var;
                str = qw7Var2.e;
                if (str != null || xcg.X0(str)) {
                    str = null;
                }
                if (str == null) {
                    uu5Var2.i0(-369184129);
                    uu5Var2.r(false);
                    z4 = false;
                } else {
                    uu5Var2.i0(-369184128);
                    z4 = false;
                    r4h.b(ual.e0(R.string.list_by_user, new Object[]{str}, uu5Var2), null, akd.n(uu5Var2).s, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, akd.o(uu5Var2).l, uu5Var, 0, 24960, 110586);
                    uu5Var2 = uu5Var;
                    uu5Var2.r(false);
                }
                b(qw7Var2, true, uu5Var2, i6 | 48);
                str2 = qw7Var2.g;
                if (str2 != null || xcg.X0(str2)) {
                    str2 = null;
                }
                if (str2 == null) {
                    uu5Var2.i0(-368714758);
                    uu5Var2.r(z4);
                    i4 = 48;
                } else {
                    uu5Var2.i0(-368714757);
                    i4 = 48;
                    r4h.b(str2, null, akd.n(uu5Var2).s, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, akd.o(uu5Var2).l, uu5Var, 0, 24960, 110586);
                    uu5Var2 = uu5Var;
                    uu5Var2.r(z4);
                }
                if (str4 == null) {
                    uu5Var2.i0(-368360025);
                } else {
                    uu5Var2.i0(-368360024);
                    i(i4, uu5Var2, str4);
                }
                uu5Var2.r(z4);
                str3 = qw7Var2.h;
                if (str3 == null) {
                    uu5Var2.i0(-368290368);
                    uu5Var2.r(z4);
                } else {
                    uu5Var2.i0(-368290367);
                    r4h.b(str3, null, akd.n(uu5Var2).A, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var2).o, uu5Var, 0, 0, 131066);
                    uu5Var2 = uu5Var;
                    uu5Var2.r(z4);
                }
                n58Var = qw7Var2.k;
                if (n58Var == null) {
                    uu5Var2.i0(-368035238);
                    uu5Var2.r(z4);
                    z5 = true;
                } else {
                    uu5Var2.i0(-368035237);
                    z5 = true;
                    k2a.c(n58Var, true, null, uu5Var2, i4);
                    uu5Var2.r(z4);
                }
                uu5Var2.r(z5);
                uu5Var2.r(z5);
                sr9Var3 = sr9Var5;
            } else {
                uu5Var2.b0();
                sr9Var3 = sr9Var2;
            }
            f0dVarW = uu5Var2.w();
            if (f0dVarW != null) {
                f0dVarW.d = new n38(qw7Var2, et5Var, et5Var2, sr9Var3, i, i2);
            }
        }
        i3 |= 3072;
        sr9Var2 = sr9Var;
        if ((i3 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (uu5Var2.Y(i3 & 1, z)) {
            if (i5 != 0) {
                sr9Var4 = pr9.q;
            } else {
                sr9Var4 = sr9Var2;
            }
            l76Var = (l76) uu5Var2.k(x13.h);
            sr9 sr9VarF2 = ttf.f(sr9Var4, 1.0f);
            if (et5Var2 == null) {
                uu5Var2.i0(478738912);
                uu5Var2.r(false);
                et5Var4 = null;
            } else {
                uu5Var2.i0(478738913);
                zI = uu5Var2.i(l76Var) | uu5Var2.g(et5Var2);
                objT = uu5Var2.T();
                if (zI) {
                    objT = new vg0(l76Var, et5Var2, (byte) 9);
                    uu5Var2.t0(objT);
                } else {
                    objT = new vg0(l76Var, et5Var2, (byte) 9);
                    uu5Var2.t0(objT);
                }
                et5Var4 = (et5) objT;
                uu5Var2.r(false);
            }
            sr9 sr9VarG1 = leg.G0(ayc.s(sr9VarF2, false, null, null, null, et5Var4, et5Var3, 239), 16.0f, 10.0f);
            xhd xhdVarA2 = uhd.a(new ee0(14.0f, true, new ds()), xe8.E, uu5Var2, 54);
            int iHashCode3 = Long.hashCode(uu5Var2.U);
            scb scbVarM3 = uu5Var2.m();
            sr9 sr9VarF3 = v7h.f0(uu5Var2, sr9VarG1);
            u03.d.getClass();
            uu5Var2.m0();
            z2 = uu5Var2.T;
            za7Var = ci7.l0;
            if (z2) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            e00 e00Var5 = akd.y;
            tl8.P(e00Var5, uu5Var2, xhdVarA2);
            e00 e00Var6 = akd.x;
            tl8.P(e00Var6, uu5Var2, scbVarM3);
            Integer numValueOf2 = Integer.valueOf(iHashCode3);
            e00 e00Var7 = akd.z;
            tl8.P(e00Var7, uu5Var2, numValueOf2);
            tl8.K(uu5Var2);
            e00 e00Var8 = akd.w;
            tl8.P(e00Var8, uu5Var2, sr9VarF3);
            sr9 sr9Var6 = sr9Var4;
            List list2 = qw7Var2.b;
            if (str4 != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            v(list2, 56.0f, 112.0f, null, null, z3, uu5Var, 3504);
            uu5Var2 = uu5Var;
            xj7 xj7Var2 = new xj7(1.0f, true);
            bo2 bo2VarA2 = zn2.a(new ee0(2.0f, true, new ds()), xe8.G, uu5Var2, 6);
            int iHashCode4 = Long.hashCode(uu5Var2.U);
            scb scbVarM4 = uu5Var2.m();
            sr9 sr9VarF4 = v7h.f0(uu5Var2, xj7Var2);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var5, uu5Var2, bo2VarA2);
            tl8.P(e00Var6, uu5Var2, scbVarM4);
            tb2.x(iHashCode4, uu5Var2, e00Var7, uu5Var2);
            tl8.P(e00Var8, uu5Var2, sr9VarF4);
            int i7 = i3 & 14;
            g(qw7Var, akd.o(uu5Var2).h, 0, uu5Var2, i7, 4);
            qw7Var2 = qw7Var;
            str = qw7Var2.e;
            if (str != null) {
                str = null;
            } else {
                str = null;
            }
            if (str == null) {
                uu5Var2.i0(-369184129);
                uu5Var2.r(false);
                z4 = false;
            } else {
                uu5Var2.i0(-369184128);
                z4 = false;
                r4h.b(ual.e0(R.string.list_by_user, new Object[]{str}, uu5Var2), null, akd.n(uu5Var2).s, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, akd.o(uu5Var2).l, uu5Var, 0, 24960, 110586);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            }
            b(qw7Var2, true, uu5Var2, i7 | 48);
            str2 = qw7Var2.g;
            if (str2 != null) {
                str2 = null;
            } else {
                str2 = null;
            }
            if (str2 == null) {
                uu5Var2.i0(-368714758);
                uu5Var2.r(z4);
                i4 = 48;
            } else {
                uu5Var2.i0(-368714757);
                i4 = 48;
                r4h.b(str2, null, akd.n(uu5Var2).s, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, akd.o(uu5Var2).l, uu5Var, 0, 24960, 110586);
                uu5Var2 = uu5Var;
                uu5Var2.r(z4);
            }
            if (str4 == null) {
                uu5Var2.i0(-368360025);
            } else {
                uu5Var2.i0(-368360024);
                i(i4, uu5Var2, str4);
            }
            uu5Var2.r(z4);
            str3 = qw7Var2.h;
            if (str3 == null) {
                uu5Var2.i0(-368290368);
                uu5Var2.r(z4);
            } else {
                uu5Var2.i0(-368290367);
                r4h.b(str3, null, akd.n(uu5Var2).A, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var2).o, uu5Var, 0, 0, 131066);
                uu5Var2 = uu5Var;
                uu5Var2.r(z4);
            }
            n58Var = qw7Var2.k;
            if (n58Var == null) {
                uu5Var2.i0(-368035238);
                uu5Var2.r(z4);
                z5 = true;
            } else {
                uu5Var2.i0(-368035237);
                z5 = true;
                k2a.c(n58Var, true, null, uu5Var2, i4);
                uu5Var2.r(z4);
            }
            uu5Var2.r(z5);
            uu5Var2.r(z5);
            sr9Var3 = sr9Var6;
        } else {
            uu5Var2.b0();
            sr9Var3 = sr9Var2;
        }
        f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new n38(qw7Var2, et5Var, et5Var2, sr9Var3, i, i2);
        }
    }

    public static void f0(pq6 pq6Var, ss7 ss7Var) {
        ds7 ds7Var = ss7Var.i;
        if (ds7Var == ds7.t || ds7Var.compareTo(ds7.v) >= 0) {
            pq6Var.J();
        } else {
            ss7Var.a(new dq7(pq6Var, ss7Var));
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x005c  */
    /* JADX WARN: Code duplicated, block: B:35:0x005e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0067 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x0069  */
    /* JADX WARN: Code duplicated, block: B:40:0x006c  */
    /* JADX WARN: Code duplicated, block: B:43:0x009e  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:50:0x014a  */
    /* JADX WARN: Code duplicated, block: B:53:0x0154  */
    /* JADX WARN: Code duplicated, block: B:55:? A[RETURN, SYNTHETIC] */
    public static final void g(qw7 qw7Var, t5h t5hVar, int i, uu5 uu5Var, int i2, int i3) {
        int i4;
        int i5;
        int i6;
        boolean z;
        int i7;
        f0d f0dVarW;
        int i8;
        pr9 pr9Var;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-196519410);
        if ((i2 & 6) == 0) {
            i4 = ((i2 & 8) == 0 ? uu5Var2.g(qw7Var) : uu5Var2.i(qw7Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= uu5Var2.g(t5hVar) ? 32 : 16;
        }
        int i9 = i3 & 4;
        if (i9 == 0) {
            if ((i2 & 384) == 0) {
                i5 = i;
                i4 |= uu5Var2.e(i5) ? 256 : 128;
            }
            i6 = i4;
            if ((i6 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var2.Y(i6 & 1, z)) {
                if (i9 != 0) {
                    i8 = 1;
                } else {
                    i8 = i5;
                }
                xhd xhdVarA = uhd.a(new ee0(4.0f, true, new ds()), xe8.D, uu5Var2, 54);
                int iHashCode = Long.hashCode(uu5Var2.U);
                scb scbVarM = uu5Var2.m();
                pr9Var = pr9.q;
                sr9 sr9VarF0 = v7h.f0(uu5Var2, pr9Var);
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
                if (qw7Var.c) {
                    uu5Var2.i0(-625291680);
                    rs6.a(dbg.S(), null, ttf.p(leg.J0(pr9Var, 0.0f, 2.0f, 0.0f, 0.0f, 13), 16.0f), ((hc2) uu5Var2.k(p6h.g)).i, uu5Var2, 432, 0);
                    uu5Var2.r(false);
                } else {
                    uu5Var2.i0(-625043432);
                    uu5Var2.r(false);
                }
                r4h.b(qw7Var.a, null, 0L, null, 0L, null, po5.z, 0L, null, null, 0L, 2, false, 2, i8, null, t5hVar, uu5Var, 1572864, ((i6 << 9) & 458752) | 24960 | ((i6 << 18) & 29360128), 77758);
                uu5Var2 = uu5Var;
                uu5Var2.r(true);
                i7 = i8;
            } else {
                uu5Var2.b0();
                i7 = i5;
            }
            f0dVarW = uu5Var2.w();
            if (f0dVarW != null) {
                f0dVarW.d = new q38(qw7Var, t5hVar, i7, i2, i3);
            }
        }
        i4 |= 384;
        i5 = i;
        i6 = i4;
        if ((i6 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (uu5Var2.Y(i6 & 1, z)) {
            if (i9 != 0) {
                i8 = 1;
            } else {
                i8 = i5;
            }
            xhd xhdVarA2 = uhd.a(new ee0(4.0f, true, new ds()), xe8.D, uu5Var2, 54);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            pr9Var = pr9.q;
            sr9 sr9VarF1 = v7h.f0(uu5Var2, pr9Var);
            u03.d.getClass();
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(ci7.l0);
            } else {
                uu5Var2.w0();
            }
            tl8.P(akd.y, uu5Var2, xhdVarA2);
            tl8.P(akd.x, uu5Var2, scbVarM2);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode2));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF1);
            if (qw7Var.c) {
                uu5Var2.i0(-625291680);
                rs6.a(dbg.S(), null, ttf.p(leg.J0(pr9Var, 0.0f, 2.0f, 0.0f, 0.0f, 13), 16.0f), ((hc2) uu5Var2.k(p6h.g)).i, uu5Var2, 432, 0);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(-625043432);
                uu5Var2.r(false);
            }
            r4h.b(qw7Var.a, null, 0L, null, 0L, null, po5.z, 0L, null, null, 0L, 2, false, 2, i8, null, t5hVar, uu5Var, 1572864, ((i6 << 9) & 458752) | 24960 | ((i6 << 18) & 29360128), 77758);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
            i7 = i8;
        } else {
            uu5Var2.b0();
            i7 = i5;
        }
        f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new q38(qw7Var, t5hVar, i7, i2, i3);
        }
    }

    public static final void h(ka4 ka4Var, et5 et5Var, sr9 sr9Var, uu5 uu5Var, int i) {
        String strH;
        String strE0;
        ka4Var.getClass();
        et5Var.getClass();
        uu5Var.k0(1231913180);
        int i2 = i | (uu5Var.i(ka4Var) ? 4 : 2) | (uu5Var.i(et5Var) ? 32 : 16) | (uu5Var.g(sr9Var) ? 256 : 128);
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            int i3 = ka4Var.f;
            Integer numValueOf = Integer.valueOf(i3);
            if (i3 <= 0) {
                numValueOf = null;
            }
            if (numValueOf == null) {
                uu5Var.i0(-569848341);
                uu5Var.r(false);
                strH = null;
            } else {
                uu5Var.i0(-569848340);
                strH = ez1.H(numValueOf.intValue(), 0, uu5Var);
                uu5Var.r(false);
            }
            Integer num = ka4Var.g;
            if (num == null || num.intValue() <= 0) {
                num = null;
            }
            if (num == null) {
                uu5Var.i0(-569764486);
                uu5Var.r(false);
                strE0 = null;
            } else {
                uu5Var.i0(-569764485);
                strE0 = ual.e0(R.string.list_likes_count, new Object[]{x7g.d(num.intValue())}, uu5Var);
                uu5Var.r(false);
            }
            String str = ka4Var.c;
            List list = ka4Var.j;
            ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new rqb(null, null, (String) it.next(), null));
            }
            boolean zI = e77.i(ka4Var.e, "private");
            String str2 = ka4Var.h;
            String strR0 = ql2.R0(ze0.M0(new String[]{strH, strE0}), " · ", null, null, null, 62);
            f(392 | (i2 & 112) | ((i2 << 3) & 7168), 0, et5Var, null, uu5Var, new qw7(str, arrayList, zI, str2, strR0.length() == 0 ? null : strR0, null, null, 0, null, null, 1988), sr9Var);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new yd3(ka4Var, et5Var, sr9Var, false, i, (byte) 27);
        }
    }

    public static final void i(int i, uu5 uu5Var, String str) {
        uu5Var.k0(-1105071676);
        int i2 = (uu5Var.g(str) ? 4 : 2) | i;
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            zk4 zk4Var = sl8.a;
            r4h.b(str, null, ((pl8) uu5Var.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, ((pl8) uu5Var.k(zk4Var)).b.l, uu5Var, i2 & 14, 24960, 110586);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new yk(str, i, (byte) 25);
        }
    }

    /* JADX WARN: Code duplicated, block: B:115:0x0151  */
    /* JADX WARN: Code duplicated, block: B:116:0x0154  */
    /* JADX WARN: Code duplicated, block: B:118:0x015a  */
    /* JADX WARN: Code duplicated, block: B:120:0x015e  */
    /* JADX WARN: Code duplicated, block: B:121:0x0163  */
    /* JADX WARN: Code duplicated, block: B:123:0x0169  */
    /* JADX WARN: Code duplicated, block: B:125:0x016e  */
    /* JADX WARN: Code duplicated, block: B:131:0x0186  */
    /* JADX WARN: Code duplicated, block: B:134:0x018f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:135:0x0191  */
    /* JADX WARN: Code duplicated, block: B:136:0x0194  */
    /* JADX WARN: Code duplicated, block: B:138:0x0198  */
    /* JADX WARN: Code duplicated, block: B:139:0x019b  */
    /* JADX WARN: Code duplicated, block: B:141:0x019f  */
    /* JADX WARN: Code duplicated, block: B:142:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:144:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:145:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:147:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:148:0x01af  */
    /* JADX WARN: Code duplicated, block: B:150:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:151:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:158:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:160:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:161:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:164:0x020a  */
    /* JADX WARN: Code duplicated, block: B:165:0x020c  */
    /* JADX WARN: Code duplicated, block: B:170:0x0218  */
    /* JADX WARN: Code duplicated, block: B:173:0x0235  */
    /* JADX WARN: Code duplicated, block: B:174:0x0238  */
    /* JADX WARN: Code duplicated, block: B:177:0x0272  */
    /* JADX WARN: Code duplicated, block: B:178:0x0276  */
    /* JADX WARN: Code duplicated, block: B:181:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:182:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:185:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:186:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:189:0x0389  */
    /* JADX WARN: Code duplicated, block: B:190:0x038f  */
    /* JADX WARN: Code duplicated, block: B:193:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:194:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:197:0x03de  */
    /* JADX WARN: Code duplicated, block: B:198:0x0403  */
    /* JADX WARN: Code duplicated, block: B:201:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:203:0x04ba  */
    /* JADX WARN: Code duplicated, block: B:206:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:207:0x04fc  */
    /* JADX WARN: Code duplicated, block: B:209:0x0507  */
    /* JADX WARN: Code duplicated, block: B:211:0x0513  */
    /* JADX WARN: Code duplicated, block: B:212:0x051d  */
    /* JADX WARN: Code duplicated, block: B:215:0x053e  */
    /* JADX WARN: Code duplicated, block: B:218:0x0550  */
    /* JADX WARN: Code duplicated, block: B:220:0x057d  */
    /* JADX WARN: Code duplicated, block: B:221:0x0581  */
    /* JADX WARN: Code duplicated, block: B:224:0x05fc  */
    /* JADX WARN: Code duplicated, block: B:230:0x0664  */
    /* JADX WARN: Code duplicated, block: B:233:0x0674  */
    /* JADX WARN: Code duplicated, block: B:234:0x0681  */
    /* JADX WARN: Code duplicated, block: B:239:0x06db  */
    /* JADX WARN: Code duplicated, block: B:241:0x0716  */
    /* JADX WARN: Code duplicated, block: B:243:0x071e  */
    /* JADX WARN: Code duplicated, block: B:246:0x0736  */
    /* JADX WARN: Code duplicated, block: B:247:0x0739  */
    /* JADX WARN: Code duplicated, block: B:250:0x0798  */
    /* JADX WARN: Code duplicated, block: B:253:0x07ab  */
    /* JADX WARN: Code duplicated, block: B:255:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v3, types: [cz2] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r22v11, types: [cz2] */
    /* JADX WARN: Type inference failed for: r7v11, types: [uu5] */
    /* JADX WARN: Type inference failed for: r7v12, types: [java.lang.Object, uu5] */
    /* JADX WARN: Type inference failed for: r7v14, types: [uu5] */
    /* JADX WARN: Type inference failed for: r7v15, types: [uu5] */
    /* JADX WARN: Type inference failed for: r7v17, types: [uu5] */
    /* JADX WARN: Type inference failed for: r7v18, types: [uu5] */
    /* JADX WARN: Type inference failed for: r7v20, types: [uu5] */
    /* JADX WARN: Type inference failed for: r7v21, types: [uu5] */
    /* JADX WARN: Type inference failed for: r7v24, types: [uu5] */
    /* JADX WARN: Type inference failed for: r7v26, types: [uu5] */
    /* JADX WARN: Type inference failed for: r7v27, types: [uu5] */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v29 */
    /* JADX WARN: Type inference failed for: r7v30 */
    /* JADX WARN: Type inference failed for: r7v31 */
    /* JADX WARN: Type inference failed for: r7v32 */
    /* JADX WARN: Type inference failed for: r7v33 */
    /* JADX WARN: Type inference failed for: r7v34 */
    /* JADX WARN: Type inference failed for: r7v35 */
    /* JADX WARN: Type inference failed for: r7v36 */
    /* JADX WARN: Type inference failed for: r7v37 */
    /* JADX WARN: Type inference failed for: r7v38 */
    /* JADX WARN: Type inference failed for: r7v39 */
    public static final void j(final u4c u4cVar, final String str, final et5 et5Var, final sr9 sr9Var, final et5 et5Var2, boolean z, String str2, final boolean z2, final wv0 wv0Var, boolean z3, cz2 cz2Var, boolean z4, List list, uu5 uu5Var, final int i, final int i2, final int i3) {
        int i4;
        et5 et5Var3;
        boolean z5;
        boolean z6;
        int i5;
        int i6;
        int i7;
        int i8;
        boolean zI;
        boolean z7;
        final String str3;
        final ?? r11;
        final List list2;
        final boolean z8;
        final boolean z9;
        final boolean z10;
        f0d f0dVarW;
        boolean z11;
        String str4;
        boolean z12;
        cz2 cz2Var2;
        boolean z13;
        List list3;
        boolean z14;
        float f2;
        int i9;
        kpe kpeVarA;
        boolean z15;
        boolean z16;
        Object objT;
        float f3;
        qg1 qg1Var;
        boolean z17;
        za7 za7Var;
        e00 e00Var;
        e00 e00Var2;
        e00 e00Var3;
        e00 e00Var4;
        pr9 pr9Var;
        ?? r22;
        wh9 wh9Var;
        int i10;
        uu5 uu5Var2;
        aid aidVar;
        za7 za7Var2;
        qg1 qg1Var2;
        ?? r0;
        e00 e00Var5;
        e00 e00Var6;
        e00 e00Var7;
        float f4;
        za7 za7Var3;
        pr9 pr9Var2;
        qg1 qg1Var3;
        e00 e00Var8;
        qg1 qg1Var4;
        ?? r7;
        pr9 pr9Var3;
        za7 za7Var4;
        e00 e00Var9;
        e00 e00Var10;
        e00 e00Var11;
        e00 e00Var12;
        ?? r8;
        ?? r1;
        pr9 pr9Var4;
        za7 za7Var5;
        e00 e00Var13;
        e00 e00Var14;
        e00 e00Var15;
        e00 e00Var16;
        ?? r9;
        sr9 sr9Var2;
        String strB;
        sr9 sr9Var3;
        ?? r10;
        String str5;
        List list4;
        boolean z18;
        ?? r12;
        Double dC;
        ?? r13;
        String strB2;
        et5Var.getClass();
        uu5Var.k0(948059573);
        if ((i & 6) == 0) {
            i4 = ((i & 8) == 0 ? uu5Var.g(u4cVar) : uu5Var.i(u4cVar) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            i4 |= uu5Var.g(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i4 |= uu5Var.i(et5Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i4 |= uu5Var.g(sr9Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            et5Var3 = et5Var2;
            i4 |= uu5Var.i(et5Var3) ? 16384 : 8192;
        } else {
            et5Var3 = et5Var2;
        }
        int i11 = i3 & 32;
        if (i11 != 0) {
            i4 |= 196608;
            z5 = z;
        } else {
            z5 = z;
            if ((i & 196608) == 0) {
                i4 |= uu5Var.h(z5) ? 131072 : 65536;
            }
        }
        int i12 = i3 & 64;
        if (i12 != 0) {
            i4 |= 1572864;
        } else if ((i & 1572864) == 0) {
            i4 |= uu5Var.g(str2) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i4 |= uu5Var.h(z2) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i4 |= uu5Var.e(wv0Var == null ? -1 : wv0Var.ordinal()) ? 67108864 : 33554432;
        }
        int i13 = i3 & 512;
        if (i13 != 0) {
            i4 |= 805306368;
            z6 = z3;
        } else {
            z6 = z3;
            if ((i & 805306368) == 0) {
                i4 |= uu5Var.h(z6) ? 536870912 : 268435456;
            }
        }
        int i14 = i3 & 1024;
        if (i14 != 0) {
            i5 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i5 = i2 | (uu5Var.i(cz2Var) ? 4 : 2);
        } else {
            i5 = i2;
        }
        int i15 = i3 & 2048;
        if (i15 == 0) {
            if ((i2 & 48) == 0) {
                i5 |= uu5Var.h(z4) ? 32 : 16;
            }
            i6 = i5;
            i7 = i3 & 4096;
            if (i7 != 0) {
                i8 = i6 | 384;
            } else if ((i2 & 384) == 0) {
                if ((i2 & 512) == 0) {
                    zI = uu5Var.g(list);
                } else {
                    zI = uu5Var.i(list);
                }
                i8 = i6 | (zI ? 256 : 128);
            } else {
                i8 = i6;
            }
            if ((i4 & 306783379) == 306783378 || (i8 & 147) != 146) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (uu5Var.Y(i4 & 1, z7)) {
                if (i11 != 0) {
                    z11 = false;
                } else {
                    z11 = z5;
                }
                if (i12 != 0) {
                    str4 = null;
                } else {
                    str4 = str2;
                }
                if (i13 != 0) {
                    z12 = false;
                } else {
                    z12 = z6;
                }
                if (i14 != 0) {
                    cz2Var2 = null;
                } else {
                    cz2Var2 = cz2Var;
                }
                if (i15 != 0) {
                    z13 = false;
                } else {
                    z13 = z4;
                }
                if (i7 != 0) {
                    list3 = mp4.q;
                } else {
                    list3 = list;
                }
                if (z12 || !((strB2 = u4cVar.b()) == null || xcg.X0(strB2))) {
                    z14 = false;
                } else {
                    z14 = true;
                }
                if (z14) {
                    f2 = 56.0f;
                } else {
                    f2 = 72.0f;
                }
                k3b k3bVarD0 = qgl.d0(0, 1, uu5Var);
                c3a c3aVar = (c3a) k3bVarD0.q;
                sr9 sr9Var4 = (sr9) k3bVarD0.t;
                i9 = i8;
                List list5 = list3;
                kpeVarA = fpe.a(u4cVar.e(), null, uu5Var, 0, 2);
                sr9 sr9VarK = ttf.f(sr9Var, 1.0f).K(sr9Var4);
                tz6 tz6Var = (tz6) uu5Var.k(pz6.a);
                boolean zI2 = uu5Var.i(kpeVarA);
                if ((i4 & 896) == 256) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                z16 = zI2 | z15;
                objT = uu5Var.T();
                if (z16 || objT == a13.a) {
                    objT = new mk4(kpeVarA, et5Var, (byte) 4);
                    uu5Var.t0(objT);
                }
                sr9 sr9VarR = ayc.r(sr9VarK, c3aVar, tz6Var, false, null, null, et5Var3, (et5) objT, 444);
                if (z14) {
                    f3 = 6.0f;
                } else {
                    f3 = 8.0f;
                }
                sr9 sr9VarG0 = leg.G0(sr9VarR, 16.0f, f3);
                ee0 ee0Var = new ee0(12.0f, true, new ds());
                qg1Var = xe8.D;
                xhd xhdVarA = uhd.a(ee0Var, qg1Var, uu5Var, 6);
                int iHashCode = Long.hashCode(uu5Var.U);
                scb scbVarM = uu5Var.m();
                sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarG0);
                u03.d.getClass();
                uu5Var.m0();
                z17 = uu5Var.T;
                za7Var = ci7.l0;
                if (z17) {
                    uu5Var.l(za7Var);
                } else {
                    uu5Var.w0();
                }
                e00Var = akd.y;
                tl8.P(e00Var, uu5Var, xhdVarA);
                e00Var2 = akd.x;
                tl8.P(e00Var2, uu5Var, scbVarM);
                Integer numValueOf = Integer.valueOf(iHashCode);
                e00Var3 = akd.z;
                tl8.P(e00Var3, uu5Var, numValueOf);
                tl8.K(uu5Var);
                e00Var4 = akd.w;
                tl8.P(e00Var4, uu5Var, sr9VarF0);
                pr9Var = pr9.q;
                r22 = cz2Var2;
                sr9 sr9VarK2 = d26.f(0.6666667f, ttf.t(pr9Var, f2), false).K(kpeVarA.a);
                wa9 wa9VarC = tn1.c(xe8.u, false);
                int iHashCode2 = Long.hashCode(uu5Var.U);
                scb scbVarM2 = uu5Var.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarK2);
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
                String strA = u4cVar.a();
                String title = u4cVar.getTitle();
                if (z2) {
                    wh9Var = wh9.t;
                } else {
                    wh9Var = wh9.u;
                }
                i10 = i4;
                fcb.i(strA, title, null, f2, 0.0f, 0L, 0L, null, wh9Var, u4cVar.d(), u4cVar.e(), uu5Var, 0, 468);
                r9g.d(u4cVar.e(), z2, tl8.G(leg.J0(yn1.a.a(pr9Var, xe8.w), 0.0f, 0.0f, 4.0f, 0.0f, 11), 0.0f, -2.0f, 1), null, false, uu5Var, (i10 >> 18) & 112, 24);
                uu5Var2 = uu5Var;
                uu5Var2.r(true);
                aidVar = aid.a;
                sr9 sr9VarH0 = leg.H0(aidVar.b(1.0f, pr9Var, true), 0.0f, 4.0f, 1);
                bo2 bo2VarA = zn2.a(new ee0(4.0f, true, new ds()), xe8.G, uu5Var2, 6);
                int iHashCode3 = Long.hashCode(uu5Var2.U);
                scb scbVarM3 = uu5Var2.m();
                sr9 sr9VarF2 = v7h.f0(uu5Var2, sr9VarH0);
                uu5Var2.m0();
                if (uu5Var2.T) {
                    za7Var2 = za7Var;
                    uu5Var2.l(za7Var2);
                } else {
                    za7Var2 = za7Var;
                    uu5Var2.w0();
                }
                tl8.P(e00Var, uu5Var2, bo2VarA);
                tl8.P(e00Var2, uu5Var2, scbVarM3);
                tb2.x(iHashCode3, uu5Var2, e00Var3, uu5Var2);
                tl8.P(e00Var4, uu5Var2, sr9VarF2);
                sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
                xe8 xe8Var = jn4.g;
                qg1Var2 = xe8.E;
                xhd xhdVarA2 = uhd.a(xe8Var, qg1Var2, uu5Var2, 54);
                int iHashCode4 = Long.hashCode(uu5Var2.U);
                scb scbVarM4 = uu5Var2.m();
                sr9 sr9VarF3 = v7h.f0(uu5Var2, sr9VarF);
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(za7Var2);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(e00Var, uu5Var2, xhdVarA2);
                tl8.P(e00Var2, uu5Var2, scbVarM4);
                tb2.x(iHashCode4, uu5Var2, e00Var3, uu5Var2);
                tl8.P(e00Var4, uu5Var2, sr9VarF3);
                if (str == null) {
                    uu5Var2.i0(141498271);
                    r0 = 0;
                    uu5Var2.r(false);
                    qg1Var3 = qg1Var;
                    e00Var6 = e00Var3;
                    e00Var8 = e00Var4;
                    za7Var3 = za7Var2;
                    pr9Var2 = pr9Var;
                    qg1Var4 = qg1Var2;
                    e00Var5 = e00Var;
                    e00Var7 = e00Var2;
                    f4 = 4.0f;
                    r7 = uu5Var2;
                } else {
                    r0 = 0;
                    uu5Var2.i0(141498272);
                    zk4 zk4Var = sl8.a;
                    t5h t5hVar = ((pl8) uu5Var2.k(zk4Var)).b.n;
                    long j = ((pl8) uu5Var2.k(zk4Var)).a.s;
                    e00Var5 = e00Var;
                    e00Var6 = e00Var3;
                    e00Var7 = e00Var2;
                    f4 = 4.0f;
                    za7Var3 = za7Var2;
                    pr9Var2 = pr9Var;
                    qg1Var3 = qg1Var;
                    e00Var8 = e00Var4;
                    qg1Var4 = qg1Var2;
                    r4h.b(str, aidVar.b(1.0f, pr9Var, false), j, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, t5hVar, uu5Var, 0, 24960, 110584);
                    uu5 uu5Var3 = uu5Var;
                    uu5Var3.r(false);
                    r7 = uu5Var3;
                }
                xhd xhdVarA3 = uhd.a(new ee0(8.0f, true, new ds()), qg1Var4, r7, 54);
                int iHashCode5 = Long.hashCode(r7.U);
                scb scbVarM5 = r7.m();
                pr9Var3 = pr9Var2;
                sr9 sr9VarF4 = v7h.f0(r7, pr9Var3);
                r7.m0();
                za7Var4 = za7Var3;
                if (r7.T) {
                    r7.l(za7Var4);
                } else {
                    r7.w0();
                }
                e00Var9 = e00Var5;
                tl8.P(e00Var9, r7, xhdVarA3);
                e00Var10 = e00Var7;
                tl8.P(e00Var10, r7, scbVarM5);
                e00Var11 = e00Var6;
                tb2.x(iHashCode5, r7, e00Var11, r7);
                e00Var12 = e00Var8;
                tl8.P(e00Var12, r7, sr9VarF4);
                if (z11) {
                    r7.i0(1883587388);
                    rs6.a(p7b.Y(), ual.d0(R.string.pinned, r7), ttf.p(pr9Var3, 14.0f), ((hc2) r7.k(p6h.g)).i, r7, 0, 0);
                    r7.r(r0);
                } else {
                    r7.i0(1883943919);
                    r7.r(r0);
                }
                if (z13) {
                    r7.i0(1884174063);
                    r7.r(r0);
                    r8 = r7;
                } else {
                    r7.i0(-1463245641);
                    dC = u4cVar.c();
                    if (dC == null) {
                        r7.i0(1884025386);
                        r7.r(r0);
                        r13 = r7;
                    } else {
                        r7.i0(1884025387);
                        fcb.t(dC.doubleValue(), wv0Var, null, 0.0f, 0.0f, uu5Var, (i10 >> 21) & 112);
                        ?? r14 = uu5Var;
                        r14.r(r0);
                        r13 = r14;
                    }
                    r13.r(r0);
                    r8 = r13;
                }
                r8.r(true);
                r8.r(true);
                if (r22 != 0) {
                    r8.i0(-417591065);
                    xhd xhdVarA4 = uhd.a(new ee0(6.0f, true, new ds()), qg1Var4, r8, 54);
                    int iHashCode6 = Long.hashCode(r8.U);
                    scb scbVarM6 = r8.m();
                    sr9 sr9VarF5 = v7h.f0(r8, pr9Var3);
                    r8.m0();
                    if (r8.T) {
                        r8.l(za7Var4);
                    } else {
                        r8.w0();
                    }
                    tl8.P(e00Var9, r8, xhdVarA4);
                    tl8.P(e00Var10, r8, scbVarM6);
                    tb2.x(iHashCode6, r8, e00Var11, r8);
                    tl8.P(e00Var12, r8, sr9VarF5);
                    r22.p(r8, Integer.valueOf(i9 & 14));
                    r1 = r22;
                    e00Var15 = e00Var11;
                    za7Var5 = za7Var4;
                    e00Var16 = e00Var12;
                    e00Var13 = e00Var9;
                    e00Var14 = e00Var10;
                    pr9Var4 = pr9Var3;
                    r4h.b(u4cVar.getTitle(), null, akd.n(r8).o, null, 0L, null, po5.z, 0L, null, null, 0L, 2, false, 1, 0, null, akd.o(r8).h, uu5Var, 1572864, 24960, 110522);
                    ?? r15 = uu5Var;
                    r15.r(true);
                    r15.r(r0);
                    r9 = r15;
                } else {
                    r1 = r22;
                    pr9Var4 = pr9Var3;
                    za7Var5 = za7Var4;
                    e00Var13 = e00Var9;
                    e00Var14 = e00Var10;
                    e00Var15 = e00Var11;
                    e00Var16 = e00Var12;
                    r8.i0(-416958603);
                    r4h.b(u4cVar.getTitle(), null, akd.n(r8).o, null, 0L, null, po5.z, 0L, null, null, 0L, 2, false, 1, 0, null, akd.o(r8).h, uu5Var, 1572864, 24960, 110522);
                    ?? r16 = uu5Var;
                    r16.r(r0);
                    r9 = r16;
                }
                if ((u4cVar instanceof m0f) || !((m0f) u4cVar).z) {
                    sr9Var2 = null;
                    r9.i0(-416511769);
                    r9.r(r0);
                } else {
                    r9.i0(-416555975);
                    sr9Var2 = null;
                    as4.b(r0, r9, null);
                    r9.r(r0);
                }
                strB = u4cVar.b();
                if (strB == null) {
                    r9.i0(-416472741);
                    r9.r(r0);
                    sr9Var3 = sr9Var2;
                    r10 = r9;
                } else {
                    r9.i0(-416472740);
                    sr9Var3 = sr9Var2;
                    r4h.b(strB, null, akd.n(r9).s, null, 0L, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, akd.o(r9).l, uu5Var, 0, 24960, 110586);
                    ?? r17 = uu5Var;
                    r17.r(r0);
                    r10 = r17;
                }
                if (str4 == null || !r2.isEmpty()) {
                    r10.i0(-416069895);
                    pr9 pr9Var5 = pr9Var4;
                    sr9 sr9VarJ0 = leg.J0(ttf.f(pr9Var5, 1.0f), 0.0f, f4, 0.0f, 0.0f, 13);
                    xhd xhdVarA5 = uhd.a(jn4.a, qg1Var3, r10, 48);
                    int iHashCode7 = Long.hashCode(r10.U);
                    scb scbVarM7 = r10.m();
                    sr9 sr9VarF6 = v7h.f0(r10, sr9VarJ0);
                    r10.m0();
                    if (r10.T) {
                        r10.l(za7Var5);
                    } else {
                        r10.w0();
                    }
                    tl8.P(e00Var13, r10, xhdVarA5);
                    tl8.P(e00Var14, r10, scbVarM7);
                    tb2.x(iHashCode7, r10, e00Var15, r10);
                    tl8.P(e00Var16, r10, sr9VarF6);
                    if (str4 == null) {
                        str5 = "";
                    } else {
                        str5 = str4;
                    }
                    r4h.b(str5, aidVar.b(1.0f, pr9Var5, true), akd.n(r10).s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(r10).o, uu5Var, 0, 0, 131064);
                    ?? r18 = uu5Var;
                    list4 = r2;
                    aab.x(list4, sr9Var3, r18, (i9 >> 6) & 14);
                    z18 = true;
                    r18.r(true);
                    r18.r(r0);
                    r12 = r18;
                } else {
                    r10.i0(-415533657);
                    r10.r(r0);
                    list4 = list5;
                    z18 = true;
                    r12 = r10;
                }
                r12.r(z18);
                r12.r(z18);
                r11 = r1;
                list2 = list4;
                z9 = z11;
                str3 = str4;
                z8 = z12;
                z10 = z13;
            } else {
                uu5Var.b0();
                str3 = str2;
                r11 = cz2Var;
                list2 = list;
                z8 = z6;
                z9 = z5;
                z10 = z4;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: jf9
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iK = nal.K(i | 1);
                        int iK2 = nal.K(i2);
                        yg7.j(u4cVar, str, et5Var, sr9Var, et5Var2, z9, str3, z2, wv0Var, z8, r11, z10, list2, (uu5) obj, iK, iK2, i3);
                        return woi.a;
                    }
                };
            }
        }
        i5 |= 48;
        i6 = i5;
        i7 = i3 & 4096;
        if (i7 != 0) {
            i8 = i6 | 384;
        } else if ((i2 & 384) == 0) {
            if ((i2 & 512) == 0) {
                zI = uu5Var.g(list);
            } else {
                zI = uu5Var.i(list);
            }
            i8 = i6 | (zI ? 256 : 128);
        } else {
            i8 = i6;
        }
        if ((i4 & 306783379) == 306783378) {
            z7 = true;
        } else {
            z7 = true;
        }
        if (uu5Var.Y(i4 & 1, z7)) {
            if (i11 != 0) {
                z11 = false;
            } else {
                z11 = z5;
            }
            if (i12 != 0) {
                str4 = null;
            } else {
                str4 = str2;
            }
            if (i13 != 0) {
                z12 = false;
            } else {
                z12 = z6;
            }
            if (i14 != 0) {
                cz2Var2 = null;
            } else {
                cz2Var2 = cz2Var;
            }
            if (i15 != 0) {
                z13 = false;
            } else {
                z13 = z4;
            }
            if (i7 != 0) {
                list3 = mp4.q;
            } else {
                list3 = list;
            }
            if (z12) {
                z14 = false;
            } else {
                z14 = false;
            }
            if (z14) {
                f2 = 56.0f;
            } else {
                f2 = 72.0f;
            }
            k3b k3bVarD1 = qgl.d0(0, 1, uu5Var);
            c3a c3aVar2 = (c3a) k3bVarD1.q;
            sr9 sr9Var5 = (sr9) k3bVarD1.t;
            i9 = i8;
            List list6 = list3;
            kpeVarA = fpe.a(u4cVar.e(), null, uu5Var, 0, 2);
            sr9 sr9VarK3 = ttf.f(sr9Var, 1.0f).K(sr9Var5);
            tz6 tz6Var2 = (tz6) uu5Var.k(pz6.a);
            boolean zI3 = uu5Var.i(kpeVarA);
            if ((i4 & 896) == 256) {
                z15 = true;
            } else {
                z15 = false;
            }
            z16 = zI3 | z15;
            objT = uu5Var.T();
            if (z16) {
                objT = new mk4(kpeVarA, et5Var, (byte) 4);
                uu5Var.t0(objT);
            } else {
                objT = new mk4(kpeVarA, et5Var, (byte) 4);
                uu5Var.t0(objT);
            }
            sr9 sr9VarR2 = ayc.r(sr9VarK3, c3aVar2, tz6Var2, false, null, null, et5Var3, (et5) objT, 444);
            if (z14) {
                f3 = 6.0f;
            } else {
                f3 = 8.0f;
            }
            sr9 sr9VarG1 = leg.G0(sr9VarR2, 16.0f, f3);
            ee0 ee0Var2 = new ee0(12.0f, true, new ds());
            qg1Var = xe8.D;
            xhd xhdVarA6 = uhd.a(ee0Var2, qg1Var, uu5Var, 6);
            int iHashCode8 = Long.hashCode(uu5Var.U);
            scb scbVarM8 = uu5Var.m();
            sr9 sr9VarF7 = v7h.f0(uu5Var, sr9VarG1);
            u03.d.getClass();
            uu5Var.m0();
            z17 = uu5Var.T;
            za7Var = ci7.l0;
            if (z17) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            e00Var = akd.y;
            tl8.P(e00Var, uu5Var, xhdVarA6);
            e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var, scbVarM8);
            Integer numValueOf2 = Integer.valueOf(iHashCode8);
            e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var, numValueOf2);
            tl8.K(uu5Var);
            e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var, sr9VarF7);
            pr9Var = pr9.q;
            r22 = cz2Var2;
            sr9 sr9VarK4 = d26.f(0.6666667f, ttf.t(pr9Var, f2), false).K(kpeVarA.a);
            wa9 wa9VarC2 = tn1.c(xe8.u, false);
            int iHashCode9 = Long.hashCode(uu5Var.U);
            scb scbVarM9 = uu5Var.m();
            sr9 sr9VarF8 = v7h.f0(uu5Var, sr9VarK4);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, wa9VarC2);
            tl8.P(e00Var2, uu5Var, scbVarM9);
            tb2.x(iHashCode9, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF8);
            String strA2 = u4cVar.a();
            String title2 = u4cVar.getTitle();
            if (z2) {
                wh9Var = wh9.t;
            } else {
                wh9Var = wh9.u;
            }
            i10 = i4;
            fcb.i(strA2, title2, null, f2, 0.0f, 0L, 0L, null, wh9Var, u4cVar.d(), u4cVar.e(), uu5Var, 0, 468);
            r9g.d(u4cVar.e(), z2, tl8.G(leg.J0(yn1.a.a(pr9Var, xe8.w), 0.0f, 0.0f, 4.0f, 0.0f, 11), 0.0f, -2.0f, 1), null, false, uu5Var, (i10 >> 18) & 112, 24);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
            aidVar = aid.a;
            sr9 sr9VarH1 = leg.H0(aidVar.b(1.0f, pr9Var, true), 0.0f, 4.0f, 1);
            bo2 bo2VarA2 = zn2.a(new ee0(4.0f, true, new ds()), xe8.G, uu5Var2, 6);
            int iHashCode10 = Long.hashCode(uu5Var2.U);
            scb scbVarM10 = uu5Var2.m();
            sr9 sr9VarF9 = v7h.f0(uu5Var2, sr9VarH1);
            uu5Var2.m0();
            if (uu5Var2.T) {
                za7Var2 = za7Var;
                uu5Var2.l(za7Var2);
            } else {
                za7Var2 = za7Var;
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, bo2VarA2);
            tl8.P(e00Var2, uu5Var2, scbVarM10);
            tb2.x(iHashCode10, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF9);
            sr9 sr9VarF10 = ttf.f(pr9Var, 1.0f);
            xe8 xe8Var2 = jn4.g;
            qg1Var2 = xe8.E;
            xhd xhdVarA7 = uhd.a(xe8Var2, qg1Var2, uu5Var2, 54);
            int iHashCode11 = Long.hashCode(uu5Var2.U);
            scb scbVarM11 = uu5Var2.m();
            sr9 sr9VarF11 = v7h.f0(uu5Var2, sr9VarF10);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var2);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, xhdVarA7);
            tl8.P(e00Var2, uu5Var2, scbVarM11);
            tb2.x(iHashCode11, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF11);
            if (str == null) {
                uu5Var2.i0(141498271);
                r0 = 0;
                uu5Var2.r(false);
                qg1Var3 = qg1Var;
                e00Var6 = e00Var3;
                e00Var8 = e00Var4;
                za7Var3 = za7Var2;
                pr9Var2 = pr9Var;
                qg1Var4 = qg1Var2;
                e00Var5 = e00Var;
                e00Var7 = e00Var2;
                f4 = 4.0f;
                r7 = uu5Var2;
            } else {
                r0 = 0;
                uu5Var2.i0(141498272);
                zk4 zk4Var2 = sl8.a;
                t5h t5hVar2 = ((pl8) uu5Var2.k(zk4Var2)).b.n;
                long j2 = ((pl8) uu5Var2.k(zk4Var2)).a.s;
                e00Var5 = e00Var;
                e00Var6 = e00Var3;
                e00Var7 = e00Var2;
                f4 = 4.0f;
                za7Var3 = za7Var2;
                pr9Var2 = pr9Var;
                qg1Var3 = qg1Var;
                e00Var8 = e00Var4;
                qg1Var4 = qg1Var2;
                r4h.b(str, aidVar.b(1.0f, pr9Var, false), j2, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, t5hVar2, uu5Var, 0, 24960, 110584);
                uu5 uu5Var4 = uu5Var;
                uu5Var4.r(false);
                r7 = uu5Var4;
            }
            xhd xhdVarA8 = uhd.a(new ee0(8.0f, true, new ds()), qg1Var4, r7, 54);
            int iHashCode12 = Long.hashCode(r7.U);
            scb scbVarM12 = r7.m();
            pr9Var3 = pr9Var2;
            sr9 sr9VarF12 = v7h.f0(r7, pr9Var3);
            r7.m0();
            za7Var4 = za7Var3;
            if (r7.T) {
                r7.l(za7Var4);
            } else {
                r7.w0();
            }
            e00Var9 = e00Var5;
            tl8.P(e00Var9, r7, xhdVarA8);
            e00Var10 = e00Var7;
            tl8.P(e00Var10, r7, scbVarM12);
            e00Var11 = e00Var6;
            tb2.x(iHashCode12, r7, e00Var11, r7);
            e00Var12 = e00Var8;
            tl8.P(e00Var12, r7, sr9VarF12);
            if (z11) {
                r7.i0(1883587388);
                rs6.a(p7b.Y(), ual.d0(R.string.pinned, r7), ttf.p(pr9Var3, 14.0f), ((hc2) r7.k(p6h.g)).i, r7, 0, 0);
                r7.r(r0);
            } else {
                r7.i0(1883943919);
                r7.r(r0);
            }
            if (z13) {
                r7.i0(-1463245641);
                dC = u4cVar.c();
                if (dC == null) {
                    r7.i0(1884025386);
                    r7.r(r0);
                    r13 = r7;
                } else {
                    r7.i0(1884025387);
                    fcb.t(dC.doubleValue(), wv0Var, null, 0.0f, 0.0f, uu5Var, (i10 >> 21) & 112);
                    ?? r19 = uu5Var;
                    r19.r(r0);
                    r13 = r19;
                }
                r13.r(r0);
                r8 = r13;
            } else {
                r7.i0(1884174063);
                r7.r(r0);
                r8 = r7;
            }
            r8.r(true);
            r8.r(true);
            if (r22 != 0) {
                r8.i0(-417591065);
                xhd xhdVarA9 = uhd.a(new ee0(6.0f, true, new ds()), qg1Var4, r8, 54);
                int iHashCode13 = Long.hashCode(r8.U);
                scb scbVarM13 = r8.m();
                sr9 sr9VarF13 = v7h.f0(r8, pr9Var3);
                r8.m0();
                if (r8.T) {
                    r8.l(za7Var4);
                } else {
                    r8.w0();
                }
                tl8.P(e00Var9, r8, xhdVarA9);
                tl8.P(e00Var10, r8, scbVarM13);
                tb2.x(iHashCode13, r8, e00Var11, r8);
                tl8.P(e00Var12, r8, sr9VarF13);
                r22.p(r8, Integer.valueOf(i9 & 14));
                r1 = r22;
                e00Var15 = e00Var11;
                za7Var5 = za7Var4;
                e00Var16 = e00Var12;
                e00Var13 = e00Var9;
                e00Var14 = e00Var10;
                pr9Var4 = pr9Var3;
                r4h.b(u4cVar.getTitle(), null, akd.n(r8).o, null, 0L, null, po5.z, 0L, null, null, 0L, 2, false, 1, 0, null, akd.o(r8).h, uu5Var, 1572864, 24960, 110522);
                ?? r110 = uu5Var;
                r110.r(true);
                r110.r(r0);
                r9 = r110;
            } else {
                r1 = r22;
                pr9Var4 = pr9Var3;
                za7Var5 = za7Var4;
                e00Var13 = e00Var9;
                e00Var14 = e00Var10;
                e00Var15 = e00Var11;
                e00Var16 = e00Var12;
                r8.i0(-416958603);
                r4h.b(u4cVar.getTitle(), null, akd.n(r8).o, null, 0L, null, po5.z, 0L, null, null, 0L, 2, false, 1, 0, null, akd.o(r8).h, uu5Var, 1572864, 24960, 110522);
                ?? r111 = uu5Var;
                r111.r(r0);
                r9 = r111;
            }
            if (u4cVar instanceof m0f) {
                sr9Var2 = null;
                r9.i0(-416511769);
                r9.r(r0);
            } else {
                sr9Var2 = null;
                r9.i0(-416511769);
                r9.r(r0);
            }
            strB = u4cVar.b();
            if (strB == null) {
                r9.i0(-416472741);
                r9.r(r0);
                sr9Var3 = sr9Var2;
                r10 = r9;
            } else {
                r9.i0(-416472740);
                sr9Var3 = sr9Var2;
                r4h.b(strB, null, akd.n(r9).s, null, 0L, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, akd.o(r9).l, uu5Var, 0, 24960, 110586);
                ?? r112 = uu5Var;
                r112.r(r0);
                r10 = r112;
            }
            if (str4 == null) {
                r10.i0(-416069895);
                pr9 pr9Var6 = pr9Var4;
                sr9 sr9VarJ1 = leg.J0(ttf.f(pr9Var6, 1.0f), 0.0f, f4, 0.0f, 0.0f, 13);
                xhd xhdVarA10 = uhd.a(jn4.a, qg1Var3, r10, 48);
                int iHashCode14 = Long.hashCode(r10.U);
                scb scbVarM14 = r10.m();
                sr9 sr9VarF14 = v7h.f0(r10, sr9VarJ1);
                r10.m0();
                if (r10.T) {
                    r10.l(za7Var5);
                } else {
                    r10.w0();
                }
                tl8.P(e00Var13, r10, xhdVarA10);
                tl8.P(e00Var14, r10, scbVarM14);
                tb2.x(iHashCode14, r10, e00Var15, r10);
                tl8.P(e00Var16, r10, sr9VarF14);
                if (str4 == null) {
                    str5 = "";
                } else {
                    str5 = str4;
                }
                r4h.b(str5, aidVar.b(1.0f, pr9Var6, true), akd.n(r10).s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(r10).o, uu5Var, 0, 0, 131064);
                ?? r113 = uu5Var;
                list4 = r2;
                aab.x(list4, sr9Var3, r113, (i9 >> 6) & 14);
                z18 = true;
                r113.r(true);
                r113.r(r0);
                r12 = r113;
            } else {
                r10.i0(-416069895);
                pr9 pr9Var7 = pr9Var4;
                sr9 sr9VarJ2 = leg.J0(ttf.f(pr9Var7, 1.0f), 0.0f, f4, 0.0f, 0.0f, 13);
                xhd xhdVarA11 = uhd.a(jn4.a, qg1Var3, r10, 48);
                int iHashCode15 = Long.hashCode(r10.U);
                scb scbVarM15 = r10.m();
                sr9 sr9VarF15 = v7h.f0(r10, sr9VarJ2);
                r10.m0();
                if (r10.T) {
                    r10.l(za7Var5);
                } else {
                    r10.w0();
                }
                tl8.P(e00Var13, r10, xhdVarA11);
                tl8.P(e00Var14, r10, scbVarM15);
                tb2.x(iHashCode15, r10, e00Var15, r10);
                tl8.P(e00Var16, r10, sr9VarF15);
                if (str4 == null) {
                    str5 = "";
                } else {
                    str5 = str4;
                }
                r4h.b(str5, aidVar.b(1.0f, pr9Var7, true), akd.n(r10).s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(r10).o, uu5Var, 0, 0, 131064);
                ?? r114 = uu5Var;
                list4 = r2;
                aab.x(list4, sr9Var3, r114, (i9 >> 6) & 14);
                z18 = true;
                r114.r(true);
                r114.r(r0);
                r12 = r114;
            }
            r12.r(z18);
            r12.r(z18);
            r11 = r1;
            list2 = list4;
            z9 = z11;
            str3 = str4;
            z8 = z12;
            z10 = z13;
        } else {
            uu5Var.b0();
            str3 = str2;
            r11 = cz2Var;
            list2 = list;
            z8 = z6;
            z9 = z5;
            z10 = z4;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: jf9
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(i | 1);
                    int iK2 = nal.K(i2);
                    yg7.j(u4cVar, str, et5Var, sr9Var, et5Var2, z9, str3, z2, wv0Var, z8, r11, z10, list2, (uu5) obj, iK, iK2, i3);
                    return woi.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x014d  */
    /* JADX WARN: Code duplicated, block: B:105:0x015f  */
    /* JADX WARN: Code duplicated, block: B:108:0x0172  */
    /* JADX WARN: Code duplicated, block: B:111:0x0189  */
    /* JADX WARN: Code duplicated, block: B:112:0x018c  */
    /* JADX WARN: Code duplicated, block: B:115:0x0198  */
    /* JADX WARN: Code duplicated, block: B:116:0x019b  */
    /* JADX WARN: Code duplicated, block: B:119:0x01a6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:120:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:123:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:126:0x01df  */
    /* JADX WARN: Code duplicated, block: B:127:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:130:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:132:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:135:0x0206 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:137:0x020c  */
    /* JADX WARN: Code duplicated, block: B:139:0x0210  */
    /* JADX WARN: Code duplicated, block: B:141:0x0215  */
    /* JADX WARN: Code duplicated, block: B:143:0x0219  */
    /* JADX WARN: Code duplicated, block: B:144:0x021c  */
    /* JADX WARN: Code duplicated, block: B:147:0x0226  */
    /* JADX WARN: Code duplicated, block: B:148:0x0229  */
    /* JADX WARN: Code duplicated, block: B:151:0x0233 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:152:0x0235  */
    /* JADX WARN: Code duplicated, block: B:155:0x0258  */
    /* JADX WARN: Code duplicated, block: B:156:0x025b  */
    /* JADX WARN: Code duplicated, block: B:159:0x026e  */
    /* JADX WARN: Code duplicated, block: B:161:0x0272  */
    /* JADX WARN: Code duplicated, block: B:164:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:166:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:167:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:170:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:171:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:174:0x0304 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:176:0x0309  */
    /* JADX WARN: Code duplicated, block: B:178:0x0320  */
    /* JADX WARN: Code duplicated, block: B:181:0x033a  */
    /* JADX WARN: Code duplicated, block: B:183:0x0348  */
    /* JADX WARN: Code duplicated, block: B:186:0x035a  */
    /* JADX WARN: Code duplicated, block: B:189:0x0362 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:190:0x0364  */
    /* JADX WARN: Code duplicated, block: B:192:0x0389  */
    /* JADX WARN: Code duplicated, block: B:194:0x0399  */
    /* JADX WARN: Code duplicated, block: B:197:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:199:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x006f  */
    /* JADX WARN: Code duplicated, block: B:39:0x0074  */
    /* JADX WARN: Code duplicated, block: B:41:0x0078  */
    /* JADX WARN: Code duplicated, block: B:43:0x0080  */
    /* JADX WARN: Code duplicated, block: B:44:0x0083  */
    /* JADX WARN: Code duplicated, block: B:48:0x008c  */
    /* JADX WARN: Code duplicated, block: B:49:0x0091  */
    /* JADX WARN: Code duplicated, block: B:51:0x0097  */
    /* JADX WARN: Code duplicated, block: B:53:0x009d  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:58:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:65:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:75:0x00db  */
    /* JADX WARN: Code duplicated, block: B:79:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:85:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:87:0x0100  */
    /* JADX WARN: Code duplicated, block: B:88:0x0102  */
    /* JADX WARN: Code duplicated, block: B:90:0x0105  */
    /* JADX WARN: Code duplicated, block: B:93:0x0110 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x0112  */
    /* JADX WARN: Code duplicated, block: B:95:0x0115  */
    /* JADX WARN: Code duplicated, block: B:99:0x0136  */
    public static final void k(final String str, final String str2, final String str3, boolean z, boolean z2, int i, final et5 et5Var, final gt5 gt5Var, final et5 et5Var2, uu5 uu5Var, final int i2, final int i3) {
        int i4;
        final boolean z3;
        int i5;
        boolean z4;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z5;
        final et5 et5Var3;
        et5 et5Var4;
        final int i10;
        final boolean z6;
        f0d f0dVarW;
        final boolean z7;
        final boolean z8;
        Object objT;
        jy1 jy1Var;
        final e4a e4aVar;
        Object objT2;
        Object objT3;
        final e4a e4aVar2;
        Object objT4;
        final e4a e4aVar3;
        Object objT5;
        final d5g d5gVar;
        int i11;
        int i12;
        boolean z9;
        int i13;
        boolean z10;
        boolean z11;
        Object objT6;
        Object objT7;
        final int length;
        final boolean z12;
        final boolean z13;
        final boolean z14;
        boolean z15;
        boolean z16;
        int i14;
        boolean z17;
        boolean z18;
        Object objT8;
        boolean z19;
        cz2 cz2Var;
        boolean z20;
        jy1 jy1Var2;
        boolean z21;
        boolean z22;
        Object objT9;
        byte b2;
        boolean z23;
        Object objT10;
        Object objT11;
        e4a e4aVar4;
        boolean z24;
        Object objT12;
        String str4;
        int i15;
        int i16;
        int i17;
        uu5 uu5Var2 = uu5Var;
        str.getClass();
        str2.getClass();
        et5Var.getClass();
        gt5Var.getClass();
        uu5Var2.k0(-1056928588);
        if ((i2 & 6) == 0) {
            i4 = (uu5Var2.g(str) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= uu5Var2.g(str2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= uu5Var2.g(str3) ? 256 : 128;
        }
        int i18 = i3 & 8;
        if (i18 == 0) {
            if ((i2 & 3072) == 0) {
                z3 = z;
                i4 |= uu5Var2.h(z3) ? 2048 : 1024;
            }
            i5 = i3 & 16;
            if (i5 != 0) {
                if ((i2 & 24576) == 0) {
                    z4 = z2;
                    if (uu5Var2.h(z4)) {
                        i6 = 16384;
                    } else {
                        i6 = 8192;
                    }
                    i4 |= i6;
                }
                i7 = i3 & 32;
                if (i7 != 0) {
                    i4 |= 196608;
                    i8 = i;
                } else {
                    i8 = i;
                    if ((i2 & 196608) == 0) {
                        if (uu5Var2.e(i8)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i4 |= i9;
                    }
                }
                if ((i2 & 1572864) == 0) {
                    if (uu5Var2.i(et5Var)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i4 |= i17;
                }
                if ((i2 & 12582912) == 0) {
                    if (uu5Var2.i(gt5Var)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i4 |= i16;
                }
                if ((i2 & 100663296) == 0) {
                    if (uu5Var2.i(et5Var2)) {
                        i15 = 67108864;
                    } else {
                        i15 = 33554432;
                    }
                    i4 |= i15;
                }
                if ((i4 & 38347923) != 38347922) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (uu5Var2.Y(i4 & 1, z5)) {
                    if (i18 != 0) {
                        z7 = false;
                    } else {
                        z7 = z3;
                    }
                    if (i5 != 0) {
                        z8 = false;
                    } else {
                        z8 = z4;
                    }
                    if (i7 != 0) {
                        i8 = 500;
                    }
                    objT = uu5Var2.T();
                    jy1Var = a13.a;
                    if (objT == jy1Var) {
                        if (str3 == null) {
                            str4 = "";
                        } else {
                            str4 = str3;
                        }
                        int length2 = str4.length();
                        objT = tl8.B(new c4h(4, ual.c(length2, length2), str4));
                        uu5Var2 = uu5Var;
                        uu5Var2.t0(objT);
                    }
                    e4aVar = (e4a) objT;
                    objT2 = uu5Var2.T();
                    if (objT2 == jy1Var) {
                        objT2 = fk2.g(uu5Var2);
                    }
                    final ck5 ck5Var = (ck5) objT2;
                    final e1g e1gVar = (e1g) uu5Var2.k(x13.m);
                    objT3 = uu5Var2.T();
                    if (objT3 == jy1Var) {
                        objT3 = tl8.B(Boolean.FALSE);
                        uu5Var2.t0(objT3);
                    }
                    e4aVar2 = (e4a) objT3;
                    objT4 = uu5Var2.T();
                    if (objT4 == jy1Var) {
                        objT4 = tl8.B(Boolean.FALSE);
                        uu5Var2.t0(objT4);
                    }
                    e4aVar3 = (e4a) objT4;
                    objT5 = uu5Var2.T();
                    if (objT5 == jy1Var) {
                        objT5 = gzf.a(new nda(str3, e4aVar, (byte) 0));
                        uu5Var2.t0(objT5);
                    }
                    d5gVar = (d5g) objT5;
                    i11 = i4 & 7168;
                    i12 = i4;
                    if (i11 == 2048) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean z25 = z9;
                    i13 = i12 & 57344;
                    if (i13 == 16384) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = z25 | z10;
                    objT6 = uu5Var2.T();
                    if (z11 || objT6 == jy1Var) {
                        objT6 = new oda(z7, z8, d5gVar, e4aVar2);
                        uu5Var2.t0(objT6);
                    }
                    xqe xqeVarJ = i53.J(6, 0, (gt5) objT6, uu5Var2);
                    objT7 = uu5Var2.T();
                    if (objT7 == jy1Var) {
                        objT7 = tl8.B(Boolean.FALSE);
                        uu5Var2.t0(objT7);
                    }
                    final e4a e4aVar5 = (e4a) objT7;
                    length = ((c4h) e4aVar.getValue()).a.t.length();
                    if (length > i8) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (length > ((int) (((double) i8) * 0.9d))) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (!xcg.X0(((c4h) e4aVar.getValue()).a.t) || z12) {
                        z14 = false;
                    } else {
                        z14 = true;
                    }
                    if (i11 == 2048) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    if (i13 == 16384) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    boolean z26 = z15 | z16;
                    i14 = i12 & 3670016;
                    if (i14 == 1048576) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    z18 = z26 | z17;
                    objT8 = uu5Var2.T();
                    if (z18 || objT8 == jy1Var) {
                        final boolean z27 = z8;
                        objT8 = new et5() { // from class: pda
                            @Override // defpackage.et5
                            public final Object b() {
                                boolean zBooleanValue = ((Boolean) d5gVar.getValue()).booleanValue();
                                boolean z28 = z7;
                                boolean z29 = z27;
                                if (zBooleanValue && !z28 && !z29) {
                                    e4aVar2.setValue(Boolean.TRUE);
                                } else if (!z28 && !z29) {
                                    et5Var.b();
                                }
                                return woi.a;
                            }
                        };
                        z8 = z27;
                        uu5Var2.t0(objT8);
                    }
                    final et5 et5Var5 = (et5) objT8;
                    if (cf4.b(((Configuration) uu5Var2.k(st.a)).screenHeightDp, 500.0f) < 0) {
                        z19 = true;
                    } else {
                        z19 = false;
                    }
                    final boolean z28 = z7;
                    long j = ((pl8) uu5Var2.k(sl8.a)).a.I;
                    if (z19) {
                        cz2Var = null;
                    } else {
                        cz2Var = pyk.G;
                    }
                    final boolean z29 = z19;
                    final int i19 = i8;
                    z20 = z8;
                    et5Var4 = et5Var2;
                    qf2.a(et5Var5, null, xqeVarJ, j, null, cz2Var, new dp7((byte) 19), ul8.N(-1955465843, new vt5() { // from class: qda
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // defpackage.vt5
                        public final Object g(Object obj, Object obj2, Object obj3) {
                            pr9 pr9Var;
                            e00 e00Var;
                            rg1 rg1Var;
                            e00 e00Var2;
                            e00 e00Var3;
                            e00 e00Var4;
                            et5 et5Var6;
                            byte b3;
                            long jC;
                            long jC2;
                            e4a e4aVar6;
                            uu5 uu5Var3 = (uu5) obj2;
                            int iIntValue = ((Integer) obj3).intValue();
                            rg1 rg1Var2 = xe8.u;
                            ((do2) obj).getClass();
                            if (uu5Var3.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                                pr9 pr9Var2 = pr9.q;
                                byte b4 = 2;
                                sr9 sr9VarN = hoe.N(leg.J0(leg.H0(ttf.x(ttf.f(pr9Var2, 1.0f), 3), 20.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, z29 ? 8.0f : 32.0f, 7));
                                pg1 pg1Var = xe8.H;
                                be0 be0Var = jn4.c;
                                bo2 bo2VarA = zn2.a(be0Var, pg1Var, uu5Var3, 48);
                                int iHashCode = Long.hashCode(uu5Var3.U);
                                scb scbVarM = uu5Var3.m();
                                sr9 sr9VarF0 = v7h.f0(uu5Var3, sr9VarN);
                                u03.d.getClass();
                                uu5Var3.m0();
                                boolean z30 = uu5Var3.T;
                                et5 et5Var7 = ci7.l0;
                                if (z30) {
                                    uu5Var3.l(et5Var7);
                                } else {
                                    uu5Var3.w0();
                                }
                                e00 e00Var5 = akd.y;
                                tl8.P(e00Var5, uu5Var3, bo2VarA);
                                e00 e00Var6 = akd.x;
                                tl8.P(e00Var6, uu5Var3, scbVarM);
                                Integer numValueOf = Integer.valueOf(iHashCode);
                                e00 e00Var7 = akd.z;
                                tl8.P(e00Var7, uu5Var3, numValueOf);
                                tl8.K(uu5Var3);
                                e00 e00Var8 = akd.w;
                                tl8.P(e00Var8, uu5Var3, sr9VarF0);
                                sr9 sr9VarF = ttf.f(pr9Var2, 1.0f);
                                xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var3, 48);
                                int iHashCode2 = Long.hashCode(uu5Var3.U);
                                scb scbVarM2 = uu5Var3.m();
                                sr9 sr9VarF1 = v7h.f0(uu5Var3, sr9VarF);
                                uu5Var3.m0();
                                if (uu5Var3.T) {
                                    uu5Var3.l(et5Var7);
                                } else {
                                    uu5Var3.w0();
                                }
                                tl8.P(e00Var5, uu5Var3, xhdVarA);
                                tl8.P(e00Var6, uu5Var3, scbVarM2);
                                tb2.x(iHashCode2, uu5Var3, e00Var7, uu5Var3);
                                tl8.P(e00Var8, uu5Var3, sr9VarF1);
                                long jC3 = wl2.c(0.7f, akd.n(uu5Var3).q);
                                boolean z31 = z28;
                                boolean z32 = z8;
                                rpe.y(et5Var5, null, (z31 || z32) ? false : true, null, null, null, ul8.N(-881517866, new zj0(jC3, b4), uu5Var3), uu5Var3, 805306368, 506);
                                r4h.b(str, new xj7(1.0f, true), 0L, null, 0L, null, po5.A, 0L, null, new xyg(3), 0L, 2, false, 1, 0, null, akd.o(uu5Var3).h, uu5Var3, 1572864, 24960, 109500);
                                uu5 uu5Var4 = uu5Var3;
                                String str5 = str3;
                                Object obj4 = a13.a;
                                if (str5 == null || et5Var2 == null) {
                                    pr9Var = pr9Var2;
                                    e00Var = e00Var8;
                                    rg1Var = rg1Var2;
                                    e00Var2 = e00Var5;
                                    e00Var3 = e00Var6;
                                    e00Var4 = e00Var7;
                                    et5Var6 = et5Var7;
                                    b3 = 1;
                                    uu5Var4.i0(526474543);
                                    uu5Var4.r(false);
                                } else {
                                    uu5Var4.i0(524603476);
                                    rg1Var = rg1Var2;
                                    wa9 wa9VarC = tn1.c(rg1Var, false);
                                    int iHashCode3 = Long.hashCode(uu5Var4.U);
                                    scb scbVarM3 = uu5Var4.m();
                                    pr9Var = pr9Var2;
                                    sr9 sr9VarF2 = v7h.f0(uu5Var4, pr9Var);
                                    uu5Var4.m0();
                                    et5Var6 = et5Var7;
                                    if (uu5Var4.T) {
                                        uu5Var4.l(et5Var6);
                                    } else {
                                        uu5Var4.w0();
                                    }
                                    tl8.P(e00Var5, uu5Var4, wa9VarC);
                                    tl8.P(e00Var6, uu5Var4, scbVarM3);
                                    tb2.x(iHashCode3, uu5Var4, e00Var7, uu5Var4);
                                    tl8.P(e00Var8, uu5Var4, sr9VarF2);
                                    Object obj5 = e1gVar;
                                    boolean zG = uu5Var4.g(obj5);
                                    Object objT13 = uu5Var4.T();
                                    e4a e4aVar7 = e4aVar5;
                                    if (zG || objT13 == obj4) {
                                        objT13 = new ly9(obj5, e4aVar7, (byte) 3);
                                        uu5Var4.t0(objT13);
                                    }
                                    e00Var = e00Var8;
                                    e00Var3 = e00Var6;
                                    e00Var2 = e00Var5;
                                    e00Var4 = e00Var7;
                                    ick.g((et5) objT13, null, (z31 || z32) ? false : true, null, null, null, pyk.H, uu5Var4, 1572864, 58);
                                    boolean zBooleanValue = ((Boolean) e4aVar7.getValue()).booleanValue();
                                    Object objT14 = uu5Var4.T();
                                    if (objT14 == obj4) {
                                        e4aVar6 = e4aVar7;
                                        objT14 = new my9(e4aVar6, (byte) 7);
                                        uu5Var4.t0(objT14);
                                    } else {
                                        e4aVar6 = e4aVar7;
                                    }
                                    b3 = 1;
                                    cz1.e(zBooleanValue, (et5) objT14, null, 0L, ul8.N(1300045629, new qs5(e4aVar6, e4aVar3, b3), uu5Var4), uu5Var4, 24624);
                                    uu5Var4 = uu5Var4;
                                    uu5Var4.r(true);
                                    uu5Var4.r(false);
                                }
                                gt5 gt5Var2 = gt5Var;
                                boolean zG2 = uu5Var4.g(gt5Var2);
                                Object objT15 = uu5Var4.T();
                                e4a e4aVar8 = e4aVar;
                                if (zG2 || objT15 == obj4) {
                                    objT15 = new fl3(gt5Var2, e4aVar8, (byte) 5);
                                    uu5Var4.t0(objT15);
                                }
                                et5 et5Var8 = (et5) objT15;
                                boolean z33 = z14;
                                byte b5 = (!z33 || z31 || z32) ? (byte) 0 : b3;
                                s1b s1bVar = qr1.a;
                                if (z33) {
                                    uu5Var4.i0(526870134);
                                    jC = akd.n(uu5Var4).a;
                                    uu5Var4.r(false);
                                } else {
                                    uu5Var4.i0(526965025);
                                    jC = wl2.c(0.3f, akd.n(uu5Var4).q);
                                    uu5Var4.r(false);
                                }
                                uu5 uu5Var5 = uu5Var4;
                                boolean z34 = b3;
                                rpe.y(et5Var8, null, b5, null, qr1.k(0L, jC, uu5Var5, 7), null, ul8.N(1479793599, new u10((byte) 13, z31), uu5Var5), uu5Var5, 805306368, 490);
                                uu5Var5.r(z34);
                                sr9 sr9VarC0 = bf3.c0(b3.i(1.0f, ttf.f(pr9Var, 1.0f), false), bf3.a0(uu5Var5), z34);
                                bo2 bo2VarA2 = zn2.a(be0Var, xe8.G, uu5Var5, 0);
                                int iHashCode4 = Long.hashCode(uu5Var5.U);
                                scb scbVarM4 = uu5Var5.m();
                                sr9 sr9VarF3 = v7h.f0(uu5Var5, sr9VarC0);
                                uu5Var5.m0();
                                if (uu5Var5.T) {
                                    uu5Var5.l(et5Var6);
                                } else {
                                    uu5Var5.w0();
                                }
                                e00 e00Var9 = e00Var2;
                                tl8.P(e00Var9, uu5Var5, bo2VarA2);
                                e00 e00Var10 = e00Var3;
                                tl8.P(e00Var10, uu5Var5, scbVarM4);
                                e00 e00Var11 = e00Var4;
                                tb2.x(iHashCode4, uu5Var5, e00Var11, uu5Var5);
                                e00 e00Var12 = e00Var;
                                tl8.P(e00Var12, uu5Var5, sr9VarF3);
                                sr9 sr9VarD = cg5.d(pr9Var, 16.0f, uu5Var5, pr9Var, 1.0f);
                                wa9 wa9VarC2 = tn1.c(rg1Var, false);
                                int iHashCode5 = Long.hashCode(uu5Var5.U);
                                scb scbVarM5 = uu5Var5.m();
                                sr9 sr9VarF4 = v7h.f0(uu5Var5, sr9VarD);
                                uu5Var5.m0();
                                if (uu5Var5.T) {
                                    uu5Var5.l(et5Var6);
                                } else {
                                    uu5Var5.w0();
                                }
                                tl8.P(e00Var9, uu5Var5, wa9VarC2);
                                tl8.P(e00Var10, uu5Var5, scbVarM5);
                                tb2.x(iHashCode5, uu5Var5, e00Var11, uu5Var5);
                                tl8.P(e00Var12, uu5Var5, sr9VarF4);
                                c4h c4hVar = (c4h) e4aVar8.getValue();
                                sr9 sr9VarD2 = d77.d(ttf.i(ttf.f(pr9Var, 1.0f), 150.0f, 300.0f), ck5Var);
                                t5h t5hVar = akd.o(uu5Var5).k;
                                xd7 xd7Var = new xd7(3, 0, 0, 126);
                                pr9 pr9Var3 = pr9Var;
                                s0h s0hVarL = g.l(0L, 0L, 0L, 0L, akd.n(uu5Var5).a, wl2.c(0.5f, akd.n(uu5Var5).A), akd.n(uu5Var5).w, uu5Var5, 2147461119);
                                z3g z3gVar = new z3g(12.0f, 12.0f, 12.0f, 12.0f);
                                boolean z35 = (z31 || z32) ? false : true;
                                Object objT16 = uu5Var5.T();
                                if (objT16 == obj4) {
                                    objT16 = new vj3(e4aVar8, (byte) 23);
                                    uu5Var5.t0(objT16);
                                }
                                cz2 cz2Var2 = pyk.K;
                                boolean z36 = z12;
                                wj7.m(c4hVar, (gt5) objT16, sr9VarD2, z35, t5hVar, cz2Var2, z36, null, xd7Var, null, 0, 0, z3gVar, s0hVarL, uu5Var5, 12582960, 196608, 0, 2056016);
                                String str6 = length + "/" + i19;
                                t5h t5hVar2 = akd.o(uu5Var5).o;
                                if (z36) {
                                    uu5Var5.i0(727912736);
                                    jC2 = akd.n(uu5Var5).w;
                                    uu5Var5.r(false);
                                } else if (z13) {
                                    uu5Var5.i0(727915139);
                                    jC2 = akd.n(uu5Var5).j;
                                    uu5Var5.r(false);
                                } else {
                                    uu5Var5.i0(727917741);
                                    jC2 = wl2.c(0.5f, akd.n(uu5Var5).q);
                                    uu5Var5.r(false);
                                }
                                r4h.b(str6, leg.F0(yn1.a.a(pr9Var3, xe8.C), 12.0f), jC2, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar2, uu5Var5, 0, 0, 131064);
                                b3.t(uu5Var5, true, pr9Var3, 8.0f, uu5Var5);
                                r4h.b(ual.d0(R.string.note_privacy_hint, uu5Var5), leg.H0(ttf.f(pr9Var3, 1.0f), 4.0f, 0.0f, 2), akd.n(uu5Var5).s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var5).l, uu5Var5, 48, 0, 131064);
                                uu5Var5.r(true);
                                uu5Var5.r(true);
                            } else {
                                uu5Var3.b0();
                            }
                            return woi.a;
                        }
                    }, uu5Var), uu5Var, 12582912, 18);
                    uu5Var2 = uu5Var;
                    if (((Boolean) e4aVar2.getValue()).booleanValue()) {
                        uu5Var2.i0(-544087169);
                        objT11 = uu5Var2.T();
                        jy1Var2 = jy1Var;
                        if (objT11 == jy1Var2) {
                            e4aVar4 = e4aVar2;
                            objT11 = new my9(e4aVar4, (byte) 8);
                            uu5Var2.t0(objT11);
                        } else {
                            e4aVar4 = e4aVar2;
                        }
                        et5 et5Var6 = (et5) objT11;
                        if (i14 == 1048576) {
                            z24 = true;
                        } else {
                            z24 = false;
                        }
                        objT12 = uu5Var2.T();
                        if (!z24 || objT12 == jy1Var2) {
                            et5Var3 = et5Var;
                            objT12 = new pa0(et5Var3, e4aVar4, (byte) 19);
                            uu5Var2.t0(objT12);
                        } else {
                            et5Var3 = et5Var;
                        }
                        c(et5Var6, (et5) objT12, uu5Var2, 6);
                        z21 = false;
                        uu5Var2.r(false);
                    } else {
                        et5Var3 = et5Var;
                        jy1Var2 = jy1Var;
                        z21 = false;
                        uu5Var2.i0(-543857490);
                        uu5Var2.r(false);
                    }
                    if (((Boolean) e4aVar3.getValue()).booleanValue()) {
                        uu5Var2.i0(-543815330);
                        objT9 = uu5Var2.T();
                        b2 = 9;
                        if (objT9 == jy1Var2) {
                            objT9 = new my9(e4aVar3, b2);
                            uu5Var2.t0(objT9);
                        }
                        et5 et5Var7 = (et5) objT9;
                        z23 = (i12 & 234881024) != 67108864 ? z21 : true;
                        objT10 = uu5Var2.T();
                        if (z23 || objT10 == jy1Var2) {
                            objT10 = new ga(et5Var4, (byte) 22);
                            uu5Var2.t0(objT10);
                        }
                        a(str2, z20, et5Var7, (et5) objT10, uu5Var2, ((i12 >> 3) & 14) | 384 | ((i12 >> 9) & 112));
                        z22 = z20;
                        uu5Var2.r(z21);
                    } else {
                        z22 = z20;
                        uu5Var2.i0(-543553938);
                        uu5Var2.r(z21);
                    }
                    z6 = z22;
                    z3 = z28;
                    i10 = i19;
                } else {
                    et5Var3 = et5Var;
                    et5Var4 = et5Var2;
                    uu5Var2.b0();
                    i10 = i8;
                    z6 = z4;
                }
                f0dVarW = uu5Var2.w();
                if (f0dVarW != null) {
                    final et5 et5Var8 = et5Var4;
                    f0dVarW.d = new ut5() { // from class: mda
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            yg7.k(str, str2, str3, z3, z6, i10, et5Var3, gt5Var, et5Var8, (uu5) obj, nal.K(i2 | 1), i3);
                            return woi.a;
                        }
                    };
                }
            }
            i4 |= 24576;
            z4 = z2;
            i7 = i3 & 32;
            if (i7 != 0) {
                i4 |= 196608;
                i8 = i;
            } else {
                i8 = i;
                if ((i2 & 196608) == 0) {
                    if (uu5Var2.e(i8)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i4 |= i9;
                }
            }
            if ((i2 & 1572864) == 0) {
                if (uu5Var2.i(et5Var)) {
                    i17 = 1048576;
                } else {
                    i17 = 524288;
                }
                i4 |= i17;
            }
            if ((i2 & 12582912) == 0) {
                if (uu5Var2.i(gt5Var)) {
                    i16 = 8388608;
                } else {
                    i16 = 4194304;
                }
                i4 |= i16;
            }
            if ((i2 & 100663296) == 0) {
                if (uu5Var2.i(et5Var2)) {
                    i15 = 67108864;
                } else {
                    i15 = 33554432;
                }
                i4 |= i15;
            }
            if ((i4 & 38347923) != 38347922) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (uu5Var2.Y(i4 & 1, z5)) {
                if (i18 != 0) {
                    z7 = false;
                } else {
                    z7 = z3;
                }
                if (i5 != 0) {
                    z8 = false;
                } else {
                    z8 = z4;
                }
                if (i7 != 0) {
                    i8 = 500;
                }
                objT = uu5Var2.T();
                jy1Var = a13.a;
                if (objT == jy1Var) {
                    if (str3 == null) {
                        str4 = "";
                    } else {
                        str4 = str3;
                    }
                    int length3 = str4.length();
                    objT = tl8.B(new c4h(4, ual.c(length3, length3), str4));
                    uu5Var2 = uu5Var;
                    uu5Var2.t0(objT);
                }
                e4aVar = (e4a) objT;
                objT2 = uu5Var2.T();
                if (objT2 == jy1Var) {
                    objT2 = fk2.g(uu5Var2);
                }
                final ck5 ck5Var2 = (ck5) objT2;
                final e1g e1gVar2 = (e1g) uu5Var2.k(x13.m);
                objT3 = uu5Var2.T();
                if (objT3 == jy1Var) {
                    objT3 = tl8.B(Boolean.FALSE);
                    uu5Var2.t0(objT3);
                }
                e4aVar2 = (e4a) objT3;
                objT4 = uu5Var2.T();
                if (objT4 == jy1Var) {
                    objT4 = tl8.B(Boolean.FALSE);
                    uu5Var2.t0(objT4);
                }
                e4aVar3 = (e4a) objT4;
                objT5 = uu5Var2.T();
                if (objT5 == jy1Var) {
                    objT5 = gzf.a(new nda(str3, e4aVar, (byte) 0));
                    uu5Var2.t0(objT5);
                }
                d5gVar = (d5g) objT5;
                i11 = i4 & 7168;
                i12 = i4;
                if (i11 == 2048) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                boolean z210 = z9;
                i13 = i12 & 57344;
                if (i13 == 16384) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                z11 = z210 | z10;
                objT6 = uu5Var2.T();
                if (z11) {
                    objT6 = new oda(z7, z8, d5gVar, e4aVar2);
                    uu5Var2.t0(objT6);
                } else {
                    objT6 = new oda(z7, z8, d5gVar, e4aVar2);
                    uu5Var2.t0(objT6);
                }
                xqe xqeVarJ2 = i53.J(6, 0, (gt5) objT6, uu5Var2);
                objT7 = uu5Var2.T();
                if (objT7 == jy1Var) {
                    objT7 = tl8.B(Boolean.FALSE);
                    uu5Var2.t0(objT7);
                }
                final e4a e4aVar6 = (e4a) objT7;
                length = ((c4h) e4aVar.getValue()).a.t.length();
                if (length > i8) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (length > ((int) (((double) i8) * 0.9d))) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if (xcg.X0(((c4h) e4aVar.getValue()).a.t)) {
                    z14 = false;
                } else {
                    z14 = false;
                }
                if (i11 == 2048) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                if (i13 == 16384) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                boolean z211 = z15 | z16;
                i14 = i12 & 3670016;
                if (i14 == 1048576) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                z18 = z211 | z17;
                objT8 = uu5Var2.T();
                if (z18) {
                    final boolean z212 = z8;
                    objT8 = new et5() { // from class: pda
                        @Override // defpackage.et5
                        public final Object b() {
                            boolean zBooleanValue = ((Boolean) d5gVar.getValue()).booleanValue();
                            boolean z213 = z7;
                            boolean z214 = z212;
                            if (zBooleanValue && !z213 && !z214) {
                                e4aVar2.setValue(Boolean.TRUE);
                            } else if (!z213 && !z214) {
                                et5Var.b();
                            }
                            return woi.a;
                        }
                    };
                    z8 = z212;
                    uu5Var2.t0(objT8);
                } else {
                    final boolean z213 = z8;
                    objT8 = new et5() { // from class: pda
                        @Override // defpackage.et5
                        public final Object b() {
                            boolean zBooleanValue = ((Boolean) d5gVar.getValue()).booleanValue();
                            boolean z214 = z7;
                            boolean z215 = z213;
                            if (zBooleanValue && !z214 && !z215) {
                                e4aVar2.setValue(Boolean.TRUE);
                            } else if (!z214 && !z215) {
                                et5Var.b();
                            }
                            return woi.a;
                        }
                    };
                    z8 = z213;
                    uu5Var2.t0(objT8);
                }
                final et5 et5Var9 = (et5) objT8;
                if (cf4.b(((Configuration) uu5Var2.k(st.a)).screenHeightDp, 500.0f) < 0) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                final boolean z214 = z7;
                long j2 = ((pl8) uu5Var2.k(sl8.a)).a.I;
                if (z19) {
                    cz2Var = null;
                } else {
                    cz2Var = pyk.G;
                }
                final boolean z215 = z19;
                final int i110 = i8;
                z20 = z8;
                et5Var4 = et5Var2;
                qf2.a(et5Var9, null, xqeVarJ2, j2, null, cz2Var, new dp7((byte) 19), ul8.N(-1955465843, new vt5() { // from class: qda
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // defpackage.vt5
                    public final Object g(Object obj, Object obj2, Object obj3) {
                        pr9 pr9Var;
                        e00 e00Var;
                        rg1 rg1Var;
                        e00 e00Var2;
                        e00 e00Var3;
                        e00 e00Var4;
                        et5 et5Var10;
                        byte b3;
                        long jC;
                        long jC2;
                        e4a e4aVar7;
                        uu5 uu5Var3 = (uu5) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        rg1 rg1Var2 = xe8.u;
                        ((do2) obj).getClass();
                        if (uu5Var3.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                            pr9 pr9Var2 = pr9.q;
                            byte b4 = 2;
                            sr9 sr9VarN = hoe.N(leg.J0(leg.H0(ttf.x(ttf.f(pr9Var2, 1.0f), 3), 20.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, z215 ? 8.0f : 32.0f, 7));
                            pg1 pg1Var = xe8.H;
                            be0 be0Var = jn4.c;
                            bo2 bo2VarA = zn2.a(be0Var, pg1Var, uu5Var3, 48);
                            int iHashCode = Long.hashCode(uu5Var3.U);
                            scb scbVarM = uu5Var3.m();
                            sr9 sr9VarF0 = v7h.f0(uu5Var3, sr9VarN);
                            u03.d.getClass();
                            uu5Var3.m0();
                            boolean z30 = uu5Var3.T;
                            et5 et5Var11 = ci7.l0;
                            if (z30) {
                                uu5Var3.l(et5Var11);
                            } else {
                                uu5Var3.w0();
                            }
                            e00 e00Var5 = akd.y;
                            tl8.P(e00Var5, uu5Var3, bo2VarA);
                            e00 e00Var6 = akd.x;
                            tl8.P(e00Var6, uu5Var3, scbVarM);
                            Integer numValueOf = Integer.valueOf(iHashCode);
                            e00 e00Var7 = akd.z;
                            tl8.P(e00Var7, uu5Var3, numValueOf);
                            tl8.K(uu5Var3);
                            e00 e00Var8 = akd.w;
                            tl8.P(e00Var8, uu5Var3, sr9VarF0);
                            sr9 sr9VarF = ttf.f(pr9Var2, 1.0f);
                            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var3, 48);
                            int iHashCode2 = Long.hashCode(uu5Var3.U);
                            scb scbVarM2 = uu5Var3.m();
                            sr9 sr9VarF1 = v7h.f0(uu5Var3, sr9VarF);
                            uu5Var3.m0();
                            if (uu5Var3.T) {
                                uu5Var3.l(et5Var11);
                            } else {
                                uu5Var3.w0();
                            }
                            tl8.P(e00Var5, uu5Var3, xhdVarA);
                            tl8.P(e00Var6, uu5Var3, scbVarM2);
                            tb2.x(iHashCode2, uu5Var3, e00Var7, uu5Var3);
                            tl8.P(e00Var8, uu5Var3, sr9VarF1);
                            long jC3 = wl2.c(0.7f, akd.n(uu5Var3).q);
                            boolean z31 = z214;
                            boolean z32 = z8;
                            rpe.y(et5Var9, null, (z31 || z32) ? false : true, null, null, null, ul8.N(-881517866, new zj0(jC3, b4), uu5Var3), uu5Var3, 805306368, 506);
                            r4h.b(str, new xj7(1.0f, true), 0L, null, 0L, null, po5.A, 0L, null, new xyg(3), 0L, 2, false, 1, 0, null, akd.o(uu5Var3).h, uu5Var3, 1572864, 24960, 109500);
                            uu5 uu5Var4 = uu5Var3;
                            String str5 = str3;
                            Object obj4 = a13.a;
                            if (str5 == null || et5Var2 == null) {
                                pr9Var = pr9Var2;
                                e00Var = e00Var8;
                                rg1Var = rg1Var2;
                                e00Var2 = e00Var5;
                                e00Var3 = e00Var6;
                                e00Var4 = e00Var7;
                                et5Var10 = et5Var11;
                                b3 = 1;
                                uu5Var4.i0(526474543);
                                uu5Var4.r(false);
                            } else {
                                uu5Var4.i0(524603476);
                                rg1Var = rg1Var2;
                                wa9 wa9VarC = tn1.c(rg1Var, false);
                                int iHashCode3 = Long.hashCode(uu5Var4.U);
                                scb scbVarM3 = uu5Var4.m();
                                pr9Var = pr9Var2;
                                sr9 sr9VarF2 = v7h.f0(uu5Var4, pr9Var);
                                uu5Var4.m0();
                                et5Var10 = et5Var11;
                                if (uu5Var4.T) {
                                    uu5Var4.l(et5Var10);
                                } else {
                                    uu5Var4.w0();
                                }
                                tl8.P(e00Var5, uu5Var4, wa9VarC);
                                tl8.P(e00Var6, uu5Var4, scbVarM3);
                                tb2.x(iHashCode3, uu5Var4, e00Var7, uu5Var4);
                                tl8.P(e00Var8, uu5Var4, sr9VarF2);
                                Object obj5 = e1gVar2;
                                boolean zG = uu5Var4.g(obj5);
                                Object objT13 = uu5Var4.T();
                                e4a e4aVar8 = e4aVar6;
                                if (zG || objT13 == obj4) {
                                    objT13 = new ly9(obj5, e4aVar8, (byte) 3);
                                    uu5Var4.t0(objT13);
                                }
                                e00Var = e00Var8;
                                e00Var3 = e00Var6;
                                e00Var2 = e00Var5;
                                e00Var4 = e00Var7;
                                ick.g((et5) objT13, null, (z31 || z32) ? false : true, null, null, null, pyk.H, uu5Var4, 1572864, 58);
                                boolean zBooleanValue = ((Boolean) e4aVar8.getValue()).booleanValue();
                                Object objT14 = uu5Var4.T();
                                if (objT14 == obj4) {
                                    e4aVar7 = e4aVar8;
                                    objT14 = new my9(e4aVar7, (byte) 7);
                                    uu5Var4.t0(objT14);
                                } else {
                                    e4aVar7 = e4aVar8;
                                }
                                b3 = 1;
                                cz1.e(zBooleanValue, (et5) objT14, null, 0L, ul8.N(1300045629, new qs5(e4aVar7, e4aVar3, b3), uu5Var4), uu5Var4, 24624);
                                uu5Var4 = uu5Var4;
                                uu5Var4.r(true);
                                uu5Var4.r(false);
                            }
                            gt5 gt5Var2 = gt5Var;
                            boolean zG2 = uu5Var4.g(gt5Var2);
                            Object objT15 = uu5Var4.T();
                            e4a e4aVar9 = e4aVar;
                            if (zG2 || objT15 == obj4) {
                                objT15 = new fl3(gt5Var2, e4aVar9, (byte) 5);
                                uu5Var4.t0(objT15);
                            }
                            et5 et5Var12 = (et5) objT15;
                            boolean z33 = z14;
                            byte b5 = (!z33 || z31 || z32) ? (byte) 0 : b3;
                            s1b s1bVar = qr1.a;
                            if (z33) {
                                uu5Var4.i0(526870134);
                                jC = akd.n(uu5Var4).a;
                                uu5Var4.r(false);
                            } else {
                                uu5Var4.i0(526965025);
                                jC = wl2.c(0.3f, akd.n(uu5Var4).q);
                                uu5Var4.r(false);
                            }
                            uu5 uu5Var5 = uu5Var4;
                            boolean z34 = b3;
                            rpe.y(et5Var12, null, b5, null, qr1.k(0L, jC, uu5Var5, 7), null, ul8.N(1479793599, new u10((byte) 13, z31), uu5Var5), uu5Var5, 805306368, 490);
                            uu5Var5.r(z34);
                            sr9 sr9VarC0 = bf3.c0(b3.i(1.0f, ttf.f(pr9Var, 1.0f), false), bf3.a0(uu5Var5), z34);
                            bo2 bo2VarA2 = zn2.a(be0Var, xe8.G, uu5Var5, 0);
                            int iHashCode4 = Long.hashCode(uu5Var5.U);
                            scb scbVarM4 = uu5Var5.m();
                            sr9 sr9VarF3 = v7h.f0(uu5Var5, sr9VarC0);
                            uu5Var5.m0();
                            if (uu5Var5.T) {
                                uu5Var5.l(et5Var10);
                            } else {
                                uu5Var5.w0();
                            }
                            e00 e00Var9 = e00Var2;
                            tl8.P(e00Var9, uu5Var5, bo2VarA2);
                            e00 e00Var10 = e00Var3;
                            tl8.P(e00Var10, uu5Var5, scbVarM4);
                            e00 e00Var11 = e00Var4;
                            tb2.x(iHashCode4, uu5Var5, e00Var11, uu5Var5);
                            e00 e00Var12 = e00Var;
                            tl8.P(e00Var12, uu5Var5, sr9VarF3);
                            sr9 sr9VarD = cg5.d(pr9Var, 16.0f, uu5Var5, pr9Var, 1.0f);
                            wa9 wa9VarC2 = tn1.c(rg1Var, false);
                            int iHashCode5 = Long.hashCode(uu5Var5.U);
                            scb scbVarM5 = uu5Var5.m();
                            sr9 sr9VarF4 = v7h.f0(uu5Var5, sr9VarD);
                            uu5Var5.m0();
                            if (uu5Var5.T) {
                                uu5Var5.l(et5Var10);
                            } else {
                                uu5Var5.w0();
                            }
                            tl8.P(e00Var9, uu5Var5, wa9VarC2);
                            tl8.P(e00Var10, uu5Var5, scbVarM5);
                            tb2.x(iHashCode5, uu5Var5, e00Var11, uu5Var5);
                            tl8.P(e00Var12, uu5Var5, sr9VarF4);
                            c4h c4hVar = (c4h) e4aVar9.getValue();
                            sr9 sr9VarD2 = d77.d(ttf.i(ttf.f(pr9Var, 1.0f), 150.0f, 300.0f), ck5Var2);
                            t5h t5hVar = akd.o(uu5Var5).k;
                            xd7 xd7Var = new xd7(3, 0, 0, 126);
                            pr9 pr9Var3 = pr9Var;
                            s0h s0hVarL = g.l(0L, 0L, 0L, 0L, akd.n(uu5Var5).a, wl2.c(0.5f, akd.n(uu5Var5).A), akd.n(uu5Var5).w, uu5Var5, 2147461119);
                            z3g z3gVar = new z3g(12.0f, 12.0f, 12.0f, 12.0f);
                            boolean z35 = (z31 || z32) ? false : true;
                            Object objT16 = uu5Var5.T();
                            if (objT16 == obj4) {
                                objT16 = new vj3(e4aVar9, (byte) 23);
                                uu5Var5.t0(objT16);
                            }
                            cz2 cz2Var2 = pyk.K;
                            boolean z36 = z12;
                            wj7.m(c4hVar, (gt5) objT16, sr9VarD2, z35, t5hVar, cz2Var2, z36, null, xd7Var, null, 0, 0, z3gVar, s0hVarL, uu5Var5, 12582960, 196608, 0, 2056016);
                            String str6 = length + "/" + i110;
                            t5h t5hVar2 = akd.o(uu5Var5).o;
                            if (z36) {
                                uu5Var5.i0(727912736);
                                jC2 = akd.n(uu5Var5).w;
                                uu5Var5.r(false);
                            } else if (z13) {
                                uu5Var5.i0(727915139);
                                jC2 = akd.n(uu5Var5).j;
                                uu5Var5.r(false);
                            } else {
                                uu5Var5.i0(727917741);
                                jC2 = wl2.c(0.5f, akd.n(uu5Var5).q);
                                uu5Var5.r(false);
                            }
                            r4h.b(str6, leg.F0(yn1.a.a(pr9Var3, xe8.C), 12.0f), jC2, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar2, uu5Var5, 0, 0, 131064);
                            b3.t(uu5Var5, true, pr9Var3, 8.0f, uu5Var5);
                            r4h.b(ual.d0(R.string.note_privacy_hint, uu5Var5), leg.H0(ttf.f(pr9Var3, 1.0f), 4.0f, 0.0f, 2), akd.n(uu5Var5).s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var5).l, uu5Var5, 48, 0, 131064);
                            uu5Var5.r(true);
                            uu5Var5.r(true);
                        } else {
                            uu5Var3.b0();
                        }
                        return woi.a;
                    }
                }, uu5Var), uu5Var, 12582912, 18);
                uu5Var2 = uu5Var;
                if (((Boolean) e4aVar2.getValue()).booleanValue()) {
                    uu5Var2.i0(-544087169);
                    objT11 = uu5Var2.T();
                    jy1Var2 = jy1Var;
                    if (objT11 == jy1Var2) {
                        e4aVar4 = e4aVar2;
                        objT11 = new my9(e4aVar4, (byte) 8);
                        uu5Var2.t0(objT11);
                    } else {
                        e4aVar4 = e4aVar2;
                    }
                    et5 et5Var10 = (et5) objT11;
                    if (i14 == 1048576) {
                        z24 = true;
                    } else {
                        z24 = false;
                    }
                    objT12 = uu5Var2.T();
                    if (z24) {
                        et5Var3 = et5Var;
                        objT12 = new pa0(et5Var3, e4aVar4, (byte) 19);
                        uu5Var2.t0(objT12);
                    } else {
                        et5Var3 = et5Var;
                        objT12 = new pa0(et5Var3, e4aVar4, (byte) 19);
                        uu5Var2.t0(objT12);
                    }
                    c(et5Var10, (et5) objT12, uu5Var2, 6);
                    z21 = false;
                    uu5Var2.r(false);
                } else {
                    et5Var3 = et5Var;
                    jy1Var2 = jy1Var;
                    z21 = false;
                    uu5Var2.i0(-543857490);
                    uu5Var2.r(false);
                }
                if (((Boolean) e4aVar3.getValue()).booleanValue()) {
                    uu5Var2.i0(-543815330);
                    objT9 = uu5Var2.T();
                    b2 = 9;
                    if (objT9 == jy1Var2) {
                        objT9 = new my9(e4aVar3, b2);
                        uu5Var2.t0(objT9);
                    }
                    et5 et5Var11 = (et5) objT9;
                    if ((i12 & 234881024) != 67108864) {
                    }
                    objT10 = uu5Var2.T();
                    if (z23) {
                        objT10 = new ga(et5Var4, (byte) 22);
                        uu5Var2.t0(objT10);
                    } else {
                        objT10 = new ga(et5Var4, (byte) 22);
                        uu5Var2.t0(objT10);
                    }
                    a(str2, z20, et5Var11, (et5) objT10, uu5Var2, ((i12 >> 3) & 14) | 384 | ((i12 >> 9) & 112));
                    z22 = z20;
                    uu5Var2.r(z21);
                } else {
                    z22 = z20;
                    uu5Var2.i0(-543553938);
                    uu5Var2.r(z21);
                }
                z6 = z22;
                z3 = z214;
                i10 = i110;
            } else {
                et5Var3 = et5Var;
                et5Var4 = et5Var2;
                uu5Var2.b0();
                i10 = i8;
                z6 = z4;
            }
            f0dVarW = uu5Var2.w();
            if (f0dVarW != null) {
                final et5 et5Var12 = et5Var4;
                f0dVarW.d = new ut5() { // from class: mda
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        yg7.k(str, str2, str3, z3, z6, i10, et5Var3, gt5Var, et5Var12, (uu5) obj, nal.K(i2 | 1), i3);
                        return woi.a;
                    }
                };
            }
        }
        i4 |= 3072;
        z3 = z;
        i5 = i3 & 16;
        if (i5 != 0) {
            if ((i2 & 24576) == 0) {
                z4 = z2;
                if (uu5Var2.h(z4)) {
                    i6 = 16384;
                } else {
                    i6 = 8192;
                }
                i4 |= i6;
            }
            i7 = i3 & 32;
            if (i7 != 0) {
                i4 |= 196608;
                i8 = i;
            } else {
                i8 = i;
                if ((i2 & 196608) == 0) {
                    if (uu5Var2.e(i8)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i4 |= i9;
                }
            }
            if ((i2 & 1572864) == 0) {
                if (uu5Var2.i(et5Var)) {
                    i17 = 1048576;
                } else {
                    i17 = 524288;
                }
                i4 |= i17;
            }
            if ((i2 & 12582912) == 0) {
                if (uu5Var2.i(gt5Var)) {
                    i16 = 8388608;
                } else {
                    i16 = 4194304;
                }
                i4 |= i16;
            }
            if ((i2 & 100663296) == 0) {
                if (uu5Var2.i(et5Var2)) {
                    i15 = 67108864;
                } else {
                    i15 = 33554432;
                }
                i4 |= i15;
            }
            if ((i4 & 38347923) != 38347922) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (uu5Var2.Y(i4 & 1, z5)) {
                if (i18 != 0) {
                    z7 = false;
                } else {
                    z7 = z3;
                }
                if (i5 != 0) {
                    z8 = false;
                } else {
                    z8 = z4;
                }
                if (i7 != 0) {
                    i8 = 500;
                }
                objT = uu5Var2.T();
                jy1Var = a13.a;
                if (objT == jy1Var) {
                    if (str3 == null) {
                        str4 = "";
                    } else {
                        str4 = str3;
                    }
                    int length4 = str4.length();
                    objT = tl8.B(new c4h(4, ual.c(length4, length4), str4));
                    uu5Var2 = uu5Var;
                    uu5Var2.t0(objT);
                }
                e4aVar = (e4a) objT;
                objT2 = uu5Var2.T();
                if (objT2 == jy1Var) {
                    objT2 = fk2.g(uu5Var2);
                }
                final ck5 ck5Var3 = (ck5) objT2;
                final e1g e1gVar3 = (e1g) uu5Var2.k(x13.m);
                objT3 = uu5Var2.T();
                if (objT3 == jy1Var) {
                    objT3 = tl8.B(Boolean.FALSE);
                    uu5Var2.t0(objT3);
                }
                e4aVar2 = (e4a) objT3;
                objT4 = uu5Var2.T();
                if (objT4 == jy1Var) {
                    objT4 = tl8.B(Boolean.FALSE);
                    uu5Var2.t0(objT4);
                }
                e4aVar3 = (e4a) objT4;
                objT5 = uu5Var2.T();
                if (objT5 == jy1Var) {
                    objT5 = gzf.a(new nda(str3, e4aVar, (byte) 0));
                    uu5Var2.t0(objT5);
                }
                d5gVar = (d5g) objT5;
                i11 = i4 & 7168;
                i12 = i4;
                if (i11 == 2048) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                boolean z216 = z9;
                i13 = i12 & 57344;
                if (i13 == 16384) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                z11 = z216 | z10;
                objT6 = uu5Var2.T();
                if (z11) {
                    objT6 = new oda(z7, z8, d5gVar, e4aVar2);
                    uu5Var2.t0(objT6);
                } else {
                    objT6 = new oda(z7, z8, d5gVar, e4aVar2);
                    uu5Var2.t0(objT6);
                }
                xqe xqeVarJ3 = i53.J(6, 0, (gt5) objT6, uu5Var2);
                objT7 = uu5Var2.T();
                if (objT7 == jy1Var) {
                    objT7 = tl8.B(Boolean.FALSE);
                    uu5Var2.t0(objT7);
                }
                final e4a e4aVar7 = (e4a) objT7;
                length = ((c4h) e4aVar.getValue()).a.t.length();
                if (length > i8) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (length > ((int) (((double) i8) * 0.9d))) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if (xcg.X0(((c4h) e4aVar.getValue()).a.t)) {
                    z14 = false;
                } else {
                    z14 = false;
                }
                if (i11 == 2048) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                if (i13 == 16384) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                boolean z217 = z15 | z16;
                i14 = i12 & 3670016;
                if (i14 == 1048576) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                z18 = z217 | z17;
                objT8 = uu5Var2.T();
                if (z18) {
                    final boolean z218 = z8;
                    objT8 = new et5() { // from class: pda
                        @Override // defpackage.et5
                        public final Object b() {
                            boolean zBooleanValue = ((Boolean) d5gVar.getValue()).booleanValue();
                            boolean z219 = z7;
                            boolean z2110 = z218;
                            if (zBooleanValue && !z219 && !z2110) {
                                e4aVar2.setValue(Boolean.TRUE);
                            } else if (!z219 && !z2110) {
                                et5Var.b();
                            }
                            return woi.a;
                        }
                    };
                    z8 = z218;
                    uu5Var2.t0(objT8);
                } else {
                    final boolean z219 = z8;
                    objT8 = new et5() { // from class: pda
                        @Override // defpackage.et5
                        public final Object b() {
                            boolean zBooleanValue = ((Boolean) d5gVar.getValue()).booleanValue();
                            boolean z2110 = z7;
                            boolean z2111 = z219;
                            if (zBooleanValue && !z2110 && !z2111) {
                                e4aVar2.setValue(Boolean.TRUE);
                            } else if (!z2110 && !z2111) {
                                et5Var.b();
                            }
                            return woi.a;
                        }
                    };
                    z8 = z219;
                    uu5Var2.t0(objT8);
                }
                final et5 et5Var13 = (et5) objT8;
                if (cf4.b(((Configuration) uu5Var2.k(st.a)).screenHeightDp, 500.0f) < 0) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                final boolean z2110 = z7;
                long j3 = ((pl8) uu5Var2.k(sl8.a)).a.I;
                if (z19) {
                    cz2Var = null;
                } else {
                    cz2Var = pyk.G;
                }
                final boolean z2111 = z19;
                final int i111 = i8;
                z20 = z8;
                et5Var4 = et5Var2;
                qf2.a(et5Var13, null, xqeVarJ3, j3, null, cz2Var, new dp7((byte) 19), ul8.N(-1955465843, new vt5() { // from class: qda
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // defpackage.vt5
                    public final Object g(Object obj, Object obj2, Object obj3) {
                        pr9 pr9Var;
                        e00 e00Var;
                        rg1 rg1Var;
                        e00 e00Var2;
                        e00 e00Var3;
                        e00 e00Var4;
                        et5 et5Var14;
                        byte b3;
                        long jC;
                        long jC2;
                        e4a e4aVar8;
                        uu5 uu5Var3 = (uu5) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        rg1 rg1Var2 = xe8.u;
                        ((do2) obj).getClass();
                        if (uu5Var3.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                            pr9 pr9Var2 = pr9.q;
                            byte b4 = 2;
                            sr9 sr9VarN = hoe.N(leg.J0(leg.H0(ttf.x(ttf.f(pr9Var2, 1.0f), 3), 20.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, z2111 ? 8.0f : 32.0f, 7));
                            pg1 pg1Var = xe8.H;
                            be0 be0Var = jn4.c;
                            bo2 bo2VarA = zn2.a(be0Var, pg1Var, uu5Var3, 48);
                            int iHashCode = Long.hashCode(uu5Var3.U);
                            scb scbVarM = uu5Var3.m();
                            sr9 sr9VarF0 = v7h.f0(uu5Var3, sr9VarN);
                            u03.d.getClass();
                            uu5Var3.m0();
                            boolean z30 = uu5Var3.T;
                            et5 et5Var15 = ci7.l0;
                            if (z30) {
                                uu5Var3.l(et5Var15);
                            } else {
                                uu5Var3.w0();
                            }
                            e00 e00Var5 = akd.y;
                            tl8.P(e00Var5, uu5Var3, bo2VarA);
                            e00 e00Var6 = akd.x;
                            tl8.P(e00Var6, uu5Var3, scbVarM);
                            Integer numValueOf = Integer.valueOf(iHashCode);
                            e00 e00Var7 = akd.z;
                            tl8.P(e00Var7, uu5Var3, numValueOf);
                            tl8.K(uu5Var3);
                            e00 e00Var8 = akd.w;
                            tl8.P(e00Var8, uu5Var3, sr9VarF0);
                            sr9 sr9VarF = ttf.f(pr9Var2, 1.0f);
                            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var3, 48);
                            int iHashCode2 = Long.hashCode(uu5Var3.U);
                            scb scbVarM2 = uu5Var3.m();
                            sr9 sr9VarF1 = v7h.f0(uu5Var3, sr9VarF);
                            uu5Var3.m0();
                            if (uu5Var3.T) {
                                uu5Var3.l(et5Var15);
                            } else {
                                uu5Var3.w0();
                            }
                            tl8.P(e00Var5, uu5Var3, xhdVarA);
                            tl8.P(e00Var6, uu5Var3, scbVarM2);
                            tb2.x(iHashCode2, uu5Var3, e00Var7, uu5Var3);
                            tl8.P(e00Var8, uu5Var3, sr9VarF1);
                            long jC3 = wl2.c(0.7f, akd.n(uu5Var3).q);
                            boolean z31 = z2110;
                            boolean z32 = z8;
                            rpe.y(et5Var13, null, (z31 || z32) ? false : true, null, null, null, ul8.N(-881517866, new zj0(jC3, b4), uu5Var3), uu5Var3, 805306368, 506);
                            r4h.b(str, new xj7(1.0f, true), 0L, null, 0L, null, po5.A, 0L, null, new xyg(3), 0L, 2, false, 1, 0, null, akd.o(uu5Var3).h, uu5Var3, 1572864, 24960, 109500);
                            uu5 uu5Var4 = uu5Var3;
                            String str5 = str3;
                            Object obj4 = a13.a;
                            if (str5 == null || et5Var2 == null) {
                                pr9Var = pr9Var2;
                                e00Var = e00Var8;
                                rg1Var = rg1Var2;
                                e00Var2 = e00Var5;
                                e00Var3 = e00Var6;
                                e00Var4 = e00Var7;
                                et5Var14 = et5Var15;
                                b3 = 1;
                                uu5Var4.i0(526474543);
                                uu5Var4.r(false);
                            } else {
                                uu5Var4.i0(524603476);
                                rg1Var = rg1Var2;
                                wa9 wa9VarC = tn1.c(rg1Var, false);
                                int iHashCode3 = Long.hashCode(uu5Var4.U);
                                scb scbVarM3 = uu5Var4.m();
                                pr9Var = pr9Var2;
                                sr9 sr9VarF2 = v7h.f0(uu5Var4, pr9Var);
                                uu5Var4.m0();
                                et5Var14 = et5Var15;
                                if (uu5Var4.T) {
                                    uu5Var4.l(et5Var14);
                                } else {
                                    uu5Var4.w0();
                                }
                                tl8.P(e00Var5, uu5Var4, wa9VarC);
                                tl8.P(e00Var6, uu5Var4, scbVarM3);
                                tb2.x(iHashCode3, uu5Var4, e00Var7, uu5Var4);
                                tl8.P(e00Var8, uu5Var4, sr9VarF2);
                                Object obj5 = e1gVar3;
                                boolean zG = uu5Var4.g(obj5);
                                Object objT13 = uu5Var4.T();
                                e4a e4aVar9 = e4aVar7;
                                if (zG || objT13 == obj4) {
                                    objT13 = new ly9(obj5, e4aVar9, (byte) 3);
                                    uu5Var4.t0(objT13);
                                }
                                e00Var = e00Var8;
                                e00Var3 = e00Var6;
                                e00Var2 = e00Var5;
                                e00Var4 = e00Var7;
                                ick.g((et5) objT13, null, (z31 || z32) ? false : true, null, null, null, pyk.H, uu5Var4, 1572864, 58);
                                boolean zBooleanValue = ((Boolean) e4aVar9.getValue()).booleanValue();
                                Object objT14 = uu5Var4.T();
                                if (objT14 == obj4) {
                                    e4aVar8 = e4aVar9;
                                    objT14 = new my9(e4aVar8, (byte) 7);
                                    uu5Var4.t0(objT14);
                                } else {
                                    e4aVar8 = e4aVar9;
                                }
                                b3 = 1;
                                cz1.e(zBooleanValue, (et5) objT14, null, 0L, ul8.N(1300045629, new qs5(e4aVar8, e4aVar3, b3), uu5Var4), uu5Var4, 24624);
                                uu5Var4 = uu5Var4;
                                uu5Var4.r(true);
                                uu5Var4.r(false);
                            }
                            gt5 gt5Var2 = gt5Var;
                            boolean zG2 = uu5Var4.g(gt5Var2);
                            Object objT15 = uu5Var4.T();
                            e4a e4aVar10 = e4aVar;
                            if (zG2 || objT15 == obj4) {
                                objT15 = new fl3(gt5Var2, e4aVar10, (byte) 5);
                                uu5Var4.t0(objT15);
                            }
                            et5 et5Var16 = (et5) objT15;
                            boolean z33 = z14;
                            byte b5 = (!z33 || z31 || z32) ? (byte) 0 : b3;
                            s1b s1bVar = qr1.a;
                            if (z33) {
                                uu5Var4.i0(526870134);
                                jC = akd.n(uu5Var4).a;
                                uu5Var4.r(false);
                            } else {
                                uu5Var4.i0(526965025);
                                jC = wl2.c(0.3f, akd.n(uu5Var4).q);
                                uu5Var4.r(false);
                            }
                            uu5 uu5Var5 = uu5Var4;
                            boolean z34 = b3;
                            rpe.y(et5Var16, null, b5, null, qr1.k(0L, jC, uu5Var5, 7), null, ul8.N(1479793599, new u10((byte) 13, z31), uu5Var5), uu5Var5, 805306368, 490);
                            uu5Var5.r(z34);
                            sr9 sr9VarC0 = bf3.c0(b3.i(1.0f, ttf.f(pr9Var, 1.0f), false), bf3.a0(uu5Var5), z34);
                            bo2 bo2VarA2 = zn2.a(be0Var, xe8.G, uu5Var5, 0);
                            int iHashCode4 = Long.hashCode(uu5Var5.U);
                            scb scbVarM4 = uu5Var5.m();
                            sr9 sr9VarF3 = v7h.f0(uu5Var5, sr9VarC0);
                            uu5Var5.m0();
                            if (uu5Var5.T) {
                                uu5Var5.l(et5Var14);
                            } else {
                                uu5Var5.w0();
                            }
                            e00 e00Var9 = e00Var2;
                            tl8.P(e00Var9, uu5Var5, bo2VarA2);
                            e00 e00Var10 = e00Var3;
                            tl8.P(e00Var10, uu5Var5, scbVarM4);
                            e00 e00Var11 = e00Var4;
                            tb2.x(iHashCode4, uu5Var5, e00Var11, uu5Var5);
                            e00 e00Var12 = e00Var;
                            tl8.P(e00Var12, uu5Var5, sr9VarF3);
                            sr9 sr9VarD = cg5.d(pr9Var, 16.0f, uu5Var5, pr9Var, 1.0f);
                            wa9 wa9VarC2 = tn1.c(rg1Var, false);
                            int iHashCode5 = Long.hashCode(uu5Var5.U);
                            scb scbVarM5 = uu5Var5.m();
                            sr9 sr9VarF4 = v7h.f0(uu5Var5, sr9VarD);
                            uu5Var5.m0();
                            if (uu5Var5.T) {
                                uu5Var5.l(et5Var14);
                            } else {
                                uu5Var5.w0();
                            }
                            tl8.P(e00Var9, uu5Var5, wa9VarC2);
                            tl8.P(e00Var10, uu5Var5, scbVarM5);
                            tb2.x(iHashCode5, uu5Var5, e00Var11, uu5Var5);
                            tl8.P(e00Var12, uu5Var5, sr9VarF4);
                            c4h c4hVar = (c4h) e4aVar10.getValue();
                            sr9 sr9VarD2 = d77.d(ttf.i(ttf.f(pr9Var, 1.0f), 150.0f, 300.0f), ck5Var3);
                            t5h t5hVar = akd.o(uu5Var5).k;
                            xd7 xd7Var = new xd7(3, 0, 0, 126);
                            pr9 pr9Var3 = pr9Var;
                            s0h s0hVarL = g.l(0L, 0L, 0L, 0L, akd.n(uu5Var5).a, wl2.c(0.5f, akd.n(uu5Var5).A), akd.n(uu5Var5).w, uu5Var5, 2147461119);
                            z3g z3gVar = new z3g(12.0f, 12.0f, 12.0f, 12.0f);
                            boolean z35 = (z31 || z32) ? false : true;
                            Object objT16 = uu5Var5.T();
                            if (objT16 == obj4) {
                                objT16 = new vj3(e4aVar10, (byte) 23);
                                uu5Var5.t0(objT16);
                            }
                            cz2 cz2Var2 = pyk.K;
                            boolean z36 = z12;
                            wj7.m(c4hVar, (gt5) objT16, sr9VarD2, z35, t5hVar, cz2Var2, z36, null, xd7Var, null, 0, 0, z3gVar, s0hVarL, uu5Var5, 12582960, 196608, 0, 2056016);
                            String str6 = length + "/" + i111;
                            t5h t5hVar2 = akd.o(uu5Var5).o;
                            if (z36) {
                                uu5Var5.i0(727912736);
                                jC2 = akd.n(uu5Var5).w;
                                uu5Var5.r(false);
                            } else if (z13) {
                                uu5Var5.i0(727915139);
                                jC2 = akd.n(uu5Var5).j;
                                uu5Var5.r(false);
                            } else {
                                uu5Var5.i0(727917741);
                                jC2 = wl2.c(0.5f, akd.n(uu5Var5).q);
                                uu5Var5.r(false);
                            }
                            r4h.b(str6, leg.F0(yn1.a.a(pr9Var3, xe8.C), 12.0f), jC2, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar2, uu5Var5, 0, 0, 131064);
                            b3.t(uu5Var5, true, pr9Var3, 8.0f, uu5Var5);
                            r4h.b(ual.d0(R.string.note_privacy_hint, uu5Var5), leg.H0(ttf.f(pr9Var3, 1.0f), 4.0f, 0.0f, 2), akd.n(uu5Var5).s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var5).l, uu5Var5, 48, 0, 131064);
                            uu5Var5.r(true);
                            uu5Var5.r(true);
                        } else {
                            uu5Var3.b0();
                        }
                        return woi.a;
                    }
                }, uu5Var), uu5Var, 12582912, 18);
                uu5Var2 = uu5Var;
                if (((Boolean) e4aVar2.getValue()).booleanValue()) {
                    uu5Var2.i0(-544087169);
                    objT11 = uu5Var2.T();
                    jy1Var2 = jy1Var;
                    if (objT11 == jy1Var2) {
                        e4aVar4 = e4aVar2;
                        objT11 = new my9(e4aVar4, (byte) 8);
                        uu5Var2.t0(objT11);
                    } else {
                        e4aVar4 = e4aVar2;
                    }
                    et5 et5Var14 = (et5) objT11;
                    if (i14 == 1048576) {
                        z24 = true;
                    } else {
                        z24 = false;
                    }
                    objT12 = uu5Var2.T();
                    if (z24) {
                        et5Var3 = et5Var;
                        objT12 = new pa0(et5Var3, e4aVar4, (byte) 19);
                        uu5Var2.t0(objT12);
                    } else {
                        et5Var3 = et5Var;
                        objT12 = new pa0(et5Var3, e4aVar4, (byte) 19);
                        uu5Var2.t0(objT12);
                    }
                    c(et5Var14, (et5) objT12, uu5Var2, 6);
                    z21 = false;
                    uu5Var2.r(false);
                } else {
                    et5Var3 = et5Var;
                    jy1Var2 = jy1Var;
                    z21 = false;
                    uu5Var2.i0(-543857490);
                    uu5Var2.r(false);
                }
                if (((Boolean) e4aVar3.getValue()).booleanValue()) {
                    uu5Var2.i0(-543815330);
                    objT9 = uu5Var2.T();
                    b2 = 9;
                    if (objT9 == jy1Var2) {
                        objT9 = new my9(e4aVar3, b2);
                        uu5Var2.t0(objT9);
                    }
                    et5 et5Var15 = (et5) objT9;
                    if ((i12 & 234881024) != 67108864) {
                    }
                    objT10 = uu5Var2.T();
                    if (z23) {
                        objT10 = new ga(et5Var4, (byte) 22);
                        uu5Var2.t0(objT10);
                    } else {
                        objT10 = new ga(et5Var4, (byte) 22);
                        uu5Var2.t0(objT10);
                    }
                    a(str2, z20, et5Var15, (et5) objT10, uu5Var2, ((i12 >> 3) & 14) | 384 | ((i12 >> 9) & 112));
                    z22 = z20;
                    uu5Var2.r(z21);
                } else {
                    z22 = z20;
                    uu5Var2.i0(-543553938);
                    uu5Var2.r(z21);
                }
                z6 = z22;
                z3 = z2110;
                i10 = i111;
            } else {
                et5Var3 = et5Var;
                et5Var4 = et5Var2;
                uu5Var2.b0();
                i10 = i8;
                z6 = z4;
            }
            f0dVarW = uu5Var2.w();
            if (f0dVarW != null) {
                final et5 et5Var16 = et5Var4;
                f0dVarW.d = new ut5() { // from class: mda
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        yg7.k(str, str2, str3, z3, z6, i10, et5Var3, gt5Var, et5Var16, (uu5) obj, nal.K(i2 | 1), i3);
                        return woi.a;
                    }
                };
            }
        }
        i4 |= 24576;
        z4 = z2;
        i7 = i3 & 32;
        if (i7 != 0) {
            i4 |= 196608;
            i8 = i;
        } else {
            i8 = i;
            if ((i2 & 196608) == 0) {
                if (uu5Var2.e(i8)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i4 |= i9;
            }
        }
        if ((i2 & 1572864) == 0) {
            if (uu5Var2.i(et5Var)) {
                i17 = 1048576;
            } else {
                i17 = 524288;
            }
            i4 |= i17;
        }
        if ((i2 & 12582912) == 0) {
            if (uu5Var2.i(gt5Var)) {
                i16 = 8388608;
            } else {
                i16 = 4194304;
            }
            i4 |= i16;
        }
        if ((i2 & 100663296) == 0) {
            if (uu5Var2.i(et5Var2)) {
                i15 = 67108864;
            } else {
                i15 = 33554432;
            }
            i4 |= i15;
        }
        if ((i4 & 38347923) != 38347922) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (uu5Var2.Y(i4 & 1, z5)) {
            if (i18 != 0) {
                z7 = false;
            } else {
                z7 = z3;
            }
            if (i5 != 0) {
                z8 = false;
            } else {
                z8 = z4;
            }
            if (i7 != 0) {
                i8 = 500;
            }
            objT = uu5Var2.T();
            jy1Var = a13.a;
            if (objT == jy1Var) {
                if (str3 == null) {
                    str4 = "";
                } else {
                    str4 = str3;
                }
                int length5 = str4.length();
                objT = tl8.B(new c4h(4, ual.c(length5, length5), str4));
                uu5Var2 = uu5Var;
                uu5Var2.t0(objT);
            }
            e4aVar = (e4a) objT;
            objT2 = uu5Var2.T();
            if (objT2 == jy1Var) {
                objT2 = fk2.g(uu5Var2);
            }
            final ck5 ck5Var4 = (ck5) objT2;
            final e1g e1gVar4 = (e1g) uu5Var2.k(x13.m);
            objT3 = uu5Var2.T();
            if (objT3 == jy1Var) {
                objT3 = tl8.B(Boolean.FALSE);
                uu5Var2.t0(objT3);
            }
            e4aVar2 = (e4a) objT3;
            objT4 = uu5Var2.T();
            if (objT4 == jy1Var) {
                objT4 = tl8.B(Boolean.FALSE);
                uu5Var2.t0(objT4);
            }
            e4aVar3 = (e4a) objT4;
            objT5 = uu5Var2.T();
            if (objT5 == jy1Var) {
                objT5 = gzf.a(new nda(str3, e4aVar, (byte) 0));
                uu5Var2.t0(objT5);
            }
            d5gVar = (d5g) objT5;
            i11 = i4 & 7168;
            i12 = i4;
            if (i11 == 2048) {
                z9 = true;
            } else {
                z9 = false;
            }
            boolean z2112 = z9;
            i13 = i12 & 57344;
            if (i13 == 16384) {
                z10 = true;
            } else {
                z10 = false;
            }
            z11 = z2112 | z10;
            objT6 = uu5Var2.T();
            if (z11) {
                objT6 = new oda(z7, z8, d5gVar, e4aVar2);
                uu5Var2.t0(objT6);
            } else {
                objT6 = new oda(z7, z8, d5gVar, e4aVar2);
                uu5Var2.t0(objT6);
            }
            xqe xqeVarJ4 = i53.J(6, 0, (gt5) objT6, uu5Var2);
            objT7 = uu5Var2.T();
            if (objT7 == jy1Var) {
                objT7 = tl8.B(Boolean.FALSE);
                uu5Var2.t0(objT7);
            }
            final e4a e4aVar8 = (e4a) objT7;
            length = ((c4h) e4aVar.getValue()).a.t.length();
            if (length > i8) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (length > ((int) (((double) i8) * 0.9d))) {
                z13 = true;
            } else {
                z13 = false;
            }
            if (xcg.X0(((c4h) e4aVar.getValue()).a.t)) {
                z14 = false;
            } else {
                z14 = false;
            }
            if (i11 == 2048) {
                z15 = true;
            } else {
                z15 = false;
            }
            if (i13 == 16384) {
                z16 = true;
            } else {
                z16 = false;
            }
            boolean z2113 = z15 | z16;
            i14 = i12 & 3670016;
            if (i14 == 1048576) {
                z17 = true;
            } else {
                z17 = false;
            }
            z18 = z2113 | z17;
            objT8 = uu5Var2.T();
            if (z18) {
                final boolean z2114 = z8;
                objT8 = new et5() { // from class: pda
                    @Override // defpackage.et5
                    public final Object b() {
                        boolean zBooleanValue = ((Boolean) d5gVar.getValue()).booleanValue();
                        boolean z2115 = z7;
                        boolean z2116 = z2114;
                        if (zBooleanValue && !z2115 && !z2116) {
                            e4aVar2.setValue(Boolean.TRUE);
                        } else if (!z2115 && !z2116) {
                            et5Var.b();
                        }
                        return woi.a;
                    }
                };
                z8 = z2114;
                uu5Var2.t0(objT8);
            } else {
                final boolean z2115 = z8;
                objT8 = new et5() { // from class: pda
                    @Override // defpackage.et5
                    public final Object b() {
                        boolean zBooleanValue = ((Boolean) d5gVar.getValue()).booleanValue();
                        boolean z2116 = z7;
                        boolean z2117 = z2115;
                        if (zBooleanValue && !z2116 && !z2117) {
                            e4aVar2.setValue(Boolean.TRUE);
                        } else if (!z2116 && !z2117) {
                            et5Var.b();
                        }
                        return woi.a;
                    }
                };
                z8 = z2115;
                uu5Var2.t0(objT8);
            }
            final et5 et5Var17 = (et5) objT8;
            if (cf4.b(((Configuration) uu5Var2.k(st.a)).screenHeightDp, 500.0f) < 0) {
                z19 = true;
            } else {
                z19 = false;
            }
            final boolean z2116 = z7;
            long j4 = ((pl8) uu5Var2.k(sl8.a)).a.I;
            if (z19) {
                cz2Var = null;
            } else {
                cz2Var = pyk.G;
            }
            final boolean z2117 = z19;
            final int i112 = i8;
            z20 = z8;
            et5Var4 = et5Var2;
            qf2.a(et5Var17, null, xqeVarJ4, j4, null, cz2Var, new dp7((byte) 19), ul8.N(-1955465843, new vt5() { // from class: qda
                /* JADX WARN: Multi-variable type inference failed */
                @Override // defpackage.vt5
                public final Object g(Object obj, Object obj2, Object obj3) {
                    pr9 pr9Var;
                    e00 e00Var;
                    rg1 rg1Var;
                    e00 e00Var2;
                    e00 e00Var3;
                    e00 e00Var4;
                    et5 et5Var18;
                    byte b3;
                    long jC;
                    long jC2;
                    e4a e4aVar9;
                    uu5 uu5Var3 = (uu5) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    rg1 rg1Var2 = xe8.u;
                    ((do2) obj).getClass();
                    if (uu5Var3.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                        pr9 pr9Var2 = pr9.q;
                        byte b4 = 2;
                        sr9 sr9VarN = hoe.N(leg.J0(leg.H0(ttf.x(ttf.f(pr9Var2, 1.0f), 3), 20.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, z2117 ? 8.0f : 32.0f, 7));
                        pg1 pg1Var = xe8.H;
                        be0 be0Var = jn4.c;
                        bo2 bo2VarA = zn2.a(be0Var, pg1Var, uu5Var3, 48);
                        int iHashCode = Long.hashCode(uu5Var3.U);
                        scb scbVarM = uu5Var3.m();
                        sr9 sr9VarF0 = v7h.f0(uu5Var3, sr9VarN);
                        u03.d.getClass();
                        uu5Var3.m0();
                        boolean z30 = uu5Var3.T;
                        et5 et5Var19 = ci7.l0;
                        if (z30) {
                            uu5Var3.l(et5Var19);
                        } else {
                            uu5Var3.w0();
                        }
                        e00 e00Var5 = akd.y;
                        tl8.P(e00Var5, uu5Var3, bo2VarA);
                        e00 e00Var6 = akd.x;
                        tl8.P(e00Var6, uu5Var3, scbVarM);
                        Integer numValueOf = Integer.valueOf(iHashCode);
                        e00 e00Var7 = akd.z;
                        tl8.P(e00Var7, uu5Var3, numValueOf);
                        tl8.K(uu5Var3);
                        e00 e00Var8 = akd.w;
                        tl8.P(e00Var8, uu5Var3, sr9VarF0);
                        sr9 sr9VarF = ttf.f(pr9Var2, 1.0f);
                        xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var3, 48);
                        int iHashCode2 = Long.hashCode(uu5Var3.U);
                        scb scbVarM2 = uu5Var3.m();
                        sr9 sr9VarF1 = v7h.f0(uu5Var3, sr9VarF);
                        uu5Var3.m0();
                        if (uu5Var3.T) {
                            uu5Var3.l(et5Var19);
                        } else {
                            uu5Var3.w0();
                        }
                        tl8.P(e00Var5, uu5Var3, xhdVarA);
                        tl8.P(e00Var6, uu5Var3, scbVarM2);
                        tb2.x(iHashCode2, uu5Var3, e00Var7, uu5Var3);
                        tl8.P(e00Var8, uu5Var3, sr9VarF1);
                        long jC3 = wl2.c(0.7f, akd.n(uu5Var3).q);
                        boolean z31 = z2116;
                        boolean z32 = z8;
                        rpe.y(et5Var17, null, (z31 || z32) ? false : true, null, null, null, ul8.N(-881517866, new zj0(jC3, b4), uu5Var3), uu5Var3, 805306368, 506);
                        r4h.b(str, new xj7(1.0f, true), 0L, null, 0L, null, po5.A, 0L, null, new xyg(3), 0L, 2, false, 1, 0, null, akd.o(uu5Var3).h, uu5Var3, 1572864, 24960, 109500);
                        uu5 uu5Var4 = uu5Var3;
                        String str5 = str3;
                        Object obj4 = a13.a;
                        if (str5 == null || et5Var2 == null) {
                            pr9Var = pr9Var2;
                            e00Var = e00Var8;
                            rg1Var = rg1Var2;
                            e00Var2 = e00Var5;
                            e00Var3 = e00Var6;
                            e00Var4 = e00Var7;
                            et5Var18 = et5Var19;
                            b3 = 1;
                            uu5Var4.i0(526474543);
                            uu5Var4.r(false);
                        } else {
                            uu5Var4.i0(524603476);
                            rg1Var = rg1Var2;
                            wa9 wa9VarC = tn1.c(rg1Var, false);
                            int iHashCode3 = Long.hashCode(uu5Var4.U);
                            scb scbVarM3 = uu5Var4.m();
                            pr9Var = pr9Var2;
                            sr9 sr9VarF2 = v7h.f0(uu5Var4, pr9Var);
                            uu5Var4.m0();
                            et5Var18 = et5Var19;
                            if (uu5Var4.T) {
                                uu5Var4.l(et5Var18);
                            } else {
                                uu5Var4.w0();
                            }
                            tl8.P(e00Var5, uu5Var4, wa9VarC);
                            tl8.P(e00Var6, uu5Var4, scbVarM3);
                            tb2.x(iHashCode3, uu5Var4, e00Var7, uu5Var4);
                            tl8.P(e00Var8, uu5Var4, sr9VarF2);
                            Object obj5 = e1gVar4;
                            boolean zG = uu5Var4.g(obj5);
                            Object objT13 = uu5Var4.T();
                            e4a e4aVar10 = e4aVar8;
                            if (zG || objT13 == obj4) {
                                objT13 = new ly9(obj5, e4aVar10, (byte) 3);
                                uu5Var4.t0(objT13);
                            }
                            e00Var = e00Var8;
                            e00Var3 = e00Var6;
                            e00Var2 = e00Var5;
                            e00Var4 = e00Var7;
                            ick.g((et5) objT13, null, (z31 || z32) ? false : true, null, null, null, pyk.H, uu5Var4, 1572864, 58);
                            boolean zBooleanValue = ((Boolean) e4aVar10.getValue()).booleanValue();
                            Object objT14 = uu5Var4.T();
                            if (objT14 == obj4) {
                                e4aVar9 = e4aVar10;
                                objT14 = new my9(e4aVar9, (byte) 7);
                                uu5Var4.t0(objT14);
                            } else {
                                e4aVar9 = e4aVar10;
                            }
                            b3 = 1;
                            cz1.e(zBooleanValue, (et5) objT14, null, 0L, ul8.N(1300045629, new qs5(e4aVar9, e4aVar3, b3), uu5Var4), uu5Var4, 24624);
                            uu5Var4 = uu5Var4;
                            uu5Var4.r(true);
                            uu5Var4.r(false);
                        }
                        gt5 gt5Var2 = gt5Var;
                        boolean zG2 = uu5Var4.g(gt5Var2);
                        Object objT15 = uu5Var4.T();
                        e4a e4aVar11 = e4aVar;
                        if (zG2 || objT15 == obj4) {
                            objT15 = new fl3(gt5Var2, e4aVar11, (byte) 5);
                            uu5Var4.t0(objT15);
                        }
                        et5 et5Var110 = (et5) objT15;
                        boolean z33 = z14;
                        byte b5 = (!z33 || z31 || z32) ? (byte) 0 : b3;
                        s1b s1bVar = qr1.a;
                        if (z33) {
                            uu5Var4.i0(526870134);
                            jC = akd.n(uu5Var4).a;
                            uu5Var4.r(false);
                        } else {
                            uu5Var4.i0(526965025);
                            jC = wl2.c(0.3f, akd.n(uu5Var4).q);
                            uu5Var4.r(false);
                        }
                        uu5 uu5Var5 = uu5Var4;
                        boolean z34 = b3;
                        rpe.y(et5Var110, null, b5, null, qr1.k(0L, jC, uu5Var5, 7), null, ul8.N(1479793599, new u10((byte) 13, z31), uu5Var5), uu5Var5, 805306368, 490);
                        uu5Var5.r(z34);
                        sr9 sr9VarC0 = bf3.c0(b3.i(1.0f, ttf.f(pr9Var, 1.0f), false), bf3.a0(uu5Var5), z34);
                        bo2 bo2VarA2 = zn2.a(be0Var, xe8.G, uu5Var5, 0);
                        int iHashCode4 = Long.hashCode(uu5Var5.U);
                        scb scbVarM4 = uu5Var5.m();
                        sr9 sr9VarF3 = v7h.f0(uu5Var5, sr9VarC0);
                        uu5Var5.m0();
                        if (uu5Var5.T) {
                            uu5Var5.l(et5Var18);
                        } else {
                            uu5Var5.w0();
                        }
                        e00 e00Var9 = e00Var2;
                        tl8.P(e00Var9, uu5Var5, bo2VarA2);
                        e00 e00Var10 = e00Var3;
                        tl8.P(e00Var10, uu5Var5, scbVarM4);
                        e00 e00Var11 = e00Var4;
                        tb2.x(iHashCode4, uu5Var5, e00Var11, uu5Var5);
                        e00 e00Var12 = e00Var;
                        tl8.P(e00Var12, uu5Var5, sr9VarF3);
                        sr9 sr9VarD = cg5.d(pr9Var, 16.0f, uu5Var5, pr9Var, 1.0f);
                        wa9 wa9VarC2 = tn1.c(rg1Var, false);
                        int iHashCode5 = Long.hashCode(uu5Var5.U);
                        scb scbVarM5 = uu5Var5.m();
                        sr9 sr9VarF4 = v7h.f0(uu5Var5, sr9VarD);
                        uu5Var5.m0();
                        if (uu5Var5.T) {
                            uu5Var5.l(et5Var18);
                        } else {
                            uu5Var5.w0();
                        }
                        tl8.P(e00Var9, uu5Var5, wa9VarC2);
                        tl8.P(e00Var10, uu5Var5, scbVarM5);
                        tb2.x(iHashCode5, uu5Var5, e00Var11, uu5Var5);
                        tl8.P(e00Var12, uu5Var5, sr9VarF4);
                        c4h c4hVar = (c4h) e4aVar11.getValue();
                        sr9 sr9VarD2 = d77.d(ttf.i(ttf.f(pr9Var, 1.0f), 150.0f, 300.0f), ck5Var4);
                        t5h t5hVar = akd.o(uu5Var5).k;
                        xd7 xd7Var = new xd7(3, 0, 0, 126);
                        pr9 pr9Var3 = pr9Var;
                        s0h s0hVarL = g.l(0L, 0L, 0L, 0L, akd.n(uu5Var5).a, wl2.c(0.5f, akd.n(uu5Var5).A), akd.n(uu5Var5).w, uu5Var5, 2147461119);
                        z3g z3gVar = new z3g(12.0f, 12.0f, 12.0f, 12.0f);
                        boolean z35 = (z31 || z32) ? false : true;
                        Object objT16 = uu5Var5.T();
                        if (objT16 == obj4) {
                            objT16 = new vj3(e4aVar11, (byte) 23);
                            uu5Var5.t0(objT16);
                        }
                        cz2 cz2Var2 = pyk.K;
                        boolean z36 = z12;
                        wj7.m(c4hVar, (gt5) objT16, sr9VarD2, z35, t5hVar, cz2Var2, z36, null, xd7Var, null, 0, 0, z3gVar, s0hVarL, uu5Var5, 12582960, 196608, 0, 2056016);
                        String str6 = length + "/" + i112;
                        t5h t5hVar2 = akd.o(uu5Var5).o;
                        if (z36) {
                            uu5Var5.i0(727912736);
                            jC2 = akd.n(uu5Var5).w;
                            uu5Var5.r(false);
                        } else if (z13) {
                            uu5Var5.i0(727915139);
                            jC2 = akd.n(uu5Var5).j;
                            uu5Var5.r(false);
                        } else {
                            uu5Var5.i0(727917741);
                            jC2 = wl2.c(0.5f, akd.n(uu5Var5).q);
                            uu5Var5.r(false);
                        }
                        r4h.b(str6, leg.F0(yn1.a.a(pr9Var3, xe8.C), 12.0f), jC2, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar2, uu5Var5, 0, 0, 131064);
                        b3.t(uu5Var5, true, pr9Var3, 8.0f, uu5Var5);
                        r4h.b(ual.d0(R.string.note_privacy_hint, uu5Var5), leg.H0(ttf.f(pr9Var3, 1.0f), 4.0f, 0.0f, 2), akd.n(uu5Var5).s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var5).l, uu5Var5, 48, 0, 131064);
                        uu5Var5.r(true);
                        uu5Var5.r(true);
                    } else {
                        uu5Var3.b0();
                    }
                    return woi.a;
                }
            }, uu5Var), uu5Var, 12582912, 18);
            uu5Var2 = uu5Var;
            if (((Boolean) e4aVar2.getValue()).booleanValue()) {
                uu5Var2.i0(-544087169);
                objT11 = uu5Var2.T();
                jy1Var2 = jy1Var;
                if (objT11 == jy1Var2) {
                    e4aVar4 = e4aVar2;
                    objT11 = new my9(e4aVar4, (byte) 8);
                    uu5Var2.t0(objT11);
                } else {
                    e4aVar4 = e4aVar2;
                }
                et5 et5Var18 = (et5) objT11;
                if (i14 == 1048576) {
                    z24 = true;
                } else {
                    z24 = false;
                }
                objT12 = uu5Var2.T();
                if (z24) {
                    et5Var3 = et5Var;
                    objT12 = new pa0(et5Var3, e4aVar4, (byte) 19);
                    uu5Var2.t0(objT12);
                } else {
                    et5Var3 = et5Var;
                    objT12 = new pa0(et5Var3, e4aVar4, (byte) 19);
                    uu5Var2.t0(objT12);
                }
                c(et5Var18, (et5) objT12, uu5Var2, 6);
                z21 = false;
                uu5Var2.r(false);
            } else {
                et5Var3 = et5Var;
                jy1Var2 = jy1Var;
                z21 = false;
                uu5Var2.i0(-543857490);
                uu5Var2.r(false);
            }
            if (((Boolean) e4aVar3.getValue()).booleanValue()) {
                uu5Var2.i0(-543815330);
                objT9 = uu5Var2.T();
                b2 = 9;
                if (objT9 == jy1Var2) {
                    objT9 = new my9(e4aVar3, b2);
                    uu5Var2.t0(objT9);
                }
                et5 et5Var19 = (et5) objT9;
                if ((i12 & 234881024) != 67108864) {
                }
                objT10 = uu5Var2.T();
                if (z23) {
                    objT10 = new ga(et5Var4, (byte) 22);
                    uu5Var2.t0(objT10);
                } else {
                    objT10 = new ga(et5Var4, (byte) 22);
                    uu5Var2.t0(objT10);
                }
                a(str2, z20, et5Var19, (et5) objT10, uu5Var2, ((i12 >> 3) & 14) | 384 | ((i12 >> 9) & 112));
                z22 = z20;
                uu5Var2.r(z21);
            } else {
                z22 = z20;
                uu5Var2.i0(-543553938);
                uu5Var2.r(z21);
            }
            z6 = z22;
            z3 = z2116;
            i10 = i112;
        } else {
            et5Var3 = et5Var;
            et5Var4 = et5Var2;
            uu5Var2.b0();
            i10 = i8;
            z6 = z4;
        }
        f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            final et5 et5Var110 = et5Var4;
            f0dVarW.d = new ut5() { // from class: mda
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    yg7.k(str, str2, str3, z3, z6, i10, et5Var3, gt5Var, et5Var110, (uu5) obj, nal.K(i2 | 1), i3);
                    return woi.a;
                }
            };
        }
    }

    public static final void l(et5 et5Var, et5 et5Var2, uu5 uu5Var, int i) {
        et5Var.getClass();
        et5Var2.getClass();
        uu5Var.k0(-1080506259);
        int i2 = (uu5Var.i(et5Var) ? 4 : 2) | i | (uu5Var.i(et5Var2) ? 32 : 16);
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            qf2.a(et5Var, null, null, 0L, null, null, null, ul8.N(-1714449868, new qa0((Object) et9.c(3, 300, 450L, false, uu5Var, 438, 8), (Object) et5Var, (Object) et5Var2, (byte) 14), uu5Var), uu5Var, (i2 & 14) | 12582912, 126);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ra0((byte) 5, i, et5Var, et5Var2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v115 */
    /* JADX WARN: Type inference failed for: r13v43 */
    /* JADX WARN: Type inference failed for: r13v44, types: [wl2] */
    /* JADX WARN: Type inference failed for: r176v4, types: [z9e] */
    /* JADX WARN: Type inference failed for: r20v7, types: [uu5] */
    /* JADX WARN: Type inference failed for: r4v65, types: [ev6, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r58v2, types: [ev6, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r58v4 */
    /* JADX WARN: Type inference failed for: r58v5 */
    /* JADX WARN: Type inference failed for: r58v6 */
    /* JADX WARN: Type inference failed for: r6v90, types: [ev6] */
    /* JADX WARN: Type inference failed for: r7v113, types: [ev6] */
    /* JADX WARN: Type inference failed for: r8v44, types: [ja3] */
    /* JADX WARN: Type inference failed for: r8v62, types: [java.lang.Boolean] */
    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r19v23 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.visitors.ModVisitor.anonymousCallArgMod(ModVisitor.java:535)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.ModVisitor.processAnonymousConstructor(ModVisitor.java:528)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:111)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    public static final void m(final boolean r127, final int r128, final defpackage.pxa r129, final defpackage.dtg r130, final defpackage.et5 r131, final defpackage.et5 r132, final defpackage.et5 r133, final defpackage.ut5 r134, final defpackage.ut5 r135, final defpackage.wt5 r136, final defpackage.vt5 r137, final defpackage.ut5 r138, final defpackage.et5 r139, final defpackage.gt5 r140, final defpackage.et5 r141, final defpackage.et5 r142, final defpackage.et5 r143, final defpackage.et5 r144, final defpackage.gt5 r145, final defpackage.et5 r146, final defpackage.et5 r147, final defpackage.gt5 r148, final defpackage.gt5 r149, final defpackage.gt5 r150, final defpackage.gt5 r151, final defpackage.gt5 r152, final defpackage.et5 r153, final defpackage.et5 r154, final defpackage.et5 r155, final defpackage.et5 r156, final defpackage.gt5 r157, final defpackage.gt5 r158, final defpackage.gt5 r159, final defpackage.et5 r160, final defpackage.et5 r161, final defpackage.et5 r162, final defpackage.et5 r163, final defpackage.gt5 r164, final defpackage.et5 r165, final defpackage.et5 r166, final defpackage.et5 r167, final defpackage.et5 r168, final defpackage.et5 r169, final defpackage.et5 r170, final defpackage.et5 r171, final defpackage.gt5 r172, final defpackage.et5 r173, final defpackage.gt5 r174, defpackage.sr9 r175, defpackage.qnc r176, defpackage.fj3 r177, defpackage.qza r178, defpackage.zm5 r179, defpackage.uu5 r180, final int r181) {
        /*
            Method dump skipped, instruction units count: 6447
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yg7.m(boolean, int, pxa, dtg, et5, et5, et5, ut5, ut5, wt5, vt5, ut5, et5, gt5, et5, et5, et5, et5, gt5, et5, et5, gt5, gt5, gt5, gt5, gt5, et5, et5, et5, et5, gt5, gt5, gt5, et5, et5, et5, et5, gt5, et5, et5, et5, et5, et5, et5, et5, gt5, et5, gt5, sr9, qnc, fj3, qza, zm5, uu5, int):void");
    }

    public static final bu0 n(e4a e4aVar) {
        return (bu0) e4aVar.getValue();
    }

    public static final pgb o(e4a e4aVar) {
        return (pgb) e4aVar.getValue();
    }

    public static final l1i p(e4a e4aVar) {
        return (l1i) e4aVar.getValue();
    }

    public static final hai q(e4a e4aVar) {
        return (hai) e4aVar.getValue();
    }

    public static final snc r(e4a e4aVar) {
        return (snc) e4aVar.getValue();
    }

    public static final za8 s(e4a e4aVar) {
        return (za8) e4aVar.getValue();
    }

    public static final void t(e4a e4aVar, String str) {
        e4aVar.setValue(str);
    }

    public static final boolean u(e4a e4aVar) {
        return ((Boolean) e4aVar.getValue()).booleanValue();
    }

    public static final void v(final List list, final float f2, final float f3, final wl2 wl2Var, sr9 sr9Var, final boolean z, uu5 uu5Var, final int i) {
        final sr9 sr9Var2;
        pr9 pr9Var;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(1038114556);
        int i2 = (uu5Var2.g(list) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            i2 |= uu5Var2.d(f2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var2.d(f3) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var2.g(wl2Var) ? 2048 : 1024;
        }
        int i3 = i2 | 24576 | (uu5Var2.h(z) ? 131072 : 65536);
        if (uu5Var2.Y(i3 & 1, (74899 & i3) != 74898)) {
            List listQ1 = ql2.q1(list, 3);
            float f4 = (1.5f * f2) + 0.0f;
            z3g z3gVar = new z3g(8.0f, 8.0f, 8.0f, 8.0f);
            pr9 pr9Var2 = pr9.q;
            sr9 sr9VarH = ttf.h(ttf.t(pr9Var2, f3), f4);
            float f5 = 0.0f;
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarH);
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
            uu5Var2.i0(-2065595843);
            boolean zIsEmpty = listQ1.isEmpty();
            yn1 yn1Var = yn1.a;
            if (zIsEmpty) {
                uu5Var2.i0(-2065632114);
                d(0, uu5Var2, ttf.q(yn1Var.a(pr9Var2, xe8.y), f2, f4));
                uu5Var2.r(false);
                uu5Var2.r(false);
                pr9Var = pr9Var2;
            } else {
                uu5Var2.i0(-2065418772);
                uu5Var2.r(false);
                float f6 = listQ1.size() > 1 ? ((cf4) pv2.n0(new cf4((((f3 - f2) + 0.0f) / (listQ1.size() - 1)) + 0.0f), new cf4((0.75f * f2) + 0.0f))).q : 0.0f;
                uu5Var2.i0(-2144827568);
                int i4 = 0;
                for (Object obj : listQ1) {
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        bn1.b0();
                        throw null;
                    }
                    rqb rqbVar = (rqb) obj;
                    uu5Var2.f0(352596578, uu5Var2.K(uu5Var2.K(uu5Var2.K(rqbVar.a, rqbVar.b), rqbVar.d), rqbVar.c));
                    float f7 = f4;
                    int i6 = i4;
                    z3g z3gVar2 = z3gVar;
                    pr9 pr9Var3 = pr9Var2;
                    float f8 = f5;
                    f5 = f8;
                    qgl.a(e77.R(rqbVar.a, rqbVar.b, rqbVar.c, rqbVar.d, uu5Var2, 0), null, v76.w(dtk.g(q6e.T(ttf.q(tl8.G(h8e.k(bn1.o0(pr9Var3, 3 - i6), z ? 0.4f : 1.0f), (i6 * f6) + f8, f8, 2), f2, f7), 3.0f, z3gVar2, 0L, 0L, 28).K(wl2Var != null ? ual.d(pr9Var3, 2.0f, wl2Var.a, z3gVar2) : pr9Var3), z3gVar2), ((pl8) uu5Var2.k(sl8.a)).a.r, qt.e), s73.a, uu5Var2, 1572912, 1976);
                    uu5Var2.r(false);
                    pr9Var2 = pr9Var3;
                    f4 = f7;
                    z3gVar = z3gVar2;
                    i4 = i5;
                }
                pr9Var = pr9Var2;
                uu5Var2.r(false);
                if (z) {
                    uu5Var2.i0(-2064188940);
                    rs6.a(uh7.Q(), null, ttf.p(tl8.G(yn1Var.a(bn1.o0(pr9Var, 4.0f), xe8.x), (((((((f6 * (listQ1.size() - 1)) + f5) + f2) + f5) / 2.0f) + f5) - 14.0f) + f5, f5, 2), 28.0f), ((pl8) uu5Var2.k(sl8.a)).a.q, uu5Var, 48, 0);
                    uu5Var2 = uu5Var;
                    uu5Var2.r(false);
                } else {
                    uu5Var2.i0(-2063612340);
                    uu5Var2.r(false);
                }
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
            sr9Var2 = pr9Var;
        } else {
            uu5Var2.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: p38
                @Override // defpackage.ut5
                public final Object p(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    yg7.v(list, f2, f3, wl2Var, sr9Var2, z, (uu5) obj2, nal.K(i | 1));
                    return woi.a;
                }
            };
        }
    }

    public static final void x(pzi pziVar, pq6 pq6Var, ss7 ss7Var) {
        pq6Var.getClass();
        ss7Var.getClass();
        umd umdVar = (umd) pziVar.c("androidx.lifecycle.savedstate.vm.tag");
        if (umdVar == null || umdVar.u) {
            return;
        }
        umdVar.g(pq6Var, ss7Var);
        f0(pq6Var, ss7Var);
    }

    public static final mv0 y(fta ftaVar, String str) {
        List listN;
        Integer num;
        String str2;
        String strD;
        yyh yyhVar;
        yyh yyhVar2;
        yyh yyhVar3;
        yyh yyhVar4;
        k3b k3bVar;
        ftaVar.getClass();
        str.getClass();
        if (ftaVar.a || ftaVar.q || ftaVar.h || ftaVar.d || ftaVar.c || ftaVar.g) {
            return null;
        }
        sui suiVar = ftaVar.j;
        if (suiVar == null || !suiVar.e) {
            LinkedHashSet linkedHashSetN0 = cce.n0(ftaVar.Q, ftaVar.S);
            pw7 pw7VarW = bn1.w();
            int i = 0;
            if (!linkedHashSetN0.contains(ce6.w)) {
                int i2 = 0;
                for (Object obj : ftaVar.p) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        bn1.b0();
                        throw null;
                    }
                    rvb rvbVar = (rvb) obj;
                    pw7VarW.add(new lv0(c0(rvbVar), rvbVar.e, nv0.q, i2, null, rvbVar.i));
                    i2 = i3;
                }
            }
            if (!linkedHashSetN0.contains(ce6.x)) {
                int i4 = 0;
                for (Object obj2 : ftaVar.s) {
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        bn1.b0();
                        throw null;
                    }
                    src srcVar = (src) obj2;
                    if (srcVar instanceof orc) {
                        orc orcVar = (orc) srcVar;
                        Integer num2 = orcVar.i;
                        k3bVar = new k3b(bjb.o("movie:", num2 == null ? orcVar.c : num2), num2);
                    } else {
                        if (srcVar instanceof qrc) {
                            qrc qrcVar = (qrc) srcVar;
                            Integer num3 = qrcVar.i;
                            k3bVar = new k3b(bjb.o("show:", num3 == null ? qrcVar.c : num3), num3);
                        }
                        i4 = i5;
                    }
                    pw7VarW.add(new lv0((String) k3bVar.q, srcVar.a(), nv0.t, i4, Integer.valueOf(srcVar.d()), (Integer) k3bVar.t));
                    i4 = i5;
                }
            }
            if (!linkedHashSetN0.contains(ce6.q)) {
                int i6 = 0;
                for (Object obj3 : ftaVar.m) {
                    int i7 = i6 + 1;
                    if (i6 < 0) {
                        bn1.b0();
                        throw null;
                    }
                    rvb rvbVar2 = (rvb) obj3;
                    pw7VarW.add(new lv0(c0(rvbVar2), rvbVar2.e, nv0.u, i6, null, rvbVar2.i));
                    i6 = i7;
                }
            }
            if (!linkedHashSetN0.contains(ce6.t)) {
                int i8 = 0;
                for (Object obj4 : ftaVar.n) {
                    int i9 = i8 + 1;
                    if (i8 < 0) {
                        bn1.b0();
                        throw null;
                    }
                    rvb rvbVar3 = (rvb) obj4;
                    pw7VarW.add(new lv0(c0(rvbVar3), rvbVar3.e, nv0.w, i8, null, rvbVar3.i));
                    i8 = i9;
                }
            }
            Iterator it = ftaVar.u.iterator();
            while (true) {
                int i10 = i;
                if (!it.hasNext()) {
                    listN = bn1.n(pw7VarW);
                    break;
                }
                Object next = it.next();
                i = i10 + 1;
                if (i10 < 0) {
                    bn1.b0();
                    throw null;
                }
                mui muiVar = (mui) next;
                if (muiVar.g()) {
                    l1i l1iVar = muiVar.e;
                    num = (l1iVar == null || (yyhVar4 = l1iVar.c) == null) ? null : yyhVar4.d;
                    str2 = "movie:" + (num == null ? (l1iVar == null || (yyhVar3 = l1iVar.c) == null) ? null : Integer.valueOf(yyhVar3.a) : num);
                    strD = muiVar.b();
                } else {
                    hai haiVar = muiVar.g;
                    num = (haiVar == null || (yyhVar2 = haiVar.c) == null) ? null : yyhVar2.d;
                    str2 = "show:" + (num == null ? (haiVar == null || (yyhVar = haiVar.c) == null) ? null : Integer.valueOf(yyhVar.a) : num);
                    strD = muiVar.d();
                }
                pw7VarW.add(new lv0(str2, strD, nv0.v, i10, null, num));
            }
        } else {
            listN = mp4.q;
        }
        return gub.d(str, listN);
    }

    public static final String z(wv0 wv0Var) {
        int iOrdinal = wv0Var.ordinal();
        if (iOrdinal == 0) {
            return "https://trakt.tv/settings";
        }
        if (iOrdinal == 1) {
            return "https://simkl.com/settings/";
        }
        if (iOrdinal == 2) {
            return "https://mdblist.com/preferences/";
        }
        if (iOrdinal == 3) {
            return "https://wetrakr.com/account/settings";
        }
        qp3.c();
        return null;
    }
}
