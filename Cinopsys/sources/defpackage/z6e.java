package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.util.SizeF;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.work.impl.WorkDatabase;
import com.cinopsys.movieshows.R;
import j$.time.LocalTime;
import j$.time.format.DateTimeFormatter;
import j$.time.format.TextStyle;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes2.dex */
public abstract class z6e {
    public static jw6 a;
    public static jw6 b;
    public static jw6 c;
    public static jw6 d;
    public static jw6 e;
    public static jw6 f;
    public static jw6 g;
    public static jw6 h;

    public static final void A(gt5 gt5Var, et5 et5Var, j87 j87Var, uu5 uu5Var, int i) {
        gt5 gt5Var2;
        j87 j87Var2;
        int i2;
        j87 j87Var3;
        et5 et5Var2;
        uu5 uu5Var2 = uu5Var;
        gt5Var.getClass();
        et5Var.getClass();
        uu5Var2.k0(1845845571);
        byte b2 = 4;
        int i3 = i | (uu5Var2.i(gt5Var) ? 4 : 2) | (uu5Var2.i(et5Var) ? 32 : 16) | 128;
        if (uu5Var2.Y(i3 & 1, (i3 & 147) != 146)) {
            uu5Var2.d0();
            if ((i & 1) == 0 || uu5Var2.D()) {
                wzi wziVarA = zl9.a(uu5Var2);
                uu5Var2 = uu5Var;
                i2 = i3 & (-897);
                j87Var3 = (j87) d26.R(r1d.a(j87.class), wziVarA, null, (szi) uu5Var2.k(zl9.a), v76.I(wziVarA), uu5Var);
            } else {
                uu5Var2.b0();
                i2 = i3 & (-897);
                j87Var3 = j87Var;
            }
            uu5Var2.s();
            e4a e4aVarB = zsk.B(j87Var3.f, uu5Var2);
            e4a e4aVarB2 = zsk.B(j87Var3.g, uu5Var2);
            Object objT = uu5Var2.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = tl8.B(Boolean.FALSE);
                uu5Var2.t0(objT);
            }
            e4a e4aVar = (e4a) objT;
            Context context = (Context) uu5Var2.k(st.b);
            pg pgVar = new pg(b2);
            boolean zI = uu5Var2.i(j87Var3) | uu5Var2.i(context);
            Object objT2 = uu5Var2.T();
            if (zI || objT2 == jy1Var) {
                objT2 = new qxb((Object) j87Var3, (Object) context, (Object) e4aVar, (byte) 29);
                uu5Var2.t0(objT2);
            }
            ti8 ti8VarA0 = qgl.a0(pgVar, (gt5) objT2, uu5Var2);
            Object objT3 = uu5Var2.T();
            if (objT3 == jy1Var) {
                objT3 = tl8.B(Boolean.TRUE);
                uu5Var2.t0(objT3);
            }
            e4a e4aVar2 = (e4a) objT3;
            Object objT4 = uu5Var2.T();
            if (objT4 == jy1Var) {
                objT4 = new axe(e4aVar2, (byte) 18);
                uu5Var2.t0(objT4);
            }
            jn4.c(woi.a, (gt5) objT4, uu5Var2);
            lqd lqdVarA0 = bf3.a0(uu5Var2);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarJ0 = leg.J0(leg.H0(bf3.c0(ttf.d(pr9Var, 1.0f), lqdVarA0, true), 24.0f, 0.0f, 2), 0.0f, 72.0f, 0.0f, 120.0f, 5);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarJ0);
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
            String strD0 = ual.d0(R.string.sync_picker_onboarding_title, uu5Var2);
            zk4 zk4Var = sl8.a;
            j87 j87Var4 = j87Var3;
            r4h.b(strD0, null, ((pl8) uu5Var2.k(zk4Var)).a.o, null, qt.D(26), null, po5.A, 0L, null, null, qt.D(32), 0, false, 0, 0, null, null, uu5Var, 1597440, 48, 260010);
            r4h.b(fk2.l(8.0f, R.string.sync_picker_onboarding_subtitle, uu5Var, uu5Var, pr9Var), null, ((pl8) uu5Var.k(zk4Var)).a.s, null, qt.D(14), null, null, 0L, null, null, qt.D(21), 0, false, 0, 0, null, null, uu5Var, 24576, 48, 260074);
            ayc.k(uu5Var, ttf.h(pr9Var, 24.0f));
            Map map = (Map) e4aVarB.getValue();
            boolean zG = uu5Var.g(e4aVarB) | ((i2 & 112) == 32) | ((i2 & 14) == 4);
            Object objT5 = uu5Var.T();
            if (zG || objT5 == jy1Var) {
                gt5Var2 = gt5Var;
                et5Var2 = et5Var;
                objT5 = new dng(et5Var2, gt5Var2, e4aVarB, (byte) 0);
                uu5Var.t0(objT5);
            } else {
                gt5Var2 = gt5Var;
                et5Var2 = et5Var;
            }
            rpe.s(map, (gt5) objT5, et5Var2, null, uu5Var, (i2 << 3) & 896);
            uu5Var2 = uu5Var;
            a7e.o0(fk2.l(22.0f, R.string.sync_picker_backup_heading, uu5Var2, uu5Var2, pr9Var), null, null, uu5Var2, 0, 6);
            boolean zBooleanValue = ((Boolean) e4aVar.getValue()).booleanValue();
            boolean zG2 = uu5Var2.g(e4aVarB2) | uu5Var2.i(j87Var4) | uu5Var2.i(ti8VarA0) | uu5Var2.i(context);
            Object objT6 = uu5Var2.T();
            if (zG2 || objT6 == jy1Var) {
                eng engVar = new eng(j87Var4, e4aVar, e4aVarB2, e4aVar2, ti8VarA0, context);
                uu5Var2.t0(engVar);
                objT6 = engVar;
            }
            a7e.f(0, 4, (et5) ((fu5) objT6), uu5Var2, null, zBooleanValue);
            uu5Var2.r(true);
            j87Var2 = j87Var4;
        } else {
            gt5Var2 = gt5Var;
            uu5Var2.b0();
            j87Var2 = j87Var;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ybg((Object) gt5Var2, et5Var, (Object) j87Var2, i, (byte) 6);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void B(ecb ecbVar, boolean z, t8g t8gVar, k9g k9gVar, et5 et5Var, sr9 sr9Var, uu5 uu5Var, int i) {
        int i2;
        boolean z2;
        k9g k9gVar2;
        et5 et5Var2;
        sr9 sr9Var2;
        cz2 cz2VarN;
        t8gVar.getClass();
        k9gVar.getClass();
        uu5Var.k0(491379298);
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(ecbVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            z2 = z;
            i2 |= uu5Var.h(z2) ? 32 : 16;
        } else {
            z2 = z;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.g(t8gVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            k9gVar2 = k9gVar;
            i2 |= uu5Var.g(k9gVar2) ? 2048 : 1024;
        } else {
            k9gVar2 = k9gVar;
        }
        if ((i & 24576) == 0) {
            et5Var2 = et5Var;
            i2 |= uu5Var.i(et5Var2) ? 16384 : 8192;
        } else {
            et5Var2 = et5Var;
        }
        int i3 = i2 | 196608;
        if (uu5Var.Y(i3 & 1, (74899 & i3) != 74898)) {
            mx6 mx6VarH0 = ayc.h0(ze0.M0(new ryg[]{!ecbVar.k.isEmpty() || !ecbVar.l.isEmpty() ? ryg.t : null, !ecbVar.m.isEmpty() || !ecbVar.n.isEmpty() ? ryg.u : null}));
            Object[] objArr = new Object[0];
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                objT = new anf((byte) 28);
                uu5Var.t0(objT);
            }
            e4a e4aVar = (e4a) bf3.W(objArr, (et5) objT, uu5Var, 48);
            ryg rygVar = (ryg) e4aVar.getValue();
            if (!mx6VarH0.contains(rygVar)) {
                rygVar = null;
            }
            if (rygVar == null) {
                rygVar = (ryg) ql2.M0(mx6VarH0);
            }
            Integer num = ecbVar.F;
            String strE0 = ual.e0(R.string.stats_details_coverage, new Object[]{x7g.g((num != null ? num.intValue() : 0) / 100.0f)}, uu5Var);
            String strD0 = ual.d0(R.string.stats_card_taste, uu5Var);
            if (((k0) mx6VarH0).b() <= 1 || rygVar == null) {
                uu5Var.i0(1433147556);
                uu5Var.r(false);
                cz2VarN = null;
            } else {
                uu5Var.i0(1433059051);
                cz2VarN = ul8.N(1160402077, new ied(mx6VarH0, rygVar, e4aVar, t8gVar), uu5Var);
                uu5Var.r(false);
            }
            cz2 cz2VarN2 = ul8.N(-1772476397, new tx1(ecbVar, strE0, rygVar, t8gVar, k9gVar2, et5Var2, z2), uu5Var);
            pr9 pr9Var = pr9.q;
            h9g.f(((i3 >> 12) & 112) | 196608, 12, cz2VarN, cz2VarN2, uu5Var, pr9Var, strD0);
            sr9Var2 = pr9Var;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new qf1((Object) ecbVar, z, (Object) t8gVar, (Object) k9gVar, (qt5) et5Var, (Object) sr9Var2, i, (byte) 12);
        }
    }

    public static final void C(mx6 mx6Var, ryg rygVar, gt5 gt5Var, t8g t8gVar, uu5 uu5Var, int i) {
        uu5Var.k0(503429503);
        int i2 = i | (uu5Var.g(mx6Var) ? 4 : 2) | (uu5Var.e(rygVar.ordinal()) ? 32 : 16) | (uu5Var.i(gt5Var) ? 256 : 128) | (uu5Var.g(t8gVar) ? 2048 : 1024);
        if (uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            uu5Var.i0(-1535546465);
            ArrayList arrayList = new ArrayList(rl2.t0(mx6Var, 10));
            Iterator<E> it = mx6Var.iterator();
            while (it.hasNext()) {
                arrayList.add(ual.d0(((ryg) it.next()).q, uu5Var));
            }
            uu5Var.r(false);
            mx6 mx6VarH0 = ayc.h0(arrayList);
            int iIndexOf = mx6Var.indexOf(rygVar);
            boolean z = ((i2 & 896) == 256) | ((i2 & 14) == 4);
            Object objT = uu5Var.T();
            if (z || objT == a13.a) {
                objT = new xd3(gt5Var, mx6Var);
                uu5Var.t0(objT);
            }
            c6e.Q(mx6VarH0, iIndexOf, (gt5) objT, t8gVar.l, ((pl8) uu5Var.k(sl8.a)).a.s, null, true, uu5Var, 1572864, 32);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ied(mx6Var, rygVar, gt5Var, t8gVar, i);
        }
    }

    public static final void D(boolean z, xad xadVar, z2h z2hVar, uu5 uu5Var, int i) {
        v4h v4hVarE;
        uu5Var.k0(-1344558920);
        int i2 = (uu5Var.e(xadVar.ordinal()) ? 32 : 16) | i | (uu5Var.i(z2hVar) ? 256 : 128);
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            boolean zG = uu5Var.g(z2hVar);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (zG || objT == jy1Var) {
                objT = new w2h(z2hVar, z);
                uu5Var.t0(objT);
            }
            o0h o0hVar = (o0h) objT;
            boolean zI = uu5Var.i(z2hVar);
            Object objT2 = uu5Var.T();
            if (zI || objT2 == jy1Var) {
                objT2 = new a3h(z2hVar, z);
                uu5Var.t0(objT2);
            }
            cna cnaVar = (cna) objT2;
            boolean zH = h5h.h(z2hVar.l().b);
            int i3 = (int) (z ? z2hVar.l().b >> 32 : z2hVar.l().b & 4294967295L);
            eq7 eq7Var = z2hVar.d;
            float fG0 = (eq7Var == null || (v4hVarE = eq7Var.e()) == null) ? 0.0f : h6e.g0(v4hVarE.a, i3);
            boolean zI2 = uu5Var.i(o0hVar);
            Object objT3 = uu5Var.T();
            if (zI2 || objT3 == jy1Var) {
                objT3 = new aa(o0hVar, (byte) 10);
                uu5Var.t0(objT3);
            }
            k2g.o(cnaVar, z, xadVar, zH, 0L, fG0, rjg.b(pr9.q, o0hVar, (PointerInputEventHandler) objT3), uu5Var, (i2 << 3) & 1008, 16);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new kd0(z, xadVar, z2hVar, i);
        }
    }

    public static final void E(String str, String str2, uu5 uu5Var, int i) {
        int i2;
        uu5Var.k0(1934984564);
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | (uu5Var.g(str2) ? 32 : 16);
        if (uu5Var.Y(i3 & 1, (i3 & 19) != 18)) {
            p(str, ul8.N(-2107514986, new bda(str2, (byte) 22), uu5Var), uu5Var, (i3 & 14) | 48);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new eda(str, str2, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0297  */
    /* JADX WARN: Code duplicated, block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x005f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0064  */
    /* JADX WARN: Code duplicated, block: B:37:0x0068  */
    /* JADX WARN: Code duplicated, block: B:39:0x0070  */
    /* JADX WARN: Code duplicated, block: B:40:0x0073  */
    /* JADX WARN: Code duplicated, block: B:44:0x007a  */
    /* JADX WARN: Code duplicated, block: B:46:0x0080  */
    /* JADX WARN: Code duplicated, block: B:47:0x0083  */
    /* JADX WARN: Code duplicated, block: B:51:0x008b  */
    /* JADX WARN: Code duplicated, block: B:53:0x0091  */
    /* JADX WARN: Code duplicated, block: B:54:0x0094  */
    /* JADX WARN: Code duplicated, block: B:58:0x009c  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:80:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:82:0x0116  */
    /* JADX WARN: Code duplicated, block: B:83:0x011a  */
    /* JADX WARN: Code duplicated, block: B:86:0x0161  */
    /* JADX WARN: Code duplicated, block: B:87:0x0165  */
    /* JADX WARN: Code duplicated, block: B:90:0x01c2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:93:0x0228  */
    /* JADX WARN: Code duplicated, block: B:96:0x0257  */
    /* JADX WARN: Code duplicated, block: B:99:0x028c  */
    public static final void F(final List list, final boolean z, sr9 sr9Var, int i, final gt5 gt5Var, final et5 et5Var, final gt5 gt5Var2, uu5 uu5Var, final int i2, final int i3) {
        int i4;
        sr9 sr9Var2;
        int i5;
        int i6;
        int i7;
        boolean z2;
        final sr9 sr9Var3;
        final int i8;
        f0d f0dVarW;
        pr9 pr9Var;
        sr9 sr9Var4;
        int i9;
        boolean z3;
        za7 za7Var;
        Object objT;
        int i10;
        int i11;
        int i12;
        uu5 uu5Var2 = uu5Var;
        list.getClass();
        uu5Var2.k0(-39641935);
        if ((i2 & 6) == 0) {
            i4 = ((i2 & 8) == 0 ? uu5Var2.g(list) : uu5Var2.i(list) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= uu5Var2.h(z) ? 32 : 16;
        }
        int i13 = i3 & 4;
        if (i13 == 0) {
            if ((i2 & 384) == 0) {
                sr9Var2 = sr9Var;
                i4 |= uu5Var2.g(sr9Var2) ? 256 : 128;
            }
            i5 = i3 & 8;
            if (i5 != 0) {
                if ((i2 & 3072) == 0) {
                    i6 = i;
                    if (uu5Var2.e(i6)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i4 |= i7;
                }
                if ((i2 & 24576) == 0) {
                    if (uu5Var2.i(gt5Var)) {
                        i12 = 16384;
                    } else {
                        i12 = 8192;
                    }
                    i4 |= i12;
                }
                if ((196608 & i2) == 0) {
                    if (uu5Var2.i(et5Var)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i4 |= i11;
                }
                if ((1572864 & i2) == 0) {
                    if (uu5Var2.i(gt5Var2)) {
                        i10 = 1048576;
                    } else {
                        i10 = 524288;
                    }
                    i4 |= i10;
                }
                if ((599187 & i4) != 599186) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (uu5Var2.Y(i4 & 1, z2)) {
                    pr9Var = pr9.q;
                    if (i13 != 0) {
                        sr9Var4 = pr9Var;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if (i5 != 0) {
                        i9 = 15;
                    } else {
                        i9 = i6;
                    }
                    boolean zIsEmpty = list.isEmpty();
                    if (z && zIsEmpty) {
                        uu5Var2.i0(147116593);
                        uu5Var2.r(false);
                        i8 = i9;
                    } else {
                        uu5Var2.i0(143691589);
                        sr9 sr9VarF0 = leg.F0(ttf.d(sr9Var4, 1.0f), 16.0f);
                        bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
                        int iHashCode = Long.hashCode(uu5Var2.U);
                        scb scbVarM = uu5Var2.m();
                        sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarF0);
                        u03.d.getClass();
                        uu5Var2.m0();
                        z3 = uu5Var2.T;
                        za7Var = ci7.l0;
                        if (z3) {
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
                        tl8.P(e00Var4, uu5Var2, sr9VarF1);
                        sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
                        int i14 = i4;
                        xhd xhdVarA = uhd.a(jn4.g, xe8.E, uu5Var2, 54);
                        int iHashCode2 = Long.hashCode(uu5Var2.U);
                        scb scbVarM2 = uu5Var2.m();
                        sr9 sr9VarF2 = v7h.f0(uu5Var2, sr9VarF);
                        uu5Var2.m0();
                        if (uu5Var2.T) {
                            uu5Var2.l(za7Var);
                        } else {
                            uu5Var2.w0();
                        }
                        tl8.P(e00Var, uu5Var2, xhdVarA);
                        tl8.P(e00Var2, uu5Var2, scbVarM2);
                        tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
                        tl8.P(e00Var4, uu5Var2, sr9VarF2);
                        String strD0 = ual.d0(R.string.cast_and_crew, uu5Var2);
                        zk4 zk4Var = sl8.a;
                        i8 = i9;
                        r4h.b(strD0, null, ((pl8) uu5Var2.k(zk4Var)).a.q, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.h, uu5Var, 1572864, 0, 131002);
                        uu5Var2 = uu5Var;
                        if (et5Var != null || zIsEmpty) {
                            uu5Var2.i0(1477632988);
                            uu5Var2.r(false);
                        } else {
                            uu5Var2.i0(1477232654);
                            r4h.b(ual.d0(R.string.see_all, uu5Var2), leg.F0(ayc.q(pr9Var, false, null, null, et5Var, 15), 8.0f), ((hc2) uu5Var2.k(p6h.g)).i, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.m, uu5Var, 0, 0, 131064);
                            uu5Var2 = uu5Var;
                            uu5Var2.r(false);
                        }
                        uu5Var2.r(true);
                        ayc.k(uu5Var2, ttf.h(r34, 16.0f));
                        sr9 sr9VarJ = qt.J(pr9Var, new zz2((byte) 24));
                        Boolean boolValueOf = Boolean.valueOf(z);
                        objT = uu5Var2.T();
                        if (objT == a13.a) {
                            objT = new j4h((byte) 20);
                            uu5Var2.t0(objT);
                        }
                        rn3.b(boolValueOf, sr9VarJ, (gt5) objT, null, "tmdbCastTransition", null, ul8.N(-1730689659, new ut0(list, i8, gt5Var, gt5Var2), uu5Var2), uu5Var2, ((i14 >> 3) & 14) | 1597824, 40);
                        uu5Var2.r(true);
                        uu5Var2.r(false);
                    }
                    sr9Var3 = sr9Var4;
                } else {
                    uu5Var2.b0();
                    sr9Var3 = sr9Var2;
                    i8 = i6;
                }
                f0dVarW = uu5Var2.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: xeh
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            z6e.F(list, z, sr9Var3, i8, gt5Var, et5Var, gt5Var2, (uu5) obj, nal.K(i2 | 1), i3);
                            return woi.a;
                        }
                    };
                }
            }
            i4 |= 3072;
            i6 = i;
            if ((i2 & 24576) == 0) {
                if (uu5Var2.i(gt5Var)) {
                    i12 = 16384;
                } else {
                    i12 = 8192;
                }
                i4 |= i12;
            }
            if ((196608 & i2) == 0) {
                if (uu5Var2.i(et5Var)) {
                    i11 = 131072;
                } else {
                    i11 = 65536;
                }
                i4 |= i11;
            }
            if ((1572864 & i2) == 0) {
                if (uu5Var2.i(gt5Var2)) {
                    i10 = 1048576;
                } else {
                    i10 = 524288;
                }
                i4 |= i10;
            }
            if ((599187 & i4) != 599186) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (uu5Var2.Y(i4 & 1, z2)) {
                pr9Var = pr9.q;
                if (i13 != 0) {
                    sr9Var4 = pr9Var;
                } else {
                    sr9Var4 = sr9Var2;
                }
                if (i5 != 0) {
                    i9 = 15;
                } else {
                    i9 = i6;
                }
                boolean zIsEmpty2 = list.isEmpty();
                if (z) {
                    uu5Var2.i0(143691589);
                    sr9 sr9VarF3 = leg.F0(ttf.d(sr9Var4, 1.0f), 16.0f);
                    bo2 bo2VarA2 = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
                    int iHashCode3 = Long.hashCode(uu5Var2.U);
                    scb scbVarM3 = uu5Var2.m();
                    sr9 sr9VarF4 = v7h.f0(uu5Var2, sr9VarF3);
                    u03.d.getClass();
                    uu5Var2.m0();
                    z3 = uu5Var2.T;
                    za7Var = ci7.l0;
                    if (z3) {
                        uu5Var2.l(za7Var);
                    } else {
                        uu5Var2.w0();
                    }
                    e00 e00Var5 = akd.y;
                    tl8.P(e00Var5, uu5Var2, bo2VarA2);
                    e00 e00Var6 = akd.x;
                    tl8.P(e00Var6, uu5Var2, scbVarM3);
                    Integer numValueOf2 = Integer.valueOf(iHashCode3);
                    e00 e00Var7 = akd.z;
                    tl8.P(e00Var7, uu5Var2, numValueOf2);
                    tl8.K(uu5Var2);
                    e00 e00Var8 = akd.w;
                    tl8.P(e00Var8, uu5Var2, sr9VarF4);
                    sr9 sr9VarF5 = ttf.f(pr9Var, 1.0f);
                    int i15 = i4;
                    xhd xhdVarA2 = uhd.a(jn4.g, xe8.E, uu5Var2, 54);
                    int iHashCode4 = Long.hashCode(uu5Var2.U);
                    scb scbVarM4 = uu5Var2.m();
                    sr9 sr9VarF6 = v7h.f0(uu5Var2, sr9VarF5);
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(za7Var);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(e00Var5, uu5Var2, xhdVarA2);
                    tl8.P(e00Var6, uu5Var2, scbVarM4);
                    tb2.x(iHashCode4, uu5Var2, e00Var7, uu5Var2);
                    tl8.P(e00Var8, uu5Var2, sr9VarF6);
                    String strD1 = ual.d0(R.string.cast_and_crew, uu5Var2);
                    zk4 zk4Var2 = sl8.a;
                    i8 = i9;
                    r4h.b(strD1, null, ((pl8) uu5Var2.k(zk4Var2)).a.q, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var2)).b.h, uu5Var, 1572864, 0, 131002);
                    uu5Var2 = uu5Var;
                    if (et5Var != null) {
                        uu5Var2.i0(1477632988);
                        uu5Var2.r(false);
                    } else {
                        uu5Var2.i0(1477632988);
                        uu5Var2.r(false);
                    }
                    uu5Var2.r(true);
                    ayc.k(uu5Var2, ttf.h(r34, 16.0f));
                    sr9 sr9VarJ2 = qt.J(pr9Var, new zz2((byte) 24));
                    Boolean boolValueOf2 = Boolean.valueOf(z);
                    objT = uu5Var2.T();
                    if (objT == a13.a) {
                        objT = new j4h((byte) 20);
                        uu5Var2.t0(objT);
                    }
                    rn3.b(boolValueOf2, sr9VarJ2, (gt5) objT, null, "tmdbCastTransition", null, ul8.N(-1730689659, new ut0(list, i8, gt5Var, gt5Var2), uu5Var2), uu5Var2, ((i15 >> 3) & 14) | 1597824, 40);
                    uu5Var2.r(true);
                    uu5Var2.r(false);
                } else {
                    uu5Var2.i0(143691589);
                    sr9 sr9VarF7 = leg.F0(ttf.d(sr9Var4, 1.0f), 16.0f);
                    bo2 bo2VarA3 = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
                    int iHashCode5 = Long.hashCode(uu5Var2.U);
                    scb scbVarM5 = uu5Var2.m();
                    sr9 sr9VarF8 = v7h.f0(uu5Var2, sr9VarF7);
                    u03.d.getClass();
                    uu5Var2.m0();
                    z3 = uu5Var2.T;
                    za7Var = ci7.l0;
                    if (z3) {
                        uu5Var2.l(za7Var);
                    } else {
                        uu5Var2.w0();
                    }
                    e00 e00Var9 = akd.y;
                    tl8.P(e00Var9, uu5Var2, bo2VarA3);
                    e00 e00Var10 = akd.x;
                    tl8.P(e00Var10, uu5Var2, scbVarM5);
                    Integer numValueOf3 = Integer.valueOf(iHashCode5);
                    e00 e00Var11 = akd.z;
                    tl8.P(e00Var11, uu5Var2, numValueOf3);
                    tl8.K(uu5Var2);
                    e00 e00Var12 = akd.w;
                    tl8.P(e00Var12, uu5Var2, sr9VarF8);
                    sr9 sr9VarF9 = ttf.f(pr9Var, 1.0f);
                    int i16 = i4;
                    xhd xhdVarA3 = uhd.a(jn4.g, xe8.E, uu5Var2, 54);
                    int iHashCode6 = Long.hashCode(uu5Var2.U);
                    scb scbVarM6 = uu5Var2.m();
                    sr9 sr9VarF10 = v7h.f0(uu5Var2, sr9VarF9);
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(za7Var);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(e00Var9, uu5Var2, xhdVarA3);
                    tl8.P(e00Var10, uu5Var2, scbVarM6);
                    tb2.x(iHashCode6, uu5Var2, e00Var11, uu5Var2);
                    tl8.P(e00Var12, uu5Var2, sr9VarF10);
                    String strD2 = ual.d0(R.string.cast_and_crew, uu5Var2);
                    zk4 zk4Var3 = sl8.a;
                    i8 = i9;
                    r4h.b(strD2, null, ((pl8) uu5Var2.k(zk4Var3)).a.q, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var3)).b.h, uu5Var, 1572864, 0, 131002);
                    uu5Var2 = uu5Var;
                    if (et5Var != null) {
                        uu5Var2.i0(1477632988);
                        uu5Var2.r(false);
                    } else {
                        uu5Var2.i0(1477632988);
                        uu5Var2.r(false);
                    }
                    uu5Var2.r(true);
                    ayc.k(uu5Var2, ttf.h(r34, 16.0f));
                    sr9 sr9VarJ3 = qt.J(pr9Var, new zz2((byte) 24));
                    Boolean boolValueOf3 = Boolean.valueOf(z);
                    objT = uu5Var2.T();
                    if (objT == a13.a) {
                        objT = new j4h((byte) 20);
                        uu5Var2.t0(objT);
                    }
                    rn3.b(boolValueOf3, sr9VarJ3, (gt5) objT, null, "tmdbCastTransition", null, ul8.N(-1730689659, new ut0(list, i8, gt5Var, gt5Var2), uu5Var2), uu5Var2, ((i16 >> 3) & 14) | 1597824, 40);
                    uu5Var2.r(true);
                    uu5Var2.r(false);
                }
                sr9Var3 = sr9Var4;
            } else {
                uu5Var2.b0();
                sr9Var3 = sr9Var2;
                i8 = i6;
            }
            f0dVarW = uu5Var2.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: xeh
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        z6e.F(list, z, sr9Var3, i8, gt5Var, et5Var, gt5Var2, (uu5) obj, nal.K(i2 | 1), i3);
                        return woi.a;
                    }
                };
            }
        }
        i4 |= 384;
        sr9Var2 = sr9Var;
        i5 = i3 & 8;
        if (i5 != 0) {
            if ((i2 & 3072) == 0) {
                i6 = i;
                if (uu5Var2.e(i6)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i4 |= i7;
            }
            if ((i2 & 24576) == 0) {
                if (uu5Var2.i(gt5Var)) {
                    i12 = 16384;
                } else {
                    i12 = 8192;
                }
                i4 |= i12;
            }
            if ((196608 & i2) == 0) {
                if (uu5Var2.i(et5Var)) {
                    i11 = 131072;
                } else {
                    i11 = 65536;
                }
                i4 |= i11;
            }
            if ((1572864 & i2) == 0) {
                if (uu5Var2.i(gt5Var2)) {
                    i10 = 1048576;
                } else {
                    i10 = 524288;
                }
                i4 |= i10;
            }
            if ((599187 & i4) != 599186) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (uu5Var2.Y(i4 & 1, z2)) {
                pr9Var = pr9.q;
                if (i13 != 0) {
                    sr9Var4 = pr9Var;
                } else {
                    sr9Var4 = sr9Var2;
                }
                if (i5 != 0) {
                    i9 = 15;
                } else {
                    i9 = i6;
                }
                boolean zIsEmpty3 = list.isEmpty();
                if (z) {
                    uu5Var2.i0(143691589);
                    sr9 sr9VarF11 = leg.F0(ttf.d(sr9Var4, 1.0f), 16.0f);
                    bo2 bo2VarA4 = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
                    int iHashCode7 = Long.hashCode(uu5Var2.U);
                    scb scbVarM7 = uu5Var2.m();
                    sr9 sr9VarF12 = v7h.f0(uu5Var2, sr9VarF11);
                    u03.d.getClass();
                    uu5Var2.m0();
                    z3 = uu5Var2.T;
                    za7Var = ci7.l0;
                    if (z3) {
                        uu5Var2.l(za7Var);
                    } else {
                        uu5Var2.w0();
                    }
                    e00 e00Var13 = akd.y;
                    tl8.P(e00Var13, uu5Var2, bo2VarA4);
                    e00 e00Var14 = akd.x;
                    tl8.P(e00Var14, uu5Var2, scbVarM7);
                    Integer numValueOf4 = Integer.valueOf(iHashCode7);
                    e00 e00Var15 = akd.z;
                    tl8.P(e00Var15, uu5Var2, numValueOf4);
                    tl8.K(uu5Var2);
                    e00 e00Var16 = akd.w;
                    tl8.P(e00Var16, uu5Var2, sr9VarF12);
                    sr9 sr9VarF13 = ttf.f(pr9Var, 1.0f);
                    int i17 = i4;
                    xhd xhdVarA4 = uhd.a(jn4.g, xe8.E, uu5Var2, 54);
                    int iHashCode8 = Long.hashCode(uu5Var2.U);
                    scb scbVarM8 = uu5Var2.m();
                    sr9 sr9VarF14 = v7h.f0(uu5Var2, sr9VarF13);
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(za7Var);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(e00Var13, uu5Var2, xhdVarA4);
                    tl8.P(e00Var14, uu5Var2, scbVarM8);
                    tb2.x(iHashCode8, uu5Var2, e00Var15, uu5Var2);
                    tl8.P(e00Var16, uu5Var2, sr9VarF14);
                    String strD3 = ual.d0(R.string.cast_and_crew, uu5Var2);
                    zk4 zk4Var4 = sl8.a;
                    i8 = i9;
                    r4h.b(strD3, null, ((pl8) uu5Var2.k(zk4Var4)).a.q, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var4)).b.h, uu5Var, 1572864, 0, 131002);
                    uu5Var2 = uu5Var;
                    if (et5Var != null) {
                        uu5Var2.i0(1477632988);
                        uu5Var2.r(false);
                    } else {
                        uu5Var2.i0(1477632988);
                        uu5Var2.r(false);
                    }
                    uu5Var2.r(true);
                    ayc.k(uu5Var2, ttf.h(r34, 16.0f));
                    sr9 sr9VarJ4 = qt.J(pr9Var, new zz2((byte) 24));
                    Boolean boolValueOf4 = Boolean.valueOf(z);
                    objT = uu5Var2.T();
                    if (objT == a13.a) {
                        objT = new j4h((byte) 20);
                        uu5Var2.t0(objT);
                    }
                    rn3.b(boolValueOf4, sr9VarJ4, (gt5) objT, null, "tmdbCastTransition", null, ul8.N(-1730689659, new ut0(list, i8, gt5Var, gt5Var2), uu5Var2), uu5Var2, ((i17 >> 3) & 14) | 1597824, 40);
                    uu5Var2.r(true);
                    uu5Var2.r(false);
                } else {
                    uu5Var2.i0(143691589);
                    sr9 sr9VarF15 = leg.F0(ttf.d(sr9Var4, 1.0f), 16.0f);
                    bo2 bo2VarA5 = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
                    int iHashCode9 = Long.hashCode(uu5Var2.U);
                    scb scbVarM9 = uu5Var2.m();
                    sr9 sr9VarF16 = v7h.f0(uu5Var2, sr9VarF15);
                    u03.d.getClass();
                    uu5Var2.m0();
                    z3 = uu5Var2.T;
                    za7Var = ci7.l0;
                    if (z3) {
                        uu5Var2.l(za7Var);
                    } else {
                        uu5Var2.w0();
                    }
                    e00 e00Var17 = akd.y;
                    tl8.P(e00Var17, uu5Var2, bo2VarA5);
                    e00 e00Var18 = akd.x;
                    tl8.P(e00Var18, uu5Var2, scbVarM9);
                    Integer numValueOf5 = Integer.valueOf(iHashCode9);
                    e00 e00Var19 = akd.z;
                    tl8.P(e00Var19, uu5Var2, numValueOf5);
                    tl8.K(uu5Var2);
                    e00 e00Var110 = akd.w;
                    tl8.P(e00Var110, uu5Var2, sr9VarF16);
                    sr9 sr9VarF17 = ttf.f(pr9Var, 1.0f);
                    int i18 = i4;
                    xhd xhdVarA5 = uhd.a(jn4.g, xe8.E, uu5Var2, 54);
                    int iHashCode10 = Long.hashCode(uu5Var2.U);
                    scb scbVarM10 = uu5Var2.m();
                    sr9 sr9VarF18 = v7h.f0(uu5Var2, sr9VarF17);
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(za7Var);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(e00Var17, uu5Var2, xhdVarA5);
                    tl8.P(e00Var18, uu5Var2, scbVarM10);
                    tb2.x(iHashCode10, uu5Var2, e00Var19, uu5Var2);
                    tl8.P(e00Var110, uu5Var2, sr9VarF18);
                    String strD4 = ual.d0(R.string.cast_and_crew, uu5Var2);
                    zk4 zk4Var5 = sl8.a;
                    i8 = i9;
                    r4h.b(strD4, null, ((pl8) uu5Var2.k(zk4Var5)).a.q, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var5)).b.h, uu5Var, 1572864, 0, 131002);
                    uu5Var2 = uu5Var;
                    if (et5Var != null) {
                        uu5Var2.i0(1477632988);
                        uu5Var2.r(false);
                    } else {
                        uu5Var2.i0(1477632988);
                        uu5Var2.r(false);
                    }
                    uu5Var2.r(true);
                    ayc.k(uu5Var2, ttf.h(r34, 16.0f));
                    sr9 sr9VarJ5 = qt.J(pr9Var, new zz2((byte) 24));
                    Boolean boolValueOf5 = Boolean.valueOf(z);
                    objT = uu5Var2.T();
                    if (objT == a13.a) {
                        objT = new j4h((byte) 20);
                        uu5Var2.t0(objT);
                    }
                    rn3.b(boolValueOf5, sr9VarJ5, (gt5) objT, null, "tmdbCastTransition", null, ul8.N(-1730689659, new ut0(list, i8, gt5Var, gt5Var2), uu5Var2), uu5Var2, ((i18 >> 3) & 14) | 1597824, 40);
                    uu5Var2.r(true);
                    uu5Var2.r(false);
                }
                sr9Var3 = sr9Var4;
            } else {
                uu5Var2.b0();
                sr9Var3 = sr9Var2;
                i8 = i6;
            }
            f0dVarW = uu5Var2.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: xeh
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        z6e.F(list, z, sr9Var3, i8, gt5Var, et5Var, gt5Var2, (uu5) obj, nal.K(i2 | 1), i3);
                        return woi.a;
                    }
                };
            }
        }
        i4 |= 3072;
        i6 = i;
        if ((i2 & 24576) == 0) {
            if (uu5Var2.i(gt5Var)) {
                i12 = 16384;
            } else {
                i12 = 8192;
            }
            i4 |= i12;
        }
        if ((196608 & i2) == 0) {
            if (uu5Var2.i(et5Var)) {
                i11 = 131072;
            } else {
                i11 = 65536;
            }
            i4 |= i11;
        }
        if ((1572864 & i2) == 0) {
            if (uu5Var2.i(gt5Var2)) {
                i10 = 1048576;
            } else {
                i10 = 524288;
            }
            i4 |= i10;
        }
        if ((599187 & i4) != 599186) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (uu5Var2.Y(i4 & 1, z2)) {
            pr9Var = pr9.q;
            if (i13 != 0) {
                sr9Var4 = pr9Var;
            } else {
                sr9Var4 = sr9Var2;
            }
            if (i5 != 0) {
                i9 = 15;
            } else {
                i9 = i6;
            }
            boolean zIsEmpty4 = list.isEmpty();
            if (z) {
                uu5Var2.i0(143691589);
                sr9 sr9VarF19 = leg.F0(ttf.d(sr9Var4, 1.0f), 16.0f);
                bo2 bo2VarA6 = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
                int iHashCode11 = Long.hashCode(uu5Var2.U);
                scb scbVarM11 = uu5Var2.m();
                sr9 sr9VarF110 = v7h.f0(uu5Var2, sr9VarF19);
                u03.d.getClass();
                uu5Var2.m0();
                z3 = uu5Var2.T;
                za7Var = ci7.l0;
                if (z3) {
                    uu5Var2.l(za7Var);
                } else {
                    uu5Var2.w0();
                }
                e00 e00Var111 = akd.y;
                tl8.P(e00Var111, uu5Var2, bo2VarA6);
                e00 e00Var112 = akd.x;
                tl8.P(e00Var112, uu5Var2, scbVarM11);
                Integer numValueOf6 = Integer.valueOf(iHashCode11);
                e00 e00Var113 = akd.z;
                tl8.P(e00Var113, uu5Var2, numValueOf6);
                tl8.K(uu5Var2);
                e00 e00Var114 = akd.w;
                tl8.P(e00Var114, uu5Var2, sr9VarF110);
                sr9 sr9VarF111 = ttf.f(pr9Var, 1.0f);
                int i19 = i4;
                xhd xhdVarA6 = uhd.a(jn4.g, xe8.E, uu5Var2, 54);
                int iHashCode12 = Long.hashCode(uu5Var2.U);
                scb scbVarM12 = uu5Var2.m();
                sr9 sr9VarF112 = v7h.f0(uu5Var2, sr9VarF111);
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(za7Var);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(e00Var111, uu5Var2, xhdVarA6);
                tl8.P(e00Var112, uu5Var2, scbVarM12);
                tb2.x(iHashCode12, uu5Var2, e00Var113, uu5Var2);
                tl8.P(e00Var114, uu5Var2, sr9VarF112);
                String strD5 = ual.d0(R.string.cast_and_crew, uu5Var2);
                zk4 zk4Var6 = sl8.a;
                i8 = i9;
                r4h.b(strD5, null, ((pl8) uu5Var2.k(zk4Var6)).a.q, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var6)).b.h, uu5Var, 1572864, 0, 131002);
                uu5Var2 = uu5Var;
                if (et5Var != null) {
                    uu5Var2.i0(1477632988);
                    uu5Var2.r(false);
                } else {
                    uu5Var2.i0(1477632988);
                    uu5Var2.r(false);
                }
                uu5Var2.r(true);
                ayc.k(uu5Var2, ttf.h(r34, 16.0f));
                sr9 sr9VarJ6 = qt.J(pr9Var, new zz2((byte) 24));
                Boolean boolValueOf6 = Boolean.valueOf(z);
                objT = uu5Var2.T();
                if (objT == a13.a) {
                    objT = new j4h((byte) 20);
                    uu5Var2.t0(objT);
                }
                rn3.b(boolValueOf6, sr9VarJ6, (gt5) objT, null, "tmdbCastTransition", null, ul8.N(-1730689659, new ut0(list, i8, gt5Var, gt5Var2), uu5Var2), uu5Var2, ((i19 >> 3) & 14) | 1597824, 40);
                uu5Var2.r(true);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(143691589);
                sr9 sr9VarF113 = leg.F0(ttf.d(sr9Var4, 1.0f), 16.0f);
                bo2 bo2VarA7 = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
                int iHashCode13 = Long.hashCode(uu5Var2.U);
                scb scbVarM13 = uu5Var2.m();
                sr9 sr9VarF114 = v7h.f0(uu5Var2, sr9VarF113);
                u03.d.getClass();
                uu5Var2.m0();
                z3 = uu5Var2.T;
                za7Var = ci7.l0;
                if (z3) {
                    uu5Var2.l(za7Var);
                } else {
                    uu5Var2.w0();
                }
                e00 e00Var115 = akd.y;
                tl8.P(e00Var115, uu5Var2, bo2VarA7);
                e00 e00Var116 = akd.x;
                tl8.P(e00Var116, uu5Var2, scbVarM13);
                Integer numValueOf7 = Integer.valueOf(iHashCode13);
                e00 e00Var117 = akd.z;
                tl8.P(e00Var117, uu5Var2, numValueOf7);
                tl8.K(uu5Var2);
                e00 e00Var118 = akd.w;
                tl8.P(e00Var118, uu5Var2, sr9VarF114);
                sr9 sr9VarF115 = ttf.f(pr9Var, 1.0f);
                int i110 = i4;
                xhd xhdVarA7 = uhd.a(jn4.g, xe8.E, uu5Var2, 54);
                int iHashCode14 = Long.hashCode(uu5Var2.U);
                scb scbVarM14 = uu5Var2.m();
                sr9 sr9VarF116 = v7h.f0(uu5Var2, sr9VarF115);
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(za7Var);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(e00Var115, uu5Var2, xhdVarA7);
                tl8.P(e00Var116, uu5Var2, scbVarM14);
                tb2.x(iHashCode14, uu5Var2, e00Var117, uu5Var2);
                tl8.P(e00Var118, uu5Var2, sr9VarF116);
                String strD6 = ual.d0(R.string.cast_and_crew, uu5Var2);
                zk4 zk4Var7 = sl8.a;
                i8 = i9;
                r4h.b(strD6, null, ((pl8) uu5Var2.k(zk4Var7)).a.q, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var7)).b.h, uu5Var, 1572864, 0, 131002);
                uu5Var2 = uu5Var;
                if (et5Var != null) {
                    uu5Var2.i0(1477632988);
                    uu5Var2.r(false);
                } else {
                    uu5Var2.i0(1477632988);
                    uu5Var2.r(false);
                }
                uu5Var2.r(true);
                ayc.k(uu5Var2, ttf.h(r34, 16.0f));
                sr9 sr9VarJ7 = qt.J(pr9Var, new zz2((byte) 24));
                Boolean boolValueOf7 = Boolean.valueOf(z);
                objT = uu5Var2.T();
                if (objT == a13.a) {
                    objT = new j4h((byte) 20);
                    uu5Var2.t0(objT);
                }
                rn3.b(boolValueOf7, sr9VarJ7, (gt5) objT, null, "tmdbCastTransition", null, ul8.N(-1730689659, new ut0(list, i8, gt5Var, gt5Var2), uu5Var2), uu5Var2, ((i110 >> 3) & 14) | 1597824, 40);
                uu5Var2.r(true);
                uu5Var2.r(false);
            }
            sr9Var3 = sr9Var4;
        } else {
            uu5Var2.b0();
            sr9Var3 = sr9Var2;
            i8 = i6;
        }
        f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: xeh
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    z6e.F(list, z, sr9Var3, i8, gt5Var, et5Var, gt5Var2, (uu5) obj, nal.K(i2 | 1), i3);
                    return woi.a;
                }
            };
        }
    }

    public static final void G(String str, jxf jxfVar, uu5 uu5Var, int i) {
        uu5Var.k0(1967461048);
        int i2 = (uu5Var.g(str) ? 4 : 2) | i | (uu5Var.i(jxfVar) ? 32 : 16);
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            p(str, ul8.N(-224170918, new f7e(jxfVar, (byte) 3), uu5Var), uu5Var, (i2 & 14) | 48);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new nge(str, jxfVar, i, (byte) 12);
        }
    }

    public static final void H(final mx6 mx6Var, final int i, final t8g t8gVar, uu5 uu5Var, int i2) {
        uu5Var.k0(-671967251);
        int i3 = i2 | (uu5Var.g(mx6Var) ? 4 : 2) | (uu5Var.e(i) ? 32 : 16) | (uu5Var.g(t8gVar) ? 256 : 128);
        if (uu5Var.Y(i3 & 1, (i3 & 147) != 146)) {
            final String strD0 = ual.d0(R.string.stats_through_the_week, uu5Var);
            int i4 = i3 & 14;
            boolean z = i4 == 4;
            Object objT = uu5Var.T();
            Object obj = a13.a;
            Object obj2 = objT;
            if (z || objT == obj) {
                u47 u47VarE = bn1.E(mx6Var);
                ArrayList arrayList = new ArrayList(rl2.t0(u47VarE, 10));
                Iterator it = u47VarE.iterator();
                while (true) {
                    t47 t47Var = (t47) it;
                    if (!t47Var.u) {
                        break;
                    } else {
                        arrayList.add(x7g.c(t47Var.nextInt() + 1, TextStyle.FULL));
                    }
                }
                uu5Var.t0(arrayList);
                obj2 = arrayList;
            }
            final List list = (List) obj2;
            Object objT2 = uu5Var.T();
            Object obj3 = objT2;
            if (objT2 == obj) {
                ArrayList arrayList2 = new ArrayList(7);
                int i5 = 0;
                while (i5 < 7) {
                    i5++;
                    arrayList2.add(x7g.a(x7g.c(i5, TextStyle.SHORT)));
                }
                uu5Var.t0(arrayList2);
                obj3 = arrayList2;
            }
            final List list2 = (List) obj3;
            uu5Var.i0(-1515422685);
            final ArrayList arrayList3 = new ArrayList(rl2.t0(mx6Var, 10));
            Iterator<E> it2 = mx6Var.iterator();
            while (it2.hasNext()) {
                arrayList3.add(h9g.r(((Number) it2.next()).intValue(), uu5Var));
            }
            uu5Var.r(false);
            final String strD1 = ual.d0(R.string.stats_list_separator, uu5Var);
            boolean z2 = i4 == 4;
            Object objT3 = uu5Var.T();
            if (z2 || objT3 == obj) {
                objT3 = tl8.B(null);
                uu5Var.t0(objT3);
            }
            final e4a e4aVar = (e4a) objT3;
            o(ul8.N(1155668512, new vt5() { // from class: x8g
                @Override // defpackage.vt5
                public final Object g(Object obj4, Object obj5, Object obj6) {
                    uu5 uu5Var2 = (uu5) obj5;
                    int iIntValue = ((Integer) obj6).intValue();
                    ((do2) obj4).getClass();
                    if (uu5Var2.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                        z6e.b(0, uu5Var2, ual.d0(R.string.stats_day_of_week, uu5Var2));
                        t8g t8gVar2 = t8gVar;
                        long j = t8gVar2.e;
                        List list3 = list;
                        int i6 = i;
                        String strE0 = ual.e0(R.string.stats_busiest, new Object[]{list3.get(i6)}, uu5Var2);
                        u47 u47VarE2 = bn1.E(list3);
                        boolean zI = uu5Var2.i(list3);
                        ArrayList arrayList4 = arrayList3;
                        boolean zI2 = zI | uu5Var2.i(arrayList4);
                        Object objT4 = uu5Var2.T();
                        jy1 jy1Var = a13.a;
                        if (zI2 || objT4 == jy1Var) {
                            objT4 = new hyd(list3, arrayList4, (byte) 20);
                            uu5Var2.t0(objT4);
                        }
                        String str = strD1;
                        String str2 = strD0 + str + strE0 + str + ql2.R0(u47VarE2, str, null, null, (gt5) objT4, 30);
                        long j2 = t8gVar2.j;
                        e4a e4aVar2 = e4aVar;
                        Integer num = (Integer) e4aVar2.getValue();
                        boolean zG = uu5Var2.g(e4aVar2);
                        Object objT5 = uu5Var2.T();
                        if (zG || objT5 == jy1Var) {
                            objT5 = new axe(e4aVar2, (byte) 11);
                            uu5Var2.t0(objT5);
                        }
                        h8e.b(mx6Var, list2, j, t8gVar2, str2, null, num, (gt5) objT5, 0.0f, Integer.valueOf(i6), j2, uu5Var2, 0);
                    } else {
                        uu5Var2.b0();
                    }
                    return woi.a;
                }
            }, uu5Var), uu5Var, 6);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new d40((Object) mx6Var, i, (Object) t8gVar, i2, (byte) 24);
        }
    }

    public static final Set I(List list) {
        Long l;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            krf krfVar = ((ugf) it.next()).b;
            String strValueOf = (krfVar == null || (l = krfVar.a) == null) ? null : String.valueOf(l.longValue());
            if (strValueOf != null) {
                arrayList.add(strValueOf);
            }
        }
        return ql2.D1(arrayList);
    }

    public static final void J(EditorInfo editorInfo) {
        if (io4.d()) {
            io4.a().j(editorInfo);
        }
    }

    public static final y6e K(xfl xflVar, bgd bgdVar) {
        hh3 hh3VarG = xflVar.g();
        lj1 lj1Var = (lj1) xflVar.d;
        boolean z = hh3VarG == hh3.q;
        return new y6e(L(lj1Var, z, true, bgdVar), L(lj1Var, z, false, bgdVar), z);
    }

    public static final x6e L(lj1 lj1Var, boolean z, boolean z2, bgd bgdVar) {
        long jC;
        int i = z2 ? lj1Var.b : lj1Var.c;
        switch (bgdVar.q) {
            case 1:
                String str = ((u4h) lj1Var.e).a.a.t;
                jC = ual.c(h7e.O(str, i), h7e.N(str, i));
                break;
            default:
                jC = ((u4h) lj1Var.e).m(i);
                break;
        }
        boolean z3 = z2 ^ z;
        int i2 = h5h.c;
        return lj1Var.a((int) (z3 ? jC >> 32 : jC & 4294967295L));
    }

    public static final long M(int i, int i2, egi egiVar) {
        lz6 lz6Var;
        if (i == -1) {
            return (((long) i2) << 32) | 4294967295L;
        }
        boolean z = i > i2;
        long jG = egiVar.g(i);
        long jI = egiVar.i(jG);
        if (h5h.d(jG) && h5h.d(jI)) {
            lz6Var = lz6.q;
        } else if (h5h.d(jG) || h5h.d(jI)) {
            lz6Var = (!h5h.d(jG) || h5h.d(jI)) ? lz6.v : lz6.t;
        } else {
            lz6Var = lz6.u;
        }
        int iOrdinal = lz6Var.ordinal();
        g9j g9jVar = g9j.t;
        g9j g9jVar2 = g9j.q;
        if (iOrdinal == 0) {
            if (z) {
                g9jVar = g9jVar2;
            }
            return jz1.t(i, g9jVar);
        }
        if (iOrdinal == 1) {
            if (z) {
                return i == ((int) (jI >> 32)) ? jz1.t(i, g9jVar2) : jz1.t((int) (jI & 4294967295L), g9jVar);
            }
            return i == ((int) (4294967295L & jI)) ? jz1.t(i, g9jVar) : jz1.t((int) (jI >> 32), g9jVar2);
        }
        if (iOrdinal == 2) {
            return z ? jz1.t((int) (jI & 4294967295L), g9jVar2) : jz1.t((int) (jI >> 32), g9jVar);
        }
        if (iOrdinal == 3) {
            return (((long) i) << 32) | 4294967295L;
        }
        qp3.c();
        return 0L;
    }

    public static final x6e N(x6e x6eVar, lj1 lj1Var, int i) {
        xad xadVarA = ((u4h) lj1Var.e).a(i);
        x6eVar.getClass();
        return new x6e(i, xadVarA);
    }

    public static final boolean O(String str, String str2) {
        str.getClass();
        if (str.equals(str2)) {
            return true;
        }
        if (str.length() != 0) {
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            while (i < str.length()) {
                char cCharAt = str.charAt(i);
                int i4 = i3 + 1;
                if (i3 != 0 || cCharAt == '(') {
                    if (cCharAt == '(') {
                        i2++;
                    } else if (cCharAt != ')' || (i2 = i2 - 1) != 0 || i3 == str.length() - 1) {
                    }
                    i++;
                    i3 = i4;
                }
            }
            if (i2 == 0) {
                return e77.i(xcg.y1(str.substring(1, str.length() - 1)).toString(), str2);
            }
        }
        return false;
    }

    public static final y6e P(y6e y6eVar, xfl xflVar) {
        lj1 lj1Var = (lj1) xflVar.d;
        if (y6eVar != null) {
            x6e x6eVar = y6eVar.a;
            x6eVar.getClass();
            x6e x6eVar2 = y6eVar.b;
            x6eVar2.getClass();
            if (x6eVar.b != x6eVar2.b) {
                return y6eVar;
            }
        }
        y6e y6eVar2 = (y6e) xflVar.c;
        String str = ((u4h) lj1Var.e).a.a.t;
        if (y6eVar2 == null || str.length() == 0) {
            return y6eVar;
        }
        boolean z = xflVar.b;
        String str2 = ((u4h) lj1Var.e).a.a.t;
        int i = lj1Var.b;
        int length = str2.length();
        if (i == 0) {
            int iC0 = c6e.c0(0, str2);
            return z ? y6e.a(y6eVar, N(y6eVar.a, lj1Var, iC0), null, true, 2) : y6e.a(y6eVar, null, N(y6eVar.b, lj1Var, iC0), false, 1);
        }
        if (i == length) {
            int iD0 = c6e.d0(length, str2);
            return z ? y6e.a(y6eVar, N(y6eVar.a, lj1Var, iD0), null, false, 2) : y6e.a(y6eVar, null, N(y6eVar.b, lj1Var, iD0), true, 1);
        }
        boolean z2 = y6eVar2.c;
        int iD1 = z ^ z2 ? c6e.d0(i, str2) : c6e.c0(i, str2);
        return z ? y6e.a(y6eVar, N(y6eVar.a, lj1Var, iD1), null, z2, 2) : y6e.a(y6eVar, null, N(y6eVar.b, lj1Var, iD1), z2, 1);
    }

    public static final ox1 Q(WorkDatabase workDatabase, pck pckVar, String str) {
        workDatabase.getClass();
        pckVar.getClass();
        str.getClass();
        b5f b5fVar = new b5f(str, (byte) 15);
        l9e l9eVar = pckVar.a;
        l9eVar.getClass();
        return nal.r(new ne5(l9eVar, "loadStatusFuture", new ghe((Object) b5fVar, (Object) workDatabase, (byte) 20), (byte) 1));
    }

    public static final ox1 R(WorkDatabase workDatabase, pck pckVar, String str) {
        workDatabase.getClass();
        pckVar.getClass();
        str.getClass();
        b5f b5fVar = new b5f(str, (byte) 14);
        l9e l9eVar = pckVar.a;
        l9eVar.getClass();
        return nal.r(new ne5(l9eVar, "loadStatusFuture", new ghe((Object) b5fVar, (Object) workDatabase, (byte) 20), (byte) 1));
    }

    public static final String S(Collection collection) {
        collection.getClass();
        return !collection.isEmpty() ? ycg.l0(ql2.R0(collection, ",\n", "\n", "\n", null, 56), "    ").concat("},") : " }";
    }

    public static final void T(nk7 nk7Var, String str, cz2 cz2Var) {
        nk7.s0(nk7Var, str, new rne((byte) 13), new cz2(-1259134524, true, new i20(cz2Var, (byte) 11)), 4);
    }

    public static final String U(int i, uu5 uu5Var, String str) {
        Integer numValueOf = Integer.valueOf(i);
        Map map = y7g.a;
        str.getClass();
        String strD0 = null;
        if (!pih.a.containsKey(Integer.valueOf(i))) {
            numValueOf = null;
        }
        if (numValueOf == null) {
            LinkedHashMap linkedHashMap = pih.b;
            String lowerCase = xcg.y1(str).toString().toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            numValueOf = (Integer) linkedHashMap.get(lowerCase);
        }
        Integer num = numValueOf != null ? (Integer) y7g.a.get(Integer.valueOf(numValueOf.intValue())) : null;
        if (num == null) {
            uu5Var.i0(-956803902);
        } else {
            uu5Var.i0(-956803901);
            strD0 = ual.d0(num.intValue(), uu5Var);
        }
        uu5Var.r(false);
        if (strD0 != null) {
            str = strD0;
        }
        return x7g.a(str);
    }

    public static final jw6 V() {
        jw6 jw6Var = c;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Filled.Share", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVarI = tb2.i(18.0f, 16.08f);
        q6bVarI.e(-0.76f, 0.0f, -1.44f, 0.3f, -1.96f, 0.77f);
        q6bVarI.h(8.91f, 12.7f);
        q6bVarI.e(0.05f, -0.23f, 0.09f, -0.46f, 0.09f, -0.7f);
        q6bVarI.m(-0.04f, -0.47f, -0.09f, -0.7f);
        q6bVarI.i(7.05f, -4.11f);
        q6bVarI.e(0.54f, 0.5f, 1.25f, 0.81f, 2.04f, 0.81f);
        q6bVarI.e(1.66f, 0.0f, 3.0f, -1.34f, 3.0f, -3.0f);
        q6bVarI.m(-1.34f, -3.0f, -3.0f, -3.0f);
        q6bVarI.m(-3.0f, 1.34f, -3.0f, 3.0f);
        q6bVarI.e(0.0f, 0.24f, 0.04f, 0.47f, 0.09f, 0.7f);
        q6bVarI.h(8.04f, 9.81f);
        q6bVarI.d(7.5f, 9.31f, 6.79f, 9.0f, 6.0f, 9.0f);
        q6bVarI.e(-1.66f, 0.0f, -3.0f, 1.34f, -3.0f, 3.0f);
        q6bVarI.m(1.34f, 3.0f, 3.0f, 3.0f);
        q6bVarI.e(0.79f, 0.0f, 1.5f, -0.31f, 2.04f, -0.81f);
        q6bVarI.i(7.12f, 4.16f);
        q6bVarI.e(-0.05f, 0.21f, -0.08f, 0.43f, -0.08f, 0.65f);
        q6bVarI.e(0.0f, 1.61f, 1.31f, 2.92f, 2.92f, 2.92f);
        q6bVarI.e(1.61f, 0.0f, 2.92f, -1.31f, 2.92f, -2.92f);
        q6bVarI.m(-1.31f, -2.92f, -2.92f, -2.92f);
        q6bVarI.c();
        iw6.a(iw6Var, q6bVarI.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        c = jw6VarB;
        return jw6VarB;
    }

    public static final jw6 W() {
        jw6 jw6Var = f;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Rounded.Star", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVarJ = b3.j(12.0f, 17.27f, 4.15f, 2.51f);
        q6bVarJ.e(0.76f, 0.46f, 1.69f, -0.22f, 1.49f, -1.08f);
        q6bVarJ.i(-1.1f, -4.72f);
        q6bVarJ.i(3.67f, -3.18f);
        q6bVarJ.e(0.67f, -0.58f, 0.31f, -1.68f, -0.57f, -1.75f);
        q6bVarJ.i(-4.83f, -0.41f);
        q6bVarJ.i(-1.89f, -4.46f);
        q6bVarJ.e(-0.34f, -0.81f, -1.5f, -0.81f, -1.84f, 0.0f);
        q6bVarJ.h(9.19f, 8.63f);
        q6bVarJ.h(4.36f, 9.04f);
        q6bVarJ.e(-0.88f, 0.07f, -1.24f, 1.17f, -0.57f, 1.75f);
        q6bVarJ.i(3.67f, 3.18f);
        q6bVarJ.i(-1.1f, 4.72f);
        q6bVarJ.e(-0.2f, 0.86f, 0.73f, 1.54f, 1.49f, 1.08f);
        q6bVarJ.h(12.0f, 17.27f);
        q6bVarJ.c();
        iw6.a(iw6Var, q6bVarJ.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        f = jw6VarB;
        return jw6VarB;
    }

    public static final jw6 X() {
        jw6 jw6Var = g;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Filled.SwapVert", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVar = new q6b();
        q6bVar.j(16.0f, 17.01f);
        q6bVar.n(10.0f);
        q6bVar.g(-2.0f);
        q6bVar.o(7.01f);
        q6bVar.g(-3.0f);
        q6bVar.h(15.0f, 21.0f);
        q6bVar.i(4.0f, -3.99f);
        q6bVar.g(-3.0f);
        q6bVar.c();
        q6bVar.j(9.0f, 3.0f);
        q6bVar.h(5.0f, 6.99f);
        q6bVar.g(3.0f);
        q6bVar.n(14.0f);
        q6bVar.g(2.0f);
        q6bVar.n(6.99f);
        q6bVar.g(3.0f);
        q6bVar.h(9.0f, 3.0f);
        q6bVar.c();
        iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        g = jw6VarB;
        return jw6VarB;
    }

    public static boolean Y(Comparator comparator, Collection collection) {
        Object objComparator;
        comparator.getClass();
        collection.getClass();
        if (collection instanceof SortedSet) {
            objComparator = ((SortedSet) collection).comparator();
            if (objComparator == null) {
                objComparator = l5a.q;
            }
        } else {
            if (!(collection instanceof vx6)) {
                return false;
            }
            objComparator = ((vx6) collection).v;
        }
        return comparator.equals(objComparator);
    }

    public static final boolean Z(ece eceVar, qfe qfeVar) {
        eceVar.getClass();
        qfeVar.getClass();
        gt5 gt5Var = eceVar.f;
        if (gt5Var != null) {
            return ((Boolean) gt5Var.j(qfeVar)).booleanValue();
        }
        return true;
    }

    public static final void a(et5 et5Var, float f2, sr9 sr9Var, uu5 uu5Var, int i) {
        sr9 sr9Var2;
        uu5Var.k0(-2084526133);
        int i2 = i | (uu5Var.i(et5Var) ? 4 : 2) | 384;
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarH = ttf.h(ttf.f(pr9Var, 1.0f), f2);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = new rne((byte) 16);
                uu5Var.t0(objT);
            }
            sr9 sr9VarA = a8e.a(sr9VarH, (gt5) objT);
            long jC = wl2.c(0.1f, ((pl8) uu5Var.k(sl8.a)).a.q);
            Object objT2 = uu5Var.T();
            if (objT2 == jy1Var) {
                objT2 = new rne((byte) 17);
                uu5Var.t0(objT2);
            }
            r4c.c(et5Var, sr9VarA, 0L, jC, 1, 0.0f, (gt5) objT2, uu5Var, (i2 & 14) | 1572864, 36);
            sr9Var2 = pr9Var;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new hm((Object) et5Var, f2, (Object) sr9Var2, i, (byte) 5);
        }
    }

    public static final boolean a0(z2h z2hVar, boolean z) {
        dh7 dh7VarD;
        eq7 eq7Var = z2hVar.d;
        if (eq7Var == null || (dh7VarD = eq7Var.d()) == null) {
            return false;
        }
        return q6e.w(z2hVar.j(z), q6e.W(dh7VarD));
    }

    public static final void b(int i, uu5 uu5Var, String str) {
        uu5Var.k0(32349324);
        int i2 = (uu5Var.g(str) ? 4 : 2) | i;
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            zk4 zk4Var = sl8.a;
            r4h.b(str, leg.J0(pr9.q, 0.0f, 0.0f, 0.0f, 8.0f, 7), ((pl8) uu5Var.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.n, uu5Var, i2 & 14, 0, 131064);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new bda(str, i, (byte) 23);
        }
    }

    public static final String b0(Collection collection) {
        return ycg.l0(ql2.R0(collection, ",", null, null, null, 62), "    ").concat(ycg.l0(" }", "    "));
    }

    /* JADX WARN: Code duplicated, block: B:116:0x0412 A[LOOP:3: B:114:0x040b->B:116:0x0412, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:120:0x0446  */
    /* JADX WARN: Code duplicated, block: B:124:0x045b  */
    /* JADX WARN: Code duplicated, block: B:127:0x046e  */
    /* JADX WARN: Code duplicated, block: B:129:0x0478  */
    /* JADX WARN: Code duplicated, block: B:130:0x047b  */
    /* JADX WARN: Code duplicated, block: B:136:0x04ad  */
    /* JADX WARN: Code duplicated, block: B:154:0x0436 A[EDGE_INSN: B:154:0x0436->B:117:0x0436 BREAK  A[LOOP:3: B:114:0x040b->B:116:0x0412], SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:116:0x0412, please report this as an issue */
    public static final void c(mx6 mx6Var, t8g t8gVar, k9g k9gVar, et5 et5Var, uu5 uu5Var, int i) {
        uu5 uu5Var2;
        Object obj;
        Collection collection;
        pr9 pr9Var;
        jy1 jy1Var;
        byte b2;
        ArrayList arrayList;
        Iterator it;
        t47 t47Var;
        boolean zG;
        Object objT;
        boolean zG2;
        Object objT2;
        ArrayList arrayList2;
        Iterator<E> it2;
        int i2;
        String strB;
        boolean zG3;
        Object objT3;
        uu5 uu5Var3 = uu5Var;
        uu5Var3.k0(-1669217202);
        int i3 = i | (uu5Var3.g(mx6Var) ? 4 : 2) | (uu5Var3.g(t8gVar) ? 32 : 16) | (uu5Var3.g(k9gVar) ? 256 : 128) | (uu5Var3.i(et5Var) ? 2048 : 1024);
        byte b3 = 0;
        if (uu5Var3.Y(i3 & 1, (i3 & 1171) != 1170)) {
            boolean z = (i3 & 14) == 4;
            Object objT4 = uu5Var3.T();
            jy1 jy1Var2 = a13.a;
            if (z || objT4 == jy1Var2) {
                mx6Var.getClass();
                ArrayList arrayList3 = new ArrayList();
                Iterator<E> it3 = mx6Var.iterator();
                while (it3.hasNext()) {
                    cv3 cv3Var = (cv3) it3.next();
                    Integer numG0 = edg.G0(10, xcg.h1(cv3Var.a, "s"));
                    k3b k3bVar = numG0 != null ? new k3b(Integer.valueOf(numG0.intValue()), cv3Var) : null;
                    if (k3bVar != null) {
                        arrayList3.add(k3bVar);
                    }
                }
                obj = null;
                Map mapB0 = jk8.b0(arrayList3);
                if (mapB0.isEmpty()) {
                    collection = mp4.q;
                } else {
                    s47 s47VarY = zsk.Y(new u47(((Number) ql2.b1(mapB0.keySet())).intValue(), ((Number) ql2.X0(mapB0.keySet())).intValue(), 1), 10);
                    ArrayList arrayList4 = new ArrayList(rl2.t0(s47VarY, 10));
                    Iterator it4 = s47VarY.iterator();
                    while (true) {
                        t47 t47Var2 = (t47) it4;
                        if (!t47Var2.u) {
                            break;
                        }
                        int iNextInt = t47Var2.nextInt();
                        cv3 cv3Var2 = (cv3) mapB0.get(Integer.valueOf(iNextInt));
                        if (cv3Var2 == null) {
                            cv3Var2 = new cv3(bjb.j(iNextInt, "s"), 0);
                        }
                        arrayList4.add(cv3Var2);
                    }
                    collection = arrayList4;
                }
                ArrayList arrayList5 = new ArrayList();
                for (Object obj2 : mx6Var) {
                    if (edg.G0(10, xcg.h1(((cv3) obj2).a, "s")) == null) {
                        arrayList5.add(obj2);
                    }
                }
                objT4 = ayc.h0(ql2.f1(collection, arrayList5));
                uu5Var3.t0(objT4);
            } else {
                obj = null;
            }
            mx6<cv3> mx6Var2 = (mx6) objT4;
            mx6Var2.getClass();
            u47 u47VarE = bn1.E(mx6Var2);
            ArrayList arrayList6 = new ArrayList();
            Iterator it5 = u47VarE.iterator();
            while (true) {
                t47 t47Var3 = (t47) it5;
                if (!t47Var3.u) {
                    break;
                }
                Object next = t47Var3.next();
                if (((cv3) mx6Var2.get(((Number) next).intValue())).b > 0) {
                    arrayList6.add(next);
                }
            }
            Integer num = (Integer) ql2.c1(arrayList6, new u45(new m7b(mx6Var2, b3), mx6Var2, (byte) 2));
            uu5Var3.i0(-2094920501);
            ArrayList arrayList7 = new ArrayList(rl2.t0(mx6Var2, 10));
            Iterator<E> it6 = mx6Var2.iterator();
            while (it6.hasNext()) {
                arrayList7.add(h9g.t(((cv3) it6.next()).b, uu5Var3));
            }
            uu5Var3.r(false);
            Resources resources = (Resources) uu5Var3.k(st.c);
            boolean zG4 = uu5Var3.g(mx6Var2) | uu5Var3.g(resources);
            Object objT5 = uu5Var3.T();
            Object obj3 = objT5;
            if (zG4 || objT5 == jy1Var2) {
                ArrayList arrayList8 = new ArrayList(rl2.t0(mx6Var2, 10));
                for (cv3 cv3Var3 : mx6Var2) {
                    cv3Var3.getClass();
                    String string = cv3Var3.a;
                    Integer numG1 = edg.G0(10, xcg.h1(string, "s"));
                    if (numG1 != null) {
                        string = resources.getString(R.string.stats_decade_tick, numG1);
                        string.getClass();
                    }
                    arrayList8.add(string);
                }
                uu5Var3.t0(arrayList8);
                obj3 = arrayList8;
            }
            List list = (List) obj3;
            boolean zG5 = uu5Var3.g(mx6Var2);
            Object objT6 = uu5Var3.T();
            if (zG5 || objT6 == jy1Var2) {
                objT6 = tl8.B(obj);
                uu5Var3.t0(objT6);
            }
            e4a e4aVar = (e4a) objT6;
            String strD0 = ual.d0(R.string.stats_through_the_decades, uu5Var3);
            String strD1 = ual.d0(R.string.stats_list_separator, uu5Var3);
            u47 u47VarE2 = bn1.E(mx6Var2);
            ArrayList arrayList9 = new ArrayList();
            Iterator it7 = u47VarE2.iterator();
            while (true) {
                t47 t47Var4 = (t47) it7;
                if (!t47Var4.u) {
                    break;
                }
                Object next2 = t47Var4.next();
                if (((cv3) mx6Var2.get(((Number) next2).intValue())).b > 0) {
                    arrayList9.add(next2);
                }
            }
            List listN1 = ql2.n1(arrayList9, new m7b(mx6Var2, (byte) 2));
            String strD = bjb.D(strD0, strD1);
            boolean zI = uu5Var3.i(list) | uu5Var3.g(strD1) | uu5Var3.i(arrayList7);
            Object objT7 = uu5Var3.T();
            if (zI || objT7 == jy1Var2) {
                objT7 = new qxb((Object) list, (Object) strD1, (Object) arrayList7, (byte) 23);
                uu5Var3.t0(objT7);
            }
            String strR0 = ql2.R0(listN1, "; ", strD, null, (gt5) objT7, 28);
            pr9 pr9Var2 = pr9.q;
            sr9 sr9VarH0 = leg.H0(pr9Var2, 16.0f, 0.0f, 2);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var3, 0);
            int iHashCode = Long.hashCode(uu5Var3.U);
            scb scbVarM = uu5Var3.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var3, sr9VarH0);
            u03.d.getClass();
            uu5Var3.m0();
            if (uu5Var3.T) {
                uu5Var3.l(ci7.l0);
            } else {
                uu5Var3.w0();
            }
            tl8.P(akd.y, uu5Var3, bo2VarA);
            tl8.P(akd.x, uu5Var3, scbVarM);
            tl8.P(akd.z, uu5Var3, Integer.valueOf(iHashCode));
            tl8.K(uu5Var3);
            tl8.P(akd.w, uu5Var3, sr9VarF0);
            r4h.b(strD0, null, ((pl8) uu5Var3.k(sl8.a)).a.q, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, k9gVar.f, uu5Var, 0, 0, 131066);
            uu5 uu5Var4 = uu5Var;
            Integer num2 = (Integer) e4aVar.getValue();
            if (num2 == null) {
                uu5Var4.i0(-1920744562);
                uu5Var4.r(false);
                pr9Var = pr9Var2;
            } else {
                uu5Var4.i0(-1920744561);
                int iIntValue = num2.intValue();
                pr9Var = pr9Var2;
                h9g.b((String) list.get(iIntValue), k9gVar, leg.J0(pr9Var, 0.0f, 8.0f, 0.0f, 0.0f, 13), (String) arrayList7.get(iIntValue), uu5Var4, (i3 >> 3) & 112, 0);
                uu5Var4.r(false);
            }
            boolean zG6 = uu5Var4.g(r30);
            Object objT8 = uu5Var4.T();
            if (zG6) {
                jy1Var = jy1Var2;
            } else {
                jy1Var = jy1Var2;
                b2 = objT8 != jy1Var ? (byte) 10 : (byte) 10;
                mx6 mx6Var3 = (mx6) objT8;
                sr9 sr9VarJ0 = leg.J0(pr9Var, 0.0f, 8.0f, 0.0f, 0.0f, 13);
                u47 u47VarE3 = bn1.E(r30);
                arrayList = new ArrayList(rl2.t0(u47VarE3, b2));
                it = u47VarE3.iterator();
                while (true) {
                    t47Var = (t47) it;
                    if (t47Var.u) {
                        break;
                    }
                    int iNextInt2 = t47Var.nextInt();
                    arrayList.add(list.get(iNextInt2) + strD1 + arrayList7.get(iNextInt2));
                }
                mx6 mx6VarH0 = ayc.h0(arrayList);
                zG = uu5Var4.g(r1);
                objT = uu5Var4.T();
                if (zG || objT == jy1Var) {
                    objT = ayc.h0(r1);
                    uu5Var4.t0(objT);
                }
                mx6 mx6Var4 = (mx6) objT;
                zG2 = uu5Var4.g(r30);
                objT2 = uu5Var4.T();
                if (zG2 || objT2 == jy1Var) {
                    arrayList2 = new ArrayList(rl2.t0(r30, b2));
                    it2 = mx6Var2.iterator();
                    while (it2.hasNext()) {
                        i2 = ((cv3) it2.next()).b;
                        if (i2 == 0) {
                            strB = "";
                        } else {
                            z1d z1dVar = x7g.a;
                            strB = x7g.b(i2, v7g.z, new k0g((byte) 17));
                        }
                        arrayList2.add(strB);
                    }
                    objT2 = ayc.h0(arrayList2);
                    uu5Var4.t0(objT2);
                }
                mx6 mx6Var5 = (mx6) objT2;
                Integer num3 = (Integer) e4aVar.getValue();
                zG3 = uu5Var4.g(e4aVar);
                objT3 = uu5Var4.T();
                if (zG3 || objT3 == jy1Var) {
                    objT3 = new axe(e4aVar, b2);
                    uu5Var4.t0(objT3);
                }
                yy1.g(mx6Var3, strR0, t8gVar, et5Var, sr9VarJ0, null, mx6VarH0, mx6Var4, mx6Var5, num, num3, (gt5) objT3, 36.0f, 0.0f, uu5Var4, ((r32 << 3) & 896) | (i3 & 7168), 3072, 20512);
                uu5Var4.r(true);
                uu5Var2 = uu5Var4;
            }
            ArrayList arrayList10 = new ArrayList(rl2.t0(r30, 10));
            Iterator it8 = r30.iterator();
            while (it8.hasNext()) {
                arrayList10.add(Float.valueOf(((cv3) it8.next()).b));
            }
            objT8 = ayc.h0(arrayList10);
            uu5Var4.t0(objT8);
            mx6 mx6Var6 = (mx6) objT8;
            sr9 sr9VarJ1 = leg.J0(pr9Var, 0.0f, 8.0f, 0.0f, 0.0f, 13);
            u47 u47VarE4 = bn1.E(r30);
            arrayList = new ArrayList(rl2.t0(u47VarE4, b2));
            it = u47VarE4.iterator();
            while (true) {
                t47Var = (t47) it;
                if (t47Var.u) {
                    break;
                    break;
                }
                int iNextInt3 = t47Var.nextInt();
                arrayList.add(list.get(iNextInt3) + strD1 + arrayList7.get(iNextInt3));
            }
            mx6 mx6VarH1 = ayc.h0(arrayList);
            zG = uu5Var4.g(r1);
            objT = uu5Var4.T();
            if (zG) {
                objT = ayc.h0(r1);
                uu5Var4.t0(objT);
            } else {
                objT = ayc.h0(r1);
                uu5Var4.t0(objT);
            }
            mx6 mx6Var7 = (mx6) objT;
            zG2 = uu5Var4.g(r30);
            objT2 = uu5Var4.T();
            if (zG2) {
                arrayList2 = new ArrayList(rl2.t0(r30, b2));
                it2 = mx6Var2.iterator();
                while (it2.hasNext()) {
                    i2 = ((cv3) it2.next()).b;
                    if (i2 == 0) {
                        strB = "";
                    } else {
                        z1d z1dVar2 = x7g.a;
                        strB = x7g.b(i2, v7g.z, new k0g((byte) 17));
                    }
                    arrayList2.add(strB);
                }
                objT2 = ayc.h0(arrayList2);
                uu5Var4.t0(objT2);
            } else {
                arrayList2 = new ArrayList(rl2.t0(r30, b2));
                it2 = mx6Var2.iterator();
                while (it2.hasNext()) {
                    i2 = ((cv3) it2.next()).b;
                    if (i2 == 0) {
                        strB = "";
                    } else {
                        z1d z1dVar3 = x7g.a;
                        strB = x7g.b(i2, v7g.z, new k0g((byte) 17));
                    }
                    arrayList2.add(strB);
                }
                objT2 = ayc.h0(arrayList2);
                uu5Var4.t0(objT2);
            }
            mx6 mx6Var8 = (mx6) objT2;
            Integer num4 = (Integer) e4aVar.getValue();
            zG3 = uu5Var4.g(e4aVar);
            objT3 = uu5Var4.T();
            if (zG3) {
                objT3 = new axe(e4aVar, b2);
                uu5Var4.t0(objT3);
            } else {
                objT3 = new axe(e4aVar, b2);
                uu5Var4.t0(objT3);
            }
            yy1.g(mx6Var6, strR0, t8gVar, et5Var, sr9VarJ1, null, mx6VarH1, mx6Var7, mx6Var8, num, num4, (gt5) objT3, 36.0f, 0.0f, uu5Var4, ((r32 << 3) & 896) | (i3 & 7168), 3072, 20512);
            uu5Var4.r(true);
            uu5Var2 = uu5Var4;
        } else {
            uu5Var3.b0();
            uu5Var2 = uu5Var3;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ied((byte) 16, i, (Object) mx6Var, (Object) t8gVar, (Object) k9gVar, (Object) et5Var);
        }
    }

    public static final String c0(Collection collection) {
        return ycg.l0(ql2.R0(collection, ",", null, null, null, 62), "    ").concat(ycg.l0("},", "    "));
    }

    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v35 */
    public static final void d(nx4 nx4Var, b3c b3cVar, et5 et5Var, et5 et5Var2, sr9 sr9Var, uu5 uu5Var, int i) {
        int i2;
        boolean z;
        boolean z2;
        sr9 sr9VarW;
        ?? r7;
        String str;
        String strL;
        long jC;
        uu5 uu5Var2 = uu5Var;
        dl6 dl6Var = qt.e;
        int i3 = nx4Var.a;
        uu5Var2.k0(-1678379610);
        int i4 = i | (uu5Var2.i(nx4Var) ? 4 : 2) | (uu5Var2.e(b3cVar.ordinal()) ? 32 : 16) | (uu5Var2.i(et5Var) ? 256 : 128) | (uu5Var2.i(et5Var2) ? 2048 : 1024) | (uu5Var2.g(sr9Var) ? 16384 : 8192);
        if (uu5Var2.Y(i4 & 1, (i4 & 9363) != 9362)) {
            zk4 zk4Var = sl8.a;
            cn2 cn2Var = ((pl8) uu5Var2.k(zk4Var)).a;
            zk4 zk4Var2 = p6h.g;
            long j = ((hc2) uu5Var2.k(zk4Var2)).i;
            z3g z3gVar = new z3g(12.0f, 12.0f, 12.0f, 12.0f);
            String strE0 = ual.e0(R.string.episode_fallback_title, new Object[]{Integer.valueOf(i3)}, uu5Var2);
            int iOrdinal = b3cVar.ordinal();
            if (iOrdinal == 0) {
                i2 = R.string.show_progress_state_watched;
            } else if (iOrdinal == 1) {
                i2 = R.string.show_progress_state_next;
            } else if (iOrdinal == 2) {
                i2 = R.string.show_progress_state_not_watched;
            } else {
                if (iOrdinal != 3) {
                    qp3.c();
                    return;
                }
                i2 = R.string.show_progress_state_unaired;
            }
            String strD0 = ual.d0(i2, uu5Var2);
            String str2 = nx4Var.b;
            b3c b3cVar2 = b3c.q;
            et5 et5Var3 = null;
            if (str2 == null) {
                uu5Var2.i0(1403124611);
                uu5Var2.r(false);
                str2 = null;
            } else {
                uu5Var2.i0(1403124612);
                if (xcg.X0(str2) || str2.equals(strE0)) {
                    z = false;
                    uu5Var2.i0(-293826029);
                    uu5Var2.r(false);
                    z2 = false;
                } else {
                    uu5Var2.i0(960353026);
                    boolean z3 = ((a3g) uu5Var2.k(zc8.a)).a && !(b3cVar == b3cVar2);
                    z = false;
                    uu5Var2.r(false);
                    z2 = !z3;
                }
                if (!z2) {
                    str2 = null;
                }
                uu5Var2.r(z);
            }
            String strR0 = ql2.R0(ze0.M0(new String[]{strE0, str2, strD0}), ", ", null, null, null, 62);
            boolean z4 = b3cVar == b3cVar2;
            sr9 sr9VarG = dtk.g(d26.f(1.0f, sr9Var, false), z3gVar);
            int iOrdinal2 = b3cVar.ordinal();
            pr9 pr9Var = pr9.q;
            if (iOrdinal2 == 0) {
                uu5Var2.i0(1984944821);
                sr9VarW = v76.w(pr9Var, ((hc2) uu5Var2.k(zk4Var2)).j, dl6Var);
                uu5Var2.r(false);
            } else if (iOrdinal2 == 1) {
                uu5Var2.i0(1984948175);
                uu5Var2.r(false);
                ll1 ll1VarC = h8e.c(2.0f, j);
                sr9VarW = ual.e(pr9Var, ll1VarC.a, ll1VarC.b, z3gVar);
            } else if (iOrdinal2 == 2) {
                uu5Var2.i0(1984951506);
                sr9VarW = v76.w(pr9Var, qf2.g(cn2Var.r, uu5Var2), dl6Var);
                uu5Var2.r(false);
            } else {
                if (iOrdinal2 != 3) {
                    throw q8k.g(1984939024, uu5Var2, false);
                }
                uu5Var2.i0(1984954878);
                uu5Var2.r(false);
                ll1 ll1VarC2 = h8e.c(1.0f, cn2Var.B);
                sr9VarW = ual.e(pr9Var, ll1VarC2.a, ll1VarC2.b, z3gVar);
            }
            sr9 sr9VarK = sr9VarG.K(sr9VarW);
            boolean z5 = b3cVar != b3c.v;
            String strD1 = ual.d0(z4 ? R.string.remove_from_history : R.string.mark_as_watched, uu5Var2);
            if (z4) {
                uu5Var2.i0(1404442359);
                r7 = 0;
                uu5Var2.r(false);
                strL = null;
                str = strD1;
            } else {
                r7 = 0;
                str = strD1;
                strL = cg5.l(uu5Var2, 1984967605, R.string.watch_date_select_date, uu5Var2, false);
                et5Var3 = et5Var2;
            }
            sr9 sr9VarS = ayc.s(sr9VarK, z5, str, new hgd(r7), strL, et5Var3, et5Var, 224);
            rg1 rg1Var = xe8.y;
            wa9 wa9VarC = tn1.c(rg1Var, r7);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarS);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z6 = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z6) {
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
            sr9 sr9VarD = ttf.d(pr9Var, 1.0f);
            boolean zG = uu5Var2.g(strR0);
            boolean z7 = z4;
            Object objT = uu5Var2.T();
            if (zG || objT == a13.a) {
                objT = new bj9(strR0, (byte) 29);
                uu5Var2.t0(objT);
            }
            sr9 sr9VarA = a8e.a(sr9VarD, (gt5) objT);
            wa9 wa9VarC2 = tn1.c(rg1Var, false);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarA);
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
            if (z7) {
                uu5Var2.i0(650773166);
                rs6.a(ez1.t(), null, ttf.p(pr9Var, 22.0f), ((hc2) uu5Var2.k(zk4Var2)).k, uu5Var2, 432, 0);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(650963630);
                String strValueOf = String.valueOf(i3);
                t5h t5hVar = ((pl8) uu5Var2.k(zk4Var)).b.m;
                po5 po5Var = b3cVar == b3c.t ? po5.A : po5.y;
                int iOrdinal3 = b3cVar.ordinal();
                if (iOrdinal3 != 1) {
                    jC = iOrdinal3 != 3 ? cn2Var.q : wl2.c(0.38f, cn2Var.q);
                } else {
                    jC = j;
                }
                r4h.b(strValueOf, leg.H0(pr9Var, 3.0f, 0.0f, 2), jC, new io0(qt.D(8), ((pl8) uu5Var2.k(zk4Var)).b.m.a.c, qt.C(0.25d)), 0L, null, po5Var, 0L, null, null, 0L, 0, false, 1, 0, null, t5hVar, uu5Var, 48, 27648, 106416);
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
            f0dVarW.d = new czb(nx4Var, b3cVar, et5Var, et5Var2, sr9Var, i);
        }
    }

    public static void d0(c4h c4hVar, l0h l0hVar, u4h u4hVar, dh7 dh7Var, m4h m4hVar, boolean z, ana anaVar) {
        b1d b1dVarB;
        if (z) {
            int iG = anaVar.g(h5h.f(c4hVar.b));
            String str = j1h.a;
            if (iG < u4hVar.a.a.t.length()) {
                b1dVarB = u4hVar.b(iG);
            } else {
                b1dVarB = iG != 0 ? u4hVar.b(iG - 1) : new b1d(0.0f, 0.0f, 1.0f, (int) (j1h.a(l0hVar.b, l0hVar.g, l0hVar.h, l0hVar.i) & 4294967295L));
            }
            float f2 = b1dVarB.b;
            float f3 = b1dVarB.a;
            long jY = dh7Var.Y((((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L));
            b1d b1dVarG = qgl.g((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jY >> 32)))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jY & 4294967295L)))) & 4294967295L), (((long) Float.floatToRawIntBits(b1dVarB.c - f3)) << 32) | (((long) Float.floatToRawIntBits(b1dVarB.d - f2)) & 4294967295L));
            if (e77.i((m4h) m4hVar.a.b.get(), m4hVar)) {
                m4hVar.b.h(b1dVarG);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v24, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v34 */
    /* JADX WARN: Type inference failed for: r6v20, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v22, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v24, types: [java.util.ArrayList] */
    public static final void e(int i, final long j, ut5 ut5Var, uu5 uu5Var, wtf wtfVar) {
        ?? N;
        ?? N2;
        uu5 uu5Var2 = uu5Var;
        wtf wtfVar2 = wtfVar;
        uu5Var2.k0(361732211);
        ut5 ut5Var2 = ut5Var;
        int i2 = i | (uu5Var.g(wtfVar) ? 4 : 2) | (uu5Var2.f(j) ? 32 : 16) | (uu5Var2.i(ut5Var2) ? 256 : 128);
        if ((i2 & 147) == 146 && uu5Var2.G()) {
            uu5Var2.b0();
        } else {
            if (wtfVar2 instanceof vtf) {
                N2 = bn1.N(new ff4(j));
            } else {
                if (!(wtfVar2 instanceof utf)) {
                    qp3.c();
                    return;
                }
                if (Build.VERSION.SDK_INT >= 31) {
                    uu5Var2.i0(291633998);
                    Bundle bundle = (Bundle) uu5Var2.k(w13.a);
                    boolean z = (i2 & 112) == 32;
                    Object objT = uu5Var2.T();
                    if (z || objT == a13.a) {
                        objT = new et5() { // from class: dtf
                            @Override // defpackage.et5
                            public final Object b() {
                                return new ff4(j);
                            }
                        };
                        uu5Var2.t0(objT);
                    }
                    et5 et5Var = (et5) objT;
                    ArrayList parcelableArrayList = bundle.getParcelableArrayList("appWidgetSizes");
                    if (parcelableArrayList == null || parcelableArrayList.isEmpty()) {
                        int i3 = bundle.getInt("appWidgetMinHeight", 0);
                        int i4 = bundle.getInt("appWidgetMaxHeight", 0);
                        int i5 = bundle.getInt("appWidgetMinWidth", 0);
                        int i6 = bundle.getInt("appWidgetMaxWidth", 0);
                        N = (i3 == 0 || i4 == 0 || i5 == 0 || i6 == 0) ? bn1.N(et5Var.b()) : bn1.O(new ff4(ayc.g(i5, i4)), new ff4(ayc.g(i6, i3)));
                    } else {
                        N = new ArrayList(rl2.t0(parcelableArrayList, 10));
                        int size = parcelableArrayList.size();
                        int i7 = 0;
                        while (i7 < size) {
                            Object obj = parcelableArrayList.get(i7);
                            i7++;
                            SizeF sizeF = (SizeF) obj;
                            N.add(new ff4(ayc.g(sizeF.getWidth(), sizeF.getHeight())));
                        }
                    }
                    uu5Var2.r(false);
                    N2 = N;
                } else {
                    uu5Var2.i0(291738344);
                    Bundle bundle2 = (Bundle) uu5Var2.k(w13.a);
                    int i8 = bundle2.getInt("appWidgetMinHeight", 0);
                    int i9 = bundle2.getInt("appWidgetMaxWidth", 0);
                    ff4 ff4Var = null;
                    ff4 ff4Var2 = (i8 == 0 || i9 == 0) ? null : new ff4(ayc.g(i9, i8));
                    int i10 = bundle2.getInt("appWidgetMaxHeight", 0);
                    int i11 = bundle2.getInt("appWidgetMinWidth", 0);
                    if (i10 != 0 && i11 != 0) {
                        ff4Var = new ff4(ayc.g(i11, i10));
                    }
                    List listM0 = ze0.M0(new ff4[]{ff4Var2, ff4Var});
                    boolean zIsEmpty = ((ArrayList) listM0).isEmpty();
                    List listN = listM0;
                    if (zIsEmpty) {
                        listN = bn1.N(new ff4(j));
                    }
                    uu5Var2 = uu5Var;
                    uu5Var2.r(false);
                    N2 = listN;
                }
            }
            List listY1 = ql2.y1(ql2.C1(N2));
            ArrayList arrayList = new ArrayList(rl2.t0(listY1, 10));
            Iterator it = listY1.iterator();
            while (it.hasNext()) {
                u(((i2 << 3) & 112) | (i2 & 896), ((ff4) it.next()).a, ut5Var2, uu5Var2, wtfVar2);
                arrayList.add(woi.a);
                ut5Var2 = ut5Var;
                uu5Var2 = uu5Var;
                wtfVar2 = wtfVar;
            }
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new etf(wtfVar, j, ut5Var, i);
        }
    }

    public static final String e0(List list) {
        String str;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            ejh ejhVar = (ejh) obj;
            if (ejhVar.d == null) {
                Double d2 = ejhVar.a;
                if ((d2 != null ? d2.doubleValue() : 1.778d) >= 1.0d && (str = ejhVar.e) != null && !xcg.X0(str)) {
                    Integer num = ejhVar.c;
                    if ((num != null ? num.intValue() : 1280) >= 1280) {
                        arrayList.add(obj);
                    }
                }
            }
        }
        ejh ejhVar2 = (ejh) ql2.Y0(arrayList, new tle(new y8f((byte) 17), (byte) 2));
        if (ejhVar2 != null) {
            return ejhVar2.a("w1280");
        }
        return null;
    }

    public static final void f(int i, uu5 uu5Var, String str) {
        uu5Var.k0(-1282629501);
        int i2 = (uu5Var.g(str) ? 4 : 2) | i;
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            zk4 zk4Var = sl8.a;
            r4h.b(str, leg.H0(pr9.q, 16.0f, 0.0f, 2), ((pl8) uu5Var.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.k, uu5Var, i2 & 14, 0, 131064);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new bda(str, i, (byte) 24);
        }
    }

    public static final mx6 f0(mx6 mx6Var, uu5 uu5Var) {
        uu5Var.i0(-580480186);
        ArrayList arrayList = new ArrayList(rl2.t0(mx6Var, 10));
        Iterator<E> it = mx6Var.iterator();
        while (it.hasNext()) {
            yqc yqcVar = (yqc) it.next();
            double d2 = yqcVar.c;
            int i = yqcVar.b;
            String strF = x7g.f(d2);
            String strU = U(i, uu5Var, yqcVar.a);
            arrayList.add(new hw5(Integer.valueOf(i), strU, strF, ql2.R0(bn1.O(strU, strF, ual.e0(R.string.stats_rated_count, new Object[]{Integer.valueOf(yqcVar.d)}, uu5Var)), ual.d0(R.string.stats_list_separator, uu5Var), null, null, null, 62), (float) (yqcVar.c / 10.0d)));
        }
        uu5Var.r(false);
        return ayc.h0(arrayList);
    }

    public static final void g(boolean z, List list, t8g t8gVar, k9g k9gVar, et5 et5Var, sr9 sr9Var, uu5 uu5Var, int i) {
        t8g t8gVar2;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-279712882);
        int i2 = i | (uu5Var2.h(z) ? 4 : 2) | (uu5Var2.g(list) ? 32 : 16) | (uu5Var2.g(t8gVar) ? 256 : 128) | (uu5Var2.g(k9gVar) ? 2048 : 1024) | (uu5Var2.i(et5Var) ? 16384 : 8192);
        if ((i & 196608) == 0) {
            i2 |= uu5Var2.g(sr9Var) ? 131072 : 65536;
        }
        int i3 = i2;
        if (uu5Var2.Y(i3 & 1, (74899 & i3) != 74898)) {
            sr9 sr9VarF = ttf.f(sr9Var, 1.0f);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarF);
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
            sr9 sr9VarJ0 = leg.J0(pr9.q, 0.0f, 0.0f, 0.0f, 4.0f, 7);
            xhd xhdVarA = uhd.a(new ee0(6.0f, true, new ds()), xe8.E, uu5Var2, 54);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarJ0);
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
            int i4 = (i3 >> 3) & 112;
            wj7.j(z, t8gVar, null, 0.0f, uu5Var, (i3 & 14) | i4);
            t8gVar2 = t8gVar;
            uu5Var2 = uu5Var;
            int i5 = i3 >> 6;
            h9g.e(ual.d0(z ? R.string.stats_movies : R.string.stats_shows, uu5Var2), k9gVar, null, uu5Var2, i5 & 112, 4);
            uu5Var2.r(true);
            uu5Var2.i0(1011276511);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                hw5 hw5Var = (hw5) it.next();
                uu5Var2.f0(454664947, hw5Var.a);
                i(hw5Var, t8gVar2, et5Var, uu5Var2, (i5 & 896) | i4);
                uu5Var2.r(false);
            }
            uu5Var2.r(false);
            uu5Var2.r(true);
        } else {
            t8gVar2 = t8gVar;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new qf1(z, list, t8gVar2, k9gVar, et5Var, sr9Var, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static lhd g0(float f2, float f3, ub3 ub3Var, List list, float f4, float f5, int i) {
        float f6;
        float[] fArr;
        List listN;
        rh3 rh3VarC;
        ub3 ub3Var2;
        ub3 ub3Var3 = (i & 4) != 0 ? ub3.c : ub3Var;
        lhd lhdVar = null;
        List list2 = (i & 8) != 0 ? null : list;
        float f7 = f2 / 2.0f;
        float f8 = f4 - f7;
        float f9 = f3 / 2.0f;
        float f10 = f5 - f9;
        float f11 = f4 + f7;
        float f12 = f5 + f9;
        int i2 = 0;
        int i3 = 1;
        int i4 = 2;
        char c2 = 3;
        int i5 = 4;
        char c3 = 5;
        float[] fArr2 = {f11, f12, f8, f12, f8, f10, f11, f10};
        float f13 = 1.0f;
        Float fValueOf = Float.valueOf(1.0f);
        if (list2 != null && (list2.size() << 1) != 8) {
            ds.i("perVertexRounding list should be either null or the same size as the number of vertices (vertices.size / 2)");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i6 = 0;
        while (i6 < 4) {
            ub3 ub3Var4 = (list2 == null || (ub3Var2 = (ub3) list2.get(i6)) == null) ? ub3Var3 : ub3Var2;
            int i7 = ((i6 + 3) % 4) << 1;
            int i8 = i6 + 1;
            int i9 = (i8 % 4) << 1;
            int i10 = i6 << 1;
            arrayList2.add(new hhd(kg5.a(fArr2[i7], fArr2[i7 + 1]), kg5.a(fArr2[i10], fArr2[i10 + 1]), kg5.a(fArr2[i9], fArr2[i9 + 1]), ub3Var4));
            f13 = f13;
            lhdVar = lhdVar;
            i6 = i8;
        }
        lhd lhdVar2 = lhdVar;
        float f14 = f13;
        u47 u47VarB0 = zsk.b0(0, 4);
        ArrayList arrayList3 = new ArrayList(rl2.t0(u47VarB0, 10));
        Iterator it = u47VarB0.iterator();
        while (true) {
            t47 t47Var = (t47) it;
            f6 = 0.0f;
            if (!t47Var.u) {
                break;
            }
            int iNextInt = t47Var.nextInt();
            char c4 = c3;
            int i11 = (iNextInt + 1) % 4;
            int i12 = i2;
            float f15 = ((hhd) arrayList2.get(iNextInt)).h + ((hhd) arrayList2.get(i11)).h;
            float fC = ((hhd) arrayList2.get(i11)).c() + ((hhd) arrayList2.get(iNextInt)).c();
            int i13 = iNextInt << 1;
            float f16 = fArr2[i13];
            float f17 = fArr2[i13 + 1];
            int i14 = i11 << 1;
            float f18 = f16 - fArr2[i14];
            float f19 = f17 - fArr2[i14 + 1];
            float fSqrt = (float) Math.sqrt((f19 * f19) + (f18 * f18));
            arrayList3.add(f15 > fSqrt ? new k3b(Float.valueOf(fSqrt / f15), Float.valueOf(0.0f)) : fC > fSqrt ? new k3b(fValueOf, Float.valueOf((fSqrt - f15) / (fC - f15))) : new k3b(fValueOf, fValueOf));
            c3 = c4;
            i2 = i12;
        }
        char c5 = c3;
        int i15 = i2;
        int i16 = i15;
        while (i16 < i5) {
            float[] fArrCopyOf = new float[i4];
            int i17 = i15;
            int i18 = i17;
            while (i17 < i4) {
                k3b k3bVar = (k3b) arrayList3.get(((i16 + 3) + i17) % i5);
                char c6 = c2;
                float f20 = f6;
                int i19 = i4;
                float fC2 = lra.c(((hhd) arrayList2.get(i16)).c(), ((hhd) arrayList2.get(i16)).h, ((Number) k3bVar.t).floatValue(), ((hhd) arrayList2.get(i16)).h * ((Number) k3bVar.q).floatValue());
                int i20 = i18 + 1;
                if (fArrCopyOf.length < i20) {
                    fArrCopyOf = Arrays.copyOf(fArrCopyOf, Math.max(i20, (fArrCopyOf.length * 3) / 2));
                }
                fArrCopyOf[i18] = fC2;
                i17++;
                i18 = i20;
                fArrCopyOf = fArrCopyOf;
                c2 = c6;
                f6 = f20;
                i4 = i19;
            }
            int i21 = i4;
            char c7 = c2;
            float f21 = f6;
            hhd hhdVar = (hhd) arrayList2.get(i16);
            if (i18 > 0) {
                float f22 = fArrCopyOf[i15];
                if (i3 < i18) {
                    float f23 = fArrCopyOf[i3];
                    int i22 = i5;
                    long j = hhdVar.e;
                    ArrayList arrayList4 = arrayList2;
                    long j2 = hhdVar.d;
                    float f24 = hhdVar.f;
                    long j3 = hhdVar.b;
                    int i23 = i3;
                    float fMin = Math.min(f22, f23);
                    int i24 = i16;
                    float f25 = hhdVar.h;
                    if (f25 < 1.0E-4f || fMin < 1.0E-4f || f24 < 1.0E-4f) {
                        fArr = fArr2;
                        hhdVar.i = j3;
                        float fA0 = p7b.a0(j3);
                        float fB0 = p7b.b0(j3);
                        float fA1 = p7b.a0(j3);
                        float fB1 = p7b.b0(j3);
                        listN = bn1.N(ez1.c(fA0, fB0, c2i.t(fA0, fA1, 0.33333334f), c2i.t(fB0, fB1, 0.33333334f), c2i.t(fA0, fA1, 0.6666667f), c2i.t(fB0, fB1, 0.6666667f), fA1, fB1));
                    } else {
                        float fMin2 = Math.min(fMin, f25);
                        float fA = hhdVar.a(f22);
                        float fA2 = hhdVar.a(f23);
                        float f26 = (f24 * fMin2) / f25;
                        float[] fArr3 = fArr2;
                        float fSqrt2 = (float) Math.sqrt((fMin2 * fMin2) + (f26 * f26));
                        fArr = fArr3;
                        long jL = p7b.L(2.0f, p7b.e0(j2, j));
                        float fU = p7b.U(jL);
                        if (fU <= f21) {
                            ds.i("Can't get the direction of a 0-length vector");
                            return lhdVar2;
                        }
                        hhdVar.i = p7b.e0(j3, p7b.r0(fSqrt2, p7b.L(fU, jL)));
                        long jE0 = p7b.e0(j3, p7b.r0(fMin2, j2));
                        long jE1 = p7b.e0(j3, p7b.r0(fMin2, j));
                        rh3 rh3VarB = hhd.b(fMin2, fA, hhdVar.b, hhdVar.a, jE0, jE1, hhdVar.i, f26);
                        rh3 rh3VarB2 = hhd.b(fMin2, fA2, hhdVar.b, hhdVar.c, jE1, jE0, hhdVar.i, f26);
                        float fA3 = rh3VarB2.a();
                        float fB = rh3VarB2.b();
                        float[] fArr4 = rh3VarB2.a;
                        rh3 rh3VarC2 = ez1.c(fA3, fB, fArr4[i22], fArr4[c5], fArr4[i21], fArr4[c7], fArr4[i15], fArr4[i23]);
                        float fA4 = p7b.a0(hhdVar.i);
                        float fB2 = p7b.b0(hhdVar.i);
                        float fA5 = rh3VarB.a();
                        float fB3 = rh3VarB.b();
                        float[] fArr5 = rh3VarC2.a;
                        float f27 = fArr5[i15];
                        float f28 = fArr5[i23];
                        float f29 = fA5 - fA4;
                        float f30 = fB3 - fB2;
                        long jQ = c2i.q(f29, f30);
                        float f31 = f27 - fA4;
                        float f32 = f28 - fB2;
                        long jQ2 = c2i.q(f31, f32);
                        long jA = kg5.a(-p7b.b0(jQ), p7b.a0(jQ));
                        long jA2 = kg5.a(-p7b.b0(jQ2), p7b.a0(jQ2));
                        int i25 = (p7b.b0(jA) * f32) + (p7b.a0(jA) * f31) >= f21 ? i23 : i15;
                        float fM = p7b.M(jQ, jQ2);
                        if (fM > 0.999f) {
                            rh3VarC = ez1.c(fA5, fB3, c2i.t(fA5, f27, 0.33333334f), c2i.t(fB3, f28, 0.33333334f), c2i.t(fA5, f27, 0.6666667f), c2i.t(fB3, f28, 0.6666667f), f27, f28);
                        } else {
                            float f33 = f14 - fM;
                            float fSqrt3 = (((((float) Math.sqrt(2.0f * f33)) - ((float) Math.sqrt(f14 - (fM * fM)))) * ((((float) Math.sqrt((f30 * f30) + (f29 * f29))) * 4.0f) / 3.0f)) / f33) * (i25 != 0 ? f14 : -1.0f);
                            rh3VarC = ez1.c(fA5, fB3, (p7b.a0(jA) * fSqrt3) + fA5, (p7b.b0(jA) * fSqrt3) + fB3, f27 - (p7b.a0(jA2) * fSqrt3), f28 - (p7b.b0(jA2) * fSqrt3), f27, f28);
                        }
                        listN = bn1.O(rh3VarB, rh3VarC, rh3VarC2);
                    }
                    arrayList.add(listN);
                    i16 = i24 + 1;
                    arrayList = arrayList;
                    arrayList2 = arrayList4;
                    c2 = c7;
                    i5 = i22;
                    f6 = f21;
                    i4 = i21;
                    i3 = i23;
                    fArr2 = fArr;
                    arrayList3 = arrayList3;
                }
            }
            ds.l("Index must be between 0 and size");
            return lhdVar2;
        }
        int i26 = i5;
        float[] fArr6 = fArr2;
        int i27 = i3;
        int i28 = i4;
        float f34 = f6;
        ArrayList arrayList5 = arrayList;
        ArrayList arrayList6 = new ArrayList();
        int i29 = i15;
        while (i29 < i26) {
            int i30 = i29 + 1;
            int i31 = i30 % 4;
            int i32 = i29 << 1;
            long jA3 = kg5.a(fArr6[i32], fArr6[i32 + 1]);
            int i33 = ((i29 + 3) % i26) << 1;
            long jA4 = kg5.a(fArr6[i33], fArr6[i33 + 1]);
            int i34 = i31 << 1;
            long jA5 = kg5.a(fArr6[i34], fArr6[i34 + 1]);
            long jC0 = p7b.c0(jA3, jA4);
            long jC1 = p7b.c0(jA5, jA3);
            arrayList6.add(new y75((List) arrayList5.get(i29), (p7b.b0(jC1) * p7b.a0(jC0)) - (p7b.a0(jC1) * p7b.b0(jC0)) > f34 ? i27 : i15));
            float fA6 = ((rh3) ql2.S0((List) arrayList5.get(i29))).a();
            float fB4 = ((rh3) ql2.S0((List) arrayList5.get(i29))).b();
            float f35 = ((rh3) ql2.K0((List) arrayList5.get(i31))).a[i15];
            float f36 = ((rh3) ql2.K0((List) arrayList5.get(i31))).a[i27];
            arrayList6.add(new z75(bn1.N(ez1.c(fA6, fB4, c2i.t(fA6, f35, 0.33333334f), c2i.t(fB4, f36, 0.33333334f), c2i.t(fA6, f35, 0.6666667f), c2i.t(fB4, f36, 0.6666667f), f35, f36))));
            i29 = i30;
        }
        long jV = (f4 == Float.MIN_VALUE || f5 == Float.MIN_VALUE) ? dbb.v(fArr6) : kg5.a(f4, f5);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jV >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jV & 4294967295L));
        if (arrayList6.size() < i28) {
            ds.i("Polygons must have at least 2 features");
            return lhdVar2;
        }
        pw7 pw7VarW = bn1.w();
        int size = arrayList6.size();
        int i35 = i15;
        while (i35 < size) {
            Object obj = arrayList6.get(i35);
            i35++;
            for (rh3 rh3Var : ((b85) obj).a) {
                pw7VarW.add(Float.valueOf(rh3Var.a[i15]));
                pw7VarW.add(Float.valueOf(rh3Var.a[i27]));
            }
        }
        float[] fArrV1 = ql2.v1(bn1.n(pw7VarW));
        if (Float.isNaN(fIntBitsToFloat)) {
            fIntBitsToFloat = Float.intBitsToFloat((int) (dbb.v(fArrV1) >> 32));
        }
        if (Float.isNaN(fIntBitsToFloat2)) {
            fIntBitsToFloat2 = Float.intBitsToFloat((int) (dbb.v(fArrV1) & 4294967295L));
        }
        return new lhd(kg5.a(fIntBitsToFloat, fIntBitsToFloat2), arrayList6);
    }

    public static final void h(mx6 mx6Var, mx6 mx6Var2, t8g t8gVar, k9g k9gVar, et5 et5Var, uu5 uu5Var, int i) {
        boolean z;
        uu5Var.k0(1496131682);
        int i2 = i | (uu5Var.g(mx6Var) ? 4 : 2) | (uu5Var.g(mx6Var2) ? 32 : 16) | (uu5Var.g(t8gVar) ? 256 : 128) | (uu5Var.g(k9gVar) ? 2048 : 1024) | (uu5Var.i(et5Var) ? 16384 : 8192);
        if (uu5Var.Y(i2 & 1, (i2 & 9363) != 9362)) {
            Object[] objArr = new Object[0];
            Object objT = uu5Var.T();
            Object obj = a13.a;
            if (objT == obj) {
                objT = new anf((byte) 27);
                uu5Var.t0(objT);
            }
            e4a e4aVar = (e4a) bf3.W(objArr, (et5) objT, uu5Var, 48);
            Iterator it = bn1.O(mx6Var, mx6Var2).iterator();
            int i3 = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                int iB = ((k0) ((mx6) it.next())).b() - 5;
                if (iB < 0) {
                    iB = 0;
                }
                i3 += iB;
            }
            int i4 = ((Boolean) e4aVar.getValue()).booleanValue() ? Integer.MAX_VALUE : 5;
            List listO = bn1.O(new k3b(Boolean.TRUE, mx6Var), new k3b(Boolean.FALSE, mx6Var2));
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : listO) {
                if (!((mx6) ((k3b) obj2).t).isEmpty()) {
                    arrayList.add(obj2);
                }
            }
            pr9 pr9Var = pr9.q;
            sr9 sr9VarH0 = leg.H0(bv3.e(ttf.f(pr9Var, 1.0f), ayc.e0(1.0f, 400.0f, null, 4), 2), 16.0f, 0.0f, 2);
            be0 be0Var = jn4.c;
            pg1 pg1Var = xe8.G;
            bo2 bo2VarA = zn2.a(be0Var, pg1Var, uu5Var, 0);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarH0);
            u03.d.getClass();
            uu5Var.m0();
            boolean z2 = uu5Var.T;
            et5 et5Var2 = ci7.l0;
            if (z2) {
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
            if (h9g.n(uu5Var)) {
                uu5Var.i0(-131528383);
                bo2 bo2VarA2 = zn2.a(new ee0(16.0f, true, new ds()), pg1Var, uu5Var, 0);
                int iHashCode2 = Long.hashCode(uu5Var.U);
                scb scbVarM2 = uu5Var.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var, pr9Var);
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
                uu5Var.i0(-824301815);
                int size = arrayList.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj3 = arrayList.get(i5);
                    i5++;
                    k3b k3bVar = (k3b) obj3;
                    g(((Boolean) k3bVar.q).booleanValue(), ql2.q1((mx6) k3bVar.t, i4), t8gVar, k9gVar, et5Var, pr9Var, uu5Var, (i2 & 896) | 196608 | (i2 & 7168) | (57344 & i2));
                    i4 = i4;
                }
                lra.x(uu5Var, false, true, false);
            } else {
                uu5Var.i0(-131247337);
                xhd xhdVarA = uhd.a(new ee0(16.0f, true, new ds()), xe8.D, uu5Var, 0);
                int iHashCode3 = Long.hashCode(uu5Var.U);
                scb scbVarM3 = uu5Var.m();
                sr9 sr9VarF2 = v7h.f0(uu5Var, pr9Var);
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(et5Var2);
                } else {
                    uu5Var.w0();
                }
                tl8.P(e00Var, uu5Var, xhdVarA);
                tl8.P(e00Var2, uu5Var, scbVarM3);
                tb2.x(iHashCode3, uu5Var, e00Var3, uu5Var);
                tl8.P(e00Var4, uu5Var, sr9VarF2);
                uu5Var.i0(-415319107);
                int size2 = arrayList.size();
                for (int i6 = 0; i6 < size2; i6++) {
                    k3b k3bVar2 = (k3b) arrayList.get(i6);
                    g(((Boolean) k3bVar2.q).booleanValue(), ql2.q1((mx6) k3bVar2.t, i4), t8gVar, k9gVar, et5Var, new xj7(1.0f, true), uu5Var, i2 & 65408);
                }
                lra.x(uu5Var, false, true, false);
            }
            if (i3 > 0) {
                uu5Var.i0(134323314);
                boolean zBooleanValue = ((Boolean) e4aVar.getValue()).booleanValue();
                boolean zG = uu5Var.g(e4aVar);
                Object objT2 = uu5Var.T();
                if (zG || objT2 == obj) {
                    objT2 = new t7g(e4aVar, (byte) 2);
                    uu5Var.t0(objT2);
                }
                h9g.i(i3, 0, (et5) objT2, uu5Var, null, zBooleanValue);
                z = false;
            } else {
                z = false;
                uu5Var.i0(-130877290);
            }
            uu5Var.r(z);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new czb((List) mx6Var, (Object) mx6Var2, (Object) t8gVar, (Object) k9gVar, et5Var, i, (byte) 19);
        }
    }

    public static final String h0(ece eceVar, Context context, qfe qfeVar) {
        context.getClass();
        gt5 gt5Var = eceVar.g;
        List list = gt5Var != null ? (List) gt5Var.j(qfeVar) : null;
        if (list == null) {
            list = mp4.q;
        }
        Object[] array = list.toArray(new Object[0]);
        int length = array.length;
        int i = eceVar.c;
        String string = length == 0 ? context.getString(i) : context.getString(i, Arrays.copyOf(array, array.length));
        string.getClass();
        return string;
    }

    public static final void i(hw5 hw5Var, t8g t8gVar, et5 et5Var, uu5 uu5Var, int i) {
        uu5 uu5Var2 = uu5Var;
        float f2 = hw5Var.e;
        uu5Var2.k0(451524879);
        int i2 = i | (uu5Var2.g(hw5Var) ? 4 : 2) | (uu5Var2.g(t8gVar) ? 32 : 16) | (uu5Var2.i(et5Var) ? 256 : 128);
        if (uu5Var2.Y(i2 & 1, (i2 & 147) != 146)) {
            zk4 zk4Var = sl8.a;
            cn2 cn2Var = ((pl8) uu5Var2.k(zk4Var)).a;
            t5h t5hVar = ((pl8) uu5Var2.k(zk4Var)).b.l;
            int i3 = i2 & 112;
            boolean zD = uu5Var2.d(f2) | (i3 == 32);
            Object objT = uu5Var2.T();
            jy1 jy1Var = a13.a;
            if (zD || objT == jy1Var) {
                objT = ayc.W(new vl9(f2, t8gVar.e));
                uu5Var2.t0(objT);
            }
            v2 v2Var = (v2) objT;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarH0 = leg.H0(ttf.f(pr9Var, 1.0f), 0.0f, 4.0f, 1);
            boolean z = (i2 & 14) == 4;
            Object objT2 = uu5Var2.T();
            if (z || objT2 == jy1Var) {
                objT2 = new tof((Object) hw5Var, (byte) 5);
                uu5Var2.t0(objT2);
            }
            sr9 sr9VarA = a8e.a(sr9VarH0, (gt5) objT2);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarA);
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
            xhd xhdVarA = uhd.a(jn4.a, xe8.F, uu5Var2, 48);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, pr9Var);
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
            r4h.b(hw5Var.b, new xj7(1.0f, true), cn2Var.q, null, 0L, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, t5hVar, uu5Var, 0, 24960, 110584);
            r4h.b(hw5Var.c, leg.J0(pr9Var, 8.0f, 0.0f, 0.0f, 0.0f, 14), cn2Var.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5h.a(t5hVar, 0L, 0L, null, null, 0L, null, 0L, null, null, 0, 16777151), uu5Var, 0, 0, 131064);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
            uh7.s(v2Var, t8gVar, et5Var, leg.J0(pr9Var, 0.0f, 4.0f, 0.0f, 0.0f, 13), Float.valueOf(1.0f), 5.0f, null, null, uu5Var2, i3 | 221184 | (i2 & 896));
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new hed((Object) hw5Var, (Object) t8gVar, (Object) et5Var, i, (byte) 27);
        }
    }

    public static void i0(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            bs.R(view, charSequence);
            return;
        }
        bqh bqhVar = bqh.C;
        if (bqhVar != null && bqhVar.q == view) {
            bqh.b(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new bqh(view, charSequence);
            return;
        }
        bqh bqhVar2 = bqh.D;
        if (bqhVar2 != null && bqhVar2.q == view) {
            bqhVar2.a();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }

    public static final void j(String str, int i, int i2, uu5 uu5Var, int i3) {
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(1296166287);
        int i4 = i3 | (uu5Var2.g(str) ? 4 : 2) | (uu5Var2.e(i) ? 32 : 16) | (uu5Var2.e(i2) ? 256 : 128);
        if (uu5Var2.Y(i4 & 1, (i4 & 147) != 146)) {
            NumberFormat integerInstance = NumberFormat.getIntegerInstance();
            String strM = cg5.m(integerInstance.format(Integer.valueOf(i)), "/", integerInstance.format(Integer.valueOf(i2)));
            String strD0 = ual.d0(i2 == 1 ? R.string.show_progress_episode : R.string.show_progress_episodes, uu5Var2);
            qg1 qg1Var = xe8.E;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarJ = ttf.j(pr9Var, 48.0f, 0.0f, 2);
            xhd xhdVarA = uhd.a(jn4.a, qg1Var, uu5Var2, 48);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarJ);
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
            zk4 zk4Var = sl8.a;
            t5h t5hVar = ((pl8) uu5Var2.k(zk4Var)).b.g;
            long jD = qt.D(20);
            po5 po5Var = po5.A;
            xj7 xj7Var = new xj7(1.0f, true);
            Object objT = uu5Var2.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = new rne((byte) 18);
                uu5Var2.t0(objT);
            }
            r4h.b(str, a8e.b(xj7Var, false, (gt5) objT), 0L, null, jD, null, po5Var, 0L, null, null, 0L, 0, false, 2, 0, null, t5hVar, uu5Var, (i4 & 14) | 1597440, 24576, 114604);
            pg1 pg1Var = xe8.I;
            sr9 sr9VarJ0 = leg.J0(pr9Var, 12.0f, 0.0f, 0.0f, 0.0f, 14);
            boolean zG = uu5Var.g(strM) | uu5Var.g(strD0);
            Object objT2 = uu5Var.T();
            if (zG || objT2 == jy1Var) {
                objT2 = new sq3(strM, strD0, (byte) 10);
                uu5Var.t0(objT2);
            }
            sr9 sr9VarA = a8e.a(sr9VarJ0, (gt5) objT2);
            bo2 bo2VarA = zn2.a(jn4.c, pg1Var, uu5Var, 48);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarA);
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
            r4h.b(strM, null, 0L, null, 0L, null, po5Var, 0L, null, null, 0L, 0, false, 1, 0, null, ((pl8) uu5Var.k(zk4Var)).b.h, uu5Var, 1572864, 24576, 114622);
            r4h.b(strD0, null, ((pl8) uu5Var.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ((pl8) uu5Var.k(zk4Var)).b.o, uu5Var, 0, 24576, 114682);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new mu7(i, i2, i3, str);
        }
    }

    public static final veg j0(weg wegVar) {
        wegVar.getClass();
        String str = wegVar.a;
        long time = wegVar.b.getTime();
        Date date = wegVar.c;
        Long lValueOf = date != null ? Long.valueOf(date.getTime()) : null;
        Date date2 = wegVar.d;
        Long lValueOf2 = date2 != null ? Long.valueOf(date2.getTime()) : null;
        jag jagVarA0 = zsk.a0(wegVar.e);
        Date date3 = wegVar.f;
        Long lValueOf3 = date3 != null ? Long.valueOf(date3.getTime()) : null;
        Date date4 = wegVar.h;
        Long lValueOf4 = date4 != null ? Long.valueOf(date4.getTime()) : null;
        Date date5 = wegVar.i;
        Long lValueOf5 = date5 != null ? Long.valueOf(date5.getTime()) : null;
        x0b x0bVarJ0 = cs4.j0(wegVar.j);
        icb icbVarK0 = cs4.k0(wegVar.k);
        Date date6 = wegVar.l;
        Long lValueOf6 = date6 != null ? Long.valueOf(date6.getTime()) : null;
        Date date7 = wegVar.n;
        Long lValueOf7 = date7 != null ? Long.valueOf(date7.getTime()) : null;
        sqb sqbVar = wegVar.p;
        if (sqbVar != null) {
            n7b.h0(sqbVar);
        }
        Uri uri = wegVar.r;
        if (uri != null) {
            uri.toString();
        }
        return new veg(str, time, lValueOf, lValueOf2, jagVarA0, lValueOf3, lValueOf4, lValueOf5, x0bVarJ0, icbVarK0, lValueOf6, lValueOf7);
    }

    public static final void k(mx6 mx6Var, t8g t8gVar, uu5 uu5Var, int i) {
        Object obj = a13.a;
        uu5Var.k0(35109594);
        int i2 = (uu5Var.g(mx6Var) ? 4 : 2) | i | (uu5Var.g(t8gVar) ? 32 : 16);
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            z1d z1dVar = x7g.a;
            Object objT = uu5Var.T();
            if (objT == obj) {
                gu3 gu3Var = gu3.a;
                String str = gu3.c ? "H" : "ha";
                hu huVar = hu.a;
                String bestDateTimePattern = DateFormat.getBestDateTimePattern(hu.c(), str);
                u47 u47VarB0 = zsk.b0(0, 24);
                ArrayList arrayList = new ArrayList(rl2.t0(u47VarB0, 10));
                Iterator it = u47VarB0.iterator();
                while (true) {
                    t47 t47Var = (t47) it;
                    if (!t47Var.u) {
                        break;
                    }
                    int iNextInt = t47Var.nextInt();
                    gu3 gu3Var2 = gu3.a;
                    bestDateTimePattern.getClass();
                    gu3.b.getClass();
                    String str2 = LocalTime.of(iNextInt, 0).format(DateTimeFormatter.ofPattern(bestDateTimePattern, hu.b));
                    str2.getClass();
                    arrayList.add(str2);
                }
                objT = ayc.h0(arrayList);
                uu5Var.t0(objT);
            }
            mx6 mx6Var2 = (mx6) objT;
            uu5Var.i0(-619414544);
            ArrayList arrayList2 = new ArrayList(rl2.t0(mx6Var, 10));
            Iterator<E> it2 = mx6Var.iterator();
            while (it2.hasNext()) {
                arrayList2.add(h9g.r(((Number) it2.next()).intValue(), uu5Var));
            }
            uu5Var.r(false);
            String strD0 = ual.d0(R.string.stats_time_of_day, uu5Var);
            String strD1 = ual.d0(R.string.stats_list_separator, uu5Var);
            Object objT2 = uu5Var.T();
            Object obj2 = objT2;
            if (objT2 == obj) {
                s47 s47VarY = zsk.Y(new u47(0, 24, 1), 3);
                int iQ = kk8.Q(rl2.t0(s47VarY, 10));
                LinkedHashMap linkedHashMap = new LinkedHashMap(iQ >= 16 ? iQ : 16);
                Iterator it3 = s47VarY.iterator();
                while (true) {
                    t47 t47Var2 = (t47) it3;
                    if (!t47Var2.u) {
                        break;
                    }
                    Object next = t47Var2.next();
                    int iIntValue = ((Number) next).intValue();
                    linkedHashMap.put(next, iIntValue % 24 == 0 ? "00" : xcg.d1(2, String.valueOf(iIntValue)));
                }
                uu5Var.t0(linkedHashMap);
                obj2 = linkedHashMap;
            }
            o(ul8.N(-2001842547, new bxa(strD0, mx6Var, (Map) obj2, t8gVar, strD1, mx6Var2, arrayList2, (byte) 3), uu5Var), uu5Var, 6);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new nge(mx6Var, t8gVar, i, (byte) 17);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0129  */
    /* JADX WARN: Code duplicated, block: B:101:0x012e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:102:0x0130  */
    /* JADX WARN: Code duplicated, block: B:105:0x0138  */
    /* JADX WARN: Code duplicated, block: B:93:0x0115  */
    /* JADX WARN: Code duplicated, block: B:96:0x011e  */
    /* JADX WARN: Code duplicated, block: B:98:0x0122  */
    /* JADX WARN: Code duplicated, block: B:99:0x0127 A[DONT_INVERT] */
    public static final void k0(EditorInfo editorInfo, ww6 ww6Var, c4h c4hVar) {
        int i;
        int i2;
        int i3 = ww6Var.e;
        boolean z = ww6Var.a;
        int i4 = 4;
        if (i3 == 1) {
            i = !z ? 0 : 6;
        } else if (i3 == 0) {
            i = 1;
        } else if (i3 == 2) {
            i = 2;
        } else if (i3 == 6) {
            i = 5;
        } else if (i3 == 5) {
            i = 7;
        } else if (i3 == 3) {
            i = 3;
        } else if (i3 == 4) {
            i = 4;
        } else {
            if (i3 != 7) {
                ds.r("invalid ImeAction");
                return;
            }
        }
        editorInfo.imeOptions = i;
        int i5 = ww6Var.d;
        if (i5 != 1) {
            if (i5 == 2) {
                editorInfo.inputType = 1;
                i |= Integer.MIN_VALUE;
                editorInfo.imeOptions = i;
            } else if (i5 == 3) {
                editorInfo.inputType = 2;
                i4 = 2;
            } else if (i5 == 4) {
                editorInfo.inputType = 3;
                i4 = 3;
            } else if (i5 == 5) {
                editorInfo.inputType = 17;
                i4 = 17;
            } else if (i5 == 6) {
                i4 = 33;
                editorInfo.inputType = 33;
            } else if (i5 == 7) {
                i4 = 129;
                editorInfo.inputType = 129;
            } else if (i5 == 8) {
                editorInfo.inputType = 18;
                i4 = 18;
            } else if (i5 == 9) {
                i4 = 8194;
                editorInfo.inputType = 8194;
            } else if (i5 == 10) {
                i4 = 145;
                editorInfo.inputType = 145;
            } else if (i5 == 11) {
                i4 = 113;
                editorInfo.inputType = 113;
            } else if (i5 == 12) {
                i4 = 97;
                editorInfo.inputType = 97;
            } else if (i5 == 13) {
                i4 = 49;
                editorInfo.inputType = 49;
            } else if (i5 == 14) {
                i4 = 65;
                editorInfo.inputType = 65;
            } else if (i5 == 15) {
                i4 = 81;
                editorInfo.inputType = 81;
            } else if (i5 == 16) {
                i4 = 177;
                editorInfo.inputType = 177;
            } else if (i5 == 17) {
                i4 = 193;
                editorInfo.inputType = 193;
            } else if (i5 == 18) {
                editorInfo.inputType = 4;
            } else {
                i4 = 20;
                if (i5 == 19) {
                    editorInfo.inputType = 20;
                } else if (i5 == 20) {
                    i4 = 36;
                    editorInfo.inputType = 36;
                } else if (i5 == 21) {
                    i4 = 4098;
                    editorInfo.inputType = 4098;
                } else if (i5 == 22) {
                    i4 = 12290;
                    editorInfo.inputType = 12290;
                } else if (i5 == 23) {
                    i4 = 8210;
                    editorInfo.inputType = 8210;
                } else if (i5 == 24) {
                    i4 = 4114;
                    editorInfo.inputType = 4114;
                } else if (i5 != 25) {
                    ds.r("Invalid Keyboard Type");
                    return;
                } else {
                    i4 = 12306;
                    editorInfo.inputType = 12306;
                }
            }
            if (!z && (i4 & 15) == 1) {
                i4 |= 131072;
                editorInfo.inputType = i4;
                if (i3 == 1) {
                    editorInfo.imeOptions = i | 1073741824;
                }
            }
            if ((i4 & 15) == 1) {
                i2 = ww6Var.b;
                if (i2 == 1) {
                    i4 |= 4096;
                    editorInfo.inputType = i4;
                } else if (i2 == 2) {
                    i4 |= 8192;
                    editorInfo.inputType = i4;
                } else if (i2 == 3) {
                    i4 |= 16384;
                    editorInfo.inputType = i4;
                }
                if (ww6Var.c) {
                    editorInfo.inputType = i4 | 32768;
                }
            }
            long j = c4hVar.b;
            int i6 = h5h.c;
            editorInfo.initialSelStart = (int) (j >> 32);
            editorInfo.initialSelEnd = (int) (j & 4294967295L);
            xm4.d(editorInfo, c4hVar.a.t);
            editorInfo.imeOptions |= 33554432;
        }
        editorInfo.inputType = 1;
        i4 = 1;
        if (!z) {
            i4 |= 131072;
            editorInfo.inputType = i4;
            if (i3 == 1) {
                editorInfo.imeOptions = i | 1073741824;
            }
        }
        if ((i4 & 15) == 1) {
            i2 = ww6Var.b;
            if (i2 == 1) {
                i4 |= 4096;
                editorInfo.inputType = i4;
            } else if (i2 == 2) {
                i4 |= 8192;
                editorInfo.inputType = i4;
            } else if (i2 == 3) {
                i4 |= 16384;
                editorInfo.inputType = i4;
            }
            if (ww6Var.c) {
                editorInfo.inputType = i4 | 32768;
            }
        }
        long j2 = c4hVar.b;
        int i7 = h5h.c;
        editorInfo.initialSelStart = (int) (j2 >> 32);
        editorInfo.initialSelEnd = (int) (j2 & 4294967295L);
        xm4.d(editorInfo, c4hVar.a.t);
        editorInfo.imeOptions |= 33554432;
    }

    public static final void l(mx6 mx6Var, mx6 mx6Var2, t8g t8gVar, sr9 sr9Var, uu5 uu5Var, int i) {
        sr9 sr9Var2;
        boolean z;
        mx6Var.getClass();
        mx6Var2.getClass();
        t8gVar.getClass();
        uu5Var.k0(135172052);
        int i2 = i | (uu5Var.g(mx6Var) ? 4 : 2) | (uu5Var.g(mx6Var2) ? 32 : 16) | (uu5Var.g(t8gVar) ? 256 : 128) | 3072;
        if (uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            boolean z2 = (i2 & 14) == 4;
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (z2 || objT == jy1Var) {
                ArrayList arrayList = new ArrayList(rl2.t0(mx6Var, 10));
                Iterator<E> it = mx6Var.iterator();
                while (it.hasNext()) {
                    hl6 hl6Var = (hl6) it.next();
                    arrayList.add(new k3b(Integer.valueOf(hl6Var.a), Integer.valueOf(hl6Var.b)));
                }
                objT = n0(24, arrayList);
                uu5Var.t0(objT);
            }
            mx6 mx6Var3 = (mx6) objT;
            boolean z3 = (i2 & 112) == 32;
            Object objT2 = uu5Var.T();
            if (z3 || objT2 == jy1Var) {
                ArrayList arrayList2 = new ArrayList(rl2.t0(mx6Var2, 10));
                Iterator<E> it2 = mx6Var2.iterator();
                while (it2.hasNext()) {
                    tu3 tu3Var = (tu3) it2.next();
                    arrayList2.add(new k3b(Integer.valueOf(tu3Var.a), Integer.valueOf(tu3Var.b)));
                }
                objT2 = n0(7, arrayList2);
                uu5Var.t0(objT2);
            }
            mx6 mx6Var4 = (mx6) objT2;
            mx6Var4.getClass();
            Integer num = (Integer) ql2.U0(mx6Var4);
            Integer numValueOf = null;
            if (num != null) {
                if (num.intValue() <= 0) {
                    num = null;
                }
                if (num != null) {
                    numValueOf = Integer.valueOf(mx6Var4.indexOf(num));
                }
            }
            Integer num2 = numValueOf;
            if (mx6Var3 != null && mx6Var3.isEmpty()) {
                z = false;
                break;
            }
            Iterator<E> it3 = mx6Var3.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    z = false;
                    break;
                } else if (((Number) it3.next()).intValue() > 0) {
                    z = true;
                    break;
                }
            }
            String strD0 = ual.d0(R.string.stats_card_when, uu5Var);
            cz2 cz2VarN = ul8.N(-267176379, new wg2(z, mx6Var3, (Object) t8gVar, (Object) num2, (Object) mx6Var4, (byte) 8), uu5Var);
            pr9 pr9Var = pr9.q;
            h9g.f(196656, 28, null, cz2VarN, uu5Var, pr9Var, strD0);
            sr9Var2 = pr9Var;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ied((Object) mx6Var, (Object) mx6Var2, t8gVar, sr9Var2, i, (byte) 18);
        }
    }

    public static final x6e l0(xfl xflVar, lj1 lj1Var, x6e x6eVar) {
        hh3 hh3Var;
        int i = lj1Var.c;
        int i2 = lj1Var.b;
        boolean z = xflVar.b;
        int i3 = z ? i2 : i;
        u4h u4hVar = (u4h) lj1Var.e;
        int i4 = lj1Var.d;
        ni9 ni9Var = new ni9(lj1Var, i3, (byte) 2);
        ip7 ip7Var = ip7.u;
        zj7 zj7VarH = e77.H(ip7Var, ni9Var);
        zj7 zj7VarH2 = e77.H(ip7Var, new nf2(lj1Var, i3, z ? i : i2, xflVar, zj7VarH));
        x6eVar.getClass();
        if (i3 == i4) {
            return x6eVar;
        }
        if (((Number) zj7VarH.getValue()).intValue() != u4hVar.b.d(i4)) {
            return (x6e) zj7VarH2.getValue();
        }
        int i5 = x6eVar.b;
        long jM = u4hVar.m(i5);
        if (i4 != -1) {
            if (i3 != i4) {
                hh3 hh3Var2 = hh3.q;
                if (i2 < i) {
                    hh3Var = hh3.t;
                } else {
                    hh3Var = i2 > i ? hh3Var2 : hh3.u;
                }
                if (!(z ^ (hh3Var == hh3Var2))) {
                }
            }
            return lj1Var.a(i3);
        }
        int i6 = h5h.c;
        return (i5 == ((int) (jM >> 32)) || i5 == ((int) (jM & 4294967295L))) ? (x6e) zj7VarH2.getValue() : lj1Var.a(i3);
    }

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
    public static final void m(quc qucVar, t8g t8gVar, k9g k9gVar, et5 et5Var, uu5 uu5Var, int i) {
        uu5 uu5Var2;
        int i2;
        String str;
        pr9 pr9Var;
        Object obj;
        String str2;
        int i3;
        ArrayList arrayList;
        ArrayList arrayList2;
        e4a e4aVar;
        char c2;
        char c3;
        uu5 uu5Var3;
        int i4;
        String strB;
        uu5 uu5Var4 = uu5Var;
        uu5Var4.k0(-1699760080);
        int i5 = i | (uu5Var4.g(qucVar) ? 4 : 2) | (uu5Var4.g(t8gVar) ? 32 : 16) | (uu5Var4.g(k9gVar) ? 256 : 128) | (uu5Var4.i(et5Var) ? 2048 : 1024);
        if (uu5Var4.Y(i5 & 1, (i5 & 1171) != 1170)) {
            int i6 = i5 & 14;
            boolean z = i6 == 4;
            Object objT = uu5Var4.T();
            Object obj2 = a13.a;
            Integer numValueOf = null;
            if (z || objT == obj2) {
                objT = tl8.B(null);
                uu5Var4.t0(objT);
            }
            e4a e4aVar2 = (e4a) objT;
            String strD0 = ual.d0(R.string.stats_avg_rating, uu5Var4);
            double d2 = qucVar.c;
            int i7 = qucVar.b;
            mx6 mx6Var = qucVar.a;
            String strM = cg5.m(strD0, " ", x7g.f(d2));
            String strT = h9g.t(i7, uu5Var4);
            Object objT2 = uu5Var4.T();
            if (objT2 == obj2) {
                ArrayList arrayList3 = new ArrayList(10);
                int i8 = 0;
                while (true) {
                    i2 = i6;
                    if (i8 >= 10) {
                        break;
                    }
                    arrayList3.add(x7g.d(((long) i8) + 1));
                    i8++;
                    i6 = i2;
                }
                objT2 = ayc.h0(arrayList3);
                uu5Var4.t0(objT2);
            } else {
                i2 = i6;
            }
            mx6 mx6Var2 = (mx6) objT2;
            uu5Var4.i0(-1381850713);
            ArrayList arrayList4 = new ArrayList(rl2.t0(mx6Var, 10));
            Iterator it = mx6Var.iterator();
            while (it.hasNext()) {
                arrayList4.add(h9g.t(((Number) it.next()).intValue(), uu5Var4));
            }
            uu5Var4.r(false);
            ArrayList arrayList5 = new ArrayList(10);
            int i9 = 0;
            for (int i10 = 10; i9 < i10; i10 = 10) {
                arrayList5.add(x7g.g(((Number) mx6Var.get(i9)).intValue() / i7));
                i9++;
            }
            String strD1 = ual.d0(R.string.stats_list_separator, uu5Var4);
            Integer num = (Integer) e4aVar2.getValue();
            pr9 pr9Var2 = pr9.q;
            sr9 sr9VarH0 = leg.H0(pr9Var2, 16.0f, 0.0f, 2);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var4, 0);
            int iHashCode = Long.hashCode(uu5Var4.U);
            scb scbVarM = uu5Var4.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var4, sr9VarH0);
            u03.d.getClass();
            uu5Var4.m0();
            if (uu5Var4.T) {
                uu5Var4.l(ci7.l0);
            } else {
                uu5Var4.w0();
            }
            tl8.P(akd.y, uu5Var4, bo2VarA);
            tl8.P(akd.x, uu5Var4, scbVarM);
            tl8.P(akd.z, uu5Var4, Integer.valueOf(iHashCode));
            tl8.K(uu5Var4);
            tl8.P(akd.w, uu5Var4, sr9VarF0);
            if (num != null) {
                uu5Var4.i0(-1041713516);
                h9g.b((String) mx6Var2.get(num.intValue()), k9gVar, null, arrayList4.get(num.intValue()) + " · " + arrayList5.get(num.intValue()), uu5Var4, (i5 >> 3) & 112, 4);
                uu5Var4.r(false);
                e4aVar = e4aVar2;
                c2 = (char) 0;
                pr9Var = pr9Var2;
                obj = obj2;
                arrayList2 = arrayList4;
                arrayList = arrayList5;
                str = strT;
                i3 = i2;
                str2 = strM;
                c3 = 1;
                uu5Var3 = uu5Var4;
            } else {
                uu5Var4.i0(-1041590415);
                egc egcVar = sl8.a;
                str = strT;
                pr9Var = pr9Var2;
                obj = obj2;
                str2 = strM;
                i3 = i2;
                arrayList = arrayList5;
                arrayList2 = arrayList4;
                e4aVar = e4aVar2;
                c2 = 0;
                c3 = 1;
                r4h.b(str, null, ((pl8) uu5Var4.k(egcVar)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var4.k(egcVar)).b.l, uu5Var, 0, 0, 131066);
                uu5 uu5Var5 = uu5Var;
                uu5Var5.r(false);
                uu5Var3 = uu5Var5;
            }
            char c4 = i3 == 4 ? c3 : c2;
            Object objT3 = uu5Var3.T();
            if (c4 != 0 || objT3 == obj) {
                i4 = 10;
                ArrayList arrayList6 = new ArrayList(rl2.t0(mx6Var, 10));
                Iterator it2 = mx6Var.iterator();
                while (it2.hasNext()) {
                    arrayList6.add(Float.valueOf(((Number) it2.next()).intValue()));
                }
                objT3 = ayc.h0(arrayList6);
                uu5Var3.t0(objT3);
            } else {
                i4 = 10;
            }
            mx6 mx6Var3 = (mx6) objT3;
            String strR0 = ql2.R0(bn1.O(ual.d0(R.string.ratings, uu5Var3), str2, str), strD1, null, null, null, 62);
            String str3 = strD1;
            sr9 sr9VarJ0 = leg.J0(pr9Var, 0.0f, 8.0f, 0.0f, 0.0f, 13);
            u47 u47VarE = bn1.E(mx6Var2);
            ArrayList arrayList7 = new ArrayList(rl2.t0(u47VarE, i4));
            Iterator it3 = u47VarE.iterator();
            while (true) {
                t47 t47Var = (t47) it3;
                if (!t47Var.u) {
                    break;
                }
                int iNextInt = t47Var.nextInt();
                String[] strArr = new String[3];
                strArr[c2] = mx6Var2.get(iNextInt);
                strArr[c3] = arrayList2.get(iNextInt);
                strArr[2] = arrayList.get(iNextInt);
                String str4 = str3;
                arrayList7.add(ql2.R0(bn1.O(strArr), str4, null, null, null, 62));
                str3 = str4;
                c2 = 0;
            }
            mx6 mx6VarH0 = ayc.h0(arrayList7);
            char c5 = i3 == 4 ? c3 : (char) 0;
            Object objT4 = uu5Var3.T();
            if (c5 != 0 || objT4 == obj) {
                ArrayList arrayList8 = new ArrayList(rl2.t0(mx6Var, i4));
                Iterator it4 = mx6Var.iterator();
                while (it4.hasNext()) {
                    int iIntValue = ((Number) it4.next()).intValue();
                    if (iIntValue == 0) {
                        strB = "";
                    } else {
                        z1d z1dVar = x7g.a;
                        strB = x7g.b(iIntValue, v7g.z, new k0g((byte) 17));
                    }
                    arrayList8.add(strB);
                }
                objT4 = ayc.h0(arrayList8);
                uu5Var3.t0(objT4);
            }
            mx6 mx6Var4 = (mx6) objT4;
            Integer num2 = (Integer) ql2.U0(mx6Var);
            if (num2 != null) {
                if (num2.intValue() <= 0) {
                    num2 = null;
                }
                if (num2 != null) {
                    numValueOf = Integer.valueOf(mx6Var.indexOf(num2));
                }
            }
            Integer num3 = numValueOf;
            Integer num4 = (Integer) e4aVar.getValue();
            e4a e4aVar3 = e4aVar;
            boolean zG = uu5Var3.g(e4aVar3);
            Object objT5 = uu5Var3.T();
            if (zG || objT5 == obj) {
                objT5 = new axe(e4aVar3, (byte) 12);
                uu5Var3.t0(objT5);
            }
            yy1.g(mx6Var3, strR0, t8gVar, et5Var, sr9VarJ0, null, mx6VarH0, mx6Var2, mx6Var4, num3, num4, (gt5) objT5, 0.0f, 96.0f, uu5Var, ((i5 << 3) & 896) | 12582912 | (i5 & 7168), 24576, 12320);
            uu5 uu5Var6 = uu5Var;
            uu5Var6.r(c3);
            uu5Var2 = uu5Var6;
        } else {
            uu5Var4.b0();
            uu5Var2 = uu5Var4;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ied((byte) 15, i, (Object) qucVar, (Object) t8gVar, (Object) k9gVar, (Object) et5Var);
        }
    }

    public static final mx6 m0(int i, uu5 uu5Var, mx6 mx6Var) {
        String strD0 = ual.d0(R.string.stats_list_separator, uu5Var);
        uu5Var.i0(-710178459);
        ArrayList arrayList = new ArrayList(rl2.t0(mx6Var, 10));
        Iterator<E> it = mx6Var.iterator();
        while (it.hasNext()) {
            gw5 gw5Var = (gw5) it.next();
            int i2 = gw5Var.b;
            int i3 = gw5Var.c;
            String strU = U(i2, uu5Var, gw5Var.a);
            arrayList.add(new hw5(Integer.valueOf(gw5Var.b), strU, x7g.d(i3), lra.p(strU, strD0, h9g.t(i3, uu5Var)), i3 / i));
        }
        uu5Var.r(false);
        return ayc.h0(arrayList);
    }

    public static final void n(quc qucVar, t8g t8gVar, k9g k9gVar, et5 et5Var, sr9 sr9Var, uu5 uu5Var, int i) {
        int i2;
        quc qucVar2;
        et5 et5Var2;
        k9g k9gVar2;
        t8g t8gVar2;
        uu5 uu5Var2;
        sr9 sr9Var2;
        qucVar.getClass();
        t8gVar.getClass();
        k9gVar.getClass();
        uu5Var.k0(2004004498);
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(qucVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.g(t8gVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.g(k9gVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var.i(et5Var) ? 2048 : 1024;
        }
        int i3 = i2 | 24576;
        if (uu5Var.Y(i3 & 1, (i3 & 9363) != 9362)) {
            String strD0 = ual.d0(R.string.stats_card_ratings, uu5Var);
            vsd vsdVar = new vsd((Object) qucVar, (Object) t8gVar, (Object) k9gVar, (Object) et5Var, (byte) 9);
            qucVar2 = qucVar;
            t8gVar2 = t8gVar;
            k9gVar2 = k9gVar;
            et5Var2 = et5Var;
            cz2 cz2VarN = ul8.N(-420694909, vsdVar, uu5Var);
            pr9 pr9Var = pr9.q;
            uu5Var2 = uu5Var;
            h9g.f(((i3 >> 9) & 112) | 196608, 28, null, cz2VarN, uu5Var2, pr9Var, strD0);
            sr9Var2 = pr9Var;
        } else {
            qucVar2 = qucVar;
            et5Var2 = et5Var;
            k9gVar2 = k9gVar;
            t8gVar2 = t8gVar;
            uu5Var2 = uu5Var;
            uu5Var2.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new mz0(qucVar2, t8gVar2, k9gVar2, et5Var2, sr9Var2, i);
        }
    }

    public static final mx6 n0(int i, ArrayList arrayList) {
        Map mapB0 = jk8.b0(arrayList);
        ArrayList arrayList2 = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            Integer num = (Integer) mapB0.get(Integer.valueOf(i2));
            arrayList2.add(Integer.valueOf(num != null ? num.intValue() : 0));
        }
        return ayc.h0(arrayList2);
    }

    public static final void o(cz2 cz2Var, uu5 uu5Var, int i) {
        uu5Var.k0(1418429483);
        if (uu5Var.Y(i & 1, (i & 3) != 2)) {
            sr9 sr9VarH0 = leg.H0(bv3.e(ttf.f(pr9.q, 1.0f), ayc.e0(1.0f, 400.0f, null, 4), 2), 16.0f, 0.0f, 2);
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
            cz2Var.g(do2.a, uu5Var, 54);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new gm(cz2Var, i, (byte) 27);
        }
    }

    public static final void p(String str, cz2 cz2Var, uu5 uu5Var, int i) {
        int i2;
        cz2 cz2Var2;
        byte b2;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-1455622435);
        if ((i & 6) == 0) {
            i2 = i | (uu5Var2.g(str) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (uu5Var2.Y(i2 & 1, (i2 & 19) != 18)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
            zk4 zk4Var = sl8.a;
            sr9 sr9VarG0 = leg.G0(v76.w(sr9VarF, qf2.g(((pl8) uu5Var2.k(zk4Var)).a.G, uu5Var2), qt.e), 16.0f, 12.0f);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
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
            if (str != null) {
                uu5Var2.i0(1164775143);
                r4h.b(str, null, ((pl8) uu5Var2.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.n, uu5Var, i2 & 14, 0, 131066);
                uu5Var2 = uu5Var;
                bvc.s(pr9Var, 4.0f, uu5Var2, false);
            } else {
                uu5Var2.i0(1165009627);
                uu5Var2.r(false);
            }
            cz2Var2 = cz2Var;
            b2 = 1;
            fk2.t(6, cz2Var2, uu5Var2, true);
        } else {
            cz2Var2 = cz2Var;
            b2 = 1;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new khe(str, cz2Var2, i, b2);
        }
    }

    public static final void q(List list, uu5 uu5Var, int i) {
        uu5Var.k0(-950847372);
        byte b2 = 4;
        int i2 = (uu5Var.g(list) ? 4 : 2) | i;
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            p7e.a(null, ul8.N(15309669, new sd(list, b2), uu5Var), uu5Var, 48, 1);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new x77(list, i, b2);
        }
    }

    public static final void r(kxf kxfVar, uu5 uu5Var, int i) {
        int i2;
        uu5Var.k0(1968854888);
        byte b2 = 2;
        int i3 = (uu5Var.g(kxfVar) ? 4 : 2) | i;
        if (!uu5Var.Y(i3 & 1, (i3 & 3) != 2)) {
            uu5Var.b0();
        } else if (kxfVar instanceof ixf) {
            uu5Var.i0(-2011026976);
            E(ual.d0(R.string.chart_source, uu5Var), ((ixf) kxfVar).a, uu5Var, 0);
            uu5Var.r(false);
        } else if (kxfVar instanceof exf) {
            uu5Var.i0(-2011023880);
            String strD0 = ual.d0(R.string.info_type, uu5Var);
            int iOrdinal = ((exf) kxfVar).a.ordinal();
            if (iOrdinal == 0) {
                i2 = R.string.movies;
            } else if (iOrdinal == 1) {
                i2 = R.string.shows;
            } else {
                if (iOrdinal != 2) {
                    qp3.c();
                    return;
                }
                i2 = R.string.smart_list_media_both;
            }
            E(strD0, ual.d0(i2, uu5Var), uu5Var, 0);
            uu5Var.r(false);
        } else {
            boolean z = kxfVar instanceof jxf;
            int i4 = R.string.filter_genres;
            if (z) {
                uu5Var.i0(-2011020036);
                jxf jxfVar = (jxf) kxfVar;
                switch (jxfVar.a.ordinal()) {
                    case 0:
                        break;
                    case 1:
                        i4 = R.string.calendar_filter_year;
                        break;
                    case 2:
                        i4 = R.string.trakt_rating;
                        break;
                    case 3:
                        i4 = R.string.smart_list_imdb_rating;
                        break;
                    case 4:
                        i4 = R.string.calendar_filter_certifications;
                        break;
                    case 5:
                        i4 = R.string.filter_status;
                        break;
                    case 6:
                        i4 = R.string.calendar_filter_languages;
                        break;
                    case 7:
                        i4 = R.string.filter_countries;
                        break;
                    default:
                        qp3.c();
                        return;
                }
                G(ual.d0(i4, uu5Var), jxfVar, uu5Var, (i3 << 3) & 112);
                uu5Var.r(false);
            } else if (kxfVar instanceof gxf) {
                uu5Var.i0(-2011017089);
                gxf gxfVar = (gxf) kxfVar;
                switch (gxfVar.a.ordinal()) {
                    case 0:
                        break;
                    case 1:
                        i4 = R.string.calendar_filter_year;
                        break;
                    case 2:
                        i4 = R.string.trakt_rating;
                        break;
                    case 3:
                        i4 = R.string.smart_list_imdb_rating;
                        break;
                    case 4:
                        i4 = R.string.calendar_filter_certifications;
                        break;
                    case 5:
                        i4 = R.string.filter_status;
                        break;
                    case 6:
                        i4 = R.string.calendar_filter_languages;
                        break;
                    case 7:
                        i4 = R.string.filter_countries;
                        break;
                    default:
                        qp3.c();
                        return;
                }
                E(ual.d0(i4, uu5Var), gxfVar.b, uu5Var, 0);
                uu5Var.r(false);
            } else if (kxfVar instanceof hxf) {
                uu5Var.i0(-2011013549);
                E(ual.d0(R.string.info_runtime, uu5Var), ual.e0(R.string.smart_list_runtime_chip, new Object[]{((hxf) kxfVar).a}, uu5Var), uu5Var, 0);
                uu5Var.r(false);
            } else if (e77.i(kxfVar, cxf.a)) {
                uu5Var.i0(-2011008793);
                E(null, ual.d0(R.string.smart_list_hide_watched, uu5Var), uu5Var, 6);
                uu5Var.r(false);
            } else if (e77.i(kxfVar, dxf.a)) {
                uu5Var.i0(-2011005269);
                E(null, ual.d0(R.string.smart_list_hide_watchlisted, uu5Var), uu5Var, 6);
                uu5Var.r(false);
            } else {
                if (!e77.i(kxfVar, fxf.a)) {
                    throw q8k.g(-2011027817, uu5Var, false);
                }
                uu5Var.i0(-2011001721);
                E(null, ual.d0(R.string.smart_list_recipe_other, uu5Var), uu5Var, 6);
                uu5Var.r(false);
            }
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new f7e(kxfVar, i, b2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:112:0x040d  */
    /* JADX WARN: Code duplicated, block: B:119:0x04bf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:120:0x04c1  */
    /* JADX WARN: Code duplicated, block: B:123:0x04d5  */
    /* JADX WARN: Code duplicated, block: B:126:0x04ee  */
    /* JADX WARN: Code duplicated, block: B:81:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:96:0x0378  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v37 */
    public static final void s(k9c k9cVar, boolean z, boolean z2, et5 et5Var, et5 et5Var2, sr9 sr9Var, uu5 uu5Var, int i) {
        be0 be0Var;
        pg1 pg1Var;
        e00 e00Var;
        e00 e00Var2;
        za7 za7Var;
        ?? r10;
        uu5 uu5Var2;
        za7 za7Var2;
        cn2 cn2Var;
        long j;
        boolean zI;
        Object objT;
        boolean z3;
        uu5 uu5Var3 = uu5Var;
        d0e d0eVar = k9cVar.a;
        int i2 = k9cVar.b;
        int i3 = k9cVar.c;
        uu5Var3.k0(-1400481432);
        int i4 = i | (uu5Var3.i(k9cVar) ? 4 : 2) | (uu5Var3.h(z) ? 32 : 16) | (uu5Var3.h(z2) ? 256 : 128) | (uu5Var3.i(et5Var) ? 2048 : 1024) | (uu5Var3.i(et5Var2) ? 16384 : 8192) | (uu5Var3.g(sr9Var) ? 131072 : 65536);
        if (uu5Var3.Y(i4 & 1, (i4 & 74899) != 74898)) {
            zk4 zk4Var = sl8.a;
            cn2 cn2Var2 = ((pl8) uu5Var3.k(zk4Var)).a;
            long j2 = ((hc2) uu5Var3.k(p6h.g)).i;
            String strE0 = d0eVar.d;
            if (strE0 == null) {
                if (d0eVar.a == 0) {
                    strE0 = cg5.l(uu5Var3, 232357803, R.string.season_specials, uu5Var3, false);
                } else {
                    uu5Var3.i0(232412146);
                    strE0 = ual.e0(R.string.season_number_label, new Object[]{Integer.valueOf(d0eVar.a)}, uu5Var3);
                    uu5Var3.r(false);
                }
            }
            String str = strE0;
            String strM = cg5.m(str, ", ", ual.e0(R.string.show_progress_season_watched, new Object[]{Integer.valueOf(i2), Integer.valueOf(i3)}, uu5Var3));
            String strD0 = ual.d0(z ? R.string.show_progress_expanded : R.string.show_progress_collapsed, uu5Var3);
            String strE1 = ual.e0(R.string.show_progress_finish_named, new Object[]{str}, uu5Var3);
            zz zzVarB = b00.b(z ? 180.0f : 0.0f, ayc.e0(1.0f, 400.0f, null, 4), "chevron", null, uu5Var3, 3072, 20);
            sr9 sr9VarF = ttf.f(sr9Var, 1.0f);
            be0 be0Var2 = jn4.c;
            pg1 pg1Var2 = xe8.G;
            bo2 bo2VarA = zn2.a(be0Var2, pg1Var2, uu5Var3, 0);
            int iHashCode = Long.hashCode(uu5Var3.U);
            scb scbVarM = uu5Var3.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var3, sr9VarF);
            u03.d.getClass();
            uu5Var3.m0();
            boolean z4 = uu5Var3.T;
            za7 za7Var3 = ci7.l0;
            if (z4) {
                uu5Var3.l(za7Var3);
            } else {
                uu5Var3.w0();
            }
            e00 e00Var3 = akd.y;
            tl8.P(e00Var3, uu5Var3, bo2VarA);
            e00 e00Var4 = akd.x;
            tl8.P(e00Var4, uu5Var3, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var5 = akd.z;
            tl8.P(e00Var5, uu5Var3, numValueOf);
            tl8.K(uu5Var3);
            e00 e00Var6 = akd.w;
            tl8.P(e00Var6, uu5Var3, sr9VarF0);
            if (z2) {
                uu5Var3.i0(1701645751);
                za7Var = za7Var3;
                e00Var2 = e00Var4;
                be0Var = be0Var2;
                pg1Var = pg1Var2;
                e00Var = e00Var3;
                jz1.l(null, 0.5f, 0L, uu5Var3, 48, 5);
                uu5Var2 = uu5Var3;
                r10 = 0;
            } else {
                be0Var = be0Var2;
                pg1Var = pg1Var2;
                e00Var = e00Var3;
                uu5 uu5Var4 = uu5Var3;
                e00Var2 = e00Var4;
                za7Var = za7Var3;
                r10 = 0;
                uu5Var4.i0(1211446288);
                uu5Var2 = uu5Var4;
            }
            uu5Var2.r(r10);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarQ = ayc.q(ttf.f(pr9Var, 1.0f), false, ual.d0(z ? R.string.collapse : R.string.expand, uu5Var2), new hgd(r10), et5Var, 9);
            boolean zG = uu5Var2.g(strM) | uu5Var2.g(strD0);
            Object objT2 = uu5Var2.T();
            jy1 jy1Var = a13.a;
            if (zG || objT2 == jy1Var) {
                objT2 = new sq3(strM, strD0, (byte) 9);
                uu5Var2.t0(objT2);
            }
            sr9 sr9VarJ0 = leg.J0(a8e.b(sr9VarQ, false, (gt5) objT2), 0.0f, 0.0f, 0.0f, 8.0f, 7);
            bo2 bo2VarA2 = zn2.a(be0Var, pg1Var, uu5Var2, 0);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarJ0);
            uu5Var2.m0();
            if (uu5Var2.T) {
                za7Var2 = za7Var;
                uu5Var2.l(za7Var2);
            } else {
                za7Var2 = za7Var;
                uu5Var2.w0();
            }
            e00 e00Var7 = e00Var;
            tl8.P(e00Var7, uu5Var2, bo2VarA2);
            e00 e00Var8 = e00Var2;
            tl8.P(e00Var8, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var5, uu5Var2);
            tl8.P(e00Var6, uu5Var2, sr9VarF1);
            qg1 qg1Var = xe8.E;
            sr9 sr9VarJ = ttf.j(pr9Var, 48.0f, 0.0f, 2);
            ce0 ce0Var = jn4.a;
            xhd xhdVarA = uhd.a(ce0Var, qg1Var, uu5Var2, 48);
            int iHashCode3 = Long.hashCode(uu5Var2.U);
            scb scbVarM3 = uu5Var2.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var2, sr9VarJ);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var2);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var7, uu5Var2, xhdVarA);
            tl8.P(e00Var8, uu5Var2, scbVarM3);
            tb2.x(iHashCode3, uu5Var2, e00Var5, uu5Var2);
            tl8.P(e00Var6, uu5Var2, sr9VarF2);
            t5h t5hVar = ((pl8) uu5Var2.k(zk4Var)).b.h;
            po5 po5Var = po5.z;
            if (i3 <= 0) {
                cn2Var = cn2Var2;
                j = cn2Var.q;
            } else {
                int i5 = i3 - i2;
                if (i5 < 0) {
                    i5 = 0;
                }
                if (i5 == 0) {
                    cn2Var = cn2Var2;
                    j = cn2Var.s;
                } else {
                    cn2Var = cn2Var2;
                    j = cn2Var.q;
                }
            }
            long j3 = j;
            xj7 xj7Var = new xj7(1.0f, true);
            Object objT3 = uu5Var2.T();
            byte b2 = 14;
            if (objT3 == jy1Var) {
                objT3 = new rne(b2);
                uu5Var2.t0(objT3);
            }
            za7 za7Var4 = za7Var2;
            cn2 cn2Var3 = cn2Var;
            r4h.b(str, a8e.a(xj7Var, (gt5) objT3), j3, null, 0L, null, po5Var, 0L, null, null, 0L, 2, false, 1, 0, null, t5hVar, uu5Var, 1572864, 24960, 110520);
            uu5 uu5Var5 = uu5Var;
            if (z) {
                int i6 = i3 - i2;
                if (i6 < 0) {
                    i6 = 0;
                }
                if (i6 > 0) {
                    uu5Var5.i0(380262836);
                    sr9 sr9VarJ2 = ttf.j(pr9Var, 48.0f, 0.0f, 2);
                    boolean zG2 = uu5Var5.g(strE1);
                    Object objT4 = uu5Var5.T();
                    if (zG2 || objT4 == jy1Var) {
                        objT4 = new bj9(strE1, (byte) 28);
                        uu5Var5.t0(objT4);
                    }
                    rpe.y(et5Var2, a8e.b(sr9VarJ2, false, (gt5) objT4), false, null, null, null, ul8.N(1250599104, new zj0(j2, (byte) 4), uu5Var5), uu5Var, ((i4 >> 12) & 14) | 805306368, 508);
                    uu5Var5 = uu5Var;
                    uu5Var5.r(false);
                } else {
                    uu5Var5.i0(380683754);
                    uu5Var5.r(false);
                }
            } else {
                uu5Var5.i0(380683754);
                uu5Var5.r(false);
            }
            Object objT5 = uu5Var5.T();
            if (objT5 == jy1Var) {
                objT5 = new rne((byte) 15);
                uu5Var5.t0(objT5);
            }
            sr9 sr9VarA = a8e.a(pr9Var, (gt5) objT5);
            xhd xhdVarA2 = uhd.a(ce0Var, qg1Var, uu5Var5, 48);
            int iHashCode4 = Long.hashCode(uu5Var5.U);
            scb scbVarM4 = uu5Var5.m();
            sr9 sr9VarF3 = v7h.f0(uu5Var5, sr9VarA);
            uu5Var5.m0();
            if (uu5Var5.T) {
                uu5Var5.l(za7Var4);
            } else {
                uu5Var5.w0();
            }
            tl8.P(e00Var7, uu5Var5, xhdVarA2);
            tl8.P(e00Var8, uu5Var5, scbVarM4);
            tb2.x(iHashCode4, uu5Var5, e00Var5, uu5Var5);
            tl8.P(e00Var6, uu5Var5, sr9VarF3);
            if (i3 <= 0) {
                uu5Var5.i0(877140654);
                uu5Var5.r(false);
            } else {
                int i7 = i3 - i2;
                if (i7 < 0) {
                    i7 = 0;
                }
                if (i7 == 0) {
                    uu5Var5.i0(876808427);
                    uu5 uu5Var6 = uu5Var5;
                    rs6.a(ez1.t(), null, ttf.p(leg.J0(pr9Var, 0.0f, 0.0f, 4.0f, 0.0f, 11), 16.0f), j2, uu5Var6, 432, 0);
                    uu5Var5 = uu5Var6;
                    uu5Var5.r(false);
                } else {
                    uu5Var5.i0(877140654);
                    uu5Var5.r(false);
                }
            }
            r4h.b(i2 + "/" + i3, null, cn2Var3.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5h.a(((pl8) uu5Var5.k(zk4Var)).b.m, 0L, 0L, null, null, 0L, null, 0L, null, null, 0, 16777151), uu5Var, 0, 0, 131066);
            rs6.a(qt.A(), null, aab.n0(ttf.p(leg.J0(pr9Var, 4.0f, 0.0f, 0.0f, 0.0f, 14), 20.0f), ((Number) zzVarB.getValue()).floatValue()), cn2Var3.s, uu5Var, 48, 0);
            uu5Var3 = uu5Var;
            uu5Var3.r(true);
            uu5Var3.r(true);
            if (i3 > 0) {
                int i8 = i3 - i2;
                if (i8 < 0) {
                    i8 = 0;
                }
                if (i8 == 0) {
                    z3 = false;
                    uu5Var3.i0(-1853747418);
                } else if (i2 > 0) {
                    uu5Var3.i0(-198346473);
                    zI = uu5Var3.i(k9cVar);
                    objT = uu5Var3.T();
                    if (zI) {
                        objT = new qie(k9cVar, (byte) 5);
                        uu5Var3.t0(objT);
                    } else {
                        objT = new qie(k9cVar, (byte) 5);
                        uu5Var3.t0(objT);
                    }
                    a((et5) objT, 3.0f, null, uu5Var3, 48);
                    z3 = false;
                } else {
                    z3 = false;
                    uu5Var3.i0(-1853747418);
                }
            } else if (i2 > 0) {
                uu5Var3.i0(-198346473);
                zI = uu5Var3.i(k9cVar);
                objT = uu5Var3.T();
                if (zI || objT == jy1Var) {
                    objT = new qie(k9cVar, (byte) 5);
                    uu5Var3.t0(objT);
                }
                a((et5) objT, 3.0f, null, uu5Var3, 48);
                z3 = false;
            } else {
                z3 = false;
                uu5Var3.i0(-1853747418);
            }
            uu5Var3.r(z3);
            uu5Var3.r(true);
            uu5Var3.r(true);
        } else {
            uu5Var3.b0();
        }
        f0d f0dVarW = uu5Var3.w();
        if (f0dVarW != null) {
            f0dVarW.d = new vd(k9cVar, z, z2, et5Var, et5Var2, sr9Var, i);
        }
    }

    public static final void t(final String str, final w0f w0fVar, final List list, final int i, final int i2, final int i3, final boolean z, final yd9 yd9Var, final gt5 gt5Var, uu5 uu5Var, int i4) {
        str.getClass();
        w0fVar.getClass();
        list.getClass();
        gt5Var.getClass();
        uu5Var.k0(103613647);
        int i5 = i4 | (uu5Var.g(str) ? 4 : 2) | (uu5Var.g(w0fVar) ? 32 : 16) | (uu5Var.g(list) ? 256 : 128) | (uu5Var.e(i) ? 2048 : 1024) | (uu5Var.e(i2) ? 16384 : 8192) | (uu5Var.e(i3) ? 131072 : 65536) | (uu5Var.h(z) ? 1048576 : 524288) | (uu5Var.g(yd9Var) ? 8388608 : 4194304) | (uu5Var.i(gt5Var) ? 67108864 : 33554432);
        if (uu5Var.Y(i5 & 1, (38347923 & i5) != 38347922)) {
            boolean z2 = (i5 & 234881024) == 67108864;
            Object objT = uu5Var.T();
            if (z2 || objT == a13.a) {
                objT = new fxe(gt5Var, (byte) 19);
                uu5Var.t0(objT);
            }
            final et5 et5Var = (et5) objT;
            final float fR0 = ((w04) uu5Var.k(x13.e)).r0();
            qf2.a(et5Var, null, null, 0L, null, null, null, ul8.N(58804584, new vt5() { // from class: t0f
                @Override // defpackage.vt5
                public final Object g(Object obj, Object obj2, Object obj3) {
                    do2 do2Var = (do2) obj;
                    uu5 uu5Var2 = (uu5) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    do2Var.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= uu5Var2.g(do2Var) ? 4 : 2;
                    }
                    if (uu5Var2.Y(iIntValue & 1, (iIntValue & 19) != 18)) {
                        pr9 pr9Var = pr9.q;
                        sr9 sr9VarH0 = leg.H0(do2Var.b(1.0f, pr9Var, false), 20.0f, 0.0f, 2);
                        final float f2 = fR0;
                        final String str2 = str;
                        final int i6 = i;
                        final int i7 = i2;
                        final List list2 = list;
                        final w0f w0fVar2 = w0fVar;
                        final gt5 gt5Var2 = gt5Var;
                        final et5 et5Var2 = et5Var;
                        final yd9 yd9Var2 = yd9Var;
                        final boolean z3 = z;
                        qt.a(sr9VarH0, null, ul8.N(920284114, new vt5() { // from class: u0f
                            @Override // defpackage.vt5
                            public final Object g(Object obj4, Object obj5, Object obj6) {
                                ao1 ao1Var = (ao1) obj4;
                                uu5 uu5Var3 = (uu5) obj5;
                                int iIntValue2 = ((Integer) obj6).intValue();
                                ao1Var.getClass();
                                if ((iIntValue2 & 6) == 0) {
                                    iIntValue2 |= uu5Var3.g(ao1Var) ? 4 : 2;
                                }
                                if (uu5Var3.Y(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                    float fC = ao1Var.c();
                                    float f3 = f2;
                                    if (f3 < 1.0f) {
                                        f3 = 1.0f;
                                    }
                                    v56 v56Var = new v56(zsk.u((int) ((fC + 5.0f) / ((44.0f * f3) + 5.0f)), 1, 7));
                                    ee0 ee0Var = new ee0(5.0f, true, new ds());
                                    ee0 ee0Var2 = new ee0(5.0f, true, new ds());
                                    final String str3 = str2;
                                    boolean zG = uu5Var3.g(str3);
                                    final int i8 = i6;
                                    boolean zE = zG | uu5Var3.e(i8);
                                    final int i9 = i7;
                                    boolean zE2 = zE | uu5Var3.e(i9);
                                    final List list3 = list2;
                                    boolean zI = zE2 | uu5Var3.i(list3);
                                    final w0f w0fVar3 = w0fVar2;
                                    boolean zG2 = zI | uu5Var3.g(w0fVar3);
                                    final gt5 gt5Var3 = gt5Var2;
                                    boolean zG3 = zG2 | uu5Var3.g(gt5Var3);
                                    final et5 et5Var3 = et5Var2;
                                    boolean zG4 = zG3 | uu5Var3.g(et5Var3);
                                    final yd9 yd9Var3 = yd9Var2;
                                    boolean zI2 = zG4 | uu5Var3.i(yd9Var3);
                                    final boolean z4 = z3;
                                    boolean zH = zI2 | uu5Var3.h(z4);
                                    Object objT2 = uu5Var3.T();
                                    if (zH || objT2 == a13.a) {
                                        gt5 gt5Var4 = new gt5() { // from class: v0f
                                            @Override // defpackage.gt5
                                            public final Object j(Object obj7) {
                                                nk7 nk7Var = (nk7) obj7;
                                                nk7Var.getClass();
                                                final int i10 = i8;
                                                final int i11 = i9;
                                                final String str4 = str3;
                                                byte b2 = 1;
                                                z6e.T(nk7Var, "header", new cz2(-1472920417, true, new vt5() { // from class: p0f
                                                    @Override // defpackage.vt5
                                                    public final Object g(Object obj8, Object obj9, Object obj10) {
                                                        uu5 uu5Var4 = (uu5) obj9;
                                                        int iIntValue3 = ((Integer) obj10).intValue();
                                                        ((qk7) obj8).getClass();
                                                        if (uu5Var4.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                                            sr9 sr9VarJ0 = leg.J0(pr9.q, 0.0f, 0.0f, 0.0f, 12.0f, 7);
                                                            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var4, 0);
                                                            int iHashCode = Long.hashCode(uu5Var4.U);
                                                            scb scbVarM = uu5Var4.m();
                                                            sr9 sr9VarF0 = v7h.f0(uu5Var4, sr9VarJ0);
                                                            u03.d.getClass();
                                                            uu5Var4.m0();
                                                            if (uu5Var4.T) {
                                                                uu5Var4.l(ci7.l0);
                                                            } else {
                                                                uu5Var4.w0();
                                                            }
                                                            tl8.P(akd.y, uu5Var4, bo2VarA);
                                                            tl8.P(akd.x, uu5Var4, scbVarM);
                                                            tl8.P(akd.z, uu5Var4, Integer.valueOf(iHashCode));
                                                            tl8.K(uu5Var4);
                                                            tl8.P(akd.w, uu5Var4, sr9VarF0);
                                                            String str5 = str4;
                                                            int i12 = i10;
                                                            int i13 = i11;
                                                            z6e.j(str5, i12, i13, uu5Var4, 0);
                                                            boolean zE3 = uu5Var4.e(i12) | uu5Var4.e(i13);
                                                            Object objT3 = uu5Var4.T();
                                                            if (zE3 || objT3 == a13.a) {
                                                                objT3 = new qm5(i12, i13, (byte) 1);
                                                                uu5Var4.t0(objT3);
                                                            }
                                                            z6e.a((et5) objT3, 4.0f, null, uu5Var4, 48);
                                                            uu5Var4.r(true);
                                                        } else {
                                                            uu5Var4.b0();
                                                        }
                                                        return woi.a;
                                                    }
                                                }));
                                                List list4 = list3;
                                                Iterator it = list4.iterator();
                                                final int i12 = 0;
                                                while (true) {
                                                    boolean zHasNext = it.hasNext();
                                                    final gt5 gt5Var5 = gt5Var3;
                                                    if (!zHasNext) {
                                                        if (list4.isEmpty()) {
                                                            yd9 yd9Var4 = yd9Var3;
                                                            if (yd9Var4 != null) {
                                                                z6e.T(nk7Var, "error", new cz2(1666971570, true, new ixe(b2, gt5Var5, yd9Var4)));
                                                            } else if (z4) {
                                                                z6e.T(nk7Var, "loading", d77.e0);
                                                            }
                                                        }
                                                        return woi.a;
                                                    }
                                                    Object next = it.next();
                                                    int i13 = i12 + 1;
                                                    if (i12 < 0) {
                                                        bn1.b0();
                                                        throw null;
                                                    }
                                                    final k9c k9cVar = (k9c) next;
                                                    final int i14 = k9cVar.a.a;
                                                    w0f w0fVar4 = w0fVar3;
                                                    final boolean zContainsKey = w0fVar4.a.containsKey(Integer.valueOf(i14));
                                                    String strC = bjb.C(i14, "season-");
                                                    final et5 et5Var4 = et5Var3;
                                                    z6e.T(nk7Var, strC, new cz2(353310245, true, new vt5() { // from class: q0f
                                                        @Override // defpackage.vt5
                                                        public final Object g(Object obj8, Object obj9, Object obj10) {
                                                            qk7 qk7Var = (qk7) obj8;
                                                            uu5 uu5Var4 = (uu5) obj9;
                                                            int iIntValue3 = ((Integer) obj10).intValue();
                                                            qk7Var.getClass();
                                                            if ((iIntValue3 & 6) == 0) {
                                                                iIntValue3 |= uu5Var4.g(qk7Var) ? 4 : 2;
                                                            }
                                                            boolean z5 = true;
                                                            if (uu5Var4.Y(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                                                                if (i12 <= 0) {
                                                                    z5 = false;
                                                                }
                                                                gt5 gt5Var6 = gt5Var5;
                                                                boolean zG5 = uu5Var4.g(gt5Var6);
                                                                int i15 = i14;
                                                                boolean zE3 = zG5 | uu5Var4.e(i15);
                                                                Object objT3 = uu5Var4.T();
                                                                jy1 jy1Var = a13.a;
                                                                if (zE3 || objT3 == jy1Var) {
                                                                    objT3 = new pf(gt5Var6, i15, (byte) 17);
                                                                    uu5Var4.t0(objT3);
                                                                }
                                                                et5 et5Var5 = (et5) objT3;
                                                                et5 et5Var6 = et5Var4;
                                                                boolean zG6 = uu5Var4.g(et5Var6) | uu5Var4.g(gt5Var6) | uu5Var4.e(i15);
                                                                Object objT4 = uu5Var4.T();
                                                                if (zG6 || objT4 == jy1Var) {
                                                                    objT4 = new s0f(et5Var6, gt5Var6, i15, (byte) 0);
                                                                    uu5Var4.t0(objT4);
                                                                }
                                                                z6e.s(k9cVar, zContainsKey, z5, et5Var5, (et5) objT4, et9.a(qk7Var, true), uu5Var4, 0);
                                                            } else {
                                                                uu5Var4.b0();
                                                            }
                                                            return woi.a;
                                                        }
                                                    }));
                                                    if (zContainsKey) {
                                                        i9c i9cVar = (i9c) w0fVar4.a.get(Integer.valueOf(i14));
                                                        if (i9cVar == null || i9cVar.c) {
                                                            z6e.T(nk7Var, bjb.C(i14, "loading-"), d77.g0);
                                                        } else {
                                                            v2 v2Var = i9cVar.a;
                                                            nk7Var.t0(v2Var.b(), new pyd(new r0f(i14, (byte) 0), v2Var, (byte) 9), null, new pyd(new rne((byte) 12), v2Var, (byte) 10), new cz2(-1117249557, true, new zt0(v2Var, w0fVar4, gt5Var5, (byte) 11)));
                                                            z6e.T(nk7Var, bjb.C(i14, "end-"), d77.h0);
                                                        }
                                                    }
                                                    i12 = i13;
                                                }
                                            }
                                        };
                                        uu5Var3.t0(gt5Var4);
                                        objT2 = gt5Var4;
                                    }
                                    jn4.n(v56Var, null, null, null, ee0Var2, ee0Var, null, false, null, null, (gt5) objT2, uu5Var3, 1769472, 1950);
                                } else {
                                    uu5Var3.b0();
                                }
                                return woi.a;
                            }
                        }, uu5Var2), uu5Var2, 3072, 6);
                        euf eufVar = w0fVar2.d;
                        if (eufVar == null) {
                            uu5Var2.i0(-497192372);
                        } else {
                            uu5Var2.i0(-497192371);
                            z6e.v(eufVar, gt5Var2, uu5Var2, 0);
                        }
                        uu5Var2.r(false);
                        if (i3 > 0) {
                            uu5Var2.i0(-497100394);
                            boolean zG = uu5Var2.g(et5Var2) | uu5Var2.g(gt5Var2);
                            Object objT2 = uu5Var2.T();
                            if (zG || objT2 == a13.a) {
                                objT2 = new na0(et5Var2, gt5Var2);
                                uu5Var2.t0(objT2);
                            }
                            rpe.j((et5) objT2, ttf.j(leg.I0(20.0f, 12.0f, 20.0f, 20.0f, ttf.f(pr9Var, 1.0f)), 48.0f, 0.0f, 2), false, new z3g(24.0f, 24.0f, 24.0f, 24.0f), null, null, null, null, null, d77.f0, uu5Var2, 805306368, 500);
                            uu5Var2.r(false);
                        } else {
                            bvc.p(20.0f, -496442667, uu5Var2, uu5Var2, pr9Var);
                            uu5Var2.r(false);
                        }
                    } else {
                        uu5Var2.b0();
                    }
                    return woi.a;
                }
            }, uu5Var), uu5Var, 12582912, 126);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new qz1(str, w0fVar, list, i, i2, i3, z, yd9Var, gt5Var, i4);
        }
    }

    public static final void u(int i, long j, ut5 ut5Var, uu5 uu5Var, wtf wtfVar) {
        uu5Var.k0(-771692794);
        if ((((uu5Var.f(j) ? 4 : 2) | i | (uu5Var.g(wtfVar) ? 32 : 16) | (uu5Var.i(ut5Var) ? 256 : 128)) & 147) == 146 && uu5Var.G()) {
            uu5Var.b0();
        } else {
            ick.c(v13.a.a(new ff4(j)), ul8.N(-367769018, new etf(ut5Var, j, wtfVar), uu5Var), uu5Var, 56);
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new etf(j, wtfVar, ut5Var, i);
        }
    }

    public static final void v(euf eufVar, gt5 gt5Var, uu5 uu5Var, int i) {
        gt5 gt5Var2;
        String strV;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-503947079);
        int i2 = i | (uu5Var2.g(eufVar) ? 4 : 2) | (uu5Var2.i(gt5Var) ? 32 : 16);
        if (uu5Var2.Y(i2 & 1, (i2 & 19) != 18)) {
            long j = ((hc2) uu5Var2.k(p6h.g)).i;
            Integer num = eufVar.f;
            int i3 = eufVar.e;
            Integer num2 = eufVar.g;
            if (num == null || num2 == null) {
                uu5Var2.i0(2118571780);
                strV = ual.V(R.plurals.show_progress_skipped_count, i3, new Object[]{Integer.valueOf(i3)}, uu5Var2);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(2118484856);
                strV = ual.e0(R.string.show_progress_skipped_range, new Object[]{num, num2}, uu5Var2);
                uu5Var2.r(false);
            }
            String strD0 = ual.d0(i3 == 1 ? R.string.show_progress_mark_skipped_one : R.string.show_progress_mark_skipped, uu5Var2);
            qg1 qg1Var = xe8.E;
            sr9 sr9VarH = b3.h(16.0f, 16.0f, 16.0f, 16.0f, leg.J0(ttf.f(pr9.q, 1.0f), 20.0f, 12.0f, 20.0f, 0.0f, 8));
            zk4 zk4Var = sl8.a;
            sr9 sr9VarW = v76.w(sr9VarH, qf2.g(((pl8) uu5Var2.k(zk4Var)).a.r, uu5Var2), qt.e);
            hgd hgdVar = new hgd(0);
            int i4 = i2 & 112;
            boolean z = i4 == 32;
            Object objT = uu5Var2.T();
            jy1 jy1Var = a13.a;
            if (z || objT == jy1Var) {
                objT = new fxe(gt5Var, (byte) 21);
                uu5Var2.t0(objT);
            }
            sr9 sr9VarJ0 = leg.J0(ayc.q(sr9VarW, false, null, hgdVar, (et5) objT, 11), 16.0f, 0.0f, 0.0f, 0.0f, 14);
            xhd xhdVarA = uhd.a(jn4.a, qg1Var, uu5Var2, 48);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarJ0);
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
            z30 z30Var = new z30();
            z30Var.d(strV);
            z30Var.q.append(' ');
            int i5 = z30Var.i(new f2g(j, 0L, po5.z, (fo5) null, (io5) null, (gn5) null, (String) null, 0L, (ge1) null, (f4h) null, (pd8) null, 0L, (j0h) null, (wie) null, 65530));
            try {
                z30Var.d(strD0);
                z30Var.g(i5);
                r4h.c(z30Var.j(), leg.H0(new xj7(1.0f, true), 0.0f, 12.0f, 1), 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, null, ((pl8) uu5Var2.k(zk4Var)).b.k, uu5Var, 0, 0, 262140);
                uu5Var2 = uu5Var;
                boolean z2 = i4 == 32;
                Object objT2 = uu5Var2.T();
                if (z2 || objT2 == jy1Var) {
                    gt5Var2 = gt5Var;
                    objT2 = new fxe(gt5Var2, (byte) 22);
                    uu5Var2.t0(objT2);
                } else {
                    gt5Var2 = gt5Var;
                }
                ick.g((et5) objT2, null, false, null, null, null, d77.i0, uu5Var2, 1572864, 62);
                uu5Var2.r(true);
            } catch (Throwable th) {
                z30Var.g(i5);
                throw th;
            }
        } else {
            gt5Var2 = gt5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new nge(eufVar, gt5Var2, i, (byte) 9);
        }
    }

    public static final void w(axf axfVar, et5 et5Var, uu5 uu5Var, int i) {
        et5Var.getClass();
        uu5Var.k0(1492234054);
        int i2 = (uu5Var.i(axfVar) ? 4 : 2) | i;
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            qf2.a(et5Var, null, null, 0L, null, null, null, ul8.N(1111533471, new old(axfVar, (byte) 6), uu5Var), uu5Var, 12582918, 126);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new nge(axfVar, et5Var, i, (byte) 11);
        }
    }

    public static final void x(int i, uu5 uu5Var) {
        uu5Var.k0(-474920152);
        if (uu5Var.Y(i & 1, i != 0)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF0 = leg.F0(ttf.f(pr9Var, 1.0f), 16.0f);
            wa9 wa9VarC = tn1.c(xe8.y, false);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarF0);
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
            tl8.P(akd.w, uu5Var, sr9VarF1);
            r4c.a(ttf.p(pr9Var, 20.0f), 0L, 2.0f, 0L, 0, 0.0f, uu5Var, 384, 58);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new lnd(i, (byte) 20);
        }
    }

    public static final void y(kv6 kv6Var, boolean z, String str, sr9 sr9Var, uu5 uu5Var, int i) {
        int i2;
        int i3;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-2128920052);
        int i4 = i | (uu5Var2.i(kv6Var) ? 4 : 2) | (uu5Var2.h(z) ? 32 : 16) | (uu5Var2.g(str) ? 256 : 128);
        byte b2 = 1;
        if (uu5Var2.Y(i4 & 1, (i4 & 9363) != 9362)) {
            Object objT = uu5Var2.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = tb2.g(uu5Var2);
            }
            ea6 ea6Var = (ea6) objT;
            Object[] objArr = {kv6Var.b.toString()};
            Object objT2 = uu5Var2.T();
            if (objT2 == jy1Var) {
                objT2 = new anf((byte) 13);
                uu5Var2.t0(objT2);
            }
            e4a e4aVar = (e4a) bf3.W(objArr, (et5) objT2, uu5Var2, 48);
            boolean z2 = z && !((Boolean) e4aVar.getValue()).booleanValue();
            a3g a3gVar = (a3g) uu5Var2.k(zc8.a);
            long j = ((pl8) uu5Var2.k(sl8.a)).a.r;
            boolean z3 = ((hc2) uu5Var2.k(p6h.g)).m;
            boolean zF = uu5Var2.f(j) | uu5Var2.h(z3);
            Object objT3 = uu5Var2.T();
            if (zF || objT3 == jy1Var) {
                boolean z4 = g86.a;
                objT3 = a86.a(new c86(b2, j, z3));
                uu5Var2.t0(objT3);
            }
            y76 y76Var = (y76) objT3;
            if (a3gVar.e) {
                i2 = 1125713803;
                i3 = R.string.spoiler_hidden_content_description;
            } else {
                i2 = 1125794124;
                i3 = R.string.spoiler_hidden_simple_description;
            }
            String strL = cg5.l(uu5Var2, i2, i3, uu5Var2, false);
            String strD0 = ual.d0(R.string.spoiler_tap_to_reveal_hint, uu5Var2);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9Var);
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
            uu5Var2.i0(1366173455);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarK = ttf.d(pr9Var, 1.0f).K(z ? d26.B(pr9Var, ea6Var, 0.0f, 6) : pr9Var);
            if (z2) {
                uu5Var2.i0(-1571823672);
                Object objT4 = uu5Var2.T();
                if (objT4 == jy1Var) {
                    objT4 = new k0g((byte) 4);
                    uu5Var2.t0(objT4);
                }
                sr9VarK = a8e.a(sr9VarK, (gt5) objT4);
            } else {
                uu5Var2.i0(-1571822765);
            }
            uu5Var2.r(false);
            uu5Var2.r(false);
            qgl.a(kv6Var, str, sr9VarK, s73.a, uu5Var2, (i4 & 14) | ((i4 >> 3) & 112) | 1572864, 1976);
            sr9 sr9VarB = yn1.a.b(pr9Var);
            wr4 wr4VarF = qr4.f(ayc.o0(0, 0, null, 6), 0.0f, 2);
            h15 h15VarG = qr4.g(ayc.o0(300, 0, null, 6), 0.0f, 2);
            cz2 cz2VarN = ul8.N(-624644118, new v2g(ea6Var, y76Var, a3gVar, strL, strD0, e4aVar, (byte) 0), uu5Var2);
            uu5Var2 = uu5Var2;
            ul8.d(z2, sr9VarB, wr4VarF, h15VarG, null, cz2VarN, uu5Var2, 196992, 16);
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new s9((Object) kv6Var, z, (Object) str, (Object) sr9Var, i, (byte) 25);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void z(et5 et5Var, dcg dcgVar, uu5 uu5Var, int i) {
        dcg dcgVar2;
        dcg dcgVar3;
        boolean z;
        uu5 uu5Var2 = uu5Var;
        et5Var.getClass();
        uu5Var2.k0(-562356709);
        int i2 = (uu5Var2.i(et5Var) ? 4 : 2) | i | 16;
        byte b2 = 0;
        if (uu5Var2.Y(i2 & 1, (i2 & 19) != 18)) {
            uu5Var2.d0();
            if ((i & 1) == 0 || uu5Var2.D()) {
                wzi wziVarA = zl9.a(uu5Var2);
                dcgVar3 = (dcg) d26.R(r1d.a(dcg.class), wziVarA, null, (szi) uu5Var2.k(zl9.a), v76.I(wziVarA), uu5Var2);
            } else {
                uu5Var2.b0();
                dcgVar3 = dcgVar;
            }
            uu5Var2.s();
            e4a e4aVarB = zsk.B(dcgVar3.e, uu5Var2);
            ml7 ml7VarA = pl7.a(0, 3, uu5Var2);
            Object objT = uu5Var2.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = tl8.B(Boolean.FALSE);
                uu5Var2.t0(objT);
            }
            e4a e4aVar = (e4a) objT;
            Boolean boolValueOf = Boolean.valueOf(!((ccg) e4aVarB.getValue()).e.isEmpty());
            boolean zG = uu5Var2.g(e4aVarB) | uu5Var2.g(ml7VarA);
            Object objT2 = uu5Var2.T();
            if (zG || objT2 == jy1Var) {
                rzd rzdVar = new rzd((Object) ml7VarA, (Object) e4aVarB, (Object) e4aVar, (ja3) null, (byte) 22);
                uu5Var2.t0(rzdVar);
                objT2 = rzdVar;
            }
            jn4.h((ut5) objT2, uu5Var2, boolValueOf);
            dcgVar2 = dcgVar3;
            m26.b(n86.q(uu5Var2), ml7VarA, ul8.N(-1639276403, new ybg(et5Var, dcgVar3, e4aVarB, b2), uu5Var2), v76.w(ttf.d(pr9.q, 1.0f), ((pl8) uu5Var2.k(sl8.a)).a.n, qt.e), ul8.N(-1070649689, new og0(dcgVar2, ml7VarA, e4aVarB, e4aVar), uu5Var2), uu5Var2, 24960);
            if (((ccg) e4aVarB.getValue()).i) {
                uu5Var2.i0(1505092049);
                List list = ((ccg) e4aVarB.getValue()).j;
                String str = ((ccg) e4aVarB.getValue()).a;
                boolean zI = uu5Var2.i(dcgVar2);
                Object objT3 = uu5Var2.T();
                if (zI || objT3 == jy1Var) {
                    objT3 = new tof((Object) dcgVar2, (byte) 6);
                    uu5Var2.t0(objT3);
                }
                gt5 gt5Var = (gt5) objT3;
                boolean zI2 = uu5Var2.i(dcgVar2);
                Object objT4 = uu5Var2.T();
                if (zI2 || objT4 == jy1Var) {
                    z = false;
                    objT4 = new zbg(dcgVar2, 0 == true ? 1 : 0);
                    uu5Var2.t0(objT4);
                } else {
                    z = false;
                }
                dbb.l(list, str, gt5Var, (et5) objT4, uu5Var, 0);
                uu5Var2 = uu5Var;
                uu5Var2.r(z);
            } else {
                uu5Var2.i0(1505359207);
                uu5Var2.r(false);
            }
        } else {
            uu5Var2.b0();
            dcgVar2 = dcgVar;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new nge(et5Var, dcgVar2, i);
        }
    }
}
