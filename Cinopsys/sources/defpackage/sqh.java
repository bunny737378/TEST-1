package defpackage;

import android.app.AppOpsManager;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProviderInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import android.view.View;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class sqh {
    public static jw6 a;
    public static jw6 b;

    public static long A(long j, ni1 ni1Var, q7e q7eVar) {
        long jC;
        int i = h5h.c;
        long jA = ni1Var.a((int) (j >> 32), true);
        long jA2 = h5h.d(j) ? jA : ni1Var.a((int) (j & 4294967295L), true);
        g9j g9jVar = null;
        g9j g9jVar2 = q7eVar != null ? q7eVar.a : null;
        if (h5h.d(j)) {
            g9jVar = g9jVar2;
        } else if (q7eVar != null) {
            g9jVar = q7eVar.b;
        }
        if (g9jVar2 != null && !h5h.d(jA)) {
            int iOrdinal = g9jVar2.ordinal();
            if (iOrdinal == 0) {
                int i2 = (int) (jA >> 32);
                jA = ual.c(i2, i2);
            } else {
                if (iOrdinal != 1) {
                    qp3.c();
                    return 0L;
                }
                int i3 = (int) (jA & 4294967295L);
                jA = ual.c(i3, i3);
            }
        }
        if (g9jVar != null && !h5h.d(jA2)) {
            int iOrdinal2 = g9jVar.ordinal();
            if (iOrdinal2 == 0) {
                int i4 = (int) (jA2 >> 32);
                jC = ual.c(i4, i4);
            } else {
                if (iOrdinal2 != 1) {
                    qp3.c();
                    return 0L;
                }
                int i5 = (int) (jA2 & 4294967295L);
                jC = ual.c(i5, i5);
            }
            jA2 = jC;
        }
        int iMin = Math.min(h5h.g(jA), h5h.g(jA2));
        int iMax = Math.max(h5h.f(jA), h5h.f(jA2));
        return h5h.h(j) ? ual.c(iMax, iMin) : ual.c(iMin, iMax);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final uc2 B(qti qtiVar) {
        qtiVar.getClass();
        Integer num = qtiVar.r;
        Long l = qtiVar.p;
        long j = qtiVar.k;
        String str = qtiVar.j;
        Boolean bool = null;
        switch (str.hashCode()) {
            case -1544438277:
                if (str.equals("episode") && l != null) {
                    String strValueOf = String.valueOf(l.longValue());
                    if (num != null) {
                        return new exd(strValueOf, num.intValue(), (Integer) null, qtiVar.s, 4);
                    }
                }
                return null;
            case -906335517:
                if (str.equals("season") && l != null) {
                    String strValueOf2 = String.valueOf(l.longValue());
                    if (num != null) {
                        return new exd(strValueOf2, num.intValue(), (Integer) null, (Integer) null, 12);
                    }
                }
                return null;
            case 3322014:
                if (str.equals("list")) {
                    return new sz7((String) null, String.valueOf(j), qtiVar.v, 1);
                }
                return null;
            case 3529469:
                if (str.equals("show")) {
                    return new owe(6, bool, String.valueOf(j));
                }
                return null;
            case 104087344:
                if (str.equals("movie")) {
                    return new tx9(String.valueOf(j), null);
                }
                return null;
            default:
                return null;
        }
    }

    public static final List C(String str, List list) {
        ArrayList arrayListW = tb2.w(list);
        for (Object obj : list) {
            if (((snh) obj).a()) {
                arrayListW.add(obj);
            }
        }
        byte b2 = 4;
        return ql2.n1(arrayListW, new tle(new u45(new tle(new y8f((byte) 28), (byte) 3), str, b2), b2));
    }

    public static final String D(ep1 ep1Var) {
        ep1Var.getClass();
        return g(ep1Var, ep1Var.u);
    }

    public static final String E(m1g m1gVar, long j) {
        m1gVar.a0(j);
        return g(m1gVar.b(), j);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object F(Collection collection, Set set, Set set2, ut5 ut5Var, la3 la3Var) {
        x3j x3jVar;
        Iterator it;
        if (la3Var instanceof x3j) {
            x3jVar = (x3j) la3Var;
            int i = x3jVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                x3jVar.y = i - Integer.MIN_VALUE;
            } else {
                x3jVar = new x3j(la3Var);
            }
        } else {
            x3jVar = new x3j(la3Var);
        }
        Object obj = x3jVar.x;
        int i2 = x3jVar.y;
        if (i2 == 0) {
            d26.N(obj);
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : collection) {
                String str = (String) obj2;
                if (!set.contains(str) && !set2.contains(str)) {
                    arrayList.add(obj2);
                }
            }
            it = ql2.D0(arrayList, 900).iterator();
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = x3jVar.w;
            ut5 ut5Var2 = x3jVar.v;
            d26.N(obj);
            ut5Var = ut5Var2;
        }
        while (it.hasNext()) {
            List list = (List) it.next();
            x3jVar.v = ut5Var;
            x3jVar.w = it;
            x3jVar.y = 1;
            Object objP = ut5Var.p(list, x3jVar);
            jc3 jc3Var = jc3.q;
            if (objP == jc3Var) {
                return jc3Var;
            }
        }
        return woi.a;
    }

    public static final void G(Context context, int i) {
        AppWidgetProviderInfo appWidgetInfo;
        ComponentName componentName;
        context.getClass();
        AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(context);
        if (appWidgetManager == null || (appWidgetInfo = appWidgetManager.getAppWidgetInfo(i)) == null || (componentName = appWidgetInfo.provider) == null) {
            return;
        }
        context.sendBroadcast(new Intent("android.appwidget.action.APPWIDGET_UPDATE").setComponent(componentName).putExtra("appWidgetIds", new int[]{i}));
    }

    public static final boolean H(int i, sm4 sm4Var, lk5 lk5Var, b1d b1dVar) {
        lk5 lk5VarL;
        h4a h4aVar = new h4a(0, new lk5[16]);
        if (!lk5Var.q.F) {
            j17.c("visitChildren called on an unattached node");
        }
        h4a h4aVar2 = new h4a(0, new rr9[16]);
        rr9 rr9Var = lk5Var.q;
        rr9 rr9Var2 = rr9Var.x;
        if (rr9Var2 == null) {
            rn3.p(h4aVar2, rr9Var);
        } else {
            h4aVar2.b(rr9Var2);
        }
        while (true) {
            int i2 = h4aVar2.u;
            if (i2 == 0) {
                break;
            }
            rr9 rr9VarK = (rr9) h4aVar2.m(i2 - 1);
            if ((rr9VarK.v & 1024) == 0) {
                rn3.p(h4aVar2, rr9VarK);
            } else {
                while (rr9VarK != null) {
                    if ((rr9VarK.u & 1024) != 0) {
                        h4a h4aVar3 = null;
                        while (rr9VarK != null) {
                            if (rr9VarK instanceof lk5) {
                                lk5 lk5Var2 = (lk5) rr9VarK;
                                if (lk5Var2.F) {
                                    h4aVar.b(lk5Var2);
                                }
                            } else if ((rr9VarK.u & 1024) != 0 && (rr9VarK instanceof sz3)) {
                                int i3 = 0;
                                for (rr9 rr9Var3 = ((sz3) rr9VarK).H; rr9Var3 != null; rr9Var3 = rr9Var3.x) {
                                    if ((rr9Var3.u & 1024) != 0) {
                                        i3++;
                                        if (i3 == 1) {
                                            rr9VarK = rr9Var3;
                                        } else {
                                            if (h4aVar3 == null) {
                                                h4aVar3 = new h4a(0, new rr9[16]);
                                            }
                                            if (rr9VarK != null) {
                                                h4aVar3.b(rr9VarK);
                                                rr9VarK = null;
                                            }
                                            h4aVar3.b(rr9Var3);
                                        }
                                    }
                                }
                                if (i3 != 1) {
                                }
                            }
                            rr9VarK = rn3.K(h4aVar3);
                        }
                        break;
                    }
                    rr9VarK = rr9VarK.x;
                }
            }
        }
        while (h4aVar.u != 0 && (lk5VarL = l(h4aVar, b1dVar, i)) != null) {
            if (lk5VarL.v1().a) {
                return ((Boolean) sm4Var.j(lk5VarL)).booleanValue();
            }
            if (n(i, sm4Var, lk5VarL, b1dVar)) {
                return true;
            }
            h4aVar.l(lk5VarL);
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final uc2 I(qti qtiVar) {
        qtiVar.getClass();
        Integer num = qtiVar.r;
        Long l = qtiVar.p;
        long j = qtiVar.k;
        String str = qtiVar.j;
        switch (str.hashCode()) {
            case -1544438277:
                if (str.equals("episode") && l != null) {
                    String strValueOf = String.valueOf(l.longValue());
                    if (num != null) {
                        int iIntValue = num.intValue();
                        Integer num2 = qtiVar.s;
                        if (num2 != null) {
                            return new ot4(strValueOf, iIntValue, num2.intValue(), null);
                        }
                    }
                }
                return null;
            case -906335517:
                if (str.equals("season") && l != null) {
                    String strValueOf2 = String.valueOf(l.longValue());
                    if (num != null) {
                        return new gud(num.intValue(), strValueOf2, null);
                    }
                }
                return null;
            case 3322014:
                if (str.equals("list")) {
                    return new vw7(String.valueOf(j), qtiVar.v);
                }
                return null;
            case 3529469:
                if (str.equals("show")) {
                    return new vre(String.valueOf(j), null);
                }
                return null;
            case 104087344:
                if (str.equals("movie")) {
                    return new bu9(String.valueOf(j), null);
                }
                return null;
            default:
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:42:0x008c  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ee  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final ArrayList J(List list) {
        String str;
        Long l;
        String strValueOf;
        String str2;
        String strConcat;
        String strConcat2;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            Object egVar = null;
            if (i < 0) {
                bn1.b0();
                throw null;
            }
            mjj mjjVar = (mjj) obj;
            w4k w4kVar = mjjVar.c;
            if (w4kVar != null) {
                n4k n4kVar = w4kVar.b;
                Long l2 = w4kVar.a;
                if (l2 != null) {
                    long jLongValue = l2.longValue();
                    String str3 = mjjVar.d;
                    if (str3 != null) {
                        String str4 = !xcg.X0(str3) ? str3 : null;
                        if (str4 != null && (str = mjjVar.b) != null && (l = mjjVar.f) != null) {
                            long jLongValue2 = l.longValue();
                            if (n4kVar == null || (strValueOf = n4kVar.a) == null) {
                                strValueOf = String.valueOf(jLongValue);
                            } else {
                                if (xcg.X0(strValueOf)) {
                                    strValueOf = null;
                                }
                                if (strValueOf == null) {
                                    strValueOf = String.valueOf(jLongValue);
                                }
                            }
                            String string = mjjVar.j;
                            if (string == null) {
                                StringBuilder sb = new StringBuilder("wetrakr-");
                                sb.append(i);
                                sb.append("-");
                                sb.append(jLongValue);
                                bjb.B(sb, "-", jLongValue2, "-");
                                sb.append(str);
                                string = sb.toString();
                            }
                            String strValueOf2 = String.valueOf(jLongValue);
                            if (n4kVar == null || (str2 = n4kVar.b) == null) {
                                str2 = strValueOf;
                            } else {
                                if (xcg.X0(str2)) {
                                    str2 = null;
                                }
                                if (str2 == null) {
                                    str2 = strValueOf;
                                }
                            }
                            String str5 = string;
                            fg fgVar = new fg(strValueOf2, strValueOf, str2, qqh.a(w4kVar.c));
                            gg ggVar = mjjVar.e != null ? gg.u : e77.i(mjjVar.g, "movie") ? gg.q : gg.t;
                            String strValueOf3 = String.valueOf(jLongValue2);
                            vkj vkjVar = mjjVar.k;
                            Integer num = vkjVar != null ? vkjVar.a : null;
                            String str6 = mjjVar.l;
                            if (str6 == null) {
                                strConcat = null;
                            } else {
                                if (xcg.X0(str6)) {
                                    str6 = null;
                                }
                                if (str6 != null) {
                                    strConcat = "https://image.tmdb.org/t/p/w500".concat(str6);
                                } else {
                                    strConcat = null;
                                }
                            }
                            String str7 = mjjVar.m;
                            if (str7 == null) {
                                strConcat2 = null;
                            } else {
                                if (xcg.X0(str7)) {
                                    str7 = null;
                                }
                                if (str7 != null) {
                                    strConcat2 = "https://image.tmdb.org/t/p/w780".concat(str7);
                                } else {
                                    strConcat2 = null;
                                }
                            }
                            Integer num2 = mjjVar.n;
                            Integer num3 = mjjVar.o;
                            String str8 = mjjVar.e;
                            Double d = mjjVar.h;
                            egVar = new eg(str5, fgVar, ggVar, strValueOf3, num, str4, null, strConcat, strConcat2, num2, num3, null, str8, str, d != null ? Integer.valueOf((int) d.doubleValue()) : null, null, 34880);
                        }
                    }
                }
            }
            if (egVar != null) {
                arrayList.add(egVar);
            }
            i = i2;
        }
        return arrayList;
    }

    public static final yth K(qti qtiVar) {
        return new yth(qtiVar.a, qtiVar.c, qtiVar.d, false, qtiVar.b, (String) null, (String) null, 0, 0, (Integer) null, (String) null, (oei) null, qtiVar.x, false, (String) null, 57320);
    }

    public static final Boolean L(int i, sm4 sm4Var, lk5 lk5Var, b1d b1dVar) {
        int iOrdinal = lk5Var.y1().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                lk5 lk5VarP = gq4.P(lk5Var);
                if (lk5VarP == null) {
                    ds.r("ActiveParent must have a focusedChild");
                    return null;
                }
                int iOrdinal2 = lk5VarP.y1().ordinal();
                if (iOrdinal2 != 0) {
                    if (iOrdinal2 == 1) {
                        Boolean boolL = L(i, sm4Var, lk5VarP, b1dVar);
                        if (!e77.i(boolL, Boolean.FALSE)) {
                            return boolL;
                        }
                        if (b1dVar == null) {
                            if (lk5VarP.y1() != gk5.t) {
                                ds.r("Searching for active node in inactive hierarchy");
                                return null;
                            }
                            lk5 lk5VarM = gq4.M(lk5VarP);
                            if (lk5VarM == null) {
                                ds.r("ActiveParent must have a focusedChild");
                                return null;
                            }
                            b1dVar = gq4.N(lk5VarM);
                        }
                        return Boolean.valueOf(n(i, sm4Var, lk5Var, b1dVar));
                    }
                    if (iOrdinal2 != 2) {
                        if (iOrdinal2 != 3) {
                            qp3.c();
                            return null;
                        }
                        ds.r("ActiveParent must have a focusedChild");
                        return null;
                    }
                }
                if (b1dVar == null) {
                    b1dVar = gq4.N(lk5VarP);
                }
                return Boolean.valueOf(n(i, sm4Var, lk5Var, b1dVar));
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    qp3.c();
                    return null;
                }
                if (lk5Var.v1().a) {
                    return (Boolean) sm4Var.j(lk5Var);
                }
                return b1dVar == null ? Boolean.valueOf(m(lk5Var, i, sm4Var)) : Boolean.valueOf(H(i, sm4Var, lk5Var, b1dVar));
            }
        }
        return Boolean.valueOf(m(lk5Var, i, sm4Var));
    }

    public static boolean M(int i, Context context, String str) {
        try {
            AppOpsManager appOpsManager = (AppOpsManager) ((Context) ufk.a(context).a).getSystemService("appops");
            if (appOpsManager == null) {
                throw new NullPointerException("context.getSystemService(Context.APP_OPS_SERVICE) is null");
            }
            appOpsManager.checkPackage(i, str);
            return true;
        } catch (SecurityException unused) {
            return false;
        }
    }

    public static final int N(String str) {
        String lowerCase;
        if (str != null) {
            lowerCase = str.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        } else {
            lowerCase = null;
        }
        if (lowerCase == null) {
            return 6;
        }
        switch (lowerCase.hashCode()) {
            case -1067215565:
                return lowerCase.equals("trailer") ? 0 : 6;
            case -877706672:
                return lowerCase.equals("teaser") ? 1 : 6;
            case -653345376:
                return lowerCase.equals("bloopers") ? 5 : 6;
            case -150676689:
                return lowerCase.equals("featurette") ? 3 : 6;
            case 3056464:
                return lowerCase.equals("clip") ? 2 : 6;
            case 1854443164:
                return lowerCase.equals("behind the scenes") ? 4 : 6;
            default:
                return 6;
        }
    }

    public static int O(byte[] bArr, int i, ie0 ie0Var) {
        int i2 = i + 1;
        byte b2 = bArr[i];
        if (b2 < 0) {
            return T(b2, i2, ie0Var, bArr);
        }
        ie0Var.a = b2;
        return i2;
    }

    public static Object P(AbstractCollection abstractCollection) {
        Iterator it = abstractCollection.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    public static dsk Q(Object obj) {
        if (obj == null) {
            return dsk.j;
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (u1l.b) {
                str = (String) u1l.a.x(str);
            }
            return new lsk(str);
        }
        if (obj instanceof Double) {
            return new cpk((Double) obj);
        }
        if (obj instanceof Long) {
            return new cpk(Double.valueOf(((Long) obj).doubleValue()));
        }
        if (obj instanceof Integer) {
            return new cpk(Double.valueOf(((Integer) obj).doubleValue()));
        }
        if (obj instanceof Boolean) {
            return new unk((Boolean) obj);
        }
        if (!(obj instanceof Map)) {
            if (!(obj instanceof List)) {
                ds.i("Invalid value type");
                return null;
            }
            fnk fnkVar = new fnk();
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                fnkVar.u(fnkVar.s(), Q(it.next()));
            }
            return fnkVar;
        }
        yrk yrkVar = new yrk();
        Map map = (Map) obj;
        for (Object string : map.keySet()) {
            dsk dskVarQ = Q(map.get(string));
            if (string != null) {
                if (!(string instanceof String)) {
                    string = string.toString();
                }
                yrkVar.k((String) string, dskVarQ);
            }
        }
        return yrkVar;
    }

    public static exk R(ih1 ih1Var) {
        return new exk(ih1Var);
    }

    public static boolean S(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static int T(int i, int i2, ie0 ie0Var, byte[] bArr) {
        byte b2 = bArr[i2];
        int i3 = i2 + 1;
        int i4 = i & 127;
        if (b2 >= 0) {
            ie0Var.a = i4 | (b2 << 7);
            return i3;
        }
        int i5 = i4 | ((b2 & 127) << 7);
        int i6 = i2 + 2;
        byte b3 = bArr[i3];
        if (b3 >= 0) {
            ie0Var.a = i5 | (b3 << 14);
            return i6;
        }
        int i7 = i5 | ((b3 & 127) << 14);
        int i8 = i2 + 3;
        byte b4 = bArr[i6];
        if (b4 >= 0) {
            ie0Var.a = i7 | (b4 << 21);
            return i8;
        }
        int i9 = i7 | ((b4 & 127) << 21);
        int i10 = i2 + 4;
        byte b5 = bArr[i8];
        if (b5 >= 0) {
            ie0Var.a = i9 | (b5 << 28);
            return i10;
        }
        int i11 = i9 | ((b5 & 127) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                ie0Var.a = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    public static dsk U(s8l s8lVar) {
        if (s8lVar == null) {
            return dsk.i;
        }
        int iB = s8lVar.B() - 1;
        if (iB == 1) {
            if (!s8lVar.v()) {
                return dsk.p;
            }
            String strW = s8lVar.w();
            if (u1l.b) {
                strW = (String) u1l.a.x(strW);
            }
            return new lsk(strW);
        }
        if (iB == 2) {
            return s8lVar.z() ? new cpk(Double.valueOf(s8lVar.A())) : new cpk(null);
        }
        if (iB == 3) {
            return s8lVar.x() ? new unk(Boolean.valueOf(s8lVar.y())) : new unk(null);
        }
        if (iB != 4) {
            ds.i("Unknown type found. Cannot convert entity");
            return null;
        }
        List listT = s8lVar.t();
        ArrayList arrayList = new ArrayList();
        Iterator it = listT.iterator();
        while (it.hasNext()) {
            arrayList.add(U((s8l) it.next()));
        }
        return new gsk(s8lVar.u(), arrayList);
    }

    public static int V(int i, int i2, ie0 ie0Var, byte[] bArr) throws vok {
        int iO = O(bArr, i, ie0Var);
        int i3 = ie0Var.a;
        if (i3 < 0) {
            vbd.v("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return 0;
        }
        if (i3 <= i2 - iO) {
            return iO;
        }
        vbd.v("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return 0;
    }

    public static int W(byte[] bArr, int i, ie0 ie0Var) {
        long j = bArr[i];
        int i2 = i + 1;
        if (j >= 0) {
            ie0Var.b = j;
            return i2;
        }
        int i3 = i + 2;
        byte b2 = bArr[i2];
        long j2 = (j & 127) | (((long) (b2 & 127)) << 7);
        int i4 = 7;
        while (b2 < 0) {
            int i5 = i3 + 1;
            byte b3 = bArr[i3];
            i4 += 7;
            j2 |= ((long) (b3 & 127)) << i4;
            b2 = b3;
            i3 = i5;
        }
        ie0Var.b = j2;
        return i3;
    }

    public static int X(int i, byte[] bArr) {
        return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24);
    }

    public static long Y(int i, byte[] bArr) {
        return (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48) | ((((long) bArr[i + 7]) & 255) << 56);
    }

    public static int Z(byte[] bArr, int i, ie0 ie0Var) throws vok {
        int iV = V(i, bArr.length, ie0Var, bArr);
        int i2 = ie0Var.a;
        if (i2 == 0) {
            ie0Var.c = "";
            return iV;
        }
        ie0Var.c = xpk.d(bArr, iV, i2);
        return iV + i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0038, code lost:
    
        if (r10 <= r7) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003f, code lost:
    
        if (r9 >= r6) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0046, code lost:
    
        if (r8 <= r5) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0048, code lost:
    
        if (r21 == 3) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004a, code lost:
    
        if (r21 != 4) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004c, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004d, code lost:
    
        if (r21 != 3) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004f, code lost:
    
        r1 = r11 - r19.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0054, code lost:
    
        if (r21 != 4) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0056, code lost:
    
        r1 = r19.a - r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x005a, code lost:
    
        if (r21 != 5) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x005c, code lost:
    
        r1 = r9 - r19.d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0061, code lost:
    
        if (r21 != 6) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0063, code lost:
    
        r1 = r19.b - r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x006a, code lost:
    
        if (r1 >= 0.0f) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x006c, code lost:
    
        r1 = 0.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x006e, code lost:
    
        if (r21 != 3) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0070, code lost:
    
        r11 = r11 - r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0072, code lost:
    
        if (r21 != 4) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0074, code lost:
    
        r11 = r2 - r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0077, code lost:
    
        if (r21 != 5) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0079, code lost:
    
        r11 = r9 - r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x007c, code lost:
    
        if (r21 != 6) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x007e, code lost:
    
        r11 = r6 - r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0084, code lost:
    
        if (r11 >= 1.0f) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0086, code lost:
    
        r11 = 1.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0089, code lost:
    
        if (r1 >= r11) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x008b, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x008c, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x008d, code lost:
    
        defpackage.ds.r("This function should only be used for 2-D focus search");
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0090, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0091, code lost:
    
        defpackage.ds.r("This function should only be used for 2-D focus search");
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0094, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0095, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0031, code lost:
    
        if (r11 >= r2) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean a(defpackage.b1d r18, defpackage.b1d r19, defpackage.b1d r20, int r21) {
        /*
            r0 = r18
            r1 = r19
            r2 = r20
            r3 = r21
            boolean r4 = b(r3, r2, r0)
            float r5 = r2.b
            float r6 = r2.d
            float r7 = r2.a
            float r2 = r2.c
            float r8 = r0.d
            float r9 = r0.b
            float r10 = r0.c
            float r11 = r0.a
            r12 = 0
            if (r4 != 0) goto L99
            boolean r0 = b(r3, r1, r0)
            if (r0 == 0) goto L99
            java.lang.String r4 = "This function should only be used for 2-D focus search"
            r13 = 6
            r14 = 5
            r15 = 4
            r18 = 1
            r0 = 3
            if (r3 != r0) goto L34
            int r16 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r16 < 0) goto L95
            goto L48
        L34:
            if (r3 != r15) goto L3b
            int r16 = (r10 > r7 ? 1 : (r10 == r7 ? 0 : -1))
            if (r16 > 0) goto L95
            goto L48
        L3b:
            if (r3 != r14) goto L42
            int r16 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
            if (r16 < 0) goto L95
            goto L48
        L42:
            if (r3 != r13) goto L96
            int r16 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r16 > 0) goto L95
        L48:
            if (r3 == r0) goto L4c
            if (r3 != r15) goto L4d
        L4c:
            return r18
        L4d:
            if (r3 != r0) goto L54
            float r1 = r1.c
            float r1 = r11 - r1
            goto L66
        L54:
            if (r3 != r15) goto L5a
            float r1 = r1.a
            float r1 = r1 - r10
            goto L66
        L5a:
            if (r3 != r14) goto L61
            float r1 = r1.d
            float r1 = r9 - r1
            goto L66
        L61:
            if (r3 != r13) goto L91
            float r1 = r1.b
            float r1 = r1 - r8
        L66:
            r16 = 0
            int r17 = (r1 > r16 ? 1 : (r1 == r16 ? 0 : -1))
            if (r17 >= 0) goto L6e
            r1 = r16
        L6e:
            if (r3 != r0) goto L72
            float r11 = r11 - r7
            goto L80
        L72:
            if (r3 != r15) goto L77
            float r11 = r2 - r10
            goto L80
        L77:
            if (r3 != r14) goto L7c
            float r11 = r9 - r5
            goto L80
        L7c:
            if (r3 != r13) goto L8d
            float r11 = r6 - r8
        L80:
            r0 = 1065353216(0x3f800000, float:1.0)
            int r2 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
            if (r2 >= 0) goto L87
            r11 = r0
        L87:
            int r0 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            if (r0 >= 0) goto L8c
            return r18
        L8c:
            return r12
        L8d:
            defpackage.ds.r(r4)
            return r12
        L91:
            defpackage.ds.r(r4)
            return r12
        L95:
            return r18
        L96:
            defpackage.ds.r(r4)
        L99:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sqh.a(b1d, b1d, b1d, int):boolean");
    }

    public static int a0(byte[] bArr, int i, ie0 ie0Var) throws vok {
        int iV = V(i, bArr.length, ie0Var, bArr);
        int i2 = ie0Var.a;
        if (i2 == 0) {
            ie0Var.c = onk.t;
            return iV;
        }
        ie0Var.c = onk.m(bArr, iV, i2);
        return iV + i2;
    }

    public static final boolean b(int i, b1d b1dVar, b1d b1dVar2) {
        if (i == 3 || i == 4) {
            return b1dVar.d > b1dVar2.b && b1dVar.b < b1dVar2.d;
        }
        if (i == 5 || i == 6) {
            return b1dVar.c > b1dVar2.a && b1dVar.a < b1dVar2.c;
        }
        ds.r("This function should only be used for 2-D focus search");
        return false;
    }

    public static int b0(mpk mpkVar, byte[] bArr, int i, int i2, ie0 ie0Var) throws vok {
        gok gokVarA = mpkVar.a();
        int iD0 = d0(gokVarA, mpkVar, bArr, i, i2, ie0Var);
        mpkVar.c(gokVarA);
        ie0Var.c = gokVarA;
        return iD0;
    }

    public static cgi c(r0h r0hVar, xq3 xq3Var, q7e q7eVar) {
        ni1 ni1Var = new ni1((byte) 1);
        q0h q0hVar = new q0h(r0hVar, null, null, ni1Var, 6);
        xq3Var.a(q0hVar);
        if (((h4a) q0hVar.a().t).u == 0) {
            return null;
        }
        long jA = A(r0hVar.v, ni1Var, q7eVar);
        h5h h5hVar = r0hVar.w;
        return new cgi(q0h.h(q0hVar, jA, h5hVar != null ? new h5h(A(h5hVar.a, ni1Var, q7eVar)) : null, 4), ni1Var);
    }

    public static int c0(mpk mpkVar, byte[] bArr, int i, int i2, int i3, ie0 ie0Var) throws vok {
        gok gokVarA = mpkVar.a();
        int iE0 = e0(gokVarA, mpkVar, bArr, i, i2, i3, ie0Var);
        mpkVar.c(gokVarA);
        ie0Var.c = gokVarA;
        return iE0;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:33:0x00de  */
    /* JADX WARN: Code duplicated, block: B:36:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:40:0x0122  */
    /* JADX WARN: Code duplicated, block: B:43:0x0137  */
    /* JADX WARN: Code duplicated, block: B:51:0x015d  */
    /* JADX WARN: Code duplicated, block: B:59:0x0144 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x0131 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x016a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x0157 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00d6, code lost:
    
        if (r15 != r6) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0119, code lost:
    
        if (r15 == r6) goto L38;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00d6 -> B:32:0x00d8). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x0119 -> B:39:0x011c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object d(java.util.Collection r9, java.util.Set r10, java.util.Set r11, defpackage.ut5 r12, defpackage.ut5 r13, defpackage.gt5 r14, defpackage.la3 r15) {
        /*
            Method dump skipped, instruction units count: 378
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sqh.d(java.util.Collection, java.util.Set, java.util.Set, ut5, ut5, gt5, la3):java.lang.Object");
    }

    public static int d0(Object obj, mpk mpkVar, byte[] bArr, int i, int i2, ie0 ie0Var) throws vok {
        int iV = V(i, i2, ie0Var, bArr);
        int i3 = ie0Var.a;
        int i4 = ie0Var.d + 1;
        ie0Var.d = i4;
        k0(i4);
        int i5 = i3 + iV;
        mpkVar.h(obj, bArr, iV, i5, ie0Var);
        ie0Var.d--;
        ie0Var.c = obj;
        return i5;
    }

    public static int e0(Object obj, mpk mpkVar, byte[] bArr, int i, int i2, int i3, ie0 ie0Var) throws vok {
        int i4 = ie0Var.d + 1;
        ie0Var.d = i4;
        k0(i4);
        int iX = ((gpk) mpkVar).x(obj, bArr, i, i2, i3, ie0Var);
        ie0Var.d--;
        ie0Var.c = obj;
        return iX;
    }

    public static final void f(lk5 lk5Var, h4a h4aVar) {
        if (!lk5Var.q.F) {
            j17.c("visitChildren called on an unattached node");
        }
        h4a h4aVar2 = new h4a(0, new rr9[16]);
        rr9 rr9Var = lk5Var.q;
        rr9 rr9Var2 = rr9Var.x;
        if (rr9Var2 == null) {
            rn3.p(h4aVar2, rr9Var);
        } else {
            h4aVar2.b(rr9Var2);
        }
        while (true) {
            int i = h4aVar2.u;
            if (i == 0) {
                return;
            }
            rr9 rr9VarK = (rr9) h4aVar2.m(i - 1);
            if ((rr9VarK.v & 1024) == 0) {
                rn3.p(h4aVar2, rr9VarK);
            } else {
                while (rr9VarK != null) {
                    if ((rr9VarK.u & 1024) != 0) {
                        h4a h4aVar3 = null;
                        while (rr9VarK != null) {
                            if (rr9VarK instanceof lk5) {
                                lk5 lk5Var2 = (lk5) rr9VarK;
                                if (lk5Var2.F && !rn3.S(lk5Var2).j0) {
                                    if (lk5Var2.v1().a) {
                                        h4aVar.b(lk5Var2);
                                    } else {
                                        f(lk5Var2, h4aVar);
                                    }
                                }
                            } else if ((rr9VarK.u & 1024) != 0 && (rr9VarK instanceof sz3)) {
                                int i2 = 0;
                                for (rr9 rr9Var3 = ((sz3) rr9VarK).H; rr9Var3 != null; rr9Var3 = rr9Var3.x) {
                                    if ((rr9Var3.u & 1024) != 0) {
                                        i2++;
                                        if (i2 == 1) {
                                            rr9VarK = rr9Var3;
                                        } else {
                                            if (h4aVar3 == null) {
                                                h4aVar3 = new h4a(0, new rr9[16]);
                                            }
                                            if (rr9VarK != null) {
                                                h4aVar3.b(rr9VarK);
                                                rr9VarK = null;
                                            }
                                            h4aVar3.b(rr9Var3);
                                        }
                                    }
                                }
                                if (i2 != 1) {
                                }
                            }
                            rr9VarK = rn3.K(h4aVar3);
                        }
                        break;
                    }
                    rr9VarK = rr9VarK.x;
                }
            }
        }
    }

    public static int f0(int i, byte[] bArr, int i2, int i3, sok sokVar, ie0 ie0Var) {
        hok hokVar = (hok) sokVar;
        int iO = O(bArr, i2, ie0Var);
        hokVar.f(ie0Var.a);
        while (iO < i3) {
            int iO2 = O(bArr, iO, ie0Var);
            if (i != ie0Var.a) {
                break;
            }
            iO = O(bArr, iO2, ie0Var);
            hokVar.f(ie0Var.a);
        }
        return iO;
    }

    public static final String g(ep1 ep1Var, long j) {
        if (j == 0) {
            return "";
        }
        p5e p5eVar = ep1Var.q;
        if (p5eVar == null) {
            ds.r("Unreacheable");
            return null;
        }
        if (p5eVar.b() < j) {
            byte[] bArrL = ul8.L(ep1Var, (int) j);
            return qqh.c(bArrL, 0, bArrL.length);
        }
        byte[] bArr = p5eVar.a;
        int i = p5eVar.b;
        String strC = qqh.c(bArr, i, Math.min(p5eVar.c, ((int) j) + i));
        ep1Var.p(j);
        return strC;
    }

    public static int g0(byte[] bArr, int i, sok sokVar, ie0 ie0Var) throws vok {
        hok hokVar = (hok) sokVar;
        int iV = V(i, bArr.length, ie0Var, bArr);
        int i2 = ie0Var.a + iV;
        while (iV < i2) {
            iV = O(bArr, iV, ie0Var);
            hokVar.f(ie0Var.a);
        }
        if (iV == i2) {
            return iV;
        }
        vbd.v("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return 0;
    }

    public static final int h(long j, eh7 eh7Var) {
        if ((Long.MIN_VALUE & j) != 0 && eh7Var != eh7.q) {
            j >>= 30;
        }
        return ((int) j) & 32767;
    }

    public static int h0(mpk mpkVar, int i, byte[] bArr, int i2, int i3, sok sokVar, ie0 ie0Var) throws vok {
        int iB0 = b0(mpkVar, bArr, i2, i3, ie0Var);
        sokVar.add(ie0Var.c);
        while (iB0 < i3) {
            int iO = O(bArr, iB0, ie0Var);
            if (i != ie0Var.a) {
                break;
            }
            iB0 = b0(mpkVar, bArr, iO, i3, ie0Var);
            sokVar.add(ie0Var.c);
        }
        return iB0;
    }

    public static final int i(long j, eh7 eh7Var) {
        if ((Long.MIN_VALUE & j) == 0 || eh7Var == eh7.q) {
            j >>= 30;
        }
        return ((int) j) & 32767;
    }

    public static int i0(int i, byte[] bArr, int i2, int i3, rpk rpkVar, ie0 ie0Var) throws vok {
        if ((i >>> 3) == 0) {
            vbd.v("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int iW = W(bArr, i2, ie0Var);
            rpkVar.d(i, Long.valueOf(ie0Var.b));
            return iW;
        }
        if (i4 == 1) {
            rpkVar.d(i, Long.valueOf(Y(i2, bArr)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int iV = V(i2, bArr.length, ie0Var, bArr);
            int i5 = ie0Var.a;
            if (i5 == 0) {
                rpkVar.d(i, onk.t);
            } else {
                rpkVar.d(i, onk.m(bArr, iV, i5));
            }
            return iV + i5;
        }
        if (i4 != 3) {
            if (i4 == 5) {
                rpkVar.d(i, Integer.valueOf(X(i2, bArr)));
                return i2 + 4;
            }
            vbd.v("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i6 = (i & (-8)) | 4;
        rpk rpkVarA = rpk.a();
        int i7 = ie0Var.d + 1;
        ie0Var.d = i7;
        k0(i7);
        int i8 = 0;
        while (i2 < i3) {
            int iO = O(bArr, i2, ie0Var);
            int i9 = ie0Var.a;
            if (i9 == i6) {
                i8 = i9;
                i2 = iO;
                break;
            }
            i2 = i0(i9, bArr, iO, i3, rpkVarA, ie0Var);
            i8 = i9;
        }
        ie0Var.d--;
        if (i2 > i3 || i8 != i6) {
            vbd.v("Failed to parse the message.");
            return 0;
        }
        rpkVar.d(i, rpkVarA);
        return i2;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004e  */
    /* JADX WARN: Code duplicated, block: B:21:0x0058  */
    /* JADX WARN: Code duplicated, block: B:23:0x006a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x006b  */
    /* JADX WARN: Code duplicated, block: B:29:0x009a  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:48:0x00cc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x00c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x00d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x00d2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0056 -> B:26:0x007b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x006b -> B:25:0x0073). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:31:0x00a0
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object j(defpackage.zs1 r17, java.io.OutputStream r18, long r19, defpackage.la3 r21) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 243
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sqh.j(zs1, java.io.OutputStream, long, la3):java.lang.Object");
    }

    public static int j0(int i, byte[] bArr, int i2, int i3, ie0 ie0Var) throws vok {
        if ((i >>> 3) == 0) {
            vbd.v("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i4 = i & 7;
        if (i4 == 0) {
            return W(bArr, i2, ie0Var);
        }
        if (i4 == 1) {
            return i2 + 8;
        }
        if (i4 == 2) {
            return V(i2, bArr.length, ie0Var, bArr) + ie0Var.a;
        }
        if (i4 != 3) {
            if (i4 == 5) {
                return i2 + 4;
            }
            vbd.v("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i5 = (i & (-8)) | 4;
        int i6 = ie0Var.d + 1;
        ie0Var.d = i6;
        k0(i6);
        int i7 = 0;
        while (i2 < i3) {
            i2 = O(bArr, i2, ie0Var);
            i7 = ie0Var.a;
            if (i7 == i5) {
                break;
            }
            i2 = j0(i7, bArr, i2, i3, ie0Var);
        }
        ie0Var.d--;
        if (i2 <= i3 && i7 == i5) {
            return i2;
        }
        vbd.v("Failed to parse the message.");
        return 0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final String k(m8i m8iVar) {
        h3i h3iVar;
        yyh yyhVar;
        nzh nzhVar;
        xzh xzhVar;
        hai haiVar;
        yyh yyhVar2;
        l1i l1iVar;
        yyh yyhVar3;
        String str = m8iVar.a;
        switch (str.hashCode()) {
            case -991716523:
                if (!str.equals("person") || (h3iVar = m8iVar.f) == null || (yyhVar = h3iVar.b) == null) {
                    return null;
                }
                return bjb.C(yyhVar.a, "person_");
            case 3322014:
                if (!str.equals("list") || (nzhVar = m8iVar.g) == null || (xzhVar = nzhVar.o) == null) {
                    return null;
                }
                return bjb.C(xzhVar.a, "list_");
            case 3529469:
                if (!str.equals("show") || (haiVar = m8iVar.d) == null || (yyhVar2 = haiVar.c) == null) {
                    return null;
                }
                return bjb.C(yyhVar2.a, "show_");
            case 104087344:
                if (!str.equals("movie") || (l1iVar = m8iVar.c) == null || (yyhVar3 = l1iVar.c) == null) {
                    return null;
                }
                return bjb.C(yyhVar3.a, "movie_");
            default:
                return null;
        }
    }

    public static void k0(int i) throws vok {
        if (i < 100) {
            return;
        }
        vbd.v("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }

    public static final lk5 l(h4a h4aVar, b1d b1dVar, int i) {
        b1d b1dVarL;
        lk5 lk5Var = null;
        if (i == 3) {
            b1dVarL = b1dVar.l((b1dVar.c - b1dVar.a) + 1.0f, 0.0f);
        } else if (i == 4) {
            b1dVarL = b1dVar.l(-((b1dVar.c - b1dVar.a) + 1.0f), 0.0f);
        } else if (i == 5) {
            b1dVarL = b1dVar.l(0.0f, (b1dVar.d - b1dVar.b) + 1.0f);
        } else {
            if (i != 6) {
                ds.r("This function should only be used for 2-D focus search");
                return null;
            }
            b1dVarL = b1dVar.l(0.0f, -((b1dVar.d - b1dVar.b) + 1.0f));
        }
        Object[] objArr = h4aVar.q;
        int i2 = h4aVar.u;
        for (int i3 = 0; i3 < i2; i3++) {
            lk5 lk5Var2 = (lk5) objArr[i3];
            if (gq4.b0(lk5Var2)) {
                b1d b1dVarN = gq4.N(lk5Var2);
                if (u(b1dVarN, b1dVarL, b1dVar, i)) {
                    lk5Var = lk5Var2;
                    b1dVarL = b1dVarN;
                }
            }
        }
        return lk5Var;
    }

    public static final boolean m(lk5 lk5Var, int i, gt5 gt5Var) {
        b1d b1dVar;
        h4a h4aVar = new h4a(0, new lk5[16]);
        f(lk5Var, h4aVar);
        int i2 = h4aVar.u;
        if (i2 <= 1) {
            lk5 lk5Var2 = (lk5) (i2 == 0 ? null : h4aVar.q[0]);
            if (lk5Var2 != null) {
                return ((Boolean) gt5Var.j(lk5Var2)).booleanValue();
            }
        } else {
            if (i == 7) {
                i = 4;
            }
            if (i == 4 || i == 6) {
                b1d b1dVarN = gq4.N(lk5Var);
                float f = b1dVarN.a;
                float f2 = b1dVarN.b;
                b1dVar = new b1d(f, f2, f, f2);
            } else {
                if (i != 3 && i != 5) {
                    ds.r("This function should only be used for 2-D focus search");
                    return false;
                }
                b1d b1dVarN2 = gq4.N(lk5Var);
                float f3 = b1dVarN2.c;
                float f4 = b1dVarN2.d;
                b1dVar = new b1d(f3, f4, f3, f4);
            }
            lk5 lk5VarL = l(h4aVar, b1dVar, i);
            if (lk5VarL != null) {
                return ((Boolean) gt5Var.j(lk5VarL)).booleanValue();
            }
        }
        return false;
    }

    public static final boolean n(int i, sm4 sm4Var, lk5 lk5Var, b1d b1dVar) {
        if (H(i, sm4Var, lk5Var, b1dVar)) {
            return true;
        }
        Boolean bool = (Boolean) rpe.d0(lk5Var, i, new rz1((byte) 3, i, (Object) ((uj5) ((gt) rn3.T(lk5Var)).getFocusOwner()).g(), (Object) lk5Var, (Object) b1dVar, (Object) sm4Var));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final b9e o(View view) {
        return d9e.T(kzi.z, view.getParent());
    }

    public static final int p(long j) {
        return ((int) (j >> 45)) & 32767;
    }

    public static f4b q() {
        return d9k.a;
    }

    public static final int r(long j) {
        return ((int) (j >> 15)) & 32767;
    }

    public static final jw6 s() {
        jw6 jw6Var = a;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("AutoMirrored.Rounded.TrendingUp", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVarJ = b3.j(16.85f, 6.85f, 1.44f, 1.44f);
        q6bVarJ.i(-4.88f, 4.88f);
        q6bVarJ.i(-3.29f, -3.29f);
        q6bVarJ.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        q6bVarJ.i(-6.0f, 6.01f);
        q6bVarJ.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        q6bVarJ.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        q6bVarJ.h(9.41f, 12.0f);
        q6bVarJ.i(3.29f, 3.29f);
        q6bVarJ.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        q6bVarJ.i(5.59f, -5.58f);
        q6bVarJ.i(1.44f, 1.44f);
        q6bVarJ.e(0.31f, 0.31f, 0.85f, 0.09f, 0.85f, -0.35f);
        q6bVarJ.n(6.5f);
        q6bVarJ.e(0.01f, -0.28f, -0.21f, -0.5f, -0.49f, -0.5f);
        q6bVarJ.g(-4.29f);
        q6bVarJ.e(-0.45f, 0.0f, -0.67f, 0.54f, -0.36f, 0.85f);
        q6bVarJ.c();
        iw6.a(iw6Var, q6bVarJ.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        a = jw6VarB;
        return jw6VarB;
    }

    public static final jw6 t() {
        jw6 jw6Var = b;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Outlined.Visibility", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVarI = tb2.i(12.0f, 6.0f);
        q6bVarI.e(3.79f, 0.0f, 7.17f, 2.13f, 8.82f, 5.5f);
        q6bVarI.d(19.17f, 14.87f, 15.79f, 17.0f, 12.0f, 17.0f);
        q6bVarI.m(-7.17f, -2.13f, -8.82f, -5.5f);
        q6bVarI.d(4.83f, 8.13f, 8.21f, 6.0f, 12.0f, 6.0f);
        q6bVarI.k(0.0f, -2.0f);
        q6bVarI.d(7.0f, 4.0f, 2.73f, 7.11f, 1.0f, 11.5f);
        q6bVarI.d(2.73f, 15.89f, 7.0f, 19.0f, 12.0f, 19.0f);
        q6bVarI.m(9.27f, -3.11f, 11.0f, -7.5f);
        q6bVarI.d(21.27f, 7.11f, 17.0f, 4.0f, 12.0f, 4.0f);
        q6bVarI.c();
        q6bVarI.j(12.0f, 9.0f);
        q6bVarI.e(1.38f, 0.0f, 2.5f, 1.12f, 2.5f, 2.5f);
        q6bVarI.l(13.38f, 14.0f, 12.0f, 14.0f);
        q6bVarI.m(-2.5f, -1.12f, -2.5f, -2.5f);
        q6bVarI.l(10.62f, 9.0f, 12.0f, 9.0f);
        q6bVarI.k(0.0f, -2.0f);
        q6bVarI.e(-2.48f, 0.0f, -4.5f, 2.02f, -4.5f, 4.5f);
        q6bVarI.l(9.52f, 16.0f, 12.0f, 16.0f);
        q6bVarI.m(4.5f, -2.02f, 4.5f, -4.5f);
        q6bVarI.l(14.48f, 7.0f, 12.0f, 7.0f);
        q6bVarI.c();
        iw6.a(iw6Var, q6bVarI.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        b = jw6VarB;
        return jw6VarB;
    }

    public static final boolean u(b1d b1dVar, b1d b1dVar2, b1d b1dVar3, int i) {
        if (!v(i, b1dVar, b1dVar3)) {
            return false;
        }
        if (!v(i, b1dVar2, b1dVar3) || a(b1dVar3, b1dVar, b1dVar2, i)) {
            return true;
        }
        return !a(b1dVar3, b1dVar2, b1dVar, i) && w(i, b1dVar3, b1dVar) < w(i, b1dVar3, b1dVar2);
    }

    public static final boolean v(int i, b1d b1dVar, b1d b1dVar2) {
        if (i == 3) {
            float f = b1dVar2.c;
            float f2 = b1dVar2.a;
            float f3 = b1dVar.c;
            return (f > f3 || f2 >= f3) && f2 > b1dVar.a;
        }
        if (i == 4) {
            float f4 = b1dVar2.a;
            float f5 = b1dVar2.c;
            float f6 = b1dVar.a;
            return (f4 < f6 || f5 <= f6) && f5 < b1dVar.c;
        }
        if (i == 5) {
            float f7 = b1dVar2.d;
            float f8 = b1dVar2.b;
            float f9 = b1dVar.d;
            return (f7 > f9 || f8 >= f9) && f8 > b1dVar.b;
        }
        if (i != 6) {
            ds.r("This function should only be used for 2-D focus search");
            return false;
        }
        float f10 = b1dVar2.b;
        float f11 = b1dVar2.d;
        float f12 = b1dVar.b;
        return (f10 < f12 || f11 <= f12) && f11 < b1dVar.d;
    }

    public static final long w(int i, b1d b1dVar, b1d b1dVar2) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        if (i == 3) {
            f = b1dVar.a;
            f2 = b1dVar2.c;
        } else if (i == 4) {
            f = b1dVar2.a;
            f2 = b1dVar.c;
        } else if (i == 5) {
            f = b1dVar.b;
            f2 = b1dVar2.d;
        } else {
            if (i != 6) {
                ds.r("This function should only be used for 2-D focus search");
                return 0L;
            }
            f = b1dVar2.b;
            f2 = b1dVar.d;
        }
        float f6 = f - f2;
        if (f6 < 0.0f) {
            f6 = 0.0f;
        }
        long j = (long) f6;
        if (i == 3 || i == 4) {
            float f7 = b1dVar.b;
            f3 = ((b1dVar.d - f7) / 2.0f) + f7;
            f4 = b1dVar2.b;
            f5 = b1dVar2.d;
        } else {
            if (i != 5 && i != 6) {
                ds.r("This function should only be used for 2-D focus search");
                return 0L;
            }
            float f8 = b1dVar.a;
            f3 = ((b1dVar.c - f8) / 2.0f) + f8;
            f4 = b1dVar2.a;
            f5 = b1dVar2.c;
        }
        long j2 = (long) (f3 - (((f5 - f4) / 2.0f) + f4));
        return (j2 * j2) + (13 * j * j);
    }

    public static boolean x(Context context, int i) {
        if (M(i, context, "com.google.android.gms")) {
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.google.android.gms", 64);
                x46 x46VarA = x46.a(context);
                if (packageInfo != null) {
                    if (!x46.c(packageInfo, false)) {
                        if (x46.c(packageInfo, true)) {
                            if (!m46.a(x46VarA.a)) {
                                Log.w("GoogleSignatureVerifier", "Test-keys aren't accepted on this build.");
                                return false;
                            }
                        }
                    }
                    return true;
                }
            } catch (PackageManager.NameNotFoundException unused) {
                if (Log.isLoggable("UidVerifier", 3)) {
                    Log.d("UidVerifier", "Package manager can't find google play services package, defaulting to false");
                }
            }
        }
        return false;
    }

    public static final void y(String str, Throwable th) {
        Log.e("ComposeInternal", str, th);
    }

    public static long z(long j, ni1 ni1Var) {
        int i = h5h.c;
        long jA = ni1Var.a((int) (j >> 32), false);
        long jA2 = h5h.d(j) ? jA : ni1Var.a((int) (4294967295L & j), false);
        int iMin = Math.min(h5h.g(jA), h5h.g(jA2));
        int iMax = Math.max(h5h.f(jA), h5h.f(jA2));
        return h5h.h(j) ? ual.c(iMax, iMin) : ual.c(iMin, iMax);
    }
}
