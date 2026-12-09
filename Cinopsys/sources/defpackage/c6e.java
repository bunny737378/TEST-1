package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.Spanned;
import android.view.InputDevice;
import android.view.KeyEvent;
import android.view.inputmethod.ExtractedText;
import com.cinopsys.movieshows.R;
import j$.time.DayOfWeek;
import j$.util.Collection;
import java.io.EOFException;
import java.nio.charset.Charset;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c6e {
    /* JADX WARN: Code duplicated, block: B:147:0x0433  */
    /* JADX WARN: Code duplicated, block: B:152:0x0450  */
    /* JADX WARN: Code duplicated, block: B:201:0x05dd  */
    /* JADX WARN: Code duplicated, block: B:346:0x0a00  */
    /* JADX WARN: Code duplicated, block: B:347:0x0a13  */
    /* JADX WARN: Code duplicated, block: B:351:0x0a2a  */
    /* JADX WARN: Code duplicated, block: B:354:0x0a3b  */
    /* JADX WARN: Code duplicated, block: B:355:0x0a48  */
    /* JADX WARN: Code duplicated, block: B:358:0x0a6e  */
    /* JADX WARN: Code duplicated, block: B:359:0x0a75  */
    /* JADX WARN: Code duplicated, block: B:362:0x0a8b  */
    /* JADX WARN: Code duplicated, block: B:363:0x0a92  */
    /* JADX WARN: Code duplicated, block: B:366:0x0a9e  */
    /* JADX WARN: Code duplicated, block: B:367:0x0aa9  */
    /* JADX WARN: Code duplicated, block: B:371:0x0af8  */
    /* JADX WARN: Code duplicated, block: B:372:0x0b05  */
    /* JADX WARN: Code duplicated, block: B:374:0x0b15  */
    /* JADX WARN: Code duplicated, block: B:377:0x0b27  */
    /* JADX WARN: Code duplicated, block: B:378:0x0b2c  */
    /* JADX WARN: Code duplicated, block: B:381:0x0b33  */
    /* JADX WARN: Code duplicated, block: B:382:0x0b36  */
    /* JADX WARN: Code duplicated, block: B:385:0x0b3c  */
    /* JADX WARN: Code duplicated, block: B:386:0x0b3f  */
    /* JADX WARN: Code duplicated, block: B:389:0x0b58  */
    /* JADX WARN: Code duplicated, block: B:392:0x0b9a  */
    /* JADX WARN: Code duplicated, block: B:393:0x0b9c  */
    /* JADX WARN: Code duplicated, block: B:398:0x0ba8  */
    /* JADX WARN: Code duplicated, block: B:401:0x0bbd  */
    /* JADX WARN: Code duplicated, block: B:402:0x0bbf  */
    /* JADX WARN: Code duplicated, block: B:406:0x0bc8  */
    /* JADX WARN: Code duplicated, block: B:410:0x0bf9  */
    /* JADX WARN: Code duplicated, block: B:412:0x0c04  */
    /* JADX WARN: Code duplicated, block: B:414:0x0c12  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v129 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v26, types: [cte] */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v3, types: [ja3] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v18, types: [et5] */
    /* JADX WARN: Type inference failed for: r14v10, types: [et5] */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r19v14 */
    /* JADX WARN: Type inference failed for: r19v18 */
    /* JADX WARN: Type inference failed for: r19v19 */
    /* JADX WARN: Type inference failed for: r19v20 */
    /* JADX WARN: Type inference failed for: r19v4 */
    /* JADX WARN: Type inference failed for: r19v5 */
    /* JADX WARN: Type inference failed for: r1v104 */
    /* JADX WARN: Type inference failed for: r1v105 */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r1v40, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v81, types: [ze] */
    /* JADX WARN: Type inference failed for: r1v82 */
    /* JADX WARN: Type inference failed for: r28v7 */
    /* JADX WARN: Type inference failed for: r2v20, types: [java.lang.Double] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v91 */
    /* JADX WARN: Type inference failed for: r3v43, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r56v0 */
    /* JADX WARN: Type inference failed for: r56v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r56v2 */
    /* JADX WARN: Type inference failed for: r5v113, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v65, types: [et5] */
    /* JADX WARN: Type inference failed for: r62v0 */
    /* JADX WARN: Type inference failed for: r62v1, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r62v2 */
    /* JADX WARN: Type inference failed for: r64v0 */
    /* JADX WARN: Type inference failed for: r64v1, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r64v2 */
    public static final void A(final et5 et5Var, final gt5 gt5Var, final gt5 gt5Var2, final vt5 vt5Var, vt5 vt5Var2, final gt5 gt5Var3, gt5 gt5Var4, final ut5 ut5Var, wt5 wt5Var, final gt5 gt5Var5, final xt5 xt5Var, final ut5 ut5Var2, final ut5 ut5Var3, wt5 wt5Var2, final ut5 ut5Var4, ut5 ut5Var5, wt5 wt5Var3, bze bzeVar, uu5 uu5Var, int i) {
        Object rydVar;
        e4a e4aVar;
        uu5 uu5Var2;
        bze bzeVar2;
        l6g l6gVar;
        Boolean bool;
        Object haVar;
        String str;
        jy1 jy1Var;
        ?? r12;
        ?? r13;
        bze bzeVar3;
        jy1 jy1Var2;
        jy1 jy1Var3;
        nx4 nx4Var;
        ?? r0;
        byte b;
        ?? r19;
        nx4 nx4Var2;
        cte cteVar;
        jy1 jy1Var4;
        e4a e4aVar2;
        Context context;
        e4a e4aVar3;
        jy1 jy1Var5;
        qh9 qh9Var;
        boolean zG;
        Object objT;
        qnc qncVar;
        Object objT2;
        char c;
        Integer num;
        String str2;
        ?? H0;
        String str3;
        ?? H1;
        ?? ValueOf;
        jy1 jy1Var6;
        qnc qncVar2;
        fj3 fj3Var;
        snc sncVar;
        String str4;
        Object objT3;
        jy1 jy1Var7;
        Integer num2;
        int iIntValue;
        String strC;
        String str5;
        String str6;
        String str7;
        String str8;
        Context context2;
        e4a e4aVar4;
        boolean z;
        boolean z2;
        Object objT4;
        byte b2;
        byte b3;
        Object objT5;
        jy1 jy1Var8;
        pgb pgbVar;
        Object objT6;
        jy1 jy1Var9;
        nx4 nx4Var3;
        cte cteVar2;
        jy1 jy1Var10;
        bze bzeVar4;
        ?? r110;
        ?? r14;
        ?? r15;
        boolean z3;
        bze bzeVar5;
        e4a e4aVar5;
        e4a e4aVar6;
        jy1 jy1Var11;
        boolean zI;
        Object objT7;
        boolean zI2;
        Object objT8;
        uu5 uu5Var3 = uu5Var;
        uu5Var3.k0(-1694433748);
        int i2 = i | (uu5Var3.i(et5Var) ? 4 : 2) | (uu5Var3.i(gt5Var) ? 32 : 16) | (uu5Var3.i(gt5Var2) ? 256 : 128) | (uu5Var3.i(vt5Var) ? 2048 : 1024) | (uu5Var3.i(vt5Var2) ? 16384 : 8192) | (uu5Var3.i(gt5Var3) ? 131072 : 65536) | (uu5Var3.i(gt5Var4) ? 1048576 : 524288) | (uu5Var3.i(ut5Var) ? 8388608 : 4194304) | (uu5Var3.i(wt5Var) ? 67108864 : 33554432) | (uu5Var3.i(gt5Var5) ? 536870912 : 268435456);
        int i3 = (uu5Var3.i(xt5Var) ? (char) 4 : (char) 2) | (uu5Var3.i(ut5Var2) ? ' ' : (char) 16) | (uu5Var3.i(ut5Var3) ? (char) 256 : (char) 128) | (uu5Var3.i(wt5Var2) ? (char) 2048 : (char) 1024) | (uu5Var3.i(ut5Var4) ? (char) 16384 : (char) 8192) | (uu5Var3.i(ut5Var5) ? (char) 0 : (char) 0) | (uu5Var3.i(wt5Var3) ? (char) 0 : (char) 0) | (uu5Var3.i(bzeVar) ? (char) 0 : (char) 0);
        if (uu5Var3.Y(i2 & 1, ((i2 & 306783379) == 306783378 && (i3 & 4793491) == 4793490) ? false : true)) {
            uu5Var3.d0();
            if ((i & 1) != 0 && !uu5Var3.D()) {
                uu5Var3.b0();
            }
            uu5Var3.s();
            wzi wziVarA = zl9.a(uu5Var3);
            zk4 zk4Var = zl9.a;
            qnc qncVar3 = (qnc) d26.R(r1d.a(qnc.class), wziVarA, null, (szi) uu5Var3.k(zk4Var), v76.I(wziVarA), uu5Var3);
            wzi wziVarA2 = zl9.a(uu5Var3);
            final fj3 fj3Var2 = (fj3) d26.R(r1d.a(fj3.class), wziVarA2, null, (szi) uu5Var3.k(zk4Var), v76.I(wziVarA2), uu5Var3);
            Object objT9 = uu5Var3.T();
            jy1 jy1Var12 = a13.a;
            ja3 ja3Var = null;
            if (objT9 == jy1Var12) {
                objT9 = tl8.B(null);
                uu5Var3.t0(objT9);
            }
            final e4a e4aVar7 = (e4a) objT9;
            e4a e4aVarB = zsk.B(bzeVar.X, uu5Var3);
            wzi wziVarA3 = zl9.a(uu5Var3);
            e4a e4aVarB2 = zsk.B(((m24) d26.R(r1d.a(m24.class), wziVarA3, null, (szi) uu5Var3.k(zk4Var), v76.I(wziVarA3), uu5Var3)).c, uu5Var3);
            Object objT10 = uu5Var3.T();
            byte b4 = 11;
            if (objT10 == jy1Var12) {
                objT10 = gzf.a(new nl1(e4aVarB, e4aVarB2, b4));
                uu5Var3.t0(objT10);
            }
            lch.b(ech.u, (Set) ((d5g) objT10).getValue(), uu5Var3, 6);
            l6g l6gVar2 = st.b;
            Context context3 = (Context) uu5Var3.k(l6gVar2);
            Boolean boolValueOf = Boolean.valueOf(B(e4aVarB).a);
            boolean zG2 = uu5Var3.g(e4aVarB) | uu5Var3.i(context3) | uu5Var3.i(bzeVar);
            Object objT11 = uu5Var3.T();
            if (zG2 || objT11 == jy1Var12) {
                e4aVar = e4aVarB;
                uu5Var2 = uu5Var3;
                bzeVar2 = bzeVar;
                l6gVar = l6gVar2;
                bool = boolValueOf;
                rydVar = new ryd(context3, bzeVar2, e4aVar, ja3Var, (byte) 3);
                uu5Var2.t0(rydVar);
            } else {
                bzeVar2 = bzeVar;
                l6gVar = l6gVar2;
                rydVar = objT11;
                bool = boolValueOf;
                e4aVar = e4aVarB;
                uu5Var2 = uu5Var3;
            }
            jn4.h((ut5) rydVar, uu5Var2, bool);
            final e4a e4aVarB3 = zsk.B(bzeVar2.B.g, uu5Var2);
            Object objT12 = uu5Var2.T();
            if (objT12 == jy1Var12) {
                objT12 = cg5.f(uu5Var2);
            }
            final cyf cyfVar = (cyf) objT12;
            final Context context4 = (Context) uu5Var2.k(l6gVar);
            final ut5 ut5VarJ0 = h7e.j0(uu5Var2);
            String strD0 = ual.d0(R.string.error_occurred, uu5Var2);
            String strD1 = ual.d0(R.string.retry, uu5Var2);
            yd9 yd9Var = B(e4aVar).c;
            nxe nxeVarB = B(e4aVar);
            Boolean boolValueOf2 = Boolean.valueOf((nxeVarB.b || nxeVarB.d == null) ? false : true);
            boolean zG3 = uu5Var2.g(e4aVar) | uu5Var2.g(strD0) | uu5Var2.g(strD1) | uu5Var2.i(bzeVar2);
            Object objT13 = uu5Var2.T();
            if (zG3 || objT13 == jy1Var12) {
                e4a e4aVar8 = e4aVar;
                str = null;
                jy1Var = jy1Var12;
                haVar = new ha(cyfVar, strD0, strD1, bzeVar, e4aVar8, null, (byte) 21);
                bzeVar2 = bzeVar;
                e4aVar = e4aVar8;
                uu5Var2.t0(haVar);
            } else {
                haVar = objT13;
                jy1Var = jy1Var12;
                str = null;
            }
            jn4.i(yd9Var, boolValueOf2, (ut5) haVar, uu5Var2);
            ns7 ns7Var = (ns7) uu5Var2.k(ua8.a);
            boolean zI3 = uu5Var2.i(bzeVar2) | uu5Var2.i(ns7Var);
            Object objT14 = uu5Var2.T();
            byte b5 = 8;
            if (zI3 || objT14 == jy1Var) {
                objT14 = new hyd(ns7Var, bzeVar2, b5);
                uu5Var2.t0(objT14);
            }
            jn4.c(ns7Var, (gt5) objT14, uu5Var2);
            Object objT15 = uu5Var2.T();
            if (objT15 == jy1Var) {
                objT15 = tl8.B(str);
                uu5Var2.t0(objT15);
            }
            final e4a e4aVar9 = (e4a) objT15;
            Object objT16 = uu5Var2.T();
            if (objT16 == jy1Var) {
                objT16 = tl8.B(str);
                uu5Var2.t0(objT16);
            }
            final e4a e4aVar10 = (e4a) objT16;
            cte cteVar3 = B(e4aVar).d;
            String str9 = cteVar3 != null ? cteVar3.a : str;
            boolean zG4 = uu5Var2.g(e4aVar) | uu5Var2.i(bzeVar2);
            Object objT17 = uu5Var2.T();
            if (zG4 || objT17 == jy1Var) {
                ?? r16 = str;
                objT17 = new t6a((byte) 23, r16, bzeVar2, e4aVar);
                uu5Var2.t0(objT17);
                r12 = r16;
            } else {
                r12 = str;
            }
            jn4.h((ut5) objT17, uu5Var2, str9);
            final e4a e4aVar11 = e4aVar;
            jy1 jy1Var13 = jy1Var;
            final bze bzeVar6 = bzeVar2;
            ?? r28 = r12;
            uu5Var3 = uu5Var;
            ick.d(new ggc[]{qb8.a.a(B(e4aVar).v), m20.c.a(B(e4aVar).j0)}, ul8.N(633864940, new ut5() { // from class: bxe
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    uu5 uu5Var4 = (uu5) obj;
                    int iIntValue2 = ((Integer) obj2).intValue();
                    if (uu5Var4.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                        pr9 pr9Var = pr9.q;
                        sr9 sr9VarW = v76.w(ttf.d(pr9Var, 1.0f), ((pl8) uu5Var4.k(sl8.a)).a.p, qt.e);
                        wa9 wa9VarC = tn1.c(xe8.u, false);
                        int iHashCode = Long.hashCode(uu5Var4.U);
                        scb scbVarM = uu5Var4.m();
                        sr9 sr9VarF0 = v7h.f0(uu5Var4, sr9VarW);
                        u03.d.getClass();
                        uu5Var4.m0();
                        if (uu5Var4.T) {
                            uu5Var4.l(ci7.l0);
                        } else {
                            uu5Var4.w0();
                        }
                        tl8.P(akd.y, uu5Var4, wa9VarC);
                        tl8.P(akd.x, uu5Var4, scbVarM);
                        tl8.P(akd.z, uu5Var4, Integer.valueOf(iHashCode));
                        tl8.K(uu5Var4);
                        tl8.P(akd.w, uu5Var4, sr9VarF0);
                        final e4a e4aVar12 = e4aVar11;
                        final cte cteVar4 = ((nxe) e4aVar12.getValue()).d;
                        Boolean boolValueOf3 = Boolean.valueOf(((nxe) e4aVar12.getValue()).b);
                        tji tjiVarO0 = ayc.o0(300, 0, null, 6);
                        final bze bzeVar7 = bzeVar6;
                        final gt5 gt5Var6 = gt5Var5;
                        final et5 et5Var2 = et5Var;
                        final gt5 gt5Var7 = gt5Var;
                        final gt5 gt5Var8 = gt5Var2;
                        final Context context5 = context4;
                        final vt5 vt5Var3 = vt5Var;
                        final fj3 fj3Var3 = fj3Var2;
                        final gt5 gt5Var9 = gt5Var3;
                        final ut5 ut5Var6 = ut5Var;
                        final xt5 xt5Var2 = xt5Var;
                        final ut5 ut5Var7 = ut5Var2;
                        final ut5 ut5Var8 = ut5Var3;
                        final ut5 ut5Var9 = ut5Var4;
                        final ut5 ut5Var10 = ut5VarJ0;
                        final e4a e4aVar13 = e4aVarB3;
                        final e4a e4aVar14 = e4aVar9;
                        final e4a e4aVar15 = e4aVar10;
                        final e4a e4aVar16 = e4aVar7;
                        v76.d(boolValueOf3, null, tjiVarO0, "showLoading", ul8.N(1373631601, new vt5() { // from class: cxe
                            /* JADX WARN: Code duplicated, block: B:102:0x03b8  */
                            /* JADX WARN: Code duplicated, block: B:108:0x0497  */
                            /* JADX WARN: Code duplicated, block: B:113:0x0574  */
                            /* JADX WARN: Code duplicated, block: B:116:0x05d0  */
                            /* JADX WARN: Code duplicated, block: B:117:0x05e1  */
                            /* JADX WARN: Code duplicated, block: B:122:0x0616  */
                            /* JADX WARN: Code duplicated, block: B:126:0x063f  */
                            /* JADX WARN: Code duplicated, block: B:131:0x065a  */
                            /* JADX WARN: Code duplicated, block: B:135:0x0681  */
                            /* JADX WARN: Code duplicated, block: B:138:0x0692  */
                            /* JADX WARN: Code duplicated, block: B:139:0x06a0  */
                            /* JADX WARN: Code duplicated, block: B:143:0x06bb  */
                            /* JADX WARN: Code duplicated, block: B:148:0x06da  */
                            /* JADX WARN: Code duplicated, block: B:152:0x0713  */
                            /* JADX WARN: Code duplicated, block: B:156:0x0731  */
                            /* JADX WARN: Code duplicated, block: B:159:0x0740  */
                            /* JADX WARN: Code duplicated, block: B:160:0x074c  */
                            /* JADX WARN: Code duplicated, block: B:163:0x0763  */
                            /* JADX WARN: Code duplicated, block: B:168:0x078e  */
                            /* JADX WARN: Code duplicated, block: B:59:0x013e  */
                            /* JADX WARN: Code duplicated, block: B:67:0x0155  */
                            @Override // defpackage.vt5
                            public final Object g(Object obj3, Object obj4, Object obj5) {
                                cte cteVar5;
                                Double d;
                                Double d2;
                                Integer num3;
                                nxe nxeVar;
                                boolean z4;
                                String str10;
                                boolean z5;
                                boolean zI4;
                                Object ks5Var;
                                et5 et5Var3;
                                jy1 jy1Var14;
                                boolean z6;
                                boolean z7;
                                List list;
                                Object objT18;
                                Context context6;
                                gt5 gt5Var10;
                                boolean zG5;
                                List list2;
                                Object t01Var;
                                e4a e4aVar17;
                                vt5 vt5Var4;
                                boolean zG6;
                                Object objT19;
                                boolean zI5;
                                Object objT20;
                                fj3 fj3Var4;
                                boolean zI6;
                                Object objT21;
                                Object objT22;
                                ut5 ut5Var11;
                                boolean zG7;
                                Object objT23;
                                boolean zI7;
                                Object objT24;
                                boolean z8;
                                boolean z9;
                                e4a e4aVar18;
                                xt5 xt5Var3;
                                boolean zG8;
                                Object objT25;
                                ut5 ut5Var12;
                                boolean zG9;
                                Object objT26;
                                ut5 ut5Var13;
                                boolean zG10;
                                Object objT27;
                                et5 et5Var4;
                                ut5 ut5Var14;
                                boolean zG11;
                                Object objT28;
                                s25 s25Var;
                                s25 s25Var2;
                                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                                uu5 uu5Var5 = (uu5) obj4;
                                int iIntValue3 = ((Integer) obj5).intValue();
                                if ((iIntValue3 & 6) == 0) {
                                    iIntValue3 |= uu5Var5.h(zBooleanValue) ? 4 : 2;
                                }
                                if (uu5Var5.Y(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                                    bze bzeVar8 = bzeVar7;
                                    e4a e4aVar19 = e4aVar12;
                                    if (zBooleanValue) {
                                        uu5Var5.i0(1505010664);
                                        sy1.i(0, uu5Var5, ((nxe) e4aVar19.getValue()).b ? bzeVar8.F : null);
                                        uu5Var5.r(false);
                                    } else {
                                        nxe nxeVar2 = (nxe) e4aVar19.getValue();
                                        boolean z10 = nxeVar2.b;
                                        et5 et5Var5 = et5Var2;
                                        jy1 jy1Var15 = a13.a;
                                        if (!z10 && nxeVar2.d != null && (cteVar5 = cteVar4) != null) {
                                            uu5Var5.i0(1505026786);
                                            v2 v2Var = ((nxe) e4aVar19.getValue()).g;
                                            v2 v2Var2 = ((nxe) e4aVar19.getValue()).h;
                                            v2 v2Var3 = ((nxe) e4aVar19.getValue()).i;
                                            boolean z11 = ((nxe) e4aVar19.getValue()).j;
                                            v2 v2Var4 = ((nxe) e4aVar19.getValue()).G;
                                            String str11 = ((nxe) e4aVar19.getValue()).H;
                                            boolean z12 = ((nxe) e4aVar19.getValue()).I;
                                            cte cteVar6 = ((nxe) e4aVar19.getValue()).d;
                                            Double d3 = cteVar6 != null ? cteVar6.h : null;
                                            cte cteVar7 = ((nxe) e4aVar19.getValue()).d;
                                            Integer num4 = cteVar7 != null ? cteVar7.i : null;
                                            kf9 kf9Var = ((nxe) e4aVar19.getValue()).k;
                                            tdb tdbVar = kf9Var != null ? kf9Var.c : null;
                                            kf9 kf9Var2 = ((nxe) e4aVar19.getValue()).x;
                                            Double d4 = d3;
                                            Double dValueOf = kf9Var2 != null ? Double.valueOf(kf9Var2.a) : null;
                                            kf9 kf9Var3 = ((nxe) e4aVar19.getValue()).x;
                                            Integer numValueOf = kf9Var3 != null ? Integer.valueOf(kf9Var3.b) : null;
                                            Double d5 = dValueOf;
                                            kf9 kf9Var4 = ((nxe) e4aVar19.getValue()).x;
                                            tdb tdbVar2 = kf9Var4 != null ? kf9Var4.c : null;
                                            cte cteVar8 = ((nxe) e4aVar19.getValue()).d;
                                            Integer num5 = numValueOf;
                                            if (cteVar8 == null) {
                                                d = null;
                                            } else {
                                                d = cteVar8.F;
                                                if (d == null) {
                                                    s25 s25Var3 = cteVar8.H;
                                                    if (s25Var3 != null) {
                                                        d = s25Var3.a;
                                                    } else {
                                                        d = null;
                                                    }
                                                }
                                            }
                                            cte cteVar9 = ((nxe) e4aVar19.getValue()).d;
                                            Double d6 = d;
                                            if (cteVar9 == null) {
                                                d2 = null;
                                            } else {
                                                if (!cteVar9.q) {
                                                    cteVar9 = null;
                                                }
                                                if (cteVar9 != null) {
                                                    d2 = cteVar9.G;
                                                } else {
                                                    d2 = null;
                                                }
                                            }
                                            cte cteVar10 = ((nxe) e4aVar19.getValue()).d;
                                            Integer num6 = (cteVar10 == null || (s25Var2 = cteVar10.H) == null) ? null : s25Var2.b;
                                            Double d7 = d2;
                                            cte cteVar11 = ((nxe) e4aVar19.getValue()).d;
                                            Integer num7 = (cteVar11 == null || (s25Var = cteVar11.H) == null) ? null : s25Var.c;
                                            boolean z13 = ((nxe) e4aVar19.getValue()).l;
                                            v2 v2Var5 = ((nxe) e4aVar19.getValue()).y;
                                            v2 v2Var6 = ((nxe) e4aVar19.getValue()).z;
                                            String str12 = ((nxe) e4aVar19.getValue()).f;
                                            boolean z14 = ((nxe) e4aVar19.getValue()).A;
                                            v2 v2Var7 = ((nxe) e4aVar19.getValue()).B;
                                            boolean z15 = ((nxe) e4aVar19.getValue()).C;
                                            cnh cnhVar = ((nxe) e4aVar19.getValue()).D;
                                            boolean z16 = ((nxe) e4aVar19.getValue()).c1;
                                            id9 id9Var = ((nxe) e4aVar19.getValue()).d1;
                                            boolean z17 = ((nxe) e4aVar19.getValue()).e1;
                                            v2 v2Var8 = ((nxe) e4aVar19.getValue()).Q0;
                                            boolean z18 = ((nxe) e4aVar19.getValue()).o;
                                            v2 v2Var9 = ((nxe) e4aVar19.getValue()).J;
                                            boolean z19 = ((nxe) e4aVar19.getValue()).K;
                                            nx4 nx4Var4 = ((nxe) e4aVar19.getValue()).L;
                                            boolean z20 = ((nxe) e4aVar19.getValue()).p;
                                            v2 v2Var10 = ((nxe) e4aVar19.getValue()).M;
                                            boolean z21 = ((nxe) e4aVar19.getValue()).N;
                                            tdb tdbVar3 = ((nxe) e4aVar19.getValue()).O;
                                            tdb tdbVar4 = ((nxe) e4aVar19.getValue()).C0;
                                            Integer num8 = ((nxe) e4aVar19.getValue()).D0;
                                            boolean z22 = ((nxe) e4aVar19.getValue()).H0;
                                            nx4 nx4Var5 = ((nxe) e4aVar19.getValue()).P;
                                            String str13 = ((nxe) e4aVar19.getValue()).Y;
                                            boolean z23 = ((nxe) e4aVar19.getValue()).Z;
                                            boolean z24 = ((nxe) e4aVar19.getValue()).a0;
                                            boolean z25 = ((nxe) e4aVar19.getValue()).b0;
                                            boolean z26 = ((nxe) e4aVar19.getValue()).d0;
                                            nk8 nk8Var = ((nxe) e4aVar19.getValue()).f0;
                                            e4a e4aVar20 = e4aVar13;
                                            ze zeVar = ((v82) e4aVar20.getValue()).b;
                                            if (zeVar != null) {
                                                num3 = num6;
                                                ze zeVar2 = ((v82) e4aVar20.getValue()).b(cteVar5.a) != null ? zeVar : null;
                                                boolean z27 = ((nxe) e4aVar19.getValue()).h0;
                                                ze zeVar3 = zeVar2;
                                                Integer num9 = ((nxe) e4aVar19.getValue()).i0;
                                                boolean z28 = ((nxe) e4aVar19.getValue()).l0;
                                                boolean z29 = ((nxe) e4aVar19.getValue()).n0;
                                                boolean z30 = ((nxe) e4aVar19.getValue()).o0;
                                                boolean z31 = ((nxe) e4aVar19.getValue()).p0;
                                                nxe nxeVar3 = (nxe) e4aVar19.getValue();
                                                Float fW0 = a7e.w0(nxeVar3.q0, nxeVar3.r0);
                                                nxe nxeVar4 = (nxe) e4aVar19.getValue();
                                                int iX0 = a7e.x0(nxeVar4.q0, nxeVar4.r0);
                                                boolean z32 = ((nxe) e4aVar19.getValue()).g0;
                                                nxe nxeVar5 = (nxe) e4aVar19.getValue();
                                                boolean z33 = nxeVar5.L0;
                                                boolean z34 = nxeVar5.K0;
                                                boolean z35 = ((z33 || z34) && (nxeVar5.q0 <= 0 || nxeVar5.o0 || z34)) ? false : true;
                                                nxeVar = (nxe) e4aVar19.getValue();
                                                if (nxeVar.L0 || nxeVar.K0) {
                                                    z4 = false;
                                                } else {
                                                    z4 = true;
                                                }
                                                y6j y6jVar = new y6j(z31, fW0, iX0, z32, z35, z4);
                                                String str14 = ((nxe) e4aVar19.getValue()).t0;
                                                boolean z36 = ((nxe) e4aVar19.getValue()).E0;
                                                boolean z37 = ((nxe) e4aVar19.getValue()).v0;
                                                boolean z38 = ((nxe) e4aVar19.getValue()).w0;
                                                boolean z39 = ((nxe) e4aVar19.getValue()).y0;
                                                boolean z40 = ((nxe) e4aVar19.getValue()).z0;
                                                d0e d0eVar = ((nxe) e4aVar19.getValue()).I0;
                                                Integer num10 = ((nxe) e4aVar19.getValue()).J0;
                                                boolean z41 = ((nxe) e4aVar19.getValue()).G0;
                                                boolean z42 = ((nxe) e4aVar19.getValue()).K0;
                                                boolean z43 = ((nxe) e4aVar19.getValue()).M0;
                                                int i4 = ((nxe) e4aVar19.getValue()).u0;
                                                boolean z44 = ((nxe) e4aVar19.getValue()).B0;
                                                String str15 = ((nxe) e4aVar19.getValue()).R0;
                                                boolean z45 = ((nxe) e4aVar19.getValue()).S0;
                                                boolean z46 = ((nxe) e4aVar19.getValue()).T0;
                                                boolean z47 = ((nxe) e4aVar19.getValue()).U0;
                                                str10 = ((nxe) e4aVar19.getValue()).R0;
                                                if (str10 != null || xcg.X0(str10)) {
                                                    z5 = true;
                                                } else {
                                                    z5 = false;
                                                }
                                                boolean z48 = !z5;
                                                int i5 = ((nxe) e4aVar19.getValue()).k1;
                                                boolean z49 = ((nxe) e4aVar19.getValue()).V0;
                                                boolean z50 = ((nxe) e4aVar19.getValue()).X0;
                                                boolean z51 = ((nxe) e4aVar19.getValue()).b1;
                                                boolean z52 = ((nxe) e4aVar19.getValue()).a1;
                                                boolean z53 = ((nxe) e4aVar19.getValue()).f1;
                                                boolean z54 = ((nxe) e4aVar19.getValue()).g1;
                                                boolean z55 = ((nxe) e4aVar19.getValue()).h1;
                                                boolean z56 = ((nxe) e4aVar19.getValue()).i1;
                                                boolean z57 = ((nxe) e4aVar19.getValue()).j1;
                                                boolean z58 = ((nxe) e4aVar19.getValue()).l1;
                                                boolean z59 = ((nxe) e4aVar19.getValue()).Y0;
                                                boolean z60 = ((nxe) e4aVar19.getValue()).n1;
                                                boolean z61 = ((nxe) e4aVar19.getValue()).o1;
                                                boolean z62 = ((nxe) e4aVar19.getValue()).p1;
                                                boolean z63 = ((nxe) e4aVar19.getValue()).q1;
                                                zI4 = uu5Var5.i(bzeVar8);
                                                Object objT29 = uu5Var5.T();
                                                if (!zI4 || objT29 == jy1Var15) {
                                                    et5Var3 = et5Var5;
                                                    jy1Var14 = jy1Var15;
                                                    ks5Var = new ks5(4, bzeVar8, bze.class, "resolvePlexSlug", "resolvePlexSlug(Ljava/lang/String;Ljava/lang/Integer;Lcom/cinopsys/movieshows/data/repository/PlexMediaType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 6);
                                                    uu5Var5.t0(ks5Var);
                                                } else {
                                                    et5Var3 = et5Var5;
                                                    ks5Var = objT29;
                                                    jy1Var14 = jy1Var15;
                                                }
                                                wt5 wt5Var4 = (wt5) ((fu5) ks5Var);
                                                z6 = ((nxe) e4aVar19.getValue()).W0;
                                                z7 = ((nxe) e4aVar19.getValue()).Z0;
                                                list = ((nxe) e4aVar19.getValue()).r1;
                                                ai9 ai9Var = (ai9) ((nxe) e4aVar19.getValue()).s1.getValue();
                                                wv0 wv0Var = ((nxe) e4aVar19.getValue()).e;
                                                objT18 = uu5Var5.T();
                                                if (objT18 == jy1Var14) {
                                                    objT18 = new axe(e4aVar14, (byte) 1);
                                                    uu5Var5.t0(objT18);
                                                }
                                                gt5 gt5Var11 = (gt5) objT18;
                                                context6 = context5;
                                                boolean zI8 = uu5Var5.i(context6) | uu5Var5.g(e4aVar19) | uu5Var5.i(cteVar5);
                                                gt5Var10 = gt5Var8;
                                                zG5 = zI8 | uu5Var5.g(gt5Var10);
                                                Object objT30 = uu5Var5.T();
                                                if (!zG5 || objT30 == jy1Var14) {
                                                    list2 = list;
                                                    t01Var = new t01((Object) context6, (Object) e4aVar19, (Object) cteVar5, (Object) gt5Var10, (byte) 19);
                                                    e4aVar17 = e4aVar19;
                                                    uu5Var5.t0(t01Var);
                                                } else {
                                                    t01Var = objT30;
                                                    list2 = list;
                                                    e4aVar17 = e4aVar19;
                                                }
                                                et5 et5Var6 = (et5) t01Var;
                                                vt5Var4 = vt5Var3;
                                                zG6 = uu5Var5.g(vt5Var4) | uu5Var5.i(r16);
                                                List list3 = list2;
                                                objT19 = uu5Var5.T();
                                                if (zG6 || objT19 == jy1Var14) {
                                                    objT19 = new hyd(vt5Var4, r16, (byte) 10);
                                                    uu5Var5.t0(objT19);
                                                }
                                                gt5 gt5Var12 = (gt5) objT19;
                                                zI5 = uu5Var5.i(r16);
                                                objT20 = uu5Var5.T();
                                                if (zI5 || objT20 == jy1Var14) {
                                                    objT20 = new hyd(r16, e4aVar15, (byte) 11);
                                                    uu5Var5.t0(objT20);
                                                }
                                                gt5 gt5Var13 = (gt5) objT20;
                                                fj3Var4 = fj3Var3;
                                                zI6 = uu5Var5.i(fj3Var4) | uu5Var5.i(r16);
                                                objT21 = uu5Var5.T();
                                                if (zI6 || objT21 == jy1Var14) {
                                                    objT21 = new ghe(fj3Var4, r16, (byte) 7);
                                                    uu5Var5.t0(objT21);
                                                }
                                                et5 et5Var7 = (et5) objT21;
                                                objT22 = uu5Var5.T();
                                                if (objT22 == jy1Var14) {
                                                    objT22 = new axe(e4aVar16, (byte) 2);
                                                    uu5Var5.t0(objT22);
                                                }
                                                gt5 gt5Var14 = (gt5) objT22;
                                                boolean zG12 = uu5Var5.g(e4aVar17);
                                                ut5Var11 = ut5Var6;
                                                zG7 = zG12 | uu5Var5.g(ut5Var11);
                                                objT23 = uu5Var5.T();
                                                if (zG7 || objT23 == jy1Var14) {
                                                    objT23 = new fn4(e4aVar17, ut5Var11, (byte) 3);
                                                    uu5Var5.t0(objT23);
                                                }
                                                et5 et5Var8 = (et5) objT23;
                                                zI7 = uu5Var5.i(bzeVar8);
                                                objT24 = uu5Var5.T();
                                                if (!zI7 || objT24 == jy1Var14) {
                                                    z8 = z6;
                                                    z9 = z7;
                                                    e4aVar18 = e4aVar17;
                                                    kne kneVar = new kne(1, bzeVar8, bze.class, "onAction", "onAction(Lcom/cinopsys/movieshows/ui/screens/detail/show/ShowDetailAction;)V", 0, (byte) 6);
                                                    uu5Var5.t0(kneVar);
                                                    objT24 = kneVar;
                                                } else {
                                                    z8 = z6;
                                                    z9 = z7;
                                                    e4aVar18 = e4aVar17;
                                                }
                                                gt5 gt5Var15 = (gt5) ((fu5) objT24);
                                                boolean zG13 = uu5Var5.g(e4aVar18);
                                                xt5Var3 = xt5Var2;
                                                zG8 = zG13 | uu5Var5.g(xt5Var3);
                                                objT25 = uu5Var5.T();
                                                if (zG8 || objT25 == jy1Var14) {
                                                    objT25 = new hy9(xt5Var3, e4aVar18, (byte) 1);
                                                    uu5Var5.t0(objT25);
                                                }
                                                vt5 vt5Var5 = (vt5) objT25;
                                                boolean zG14 = uu5Var5.g(e4aVar18);
                                                ut5Var12 = ut5Var7;
                                                zG9 = zG14 | uu5Var5.g(ut5Var12);
                                                objT26 = uu5Var5.T();
                                                if (zG9 || objT26 == jy1Var14) {
                                                    objT26 = new fn4(ut5Var12, e4aVar18, (byte) 4);
                                                    uu5Var5.t0(objT26);
                                                }
                                                et5 et5Var9 = (et5) objT26;
                                                ut5Var13 = ut5Var8;
                                                if (ut5Var13 == null) {
                                                    uu5Var5.i0(-578632248);
                                                    uu5Var5.r(false);
                                                    et5Var4 = null;
                                                } else {
                                                    uu5Var5.i0(-578632247);
                                                    zG10 = uu5Var5.g(ut5Var13) | uu5Var5.i(r16);
                                                    objT27 = uu5Var5.T();
                                                    if (zG10 || objT27 == jy1Var14) {
                                                        objT27 = new ghe(ut5Var13, r16, (byte) 8);
                                                        uu5Var5.t0(objT27);
                                                    }
                                                    et5Var4 = (et5) objT27;
                                                    uu5Var5.r(false);
                                                }
                                                ut5Var14 = ut5Var10;
                                                zG11 = uu5Var5.g(ut5Var14) | uu5Var5.g(e4aVar18) | uu5Var5.i(r16);
                                                objT28 = uu5Var5.T();
                                                if (zG11 || objT28 == jy1Var14) {
                                                    objT28 = new hed(ut5Var14, r16, e4aVar18, (byte) 16);
                                                    uu5Var5.t0(objT28);
                                                }
                                                c6e.u(cteVar5, v2Var, v2Var2, v2Var3, z11, v2Var4, str11, z12, d4, num4, tdbVar, d5, num5, tdbVar2, d6, d7, num3, num7, z13, v2Var5, v2Var6, str12, z14, v2Var7, z15, cnhVar, z16, id9Var, z17, v2Var8, z18, v2Var9, z19, nx4Var4, z20, v2Var10, z21, tdbVar3, tdbVar4, num8, z22, nx4Var5, str13, z23, z24, z25, z26, nk8Var, zeVar3, gt5Var6, z27, num9, z28, z29, z30, y6jVar, str14, z36, z37, z38, z39, z40, d0eVar, num10, z41, z42, z43, i4, z44, str15, z45, z46, z47, z48, i5, z49, z50, z51, z52, z53, z54, z55, z56, z57, z58, z59, z60, z61, z62, z63, wt5Var4, z8, z9, list3, ai9Var, wv0Var, et5Var3, gt5Var7, gt5Var11, et5Var6, gt5Var12, gt5Var13, et5Var7, gt5Var9, gt5Var14, et5Var8, gt5Var15, vt5Var5, et5Var9, et5Var4, ut5Var9, (ut5) objT28, uu5Var5, 0);
                                                uu5Var5.r(false);
                                            } else {
                                                num3 = num6;
                                            }
                                            boolean z210 = ((nxe) e4aVar19.getValue()).h0;
                                            ze zeVar4 = zeVar2;
                                            Integer num11 = ((nxe) e4aVar19.getValue()).i0;
                                            boolean z211 = ((nxe) e4aVar19.getValue()).l0;
                                            boolean z212 = ((nxe) e4aVar19.getValue()).n0;
                                            boolean z310 = ((nxe) e4aVar19.getValue()).o0;
                                            boolean z311 = ((nxe) e4aVar19.getValue()).p0;
                                            nxe nxeVar6 = (nxe) e4aVar19.getValue();
                                            Float fW1 = a7e.w0(nxeVar6.q0, nxeVar6.r0);
                                            nxe nxeVar7 = (nxe) e4aVar19.getValue();
                                            int iX1 = a7e.x0(nxeVar7.q0, nxeVar7.r0);
                                            boolean z312 = ((nxe) e4aVar19.getValue()).g0;
                                            nxe nxeVar8 = (nxe) e4aVar19.getValue();
                                            boolean z313 = nxeVar8.L0;
                                            boolean z314 = nxeVar8.K0;
                                            if (z313) {
                                            }
                                            nxeVar = (nxe) e4aVar19.getValue();
                                            if (nxeVar.L0) {
                                                z4 = false;
                                            } else {
                                                z4 = false;
                                            }
                                            y6j y6jVar2 = new y6j(z311, fW1, iX1, z312, z35, z4);
                                            String str16 = ((nxe) e4aVar19.getValue()).t0;
                                            boolean z315 = ((nxe) e4aVar19.getValue()).E0;
                                            boolean z316 = ((nxe) e4aVar19.getValue()).v0;
                                            boolean z317 = ((nxe) e4aVar19.getValue()).w0;
                                            boolean z318 = ((nxe) e4aVar19.getValue()).y0;
                                            boolean z410 = ((nxe) e4aVar19.getValue()).z0;
                                            d0e d0eVar2 = ((nxe) e4aVar19.getValue()).I0;
                                            Integer num12 = ((nxe) e4aVar19.getValue()).J0;
                                            boolean z411 = ((nxe) e4aVar19.getValue()).G0;
                                            boolean z412 = ((nxe) e4aVar19.getValue()).K0;
                                            boolean z413 = ((nxe) e4aVar19.getValue()).M0;
                                            int i6 = ((nxe) e4aVar19.getValue()).u0;
                                            boolean z414 = ((nxe) e4aVar19.getValue()).B0;
                                            String str17 = ((nxe) e4aVar19.getValue()).R0;
                                            boolean z415 = ((nxe) e4aVar19.getValue()).S0;
                                            boolean z416 = ((nxe) e4aVar19.getValue()).T0;
                                            boolean z417 = ((nxe) e4aVar19.getValue()).U0;
                                            str10 = ((nxe) e4aVar19.getValue()).R0;
                                            if (str10 != null) {
                                                z5 = true;
                                            } else {
                                                z5 = true;
                                            }
                                            boolean z418 = !z5;
                                            int i7 = ((nxe) e4aVar19.getValue()).k1;
                                            boolean z419 = ((nxe) e4aVar19.getValue()).V0;
                                            boolean z510 = ((nxe) e4aVar19.getValue()).X0;
                                            boolean z511 = ((nxe) e4aVar19.getValue()).b1;
                                            boolean z512 = ((nxe) e4aVar19.getValue()).a1;
                                            boolean z513 = ((nxe) e4aVar19.getValue()).f1;
                                            boolean z514 = ((nxe) e4aVar19.getValue()).g1;
                                            boolean z515 = ((nxe) e4aVar19.getValue()).h1;
                                            boolean z516 = ((nxe) e4aVar19.getValue()).i1;
                                            boolean z517 = ((nxe) e4aVar19.getValue()).j1;
                                            boolean z518 = ((nxe) e4aVar19.getValue()).l1;
                                            boolean z519 = ((nxe) e4aVar19.getValue()).Y0;
                                            boolean z64 = ((nxe) e4aVar19.getValue()).n1;
                                            boolean z65 = ((nxe) e4aVar19.getValue()).o1;
                                            boolean z66 = ((nxe) e4aVar19.getValue()).p1;
                                            boolean z67 = ((nxe) e4aVar19.getValue()).q1;
                                            zI4 = uu5Var5.i(bzeVar8);
                                            Object objT210 = uu5Var5.T();
                                            if (zI4) {
                                                et5Var3 = et5Var5;
                                                jy1Var14 = jy1Var15;
                                                ks5Var = new ks5(4, bzeVar8, bze.class, "resolvePlexSlug", "resolvePlexSlug(Ljava/lang/String;Ljava/lang/Integer;Lcom/cinopsys/movieshows/data/repository/PlexMediaType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 6);
                                                uu5Var5.t0(ks5Var);
                                            } else {
                                                et5Var3 = et5Var5;
                                                jy1Var14 = jy1Var15;
                                                ks5Var = new ks5(4, bzeVar8, bze.class, "resolvePlexSlug", "resolvePlexSlug(Ljava/lang/String;Ljava/lang/Integer;Lcom/cinopsys/movieshows/data/repository/PlexMediaType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 6);
                                                uu5Var5.t0(ks5Var);
                                            }
                                            wt5 wt5Var5 = (wt5) ((fu5) ks5Var);
                                            z6 = ((nxe) e4aVar19.getValue()).W0;
                                            z7 = ((nxe) e4aVar19.getValue()).Z0;
                                            list = ((nxe) e4aVar19.getValue()).r1;
                                            ai9 ai9Var2 = (ai9) ((nxe) e4aVar19.getValue()).s1.getValue();
                                            wv0 wv0Var2 = ((nxe) e4aVar19.getValue()).e;
                                            objT18 = uu5Var5.T();
                                            if (objT18 == jy1Var14) {
                                                objT18 = new axe(e4aVar14, (byte) 1);
                                                uu5Var5.t0(objT18);
                                            }
                                            gt5 gt5Var16 = (gt5) objT18;
                                            context6 = context5;
                                            boolean zI9 = uu5Var5.i(context6) | uu5Var5.g(e4aVar19) | uu5Var5.i(cteVar5);
                                            gt5Var10 = gt5Var8;
                                            zG5 = zI9 | uu5Var5.g(gt5Var10);
                                            Object objT31 = uu5Var5.T();
                                            if (zG5) {
                                                list2 = list;
                                                t01Var = new t01((Object) context6, (Object) e4aVar19, (Object) cteVar5, (Object) gt5Var10, (byte) 19);
                                                e4aVar17 = e4aVar19;
                                                uu5Var5.t0(t01Var);
                                            } else {
                                                list2 = list;
                                                t01Var = new t01((Object) context6, (Object) e4aVar19, (Object) cteVar5, (Object) gt5Var10, (byte) 19);
                                                e4aVar17 = e4aVar19;
                                                uu5Var5.t0(t01Var);
                                            }
                                            et5 et5Var10 = (et5) t01Var;
                                            vt5Var4 = vt5Var3;
                                            zG6 = uu5Var5.g(vt5Var4) | uu5Var5.i(r16);
                                            List list4 = list2;
                                            objT19 = uu5Var5.T();
                                            if (zG6) {
                                                objT19 = new hyd(vt5Var4, r16, (byte) 10);
                                                uu5Var5.t0(objT19);
                                            } else {
                                                objT19 = new hyd(vt5Var4, r16, (byte) 10);
                                                uu5Var5.t0(objT19);
                                            }
                                            gt5 gt5Var17 = (gt5) objT19;
                                            zI5 = uu5Var5.i(r16);
                                            objT20 = uu5Var5.T();
                                            if (zI5) {
                                                objT20 = new hyd(r16, e4aVar15, (byte) 11);
                                                uu5Var5.t0(objT20);
                                            } else {
                                                objT20 = new hyd(r16, e4aVar15, (byte) 11);
                                                uu5Var5.t0(objT20);
                                            }
                                            gt5 gt5Var18 = (gt5) objT20;
                                            fj3Var4 = fj3Var3;
                                            zI6 = uu5Var5.i(fj3Var4) | uu5Var5.i(r16);
                                            objT21 = uu5Var5.T();
                                            if (zI6) {
                                                objT21 = new ghe(fj3Var4, r16, (byte) 7);
                                                uu5Var5.t0(objT21);
                                            } else {
                                                objT21 = new ghe(fj3Var4, r16, (byte) 7);
                                                uu5Var5.t0(objT21);
                                            }
                                            et5 et5Var11 = (et5) objT21;
                                            objT22 = uu5Var5.T();
                                            if (objT22 == jy1Var14) {
                                                objT22 = new axe(e4aVar16, (byte) 2);
                                                uu5Var5.t0(objT22);
                                            }
                                            gt5 gt5Var19 = (gt5) objT22;
                                            boolean zG15 = uu5Var5.g(e4aVar17);
                                            ut5Var11 = ut5Var6;
                                            zG7 = zG15 | uu5Var5.g(ut5Var11);
                                            objT23 = uu5Var5.T();
                                            if (zG7) {
                                                objT23 = new fn4(e4aVar17, ut5Var11, (byte) 3);
                                                uu5Var5.t0(objT23);
                                            } else {
                                                objT23 = new fn4(e4aVar17, ut5Var11, (byte) 3);
                                                uu5Var5.t0(objT23);
                                            }
                                            et5 et5Var12 = (et5) objT23;
                                            zI7 = uu5Var5.i(bzeVar8);
                                            objT24 = uu5Var5.T();
                                            if (zI7) {
                                                z8 = z6;
                                                z9 = z7;
                                                e4aVar18 = e4aVar17;
                                                kne kneVar2 = new kne(1, bzeVar8, bze.class, "onAction", "onAction(Lcom/cinopsys/movieshows/ui/screens/detail/show/ShowDetailAction;)V", 0, (byte) 6);
                                                uu5Var5.t0(kneVar2);
                                                objT24 = kneVar2;
                                            } else {
                                                z8 = z6;
                                                z9 = z7;
                                                e4aVar18 = e4aVar17;
                                                kne kneVar3 = new kne(1, bzeVar8, bze.class, "onAction", "onAction(Lcom/cinopsys/movieshows/ui/screens/detail/show/ShowDetailAction;)V", 0, (byte) 6);
                                                uu5Var5.t0(kneVar3);
                                                objT24 = kneVar3;
                                            }
                                            gt5 gt5Var110 = (gt5) ((fu5) objT24);
                                            boolean zG16 = uu5Var5.g(e4aVar18);
                                            xt5Var3 = xt5Var2;
                                            zG8 = zG16 | uu5Var5.g(xt5Var3);
                                            objT25 = uu5Var5.T();
                                            if (zG8) {
                                                objT25 = new hy9(xt5Var3, e4aVar18, (byte) 1);
                                                uu5Var5.t0(objT25);
                                            } else {
                                                objT25 = new hy9(xt5Var3, e4aVar18, (byte) 1);
                                                uu5Var5.t0(objT25);
                                            }
                                            vt5 vt5Var6 = (vt5) objT25;
                                            boolean zG17 = uu5Var5.g(e4aVar18);
                                            ut5Var12 = ut5Var7;
                                            zG9 = zG17 | uu5Var5.g(ut5Var12);
                                            objT26 = uu5Var5.T();
                                            if (zG9) {
                                                objT26 = new fn4(ut5Var12, e4aVar18, (byte) 4);
                                                uu5Var5.t0(objT26);
                                            } else {
                                                objT26 = new fn4(ut5Var12, e4aVar18, (byte) 4);
                                                uu5Var5.t0(objT26);
                                            }
                                            et5 et5Var13 = (et5) objT26;
                                            ut5Var13 = ut5Var8;
                                            if (ut5Var13 == null) {
                                                uu5Var5.i0(-578632248);
                                                uu5Var5.r(false);
                                                et5Var4 = null;
                                            } else {
                                                uu5Var5.i0(-578632247);
                                                zG10 = uu5Var5.g(ut5Var13) | uu5Var5.i(r16);
                                                objT27 = uu5Var5.T();
                                                if (zG10) {
                                                    objT27 = new ghe(ut5Var13, r16, (byte) 8);
                                                    uu5Var5.t0(objT27);
                                                } else {
                                                    objT27 = new ghe(ut5Var13, r16, (byte) 8);
                                                    uu5Var5.t0(objT27);
                                                }
                                                et5Var4 = (et5) objT27;
                                                uu5Var5.r(false);
                                            }
                                            ut5Var14 = ut5Var10;
                                            zG11 = uu5Var5.g(ut5Var14) | uu5Var5.g(e4aVar18) | uu5Var5.i(r16);
                                            objT28 = uu5Var5.T();
                                            if (zG11) {
                                                objT28 = new hed(ut5Var14, r16, e4aVar18, (byte) 16);
                                                uu5Var5.t0(objT28);
                                            } else {
                                                objT28 = new hed(ut5Var14, r16, e4aVar18, (byte) 16);
                                                uu5Var5.t0(objT28);
                                            }
                                            c6e.u(cteVar5, v2Var, v2Var2, v2Var3, z11, v2Var4, str11, z12, d4, num4, tdbVar, d5, num5, tdbVar2, d6, d7, num3, num7, z13, v2Var5, v2Var6, str12, z14, v2Var7, z15, cnhVar, z16, id9Var, z17, v2Var8, z18, v2Var9, z19, nx4Var4, z20, v2Var10, z21, tdbVar3, tdbVar4, num8, z22, nx4Var5, str13, z23, z24, z25, z26, nk8Var, zeVar4, gt5Var6, z210, num11, z211, z212, z310, y6jVar2, str16, z315, z316, z317, z318, z410, d0eVar2, num12, z411, z412, z413, i6, z414, str17, z415, z416, z417, z418, i7, z419, z510, z511, z512, z513, z514, z515, z516, z517, z518, z519, z64, z65, z66, z67, wt5Var5, z8, z9, list4, ai9Var2, wv0Var2, et5Var3, gt5Var7, gt5Var16, et5Var10, gt5Var17, gt5Var18, et5Var11, gt5Var9, gt5Var19, et5Var12, gt5Var110, vt5Var6, et5Var13, et5Var4, ut5Var9, (ut5) objT28, uu5Var5, 0);
                                            uu5Var5.r(false);
                                        } else if (((nxe) e4aVar19.getValue()).c != null) {
                                            uu5Var5.i0(1505390922);
                                            yd9 yd9Var2 = ((nxe) e4aVar19.getValue()).c;
                                            boolean zI10 = uu5Var5.i(bzeVar8);
                                            Object objT32 = uu5Var5.T();
                                            if (zI10 || objT32 == jy1Var15) {
                                                objT32 = new pwe(bzeVar8, (byte) 9);
                                                uu5Var5.t0(objT32);
                                            }
                                            dr4.c(yd9Var2, (et5) objT32, null, et5Var5, true, null, null, uu5Var5, 196608, 212);
                                            uu5Var5.r(false);
                                        } else {
                                            uu5Var5.i0(-577268495);
                                            uu5Var5.r(false);
                                        }
                                    }
                                } else {
                                    uu5Var5.b0();
                                }
                                return woi.a;
                            }
                        }, uu5Var4), uu5Var4, 27648, 2);
                        ick.b(cyfVar, leg.J0(yn1.a.a(pr9Var, xe8.B), 0.0f, 0.0f, 0.0f, 16.0f, 7), uu5Var4, 6, 0);
                        uu5Var4.r(true);
                    } else {
                        uu5Var4.b0();
                    }
                    return woi.a;
                }
            }, uu5Var3), uu5Var3, 48);
            nx4 nx4Var4 = B(e4aVar11).P;
            cte cteVar4 = B(e4aVar11).d;
            yd9 yd9Var2 = C(e4aVarB3).m;
            if (yd9Var2 == null) {
                uu5Var3.i0(-107782333);
                uu5Var3.v();
                r13 = r28;
            } else {
                uu5Var3.i0(-557666178);
                String strT = ck7.T(yd9Var2, uu5Var3);
                uu5Var3.v();
                r13 = strT;
            }
            if (!C(e4aVarB3).d || nx4Var4 == null || cteVar4 == null) {
                bzeVar3 = bzeVar6;
                jy1Var2 = jy1Var13;
                uu5Var3.i0(-106851402);
                uu5Var3.v();
            } else {
                uu5Var3.i0(-107650954);
                String strM = cg5.m(cteVar4.b, " - ", lt4.x(nx4Var4.e, nx4Var4.a));
                String str10 = cteVar4.e;
                Integer num3 = nx4Var4.g;
                if (num3 == null) {
                    num3 = cteVar4.j;
                }
                String str11 = C(e4aVarB3).h;
                boolean zI4 = uu5Var3.i(bzeVar6);
                Object objT18 = uu5Var3.T();
                if (zI4) {
                    jy1Var11 = jy1Var13;
                } else {
                    jy1Var11 = jy1Var13;
                    if (objT18 != jy1Var11) {
                    }
                    gt5 gt5Var6 = (gt5) objT18;
                    boolean z4 = C(e4aVarB3).g;
                    zI = uu5Var3.i(bzeVar6);
                    objT7 = uu5Var3.T();
                    if (zI || objT7 == jy1Var11) {
                        objT7 = new pwe(bzeVar6, (byte) 10);
                        uu5Var3.t0(objT7);
                    }
                    et5 et5Var2 = (et5) objT7;
                    zI2 = uu5Var3.i(bzeVar6);
                    objT8 = uu5Var3.T();
                    if (zI2 || objT8 == jy1Var11) {
                        objT8 = new pwe(bzeVar6, (byte) 11);
                        uu5Var3.t0(objT8);
                    }
                    bzeVar3 = bzeVar;
                    jy1Var2 = jy1Var11;
                    jz1.b(strM, str10, null, num3, str11, gt5Var6, z4, et5Var2, (et5) objT8, wh9.u, h7e.W(cteVar4), cteVar4.a, r13, uu5Var, 805306752);
                    uu5Var3 = uu5Var;
                    uu5Var3.v();
                }
                objT18 = new qwe(bzeVar6, (byte) 1);
                uu5Var3.t0(objT18);
                gt5 gt5Var7 = (gt5) objT18;
                boolean z5 = C(e4aVarB3).g;
                zI = uu5Var3.i(bzeVar6);
                objT7 = uu5Var3.T();
                if (zI) {
                    objT7 = new pwe(bzeVar6, (byte) 10);
                    uu5Var3.t0(objT7);
                } else {
                    objT7 = new pwe(bzeVar6, (byte) 10);
                    uu5Var3.t0(objT7);
                }
                et5 et5Var3 = (et5) objT7;
                zI2 = uu5Var3.i(bzeVar6);
                objT8 = uu5Var3.T();
                if (zI2) {
                    objT8 = new pwe(bzeVar6, (byte) 11);
                    uu5Var3.t0(objT8);
                } else {
                    objT8 = new pwe(bzeVar6, (byte) 11);
                    uu5Var3.t0(objT8);
                }
                bzeVar3 = bzeVar;
                jy1Var2 = jy1Var11;
                jz1.b(strM, str10, null, num3, str11, gt5Var7, z5, et5Var3, (et5) objT8, wh9.u, h7e.W(cteVar4), cteVar4.a, r13, uu5Var, 805306752);
                uu5Var3 = uu5Var;
                uu5Var3.v();
            }
            String str12 = C(e4aVarB3).j;
            if (!C(e4aVarB3).e || str12 == null) {
                jy1Var3 = jy1Var2;
                uu5Var3.i0(-106274058);
                uu5Var3.v();
            } else {
                uu5Var3.i0(-106699781);
                String str13 = C(e4aVarB3).k;
                if (str13 == null) {
                    str13 = "";
                }
                boolean z6 = C(e4aVarB3).g;
                boolean zI5 = uu5Var3.i(bzeVar3);
                Object objT19 = uu5Var3.T();
                jy1Var3 = jy1Var2;
                if (zI5 || objT19 == jy1Var3) {
                    objT19 = new pwe(bzeVar3, (byte) 12);
                    uu5Var3.t0(objT19);
                }
                et5 et5Var4 = (et5) objT19;
                boolean zI6 = uu5Var3.i(bzeVar3);
                Object objT20 = uu5Var3.T();
                if (zI6 || objT20 == jy1Var3) {
                    objT20 = new pwe(bzeVar3, (byte) 13);
                    uu5Var3.t0(objT20);
                }
                ry1.c(str12, str13, z6, et5Var4, (et5) objT20, r13, uu5Var3, 0);
                uu5Var3.v();
            }
            if (!C(e4aVarB3).f || cteVar4 == null) {
                nx4Var = nx4Var4;
                uu5Var3.i0(-105392170);
                uu5Var3.v();
            } else {
                String str14 = cteVar4.b;
                uu5Var3.i0(-106078324);
                nx4Var = nx4Var4;
                if (nx4Var != null) {
                    String strX = lt4.x(nx4Var.e, nx4Var.a);
                    String str15 = nx4Var.b;
                    str14 = str14 + " - " + strX + (str15 != null ? ": ".concat(str15) : "");
                } else {
                    ze zeVar = C(e4aVarB3).a;
                    if (zeVar != null) {
                        d92 d92VarB = C(e4aVarB3).b(cteVar4.a);
                        ?? r1 = zeVar;
                        if (d92VarB == null) {
                            r1 = r28;
                        }
                        if (r1 != 0) {
                            str14 = r1.d;
                        }
                    }
                }
                boolean zI7 = uu5Var3.i(bzeVar3);
                Object objT21 = uu5Var3.T();
                if (zI7 || objT21 == jy1Var3) {
                    objT21 = new pwe(bzeVar3, (byte) 14);
                    uu5Var3.t0(objT21);
                }
                et5 et5Var5 = (et5) objT21;
                boolean zI8 = uu5Var3.i(bzeVar3);
                Object objT22 = uu5Var3.T();
                if (zI8 || objT22 == jy1Var3) {
                    objT22 = new pwe(bzeVar3, (byte) 15);
                    uu5Var3.t0(objT22);
                }
                k2g.l(str14, et5Var5, (et5) objT22, r13, C(e4aVarB3).g, uu5Var3, 0, 0);
                uu5Var3.v();
            }
            cte cteVar5 = B(r8).d;
            if (cteVar5 != null) {
                r0 = cteVar5;
                if (!B(e4aVar11).m0) {
                    r0 = r28;
                }
            } else {
                r0 = r28;
            }
            if (r0 == 0) {
                uu5Var3.i0(-105241077);
                uu5Var3.v();
                nx4Var2 = nx4Var;
            } else {
                uu5Var3.i0(-105241076);
                String strE0 = ual.e0(R.string.rate_item, new Object[]{r0.b}, uu5Var3);
                Integer num4 = B(r8).i0;
                Double d = B(r8).j0;
                ?? ValueOf2 = d;
                if (d == null) {
                    ValueOf2 = num4 != null ? Double.valueOf(num4.intValue()) : r28;
                }
                boolean zI9 = uu5Var3.i(bzeVar3);
                Object objT23 = uu5Var3.T();
                if (zI9 || objT23 == jy1Var3) {
                    b = 0;
                    objT23 = new pwe(bzeVar3, b);
                    uu5Var3.t0(objT23);
                } else {
                    b = 0;
                }
                et5 et5Var6 = (et5) objT23;
                boolean zI10 = uu5Var3.i(bzeVar3);
                Object objT24 = uu5Var3.T();
                if (zI10 || objT24 == jy1Var3) {
                    objT24 = new qwe(bzeVar3, b);
                    uu5Var3.t0(objT24);
                }
                gt5 gt5Var8 = (gt5) objT24;
                if (B(r8).i0 != null) {
                    uu5Var3.i0(-2022690814);
                    boolean zI11 = uu5Var3.i(bzeVar3);
                    Object objT25 = uu5Var3.T();
                    if (zI11 || objT25 == jy1Var3) {
                        objT25 = new pwe(bzeVar3, (byte) 1);
                        uu5Var3.t0(objT25);
                    }
                    uu5Var3.v();
                    r19 = (et5) objT25;
                } else {
                    uu5Var3.i0(-2022602061);
                    uu5Var3.v();
                    r19 = r28;
                }
                nx4Var2 = nx4Var;
                ktc.c(strE0, null, ValueOf2, et5Var6, gt5Var8, r19, 0L, 0L, uu5Var3, 0, 194);
                uu5Var3.v();
            }
            if (!B(r8).Q || nx4Var2 == null || cteVar4 == null) {
                cteVar = cteVar4;
                jy1Var4 = jy1Var3;
                e4aVar2 = r8;
                context = r2;
                uu5Var3.i0(-100764490);
                uu5Var3.v();
            } else {
                uu5Var3.i0(-104367465);
                Double d2 = B(r8).S;
                boolean z7 = B(r8).T;
                String str16 = B(r8).U;
                int i4 = B(r8).V;
                boolean z8 = B(r8).j1;
                if (wt5Var2 == null) {
                    uu5Var3.i0(-103141044);
                    uu5Var3.v();
                    nx4Var3 = nx4Var2;
                    cteVar2 = cteVar4;
                    bzeVar4 = bzeVar3;
                    jy1Var10 = jy1Var3;
                    r110 = r28;
                } else {
                    uu5Var3.i0(-103141043);
                    boolean zI12 = uu5Var3.i(bzeVar3) | uu5Var3.g(wt5Var2) | uu5Var3.i(nx4Var2) | uu5Var3.i(cteVar4);
                    Object objT26 = uu5Var3.T();
                    if (zI12) {
                        jy1Var9 = jy1Var3;
                    } else {
                        jy1Var9 = jy1Var3;
                        if (objT26 != jy1Var9) {
                            nx4Var3 = nx4Var2;
                            cteVar2 = cteVar4;
                            jy1Var10 = jy1Var9;
                            bzeVar4 = bzeVar3;
                        }
                        uu5Var3.v();
                        r110 = (et5) objT26;
                    }
                    nx4Var3 = nx4Var2;
                    cteVar2 = cteVar4;
                    jy1Var10 = jy1Var9;
                    bzeVar4 = bzeVar3;
                    t01 t01Var = new t01((Object) bzeVar4, (Object) wt5Var2, (Object) nx4Var3, (Object) cteVar2, (byte) 17);
                    uu5Var3.t0(t01Var);
                    objT26 = t01Var;
                    uu5Var3.v();
                    r110 = (et5) objT26;
                }
                String str17 = B(r8).Y;
                boolean z9 = !(str17 == null || xcg.X0(str17));
                if (B(r8).l1) {
                    uu5Var3.i0(-102448007);
                    boolean zI13 = uu5Var3.i(bzeVar4);
                    Object objT27 = uu5Var3.T();
                    if (zI13 || objT27 == jy1Var10) {
                        objT27 = new pwe(bzeVar4, (byte) 2);
                        uu5Var3.t0(objT27);
                    }
                    uu5Var3.v();
                    r14 = (et5) objT27;
                } else {
                    uu5Var3.i0(-102351566);
                    uu5Var3.v();
                    r14 = r28;
                }
                if (B(r8).T && B(r8).i1) {
                    uu5Var3.i0(-102224993);
                    boolean zI14 = uu5Var3.i(bzeVar4);
                    Object objT28 = uu5Var3.T();
                    if (zI14 || objT28 == jy1Var10) {
                        objT28 = new pwe(bzeVar4, (byte) 3);
                        uu5Var3.t0(objT28);
                    }
                    uu5Var3.v();
                    r15 = (et5) objT28;
                } else {
                    uu5Var3.i0(-102134318);
                    uu5Var3.v();
                    r15 = r28;
                }
                boolean z10 = B(r8).c0;
                d92 d92VarB2 = C(e4aVarB3).b(cteVar2.a);
                boolean z11 = d92VarB2 != null && d92VarB2.b == nx4Var3.e && d92VarB2.c == nx4Var3.a;
                zfh zfhVar = B(r8).W;
                boolean z12 = B(r8).X;
                boolean z13 = B(r8).m1;
                boolean zI15 = uu5Var3.i(bzeVar4);
                Object objT29 = uu5Var3.T();
                if (zI15 || objT29 == jy1Var10) {
                    objT29 = new pwe(bzeVar4, (byte) 4);
                    uu5Var3.t0(objT29);
                }
                et5 et5Var7 = (et5) objT29;
                boolean zI16 = uu5Var3.i(bzeVar4) | uu5Var3.i(context4) | uu5Var3.g(r8) | uu5Var3.i(cteVar2) | ((i2 & 57344) == 16384) | uu5Var3.i(nx4Var3);
                Object objT30 = uu5Var3.T();
                if (zI16 || objT30 == jy1Var10) {
                    z3 = z8;
                    bzeVar5 = bzeVar;
                    nx4 nx4Var5 = nx4Var3;
                    objT30 = new pw(bzeVar5, context4, r8, cteVar2, vt5Var2, nx4Var5, (byte) 5);
                    e4aVar5 = r8;
                    nx4Var3 = nx4Var5;
                    uu5Var3.t0(objT30);
                } else {
                    bzeVar5 = bzeVar;
                    e4aVar5 = r8;
                    z3 = z8;
                }
                et5 et5Var8 = (et5) objT30;
                boolean zI17 = uu5Var3.i(bzeVar5) | uu5Var3.i(nx4Var3);
                Object objT31 = uu5Var3.T();
                byte b6 = 7;
                if (zI17 || objT31 == jy1Var10) {
                    objT31 = new hyd(bzeVar5, nx4Var3, b6);
                    uu5Var3.t0(objT31);
                }
                gt5 gt5Var9 = (gt5) objT31;
                boolean zI18 = uu5Var3.i(bzeVar5);
                Object objT32 = uu5Var3.T();
                if (zI18 || objT32 == jy1Var10) {
                    objT32 = new pwe(bzeVar5, (byte) 5);
                    uu5Var3.t0(objT32);
                }
                et5 et5Var9 = (et5) objT32;
                boolean zI19 = uu5Var3.i(bzeVar5);
                Object objT33 = uu5Var3.T();
                if (zI19 || objT33 == jy1Var10) {
                    objT33 = new pwe(bzeVar5, (byte) 6);
                    uu5Var3.t0(objT33);
                }
                et5 et5Var10 = (et5) objT33;
                boolean zI20 = uu5Var3.i(bzeVar5);
                Object objT34 = uu5Var3.T();
                if (zI20 || objT34 == jy1Var10) {
                    objT34 = new pwe(bzeVar5, b6);
                    uu5Var3.t0(objT34);
                }
                et5 et5Var11 = (et5) objT34;
                boolean zI21 = uu5Var3.i(bzeVar5);
                Object objT35 = uu5Var3.T();
                if (zI21 || objT35 == jy1Var10) {
                    objT35 = new pwe(bzeVar5, (byte) 8);
                    uu5Var3.t0(objT35);
                }
                et5 et5Var12 = (et5) objT35;
                boolean zG5 = uu5Var3.g(e4aVar5) | uu5Var3.i(bzeVar5) | ((i2 & 234881024) == 67108864) | uu5Var3.i(nx4Var3);
                Object objT36 = uu5Var3.T();
                if (zG5 || objT36 == jy1Var10) {
                    e4a e4aVar12 = e4aVar5;
                    t01 t01Var2 = new t01((Object) bzeVar5, (Object) wt5Var, (Object) nx4Var3, e4aVar12, (byte) 18);
                    e4aVar5 = e4aVar12;
                    uu5Var3.t0(t01Var2);
                    objT36 = t01Var2;
                }
                et5 et5Var13 = (et5) objT36;
                boolean zI22 = uu5Var3.i(bzeVar5) | ((i2 & 1879048192) == 536870912);
                Object objT37 = uu5Var3.T();
                if (zI22 || objT37 == jy1Var10) {
                    objT37 = new hyd((Object) bzeVar5, (Object) gt5Var5, (byte) 9);
                    uu5Var3.t0(objT37);
                }
                gt5 gt5Var10 = (gt5) objT37;
                Object objT38 = uu5Var3.T();
                if (objT38 == jy1Var10) {
                    e4aVar6 = e4aVar7;
                    objT38 = new axe(e4aVar6, (byte) 0);
                    uu5Var3.t0(objT38);
                } else {
                    e4aVar6 = e4aVar3;
                }
                e4aVar3 = e4aVar6;
                jy1Var4 = jy1Var10;
                context = context4;
                cteVar = cteVar2;
                e4aVar2 = e4aVar5;
                gq4.B(nx4Var3, d2, et5Var7, et5Var8, gt5Var9, z7, str16, i4, r110, z3, et5Var9, et5Var10, z9, r14, r15, z10, et5Var11, z11, zfhVar, z12, et5Var12, et5Var13, gt5Var10, (gt5) objT38, z13, uu5Var, 0);
                uu5Var3 = uu5Var;
                uu5Var3.v();
            }
            nxe nxeVarB2 = B(e4aVar2);
            cte cteVar6 = cteVar;
            ?? r2 = cteVar6 != null ? cteVar6.b : r28;
            boolean zI23 = uu5Var3.i(bzeVar);
            Object objT39 = uu5Var3.T();
            if (zI23) {
                jy1Var5 = jy1Var4;
            } else {
                jy1Var5 = jy1Var4;
                if (objT39 == jy1Var5) {
                }
                H(nxeVarB2, r2, (gt5) ((fu5) objT39), uu5Var3, 0);
                qh9Var = (qh9) r19.getValue();
                if (qh9Var == null) {
                    uu5Var3.i0(-100642723);
                    uu5Var3.v();
                    jy1Var6 = jy1Var5;
                    fj3Var = fj3Var2;
                    qncVar2 = qncVar3;
                } else {
                    Map map = qh9Var.j;
                    uu5Var3.i0(-100642722);
                    zG = uu5Var3.g(qh9Var);
                    objT = uu5Var3.T();
                    if (!zG || objT == jy1Var5) {
                        qncVar = qncVar3;
                        objT = qncVar.h(qh9Var);
                        uu5Var3.t0(objT);
                    } else {
                        qncVar = qncVar3;
                    }
                    snc sncVar2 = (snc) objT;
                    objT2 = uu5Var3.T();
                    if (objT2 == jy1Var5) {
                        c = '\t';
                        objT2 = new fme(e4aVar9, (byte) 9);
                        uu5Var3.t0(objT2);
                    } else {
                        c = '\t';
                    }
                    et5 et5Var14 = (et5) objT2;
                    String str18 = qh9Var.a;
                    String str19 = qh9Var.c;
                    num = qh9Var.d;
                    String str20 = qh9Var.f;
                    String str21 = qh9Var.e;
                    Double d3 = qh9Var.h;
                    String str22 = qh9Var.m;
                    String str23 = (String) map.get(zs6.u);
                    str2 = (String) map.get(zs6.v);
                    if (str2 != null) {
                        H0 = edg.H0(str2);
                    } else {
                        H0 = r28;
                    }
                    String str24 = (String) map.get(zs6.z);
                    str3 = (String) map.get(zs6.w);
                    if (str3 != null) {
                        H1 = edg.H0(str3);
                    } else {
                        H1 = r28;
                    }
                    str18.getClass();
                    str19.getClass();
                    if (num != null) {
                        ValueOf = String.valueOf(num.intValue());
                    } else {
                        ValueOf = r28;
                    }
                    jy1Var6 = jy1Var5;
                    qncVar2 = qncVar;
                    fj3Var = fj3Var2;
                    roc.a(sncVar2, qncVar2, et5Var14, null, null, null, fj3Var, new nj3(r48.t, str18, str19, ValueOf, str20, str21, d3, str22, str23, H0, str24, H1, null, null, null, null, null, null, 258048), null, null, null, null, null, uu5Var, 384, 0, 7992);
                    uu5Var3 = uu5Var;
                    uu5Var3.v();
                }
                sncVar = (snc) r20.getValue();
                if (sncVar == null) {
                    uu5Var3.i0(-99592381);
                    uu5Var3.v();
                    jy1Var8 = jy1Var6;
                } else {
                    str4 = sncVar.a;
                    uu5Var3.i0(-99592380);
                    objT3 = uu5Var3.T();
                    jy1Var7 = jy1Var6;
                    if (objT3 == jy1Var7) {
                        objT3 = new fme(e4aVar10, (byte) 10);
                        uu5Var3.t0(objT3);
                    }
                    et5 et5Var15 = (et5) objT3;
                    num2 = sncVar.u;
                    if (num2 != null) {
                        iIntValue = num2.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    strC = sncVar.c;
                    str5 = sncVar.w;
                    if (str5 == null) {
                        str6 = str4;
                    } else {
                        str6 = str5;
                    }
                    str7 = sncVar.y;
                    if (str7 == null) {
                        str8 = strC;
                    } else {
                        str8 = str7;
                    }
                    Integer num5 = sncVar.x;
                    String str25 = sncVar.k;
                    String str26 = sncVar.j;
                    Double d4 = sncVar.f;
                    Integer num6 = sncVar.e;
                    str4.getClass();
                    str6.getClass();
                    str8.getClass();
                    if (strC == null) {
                        strC = bjb.C(iIntValue, "Season ");
                    }
                    nj3 nj3Var = new nj3(r48.u, str4, strC, str8, str25, str26, d4, null, null, num5, null, null, Integer.valueOf(iIntValue), null, str6, num5, str8, num6, 11648);
                    context2 = context;
                    e4aVar4 = e4aVar2;
                    boolean zI24 = uu5Var3.i(context2) | uu5Var3.g(e4aVar4);
                    if ((i3 & 458752) == 131072) {
                        z = true;
                    } else {
                        z = false;
                    }
                    z2 = zI24 | z;
                    objT4 = uu5Var3.T();
                    if (!z2 || objT4 == jy1Var7) {
                        b2 = 1;
                        objT4 = new sxd(context2, e4aVar4, ut5Var5, b2);
                        uu5Var3.t0(objT4);
                    } else {
                        b2 = 1;
                    }
                    ut5 ut5Var6 = (ut5) objT4;
                    if ((i3 & 3670016) == 1048576) {
                        b3 = b2;
                    } else {
                        b3 = 0;
                    }
                    objT5 = uu5Var3.T();
                    if (b3 == 0 || objT5 == jy1Var7) {
                        objT5 = new ue2(wt5Var3, (byte) 6);
                        uu5Var3.t0(objT5);
                    }
                    jy1Var8 = jy1Var7;
                    roc.a(sncVar, qncVar2, et5Var15, null, null, null, fj3Var, nj3Var, null, ut5Var6, null, null, (wt5) objT5, uu5Var, 384, 0, 3384);
                    uu5Var3 = uu5Var;
                    uu5Var3.v();
                }
                pgbVar = (pgb) e4aVar3.getValue();
                if (pgbVar == null) {
                    uu5Var3.i0(-98100382);
                    uu5Var3.v();
                } else {
                    uu5Var3.i0(-98100381);
                    objT6 = uu5Var3.T();
                    if (objT6 == jy1Var8) {
                        objT6 = new fme(e4aVar3, (byte) 11);
                        uu5Var3.t0(objT6);
                    }
                    fj3 fj3Var3 = fj3Var;
                    q7b.f(pgbVar, (et5) objT6, fj3Var3, gt5Var4, null, uu5Var3, ((i2 >> 9) & 7168) | 48);
                    fj3Var = fj3Var3;
                    uu5Var3.v();
                }
                tl8.b(fj3Var, uu5Var3, 0);
            }
            objT39 = new kne(bzeVar);
            uu5Var3.t0(objT39);
            H(nxeVarB2, r2, (gt5) ((fu5) objT39), uu5Var3, 0);
            qh9Var = (qh9) r19.getValue();
            if (qh9Var == null) {
                uu5Var3.i0(-100642723);
                uu5Var3.v();
                jy1Var6 = jy1Var5;
                fj3Var = fj3Var2;
                qncVar2 = qncVar3;
            } else {
                Map map2 = qh9Var.j;
                uu5Var3.i0(-100642722);
                zG = uu5Var3.g(qh9Var);
                objT = uu5Var3.T();
                if (zG) {
                    qncVar = qncVar3;
                    objT = qncVar.h(qh9Var);
                    uu5Var3.t0(objT);
                } else {
                    qncVar = qncVar3;
                    objT = qncVar.h(qh9Var);
                    uu5Var3.t0(objT);
                }
                snc sncVar3 = (snc) objT;
                objT2 = uu5Var3.T();
                if (objT2 == jy1Var5) {
                    c = '\t';
                    objT2 = new fme(e4aVar9, (byte) 9);
                    uu5Var3.t0(objT2);
                } else {
                    c = '\t';
                }
                et5 et5Var16 = (et5) objT2;
                String str110 = qh9Var.a;
                String str111 = qh9Var.c;
                num = qh9Var.d;
                String str27 = qh9Var.f;
                String str28 = qh9Var.e;
                Double d5 = qh9Var.h;
                String str29 = qh9Var.m;
                String str210 = (String) map2.get(zs6.u);
                str2 = (String) map2.get(zs6.v);
                if (str2 != null) {
                    H0 = edg.H0(str2);
                } else {
                    H0 = r28;
                }
                String str211 = (String) map2.get(zs6.z);
                str3 = (String) map2.get(zs6.w);
                if (str3 != null) {
                    H1 = edg.H0(str3);
                } else {
                    H1 = r28;
                }
                str110.getClass();
                str111.getClass();
                if (num != null) {
                    ValueOf = String.valueOf(num.intValue());
                } else {
                    ValueOf = r28;
                }
                jy1Var6 = jy1Var5;
                qncVar2 = qncVar;
                fj3Var = fj3Var2;
                roc.a(sncVar3, qncVar2, et5Var16, null, null, null, fj3Var, new nj3(r48.t, str110, str111, ValueOf, str27, str28, d5, str29, str210, H0, str211, H1, null, null, null, null, null, null, 258048), null, null, null, null, null, uu5Var, 384, 0, 7992);
                uu5Var3 = uu5Var;
                uu5Var3.v();
            }
            sncVar = (snc) r20.getValue();
            if (sncVar == null) {
                uu5Var3.i0(-99592381);
                uu5Var3.v();
                jy1Var8 = jy1Var6;
            } else {
                str4 = sncVar.a;
                uu5Var3.i0(-99592380);
                objT3 = uu5Var3.T();
                jy1Var7 = jy1Var6;
                if (objT3 == jy1Var7) {
                    objT3 = new fme(e4aVar10, (byte) 10);
                    uu5Var3.t0(objT3);
                }
                et5 et5Var17 = (et5) objT3;
                num2 = sncVar.u;
                if (num2 != null) {
                    iIntValue = num2.intValue();
                } else {
                    iIntValue = 0;
                }
                strC = sncVar.c;
                str5 = sncVar.w;
                if (str5 == null) {
                    str6 = str4;
                } else {
                    str6 = str5;
                }
                str7 = sncVar.y;
                if (str7 == null) {
                    str8 = strC;
                } else {
                    str8 = str7;
                }
                Integer num7 = sncVar.x;
                String str212 = sncVar.k;
                String str213 = sncVar.j;
                Double d6 = sncVar.f;
                Integer num8 = sncVar.e;
                str4.getClass();
                str6.getClass();
                str8.getClass();
                if (strC == null) {
                    strC = bjb.C(iIntValue, "Season ");
                }
                nj3 nj3Var2 = new nj3(r48.u, str4, strC, str8, str212, str213, d6, null, null, num7, null, null, Integer.valueOf(iIntValue), null, str6, num7, str8, num8, 11648);
                context2 = context;
                e4aVar4 = e4aVar2;
                boolean zI25 = uu5Var3.i(context2) | uu5Var3.g(e4aVar4);
                if ((i3 & 458752) == 131072) {
                    z = true;
                } else {
                    z = false;
                }
                z2 = zI25 | z;
                objT4 = uu5Var3.T();
                if (z2) {
                    b2 = 1;
                    objT4 = new sxd(context2, e4aVar4, ut5Var5, b2);
                    uu5Var3.t0(objT4);
                } else {
                    b2 = 1;
                    objT4 = new sxd(context2, e4aVar4, ut5Var5, b2);
                    uu5Var3.t0(objT4);
                }
                ut5 ut5Var7 = (ut5) objT4;
                if ((i3 & 3670016) == 1048576) {
                    b3 = b2;
                } else {
                    b3 = 0;
                }
                objT5 = uu5Var3.T();
                if (b3 == 0) {
                    objT5 = new ue2(wt5Var3, (byte) 6);
                    uu5Var3.t0(objT5);
                } else {
                    objT5 = new ue2(wt5Var3, (byte) 6);
                    uu5Var3.t0(objT5);
                }
                jy1Var8 = jy1Var7;
                roc.a(sncVar, qncVar2, et5Var17, null, null, null, fj3Var, nj3Var2, null, ut5Var7, null, null, (wt5) objT5, uu5Var, 384, 0, 3384);
                uu5Var3 = uu5Var;
                uu5Var3.v();
            }
            pgbVar = (pgb) e4aVar3.getValue();
            if (pgbVar == null) {
                uu5Var3.i0(-98100382);
                uu5Var3.v();
            } else {
                uu5Var3.i0(-98100381);
                objT6 = uu5Var3.T();
                if (objT6 == jy1Var8) {
                    objT6 = new fme(e4aVar3, (byte) 11);
                    uu5Var3.t0(objT6);
                }
                fj3 fj3Var4 = fj3Var;
                q7b.f(pgbVar, (et5) objT6, fj3Var4, gt5Var4, null, uu5Var3, ((i2 >> 9) & 7168) | 48);
                fj3Var = fj3Var4;
                uu5Var3.v();
            }
            tl8.b(fj3Var, uu5Var3, 0);
        } else {
            uu5Var3.b0();
        }
        f0d f0dVarW = uu5Var3.w();
        if (f0dVarW != null) {
            f0dVarW.g(new uy9(et5Var, gt5Var, gt5Var2, vt5Var, vt5Var2, gt5Var3, gt5Var4, ut5Var, wt5Var, gt5Var5, xt5Var, ut5Var2, ut5Var3, wt5Var2, ut5Var4, ut5Var5, wt5Var3, bzeVar, i));
        }
    }

    public static final void A0(CharSequence charSequence, char[] cArr, int i, int i2, int i3) {
        if (charSequence instanceof r0h) {
            A0(((r0h) charSequence).u, cArr, i, i2, i3);
            return;
        }
        while (i2 < i3) {
            cArr[i] = charSequence.charAt(i2);
            i2++;
            i++;
        }
    }

    public static final nxe B(e4a e4aVar) {
        return (nxe) e4aVar.getValue();
    }

    public static final ExtractedText B0(r0h r0hVar) {
        ExtractedText extractedText = new ExtractedText();
        extractedText.text = r0hVar;
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = r0hVar.u.length();
        extractedText.partialStartOffset = -1;
        long j = r0hVar.v;
        extractedText.selectionStart = h5h.g(j);
        extractedText.selectionEnd = h5h.f(j);
        extractedText.flags = !xcg.L0(r0hVar, '\n') ? 1 : 0;
        return extractedText;
    }

    public static final v82 C(e4a e4aVar) {
        return (v82) e4aVar.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [uu5] */
    /* JADX WARN: Type inference failed for: r13v1, types: [uu5] */
    /* JADX WARN: Type inference failed for: r13v3, types: [uu5] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [boolean, byte] */
    public static final void D(nx4 nx4Var, boolean z, nk8 nk8Var, boolean z2, boolean z3, String str, boolean z4, boolean z5, int i, gt5 gt5Var, uu5 uu5Var, int i2) {
        ?? r13;
        Object obj;
        ?? r2;
        ?? r14 = uu5Var;
        gt5Var.getClass();
        r14.k0(1401610735);
        int i3 = (r14.i(nx4Var) ? 4 : 2) | i2 | (r14.h(z) ? 32 : 16) | (r14.i(nk8Var) ? 256 : 128);
        if ((i2 & 3072) == 0) {
            i3 |= r14.h(z2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= r14.h(z3) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= r14.g(str) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i3 |= r14.h(z4) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i3 |= r14.h(z5) ? 8388608 : 4194304;
        }
        if ((100663296 & i2) == 0) {
            i3 |= r14.e(i) ? 67108864 : 33554432;
        }
        if ((805306368 & i2) == 0) {
            i3 |= r14.i(gt5Var) ? 536870912 : 268435456;
        }
        int i4 = i3;
        if (r14.Y(i4 & 1, (i4 & 306783379) != 306783378)) {
            Object obj2 = a13.a;
            if (!z || nx4Var == null) {
                obj = obj2;
                r2 = 0;
                r14.i0(-285309101);
                r14.r(false);
            } else {
                r14.i0(-286123068);
                ea8 ea8Var = nx4Var.c;
                String string = ea8Var != null ? ea8Var.toString() : null;
                int i5 = i4 & 1879048192;
                boolean z6 = i5 == 536870912;
                Object objT = r14.T();
                if (z6 || objT == obj2) {
                    objT = new gyd(gt5Var, (byte) 29);
                    r14.t0(objT);
                }
                et5 et5Var = (et5) objT;
                boolean z7 = i5 == 536870912;
                Object objT2 = r14.T();
                if (z7 || objT2 == obj2) {
                    objT2 = new ve2(gt5Var, (byte) 6);
                    r14.t0(objT2);
                }
                vt5 vt5Var = (vt5) objT2;
                String strX = lt4.x(nx4Var.e, nx4Var.a);
                String str2 = nx4Var.b;
                r2 = 0;
                obj = obj2;
                c2i.i(string, et5Var, vt5Var, strX.concat(str2 != null ? ": ".concat(str2) : ""), false, nk8Var, r14, ((i4 << 9) & 458752) | 24576, 0);
                r14.r(false);
            }
            if (z2 && z3 && nx4Var != null) {
                r14.i0(-285204104);
                String strD0 = ual.d0(R.string.my_note, r14);
                String strE0 = nx4Var.b;
                if (strE0 == null) {
                    r14.i0(-1671764565);
                    strE0 = ual.e0(R.string.episode_fallback_title, new Object[]{Integer.valueOf(nx4Var.a)}, r14);
                    r14.r(r2);
                } else {
                    r14.i0(-1671765340);
                    r14.r(r2);
                }
                int i6 = i4 & 1879048192;
                ?? r15 = i6 == 536870912 ? 1 : r2;
                Object objT3 = r14.T();
                if (r15 != 0 || objT3 == obj) {
                    objT3 = new fxe(gt5Var, r2);
                    r14.t0(objT3);
                }
                et5 et5Var2 = (et5) objT3;
                ?? r16 = i6 == 536870912 ? 1 : r2;
                Object objT4 = r14.T();
                if (r16 != 0 || objT4 == obj) {
                    objT4 = new n9c(gt5Var, (byte) 18);
                    r14.t0(objT4);
                }
                gt5 gt5Var2 = (gt5) objT4;
                ?? r17 = i6 == 536870912 ? 1 : r2;
                Object objT5 = r14.T();
                if (r17 != 0 || objT5 == obj) {
                    objT5 = new fxe(gt5Var, (byte) 1);
                    r14.t0(objT5);
                }
                yg7.k(strD0, strE0, str, z4, z5, i, et5Var2, gt5Var2, (str == null || xcg.X0(str)) ? null : (et5) objT5, r14, (i4 >> 9) & 524160, 0);
                ?? r18 = r14;
                r18.r(r2);
                r13 = r18;
            } else {
                r14.i0(-284470861);
                r14.r(r2);
                r13 = r14;
            }
        } else {
            r14.b0();
            r13 = r14;
        }
        f0d f0dVarW = r13.w();
        if (f0dVarW != null) {
            f0dVarW.d = new gxe(nx4Var, z, nk8Var, z2, z3, str, z4, z5, i, gt5Var, i2);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:128:0x0277  */
    /* JADX WARN: Code duplicated, block: B:76:0x0159  */
    /* JADX WARN: Code duplicated, block: B:79:0x01ae  */
    public static final void E(final cte cteVar, final boolean z, sr9 sr9Var, uu5 uu5Var, final int i) {
        int i2;
        final sr9 sr9Var2;
        f0d f0dVarW;
        ut5 ut5Var;
        String lowerCase;
        ore oreVar;
        Object acdVar;
        Object next;
        bd8 bd8Var;
        q88 q88Var;
        pu3 pu3Var;
        String strName;
        String strE0;
        Integer numValueOf;
        String strD0;
        boolean z2;
        sr9 sr9Var3;
        uu5Var.k0(-822462317);
        if ((i & 6) == 0) {
            i2 = i | (uu5Var.i(cteVar) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.h(z) ? 32 : 16;
        }
        int i3 = i2 | 384;
        if (uu5Var.Y(i3 & 1, (i3 & 147) != 146)) {
            uu5Var.i0(2129664508);
            Object obj = cteVar.D;
            String str = cteVar.l;
            boolean zG = uu5Var.g(obj) | uu5Var.g(str);
            Object objT = uu5Var.T();
            if (zG || objT == a13.a) {
                z1d z1dVar = r88.a;
                Set setF1 = ze0.f1(new String[]{"ended", "canceled", "cancelled"});
                if (str != null) {
                    lowerCase = str.toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                } else {
                    lowerCase = null;
                }
                if (ql2.E0(setF1, lowerCase) || (oreVar = cteVar.D) == null) {
                    objT = null;
                } else {
                    String str2 = oreVar.b;
                    String str3 = oreVar.a;
                    gu3 gu3Var = gu3.a;
                    o37 o37VarE = q37.a.e();
                    of5 of5Var = vah.b;
                    vah vahVarO = bf3.o();
                    o37VarE.getClass();
                    String str4 = oreVar.c;
                    if (str4 != null) {
                        try {
                            acdVar = bf3.S(str4);
                        } catch (Throwable th) {
                            acdVar = new acd(th);
                        }
                        if (acdVar instanceof acd) {
                            acdVar = null;
                        }
                        vah vahVar = (vah) acdVar;
                        if (vahVar == null || str3 == null) {
                            q88Var = null;
                        } else {
                            ws4 ws4Var = pu3.t;
                            Iterator it = ws4Var.iterator();
                            do {
                                if (!it.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it.next();
                            } while (!edg.x0(((pu3) next).name(), xcg.y1(str3).toString(), true));
                            pu3 pu3Var2 = (pu3) next;
                            if (pu3Var2 == null || str2 == null) {
                                q88Var = null;
                            } else {
                                ol8 ol8VarD = r88.a.d(xcg.y1(str2).toString());
                                if (ol8VarD != null) {
                                    String str5 = (String) ((ml8) ol8VarD.a()).get(1);
                                    String str6 = (String) ((ml8) ol8VarD.a()).get(2);
                                    String str7 = (String) ((ml8) ol8VarD.a()).get(3);
                                    int i4 = Integer.parseInt(str5);
                                    if (str7.length() <= 0) {
                                        if (i4 < 24 || Integer.parseInt(str6) >= 60) {
                                            bd8Var = null;
                                        } else {
                                            bd8Var = new bd8(i4, Integer.parseInt(str6), 0, 0);
                                        }
                                    } else if (1 > i4 || i4 >= 13) {
                                        bd8Var = null;
                                    } else {
                                        i4 = (i4 % 12) + (edg.E0(str7, "p", true) ? 12 : 0);
                                        if (i4 < 24) {
                                            bd8Var = null;
                                        } else {
                                            bd8Var = null;
                                        }
                                    }
                                } else {
                                    bd8Var = null;
                                }
                                if (bd8Var != null) {
                                    ea8 ea8VarA = rn3.b0(o37VarE, vahVar).a();
                                    int i5 = 0;
                                    o37 o37VarA0 = rn3.a0(new oa8(ia8.c(ea8VarA, new zq3(i5, i5, (((pu3Var2.ordinal() + 1) - ez1.C(ea8VarA.b())) + 7) % 7, 3)), bd8Var), vahVar);
                                    DayOfWeek dayOfWeek = rn3.b0(o37VarA0, vahVarO).q.getDayOfWeek();
                                    dayOfWeek.getClass();
                                    q88Var = new q88((pu3) ws4Var.get(dayOfWeek.getValue() - 1), o37VarA0);
                                } else {
                                    q88Var = null;
                                }
                            }
                        }
                    } else {
                        q88Var = null;
                    }
                    if (q88Var != null && (pu3Var = q88Var.a) != null && (strName = pu3Var.name()) != null) {
                        str3 = strName;
                    }
                    String strC0 = cz1.c0(q88Var != null ? q88Var.b.toString() : null);
                    if (strC0 != null) {
                        str2 = strC0;
                    }
                    Object wlVar = new wl(str3, str2);
                    if (str3 == null && str2 == null) {
                        wlVar = null;
                    }
                    objT = wlVar;
                }
                uu5Var.t0(objT);
            }
            wl wlVar2 = (wl) objT;
            boolean z3 = false;
            if (wlVar2 == null) {
                uu5Var.r(false);
                strE0 = null;
            } else {
                strE0 = wlVar2.b;
                String str8 = wlVar2.a;
                if (str8 == null) {
                    uu5Var.i0(-421245330);
                    uu5Var.r(false);
                    str8 = null;
                } else {
                    uu5Var.i0(-421245329);
                    String lowerCase2 = str8.toLowerCase(Locale.ROOT);
                    lowerCase2.getClass();
                    switch (lowerCase2) {
                        case "saturday":
                            numValueOf = Integer.valueOf(R.string.day_saturday);
                            break;
                        case "friday":
                            numValueOf = Integer.valueOf(R.string.day_friday);
                            break;
                        case "monday":
                            numValueOf = Integer.valueOf(R.string.day_monday);
                            break;
                        case "tuesday":
                            numValueOf = Integer.valueOf(R.string.day_tuesday);
                            break;
                        case "sunday":
                            numValueOf = Integer.valueOf(R.string.day_sunday);
                            break;
                        case "wednesday":
                            numValueOf = Integer.valueOf(R.string.day_wednesday);
                            break;
                        case "thursday":
                            numValueOf = Integer.valueOf(R.string.day_thursday);
                            break;
                        default:
                            numValueOf = null;
                            break;
                    }
                    if (numValueOf == null) {
                        uu5Var.i0(-1643186572);
                        z3 = false;
                        uu5Var.r(false);
                        strD0 = null;
                    } else {
                        z3 = false;
                        uu5Var.i0(-1643186571);
                        strD0 = ual.d0(numValueOf.intValue(), uu5Var);
                        uu5Var.r(false);
                    }
                    if (strD0 != null) {
                        str8 = strD0;
                    }
                    uu5Var.r(z3);
                }
                if (str8 == null) {
                    uu5Var.i0(-2091777052);
                    uu5Var.r(z3);
                } else if (strE0 != null) {
                    uu5Var.i0(-2091781214);
                    strE0 = ual.e0(R.string.show_airs_day_at_time, new Object[]{str8, strE0}, uu5Var);
                    uu5Var.r(z3);
                } else {
                    uu5Var.i0(-2091777976);
                    uu5Var.r(z3);
                    strE0 = str8;
                }
                uu5Var.r(z3);
            }
            uu5Var.i0(-112295967);
            pw7 pw7VarW = bn1.w();
            if (strE0 != null) {
                pw7VarW.add(strE0);
            }
            Integer num = cteVar.j;
            Integer num2 = (num == null || num.intValue() <= 0) ? null : num;
            if (num2 == null) {
                uu5Var.i0(1273014916);
                z2 = false;
            } else {
                z2 = false;
                uu5Var.i0(1273014917);
                pw7VarW.add(ual.e0(R.string.runtime_per_episode, new Object[]{Integer.valueOf(num2.intValue())}, uu5Var));
            }
            uu5Var.r(z2);
            Integer num3 = cteVar.u;
            if (num3 == null) {
                uu5Var.i0(1273104568);
            } else {
                uu5Var.i0(1273104569);
                int iIntValue = num3.intValue();
                pw7VarW.add(ual.V(R.plurals.episodes_count_short, iIntValue, new Object[]{Integer.valueOf(iIntValue)}, uu5Var));
            }
            uu5Var.r(z2);
            Integer num4 = cteVar.c;
            if (num4 != null) {
                pw7VarW.add(String.valueOf(num4.intValue()));
            }
            pw7 pw7VarN = bn1.n(pw7VarW);
            uu5Var.r(z2);
            String strR0 = ql2.R0(pw7VarN, " · ", null, null, null, 62);
            int length = strR0.length();
            final pr9 pr9Var = pr9.q;
            if (length == 0) {
                f0dVarW = uu5Var.w();
                if (f0dVarW == null) {
                    return;
                }
                final byte b = 0;
                ut5Var = new ut5() { // from class: uwe
                    @Override // defpackage.ut5
                    public final Object p(Object obj2, Object obj3) {
                        byte b2 = b;
                        woi woiVar = woi.a;
                        int i6 = i;
                        sr9 sr9Var4 = pr9Var;
                        boolean z4 = z;
                        cte cteVar2 = cteVar;
                        uu5 uu5Var2 = (uu5) obj2;
                        ((Integer) obj3).getClass();
                        int i7 = i6 | 1;
                        switch (b2) {
                            case 0:
                                c6e.E(cteVar2, z4, sr9Var4, uu5Var2, nal.K(i7));
                                break;
                            default:
                                c6e.E(cteVar2, z4, sr9Var4, uu5Var2, nal.K(i7));
                                break;
                        }
                        return woiVar;
                    }
                };
            } else {
                if (z) {
                    uu5Var.i0(-112274613);
                    sr9 sr9VarR = zr4.R(uu5Var, pr9Var);
                    uu5Var.r(false);
                    sr9Var3 = sr9VarR;
                } else {
                    uu5Var.i0(-112273669);
                    uu5Var.r(false);
                    sr9Var3 = pr9Var;
                }
                sy1.p((i3 << 6) & 7168, 20, null, uu5Var, sr9Var3, strR0, false, z);
                sr9Var2 = pr9Var;
            }
            f0dVarW.d = ut5Var;
        }
        uu5Var.b0();
        sr9Var2 = sr9Var;
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            final byte b2 = 1;
            ut5Var = new ut5() { // from class: uwe
                @Override // defpackage.ut5
                public final Object p(Object obj2, Object obj3) {
                    byte b3 = b2;
                    woi woiVar = woi.a;
                    int i6 = i;
                    sr9 sr9Var4 = sr9Var2;
                    boolean z4 = z;
                    cte cteVar2 = cteVar;
                    uu5 uu5Var2 = (uu5) obj2;
                    ((Integer) obj3).getClass();
                    int i7 = i6 | 1;
                    switch (b3) {
                        case 0:
                            c6e.E(cteVar2, z4, sr9Var4, uu5Var2, nal.K(i7));
                            break;
                        default:
                            c6e.E(cteVar2, z4, sr9Var4, uu5Var2, nal.K(i7));
                            break;
                    }
                    return woiVar;
                }
            };
            f0dVarW.d = ut5Var;
        }
    }

    /* JADX WARN: Code duplicated, block: B:199:0x02f9  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void F(final cte cteVar, final boolean z, final et5 et5Var, final cnh cnhVar, final boolean z2, final id9 id9Var, final boolean z3, final boolean z4, final String str, final boolean z5, final boolean z6, final int i, final boolean z7, final boolean z8, final et5 et5Var2, wv0 wv0Var, final wt5 wt5Var, final gt5 gt5Var, uu5 uu5Var, final int i2, final int i3) {
        wv0 wv0Var2;
        et5 et5Var3;
        Integer num;
        ArrayList arrayList;
        uu5Var.k0(997342539);
        int i4 = i2 | (uu5Var.i(cteVar) ? 4 : 2) | (uu5Var.h(z) ? 32 : 16) | (uu5Var.i(cnhVar) ? 2048 : 1024) | (uu5Var.h(z2) ? 16384 : 8192) | (uu5Var.i(id9Var) ? 131072 : 65536) | (uu5Var.h(z3) ? 1048576 : 524288);
        if ((i2 & 12582912) == 0) {
            i4 |= uu5Var.h(z4) ? 8388608 : 4194304;
        }
        int i5 = i4 | (uu5Var.g(str) ? 67108864 : 33554432);
        if ((i2 & 805306368) == 0) {
            i5 |= uu5Var.h(z5) ? 536870912 : 268435456;
        }
        int i6 = (i3 & 6) == 0 ? i3 | (uu5Var.h(z6) ? 4 : 2) : i3;
        if ((i3 & 48) == 0) {
            i6 |= uu5Var.e(i) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i6 |= uu5Var.h(z7) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i6 |= uu5Var.h(z8) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i6 |= uu5Var.i(et5Var2) ? 16384 : 8192;
        }
        if ((i3 & 196608) == 0) {
            i6 |= uu5Var.e(wv0Var.ordinal()) ? 131072 : 65536;
        }
        if ((i3 & 1572864) == 0) {
            i6 |= (i3 & 2097152) == 0 ? uu5Var.g(wt5Var) : uu5Var.i(wt5Var) ? 1048576 : 524288;
        }
        if ((i3 & 12582912) == 0) {
            i6 |= uu5Var.i(gt5Var) ? 8388608 : 4194304;
        }
        int i7 = i6;
        int i8 = i5;
        if (uu5Var.Y(i8 & 1, ((i5 & 306783379) == 306783378 && (i7 & 4793491) == 4793490) ? false : true)) {
            Context context = (Context) uu5Var.k(st.b);
            Object obj = a13.a;
            if (z) {
                uu5Var.i0(-751484937);
                boolean zG = uu5Var.g(cnhVar);
                Object objT = uu5Var.T();
                if (zG || objT == obj) {
                    if (cnhVar != null) {
                        Set set = z07.a;
                        pw7 pw7VarW = bn1.w();
                        String str2 = cnhVar.c;
                        if (str2 != null) {
                            if (xcg.X0(str2)) {
                                str2 = null;
                            }
                            if (str2 != null) {
                                pw7VarW.add(new v07(R.string.info_original_title, str2, null));
                            }
                        }
                        String str3 = cnhVar.o;
                        if (str3 != null) {
                            if (xcg.X0(str3)) {
                                str3 = null;
                            }
                            if (str3 != null) {
                                pw7VarW.add(new v07(R.string.info_status, str3, bf3.K(str3)));
                            }
                        }
                        List list = cnhVar.F;
                        if (list != null) {
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                String str4 = ((wfh) it.next()).b;
                                if (xcg.X0(str4)) {
                                    str4 = null;
                                }
                                if (str4 != null) {
                                    arrayList2.add(str4);
                                }
                            }
                            ArrayList arrayList3 = !arrayList2.isEmpty() ? arrayList2 : null;
                            if (arrayList3 != null) {
                                pw7VarW.add(new v07(R.string.info_created_by, ql2.R0(arrayList3, ", ", null, null, null, 62), null));
                            }
                        }
                        String str5 = cnhVar.E;
                        if (str5 != null) {
                            if (xcg.X0(str5)) {
                                str5 = null;
                            }
                            if (str5 != null) {
                                pw7VarW.add(new v07(R.string.info_type, str5, null));
                            }
                        }
                        String str6 = cnhVar.g;
                        if (str6 != null) {
                            if (xcg.X0(str6)) {
                                str6 = null;
                            }
                            if (str6 != null) {
                                gu3 gu3Var = gu3.a;
                                String strM = gu3.m(str6);
                                if (strM != null) {
                                    pw7VarW.add(new v07(R.string.info_primary_release_date, strM, null));
                                }
                            }
                        }
                        List list2 = cnhVar.f;
                        Integer num2 = list2 != null ? (Integer) ql2.M0(list2) : null;
                        Integer num3 = cnhVar.r;
                        if (num2 != null && num2.intValue() > 0 && num3 != null && num3.intValue() > 0) {
                            int iIntValue = num3.intValue() * num2.intValue();
                            Integer numValueOf = Integer.valueOf(iIntValue);
                            if (iIntValue <= 0) {
                                numValueOf = null;
                            }
                            String strB = numValueOf != null ? nxb.b(numValueOf.intValue(), true) : null;
                            if (strB != null) {
                                pw7VarW.add(new v07(R.string.info_total_runtime, strB, null));
                            }
                        }
                        String strD = z07.d(cnhVar.z);
                        if (strD != null) {
                            num = null;
                            pw7VarW.add(new v07(R.string.info_original_language, strD, null));
                        } else {
                            num = null;
                        }
                        String strG = z07.g(cnhVar.C);
                        if (strG != null) {
                            pw7VarW.add(new v07(R.string.info_spoken_languages, strG, num));
                        }
                        List list3 = cnhVar.B;
                        if (list3 != null) {
                            ArrayList arrayList4 = new ArrayList();
                            Iterator it2 = list3.iterator();
                            while (it2.hasNext()) {
                                String str7 = ((nlh) it2.next()).b;
                                if (xcg.X0(str7)) {
                                    str7 = null;
                                }
                                if (str7 != null) {
                                    arrayList4.add(str7);
                                }
                            }
                            if (arrayList4.isEmpty()) {
                                arrayList = null;
                            } else {
                                arrayList = arrayList4;
                            }
                        } else {
                            arrayList = null;
                        }
                        if (arrayList != null) {
                            pw7VarW.add(new v07(R.string.info_production_countries, ql2.R0(arrayList, ", ", null, null, null, 62), null));
                        }
                        Iterable iterable = cnhVar.A;
                        if (iterable == null) {
                            iterable = mp4.q;
                        }
                        ArrayList arrayList5 = new ArrayList();
                        for (Object obj2 : iterable) {
                            if (!xcg.X0((String) obj2)) {
                                arrayList5.add(obj2);
                            }
                        }
                        if (arrayList5.isEmpty()) {
                            et5Var3 = null;
                        } else {
                            et5Var3 = null;
                            pw7VarW.add(new v07(R.string.info_origin_country, ql2.R0(arrayList5, ", ", null, null, new et6((byte) 7), 30), null));
                        }
                        String str8 = cnhVar.D;
                        if (str8 != null) {
                            boolean zX0 = xcg.X0(str8);
                            String str9 = str8;
                            if (zX0) {
                                str9 = et5Var3;
                            }
                            if (str9 != 0) {
                                pw7VarW.add(new u07(str9));
                            }
                        }
                        pw7 pw7VarN = bn1.n(pw7VarW);
                        objT = pw7VarN.isEmpty() ? et5Var3 : new t07(ayc.k0(pw7VarN));
                    } else {
                        et5Var3 = null;
                        objT = null;
                    }
                    uu5Var.t0(objT);
                } else {
                    et5Var3 = null;
                }
                t07 t07Var = (t07) objT;
                mf9 mf9Var = (mf9) uu5Var.k(qb8.a);
                boolean zI = uu5Var.i(context);
                Object objT2 = uu5Var.T();
                if (zI || objT2 == obj) {
                    objT2 = new r31(context, (byte) 4);
                    uu5Var.t0(objT2);
                }
                yy1.q(z2, id9Var, z3, mf9Var, t07Var, (gt5) objT2, et5Var, uu5Var, ((i8 >> 12) & 1022) | 1572864);
                uu5Var.r(false);
            } else {
                et5Var3 = null;
                uu5Var.i0(-750992905);
                uu5Var.r(false);
            }
            if (z4) {
                uu5Var.i0(-750951861);
                String strD0 = ual.d0(R.string.my_note, uu5Var);
                String str10 = cteVar.b;
                int i9 = i7 & 29360128;
                boolean z9 = i9 == 8388608;
                Object objT3 = uu5Var.T();
                if (z9 || objT3 == obj) {
                    objT3 = new fxe(gt5Var, (byte) 15);
                    uu5Var.t0(objT3);
                }
                et5 et5Var4 = (et5) objT3;
                boolean z10 = i9 == 8388608;
                Object objT4 = uu5Var.T();
                if (z10 || objT4 == obj) {
                    objT4 = new n9c(gt5Var, (byte) 19);
                    uu5Var.t0(objT4);
                }
                gt5 gt5Var2 = (gt5) objT4;
                boolean z11 = i9 == 8388608;
                Object objT5 = uu5Var.T();
                if (z11 || objT5 == obj) {
                    objT5 = new fxe(gt5Var, (byte) 16);
                    uu5Var.t0(objT5);
                }
                et5 et5Var5 = z7 ? (et5) objT5 : et5Var3;
                int i10 = i7 << 12;
                yg7.k(strD0, str10, str, z5, z6, i, et5Var4, gt5Var2, et5Var5, uu5Var, ((i8 >> 18) & 8064) | (57344 & i10) | (i10 & 458752), 0);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-750448297);
                uu5Var.r(false);
            }
            if (z8) {
                uu5Var.i0(-750415561);
                cteVar.getClass();
                pw7 pw7VarW2 = bn1.w();
                String str11 = cteVar.C;
                if (str11 == null) {
                    str11 = cteVar.b;
                }
                s6e.v(pw7VarW2, cteVar.A, str11 + " tv show");
                kdh kdhVarZ = s6e.Z(wv0Var);
                if (kdhVarZ != null) {
                    String str12 = bne.a;
                    wv0Var2 = wv0Var;
                    pw7VarW2.add(new jdh(kdhVarZ, bne.i(wv0Var2, h7e.S(cteVar), cteVar.a, cteVar.q)));
                } else {
                    wv0Var2 = wv0Var;
                }
                s6e.u(pw7VarW2, h7e.P(cteVar), h7e.W(cteVar), "tv", cteVar.q, cteVar.E);
                s6e.w(pw7VarW2, str11, "TV_series");
                pw7 pw7VarN2 = bn1.n(pw7VarW2);
                ArrayList arrayList6 = new ArrayList(rl2.t0(pw7VarN2, 10));
                ListIterator listIterator = pw7VarN2.listIterator(0);
                while (true) {
                    ow7 ow7Var = (ow7) listIterator;
                    if (!ow7Var.hasNext()) {
                        break;
                    } else {
                        arrayList6.add(wj7.j0((jdh) ow7Var.next()));
                    }
                }
                wj7.d(arrayList6, et5Var2, k2a.M(wpa.j(cteVar), wt5Var), uu5Var, (i7 >> 9) & 112, 0);
                uu5Var.r(false);
            } else {
                wv0Var2 = wv0Var;
                uu5Var.i0(-750200297);
                uu5Var.r(false);
            }
        } else {
            wv0Var2 = wv0Var;
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            final wv0 wv0Var3 = wv0Var2;
            f0dVarW.d = new ut5() { // from class: hxe
                @Override // defpackage.ut5
                public final Object p(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    int iK = nal.K(i2 | 1);
                    int iK2 = nal.K(i3);
                    c6e.F(cteVar, z, et5Var, cnhVar, z2, id9Var, z3, z4, str, z5, z6, i, z7, z8, et5Var2, wv0Var3, wt5Var, gt5Var, (uu5) obj3, iK, iK2);
                    return woi.a;
                }
            };
        }
    }

    public static final void G(cte cteVar, boolean z, boolean z2, boolean z3, wt5 wt5Var, sr9 sr9Var, uu5 uu5Var, int i) {
        boolean z4;
        sr9 sr9Var2;
        uu5Var.k0(452224776);
        int i2 = (uu5Var.i(cteVar) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            z4 = z;
            i2 |= uu5Var.h(z4) ? 32 : 16;
        } else {
            z4 = z;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.h(z2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var.h(z3) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= (32768 & i) == 0 ? uu5Var.g(wt5Var) : uu5Var.i(wt5Var) ? 16384 : 8192;
        }
        int i3 = i2 | 1572864;
        if (uu5Var.Y(i3 & 1, (599187 & i3) != 599186)) {
            ypa ypaVarJ = wpa.j(cteVar);
            wt5 wt5Var2 = (wt5Var == null || !z3) ? null : wt5Var;
            pr9 pr9Var = pr9.q;
            k2a.l(ypaVarJ, z4, z2, wt5Var2, pr9Var, 12.0f, uu5Var, (i3 & 1008) | 221184, 0);
            sr9Var2 = pr9Var;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ey9(cteVar, z, z2, z3, wt5Var, sr9Var2, i, (byte) 3);
        }
    }

    public static final void H(nxe nxeVar, String str, gt5 gt5Var, uu5 uu5Var, int i) {
        gt5 gt5Var2;
        boolean z;
        nxeVar.getClass();
        cvg cvgVar = nxeVar.t1;
        gt5Var.getClass();
        uu5Var.k0(-1958079075);
        int i2 = i | (uu5Var.g(nxeVar) ? 4 : 2) | (uu5Var.g(str) ? 32 : 16) | (uu5Var.i(gt5Var) ? 256 : 128);
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            w0f w0fVar = nxeVar.s0;
            if (w0fVar == null || str == null) {
                gt5Var2 = gt5Var;
                z = false;
                uu5Var.i0(1112742693);
                uu5Var.r(false);
            } else {
                uu5Var.i0(1112308321);
                List list = (List) cvgVar.getValue();
                int i3 = nxeVar.q0;
                int i4 = 0;
                int i5 = nxeVar.r0;
                z = false;
                for (k9c k9cVar : (List) cvgVar.getValue()) {
                    int i6 = k9cVar.c - k9cVar.b;
                    if (i6 < 0) {
                        i6 = 0;
                    }
                    i4 += i6;
                }
                if (nxeVar.b || nxeVar.N) {
                    z = true;
                }
                z6e.t(str, w0fVar, list, i3, i5, i4, z, nxeVar.c, gt5Var, uu5Var, ((i2 << 18) & 234881024) | ((i2 >> 3) & 14));
                gt5Var2 = gt5Var;
                uu5Var.r(z);
            }
            tx4 tx4Var = nxeVar.x0;
            if (tx4Var != null) {
                uu5Var.i0(1112838142);
                wv0 wv0Var = nxeVar.e;
                e5d e5dVar = tx4Var.d;
                int i7 = i2 & 896;
                boolean z2 = i7 == 256 ? true : z;
                Object objT = uu5Var.T();
                jy1 jy1Var = a13.a;
                if (z2 || objT == jy1Var) {
                    objT = new gyd(gt5Var2, (byte) 26);
                    uu5Var.t0(objT);
                }
                et5 et5Var = (et5) objT;
                boolean z3 = i7 == 256 ? true : z;
                Object objT2 = uu5Var.T();
                if (z3 || objT2 == jy1Var) {
                    objT2 = new gyd(gt5Var2, (byte) 27);
                    uu5Var.t0(objT2);
                }
                et5 et5Var2 = (et5) objT2;
                boolean z4 = i7 != 256 ? z : true;
                Object objT3 = uu5Var.T();
                if (z4 || objT3 == jy1Var) {
                    objT3 = new gyd(gt5Var2, (byte) 28);
                    uu5Var.t0(objT3);
                }
                f5d.b(et5Var, et5Var2, wv0Var, null, null, null, false, e5dVar, (et5) objT3, uu5Var, 0, 120);
                uu5Var.r(z);
            } else {
                uu5Var.i0(1113250597);
                uu5Var.r(z);
            }
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new hed((Object) nxeVar, (Object) str, (Object) gt5Var, i, (byte) 15);
        }
    }

    /* JADX WARN: Code duplicated, block: B:115:0x01db  */
    /* JADX WARN: Code duplicated, block: B:116:0x01de  */
    /* JADX WARN: Code duplicated, block: B:120:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:123:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:124:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:128:0x0201  */
    /* JADX WARN: Code duplicated, block: B:169:0x0302  */
    /* JADX WARN: Code duplicated, block: B:170:0x0305  */
    /* JADX WARN: Code duplicated, block: B:174:0x030e  */
    public static final void I(wv0 wv0Var, int i, e5d e5dVar, boolean z, boolean z2, Integer num, boolean z3, boolean z4, boolean z5, gt5 gt5Var, uu5 uu5Var, int i2) {
        int i3;
        boolean z6;
        wv0 wv0Var2;
        int i4;
        jy1 jy1Var;
        wv0 wv0Var3;
        jy1 jy1Var2;
        jy1 jy1Var3;
        jy1 jy1Var4;
        gt5 gt5Var2;
        gt5 gt5Var3;
        jy1 jy1Var5;
        gt5 gt5Var4;
        boolean z7;
        Object objT;
        gt5 gt5Var5;
        String strL;
        String strL2;
        jy1 jy1Var6;
        gt5 gt5Var6;
        boolean z8;
        Object objT2;
        boolean z9;
        Object objT3;
        uu5Var.k0(870364709);
        if ((i2 & 6) == 0) {
            i3 = i2 | (uu5Var.e(wv0Var.ordinal()) ? 4 : 2);
        } else {
            i3 = i2;
        }
        int i5 = i3 | (uu5Var.e(i) ? 32 : 16) | (uu5Var.e(e5dVar.ordinal()) ? 256 : 128) | (uu5Var.h(z) ? 2048 : 1024) | (uu5Var.h(z2) ? 16384 : 8192) | (uu5Var.g(num) ? 131072 : 65536) | (uu5Var.h(z3) ? 1048576 : 524288);
        if ((i2 & 12582912) == 0) {
            i5 |= uu5Var.h(z4) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i5 |= uu5Var.h(z5) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i5 |= uu5Var.i(gt5Var) ? 536870912 : 268435456;
        }
        int i6 = i5;
        if (uu5Var.Y(i6 & 1, (i6 & 306783379) != 306783378)) {
            jy1 jy1Var7 = a13.a;
            if (z) {
                uu5Var.i0(318049804);
                int i7 = i6 & 1879048192;
                boolean z10 = i7 == 536870912;
                Object objT4 = uu5Var.T();
                if (z10 || objT4 == jy1Var7) {
                    objT4 = new fxe(gt5Var, (byte) 3);
                    uu5Var.t0(objT4);
                }
                et5 et5Var = (et5) objT4;
                boolean z11 = i7 == 536870912;
                Object objT5 = uu5Var.T();
                if (z11 || objT5 == jy1Var7) {
                    objT5 = new fxe(gt5Var, (byte) 7);
                    uu5Var.t0(objT5);
                }
                z6 = false;
                wv0Var2 = wv0Var;
                i4 = 536870912;
                f5d.b(et5Var, (et5) objT5, wv0Var2, null, null, null, false, null, null, uu5Var, (i6 << 6) & 896, 504);
                uu5Var.r(false);
            } else {
                z6 = false;
                wv0Var2 = wv0Var;
                i4 = 536870912;
                uu5Var.i0(318281405);
                uu5Var.r(false);
            }
            if (z2) {
                uu5Var.i0(318476178);
                e5d e5dVar2 = e5dVar == e5d.u ? e5dVar : null;
                if (e5dVar2 == null) {
                    e5dVar2 = e5d.q;
                }
                e5d e5dVar3 = e5dVar2;
                if (i > 0) {
                    uu5Var.i0(319010370);
                    strL = ual.V(R.plurals.remove_show_history_title, i, new Object[]{Integer.valueOf(i)}, uu5Var);
                    uu5Var.r(z6);
                } else {
                    strL = cg5.l(uu5Var, 319136912, R.string.remove_confirm_title, uu5Var, z6);
                }
                String str = strL;
                if (((Boolean) uu5Var.k(f5d.a)).booleanValue()) {
                    uu5Var.i0(319281062);
                    strL2 = ual.e0(e5dVar == e5d.t ? R.string.remove_show_history_message_rating : R.string.remove_show_history_message, new Object[]{e77.n(wv0Var2, uu5Var)}, uu5Var);
                    uu5Var.r(z6);
                } else {
                    strL2 = cg5.l(uu5Var, 319650179, R.string.remove_show_history_message_local, uu5Var, z6);
                }
                String str2 = strL2;
                int i8 = i6 & 1879048192;
                boolean z12 = i8 == i4 ? true : z6;
                Object objT6 = uu5Var.T();
                if (z12) {
                    jy1Var6 = jy1Var7;
                } else {
                    jy1Var6 = jy1Var7;
                    if (objT6 != jy1Var6) {
                        gt5Var6 = gt5Var;
                    }
                    et5 et5Var2 = (et5) objT6;
                    if (i8 == i4) {
                        z8 = true;
                    } else {
                        z8 = z6;
                    }
                    objT2 = uu5Var.T();
                    if (z8 || objT2 == jy1Var6) {
                        objT2 = new fxe(gt5Var6, (byte) 9);
                        uu5Var.t0(objT2);
                    }
                    et5 et5Var3 = (et5) objT2;
                    if (i8 == i4) {
                        z9 = true;
                    } else {
                        z9 = z6;
                    }
                    objT3 = uu5Var.T();
                    if (z9 || objT3 == jy1Var6) {
                        objT3 = new fxe(gt5Var6, (byte) 10);
                        uu5Var.t0(objT3);
                    }
                    jy1Var = jy1Var6;
                    f5d.b(et5Var2, et5Var3, wv0Var2, str, str2, null, true, e5dVar3, (et5) objT3, uu5Var, ((i6 << 6) & 896) | 1572864, 32);
                    uu5Var.r(z6);
                }
                gt5Var6 = gt5Var;
                objT6 = new fxe(gt5Var6, (byte) 8);
                uu5Var.t0(objT6);
                et5 et5Var4 = (et5) objT6;
                if (i8 == i4) {
                    z8 = true;
                } else {
                    z8 = z6;
                }
                objT2 = uu5Var.T();
                if (z8) {
                    objT2 = new fxe(gt5Var6, (byte) 9);
                    uu5Var.t0(objT2);
                } else {
                    objT2 = new fxe(gt5Var6, (byte) 9);
                    uu5Var.t0(objT2);
                }
                et5 et5Var5 = (et5) objT2;
                if (i8 == i4) {
                    z9 = true;
                } else {
                    z9 = z6;
                }
                objT3 = uu5Var.T();
                if (z9) {
                    objT3 = new fxe(gt5Var6, (byte) 10);
                    uu5Var.t0(objT3);
                } else {
                    objT3 = new fxe(gt5Var6, (byte) 10);
                    uu5Var.t0(objT3);
                }
                jy1Var = jy1Var6;
                f5d.b(et5Var4, et5Var5, wv0Var2, str, str2, null, true, e5dVar3, (et5) objT3, uu5Var, ((i6 << 6) & 896) | 1572864, 32);
                uu5Var.r(z6);
            } else {
                jy1Var = jy1Var7;
                uu5Var.i0(319784285);
                uu5Var.r(z6);
            }
            if (num != null) {
                uu5Var.i0(319839837);
                int i9 = i6 & 1879048192;
                boolean z13 = i9 == i4 ? true : z6;
                Object objT7 = uu5Var.T();
                jy1 jy1Var8 = jy1Var;
                if (z13 || objT7 == jy1Var8) {
                    gt5Var5 = gt5Var;
                    objT7 = new fxe(gt5Var5, (byte) 11);
                    uu5Var.t0(objT7);
                } else {
                    gt5Var5 = gt5Var;
                }
                et5 et5Var6 = (et5) objT7;
                boolean z14 = (i9 == i4 ? true : z6) | ((i6 & 458752) == 131072 ? true : z6);
                Object objT8 = uu5Var.T();
                if (z14 || objT8 == jy1Var8) {
                    objT8 = new s7a(gt5Var5, num, (byte) 2);
                    uu5Var.t0(objT8);
                }
                jy1Var2 = jy1Var8;
                wv0Var3 = wv0Var;
                f5d.b(et5Var6, (et5) objT8, wv0Var3, null, null, null, false, null, null, uu5Var, (i6 << 6) & 896, 504);
                uu5Var.r(z6);
            } else {
                wv0Var3 = wv0Var;
                jy1Var2 = jy1Var;
                uu5Var.i0(320116605);
                uu5Var.r(z6);
            }
            if (z3) {
                uu5Var.i0(320175815);
                String strE0 = ual.e0(R.string.unhide_from_backend_title, new Object[]{e77.n(wv0Var3, uu5Var)}, uu5Var);
                String strE1 = ual.e0(R.string.unhide_from_backend_question, new Object[]{e77.n(wv0Var3, uu5Var)}, uu5Var);
                String strD0 = ual.d0(R.string.action_restore, uu5Var);
                int i10 = i6 & 1879048192;
                boolean z15 = i10 == i4 ? true : z6;
                Object objT9 = uu5Var.T();
                if (z15) {
                    jy1Var5 = jy1Var2;
                } else {
                    jy1Var5 = jy1Var2;
                    if (objT9 != jy1Var5) {
                        gt5Var4 = gt5Var;
                    }
                    et5 et5Var7 = (et5) objT9;
                    if (i10 == i4) {
                        z7 = true;
                    } else {
                        z7 = z6;
                    }
                    objT = uu5Var.T();
                    if (z7 || objT == jy1Var5) {
                        objT = new fxe(gt5Var4, (byte) 13);
                        uu5Var.t0(objT);
                    }
                    jy1Var3 = jy1Var5;
                    f5d.b(et5Var7, (et5) objT, wv0Var3, strE0, strE1, strD0, false, null, null, uu5Var, (i6 << 6) & 896, 448);
                    uu5Var.r(z6);
                }
                gt5Var4 = gt5Var;
                objT9 = new fxe(gt5Var4, (byte) 12);
                uu5Var.t0(objT9);
                et5 et5Var8 = (et5) objT9;
                if (i10 == i4) {
                    z7 = true;
                } else {
                    z7 = z6;
                }
                objT = uu5Var.T();
                if (z7) {
                    objT = new fxe(gt5Var4, (byte) 13);
                    uu5Var.t0(objT);
                } else {
                    objT = new fxe(gt5Var4, (byte) 13);
                    uu5Var.t0(objT);
                }
                jy1Var3 = jy1Var5;
                f5d.b(et5Var8, (et5) objT, wv0Var3, strE0, strE1, strD0, false, null, null, uu5Var, (i6 << 6) & 896, 448);
                uu5Var.r(z6);
            } else {
                jy1Var3 = jy1Var2;
                uu5Var.i0(320664189);
                uu5Var.r(z6);
            }
            if (z4) {
                uu5Var.i0(320708860);
                int i11 = i6 & 1879048192;
                boolean z16 = i11 == i4 ? true : z6;
                Object objT10 = uu5Var.T();
                jy1 jy1Var9 = jy1Var3;
                if (z16 || objT10 == jy1Var9) {
                    gt5Var3 = gt5Var;
                    objT10 = new fxe(gt5Var3, (byte) 14);
                    uu5Var.t0(objT10);
                } else {
                    gt5Var3 = gt5Var;
                }
                et5 et5Var9 = (et5) objT10;
                boolean z17 = i11 == i4 ? true : z6;
                Object objT11 = uu5Var.T();
                if (z17 || objT11 == jy1Var9) {
                    objT11 = new fxe(gt5Var3, (byte) 4);
                    uu5Var.t0(objT11);
                }
                jy1Var4 = jy1Var9;
                f5d.b(et5Var9, (et5) objT11, wv0Var, null, null, null, false, null, null, uu5Var, (i6 << 6) & 896, 504);
                uu5Var.r(z6);
            } else {
                jy1Var4 = jy1Var3;
                uu5Var.i0(320955837);
                uu5Var.r(z6);
            }
            if (z5) {
                uu5Var.i0(320999547);
                int i12 = i6 & 1879048192;
                boolean z18 = i12 == i4 ? true : z6;
                Object objT12 = uu5Var.T();
                jy1 jy1Var10 = jy1Var4;
                if (z18 || objT12 == jy1Var10) {
                    gt5Var2 = gt5Var;
                    objT12 = new fxe(gt5Var2, (byte) 5);
                    uu5Var.t0(objT12);
                } else {
                    gt5Var2 = gt5Var;
                }
                et5 et5Var10 = (et5) objT12;
                boolean z19 = i12 != i4 ? z6 : true;
                Object objT13 = uu5Var.T();
                byte b = 6;
                if (z19 || objT13 == jy1Var10) {
                    objT13 = new fxe(gt5Var2, b);
                    uu5Var.t0(objT13);
                }
                f5d.b(et5Var10, (et5) objT13, wv0Var, null, null, null, false, null, null, uu5Var, (i6 << 6) & 896, 504);
                uu5Var.r(z6);
            } else {
                uu5Var.i0(321247485);
                uu5Var.r(z6);
            }
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new gxe(wv0Var, i, e5dVar, z, z2, num, z3, z4, z5, gt5Var, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r31v0, types: [uu5] */
    public static final void J(final cte cteVar, final int i, final boolean z, final boolean z2, final boolean z3, final d0e d0eVar, final gt5 gt5Var, uu5 uu5Var, final int i2) {
        jy1 jy1Var;
        int i3;
        ?? r0;
        String strL;
        cteVar.getClass();
        gt5Var.getClass();
        uu5Var.k0(-1288152279);
        int i4 = i2 | (uu5Var.i(cteVar) ? 4 : 2) | (uu5Var.e(i) ? 32 : 16) | (uu5Var.h(z) ? 256 : 128) | (uu5Var.h(z2) ? 2048 : 1024) | (uu5Var.h(z3) ? 16384 : 8192) | (uu5Var.i(d0eVar) ? 131072 : 65536);
        if ((i2 & 1572864) == 0) {
            i4 |= uu5Var.i(gt5Var) ? 1048576 : 524288;
        }
        if (uu5Var.Y(i4 & 1, (599187 & i4) != 599186)) {
            jy1 jy1Var2 = a13.a;
            if (z) {
                uu5Var.i0(188697278);
                if (!z2) {
                    uu5Var.i0(-187213378);
                    uu5Var.r(false);
                    strL = "This will add all episodes of this show to history";
                } else if (i > 0) {
                    uu5Var.i0(-963740021);
                    strL = ual.V(R.plurals.mark_remaining_episodes_note, i, new Object[]{Integer.valueOf(i)}, uu5Var);
                    uu5Var.r(false);
                } else {
                    strL = cg5.l(uu5Var, -963736250, R.string.mark_remaining_episodes_note_unknown, uu5Var, false);
                }
                ea8 ea8Var = cteVar.k;
                String string = ea8Var != null ? ea8Var.toString() : null;
                int i5 = i4 & 3670016;
                boolean z4 = i5 == 1048576;
                Object objT = uu5Var.T();
                Object obj = objT;
                if (z4 || objT == jy1Var2) {
                    fxe fxeVar = new fxe(gt5Var, (byte) 17);
                    uu5Var.t0(fxeVar);
                    obj = fxeVar;
                }
                et5 et5Var = (et5) obj;
                boolean z5 = ((i4 & 7168) == 2048) | (i5 == 1048576) | ((57344 & i4) == 16384);
                Object objT2 = uu5Var.T();
                Object obj2 = objT2;
                if (z5 || objT2 == jy1Var2) {
                    dp2 dp2Var = new dp2(z2, gt5Var, z3);
                    uu5Var.t0(dp2Var);
                    obj2 = dp2Var;
                }
                jy1Var = jy1Var2;
                r0 = 0;
                i3 = 1048576;
                c2i.i(string, et5Var, (vt5) obj2, strL, true, null, uu5Var, 24576, 32);
                uu5Var.r(false);
            } else {
                jy1Var = jy1Var2;
                i3 = 1048576;
                r0 = 0;
                uu5Var.i0(189830297);
                uu5Var.r(false);
            }
            if (d0eVar != null) {
                uu5Var.i0(189898435);
                ea8 ea8Var2 = d0eVar.f;
                String string2 = ea8Var2 != null ? ea8Var2.toString() : null;
                int i6 = i4 & 3670016;
                ?? r13 = i6 == i3 ? 1 : r0;
                Object objT3 = uu5Var.T();
                Object obj3 = objT3;
                if (r13 != 0 || objT3 == jy1Var) {
                    fxe fxeVar2 = new fxe(gt5Var, (byte) 18);
                    uu5Var.t0(fxeVar2);
                    obj3 = fxeVar2;
                }
                et5 et5Var2 = (et5) obj3;
                int i7 = (i6 != i3 ? r0 : 1) | (uu5Var.i(d0eVar) ? 1 : 0);
                Object objT4 = uu5Var.T();
                Object obj4 = objT4;
                if (i7 != 0 || objT4 == jy1Var) {
                    ixe ixeVar = new ixe(gt5Var, d0eVar, (byte) r0);
                    uu5Var.t0(ixeVar);
                    obj4 = ixeVar;
                }
                vt5 vt5Var = (vt5) obj4;
                String strC = d0eVar.d;
                if (strC == null) {
                    strC = bjb.C(d0eVar.a, "Season ");
                }
                c2i.i(string2, et5Var2, vt5Var, lra.p("This will mark all episodes of ", strC, " as watched"), true, null, uu5Var, 24576, 32);
                uu5Var.r(r0);
            } else {
                uu5Var.i0(190688377);
                uu5Var.r(r0);
            }
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: jxe
                @Override // defpackage.ut5
                public final Object p(Object obj5, Object obj6) {
                    ((Integer) obj6).getClass();
                    c6e.J(cteVar, i, z, z2, z3, d0eVar, gt5Var, (uu5) obj5, nal.K(i2 | 1));
                    return woi.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:106:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:110:0x0303 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:111:0x0305 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:113:0x0309  */
    /* JADX WARN: Code duplicated, block: B:117:0x0317  */
    /* JADX WARN: Code duplicated, block: B:121:0x032c  */
    /* JADX WARN: Code duplicated, block: B:124:0x033d  */
    /* JADX WARN: Code duplicated, block: B:128:0x035c  */
    /* JADX WARN: Code duplicated, block: B:130:0x036f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:131:0x0371  */
    /* JADX WARN: Code duplicated, block: B:134:0x0385  */
    /* JADX WARN: Code duplicated, block: B:138:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:139:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:144:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:147:0x0419  */
    /* JADX WARN: Code duplicated, block: B:148:0x0429  */
    /* JADX WARN: Code duplicated, block: B:153:0x045e  */
    /* JADX WARN: Code duplicated, block: B:156:0x04c0  */
    /* JADX WARN: Code duplicated, block: B:158:0x04c6  */
    /* JADX WARN: Code duplicated, block: B:164:0x050e  */
    /* JADX WARN: Code duplicated, block: B:166:0x0514  */
    /* JADX WARN: Code duplicated, block: B:167:0x0539  */
    /* JADX WARN: Code duplicated, block: B:171:0x056c  */
    /* JADX WARN: Code duplicated, block: B:174:0x0576  */
    /* JADX WARN: Code duplicated, block: B:176:0x057a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v8 */
    public static final void K(l1f l1fVar, final et5 et5Var, final et5 et5Var2, final et5 et5Var3, final sr9 sr9Var, final et5 et5Var4, final et5 et5Var5, final boolean z, final boolean z2, final boolean z3, final boolean z4, List list, uu5 uu5Var, final int i, final int i2) {
        int i3;
        final List list2;
        l1f l1fVar2;
        uu5 uu5Var2;
        et5 et5Var6;
        Object obj;
        Object obj2;
        et5 et5Var7;
        boolean z5;
        Object objT;
        Object obj3;
        oba obaVar;
        Object objT2;
        e4a e4aVar;
        boolean zG;
        Object objT3;
        boolean zG2;
        Object objT4;
        Object objT5;
        oba obaVar2;
        ?? r1;
        uu5 uu5Var3;
        float f;
        float f2;
        id5 id5VarE0;
        uu5 uu5Var4;
        zz zzVarB;
        long j;
        boolean zG3;
        Object objT6;
        byte b;
        int iP;
        String strE0;
        float f3;
        uu5 uu5Var5 = uu5Var;
        int i4 = l1fVar.j;
        int i5 = l1fVar.k;
        oba obaVar3 = l1fVar.i;
        et5Var.getClass();
        et5Var2.getClass();
        et5Var3.getClass();
        uu5Var5.k0(-485789151);
        int i6 = i | (uu5Var5.g(l1fVar) ? 4 : 2) | (uu5Var5.i(et5Var) ? 32 : 16) | (uu5Var5.i(et5Var2) ? 256 : 128) | (uu5Var5.i(et5Var3) ? 2048 : 1024) | (uu5Var5.g(sr9Var) ? 16384 : 8192) | (uu5Var5.i(et5Var4) ? 131072 : 65536) | (uu5Var5.i(et5Var5) ? 1048576 : 524288) | (uu5Var5.h(z) ? 8388608 : 4194304) | (uu5Var5.h(z2) ? 67108864 : 33554432) | (uu5Var5.h(z3) ? 536870912 : 268435456);
        if ((i2 & 6) == 0) {
            i3 = i2 | (uu5Var5.h(z4) ? 4 : 2);
        } else {
            i3 = i2;
        }
        int i7 = i3 | (uu5Var5.g(list) ? 32 : 16);
        if (uu5Var5.Y(i6 & 1, ((306783379 & i6) == 306783378 && (i7 & 19) == 18) ? false : true)) {
            k3b k3bVarD0 = qgl.d0(0, 1, uu5Var5);
            c3a c3aVar = (c3a) k3bVarD0.q;
            sr9 sr9Var2 = (sr9) k3bVarD0.t;
            kpe kpeVarA = fpe.a(l1fVar.a, null, uu5Var5, 0, 2);
            sr9 sr9VarK = ttf.f(sr9Var, 1.0f).K(sr9Var2);
            tz6 tz6Var = (tz6) uu5Var5.k(pz6.a);
            boolean zI = uu5Var5.i(kpeVarA) | ((i6 & 112) == 32);
            Object objT7 = uu5Var5.T();
            Object obj4 = a13.a;
            if (zI || objT7 == obj4) {
                objT7 = new mk4(kpeVarA, et5Var, (byte) 11);
                uu5Var5.t0(objT7);
            }
            sr9 sr9VarG0 = leg.G0(ayc.r(sr9VarK, c3aVar, tz6Var, false, null, null, et5Var4, (et5) objT7, 444), 16.0f, 10.0f);
            ee0 ee0Var = new ee0(14.0f, true, new ds());
            qg1 qg1Var = xe8.D;
            xhd xhdVarA = uhd.a(ee0Var, qg1Var, uu5Var5, 6);
            int iHashCode = Long.hashCode(uu5Var5.U);
            scb scbVarM = uu5Var5.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var5, sr9VarG0);
            u03.d.getClass();
            uu5Var5.m0();
            boolean z6 = uu5Var5.T;
            et5 et5Var8 = ci7.l0;
            if (z6) {
                uu5Var5.l(et5Var8);
            } else {
                uu5Var5.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var5, xhdVarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var5, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var5, numValueOf);
            tl8.K(uu5Var5);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var5, sr9VarF0);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarK2 = ttf.t(pr9Var, 80.0f).K(kpeVarA.a);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode2 = Long.hashCode(uu5Var5.U);
            scb scbVarM2 = uu5Var5.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var5, sr9VarK2);
            uu5Var5.m0();
            if (uu5Var5.T) {
                uu5Var5.l(et5Var8);
            } else {
                uu5Var5.w0();
            }
            tl8.P(e00Var, uu5Var5, wa9VarC);
            tl8.P(e00Var2, uu5Var5, scbVarM2);
            tb2.x(iHashCode2, uu5Var5, e00Var3, uu5Var5);
            tl8.P(e00Var4, uu5Var5, sr9VarF1);
            f(l1fVar.f, l1fVar.c, l1fVar.b, l1fVar.a, ttf.f(pr9Var, 1.0f), uu5Var5, 24576);
            uu5 uu5Var6 = uu5Var;
            r9g.d(l1fVar.a, false, tl8.G(leg.J0(yn1.a.a(pr9Var, xe8.w), 0.0f, 0.0f, 4.0f, 0.0f, 11), 0.0f, -2.0f, 1), null, false, uu5Var6, 48, 24);
            uu5Var6.r(true);
            if (1.0f <= 0.0d) {
                h17.a("invalid weight; must be greater than zero");
            }
            xj7 xj7Var = new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
            bo2 bo2VarA = zn2.a(new ee0(6.0f, true, new ds()), xe8.G, uu5Var6, 6);
            int iHashCode3 = Long.hashCode(uu5Var6.U);
            scb scbVarM3 = uu5Var6.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var6, xj7Var);
            uu5Var6.m0();
            if (uu5Var6.T) {
                et5Var6 = et5Var8;
                uu5Var6.l(et5Var6);
            } else {
                et5Var6 = et5Var8;
                uu5Var6.w0();
            }
            tl8.P(e00Var, uu5Var6, bo2VarA);
            tl8.P(e00Var2, uu5Var6, scbVarM3);
            tb2.x(iHashCode3, uu5Var6, e00Var3, uu5Var6);
            tl8.P(e00Var4, uu5Var6, sr9VarF2);
            Context context = (Context) uu5Var6.k(st.b);
            boolean zG4 = uu5Var6.g(obaVar3 != null ? obaVar3.d : null);
            Object objT8 = uu5Var6.T();
            if (zG4) {
                obj = obj4;
            } else {
                obj = obj4;
                if (objT8 == obj) {
                }
                obj2 = obj;
                et5Var7 = et5Var6;
                R(l1fVar.c, (String) objT8, null, z3, z4, uu5Var6, ((i6 >> 18) & 7168) | ((i7 << 12) & 57344));
                if ((i6 & 29360128) == 8388608) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                objT = uu5Var6.T();
                if (z5 || objT == obj2) {
                    if (obaVar3 == null && z) {
                        obj3 = obaVar3;
                    } else {
                        obj3 = null;
                    }
                    uu5Var6.t0(obj3);
                    objT = obj3;
                }
                obaVar = (oba) objT;
                objT2 = uu5Var6.T();
                if (objT2 == obj2) {
                    objT2 = tl8.B(null);
                    uu5Var6.t0(objT2);
                }
                e4aVar = (e4a) objT2;
                zG = uu5Var6.g(obaVar);
                objT3 = uu5Var6.T();
                if (zG || objT3 == obj2) {
                    objT3 = new ghe((Object) obaVar, (Object) e4aVar, (byte) 9);
                    uu5Var6.t0(objT3);
                }
                jn4.p((et5) objT3, uu5Var6);
                if (obaVar == null) {
                    obaVar = (oba) e4aVar.getValue();
                }
                if (obaVar3 == null || obaVar != null) {
                    uu5Var6.i0(-580118309);
                    oba obaVar4 = l1fVar.i;
                    zG2 = uu5Var6.g(obaVar);
                    objT4 = uu5Var6.T();
                    if (zG2 || objT4 == obj2) {
                        objT4 = new njc(obaVar, (byte) 24);
                        uu5Var6.t0(objT4);
                    }
                    gt5 gt5Var = (gt5) objT4;
                    objT5 = uu5Var6.T();
                    if (objT5 == obj2) {
                        objT5 = new rne((byte) 22);
                        uu5Var6.t0(objT5);
                    }
                    final oba obaVar5 = obaVar;
                    obaVar2 = obaVar5;
                    r1 = 0;
                    rn3.b(obaVar4, null, gt5Var, null, "nextEpisode", (gt5) objT5, ul8.N(-1806642937, new wt5() { // from class: m1f
                        @Override // defpackage.wt5
                        public final Object n(Object obj5, Object obj6, Object obj7, Object obj8) {
                            int i8;
                            m00 m00Var = (m00) obj5;
                            oba obaVar6 = (oba) obj6;
                            uu5 uu5Var7 = (uu5) obj7;
                            int iIntValue = ((Integer) obj8).intValue();
                            m00Var.getClass();
                            if ((iIntValue & 6) == 0) {
                                i8 = ((iIntValue & 8) == 0 ? uu5Var7.g(m00Var) : uu5Var7.i(m00Var) ? 4 : 2) | iIntValue;
                            } else {
                                i8 = iIntValue;
                            }
                            if ((iIntValue & 48) == 0) {
                                i8 |= uu5Var7.g(obaVar6) ? 32 : 16;
                            }
                            if (!uu5Var7.Y(i8 & 1, (i8 & 147) != 146)) {
                                uu5Var7.b0();
                            } else if (obaVar6 != null) {
                                uu5Var7.i0(-1464471683);
                                oba obaVar7 = obaVar5;
                                c6e.b(obaVar6, et5Var2, et5Var3, null, et5Var5, (obaVar7 != null && obaVar6.a == obaVar7.a && obaVar6.b == obaVar7.b) || m00Var.a.a().c.getValue() == kr4.u, z, z2, uu5Var7, (i8 >> 3) & 14);
                                uu5Var7.r(false);
                            } else {
                                uu5Var7.i0(-1463704805);
                                uu5Var7.r(false);
                            }
                            return woi.a;
                        }
                    }, uu5Var6), uu5Var, 1794048, 10);
                    uu5 uu5Var7 = uu5Var;
                    uu5Var7.r(false);
                    uu5Var3 = uu5Var7;
                } else {
                    uu5Var6.i0(-578709049);
                    uu5Var6.r(false);
                    obaVar2 = obaVar;
                    r1 = 0;
                    uu5Var3 = uu5Var6;
                }
                ayc.k(uu5Var3, ttf.h(pr9Var, 2.0f));
                if (i5 > 0) {
                    f = i4 / i5;
                } else {
                    f = 0.0f;
                }
                if (obaVar2 == null && l1fVar.v()) {
                    sh3 sh3Var = et9.a;
                    id5VarE0 = ayc.o0(400, r1, nl4.a(), 2);
                    f2 = 1.0f;
                } else {
                    f2 = 1.0f;
                    id5VarE0 = ayc.e0(1.0f, 1500.0f, null, 4);
                }
                float f4 = f2;
                uu5Var4 = uu5Var3;
                zzVarB = b00.b(f, id5VarE0, "watchProgress", null, uu5Var4, 3072, 20);
                if (l1fVar.v()) {
                    uu5Var4.i0(-578036163);
                    j = akd.n(uu5Var4).j;
                    uu5Var4.r(r1);
                } else {
                    uu5Var4.i0(-577956834);
                    j = akd.n(uu5Var4).a;
                    uu5Var4.r(r1);
                }
                zz zzVarA = lsf.a(j, pp6.z(), "watchProgressColor", uu5Var4, 384, 8);
                zG3 = uu5Var4.g(zzVarB);
                objT6 = uu5Var4.T();
                b = 14;
                if (zG3 || objT6 == obj2) {
                    objT6 = new e6(zzVarB, b);
                    uu5Var4.t0(objT6);
                }
                r4c.c((et5) objT6, dtk.g(ttf.h(ttf.f(pr9Var, f4), 4.0f), khd.b(2.0f)), ((wl2) zzVarA.getValue()).a, akd.n(uu5Var4).r, 1, 0.0f, null, uu5Var, 0, 96);
                xhd xhdVarA2 = uhd.a(jn4.a, qg1Var, uu5Var, 48);
                int iHashCode4 = Long.hashCode(uu5Var.U);
                scb scbVarM4 = uu5Var.m();
                sr9 sr9VarF3 = v7h.f0(uu5Var, pr9Var);
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(et5Var7);
                } else {
                    uu5Var.w0();
                }
                tl8.P(e00Var, uu5Var, xhdVarA2);
                tl8.P(e00Var2, uu5Var, scbVarM4);
                tb2.x(iHashCode4, uu5Var, e00Var3, uu5Var);
                tl8.P(e00Var4, uu5Var, sr9VarF3);
                iP = l1fVar.p();
                l1fVar2 = l1fVar;
                int i8 = l1fVar2.A;
                if (iP <= 0 && i8 > 0) {
                    uu5Var.i0(1979454780);
                    strE0 = ual.e0(R.string.episode_progress_to_watch_and_air, new Object[]{Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(l1fVar2.p()), Integer.valueOf(i8)}, uu5Var);
                    uu5Var.r(r1);
                } else if (l1fVar2.p() > 0) {
                    uu5Var.i0(1979462962);
                    strE0 = ual.e0(R.string.episode_progress_to_watch, new Object[]{Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(l1fVar2.p())}, uu5Var);
                    uu5Var.r(r1);
                } else {
                    uu5Var.i0(1979469093);
                    strE0 = ual.e0(R.string.episode_progress, new Object[]{Integer.valueOf(i4), Integer.valueOf(i5)}, uu5Var);
                    uu5Var.r(r1);
                }
                String str = strE0;
                t5h t5hVar = akd.o(uu5Var).o;
                long j2 = akd.n(uu5Var).s;
                if (1.0f <= 0.0d) {
                    h17.a("invalid weight; must be greater than zero");
                }
                if (1.0f > Float.MAX_VALUE) {
                    f3 = Float.MAX_VALUE;
                } else {
                    f3 = 1.0f;
                }
                r4h.b(str, new xj7(f3, true), j2, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var, 0, 0, 131064);
                uu5 uu5Var8 = uu5Var;
                list2 = list;
                aab.x(list2, null, uu5Var8, (i7 >> 3) & 14);
                lra.x(uu5Var8, true, true, true);
                uu5Var2 = uu5Var8;
            }
            objT8 = u6e.L(context, obaVar3 != null ? obaVar3.d : null);
            uu5Var6.t0(objT8);
            obj2 = obj;
            et5Var7 = et5Var6;
            R(l1fVar.c, (String) objT8, null, z3, z4, uu5Var6, ((i6 >> 18) & 7168) | ((i7 << 12) & 57344));
            if ((i6 & 29360128) == 8388608) {
                z5 = true;
            } else {
                z5 = false;
            }
            objT = uu5Var6.T();
            if (z5) {
                if (obaVar3 == null) {
                    obj3 = null;
                } else {
                    obj3 = null;
                }
                uu5Var6.t0(obj3);
                objT = obj3;
            } else {
                if (obaVar3 == null) {
                    obj3 = null;
                } else {
                    obj3 = null;
                }
                uu5Var6.t0(obj3);
                objT = obj3;
            }
            obaVar = (oba) objT;
            objT2 = uu5Var6.T();
            if (objT2 == obj2) {
                objT2 = tl8.B(null);
                uu5Var6.t0(objT2);
            }
            e4aVar = (e4a) objT2;
            zG = uu5Var6.g(obaVar);
            objT3 = uu5Var6.T();
            if (zG) {
                objT3 = new ghe((Object) obaVar, (Object) e4aVar, (byte) 9);
                uu5Var6.t0(objT3);
            } else {
                objT3 = new ghe((Object) obaVar, (Object) e4aVar, (byte) 9);
                uu5Var6.t0(objT3);
            }
            jn4.p((et5) objT3, uu5Var6);
            if (obaVar == null) {
                obaVar = (oba) e4aVar.getValue();
            }
            if (obaVar3 == null) {
                uu5Var6.i0(-580118309);
                oba obaVar6 = l1fVar.i;
                zG2 = uu5Var6.g(obaVar);
                objT4 = uu5Var6.T();
                if (zG2) {
                    objT4 = new njc(obaVar, (byte) 24);
                    uu5Var6.t0(objT4);
                } else {
                    objT4 = new njc(obaVar, (byte) 24);
                    uu5Var6.t0(objT4);
                }
                gt5 gt5Var2 = (gt5) objT4;
                objT5 = uu5Var6.T();
                if (objT5 == obj2) {
                    objT5 = new rne((byte) 22);
                    uu5Var6.t0(objT5);
                }
                final oba obaVar7 = obaVar;
                obaVar2 = obaVar7;
                r1 = 0;
                rn3.b(obaVar6, null, gt5Var2, null, "nextEpisode", (gt5) objT5, ul8.N(-1806642937, new wt5() { // from class: m1f
                    @Override // defpackage.wt5
                    public final Object n(Object obj5, Object obj6, Object obj7, Object obj8) {
                        int i9;
                        m00 m00Var = (m00) obj5;
                        oba obaVar8 = (oba) obj6;
                        uu5 uu5Var9 = (uu5) obj7;
                        int iIntValue = ((Integer) obj8).intValue();
                        m00Var.getClass();
                        if ((iIntValue & 6) == 0) {
                            i9 = ((iIntValue & 8) == 0 ? uu5Var9.g(m00Var) : uu5Var9.i(m00Var) ? 4 : 2) | iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        if ((iIntValue & 48) == 0) {
                            i9 |= uu5Var9.g(obaVar8) ? 32 : 16;
                        }
                        if (!uu5Var9.Y(i9 & 1, (i9 & 147) != 146)) {
                            uu5Var9.b0();
                        } else if (obaVar8 != null) {
                            uu5Var9.i0(-1464471683);
                            oba obaVar9 = obaVar7;
                            c6e.b(obaVar8, et5Var2, et5Var3, null, et5Var5, (obaVar9 != null && obaVar8.a == obaVar9.a && obaVar8.b == obaVar9.b) || m00Var.a.a().c.getValue() == kr4.u, z, z2, uu5Var9, (i9 >> 3) & 14);
                            uu5Var9.r(false);
                        } else {
                            uu5Var9.i0(-1463704805);
                            uu5Var9.r(false);
                        }
                        return woi.a;
                    }
                }, uu5Var6), uu5Var, 1794048, 10);
                uu5 uu5Var9 = uu5Var;
                uu5Var9.r(false);
                uu5Var3 = uu5Var9;
            } else {
                uu5Var6.i0(-580118309);
                oba obaVar8 = l1fVar.i;
                zG2 = uu5Var6.g(obaVar);
                objT4 = uu5Var6.T();
                if (zG2) {
                    objT4 = new njc(obaVar, (byte) 24);
                    uu5Var6.t0(objT4);
                } else {
                    objT4 = new njc(obaVar, (byte) 24);
                    uu5Var6.t0(objT4);
                }
                gt5 gt5Var3 = (gt5) objT4;
                objT5 = uu5Var6.T();
                if (objT5 == obj2) {
                    objT5 = new rne((byte) 22);
                    uu5Var6.t0(objT5);
                }
                final oba obaVar9 = obaVar;
                obaVar2 = obaVar9;
                r1 = 0;
                rn3.b(obaVar8, null, gt5Var3, null, "nextEpisode", (gt5) objT5, ul8.N(-1806642937, new wt5() { // from class: m1f
                    @Override // defpackage.wt5
                    public final Object n(Object obj5, Object obj6, Object obj7, Object obj8) {
                        int i9;
                        m00 m00Var = (m00) obj5;
                        oba obaVar10 = (oba) obj6;
                        uu5 uu5Var10 = (uu5) obj7;
                        int iIntValue = ((Integer) obj8).intValue();
                        m00Var.getClass();
                        if ((iIntValue & 6) == 0) {
                            i9 = ((iIntValue & 8) == 0 ? uu5Var10.g(m00Var) : uu5Var10.i(m00Var) ? 4 : 2) | iIntValue;
                        } else {
                            i9 = iIntValue;
                        }
                        if ((iIntValue & 48) == 0) {
                            i9 |= uu5Var10.g(obaVar10) ? 32 : 16;
                        }
                        if (!uu5Var10.Y(i9 & 1, (i9 & 147) != 146)) {
                            uu5Var10.b0();
                        } else if (obaVar10 != null) {
                            uu5Var10.i0(-1464471683);
                            oba obaVar11 = obaVar9;
                            c6e.b(obaVar10, et5Var2, et5Var3, null, et5Var5, (obaVar11 != null && obaVar10.a == obaVar11.a && obaVar10.b == obaVar11.b) || m00Var.a.a().c.getValue() == kr4.u, z, z2, uu5Var10, (i9 >> 3) & 14);
                            uu5Var10.r(false);
                        } else {
                            uu5Var10.i0(-1463704805);
                            uu5Var10.r(false);
                        }
                        return woi.a;
                    }
                }, uu5Var6), uu5Var, 1794048, 10);
                uu5 uu5Var10 = uu5Var;
                uu5Var10.r(false);
                uu5Var3 = uu5Var10;
            }
            ayc.k(uu5Var3, ttf.h(pr9Var, 2.0f));
            if (i5 > 0) {
                f = i4 / i5;
            } else {
                f = 0.0f;
            }
            if (obaVar2 == null) {
                f2 = 1.0f;
                id5VarE0 = ayc.e0(1.0f, 1500.0f, null, 4);
            } else {
                f2 = 1.0f;
                id5VarE0 = ayc.e0(1.0f, 1500.0f, null, 4);
            }
            float f5 = f2;
            uu5Var4 = uu5Var3;
            zzVarB = b00.b(f, id5VarE0, "watchProgress", null, uu5Var4, 3072, 20);
            if (l1fVar.v()) {
                uu5Var4.i0(-578036163);
                j = akd.n(uu5Var4).j;
                uu5Var4.r(r1);
            } else {
                uu5Var4.i0(-577956834);
                j = akd.n(uu5Var4).a;
                uu5Var4.r(r1);
            }
            zz zzVarA2 = lsf.a(j, pp6.z(), "watchProgressColor", uu5Var4, 384, 8);
            zG3 = uu5Var4.g(zzVarB);
            objT6 = uu5Var4.T();
            b = 14;
            if (zG3) {
                objT6 = new e6(zzVarB, b);
                uu5Var4.t0(objT6);
            } else {
                objT6 = new e6(zzVarB, b);
                uu5Var4.t0(objT6);
            }
            r4c.c((et5) objT6, dtk.g(ttf.h(ttf.f(pr9Var, f5), 4.0f), khd.b(2.0f)), ((wl2) zzVarA2.getValue()).a, akd.n(uu5Var4).r, 1, 0.0f, null, uu5Var, 0, 96);
            xhd xhdVarA3 = uhd.a(jn4.a, qg1Var, uu5Var, 48);
            int iHashCode5 = Long.hashCode(uu5Var.U);
            scb scbVarM5 = uu5Var.m();
            sr9 sr9VarF4 = v7h.f0(uu5Var, pr9Var);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(et5Var7);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, xhdVarA3);
            tl8.P(e00Var2, uu5Var, scbVarM5);
            tb2.x(iHashCode5, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF4);
            iP = l1fVar.p();
            l1fVar2 = l1fVar;
            int i9 = l1fVar2.A;
            if (iP <= 0) {
                if (l1fVar2.p() > 0) {
                    uu5Var.i0(1979462962);
                    strE0 = ual.e0(R.string.episode_progress_to_watch, new Object[]{Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(l1fVar2.p())}, uu5Var);
                    uu5Var.r(r1);
                } else {
                    uu5Var.i0(1979469093);
                    strE0 = ual.e0(R.string.episode_progress, new Object[]{Integer.valueOf(i4), Integer.valueOf(i5)}, uu5Var);
                    uu5Var.r(r1);
                }
            } else if (l1fVar2.p() > 0) {
                uu5Var.i0(1979462962);
                strE0 = ual.e0(R.string.episode_progress_to_watch, new Object[]{Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(l1fVar2.p())}, uu5Var);
                uu5Var.r(r1);
            } else {
                uu5Var.i0(1979469093);
                strE0 = ual.e0(R.string.episode_progress, new Object[]{Integer.valueOf(i4), Integer.valueOf(i5)}, uu5Var);
                uu5Var.r(r1);
            }
            String str2 = strE0;
            t5h t5hVar2 = akd.o(uu5Var).o;
            long j3 = akd.n(uu5Var).s;
            if (1.0f <= 0.0d) {
                h17.a("invalid weight; must be greater than zero");
            }
            if (1.0f > Float.MAX_VALUE) {
                f3 = Float.MAX_VALUE;
            } else {
                f3 = 1.0f;
            }
            r4h.b(str2, new xj7(f3, true), j3, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar2, uu5Var, 0, 0, 131064);
            uu5 uu5Var11 = uu5Var;
            list2 = list;
            aab.x(list2, null, uu5Var11, (i7 >> 3) & 14);
            lra.x(uu5Var11, true, true, true);
            uu5Var2 = uu5Var11;
        } else {
            list2 = list;
            l1fVar2 = l1fVar;
            uu5Var5.b0();
            uu5Var2 = uu5Var5;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            final l1f l1fVar3 = l1fVar2;
            f0dVarW.d = new ut5(et5Var, et5Var2, et5Var3, sr9Var, et5Var4, et5Var5, z, z2, z3, z4, list2, i, i2) { // from class: n1f
                public final /* synthetic */ boolean A;
                public final /* synthetic */ boolean B;
                public final /* synthetic */ boolean C;
                public final /* synthetic */ List D;
                public final /* synthetic */ byte E;
                public final /* synthetic */ et5 t;
                public final /* synthetic */ et5 u;
                public final /* synthetic */ et5 v;
                public final /* synthetic */ sr9 w;
                public final /* synthetic */ et5 x;
                public final /* synthetic */ et5 y;
                public final /* synthetic */ boolean z;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.E = i2;
                }

                @Override // defpackage.ut5
                public final Object p(Object obj5, Object obj6) {
                    ((Integer) obj6).getClass();
                    int iK = nal.K(1);
                    int iK2 = nal.K(this.E);
                    c6e.K(this.q, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, (uu5) obj5, iK, iK2);
                    return woi.a;
                }
            };
        }
    }

    public static final void L(sr9 sr9Var, cz2 cz2Var, uu5 uu5Var, int i) {
        uu5Var.k0(-1854833411);
        byte b = 4;
        int i2 = (uu5Var.g(sr9Var) ? 4 : 2) | i;
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                objT = ou.j;
                uu5Var.t0(objT);
            }
            wa9 wa9Var = (wa9) objT;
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
            tl8.P(akd.y, uu5Var, wa9Var);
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
            f0dVarW.d = new km(sr9Var, cz2Var, i, b);
        }
    }

    public static final void M(sr9 sr9Var, float f, cz2 cz2Var, uu5 uu5Var, int i) {
        uu5Var.k0(2041406825);
        int i2 = (uu5Var.g(sr9Var) ? 4 : 2) | i | 48;
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            x5e x5eVar = x5e.a;
            sr9 sr9VarZ = lyb.z(ttf.b(s6e.Y(sr9Var), 0.0f, 40.0f, 1), y67.q);
            xhd xhdVarA = uhd.a(new ee0(-1.0f, true, new ds()), xe8.E, uu5Var, 48);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarZ);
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
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                objT = new asf();
                uu5Var.t0(objT);
            }
            cz2Var.g((asf) objT, uu5Var, 54);
            uu5Var.r(true);
            f = 1.0f;
        } else {
            uu5Var.b0();
        }
        float f2 = f;
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new y5e(sr9Var, f2, cz2Var, i, (byte) 0);
        }
    }

    public static final void N(zr7 zr7Var, et5 et5Var, et5 et5Var2, uu5 uu5Var, int i) {
        jw6 jw6VarZ;
        zr7Var.getClass();
        et5Var.getClass();
        et5Var2.getClass();
        uu5Var.k0(-6209924);
        int i2 = i | (uu5Var.g(zr7Var) ? 4 : 2) | (uu5Var.i(et5Var) ? 32 : 16) | (uu5Var.i(et5Var2) ? 256 : 128);
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            if (zr7Var instanceof wr7) {
                uu5Var.i0(-1672763474);
                wr7 wr7Var = (wr7) zr7Var;
                String str = wr7Var.c;
                Integer num = wr7Var.d;
                h7e.C(str, num != null ? String.valueOf(num.intValue()) : null, wr7Var.f, wr7Var.e, wj7.G(), ual.d0(R.string.search_suggestion_icon_movie, uu5Var), et5Var, et5Var2, null, wr7Var.a, uu5Var, (i2 << 15) & 33030144);
                uu5Var.r(false);
            } else if (zr7Var instanceof yr7) {
                uu5Var.i0(-1672747011);
                yr7 yr7Var = (yr7) zr7Var;
                boolean z = yr7Var.i;
                String str2 = yr7Var.c;
                String str3 = yr7Var.e;
                Integer num2 = yr7Var.d;
                String strR0 = ql2.R0(ze0.M0(new String[]{str3, num2 != null ? String.valueOf(num2.intValue()) : null}), " · ", null, null, null, 62);
                String str4 = strR0.length() != 0 ? strR0 : null;
                String str5 = yr7Var.g;
                int i3 = R.string.search_suggestion_icon_movie;
                String str6 = yr7Var.f;
                if (z) {
                    jw6VarZ = wj7.G();
                } else {
                    jw6VarZ = rqh.z();
                    i3 = R.string.search_suggestion_icon_show;
                }
                h7e.C(str2, str4, str5, str6, jw6VarZ, ual.d0(i3, uu5Var), et5Var, et5Var2, null, yr7Var.a, uu5Var, (i2 << 15) & 33030144);
                uu5Var.r(false);
            } else if (zr7Var instanceof xr7) {
                uu5Var.i0(-1672720509);
                xr7 xr7Var = (xr7) zr7Var;
                String str7 = xr7Var.b;
                ArrayList arrayList = xr7Var.d;
                ArrayList arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
                int size = arrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj = arrayList.get(i4);
                    i4++;
                    arrayList2.add(new rqb(null, null, (String) obj, null));
                }
                yg7.f(392 | (i2 & 112), 8, et5Var, null, uu5Var, new qw7(str7, arrayList2, false, null, ez1.H(xr7Var.c, 0, uu5Var), null, null, 0, null, null, 2012), null);
                uu5Var.r(false);
            } else {
                if (!(zr7Var instanceof vr7)) {
                    throw q8k.g(-1672763575, uu5Var, false);
                }
                uu5Var.i0(-1672707595);
                vr7 vr7Var = (vr7) zr7Var;
                String str8 = vr7Var.b;
                List list = vr7Var.e;
                ArrayList arrayList3 = new ArrayList(rl2.t0(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList3.add(new rqb(null, null, (String) it.next(), null));
                }
                yg7.f(392 | (i2 & 112), 8, et5Var, null, uu5Var, new qw7(str8, arrayList3, false, vr7Var.c, ez1.H(vr7Var.d, 0, uu5Var), null, null, 0, null, null, 1996), null);
                uu5Var.r(false);
            }
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ybg((Object) zr7Var, et5Var, (Object) et5Var2, i, (byte) 1);
        }
    }

    public static final void O(cte cteVar, final boolean z, final boolean z2, final Integer num, final boolean z3, final boolean z4, final y6j y6jVar, final String str, final boolean z5, final et5 et5Var, final et5 et5Var2, final et5 et5Var3, final et5 et5Var4, final et5 et5Var5, final et5 et5Var6, final et5 et5Var7, final et5 et5Var8, final et5 et5Var9, final fme fmeVar, final et5 et5Var10, final et5 et5Var11, final boolean z6, final et5 et5Var12, final et5 et5Var13, final boolean z7, final int i, final boolean z8, final et5 et5Var14, final boolean z9, final boolean z10, final et5 et5Var15, final boolean z11, final et5 et5Var16, final boolean z12, final et5 et5Var17, final boolean z13, final List list, final boolean z14, final boolean z15, final boolean z16, final wt5 wt5Var, uu5 uu5Var, final int i2) {
        uu5 uu5Var2;
        cte cteVar2;
        ish hshVar;
        String str2;
        uu5Var.k0(-1808517275);
        int i3 = i2 | (uu5Var.i(cteVar) ? 4 : 2) | (uu5Var.h(z) ? 32 : 16) | (uu5Var.h(z2) ? 256 : 128) | (uu5Var.g(num) ? 2048 : 1024) | (uu5Var.h(z3) ? 16384 : 8192) | (uu5Var.h(z4) ? 131072 : 65536) | (uu5Var.g(y6jVar) ? 1048576 : 524288) | (uu5Var.g(str) ? 8388608 : 4194304) | (uu5Var.h(z5) ? 67108864 : 33554432) | (uu5Var.i(et5Var) ? 536870912 : 268435456);
        int i4 = (uu5Var.i(et5Var2) ? 4 : 2) | (uu5Var.i(et5Var3) ? 32 : 16) | (uu5Var.i(et5Var4) ? 256 : 128) | (uu5Var.i(et5Var5) ? 2048 : 1024) | (uu5Var.i(et5Var6) ? 16384 : 8192) | (uu5Var.i(et5Var7) ? 131072 : 65536) | (uu5Var.i(et5Var8) ? 1048576 : 524288) | (uu5Var.i(et5Var9) ? 8388608 : 4194304) | (uu5Var.i(fmeVar) ? 67108864 : 33554432) | (uu5Var.i(et5Var10) ? 536870912 : 268435456);
        int i5 = (uu5Var.i(et5Var11) ? 4 : 2) | (uu5Var.h(z6) ? 32 : 16) | (uu5Var.i(et5Var12) ? 256 : 128) | (uu5Var.i(et5Var13) ? 2048 : 1024) | (uu5Var.h(z7) ? 16384 : 8192) | (uu5Var.e(i) ? 131072 : 65536) | (uu5Var.h(z8) ? 1048576 : 524288) | (uu5Var.i(et5Var14) ? 8388608 : 4194304) | (uu5Var.h(z9) ? 67108864 : 33554432) | (uu5Var.h(z10) ? 536870912 : 268435456);
        int i6 = (uu5Var.i(et5Var15) ? 4 : 2) | (uu5Var.h(z11) ? 32 : 16) | (uu5Var.i(et5Var16) ? 256 : 128) | (uu5Var.h(z12) ? 2048 : 1024) | (uu5Var.i(et5Var17) ? 16384 : 8192) | (uu5Var.h(z13) ? 131072 : 65536) | (uu5Var.g(list) ? 1048576 : 524288) | (uu5Var.h(z14) ? 8388608 : 4194304) | (uu5Var.h(z15) ? 67108864 : 33554432) | (uu5Var.h(z16) ? 536870912 : 268435456);
        int i7 = uu5Var.g(wt5Var) ? 4 : 2;
        if (uu5Var.Y(i3 & 1, ((i3 & 306783379) == 306783378 && (i4 & 306783379) == 306783378 && (i5 & 306783379) == 306783378 && (i6 & 306783379) == 306783378 && (i7 & 3) == 2) ? false : true)) {
            uu5Var.d0();
            if ((i2 & 1) != 0 && !uu5Var.D()) {
                uu5Var.b0();
            }
            uu5Var.s();
            pr9 pr9Var = pr9.q;
            sr9 sr9VarJ0 = leg.J0(leg.J0(ttf.d(pr9Var, 1.0f), 16.0f, 0.0f, 16.0f, 16.0f, 2), 0.0f, z ? 16.0f : 0.0f, 0.0f, 0.0f, 13);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarJ0);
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
            if (!y6jVar.d) {
                hshVar = fsh.a;
            } else if (z5) {
                hshVar = esh.a;
            } else if (z4) {
                hshVar = new gsh(str, i);
            } else if (z3) {
                hshVar = new hsh(str, i);
            } else {
                hshVar = z2 ? dsh.a : csh.a;
            }
            ish ishVar = hshVar;
            String strX = m20.x(2, uu5Var, str);
            boolean z17 = y6jVar.a;
            Float f = y6jVar.b;
            if (f == null) {
                uu5Var.i0(-1613039762);
                uu5Var.r(false);
                str2 = null;
            } else {
                uu5Var.i0(-1613039761);
                String strU = m20.u(y6jVar.c, uu5Var);
                uu5Var.r(false);
                str2 = strU;
            }
            int i8 = i4 << 3;
            int i9 = 8 | (i8 & 896) | (i8 & 7168) | (i4 & 57344) | ((i3 >> 12) & 458752) | ((i4 << 18) & 3670016) | ((i4 << 12) & 29360128) | ((i5 << 3) & 234881024) | ((i5 << 9) & 1879048192);
            int i10 = i5 >> 24;
            m20.c(ishVar, strX, et5Var3, et5Var4, et5Var6, et5Var, et5Var2, et5Var5, et5Var14, z8, z9, z10, et5Var15, z17, et5Var7, f, str2, false, null, uu5Var, i9, (i10 & 14) | 12582912 | (i10 & 112) | ((i6 << 6) & 896) | ((i4 >> 3) & 57344), 262144);
            int i11 = i6 >> 18;
            G(cteVar, z14, z15, z16, wt5Var, null, uu5Var, (i3 & 14) | 196608 | (i11 & 112) | (i11 & 896) | (i11 & 7168) | ((i7 << 12) & 57344));
            uu5Var2 = uu5Var;
            cteVar2 = cteVar;
            ayc.k(uu5Var2, ttf.h(pr9Var, 16.0f));
            int i12 = i6 << 9;
            int i13 = i4 >> 18;
            m20.d(num, z7, null, false, z11, et5Var16, z12, et5Var17, et5Var8, et5Var13, et5Var11, et5Var9, fmeVar, et5Var10, et5Var12, z6, z13, cteVar2.K, null, list, uu5Var2, ((i3 >> 9) & 14) | ((i5 >> 9) & 112) | (i12 & 57344) | (i12 & 458752) | (i12 & 3670016) | (i12 & 29360128) | ((i4 << 6) & 234881024) | ((i5 << 18) & 1879048192), (i5 & 14) | (i13 & 112) | (i13 & 896) | (i13 & 7168) | ((i5 << 6) & 57344) | ((i5 << 12) & 458752) | ((i6 << 3) & 3670016) | (i12 & 1879048192), 262156);
            String str3 = cteVar2.d;
            if (str3 == null || xcg.X0(str3)) {
                str3 = null;
            }
            if (str3 == null) {
                uu5Var2.i0(-1611713706);
                uu5Var2.r(false);
            } else {
                bvc.p(20.0f, -1611713705, uu5Var2, uu5Var2, pr9Var);
                String strD0 = ual.d0(R.string.synopsis, uu5Var2);
                zk4 zk4Var = sl8.a;
                r4h.b(strD0, null, ((pl8) uu5Var2.k(zk4Var)).a.q, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.h, uu5Var2, 1572864, 0, 131002);
                ayc.k(uu5Var2, ttf.h(pr9Var, 12.0f));
                dr4.e(str3, null, 0, uu5Var2, 0, 6);
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
        } else {
            uu5Var2 = uu5Var;
            cteVar2 = cteVar;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            final cte cteVar3 = cteVar2;
            f0dVarW.d = new ut5(z, z2, num, z3, z4, y6jVar, str, z5, et5Var, et5Var2, et5Var3, et5Var4, et5Var5, et5Var6, et5Var7, et5Var8, et5Var9, fmeVar, et5Var10, et5Var11, z6, et5Var12, et5Var13, z7, i, z8, et5Var14, z9, z10, et5Var15, z11, et5Var16, z12, et5Var17, z13, list, z14, z15, z16, wt5Var, i2) { // from class: vwe
                public final /* synthetic */ boolean A;
                public final /* synthetic */ et5 B;
                public final /* synthetic */ et5 C;
                public final /* synthetic */ et5 D;
                public final /* synthetic */ et5 E;
                public final /* synthetic */ et5 F;
                public final /* synthetic */ et5 G;
                public final /* synthetic */ et5 H;
                public final /* synthetic */ et5 I;
                public final /* synthetic */ et5 J;
                public final /* synthetic */ fme K;
                public final /* synthetic */ et5 L;
                public final /* synthetic */ et5 M;
                public final /* synthetic */ boolean N;
                public final /* synthetic */ et5 O;
                public final /* synthetic */ et5 P;
                public final /* synthetic */ boolean Q;
                public final /* synthetic */ int R;
                public final /* synthetic */ boolean S;
                public final /* synthetic */ et5 T;
                public final /* synthetic */ boolean U;
                public final /* synthetic */ boolean V;
                public final /* synthetic */ et5 W;
                public final /* synthetic */ boolean X;
                public final /* synthetic */ et5 Y;
                public final /* synthetic */ boolean Z;
                public final /* synthetic */ et5 a0;
                public final /* synthetic */ boolean b0;
                public final /* synthetic */ List c0;
                public final /* synthetic */ boolean d0;
                public final /* synthetic */ boolean e0;
                public final /* synthetic */ boolean f0;
                public final /* synthetic */ wt5 g0;
                public final /* synthetic */ boolean t;
                public final /* synthetic */ boolean u;
                public final /* synthetic */ Integer v;
                public final /* synthetic */ boolean w;
                public final /* synthetic */ boolean x;
                public final /* synthetic */ y6j y;
                public final /* synthetic */ String z;

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(1);
                    c6e.O(this.q, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, this.I, this.J, this.K, this.L, this.M, this.N, this.O, this.P, this.Q, this.R, this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, (uu5) obj, iK);
                    return woi.a;
                }
            };
        }
    }

    public static final void P(final String str, final boolean z, final et5 et5Var, final long j, final long j2, final t5h t5hVar, final gt5 gt5Var, uu5 uu5Var, final int i) {
        int i2;
        uu5Var.k0(-1890450001);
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
            i2 |= uu5Var.f(j) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= uu5Var.f(j2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= uu5Var.g(t5hVar) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= uu5Var.i(gt5Var) ? 1048576 : 524288;
        }
        int i3 = i2;
        if (uu5Var.Y(i3 & 1, (i3 & 599187) != 599186)) {
            zz zzVarB = b00.b(z ? 1.0f : 0.0f, ayc.o0(150, 0, null, 6), "tab", null, uu5Var, 3072, 20);
            sr9 sr9VarX = ttf.x(leg.H0(ttf.j(u6e.i0(pr9.q, z, false, new hgd(4), et5Var, 10), 48.0f, 0.0f, 2), 12.0f, 0.0f, 2), 3);
            boolean z2 = (i3 & 3670016) == 1048576;
            Object objT = uu5Var.T();
            if (z2 || objT == a13.a) {
                objT = new n9c(gt5Var, (byte) 25);
                uu5Var.t0(objT);
            }
            r4h.b(str, f81.o(sr9VarX, (gt5) objT), rn3.G(j2, j, ((Number) zzVarB.getValue()).floatValue()), null, 0L, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, t5hVar, uu5Var, i3 & 14, ((i3 << 6) & 29360128) | 24576, 114680);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: w5h
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    c6e.P(str, z, et5Var, j, j2, t5hVar, gt5Var, (uu5) obj, nal.K(i | 1));
                    return woi.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x023a  */
    /* JADX WARN: Code duplicated, block: B:103:0x023d  */
    /* JADX WARN: Code duplicated, block: B:107:0x024c  */
    /* JADX WARN: Code duplicated, block: B:111:0x026d  */
    /* JADX WARN: Code duplicated, block: B:116:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:119:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:122:0x0295 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:125:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x0080  */
    /* JADX WARN: Code duplicated, block: B:36:0x0082  */
    /* JADX WARN: Code duplicated, block: B:39:0x008b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x008d  */
    /* JADX WARN: Code duplicated, block: B:41:0x0090  */
    /* JADX WARN: Code duplicated, block: B:44:0x009a  */
    /* JADX WARN: Code duplicated, block: B:45:0x009c  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:59:0x0109  */
    /* JADX WARN: Code duplicated, block: B:60:0x010b  */
    /* JADX WARN: Code duplicated, block: B:65:0x0124  */
    /* JADX WARN: Code duplicated, block: B:68:0x016c  */
    /* JADX WARN: Code duplicated, block: B:69:0x0172  */
    /* JADX WARN: Code duplicated, block: B:72:0x017a  */
    /* JADX WARN: Code duplicated, block: B:73:0x017c  */
    /* JADX WARN: Code duplicated, block: B:76:0x0183  */
    /* JADX WARN: Code duplicated, block: B:77:0x0185  */
    /* JADX WARN: Code duplicated, block: B:80:0x0197  */
    /* JADX WARN: Code duplicated, block: B:81:0x0199  */
    /* JADX WARN: Code duplicated, block: B:86:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:89:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:90:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:94:0x0224  */
    /* JADX WARN: Code duplicated, block: B:96:0x022c  */
    /* JADX WARN: Code duplicated, block: B:98:0x0230  */
    /* JADX WARN: Code duplicated, block: B:99:0x0233  */
    public static final void Q(final mx6 mx6Var, int i, final gt5 gt5Var, final long j, final long j2, sr9 sr9Var, boolean z, uu5 uu5Var, final int i2, final int i3) {
        boolean z2;
        boolean z3;
        sr9 sr9Var2;
        final boolean z4;
        f0d f0dVarW;
        boolean z5;
        lqd lqdVarA0;
        int i4;
        boolean z6;
        Object objT;
        jy1 jy1Var;
        mzf mzfVar;
        Object objT2;
        Object obj;
        yz yzVar;
        b1d b1dVar;
        float fY0;
        boolean z7;
        boolean z8;
        boolean zD;
        Object objT3;
        t5h t5hVarA;
        pr9 pr9Var;
        sr9 sr9VarC0;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        Object objT4;
        boolean z13;
        mzf mzfVar2;
        Iterator it;
        int i5;
        Object next;
        int i6;
        boolean z14;
        boolean z15;
        boolean zE;
        Object objT5;
        boolean zG;
        Object objT6;
        int i7 = i;
        uu5 uu5Var2 = uu5Var;
        mx6Var.getClass();
        gt5Var.getClass();
        uu5Var2.k0(-1672204007);
        long j3 = j2;
        int i8 = i2 | (uu5Var2.g(mx6Var) ? 4 : 2) | (uu5Var2.e(i7) ? 32 : 16) | (uu5Var2.i(gt5Var) ? 256 : 128) | (uu5Var2.f(j) ? 2048 : 1024) | (uu5Var2.f(j3) ? 16384 : 8192);
        int i9 = 196608 | i8;
        int i10 = i3 & 64;
        if (i10 == 0) {
            if ((i2 & 1572864) == 0) {
                z2 = z;
                i9 |= uu5Var2.h(z2) ? 1048576 : 524288;
            }
            if ((i9 & 599187) != 599186) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (uu5Var2.Y(i9 & 1, z3)) {
                if (i10 != 0) {
                    z5 = false;
                } else {
                    z5 = z2;
                }
                lqdVarA0 = bf3.a0(uu5Var2);
                i4 = i9 & 14;
                if (i4 == 4) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                objT = uu5Var2.T();
                jy1Var = a13.a;
                if (z6 || objT == jy1Var) {
                    objT = new mzf();
                    uu5Var2.t0(objT);
                }
                mzfVar = (mzf) objT;
                objT2 = uu5Var2.T();
                obj = null;
                if (objT2 == jy1Var) {
                    objT2 = new yz(b1d.e, ick.q, obj, 12);
                    uu5Var2.t0(objT2);
                }
                yzVar = (yz) objT2;
                b1dVar = (b1d) mzfVar.get(Integer.valueOf(i));
                fY0 = ((w04) uu5Var2.k(x13.e)).y0(12.0f);
                if (uu5Var2.k(x13.j) == eh7.t) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                boolean zG2 = uu5Var2.g(b1dVar) | uu5Var2.i(yzVar) | uu5Var2.g(lqdVarA0);
                if ((i9 & 3670016) == 1048576) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                zD = zG2 | z8 | uu5Var2.d(fY0) | uu5Var2.h(z7);
                objT3 = uu5Var2.T();
                if (zD || objT3 == jy1Var) {
                    objT3 = new x5h(b1dVar, yzVar, lqdVarA0, fY0, z7, z5, null);
                    uu5Var2.t0(objT3);
                }
                jn4.h((ut5) objT3, uu5Var2, b1dVar);
                t5hVarA = t5h.a(((pl8) uu5Var2.k(sl8.a)).b.m, 0L, 0L, po5.z, null, 0L, null, 0L, null, null, 0, 16777211);
                pr9Var = pr9.q;
                if (z5) {
                    sr9VarC0 = bf3.c0(pr9Var, lqdVarA0, false);
                } else {
                    sr9VarC0 = pr9Var;
                }
                sr9 sr9VarY = s6e.Y(sr9VarC0);
                if (i4 == 4) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if ((i9 & 112) == 32) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean zI = z9 | z10 | uu5Var2.i(yzVar) | uu5Var2.g(mzfVar);
                if ((i9 & 7168) == 2048) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                z12 = zI | z11;
                objT4 = uu5Var2.T();
                if (!z12 || objT4 == jy1Var) {
                    sr9Var2 = pr9Var;
                    z13 = true;
                    mzfVar2 = mzfVar;
                    i7 = i;
                    pf2 pf2Var = new pf2(i7, mx6Var, yzVar, mzfVar2, j);
                    uu5Var2.t0(pf2Var);
                    objT4 = pf2Var;
                } else {
                    sr9Var2 = pr9Var;
                    mzfVar2 = mzfVar;
                    z13 = true;
                    i7 = i;
                }
                sr9 sr9VarR = bv3.r(sr9VarY, (gt5) objT4);
                xhd xhdVarA = uhd.a(jn4.a, xe8.D, uu5Var2, 0);
                int iHashCode = Long.hashCode(uu5Var2.U);
                scb scbVarM = uu5Var2.m();
                sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarR);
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
                uu5Var2.i0(1269088423);
                it = mx6Var.iterator();
                i5 = 0;
                while (it.hasNext()) {
                    next = it.next();
                    i6 = i5 + 1;
                    if (i5 >= 0) {
                        bn1.b0();
                        throw null;
                    }
                    String str = (String) next;
                    if (i5 == i7) {
                        z14 = z13;
                    } else {
                        z14 = false;
                    }
                    if ((i9 & 896) == 256) {
                        z15 = z13;
                    } else {
                        z15 = false;
                    }
                    zE = z15 | uu5Var2.e(i5);
                    objT5 = uu5Var2.T();
                    if (zE || objT5 == jy1Var) {
                        objT5 = new pf(gt5Var, i5, (byte) 18);
                        uu5Var2.t0(objT5);
                    }
                    et5 et5Var = (et5) objT5;
                    zG = uu5Var2.g(mzfVar2) | uu5Var2.e(i5);
                    Iterator it2 = it;
                    objT6 = uu5Var2.T();
                    if (zG || objT6 == jy1Var) {
                        objT6 = new ra((Object) mzfVar2, i5, (byte) 10);
                        uu5Var2.t0(objT6);
                    }
                    uu5 uu5Var3 = uu5Var2;
                    P(str, z14, et5Var, j, j3, t5hVarA, (gt5) objT6, uu5Var3, i9 & 64512);
                    j3 = j2;
                    i9 = i9;
                    i5 = i6;
                    jy1Var = jy1Var;
                    uu5Var2 = uu5Var3;
                    it = it2;
                }
                uu5Var2.r(false);
                uu5Var2.r(z13);
                z4 = z5;
            } else {
                uu5Var2.b0();
                sr9Var2 = sr9Var;
                z4 = z2;
            }
            f0dVarW = uu5Var2.w();
            if (f0dVarW != null) {
                final int i11 = i7;
                final sr9 sr9Var3 = sr9Var2;
                f0dVarW.d = new ut5() { // from class: v5h
                    @Override // defpackage.ut5
                    public final Object p(Object obj2, Object obj3) {
                        ((Integer) obj3).getClass();
                        c6e.Q(mx6Var, i11, gt5Var, j, j2, sr9Var3, z4, (uu5) obj2, nal.K(i2 | 1), i3);
                        return woi.a;
                    }
                };
            }
        }
        i9 = 1769472 | i8;
        z2 = z;
        if ((i9 & 599187) != 599186) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (uu5Var2.Y(i9 & 1, z3)) {
            if (i10 != 0) {
                z5 = false;
            } else {
                z5 = z2;
            }
            lqdVarA0 = bf3.a0(uu5Var2);
            i4 = i9 & 14;
            if (i4 == 4) {
                z6 = true;
            } else {
                z6 = false;
            }
            objT = uu5Var2.T();
            jy1Var = a13.a;
            if (z6) {
                objT = new mzf();
                uu5Var2.t0(objT);
            } else {
                objT = new mzf();
                uu5Var2.t0(objT);
            }
            mzfVar = (mzf) objT;
            objT2 = uu5Var2.T();
            obj = null;
            if (objT2 == jy1Var) {
                objT2 = new yz(b1d.e, ick.q, obj, 12);
                uu5Var2.t0(objT2);
            }
            yzVar = (yz) objT2;
            b1dVar = (b1d) mzfVar.get(Integer.valueOf(i));
            fY0 = ((w04) uu5Var2.k(x13.e)).y0(12.0f);
            if (uu5Var2.k(x13.j) == eh7.t) {
                z7 = true;
            } else {
                z7 = false;
            }
            boolean zG3 = uu5Var2.g(b1dVar) | uu5Var2.i(yzVar) | uu5Var2.g(lqdVarA0);
            if ((i9 & 3670016) == 1048576) {
                z8 = true;
            } else {
                z8 = false;
            }
            zD = zG3 | z8 | uu5Var2.d(fY0) | uu5Var2.h(z7);
            objT3 = uu5Var2.T();
            if (zD) {
                objT3 = new x5h(b1dVar, yzVar, lqdVarA0, fY0, z7, z5, null);
                uu5Var2.t0(objT3);
            } else {
                objT3 = new x5h(b1dVar, yzVar, lqdVarA0, fY0, z7, z5, null);
                uu5Var2.t0(objT3);
            }
            jn4.h((ut5) objT3, uu5Var2, b1dVar);
            t5hVarA = t5h.a(((pl8) uu5Var2.k(sl8.a)).b.m, 0L, 0L, po5.z, null, 0L, null, 0L, null, null, 0, 16777211);
            pr9Var = pr9.q;
            if (z5) {
                sr9VarC0 = bf3.c0(pr9Var, lqdVarA0, false);
            } else {
                sr9VarC0 = pr9Var;
            }
            sr9 sr9VarY2 = s6e.Y(sr9VarC0);
            if (i4 == 4) {
                z9 = true;
            } else {
                z9 = false;
            }
            if ((i9 & 112) == 32) {
                z10 = true;
            } else {
                z10 = false;
            }
            boolean zI2 = z9 | z10 | uu5Var2.i(yzVar) | uu5Var2.g(mzfVar);
            if ((i9 & 7168) == 2048) {
                z11 = true;
            } else {
                z11 = false;
            }
            z12 = zI2 | z11;
            objT4 = uu5Var2.T();
            if (z12) {
                sr9Var2 = pr9Var;
                z13 = true;
                mzfVar2 = mzfVar;
                i7 = i;
                pf2 pf2Var2 = new pf2(i7, mx6Var, yzVar, mzfVar2, j);
                uu5Var2.t0(pf2Var2);
                objT4 = pf2Var2;
            } else {
                sr9Var2 = pr9Var;
                z13 = true;
                mzfVar2 = mzfVar;
                i7 = i;
                pf2 pf2Var3 = new pf2(i7, mx6Var, yzVar, mzfVar2, j);
                uu5Var2.t0(pf2Var3);
                objT4 = pf2Var3;
            }
            sr9 sr9VarR2 = bv3.r(sr9VarY2, (gt5) objT4);
            xhd xhdVarA2 = uhd.a(jn4.a, xe8.D, uu5Var2, 0);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarR2);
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
            uu5Var2.i0(1269088423);
            it = mx6Var.iterator();
            i5 = 0;
            while (it.hasNext()) {
                next = it.next();
                i6 = i5 + 1;
                if (i5 >= 0) {
                    bn1.b0();
                    throw null;
                }
                String str2 = (String) next;
                if (i5 == i7) {
                    z14 = z13;
                } else {
                    z14 = false;
                }
                if ((i9 & 896) == 256) {
                    z15 = z13;
                } else {
                    z15 = false;
                }
                zE = z15 | uu5Var2.e(i5);
                objT5 = uu5Var2.T();
                if (zE) {
                    objT5 = new pf(gt5Var, i5, (byte) 18);
                    uu5Var2.t0(objT5);
                } else {
                    objT5 = new pf(gt5Var, i5, (byte) 18);
                    uu5Var2.t0(objT5);
                }
                et5 et5Var2 = (et5) objT5;
                zG = uu5Var2.g(mzfVar2) | uu5Var2.e(i5);
                Iterator it3 = it;
                objT6 = uu5Var2.T();
                if (zG) {
                    objT6 = new ra((Object) mzfVar2, i5, (byte) 10);
                    uu5Var2.t0(objT6);
                } else {
                    objT6 = new ra((Object) mzfVar2, i5, (byte) 10);
                    uu5Var2.t0(objT6);
                }
                uu5 uu5Var4 = uu5Var2;
                P(str2, z14, et5Var2, j, j3, t5hVarA, (gt5) objT6, uu5Var4, i9 & 64512);
                j3 = j2;
                i9 = i9;
                i5 = i6;
                jy1Var = jy1Var;
                uu5Var2 = uu5Var4;
                it = it3;
            }
            uu5Var2.r(false);
            uu5Var2.r(z13);
            z4 = z5;
        } else {
            uu5Var2.b0();
            sr9Var2 = sr9Var;
            z4 = z2;
        }
        f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            final int i12 = i7;
            final sr9 sr9Var4 = sr9Var2;
            f0dVarW.d = new ut5() { // from class: v5h
                @Override // defpackage.ut5
                public final Object p(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    c6e.Q(mx6Var, i12, gt5Var, j, j2, sr9Var4, z4, (uu5) obj2, nal.K(i2 | 1), i3);
                    return woi.a;
                }
            };
        }
    }

    public static final void R(String str, String str2, sr9 sr9Var, boolean z, boolean z2, uu5 uu5Var, int i) {
        int i2;
        sr9 sr9Var2;
        uu5Var.k0(-2139331087);
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.g(str2) ? 32 : 16;
        }
        int i3 = i2 | 384;
        if ((i & 3072) == 0) {
            i3 |= uu5Var.h(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= uu5Var.h(z2) ? 16384 : 8192;
        }
        if (uu5Var.Y(i3 & 1, (i3 & 9363) != 9362)) {
            pr9 pr9Var = pr9.q;
            sr9Var2 = pr9Var;
            dq4.a(ttf.f(pr9Var, 1.0f), jn4.g, null, xe8.E, 0, 0, ul8.N(-424636522, new dz9(str, str2, z, z2), uu5Var), uu5Var, 1575984, 52);
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new pa3(str, str2, sr9Var2, z, z2, i);
        }
    }

    public static z3g S(float f) {
        return new z3g(f, f, 0.0f, 0.0f);
    }

    public static final long T(zkg zkgVar) {
        if (zkgVar.equals(xkg.a)) {
            return -37007813339250688L;
        }
        if (zkgVar instanceof ykg) {
            return xw0.a(((ykg) zkgVar).a).f << 32;
        }
        qp3.c();
        return 0L;
    }

    public static final void U(Logger logger, hyg hygVar, nyg nygVar, String str) {
        logger.fine(nygVar.b + ' ' + String.format("%-22s", Arrays.copyOf(new Object[]{str}, 1)) + ": " + hygVar.a);
    }

    public static final x5 V(String str) {
        String string;
        Object obj = null;
        if (str == null || (string = xcg.y1(str).toString()) == null) {
            return null;
        }
        if (string.length() <= 0) {
            string = null;
        }
        if (string == null) {
            return null;
        }
        ws4 ws4Var = v5.u;
        g2 g2VarE = tb2.e(ws4Var, ws4Var);
        while (g2VarE.hasNext()) {
            Object next = g2VarE.next();
            String str2 = ((v5) next).q;
            String lowerCase = string.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            if (str2.equals(lowerCase)) {
                obj = next;
                break;
            }
        }
        v5 v5Var = (v5) obj;
        if (v5Var != null) {
            return v5Var;
        }
        String strReplace = string.replace('_', ' ');
        strReplace.getClass();
        if (strReplace.length() > 0) {
            strReplace = ((Object) c2i.z(strReplace.charAt(0))) + strReplace.substring(1);
        }
        return new w5(strReplace);
    }

    public static final boolean W(List... listArr) {
        for (List list : listArr) {
            if (!list.isEmpty()) {
                return true;
            }
        }
        return false;
    }

    public static final String X(String str) {
        if (str != null && !xcg.X0(str)) {
            for (int i = 0; i < str.length(); i++) {
                if (!Character.isDigit(str.charAt(i))) {
                    return str;
                }
            }
        }
        return null;
    }

    public static String Y(yaf yafVar, String str, zaf zafVar) {
        if (str == null || xcg.X0(str)) {
            return null;
        }
        StringBuilder sbT = tb2.t("https://wsrv.nl/?url=https://simkl.in/", yafVar.q, "/", str, zafVar.q);
        sbT.append(".webp&q=90");
        return sbT.toString();
    }

    public static final ArrayList Z(ecb ecbVar, y9h y9hVar, zd9 zd9Var) {
        int i;
        y9hVar.getClass();
        iwa iwaVar = ecbVar.H;
        Iterable iterable = iwaVar != null ? iwaVar.g : null;
        if (iterable == null) {
            iterable = mp4.q;
        }
        ArrayList arrayList = new ArrayList(rl2.t0(iterable, 10));
        Iterator it = iterable.iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            yv1 yv1Var = (yv1) it.next();
            yv1Var.getClass();
            if (zd9Var != zd9.q) {
                i = zd9Var == zd9.t ? 1 : 0;
                lu3 lu3Var = i != 0 ? lu3.t : lu3.u;
                mx6<lu3> mx6Var = yv1Var.d;
                ArrayList arrayList2 = new ArrayList(rl2.t0(mx6Var, 10));
                for (lu3 lu3Var2 : mx6Var) {
                    arrayList2.add((lu3Var2 == lu3Var || lu3Var2 == lu3.v) ? lu3Var : lu3.q);
                }
                mx6 mx6VarH0 = ayc.h0(arrayList2);
                mx6 mx6VarH1 = yv1Var.e;
                if (i == 0) {
                    ArrayList arrayList3 = new ArrayList(rl2.t0(mx6VarH1, 10));
                    Iterator<E> it2 = mx6VarH1.iterator();
                    while (it2.hasNext()) {
                        ((Number) it2.next()).intValue();
                        arrayList3.add(0);
                    }
                    mx6VarH1 = ayc.h0(arrayList3);
                }
                mx6 mx6Var2 = mx6VarH1;
                mx6 mx6VarH2 = yv1Var.f;
                if (i != 0) {
                    ArrayList arrayList4 = new ArrayList(rl2.t0(mx6VarH2, 10));
                    Iterator<E> it3 = mx6VarH2.iterator();
                    while (it3.hasNext()) {
                        ((Number) it3.next()).intValue();
                        arrayList4.add(0);
                    }
                    mx6VarH2 = ayc.h0(arrayList4);
                }
                mx6 mx6Var3 = mx6VarH2;
                int i2 = yv1Var.a;
                int i3 = yv1Var.b;
                int i4 = yv1Var.c;
                int i5 = yv1Var.g;
                mx6VarH0.getClass();
                mx6Var2.getClass();
                mx6Var3.getClass();
                yv1Var = new yv1(i2, i3, i4, mx6VarH0, mx6Var2, mx6Var3, i5);
            }
            arrayList.add(yv1Var);
        }
        if (y9hVar.equals(v9h.a)) {
            return arrayList;
        }
        if (y9hVar instanceof w9h) {
            ArrayList arrayList5 = new ArrayList();
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                yv1 yv1Var2 = (yv1) obj;
                w9h w9hVar = (w9h) y9hVar;
                if (yv1Var2.a == w9hVar.a && yv1Var2.b == w9hVar.b) {
                    arrayList5.add(obj);
                }
            }
            return arrayList5;
        }
        if (!(y9hVar instanceof x9h)) {
            qp3.c();
            return null;
        }
        ArrayList arrayList6 = new ArrayList();
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            if (((yv1) obj2).a == ((x9h) y9hVar).a) {
                arrayList6.add(obj2);
            }
        }
        return arrayList6;
    }

    public static final void a(String str, nx4 nx4Var, et5 et5Var, sr9 sr9Var, uu5 uu5Var, int i) {
        uu5Var.k0(-1267634184);
        int i2 = i | (uu5Var.g(str) ? 4 : 2) | (uu5Var.i(nx4Var) ? 32 : 16) | (uu5Var.i(et5Var) ? 256 : 128);
        boolean z = true;
        if (uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            String str2 = nx4Var.d;
            String str3 = null;
            if (str2 == null) {
                uu5Var.i0(1557603420);
                uu5Var.r(false);
            } else {
                uu5Var.i0(1557603421);
                if (str2.length() == 0) {
                    uu5Var.i0(-1872892287);
                } else {
                    uu5Var.i0(2017795414);
                    z = ((a3g) uu5Var.k(zc8.a)).c;
                }
                uu5Var.r(false);
                if (z) {
                    str2 = null;
                }
                uu5Var.r(false);
                str3 = str2;
            }
            gjg.c(et5Var, sr9Var, false, new z3g(12.0f, 12.0f, 12.0f, 12.0f), wl2.c(0.5f, ((pl8) uu5Var.k(sl8.a)).a.r), 0L, 0.0f, 0.0f, null, null, ul8.N(-1625350973, new hed(str3, str, nx4Var, (byte) 14), uu5Var), uu5Var, (i2 >> 6) & 126, 996);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ied((byte) 10, i, str, nx4Var, et5Var, sr9Var, false);
        }
    }

    public static final void a0(Context context, String str) {
        context.deleteSharedPreferences(str);
    }

    public static final void b(final oba obaVar, final et5 et5Var, final et5 et5Var2, sr9 sr9Var, final et5 et5Var3, final boolean z, final boolean z2, final boolean z3, uu5 uu5Var, final int i) {
        int i2;
        et5 et5Var4;
        et5 et5Var5;
        final sr9 sr9Var2;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-574237418);
        if ((i & 6) == 0) {
            i2 = (uu5Var2.g(obaVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var2.i(et5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            et5Var4 = et5Var2;
            i2 |= uu5Var2.i(et5Var4) ? 256 : 128;
        } else {
            et5Var4 = et5Var2;
        }
        int i3 = i2 | 3072;
        if ((i & 24576) == 0) {
            et5Var5 = et5Var3;
            i3 |= uu5Var2.i(et5Var5) ? 16384 : 8192;
        } else {
            et5Var5 = et5Var3;
        }
        if ((196608 & i) == 0) {
            i3 |= uu5Var2.h(z) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i3 |= uu5Var2.h(z2) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i3 |= uu5Var2.h(z3) ? 8388608 : 4194304;
        }
        if (uu5Var2.Y(i3 & 1, (4793491 & i3) != 4793490)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
            xhd xhdVarA = uhd.a(new ee0(8.0f, true, new ds()), xe8.E, uu5Var2, 54);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarF);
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
            xj7 xj7VarH = bvc.h(uu5Var2, sr9VarF0, akd.w, 1.0f, true);
            z3g z3gVar = new z3g(8.0f, 8.0f, 8.0f, 8.0f);
            zk4 zk4Var = sl8.a;
            long jC = wl2.c(0.5f, ((pl8) uu5Var2.k(zk4Var)).a.r);
            cn2 cn2Var = ((pl8) uu5Var2.k(zk4Var)).a;
            int i4 = i3;
            int i5 = i4 >> 3;
            gjg.c(et5Var, xj7VarH, !z3, z3gVar, jC, 0L, 0.0f, 0.0f, h8e.c(0.1f, wl2.c(0.25f, cn2Var.s)), null, ul8.N(-1648155961, new uh(obaVar, z3, (byte) 11), uu5Var2), uu5Var2, i5 & 14, 736);
            uu5Var2 = uu5Var;
            m20.a(z, et5Var4, ttf.p(pr9Var, 40.0f), et5Var5, 0, (z2 || z) ? false : true, uu5Var2, ((i4 >> 15) & 14) | (i5 & 112) | (i5 & 7168), 48);
            uu5Var2.r(true);
            sr9Var2 = pr9Var;
        } else {
            uu5Var2.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: o1f
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    c6e.b(obaVar, et5Var, et5Var2, sr9Var2, et5Var3, z, z2, z3, (uu5) obj, nal.K(i | 1));
                    return woi.a;
                }
            };
        }
    }

    public static String b0(yt1 yt1Var) {
        StringBuilder sb = new StringBuilder(yt1Var.size());
        for (int i = 0; i < yt1Var.size(); i++) {
            byte b = yt1Var.b(i);
            if (b == 34) {
                sb.append("\\\"");
            } else if (b == 39) {
                sb.append("\\'");
            } else if (b != 92) {
                switch (b) {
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
                        if (b < 32 || b > 126) {
                            sb.append('\\');
                            sb.append((char) (((b >>> 6) & 3) + 48));
                            sb.append((char) (((b >>> 3) & 7) + 48));
                            sb.append((char) ((b & 7) + 48));
                        } else {
                            sb.append((char) b);
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    public static final void c(nx4 nx4Var, boolean z, gt5 gt5Var, sr9 sr9Var, uu5 uu5Var, int i) {
        sr9 sr9Var2;
        uu5Var.k0(1301094190);
        int i2 = i | (uu5Var.i(nx4Var) ? 4 : 2) | (uu5Var.h(z) ? 32 : 16) | (uu5Var.i(gt5Var) ? 256 : 128);
        if (uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            sr9Var2 = sr9Var;
            sr9 sr9VarF = ttf.f(sr9Var2, 1.0f);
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
            Boolean boolValueOf = Boolean.valueOf(z);
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                objT = new rne((byte) 9);
                uu5Var.t0(objT);
            }
            rn3.b(boolValueOf, null, (gt5) objT, null, "episodesTransition", null, ul8.N(-1467412075, new b6(nx4Var, gt5Var, (byte) 11), uu5Var), uu5Var, ((i2 >> 3) & 14) | 1597824, 42);
            uu5Var.r(true);
        } else {
            sr9Var2 = sr9Var;
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new s9((Object) nx4Var, z, (Object) gt5Var, (Object) sr9Var2, i, (byte) 24);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0046  */
    /* JADX WARN: Code duplicated, block: B:21:0x0067  */
    /* JADX WARN: Code duplicated, block: B:22:0x006a  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final int c0(int i, String str) {
        int spanEnd;
        to4 to4Var;
        io4 io4VarF0 = f0();
        Integer num = null;
        if (io4VarF0 != null) {
            if (!(io4VarF0.c() == 1)) {
                ds.r("Not initialized yet");
                return 0;
            }
            bn1.p("charSequence cannot be null", str);
            do4 do4Var = io4VarF0.d;
            if (do4Var.d) {
                spanEnd = -1;
            } else {
                ai2 ai2Var = do4Var.a;
                ai2Var.getClass();
                if (i < 0 || i >= str.length()) {
                    spanEnd = -1;
                } else if (str instanceof Spanned) {
                    Spanned spanned = (Spanned) str;
                    pki[] pkiVarArr = (pki[]) spanned.getSpans(i, i + 1, pki.class);
                    if (pkiVarArr.length > 0) {
                        spanEnd = spanned.getSpanEnd(pkiVarArr[0]);
                    } else {
                        to4Var = (to4) ai2Var.Z(str, Math.max(0, i - 16), Math.min(str.length(), i + 16), Integer.MAX_VALUE, true, 1, i, null, null);
                        if (to4Var != null) {
                            spanEnd = to4Var.b;
                        } else {
                            spanEnd = -1;
                        }
                    }
                } else {
                    to4Var = (to4) ai2Var.Z(str, Math.max(0, i - 16), Math.min(str.length(), i + 16), Integer.MAX_VALUE, true, 1, i, null, null);
                    if (to4Var != null) {
                        spanEnd = to4Var.b;
                    } else {
                        spanEnd = -1;
                    }
                }
            }
            Integer numValueOf = Integer.valueOf(spanEnd);
            if (spanEnd != -1) {
                num = numValueOf;
            }
        }
        if (num != null) {
            return num.intValue();
        }
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(str);
        return characterInstance.following(i);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x004c  */
    /* JADX WARN: Code duplicated, block: B:33:0x0056 A[PHI: r1
      0x0056: PHI (r1v18 java.lang.String) = (r1v5 java.lang.String), (r1v19 java.lang.String) binds: [B:32:0x0054, B:28:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
    public static final void d(final cte cteVar, final sr9 sr9Var, uu5 uu5Var, final int i) {
        String str;
        String str2;
        uu5Var.k0(-256974950);
        int i2 = (uu5Var.i(cteVar) ? 4 : 2) | i | 48;
        final byte b = 1;
        final byte b2 = 0;
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            String str3 = cteVar.w;
            String strD0 = null;
            String str4 = (str3 == null || str3.length() <= 0) ? null : str3;
            String str5 = cteVar.l;
            if (str5 == null || str5.length() <= 0) {
                str5 = null;
            }
            String str6 = cteVar.n;
            if (str6 == null) {
                str6 = cteVar.m;
                if (str6 != null || xcg.X0(str6)) {
                    str = null;
                } else {
                    str = str6;
                }
            } else {
                if (xcg.X0(str6)) {
                    str6 = null;
                }
                if (str6 == null) {
                    str6 = cteVar.m;
                    if (str6 != null) {
                    }
                    str = null;
                } else {
                    str = str6;
                }
            }
            final pr9 pr9Var = pr9.q;
            if (str4 == null && str5 == null && str == null) {
                f0d f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5(cteVar, pr9Var, i, b2) { // from class: swe
                        public final /* synthetic */ byte q;
                        public final /* synthetic */ cte t;
                        public final /* synthetic */ sr9 u;

                        {
                            this.q = b2;
                        }

                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            byte b3 = this.q;
                            woi woiVar = woi.a;
                            sr9 sr9Var2 = this.u;
                            cte cteVar2 = this.t;
                            uu5 uu5Var2 = (uu5) obj;
                            ((Integer) obj2).getClass();
                            switch (b3) {
                                case 0:
                                    c6e.d(cteVar2, sr9Var2, uu5Var2, nal.K(1));
                                    break;
                                default:
                                    c6e.d(cteVar2, sr9Var2, uu5Var2, nal.K(1));
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    return;
                }
                return;
            }
            sr9 sr9VarR = zr4.R(uu5Var, pr9Var);
            xhd xhdVarA = uhd.a(new ee0(6.0f, true, new ds()), xe8.E, uu5Var, 54);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarR);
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
            if (str4 == null) {
                uu5Var.i0(-1062823901);
            } else {
                uu5Var.i0(-1062823900);
                sy1.o(str4, null, null, uu5Var, 0, 6);
            }
            uu5Var.r(false);
            if (str5 == null) {
                uu5Var.i0(-1062768597);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-1062768596);
                Integer numK = bf3.K(str5);
                if (numK == null) {
                    uu5Var.i0(-734013304);
                } else {
                    uu5Var.i0(-734013303);
                    strD0 = ual.d0(numK.intValue(), uu5Var);
                }
                uu5Var.r(false);
                if (strD0 != null) {
                    str2 = strD0;
                } else if (str5.length() > 0) {
                    StringBuilder sb = new StringBuilder();
                    String strValueOf = String.valueOf(str5.charAt(0));
                    strValueOf.getClass();
                    String upperCase = strValueOf.toUpperCase(Locale.ROOT);
                    upperCase.getClass();
                    sb.append((Object) upperCase);
                    sb.append(str5.substring(1));
                    strD0 = sb.toString();
                    str2 = strD0;
                } else {
                    str2 = str5;
                }
                sy1.o(str2, null, new wl2(bf3.J(str5)), uu5Var, 0, 2);
                uu5Var.r(false);
            }
            if (str == null) {
                uu5Var.i0(-1062511421);
            } else {
                uu5Var.i0(-1062511420);
                sy1.o(str, null, null, uu5Var, 0, 6);
            }
            uu5Var.r(false);
            uu5Var.r(true);
            sr9Var = pr9Var;
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW2 = uu5Var.w();
        if (f0dVarW2 != null) {
            f0dVarW2.d = new ut5(cteVar, sr9Var, i, b) { // from class: swe
                public final /* synthetic */ byte q;
                public final /* synthetic */ cte t;
                public final /* synthetic */ sr9 u;

                {
                    this.q = b;
                }

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    byte b3 = this.q;
                    woi woiVar = woi.a;
                    sr9 sr9Var2 = this.u;
                    cte cteVar2 = this.t;
                    uu5 uu5Var2 = (uu5) obj;
                    ((Integer) obj2).getClass();
                    switch (b3) {
                        case 0:
                            c6e.d(cteVar2, sr9Var2, uu5Var2, nal.K(1));
                            break;
                        default:
                            c6e.d(cteVar2, sr9Var2, uu5Var2, nal.K(1));
                            break;
                    }
                    return woiVar;
                }
            };
        }
    }

    public static final int d0(int i, String str) {
        io4 io4VarF0 = f0();
        Integer num = null;
        if (io4VarF0 != null) {
            Integer numValueOf = Integer.valueOf(io4VarF0.b(str, Math.max(0, i - 1)));
            if (numValueOf.intValue() != -1) {
                num = numValueOf;
            }
        }
        if (num != null) {
            return num.intValue();
        }
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(str);
        return characterInstance.preceding(i);
    }

    public static final void e(v2 v2Var, boolean z, gt5 gt5Var, gt5 gt5Var2, uu5 uu5Var, int i) {
        uu5Var.k0(1336875278);
        int i2 = (uu5Var.i(v2Var) ? 4 : 2) | i | (uu5Var.h(z) ? 32 : 16) | (uu5Var.i(gt5Var) ? 256 : 128) | (uu5Var.i(gt5Var2) ? 2048 : 1024);
        if (!uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            uu5Var.b0();
        } else {
            if (!z && v2Var.isEmpty()) {
                f0d f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ez9(v2Var, z, gt5Var, gt5Var2, i, (byte) 2);
                    return;
                }
                return;
            }
            jz1.e("more_like_this", ual.d0(R.string.more_like_this, uu5Var), null, Integer.valueOf(v2Var.b()), null, ul8.N(-551053013, new vy9(z, v2Var, gt5Var, gt5Var2, (byte) 2), uu5Var), uu5Var, 196614, 20);
        }
        f0d f0dVarW2 = uu5Var.w();
        if (f0dVarW2 != null) {
            f0dVarW2.d = new ez9(v2Var, z, gt5Var, gt5Var2, i, (byte) 3);
        }
    }

    public static final String e0(long j) {
        String strQ;
        if (j <= -999500000) {
            strQ = cg5.q(new StringBuilder(), (j - 500000000) / 1000000000, " s ");
        } else if (j <= -999500) {
            strQ = cg5.q(new StringBuilder(), (j - 500000) / 1000000, " ms");
        } else if (j <= 0) {
            strQ = cg5.q(new StringBuilder(), (j - 500) / 1000, " µs");
        } else if (j < 999500) {
            strQ = cg5.q(new StringBuilder(), (j + 500) / 1000, " µs");
        } else {
            strQ = j < 999500000 ? cg5.q(new StringBuilder(), (j + 500000) / 1000000, " ms") : cg5.q(new StringBuilder(), (j + 500000000) / 1000000000, " s ");
        }
        return String.format("%6s", Arrays.copyOf(new Object[]{strQ}, 1));
    }

    public static final void f(String str, String str2, Integer num, String str3, sr9 sr9Var, uu5 uu5Var, int i) {
        kv6 kv6VarA;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(761878602);
        int i2 = i | (uu5Var2.g(str) ? 4 : 2) | (uu5Var2.g(str2) ? 32 : 16) | (uu5Var2.g(num) ? 256 : 128) | (uu5Var2.g(str3) ? 2048 : 1024);
        if (uu5Var2.Y(i2 & 1, (i2 & 9363) != 9362)) {
            Context context = (Context) uu5Var2.k(st.b);
            int i3 = i2 >> 3;
            String strR = e77.R(wh9.u, num, str, str3, uu5Var2, (i3 & 112) | 6 | ((i2 << 6) & 896) | (i2 & 7168));
            boolean zG = uu5Var2.g(strR);
            Object objT = uu5Var2.T();
            if (zG || objT == a13.a) {
                if (strR != null) {
                    hv6 hv6Var = new hv6(context);
                    hv6Var.c = strR;
                    kv6VarA = hv6Var.a();
                } else {
                    kv6VarA = null;
                }
                objT = kv6VarA;
                uu5Var2.t0(objT);
            }
            kv6 kv6Var = (kv6) objT;
            sr9 sr9VarH = b3.h(8.0f, 8.0f, 8.0f, 8.0f, d26.f(0.6666667f, sr9Var, false));
            zk4 zk4Var = sl8.a;
            sr9 sr9VarW = v76.w(sr9VarH, ((pl8) uu5Var2.k(zk4Var)).a.r, qt.e);
            wa9 wa9VarC = tn1.c(xe8.y, false);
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
            t5h t5hVar = ((pl8) uu5Var2.k(zk4Var)).b.o;
            long jC = wl2.c(0.7f, ((pl8) uu5Var2.k(zk4Var)).a.s);
            pr9 pr9Var = pr9.q;
            r4h.b(str2, leg.F0(pr9Var, 8.0f), jC, null, 0L, null, null, 0L, null, new xyg(3), 0L, 2, false, 3, 0, null, t5hVar, uu5Var, (i3 & 14) | 48, 24960, 109560);
            uu5Var2 = uu5Var;
            if (kv6Var != null) {
                uu5Var2.i0(1502081056);
                qgl.a(kv6Var, str2, b3.h(8.0f, 8.0f, 8.0f, 8.0f, yn1.a.b(pr9Var)), s73.a, uu5Var2, (i2 & 112) | 1572864, 1976);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(1502386654);
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new czb((Object) str, (Object) str2, (Object) num, (Object) str3, sr9Var, i, (byte) 15);
        }
    }

    public static final io4 f0() {
        if (!io4.d()) {
            return null;
        }
        io4 io4VarA = io4.a();
        if (io4VarA.c() == 1) {
            return io4VarA;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:96:0x01c7  */
    public static final void g(cte cteVar, boolean z, Double d, Integer num, tdb tdbVar, Double d2, Integer num2, tdb tdbVar2, Double d3, Double d4, Integer num3, Integer num4, boolean z2, Integer num5, wv0 wv0Var, uu5 uu5Var, int i) {
        uu5 uu5Var2;
        Double d5;
        String strConcat;
        Double d6;
        Integer num6;
        boolean z3;
        Double d7;
        Double d8;
        Integer num7;
        Integer num8;
        Integer num9;
        Integer num10;
        Integer num11;
        String str;
        String str2;
        uu5Var.k0(531026415);
        int i2 = i | (uu5Var.i(cteVar) ? 4 : 2) | (uu5Var.h(z) ? 32 : 16) | (uu5Var.g(d) ? 256 : 128) | (uu5Var.g(num) ? 2048 : 1024) | (uu5Var.g(tdbVar) ? 16384 : 8192) | (uu5Var.g(d2) ? 131072 : 65536) | (uu5Var.g(num2) ? 1048576 : 524288) | (uu5Var.g(tdbVar2) ? 8388608 : 4194304) | (uu5Var.g(d3) ? 67108864 : 33554432) | (uu5Var.g(d4) ? 536870912 : 268435456);
        int i3 = (uu5Var.g(num3) ? 4 : 2) | (uu5Var.g(num4) ? 32 : 16) | (uu5Var.h(z2) ? 256 : 128) | (uu5Var.g(num5) ? 2048 : 1024) | (uu5Var.e(wv0Var.ordinal()) ? 16384 : 8192);
        if (uu5Var.Y(i2 & 1, ((i2 & 306783379) == 306783378 && (i3 & 9363) == 9362) ? false : true)) {
            sr9 sr9VarJ0 = leg.J0(leg.H0(pr9.q, 16.0f, 0.0f, 2), 0.0f, z ? 16.0f : 0.0f, 0.0f, 0.0f, 13);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarJ0);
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
            cteVar.getClass();
            Integer num12 = cteVar.c;
            String str3 = cteVar.C;
            if (str3 == null) {
                str3 = cteVar.b;
            }
            s25 s25Var = cteVar.H;
            String str4 = bne.a;
            String strI = bne.i(wv0Var, h7e.S(cteVar), cteVar.a, cteVar.q);
            String strP = h7e.P(cteVar);
            String strP2 = strP != null ? lra.p("https://www.imdb.com/title/", strP, "/") : null;
            if (d4 == null) {
                d5 = s25Var != null ? s25Var.j : null;
            } else {
                d5 = d4;
            }
            String str5 = strP2;
            String str6 = (String) cteVar.E.get(zs6.x);
            if (str6 == null) {
                strConcat = null;
            } else {
                if (xcg.X0(str6)) {
                    str6 = null;
                }
                if (str6 != null) {
                    strConcat = "https://myanimelist.net/anime/".concat(str6);
                } else {
                    strConcat = null;
                }
            }
            String strE = bne.e(num12, str3);
            String strH = bne.h(num12, str3);
            Double d9 = s25Var != null ? s25Var.d : null;
            Integer numW = h7e.W(cteVar);
            String str7 = strConcat;
            String strJ = numW != null ? bne.j(numW.intValue(), false) : null;
            Double d10 = s25Var != null ? s25Var.e : null;
            String str8 = strJ;
            String strD = (s25Var == null || s25Var.e == null) ? null : bne.d(num12, str3);
            if (s25Var != null) {
                d6 = s25Var.h;
                num6 = s25Var.g;
                z3 = true;
            } else {
                d6 = null;
                num6 = null;
                z3 = false;
            }
            String str9 = strD;
            if (s25Var == null || (d7 = s25Var.f) == null) {
                d7 = (d2 == null || d2.doubleValue() <= 0.0d) ? null : d2;
            }
            Double d11 = d7;
            if (s25Var != null) {
                d8 = s25Var.i;
                num7 = s25Var.k;
            } else {
                d8 = null;
                num7 = null;
            }
            Integer num13 = cteVar.F == null ? num7 : null;
            if (s25Var != null) {
                Integer num14 = num13;
                Integer num15 = s25Var.l;
                Integer num16 = s25Var.m;
                num10 = s25Var.n;
                num11 = num14;
                num8 = num15;
                num9 = num16;
            } else {
                num8 = null;
                num9 = null;
                num10 = null;
                num11 = num13;
            }
            Integer num17 = cteVar.G == null ? num10 : null;
            if (s25Var != null) {
                str = s25Var.o;
                str2 = s25Var.p;
            } else {
                str = null;
                str2 = null;
            }
            uu5Var2 = uu5Var;
            q7b.o(new tuc(wv0Var, d, num, strI, tdbVar, d3, str5, d5, str7, num3, strE, num4, strH, d9, str8, d10, str9, z3, d6, num6, d11, d8, num11, num8, num9, num17, str, str2, d2, num2, tdbVar2), z2, null, num5, (Double) uu5Var2.k(m20.c), uu5Var2, ((i3 >> 3) & 112) | (i3 & 7168));
            uu5Var2.r(true);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ve1(cteVar, z, d, num, tdbVar, d2, num2, tdbVar2, d3, d4, num3, num4, z2, num5, wv0Var, i);
        }
    }

    public static final boolean g0(ecb ecbVar) {
        if (ecbVar.F != null) {
            h3j h3jVar = ecbVar.a;
            if ((h3jVar.d > 0 || h3jVar.g > 0) && !W(ecbVar.k, ecbVar.l, ecbVar.m, ecbVar.n) && !W(ecbVar.o, ecbVar.p, ecbVar.q, ecbVar.r)) {
                return true;
            }
        }
        return false;
    }

    public static final void h(int i, uu5 uu5Var) {
        uu5Var.k0(695308870);
        if (uu5Var.Y(i & 1, i != 0)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarT = ttf.t(pr9Var, 120.0f);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarT);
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
            tn1.a(0, uu5Var, v76.w(b3.h(8.0f, 8.0f, 8.0f, 8.0f, d26.f(0.667f, ttf.f(pr9Var, 1.0f), false)), wl2.c(0.5f, ((pl8) uu5Var.k(sl8.a)).a.r), qt.e));
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new lnd(i, (byte) 19);
        }
    }

    public static final int[] h0(s4h s4hVar, Layout layout, qv4 qv4Var, RectF rectF, int i, f6 f6Var) {
        s5e d56Var;
        byte b = 29;
        if (i == 1) {
            d56Var = new oj8(s4hVar.f.getText(), s4hVar.j(), b);
        } else {
            CharSequence text = s4hVar.f.getText();
            d56Var = Build.VERSION.SDK_INT >= 29 ? new d56(text, s4hVar.a) : new e56(text);
        }
        s5e s5eVar = d56Var;
        int lineForVertical = layout.getLineForVertical((int) rectF.top);
        if (rectF.top > s4hVar.d(lineForVertical) && (lineForVertical = lineForVertical + 1) >= s4hVar.g) {
            return null;
        }
        int i2 = lineForVertical;
        int lineForVertical2 = layout.getLineForVertical((int) rectF.bottom);
        if (lineForVertical2 == 0 && rectF.bottom < s4hVar.g(0)) {
            return null;
        }
        int iI0 = i0(s4hVar, layout, qv4Var, i2, rectF, s5eVar, f6Var, true);
        while (true) {
            int i3 = i2;
            if (iI0 != -1) {
                int iI1 = i0(s4hVar, layout, qv4Var, lineForVertical2, rectF, s5eVar, f6Var, false);
                while (iI1 == -1) {
                    if (i3 >= lineForVertical2) {
                        return null;
                    }
                    int i4 = lineForVertical2 - 1;
                    iI1 = i0(s4hVar, layout, qv4Var, i4, rectF, s5eVar, f6Var, false);
                    lineForVertical2 = i4;
                }
                return new int[]{s5eVar.F(iI0 + 1), s5eVar.G(iI1 - 1)};
            }
            if (i3 >= lineForVertical2) {
                return null;
            }
            i2 = i3 + 1;
            iI0 = i0(s4hVar, layout, qv4Var, i2, rectF, s5eVar, f6Var, true);
        }
    }

    public static final void i(qh9 qh9Var, et5 et5Var, et5 et5Var2, String str, boolean z, uu5 uu5Var, int i, int i2) {
        String str2;
        int i3;
        boolean z2;
        int i4;
        String str3;
        boolean z3;
        qh9 qh9Var2 = qh9Var;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-882186029);
        int i5 = i | (uu5Var2.i(qh9Var2) ? 4 : 2) | (uu5Var2.i(et5Var) ? 32 : 16) | (uu5Var2.i(et5Var2) ? 256 : 128);
        int i6 = i2 & 8;
        if (i6 != 0) {
            i3 = i5 | 3072;
            str2 = str;
        } else {
            str2 = str;
            i3 = i5 | (uu5Var2.g(str2) ? 2048 : 1024);
        }
        int i7 = i2 & 16;
        if (i7 != 0) {
            i4 = i3 | 24576;
            z2 = z;
        } else {
            z2 = z;
            i4 = i3 | (uu5Var2.h(z2) ? 16384 : 8192);
        }
        int i8 = i4;
        if (uu5Var2.Y(i8 & 1, (i8 & 9363) != 9362)) {
            String str4 = i6 != 0 ? null : str2;
            boolean z4 = i7 != 0 ? false : z2;
            l76 l76Var = (l76) uu5Var2.k(x13.h);
            k3b k3bVarD0 = qgl.d0(0, 1, uu5Var2);
            c3a c3aVar = (c3a) k3bVarD0.q;
            sr9 sr9Var = (sr9) k3bVarD0.t;
            Object objT = uu5Var2.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = tb2.g(uu5Var2);
            }
            ea6 ea6Var = (ea6) objT;
            kpe kpeVarA = fpe.a(qh9Var2.a, null, uu5Var2, 0, 2);
            String str5 = (String) qh9Var2.j.get(zs6.v);
            String strR = e77.R(wh9.u, str5 != null ? edg.G0(10, str5) : null, qh9Var2.f, qh9Var2.a, uu5Var2, 6);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarK = ttf.t(pr9Var, 120.0f).K(sr9Var);
            tz6 tz6Var = (tz6) uu5Var2.k(pz6.a);
            boolean zI = uu5Var2.i(l76Var) | ((i8 & 896) == 256);
            Object objT2 = uu5Var2.T();
            if (zI || objT2 == jy1Var) {
                objT2 = new vg0(l76Var, et5Var2, (byte) 20);
                uu5Var2.t0(objT2);
            }
            et5 et5Var3 = (et5) objT2;
            boolean zI2 = uu5Var2.i(kpeVarA) | ((i8 & 112) == 32);
            Object objT3 = uu5Var2.T();
            if (zI2 || objT3 == jy1Var) {
                objT3 = new mk4(kpeVarA, et5Var, (byte) 10);
                uu5Var2.t0(objT3);
            }
            sr9 sr9VarR = ayc.r(sr9VarK, c3aVar, tz6Var, false, null, null, et5Var3, (et5) objT3, 444);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarR);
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
            tl8.P(e00Var, uu5Var2, bo2VarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF0);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, pr9Var);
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
            sr9 sr9VarK2 = d26.f(0.667f, ttf.f(pr9Var, 1.0f), false).K(kpeVarA.a);
            z3g z3gVar = new z3g(8.0f, 8.0f, 8.0f, 8.0f);
            long j = ((pl8) uu5Var2.k(sl8.a)).a.r;
            str3 = str4;
            cy9 cy9Var = new cy9(strR, qh9Var2, ea6Var, str3, (byte) 1);
            qh9Var2 = qh9Var2;
            gjg.a(sr9VarK2, z3gVar, j, 0L, 0.0f, 0.0f, null, ul8.N(79559836, cy9Var, uu5Var2), uu5Var, 12582912, 120);
            boolean z6 = z4;
            r9g.d(qh9Var2.a, z6, tl8.G(leg.J0(yn1.a.a(pr9Var, xe8.w), 0.0f, 0.0f, 8.0f, 0.0f, 11), 0.0f, -2.0f, 1), null, false, uu5Var, (i8 >> 9) & 112, 24);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
            uu5Var2.r(true);
            z3 = z6;
        } else {
            uu5Var2.b0();
            str3 = str2;
            z3 = z2;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new dy9(qh9Var2, et5Var, et5Var2, str3, z3, i, i2, (byte) 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:159:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:185:0x018c A[EDGE_INSN: B:185:0x018c->B:75:0x018c BREAK  A[LOOP:4: B:64:0x0164->B:190:0x0164], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:186:0x0188 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:187:0x0188 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:188:0x0186 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:189:0x0186 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x0076 A[PHI: r10
      0x0076: PHI (r10v17 boolean) = (r10v2 boolean), (r10v22 boolean) binds: [B:14:0x0051, B:18:0x0063] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:22:0x007a  */
    /* JADX WARN: Code duplicated, block: B:24:0x0086  */
    /* JADX WARN: Code duplicated, block: B:66:0x016b  */
    /* JADX WARN: Code duplicated, block: B:68:0x0179  */
    /* JADX WARN: Code duplicated, block: B:71:0x0180  */
    /* JADX WARN: Code duplicated, block: B:76:0x018e  */
    /* JADX WARN: Code duplicated, block: B:77:0x0191  */
    /* JADX WARN: Code duplicated, block: B:82:0x019f  */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0160, code lost:
    
        r0 = r14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int i0(defpackage.s4h r20, android.text.Layout r21, defpackage.qv4 r22, int r23, android.graphics.RectF r24, defpackage.s5e r25, defpackage.f6 r26, boolean r27) {
        /*
            Method dump skipped, instruction units count: 725
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c6e.i0(s4h, android.text.Layout, qv4, int, android.graphics.RectF, s5e, f6, boolean):int");
    }

    public static final void j(lf9 lf9Var, et5 et5Var, et5 et5Var2, uu5 uu5Var, int i) {
        uu5Var.k0(-736820918);
        int i2 = (uu5Var.i(lf9Var) ? 4 : 2) | i | (uu5Var.i(et5Var) ? 32 : 16) | (uu5Var.i(et5Var2) ? 256 : 128);
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            qh9 qh9Var = lf9Var.a;
            String str = lf9Var.b;
            String string = null;
            if (str != null) {
                if (xcg.X0(str)) {
                    str = null;
                }
                if (str != null) {
                    if (str.length() > 0) {
                        StringBuilder sb = new StringBuilder();
                        String strValueOf = String.valueOf(str.charAt(0));
                        strValueOf.getClass();
                        String upperCase = strValueOf.toUpperCase(Locale.ROOT);
                        upperCase.getClass();
                        sb.append((Object) upperCase);
                        sb.append(str.substring(1));
                        string = sb.toString();
                    } else {
                        string = str;
                    }
                }
            }
            i(qh9Var, et5Var, et5Var2, string, qh9Var.b == wh9.t, uu5Var, i2 & 1008, 0);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new hed((Object) lf9Var, et5Var, (Object) et5Var2, i, (byte) 13);
        }
    }

    public static final xad j0(u4h u4hVar, int i) {
        t4h t4hVar = u4hVar.a;
        q1a q1aVar = u4hVar.b;
        if (t4hVar.a.t.length() != 0) {
            int iD = q1aVar.d(i);
            if ((i != 0 && iD == q1aVar.d(i - 1)) || (i != t4hVar.a.t.length() && iD == q1aVar.d(i + 1))) {
                return u4hVar.a(i);
            }
        }
        return u4hVar.k(i);
    }

    public static final void k(List list, gt5 gt5Var, gt5 gt5Var2, uu5 uu5Var, int i) {
        f0d f0dVarW;
        fz9 fz9Var;
        uu5Var.k0(1536660752);
        byte b = 2;
        int i2 = (uu5Var.g(list) ? 4 : 2) | i | (uu5Var.i(gt5Var) ? 32 : 16) | (uu5Var.i(gt5Var2) ? 256 : 128);
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            if (list.isEmpty()) {
                f0dVarW = uu5Var.w();
                if (f0dVarW == null) {
                    return;
                } else {
                    fz9Var = new fz9(list, gt5Var, gt5Var2, i, (byte) 2);
                }
            } else {
                jz1.e("relations", ual.d0(R.string.related_titles, uu5Var), null, Integer.valueOf(list.size()), null, ul8.N(494312659, new gz9(list, gt5Var, gt5Var2, b), uu5Var), uu5Var, 196614, 20);
            }
            f0dVarW.d = fz9Var;
        }
        uu5Var.b0();
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            fz9Var = new fz9(list, gt5Var, gt5Var2, i, (byte) 3);
            f0dVarW.d = fz9Var;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:100:0x0149 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:106:0x0153 A[RETURN] */
    public static final boolean k0(ecb ecbVar, i9g i9gVar, boolean z) {
        kg7 kg7Var;
        h3j h3jVar = ecbVar.a;
        eh ehVar = ecbVar.C;
        switch (i9gVar.ordinal()) {
            case 0:
            case 7:
            case 8:
            case 9:
            case 10:
                return false;
            case 1:
                if (h3jVar.b <= 0 || h3jVar.c <= 0) {
                    return false;
                }
                return true;
            case 2:
                if (ehVar == null || (kg7Var = ehVar.j) == null || (kg7Var.a <= 0 && kg7Var.c <= 0)) {
                    return false;
                }
                return true;
            case 3:
                if (ehVar != null) {
                    Collection collection = ehVar.e;
                    if (((k0) collection).b() >= 2 && (collection == null || !collection.isEmpty())) {
                        Iterator it = collection.iterator();
                        while (it.hasNext()) {
                            if (((gcb) it.next()).a() > 0) {
                                return true;
                            }
                        }
                    }
                }
                return false;
            case 4:
                if (ehVar != null && (!z || ehVar.f != null)) {
                    return true;
                }
                if ((ehVar != null ? ehVar.a.a : 0) > 0) {
                    return true;
                }
                return false;
            case 5:
                mx6 mx6Var = ecbVar.s;
                if (mx6Var == null || !mx6Var.isEmpty()) {
                    Iterator<E> it2 = mx6Var.iterator();
                    while (it2.hasNext()) {
                        if (((hl6) it2.next()).b > 0) {
                            return true;
                        }
                    }
                }
                mx6 mx6Var2 = ecbVar.t;
                if (mx6Var2 == null || !mx6Var2.isEmpty()) {
                    Iterator<E> it3 = mx6Var2.iterator();
                    while (it3.hasNext()) {
                        if (((tu3) it3.next()).b > 0) {
                            return true;
                        }
                    }
                }
                return false;
            case 6:
                if (ecbVar.A != null || ecbVar.B != null) {
                    return true;
                }
                List<sed> listT0 = ehVar != null ? t0(ehVar.a) : null;
                if (listT0 == null) {
                    listT0 = mp4.q;
                }
                if (!listT0.isEmpty()) {
                    for (sed sedVar : listT0) {
                        if ((sedVar instanceof qed) || (sedVar instanceof ped)) {
                            return true;
                        }
                    }
                }
                return false;
            case 11:
                return W(ecbVar.g, ecbVar.h);
            case 12:
                if (ecbVar.G != null) {
                    return true;
                }
                return false;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                if (W(ecbVar.k, ecbVar.l, ecbVar.m, ecbVar.n) || g0(ecbVar) || l0(ecbVar, z)) {
                    return true;
                }
                return false;
            case 14:
                return W(ecbVar.o, ecbVar.p, ecbVar.q);
            case 15:
                return W(ecbVar.i, ecbVar.j);
            case 16:
                if (ecbVar.r.isEmpty()) {
                    return false;
                }
                return true;
            case 17:
                return h3jVar.d > 0 || h3jVar.g > 0;
            default:
                qp3.c();
                return false;
        }
    }

    public static final void l(final d0e d0eVar, final String str, final String str2, final boolean z, final h0e h0eVar, final boolean z2, et5 et5Var, et5 et5Var2, uu5 uu5Var, int i) {
        uu5Var.k0(-478037377);
        int i2 = i | (uu5Var.i(d0eVar) ? 4 : 2) | (uu5Var.g(str) ? 32 : 16) | (uu5Var.g(str2) ? 256 : 128) | (uu5Var.h(z) ? 2048 : 1024) | (uu5Var.i(h0eVar) ? 16384 : 8192) | (uu5Var.h(z2) ? 131072 : 65536) | (uu5Var.i(et5Var) ? 1048576 : 524288) | (uu5Var.i(et5Var2) ? 8388608 : 4194304);
        if (uu5Var.Y(i2 & 1, (4793491 & i2) != 4793490)) {
            l76 l76Var = (l76) uu5Var.k(x13.h);
            zzd zzdVarJ0 = p7b.j0(d0eVar, h0eVar);
            final int i3 = zzdVarJ0.a;
            final int i4 = zzdVarJ0.b;
            final boolean z3 = zzdVarJ0.c;
            final float f = z3 ? 0.5f : 1.0f;
            sr9 sr9VarH = b3.h(12.0f, 12.0f, 12.0f, 12.0f, ttf.f(pr9.q, 1.0f));
            boolean zI = ((i2 & 458752) == 131072) | uu5Var.i(l76Var) | ((i2 & 29360128) == 8388608);
            Object objT = uu5Var.T();
            if (zI || objT == a13.a) {
                objT = new vm1(z2, l76Var, et5Var2, (byte) 2);
                uu5Var.t0(objT);
            }
            gjg.a(ayc.s(sr9VarH, false, null, null, null, (et5) objT, et5Var, 239), new z3g(12.0f, 12.0f, 12.0f, 12.0f), wl2.c(0.3f, ((pl8) uu5Var.k(sl8.a)).a.r), 0L, 0.0f, 0.0f, null, ul8.N(-1942713766, new ut5() { // from class: ywe
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v17 */
                /* JADX WARN: Type inference failed for: r0v18 */
                /* JADX WARN: Type inference failed for: r0v4, types: [boolean, int] */
                /* JADX WARN: Type inference failed for: r12v10, types: [boolean] */
                /* JADX WARN: Type inference failed for: r17v6, types: [boolean] */
                /* JADX WARN: Type inference failed for: r22v1, types: [uu5] */
                /* JADX WARN: Type inference failed for: r22v3, types: [uu5] */
                /* JADX WARN: Type inference failed for: r22v5, types: [uu5] */
                /* JADX WARN: Type inference failed for: r5v10, types: [uu5] */
                /* JADX WARN: Type inference failed for: r5v11, types: [uu5] */
                /* JADX WARN: Type inference failed for: r5v13, types: [uu5] */
                /* JADX WARN: Type inference failed for: r5v14, types: [uu5] */
                /* JADX WARN: Type inference failed for: r5v15, types: [uu5] */
                /* JADX WARN: Type inference failed for: r5v18, types: [uu5] */
                /* JADX WARN: Type inference failed for: r5v21 */
                /* JADX WARN: Type inference failed for: r5v22 */
                /* JADX WARN: Type inference failed for: r5v23 */
                /* JADX WARN: Type inference failed for: r5v24 */
                /* JADX WARN: Type inference failed for: r5v25 */
                /* JADX WARN: Type inference failed for: r5v26 */
                /* JADX WARN: Type inference failed for: r5v27 */
                /* JADX WARN: Type inference failed for: r5v6, types: [uu5] */
                /* JADX WARN: Type inference failed for: r7v13, types: [boolean] */
                /* JADX WARN: Type inference failed for: r7v26 */
                /* JADX WARN: Type inference failed for: r7v28 */
                /* JADX WARN: Type inference failed for: r7v32 */
                /* JADX WARN: Type inference failed for: r7v39 */
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    boolean z4;
                    e00 e00Var;
                    d0e d0eVar2;
                    boolean z5;
                    d0e d0eVar3;
                    int i5;
                    ?? r5;
                    ?? r0;
                    boolean z6;
                    boolean z7;
                    pr9 pr9Var;
                    float f2;
                    float f3;
                    sr9 sr9VarG0;
                    long jC;
                    ?? r7;
                    ?? r6;
                    ?? r8;
                    uu5 uu5Var2 = (uu5) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    if (uu5Var2.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                        wa9 wa9VarC = tn1.c(xe8.u, false);
                        int iHashCode = Long.hashCode(uu5Var2.U);
                        scb scbVarM = uu5Var2.m();
                        pr9 pr9Var2 = pr9.q;
                        sr9 sr9VarF0 = v7h.f0(uu5Var2, pr9Var2);
                        u03.d.getClass();
                        uu5Var2.m0();
                        boolean z8 = uu5Var2.T;
                        za7 za7Var = ci7.l0;
                        if (z8) {
                            uu5Var2.l(za7Var);
                        } else {
                            uu5Var2.w0();
                        }
                        e00 e00Var2 = akd.y;
                        tl8.P(e00Var2, uu5Var2, wa9VarC);
                        e00 e00Var3 = akd.x;
                        tl8.P(e00Var3, uu5Var2, scbVarM);
                        Integer numValueOf = Integer.valueOf(iHashCode);
                        e00 e00Var4 = akd.z;
                        tl8.P(e00Var4, uu5Var2, numValueOf);
                        tl8.K(uu5Var2);
                        e00 e00Var5 = akd.w;
                        tl8.P(e00Var5, uu5Var2, sr9VarF0);
                        d0e d0eVar4 = d0eVar;
                        String str3 = d0eVar4.k;
                        int i6 = d0eVar4.a;
                        if (str3 == null) {
                            str3 = str2;
                        }
                        boolean z9 = z;
                        if (!z9) {
                            str3 = null;
                        }
                        float f4 = f;
                        if (str3 == null) {
                            uu5Var2.i0(1440090199);
                            uu5Var2.r(false);
                            e00Var = e00Var5;
                            d0eVar2 = d0eVar4;
                            z4 = z9;
                        } else {
                            uu5Var2.i0(1440090200);
                            hv6 hv6Var = new hv6((Context) uu5Var2.k(st.b));
                            hv6Var.c = str3;
                            kv6 kv6VarA = hv6Var.a();
                            yn1 yn1Var = yn1.a;
                            z4 = z9;
                            e00Var = e00Var5;
                            d0eVar2 = d0eVar4;
                            qgl.a(kv6VarA, null, h8e.k(yn1Var.b(pr9Var2), f4), s73.a, uu5Var2, 1572912, 1976);
                            zk4 zk4Var = sl8.a;
                            List listO = bn1.O(new wl2(wl2.c(0.92f, ((pl8) uu5Var2.k(zk4Var)).a.p)), new wl2(wl2.c(0.84f, ((pl8) uu5Var2.k(zk4Var)).a.p)), new wl2(wl2.c(0.78f, ((pl8) uu5Var2.k(zk4Var)).a.p)));
                            boolean z10 = uu5Var2.k(x13.j) == eh7.t;
                            sr9 sr9VarB = yn1Var.b(pr9Var2);
                            if (z10) {
                                listO = ql2.j1(listO);
                            }
                            tn1.a(0, uu5Var2, v76.v(sr9VarB, new fv7(listO, null, 0L, 9187343239835811840L), null, 6));
                            uu5Var2.r(false);
                        }
                        sr9 sr9VarF1 = leg.F0(ttf.f(pr9Var2, 1.0f), 12.0f);
                        qg1 qg1Var = xe8.E;
                        ce0 ce0Var = jn4.a;
                        xhd xhdVarA = uhd.a(ce0Var, qg1Var, uu5Var2, 48);
                        int iHashCode2 = Long.hashCode(uu5Var2.U);
                        scb scbVarM2 = uu5Var2.m();
                        sr9 sr9VarF2 = v7h.f0(uu5Var2, sr9VarF1);
                        uu5Var2.m0();
                        if (uu5Var2.T) {
                            uu5Var2.l(za7Var);
                        } else {
                            uu5Var2.w0();
                        }
                        tl8.P(e00Var2, uu5Var2, xhdVarA);
                        tl8.P(e00Var3, uu5Var2, scbVarM2);
                        tb2.x(iHashCode2, uu5Var2, e00Var4, uu5Var2);
                        tl8.P(e00Var, uu5Var2, sr9VarF2);
                        d0e d0eVar5 = d0eVar2;
                        e00 e00Var6 = e00Var;
                        gjg.a(ttf.q(pr9Var2, 44.0f, 66.0f), new z3g(8.0f, 8.0f, 8.0f, 8.0f), akd.n(uu5Var2).r, 0L, 0.0f, 0.0f, null, ul8.N(54139317, new hm(d0eVar5, str, f4), uu5Var2), uu5Var2, 12582918, 120);
                        ayc.k(uu5Var2, ttf.t(pr9Var2, 12.0f));
                        if (1.0f <= 0.0d) {
                            h17.a("invalid weight; must be greater than zero");
                        }
                        xj7 xj7Var = new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                        bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
                        int iHashCode3 = Long.hashCode(uu5Var2.U);
                        scb scbVarM3 = uu5Var2.m();
                        sr9 sr9VarF3 = v7h.f0(uu5Var2, xj7Var);
                        uu5Var2.m0();
                        if (uu5Var2.T) {
                            uu5Var2.l(za7Var);
                        } else {
                            uu5Var2.w0();
                        }
                        tl8.P(e00Var2, uu5Var2, bo2VarA);
                        tl8.P(e00Var3, uu5Var2, scbVarM3);
                        tb2.x(iHashCode3, uu5Var2, e00Var4, uu5Var2);
                        tl8.P(e00Var6, uu5Var2, sr9VarF3);
                        String strE0 = d0eVar5.d;
                        if (strE0 == null) {
                            if (i6 == 0) {
                                strE0 = cg5.l(uu5Var2, -276190000, R.string.season_specials, uu5Var2, false);
                            } else {
                                uu5Var2.i0(-276095977);
                                strE0 = ual.e0(R.string.season_number_label, new Object[]{Integer.valueOf(i6)}, uu5Var2);
                                uu5Var2.r(false);
                            }
                        }
                        t5h t5hVar = akd.o(uu5Var2).k;
                        String str4 = strE0;
                        po5 po5Var = po5.y;
                        r4h.b(str4, null, wl2.c(f4, akd.n(uu5Var2).q), null, 0L, null, po5Var, 0L, null, null, 0L, 2, false, 1, 0, null, t5hVar, uu5Var2, 1572864, 24960, 110522);
                        uu5 uu5Var3 = uu5Var2;
                        ayc.k(uu5Var3, ttf.h(pr9Var2, 2.0f));
                        uu5Var3.i0(960941831);
                        StringBuilder sb = new StringBuilder();
                        ea8 ea8Var = d0eVar5.f;
                        if (ea8Var != null) {
                            sb.append(ea8Var.q.getYear());
                        }
                        int i7 = i3;
                        if (i7 > 0) {
                            uu5Var3.i0(-1110273178);
                            if (sb.length() > 0) {
                                sb.append(" · ");
                            }
                            sb.append(ual.V(R.plurals.episodes_count_short, i7, new Object[]{Integer.valueOf(i7)}, uu5Var3));
                            z5 = false;
                            uu5Var3.r(false);
                        } else {
                            z5 = false;
                            uu5Var3.i0(-1110086744);
                            uu5Var3.r(false);
                        }
                        String string = sb.toString();
                        uu5Var3.r(z5);
                        if (string.length() > 0) {
                            uu5Var3.i0(-275178780);
                            d0eVar3 = d0eVar5;
                            boolean z11 = z5;
                            i5 = i7;
                            r4h.b(string, null, wl2.c((z4 ? 0.85f : 0.6f) * f4, akd.n(uu5Var3).q), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var3).o, uu5Var3, 0, 0, 131066);
                            uu5 uu5Var4 = uu5Var3;
                            uu5Var4.r(z11);
                            r0 = z11;
                            r5 = uu5Var4;
                        } else {
                            d0eVar3 = d0eVar5;
                            i5 = i7;
                            boolean z12 = z5;
                            uu5Var3.i0(-274849560);
                            uu5Var3.r(z12);
                            r0 = z12;
                            r5 = uu5Var3;
                        }
                        boolean z13 = z3;
                        if (z13) {
                            bvc.p(6.0f, -274761923, r5, r5, pr9Var2);
                            xhd xhdVarA2 = uhd.a(ce0Var, qg1Var, r5, 48);
                            int iHashCode4 = Long.hashCode(r5.U);
                            scb scbVarM4 = r5.m();
                            sr9 sr9VarF4 = v7h.f0(r5, pr9Var2);
                            r5.m0();
                            if (r5.T) {
                                r5.l(za7Var);
                            } else {
                                r5.w0();
                            }
                            tl8.P(e00Var2, r5, xhdVarA2);
                            tl8.P(e00Var3, r5, scbVarM4);
                            tb2.x(iHashCode4, r5, e00Var4, r5);
                            tl8.P(e00Var6, r5, sr9VarF4);
                            ?? r22 = r5;
                            rs6.a(nsh.j(), null, ttf.p(pr9Var2, 14.0f), wl2.c(0.5f, akd.n(r5).q), r22, 48, 0);
                            ayc.k(r22, ttf.t(pr9Var2, 4.0f));
                            pr9Var = pr9Var2;
                            z6 = z13;
                            r4h.b(ual.d0(R.string.dropped, r22), null, wl2.c(0.5f, akd.n(r22).q), null, 0L, null, po5Var, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(r22).o, r22, 1572864, 0, 131002);
                            ?? r9 = r22;
                            r9.r(true);
                            r9.r(r0);
                            r7 = r0;
                            z7 = true;
                            f2 = 2.0f;
                            r6 = r9;
                        } else {
                            z6 = z13;
                            int i8 = i5;
                            if (i8 > 0) {
                                bvc.p(8.0f, -273672552, r5, r5, r0);
                                xhd xhdVarA3 = uhd.a(ce0Var, qg1Var, r5, 48);
                                int iHashCode5 = Long.hashCode(r5.U);
                                scb scbVarM5 = r5.m();
                                sr9 sr9VarF5 = v7h.f0(r5, r0);
                                r5.m0();
                                if (r5.T) {
                                    r5.l(za7Var);
                                } else {
                                    r5.w0();
                                }
                                tl8.P(e00Var2, r5, xhdVarA3);
                                tl8.P(e00Var3, r5, scbVarM5);
                                tb2.x(iHashCode5, r5, e00Var4, r5);
                                tl8.P(e00Var6, r5, sr9VarF5);
                                int i9 = i4;
                                zz zzVarB = b00.b(zsk.t(i9 / i8, 0.0f, 1.0f), ayc.o0(400, r0, nl4.d, 2), "seasonProgress", null, r5, 3072, 20);
                                boolean zG = r5.g(zzVarB);
                                Object objT2 = r5.T();
                                if (zG || objT2 == a13.a) {
                                    objT2 = new e6(zzVarB, (byte) 13);
                                    r5.t0(objT2);
                                }
                                et5 et5Var3 = (et5) objT2;
                                if (1.0f <= 0.0d) {
                                    h17.a("invalid weight; must be greater than zero");
                                }
                                ?? r23 = r5;
                                r4c.c(et5Var3, ttf.h(new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 5.0f), 0L, wl2.c(0.1f, akd.n(r5).q), 1, 0.0f, null, r23, 0, 100);
                                ayc.k(r23, ttf.t(r0, 8.0f));
                                if (z4) {
                                    r23.i0(-482182347);
                                    f3 = 2.0f;
                                    sr9VarG0 = leg.G0(v76.w(dtk.g(r0, khd.b(6.0f)), wl2.c(0.85f, akd.n(r23).p), qt.e), 6.0f, 2.0f);
                                    r23.r(false);
                                } else {
                                    f3 = 2.0f;
                                    r23.i0(-481843331);
                                    r23.r(false);
                                    sr9VarG0 = r0;
                                }
                                xhd xhdVarA4 = uhd.a(ce0Var, qg1Var, r23, 48);
                                int iHashCode6 = Long.hashCode(r23.U);
                                scb scbVarM6 = r23.m();
                                sr9 sr9VarF6 = v7h.f0(r23, sr9VarG0);
                                r23.m0();
                                if (r23.T) {
                                    r23.l(za7Var);
                                } else {
                                    r23.w0();
                                }
                                tl8.P(e00Var2, r23, xhdVarA4);
                                tl8.P(e00Var3, r23, scbVarM6);
                                tb2.x(iHashCode6, r23, e00Var4, r23);
                                tl8.P(e00Var6, r23, sr9VarF6);
                                String str5 = hoe.U(i9, r23) + "/" + i8;
                                t5h t5hVar2 = akd.o(r23).o;
                                if (i9 > 0) {
                                    r23.i0(-2031570112);
                                    jC = akd.n(r23).a;
                                    r23.r(false);
                                } else {
                                    r23.i0(-2031451413);
                                    jC = wl2.c(0.6f, akd.n(r23).q);
                                    r23.r(false);
                                }
                                f2 = f3;
                                pr9Var = r0;
                                r4h.b(str5, null, jC, null, 0L, null, po5Var, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar2, r23, 1572864, 0, 131002);
                                ?? r10 = r23;
                                r7 = 0;
                                z7 = true;
                                lra.x(r10, true, true, false);
                                r6 = r10;
                            } else {
                                ?? r11 = r0;
                                z7 = true;
                                pr9Var = r0;
                                f2 = 2.0f;
                                r5.i0(-271086904);
                                r5.r(r11);
                                r6 = r5;
                                r7 = r11;
                            }
                        }
                        r6.r(z7);
                        pr9 pr9Var3 = pr9Var;
                        ?? r24 = r6;
                        c6e.n(d0eVar3, h0eVar, leg.J0(pr9Var3, 8.0f, 0.0f, 0.0f, 0.0f, 14), r24, 384, 0);
                        ?? r12 = r24;
                        ayc.k(r12, ttf.t(pr9Var3, 8.0f));
                        if (z2) {
                            r12.i0(1602277963);
                            r4c.a(ttf.p(pr9Var3, 16.0f), akd.n(r12).a, f2, 0L, 0, 0.0f, r12, 390, 56);
                            ?? r13 = r12;
                            r13.r(r7);
                            r8 = r13;
                        } else {
                            ?? r14 = r7;
                            r12.i0(1602500977);
                            rs6.a(lt4.H(), ual.d0(R.string.view_season, r12), ttf.p(pr9Var3, 20.0f), wl2.c(z6 ? 0.2f : 0.4f, akd.n(r12).q), r12, 0, 0);
                            r12.r(r14);
                            r8 = r12;
                        }
                        r8.r(z7);
                        r8.r(z7);
                    } else {
                        uu5Var2.b0();
                    }
                    return woi.a;
                }
            }, uu5Var), uu5Var, 12582912, 120);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ol1(d0eVar, str, str2, z, h0eVar, z2, et5Var, et5Var2, i);
        }
    }

    public static final boolean l0(ecb ecbVar, boolean z) {
        if (z) {
            Iterator<E> it = ecbVar.y.iterator();
            int i = 0;
            while (it.hasNext()) {
                i += ((cv3) it.next()).b;
            }
            if (i >= 3) {
                return true;
            }
        }
        return false;
    }

    public static final void m(final d0e d0eVar, final h0e h0eVar, final boolean z, et5 et5Var, et5 et5Var2, uu5 uu5Var, int i) {
        uu5Var.k0(755217555);
        int i2 = i | (uu5Var.i(d0eVar) ? 4 : 2) | (uu5Var.i(h0eVar) ? 32 : 16) | (uu5Var.h(z) ? 256 : 128) | (uu5Var.i(et5Var) ? 2048 : 1024) | (uu5Var.i(et5Var2) ? 16384 : 8192);
        if (uu5Var.Y(i2 & 1, (i2 & 9363) != 9362)) {
            l76 l76Var = (l76) uu5Var.k(x13.h);
            zzd zzdVarJ0 = p7b.j0(d0eVar, h0eVar);
            final int i3 = zzdVarJ0.a;
            final int i4 = zzdVarJ0.b;
            final boolean z2 = zzdVarJ0.d;
            boolean z3 = i4 > 0;
            final boolean z4 = zzdVarJ0.c;
            final float f = z4 ? 0.5f : 1.0f;
            sr9 sr9VarH = b3.h(12.0f, 12.0f, 12.0f, 12.0f, ttf.f(pr9.q, 1.0f));
            boolean zI = ((i2 & 896) == 256) | uu5Var.i(l76Var) | ((i2 & 57344) == 16384);
            Object objT = uu5Var.T();
            if (zI || objT == a13.a) {
                objT = new vm1(z, l76Var, et5Var2, (byte) 1);
                uu5Var.t0(objT);
            }
            final boolean z5 = z3;
            gjg.a(ayc.s(sr9VarH, false, null, null, null, (et5) objT, et5Var, 239), new z3g(12.0f, 12.0f, 12.0f, 12.0f), wl2.c(0.3f, ((pl8) uu5Var.k(sl8.a)).a.r), 0L, 0.0f, 0.0f, null, ul8.N(948250030, new ut5() { // from class: xwe
                /* JADX WARN: Code duplicated, block: B:45:0x033f  */
                /* JADX WARN: Code duplicated, block: B:46:0x0343  */
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    za7 za7Var;
                    pr9 pr9Var;
                    boolean z6;
                    uu5 uu5Var2;
                    boolean z7;
                    float f2;
                    uu5 uu5Var3 = (uu5) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    if (uu5Var3.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                        pr9 pr9Var2 = pr9.q;
                        sr9 sr9VarG0 = leg.G0(ttf.f(pr9Var2, 1.0f), 16.0f, 12.0f);
                        qg1 qg1Var = xe8.E;
                        ce0 ce0Var = jn4.a;
                        xhd xhdVarA = uhd.a(ce0Var, qg1Var, uu5Var3, 48);
                        int iHashCode = Long.hashCode(uu5Var3.U);
                        scb scbVarM = uu5Var3.m();
                        sr9 sr9VarF0 = v7h.f0(uu5Var3, sr9VarG0);
                        u03.d.getClass();
                        uu5Var3.m0();
                        boolean z8 = uu5Var3.T;
                        za7 za7Var2 = ci7.l0;
                        if (z8) {
                            uu5Var3.l(za7Var2);
                        } else {
                            uu5Var3.w0();
                        }
                        e00 e00Var = akd.y;
                        tl8.P(e00Var, uu5Var3, xhdVarA);
                        e00 e00Var2 = akd.x;
                        tl8.P(e00Var2, uu5Var3, scbVarM);
                        Integer numValueOf = Integer.valueOf(iHashCode);
                        e00 e00Var3 = akd.z;
                        tl8.P(e00Var3, uu5Var3, numValueOf);
                        tl8.K(uu5Var3);
                        e00 e00Var4 = akd.w;
                        tl8.P(e00Var4, uu5Var3, sr9VarF0);
                        d0e d0eVar2 = d0eVar;
                        String strE0 = d0eVar2.d;
                        int i5 = d0eVar2.a;
                        if (strE0 == null) {
                            if (i5 == 0) {
                                strE0 = cg5.l(uu5Var3, 695343240, R.string.season_specials, uu5Var3, false);
                            } else {
                                uu5Var3.i0(695429327);
                                strE0 = ual.e0(R.string.season_number_label, new Object[]{Integer.valueOf(i5)}, uu5Var3);
                                uu5Var3.r(false);
                            }
                        }
                        t5h t5hVar = akd.o(uu5Var3).k;
                        po5 po5Var = po5.y;
                        r4h.b(strE0, new xj7(1.0f, true), wl2.c(f, akd.n(uu5Var3).q), null, 0L, null, po5Var, 0L, null, null, 0L, 2, false, 1, 0, null, t5hVar, uu5Var3, 1572864, 24960, 110520);
                        c6e.n(d0eVar2, h0eVar, null, uu5Var3, 0, 4);
                        ayc.k(uu5Var3, ttf.t(pr9Var2, 12.0f));
                        sr9 sr9VarV = ttf.v(pr9Var2, 56.0f, 0.0f, 2);
                        wa9 wa9VarC = tn1.c(xe8.z, false);
                        int iHashCode2 = Long.hashCode(uu5Var3.U);
                        scb scbVarM2 = uu5Var3.m();
                        sr9 sr9VarF1 = v7h.f0(uu5Var3, sr9VarV);
                        uu5Var3.m0();
                        if (uu5Var3.T) {
                            za7Var = za7Var2;
                            uu5Var3.l(za7Var);
                        } else {
                            za7Var = za7Var2;
                            uu5Var3.w0();
                        }
                        tl8.P(e00Var, uu5Var3, wa9VarC);
                        tl8.P(e00Var2, uu5Var3, scbVarM2);
                        tb2.x(iHashCode2, uu5Var3, e00Var3, uu5Var3);
                        tl8.P(e00Var4, uu5Var3, sr9VarF1);
                        boolean z9 = z4;
                        if (z) {
                            uu5Var3.i0(-1169814169);
                            r4c.a(ttf.p(pr9Var2, 16.0f), akd.n(uu5Var3).a, 2.0f, 0L, 0, 0.0f, uu5Var3, 390, 56);
                            uu5Var2 = uu5Var3;
                            uu5Var2.r(false);
                            pr9Var = pr9Var2;
                            z6 = z9;
                        } else {
                            if (z9) {
                                uu5Var3.i0(-37727358);
                                xhd xhdVarA2 = uhd.a(ce0Var, qg1Var, uu5Var3, 48);
                                int iHashCode3 = Long.hashCode(uu5Var3.U);
                                scb scbVarM3 = uu5Var3.m();
                                sr9 sr9VarF2 = v7h.f0(uu5Var3, pr9Var2);
                                uu5Var3.m0();
                                if (uu5Var3.T) {
                                    uu5Var3.l(za7Var);
                                } else {
                                    uu5Var3.w0();
                                }
                                tl8.P(e00Var, uu5Var3, xhdVarA2);
                                tl8.P(e00Var2, uu5Var3, scbVarM3);
                                tb2.x(iHashCode3, uu5Var3, e00Var3, uu5Var3);
                                tl8.P(e00Var4, uu5Var3, sr9VarF2);
                                rs6.a(nsh.j(), ual.d0(R.string.dropped, uu5Var3), ttf.p(pr9Var2, 14.0f), wl2.c(0.5f, akd.n(uu5Var3).q), uu5Var3, 0, 0);
                                ayc.k(uu5Var3, ttf.t(pr9Var2, 4.0f));
                                z6 = z9;
                                pr9Var = pr9Var2;
                                r4h.b(ual.d0(R.string.dropped, uu5Var3), null, wl2.c(0.5f, akd.n(uu5Var3).q), null, 0L, null, po5Var, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var3).o, uu5Var3, 1572864, 0, 131002);
                                uu5Var2 = uu5Var3;
                                uu5Var2.r(true);
                                uu5Var2.r(false);
                                z7 = true;
                            } else {
                                pr9Var = pr9Var2;
                                z6 = z9;
                                boolean z10 = z2;
                                int i6 = i3;
                                if (z10 || z5) {
                                    uu5Var3.i0(-1168428097);
                                    r4h.b(hoe.U(z10 ? i6 : i4, uu5Var3) + "/" + i6, null, ((hc2) uu5Var3.k(p6h.g)).i, null, 0L, null, po5Var, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var3).o, uu5Var3, 1572864, 0, 131002);
                                    uu5Var2 = uu5Var3;
                                    uu5Var2.r(false);
                                } else {
                                    uu5Var3.i0(-1168052780);
                                    r4h.b(ual.V(R.plurals.episodes_count_short, i6, new Object[]{Integer.valueOf(i6)}, uu5Var3), null, wl2.c(0.6f, akd.n(uu5Var3).q), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var3).o, uu5Var3, 0, 0, 131066);
                                    uu5Var2 = uu5Var3;
                                    uu5Var2.r(false);
                                }
                            }
                            uu5Var2.r(z7);
                            pr9 pr9Var3 = pr9Var;
                            ayc.k(uu5Var2, ttf.t(pr9Var3, 4.0f));
                            jw6 jw6VarH = lt4.H();
                            String strD0 = ual.d0(R.string.view_season, uu5Var2);
                            sr9 sr9VarP = ttf.p(pr9Var3, 20.0f);
                            long j = akd.n(uu5Var2).q;
                            if (z6) {
                                f2 = 0.2f;
                            } else {
                                f2 = 0.4f;
                            }
                            rs6.a(jw6VarH, strD0, sr9VarP, wl2.c(f2, j), uu5Var2, 0, 0);
                            uu5Var2.r(z7);
                        }
                        z7 = true;
                        uu5Var2.r(z7);
                        pr9 pr9Var4 = pr9Var;
                        ayc.k(uu5Var2, ttf.t(pr9Var4, 4.0f));
                        jw6 jw6VarH2 = lt4.H();
                        String strD1 = ual.d0(R.string.view_season, uu5Var2);
                        sr9 sr9VarP2 = ttf.p(pr9Var4, 20.0f);
                        long j2 = akd.n(uu5Var2).q;
                        if (z6) {
                            f2 = 0.2f;
                        } else {
                            f2 = 0.4f;
                        }
                        rs6.a(jw6VarH2, strD1, sr9VarP2, wl2.c(f2, j2), uu5Var2, 0, 0);
                        uu5Var2.r(z7);
                    } else {
                        uu5Var3.b0();
                    }
                    return woi.a;
                }
            }, uu5Var), uu5Var, 12582912, 120);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ob((Object) d0eVar, (Object) h0eVar, z, et5Var, et5Var2, i, (byte) 25);
        }
    }

    public static final int m0(lm9 lm9Var) {
        return System.identityHashCode(lm9Var);
    }

    public static final void n(final d0e d0eVar, final h0e h0eVar, sr9 sr9Var, uu5 uu5Var, final int i, final int i2) {
        final sr9 sr9Var2;
        f0d f0dVarW;
        ut5 ut5Var;
        uu5Var.k0(107219668);
        int i3 = (uu5Var.i(d0eVar) ? 4 : 2) | i | (uu5Var.i(h0eVar) ? 32 : 16);
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= uu5Var.g(sr9Var) ? 256 : 128;
        }
        if (uu5Var.Y(i3 & 1, (i3 & 147) != 146)) {
            if (i4 != 0) {
                sr9Var = pr9.q;
            }
            final sr9 sr9Var3 = sr9Var;
            if (h0eVar == null) {
                f0dVarW = uu5Var.w();
                if (f0dVarW == null) {
                    return;
                }
                final byte b = 0;
                ut5Var = new ut5() { // from class: zwe
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        byte b2 = b;
                        woi woiVar = woi.a;
                        short s = i;
                        switch (b2) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iK = nal.K(s | 1);
                                c6e.n(d0eVar, h0eVar, sr9Var3, (uu5) obj, iK, i2);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iK2 = nal.K(s | 1);
                                c6e.n(d0eVar, h0eVar, sr9Var3, (uu5) obj, iK2, i2);
                                break;
                        }
                        return woiVar;
                    }
                };
            } else {
                r9g.c(p7b.j0(d0eVar, h0eVar).e, false, sr9Var3, false, false, h0eVar.g, false, h0eVar.e, h0eVar.f, null, uu5Var, (i3 & 896) | 48, 600);
                sr9Var2 = sr9Var3;
            }
            f0dVarW.d = ut5Var;
        }
        uu5Var.b0();
        sr9Var2 = sr9Var;
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            final byte b2 = 1;
            ut5Var = new ut5() { // from class: zwe
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    byte b3 = b2;
                    woi woiVar = woi.a;
                    short s = i;
                    switch (b3) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iK = nal.K(s | 1);
                            c6e.n(d0eVar, h0eVar, sr9Var2, (uu5) obj, iK, i2);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iK2 = nal.K(s | 1);
                            c6e.n(d0eVar, h0eVar, sr9Var2, (uu5) obj, iK2, i2);
                            break;
                    }
                    return woiVar;
                }
            };
            f0dVarW.d = ut5Var;
        }
    }

    public static final boolean n0(KeyEvent keyEvent) {
        InputDevice device = keyEvent.getDevice();
        return (device == null || device.isVirtual() || device.getKeyboardType() != 2 || (keyEvent.getFlags() & 2) == 2) ? false : true;
    }

    public static final void o(final v2 v2Var, final boolean z, Integer num, final String str, final String str2, final tdb tdbVar, final Integer num2, boolean z2, final boolean z3, final gt5 gt5Var, final gt5 gt5Var2, et5 et5Var, uu5 uu5Var, int i) {
        boolean z4;
        uu5Var.k0(1609469770);
        int i2 = i | (uu5Var.i(v2Var) ? 4 : 2) | (uu5Var.h(z) ? 32 : 16) | (uu5Var.g(num) ? 256 : 128) | (uu5Var.g(str) ? 2048 : 1024) | (uu5Var.g(str2) ? 16384 : 8192) | (uu5Var.g(tdbVar) ? 131072 : 65536) | (uu5Var.g(num2) ? 1048576 : 524288) | (uu5Var.h(z2) ? 8388608 : 4194304) | (uu5Var.h(z3) ? 67108864 : 33554432) | (uu5Var.i(gt5Var) ? 536870912 : 268435456);
        if (uu5Var.Y(i2 & 1, ((306783379 & i2) == 306783378 && (((uu5Var.i(gt5Var2) ? (char) 4 : (char) 2) | (uu5Var.i(et5Var) ? ' ' : (char) 16)) & 19) == 18) ? false : true)) {
            wzi wziVarA = zl9.a(uu5Var);
            s0e s0eVar = (s0e) d26.R(r1d.a(s0e.class), wziVarA, null, (szi) uu5Var.k(zl9.a), v76.I(wziVarA), uu5Var);
            final e4a e4aVarB = zsk.B(s0eVar.c, uu5Var);
            int i3 = 458752 & i2;
            int i4 = 29360128 & i2;
            int i5 = i2 & 896;
            boolean zG = uu5Var.g(v2Var) | (i3 == 131072) | (i4 == 8388608) | (i5 == 256);
            Object objT = uu5Var.T();
            Object obj = a13.a;
            if (zG || objT == obj) {
                objT = Integer.valueOf(p7b.l0(v2Var, tdbVar, z2, num, false));
                uu5Var.t0(objT);
            }
            int iIntValue = ((Number) objT).intValue();
            boolean zG2 = uu5Var.g(v2Var) | (i3 == 131072) | (i4 == 8388608) | (i5 == 256);
            Object objT2 = uu5Var.T();
            if (zG2 || objT2 == obj) {
                objT2 = tl8.B(null);
                uu5Var.t0(objT2);
            }
            e4a e4aVar = (e4a) objT2;
            Boolean boolValueOf = Boolean.valueOf(z2);
            boolean zG3 = uu5Var.g(e4aVar) | uu5Var.i(v2Var) | (i3 == 131072) | (i4 == 8388608) | (i5 == 256);
            Object objT3 = uu5Var.T();
            if (zG3 || objT3 == obj) {
                z4 = false;
                objT3 = new lxe(v2Var, tdbVar, z2, num, e4aVar, null);
                e4aVar = e4aVar;
                uu5Var.t0(objT3);
            } else {
                z4 = false;
            }
            jn4.k(v2Var, tdbVar, boolValueOf, num, (ut5) objT3, uu5Var);
            Integer num3 = (Integer) e4aVar.getValue();
            if (num3 != null) {
                iIntValue = num3.intValue();
            }
            Integer numValueOf = Integer.valueOf(iIntValue);
            if (iIntValue <= 0) {
                numValueOf = null;
            }
            String strB = numValueOf != null ? nxb.b(numValueOf.intValue(), z4) : null;
            if (strB == null) {
                strB = "";
            }
            jz1.e("seasons", ual.d0(R.string.seasons, uu5Var), null, Integer.valueOf(v2Var.b()), ul8.N(-607495402, new wg2((Object) strB, (Object) s0eVar, (Object) et5Var, (Object) e4aVarB, z3, (byte) 6), uu5Var), ul8.N(-1369807475, new vt5() { // from class: twe
                @Override // defpackage.vt5
                public final Object g(Object obj2, Object obj3, Object obj4) {
                    uu5 uu5Var2 = (uu5) obj3;
                    int iIntValue2 = ((Integer) obj4).intValue();
                    ((do2) obj2).getClass();
                    boolean z5 = false;
                    if (uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                        boolean z6 = z;
                        v2 v2Var2 = v2Var;
                        if (z6 && v2Var2.isEmpty()) {
                            z5 = true;
                        }
                        Boolean boolValueOf2 = Boolean.valueOf(z5);
                        Object objT4 = uu5Var2.T();
                        if (objT4 == a13.a) {
                            objT4 = new rne((byte) 11);
                            uu5Var2.t0(objT4);
                        }
                        rn3.b(boolValueOf2, null, (gt5) objT4, null, "seasonsTransition", null, ul8.N(1517583274, new q1e(z3, v2Var2, tdbVar, num2, gt5Var, gt5Var2, str, str2, e4aVarB), uu5Var2), uu5Var2, 1597824, 42);
                    } else {
                        uu5Var2.b0();
                    }
                    return woi.a;
                }
            }, uu5Var), uu5Var, 221190, 4);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new xr3(v2Var, z, num, str, str2, tdbVar, num2, z2, z3, gt5Var, gt5Var2, et5Var, i);
        }
    }

    public static final boolean o0(KeyEvent keyEvent) {
        return (keyEvent.getFlags() & 2) == 2;
    }

    /* JADX WARN: Code duplicated, block: B:71:0x0108  */
    /* JADX WARN: Code duplicated, block: B:80:0x011d  */
    public static final void p(final asf asfVar, final boolean z, final et5 et5Var, final fje fjeVar, sr9 sr9Var, boolean z2, final v5e v5eVar, ll1 ll1Var, s1b s1bVar, cz2 cz2Var, final cz2 cz2Var2, uu5 uu5Var, final int i) {
        int i2;
        fje fjeVar2;
        final sr9 sr9Var2;
        final boolean z3;
        final ll1 ll1Var2;
        final s1b s1bVar2;
        final cz2 cz2Var3;
        long j;
        int i3;
        sr9 sr9Var3;
        cz2 cz2Var4;
        s1b s1bVar3;
        ll1 ll1Var3;
        boolean z4;
        long j2;
        long j3;
        uu5Var.k0(1532041126);
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(asfVar) ? 4 : 2) | i;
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
            fjeVar2 = fjeVar;
            i2 |= uu5Var.g(fjeVar2) ? 2048 : 1024;
        } else {
            fjeVar2 = fjeVar;
        }
        int i4 = i2 | 221184;
        if ((1572864 & i) == 0) {
            i4 |= uu5Var.g(v5eVar) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i4 |= 4194304;
        }
        int i5 = i4 | 905969664;
        if (uu5Var.Y(i5 & 1, (306783379 & i5) != 306783378)) {
            uu5Var.d0();
            if ((i & 1) == 0 || uu5Var.D()) {
                x5e x5eVar = x5e.a;
                if (z) {
                    j = v5eVar.c;
                } else {
                    j = !z ? v5eVar.f : v5eVar.l;
                }
                ll1 ll1VarC = h8e.c(1.0f, j);
                s1b s1bVar4 = x5e.b;
                cz2 cz2VarN = ul8.N(-643804033, new x10((byte) 22, z), uu5Var);
                i3 = i5 & (-29360129);
                sr9Var3 = pr9.q;
                cz2Var4 = cz2VarN;
                s1bVar3 = s1bVar4;
                ll1Var3 = ll1VarC;
                z4 = true;
            } else {
                uu5Var.b0();
                z4 = z2;
                ll1Var3 = ll1Var;
                s1bVar3 = s1bVar;
                cz2Var4 = cz2Var;
                i3 = i5 & (-29360129);
                sr9Var3 = sr9Var;
            }
            uu5Var.s();
            uu5Var.i0(-1579573323);
            Object objT = uu5Var.T();
            Object obj = a13.a;
            if (objT == obj) {
                objT = tb2.h(uu5Var);
            }
            c3a c3aVar = (c3a) objT;
            uu5Var.r(false);
            ll1 ll1Var4 = ll1Var3;
            if (z4) {
                if (z) {
                    j2 = v5eVar.a;
                } else if (z) {
                    j2 = v5eVar.j;
                } else {
                    j2 = v5eVar.d;
                }
            } else if (z) {
                j2 = v5eVar.g;
            } else {
                j2 = v5eVar.j;
            }
            long j4 = j2;
            if (z4) {
                if (z) {
                    j3 = v5eVar.b;
                } else if (z) {
                    j3 = v5eVar.k;
                } else {
                    j3 = v5eVar.e;
                }
            } else if (z) {
                j3 = v5eVar.h;
            } else {
                j3 = v5eVar.k;
            }
            Object objT2 = uu5Var.T();
            if (objT2 == obj) {
                objT2 = new c4b(0);
                uu5Var.t0(objT2);
            }
            c4b c4bVar = (c4b) objT2;
            boolean zG = uu5Var.g(c3aVar);
            Object objT3 = uu5Var.T();
            if (zG || objT3 == obj) {
                objT3 = new lbc((byte) 28, (ja3) null, (Object) c3aVar, (Object) c4bVar);
                uu5Var.t0(objT3);
            }
            jn4.h((ut5) objT3, uu5Var, c3aVar);
            sr9 sr9VarA = ttf.a(qt.J(asfVar.b(1.0f, sr9Var3, true), new x65((Object) c4bVar, z, (byte) 2)), qr1.d, qr1.i());
            Object objT4 = uu5Var.T();
            if (objT4 == obj) {
                objT4 = new h1e((byte) 11);
                uu5Var.t0(objT4);
            }
            fje fjeVar3 = fjeVar2;
            boolean z5 = z4;
            gjg.b(z, et5Var, a8e.b(sr9VarA, false, (gt5) objT4), z5, fjeVar3, j4, j3, 0.0f, ll1Var4, c3aVar, ul8.N(-1208080836, new z5e(cz2Var4, cz2Var2, s1bVar3), uu5Var), uu5Var, ((i3 >> 3) & 126) | ((i3 >> 6) & 7168) | ((i3 << 3) & 57344), 384);
            z3 = z5;
            ll1Var2 = ll1Var4;
            cz2Var3 = cz2Var4;
            s1bVar2 = s1bVar3;
            sr9Var2 = sr9Var3;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
            z3 = z2;
            ll1Var2 = ll1Var;
            s1bVar2 = s1bVar;
            cz2Var3 = cz2Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: a6e
                @Override // defpackage.ut5
                public final Object p(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    c6e.p(asfVar, z, et5Var, fjeVar, sr9Var2, z3, v5eVar, ll1Var2, s1bVar2, cz2Var3, cz2Var2, (uu5) obj2, nal.K(i | 1));
                    return woi.a;
                }
            };
        }
    }

    public static final a4b p0(double d) {
        return new a4b(d);
    }

    public static final void q(cz2 cz2Var, cz2 cz2Var2, s1b s1bVar, uu5 uu5Var, int i) {
        uu5Var.k0(-1069265073);
        byte b = 4;
        int i2 = (uu5Var.i(cz2Var) ? 4 : 2) | i | (uu5Var.i(cz2Var2) ? 32 : 16) | (uu5Var.g(s1bVar) ? 256 : 128);
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            rg1 rg1Var = xe8.y;
            sr9 sr9VarE0 = leg.E0(pr9.q, s1bVar);
            wa9 wa9VarC = tn1.c(rg1Var, false);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarE0);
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
            r4h.a(wki.a(9, uu5Var), ul8.N(-1372614088, new hed(cz2Var, cz2Var2, jn4.i0(1, uu5Var), b), uu5Var), uu5Var, 48);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new z5e(cz2Var, cz2Var2, s1bVar, i);
        }
    }

    public static final void q0(mn7 mn7Var, k24 k24Var, boolean z, cte cteVar, bqc bqcVar, aqc aqcVar, wv0 wv0Var) {
        int iOrdinal = k24Var.ordinal();
        if (iOrdinal == 0) {
            mn7Var.s0("ratings", "ratings", new cz2(-1211202332, true, new w52((Object) cteVar, z, (Object) bqcVar, (Object) wv0Var, (byte) 8)));
        } else {
            if (iOrdinal != 1) {
                return;
            }
            mn7Var.s0("watch_providers", "watch_providers", new cz2(-33166757, true, new x65(z, (Object) aqcVar, (byte) 6)));
        }
    }

    public static final void r(fge fgeVar, et5 et5Var, qge qgeVar, gce gceVar, kie kieVar, gl glVar, uu5 uu5Var, int i) {
        gl glVar2;
        int i2;
        gl glVar3;
        uu5 uu5Var2 = uu5Var;
        et5Var.getClass();
        qgeVar.getClass();
        kieVar.getClass();
        uu5Var2.k0(-1046226686);
        byte b = 4;
        int i3 = i | (uu5Var2.e(fgeVar.ordinal()) ? 4 : 2) | (uu5Var2.i(et5Var) ? 32 : 16) | (uu5Var2.g(qgeVar) ? 256 : 128) | (uu5Var2.e(gceVar == null ? -1 : gceVar.ordinal()) ? 2048 : 1024) | (uu5Var2.i(kieVar) ? 16384 : 8192) | 65536;
        if (uu5Var2.Y(i3 & 1, (74899 & i3) != 74898)) {
            uu5Var2.d0();
            if ((i & 1) == 0 || uu5Var2.D()) {
                wzi wziVarA = zl9.a(uu5Var2);
                pzi pziVarR = d26.R(r1d.a(gl.class), wziVarA, null, (szi) uu5Var2.k(zl9.a), v76.I(wziVarA), uu5Var);
                uu5Var2 = uu5Var;
                i2 = i3 & (-458753);
                glVar3 = (gl) pziVarR;
            } else {
                uu5Var2.b0();
                i2 = i3 & (-458753);
                glVar3 = glVar;
            }
            uu5Var2.s();
            e4a e4aVarB = zsk.B(kieVar.i0, uu5Var2);
            e4a e4aVarB2 = zsk.B(glVar3.i, uu5Var2);
            qfe qfeVarQ = q6e.Q((lhe) e4aVarB.getValue(), (rkg) zsk.B(kieVar.j0, uu5Var2).getValue(), (zk) e4aVarB2.getValue(), uu5Var2);
            Object objT = uu5Var2.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = tl8.B(Boolean.FALSE);
                uu5Var2.t0(objT);
            }
            e4a e4aVar = (e4a) objT;
            if (((lhe) e4aVarB.getValue()).A) {
                uu5Var2.i0(439342089);
                List list = ((lhe) e4aVarB.getValue()).y;
                String str = ((lhe) e4aVarB.getValue()).z;
                boolean zI = uu5Var2.i(kieVar);
                Object objT2 = uu5Var2.T();
                if (zI || objT2 == jy1Var) {
                    objT2 = new q31(kieVar, b);
                    uu5Var2.t0(objT2);
                }
                gt5 gt5Var = (gt5) objT2;
                boolean zI2 = uu5Var2.i(kieVar);
                Object objT3 = uu5Var2.T();
                if (zI2 || objT3 == jy1Var) {
                    objT3 = new o31(kieVar, (byte) 7);
                    uu5Var2.t0(objT3);
                }
                dbb.l(list, str, gt5Var, (et5) objT3, uu5Var2, 0);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(439640960);
                uu5Var2.r(false);
            }
            if (((Boolean) e4aVar.getValue()).booleanValue()) {
                uu5Var2.i0(439683585);
                Object objT4 = uu5Var2.T();
                if (objT4 == jy1Var) {
                    objT4 = new atd(e4aVar, (byte) 18);
                    uu5Var2.t0(objT4);
                }
                q6e.k(kieVar, (et5) objT4, uu5Var2, ((i2 >> 12) & 14) | 48);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(439774880);
                uu5Var2.r(false);
            }
            lhe lheVar = (lhe) e4aVarB.getValue();
            zk zkVar = (zk) e4aVarB2.getValue();
            Object objT5 = uu5Var2.T();
            if (objT5 == jy1Var) {
                objT5 = new atd(e4aVar, (byte) 19);
                uu5Var2.t0(objT5);
            }
            int i4 = ((i2 >> 12) & 14) | 1572864 | ((i2 << 9) & 458752);
            uu5 uu5Var3 = uu5Var2;
            dr6 dr6VarP = q6e.P(kieVar, glVar3, lheVar, zkVar, qfeVarQ, qgeVar, (et5) objT5, null, uu5Var3, i4, 128);
            do7 do7VarA = fo7.a(0, 3, uu5Var3);
            m26.b(n86.q(uu5Var3), do7VarA, ul8.N(-1469830064, new jja(fgeVar, et5Var, (byte) 29), uu5Var3), v76.w(ttf.d(pr9.q, 1.0f), ((pl8) uu5Var3.k(sl8.a)).a.n, qt.e), ul8.N(-698462474, new rj1(fgeVar, dr6VarP, gceVar, qfeVarQ, do7VarA), uu5Var3), uu5Var3, 24960);
            glVar2 = glVar3;
        } else {
            uu5Var.b0();
            glVar2 = glVar;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new pg0((Object) fgeVar, (Object) et5Var, (Object) qgeVar, (Object) gceVar, (Object) kieVar, (Object) glVar2, i, (byte) 20);
        }
    }

    public static final String r0(ep1 ep1Var, long j, Charset charset) throws EOFException {
        int i;
        String str;
        if (j < 0 || j > 2147483647L) {
            ds.g(bjb.k(j, "byteCount (", ") is not within the range [0..2147483647)"));
            return null;
        }
        if (ep1Var.u < j) {
            StringBuilder sbU = bjb.u(j, "Buffer contains less bytes then required (byteCount: ", ", size: ");
            sbU.append(ep1Var.u);
            sbU.append(')');
            throw new EOFException(sbU.toString());
        }
        if (j == 0) {
            return "";
        }
        if (ep1Var.t()) {
            ds.i("Buffer is empty");
            return null;
        }
        p5e p5eVar = ep1Var.q;
        p5eVar.getClass();
        byte[] bArr = p5eVar.a;
        int i2 = p5eVar.b;
        if (p5eVar.c - i2 >= j) {
            i = (int) j;
            str = new String(bArr, i2, i, charset);
        } else {
            i = 0;
            str = null;
        }
        if (i != 0) {
            if (i < 0) {
                ds.r("Returned negative read bytes count");
                return null;
            }
            if (i > p5eVar.b()) {
                ds.r("Returned too many bytes");
                return null;
            }
            ep1Var.p(i);
        }
        return str == null ? new String(ul8.L(ep1Var, (int) j), charset) : str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void s(String str, cz2 cz2Var, uu5 uu5Var, int i) {
        int i2;
        cz2 cz2Var2;
        byte b;
        be0 be0Var;
        pg1 pg1Var;
        e00 e00Var;
        e00 e00Var2;
        e00 e00Var3;
        pr9 pr9Var;
        e00 e00Var4;
        za7 za7Var;
        boolean z;
        za7 za7Var2;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(1813557001);
        if ((i & 6) == 0) {
            i2 = i | (uu5Var2.g(str) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (uu5Var2.Y(i2 & 1, (i2 & 19) != 18)) {
            be0 be0Var2 = jn4.c;
            pg1 pg1Var2 = xe8.G;
            bo2 bo2VarA = zn2.a(be0Var2, pg1Var2, uu5Var2, 0);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            pr9 pr9Var2 = pr9.q;
            sr9 sr9VarF0 = v7h.f0(uu5Var2, pr9Var2);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z2 = uu5Var2.T;
            za7 za7Var3 = ci7.l0;
            if (z2) {
                uu5Var2.l(za7Var3);
            } else {
                uu5Var2.w0();
            }
            e00 e00Var5 = akd.y;
            tl8.P(e00Var5, uu5Var2, bo2VarA);
            e00 e00Var6 = akd.x;
            tl8.P(e00Var6, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var7 = akd.z;
            tl8.P(e00Var7, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var8 = akd.w;
            tl8.P(e00Var8, uu5Var2, sr9VarF0);
            if (str != null) {
                uu5Var2.i0(1937015305);
                e00Var4 = e00Var5;
                za7Var = za7Var3;
                e00Var = e00Var6;
                e00Var3 = e00Var7;
                e00Var2 = e00Var8;
                pg1Var = pg1Var2;
                be0Var = be0Var2;
                pr9Var = pr9Var2;
                r4h.b(str, leg.J0(pr9Var2, 16.0f, 0.0f, 0.0f, 8.0f, 6), ((hc2) uu5Var2.k(p6h.g)).i, null, 0L, null, po5.y, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(sl8.a)).b.m, uu5Var, (i2 & 14) | 1572912, 0, 131000);
                uu5Var2 = uu5Var;
                z = false;
                uu5Var2.r(false);
            } else {
                be0Var = be0Var2;
                pg1Var = pg1Var2;
                e00Var = e00Var6;
                e00Var2 = e00Var8;
                e00Var3 = e00Var7;
                pr9Var = pr9Var2;
                e00Var4 = e00Var5;
                za7Var = za7Var3;
                z = false;
                uu5Var2.i0(1937307759);
                uu5Var2.r(false);
            }
            pr9 pr9Var3 = pr9Var;
            sr9 sr9VarW = v76.w(b3.h(16.0f, 16.0f, 16.0f, 16.0f, ttf.f(pr9Var3, 1.0f)), ((pl8) uu5Var2.k(sl8.a)).a.F, qt.e);
            wa9 wa9VarC = tn1.c(xe8.u, z);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarW);
            uu5Var2.m0();
            if (uu5Var2.T) {
                za7Var2 = za7Var;
                uu5Var2.l(za7Var2);
            } else {
                za7Var2 = za7Var;
                uu5Var2.w0();
            }
            e00 e00Var9 = e00Var4;
            tl8.P(e00Var9, uu5Var2, wa9VarC);
            e00 e00Var10 = e00Var;
            tl8.P(e00Var10, uu5Var2, scbVarM2);
            e00 e00Var11 = e00Var3;
            tb2.x(iHashCode2, uu5Var2, e00Var11, uu5Var2);
            e00 e00Var12 = e00Var2;
            tl8.P(e00Var12, uu5Var2, sr9VarF1);
            bo2 bo2VarA2 = zn2.a(be0Var, pg1Var, uu5Var2, z ? 1 : 0);
            int iHashCode3 = Long.hashCode(uu5Var2.U);
            scb scbVarM3 = uu5Var2.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var2, pr9Var3);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var2);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var9, uu5Var2, bo2VarA2);
            tl8.P(e00Var10, uu5Var2, scbVarM3);
            tb2.x(iHashCode3, uu5Var2, e00Var11, uu5Var2);
            tl8.P(e00Var12, uu5Var2, sr9VarF2);
            cz2Var2 = cz2Var;
            bjb.v(6, cz2Var2, uu5Var2, true, true);
            uu5Var2.r(true);
            b = z;
        } else {
            cz2Var2 = cz2Var;
            b = 0;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new khe(str, cz2Var2, i, b);
        }
    }

    public static final String s0(List list, uu5 uu5Var, int i) {
        int i2;
        int i3;
        String strL;
        int i4;
        list.getClass();
        String str = (i & 1) != 0 ? " · " : "  ·  ";
        uu5Var.i0(-692718596);
        ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            qvf qvfVar = (qvf) it.next();
            qvfVar.getClass();
            if (qvfVar instanceof ovf) {
                uu5Var.i0(1844397485);
                uu5Var.r(false);
                strL = ((ovf) qvfVar).a;
            } else if (qvfVar instanceof pvf) {
                uu5Var.i0(1844398720);
                strL = ual.e0(R.string.smart_list_runtime_chip, new Object[]{((pvf) qvfVar).a}, uu5Var);
                uu5Var.r(false);
            } else if (qvfVar instanceof nvf) {
                uu5Var.i0(1844401448);
                int iOrdinal = ((nvf) qvfVar).a.ordinal();
                if (iOrdinal == 0) {
                    i4 = R.string.movies;
                } else if (iOrdinal == 1) {
                    i4 = R.string.shows;
                } else {
                    if (iOrdinal != 2) {
                        qp3.c();
                        return null;
                    }
                    i4 = R.string.smart_list_media_both;
                }
                strL = ual.d0(i4, uu5Var);
                uu5Var.r(false);
            } else {
                if (qvfVar.equals(lvf.a)) {
                    i2 = 1844403545;
                    i3 = R.string.smart_list_hide_watched;
                } else {
                    if (!qvfVar.equals(mvf.a)) {
                        throw q8k.g(1844396507, uu5Var, false);
                    }
                    i2 = 1844406301;
                    i3 = R.string.smart_list_hide_watchlisted;
                }
                strL = cg5.l(uu5Var, i2, i3, uu5Var, false);
            }
            arrayList.add(strL);
        }
        uu5Var.r(false);
        return ql2.R0(arrayList, str, null, null, null, 62);
    }

    public static final void t(v2 v2Var, tdb tdbVar, tdb tdbVar2, wv0 wv0Var, String str, Integer num, String str2, boolean z, gt5 gt5Var, sr9 sr9Var, uu5 uu5Var, int i) {
        gt5 gt5Var2;
        Integer numValueOf;
        boolean z2;
        boolean z3;
        Object es3Var;
        uw4 uw4Var;
        boolean z4;
        uu5Var.k0(1184505775);
        int i2 = i | (uu5Var.i(v2Var) ? 4 : 2) | (uu5Var.g(tdbVar) ? 32 : 16) | (uu5Var.g(tdbVar2) ? 256 : 128) | (uu5Var.e(wv0Var.ordinal()) ? 2048 : 1024) | (uu5Var.g(str) ? 16384 : 8192) | (uu5Var.g(num) ? 131072 : 65536) | (uu5Var.g(str2) ? 1048576 : 524288) | (uu5Var.h(z) ? 8388608 : 4194304) | (uu5Var.i(gt5Var) ? 67108864 : 33554432) | (uu5Var.g(sr9Var) ? 536870912 : 268435456);
        if (uu5Var.Y(i2 & 1, (i2 & 306783379) != 306783378)) {
            Resources resources = (Resources) uu5Var.k(st.c);
            boolean zG = uu5Var.g(v2Var) | ((i2 & 112) == 32);
            Object objT = uu5Var.T();
            cn cnVar = null;
            mp4 mp4Var = mp4.q;
            Object obj = a13.a;
            if (zG || objT == obj) {
                v2Var.getClass();
                tdbVar.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                for (Object obj2 : v2Var) {
                    if (((d0e) obj2).a > 0) {
                        arrayList3.add(obj2);
                    }
                }
                Iterator it = ql2.n1(arrayList3, new mcc((byte) 29)).iterator();
                while (it.hasNext()) {
                    d0e d0eVar = (d0e) it.next();
                    List list = d0eVar.g;
                    Iterator it2 = it;
                    int i3 = d0eVar.a;
                    List list2 = list == null ? mp4Var : list;
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj3 : list2) {
                        Double d = ((nx4) obj3).i;
                        if ((d != null ? d.doubleValue() : 0.0d) > 0.0d) {
                            arrayList4.add(obj3);
                        }
                    }
                    List listN1 = ql2.n1(arrayList4, new fvc((byte) 0));
                    if (!listN1.isEmpty()) {
                        ArrayList arrayList5 = new ArrayList(rl2.t0(listN1, 10));
                        for (Iterator it3 = listN1.iterator(); it3.hasNext(); it3 = it3) {
                            nx4 nx4Var = (nx4) it3.next();
                            List list3 = listN1;
                            int i4 = nx4Var.a;
                            String strX = lt4.x(i3, i4);
                            int i5 = i3;
                            Double d2 = nx4Var.i;
                            d2.getClass();
                            arrayList5.add(new gvc(strX, d2.doubleValue(), nx4Var.j, (Double) tdbVar.get(new k3b(Integer.valueOf(i5), Integer.valueOf(i4))), Integer.valueOf(i5), Integer.valueOf(i4), nx4Var.b));
                            listN1 = list3;
                            i3 = i5;
                        }
                        List list4 = listN1;
                        vl2.x0(arrayList, arrayList5);
                        String string = resources.getString(R.string.chart_point_season, Integer.valueOf(i3));
                        string.getClass();
                        Double d3 = d0eVar.i;
                        if (d3 != null) {
                            if (d3.doubleValue() <= 0.0d) {
                                d3 = null;
                            }
                            if (d3 != null) {
                                string = string + " · " + (((double) ul8.Q(d3.doubleValue() * 10.0d)) / 10.0d);
                            }
                        }
                        arrayList2.add(new dvc(string, list4.size()));
                    }
                    it = it2;
                }
                ArrayList arrayList6 = new ArrayList();
                for (Object obj4 : v2Var) {
                    if (((d0e) obj4).a > 0) {
                        arrayList6.add(obj4);
                    }
                }
                ArrayList arrayList7 = new ArrayList();
                int size = arrayList6.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj5 = arrayList6.get(i6);
                    i6++;
                    d0e d0eVar2 = (d0e) obj5;
                    List list5 = d0eVar2.g;
                    if (list5 == null) {
                        list5 = mp4Var;
                    }
                    Iterator it4 = list5.iterator();
                    if (it4.hasNext()) {
                        numValueOf = Integer.valueOf(((nx4) it4.next()).a);
                        while (it4.hasNext()) {
                            ArrayList arrayList8 = arrayList6;
                            Integer numValueOf2 = Integer.valueOf(((nx4) it4.next()).a);
                            if (numValueOf.compareTo(numValueOf2) > 0) {
                                numValueOf = numValueOf2;
                            }
                            arrayList6 = arrayList8;
                        }
                    } else {
                        numValueOf = null;
                    }
                    ArrayList arrayList9 = arrayList6;
                    k3b k3bVar = numValueOf != null ? new k3b(Integer.valueOf(d0eVar2.a), numValueOf) : null;
                    if (k3bVar != null) {
                        arrayList7.add(k3bVar);
                    }
                    arrayList6 = arrayList9;
                }
                Object x0fVar = new x0f(arrayList, arrayList2, jk8.b0(arrayList7));
                uu5Var.t0(x0fVar);
                objT = x0fVar;
            }
            x0f x0fVar2 = (x0f) objT;
            boolean zG2 = uu5Var.g(x0fVar2);
            Object objT2 = uu5Var.T();
            if (zG2 || objT2 == obj) {
                objT2 = ayc.k0(x0fVar2.a);
                uu5Var.t0(objT2);
            }
            v2 v2Var2 = (v2) objT2;
            boolean zG3 = uu5Var.g(x0fVar2);
            Object objT3 = uu5Var.T();
            if (zG3 || objT3 == obj) {
                objT3 = ayc.k0(x0fVar2.b);
                uu5Var.t0(objT3);
            }
            v2 v2Var3 = (v2) objT3;
            a3g a3gVar = (a3g) uu5Var.k(zc8.a);
            boolean zG4 = uu5Var.g(v2Var) | ((i2 & 896) == 256);
            Object objT4 = uu5Var.T();
            if (zG4 || objT4 == obj) {
                v2Var.getClass();
                tdbVar2.getClass();
                ArrayList arrayList10 = new ArrayList();
                for (Object obj6 : v2Var) {
                    d0e d0eVar3 = (d0e) obj6;
                    if (d0eVar3.a > 0) {
                        List list6 = d0eVar3.g;
                        if (list6 == null) {
                            list6 = mp4Var;
                        }
                        if (!list6.isEmpty()) {
                            Iterator it5 = list6.iterator();
                            while (it5.hasNext()) {
                                Double d4 = ((nx4) it5.next()).i;
                                if ((d4 != null ? d4.doubleValue() : 0.0d) > 0.0d) {
                                    arrayList10.add(obj6);
                                    break;
                                }
                            }
                        }
                    }
                }
                if (!arrayList10.isEmpty()) {
                    int size2 = arrayList10.size();
                    int i7 = 0;
                    while (true) {
                        if (i7 >= size2) {
                            z2 = true;
                            z3 = false;
                            break;
                        }
                        Object obj7 = arrayList10.get(i7);
                        i7++;
                        h0e h0eVar = (h0e) tdbVar2.get(Integer.valueOf(((d0e) obj7).a));
                        if (h0eVar != null) {
                            z2 = true;
                            if (h0eVar.a()) {
                            }
                        } else {
                            z2 = true;
                        }
                        z3 = z2;
                        break;
                    }
                }
                z3 = false;
                z2 = true;
                objT4 = Boolean.valueOf(z3);
                uu5Var.t0(objT4);
            } else {
                z2 = true;
            }
            boolean zBooleanValue = ((Boolean) objT4).booleanValue();
            boolean z5 = z2;
            wzi wziVarA = zl9.a(uu5Var);
            Object obj8 = obj;
            boolean z6 = z5;
            uw4 uw4Var2 = (uw4) d26.R(r1d.a(uw4.class), wziVarA, null, (szi) uu5Var.k(zl9.a), v76.I(wziVarA), uu5Var);
            e4a e4aVarB = zsk.B(uw4Var2.h, uu5Var);
            e4a e4aVarB2 = zsk.B(uw4Var2.d, uu5Var);
            e4a e4aVarB3 = zsk.B(uw4Var2.e, uu5Var);
            wv0 wv0Var2 = wv0.u;
            boolean z7 = (wv0Var == wv0Var2 || wv0Var == wv0.w) ? z6 : false;
            int iOrdinal = wv0Var.ordinal();
            fw0 fw0VarO = (iOrdinal == 0 || iOrdinal == 2) ? e77.o(wv0Var2) : e77.o(wv0Var);
            fw0 fw0VarO2 = e77.o(wv0Var2);
            boolean zG5 = uu5Var.g(v2Var);
            Object objT5 = uu5Var.T();
            Object obj9 = objT5;
            if (zG5 || objT5 == obj8) {
                ArrayList arrayList11 = new ArrayList(rl2.t0(v2Var, 10));
                Iterator<E> it6 = v2Var.iterator();
                while (it6.hasNext()) {
                    arrayList11.add(Integer.valueOf(((d0e) it6.next()).a));
                }
                uu5Var.t0(arrayList11);
                obj9 = arrayList11;
            }
            List list7 = (List) obj9;
            boolean zG6 = uu5Var.g(x0fVar2);
            Object objT6 = uu5Var.T();
            if (zG6 || objT6 == obj8) {
                objT6 = ayc.l0(x0fVar2.c);
                uu5Var.t0(objT6);
            }
            tdb tdbVar3 = (tdb) objT6;
            if (wv0Var == wv0.u || wv0Var == wv0.w ? num == null : str2 == null) {
                a3gVar = a3gVar;
                i2 = i2;
                uw4Var = uw4Var2;
                z4 = false;
                obj8 = obj8;
                uu5Var.i0(162568927);
            } else {
                uu5Var.i0(162611211);
                String strD0 = ual.d0(z7 ? R.string.tmdb : fw0VarO2.c, uu5Var);
                Integer numValueOf3 = Integer.valueOf(z7 ? R.drawable.ic_tmdb : fw0VarO2.a);
                tdb tdbVar4 = ((rw4) e4aVarB.getValue()).a;
                boolean z8 = ((rw4) e4aVarB.getValue()).c;
                int i8 = z7 ? 5 : 25;
                boolean zI = uu5Var.i(uw4Var2) | ((57344 & i2) == 16384 ? z6 : false) | uu5Var.h(z7) | ((458752 & i2) == 131072 ? z6 : false) | ((3670016 & i2) == 1048576 ? z6 : false) | uu5Var.i(list7);
                Object objT7 = uu5Var.T();
                if (zI || objT7 == obj8) {
                    uw4Var = uw4Var2;
                    z4 = false;
                    es3Var = new es3(uw4Var, str, z7, num, str2, list7);
                    uu5Var.t0(es3Var);
                } else {
                    z4 = false;
                    es3Var = objT7;
                    uw4Var = uw4Var2;
                }
                cnVar = new cn(strD0, numValueOf3, tdbVar4, z8, i8, (et5) es3Var);
            }
            uu5Var.r(z4);
            cn cnVar2 = cnVar;
            boolean z9 = (a3gVar.d && zBooleanValue) ? z6 : z4;
            String strD1 = ual.d0(fw0VarO.c, uu5Var);
            int i9 = fw0VarO.a;
            boolean z10 = fw0VarO.f;
            String str3 = (String) e4aVarB2.getValue();
            String str4 = (String) e4aVarB3.getValue();
            boolean zI2 = uu5Var.i(uw4Var);
            Object objT8 = uu5Var.T();
            if (zI2 || objT8 == obj8) {
                objT8 = new kne(1, uw4Var, uw4.class, "saveSource", "saveSource(Ljava/lang/String;)V", 0, (byte) 4);
                uu5Var.t0(objT8);
            }
            qt5 qt5Var = (fu5) objT8;
            boolean zI3 = uu5Var.i(uw4Var);
            Object objT9 = uu5Var.T();
            if (zI3 || objT9 == obj8) {
                objT9 = new kne(1, uw4Var, uw4.class, "saveView", "saveView(Ljava/lang/String;)V", 0, (byte) 5);
                uu5Var.t0(objT9);
            }
            qt5 qt5Var2 = (fu5) objT9;
            boolean z11 = (!z || wv0Var == wv0.v) ? z4 : z6;
            Integer numValueOf4 = Integer.valueOf(i9);
            boolean zI4 = uu5Var.i(v2Var);
            if ((234881024 & i2) != 67108864) {
                z6 = z4;
            }
            boolean z12 = zI4 | z6;
            Object objT10 = uu5Var.T();
            if (z12 || objT10 == obj8) {
                gt5Var2 = gt5Var;
                objT10 = new yw5(v2Var, gt5Var2);
                uu5Var.t0(objT10);
            } else {
                gt5Var2 = gt5Var;
            }
            qw4.a(v2Var2, sr9Var, v2Var3, z9, strD1, numValueOf4, z10, tdbVar3, cnVar2, (ut5) objT10, str3, str4, (gt5) qt5Var, (gt5) qt5Var2, z11, uu5Var, ((i2 >> 24) & 112) | 134217728);
        } else {
            gt5Var2 = gt5Var;
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new oa2(v2Var, tdbVar, tdbVar2, wv0Var, str, num, str2, z, gt5Var2, sr9Var, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0028  */
    /* JADX WARN: Code duplicated, block: B:8:0x0013  */
    public static final List t0(fh fhVar) {
        qed qedVar;
        ped pedVar;
        int i = fhVar.a;
        wu3 wu3Var = fhVar.e;
        if (wu3Var == null) {
            qedVar = null;
        } else {
            if (i <= 1) {
                wu3Var = null;
            }
            if (wu3Var != null) {
                qedVar = new qed(wu3Var);
            } else {
                qedVar = null;
            }
        }
        uu3 uu3Var = fhVar.d;
        if (uu3Var == null) {
            pedVar = null;
        } else {
            if (uu3Var.a() < 2) {
                uu3Var = null;
            }
            if (uu3Var != null) {
                pedVar = new ped(uu3Var);
            } else {
                pedVar = null;
            }
        }
        return ze0.M0(new sed[]{qedVar, pedVar, i > 0 ? new red(i, fhVar.b) : null});
    }

    /* JADX WARN: Code duplicated, block: B:829:0x0f06  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v111 */
    /* JADX WARN: Type inference failed for: r1v112, types: [int] */
    /* JADX WARN: Type inference failed for: r1v122 */
    /* JADX WARN: Type inference failed for: r1v123, types: [int] */
    /* JADX WARN: Type inference failed for: r1v124 */
    /* JADX WARN: Type inference failed for: r1v125 */
    public static final void u(final cte cteVar, final v2 v2Var, final v2 v2Var2, final v2 v2Var3, final boolean z, final v2 v2Var4, final String str, final boolean z2, final Double d, final Integer num, final tdb tdbVar, final Double d2, final Integer num2, final tdb tdbVar2, final Double d3, final Double d4, final Integer num3, final Integer num4, final boolean z3, final v2 v2Var5, final v2 v2Var6, final String str2, final boolean z4, final v2 v2Var7, final boolean z5, final cnh cnhVar, final boolean z6, final id9 id9Var, final boolean z7, final v2 v2Var8, final boolean z8, final v2 v2Var9, final boolean z9, final nx4 nx4Var, final boolean z10, final v2 v2Var10, final boolean z11, final tdb tdbVar3, final tdb tdbVar4, final Integer num5, final boolean z12, final nx4 nx4Var2, final String str3, final boolean z13, final boolean z14, final boolean z15, final boolean z16, final nk8 nk8Var, final ze zeVar, final gt5 gt5Var, final boolean z17, final Integer num6, final boolean z18, final boolean z19, final boolean z20, final y6j y6jVar, final String str4, final boolean z21, final boolean z22, final boolean z23, final boolean z24, final boolean z25, final d0e d0eVar, final Integer num7, final boolean z26, final boolean z27, final boolean z28, final int i, final boolean z29, final String str5, final boolean z30, final boolean z31, final boolean z32, final boolean z33, final int i2, final boolean z34, final boolean z35, final boolean z36, final boolean z37, final boolean z38, final boolean z39, final boolean z40, final boolean z41, final boolean z42, final boolean z43, final boolean z44, final boolean z45, final boolean z46, final boolean z47, final boolean z48, final wt5 wt5Var, final boolean z49, final boolean z50, final List list, final ai9 ai9Var, final wv0 wv0Var, final et5 et5Var, final gt5 gt5Var2, final gt5 gt5Var3, final et5 et5Var2, final gt5 gt5Var4, final gt5 gt5Var5, final et5 et5Var3, final gt5 gt5Var6, final gt5 gt5Var7, final et5 et5Var4, final gt5 gt5Var8, final vt5 vt5Var, final et5 et5Var5, final et5 et5Var6, final ut5 ut5Var, final ut5 ut5Var2, uu5 uu5Var, final int i3) {
        v2 v2Var11;
        tdb tdbVar5;
        boolean z51;
        final d5g d5gVar;
        final String str6;
        boolean z52;
        uu5 uu5Var2;
        do7 do7Var;
        String str7;
        ea6 ea6Var;
        cte cteVar2;
        jy1 jy1Var;
        ?? K0;
        jy1 jy1Var2;
        boolean zI;
        Object objT;
        uu5Var.k0(2024862103);
        int i4 = i3 | (uu5Var.i(cteVar) ? 4 : 2) | (uu5Var.i(v2Var) ? 32 : 16) | (uu5Var.i(v2Var2) ? 256 : 128) | (uu5Var.i(v2Var3) ? 2048 : 1024) | (uu5Var.h(z) ? 16384 : 8192) | (uu5Var.i(v2Var4) ? 131072 : 65536) | (uu5Var.g(str) ? 1048576 : 524288) | (uu5Var.h(z2) ? 8388608 : 4194304) | (uu5Var.g(d) ? 67108864 : 33554432) | (uu5Var.g(num) ? 536870912 : 268435456);
        int i5 = (uu5Var.g(tdbVar) ? (char) 4 : (char) 2) | (uu5Var.g(d2) ? ' ' : (char) 16) | (uu5Var.g(num2) ? 256 : 128) | (uu5Var.g(tdbVar2) ? 2048 : 1024) | (uu5Var.g(d3) ? 16384 : 8192) | (uu5Var.g(d4) ? 131072 : 65536) | (uu5Var.g(num3) ? 1048576 : 524288) | (uu5Var.g(num4) ? 8388608 : 4194304) | (uu5Var.h(z3) ? 67108864 : 33554432) | (uu5Var.i(v2Var5) ? 536870912 : 268435456);
        int i6 = (uu5Var.i(v2Var6) ? 4 : 2) | (uu5Var.g(str2) ? 32 : 16) | (uu5Var.h(z4) ? 256 : 128) | (uu5Var.i(v2Var7) ? 2048 : 1024) | (uu5Var.h(z5) ? 16384 : 8192) | (uu5Var.i(cnhVar) ? 131072 : 65536) | (uu5Var.h(z6) ? 1048576 : 524288) | (uu5Var.i(id9Var) ? 8388608 : 4194304) | (uu5Var.h(z7) ? 67108864 : 33554432) | (uu5Var.i(v2Var8) ? 536870912 : 268435456);
        int i7 = (uu5Var.h(z8) ? (char) 4 : (char) 2) | (uu5Var.i(v2Var9) ? ' ' : (char) 16) | (uu5Var.h(z9) ? 256 : 128) | (uu5Var.i(nx4Var) ? 2048 : 1024) | (uu5Var.h(z10) ? 16384 : 8192) | (uu5Var.i(v2Var10) ? 131072 : 65536) | (uu5Var.h(z11) ? 1048576 : 524288) | (uu5Var.g(tdbVar3) ? 8388608 : 4194304) | (uu5Var.g(tdbVar4) ? 67108864 : 33554432) | (uu5Var.g(num5) ? 536870912 : 268435456);
        int i8 = (uu5Var.h(z12) ? 4 : 2) | (uu5Var.i(nx4Var2) ? 32 : 16) | (uu5Var.g(str3) ? 256 : 128) | (uu5Var.h(z13) ? 2048 : 1024) | (uu5Var.h(z14) ? 16384 : 8192) | (uu5Var.h(z15) ? 131072 : 65536) | (uu5Var.h(z16) ? 1048576 : 524288) | (uu5Var.i(nk8Var) ? 8388608 : 4194304) | (uu5Var.i(zeVar) ? 67108864 : 33554432) | (uu5Var.i(gt5Var) ? 536870912 : 268435456);
        int i9 = (uu5Var.h(z17) ? 4 : 2) | (uu5Var.g(num6) ? 32 : 16) | (uu5Var.h(z18) ? 256 : 128) | (uu5Var.h(z19) ? 2048 : 1024) | (uu5Var.h(z20) ? 16384 : 8192) | (uu5Var.g(y6jVar) ? 131072 : 65536) | (uu5Var.g(str4) ? 1048576 : 524288) | (uu5Var.h(z21) ? 8388608 : 4194304) | (uu5Var.h(z22) ? 67108864 : 33554432) | (uu5Var.h(z23) ? 536870912 : 268435456);
        int i10 = (uu5Var.h(z24) ? 4 : 2) | (uu5Var.h(z25) ? 32 : 16) | (uu5Var.i(d0eVar) ? 256 : 128) | (uu5Var.g(num7) ? 2048 : 1024) | (uu5Var.h(z26) ? 16384 : 8192) | (uu5Var.h(z27) ? 131072 : 65536) | (uu5Var.h(z28) ? 1048576 : 524288) | (uu5Var.e(i) ? 8388608 : 4194304) | (uu5Var.h(z29) ? 67108864 : 33554432) | (uu5Var.g(str5) ? 536870912 : 268435456);
        int i11 = (uu5Var.h(z30) ? 4 : 2) | (uu5Var.h(z31) ? 32 : 16) | (uu5Var.h(z32) ? 256 : 128) | (uu5Var.h(z33) ? 2048 : 1024) | (uu5Var.e(i2) ? 16384 : 8192) | (uu5Var.h(z34) ? 131072 : 65536) | (uu5Var.h(z35) ? 1048576 : 524288) | (uu5Var.h(z36) ? 8388608 : 4194304) | (uu5Var.h(z37) ? 67108864 : 33554432) | (uu5Var.h(z38) ? 536870912 : 268435456);
        int i12 = (uu5Var.h(z39) ? 4 : 2) | (uu5Var.h(z40) ? 32 : 16) | (uu5Var.h(z41) ? 256 : 128) | (uu5Var.h(z42) ? 2048 : 1024) | (uu5Var.h(z43) ? 16384 : 8192) | (uu5Var.h(z44) ? 131072 : 65536) | (uu5Var.h(z45) ? 1048576 : 524288) | (uu5Var.h(z46) ? 8388608 : 4194304) | (uu5Var.h(z47) ? 67108864 : 33554432) | (uu5Var.h(z48) ? 536870912 : 268435456);
        int i13 = 100663296 | (uu5Var.g(wt5Var) ? 4 : 2) | (uu5Var.h(z49) ? 32 : 16) | (uu5Var.h(z50) ? 256 : 128) | (uu5Var.g(list) ? 2048 : 1024) | (uu5Var.i(ai9Var) ? 16384 : 8192) | (uu5Var.e(wv0Var == null ? -1 : wv0Var.ordinal()) ? 131072 : 65536) | (uu5Var.i(et5Var) ? 1048576 : 524288) | (uu5Var.i(gt5Var2) ? 8388608 : 4194304) | (uu5Var.i(et5Var2) ? 536870912 : 268435456);
        int i14 = 24576 | (uu5Var.i(gt5Var4) ? 4 : 2) | (uu5Var.i(gt5Var5) ? 32 : 16) | (uu5Var.i(et5Var3) ? 256 : 128) | (uu5Var.i(gt5Var6) ? 2048 : 1024) | (uu5Var.i(et5Var4) ? 131072 : 65536) | (uu5Var.i(gt5Var8) ? 1048576 : 524288) | (uu5Var.i(vt5Var) ? 8388608 : 4194304) | (uu5Var.i(et5Var5) ? 67108864 : 33554432) | (uu5Var.i(et5Var6) ? 536870912 : 268435456);
        int i15 = (uu5Var.i(ut5Var) ? (char) 4 : (char) 2) | (uu5Var.i(ut5Var2) ? ' ' : (char) 16);
        if (uu5Var.Y(i4 & 1, ((i4 & 306783379) == 306783378 && (i5 & 306783379) == 306783378 && (i6 & 306783379) == 306783378 && (i7 & 306783379) == 306783378 && (i8 & 306783379) == 306783378 && (i9 & 306783379) == 306783378 && (i10 & 306783379) == 306783378 && (i11 & 306783379) == 306783378 && (i12 & 306783379) == 306783378 && (i13 & 306783379) == 306783378 && (i14 & 306783379) == 306783378 && (i15 & 19) == 18) ? false : true)) {
            final do7 do7VarA = fo7.a(0, 3, uu5Var);
            boolean z53 = !do7VarA.a();
            Set setA0 = ual.a0(g85.h0);
            ech echVar = ech.u;
            final wch wchVarA0 = h6e.A0(echVar, z53, false, setA0, uu5Var, 3078, 4);
            final wch wchVarA1 = h6e.A0(echVar, !do7VarA.a(), false, ual.a0(g85.u), uu5Var, 3078, 4);
            final kpi kpiVarE = jpi.e(0, 3, uu5Var, false);
            jpi.a(kpiVarE.a(), do7VarA, "unlock_slot", uu5Var, 384);
            osh oshVarE = qsh.E(uu5Var);
            final boolean zBooleanValue = ((Boolean) uu5Var.k(gy6.a)).booleanValue();
            Object objT2 = uu5Var.T();
            jy1 jy1Var3 = a13.a;
            if (objT2 == jy1Var3) {
                objT2 = jn4.B(uu5Var);
                uu5Var.t0(objT2);
            }
            final hc3 hc3Var = (hc3) objT2;
            final Context context = (Context) uu5Var.k(st.b);
            final float fC0 = sy1.c0(uu5Var);
            r14 r14VarD0 = wj7.d0(do7VarA, uu5Var);
            d5g d5gVar2 = r14VarD0.a;
            e4a e4aVar = r14VarD0.b;
            final ea6 ea6VarQ = n86.q(uu5Var);
            int i16 = i6 & 112;
            boolean zG = uu5Var.g(v2Var5) | (i16 == 32);
            Object objT3 = uu5Var.T();
            if (zG || objT3 == jy1Var3) {
                objT3 = b2d.c(v2Var5, str2);
                uu5Var.t0(objT3);
            }
            String str8 = (String) objT3;
            boolean zG2 = uu5Var.g(v2Var6) | (i16 == 32);
            Object objT4 = uu5Var.T();
            if (zG2 || objT4 == jy1Var3) {
                objT4 = b2d.d(v2Var6, str2, "w500");
                uu5Var.t0(objT4);
            }
            String str9 = (String) objT4;
            wh9 wh9Var = wh9.u;
            String str10 = str8;
            Integer numW = h7e.W(cteVar);
            String str11 = cteVar.a;
            String str12 = (String) ql2.M0(cteVar.g);
            if (str12 != null) {
                str10 = str12;
            }
            final String strP = e77.P(wh9Var, numW, e77.S(str11, str10, uu5Var), cteVar.a, uu5Var, 6);
            Integer numW2 = h7e.W(cteVar);
            String str13 = cteVar.a;
            Map map = b2d.a;
            String str14 = cteVar.e;
            wv0Var.getClass();
            String strR = e77.R(wh9Var, numW2, e77.S(str13, (wv0Var != wv0.v ? str9 != null : str14 == null) ? str9 : str14, uu5Var), cteVar.a, uu5Var, 6);
            e4a e4aVarC = nn2.c(strR, uu5Var);
            boolean zG3 = uu5Var.g(d5gVar2);
            Object objT5 = uu5Var.T();
            if (zG3 || objT5 == jy1Var3) {
                objT5 = new ta(d5gVar2, (byte) 7);
                uu5Var.t0(objT5);
            }
            xb6.a(do7VarA, (et5) objT5, strP, oshVarE.a() != null, uu5Var, 0);
            zk4 zk4Var = sl8.a;
            long j = ((pl8) uu5Var.k(zk4Var)).a.a;
            boolean zG4 = uu5Var.g(cteVar.B) | uu5Var.f(j);
            Object objT6 = uu5Var.T();
            if (zG4 || objT6 == jy1Var3) {
                objT6 = wl2.a(((wl2) nn2.g(cteVar.B, j, 0).q).a);
                uu5Var.t0(objT6);
            }
            long j2 = ((wl2) objT6).a;
            wl2 wl2VarZ = z(e4aVarC);
            if (wl2VarZ != null) {
                j2 = wl2VarZ.a;
            }
            zz zzVarA = lsf.a(j2, ayc.o0(500, 0, null, 6), "gradientTop", uu5Var, 432, 8);
            Object objT7 = uu5Var.T();
            if (objT7 == jy1Var3) {
                objT7 = tl8.B(Boolean.FALSE);
                uu5Var.t0(objT7);
            }
            final e4a e4aVar2 = (e4a) objT7;
            Object objT8 = uu5Var.T();
            if (objT8 == jy1Var3) {
                objT8 = tl8.B(Boolean.FALSE);
                uu5Var.t0(objT8);
            }
            final e4a e4aVar3 = (e4a) objT8;
            Integer numW3 = h7e.W(cteVar);
            int i17 = i14 & 3670016;
            boolean zI2 = uu5Var.i(cteVar) | (i17 == 1048576);
            Object objT9 = uu5Var.T();
            if (zI2 || objT9 == jy1Var3) {
                objT9 = new t6a((byte) 22, null, cteVar, gt5Var8);
                uu5Var.t0(objT9);
            }
            jn4.h((ut5) objT9, uu5Var, numW3);
            boolean z54 = oshVarE.a() != null;
            boolean zG5 = uu5Var.g(oshVarE);
            Object objT10 = uu5Var.T();
            byte b = 5;
            if (zG5 || objT10 == jy1Var3) {
                objT10 = new jy9(oshVarE, b);
                uu5Var.t0(objT10);
            }
            d26.a(0, 0, (et5) objT10, uu5Var, z54);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarD = ttf.d(pr9Var, 1.0f);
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
            tn1.a(0, uu5Var, v76.x(n86.l(yn1.a.b(pr9Var), ea6VarQ, -2.0f, uu5Var), ((pl8) uu5Var.k(zk4Var)).a.p));
            wzi wziVarA = zl9.a(uu5Var);
            final e4a e4aVarB = zsk.B(((m24) d26.R(r1d.a(m24.class), wziVarA, null, (szi) uu5Var.k(zl9.a), v76.I(wziVarA), uu5Var)).c, uu5Var);
            sr9 sr9VarB = d26.B(ttf.d(pr9Var, 1.0f), ea6VarQ, 0.0f, 6);
            final osh oshVar = oshVarE;
            int i18 = i13 & 458752;
            boolean zI3 = uu5Var.i(ai9Var) | uu5Var.g(oshVarE) | uu5Var.h(zBooleanValue) | uu5Var.d(fC0) | uu5Var.g(do7VarA) | uu5Var.g(strP) | uu5Var.g(ea6VarQ) | uu5Var.i(cteVar) | uu5Var.g(strR) | uu5Var.g(d5gVar2) | uu5Var.i(zeVar) | (i17 == 1048576) | uu5Var.g(e4aVarB) | ((i4 & 234881024) == 67108864) | ((i4 & 1879048192) == 536870912) | ((i5 & 14) == 4) | ((i5 & 112) == 32) | ((i5 & 896) == 256) | ((i5 & 7168) == 2048) | ((i5 & 57344) == 16384) | ((i5 & 458752) == 131072) | ((i5 & 3670016) == 1048576) | ((i5 & 29360128) == 8388608) | ((i5 & 234881024) == 67108864) | ((i9 & 112) == 32) | uu5Var.i(v2Var4) | ((i4 & 3670016) == 1048576) | ((i4 & 29360128) == 8388608) | (i18 == 131072) | ((i9 & 14) == 4) | ((i9 & 7168) == 2048) | ((i9 & 57344) == 16384) | ((i9 & 458752) == 131072) | ((i9 & 3670016) == 1048576) | ((i9 & 29360128) == 8388608) | ((i10 & 458752) == 131072) | ((i11 & 7168) == 2048) | ((i10 & 29360128) == 8388608) | ((i10 & 234881024) == 67108864) | ((i11 & 458752) == 131072) | ((i12 & 458752) == 131072) | ((i12 & 3670016) == 1048576) | ((i11 & 29360128) == 8388608) | ((i12 & 112) == 32) | ((i12 & 14) == 4) | ((i12 & 896) == 256) | ((i12 & 7168) == 2048) | ((i11 & 3670016) == 1048576) | ((i11 & 234881024) == 67108864) | ((i11 & 1879048192) == 536870912) | ((i13 & 7168) == 2048) | ((i12 & 29360128) == 8388608) | ((i12 & 234881024) == 67108864) | ((i12 & 1879048192) == 536870912) | ((i13 & 14) == 4) | ((i13 & 1879048192) == 536870912) | ((i14 & 234881024) == 67108864) | ((i14 & 1879048192) == 536870912) | ((i14 & 896) == 256) | uu5Var.g(kpiVarE) | uu5Var.i(nx4Var) | ((i7 & 57344) == 16384) | uu5Var.i(v2Var10) | ((i7 & 3670016) == 1048576) | ((i7 & 29360128) == 8388608) | ((i7 & 234881024) == 67108864) | uu5Var.g(wchVarA0) | uu5Var.i(v2Var) | uu5Var.i(v2Var2) | uu5Var.i(v2Var3) | ((i4 & 57344) == 16384) | uu5Var.i(cnhVar) | ((i14 & 7168) == 2048) | ((i8 & 1879048192) == 536870912) | ((i14 & 458752) == 131072) | ((i7 & 1879048192) == 536870912) | ((i10 & 57344) == 16384) | ((i8 & 14) == 4) | uu5Var.g(wchVarA1) | ((i14 & 14) == 4) | ((i14 & 112) == 32) | ((i13 & 29360128) == 8388608) | uu5Var.i(v2Var8) | ((i7 & 14) == 4) | uu5Var.i(v2Var7) | ((i6 & 57344) == 16384) | uu5Var.i(hc3Var) | uu5Var.i(context) | uu5Var.i(v2Var5) | uu5Var.i(v2Var6) | ((i6 & 896) == 256) | ((i14 & 29360128) == 8388608) | uu5Var.i(v2Var9) | ((i7 & 896) == 256) | ((i15 & 14) == 4);
            Object objT11 = uu5Var.T();
            if (zI3 || objT11 == jy1Var3) {
                d5gVar = d5gVar2;
                str6 = strR;
                z52 = false;
                objT11 = new gt5() { // from class: exe
                    @Override // defpackage.gt5
                    public final Object j(Object obj) {
                        osh oshVar2;
                        gt5 gt5Var9;
                        wv0 wv0Var2;
                        bqc bqcVar;
                        cte cteVar3;
                        String lowerCase;
                        mn7 mn7Var = (mn7) obj;
                        mn7Var.getClass();
                        osh oshVar3 = oshVar;
                        float f = fC0;
                        do7 do7Var2 = do7VarA;
                        String str15 = strP;
                        ea6 ea6Var2 = ea6VarQ;
                        ai9 ai9Var2 = ai9Var;
                        boolean z55 = zBooleanValue;
                        kxe kxeVar = new kxe(oshVar3, f, do7Var2, str15, ea6Var2, ai9Var2, z55);
                        osh oshVar4 = oshVar3;
                        ea6 ea6Var3 = ea6Var2;
                        mn7Var.s0("hero", "hero", new cz2(-846555569, true, kxeVar));
                        ta taVar = new ta(d5gVar, (byte) 8);
                        gt5 gt5Var10 = gt5Var8;
                        fl3 fl3Var = new fl3(gt5Var10, e4aVar3, (byte) 10);
                        fxe fxeVar = new fxe(gt5Var10, (byte) 2);
                        cte cteVar4 = cteVar;
                        mn7Var.s0("metadata", "metadata", new cz2(1446904404, true, new vsd((Object) cteVar4, (Object) str6, (Object) fl3Var, (Object) taVar, (byte) 3)));
                        ze zeVar2 = zeVar;
                        if (zeVar2 != null) {
                            mn7Var.s0("check_in", "check_in", new cz2(429024473, true, new k08((Object) zeVar2, (Object) fxeVar, (byte) 29)));
                        }
                        k3b k3bVarE = t24.e((List) e4aVarB.getValue());
                        List list2 = (List) k3bVarE.q;
                        List<k24> list3 = (List) k3bVarE.t;
                        Double d5 = d;
                        Integer num8 = num;
                        tdb tdbVar6 = tdbVar;
                        Double d6 = d2;
                        Integer num9 = num2;
                        tdb tdbVar7 = tdbVar2;
                        Double d7 = d3;
                        mn7 mn7Var2 = mn7Var;
                        Double d8 = d4;
                        Integer num10 = num3;
                        Integer num11 = num4;
                        boolean z56 = z3;
                        Integer num12 = num6;
                        bqc bqcVar2 = new bqc(d5, num8, tdbVar6, d6, num9, tdbVar7, d7, d8, num10, num11, z56, num12);
                        aqc aqcVar = new aqc(v2Var4, str, z2);
                        Iterator it = list2.iterator();
                        int i19 = 0;
                        while (true) {
                            boolean zHasNext = it.hasNext();
                            wv0 wv0Var3 = wv0Var;
                            if (!zHasNext) {
                                aqc aqcVar2 = aqcVar;
                                wv0 wv0Var4 = wv0Var3;
                                mn7 mn7Var3 = mn7Var2;
                                cte cteVar5 = cteVar4;
                                bqc bqcVar3 = bqcVar2;
                                gt5 gt5Var11 = gt5Var10;
                                cte cteVar6 = cteVar5;
                                mn7Var3.s0("synopsis", "synopsis", new cz2(-1996933784, true, new u14(gt5Var10, new xpa(z46, z47, z48, wt5Var), cteVar5, new gvg(gt5Var10, et5Var2, new fme(e4aVar2, (byte) 14), et5Var5, et5Var6, et5Var3), new hvg(z17, num12, z19, z20, y6jVar, str4, z21, z27, z33, i, z29, z34, z44, z45), new ivg(z36, z40, z39, z41, z42, z35, z37, z38), list, list2.isEmpty())));
                                mn7.t0(mn7Var3, "unlock_slot", new cz2(-1001914920, true, new ty9(kpiVarE, (byte) 5)), 2);
                                for (k24 k24Var : list3) {
                                    int iOrdinal = k24Var.ordinal();
                                    v2 v2Var12 = v2Var10;
                                    boolean z57 = z11;
                                    tdb tdbVar8 = tdbVar4;
                                    gt5 gt5Var12 = gt5Var2;
                                    gt5 gt5Var13 = gt5Var3;
                                    switch (iOrdinal) {
                                        case 0:
                                        case 1:
                                            ea6Var3 = ea6Var3;
                                            oshVar2 = oshVar4;
                                            gt5Var9 = gt5Var11;
                                            wv0Var2 = wv0Var4;
                                            aqcVar2 = aqcVar2;
                                            bqcVar = bqcVar3;
                                            c6e.q0(mn7Var3, k24Var, true, cteVar6, bqcVar, aqcVar2, wv0Var2);
                                            bqcVar3 = bqcVar;
                                            aqcVar2 = aqcVar2;
                                            wv0Var4 = wv0Var2;
                                            oshVar4 = oshVar2;
                                            gt5Var11 = gt5Var9;
                                            ea6Var3 = ea6Var3;
                                            break;
                                        case 2:
                                            ea6Var3 = ea6Var3;
                                            oshVar2 = oshVar4;
                                            cteVar3 = cteVar6;
                                            gt5Var9 = gt5Var11;
                                            wv0Var2 = wv0Var4;
                                            String str16 = cteVar3.l;
                                            if (str16 != null) {
                                                lowerCase = str16.toLowerCase(Locale.ROOT);
                                                lowerCase.getClass();
                                            } else {
                                                lowerCase = null;
                                            }
                                            if (!e77.i(lowerCase, "ended") && !e77.i(lowerCase, "canceled")) {
                                                nx4 nx4Var3 = nx4Var;
                                                boolean z58 = z10;
                                                if (z58 || nx4Var3 != null) {
                                                    mn7Var3.s0("episodes", "episodes", new cz2(284889648, true, new t31((Object) nx4Var3, z58, (Object) gt5Var9, (byte) 5)));
                                                }
                                            }
                                            cteVar6 = cteVar3;
                                            bqcVar = bqcVar3;
                                            bqcVar3 = bqcVar;
                                            aqcVar2 = aqcVar2;
                                            wv0Var4 = wv0Var2;
                                            oshVar4 = oshVar2;
                                            gt5Var11 = gt5Var9;
                                            ea6Var3 = ea6Var3;
                                            break;
                                        case 3:
                                            ea6Var3 = ea6Var3;
                                            oshVar2 = oshVar4;
                                            if (!v2Var12.isEmpty() || z57) {
                                                gt5 gt5Var14 = gt5Var11;
                                                wv0 wv0Var5 = wv0Var4;
                                                tx1 tx1Var = new tx1(cteVar6, v2Var12, tdbVar3, tdbVar8, wv0Var5, z57, gt5Var14);
                                                cteVar3 = cteVar6;
                                                wv0Var2 = wv0Var5;
                                                gt5Var9 = gt5Var14;
                                                mn7Var3.s0("community_ratings", "community_ratings", new cz2(-1159358950, true, tx1Var));
                                            } else {
                                                cteVar3 = cteVar6;
                                                gt5Var9 = gt5Var11;
                                                wv0Var2 = wv0Var4;
                                            }
                                            cteVar6 = cteVar3;
                                            bqcVar = bqcVar3;
                                            bqcVar3 = bqcVar;
                                            aqcVar2 = aqcVar2;
                                            wv0Var4 = wv0Var2;
                                            oshVar4 = oshVar2;
                                            gt5Var11 = gt5Var9;
                                            ea6Var3 = ea6Var3;
                                            break;
                                        case 4:
                                            ea6Var3 = ea6Var3;
                                            oshVar2 = oshVar4;
                                            mn7Var3.s0("cast_crew", "cast_crew", new cz2(-796017996, true, new axa(wchVarA0, v2Var, v2Var2, v2Var3, z, cnhVar, gt5Var6, gt5Var, et5Var4, gt5Var7)));
                                            gt5Var9 = gt5Var11;
                                            wv0Var2 = wv0Var4;
                                            bqcVar = bqcVar3;
                                            bqcVar3 = bqcVar;
                                            aqcVar2 = aqcVar2;
                                            wv0Var4 = wv0Var2;
                                            oshVar4 = oshVar2;
                                            gt5Var11 = gt5Var9;
                                            ea6Var3 = ea6Var3;
                                            break;
                                        case 5:
                                            ea6Var3 = ea6Var3;
                                            oshVar2 = oshVar4;
                                            cte cteVar7 = cteVar6;
                                            t0e t0eVar = new t0e(v2Var12, z57, tdbVar8, num5, z26, z12, wchVarA1);
                                            if (!v2Var12.isEmpty() || z57) {
                                                cteVar6 = cteVar7;
                                                mn7Var3.s0("seasons", "seasons", new cz2(536647107, true, new tg0((Object) t0eVar, (Object) cteVar7, (Object) gt5Var4, (Object) gt5Var5, (Object) gt5Var11, (byte) 18)));
                                            } else {
                                                cteVar6 = cteVar7;
                                            }
                                            gt5Var9 = gt5Var11;
                                            wv0Var2 = wv0Var4;
                                            bqcVar = bqcVar3;
                                            bqcVar3 = bqcVar;
                                            aqcVar2 = aqcVar2;
                                            wv0Var4 = wv0Var2;
                                            oshVar4 = oshVar2;
                                            gt5Var11 = gt5Var9;
                                            ea6Var3 = ea6Var3;
                                            break;
                                        case 6:
                                            ea6Var3 = ea6Var3;
                                            oshVar2 = oshVar4;
                                            mn7Var3.s0("relations", "relations", new cz2(-387079950, true, new dne(cteVar6, gt5Var12, gt5Var13, (byte) 1)));
                                            gt5Var9 = gt5Var11;
                                            wv0Var2 = wv0Var4;
                                            bqcVar = bqcVar3;
                                            bqcVar3 = bqcVar;
                                            aqcVar2 = aqcVar2;
                                            wv0Var4 = wv0Var2;
                                            oshVar4 = oshVar2;
                                            gt5Var11 = gt5Var9;
                                            ea6Var3 = ea6Var3;
                                            break;
                                        case 7:
                                            ea6Var3 = ea6Var3;
                                            oshVar2 = oshVar4;
                                            mn7Var3.s0("more_like_this", "more_like_this", new cz2(-182610927, true, new vy9(v2Var8, z8, gt5Var12, gt5Var13, (byte) 3)));
                                            gt5Var9 = gt5Var11;
                                            wv0Var2 = wv0Var4;
                                            bqcVar = bqcVar3;
                                            bqcVar3 = bqcVar;
                                            aqcVar2 = aqcVar2;
                                            wv0Var4 = wv0Var2;
                                            oshVar4 = oshVar2;
                                            gt5Var11 = gt5Var9;
                                            ea6Var3 = ea6Var3;
                                            break;
                                        case 8:
                                            ea6Var3 = ea6Var3;
                                            osh oshVar5 = oshVar4;
                                            oshVar2 = oshVar5;
                                            mn7Var3.s0("videos", "videos", new cz2(1020485114, true, new wy9(v2Var7, z5, z55, oshVar5, hc3Var, do7Var2, context, (byte) 1)));
                                            gt5Var9 = gt5Var11;
                                            wv0Var2 = wv0Var4;
                                            bqcVar = bqcVar3;
                                            bqcVar3 = bqcVar;
                                            aqcVar2 = aqcVar2;
                                            wv0Var4 = wv0Var2;
                                            oshVar4 = oshVar2;
                                            gt5Var11 = gt5Var9;
                                            ea6Var3 = ea6Var3;
                                            break;
                                        case 9:
                                            mn7Var3.s0("images", "images", new cz2(226327119, true, new xy9(ea6Var3, v2Var5, v2Var6, z4, vt5Var, (byte) 1)));
                                            oshVar2 = oshVar4;
                                            gt5Var9 = gt5Var11;
                                            wv0Var2 = wv0Var4;
                                            bqcVar = bqcVar3;
                                            bqcVar3 = bqcVar;
                                            aqcVar2 = aqcVar2;
                                            wv0Var4 = wv0Var2;
                                            oshVar4 = oshVar2;
                                            gt5Var11 = gt5Var9;
                                            ea6Var3 = ea6Var3;
                                            break;
                                        case 10:
                                            mn7Var3.s0("collections", "collections", new cz2(430796142, true, new qd9(v2Var9, z9, ut5Var, (byte) 2)));
                                            oshVar2 = oshVar4;
                                            gt5Var9 = gt5Var11;
                                            wv0Var2 = wv0Var4;
                                            bqcVar = bqcVar3;
                                            bqcVar3 = bqcVar;
                                            aqcVar2 = aqcVar2;
                                            wv0Var4 = wv0Var2;
                                            oshVar4 = oshVar2;
                                            gt5Var11 = gt5Var9;
                                            ea6Var3 = ea6Var3;
                                            break;
                                        default:
                                            qp3.c();
                                            return null;
                                    }
                                }
                                mn7Var3.s0("bottom_spacer", "spacer", f81.V);
                                return woi.a;
                            }
                            Object next = it.next();
                            int i20 = i19 + 1;
                            if (i19 < 0) {
                                bn1.b0();
                                throw null;
                            }
                            k24 k24Var2 = (k24) next;
                            boolean z59 = i19 == 0;
                            mn7 mn7Var4 = mn7Var2;
                            cte cteVar8 = cteVar4;
                            c6e.q0(mn7Var4, k24Var2, z59, cteVar8, bqcVar2, aqcVar, wv0Var3);
                            mn7Var2 = mn7Var4;
                            cteVar4 = cteVar8;
                            i19 = i20;
                        }
                    }
                };
                uu5Var2 = uu5Var;
                oshVar = oshVar;
                do7Var = do7VarA;
                str7 = strP;
                ea6Var = ea6VarQ;
                cteVar2 = cteVar;
                uu5Var2.t0(objT11);
            } else {
                uu5Var2 = uu5Var;
                d5gVar = d5gVar2;
                str6 = strR;
                z52 = false;
                do7Var = do7VarA;
                ea6Var = ea6VarQ;
                str7 = strP;
                cteVar2 = cteVar;
            }
            uu5 uu5Var3 = uu5Var2;
            do7 do7Var2 = do7Var;
            String str15 = str6;
            gk7.b(sr9VarB, do7Var2, null, null, null, null, false, null, null, (gt5) objT11, uu5Var3, 0, 0, 1020);
            byte b2 = 9;
            if (oshVar.a() == null) {
                uu5Var3.i0(-1452988708);
                String str16 = cteVar2.b;
                float fFloatValue = ((Number) d5gVar.getValue()).floatValue();
                boolean zY = y(e4aVar);
                et5 et5Var7 = r14VarD0.c;
                long jV = v(zzVarA);
                sr9 sr9VarO0 = bn1.o0(ttf.f(pr9Var, 1.0f), 10.0f);
                String str17 = str7;
                boolean zG6 = ((i15 & 112) == 32 ? true : z52) | uu5Var3.g(str15) | uu5Var3.g(str17);
                Object objT12 = uu5Var3.T();
                if (zG6) {
                    jy1Var2 = jy1Var3;
                } else {
                    jy1Var2 = jy1Var3;
                    if (objT12 == jy1Var2) {
                    }
                    et5 et5Var8 = (et5) objT12;
                    zI = uu5Var3.i(hc3Var) | uu5Var3.g(do7Var2);
                    objT = uu5Var3.T();
                    if (zI || objT == jy1Var2) {
                        objT = new qr3(hc3Var, do7Var2, (byte) 5);
                        uu5Var3.t0(objT);
                    }
                    jy1Var = jy1Var2;
                    sy1.f(str16, fFloatValue, zY, et5Var7, jV, et5Var, et5Var8, sr9VarO0, str15, ea6Var, (et5) objT, uu5Var3, ((i13 >> 3) & 458752) | 12582912);
                    uu5Var3 = uu5Var3;
                    uu5Var3.v();
                }
                objT12 = new etd(ut5Var2, str15, str17, b2);
                uu5Var3.t0(objT12);
                et5 et5Var9 = (et5) objT12;
                zI = uu5Var3.i(hc3Var) | uu5Var3.g(do7Var2);
                objT = uu5Var3.T();
                if (zI) {
                    objT = new qr3(hc3Var, do7Var2, (byte) 5);
                    uu5Var3.t0(objT);
                } else {
                    objT = new qr3(hc3Var, do7Var2, (byte) 5);
                    uu5Var3.t0(objT);
                }
                jy1Var = jy1Var2;
                sy1.f(str16, fFloatValue, zY, et5Var7, jV, et5Var, et5Var9, sr9VarO0, str15, ea6Var, (et5) objT, uu5Var3, ((i13 >> 3) & 458752) | 12582912);
                uu5Var3 = uu5Var3;
                uu5Var3.v();
            } else {
                jy1Var = jy1Var3;
                uu5Var3.i0(-1452312815);
                uu5Var3.v();
            }
            uu5Var3.u();
            boolean zX = x(e4aVar3);
            Object objT13 = uu5Var3.T();
            if (objT13 == jy1Var) {
                objT13 = new fme(e4aVar3, (byte) 12);
                uu5Var3.t0(objT13);
            }
            et5 et5Var10 = (et5) objT13;
            boolean zW = w(e4aVar2);
            Object objT14 = uu5Var3.T();
            if (objT14 == jy1Var) {
                objT14 = new fme(e4aVar2, (byte) 13);
                uu5Var3.t0(objT14);
            }
            int i19 = i4 & 14;
            int i20 = i6 >> 6;
            int i21 = r30 << 18;
            F(cteVar2, zX, et5Var10, cnhVar, z6, id9Var, z7, z30, str5, z31, z32, i2, z33, zW, (et5) objT14, wv0Var, wt5Var, gt5Var8, uu5Var3, i19 | 384 | (i20 & 7168) | (i20 & 57344) | (i20 & 458752) | (i20 & 3670016) | ((r36 << 21) & 29360128) | ((i10 >> 3) & 234881024) | ((r36 << 24) & 1879048192), ((r36 >> 6) & 14) | 24576 | ((r36 >> 9) & 112) | ((r36 >> 3) & 896) | i18 | (i21 & 3670016) | ((r27 << 3) & 29360128));
            if (z22 && z25) {
                v2Var11 = v2Var10;
                tdbVar5 = tdbVar4;
                z51 = z26;
                K0 = p7b.k0(v2Var11, tdbVar5, z51);
            } else {
                v2Var11 = v2Var10;
                tdbVar5 = tdbVar4;
                z51 = z26;
                K0 = z52;
            }
            int i22 = i10 << 6;
            J(cteVar, K0, z22, z25, z24, d0eVar, gt5Var8, uu5Var, i19 | ((r43 >> 18) & 896) | (i22 & 7168) | ((i10 << 12) & 57344) | ((i10 << 9) & 458752) | i17);
            int i23 = i8 >> 15;
            int i24 = ((i8 >> 3) & 14) | (i23 & 112) | (i23 & 896) | ((i12 >> 3) & 7168) | ((i8 << 3) & 57344) | ((i8 << 9) & 458752);
            int i25 = i8 << 6;
            int i26 = (i14 << 9) & 1879048192;
            D(nx4Var2, z16, nk8Var, z43, z13, str3, z14, z15, i2, gt5Var8, uu5Var, i24 | (i25 & 3670016) | (i25 & 29360128) | ((i11 << 12) & 234881024) | i26);
            I(wv0Var, z23 ? p7b.m0(tdbVar5) : z52, we6.a(wv0Var, num6 != null ? true : z52, true, true), z18, z23, num7, z28, z49, z50, gt5Var8, uu5Var, ((r30 >> 15) & 14) | ((r43 << 3) & 7168) | ((i9 >> 15) & 57344) | (i22 & 458752) | (i10 & 3670016) | (i21 & 29360128) | (i21 & 234881024) | i26);
        } else {
            v2Var11 = v2Var10;
            tdbVar5 = tdbVar4;
            z51 = z26;
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            final boolean z55 = z51;
            final v2 v2Var12 = v2Var11;
            final tdb tdbVar6 = tdbVar5;
            f0dVarW.g(new ut5(v2Var, v2Var2, v2Var3, z, v2Var4, str, z2, d, num, tdbVar, d2, num2, tdbVar2, d3, d4, num3, num4, z3, v2Var5, v2Var6, str2, z4, v2Var7, z5, cnhVar, z6, id9Var, z7, v2Var8, z8, v2Var9, z9, nx4Var, z10, v2Var12, z11, tdbVar3, tdbVar6, num5, z12, nx4Var2, str3, z13, z14, z15, z16, nk8Var, zeVar, gt5Var, z17, num6, z18, z19, z20, y6jVar, str4, z21, z22, z23, z24, z25, d0eVar, num7, z55, z27, z28, i, z29, str5, z30, z31, z32, z33, i2, z34, z35, z36, z37, z38, z39, z40, z41, z42, z43, z44, z45, z46, z47, z48, wt5Var, z49, z50, list, ai9Var, wv0Var, et5Var, gt5Var2, gt5Var3, et5Var2, gt5Var4, gt5Var5, et5Var3, gt5Var6, gt5Var7, et5Var4, gt5Var8, vt5Var, et5Var5, et5Var6, ut5Var, ut5Var2, i3) { // from class: dxe
                public final /* synthetic */ Double A;
                public final /* synthetic */ boolean A0;
                public final /* synthetic */ Integer B;
                public final /* synthetic */ boolean B0;
                public final /* synthetic */ tdb C;
                public final /* synthetic */ d0e C0;
                public final /* synthetic */ Double D;
                public final /* synthetic */ Integer D0;
                public final /* synthetic */ Integer E;
                public final /* synthetic */ boolean E0;
                public final /* synthetic */ tdb F;
                public final /* synthetic */ boolean F0;
                public final /* synthetic */ Double G;
                public final /* synthetic */ boolean G0;
                public final /* synthetic */ Double H;
                public final /* synthetic */ int H0;
                public final /* synthetic */ Integer I;
                public final /* synthetic */ boolean I0;
                public final /* synthetic */ Integer J;
                public final /* synthetic */ String J0;
                public final /* synthetic */ boolean K;
                public final /* synthetic */ boolean K0;
                public final /* synthetic */ v2 L;
                public final /* synthetic */ boolean L0;
                public final /* synthetic */ v2 M;
                public final /* synthetic */ boolean M0;
                public final /* synthetic */ String N;
                public final /* synthetic */ boolean N0;
                public final /* synthetic */ boolean O;
                public final /* synthetic */ int O0;
                public final /* synthetic */ v2 P;
                public final /* synthetic */ boolean P0;
                public final /* synthetic */ boolean Q;
                public final /* synthetic */ boolean Q0;
                public final /* synthetic */ cnh R;
                public final /* synthetic */ boolean R0;
                public final /* synthetic */ boolean S;
                public final /* synthetic */ boolean S0;
                public final /* synthetic */ id9 T;
                public final /* synthetic */ boolean T0;
                public final /* synthetic */ boolean U;
                public final /* synthetic */ boolean U0;
                public final /* synthetic */ v2 V;
                public final /* synthetic */ boolean V0;
                public final /* synthetic */ boolean W;
                public final /* synthetic */ boolean W0;
                public final /* synthetic */ v2 X;
                public final /* synthetic */ boolean X0;
                public final /* synthetic */ boolean Y;
                public final /* synthetic */ boolean Y0;
                public final /* synthetic */ nx4 Z;
                public final /* synthetic */ boolean Z0;
                public final /* synthetic */ boolean a0;
                public final /* synthetic */ boolean a1;
                public final /* synthetic */ v2 b0;
                public final /* synthetic */ boolean b1;
                public final /* synthetic */ boolean c0;
                public final /* synthetic */ boolean c1;
                public final /* synthetic */ tdb d0;
                public final /* synthetic */ boolean d1;
                public final /* synthetic */ tdb e0;
                public final /* synthetic */ wt5 e1;
                public final /* synthetic */ Integer f0;
                public final /* synthetic */ boolean f1;
                public final /* synthetic */ boolean g0;
                public final /* synthetic */ boolean g1;
                public final /* synthetic */ nx4 h0;
                public final /* synthetic */ List h1;
                public final /* synthetic */ String i0;
                public final /* synthetic */ ai9 i1;
                public final /* synthetic */ boolean j0;
                public final /* synthetic */ wv0 j1;
                public final /* synthetic */ boolean k0;
                public final /* synthetic */ et5 k1;
                public final /* synthetic */ boolean l0;
                public final /* synthetic */ gt5 l1;
                public final /* synthetic */ boolean m0;
                public final /* synthetic */ gt5 m1;
                public final /* synthetic */ nk8 n0;
                public final /* synthetic */ et5 n1;
                public final /* synthetic */ ze o0;
                public final /* synthetic */ gt5 o1;
                public final /* synthetic */ gt5 p0;
                public final /* synthetic */ gt5 p1;
                public final /* synthetic */ boolean q0;
                public final /* synthetic */ et5 q1;
                public final /* synthetic */ Integer r0;
                public final /* synthetic */ gt5 r1;
                public final /* synthetic */ boolean s0;
                public final /* synthetic */ gt5 s1;
                public final /* synthetic */ v2 t;
                public final /* synthetic */ boolean t0;
                public final /* synthetic */ et5 t1;
                public final /* synthetic */ v2 u;
                public final /* synthetic */ boolean u0;
                public final /* synthetic */ gt5 u1;
                public final /* synthetic */ v2 v;
                public final /* synthetic */ y6j v0;
                public final /* synthetic */ vt5 v1;
                public final /* synthetic */ boolean w;
                public final /* synthetic */ String w0;
                public final /* synthetic */ et5 w1;
                public final /* synthetic */ v2 x;
                public final /* synthetic */ boolean x0;
                public final /* synthetic */ et5 x1;
                public final /* synthetic */ String y;
                public final /* synthetic */ boolean y0;
                public final /* synthetic */ ut5 y1;
                public final /* synthetic */ boolean z;
                public final /* synthetic */ boolean z0;
                public final /* synthetic */ ut5 z1;

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(1);
                    c6e.u(this.q, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, this.I, this.J, this.K, this.L, this.M, this.N, this.O, this.P, this.Q, this.R, this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, this.i0, this.j0, this.k0, this.l0, this.m0, this.n0, this.o0, this.p0, this.q0, this.r0, this.s0, this.t0, this.u0, this.v0, this.w0, this.x0, this.y0, this.z0, this.A0, this.B0, this.C0, this.D0, this.E0, this.F0, this.G0, this.H0, this.I0, this.J0, this.K0, this.L0, this.M0, this.N0, this.O0, this.P0, this.Q0, this.R0, this.S0, this.T0, this.U0, this.V0, this.W0, this.X0, this.Y0, this.Z0, this.a1, this.b1, this.c1, this.d1, this.e1, this.f1, this.g1, this.h1, this.i1, this.j1, this.k1, this.l1, this.m1, this.n1, this.o1, this.p1, this.q1, this.r1, this.s1, this.t1, this.u1, this.v1, this.w1, this.x1, this.y1, this.z1, (uu5) obj, iK);
                    return woi.a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v7, types: [k13] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, rc0] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v5, types: [p0d] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r3v5, types: [u97] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v6, types: [z57] */
    /* JADX WARN: Type inference failed for: r4v7 */
    public static final Object u0(rbh rbhVar, Context context, rc0 rc0Var, pbh pbhVar, s1e s1eVar, la3 la3Var) throws Throwable {
        ube ubeVar;
        ?? r4;
        p4g p4gVar;
        z57 z57Var;
        Context context2;
        p0d p0dVar;
        pbh pbhVar2;
        rc0 rc0Var2;
        rbh rbhVar2;
        p0d p0dVar2;
        u97 u97Var;
        z57 z57Var2;
        k13 k13Var;
        r13 r13Var;
        r13 r13Var2;
        int i;
        ?? r3 = context;
        ?? r2 = rc0Var;
        if (la3Var instanceof ube) {
            ubeVar = (ube) la3Var;
            i = ubeVar.E;
            if ((i & Integer.MIN_VALUE) != 0) {
                int i2 = i - Integer.MIN_VALUE;
                ubeVar.E = i2;
                r4 = i2;
            } else {
                ubeVar = new ube(la3Var);
                r4 = i;
            }
        } else {
            ubeVar = new ube(la3Var);
            r4 = i;
        }
        ube ubeVar2 = ubeVar;
        Object obj = ubeVar2.D;
        ?? r1 = ubeVar2.E;
        int i3 = 2;
        ja3 ja3Var = null;
        jc3 jc3Var = jc3.q;
        try {
            if (r1 != 0) {
                try {
                    if (r1 == 1) {
                        r13 r13Var3 = ubeVar2.C;
                        p0d p0dVar3 = ubeVar2.B;
                        p4g p4gVar2 = ubeVar2.A;
                        z57 z57Var3 = ubeVar2.z;
                        pbh pbhVar3 = (pbh) ubeVar2.y;
                        rc0 rc0Var3 = (rc0) ubeVar2.x;
                        Context context3 = (Context) ubeVar2.w;
                        rbh rbhVar3 = (rbh) ubeVar2.v;
                        d26.N(obj);
                        p4gVar = p4gVar2;
                        z57Var = z57Var3;
                        context2 = context3;
                        p0dVar = p0dVar3;
                        pbhVar2 = pbhVar3;
                        rc0Var2 = rc0Var3;
                        rbhVar2 = rbhVar3;
                        r13Var = r13Var3;
                    } else {
                        if (r1 != 2) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        k13 k13Var2 = (k13) ubeVar2.y;
                        p0dVar2 = (p0d) ubeVar2.x;
                        u97Var = (u97) ubeVar2.w;
                        z57Var2 = (z57) ubeVar2.v;
                        d26.N(obj);
                        k13Var = k13Var2;
                    }
                    k13Var.a();
                    z57Var2.a();
                    u97Var.l(null);
                    p0dVar2.B();
                    return woi.a;
                } catch (Throwable th) {
                    th = th;
                    r1.a();
                    r4.a();
                    r3.l(null);
                    r2.B();
                    throw th;
                }
            }
            d26.N(obj);
            z57Var = new z57(rbhVar);
            p4g p4gVarA = i53.A(rbhVar, null, null, new z61(i3, ja3Var, (byte) 9), 3);
            hc3 hc3Var = rbhVar.q;
            r2.getClass();
            c5d c5dVar = new c5d();
            n5g n5gVarA = o5g.a(Boolean.FALSE);
            tbe tbeVar = new tbe(rbhVar, r2, r3);
            s1eVar.getClass();
            w97 w97VarI = ick.i();
            u97 u97Var2 = (u97) hc3Var.i().R(akd.H);
            if (u97Var2 != null) {
                u97Var2.W(new njc(w97VarI, (byte) 16));
            }
            p0d p0dVar4 = new p0d(hc3Var.i().O(w97VarI).O(tbeVar));
            r13 r13Var4 = new r13(p0dVar4, new cd0(c5dVar));
            try {
                try {
                    ji jiVar = new ji(r13Var4, (rc0) r2, (Context) r3, p0dVar4, rbhVar, (ja3) null);
                    r13Var2 = r13Var4;
                    p0dVar4 = p0dVar4;
                    try {
                        i53.A(rbhVar, z57Var, null, jiVar, 2);
                        rc0Var2 = rc0Var;
                        p4gVar = p4gVarA;
                        try {
                            context2 = context;
                            rbhVar2 = rbhVar;
                            i53.A(rbhVar2, null, null, new skd(p0dVar4, rc0Var2, n5gVarA, context, c5dVar, rbhVar, pbhVar, null), 3);
                            z61 z61Var = new z61(i3, ja3Var, (byte) 8);
                            ubeVar2.v = rbhVar2;
                            ubeVar2.w = context2;
                            ubeVar2.x = rc0Var2;
                            pbhVar2 = pbhVar;
                            ubeVar2.y = pbhVar2;
                            ubeVar2.z = z57Var;
                            ubeVar2.A = p4gVar;
                            ubeVar2.B = p0dVar4;
                            ubeVar2.C = r13Var2;
                            ubeVar2.E = 1;
                            if (bf3.w(n5gVarA, z61Var, ubeVar2) != jc3Var) {
                                p0dVar = p0dVar4;
                                r13Var = r13Var2;
                            }
                            return jc3Var;
                        } catch (Throwable th2) {
                            th = th2;
                            r2 = p0dVar4;
                            r1 = r13Var2;
                            r4 = z57Var;
                            r3 = p4gVar;
                            r1.a();
                            r4.a();
                            r3.l(null);
                            r2.B();
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        p4gVar = p4gVarA;
                        r2 = p0dVar4;
                        r1 = r13Var2;
                        r4 = z57Var;
                        r3 = p4gVar;
                        r1.a();
                        r4.a();
                        r3.l(null);
                        r2.B();
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    r13Var2 = r13Var4;
                    p0dVar4 = p0dVar4;
                }
            } catch (Throwable th5) {
                th = th5;
                r13Var2 = r13Var4;
            }
            qxb qxbVar = new qxb(rbhVar2, pbhVar2, rc0Var2, z57Var);
            ubeVar2.v = z57Var;
            ubeVar2.w = p4gVar;
            ubeVar2.x = p0dVar;
            ubeVar2.y = r13Var;
            ubeVar2.z = null;
            ubeVar2.A = null;
            ubeVar2.B = null;
            ubeVar2.C = null;
            ubeVar2.E = 2;
            if (rc0Var2.d(context2, qxbVar, ubeVar2) != jc3Var) {
                p0dVar2 = p0dVar;
                z57Var2 = z57Var;
                u97Var = p4gVar;
                k13Var = r13Var;
                k13Var.a();
                z57Var2.a();
                u97Var.l(null);
                p0dVar2.B();
                return woi.a;
            }
            return jc3Var;
        } catch (Throwable th6) {
            th = th6;
            r2 = p0dVar;
            r1 = r13Var;
            r4 = z57Var;
            r3 = p4gVar;
            r1.a();
            r4.a();
            r3.l(null);
            r2.B();
            throw th;
        }
    }

    public static final long v(zz zzVar) {
        return ((wl2) zzVar.getValue()).a;
    }

    public static final String v0(cte cteVar) {
        String str = bne.a;
        return bne.l(cteVar.q ? ane.v : ane.u, cteVar.a, h7e.S(cteVar));
    }

    public static final boolean w(e4a e4aVar) {
        return ((Boolean) e4aVar.getValue()).booleanValue();
    }

    public static final Long w0(hw0 hw0Var, long j) {
        hw0Var.getClass();
        Long lValueOf = Long.valueOf(hw0Var.g);
        if (lValueOf.longValue() <= 0) {
            lValueOf = null;
        }
        if (lValueOf != null) {
            return Long.valueOf(j - lValueOf.longValue());
        }
        return null;
    }

    public static final boolean x(e4a e4aVar) {
        return ((Boolean) e4aVar.getValue()).booleanValue();
    }

    public static final a9h x0(hw0 hw0Var, boolean z) {
        boolean z2 = hw0Var.c;
        boolean z3 = hw0Var.b;
        if (hw0Var.d && !z3) {
            return a9h.w;
        }
        if (hw0Var.f && z3) {
            return a9h.x;
        }
        if (z && z3 && !z2) {
            return a9h.q;
        }
        a9h a9hVar = a9h.t;
        if (z) {
            return a9hVar;
        }
        if (z3) {
            return z2 ? a9hVar : a9h.u;
        }
        return a9h.v;
    }

    public static final boolean y(e4a e4aVar) {
        return ((Boolean) e4aVar.getValue()).booleanValue();
    }

    public static final b9h y0(hw0 hw0Var, boolean z, boolean z2) {
        hw0Var.getClass();
        boolean z3 = hw0Var.b;
        if (hw0Var.f && z3) {
            return b9h.q;
        }
        if (hw0Var.d && !z3) {
            return b9h.t;
        }
        if (z) {
            return b9h.w;
        }
        return z2 ? b9h.v : b9h.u;
    }

    public static final wl2 z(e4a e4aVar) {
        return (wl2) e4aVar.getValue();
    }

    public static final Set z0(d18 d18Var) {
        d18Var.getClass();
        return (d18Var.v || d18Var.B != null || !d18Var.e() || d18Var.C || d18Var.D || d18Var.J || d18Var.n() || (d18Var.j + d18Var.k) + d18Var.l < 3) ? tp4.q : ual.a0(fch.B);
    }
}
