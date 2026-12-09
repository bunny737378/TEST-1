package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.sqlite.SQLiteProgram;
import android.icu.text.DateIntervalFormat;
import android.icu.util.DateInterval;
import android.icu.util.TimeZone;
import android.text.TextUtils;
import android.view.KeyEvent;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.cinopsys.movieshows.R;
import j$.time.LocalDate;
import j$.time.format.TextStyle;
import j$.time.temporal.ChronoUnit;
import java.text.FieldPosition;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class h6e {
    public static jw6 a;
    public static jw6 b;
    public static boolean c;
    public static jw6 d;
    public static jw6 e;
    public static jw6 f;

    public static final void A(final tme tmeVar, final String str, final et5 et5Var, et5 et5Var2, uu5 uu5Var, int i) {
        uu5 uu5Var2;
        Object obj;
        Object rydVar;
        Object obj2;
        jy1 jy1Var;
        mzf mzfVar;
        ja3 ja3Var;
        uu5 uu5Var3;
        jy1 jy1Var2;
        e4a e4aVar;
        final tme tmeVar2;
        e4a e4aVar2;
        tmeVar.getClass();
        et5Var.getClass();
        et5Var2.getClass();
        uu5Var.k0(87332703);
        int i2 = i | (uu5Var.i(tmeVar) ? 4 : 2) | (uu5Var.g(str) ? 32 : 16) | (uu5Var.i(et5Var) ? 256 : 128) | (uu5Var.i(et5Var2) ? 2048 : 1024);
        if (uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            final e4a e4aVarB = zsk.B(tmeVar.j, uu5Var);
            l6g l6gVar = st.b;
            final Context context = (Context) uu5Var.k(l6gVar);
            Object objT = uu5Var.T();
            jy1 jy1Var3 = a13.a;
            Object obj3 = objT;
            if (objT == jy1Var3) {
                hc3 hc3VarB = jn4.B(uu5Var);
                uu5Var.t0(hc3VarB);
                obj3 = hc3VarB;
            }
            final hc3 hc3Var = (hc3) obj3;
            Object objT2 = uu5Var.T();
            Object objF = objT2;
            if (objT2 == jy1Var3) {
                objF = cg5.f(uu5Var);
            }
            final cyf cyfVar = (cyf) objF;
            mx6 mx6Var = ((ome) e4aVarB.getValue()).c;
            mx6Var.getClass();
            Context context2 = (Context) uu5Var.k(l6gVar);
            Object objT3 = uu5Var.T();
            Object obj4 = objT3;
            if (objT3 == jy1Var3) {
                hc3 hc3VarB2 = jn4.B(uu5Var);
                uu5Var.t0(hc3VarB2);
                obj4 = hc3VarB2;
            }
            hc3 hc3Var2 = (hc3) obj4;
            Object objT4 = uu5Var.T();
            Object obj5 = objT4;
            if (objT4 == jy1Var3) {
                Context applicationContext = context2.getApplicationContext();
                applicationContext.getClass();
                dz1 dz1Var = new dz1(hc3Var2, applicationContext);
                uu5Var.t0(dz1Var);
                obj5 = dz1Var;
            }
            final dz1 dz1Var2 = (dz1) obj5;
            boolean zG = uu5Var.g(mx6Var);
            Object objT5 = uu5Var.T();
            Object obj6 = objT5;
            if (zG || objT5 == jy1Var3) {
                ArrayList arrayList = new ArrayList();
                Iterator<E> it = mx6Var.iterator();
                while (it.hasNext()) {
                    vl2.x0(arrayList, ((vke) it.next()).e());
                }
                Set setD1 = ql2.D1(arrayList);
                uu5Var.t0(setD1);
                obj6 = setD1;
            }
            Set set = (Set) obj6;
            boolean zI = uu5Var.i(set);
            Object objT6 = uu5Var.T();
            ja3 ja3Var2 = null;
            Object obj7 = objT6;
            if (zI || objT6 == jy1Var3) {
                p6 p6Var = new p6((byte) 8, ja3Var2, dz1Var2, set);
                uu5Var.t0(p6Var);
                obj7 = p6Var;
            }
            jn4.h((ut5) obj7, uu5Var, set);
            Object objT7 = uu5Var.T();
            Object obj8 = objT7;
            if (objT7 == jy1Var3) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                uu5Var.t0(linkedHashMap);
                obj8 = linkedHashMap;
            }
            final Map map = (Map) obj8;
            Object objT8 = uu5Var.T();
            Object obj9 = objT8;
            if (objT8 == jy1Var3) {
                mzf mzfVar2 = new mzf();
                uu5Var.t0(mzfVar2);
                obj9 = mzfVar2;
            }
            mzf mzfVar3 = (mzf) obj9;
            Object objT9 = uu5Var.T();
            Object obj10 = objT9;
            if (objT9 == jy1Var3) {
                f4b f4bVarB = tl8.B(Boolean.FALSE);
                uu5Var.t0(f4bVarB);
                obj10 = f4bVarB;
            }
            final e4a e4aVar3 = (e4a) obj10;
            Object objT10 = uu5Var.T();
            Object obj11 = objT10;
            if (objT10 == jy1Var3) {
                f4b f4bVarB2 = tl8.B(Boolean.FALSE);
                uu5Var.t0(f4bVarB2);
                obj11 = f4bVarB2;
            }
            final e4a e4aVar4 = (e4a) obj11;
            bch bchVar = (bch) uu5Var.k(lch.a);
            boolean zI2 = uu5Var.i(bchVar);
            Object objT11 = uu5Var.T();
            if (zI2 || objT11 == jy1Var3) {
                be2 be2Var = new be2(bchVar, null, (byte) 2);
                uu5Var.t0(be2Var);
                obj = be2Var;
            } else {
                obj = objT11;
            }
            jn4.h((ut5) obj, uu5Var, woi.a);
            Integer numValueOf = Integer.valueOf(((ome) e4aVarB.getValue()).d);
            Object obj12 = mzfVar3.get(Integer.valueOf(((ome) e4aVarB.getValue()).d));
            boolean zI3 = uu5Var.i(tmeVar) | uu5Var.g(e4aVarB);
            Object objT12 = uu5Var.T();
            if (zI3 || objT12 == jy1Var3) {
                obj2 = obj12;
                jy1Var = jy1Var3;
                rydVar = new ryd(tmeVar, mzfVar3, e4aVarB, null, (byte) 2);
                mzfVar = mzfVar3;
                ja3Var = null;
                uu5Var.t0(rydVar);
            } else {
                mzfVar = mzfVar3;
                obj2 = obj12;
                rydVar = objT12;
                ja3Var = null;
                jy1Var = jy1Var3;
            }
            jn4.i(numValueOf, obj2, (ut5) rydVar, uu5Var);
            k(dz1Var2, cyfVar, uu5Var, 48);
            boolean zG2 = uu5Var.g(context) | uu5Var.g(r20);
            Object objT13 = uu5Var.T();
            Object obj13 = objT13;
            if (zG2 || objT13 == jy1Var) {
                az1 az1Var = new az1(context, r20, cyfVar);
                uu5Var.t0(az1Var);
                obj13 = az1Var;
            }
            final az1 az1Var2 = (az1) obj13;
            boolean zI4 = uu5Var.i(map) | uu5Var.i(tmeVar);
            Object objT14 = uu5Var.T();
            Object obj14 = objT14;
            if (zI4 || objT14 == jy1Var) {
                c8 c8Var = new c8((byte) 21, ja3Var, map, tmeVar);
                uu5Var.t0(c8Var);
                obj14 = c8Var;
            }
            final gt5 gt5Var = (gt5) obj14;
            boolean zI5 = uu5Var.i(az1Var2) | uu5Var.i(gt5Var);
            Object objT15 = uu5Var.T();
            Object obj15 = objT15;
            if (zI5 || objT15 == jy1Var) {
                dme dmeVar = new dme(az1Var2, gt5Var, e4aVar3, (byte) 0);
                uu5Var.t0(dmeVar);
                obj15 = dmeVar;
            }
            et5 et5Var3 = (et5) obj15;
            Context context3 = (Context) uu5Var.k(st.b);
            Object objT16 = uu5Var.T();
            Object obj16 = objT16;
            if (objT16 == jy1Var) {
                f4b f4bVarB3 = tl8.B(new s1e((byte) 14));
                uu5Var.t0(f4bVarB3);
                obj16 = f4bVarB3;
            }
            e4a e4aVar5 = (e4a) obj16;
            pg pgVar = new pg((byte) 2);
            boolean zG3 = uu5Var.g(et5Var3);
            Object objT17 = uu5Var.T();
            Object obj17 = objT17;
            if (zG3 || objT17 == jy1Var) {
                hme hmeVar = new hme(et5Var3, e4aVar5, (byte) 0);
                uu5Var.t0(hmeVar);
                obj17 = hmeVar;
            }
            ti8 ti8VarA0 = qgl.a0(pgVar, (gt5) obj17, uu5Var);
            boolean zI6 = uu5Var.i(context3) | uu5Var.i(ti8VarA0) | uu5Var.g(et5Var3);
            Object objT18 = uu5Var.T();
            if (zI6 || objT18 == jy1Var) {
                objT18 = new gyb((Object) context3, (Object) ti8VarA0, (Object) et5Var3, (Object) e4aVar5, (byte) 9);
                uu5Var.t0(objT18);
            }
            final gt5 gt5Var2 = (gt5) objT18;
            final String strD0 = ual.d0(R.string.share_card_screen_save_permission, uu5Var);
            Object[] objArr = new Object[0];
            Object objT19 = uu5Var.T();
            Object obj18 = objT19;
            if (objT19 == jy1Var) {
                s1e s1eVar = new s1e((byte) 15);
                uu5Var.t0(s1eVar);
                obj18 = s1eVar;
            }
            final e4a e4aVar6 = (e4a) bf3.W(objArr, (et5) obj18, uu5Var, 48);
            Object[] objArr2 = new Object[0];
            Object objT20 = uu5Var.T();
            Object obj19 = objT20;
            if (objT20 == jy1Var) {
                s1e s1eVar2 = new s1e((byte) 16);
                uu5Var.t0(s1eVar2);
                obj19 = s1eVar2;
            }
            final e4a e4aVar7 = (e4a) bf3.W(objArr2, (et5) obj19, uu5Var, 48);
            Object objT21 = uu5Var.T();
            Object obj20 = objT21;
            if (objT21 == jy1Var) {
                c4b c4bVar = new c4b(0);
                uu5Var.t0(c4bVar);
                obj20 = c4bVar;
            }
            final c4b c4bVar2 = (c4b) obj20;
            Object objT22 = uu5Var.T();
            Object obj21 = objT22;
            if (objT22 == jy1Var) {
                f4b f4bVarB4 = tl8.B(Boolean.FALSE);
                uu5Var.t0(f4bVarB4);
                obj21 = f4bVarB4;
            }
            final e4a e4aVar8 = (e4a) obj21;
            Object objT23 = uu5Var.T();
            Object obj22 = objT23;
            if (objT23 == jy1Var) {
                f4b f4bVarB5 = tl8.B(Boolean.FALSE);
                uu5Var.t0(f4bVarB5);
                obj22 = f4bVarB5;
            }
            final e4a e4aVar9 = (e4a) obj22;
            final vke vkeVarC = ((ome) e4aVarB.getValue()).c();
            boolean z = (vkeVarC == null || dz1Var2.a(vkeVarC) || ((Boolean) e4aVar3.getValue()).booleanValue()) ? false : true;
            final ea6 ea6VarQ = n86.q(uu5Var);
            final long j = ((pl8) uu5Var.k(sl8.a)).a.F;
            ja3 ja3Var3 = null;
            final zz zzVarB = b00.b(((Boolean) e4aVar7.getValue()).booleanValue() ? 1.0f : 0.0f, g06.f(uu5Var) ? ayc.d0() : ayc.o0(380, 0, ol4.a, 2), "card-lift", null, uu5Var, 3072, 20);
            boolean zBooleanValue = ((Boolean) e4aVar7.getValue()).booleanValue();
            boolean zG4 = uu5Var.g(e4aVar7);
            Object objT24 = uu5Var.T();
            Object obj23 = objT24;
            if (zG4 || objT24 == jy1Var) {
                fme fmeVar = new fme(e4aVar7, (byte) 6);
                uu5Var.t0(fmeVar);
                obj23 = fmeVar;
            }
            d26.a(0, 0, (et5) obj23, uu5Var, zBooleanValue);
            e1g e1gVar = (e1g) uu5Var.k(x13.m);
            Boolean bool = (Boolean) e4aVar7.getValue();
            bool.getClass();
            boolean zG5 = uu5Var.g(e4aVar7) | uu5Var.g(e1gVar);
            Object objT25 = uu5Var.T();
            Object obj24 = objT25;
            if (zG5 || objT25 == jy1Var) {
                t6a t6aVar = new t6a((byte) 18, ja3Var3, e1gVar, e4aVar7);
                uu5Var.t0(t6aVar);
                obj24 = t6aVar;
            }
            jn4.h((ut5) obj24, uu5Var, bool);
            WeakHashMap weakHashMap = mak.w;
            final float fA = nal.c(e9e.j(uu5Var).c, uu5Var).a();
            pr9 pr9Var = pr9.q;
            sr9 sr9VarW = v76.w(ttf.d(pr9Var, 1.0f), j, qt.e);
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
            jy1 jy1Var4 = jy1Var;
            final boolean z2 = z;
            final mzf mzfVar4 = mzfVar;
            ick.c(n86.d.a(n86.m(ea6VarQ, uu5Var)), ul8.N(164620453, new ut5() { // from class: nme
                @Override // defpackage.ut5
                public final Object p(Object obj25, Object obj26) {
                    int i3;
                    uu5 uu5Var4 = (uu5) obj25;
                    int iIntValue = ((Integer) obj26).intValue();
                    if (uu5Var4.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                        pr9 pr9Var2 = pr9.q;
                        sr9 sr9VarD = ttf.d(pr9Var2, 1.0f);
                        final ea6 ea6Var = ea6VarQ;
                        tn1.a(0, uu5Var4, v76.w(n86.l(sr9VarD, ea6Var, 0.0f, uu5Var4), j, qt.e));
                        sr9 sr9VarD2 = ttf.d(pr9Var2, 1.0f);
                        final float f2 = fA;
                        final dz1 dz1Var3 = dz1Var2;
                        final Map map2 = map;
                        final tme tmeVar3 = tmeVar;
                        final zz zzVar = zzVarB;
                        final e4a e4aVar10 = e4aVar7;
                        final c4b c4bVar3 = c4bVar2;
                        final e4a e4aVar11 = e4aVarB;
                        final mzf mzfVar5 = mzfVar4;
                        final e4a e4aVar12 = e4aVar6;
                        final e4a e4aVar13 = e4aVar4;
                        qt.a(sr9VarD2, null, ul8.N(1912987003, new vt5() { // from class: eme
                            @Override // defpackage.vt5
                            public final Object g(Object obj27, Object obj28, Object obj29) {
                                ao1 ao1Var = (ao1) obj27;
                                uu5 uu5Var5 = (uu5) obj28;
                                int iIntValue2 = ((Integer) obj29).intValue();
                                ao1Var.getClass();
                                if ((iIntValue2 & 6) == 0) {
                                    iIntValue2 |= uu5Var5.g(ao1Var) ? 4 : 2;
                                }
                                if (uu5Var5.Y(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                    WeakHashMap weakHashMap2 = mak.w;
                                    float fD = nal.c(e9e.j(uu5Var5).f, uu5Var5).d() + 56.0f + 0.0f;
                                    float fA2 = nal.c(e9e.j(uu5Var5).e, uu5Var5).a();
                                    float f3 = 50.0f + fA2 + 0.0f + 24.0f + 0.0f;
                                    cf4 cf4Var = (cf4) zsk.r(new cf4((((ao1Var.b() - fD) + 0.0f) - f3) + 0.0f), new cf4(1.0f));
                                    float f4 = cf4Var.q;
                                    w04 w04Var = (w04) uu5Var5.k(x13.e);
                                    c4b c4bVar4 = c4bVar3;
                                    float fH0 = w04Var.h0(c4bVar4.h());
                                    cf4 cf4Var2 = new cf4(fA2 + 76.0f + 0.0f);
                                    float f5 = f2;
                                    float f6 = ((cf4) pv2.m0(cf4Var2, new cf4(f5 + 12.0f + 0.0f))).q;
                                    float f7 = ((cf4) zsk.x(new cf4((((((((ao1Var.b() - fD) + 0.0f) - f6) + 0.0f) - fH0) + 0.0f) - 12.0f) + 0.0f), new cf4(((cf4.b(f5, 0.0f) > 0 ? 0.55f : 0.5f) * f4) + 0.0f), cf4Var)).q;
                                    float f8 = f7 / f4;
                                    float f9 = (((f7 - f4) + 0.0f) / 2.0f) + 0.0f;
                                    e4a e4aVar14 = e4aVar11;
                                    ome omeVar = (ome) e4aVar14.getValue();
                                    tme tmeVar4 = tmeVar3;
                                    boolean zI7 = uu5Var5.i(tmeVar4);
                                    Object objT26 = uu5Var5.T();
                                    jy1 jy1Var5 = a13.a;
                                    if (zI7 || objT26 == jy1Var5) {
                                        objT26 = new l21(tmeVar4, (byte) 1);
                                        uu5Var5.t0(objT26);
                                    }
                                    gt5 gt5Var3 = (gt5) objT26;
                                    Object objT27 = uu5Var5.T();
                                    if (objT27 == jy1Var5) {
                                        objT27 = new e6e(mzfVar5, (byte) 1);
                                        uu5Var5.t0(objT27);
                                    }
                                    ut5 ut5Var = (ut5) objT27;
                                    pr9 pr9Var3 = pr9.q;
                                    sr9 sr9VarD3 = ttf.d(leg.J0(pr9Var3, 0.0f, fD, 0.0f, f3, 5), 1.0f);
                                    boolean zD = uu5Var5.d(f8);
                                    zz zzVar2 = zzVar;
                                    boolean zG6 = zD | uu5Var5.g(zzVar2) | uu5Var5.d(f9);
                                    Object objT28 = uu5Var5.T();
                                    if (zG6 || objT28 == jy1Var5) {
                                        objT28 = new jm1(f8, f9, zzVar2);
                                        uu5Var5.t0(objT28);
                                    }
                                    sr9 sr9VarZ = ick.Z(sr9VarD3, (gt5) objT28);
                                    Object objT29 = uu5Var5.T();
                                    if (objT29 == jy1Var5) {
                                        objT29 = tb2.h(uu5Var5);
                                    }
                                    c3a c3aVar = (c3a) objT29;
                                    e4a e4aVar15 = e4aVar10;
                                    boolean zBooleanValue2 = ((Boolean) e4aVar15.getValue()).booleanValue();
                                    boolean zG7 = uu5Var5.g(e4aVar15);
                                    Object objT30 = uu5Var5.T();
                                    if (zG7 || objT30 == jy1Var5) {
                                        objT30 = new fme(e4aVar15, (byte) 3);
                                        uu5Var5.t0(objT30);
                                    }
                                    q6e.f(24576, dz1Var3, gt5Var3, ut5Var, uu5Var5, ayc.p(sr9VarZ, c3aVar, null, zBooleanValue2, null, null, (et5) objT30, 24), omeVar, map2);
                                    boolean zBooleanValue3 = ((Boolean) e4aVar15.getValue()).booleanValue();
                                    float f10 = ((cf4) pv2.n0(new cf4(320.0f), new cf4((ao1Var.b() * 0.45f) + 0.0f))).q;
                                    Object objT31 = uu5Var5.T();
                                    if (objT31 == jy1Var5) {
                                        objT31 = new cj(c4bVar4, (byte) 8);
                                        uu5Var5.t0(objT31);
                                    }
                                    h6e.C(zBooleanValue3, ea6Var, f10, f6, (gt5) objT31, ao1Var.a(pr9Var3, xe8.B), ul8.N(-1837051329, new czb((Object) tmeVar4, (Object) e4aVar15, (Object) e4aVar12, (Object) e4aVar14, (Object) e4aVar13, (byte) 12), uu5Var5), uu5Var5, 1597440);
                                } else {
                                    uu5Var5.b0();
                                }
                                return woi.a;
                            }
                        }, uu5Var4), uu5Var4, 3078, 6);
                        boolean z3 = ((k0) ((ome) e4aVar11.getValue()).j).b() > 1;
                        int iB = ((k0) ((ome) e4aVar11.getValue()).c).b();
                        int i4 = ((ome) e4aVar11.getValue()).d;
                        vke vkeVar = vkeVarC;
                        String strD1 = null;
                        byte b2 = 3;
                        if (vkeVar == null) {
                            uu5Var4.i0(-641480561);
                        } else {
                            uu5Var4.i0(-713429582);
                            if (vkeVar instanceof rke) {
                                int iOrdinal = ((rke) vkeVar).f.ordinal();
                                if (iOrdinal == 0) {
                                    i3 = R.string.share_card_screen_design_classic;
                                } else if (iOrdinal == 1) {
                                    i3 = R.string.share_card_screen_design_poster;
                                } else if (iOrdinal == 2) {
                                    i3 = R.string.share_card_screen_design_cinema;
                                } else if (iOrdinal == 3) {
                                    i3 = R.string.share_card_screen_design_ticket;
                                } else if (iOrdinal == 4) {
                                    i3 = R.string.share_card_screen_design_quote;
                                } else {
                                    if (iOrdinal != 5) {
                                        qp3.c();
                                        return null;
                                    }
                                    i3 = R.string.share_card_screen_design_logo;
                                }
                            } else {
                                if (!(vkeVar instanceof lke)) {
                                    qp3.c();
                                    return null;
                                }
                                switch (((lke) vkeVar).f.ordinal()) {
                                    case 0:
                                        i3 = R.string.share_card_screen_design_tiles;
                                        break;
                                    case 1:
                                        i3 = R.string.share_card_screen_design_big_number;
                                        break;
                                    case 2:
                                        i3 = R.string.share_card_screen_design_year_in_days;
                                        break;
                                    case 3:
                                        i3 = R.string.share_card_screen_design_month;
                                        break;
                                    case 4:
                                        i3 = R.string.share_card_screen_design_lately;
                                        break;
                                    case 5:
                                        i3 = R.string.share_card_screen_design_receipt;
                                        break;
                                    case 6:
                                        i3 = R.string.share_card_screen_design_week;
                                        break;
                                    default:
                                        qp3.c();
                                        return null;
                                }
                            }
                            strD1 = ual.d0(i3, uu5Var4);
                        }
                        uu5Var4.r(false);
                        gt5 gt5Var3 = gt5Var2;
                        boolean zG6 = uu5Var4.g(gt5Var3);
                        hc3 hc3Var3 = hc3Var;
                        boolean zI7 = zG6 | uu5Var4.i(hc3Var3);
                        String str2 = strD0;
                        boolean zG7 = zI7 | uu5Var4.g(str2);
                        Object objT26 = uu5Var4.T();
                        jy1 jy1Var5 = a13.a;
                        if (zG7 || objT26 == jy1Var5) {
                            t01 t01Var = new t01((Object) gt5Var3, (Object) hc3Var3, (Object) cyfVar, (Object) str2, (byte) 16);
                            uu5Var4.t0(t01Var);
                            objT26 = t01Var;
                        }
                        et5 et5Var4 = (et5) objT26;
                        az1 az1Var3 = az1Var2;
                        boolean zI8 = uu5Var4.i(az1Var3);
                        gt5 gt5Var4 = gt5Var;
                        boolean zI9 = zI8 | uu5Var4.i(gt5Var4);
                        Object objT27 = uu5Var4.T();
                        if (zI9 || objT27 == jy1Var5) {
                            objT27 = new dme(az1Var3, gt5Var4, e4aVar3, (byte) 1);
                            uu5Var4.t0(objT27);
                        }
                        et5 et5Var5 = (et5) objT27;
                        Context context4 = context;
                        boolean zI10 = uu5Var4.i(context4);
                        Object objT28 = uu5Var4.T();
                        if (zI10 || objT28 == jy1Var5) {
                            objT28 = new r31(context4, b2);
                            uu5Var4.t0(objT28);
                        }
                        gt5 gt5Var5 = (gt5) objT28;
                        Object objT29 = uu5Var4.T();
                        if (objT29 == jy1Var5) {
                            objT29 = new atd(e4aVar8, (byte) 29);
                            uu5Var4.t0(objT29);
                        }
                        et5 et5Var6 = (et5) objT29;
                        Object objT30 = uu5Var4.T();
                        if (objT30 == jy1Var5) {
                            objT30 = new fme(e4aVar9, (byte) 0);
                            uu5Var4.t0(objT30);
                        }
                        rg1 rg1Var = xe8.v;
                        yn1 yn1Var = yn1.a;
                        h6e.B(ea6Var, z2, str, z3, iB, i4, strD1, et5Var, et5Var4, et5Var5, gt5Var5, et5Var6, (et5) objT30, yn1Var.a(pr9Var2, rg1Var), uu5Var4, 0);
                        boe boeVar = (boe) e4aVar12.getValue();
                        boolean zBooleanValue2 = ((Boolean) e4aVar10.getValue()).booleanValue();
                        boolean z4 = ((ome) e4aVar11.getValue()).a;
                        sr9 sr9VarJ0 = leg.J0(hoe.R(yn1Var.a(pr9Var2, xe8.B)), 0.0f, 0.0f, 0.0f, 12.0f, 7);
                        boolean zG8 = uu5Var4.g(e4aVar10) | uu5Var4.g(e4aVar12);
                        Object objT31 = uu5Var4.T();
                        if (zG8 || objT31 == jy1Var5) {
                            objT31 = new j15(e4aVar10, e4aVar12, (byte) 16);
                            uu5Var4.t0(objT31);
                        }
                        a7e.g0(boeVar, zBooleanValue2, z4, ea6Var, sr9VarJ0, (gt5) objT31, uu5Var4, 0);
                    } else {
                        uu5Var4.b0();
                    }
                    return woi.a;
                }
            }, uu5Var), uu5Var, 56);
            final byte b2 = 0;
            ick.b(cyfVar, leg.J0(hoe.R(yn1.a.a(pr9Var, xe8.B)), 0.0f, 0.0f, 0.0f, 74.0f, 7), uu5Var, 6, 0);
            final byte b3 = 1;
            uu5Var.r(true);
            if (((Boolean) e4aVar8.getValue()).booleanValue()) {
                uu5Var.i0(-1014013569);
                kb0 kb0Var = ((ome) e4aVarB.getValue()).g;
                kb0 kb0Var2 = ((ome) e4aVarB.getValue()).h;
                boolean zI7 = uu5Var.i(tmeVar);
                Object objT26 = uu5Var.T();
                jy1Var2 = jy1Var4;
                Object obj25 = objT26;
                if (zI7 || objT26 == jy1Var2) {
                    gt5 gt5Var3 = new gt5() { // from class: gme
                        @Override // defpackage.gt5
                        public final Object j(Object obj26) {
                            Object value;
                            zne zneVar;
                            byte b4 = b3;
                            woi woiVar = woi.a;
                            ja3 ja3Var4 = null;
                            e4a e4aVar10 = e4aVar8;
                            tme tmeVar3 = tmeVar;
                            switch (b4) {
                                case 0:
                                    String str2 = (String) obj26;
                                    e4aVar10.setValue(Boolean.FALSE);
                                    tmeVar3.getClass();
                                    tmeVar3.l(null, new bj9(str2, (byte) 26));
                                    Iterator it2 = ((ome) tmeVar3.j.q.getValue()).c.iterator();
                                    int i3 = 0;
                                    while (true) {
                                        if (it2.hasNext()) {
                                            vke vkeVar = (vke) it2.next();
                                            if (!(vkeVar instanceof rke) || ((rke) vkeVar).f != hdh.w) {
                                                i3++;
                                            }
                                        } else {
                                            i3 = -1;
                                        }
                                    }
                                    if (str2 != null && i3 >= 0) {
                                        tmeVar3.k(i3);
                                    }
                                    break;
                                default:
                                    kb0 kb0Var3 = (kb0) obj26;
                                    kb0Var3.getClass();
                                    e4aVar10.setValue(Boolean.FALSE);
                                    tmeVar3.getClass();
                                    n5g n5gVar = tmeVar3.i;
                                    do {
                                        value = n5gVar.getValue();
                                    } while (!n5gVar.i(value, ome.b((ome) value, false, null, 0, null, null, kb0Var3, null, null, null, null, false, false, false, null, false, false, false, false, false, false, null, null, null, null, null, null, null, false, false, false, null, null, false, null, false, false, null, null, null, null, null, null, false, null, false, -65, 16383)));
                                    i53.A(e9e.r(tmeVar3), null, null, new sbe((byte) 10, (ja3) null, tmeVar3, kb0Var3), 3);
                                    tmeVar3.i();
                                    wne wneVar = tmeVar3.b.a;
                                    if (wneVar != null && (zneVar = wneVar.b) != null) {
                                        p4g p4gVar = tmeVar3.s;
                                        if (p4gVar != null) {
                                            p4gVar.l(null);
                                        }
                                        tmeVar3.s = i53.A(e9e.r(tmeVar3), null, null, new sme(tmeVar3, zneVar, ja3Var4, (byte) 4), 3);
                                    }
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    uu5Var.t0(gt5Var3);
                    obj25 = gt5Var3;
                }
                gt5 gt5Var4 = (gt5) obj25;
                Object objT27 = uu5Var.T();
                Object obj26 = objT27;
                if (objT27 == jy1Var2) {
                    fme fmeVar2 = new fme(e4aVar8, (byte) 7);
                    uu5Var.t0(fmeVar2);
                    obj26 = fmeVar2;
                }
                a7e.C(kb0Var, kb0Var2, gt5Var4, (et5) obj26, uu5Var, 3072);
                uu5Var3 = uu5Var;
                uu5Var3.r(false);
            } else {
                uu5Var3 = uu5Var;
                jy1Var2 = jy1Var4;
                uu5Var3.i0(-1013732957);
                uu5Var3.r(false);
            }
            if (((Boolean) e4aVar9.getValue()).booleanValue()) {
                uu5Var3.i0(-1013703011);
                mx6 mx6Var2 = ((ome) e4aVarB.getValue()).j;
                deb debVar = ((ome) e4aVarB.getValue()).k;
                String str2 = ((ome) e4aVarB.getValue()).i;
                int i3 = (uu5Var3.g(e4aVarB) ? 1 : 0) | (uu5Var3.i(tmeVar) ? 1 : 0) | ((i2 & 7168) != 2048 ? (byte) 0 : (byte) 1);
                Object objT28 = uu5Var3.T();
                if (i3 != 0 || objT28 == jy1Var2) {
                    e4aVar2 = e4aVar9;
                    gyb gybVar = new gyb((Object) tmeVar, (Object) et5Var2, (Object) e4aVar2, (Object) e4aVarB, (byte) 10);
                    tmeVar2 = tmeVar;
                    e4aVar = e4aVarB;
                    uu5Var3.t0(gybVar);
                    objT28 = gybVar;
                } else {
                    e4aVar = e4aVarB;
                    e4aVar2 = e4aVar9;
                    tmeVar2 = tmeVar;
                }
                gt5 gt5Var5 = (gt5) objT28;
                Object objT29 = uu5Var3.T();
                if (objT29 == jy1Var2) {
                    objT29 = new atd(e4aVar2, (byte) 27);
                    uu5Var3.t0(objT29);
                }
                uu5 uu5Var4 = uu5Var3;
                a7e.A(mx6Var2, debVar, str2, gt5Var5, (et5) objT29, uu5Var4, 24576);
                uu5Var2 = uu5Var4;
                uu5Var2.r(false);
            } else {
                e4aVar = e4aVarB;
                uu5Var2 = uu5Var3;
                tmeVar2 = tmeVar;
                uu5Var2.i0(-1013358973);
                uu5Var2.r(false);
            }
            String str3 = ((ome) e4aVar.getValue()).F;
            if (!((Boolean) e4aVar4.getValue()).booleanValue() || str3 == null) {
                uu5Var2.i0(-1012693341);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(-1013266097);
                String str4 = ((ome) e4aVar.getValue()).G;
                Object objT30 = uu5Var2.T();
                if (objT30 == jy1Var2) {
                    objT30 = new atd(e4aVar4, (byte) 28);
                    uu5Var2.t0(objT30);
                }
                et5 et5Var4 = (et5) objT30;
                boolean zI8 = uu5Var2.i(tmeVar2);
                Object objT31 = uu5Var2.T();
                if (zI8 || objT31 == jy1Var2) {
                    objT31 = new gt5() { // from class: gme
                        @Override // defpackage.gt5
                        public final Object j(Object obj27) {
                            Object value;
                            zne zneVar;
                            byte b4 = b2;
                            woi woiVar = woi.a;
                            ja3 ja3Var4 = null;
                            e4a e4aVar10 = e4aVar4;
                            tme tmeVar3 = tmeVar2;
                            switch (b4) {
                                case 0:
                                    String str5 = (String) obj27;
                                    e4aVar10.setValue(Boolean.FALSE);
                                    tmeVar3.getClass();
                                    tmeVar3.l(null, new bj9(str5, (byte) 26));
                                    Iterator it2 = ((ome) tmeVar3.j.q.getValue()).c.iterator();
                                    int i4 = 0;
                                    while (true) {
                                        if (it2.hasNext()) {
                                            vke vkeVar = (vke) it2.next();
                                            if (!(vkeVar instanceof rke) || ((rke) vkeVar).f != hdh.w) {
                                                i4++;
                                            }
                                        } else {
                                            i4 = -1;
                                        }
                                    }
                                    if (str5 != null && i4 >= 0) {
                                        tmeVar3.k(i4);
                                    }
                                    break;
                                default:
                                    kb0 kb0Var3 = (kb0) obj27;
                                    kb0Var3.getClass();
                                    e4aVar10.setValue(Boolean.FALSE);
                                    tmeVar3.getClass();
                                    n5g n5gVar = tmeVar3.i;
                                    do {
                                        value = n5gVar.getValue();
                                    } while (!n5gVar.i(value, ome.b((ome) value, false, null, 0, null, null, kb0Var3, null, null, null, null, false, false, false, null, false, false, false, false, false, false, null, null, null, null, null, null, null, false, false, false, null, null, false, null, false, false, null, null, null, null, null, null, false, null, false, -65, 16383)));
                                    i53.A(e9e.r(tmeVar3), null, null, new sbe((byte) 10, (ja3) null, tmeVar3, kb0Var3), 3);
                                    tmeVar3.i();
                                    wne wneVar = tmeVar3.b.a;
                                    if (wneVar != null && (zneVar = wneVar.b) != null) {
                                        p4g p4gVar = tmeVar3.s;
                                        if (p4gVar != null) {
                                            p4gVar.l(null);
                                        }
                                        tmeVar3.s = i53.A(e9e.r(tmeVar3), null, null, new sme(tmeVar3, zneVar, ja3Var4, (byte) 4), 3);
                                    }
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    uu5Var2.t0(objT31);
                }
                a7e.K(str3, str4, et5Var4, (gt5) objT31, uu5Var2, 384);
                uu5Var2.r(false);
            }
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ied((byte) 7, i, tmeVar, str, et5Var, et5Var2, false);
        }
    }

    public static final wch A0(ech echVar, boolean z, boolean z2, Set set, uu5 uu5Var, int i, int i2) {
        boolean z3 = true;
        boolean z4 = (i2 & 2) != 0 ? true : z;
        boolean z5 = (i2 & 4) != 0 ? true : z2;
        ja3 ja3Var = null;
        Object obj = (i2 & 8) != 0 ? null : set;
        Object objT = uu5Var.T();
        Object obj2 = a13.a;
        if (objT == obj2) {
            objT = new wch();
            uu5Var.t0(objT);
        }
        wch wchVar = (wch) objT;
        bch bchVar = (bch) uu5Var.k(lch.a);
        Boolean bool = (Boolean) ((et5) uu5Var.k(lch.c)).b();
        boolean zBooleanValue = bool.booleanValue();
        int i3 = 0;
        if ((((i & 7168) ^ 3072) <= 2048 || !uu5Var.g(obj)) && (i & 3072) != 2048) {
            z3 = false;
        }
        Object objT2 = uu5Var.T();
        if (z3 || objT2 == obj2) {
            if (obj == null) {
                List list = ych.a;
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : list) {
                    if (((ybh) obj3).b == echVar) {
                        arrayList.add(obj3);
                    }
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                int size = arrayList.size();
                while (i3 < size) {
                    Object obj4 = arrayList.get(i3);
                    i3++;
                    linkedHashSet.add(((ybh) obj4).a);
                }
                obj = linkedHashSet;
            }
            uu5Var.t0(obj);
            objT2 = obj;
        }
        Set set2 = (Set) objT2;
        boolean zG = uu5Var.g(bchVar);
        Object objT3 = uu5Var.T();
        if (zG || objT3 == obj2) {
            objT3 = bchVar != null ? bchVar.g : o5g.a(null);
            uu5Var.t0(objT3);
        }
        e4a e4aVarB = zsk.B((l5g) objT3, uu5Var);
        mpi mpiVar = (mpi) uu5Var.k(jpi.a);
        boolean zG2 = uu5Var.g(mpiVar);
        Object objT4 = uu5Var.T();
        if (zG2 || objT4 == obj2) {
            objT4 = mpiVar != null ? mpiVar.d : o5g.a(null);
            uu5Var.t0(objT4);
        }
        e4a e4aVarB2 = zsk.B((l5g) objT4, uu5Var);
        Object[] objArr = {(ybh) e4aVarB.getValue(), Boolean.valueOf(z4), bool, Boolean.valueOf(z5), (m9) e4aVarB2.getValue()};
        boolean zG3 = uu5Var.g(e4aVarB) | uu5Var.h(z5) | uu5Var.g(e4aVarB2) | uu5Var.i(set2) | uu5Var.h(z4) | uu5Var.h(zBooleanValue);
        Object objT5 = uu5Var.T();
        if (zG3 || objT5 == obj2) {
            Object vchVar = new vch(wchVar, z4, zBooleanValue, e4aVarB, z5, set2, e4aVarB2, null);
            uu5Var.t0(vchVar);
            objT5 = vchVar;
        }
        jn4.l(objArr, (ut5) objT5, uu5Var);
        Object value = wchVar.b.t.getValue();
        Object value2 = wchVar.b.u.getValue();
        Object objT6 = uu5Var.T();
        if (objT6 == obj2) {
            objT6 = new tf1(wchVar, ja3Var, (byte) 19);
            uu5Var.t0(objT6);
        }
        jn4.i(value, value2, (ut5) objT6, uu5Var);
        return wchVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v9 */
    public static final void B(final ea6 ea6Var, boolean z, final String str, final boolean z2, final int i, final int i2, final String str2, final et5 et5Var, final et5 et5Var2, et5 et5Var3, final gt5 gt5Var, final et5 et5Var4, final et5 et5Var5, final sr9 sr9Var, uu5 uu5Var, final int i3) {
        et5 et5Var6;
        boolean z3;
        uu5 uu5Var2;
        ?? r3;
        uu5 uu5Var3 = uu5Var;
        uu5Var3.k0(1857142438);
        int i4 = i3 | (uu5Var3.g(ea6Var) ? 4 : 2) | (uu5Var3.h(z) ? 32 : 16) | (uu5Var3.g(str) ? 256 : 128) | (uu5Var3.h(z2) ? 2048 : 1024) | (uu5Var3.e(i) ? 16384 : 8192) | (uu5Var3.e(i2) ? 131072 : 65536) | (uu5Var3.g(str2) ? 1048576 : 524288) | (uu5Var3.i(et5Var) ? 8388608 : 4194304) | (uu5Var3.i(et5Var2) ? 67108864 : 33554432) | (uu5Var3.i(et5Var3) ? 536870912 : 268435456);
        if (uu5Var3.Y(i4 & 1, ((i4 & 306783379) == 306783378 && (((432 | (uu5Var3.i(gt5Var) ? (char) 4 : (char) 2)) | (uu5Var3.g(sr9Var) ? (char) 2048 : (char) 1024)) & 1171) == 1170) ? false : true)) {
            sr9 sr9VarH0 = leg.H0(ttf.h(hoe.X(ttf.f(sr9Var, 1.0f)), 56.0f), 8.0f, 0.0f, 2);
            rg1 rg1Var = xe8.u;
            wa9 wa9VarC = tn1.c(rg1Var, false);
            int iHashCode = Long.hashCode(uu5Var3.U);
            scb scbVarM = uu5Var3.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var3, sr9VarH0);
            u03.d.getClass();
            uu5Var3.m0();
            boolean z4 = uu5Var3.T;
            et5 et5Var7 = ci7.l0;
            if (z4) {
                uu5Var3.l(et5Var7);
            } else {
                uu5Var3.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var3, wa9VarC);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var3, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var3, numValueOf);
            tl8.K(uu5Var3);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var3, sr9VarF0);
            jw6 jw6VarF0 = cz1.f0();
            String strD0 = ual.d0(R.string.close, uu5Var3);
            rg1 rg1Var2 = xe8.x;
            yn1 yn1Var = yn1.a;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarA = yn1Var.a(pr9Var, rg1Var2);
            int i5 = (i4 << 6) & 896;
            int i6 = i4 >> 12;
            h(jw6VarF0, strD0, ea6Var, et5Var, sr9VarA, uu5Var, i5 | (i6 & 7168), 0);
            sr9 sr9VarA2 = yn1Var.a(pr9Var, xe8.y);
            bo2 bo2VarA = zn2.a(new ee0(6.0f, true, new ds()), xe8.H, uu5Var, 54);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarA2);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(et5Var7);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, bo2VarA);
            tl8.P(e00Var2, uu5Var, scbVarM2);
            tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF1);
            if (i > 1) {
                uu5Var.i0(-2047575193);
                q(i, i2, uu5Var, i6 & 126);
                r3 = 0;
            } else {
                r3 = 0;
                uu5Var.i0(949706328);
            }
            uu5Var.r(r3);
            if (str2 == null) {
                uu5Var.i0(949731778);
            } else {
                uu5Var.i0(949731779);
                g(r3, uu5Var, str2);
            }
            uu5Var.r(r3);
            uu5Var.r(true);
            sr9 sr9VarA3 = yn1Var.a(pr9Var, xe8.z);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var, 48);
            int iHashCode3 = Long.hashCode(uu5Var.U);
            scb scbVarM3 = uu5Var.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var, sr9VarA3);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(et5Var7);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, xhdVarA);
            tl8.P(e00Var2, uu5Var, scbVarM3);
            tb2.x(iHashCode3, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF2);
            Object objT = uu5Var.T();
            Object obj = a13.a;
            if (objT == obj) {
                objT = tl8.B(Boolean.FALSE);
                uu5Var.t0(objT);
            }
            e4a e4aVar = (e4a) objT;
            wa9 wa9VarC2 = tn1.c(rg1Var, false);
            int iHashCode4 = Long.hashCode(uu5Var.U);
            scb scbVarM4 = uu5Var.m();
            sr9 sr9VarF3 = v7h.f0(uu5Var, pr9Var);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(et5Var7);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, wa9VarC2);
            tl8.P(e00Var2, uu5Var, scbVarM4);
            tb2.x(iHashCode4, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF3);
            jw6 jw6VarF = wj7.F();
            String strD1 = ual.d0(R.string.more_options, uu5Var);
            Object objT2 = uu5Var.T();
            if (objT2 == obj) {
                objT2 = new fme(e4aVar, (byte) 1);
                uu5Var.t0(objT2);
            }
            h(jw6VarF, strD1, ea6Var, (et5) objT2, null, uu5Var, i5 | 3072, 16);
            boolean zBooleanValue = ((Boolean) e4aVar.getValue()).booleanValue();
            Object objT3 = uu5Var.T();
            if (objT3 == obj) {
                objT3 = new fme(e4aVar, (byte) 2);
                uu5Var.t0(objT3);
            }
            z3 = z;
            uu5 uu5Var4 = uu5Var;
            cz1.e(zBooleanValue, (et5) objT3, null, 0L, ul8.N(901329281, new hc5(z, et5Var2, str, gt5Var, et5Var4, z2, et5Var5, e4aVar), uu5Var), uu5Var4, 24624);
            uu5Var4.r(true);
            et5Var6 = et5Var3;
            z(((i4 >> 3) & 14) | ((i4 >> 24) & 112), et5Var6, uu5Var4, z3);
            uu5Var4.r(true);
            uu5Var4.r(true);
            uu5Var2 = uu5Var4;
        } else {
            et5Var6 = et5Var3;
            z3 = z;
            uu5Var3.b0();
            uu5Var2 = uu5Var3;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            final boolean z5 = z3;
            final et5 et5Var8 = et5Var6;
            f0dVarW.d = new ut5(z5, str, z2, i, i2, str2, et5Var, et5Var2, et5Var8, gt5Var, et5Var4, et5Var5, sr9Var, i3) { // from class: ime
                public final /* synthetic */ et5 A;
                public final /* synthetic */ et5 B;
                public final /* synthetic */ gt5 C;
                public final /* synthetic */ et5 D;
                public final /* synthetic */ et5 E;
                public final /* synthetic */ sr9 F;
                public final /* synthetic */ boolean t;
                public final /* synthetic */ String u;
                public final /* synthetic */ boolean v;
                public final /* synthetic */ int w;
                public final /* synthetic */ int x;
                public final /* synthetic */ String y;
                public final /* synthetic */ et5 z;

                @Override // defpackage.ut5
                public final Object p(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iK = nal.K(1);
                    h6e.B(this.q, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, (uu5) obj2, iK);
                    return woi.a;
                }
            };
        }
    }

    public static final mx6 B0(dab dabVar, mx6 mx6Var, zu5 zu5Var) {
        mx6Var.getClass();
        zu5Var.getClass();
        if (dabVar.a.contains(zu5Var)) {
            return dabVar.b ? ayc.h0(ql2.q1(mx6Var, 1)) : mx6Var;
        }
        return dvf.t;
    }

    public static final void C(final boolean z, final ea6 ea6Var, final float f2, final float f3, final gt5 gt5Var, final sr9 sr9Var, final cz2 cz2Var, uu5 uu5Var, final int i) {
        wr4 wr4VarA;
        h15 h15VarA;
        uu5Var.k0(1505864935);
        int i2 = i | (uu5Var.h(z) ? 4 : 2) | (uu5Var.g(ea6Var) ? 32 : 16) | (uu5Var.d(f2) ? 256 : 128) | (uu5Var.d(f3) ? 2048 : 1024) | (uu5Var.g(sr9Var) ? 131072 : 65536);
        if (uu5Var.Y(i2 & 1, (599187 & i2) != 599186)) {
            boolean zF = g06.f(uu5Var);
            final cn2 cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
            tji tjiVarO0 = ayc.o0(260, 0, ol4.a, 2);
            jy1 jy1Var = a13.a;
            if (zF) {
                uu5Var.i0(-267760757);
                uu5Var.r(false);
                wr4VarA = wr4.b;
            } else {
                uu5Var.i0(-267760382);
                wr4 wr4VarF = qr4.f(ayc.o0(260, 0, null, 6), 0.0f, 2);
                Object objT = uu5Var.T();
                if (objT == jy1Var) {
                    objT = new kge((byte) 26);
                    uu5Var.t0(objT);
                }
                wr4VarA = wr4VarF.a(qr4.n(tjiVarO0, (gt5) objT));
                uu5Var.r(false);
            }
            wr4 wr4Var = wr4VarA;
            if (zF) {
                uu5Var.i0(-267757045);
                uu5Var.r(false);
                h15VarA = h15.b;
            } else {
                uu5Var.i0(-267756664);
                h15 h15VarG = qr4.g(ayc.o0(130, 0, null, 6), 0.0f, 2);
                Object objT2 = uu5Var.T();
                if (objT2 == jy1Var) {
                    objT2 = new kge((byte) 27);
                    uu5Var.t0(objT2);
                }
                h15VarA = h15VarG.a(qr4.q(tjiVarO0, (gt5) objT2));
                uu5Var.r(false);
            }
            ul8.d(z, sr9Var, wr4Var, h15VarA, null, ul8.N(-1024251121, new vt5() { // from class: kme
                @Override // defpackage.vt5
                public final Object g(Object obj, Object obj2, Object obj3) {
                    uu5 uu5Var2 = (uu5) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    ((u20) obj).getClass();
                    if (uu5Var2.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                        sr9 sr9VarF = ttf.f(ttf.v(leg.J0(pr9.q, 12.0f, 0.0f, 12.0f, f3, 2), 0.0f, 480.0f, 1), 1.0f);
                        gt5 gt5Var2 = gt5Var;
                        boolean zG = uu5Var2.g(gt5Var2);
                        Object objT3 = uu5Var2.T();
                        if (zG || objT3 == a13.a) {
                            objT3 = new n9c(gt5Var2, (byte) 15);
                            uu5Var2.t0(objT3);
                        }
                        sr9 sr9VarG = dtk.g(ttf.j(d77.k(sr9VarF, (gt5) objT3), 0.0f, f2, 1), khd.b(26.0f));
                        cn2 cn2Var2 = cn2Var;
                        sr9 sr9VarK = n86.k(sr9VarG, ea6Var, true, 26.0f, cn2Var2.G, cn2Var2.B, uu5Var2, 3456);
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
                        fk2.t(0, cz2Var, uu5Var2, true);
                    } else {
                        uu5Var2.b0();
                    }
                    return woi.a;
                }
            }, uu5Var), uu5Var, (i2 & 14) | 196608 | ((i2 >> 12) & 112), 16);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(z, ea6Var, f2, f3, gt5Var, sr9Var, cz2Var, i) { // from class: lme
                public final /* synthetic */ boolean q;
                public final /* synthetic */ ea6 t;
                public final /* synthetic */ float u;
                public final /* synthetic */ float v;
                public final /* synthetic */ gt5 w;
                public final /* synthetic */ sr9 x;
                public final /* synthetic */ cz2 y;

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(1597441);
                    h6e.C(this.q, this.t, this.u, this.v, this.w, this.x, this.y, (uu5) obj, iK);
                    return woi.a;
                }
            };
        }
    }

    public static final cte C0(qh9 qh9Var) {
        String str = qh9Var.a;
        String str2 = qh9Var.c;
        Integer num = qh9Var.d;
        String str3 = qh9Var.e;
        String str4 = qh9Var.f;
        String str5 = qh9Var.g;
        Integer num2 = null;
        ea8 ea8Var = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        mp4 mp4Var = mp4.q;
        return new cte(str, str2, num, str3, str4, str5, bn1.P(str5), qh9Var.h, num2, qh9Var.k, ea8Var, str6, str7, str8, qh9Var.n, mp4Var, qh9Var.i, null, null, null, null, mp4Var, qh9Var.l, null, null, null, null, null, null, null, qh9Var.j, null, null, null, null, null, null, -2147344384, 31);
    }

    public static final void D(final bwf bwfVar, final List list, final ml7 ml7Var, final ea6 ea6Var, final float f2, final et5 et5Var, final et5 et5Var2, final gt5 gt5Var, final gt5 gt5Var2, final gt5 gt5Var3, final gt5 gt5Var4, final et5 et5Var3, uu5 uu5Var, final int i) {
        int i2;
        ml7 ml7Var2;
        ea6 ea6Var2;
        float f3;
        gt5 gt5Var5;
        gt5 gt5Var6;
        uu5Var.k0(-1946840208);
        if ((i & 6) == 0) {
            i2 = (uu5Var.i(bwfVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? uu5Var.g(list) : uu5Var.i(list) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            ml7Var2 = ml7Var;
            i2 |= uu5Var.g(ml7Var2) ? 256 : 128;
        } else {
            ml7Var2 = ml7Var;
        }
        if ((i & 3072) == 0) {
            ea6Var2 = ea6Var;
            i2 |= uu5Var.g(ea6Var2) ? 2048 : 1024;
        } else {
            ea6Var2 = ea6Var;
        }
        if ((i & 24576) == 0) {
            f3 = f2;
            i2 |= uu5Var.d(f3) ? 16384 : 8192;
        } else {
            f3 = f2;
        }
        if ((196608 & i) == 0) {
            i2 |= uu5Var.i(et5Var) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= uu5Var.i(et5Var2) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            gt5Var5 = gt5Var;
            i2 |= uu5Var.i(gt5Var5) ? 8388608 : 4194304;
        } else {
            gt5Var5 = gt5Var;
        }
        if ((100663296 & i) == 0) {
            i2 |= uu5Var.i(gt5Var2) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            gt5Var6 = gt5Var3;
            i2 |= uu5Var.i(gt5Var6) ? 536870912 : 268435456;
        } else {
            gt5Var6 = gt5Var3;
        }
        if (!uu5Var.Y(i2 & 1, (306783379 & i2) != 306783378)) {
            uu5Var.b0();
        } else if (bwfVar.i) {
            uu5Var.i0(922185939);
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
            r4c.a(null, 0L, 0.0f, 0L, 0, 0.0f, uu5Var, 0, 63);
            uu5Var.r(true);
            uu5Var.r(false);
        } else {
            if (bwfVar.p) {
                uu5Var.i0(922368436);
                boolean z = (i2 & 458752) == 131072;
                Object objT = uu5Var.T();
                if (z || objT == a13.a) {
                    objT = new dk1(et5Var, null, (byte) 5);
                    uu5Var.t0(objT);
                }
                jn4.h((ut5) objT, uu5Var, woi.a);
                uu5Var.r(false);
            } else if (bwfVar.o) {
                uu5Var.i0(922458460);
                c(0, uu5Var, ual.d0(R.string.smart_list_cant_open, uu5Var));
                uu5Var.r(false);
            } else if (bwfVar.n) {
                uu5Var.i0(1692328216);
                G(et5Var2, uu5Var, (i2 >> 18) & 14);
                uu5Var.r(false);
            } else {
                uu5Var.i0(1692330446);
                int i3 = 65534 & i2;
                int i4 = i2 >> 6;
                H(bwfVar, list, ml7Var2, ea6Var2, f3, gt5Var5, gt5Var2, gt5Var6, gt5Var4, et5Var3, uu5Var, i3 | (458752 & i4) | (3670016 & i4) | (i4 & 29360128) | 905969664);
                uu5Var.r(false);
            }
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: vvf
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(i | 1);
                    h6e.D(bwfVar, list, ml7Var, ea6Var, f2, et5Var, et5Var2, gt5Var, gt5Var2, gt5Var3, gt5Var4, et5Var3, (uu5) obj, iK);
                    return woi.a;
                }
            };
        }
    }

    public static final wag D0(yhc yhcVar, ntb ntbVar, hqb hqbVar, String str, zi8 zi8Var, rag ragVar) {
        ntbVar.getClass();
        JSONObject jSONObject = yhcVar.c;
        String strOptString = jSONObject.optString("orderId");
        if (TextUtils.isEmpty(strOptString)) {
            strOptString = null;
        }
        ArrayList arrayListE = yhcVar.e();
        long jOptLong = jSONObject.optLong("purchaseTime");
        String strC = yhcVar.c();
        strC.getClass();
        return new wag(strOptString, arrayListE, ntbVar, jOptLong, strC, fcb.X(yhcVar.b()), Boolean.valueOf(jSONObject.optBoolean("autoRenewing")), yhcVar.b, new JSONObject(yhcVar.a), hqbVar, null, ijc.GOOGLE_PURCHASE, null, str, zi8Var, ragVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v14 */
    /* JADX WARN: Type inference failed for: r15v15, types: [int] */
    /* JADX WARN: Type inference failed for: r15v20 */
    public static final void E(hwf hwfVar, et5 et5Var, gt5 gt5Var, gt5 gt5Var2, gt5 gt5Var3, qnc qncVar, fj3 fj3Var, uu5 uu5Var, int i) {
        et5 et5Var2;
        qnc qncVar2;
        fj3 fj3Var2;
        uu5 uu5Var2;
        int i2;
        qnc qncVar3;
        int i3;
        fj3 fj3Var3;
        uu5 uu5Var3;
        String strValueOf;
        boolean z;
        Object[] objArr;
        byte b2;
        boolean z2;
        boolean z3;
        cz2 cz2Var;
        e00 e00Var;
        e00 e00Var2;
        Object obj;
        e00 e00Var3;
        za7 za7Var;
        e4a e4aVar;
        e4a e4aVar2;
        e4a e4aVar3;
        boolean z4;
        Object obj2;
        uu5 uu5Var4;
        jy1 jy1Var;
        boolean z5;
        uu5 uu5Var5;
        fj3 fj3Var4;
        qnc qncVar4;
        boolean z6;
        ?? r15;
        Object obj3;
        e4a e4aVar4;
        uu5 uu5Var6 = uu5Var;
        hwfVar.getClass();
        et5Var.getClass();
        gt5Var.getClass();
        gt5Var2.getClass();
        uu5Var6.k0(1739190003);
        int i4 = i | (uu5Var6.i(hwfVar) ? 4 : 2) | (uu5Var6.i(et5Var) ? 32 : 16) | (uu5Var6.i(gt5Var) ? 256 : 128) | (uu5Var6.i(gt5Var2) ? 2048 : 1024) | (uu5Var6.i(gt5Var3) ? 16384 : 8192) | 589824;
        if (uu5Var6.Y(i4 & 1, (599187 & i4) != 599186)) {
            uu5Var6.d0();
            if ((i & 1) == 0 || uu5Var6.D()) {
                wzi wziVarA = zl9.a(uu5Var6);
                zk4 zk4Var = zl9.a;
                uu5 uu5Var7 = uu5Var6;
                i2 = 0;
                qncVar3 = (qnc) d26.R(r1d.a(qnc.class), wziVarA, null, (szi) uu5Var6.k(zk4Var), v76.I(wziVarA), uu5Var7);
                wzi wziVarA2 = zl9.a(uu5Var7);
                i3 = i4 & (-4128769);
                fj3Var3 = (fj3) d26.R(r1d.a(fj3.class), wziVarA2, null, (szi) uu5Var7.k(zk4Var), v76.I(wziVarA2), uu5Var7);
                uu5Var3 = uu5Var7;
            } else {
                uu5Var6.b0();
                i3 = i4 & (-4128769);
                qncVar3 = qncVar;
                fj3Var3 = fj3Var;
                uu5Var3 = uu5Var6;
                i2 = 0;
            }
            int i5 = i3;
            uu5Var3.s();
            e4a e4aVarB = zsk.B(hwfVar.g, uu5Var3);
            ml7 ml7VarA = pl7.a(i2, 3, uu5Var3);
            whc whcVarO0 = leg.O0(uu5Var3);
            Object objT = uu5Var3.T();
            jy1 jy1Var2 = a13.a;
            if (objT == jy1Var2) {
                objT = tl8.B(Boolean.FALSE);
                uu5Var3.t0(objT);
            }
            e4a e4aVar5 = (e4a) objT;
            Object objT2 = uu5Var3.T();
            if (objT2 == jy1Var2) {
                objT2 = tl8.B(Boolean.FALSE);
                uu5Var3.t0(objT2);
            }
            e4a e4aVar6 = (e4a) objT2;
            Object objT3 = uu5Var3.T();
            if (objT3 == jy1Var2) {
                objT3 = tl8.B(Boolean.FALSE);
                uu5Var3.t0(objT3);
            }
            e4a e4aVar7 = (e4a) objT3;
            Object objT4 = uu5Var3.T();
            if (objT4 == jy1Var2) {
                objT4 = tl8.B(null);
                uu5Var3.t0(objT4);
            }
            e4a e4aVar8 = (e4a) objT4;
            Object objT5 = uu5Var3.T();
            if (objT5 == jy1Var2) {
                objT5 = tl8.B(null);
                uu5Var3.t0(objT5);
            }
            e4a e4aVar9 = (e4a) objT5;
            of9 of9Var = (of9) uu5Var3.k(pf9.a);
            bwf bwfVar = (bwf) e4aVarB.getValue();
            boolean zIsEmpty = bwfVar.q.isEmpty();
            List list = bwfVar.h;
            if (!zIsEmpty) {
                ArrayList arrayList = new ArrayList();
                for (Object obj4 : list) {
                    e4a e4aVar10 = e4aVar8;
                    vwf vwfVar = (vwf) obj4;
                    e4a e4aVar11 = e4aVar9;
                    deb debVar = bwfVar.q;
                    if (vwfVar instanceof twf) {
                        strValueOf = String.valueOf(((twf) vwfVar).a.c.a);
                        z = true;
                    } else if (!(vwfVar instanceof uwf)) {
                        qp3.c();
                        return;
                    } else {
                        strValueOf = String.valueOf(((uwf) vwfVar).a.c.a);
                        z = false;
                    }
                    if (!s6e.L(of9Var, strValueOf, z, debVar)) {
                        arrayList.add(obj4);
                    }
                    e4aVar8 = e4aVar10;
                    e4aVar9 = e4aVar11;
                    i2 = 0;
                }
                list = arrayList;
            }
            e4a e4aVar12 = e4aVar8;
            e4a e4aVar13 = e4aVar9;
            Object[] objArr2 = new Object[i2];
            boolean zI = uu5Var3.i(hwfVar);
            Object objT6 = uu5Var3.T();
            if (zI || objT6 == jy1Var2) {
                objArr = objArr2;
                b2 = 2;
                ogb ogbVar = new ogb(0, hwfVar, hwf.class, "loadMore", "loadMore()V", 0, (byte) 19);
                uu5Var3.t0(ogbVar);
                objT6 = ogbVar;
            } else {
                objArr = objArr2;
                b2 = 2;
            }
            v76.f(ml7VarA, 9, objArr, null, (et5) ((fu5) objT6), uu5Var3, 48, 8);
            boolean zBooleanValue = ((Boolean) uu5Var3.k(n86.a)).booleanValue();
            ea6 ea6VarQ = n86.q(uu5Var3);
            float fD = 0.0f;
            if (zBooleanValue) {
                uu5Var3.i0(619362113);
                WeakHashMap weakHashMap = mak.w;
                fD = 0.0f + nal.c(e9e.j(uu5Var3).f, uu5Var3).d() + 56.0f;
                z2 = false;
            } else {
                z2 = false;
                uu5Var3.i0(619364789);
            }
            uu5Var3.r(z2);
            float f2 = fD;
            Object objT7 = uu5Var3.T();
            if (objT7 == jy1Var2) {
                objT7 = gzf.a(new rk7(ml7VarA, b2));
                uu5Var3.t0(objT7);
            }
            cz2 cz2VarN = ul8.N(-1647480789, new pg0(et5Var, (d5g) objT7, e4aVarB, e4aVar6, e4aVar7, e4aVar5), uu5Var3);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarD = ttf.d(pr9Var, 1.0f);
            rg1 rg1Var = xe8.u;
            wa9 wa9VarC = tn1.c(rg1Var, false);
            int iHashCode = Long.hashCode(uu5Var3.U);
            scb scbVarM = uu5Var3.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var3, sr9VarD);
            u03.d.getClass();
            uu5Var3.m0();
            boolean z7 = uu5Var3.T;
            za7 za7Var2 = ci7.l0;
            if (z7) {
                uu5Var3.l(za7Var2);
            } else {
                uu5Var3.w0();
            }
            e00 e00Var4 = akd.y;
            tl8.P(e00Var4, uu5Var3, wa9VarC);
            e00 e00Var5 = akd.x;
            tl8.P(e00Var5, uu5Var3, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var6 = akd.z;
            tl8.P(e00Var6, uu5Var3, numValueOf);
            tl8.K(uu5Var3);
            e00 e00Var7 = akd.w;
            tl8.P(e00Var7, uu5Var3, sr9VarF0);
            yn1 yn1Var = yn1.a;
            List list2 = list;
            tn1.a(0, uu5Var3, v76.w(n86.l(yn1Var.b(pr9Var), ea6VarQ, -2.0f, uu5Var3), ((pl8) uu5Var3.k(sl8.a)).a.n, qt.e));
            sr9 sr9VarD2 = ttf.d(pr9Var, 1.0f);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var3, 0);
            int iHashCode2 = Long.hashCode(uu5Var3.U);
            scb scbVarM2 = uu5Var3.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var3, sr9VarD2);
            uu5Var3.m0();
            if (uu5Var3.T) {
                uu5Var3.l(za7Var2);
            } else {
                uu5Var3.w0();
            }
            tl8.P(e00Var4, uu5Var3, bo2VarA);
            tl8.P(e00Var5, uu5Var3, scbVarM2);
            tb2.x(iHashCode2, uu5Var3, e00Var6, uu5Var3);
            tl8.P(e00Var7, uu5Var3, sr9VarF1);
            if (zBooleanValue) {
                z3 = false;
                uu5Var3.i0(-1052433549);
            } else {
                bvc.r(uu5Var3, 381692279, 6, cz2VarN, uu5Var3);
                z3 = false;
            }
            uu5Var3.r(z3);
            sr9 sr9VarF = ttf.f(new xj7(1.0f, true), 1.0f);
            boolean z8 = ((bwf) e4aVarB.getValue()).k;
            boolean zI2 = uu5Var3.i(hwfVar);
            Object objT8 = uu5Var3.T();
            if (zI2 || objT8 == jy1Var2) {
                cz2Var = cz2VarN;
                e00Var = e00Var7;
                e00Var2 = e00Var6;
                obj = hwfVar;
                e00Var3 = e00Var5;
                za7Var = za7Var2;
                ogb ogbVar2 = new ogb(0, obj, hwf.class, "refresh", "refresh()V", 0, (byte) 20);
                uu5Var3.t0(ogbVar2);
                objT8 = ogbVar2;
            } else {
                cz2Var = cz2VarN;
                e00Var = e00Var7;
                e00Var2 = e00Var6;
                za7Var = za7Var2;
                obj = hwfVar;
                e00Var3 = e00Var5;
            }
            sr9 sr9VarN0 = leg.N0(sr9VarF, z8, whcVarO0, false, (et5) ((fu5) objT8), 12);
            wa9 wa9VarC2 = tn1.c(r22, false);
            int iHashCode3 = Long.hashCode(uu5Var3.U);
            scb scbVarM3 = uu5Var3.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var3, sr9VarN0);
            uu5Var3.m0();
            if (uu5Var3.T) {
                uu5Var3.l(za7Var);
            } else {
                uu5Var3.w0();
            }
            tl8.P(e00Var4, uu5Var3, wa9VarC2);
            tl8.P(e00Var3, uu5Var3, scbVarM3);
            tb2.x(iHashCode3, uu5Var3, e00Var2, uu5Var3);
            tl8.P(e00Var, uu5Var3, sr9VarF2);
            bwf bwfVar2 = (bwf) e4aVarB.getValue();
            boolean zI3 = uu5Var3.i(obj);
            Object objT9 = uu5Var3.T();
            if (zI3 || objT9 == jy1Var2) {
                ogb ogbVar3 = new ogb(0, obj, hwf.class, "refresh", "refresh()V", 0, (byte) 21);
                uu5Var3.t0(ogbVar3);
                objT9 = ogbVar3;
            }
            et5 et5Var3 = (et5) ((fu5) objT9);
            Object objT10 = uu5Var3.T();
            if (objT10 == jy1Var2) {
                e4aVar = e4aVar12;
                objT10 = new axe(e4aVar, (byte) 3);
                uu5Var3.t0(objT10);
            } else {
                e4aVar = e4aVar12;
            }
            gt5 gt5Var4 = (gt5) objT10;
            Object objT11 = uu5Var3.T();
            if (objT11 == jy1Var2) {
                e4aVar2 = e4aVar13;
                objT11 = new axe(e4aVar2, (byte) 4);
                uu5Var3.t0(objT11);
            } else {
                e4aVar2 = r13;
            }
            gt5 gt5Var5 = (gt5) objT11;
            Object objT12 = uu5Var3.T();
            if (objT12 == jy1Var2) {
                e4aVar3 = e4aVar7;
                objT12 = new fme(e4aVar3, (byte) 24);
                uu5Var3.t0(objT12);
            } else {
                e4aVar3 = r24;
            }
            int i6 = i5 << 15;
            e4a e4aVar14 = e4aVar;
            e4a e4aVar15 = e4aVar3;
            e00 e00Var8 = e00Var;
            e00 e00Var9 = e00Var3;
            e00 e00Var10 = e00Var2;
            uu5 uu5Var8 = uu5Var3;
            e4a e4aVar16 = e4aVar2;
            D(bwfVar2, list2, ml7VarA, ea6VarQ, f2, et5Var, et5Var3, gt5Var, gt5Var2, gt5Var4, gt5Var5, (et5) objT12, uu5Var8, ((i5 << 12) & 458752) | 805306368 | (i6 & 29360128) | (i6 & 234881024));
            et5Var2 = et5Var;
            sr9 sr9VarJ0 = leg.J0(yn1Var.a(pr9Var, xe8.v), 0.0f, f2, 0.0f, 0.0f, 13);
            wa9 wa9VarC3 = tn1.c(rg1Var, false);
            int iHashCode4 = Long.hashCode(uu5Var8.U);
            scb scbVarM4 = uu5Var8.m();
            sr9 sr9VarF3 = v7h.f0(uu5Var8, sr9VarJ0);
            uu5Var8.m0();
            if (uu5Var8.T) {
                uu5Var8.l(za7Var);
            } else {
                uu5Var8.w0();
            }
            tl8.P(e00Var4, uu5Var8, wa9VarC3);
            tl8.P(e00Var9, uu5Var8, scbVarM4);
            tb2.x(iHashCode4, uu5Var8, e00Var10, uu5Var8);
            tl8.P(e00Var8, uu5Var8, sr9VarF3);
            mhc.a.a(whcVarO0, ((bwf) e4aVarB.getValue()).k, null, 0L, 0L, 0.0f, uu5Var, 1572864, 60);
            lra.x(uu5Var, true, true, true);
            if (zBooleanValue) {
                uu5Var.i0(-1460474641);
                m26.e(ea6VarQ, ml7VarA, cz2Var, uu5Var, 384);
                z4 = false;
            } else {
                z4 = false;
                uu5Var.i0(1969978281);
            }
            uu5Var.r(z4);
            uu5Var.r(true);
            if (((Boolean) e4aVar5.getValue()).booleanValue()) {
                uu5Var.i0(2023125706);
                String str = ((bwf) e4aVarB.getValue()).b;
                Object objT13 = uu5Var.T();
                jy1Var = jy1Var2;
                if (objT13 == jy1Var) {
                    e4aVar4 = e4aVar5;
                    objT13 = new fme(e4aVar4, (byte) 25);
                    uu5Var.t0(objT13);
                } else {
                    e4aVar4 = e4aVar5;
                }
                et5 et5Var4 = (et5) objT13;
                obj2 = hwfVar;
                boolean zI4 = uu5Var.i(obj2) | ((i5 & 112) == 32);
                Object objT14 = uu5Var.T();
                if (zI4 || objT14 == jy1Var) {
                    objT14 = new etd(obj2, (Object) e4aVar4, et5Var2, (byte) 11);
                    uu5Var.t0(objT14);
                }
                jz1.j(str, false, et5Var4, (et5) objT14, null, uu5Var, 432);
                uu5Var4 = uu5Var;
                uu5Var4.r(false);
            } else {
                obj2 = hwfVar;
                uu5Var4 = uu5Var;
                jy1Var = jy1Var2;
                uu5Var4.i0(2023438031);
                uu5Var4.r(false);
            }
            axf axfVar = ((bwf) e4aVarB.getValue()).g;
            if (axfVar == null || !((Boolean) e4aVar15.getValue()).booleanValue()) {
                axfVar = null;
            }
            if (axfVar == null) {
                uu5Var4.i0(2023483879);
                uu5Var4.r(false);
            } else {
                uu5Var4.i0(2023483880);
                Object objT15 = uu5Var4.T();
                if (objT15 == jy1Var) {
                    objT15 = new fme(e4aVar15, (byte) 16);
                    uu5Var4.t0(objT15);
                }
                z6e.w(axfVar, (et5) objT15, uu5Var4, 48);
                uu5Var4.r(false);
            }
            if (((Boolean) e4aVar6.getValue()).booleanValue()) {
                uu5Var4.i0(2023617490);
                deb debVar2 = ((bwf) e4aVarB.getValue()).q;
                boolean zI5 = uu5Var4.i(obj2);
                Object objT16 = uu5Var4.T();
                if (zI5 || objT16 == jy1Var) {
                    obj3 = obj2;
                    kne kneVar = new kne(1, obj3, hwf.class, "toggleStatusFilter", "toggleStatusFilter(Lcom/cinopsys/movieshows/ui/components/common/StatusHideFilter;)V", 0, (byte) 9);
                    uu5Var4.t0(kneVar);
                    objT16 = kneVar;
                } else {
                    obj3 = obj2;
                }
                gt5 gt5Var6 = (gt5) ((fu5) objT16);
                boolean zI6 = uu5Var4.i(obj3);
                Object objT17 = uu5Var4.T();
                if (zI6 || objT17 == jy1Var) {
                    ogb ogbVar4 = new ogb(0, obj3, hwf.class, "clearStatusFilters", "clearStatusFilters()V", 0, (byte) 22);
                    uu5Var4.t0(ogbVar4);
                    objT17 = ogbVar4;
                }
                et5 et5Var5 = (et5) ((fu5) objT17);
                Object objT18 = uu5Var4.T();
                if (objT18 == jy1Var) {
                    objT18 = new fme(e4aVar6, (byte) 17);
                    uu5Var4.t0(objT18);
                }
                uu5 uu5Var9 = uu5Var4;
                s6e.m(debVar2, gt5Var6, et5Var5, (et5) objT18, uu5Var9, 3072);
                uu5 uu5Var10 = uu5Var9;
                z5 = false;
                uu5Var10.r(false);
                uu5Var5 = uu5Var10;
            } else {
                uu5 uu5Var11 = uu5Var4;
                z5 = false;
                uu5Var11.i0(2023860623);
                uu5Var11.r(false);
                uu5Var5 = uu5Var11;
            }
            l1i l1iVar = (l1i) e4aVar14.getValue();
            if (l1iVar == null) {
                uu5Var5.i0(2023890816);
                uu5Var5.r(z5);
                z6 = z5;
                fj3Var4 = fj3Var3;
                qncVar4 = qncVar3;
            } else {
                uu5Var5.i0(2023890817);
                Object objT19 = uu5Var5.T();
                if (objT19 == jy1Var) {
                    objT19 = new fme(e4aVar14, (byte) 15);
                    uu5Var5.t0(objT19);
                }
                fj3Var4 = fj3Var3;
                qncVar4 = qncVar3;
                roc.b(l1iVar, qncVar4, (et5) objT19, gt5Var3, fj3Var4, uu5Var5, 384 | (i5 & 57344), 72);
                z6 = false;
                uu5Var5.r(false);
            }
            hai haiVar = (hai) e4aVar16.getValue();
            if (haiVar == null) {
                uu5Var5.i0(2024179364);
                uu5Var5.r(z6);
                r15 = z6;
            } else {
                uu5Var5.i0(2024179365);
                Object objT20 = uu5Var5.T();
                if (objT20 == jy1Var) {
                    objT20 = new fme(e4aVar16, (byte) 21);
                    uu5Var5.t0(objT20);
                }
                roc.c(haiVar, qncVar4, (et5) objT20, gt5Var3, fj3Var4, uu5Var5, 384 | ((i5 << 3) & 458752));
                r15 = 0;
                uu5Var5.r(false);
            }
            tl8.b(fj3Var4, uu5Var5, r15);
            qncVar2 = qncVar4;
            fj3Var2 = fj3Var4;
            uu5Var2 = uu5Var5;
        } else {
            et5Var2 = et5Var;
            uu5Var6.b0();
            qncVar2 = qncVar;
            fj3Var2 = fj3Var;
            uu5Var2 = uu5Var6;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new t34(hwfVar, et5Var2, gt5Var, gt5Var2, gt5Var3, qncVar2, fj3Var2, i);
        }
    }

    public static final wag E0(yhc yhcVar, wic wicVar) {
        return D0(yhcVar, wicVar.a, wicVar.b, wicVar.c, wicVar.e, wicVar.d);
    }

    public static final void F(boolean z, String str, String str2, final boolean z2, final boolean z3, final boolean z4, final et5 et5Var, final et5 et5Var2, et5 et5Var3, final et5 et5Var4, sr9 sr9Var, uu5 uu5Var, int i) {
        sr9 sr9Var2;
        uu5Var.k0(-324122944);
        int i2 = i | (uu5Var.h(z) ? 4 : 2) | (uu5Var.g(str) ? 32 : 16) | (uu5Var.g(str2) ? 256 : 128) | (uu5Var.h(z2) ? 2048 : 1024) | (uu5Var.h(z3) ? 16384 : 8192) | (uu5Var.h(z4) ? 131072 : 65536) | (uu5Var.i(et5Var3) ? 67108864 : 33554432);
        if (uu5Var.Y(i2 & 1, (306783379 & i2) != 306783378)) {
            WeakHashMap weakHashMap = mak.w;
            float fD = nal.c(e9e.j(uu5Var).f, uu5Var).d();
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                objT = tl8.B(Boolean.FALSE);
                uu5Var.t0(objT);
            }
            final e4a e4aVar = (e4a) objT;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarH0 = leg.H0(ttf.h(leg.J0(ttf.f(pr9Var, 1.0f), 0.0f, fD, 0.0f, 0.0f, 13), 56.0f), 4.0f, 0.0f, 2);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var, 48);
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
            tl8.P(akd.y, uu5Var, xhdVarA);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            m26.g((i2 >> 24) & 14, 2, et5Var3, uu5Var, null, ual.d0(R.string.cd_back, uu5Var));
            if (z) {
                uu5Var.i0(-1781177999);
                if (1.0f <= 0.0d) {
                    h17.a("invalid weight; must be greater than zero");
                }
                J(str, str2, leg.H0(new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 8.0f, 0.0f, 2), uu5Var, (i2 >> 3) & 126);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-1780934680);
                if (1.0f <= 0.0d) {
                    h17.a("invalid weight; must be greater than zero");
                }
                ayc.k(uu5Var, new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true));
                uu5Var.r(false);
            }
            m26.f(null, ul8.N(366308138, new vt5() { // from class: yvf
                @Override // defpackage.vt5
                public final Object g(Object obj, Object obj2, Object obj3) {
                    uu5 uu5Var2 = (uu5) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    ((yhd) obj).getClass();
                    if (uu5Var2.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                        rg1 rg1Var = xe8.u;
                        wa9 wa9VarC = tn1.c(rg1Var, false);
                        int iHashCode2 = Long.hashCode(uu5Var2.U);
                        scb scbVarM2 = uu5Var2.m();
                        pr9 pr9Var2 = pr9.q;
                        sr9 sr9VarF1 = v7h.f0(uu5Var2, pr9Var2);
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
                        tl8.P(e00Var2, uu5Var2, scbVarM2);
                        Integer numValueOf = Integer.valueOf(iHashCode2);
                        e00 e00Var3 = akd.z;
                        tl8.P(e00Var3, uu5Var2, numValueOf);
                        tl8.K(uu5Var2);
                        e00 e00Var4 = akd.w;
                        tl8.P(e00Var4, uu5Var2, sr9VarF1);
                        boolean z6 = z4;
                        ick.g(et5Var, null, false, null, null, null, ul8.N(817763790, new x10((byte) 26, z6), uu5Var2), uu5Var2, 1572864, 62);
                        if (z6) {
                            uu5Var2.i0(7310126);
                            tn1.a(0, uu5Var2, v76.w(dtk.g(ttf.p(leg.J0(yn1.a.a(pr9Var2, xe8.w), 0.0f, 10.0f, 10.0f, 0.0f, 9), 8.0f), khd.a), ((pl8) uu5Var2.k(sl8.a)).a.a, qt.e));
                            uu5Var2.r(false);
                        } else {
                            uu5Var2.i0(7682994);
                            uu5Var2.r(false);
                        }
                        uu5Var2.r(true);
                        boolean z7 = z2;
                        boolean z8 = z3;
                        if (z7 || z8) {
                            uu5Var2.i0(-825201611);
                            wa9 wa9VarC2 = tn1.c(rg1Var, false);
                            int iHashCode3 = Long.hashCode(uu5Var2.U);
                            scb scbVarM3 = uu5Var2.m();
                            sr9 sr9VarF2 = v7h.f0(uu5Var2, pr9Var2);
                            uu5Var2.m0();
                            if (uu5Var2.T) {
                                uu5Var2.l(za7Var);
                            } else {
                                uu5Var2.w0();
                            }
                            tl8.P(e00Var, uu5Var2, wa9VarC2);
                            tl8.P(e00Var2, uu5Var2, scbVarM3);
                            tb2.x(iHashCode3, uu5Var2, e00Var3, uu5Var2);
                            tl8.P(e00Var4, uu5Var2, sr9VarF2);
                            Object objT2 = uu5Var2.T();
                            e4a e4aVar2 = e4aVar;
                            jy1 jy1Var = a13.a;
                            if (objT2 == jy1Var) {
                                objT2 = new fme(e4aVar2, (byte) 22);
                                uu5Var2.t0(objT2);
                            }
                            ick.g((et5) objT2, null, false, null, null, null, wpa.q0, uu5Var2, 1572870, 62);
                            boolean zBooleanValue = ((Boolean) e4aVar2.getValue()).booleanValue();
                            Object objT3 = uu5Var2.T();
                            if (objT3 == jy1Var) {
                                objT3 = new fme(e4aVar2, (byte) 23);
                                uu5Var2.t0(objT3);
                            }
                            cz1.e(zBooleanValue, (et5) objT3, null, 0L, ul8.N(-441915360, new lt2(z8, et5Var2, z7, et5Var4, e4aVar2), uu5Var2), uu5Var2, 24624);
                            uu5Var2.r(true);
                            uu5Var2.r(false);
                        } else {
                            uu5Var2.i0(-823261352);
                            uu5Var2.r(false);
                        }
                    } else {
                        uu5Var2.b0();
                    }
                    return woi.a;
                }
            }, uu5Var), uu5Var, 48, 1);
            uu5Var.r(true);
            sr9Var2 = pr9Var;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new zvf(z, str, str2, z2, z3, z4, et5Var, et5Var2, et5Var3, et5Var4, sr9Var2, i);
        }
    }

    public static final void F0(gi giVar, long j, long j2, long j3, boolean z) {
        f4b f4bVar = (f4b) giVar.c;
        f4b f4bVar2 = (f4b) giVar.b;
        f4b f4bVar3 = (f4b) giVar.d;
        f4b f4bVar4 = (f4b) giVar.a;
        if (!rma.c(((rma) f4bVar.getValue()).a, j3) || !ysf.a(((ysf) f4bVar4.getValue()).a, j) || z) {
            f4bVar4.setValue(new ysf(j));
            bjb.w(j3, (f4b) giVar.c);
            if (z) {
                bjb.w(rma.h(rma.h(j2, j3), rma.h(((rma) f4bVar3.getValue()).a, ((rma) f4bVar2.getValue()).a)), f4bVar2);
            }
        }
        bjb.w(rma.h(j2, j3), f4bVar3);
    }

    public static final void G(et5 et5Var, uu5 uu5Var, int i) {
        int i2;
        et5 et5Var2 = et5Var;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(285691131);
        if ((i & 6) == 0) {
            i2 = i | (uu5Var2.i(et5Var2) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (uu5Var2.Y(i2 & 1, (i2 & 3) != 2)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF0 = leg.F0(ttf.d(pr9Var, 1.0f), 32.0f);
            wa9 wa9VarC = tn1.c(xe8.y, false);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarF0);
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
            tl8.P(e00Var, uu5Var2, wa9VarC);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF1);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.H, uu5Var2, 48);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var2, pr9Var);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, bo2VarA);
            tl8.P(e00Var2, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF2);
            String strD0 = ual.d0(R.string.error_generic, uu5Var2);
            zk4 zk4Var = sl8.a;
            r4h.b(strD0, null, ((pl8) uu5Var2.k(zk4Var)).a.w, null, 0L, null, null, 0L, null, new xyg(3), 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.j, uu5Var, 0, 0, 130042);
            uu5Var2 = uu5Var;
            ayc.k(uu5Var2, ttf.h(pr9Var, 16.0f));
            et5Var2 = et5Var;
            rpe.j(et5Var2, null, false, null, null, null, null, null, null, wpa.o0, uu5Var2, (i2 & 14) | 805306368, 510);
            uu5Var2.r(true);
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new fz0(et5Var2, i, (byte) 3);
        }
    }

    public static final void H(final bwf bwfVar, final List list, final ml7 ml7Var, final ea6 ea6Var, final float f2, final gt5 gt5Var, final gt5 gt5Var2, final gt5 gt5Var3, final gt5 gt5Var4, final et5 et5Var, uu5 uu5Var, final int i) {
        int i2;
        uu5Var.k0(-1357608359);
        if ((i & 6) == 0) {
            i2 = (uu5Var.i(bwfVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? uu5Var.g(list) : uu5Var.i(list) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.g(ml7Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var.g(ea6Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= uu5Var.d(f2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= uu5Var.i(gt5Var) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= uu5Var.i(gt5Var2) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= uu5Var.i(gt5Var3) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= uu5Var.i(gt5Var4) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i2 |= uu5Var.i(et5Var) ? 536870912 : 268435456;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 306783379) != 306783378)) {
            final a6a a6aVar = (a6a) uu5Var.k(rh9.a);
            final int iE = v8k.e(uu5Var);
            v56 v56Var = new v56(iE);
            int i3 = i2;
            sr9 sr9VarL = n86.l(ttf.d(pr9.q, 1.0f), ea6Var, 0.0f, uu5Var);
            s1b s1bVar = new s1b(12.0f, 12.0f + f2 + 0.0f, 12.0f, 12.0f);
            ee0 ee0Var = new ee0(8.0f, true, new ds());
            ee0 ee0Var2 = new ee0(12.0f, true, new ds());
            boolean zE = uu5Var.e(iE) | uu5Var.i(bwfVar) | ((i3 & 1879048192) == 536870912) | ((i3 & 112) == 32 || ((i3 & 64) != 0 && uu5Var.i(list))) | uu5Var.i(a6aVar) | ((i3 & 458752) == 131072) | ((i3 & 29360128) == 8388608) | ((i3 & 3670016) == 1048576) | ((i3 & 234881024) == 67108864);
            Object objT = uu5Var.T();
            if (zE || objT == a13.a) {
                Object obj = new gt5() { // from class: wvf
                    @Override // defpackage.gt5
                    public final Object j(Object obj2) {
                        nk7 nk7Var = (nk7) obj2;
                        nk7Var.getClass();
                        int i4 = iE;
                        r0f r0fVar = new r0f(i4, (byte) 1);
                        bwf bwfVar2 = bwfVar;
                        et5 et5Var2 = et5Var;
                        List list2 = list;
                        nk7.s0(nk7Var, "hero", r0fVar, new cz2(-998327124, true, new dne(bwfVar2, et5Var2, list2, (byte) 2)), 4);
                        byte b2 = 5;
                        if (bwfVar2.c || list2.isEmpty()) {
                            nk7.s0(nk7Var, "message", new r0f(i4, (byte) 2), new cz2(-2134981049, true, new old(bwfVar2, b2)), 4);
                        }
                        n6f n6fVar = new n6f((byte) 17);
                        nk7Var.t0(list2.size(), new pyd(n6fVar, list2, (byte) 11), null, new jne(list2, (byte) 2), new cz2(-1117249557, true, new ag0(list2, (Object) a6aVar, (Object) gt5Var, (Object) gt5Var3, (Object) gt5Var2, (Object) gt5Var4, (byte) 9)));
                        if (bwfVar2.j) {
                            nk7.s0(nk7Var, null, new r0f(i4, (byte) 3), wpa.p0, 5);
                        }
                        return woi.a;
                    }
                };
                uu5Var.t0(obj);
                objT = obj;
            }
            jn4.n(v56Var, sr9VarL, ml7Var, s1bVar, ee0Var2, ee0Var, null, false, null, null, (gt5) objT, uu5Var, (i3 & 896) | 1769472, 1936);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: xvf
                @Override // defpackage.ut5
                public final Object p(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    h6e.H(bwfVar, list, ml7Var, ea6Var, f2, gt5Var, gt5Var2, gt5Var3, gt5Var4, et5Var, (uu5) obj2, nal.K(i | 1));
                    return woi.a;
                }
            };
        }
    }

    public static final void I(String str, int i, ywf ywfVar, String str2, int i2, et5 et5Var, List list, sr9 sr9Var, uu5 uu5Var, int i3) {
        sr9 sr9Var2;
        e00 e00Var;
        pr9 pr9Var;
        int i4;
        boolean z;
        boolean z2;
        uu5 uu5Var2 = uu5Var;
        e00 e00Var2 = akd.w;
        e00 e00Var3 = akd.z;
        e00 e00Var4 = akd.x;
        e00 e00Var5 = akd.y;
        uu5Var2.k0(-1085311445);
        int i5 = i3 | (uu5Var2.g(str) ? 4 : 2) | (uu5Var2.e(i) ? 32 : 16) | (uu5Var2.e(ywfVar.ordinal()) ? 256 : 128) | (uu5Var2.g(str2) ? 2048 : 1024) | (uu5Var2.e(i2) ? 16384 : 8192) | (uu5Var2.i(et5Var) ? 131072 : 65536) | (uu5Var2.g(list) ? 1048576 : 524288) | 12582912;
        if (uu5Var2.Y(i5 & 1, (i5 & 4793491) != 4793490)) {
            long j = ((pl8) uu5Var2.k(sl8.a)).a.s;
            pr9 pr9Var2 = pr9.q;
            sr9 sr9VarH0 = leg.H0(ttf.f(pr9Var2, 1.0f), 0.0f, 8.0f, 1);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarH0);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z3 = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z3) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var5, uu5Var2, bo2VarA);
            tl8.P(e00Var4, uu5Var2, scbVarM);
            tb2.x(iHashCode, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var2, uu5Var2, sr9VarF0);
            if (list.isEmpty()) {
                e00Var = e00Var5;
                pr9Var = pr9Var2;
                uu5Var2.i0(-1942017055);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(-1942492750);
                sr9 sr9VarH = ttf.h(ttf.f(pr9Var2, 1.0f), 140.0f);
                wa9 wa9VarC = tn1.c(xe8.y, false);
                int iHashCode2 = Long.hashCode(uu5Var2.U);
                scb scbVarM2 = uu5Var2.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarH);
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(za7Var);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(e00Var5, uu5Var2, wa9VarC);
                tl8.P(e00Var4, uu5Var2, scbVarM2);
                tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
                tl8.P(e00Var2, uu5Var2, sr9VarF1);
                uu5Var2.i0(-1555384478);
                ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    qb6 qb6Var = (qb6) it.next();
                    arrayList.add(e77.R(qb6Var.a, qb6Var.b, qb6Var.c, qb6Var.d, uu5Var2, 0));
                    pr9Var2 = pr9Var2;
                    it = it;
                    e00Var5 = e00Var5;
                }
                e00Var = e00Var5;
                pr9Var = pr9Var2;
                uu5Var2.r(false);
                wj7.o(arrayList, null, uu5Var2, 0);
                b3.t(uu5Var2, true, pr9Var, 16.0f, uu5Var2);
                uu5Var2.r(false);
            }
            zk4 zk4Var = sl8.a;
            pr9 pr9Var3 = pr9Var;
            e00 e00Var6 = e00Var;
            r4h.b(str, leg.H0(pr9Var, 4.0f, 0.0f, 2), ((pl8) uu5Var2.k(zk4Var)).a.q, null, 0L, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, t5h.a(((pl8) uu5Var2.k(zk4Var)).b.g, 0L, 0L, po5.A, null, 0L, null, 0L, null, null, 0, 16777211), uu5Var, (i5 & 14) | 48, 24960, 110584);
            ayc.k(uu5Var, ttf.h(pr9Var3, 4.0f));
            uu5Var.i0(491557126);
            StringBuilder sb = new StringBuilder();
            if (i > 0) {
                uu5Var.i0(1906980554);
                sb.append(ez1.H(i, (i5 >> 3) & 14, uu5Var));
                sb.append(" · ");
                uu5Var.r(false);
            } else {
                uu5Var.i0(1907083381);
                uu5Var.r(false);
            }
            int iOrdinal = ywfVar.ordinal();
            if (iOrdinal == 0) {
                i4 = R.string.list_privacy_private;
            } else if (iOrdinal == 1) {
                i4 = R.string.list_privacy_friends;
            } else {
                if (iOrdinal != 2) {
                    qp3.c();
                    return;
                }
                i4 = R.string.list_privacy_public;
            }
            sb.append(ual.d0(i4, uu5Var));
            String string = sb.toString();
            uu5Var.r(false);
            r4h.b(string, leg.H0(pr9Var3, 4.0f, 0.0f, 2), j, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.l, uu5Var, 48, 0, 131064);
            if (xcg.X0(str2)) {
                uu5Var2 = uu5Var;
                z = true;
                uu5Var2.i0(-1939529119);
                uu5Var2.r(false);
            } else {
                bvc.p(2.0f, -1941122457, uu5Var, uu5Var, pr9Var3);
                qg1 qg1Var = xe8.E;
                sr9 sr9VarG0 = leg.G0(et5Var != null ? ayc.q(b3.g(8.0f, 8.0f, 8.0f, 8.0f, pr9Var3), false, null, null, et5Var, 15) : pr9Var3, 4.0f, 2.0f);
                xhd xhdVarA = uhd.a(jn4.a, qg1Var, uu5Var, 48);
                int iHashCode3 = Long.hashCode(uu5Var.U);
                scb scbVarM3 = uu5Var.m();
                sr9 sr9VarF2 = v7h.f0(uu5Var, sr9VarG0);
                u03.d.getClass();
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(za7Var);
                } else {
                    uu5Var.w0();
                }
                tl8.P(e00Var6, uu5Var, xhdVarA);
                tl8.P(e00Var4, uu5Var, scbVarM3);
                tb2.x(iHashCode3, uu5Var, e00Var3, uu5Var);
                tl8.P(e00Var2, uu5Var, sr9VarF2);
                r4h.b(str2, new xj7(1.0f, false), j, null, 0L, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, ((pl8) uu5Var.k(zk4Var)).b.l, uu5Var, (i5 >> 9) & 14, 24960, 110584);
                uu5Var2 = uu5Var;
                if (i2 > 0) {
                    uu5Var2.i0(-1466202009);
                    r4h.b(ual.e0(R.string.smart_list_summary_more, new Object[]{Integer.valueOf(i2)}, uu5Var2), leg.J0(pr9Var3, 6.0f, 0.0f, 0.0f, 0.0f, 14), ((hc2) uu5Var2.k(p6h.g)).i, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.l, uu5Var, 48, 0, 131064);
                    uu5Var2 = uu5Var;
                    uu5Var2.r(false);
                } else {
                    uu5Var2.i0(-1465872789);
                    uu5Var2.r(false);
                }
                if (et5Var != null) {
                    uu5Var2.i0(-1465797676);
                    rs6.a(lt4.H(), ual.d0(R.string.smart_list_recipe_title, uu5Var2), ttf.p(pr9Var3, 18.0f), j, uu5Var2, 384, 0);
                    z2 = false;
                    uu5Var2.r(false);
                } else {
                    z2 = false;
                    uu5Var2.i0(-1465480949);
                    uu5Var2.r(false);
                }
                z = true;
                uu5Var2.r(true);
                uu5Var2.r(z2);
            }
            uu5Var2.r(z);
            sr9Var2 = pr9Var3;
        } else {
            uu5Var2.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new qi5(str, i, ywfVar, str2, i2, et5Var, list, sr9Var2, i3);
        }
    }

    public static final void J(String str, String str2, sr9 sr9Var, uu5 uu5Var, int i) {
        int i2;
        uu5 uu5Var2;
        uu5Var.k0(-606882775);
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.g(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.g(sr9Var) ? 256 : 128;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            wa9 wa9VarC = tn1.c(xe8.u, false);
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
            uu5Var2 = uu5Var;
            m26.c(null, null, ul8.N(607727085, new hz0(str, str2, (byte) 7), uu5Var), uu5Var2, 384, 3);
            uu5Var2.r(true);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new hvb(str, str2, sr9Var, i, (byte) 2);
        }
    }

    public static final void K(final String str, final String str2, final String str3, final String str4, final boolean z, final et5 et5Var, final et5 et5Var2, sr9 sr9Var, uu5 uu5Var, final int i, final int i2) {
        sr9 sr9Var2;
        int i3;
        final sr9 sr9Var3;
        uu5 uu5Var2 = uu5Var;
        str.getClass();
        str4.getClass();
        et5Var.getClass();
        uu5Var2.k0(361403679);
        int i4 = i | (uu5Var2.g(str) ? 4 : 2) | (uu5Var2.g(str2) ? 32 : 16) | (uu5Var2.g(str3) ? 256 : 128) | (uu5Var2.g(str4) ? 2048 : 1024) | (uu5Var2.i(et5Var) ? 131072 : 65536) | (uu5Var2.i(et5Var2) ? 1048576 : 524288);
        int i5 = i2 & 128;
        if (i5 != 0) {
            i3 = i4 | 12582912;
            sr9Var2 = sr9Var;
        } else {
            sr9Var2 = sr9Var;
            i3 = i4 | (uu5Var2.g(sr9Var2) ? 8388608 : 4194304);
        }
        int i6 = i3;
        if (uu5Var2.Y(i6 & 1, (i6 & 4793491) != 4793490)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9Var4 = i5 != 0 ? pr9Var : sr9Var2;
            Context context = (Context) uu5Var2.k(st.b);
            l76 l76Var = (l76) uu5Var2.k(x13.h);
            k3b k3bVarD0 = qgl.d0(0, 1, uu5Var2);
            c3a c3aVar = (c3a) k3bVarD0.q;
            sr9 sr9Var5 = (sr9) k3bVarD0.t;
            int i7 = i6 >> 9;
            et5 et5Var3 = null;
            kpe kpeVarA = fpe.a(str4, null, uu5Var2, i7 & 14, 2);
            sr9 sr9VarK = sr9Var4.K(sr9Var5);
            tz6 tz6Var = (tz6) uu5Var2.k(pz6.a);
            jy1 jy1Var = a13.a;
            if (et5Var2 == null) {
                uu5Var2.i0(-905194403);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(-905194402);
                boolean zI = uu5Var2.i(l76Var) | uu5Var2.g(et5Var2);
                Object objT = uu5Var2.T();
                if (zI || objT == jy1Var) {
                    objT = new vg0(l76Var, et5Var2, (byte) 21);
                    uu5Var2.t0(objT);
                }
                et5Var3 = (et5) objT;
                uu5Var2.r(false);
            }
            et5 et5Var4 = et5Var3;
            boolean zI2 = uu5Var2.i(kpeVarA) | ((i6 & 458752) == 131072);
            Object objT2 = uu5Var2.T();
            if (zI2 || objT2 == jy1Var) {
                objT2 = new mk4(kpeVarA, et5Var, (byte) 12);
                uu5Var2.t0(objT2);
            }
            sr9 sr9VarR = ayc.r(sr9VarK, c3aVar, tz6Var, false, null, null, et5Var4, (et5) objT2, 444);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarR);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z2 = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z2) {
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
            sr9 sr9VarK2 = d26.f(0.667f, ttf.f(pr9Var, 1.0f), false).K(kpeVarA.a);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarK2);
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
            hv6 hv6Var = new hv6(context);
            hv6Var.c = str2;
            kv6 kv6VarA = hv6Var.a();
            sr9 sr9VarH = b3.h(8.0f, 8.0f, 8.0f, 8.0f, ttf.d(pr9Var, 1.0f));
            zk4 zk4Var = sl8.a;
            sr9 sr9Var6 = sr9Var4;
            qgl.a(kv6VarA, str, v76.w(sr9VarH, ((pl8) uu5Var2.k(zk4Var)).a.r, qt.e), s73.a, uu5Var2, ((i6 << 3) & 112) | 1572864, 1976);
            r9g.d(str4, z, tl8.G(leg.J0(yn1.a.a(pr9Var, xe8.w), 0.0f, 0.0f, 6.0f, 0.0f, 11), 0.0f, -2.0f, 1), null, false, uu5Var, i7 & 126, 24);
            b3.t(uu5Var, true, pr9Var, 4.0f, uu5Var);
            r4h.b(str, null, 0L, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((pl8) uu5Var.k(zk4Var)).b.l, uu5Var, i6 & 14, 24960, 110590);
            uu5Var2 = uu5Var;
            if (str3 == null || xcg.X0(str3)) {
                uu5Var2.i0(67420185);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(67160405);
                r4h.b(str3, null, ((pl8) uu5Var2.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.o, uu5Var, (i6 >> 6) & 14, 24960, 110586);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
            sr9Var3 = sr9Var6;
        } else {
            uu5Var2.b0();
            sr9Var3 = sr9Var2;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(str, str2, str3, str4, z, et5Var, et5Var2, sr9Var3, i, i2) { // from class: awf
                public final /* synthetic */ short A;
                public final /* synthetic */ String q;
                public final /* synthetic */ String t;
                public final /* synthetic */ String u;
                public final /* synthetic */ String v;
                public final /* synthetic */ boolean w;
                public final /* synthetic */ et5 x;
                public final /* synthetic */ et5 y;
                public final /* synthetic */ sr9 z;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.A = i2;
                }

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(24577);
                    h6e.K(this.q, this.t, this.u, this.v, this.w, this.x, this.y, this.z, (uu5) obj, iK, this.A);
                    return woi.a;
                }
            };
        }
    }

    public static final void L(et5 et5Var, uu5 uu5Var, int i) {
        et5 et5Var2;
        uu5 uu5Var2;
        uu5Var.k0(763410685);
        int i2 = (uu5Var.i(et5Var) ? 4 : 2) | i;
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            et5Var2 = et5Var;
            uu5Var2 = uu5Var;
            ick.g(et5Var2, null, false, null, null, null, ihk.V, uu5Var2, (i2 & 14) | 1572864, 62);
        } else {
            et5Var2 = et5Var;
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new dhe(i, et5Var2);
        }
    }

    public static final void M(et5 et5Var, gt5 gt5Var, sr9 sr9Var, t0g t0gVar, uu5 uu5Var, int i) {
        sr9 sr9Var2;
        sr9 sr9Var3;
        byte b2;
        String strL;
        et5Var.getClass();
        gt5Var.getClass();
        uu5Var.k0(1997132903);
        int i2 = i | (uu5Var.i(et5Var) ? 4 : 2) | (uu5Var.i(gt5Var) ? 32 : 16) | 384 | (uu5Var.i(t0gVar) ? 2048 : 1024);
        byte b3 = 0;
        if (uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            uu5Var.d0();
            if ((i & 1) == 0 || uu5Var.D()) {
                sr9Var3 = pr9.q;
            } else {
                uu5Var.b0();
                sr9Var3 = sr9Var;
            }
            uu5Var.s();
            e4a e4aVarB = zsk.B(t0gVar.k, uu5Var);
            Object objT = uu5Var.T();
            Object obj = a13.a;
            if (objT == obj) {
                objT = cg5.f(uu5Var);
            }
            cyf cyfVar = (cyf) objT;
            ws4 ws4Var = i0g.x;
            i0g i0gVar = ((j0g) e4aVarB.getValue()).a;
            boolean zI = uu5Var.i(t0gVar);
            Object objT2 = uu5Var.T();
            if (zI || objT2 == obj) {
                objT2 = new e0g(t0gVar, b3);
                uu5Var.t0(objT2);
            }
            qx3 qx3VarH = mbc.h(ws4Var, i0gVar, (gt5) objT2, uu5Var);
            uu5Var.i0(-605641786);
            ArrayList arrayList = new ArrayList(rl2.t0(ws4Var, 10));
            g2 g2Var = new g2(ws4Var);
            while (true) {
                b2 = 3;
                if (!g2Var.hasNext()) {
                    break;
                }
                arrayList.add(fo7.a(0, 3, uu5Var));
            }
            uu5Var.r(false);
            String str = ((j0g) e4aVarB.getValue()).e;
            if (str == null) {
                uu5Var.i0(-1594966196);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-1594966195);
                boolean zG = uu5Var.g(str) | uu5Var.i(t0gVar);
                Object objT3 = uu5Var.T();
                if (zG || objT3 == obj) {
                    objT3 = new rzd(cyfVar, str, t0gVar, (ja3) null);
                    uu5Var.t0(objT3);
                }
                jn4.h((ut5) objT3, uu5Var, str);
                uu5Var.r(false);
            }
            if (((j0g) e4aVarB.getValue()).f.equals("me")) {
                strL = cg5.l(uu5Var, -1594751892, R.string.social, uu5Var, false);
            } else {
                uu5Var.i0(-1594699843);
                uu5Var.r(false);
                strL = ((j0g) e4aVarB.getValue()).f;
            }
            String str2 = strL;
            boolean zBooleanValue = ((Boolean) uu5Var.k(n86.a)).booleanValue();
            float f2 = zBooleanValue ? m26.e : 0.0f;
            ea6 ea6VarQ = n86.q(uu5Var);
            cz2 cz2VarN = ul8.N(1089186061, new hed(qx3VarH, t0gVar, e4aVarB, (byte) 18), uu5Var);
            sr9 sr9Var4 = sr9Var3;
            p7b.s(sr9Var4, ul8.N(645078315, new of0(ea6VarQ, arrayList, qx3VarH, zBooleanValue, cz2VarN, str2, f2, et5Var), uu5Var), null, ul8.N(735138605, new tf0(cyfVar, b2), uu5Var), null, 0, 0L, 0L, null, ul8.N(1645284086, new a62(zBooleanValue, cz2VarN, qx3VarH, ea6VarQ, ws4Var, arrayList, gt5Var, t0gVar, e4aVarB), uu5Var), uu5Var, 805309494, 500);
            sr9Var2 = sr9Var4;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ied(et5Var, gt5Var, sr9Var2, t0gVar, i);
        }
    }

    public static final void N(j0g j0gVar, i0g i0gVar, do7 do7Var, float f2, gt5 gt5Var, gt5 gt5Var2, uu5 uu5Var, int i) {
        String strL;
        uu5 uu5Var2 = uu5Var;
        e00 e00Var = akd.w;
        e00 e00Var2 = akd.z;
        e00 e00Var3 = akd.x;
        e00 e00Var4 = akd.y;
        rg1 rg1Var = xe8.y;
        uu5Var2.k0(-1674062918);
        int i2 = i | (uu5Var2.g(j0gVar) ? 4 : 2) | (uu5Var2.e(i0gVar.ordinal()) ? 32 : 16) | (uu5Var2.g(do7Var) ? 256 : 128) | (uu5Var2.d(f2) ? 2048 : 1024) | (uu5Var2.i(gt5Var) ? 16384 : 8192) | (uu5Var2.i(gt5Var2) ? 131072 : 65536);
        if (uu5Var2.Y(i2 & 1, (i2 & 74899) != 74898)) {
            z0g z0gVar = (z0g) j0gVar.b.get(i0gVar);
            if (z0gVar == null) {
                z0gVar = new z0g();
            }
            String str = z0gVar.e;
            Object[] objArr = new Object[0];
            int i3 = i2 & 112;
            boolean zG = uu5Var2.g(z0gVar) | (i3 == 32);
            int i4 = i2 & 14;
            boolean z = zG | (i4 == 4);
            Object objT = uu5Var2.T();
            jy1 jy1Var = a13.a;
            if (z || objT == jy1Var) {
                objT = new etd((Object) z0gVar, (Object) i0gVar, (Object) j0gVar, (byte) 12);
                uu5Var2.t0(objT);
            }
            et5 et5Var = (et5) objT;
            int i5 = i2 & 458752;
            boolean z2 = i5 == 131072;
            Object objT2 = uu5Var2.T();
            if (z2 || objT2 == jy1Var) {
                objT2 = new fxe(gt5Var2, (byte) 23);
                uu5Var2.t0(objT2);
            }
            z0g z0gVar2 = z0gVar;
            v76.g(do7Var, 10, objArr, et5Var, (et5) objT2, uu5Var2, ((i2 >> 6) & 14) | 48, 0);
            uu5Var2 = uu5Var2;
            boolean z3 = z0gVar2.a;
            pr9 pr9Var = pr9.q;
            za7 za7Var = ci7.l0;
            if (z3) {
                uu5Var2.i0(1152386107);
                sr9 sr9VarD = ttf.d(pr9Var, 1.0f);
                wa9 wa9VarC = tn1.c(rg1Var, false);
                int iHashCode = Long.hashCode(uu5Var2.U);
                scb scbVarM = uu5Var2.m();
                sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarD);
                u03.d.getClass();
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(za7Var);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(e00Var4, uu5Var2, wa9VarC);
                tl8.P(e00Var3, uu5Var2, scbVarM);
                tb2.x(iHashCode, uu5Var2, e00Var2, uu5Var2);
                tl8.P(e00Var, uu5Var2, sr9VarF0);
                r4c.a(null, 0L, 0.0f, 0L, 0, 0.0f, uu5Var, 0, 63);
                uu5Var2 = uu5Var;
                uu5Var2.r(true);
                uu5Var2.r(false);
            } else if (z0gVar2.f) {
                uu5Var2.i0(1152622482);
                sr9 sr9VarD2 = ttf.d(pr9Var, 1.0f);
                wa9 wa9VarC2 = tn1.c(rg1Var, false);
                int iHashCode2 = Long.hashCode(uu5Var2.U);
                scb scbVarM2 = uu5Var2.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarD2);
                u03.d.getClass();
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(za7Var);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(e00Var4, uu5Var2, wa9VarC2);
                tl8.P(e00Var3, uu5Var2, scbVarM2);
                tb2.x(iHashCode2, uu5Var2, e00Var2, uu5Var2);
                tl8.P(e00Var, uu5Var2, sr9VarF1);
                String strD0 = ual.d0(R.string.profile_section_hidden_by_user, uu5Var2);
                zk4 zk4Var = sl8.a;
                r4h.b(strD0, null, ((pl8) uu5Var2.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.j, uu5Var2, 0, 0, 131066);
                uu5Var2 = uu5Var2;
                uu5Var2.r(true);
                uu5Var2.r(false);
            } else if (str != null) {
                uu5Var2.i0(1153021731);
                boolean z4 = i5 == 131072;
                Object objT3 = uu5Var2.T();
                if (z4 || objT3 == jy1Var) {
                    objT3 = new fxe(gt5Var2, (byte) 24);
                    uu5Var2.t0(objT3);
                }
                dr4.b(0, 28, (et5) objT3, uu5Var2, null, str);
                uu5Var2.r(false);
            } else if (((k0) z0gVar2.c).isEmpty()) {
                uu5Var2.i0(1153238018);
                sr9 sr9VarD3 = ttf.d(pr9Var, 1.0f);
                wa9 wa9VarC3 = tn1.c(rg1Var, false);
                int iHashCode3 = Long.hashCode(uu5Var2.U);
                scb scbVarM3 = uu5Var2.m();
                sr9 sr9VarF2 = v7h.f0(uu5Var2, sr9VarD3);
                u03.d.getClass();
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(za7Var);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(e00Var4, uu5Var2, wa9VarC3);
                tl8.P(e00Var3, uu5Var2, scbVarM3);
                tb2.x(iHashCode3, uu5Var2, e00Var2, uu5Var2);
                tl8.P(e00Var, uu5Var2, sr9VarF2);
                int iOrdinal = i0gVar.ordinal();
                if (iOrdinal == 0) {
                    strL = cg5.l(uu5Var2, -89450460, R.string.no_followers, uu5Var2, false);
                } else if (iOrdinal == 1) {
                    strL = cg5.l(uu5Var2, -89447572, R.string.not_following_anyone, uu5Var2, false);
                } else {
                    if (iOrdinal != 2) {
                        throw q8k.g(-89452424, uu5Var2, false);
                    }
                    strL = cg5.l(uu5Var2, -89444510, R.string.no_friends, uu5Var2, false);
                }
                String str2 = strL;
                zk4 zk4Var2 = sl8.a;
                r4h.b(str2, null, ((pl8) uu5Var2.k(zk4Var2)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var2)).b.j, uu5Var2, 0, 0, 131066);
                uu5Var2 = uu5Var2;
                uu5Var2.r(true);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(1153982979);
                sr9 sr9VarD4 = ttf.d(pr9Var, 1.0f);
                s1b s1bVarM = leg.M(0.0f, f2, 0.0f, 16.0f, 5);
                boolean zG2 = uu5Var2.g(z0gVar2) | ((i2 & 57344) == 16384) | (i4 == 4) | (i5 == 131072) | (i3 == 32);
                Object objT4 = uu5Var2.T();
                if (zG2 || objT4 == jy1Var) {
                    objT4 = new p9((Object) z0gVar2, (Object) gt5Var, (Object) j0gVar, (Object) gt5Var2, (Object) i0gVar, (byte) 19);
                    uu5Var2.t0(objT4);
                }
                gk7.b(sr9VarD4, do7Var, s1bVarM, null, null, null, false, null, null, (gt5) objT4, uu5Var, ((i2 >> 3) & 112) | 6, 0, 1016);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            }
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new u9(j0gVar, i0gVar, do7Var, f2, gt5Var, gt5Var2, i);
        }
    }

    public static final void O(vx5 vx5Var, uu5 uu5Var, int i) {
        uu5Var.k0(1380468206);
        if ((((uu5Var.g(vx5Var) ? 4 : 2) | i) & 3) == 2 && uu5Var.G()) {
            uu5Var.b0();
        } else {
            uu5Var.j0(1849434622);
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                objT = z1g.z;
                uu5Var.t0(objT);
            }
            uu5Var.r(false);
            et5 et5Var = (et5) ((fu5) objT);
            uu5Var.j0(-1115894518);
            uu5Var.j0(1886828752);
            if (!(uu5Var.a instanceof cd0)) {
                ayc.K();
                throw null;
            }
            uu5Var.g0();
            if (uu5Var.T) {
                uu5Var.l(new eg2(et5Var, (byte) 1));
            } else {
                uu5Var.w0();
            }
            tl8.P(new lnd((byte) 23), uu5Var, vx5Var);
            uu5Var.r(true);
            uu5Var.r(false);
            uu5Var.r(false);
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new f7e(vx5Var, i, (byte) 5);
        }
    }

    public static final void P(int i, t8g t8gVar, k9g k9gVar, uu5 uu5Var, int i2) {
        uu5 uu5Var2;
        uu5Var.k0(-1321236068);
        int i3 = i2 | (uu5Var.e(i) ? 4 : 2) | (uu5Var.g(t8gVar) ? 32 : 16) | (uu5Var.g(k9gVar) ? 256 : 128);
        if (uu5Var.Y(i3 & 1, (i3 & 147) != 146)) {
            xhd xhdVarA = uhd.a(new ee0(4.0f, true, new ds()), xe8.E, uu5Var, 54);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF0 = v7h.f0(uu5Var, pr9Var);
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
            uu5Var.i0(-1486692405);
            int iMin = Math.min(i, 14);
            for (int i4 = 0; i4 < iMin; i4++) {
                tn1.a(0, uu5Var, v76.w(ttf.p(pr9Var, 8.0f), t8gVar.e, khd.a));
            }
            uu5Var.r(false);
            if (i > 14) {
                uu5Var.i0(1157363904);
                r4h.b("+".concat(x7g.d(i - 14)), null, ((pl8) uu5Var.k(sl8.a)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, k9gVar.m, uu5Var, 0, 0, 131066);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            } else {
                uu5Var2 = uu5Var;
                uu5Var2.i0(1157498754);
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new d40(i, (Object) t8gVar, (Object) k9gVar, i2, (byte) 23);
        }
    }

    public static final void Q(eu0 eu0Var, boolean z, sr9 sr9Var, uu5 uu5Var, int i) {
        sr9 sr9Var2;
        yz yzVar;
        Object obj;
        pr9 pr9Var;
        int i2;
        eu0 eu0Var2 = eu0Var;
        uu5Var.k0(-1209244394);
        byte b2 = 2;
        int i3 = i | (uu5Var.g(eu0Var2) ? 4 : 2) | (uu5Var.h(z) ? 32 : 16) | 384;
        if (uu5Var.Y(i3 & 1, (i3 & 147) != 146)) {
            String strD0 = ual.d0(z ? R.string.supporter_medal_lifetime : R.string.supporter_medal, uu5Var);
            float fY0 = ((w04) uu5Var.k(x13.e)).y0(23.0f) / 0.65f;
            Object objT = uu5Var.T();
            Object obj2 = a13.a;
            if (objT == obj2) {
                objT = bf3.a(0.0f);
                uu5Var.t0(objT);
            }
            yz yzVar2 = (yz) objT;
            boolean zI = uu5Var.i(yzVar2);
            Object objT2 = uu5Var.T();
            if (zI || objT2 == obj2) {
                objT2 = new cm1(yzVar2, null, b2);
                uu5Var.t0(objT2);
            }
            jn4.h((ut5) objT2, uu5Var, woi.a);
            Object objT3 = uu5Var.T();
            if (objT3 == obj2) {
                objT3 = new np6((byte) 28);
                uu5Var.t0(objT3);
            }
            pr9 pr9Var2 = pr9.q;
            sr9 sr9VarJ = qt.J(pr9Var2, (vt5) objT3);
            yk6 yk6Var = x57.a;
            sr9 sr9VarG = dtk.g(sr9VarJ.K(lm9.q), khd.a);
            hgd hgdVar = new hgd(0);
            int i4 = i3 & 14;
            boolean z2 = i4 == 4;
            Object objT4 = uu5Var.T();
            if (z2 || objT4 == obj2) {
                yzVar = yzVar2;
                obj = obj2;
                pr9Var = pr9Var2;
                i2 = i4;
                Object ogbVar = new ogb(0, eu0Var, eu0.class, "open", "open()V", 0, (byte) 24);
                eu0Var2 = eu0Var;
                uu5Var.t0(ogbVar);
                objT4 = ogbVar;
            } else {
                yzVar = yzVar2;
                obj = obj2;
                pr9Var = pr9Var2;
                i2 = i4;
            }
            sr9 sr9VarQ = ayc.q(sr9VarG, false, null, hgdVar, (et5) ((fu5) objT4), 11);
            boolean zG = uu5Var.g(strD0);
            Object objT5 = uu5Var.T();
            if (zG || objT5 == obj) {
                objT5 = new b5f(strD0, (byte) 17);
                uu5Var.t0(objT5);
            }
            sr9 sr9VarB = a8e.b(sr9VarQ, false, (gt5) objT5);
            wa9 wa9VarC = tn1.c(xe8.y, false);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarB);
            u03.d.getClass();
            uu5Var.m0();
            boolean z3 = uu5Var.T;
            et5 et5Var = ci7.l0;
            if (z3) {
                uu5Var.l(et5Var);
            } else {
                uu5Var.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var, wa9VarC);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var, numValueOf);
            tl8.K(uu5Var);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var, sr9VarF0);
            sr9 sr9VarP = ttf.p(pr9Var, 24.0f);
            int i5 = i2;
            boolean zD = (i5 == 4) | uu5Var.d(fY0);
            pr9 pr9Var3 = pr9Var;
            Object objT6 = uu5Var.T();
            if (zD || objT6 == obj) {
                objT6 = new yhg(eu0Var2, fY0);
                uu5Var.t0(objT6);
            }
            sr9 sr9VarS = ayc.S(sr9VarP, (gt5) objT6);
            boolean z4 = i5 == 4;
            Object objT7 = uu5Var.T();
            if (z4 || objT7 == obj) {
                objT7 = new wtb(eu0Var2, (byte) 5);
                uu5Var.t0(objT7);
            }
            sr9 sr9VarZ = ick.Z(sr9VarS, (gt5) objT7);
            wa9 wa9VarC2 = tn1.c(xe8.u, false);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarZ);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(et5Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, wa9VarC2);
            tl8.P(e00Var2, uu5Var, scbVarM2);
            tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF1);
            boolean zI2 = uu5Var.i(yzVar);
            Object objT8 = uu5Var.T();
            if (zI2 || objT8 == obj) {
                objT8 = new r9(yzVar, (byte) 15);
                uu5Var.t0(objT8);
            }
            whg.b((i3 & 112) | 6, 0, (et5) objT8, uu5Var, z);
            uu5Var.r(true);
            uu5Var.r(true);
            sr9Var2 = pr9Var3;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new kd0((Object) eu0Var2, z, (Object) sr9Var2, i, (byte) 22);
        }
    }

    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r11v4 */
    public static final void R(eu0 eu0Var, String str, Long l, boolean z, boolean z2, et5 et5Var, uu5 uu5Var, int i) {
        int i2;
        int i3;
        eu0 eu0Var2;
        List list;
        Object obj;
        final ?? r11;
        Object obj2;
        et5Var.getClass();
        uu5Var.k0(314417729);
        int i4 = i | (uu5Var.g(eu0Var) ? 4 : 2) | (uu5Var.g(str) ? 32 : 16) | (uu5Var.g(l) ? 256 : 128) | (uu5Var.h(z) ? 2048 : 1024) | (uu5Var.h(z2) ? 16384 : 8192) | (uu5Var.i(et5Var) ? 131072 : 65536);
        if (uu5Var.Y(i4 & 1, (74899 & i4) != 74898)) {
            l76 l76Var = (l76) uu5Var.k(x13.h);
            uu5Var.f0(1507736938, Boolean.valueOf(eu0Var.b()));
            boolean zI = uu5Var.i(l76Var);
            Object objT = uu5Var.T();
            Object obj3 = a13.a;
            Object obj4 = objT;
            if (zI || objT == obj3) {
                Object ja1Var = new ja1(l76Var, (byte) 3);
                uu5Var.t0(ja1Var);
                obj4 = ja1Var;
            }
            final kb9 kb9VarN = ihk.n((et5) obj4, uu5Var);
            uu5Var.r(false);
            Object objN = tl8.N(et5Var, uu5Var);
            int i5 = i4 & 14;
            boolean zG = (i5 == 4) | ((i4 & 57344) == 16384) | uu5Var.g(kb9VarN) | uu5Var.g(objN);
            Object objT2 = uu5Var.T();
            if (zG || objT2 == obj3) {
                i2 = i4;
                i3 = i5;
                Object s6cVar = new s6c((byte) 3, null, eu0Var, kb9VarN, objN, z2);
                eu0Var2 = eu0Var;
                uu5Var.t0(s6cVar);
                objT2 = s6cVar;
            } else {
                i3 = i5;
                eu0Var2 = eu0Var;
                i2 = i4;
            }
            jn4.h((ut5) objT2, uu5Var, kb9VarN);
            Boolean boolValueOf = Boolean.valueOf(eu0Var2.a());
            boolean zG2 = (i3 == 4) | uu5Var.g(kb9VarN);
            Object objT3 = uu5Var.T();
            boolean z3 = false;
            Object obj5 = objT3;
            if (zG2 || objT3 == obj3) {
                Object lhgVar = new lhg((byte) 1, z3 ? 1 : 0, eu0Var2, kb9VarN);
                uu5Var.t0(lhgVar);
                obj5 = lhgVar;
            }
            jn4.h((ut5) obj5, uu5Var, boolValueOf);
            Object languageTags = ((Configuration) uu5Var.k(st.a)).getLocales().toLanguageTags();
            languageTags.getClass();
            boolean zG3 = ((i2 & 896) == 256) | uu5Var.g(languageTags);
            Object objT4 = uu5Var.T();
            if (zG3 || objT4 == obj3) {
                if (l != null) {
                    long jLongValue = l.longValue();
                    float[] fArr = shg.a;
                    objT4 = f81.f(jLongValue);
                } else {
                    objT4 = null;
                }
                uu5Var.t0(objT4);
            }
            String str2 = (String) objT4;
            Integer numValueOf = Integer.valueOf(R.string.supporter_medal_lifetime);
            k3b k3bVar = z ? new k3b(numValueOf, numValueOf) : new k3b(Integer.valueOf(R.string.supporter_medal_since), Integer.valueOf(R.string.avatar_picker_supporter));
            int iIntValue = ((Number) k3bVar.q).intValue();
            int iIntValue2 = ((Number) k3bVar.t).intValue();
            String strD0 = ual.d0(iIntValue, uu5Var);
            String strD1 = ual.d0(iIntValue2, uu5Var);
            boolean zG4 = ((i2 & 112) == 32) | uu5Var.g(str2) | uu5Var.g(strD0) | uu5Var.g(strD1);
            Object objT5 = uu5Var.T();
            Object obj6 = objT5;
            if (zG4 || objT5 == obj3) {
                strD0.getClass();
                strD1.getClass();
                pw7 pw7VarW = bn1.w();
                if (str != null) {
                    String strConcat = xcg.X0(str) ? null : str;
                    if (strConcat != null) {
                        if (!edg.E0(strConcat, "@", false)) {
                            strConcat = "@".concat(strConcat);
                        }
                        pw7VarW.add(new fv0(strConcat, ev0.HANDLE));
                    }
                }
                if (str2 == null || xcg.X0(str2)) {
                    pw7VarW.add(new fv0(strD1, ev0.TITLE));
                } else {
                    pw7VarW.add(new fv0(strD0, ev0.LABEL));
                    pw7VarW.add(new fv0(str2, ev0.DATE));
                }
                Object objN2 = bn1.n(pw7VarW);
                uu5Var.t0(objN2);
                obj6 = objN2;
            }
            List list2 = (List) obj6;
            boolean zG5 = uu5Var.g(list2);
            Object objT6 = uu5Var.T();
            if (zG5 || objT6 == obj3) {
                list = list2;
                Object b40Var = new b40(ql2.R0(list, ", ", null, null, new f9g((byte) 11), 30));
                uu5Var.t0(b40Var);
                obj = b40Var;
            } else {
                list = list2;
                obj = objT6;
            }
            b40 b40Var2 = (b40) obj;
            boolean zG6 = uu5Var.g(kb9VarN);
            Object objT7 = uu5Var.T();
            Object obj7 = objT7;
            if (zG6 || objT7 == obj3) {
                Object gheVar = new ghe((Object) eu0Var2, (Object) kb9VarN, (byte) 23);
                uu5Var.t0(gheVar);
                obj7 = gheVar;
            }
            et5 et5Var2 = (et5) obj7;
            String strD2 = ual.d0(R.string.supporter_medal, uu5Var);
            String strD3 = ual.d0(R.string.supporter_medal_front, uu5Var);
            String strD4 = ual.d0(R.string.supporter_medal_back, uu5Var);
            String strD5 = ual.d0(R.string.supporter_medal_turn_over, uu5Var);
            String strD6 = ual.d0(R.string.close, uu5Var);
            egc egcVar = x13.e;
            final float fB = 1.0f / ((w04) uu5Var.k(egcVar)).b();
            uu5Var.i0(1507802479);
            w04 w04Var = (w04) uu5Var.k(egcVar);
            long jB = ((lp7) ((c9k) uu5Var.k(x13.q))).b();
            float fH0 = w04Var.h0(Math.min((int) (jB >> 32), (int) (jB & 4294967295L)));
            uu5Var.r(false);
            boolean zG7 = uu5Var.g(kb9VarN);
            Object objT8 = uu5Var.T();
            Object obj8 = objT8;
            if (zG7 || objT8 == obj3) {
                Object objA = gzf.a(new o9(kb9VarN, (byte) 5));
                uu5Var.t0(objA);
                obj8 = objA;
            }
            d5g d5gVar = (d5g) obj8;
            boolean zD = uu5Var.d(fH0);
            Object objT9 = uu5Var.T();
            Object obj9 = objT9;
            if (zD || objT9 == obj3) {
                Object x22Var = new x22(fH0, (byte) 21);
                uu5Var.t0(x22Var);
                obj9 = x22Var;
            }
            gt5 gt5Var = (gt5) obj9;
            boolean zG8 = uu5Var.g(kb9VarN) | (i3 == 4);
            Object objT10 = uu5Var.T();
            Object obj10 = objT10;
            if (zG8 || objT10 == obj3) {
                Object hb3Var = new hb3(kb9VarN, eu0Var2, (byte) 1);
                uu5Var.t0(hb3Var);
                obj10 = hb3Var;
            }
            sr9 sr9VarB = rjg.b(pr9.q, kb9VarN, (PointerInputEventHandler) obj10);
            boolean zG9 = uu5Var.g(strD2) | uu5Var.g(d5gVar) | uu5Var.g(strD4) | uu5Var.g(strD3) | uu5Var.g(strD5) | uu5Var.g(kb9VarN) | uu5Var.g(strD6) | (i3 == 4);
            Object objT11 = uu5Var.T();
            if (zG9 || objT11 == obj3) {
                r11 = 1;
                Object gkcVar = new gkc(strD2, strD4, strD3, strD5, strD6, d5gVar, kb9VarN, eu0Var2);
                kb9VarN = kb9VarN;
                uu5Var.t0(gkcVar);
                obj2 = gkcVar;
            } else {
                r11 = 1;
                obj2 = objT11;
            }
            sr9 sr9VarB2 = a8e.b(sr9VarB, r11, (gt5) obj2);
            boolean zG10 = uu5Var.g(kb9VarN) | uu5Var.d(fB);
            Object objT12 = uu5Var.T();
            Object obj11 = objT12;
            if (zG10 || objT12 == obj3) {
                final byte b2 = 0;
                Object obj12 = new gt5() { // from class: zhg
                    @Override // defpackage.gt5
                    public final Object j(Object obj13) {
                        byte b3 = b2;
                        woi woiVar = woi.a;
                        float f2 = fB;
                        kb9 kb9Var = kb9VarN;
                        float fFloatValue = ((Float) obj13).floatValue() * f2;
                        switch (b3) {
                            case 0:
                                kb9Var.a(fFloatValue);
                                break;
                            default:
                                kb9Var.c(fFloatValue);
                                break;
                        }
                        return woiVar;
                    }
                };
                uu5Var.t0(obj12);
                obj11 = obj12;
            }
            gt5 gt5Var2 = (gt5) obj11;
            boolean zG11 = uu5Var.g(kb9VarN) | uu5Var.d(fB);
            Object objT13 = uu5Var.T();
            Object obj13 = objT13;
            if (zG11 || objT13 == obj3) {
                Object obj14 = new gt5() { // from class: zhg
                    @Override // defpackage.gt5
                    public final Object j(Object obj15) {
                        byte b3 = r11;
                        woi woiVar = woi.a;
                        float f2 = fB;
                        kb9 kb9Var = kb9VarN;
                        float fFloatValue = ((Float) obj15).floatValue() * f2;
                        switch (b3) {
                            case 0:
                                kb9Var.a(fFloatValue);
                                break;
                            default:
                                kb9Var.c(fFloatValue);
                                break;
                        }
                        return woiVar;
                    }
                };
                uu5Var.t0(obj14);
                obj13 = obj14;
            }
            pyk.b(eu0Var, gt5Var, sr9VarB2, gt5Var2, (gt5) obj13, ul8.N(-475641909, new fxa(et5Var2, list, z, b40Var2, eu0Var), uu5Var), uu5Var, i3 | 196608, 0);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new vd(eu0Var, str, l, z, z2, et5Var, i);
        }
    }

    public static final void S(t8g t8gVar, uu5 uu5Var, int i) {
        uu5Var.k0(-1855380700);
        int i2 = (uu5Var.g(t8gVar) ? 32 : 16) | i;
        byte b2 = 0;
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            if (1.0f <= 0.0d) {
                h17.a("invalid weight; must be greater than zero");
            }
            tn1.a(0, uu5Var, v76.w(ttf.h(leg.H0(new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 3.0f, 0.0f, 2), 2.0f), t8gVar.p, khd.b(2.0f)));
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new d7g(t8gVar, i, b2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0041  */
    /* JADX WARN: Code duplicated, block: B:22:0x0049  */
    /* JADX WARN: Code duplicated, block: B:23:0x004c  */
    /* JADX WARN: Code duplicated, block: B:27:0x0057  */
    /* JADX WARN: Code duplicated, block: B:28:0x0059  */
    /* JADX WARN: Code duplicated, block: B:31:0x0062 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0064  */
    /* JADX WARN: Code duplicated, block: B:35:0x006a  */
    /* JADX WARN: Code duplicated, block: B:36:0x006e  */
    /* JADX WARN: Code duplicated, block: B:39:0x007a  */
    /* JADX WARN: Code duplicated, block: B:41:0x0080  */
    /* JADX WARN: Code duplicated, block: B:44:0x008b  */
    /* JADX WARN: Code duplicated, block: B:46:0x0095  */
    /* JADX WARN: Code duplicated, block: B:48:0x009b  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:59:0x015a  */
    /* JADX WARN: Code duplicated, block: B:62:0x0167  */
    /* JADX WARN: Code duplicated, block: B:63:0x0175 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:64:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r21v0, types: [uu5] */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v9, types: [ml4] */
    public static final void T(final wch wchVar, sr9 sr9Var, float f2, et5 et5Var, uu5 uu5Var, final int i, final int i2) {
        float f3;
        int i3;
        et5 et5Var2;
        int i4;
        int i5;
        boolean z;
        final sr9 sr9Var2;
        final float f4;
        final et5 et5Var3;
        f0d f0dVarW;
        ut5 ut5Var;
        final float f5;
        final et5 et5Var4;
        ybh ybhVarA;
        final pr9 pr9Var;
        bch bchVar;
        boolean zI;
        Object rydVar;
        ybh ybhVar;
        wch wchVar2;
        ?? r4;
        wchVar.getClass();
        uu5Var.k0(-1985762139);
        int i6 = (uu5Var.g(wchVar) ? 4 : 2) | i;
        int i7 = i6 | 48;
        int i8 = i2 & 4;
        if (i8 == 0) {
            if ((i & 384) == 0) {
                f3 = f2;
                i7 |= uu5Var.d(f3) ? 256 : 128;
            }
            i3 = i2 & 8;
            if (i3 != 0) {
                i5 = i7 | 3072;
                et5Var2 = et5Var;
            } else {
                et5Var2 = et5Var;
                if (uu5Var.i(et5Var2)) {
                    i4 = 2048;
                } else {
                    i4 = 1024;
                }
                i5 = i7 | i4;
            }
            if ((i5 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var.Y(i5 & 1, z)) {
                if (i8 != 0) {
                    f3 = 16.0f;
                }
                f5 = f3;
                if (i3 != 0) {
                    et5Var4 = null;
                } else {
                    et5Var4 = et5Var2;
                }
                ybhVarA = wchVar.a();
                pr9Var = pr9.q;
                if (ybhVarA == null) {
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        return;
                    }
                    final byte b2 = 0;
                    ut5Var = new ut5() { // from class: tch
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            byte b3 = b2;
                            woi woiVar = woi.a;
                            short s = i;
                            switch (b3) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iK = nal.K(s | 1);
                                    h6e.T(wchVar, pr9Var, f5, et5Var4, (uu5) obj, iK, i2);
                                    break;
                                case 1:
                                    ((Integer) obj2).getClass();
                                    int iK2 = nal.K(s | 1);
                                    h6e.T(wchVar, pr9Var, f5, et5Var4, (uu5) obj, iK2, i2);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iK3 = nal.K(s | 1);
                                    h6e.T(wchVar, pr9Var, f5, et5Var4, (uu5) obj, iK3, i2);
                                    break;
                            }
                            return woiVar;
                        }
                    };
                } else {
                    bchVar = (bch) uu5Var.k(lch.a);
                    if (bchVar == null) {
                        f0dVarW = uu5Var.w();
                        if (f0dVarW != null) {
                            return;
                        }
                        final byte b3 = 1;
                        ut5Var = new ut5() { // from class: tch
                            @Override // defpackage.ut5
                            public final Object p(Object obj, Object obj2) {
                                byte b4 = b3;
                                woi woiVar = woi.a;
                                short s = i;
                                switch (b4) {
                                    case 0:
                                        ((Integer) obj2).getClass();
                                        int iK = nal.K(s | 1);
                                        h6e.T(wchVar, pr9Var, f5, et5Var4, (uu5) obj, iK, i2);
                                        break;
                                    case 1:
                                        ((Integer) obj2).getClass();
                                        int iK2 = nal.K(s | 1);
                                        h6e.T(wchVar, pr9Var, f5, et5Var4, (uu5) obj, iK2, i2);
                                        break;
                                    default:
                                        ((Integer) obj2).getClass();
                                        int iK3 = nal.K(s | 1);
                                        h6e.T(wchVar, pr9Var, f5, et5Var4, (uu5) obj, iK3, i2);
                                        break;
                                }
                                return woiVar;
                            }
                        };
                    } else {
                        et5 et5Var5 = et5Var4;
                        gt5 gt5Var = (gt5) uu5Var.k(roc.a);
                        zI = uu5Var.i(bchVar) | uu5Var.i(ybhVarA) | ((i5 & 14) == 4);
                        Object objT = uu5Var.T();
                        if (!zI || objT == a13.a) {
                            ja3 ja3Var = null;
                            ybhVar = ybhVarA;
                            rydVar = new ryd(bchVar, ybhVar, wchVar, ja3Var, (byte) 15);
                            wchVar2 = wchVar;
                            uu5Var.t0(rydVar);
                            r4 = ja3Var;
                        } else {
                            r4 = 0;
                            rydVar = objT;
                            ybhVar = ybhVarA;
                            wchVar2 = wchVar;
                        }
                        jn4.h((ut5) rydVar, uu5Var, ybhVar);
                        ul8.c(wchVar2.b, pr9Var, qr4.d(new x3g(1.0f, 400.0f, new a57(4294967297L)), r3).a(qr4.f(ayc.o0(250, 0, r4, 6), 0.0f, 2)), qr4.m(ayc.o0(260, 0, r4, 6), 14).a(qr4.g(ayc.o0(160, 0, r4, 6), 0.0f, 2)), null, ul8.N(-1460287795, new kxe(ybhVar, gt5Var, et5Var5, f5, bchVar, g06.f(uu5Var), wchVar2), uu5Var), uu5Var, 199728, 16);
                        sr9Var2 = pr9Var;
                        f4 = f5;
                        et5Var3 = et5Var5;
                    }
                }
                f0dVarW.d = ut5Var;
            }
            uu5Var.b0();
            sr9Var2 = sr9Var;
            f4 = f3;
            et5Var3 = et5Var2;
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                final byte b4 = 2;
                ut5Var = new ut5() { // from class: tch
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        byte b5 = b4;
                        woi woiVar = woi.a;
                        short s = i;
                        switch (b5) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iK = nal.K(s | 1);
                                h6e.T(wchVar, sr9Var2, f4, et5Var3, (uu5) obj, iK, i2);
                                break;
                            case 1:
                                ((Integer) obj2).getClass();
                                int iK2 = nal.K(s | 1);
                                h6e.T(wchVar, sr9Var2, f4, et5Var3, (uu5) obj, iK2, i2);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iK3 = nal.K(s | 1);
                                h6e.T(wchVar, sr9Var2, f4, et5Var3, (uu5) obj, iK3, i2);
                                break;
                        }
                        return woiVar;
                    }
                };
                f0dVarW.d = ut5Var;
            }
        }
        i7 = i6 | 432;
        f3 = f2;
        i3 = i2 & 8;
        if (i3 != 0) {
            i5 = i7 | 3072;
            et5Var2 = et5Var;
        } else {
            et5Var2 = et5Var;
            if (uu5Var.i(et5Var2)) {
                i4 = 2048;
            } else {
                i4 = 1024;
            }
            i5 = i7 | i4;
        }
        if ((i5 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (uu5Var.Y(i5 & 1, z)) {
            if (i8 != 0) {
                f3 = 16.0f;
            }
            f5 = f3;
            if (i3 != 0) {
                et5Var4 = null;
            } else {
                et5Var4 = et5Var2;
            }
            ybhVarA = wchVar.a();
            pr9Var = pr9.q;
            if (ybhVarA == null) {
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    return;
                }
                final byte b5 = 0;
                ut5Var = new ut5() { // from class: tch
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        byte b6 = b5;
                        woi woiVar = woi.a;
                        short s = i;
                        switch (b6) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iK = nal.K(s | 1);
                                h6e.T(wchVar, pr9Var, f5, et5Var4, (uu5) obj, iK, i2);
                                break;
                            case 1:
                                ((Integer) obj2).getClass();
                                int iK2 = nal.K(s | 1);
                                h6e.T(wchVar, pr9Var, f5, et5Var4, (uu5) obj, iK2, i2);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iK3 = nal.K(s | 1);
                                h6e.T(wchVar, pr9Var, f5, et5Var4, (uu5) obj, iK3, i2);
                                break;
                        }
                        return woiVar;
                    }
                };
            } else {
                bchVar = (bch) uu5Var.k(lch.a);
                if (bchVar == null) {
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        return;
                    }
                    final byte b6 = 1;
                    ut5Var = new ut5() { // from class: tch
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            byte b7 = b6;
                            woi woiVar = woi.a;
                            short s = i;
                            switch (b7) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iK = nal.K(s | 1);
                                    h6e.T(wchVar, pr9Var, f5, et5Var4, (uu5) obj, iK, i2);
                                    break;
                                case 1:
                                    ((Integer) obj2).getClass();
                                    int iK2 = nal.K(s | 1);
                                    h6e.T(wchVar, pr9Var, f5, et5Var4, (uu5) obj, iK2, i2);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iK3 = nal.K(s | 1);
                                    h6e.T(wchVar, pr9Var, f5, et5Var4, (uu5) obj, iK3, i2);
                                    break;
                            }
                            return woiVar;
                        }
                    };
                } else {
                    et5 et5Var6 = et5Var4;
                    gt5 gt5Var2 = (gt5) uu5Var.k(roc.a);
                    zI = uu5Var.i(bchVar) | uu5Var.i(ybhVarA) | ((i5 & 14) == 4);
                    Object objT2 = uu5Var.T();
                    if (zI) {
                        ja3 ja3Var2 = null;
                        ybhVar = ybhVarA;
                        rydVar = new ryd(bchVar, ybhVar, wchVar, ja3Var2, (byte) 15);
                        wchVar2 = wchVar;
                        uu5Var.t0(rydVar);
                        r4 = ja3Var2;
                    } else {
                        ja3 ja3Var3 = null;
                        ybhVar = ybhVarA;
                        rydVar = new ryd(bchVar, ybhVar, wchVar, ja3Var3, (byte) 15);
                        wchVar2 = wchVar;
                        uu5Var.t0(rydVar);
                        r4 = ja3Var3;
                    }
                    jn4.h((ut5) rydVar, uu5Var, ybhVar);
                    ul8.c(wchVar2.b, pr9Var, qr4.d(new x3g(1.0f, 400.0f, new a57(4294967297L)), r3).a(qr4.f(ayc.o0(250, 0, r4, 6), 0.0f, 2)), qr4.m(ayc.o0(260, 0, r4, 6), 14).a(qr4.g(ayc.o0(160, 0, r4, 6), 0.0f, 2)), null, ul8.N(-1460287795, new kxe(ybhVar, gt5Var2, et5Var6, f5, bchVar, g06.f(uu5Var), wchVar2), uu5Var), uu5Var, 199728, 16);
                    sr9Var2 = pr9Var;
                    f4 = f5;
                    et5Var3 = et5Var6;
                }
            }
            f0dVarW.d = ut5Var;
        }
        uu5Var.b0();
        sr9Var2 = sr9Var;
        f4 = f3;
        et5Var3 = et5Var2;
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            final byte b7 = 2;
            ut5Var = new ut5() { // from class: tch
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    byte b8 = b7;
                    woi woiVar = woi.a;
                    short s = i;
                    switch (b8) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iK = nal.K(s | 1);
                            h6e.T(wchVar, sr9Var2, f4, et5Var3, (uu5) obj, iK, i2);
                            break;
                        case 1:
                            ((Integer) obj2).getClass();
                            int iK2 = nal.K(s | 1);
                            h6e.T(wchVar, sr9Var2, f4, et5Var3, (uu5) obj, iK2, i2);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iK3 = nal.K(s | 1);
                            h6e.T(wchVar, sr9Var2, f4, et5Var3, (uu5) obj, iK3, i2);
                            break;
                    }
                    return woiVar;
                }
            };
            f0dVarW.d = ut5Var;
        }
    }

    /* JADX WARN: Code duplicated, block: B:87:0x0191  */
    public static final void U(eh ehVar, final y9h y9hVar, final gt5 gt5Var, final t8g t8gVar, final k9g k9gVar, final et5 et5Var, sr9 sr9Var, uu5 uu5Var, int i) {
        sr9 sr9Var2;
        Integer numValueOf;
        String strE0;
        String strValueOf;
        ehVar.getClass();
        y9hVar.getClass();
        gt5Var.getClass();
        t8gVar.getClass();
        k9gVar.getClass();
        uu5Var.k0(1514046534);
        int i2 = (i & 6) == 0 ? (uu5Var.g(ehVar) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? uu5Var.g(y9hVar) : uu5Var.i(y9hVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.i(gt5Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var.g(t8gVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= uu5Var.g(k9gVar) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= uu5Var.i(et5Var) ? 131072 : 65536;
        }
        int i3 = i2 | 1572864;
        if (uu5Var.Y(i3 & 1, (599187 & i3) != 599186)) {
            final mx6<gcb> mx6Var = ehVar.e;
            String strD0 = ual.d0(R.string.stats_card_over_time, uu5Var);
            final ArrayList arrayList = new ArrayList(rl2.t0(mx6Var, 10));
            for (gcb gcbVar : mx6Var) {
                Integer num = gcbVar.b;
                int i4 = gcbVar.a;
                if (num != null) {
                    int iIntValue = num.intValue();
                    strValueOf = y9hVar instanceof x9h ? x7g.k(iIntValue, TextStyle.FULL_STANDALONE) : x7g.e(new ea8(i4, iIntValue, 1), "yMMMM");
                } else {
                    strValueOf = String.valueOf(i4);
                }
                arrayList.add(strValueOf);
            }
            Object[] objArr = new Object[0];
            Object objT = uu5Var.T();
            Object obj = a13.a;
            if (objT == obj) {
                objT = new anf((byte) 19);
                uu5Var.t0(objT);
            }
            final e4a e4aVar = (e4a) bf3.W(objArr, (et5) objT, uu5Var, 48);
            boolean zG = uu5Var.g(mx6Var) | uu5Var.h(((Boolean) e4aVar.getValue()).booleanValue());
            Object objT2 = uu5Var.T();
            Object obj2 = objT2;
            if (zG || objT2 == obj) {
                ArrayList arrayList2 = new ArrayList(rl2.t0(mx6Var, 10));
                Iterator it = mx6Var.iterator();
                while (it.hasNext()) {
                    gcb gcbVar2 = (gcb) it.next();
                    Iterator it2 = it;
                    arrayList2.add(Integer.valueOf(((Boolean) e4aVar.getValue()).booleanValue() ? gcbVar2.e + gcbVar2.f : gcbVar2.a()));
                    it = it2;
                }
                uu5Var.t0(arrayList2);
                obj2 = arrayList2;
            }
            final List list = (List) obj2;
            list.getClass();
            Integer num2 = (Integer) ql2.U0(list);
            if (num2 == null) {
                numValueOf = null;
            } else {
                if (num2.intValue() <= 0) {
                    num2 = null;
                }
                if (num2 != null) {
                    numValueOf = Integer.valueOf(list.indexOf(num2));
                } else {
                    numValueOf = null;
                }
            }
            boolean zG2 = uu5Var.g(mx6Var);
            Object objT3 = uu5Var.T();
            if (zG2 || objT3 == obj) {
                objT3 = tl8.B(null);
                uu5Var.t0(objT3);
            }
            final e4a e4aVar2 = (e4a) objT3;
            if (numValueOf == null) {
                uu5Var.i0(-785556990);
                uu5Var.r(false);
                strE0 = null;
            } else {
                uu5Var.i0(-785556989);
                strE0 = ual.e0(R.string.stats_busiest, new Object[]{arrayList.get(numValueOf.intValue())}, uu5Var);
                uu5Var.r(false);
            }
            final String strR0 = ql2.R0(ze0.M0(new String[]{strD0, strE0}), ual.d0(R.string.stats_list_separator, uu5Var), null, null, null, 62);
            cz2 cz2VarN = ul8.N(1009100966, new hed(ayc.W(ual.d0(R.string.stats_plays, uu5Var), ual.d0(R.string.stats_most_watched_sort_watch_time, uu5Var)), e4aVar, t8gVar, (byte) 22), uu5Var);
            cz2 cz2VarN2 = ul8.N(-1870180361, new vt5() { // from class: e7g
                /* JADX WARN: Multi-variable type inference failed */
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
                @Override // defpackage.vt5
                public final Object g(Object obj3, Object obj4, Object obj5) {
                    ArrayList arrayList3;
                    int iIntValue2;
                    String strT;
                    uu5 uu5Var2 = (uu5) obj4;
                    int iIntValue3 = ((Integer) obj5).intValue();
                    ((do2) obj3).getClass();
                    boolean z = false;
                    if (uu5Var2.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                        sr9 sr9VarH0 = leg.H0(bv3.e(ttf.f(pr9.q, 1.0f), ayc.e0(1.0f, 400.0f, null, 4), 2), 16.0f, 0.0f, 2);
                        bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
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
                        List list2 = list;
                        boolean zG3 = uu5Var2.g(list2);
                        Object objT4 = uu5Var2.T();
                        jy1 jy1Var = a13.a;
                        if (zG3 || objT4 == jy1Var) {
                            ArrayList arrayList4 = new ArrayList(rl2.t0(list2, 10));
                            Iterator it3 = list2.iterator();
                            while (it3.hasNext()) {
                                arrayList4.add(Float.valueOf(((Number) it3.next()).intValue()));
                            }
                            objT4 = ayc.h0(arrayList4);
                            uu5Var2.t0(objT4);
                        }
                        mx6 mx6Var2 = (mx6) objT4;
                        y9h y9hVar2 = y9hVar;
                        boolean z2 = y9hVar2 instanceof x9h;
                        mx6 mx6Var3 = mx6Var;
                        int iB = z2 ? 12 : ((k0) mx6Var3).b();
                        uu5Var2.i0(696537491);
                        ArrayList arrayList5 = new ArrayList(rl2.t0(list2, 10));
                        Iterator it4 = list2.iterator();
                        while (it4.hasNext()) {
                            int iIntValue4 = ((Number) it4.next()).intValue();
                            if (((Boolean) e4aVar.getValue()).booleanValue()) {
                                uu5Var2.i0(1059332779);
                                uu5Var2.r(false);
                                strT = x7g.d(iIntValue4);
                            } else {
                                uu5Var2.i0(1059333766);
                                strT = lyb.t(iIntValue4, 2, 0, uu5Var2, true);
                                uu5Var2.r(false);
                            }
                            arrayList5.add(strT);
                            z2 = z2;
                        }
                        boolean z3 = z2;
                        uu5Var2.r(false);
                        mx6 mx6VarH0 = ayc.h0(arrayList5);
                        if (e77.i(y9hVar2, v9h.a)) {
                            uu5Var2.i0(1606928618);
                            arrayList3 = new ArrayList(rl2.t0(mx6Var3, 10));
                            Iterator it5 = mx6Var3.iterator();
                            while (it5.hasNext()) {
                                int i5 = ((gcb) it5.next()).a;
                                z1d z1dVar = x7g.a;
                                arrayList3.add(ual.e0(R.string.stats_trend_year_tick, new Object[]{xcg.d1(2, String.valueOf(i5 % 100))}, uu5Var2));
                            }
                            uu5Var2.r(false);
                        } else if (z3) {
                            uu5Var2.i0(1160219159);
                            uu5Var2.r(false);
                            u47 u47Var = new u47(1, 12, 1);
                            ArrayList arrayList6 = new ArrayList(rl2.t0(u47Var, 10));
                            Iterator it6 = u47Var.iterator();
                            while (true) {
                                t47 t47Var = (t47) it6;
                                if (!t47Var.u) {
                                    break;
                                }
                                arrayList6.add(x7g.a(x7g.k(t47Var.nextInt(), TextStyle.NARROW)));
                            }
                            arrayList3 = arrayList6;
                        } else {
                            if (!(y9hVar2 instanceof w9h)) {
                                throw q8k.g(1160213684, uu5Var2, false);
                            }
                            uu5Var2.i0(1160221122);
                            uu5Var2.r(false);
                            arrayList3 = new ArrayList(rl2.t0(mx6Var3, 10));
                            Iterator it7 = mx6Var3.iterator();
                            while (it7.hasNext()) {
                                Integer num3 = ((gcb) it7.next()).b;
                                arrayList3.add(x7g.a(x7g.k(num3 != null ? num3.intValue() : 1, TextStyle.NARROW)));
                            }
                        }
                        mx6 mx6VarH1 = ayc.h0(arrayList3);
                        uu5Var2.i0(696544819);
                        ArrayList arrayList7 = new ArrayList(rl2.t0(mx6Var3, 10));
                        Iterator it8 = mx6Var3.iterator();
                        int i6 = 0;
                        while (true) {
                            boolean zHasNext = it8.hasNext();
                            ArrayList arrayList8 = arrayList;
                            if (!zHasNext) {
                                boolean z4 = z;
                                uu5Var2.r(z4);
                                mx6 mx6VarH2 = ayc.h0(arrayList7);
                                e4a e4aVar3 = e4aVar2;
                                Integer num4 = (Integer) e4aVar3.getValue();
                                boolean zG4 = uu5Var2.g(e4aVar3);
                                Object objT5 = uu5Var2.T();
                                if (zG4 || objT5 == jy1Var) {
                                    objT5 = new axe(e4aVar3, (byte) 5);
                                    uu5Var2.t0(objT5);
                                }
                                String str = strR0;
                                t8g t8gVar2 = t8gVar;
                                pu7.a(mx6Var2, str, t8gVar2, et5Var, null, iB, 0, mx6VarH0, mx6VarH1, mx6VarH2, num4, (gt5) objT5, 0.0f, uu5Var2, 0);
                                Integer num5 = (Integer) e4aVar3.getValue();
                                if (num5 == null || (iIntValue2 = num5.intValue()) < 0 || iIntValue2 >= mx6Var3.size()) {
                                    num5 = null;
                                }
                                if (num5 == null) {
                                    uu5Var2.i0(118318952);
                                    uu5Var2.r(z4);
                                } else {
                                    uu5Var2.i0(118318953);
                                    int iIntValue5 = num5.intValue();
                                    h6e.V((String) arrayList8.get(iIntValue5), (gcb) mx6Var3.get(iIntValue5), y9hVar2, gt5Var, t8gVar2, k9gVar, uu5Var2, 0);
                                    uu5Var2.r(z4);
                                }
                                uu5Var2.r(true);
                                break;
                            }
                            Object next = it8.next();
                            int i7 = i6 + 1;
                            if (i6 < 0) {
                                bn1.b0();
                                throw null;
                            }
                            gcb gcbVar3 = (gcb) next;
                            arrayList7.add(h6e.x0((String) arrayList8.get(i6), new rkb(gcbVar3.a(), gcbVar3.f, gcbVar3.e), uu5Var2));
                            i6 = i7;
                            z = false;
                        }
                    } else {
                        uu5Var2.b0();
                    }
                    return woi.a;
                }
            }, uu5Var);
            sr9Var2 = pr9.q;
            h9g.f(221184 | ((i3 >> 15) & 112), 12, cz2VarN, cz2VarN2, uu5Var, sr9Var2, strD0);
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new o20(ehVar, y9hVar, gt5Var, t8gVar, k9gVar, et5Var, sr9Var2, i);
        }
    }

    public static final void V(final String str, final gcb gcbVar, final y9h y9hVar, final gt5 gt5Var, final t8g t8gVar, final k9g k9gVar, uu5 uu5Var, final int i) {
        f0d f0dVarW;
        ut5 ut5Var;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(1725642617);
        int i2 = i | (uu5Var2.g(str) ? 4 : 2) | (uu5Var2.g(gcbVar) ? 32 : 16) | (uu5Var2.g(y9hVar) ? 256 : 128) | (uu5Var2.i(gt5Var) ? 2048 : 1024) | (uu5Var2.g(t8gVar) ? 16384 : 8192) | (uu5Var2.g(k9gVar) ? 131072 : 65536);
        if (uu5Var2.Y(i2 & 1, (74899 & i2) != 74898)) {
            Integer num = gcbVar.b;
            int i3 = gcbVar.e;
            int i4 = gcbVar.f;
            int i5 = gcbVar.a;
            Object x9hVar = num == null ? new x9h(i5) : new w9h(i5, num.intValue());
            if (x9hVar.equals(y9hVar) || gcbVar.a() <= 0) {
                x9hVar = null;
            }
            pr9 pr9Var = pr9.q;
            sr9 sr9VarJ0 = leg.J0(pr9Var, 0.0f, 8.0f, 0.0f, 0.0f, 13);
            if (x9hVar == null) {
                uu5Var2.i0(-2138877068);
                r(str, new rkb(gcbVar.a(), i4, i3), k9gVar, sr9VarJ0, uu5Var2, (i2 & 14) | 384 | ((i2 >> 6) & 7168));
                uu5Var2.r(false);
                f0dVarW = uu5Var2.w();
                if (f0dVarW == null) {
                    return;
                }
                final byte b2 = 0;
                ut5Var = new ut5(str, gcbVar, y9hVar, gt5Var, t8gVar, k9gVar, i, b2) { // from class: a7g
                    public final /* synthetic */ byte q;
                    public final /* synthetic */ String t;
                    public final /* synthetic */ gcb u;
                    public final /* synthetic */ y9h v;
                    public final /* synthetic */ gt5 w;
                    public final /* synthetic */ t8g x;
                    public final /* synthetic */ k9g y;

                    {
                        this.q = b2;
                    }

                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        byte b3 = this.q;
                        woi woiVar = woi.a;
                        switch (b3) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iK = nal.K(1);
                                h6e.V(this.t, this.u, this.v, this.w, this.x, this.y, (uu5) obj, iK);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iK2 = nal.K(1);
                                h6e.V(this.t, this.u, this.v, this.w, this.x, this.y, (uu5) obj, iK2);
                                break;
                        }
                        return woiVar;
                    }
                };
            } else {
                uu5Var2.i0(-2138764631);
                uu5Var2.r(false);
                sr9 sr9VarJ = ttf.j(ttf.f(sr9VarJ0, 1.0f), 48.0f, 0.0f, 2);
                boolean zI = ((i2 & 7168) == 2048) | uu5Var2.i(x9hVar);
                Object objT = uu5Var2.T();
                jy1 jy1Var = a13.a;
                if (zI || objT == jy1Var) {
                    objT = new ghe((Object) gt5Var, x9hVar, (byte) 14);
                    uu5Var2.t0(objT);
                }
                sr9 sr9VarQ = ayc.q(sr9VarJ, false, str, null, (et5) objT, 13);
                xhd xhdVarA = uhd.a(new ee0(4.0f, true, new ds()), xe8.E, uu5Var2, 48);
                int iHashCode = Long.hashCode(uu5Var2.U);
                scb scbVarM = uu5Var2.m();
                sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarQ);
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
                r(str, new rkb(gcbVar.a(), i4, i3), k9gVar, new xj7(1.0f, false), uu5Var2, (i2 & 14) | 384 | ((i2 >> 6) & 7168));
                t5h t5hVar = k9gVar.i;
                long j = t8gVar.l;
                Object objT2 = uu5Var2.T();
                if (objT2 == jy1Var) {
                    objT2 = new k0g((byte) 11);
                    uu5Var2.t0(objT2);
                }
                r4h.b("›", a8e.a(pr9Var, (gt5) objT2), j, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var, 6, 0, 131064);
                uu5Var2 = uu5Var;
                uu5Var2.r(true);
            }
            f0dVarW.d = ut5Var;
        }
        uu5Var2.b0();
        f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            final byte b3 = 1;
            ut5Var = new ut5(str, gcbVar, y9hVar, gt5Var, t8gVar, k9gVar, i, b3) { // from class: a7g
                public final /* synthetic */ byte q;
                public final /* synthetic */ String t;
                public final /* synthetic */ gcb u;
                public final /* synthetic */ y9h v;
                public final /* synthetic */ gt5 w;
                public final /* synthetic */ t8g x;
                public final /* synthetic */ k9g y;

                {
                    this.q = b3;
                }

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    byte b4 = this.q;
                    woi woiVar = woi.a;
                    switch (b4) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iK = nal.K(1);
                            h6e.V(this.t, this.u, this.v, this.w, this.x, this.y, (uu5) obj, iK);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iK2 = nal.K(1);
                            h6e.V(this.t, this.u, this.v, this.w, this.x, this.y, (uu5) obj, iK2);
                            break;
                    }
                    return woiVar;
                }
            };
            f0dVarW.d = ut5Var;
        }
    }

    public static final void W(eh ehVar, x9h x9hVar, ea8 ea8Var, ea8 ea8Var2, gt5 gt5Var, t8g t8gVar, et5 et5Var, uu5 uu5Var, int i) {
        int i2 = x9hVar.a;
        uu5Var.k0(-490062499);
        int i3 = i | (uu5Var.g(ehVar) ? 4 : 2) | (uu5Var.i(x9hVar) ? 32 : 16) | (uu5Var.i(ea8Var) ? 256 : 128) | (uu5Var.i(ea8Var2) ? 2048 : 1024) | (uu5Var.i(gt5Var) ? 16384 : 8192) | (uu5Var.g(t8gVar) ? 131072 : 65536) | (uu5Var.i(et5Var) ? 1048576 : 524288);
        if (uu5Var.Y(i3 & 1, (599187 & i3) != 599186)) {
            if (ehVar.a.a == 0) {
                uu5Var.i0(-857803305);
                f(0, uu5Var, leg.J0(pr9.q, 0.0f, 0.0f, 0.0f, 12.0f, 7), i2 < ea8Var.q.getYear());
                uu5Var.r(false);
            } else {
                uu5Var.i0(-857697595);
                uu5Var.r(false);
            }
            ea8 ea8Var3 = (ea8Var2 == null || ea8Var2.q.getYear() != i2) ? null : ea8Var2;
            mx6 mx6Var = ehVar.c;
            if (mx6Var == null) {
                uu5Var.i0(-857611354);
            } else {
                uu5Var.i0(-857611353);
                o(mx6Var, ehVar.e, x9hVar.a, ea8Var3, gt5Var, t8gVar, et5Var, uu5Var, i3 & 4186112);
            }
            uu5Var.r(false);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new t34(ehVar, x9hVar, ea8Var, ea8Var2, gt5Var, t8gVar, et5Var, i);
        }
    }

    public static final void X(final eh ehVar, final int i, final Integer num, final t8g t8gVar, final et5 et5Var, uu5 uu5Var, final int i2) {
        f0d f0dVarW;
        ut5 ut5Var;
        int i3;
        boolean z;
        List listN;
        uu5Var.k0(597732030);
        int i4 = i2 | (uu5Var.g(ehVar) ? 4 : 2) | (uu5Var.e(i) ? 32 : 16) | (uu5Var.g(num) ? 256 : 128) | (uu5Var.g(t8gVar) ? 2048 : 1024) | (uu5Var.i(et5Var) ? 16384 : 8192);
        if (uu5Var.Y(i4 & 1, (i4 & 9363) != 9362)) {
            mx6 mx6Var = ehVar.d;
            if (mx6Var != null) {
                if (mx6Var.isEmpty()) {
                    mx6Var = null;
                }
                if (mx6Var != null) {
                    mx6 mx6Var2 = ehVar.h;
                    mx6 mx6Var3 = ehVar.e;
                    int iB = ((k0) mx6Var).b();
                    ArrayList arrayList = new ArrayList(iB);
                    for (int i5 = 0; i5 < iB; i5++) {
                        arrayList.add(Integer.valueOf(i - i5));
                    }
                    int iQ = kk8.Q(rl2.t0(mx6Var3, 10));
                    LinkedHashMap linkedHashMap = new LinkedHashMap(iQ >= 16 ? iQ : 16);
                    for (Object obj : mx6Var3) {
                        linkedHashMap.put(Integer.valueOf(((gcb) obj).a), obj);
                    }
                    Object objT = uu5Var.T();
                    Object obj2 = a13.a;
                    if (objT == obj2) {
                        u47 u47Var = new u47(1, 12, 1);
                        ArrayList arrayList2 = new ArrayList(rl2.t0(u47Var, 10));
                        Iterator it = u47Var.iterator();
                        while (true) {
                            t47 t47Var = (t47) it;
                            if (!t47Var.u) {
                                break;
                            } else {
                                arrayList2.add(x7g.k(t47Var.nextInt(), TextStyle.FULL_STANDALONE));
                            }
                        }
                        uu5Var.t0(arrayList2);
                        objT = arrayList2;
                    }
                    List list = (List) objT;
                    uu5Var.i0(-1105119874);
                    ArrayList arrayList3 = new ArrayList(rl2.t0(arrayList, 10));
                    int size = arrayList.size();
                    int i6 = 0;
                    int i7 = 0;
                    while (i6 < size) {
                        Object obj3 = arrayList.get(i6);
                        int i8 = i6 + 1;
                        int i9 = i7 + 1;
                        if (i7 < 0) {
                            bn1.b0();
                            throw null;
                        }
                        int iIntValue = ((Number) obj3).intValue();
                        uu5Var.i0(-1105115399);
                        Iterable iterable = mx6Var2 != null ? (mx6) ql2.N0(i7, mx6Var2) : null;
                        if (iterable == null) {
                            iterable = mp4.q;
                        }
                        nz6 nz6VarE1 = ql2.E1(iterable);
                        ArrayList arrayList4 = new ArrayList();
                        Iterator it2 = nz6VarE1.iterator();
                        while (true) {
                            oz6 oz6Var = (oz6) it2;
                            i3 = i4;
                            if (!oz6Var.u.hasNext()) {
                                break;
                            }
                            Object next = oz6Var.next();
                            if (((Number) ((mz6) next).b).intValue() > 0) {
                                arrayList4.add(next);
                            }
                            i4 = i3;
                        }
                        ArrayList arrayList5 = new ArrayList(rl2.t0(arrayList4, 10));
                        int size2 = arrayList4.size();
                        int i10 = 0;
                        while (i10 < size2) {
                            Object obj4 = arrayList4.get(i10);
                            int i11 = i10 + 1;
                            int i12 = size2;
                            mz6 mz6Var = (mz6) obj4;
                            arrayList5.add(list.get(mz6Var.a) + " " + lyb.t(((Number) mz6Var.b).intValue(), 2, 0, uu5Var, false));
                            i10 = i11;
                            size2 = i12;
                            list = list;
                        }
                        List list2 = list;
                        uu5Var.r(false);
                        uu5Var.i0(-1105112614);
                        if (arrayList5.isEmpty()) {
                            gcb gcbVar = (gcb) linkedHashMap.get(Integer.valueOf(iIntValue));
                            z = false;
                            listN = bn1.N(lyb.t(gcbVar != null ? gcbVar.a() : 0, 2, 0, uu5Var, false));
                        } else {
                            z = false;
                            listN = arrayList5;
                        }
                        List list3 = listN;
                        uu5Var.r(z);
                        arrayList3.add(iIntValue + ": " + ql2.R0(list3, "; ", null, null, null, 62));
                        i7 = i9;
                        i6 = i8;
                        i4 = i3;
                        list = list2;
                    }
                    int i13 = i4;
                    int i14 = 0;
                    uu5Var.r(false);
                    boolean zG = uu5Var.g(mx6Var);
                    Object objT2 = uu5Var.T();
                    if (zG || objT2 == obj2) {
                        ArrayList arrayListU0 = rl2.u0(mx6Var);
                        ArrayList arrayList6 = new ArrayList(rl2.t0(arrayListU0, 10));
                        int size3 = arrayListU0.size();
                        int i15 = 0;
                        while (i15 < size3) {
                            Object obj5 = arrayListU0.get(i15);
                            i15++;
                            arrayList6.add(new cb6(((Number) obj5).intValue(), null));
                        }
                        objT2 = ayc.h0(arrayList6);
                        uu5Var.t0(objT2);
                    }
                    mx6 mx6Var4 = (mx6) objT2;
                    sr9 sr9VarV = ttf.v(pr9.q, 0.0f, 264.0f, 1);
                    Object objT3 = uu5Var.T();
                    if (objT3 == obj2) {
                        u47 u47Var2 = new u47(1, 12, 1);
                        ArrayList arrayList7 = new ArrayList(rl2.t0(u47Var2, 10));
                        Iterator it3 = u47Var2.iterator();
                        while (true) {
                            t47 t47Var2 = (t47) it3;
                            if (!t47Var2.u) {
                                break;
                            } else {
                                arrayList7.add(x7g.a(x7g.k(t47Var2.nextInt(), TextStyle.NARROW)));
                            }
                        }
                        objT3 = ayc.h0(arrayList7);
                        uu5Var.t0(objT3);
                    }
                    mx6 mx6Var5 = (mx6) objT3;
                    ArrayList arrayList8 = new ArrayList(rl2.t0(arrayList, 10));
                    int size4 = arrayList.size();
                    while (i14 < size4) {
                        Object obj6 = arrayList.get(i14);
                        i14++;
                        arrayList8.add(String.valueOf(((Number) obj6).intValue()));
                    }
                    int i16 = i13 >> 3;
                    as4.j(mx6Var4, 12, t8gVar, et5Var, sr9VarV, 0.0f, 4.0f, mx6Var5, ayc.h0(arrayList8), null, ayc.h0(arrayList3), null, num, null, null, uu5Var, (i16 & 896) | 12607536 | (i16 & 7168), 27168);
                }
                f0dVarW.d = ut5Var;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                final byte b2 = 0;
                ut5Var = new ut5(ehVar, i, num, t8gVar, et5Var, i2, b2) { // from class: z6g
                    public final /* synthetic */ byte q;
                    public final /* synthetic */ eh t;
                    public final /* synthetic */ int u;
                    public final /* synthetic */ Integer v;
                    public final /* synthetic */ t8g w;
                    public final /* synthetic */ et5 x;

                    {
                        this.q = b2;
                    }

                    @Override // defpackage.ut5
                    public final Object p(Object obj7, Object obj8) {
                        byte b3 = this.q;
                        woi woiVar = woi.a;
                        switch (b3) {
                            case 0:
                                ((Integer) obj8).getClass();
                                int iK = nal.K(1);
                                h6e.X(this.t, this.u, this.v, this.w, this.x, (uu5) obj7, iK);
                                break;
                            default:
                                ((Integer) obj8).getClass();
                                int iK2 = nal.K(1);
                                h6e.X(this.t, this.u, this.v, this.w, this.x, (uu5) obj7, iK2);
                                break;
                        }
                        return woiVar;
                    }
                };
                f0dVarW.d = ut5Var;
            }
            return;
        }
        uu5Var.b0();
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            final byte b3 = 1;
            ut5Var = new ut5(ehVar, i, num, t8gVar, et5Var, i2, b3) { // from class: z6g
                public final /* synthetic */ byte q;
                public final /* synthetic */ eh t;
                public final /* synthetic */ int u;
                public final /* synthetic */ Integer v;
                public final /* synthetic */ t8g w;
                public final /* synthetic */ et5 x;

                {
                    this.q = b3;
                }

                @Override // defpackage.ut5
                public final Object p(Object obj7, Object obj8) {
                    byte b4 = this.q;
                    woi woiVar = woi.a;
                    switch (b4) {
                        case 0:
                            ((Integer) obj8).getClass();
                            int iK = nal.K(1);
                            h6e.X(this.t, this.u, this.v, this.w, this.x, (uu5) obj7, iK);
                            break;
                        default:
                            ((Integer) obj8).getClass();
                            int iK2 = nal.K(1);
                            h6e.X(this.t, this.u, this.v, this.w, this.x, (uu5) obj7, iK2);
                            break;
                    }
                    return woiVar;
                }
            };
            f0dVarW.d = ut5Var;
        }
    }

    public static final void Y(ecb ecbVar, y9h y9hVar, ea8 ea8Var, gt5 gt5Var, t8g t8gVar, k9g k9gVar, et5 et5Var, boolean z, ArrayList arrayList, et5 et5Var2, sr9 sr9Var, zd9 zd9Var, uu5 uu5Var, int i) {
        int i2;
        ea8 ea8Var2;
        gt5 gt5Var2;
        sr9 sr9Var2;
        cz2 cz2VarN;
        y9hVar.getClass();
        ea8Var.getClass();
        gt5Var.getClass();
        t8gVar.getClass();
        k9gVar.getClass();
        et5Var2.getClass();
        uu5Var.k0(-1642763928);
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(ecbVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? uu5Var.g(y9hVar) : uu5Var.i(y9hVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            ea8Var2 = ea8Var;
            i2 |= uu5Var.i(ea8Var2) ? 256 : 128;
        } else {
            ea8Var2 = ea8Var;
        }
        if ((i & 3072) == 0) {
            gt5Var2 = gt5Var;
            i2 |= uu5Var.i(gt5Var2) ? 2048 : 1024;
        } else {
            gt5Var2 = gt5Var;
        }
        if ((i & 24576) == 0) {
            i2 |= uu5Var.g(t8gVar) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= uu5Var.g(k9gVar) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= uu5Var.i(et5Var) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= uu5Var.h(z) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= (134217728 & i) == 0 ? uu5Var.g(arrayList) : uu5Var.i(arrayList) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i2 |= uu5Var.i(et5Var2) ? 536870912 : 268435456;
        }
        int i3 = 306783379 & i2;
        int i4 = i2;
        byte b2 = 0;
        if (uu5Var.Y(i4 & 1, (i3 == 306783378 && ((6 | (uu5Var.e(zd9Var.ordinal()) ? ' ' : (char) 16)) & 19) == 18) ? false : true)) {
            boolean z2 = y9hVar instanceof v9h;
            eh ehVar = ecbVar.C;
            String strD0 = ual.d0(R.string.stats_card_your_days, uu5Var);
            if (!z2 || arrayList.isEmpty()) {
                uu5Var.i0(1572889854);
                uu5Var.r(false);
                cz2VarN = null;
            } else {
                uu5Var.i0(1572785973);
                cz2VarN = ul8.N(-988815773, new f7g(t8gVar, et5Var2, b2), uu5Var);
                uu5Var.r(false);
            }
            cz2 cz2Var = cz2VarN;
            cz2 cz2VarN2 = ul8.N(740779865, new l10(arrayList, y9hVar, t8gVar, ehVar, zd9Var, gt5Var2, ecbVar, z2, ea8Var2, k9gVar, et5Var, z), uu5Var);
            pr9 pr9Var = pr9.q;
            h9g.f(196656, 12, cz2Var, cz2VarN2, uu5Var, pr9Var, strD0);
            sr9Var2 = pr9Var;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new xuc(ecbVar, y9hVar, ea8Var, gt5Var, t8gVar, k9gVar, et5Var, z, arrayList, et5Var2, sr9Var2, zd9Var, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005f  */
    /* JADX WARN: Code duplicated, block: B:29:0x008e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0053, code lost:
    
        if (r13 != r6) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0077, code lost:
    
        if (r13 == r6) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0079, code lost:
    
        return r6;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0077 -> B:24:0x007a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object Z(defpackage.la3 r13) {
        /*
            boolean r0 = r13 instanceof defpackage.aig
            if (r0 == 0) goto L13
            r0 = r13
            aig r0 = (defpackage.aig) r0
            int r1 = r0.y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.y = r1
            goto L18
        L13:
            aig r0 = new aig
            r0.<init>(r13)
        L18:
            java.lang.Object r13 = r0.x
            int r1 = r0.y
            r2 = 14
            r3 = 0
            r4 = 2
            r5 = 1
            jc3 r6 = defpackage.jc3.q
            if (r1 == 0) goto L3c
            if (r1 == r5) goto L38
            if (r1 != r4) goto L31
            int r1 = r0.w
            long r7 = r0.v
            defpackage.d26.N(r13)
            goto L7a
        L31:
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r13)
            r13 = 0
            return r13
        L38:
            defpackage.d26.N(r13)
            goto L55
        L3c:
            defpackage.d26.N(r13)
            p60 r13 = new p60
            r13.<init>(r2)
            r0.y = r5
            yb3 r1 = r0.t
            r1.getClass()
            xr9 r1 = defpackage.rn3.B(r1)
            java.lang.Object r13 = r1.K(r0, r13)
            if (r13 == r6) goto L79
        L55:
            java.lang.Number r13 = (java.lang.Number) r13
            long r7 = r13.longValue()
            r1 = r3
        L5c:
            r13 = 3
            if (r1 >= r13) goto L8e
            p60 r13 = new p60
            r13.<init>(r2)
            r0.v = r7
            r0.w = r1
            r0.y = r4
            yb3 r9 = r0.t
            r9.getClass()
            xr9 r9 = defpackage.rn3.B(r9)
            java.lang.Object r13 = r9.K(r0, r13)
            if (r13 != r6) goto L7a
        L79:
            return r6
        L7a:
            java.lang.Number r13 = (java.lang.Number) r13
            long r9 = r13.longValue()
            long r7 = r9 - r7
            r11 = 24000000(0x16e3600, double:1.18575755E-316)
            int r13 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            if (r13 > 0) goto L8b
            int r1 = r1 + r5
            goto L8c
        L8b:
            r1 = r3
        L8c:
            r7 = r9
            goto L5c
        L8e:
            woi r13 = defpackage.woi.a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h6e.Z(la3):java.lang.Object");
    }

    public static final void a(eh ehVar, y9h y9hVar, ea8 ea8Var, gt5 gt5Var, t8g t8gVar, k9g k9gVar, et5 et5Var, uu5 uu5Var, int i) {
        ea8 ea8Var2;
        uu5 uu5Var2;
        ea8 ea8Var3;
        Object next;
        String strL;
        t8g t8gVar2;
        boolean z;
        uu5Var.k0(1452657065);
        int i2 = (uu5Var.i(et5Var) ? 1048576 : 524288) | i | (uu5Var.g(ehVar) ? 4 : 2) | (uu5Var.g(y9hVar) ? 32 : 16) | (uu5Var.i(ea8Var) ? 256 : 128) | (uu5Var.i(gt5Var) ? 2048 : 1024) | (uu5Var.g(t8gVar) ? 16384 : 8192) | (uu5Var.g(k9gVar) ? 131072 : 65536);
        if (uu5Var.Y(i2 & 1, (599187 & i2) != 599186)) {
            wu3 wu3Var = ehVar.a.e;
            ea8 ea8Var4 = wu3Var != null ? wu3Var.a : null;
            int i3 = i2 & 14;
            boolean z2 = i3 == 4;
            Object objT = uu5Var.T();
            if (z2 || objT == a13.a) {
                mx6 mx6Var = ehVar.h;
                if (mx6Var != null) {
                    s47 s47VarW = zsk.W(bn1.E(mx6Var));
                    ArrayList arrayList = new ArrayList();
                    Iterator it = s47VarW.iterator();
                    while (true) {
                        t47 t47Var = (t47) it;
                        if (!t47Var.u) {
                            break;
                        }
                        int iNextInt = t47Var.nextInt();
                        u47 u47VarE = bn1.E((Collection) mx6Var.get(iNextInt));
                        ea8 ea8Var5 = ea8Var4;
                        ArrayList arrayList2 = new ArrayList(rl2.t0(u47VarE, 10));
                        Iterator it2 = u47VarE.iterator();
                        while (true) {
                            t47 t47Var2 = (t47) it2;
                            Iterator it3 = it2;
                            if (t47Var2.u) {
                                int iNextInt2 = t47Var2.nextInt();
                                arrayList2.add(new k3b(Integer.valueOf((iNextInt * 12) + iNextInt2), ((List) mx6Var.get(iNextInt)).get(iNextInt2)));
                                it2 = it3;
                            }
                        }
                        vl2.x0(arrayList, arrayList2);
                        ea8Var4 = ea8Var5;
                    }
                    ea8Var3 = ea8Var4;
                    ArrayList arrayList3 = new ArrayList();
                    int size = arrayList.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList.get(i4);
                        i4++;
                        if (((Number) ((k3b) obj).t).intValue() > 0) {
                            arrayList3.add(obj);
                        }
                    }
                    Iterator it4 = arrayList3.iterator();
                    if (it4.hasNext()) {
                        next = it4.next();
                        if (it4.hasNext()) {
                            int iIntValue = ((Number) ((k3b) next).t).intValue();
                            do {
                                Object next2 = it4.next();
                                int iIntValue2 = ((Number) ((k3b) next2).t).intValue();
                                if (iIntValue < iIntValue2) {
                                    next = next2;
                                    iIntValue = iIntValue2;
                                }
                            } while (it4.hasNext());
                        }
                    } else {
                        next = null;
                    }
                    k3b k3bVar = (k3b) next;
                    objT = k3bVar != null ? (Integer) k3bVar.q : null;
                } else {
                    ea8Var3 = ea8Var4;
                    objT = null;
                }
                uu5Var.t0(objT);
            } else {
                ea8Var3 = ea8Var4;
            }
            Integer num = (Integer) objT;
            if (y9hVar instanceof v9h) {
                uu5Var.i0(16598080);
                if (num == null) {
                    uu5Var.i0(16598079);
                    z = false;
                    uu5Var.r(false);
                    strL = null;
                } else {
                    z = false;
                    strL = cg5.l(uu5Var, 16598080, R.string.stats_heat_busiest_month, uu5Var, false);
                }
                uu5Var.r(z);
            } else {
                uu5Var.i0(16688290);
                if (ea8Var3 == null) {
                    uu5Var.i0(16688289);
                    uu5Var.r(false);
                    strL = null;
                } else {
                    strL = cg5.l(uu5Var, 16688290, R.string.stats_heat_busiest_day, uu5Var, false);
                }
                uu5Var.r(false);
            }
            String str = strL;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarH0 = leg.H0(bv3.e(ttf.f(pr9Var, 1.0f), ayc.e0(1.0f, 400.0f, null, 4), 2), 16.0f, 0.0f, 2);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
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
            if (y9hVar instanceof w9h) {
                uu5Var.i0(2088602890);
                p(ehVar, (w9h) y9hVar, ea8Var, ea8Var3, t8gVar, k9gVar, et5Var, uu5Var, 4187134 & i2);
                uu5Var.r(false);
                ea8Var2 = ea8Var;
            } else {
                ea8 ea8Var6 = ea8Var3;
                if (y9hVar instanceof x9h) {
                    uu5Var.i0(2088606481);
                    int i5 = i2 << 3;
                    W(ehVar, (x9h) y9hVar, ea8Var, ea8Var6, gt5Var, t8gVar, et5Var, uu5Var, (i2 & 1022) | (57344 & i5) | (i5 & 458752) | (3670016 & i2));
                    ea8Var2 = ea8Var;
                    uu5Var.r(false);
                } else {
                    ea8Var2 = ea8Var;
                    if (!e77.i(y9hVar, v9h.a)) {
                        throw q8k.g(2088601476, uu5Var, false);
                    }
                    uu5Var.i0(2088610208);
                    X(ehVar, ea8Var2.q.getYear(), num, t8gVar, et5Var, uu5Var, i3 | ((i2 >> 3) & 7168) | ((i2 >> 6) & 57344));
                    t8gVar2 = t8gVar;
                    uu5Var2 = uu5Var;
                    uu5Var2.r(false);
                }
                as4.k(t8gVar2, leg.J0(pr9Var, 0.0f, 12.0f, 0.0f, 0.0f, 13), str, uu5Var2, (i2 >> 12) & 14);
                uu5Var2.r(true);
            }
            t8gVar2 = t8gVar;
            uu5Var2 = uu5Var;
            as4.k(t8gVar2, leg.J0(pr9Var, 0.0f, 12.0f, 0.0f, 0.0f, 13), str, uu5Var2, (i2 >> 12) & 14);
            uu5Var2.r(true);
        } else {
            ea8Var2 = ea8Var;
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new t34(ehVar, y9hVar, ea8Var2, gt5Var, t8gVar, k9gVar, et5Var, i);
        }
    }

    public static void a0(yr5 yr5Var, Object[] objArr) {
        SQLiteProgram sQLiteProgram = yr5Var.q;
        int length = objArr.length;
        int i = 0;
        while (i < length) {
            Object obj = objArr[i];
            i++;
            if (obj == null) {
                yr5Var.j(i);
            } else if (obj instanceof byte[]) {
                sQLiteProgram.bindBlob(i, (byte[]) obj);
            } else if (obj instanceof Float) {
                yr5Var.h(((Number) obj).floatValue(), i);
            } else if (obj instanceof Double) {
                yr5Var.h(((Number) obj).doubleValue(), i);
            } else if (obj instanceof Long) {
                yr5Var.e(i, ((Number) obj).longValue());
            } else if (obj instanceof Integer) {
                yr5Var.e(i, ((Number) obj).intValue());
            } else if (obj instanceof Short) {
                yr5Var.e(i, ((Number) obj).shortValue());
            } else if (obj instanceof Byte) {
                yr5Var.e(i, ((Number) obj).byteValue());
            } else if (obj instanceof String) {
                sQLiteProgram.bindString(i, (String) obj);
            } else {
                if (!(obj instanceof Boolean)) {
                    throw new IllegalArgumentException("Cannot bind " + obj + " at index " + i + " Supported types: Null, ByteArray, Float, Double, Long, Int, Short, Byte, String");
                }
                yr5Var.e(i, ((Boolean) obj).booleanValue() ? 1L : 0L);
            }
        }
    }

    public static final void b(String str, String str2, uu5 uu5Var, int i) {
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-479475383);
        int i2 = i | (uu5Var2.g(str) ? 4 : 2) | (uu5Var2.g(str2) ? 32 : 16);
        if (uu5Var2.Y(i2 & 1, (i2 & 19) != 18)) {
            zk4 zk4Var = sl8.a;
            t5h t5hVarA = t5h.a(((pl8) uu5Var2.k(zk4Var)).b.l, 0L, 0L, po5.z, null, 0L, null, 0L, null, null, 0, 16777147);
            long j = ((pl8) uu5Var2.k(zk4Var)).a.s;
            xhd xhdVarA = uhd.a(new ee0(12.0f, true, new ds()), xe8.D, uu5Var2, 0);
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
            tl8.P(akd.y, uu5Var2, xhdVarA);
            tl8.P(akd.x, uu5Var2, scbVarM);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF0);
            String str3 = str == null ? "" : str;
            if (1.0f <= 0.0d) {
                h17.a("invalid weight; must be greater than zero");
            }
            float f2 = 1.0f;
            r4h.b(str3, new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), j, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVarA, uu5Var, 0, 0, 131064);
            String str4 = str2 == null ? "" : str2;
            if (1.0f <= 0.0d) {
                h17.a("invalid weight; must be greater than zero");
            }
            if (1.0f > Float.MAX_VALUE) {
                f2 = Float.MAX_VALUE;
            }
            r4h.b(str4, new xj7(f2, true), j, null, 0L, null, null, 0L, null, new xyg(6), 0L, 0, false, 0, 0, null, t5hVarA, uu5Var, 0, 0, 130040);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new hz0(str, str2, i, (byte) 8);
        }
    }

    public static final pzg b0(pz3 pz3Var) {
        e0h e0hVar;
        nzg nzgVar = new nzg();
        ick.H0(pz3Var, rzg.a, new tof(new tof((Object) nzgVar, (byte) 14), new kne(1, nzgVar, nzg.class, "addFilter", "addFilter$androidx_compose_foundation_foundation(Lkotlin/jvm/functions/Function1;)V", 0, (byte) 17)));
        p3a p3aVar = new p3a();
        p3a p3aVar2 = nzgVar.a;
        Object[] objArr = p3aVar2.a;
        int i = p3aVar2.b;
        int i2 = 0;
        boolean z = true;
        ozg ozgVar = null;
        while (true) {
            e0hVar = e0h.b;
            if (i2 >= i) {
                break;
            }
            ozg ozgVar2 = (ozg) objArr[i2];
            if (!z || ozgVar2 != e0hVar) {
                if (ozgVar2 == e0hVar && ozgVar == e0hVar) {
                    z = false;
                } else {
                    if (ozgVar2 != e0hVar) {
                        p3a p3aVar3 = nzgVar.b;
                        Object[] objArr2 = p3aVar3.a;
                        int i3 = p3aVar3.b;
                        int i4 = 0;
                        while (true) {
                            if (i4 < i3) {
                                if (((Boolean) ((gt5) objArr2[i4]).j(ozgVar2)).booleanValue()) {
                                    i4++;
                                } else {
                                    z = false;
                                }
                            }
                        }
                    }
                    p3aVar.b(ozgVar2);
                    z = false;
                    ozgVar = ozgVar2;
                }
            }
            i2++;
        }
        if (((ozg) (p3aVar.j() ? null : p3aVar.a[p3aVar.b - 1])) == e0hVar) {
            p3aVar.m(p3aVar.b - 1);
        }
        n3a n3aVar = p3aVar.c;
        if (n3aVar == null) {
            n3aVar = new n3a(p3aVar);
            p3aVar.c = n3aVar;
        }
        return new pzg(n3aVar);
    }

    public static final void c(int i, uu5 uu5Var, String str) {
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-1675520899);
        int i2 = i | (uu5Var.g(str) ? 4 : 2);
        if (uu5Var2.Y(i2 & 1, (i2 & 3) != 2)) {
            sr9 sr9VarF0 = leg.F0(ttf.d(pr9.q, 1.0f), 32.0f);
            wa9 wa9VarC = tn1.c(xe8.y, false);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarF0);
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
            tl8.P(akd.w, uu5Var2, sr9VarF1);
            zk4 zk4Var = sl8.a;
            r4h.b(str, null, ((pl8) uu5Var2.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, new xyg(3), 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.j, uu5Var2, i2 & 14, 0, 130042);
            uu5Var2 = uu5Var2;
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new bda(str, i, (byte) 20);
        }
    }

    public static t1f c0(int i, int i2, String str) {
        str.getClass();
        return new t1f(wh9.w, str, Integer.valueOf(i), Integer.valueOf(i2));
    }

    public static final void d(int i, uu5 uu5Var, sr9 sr9Var, String str) {
        sr9 sr9Var2;
        uu5 uu5Var2 = uu5Var;
        String str2 = str;
        str2.getClass();
        uu5Var2.k0(672499315);
        int i2 = i | (uu5Var2.g(str2) ? 4 : 2) | 48;
        if (uu5Var2.Y(i2 & 1, (i2 & 19) != 18)) {
            wa9 wa9VarC = tn1.c(xe8.y, false);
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
            tl8.P(akd.y, uu5Var2, wa9VarC);
            tl8.P(akd.x, uu5Var2, scbVarM);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF0);
            zk4 zk4Var = sl8.a;
            r4h.b(str, null, ((pl8) uu5Var2.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.k, uu5Var2, i2 & 14, 0, 131066);
            str2 = str;
            uu5Var2 = uu5Var2;
            uu5Var2.r(true);
            sr9Var2 = pr9Var;
        } else {
            uu5Var2.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new md(str2, sr9Var2, i, (byte) 9);
        }
    }

    public static boolean d0(rx6 rx6Var, Object obj) {
        if (rx6Var == obj) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        try {
            return rx6Var.size() == set.size() && rx6Var.containsAll(set);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0069  */
    /* JADX WARN: Code duplicated, block: B:36:0x006f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0077  */
    /* JADX WARN: Code duplicated, block: B:39:0x007a  */
    /* JADX WARN: Code duplicated, block: B:43:0x0087  */
    /* JADX WARN: Code duplicated, block: B:44:0x0089  */
    /* JADX WARN: Code duplicated, block: B:47:0x0092 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x0094  */
    /* JADX WARN: Code duplicated, block: B:49:0x0097  */
    /* JADX WARN: Code duplicated, block: B:51:0x009a  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:56:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:58:? A[RETURN, SYNTHETIC] */
    public static final void e(gce gceVar, h3b h3bVar, String str, gce gceVar2, et5 et5Var, float f2, yi1 yi1Var, uu5 uu5Var, int i, int i2) {
        float f3;
        int i3;
        yi1 yi1Var2;
        int i4;
        int i5;
        boolean z;
        float f4;
        yi1 yi1Var3;
        f0d f0dVarW;
        float f5;
        uu5Var.k0(45149023);
        int i6 = i | (uu5Var.i(h3bVar) ? 32 : 16) | (uu5Var.g(str) ? 256 : 128) | (uu5Var.e(gceVar2 == null ? -1 : gceVar2.ordinal()) ? 2048 : 1024) | (uu5Var.i(et5Var) ? 16384 : 8192);
        int i7 = i2 & 32;
        if (i7 == 0) {
            if ((i & 196608) == 0) {
                f3 = f2;
                i6 |= uu5Var.d(f3) ? 131072 : 65536;
            }
            i3 = i2 & 64;
            if (i3 != 0) {
                i5 = i6 | 1572864;
                yi1Var2 = yi1Var;
            } else {
                yi1Var2 = yi1Var;
                if (uu5Var.g(yi1Var2)) {
                    i4 = 1048576;
                } else {
                    i4 = 524288;
                }
                i5 = i6 | i4;
            }
            if ((599187 & i5) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var.Y(i5 & 1, z)) {
                if (i7 != 0) {
                    f5 = 32.0f;
                } else {
                    f5 = f3;
                }
                if (i3 != 0) {
                    yi1Var2 = null;
                }
                sr9 sr9VarG = dtk.g(pr9.q, new z3g(12.0f, 12.0f, 12.0f, 12.0f));
                sr9VarG.getClass();
                sr9 sr9VarP = ttf.p(leg.F0(ayc.q(v7h.O(sr9VarG, new k08((Object) gceVar, (Object) gceVar2, (byte) 25)), false, null, new hgd(0), et5Var, 11), 8.0f), f5);
                int i8 = i5 >> 3;
                yi1 yi1Var4 = yi1Var2;
                dq4.d(h3bVar, str, sr9VarP, null, null, 0.0f, yi1Var4, uu5Var, 8 | (i8 & 14) | (i8 & 112) | (i5 & 3670016), 56);
                f4 = f5;
                yi1Var3 = yi1Var4;
            } else {
                uu5Var.b0();
                f4 = f3;
                yi1Var3 = yi1Var2;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new yu6(gceVar, h3bVar, str, gceVar2, et5Var, f4, yi1Var3, i, i2);
            }
        }
        i6 |= 196608;
        f3 = f2;
        i3 = i2 & 64;
        if (i3 != 0) {
            i5 = i6 | 1572864;
            yi1Var2 = yi1Var;
        } else {
            yi1Var2 = yi1Var;
            if (uu5Var.g(yi1Var2)) {
                i4 = 1048576;
            } else {
                i4 = 524288;
            }
            i5 = i6 | i4;
        }
        if ((599187 & i5) != 599186) {
            z = true;
        } else {
            z = false;
        }
        if (uu5Var.Y(i5 & 1, z)) {
            if (i7 != 0) {
                f5 = 32.0f;
            } else {
                f5 = f3;
            }
            if (i3 != 0) {
                yi1Var2 = null;
            }
            sr9 sr9VarG2 = dtk.g(pr9.q, new z3g(12.0f, 12.0f, 12.0f, 12.0f));
            sr9VarG2.getClass();
            sr9 sr9VarP2 = ttf.p(leg.F0(ayc.q(v7h.O(sr9VarG2, new k08((Object) gceVar, (Object) gceVar2, (byte) 25)), false, null, new hgd(0), et5Var, 11), 8.0f), f5);
            int i9 = i5 >> 3;
            yi1 yi1Var5 = yi1Var2;
            dq4.d(h3bVar, str, sr9VarP2, null, null, 0.0f, yi1Var5, uu5Var, 8 | (i9 & 14) | (i9 & 112) | (i5 & 3670016), 56);
            f4 = f5;
            yi1Var3 = yi1Var5;
        } else {
            uu5Var.b0();
            f4 = f3;
            yi1Var3 = yi1Var2;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new yu6(gceVar, h3bVar, str, gceVar2, et5Var, f4, yi1Var3, i, i2);
        }
    }

    public static String e0(rt1 rt1Var) {
        byte[] bArr;
        int size = rt1Var.size();
        if (size == 0) {
            bArr = l67.a;
        } else {
            byte[] bArr2 = new byte[size];
            rt1Var.d(size, bArr2);
            bArr = bArr2;
        }
        return f0(bArr);
    }

    public static final void f(int i, uu5 uu5Var, sr9 sr9Var, boolean z) {
        uu5Var.k0(-1685951762);
        int i2 = (uu5Var.h(z) ? 4 : 2) | i | (uu5Var.g(sr9Var) ? 32 : 16);
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            String strD0 = ual.d0(z ? R.string.stats_empty_past_period : R.string.stats_empty_period, uu5Var);
            zk4 zk4Var = sl8.a;
            r4h.b(strD0, sr9Var, ((pl8) uu5Var.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.k, uu5Var, i2 & 112, 0, 131064);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new gu(z, sr9Var, i, (byte) 8);
        }
    }

    public static String f0(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length);
        for (byte b2 : bArr) {
            if (b2 == 34) {
                sb.append("\\\"");
            } else if (b2 == 39) {
                sb.append("\\'");
            } else if (b2 != 92) {
                switch (b2) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        sb.append("\\r");
                        break;
                    default:
                        if (b2 < 32 || b2 > 126) {
                            sb.append('\\');
                            sb.append((char) (((b2 >>> 6) & 3) + 48));
                            sb.append((char) (((b2 >>> 3) & 7) + 48));
                            sb.append((char) ((b2 & 7) + 48));
                        } else {
                            sb.append((char) b2);
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    public static final void g(int i, uu5 uu5Var, String str) {
        boolean z;
        sr9 sr9VarW;
        uu5Var.k0(-1874101639);
        int i2 = (uu5Var.g(str) ? 4 : 2) | i;
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            zk4 zk4Var = sl8.a;
            cn2 cn2Var = ((pl8) uu5Var.k(zk4Var)).a;
            if (((Boolean) uu5Var.k(n86.a)).booleanValue()) {
                uu5Var.i0(-1420374279);
                z = uu5Var.k(n86.d) != null;
                uu5Var.r(false);
            } else {
                uu5Var.i0(-1081928452);
                uu5Var.r(false);
                z = false;
            }
            jhd jhdVar = khd.a;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarG = dtk.g(pr9Var, jhdVar);
            if (z) {
                uu5Var.i0(-1420370137);
                sr9VarW = n86.h(uu5Var, pr9Var);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-1420369184);
                uu5Var.r(false);
                sr9VarW = v76.w(pr9Var, cn2Var.G, qt.e);
            }
            r4h.b(str, leg.G0(sr9VarG.K(sr9VarW), 12.0f, 4.0f), cn2Var.q, null, 0L, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, t5h.a(((pl8) uu5Var.k(zk4Var)).b.n, 0L, qt.D(12), po5.z, null, 0L, null, 0L, null, null, 0, 16777209), uu5Var, i2 & 14, 24576, 114680);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new bda(str, i, (byte) 17);
        }
    }

    public static final float g0(u4h u4hVar, int i) {
        if (i < 0) {
            return 0.0f;
        }
        t4h t4hVar = u4hVar.a;
        q1a q1aVar = u4hVar.b;
        if (t4hVar.a.t.length() == 0) {
            return 0.0f;
        }
        int iMin = Math.min(q1aVar.d(i), Math.min(q1aVar.b - 1, q1aVar.f - 1));
        if (i > q1aVar.c(iMin, false)) {
            return 0.0f;
        }
        q1aVar.l(iMin);
        ArrayList arrayList = q1aVar.h;
        o3b o3bVar = (o3b) arrayList.get(d26.v(iMin, arrayList));
        return o3bVar.a.e(iMin - o3bVar.d);
    }

    public static final void h(jw6 jw6Var, String str, ea6 ea6Var, et5 et5Var, sr9 sr9Var, uu5 uu5Var, int i, int i2) {
        sr9 sr9Var2;
        int i3;
        sr9 sr9Var3;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-154459134);
        int i4 = (uu5Var2.g(jw6Var) ? 4 : 2) | i | (uu5Var2.g(str) ? 32 : 16) | (uu5Var2.g(ea6Var) ? 256 : 128);
        if ((i & 3072) == 0) {
            i4 |= uu5Var2.i(et5Var) ? 2048 : 1024;
        }
        int i5 = i2 & 16;
        if (i5 != 0) {
            i3 = i4 | 24576;
            sr9Var2 = sr9Var;
        } else {
            sr9Var2 = sr9Var;
            i3 = i4 | (uu5Var2.g(sr9Var2) ? 16384 : 8192);
        }
        if (uu5Var2.Y(i3 & 1, (i3 & 9363) != 9362)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9Var4 = i5 != 0 ? pr9Var : sr9Var2;
            sr9 sr9VarQ = ayc.q(dtk.g(sr9Var4, khd.a), false, null, new hgd(0), et5Var, 11);
            yk6 yk6Var = x57.a;
            sr9Var3 = sr9Var4;
            int i6 = i3;
            sr9 sr9VarI = n86.i(ttf.p(sr9VarQ.K(lm9.q), 34.0f), ea6Var, 1.0f, ((pl8) uu5Var2.k(sl8.a)).a.G, null, false, uu5Var, ((i3 >> 3) & 112) | 384, 24);
            uu5Var2 = uu5Var;
            wa9 wa9VarC = tn1.c(xe8.y, false);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarI);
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
            rs6.a(jw6Var, str, ttf.p(pr9Var, 18.0f), 0L, uu5Var2, (i6 & 14) | 384 | (i6 & 112), 8);
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
            sr9Var3 = sr9Var2;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new mme(jw6Var, str, ea6Var, et5Var, sr9Var3, i, i2);
        }
    }

    public static final yhc h0(wag wagVar) {
        wagVar.getClass();
        String str = wagVar.z;
        if (str == null) {
            return null;
        }
        if (wagVar.D != ijc.GOOGLE_PURCHASE) {
            str = null;
        }
        if (str != null) {
            return new yhc(wagVar.A.toString(), str);
        }
        return null;
    }

    public static final void i(ecb ecbVar, y9h y9hVar, t8g t8gVar, k9g k9gVar, l8g l8gVar, sr9 sr9Var, uu5 uu5Var, int i) {
        sr9 sr9Var2;
        y9hVar.getClass();
        t8gVar.getClass();
        k9gVar.getClass();
        l8gVar.getClass();
        uu5Var.k0(1889245294);
        int i2 = i | (uu5Var.g(ecbVar) ? 4 : 2) | (uu5Var.g(y9hVar) ? 32 : 16) | (uu5Var.g(t8gVar) ? 256 : 128) | (uu5Var.g(k9gVar) ? 2048 : 1024) | (uu5Var.g(l8gVar) ? 16384 : 8192) | 196608;
        if (uu5Var.Y(i2 & 1, (74899 & i2) != 74898)) {
            boolean z = y9hVar instanceof v9h;
            eh ehVar = ecbVar.C;
            List listT0 = ehVar != null ? c6e.t0(ehVar.a) : null;
            if (listT0 == null) {
                listT0 = mp4.q;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : listT0) {
                if (obj instanceof qed) {
                    arrayList.add(obj);
                }
            }
            qed qedVar = (qed) ql2.M0(arrayList);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : listT0) {
                if (obj2 instanceof ped) {
                    arrayList2.add(obj2);
                }
            }
            ped pedVar = (ped) ql2.M0(arrayList2);
            gt5 gt5VarS = h9g.s(uu5Var);
            Resources resources = (Resources) uu5Var.k(st.c);
            String strD0 = ual.d0(R.string.stats_card_hall_of_fame, uu5Var);
            cz2 cz2VarN = ul8.N(-1960701283, new a62(qedVar, pedVar, ecbVar, z, t8gVar, l8gVar, gt5VarS, k9gVar, resources), uu5Var);
            pr9 pr9Var = pr9.q;
            h9g.f(196656, 28, null, cz2VarN, uu5Var, pr9Var, strD0);
            sr9Var2 = pr9Var;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new pg0((Object) ecbVar, (Object) y9hVar, (Object) t8gVar, (Object) k9gVar, (Object) l8gVar, (Object) sr9Var2, i, (byte) 23);
        }
    }

    public static final jw6 i0() {
        jw6 jw6Var = a;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Outlined.SelectAll", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVar = new q6b();
        q6bVar.j(3.0f, 5.0f);
        q6bVar.g(2.0f);
        q6bVar.h(5.0f, 3.0f);
        q6bVar.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        q6bVar.c();
        q6bVar.j(3.0f, 13.0f);
        q6bVar.g(2.0f);
        q6bVar.o(-2.0f);
        ee6.o(q6bVar, 3.0f, 11.0f, 2.0f);
        cg5.B(q6bVar, 7.0f, 21.0f, 2.0f, -2.0f);
        ee6.o(q6bVar, 7.0f, 19.0f, 2.0f);
        q6bVar.j(3.0f, 9.0f);
        q6bVar.g(2.0f);
        q6bVar.h(5.0f, 7.0f);
        ee6.o(q6bVar, 3.0f, 7.0f, 2.0f);
        cg5.B(q6bVar, 13.0f, 3.0f, -2.0f, 2.0f);
        q6bVar.g(2.0f);
        q6bVar.h(13.0f, 3.0f);
        q6bVar.c();
        q6bVar.j(19.0f, 3.0f);
        q6bVar.o(2.0f);
        q6bVar.g(2.0f);
        q6bVar.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        q6bVar.c();
        q6bVar.j(5.0f, 21.0f);
        q6bVar.o(-2.0f);
        q6bVar.h(3.0f, 19.0f);
        q6bVar.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        q6bVar.c();
        q6bVar.j(3.0f, 17.0f);
        q6bVar.g(2.0f);
        q6bVar.o(-2.0f);
        ee6.o(q6bVar, 3.0f, 15.0f, 2.0f);
        q6bVar.j(9.0f, 3.0f);
        q6bVar.h(7.0f, 3.0f);
        q6bVar.o(2.0f);
        q6bVar.g(2.0f);
        tb2.y(q6bVar, 9.0f, 3.0f, 11.0f, 21.0f);
        q6bVar.g(2.0f);
        q6bVar.o(-2.0f);
        q6bVar.g(-2.0f);
        q6bVar.o(2.0f);
        q6bVar.c();
        cg5.B(q6bVar, 19.0f, 13.0f, 2.0f, -2.0f);
        q6bVar.g(-2.0f);
        q6bVar.o(2.0f);
        q6bVar.c();
        q6bVar.j(19.0f, 21.0f);
        q6bVar.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        q6bVar.g(-2.0f);
        q6bVar.o(2.0f);
        q6bVar.c();
        q6bVar.j(19.0f, 9.0f);
        q6bVar.g(2.0f);
        q6bVar.h(21.0f, 7.0f);
        q6bVar.g(-2.0f);
        q6bVar.o(2.0f);
        q6bVar.c();
        q6bVar.j(19.0f, 17.0f);
        q6bVar.g(2.0f);
        q6bVar.o(-2.0f);
        q6bVar.g(-2.0f);
        q6bVar.o(2.0f);
        q6bVar.c();
        cg5.B(q6bVar, 15.0f, 21.0f, 2.0f, -2.0f);
        q6bVar.g(-2.0f);
        q6bVar.o(2.0f);
        q6bVar.c();
        q6bVar.j(15.0f, 5.0f);
        q6bVar.g(2.0f);
        q6bVar.h(17.0f, 3.0f);
        q6bVar.g(-2.0f);
        q6bVar.o(2.0f);
        q6bVar.c();
        q6bVar.j(7.0f, 17.0f);
        q6bVar.g(10.0f);
        q6bVar.h(17.0f, 7.0f);
        ee6.o(q6bVar, 7.0f, 7.0f, 10.0f);
        cg5.B(q6bVar, 9.0f, 9.0f, 6.0f, 6.0f);
        cg5.x(q6bVar, 9.0f, 15.0f, 9.0f, 9.0f);
        iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        a = jw6VarB;
        return jw6VarB;
    }

    public static final void j(jw6 jw6Var, String str, String str2, String str3, t8g t8gVar, k9g k9gVar, cz2 cz2Var, uu5 uu5Var, int i) {
        cz2 cz2Var2;
        k9g k9gVar2;
        za7 za7Var;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-1514387580);
        byte b2 = 4;
        int i2 = i | (uu5Var2.g(jw6Var) ? 4 : 2) | (uu5Var2.g(str) ? 32 : 16) | (uu5Var2.g(str2) ? 256 : 128) | (uu5Var2.g(str3) ? 2048 : 1024) | (uu5Var2.g(t8gVar) ? 16384 : 8192) | (uu5Var2.g(k9gVar) ? 131072 : 65536);
        if (uu5Var2.Y(i2 & 1, (599187 & i2) != 599186)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarH0 = leg.H0(ttf.j(ttf.f(pr9Var, 1.0f), 48.0f, 0.0f, 2), 16.0f, 0.0f, 2);
            boolean z = (i2 & 7168) == 2048;
            Object objT = uu5Var2.T();
            if (z || objT == a13.a) {
                objT = new b5f(str3, b2);
                uu5Var2.t0(objT);
            }
            sr9 sr9VarA = a8e.a(sr9VarH0, (gt5) objT);
            xhd xhdVarA = uhd.a(new ee0(12.0f, true, new ds()), xe8.E, uu5Var2, 48);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarA);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z2 = uu5Var2.T;
            za7 za7Var2 = ci7.l0;
            if (z2) {
                uu5Var2.l(za7Var2);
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
            sr9 sr9VarW = v76.w(ttf.p(pr9Var, 36.0f), t8gVar.q, khd.a);
            wa9 wa9VarC = tn1.c(xe8.y, false);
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
            tl8.P(e00Var, uu5Var2, wa9VarC);
            tl8.P(e00Var2, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF1);
            sr9 sr9VarP = ttf.p(pr9Var, 18.0f);
            zk4 zk4Var = sl8.a;
            za7 za7Var3 = za7Var;
            rs6.a(jw6Var, null, sr9VarP, ((pl8) uu5Var2.k(zk4Var)).a.s, uu5Var, (i2 & 14) | 432, 0);
            uu5Var.r(true);
            xj7 xj7Var = new xj7(1.0f, true);
            bo2 bo2VarA = zn2.a(new ee0(2.0f, true, new ds()), xe8.G, uu5Var, 6);
            int iHashCode3 = Long.hashCode(uu5Var.U);
            scb scbVarM3 = uu5Var.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var, xj7Var);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var3);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, bo2VarA);
            tl8.P(e00Var2, uu5Var, scbVarM3);
            tb2.x(iHashCode3, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF2);
            h9g.e(str, k9gVar, null, uu5Var, ((i2 >> 3) & 14) | ((i2 >> 12) & 112), 4);
            cz2Var2 = cz2Var;
            k9gVar2 = k9gVar;
            fk2.t(6, cz2Var2, uu5Var, true);
            r4h.b(str2, null, ((pl8) uu5Var.k(zk4Var)).a.q, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, k9gVar2.i, uu5Var, (i2 >> 6) & 14, 0, 131066);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
        } else {
            cz2Var2 = cz2Var;
            k9gVar2 = k9gVar;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new t34(jw6Var, str, str2, str3, t8gVar, k9gVar2, cz2Var2, i);
        }
    }

    public static final jw6 j0() {
        jw6 jw6Var = b;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Outlined.StarBorder", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVarJ = b3.j(22.0f, 9.24f, -7.19f, -0.62f);
        q6bVarJ.h(12.0f, 2.0f);
        q6bVarJ.h(9.19f, 8.63f);
        q6bVarJ.h(2.0f, 9.24f);
        q6bVarJ.i(5.46f, 4.73f);
        q6bVarJ.h(5.82f, 21.0f);
        q6bVarJ.h(12.0f, 17.27f);
        q6bVarJ.h(18.18f, 21.0f);
        bvc.t(q6bVarJ, -1.63f, -7.03f, 22.0f, 9.24f);
        q6bVarJ.j(12.0f, 15.4f);
        q6bVarJ.i(-3.76f, 2.27f);
        q6bVarJ.i(1.0f, -4.28f);
        q6bVarJ.i(-3.32f, -2.88f);
        q6bVarJ.i(4.38f, -0.38f);
        q6bVarJ.h(12.0f, 6.1f);
        q6bVarJ.i(1.71f, 4.04f);
        q6bVarJ.i(4.38f, 0.38f);
        q6bVarJ.i(-3.32f, 2.88f);
        bvc.t(q6bVarJ, 1.0f, 4.28f, 12.0f, 15.4f);
        iw6.a(iw6Var, q6bVarJ.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        b = jw6VarB;
        return jw6VarB;
    }

    public static final void k(dz1 dz1Var, cyf cyfVar, uu5 uu5Var, int i) {
        uu5Var.k0(-216637846);
        int i2 = (uu5Var.g(dz1Var) ? 4 : 2) | i;
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            String strD0 = ual.d0(R.string.share_card_screen_images_failed, uu5Var);
            String strD1 = ual.d0(R.string.retry, uu5Var);
            Integer numValueOf = Integer.valueOf(dz1Var.d.size());
            boolean zG = ((i2 & 14) == 4) | uu5Var.g(strD0) | uu5Var.g(strD1);
            Object objT = uu5Var.T();
            if (zG || objT == a13.a) {
                objT = new y7a((Object) dz1Var, cyfVar, strD0, strD1, (ja3) null, (byte) 14);
                uu5Var.t0(objT);
            }
            jn4.h((ut5) objT, uu5Var, numValueOf);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new nge(dz1Var, cyfVar, i, (byte) 8);
        }
    }

    public static final b1d k0(gi giVar) {
        return qgl.g(rma.i(((rma) ((f4b) giVar.b).getValue()).a, ((rma) ((f4b) giVar.c).getValue()).a), ((ysf) ((f4b) giVar.a).getValue()).a);
    }

    public static final void l(int i, uu5 uu5Var, String str) {
        uu5Var.k0(-216469086);
        int i2 = (uu5Var.g(str) ? 4 : 2) | i;
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            zk4 zk4Var = sl8.a;
            r4h.b(str, leg.F0(ttf.f(pr9.q, 1.0f), 32.0f), ((pl8) uu5Var.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, new xyg(3), 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.j, uu5Var, (i2 & 14) | 48, 0, 130040);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new bda(str, i, (byte) 21);
        }
    }

    public static final xfl l0(u4h u4hVar, int i, int i2, int i3, long j, boolean z, boolean z2) {
        y6e y6eVar;
        if (z) {
            y6eVar = null;
        } else {
            int i4 = h5h.c;
            int i5 = (int) (j >> 32);
            int i6 = (int) (4294967295L & j);
            y6eVar = new y6e(new x6e(i5, c6e.j0(u4hVar, i5)), new x6e(i6, c6e.j0(u4hVar, i6)), h5h.h(j));
        }
        return new xfl(z2, y6eVar, new lj1(i, i2, i3, u4hVar), (byte) 3);
    }

    public static final void m(int i, jw6 jw6Var, boolean z, et5 et5Var, uu5 uu5Var, int i2, int i3) {
        int i4;
        boolean z2;
        uu5Var.k0(1151694568);
        byte b2 = 2;
        int i5 = i2 | (uu5Var.e(i) ? 4 : 2) | (uu5Var.g(jw6Var) ? 32 : 16);
        int i6 = i3 & 4;
        if (i6 != 0) {
            i4 = i5 | 384;
        } else {
            i4 = i5 | (uu5Var.h(z) ? 256 : 128);
        }
        int i7 = i4 | (uu5Var.i(et5Var) ? 2048 : 1024);
        if (uu5Var.Y(i7 & 1, (i7 & 1171) != 1170)) {
            boolean z3 = i6 != 0 ? true : z;
            o7g.o(ul8.N(373998264, new tk(i, (byte) 6), uu5Var), et5Var, null, ul8.N(-1024280581, new ff2(jw6Var, b2), uu5Var), null, z3, null, null, uu5Var, ((i7 >> 6) & 112) | 3078 | ((i7 << 9) & 458752), 468);
            z2 = z3;
        } else {
            uu5Var.b0();
            z2 = z;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ij4(i, jw6Var, z2, et5Var, i2, i3);
        }
    }

    public static int m0(rx6 rx6Var) {
        Iterator it = rx6Var.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i = ~(~(i + (next != null ? next.hashCode() : 0)));
        }
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v37 */
    /* JADX WARN: Type inference failed for: r10v38 */
    /* JADX WARN: Type inference failed for: r10v41 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v26 */
    public static final void n(mx6 mx6Var, ea8 ea8Var, int i, Integer num, et5 et5Var, t8g t8gVar, et5 et5Var2, xj7 xj7Var, uu5 uu5Var, int i2) {
        uu5 uu5Var2;
        int i3;
        int i4;
        ?? r6;
        pr9 pr9Var;
        sr9 sr9VarQ;
        pr9 pr9Var2 = pr9.q;
        jy1 jy1Var = a13.a;
        uu5Var.k0(-1498219195);
        int i5 = i2 | (uu5Var.g(mx6Var) ? 4 : 2) | (uu5Var.i(ea8Var) ? 32 : 16) | (uu5Var.e(i) ? 256 : 128) | (uu5Var.g(num) ? 2048 : 1024) | (uu5Var.i(et5Var) ? 16384 : 8192) | (uu5Var.g(t8gVar) ? 131072 : 65536) | (uu5Var.i(et5Var2) ? 1048576 : 524288) | (uu5Var.g(xj7Var) ? 8388608 : 4194304);
        if (uu5Var.Y(i5 & 1, (4793491 & i5) != 4793490)) {
            int iX = gk7.x(ea8Var.c());
            Resources resources = (Resources) uu5Var.k(st.c);
            hu huVar = hu.a;
            Locale locale = hu.b;
            String strT = lyb.t(i, 2, 0, uu5Var, false);
            int i6 = i5 & 14;
            boolean z = i6 == 4;
            Object objT = uu5Var.T();
            if (z || objT == jy1Var) {
                if (mx6Var == null || !mx6Var.isEmpty()) {
                    Iterator it = mx6Var.iterator();
                    i3 = 0;
                    while (it.hasNext()) {
                        if (((Number) it.next()).intValue() >= 0 && (i3 = i3 + 1) < 0) {
                            bn1.a0();
                            throw null;
                        }
                    }
                } else {
                    i3 = 0;
                }
                objT = Integer.valueOf(i3);
                uu5Var.t0(objT);
            }
            int iIntValue = ((Number) objT).intValue();
            boolean zG = (i6 == 4) | uu5Var.g(ea8Var) | uu5Var.g(strT) | uu5Var.g(resources) | uu5Var.g(locale);
            Object objT2 = uu5Var.T();
            if (zG || objT2 == jy1Var) {
                String string = resources.getString(R.string.stats_list_separator);
                string.getClass();
                if (mx6Var == null || !mx6Var.isEmpty()) {
                    Iterator it2 = mx6Var.iterator();
                    int i7 = 0;
                    while (it2.hasNext()) {
                        if (((Number) it2.next()).intValue() > 0 && (i7 = i7 + 1) < 0) {
                            bn1.a0();
                            throw null;
                        }
                    }
                    i4 = i7;
                } else {
                    i4 = 0;
                }
                String string2 = resources.getString(R.string.stats_count_of, x7g.d(i4), x7g.d(iIntValue));
                string2.getClass();
                StringBuilder sbT = tb2.t(x7g.e(ea8Var, "yMMMM"), ": ", strT, string, resources.getString(R.string.stats_active_days_label));
                sbT.append(string);
                sbT.append(string2);
                objT2 = sbT.toString();
                uu5Var.t0(objT2);
            } else {
                i5 = i5;
            }
            String str = (String) objT2;
            boolean zE = uu5Var.e(iX) | uu5Var.g(locale);
            Object objT3 = uu5Var.T();
            if (zE || objT3 == jy1Var) {
                gu3 gu3Var = gu3.a;
                r6 = 0;
                objT3 = x7g.a(gu3.i(iX, false));
                uu5Var.t0(objT3);
            } else {
                r6 = 0;
            }
            String str2 = (String) objT3;
            boolean zE2 = uu5Var.e(iX) | uu5Var.g(locale);
            Object objT4 = uu5Var.T();
            if (zE2 || objT4 == jy1Var) {
                objT4 = x7g.k(iX, TextStyle.FULL_STANDALONE);
                uu5Var.t0(objT4);
            }
            String str3 = (String) objT4;
            if (iIntValue > 0) {
                pr9Var = pr9Var2;
                sr9VarQ = ayc.q(pr9Var, false, str3, null, et5Var, 13);
            } else {
                pr9Var = pr9Var2;
                sr9VarQ = pr9Var;
            }
            sr9 sr9VarK = dtk.g(xj7Var, new z3g(8.0f, 8.0f, 8.0f, 8.0f)).K(sr9VarQ);
            boolean zG2 = uu5Var.g(str);
            Object objT5 = uu5Var.T();
            if (zG2 || objT5 == jy1Var) {
                objT5 = new b5f(str, (byte) 6);
                uu5Var.t0(objT5);
            }
            sr9 sr9VarF0 = leg.F0(a8e.b(sr9VarK, true, (gt5) objT5), 4.0f);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, r6);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarF0);
            u03.d.getClass();
            za7 za7Var = ci7.l0;
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, bo2VarA);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF1);
            zk4 zk4Var = sl8.a;
            t5h t5hVar = ((pl8) uu5Var.k(zk4Var)).b.o;
            long j = ((pl8) uu5Var.k(zk4Var)).a.s;
            Object objT6 = uu5Var.T();
            if (objT6 == jy1Var) {
                objT6 = new k0g((byte) 12);
                uu5Var.t0(objT6);
            }
            pr9 pr9Var3 = pr9Var;
            r4h.b(str2, a8e.a(pr9Var, (gt5) objT6), j, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var, 0, 0, 131064);
            int iC = ez1.C(ea8Var.b()) - 1;
            ?? r10 = i6 == 4 ? 1 : r6;
            Object objT7 = uu5Var.T();
            if (r10 != 0 || objT7 == jy1Var) {
                objT7 = r0(iC, mx6Var, r6);
                uu5Var.t0(objT7);
            }
            int i8 = i5 >> 9;
            as4.j((mx6) objT7, 7, t8gVar, et5Var2, leg.J0(pr9Var3, 0.0f, 4.0f, 0.0f, 0.0f, 13), 2.0f, 3.0f, null, null, null, null, null, num != null ? Integer.valueOf((num.intValue() + iC) - 1) : null, null, null, uu5Var, (i8 & 896) | 1769520 | (i8 & 7168), 28544);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new o20(mx6Var, ea8Var, i, num, et5Var, t8gVar, et5Var2, xj7Var, i2);
        }
    }

    public static final boolean n0(KeyEvent keyEvent) {
        return keyEvent.getAction() == 0 && !Character.isISOControl(keyEvent.getUnicodeChar());
    }

    /* JADX WARN: Code duplicated, block: B:64:0x0189  */
    public static final void o(mx6 mx6Var, mx6 mx6Var2, int i, ea8 ea8Var, gt5 gt5Var, t8g t8gVar, et5 et5Var, uu5 uu5Var, int i2) {
        Integer numValueOf;
        boolean z;
        e00 e00Var = akd.w;
        e00 e00Var2 = akd.z;
        e00 e00Var3 = akd.x;
        e00 e00Var4 = akd.y;
        uu5Var.k0(-653203215);
        int i3 = i2 | (uu5Var.g(mx6Var) ? 4 : 2) | (uu5Var.g(mx6Var2) ? 32 : 16) | (uu5Var.e(i) ? 256 : 128) | (uu5Var.i(ea8Var) ? 2048 : 1024) | (uu5Var.i(gt5Var) ? 16384 : 8192) | (uu5Var.g(t8gVar) ? 131072 : 65536) | (uu5Var.i(et5Var) ? 1048576 : 524288);
        if (uu5Var.Y(i3 & 1, (599187 & i3) != 599186)) {
            bo2 bo2VarA = zn2.a(new ee0(8.0f, true, new ds()), xe8.G, uu5Var, 0);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF0 = v7h.f0(uu5Var, pr9Var);
            u03.d.getClass();
            uu5Var.m0();
            boolean z2 = uu5Var.T;
            za7 za7Var = ci7.l0;
            if (z2) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var4, uu5Var, bo2VarA);
            tl8.P(e00Var3, uu5Var, scbVarM);
            tb2.x(iHashCode, uu5Var, e00Var2, uu5Var);
            tl8.P(e00Var, uu5Var, sr9VarF0);
            uu5Var.i0(1131143301);
            ArrayList arrayListD0 = ql2.D0(mx6Var, 3);
            int size = arrayListD0.size();
            int i4 = 0;
            int i5 = 0;
            while (i4 < size) {
                Object obj = arrayListD0.get(i4);
                int i6 = i4 + 1;
                int i7 = i5 + 1;
                if (i5 < 0) {
                    bn1.b0();
                    throw null;
                }
                List list = (List) obj;
                ArrayList arrayList = arrayListD0;
                int i8 = size;
                xhd xhdVarA = uhd.a(new ee0(8.0f, true, new ds()), xe8.D, uu5Var, 0);
                int iHashCode2 = Long.hashCode(uu5Var.U);
                scb scbVarM2 = uu5Var.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var, pr9Var);
                u03.d.getClass();
                uu5Var.m0();
                pr9 pr9Var2 = pr9Var;
                if (uu5Var.T) {
                    uu5Var.l(za7Var);
                } else {
                    uu5Var.w0();
                }
                tl8.P(e00Var4, uu5Var, xhdVarA);
                tl8.P(e00Var3, uu5Var, scbVarM2);
                tb2.x(iHashCode2, uu5Var, e00Var2, uu5Var);
                Iterator itP = b3.p(uu5Var, sr9VarF1, e00Var, -503858209, list);
                int i9 = 0;
                while (itP.hasNext()) {
                    Object next = itP.next();
                    int i10 = i9 + 1;
                    if (i9 < 0) {
                        bn1.b0();
                        throw null;
                    }
                    mx6 mx6Var3 = (mx6) next;
                    int i11 = (i5 * 3) + i9;
                    int i12 = i11 + 1;
                    e00 e00Var5 = e00Var3;
                    ea8 ea8Var2 = new ea8(i, i12, 1);
                    gcb gcbVar = (gcb) ql2.N0(i11, mx6Var2);
                    int iA = gcbVar != null ? gcbVar.a() : 0;
                    if (ea8Var == null) {
                        numValueOf = null;
                    } else {
                        ea8 ea8Var3 = gk7.x(ea8Var.c()) == i12 ? ea8Var : null;
                        if (ea8Var3 != null) {
                            numValueOf = Integer.valueOf(ea8Var3.q.getDayOfMonth());
                        } else {
                            numValueOf = null;
                        }
                    }
                    e00 e00Var6 = e00Var;
                    Iterator it = itP;
                    boolean zE = ((i3 & 57344) == 16384) | ((i3 & 896) == 256) | uu5Var.e(i12);
                    Object objT = uu5Var.T();
                    if (zE || objT == a13.a) {
                        z = true;
                        objT = new hxa(1 == true ? 1 : 0, i, i12, gt5Var);
                        uu5Var.t0(objT);
                    } else {
                        z = true;
                    }
                    n(mx6Var3, ea8Var2, iA, numValueOf, (et5) objT, t8gVar, et5Var, new xj7(1.0f, z), uu5Var, 4128768 & i3);
                    e00Var4 = e00Var4;
                    e00Var3 = e00Var5;
                    i3 = i3;
                    za7Var = za7Var;
                    i9 = i10;
                    itP = it;
                    e00Var = e00Var6;
                    e00Var2 = e00Var2;
                }
                uu5Var.r(false);
                uu5Var.r(true);
                size = i8;
                i4 = i6;
                i5 = i7;
                arrayListD0 = arrayList;
                pr9Var = pr9Var2;
                e00Var = e00Var;
            }
            uu5Var.r(false);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new az2(mx6Var, mx6Var2, i, ea8Var, gt5Var, t8gVar, et5Var, i2);
        }
    }

    public static final String o0(uu3 uu3Var, boolean z) {
        String str = z ? "yMMMd" : "MMMd";
        hu huVar = hu.a;
        DateIntervalFormat dateIntervalFormat = DateIntervalFormat.getInstance(str, hu.c());
        dateIntervalFormat.setTimeZone(TimeZone.GMT_ZONE);
        String string = dateIntervalFormat.format(new DateInterval(uu3Var.a.q.toEpochDay() * 86400000, uu3Var.b.q.toEpochDay() * 86400000), new StringBuffer(), new FieldPosition(0)).toString();
        string.getClass();
        return string;
    }

    /* JADX WARN: Code duplicated, block: B:111:0x02a2  */
    /* JADX WARN: Multi-variable type inference failed */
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
    public static final void p(eh ehVar, final w9h w9hVar, final ea8 ea8Var, final ea8 ea8Var2, final t8g t8gVar, final k9g k9gVar, final et5 et5Var, uu5 uu5Var, final int i) {
        ea8 ea8Var3;
        f0d f0dVarW;
        ut5 ut5Var;
        int i2;
        Integer numValueOf;
        final eh ehVar2 = ehVar;
        uu5Var.k0(820536929);
        int i3 = i | (uu5Var.g(ehVar2) ? 4 : 2) | (uu5Var.i(w9hVar) ? 32 : 16) | (uu5Var.i(ea8Var) ? 256 : 128) | (uu5Var.i(ea8Var2) ? 2048 : 1024) | (uu5Var.g(t8gVar) ? 16384 : 8192) | (uu5Var.g(k9gVar) ? 131072 : 65536) | (uu5Var.i(et5Var) ? 1048576 : 524288);
        if (uu5Var.Y(i3 & 1, (599187 & i3) != 599186)) {
            mx6 mx6Var = ehVar2.b;
            Iterable iterable = ehVar2.g;
            if (mx6Var != 0) {
                int i4 = w9hVar.a;
                int i5 = w9hVar.b;
                ea8 ea8Var4 = new ea8(i4, i5, 1);
                int iC = ez1.C(ea8Var4.b()) - 1;
                k0 k0Var = (k0) mx6Var;
                boolean zG = uu5Var.g(ea8Var4) | uu5Var.e(k0Var.b()) | uu5Var.g(iterable);
                Object objT = uu5Var.T();
                Object obj = a13.a;
                if (zG || objT == obj) {
                    if (iterable == null) {
                        iterable = mp4.q;
                    }
                    int iQ = kk8.Q(rl2.t0(iterable, 10));
                    LinkedHashMap linkedHashMap = new LinkedHashMap(iQ >= 16 ? iQ : 16);
                    for (Object obj2 : iterable) {
                        linkedHashMap.put(((wu3) obj2).a, obj2);
                    }
                    int iB = k0Var.b();
                    ArrayList arrayList = new ArrayList(iB);
                    for (int i6 = 0; i6 < iB; i6++) {
                        eu3.Companion.getClass();
                        ea8 ea8VarI = tl8.I(ea8Var4, i6, eu3.a);
                        wu3 wu3Var = (wu3) linkedHashMap.get(ea8VarI);
                        if (wu3Var == null) {
                            wu3Var = new wu3(ea8VarI, 0, 0, 0, 0);
                        }
                        arrayList.add(wu3Var);
                    }
                    uu5Var.t0(arrayList);
                    objT = arrayList;
                }
                List list = (List) objT;
                boolean zG2 = uu5Var.g(w9hVar);
                Object objT2 = uu5Var.T();
                if (zG2 || objT2 == obj) {
                    objT2 = tl8.B(null);
                    uu5Var.t0(objT2);
                }
                e4a e4aVar = (e4a) objT2;
                ea8 ea8Var5 = (ea8) e4aVar.getValue();
                uu5Var.i0(-1737966444);
                ArrayList arrayList2 = new ArrayList(rl2.t0(list, 10));
                Iterator it = list.iterator();
                int i7 = 0;
                while (true) {
                    boolean zHasNext = it.hasNext();
                    Iterator it2 = it;
                    String strX0 = "";
                    if (!zHasNext) {
                        ea8 ea8Var6 = ea8Var4;
                        List list2 = list;
                        uu5Var.r(false);
                        boolean zG3 = uu5Var.g(mx6Var) | uu5Var.e(iC);
                        Object objT3 = uu5Var.T();
                        if (zG3 || objT3 == obj) {
                            i2 = 1;
                            objT3 = r0(iC, mx6Var, true);
                            uu5Var.t0(objT3);
                        } else {
                            i2 = 1;
                        }
                        mx6 mx6Var2 = (mx6) objT3;
                        Object objT4 = uu5Var.T();
                        if (objT4 == obj) {
                            u47 u47Var = new u47(i2, 7, i2);
                            ArrayList arrayList3 = new ArrayList(rl2.t0(u47Var, 10));
                            Iterator it3 = u47Var.iterator();
                            while (true) {
                                t47 t47Var = (t47) it3;
                                if (!t47Var.u) {
                                    break;
                                } else {
                                    arrayList3.add(x7g.a(x7g.c(t47Var.nextInt(), TextStyle.NARROW)));
                                }
                            }
                            objT4 = ayc.h0(arrayList3);
                            uu5Var.t0(objT4);
                        }
                        mx6 mx6Var3 = (mx6) objT4;
                        ArrayList arrayList4 = new ArrayList(iC);
                        for (int i8 = 0; i8 < iC; i8++) {
                            arrayList4.add("");
                        }
                        mx6 mx6VarH0 = ayc.h0(ql2.f1(arrayList4, arrayList2));
                        ea8 ea8Var7 = (ea8Var.q.getYear() == i4 && gk7.x(ea8Var.c()) == i5) ? ea8Var : null;
                        Integer numValueOf2 = ea8Var7 != null ? Integer.valueOf((ea8Var7.q.getDayOfMonth() + iC) - 1) : null;
                        if (ea8Var2 == null) {
                            numValueOf = null;
                        } else {
                            ea8 ea8Var8 = (ea8Var2.q.getYear() == i4 && gk7.x(ea8Var2.c()) == i5) ? ea8Var2 : null;
                            if (ea8Var8 != null) {
                                numValueOf = Integer.valueOf((ea8Var8.q.getDayOfMonth() + iC) - 1);
                            } else {
                                numValueOf = null;
                            }
                        }
                        Integer numValueOf3 = ea8Var5 != null ? Integer.valueOf((ea8Var5.q.getDayOfMonth() + iC) - 1) : null;
                        boolean zG4 = uu5Var.g(e4aVar) | uu5Var.i(list2) | uu5Var.e(iC);
                        Object objT5 = uu5Var.T();
                        if (zG4 || objT5 == obj) {
                            objT5 = new i32((Object) list2, iC, (Object) e4aVar, (byte) 5);
                            uu5Var.t0(objT5);
                        }
                        int i9 = i3 >> 6;
                        as4.j(mx6Var2, 7, t8gVar, et5Var, null, 0.0f, 0.0f, mx6Var3, null, mx6VarH0, null, numValueOf2, numValueOf, numValueOf3, (gt5) objT5, uu5Var, (i9 & 896) | 12582960 | ((i3 >> 9) & 7168), 1392);
                        sr9 sr9VarJ0 = leg.J0(pr9.q, 0.0f, 12.0f, 0.0f, 0.0f, 13);
                        if (ea8Var5 == null) {
                            ehVar2 = ehVar;
                            if (ehVar2.a.a == 0) {
                                uu5Var.i0(-1737923705);
                                eu3.Companion.getClass();
                                ea8Var3 = ea8Var;
                                f(0, uu5Var, sr9VarJ0, tl8.I(ea8Var6, 1, eu3.b).compareTo(ea8Var3) <= 0);
                                uu5Var.r(false);
                                break;
                            }
                            ea8Var3 = ea8Var;
                            uu5Var.i0(1959013217);
                            uu5Var.r(false);
                            break;
                        }
                        uu5Var.i0(1958643480);
                        wu3 wu3Var2 = (wu3) list2.get(ea8Var5.q.getDayOfMonth() - 1);
                        r(x7g.e(ea8Var5, "MMMEd"), new rkb(wu3Var2.b(), wu3Var2.e, wu3Var2.d), k9gVar, sr9VarJ0, uu5Var, (i9 & 7168) | 384);
                        uu5Var.r(false);
                        ehVar2 = ehVar;
                        ea8Var3 = ea8Var;
                        break;
                    }
                    Object next = it2.next();
                    int i10 = i7 + 1;
                    if (i7 < 0) {
                        bn1.b0();
                        throw null;
                    }
                    wu3 wu3Var3 = (wu3) next;
                    if (((Number) mx6Var.get(i7)).intValue() < 0) {
                        uu5Var.i0(1866179386);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-1048179043);
                        strX0 = x0(x7g.e(wu3Var3.a, "MMMMEEEEd"), new rkb(wu3Var3.b(), wu3Var3.e, wu3Var3.d), uu5Var);
                        uu5Var.r(false);
                    }
                    arrayList2.add(strX0);
                    ea8Var4 = ea8Var4;
                    it = it2;
                    i7 = i10;
                    list = list;
                }
            } else {
                f0dVarW = uu5Var.w();
                if (f0dVarW == null) {
                    return;
                }
                final byte b2 = 0;
                ut5Var = new ut5(ehVar2, w9hVar, ea8Var, ea8Var2, t8gVar, k9gVar, et5Var, i, b2) { // from class: c7g
                    public final /* synthetic */ byte q;
                    public final /* synthetic */ eh t;
                    public final /* synthetic */ w9h u;
                    public final /* synthetic */ ea8 v;
                    public final /* synthetic */ ea8 w;
                    public final /* synthetic */ t8g x;
                    public final /* synthetic */ k9g y;
                    public final /* synthetic */ et5 z;

                    {
                        this.q = b2;
                    }

                    @Override // defpackage.ut5
                    public final Object p(Object obj3, Object obj4) {
                        byte b3 = this.q;
                        woi woiVar = woi.a;
                        switch (b3) {
                            case 0:
                                ((Integer) obj4).getClass();
                                int iK = nal.K(1);
                                h6e.p(this.t, this.u, this.v, this.w, this.x, this.y, this.z, (uu5) obj3, iK);
                                break;
                            default:
                                ((Integer) obj4).getClass();
                                int iK2 = nal.K(1);
                                h6e.p(this.t, this.u, this.v, this.w, this.x, this.y, this.z, (uu5) obj3, iK2);
                                break;
                        }
                        return woiVar;
                    }
                };
            }
            f0dVarW.d = ut5Var;
        }
        ea8Var3 = ea8Var;
        uu5Var.b0();
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            final byte b3 = 1;
            final ea8 ea8Var9 = ea8Var3;
            ut5Var = new ut5(ehVar2, w9hVar, ea8Var9, ea8Var2, t8gVar, k9gVar, et5Var, i, b3) { // from class: c7g
                public final /* synthetic */ byte q;
                public final /* synthetic */ eh t;
                public final /* synthetic */ w9h u;
                public final /* synthetic */ ea8 v;
                public final /* synthetic */ ea8 w;
                public final /* synthetic */ t8g x;
                public final /* synthetic */ k9g y;
                public final /* synthetic */ et5 z;

                {
                    this.q = b3;
                }

                @Override // defpackage.ut5
                public final Object p(Object obj3, Object obj4) {
                    byte b4 = this.q;
                    woi woiVar = woi.a;
                    switch (b4) {
                        case 0:
                            ((Integer) obj4).getClass();
                            int iK = nal.K(1);
                            h6e.p(this.t, this.u, this.v, this.w, this.x, this.y, this.z, (uu5) obj3, iK);
                            break;
                        default:
                            ((Integer) obj4).getClass();
                            int iK2 = nal.K(1);
                            h6e.p(this.t, this.u, this.v, this.w, this.x, this.y, this.z, (uu5) obj3, iK2);
                            break;
                    }
                    return woiVar;
                }
            };
            f0dVarW.d = ut5Var;
        }
    }

    public static String p0(String str, Object... objArr) {
        int iIndexOf;
        StringBuilder sb = new StringBuilder((objArr.length << 4) + str.length());
        int i = 0;
        int i2 = 0;
        while (i < objArr.length && (iIndexOf = str.indexOf("%s", i2)) != -1) {
            sb.append((CharSequence) str, i2, iIndexOf);
            sb.append(q0(objArr[i]));
            i2 = iIndexOf + 2;
            i++;
        }
        sb.append((CharSequence) str, i2, str.length());
        if (i < objArr.length) {
            String str2 = " [";
            while (i < objArr.length) {
                sb.append(str2);
                sb.append(q0(objArr[i]));
                i++;
                str2 = ", ";
            }
            sb.append(']');
        }
        return sb.toString();
    }

    public static final void q(int i, int i2, uu5 uu5Var, int i3) {
        uu5Var.k0(-1375995487);
        int i4 = (uu5Var.e(i) ? 4 : 2) | i3 | (uu5Var.e(i2) ? 32 : 16);
        if (uu5Var.Y(i4 & 1, (i4 & 19) != 18)) {
            cn2 cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
            b30 b30VarD0 = g06.f(uu5Var) ? ayc.d0() : ayc.o0(150, 0, null, 6);
            xhd xhdVarA = uhd.a(new ee0(4.0f, true, new ds()), xe8.D, uu5Var, 6);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF0 = v7h.f0(uu5Var, pr9Var);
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
            uu5Var.i0(1815329562);
            for (int i5 = 0; i5 < i; i5++) {
                long jC = cn2Var.q;
                if (i5 != i2) {
                    jC = wl2.c(0.28f, jC);
                }
                tn1.a(0, uu5Var, v76.w(dtk.g(ttf.q(pr9Var, 22.0f, 3.0f), khd.a), ((wl2) lsf.a(jC, b30VarD0, "page-segment", uu5Var, 384, 8).getValue()).a, qt.e));
            }
            uu5Var.r(false);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new xb(i, i2, i3, (byte) 3);
        }
    }

    public static String q0(Object obj) {
        if (obj == null) {
            return "null";
        }
        try {
            return obj.toString();
        } catch (Exception e2) {
            String str = obj.getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(obj));
            Logger.getLogger("com.google.uploader.shaded.guava.base.Strings").log(Level.WARNING, "Exception during lenientFormat for ".concat(str), (Throwable) e2);
            StringBuilder sbU = lra.u("<", str, " threw ");
            sbU.append(e2.getClass().getName());
            sbU.append(">");
            return sbU.toString();
        }
    }

    public static final void r(String str, rkb rkbVar, k9g k9gVar, sr9 sr9Var, uu5 uu5Var, int i) {
        uu5Var.k0(448719711);
        int i2 = i | (uu5Var.g(str) ? 4 : 2) | (uu5Var.g(rkbVar) ? 32 : 16) | (uu5Var.g(k9gVar) ? 2048 : 1024) | (uu5Var.g(sr9Var) ? 16384 : 8192);
        if (uu5Var.Y(i2 & 1, (i2 & 9363) != 9362)) {
            uu5Var.i0(1722918482);
            String strW0 = w0(rkbVar, uu5Var);
            uu5Var.r(false);
            int i3 = i2 & 14;
            int i4 = i2 >> 6;
            h9g.b(str, k9gVar, sr9Var, ql2.R0(ze0.M0(new String[]{lyb.t(rkbVar.a, 2, 0, uu5Var, true), strW0}), " · ", null, null, null, 62), uu5Var, i3 | (i4 & 112) | (i4 & 896), 0);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ied((byte) 12, i, (Object) str, (Object) rkbVar, (Object) k9gVar, (Object) sr9Var);
        }
    }

    public static final mx6 r0(int i, List list, boolean z) {
        list.getClass();
        ArrayList arrayList = new ArrayList(i);
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            arrayList.add(null);
        }
        ArrayList arrayList2 = new ArrayList(rl2.t0(list, 10));
        for (Object obj : list) {
            int i4 = i2 + 1;
            if (i2 < 0) {
                bn1.b0();
                throw null;
            }
            arrayList2.add(new cb6(((Number) obj).intValue(), z ? x7g.d(((long) i2) + 1) : null));
            i2 = i4;
        }
        return ayc.h0(ql2.f1(arrayList, arrayList2));
    }

    /* JADX WARN: Code duplicated, block: B:90:0x0196  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v18, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v19 */
    public static final void s(final gf5 gf5Var, final gf5 gf5Var2, final boolean z, final t8g t8gVar, final l8g l8gVar, uu5 uu5Var, final int i) {
        uu5 uu5Var2;
        f0d f0dVarW;
        ut5 ut5Var;
        final gf5 gf5Var3;
        String strV;
        gf5 gf5Var4;
        k3b k3bVar;
        ArrayList arrayList;
        ?? r13;
        Object obj;
        o37 o37VarE;
        o37 o37VarE2;
        o37 o37VarE3;
        uu5 uu5Var3 = uu5Var;
        uu5Var3.k0(230074862);
        int i2 = i | (uu5Var3.g(gf5Var) ? 4 : 2) | (uu5Var3.g(gf5Var2) ? 32 : 16) | (uu5Var3.h(z) ? 256 : 128) | (uu5Var3.g(t8gVar) ? 2048 : 1024) | (uu5Var3.g(l8gVar) ? 16384 : 8192);
        byte b2 = 0;
        if (uu5Var3.Y(i2 & 1, (i2 & 9363) != 9362)) {
            if (gf5Var == null) {
                if (gf5Var2 == null) {
                    f0dVarW = uu5Var3.w();
                    if (f0dVarW == null) {
                        return;
                    }
                    final byte b3 = 0;
                    ut5Var = new ut5(gf5Var, gf5Var2, z, t8gVar, l8gVar, i, b3) { // from class: t6g
                        public final /* synthetic */ byte q;
                        public final /* synthetic */ gf5 t;
                        public final /* synthetic */ gf5 u;
                        public final /* synthetic */ boolean v;
                        public final /* synthetic */ t8g w;
                        public final /* synthetic */ l8g x;

                        {
                            this.q = b3;
                        }

                        @Override // defpackage.ut5
                        public final Object p(Object obj2, Object obj3) {
                            byte b4 = this.q;
                            woi woiVar = woi.a;
                            switch (b4) {
                                case 0:
                                    ((Integer) obj3).getClass();
                                    int iK = nal.K(1);
                                    h6e.s(this.t, this.u, this.v, this.w, this.x, (uu5) obj2, iK);
                                    break;
                                default:
                                    ((Integer) obj3).getClass();
                                    int iK2 = nal.K(1);
                                    h6e.s(this.t, this.u, this.v, this.w, this.x, (uu5) obj2, iK2);
                                    break;
                            }
                            return woiVar;
                        }
                    };
                } else {
                    gf5Var3 = gf5Var2;
                }
                f0dVarW.d = ut5Var;
            }
            gf5Var3 = gf5Var;
            gf5 gf5Var5 = gf5Var2 == null ? gf5Var3 : gf5Var2;
            a6a a6aVar = (a6a) uu5Var3.k(rh9.a);
            String str = z ? "yMMMd" : "MMMd";
            boolean zI = ((57344 & i2) == 16384) | uu5Var3.i(a6aVar) | ((i2 & 896) == 256);
            Object objT = uu5Var3.T();
            Object obj2 = a13.a;
            Object obj3 = objT;
            if (zI || objT == obj2) {
                Object u6gVar = new u6g(l8gVar, a6aVar, z, b2);
                uu5Var3.t0(u6gVar);
                obj3 = u6gVar;
            }
            final gt5 gt5Var = (gt5) obj3;
            List listO = bn1.O(gf5Var3, gf5Var5);
            ArrayList arrayList2 = new ArrayList(rl2.t0(listO, 10));
            Iterator it = listO.iterator();
            while (true) {
                strV = null;
                if (!it.hasNext()) {
                    break;
                }
                String str2 = ((gf5) it.next()).e;
                ea8 ea8VarA = (str2 == null || (o37VarE3 = gu3.E(str2)) == null) ? null : rn3.b0(o37VarE3, gu3.J()).a();
                if (ea8VarA != null) {
                    strV = x7g.e(ea8VarA, str);
                }
                arrayList2.add(strV);
            }
            String str3 = gf5Var3.e;
            ea8 ea8VarA2 = (str3 == null || (o37VarE2 = gu3.E(str3)) == null) ? null : rn3.b0(o37VarE2, gu3.J()).a();
            if (ea8VarA2 == null) {
                gf5Var4 = gf5Var5;
                k3bVar = null;
            } else {
                String str4 = gf5Var5.e;
                ea8 ea8VarA3 = (str4 == null || (o37VarE = gu3.E(str4)) == null) ? null : rn3.b0(o37VarE, gu3.J()).a();
                if (ea8VarA3 != null) {
                    int i3 = ia8.c;
                    LocalDate localDate = ea8VarA2.q;
                    LocalDate localDate2 = ea8VarA3.q;
                    gf5Var4 = gf5Var5;
                    int iUntil = (int) localDate.until(localDate2, ChronoUnit.YEARS);
                    int iS = lyb.s(localDate.until(localDate2, ChronoUnit.MONTHS));
                    int iA = ia8.a(ea8VarA2, ea8VarA3);
                    if (iUntil > 0) {
                        k3bVar = new k3b(Integer.valueOf(R.plurals.stats_duration_years), Integer.valueOf(iUntil));
                    } else if (iS > 0) {
                        k3bVar = new k3b(Integer.valueOf(R.plurals.stats_duration_months), Integer.valueOf(iS));
                    } else if (iA > 0) {
                        k3bVar = new k3b(Integer.valueOf(R.plurals.stats_duration_days), Integer.valueOf(iA));
                    }
                } else {
                    gf5Var4 = gf5Var5;
                }
                k3bVar = null;
            }
            if (k3bVar == null) {
                uu5Var3.i0(-606887090);
            } else {
                uu5Var3.i0(-606887089);
                int iIntValue = ((Number) k3bVar.q).intValue();
                int iIntValue2 = ((Number) k3bVar.t).intValue();
                strV = ual.V(iIntValue, iIntValue2, new Object[]{Integer.valueOf(iIntValue2)}, uu5Var3);
            }
            uu5Var3.r(false);
            String str5 = strV;
            Object objD0 = ual.d0(R.string.stats_list_separator, uu5Var3);
            Object objO = bn1.O(ual.d0(R.string.stats_first_play_label, uu5Var3), ual.d0(R.string.stats_last_play_label, uu5Var3));
            u47 u47VarE = bn1.E(listO);
            boolean zG = uu5Var3.g(objO) | uu5Var3.g(listO) | uu5Var3.i(arrayList2) | uu5Var3.g(objD0);
            Object objT2 = uu5Var3.T();
            if (zG || objT2 == obj2) {
                arrayList = arrayList2;
                Object gybVar = new gyb(objO, (Object) listO, (Object) arrayList, objD0, (byte) 11);
                uu5Var3.t0(gybVar);
                objT2 = gybVar;
            } else {
                arrayList = arrayList2;
            }
            Object objR0 = ql2.R0(u47VarE, " ", null, null, (gt5) objT2, 30);
            uu5Var3.i0(2058647971);
            HashSet hashSet = new HashSet();
            ArrayList arrayList3 = new ArrayList();
            for (Object obj4 : listO) {
                gf5 gf5Var6 = (gf5) obj4;
                if (hashSet.add(new k3b(gf5Var6.a, Boolean.valueOf(gf5Var6.f)))) {
                    arrayList3.add(obj4);
                }
            }
            ArrayList arrayList4 = new ArrayList(rl2.t0(arrayList3, 10));
            int size = arrayList3.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj5 = arrayList3.get(i4);
                i4++;
                gf5 gf5Var7 = (gf5) obj5;
                String str6 = gf5Var7.b;
                boolean zG2 = uu5Var3.g(gt5Var) | uu5Var3.g(gf5Var7);
                int i5 = size;
                Object objT3 = uu5Var3.T();
                if (zG2 || objT3 == obj2) {
                    objT3 = new ghe((Object) gt5Var, (Object) gf5Var7, (byte) 13);
                    uu5Var3.t0(objT3);
                }
                arrayList4.add(new ei3(str6, (et5) objT3));
                size = i5;
            }
            uu5Var3.r(false);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarH0 = leg.H0(pr9Var, 16.0f, 0.0f, 2);
            boolean zG3 = uu5Var3.g(objR0) | uu5Var3.i(arrayList4);
            Object objT4 = uu5Var3.T();
            Object obj6 = objT4;
            if (zG3 || objT4 == obj2) {
                Object hydVar = new hyd(objR0, (Object) arrayList4, (byte) 15);
                uu5Var3.t0(hydVar);
                obj6 = hydVar;
            }
            sr9 sr9VarA = a8e.a(sr9VarH0, (gt5) obj6);
            bo2 bo2VarA = zn2.a(new ee0(4.0f, true, new ds()), xe8.G, uu5Var3, 0);
            int iHashCode = Long.hashCode(uu5Var3.U);
            scb scbVarM = uu5Var3.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var3, sr9VarA);
            u03.d.getClass();
            uu5Var3.m0();
            boolean z2 = uu5Var3.T;
            et5 et5Var = ci7.l0;
            if (z2) {
                uu5Var3.l(et5Var);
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
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var3, 48);
            int iHashCode2 = Long.hashCode(uu5Var3.U);
            scb scbVarM2 = uu5Var3.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var3, pr9Var);
            uu5Var3.m0();
            if (uu5Var3.T) {
                uu5Var3.l(et5Var);
            } else {
                uu5Var3.w0();
            }
            tl8.P(e00Var, uu5Var3, xhdVarA);
            tl8.P(e00Var2, uu5Var3, scbVarM2);
            tb2.x(iHashCode2, uu5Var3, e00Var3, uu5Var3);
            tl8.P(e00Var4, uu5Var3, sr9VarF1);
            e9g e9gVarY0 = y0(gf5Var3);
            boolean zG4 = uu5Var3.g(gt5Var) | uu5Var3.g(gf5Var3);
            Object objT5 = uu5Var3.T();
            Object obj7 = objT5;
            if (zG4 || objT5 == obj2) {
                final byte b4 = 0;
                Object obj8 = new gt5() { // from class: v6g
                    @Override // defpackage.gt5
                    public final Object j(Object obj9) {
                        byte b5 = b4;
                        woi woiVar = woi.a;
                        gf5 gf5Var8 = gf5Var3;
                        gt5 gt5Var2 = gt5Var;
                        e9g e9gVar = (e9g) obj9;
                        switch (b5) {
                            case 0:
                                e9gVar.getClass();
                                gt5Var2.j(gf5Var8);
                                break;
                            default:
                                e9gVar.getClass();
                                gt5Var2.j(gf5Var8);
                                break;
                        }
                        return woiVar;
                    }
                };
                uu5Var3.t0(obj8);
                obj7 = obj8;
            }
            int i6 = (i2 >> 6) & 112;
            int i7 = i6 | 3072;
            ArrayList arrayList5 = arrayList;
            h9g.l(e9gVarY0, t8gVar, (gt5) obj7, ttf.t(pr9Var, 40.0f), uu5Var3, i7, 0);
            t(str5, t8gVar, new xj7(1.0f, true), uu5Var3, i6);
            e9g e9gVarY1 = y0(gf5Var4);
            final gf5 gf5Var8 = gf5Var4;
            boolean zG5 = uu5Var3.g(gt5Var) | uu5Var3.g(gf5Var8);
            Object objT6 = uu5Var3.T();
            if (zG5 || objT6 == obj2) {
                r13 = 1;
                final boolean z3 = true ? 1 : 0;
                Object obj9 = new gt5() { // from class: v6g
                    @Override // defpackage.gt5
                    public final Object j(Object obj10) {
                        byte b5 = z3;
                        woi woiVar = woi.a;
                        gf5 gf5Var9 = gf5Var8;
                        gt5 gt5Var2 = gt5Var;
                        e9g e9gVar = (e9g) obj10;
                        switch (b5) {
                            case 0:
                                e9gVar.getClass();
                                gt5Var2.j(gf5Var9);
                                break;
                            default:
                                e9gVar.getClass();
                                gt5Var2.j(gf5Var9);
                                break;
                        }
                        return woiVar;
                    }
                };
                uu5Var3.t0(obj9);
                obj = obj9;
            } else {
                r13 = 1;
                obj = objT6;
            }
            h9g.l(e9gVarY1, t8gVar, (gt5) obj, ttf.t(pr9Var, 40.0f), uu5Var3, i7, 0);
            uu5 uu5Var4 = uu5Var3;
            uu5Var4.r(r13);
            b((String) arrayList5.get(0), (String) arrayList5.get(r13), uu5Var4, 0);
            uu5Var4.r(r13);
            uu5Var2 = uu5Var4;
        } else {
            uu5Var3.b0();
            uu5Var2 = uu5Var3;
        }
        f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            final byte b5 = 1;
            ut5Var = new ut5(gf5Var, gf5Var2, z, t8gVar, l8gVar, i, b5) { // from class: t6g
                public final /* synthetic */ byte q;
                public final /* synthetic */ gf5 t;
                public final /* synthetic */ gf5 u;
                public final /* synthetic */ boolean v;
                public final /* synthetic */ t8g w;
                public final /* synthetic */ l8g x;

                {
                    this.q = b5;
                }

                @Override // defpackage.ut5
                public final Object p(Object obj10, Object obj11) {
                    byte b6 = this.q;
                    woi woiVar = woi.a;
                    switch (b6) {
                        case 0:
                            ((Integer) obj11).getClass();
                            int iK = nal.K(1);
                            h6e.s(this.t, this.u, this.v, this.w, this.x, (uu5) obj10, iK);
                            break;
                        default:
                            ((Integer) obj11).getClass();
                            int iK2 = nal.K(1);
                            h6e.s(this.t, this.u, this.v, this.w, this.x, (uu5) obj10, iK2);
                            break;
                    }
                    return woiVar;
                }
            };
            f0dVarW.d = ut5Var;
        }
    }

    public static t1f s0(String str) {
        str.getClass();
        return new t1f(wh9.t, str, null, null);
    }

    public static final void t(String str, t8g t8gVar, xj7 xj7Var, uu5 uu5Var, int i) {
        uu5 uu5Var2;
        uu5Var.k0(683573164);
        int i2 = (uu5Var.g(str) ? 4 : 2) | i | (uu5Var.g(t8gVar) ? 32 : 16) | (uu5Var.g(xj7Var) ? 256 : 128);
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            uu5Var2 = uu5Var;
            qt.a(leg.H0(ttf.v(xj7Var, 48.0f, 0.0f, 2), 8.0f, 0.0f, 2), null, ul8.N(2059486082, new ixe((Object) t8gVar, (Object) str, (byte) 3), uu5Var), uu5Var2, 3072, 6);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new hed((Object) str, (Object) t8gVar, (Object) xj7Var, i, (byte) 20);
        }
    }

    public static HashSet t0(int i) {
        int iCeil;
        if (i < 3) {
            qgl.v(i, "expectedSize");
            iCeil = i + 1;
        } else {
            iCeil = i < 1073741824 ? (int) Math.ceil(((double) i) / 0.75d) : Integer.MAX_VALUE;
        }
        return new HashSet(iCeil);
    }

    public static final void u(final u0d u0dVar, final boolean z, final long j, final k9g k9gVar, final boolean z2, final sr9 sr9Var, uu5 uu5Var, final int i) {
        String strReplace;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(1639848002);
        int i2 = i | (uu5Var2.g(u0dVar) ? 4 : 2) | (uu5Var2.h(z) ? 32 : 16) | (uu5Var2.f(j) ? 256 : 128) | (uu5Var2.g(k9gVar) ? 2048 : 1024) | (uu5Var2.h(z2) ? 16384 : 8192) | (uu5Var2.g(sr9Var) ? 131072 : 65536);
        if (uu5Var2.Y(i2 & 1, (i2 & 74899) != 74898)) {
            String strD0 = ual.d0(R.string.stats_list_separator, uu5Var2);
            String str = u0dVar.c;
            String str2 = u0dVar.e;
            String strP = lra.p(ql2.R0(ze0.M0(new String[]{str, str2}), strD0, null, null, null, 62), ": ", u0dVar.d);
            float f2 = h9g.a;
            sr9 sr9VarW = v76.w(sr9Var, j, new z3g(f2, f2, f2, f2));
            boolean zG = uu5Var2.g(strP);
            Object objT = uu5Var2.T();
            if (zG || objT == a13.a) {
                objT = new b5f(strP, (byte) 5);
                uu5Var2.t0(objT);
            }
            sr9 sr9VarG0 = leg.G0(a8e.a(sr9VarW, (gt5) objT), 12.0f, 10.0f);
            bo2 bo2VarA = zn2.a(new ee0(2.0f, true, new ds()), xe8.G, uu5Var2, 6);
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
            tl8.P(akd.y, uu5Var2, bo2VarA);
            tl8.P(akd.x, uu5Var2, scbVarM);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF0);
            sy1.e(u0dVar.a, u0dVar.b, t5h.a(k9gVar.i, ((pl8) uu5Var2.k(sl8.a)).a.q, 0L, null, null, 0L, null, 0L, null, null, 0, 16777214), null, 0.0f, 0L, z2, uu5Var, (i2 << 6) & 3670016);
            String strM = u0dVar.c;
            if (str2 != null) {
                if (z) {
                    strReplace = x7g.j(str2);
                } else {
                    z1d z1dVar = x7g.a;
                    strReplace = str2.replace(' ', (char) 160);
                    strReplace.getClass();
                }
                strM = cg5.m(strM, " · ", strReplace);
            }
            uu5Var2 = uu5Var;
            h9g.e(strM, k9gVar, null, uu5Var2, (i2 >> 6) & 112, 4);
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(z, j, k9gVar, z2, sr9Var, i) { // from class: b7g
                public final /* synthetic */ boolean t;
                public final /* synthetic */ long u;
                public final /* synthetic */ k9g v;
                public final /* synthetic */ boolean w;
                public final /* synthetic */ sr9 x;

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(1);
                    h6e.u(this.q, this.t, this.u, this.v, this.w, this.x, (uu5) obj, iK);
                    return woi.a;
                }
            };
        }
    }

    public static final b1d u0(loe loeVar, foe foeVar) {
        if (foeVar == null) {
            return null;
        }
        p3a p3aVar = loeVar.d;
        Object[] objArr = p3aVar.a;
        int i = p3aVar.b;
        for (int i2 = 0; i2 < i; i2++) {
            if (e77.i(((moe) objArr[i2]).G, foeVar)) {
                if (foeVar.F) {
                    return !foeVar.K ? foeVar.I : qgl.g(foeVar.u1().c0(rn3.R(foeVar), 0L, (6 & 4) != 0), d26.P(rn3.R(foeVar).u));
                }
                return null;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [boolean, byte, int] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v38 */
    /* JADX WARN: Type inference failed for: r1v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v42 */
    /* JADX WARN: Type inference failed for: r40v0, types: [uu5] */
    public static final void v(final ArrayList arrayList, final boolean z, final t8g t8gVar, final k9g k9gVar, final boolean z2, uu5 uu5Var, final int i) {
        ArrayList arrayList2;
        boolean z3;
        t8g t8gVar2;
        f0d f0dVarW;
        ut5 ut5Var;
        c5h c5hVar;
        Object obj;
        c5h c5hVar2;
        int i2;
        Object obj2;
        u0d u0dVar;
        ?? r1;
        uu5Var.k0(563534361);
        int i3 = 2;
        int i4 = i | (uu5Var.g(arrayList) ? 4 : 2) | (uu5Var.h(z) ? 32 : 16) | (uu5Var.g(t8gVar) ? 256 : 128) | (uu5Var.g(k9gVar) ? 2048 : 1024) | (uu5Var.h(z2) ? 16384 : 8192);
        ?? r14 = 0;
        if (uu5Var.Y(i4 & 1, (i4 & 9363) != 9362)) {
            if (!arrayList.isEmpty()) {
                arrayList2 = arrayList;
                z3 = z;
                uu5Var.i0(390648442);
                final ArrayList arrayList3 = new ArrayList(rl2.t0(arrayList2, 10));
                int size = arrayList2.size();
                int i5 = 0;
                while (true) {
                    Object obj3 = a13.a;
                    if (i5 >= size) {
                        uu5Var.r(r14);
                        t8gVar2 = t8gVar;
                        long j = t8gVar2.q;
                        ArrayList arrayList4 = new ArrayList(rl2.t0(arrayList3, 10));
                        int size2 = arrayList3.size();
                        int i6 = 0;
                        while (i6 < size2) {
                            Object obj4 = arrayList3.get(i6);
                            i6++;
                            u0d u0dVar2 = (u0d) obj4;
                            arrayList4.add((String) u0dVar2.b.j(Long.valueOf(u0dVar2.a)));
                            j = j;
                        }
                        final long j2 = j;
                        ArrayList arrayList5 = new ArrayList(rl2.t0(arrayList3, 10));
                        int size3 = arrayList3.size();
                        int i7 = 0;
                        while (i7 < size3) {
                            Object obj5 = arrayList3.get(i7);
                            i7++;
                            arrayList5.add(((u0d) obj5).e);
                        }
                        c5h c5hVarS = zsk.S(0, 1, uu5Var);
                        int i8 = i4 & 7168;
                        boolean zG = uu5Var.g(arrayList5) | (i8 == 2048) | uu5Var.g(c5hVarS);
                        Object objT = uu5Var.T();
                        if (zG || objT == obj3) {
                            ArrayList arrayList6 = new ArrayList(rl2.t0(arrayList5, 10));
                            int size4 = arrayList5.size();
                            int i9 = 0;
                            while (i9 < size4) {
                                Object obj6 = arrayList5.get(i9);
                                i9++;
                                String str = (String) obj6;
                                if (str != null) {
                                    c5h c5hVar3 = c5hVarS;
                                    c5hVar2 = c5hVar3;
                                    i2 = (int) (c5h.a(c5hVar3, x7g.j(str), k9gVar.m, false, 1, 0L, null, null, 2020).c >> 32);
                                } else {
                                    c5hVar2 = c5hVarS;
                                    i2 = 0;
                                }
                                arrayList6.add(Integer.valueOf(i2));
                                c5hVarS = c5hVar2;
                                obj3 = obj3;
                            }
                            c5hVar = c5hVarS;
                            obj = obj3;
                            uu5Var.t0(arrayList6);
                            obj2 = arrayList6;
                        } else {
                            c5hVar = c5hVarS;
                            obj = obj3;
                            obj2 = objT;
                        }
                        final List list = (List) obj2;
                        boolean zG2 = uu5Var.g(arrayList4) | uu5Var.g(list) | (i8 == 2048) | uu5Var.g(c5hVar);
                        Object objT2 = uu5Var.T();
                        if (zG2 || objT2 == obj) {
                            Iterator it = arrayList4.iterator();
                            if (!it.hasNext()) {
                                w46.b();
                                return;
                            }
                            c5h c5hVar4 = c5hVar;
                            int i10 = (int) (c5h.a(c5hVar4, (String) it.next(), k9gVar.i, false, 1, 0L, null, null, 2020).c >> 32);
                            while (it.hasNext()) {
                                int i11 = (int) (c5h.a(c5hVar4, (String) it.next(), k9gVar.i, false, 1, 0L, null, null, 2020).c >> 32);
                                if (i10 < i11) {
                                    i10 = i11;
                                }
                            }
                            objT2 = Integer.valueOf(Math.max(i10, ((Number) ql2.X0(list)).intValue()));
                            uu5Var.t0(objT2);
                        }
                        final int iIntValue = ((Number) objT2).intValue();
                        final w04 w04Var = (w04) uu5Var.k(x13.e);
                        qt.a(leg.H0(pr9.q, 16.0f, 0.0f, 2), null, ul8.N(28520943, new vt5() { // from class: x6g
                            /* JADX WARN: Code duplicated, block: B:35:0x00cf  */
                            /* JADX WARN: Code duplicated, block: B:37:0x00db  */
                            /* JADX WARN: Code duplicated, block: B:38:0x00de  */
                            /* JADX WARN: Code duplicated, block: B:42:0x011a  */
                            /* JADX WARN: Code duplicated, block: B:43:0x011e  */
                            /* JADX WARN: Code duplicated, block: B:46:0x0142  */
                            /* JADX WARN: Code duplicated, block: B:48:0x0187  */
                            /* JADX WARN: Code duplicated, block: B:49:0x018b  */
                            /* JADX WARN: Code duplicated, block: B:53:0x01a8  */
                            /* JADX WARN: Code duplicated, block: B:55:0x01c8  */
                            /* JADX WARN: Code duplicated, block: B:58:0x01d1  */
                            /* JADX WARN: Code duplicated, block: B:60:0x01d5  */
                            /* JADX WARN: Code duplicated, block: B:64:0x0226  */
                            /* JADX WARN: Code duplicated, block: B:66:0x022b  */
                            /* JADX WARN: Code duplicated, block: B:69:0x0234  */
                            /* JADX WARN: Code duplicated, block: B:71:0x0238  */
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // defpackage.vt5
                            public final Object g(Object obj7, Object obj8, Object obj9) {
                                int i12;
                                int i13;
                                int iMin;
                                int iH;
                                ArrayList arrayList7;
                                Iterator it2;
                                pr9 pr9Var;
                                boolean z4;
                                za7 za7Var;
                                ArrayList arrayListD0;
                                int size5;
                                int i14;
                                List list2;
                                Iterator itP;
                                int size6;
                                int i15;
                                float f2;
                                float f3;
                                boolean z5;
                                Object next;
                                e00 e00Var = akd.w;
                                e00 e00Var2 = akd.z;
                                e00 e00Var3 = akd.x;
                                e00 e00Var4 = akd.y;
                                ao1 ao1Var = (ao1) obj7;
                                uu5 uu5Var2 = (uu5) obj8;
                                int iIntValue2 = ((Integer) obj9).intValue();
                                ao1Var.getClass();
                                if ((iIntValue2 & 6) == 0) {
                                    iIntValue2 |= uu5Var2.g(ao1Var) ? 4 : 2;
                                }
                                if (uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                    w04 w04Var2 = w04Var;
                                    int iN0 = w04Var2.N0(8.0f);
                                    int iN1 = w04Var2.N0(24.0f);
                                    ArrayList arrayList8 = arrayList3;
                                    int size7 = arrayList8.size();
                                    int i16 = iIntValue + iN1;
                                    long j3 = ao1Var.b;
                                    int iH2 = g63.h(j3);
                                    float fR0 = w04Var2.r0();
                                    if (size7 <= 1 || fR0 >= 1.5f) {
                                        i12 = 1;
                                    } else {
                                        Iterator it3 = zsk.E(size7, 2).iterator();
                                        i12 = 1;
                                        while (true) {
                                            t47 t47Var = (t47) it3;
                                            Iterator it4 = it3;
                                            if (!t47Var.u) {
                                                next = null;
                                                break;
                                            }
                                            next = t47Var.next();
                                            int iIntValue3 = ((Number) next).intValue();
                                            if (((iIntValue3 - 1) * iN0) + (iIntValue3 * i16) <= iH2) {
                                                break;
                                            }
                                            it3 = it4;
                                        }
                                        Integer num = (Integer) next;
                                        if (num != null) {
                                            int iIntValue4 = num.intValue();
                                            int i17 = ((size7 + iIntValue4) - 1) / iIntValue4;
                                            i13 = ((size7 + i17) - 1) / i17;
                                        }
                                        iMin = Math.min(2, i13);
                                        iH = ((g63.h(j3) - ((iMin - 1) * iN0)) / iMin) - iN1;
                                        List list3 = list;
                                        arrayList7 = new ArrayList(rl2.t0(list3, 10));
                                        it2 = list3.iterator();
                                        while (it2.hasNext()) {
                                            if (((Number) it2.next()).intValue() <= iH) {
                                                z5 = i12;
                                            } else {
                                                z5 = 0;
                                            }
                                            arrayList7.add(Boolean.valueOf(z5));
                                        }
                                        bo2 bo2VarA = zn2.a(new ee0(8.0f, i12, new ds()), xe8.G, uu5Var2, 0);
                                        int iHashCode = Long.hashCode(uu5Var2.U);
                                        scb scbVarM = uu5Var2.m();
                                        pr9Var = pr9.q;
                                        sr9 sr9VarF0 = v7h.f0(uu5Var2, pr9Var);
                                        u03.d.getClass();
                                        uu5Var2.m0();
                                        z4 = uu5Var2.T;
                                        za7Var = ci7.l0;
                                        if (z4) {
                                            uu5Var2.l(za7Var);
                                        } else {
                                            uu5Var2.w0();
                                        }
                                        tl8.P(e00Var4, uu5Var2, bo2VarA);
                                        tl8.P(e00Var3, uu5Var2, scbVarM);
                                        tb2.x(iHashCode, uu5Var2, e00Var2, uu5Var2);
                                        tl8.P(e00Var, uu5Var2, sr9VarF0);
                                        uu5Var2.i0(-295645755);
                                        arrayListD0 = ql2.D0(ql2.F1(arrayList8, arrayList7), iMin);
                                        size5 = arrayListD0.size();
                                        i14 = 0;
                                        while (i14 < size5) {
                                            int i18 = i14 + 1;
                                            list2 = (List) arrayListD0.get(i14);
                                            sr9 sr9VarW = lyb.w(ttf.f(pr9Var, 1.0f), y67.q);
                                            int i19 = iMin;
                                            xhd xhdVarA = uhd.a(new ee0(8.0f, true, new ds()), xe8.D, uu5Var2, 0);
                                            int iHashCode2 = Long.hashCode(uu5Var2.U);
                                            scb scbVarM2 = uu5Var2.m();
                                            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarW);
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
                                            itP = b3.p(uu5Var2, sr9VarF1, e00Var, -1807163774, list2);
                                            while (itP.hasNext()) {
                                                k3b k3bVar = (k3b) itP.next();
                                                u0d u0dVar3 = (u0d) k3bVar.q;
                                                boolean zBooleanValue = ((Boolean) k3bVar.t).booleanValue();
                                                e00 e00Var5 = e00Var;
                                                e00 e00Var6 = e00Var2;
                                                if (1.0f <= 0.0d) {
                                                    h17.a("invalid weight; must be greater than zero");
                                                }
                                                if (1.0f > Float.MAX_VALUE) {
                                                    f3 = Float.MAX_VALUE;
                                                } else {
                                                    f3 = 1.0f;
                                                }
                                                h6e.u(u0dVar3, zBooleanValue, j2, k9gVar, z2, ttf.c(new xj7(f3, true), 1.0f), uu5Var2, 0);
                                                arrayListD0 = arrayListD0;
                                                size5 = size5;
                                                list2 = list2;
                                                e00Var = e00Var5;
                                                e00Var2 = e00Var6;
                                                za7Var = za7Var;
                                            }
                                            e00 e00Var7 = e00Var;
                                            e00 e00Var8 = e00Var2;
                                            ArrayList arrayList9 = arrayListD0;
                                            int i20 = size5;
                                            za7 za7Var2 = za7Var;
                                            uu5Var2.r(false);
                                            uu5Var2.i0(-1807157960);
                                            size6 = i19 - list2.size();
                                            for (i15 = 0; i15 < size6; i15++) {
                                                if (1.0f <= 0.0d) {
                                                    h17.a("invalid weight; must be greater than zero");
                                                }
                                                if (1.0f > Float.MAX_VALUE) {
                                                    f2 = Float.MAX_VALUE;
                                                } else {
                                                    f2 = 1.0f;
                                                }
                                                ayc.k(uu5Var2, new xj7(f2, true));
                                            }
                                            uu5Var2.r(false);
                                            uu5Var2.r(true);
                                            iMin = i19;
                                            arrayListD0 = arrayList9;
                                            size5 = i20;
                                            i14 = i18;
                                            e00Var = e00Var7;
                                            e00Var2 = e00Var8;
                                            za7Var = za7Var2;
                                        }
                                        uu5Var2.r(false);
                                        uu5Var2.r(true);
                                    }
                                    i13 = i12;
                                    iMin = Math.min(2, i13);
                                    iH = ((g63.h(j3) - ((iMin - 1) * iN0)) / iMin) - iN1;
                                    List list4 = list;
                                    arrayList7 = new ArrayList(rl2.t0(list4, 10));
                                    it2 = list4.iterator();
                                    while (it2.hasNext()) {
                                        if (((Number) it2.next()).intValue() <= iH) {
                                            z5 = i12;
                                        } else {
                                            z5 = 0;
                                        }
                                        arrayList7.add(Boolean.valueOf(z5));
                                    }
                                    bo2 bo2VarA2 = zn2.a(new ee0(8.0f, i12, new ds()), xe8.G, uu5Var2, 0);
                                    int iHashCode3 = Long.hashCode(uu5Var2.U);
                                    scb scbVarM3 = uu5Var2.m();
                                    pr9Var = pr9.q;
                                    sr9 sr9VarF2 = v7h.f0(uu5Var2, pr9Var);
                                    u03.d.getClass();
                                    uu5Var2.m0();
                                    z4 = uu5Var2.T;
                                    za7Var = ci7.l0;
                                    if (z4) {
                                        uu5Var2.l(za7Var);
                                    } else {
                                        uu5Var2.w0();
                                    }
                                    tl8.P(e00Var4, uu5Var2, bo2VarA2);
                                    tl8.P(e00Var3, uu5Var2, scbVarM3);
                                    tb2.x(iHashCode3, uu5Var2, e00Var2, uu5Var2);
                                    tl8.P(e00Var, uu5Var2, sr9VarF2);
                                    uu5Var2.i0(-295645755);
                                    arrayListD0 = ql2.D0(ql2.F1(arrayList8, arrayList7), iMin);
                                    size5 = arrayListD0.size();
                                    i14 = 0;
                                    while (i14 < size5) {
                                        int i110 = i14 + 1;
                                        list2 = (List) arrayListD0.get(i14);
                                        sr9 sr9VarW2 = lyb.w(ttf.f(pr9Var, 1.0f), y67.q);
                                        int i111 = iMin;
                                        xhd xhdVarA2 = uhd.a(new ee0(8.0f, true, new ds()), xe8.D, uu5Var2, 0);
                                        int iHashCode4 = Long.hashCode(uu5Var2.U);
                                        scb scbVarM4 = uu5Var2.m();
                                        sr9 sr9VarF3 = v7h.f0(uu5Var2, sr9VarW2);
                                        u03.d.getClass();
                                        uu5Var2.m0();
                                        if (uu5Var2.T) {
                                            uu5Var2.l(za7Var);
                                        } else {
                                            uu5Var2.w0();
                                        }
                                        tl8.P(e00Var4, uu5Var2, xhdVarA2);
                                        tl8.P(e00Var3, uu5Var2, scbVarM4);
                                        tb2.x(iHashCode4, uu5Var2, e00Var2, uu5Var2);
                                        itP = b3.p(uu5Var2, sr9VarF3, e00Var, -1807163774, list2);
                                        while (itP.hasNext()) {
                                            k3b k3bVar2 = (k3b) itP.next();
                                            u0d u0dVar4 = (u0d) k3bVar2.q;
                                            boolean zBooleanValue2 = ((Boolean) k3bVar2.t).booleanValue();
                                            e00 e00Var9 = e00Var;
                                            e00 e00Var10 = e00Var2;
                                            if (1.0f <= 0.0d) {
                                                h17.a("invalid weight; must be greater than zero");
                                            }
                                            if (1.0f > Float.MAX_VALUE) {
                                                f3 = Float.MAX_VALUE;
                                            } else {
                                                f3 = 1.0f;
                                            }
                                            h6e.u(u0dVar4, zBooleanValue2, j2, k9gVar, z2, ttf.c(new xj7(f3, true), 1.0f), uu5Var2, 0);
                                            arrayListD0 = arrayListD0;
                                            size5 = size5;
                                            list2 = list2;
                                            e00Var = e00Var9;
                                            e00Var2 = e00Var10;
                                            za7Var = za7Var;
                                        }
                                        e00 e00Var11 = e00Var;
                                        e00 e00Var12 = e00Var2;
                                        ArrayList arrayList10 = arrayListD0;
                                        int i21 = size5;
                                        za7 za7Var3 = za7Var;
                                        uu5Var2.r(false);
                                        uu5Var2.i0(-1807157960);
                                        size6 = i111 - list2.size();
                                        while (i15 < size6) {
                                            if (1.0f <= 0.0d) {
                                                h17.a("invalid weight; must be greater than zero");
                                            }
                                            if (1.0f > Float.MAX_VALUE) {
                                                f2 = Float.MAX_VALUE;
                                            } else {
                                                f2 = 1.0f;
                                            }
                                            ayc.k(uu5Var2, new xj7(f2, true));
                                        }
                                        uu5Var2.r(false);
                                        uu5Var2.r(true);
                                        iMin = i111;
                                        arrayListD0 = arrayList10;
                                        size5 = i21;
                                        i14 = i110;
                                        e00Var = e00Var11;
                                        e00Var2 = e00Var12;
                                        za7Var = za7Var3;
                                    }
                                    uu5Var2.r(false);
                                    uu5Var2.r(true);
                                } else {
                                    uu5Var2.b0();
                                }
                                return woi.a;
                            }
                        }, uu5Var), uu5Var, 3072, 6);
                        break;
                    }
                    Object obj7 = arrayList2.get(i5);
                    int i12 = i5 + 1;
                    sed sedVar = (sed) obj7;
                    Resources resources = (Resources) uu5Var.k(st.c);
                    gt5 gt5VarS = h9g.s(uu5Var);
                    if (sedVar instanceof qed) {
                        uu5Var.i0(1315525630);
                        wu3 wu3Var = ((qed) sedVar).a;
                        u0dVar = new u0d(wu3Var.b(), gt5VarS, ual.d0(R.string.stats_biggest_day, uu5Var), lyb.t(wu3Var.b(), i3, r14, uu5Var, r14), x7g.e(wu3Var.a, z3 ? "yMMMd" : "MMMd"));
                        uu5Var.r(r14);
                        r1 = r14;
                    } else if (sedVar instanceof ped) {
                        uu5Var.i0(1315861670);
                        boolean zI = uu5Var.i(resources);
                        Object objT3 = uu5Var.T();
                        if (zI || objT3 == obj3) {
                            objT3 = new y6g(resources, r14);
                            uu5Var.t0(objT3);
                        }
                        gt5 gt5Var = (gt5) objT3;
                        String strD0 = ual.d0(R.string.stats_best_streak_label, uu5Var);
                        uu3 uu3Var = ((ped) sedVar).a;
                        String strO0 = o0(uu3Var, z3);
                        long jA = uu3Var.a();
                        Object objJ = gt5Var.j(Long.valueOf(uu3Var.a()));
                        objJ.getClass();
                        u0dVar = new u0d(jA, gt5Var, strD0, (String) objJ, strO0);
                        r1 = 0;
                        uu5Var.r(false);
                    } else {
                        if (!(sedVar instanceof red)) {
                            throw q8k.g(1566456078, uu5Var, false);
                        }
                        uu5Var.i0(1316252363);
                        red redVar = (red) sedVar;
                        String strD = x7g.d(redVar.b);
                        boolean zI2 = uu5Var.i(resources) | uu5Var.g(strD);
                        Object objT4 = uu5Var.T();
                        if (zI2 || objT4 == obj3) {
                            objT4 = new hyd((Object) resources, (Object) strD, (byte) 16);
                            uu5Var.t0(objT4);
                        }
                        gt5 gt5Var2 = (gt5) objT4;
                        String strD1 = ual.d0(R.string.stats_days_watched_label, uu5Var);
                        long j3 = redVar.a;
                        Object objJ2 = gt5Var2.j(Long.valueOf(j3));
                        objJ2.getClass();
                        u0dVar = new u0d(j3, gt5Var2, strD1, (String) objJ2, null);
                        r1 = 0;
                        uu5Var.r(false);
                    }
                    arrayList3.add(u0dVar);
                    r14 = r1;
                    i5 = i12;
                    i3 = 2;
                }
            } else {
                f0dVarW = uu5Var.w();
                if (f0dVarW == null) {
                    return;
                }
                final byte b2 = 0;
                ut5Var = new ut5(arrayList, z, t8gVar, k9gVar, z2, i, b2) { // from class: w6g
                    public final /* synthetic */ byte q;
                    public final /* synthetic */ ArrayList t;
                    public final /* synthetic */ boolean u;
                    public final /* synthetic */ t8g v;
                    public final /* synthetic */ k9g w;
                    public final /* synthetic */ boolean x;

                    {
                        this.q = b2;
                    }

                    @Override // defpackage.ut5
                    public final Object p(Object obj8, Object obj9) {
                        byte b3 = this.q;
                        woi woiVar = woi.a;
                        switch (b3) {
                            case 0:
                                ((Integer) obj9).getClass();
                                int iK = nal.K(1);
                                h6e.v(this.t, this.u, this.v, this.w, this.x, (uu5) obj8, iK);
                                break;
                            default:
                                ((Integer) obj9).getClass();
                                int iK2 = nal.K(1);
                                h6e.v(this.t, this.u, this.v, this.w, this.x, (uu5) obj8, iK2);
                                break;
                        }
                        return woiVar;
                    }
                };
            }
            f0dVarW.d = ut5Var;
        }
        arrayList2 = arrayList;
        z3 = z;
        t8gVar2 = t8gVar;
        uu5Var.b0();
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            final byte b3 = 1;
            final ArrayList arrayList7 = arrayList2;
            final boolean z4 = z3;
            final t8g t8gVar3 = t8gVar2;
            ut5Var = new ut5(arrayList7, z4, t8gVar3, k9gVar, z2, i, b3) { // from class: w6g
                public final /* synthetic */ byte q;
                public final /* synthetic */ ArrayList t;
                public final /* synthetic */ boolean u;
                public final /* synthetic */ t8g v;
                public final /* synthetic */ k9g w;
                public final /* synthetic */ boolean x;

                {
                    this.q = b3;
                }

                @Override // defpackage.ut5
                public final Object p(Object obj8, Object obj9) {
                    byte b4 = this.q;
                    woi woiVar = woi.a;
                    switch (b4) {
                        case 0:
                            ((Integer) obj9).getClass();
                            int iK = nal.K(1);
                            h6e.v(this.t, this.u, this.v, this.w, this.x, (uu5) obj8, iK);
                            break;
                        default:
                            ((Integer) obj9).getClass();
                            int iK2 = nal.K(1);
                            h6e.v(this.t, this.u, this.v, this.w, this.x, (uu5) obj8, iK2);
                            break;
                    }
                    return woiVar;
                }
            };
            f0dVarW.d = ut5Var;
        }
    }

    public static final String v0(wa7 wa7Var, String... strArr) {
        String str;
        String strE;
        int length = strArr.length;
        int i = 0;
        while (true) {
            str = null;
            if (i >= length) {
                break;
            }
            Object obj = ((pb7) wa7Var).get(strArr[i]);
            zb7 zb7Var = obj instanceof zb7 ? (zb7) obj : null;
            if (zb7Var != null && (strE = xa7.e(zb7Var)) != null && !xcg.X0(strE)) {
                str = strE;
            }
            if (str != null) {
                break;
            }
            i++;
        }
        return str;
    }

    public static final void w(ybh ybhVar, ml7 ml7Var, uu5 uu5Var, int i) {
        ml7Var.getClass();
        uu5Var.k0(29603744);
        int i2 = (uu5Var.i(ybhVar) ? 4 : 2) | i | (uu5Var.g(ml7Var) ? 32 : 16);
        byte b2 = 1;
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            boolean zI = uu5Var.i(ybhVar) | ((i2 & 112) == 32);
            Object objT = uu5Var.T();
            if (zI || objT == a13.a) {
                objT = new sbe((byte) 27, (ja3) null, (Object) ybhVar, (Object) ml7Var);
                uu5Var.t0(objT);
            }
            jn4.h((ut5) objT, uu5Var, ybhVar);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new d9h(ybhVar, ml7Var, i, b2);
        }
    }

    public static final String w0(rkb rkbVar, uu5 uu5Var) {
        String strV;
        String strV2;
        int i = rkbVar.b;
        Integer numValueOf = Integer.valueOf(i);
        if (i <= 0) {
            numValueOf = null;
        }
        if (numValueOf == null) {
            uu5Var.i0(1673952845);
            uu5Var.r(false);
            strV = null;
        } else {
            uu5Var.i0(1673952846);
            int iIntValue = numValueOf.intValue();
            strV = ual.V(R.plurals.streak_episode_count, iIntValue, new Object[]{Integer.valueOf(iIntValue)}, uu5Var);
            uu5Var.r(false);
        }
        int i2 = rkbVar.c;
        Integer numValueOf2 = Integer.valueOf(i2);
        if (i2 <= 0) {
            numValueOf2 = null;
        }
        if (numValueOf2 == null) {
            uu5Var.i0(1674059919);
            uu5Var.r(false);
            strV2 = null;
        } else {
            uu5Var.i0(1674059920);
            int iIntValue2 = numValueOf2.intValue();
            strV2 = ual.V(R.plurals.streak_movie_count, iIntValue2, new Object[]{Integer.valueOf(iIntValue2)}, uu5Var);
            uu5Var.r(false);
        }
        String strR0 = ql2.R0(ze0.M0(new String[]{strV, strV2}), ual.d0(R.string.stats_list_separator, uu5Var), null, null, null, 62);
        if (strR0.length() == 0) {
            return null;
        }
        return strR0;
    }

    public static final void x(ybh ybhVar, do7 do7Var, uu5 uu5Var, int i) {
        do7Var.getClass();
        uu5Var.k0(-1105598136);
        byte b2 = 2;
        int i2 = (uu5Var.i(ybhVar) ? 4 : 2) | i | (uu5Var.g(do7Var) ? 32 : 16);
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            boolean zI = uu5Var.i(ybhVar) | ((i2 & 112) == 32);
            Object objT = uu5Var.T();
            if (zI || objT == a13.a) {
                objT = new sbe((byte) 26, (ja3) null, (Object) ybhVar, (Object) do7Var);
                uu5Var.t0(objT);
            }
            jn4.h((ut5) objT, uu5Var, ybhVar);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new d9h(ybhVar, do7Var, i, b2);
        }
    }

    public static final String x0(String str, rkb rkbVar, uu5 uu5Var) {
        return cg5.m(str, ": ", ql2.R0(ze0.M0(new String[]{lyb.t(rkbVar.a, 2, 0, uu5Var, false), w0(rkbVar, uu5Var)}), ual.d0(R.string.stats_list_separator, uu5Var), null, null, null, 62));
    }

    public static final void y(gce gceVar, et5 et5Var, et5 et5Var2, et5 et5Var3, et5 et5Var4, et5 et5Var5, uu5 uu5Var, int i) {
        et5 et5Var6;
        et5 et5Var7;
        et5 et5Var8;
        et5 et5Var9;
        et5 et5Var10;
        gce gceVar2;
        et5Var.getClass();
        et5Var2.getClass();
        et5Var3.getClass();
        et5Var4.getClass();
        et5Var5.getClass();
        uu5Var.k0(-885365832);
        int i2 = (uu5Var.e(gceVar == null ? -1 : gceVar.ordinal()) ? 4 : 2) | i | (uu5Var.i(et5Var) ? 32 : 16) | (uu5Var.i(et5Var2) ? 256 : 128) | (uu5Var.i(et5Var3) ? 2048 : 1024) | (uu5Var.i(et5Var4) ? 16384 : 8192) | (uu5Var.i(et5Var5) ? 131072 : 65536);
        if (uu5Var.Y(i2 & 1, (74899 & i2) != 74898)) {
            et5Var6 = et5Var5;
            jge jgeVar = new jge(gceVar, et5Var, et5Var2, et5Var3, et5Var4, et5Var6);
            gceVar2 = gceVar;
            et5Var10 = et5Var;
            et5Var9 = et5Var2;
            et5Var8 = et5Var3;
            et5Var7 = et5Var4;
            c6e.s(null, ul8.N(1857958430, jgeVar, uu5Var), uu5Var, 54);
        } else {
            et5Var6 = et5Var5;
            et5Var7 = et5Var4;
            et5Var8 = et5Var3;
            et5Var9 = et5Var2;
            et5Var10 = et5Var;
            gceVar2 = gceVar;
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new jge(gceVar2, et5Var10, et5Var9, et5Var8, et5Var7, et5Var6, i);
        }
    }

    public static final e9g y0(gf5 gf5Var) {
        return new e9g(gf5Var.a, gf5Var.b, gf5Var.f, gf5Var.h, gf5Var.g, gf5Var.d, gf5Var.c, null, null, 1920);
    }

    public static final void z(int i, et5 et5Var, uu5 uu5Var, boolean z) {
        boolean z2;
        et5 et5Var2;
        uu5 uu5Var2;
        uu5Var.k0(-2015561335);
        int i2 = (uu5Var.h(z) ? 4 : 2) | i | (uu5Var.i(et5Var) ? 32 : 16);
        byte b2 = 14;
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            cn2 cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
            jhd jhdVar = khd.a;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarQ = ayc.q(dtk.g(pr9Var, jhdVar), z, null, new hgd(0), et5Var, 10);
            yk6 yk6Var = x57.a;
            sr9 sr9VarP = ttf.p(sr9VarQ.K(lm9.q), 40.0f);
            boolean z3 = (i2 & 14) == 4;
            Object objT = uu5Var.T();
            if (z3 || objT == a13.a) {
                objT = new q21((byte) 10, z);
                uu5Var.t0(objT);
            }
            sr9 sr9VarW = v76.w(ick.Z(sr9VarP, (gt5) objT), cn2Var.a, jhdVar);
            wa9 wa9VarC = tn1.c(xe8.y, false);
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
            et5Var2 = et5Var;
            z2 = z;
            uu5Var2 = uu5Var;
            rs6.a(as4.L(), ual.d0(R.string.share, uu5Var), ttf.p(pr9Var, 18.0f), cn2Var.b, uu5Var2, 384, 0);
            uu5Var2.r(true);
        } else {
            z2 = z;
            et5Var2 = et5Var;
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new o21(z2, et5Var2, i, b2);
        }
    }

    public static final void z0(oj8 oj8Var, r0h r0hVar, r0h r0hVar2, j27 j27Var, boolean z) {
        h4a h4aVar = (h4a) j27Var.t;
        int i = h4aVar.u;
        if (i > 1) {
            oj8Var.F0(new d6h(0, r0hVar.u.toString(), r0hVar2.u.toString(), r0hVar.v, r0hVar2.v, 0L, false, 32));
            return;
        }
        if (i == 1) {
            q32 q32Var = (q32) h4aVar.q[0];
            long jC = ual.c(q32Var.c, q32Var.d);
            q32 q32Var2 = (q32) ((h4a) j27Var.t).q[0];
            long jC2 = ual.c(q32Var2.a, q32Var2.b);
            long jS = ual.s(r0hVar.u.length(), jC);
            long jS2 = ual.s(r0hVar2.u.length(), jC2);
            if (!h5h.c(jC, jS) || !h5h.c(jC2, jS2) || h5h.g(jS) != h5h.g(jS2)) {
                oj8Var.F0(new d6h(0, r0hVar.u.toString(), r0hVar2.u.toString(), r0hVar.v, r0hVar2.v, 0L, false, 32));
            } else {
                if (h5h.d(jS) && h5h.d(jS2)) {
                    return;
                }
                oj8Var.F0(new d6h(h5h.g(jS), ual.f0(jS, r0hVar), ual.f0(jS2, r0hVar2), r0hVar.v, r0hVar2.v, 0L, z, 32));
            }
        }
    }
}
