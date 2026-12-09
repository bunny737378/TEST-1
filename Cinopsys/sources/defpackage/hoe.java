package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import com.cinopsys.movieshows.R;
import j$.time.format.DateTimeFormatter;
import j$.time.format.DecimalStyle;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes2.dex */
public abstract class hoe implements fnd {
    public static jw6 A;
    public static jw6 B;
    public static jw6 C;
    public static jw6 D;
    public static jw6 E;
    public static final fgc q = new fgc(new s1e((byte) 18));
    public static final ryf t = new ryf(0);
    public static final okb u = new okb(22);
    public static final bwj v;
    public static final bwj w;
    public static final bwj x;
    public static jw6 y;
    public static jw6 z;

    static {
        boolean z2 = false;
        v = new bwj((byte) 11, z2);
        w = new bwj((byte) 12, z2);
        x = new bwj((byte) 13, z2);
    }

    public static final BoringLayout A(CharSequence charSequence, TextPaint textPaint, int i, Layout.Alignment alignment, BoringLayout.Metrics metrics, boolean z2, TextUtils.TruncateAt truncateAt, int i2) {
        return new BoringLayout(charSequence, textPaint, i, alignment, 1.0f, 0.0f, metrics, z2, truncateAt, i2);
    }

    public static final boolean B(int i, int i2) {
        return i == i2;
    }

    public static final String C(int i) {
        if (i < 1000) {
            return String.valueOf(i);
        }
        if (i < 10000) {
            return bjb.D(xcg.A1(xcg.A1(String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(((double) i) / 1000.0d)}, 1)), '0'), '.'), "K");
        }
        if (i < 1000000) {
            return bjb.j(i / 1000, "K");
        }
        return i < 10000000 ? bjb.D(xcg.A1(xcg.A1(String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(((double) i) / 1000000.0d)}, 1)), '0'), '.'), "M") : bjb.j(i / 1000000, "M");
    }

    public static final jw6 D() {
        jw6 jw6Var = z;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Outlined.Analytics", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVar = new q6b();
        q6bVar.j(19.0f, 3.0f);
        q6bVar.f(5.0f);
        q6bVar.d(3.9f, 3.0f, 3.0f, 3.9f, 3.0f, 5.0f);
        q6bVar.o(14.0f);
        q6bVar.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        q6bVar.g(14.0f);
        q6bVar.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        q6bVar.n(5.0f);
        q6bVar.d(21.0f, 3.9f, 20.1f, 3.0f, 19.0f, 3.0f);
        q6bVar.c();
        q6bVar.j(19.0f, 19.0f);
        q6bVar.f(5.0f);
        q6bVar.n(5.0f);
        q6bVar.g(14.0f);
        q6bVar.n(19.0f);
        q6bVar.c();
        iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
        h1g h1gVar2 = new h1g(-72057594037927936L);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new x6b(7.0f, 12.0f));
        arrayList.add(new d7b(2.0f));
        arrayList.add(new j7b(5.0f));
        arrayList.add(new d7b(-2.0f));
        t6b t6bVar = t6b.c;
        arrayList.add(t6bVar);
        iw6.a(iw6Var, arrayList, 0, h1gVar2);
        h1g h1gVar3 = new h1g(-72057594037927936L);
        ArrayList arrayList2 = new ArrayList(32);
        arrayList2.add(new x6b(15.0f, 7.0f));
        arrayList2.add(new d7b(2.0f));
        arrayList2.add(new j7b(10.0f));
        arrayList2.add(new d7b(-2.0f));
        arrayList2.add(t6bVar);
        iw6.a(iw6Var, arrayList2, 0, h1gVar3);
        h1g h1gVar4 = new h1g(-72057594037927936L);
        ArrayList arrayList3 = new ArrayList(32);
        arrayList3.add(new x6b(11.0f, 14.0f));
        arrayList3.add(new d7b(2.0f));
        arrayList3.add(new j7b(3.0f));
        arrayList3.add(new d7b(-2.0f));
        arrayList3.add(t6bVar);
        iw6.a(iw6Var, arrayList3, 0, h1gVar4);
        h1g h1gVar5 = new h1g(-72057594037927936L);
        ArrayList arrayList4 = new ArrayList(32);
        arrayList4.add(new x6b(11.0f, 10.0f));
        arrayList4.add(new d7b(2.0f));
        arrayList4.add(new j7b(2.0f));
        arrayList4.add(new d7b(-2.0f));
        arrayList4.add(t6bVar);
        iw6.a(iw6Var, arrayList4, 0, h1gVar5);
        jw6 jw6VarB = iw6Var.b();
        z = jw6VarB;
        return jw6VarB;
    }

    public static final po5 E() {
        po5 po5Var = po5.t;
        return po5.v;
    }

    public static final int F(boolean z2, boolean z3) {
        if (z3 && z2) {
            return 3;
        }
        if (z2) {
            return 1;
        }
        return z3 ? 2 : 0;
    }

    public static final int G(int i, po5 po5Var) {
        po5 po5Var2 = po5.t;
        return F(po5Var.compareTo(po5.v) >= 0, i == 1);
    }

    public static final jw6 H() {
        jw6 jw6Var = A;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("AutoMirrored.Filled.ArrowBack", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVar = new q6b();
        q6bVar.j(20.0f, 11.0f);
        q6bVar.f(7.83f);
        q6bVar.i(5.59f, -5.59f);
        q6bVar.h(12.0f, 4.0f);
        q6bVar.i(-8.0f, 8.0f);
        q6bVar.i(8.0f, 8.0f);
        q6bVar.i(1.41f, -1.41f);
        q6bVar.h(7.83f, 13.0f);
        q6bVar.f(20.0f);
        q6bVar.o(-2.0f);
        q6bVar.c();
        iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        A = jw6VarB;
        return jw6VarB;
    }

    public static final jw6 I() {
        jw6 jw6Var = B;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Filled.ArrowUpward", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVarJ = b3.j(4.0f, 12.0f, 1.41f, 1.41f);
        q6bVarJ.h(11.0f, 7.83f);
        q6bVarJ.n(20.0f);
        q6bVarJ.g(2.0f);
        q6bVarJ.n(7.83f);
        q6bVarJ.i(5.58f, 5.59f);
        q6bVarJ.h(20.0f, 12.0f);
        tb2.B(q6bVarJ, -8.0f, -8.0f, -8.0f, 8.0f);
        iw6.a(iw6Var, q6bVarJ.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        B = jw6VarB;
        return jw6VarB;
    }

    public static final jw6 J() {
        jw6 jw6Var = E;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Filled.BlurOn", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVarI = tb2.i(6.0f, 13.0f);
        q6bVarI.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        q6bVarI.m(0.45f, 1.0f, 1.0f, 1.0f);
        q6bVarI.m(1.0f, -0.45f, 1.0f, -1.0f);
        q6bVarI.m(-0.45f, -1.0f, -1.0f, -1.0f);
        q6bVarI.c();
        q6bVarI.j(6.0f, 17.0f);
        q6bVarI.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        q6bVarI.m(0.45f, 1.0f, 1.0f, 1.0f);
        q6bVarI.m(1.0f, -0.45f, 1.0f, -1.0f);
        q6bVarI.m(-0.45f, -1.0f, -1.0f, -1.0f);
        q6bVarI.c();
        q6bVarI.j(6.0f, 9.0f);
        q6bVarI.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        q6bVarI.m(0.45f, 1.0f, 1.0f, 1.0f);
        q6bVarI.m(1.0f, -0.45f, 1.0f, -1.0f);
        q6bVarI.m(-0.45f, -1.0f, -1.0f, -1.0f);
        q6bVarI.c();
        q6bVarI.j(3.0f, 9.5f);
        q6bVarI.e(-0.28f, 0.0f, -0.5f, 0.22f, -0.5f, 0.5f);
        q6bVarI.m(0.22f, 0.5f, 0.5f, 0.5f);
        q6bVarI.m(0.5f, -0.22f, 0.5f, -0.5f);
        q6bVarI.m(-0.22f, -0.5f, -0.5f, -0.5f);
        q6bVarI.c();
        q6bVarI.j(6.0f, 5.0f);
        q6bVarI.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        q6bVarI.m(0.45f, 1.0f, 1.0f, 1.0f);
        q6bVarI.m(1.0f, -0.45f, 1.0f, -1.0f);
        q6bVarI.m(-0.45f, -1.0f, -1.0f, -1.0f);
        q6bVarI.c();
        q6bVarI.j(21.0f, 10.5f);
        q6bVarI.e(0.28f, 0.0f, 0.5f, -0.22f, 0.5f, -0.5f);
        q6bVarI.m(-0.22f, -0.5f, -0.5f, -0.5f);
        q6bVarI.m(-0.5f, 0.22f, -0.5f, 0.5f);
        q6bVarI.m(0.22f, 0.5f, 0.5f, 0.5f);
        q6bVarI.c();
        q6bVarI.j(14.0f, 7.0f);
        q6bVarI.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        q6bVarI.m(-0.45f, -1.0f, -1.0f, -1.0f);
        q6bVarI.m(-1.0f, 0.45f, -1.0f, 1.0f);
        q6bVarI.m(0.45f, 1.0f, 1.0f, 1.0f);
        q6bVarI.c();
        q6bVarI.j(14.0f, 3.5f);
        q6bVarI.e(0.28f, 0.0f, 0.5f, -0.22f, 0.5f, -0.5f);
        q6bVarI.m(-0.22f, -0.5f, -0.5f, -0.5f);
        q6bVarI.m(-0.5f, 0.22f, -0.5f, 0.5f);
        q6bVarI.m(0.22f, 0.5f, 0.5f, 0.5f);
        q6bVarI.c();
        q6bVarI.j(3.0f, 13.5f);
        q6bVarI.e(-0.28f, 0.0f, -0.5f, 0.22f, -0.5f, 0.5f);
        q6bVarI.m(0.22f, 0.5f, 0.5f, 0.5f);
        q6bVarI.m(0.5f, -0.22f, 0.5f, -0.5f);
        q6bVarI.m(-0.22f, -0.5f, -0.5f, -0.5f);
        q6bVarI.c();
        q6bVarI.j(10.0f, 20.5f);
        q6bVarI.e(-0.28f, 0.0f, -0.5f, 0.22f, -0.5f, 0.5f);
        q6bVarI.m(0.22f, 0.5f, 0.5f, 0.5f);
        q6bVarI.m(0.5f, -0.22f, 0.5f, -0.5f);
        q6bVarI.m(-0.22f, -0.5f, -0.5f, -0.5f);
        q6bVarI.c();
        q6bVarI.j(10.0f, 3.5f);
        q6bVarI.e(0.28f, 0.0f, 0.5f, -0.22f, 0.5f, -0.5f);
        q6bVarI.m(-0.22f, -0.5f, -0.5f, -0.5f);
        q6bVarI.m(-0.5f, 0.22f, -0.5f, 0.5f);
        q6bVarI.m(0.22f, 0.5f, 0.5f, 0.5f);
        q6bVarI.c();
        q6bVarI.j(10.0f, 7.0f);
        q6bVarI.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        q6bVarI.m(-0.45f, -1.0f, -1.0f, -1.0f);
        q6bVarI.m(-1.0f, 0.45f, -1.0f, 1.0f);
        q6bVarI.m(0.45f, 1.0f, 1.0f, 1.0f);
        q6bVarI.c();
        q6bVarI.j(10.0f, 12.5f);
        q6bVarI.e(-0.83f, 0.0f, -1.5f, 0.67f, -1.5f, 1.5f);
        q6bVarI.m(0.67f, 1.5f, 1.5f, 1.5f);
        q6bVarI.m(1.5f, -0.67f, 1.5f, -1.5f);
        q6bVarI.m(-0.67f, -1.5f, -1.5f, -1.5f);
        q6bVarI.c();
        q6bVarI.j(18.0f, 13.0f);
        q6bVarI.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        q6bVarI.m(0.45f, 1.0f, 1.0f, 1.0f);
        q6bVarI.m(1.0f, -0.45f, 1.0f, -1.0f);
        q6bVarI.m(-0.45f, -1.0f, -1.0f, -1.0f);
        q6bVarI.c();
        q6bVarI.j(18.0f, 17.0f);
        q6bVarI.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        q6bVarI.m(0.45f, 1.0f, 1.0f, 1.0f);
        q6bVarI.m(1.0f, -0.45f, 1.0f, -1.0f);
        q6bVarI.m(-0.45f, -1.0f, -1.0f, -1.0f);
        q6bVarI.c();
        q6bVarI.j(18.0f, 9.0f);
        q6bVarI.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        q6bVarI.m(0.45f, 1.0f, 1.0f, 1.0f);
        q6bVarI.m(1.0f, -0.45f, 1.0f, -1.0f);
        q6bVarI.m(-0.45f, -1.0f, -1.0f, -1.0f);
        q6bVarI.c();
        q6bVarI.j(18.0f, 5.0f);
        q6bVarI.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        q6bVarI.m(0.45f, 1.0f, 1.0f, 1.0f);
        q6bVarI.m(1.0f, -0.45f, 1.0f, -1.0f);
        q6bVarI.m(-0.45f, -1.0f, -1.0f, -1.0f);
        q6bVarI.c();
        q6bVarI.j(21.0f, 13.5f);
        q6bVarI.e(-0.28f, 0.0f, -0.5f, 0.22f, -0.5f, 0.5f);
        q6bVarI.m(0.22f, 0.5f, 0.5f, 0.5f);
        q6bVarI.m(0.5f, -0.22f, 0.5f, -0.5f);
        q6bVarI.m(-0.22f, -0.5f, -0.5f, -0.5f);
        q6bVarI.c();
        q6bVarI.j(14.0f, 17.0f);
        q6bVarI.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        q6bVarI.m(0.45f, 1.0f, 1.0f, 1.0f);
        q6bVarI.m(1.0f, -0.45f, 1.0f, -1.0f);
        q6bVarI.m(-0.45f, -1.0f, -1.0f, -1.0f);
        q6bVarI.c();
        q6bVarI.j(14.0f, 20.5f);
        q6bVarI.e(-0.28f, 0.0f, -0.5f, 0.22f, -0.5f, 0.5f);
        q6bVarI.m(0.22f, 0.5f, 0.5f, 0.5f);
        q6bVarI.m(0.5f, -0.22f, 0.5f, -0.5f);
        q6bVarI.m(-0.22f, -0.5f, -0.5f, -0.5f);
        q6bVarI.c();
        q6bVarI.j(10.0f, 8.5f);
        q6bVarI.e(-0.83f, 0.0f, -1.5f, 0.67f, -1.5f, 1.5f);
        q6bVarI.m(0.67f, 1.5f, 1.5f, 1.5f);
        q6bVarI.m(1.5f, -0.67f, 1.5f, -1.5f);
        q6bVarI.m(-0.67f, -1.5f, -1.5f, -1.5f);
        q6bVarI.c();
        q6bVarI.j(10.0f, 17.0f);
        q6bVarI.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        q6bVarI.m(0.45f, 1.0f, 1.0f, 1.0f);
        q6bVarI.m(1.0f, -0.45f, 1.0f, -1.0f);
        q6bVarI.m(-0.45f, -1.0f, -1.0f, -1.0f);
        q6bVarI.c();
        q6bVarI.j(14.0f, 12.5f);
        q6bVarI.e(-0.83f, 0.0f, -1.5f, 0.67f, -1.5f, 1.5f);
        q6bVarI.m(0.67f, 1.5f, 1.5f, 1.5f);
        q6bVarI.m(1.5f, -0.67f, 1.5f, -1.5f);
        q6bVarI.m(-0.67f, -1.5f, -1.5f, -1.5f);
        q6bVarI.c();
        q6bVarI.j(14.0f, 8.5f);
        q6bVarI.e(-0.83f, 0.0f, -1.5f, 0.67f, -1.5f, 1.5f);
        q6bVarI.m(0.67f, 1.5f, 1.5f, 1.5f);
        q6bVarI.m(1.5f, -0.67f, 1.5f, -1.5f);
        q6bVarI.m(-0.67f, -1.5f, -1.5f, -1.5f);
        q6bVarI.c();
        iw6.a(iw6Var, q6bVarI.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        E = jw6VarB;
        return jw6VarB;
    }

    public static DateTimeFormatter K(String str, Locale locale, LinkedHashMap linkedHashMap) {
        String strP = lra.p("P:", str, locale.toLanguageTag());
        Object objWithDecimalStyle = linkedHashMap.get(strP);
        if (objWithDecimalStyle == null) {
            objWithDecimalStyle = DateTimeFormatter.ofPattern(str, locale).withDecimalStyle(DecimalStyle.of(locale));
            linkedHashMap.put(strP, objWithDecimalStyle);
        }
        objWithDecimalStyle.getClass();
        return (DateTimeFormatter) objWithDecimalStyle;
    }

    public static q4 L(Locale locale) {
        q4 q4Var = q4.f;
        if (q4Var != null) {
            return q4Var;
        }
        q4 q4Var2 = new q4((byte) 1);
        q4Var2.d = BreakIterator.getWordInstance(locale);
        q4.f = q4Var2;
        return q4Var2;
    }

    public static void M() {
        boolean z2 = jw.e;
    }

    public static final sr9 N(sr9 sr9Var) {
        return sr9Var.K(new pvg(w));
    }

    public static final BoringLayout.Metrics O(CharSequence charSequence, TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic) {
        if (textDirectionHeuristic.isRtl(charSequence, 0, charSequence.length())) {
            return null;
        }
        return BoringLayout.isBoring(charSequence, textPaint, null);
    }

    public static boolean P() {
        return jw.e;
    }

    public static final String Q(qub qubVar, uu5 uu5Var) {
        int i;
        qubVar.getClass();
        int iOrdinal = qubVar.ordinal();
        if (iOrdinal == 0) {
            i = R.string.cover_rule_best;
        } else if (iOrdinal == 1) {
            i = R.string.cover_rule_last_watched;
        } else if (iOrdinal == 2) {
            i = R.string.cover_rule_last_watchlisted;
        } else if (iOrdinal == 3) {
            i = R.string.cover_rule_last_rated;
        } else {
            if (iOrdinal != 4) {
                qp3.c();
                return null;
            }
            i = R.string.cover_rule_random_watched;
        }
        return ual.d0(i, uu5Var);
    }

    public static final sr9 R(sr9 sr9Var) {
        return sr9Var.K(new pvg(x));
    }

    public static void S(EditorInfo editorInfo, InputConnection inputConnection, TextView textView) {
        if (inputConnection == null || editorInfo.hintText != null) {
            return;
        }
        for (ViewParent parent = textView.getParent(); parent instanceof View; parent = parent.getParent()) {
        }
    }

    public static void T(Bundle bundle, IBinder iBinder) {
        bundle.putBinder("KEY_WINDOW_TOKEN", iBinder);
    }

    public static final int U(int i, uu5 uu5Var) {
        tji tjiVarO0 = ayc.o0(400, 0, nl4.d, 2);
        x3g x3gVar = b00.a;
        return ((Number) b00.c(Integer.valueOf(i), ick.j, tjiVarO0, null, "animatedCount", null, uu5Var, 24576, 8).getValue()).intValue();
    }

    public static oj8 V(Object obj) {
        List list = (List) obj;
        Object obj2 = list.get(0);
        Object obj3 = list.get(1);
        d6h d6hVar = obj2 != null ? (d6h) d6h.i.c(obj2) : null;
        obj3.getClass();
        return new oj8(d6hVar, (joi) u.c(obj3));
    }

    public static List W(bkd bkdVar, oj8 oj8Var) {
        List listO;
        d6h d6hVar = (d6h) ((f4b) oj8Var.u).getValue();
        if (d6hVar != null) {
            Integer numValueOf = Integer.valueOf(d6hVar.a);
            String str = d6hVar.b;
            String str2 = d6hVar.c;
            long j = d6hVar.d;
            int i = h5h.c;
            Integer numValueOf2 = Integer.valueOf((int) (j >> 32));
            Integer numValueOf3 = Integer.valueOf((int) (j & 4294967295L));
            long j2 = d6hVar.e;
            listO = bn1.O(numValueOf, str, str2, numValueOf2, numValueOf3, Integer.valueOf((int) (j2 >> 32)), Integer.valueOf((int) (j2 & 4294967295L)), Long.valueOf(d6hVar.f));
        } else {
            listO = null;
        }
        return bn1.O(listO, u.e(bkdVar, (joi) oj8Var.t));
    }

    public static final sr9 X(sr9 sr9Var) {
        return sr9Var.K(new pvg(v));
    }

    public static final maa Y(obd obdVar) {
        wp1 wp1VarY;
        int i = obdVar.v;
        long j = obdVar.D;
        long j2 = obdVar.E;
        pa6 pa6Var = obdVar.x;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = pa6Var.iterator();
        while (true) {
            g2 g2Var = (g2) it;
            if (!g2Var.hasNext()) {
                break;
            }
            k3b k3bVar = (k3b) g2Var.next();
            String str = (String) k3bVar.q;
            String str2 = (String) k3bVar.t;
            String lowerCase = str.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            Object objU = linkedHashMap.get(lowerCase);
            if (objU == null) {
                objU = cg5.u(lowerCase, linkedHashMap);
            }
            ((List) objU).add(str2);
        }
        v9a v9aVar = new v9a(jk8.c0(linkedHashMap));
        sbd sbdVar = obdVar.y;
        return new maa(i, j, j2, v9aVar, (sbdVar == null || (wp1VarY = sbdVar.Y()) == null) ? null : new x1g(wp1VarY), obdVar);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0072  */
    /* JADX WARN: Code duplicated, block: B:26:0x008e A[LOOP:1: B:24:0x0088->B:26:0x008e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final bad Z(daa daaVar, ja3 ja3Var) {
        fx1 fx1Var;
        bm2 bm2Var;
        String str;
        bm2 bm2Var2;
        daa daaVar2;
        cad cadVar;
        ArrayList arrayList;
        String str2;
        if (ja3Var instanceof fx1) {
            fx1Var = (fx1) ja3Var;
            int i = fx1Var.w;
            if ((i & Integer.MIN_VALUE) != 0) {
                fx1Var.w = i - Integer.MIN_VALUE;
            } else {
                fx1Var = new fx1(ja3Var);
            }
        } else {
            fx1Var = new fx1(ja3Var);
        }
        Object obj = fx1Var.v;
        int i2 = fx1Var.w;
        bm2 bm2Var3 = null;
        if (i2 != 0) {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
            xt1 xt1Var = (xt1) obj;
            if (xt1Var != null) {
                int i3 = ead.a;
                cadVar = new cad(xt1Var);
                daaVar2 = null;
                bm2Var2 = null;
                str = null;
            } else {
                daaVar = null;
                bm2Var = null;
                bm2Var2 = null;
                str = null;
            }
            bm2Var3.l(str, cadVar);
            v9a v9aVar = daaVar2.c;
            arrayList = new ArrayList(20);
            for (Map.Entry entry : v9aVar.a.entrySet()) {
                str2 = (String) entry.getKey();
                for (String str3 : (List) entry.getValue()) {
                    str2.getClass();
                    str3.getClass();
                    i53.w(str2);
                    arrayList.add(str2);
                    arrayList.add(xcg.y1(str3).toString());
                }
            }
            pa6 pa6Var = new pa6((String[]) arrayList.toArray(new String[0]));
            bm2Var2.getClass();
            bm2Var2.v = i53.m(pa6Var);
            return new bad(bm2Var2);
        }
        d26.N(obj);
        bm2Var = new bm2((byte) 12);
        bm2Var.w(daaVar.a);
        str = daaVar.b;
        bm2Var2 = bm2Var;
        bm2 bm2Var4 = bm2Var;
        daaVar2 = daaVar;
        cadVar = null;
        bm2Var3 = bm2Var4;
        bm2Var3.l(str, cadVar);
        v9a v9aVar2 = daaVar2.c;
        arrayList = new ArrayList(20);
        while (r5.hasNext()) {
            str2 = (String) entry.getKey();
            while (r1.hasNext()) {
                str2.getClass();
                str3.getClass();
                i53.w(str2);
                arrayList.add(str2);
                arrayList.add(xcg.y1(str3).toString());
            }
        }
        pa6 pa6Var2 = new pa6((String[]) arrayList.toArray(new String[0]));
        bm2Var2.getClass();
        bm2Var2.v = i53.m(pa6Var2);
        return new bad(bm2Var2);
    }

    public static final void a(hw0 hw0Var, ykg ykgVar, uu5 uu5Var, int i) {
        za7 za7Var;
        e00 e00Var;
        e00 e00Var2;
        rg1 rg1Var;
        e00 e00Var3;
        e00 e00Var4;
        ykg ykgVar2 = ykgVar;
        uu5 uu5Var2 = uu5Var;
        dl6 dl6Var = qt.e;
        uu5Var2.k0(-823937141);
        int i2 = i | (uu5Var2.i(hw0Var) ? 4 : 2) | (uu5Var2.g(ykgVar2) ? 32 : 16);
        if (uu5Var2.Y(i2 & 1, (i2 & 19) != 18)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarP = ttf.p(pr9Var, 44.0f);
            rg1 rg1Var2 = xe8.u;
            wa9 wa9VarC = tn1.c(rg1Var2, false);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarP);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z2 = uu5Var2.T;
            za7 za7Var2 = ci7.l0;
            if (z2) {
                uu5Var2.l(za7Var2);
            } else {
                uu5Var2.w0();
            }
            e00 e00Var5 = akd.y;
            tl8.P(e00Var5, uu5Var2, wa9VarC);
            e00 e00Var6 = akd.x;
            tl8.P(e00Var6, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var7 = akd.z;
            tl8.P(e00Var7, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var8 = akd.w;
            tl8.P(e00Var8, uu5Var2, sr9VarF0);
            String str = hw0Var.j;
            yn1 yn1Var = yn1.a;
            if (str != null) {
                uu5Var2.i0(1078692253);
                qgl.a(hw0Var.j, null, dtk.g(yn1Var.a(ttf.p(pr9Var, 40.0f), rg1Var2), khd.a), s73.a, uu5Var2, 1572912, 1976);
                uu5Var2.r(false);
                e00Var2 = e00Var5;
                e00Var4 = e00Var6;
                e00Var3 = e00Var7;
                e00Var = e00Var8;
                za7Var = za7Var2;
                rg1Var = rg1Var2;
            } else {
                uu5Var2.i0(1078974291);
                sr9 sr9VarG = dtk.g(yn1Var.a(ttf.p(pr9Var, 40.0f), rg1Var2), khd.a);
                zk4 zk4Var = sl8.a;
                sr9 sr9VarW = v76.w(sr9VarG, wl2.c(0.1f, ((pl8) uu5Var2.k(zk4Var)).a.q), dl6Var);
                wa9 wa9VarC2 = tn1.c(xe8.y, false);
                int iHashCode2 = Long.hashCode(uu5Var2.U);
                scb scbVarM2 = uu5Var2.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarW);
                uu5Var2.m0();
                if (uu5Var2.T) {
                    za7Var = za7Var2;
                    uu5Var2.l(za7Var);
                } else {
                    za7Var = za7Var2;
                    uu5Var2.w0();
                }
                tl8.P(e00Var5, uu5Var2, wa9VarC2);
                tl8.P(e00Var6, uu5Var2, scbVarM2);
                tb2.x(iHashCode2, uu5Var2, e00Var7, uu5Var2);
                tl8.P(e00Var8, uu5Var2, sr9VarF1);
                e00Var = e00Var8;
                e00Var2 = e00Var5;
                rg1Var = rg1Var2;
                e00Var3 = e00Var7;
                e00Var4 = e00Var6;
                rs6.a(n7b.V(), null, ttf.p(pr9Var, 26.0f), ((pl8) uu5Var2.k(zk4Var)).a.s, uu5Var, 432, 0);
                uu5Var2 = uu5Var;
                uu5Var2.r(true);
                uu5Var2.r(false);
            }
            sr9 sr9VarF2 = leg.F0(v76.w(dtk.g(yn1Var.a(pr9Var, xe8.C), khd.b(6.0f)), ((pl8) uu5Var2.k(sl8.a)).a.p, dl6Var), 1.5f);
            wa9 wa9VarC3 = tn1.c(rg1Var, false);
            int iHashCode3 = Long.hashCode(uu5Var2.U);
            scb scbVarM3 = uu5Var2.m();
            sr9 sr9VarF3 = v7h.f0(uu5Var2, sr9VarF2);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var2, uu5Var2, wa9VarC3);
            tl8.P(e00Var4, uu5Var2, scbVarM3);
            tb2.x(iHashCode3, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var, uu5Var2, sr9VarF3);
            ykgVar2 = ykgVar;
            a7e.n(ykgVar2, 18.0f, uu5Var2, ((i2 >> 3) & 14) | 48);
            uu5Var2.r(true);
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new c6((Object) hw0Var, (Object) ykgVar2, i, (byte) 8);
        }
    }

    public static final long a0(long j, long j2, float f) {
        int i = (int) (j2 >> 32);
        float fIntBitsToFloat = Float.intBitsToFloat(i) + ((Float.intBitsToFloat((int) (j >> 32)) - Float.intBitsToFloat(i)) * f) + 0.0f;
        int i2 = (int) (j2 & 4294967295L);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i2) + ((Float.intBitsToFloat((int) (j & 4294967295L)) - Float.intBitsToFloat(i2)) * f) + 0.0f;
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void b(jw6 jw6Var, String str, et5 et5Var, sr9 sr9Var, et5 et5Var2, boolean z2, String str2, boolean z3, Integer num, int i, uu5 uu5Var, int i2) {
        int i3;
        uu5 uu5Var2;
        int i4;
        long jC;
        long j;
        long j2;
        uu5 uu5Var3 = uu5Var;
        jw6Var.getClass();
        str.getClass();
        et5Var.getClass();
        uu5Var3.k0(1640696412);
        int i5 = i2 | (uu5Var3.g(jw6Var) ? 4 : 2) | (uu5Var3.g(str) ? 32 : 16) | (uu5Var3.i(et5Var) ? 256 : 128) | (uu5Var3.g(sr9Var) ? 2048 : 1024) | (uu5Var3.i(et5Var2) ? 16384 : 8192) | (uu5Var3.h(z2) ? 131072 : 65536) | (uu5Var3.g(str2) ? 1048576 : 524288) | (uu5Var3.h(false) ? 8388608 : 4194304) | (uu5Var3.h(z3) ? 67108864 : 33554432) | (uu5Var3.g(num) ? 536870912 : 268435456);
        if (uu5Var3.Y(i5 & 1, ((306783379 & i5) == 306783378 && ((uu5Var3.e(i) ? (char) 4 : (char) 2) & 3) == 2) ? false : true)) {
            Object objT = uu5Var3.T();
            Object objH = objT;
            if (objT == a13.a) {
                objH = tb2.h(uu5Var3);
            }
            c3a c3aVar = (c3a) objH;
            c30 c30VarB0 = qgl.b0(c3aVar, 0.92f, uu5Var3, 54, 0);
            zz zzVarY = qgl.Y(Boolean.valueOf(z2), new tm1(14, 1.05f), uu5Var3, (i5 >> 15) & 14);
            if (z2) {
                uu5Var3.i0(1259698475);
                jC = ((hc2) uu5Var3.k(p6h.g)).j;
                i4 = 0;
                uu5Var3.r(false);
            } else {
                i4 = 0;
                uu5Var3.i0(1259763699);
                jC = wl2.c(0.4f, ((pl8) uu5Var3.k(sl8.a)).a.r);
                uu5Var3.r(false);
            }
            boolean z4 = i4;
            zz zzVarA = lsf.a(jC, ayc.o0(200, i4, null, 6), "actionCircleBgColor", uu5Var3, 432, 8);
            if (z2) {
                uu5Var3.i0(1260116169);
                j = ((hc2) uu5Var3.k(p6h.g)).k;
                uu5Var3.r(z4);
            } else {
                uu5Var3.i0(1260182571);
                j = ((pl8) uu5Var3.k(sl8.a)).a.q;
                uu5Var3.r(z4);
            }
            zz zzVarA2 = lsf.a(j, ayc.o0(200, z4 ? 1 : 0, null, 6), "actionCircleIconColor", uu5Var3, 432, 8);
            egc egcVar = sl8.a;
            zz zzVarA3 = lsf.a(((pl8) uu5Var3.k(egcVar)).a.q, ayc.o0(200, z4 ? 1 : 0, null, 6), "actionCircleLabelColor", uu5Var3, 432, 8);
            if (z2) {
                uu5Var3.i0(1260632381);
                uu5Var3.r(z4);
                j2 = 0;
            } else {
                uu5Var3.i0(1260679501);
                j2 = ((pl8) uu5Var3.k(egcVar)).a.A;
                uu5Var3.r(z4);
            }
            zz zzVarA4 = lsf.a(j2, ayc.o0(200, z4 ? 1 : 0, null, 6), "actionCircleBorderColor", uu5Var3, 432, 8);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.H, uu5Var3, 48);
            int iHashCode = Long.hashCode(uu5Var3.U);
            scb scbVarM = uu5Var3.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var3, sr9Var);
            u03.d.getClass();
            uu5Var3.m0();
            boolean z5 = uu5Var3.T;
            et5 et5Var3 = ci7.l0;
            if (z5) {
                uu5Var3.l(et5Var3);
            } else {
                uu5Var3.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var3, bo2VarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var3, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var3, numValueOf);
            tl8.K(uu5Var3);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var3, sr9VarF0);
            wa9 wa9VarC = tn1.c(xe8.w, z4);
            int iHashCode2 = Long.hashCode(uu5Var3.U);
            scb scbVarM2 = uu5Var3.m();
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF1 = v7h.f0(uu5Var3, pr9Var);
            uu5Var3.m0();
            if (uu5Var3.T) {
                uu5Var3.l(et5Var3);
            } else {
                uu5Var3.w0();
            }
            tl8.P(e00Var, uu5Var3, wa9VarC);
            tl8.P(e00Var2, uu5Var3, scbVarM2);
            tb2.x(iHashCode2, uu5Var3, e00Var3, uu5Var3);
            tl8.P(e00Var4, uu5Var3, sr9VarF1);
            float fFloatValue = ((Number) c30VarB0.t.getValue()).floatValue() * ((Number) zzVarY.getValue()).floatValue();
            sr9 sr9VarP = ttf.p(q7b.i0(pr9Var, fFloatValue, fFloatValue), 56.0f);
            jhd jhdVar = khd.a;
            sr9 sr9VarR = ayc.r(ual.d(v76.w(dtk.g(sr9VarP, jhdVar), ((wl2) zzVarA.getValue()).a, qt.e), 1.0f, ((wl2) zzVarA4.getValue()).a, jhdVar), c3aVar, sfd.a(true, 0.0f, 0L, null, 254), z3, new hgd(0), null, et5Var2, et5Var, 424);
            wa9 wa9VarC2 = tn1.c(xe8.y, false);
            int iHashCode3 = Long.hashCode(uu5Var3.U);
            scb scbVarM3 = uu5Var3.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var3, sr9VarR);
            uu5Var3.m0();
            if (uu5Var3.T) {
                uu5Var3.l(et5Var3);
            } else {
                uu5Var3.w0();
            }
            tl8.P(e00Var, uu5Var3, wa9VarC2);
            tl8.P(e00Var2, uu5Var3, scbVarM3);
            tb2.x(iHashCode3, uu5Var3, e00Var3, uu5Var3);
            tl8.P(e00Var4, uu5Var3, sr9VarF2);
            int i6 = i5 >> 12;
            int i7 = ((i5 >> 21) & 14) | (i6 & 112) | (i6 & 896);
            int i8 = i5 << 9;
            d(z2, str2, jw6Var, str, ((wl2) zzVarA2.getValue()).a, uu5Var3, i7 | (i8 & 7168) | (i8 & 57344));
            uu5Var3.r(true);
            if (num == null || num.intValue() <= 0) {
                uu5Var3.i0(1741612458);
                uu5Var3.r(false);
            } else {
                uu5Var3.i0(1741429868);
                o(48, uu5Var3, tl8.F(pr9Var, 4.0f, -4.0f), C(num.intValue()));
                uu5Var3.r(false);
            }
            b3.t(uu5Var3, true, pr9Var, 4.0f, uu5Var3);
            i3 = i;
            r4h.b(str, ttf.f(ttf.v(pr9Var, 0.0f, 64.0f, 1), 1.0f), ((wl2) zzVarA3.getValue()).a, null, 0L, null, z2 ? po5.y : po5.x, 0L, null, new xyg(3), 0L, 2, false, 2, zsk.u(i3, 1, 2), null, x(uu5Var3), uu5Var, (i5 >> 3) & 14, 24960, 76728);
            uu5 uu5Var4 = uu5Var;
            uu5Var4.r(true);
            uu5Var2 = uu5Var4;
        } else {
            i3 = i;
            uu5Var3.b0();
            uu5Var2 = uu5Var3;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ld(jw6Var, str, et5Var, sr9Var, et5Var2, z2, str2, z3, num, i3, i2);
        }
    }

    public static final void d(final boolean z2, final String str, final jw6 jw6Var, final String str2, final long j, uu5 uu5Var, int i) {
        int i2;
        uu5Var.k0(1409969979);
        if ((i & 6) == 0) {
            i2 = (uu5Var.h(false) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.h(z2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.g(str) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var.g(jw6Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= uu5Var.g(str2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= uu5Var.f(j) ? 131072 : 65536;
        }
        if (uu5Var.Y(i2 & 1, (74899 & i2) != 74898)) {
            v76.d(Boolean.FALSE, null, ayc.o0(180, 0, null, 6), "actionCircleIconCrossfade", ul8.N(551727132, new vt5() { // from class: nd
                @Override // defpackage.vt5
                public final Object g(Object obj, Object obj2, Object obj3) {
                    String str3;
                    boolean zBooleanValue = ((Boolean) obj).booleanValue();
                    uu5 uu5Var2 = (uu5) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= uu5Var2.h(zBooleanValue) ? 4 : 2;
                    }
                    if (uu5Var2.Y(iIntValue & 1, (iIntValue & 19) != 18)) {
                        pr9 pr9Var = pr9.q;
                        long j2 = j;
                        if (zBooleanValue) {
                            uu5Var2.i0(-336799461);
                            r4c.a(ttf.p(pr9Var, 24.0f), j2, 2.0f, 0L, 0, 0.0f, uu5Var2, 384, 56);
                            uu5Var2.r(false);
                        } else if (!z2 || (str3 = str) == null) {
                            uu5Var2.i0(-336353619);
                            rs6.a(jw6Var, str2, ttf.p(pr9Var, 24.0f), j2, uu5Var2, 0, 0);
                            uu5Var2.r(false);
                        } else {
                            uu5Var2.i0(-336563613);
                            r4h.b(str3, null, j2, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(sl8.a)).b.i, uu5Var2, 1572864, 0, 131002);
                            uu5Var2.r(false);
                        }
                    } else {
                        uu5Var2.b0();
                    }
                    return woi.a;
                }
            }, uu5Var), uu5Var, (i2 & 14) | 28032, 2);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new od(z2, str, jw6Var, str2, j, i);
        }
    }

    public static final void f(hd0 hd0Var, String str, gt5 gt5Var, et5 et5Var, uu5 uu5Var, int i) {
        hd0Var.getClass();
        gt5Var.getClass();
        et5Var.getClass();
        uu5Var.k0(-918404091);
        int i2 = i | (uu5Var.g(hd0Var) ? 4 : 2) | (uu5Var.g(str) ? 32 : 16) | (uu5Var.i(gt5Var) ? 256 : 128) | (uu5Var.i(et5Var) ? 2048 : 1024);
        if (uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            mx6 mx6Var = hd0Var.c;
            ArrayList arrayList = new ArrayList(rl2.t0(mx6Var, 10));
            Iterator<E> it = mx6Var.iterator();
            while (it.hasNext()) {
                arrayList.add(((id0) it.next()).a);
            }
            Object[] objArr = {hd0Var};
            boolean zI = uu5Var.i(arrayList);
            Object objT = uu5Var.T();
            if (zI || objT == a13.a) {
                objT = new qi((Object) arrayList, (byte) 8);
                uu5Var.t0(objT);
            }
            e4a e4aVar = (e4a) bf3.W(objArr, (et5) objT, uu5Var, 0);
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                if (((Set) e4aVar.getValue()).contains(((wv0) obj).name())) {
                    arrayList2.add(obj);
                }
            }
            ed0 ed0Var = hd0Var.a;
            qf2.a(et5Var, null, null, 0L, null, null, null, ul8.N(-1299104674, new ld0(ed0Var == ed0.u || ed0Var == ed0.v, hd0Var, str, arrayList2, gt5Var, e4aVar, (byte) 0), uu5Var), uu5Var, ((i2 >> 9) & 14) | 12582912, 126);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new aj((byte) 2, i, (Object) hd0Var, (Object) str, (Object) gt5Var, (Object) et5Var);
        }
    }

    public static final void g(qub qubVar, et5 et5Var, gt5 gt5Var, uu5 uu5Var, int i) {
        qub qubVar2;
        qubVar.getClass();
        et5Var.getClass();
        gt5Var.getClass();
        uu5Var.k0(-1248377961);
        int i2 = i | (uu5Var.e(qubVar.ordinal()) ? 4 : 2) | (uu5Var.i(gt5Var) ? 256 : 128);
        byte b = 0;
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            qubVar2 = qubVar;
            qf2.a(et5Var, null, null, 0L, null, null, null, ul8.N(19885598, new as0(qubVar2, gt5Var, b), uu5Var), uu5Var, 12582918, 126);
        } else {
            qubVar2 = qubVar;
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new g5(qubVar2, et5Var, gt5Var, false, i, (byte) 10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:65:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:68:0x01bf  */
    public static final void h(et5 et5Var, et5 et5Var2, x01 x01Var, uu5 uu5Var, int i) {
        et5 et5Var3;
        x01 x01Var2;
        x01 x01Var3;
        int i2;
        iz0 iz0Var;
        jy1 jy1Var;
        e4a e4aVar;
        et5 et5Var4;
        Object objT;
        uu5 uu5Var2 = uu5Var;
        et5Var.getClass();
        et5Var2.getClass();
        uu5Var2.k0(-629272062);
        int i3 = (uu5Var2.i(et5Var) ? 4 : 2) | i | (uu5Var2.i(et5Var2) ? 32 : 16) | 128;
        if (uu5Var2.Y(i3 & 1, (i3 & 147) != 146)) {
            uu5Var2.d0();
            if ((i & 1) == 0 || uu5Var2.D()) {
                wzi wziVarA = zl9.a(uu5Var2);
                x01Var3 = (x01) d26.R(r1d.a(x01.class), wziVarA, null, (szi) uu5Var2.k(zl9.a), v76.I(wziVarA), uu5Var2);
                i2 = i3 & (-897);
            } else {
                uu5Var2.b0();
                i2 = i3 & (-897);
                x01Var3 = x01Var;
            }
            uu5Var2.s();
            Context context = (Context) uu5Var2.k(st.b);
            e4a e4aVarB = zsk.B(x01Var3.j, uu5Var2);
            Object objT2 = uu5Var2.T();
            ja3 ja3Var = null;
            jy1 jy1Var2 = a13.a;
            if (objT2 == jy1Var2) {
                objT2 = tl8.B(null);
                uu5Var2.t0(objT2);
            }
            e4a e4aVar2 = (e4a) objT2;
            int i4 = i2 & 14;
            boolean zI = uu5Var2.i(x01Var3) | uu5Var2.i(context) | (i4 == 4);
            Object objT3 = uu5Var2.T();
            if (zI || objT3 == jy1Var2) {
                objT3 = new c0((Object) x01Var3, (Object) context, (Object) et5Var, ja3Var, (byte) 9);
                uu5Var2.t0(objT3);
            }
            jn4.h((ut5) objT3, uu5Var2, x01Var3);
            x01 x01Var4 = x01Var3;
            x01Var2 = x01Var4;
            qf2.a(et5Var, null, null, 0L, null, null, null, ul8.N(-1613863973, new tg0((byte) 1, e4aVarB, (Object) et5Var, (Object) et5Var2, (Object) x01Var4, (Object) e4aVar2), uu5Var2), uu5Var2, i4 | 12582912, 126);
            et5Var3 = et5Var;
            wv0 wv0Var = (wv0) e4aVar2.getValue();
            if (wv0Var == null) {
                uu5Var2.i0(890895089);
                uu5Var2.r(false);
                uu5Var2 = uu5Var2;
            } else {
                uu5Var2.i0(890895090);
                hw0 hw0VarA = ((rkg) e4aVarB.getValue()).a(wv0Var);
                if (hw0VarA.d) {
                    iz0Var = iz0.t;
                } else {
                    iz0Var = wv0Var == ((rkg) e4aVarB.getValue()).a ? iz0.q : iz0.u;
                }
                boolean zG = uu5Var2.g(e4aVarB) | uu5Var2.i(x01Var2) | uu5Var2.e(wv0Var.ordinal());
                Object objT4 = uu5Var2.T();
                if (zG) {
                    jy1Var = jy1Var2;
                } else {
                    jy1Var = jy1Var2;
                    if (objT4 != jy1Var) {
                        e4aVar = e4aVar2;
                    }
                    et5 et5Var5 = (et5) objT4;
                    if (!hw0VarA.d || wv0Var == ((rkg) e4aVarB.getValue()).a) {
                        uu5Var2.i0(-3737875);
                        uu5Var2.r(false);
                        et5Var4 = null;
                    } else {
                        uu5Var2.i0(-3906391);
                        boolean zI2 = (i4 == 4) | uu5Var2.i(x01Var2) | uu5Var2.e(wv0Var.ordinal());
                        Object objT5 = uu5Var2.T();
                        if (zI2 || objT5 == jy1Var) {
                            objT5 = new t01(et5Var3, x01Var2, wv0Var, e4aVar);
                            uu5Var2.t0(objT5);
                        }
                        et5Var4 = (et5) objT5;
                        uu5Var2.r(false);
                    }
                    objT = uu5Var2.T();
                    if (objT == jy1Var) {
                        objT = new rd(e4aVar, (byte) 12);
                        uu5Var2.t0(objT);
                    }
                    u6e.c(wv0Var, iz0Var, et5Var5, et5Var4, (et5) objT, uu5Var2, 24576);
                    uu5Var2 = uu5Var2;
                    uu5Var2.r(false);
                }
                e4aVar = e4aVar2;
                objT4 = new t01(wv0Var, e4aVar, x01Var2, e4aVarB);
                uu5Var2.t0(objT4);
                et5 et5Var6 = (et5) objT4;
                if (hw0VarA.d) {
                    uu5Var2.i0(-3737875);
                    uu5Var2.r(false);
                    et5Var4 = null;
                } else {
                    uu5Var2.i0(-3737875);
                    uu5Var2.r(false);
                    et5Var4 = null;
                }
                objT = uu5Var2.T();
                if (objT == jy1Var) {
                    objT = new rd(e4aVar, (byte) 12);
                    uu5Var2.t0(objT);
                }
                u6e.c(wv0Var, iz0Var, et5Var6, et5Var4, (et5) objT, uu5Var2, 24576);
                uu5Var2 = uu5Var2;
                uu5Var2.r(false);
            }
        } else {
            et5Var3 = et5Var;
            uu5Var2.b0();
            x01Var2 = x01Var;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new g5(et5Var3, et5Var2, x01Var2, i);
        }
    }

    public static final void i(x01 x01Var, e4a e4aVar, wv0 wv0Var) {
        wv0 wv0Var2 = ((rkg) e4aVar.getValue()).a;
        boolean z2 = ((rkg) e4aVar.getValue()).c;
        wv0Var.getClass();
        wv0Var2.getClass();
        if (wv0Var == wv0Var2 || !z2) {
            i53.A(x01Var.i, null, null, new a0((byte) 9, (ja3) null, (Object) x01Var, (Object) wv0Var), 3);
        }
    }

    public static final void j(sr9 sr9Var, cz2 cz2Var, uu5 uu5Var, int i) {
        sr9 sr9Var2;
        uu5Var.k0(1826338098);
        int i2 = i | 6;
        byte b = 1;
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            boolean zW0 = a7e.W0(uu5Var);
            pr9 pr9Var = pr9.q;
            gjg.a(ttf.f(pr9Var, 1.0f), new z3g(16.0f, 16.0f, 16.0f, 16.0f), zW0 ? wl2.c(0.022f, -4294967296L) : wl2.c(0.012f, -72057594037927936L), 0L, 0.0f, 0.0f, h8e.c(1.0f, zW0 ? wl2.c(0.1f, -4294967296L) : wl2.c(0.09f, -72057594037927936L)), ul8.N(3806007, new gm(cz2Var, (byte) 4), uu5Var), uu5Var, 12582912, 56);
            sr9Var2 = pr9Var;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new km(sr9Var2, cz2Var, i, b);
        }
    }

    public static final void k(String str, long j, uu5 uu5Var, int i) {
        uu5Var.k0(-1117824771);
        byte b = 2;
        int i2 = i | (uu5Var.g(str) ? 4 : 2) | (uu5Var.f(j) ? 32 : 16);
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            gjg.a(null, new z3g(8.0f, 8.0f, 8.0f, 8.0f), wl2.c(0.14f, j), 0L, 0.0f, 0.0f, null, ul8.N(1216110850, new ak0(b, j, str), uu5Var), uu5Var, 12582912, 121);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ak0(str, j, i, (byte) 1);
        }
    }

    public static final void l(j71 j71Var, final jw6 jw6Var, final et5 et5Var, et5 et5Var2, et5 et5Var3, final et5 et5Var4, sr9 sr9Var, uu5 uu5Var, final int i) {
        et5 et5Var5;
        final sr9 sr9Var2;
        long jC;
        long j;
        iu3 iu3Var;
        String strE0;
        final j71 j71Var2 = j71Var;
        final et5 et5Var6 = et5Var3;
        uu5 uu5Var2 = uu5Var;
        et5Var.getClass();
        uu5Var2.k0(1272791487);
        int i2 = (uu5Var2.g(j71Var2) ? 4 : 2) | i | (uu5Var2.g(jw6Var) ? 32 : 16) | (uu5Var2.i(et5Var) ? 256 : 128) | (uu5Var2.i(et5Var2) ? 2048 : 1024);
        if ((i & 24576) == 0) {
            i2 |= uu5Var2.i(et5Var6) ? 16384 : 8192;
        }
        int i3 = i2 | (uu5Var2.i(et5Var4) ? 131072 : 65536) | 1572864;
        if (uu5Var2.Y(i3 & 1, (599187 & i3) != 599186)) {
            pr9 pr9Var = pr9.q;
            long j2 = akd.n(uu5Var2).a;
            if (j71Var2.e) {
                uu5Var2.i0(-913050254);
                uu5Var2.r(false);
                jC = wl2.c(0.14f, j2);
            } else {
                uu5Var2.i0(-913048302);
                jC = wl2.c(0.06f, akd.n(uu5Var2).q);
                uu5Var2.r(false);
            }
            long j3 = jC;
            if (j71Var2.e) {
                uu5Var2.i0(-913046395);
                uu5Var2.r(false);
                j = j2;
            } else {
                uu5Var2.i0(-913045169);
                j = akd.n(uu5Var2).s;
                uu5Var2.r(false);
            }
            long j4 = j;
            sr9 sr9VarI0 = leg.I0(14.0f, 12.0f, 6.0f, 12.0f, ayc.q(ttf.f(pr9Var, 1.0f), false, null, null, et5Var, 15));
            qg1 qg1Var = xe8.E;
            xhd xhdVarA = uhd.a(jn4.a, qg1Var, uu5Var2, 48);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarI0);
            u03.d.getClass();
            za7 za7Var = ci7.l0;
            uu5Var2.m0();
            if (uu5Var2.T) {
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
            sr9 sr9VarW = v76.w(b3.h(11.0f, 11.0f, 11.0f, 11.0f, ttf.p(pr9Var, 40.0f)), j3, qt.e);
            wa9 wa9VarC = tn1.c(xe8.y, false);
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
            rs6.a(jw6Var, null, ttf.p(pr9Var, 20.0f), j4, uu5Var2, ((i3 >> 3) & 14) | 432, 0);
            uu5Var2.r(true);
            ayc.k(uu5Var2, ttf.t(pr9Var, 14.0f));
            if (1.0f <= 0.0d) {
                h17.a("invalid weight; must be greater than zero");
            }
            xj7 xj7Var = new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
            int iHashCode3 = Long.hashCode(uu5Var2.U);
            scb scbVarM3 = uu5Var2.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var2, xj7Var);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, bo2VarA);
            tl8.P(e00Var2, uu5Var2, scbVarM3);
            tb2.x(iHashCode3, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF2);
            xhd xhdVarA2 = uhd.a(new ee0(8.0f, true, new ds()), qg1Var, uu5Var2, 54);
            int iHashCode4 = Long.hashCode(uu5Var2.U);
            scb scbVarM4 = uu5Var2.m();
            sr9 sr9VarF3 = v7h.f0(uu5Var2, pr9Var);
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
            long j5 = j71Var2.b;
            gu3 gu3Var = gu3.a;
            long jA = gu3.A();
            o37 o37Var = o37.u;
            String strJ = gu3.j(rn3.z(j5), gu3.c ? "HH:mm" : "h:mm a");
            long offset = TimeZone.getDefault().getOffset(jA);
            long jFloorDiv = Math.floorDiv(jA + offset, 86400000L) - Math.floorDiv(offset + j5, 86400000L);
            if (Long.MIN_VALUE > jFloorDiv || jFloorDiv >= 1) {
                iu3Var = jFloorDiv == 1 ? iu3.t : iu3.u;
            } else {
                iu3Var = iu3.q;
            }
            int iOrdinal = iu3Var.ordinal();
            if (iOrdinal == 0) {
                uu5Var2.i0(1640162634);
                strE0 = ual.e0(R.string.backups_today, new Object[]{strJ}, uu5Var2);
                uu5Var2.r(false);
            } else if (iOrdinal == 1) {
                uu5Var2.i0(1640165070);
                strE0 = ual.e0(R.string.backups_yesterday, new Object[]{strJ}, uu5Var2);
                uu5Var2.r(false);
            } else {
                if (iOrdinal != 2) {
                    throw q8k.g(1640159481, uu5Var2, false);
                }
                uu5Var2.i0(1640167535);
                uu5Var2.r(false);
                strE0 = gu3.j(rn3.z(j5), lra.p(gu3.H(), " · ", gu3.c ? "HH:mm" : "h:mm a"));
            }
            String str = strE0;
            t5h t5hVar = akd.o(uu5Var2).j;
            po5 po5Var = po5.y;
            long j6 = akd.n(uu5Var2).q;
            if (1.0f <= 0.0d) {
                h17.a("invalid weight; must be greater than zero");
            }
            r4h.b(str, new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, false), j6, null, 0L, null, po5Var, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var, 1572864, 0, 131000);
            j71Var2 = j71Var;
            if (j71Var2.f) {
                uu5Var.i0(-185127872);
                k(ual.d0(R.string.backups_legacy, uu5Var), akd.n(uu5Var).s, uu5Var, 0);
                uu5Var.r(false);
            } else if (j71Var2.e) {
                uu5Var.i0(-185123620);
                k(ual.d0(R.string.backups_newest, uu5Var), j2, uu5Var, 0);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-1443790367);
                uu5Var.r(false);
            }
            b3.t(uu5Var, true, pr9Var, 2.0f, uu5Var);
            String strL = gu3.l(gu3.A() - j71Var2.b);
            if (xcg.X0(strL)) {
                strL = null;
            }
            String strO0 = a7e.O0(j71Var2.c);
            String str2 = j71Var2.d;
            r4h.b(ql2.R0(ze0.M0(new String[]{strL, strO0, str2 != null ? "v".concat(str2) : null}), " · ", null, null, null, 62), null, akd.n(uu5Var).s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var).l, uu5Var, 0, 0, 131066);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
            et5Var5 = et5Var2;
            et5Var6 = et5Var3;
            n(et5Var5, et5Var6, et5Var4, uu5Var2, (i3 >> 9) & 1022);
            uu5Var2.r(true);
            sr9Var2 = pr9Var;
        } else {
            et5Var5 = et5Var2;
            uu5Var2.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            final et5 et5Var7 = et5Var5;
            f0dVarW.d = new ut5() { // from class: h71
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    hoe.l(j71Var2, jw6Var, et5Var, et5Var7, et5Var6, et5Var4, sr9Var2, (uu5) obj, nal.K(i | 1));
                    return woi.a;
                }
            };
        }
    }

    public static final void m(int i, uu5 uu5Var) {
        uu5 uu5Var2;
        long j;
        float f;
        uu5Var.k0(753668056);
        if (uu5Var.Y(i & 1, i != 0)) {
            boolean zW0 = a7e.W0(uu5Var);
            sr9 sr9VarJ0 = leg.J0(pr9.q, 68.0f, 0.0f, 14.0f, 0.0f, 10);
            if (zW0) {
                j = -4294967296L;
                f = 0.07f;
            } else {
                j = -72057594037927936L;
                f = 0.06f;
            }
            uu5Var2 = uu5Var;
            jz1.l(sr9VarJ0, 0.0f, wl2.c(f, j), uu5Var2, 6, 2);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new nz(i, (byte) 14);
        }
    }

    public static final void n(final et5 et5Var, final et5 et5Var2, final et5 et5Var3, uu5 uu5Var, final int i) {
        int i2;
        f0d f0dVarW;
        ut5 ut5Var;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(312555584);
        if ((i & 6) == 0) {
            i2 = (uu5Var2.i(et5Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var2.i(et5Var2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var2.i(et5Var3) ? 256 : 128;
        }
        if (uu5Var2.Y(i2 & 1, (i2 & 147) != 146)) {
            if (et5Var == null && et5Var2 == null && et5Var3 == null) {
                f0dVarW = uu5Var2.w();
                if (f0dVarW == null) {
                    return;
                }
                final byte b = 0;
                ut5Var = new ut5() { // from class: i71
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        byte b2 = b;
                        woi woiVar = woi.a;
                        int i3 = i;
                        et5 et5Var4 = et5Var3;
                        et5 et5Var5 = et5Var2;
                        et5 et5Var6 = et5Var;
                        uu5 uu5Var3 = (uu5) obj;
                        ((Integer) obj2).intValue();
                        int i4 = i3 | 1;
                        switch (b2) {
                            case 0:
                                hoe.n(et5Var6, et5Var5, et5Var4, uu5Var3, nal.K(i4));
                                break;
                            default:
                                hoe.n(et5Var6, et5Var5, et5Var4, uu5Var3, nal.K(i4));
                                break;
                        }
                        return woiVar;
                    }
                };
            } else {
                Object objT = uu5Var2.T();
                jy1 jy1Var = a13.a;
                if (objT == jy1Var) {
                    objT = tl8.B(Boolean.FALSE);
                    uu5Var2.t0(objT);
                }
                e4a e4aVar = (e4a) objT;
                wa9 wa9VarC = tn1.c(xe8.u, false);
                int iHashCode = Long.hashCode(uu5Var2.U);
                scb scbVarM = uu5Var2.m();
                sr9 sr9VarF0 = v7h.f0(uu5Var2, pr9.q);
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
                Object objT2 = uu5Var2.T();
                if (objT2 == jy1Var) {
                    objT2 = new rd(e4aVar, (byte) 13);
                    uu5Var2.t0(objT2);
                }
                ick.g((et5) objT2, null, false, null, null, null, wpa.g, uu5Var, 1572870, 62);
                uu5Var2 = uu5Var;
                boolean zBooleanValue = ((Boolean) e4aVar.getValue()).booleanValue();
                Object objT3 = uu5Var2.T();
                if (objT3 == jy1Var) {
                    objT3 = new rd(e4aVar, (byte) 14);
                    uu5Var2.t0(objT3);
                }
                cz1.e(zBooleanValue, (et5) objT3, null, 0L, ul8.N(-759073787, new vh((Object) et5Var, (Object) et5Var2, (Object) et5Var3, e4aVar, (byte) 7), uu5Var2), uu5Var2, 24624);
                uu5Var2.r(true);
            }
            f0dVarW.d = ut5Var;
        }
        uu5Var2.b0();
        f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            final byte b2 = 1;
            ut5Var = new ut5() { // from class: i71
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    byte b3 = b2;
                    woi woiVar = woi.a;
                    int i3 = i;
                    et5 et5Var4 = et5Var3;
                    et5 et5Var5 = et5Var2;
                    et5 et5Var6 = et5Var;
                    uu5 uu5Var3 = (uu5) obj;
                    ((Integer) obj2).intValue();
                    int i4 = i3 | 1;
                    switch (b3) {
                        case 0:
                            hoe.n(et5Var6, et5Var5, et5Var4, uu5Var3, nal.K(i4));
                            break;
                        default:
                            hoe.n(et5Var6, et5Var5, et5Var4, uu5Var3, nal.K(i4));
                            break;
                    }
                    return woiVar;
                }
            };
            f0dVarW.d = ut5Var;
        }
    }

    public static final void o(int i, uu5 uu5Var, sr9 sr9Var, String str) {
        uu5 uu5Var2 = uu5Var;
        String str2 = str;
        str2.getClass();
        uu5Var2.k0(1003647481);
        int i2 = i | (uu5Var2.g(str2) ? 4 : 2);
        if (uu5Var2.Y(i2 & 1, (i2 & 19) != 18)) {
            sr9 sr9VarH = b3.h(9.0f, 9.0f, 9.0f, 9.0f, ttf.a(sr9Var, 18.0f, 18.0f));
            zk4 zk4Var = sl8.a;
            sr9 sr9VarG0 = leg.G0(v76.w(sr9VarH, ((pl8) uu5Var2.k(zk4Var)).a.a, qt.e), 5.0f, 1.0f);
            wa9 wa9VarC = tn1.c(xe8.y, false);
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
            tl8.P(akd.y, uu5Var2, wa9VarC);
            tl8.P(akd.x, uu5Var2, scbVarM);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF0);
            r4h.b(str, null, ((pl8) uu5Var2.k(zk4Var)).a.b, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 1, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.o, uu5Var2, (i2 & 14) | 1572864, 24576, 114618);
            str2 = str;
            uu5Var2 = uu5Var2;
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new md(str2, sr9Var, i, (byte) 0);
        }
    }

    public static final void p(boolean z2, ut5 ut5Var, uu5 uu5Var, int i) {
        uu5Var.k0(-1437916225);
        byte b = 2;
        int i2 = (uu5Var.h(z2) ? 4 : 2) | i | (uu5Var.g(ut5Var) ? 32 : 16);
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            q7b.g(z2, ut5Var, uu5Var, i2 & 126);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new uh(z2, ut5Var, i, b);
        }
    }

    public static final void q(qub qubVar, boolean z2, et5 et5Var, uu5 uu5Var, int i) {
        uu5 uu5Var2;
        po5 po5Var;
        long j;
        char c;
        int i2;
        uu5Var.k0(-354408323);
        int i3 = i | (uu5Var.e(qubVar.ordinal()) ? 4 : 2) | (uu5Var.h(z2) ? 32 : 16) | (uu5Var.i(et5Var) ? 256 : 128);
        if (uu5Var.Y(i3 & 1, (i3 & 147) != 146)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarI0 = leg.I0(16.0f, 10.0f, 8.0f, 10.0f, ttf.j(u6e.i0(v76.w(ttf.f(pr9Var, 1.0f), qf2.g(akd.n(uu5Var).G, uu5Var), qt.e), z2, false, new hgd(3), et5Var, 10), 56.0f, 0.0f, 2));
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var, 48);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarI0);
            u03.d.getClass();
            uu5Var.m0();
            boolean z3 = uu5Var.T;
            za7 za7Var = ci7.l0;
            if (z3) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var, xhdVarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var, numValueOf);
            tl8.K(uu5Var);
            e00 e00Var4 = akd.w;
            xj7 xj7VarH = bvc.h(uu5Var, sr9VarF0, e00Var4, 1.0f, true);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, xj7VarH);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, bo2VarA);
            tl8.P(e00Var2, uu5Var, scbVarM2);
            tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF1);
            String strQ = Q(qubVar, uu5Var);
            t5h t5hVar = akd.o(uu5Var).j;
            if (z2) {
                po5Var = po5.z;
                uu5Var.i0(125776714);
                j = akd.n(uu5Var).a;
            } else {
                po5Var = po5.x;
                uu5Var.i0(125777964);
                j = akd.n(uu5Var).q;
            }
            uu5Var.r(false);
            r4h.b(strQ, null, j, null, 0L, null, po5Var, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var, 0, 0, 131002);
            int iOrdinal = qubVar.ordinal();
            if (iOrdinal == 0) {
                c = 3;
                i2 = R.string.cover_rule_best_hint;
            } else if (iOrdinal != 1) {
                c = 3;
                if (iOrdinal == 2) {
                    i2 = R.string.cover_rule_last_watchlisted_hint;
                } else if (iOrdinal == 3) {
                    i2 = R.string.cover_rule_last_rated_hint;
                } else {
                    if (iOrdinal != 4) {
                        qp3.c();
                        return;
                    }
                    i2 = R.string.cover_rule_random_watched_hint;
                }
            } else {
                c = 3;
                i2 = R.string.cover_rule_last_watched_hint;
            }
            r4h.b(ual.d0(i2, uu5Var), null, akd.n(uu5Var).s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var).l, uu5Var, 0, 0, 131066);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
            aab.y(z2, null, leg.H0(pr9Var, 12.0f, 0.0f, 2), false, null, uu5Var2, ((i3 >> 3) & 14) | 432, 56);
            uu5Var2.r(true);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new kd0((Object) qubVar, z2, (Object) et5Var, i, (byte) 1);
        }
    }

    public static final void r(id0 id0Var, boolean z2, String str, uu5 uu5Var, int i) {
        uu5 uu5Var2 = uu5Var;
        wv0 wv0Var = id0Var.a;
        uu5Var2.k0(481716861);
        int i2 = i | (uu5Var2.g(id0Var) ? 4 : 2) | (uu5Var2.h(z2) ? 32 : 16) | (uu5Var2.g(str) ? 256 : 128);
        if (uu5Var2.Y(i2 & 1, (i2 & 147) != 146)) {
            fw0 fw0VarO = e77.o(wv0Var);
            qg1 qg1Var = xe8.E;
            xhd xhdVarA = uhd.a(new ee0(12.0f, true, new ds()), qg1Var, uu5Var2, 54);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF0 = v7h.f0(uu5Var2, pr9Var);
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
            tl8.P(e00Var, uu5Var2, xhdVarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF0);
            rs6.b(ck7.O(fw0VarO.a, 0, uu5Var2), null, ttf.p(pr9Var, 22.0f), e77.G(fw0VarO, uu5Var2), uu5Var, 440);
            String strN = e77.n(wv0Var, uu5Var);
            zk4 zk4Var = sl8.a;
            r4h.b(strN, new xj7(1.0f, true), 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.j, uu5Var, 0, 0, 131068);
            uu5Var2 = uu5Var;
            if (((w04) uu5Var2.k(x13.e)).r0() < 1.3f) {
                uu5Var2.i0(1728268553);
                xhd xhdVarA2 = uhd.a(new ee0(4.0f, true, new ds()), qg1Var, uu5Var2, 54);
                int iHashCode2 = Long.hashCode(uu5Var2.U);
                scb scbVarM2 = uu5Var2.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var2, pr9Var);
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(za7Var);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(e00Var, uu5Var2, xhdVarA2);
                tl8.P(e00Var2, uu5Var2, scbVarM2);
                tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
                tl8.P(e00Var4, uu5Var2, sr9VarF1);
                int i3 = (i2 & 112) | ((i2 << 3) & 7168);
                w(id0Var.b, z2, z2 ? 48.0f : 32.0f, str, uu5Var2, i3);
                rs6.a(dbg.R(), null, ttf.p(pr9Var, 14.0f), ((pl8) uu5Var2.k(zk4Var)).a.s, uu5Var, 432, 0);
                uu5Var2 = uu5Var;
                w(id0Var.c, z2, z2 ? 48.0f : 32.0f, str, uu5Var2, i3);
                uu5Var2.r(true);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(1728822089);
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new kd0((Object) id0Var, z2, (Object) str, i, (byte) 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01b5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:102:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:104:0x01bb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:105:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:107:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:110:0x0205  */
    /* JADX WARN: Code duplicated, block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x004f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0054  */
    /* JADX WARN: Code duplicated, block: B:34:0x0058  */
    /* JADX WARN: Code duplicated, block: B:36:0x0060  */
    /* JADX WARN: Code duplicated, block: B:37:0x0063  */
    /* JADX WARN: Code duplicated, block: B:41:0x006b  */
    /* JADX WARN: Code duplicated, block: B:43:0x006f  */
    /* JADX WARN: Code duplicated, block: B:45:0x0077  */
    /* JADX WARN: Code duplicated, block: B:46:0x007a  */
    /* JADX WARN: Code duplicated, block: B:49:0x0080  */
    /* JADX WARN: Code duplicated, block: B:52:0x008f  */
    /* JADX WARN: Code duplicated, block: B:53:0x0091  */
    /* JADX WARN: Code duplicated, block: B:56:0x009a  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:66:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:68:0x00be  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:74:0x0169  */
    /* JADX WARN: Code duplicated, block: B:79:0x0180 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x0182  */
    /* JADX WARN: Code duplicated, block: B:81:0x0185  */
    /* JADX WARN: Code duplicated, block: B:82:0x0188 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x018a  */
    /* JADX WARN: Code duplicated, block: B:84:0x018d  */
    /* JADX WARN: Code duplicated, block: B:86:0x0191 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x0193  */
    /* JADX WARN: Code duplicated, block: B:88:0x0196  */
    /* JADX WARN: Code duplicated, block: B:89:0x0199 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x019b  */
    /* JADX WARN: Code duplicated, block: B:91:0x019e  */
    /* JADX WARN: Code duplicated, block: B:93:0x01a2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:95:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:96:0x01aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:97:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:98:0x01af  */
    public static final void s(boolean z2, gt5 gt5Var, sr9 sr9Var, boolean z3, zjg zjgVar, uu5 uu5Var, int i, int i2) {
        int i3;
        sr9 sr9Var2;
        int i4;
        int i5;
        boolean z4;
        int i6;
        zjg zjgVar2;
        int i7;
        boolean z5;
        boolean z6;
        sr9 sr9Var3;
        zjg zjgVar3;
        f0d f0dVarW;
        sr9 sr9Var4;
        zjg zjgVar4;
        boolean z7;
        cn2 cn2Var;
        zjg zjgVar5;
        long j;
        zjg zjgVar6;
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        uu5Var.k0(-263339167);
        if ((i & 6) == 0) {
            i3 = (uu5Var.h(z2) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= uu5Var.i(gt5Var) ? 32 : 16;
        }
        int i8 = i2 & 4;
        if (i8 == 0) {
            if ((i & 384) == 0) {
                sr9Var2 = sr9Var;
                i3 |= uu5Var.g(sr9Var2) ? 256 : 128;
            }
            i4 = i3 | 3072;
            i5 = i2 & 16;
            if (i5 != 0) {
                if ((i & 24576) == 0) {
                    z4 = z3;
                    if (uu5Var.h(z4)) {
                        i6 = 16384;
                    } else {
                        i6 = 8192;
                    }
                    i4 |= i6;
                }
                if ((196608 & i) == 0) {
                    if ((i2 & 32) == 0) {
                        zjgVar2 = zjgVar;
                        int i9 = uu5Var.g(zjgVar2) ? 131072 : 65536;
                        i4 |= i9;
                    } else {
                        zjgVar2 = zjgVar;
                    }
                    i4 |= i9;
                } else {
                    zjgVar2 = zjgVar;
                }
                i7 = i4 | 1572864;
                if ((599187 & i7) != 599186) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (uu5Var.Y(i7 & 1, z5)) {
                    uu5Var.d0();
                    if ((i & 1) != 0 || uu5Var.D()) {
                        if (i8 != 0) {
                            sr9Var4 = pr9.q;
                        } else {
                            sr9Var4 = sr9Var2;
                        }
                        boolean z8 = i5 == 0 ? z4 : true;
                        if ((i2 & 32) != 0) {
                            cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
                            zjgVar5 = cn2Var.p0;
                            j = cn2Var.p;
                            if (zjgVar5 == null) {
                                zjgVar6 = new zjg(dn2.d(cn2Var, 9), dn2.d(cn2Var, 25), dn2.d(cn2Var, 10), dn2.d(cn2Var, 23), dn2.d(cn2Var, 38), dn2.d(cn2Var, 23), dn2.d(cn2Var, 38), rn3.u(wl2.c(1.0f, dn2.d(cn2Var, 34)), j), rn3.u(wl2.c(0.12f, dn2.d(cn2Var, 17)), j), rn3.u(wl2.c(0.38f, dn2.d(cn2Var, 17)), j), rn3.u(wl2.c(0.38f, dn2.d(cn2Var, 17)), j), rn3.u(wl2.c(0.12f, dn2.d(cn2Var, 38)), j), rn3.u(wl2.c(0.12f, dn2.d(cn2Var, 17)), j), rn3.u(wl2.c(0.38f, dn2.d(cn2Var, 38)), j));
                                cn2Var.p0 = zjgVar6;
                            } else {
                                zjgVar6 = zjgVar5;
                            }
                            i7 &= -458753;
                            zjgVar2 = zjgVar6;
                        }
                        sr9Var2 = sr9Var4;
                        zjgVar4 = zjgVar2;
                        z7 = z8;
                    } else {
                        uu5Var.b0();
                        if ((i2 & 32) != 0) {
                            i7 &= -458753;
                        }
                        z7 = z4;
                        zjgVar4 = zjgVar2;
                    }
                    uu5Var.s();
                    fje fjeVarB = kje.b(6, uu5Var);
                    fje fjeVarB2 = kje.b(6, uu5Var);
                    if (z7) {
                        if (z2) {
                            j2 = zjgVar4.a;
                        } else {
                            j2 = zjgVar4.d;
                        }
                    } else if (z2) {
                        j2 = zjgVar4.h;
                    } else {
                        j2 = zjgVar4.k;
                    }
                    if (z7) {
                        if (z2) {
                            j3 = zjgVar4.c;
                        } else {
                            j3 = zjgVar4.g;
                        }
                    } else if (z2) {
                        j3 = zjgVar4.j;
                    } else {
                        j3 = zjgVar4.n;
                    }
                    if (z7) {
                        if (z2) {
                            j4 = zjgVar4.b;
                        } else {
                            j4 = zjgVar4.e;
                        }
                    } else if (z2) {
                        j4 = zjgVar4.i;
                    } else {
                        j4 = zjgVar4.l;
                    }
                    j5 = 0;
                    if (z7) {
                        if (!z2) {
                            j6 = zjgVar4.f;
                            j5 = j6;
                        }
                    } else if (!z2) {
                        j6 = zjgVar4.m;
                        j5 = j6;
                    }
                    sr9 sr9Var5 = sr9Var2;
                    t(sr9Var5, gt5Var, z2, z7, fjeVarB, fjeVarB2, j2, j3, j4, j5, uu5Var, ((i7 >> 6) & 14) | (i7 & 112) | ((i7 << 6) & 896) | ((i7 >> 3) & 7168) | ((i7 << 3) & 57344), (i7 >> 15) & 112);
                    z6 = z7;
                    zjgVar3 = zjgVar4;
                    sr9Var3 = sr9Var5;
                } else {
                    uu5Var.b0();
                    z6 = z4;
                    sr9Var3 = sr9Var2;
                    zjgVar3 = zjgVar2;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new f24(z2, gt5Var, sr9Var3, z6, zjgVar3, i, i2);
                }
            }
            i4 = i3 | 27648;
            z4 = z3;
            if ((196608 & i) == 0) {
                if ((i2 & 32) == 0) {
                    zjgVar2 = zjgVar;
                    if (uu5Var.g(zjgVar2)) {
                    }
                    i4 |= i9;
                } else {
                    zjgVar2 = zjgVar;
                }
                i4 |= i9;
            } else {
                zjgVar2 = zjgVar;
            }
            i7 = i4 | 1572864;
            if ((599187 & i7) != 599186) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (uu5Var.Y(i7 & 1, z5)) {
                uu5Var.d0();
                if ((i & 1) != 0) {
                    if (i8 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if (i5 == 0) {
                    }
                    if ((i2 & 32) != 0) {
                        cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
                        zjgVar5 = cn2Var.p0;
                        j = cn2Var.p;
                        if (zjgVar5 == null) {
                            zjgVar6 = new zjg(dn2.d(cn2Var, 9), dn2.d(cn2Var, 25), dn2.d(cn2Var, 10), dn2.d(cn2Var, 23), dn2.d(cn2Var, 38), dn2.d(cn2Var, 23), dn2.d(cn2Var, 38), rn3.u(wl2.c(1.0f, dn2.d(cn2Var, 34)), j), rn3.u(wl2.c(0.12f, dn2.d(cn2Var, 17)), j), rn3.u(wl2.c(0.38f, dn2.d(cn2Var, 17)), j), rn3.u(wl2.c(0.38f, dn2.d(cn2Var, 17)), j), rn3.u(wl2.c(0.12f, dn2.d(cn2Var, 38)), j), rn3.u(wl2.c(0.12f, dn2.d(cn2Var, 17)), j), rn3.u(wl2.c(0.38f, dn2.d(cn2Var, 38)), j));
                            cn2Var.p0 = zjgVar6;
                        } else {
                            zjgVar6 = zjgVar5;
                        }
                        i7 &= -458753;
                        zjgVar2 = zjgVar6;
                    }
                    sr9Var2 = sr9Var4;
                    zjgVar4 = zjgVar2;
                    z7 = z8;
                } else {
                    if (i8 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if (i5 == 0) {
                    }
                    if ((i2 & 32) != 0) {
                        cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
                        zjgVar5 = cn2Var.p0;
                        j = cn2Var.p;
                        if (zjgVar5 == null) {
                            zjgVar6 = new zjg(dn2.d(cn2Var, 9), dn2.d(cn2Var, 25), dn2.d(cn2Var, 10), dn2.d(cn2Var, 23), dn2.d(cn2Var, 38), dn2.d(cn2Var, 23), dn2.d(cn2Var, 38), rn3.u(wl2.c(1.0f, dn2.d(cn2Var, 34)), j), rn3.u(wl2.c(0.12f, dn2.d(cn2Var, 17)), j), rn3.u(wl2.c(0.38f, dn2.d(cn2Var, 17)), j), rn3.u(wl2.c(0.38f, dn2.d(cn2Var, 17)), j), rn3.u(wl2.c(0.12f, dn2.d(cn2Var, 38)), j), rn3.u(wl2.c(0.12f, dn2.d(cn2Var, 17)), j), rn3.u(wl2.c(0.38f, dn2.d(cn2Var, 38)), j));
                            cn2Var.p0 = zjgVar6;
                        } else {
                            zjgVar6 = zjgVar5;
                        }
                        i7 &= -458753;
                        zjgVar2 = zjgVar6;
                    }
                    sr9Var2 = sr9Var4;
                    zjgVar4 = zjgVar2;
                    z7 = z8;
                }
                uu5Var.s();
                fje fjeVarB3 = kje.b(6, uu5Var);
                fje fjeVarB4 = kje.b(6, uu5Var);
                if (z7) {
                    if (z2) {
                        j2 = zjgVar4.a;
                    } else {
                        j2 = zjgVar4.d;
                    }
                } else if (z2) {
                    j2 = zjgVar4.h;
                } else {
                    j2 = zjgVar4.k;
                }
                if (z7) {
                    if (z2) {
                        j3 = zjgVar4.c;
                    } else {
                        j3 = zjgVar4.g;
                    }
                } else if (z2) {
                    j3 = zjgVar4.j;
                } else {
                    j3 = zjgVar4.n;
                }
                if (z7) {
                    if (z2) {
                        j4 = zjgVar4.b;
                    } else {
                        j4 = zjgVar4.e;
                    }
                } else if (z2) {
                    j4 = zjgVar4.i;
                } else {
                    j4 = zjgVar4.l;
                }
                j5 = 0;
                if (z7) {
                    if (!z2) {
                        j6 = zjgVar4.f;
                        j5 = j6;
                    }
                } else if (!z2) {
                    j6 = zjgVar4.m;
                    j5 = j6;
                }
                sr9 sr9Var6 = sr9Var2;
                t(sr9Var6, gt5Var, z2, z7, fjeVarB3, fjeVarB4, j2, j3, j4, j5, uu5Var, ((i7 >> 6) & 14) | (i7 & 112) | ((i7 << 6) & 896) | ((i7 >> 3) & 7168) | ((i7 << 3) & 57344), (i7 >> 15) & 112);
                z6 = z7;
                zjgVar3 = zjgVar4;
                sr9Var3 = sr9Var6;
            } else {
                uu5Var.b0();
                z6 = z4;
                sr9Var3 = sr9Var2;
                zjgVar3 = zjgVar2;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new f24(z2, gt5Var, sr9Var3, z6, zjgVar3, i, i2);
            }
        }
        i3 |= 384;
        sr9Var2 = sr9Var;
        i4 = i3 | 3072;
        i5 = i2 & 16;
        if (i5 != 0) {
            if ((i & 24576) == 0) {
                z4 = z3;
                if (uu5Var.h(z4)) {
                    i6 = 16384;
                } else {
                    i6 = 8192;
                }
                i4 |= i6;
            }
            if ((196608 & i) == 0) {
                if ((i2 & 32) == 0) {
                    zjgVar2 = zjgVar;
                    if (uu5Var.g(zjgVar2)) {
                    }
                    i4 |= i9;
                } else {
                    zjgVar2 = zjgVar;
                }
                i4 |= i9;
            } else {
                zjgVar2 = zjgVar;
            }
            i7 = i4 | 1572864;
            if ((599187 & i7) != 599186) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (uu5Var.Y(i7 & 1, z5)) {
                uu5Var.d0();
                if ((i & 1) != 0) {
                    if (i8 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if (i5 == 0) {
                    }
                    if ((i2 & 32) != 0) {
                        cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
                        zjgVar5 = cn2Var.p0;
                        j = cn2Var.p;
                        if (zjgVar5 == null) {
                            zjgVar6 = new zjg(dn2.d(cn2Var, 9), dn2.d(cn2Var, 25), dn2.d(cn2Var, 10), dn2.d(cn2Var, 23), dn2.d(cn2Var, 38), dn2.d(cn2Var, 23), dn2.d(cn2Var, 38), rn3.u(wl2.c(1.0f, dn2.d(cn2Var, 34)), j), rn3.u(wl2.c(0.12f, dn2.d(cn2Var, 17)), j), rn3.u(wl2.c(0.38f, dn2.d(cn2Var, 17)), j), rn3.u(wl2.c(0.38f, dn2.d(cn2Var, 17)), j), rn3.u(wl2.c(0.12f, dn2.d(cn2Var, 38)), j), rn3.u(wl2.c(0.12f, dn2.d(cn2Var, 17)), j), rn3.u(wl2.c(0.38f, dn2.d(cn2Var, 38)), j));
                            cn2Var.p0 = zjgVar6;
                        } else {
                            zjgVar6 = zjgVar5;
                        }
                        i7 &= -458753;
                        zjgVar2 = zjgVar6;
                    }
                    sr9Var2 = sr9Var4;
                    zjgVar4 = zjgVar2;
                    z7 = z8;
                } else {
                    if (i8 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if (i5 == 0) {
                    }
                    if ((i2 & 32) != 0) {
                        cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
                        zjgVar5 = cn2Var.p0;
                        j = cn2Var.p;
                        if (zjgVar5 == null) {
                            zjgVar6 = new zjg(dn2.d(cn2Var, 9), dn2.d(cn2Var, 25), dn2.d(cn2Var, 10), dn2.d(cn2Var, 23), dn2.d(cn2Var, 38), dn2.d(cn2Var, 23), dn2.d(cn2Var, 38), rn3.u(wl2.c(1.0f, dn2.d(cn2Var, 34)), j), rn3.u(wl2.c(0.12f, dn2.d(cn2Var, 17)), j), rn3.u(wl2.c(0.38f, dn2.d(cn2Var, 17)), j), rn3.u(wl2.c(0.38f, dn2.d(cn2Var, 17)), j), rn3.u(wl2.c(0.12f, dn2.d(cn2Var, 38)), j), rn3.u(wl2.c(0.12f, dn2.d(cn2Var, 17)), j), rn3.u(wl2.c(0.38f, dn2.d(cn2Var, 38)), j));
                            cn2Var.p0 = zjgVar6;
                        } else {
                            zjgVar6 = zjgVar5;
                        }
                        i7 &= -458753;
                        zjgVar2 = zjgVar6;
                    }
                    sr9Var2 = sr9Var4;
                    zjgVar4 = zjgVar2;
                    z7 = z8;
                }
                uu5Var.s();
                fje fjeVarB5 = kje.b(6, uu5Var);
                fje fjeVarB6 = kje.b(6, uu5Var);
                if (z7) {
                    if (z2) {
                        j2 = zjgVar4.a;
                    } else {
                        j2 = zjgVar4.d;
                    }
                } else if (z2) {
                    j2 = zjgVar4.h;
                } else {
                    j2 = zjgVar4.k;
                }
                if (z7) {
                    if (z2) {
                        j3 = zjgVar4.c;
                    } else {
                        j3 = zjgVar4.g;
                    }
                } else if (z2) {
                    j3 = zjgVar4.j;
                } else {
                    j3 = zjgVar4.n;
                }
                if (z7) {
                    if (z2) {
                        j4 = zjgVar4.b;
                    } else {
                        j4 = zjgVar4.e;
                    }
                } else if (z2) {
                    j4 = zjgVar4.i;
                } else {
                    j4 = zjgVar4.l;
                }
                j5 = 0;
                if (z7) {
                    if (!z2) {
                        j6 = zjgVar4.f;
                        j5 = j6;
                    }
                } else if (!z2) {
                    j6 = zjgVar4.m;
                    j5 = j6;
                }
                sr9 sr9Var7 = sr9Var2;
                t(sr9Var7, gt5Var, z2, z7, fjeVarB5, fjeVarB6, j2, j3, j4, j5, uu5Var, ((i7 >> 6) & 14) | (i7 & 112) | ((i7 << 6) & 896) | ((i7 >> 3) & 7168) | ((i7 << 3) & 57344), (i7 >> 15) & 112);
                z6 = z7;
                zjgVar3 = zjgVar4;
                sr9Var3 = sr9Var7;
            } else {
                uu5Var.b0();
                z6 = z4;
                sr9Var3 = sr9Var2;
                zjgVar3 = zjgVar2;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new f24(z2, gt5Var, sr9Var3, z6, zjgVar3, i, i2);
            }
        }
        i4 = i3 | 27648;
        z4 = z3;
        if ((196608 & i) == 0) {
            if ((i2 & 32) == 0) {
                zjgVar2 = zjgVar;
                if (uu5Var.g(zjgVar2)) {
                }
                i4 |= i9;
            } else {
                zjgVar2 = zjgVar;
            }
            i4 |= i9;
        } else {
            zjgVar2 = zjgVar;
        }
        i7 = i4 | 1572864;
        if ((599187 & i7) != 599186) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (uu5Var.Y(i7 & 1, z5)) {
            uu5Var.d0();
            if ((i & 1) != 0) {
                if (i8 != 0) {
                    sr9Var4 = pr9.q;
                } else {
                    sr9Var4 = sr9Var2;
                }
                if (i5 == 0) {
                }
                if ((i2 & 32) != 0) {
                    cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
                    zjgVar5 = cn2Var.p0;
                    j = cn2Var.p;
                    if (zjgVar5 == null) {
                        zjgVar6 = new zjg(dn2.d(cn2Var, 9), dn2.d(cn2Var, 25), dn2.d(cn2Var, 10), dn2.d(cn2Var, 23), dn2.d(cn2Var, 38), dn2.d(cn2Var, 23), dn2.d(cn2Var, 38), rn3.u(wl2.c(1.0f, dn2.d(cn2Var, 34)), j), rn3.u(wl2.c(0.12f, dn2.d(cn2Var, 17)), j), rn3.u(wl2.c(0.38f, dn2.d(cn2Var, 17)), j), rn3.u(wl2.c(0.38f, dn2.d(cn2Var, 17)), j), rn3.u(wl2.c(0.12f, dn2.d(cn2Var, 38)), j), rn3.u(wl2.c(0.12f, dn2.d(cn2Var, 17)), j), rn3.u(wl2.c(0.38f, dn2.d(cn2Var, 38)), j));
                        cn2Var.p0 = zjgVar6;
                    } else {
                        zjgVar6 = zjgVar5;
                    }
                    i7 &= -458753;
                    zjgVar2 = zjgVar6;
                }
                sr9Var2 = sr9Var4;
                zjgVar4 = zjgVar2;
                z7 = z8;
            } else {
                if (i8 != 0) {
                    sr9Var4 = pr9.q;
                } else {
                    sr9Var4 = sr9Var2;
                }
                if (i5 == 0) {
                }
                if ((i2 & 32) != 0) {
                    cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
                    zjgVar5 = cn2Var.p0;
                    j = cn2Var.p;
                    if (zjgVar5 == null) {
                        zjgVar6 = new zjg(dn2.d(cn2Var, 9), dn2.d(cn2Var, 25), dn2.d(cn2Var, 10), dn2.d(cn2Var, 23), dn2.d(cn2Var, 38), dn2.d(cn2Var, 23), dn2.d(cn2Var, 38), rn3.u(wl2.c(1.0f, dn2.d(cn2Var, 34)), j), rn3.u(wl2.c(0.12f, dn2.d(cn2Var, 17)), j), rn3.u(wl2.c(0.38f, dn2.d(cn2Var, 17)), j), rn3.u(wl2.c(0.38f, dn2.d(cn2Var, 17)), j), rn3.u(wl2.c(0.12f, dn2.d(cn2Var, 38)), j), rn3.u(wl2.c(0.12f, dn2.d(cn2Var, 17)), j), rn3.u(wl2.c(0.38f, dn2.d(cn2Var, 38)), j));
                        cn2Var.p0 = zjgVar6;
                    } else {
                        zjgVar6 = zjgVar5;
                    }
                    i7 &= -458753;
                    zjgVar2 = zjgVar6;
                }
                sr9Var2 = sr9Var4;
                zjgVar4 = zjgVar2;
                z7 = z8;
            }
            uu5Var.s();
            fje fjeVarB7 = kje.b(6, uu5Var);
            fje fjeVarB8 = kje.b(6, uu5Var);
            if (z7) {
                if (z2) {
                    j2 = zjgVar4.a;
                } else {
                    j2 = zjgVar4.d;
                }
            } else if (z2) {
                j2 = zjgVar4.h;
            } else {
                j2 = zjgVar4.k;
            }
            if (z7) {
                if (z2) {
                    j3 = zjgVar4.c;
                } else {
                    j3 = zjgVar4.g;
                }
            } else if (z2) {
                j3 = zjgVar4.j;
            } else {
                j3 = zjgVar4.n;
            }
            if (z7) {
                if (z2) {
                    j4 = zjgVar4.b;
                } else {
                    j4 = zjgVar4.e;
                }
            } else if (z2) {
                j4 = zjgVar4.i;
            } else {
                j4 = zjgVar4.l;
            }
            j5 = 0;
            if (z7) {
                if (!z2) {
                    j6 = zjgVar4.f;
                    j5 = j6;
                }
            } else if (!z2) {
                j6 = zjgVar4.m;
                j5 = j6;
            }
            sr9 sr9Var8 = sr9Var2;
            t(sr9Var8, gt5Var, z2, z7, fjeVarB7, fjeVarB8, j2, j3, j4, j5, uu5Var, ((i7 >> 6) & 14) | (i7 & 112) | ((i7 << 6) & 896) | ((i7 >> 3) & 7168) | ((i7 << 3) & 57344), (i7 >> 15) & 112);
            z6 = z7;
            zjgVar3 = zjgVar4;
            sr9Var3 = sr9Var8;
        } else {
            uu5Var.b0();
            z6 = z4;
            sr9Var3 = sr9Var2;
            zjgVar3 = zjgVar2;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new f24(z2, gt5Var, sr9Var3, z6, zjgVar3, i, i2);
        }
    }

    public static final void t(final sr9 sr9Var, final gt5 gt5Var, final boolean z2, final boolean z3, final fje fjeVar, final fje fjeVar2, long j, final long j2, final long j3, final long j4, uu5 uu5Var, final int i, final int i2) {
        int i3;
        int i4;
        int i5;
        long j5;
        uu5 uu5Var2;
        pr9 pr9Var;
        int i6;
        boolean z4;
        c3a c3aVar;
        sr9 sr9VarT0;
        uu5Var.k0(366684679);
        if ((i & 6) == 0) {
            i3 = (uu5Var.g(sr9Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= uu5Var.i(gt5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= uu5Var.h(z2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= uu5Var.h(z3) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= uu5Var.i(null) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= uu5Var.g(fjeVar) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i3 |= uu5Var.g(fjeVar2) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i3 |= uu5Var.f(j) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i4 = i3 | (uu5Var.f(j2) ? 67108864 : 33554432);
        } else {
            i4 = i3;
        }
        if ((i & 805306368) == 0) {
            i4 |= uu5Var.f(j3) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i5 = i2 | (uu5Var.f(j4) ? 4 : 2);
        } else {
            i5 = i2;
        }
        if ((i2 & 48) == 0) {
            i5 |= uu5Var.g(null) ? 32 : 16;
        }
        if (uu5Var.Y(i4 & 1, ((306783379 & i4) == 306783378 && (i5 & 19) == 18) ? false : true)) {
            uu5Var.i0(1801881012);
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                objT = tb2.h(uu5Var);
            }
            c3a c3aVar2 = (c3a) objT;
            uu5Var.r(false);
            pr9 pr9Var2 = pr9.q;
            if (gt5Var != null) {
                yk6 yk6Var = x57.a;
                c3aVar = c3aVar2;
                uu5Var2 = uu5Var;
                pr9Var = pr9Var2;
                i6 = 2;
                z4 = z2;
                sr9VarT0 = o7g.t0(lm9.q, z4, c3aVar, null, z3, new hgd(2), gt5Var);
            } else {
                pr9Var = pr9Var2;
                uu5Var2 = uu5Var;
                i6 = 2;
                z4 = z2;
                c3aVar = c3aVar2;
                sr9VarT0 = pr9Var;
            }
            ((ggd) uu5Var2.k(sfd.a)).getClass();
            sr9 sr9VarK = sr9Var.K(sr9VarT0);
            rg1 rg1Var = xe8.y;
            sr9 sr9VarK2 = v76.w(ual.d(ttf.m(ttf.z(sr9VarK, i6), 52.0f, 32.0f), 2.0f, j4, fjeVar2), j3, fjeVar2).K(pr9Var);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarK2);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z5 = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z5) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var2, wa9VarC);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF0);
            j5 = j;
            sr9 sr9VarW = v76.w(pz6.a(yn1.a.a(pr9Var, xe8.x).K(new l8h(c3aVar, z4, jn4.i0(1, uu5Var2))), c3aVar, sfd.a(false, 20.0f, 0L, null, 220)), j5, fjeVar);
            wa9 wa9VarC2 = tn1.c(rg1Var, false);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarW);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, wa9VarC2);
            tl8.P(e00Var2, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF1);
            uu5Var2.i0(317283439);
            uu5Var2.r(false);
            uu5Var2.r(true);
            uu5Var2.r(true);
        } else {
            j5 = j;
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            final long j6 = j5;
            f0dVarW.d = new ut5() { // from class: akg
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(i | 1);
                    int iK2 = nal.K(i2);
                    hoe.t(sr9Var, gt5Var, z2, z3, fjeVar, fjeVar2, j6, j2, j3, j4, (uu5) obj, iK, iK2);
                    return woi.a;
                }
            };
        }
    }

    public static final void u(boolean z2, et5 et5Var, cz2 cz2Var, uu5 uu5Var, int i) {
        uu5Var.k0(1255349888);
        int i2 = (uu5Var.h(z2) ? 4 : 2) | i | (uu5Var.i(et5Var) ? 32 : 16);
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarW = v76.w(ttf.f(pr9Var, 1.0f), qf2.g(((pl8) uu5Var.k(sl8.a)).a.G, uu5Var), qt.e);
            hgd hgdVar = new hgd(2);
            boolean z3 = (i2 & 112) == 32;
            Object objT = uu5Var.T();
            if (z3 || objT == a13.a) {
                objT = new qf(et5Var, (byte) 8);
                uu5Var.t0(objT);
            }
            sr9 sr9VarI0 = leg.I0(16.0f, 8.0f, 4.0f, 8.0f, ttf.j(o7g.v0(sr9VarW, z2, hgdVar, (gt5) objT), 56.0f, 0.0f, 2));
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var, 48);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarI0);
            u03.d.getClass();
            uu5Var.m0();
            boolean z4 = uu5Var.T;
            za7 za7Var = ci7.l0;
            if (z4) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var, xhdVarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var, numValueOf);
            tl8.K(uu5Var);
            e00 e00Var4 = akd.w;
            xj7 xj7VarH = bvc.h(uu5Var, sr9VarF0, e00Var4, 1.0f, true);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, xj7VarH);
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
            fk2.t(6, cz2Var, uu5Var, true);
            lt4.g(z2, null, leg.H0(pr9Var, 12.0f, 0.0f, 2), false, uu5Var, (i2 & 14) | 432, 8);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new jd0(z2, et5Var, cz2Var, i);
        }
    }

    public static final void v(hw0 hw0Var, boolean z2, boolean z3, boolean z4, boolean z5, et5 et5Var, et5 et5Var2, uu5 uu5Var, int i) {
        long jL0;
        boolean z6;
        String strD0;
        String str;
        uu5 uu5Var2 = uu5Var;
        boolean z7 = hw0Var.b;
        wv0 wv0Var = hw0Var.a;
        uu5Var2.k0(1453199597);
        int i2 = i | (uu5Var2.i(hw0Var) ? 4 : 2) | (uu5Var2.h(z2) ? 32 : 16) | (uu5Var2.h(z3) ? 256 : 128) | (uu5Var2.h(z4) ? 2048 : 1024) | (uu5Var2.h(z5) ? 16384 : 8192) | (uu5Var2.i(et5Var) ? 131072 : 65536) | (uu5Var2.i(et5Var2) ? 1048576 : 524288);
        if (uu5Var2.Y(i2 & 1, (599187 & i2) != 599186)) {
            ykg ykgVar = new ykg(wv0Var);
            long jT = c6e.T(ykgVar);
            a9h a9hVarX0 = c6e.x0(hw0Var, z2);
            z3g z3gVar = new z3g(16.0f, 16.0f, 16.0f, 16.0f);
            if (z2) {
                uu5Var2.i0(-1000749644);
                jL0 = wl2.c(a7e.W0(uu5Var2) ? 0.12f : 0.078f, jT);
                z6 = false;
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(-1000649514);
                jL0 = dbg.l0(uu5Var2);
                z6 = false;
                uu5Var2.r(false);
            }
            long j = jL0;
            if (z4) {
                strD0 = cg5.l(uu5Var2, 660466720, R.string.backend_tile_state_syncing, uu5Var2, z6);
            } else if (z3) {
                strD0 = cg5.l(uu5Var2, 660468905, R.string.backend_set_as_active_disabled_hint, uu5Var2, z6);
            } else if (a9hVarX0 == a9h.q) {
                uu5Var2.i0(-1000201968);
                uu5Var2.r(z6);
                strD0 = null;
            } else {
                uu5Var2.i0(-1000161605);
                Integer numS = rpe.S(a9hVarX0);
                if (numS == null) {
                    uu5Var2.i0(-1000161606);
                    uu5Var2.r(z6);
                    strD0 = null;
                } else {
                    uu5Var2.i0(-1000161605);
                    strD0 = ual.d0(numS.intValue(), uu5Var2);
                    uu5Var2.r(z6);
                }
                uu5Var2.r(z6);
            }
            String str2 = hw0Var.e;
            if (str2 == null || !z7 || xcg.X0(str2)) {
                str2 = null;
            }
            if (!hw0Var.b() && (str = hw0Var.k) != null) {
                str2 = str;
            }
            pr9 pr9Var = pr9.q;
            sr9 sr9VarG0 = leg.G0(ayc.q(v76.w(dtk.g(h8e.k(ttf.f(pr9Var, 1.0f), z3 ? 0.5f : 1.0f), z3gVar), j, qt.e), !z3, null, new hgd(0), et5Var, 10), 14.0f, 8.0f);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarG0);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z8 = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z8) {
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
            a(hw0Var, ykgVar, uu5Var2, i2 & 14);
            ayc.k(uu5Var2, ttf.t(pr9Var, 12.0f));
            rpe.z(e77.n(wv0Var, uu5Var2), z7 ? c6e.V(hw0Var.h) : null, ql2.R0(ze0.M0(new String[]{str2, strD0}), " · ", null, null, null, 62), a9hVarX0 == a9h.w, a9hVarX0 == a9h.x, new xj7(1.0f, true), null, uu5Var, 0, 64);
            if (z7 || z3) {
                uu5Var2 = uu5Var;
                if ((z2 && z5) || z4) {
                    uu5Var2.i0(1550746530);
                    r4c.a(ttf.p(leg.F0(pr9Var, 3.0f), 18.0f), jT, 2.0f, 0L, 0, 0.0f, uu5Var, 390, 56);
                    uu5Var2 = uu5Var;
                    uu5Var2.r(false);
                } else if (z2) {
                    uu5Var2.i0(1550953362);
                    jw6 jw6VarB = cz1.b;
                    if (jw6VarB == null) {
                        iw6 iw6Var = new iw6("Rounded.CheckCircle", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        h1g h1gVar = new h1g(-72057594037927936L);
                        q6b q6bVarI = tb2.i(12.0f, 2.0f);
                        q6bVarI.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
                        q6bVarI.m(4.48f, 10.0f, 10.0f, 10.0f);
                        q6bVarI.m(10.0f, -4.48f, 10.0f, -10.0f);
                        q6bVarI.l(17.52f, 2.0f, 12.0f, 2.0f);
                        lra.y(q6bVarI, 9.29f, 16.29f, 5.7f, 12.7f);
                        q6bVarI.e(-0.39f, -0.39f, -0.39f, -1.02f, 0.0f, -1.41f);
                        q6bVarI.e(0.39f, -0.39f, 1.02f, -0.39f, 1.41f, 0.0f);
                        q6bVarI.h(10.0f, 14.17f);
                        q6bVarI.i(6.88f, -6.88f);
                        q6bVarI.e(0.39f, -0.39f, 1.02f, -0.39f, 1.41f, 0.0f);
                        q6bVarI.e(0.39f, 0.39f, 0.39f, 1.02f, 0.0f, 1.41f);
                        q6bVarI.i(-7.59f, 7.59f);
                        q6bVarI.e(-0.38f, 0.39f, -1.02f, 0.39f, -1.41f, 0.0f);
                        q6bVarI.c();
                        iw6.a(iw6Var, q6bVarI.a, 0, h1gVar);
                        jw6VarB = iw6Var.b();
                        cz1.b = jw6VarB;
                    }
                    rs6.a(jw6VarB, null, ttf.p(pr9Var, 24.0f), jT, uu5Var2, 432, 0);
                    uu5Var2.r(false);
                } else {
                    uu5Var2.i0(1551154521);
                    uu5Var2.r(false);
                }
            } else {
                uu5Var.i0(-1612564780);
                sr9 sr9VarF1 = leg.F0(ayc.q(dtk.g(pr9Var, khd.a), false, null, null, et5Var2, 15), 4.0f);
                wa9 wa9VarC = tn1.c(xe8.u, false);
                int iHashCode2 = Long.hashCode(uu5Var.U);
                scb scbVarM2 = uu5Var.m();
                sr9 sr9VarF2 = v7h.f0(uu5Var, sr9VarF1);
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(za7Var);
                } else {
                    uu5Var.w0();
                }
                tl8.P(e00Var, uu5Var, wa9VarC);
                tl8.P(e00Var2, uu5Var, scbVarM2);
                tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
                tl8.P(e00Var4, uu5Var, sr9VarF2);
                if (hw0Var.d) {
                    uu5Var.i0(176839029);
                    r4h.b(ual.d0(R.string.session_expired_reconnect, uu5Var), null, jT, null, qt.D(13), null, po5.z, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var, 1597440, 0, 262058);
                    uu5Var2 = uu5Var;
                    uu5Var2.r(false);
                } else {
                    uu5Var2 = uu5Var;
                    uu5Var2.i0(177125469);
                    rpe.x(jT, uu5Var2, 0);
                    uu5Var2.r(false);
                }
                uu5Var2.r(true);
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ez0(hw0Var, z2, z3, z4, z5, et5Var, et5Var2, i, (byte) 1);
        }
    }

    public static final void w(final String str, final boolean z2, final float f, final String str2, uu5 uu5Var, final int i) {
        f0d f0dVarW;
        ut5 ut5Var;
        uu5Var.k0(-1292797489);
        int i2 = (uu5Var.g(str) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            i2 |= uu5Var.h(z2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.d(f) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var.g(str2) ? 2048 : 1024;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            if (z2) {
                uu5Var.i0(-758044237);
                uu5Var.r(false);
                pr9 pr9Var = pr9.q;
                sr9 sr9VarH = ttf.h(ttf.t(pr9Var, f), (0.42f * f) + 0.0f);
                float f2 = cf4.b(f, 100.0f) > 0 ? 16.0f : 6.0f;
                sr9 sr9VarW = v76.w(dtk.g(sr9VarH, new z3g(f2, f2, f2, f2)), ((pl8) uu5Var.k(sl8.a)).a.r, qt.e);
                wa9 wa9VarC = tn1.c(xe8.u, false);
                int iHashCode = Long.hashCode(uu5Var.U);
                scb scbVarM = uu5Var.m();
                sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarW);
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
                if (str != null) {
                    uu5Var.i0(952180956);
                    qgl.a(str, null, yn1.a.b(pr9Var), s73.a, uu5Var, (i2 & 14) | 1572912, 1976);
                } else {
                    uu5Var.i0(952301081);
                }
                uu5Var.r(false);
                uu5Var.r(true);
            } else {
                uu5Var.i0(-758151869);
                fcb.k(str, f, null, str2, null, uu5Var, (i2 & 14) | ((i2 >> 3) & 112) | (i2 & 7168), 20);
                uu5Var.r(false);
                f0dVarW = uu5Var.w();
                if (f0dVarW == null) {
                    return;
                }
                final byte b = 0;
                ut5Var = new ut5() { // from class: md0
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        byte b2 = b;
                        woi woiVar = woi.a;
                        short s = i;
                        switch (b2) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iK = nal.K(s | 1);
                                hoe.w(str, z2, f, str2, (uu5) obj, iK);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iK2 = nal.K(s | 1);
                                hoe.w(str, z2, f, str2, (uu5) obj, iK2);
                                break;
                        }
                        return woiVar;
                    }
                };
            }
            f0dVarW.d = ut5Var;
        }
        uu5Var.b0();
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            final byte b2 = 1;
            ut5Var = new ut5() { // from class: md0
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    byte b3 = b2;
                    woi woiVar = woi.a;
                    short s = i;
                    switch (b3) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iK = nal.K(s | 1);
                            hoe.w(str, z2, f, str2, (uu5) obj, iK);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iK2 = nal.K(s | 1);
                            hoe.w(str, z2, f, str2, (uu5) obj, iK2);
                            break;
                    }
                    return woiVar;
                }
            };
            f0dVarW.d = ut5Var;
        }
    }

    public static final t5h x(uu5 uu5Var) {
        return t5h.a(((pl8) uu5Var.k(sl8.a)).b.o, 0L, 0L, null, null, 0L, null, 0L, null, null, ku7.c, 10485759);
    }

    public static jw y() {
        if (jw.e) {
            return new jw();
        }
        return null;
    }

    public static final long z(dh7 dh7Var, dh7 dh7Var2, long j) {
        b1d b1dVarW = dh7Var2.W(dh7Var, false);
        float f = b1dVarW.a;
        float fIntBitsToFloat = (Float.intBitsToFloat((int) (j >> 32)) * (b1dVarW.c - f)) + f;
        float f2 = b1dVarW.b;
        float fIntBitsToFloat2 = (Float.intBitsToFloat((int) (j & 4294967295L)) * (b1dVarW.d - f2)) + f2;
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
    }
}
