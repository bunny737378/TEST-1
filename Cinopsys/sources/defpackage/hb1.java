package defpackage;

import android.app.Activity;
import android.content.res.Configuration;
import android.os.Build;
import android.view.View;
import android.view.Window;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.cinopsys.movieshows.R;
import java.util.List;
import java.util.Locale;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public abstract class hb1 {
    public static final jhd a = khd.c(22.0f, 22.0f);
    public static final jhd b = khd.b(3.0f);

    public static final void a(final nb1 nb1Var, e81 e81Var, boolean z, uu5 uu5Var, final int i, final int i2) {
        boolean z2;
        int i3;
        final e81 e81Var2;
        final boolean z3;
        f0d f0dVarW;
        ut5 ut5Var;
        uu5 uu5Var2;
        e81 e81Var3;
        int i4;
        boolean z4;
        cz2 cz2Var;
        uu5 uu5Var3 = uu5Var;
        nb1Var.getClass();
        uu5Var3.k0(-138359702);
        int i5 = i | (uu5Var3.g(nb1Var) ? 4 : 2);
        int i6 = i5 | 16;
        int i7 = i2 & 4;
        if (i7 != 0) {
            i3 = i5 | 400;
            z2 = z;
        } else {
            z2 = z;
            i3 = i6 | (uu5Var3.h(z2) ? 256 : 128);
        }
        if (uu5Var3.Y(i3 & 1, (i3 & 147) != 146)) {
            uu5Var3.d0();
            if ((i & 1) == 0 || uu5Var3.D()) {
                wzi wziVarA = zl9.a(uu5Var3);
                uu5Var2 = uu5Var;
                e81Var3 = (e81) d26.R(r1d.a(e81.class), wziVarA, null, (szi) uu5Var3.k(zl9.a), v76.I(wziVarA), uu5Var2);
                i4 = i3 & (-113);
                z4 = i7 != 0 ? false : z2;
            } else {
                uu5Var3.b0();
                i4 = i3 & (-113);
                e81Var3 = e81Var;
                z4 = z2;
                uu5Var2 = uu5Var3;
            }
            uu5Var2.s();
            int i8 = i4 & 14;
            boolean z5 = i8 == 4;
            Object objT = uu5Var2.T();
            jy1 jy1Var = a13.a;
            if (z5 || objT == jy1Var) {
                objT = gzf.a(new ia1(nb1Var, (byte) 0));
                uu5Var2.t0(objT);
            }
            qb1 qb1Var = (qb1) nb1Var.e.getValue();
            if (!((Boolean) ((d5g) objT).getValue()).booleanValue() || qb1Var == null) {
                final e81 e81Var4 = e81Var3;
                f0dVarW = uu5Var2.w();
                if (f0dVarW == null) {
                    return;
                }
                final byte b2 = 0;
                final boolean z6 = z4;
                ut5Var = new ut5(nb1Var, e81Var4, z6, i, i2, b2) { // from class: oa1
                    public final /* synthetic */ byte q;
                    public final /* synthetic */ nb1 t;
                    public final /* synthetic */ e81 u;
                    public final /* synthetic */ boolean v;
                    public final /* synthetic */ byte w;

                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        this.q = b2;
                        this.w = i2;
                    }

                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        byte b3 = this.q;
                        woi woiVar = woi.a;
                        switch (b3) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iK = nal.K(1);
                                hb1.a(this.t, this.u, this.v, (uu5) obj, iK, this.w);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iK2 = nal.K(1);
                                hb1.a(this.t, this.u, this.v, (uu5) obj, iK2, this.w);
                                break;
                        }
                        return woiVar;
                    }
                };
            } else {
                WeakHashMap weakHashMap = mak.w;
                float f = e9e.j(uu5Var2).f.e().b;
                float fB = ((int) (((lp7) ((c9k) uu5Var2.k(x13.q))).b() & 4294967295L)) - e9e.j(uu5Var2).e.e().d;
                c37 c37VarC = nal.c(new du7(e9e.j(uu5Var2).l, 15), uu5Var2);
                b(nb1Var, uu5Var2, i8);
                e81 e81Var5 = e81Var3;
                cz2 cz2VarN = ul8.N(821839433, new la1(qb1Var, nb1Var, e81Var3, f, fB, c37VarC, (byte) 1), uu5Var2);
                if (z4) {
                    uu5Var2.i0(1296013805);
                    boolean z7 = i8 == 4;
                    Object objT2 = uu5Var2.T();
                    if (z7 || objT2 == jy1Var) {
                        cz2Var = cz2VarN;
                        yh yhVar = new yh(0, nb1Var, nb1.class, "back", "back()V", 0, (byte) 9);
                        uu5Var2.t0(yhVar);
                        objT2 = yhVar;
                    } else {
                        cz2Var = cz2VarN;
                    }
                    h8e.h((et5) ((fu5) objT2), new v64(true, true, false, false), ul8.N(-554537887, new gm(cz2Var, (byte) 5), uu5Var2), uu5Var2, 432);
                    uu5Var2.r(false);
                    uu5Var3 = uu5Var2;
                } else {
                    uu5Var2.i0(1296529800);
                    okb okbVar = pyk.n0;
                    boolean z8 = i8 == 4;
                    Object objT3 = uu5Var2.T();
                    if (z8 || objT3 == jy1Var) {
                        yh yhVar2 = new yh(0, nb1Var, nb1.class, "back", "back()V", 0, (byte) 10);
                        uu5Var2.t0(yhVar2);
                        objT3 = yhVar2;
                    }
                    uu5Var3 = uu5Var2;
                    ww.a(okbVar, (et5) ((fu5) objT3), new rnb(22, true), cz2VarN, uu5Var3, 3456, 0);
                    uu5Var3.r(false);
                }
                z3 = z4;
                e81Var2 = e81Var5;
            }
            f0dVarW.d = ut5Var;
        }
        uu5Var3.b0();
        e81Var2 = e81Var;
        z3 = z2;
        f0dVarW = uu5Var3.w();
        if (f0dVarW != null) {
            final byte b3 = 1;
            ut5Var = new ut5(nb1Var, e81Var2, z3, i, i2, b3) { // from class: oa1
                public final /* synthetic */ byte q;
                public final /* synthetic */ nb1 t;
                public final /* synthetic */ e81 u;
                public final /* synthetic */ boolean v;
                public final /* synthetic */ byte w;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.q = b3;
                    this.w = i2;
                }

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    byte b4 = this.q;
                    woi woiVar = woi.a;
                    switch (b4) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iK = nal.K(1);
                            hb1.a(this.t, this.u, this.v, (uu5) obj, iK, this.w);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iK2 = nal.K(1);
                            hb1.a(this.t, this.u, this.v, (uu5) obj, iK2, this.w);
                            break;
                    }
                    return woiVar;
                }
            };
            f0dVarW.d = ut5Var;
        }
    }

    public static final void b(final nb1 nb1Var, uu5 uu5Var, final int i) {
        int i2;
        f0d f0dVarW;
        ut5 ut5Var;
        Window window;
        uu5Var.k0(-96671561);
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(nb1Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        final byte b2 = 1;
        final byte b3 = 0;
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            if (Build.VERSION.SDK_INT < 31) {
                f0dVarW = uu5Var.w();
                if (f0dVarW == null) {
                    return;
                } else {
                    ut5Var = new ut5() { // from class: wa1
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            byte b4 = b3;
                            woi woiVar = woi.a;
                            int i3 = i;
                            nb1 nb1Var2 = nb1Var;
                            uu5 uu5Var2 = (uu5) obj;
                            ((Integer) obj2).intValue();
                            int i4 = i3 | 1;
                            switch (b4) {
                                case 0:
                                    hb1.b(nb1Var2, uu5Var2, nal.K(i4));
                                    break;
                                default:
                                    hb1.b(nb1Var2, uu5Var2, nal.K(i4));
                                    break;
                            }
                            return woiVar;
                        }
                    };
                }
            } else {
                View rootView = ((View) uu5Var.k(st.f)).getRootView();
                Activity activity = (Activity) uu5Var.k(o88.a);
                List listY1 = ql2.y1(ql2.C1(ze0.M0(new View[]{rootView, (activity == null || (window = activity.getWindow()) == null) ? null : window.getDecorView()})));
                float fY0 = ((w04) uu5Var.k(x13.e)).y0(16.0f);
                boolean zI = uu5Var.i(listY1);
                Object objT = uu5Var.T();
                Object obj = a13.a;
                Object obj2 = objT;
                if (zI || objT == obj) {
                    Object wt0Var = new wt0(listY1, b2);
                    uu5Var.t0(wt0Var);
                    obj2 = wt0Var;
                }
                jn4.c(listY1, (gt5) obj2, uu5Var);
                Float fValueOf = Float.valueOf(fY0);
                int i3 = (uu5Var.d(fY0) ? 1 : 0) | ((i2 & 14) == 4 ? (byte) 1 : (byte) 0) | (uu5Var.i(listY1) ? 1 : 0);
                Object objT2 = uu5Var.T();
                Object obj3 = objT2;
                if (i3 != 0 || objT2 == obj) {
                    Object ya1Var = new ya1(fY0, nb1Var, listY1, null);
                    uu5Var.t0(ya1Var);
                    obj3 = ya1Var;
                }
                jn4.i(listY1, fValueOf, (ut5) obj3, uu5Var);
            }
            f0dVarW.d = ut5Var;
        }
        uu5Var.b0();
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            ut5Var = new ut5() { // from class: wa1
                @Override // defpackage.ut5
                public final Object p(Object obj4, Object obj5) {
                    byte b4 = b2;
                    woi woiVar = woi.a;
                    int i4 = i;
                    nb1 nb1Var2 = nb1Var;
                    uu5 uu5Var2 = (uu5) obj4;
                    ((Integer) obj5).intValue();
                    int i5 = i4 | 1;
                    switch (b4) {
                        case 0:
                            hb1.b(nb1Var2, uu5Var2, nal.K(i5));
                            break;
                        default:
                            hb1.b(nb1Var2, uu5Var2, nal.K(i5));
                            break;
                    }
                    return woiVar;
                }
            };
            f0dVarW.d = ut5Var;
        }
    }

    /* JADX WARN: Failed to calculate best type for var: r0v20 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v20 ??, new type: boolean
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
    /* JADX WARN: Failed to calculate best type for var: r0v21 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v21 ??, new type: boolean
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
    /* JADX WARN: Failed to calculate best type for var: r0v22 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v22 ??, new type: boolean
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
    /* JADX WARN: Failed to calculate best type for var: r1v27 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v27 ??, new type: boolean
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
    /* JADX WARN: Failed to calculate best type for var: r2v28 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v28 ??, new type: boolean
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
    /* JADX WARN: Failed to calculate best type for var: r2v43 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v43 ??, new type: boolean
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
    /* JADX WARN: Failed to calculate best type for var: r3v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v1 ??, new type: uu5
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r3v10 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v10 ??, new type: uu5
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
    /* JADX WARN: Failed to calculate best type for var: r3v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v2 ??, new type: uu5
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r4v10 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v10 ??, new type: boolean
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
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v19 ??, new type: boolean
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    public static final void c(defpackage.nb1 r30, defpackage.z71 r31, defpackage.jb1 r32, defpackage.kb9 r33, float r34, defpackage.ck5 r35, defpackage.et5 r36, defpackage.uu5 r37, int r38) {
        /*
            Method dump skipped, instruction units count: 788
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hb1.c(nb1, z71, jb1, kb9, float, ck5, et5, uu5, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v48 */
    /* JADX WARN: Type inference failed for: r13v49, types: [boolean, byte, int] */
    /* JADX WARN: Type inference failed for: r13v52 */
    public static final void d(final nb1 nb1Var, final z71 z71Var, final nba nbaVar, final sbk sbkVar, final boolean z, final s1b s1bVar, final float f, final jb1 jb1Var, final ea6 ea6Var, ck5 ck5Var, final gt5 gt5Var, final et5 et5Var, uu5 uu5Var, final int i) {
        ck5 ck5Var2;
        uu5 uu5Var2;
        long jY;
        int i2;
        sr9 sr9VarW;
        byte b2;
        ?? r13;
        uu5 uu5Var3;
        sr9 sr9VarA;
        dl6 dl6Var = qt.e;
        uu5Var.k0(-1201168812);
        int i3 = i | (uu5Var.g(nb1Var) ? 4 : 2) | (uu5Var.g(z71Var) ? 32 : 16) | (uu5Var.g(nbaVar) ? 256 : 128) | (uu5Var.g(sbkVar) ? 2048 : 1024) | (uu5Var.h(z) ? 16384 : 8192) | (uu5Var.g(s1bVar) ? 131072 : 65536) | (uu5Var.d(f) ? 1048576 : 524288) | (uu5Var.i(jb1Var) ? 8388608 : 4194304) | (uu5Var.g(ea6Var) ? 67108864 : 33554432);
        int i4 = 6 | (uu5Var.i(et5Var) ? ' ' : (char) 16);
        if (uu5Var.Y(i3 & 1, ((i3 & 306783379) == 306783378 && ((i4 == true ? 1 : 0) & 19) == 18) ? false : true)) {
            cn2 cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
            uu5Var.i0(1022989955);
            if (ea6Var == null) {
                jY = ((long) rn3.Y(cn2Var.I)) & 4294967295L;
            } else {
                jY = ((hc2) uu5Var.k(p6h.g)).l ? 4279242768L : 4292138196L;
            }
            uu5Var.r(false);
            float fB = ((w04) uu5Var.k(x13.e)).b();
            boolean zG = uu5Var.g(jb1Var);
            Object objT = uu5Var.T();
            Object obj = a13.a;
            if (zG || objT == obj) {
                objT = jb1Var != null ? new lz1(nb1Var, jb1Var, fB) : null;
                uu5Var.t0(objT);
            }
            lz1 lz1Var = (lz1) objT;
            String strD0 = ual.d0(z ? R.string.achievement_hide_levels : R.string.achievement_show_levels, uu5Var);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarK = ttf.f(pr9Var, 1.0f).K(jb1Var != null ? ttf.h(pr9Var, (jb1Var.b - jb1Var.g) + 0.0f) : ttf.d(pr9Var, 1.0f));
            boolean z2 = ((i4 == true ? 1 : 0) & 112) == 32;
            Object objT2 = uu5Var.T();
            if (z2 || objT2 == obj) {
                objT2 = new qf(et5Var, (byte) 16);
                uu5Var.t0(objT2);
            }
            sr9 sr9VarZ = ick.Z(sr9VarK, (gt5) objT2);
            if (ea6Var != null) {
                uu5Var.i0(1023017492);
                zk4 zk4Var = n86.a;
                jhd jhdVar = a;
                jhdVar.getClass();
                Object obj2 = (w16) uu5Var.k(x16.a);
                boolean zG2 = uu5Var.g(obj2);
                Object objT3 = uu5Var.T();
                if (zG2 || objT3 == obj) {
                    obj2.getClass();
                    o16.f.getClass();
                    objT3 = n16.v.a(new ju0((Object) jhdVar, obj2, (byte) 11)).a(new or4(obj2, (byte) 13));
                    uu5Var.t0(objT3);
                }
                sr9VarW = bv3.B(pr9Var, new j96(ea6Var, n86.b, 4), (o16) objT3);
                i2 = 0;
                uu5Var.r(false);
            } else {
                strD0 = strD0;
                i2 = 0;
                uu5Var.i0(1023019002);
                uu5Var.r(false);
                sr9VarW = v76.w(pr9Var, cn2Var.I, dl6Var);
            }
            sr9 sr9VarK2 = sr9VarZ.K(sr9VarW);
            be0 be0Var = jn4.c;
            pg1 pg1Var = xe8.G;
            bo2 bo2VarA = zn2.a(be0Var, pg1Var, uu5Var, i2);
            String str = strD0;
            long j = jY;
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarK2);
            u03.d.getClass();
            uu5Var.m0();
            boolean z3 = uu5Var.T;
            et5 et5Var2 = ci7.l0;
            if (z3) {
                uu5Var.l(et5Var2);
            } else {
                uu5Var.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var, bo2VarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var, numValueOf);
            tl8.K(uu5Var);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var, sr9VarF0);
            sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
            Object objT4 = uu5Var.T();
            if (objT4 == obj) {
                objT4 = new ln(gt5Var, (byte) 2);
                uu5Var.t0(objT4);
            }
            sr9 sr9VarK3 = d77.k(sr9VarF, (gt5) objT4);
            bo2 bo2VarA2 = zn2.a(be0Var, pg1Var, uu5Var, 0);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarK3);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(et5Var2);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, bo2VarA2);
            tl8.P(e00Var2, uu5Var, scbVarM2);
            tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF1);
            tn1.a(0, uu5Var, v76.w(dtk.g(ttf.q(leg.J0(pr9Var, 0.0f, 8.0f, 0.0f, 0.0f, 13), 36.0f, 5.0f), b), wl2.c(0.4f, cn2Var.s), dl6Var).K(new tk6(xe8.H)));
            boolean z4 = ((hc2) uu5Var.k(p6h.g)).l;
            ck5Var2 = ck5Var;
            sr9 sr9VarH = wpa.h(d77.d(pr9Var, ck5Var2), false, 3);
            int i5 = i3 & 14;
            boolean zG3 = uu5Var.g(str) | (i5 == 4);
            Object objT5 = uu5Var.T();
            if (zG3 || objT5 == obj) {
                b2 = 1;
                objT5 = new qa1(str, nb1Var, b2);
                uu5Var.t0(objT5);
            } else {
                b2 = 1;
            }
            sr9 sr9VarB = a8e.b(sr9VarH, false, (gt5) objT5);
            byte b3 = i5 == 4 ? b2 : (byte) 0;
            Object objT6 = uu5Var.T();
            if (b3 != 0 || objT6 == obj) {
                objT6 = new ia1(nb1Var, (byte) 3);
                uu5Var.t0(objT6);
            }
            et5 et5Var3 = (et5) objT6;
            int i6 = i3 >> 6;
            int i7 = i6 & 112;
            d81.d(nbaVar, sbkVar, j, z4, sr9VarB, et5Var3, uu5Var, i6 & 126);
            uu5Var.r(true);
            if (1.0f <= 0.0d) {
                h17.a("invalid weight; must be greater than zero");
            }
            sr9 sr9VarJ0 = leg.J0(bf3.c0(new xj7(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true).K(lz1Var != 0 ? e77.L(pr9Var, lz1Var, null) : pr9Var), bf3.a0(uu5Var), true), 14.0f, 0.0f, 14.0f, 22.0f + f + 0.0f, 2);
            boolean z5 = i5 == 4;
            Object objT7 = uu5Var.T();
            if (z5 || objT7 == obj) {
                r13 = 0;
                objT7 = new sa1(nb1Var, false ? 1 : 0);
                uu5 uu5Var4 = uu5Var;
                uu5Var4.t0(objT7);
                uu5Var3 = uu5Var4;
            } else {
                uu5Var3 = uu5Var;
                r13 = 0;
            }
            sr9 sr9VarZ2 = ick.Z(sr9VarJ0, (gt5) objT7);
            if (z) {
                uu5Var3.i0(1279008114);
                uu5Var3.r(r13);
                sr9VarA = pr9Var;
            } else {
                uu5Var3.i0(1279008865);
                Object objT8 = uu5Var3.T();
                if (objT8 == obj) {
                    objT8 = new ta1(r13);
                    uu5Var3.t0(objT8);
                }
                sr9VarA = a8e.a(pr9Var, (gt5) objT8);
                uu5Var3.r(r13);
            }
            sr9 sr9VarK4 = sr9VarZ2.K(sr9VarA);
            bo2 bo2VarA3 = zn2.a(be0Var, pg1Var, uu5Var3, r13);
            int iHashCode3 = Long.hashCode(uu5Var3.U);
            scb scbVarM3 = uu5Var3.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var3, sr9VarK4);
            uu5Var3.m0();
            if (uu5Var3.T) {
                uu5Var3.l(et5Var2);
            } else {
                uu5Var3.w0();
            }
            tl8.P(e00Var, uu5Var3, bo2VarA3);
            tl8.P(e00Var2, uu5Var3, scbVarM3);
            tb2.x(iHashCode3, uu5Var3, e00Var3, uu5Var3);
            tl8.P(e00Var4, uu5Var3, sr9VarF2);
            uu5 uu5Var5 = uu5Var3;
            d81.a(z71Var, sbkVar, s1bVar, null, uu5Var5, ((i3 >> 3) & 14) | i7 | ((i3 >> 9) & 896));
            uu5 uu5Var6 = uu5Var5;
            uu5Var6.r(true);
            uu5Var6.r(true);
            uu5Var2 = uu5Var6;
        } else {
            ck5Var2 = ck5Var;
            uu5 uu5Var7 = uu5Var;
            uu5Var7.b0();
            uu5Var2 = uu5Var7;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            final ck5 ck5Var3 = ck5Var2;
            f0dVarW.d = new ut5(z71Var, nbaVar, sbkVar, z, s1bVar, f, jb1Var, ea6Var, ck5Var3, gt5Var, et5Var, i) { // from class: ua1
                public final /* synthetic */ ea6 A;
                public final /* synthetic */ ck5 B;
                public final /* synthetic */ gt5 C;
                public final /* synthetic */ et5 D;
                public final /* synthetic */ z71 t;
                public final /* synthetic */ nba u;
                public final /* synthetic */ sbk v;
                public final /* synthetic */ boolean w;
                public final /* synthetic */ s1b x;
                public final /* synthetic */ float y;
                public final /* synthetic */ jb1 z;

                @Override // defpackage.ut5
                public final Object p(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    int iK = nal.K(805306369);
                    hb1.d(this.q, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, (uu5) obj3, iK);
                    return woi.a;
                }
            };
        }
    }

    public static final void e(final nb1 nb1Var, qb1 qb1Var, e81 e81Var, final float f, final float f2, final c37 c37Var, uu5 uu5Var, int i) {
        boolean z;
        Object obj;
        Object obj2;
        Object obj3;
        uu5Var.k0(1443231002);
        int i2 = i | (uu5Var.g(nb1Var) ? 4 : 2) | (uu5Var.g(qb1Var) ? 32 : 16) | (uu5Var.i(e81Var) ? 256 : 128) | (uu5Var.d(f) ? 2048 : 1024) | (uu5Var.d(f2) ? 16384 : 8192) | (uu5Var.g(c37Var) ? 131072 : 65536);
        if (uu5Var.Y(i2 & 1, (74899 & i2) != 74898)) {
            Object objT = uu5Var.T();
            ja3 ja3Var = null;
            Object obj4 = a13.a;
            Object obj5 = objT;
            if (objT == obj4) {
                Object objB = f81.b(qb1Var, mp4.q, null);
                uu5Var.t0(objB);
                obj5 = objB;
            }
            z71 z71Var = (z71) obj5;
            Object objT2 = uu5Var.T();
            if (objT2 == obj4) {
                z = true;
                Object ba0Var = new ba0(new c0((byte) 13, ja3Var, qb1Var, e81Var.b), (byte) 11);
                uu5Var.t0(ba0Var);
                obj = ba0Var;
            } else {
                z = true;
                obj = objT2;
            }
            final e4a e4aVarZ = zsk.z((rg5) obj, z71Var, uu5Var, 48);
            final qb1 qb1Var2 = ((z71) e4aVarZ.getValue()).a;
            z71 z71Var2 = (z71) e4aVarZ.getValue();
            z71Var2.getClass();
            final boolean z2 = !z71Var2.d.isEmpty();
            final sbk sbkVarN = z6.n(uu5Var);
            final float fB = ((w04) uu5Var.k(x13.e)).b();
            l76 l76Var = (l76) uu5Var.k(x13.h);
            boolean zI = uu5Var.i(l76Var);
            Object objT3 = uu5Var.T();
            Object obj6 = objT3;
            if (zI || objT3 == obj4) {
                Object ja1Var = new ja1(l76Var, (byte) 0);
                uu5Var.t0(ja1Var);
                obj6 = ja1Var;
            }
            final kb9 kb9VarN = ihk.n((et5) obj6, uu5Var);
            boolean zG = ((i2 & 14) == 4 ? z : false) | uu5Var.g(kb9VarN);
            Object objT4 = uu5Var.T();
            Object obj7 = objT4;
            if (zG || objT4 == obj4) {
                Object zVar = new z(nb1Var, kb9VarN, (byte) 23);
                uu5Var.t0(zVar);
                obj7 = zVar;
            }
            jn4.c(kb9VarN, (gt5) obj7, uu5Var);
            Object objT5 = uu5Var.T();
            Object obj8 = objT5;
            if (objT5 == obj4) {
                Object objB2 = tl8.B(null);
                uu5Var.t0(objB2);
                obj8 = objB2;
            }
            final e4a e4aVar = (e4a) obj8;
            Object objT6 = uu5Var.T();
            Object obj9 = objT6;
            if (objT6 == obj4) {
                Object c4bVar = new c4b(-1);
                uu5Var.t0(c4bVar);
                obj9 = c4bVar;
            }
            final c4b c4bVar2 = (c4b) obj9;
            Object objT7 = uu5Var.T();
            if (objT7 == obj4) {
                Object c4bVar3 = new c4b(-1);
                uu5Var.t0(c4bVar3);
                obj2 = c4bVar3;
            } else {
                obj2 = objT7;
            }
            final c4b c4bVar4 = (c4b) obj2;
            Object objT8 = uu5Var.T();
            Object obj10 = objT8;
            if (objT8 == obj4) {
                Object objA = gzf.a(new ia1(nb1Var, z ? (byte) 1 : (byte) 0));
                uu5Var.t0(objA);
                obj10 = objA;
            }
            final d5g d5gVar = (d5g) obj10;
            Object objT9 = uu5Var.T();
            if (objT9 == obj4) {
                Object objA2 = gzf.a(new ia1(nb1Var, (byte) 2));
                uu5Var.t0(objA2);
                obj3 = objA2;
            } else {
                obj3 = objT9;
            }
            final d5g d5gVar2 = (d5g) obj3;
            uu5Var.i0(-329404835);
            Object objT10 = uu5Var.T();
            Object objG = objT10;
            if (objT10 == obj4) {
                objG = tb2.g(uu5Var);
            }
            ea6 ea6Var = (ea6) objG;
            if (!((Boolean) uu5Var.k(n86.a)).booleanValue()) {
                ea6Var = null;
            }
            uu5Var.r(false);
            sr9 sr9VarD = ttf.d(pr9.q, 1.0f);
            Object objT11 = uu5Var.T();
            Object obj11 = objT11;
            if (objT11 == obj4) {
                Object d6Var = new d6(e4aVar, (byte) 10);
                uu5Var.t0(d6Var);
                obj11 = d6Var;
            }
            final ea6 ea6Var2 = ea6Var;
            qt.a(ayc.S(sr9VarD, (gt5) obj11), null, ul8.N(-591382908, new vt5() { // from class: ka1
                @Override // defpackage.vt5
                public final Object g(Object obj12, Object obj13, Object obj14) {
                    jb1 jb1VarX;
                    final nb1 nb1Var2;
                    final jb1 jb1Var;
                    c4b c4bVar5;
                    jb1 jb1Var2;
                    boolean z3;
                    float f3;
                    d5g d5gVar3;
                    int i3;
                    sr9 sr9VarA;
                    sbk sbkVar;
                    jb1 jb1Var3;
                    float f4;
                    jy1 jy1Var;
                    d5g d5gVar4;
                    nb1 nb1Var3;
                    float f5;
                    boolean z4;
                    boolean z5;
                    float f6;
                    ka1 ka1Var;
                    ck5 ck5Var;
                    jb1 jb1Var4;
                    float f7;
                    d5g d5gVar5;
                    ao1 ao1Var = (ao1) obj12;
                    uu5 uu5Var2 = (uu5) obj13;
                    int iIntValue = ((Integer) obj14).intValue();
                    ao1Var.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= uu5Var2.g(ao1Var) ? 4 : 2;
                    }
                    if (uu5Var2.Y(iIntValue & 1, (iIntValue & 19) != 18)) {
                        final e4a e4aVar2 = e4aVar;
                        rma rmaVar = (rma) e4aVar2.getValue();
                        float fIntBitsToFloat = rmaVar != null ? Float.intBitsToFloat((int) (rmaVar.a & 4294967295L)) : 0.0f;
                        float fMax = Math.max(0.0f, f - fIntBitsToFloat);
                        final float f8 = fB;
                        final float f9 = fMax / f8;
                        long j = ao1Var.b;
                        float fMax2 = Math.max(0.0f, (fIntBitsToFloat + g63.g(j)) - f2) / f8;
                        float fH = g63.h(j) / f8;
                        final float fG = (g63.g(j) / f8) - f9;
                        rma rmaVar2 = (rma) e4aVar2.getValue();
                        boolean z6 = z2;
                        c4b c4bVar6 = c4bVar2;
                        c4b c4bVar7 = c4bVar4;
                        boolean z7 = rmaVar2 != null && c4bVar6.h() >= 0 && (!z6 || c4bVar7.h() >= 0);
                        boolean zD = uu5Var2.d(fH) | uu5Var2.d(fG) | uu5Var2.d(fMax2) | uu5Var2.h(z7);
                        Object objT12 = uu5Var2.T();
                        jy1 jy1Var2 = a13.a;
                        if (zD || objT12 == jy1Var2) {
                            if (z7) {
                                jb1VarX = u6e.X(fH, fG, (z6 ? (c4bVar7.h() / f8) + 10.0f : 0.0f) + fMax2, c4bVar6.h() / f8, z6);
                            } else {
                                jb1VarX = null;
                            }
                            objT12 = jb1VarX;
                            uu5Var2.t0(objT12);
                        }
                        final jb1 jb1Var5 = (jb1) objT12;
                        final nb1 nb1Var4 = nb1Var;
                        boolean zG2 = uu5Var2.g(nb1Var4) | uu5Var2.i(jb1Var5) | uu5Var2.d(fG) | uu5Var2.d(f8);
                        Object objT13 = uu5Var2.T();
                        if (zG2 || objT13 == jy1Var2) {
                            objT13 = new et5() { // from class: ma1
                                @Override // defpackage.et5
                                public final Object b() {
                                    nb1 nb1Var5 = nb1Var4;
                                    nb1Var5.i.setValue(jb1Var5);
                                    nb1Var5.d.f = ((fG * 0.3f) * f8) / 0.25f;
                                    return woi.a;
                                }
                            };
                            uu5Var2.t0(objT13);
                        }
                        jn4.p((et5) objT13, uu5Var2);
                        boolean zG3 = uu5Var2.g(jb1Var5) | uu5Var2.d(f9);
                        Object objT14 = uu5Var2.T();
                        if (zG3 || objT14 == jy1Var2) {
                            nb1Var2 = nb1Var4;
                            jb1Var = jb1Var5;
                            c4bVar5 = c4bVar6;
                            objT14 = gzf.a(new et5() { // from class: na1
                                @Override // defpackage.et5
                                public final Object b() {
                                    jb1 jb1Var6 = jb1Var;
                                    if (jb1Var6 == null) {
                                        return null;
                                    }
                                    nb1 nb1Var5 = nb1Var2;
                                    eu0 eu0Var = nb1Var5.d;
                                    yz yzVar = nb1Var5.h;
                                    yz yzVar2 = nb1Var5.g;
                                    b1d b1dVar = (b1d) eu0Var.c.getValue();
                                    rma rmaVar3 = (rma) e4aVar2.getValue();
                                    long j2 = rmaVar3 != null ? rmaVar3.a : 0L;
                                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (b1dVar.d() >> 32)) - Float.intBitsToFloat((int) (j2 >> 32));
                                    float f10 = f8;
                                    float f11 = fIntBitsToFloat2 / f10;
                                    float fIntBitsToFloat3 = ((Float.intBitsToFloat((int) (b1dVar.d() & 4294967295L)) - Float.intBitsToFloat((int) (j2 & 4294967295L))) / f10) - f9;
                                    float f12 = ((b1dVar.c - b1dVar.a) / f10) / jb1Var6.c;
                                    float fFloatValue = ((Number) eu0Var.b.d()).floatValue();
                                    float F = (1.0f - u6e.F((((Number) yzVar.d()).floatValue() - 0.0f) / 100.0f)) * u6e.F((((Number) yzVar2.d()).floatValue() - 220.0f) / 220.0f);
                                    float F2 = 1.0f - u6e.F((((Number) yzVar2.d()).floatValue() - 200.0f) / 340.0f);
                                    float F3 = 1.0f - u6e.F((((Number) yzVar.d()).floatValue() - 0.0f) / 260.0f);
                                    float f13 = (1.0f - (1.0f - ((F3 * F3) * F3))) * (1.0f - ((F2 * F2) * F2));
                                    float fFloatValue2 = ((Number) nb1Var5.f.d()).floatValue();
                                    float fIntBitsToFloat4 = Float.intBitsToFloat((int) (((rma) eu0Var.e.d()).a & 4294967295L)) / f10;
                                    float fAbs = Math.abs(fIntBitsToFloat4);
                                    float f14 = jb1Var6.b;
                                    float fMin = 1.0f - Math.min(fAbs / (0.6f * f14), 1.0f);
                                    return new ib1(u6e.b0(f11, jb1Var6.a / 2.0f, fFloatValue), u6e.b0(fIntBitsToFloat3, u6e.b0(jb1Var6.d, jb1Var6.h, fFloatValue2), fFloatValue) + fIntBitsToFloat4, (1.0f - (Math.min(fAbs / f14, 0.4f) * 0.25f)) * u6e.b0(f12, u6e.b0(1.0f, jb1Var6.i, fFloatValue2), fFloatValue), u6e.F(fFloatValue) * fMin, (1.0f - u6e.F(2.0f * fFloatValue2)) * u6e.F(F) * fMin, (Math.max(0.0f, fIntBitsToFloat4) * 0.4f) + u6e.b0(f14 + 8.0f, u6e.b0(jb1Var6.f, jb1Var6.g, fFloatValue2), u6e.F(f13)), u6e.F(f13) * u6e.F((fFloatValue2 - 0.4f) / 0.4f));
                                }
                            });
                            uu5Var2.t0(objT14);
                        } else {
                            nb1Var2 = nb1Var4;
                            jb1Var = jb1Var5;
                            c4bVar5 = c4bVar6;
                        }
                        d5g d5gVar6 = (d5g) objT14;
                        pr9 pr9Var = pr9.q;
                        sr9 sr9VarD2 = ttf.d(pr9Var, 1.0f);
                        Boolean boolValueOf = Boolean.valueOf(z6);
                        boolean zI2 = uu5Var2.i(jb1Var) | uu5Var2.g(nb1Var2) | uu5Var2.h(z6) | uu5Var2.d(f9) | uu5Var2.g(d5gVar6);
                        Object objT15 = uu5Var2.T();
                        if (zI2 || objT15 == jy1Var2) {
                            jb1 jb1Var6 = jb1Var;
                            objT15 = new cb1(jb1Var6, nb1Var2, z6, f9, d5gVar6, c4bVar7);
                            jb1Var2 = jb1Var6;
                            z3 = z6;
                            f3 = f9;
                            d5gVar3 = d5gVar6;
                            uu5Var2.t0(objT15);
                        } else {
                            jb1 jb1Var7 = jb1Var;
                            d5gVar3 = d5gVar6;
                            jb1Var2 = jb1Var7;
                            z3 = z6;
                            f3 = f9;
                        }
                        sr9 sr9VarC = rjg.c(sr9VarD2, jb1Var2, boolValueOf, (PointerInputEventHandler) objT15);
                        rg1 rg1Var = xe8.u;
                        wa9 wa9VarC = tn1.c(rg1Var, false);
                        nb1 nb1Var5 = nb1Var2;
                        int iHashCode = Long.hashCode(uu5Var2.U);
                        scb scbVarM = uu5Var2.m();
                        sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarC);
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
                        tl8.P(e00Var, uu5Var2, wa9VarC);
                        e00 e00Var2 = akd.x;
                        tl8.P(e00Var2, uu5Var2, scbVarM);
                        Integer numValueOf = Integer.valueOf(iHashCode);
                        e00 e00Var3 = akd.z;
                        tl8.P(e00Var3, uu5Var2, numValueOf);
                        tl8.K(uu5Var2);
                        e00 e00Var4 = akd.w;
                        tl8.P(e00Var4, uu5Var2, sr9VarF0);
                        boolean z9 = ((hc2) uu5Var2.k(p6h.g)).l;
                        Object objT16 = uu5Var2.T();
                        if (objT16 == jy1Var2) {
                            objT16 = fk2.g(uu5Var2);
                        }
                        ck5 ck5Var2 = (ck5) objT16;
                        sr9 sr9VarD3 = ttf.d(pr9Var, 1.0f);
                        ea6 ea6Var3 = ea6Var2;
                        sr9 sr9VarK = sr9VarD3.K(ea6Var3 != null ? d26.B(pr9Var, ea6Var3, 0.0f, 6) : pr9Var);
                        wa9 wa9VarC2 = tn1.c(rg1Var, false);
                        c4b c4bVar8 = c4bVar5;
                        int iHashCode2 = Long.hashCode(uu5Var2.U);
                        scb scbVarM2 = uu5Var2.m();
                        sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarK);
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
                        sr9 sr9VarD4 = ttf.d(pr9Var, 1.0f);
                        boolean zD2 = uu5Var2.d(0.64f) | uu5Var2.g(d5gVar3);
                        Object objT17 = uu5Var2.T();
                        byte b2 = 3;
                        if (zD2 || objT17 == jy1Var2) {
                            objT17 = new va(d5gVar3, b2);
                            uu5Var2.t0(objT17);
                        }
                        tn1.a(0, uu5Var2, bv3.r(sr9VarD4, (gt5) objT17));
                        e4a e4aVar3 = e4aVarZ;
                        z71 z71Var3 = (z71) e4aVar3.getValue();
                        sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
                        Object objT18 = uu5Var2.T();
                        if (objT18 == jy1Var2) {
                            objT18 = new cj(c4bVar8, (byte) 3);
                            uu5Var2.t0(objT18);
                        }
                        sr9 sr9VarK2 = d77.k(sr9VarF, (gt5) objT18);
                        float f10 = f3;
                        jb1 jb1Var8 = jb1Var2;
                        boolean zD3 = uu5Var2.d(f10) | uu5Var2.i(jb1Var8) | uu5Var2.g(d5gVar3);
                        Object objT19 = uu5Var2.T();
                        if (zD3 || objT19 == jy1Var2) {
                            objT19 = new za(f10, (Object) jb1Var8, (Object) d5gVar3, (byte) 2);
                            uu5Var2.t0(objT19);
                        }
                        sr9 sr9VarZ = ick.Z(sr9VarK2, (gt5) objT19);
                        d5g d5gVar7 = d5gVar;
                        if (((Boolean) d5gVar7.getValue()).booleanValue()) {
                            uu5Var2.i0(-152445681);
                            Object objT20 = uu5Var2.T();
                            if (objT20 == jy1Var2) {
                                objT20 = new p60((byte) 27);
                                uu5Var2.t0(objT20);
                            }
                            sr9VarA = a8e.a(pr9Var, (gt5) objT20);
                            i3 = 0;
                            uu5Var2.r(false);
                        } else {
                            d5gVar7 = d5gVar7;
                            i3 = 0;
                            uu5Var2.i0(-152444768);
                            uu5Var2.r(false);
                            sr9VarA = pr9Var;
                        }
                        sr9 sr9VarK3 = sr9VarZ.K(sr9VarA);
                        sbk sbkVar2 = sbkVarN;
                        hb1.f(z71Var3, sbkVar2, sr9VarK3, uu5Var2, i3);
                        if (!((Boolean) d5gVar2.getValue()).booleanValue() || jb1Var8 == null) {
                            sbkVar = sbkVar2;
                            jb1Var3 = jb1Var8;
                            f4 = f10;
                            jy1Var = jy1Var2;
                            d5gVar4 = d5gVar3;
                            nb1Var3 = nb1Var5;
                            f5 = f8;
                            z4 = true;
                            z5 = false;
                            f6 = 0.0f;
                            uu5Var2.i0(-429378390);
                            uu5Var2.r(false);
                        } else {
                            uu5Var2.i0(-430701687);
                            sr9 sr9VarH0 = leg.H0(ttf.h(ttf.f(leg.J0(pr9Var, 0.0f, f10 + 0.0f, 0.0f, 0.0f, 13), 1.0f), 52.0f), 4.0f, 0.0f, 2);
                            boolean zG4 = uu5Var2.g(d5gVar3);
                            Object objT21 = uu5Var2.T();
                            if (zG4 || objT21 == jy1Var2) {
                                objT21 = new va(d5gVar3, (byte) 4);
                                uu5Var2.t0(objT21);
                            }
                            sr9 sr9VarZ2 = ick.Z(sr9VarH0, (gt5) objT21);
                            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
                            int iHashCode3 = Long.hashCode(uu5Var2.U);
                            scb scbVarM3 = uu5Var2.m();
                            sr9 sr9VarF2 = v7h.f0(uu5Var2, sr9VarZ2);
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
                            ayc.k(uu5Var2, ttf.t(pr9Var, 48.0f));
                            sbkVar = sbkVar2;
                            jb1Var3 = jb1Var8;
                            f6 = 0.0f;
                            f4 = f10;
                            d5gVar4 = d5gVar3;
                            f5 = f8;
                            jy1Var = jy1Var2;
                            r4h.b((String) sbkVar2.a.p(Integer.valueOf(z6.k(qb1Var2.a)), new Object[0]), new xj7(1.0f, true), -4294967296L, null, 0L, null, po5.z, 0L, null, new xyg(3), 0L, 2, false, 1, 0, null, ((pl8) uu5Var2.k(sl8.a)).b.h, uu5Var2, 1573248, 24960, 109496);
                            uu5Var2 = uu5Var2;
                            boolean zG5 = uu5Var2.g(nb1Var5);
                            Object objT22 = uu5Var2.T();
                            if (zG5 || objT22 == jy1Var) {
                                objT22 = new yh(0, nb1Var5, nb1.class, "close", "close$app()V", 0, (byte) 11);
                                nb1Var3 = nb1Var5;
                                uu5Var2.t0(objT22);
                            } else {
                                nb1Var3 = nb1Var5;
                            }
                            ick.g((et5) ((fu5) objT22), null, false, null, null, null, lyb.f, uu5Var2, 1572864, 62);
                            z4 = true;
                            uu5Var2.r(true);
                            z5 = false;
                            uu5Var2.r(false);
                        }
                        if (jb1Var3 != null) {
                            uu5Var2.i0(-429338245);
                            z71 z71Var4 = (z71) e4aVar3.getValue();
                            d5gVar5 = d5gVar4;
                            boolean zG6 = uu5Var2.g(d5gVar5);
                            Object objT23 = uu5Var2.T();
                            if (zG6 || objT23 == jy1Var) {
                                objT23 = new ta(d5gVar5, (byte) 2);
                                uu5Var2.t0(objT23);
                            }
                            et5 et5Var = (et5) objT23;
                            ka1Var = this;
                            ck5Var = ck5Var2;
                            jb1 jb1Var9 = jb1Var3;
                            f7 = f4;
                            hb1.c(nb1Var3, z71Var4, jb1Var9, kb9VarN, f7, ck5Var, et5Var, uu5Var2, 196608);
                            jb1Var4 = jb1Var9;
                            uu5Var2.r(z5);
                        } else {
                            ka1Var = this;
                            ck5Var = ck5Var2;
                            jb1Var4 = jb1Var3;
                            f7 = f4;
                            d5gVar5 = d5gVar4;
                            uu5Var2.i0(-429231574);
                            uu5Var2.r(z5);
                        }
                        uu5Var2.r(z4);
                        nba nbaVar = ((z71) e4aVar3.getValue()).c;
                        if (!z3 || nbaVar == null) {
                            uu5Var2.i0(-2111785436);
                            uu5Var2.r(z5);
                        } else {
                            uu5Var2.i0(-2112173680);
                            eh7 eh7Var = (eh7) uu5Var2.k(x13.j);
                            c37 c37Var2 = c37Var;
                            float fT = leg.T(c37Var2, eh7Var);
                            float f11 = fMax2 + f6;
                            ck5 ck5Var3 = ck5Var;
                            s1b s1bVar = new s1b(leg.U(c37Var2, eh7Var), f7 + f6, fT, f11);
                            z71 z71Var5 = (z71) e4aVar3.getValue();
                            boolean zBooleanValue = ((Boolean) d5gVar7.getValue()).booleanValue();
                            Object objT24 = uu5Var2.T();
                            if (objT24 == jy1Var) {
                                objT24 = new cj(c4bVar7, (byte) 4);
                                uu5Var2.t0(objT24);
                            }
                            gt5 gt5Var = (gt5) objT24;
                            float f12 = f5;
                            boolean zG7 = uu5Var2.g(d5gVar5) | uu5Var2.d(f7) | uu5Var2.d(f12);
                            Object objT25 = uu5Var2.T();
                            if (zG7 || objT25 == jy1Var) {
                                objT25 = new pa1(d5gVar5, f7, f12);
                                uu5Var2.t0(objT25);
                            }
                            uu5 uu5Var3 = uu5Var2;
                            hb1.d(nb1Var3, z71Var5, nbaVar, sbkVar, zBooleanValue, s1bVar, f11, jb1Var4, ea6Var3, ck5Var3, gt5Var, (et5) objT25, uu5Var3, 805306368);
                            uu5Var2 = uu5Var3;
                            uu5Var2.r(false);
                        }
                        uu5Var2.r(z4);
                    } else {
                        uu5Var2.b0();
                    }
                    return woi.a;
                }
            }, uu5Var), uu5Var, 3078, 6);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new la1(nb1Var, qb1Var, e81Var, f, f2, c37Var, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v4 */
    public static final void f(z71 z71Var, sbk sbkVar, sr9 sr9Var, uu5 uu5Var, int i) {
        uu5 uu5Var2;
        String strI;
        s6 s6Var;
        f6 f6Var;
        int i2;
        int i3;
        uu5 uu5Var3;
        int i4;
        uu5Var.k0(-1546152416);
        int i5 = i | (uu5Var.g(z71Var) ? 4 : 2) | (uu5Var.g(sbkVar) ? 32 : 16) | (uu5Var.g(sr9Var) ? 256 : 128);
        if (uu5Var.Y(i5 & 1, (i5 & 147) != 146)) {
            qb1 qb1Var = z71Var.a;
            z8h z8hVar = qb1Var.c;
            s6 s6Var2 = qb1Var.a;
            boolean z = z8hVar == z8h.u;
            Locale locale = ((Configuration) uu5Var.k(st.a)).getLocales().get(0);
            sr9 sr9VarH0 = leg.H0(sr9Var, 24.0f, 0.0f, 2);
            bo2 bo2VarA = zn2.a(new ee0(6.0f, true, new ds()), xe8.H, uu5Var, 54);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarH0);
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
            z3g z3gVar = d81.a;
            sbkVar.getClass();
            f6 f6Var2 = sbkVar.a;
            int iOrdinal = z71Var.b.ordinal();
            if (iOrdinal == 0) {
                strI = z6.i(z71Var.a, sbkVar);
            } else if (iOrdinal == 1) {
                strI = (String) f6Var2.p(Integer.valueOf(R.string.achievement_back_not_earned), new Object[0]);
            } else if (iOrdinal == 2) {
                strI = (String) f6Var2.p(Integer.valueOf(R.string.achievement_back_one_off), new Object[0]);
            } else {
                if (iOrdinal != 3) {
                    qp3.c();
                    return;
                }
                strI = null;
            }
            if (strI == null) {
                uu5Var.i0(-575927966);
                uu5Var.r(false);
                s6Var = s6Var2;
                i3 = 0;
                i2 = 3;
                uu5Var3 = uu5Var;
                f6Var = f6Var2;
            } else {
                uu5Var.i0(-575927965);
                locale.getClass();
                String upperCase = strI.toUpperCase(locale);
                upperCase.getClass();
                s6Var = s6Var2;
                f6Var = f6Var2;
                i2 = 3;
                i3 = 0;
                r4h.b(upperCase, null, wl2.c(0.74f, -4294967296L), null, 0L, null, po5.z, qt.D(1), null, new xyg(3), 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(sl8.a)).b.n, uu5Var, 102236544, 0, 129722);
                uu5Var3 = uu5Var;
                uu5Var3.r(false);
            }
            String str = (String) f6Var.p(Integer.valueOf(z ? R.string.achievement_hidden_description : z6.k(s6Var)), new Object[i3]);
            zk4 zk4Var = sl8.a;
            t5h t5hVar = ((pl8) uu5Var3.k(zk4Var)).b.f;
            po5 po5Var = po5.A;
            Object objT = uu5Var3.T();
            if (objT == a13.a) {
                objT = new p60((byte) 29);
                uu5Var3.t0(objT);
            }
            r4h.b(str, a8e.b(pr9.q, i3, (gt5) objT), -4294967296L, null, 0L, null, po5Var, 0L, null, new xyg(i2), 0L, 0, false, 0, 0, null, t5hVar, uu5Var, 1573248, 0, 129976);
            if (z) {
                i4 = R.string.achievement_hidden_desc;
            } else {
                int i6 = z6.c;
                s6Var.getClass();
                switch (s6Var.ordinal()) {
                    case 0:
                        i4 = R.string.achievement_desc_final_credits;
                        break;
                    case 1:
                        i4 = R.string.achievement_desc_long_haul;
                        break;
                    case 2:
                        i4 = R.string.achievement_desc_season_finale;
                        break;
                    case 3:
                        i4 = R.string.achievement_desc_pilot_episode;
                        break;
                    case 4:
                        i4 = R.string.achievement_desc_archive_reel;
                        break;
                    case 5:
                        i4 = R.string.achievement_desc_full_palette;
                        break;
                    case 6:
                        i4 = R.string.achievement_desc_atlas;
                        break;
                    case 7:
                        i4 = R.string.achievement_desc_directors_cut;
                        break;
                    case 8:
                        i4 = R.string.achievement_desc_familiar_face;
                        break;
                    case 9:
                        i4 = R.string.achievement_desc_month_by_month;
                        break;
                    case 10:
                        i4 = R.string.achievement_desc_double_feature;
                        break;
                    case 11:
                        i4 = R.string.achievement_desc_day_one;
                        break;
                    case 12:
                        i4 = R.string.achievement_desc_time_warp;
                        break;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        i4 = R.string.achievement_desc_full_circle;
                        break;
                    case 14:
                        i4 = R.string.achievement_desc_ticket_stubs;
                        break;
                    case 15:
                        i4 = R.string.achievement_desc_remote_control;
                        break;
                    case 16:
                        i4 = R.string.achievement_desc_running_time;
                        break;
                    case 17:
                        i4 = R.string.achievement_desc_scorecard;
                        break;
                    default:
                        qp3.c();
                        return;
                }
            }
            r4h.b((String) f6Var.p(Integer.valueOf(i4), new Object[i3]), null, wl2.c(0.8f, -4294967296L), null, 0L, null, null, 0L, null, new xyg(3), 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.j, uu5Var, 384, 0, 130042);
            uu5Var2 = uu5Var;
            nba nbaVar = z71Var.c;
            lba lbaVar = nbaVar instanceof lba ? (lba) nbaVar : null;
            if (lbaVar == null) {
                uu5Var2.i0(-574795195);
                uu5Var2.r(i3);
            } else {
                uu5Var2.i0(-574795194);
                Long l = lbaVar.a;
                r4h.b(l != null ? (String) f6Var.p(Integer.valueOf(R.string.achievement_back_earned_on), new String[]{f81.f(l.longValue())}) : (String) f6Var.p(Integer.valueOf(R.string.achievement_earned), new Object[i3]), null, wl2.c(0.92f, -4294967296L), null, 0L, null, po5.y, 0L, null, new xyg(3), 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.k, uu5Var2, 1573248, 0, 129978);
                uu5Var2 = uu5Var2;
                uu5Var2.r(i3);
            }
            uu5Var2.r(true);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new g5(z71Var, sbkVar, sr9Var, i, (byte) 16);
        }
    }

    public static final sr9 g(sr9 sr9Var, final nb1 nb1Var, final qb1 qb1Var) {
        sr9Var.getClass();
        nb1Var.getClass();
        qb1Var.getClass();
        final byte b2 = 0;
        sr9 sr9VarS = ayc.S(sr9Var, new gt5() { // from class: va1
            /* JADX WARN: Code duplicated, block: B:11:0x0039  */
            @Override // defpackage.gt5
            public final Object j(Object obj) {
                float f;
                byte b3 = b2;
                woi woiVar = woi.a;
                qb1 qb1Var2 = qb1Var;
                nb1 nb1Var2 = nb1Var;
                switch (b3) {
                    case 0:
                        dh7 dh7Var = (dh7) obj;
                        dh7Var.getClass();
                        s6 s6Var = qb1Var2.a;
                        b1d b1dVarG = qgl.g(dh7Var.F(0L), d26.P(dh7Var.a()));
                        nb1Var2.getClass();
                        s6Var.getClass();
                        nb1Var2.l.put(s6Var, b1dVarG);
                        qb1 qb1Var3 = (qb1) nb1Var2.e.getValue();
                        if ((qb1Var3 != null ? qb1Var3.a : null) == s6Var) {
                            nb1Var2.d.c.setValue(b1dVarG);
                        }
                        break;
                    default:
                        xcd xcdVar = (xcd) obj;
                        xcdVar.getClass();
                        s6 s6Var2 = qb1Var2.a;
                        nb1Var2.getClass();
                        s6Var2.getClass();
                        if (((Boolean) nb1Var2.d.d.getValue()).booleanValue()) {
                            qb1 qb1Var4 = (qb1) nb1Var2.e.getValue();
                            if ((qb1Var4 != null ? qb1Var4.a : null) == s6Var2) {
                                f = 0.0f;
                            } else {
                                f = 1.0f;
                            }
                        } else {
                            f = 1.0f;
                        }
                        xcdVar.c(f);
                        break;
                }
                return woiVar;
            }
        });
        final byte b3 = 1;
        return ick.Z(sr9VarS, new gt5() { // from class: va1
            /* JADX WARN: Code duplicated, block: B:11:0x0039  */
            @Override // defpackage.gt5
            public final Object j(Object obj) {
                float f;
                byte b4 = b3;
                woi woiVar = woi.a;
                qb1 qb1Var2 = qb1Var;
                nb1 nb1Var2 = nb1Var;
                switch (b4) {
                    case 0:
                        dh7 dh7Var = (dh7) obj;
                        dh7Var.getClass();
                        s6 s6Var = qb1Var2.a;
                        b1d b1dVarG = qgl.g(dh7Var.F(0L), d26.P(dh7Var.a()));
                        nb1Var2.getClass();
                        s6Var.getClass();
                        nb1Var2.l.put(s6Var, b1dVarG);
                        qb1 qb1Var3 = (qb1) nb1Var2.e.getValue();
                        if ((qb1Var3 != null ? qb1Var3.a : null) == s6Var) {
                            nb1Var2.d.c.setValue(b1dVarG);
                        }
                        break;
                    default:
                        xcd xcdVar = (xcd) obj;
                        xcdVar.getClass();
                        s6 s6Var2 = qb1Var2.a;
                        nb1Var2.getClass();
                        s6Var2.getClass();
                        if (((Boolean) nb1Var2.d.d.getValue()).booleanValue()) {
                            qb1 qb1Var4 = (qb1) nb1Var2.e.getValue();
                            if ((qb1Var4 != null ? qb1Var4.a : null) == s6Var2) {
                                f = 0.0f;
                            } else {
                                f = 1.0f;
                            }
                        } else {
                            f = 1.0f;
                        }
                        xcdVar.c(f);
                        break;
                }
                return woiVar;
            }
        });
    }

    public static final nb1 h(uu5 uu5Var) {
        wzi wziVarA = zl9.a(uu5Var);
        e81 e81Var = (e81) d26.R(r1d.a(e81.class), wziVarA, null, (szi) uu5Var.k(zl9.a), v76.I(wziVarA), uu5Var);
        Object objT = uu5Var.T();
        Object obj = a13.a;
        if (objT == obj) {
            objT = jn4.B(uu5Var);
            uu5Var.t0(objT);
        }
        hc3 hc3Var = (hc3) objT;
        boolean zF = g06.f(uu5Var);
        boolean zG = uu5Var.g(e81Var) | uu5Var.g(hc3Var) | uu5Var.h(zF);
        Object objT2 = uu5Var.T();
        if (zG || objT2 == obj) {
            objT2 = new nb1(hc3Var, zF, new eb1(2, e81Var.b, m81.class, "opened", "opened(Lcom/cinopsys/movieshows/domain/achievements/Achievement;Lcom/cinopsys/movieshows/ui/screens/achievements/BadgeOpenedFrom;)V", 0, (byte) 0));
            uu5Var.t0(objT2);
        }
        return (nb1) objT2;
    }
}
