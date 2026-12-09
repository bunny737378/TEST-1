package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.icu.text.CompactDecimalFormat;
import android.os.Build;
import android.view.View;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.cinopsys.movieshows.R;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public abstract class yy1 {
    public static jw6 a;
    public static jw6 b;
    public static jw6 c;
    public static jw6 d;
    public static jw6 e;
    public static jw6 f;
    public static jw6 g;
    public static jw6 h;

    public static final void A(z2h z2hVar, boolean z, uu5 uu5Var, int i) {
        v4h v4hVarE;
        uu5Var.k0(626339208);
        int i2 = (uu5Var.i(z2hVar) ? 4 : 2) | i | (uu5Var.h(z) ? 32 : 16);
        if (!uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            uu5Var.b0();
        } else if (z) {
            uu5Var.i0(1530097388);
            eq7 eq7Var = z2hVar.d;
            u4h u4hVar = null;
            if (eq7Var != null && (v4hVarE = eq7Var.e()) != null) {
                u4h u4hVar2 = v4hVarE.a;
                eq7 eq7Var2 = z2hVar.d;
                if (!(eq7Var2 != null ? eq7Var2.p : true)) {
                    u4hVar = u4hVar2;
                }
            }
            if (u4hVar == null) {
                uu5Var.i0(1530097387);
                uu5Var.r(false);
            } else {
                uu5Var.i0(1530097388);
                if (h5h.d(z2hVar.l().b)) {
                    uu5Var.i0(2110860558);
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(2109807302);
                    int iG = z2hVar.b.g((int) (z2hVar.l().b >> 32));
                    int iG2 = z2hVar.b.g((int) (z2hVar.l().b & 4294967295L));
                    xad xadVarA = u4hVar.a(iG);
                    xad xadVarA2 = u4hVar.a(Math.max(iG2 - 1, 0));
                    eq7 eq7Var3 = z2hVar.d;
                    if (eq7Var3 == null || !((Boolean) eq7Var3.m.getValue()).booleanValue()) {
                        uu5Var.i0(2110490542);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(2110225306);
                        z6e.D(true, xadVarA, z2hVar, uu5Var, ((i2 << 6) & 896) | 518);
                        uu5Var.r(false);
                    }
                    eq7 eq7Var4 = z2hVar.d;
                    if (eq7Var4 == null || !((Boolean) eq7Var4.n.getValue()).booleanValue()) {
                        uu5Var.i0(2110838734);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(2110574459);
                        z6e.D(false, xadVarA2, z2hVar, uu5Var, 518 | ((i2 << 6) & 896));
                        uu5Var.r(false);
                    }
                    uu5Var.r(false);
                }
                eq7 eq7Var5 = z2hVar.d;
                if (eq7Var5 != null) {
                    f4b f4bVar = eq7Var5.l;
                    if (!e77.i(z2hVar.t.a.t, z2hVar.l().a.t)) {
                        f4bVar.setValue(Boolean.FALSE);
                    }
                    if (eq7Var5.c()) {
                        if (((Boolean) f4bVar.getValue()).booleanValue()) {
                            z2hVar.s();
                        } else {
                            z2hVar.m();
                        }
                    }
                }
                uu5Var.r(false);
            }
            uu5Var.r(false);
        } else {
            uu5Var.i0(1989076778);
            uu5Var.r(false);
            z2hVar.m();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new uh((Object) z2hVar, z, i, (byte) 3);
        }
    }

    /* JADX WARN: Failed to calculate best type for var: r0v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v2 ??, new type: float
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
    /* JADX WARN: Failed to calculate best type for var: r0v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v3 ??, new type: float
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
    /* JADX WARN: Failed to calculate best type for var: r0v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v4 ??, new type: float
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
    /* JADX WARN: Failed to calculate best type for var: r0v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v5 ??, new type: float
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
    /* JADX WARN: Failed to calculate best type for var: r10v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v3 ??, new type: float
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
    /* JADX WARN: Failed to calculate best type for var: r4v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v0 ??, new type: float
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
    /* JADX WARN: Failed to calculate best type for var: r4v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v1 ??, new type: float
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
    /* JADX WARN: Failed to calculate best type for var: r4v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v2 ??, new type: float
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
    /* JADX WARN: Failed to calculate best type for var: r4v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v3 ??, new type: float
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
    /* JADX WARN: Failed to calculate best type for var: r4v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v4 ??, new type: float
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
    /* JADX WARN: Failed to calculate best type for var: r5v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v1 ??, new type: float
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
    /* JADX WARN: Failed to calculate best type for var: r5v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v2 ??, new type: float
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
    /* JADX WARN: Failed to calculate best type for var: r5v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v3 ??, new type: float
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
    /* JADX WARN: Failed to calculate best type for var: r5v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v4 ??, new type: float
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
    /* JADX WARN: Failed to calculate best type for var: r5v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v5 ??, new type: float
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
    /* JADX WARN: Failed to calculate best type for var: r8v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v5 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r8v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v5 ??, new type: float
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
    /* JADX WARN: Failed to calculate best type for var: r8v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v6 ??, new type: float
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
    /* JADX WARN: Failed to calculate best type for var: r8v7 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v7 ??, new type: float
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
    /* JADX WARN: Failed to calculate best type for var: r8v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v8 ??, new type: float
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
    /* JADX WARN: Failed to calculate best type for var: r8v9 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v9 ??, new type: float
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
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v5 ??, new type: float
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    public static final long A0(float r49, long r50) {
        /*
            Method dump skipped, instruction units count: 1406
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yy1.A0(float, long):long");
    }

    public static final void B(r58 r58Var, gt5 gt5Var, uu5 uu5Var, int i) {
        int i2;
        boolean z;
        long j;
        long j2;
        r58 r58Var2 = r58Var;
        gt5 gt5Var2 = gt5Var;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(1830071502);
        if ((i & 6) == 0) {
            i2 = i | (uu5Var2.e(r58Var2.ordinal()) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var2.i(gt5Var2) ? 32 : 16;
        }
        if (uu5Var2.Y(i2 & 1, (i2 & 19) != 18)) {
            Object objT = uu5Var2.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = tl8.B(Boolean.FALSE);
                uu5Var2.t0(objT);
            }
            e4a e4aVar = (e4a) objT;
            String strD0 = ual.d0(R.string.sort_title, uu5Var2);
            r58 r58Var3 = r58.q;
            List listO = bn1.O(new k3b(r58Var3, strD0), new k3b(r58.t, ual.d0(R.string.sort_updated_at, uu5Var2)), new k3b(r58.u, ual.d0(R.string.sort_item_count, uu5Var2)));
            Iterator it = listO.iterator();
            while (true) {
                if (!it.hasNext()) {
                    vbd.m("Collection contains no element matching the predicate.");
                    return;
                }
                k3b k3bVar = (k3b) it.next();
                if (k3bVar.q == r58Var2) {
                    String str = (String) k3bVar.t;
                    boolean z2 = r58Var2 != r58Var3;
                    z3g z3gVar = new z3g(8.0f, 8.0f, 8.0f, 8.0f);
                    zk4 zk4Var = sl8.a;
                    long j3 = ((pl8) uu5Var2.k(zk4Var)).a.r;
                    long j4 = ((pl8) uu5Var2.k(zk4Var)).a.s;
                    if (z2) {
                        uu5Var2.i0(-653936223);
                        zk4 zk4Var2 = p6h.g;
                        j2 = ((hc2) uu5Var2.k(zk4Var2)).j;
                        z = false;
                        uu5Var2.r(false);
                        uu5Var2.i0(-653778433);
                        long j5 = ((hc2) uu5Var2.k(zk4Var2)).k;
                        uu5Var2.r(false);
                        j = j5;
                    } else {
                        z = false;
                        uu5Var2.i0(-653879400);
                        long jG = qf2.g(wl2.c(0.5f, j3), uu5Var2);
                        uu5Var2.r(false);
                        uu5Var2.i0(-653719967);
                        long j6 = ((pl8) uu5Var2.k(zk4Var)).a.q;
                        uu5Var2.r(false);
                        j = j6;
                        j2 = jG;
                    }
                    long jF = qf2.f(z2, uu5Var2);
                    float f2 = z2 ? 0.0f : 1.0f;
                    wa9 wa9VarC = tn1.c(xe8.u, z);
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
                    tl8.P(e00Var, uu5Var2, wa9VarC);
                    e00 e00Var2 = akd.x;
                    tl8.P(e00Var2, uu5Var2, scbVarM);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    e00 e00Var3 = akd.z;
                    tl8.P(e00Var3, uu5Var2, numValueOf);
                    tl8.K(uu5Var2);
                    e00 e00Var4 = akd.w;
                    tl8.P(e00Var4, uu5Var2, sr9VarF0);
                    sr9 sr9VarD = ual.d(v76.w(dtk.g(pr9Var, z3gVar), j2, qt.e), f2, jF, z3gVar);
                    Object objT2 = uu5Var2.T();
                    if (objT2 == jy1Var) {
                        objT2 = new kt2(e4aVar, (byte) 10);
                        uu5Var2.t0(objT2);
                    }
                    sr9 sr9VarG0 = leg.G0(ayc.q(sr9VarD, false, null, null, (et5) objT2, 15), 10.0f, 8.0f);
                    xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
                    int iHashCode2 = Long.hashCode(uu5Var2.U);
                    scb scbVarM2 = uu5Var2.m();
                    sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarG0);
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(za7Var);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(e00Var, uu5Var2, xhdVarA);
                    tl8.P(e00Var2, uu5Var2, scbVarM2);
                    tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
                    tl8.P(e00Var4, uu5Var2, sr9VarF1);
                    rs6.a(s6e.H(), cg5.m(ual.d0(R.string.sort_by, uu5Var2), ": ", str), ttf.p(pr9Var, 20.0f), j, uu5Var2, 0, 0);
                    uu5Var2.r(true);
                    boolean zBooleanValue = ((Boolean) e4aVar.getValue()).booleanValue();
                    Object objT3 = uu5Var2.T();
                    if (objT3 == jy1Var) {
                        objT3 = new kt2(e4aVar, (byte) 11);
                        uu5Var2.t0(objT3);
                    }
                    gt5Var2 = gt5Var;
                    cz1.e(zBooleanValue, (et5) objT3, null, 0L, ul8.N(-344763501, new rj3(listO, gt5Var2, e4aVar, (byte) 2), uu5Var2), uu5Var2, 24624);
                    uu5Var2 = uu5Var2;
                    uu5Var2.r(true);
                    break;
                }
                r58Var2 = r58Var;
            }
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new d40((Object) r58Var, (Object) gt5Var2, i, (byte) 8);
        }
    }

    public static final mx6 B0(mx6 mx6Var, boolean z) {
        if (z && (mx6Var == null || !mx6Var.isEmpty())) {
            Iterator<E> it = mx6Var.iterator();
            while (it.hasNext()) {
                if (((String) it.next()).length() > 0) {
                    return mx6Var;
                }
            }
        }
        return dvf.t;
    }

    public static final void C(z2h z2hVar, uu5 uu5Var, int i) {
        b40 b40VarK;
        uu5Var.k0(-1436003720);
        int i2 = (uu5Var.i(z2hVar) ? 4 : 2) | i;
        boolean z = true;
        byte b2 = 0;
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            eq7 eq7Var = z2hVar.d;
            if (eq7Var == null || !((Boolean) eq7Var.o.getValue()).booleanValue() || (b40VarK = z2hVar.k()) == null || b40VarK.t.length() <= 0) {
                uu5Var.i0(-2111042550);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-2112351432);
                int i3 = i2 & 14;
                boolean z2 = i3 == 4 || uu5Var.g(z2hVar);
                Object objT = uu5Var.T();
                jy1 jy1Var = a13.a;
                if (z2 || objT == jy1Var) {
                    objT = new u2h(z2hVar);
                    uu5Var.t0(objT);
                }
                o0h o0hVar = (o0h) objT;
                w04 w04Var = (w04) uu5Var.k(x13.e);
                ana anaVar = z2hVar.b;
                long j = z2hVar.l().b;
                int i4 = h5h.c;
                int iG = anaVar.g((int) (j >> 32));
                eq7 eq7Var2 = z2hVar.d;
                v4h v4hVarE = eq7Var2 != null ? eq7Var2.e() : null;
                v4hVarE.getClass();
                u4h u4hVar = v4hVarE.a;
                b1d b1dVarC = u4hVar.c(zsk.u(iG, 0, u4hVar.a.a.t.length()));
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((w04Var.y0(2.0f) / 2.0f) + b1dVarC.a)) << 32) | (((long) Float.floatToRawIntBits(b1dVarC.d)) & 4294967295L);
                boolean zF = uu5Var.f(jFloatToRawIntBits);
                Object objT2 = uu5Var.T();
                if (zF || objT2 == jy1Var) {
                    objT2 = new fb3(jFloatToRawIntBits);
                    uu5Var.t0(objT2);
                }
                cna cnaVar = (cna) objT2;
                boolean zI = uu5Var.i(o0hVar);
                if (i3 != 4 && !uu5Var.i(z2hVar)) {
                    z = false;
                }
                boolean z3 = zI | z;
                Object objT3 = uu5Var.T();
                if (z3 || objT3 == jy1Var) {
                    objT3 = new hb3(o0hVar, z2hVar, b2);
                    uu5Var.t0(objT3);
                }
                sr9 sr9VarB = rjg.b(pr9.q, o0hVar, (PointerInputEventHandler) objT3);
                boolean zF2 = uu5Var.f(jFloatToRawIntBits);
                Object objT4 = uu5Var.T();
                if (zF2 || objT4 == jy1Var) {
                    objT4 = new xa(jFloatToRawIntBits, (byte) 3);
                    uu5Var.t0(objT4);
                }
                u6e.g(cnaVar, a8e.b(sr9VarB, false, (gt5) objT4), 0L, uu5Var, 0, 4);
                uu5Var.r(false);
            }
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new f6(z2hVar, i, (byte) 16);
        }
    }

    public static final void C0(float f2, int i, hod hodVar) {
        mt0 mt0Var = hodVar.a;
        int iG0 = g0(mt0Var);
        byte b2 = 6;
        float fV = k2g.V(f2, 0, 6) * 2.0f;
        byte b3 = 1;
        float fU = k2g.U(f2, 0.2f, 1) * 3.0f;
        hod.b(hodVar, 50.0f, 42.0f, 50.0f, iG0, 0.0f, hodVar.h(50.0f, 40.0f, 50.0f, b3.d(f2, 0.14f, mt0Var.e ? 0.7f : 0.5f, 3, 4), iG0), 16);
        hodVar.r();
        hodVar.n(fV, 50.0f, 112.0f);
        byte b4 = 2;
        float fV2 = k2g.V(f2, 2, 4) * 1.2f;
        hodVar.r();
        hodVar.n(fU, 46.4f, 64.8f);
        dbg.G(hodVar, new float[]{50.0f, 6.0f, 70.0f, 12.0f, 84.0f, 26.0f, 90.0f, 44.0f, 89.0f, 66.0f, 81.0f, 61.0f, 78.0f, 70.0f, 70.0f, 64.0f, 30.0f, 64.0f, 22.0f, 70.0f, 19.0f, 61.0f, 11.0f, 66.0f, 10.0f, 44.0f, 16.0f, 26.0f, 30.0f, 12.0f}, -15396069, 2.0f, 8);
        hodVar.m();
        dbg.C(46.0f, -526863, hodVar);
        hodVar.r();
        hodVar.n(fU, 46.4f, 64.8f);
        dbg.H(hodVar, 46.0f);
        byte b5 = 9;
        dbg.F(hodVar, 46.0f, i, f2, -13356993, 0, false, i == 1 || i == 9, new x02((byte) 28), 112);
        float f3 = 70.0f + fV2;
        float f4 = 58.0f - fV2;
        float f5 = 42.0f + fV2;
        O(hodVar, -13948619, 34.0f, 16.0f, 0.88f, -15396069, -15988208, 1.6f, new y02(new float[]{24.0f, 64.0f, 14.0f, f3, 18.0f, 56.0f, 9.0f, f4, 15.0f, 45.0f, 7.0f, f5, 15.0f, 34.0f, 11.0f, 22.0f, 24.0f, 21.0f, 25.0f, 9.0f + fV2, 36.0f, 15.0f, 43.0f, 7.0f, 51.0f, 14.0f, 59.0f, 8.0f - fV2, 64.0f, 16.0f, 76.0f, 11.0f + fV2, 76.0f, 22.0f, 89.0f, 23.0f - fV2, 85.0f, 34.0f, 93.0f, f5, 85.0f, 45.0f, 91.0f, f4, 82.0f, 56.0f, 86.0f, f3, 76.0f, 64.0f, 73.0f, 43.0f, 70.0f, 53.0f, 65.0f, 39.0f, 60.0f, 50.0f, 56.0f, 37.0f, 51.0f, 52.0f, 47.0f, 37.0f, 42.0f, 50.0f, 38.0f, 39.0f, 33.0f, 52.0f, 30.0f, 42.0f, 27.0f, 55.0f}, b2), 128);
        dbg.Z(48.0f, 44.0f, 31.0f, 212.0f, 300.0f, 0.9f, -10001281, 5, hodVar);
        hodVar.m();
        O(hodVar, -11637338, 40.0f, 80.0f, 0.86f, 0, 0, 0.0f, new a12((byte) 21), 240);
        hod.i(hodVar, -526863, dbg.d0(-526863), 1.5f, null, new a12((byte) 23), 24);
        float fV3 = k2g.V(f2, 3, 4) * 0.4f;
        O(hodVar, mt0Var.b, 37.0f, 68.0f, 0.86f, dbg.W(mt0Var), dbg.X(mt0Var), 1.3f, new a12((byte) 24), 128);
        hod.x(hodVar, dbg.X(mt0Var), 4.0f, 0.0f, null, new gf(fV3, (byte) 28), 12);
        hod.x(hodVar, mt0Var.b, 2.5f, 0.0f, null, new gf(fV3, (byte) 29), 12);
        float f6 = f2 % 6.0f;
        float f7 = (f6 - 1.2f) / 1.0f;
        float f8 = f6 - 3.6f;
        float f9 = f8 / 1.0f;
        float fZ = (k2g.z(f7) - k2g.z(f9)) * (-11.0f);
        float fZ2 = k2g.z(f8 / 0.4f) + (1.0f - k2g.z((f6 - 1.6f) / 0.6f));
        float fZ3 = k2g.z(k2g.M(f6, 4.75f, 0.5f));
        int iD0 = dbg.d0(-3620136);
        float[] fArr = {71.0f, 77.0f, 71.6f, (0.3f * fZ3) + 69.4f, 70.6f, (0.6f * fZ3) + 61.8f};
        hod.g(hodVar, -1, 0.0f, null, new y02(fArr, hodVar, (byte) 11), 6);
        hod.g(hodVar, -2962208, 0.0f, null, new y02(fArr, b3), 6);
        hod.x(hodVar, iD0, 0.9f, 0.0f, null, new y02(fArr, hodVar, b4), 12);
        hodVar.r();
        hodVar.y(0.0f, (0.9f * fZ3) + fZ);
        hodVar.n((k2g.z(f9) * 10.0f) + (k2g.z(f7) * (-10.0f)), 74.0f, 57.0f);
        hod.g(hodVar, -1, fZ2, null, new a12(hodVar, (byte) 3), 4);
        hod.x(hodVar, iD0, 0.9f, fZ2, null, new a12(hodVar, b5), 8);
        hodVar.m();
        hodVar.t(80.0f, 52.0f, (3.4f * fZ3) + 0.6f, fZ3, dbg.f0(0.5f, iG0, -1));
        hodVar.m();
        u6e.c0(hodVar, 46.0f, 26.0f, i, f2);
    }

    public static final void D(j31 j31Var, et5 et5Var, uu5 uu5Var, int i) {
        uu5 uu5Var2;
        byte b2;
        uu5Var.k0(-1407349097);
        int i2 = i | (uu5Var.g(j31Var) ? 4 : 2) | (uu5Var.i(et5Var) ? 32 : 16);
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            hgd hgdVar = new hgd(0);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarQ = ayc.q(pr9Var, false, null, hgdVar, et5Var, 11);
            bo2 bo2VarA = zn2.a(new ee0(4.0f, true, new ds()), xe8.G, uu5Var, 6);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarQ);
            u03.d.getClass();
            uu5Var.m0();
            boolean z = uu5Var.T;
            za7 za7Var = ci7.l0;
            if (z) {
                uu5Var.l(za7Var);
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
            sr9 sr9VarH = b3.h(8.0f, 8.0f, 8.0f, 8.0f, d26.f(0.6666667f, ttf.f(pr9Var, 1.0f), false));
            zk4 zk4Var = sl8.a;
            sr9 sr9VarW = v76.w(sr9VarH, ((pl8) uu5Var.k(zk4Var)).a.r, qt.e);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarW);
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
            qgl.a(j31Var.e, null, ttf.d(pr9Var, 1.0f), s73.a, uu5Var, 1573296, 1976);
            uu5Var.r(true);
            r4h.b(j31Var.c, null, 0L, null, 0L, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, ((pl8) uu5Var.k(zk4Var)).b.n, uu5Var, 0, 24960, 110590);
            uu5Var2 = uu5Var;
            Integer num = j31Var.d;
            if (num == null) {
                uu5Var2.i0(-170991420);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(-170991419);
                r4h.b(String.valueOf(num.intValue()), null, ((pl8) uu5Var2.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.o, uu5Var, 0, 0, 131066);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            }
            b2 = 1;
            uu5Var2.r(true);
        } else {
            uu5Var2 = uu5Var;
            b2 = 1;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new p21(j31Var, et5Var, i, b2);
        }
    }

    public static final void D0(god godVar, float f2, float f3) {
        float f4 = 7.0f + f2;
        godVar.e(f4, 0.2f + f3);
        float f5 = f2 + 8.6f;
        godVar.d(f5, f3 - 1.6f);
        godVar.d(f5, 4.4f + f3);
        godVar.d(f4, f3 + 6.0f);
        godVar.m();
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ef  */
    public static final void E(rd3 rd3Var, gt5 gt5Var, et5 et5Var, uu5 uu5Var, int i) {
        boolean zG;
        Object objT;
        uu5Var.k0(-1471252811);
        int i2 = i | (uu5Var.g(rd3Var) ? 4 : 2) | (uu5Var.i(gt5Var) ? 32 : 16) | (uu5Var.i(et5Var) ? 256 : 128);
        byte b2 = 0;
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            boolean z = xcg.y1(rd3Var.a).toString().length() >= 2;
            mx6 mx6Var = z ? rd3Var.c : rd3Var.b;
            if (z && rd3Var.d && ((k0) mx6Var).isEmpty()) {
                uu5Var.i0(-829701583);
                c(lyb.k, uu5Var, 6);
                uu5Var.r(false);
            } else if (!z) {
                uu5Var.i0(49459999);
                v56 v56Var = new v56(3);
                ee0 ee0Var = new ee0(10.0f, true, new ds());
                ee0 ee0Var2 = new ee0(12.0f, true, new ds());
                s1b s1bVarM = leg.M(0.0f, 0.0f, 0.0f, 24.0f, 7);
                zG = uu5Var.g(mx6Var) | ((i2 & 112) == 32);
                objT = uu5Var.T();
                if (zG || objT == a13.a) {
                    objT = new xd3(mx6Var, gt5Var, b2);
                    uu5Var.t0(objT);
                }
                jn4.n(v56Var, null, null, s1bVarM, ee0Var2, ee0Var, null, false, null, null, (gt5) objT, uu5Var, 1769472, 1942);
                uu5Var.r(false);
            } else if (rd3Var.e) {
                uu5Var.i0(-829698257);
                t(et5Var, uu5Var, (i2 >> 3) & 112);
                uu5Var.r(false);
            } else if (((k0) mx6Var).isEmpty()) {
                uu5Var.i0(-829694938);
                c(lyb.l, uu5Var, 6);
                uu5Var.r(false);
            } else {
                uu5Var.i0(49459999);
                v56 v56Var2 = new v56(3);
                ee0 ee0Var3 = new ee0(10.0f, true, new ds());
                ee0 ee0Var4 = new ee0(12.0f, true, new ds());
                s1b s1bVarM2 = leg.M(0.0f, 0.0f, 0.0f, 24.0f, 7);
                zG = uu5Var.g(mx6Var) | ((i2 & 112) == 32);
                objT = uu5Var.T();
                if (zG) {
                    objT = new xd3(mx6Var, gt5Var, b2);
                    uu5Var.t0(objT);
                } else {
                    objT = new xd3(mx6Var, gt5Var, b2);
                    uu5Var.t0(objT);
                }
                jn4.n(v56Var2, null, null, s1bVarM2, ee0Var4, ee0Var3, null, false, null, null, (gt5) objT, uu5Var, 1769472, 1942);
                uu5Var.r(false);
            }
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new yd3(rd3Var, gt5Var, et5Var, i, (byte) 0);
        }
    }

    public static final void E0(god godVar, float f2, float f3) {
        godVar.e(0.4f + f2, f3);
        float f4 = f3 - 1.6f;
        godVar.d(2.0f + f2, f4);
        godVar.d(8.6f + f2, f4);
        godVar.d(f2 + 7.0f, f3);
        godVar.m();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0011, code lost:
    
        if (r3 <= r2) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int F(int r2, int r3, int r4, boolean r5) {
        /*
            r0 = 0
            if (r3 < r4) goto L6
            if (r5 == 0) goto L15
            return r0
        L6:
            if (r5 != 0) goto Lb
            if (r3 > r2) goto Lf
            goto L13
        Lb:
            int r1 = r4 - r3
            if (r1 > r2) goto L1a
        Lf:
            if (r5 == 0) goto L17
            if (r3 > r2) goto L15
        L13:
            int r2 = r2 - r3
            return r2
        L15:
            int r4 = r4 - r3
            return r4
        L17:
            int r4 = r4 - r3
            if (r4 <= r2) goto L1b
        L1a:
            return r2
        L1b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yy1.F(int, int, int, boolean):int");
    }

    public static final void F0(hod hodVar, float f2, float f3, float f4, int i, float f5, int i2, boolean z) {
        int i3;
        float f6;
        float f7;
        float f8;
        int i4;
        int i5;
        float f9;
        float f10;
        float f11 = 0.92f;
        float f12 = 1.0f;
        float fU = 1.0f - (k2g.u(f5) * 0.92f);
        float fH = k2g.H(f5) * f4 * (z ? 0.12f : 0.28f);
        int i6 = 1;
        int[] iArr = {-1, 1};
        int i7 = 0;
        while (i7 < 2) {
            int i8 = iArr[i7];
            float f13 = (i8 * f3) + 50.0f;
            float f14 = 0.36f;
            if (i == i6 || i == 9 || (i == 2 && i8 == i6)) {
                i3 = i6;
                i7 = i7;
                hod.x(hodVar, i2, f4 * 0.36f, 0.0f, null, new p30(f13, f4, f2, (byte) 14), 12);
            } else {
                if (i != 4) {
                    f6 = (i == 5 || i == 8) ? 0.6f : f12;
                } else {
                    f6 = 0.4f;
                }
                if (i == 3) {
                    f7 = 1.16f;
                } else if (i != 6) {
                    f7 = i != 7 ? f12 : f11;
                } else {
                    f7 = 1.08f;
                }
                if (i != 3) {
                    f14 = i != 7 ? 0.48f : 0.3f;
                }
                float f15 = f4 * f14;
                hodVar.r();
                float f16 = f4 * f7;
                hodVar.s(f12, f6 * fU, f13, f2 + f16);
                if (z) {
                    f8 = f13;
                    i5 = 3;
                    i4 = 6;
                    i3 = 1;
                    f9 = f2;
                    hod.e(hodVar, f8, f9, 0.82f * f4 * f7, f16, i2, 0.0f, null, 96);
                    f10 = f4;
                } else {
                    f8 = f13;
                    i4 = 6;
                    i5 = 3;
                    i3 = 1;
                    f9 = f2;
                    f10 = f4;
                    hod.i(hodVar, -780, i2, f4 * 0.2f, null, new it0(f8, f9, f10, f7, (byte) 3), 24);
                    hod.e(hodVar, f8 + fH, (f10 * 0.12f) + f9, f15, f15 * 1.12f, i2, 0.0f, null, 96);
                }
                if (i == i4) {
                    hod.v(hodVar, f8 + fH, (0.05f * f10) + f9, ((k2g.V(f5, i5, 4) * 0.2f) + 0.9f) * f10 * (z ? 0.62f : 0.4f), z ? -14020 : -1, 0.0f, null, 240);
                } else {
                    hod.b(hodVar, (f8 + fH) - ((z ? 0.2f : 0.18f) * f10), f9 - (f10 * 0.2f), f10 * (z ? 0.24f : 0.17f), -1, 0.0f, null, 48);
                }
                hodVar.m();
            }
            i7++;
            i6 = i3;
            f11 = 0.92f;
            f12 = 1.0f;
        }
    }

    public static final void G(Throwable th, et5 et5Var) {
        L0(th, et5Var);
    }

    public static float G0(float f2, int i, int i2) {
        return ee6.b((i2 + 4.0f) * f2, i, 4.0f, 0.0f, 1.0f);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:28:0x00fe A[LOOP:0: B:25:0x00e2->B:28:0x00fe, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:63:0x010b A[EDGE_INSN: B:63:0x010b->B:30:0x010b BREAK  A[LOOP:0: B:25:0x00e2->B:28:0x00fe], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x01a1 -> B:56:0x01a7). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object H(defpackage.ujg r25, long r26, int r28, defpackage.f6 r29, defpackage.bd1 r30) {
        /*
            Method dump skipped, instruction units count: 443
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yy1.H(ujg, long, int, f6, bd1):java.lang.Object");
    }

    public static final void H0(i4h i4hVar, eq7 eq7Var, c4h c4hVar, ww6 ww6Var, ana anaVar) {
        oj8 oj8Var = eq7Var.d;
        ya3 ya3Var = eq7Var.v;
        ya3 ya3Var2 = eq7Var.w;
        o1d o1dVar = new o1d();
        dng dngVar = new dng(oj8Var, ya3Var, o1dVar, (byte) 2);
        jkb jkbVar = i4hVar.a;
        jkbVar.g(c4hVar, ww6Var, dngVar, ya3Var2);
        m4h m4hVar = new m4h(i4hVar, jkbVar);
        i4hVar.b.set(m4hVar);
        o1dVar.q = m4hVar;
        eq7Var.e = m4hVar;
        n0(eq7Var, c4hVar, anaVar);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00da  */
    /* JADX WARN: Code duplicated, block: B:27:0x00f7 A[LOOP:0: B:23:0x00d8->B:27:0x00f7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:62:0x00f4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x0194 -> B:55:0x019a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object I(defpackage.ujg r26, long r27, defpackage.nz r29, defpackage.bd1 r30) {
        /*
            Method dump skipped, instruction units count: 423
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yy1.I(ujg, long, nz, bd1):java.lang.Object");
    }

    public static final void I0(float f2, int i, hod hodVar) {
        byte b2;
        float f3;
        int i2;
        float f4;
        float f5;
        final int i3;
        float f6;
        int iD0 = dbg.d0(-3121010);
        mt0 mt0Var = hodVar.a;
        int iG0 = g0(mt0Var);
        byte b3 = 0;
        byte b4 = 1;
        final boolean z = i == 5;
        int i4 = 0;
        while (true) {
            b2 = 2;
            if (i4 >= 2) {
                break;
            }
            float fB = k2g.B(f2, i4 * 0.5f, 2);
            hod.x(hodVar, iG0, 2.2f - (1.2f * fB), ((float) Math.sin(3.1415927f * fB)) * 0.9f, null, new gf(fB, (byte) 21), 8);
            i4++;
        }
        hodVar.r();
        float f7 = 50.0f;
        hodVar.n(k2g.V(f2, 0, 6) * 1.4f, 50.0f, 104.0f);
        hod.i(hodVar, -2064472, iD0, 1.6f, null, new q30(9, new float[]{50.0f, 21.0f, 74.0f, 28.0f, 80.0f, 48.0f, 82.0f, 66.0f, 74.0f, 71.0f, 26.0f, 71.0f, 18.0f, 66.0f, 20.0f, 48.0f, 26.0f, 28.0f}, 4.0f), 24);
        dbg.C(52.0f, -13817545, hodVar);
        hod.i(hodVar, -1, dbg.d0(-4673336), 1.2f, null, new x02((byte) 29), 24);
        hod.x(hodVar, -1460916, 0.9f, 0.0f, null, new a12(b3), 12);
        hod hodVar2 = hodVar;
        hod.b(hodVar2, 50.0f, 94.0f, 1.6f, -1460916, 0.0f, null, 48);
        dbg.H(hodVar2, 52.0f);
        if (z) {
            int[] iArr = {-1, 1};
            int i5 = 0;
            while (i5 < 2) {
                hod.e(hodVar2, (iArr[i5] * 15.5f) + f7, 64.5f, 4.6f, 2.4f, -33123, 0.45f, null, 64);
                i5++;
                hodVar2 = hodVar;
                f7 = f7;
            }
            f3 = f7;
            f4 = 0.5f;
            dbg.E(56.0f, f2, 1.0f, i, -12794753, hodVar);
            dbg.D(47.0f, f2, i, iD0, hodVar);
            i2 = iD0;
            hodVar.k(53.0f, 62.8f, 52.0f, 64.0f, 0.9f, 0.8f, dbg.X(mt0Var));
            hod.i(hodVar, -8771008, dbg.X(mt0Var), 0.9f, null, new a12(b4), 24);
            i3 = i;
            f5 = 52.0f;
            f6 = f2;
        } else {
            f3 = 50.0f;
            i2 = iD0;
            f4 = 0.5f;
            dbg.F(hodVar, 52.0f, i, f2, -12794753, i2, false, false, null, 480);
            f5 = 52.0f;
            i3 = i;
            f6 = f2;
        }
        if (i3 != 1 && i3 != 9) {
            final float fU = (1.0f - k2g.u(f6)) * b3.d(f6, f4, f4, 2, 4);
            hod.g(hodVar, -1, 0.35f + (0.65f * fU), null, new gt5() { // from class: b12
                @Override // defpackage.gt5
                public final Object j(Object obj) {
                    god godVar = (god) obj;
                    godVar.getClass();
                    int[] iArr2 = {-1, 1};
                    for (int i6 = 0; i6 < 2; i6++) {
                        int i7 = iArr2[i6];
                        if (i3 != 2 || i7 != 1) {
                            float f8 = (((i7 * 11.5f) + 50.0f) - 1.8f) + (z ? 1.3f : 0.0f);
                            float f9 = (fU * 1.6f) + 1.6f;
                            float f10 = 54.2f - f9;
                            godVar.e(f8, f10);
                            godVar.h(f8, 54.2f, f8 + f9, 54.2f);
                            godVar.h(f8, 54.2f, f8, 54.2f + f9);
                            godVar.h(f8, 54.2f, f8 - f9, 54.2f);
                            godVar.h(f8, 54.2f, f8, f10);
                            godVar.m();
                        }
                    }
                    return woi.a;
                }
            }, 4);
        }
        a12 a12Var = new a12(b2);
        float f8 = f5;
        int i6 = i3;
        O(hodVar, -481594, 38.0f, 26.0f, 0.9f, -2064472, i2, 1.6f, a12Var, 128);
        dbg.Z(50.0f, 50.0f, 27.0f, 208.0f, 296.0f, 0.95f, -7700, 5, hodVar);
        hod hodVar3 = hodVar;
        int[] iArr2 = {-1, 1};
        for (int i7 = 0; i7 < 2; i7++) {
            int i8 = iArr2[i7];
            float f9 = i8;
            float f10 = (17.0f * f9) + f3;
            hodVar3.r();
            hodVar3.n(((k2g.U(f6, i8 < 0 ? 0.0f : 0.08f, 2) * 4.0f) + 24.0f) * f9, f10, 31.0f);
            hod.i(hodVar3, -13356993, -15856622, 1.4f, null, new gf(f10, (byte) 22), 24);
            hodVar3 = hodVar;
            hod.g(hodVar3, -7699296, 0.9f, null, new gf(f10, (byte) 23), 4);
            hodVar3.m();
        }
        hodVar3.m();
        float fAbs = Math.abs(k2g.V(f6, 3, 4));
        float f11 = 76.0f - (11.0f * fAbs);
        float f12 = 1.0f - fAbs;
        float f13 = 1.0f - (((0.18f * f12) * f12) * f12);
        hodVar3.r();
        hodVar3.s(1.0f / f13, f13, 82.0f, 5.0f + f11);
        hodVar3.n(b3.d(f6, 14.0f, 28.0f, 3, 4), 82.0f, f11);
        hod.i(hodVar3, -1457529, dbg.d0(-1457529), 1.2f, null, new gf(f11, (byte) 24), 24);
        hod.x(hodVar, dbg.d0(-1457529), 0.6f, 0.6f, null, new gf(f11, (byte) 25), 8);
        hodVar.m();
        u6e.c0(hodVar, f8, 26.0f, i6, f6);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v3, types: [o1d] */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    public static final Object J(ujg ujgVar, long j, bd1 bd1Var) throws Throwable {
        cg4 cg4Var;
        Object obj;
        jmb jmbVar;
        j1d j1dVar;
        if (bd1Var instanceof cg4) {
            cg4Var = (cg4) bd1Var;
            int i = cg4Var.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                cg4Var.z = i - Integer.MIN_VALUE;
            } else {
                cg4Var = new cg4(bd1Var);
            }
        } else {
            cg4Var = new cg4(bd1Var);
        }
        Object obj2 = cg4Var.y;
        int i2 = cg4Var.z;
        try {
            if (i2 == 0) {
                d26.N(obj2);
                if (!l0(ujgVar.w.L, j)) {
                    List list = ujgVar.w.L.a;
                    int size = list.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= size) {
                            obj = null;
                            break;
                        }
                        obj = list.get(i3);
                        if (imb.a(((jmb) obj).a, j)) {
                            break;
                        }
                        i3++;
                    }
                    jmbVar = (jmb) obj;
                    if (jmbVar != null) {
                        o1d o1dVar = new o1d();
                        o1d o1dVar2 = new o1d();
                        o1dVar2.q = jmbVar;
                        long jC = ujgVar.k().c();
                        j1d j1dVar2 = new j1d();
                        ut5 dg4Var = new dg4(j1dVar2, o1dVar2, o1dVar, null);
                        cg4Var.v = jmbVar;
                        cg4Var.w = o1dVar;
                        cg4Var.x = j1dVar2;
                        cg4Var.z = 1;
                        Object objM = ujgVar.m(jC, dg4Var, cg4Var);
                        Object obj3 = jc3.q;
                        if (objM == obj3) {
                            return obj3;
                        }
                        j1dVar = j1dVar2;
                        j = o1dVar;
                    }
                }
                return null;
            }
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j1dVar = cg4Var.x;
            o1d o1dVar3 = cg4Var.w;
            jmbVar = cg4Var.v;
            d26.N(obj2);
            j = o1dVar3;
            if (j1dVar.q) {
                jmb jmbVar2 = (jmb) j.q;
                return jmbVar2 == null ? jmbVar : jmbVar2;
            }
            return null;
        } catch (dmb unused) {
            jmb jmbVar3 = (jmb) j.q;
            return jmbVar3 != null ? jmbVar3 : jmbVar;
        }
    }

    public static final void J0(float f2, int i, hod hodVar) {
        int i2;
        byte b2;
        float f3;
        hod hodVar2 = hodVar;
        int iH0 = h0(hodVar2);
        hodVar2.r();
        byte b3 = 6;
        float f4 = 100.0f;
        hodVar2.n(k2g.V(f2, 0, 6) * 1.2f, 50.0f, 100.0f);
        char c2 = 2;
        hodVar2.y(0.0f, k2g.U(f2, 0.25f, 2) * 0.5f);
        float[] fArr = new float[3];
        int i3 = 0;
        while (true) {
            i2 = 1;
            if (i3 >= 3) {
                break;
            }
            fArr[i3] = (k2g.U(f2, i3 * 0.12f, 1) * 1.2f) + new float[]{-54.0f, -38.0f, -22.0f}[i3];
            i3++;
        }
        int[] iArr = {-3657156, -13751754, -724760};
        int[] iArr2 = {-11920858, -4048316, -13751754};
        int i4 = 0;
        while (true) {
            b2 = 17;
            f3 = f4;
            if (i4 >= 3) {
                break;
            }
            hodVar2.r();
            hodVar2.n(fArr[i4], 31.0f, 85.0f);
            int i5 = iArr[i4];
            n22 n22Var = new n22(hodVar2, b2);
            int iD0 = i4 == i2 ? -15856622 : dbg.d0(i5);
            int i6 = i4;
            hod.g(hodVar2, i5, 0.0f, null, n22Var, 6);
            hodVar2 = hodVar;
            hod.x(hodVar2, iArr2[i6], 0.85f, 0.95f, null, new q22((byte) 4), 8);
            hod.x(hodVar2, iD0, 1.1f, 0.0f, null, n22Var, 12);
            hodVar2.m();
            i4 = i6 + 1;
            i2 = i2;
            fArr = fArr;
            f4 = f3;
            c2 = c2;
        }
        int i7 = i2;
        float[] fArr2 = fArr;
        char c3 = c2;
        hod.i(hodVar2, -14020, dbg.d0(-14020), 0.9f, null, new zh1(hodVar2, fArr2, b3), 24);
        hodVar2.r();
        hodVar2.n(fArr2[c3], 31.0f, 85.0f);
        float fT = zsk.t((k2g.B(f2, 0.1f, i7) - 0.05f) / 0.3f, 0.0f, 1.0f);
        float f5 = 75.0f - (21.0f * fT);
        float fSin = (float) Math.sin(fT * 3.1415927f);
        if (fSin < 0.0f) {
            fSin = 0.0f;
        }
        hod.x(hodVar2, -1, 1.5f, fSin, null, new l22(f5, b2), 8);
        float fM = k2g.M(k2g.B(f2, 0.1f, i7), 0.36f, 0.14f);
        hodVar.t(31.0f, 54.0f, fM * 4.5f, fM, -1);
        hodVar.m();
        dbg.C(51.0f, -724502, hodVar);
        hod.x(hodVar, dbg.d0(-724502), 1.2f, 0.0f, null, new n22((byte) 21), 12);
        n22 n22Var2 = new n22((byte) 22);
        int iD1 = dbg.d0(-13667770);
        hod.g(hodVar, -13667770, 0.0f, null, n22Var2, 6);
        hod.g(hodVar, dbg.I(-13667770), 0.0f, null, new o22((byte) 24), 6);
        hod.x(hodVar, iD1, 1.5f, 0.0f, null, n22Var2, 12);
        c22 c22Var = new c22(k2g.U(f2, 0.1f, 3), k2g.U(f2, 0.35f, 3), (byte) 27);
        hod.g(hodVar, -13883085, 0.0f, null, c22Var, 6);
        hod.x(hodVar, -15988208, 1.1f, 0.0f, null, c22Var, 12);
        dbg.H(hodVar, 51.0f);
        hod.i(hodVar, -14020, dbg.d0(-14020), 0.6f, null, new m30(hodVar, f2, (byte) 7), 24);
        dbg.F(hodVar, 51.0f, i, f2, -11910576, dbg.d0(-11160468), false, false, null, 480);
        P(hodVar, -11160468, 1.6f, new n22((byte) 18), new n22((byte) 19));
        hodVar.m();
        float fZ = k2g.z((k2g.C(f2, 0, 6) - 0.38f) / 0.36f);
        float fSin2 = (float) Math.sin(fZ * 3.1415927f);
        float f6 = fSin2 < 0.0f ? 0.0f : fSin2;
        float f7 = (fZ * 92.0f) + 32.0f;
        float f8 = (36.0f * f6) + 12.0f;
        float f9 = f7 - f8;
        double d2 = (f7 * 3.1415927f) / 180.0f;
        float fCos = (((float) Math.cos(d2)) * f3) + 24.0f;
        float fSin3 = (((float) Math.sin(d2)) * f3) - 14.0f;
        double d3 = (3.1415927f * f9) / 180.0f;
        float fCos2 = (((float) Math.cos(d3)) * f3) + 24.0f;
        float fSin4 = (((float) Math.sin(d3)) * f3) - 14.0f;
        Float fValueOf = Float.valueOf(0.0f);
        Integer numValueOf = Integer.valueOf(dbg.B(iH0, 0.0f));
        Float fValueOf2 = Float.valueOf(0.55f);
        Integer numValueOf2 = Integer.valueOf(dbg.B(iH0, 0.95f));
        Float fValueOf3 = Float.valueOf(1.0f);
        Integer numValueOf3 = Integer.valueOf(dbg.f0(0.7f, iH0, -1));
        Number[] numberArr = new Number[6];
        numberArr[0] = fValueOf;
        numberArr[i7] = numValueOf;
        numberArr[c3] = fValueOf2;
        numberArr[3] = numValueOf2;
        numberArr[4] = fValueOf3;
        numberArr[5] = numValueOf3;
        hodVar.f(iH0, f6, hodVar.j(fCos2, fSin4, fCos, fSin3, numberArr), new c22(f9, f8, (byte) 25));
        hod.x(hodVar, -1, 1.3f, f6 * 0.9f, null, new c22(f7, f8, (byte) 26), 8);
        u6e.c0(hodVar, 51.0f, 26.0f, i, f2);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:27:0x00f1 A[LOOP:0: B:24:0x00d5->B:27:0x00f1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:61:0x00fe A[EDGE_INSN: B:61:0x00fe->B:29:0x00fe BREAK  A[LOOP:0: B:24:0x00d5->B:27:0x00f1], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x0188 -> B:55:0x018a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object K(defpackage.ujg r26, long r27, defpackage.f7e r29, defpackage.bd1 r30) {
        /*
            Method dump skipped, instruction units count: 405
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yy1.K(ujg, long, f7e, bd1):java.lang.Object");
    }

    public static final void K0(int i) {
        throw new o9e(bjb.C(i, "An unknown field for index "));
    }

    public static final float L(float f2, float f3, float f4, eh7 eh7Var) {
        eh7Var.getClass();
        return eh7Var == eh7.t ? (f4 - f2) - f3 : f2;
    }

    public static final boolean L0(Throwable th, et5 et5Var) {
        List listAsList;
        Object objInvoke;
        th.getClass();
        Integer num = f97.a;
        b64 b64Var = null;
        if (num == null || num.intValue() >= 19) {
            Throwable[] suppressed = th.getSuppressed();
            suppressed.getClass();
            listAsList = Arrays.asList(suppressed);
            listAsList.getClass();
        } else {
            Method method = djb.b;
            if (method == null || (objInvoke = method.invoke(th, null)) == null) {
                listAsList = mp4.q;
            } else {
                listAsList = Arrays.asList((Throwable[]) objInvoke);
                listAsList.getClass();
            }
        }
        int size = listAsList.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            if (((Throwable) listAsList.get(i)) instanceof b64) {
                return false;
            }
        }
        try {
            r03 r03Var = (r03) et5Var.b();
            if (r03Var != null) {
                List list = r03Var.a;
                if (r03Var.b) {
                    int size2 = list.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        if (((t03) list.get(i2)).b != null) {
                            z = true;
                            break;
                        }
                    }
                } else if (!list.isEmpty()) {
                    z = true;
                    break;
                }
            }
            if (z) {
                r03Var.getClass();
                b64Var = new b64(r03Var);
            }
        } catch (Throwable th2) {
            b64Var = th2;
        }
        if (b64Var != null) {
            gq4.G(th, b64Var);
        }
        return z;
    }

    public static final void M(float f2, int i, hod hodVar) {
        int i2;
        float f3;
        float f4;
        int i3;
        float f5;
        hod hodVar2;
        int iH0 = h0(hodVar);
        byte b2 = 0;
        float fC = k2g.C(f2, 0, 6);
        float f6 = 0.62f;
        float fZ = k2g.z((fC - 0.5f) / 0.05f) - k2g.z((fC - 0.62f) / 0.26f);
        float fM = k2g.M(fC, 0.45f, 0.12f);
        hodVar.r();
        hodVar.n(k2g.V(f2, 0, 6) * 1.0f, 50.0f, 104.0f);
        hodVar.y(0.0f, k2g.U(f2, 0.25f, 2) * 0.5f);
        float fU = k2g.U(f2, 0.0f, 3);
        float fU2 = k2g.U(f2, -0.15f, 3);
        float fU3 = k2g.U(f2, -0.3f, 3);
        float fU4 = k2g.U(f2, -0.45f, 3);
        h22 h22Var = new h22(k2g.U(f2, -0.2f, 3), fU, fU2, fU3, fU4, (byte) 1);
        hod.g(hodVar, -592904, 0.0f, null, h22Var, 6);
        hod.g(hodVar, dbg.I(-592904), 0.0f, null, new it0(fU4, fU3, fU, fU2, (byte) 7), 6);
        hod.x(hodVar, -11910056, 1.5f, 0.0f, null, h22Var, 12);
        dbg.C(54.0f, -538555, hodVar);
        hod.x(hodVar, dbg.d0(-538555), 1.0f, 0.0f, null, new n22((byte) 28), 12);
        hod.q(hodVar, 48.5f, 85.0f, 3.0f, 4.6f, 1.2f, -2566942, 0.0f, null, 192);
        byte b3 = 29;
        n22 n22Var = new n22(b3);
        hod.g(hodVar, -592904, 0.0f, null, n22Var, 6);
        hod.x(hodVar, -11910056, 1.2f, 0.0f, null, n22Var, 12);
        hod.g(hodVar, -14015437, 0.0f, null, new o22(b2), 6);
        dbg.H(hodVar, 54.0f);
        mt0 mt0Var = hodVar.a;
        hod.g(hodVar, dbg.W(mt0Var), 0.0f, null, new o22((byte) 1), 6);
        int iF0 = dbg.f0(0.25f, dbg.X(mt0Var), mt0Var.b);
        byte b4 = 5;
        if (i == 0 || i == 4 || i == 5 || i == 8) {
            i2 = i;
            f3 = f2;
            float fH = k2g.H(f3) * 0.9f;
            if (i2 != 8) {
                f4 = fH;
                i3 = iF0;
                hod.g(hodVar, -33123, 0.4f, null, new q22(b4), 4);
            } else {
                f4 = fH;
                i3 = iF0;
            }
            if (i2 == 4) {
                f6 = 0.42f;
            } else if (i2 != 5 && i2 != 8) {
                f6 = 0.8f;
            }
            f5 = 1.0f;
            float fU5 = (1.0f - (k2g.u(f3) * 0.92f)) * f6 * 2.8f;
            float f7 = 61.0f;
            hod.g(hodVar, -1, 0.0f, null, new c22(f7, fU5, b3), 6);
            hod.g(hodVar, -14412257, 0.0f, null, new p30(f4, f7, fU5, b3), 6);
            hod.x(hodVar, -14412257, 1.2f, 0.0f, null, new r22(f7, fU5, b2), 12);
            hod.x(hodVar, dbg.X(mt0Var), 0.7f, 0.6f, null, new l22(f7, (byte) 25), 8);
            dbg.D(50.5f, f3, i2, i3, hodVar);
            float f8 = f4 * 0.5f;
            hodVar.k(52.0f + f8, 64.8f, 51.0f + f8, 66.0f, 0.9f, 0.8f, dbg.X(mt0Var));
            if (i2 == 0) {
                hodVar2 = hodVar;
                hod.x(hodVar2, dbg.X(mt0Var), 0.9f, 0.0f, null, new q22((byte) 6), 12);
            } else {
                u6e.d0((f4 * 0.6f) + 50.0f, 70.5f, 3.2f, f3, i2, dbg.X(mt0Var), hodVar);
                hodVar2 = hodVar;
            }
        } else {
            hodVar2 = hodVar;
            dbg.F(hodVar2, 54.0f, i, f2, -10861002, iF0, false, false, null, 480);
            i2 = i;
            f3 = f2;
            f5 = 1.0f;
        }
        hod.g(hodVar2, -1, 0.9f, null, new p22(hodVar2, b2), 4);
        float fT = zsk.t((k2g.B(f3, 0.1f, 1) - 0.05f) / 0.3f, 0.0f, f5);
        float fSin = (float) Math.sin(3.1415927f * fT);
        if (fSin < 0.0f) {
            fSin = 0.0f;
        }
        hod.x(hodVar, -1, 2.4f, fSin * 0.75f, null, new l22(fT, (byte) 18), 8);
        float fM2 = k2g.M(k2g.B(f3, 0.1f, 1), 0.37f, 0.12f);
        hodVar.t(66.0f, 32.0f, fM2 * 5.5f, fM2, -1);
        hod.b(hodVar, 73.0f, 84.0f, 26.0f, iH0, 0.0f, hodVar.h(73.0f, 84.0f, 26.0f, fZ * 0.85f, dbg.f0(0.35f, iH0, -1)), 16);
        hod.g(hodVar, iH0, fZ * 0.9f, null, new l22(fZ, (byte) 19), 4);
        hodVar.r();
        float f9 = ((fZ * 0.36f) + 1.15f) - (fM * 0.09f);
        hodVar.y((-2.5f) * fZ, (-2.0f) * fZ);
        hodVar.s(f9, f9, 73.0f, 84.0f);
        int I = dbg.I(-2082236);
        n22 n22Var2 = new n22(hodVar, (byte) 23);
        int iD0 = dbg.d0(-2082236);
        hod.g(hodVar, I, 0.0f, null, n22Var2, 6);
        hod.x(hodVar, iD0, 1.3f, 0.0f, null, n22Var2, 12);
        P(hodVar, -2082236, 1.4f, new n22(hodVar, (byte) 24), new n22((byte) 25));
        n22 n22Var3 = new n22(hodVar, (byte) 26);
        int iD1 = dbg.d0(-2082236);
        hod.g(hodVar, -2082236, 0.0f, null, n22Var3, 6);
        hod.g(hodVar, dbg.I(-2082236), 0.0f, null, new o22((byte) 15), 6);
        hod.x(hodVar, iD1, 1.2f, 0.0f, null, n22Var3, 12);
        hodVar.m();
        hodVar.m();
        u6e.c0(hodVar, 54.0f, 26.0f, i2, f3);
    }

    public static final void N(hod hodVar, int i, float f2, float f3, float f4, int i2, int i3, float f5, float f6, gt5 gt5Var) {
        hod.g(hodVar, i2, f6, null, gt5Var, 4);
        hodVar.r();
        hodVar.s(f4, f4, f2, f3);
        hod.g(hodVar, i, f6, null, gt5Var, 4);
        hodVar.m();
        hod.x(hodVar, i3, f5, f6, null, gt5Var, 8);
    }

    public static /* synthetic */ void O(hod hodVar, int i, float f2, float f3, float f4, int i2, int i3, float f5, gt5 gt5Var, int i4) {
        N(hodVar, i, f2, f3, f4, (i4 & 16) != 0 ? dbg.I(i) : i2, (i4 & 32) != 0 ? dbg.d0(i) : i3, (i4 & 64) != 0 ? 1.5f : f5, 1.0f, gt5Var);
    }

    public static void P(hod hodVar, int i, float f2, gt5 gt5Var, gt5 gt5Var2) {
        int iD0 = dbg.d0(i);
        hod.g(hodVar, i, 0.0f, null, gt5Var, 6);
        gt5Var2.j(hodVar);
        hod.x(hodVar, iD0, f2, 0.0f, null, gt5Var, 12);
    }

    public static final int Q(float f2, float f3, int i, eh7 eh7Var) {
        eh7Var.getClass();
        return zsk.u((int) ((L(f2, 0.0f, f3, eh7Var) / f3) * i), 0, i - 1);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x007f  */
    /* JADX WARN: Code duplicated, block: B:26:0x0093 A[LOOP:0: B:23:0x007d->B:26:0x0093, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:51:0x009c A[EDGE_INSN: B:51:0x009c->B:28:0x009c BREAK  A[LOOP:0: B:23:0x007d->B:26:0x0093], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x006f -> B:22:0x0074). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object R(defpackage.ujg r18, long r19, defpackage.la3 r21) {
        /*
            Method dump skipped, instruction units count: 225
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yy1.R(ujg, long, la3):java.lang.Object");
    }

    public static final Object S(omb ombVar, gt5 gt5Var, et5 et5Var, et5 et5Var2, ut5 ut5Var, ja3 ja3Var) {
        Object objV = zr4.v(ombVar, new gg4(new np2((byte) 18), new ve2(gt5Var, (byte) 1), ut5Var, et5Var2, new qf(et5Var, (byte) 20), (ja3) null), ja3Var);
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        if (objV != jc3Var) {
            objV = woiVar;
        }
        return objV == jc3Var ? objV : woiVar;
    }

    public static Object T(omb ombVar, gt5 gt5Var, zfb zfbVar, w10 w10Var, ut5 ut5Var, ja3 ja3Var, int i) {
        if ((i & 1) != 0) {
            gt5Var = new d24((byte) 19);
        }
        gt5 gt5Var2 = gt5Var;
        qt5 ee4Var = zfbVar;
        if ((i & 2) != 0) {
            ee4Var = new ee4((byte) 1);
        }
        qt5 qt5Var = ee4Var;
        Object ee4Var2 = w10Var;
        if ((i & 4) != 0) {
            ee4Var2 = new ee4((byte) 2);
        }
        Object objV = zr4.v(ombVar, new gg4((Object) gt5Var2, (qt5) ut5Var, qt5Var, ee4Var2, (ja3) null, (byte) 1), ja3Var);
        return objV == jc3.q ? objV : woi.a;
    }

    public static final mx6 U(List list, List list2) {
        o37 o37VarE;
        list.getClass();
        list2.getClass();
        ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new k3b((e0d) it.next(), Boolean.TRUE));
        }
        ArrayList arrayList2 = new ArrayList(rl2.t0(list2, 10));
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(new k3b((e0d) it2.next(), Boolean.FALSE));
        }
        ArrayList arrayListF1 = ql2.f1(arrayList, arrayList2);
        ArrayList arrayList3 = new ArrayList(rl2.t0(arrayListF1, 10));
        int size = arrayListF1.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListF1.get(i);
            i++;
            k3b k3bVar = (k3b) obj;
            e0d e0dVar = (e0d) k3bVar.q;
            boolean zBooleanValue = ((Boolean) k3bVar.t).booleanValue();
            String str = e0dVar.e;
            if (str != null) {
                gu3 gu3Var = gu3.a;
                o37VarE = gu3.E(str);
            } else {
                o37VarE = null;
            }
            arrayList3.add(new z64(e0dVar, zBooleanValue, o37VarE));
        }
        return ayc.h0(ql2.n1(arrayList3, new pk5((byte) 27)));
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0056  */
    /* JADX WARN: Code duplicated, block: B:24:0x005c  */
    /* JADX WARN: Code duplicated, block: B:26:0x005f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x004c -> B:18:0x004f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object V(defpackage.ujg r6, long r7, defpackage.gt5 r9, defpackage.bd1 r10) {
        /*
            boolean r0 = r10 instanceof defpackage.jg4
            if (r0 == 0) goto L13
            r0 = r10
            jg4 r0 = (defpackage.jg4) r0
            int r1 = r0.z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.z = r1
            goto L18
        L13:
            jg4 r0 = new jg4
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.y
            int r1 = r0.z
            r2 = 1
            if (r1 == 0) goto L38
            if (r1 != r2) goto L31
            long r6 = r0.x
            gt5 r8 = r0.w
            ujg r9 = r0.v
            defpackage.d26.N(r10)
            r1 = r0
            r0 = r8
            r4 = r6
            r6 = r9
            r7 = r10
            r9 = r4
            goto L4f
        L31:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r6)
            r6 = 0
            return r6
        L38:
            defpackage.d26.N(r10)
            r1 = r0
            r0 = r9
            r9 = r7
        L3e:
            r1.v = r6
            r1.w = r0
            r1.x = r9
            r1.z = r2
            java.lang.Object r7 = R(r6, r7, r1)
            jc3 r8 = defpackage.jc3.q
            if (r7 != r8) goto L4f
            return r8
        L4f:
            jmb r7 = (defpackage.jmb) r7
            if (r7 != 0) goto L56
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            return r6
        L56:
            boolean r8 = defpackage.q7b.E(r7)
            if (r8 == 0) goto L5f
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            return r6
        L5f:
            r0.j(r7)
            long r7 = r7.a
            goto L3e
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yy1.V(ujg, long, gt5, bd1):java.lang.Object");
    }

    public static final String W(long j, Set set) {
        gu3 gu3Var = gu3.a;
        String strC = gu3.c(j, vah.b, "-");
        String strP = lra.p("cinopsys_backup_", strC, ".json.gz");
        int i = 2;
        while (set.contains(strP)) {
            strP = tb2.n("cinopsys_backup_", strC, "-", i, ".json.gz");
            i++;
        }
        return strP;
    }

    public static final cn2 X(Context context) throws Throwable {
        if (Build.VERSION.SDK_INT < 34) {
            oph ophVarZ = Z(context);
            long j = ophVarZ.x;
            long j2 = ophVarZ.A;
            long j3 = ophVarZ.z;
            long j4 = ophVarZ.w;
            long j5 = ophVarZ.y;
            long j6 = ophVarZ.E;
            long j7 = ophVarZ.H;
            long j8 = ophVarZ.G;
            long j9 = ophVarZ.D;
            long j10 = ophVarZ.L;
            long j11 = ophVarZ.O;
            long j12 = ophVarZ.N;
            long j13 = ophVarZ.K;
            long j14 = ophVarZ.s;
            long j15 = ophVarZ.g;
            long j16 = ophVarZ.l;
            return dn2.c(j, j2, j3, j4, j5, j6, j7, j8, j9, j10, j11, j12, j13, j14, j15, j14, j15, j16, ophVarZ.i, j, j15, ophVarZ.o, ophVarZ.j, j16, ophVarZ.u, ophVarZ.m, ophVarZ.q, ophVarZ.p, ophVarZ.n, ophVarZ.r, ophVarZ.t, j14, j4, j, ophVarZ.B, j3, j9, j6, ophVarZ.I, j8, j13, j10, ophVarZ.P, j12, 62914560, 0);
        }
        Resources.Theme theme = context.getTheme();
        if (theme == null) {
            theme = context.getResources().newTheme();
        }
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(R.style.mc3_dark_scheme, lpc.b);
        try {
            long color = ((long) typedArrayObtainStyledAttributes.getColor(21, 0)) << 32;
            long color2 = ((long) typedArrayObtainStyledAttributes.getColor(5, 0)) << 32;
            long color3 = ((long) typedArrayObtainStyledAttributes.getColor(22, 0)) << 32;
            long color4 = ((long) typedArrayObtainStyledAttributes.getColor(6, 0)) << 32;
            long color5 = ((long) typedArrayObtainStyledAttributes.getColor(2, 0)) << 32;
            long color6 = ((long) typedArrayObtainStyledAttributes.getColor(25, 0)) << 32;
            long color7 = ((long) typedArrayObtainStyledAttributes.getColor(9, 0)) << 32;
            long color8 = ((long) typedArrayObtainStyledAttributes.getColor(26, 0)) << 32;
            long color9 = ((long) typedArrayObtainStyledAttributes.getColor(10, 0)) << 32;
            long color10 = ((long) typedArrayObtainStyledAttributes.getColor(39, 0)) << 32;
            long color11 = ((long) typedArrayObtainStyledAttributes.getColor(15, 0)) << 32;
            long color12 = ((long) typedArrayObtainStyledAttributes.getColor(40, 0)) << 32;
            long color13 = ((long) typedArrayObtainStyledAttributes.getColor(16, 0)) << 32;
            long color14 = ((long) typedArrayObtainStyledAttributes.getColor(0, 0)) << 32;
            long color15 = ((long) typedArrayObtainStyledAttributes.getColor(4, 0)) << 32;
            long color16 = ((long) typedArrayObtainStyledAttributes.getColor(29, 0)) << 32;
            long color17 = ((long) typedArrayObtainStyledAttributes.getColor(13, 0)) << 32;
            long color18 = ((long) typedArrayObtainStyledAttributes.getColor(38, 0)) << 32;
            long color19 = ((long) typedArrayObtainStyledAttributes.getColor(14, 0)) << 32;
            long color20 = ((long) typedArrayObtainStyledAttributes.getColor(3, 0)) << 32;
            long color21 = ((long) typedArrayObtainStyledAttributes.getColor(1, 0)) << 32;
            long color22 = ((long) typedArrayObtainStyledAttributes.getColor(19, 0)) << 32;
            long color23 = ((long) typedArrayObtainStyledAttributes.getColor(20, 0)) << 32;
            long color24 = ((long) typedArrayObtainStyledAttributes.getColor(30, 0)) << 32;
            long color25 = ((long) typedArrayObtainStyledAttributes.getColor(36, 0)) << 32;
            return dn2.c(color, color2, color3, color4, color5, color6, color7, color8, color9, color10, color11, color12, color13, color14, color15, color16, color17, color18, color19, ((long) typedArrayObtainStyledAttributes.getColor(37, 0)) << 32, color20, color21, color22, color23, 0L, color24, ((long) typedArrayObtainStyledAttributes.getColor(31, 0)) << 32, ((long) typedArrayObtainStyledAttributes.getColor(32, 0)) << 32, ((long) typedArrayObtainStyledAttributes.getColor(33, 0)) << 32, ((long) typedArrayObtainStyledAttributes.getColor(34, 0)) << 32, ((long) typedArrayObtainStyledAttributes.getColor(35, 0)) << 32, color25, ((long) typedArrayObtainStyledAttributes.getColor(23, 0)) << 32, ((long) typedArrayObtainStyledAttributes.getColor(24, 0)) << 32, ((long) typedArrayObtainStyledAttributes.getColor(7, 0)) << 32, ((long) typedArrayObtainStyledAttributes.getColor(8, 0)) << 32, ((long) typedArrayObtainStyledAttributes.getColor(27, 0)) << 32, ((long) typedArrayObtainStyledAttributes.getColor(28, 0)) << 32, ((long) typedArrayObtainStyledAttributes.getColor(11, 0)) << 32, ((long) typedArrayObtainStyledAttributes.getColor(12, 0)) << 32, ((long) typedArrayObtainStyledAttributes.getColor(41, 0)) << 32, ((long) typedArrayObtainStyledAttributes.getColor(42, 0)) << 32, ((long) typedArrayObtainStyledAttributes.getColor(17, 0)) << 32, ((long) typedArrayObtainStyledAttributes.getColor(18, 0)) << 32, 331350016, 0);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static final cn2 Y(Context context) throws Throwable {
        if (Build.VERSION.SDK_INT < 34) {
            oph ophVarZ = Z(context);
            long j = ophVarZ.y;
            long j2 = ophVarZ.v;
            long j3 = ophVarZ.w;
            long j4 = ophVarZ.B;
            long j5 = ophVarZ.x;
            long j6 = ophVarZ.F;
            long j7 = ophVarZ.C;
            long j8 = ophVarZ.D;
            long j9 = ophVarZ.I;
            long j10 = ophVarZ.M;
            long j11 = ophVarZ.J;
            long j12 = ophVarZ.K;
            long j13 = ophVarZ.P;
            long j14 = ophVarZ.b;
            long j15 = ophVarZ.r;
            long j16 = ophVarZ.g;
            return dn2.f(j, j2, j3, j4, j5, j6, j7, j8, j9, j10, j11, j12, j13, j14, j15, j14, j15, j16, ophVarZ.l, j, ophVarZ.o, ophVarZ.d, ophVarZ.k, ophVarZ.i, ophVarZ.u, j14, ophVarZ.e, ophVarZ.f, j16, ophVarZ.c, ophVarZ.a, ophVarZ.h, j3, j5, j4, ophVarZ.z, j8, ophVarZ.E, j9, ophVarZ.G, j12, ophVarZ.L, j13, ophVarZ.N, 62914560, 0);
        }
        Resources.Theme theme = context.getTheme();
        if (theme == null) {
            theme = context.getResources().newTheme();
        }
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(R.style.mc3_light_scheme, lpc.b);
        try {
            long color = ((long) typedArrayObtainStyledAttributes.getColor(21, 0)) << 32;
            long color2 = ((long) typedArrayObtainStyledAttributes.getColor(5, 0)) << 32;
            long color3 = ((long) typedArrayObtainStyledAttributes.getColor(22, 0)) << 32;
            long color4 = ((long) typedArrayObtainStyledAttributes.getColor(6, 0)) << 32;
            long color5 = ((long) typedArrayObtainStyledAttributes.getColor(2, 0)) << 32;
            long color6 = ((long) typedArrayObtainStyledAttributes.getColor(25, 0)) << 32;
            long color7 = ((long) typedArrayObtainStyledAttributes.getColor(9, 0)) << 32;
            long color8 = ((long) typedArrayObtainStyledAttributes.getColor(26, 0)) << 32;
            long color9 = ((long) typedArrayObtainStyledAttributes.getColor(10, 0)) << 32;
            long color10 = ((long) typedArrayObtainStyledAttributes.getColor(39, 0)) << 32;
            long color11 = ((long) typedArrayObtainStyledAttributes.getColor(15, 0)) << 32;
            long color12 = ((long) typedArrayObtainStyledAttributes.getColor(40, 0)) << 32;
            long color13 = ((long) typedArrayObtainStyledAttributes.getColor(16, 0)) << 32;
            long color14 = ((long) typedArrayObtainStyledAttributes.getColor(0, 0)) << 32;
            long color15 = ((long) typedArrayObtainStyledAttributes.getColor(4, 0)) << 32;
            long color16 = ((long) typedArrayObtainStyledAttributes.getColor(29, 0)) << 32;
            long color17 = ((long) typedArrayObtainStyledAttributes.getColor(13, 0)) << 32;
            long color18 = ((long) typedArrayObtainStyledAttributes.getColor(38, 0)) << 32;
            long color19 = ((long) typedArrayObtainStyledAttributes.getColor(14, 0)) << 32;
            long color20 = ((long) typedArrayObtainStyledAttributes.getColor(3, 0)) << 32;
            long color21 = ((long) typedArrayObtainStyledAttributes.getColor(1, 0)) << 32;
            long color22 = ((long) typedArrayObtainStyledAttributes.getColor(19, 0)) << 32;
            long color23 = ((long) typedArrayObtainStyledAttributes.getColor(20, 0)) << 32;
            long color24 = ((long) typedArrayObtainStyledAttributes.getColor(30, 0)) << 32;
            long color25 = ((long) typedArrayObtainStyledAttributes.getColor(36, 0)) << 32;
            return dn2.f(color, color2, color3, color4, color5, color6, color7, color8, color9, color10, color11, color12, color13, color14, color15, color16, color17, color18, color19, ((long) typedArrayObtainStyledAttributes.getColor(37, 0)) << 32, color20, color21, color22, color23, 0L, color24, ((long) typedArrayObtainStyledAttributes.getColor(31, 0)) << 32, ((long) typedArrayObtainStyledAttributes.getColor(32, 0)) << 32, ((long) typedArrayObtainStyledAttributes.getColor(33, 0)) << 32, ((long) typedArrayObtainStyledAttributes.getColor(34, 0)) << 32, ((long) typedArrayObtainStyledAttributes.getColor(35, 0)) << 32, color25, ((long) typedArrayObtainStyledAttributes.getColor(23, 0)) << 32, ((long) typedArrayObtainStyledAttributes.getColor(24, 0)) << 32, ((long) typedArrayObtainStyledAttributes.getColor(7, 0)) << 32, ((long) typedArrayObtainStyledAttributes.getColor(8, 0)) << 32, ((long) typedArrayObtainStyledAttributes.getColor(27, 0)) << 32, ((long) typedArrayObtainStyledAttributes.getColor(28, 0)) << 32, ((long) typedArrayObtainStyledAttributes.getColor(11, 0)) << 32, ((long) typedArrayObtainStyledAttributes.getColor(12, 0)) << 32, ((long) typedArrayObtainStyledAttributes.getColor(41, 0)) << 32, ((long) typedArrayObtainStyledAttributes.getColor(42, 0)) << 32, ((long) typedArrayObtainStyledAttributes.getColor(17, 0)) << 32, ((long) typedArrayObtainStyledAttributes.getColor(18, 0)) << 32, 331350016, 0);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static final oph Z(Context context) throws Throwable {
        TypedArray typedArray;
        Resources.Theme theme = context.getTheme();
        if (theme == null) {
            theme = context.getResources().newTheme();
        }
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(R.style.mc3_palette, lpc.a);
        try {
            long color = ((long) typedArrayObtainStyledAttributes.getColor(28, 0)) << 32;
            typedArrayObtainStyledAttributes.getColor(38, 0);
            typedArrayObtainStyledAttributes.getColor(37, 0);
            long color2 = ((long) typedArrayObtainStyledAttributes.getColor(36, 0)) << 32;
            long color3 = ((long) typedArrayObtainStyledAttributes.getColor(35, 0)) << 32;
            typedArrayObtainStyledAttributes.getColor(34, 0);
            typedArrayObtainStyledAttributes.getColor(33, 0);
            typedArrayObtainStyledAttributes.getColor(32, 0);
            long color4 = ((long) typedArrayObtainStyledAttributes.getColor(31, 0)) << 32;
            long color5 = ((long) typedArrayObtainStyledAttributes.getColor(30, 0)) << 32;
            long color6 = ((long) typedArrayObtainStyledAttributes.getColor(29, 0)) << 32;
            long color7 = ((long) typedArrayObtainStyledAttributes.getColor(27, 0)) << 32;
            typedArrayObtainStyledAttributes.getColor(26, 0);
            long color8 = ((long) typedArrayObtainStyledAttributes.getColor(41, 0)) << 32;
            typedArrayObtainStyledAttributes.getColor(51, 0);
            typedArrayObtainStyledAttributes.getColor(50, 0);
            long color9 = ((long) typedArrayObtainStyledAttributes.getColor(49, 0)) << 32;
            long color10 = ((long) typedArrayObtainStyledAttributes.getColor(48, 0)) << 32;
            typedArrayObtainStyledAttributes.getColor(47, 0);
            typedArrayObtainStyledAttributes.getColor(46, 0);
            typedArrayObtainStyledAttributes.getColor(45, 0);
            long color11 = ((long) typedArrayObtainStyledAttributes.getColor(44, 0)) << 32;
            long color12 = ((long) typedArrayObtainStyledAttributes.getColor(43, 0)) << 32;
            long color13 = ((long) typedArrayObtainStyledAttributes.getColor(42, 0)) << 32;
            long color14 = ((long) typedArrayObtainStyledAttributes.getColor(40, 0)) << 32;
            typedArrayObtainStyledAttributes.getColor(39, 0);
            long color15 = ((long) typedArrayObtainStyledAttributes.getColor(54, 0)) << 32;
            typedArrayObtainStyledAttributes.getColor(64, 0);
            typedArrayObtainStyledAttributes.getColor(63, 0);
            long color16 = ((long) typedArrayObtainStyledAttributes.getColor(62, 0)) << 32;
            long color17 = ((long) typedArrayObtainStyledAttributes.getColor(61, 0)) << 32;
            typedArrayObtainStyledAttributes.getColor(60, 0);
            typedArrayObtainStyledAttributes.getColor(59, 0);
            typedArrayObtainStyledAttributes.getColor(58, 0);
            long color18 = ((long) typedArrayObtainStyledAttributes.getColor(57, 0)) << 32;
            long color19 = ((long) typedArrayObtainStyledAttributes.getColor(56, 0)) << 32;
            long color20 = ((long) typedArrayObtainStyledAttributes.getColor(55, 0)) << 32;
            long color21 = ((long) typedArrayObtainStyledAttributes.getColor(53, 0)) << 32;
            typedArrayObtainStyledAttributes.getColor(52, 0);
            typedArrayObtainStyledAttributes.getColor(2, 0);
            typedArrayObtainStyledAttributes.getColor(12, 0);
            A0(98.0f, ((long) typedArrayObtainStyledAttributes.getColor(5, 0)) << 32);
            A0(96.0f, ((long) typedArrayObtainStyledAttributes.getColor(5, 0)) << 32);
            typedArrayObtainStyledAttributes.getColor(11, 0);
            A0(94.0f, ((long) typedArrayObtainStyledAttributes.getColor(5, 0)) << 32);
            A0(92.0f, ((long) typedArrayObtainStyledAttributes.getColor(5, 0)) << 32);
            typedArrayObtainStyledAttributes.getColor(10, 0);
            A0(87.0f, ((long) typedArrayObtainStyledAttributes.getColor(5, 0)) << 32);
            typedArrayObtainStyledAttributes.getColor(9, 0);
            typedArrayObtainStyledAttributes.getColor(8, 0);
            typedArrayObtainStyledAttributes.getColor(7, 0);
            typedArrayObtainStyledAttributes.getColor(6, 0);
            typedArrayObtainStyledAttributes.getColor(5, 0);
            typedArrayObtainStyledAttributes.getColor(4, 0);
            A0(24.0f, ((long) typedArrayObtainStyledAttributes.getColor(5, 0)) << 32);
            A0(22.0f, ((long) typedArrayObtainStyledAttributes.getColor(5, 0)) << 32);
            typedArrayObtainStyledAttributes.getColor(3, 0);
            A0(17.0f, ((long) typedArrayObtainStyledAttributes.getColor(5, 0)) << 32);
            A0(12.0f, ((long) typedArrayObtainStyledAttributes.getColor(5, 0)) << 32);
            typedArrayObtainStyledAttributes.getColor(1, 0);
            A0(6.0f, ((long) typedArrayObtainStyledAttributes.getColor(5, 0)) << 32);
            A0(4.0f, ((long) typedArrayObtainStyledAttributes.getColor(5, 0)) << 32);
            typedArrayObtainStyledAttributes.getColor(0, 0);
            long color22 = ((long) typedArrayObtainStyledAttributes.getColor(15, 0)) << 32;
            typedArrayObtainStyledAttributes.getColor(25, 0);
            long jA0 = A0(98.0f, ((long) typedArrayObtainStyledAttributes.getColor(18, 0)) << 32);
            long jA1 = A0(96.0f, ((long) typedArrayObtainStyledAttributes.getColor(18, 0)) << 32);
            long color23 = ((long) typedArrayObtainStyledAttributes.getColor(24, 0)) << 32;
            long jA2 = A0(94.0f, ((long) typedArrayObtainStyledAttributes.getColor(18, 0)) << 32);
            long jA3 = A0(92.0f, ((long) typedArrayObtainStyledAttributes.getColor(18, 0)) << 32);
            long color24 = ((long) typedArrayObtainStyledAttributes.getColor(23, 0)) << 32;
            long jA4 = A0(87.0f, ((long) typedArrayObtainStyledAttributes.getColor(18, 0)) << 32);
            long color25 = ((long) typedArrayObtainStyledAttributes.getColor(22, 0)) << 32;
            typedArrayObtainStyledAttributes.getColor(21, 0);
            long color26 = ((long) typedArrayObtainStyledAttributes.getColor(20, 0)) << 32;
            long color27 = ((long) typedArrayObtainStyledAttributes.getColor(19, 0)) << 32;
            typedArrayObtainStyledAttributes.getColor(18, 0);
            long color28 = ((long) typedArrayObtainStyledAttributes.getColor(17, 0)) << 32;
            typedArray = typedArrayObtainStyledAttributes;
            try {
                long jA5 = A0(24.0f, ((long) typedArrayObtainStyledAttributes.getColor(18, 0)) << 32);
                try {
                    long jA6 = A0(22.0f, ((long) typedArray.getColor(18, 0)) << 32);
                    long color29 = ((long) typedArray.getColor(16, 0)) << 32;
                    long jA7 = A0(17.0f, ((long) typedArray.getColor(18, 0)) << 32);
                    long jA8 = A0(12.0f, ((long) typedArray.getColor(18, 0)) << 32);
                    long color30 = ((long) typedArray.getColor(14, 0)) << 32;
                    long jA9 = A0(6.0f, ((long) typedArray.getColor(18, 0)) << 32);
                    long jA10 = A0(4.0f, ((long) typedArray.getColor(18, 0)) << 32);
                    long color31 = ((long) typedArray.getColor(13, 0)) << 32;
                    typedArray = typedArray;
                    oph ophVar = new oph(color22, jA0, jA1, color23, jA2, jA3, color24, jA4, color25, color26, color27, color28, jA5, jA6, color29, jA7, jA8, color30, jA9, jA10, color31, color, color2, color3, color4, color5, color6, color7, color8, color9, color10, color11, color12, color13, color14, color15, color16, color17, color18, color19, color20, color21);
                    typedArray.recycle();
                    return ophVar;
                } catch (Throwable th) {
                    th = th;
                    typedArray = typedArray;
                    typedArray.recycle();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            typedArray = typedArrayObtainStyledAttributes;
        }
    }

    public static final void a(hf0 hf0Var, boolean z, gt5 gt5Var, uu5 uu5Var, int i) {
        float f2;
        long j;
        uu5Var.k0(-1383088715);
        int i2 = i | (uu5Var.g(hf0Var) ? 4 : 2) | (uu5Var.h(z) ? 32 : 16) | (uu5Var.i(gt5Var) ? 256 : 128);
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            z3g z3gVar = new z3g(8.0f, 8.0f, 8.0f, 8.0f);
            String str = hf0Var.a;
            sr9 sr9VarG = dtk.g(d26.f(1.7777778f, ttf.f(pr9.q, 1.0f), false), z3gVar);
            if (z) {
                uu5Var.i0(-2003345604);
                j = ((pl8) uu5Var.k(sl8.a)).a.a;
                uu5Var.r(false);
                f2 = 3.0f;
            } else {
                uu5Var.i0(-2003344349);
                long j2 = ((pl8) uu5Var.k(sl8.a)).a.B;
                uu5Var.r(false);
                f2 = 1.0f;
                j = j2;
            }
            sr9 sr9VarD = ual.d(sr9VarG, f2, j, z3gVar);
            hgd hgdVar = new hgd(3);
            boolean z2 = ((i2 & 896) == 256) | ((i2 & 14) == 4);
            Object objT = uu5Var.T();
            if (z2 || objT == a13.a) {
                objT = new m12(gt5Var, hf0Var, (byte) 9);
                uu5Var.t0(objT);
            }
            qgl.a(str, null, u6e.i0(sr9VarD, z, false, hgdVar, (et5) objT, 10), s73.a, uu5Var, 1572912, 1976);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new kd0((Object) hf0Var, z, (Object) gt5Var, i, (byte) 3);
        }
    }

    public static final void a0(eq7 eq7Var) {
        m4h m4hVar = eq7Var.e;
        if (m4hVar != null) {
            eq7Var.v.j(c4h.a((c4h) eq7Var.d.t, null, 0L, 3));
            i4h i4hVar = m4hVar.a;
            AtomicReference atomicReference = i4hVar.b;
            while (!atomicReference.compareAndSet(m4hVar, null)) {
                if (atomicReference.get() != m4hVar) {
                }
            }
            i4hVar.a.d();
        }
        eq7Var.e = null;
    }

    public static final void b(rd3 rd3Var, String str, gt5 gt5Var, et5 et5Var, uu5 uu5Var, int i) {
        uu5Var.k0(1277679708);
        int i2 = i | (uu5Var.g(rd3Var) ? 4 : 2) | (uu5Var.g(str) ? 32 : 16) | (uu5Var.i(gt5Var) ? 256 : 128) | (uu5Var.i(et5Var) ? 2048 : 1024);
        if (!uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            uu5Var.b0();
        } else if (rd3Var.h) {
            uu5Var.i0(-510442088);
            c(lyb.m, uu5Var, 6);
            uu5Var.r(false);
        } else if (rd3Var.i) {
            uu5Var.i0(-510439082);
            t(et5Var, uu5Var, (i2 >> 6) & 112);
            uu5Var.r(false);
        } else if (((k0) rd3Var.g).isEmpty()) {
            uu5Var.i0(-510435876);
            c(lyb.n, uu5Var, 6);
            uu5Var.r(false);
        } else {
            uu5Var.i0(1356571767);
            v56 v56Var = new v56(2);
            ee0 ee0Var = new ee0(8.0f, true, new ds());
            ee0 ee0Var2 = new ee0(8.0f, true, new ds());
            s1b s1bVarM = leg.M(0.0f, 0.0f, 0.0f, 24.0f, 7);
            boolean z = ((i2 & 14) == 4) | ((i2 & 112) == 32) | ((i2 & 896) == 256);
            Object objT = uu5Var.T();
            if (z || objT == a13.a) {
                objT = new f5((byte) 23, gt5Var, (Object) rd3Var, (Object) str);
                uu5Var.t0(objT);
            }
            jn4.n(v56Var, null, null, s1bVarM, ee0Var2, ee0Var, null, false, null, null, (gt5) objT, uu5Var, 1769472, 1942);
            uu5Var.r(false);
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new aj((byte) 19, i, (Object) rd3Var, (Object) str, (Object) gt5Var, (Object) et5Var);
        }
    }

    public static final void b0(float f2, int i, hod hodVar) {
        float f3;
        int i2;
        hod hodVar2;
        int iG0 = g0(hodVar.a);
        float fV = k2g.V(f2, 0, 6);
        byte b2 = 4;
        hod.b(hodVar, 50.0f, 50.0f, 48.0f, iG0, 0.0f, hodVar.h(50.0f, 48.0f, 48.0f, b3.d(f2, 0.12f, 0.45f, 2, 4), iG0), 16);
        hodVar.r();
        hodVar.s((0.016f * fV) + 1.0f, (fV * 0.026f) + 1.0f, 50.0f, 106.0f);
        hodVar.n(k2g.U(f2, 0.25f, 1) * 1.5f, 50.0f, 106.0f);
        O(hodVar, -7432020, 30.0f, 8.0f, 0.84f, -9208429, -13749694, 1.4f, new a12(b2), 128);
        hodVar.r();
        float f4 = f2 % 6.0f;
        hodVar.n((k2g.z(k2g.M(f4, 4.6f, 0.45f)) + k2g.z(k2g.M(f4, 1.9f, 0.4f)) + k2g.z(k2g.M(f4, 1.4f, 0.4f))) * (-14.0f), 64.0f, 27.0f);
        O(hodVar, -7432020, 64.0f, 10.0f, 0.84f, -9208429, -13749694, 1.4f, new a12((byte) 10), 128);
        hodVar.m();
        O(hodVar, -7432020, 34.0f, 30.0f, 0.9f, -9208429, -13749694, 1.5f, new a12((byte) 11), 128);
        hod.x(hodVar, -13749694, 1.1f, 0.55f, null, new a12((byte) 12), 8);
        O(hodVar, -922660, 40.0f, 64.0f, 0.92f, -2502466, -13749694, 1.3f, new a12((byte) 13), 128);
        hod.g(hodVar, -10590855, 0.0f, null, new a12((byte) 14), 6);
        F0(hodVar, 38.0f, 13.5f, 4.4f, i, f2, -13749694, false);
        hod.i(hodVar, -12894386, -13749694, 0.8f, null, new a12((byte) 15), 24);
        byte b3 = 3;
        hod.x(hodVar, -13749694, 0.8f, 0.85f, null, new gf(k2g.V(f2, 3, 4) * 0.8f, (byte) 26), 8);
        byte b4 = 5;
        if (i == 0 || i == 1 || i == 2 || i == 6) {
            f3 = f2;
            i2 = i;
            hod.i(hodVar, -12966863, -13749694, 1.0f, null, new gf(i == 1 ? b3.d(f3, 0.08f, 1.2f, 4, 4) : 1.0f, (byte) 27), 24);
            hod.g(hodVar, -922660, 0.0f, null, new a12((byte) 16), 6);
            hod.x(hodVar, -12966863, 0.5f, 0.8f, null, new a12(b4), 8);
        } else {
            u6e.d0(50.0f, 46.0f, 5.0f, f2, i, -12966863, hodVar);
            f3 = f2;
            i2 = i;
        }
        if (i2 == 1 || i2 == 9) {
            u6e.A(45.0f, 22.0f, 3.0f, f3, i2, hodVar);
            hodVar2 = hodVar;
        } else {
            hodVar2 = hodVar;
        }
        hodVar2.r();
        hodVar2.n((k2g.V(f3, 2, 4) * 7.0f) - 24.0f, 51.0f, 22.0f);
        hod.g(hodVar2, -9649318, 0.0f, null, new a12((byte) 6), 6);
        hod.g(hodVar, -11624888, 0.0f, null, new a12((byte) 7), 6);
        hod.x(hodVar, dbg.d0(-11624888), 1.1f, 0.0f, null, new a12((byte) 8), 12);
        hodVar.m();
        u6e.c0(hodVar, 40.0f, 24.0f, i2, f3);
        hodVar.m();
        float[] fArr = {15.0f, 72.0f, 0.0f, 86.0f, 60.0f, 0.33f, 64.0f, 93.0f, 0.66f};
        float[] fArr2 = new float[6];
        for (int i3 = 0; i3 < 3; i3++) {
            int i4 = i3 << 1;
            int i5 = i3 * 3;
            int i6 = i5 + 2;
            fArr2[i4] = b3.c(f3, fArr[i6], 1.5f, fArr[i5], 1);
            fArr2[i4 + 1] = fArr[i5 + 1] - (Math.abs(k2g.U(f3, fArr[i6], 2)) * 5.0f);
        }
        hod.g(hodVar, -15264740, 0.0f, null, new y02(fArr2, b3), 6);
        hod.g(hodVar, -1, 0.0f, null, new y02(fArr2, b2), 6);
        hod.g(hodVar, -14412257, 0.0f, null, new y02(fArr2, (byte) 5), 6);
        int iF0 = dbg.f0(0.45f, iG0, -1);
        for (int i7 = 0; i7 < 2; i7++) {
            hod.g(hodVar, iF0, 0.3f + (((k2g.U(f3, i7 * 0.5f, 2) * 0.5f) + 0.5f) * 0.65f), null, new r30(i7, f3, b3), 4);
        }
    }

    public static final void c(cz2 cz2Var, uu5 uu5Var, int i) {
        uu5Var.k0(-1683507112);
        if (uu5Var.Y(i & 1, (i & 3) != 2)) {
            sr9 sr9VarD = ttf.d(pr9.q, 1.0f);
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
            fk2.t(6, cz2Var, uu5Var, true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new gm(cz2Var, i, (byte) 8);
        }
    }

    public static final List c0(f14 f14Var, String str) {
        f14Var.getClass();
        str.getClass();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayListA1 = ql2.A1(f14Var.a(str));
        while (!arrayListA1.isEmpty()) {
            String str2 = (String) vl2.A0(arrayListA1);
            linkedHashSet.add(str2);
            arrayListA1.addAll(f14Var.a(str2));
        }
        return ql2.y1(linkedHashSet);
    }

    public static final void d(int i, uu5 uu5Var, sr9 sr9Var, String str) {
        String str2;
        sr9 sr9Var2;
        uu5 uu5Var2 = uu5Var;
        str.getClass();
        uu5Var2.k0(184515276);
        int i2 = i | (uu5Var2.g(str) ? 4 : 2) | 48;
        if (uu5Var2.Y(i2 & 1, (i2 & 19) != 18)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarH = b3.h(12.0f, 12.0f, 12.0f, 12.0f, ttf.f(pr9Var, 1.0f));
            zk4 zk4Var = sl8.a;
            sr9 sr9VarG0 = leg.G0(v76.w(sr9VarH, ((pl8) uu5Var2.k(zk4Var)).a.y, qt.e), 12.0f, 10.0f);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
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
            jw6 jw6VarB = gq4.b;
            if (jw6VarB == null) {
                iw6 iw6Var = new iw6("Filled.ErrorOutline", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                h1g h1gVar = new h1g(-72057594037927936L);
                q6b q6bVar = new q6b();
                q6bVar.j(11.0f, 15.0f);
                q6bVar.g(2.0f);
                q6bVar.o(2.0f);
                q6bVar.g(-2.0f);
                q6bVar.c();
                cg5.B(q6bVar, 11.0f, 7.0f, 2.0f, 6.0f);
                q6bVar.g(-2.0f);
                q6bVar.c();
                q6bVar.j(11.99f, 2.0f);
                q6bVar.d(6.47f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
                q6bVar.m(4.47f, 10.0f, 9.99f, 10.0f);
                q6bVar.d(17.52f, 22.0f, 22.0f, 17.52f, 22.0f, 12.0f);
                q6bVar.l(17.52f, 2.0f, 11.99f, 2.0f);
                q6bVar.c();
                q6bVar.j(12.0f, 20.0f);
                q6bVar.e(-4.42f, 0.0f, -8.0f, -3.58f, -8.0f, -8.0f);
                q6bVar.m(3.58f, -8.0f, 8.0f, -8.0f);
                q6bVar.m(8.0f, 3.58f, 8.0f, 8.0f);
                q6bVar.m(-3.58f, 8.0f, -8.0f, 8.0f);
                q6bVar.c();
                iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
                jw6VarB = iw6Var.b();
                gq4.b = jw6VarB;
            }
            rs6.a(jw6VarB, null, ttf.p(pr9Var, 18.0f), ((pl8) uu5Var2.k(zk4Var)).a.z, uu5Var2, 48, 0);
            ayc.k(uu5Var2, ttf.t(pr9Var, 8.0f));
            str2 = str;
            r4h.b(str2, null, ((pl8) uu5Var2.k(zk4Var)).a.z, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.l, uu5Var, i2 & 14, 0, 131066);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
            sr9Var2 = pr9Var;
        } else {
            str2 = str;
            uu5Var2.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new md(str2, sr9Var2, i, (byte) 3);
        }
    }

    public static final jw6 d0() {
        jw6 jw6Var = b;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Outlined.CheckCircle", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVarI = tb2.i(12.0f, 2.0f);
        q6bVarI.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        q6bVarI.m(4.48f, 10.0f, 10.0f, 10.0f);
        q6bVarI.m(10.0f, -4.48f, 10.0f, -10.0f);
        q6bVarI.l(17.52f, 2.0f, 12.0f, 2.0f);
        q6bVarI.c();
        q6bVarI.j(12.0f, 20.0f);
        q6bVarI.e(-4.41f, 0.0f, -8.0f, -3.59f, -8.0f, -8.0f);
        q6bVarI.m(3.59f, -8.0f, 8.0f, -8.0f);
        q6bVarI.m(8.0f, 3.59f, 8.0f, 8.0f);
        q6bVarI.m(-3.59f, 8.0f, -8.0f, 8.0f);
        lra.y(q6bVarI, 16.59f, 7.58f, 10.0f, 14.17f);
        q6bVarI.i(-2.59f, -2.58f);
        q6bVarI.h(6.0f, 13.0f);
        tb2.B(q6bVarI, 4.0f, 4.0f, 8.0f, -8.0f);
        iw6.a(iw6Var, q6bVarI.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        b = jw6VarB;
        return jw6VarB;
    }

    public static final void e(final rke rkeVar, final fz1 fz1Var, gt5 gt5Var, uu5 uu5Var, int i) {
        uu5 uu5Var2 = uu5Var;
        nz1 nz1Var = rkeVar.b;
        bz1 bz1Var = rkeVar.a;
        gt5Var.getClass();
        uu5Var2.k0(520680444);
        int i2 = i | (uu5Var2.g(rkeVar) ? 4 : 2) | (uu5Var2.g(fz1Var) ? 32 : 16) | (uu5Var2.i(gt5Var) ? 256 : 128);
        byte b2 = 0;
        if (uu5Var2.Y(i2 & 1, (i2 & 147) != 146)) {
            final d17 d17VarW = dq4.w(nz1Var);
            final long jV = ch2.v(nz1Var, fz1Var, uu5Var2);
            ir5 ir5VarE = tz1.e(bz1Var);
            bz1 bz1Var2 = bz1.v;
            int i3 = i2 & 14;
            final j27 j27VarS = ch2.s(rkeVar, ch2.a, 936, bz1Var != bz1Var2 ? 3 : 2, false, uu5Var2, i3 | 448, 48);
            k3b k3bVar = bz1Var == bz1Var2 ? new k3b(Integer.valueOf(ModuleDescriptor.MODULE_VERSION), 324) : new k3b(252, 378);
            final int iIntValue = ((Number) k3bVar.q).intValue();
            final int iIntValue2 = ((Number) k3bVar.t).intValue();
            sr9 sr9VarW = v76.w(ttf.d(pr9.q, 1.0f), jV, qt.e);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarW);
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
            int size = ((List) j27VarS.t).size() - 1;
            boolean zI = ((i2 & 896) == 256) | uu5Var2.i(j27VarS);
            Object objT = uu5Var2.T();
            if (zI || objT == a13.a) {
                objT = new xa2(gt5Var, j27VarS, b2);
                uu5Var2.t0(objT);
            }
            tz1.d(ir5VarE, size, jq.u, (gt5) objT, ul8.N(-821555953, new wt5() { // from class: ya2
                @Override // defpackage.wt5
                public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
                    int iIntValue3 = ((Integer) obj).intValue();
                    ((Integer) obj2).getClass();
                    uu5 uu5Var3 = (uu5) obj3;
                    int iIntValue4 = ((Integer) obj4).intValue();
                    if ((iIntValue4 & 6) == 0) {
                        iIntValue4 |= uu5Var3.e(iIntValue3) ? 4 : 2;
                    }
                    if (uu5Var3.Y(iIntValue4 & 1, (iIntValue4 & 131) != 130)) {
                        rt6 rt6Var = fz1Var.b;
                        if (rt6Var == null) {
                            uu5Var3.i0(2045255082);
                        } else {
                            uu5Var3.i0(2045255083);
                            ch2.a(rt6Var, iIntValue3 + 120, jV, 0.15f, uu5Var3, 3072, 0);
                        }
                        uu5Var3.r(false);
                    } else {
                        uu5Var3.b0();
                    }
                    return woi.a;
                }
            }, uu5Var2), ul8.N(754885259, new vt5() { // from class: za2
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r10v6 */
                /* JADX WARN: Type inference failed for: r16v0 */
                /* JADX WARN: Type inference failed for: r16v1 */
                /* JADX WARN: Type inference failed for: r16v2 */
                /* JADX WARN: Type inference failed for: r4v12 */
                /* JADX WARN: Type inference failed for: r4v13 */
                /* JADX WARN: Type inference failed for: r4v15 */
                @Override // defpackage.vt5
                public final Object g(Object obj, Object obj2, Object obj3) {
                    int i4;
                    int i5;
                    uu5 uu5Var3;
                    float f2;
                    boolean z;
                    fz1 fz1Var2 = fz1Var;
                    rt6 rt6Var = fz1Var2.a;
                    int iIntValue3 = ((Integer) obj).intValue();
                    uu5 uu5Var4 = (uu5) obj2;
                    int iIntValue4 = ((Integer) obj3).intValue();
                    if ((iIntValue4 & 6) == 0) {
                        iIntValue4 |= uu5Var4.e(iIntValue3) ? 4 : 2;
                    }
                    if (uu5Var4.Y(iIntValue4 & 1, (iIntValue4 & 19) != 18)) {
                        j27 j27Var = j27VarS;
                        hf5 hf5VarS = j27Var.s(iIntValue3);
                        lie lieVarQ = j27Var.Q(iIntValue3);
                        int i6 = iIntValue;
                        int iA = hf5VarS.a(i6);
                        int i7 = (iIntValue2 * iA) / i6;
                        ?? r16 = rt6Var != null;
                        pr9 pr9Var = pr9.q;
                        sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
                        bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var4, 0);
                        int iHashCode2 = Long.hashCode(uu5Var4.U);
                        scb scbVarM2 = uu5Var4.m();
                        sr9 sr9VarF1 = v7h.f0(uu5Var4, sr9VarF);
                        u03.d.getClass();
                        uu5Var4.m0();
                        boolean z2 = uu5Var4.T;
                        za7 za7Var = ci7.l0;
                        if (z2) {
                            uu5Var4.l(za7Var);
                        } else {
                            uu5Var4.w0();
                        }
                        e00 e00Var = akd.y;
                        tl8.P(e00Var, uu5Var4, bo2VarA);
                        e00 e00Var2 = akd.x;
                        tl8.P(e00Var2, uu5Var4, scbVarM2);
                        Integer numValueOf = Integer.valueOf(iHashCode2);
                        e00 e00Var3 = akd.z;
                        tl8.P(e00Var3, uu5Var4, numValueOf);
                        tl8.K(uu5Var4);
                        e00 e00Var4 = akd.w;
                        tl8.P(e00Var4, uu5Var4, sr9VarF1);
                        sr9 sr9VarF2 = ttf.f(pr9Var, 1.0f);
                        xhd xhdVarA = uhd.a(new ee0(48.0f, true, new ds()), xe8.D, uu5Var4, 6);
                        int iHashCode3 = Long.hashCode(uu5Var4.U);
                        scb scbVarM3 = uu5Var4.m();
                        sr9 sr9VarF3 = v7h.f0(uu5Var4, sr9VarF2);
                        uu5Var4.m0();
                        if (uu5Var4.T) {
                            uu5Var4.l(za7Var);
                        } else {
                            uu5Var4.w0();
                        }
                        tl8.P(e00Var, uu5Var4, xhdVarA);
                        tl8.P(e00Var2, uu5Var4, scbVarM3);
                        tb2.x(iHashCode3, uu5Var4, e00Var3, uu5Var4);
                        tl8.P(e00Var4, uu5Var4, sr9VarF3);
                        rke rkeVar2 = rkeVar;
                        if (rt6Var != null) {
                            uu5Var4.i0(-330355825);
                            rt6 rt6Var2 = fz1Var2.a;
                            sr9 sr9VarQ = ttf.q(pr9Var, iA, i7);
                            nz1 nz1Var2 = rkeVar2.b;
                            ded dedVar = ch2.a;
                            i5 = iA;
                            i4 = i7;
                            f2 = 1.0f;
                            ch2.g(rt6Var2, sr9VarQ, 0.0f, 0L, nz1Var2 == nz1.q ? 0.22f : 0.45f, false, uu5Var4, 0, 44);
                            uu5Var3 = uu5Var4;
                            z = false;
                            uu5Var3.r(false);
                        } else {
                            i4 = i7;
                            i5 = iA;
                            uu5Var3 = uu5Var4;
                            f2 = 1.0f;
                            z = false;
                            uu5Var3.i0(-330219363);
                            uu5Var3.r(false);
                        }
                        int i8 = r16 != false ? 888 - i5 : 936;
                        ?? r4 = r16 != false ? i4 : z;
                        boolean z3 = rkeVar2.a == bz1.v ? true : z;
                        xj7 xj7Var = new xj7(f2, true);
                        d17 d17Var = d17VarW;
                        boolean z4 = z;
                        uu5 uu5Var5 = uu5Var3;
                        ch2.d(rkeVar2, d17Var, 5, i8, hf5VarS, false, r4 == true ? 1 : 0, z3, xj7Var, uu5Var5, 0, 32);
                        uu5Var5.r(true);
                        if (lieVarQ != null) {
                            bvc.p(72.0f, 1523305345, uu5Var5, uu5Var5, pr9Var);
                            ch2.i(rkeVar2, d17Var, lieVarQ, hf5VarS, null, false, uu5Var5, 0, 48);
                            uu5Var5.r(z4);
                        } else {
                            uu5Var5.i0(1523428353);
                            uu5Var5.r(z4);
                        }
                        uu5Var5.r(true);
                    } else {
                        uu5Var4.b0();
                    }
                    return woi.a;
                }
            }, uu5Var2), uu5Var, 221568, 0);
            uu5Var2 = uu5Var;
            fke.d(rkeVar, ir5VarE.c, d17VarW.b, fz1Var, uu5Var2, i3 | ((i2 << 6) & 7168), 0);
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ab2(rkeVar, fz1Var, gt5Var, i, (byte) 0);
        }
    }

    public static final jw6 e0() {
        jw6 jw6Var = e;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("AutoMirrored.Filled.Comment", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVarI = tb2.i(21.99f, 4.0f);
        q6bVarI.e(0.0f, -1.1f, -0.89f, -2.0f, -1.99f, -2.0f);
        q6bVarI.h(4.0f, 2.0f);
        q6bVarI.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        q6bVarI.o(12.0f);
        q6bVarI.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        q6bVarI.g(14.0f);
        tb2.B(q6bVarI, 4.0f, 4.0f, -0.01f, -18.0f);
        q6bVarI.j(18.0f, 14.0f);
        q6bVarI.h(6.0f, 14.0f);
        q6bVarI.o(-2.0f);
        q6bVarI.g(12.0f);
        q6bVarI.o(2.0f);
        q6bVarI.c();
        q6bVarI.j(18.0f, 11.0f);
        q6bVarI.h(6.0f, 11.0f);
        tb2.C(q6bVarI, 6.0f, 9.0f, 12.0f, 2.0f);
        q6bVarI.j(18.0f, 8.0f);
        q6bVarI.h(6.0f, 8.0f);
        tb2.C(q6bVarI, 6.0f, 6.0f, 12.0f, 2.0f);
        iw6.a(iw6Var, q6bVarI.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        e = jw6VarB;
        return jw6VarB;
    }

    public static final void f(et5 et5Var, uu5 uu5Var, int i) {
        int i2;
        uu5 uu5Var2;
        uu5Var.k0(861715484);
        if ((i & 6) == 0) {
            i2 = (uu5Var.i(et5Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        byte b2 = 1;
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            z3g z3gVar = new z3g(8.0f, 8.0f, 8.0f, 8.0f);
            long j = ((pl8) uu5Var.k(sl8.a)).a.s;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarG0 = leg.G0(ayc.q(ual.d(v76.w(dtk.g(pr9Var, z3gVar), qf2.g(0L, uu5Var), qt.e), 1.0f, qf2.f(false, uu5Var), z3gVar), false, null, null, et5Var, 15), 10.0f, 8.0f);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var, 48);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarG0);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, xhdVarA);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            uu5Var2 = uu5Var;
            rs6.a(cz1.f0(), ual.d0(R.string.list_filter_clear, uu5Var), ttf.p(pr9Var, 20.0f), j, uu5Var2, 0, 0);
            uu5Var2.r(true);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new fz0(et5Var, i, b2);
        }
    }

    public static final jw6 f0() {
        jw6 jw6Var = g;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Outlined.DonutLarge", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVarI = tb2.i(13.0f, 5.08f);
        q6bVarI.e(3.06f, 0.44f, 5.48f, 2.86f, 5.92f, 5.92f);
        q6bVarI.g(3.03f);
        q6bVarI.e(-0.47f, -4.72f, -4.23f, -8.48f, -8.95f, -8.95f);
        q6bVarI.o(3.03f);
        q6bVarI.c();
        q6bVarI.j(18.92f, 13.0f);
        q6bVarI.e(-0.44f, 3.06f, -2.86f, 5.48f, -5.92f, 5.92f);
        q6bVarI.o(3.03f);
        q6bVarI.e(4.72f, -0.47f, 8.48f, -4.23f, 8.95f, -8.95f);
        q6bVarI.g(-3.03f);
        q6bVarI.c();
        q6bVarI.j(11.0f, 18.92f);
        q6bVarI.e(-3.39f, -0.49f, -6.0f, -3.4f, -6.0f, -6.92f);
        q6bVarI.m(2.61f, -6.43f, 6.0f, -6.92f);
        q6bVarI.n(2.05f);
        q6bVarI.e(-5.05f, 0.5f, -9.0f, 4.76f, -9.0f, 9.95f);
        q6bVarI.e(0.0f, 5.19f, 3.95f, 9.45f, 9.0f, 9.95f);
        q6bVarI.o(-3.03f);
        q6bVarI.c();
        iw6.a(iw6Var, q6bVarI.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        g = jw6VarB;
        return jw6VarB;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void g(final mx6 mx6Var, final String str, final t8g t8gVar, final et5 et5Var, sr9 sr9Var, eo2 eo2Var, mx6 mx6Var2, mx6 mx6Var3, mx6 mx6Var4, Integer num, Integer num2, gt5 gt5Var, float f2, float f3, uu5 uu5Var, final int i, final int i2, final int i3) {
        int i4;
        sr9 sr9Var2;
        int i5;
        mx6 mx6Var5;
        int i6;
        final mx6 mx6Var6;
        mx6 mx6Var7;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        final eo2 eo2Var2;
        final Integer num3;
        final gt5 gt5Var2;
        final float f4;
        final sr9 sr9Var3;
        final mx6 mx6Var8;
        final mx6 mx6Var9;
        final Integer num4;
        final float f5;
        zz zzVar;
        gt5 gt5Var3;
        int i13;
        e4a e4aVar;
        sr9 sr9VarC;
        Object pn2Var;
        float f6;
        Integer num5;
        eo2 eo2Var3;
        boolean z;
        uu5 uu5Var2 = uu5Var;
        mx6Var.getClass();
        t8gVar.getClass();
        et5Var.getClass();
        uu5Var2.k0(-80113370);
        if ((i & 6) == 0) {
            i4 = (uu5Var2.g(mx6Var) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            i4 |= uu5Var2.g(str) ? 32 : 16;
        }
        int i14 = i4 | (uu5Var2.g(t8gVar) ? 256 : 128);
        if ((i & 3072) == 0) {
            i14 |= uu5Var2.i(et5Var) ? 2048 : 1024;
        }
        int i15 = i3 & 16;
        if (i15 != 0) {
            i5 = i14 | 24576;
            sr9Var2 = sr9Var;
        } else {
            sr9Var2 = sr9Var;
            i5 = i14 | (uu5Var2.g(sr9Var2) ? 16384 : 8192);
        }
        int i16 = i3 & 32;
        if (i16 != 0) {
            i5 |= 196608;
        } else if ((i & 196608) == 0) {
            i5 |= uu5Var2.e(eo2Var == null ? -1 : eo2Var.ordinal()) ? 131072 : 65536;
        }
        int i17 = i3 & 64;
        if (i17 != 0) {
            i6 = i5 | 1572864;
            mx6Var5 = mx6Var2;
        } else {
            mx6Var5 = mx6Var2;
            i6 = i5 | (uu5Var2.g(mx6Var5) ? 1048576 : 524288);
        }
        int i18 = i3 & 128;
        if (i18 != 0) {
            i6 |= 12582912;
            mx6Var6 = mx6Var3;
        } else {
            mx6Var6 = mx6Var3;
            if ((i & 12582912) == 0) {
                i6 |= uu5Var2.g(mx6Var6) ? 8388608 : 4194304;
            }
        }
        int i19 = i3 & 256;
        if (i19 != 0) {
            i7 = i6 | 100663296;
            mx6Var7 = mx6Var4;
        } else {
            mx6Var7 = mx6Var4;
            i7 = i6 | (uu5Var2.g(mx6Var7) ? 67108864 : 33554432);
        }
        int i20 = i3 & 512;
        if (i20 != 0) {
            i8 = i7 | 805306368;
        } else {
            i8 = i7 | (uu5Var2.g(num) ? 536870912 : 268435456);
        }
        int i21 = i3 & 1024;
        if (i21 != 0) {
            i9 = i2 | 6;
        } else {
            i9 = i2 | (uu5Var2.g(num2) ? 4 : 2);
        }
        int i22 = i3 & 2048;
        if (i22 != 0) {
            i10 = i9 | 48;
        } else {
            i10 = i9 | (uu5Var2.i(gt5Var) ? 32 : 16);
        }
        int i23 = i10;
        int i24 = i23 | 384;
        int i25 = i3 & 8192;
        if (i25 != 0) {
            i11 = i23 | 3456;
        } else {
            if ((i2 & 3072) == 0) {
                i24 |= uu5Var2.d(f2) ? 2048 : 1024;
            }
            i11 = i24;
        }
        int i26 = i3 & 16384;
        if (i26 != 0) {
            i12 = i11 | 24576;
        } else {
            int i27 = i11;
            if ((i2 & 24576) == 0) {
                i12 = i27 | (uu5Var2.d(f3) ? 16384 : 8192);
            } else {
                i12 = i27;
            }
        }
        if (uu5Var2.Y(i8 & 1, ((i8 & 306783379) == 306783378 && (i12 & 9363) == 9362) ? false : true)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9Var4 = i15 != 0 ? pr9Var : sr9Var2;
            eo2 eo2Var4 = eo2.q;
            eo2 eo2Var5 = i16 != 0 ? eo2Var4 : eo2Var;
            dvf dvfVar = dvf.t;
            mx6 mx6Var10 = i17 != 0 ? dvfVar : mx6Var5;
            if (i18 != 0) {
                mx6Var6 = dvfVar;
            }
            mx6 mx6Var11 = i19 != 0 ? dvfVar : mx6Var7;
            Integer num6 = i20 != 0 ? null : num;
            Integer num7 = i21 != 0 ? null : num2;
            gt5 gt5Var4 = i22 != 0 ? null : gt5Var;
            float f7 = i25 != 0 ? 24.0f : f2;
            float f8 = i26 != 0 ? 120.0f : f3;
            zk4 zk4Var = sl8.a;
            t5h t5hVarA = t5h.a(((pl8) uu5Var2.k(zk4Var)).b.o, 0L, 0L, null, null, 0L, null, 0L, null, null, 0, 16777151);
            Integer num8 = num6;
            long j = ((pl8) uu5Var2.k(zk4Var)).a.q;
            long j2 = ((pl8) uu5Var2.k(zk4Var)).a.s;
            c5h c5hVarS = zsk.S(0, 1, uu5Var2);
            boolean z2 = eo2Var5 == eo2Var4;
            mx6 mx6VarB0 = B0(mx6Var11, z2);
            mx6 mx6VarB1 = B0(mx6Var6, z2);
            int i28 = i12 >> 6;
            mx6 mx6Var12 = mx6Var6;
            l6g l6gVar = x13.e;
            mx6 mx6Var13 = mx6Var11;
            w04 w04Var = (w04) uu5Var2.k(l6gVar);
            eo2 eo2Var6 = eo2Var5;
            int i29 = i8;
            boolean zG = uu5Var2.g(c5hVarS) | uu5Var2.g(t5hVarA) | ((((i28 & 896) ^ 384) > 256 && uu5Var2.d(f8)) || (i28 & 384) == 256) | uu5Var2.g(mx6VarB0) | uu5Var2.g(mx6VarB1) | uu5Var2.g(w04Var);
            Object objT = uu5Var2.T();
            jy1 jy1Var = a13.a;
            if (zG || objT == jy1Var) {
                za zaVar = new za(w04Var.y0(4.0f), (Object) c5hVarS, (Object) t5hVarA, (byte) 5);
                on2 on2Var = new on2(((Number) zaVar.j(mx6VarB0)).floatValue(), w04Var.y0(f8), ((Number) zaVar.j(mx6VarB1)).floatValue());
                uu5Var2.t0(on2Var);
                objT = on2Var;
            }
            on2 on2Var2 = (on2) objT;
            zz zzVarB = b00.b(num7 != null ? 1.0f : 0.0f, ayc.o0(150, 0, null, 6), "columnDim", null, uu5Var, 3072, 20);
            uu5Var2 = uu5Var;
            e4a e4aVarN = tl8.N(num7, uu5Var2);
            gt5 gt5Var5 = gt5Var4;
            e4a e4aVarN2 = tl8.N(gt5Var5, uu5Var2);
            int iB = ((k0) mx6Var).b();
            float fK0 = ((w04) uu5Var2.k(l6gVar)).k0(on2Var2.a + on2Var2.b + on2Var2.c);
            boolean z3 = gt5Var5 != null;
            eh7 eh7Var = (eh7) uu5Var2.k(x13.j);
            if (!z3 || iB == 0) {
                zzVar = zzVarB;
                gt5Var3 = gt5Var5;
                i13 = iB;
                e4aVar = e4aVarN;
                sr9VarC = pr9Var;
            } else {
                zzVar = zzVarB;
                gt5Var3 = gt5Var5;
                i13 = iB;
                e4aVar = e4aVarN;
                sr9VarC = rjg.c(rjg.c(pr9Var, Integer.valueOf(iB), eh7Var, new wn2(iB, eh7Var, e4aVarN2, e4aVarN, (byte) 0)), Integer.valueOf(iB), eh7Var, new wn2(iB, eh7Var, e4aVarN, e4aVarN2, (byte) 1));
            }
            sr9 sr9VarK = ttf.h(ttf.f(sr9Var4, 1.0f), fK0).K(sr9VarC);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarK);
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
            yn1 yn1Var = yn1.a;
            sr9 sr9VarB = yn1Var.b(pr9Var);
            boolean z4 = (i29 & 112) == 32;
            Object objT2 = uu5Var2.T();
            if (z4 || objT2 == jy1Var) {
                objT2 = new u6(str, (byte) 17);
                uu5Var2.t0(objT2);
            }
            sr9 sr9VarA = a8e.a(sr9VarB, (gt5) objT2);
            int i30 = i12;
            sr9 sr9Var5 = sr9Var4;
            zz zzVar2 = zzVar;
            boolean zG2 = ((i29 & 14) == 4) | uu5Var2.g(on2Var2) | ((i30 & 7168) == 2048) | ((i29 & 896) == 256) | uu5Var2.g(c5hVarS) | uu5Var2.g(t5hVarA) | uu5Var2.f(j) | uu5Var2.f(j2) | uu5Var2.g(mx6VarB1) | uu5Var2.g(mx6VarB0) | ((i29 & 1879048192) == 536870912) | ((i29 & 7168) == 2048) | ((458752 & i29) == 131072) | uu5Var2.g(e4aVar) | uu5Var2.g(zzVar2);
            Object objT3 = uu5Var2.T();
            if (zG2 || objT3 == jy1Var) {
                f6 = f7;
                num5 = num8;
                eo2Var3 = eo2Var6;
                pn2Var = new pn2(mx6Var, on2Var2, f6, t8gVar, c5hVarS, t5hVarA, j, j2, mx6VarB1, mx6VarB0, num5, et5Var, eo2Var3, e4aVar, zzVar2);
                uu5Var2 = uu5Var;
                uu5Var2.t0(pn2Var);
            } else {
                pn2Var = objT3;
                f6 = f7;
                num5 = num8;
                eo2Var3 = eo2Var6;
            }
            ayc.k(uu5Var2, bv3.s(sr9VarA, (gt5) pn2Var));
            int i31 = i13;
            if (((k0) mx6Var10).b() == i31) {
                z = true;
                if (1 <= i31 && i31 < 32) {
                    uu5Var2.i0(476969564);
                    sr9 sr9VarB2 = yn1Var.b(pr9Var);
                    int i32 = i30 << 3;
                    mx6 mx6Var14 = mx6Var10;
                    h(mx6Var14, num7, gt5Var3, sr9VarB2, uu5Var2, ((i29 >> 18) & 14) | (i32 & 112) | (i32 & 896));
                    mx6Var10 = mx6Var14;
                    uu5Var2.r(false);
                }
                uu5Var2.r(z);
                mx6Var8 = mx6Var10;
                num4 = num5;
                eo2Var2 = eo2Var3;
                sr9Var3 = sr9Var5;
                num3 = num7;
                mx6Var6 = mx6Var12;
                gt5Var2 = gt5Var3;
                mx6Var9 = mx6Var13;
                f4 = f8;
                f5 = f6;
            } else {
                z = true;
            }
            uu5Var2.i0(477067586);
            uu5Var2.r(false);
            uu5Var2.r(z);
            mx6Var8 = mx6Var10;
            num4 = num5;
            eo2Var2 = eo2Var3;
            sr9Var3 = sr9Var5;
            num3 = num7;
            mx6Var6 = mx6Var12;
            gt5Var2 = gt5Var3;
            mx6Var9 = mx6Var13;
            f4 = f8;
            f5 = f6;
        } else {
            uu5Var2.b0();
            eo2Var2 = eo2Var;
            num3 = num2;
            gt5Var2 = gt5Var;
            f4 = f3;
            sr9Var3 = sr9Var2;
            mx6Var8 = mx6Var5;
            mx6Var9 = mx6Var7;
            num4 = num;
            f5 = f2;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: qn2
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(i | 1);
                    int iK2 = nal.K(i2);
                    yy1.g(mx6Var, str, t8gVar, et5Var, sr9Var3, eo2Var2, mx6Var8, mx6Var6, mx6Var9, num4, num3, gt5Var2, f5, f4, (uu5) obj, iK, iK2, i3);
                    return woi.a;
                }
            };
        }
    }

    public static final int g0(mt0 mt0Var) {
        int i = mt0Var.a;
        if (dbg.e0(i) < 0.12f) {
            return dbg.f0(0.45f, i, -1);
        }
        return (mt0Var.e || dbg.e0(i) <= 0.72f) ? i : dbg.f0(0.35f, i, -14018744);
    }

    public static final void h(mx6 mx6Var, Integer num, gt5 gt5Var, sr9 sr9Var, uu5 uu5Var, int i) {
        Object rn2Var;
        sr9 sr9Var2;
        gt5 gt5Var2 = gt5Var;
        uu5Var.k0(78852045);
        int i2 = 2;
        int i3 = (i & 6) == 0 ? (uu5Var.g(mx6Var) ? 4 : 2) | i : i;
        Integer num2 = num;
        if ((i & 48) == 0) {
            i3 |= uu5Var.g(num2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= uu5Var.i(gt5Var2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= uu5Var.g(sr9Var) ? 2048 : 1024;
        }
        int i4 = i3;
        boolean z = true;
        if (uu5Var.Y(i4 & 1, (i4 & 1171) != 1170)) {
            xhd xhdVarA = uhd.a(jn4.a, xe8.D, uu5Var, 0);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9Var);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, xhdVarA);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            uu5Var.i0(1487967884);
            int i5 = 0;
            for (Object obj : mx6Var) {
                int i6 = i5 + 1;
                if (i5 < 0) {
                    bn1.b0();
                    throw null;
                }
                String str = (String) obj;
                sr9 sr9VarH = wpa.h(ttf.c(new xj7(1.0f, z), 1.0f), gt5Var2 != null ? z : false, i2);
                boolean zG = uu5Var.g(str) | ((i4 & 896) == 256) | uu5Var.e(i5) | ((i4 & 112) == 32);
                Object objT = uu5Var.T();
                if (zG || objT == a13.a) {
                    sr9Var2 = sr9VarH;
                    rn2Var = new rn2(str, gt5Var2, i5, num2, (byte) 0);
                    uu5Var.t0(rn2Var);
                } else {
                    sr9Var2 = sr9VarH;
                    rn2Var = objT;
                }
                tn1.a(0, uu5Var, a8e.b(sr9Var2, false, (gt5) rn2Var));
                num2 = num;
                gt5Var2 = gt5Var;
                i5 = i6;
                i2 = 2;
                z = true;
            }
            uu5Var.r(false);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new lm((Object) mx6Var, (Object) num, (Object) gt5Var, sr9Var, i, (byte) 4);
        }
    }

    public static final int h0(hod hodVar) {
        mt0 mt0Var = hodVar.a;
        float fE0 = dbg.e0(mt0Var.a);
        int i = mt0Var.a;
        if (fE0 < 0.15f) {
            return dbg.f0(0.5f, i, -3681537);
        }
        return (dbg.e0(i) <= 0.8f || mt0Var.e) ? i : dbg.f0(0.45f, i, -9466920);
    }

    public static final void i(id9 id9Var, uu5 uu5Var, int i) {
        uu5Var.k0(1235961405);
        int i2 = (uu5Var.i(id9Var) ? 4 : 2) | i;
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            CompactDecimalFormat compactDecimalFormat = CompactDecimalFormat.getInstance(((Configuration) uu5Var.k(st.a)).getLocales().get(0), CompactDecimalFormat.CompactStyle.SHORT);
            compactDecimalFormat.setMaximumFractionDigits(1);
            pw7 pw7VarW = bn1.w();
            Integer num = id9Var.a;
            if (num != null) {
                pw7VarW.add(new k3b(Integer.valueOf(R.string.stat_watchers), Integer.valueOf(num.intValue())));
            }
            Integer num2 = id9Var.b;
            if (num2 != null) {
                pw7VarW.add(new k3b(Integer.valueOf(R.string.stat_plays), Integer.valueOf(num2.intValue())));
            }
            Integer num3 = id9Var.c;
            if (num3 != null) {
                pw7VarW.add(new k3b(Integer.valueOf(R.string.stat_collectors), Integer.valueOf(num3.intValue())));
            }
            Integer num4 = id9Var.d;
            if (num4 != null) {
                pw7VarW.add(new k3b(Integer.valueOf(R.string.stat_comments), Integer.valueOf(num4.intValue())));
            }
            Integer num5 = id9Var.e;
            if (num5 != null) {
                pw7VarW.add(new k3b(Integer.valueOf(id9Var.f ? R.string.stat_lists_incl_private : R.string.stat_lists), Integer.valueOf(num5.intValue())));
            }
            dq4.a(leg.H0(ttf.f(pr9.q, 1.0f), 16.0f, 0.0f, 2), new ee0(20.0f, true, new ds()), null, null, 0, 0, ul8.N(-1218527368, new nb(bn1.n(pw7VarW), compactDecimalFormat, (byte) 18), uu5Var), uu5Var, 1572918, 60);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new f6(id9Var, i, (byte) 20);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:28:0x00c0 A[LOOP:0: B:25:0x00a4->B:28:0x00c0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:70:0x00cf A[EDGE_INSN: B:70:0x00cf->B:30:0x00cf BREAK  A[LOOP:0: B:25:0x00a4->B:28:0x00c0], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0095 -> B:24:0x0099). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object i0(defpackage.ujg r23, long r24, defpackage.gt5 r26, defpackage.bd1 r27) {
        /*
            Method dump skipped, instruction units count: 351
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yy1.i0(ujg, long, gt5, bd1):java.lang.Object");
    }

    public static final void j(int i, uu5 uu5Var) {
        uu5Var.k0(-1141402248);
        if (uu5Var.Y(i & 1, i != 0)) {
            dq4.a(leg.H0(ttf.f(pr9.q, 1.0f), 16.0f, 0.0f, 2), new ee0(20.0f, true, new ds()), null, null, 0, 0, wpa.r, uu5Var, 1572918, 60);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new qj3(i, (byte) 3);
        }
    }

    public static final boolean j0(String str) {
        if (str.equals("cinopsys_backup_v2.json.gz") || k0(str)) {
            return true;
        }
        return edg.E0(str, "cinopsys_backup_", false) && edg.w0(str, ".json.gz", false);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 24721. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public static final void k(defpackage.c4h r67, defpackage.gt5 r68, defpackage.sr9 r69, defpackage.t5h r70, defpackage.vbd r71, defpackage.gt5 r72, defpackage.c3a r73, defpackage.h1g r74, boolean r75, int r76, int r77, defpackage.ww6 r78, defpackage.vd7 r79, boolean r80, defpackage.cz2 r81, defpackage.uu5 r82, int r83, int r84) {
        /*
            Method dump skipped, instruction units count: 2472
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yy1.k(c4h, gt5, sr9, t5h, vbd, gt5, c3a, h1g, boolean, int, int, ww6, vd7, boolean, cz2, uu5, int, int):void");
    }

    public static final boolean k0(String str) {
        return str.equals("cinopsys_backup.json.gz") || str.equals("cinopsys_backup.json");
    }

    public static final void l(sr9 sr9Var, z2h z2hVar, cz2 cz2Var, uu5 uu5Var, int i) {
        uu5Var.k0(2036174316);
        int i2 = (uu5Var.g(sr9Var) ? 4 : 2) | i | (uu5Var.i(z2hVar) ? 32 : 16);
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            wa9 wa9VarC = tn1.c(xe8.u, true);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9Var);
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
            cz1.w(z2hVar, cz2Var, uu5Var, ((i2 >> 3) & 14) | 56);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new g5(sr9Var, z2hVar, cz2Var, i, (byte) 29);
        }
    }

    public static final boolean l0(bmb bmbVar, long j) {
        Object obj;
        List list = bmbVar.a;
        int size = list.size();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = list.get(i);
            if (imb.a(((jmb) obj).a, j)) {
                break;
            }
            i++;
        }
        jmb jmbVar = (jmb) obj;
        if (jmbVar != null && jmbVar.d) {
            z = true;
        }
        return !z;
    }

    public static final void m(String str, et5 et5Var, gt5 gt5Var, wd3 wd3Var, uu5 uu5Var, int i) {
        wd3 wd3Var2;
        wd3 wd3Var3;
        et5Var.getClass();
        gt5Var.getClass();
        uu5Var.k0(-679547278);
        int i2 = i | (uu5Var.g(str) ? 4 : 2) | (uu5Var.i(gt5Var) ? 256 : 128) | 1024;
        if (uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            uu5Var.d0();
            if ((i & 1) == 0 || uu5Var.D()) {
                wzi wziVarA = zl9.a(uu5Var);
                wd3Var3 = (wd3) d26.R(r1d.a(wd3.class), wziVarA, null, (szi) uu5Var.k(zl9.a), v76.I(wziVarA), uu5Var);
            } else {
                uu5Var.b0();
                wd3Var3 = wd3Var;
            }
            r5.s();
            e4a e4aVarB = zsk.B(wd3Var3.e, r5);
            j31 j31Var = ((rd3) e4aVarB.getValue()).f;
            boolean z = j31Var != null;
            boolean zI = r5.i(wd3Var3);
            Object objT = r5.T();
            jy1 jy1Var = a13.a;
            if (zI || objT == jy1Var) {
                yh yhVar = new yh(0, wd3Var3, wd3.class, "closeTitle", "closeTitle()V", 0, (byte) 12);
                r5.t0(yhVar);
                objT = yhVar;
            }
            d26.a(0, 0, (et5) ((fu5) objT), r5, z);
            boolean zI2 = r5.i(wd3Var3);
            Object objT2 = r5.T();
            if (zI2 || objT2 == jy1Var) {
                objT2 = new tf1(wd3Var3, null, (byte) 5);
                r5.t0(objT2);
            }
            jn4.h((ut5) objT2, r5, woi.a);
            qf2.a(et5Var, null, null, 0L, null, null, null, ul8.N(-1664139189, new tg0(j31Var, wd3Var3, e4aVarB, str, gt5Var), uu5Var), uu5Var, 12582918, 126);
            wd3Var2 = wd3Var3;
        } else {
            uu5Var.b0();
            wd3Var2 = wd3Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new aj(str, et5Var, gt5Var, wd3Var2, i);
        }
    }

    public static final void m0(float f2, int i, hod hodVar) {
        mt0 mt0Var = hodVar.a;
        int iG0 = g0(mt0Var);
        float fV = k2g.V(f2, 0, 6) * 3.5f;
        float fU = k2g.U(f2, 0.1f, 2) * 1.2f;
        float f3 = fV + 50.0f;
        boolean z = mt0Var.e;
        hod.e(hodVar, f3, 54.0f, 40.0f, 50.0f, iG0, 0.0f, hodVar.h(f3, 48.0f, 44.0f, z ? 0.8f : 0.55f, iG0), 32);
        hodVar.r();
        hodVar.y(fV, fU);
        hodVar.n(k2g.U(f2, 0.25f, 1) * (-2.0f), 50.0f, 60.0f);
        float[] fArr = new float[26];
        fArr[0] = 50.0f;
        fArr[1] = 8.0f;
        fArr[2] = 62.0f;
        fArr[3] = 11.0f;
        fArr[4] = 69.0f;
        fArr[5] = 23.0f;
        fArr[6] = 71.0f;
        byte b2 = 7;
        fArr[7] = 42.0f;
        byte b3 = 8;
        fArr[8] = 73.0f;
        byte b4 = 9;
        fArr[9] = 62.0f;
        fArr[10] = 77.0f;
        fArr[11] = 82.0f;
        fArr[12] = 82.0f;
        fArr[13] = 106.0f;
        fArr[14] = 18.0f;
        fArr[15] = 106.0f;
        fArr[16] = 23.0f;
        fArr[17] = 82.0f;
        fArr[18] = 27.0f;
        fArr[19] = 62.0f;
        fArr[20] = 29.0f;
        fArr[21] = 42.0f;
        fArr[22] = 31.0f;
        fArr[23] = 23.0f;
        fArr[24] = 38.0f;
        fArr[25] = 11.0f;
        int i2 = 0;
        for (int i3 = 13; i2 < i3; i3 = 13) {
            int i4 = i2 << 1;
            float f4 = fArr[i4 + 1];
            if (f4 > 30.0f && f4 < 100.0f) {
                fArr[i4] = (k2g.U(f2, f4 / 60.0f, 2) * 1.6f * (fArr[i4] > 50.0f ? 1.0f : -1.0f)) + fArr[i4];
            }
            i2++;
        }
        hod.g(hodVar, -15396325, 0.0f, hod.C(60.0f, 106.0f, dbg.B(-15396325, 0.92f), dbg.B(-15396325, 0.55f), hodVar), new y02(fArr, b2), 2);
        hodVar.r();
        hodVar.s(0.86f, 0.86f, 34.0f, 20.0f);
        hod.g(hodVar, -14015181, 0.55f, null, new y02(fArr, b3), 4);
        hodVar.m();
        hod.x(hodVar, -16119795, 1.3f, 0.8f, null, new y02(fArr, b4), 8);
        hod.x(hodVar, -1, 1.1f, z ? 0.45f : 0.25f, null, new y02(fArr, (byte) 10), 8);
        N(hodVar, -14015181, 70.0f, 58.0f, 0.84f, -15396325, -16119795, 1.2f, 0.95f, new a12((byte) 17));
        O(hodVar, -14020, 79.0f, 60.0f, 0.82f, -2059746, -8764912, 1.1f, new a12((byte) 18), 128);
        hod.g(hodVar, -2872, 0.0f, null, new a12((byte) 19), 6);
        O(hodVar, -461588, 44.0f, 26.0f, 0.9f, -2567712, -10594704, 1.2f, new a12((byte) 20), 128);
        hod.g(hodVar, -7645242, 0.0f, null, new jm1(hodVar, i != 7 ? i != 8 ? 0.0f : 14.0f : -12.0f, i == 3 ? -1.4f : 0.0f, (byte) 1), 6);
        F0(hodVar, 34.5f, 6.4f, 3.0f, i, f2, -15068128, true);
        u6e.d0(50.0f, 48.5f, 2.2f, f2, i, -15068128, hodVar);
        u6e.c0(hodVar, 36.0f, 16.0f, i, f2);
        hodVar.m();
        int iF0 = dbg.f0(0.5f, iG0, -1);
        for (int i5 = 0; i5 < 2; i5++) {
            float fU2 = (k2g.U(f2, i5 * 0.5f, 3) * 0.5f) + 0.5f;
            hod.g(hodVar, iF0, (0.75f * fU2) + 0.25f, null, new o30(fV, fU, fU2, i5), 4);
        }
    }

    public static final void n(et5 et5Var, sr9 sr9Var, uu5 uu5Var, int i) {
        int i2;
        byte b2;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(1386766065);
        if ((i & 6) == 0) {
            i2 = i | (uu5Var2.i(et5Var) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var2.g(sr9Var) ? 32 : 16;
        }
        if (uu5Var2.Y(i2 & 1, (i2 & 19) != 18)) {
            z3g z3gVar = new z3g(8.0f, 8.0f, 8.0f, 8.0f);
            sr9 sr9VarG = dtk.g(ttf.f(sr9Var, 1.0f), z3gVar);
            zk4 zk4Var = sl8.a;
            sr9 sr9VarG0 = leg.G0(ayc.q(ual.d(v76.w(sr9VarG, qf2.g(wl2.c(0.5f, ((pl8) uu5Var2.k(zk4Var)).a.r), uu5Var2), qt.e), 1.0f, qf2.f(false, uu5Var2), z3gVar), false, null, null, et5Var, 15), 12.0f, 10.0f);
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
            jw6 jw6VarC = h8e.C();
            pr9 pr9Var = pr9.q;
            rs6.a(jw6VarC, null, ttf.p(pr9Var, 16.0f), ((pl8) uu5Var2.k(zk4Var)).a.q, uu5Var2, 432, 0);
            ayc.k(uu5Var2, ttf.t(pr9Var, 6.0f));
            b2 = 0;
            r4h.b(ual.d0(R.string.create_new_list, uu5Var2), null, ((pl8) uu5Var2.k(zk4Var)).a.q, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.m, uu5Var, 0, 0, 131066);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
        } else {
            b2 = 0;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new oj3(et5Var, sr9Var, i, b2);
        }
    }

    public static final void n0(eq7 eq7Var, c4h c4hVar, ana anaVar) {
        m4h m4hVar;
        dh7 dh7VarD;
        syf syfVarR = xw2.r();
        gt5 gt5VarE = syfVarR != null ? syfVarR.e() : null;
        syf syfVarU = xw2.u(syfVarR);
        try {
            v4h v4hVarE = eq7Var.e();
            if (v4hVarE != null && (m4hVar = eq7Var.e) != null && (dh7VarD = eq7Var.d()) != null) {
                z6e.d0(c4hVar, eq7Var.a, v4hVarE.a, dh7VarD, m4hVar, eq7Var.c(), anaVar);
            }
        } finally {
            xw2.x(syfVarR, syfVarU, gt5VarE);
        }
    }

    public static final void o(wv0 wv0Var, boolean z, et5 et5Var, et5 et5Var2, et5 et5Var3, uu5 uu5Var, int i) {
        et5Var.getClass();
        et5Var2.getClass();
        et5Var3.getClass();
        uu5Var.k0(8927407);
        int i2 = i | (uu5Var.e(wv0Var.ordinal()) ? 4 : 2) | (uu5Var.h(z) ? 32 : 16) | (uu5Var.i(et5Var) ? 256 : 128) | (uu5Var.i(et5Var2) ? 2048 : 1024) | (uu5Var.i(et5Var3) ? 16384 : 8192);
        if (uu5Var.Y(i2 & 1, (i2 & 9363) != 9362)) {
            qf2.a(et5Var3, null, i53.J(0, 3, null, uu5Var), 0L, null, null, null, ul8.N(392808374, new wg2((Object) e77.n(wv0Var, uu5Var), (Object) et5Var3, z, (Object) et5Var, (Object) et5Var2, (byte) 1), uu5Var), uu5Var, ((i2 >> 12) & 14) | 12582912, 122);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ob((byte) 8, i, (Object) wv0Var, (Object) et5Var, (Object) et5Var2, (Object) et5Var3, z);
        }
    }

    public static final void p(nj3 nj3Var, List list, tdb tdbVar, deb debVar, gt5 gt5Var, et5 et5Var, gt5 gt5Var2, et5 et5Var2, sr9 sr9Var, uu5 uu5Var, int i) {
        sr9 sr9Var2;
        e4a e4aVar;
        e4a e4aVar2;
        nj3Var.getClass();
        debVar.getClass();
        gt5Var.getClass();
        et5Var.getClass();
        gt5Var2.getClass();
        et5Var2.getClass();
        uu5Var.k0(1380107005);
        int i2 = i | (uu5Var.i(nj3Var) ? 4 : 2) | (uu5Var.g(list) ? 32 : 16) | (uu5Var.g(tdbVar) ? 256 : 128) | (uu5Var.g(debVar) ? 2048 : 1024) | (uu5Var.h(false) ? 16384 : 8192) | (uu5Var.i(gt5Var) ? 131072 : 65536) | (uu5Var.i(et5Var) ? 1048576 : 524288) | (uu5Var.i(et5Var2) ? 67108864 : 33554432) | 805306368;
        if (uu5Var.Y(i2 & 1, (306783379 & i2) != 306783378)) {
            xqe xqeVarJ = i53.J(6, 2, null, uu5Var);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = tl8.B("");
                uu5Var.t0(objT);
            }
            e4a e4aVar3 = (e4a) objT;
            Object objT2 = uu5Var.T();
            if (objT2 == jy1Var) {
                objT2 = tl8.B(t48.q);
                uu5Var.t0(objT2);
            }
            e4a e4aVar4 = (e4a) objT2;
            Object objT3 = uu5Var.T();
            if (objT3 == jy1Var) {
                objT3 = tl8.B(null);
                uu5Var.t0(objT3);
            }
            e4a e4aVar5 = (e4a) objT3;
            Object objT4 = uu5Var.T();
            if (objT4 == jy1Var) {
                objT4 = tl8.B(r58.q);
                uu5Var.t0(objT4);
            }
            e4a e4aVar6 = (e4a) objT4;
            boolean zG = ((i2 & 112) == 32) | ((i2 & 7168) == 2048) | uu5Var.g((String) e4aVar3.getValue()) | uu5Var.e(((t48) e4aVar4.getValue()).ordinal()) | uu5Var.g((String) e4aVar5.getValue()) | uu5Var.e(((r58) e4aVar6.getValue()).ordinal());
            Object objT5 = uu5Var.T();
            if (zG || objT5 == jy1Var) {
                e4aVar = e4aVar3;
                e4aVar2 = e4aVar4;
                objT5 = gzf.a(new pw(list, debVar, e4aVar, e4aVar2, e4aVar5, e4aVar6, (byte) 2));
                uu5Var.t0(objT5);
            } else {
                e4aVar = e4aVar3;
                e4aVar2 = e4aVar4;
            }
            pr9 pr9Var = pr9.q;
            qf2.a(et5Var2, pr9Var, xqeVarJ, ((pl8) uu5Var.k(sl8.a)).a.I, c6e.S(24.0f), null, null, ul8.N(1268771350, new sj3(nj3Var, list, debVar, et5Var, (d5g) objT5, tdbVar, gt5Var, gt5Var2, e4aVar, e4aVar2, e4aVar5, e4aVar6), uu5Var), uu5Var, ((i2 >> 24) & 14) | 12779568, 64);
            sr9Var2 = pr9Var;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new gd0(nj3Var, list, tdbVar, debVar, gt5Var, et5Var, gt5Var2, et5Var2, sr9Var2, i, (byte) 2);
        }
    }

    public static final void q(boolean z, id9 id9Var, boolean z2, mf9 mf9Var, t07 t07Var, gt5 gt5Var, et5 et5Var, uu5 uu5Var, int i) {
        gt5Var.getClass();
        et5Var.getClass();
        uu5Var.k0(1559939569);
        int i2 = i | (uu5Var.h(z) ? 4 : 2) | (uu5Var.i(id9Var) ? 32 : 16) | (uu5Var.h(z2) ? 256 : 128) | (uu5Var.g(mf9Var) ? 2048 : 1024) | (uu5Var.g(t07Var) ? 16384 : 8192) | (uu5Var.i(gt5Var) ? 131072 : 65536);
        if (uu5Var.Y(i2 & 1, (599187 & i2) != 599186)) {
            qf2.a(et5Var, null, i53.J(6, 2, null, uu5Var), 0L, null, null, null, ul8.N(1511684682, new j24(z, z2, id9Var, mf9Var, t07Var, gt5Var), uu5Var), uu5Var, 12582918, 122);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ms3(z, id9Var, z2, mf9Var, t07Var, gt5Var, et5Var, i);
        }
    }

    public static final boolean q0(wv0 wv0Var) {
        wv0Var.getClass();
        return wv0Var == wv0.v;
    }

    public static final void r(int i, uu5 uu5Var) {
        uu5Var.k0(406606658);
        byte b2 = 0;
        if (uu5Var.Y(i & 1, i != 0)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarH0 = leg.H0(ttf.f(pr9Var, 1.0f), 0.0f, 12.0f, 1);
            wa9 wa9VarC = tn1.c(xe8.y, false);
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
            tl8.P(akd.y, uu5Var, wa9VarC);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            tn1.a(0, uu5Var, v76.w(dtk.g(ttf.h(ttf.t(pr9Var, 36.0f), 4.0f), khd.b(2.0f)), wl2.c(0.3f, ((pl8) uu5Var.k(sl8.a)).a.q), qt.e));
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new qj3(i, b2);
        }
    }

    public static final ArrayList r0(ArrayList arrayList, ArrayList arrayList2, float f2, float f3) {
        ArrayList arrayList3 = new ArrayList(rl2.t0(arrayList, 10));
        int size = arrayList.size();
        float f4 = Float.NEGATIVE_INFINITY;
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            int i3 = i + 1;
            Float fValueOf = null;
            if (i < 0) {
                bn1.b0();
                throw null;
            }
            float fFloatValue = ((Number) obj).floatValue();
            Float f5 = (Float) ql2.N0(i, arrayList2);
            if (f5 != null) {
                float fFloatValue2 = f5.floatValue();
                float f6 = fFloatValue - (fFloatValue2 / 2.0f);
                float f7 = f2 - fFloatValue2;
                if (f7 < 0.0f) {
                    f7 = 0.0f;
                }
                float fT = zsk.t(f6, 0.0f, f7);
                if (fT >= f4 + f3) {
                    f4 = fT + fFloatValue2;
                    fValueOf = Float.valueOf(fT);
                }
            }
            arrayList3.add(fValueOf);
            i = i3;
        }
        return arrayList3;
    }

    public static final void s(et5 et5Var, sr9 sr9Var, uu5 uu5Var, int i) {
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-1085233284);
        int i2 = i | (uu5Var2.i(et5Var) ? 4 : 2);
        if (uu5Var2.Y(i2 & 1, (i2 & 19) != 18)) {
            sr9 sr9VarH0 = leg.H0(ttf.f(sr9Var, 1.0f), 0.0f, 24.0f, 1);
            bo2 bo2VarA = zn2.a(new ee0(12.0f, true, new ds()), xe8.H, uu5Var2, 54);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarH0);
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
            String strD0 = ual.d0(R.string.no_custom_lists_yet, uu5Var2);
            zk4 zk4Var = sl8.a;
            r4h.b(strD0, null, wl2.c(0.6f, ((pl8) uu5Var2.k(zk4Var)).a.q), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.j, uu5Var, 0, 0, 131066);
            uu5Var2 = uu5Var;
            n(et5Var, ttf.f(pr9.q, 1.0f), uu5Var2, (i2 & 14) | 48);
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new xf(et5Var, sr9Var, i, (byte) 3);
        }
    }

    public static final float s0(fzi fziVar, int i) {
        return i == 2 ? fziVar.g() * 0.0069444445f : fziVar.g();
    }

    public static final void t(et5 et5Var, uu5 uu5Var, int i) {
        uu5Var.k0(-1657733953);
        int i2 = (uu5Var.e(R.string.share_card_screen_artwork_failed) ? 4 : 2) | i | (uu5Var.i(et5Var) ? 32 : 16);
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            c(ul8.N(-1427577152, new a6(et5Var, (byte) 10), uu5Var), uu5Var, 6);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new a6(et5Var, i, (byte) 9);
        }
    }

    public static final void t0(god godVar, float... fArr) {
        godVar.e(fArr[0], fArr[1]);
        int length = fArr.length / 2;
        for (int i = 1; i < length; i++) {
            int i2 = i << 1;
            godVar.d(fArr[i2], fArr[i2 + 1]);
        }
        godVar.m();
    }

    public static final void u(t48 t48Var, gt5 gt5Var, int i, String str, gt5 gt5Var2, r58 r58Var, gt5 gt5Var3, et5 et5Var, sr9 sr9Var, uu5 uu5Var, int i2) {
        gt5 gt5Var4;
        et5 et5Var2;
        r58 r58Var2;
        gt5 gt5Var5;
        sr9 sr9Var2;
        uu5Var.k0(1936842284);
        int i3 = i2 | (uu5Var.e(t48Var.ordinal()) ? 4 : 2) | (uu5Var.e(i) ? 256 : 128) | (uu5Var.g(str) ? 2048 : 1024) | (uu5Var.e(r58Var.ordinal()) ? 131072 : 65536) | 100663296;
        if (uu5Var.Y(i3 & 1, (38347923 & i3) != 38347922)) {
            boolean z = (t48Var == t48.q && str == null && r58Var == r58.q) ? false : true;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarH0 = leg.H0(ttf.f(pr9Var, 1.0f), 20.0f, 0.0f, 2);
            ee0 ee0Var = new ee0(8.0f, true, new ds());
            qg1 qg1Var = xe8.E;
            xhd xhdVarA = uhd.a(ee0Var, qg1Var, uu5Var, 54);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarH0);
            u03.d.getClass();
            uu5Var.m0();
            boolean z2 = uu5Var.T;
            za7 za7Var = ci7.l0;
            if (z2) {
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
            boolean z3 = z;
            sr9 sr9VarC0 = bf3.c0(bvc.h(uu5Var, sr9VarF0, e00Var4, 1.0f, true), bf3.a0(uu5Var), false);
            xhd xhdVarA2 = uhd.a(new ee0(8.0f, true, new ds()), qg1Var, uu5Var, 54);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarC0);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, xhdVarA2);
            tl8.P(e00Var2, uu5Var, scbVarM2);
            tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF1);
            gt5Var5 = gt5Var;
            y(t48Var, gt5Var5, i, uu5Var, i3 & 1022);
            z(str, gt5Var2, uu5Var, (i3 >> 9) & 126);
            uu5Var.r(true);
            if (z3) {
                uu5Var.i0(1631619608);
                et5Var2 = et5Var;
                f(et5Var2, uu5Var, 6);
                uu5Var.r(false);
            } else {
                et5Var2 = et5Var;
                uu5Var.i0(1631683034);
                uu5Var.r(false);
            }
            r58Var2 = r58Var;
            gt5Var4 = gt5Var3;
            B(r58Var2, gt5Var4, uu5Var, (i3 >> 15) & 126);
            uu5Var.r(true);
            sr9Var2 = pr9Var;
        } else {
            gt5Var4 = gt5Var3;
            et5Var2 = et5Var;
            r58Var2 = r58Var;
            gt5Var5 = gt5Var;
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new pj3(t48Var, gt5Var5, i, str, gt5Var2, r58Var2, gt5Var4, et5Var2, sr9Var2, i2);
        }
    }

    public static final e9g u0(z64 z64Var) {
        z64Var.getClass();
        e0d e0dVar = z64Var.a;
        return new e9g(e0dVar.a, e0dVar.b, z64Var.b, e0dVar.h, e0dVar.g, e0dVar.c, e0dVar.d, null, null, 1920);
    }

    public static final void v(nj3 nj3Var, uu5 uu5Var, int i) {
        wh9 wh9Var;
        String str;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-2000067552);
        int i2 = i | (uu5Var2.i(nj3Var) ? 4 : 2);
        if (uu5Var2.Y(i2 & 1, (i2 & 3) != 2)) {
            Context context = (Context) uu5Var2.k(st.b);
            r48 r48Var = nj3Var.a;
            String str2 = nj3Var.b;
            int iOrdinal = r48Var.ordinal();
            if (iOrdinal == 0) {
                wh9Var = wh9.t;
            } else if (iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3) {
                wh9Var = wh9.u;
            } else {
                if (iOrdinal != 4) {
                    qp3.c();
                    return;
                }
                wh9Var = wh9.z;
            }
            int iOrdinal2 = nj3Var.a.ordinal();
            if (iOrdinal2 == 0 || iOrdinal2 == 1) {
                str = str2;
            } else {
                if (iOrdinal2 == 2 || iOrdinal2 == 3) {
                    String str3 = nj3Var.o;
                    if (e77.i(str3, str2)) {
                        str2 = null;
                    } else {
                        str = str3;
                    }
                } else if (iOrdinal2 != 4) {
                    qp3.c();
                    return;
                }
                str = str2;
            }
            String strR = e77.R(wh9Var, nj3Var.j, nj3Var.e, str, uu5Var2, 0);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarH0 = leg.H0(ttf.f(pr9Var, 1.0f), 20.0f, 0.0f, 2);
            xhd xhdVarA = uhd.a(new ee0(12.0f, true, new ds()), xe8.E, uu5Var2, 54);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarH0);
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
            tl8.P(e00Var4, uu5Var2, sr9VarF0);
            sr9 sr9VarH = ttf.h(ttf.t(pr9Var, 48.0f), 72.0f);
            z3g z3gVar = new z3g(8.0f, 8.0f, 8.0f, 8.0f);
            zk4 zk4Var = sl8.a;
            gjg.a(sr9VarH, z3gVar, wl2.c(0.5f, ((pl8) uu5Var2.k(zk4Var)).a.r), 0L, 0.0f, 0.0f, null, ul8.N(1871005215, new yd3(strR, context, nj3Var, (byte) 1), uu5Var2), uu5Var, 12582918, 120);
            xj7 xj7Var = new xj7(1.0f, true);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, xj7Var);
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
            r4h.b(nj3Var.c, null, ((pl8) uu5Var.k(zk4Var)).a.q, null, 0L, null, po5.z, 0L, null, null, 0L, 2, false, 2, 0, null, ((pl8) uu5Var.k(zk4Var)).b.h, uu5Var, 1572864, 24960, 110522);
            uu5Var2 = uu5Var;
            String str4 = nj3Var.d;
            if (str4 == null) {
                uu5Var2.i0(263714287);
                uu5Var2.r(false);
            } else {
                bvc.p(2.0f, 263714288, uu5Var2, uu5Var2, pr9Var);
                r4h.b(str4, null, wl2.c(0.6f, ((pl8) uu5Var2.k(zk4Var)).a.q), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.l, uu5Var, 0, 0, 131066);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new f6(nj3Var, i, (byte) 17);
        }
    }

    /* JADX WARN: Code duplicated, block: B:226:0x033c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0312  */
    /* JADX WARN: Code duplicated, block: B:38:0x032d A[LOOP:8: B:35:0x0310->B:38:0x032d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12, types: [jmb, tqh, ujg] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25, types: [jmb, n1d, ujg] */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v40 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:107:0x050d -> B:150:0x06e4). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:146:0x06c6 -> B:147:0x06d4). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:153:0x0708 -> B:76:0x044e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:166:0x079d -> B:167:0x07a3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x027b -> B:29:0x027f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:66:0x0404 -> B:67:0x0414). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:93:0x04cd -> B:82:0x0471). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object v0(defpackage.ujg r42, defpackage.jmb r43, defpackage.np2 r44, defpackage.ve2 r45, defpackage.ut5 r46, defpackage.et5 r47, defpackage.qf r48, defpackage.bd1 r49) {
        /*
            Method dump skipped, instruction units count: 2180
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yy1.v0(ujg, jmb, np2, ve2, ut5, et5, qf, bd1):java.lang.Object");
    }

    public static final void w(za8 za8Var, List list, boolean z, et5 et5Var, et5 et5Var2, sr9 sr9Var, uu5 uu5Var, int i) {
        et5 et5Var3;
        uu5 uu5Var2;
        sr9 sr9Var2;
        uu5 uu5Var3;
        uu5Var.k0(-2134931896);
        int i2 = i | (uu5Var.i(za8Var) ? 4 : 2) | (uu5Var.g(list) ? 32 : 16) | (uu5Var.h(z) ? 256 : 128) | (uu5Var.i(et5Var) ? 2048 : 1024) | (uu5Var.i(et5Var2) ? 16384 : 8192) | 196608;
        if (uu5Var.Y(i2 & 1, (74899 & i2) != 74898)) {
            l76 l76Var = (l76) uu5Var.k(x13.h);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
            boolean zI = uu5Var.i(l76Var) | ((i2 & 57344) == 16384);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (zI || objT == jy1Var) {
                objT = new vg0(l76Var, et5Var2, (byte) 2);
                uu5Var.t0(objT);
            }
            sr9 sr9VarG0 = leg.G0(ayc.s(sr9VarF, false, null, null, null, (et5) objT, et5Var, 239), 20.0f, 10.0f);
            ee0 ee0Var = new ee0(12.0f, true, new ds());
            qg1 qg1Var = xe8.E;
            xhd xhdVarA = uhd.a(ee0Var, qg1Var, uu5Var, 54);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarG0);
            u03.d.getClass();
            uu5Var.m0();
            boolean z2 = uu5Var.T;
            za7 za7Var = ci7.l0;
            if (z2) {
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
            tl8.P(e00Var4, uu5Var, sr9VarF0);
            x(list, uu5Var, (i2 >> 3) & 14);
            xj7 xj7Var = new xj7(1.0f, true);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, xj7Var);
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
            xhd xhdVarA2 = uhd.a(new ee0(4.0f, true, new ds()), qg1Var, uu5Var, 54);
            int iHashCode3 = Long.hashCode(uu5Var.U);
            scb scbVarM3 = uu5Var.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var, pr9Var);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, xhdVarA2);
            tl8.P(e00Var2, uu5Var, scbVarM3);
            tb2.x(iHashCode3, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF2);
            if (e77.i(za8Var.g, "private")) {
                uu5Var.i0(630874935);
                uu5Var3 = uu5Var;
                rs6.a(uh7.Q(), ual.d0(R.string.private_label, uu5Var), ttf.p(pr9Var, 14.0f), wl2.c(0.6f, ((pl8) uu5Var.k(sl8.a)).a.q), uu5Var3, 0, 0);
                uu5Var3.r(false);
            } else {
                uu5Var3 = uu5Var;
                uu5Var3.i0(631205116);
                uu5Var3.r(false);
            }
            r4h.b(za8Var.e, null, akd.n(uu5Var3).q, null, 0L, null, po5.y, 0L, null, null, 0L, 2, false, 2, 0, null, akd.o(uu5Var3).j, uu5Var, 1572864, 24960, 110522);
            uu5Var.r(true);
            r4h.b(ez1.H(za8Var.m, 0, uu5Var), null, wl2.c(0.6f, akd.n(uu5Var).q), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var).l, uu5Var, 0, 0, 131066);
            uu5Var.r(true);
            if (((Boolean) uu5Var.k(n86.a)).booleanValue()) {
                uu5Var.i0(-1550808643);
                boolean z3 = (i2 & 7168) == 2048;
                Object objT2 = uu5Var.T();
                if (z3 || objT2 == jy1Var) {
                    et5Var3 = et5Var;
                    objT2 = new qf(et5Var3, (byte) 17);
                    uu5Var.t0(objT2);
                } else {
                    et5Var3 = et5Var;
                }
                lt4.g(z, (gt5) objT2, null, false, uu5Var, (i2 >> 6) & 14, 12);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            } else {
                et5Var3 = et5Var;
                uu5Var.i0(-1550706157);
                boolean z4 = (i2 & 7168) == 2048;
                Object objT3 = uu5Var.T();
                if (z4 || objT3 == jy1Var) {
                    objT3 = new qf(et5Var3, (byte) 18);
                    uu5Var.t0(objT3);
                }
                uu5Var2 = uu5Var;
                hoe.s(z, (gt5) objT3, null, false, h7e.K(akd.n(uu5Var).a, akd.n(uu5Var).c, 0L, 0L, uu5Var, 65532), uu5Var2, (i2 >> 6) & 14, 92);
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
            sr9Var2 = pr9Var;
        } else {
            et5Var3 = et5Var;
            uu5Var2 = uu5Var;
            uu5Var2.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ag((Object) za8Var, (Object) list, z, et5Var3, et5Var2, (Object) sr9Var2, i, (byte) 4);
        }
    }

    public static final void w0(float f2, int i, hod hodVar) {
        hod hodVar2;
        int i2;
        int i3;
        float f3;
        float f4;
        int iH0 = h0(hodVar);
        hod.b(hodVar, 50.0f, 56.0f, 46.0f, iH0, 0.0f, hodVar.h(50.0f, 56.0f, 46.0f, b3.d(f2, 0.1f, 0.4f, 2, 4), iH0), 16);
        byte b2 = 16;
        hod.g(hodVar, dbg.f0(0.35f, iH0, -1), 0.0f, null, new l22(f2, b2), 6);
        float fAbs = Math.abs((float) Math.sin(k2g.L(f2, 2, 4)));
        float f5 = 1.0f - fAbs;
        hodVar.r();
        hodVar.y(0.0f, (-fAbs) * 2.6f);
        float f6 = f5 * f5 * f5 * 0.04f;
        hodVar.s(f6 + 1.0f, 1.0f - f6, 50.0f, 100.0f);
        q22 q22Var = new q22((byte) 7);
        int iD0 = dbg.d0(-6003140);
        float f7 = 1.0f;
        int i4 = 7;
        hod.g(hodVar, -6003140, 0.0f, null, q22Var, 6);
        float f8 = 50.0f;
        hod.g(hodVar, dbg.I(-6003140), 0.0f, null, new o22((byte) 27), 6);
        hod.g(hodVar, -1522534, 0.0f, null, new o22((byte) 28), 6);
        hod.x(hodVar, iD0, 1.5f, 0.0f, null, q22Var, 12);
        int i5 = 0;
        while (true) {
            byte b3 = 9;
            if (i5 >= 2) {
                break;
            }
            int iD1 = -2249100;
            if (i5 == 0) {
                iD1 = dbg.d0(-2249100);
                f4 = 4.2f;
            } else {
                f4 = 2.1f;
            }
            hod.x(hodVar, iD1, f4, 0.0f, null, new m30(hodVar, f2, b3), 12);
            i5++;
        }
        m30 m30Var = new m30(hodVar, f2, (byte) 6);
        int iD2 = dbg.d0(-6003140);
        hod.g(hodVar, -6003140, 0.0f, null, m30Var, 6);
        int i6 = 8;
        hod.g(hodVar, -1071218, 0.0f, null, new m30(hodVar, f2, (byte) 8), 6);
        int i7 = 9;
        hod.x(hodVar, iD2, 1.3f, 0.0f, null, m30Var, 12);
        n22 n22Var = new n22((byte) 14);
        int iD3 = dbg.d0(-6003140);
        hod.g(hodVar, -6003140, 0.0f, null, n22Var, 6);
        hod.g(hodVar, dbg.I(-6003140), 0.0f, null, new o22((byte) 12), 6);
        hod.g(hodVar, -995420, 0.0f, null, new o22((byte) 13), 6);
        hod.x(hodVar, iD3, 1.6f, 0.0f, null, n22Var, 12);
        if (i == 7 || i == 8) {
            hodVar2 = hodVar;
        } else {
            hod.g(hodVar, -33123, 0.5f, null, new n22((byte) 15), 4);
            hodVar2 = hodVar;
            hod.x(hodVar2, dbg.f0(0.4f, -33123, -1750963), 0.7f, 0.8f, null, new n22(b2), 8);
        }
        float fU = 1.0f - (k2g.u(f2) * 0.94f);
        int i8 = 1;
        int[] iArr = {-1, 1};
        int i9 = 0;
        while (true) {
            byte b4 = 23;
            float f9 = 0.6f;
            if (i9 >= 2) {
                hod.i(hodVar, -12618531, dbg.d0(-12618531), 0.9f, null, new n22((byte) 20), 24);
                hod.g(hodVar, -1, 0.95f, null, new n22((byte) 27), 4);
                u6e.d0(50.0f, 68.2f, 2.8f, f2, i, dbg.d0(-6003140), hodVar);
                hodVar.r();
                hodVar.y(0.0f, (fAbs - Math.abs((float) Math.sin(k2g.K(f2, -0.05f, 2)))) * 1.6f);
                hodVar.n(k2g.U(f2, 0.2f, 1) * 3.0f, 50.0f, 40.0f);
                hod.g(hodVar, -14018744, 0.25f, null, new o22((byte) 4), 4);
                o22 o22Var = new o22((byte) 14);
                int iD4 = dbg.d0(-885082);
                hod.g(hodVar, -885082, 0.0f, null, o22Var, 6);
                hod.g(hodVar, dbg.I(-885082), 0.0f, null, new o22((byte) 26), 6);
                hod.x(hodVar, iD4, 1.5f, 0.0f, null, o22Var, 12);
                o22 o22Var2 = new o22(b4);
                int iD5 = dbg.d0(-885082);
                hod.g(hodVar, -885082, 0.0f, null, o22Var2, 6);
                hod.g(hodVar, dbg.I(-885082), 0.0f, null, new o22((byte) 16), 6);
                hod.g(hodVar, -10522, 0.9f, null, new o22((byte) 17), 4);
                hod.x(hodVar, iD5, 1.5f, 0.0f, null, o22Var2, 12);
                p22 p22Var = new p22(hodVar, (byte) 1);
                int iD6 = dbg.d0(-885082);
                hod.g(hodVar, -1, 0.0f, null, p22Var, 6);
                hod.x(hodVar, iD6, 1.0f, 0.0f, null, p22Var, 12);
                hodVar.m();
                float fV = k2g.V(f2, 4, 4) * 0.6f;
                l22 l22Var = new l22(fV, (byte) 24);
                int iD7 = dbg.d0(-6003140);
                hod.g(hodVar, -6003140, 0.0f, null, l22Var, 6);
                hod.g(hodVar, -12967376, 0.0f, null, new l22(fV, (byte) 22), 6);
                hod.x(hodVar, iD7, 1.2f, 0.0f, null, l22Var, 12);
                hodVar.m();
                u6e.c0(hodVar, 56.0f, 24.0f, i, f2);
                return;
            }
            int i10 = iArr[i9];
            float f10 = (i10 * 10.6f) + f8;
            int i11 = i9;
            if (i == i8 || i == i7 || (i == 2 && i10 == i8)) {
                i2 = i6;
                i3 = i4;
                hod.x(hodVar, -14805978, 2.3760002f, 0.0f, null, new l22(f10, b4), 12);
            } else {
                if (i == 4) {
                    f9 = 0.42f;
                } else if (i != 5 && i != i6) {
                    f9 = f7;
                }
                if (i == 3) {
                    f3 = 1.15f;
                } else if (i != 6) {
                    f3 = i != i4 ? f7 : 0.85f;
                } else {
                    f3 = 1.1f;
                }
                float fH = k2g.H(f2) * 6.6f * 0.16f;
                hodVar2.r();
                hodVar2.s(f7, fU * f9, f10, 57.0f - (6.6f * f3));
                hod.g(hodVar2, -14805978, 0.0f, null, new p30(f10, fH, f3, (byte) 27), 6);
                hod.g(hodVar, -10862982, 0.0f, null, new p30(f10, fH, f3, (byte) 28), 6);
                if (i == 6) {
                    f7 = 1.0f;
                    i2 = 8;
                    hod.v(hodVar, f10 + fH, 56.34f, ((k2g.V(f2, 3, 4) * 0.2f) + 0.9f) * 3.3f, -1, 0.0f, null, 240);
                    i3 = 7;
                } else {
                    f7 = 1.0f;
                    i2 = 8;
                    hodVar.r();
                    float f11 = fH + f10;
                    float f12 = f11 - 1.65f;
                    hodVar.n(-25.0f, f12, 54.69f);
                    i3 = 7;
                    hod.e(hodVar, f12, 54.69f, 2.3760002f, 1.716f, -1, 0.0f, null, 96);
                    hodVar.m();
                    hod.b(hodVar, 1.98f + f11, 59.112f, 0.858f, -1, 0.0f, null, 48);
                }
                hodVar.m();
            }
            i9 = i11 + 1;
            hodVar2 = hodVar;
            i6 = i2;
            i4 = i3;
            i8 = 1;
            i7 = 9;
            f8 = 50.0f;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void x(List list, uu5 uu5Var, int i) {
        byte b2;
        int i2;
        float f2;
        boolean z;
        dl6 dl6Var = qt.e;
        uu5Var.k0(1191676987);
        int i3 = (i & 6) == 0 ? ((i & 8) == 0 ? uu5Var.g(list) : uu5Var.i(list) ? 4 : 2) | i : i;
        boolean z2 = false;
        if (uu5Var.Y(i3 & 1, (i3 & 3) != 2)) {
            List listQ1 = ql2.q1(list, 4);
            pr9 pr9Var = pr9.q;
            float f3 = 66.0f;
            sr9 sr9VarH = ttf.h(ttf.t(pr9Var, 77.0f), 66.0f);
            wa9 wa9VarC = tn1.c(xe8.x, false);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarH);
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
            uu5Var.i0(-1146169220);
            int i4 = 0;
            for (int i5 = 4; i4 < i5; i5 = 4) {
                if (i4 < listQ1.size()) {
                    uu5Var.i0(-930450832);
                    rqb rqbVar = (rqb) listQ1.get(i4);
                    i2 = i4;
                    qgl.a(e77.R(rqbVar.a, rqbVar.b, rqbVar.c, rqbVar.d, uu5Var, 0), null, v76.w(b3.h(8.0f, 8.0f, 8.0f, 8.0f, ttf.q(tl8.G(pr9Var, (11.0f * i2) + 0.0f, 0.0f, 2), 44.0f, f3)), ((pl8) uu5Var.k(sl8.a)).a.r, dl6Var), s73.a, uu5Var, 1572912, 1976);
                    uu5Var.r(false);
                    z = false;
                    f2 = f3;
                } else {
                    i2 = i4;
                    f2 = f3;
                    uu5Var.i0(-929774226);
                    z = false;
                    tn1.a(0, uu5Var, v76.w(b3.h(8.0f, 8.0f, 8.0f, 8.0f, ttf.q(tl8.G(pr9Var, (11.0f * i2) + 0.0f, 0.0f, 2), 44.0f, f2)), wl2.c(0.5f, ((pl8) uu5Var.k(sl8.a)).a.r), dl6Var));
                    uu5Var.r(false);
                }
                i4 = i2 + 1;
                f3 = f2;
                z2 = z;
            }
            boolean z3 = z2;
            uu5Var.r(z3);
            uu5Var.r(true);
            b2 = z3;
        } else {
            b2 = 0;
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new uj3(list, i, b2);
        }
    }

    public static final float x0(float f2, float f3) {
        return (f2 * f3) + 50.0f;
    }

    public static final void y(t48 t48Var, gt5 gt5Var, int i, uu5 uu5Var, int i2) {
        int i3;
        String strL;
        uu5Var.k0(1507958304);
        if ((i2 & 6) == 0) {
            i3 = (uu5Var.e(t48Var.ordinal()) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= uu5Var.i(gt5Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= uu5Var.e(i) ? 256 : 128;
        }
        byte b2 = 0;
        if (uu5Var.Y(i3 & 1, (i3 & 147) != 146)) {
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = tl8.B(Boolean.FALSE);
                uu5Var.t0(objT);
            }
            e4a e4aVar = (e4a) objT;
            if (i > 0) {
                uu5Var.i0(-1771828362);
                strL = ual.e0(R.string.list_filter_added_count, new Object[]{Integer.valueOf(i)}, uu5Var);
                uu5Var.r(false);
            } else {
                strL = cg5.l(uu5Var, -1771747576, R.string.list_filter_added, uu5Var, false);
            }
            String strD0 = ual.d0(R.string.list_filter_all_lists, uu5Var);
            t48 t48Var2 = t48.q;
            List listO = bn1.O(new k3b(t48Var2, strD0), new k3b(t48.t, strL), new k3b(t48.u, ual.d0(R.string.list_filter_not_added, uu5Var)));
            Iterator it = listO.iterator();
            while (true) {
                if (!it.hasNext()) {
                    vbd.m("Collection contains no element matching the predicate.");
                    return;
                }
                k3b k3bVar = (k3b) it.next();
                if (k3bVar.q == t48Var) {
                    String str = (String) k3bVar.t;
                    wa9 wa9VarC = tn1.c(xe8.u, false);
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var, pr9.q);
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
                    boolean z = t48Var != t48Var2;
                    Object objT2 = uu5Var.T();
                    if (objT2 == jy1Var) {
                        objT2 = new kt2(e4aVar, (byte) 6);
                        uu5Var.t0(objT2);
                    }
                    e4a e4aVar2 = e4aVar;
                    as4.e(str, z, (et5) objT2, null, true, null, uu5Var, 24960, 40);
                    boolean zBooleanValue = ((Boolean) e4aVar2.getValue()).booleanValue();
                    Object objT3 = uu5Var.T();
                    if (objT3 == jy1Var) {
                        objT3 = new kt2(e4aVar2, (byte) 7);
                        uu5Var.t0(objT3);
                    }
                    cz1.e(zBooleanValue, (et5) objT3, null, 0L, ul8.N(1152180091, new rj3(listO, gt5Var, e4aVar2, b2), uu5Var), uu5Var, 24624);
                    uu5Var.r(true);
                    break;
                }
                e4aVar = e4aVar;
            }
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new a20((Object) t48Var, (Object) gt5Var, i, i2, (byte) 1);
        }
    }

    public static final View y0(pz3 pz3Var) {
        if (!((rr9) pz3Var).q.F) {
            j17.c("Cannot get View because the Modifier node is not currently attached.");
        }
        return (View) fi7.a(rn3.S(pz3Var));
    }

    public static final void z(String str, gt5 gt5Var, uu5 uu5Var, int i) {
        int i2;
        Object next;
        uu5Var.k0(-1061038132);
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.i(gt5Var) ? 32 : 16;
        }
        byte b2 = 1;
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = tl8.B(Boolean.FALSE);
                uu5Var.t0(objT);
            }
            e4a e4aVar = (e4a) objT;
            List listO = bn1.O(new k3b(null, ual.d0(R.string.list_filter_privacy_any, uu5Var)), new k3b("private", ual.d0(R.string.list_privacy_private, uu5Var)), new k3b("link", ual.d0(R.string.list_privacy_link, uu5Var)), new k3b("friends", ual.d0(R.string.list_privacy_friends, uu5Var)), new k3b("public", ual.d0(R.string.list_privacy_public, uu5Var)));
            Iterator it = listO.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!e77.i(((k3b) next).q, str));
            k3b k3bVar = (k3b) next;
            String strL = k3bVar != null ? (String) k3bVar.t : null;
            if (strL == null) {
                strL = cg5.l(uu5Var, -1750376132, R.string.list_filter_privacy_any, uu5Var, false);
            } else {
                uu5Var.i0(-1750378271);
                uu5Var.r(false);
            }
            String str2 = strL;
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, pr9.q);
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
            boolean z = str != null;
            Object objT2 = uu5Var.T();
            if (objT2 == jy1Var) {
                objT2 = new kt2(e4aVar, (byte) 8);
                uu5Var.t0(objT2);
            }
            as4.e(str2, z, (et5) objT2, null, true, null, uu5Var, 24960, 40);
            boolean zBooleanValue = ((Boolean) e4aVar.getValue()).booleanValue();
            Object objT3 = uu5Var.T();
            if (objT3 == jy1Var) {
                objT3 = new kt2(e4aVar, (byte) 9);
                uu5Var.t0(objT3);
            }
            cz1.e(zBooleanValue, (et5) objT3, null, 0L, ul8.N(-2132667503, new rj3(listO, gt5Var, e4aVar, b2), uu5Var), uu5Var, 24624);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new d40((Object) str, (Object) gt5Var, i, (byte) 7);
        }
    }

    public static final void z0(float f2, int i, hod hodVar) {
        int i2;
        int iH0 = h0(hodVar);
        hod.b(hodVar, 50.0f, 44.0f, 50.0f, iH0, 0.0f, hodVar.h(50.0f, 44.0f, 50.0f, b3.d(f2, 0.08f, 0.42f, 3, 4), iH0), 16);
        mt0 mt0Var = hodVar.a;
        hod.g(hodVar, dbg.f0(0.45f, iH0, -1), 0.9f, null, new l22(f2, (byte) 20), 4);
        hod.g(hodVar, dbg.f0(0.55f, iH0, -1), 0.0f, null, new l22(f2, (byte) 21), 6);
        float fV = k2g.V(f2, 3, 4) * 0.035f;
        float fU = k2g.U(f2, -0.08f, 3) * 0.035f;
        hodVar.r();
        byte b2 = 6;
        hodVar.n(k2g.V(f2, 0, 6) * 1.5f, 50.0f, 104.0f);
        hodVar.y(0.0f, 18.0f * fV);
        boolean z = false;
        dbg.C(58.0f, mt0Var.b, hodVar);
        o22 o22Var = new o22((byte) 7);
        int iD0 = dbg.d0(-2606542);
        hod.g(hodVar, -2606542, 0.0f, null, o22Var, 6);
        hod.g(hodVar, dbg.I(-2606542), 0.0f, null, new o22((byte) 25), 6);
        hod.x(hodVar, iD0, 1.4f, 0.0f, null, o22Var, 12);
        hod.g(hodVar, -14020, 0.0f, null, new o22((byte) 8), 6);
        hodVar.r();
        hodVar.s(fV + 1.0f, 1.0f - fV, 50.0f, 84.0f);
        o22 o22Var2 = new o22((byte) 9);
        int iD1 = dbg.d0(-14409682);
        hod.g(hodVar, -14409682, 0.0f, null, o22Var2, 6);
        hod.x(hodVar, iD1, 1.5f, 0.0f, null, o22Var2, 12);
        dbg.H(hodVar, 58.0f);
        if (i == 0 || i == 1 || i == 2 || i == 6) {
            z = true;
        }
        dbg.F(hodVar, 58.0f, i, f2, -12964298, -14409682, !z, false, null, 416);
        if (z) {
            float fH = (k2g.H(f2) * 0.6f) + 50.0f;
            float fD = (i == 1 || i == 6) ? b3.d(f2, 0.07f, 1.0f, 4, 4) : 0.8f;
            c22 c22Var = new c22(fH, fD, (byte) 28);
            int iX = dbg.X(mt0Var);
            hod.g(hodVar, -9559502, 0.0f, null, c22Var, 6);
            float fB = b3.b(7.4f, fD, 0.6f, 73.5f);
            i2 = i;
            hod.e(hodVar, fH, fB, 3.108f, 1.258f, -34166, 0.0f, null, 96);
            hod.g(hodVar, -1, 0.0f, null, new l22(fH, (byte) 26), 6);
            hod.x(hodVar, iX, 1.0f, 0.0f, null, c22Var, 12);
        } else {
            i2 = i;
        }
        hod.x(hodVar, dbg.X(mt0Var), 0.8f, 0.0f, null, new o22((byte) 10), 12);
        o22 o22Var3 = new o22((byte) 11);
        int iD2 = dbg.d0(-14409682);
        hod.g(hodVar, -14409682, 0.0f, null, o22Var3, 6);
        dbg.Z(50.0f, 79.0f, 32.0f, 238.0f, 302.0f, 0.9f, -9672560, 6, hodVar);
        hod.x(hodVar, iD2, 1.4f, 0.0f, null, o22Var3, 12);
        hodVar.m();
        hodVar.r();
        hodVar.y(0.0f, fU * 60.0f);
        hodVar.n(b3.c(f2, 0.15f, 4.0f, -6.0f, 1), 50.0f, 40.0f);
        P(hodVar, -866470, 1.5f, new o22((byte) 2), new o22((byte) 3));
        P(hodVar, -866470, 1.5f, new o22((byte) 5), new o22(b2));
        hodVar.m();
        hodVar.m();
        u6e.c0(hodVar, 58.0f, 26.0f, i2, f2);
    }

    public abstract void o0(Throwable th);

    public abstract void p0(sl9 sl9Var);
}
