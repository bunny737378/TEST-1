package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.os.Build;
import android.util.Base64;
import android.util.Xml;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import com.cinopsys.movieshows.R;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class dr4 {
    public static jw6 a;
    public static jw6 b;
    public static jw6 c;
    public static jw6 d;

    public static final ArrayList A(List list) {
        ArrayList arrayListW = tb2.w(list);
        for (Object obj : list) {
            if (L((String) obj)) {
                arrayListW.add(obj);
            }
        }
        ArrayList arrayList = new ArrayList(rl2.t0(arrayListW, 10));
        int size = arrayListW.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayListW.get(i);
            i++;
            arrayList.add(Q((String) obj2));
        }
        return arrayList;
    }

    public static final List B(ArrayList arrayList, ArrayList arrayList2, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2) {
        ArrayList arrayList3 = new ArrayList(rl2.t0(arrayList, 10));
        int size = arrayList.size();
        byte b2 = 0;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            arrayList3.add(new s45((rvb) obj));
        }
        ArrayList arrayList4 = new ArrayList(rl2.t0(arrayList2, 10));
        int size2 = arrayList2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            arrayList4.add(new r45((w35) obj2));
        }
        return ql2.n1(ql2.f1(arrayList3, arrayList4), new u45(new me(linkedHashMap, (byte) 1), linkedHashMap2, b2));
    }

    public static final euh C(re7... re7VarArr) {
        euh euhVar;
        ue7 ue7Var;
        String str;
        int length = re7VarArr.length;
        int i = 0;
        while (true) {
            euhVar = null;
            if (i < length) {
                re7 re7Var = re7VarArr[i];
                if (re7Var != null && (ue7Var = re7Var.a) != null && (str = ue7Var.a) != null) {
                    if (xcg.X0(str)) {
                        str = null;
                    }
                    if (str != null) {
                        euhVar = new euh(ue7Var.b, ue7Var.c, str);
                    }
                }
                if (euhVar != null) {
                    break;
                }
                i++;
            } else {
                break;
            }
        }
        return euhVar;
    }

    public static final boolean D(List list, List list2, List list3) {
        list.getClass();
        if (!list3.isEmpty()) {
            Iterator it = list3.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (!list.isEmpty()) {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        if (edg.x0((String) it2.next(), str, true)) {
                            return false;
                        }
                    }
                }
            }
        }
        if (!list2.isEmpty()) {
            if (list2.isEmpty()) {
                return false;
            }
            Iterator it3 = list2.iterator();
            while (it3.hasNext()) {
                String str2 = (String) it3.next();
                if (!list.isEmpty()) {
                    Iterator it4 = list.iterator();
                    while (it4.hasNext()) {
                        if (edg.x0((String) it4.next(), str2, true)) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public static gjk E(Context context) {
        ual.p(context);
        return new gjk(context, new ejk());
    }

    public static final View F(rr9 rr9Var) {
        hzi hziVar = rn3.S(rr9Var.q).H;
        View interopView = hziVar != null ? hziVar.getInteropView() : null;
        if (interopView != null) {
            return interopView;
        }
        ds.r("Could not fetch interop view");
        return null;
    }

    public static final cy4 G(zr4 zr4Var, String str, uu5 uu5Var) {
        String strL;
        String strL2;
        String strL3;
        zk4 zk4Var = sl8.a;
        long j = ((pl8) uu5Var.k(zk4Var)).a.w;
        long j2 = ((pl8) uu5Var.k(zk4Var)).a.j;
        long j3 = ((pl8) uu5Var.k(zk4Var)).a.s;
        if (zr4Var.equals(ey4.f)) {
            uu5Var.i0(1644095345);
            jw6 jw6VarB = z6e.e;
            if (jw6VarB == null) {
                iw6 iw6Var = new iw6("Rounded.SignalWifiOff", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                h1g h1gVar = new h1g(-72057594037927936L);
                q6b q6bVarI = tb2.i(23.64f, 7.0f);
                q6bVarI.e(-0.45f, -0.34f, -4.93f, -4.0f, -11.64f, -4.0f);
                q6bVarI.e(-1.32f, 0.0f, -2.55f, 0.14f, -3.69f, 0.38f);
                cg5.x(q6bVarI, 18.43f, 13.5f, 23.64f, 7.0f);
                q6bVarI.j(4.12f, 2.01f);
                q6bVarI.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
                q6bVarI.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
                q6bVarI.i(1.35f, 1.35f);
                q6bVarI.d(1.91f, 5.76f, 0.59f, 6.82f, 0.36f, 7.0f);
                q6bVarI.i(10.08f, 12.56f);
                q6bVarI.e(0.8f, 1.0f, 2.32f, 1.0f, 3.12f, 0.0f);
                q6bVarI.i(2.35f, -2.93f);
                q6bVarI.i(2.61f, 2.61f);
                q6bVarI.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
                q6bVarI.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
                q6bVarI.h(4.12f, 2.01f);
                q6bVarI.c();
                iw6.a(iw6Var, q6bVarI.a, 0, h1gVar);
                jw6VarB = iw6Var.b();
                z6e.e = jw6VarB;
            }
            cy4 cy4Var = new cy4(jw6VarB, j, ual.d0(R.string.error_no_connection, uu5Var), str == null ? "" : str, ual.d0(R.string.error_no_connection_suggestion, uu5Var), ual.d0(R.string.retry, uu5Var), false, "Go Back");
            uu5Var.r(false);
            return cy4Var;
        }
        if (zr4Var.equals(hy4.f)) {
            uu5Var.i0(1644112935);
            jw6 jw6VarB2 = z6e.h;
            if (jw6VarB2 == null) {
                iw6 iw6Var2 = new iw6("Rounded.TimerOff", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                h1g h1gVar2 = new h1g(-72057594037927936L);
                ArrayList arrayList = new ArrayList(32);
                arrayList.add(new x6b(10.0f, 3.0f));
                arrayList.add(new d7b(4.0f));
                arrayList.add(new c7b(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f));
                arrayList.add(new c7b(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f));
                arrayList.add(new d7b(-4.0f));
                arrayList.add(new u6b(9.45f, 1.0f, 9.0f, 1.45f, 9.0f, 2.0f));
                arrayList.add(new u6b(9.0f, 2.55f, 9.45f, 3.0f, 10.0f, 3.0f));
                arrayList.add(t6b.c);
                iw6.a(iw6Var2, arrayList, 0, h1gVar2);
                h1g h1gVar3 = new h1g(-72057594037927936L);
                q6b q6bVarI2 = tb2.i(12.0f, 8.0f);
                q6bVarI2.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
                q6bVarI2.o(1.17f);
                q6bVarI2.i(6.98f, 6.98f);
                q6bVarI2.d(20.63f, 15.91f, 21.0f, 14.5f, 21.0f, 13.0f);
                q6bVarI2.e(0.0f, -2.12f, -0.74f, -4.07f, -1.97f, -5.61f);
                q6bVarI2.i(0.75f, -0.75f);
                q6bVarI2.e(0.38f, -0.38f, 0.39f, -1.01f, 0.0f, -1.4f);
                q6bVarI2.e(0.0f, 0.0f, -0.01f, -0.01f, -0.01f, -0.01f);
                q6bVarI2.e(-0.39f, -0.39f, -1.01f, -0.38f, -1.4f, 0.0f);
                q6bVarI2.i(-0.75f, 0.75f);
                q6bVarI2.d(16.07f, 4.74f, 14.12f, 4.0f, 12.0f, 4.0f);
                q6bVarI2.e(-1.48f, 0.0f, -2.89f, 0.38f, -4.13f, 1.04f);
                q6bVarI2.i(3.36f, 3.36f);
                q6bVarI2.d(11.41f, 8.16f, 11.68f, 8.0f, 12.0f, 8.0f);
                q6bVarI2.c();
                iw6.a(iw6Var2, q6bVarI2.a, 0, h1gVar3);
                h1g h1gVar4 = new h1g(-72057594037927936L);
                q6b q6bVarE = cg5.e(2.1f, 3.51f, 2.1f, 3.51f);
                q6bVarE.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
                q6bVarE.i(2.72f, 2.72f);
                q6bVarE.d(3.73f, 9.09f, 3.05f, 10.86f, 3.0f, 12.76f);
                q6bVarE.d(2.87f, 17.84f, 6.94f, 22.0f, 12.0f, 22.0f);
                q6bVarE.e(2.02f, 0.0f, 3.88f, -0.67f, 5.38f, -1.79f);
                q6bVarE.i(1.69f, 1.69f);
                q6bVarE.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
                q6bVarE.i(0.0f, 0.0f);
                q6bVarE.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
                q6bVarE.h(3.51f, 3.51f);
                q6bVarE.d(3.12f, 3.12f, 2.49f, 3.12f, 2.1f, 3.51f);
                q6bVarE.c();
                iw6.a(iw6Var2, q6bVarE.a, 0, h1gVar4);
                jw6VarB2 = iw6Var2.b();
                z6e.h = jw6VarB2;
            }
            jw6 jw6Var = jw6VarB2;
            String strD0 = ual.d0(R.string.error_taking_too_long, uu5Var);
            if (str == null) {
                strL3 = cg5.l(uu5Var, 1644119251, R.string.error_timeout_desc, uu5Var, false);
            } else {
                uu5Var.i0(1644118724);
                uu5Var.r(false);
                strL3 = str;
            }
            cy4 cy4Var2 = new cy4(jw6Var, j2, strD0, strL3, ual.d0(R.string.error_timeout_suggestion, uu5Var), ual.d0(R.string.try_again, uu5Var), true, "Go Back");
            uu5Var.r(false);
            return cy4Var2;
        }
        if (zr4Var.equals(fy4.f)) {
            uu5Var.i0(1644128322);
            jw6 jw6VarB3 = aab.e;
            if (jw6VarB3 == null) {
                iw6 iw6Var3 = new iw6("Rounded.SearchOff", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                h1g h1gVar5 = new h1g(-72057594037927936L);
                q6b q6bVar = new q6b();
                q6bVar.j(15.5f, 14.0f);
                q6bVar.g(-0.79f);
                q6bVar.i(-0.28f, -0.27f);
                q6bVar.e(1.2f, -1.4f, 1.82f, -3.31f, 1.48f, -5.34f);
                q6bVar.e(-0.47f, -2.78f, -2.79f, -4.99f, -5.58f, -5.34f);
                q6bVar.d(6.54f, 2.58f, 3.3f, 5.38f, 3.03f, 9.0f);
                q6bVar.g(2.02f);
                q6bVar.e(0.24f, -2.12f, 1.92f, -3.8f, 4.06f, -3.98f);
                q6bVar.d(11.65f, 4.8f, 14.0f, 6.95f, 14.0f, 9.5f);
                q6bVar.e(0.0f, 2.49f, -2.01f, 4.5f, -4.5f, 4.5f);
                q6bVar.e(-0.17f, 0.0f, -0.33f, -0.03f, -0.5f, -0.05f);
                q6bVar.i(0.0f, 2.02f);
                q6bVar.e(0.0f, 0.0f, 0.0f, 0.0f, 0.01f, 0.01f);
                q6bVar.e(1.8f, 0.13f, 3.47f, -0.47f, 4.72f, -1.55f);
                q6bVar.h(14.0f, 14.71f);
                q6bVar.o(0.79f);
                q6bVar.i(4.25f, 4.25f);
                q6bVar.e(0.41f, 0.41f, 1.08f, 0.41f, 1.49f, 0.0f);
                q6bVar.i(0.0f, 0.0f);
                q6bVar.e(0.41f, -0.41f, 0.41f, -1.08f, 0.0f, -1.49f);
                q6bVar.h(15.5f, 14.0f);
                q6bVar.c();
                iw6.a(iw6Var3, q6bVar.a, 0, h1gVar5);
                h1g h1gVar6 = new h1g(-72057594037927936L);
                q6b q6bVarE2 = cg5.e(6.12f, 11.17f, 4.0f, 13.29f);
                q6bVarE2.i(-2.12f, -2.12f);
                q6bVarE2.e(-0.2f, -0.2f, -0.51f, -0.2f, -0.71f, 0.0f);
                q6bVarE2.i(0.0f, 0.0f);
                q6bVarE2.e(-0.2f, 0.2f, -0.2f, 0.51f, 0.0f, 0.71f);
                q6bVarE2.h(3.29f, 14.0f);
                q6bVarE2.i(-2.12f, 2.12f);
                q6bVarE2.e(-0.2f, 0.2f, -0.2f, 0.51f, 0.0f, 0.71f);
                q6bVarE2.i(0.0f, 0.0f);
                q6bVarE2.e(0.2f, 0.2f, 0.51f, 0.2f, 0.71f, 0.0f);
                q6bVarE2.h(4.0f, 14.71f);
                q6bVarE2.i(2.12f, 2.12f);
                q6bVarE2.e(0.2f, 0.2f, 0.51f, 0.2f, 0.71f, 0.0f);
                q6bVarE2.i(0.0f, 0.0f);
                q6bVarE2.e(0.2f, -0.2f, 0.2f, -0.51f, 0.0f, -0.71f);
                q6bVarE2.h(4.71f, 14.0f);
                q6bVarE2.i(2.12f, -2.12f);
                q6bVarE2.e(0.2f, -0.2f, 0.2f, -0.51f, 0.0f, -0.71f);
                q6bVarE2.i(0.0f, 0.0f);
                q6bVarE2.d(6.63f, 10.98f, 6.32f, 10.98f, 6.12f, 11.17f);
                q6bVarE2.c();
                iw6.a(iw6Var3, q6bVarE2.a, 0, h1gVar6);
                jw6VarB3 = iw6Var3.b();
                aab.e = jw6VarB3;
            }
            cy4 cy4Var3 = new cy4(jw6VarB3, j3, ual.d0(R.string.error_not_found, uu5Var), str == null ? "" : str, ual.d0(R.string.error_not_found_suggestion, uu5Var), ual.d0(R.string.try_again, uu5Var), true, "Go Back");
            uu5Var.r(false);
            return cy4Var3;
        }
        if (!zr4Var.equals(gy4.f)) {
            if (!zr4Var.equals(dy4.f)) {
                throw q8k.g(1644095817, uu5Var, false);
            }
            uu5Var.i0(1644160167);
            jw6 jw6VarB4 = dq4.a;
            if (jw6VarB4 == null) {
                iw6 iw6Var4 = new iw6("Rounded.ErrorOutline", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                h1g h1gVar7 = new h1g(-72057594037927936L);
                q6b q6bVarI3 = tb2.i(12.0f, 7.0f);
                q6bVarI3.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
                q6bVarI3.o(4.0f);
                q6bVarI3.e(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
                q6bVarI3.m(-1.0f, -0.45f, -1.0f, -1.0f);
                q6bVarI3.h(11.0f, 8.0f);
                q6bVarI3.e(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
                q6bVarI3.c();
                q6bVarI3.j(11.99f, 2.0f);
                q6bVarI3.d(6.47f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
                q6bVarI3.m(4.47f, 10.0f, 9.99f, 10.0f);
                q6bVarI3.d(17.52f, 22.0f, 22.0f, 17.52f, 22.0f, 12.0f);
                q6bVarI3.l(17.52f, 2.0f, 11.99f, 2.0f);
                q6bVarI3.c();
                q6bVarI3.j(12.0f, 20.0f);
                q6bVarI3.e(-4.42f, 0.0f, -8.0f, -3.58f, -8.0f, -8.0f);
                q6bVarI3.m(3.58f, -8.0f, 8.0f, -8.0f);
                q6bVarI3.m(8.0f, 3.58f, 8.0f, 8.0f);
                q6bVarI3.m(-3.58f, 8.0f, -8.0f, 8.0f);
                q6bVarI3.c();
                q6bVarI3.j(13.0f, 17.0f);
                q6bVarI3.g(-2.0f);
                q6bVarI3.o(-2.0f);
                q6bVarI3.g(2.0f);
                q6bVarI3.o(2.0f);
                q6bVarI3.c();
                iw6.a(iw6Var4, q6bVarI3.a, 0, h1gVar7);
                jw6VarB4 = iw6Var4.b();
                dq4.a = jw6VarB4;
            }
            jw6 jw6Var2 = jw6VarB4;
            String strD1 = ual.d0(R.string.error_generic, uu5Var);
            if (str == null) {
                strL = cg5.l(uu5Var, 1644166483, R.string.error_generic_desc, uu5Var, false);
            } else {
                uu5Var.i0(1644165956);
                uu5Var.r(false);
                strL = str;
            }
            cy4 cy4Var4 = new cy4(jw6Var2, j3, strD1, strL, ual.d0(R.string.error_generic_suggestion, uu5Var), ual.d0(R.string.try_again, uu5Var), true, "Go Back");
            uu5Var.r(false);
            return cy4Var4;
        }
        uu5Var.i0(1644145398);
        jw6 jw6VarB5 = hz1.a;
        if (jw6VarB5 == null) {
            iw6 iw6Var5 = new iw6("Rounded.CloudOff", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
            h1g h1gVar8 = new h1g(-72057594037927936L);
            q6b q6bVarI4 = tb2.i(24.0f, 15.0f);
            q6bVarI4.e(0.0f, -2.64f, -2.05f, -4.78f, -4.65f, -4.96f);
            q6bVarI4.d(18.67f, 6.59f, 15.64f, 4.0f, 12.0f, 4.0f);
            q6bVarI4.e(-1.33f, 0.0f, -2.57f, 0.36f, -3.65f, 0.97f);
            q6bVarI4.i(1.49f, 1.49f);
            q6bVarI4.d(10.51f, 6.17f, 11.23f, 6.0f, 12.0f, 6.0f);
            q6bVarI4.e(3.04f, 0.0f, 5.5f, 2.46f, 5.5f, 5.5f);
            q6bVarI4.o(0.5f);
            q6bVarI4.f(19.0f);
            q6bVarI4.e(1.66f, 0.0f, 3.0f, 1.34f, 3.0f, 3.0f);
            q6bVarI4.e(0.0f, 0.99f, -0.48f, 1.85f, -1.21f, 2.4f);
            q6bVarI4.i(1.41f, 1.41f);
            q6bVarI4.e(1.09f, -0.92f, 1.8f, -2.27f, 1.8f, -3.81f);
            q6bVarI4.c();
            q6bVarI4.j(3.71f, 4.56f);
            q6bVarI4.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
            q6bVarI4.i(2.06f, 2.06f);
            q6bVarI4.g(-0.42f);
            q6bVarI4.e(-3.28f, 0.35f, -5.76f, 3.34f, -5.29f, 6.79f);
            q6bVarI4.d(0.46f, 17.84f, 3.19f, 20.0f, 6.22f, 20.0f);
            q6bVarI4.g(11.51f);
            q6bVarI4.i(1.29f, 1.29f);
            q6bVarI4.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
            q6bVarI4.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
            q6bVarI4.h(5.12f, 4.56f);
            q6bVarI4.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
            q6bVarI4.c();
            q6bVarI4.j(6.0f, 18.0f);
            q6bVarI4.e(-2.21f, 0.0f, -4.0f, -1.79f, -4.0f, -4.0f);
            q6bVarI4.m(1.79f, -4.0f, 4.0f, -4.0f);
            q6bVarI4.g(1.73f);
            q6bVarI4.i(8.0f, 8.0f);
            q6bVarI4.f(6.0f);
            q6bVarI4.c();
            iw6.a(iw6Var5, q6bVarI4.a, 0, h1gVar8);
            jw6VarB5 = iw6Var5.b();
            hz1.a = jw6VarB5;
        }
        jw6 jw6Var3 = jw6VarB5;
        String strD2 = ual.d0(R.string.error_server, uu5Var);
        if (str == null) {
            strL2 = cg5.l(uu5Var, 1644151378, R.string.error_server_desc, uu5Var, false);
        } else {
            uu5Var.i0(1644150851);
            uu5Var.r(false);
            strL2 = str;
        }
        cy4 cy4Var5 = new cy4(jw6Var3, j, strD2, strL2, ual.d0(R.string.error_server_suggestion, uu5Var), ual.d0(R.string.retry, uu5Var), true, "Go Back");
        uu5Var.r(false);
        return cy4Var5;
    }

    public static final jw6 H() {
        jw6 jw6Var = b;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Filled.FilterAlt", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVarI = tb2.i(4.25f, 5.61f);
        q6bVarI.d(6.27f, 8.2f, 10.0f, 13.0f, 10.0f, 13.0f);
        q6bVarI.o(6.0f);
        q6bVarI.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        q6bVarI.g(2.0f);
        q6bVarI.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        q6bVarI.o(-6.0f);
        q6bVarI.e(0.0f, 0.0f, 3.72f, -4.8f, 5.74f, -7.39f);
        q6bVarI.d(20.25f, 4.95f, 19.78f, 4.0f, 18.95f, 4.0f);
        q6bVarI.f(5.04f);
        q6bVarI.d(4.21f, 4.0f, 3.74f, 4.95f, 4.25f, 5.61f);
        q6bVarI.c();
        iw6.a(iw6Var, q6bVarI.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        b = jw6VarB;
        return jw6VarB;
    }

    public static final jw6 I() {
        jw6 jw6Var = c;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Outlined.Folder", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVar = new q6b();
        q6bVar.j(9.17f, 6.0f);
        q6bVar.i(2.0f, 2.0f);
        q6bVar.f(20.0f);
        q6bVar.o(10.0f);
        q6bVar.f(4.0f);
        q6bVar.n(6.0f);
        q6bVar.g(5.17f);
        q6bVar.j(10.0f, 4.0f);
        q6bVar.f(4.0f);
        q6bVar.e(-1.1f, 0.0f, -1.99f, 0.9f, -1.99f, 2.0f);
        q6bVar.h(2.0f, 18.0f);
        q6bVar.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        q6bVar.g(16.0f);
        q6bVar.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        q6bVar.n(8.0f);
        q6bVar.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        q6bVar.g(-8.0f);
        q6bVar.i(-2.0f, -2.0f);
        q6bVar.c();
        iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        c = jw6VarB;
        return jw6VarB;
    }

    public static final jw6 J() {
        jw6 jw6Var = d;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Filled.History", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVarI = tb2.i(13.0f, 3.0f);
        q6bVarI.e(-4.97f, 0.0f, -9.0f, 4.03f, -9.0f, 9.0f);
        q6bVarI.h(1.0f, 12.0f);
        q6bVarI.i(3.89f, 3.89f);
        q6bVarI.i(0.07f, 0.14f);
        q6bVarI.h(9.0f, 12.0f);
        q6bVarI.h(6.0f, 12.0f);
        q6bVarI.e(0.0f, -3.87f, 3.13f, -7.0f, 7.0f, -7.0f);
        q6bVarI.m(7.0f, 3.13f, 7.0f, 7.0f);
        q6bVarI.m(-3.13f, 7.0f, -7.0f, 7.0f);
        q6bVarI.e(-1.93f, 0.0f, -3.68f, -0.79f, -4.94f, -2.06f);
        q6bVarI.i(-1.42f, 1.42f);
        q6bVarI.d(8.27f, 19.99f, 10.51f, 21.0f, 13.0f, 21.0f);
        q6bVarI.e(4.97f, 0.0f, 9.0f, -4.03f, 9.0f, -9.0f);
        q6bVarI.m(-4.03f, -9.0f, -9.0f, -9.0f);
        q6bVarI.c();
        q6bVarI.j(12.0f, 8.0f);
        q6bVarI.o(5.0f);
        q6bVarI.i(4.28f, 2.54f);
        q6bVarI.i(0.72f, -1.21f);
        q6bVarI.i(-3.5f, -2.08f);
        cg5.x(q6bVarI, 13.5f, 8.0f, 12.0f, 8.0f);
        iw6.a(iw6Var, q6bVarI.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        d = jw6VarB;
        return jw6VarB;
    }

    public static final int K(KeyEvent keyEvent) {
        return (keyEvent.isAltPressed() ? 1 : 0) | (keyEvent.isCtrlPressed() ? 2 : 0) | (keyEvent.isMetaPressed() ? 4 : 0) | (keyEvent.isShiftPressed() ? 8 : 0);
    }

    public static final boolean L(String str) {
        str.getClass();
        return edg.E0(str, "-", false);
    }

    public static final boolean M(KeyEvent keyEvent) {
        return keyEvent.isShiftPressed() && gq4.X(keyEvent) == 2 && cs4.B(((long) keyEvent.getKeyCode()) << 32, 261993005056L);
    }

    public static boolean N(int i) {
        return i >= 200 && i < 300;
    }

    public static final boolean O(KeyEvent keyEvent) {
        return !keyEvent.isShiftPressed() && gq4.X(keyEvent) == 2 && cs4.B(((long) keyEvent.getKeyCode()) << 32, 261993005056L);
    }

    public static final List P(List list, List list2) {
        list.getClass();
        list2.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap(list2.size() + list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            eg egVar = (eg) it.next();
            String str = egVar.a;
            if (linkedHashMap.get(str) == null) {
                linkedHashMap.put(str, egVar);
            }
        }
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            eg egVar2 = (eg) it2.next();
            String str2 = egVar2.a;
            if (linkedHashMap.get(str2) == null) {
                linkedHashMap.put(str2, egVar2);
            }
        }
        Collection collectionValues = linkedHashMap.values();
        collectionValues.getClass();
        return ql2.n1(collectionValues, new s7(new n75((byte) 19), (byte) 13));
    }

    public static final String Q(String str) {
        str.getClass();
        return xcg.f1(str, "-");
    }

    public static vn5 R(XmlResourceParser xmlResourceParser, Resources resources) throws Throwable {
        int next;
        TypedArray typedArray;
        do {
            next = xmlResourceParser.next();
            int i = 2;
            if (next == 2) {
                xmlResourceParser.require(2, null, "font-family");
                if (!xmlResourceParser.getName().equals("font-family")) {
                    V(xmlResourceParser);
                    return null;
                }
                TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), mpc.b);
                int i2 = 0;
                String string = typedArrayObtainAttributes.getString(0);
                String string2 = typedArrayObtainAttributes.getString(5);
                String string3 = typedArrayObtainAttributes.getString(6);
                String string4 = typedArrayObtainAttributes.getString(2);
                int resourceId = typedArrayObtainAttributes.getResourceId(1, 0);
                int i3 = 3;
                int integer = typedArrayObtainAttributes.getInteger(3, 1);
                int integer2 = typedArrayObtainAttributes.getInteger(4, 500);
                String string5 = typedArrayObtainAttributes.getString(7);
                typedArrayObtainAttributes.recycle();
                if (string == null || string2 == null) {
                    ArrayList arrayList = new ArrayList();
                    while (xmlResourceParser.next() != 3) {
                        if (xmlResourceParser.getEventType() == 2) {
                            if (xmlResourceParser.getName().equals("font")) {
                                TypedArray typedArrayObtainAttributes2 = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), mpc.c);
                                int i4 = typedArrayObtainAttributes2.getInt(typedArrayObtainAttributes2.hasValue(8) ? 8 : 1, 400);
                                boolean z = 1 == typedArrayObtainAttributes2.getInt(typedArrayObtainAttributes2.hasValue(6) ? 6 : 2, 0);
                                int i5 = typedArrayObtainAttributes2.hasValue(9) ? 9 : 3;
                                String string6 = typedArrayObtainAttributes2.getString(typedArrayObtainAttributes2.hasValue(7) ? 7 : 4);
                                int i6 = typedArrayObtainAttributes2.getInt(i5, 0);
                                int i7 = typedArrayObtainAttributes2.hasValue(5) ? 5 : 0;
                                int resourceId2 = typedArrayObtainAttributes2.getResourceId(i7, 0);
                                String string7 = typedArrayObtainAttributes2.getString(i7);
                                typedArrayObtainAttributes2.recycle();
                                while (xmlResourceParser.next() != 3) {
                                    V(xmlResourceParser);
                                }
                                arrayList.add(new xn5(i4, i6, resourceId2, string7, string6, z));
                            } else {
                                V(xmlResourceParser);
                            }
                        }
                    }
                    if (arrayList.isEmpty()) {
                        return null;
                    }
                    return new wn5((xn5[]) arrayList.toArray(new xn5[0]));
                }
                List listS = S(resources, resourceId);
                ArrayList arrayList2 = new ArrayList();
                while (xmlResourceParser.next() != i3) {
                    if (xmlResourceParser.getEventType() == i) {
                        if (xmlResourceParser.getName().equals("fallback")) {
                            TypedArray typedArrayObtainAttributes3 = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), mpc.d);
                            try {
                                String string8 = typedArrayObtainAttributes3.getString(i2);
                                String string9 = typedArrayObtainAttributes3.getString(1);
                                String string10 = typedArrayObtainAttributes3.getString(i);
                                if (string8 == null) {
                                    typedArray = typedArrayObtainAttributes3;
                                    throw new XmlPullParserException("query attribute must be set in fallback element");
                                }
                                while (xmlResourceParser.next() != i3) {
                                    V(xmlResourceParser);
                                }
                                try {
                                    typedArray = typedArrayObtainAttributes3;
                                    try {
                                        on5 on5Var = new on5(string, string2, string8, listS, string9, string10);
                                        typedArray.recycle();
                                        arrayList2.add(on5Var);
                                    } catch (Throwable th) {
                                        th = th;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    typedArray = typedArrayObtainAttributes3;
                                }
                                th = th;
                            } catch (Throwable th3) {
                                th = th3;
                                typedArray = typedArrayObtainAttributes3;
                            }
                            typedArray.recycle();
                            throw th;
                        }
                        V(xmlResourceParser);
                        i3 = i3;
                        integer = integer;
                        i = 2;
                        i2 = 0;
                    }
                }
                int i8 = integer;
                if (!arrayList2.isEmpty()) {
                    return new yn5(arrayList2, i8, integer2, string5);
                }
                if (string3 == null) {
                    ds.i("The provider font XML requires query attribute or fallback children.");
                    return null;
                }
                arrayList2.add(new on5(string, string2, string3, listS, null, null));
                if (string4 != null) {
                    arrayList2.add(new on5(string, string2, string4, listS, null, null));
                }
                return new yn5(arrayList2, i8, integer2, string5);
            }
        } while (next != 1);
        throw new XmlPullParserException("No start tag found");
    }

    public static List S(Resources resources, int i) {
        if (i == 0) {
            return Collections.EMPTY_LIST;
        }
        TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(i);
        try {
            if (typedArrayObtainTypedArray.length() == 0) {
                return Collections.EMPTY_LIST;
            }
            ArrayList arrayList = new ArrayList();
            if (typedArrayObtainTypedArray.getType(0) == 1) {
                for (int i2 = 0; i2 < typedArrayObtainTypedArray.length(); i2++) {
                    int resourceId = typedArrayObtainTypedArray.getResourceId(i2, 0);
                    if (resourceId != 0) {
                        String[] stringArray = resources.getStringArray(resourceId);
                        ArrayList arrayList2 = new ArrayList();
                        for (String str : stringArray) {
                            arrayList2.add(Base64.decode(str, 0));
                        }
                        arrayList.add(arrayList2);
                    }
                }
            } else {
                String[] stringArray2 = resources.getStringArray(i);
                ArrayList arrayList3 = new ArrayList();
                for (String str2 : stringArray2) {
                    arrayList3.add(Base64.decode(str2, 0));
                }
                arrayList.add(arrayList3);
            }
            return arrayList;
        } finally {
            typedArrayObtainTypedArray.recycle();
        }
    }

    public static final void T(float f, String str) {
        if (Math.abs(f) > Float.MAX_VALUE || 0.0f > f || f > 1.0f) {
            ds.g(str.concat(" must be finite and in 0f..1f"));
        }
    }

    public static final String U(Object obj) {
        return lra.p(obj.getClass().isAnonymousClass() ? obj.getClass().getName() : obj.getClass().getSimpleName(), "@", String.format("%07x", Arrays.copyOf(new Object[]{Integer.valueOf(System.identityHashCode(obj))}, 1)));
    }

    public static void V(XmlResourceParser xmlResourceParser) throws XmlPullParserException, IOException {
        int i = 1;
        while (i > 0) {
            int next = xmlResourceParser.next();
            if (next == 2) {
                i++;
            } else if (next == 3) {
                i--;
            }
        }
    }

    public static final ArrayList W(List list, String str, boolean z) {
        list.getClass();
        str.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            String str2 = (String) obj;
            if (!e77.i(str2, str) && !e77.i(str2, "-".concat(str))) {
                arrayList.add(obj);
            }
        }
        int iOrdinal = t(str, list).ordinal();
        if (iOrdinal == 0) {
            return ql2.g1(arrayList, str);
        }
        if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                qp3.c();
                return null;
            }
        } else if (z) {
            return ql2.g1(arrayList, "-".concat(str));
        }
        return arrayList;
    }

    public static final k3b X(s45 s45Var) {
        rvb rvbVar = s45Var.a;
        return new k3b(rvbVar.a, rvbVar.l ? wh9.u : wh9.t);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x007d  */
    public static final vw5 Y(af7 af7Var) {
        int i;
        Long l;
        euh euhVarC;
        uw5 uw5Var;
        xe7 xe7Var = (xe7) af7Var.b;
        if (xe7Var != null) {
            if (!af7Var.a) {
                xe7Var = null;
            }
            if (xe7Var != null) {
                List list = xe7Var.a;
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (true) {
                    i = 0;
                    if (!it.hasNext()) {
                        break;
                    }
                    le7 le7Var = (le7) it.next();
                    String str = le7Var.d;
                    if ((str == null || str.equals("gif")) && (l = le7Var.a) != null) {
                        long jLongValue = l.longValue();
                        oe7 oe7Var = le7Var.e;
                        if (oe7Var != null) {
                            re7 re7Var = oe7Var.b;
                            re7 re7Var2 = oe7Var.c;
                            euh euhVarC2 = C(re7Var2, oe7Var.d, re7Var);
                            if (euhVarC2 == null || (euhVarC = C(re7Var, oe7Var.a, re7Var2)) == null) {
                                uw5Var = null;
                            } else {
                                String str2 = euhVarC2.a;
                                Integer num = euhVarC2.b;
                                int iIntValue = num != null ? num.intValue() : 0;
                                Integer num2 = euhVarC2.c;
                                int iIntValue2 = num2 != null ? num2.intValue() : 0;
                                String str3 = le7Var.c;
                                if (str3 == null) {
                                    str3 = "";
                                }
                                uw5Var = new uw5(jLongValue, str2, iIntValue, iIntValue2, euhVarC, str3);
                            }
                        } else {
                            uw5Var = null;
                        }
                    } else {
                        uw5Var = null;
                    }
                    if (uw5Var != null) {
                        arrayList.add(uw5Var);
                    }
                }
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    if (hashSet.add(Long.valueOf(((uw5) obj).a))) {
                        arrayList2.add(obj);
                    }
                }
                return new vw5(arrayList2, xe7Var.c);
            }
        }
        String str4 = af7Var.c;
        if (str4 == null) {
            str4 = "KLIPY request failed";
        }
        w46.h(str4);
        return null;
    }

    public static final ArrayList Z(List list) {
        ArrayList arrayListW = tb2.w(list);
        for (Object obj : list) {
            if (!edg.E0((String) obj, "-", false)) {
                arrayListW.add(obj);
            }
        }
        return arrayListW;
    }

    public static final void a(jw6 jw6Var, long j, sr9 sr9Var, uu5 uu5Var, int i) {
        sr9 sr9Var2;
        uu5Var.k0(1271304666);
        int i2 = i | (uu5Var.g(jw6Var) ? 4 : 2) | (uu5Var.f(j) ? 32 : 16) | 384;
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            c30 c30VarC = et9.c(2, 3000, 0L, false, uu5Var, 54, 12);
            long j2 = ((pl8) uu5Var.k(sl8.a)).a.r;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarP = ttf.p(pr9Var, 120.0f);
            wa9 wa9VarC = tn1.c(xe8.y, false);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarP);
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
            sr9Var2 = pr9Var;
            sr9 sr9VarP2 = ttf.p(sr9Var2, 120.0f);
            boolean zG = uu5Var.g(c30VarC) | uu5Var.f(j2);
            Object objT = uu5Var.T();
            if (zG || objT == a13.a) {
                objT = new y52(c30VarC, j2);
                uu5Var.t0(objT);
            }
            bn1.a(sr9VarP2, (gt5) objT, uu5Var, 6);
            rs6.a(jw6Var, ual.d0(R.string.error, uu5Var), ttf.p(sr9Var2, 56.0f), j, uu5Var, (i2 & 14) | 384 | ((i2 << 6) & 7168), 0);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new d20(jw6Var, j, sr9Var2, i, (byte) 1);
        }
    }

    public static final void b(int i, int i2, et5 et5Var, uu5 uu5Var, sr9 sr9Var, String str) {
        sr9 sr9Var2;
        str.getClass();
        et5Var.getClass();
        uu5Var.k0(138543355);
        int i3 = (uu5Var.g(str) ? 4 : 2) | i | (uu5Var.i(et5Var) ? 32 : 16);
        int i4 = i3 | 3456;
        if ((i2 & 16) != 0) {
            i4 = i3 | 28032;
        } else if ((i & 24576) == 0) {
            i4 |= uu5Var.h(false) ? 16384 : 8192;
        }
        if (uu5Var.Y(i4 & 1, (i4 & 9363) != 9362)) {
            pr9 pr9Var = pr9.q;
            d(G(dy4.f, str, uu5Var), et5Var, null, false, pr9Var, null, uu5Var, (i4 & 112) | 384 | ((i4 >> 3) & 7168) | 24576, 32);
            sr9Var2 = pr9Var;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new en4(str, et5Var, sr9Var2, i, i2, (byte) 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x011d  */
    /* JADX WARN: Code duplicated, block: B:103:0x0129  */
    /* JADX WARN: Code duplicated, block: B:106:0x0137  */
    /* JADX WARN: Code duplicated, block: B:107:0x0139  */
    /* JADX WARN: Code duplicated, block: B:109:0x013d  */
    /* JADX WARN: Code duplicated, block: B:110:0x0140  */
    /* JADX WARN: Code duplicated, block: B:112:0x0144  */
    /* JADX WARN: Code duplicated, block: B:113:0x0146  */
    /* JADX WARN: Code duplicated, block: B:115:0x014a  */
    /* JADX WARN: Code duplicated, block: B:116:0x014d  */
    /* JADX WARN: Code duplicated, block: B:118:0x0151 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:123:0x015b  */
    /* JADX WARN: Code duplicated, block: B:128:0x0169  */
    /* JADX WARN: Code duplicated, block: B:130:0x016d  */
    /* JADX WARN: Code duplicated, block: B:132:0x0179  */
    /* JADX WARN: Code duplicated, block: B:135:0x018a  */
    /* JADX WARN: Code duplicated, block: B:136:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:138:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:142:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:144:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:147:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:149:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x005e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0063  */
    /* JADX WARN: Code duplicated, block: B:38:0x0067  */
    /* JADX WARN: Code duplicated, block: B:40:0x006f  */
    /* JADX WARN: Code duplicated, block: B:41:0x0072  */
    /* JADX WARN: Code duplicated, block: B:45:0x007b  */
    /* JADX WARN: Code duplicated, block: B:46:0x0080  */
    /* JADX WARN: Code duplicated, block: B:48:0x0085  */
    /* JADX WARN: Code duplicated, block: B:50:0x008d  */
    /* JADX WARN: Code duplicated, block: B:51:0x0090  */
    /* JADX WARN: Code duplicated, block: B:55:0x0099  */
    /* JADX WARN: Code duplicated, block: B:57:0x009d  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:70:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:83:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:90:0x0104 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x0106  */
    /* JADX WARN: Code duplicated, block: B:92:0x0109  */
    /* JADX WARN: Code duplicated, block: B:94:0x010c  */
    /* JADX WARN: Code duplicated, block: B:96:0x0110  */
    /* JADX WARN: Code duplicated, block: B:97:0x0113  */
    /* JADX WARN: Code duplicated, block: B:99:0x0117  */
    public static final void c(yd9 yd9Var, et5 et5Var, sr9 sr9Var, et5 et5Var2, boolean z, String str, jw6 jw6Var, uu5 uu5Var, int i, int i2) {
        int i3;
        et5 et5Var3;
        sr9 sr9Var2;
        int i4;
        et5 et5Var4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        String str2;
        int i10;
        jw6 jw6Var2;
        boolean z2;
        sr9 sr9Var3;
        et5 et5Var5;
        String str3;
        jw6 jw6VarD;
        boolean z3;
        f0d f0dVarW;
        String strT;
        sr9 sr9Var4;
        boolean z4;
        sr9 sr9Var5;
        boolean z5;
        String str4;
        boolean z6;
        fy4 fy4Var;
        ey4 ey4Var;
        zr4 zr4Var;
        yd9 yd9Var2;
        cy4 cy4VarG;
        cy4 cy4Var;
        boolean z7;
        et5Var.getClass();
        uu5Var.k0(-360009068);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? uu5Var.g(yd9Var) : uu5Var.i(yd9Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            et5Var3 = et5Var;
            i3 |= uu5Var.i(et5Var3) ? 32 : 16;
        } else {
            et5Var3 = et5Var;
        }
        int i11 = i2 & 4;
        if (i11 == 0) {
            if ((i & 384) == 0) {
                sr9Var2 = sr9Var;
                i3 |= uu5Var.g(sr9Var2) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    et5Var4 = et5Var2;
                    if (uu5Var.i(et5Var4)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                i6 = i3 | 24576;
                i7 = i2 & 32;
                if (i7 != 0) {
                    i6 = 221184 | i3;
                } else if ((196608 & i) == 0) {
                    if (uu5Var.h(z)) {
                        i8 = 131072;
                    } else {
                        i8 = 65536;
                    }
                    i6 |= i8;
                }
                i9 = i2 & 64;
                if (i9 != 0) {
                    if ((1572864 & i) == 0) {
                        str2 = str;
                        if (uu5Var.g(str2)) {
                            i10 = 1048576;
                        } else {
                            i10 = 524288;
                        }
                        i6 |= i10;
                    }
                    if ((12582912 & i) == 0) {
                        if ((i2 & 128) == 0) {
                            jw6Var2 = jw6Var;
                            int i12 = uu5Var.g(jw6Var2) ? 8388608 : 4194304;
                            i6 |= i12;
                        } else {
                            jw6Var2 = jw6Var;
                        }
                        i6 |= i12;
                    } else {
                        jw6Var2 = jw6Var;
                    }
                    if ((4793491 & i6) != 4793490) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (uu5Var.Y(i6 & 1, z2)) {
                        uu5Var.d0();
                        strT = null;
                        if ((i & 1) != 0 || uu5Var.D()) {
                            if (i11 != 0) {
                                sr9Var4 = pr9.q;
                            } else {
                                sr9Var4 = sr9Var2;
                            }
                            if (i4 != 0) {
                                et5Var4 = null;
                            }
                            if (i7 != 0) {
                                z4 = true;
                            } else {
                                z4 = z;
                            }
                            if (i9 != 0) {
                                str2 = null;
                            }
                            if ((i2 & 128) != 0) {
                                i6 &= -29360129;
                                sr9Var5 = sr9Var4;
                                z5 = z4;
                                et5Var5 = et5Var4;
                                str4 = str2;
                                jw6VarD = h8e.D();
                            } else {
                                sr9Var5 = sr9Var4;
                                z5 = z4;
                            }
                            uu5Var.s();
                            z6 = yd9Var instanceof td9;
                            fy4Var = fy4.f;
                            ey4Var = ey4.f;
                            if (z6) {
                                zr4Var = ey4Var;
                            } else if (yd9Var instanceof wd9) {
                                zr4Var = hy4.f;
                            } else if (yd9Var instanceof ud9) {
                                zr4Var = fy4Var;
                            } else if (yd9Var instanceof vd9) {
                                zr4Var = gy4.f;
                            } else {
                                if ((yd9Var instanceof xd9) && yd9Var != null) {
                                    qp3.c();
                                    return;
                                }
                                zr4Var = dy4.f;
                            }
                            if (yd9Var != null || zr4Var.equals(ey4Var) || zr4Var.equals(fy4Var)) {
                                yd9Var2 = null;
                            } else {
                                yd9Var2 = yd9Var;
                            }
                            if (yd9Var2 == null) {
                                uu5Var.i0(-496019461);
                            } else {
                                uu5Var.i0(1923662022);
                                strT = ck7.T(yd9Var2, uu5Var);
                            }
                            uu5Var.r(false);
                            cy4VarG = G(zr4Var, strT, uu5Var);
                            if (str4 != null) {
                                jw6 jw6Var3 = cy4VarG.a;
                                long j = cy4VarG.b;
                                String str5 = cy4VarG.c;
                                String str6 = cy4VarG.d;
                                String str7 = cy4VarG.e;
                                String str8 = cy4VarG.f;
                                boolean z8 = cy4VarG.g;
                                jw6Var3.getClass();
                                str5.getClass();
                                str6.getClass();
                                str7.getClass();
                                str8.getClass();
                                cy4Var = new cy4(jw6Var3, j, str5, str6, str7, str8, z8, str4);
                            } else {
                                cy4Var = cy4VarG;
                            }
                            if (z5 != 0 || (!cy4Var.g && str4 == null)) {
                                z7 = false;
                            } else {
                                z7 = true;
                            }
                            d(cy4Var, et5Var3, et5Var5, z7, sr9Var5, jw6VarD, uu5Var, ((i6 >> 6) & 458752) | (i6 & 112) | ((i6 >> 3) & 896) | ((i6 << 6) & 57344), 0);
                            z3 = z5;
                            sr9Var3 = sr9Var5;
                            str3 = str4;
                        } else {
                            uu5Var.b0();
                            if ((i2 & 128) != 0) {
                                i6 &= -29360129;
                            }
                            z5 = z;
                            sr9Var5 = sr9Var2;
                        }
                        et5Var5 = et5Var4;
                        str4 = str2;
                        jw6VarD = jw6Var2;
                        uu5Var.s();
                        z6 = yd9Var instanceof td9;
                        fy4Var = fy4.f;
                        ey4Var = ey4.f;
                        if (z6) {
                            zr4Var = ey4Var;
                        } else if (yd9Var instanceof wd9) {
                            zr4Var = hy4.f;
                        } else if (yd9Var instanceof ud9) {
                            zr4Var = fy4Var;
                        } else if (yd9Var instanceof vd9) {
                            zr4Var = gy4.f;
                        } else {
                            if (yd9Var instanceof xd9) {
                            }
                            zr4Var = dy4.f;
                        }
                        if (yd9Var != null) {
                            yd9Var2 = null;
                        } else {
                            yd9Var2 = null;
                        }
                        if (yd9Var2 == null) {
                            uu5Var.i0(-496019461);
                        } else {
                            uu5Var.i0(1923662022);
                            strT = ck7.T(yd9Var2, uu5Var);
                        }
                        uu5Var.r(false);
                        cy4VarG = G(zr4Var, strT, uu5Var);
                        if (str4 != null) {
                            jw6 jw6Var4 = cy4VarG.a;
                            long j2 = cy4VarG.b;
                            String str9 = cy4VarG.c;
                            String str10 = cy4VarG.d;
                            String str11 = cy4VarG.e;
                            String str12 = cy4VarG.f;
                            boolean z9 = cy4VarG.g;
                            jw6Var4.getClass();
                            str9.getClass();
                            str10.getClass();
                            str11.getClass();
                            str12.getClass();
                            cy4Var = new cy4(jw6Var4, j2, str9, str10, str11, str12, z9, str4);
                        } else {
                            cy4Var = cy4VarG;
                        }
                        if (z5 != 0) {
                            z7 = false;
                        } else {
                            z7 = false;
                        }
                        d(cy4Var, et5Var3, et5Var5, z7, sr9Var5, jw6VarD, uu5Var, ((i6 >> 6) & 458752) | (i6 & 112) | ((i6 >> 3) & 896) | ((i6 << 6) & 57344), 0);
                        z3 = z5;
                        sr9Var3 = sr9Var5;
                        str3 = str4;
                    } else {
                        uu5Var.b0();
                        sr9Var3 = sr9Var2;
                        et5Var5 = et5Var4;
                        str3 = str2;
                        jw6VarD = jw6Var2;
                        z3 = z;
                    }
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new wr1(yd9Var, et5Var, sr9Var3, et5Var5, z3, str3, jw6VarD, i, i2);
                    }
                }
                i6 |= 1572864;
                str2 = str;
                if ((12582912 & i) == 0) {
                    if ((i2 & 128) == 0) {
                        jw6Var2 = jw6Var;
                        if (uu5Var.g(jw6Var2)) {
                        }
                        i6 |= i12;
                    } else {
                        jw6Var2 = jw6Var;
                    }
                    i6 |= i12;
                } else {
                    jw6Var2 = jw6Var;
                }
                if ((4793491 & i6) != 4793490) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (uu5Var.Y(i6 & 1, z2)) {
                    uu5Var.d0();
                    strT = null;
                    if ((i & 1) != 0) {
                        if (i11 != 0) {
                            sr9Var4 = pr9.q;
                        } else {
                            sr9Var4 = sr9Var2;
                        }
                        if (i4 != 0) {
                            et5Var4 = null;
                        }
                        if (i7 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i9 != 0) {
                            str2 = null;
                        }
                        if ((i2 & 128) != 0) {
                            i6 &= -29360129;
                            sr9Var5 = sr9Var4;
                            z5 = z4;
                            et5Var5 = et5Var4;
                            str4 = str2;
                            jw6VarD = h8e.D();
                        } else {
                            sr9Var5 = sr9Var4;
                            z5 = z4;
                            et5Var5 = et5Var4;
                            str4 = str2;
                            jw6VarD = jw6Var2;
                        }
                    } else {
                        if (i11 != 0) {
                            sr9Var4 = pr9.q;
                        } else {
                            sr9Var4 = sr9Var2;
                        }
                        if (i4 != 0) {
                            et5Var4 = null;
                        }
                        if (i7 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i9 != 0) {
                            str2 = null;
                        }
                        if ((i2 & 128) != 0) {
                            i6 &= -29360129;
                            sr9Var5 = sr9Var4;
                            z5 = z4;
                            et5Var5 = et5Var4;
                            str4 = str2;
                            jw6VarD = h8e.D();
                        } else {
                            sr9Var5 = sr9Var4;
                            z5 = z4;
                            et5Var5 = et5Var4;
                            str4 = str2;
                            jw6VarD = jw6Var2;
                        }
                    }
                    uu5Var.s();
                    z6 = yd9Var instanceof td9;
                    fy4Var = fy4.f;
                    ey4Var = ey4.f;
                    if (z6) {
                        zr4Var = ey4Var;
                    } else if (yd9Var instanceof wd9) {
                        zr4Var = hy4.f;
                    } else if (yd9Var instanceof ud9) {
                        zr4Var = fy4Var;
                    } else if (yd9Var instanceof vd9) {
                        zr4Var = gy4.f;
                    } else {
                        if (yd9Var instanceof xd9) {
                        }
                        zr4Var = dy4.f;
                    }
                    if (yd9Var != null) {
                        yd9Var2 = null;
                    } else {
                        yd9Var2 = null;
                    }
                    if (yd9Var2 == null) {
                        uu5Var.i0(-496019461);
                    } else {
                        uu5Var.i0(1923662022);
                        strT = ck7.T(yd9Var2, uu5Var);
                    }
                    uu5Var.r(false);
                    cy4VarG = G(zr4Var, strT, uu5Var);
                    if (str4 != null) {
                        jw6 jw6Var5 = cy4VarG.a;
                        long j3 = cy4VarG.b;
                        String str13 = cy4VarG.c;
                        String str14 = cy4VarG.d;
                        String str15 = cy4VarG.e;
                        String str16 = cy4VarG.f;
                        boolean z10 = cy4VarG.g;
                        jw6Var5.getClass();
                        str13.getClass();
                        str14.getClass();
                        str15.getClass();
                        str16.getClass();
                        cy4Var = new cy4(jw6Var5, j3, str13, str14, str15, str16, z10, str4);
                    } else {
                        cy4Var = cy4VarG;
                    }
                    if (z5 != 0) {
                        z7 = false;
                    } else {
                        z7 = false;
                    }
                    d(cy4Var, et5Var3, et5Var5, z7, sr9Var5, jw6VarD, uu5Var, ((i6 >> 6) & 458752) | (i6 & 112) | ((i6 >> 3) & 896) | ((i6 << 6) & 57344), 0);
                    z3 = z5;
                    sr9Var3 = sr9Var5;
                    str3 = str4;
                } else {
                    uu5Var.b0();
                    sr9Var3 = sr9Var2;
                    et5Var5 = et5Var4;
                    str3 = str2;
                    jw6VarD = jw6Var2;
                    z3 = z;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new wr1(yd9Var, et5Var, sr9Var3, et5Var5, z3, str3, jw6VarD, i, i2);
                }
            }
            i3 |= 3072;
            et5Var4 = et5Var2;
            i6 = i3 | 24576;
            i7 = i2 & 32;
            if (i7 != 0) {
                i6 = 221184 | i3;
            } else if ((196608 & i) == 0) {
                if (uu5Var.h(z)) {
                    i8 = 131072;
                } else {
                    i8 = 65536;
                }
                i6 |= i8;
            }
            i9 = i2 & 64;
            if (i9 != 0) {
                if ((1572864 & i) == 0) {
                    str2 = str;
                    if (uu5Var.g(str2)) {
                        i10 = 1048576;
                    } else {
                        i10 = 524288;
                    }
                    i6 |= i10;
                }
                if ((12582912 & i) == 0) {
                    if ((i2 & 128) == 0) {
                        jw6Var2 = jw6Var;
                        if (uu5Var.g(jw6Var2)) {
                        }
                        i6 |= i12;
                    } else {
                        jw6Var2 = jw6Var;
                    }
                    i6 |= i12;
                } else {
                    jw6Var2 = jw6Var;
                }
                if ((4793491 & i6) != 4793490) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (uu5Var.Y(i6 & 1, z2)) {
                    uu5Var.d0();
                    strT = null;
                    if ((i & 1) != 0) {
                        if (i11 != 0) {
                            sr9Var4 = pr9.q;
                        } else {
                            sr9Var4 = sr9Var2;
                        }
                        if (i4 != 0) {
                            et5Var4 = null;
                        }
                        if (i7 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i9 != 0) {
                            str2 = null;
                        }
                        if ((i2 & 128) != 0) {
                            i6 &= -29360129;
                            sr9Var5 = sr9Var4;
                            z5 = z4;
                            et5Var5 = et5Var4;
                            str4 = str2;
                            jw6VarD = h8e.D();
                        } else {
                            sr9Var5 = sr9Var4;
                            z5 = z4;
                            et5Var5 = et5Var4;
                            str4 = str2;
                            jw6VarD = jw6Var2;
                        }
                    } else {
                        if (i11 != 0) {
                            sr9Var4 = pr9.q;
                        } else {
                            sr9Var4 = sr9Var2;
                        }
                        if (i4 != 0) {
                            et5Var4 = null;
                        }
                        if (i7 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i9 != 0) {
                            str2 = null;
                        }
                        if ((i2 & 128) != 0) {
                            i6 &= -29360129;
                            sr9Var5 = sr9Var4;
                            z5 = z4;
                            et5Var5 = et5Var4;
                            str4 = str2;
                            jw6VarD = h8e.D();
                        } else {
                            sr9Var5 = sr9Var4;
                            z5 = z4;
                            et5Var5 = et5Var4;
                            str4 = str2;
                            jw6VarD = jw6Var2;
                        }
                    }
                    uu5Var.s();
                    z6 = yd9Var instanceof td9;
                    fy4Var = fy4.f;
                    ey4Var = ey4.f;
                    if (z6) {
                        zr4Var = ey4Var;
                    } else if (yd9Var instanceof wd9) {
                        zr4Var = hy4.f;
                    } else if (yd9Var instanceof ud9) {
                        zr4Var = fy4Var;
                    } else if (yd9Var instanceof vd9) {
                        zr4Var = gy4.f;
                    } else {
                        if (yd9Var instanceof xd9) {
                        }
                        zr4Var = dy4.f;
                    }
                    if (yd9Var != null) {
                        yd9Var2 = null;
                    } else {
                        yd9Var2 = null;
                    }
                    if (yd9Var2 == null) {
                        uu5Var.i0(-496019461);
                    } else {
                        uu5Var.i0(1923662022);
                        strT = ck7.T(yd9Var2, uu5Var);
                    }
                    uu5Var.r(false);
                    cy4VarG = G(zr4Var, strT, uu5Var);
                    if (str4 != null) {
                        jw6 jw6Var6 = cy4VarG.a;
                        long j4 = cy4VarG.b;
                        String str17 = cy4VarG.c;
                        String str18 = cy4VarG.d;
                        String str19 = cy4VarG.e;
                        String str110 = cy4VarG.f;
                        boolean z11 = cy4VarG.g;
                        jw6Var6.getClass();
                        str17.getClass();
                        str18.getClass();
                        str19.getClass();
                        str110.getClass();
                        cy4Var = new cy4(jw6Var6, j4, str17, str18, str19, str110, z11, str4);
                    } else {
                        cy4Var = cy4VarG;
                    }
                    if (z5 != 0) {
                        z7 = false;
                    } else {
                        z7 = false;
                    }
                    d(cy4Var, et5Var3, et5Var5, z7, sr9Var5, jw6VarD, uu5Var, ((i6 >> 6) & 458752) | (i6 & 112) | ((i6 >> 3) & 896) | ((i6 << 6) & 57344), 0);
                    z3 = z5;
                    sr9Var3 = sr9Var5;
                    str3 = str4;
                } else {
                    uu5Var.b0();
                    sr9Var3 = sr9Var2;
                    et5Var5 = et5Var4;
                    str3 = str2;
                    jw6VarD = jw6Var2;
                    z3 = z;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new wr1(yd9Var, et5Var, sr9Var3, et5Var5, z3, str3, jw6VarD, i, i2);
                }
            }
            i6 |= 1572864;
            str2 = str;
            if ((12582912 & i) == 0) {
                if ((i2 & 128) == 0) {
                    jw6Var2 = jw6Var;
                    if (uu5Var.g(jw6Var2)) {
                    }
                    i6 |= i12;
                } else {
                    jw6Var2 = jw6Var;
                }
                i6 |= i12;
            } else {
                jw6Var2 = jw6Var;
            }
            if ((4793491 & i6) != 4793490) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (uu5Var.Y(i6 & 1, z2)) {
                uu5Var.d0();
                strT = null;
                if ((i & 1) != 0) {
                    if (i11 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if (i4 != 0) {
                        et5Var4 = null;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    if (i9 != 0) {
                        str2 = null;
                    }
                    if ((i2 & 128) != 0) {
                        i6 &= -29360129;
                        sr9Var5 = sr9Var4;
                        z5 = z4;
                        et5Var5 = et5Var4;
                        str4 = str2;
                        jw6VarD = h8e.D();
                    } else {
                        sr9Var5 = sr9Var4;
                        z5 = z4;
                        et5Var5 = et5Var4;
                        str4 = str2;
                        jw6VarD = jw6Var2;
                    }
                } else {
                    if (i11 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if (i4 != 0) {
                        et5Var4 = null;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    if (i9 != 0) {
                        str2 = null;
                    }
                    if ((i2 & 128) != 0) {
                        i6 &= -29360129;
                        sr9Var5 = sr9Var4;
                        z5 = z4;
                        et5Var5 = et5Var4;
                        str4 = str2;
                        jw6VarD = h8e.D();
                    } else {
                        sr9Var5 = sr9Var4;
                        z5 = z4;
                        et5Var5 = et5Var4;
                        str4 = str2;
                        jw6VarD = jw6Var2;
                    }
                }
                uu5Var.s();
                z6 = yd9Var instanceof td9;
                fy4Var = fy4.f;
                ey4Var = ey4.f;
                if (z6) {
                    zr4Var = ey4Var;
                } else if (yd9Var instanceof wd9) {
                    zr4Var = hy4.f;
                } else if (yd9Var instanceof ud9) {
                    zr4Var = fy4Var;
                } else if (yd9Var instanceof vd9) {
                    zr4Var = gy4.f;
                } else {
                    if (yd9Var instanceof xd9) {
                    }
                    zr4Var = dy4.f;
                }
                if (yd9Var != null) {
                    yd9Var2 = null;
                } else {
                    yd9Var2 = null;
                }
                if (yd9Var2 == null) {
                    uu5Var.i0(-496019461);
                } else {
                    uu5Var.i0(1923662022);
                    strT = ck7.T(yd9Var2, uu5Var);
                }
                uu5Var.r(false);
                cy4VarG = G(zr4Var, strT, uu5Var);
                if (str4 != null) {
                    jw6 jw6Var7 = cy4VarG.a;
                    long j5 = cy4VarG.b;
                    String str111 = cy4VarG.c;
                    String str112 = cy4VarG.d;
                    String str113 = cy4VarG.e;
                    String str114 = cy4VarG.f;
                    boolean z12 = cy4VarG.g;
                    jw6Var7.getClass();
                    str111.getClass();
                    str112.getClass();
                    str113.getClass();
                    str114.getClass();
                    cy4Var = new cy4(jw6Var7, j5, str111, str112, str113, str114, z12, str4);
                } else {
                    cy4Var = cy4VarG;
                }
                if (z5 != 0) {
                    z7 = false;
                } else {
                    z7 = false;
                }
                d(cy4Var, et5Var3, et5Var5, z7, sr9Var5, jw6VarD, uu5Var, ((i6 >> 6) & 458752) | (i6 & 112) | ((i6 >> 3) & 896) | ((i6 << 6) & 57344), 0);
                z3 = z5;
                sr9Var3 = sr9Var5;
                str3 = str4;
            } else {
                uu5Var.b0();
                sr9Var3 = sr9Var2;
                et5Var5 = et5Var4;
                str3 = str2;
                jw6VarD = jw6Var2;
                z3 = z;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new wr1(yd9Var, et5Var, sr9Var3, et5Var5, z3, str3, jw6VarD, i, i2);
            }
        }
        i3 |= 384;
        sr9Var2 = sr9Var;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                et5Var4 = et5Var2;
                if (uu5Var.i(et5Var4)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            i6 = i3 | 24576;
            i7 = i2 & 32;
            if (i7 != 0) {
                i6 = 221184 | i3;
            } else if ((196608 & i) == 0) {
                if (uu5Var.h(z)) {
                    i8 = 131072;
                } else {
                    i8 = 65536;
                }
                i6 |= i8;
            }
            i9 = i2 & 64;
            if (i9 != 0) {
                if ((1572864 & i) == 0) {
                    str2 = str;
                    if (uu5Var.g(str2)) {
                        i10 = 1048576;
                    } else {
                        i10 = 524288;
                    }
                    i6 |= i10;
                }
                if ((12582912 & i) == 0) {
                    if ((i2 & 128) == 0) {
                        jw6Var2 = jw6Var;
                        if (uu5Var.g(jw6Var2)) {
                        }
                        i6 |= i12;
                    } else {
                        jw6Var2 = jw6Var;
                    }
                    i6 |= i12;
                } else {
                    jw6Var2 = jw6Var;
                }
                if ((4793491 & i6) != 4793490) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (uu5Var.Y(i6 & 1, z2)) {
                    uu5Var.d0();
                    strT = null;
                    if ((i & 1) != 0) {
                        if (i11 != 0) {
                            sr9Var4 = pr9.q;
                        } else {
                            sr9Var4 = sr9Var2;
                        }
                        if (i4 != 0) {
                            et5Var4 = null;
                        }
                        if (i7 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i9 != 0) {
                            str2 = null;
                        }
                        if ((i2 & 128) != 0) {
                            i6 &= -29360129;
                            sr9Var5 = sr9Var4;
                            z5 = z4;
                            et5Var5 = et5Var4;
                            str4 = str2;
                            jw6VarD = h8e.D();
                        } else {
                            sr9Var5 = sr9Var4;
                            z5 = z4;
                            et5Var5 = et5Var4;
                            str4 = str2;
                            jw6VarD = jw6Var2;
                        }
                    } else {
                        if (i11 != 0) {
                            sr9Var4 = pr9.q;
                        } else {
                            sr9Var4 = sr9Var2;
                        }
                        if (i4 != 0) {
                            et5Var4 = null;
                        }
                        if (i7 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i9 != 0) {
                            str2 = null;
                        }
                        if ((i2 & 128) != 0) {
                            i6 &= -29360129;
                            sr9Var5 = sr9Var4;
                            z5 = z4;
                            et5Var5 = et5Var4;
                            str4 = str2;
                            jw6VarD = h8e.D();
                        } else {
                            sr9Var5 = sr9Var4;
                            z5 = z4;
                            et5Var5 = et5Var4;
                            str4 = str2;
                            jw6VarD = jw6Var2;
                        }
                    }
                    uu5Var.s();
                    z6 = yd9Var instanceof td9;
                    fy4Var = fy4.f;
                    ey4Var = ey4.f;
                    if (z6) {
                        zr4Var = ey4Var;
                    } else if (yd9Var instanceof wd9) {
                        zr4Var = hy4.f;
                    } else if (yd9Var instanceof ud9) {
                        zr4Var = fy4Var;
                    } else if (yd9Var instanceof vd9) {
                        zr4Var = gy4.f;
                    } else {
                        if (yd9Var instanceof xd9) {
                        }
                        zr4Var = dy4.f;
                    }
                    if (yd9Var != null) {
                        yd9Var2 = null;
                    } else {
                        yd9Var2 = null;
                    }
                    if (yd9Var2 == null) {
                        uu5Var.i0(-496019461);
                    } else {
                        uu5Var.i0(1923662022);
                        strT = ck7.T(yd9Var2, uu5Var);
                    }
                    uu5Var.r(false);
                    cy4VarG = G(zr4Var, strT, uu5Var);
                    if (str4 != null) {
                        jw6 jw6Var8 = cy4VarG.a;
                        long j6 = cy4VarG.b;
                        String str115 = cy4VarG.c;
                        String str116 = cy4VarG.d;
                        String str117 = cy4VarG.e;
                        String str118 = cy4VarG.f;
                        boolean z13 = cy4VarG.g;
                        jw6Var8.getClass();
                        str115.getClass();
                        str116.getClass();
                        str117.getClass();
                        str118.getClass();
                        cy4Var = new cy4(jw6Var8, j6, str115, str116, str117, str118, z13, str4);
                    } else {
                        cy4Var = cy4VarG;
                    }
                    if (z5 != 0) {
                        z7 = false;
                    } else {
                        z7 = false;
                    }
                    d(cy4Var, et5Var3, et5Var5, z7, sr9Var5, jw6VarD, uu5Var, ((i6 >> 6) & 458752) | (i6 & 112) | ((i6 >> 3) & 896) | ((i6 << 6) & 57344), 0);
                    z3 = z5;
                    sr9Var3 = sr9Var5;
                    str3 = str4;
                } else {
                    uu5Var.b0();
                    sr9Var3 = sr9Var2;
                    et5Var5 = et5Var4;
                    str3 = str2;
                    jw6VarD = jw6Var2;
                    z3 = z;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new wr1(yd9Var, et5Var, sr9Var3, et5Var5, z3, str3, jw6VarD, i, i2);
                }
            }
            i6 |= 1572864;
            str2 = str;
            if ((12582912 & i) == 0) {
                if ((i2 & 128) == 0) {
                    jw6Var2 = jw6Var;
                    if (uu5Var.g(jw6Var2)) {
                    }
                    i6 |= i12;
                } else {
                    jw6Var2 = jw6Var;
                }
                i6 |= i12;
            } else {
                jw6Var2 = jw6Var;
            }
            if ((4793491 & i6) != 4793490) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (uu5Var.Y(i6 & 1, z2)) {
                uu5Var.d0();
                strT = null;
                if ((i & 1) != 0) {
                    if (i11 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if (i4 != 0) {
                        et5Var4 = null;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    if (i9 != 0) {
                        str2 = null;
                    }
                    if ((i2 & 128) != 0) {
                        i6 &= -29360129;
                        sr9Var5 = sr9Var4;
                        z5 = z4;
                        et5Var5 = et5Var4;
                        str4 = str2;
                        jw6VarD = h8e.D();
                    } else {
                        sr9Var5 = sr9Var4;
                        z5 = z4;
                        et5Var5 = et5Var4;
                        str4 = str2;
                        jw6VarD = jw6Var2;
                    }
                } else {
                    if (i11 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if (i4 != 0) {
                        et5Var4 = null;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    if (i9 != 0) {
                        str2 = null;
                    }
                    if ((i2 & 128) != 0) {
                        i6 &= -29360129;
                        sr9Var5 = sr9Var4;
                        z5 = z4;
                        et5Var5 = et5Var4;
                        str4 = str2;
                        jw6VarD = h8e.D();
                    } else {
                        sr9Var5 = sr9Var4;
                        z5 = z4;
                        et5Var5 = et5Var4;
                        str4 = str2;
                        jw6VarD = jw6Var2;
                    }
                }
                uu5Var.s();
                z6 = yd9Var instanceof td9;
                fy4Var = fy4.f;
                ey4Var = ey4.f;
                if (z6) {
                    zr4Var = ey4Var;
                } else if (yd9Var instanceof wd9) {
                    zr4Var = hy4.f;
                } else if (yd9Var instanceof ud9) {
                    zr4Var = fy4Var;
                } else if (yd9Var instanceof vd9) {
                    zr4Var = gy4.f;
                } else {
                    if (yd9Var instanceof xd9) {
                    }
                    zr4Var = dy4.f;
                }
                if (yd9Var != null) {
                    yd9Var2 = null;
                } else {
                    yd9Var2 = null;
                }
                if (yd9Var2 == null) {
                    uu5Var.i0(-496019461);
                } else {
                    uu5Var.i0(1923662022);
                    strT = ck7.T(yd9Var2, uu5Var);
                }
                uu5Var.r(false);
                cy4VarG = G(zr4Var, strT, uu5Var);
                if (str4 != null) {
                    jw6 jw6Var9 = cy4VarG.a;
                    long j7 = cy4VarG.b;
                    String str119 = cy4VarG.c;
                    String str1110 = cy4VarG.d;
                    String str1111 = cy4VarG.e;
                    String str1112 = cy4VarG.f;
                    boolean z14 = cy4VarG.g;
                    jw6Var9.getClass();
                    str119.getClass();
                    str1110.getClass();
                    str1111.getClass();
                    str1112.getClass();
                    cy4Var = new cy4(jw6Var9, j7, str119, str1110, str1111, str1112, z14, str4);
                } else {
                    cy4Var = cy4VarG;
                }
                if (z5 != 0) {
                    z7 = false;
                } else {
                    z7 = false;
                }
                d(cy4Var, et5Var3, et5Var5, z7, sr9Var5, jw6VarD, uu5Var, ((i6 >> 6) & 458752) | (i6 & 112) | ((i6 >> 3) & 896) | ((i6 << 6) & 57344), 0);
                z3 = z5;
                sr9Var3 = sr9Var5;
                str3 = str4;
            } else {
                uu5Var.b0();
                sr9Var3 = sr9Var2;
                et5Var5 = et5Var4;
                str3 = str2;
                jw6VarD = jw6Var2;
                z3 = z;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new wr1(yd9Var, et5Var, sr9Var3, et5Var5, z3, str3, jw6VarD, i, i2);
            }
        }
        i3 |= 3072;
        et5Var4 = et5Var2;
        i6 = i3 | 24576;
        i7 = i2 & 32;
        if (i7 != 0) {
            i6 = 221184 | i3;
        } else if ((196608 & i) == 0) {
            if (uu5Var.h(z)) {
                i8 = 131072;
            } else {
                i8 = 65536;
            }
            i6 |= i8;
        }
        i9 = i2 & 64;
        if (i9 != 0) {
            if ((1572864 & i) == 0) {
                str2 = str;
                if (uu5Var.g(str2)) {
                    i10 = 1048576;
                } else {
                    i10 = 524288;
                }
                i6 |= i10;
            }
            if ((12582912 & i) == 0) {
                if ((i2 & 128) == 0) {
                    jw6Var2 = jw6Var;
                    if (uu5Var.g(jw6Var2)) {
                    }
                    i6 |= i12;
                } else {
                    jw6Var2 = jw6Var;
                }
                i6 |= i12;
            } else {
                jw6Var2 = jw6Var;
            }
            if ((4793491 & i6) != 4793490) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (uu5Var.Y(i6 & 1, z2)) {
                uu5Var.d0();
                strT = null;
                if ((i & 1) != 0) {
                    if (i11 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if (i4 != 0) {
                        et5Var4 = null;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    if (i9 != 0) {
                        str2 = null;
                    }
                    if ((i2 & 128) != 0) {
                        i6 &= -29360129;
                        sr9Var5 = sr9Var4;
                        z5 = z4;
                        et5Var5 = et5Var4;
                        str4 = str2;
                        jw6VarD = h8e.D();
                    } else {
                        sr9Var5 = sr9Var4;
                        z5 = z4;
                        et5Var5 = et5Var4;
                        str4 = str2;
                        jw6VarD = jw6Var2;
                    }
                } else {
                    if (i11 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if (i4 != 0) {
                        et5Var4 = null;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    if (i9 != 0) {
                        str2 = null;
                    }
                    if ((i2 & 128) != 0) {
                        i6 &= -29360129;
                        sr9Var5 = sr9Var4;
                        z5 = z4;
                        et5Var5 = et5Var4;
                        str4 = str2;
                        jw6VarD = h8e.D();
                    } else {
                        sr9Var5 = sr9Var4;
                        z5 = z4;
                        et5Var5 = et5Var4;
                        str4 = str2;
                        jw6VarD = jw6Var2;
                    }
                }
                uu5Var.s();
                z6 = yd9Var instanceof td9;
                fy4Var = fy4.f;
                ey4Var = ey4.f;
                if (z6) {
                    zr4Var = ey4Var;
                } else if (yd9Var instanceof wd9) {
                    zr4Var = hy4.f;
                } else if (yd9Var instanceof ud9) {
                    zr4Var = fy4Var;
                } else if (yd9Var instanceof vd9) {
                    zr4Var = gy4.f;
                } else {
                    if (yd9Var instanceof xd9) {
                    }
                    zr4Var = dy4.f;
                }
                if (yd9Var != null) {
                    yd9Var2 = null;
                } else {
                    yd9Var2 = null;
                }
                if (yd9Var2 == null) {
                    uu5Var.i0(-496019461);
                } else {
                    uu5Var.i0(1923662022);
                    strT = ck7.T(yd9Var2, uu5Var);
                }
                uu5Var.r(false);
                cy4VarG = G(zr4Var, strT, uu5Var);
                if (str4 != null) {
                    jw6 jw6Var10 = cy4VarG.a;
                    long j8 = cy4VarG.b;
                    String str1113 = cy4VarG.c;
                    String str1114 = cy4VarG.d;
                    String str1115 = cy4VarG.e;
                    String str1116 = cy4VarG.f;
                    boolean z15 = cy4VarG.g;
                    jw6Var10.getClass();
                    str1113.getClass();
                    str1114.getClass();
                    str1115.getClass();
                    str1116.getClass();
                    cy4Var = new cy4(jw6Var10, j8, str1113, str1114, str1115, str1116, z15, str4);
                } else {
                    cy4Var = cy4VarG;
                }
                if (z5 != 0) {
                    z7 = false;
                } else {
                    z7 = false;
                }
                d(cy4Var, et5Var3, et5Var5, z7, sr9Var5, jw6VarD, uu5Var, ((i6 >> 6) & 458752) | (i6 & 112) | ((i6 >> 3) & 896) | ((i6 << 6) & 57344), 0);
                z3 = z5;
                sr9Var3 = sr9Var5;
                str3 = str4;
            } else {
                uu5Var.b0();
                sr9Var3 = sr9Var2;
                et5Var5 = et5Var4;
                str3 = str2;
                jw6VarD = jw6Var2;
                z3 = z;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new wr1(yd9Var, et5Var, sr9Var3, et5Var5, z3, str3, jw6VarD, i, i2);
            }
        }
        i6 |= 1572864;
        str2 = str;
        if ((12582912 & i) == 0) {
            if ((i2 & 128) == 0) {
                jw6Var2 = jw6Var;
                if (uu5Var.g(jw6Var2)) {
                }
                i6 |= i12;
            } else {
                jw6Var2 = jw6Var;
            }
            i6 |= i12;
        } else {
            jw6Var2 = jw6Var;
        }
        if ((4793491 & i6) != 4793490) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (uu5Var.Y(i6 & 1, z2)) {
            uu5Var.d0();
            strT = null;
            if ((i & 1) != 0) {
                if (i11 != 0) {
                    sr9Var4 = pr9.q;
                } else {
                    sr9Var4 = sr9Var2;
                }
                if (i4 != 0) {
                    et5Var4 = null;
                }
                if (i7 != 0) {
                    z4 = true;
                } else {
                    z4 = z;
                }
                if (i9 != 0) {
                    str2 = null;
                }
                if ((i2 & 128) != 0) {
                    i6 &= -29360129;
                    sr9Var5 = sr9Var4;
                    z5 = z4;
                    et5Var5 = et5Var4;
                    str4 = str2;
                    jw6VarD = h8e.D();
                } else {
                    sr9Var5 = sr9Var4;
                    z5 = z4;
                    et5Var5 = et5Var4;
                    str4 = str2;
                    jw6VarD = jw6Var2;
                }
            } else {
                if (i11 != 0) {
                    sr9Var4 = pr9.q;
                } else {
                    sr9Var4 = sr9Var2;
                }
                if (i4 != 0) {
                    et5Var4 = null;
                }
                if (i7 != 0) {
                    z4 = true;
                } else {
                    z4 = z;
                }
                if (i9 != 0) {
                    str2 = null;
                }
                if ((i2 & 128) != 0) {
                    i6 &= -29360129;
                    sr9Var5 = sr9Var4;
                    z5 = z4;
                    et5Var5 = et5Var4;
                    str4 = str2;
                    jw6VarD = h8e.D();
                } else {
                    sr9Var5 = sr9Var4;
                    z5 = z4;
                    et5Var5 = et5Var4;
                    str4 = str2;
                    jw6VarD = jw6Var2;
                }
            }
            uu5Var.s();
            z6 = yd9Var instanceof td9;
            fy4Var = fy4.f;
            ey4Var = ey4.f;
            if (z6) {
                zr4Var = ey4Var;
            } else if (yd9Var instanceof wd9) {
                zr4Var = hy4.f;
            } else if (yd9Var instanceof ud9) {
                zr4Var = fy4Var;
            } else if (yd9Var instanceof vd9) {
                zr4Var = gy4.f;
            } else {
                if (yd9Var instanceof xd9) {
                }
                zr4Var = dy4.f;
            }
            if (yd9Var != null) {
                yd9Var2 = null;
            } else {
                yd9Var2 = null;
            }
            if (yd9Var2 == null) {
                uu5Var.i0(-496019461);
            } else {
                uu5Var.i0(1923662022);
                strT = ck7.T(yd9Var2, uu5Var);
            }
            uu5Var.r(false);
            cy4VarG = G(zr4Var, strT, uu5Var);
            if (str4 != null) {
                jw6 jw6Var11 = cy4VarG.a;
                long j9 = cy4VarG.b;
                String str1117 = cy4VarG.c;
                String str1118 = cy4VarG.d;
                String str1119 = cy4VarG.e;
                String str11110 = cy4VarG.f;
                boolean z16 = cy4VarG.g;
                jw6Var11.getClass();
                str1117.getClass();
                str1118.getClass();
                str1119.getClass();
                str11110.getClass();
                cy4Var = new cy4(jw6Var11, j9, str1117, str1118, str1119, str11110, z16, str4);
            } else {
                cy4Var = cy4VarG;
            }
            if (z5 != 0) {
                z7 = false;
            } else {
                z7 = false;
            }
            d(cy4Var, et5Var3, et5Var5, z7, sr9Var5, jw6VarD, uu5Var, ((i6 >> 6) & 458752) | (i6 & 112) | ((i6 >> 3) & 896) | ((i6 << 6) & 57344), 0);
            z3 = z5;
            sr9Var3 = sr9Var5;
            str3 = str4;
        } else {
            uu5Var.b0();
            sr9Var3 = sr9Var2;
            et5Var5 = et5Var4;
            str3 = str2;
            jw6VarD = jw6Var2;
            z3 = z;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new wr1(yd9Var, et5Var, sr9Var3, et5Var5, z3, str3, jw6VarD, i, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:68:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:75:0x011b  */
    /* JADX WARN: Code duplicated, block: B:76:0x0121  */
    /* JADX WARN: Code duplicated, block: B:79:0x0162  */
    /* JADX WARN: Code duplicated, block: B:80:0x016c  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void d(cy4 cy4Var, et5 et5Var, et5 et5Var2, boolean z, sr9 sr9Var, jw6 jw6Var, uu5 uu5Var, int i, int i2) {
        int i3;
        Object obj;
        boolean z2;
        jw6 jw6Var2;
        jw6 jw6VarD;
        Boolean bool;
        boolean zBooleanValue;
        Object objT;
        Object obj2;
        e4a e4aVar;
        boolean zH;
        Object objT2;
        ja3 ja3Var;
        Object objT3;
        byte b2;
        uu5Var.k0(-245635833);
        if ((i & 6) == 0) {
            i3 = (uu5Var.g(cy4Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= uu5Var.i(et5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            obj = et5Var2;
            i3 |= uu5Var.i(obj) ? 256 : 128;
        } else {
            obj = et5Var2;
        }
        if ((i & 3072) == 0) {
            z2 = z;
            i3 |= uu5Var.h(z2) ? 2048 : 1024;
        } else {
            z2 = z;
        }
        if ((i & 24576) == 0) {
            i3 |= uu5Var.g(sr9Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            if ((i2 & 32) == 0) {
                jw6Var2 = jw6Var;
                int i4 = uu5Var.g(jw6Var2) ? 131072 : 65536;
                i3 |= i4;
            } else {
                jw6Var2 = jw6Var;
            }
            i3 |= i4;
        } else {
            jw6Var2 = jw6Var;
        }
        if (uu5Var.Y(i3 & 1, (74899 & i3) != 74898)) {
            uu5Var.d0();
            if ((i & 1) == 0 || uu5Var.D()) {
                if ((i2 & 32) != 0) {
                    jw6VarD = h8e.D();
                }
                uu5Var.s();
                bool = (Boolean) uu5Var.k(e37.a);
                zBooleanValue = bool.booleanValue();
                objT = uu5Var.T();
                obj2 = a13.a;
                if (objT == obj2) {
                    objT = tl8.B(bool);
                    uu5Var.t0(objT);
                }
                e4aVar = (e4a) objT;
                zH = uu5Var.h(zBooleanValue);
                objT2 = uu5Var.T();
                ja3Var = null;
                if (zH || objT2 == obj2) {
                    objT2 = new tj1(zBooleanValue, (Object) e4aVar, ja3Var, (byte) 3);
                    uu5Var.t0(objT2);
                }
                jn4.h((ut5) objT2, uu5Var, woi.a);
                sr9 sr9VarD = ttf.d(sr9Var, 1.0f);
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
                boolean zBooleanValue2 = ((Boolean) e4aVar.getValue()).booleanValue();
                wr4 wr4VarF = qr4.f(ayc.o0(400, 0, null, 6), 0.0f, 2);
                tji tjiVarO0 = ayc.o0(400, 0, ol4.a, 2);
                objT3 = uu5Var.T();
                if (objT3 == obj2) {
                    b2 = 1;
                    objT3 = new fw4(b2);
                    uu5Var.t0(objT3);
                } else {
                    b2 = 1;
                }
                ul8.d(zBooleanValue2, null, wr4VarF.a(qr4.n(tjiVarO0, (gt5) objT3)), null, null, ul8.N(1938407529, new wg2((Object) cy4Var, (Object) et5Var, z2, obj, (Object) jw6VarD, (byte) 2), uu5Var), uu5Var, 196608, 26);
                uu5Var.r(b2);
                jw6Var2 = jw6VarD;
            } else {
                uu5Var.b0();
            }
            jw6VarD = jw6Var2;
            uu5Var.s();
            bool = (Boolean) uu5Var.k(e37.a);
            zBooleanValue = bool.booleanValue();
            objT = uu5Var.T();
            obj2 = a13.a;
            if (objT == obj2) {
                objT = tl8.B(bool);
                uu5Var.t0(objT);
            }
            e4aVar = (e4a) objT;
            zH = uu5Var.h(zBooleanValue);
            objT2 = uu5Var.T();
            ja3Var = null;
            if (zH) {
                objT2 = new tj1(zBooleanValue, (Object) e4aVar, ja3Var, (byte) 3);
                uu5Var.t0(objT2);
            } else {
                objT2 = new tj1(zBooleanValue, (Object) e4aVar, ja3Var, (byte) 3);
                uu5Var.t0(objT2);
            }
            jn4.h((ut5) objT2, uu5Var, woi.a);
            sr9 sr9VarD2 = ttf.d(sr9Var, 1.0f);
            wa9 wa9VarC2 = tn1.c(xe8.y, false);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarD2);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, wa9VarC2);
            tl8.P(akd.x, uu5Var, scbVarM2);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode2));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF1);
            boolean zBooleanValue3 = ((Boolean) e4aVar.getValue()).booleanValue();
            wr4 wr4VarF2 = qr4.f(ayc.o0(400, 0, null, 6), 0.0f, 2);
            tji tjiVarO1 = ayc.o0(400, 0, ol4.a, 2);
            objT3 = uu5Var.T();
            if (objT3 == obj2) {
                b2 = 1;
                objT3 = new fw4(b2);
                uu5Var.t0(objT3);
            } else {
                b2 = 1;
            }
            ul8.d(zBooleanValue3, null, wr4VarF2.a(qr4.n(tjiVarO1, (gt5) objT3)), null, null, ul8.N(1938407529, new wg2((Object) cy4Var, (Object) et5Var, z2, obj, (Object) jw6VarD, (byte) 2), uu5Var), uu5Var, 196608, 26);
            uu5Var.r(b2);
            jw6Var2 = jw6VarD;
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new bh2(cy4Var, et5Var, et5Var2, z, sr9Var, jw6Var2, i, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0054  */
    /* JADX WARN: Code duplicated, block: B:28:0x0056  */
    /* JADX WARN: Code duplicated, block: B:31:0x005f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0063  */
    /* JADX WARN: Code duplicated, block: B:34:0x0065  */
    /* JADX WARN: Code duplicated, block: B:36:0x0068  */
    /* JADX WARN: Code duplicated, block: B:37:0x006b  */
    /* JADX WARN: Code duplicated, block: B:40:0x0071  */
    /* JADX WARN: Code duplicated, block: B:41:0x0073  */
    /* JADX WARN: Code duplicated, block: B:45:0x007e  */
    /* JADX WARN: Code duplicated, block: B:48:0x008c  */
    /* JADX WARN: Code duplicated, block: B:49:0x008e  */
    /* JADX WARN: Code duplicated, block: B:53:0x0097  */
    /* JADX WARN: Code duplicated, block: B:57:0x00af  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:61:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:64:0x0132  */
    /* JADX WARN: Code duplicated, block: B:65:0x0136  */
    /* JADX WARN: Code duplicated, block: B:68:0x0144  */
    /* JADX WARN: Code duplicated, block: B:70:0x0154  */
    /* JADX WARN: Code duplicated, block: B:74:0x0168  */
    /* JADX WARN: Code duplicated, block: B:77:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:79:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:80:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:83:0x0232  */
    /* JADX WARN: Code duplicated, block: B:85:0x0245  */
    /* JADX WARN: Code duplicated, block: B:88:0x0250  */
    /* JADX WARN: Code duplicated, block: B:90:? A[RETURN, SYNTHETIC] */
    public static final void e(final String str, sr9 sr9Var, int i, uu5 uu5Var, final int i2, final int i3) {
        sr9 sr9Var2;
        int i4;
        int i5;
        byte b2;
        boolean z;
        final sr9 sr9Var3;
        final int i6;
        f0d f0dVarW;
        sr9 sr9VarQ;
        sr9 sr9Var4;
        int i7;
        int i8;
        boolean z2;
        Object objT;
        e4a e4aVar;
        boolean z3;
        Object objT2;
        e4a e4aVar2;
        boolean zG;
        Object objT3;
        et5 et5Var;
        zk4 zk4Var;
        int i9;
        boolean zG2;
        Object objT4;
        int i10;
        uu5 uu5Var2 = uu5Var;
        str.getClass();
        uu5Var2.k0(344453155);
        int i11 = (uu5Var2.g(str) ? 4 : 2) | i2;
        int i12 = i3 & 2;
        if (i12 != 0) {
            i4 = i11 | 48;
            sr9Var2 = sr9Var;
        } else {
            sr9Var2 = sr9Var;
            i4 = i11 | (uu5Var2.g(sr9Var2) ? 32 : 16);
        }
        int i13 = i3 & 4;
        if (i13 == 0) {
            if ((i2 & 384) == 0) {
                i5 = i;
                i4 |= uu5Var2.e(i5) ? 256 : 128;
            }
            b2 = 0;
            if ((i4 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var2.Y(i4 & 1, z)) {
                sr9VarQ = pr9.q;
                if (i12 != 0) {
                    sr9Var4 = sr9VarQ;
                } else {
                    sr9Var4 = sr9Var2;
                }
                if (i13 != 0) {
                    i7 = 4;
                } else {
                    i7 = i5;
                }
                i8 = i4 & 14;
                if (i8 == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objT = uu5Var2.T();
                jy1 jy1Var = a13.a;
                if (z2 || objT == jy1Var) {
                    objT = tl8.B(Boolean.FALSE);
                    uu5Var2.t0(objT);
                }
                e4aVar = (e4a) objT;
                if (i8 == 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objT2 = uu5Var2.T();
                if (z3 || objT2 == jy1Var) {
                    objT2 = tl8.B(Boolean.FALSE);
                    uu5Var2.t0(objT2);
                }
                e4aVar2 = (e4a) objT2;
                zG = uu5Var2.g(e4aVar);
                objT3 = uu5Var2.T();
                if (zG || objT3 == jy1Var) {
                    objT3 = new l94(e4aVar, (byte) 20);
                    uu5Var2.t0(objT3);
                }
                et5Var = (et5) objT3;
                sr9 sr9VarE = bv3.e(sr9Var4, null, 3);
                bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
                int iHashCode = Long.hashCode(uu5Var2.U);
                scb scbVarM = uu5Var2.m();
                sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarE);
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
                zk4Var = sl8.a;
                t5h t5hVar = ((pl8) uu5Var2.k(zk4Var)).b.k;
                long jC = wl2.c(0.85f, ((pl8) uu5Var2.k(zk4Var)).a.q);
                if (((Boolean) e4aVar.getValue()).booleanValue()) {
                    i9 = Integer.MAX_VALUE;
                } else {
                    i9 = i7;
                }
                if (((Boolean) e4aVar2.getValue()).booleanValue()) {
                    sr9VarQ = ayc.q(sr9VarQ, false, null, null, et5Var, 15);
                }
                zG2 = uu5Var2.g(e4aVar) | uu5Var2.g(e4aVar2);
                objT4 = uu5Var2.T();
                if (zG2 || objT4 == jy1Var) {
                    objT4 = new j15(e4aVar, e4aVar2, b2);
                    uu5Var2.t0(objT4);
                }
                sr9 sr9Var5 = sr9Var4;
                r4h.b(str, sr9VarQ, jC, null, 0L, null, null, 0L, null, null, 0L, 2, false, i9, 0, (gt5) objT4, t5hVar, uu5Var2, i8, 384, 45048);
                uu5Var2 = uu5Var2;
                if (((Boolean) e4aVar2.getValue()).booleanValue()) {
                    uu5Var2.i0(-1033754801);
                    if (((Boolean) e4aVar.getValue()).booleanValue()) {
                        i10 = R.string.less;
                    } else {
                        i10 = R.string.more;
                    }
                    r4h.b(ual.d0(i10, uu5Var2), leg.H0(ayc.q(sr9VarQ, false, null, null, et5Var, 15), 0.0f, 4.0f, 1), ((hc2) uu5Var2.k(p6h.g)).i, null, 0L, null, po5.z, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.m, uu5Var, 1572864, 0, 131000);
                    uu5Var2 = uu5Var;
                    uu5Var2.r(false);
                } else {
                    uu5Var2.i0(-1033350871);
                    uu5Var2.r(false);
                }
                uu5Var2.r(true);
                i6 = i7;
                sr9Var3 = sr9Var5;
            } else {
                uu5Var2.b0();
                sr9Var3 = sr9Var2;
                i6 = i5;
            }
            f0dVarW = uu5Var2.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: k15
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        dr4.e(str, sr9Var3, i6, (uu5) obj, nal.K(i2 | 1), i3);
                        return woi.a;
                    }
                };
            }
        }
        i4 |= 384;
        i5 = i;
        b2 = 0;
        if ((i4 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (uu5Var2.Y(i4 & 1, z)) {
            sr9VarQ = pr9.q;
            if (i12 != 0) {
                sr9Var4 = sr9VarQ;
            } else {
                sr9Var4 = sr9Var2;
            }
            if (i13 != 0) {
                i7 = 4;
            } else {
                i7 = i5;
            }
            i8 = i4 & 14;
            if (i8 == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            objT = uu5Var2.T();
            jy1 jy1Var2 = a13.a;
            if (z2) {
                objT = tl8.B(Boolean.FALSE);
                uu5Var2.t0(objT);
            } else {
                objT = tl8.B(Boolean.FALSE);
                uu5Var2.t0(objT);
            }
            e4aVar = (e4a) objT;
            if (i8 == 4) {
                z3 = true;
            } else {
                z3 = false;
            }
            objT2 = uu5Var2.T();
            if (z3) {
                objT2 = tl8.B(Boolean.FALSE);
                uu5Var2.t0(objT2);
            } else {
                objT2 = tl8.B(Boolean.FALSE);
                uu5Var2.t0(objT2);
            }
            e4aVar2 = (e4a) objT2;
            zG = uu5Var2.g(e4aVar);
            objT3 = uu5Var2.T();
            if (zG) {
                objT3 = new l94(e4aVar, (byte) 20);
                uu5Var2.t0(objT3);
            } else {
                objT3 = new l94(e4aVar, (byte) 20);
                uu5Var2.t0(objT3);
            }
            et5Var = (et5) objT3;
            sr9 sr9VarE2 = bv3.e(sr9Var4, null, 3);
            bo2 bo2VarA2 = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarE2);
            u03.d.getClass();
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(ci7.l0);
            } else {
                uu5Var2.w0();
            }
            tl8.P(akd.y, uu5Var2, bo2VarA2);
            tl8.P(akd.x, uu5Var2, scbVarM2);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode2));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF1);
            zk4Var = sl8.a;
            t5h t5hVar2 = ((pl8) uu5Var2.k(zk4Var)).b.k;
            long jC2 = wl2.c(0.85f, ((pl8) uu5Var2.k(zk4Var)).a.q);
            if (((Boolean) e4aVar.getValue()).booleanValue()) {
                i9 = Integer.MAX_VALUE;
            } else {
                i9 = i7;
            }
            if (((Boolean) e4aVar2.getValue()).booleanValue()) {
                sr9VarQ = ayc.q(sr9VarQ, false, null, null, et5Var, 15);
            }
            zG2 = uu5Var2.g(e4aVar) | uu5Var2.g(e4aVar2);
            objT4 = uu5Var2.T();
            if (zG2) {
                objT4 = new j15(e4aVar, e4aVar2, b2);
                uu5Var2.t0(objT4);
            } else {
                objT4 = new j15(e4aVar, e4aVar2, b2);
                uu5Var2.t0(objT4);
            }
            sr9 sr9Var6 = sr9Var4;
            r4h.b(str, sr9VarQ, jC2, null, 0L, null, null, 0L, null, null, 0L, 2, false, i9, 0, (gt5) objT4, t5hVar2, uu5Var2, i8, 384, 45048);
            uu5Var2 = uu5Var2;
            if (((Boolean) e4aVar2.getValue()).booleanValue()) {
                uu5Var2.i0(-1033754801);
                if (((Boolean) e4aVar.getValue()).booleanValue()) {
                    i10 = R.string.less;
                } else {
                    i10 = R.string.more;
                }
                r4h.b(ual.d0(i10, uu5Var2), leg.H0(ayc.q(sr9VarQ, false, null, null, et5Var, 15), 0.0f, 4.0f, 1), ((hc2) uu5Var2.k(p6h.g)).i, null, 0L, null, po5.z, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.m, uu5Var, 1572864, 0, 131000);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(-1033350871);
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
            i6 = i7;
            sr9Var3 = sr9Var6;
        } else {
            uu5Var2.b0();
            sr9Var3 = sr9Var2;
            i6 = i5;
        }
        f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: k15
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    dr4.e(str, sr9Var3, i6, (uu5) obj, nal.K(i2 | 1), i3);
                    return woi.a;
                }
            };
        }
    }

    public static final void f(int i, final et5 et5Var, final et5 et5Var2, uu5 uu5Var, sr9 sr9Var) {
        sr9 sr9Var2;
        f0d f0dVarW;
        uf ufVar;
        float f;
        Object obj;
        Object obj2;
        Object obj3;
        uu5Var.k0(-1354527160);
        int i2 = i | (uu5Var.g(sr9Var) ? 4 : 2) | (uu5Var.i(et5Var) ? 32 : 16) | (uu5Var.i(et5Var2) ? 256 : 128);
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            final y95 y95Var = (y95) uu5Var.k(p6h.h);
            if (y95Var == null) {
                f0dVarW = uu5Var.w();
                if (f0dVarW == null) {
                    return;
                } else {
                    ufVar = new uf(sr9Var, et5Var, et5Var2, i, (byte) 1);
                }
            } else {
                String str = y95Var.a;
                final rt6 rt6VarI = zr4.I(w95.d(y95Var.e), uu5Var);
                boolean zG = uu5Var.g(str);
                Object objT = uu5Var.T();
                Object obj4 = a13.a;
                if (zG || objT == obj4) {
                    n1d n1dVar = new n1d();
                    long jCharAt = 7;
                    for (int i3 = 0; i3 < str.length(); i3++) {
                        jCharAt = ((jCharAt * 31) + ((long) str.charAt(i3))) & 2147483647L;
                    }
                    f = 0.5f;
                    n1dVar.q = jCharAt;
                    int i4 = y95Var.g;
                    ArrayList arrayList = new ArrayList(i4);
                    int i5 = 0;
                    while (i5 < i4) {
                        n1d n1dVar2 = n1dVar;
                        float fPow = (float) Math.pow(ihk.c(n1dVar), 2.200000047683716d);
                        int i6 = i5;
                        arrayList.add(new l95(1.0f - (((float) Math.pow(ihk.c(n1dVar2), 1.600000023841858d)) * 0.66f), (((float) Math.pow(ihk.c(n1dVar2), 1.2000000476837158d)) * 0.84f) + 0.05f, (30.0f * fPow) + 11.0f, (ihk.c(n1dVar2) * 0.06f) + (0.34f - (0.16f * fPow)), (ihk.c(n1dVar2) - 0.5f) * 2.0f * y95Var.h, ihk.c(n1dVar2) * 0.45f, (ihk.c(n1dVar2) - 0.5f) * 0.1f, fPow, ((5.0f * fPow) + (i5 * 2.399963f)) % 6.2831855f, i6));
                        i5 = i6 + 1;
                        obj4 = obj4;
                        n1dVar = n1dVar2;
                    }
                    obj = obj4;
                    uu5Var.t0(arrayList);
                    obj2 = arrayList;
                } else {
                    obj = obj4;
                    f = 0.5f;
                    obj2 = objT;
                }
                final List list = (List) obj2;
                boolean z = ((hc2) uu5Var.k(p6h.g)).l;
                final long j = ((pl8) uu5Var.k(sl8.a)).a.a;
                final long jG = z ? rn3.G(j, -4294967296L, f) : j;
                boolean zF = uu5Var.f(jG);
                Object objT2 = uu5Var.T();
                if (zF || objT2 == obj) {
                    objT2 = new yi1(5, jG);
                    uu5Var.t0(objT2);
                }
                final dm2 dm2Var = (dm2) objT2;
                final boolean z2 = uu5Var.k(x13.j) == eh7.t;
                final b4b b4bVarA = bs.A(uu5Var);
                Object objT3 = uu5Var.T();
                if (objT3 == obj) {
                    objT3 = new fw4((byte) 13);
                    uu5Var.t0(objT3);
                }
                sr9Var2 = sr9Var;
                sr9 sr9VarA = a8e.a(sr9Var2, (gt5) objT3);
                boolean zG2 = ((i2 & 112) == 32) | uu5Var.g(b4bVarA) | ((i2 & 896) == 256) | uu5Var.i(list) | uu5Var.i(y95Var) | uu5Var.h(z2) | uu5Var.f(j) | uu5Var.f(jG) | uu5Var.i(rt6VarI) | uu5Var.g(dm2Var);
                Object objT4 = uu5Var.T();
                if (zG2 || objT4 == obj) {
                    obj3 = new gt5() { // from class: k95
                        @Override // defpackage.gt5
                        public final Object j(Object obj5) {
                            float f2;
                            float fMin;
                            float fSin;
                            float f3;
                            float fC;
                            ph4 ph4Var = (ph4) obj5;
                            ph4Var.getClass();
                            float fFloatValue = ((Number) et5Var.b()).floatValue();
                            float fFloatValue2 = ((Number) b4bVarA.getValue()).floatValue();
                            if (fFloatValue > 0.0f && fFloatValue2 >= 0.0f) {
                                float fY0 = ph4Var.y0(18.0f) * ((Number) et5Var2.b()).floatValue();
                                for (l95 l95Var : list) {
                                    l95Var.getClass();
                                    float f4 = l95Var.h;
                                    float f5 = l95Var.b;
                                    float f6 = l95Var.g;
                                    float f7 = l95Var.i;
                                    float f8 = l95Var.f;
                                    y95 y95Var2 = y95Var;
                                    float f9 = y95Var2.i;
                                    m95 m95Var = y95Var2.f;
                                    boolean z3 = m95Var == m95.u;
                                    float f10 = 6.0f;
                                    float fT = zsk.t((zsk.t(fFloatValue2 / 6.0f, 0.0f, 1.0f) - f8) / 0.55f, 0.0f, 1.0f);
                                    float f11 = fFloatValue;
                                    float fPow2 = 1.0f - (1.0f - ((float) Math.pow(1.0f - fT, 3.0d)));
                                    float f12 = 1.15f * fPow2;
                                    float fT2 = zsk.t((fFloatValue2 - (f8 * 1.2f)) / 1.4f, 0.0f, 1.0f);
                                    if (z3) {
                                        fMin = ihk.p(fT2);
                                        f10 = 2.0f;
                                        f2 = 2.0f;
                                    } else {
                                        f2 = 2.0f;
                                        fMin = Math.min(1.0f, fT * 4.0f);
                                    }
                                    float f13 = fMin;
                                    float f14 = (fFloatValue2 - 20.0f) / f2;
                                    float fT3 = (1.0f - zsk.t(f14, 0.0f, 1.0f)) * ihk.p((fFloatValue2 - f10) / 1.5f);
                                    float fSin2 = ((float) Math.sin((0.9f * fFloatValue2) + f7)) * 2.5f * f4 * fT3;
                                    float f15 = fFloatValue2;
                                    float fB = b3.b((float) Math.sin((f7 * 3.0f) + (fFloatValue2 * 1.7f)), 0.18f, fT3, 1.0f);
                                    if (y95Var2.j) {
                                        int i7 = l95Var.j;
                                        float fT4 = 1.0f - (1.0f - zsk.t(f14, 0.0f, 1.0f));
                                        float f16 = i7;
                                        fSin = (fT4 * 0.85f) + ((1.0f - fT4) * ((((float) Math.sin((f16 * 1.7f) + (f15 * 9.1f))) * 0.25f * ((float) Math.sin((f16 * 2.9f) + (f15 * 5.3f)))) + 0.75f));
                                    } else {
                                        fSin = 1.0f;
                                    }
                                    float fB2 = l95Var.a;
                                    if (!z3) {
                                        fB2 = b3.b(f6, (float) Math.sin(3.1415927f * fT * f2), fPow2, fB2);
                                    }
                                    float f17 = z3 ? f5 : m95Var == m95.q ? f5 - f12 : f5 + f12;
                                    float f18 = l95Var.d * f13 * fB;
                                    float f19 = l95Var.e;
                                    if (!z3) {
                                        f19 += fPow2 * 40.0f * (f6 < 0.0f ? -1.0f : 1.0f);
                                    }
                                    float f20 = f19;
                                    float f21 = ((f4 * 0.4f) + 0.6f) * f9 * fSin * f13;
                                    if (z3) {
                                        f3 = 1.0f;
                                        fC = lra.c(1.0f, (float) Math.pow(1.0f - fT2, 3.0d), 0.6f, 0.4f);
                                    } else {
                                        f3 = 1.0f;
                                        fC = 1.0f;
                                    }
                                    float fY1 = ph4Var.y0(l95Var.c + 0.0f) * fC;
                                    if (z2) {
                                        fB2 = f3 - fB2;
                                    }
                                    float fIntBitsToFloat = Float.intBitsToFloat((int) (ph4Var.i() >> 32)) * fB2;
                                    float fY2 = (ph4Var.y0(fSin2 + 0.0f) + (Float.intBitsToFloat((int) (ph4Var.i() & 4294967295L)) * f17)) - (fY0 * f4);
                                    if (f9 >= 0.5f && f21 > 0.02f) {
                                        float f22 = fY1 * 1.5f;
                                        ph4.C0(ph4Var, new xpc(bn1.O(new wl2(wl2.c(f21 * 0.55f * f11, j)), new wl2(0L)), null, (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fY2)) & 4294967295L), f22), f22, (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fY2)) & 4294967295L), null, 120);
                                    }
                                    if (f4 < 0.4f) {
                                        w95.b(ph4Var, fIntBitsToFloat, fY2, fY1, jG, f18 * f11);
                                    } else {
                                        w95.c(ph4Var, rt6VarI, fIntBitsToFloat, fY2, fY1, f20, f18 * f11, dm2Var);
                                    }
                                    fY0 = fY0;
                                    fFloatValue = f11;
                                    fFloatValue2 = f15;
                                }
                            }
                            return woi.a;
                        }
                    };
                    uu5Var.t0(obj3);
                } else {
                    obj3 = objT4;
                }
                bn1.a(sr9VarA, (gt5) obj3, uu5Var, 0);
            }
            f0dVarW.d = ufVar;
        }
        sr9Var2 = sr9Var;
        uu5Var.b0();
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            ufVar = new uf(sr9Var2, et5Var, et5Var2, i, (byte) 2);
            f0dVarW.d = ufVar;
        }
    }

    public static int g(int i, int i2, List list) {
        if (list.isEmpty()) {
            return 0;
        }
        int iMin = Math.min((list.size() - 1) * i2, i);
        int size = list.size();
        int iMax = 0;
        float f = 0.0f;
        for (int i3 = 0; i3 < size; i3++) {
            sa9 sa9Var = (sa9) list.get(i3);
            float fT0 = leg.t0(leg.s0(sa9Var));
            if (fT0 == 0.0f) {
                int iMin2 = Math.min(sa9Var.D(Integer.MAX_VALUE), i == Integer.MAX_VALUE ? Integer.MAX_VALUE : i - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, sa9Var.d(iMin2));
            } else if (fT0 > 0.0f) {
                f += fT0;
            }
        }
        int iRound = f == 0.0f ? 0 : i == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(i - iMin, 0) / f);
        int size2 = list.size();
        for (int i4 = 0; i4 < size2; i4++) {
            sa9 sa9Var2 = (sa9) list.get(i4);
            float fT1 = leg.t0(leg.s0(sa9Var2));
            if (fT1 > 0.0f) {
                iMax = Math.max(iMax, sa9Var2.d(iRound != Integer.MAX_VALUE ? Math.round(iRound * fT1) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    public static int h(int i, int i2, List list) {
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int iMax = 0;
        int i3 = 0;
        float f = 0.0f;
        for (int i4 = 0; i4 < size; i4++) {
            sa9 sa9Var = (sa9) list.get(i4);
            float fT0 = leg.t0(leg.s0(sa9Var));
            int iD = sa9Var.D(i);
            if (fT0 == 0.0f) {
                i3 += iD;
            } else if (fT0 > 0.0f) {
                f += fT0;
                iMax = Math.max(iMax, Math.round(iD / fT0));
            }
        }
        return ((list.size() - 1) * i2) + Math.round(iMax * f) + i3;
    }

    public static int i(int i, int i2, List list) {
        if (list.isEmpty()) {
            return 0;
        }
        int iMin = Math.min((list.size() - 1) * i2, i);
        int size = list.size();
        int iMax = 0;
        float f = 0.0f;
        for (int i3 = 0; i3 < size; i3++) {
            sa9 sa9Var = (sa9) list.get(i3);
            float fT0 = leg.t0(leg.s0(sa9Var));
            if (fT0 == 0.0f) {
                int iMin2 = Math.min(sa9Var.D(Integer.MAX_VALUE), i == Integer.MAX_VALUE ? Integer.MAX_VALUE : i - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, sa9Var.e0(iMin2));
            } else if (fT0 > 0.0f) {
                f += fT0;
            }
        }
        int iRound = f == 0.0f ? 0 : i == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(i - iMin, 0) / f);
        int size2 = list.size();
        for (int i4 = 0; i4 < size2; i4++) {
            sa9 sa9Var2 = (sa9) list.get(i4);
            float fT1 = leg.t0(leg.s0(sa9Var2));
            if (fT1 > 0.0f) {
                iMax = Math.max(iMax, sa9Var2.e0(iRound != Integer.MAX_VALUE ? Math.round(iRound * fT1) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    public static int j(int i, int i2, List list) {
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int iMax = 0;
        int i3 = 0;
        float f = 0.0f;
        for (int i4 = 0; i4 < size; i4++) {
            sa9 sa9Var = (sa9) list.get(i4);
            float fT0 = leg.t0(leg.s0(sa9Var));
            int iU = sa9Var.u(i);
            if (fT0 == 0.0f) {
                i3 += iU;
            } else if (fT0 > 0.0f) {
                f += fT0;
                iMax = Math.max(iMax, Math.round(iU / fT0));
            }
        }
        return ((list.size() - 1) * i2) + Math.round(iMax * f) + i3;
    }

    public static final void k(yd9 yd9Var, et5 et5Var, sr9 sr9Var, uu5 uu5Var, int i) {
        int i2;
        sr9 sr9Var2;
        String strT;
        et5 et5Var2 = et5Var;
        uu5 uu5Var2 = uu5Var;
        et5Var2.getClass();
        uu5Var2.k0(393497345);
        if ((i & 6) == 0) {
            i2 = i | (uu5Var2.g(yd9Var) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var2.i(et5Var2) ? 32 : 16;
        }
        int i3 = i2 | 384;
        if (uu5Var2.Y(i3 & 1, (i3 & 147) != 146)) {
            if (yd9Var == null) {
                uu5Var2.i0(1713778670);
                uu5Var2.r(false);
                strT = null;
            } else {
                uu5Var2.i0(193830515);
                strT = ck7.T(yd9Var, uu5Var2);
                uu5Var2.r(false);
            }
            if (strT == null) {
                strT = cg5.l(uu5Var2, 193831245, R.string.failed_to_load_more, uu5Var2, false);
            } else {
                uu5Var2.i0(193830346);
                uu5Var2.r(false);
            }
            pr9 pr9Var = pr9.q;
            sr9 sr9VarG0 = leg.G0(ttf.f(pr9Var, 1.0f), 16.0f, 12.0f);
            xhd xhdVarA = uhd.a(jn4.e, xe8.E, uu5Var2, 54);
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
            r4h.b(strT, null, ((pl8) uu5Var2.k(zk4Var)).a.w, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.l, uu5Var, 0, 0, 131066);
            uu5Var2 = uu5Var;
            ayc.k(uu5Var2, ttf.t(pr9Var, 8.0f));
            et5Var2 = et5Var;
            rpe.u(et5Var2, ttf.j(pr9Var, 32.0f, 0.0f, 2), false, new z3g(8.0f, 8.0f, 8.0f, 8.0f), null, null, qr1.a, null, ihk.t, uu5Var2, ((i3 >> 3) & 14) | 805306368, 372);
            uu5Var2.r(true);
            sr9Var2 = pr9Var;
        } else {
            uu5Var2.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new zs0(yd9Var, et5Var2, sr9Var2, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x007b  */
    /* JADX WARN: Code duplicated, block: B:45:0x007d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0086  */
    /* JADX WARN: Code duplicated, block: B:50:0x008a  */
    /* JADX WARN: Code duplicated, block: B:52:0x0090  */
    /* JADX WARN: Code duplicated, block: B:54:0x009d  */
    /* JADX WARN: Code duplicated, block: B:58:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:61:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:65:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:69:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:70:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:74:0x0105  */
    /* JADX WARN: Code duplicated, block: B:76:0x0128  */
    /* JADX WARN: Code duplicated, block: B:79:0x0132  */
    /* JADX WARN: Code duplicated, block: B:81:? A[RETURN, SYNTHETIC] */
    public static final void l(Object obj, ev6 ev6Var, String str, sr9 sr9Var, gt5 gt5Var, uu5 uu5Var, int i, int i2) {
        int i3;
        gt5 gt5Var2;
        byte b2;
        boolean z;
        gt5 gt5Var3;
        f0d f0dVarW;
        jy1 jy1Var;
        gt5 gt5Var4;
        boolean zG;
        Object objT;
        b4b b4bVar;
        boolean zI;
        Object objT2;
        sr9 sr9VarZ;
        boolean z2;
        boolean z3;
        Object objT3;
        Object objT4;
        ev6Var.getClass();
        uu5Var.k0(-1491034101);
        byte b3 = 2;
        byte b4 = 4;
        if ((i & 6) == 0) {
            i3 = (uu5Var.i(obj) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= uu5Var.i(ev6Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= uu5Var.g(str) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= uu5Var.g(sr9Var) ? 2048 : 1024;
        }
        int i4 = i2 & 16;
        if (i4 == 0) {
            if ((i & 24576) == 0) {
                gt5Var2 = gt5Var;
                i3 |= uu5Var.i(gt5Var2) ? 16384 : 8192;
            }
            b2 = 1;
            if ((i3 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var.Y(i3 & 1, z)) {
                jy1Var = a13.a;
                if (i4 != 0) {
                    objT4 = uu5Var.T();
                    if (objT4 == jy1Var) {
                        objT4 = new et6(b4);
                        uu5Var.t0(objT4);
                    }
                    gt5Var4 = (gt5) objT4;
                } else {
                    gt5Var4 = gt5Var2;
                }
                zG = uu5Var.g(obj);
                objT = uu5Var.T();
                if (zG || objT == jy1Var) {
                    objT = new b4b(0.0f);
                    uu5Var.t0(objT);
                }
                b4bVar = (b4b) objT;
                if (ev6Var.a()) {
                    uu5Var.i0(1635333427);
                    uu5Var.r(false);
                    sr9VarZ = sr9Var;
                } else {
                    uu5Var.i0(1635334422);
                    zI = uu5Var.i(ev6Var) | uu5Var.g(b4bVar);
                    objT2 = uu5Var.T();
                    if (zI || objT2 == jy1Var) {
                        objT2 = new fu6(ev6Var, b4bVar, b2);
                        uu5Var.t0(objT2);
                    }
                    sr9VarZ = ick.Z(sr9Var, (gt5) objT2);
                    uu5Var.r(false);
                }
                boolean zG2 = uu5Var.g(b4bVar);
                if ((i3 & 57344) == 16384) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z3 = zG2 | z2;
                objT3 = uu5Var.T();
                if (z3 || objT3 == jy1Var) {
                    objT3 = new fu6(gt5Var4, b4bVar, b3);
                    uu5Var.t0(objT3);
                }
                qgl.b(obj, str, sr9VarZ, (gt5) objT3, null, s73.a, uu5Var, (i3 & 14) | ((i3 >> 3) & 112), 24582, 15224);
                gt5Var3 = gt5Var4;
            } else {
                uu5Var.b0();
                gt5Var3 = gt5Var2;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new fv6(obj, ev6Var, str, sr9Var, gt5Var3, i, i2);
            }
        }
        i3 |= 24576;
        gt5Var2 = gt5Var;
        b2 = 1;
        if ((i3 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (uu5Var.Y(i3 & 1, z)) {
            jy1Var = a13.a;
            if (i4 != 0) {
                objT4 = uu5Var.T();
                if (objT4 == jy1Var) {
                    objT4 = new et6(b4);
                    uu5Var.t0(objT4);
                }
                gt5Var4 = (gt5) objT4;
            } else {
                gt5Var4 = gt5Var2;
            }
            zG = uu5Var.g(obj);
            objT = uu5Var.T();
            if (zG) {
                objT = new b4b(0.0f);
                uu5Var.t0(objT);
            } else {
                objT = new b4b(0.0f);
                uu5Var.t0(objT);
            }
            b4bVar = (b4b) objT;
            if (ev6Var.a()) {
                uu5Var.i0(1635333427);
                uu5Var.r(false);
                sr9VarZ = sr9Var;
            } else {
                uu5Var.i0(1635334422);
                zI = uu5Var.i(ev6Var) | uu5Var.g(b4bVar);
                objT2 = uu5Var.T();
                if (zI) {
                    objT2 = new fu6(ev6Var, b4bVar, b2);
                    uu5Var.t0(objT2);
                } else {
                    objT2 = new fu6(ev6Var, b4bVar, b2);
                    uu5Var.t0(objT2);
                }
                sr9VarZ = ick.Z(sr9Var, (gt5) objT2);
                uu5Var.r(false);
            }
            boolean zG3 = uu5Var.g(b4bVar);
            if ((i3 & 57344) == 16384) {
                z2 = true;
            } else {
                z2 = false;
            }
            z3 = zG3 | z2;
            objT3 = uu5Var.T();
            if (z3) {
                objT3 = new fu6(gt5Var4, b4bVar, b3);
                uu5Var.t0(objT3);
            } else {
                objT3 = new fu6(gt5Var4, b4bVar, b3);
                uu5Var.t0(objT3);
            }
            qgl.b(obj, str, sr9VarZ, (gt5) objT3, null, s73.a, uu5Var, (i3 & 14) | ((i3 >> 3) & 112), 24582, 15224);
            gt5Var3 = gt5Var4;
        } else {
            uu5Var.b0();
            gt5Var3 = gt5Var2;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new fv6(obj, ev6Var, str, sr9Var, gt5Var3, i, i2);
        }
    }

    public static int m(int i, int i2, List list) {
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int iMax = 0;
        int i3 = 0;
        float f = 0.0f;
        for (int i4 = 0; i4 < size; i4++) {
            sa9 sa9Var = (sa9) list.get(i4);
            float fT0 = leg.t0(leg.s0(sa9Var));
            int iD = sa9Var.d(i);
            if (fT0 == 0.0f) {
                i3 += iD;
            } else if (fT0 > 0.0f) {
                f += fT0;
                iMax = Math.max(iMax, Math.round(iD / fT0));
            }
        }
        return ((list.size() - 1) * i2) + Math.round(iMax * f) + i3;
    }

    public static int n(int i, int i2, List list) {
        if (list.isEmpty()) {
            return 0;
        }
        int iMin = Math.min((list.size() - 1) * i2, i);
        int size = list.size();
        int iMax = 0;
        float f = 0.0f;
        for (int i3 = 0; i3 < size; i3++) {
            sa9 sa9Var = (sa9) list.get(i3);
            float fT0 = leg.t0(leg.s0(sa9Var));
            if (fT0 == 0.0f) {
                int iMin2 = Math.min(sa9Var.d(Integer.MAX_VALUE), i == Integer.MAX_VALUE ? Integer.MAX_VALUE : i - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, sa9Var.D(iMin2));
            } else if (fT0 > 0.0f) {
                f += fT0;
            }
        }
        int iRound = f == 0.0f ? 0 : i == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(i - iMin, 0) / f);
        int size2 = list.size();
        for (int i4 = 0; i4 < size2; i4++) {
            sa9 sa9Var2 = (sa9) list.get(i4);
            float fT1 = leg.t0(leg.s0(sa9Var2));
            if (fT1 > 0.0f) {
                iMax = Math.max(iMax, sa9Var2.D(iRound != Integer.MAX_VALUE ? Math.round(iRound * fT1) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    public static int o(int i, int i2, List list) {
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int iMax = 0;
        int i3 = 0;
        float f = 0.0f;
        for (int i4 = 0; i4 < size; i4++) {
            sa9 sa9Var = (sa9) list.get(i4);
            float fT0 = leg.t0(leg.s0(sa9Var));
            int iE0 = sa9Var.e0(i);
            if (fT0 == 0.0f) {
                i3 += iE0;
            } else if (fT0 > 0.0f) {
                f += fT0;
                iMax = Math.max(iMax, Math.round(iE0 / fT0));
            }
        }
        return ((list.size() - 1) * i2) + Math.round(iMax * f) + i3;
    }

    public static int p(int i, int i2, List list) {
        if (list.isEmpty()) {
            return 0;
        }
        int iMin = Math.min((list.size() - 1) * i2, i);
        int size = list.size();
        int iMax = 0;
        float f = 0.0f;
        for (int i3 = 0; i3 < size; i3++) {
            sa9 sa9Var = (sa9) list.get(i3);
            float fT0 = leg.t0(leg.s0(sa9Var));
            if (fT0 == 0.0f) {
                int iMin2 = Math.min(sa9Var.d(Integer.MAX_VALUE), i == Integer.MAX_VALUE ? Integer.MAX_VALUE : i - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, sa9Var.u(iMin2));
            } else if (fT0 > 0.0f) {
                f += fT0;
            }
        }
        int iRound = f == 0.0f ? 0 : i == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(i - iMin, 0) / f);
        int size2 = list.size();
        for (int i4 = 0; i4 < size2; i4++) {
            sa9 sa9Var2 = (sa9) list.get(i4);
            float fT1 = leg.t0(leg.s0(sa9Var2));
            if (fT1 > 0.0f) {
                iMax = Math.max(iMax, sa9Var2.u(iRound != Integer.MAX_VALUE ? Math.round(iRound * fT1) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    public static final Long q(String str) {
        String string = str != null ? xcg.y1(str).toString() : null;
        if (string == null) {
            string = "";
        }
        if (string.length() == 0) {
            return null;
        }
        if (xcg.L0(string, 'T')) {
            gu3 gu3Var = gu3.a;
        } else {
            gu3 gu3Var2 = gu3.a;
            string = xcg.x1(10, string).concat("T12:00:00Z");
        }
        return gu3.K(string);
    }

    public static fv7 r(s96 s96Var) {
        s96Var.getClass();
        if (!(s96Var instanceof s96)) {
            qp3.c();
            return null;
        }
        ArrayList arrayList = new ArrayList(20);
        for (int i = 0; i < 20; i++) {
            arrayList.add(new wl2(wl2.c(tl8.w(0.0f, 1.0f, s96Var.a.b((i * 1.0f) / 19.0f)), -280379760050176L)));
        }
        return new fv7(arrayList, null, s96Var.b, s96Var.c);
    }

    public static final void s(pw7 pw7Var, np5 np5Var) {
        if (np5Var instanceof je1) {
            pw7Var.add(((je1) np5Var).a);
            return;
        }
        int i = 0;
        if (np5Var instanceof b23) {
            ArrayList arrayList = ((b23) np5Var).a;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                s(pw7Var, (pca) obj);
            }
            return;
        }
        if (np5Var instanceof q53) {
            return;
        }
        if (np5Var instanceof p2f) {
            s(pw7Var, ((p2f) np5Var).a);
            return;
        }
        if (!(np5Var instanceof dn)) {
            if (np5Var instanceof vra) {
                s(pw7Var, ((vra) np5Var).b);
                return;
            } else {
                qp3.c();
                return;
            }
        }
        dn dnVar = (dn) np5Var;
        s(pw7Var, dnVar.a);
        ArrayList arrayList2 = dnVar.b;
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            s(pw7Var, (np5) obj2);
        }
    }

    public static final ta2 t(String str, List list) {
        list.getClass();
        str.getClass();
        if (list.contains(str)) {
            return ta2.t;
        }
        return list.contains("-".concat(str)) ? ta2.u : ta2.q;
    }

    public static final Bitmap u(qt6 qt6Var, yra yraVar, List list) {
        if (qt6Var instanceof ti1) {
            Bitmap bitmap = ((ti1) qt6Var).a;
            Bitmap.Config config = bitmap.getConfig();
            if (config == null) {
                config = Bitmap.Config.ARGB_8888;
            }
            if (ze0.v0(ewi.a, config)) {
                return bitmap;
            }
        }
        return ry1.p(qgl.i(qt6Var, yraVar.a.getResources()), (Bitmap.Config) leg.q0(yraVar, ov6.b), yraVar.b, yraVar.c, (wsf) leg.q0(yraVar, mv6.b), yraVar.d == bpb.t);
    }

    public static InputConnection v(InputConnection inputConnection, EditorInfo editorInfo, f27 f27Var) {
        if (editorInfo == null) {
            vbd.s("editorInfo must be non-null");
            return null;
        }
        if (Build.VERSION.SDK_INT >= 25) {
            return new d27(inputConnection, f27Var);
        }
        return xm4.b(editorInfo).length == 0 ? inputConnection : new e27(inputConnection, f27Var);
    }

    public static hr6 w(String str) {
        JSONObject jSONObject;
        List listM1 = xcg.m1(str, new String[]{"."}, 6);
        if (listM1.size() != 3) {
            return null;
        }
        String strX = x((String) listM1.get(0));
        byte b2 = 1;
        String strX2 = x((String) listM1.get(1));
        String strX3 = x((String) listM1.get(2));
        if (strX == null || strX2 == null || strX3 == null) {
            return null;
        }
        try {
            jSONObject = new JSONObject(strX2);
        } catch (JSONException unused) {
            jSONObject = null;
        }
        if (jSONObject != null) {
            return new hr6(jSONObject, b2);
        }
        return null;
    }

    public static String x(String str) {
        try {
            byte[] bArrDecode = Base64.decode(str, 11);
            bArrDecode.getClass();
            return new String(bArrDecode, g52.a);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public static Map y(d66 d66Var) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator itB = d66Var.b();
        while (itB.hasNext()) {
            Object objA = d66Var.a(itB.next());
            Object m1dVar = linkedHashMap.get(objA);
            if (m1dVar == null && !linkedHashMap.containsKey(objA)) {
                m1dVar = new m1d();
            }
            m1d m1dVar2 = (m1d) m1dVar;
            m1dVar2.q++;
            linkedHashMap.put(objA, m1dVar2);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            entry.getClass();
            if ((entry instanceof zc7) && !(entry instanceof cd7)) {
                bki.a0("kotlin.collections.MutableMap.MutableEntry", entry);
                throw null;
            }
            entry.setValue(Integer.valueOf(((m1d) entry.getValue()).q));
        }
        return bki.g(linkedHashMap);
    }

    public static final boolean z(int i, int i2) {
        return i == i2;
    }
}
