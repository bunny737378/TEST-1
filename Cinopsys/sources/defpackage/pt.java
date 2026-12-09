package defpackage;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.res.Resources;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import android.text.SpannableString;
import android.text.style.BackgroundColorSpan;
import android.text.style.ClickableSpan;
import android.text.style.ScaleXSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.URLSpan;
import android.text.style.UnderlineSpan;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class pt extends n4 implements View.OnAttachStateChangeListener, AccessibilityManager.AccessibilityStateChangeListener, AccessibilityManager.TouchExplorationStateChangeListener {
    public static final z2a e0 = m47.a(R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31);
    public final lt A;
    public int B;
    public int C;
    public b5 D;
    public b5 E;
    public boolean F;
    public final a3a G;
    public final a3a H;
    public final j2g I;
    public final j2g J;
    public int K;
    public Integer L;
    public final xe0 M;
    public final rp1 N;
    public boolean O;
    public mt P;
    public a3a Q;
    public final b3a R;
    public final y2a S;
    public final y2a T;
    public final String U;
    public final String V;
    public final fsc W;
    public final a3a X;
    public e8e Y;
    public boolean Z;
    public final y2a a0;
    public final n0 b0;
    public final ArrayList c0;
    public final ht d0;
    public final gt v;
    public boolean x;
    public int w = Integer.MIN_VALUE;
    public final ht y = new ht(this, 0);
    public long z = 100;

    public pt(gt gtVar) {
        this.v = gtVar;
        new Handler(Looper.getMainLooper());
        this.A = new lt(this);
        this.B = Integer.MIN_VALUE;
        this.C = Integer.MIN_VALUE;
        this.G = new a3a();
        this.H = new a3a();
        this.I = new j2g(0);
        this.J = new j2g(0);
        this.K = -1;
        this.M = new xe0(0);
        this.N = rn3.d(1, 6, null);
        this.O = true;
        a3a a3aVar = q47.a;
        a3aVar.getClass();
        this.Q = a3aVar;
        this.R = new b3a();
        this.S = new y2a();
        this.T = new y2a();
        this.U = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALBEFORE_VAL";
        this.V = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALAFTER_VAL";
        this.W = new fsc((byte) 13);
        this.X = new a3a();
        this.Y = new e8e(gtVar.getSemanticsOwner().a(), a3aVar);
        int i = j47.a;
        this.a0 = new y2a();
        gtVar.addOnAttachStateChangeListener(this);
        this.b0 = new n0(this, (byte) 2);
        this.c0 = new ArrayList();
        this.d0 = new ht(this, (byte) 1);
    }

    public static /* synthetic */ void C(pt ptVar, int i, int i2, Integer num, int i3) {
        if ((i3 & 4) != 0) {
            num = null;
        }
        ptVar.B(i, i2, num, null);
    }

    public static Rect I(uua uuaVar, float f, float f2) {
        if (!(uuaVar instanceof sua) && !(uuaVar instanceof tua)) {
            return null;
        }
        b1d b1dVarA = uuaVar.a();
        return new Rect((int) (b1dVarA.a + f), (int) (b1dVarA.b + f2), (int) (b1dVarA.c + f), (int) (b1dVarA.d + f2));
    }

    public static float[] K(uua uuaVar) {
        if (!(uuaVar instanceof tua)) {
            return null;
        }
        ghd ghdVar = ((tua) uuaVar).a;
        long j = ghdVar.h;
        long j2 = ghdVar.g;
        long j3 = ghdVar.f;
        long j4 = ghdVar.e;
        return new float[]{Float.intBitsToFloat((int) (j4 >> 32)), Float.intBitsToFloat((int) (j4 & 4294967295L)), Float.intBitsToFloat((int) (j3 >> 32)), Float.intBitsToFloat((int) (j3 & 4294967295L)), Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)), Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L))};
    }

    public static Region L(uua uuaVar, float f, float f2) {
        if (!(uuaVar instanceof rua)) {
            return null;
        }
        ew ewVar = ((rua) uuaVar).a;
        b1d b1dVarL = ewVar.h().l(f, f2);
        Region region = new Region(new Rect((int) (b1dVarL.a + 0.0f), (int) (b1dVarL.b + 0.0f), (int) (b1dVarL.c + 0.0f), (int) (b1dVarL.d + 0.0f)));
        Region region2 = new Region();
        if (ewVar == null) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        Path path = ewVar.a;
        path.offset(f, f2);
        region2.setPath(path, region);
        return region2;
    }

    public static CharSequence M(CharSequence charSequence) {
        if (charSequence.length() != 0) {
            int i = 100000;
            if (charSequence.length() > 100000) {
                if (Character.isHighSurrogate(charSequence.charAt(99999)) && Character.isLowSurrogate(charSequence.charAt(100000))) {
                    i = 99999;
                }
                CharSequence charSequenceSubSequence = charSequence.subSequence(0, i);
                charSequenceSubSequence.getClass();
                return charSequenceSubSequence;
            }
        }
        return charSequence;
    }

    public static String p(d8e d8eVar) {
        b40 b40Var;
        if (d8eVar != null) {
            w7e w7eVar = d8eVar.d;
            y3a y3aVar = w7eVar.q;
            k8e k8eVar = i8e.a;
            if (y3aVar.c(k8eVar)) {
                return a78.a((List) w7eVar.d(k8eVar), ",", null, 62);
            }
            k8e k8eVar2 = i8e.H;
            if (y3aVar.c(k8eVar2)) {
                Object objG = y3aVar.g(k8eVar2);
                if (objG == null) {
                    objG = null;
                }
                b40 b40Var2 = (b40) objG;
                if (b40Var2 != null) {
                    return b40Var2.t;
                }
            } else {
                Object objG2 = y3aVar.g(i8e.D);
                if (objG2 == null) {
                    objG2 = null;
                }
                List list = (List) objG2;
                if (list != null && (b40Var = (b40) ql2.M0(list)) != null) {
                    return b40Var.t;
                }
            }
        }
        return null;
    }

    public static final boolean v(spd spdVar, float f) {
        et5 et5Var = spdVar.a;
        if (f >= 0.0f || ((Number) et5Var.b()).floatValue() <= 0.0f) {
            return f > 0.0f && ((Number) et5Var.b()).floatValue() < ((Number) spdVar.b.b()).floatValue();
        }
        return true;
    }

    public static final boolean w(spd spdVar) {
        et5 et5Var = spdVar.a;
        if (((Number) et5Var.b()).floatValue() > 0.0f) {
            return true;
        }
        ((Number) et5Var.b()).floatValue();
        ((Number) spdVar.b.b()).floatValue();
        return false;
    }

    public static final boolean x(spd spdVar) {
        et5 et5Var = spdVar.a;
        if (((Number) et5Var.b()).floatValue() < ((Number) spdVar.b.b()).floatValue()) {
            return true;
        }
        ((Number) et5Var.b()).floatValue();
        return false;
    }

    public final boolean A(AccessibilityEvent accessibilityEvent) {
        if (!s()) {
            return false;
        }
        if (accessibilityEvent.getEventType() == 2048 || accessibilityEvent.getEventType() == 32768) {
            this.F = true;
        }
        try {
            return ((Boolean) this.y.j(accessibilityEvent)).booleanValue();
        } finally {
            this.F = false;
        }
    }

    public final boolean B(int i, int i2, Integer num, List list) {
        if (i == Integer.MIN_VALUE || !s()) {
            return false;
        }
        AccessibilityEvent accessibilityEventK = k(i, i2);
        if (num != null) {
            accessibilityEventK.setContentChangeTypes(num.intValue());
        }
        if (list != null) {
            accessibilityEventK.setContentDescription(a78.a(list, ",", null, 62));
        }
        return A(accessibilityEventK);
    }

    public final void D(int i, int i2, String str) {
        AccessibilityEvent accessibilityEventK = k(y(i), 32);
        accessibilityEventK.setContentChangeTypes(i2);
        if (str != null) {
            accessibilityEventK.getText().add(str);
        }
        A(accessibilityEventK);
    }

    public final void E(int i) {
        mt mtVar = this.P;
        if (mtVar != null) {
            if (i != mtVar.d().f) {
                return;
            }
            if (SystemClock.uptimeMillis() - mtVar.f() <= 1000) {
                AccessibilityEvent accessibilityEventK = k(y(mtVar.d().f), 131072);
                accessibilityEventK.setFromIndex(mtVar.b());
                accessibilityEventK.setToIndex(mtVar.e());
                accessibilityEventK.setAction(mtVar.a());
                accessibilityEventK.setMovementGranularity(mtVar.c());
                accessibilityEventK.getText().add(p(mtVar.d()));
                A(accessibilityEventK);
            }
        }
        this.P = null;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0284  */
    /* JADX WARN: Code duplicated, block: B:102:0x029c  */
    /* JADX WARN: Code duplicated, block: B:104:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:106:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:108:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:111:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:114:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:117:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:120:0x02df  */
    /* JADX WARN: Code duplicated, block: B:121:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:125:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:127:0x02f5 A[LOOP:4: B:123:0x02e5->B:127:0x02f5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:132:0x0303  */
    /* JADX WARN: Code duplicated, block: B:134:0x0316 A[LOOP:5: B:130:0x02ff->B:134:0x0316, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:138:0x0329  */
    /* JADX WARN: Code duplicated, block: B:140:0x0333  */
    /* JADX WARN: Code duplicated, block: B:143:0x033e  */
    /* JADX WARN: Code duplicated, block: B:144:0x0340  */
    /* JADX WARN: Code duplicated, block: B:148:0x034b  */
    /* JADX WARN: Code duplicated, block: B:150:0x0353  */
    /* JADX WARN: Code duplicated, block: B:153:0x035c  */
    /* JADX WARN: Code duplicated, block: B:154:0x035e  */
    /* JADX WARN: Code duplicated, block: B:157:0x0367 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:160:0x036e  */
    /* JADX WARN: Code duplicated, block: B:162:0x0372 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:165:0x0378  */
    /* JADX WARN: Code duplicated, block: B:167:0x037b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:169:0x039f  */
    /* JADX WARN: Code duplicated, block: B:172:0x03be  */
    /* JADX WARN: Code duplicated, block: B:175:0x03c6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:177:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:180:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:181:0x0408  */
    /* JADX WARN: Code duplicated, block: B:183:0x041a  */
    /* JADX WARN: Code duplicated, block: B:185:0x0420  */
    /* JADX WARN: Code duplicated, block: B:192:0x0462  */
    /* JADX WARN: Code duplicated, block: B:226:0x050b  */
    /* JADX WARN: Code duplicated, block: B:227:0x050d  */
    /* JADX WARN: Code duplicated, block: B:249:0x0558  */
    /* JADX WARN: Code duplicated, block: B:252:0x0566  */
    /* JADX WARN: Code duplicated, block: B:255:0x0572  */
    /* JADX WARN: Code duplicated, block: B:281:0x064e  */
    /* JADX WARN: Code duplicated, block: B:301:0x02fc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:302:0x02fe A[EDGE_INSN: B:302:0x02fe->B:129:0x02fe BREAK  A[LOOP:4: B:123:0x02e5->B:127:0x02f5], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:303:0x0319 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:304:0x031b A[EDGE_INSN: B:304:0x031b->B:136:0x031b BREAK  A[LOOP:5: B:130:0x02ff->B:134:0x0316], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x0109  */
    /* JADX WARN: Code duplicated, block: B:45:0x0111  */
    /* JADX WARN: Code duplicated, block: B:47:0x011c  */
    /* JADX WARN: Code duplicated, block: B:50:0x0132  */
    /* JADX WARN: Code duplicated, block: B:52:0x013a  */
    /* JADX WARN: Code duplicated, block: B:53:0x014d  */
    /* JADX WARN: Code duplicated, block: B:55:0x0159  */
    /* JADX WARN: Code duplicated, block: B:57:0x0172  */
    /* JADX WARN: Code duplicated, block: B:59:0x017a  */
    /* JADX WARN: Code duplicated, block: B:60:0x018a  */
    /* JADX WARN: Code duplicated, block: B:62:0x0192  */
    /* JADX WARN: Code duplicated, block: B:63:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:65:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:67:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:96:0x024a  */
    /* JADX WARN: Code duplicated, block: B:99:0x0270  */
    public final void F(p47 p47Var) {
        Integer num;
        Integer num2;
        ArrayList arrayList;
        ArrayList arrayList2;
        int[] iArr;
        long[] jArr;
        int i;
        int i2;
        Integer num3;
        Integer num4;
        ArrayList arrayList3;
        ArrayList arrayList4;
        int[] iArr2;
        long[] jArr2;
        int i3;
        int i4;
        int i5;
        w7e w7eVar;
        d8e d8eVar;
        int i6;
        boolean z;
        boolean z2;
        int i7;
        y3a y3aVar;
        ci7 ci7Var;
        int i8;
        w7e w7eVar2;
        ArrayList arrayList5;
        long j;
        int i9;
        boolean z3;
        k8e k8eVar;
        k8e k8eVar2;
        k8e k8eVar3;
        String str;
        Integer num5;
        ArrayList arrayList6;
        k8e k8eVar4;
        gqd gqdVarS;
        Object objG;
        Object objG2;
        boolean z4;
        int i10;
        Object objG3;
        b40 b40Var;
        String str2;
        Integer num6;
        Object objG4;
        b40 b40Var2;
        Object objG5;
        CharSequence charSequence;
        CharSequence charSequenceM;
        int length;
        int length2;
        Integer num7;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        k8e k8eVar5;
        int i17;
        boolean z5;
        boolean zC;
        boolean z6;
        boolean z7;
        Integer num8;
        AccessibilityEvent accessibilityEventL;
        Object objG6;
        Object objG7;
        Object objG8;
        hgd hgdVar;
        ci7 ci7Var2;
        String str3;
        p47 p47Var2 = p47Var;
        Integer num9 = 64;
        ArrayList arrayList7 = this.c0;
        ArrayList arrayList8 = new ArrayList(arrayList7);
        arrayList7.clear();
        int[] iArr3 = p47Var2.b;
        long[] jArr3 = p47Var2.a;
        int i18 = 2;
        int length3 = jArr3.length - 2;
        int i19 = 0;
        Integer num10 = 0;
        if (length3 < 0) {
            return;
        }
        int i20 = 0;
        while (true) {
            long j2 = jArr3[i20];
            int i21 = i18;
            int i22 = length3;
            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i23 = 8;
                int i24 = 8 - ((~(i20 - i22)) >>> 31);
                long j3 = j2;
                int i25 = i19;
                while (i25 < i24) {
                    if ((j3 & 255) < 128) {
                        int i26 = iArr3[(i20 << 3) + i25];
                        e8e e8eVar = (e8e) this.X.b(i26);
                        if (e8eVar != null) {
                            w7e w7eVar3 = e8eVar.a;
                            y3a y3aVar2 = w7eVar3.q;
                            ti tiVar = (ti) p47Var2.b(i26);
                            d8e d8eVarB = tiVar != null ? tiVar.b() : null;
                            if (d8eVarB == null) {
                                throw lra.g("no value for specified key");
                            }
                            int i27 = i23;
                            ci7 ci7Var3 = d8eVarB.c;
                            w7e w7eVar4 = d8eVarB.d;
                            iArr2 = iArr3;
                            int i28 = d8eVarB.f;
                            jArr2 = jArr3;
                            y3a y3aVar3 = w7eVar4.q;
                            i5 = i20;
                            Object[] objArr = y3aVar3.b;
                            Object[] objArr2 = y3aVar3.c;
                            long[] jArr4 = y3aVar3.a;
                            i2 = i25;
                            int length4 = jArr4.length - 2;
                            if (length4 >= 0) {
                                ci7 ci7Var4 = ci7Var3;
                                i4 = i24;
                                int i29 = 0;
                                z = false;
                                while (true) {
                                    long j4 = jArr4[i29];
                                    d8e d8eVar2 = d8eVarB;
                                    int i30 = i29;
                                    if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i31 = 8 - ((~(i30 - length4)) >>> 31);
                                        int i32 = 0;
                                        while (i32 < i31) {
                                            if ((j4 & 255) < 128) {
                                                int i33 = (i30 << 3) + i32;
                                                Object obj = objArr[i33];
                                                i8 = length4;
                                                Object obj2 = objArr2[i33];
                                                w7eVar2 = w7eVar3;
                                                k8e k8eVar6 = (k8e) obj;
                                                j = j4;
                                                k8e k8eVar7 = i8e.w;
                                                if (e77.i(k8eVar6, k8eVar7) || e77.i(k8eVar6, i8e.x)) {
                                                    gqd gqdVarS2 = ick.S(i26, arrayList8);
                                                    if (gqdVarS2 != null) {
                                                        z3 = false;
                                                    } else {
                                                        gqdVarS2 = new gqd(i26, arrayList7);
                                                        z3 = true;
                                                    }
                                                    arrayList7.add(gqdVarS2);
                                                } else {
                                                    z3 = false;
                                                }
                                                if (z3) {
                                                    k8eVar = i8e.d;
                                                    if (e77.i(k8eVar6, k8eVar)) {
                                                        obj2.getClass();
                                                        str3 = (String) obj2;
                                                        if (y3aVar2.c(k8eVar)) {
                                                            D(i26, i27, str3);
                                                        }
                                                    } else if (e77.i(k8eVar6, i8e.b)) {
                                                        C(this, y(i26), 2048, num9, 8);
                                                        C(this, y(i26), 2048, num10, 8);
                                                    } else {
                                                        arrayList5 = arrayList8;
                                                        if (e77.i(k8eVar6, i8e.M)) {
                                                            C(this, y(i26), 2048, 8192, 8);
                                                            C(this, y(i26), 2048, num10, 8);
                                                        } else if (e77.i(k8eVar6, i8e.Q)) {
                                                            C(this, y(i26), 2048, 3072, 8);
                                                        } else if (e77.i(k8eVar6, i8e.c)) {
                                                            C(this, y(i26), 2048, num9, 8);
                                                            C(this, y(i26), 2048, num10, 8);
                                                        } else {
                                                            k8eVar2 = i8e.L;
                                                            if (e77.i(k8eVar6, k8eVar2)) {
                                                                objG8 = y3aVar3.g(i8e.A);
                                                                if (objG8 == null) {
                                                                    objG8 = null;
                                                                }
                                                                hgdVar = (hgd) objG8;
                                                                if (hgdVar == null && hgdVar.a == 4) {
                                                                    Object objG9 = y3aVar3.g(k8eVar2);
                                                                    if (objG9 == null) {
                                                                        objG9 = null;
                                                                    }
                                                                    if (e77.i(objG9, Boolean.TRUE)) {
                                                                        AccessibilityEvent accessibilityEventK = k(y(i26), 4);
                                                                        d8eVar2 = d8eVar2;
                                                                        ci7 ci7Var5 = ci7Var4;
                                                                        d8e d8eVar3 = new d8e(d8eVar2.a, true, ci7Var5, w7eVar4);
                                                                        Object objG10 = d8eVar3.k().q.g(i8e.a);
                                                                        if (objG10 == null) {
                                                                            objG10 = null;
                                                                        }
                                                                        List list = (List) objG10;
                                                                        ci7Var2 = ci7Var5;
                                                                        String strA = list != null ? a78.a(list, ",", null, 62) : null;
                                                                        Object objG11 = d8eVar3.k().q.g(i8e.D);
                                                                        if (objG11 == null) {
                                                                            objG11 = null;
                                                                        }
                                                                        List list2 = (List) objG11;
                                                                        String strA2 = list2 != null ? a78.a(list2, ",", null, 62) : null;
                                                                        if (strA != null) {
                                                                            accessibilityEventK.setContentDescription(strA);
                                                                        }
                                                                        if (strA2 != null) {
                                                                            accessibilityEventK.getText().add(strA2);
                                                                        }
                                                                        A(accessibilityEventK);
                                                                    } else {
                                                                        ci7Var2 = ci7Var4;
                                                                        d8eVar2 = d8eVar2;
                                                                        C(this, y(i26), 2048, num10, 8);
                                                                    }
                                                                } else {
                                                                    ci7Var2 = ci7Var4;
                                                                    d8eVar2 = d8eVar2;
                                                                    C(this, y(i26), 2048, num9, 8);
                                                                    C(this, y(i26), 2048, num10, 8);
                                                                }
                                                                ci7Var4 = ci7Var2;
                                                            } else {
                                                                i31 = i31;
                                                                i32 = i32;
                                                                ci7Var4 = ci7Var4;
                                                                d8eVar2 = d8eVar2;
                                                                if (e77.i(k8eVar6, i8e.a)) {
                                                                    int iY = y(i26);
                                                                    obj2.getClass();
                                                                    B(iY, 2048, 4, (List) obj2);
                                                                } else {
                                                                    k8eVar3 = i8e.H;
                                                                    str = "";
                                                                    if (e77.i(k8eVar6, k8eVar3)) {
                                                                        if (y3aVar3.c(u7e.k)) {
                                                                            objG4 = y3aVar2.g(k8eVar3);
                                                                            if (objG4 == null) {
                                                                                objG4 = null;
                                                                            }
                                                                            b40Var2 = (b40) objG4;
                                                                            if (b40Var2 == null) {
                                                                                b40Var2 = "";
                                                                            }
                                                                            objG5 = y3aVar3.g(k8eVar3);
                                                                            if (objG5 == null) {
                                                                                objG5 = null;
                                                                            }
                                                                            charSequence = (b40) objG5;
                                                                            if (charSequence == null) {
                                                                                charSequence = "";
                                                                            }
                                                                            charSequenceM = M(charSequence);
                                                                            length = b40Var2.length();
                                                                            length2 = charSequence.length();
                                                                            num7 = num10;
                                                                            if (length > length2) {
                                                                                i11 = length2;
                                                                            } else {
                                                                                i11 = length;
                                                                            }
                                                                            num9 = num9;
                                                                            i12 = 0;
                                                                            while (true) {
                                                                                i13 = i11;
                                                                                if (i12 < i11) {
                                                                                    i14 = length;
                                                                                    break;
                                                                                }
                                                                                i14 = length;
                                                                                if (b40Var2.charAt(i12) == charSequence.charAt(i12)) {
                                                                                    break;
                                                                                }
                                                                                i12++;
                                                                                i11 = i13;
                                                                                length = i14;
                                                                            }
                                                                            i15 = 0;
                                                                            while (true) {
                                                                                if (i15 < i13 - i12) {
                                                                                    i16 = i15;
                                                                                    break;
                                                                                }
                                                                                i16 = i15;
                                                                                if (b40Var2.charAt((i14 - 1) - i15) == charSequence.charAt((length2 - 1) - i16)) {
                                                                                    break;
                                                                                } else {
                                                                                    i15 = i16 + 1;
                                                                                }
                                                                            }
                                                                            int i34 = (i14 - i16) - i12;
                                                                            int i35 = (length2 - i16) - i12;
                                                                            k8eVar5 = i8e.O;
                                                                            if (y3aVar2.c(k8eVar5)) {
                                                                                i17 = length2;
                                                                                objG7 = y3aVar2.g(i8e.P);
                                                                                if (objG7 == null) {
                                                                                    objG7 = null;
                                                                                }
                                                                                arrayList6 = arrayList7;
                                                                                boolean z8 = e77.i(objG7, Boolean.FALSE) ? false : true;
                                                                                if (y3aVar3.c(k8eVar5)) {
                                                                                    objG6 = y3aVar3.g(i8e.P);
                                                                                    if (objG6 == null) {
                                                                                        objG6 = null;
                                                                                    }
                                                                                    if (e77.i(objG6, Boolean.FALSE)) {
                                                                                        z5 = false;
                                                                                    } else {
                                                                                        z5 = true;
                                                                                    }
                                                                                } else {
                                                                                    z5 = false;
                                                                                }
                                                                                zC = y3aVar2.c(i8e.H);
                                                                                if (zC || z8 || !z5) {
                                                                                    z6 = false;
                                                                                } else {
                                                                                    z6 = true;
                                                                                }
                                                                                if (zC || !z8 || z5) {
                                                                                    z7 = false;
                                                                                } else {
                                                                                    z7 = true;
                                                                                }
                                                                                if (!z6 || z7) {
                                                                                    i9 = i26;
                                                                                    num8 = num7;
                                                                                    accessibilityEventL = l(y(i26), num8, num7, Integer.valueOf(i17), charSequenceM);
                                                                                } else {
                                                                                    accessibilityEventL = k(y(i26), 16);
                                                                                    accessibilityEventL.setFromIndex(i12);
                                                                                    accessibilityEventL.setRemovedCount(i34);
                                                                                    accessibilityEventL.setAddedCount(i35);
                                                                                    accessibilityEventL.setBeforeText(b40Var2);
                                                                                    accessibilityEventL.getText().add(charSequenceM);
                                                                                    i9 = i26;
                                                                                    num8 = num7;
                                                                                }
                                                                                accessibilityEventL.setClassName("android.widget.EditText");
                                                                                if (Build.VERSION.SDK_INT >= 37) {
                                                                                    kt.d(d8eVar2, accessibilityEventL);
                                                                                }
                                                                                A(accessibilityEventL);
                                                                                if (!z6 || z7) {
                                                                                    num6 = num8;
                                                                                    long j5 = ((h5h) w7eVar4.d(i8e.I)).a;
                                                                                    accessibilityEventL.setFromIndex((int) (j5 >> 32));
                                                                                    accessibilityEventL.setToIndex((int) (j5 & 4294967295L));
                                                                                    A(accessibilityEventL);
                                                                                } else {
                                                                                    num6 = num8;
                                                                                }
                                                                            } else {
                                                                                arrayList6 = arrayList7;
                                                                                i17 = length2;
                                                                            }
                                                                            if (y3aVar3.c(k8eVar5)) {
                                                                                z5 = false;
                                                                            } else {
                                                                                objG6 = y3aVar3.g(i8e.P);
                                                                                if (objG6 == null) {
                                                                                    objG6 = null;
                                                                                }
                                                                                if (e77.i(objG6, Boolean.FALSE)) {
                                                                                    z5 = true;
                                                                                } else {
                                                                                    z5 = false;
                                                                                }
                                                                            }
                                                                            zC = y3aVar2.c(i8e.H);
                                                                            if (zC) {
                                                                                z6 = false;
                                                                            } else {
                                                                                z6 = false;
                                                                            }
                                                                            if (zC) {
                                                                                z7 = false;
                                                                            } else {
                                                                                z7 = false;
                                                                            }
                                                                            if (z6) {
                                                                                i9 = i26;
                                                                                num8 = num7;
                                                                                accessibilityEventL = l(y(i26), num8, num7, Integer.valueOf(i17), charSequenceM);
                                                                            } else {
                                                                                i9 = i26;
                                                                                num8 = num7;
                                                                                accessibilityEventL = l(y(i26), num8, num7, Integer.valueOf(i17), charSequenceM);
                                                                            }
                                                                            accessibilityEventL.setClassName("android.widget.EditText");
                                                                            if (Build.VERSION.SDK_INT >= 37) {
                                                                                kt.d(d8eVar2, accessibilityEventL);
                                                                            }
                                                                            A(accessibilityEventL);
                                                                            if (z6) {
                                                                                num6 = num8;
                                                                                long j6 = ((h5h) w7eVar4.d(i8e.I)).a;
                                                                                accessibilityEventL.setFromIndex((int) (j6 >> 32));
                                                                                accessibilityEventL.setToIndex((int) (j6 & 4294967295L));
                                                                                A(accessibilityEventL);
                                                                            } else {
                                                                                num6 = num8;
                                                                                long j7 = ((h5h) w7eVar4.d(i8e.I)).a;
                                                                                accessibilityEventL.setFromIndex((int) (j7 >> 32));
                                                                                accessibilityEventL.setToIndex((int) (j7 & 4294967295L));
                                                                                A(accessibilityEventL);
                                                                            }
                                                                        } else {
                                                                            num6 = num10;
                                                                            y3aVar2 = y3aVar2;
                                                                            num9 = num9;
                                                                            arrayList6 = arrayList7;
                                                                            i9 = i26;
                                                                            C(this, y(i9), 2048, Integer.valueOf(i21), 8);
                                                                        }
                                                                        i8 = i8;
                                                                        num10 = num6;
                                                                    } else {
                                                                        num5 = num10;
                                                                        y3aVar2 = y3aVar2;
                                                                        num9 = num9;
                                                                        arrayList6 = arrayList7;
                                                                        i8 = i8;
                                                                        i9 = i26;
                                                                        k8eVar4 = i8e.I;
                                                                        if (e77.i(k8eVar6, k8eVar4)) {
                                                                            objG3 = y3aVar3.g(k8eVar3);
                                                                            if (objG3 == null) {
                                                                                objG3 = null;
                                                                            }
                                                                            b40Var = (b40) objG3;
                                                                            if (b40Var != null && (str2 = b40Var.t) != null) {
                                                                                str = str2;
                                                                            }
                                                                            long j8 = ((h5h) w7eVar4.d(k8eVar4)).a;
                                                                            num10 = num5;
                                                                            A(l(y(i9), Integer.valueOf((int) (j8 >> 32)), Integer.valueOf((int) (j8 & 4294967295L)), Integer.valueOf(str.length()), M(str)));
                                                                            E(i28);
                                                                        } else {
                                                                            num10 = num5;
                                                                            if (!e77.i(k8eVar6, k8eVar7) || e77.i(k8eVar6, i8e.x)) {
                                                                                u(ci7Var4);
                                                                                arrayList7 = arrayList6;
                                                                                gqdVarS = ick.S(i9, arrayList7);
                                                                                gqdVarS.getClass();
                                                                                objG = y3aVar3.g(k8eVar7);
                                                                                if (objG == null) {
                                                                                    objG = null;
                                                                                }
                                                                                gqdVarS.b((spd) objG);
                                                                                objG2 = y3aVar3.g(i8e.x);
                                                                                if (objG2 == null) {
                                                                                    objG2 = null;
                                                                                }
                                                                                gqdVarS.c((spd) objG2);
                                                                                if (gqdVarS.E()) {
                                                                                    this.v.getSnapshotObserver().a.d(gqdVarS, this.d0, new e5(gqdVarS, this, (byte) 5));
                                                                                }
                                                                            } else if (e77.i(k8eVar6, i8e.l)) {
                                                                                int iY2 = y(i28);
                                                                                obj2.getClass();
                                                                                if (((Boolean) obj2).booleanValue()) {
                                                                                    this.C = iY2;
                                                                                    i10 = 8;
                                                                                    A(k(iY2, 8));
                                                                                } else {
                                                                                    i10 = 8;
                                                                                    if (this.C == iY2) {
                                                                                        this.C = Integer.MIN_VALUE;
                                                                                    }
                                                                                }
                                                                                C(this, iY2, 2048, num10, i10);
                                                                            } else {
                                                                                k8e k8eVar8 = u7e.x;
                                                                                if (e77.i(k8eVar6, k8eVar8)) {
                                                                                    List list3 = (List) w7eVar4.d(k8eVar8);
                                                                                    Object objG12 = y3aVar2.g(k8eVar8);
                                                                                    if (objG12 == null) {
                                                                                        objG12 = null;
                                                                                    }
                                                                                    List list4 = (List) objG12;
                                                                                    if (list4 != null) {
                                                                                        z3a z3aVar = eod.a;
                                                                                        z3a z3aVar2 = new z3a();
                                                                                        int size = list3.size();
                                                                                        for (int i36 = 0; i36 < size; i36++) {
                                                                                            z3aVar2.a(((ei3) list3.get(i36)).b());
                                                                                        }
                                                                                        z3a z3aVar3 = new z3a();
                                                                                        int size2 = list4.size();
                                                                                        for (int i37 = 0; i37 < size2; i37++) {
                                                                                            z3aVar3.a(((ei3) list4.get(i37)).b());
                                                                                        }
                                                                                        if (z || !z3aVar2.equals(z3aVar3)) {
                                                                                            z4 = true;
                                                                                        } else {
                                                                                            z4 = false;
                                                                                        }
                                                                                    } else if (z || !list3.isEmpty()) {
                                                                                        z4 = true;
                                                                                    } else {
                                                                                        z4 = false;
                                                                                    }
                                                                                    z = z4;
                                                                                } else if (z || !(obj2 instanceof k4)) {
                                                                                    z = true;
                                                                                } else {
                                                                                    k4 k4Var = (k4) obj2;
                                                                                    Object objG13 = y3aVar2.g(k8eVar6);
                                                                                    if (objG13 == null) {
                                                                                        objG13 = null;
                                                                                    }
                                                                                    if (k4Var != objG13) {
                                                                                        if (objG13 instanceof k4) {
                                                                                            String str4 = k4Var.a;
                                                                                            k4 k4Var2 = (k4) objG13;
                                                                                            qt5 qt5Var = k4Var2.b;
                                                                                            if (!e77.i(str4, k4Var2.a) || (k4Var.b != null ? qt5Var == null : qt5Var != null)) {
                                                                                            }
                                                                                        }
                                                                                        z = true;
                                                                                    }
                                                                                    z = false;
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    arrayList7 = arrayList6;
                                                                }
                                                            }
                                                            i9 = i26;
                                                        }
                                                        arrayList7 = arrayList7;
                                                        i8 = i8;
                                                    }
                                                    arrayList5 = arrayList8;
                                                    arrayList7 = arrayList7;
                                                    i8 = i8;
                                                } else {
                                                    Object objG14 = y3aVar2.g(k8eVar6);
                                                    if (objG14 == null) {
                                                        objG14 = null;
                                                    }
                                                    if (e77.i(obj2, objG14)) {
                                                        arrayList5 = arrayList8;
                                                        arrayList7 = arrayList7;
                                                        i8 = i8;
                                                    } else {
                                                        k8eVar = i8e.d;
                                                        if (e77.i(k8eVar6, k8eVar)) {
                                                            obj2.getClass();
                                                            str3 = (String) obj2;
                                                            if (y3aVar2.c(k8eVar)) {
                                                                D(i26, i27, str3);
                                                            }
                                                        } else if (e77.i(k8eVar6, i8e.b)) {
                                                            C(this, y(i26), 2048, num9, 8);
                                                            C(this, y(i26), 2048, num10, 8);
                                                        } else {
                                                            arrayList5 = arrayList8;
                                                            if (e77.i(k8eVar6, i8e.M)) {
                                                                C(this, y(i26), 2048, 8192, 8);
                                                                C(this, y(i26), 2048, num10, 8);
                                                            } else if (e77.i(k8eVar6, i8e.Q)) {
                                                                C(this, y(i26), 2048, 3072, 8);
                                                            } else if (e77.i(k8eVar6, i8e.c)) {
                                                                C(this, y(i26), 2048, num9, 8);
                                                                C(this, y(i26), 2048, num10, 8);
                                                            } else {
                                                                k8eVar2 = i8e.L;
                                                                if (e77.i(k8eVar6, k8eVar2)) {
                                                                    objG8 = y3aVar3.g(i8e.A);
                                                                    if (objG8 == null) {
                                                                        objG8 = null;
                                                                    }
                                                                    hgdVar = (hgd) objG8;
                                                                    if (hgdVar == null) {
                                                                        ci7Var2 = ci7Var4;
                                                                        d8eVar2 = d8eVar2;
                                                                        C(this, y(i26), 2048, num9, 8);
                                                                        C(this, y(i26), 2048, num10, 8);
                                                                    } else {
                                                                        ci7Var2 = ci7Var4;
                                                                        d8eVar2 = d8eVar2;
                                                                        C(this, y(i26), 2048, num9, 8);
                                                                        C(this, y(i26), 2048, num10, 8);
                                                                    }
                                                                    ci7Var4 = ci7Var2;
                                                                } else {
                                                                    i31 = i31;
                                                                    i32 = i32;
                                                                    ci7Var4 = ci7Var4;
                                                                    d8eVar2 = d8eVar2;
                                                                    if (e77.i(k8eVar6, i8e.a)) {
                                                                        int iY3 = y(i26);
                                                                        obj2.getClass();
                                                                        B(iY3, 2048, 4, (List) obj2);
                                                                    } else {
                                                                        k8eVar3 = i8e.H;
                                                                        str = "";
                                                                        if (e77.i(k8eVar6, k8eVar3)) {
                                                                            if (y3aVar3.c(u7e.k)) {
                                                                                objG4 = y3aVar2.g(k8eVar3);
                                                                                if (objG4 == null) {
                                                                                    objG4 = null;
                                                                                }
                                                                                b40Var2 = (b40) objG4;
                                                                                if (b40Var2 == null) {
                                                                                    b40Var2 = "";
                                                                                }
                                                                                objG5 = y3aVar3.g(k8eVar3);
                                                                                if (objG5 == null) {
                                                                                    objG5 = null;
                                                                                }
                                                                                charSequence = (b40) objG5;
                                                                                if (charSequence == null) {
                                                                                    charSequence = "";
                                                                                }
                                                                                charSequenceM = M(charSequence);
                                                                                length = b40Var2.length();
                                                                                length2 = charSequence.length();
                                                                                num7 = num10;
                                                                                if (length > length2) {
                                                                                    i11 = length2;
                                                                                } else {
                                                                                    i11 = length;
                                                                                }
                                                                                num9 = num9;
                                                                                i12 = 0;
                                                                                while (true) {
                                                                                    i13 = i11;
                                                                                    if (i12 < i11) {
                                                                                        i14 = length;
                                                                                        break;
                                                                                    }
                                                                                    i14 = length;
                                                                                    if (b40Var2.charAt(i12) == charSequence.charAt(i12)) {
                                                                                        break;
                                                                                        break;
                                                                                    } else {
                                                                                        i12++;
                                                                                        i11 = i13;
                                                                                        length = i14;
                                                                                    }
                                                                                }
                                                                                i15 = 0;
                                                                                while (true) {
                                                                                    if (i15 < i13 - i12) {
                                                                                        i16 = i15;
                                                                                        break;
                                                                                    }
                                                                                    i16 = i15;
                                                                                    if (b40Var2.charAt((i14 - 1) - i15) == charSequence.charAt((length2 - 1) - i16)) {
                                                                                        break;
                                                                                        break;
                                                                                    }
                                                                                    i15 = i16 + 1;
                                                                                }
                                                                                int i38 = (i14 - i16) - i12;
                                                                                int i39 = (length2 - i16) - i12;
                                                                                k8eVar5 = i8e.O;
                                                                                if (y3aVar2.c(k8eVar5)) {
                                                                                    i17 = length2;
                                                                                    objG7 = y3aVar2.g(i8e.P);
                                                                                    if (objG7 == null) {
                                                                                        objG7 = null;
                                                                                    }
                                                                                    arrayList6 = arrayList7;
                                                                                    if (e77.i(objG7, Boolean.FALSE)) {
                                                                                    }
                                                                                    if (y3aVar3.c(k8eVar5)) {
                                                                                        z5 = false;
                                                                                    } else {
                                                                                        objG6 = y3aVar3.g(i8e.P);
                                                                                        if (objG6 == null) {
                                                                                            objG6 = null;
                                                                                        }
                                                                                        if (e77.i(objG6, Boolean.FALSE)) {
                                                                                            z5 = true;
                                                                                        } else {
                                                                                            z5 = false;
                                                                                        }
                                                                                    }
                                                                                    zC = y3aVar2.c(i8e.H);
                                                                                    if (zC) {
                                                                                        z6 = false;
                                                                                    } else {
                                                                                        z6 = false;
                                                                                    }
                                                                                    if (zC) {
                                                                                        z7 = false;
                                                                                    } else {
                                                                                        z7 = false;
                                                                                    }
                                                                                    if (z6) {
                                                                                        i9 = i26;
                                                                                        num8 = num7;
                                                                                        accessibilityEventL = l(y(i26), num8, num7, Integer.valueOf(i17), charSequenceM);
                                                                                    } else {
                                                                                        i9 = i26;
                                                                                        num8 = num7;
                                                                                        accessibilityEventL = l(y(i26), num8, num7, Integer.valueOf(i17), charSequenceM);
                                                                                    }
                                                                                    accessibilityEventL.setClassName("android.widget.EditText");
                                                                                    if (Build.VERSION.SDK_INT >= 37) {
                                                                                        kt.d(d8eVar2, accessibilityEventL);
                                                                                    }
                                                                                    A(accessibilityEventL);
                                                                                    if (z6) {
                                                                                        num6 = num8;
                                                                                        long j9 = ((h5h) w7eVar4.d(i8e.I)).a;
                                                                                        accessibilityEventL.setFromIndex((int) (j9 >> 32));
                                                                                        accessibilityEventL.setToIndex((int) (j9 & 4294967295L));
                                                                                        A(accessibilityEventL);
                                                                                    } else {
                                                                                        num6 = num8;
                                                                                        long j10 = ((h5h) w7eVar4.d(i8e.I)).a;
                                                                                        accessibilityEventL.setFromIndex((int) (j10 >> 32));
                                                                                        accessibilityEventL.setToIndex((int) (j10 & 4294967295L));
                                                                                        A(accessibilityEventL);
                                                                                    }
                                                                                } else {
                                                                                    arrayList6 = arrayList7;
                                                                                    i17 = length2;
                                                                                }
                                                                                if (y3aVar3.c(k8eVar5)) {
                                                                                    z5 = false;
                                                                                } else {
                                                                                    objG6 = y3aVar3.g(i8e.P);
                                                                                    if (objG6 == null) {
                                                                                        objG6 = null;
                                                                                    }
                                                                                    if (e77.i(objG6, Boolean.FALSE)) {
                                                                                        z5 = true;
                                                                                    } else {
                                                                                        z5 = false;
                                                                                    }
                                                                                }
                                                                                zC = y3aVar2.c(i8e.H);
                                                                                if (zC) {
                                                                                    z6 = false;
                                                                                } else {
                                                                                    z6 = false;
                                                                                }
                                                                                if (zC) {
                                                                                    z7 = false;
                                                                                } else {
                                                                                    z7 = false;
                                                                                }
                                                                                if (z6) {
                                                                                    i9 = i26;
                                                                                    num8 = num7;
                                                                                    accessibilityEventL = l(y(i26), num8, num7, Integer.valueOf(i17), charSequenceM);
                                                                                } else {
                                                                                    i9 = i26;
                                                                                    num8 = num7;
                                                                                    accessibilityEventL = l(y(i26), num8, num7, Integer.valueOf(i17), charSequenceM);
                                                                                }
                                                                                accessibilityEventL.setClassName("android.widget.EditText");
                                                                                if (Build.VERSION.SDK_INT >= 37) {
                                                                                    kt.d(d8eVar2, accessibilityEventL);
                                                                                }
                                                                                A(accessibilityEventL);
                                                                                if (z6) {
                                                                                    num6 = num8;
                                                                                    long j11 = ((h5h) w7eVar4.d(i8e.I)).a;
                                                                                    accessibilityEventL.setFromIndex((int) (j11 >> 32));
                                                                                    accessibilityEventL.setToIndex((int) (j11 & 4294967295L));
                                                                                    A(accessibilityEventL);
                                                                                } else {
                                                                                    num6 = num8;
                                                                                    long j12 = ((h5h) w7eVar4.d(i8e.I)).a;
                                                                                    accessibilityEventL.setFromIndex((int) (j12 >> 32));
                                                                                    accessibilityEventL.setToIndex((int) (j12 & 4294967295L));
                                                                                    A(accessibilityEventL);
                                                                                }
                                                                            } else {
                                                                                num6 = num10;
                                                                                y3aVar2 = y3aVar2;
                                                                                num9 = num9;
                                                                                arrayList6 = arrayList7;
                                                                                i9 = i26;
                                                                                C(this, y(i9), 2048, Integer.valueOf(i21), 8);
                                                                            }
                                                                            i8 = i8;
                                                                            num10 = num6;
                                                                        } else {
                                                                            num5 = num10;
                                                                            y3aVar2 = y3aVar2;
                                                                            num9 = num9;
                                                                            arrayList6 = arrayList7;
                                                                            i8 = i8;
                                                                            i9 = i26;
                                                                            k8eVar4 = i8e.I;
                                                                            if (e77.i(k8eVar6, k8eVar4)) {
                                                                                objG3 = y3aVar3.g(k8eVar3);
                                                                                if (objG3 == null) {
                                                                                    objG3 = null;
                                                                                }
                                                                                b40Var = (b40) objG3;
                                                                                if (b40Var != null) {
                                                                                    str = str2;
                                                                                }
                                                                                long j13 = ((h5h) w7eVar4.d(k8eVar4)).a;
                                                                                num10 = num5;
                                                                                A(l(y(i9), Integer.valueOf((int) (j13 >> 32)), Integer.valueOf((int) (j13 & 4294967295L)), Integer.valueOf(str.length()), M(str)));
                                                                                E(i28);
                                                                            } else {
                                                                                num10 = num5;
                                                                                if (e77.i(k8eVar6, k8eVar7)) {
                                                                                }
                                                                                u(ci7Var4);
                                                                                arrayList7 = arrayList6;
                                                                                gqdVarS = ick.S(i9, arrayList7);
                                                                                gqdVarS.getClass();
                                                                                objG = y3aVar3.g(k8eVar7);
                                                                                if (objG == null) {
                                                                                    objG = null;
                                                                                }
                                                                                gqdVarS.b((spd) objG);
                                                                                objG2 = y3aVar3.g(i8e.x);
                                                                                if (objG2 == null) {
                                                                                    objG2 = null;
                                                                                }
                                                                                gqdVarS.c((spd) objG2);
                                                                                if (gqdVarS.E()) {
                                                                                    this.v.getSnapshotObserver().a.d(gqdVarS, this.d0, new e5(gqdVarS, this, (byte) 5));
                                                                                }
                                                                            }
                                                                        }
                                                                        arrayList7 = arrayList6;
                                                                    }
                                                                }
                                                                i9 = i26;
                                                            }
                                                            arrayList7 = arrayList7;
                                                            i8 = i8;
                                                        }
                                                        arrayList5 = arrayList8;
                                                        arrayList7 = arrayList7;
                                                        i8 = i8;
                                                    }
                                                }
                                                int i40 = i8;
                                                arrayList7 = arrayList7;
                                                length4 = i40;
                                                y3a y3aVar4 = y3aVar2;
                                                i32++;
                                                y3aVar2 = y3aVar4;
                                                i27 = 8;
                                                d8eVar2 = d8eVar2;
                                                ci7Var4 = ci7Var4;
                                                w7eVar3 = w7eVar2;
                                                arrayList8 = arrayList5;
                                                j4 = j >> 8;
                                                i26 = i9;
                                                num10 = num10;
                                                i31 = i31;
                                                num9 = num9;
                                            } else {
                                                ArrayList arrayList9 = arrayList7;
                                                i8 = length4;
                                                arrayList7 = arrayList9;
                                                w7eVar2 = w7eVar3;
                                                num9 = num9;
                                                arrayList5 = arrayList8;
                                                j = j4;
                                            }
                                            num10 = num10;
                                            i9 = i26;
                                            y3aVar2 = y3aVar2;
                                            int i41 = i8;
                                            arrayList7 = arrayList7;
                                            length4 = i41;
                                            y3a y3aVar5 = y3aVar2;
                                            i32++;
                                            y3aVar2 = y3aVar5;
                                            i27 = 8;
                                            d8eVar2 = d8eVar2;
                                            ci7Var4 = ci7Var4;
                                            w7eVar3 = w7eVar2;
                                            arrayList8 = arrayList5;
                                            j4 = j >> 8;
                                            i26 = i9;
                                            num10 = num10;
                                            i31 = i31;
                                            num9 = num9;
                                        }
                                        ArrayList arrayList10 = arrayList7;
                                        i7 = length4;
                                        arrayList4 = arrayList10;
                                        w7eVar = w7eVar3;
                                        y3aVar = y3aVar2;
                                        num4 = num9;
                                        arrayList3 = arrayList8;
                                        int i42 = i31;
                                        ci7Var = ci7Var4;
                                        d8eVar = d8eVar2;
                                        num3 = num10;
                                        i6 = i26;
                                        if (i42 != i27) {
                                            break;
                                        }
                                    } else {
                                        ArrayList arrayList11 = arrayList7;
                                        i7 = length4;
                                        arrayList4 = arrayList11;
                                        num3 = num10;
                                        w7eVar = w7eVar3;
                                        y3aVar = y3aVar2;
                                        num4 = num9;
                                        arrayList3 = arrayList8;
                                        ci7Var = ci7Var4;
                                        d8eVar = d8eVar2;
                                        i6 = i26;
                                    }
                                    if (i30 == i7) {
                                        break;
                                    }
                                    int i43 = i7;
                                    arrayList7 = arrayList4;
                                    length4 = i43;
                                    i26 = i6;
                                    ci7Var4 = ci7Var;
                                    y3aVar2 = y3aVar;
                                    w7eVar3 = w7eVar;
                                    num9 = num4;
                                    i27 = 8;
                                    i29 = i30 + 1;
                                    num10 = num3;
                                    d8eVarB = d8eVar;
                                    arrayList8 = arrayList3;
                                }
                            } else {
                                w7eVar = w7eVar3;
                                num4 = num9;
                                arrayList3 = arrayList8;
                                arrayList4 = arrayList7;
                                i4 = i24;
                                d8eVar = d8eVarB;
                                num3 = num10;
                                i6 = i26;
                                z = false;
                            }
                            if (!z) {
                                Iterator it = w7eVar.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (!d8eVar.k().q.c((k8e) ((Map.Entry) it.next()).getKey())) {
                                            z2 = true;
                                            break;
                                        }
                                    } else {
                                        z2 = false;
                                        break;
                                    }
                                }
                                z = z2;
                            }
                            if (z) {
                                i3 = 8;
                                C(this, y(i6), 2048, num3, 8);
                            } else {
                                i3 = 8;
                            }
                        } else {
                            i2 = i25;
                            num3 = num10;
                            num4 = num9;
                            arrayList3 = arrayList8;
                            arrayList4 = arrayList7;
                            iArr2 = iArr3;
                            jArr2 = jArr3;
                            i3 = i23;
                            i4 = i24;
                            i5 = i20;
                        }
                    } else {
                        i2 = i25;
                        num3 = num10;
                        num4 = num9;
                        arrayList3 = arrayList8;
                        arrayList4 = arrayList7;
                        iArr2 = iArr3;
                        jArr2 = jArr3;
                        i3 = i23;
                        i4 = i24;
                        i5 = i20;
                    }
                    j3 >>= i3;
                    p47Var2 = p47Var;
                    arrayList7 = arrayList4;
                    i25 = i2 + 1;
                    i23 = i3;
                    num10 = num3;
                    iArr3 = iArr2;
                    jArr3 = jArr2;
                    i20 = i5;
                    i24 = i4;
                    arrayList8 = arrayList3;
                    num9 = num4;
                }
                num = num10;
                num2 = num9;
                arrayList = arrayList8;
                arrayList2 = arrayList7;
                iArr = iArr3;
                jArr = jArr3;
                int i44 = i20;
                if (i24 != i23) {
                    return;
                } else {
                    i = i44;
                }
            } else {
                num = num10;
                num2 = num9;
                arrayList = arrayList8;
                arrayList2 = arrayList7;
                iArr = iArr3;
                jArr = jArr3;
                i = i20;
            }
            if (i == i22) {
                return;
            }
            i20 = i + 1;
            p47Var2 = p47Var;
            arrayList7 = arrayList2;
            length3 = i22;
            num10 = num;
            i18 = i21;
            iArr3 = iArr;
            jArr3 = jArr;
            arrayList8 = arrayList;
            num9 = num2;
            i19 = 0;
        }
    }

    public final boolean G(d8e d8eVar, int i, int i2, boolean z) {
        String strP;
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        w7e w7eVar = d8eVar.d;
        int i3 = d8eVar.f;
        k8e k8eVar = u7e.j;
        if (w7eVar.q.c(k8eVar) && bf3.u(d8eVar)) {
            vt5 vt5Var = (vt5) ((k4) w7eVar.d(k8eVar)).b;
            if (vt5Var != null) {
                return ((Boolean) vt5Var.g(Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z))).booleanValue();
            }
        } else if ((i != i2 || i2 != this.K) && (strP = p(d8eVar)) != null) {
            if (i < 0 || i != i2 || i2 > strP.length()) {
                i = -1;
            }
            this.K = i;
            boolean z2 = strP.length() > 0;
            int iY = y(i3);
            if (z2) {
                numValueOf = Integer.valueOf(this.K);
                numValueOf2 = Integer.valueOf(this.K);
                numValueOf3 = Integer.valueOf(strP.length());
            } else {
                numValueOf = null;
                numValueOf2 = null;
                numValueOf3 = null;
            }
            A(l(iY, numValueOf, numValueOf2, numValueOf3, strP));
            E(i3);
            return true;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x006b  */
    /* JADX WARN: Code duplicated, block: B:15:0x006e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [mp4] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.util.ArrayList] */
    public final void H(b5 b5Var, d8e d8eVar) {
        SpannableString spannableString;
        ?? arrayList;
        fsc fscVar;
        int i;
        int i2;
        int i3;
        b40 b40VarI = bf3.I(d8eVar);
        if (b40VarI != null) {
            gt gtVar = this.v;
            fn5 fontFamilyResolver = gtVar.getFontFamilyResolver();
            w04 density = gtVar.getDensity();
            String str = b40VarI.t;
            List list = b40VarI.q;
            SpannableString spannableString2 = new SpannableString(str);
            ArrayList arrayList2 = b40VarI.u;
            if (arrayList2 != null) {
                int size = arrayList2.size();
                int i4 = 0;
                while (i4 < size) {
                    a40 a40Var = (a40) arrayList2.get(i4);
                    f2g f2gVar = (f2g) a40Var.a;
                    int i5 = a40Var.b;
                    int i6 = a40Var.c;
                    int i7 = size;
                    f2g f2gVarA = f2g.a(f2gVar, 0L, 65503);
                    e4h e4hVar = f2gVarA.b;
                    f4h f4hVar = f2gVarA.k;
                    j0h j0hVar = f2gVarA.n;
                    gn5 gn5Var = f2gVarA.g;
                    String str2 = str;
                    fo5 fo5Var = f2gVarA.e;
                    leg.S0(spannableString2, e4hVar.b(), i5, i6);
                    fn5 fn5Var = fontFamilyResolver;
                    leg.T0(spannableString2, f2gVarA.c, density, i5, i6);
                    po5 po5Var = f2gVarA.d;
                    if (po5Var != null) {
                        if (fo5Var != null) {
                            i = fo5Var.a;
                        } else {
                            i = 0;
                        }
                        StyleSpan styleSpan = new StyleSpan(hoe.G(i, po5Var));
                        i2 = 33;
                        spannableString2.setSpan(styleSpan, i5, i6, 33);
                    } else if (fo5Var != null) {
                        po5Var = po5.x;
                        if (fo5Var != null) {
                            i = fo5Var.a;
                        } else {
                            i = 0;
                        }
                        StyleSpan styleSpan2 = new StyleSpan(hoe.G(i, po5Var));
                        i2 = 33;
                        spannableString2.setSpan(styleSpan2, i5, i6, 33);
                    } else {
                        i2 = 33;
                    }
                    if (gn5Var == null) {
                        i3 = i2;
                    } else if (gn5Var instanceof aw5) {
                        spannableString2.setSpan(new TypefaceSpan(((aw5) gn5Var).x), i5, i6, i2);
                        i3 = i2;
                    } else if (Build.VERSION.SDK_INT >= 28) {
                        io5 io5Var = f2gVarA.f;
                        Object value = ((hn5) fn5Var).b(gn5Var, po5.x, 0, io5Var != null ? io5Var.a : 65535).getValue();
                        value.getClass();
                        i3 = 33;
                        spannableString2.setSpan(l50.h((Typeface) value), i5, i6, 33);
                    } else {
                        i3 = 33;
                    }
                    if (j0hVar != null) {
                        int i8 = j0hVar.a;
                        if ((i8 | 1) == i8) {
                            spannableString2.setSpan(new UnderlineSpan(), i5, i6, i3);
                        }
                        if ((i8 | 2) == i8) {
                            spannableString2.setSpan(new StrikethroughSpan(), i5, i6, i3);
                        }
                    }
                    if (f4hVar != null) {
                        spannableString2.setSpan(new ScaleXSpan(f4hVar.a), i5, i6, i3);
                    }
                    pd8 pd8Var = f2gVarA.l;
                    if (pd8Var != null) {
                        spannableString2.setSpan(ck7.J(pd8Var), i5, i6, i3);
                    }
                    long j = f2gVarA.m;
                    if (j != 16) {
                        spannableString2.setSpan(new BackgroundColorSpan(rn3.Y(j)), i5, i6, i3);
                    }
                    i4++;
                    size = i7;
                    str = str2;
                    density = density;
                    fontFamilyResolver = fn5Var;
                }
            }
            String str3 = str;
            int length = str3.length();
            ?? arrayList3 = mp4.q;
            if (list != null) {
                arrayList = new ArrayList(list.size());
                int size2 = list.size();
                for (int i9 = 0; i9 < size2; i9++) {
                    Object obj = list.get(i9);
                    a40 a40Var2 = (a40) obj;
                    if ((a40Var2.a instanceof wxi) && c40.b(0, length, a40Var2.b, a40Var2.c)) {
                        arrayList.add(obj);
                    }
                }
            } else {
                arrayList = arrayList3;
            }
            int size3 = arrayList.size();
            for (int i10 = 0; i10 < size3; i10++) {
                a40 a40Var3 = (a40) arrayList.get(i10);
                spannableString2.setSpan(qsh.P((wxi) a40Var3.a), a40Var3.b, a40Var3.c, 33);
            }
            int length2 = str3.length();
            if (list != null) {
                arrayList3 = new ArrayList(list.size());
                int size4 = list.size();
                for (int i11 = 0; i11 < size4; i11++) {
                    Object obj2 = list.get(i11);
                    a40 a40Var4 = (a40) obj2;
                    if ((a40Var4.a instanceof qsi) && c40.b(0, length2, a40Var4.b, a40Var4.c)) {
                        arrayList3.add(obj2);
                    }
                }
            }
            int size5 = arrayList3.size();
            int i12 = 0;
            while (true) {
                fscVar = this.W;
                if (i12 >= size5) {
                    break;
                }
                a40 a40Var5 = (a40) arrayList3.get(i12);
                qsi qsiVar = (qsi) a40Var5.a;
                int i13 = a40Var5.b;
                int i14 = a40Var5.c;
                WeakHashMap weakHashMap = (WeakHashMap) fscVar.t;
                Object uRLSpan = weakHashMap.get(qsiVar);
                if (uRLSpan == null) {
                    uRLSpan = new URLSpan(qsiVar.a());
                    weakHashMap.put(qsiVar, uRLSpan);
                }
                spannableString2.setSpan((URLSpan) uRLSpan, i13, i14, 33);
                i12++;
            }
            List listA = b40VarI.a(str3.length());
            int size6 = listA.size();
            for (int i15 = 0; i15 < size6; i15++) {
                a40 a40Var6 = (a40) listA.get(i15);
                int i16 = a40Var6.b;
                Object obj3 = a40Var6.a;
                int i17 = a40Var6.c;
                if (i16 != i17) {
                    pv7 pv7Var = (pv7) obj3;
                    if ((pv7Var instanceof ov7) && ((ov7) pv7Var).a() == null) {
                        obj3.getClass();
                        ov7 ov7Var = (ov7) obj3;
                        a40 a40Var7 = new a40(i16, i17, ov7Var);
                        WeakHashMap weakHashMap2 = (WeakHashMap) fscVar.u;
                        Object uRLSpan2 = weakHashMap2.get(a40Var7);
                        if (uRLSpan2 == null) {
                            uRLSpan2 = new URLSpan(ov7Var.c());
                            weakHashMap2.put(a40Var7, uRLSpan2);
                        }
                        spannableString2.setSpan((URLSpan) uRLSpan2, i16, i17, 33);
                    } else {
                        WeakHashMap weakHashMap3 = (WeakHashMap) fscVar.v;
                        Object b03Var = weakHashMap3.get(a40Var6);
                        if (b03Var == null) {
                            b03Var = new b03(pv7Var);
                            weakHashMap3.put(a40Var6, b03Var);
                        }
                        spannableString2.setSpan((ClickableSpan) b03Var, i16, i17, 33);
                    }
                }
            }
            spannableString = (SpannableString) M(spannableString2);
        } else {
            spannableString = null;
        }
        b5Var.a.setText(spannableString);
    }

    public final Rect J(float f, float f2, float f3, float f4) {
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L);
        gt gtVar = this.v;
        long jT = gtVar.t(jFloatToRawIntBits);
        long jT2 = gtVar.t((((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f4)) & 4294967295L));
        int i = (int) (jT >> 32);
        int i2 = (int) (jT2 >> 32);
        int i3 = (int) (jT & 4294967295L);
        int i4 = (int) (jT2 & 4294967295L);
        return new Rect((int) Math.floor(Math.min(Float.intBitsToFloat(i), Float.intBitsToFloat(i2))), (int) Math.floor(Math.min(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4))), (int) Math.ceil(Math.max(Float.intBitsToFloat(i), Float.intBitsToFloat(i2))), (int) Math.ceil(Math.max(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4))));
    }

    public final void N(b3a b3aVar) {
        pz androidViewsHandler$androidx_compose_ui_ui;
        HashMap<ci7, kz> layoutNodeToHolder;
        pz androidViewsHandler$androidx_compose_ui_ui2;
        ci7 ci7VarV;
        w7e w7eVarX;
        HashMap<ci7, kz> layoutNodeToHolder2;
        xe0 xe0Var = this.M;
        int i = xe0Var.u;
        for (int i2 = 0; i2 < i; i2++) {
            ci7 ci7Var = (ci7) xe0Var.t[i2];
            boolean zJ = ci7Var.J();
            gt gtVar = this.v;
            if (zJ && ((androidViewsHandler$androidx_compose_ui_ui2 = gtVar.getAndroidViewsHandler$androidx_compose_ui_ui()) == null || (layoutNodeToHolder2 = androidViewsHandler$androidx_compose_ui_ui2.getLayoutNodeToHolder()) == null || !layoutNodeToHolder2.containsKey(ci7Var))) {
                if (!ci7Var.Y.d(8)) {
                    ci7VarV = ci7Var.v();
                    while (true) {
                        if (ci7VarV == null) {
                            ci7VarV = null;
                            break;
                        } else if (ci7VarV.Y.d(8)) {
                            break;
                        } else {
                            ci7VarV = ci7VarV.v();
                        }
                    }
                } else {
                    ci7VarV = ci7Var;
                }
                if (ci7VarV != null && (w7eVarX = ci7VarV.x()) != null) {
                    if (!w7eVarX.u) {
                        ci7 ci7VarV2 = ci7VarV.v();
                        while (true) {
                            if (ci7VarV2 == null) {
                                ci7VarV2 = null;
                                break;
                            }
                            w7e w7eVarX2 = ci7VarV2.x();
                            if (w7eVarX2 != null && w7eVarX2.u) {
                                break;
                            } else {
                                ci7VarV2 = ci7VarV2.v();
                            }
                        }
                        if (ci7VarV2 != null) {
                            ci7VarV = ci7VarV2;
                        }
                    }
                    int i3 = ci7VarV.t;
                    if (b3aVar.a(i3)) {
                        C(this, y(i3), 2048, 1, 8);
                    }
                }
            }
            if (ci7Var.J() && ((androidViewsHandler$androidx_compose_ui_ui = gtVar.getAndroidViewsHandler$androidx_compose_ui_ui()) == null || (layoutNodeToHolder = androidViewsHandler$androidx_compose_ui_ui.getLayoutNodeToHolder()) == null || !layoutNodeToHolder.containsKey(ci7Var))) {
                int i4 = ci7Var.t;
                spd spdVar = (spd) this.G.b(i4);
                spd spdVar2 = (spd) this.H.b(i4);
                if (spdVar != null || spdVar2 != null) {
                    AccessibilityEvent accessibilityEventK = k(i4, 4096);
                    if (spdVar != null) {
                        accessibilityEventK.setScrollX((int) ((Number) spdVar.a.b()).floatValue());
                        accessibilityEventK.setMaxScrollX((int) ((Number) spdVar.b.b()).floatValue());
                    }
                    if (spdVar2 != null) {
                        accessibilityEventK.setScrollY((int) ((Number) spdVar2.a.b()).floatValue());
                        accessibilityEventK.setMaxScrollY((int) ((Number) spdVar2.b.b()).floatValue());
                    }
                    A(accessibilityEventK);
                    if (!gtVar.isInTouchMode() && this.C != Integer.MIN_VALUE && o().a(this.C)) {
                        C(this, this.C, 32768, null, 12);
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01fc A[EDGE_INSN: B:102:0x01fc->B:84:0x01fc BREAK  A[LOOP:6: B:67:0x018f->B:83:0x01f9], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:18:0x0066  */
    /* JADX WARN: Code duplicated, block: B:20:0x0071  */
    /* JADX WARN: Code duplicated, block: B:22:0x007d  */
    /* JADX WARN: Code duplicated, block: B:82:0x01f7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x01f9 A[LOOP:6: B:67:0x018f->B:83:0x01f9, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    public final void O() {
        long j;
        long j2;
        long j3;
        char c;
        long[] jArr;
        long[] jArr2;
        long j4;
        int i;
        int iNumberOfTrailingZeros;
        char c2;
        e8e e8eVar;
        b3a b3aVar = new b3a();
        b3a b3aVar2 = this.R;
        int[] iArr = b3aVar2.b;
        long[] jArr3 = b3aVar2.a;
        int length = jArr3.length - 2;
        a3a a3aVar = this.X;
        int i2 = 8;
        if (length >= 0) {
            int i3 = 0;
            j = 128;
            j2 = 255;
            while (true) {
                long j5 = jArr3[i3];
                char c3 = 7;
                j3 = -9187201950435737472L;
                if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                    int i5 = 0;
                    while (i5 < i4) {
                        if ((j5 & 255) < 128) {
                            int i6 = iArr[(i3 << 3) + i5];
                            c2 = c3;
                            ti tiVar = (ti) o().b(i6);
                            Object obj = null;
                            d8e d8eVarB = tiVar != null ? tiVar.b() : null;
                            if (d8eVarB != null) {
                                if (!d8eVarB.d.q.c(i8e.d)) {
                                    b3aVar.a(i6);
                                    e8eVar = (e8e) a3aVar.b(i6);
                                    if (e8eVar != null) {
                                        Object objG = e8eVar.a.q.g(i8e.d);
                                        obj = (String) (objG != null ? objG : null);
                                    }
                                    D(i6, 32, obj);
                                }
                            } else {
                                b3aVar.a(i6);
                                e8eVar = (e8e) a3aVar.b(i6);
                                if (e8eVar != null) {
                                    Object objG2 = e8eVar.a.q.g(i8e.d);
                                    obj = (String) (objG2 != null ? objG2 : null);
                                }
                                D(i6, 32, obj);
                            }
                        } else {
                            c2 = c3;
                        }
                        j5 >>= 8;
                        i5++;
                        c3 = c2;
                    }
                    c = c3;
                    if (i4 != 8) {
                        break;
                    }
                } else {
                    c = 7;
                }
                if (i3 == length) {
                    break;
                } else {
                    i3++;
                }
            }
        } else {
            j = 128;
            j2 = 255;
            j3 = -9187201950435737472L;
            c = 7;
        }
        int[] iArr2 = b3aVar.b;
        long[] jArr4 = b3aVar.a;
        int length2 = jArr4.length - 2;
        if (length2 >= 0) {
            int i7 = 0;
            while (true) {
                long j6 = jArr4[i7];
                if ((((~j6) << c) & j6 & j3) != j3) {
                    int i8 = 8 - ((~(i7 - length2)) >>> 31);
                    int i9 = 0;
                    while (i9 < i8) {
                        if ((j6 & j2) < j) {
                            int i10 = iArr2[(i7 << 3) + i9];
                            int iHashCode = Integer.hashCode(i10);
                            int i11 = (iHashCode ^ (iHashCode >>> 16)) * (-862048943);
                            int i12 = i11 ^ (i11 >>> 16);
                            int i13 = i12 & 127;
                            int i14 = b3aVar2.c;
                            int i15 = (i12 >>> 7) & i14;
                            i = i2;
                            int i16 = 0;
                            while (true) {
                                long[] jArr5 = b3aVar2.a;
                                int i17 = i15 >> 3;
                                jArr2 = jArr4;
                                int i18 = (i15 & 7) << 3;
                                j4 = j6;
                                long j7 = (jArr5[i17] >>> i18) | ((jArr5[i17 + 1] << (64 - i18)) & ((-i18) >> 63));
                                int i19 = i14;
                                long j8 = (((long) i13) * 72340172838076673L) ^ j7;
                                for (long j9 = (j8 - 72340172838076673L) & (~j8) & j3; j9 != 0; j9 &= j9 - 1) {
                                    iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j9) >> 3) + i15) & i19;
                                    if (b3aVar2.b[iNumberOfTrailingZeros] == i10) {
                                        break;
                                    }
                                }
                                if ((j7 & ((~j7) << 6) & j3) != 0) {
                                    iNumberOfTrailingZeros = -1;
                                    break;
                                }
                                i16 += 8;
                                i15 = (i15 + i16) & i19;
                                i14 = i19;
                                jArr4 = jArr2;
                                j6 = j4;
                            }
                            if (iNumberOfTrailingZeros >= 0) {
                                b3aVar2.g(iNumberOfTrailingZeros);
                            }
                        } else {
                            jArr2 = jArr4;
                            j4 = j6;
                            i = i2;
                        }
                        j6 = j4 >> i;
                        i9++;
                        i2 = i;
                        jArr4 = jArr2;
                    }
                    jArr = jArr4;
                    if (i8 != i2) {
                        break;
                    }
                } else {
                    jArr = jArr4;
                }
                if (i7 == length2) {
                    break;
                }
                i7++;
                jArr4 = jArr;
                i2 = 8;
            }
        }
        a3aVar.c();
        p47 p47VarO = o();
        int[] iArr3 = p47VarO.b;
        Object[] objArr = p47VarO.c;
        long[] jArr6 = p47VarO.a;
        int length3 = jArr6.length - 2;
        if (length3 >= 0) {
            int i20 = 0;
            while (true) {
                long j10 = jArr6[i20];
                if ((((~j10) << c) & j10 & j3) == j3) {
                    if (i20 != length3) {
                        break;
                        break;
                    }
                    i20++;
                } else {
                    int i21 = 8 - ((~(i20 - length3)) >>> 31);
                    for (int i22 = 0; i22 < i21; i22++) {
                        if ((j10 & j2) < j) {
                            int i23 = (i20 << 3) + i22;
                            int i24 = iArr3[i23];
                            ti tiVar2 = (ti) objArr[i23];
                            w7e w7eVar = tiVar2.b().d;
                            k8e k8eVar = i8e.d;
                            if (w7eVar.q.c(k8eVar) && b3aVar2.a(i24)) {
                                D(i24, 16, (String) tiVar2.b().d.d(k8eVar));
                            }
                            a3aVar.j(i24, new e8e(tiVar2.b(), o()));
                        }
                        j10 >>= 8;
                    }
                    if (i21 != 8) {
                        break;
                    } else if (i20 != length3) {
                        break;
                    } else {
                        i20++;
                    }
                }
            }
        }
        this.Y = new e8e(this.v.getSemanticsOwner().a(), o());
    }

    @Override // defpackage.n4
    public final ehd a(View view) {
        return this.A;
    }

    public final void e(ti tiVar, b5 b5Var, boolean z, int i) {
        AccessibilityNodeInfo accessibilityNodeInfo = b5Var.a;
        d8e d8eVarB = tiVar.b();
        gt gtVar = this.v;
        pz androidViewsHandler$androidx_compose_ui_ui = gtVar.getAndroidViewsHandler$androidx_compose_ui_ui();
        kz kzVar = androidViewsHandler$androidx_compose_ui_ui != null ? androidViewsHandler$androidx_compose_ui_ui.getLayoutNodeToHolder().get(d8eVarB.c) : null;
        if (kzVar != null) {
            accessibilityNodeInfo.addChild(kzVar);
        } else {
            Object objG = d8eVarB.k().q.g(i8e.o);
            boolean zI = e77.i(objG != null ? objG : null, Boolean.TRUE);
            if (z || !zI) {
                accessibilityNodeInfo.addChild(gtVar, d8eVarB.f);
            }
        }
        this.a0.f(d8eVarB.f, i);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0155  */
    /* JADX WARN: Code duplicated, block: B:49:0x0169  */
    public final void f(int i, b5 b5Var, String str, Bundle bundle) {
        d8e d8eVarB;
        RectF[] rectFArr;
        int i2;
        AccessibilityNodeInfo accessibilityNodeInfo = b5Var.a;
        ti tiVar = (ti) o().b(i);
        if (tiVar == null || (d8eVarB = tiVar.b()) == null) {
            return;
        }
        ci7 ci7Var = d8eVarB.c;
        w7e w7eVar = d8eVarB.d;
        y3a y3aVar = w7eVar.q;
        String strP = p(d8eVarB);
        if (e77.i(str, this.U)) {
            int iD = this.S.d(i, -1);
            if (iD != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, iD);
                return;
            }
            return;
        }
        if (e77.i(str, this.V)) {
            int iD2 = this.T.d(i, -1);
            if (iD2 != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, iD2);
                return;
            }
            return;
        }
        boolean zC = y3aVar.c(u7e.a);
        gt gtVar = this.v;
        int i3 = 0;
        if (zC && bundle != null && e77.i(str, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY")) {
            int i4 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX", -1);
            int i5 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH", -1);
            if (i5 > 0 && i4 >= 0) {
                if (i4 < (strP != null ? strP.length() : Integer.MAX_VALUE)) {
                    u4h u4hVarY = ick.Y(w7eVar);
                    if (u4hVarY != null) {
                        b27 b27Var = (b27) ci7Var.Y.d;
                        if (!b27Var.w0.F) {
                            b27Var = null;
                        }
                        if (b27Var != null) {
                            long jY = b27Var.Y(0L);
                            b1d b1dVarG = d8eVarB.g();
                            RectF[] rectFArr2 = new RectF[i5];
                            while (i3 < i5) {
                                int i6 = i4 + i3;
                                if (i6 < u4hVarY.a.a.t.length()) {
                                    b1d b1dVarM = u4hVarY.b(i6).m(jY);
                                    b1d b1dVarI = b1dVarM.k(b1dVarG) ? b1dVarM.i(b1dVarG) : null;
                                    if (b1dVarI != null) {
                                        i2 = i3;
                                        long jT = gtVar.t((((long) Float.floatToRawIntBits(b1dVarI.a)) << 32) | (((long) Float.floatToRawIntBits(b1dVarI.b)) & 4294967295L));
                                        long jT2 = gtVar.t((((long) Float.floatToRawIntBits(b1dVarI.c)) << 32) | (((long) Float.floatToRawIntBits(b1dVarI.d)) & 4294967295L));
                                        int i7 = (int) (jT >> 32);
                                        int i8 = (int) (jT2 >> 32);
                                        int i9 = (int) (jT & 4294967295L);
                                        int i10 = (int) (jT2 & 4294967295L);
                                        rectFArr2[i2] = new RectF(Math.min(Float.intBitsToFloat(i7), Float.intBitsToFloat(i8)), Math.min(Float.intBitsToFloat(i9), Float.intBitsToFloat(i10)), Math.max(Float.intBitsToFloat(i7), Float.intBitsToFloat(i8)), Math.max(Float.intBitsToFloat(i9), Float.intBitsToFloat(i10)));
                                    } else {
                                        i2 = i3;
                                    }
                                } else {
                                    i2 = i3;
                                }
                                i3 = i2 + 1;
                                u4hVarY = u4hVarY;
                                i5 = i5;
                                b1dVarG = b1dVarG;
                                i4 = i4;
                            }
                            rectFArr = rectFArr2;
                        } else {
                            rectFArr = null;
                        }
                    } else {
                        rectFArr = null;
                    }
                    if (rectFArr != null) {
                        accessibilityNodeInfo.getExtras().putParcelableArray(str, rectFArr);
                        return;
                    }
                    return;
                }
            }
            Log.e("AccessibilityDelegate", "Invalid arguments for accessibility character locations");
            return;
        }
        k8e k8eVar = i8e.B;
        if (y3aVar.c(k8eVar) && bundle != null && e77.i(str, "androidx.compose.ui.semantics.testTag")) {
            Object objG = y3aVar.g(k8eVar);
            String str2 = (String) (objG == null ? null : objG);
            if (str2 != null) {
                accessibilityNodeInfo.getExtras().putCharSequence(str, str2);
                return;
            }
            return;
        }
        if (e77.i(str, "androidx.compose.ui.semantics.id")) {
            accessibilityNodeInfo.getExtras().putInt(str, d8eVarB.f);
            return;
        }
        if (e77.i(str, "androidx.compose.ui.semantics.shapeType")) {
            Object objG2 = y3aVar.g(i8e.V);
            fje fjeVar = (fje) (objG2 == null ? null : objG2);
            if (fjeVar != null) {
                Rect rect = new Rect();
                accessibilityNodeInfo.getBoundsInScreen(rect);
                b1d b1dVarQ = q(d8eVarB, rect, fjeVar);
                float f = b1dVarQ.b;
                float f2 = b1dVarQ.a;
                uua uuaVarA = fjeVar.a(b1dVarQ.f(), ci7Var.S, gtVar.getDensity());
                if (uuaVarA instanceof sua) {
                    accessibilityNodeInfo.getExtras().putInt("androidx.compose.ui.semantics.shapeType", 0);
                    accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRect", I(uuaVarA, f2, f));
                    return;
                } else if (uuaVarA instanceof tua) {
                    accessibilityNodeInfo.getExtras().putInt("androidx.compose.ui.semantics.shapeType", 1);
                    accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRect", I(uuaVarA, f2, f));
                    accessibilityNodeInfo.getExtras().putFloatArray("androidx.compose.ui.semantics.shapeCorners", K(uuaVarA));
                    return;
                } else if (!(uuaVarA instanceof rua)) {
                    qp3.c();
                    return;
                } else {
                    accessibilityNodeInfo.getExtras().putInt("androidx.compose.ui.semantics.shapeType", 2);
                    accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRegion", L(uuaVarA, f2, f));
                    return;
                }
            }
            return;
        }
        if (e77.i(str, "androidx.compose.ui.semantics.shapeRect")) {
            Object objG3 = y3aVar.g(i8e.V);
            fje fjeVar2 = (fje) (objG3 == null ? null : objG3);
            if (fjeVar2 != null) {
                Rect rect2 = new Rect();
                accessibilityNodeInfo.getBoundsInScreen(rect2);
                b1d b1dVarQ2 = q(d8eVarB, rect2, fjeVar2);
                Rect rectI = I(fjeVar2.a(b1dVarQ2.f(), ci7Var.S, gtVar.getDensity()), b1dVarQ2.a, b1dVarQ2.b);
                if (rectI != null) {
                    accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRect", rectI);
                    return;
                }
                return;
            }
            return;
        }
        if (e77.i(str, "androidx.compose.ui.semantics.shapeCorners")) {
            Object objG4 = y3aVar.g(i8e.V);
            fje fjeVar3 = (fje) (objG4 == null ? null : objG4);
            if (fjeVar3 != null) {
                Rect rect3 = new Rect();
                accessibilityNodeInfo.getBoundsInScreen(rect3);
                float[] fArrK = K(fjeVar3.a(q(d8eVarB, rect3, fjeVar3).f(), ci7Var.S, gtVar.getDensity()));
                if (fArrK != null) {
                    accessibilityNodeInfo.getExtras().putFloatArray("androidx.compose.ui.semantics.shapeCorners", fArrK);
                    return;
                }
                return;
            }
            return;
        }
        if (!e77.i(str, "androidx.compose.ui.semantics.shapeRegion")) {
            if (Build.VERSION.SDK_INT < 37 || !e77.i(str, "android.view.accessibility.extra.DATA_RENDERING_INFO_KEY")) {
                return;
            }
            kt.c(d8eVarB, accessibilityNodeInfo);
            return;
        }
        Object objG5 = y3aVar.g(i8e.V);
        fje fjeVar4 = (fje) (objG5 == null ? null : objG5);
        if (fjeVar4 != null) {
            Rect rect4 = new Rect();
            accessibilityNodeInfo.getBoundsInScreen(rect4);
            b1d b1dVarQ3 = q(d8eVarB, rect4, fjeVar4);
            Region regionL = L(fjeVar4.a(b1dVarQ3.f(), ci7Var.S, gtVar.getDensity()), b1dVarQ3.a, b1dVarQ3.b);
            if (regionL != null) {
                accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRegion", regionL);
            }
        }
    }

    public final Rect g(ti tiVar) {
        w47 w47VarA = tiVar.a();
        return J(w47VarA.a, w47VarA.b, w47VarA.c, w47VarA.d);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005e  */
    /* JADX WARN: Code duplicated, block: B:27:0x006a A[Catch: all -> 0x00bf, TryCatch #1 {all -> 0x00bf, blocks: (B:13:0x002c, B:22:0x0052, B:25:0x0062, B:27:0x006a, B:29:0x0073, B:31:0x007e, B:34:0x008d, B:36:0x0096, B:37:0x0099, B:38:0x009a, B:18:0x003c, B:21:0x0043, B:30:0x0078), top: B:49:0x0022, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0073 A[Catch: all -> 0x00bf, TRY_LEAVE, TryCatch #1 {all -> 0x00bf, blocks: (B:13:0x002c, B:22:0x0052, B:25:0x0062, B:27:0x006a, B:29:0x0073, B:31:0x007e, B:34:0x008d, B:36:0x0096, B:37:0x0099, B:38:0x009a, B:18:0x003c, B:21:0x0043, B:30:0x0078), top: B:49:0x0022, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x008b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:42:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00b3, code lost:
    
        if (defpackage.bf3.p(r7, r0) == r5) goto L40;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00b3 -> B:41:0x00b6). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(defpackage.la3 r11) {
        /*
            r10 = this;
            boolean r0 = r11 instanceof defpackage.nt
            if (r0 == 0) goto L13
            r0 = r11
            nt r0 = (defpackage.nt) r0
            int r1 = r0.z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.z = r1
            goto L18
        L13:
            nt r0 = new nt
            r0.<init>(r10, r11)
        L18:
            java.lang.Object r11 = r0.x
            int r1 = r0.z
            r2 = 2
            xe0 r3 = r10.M
            r4 = 1
            jc3 r5 = defpackage.jc3.q
            if (r1 == 0) goto L40
            if (r1 == r4) goto L38
            if (r1 != r2) goto L31
            ip1 r1 = r0.w
            b3a r6 = r0.v
            defpackage.d26.N(r11)     // Catch: java.lang.Throwable -> Lbf
            goto Lb6
        L31:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r10)
            r10 = 0
            return r10
        L38:
            ip1 r1 = r0.w
            b3a r6 = r0.v
            defpackage.d26.N(r11)     // Catch: java.lang.Throwable -> Lbf
            goto L62
        L40:
            defpackage.d26.N(r11)
            b3a r11 = new b3a     // Catch: java.lang.Throwable -> Lbf
            r11.<init>()     // Catch: java.lang.Throwable -> Lbf
            rp1 r1 = r10.N     // Catch: java.lang.Throwable -> Lbf
            r1.getClass()     // Catch: java.lang.Throwable -> Lbf
            ip1 r6 = new ip1     // Catch: java.lang.Throwable -> Lbf
            r6.<init>(r1)     // Catch: java.lang.Throwable -> Lbf
        L52:
            r0.v = r11     // Catch: java.lang.Throwable -> Lbf
            r0.w = r6     // Catch: java.lang.Throwable -> Lbf
            r0.z = r4     // Catch: java.lang.Throwable -> Lbf
            java.lang.Object r1 = r6.a(r0)     // Catch: java.lang.Throwable -> Lbf
            if (r1 == r5) goto Lb5
            r9 = r6
            r6 = r11
            r11 = r1
            r1 = r9
        L62:
            java.lang.Boolean r11 = (java.lang.Boolean) r11     // Catch: java.lang.Throwable -> Lbf
            boolean r11 = r11.booleanValue()     // Catch: java.lang.Throwable -> Lbf
            if (r11 == 0) goto Lb9
            r1.c()     // Catch: java.lang.Throwable -> Lbf
            boolean r11 = r10.s()     // Catch: java.lang.Throwable -> Lbf
            if (r11 == 0) goto L9a
            java.lang.String r11 = "Compose:semantics:boundUpdates"
            android.os.Trace.beginSection(r11)     // Catch: java.lang.Throwable -> Lbf
            r10.N(r6)     // Catch: java.lang.Throwable -> L95
            r6.b()     // Catch: java.lang.Throwable -> L95
            android.os.Trace.endSection()     // Catch: java.lang.Throwable -> Lbf
            gt r11 = r10.v     // Catch: java.lang.Throwable -> Lbf
            android.os.Handler r11 = r11.getHandler()     // Catch: java.lang.Throwable -> Lbf
            boolean r7 = r10.Z     // Catch: java.lang.Throwable -> Lbf
            if (r7 != 0) goto L9a
            if (r11 == 0) goto L9a
            r10.Z = r4     // Catch: java.lang.Throwable -> Lbf
            n0 r7 = r10.b0     // Catch: java.lang.Throwable -> Lbf
            r11.post(r7)     // Catch: java.lang.Throwable -> Lbf
            goto L9a
        L95:
            r10 = move-exception
            android.os.Trace.endSection()     // Catch: java.lang.Throwable -> Lbf
            throw r10     // Catch: java.lang.Throwable -> Lbf
        L9a:
            r3.clear()     // Catch: java.lang.Throwable -> Lbf
            a3a r11 = r10.G     // Catch: java.lang.Throwable -> Lbf
            r11.c()     // Catch: java.lang.Throwable -> Lbf
            a3a r11 = r10.H     // Catch: java.lang.Throwable -> Lbf
            r11.c()     // Catch: java.lang.Throwable -> Lbf
            long r7 = r10.z     // Catch: java.lang.Throwable -> Lbf
            r0.v = r6     // Catch: java.lang.Throwable -> Lbf
            r0.w = r1     // Catch: java.lang.Throwable -> Lbf
            r0.z = r2     // Catch: java.lang.Throwable -> Lbf
            java.lang.Object r11 = defpackage.bf3.p(r7, r0)     // Catch: java.lang.Throwable -> Lbf
            if (r11 != r5) goto Lb6
        Lb5:
            return r5
        Lb6:
            r11 = r6
            r6 = r1
            goto L52
        Lb9:
            r3.clear()
            woi r10 = defpackage.woi.a
            return r10
        Lbf:
            r10 = move-exception
            r3.clear()
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pt.h(la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:52:0x0112  */
    public final boolean i(int i, long j, boolean z) {
        k8e k8eVar;
        int i2;
        if (!e77.i(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            return false;
        }
        p47 p47VarO = o();
        if (rma.c(j, 9205357640488583168L) || (((9223372034707292159L & j) + 36028792732385279L) & (-9223372034707292160L)) != 0) {
            return false;
        }
        if (z) {
            k8eVar = i8e.x;
        } else {
            if (z) {
                qp3.c();
                return false;
            }
            k8eVar = i8e.w;
        }
        Object[] objArr = p47VarO.c;
        long[] jArr = p47VarO.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return false;
        }
        int i3 = 0;
        boolean z2 = false;
        while (true) {
            long j2 = jArr[i3];
            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i4 = 8;
                int i5 = 8 - ((~(i3 - length)) >>> 31);
                int i6 = 0;
                while (i6 < i5) {
                    if ((255 & j2) < 128) {
                        ti tiVar = (ti) objArr[(i3 << 3) + i6];
                        w47 w47VarA = tiVar.a();
                        float f = w47VarA.a;
                        i2 = i4;
                        float f2 = w47VarA.b;
                        float f3 = w47VarA.c;
                        float f4 = w47VarA.d;
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
                        if ((fIntBitsToFloat >= f) & (fIntBitsToFloat < f3) & (fIntBitsToFloat2 >= f2) & (fIntBitsToFloat2 < f4)) {
                            Object objG = tiVar.b().d.q.g(k8eVar);
                            if (objG == null) {
                                objG = null;
                            }
                            spd spdVar = (spd) objG;
                            if (spdVar != null) {
                                et5 et5Var = spdVar.a;
                                if (i < 0) {
                                    if (((Number) et5Var.b()).floatValue() > 0.0f) {
                                        z2 = true;
                                    }
                                } else if (((Number) et5Var.b()).floatValue() < ((Number) spdVar.b.b()).floatValue()) {
                                    z2 = true;
                                }
                            }
                        }
                    } else {
                        i2 = i4;
                    }
                    j2 >>= i2;
                    i6++;
                    i4 = i2;
                }
                if (i5 != i4) {
                    return z2;
                }
            }
            if (i3 == length) {
                return z2;
            }
            i3++;
        }
    }

    public final void j() {
        Trace.beginSection("Compose:semantics:sendAccessibilitySemanticsStructureChangeEvents");
        try {
            if (s()) {
                z(this.v.getSemanticsOwner().a(), this.Y);
            }
            Trace.endSection();
            Trace.beginSection("Compose:semantics:sendSemanticsPropertyChangeEvents");
            try {
                F(o());
                Trace.endSection();
                Trace.beginSection("Compose:semantics:updateSemanticsNodesCopyAndPanes");
                try {
                    O();
                } finally {
                    Trace.endSection();
                }
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0059  */
    public final AccessibilityEvent k(int i, int i2) {
        ti tiVar;
        boolean z;
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i2);
        accessibilityEventObtain.setEnabled(true);
        accessibilityEventObtain.setClassName("android.view.View");
        gt gtVar = this.v;
        accessibilityEventObtain.setPackageName(gtVar.getContext().getPackageName());
        accessibilityEventObtain.setSource(gtVar, i);
        if (s() && (tiVar = (ti) o().b(i)) != null) {
            if (tiVar.b().d.q.c(i8e.O)) {
                Object objG = tiVar.b().d.q.g(i8e.P);
                if (objG == null) {
                    objG = null;
                }
                z = e77.i(objG, Boolean.FALSE) ? false : true;
            }
            accessibilityEventObtain.setPassword(z);
            Object objG2 = tiVar.b().d.q.g(i8e.o);
            k2g.P(accessibilityEventObtain, e77.i(objG2 != null ? objG2 : null, Boolean.TRUE));
        }
        return accessibilityEventObtain;
    }

    public final AccessibilityEvent l(int i, Integer num, Integer num2, Integer num3, CharSequence charSequence) {
        AccessibilityEvent accessibilityEventK = k(i, 8192);
        if (num != null) {
            accessibilityEventK.setFromIndex(num.intValue());
        }
        if (num2 != null) {
            accessibilityEventK.setToIndex(num2.intValue());
        }
        if (num3 != null) {
            accessibilityEventK.setItemCount(num3.intValue());
        }
        if (charSequence != null) {
            accessibilityEventK.getText().add(charSequence);
        }
        return accessibilityEventK;
    }

    public final int m(d8e d8eVar) {
        w7e w7eVar = d8eVar.d;
        if (!w7eVar.q.c(i8e.a)) {
            k8e k8eVar = i8e.I;
            if (w7eVar.q.c(k8eVar)) {
                return (int) (((h5h) w7eVar.d(k8eVar)).a & 4294967295L);
            }
        }
        return this.K;
    }

    public final int n(d8e d8eVar) {
        w7e w7eVar = d8eVar.d;
        if (!w7eVar.q.c(i8e.a)) {
            k8e k8eVar = i8e.I;
            if (w7eVar.q.c(k8eVar)) {
                return (int) (((h5h) w7eVar.d(k8eVar)).a >> 32);
            }
        }
        return this.K;
    }

    public final p47 o() {
        if (this.O) {
            this.O = false;
            gt gtVar = this.v;
            this.Q = jn4.G(gtVar.getSemanticsOwner(), new n3((byte) 5));
            if (s()) {
                a3a a3aVar = this.Q;
                Resources resources = gtVar.getContext().getResources();
                y2a y2aVar = this.S;
                y2aVar.a();
                y2a y2aVar2 = this.T;
                y2aVar2.a();
                ti tiVar = (ti) a3aVar.b(-1);
                d8e d8eVarB = tiVar != null ? tiVar.b() : null;
                d8eVarB.getClass();
                ArrayList arrayListB = m8e.b(d8eVarB, new j0((Object) a3aVar, (byte) 7), new z(resources, a3aVar, (byte) 12), bn1.N(d8eVarB));
                int i = 1;
                int size = arrayListB.size() - 1;
                if (1 <= size) {
                    while (true) {
                        int i2 = ((d8e) arrayListB.get(i - 1)).f;
                        int i3 = ((d8e) arrayListB.get(i)).f;
                        y2aVar.f(i2, i3);
                        y2aVar2.f(i3, i2);
                        if (i == size) {
                            break;
                        }
                        i++;
                    }
                }
            }
        }
        return this.Q;
    }

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z) {
        if (z) {
            return;
        }
        this.x = false;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        Handler handler = this.v.getHandler();
        if (handler != null) {
            handler.removeCallbacks(this.b0);
        }
        this.x = false;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0076 A[LOOP:0: B:4:0x0016->B:35:0x0076, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:46:0x0079 A[EDGE_INSN: B:46:0x0079->B:36:0x0079 BREAK  A[LOOP:0: B:4:0x0016->B:35:0x0076], SYNTHETIC] */
    public final b1d q(d8e d8eVar, Rect rect, fje fjeVar) {
        ot otVar = new ot(fjeVar);
        ci7 ci7Var = d8eVar.c;
        rr9 rr9Var = (rr9) ci7Var.Y.g;
        pz3 pz3Var = null;
        if ((rr9Var.v & 8) != 0) {
            loop0: while (rr9Var != null) {
                if ((rr9Var.u & 8) == 0) {
                    if ((rr9Var.v & 8) != 0) {
                        break;
                        break;
                    }
                    rr9Var = rr9Var.x;
                } else {
                    rr9 rr9VarK = rr9Var;
                    h4a h4aVar = null;
                    while (rr9VarK != null) {
                        if (rr9VarK instanceof b8e) {
                            ((b8e) rr9VarK).Y0(otVar);
                            if (otVar.a()) {
                                pz3Var = rr9VarK;
                                break loop0;
                            }
                        } else if ((rr9VarK.u & 8) != 0 && (rr9VarK instanceof sz3)) {
                            int i = 0;
                            for (rr9 rr9Var2 = ((sz3) rr9VarK).H; rr9Var2 != null; rr9Var2 = rr9Var2.x) {
                                if ((rr9Var2.u & 8) != 0) {
                                    i++;
                                    if (i == 1) {
                                        rr9VarK = rr9Var2;
                                    } else {
                                        if (h4aVar == null) {
                                            h4aVar = new h4a(0, new rr9[16]);
                                        }
                                        if (rr9VarK != null) {
                                            h4aVar.b(rr9VarK);
                                            rr9VarK = null;
                                        }
                                        h4aVar.b(rr9Var2);
                                    }
                                }
                            }
                            if (i != 1) {
                            }
                        }
                        rr9VarK = rn3.K(h4aVar);
                    }
                    if ((rr9Var.v & 8) != 0) {
                        break;
                    }
                    rr9Var = rr9Var.x;
                }
            }
        }
        pz3 pz3Var2 = (b8e) pz3Var;
        if (pz3Var2 == null || !((rr9) pz3Var2).q.F) {
            return i53.e((gca) ci7Var.Y.e, false);
        }
        gca gcaVarR = rn3.R(pz3Var2);
        b1d b1dVarW = i53.t(gcaVarR).W(gcaVarR, false);
        Rect rectJ = J(b1dVarW.a, b1dVarW.b, b1dVarW.c, b1dVarW.d);
        float f = rectJ.left - rect.left;
        float f2 = rectJ.top - rect.top;
        return new b1d(f, f2, rectJ.width() + f, rectJ.height() + f2);
    }

    public final boolean r() {
        x03 composeViewContext = this.v.getComposeViewContext();
        return composeViewContext.m && composeViewContext.l.a.isEnabled();
    }

    public final boolean s() {
        if (!r()) {
            return false;
        }
        x03 composeViewContext = this.v.getComposeViewContext();
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = composeViewContext.o;
        if (enabledAccessibilityServiceList == null) {
            enabledAccessibilityServiceList = composeViewContext.l.a.getEnabledAccessibilityServiceList(-1);
            composeViewContext.o = enabledAccessibilityServiceList;
        }
        return !enabledAccessibilityServiceList.isEmpty();
    }

    public final boolean t() {
        return r() && this.v.getComposeViewContext().n;
    }

    public final void u(ci7 ci7Var) {
        if (this.M.add(ci7Var)) {
            this.N.j(woi.a);
        }
    }

    public final int y(int i) {
        if (i == this.v.getSemanticsOwner().a().f) {
            return -1;
        }
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0086 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0088 A[LOOP:1: B:15:0x004c->B:28:0x0088, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:44:0x008b A[EDGE_INSN: B:44:0x008b->B:29:0x008b BREAK  A[LOOP:1: B:15:0x004c->B:28:0x0088], SYNTHETIC] */
    public final void z(d8e d8eVar, e8e e8eVar) {
        int[] iArr = z47.a;
        b3a b3aVar = new b3a();
        List listI = d8eVar.i((4 & 1) != 0 ? !d8eVar.b : false, (4 & 2) == 0);
        ci7 ci7Var = d8eVar.c;
        int size = listI.size();
        for (int i = 0; i < size; i++) {
            d8e d8eVar2 = (d8e) listI.get(i);
            p47 p47VarO = o();
            int i2 = d8eVar2.f;
            if (p47VarO.a(i2)) {
                if (!e8eVar.b.c(i2)) {
                    u(ci7Var);
                    return;
                }
                b3aVar.a(i2);
            }
        }
        b3a b3aVar2 = e8eVar.b;
        int[] iArr2 = b3aVar2.b;
        long[] jArr = b3aVar2.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i3 = 0;
            while (true) {
                long j = jArr[i3];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i3 != length) {
                        break;
                        break;
                    }
                    i3++;
                } else {
                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                    for (int i5 = 0; i5 < i4; i5++) {
                        if ((255 & j) < 128 && !b3aVar.c(iArr2[(i3 << 3) + i5])) {
                            u(ci7Var);
                            return;
                        }
                        j >>= 8;
                    }
                    if (i4 != 8) {
                        break;
                    } else if (i3 != length) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
        }
        List listI2 = d8eVar.i((4 & 1) != 0 ? !d8eVar.b : false, (4 & 2) == 0);
        int size2 = listI2.size();
        for (int i6 = 0; i6 < size2; i6++) {
            d8e d8eVar3 = (d8e) listI2.get(i6);
            e8e e8eVar2 = (e8e) this.X.b(d8eVar3.f);
            if (e8eVar2 != null && o().a(d8eVar3.f)) {
                z(d8eVar3, e8eVar2);
            }
        }
    }

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
    public final void onAccessibilityStateChanged(boolean z) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
