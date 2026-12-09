package defpackage;

import android.R;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.content.res.Configuration;
import android.os.Build;
import j$.time.YearMonth;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes2.dex */
public abstract class nsh {
    public static jw6 a;
    public static jw6 b;
    public static jw6 c;
    public static jw6 d;

    public static /* synthetic */ boolean A(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, ibl iblVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(iblVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(iblVar) != obj && atomicReferenceFieldUpdater.get(iblVar) != obj) {
                return false;
            }
        }
        return true;
    }

    public static final msh a(nrd nrdVar, vqd vqdVar, w04 w04Var) {
        byte b2 = 1;
        z93 z93Var = new z93(new qt9(nrdVar, b2));
        return new msh(z93Var, nrdVar, vqdVar, w04Var, new rt9(nrdVar, z93Var, b2));
    }

    /* JADX WARN: Failed to calculate best type for var: r7v19 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v19 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r7v19 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v19 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r7v20 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v20 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r7v23 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v23 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v19 ??, new type: boolean
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    public static final void b(java.lang.String r27, java.lang.String r28, defpackage.sr9 r29, java.lang.Long r30, float r31, float r32, defpackage.uu5 r33, int r34, int r35) {
        /*
            Method dump skipped, instruction units count: 703
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nsh.b(java.lang.String, java.lang.String, sr9, java.lang.Long, float, float, uu5, int, int):void");
    }

    public static final void c(wgi wgiVar, Context context, String str) {
        ActivityInfo activityInfo = wgiVar.a;
        if (activityInfo != null) {
            String string = xcg.y1(str).toString();
            context.getClass();
            string.getClass();
            Intent className = new Intent("android.intent.action.PROCESS_TEXT").setType("text/plain").putExtra("android.intent.extra.PROCESS_TEXT", string).putExtra("android.intent.extra.PROCESS_TEXT_READONLY", true).putExtra("key_language_from", "auto").setClassName(activityInfo.packageName, activityInfo.name);
            className.getClass();
            try {
                context.startActivity(className);
            } catch (ActivityNotFoundException unused) {
                bki.f = false;
                bki.e = null;
            }
        }
    }

    public static int d(Context context, wv0 wv0Var, i4 i4Var, boolean z) {
        long j;
        context.getClass();
        wv0Var.getClass();
        i4Var.getClass();
        f4 f4VarK = dtk.k(i4Var, z);
        if (f4VarK != null) {
            j = f4VarK.a;
        } else {
            if (i4Var == i4.v && Build.VERSION.SDK_INT >= 31) {
                return context.getColor(z ? R.color.system_accent1_200 : R.color.system_accent1_600);
            }
            j = xw0.a(wv0Var).e;
        }
        return (int) j;
    }

    public static final dgk e(cgk cgkVar, long j) {
        cgkVar.getClass();
        long j2 = j / 12;
        if ((j ^ 12) < 0 && j2 * 12 != j) {
            j2--;
        }
        ca8 ca8Var = ea8.Companion;
        ca8Var.getClass();
        ea8 ea8Var = ea8.t;
        int year = ea8Var.q.getYear();
        ca8Var.getClass();
        ea8 ea8Var2 = ea8.u;
        if (j2 <= ea8Var2.q.getYear() && year <= j2) {
            long j3 = j % 12;
            return new dgk((int) j2, ((int) (j3 + (12 & (((j3 ^ 12) & ((-j3) | j3)) >> 63)))) + 1);
        }
        ca8Var.getClass();
        int year2 = ea8Var.q.getYear();
        ca8Var.getClass();
        throw new IllegalArgumentException(("Year " + j2 + " is out of range: " + year2 + ".." + ea8Var2.q.getYear()).toString());
    }

    public static final float f(long j, dsa dsaVar) {
        dsaVar.getClass();
        int iOrdinal = dsaVar.ordinal();
        if (iOrdinal == 0) {
            return rma.g(j);
        }
        if (iOrdinal == 1) {
            return rma.f(j);
        }
        qp3.c();
        return 0.0f;
    }

    public static final epi g(m9 m9Var) {
        s6 s6Var = m9Var.a;
        if (s6Var.v) {
            return epi.v;
        }
        if (m9Var.c == s6Var.q.size()) {
            return epi.u;
        }
        return m9Var.b == 0 ? epi.q : epi.t;
    }

    public static final long h(dgk dgkVar) {
        YearMonth yearMonth = dgkVar.q;
        return (((long) yearMonth.getYear()) * 12) + ((long) (yearMonth.getMonthValue() - 1));
    }

    public static final jw6 i() {
        jw6 jw6Var = c;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("AutoMirrored.Filled.ViewList", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVar = new q6b();
        q6bVar.j(3.0f, 14.0f);
        q6bVar.g(4.0f);
        q6bVar.o(-4.0f);
        q6bVar.f(3.0f);
        q6bVar.n(14.0f);
        q6bVar.c();
        q6bVar.j(3.0f, 19.0f);
        q6bVar.g(4.0f);
        q6bVar.o(-4.0f);
        q6bVar.f(3.0f);
        q6bVar.n(19.0f);
        q6bVar.c();
        q6bVar.j(3.0f, 9.0f);
        q6bVar.g(4.0f);
        q6bVar.n(5.0f);
        q6bVar.f(3.0f);
        q6bVar.n(9.0f);
        q6bVar.c();
        q6bVar.j(8.0f, 14.0f);
        q6bVar.g(13.0f);
        q6bVar.o(-4.0f);
        q6bVar.f(8.0f);
        q6bVar.n(14.0f);
        q6bVar.c();
        cg5.B(q6bVar, 8.0f, 19.0f, 13.0f, -4.0f);
        q6bVar.f(8.0f);
        q6bVar.n(19.0f);
        q6bVar.c();
        q6bVar.j(8.0f, 5.0f);
        q6bVar.o(4.0f);
        q6bVar.g(13.0f);
        q6bVar.n(5.0f);
        q6bVar.f(8.0f);
        q6bVar.c();
        iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        c = jw6VarB;
        return jw6VarB;
    }

    public static final jw6 j() {
        jw6 jw6Var = d;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Outlined.VisibilityOff", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVarI = tb2.i(12.0f, 6.0f);
        q6bVarI.e(3.79f, 0.0f, 7.17f, 2.13f, 8.82f, 5.5f);
        q6bVarI.e(-0.59f, 1.22f, -1.42f, 2.27f, -2.41f, 3.12f);
        q6bVarI.i(1.41f, 1.41f);
        q6bVarI.e(1.39f, -1.23f, 2.49f, -2.77f, 3.18f, -4.53f);
        q6bVarI.d(21.27f, 7.11f, 17.0f, 4.0f, 12.0f, 4.0f);
        q6bVarI.e(-1.27f, 0.0f, -2.49f, 0.2f, -3.64f, 0.57f);
        q6bVarI.i(1.65f, 1.65f);
        q6bVarI.d(10.66f, 6.09f, 11.32f, 6.0f, 12.0f, 6.0f);
        lra.y(q6bVarI, 10.93f, 7.14f, 13.0f, 9.21f);
        q6bVarI.e(0.57f, 0.25f, 1.03f, 0.71f, 1.28f, 1.28f);
        q6bVarI.i(2.07f, 2.07f);
        q6bVarI.e(0.08f, -0.34f, 0.14f, -0.7f, 0.14f, -1.07f);
        q6bVarI.d(16.5f, 9.01f, 14.48f, 7.0f, 12.0f, 7.0f);
        q6bVarI.e(-0.37f, 0.0f, -0.72f, 0.05f, -1.07f, 0.14f);
        q6bVarI.c();
        q6bVarI.j(2.01f, 3.87f);
        q6bVarI.i(2.68f, 2.68f);
        q6bVarI.d(3.06f, 7.83f, 1.77f, 9.53f, 1.0f, 11.5f);
        q6bVarI.d(2.73f, 15.89f, 7.0f, 19.0f, 12.0f, 19.0f);
        q6bVarI.e(1.52f, 0.0f, 2.98f, -0.29f, 4.32f, -0.82f);
        q6bVarI.i(3.42f, 3.42f);
        q6bVarI.i(1.41f, -1.41f);
        cg5.x(q6bVarI, 3.42f, 2.45f, 2.01f, 3.87f);
        q6bVarI.j(9.51f, 11.37f);
        q6bVarI.i(2.61f, 2.61f);
        q6bVarI.e(-0.04f, 0.01f, -0.08f, 0.02f, -0.12f, 0.02f);
        q6bVarI.e(-1.38f, 0.0f, -2.5f, -1.12f, -2.5f, -2.5f);
        q6bVarI.e(0.0f, -0.05f, 0.01f, -0.08f, 0.01f, -0.13f);
        q6bVarI.c();
        q6bVarI.j(6.11f, 7.97f);
        q6bVarI.i(1.75f, 1.75f);
        q6bVarI.e(-0.23f, 0.55f, -0.36f, 1.15f, -0.36f, 1.78f);
        q6bVarI.e(0.0f, 2.48f, 2.02f, 4.5f, 4.5f, 4.5f);
        q6bVarI.e(0.63f, 0.0f, 1.23f, -0.13f, 1.77f, -0.36f);
        q6bVarI.i(0.98f, 0.98f);
        q6bVarI.e(-0.88f, 0.24f, -1.8f, 0.38f, -2.75f, 0.38f);
        q6bVarI.e(-3.79f, 0.0f, -7.17f, -2.13f, -8.82f, -5.5f);
        q6bVarI.e(0.7f, -1.43f, 1.72f, -2.61f, 2.93f, -3.53f);
        q6bVarI.c();
        iw6.a(iw6Var, q6bVarI.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        d = jw6VarB;
        return jw6VarB;
    }

    public static int k(Object obj) {
        return ((to5) obj).c;
    }

    public static final dgk l(ea8 ea8Var) {
        ea8Var.getClass();
        return new dgk(ea8Var.q.getYear(), ea8Var.c());
    }

    public static final boolean m(wv0 wv0Var) {
        wv0Var.getClass();
        int iOrdinal = wv0Var.ordinal();
        if (iOrdinal == 0) {
            return false;
        }
        if (iOrdinal == 1) {
            return true;
        }
        if (iOrdinal == 2 || iOrdinal == 3) {
            return false;
        }
        qp3.c();
        return false;
    }

    public static final void n(kad kadVar, String str) {
        kadVar.getClass();
        kadVar.c("Idempotency-Key", str);
    }

    public static boolean o(Object obj) {
        return ((to5) obj).d;
    }

    public static final String p(m9 m9Var) {
        Integer num = m9Var.h;
        String str = m9Var.f;
        if (str == null || xcg.X0(str)) {
            str = null;
        }
        switch (m9Var.a.ordinal()) {
            case 0:
            case 1:
            case 3:
            case 12:
            case 14:
            case 17:
                return str;
            case 2:
            case 11:
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
            case 15:
                Integer num2 = m9Var.g;
                if (num2 != null && num != null) {
                    if (str != null) {
                        return lra.p(str, " ", lt4.x(num2.intValue(), num.intValue()));
                    }
                    return null;
                }
                return str;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 16:
                return null;
            default:
                qp3.c();
                return null;
        }
    }

    public static kwi q(int i) {
        int i2 = 1;
        if (i <= 0) {
            return new kwi(4, 1);
        }
        while (true) {
            Iterator it = kwi.c.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue() * i2;
                double d2 = ((double) i) / ((double) iIntValue);
                if (((int) Math.ceil(d2)) <= 6) {
                    return new kwi(Math.max(((int) Math.ceil(d2)) * iIntValue, iIntValue), iIntValue);
                }
            }
            i2 *= 10;
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x009f  */
    public static final wgi r(String str, Long l, uu5 uu5Var, int i) {
        boolean z;
        Object next;
        ActivityInfo activityInfo;
        Object acdVar;
        Context context = (Context) uu5Var.k(st.b);
        Object obj = (Configuration) uu5Var.k(st.a);
        yr2 yr2Var = (yr2) uu5Var.k(op2.d);
        boolean zG = ((((i & 14) ^ 6) > 4 && uu5Var.g(str)) || (i & 6) == 4) | ((((i & 112) ^ 48) > 32 && uu5Var.g(l)) || (i & 48) == 32) | uu5Var.g(yr2Var) | uu5Var.g(obj);
        Object objT = uu5Var.T();
        if (zG || objT == a13.a) {
            objT = null;
            if (str == null || xcg.X0(str)) {
                z = false;
            } else {
                try {
                    acdVar = Locale.forLanguageTag(str).getLanguage();
                } catch (Throwable th) {
                    acdVar = new acd(th);
                }
                if (acdVar instanceof acd) {
                    acdVar = null;
                }
                String str2 = (String) acdVar;
                if (str2 == null) {
                    z = false;
                } else {
                    if (xcg.X0(str2)) {
                        str2 = null;
                    }
                    if (str2 != null) {
                        Locale localeB = k70.c().b(0);
                        if (localeB == null) {
                            localeB = Locale.getDefault();
                        }
                        String language = localeB.getLanguage();
                        language.getClass();
                        z = !str2.equalsIgnoreCase(language);
                    } else {
                        z = false;
                    }
                }
            }
            if (z) {
                if (yr2Var == null || l == null || !((xq2) yr2Var.a.b().t).d0()) {
                    yr2Var = null;
                }
                context.getClass();
                if (bki.f) {
                    activityInfo = bki.e;
                } else {
                    Intent type = new Intent("android.intent.action.PROCESS_TEXT").setType("text/plain");
                    type.getClass();
                    List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(type, 0);
                    listQueryIntentActivities.getClass();
                    Iterator<T> it = listQueryIntentActivities.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!e77.i(((ResolveInfo) next).activityInfo.packageName, "com.google.android.apps.translate"));
                    ResolveInfo resolveInfo = (ResolveInfo) next;
                    activityInfo = resolveInfo != null ? resolveInfo.activityInfo : null;
                    bki.e = activityInfo;
                    bki.f = true;
                }
                if (yr2Var != null || activityInfo != null) {
                    objT = new wgi(activityInfo, yr2Var);
                }
            }
            uu5Var.t0(objT);
        }
        return (wgi) objT;
    }

    public static final long s(long j, dsa dsaVar) {
        dsaVar.getClass();
        int iOrdinal = dsaVar.ordinal();
        if (iOrdinal == 0) {
            return xg7.I(rma.f(j), -rma.g(j));
        }
        if (iOrdinal == 1) {
            return xg7.I(-rma.f(j), rma.g(j));
        }
        qp3.c();
        return 0L;
    }

    public static final qti t(rti rtiVar) {
        rtiVar.getClass();
        long j = rtiVar.a;
        long j2 = rtiVar.b;
        String str = rtiVar.c;
        boolean z = rtiVar.d;
        boolean z2 = rtiVar.e;
        Integer num = rtiVar.f;
        int i = rtiVar.g;
        int i2 = rtiVar.h;
        String str2 = rtiVar.j;
        String str3 = rtiVar.l;
        long j3 = rtiVar.m;
        String str4 = rtiVar.n;
        Integer num2 = rtiVar.o;
        String str5 = rtiVar.x;
        Integer num3 = rtiVar.p;
        Long l = rtiVar.q;
        String str6 = rtiVar.r;
        Integer num4 = rtiVar.s;
        Integer num5 = rtiVar.t;
        String str7 = rtiVar.u;
        String str8 = rtiVar.v;
        String str9 = rtiVar.w;
        String str10 = rtiVar.y;
        return new qti(j, j2, str, z, z2, num, i, i2, str2, str3, j3, str4, num2, str5, num3, l, str6, num4, num5, str7, str8, str9, null, str10 != null ? new euh(rtiVar.z, rtiVar.A, str10) : null);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001b  */
    /* JADX WARN: Code duplicated, block: B:14:0x0023  */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0024, code lost:
    
        if (r3 == null) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final defpackage.uoe u(defpackage.nzh r18) {
        /*
            r0 = r18
            r0.getClass()
            oei r1 = r0.p
            r2 = 0
            if (r1 == 0) goto L26
            rei r3 = r1.h
            if (r3 == 0) goto L1b
            java.lang.String r3 = r3.a
            if (r3 == 0) goto L1b
            boolean r4 = defpackage.xcg.X0(r3)
            if (r4 == 0) goto L19
            r3 = r2
        L19:
            if (r3 != 0) goto L27
        L1b:
            java.lang.String r3 = r1.a
            boolean r4 = defpackage.xcg.X0(r3)
            if (r4 == 0) goto L24
            r3 = r2
        L24:
            if (r3 != 0) goto L27
        L26:
            return r2
        L27:
            r7 = r3
            xzh r3 = r0.o
            int r3 = r3.a
            java.lang.String r5 = java.lang.String.valueOf(r3)
            java.lang.String r6 = r0.a
            java.lang.String r8 = r1.b()
            java.lang.String r9 = r1.a()
            java.lang.String r1 = r0.b
            if (r1 == 0) goto L46
            boolean r3 = defpackage.xcg.X0(r1)
            if (r3 != 0) goto L46
            r10 = r1
            goto L47
        L46:
            r10 = r2
        L47:
            java.lang.Integer r1 = r0.l
            if (r1 == 0) goto L51
            int r1 = r1.intValue()
        L4f:
            r11 = r1
            goto L53
        L51:
            r1 = 0
            goto L4f
        L53:
            java.util.List r14 = r0.a()
            java.lang.String r0 = r0.k
            uoe r4 = new uoe
            r12 = 1
            r13 = 1
            r15 = 0
            r17 = 1024(0x400, float:1.435E-42)
            r16 = r0
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nsh.u(nzh):uoe");
    }

    public static final void v(String str, StringBuilder sb) {
        if (sb.length() > 0) {
            sb.append('+');
        }
        sb.append(str);
    }

    public static final nnk w(rnk rnkVar, byte[] bArr) {
        if (rnkVar.b0() > 0) {
            ds.r("Did not write as much data as expected.");
            return null;
        }
        if (rnkVar.b0() >= 0) {
            return new nnk(bArr);
        }
        ds.r("Wrote more data than expected.");
        return null;
    }

    public static void x(int i, ih1 ih1Var, y9e y9eVar, int i2) {
        int i3 = wwk.a;
        y9eVar.F(wwk.b(i, 29, ih1Var, null, w6l.t), i2);
    }

    public static void y(int i, Object obj) {
        if (obj != null) {
            return;
        }
        vbd.s(bjb.C(i, "at index "));
    }

    public static void z(h78 h78Var) {
        h78Var.a(new m70((Object) h78Var, (byte) 26), x74.q);
    }
}
