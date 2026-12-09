package defpackage;

import android.content.Context;
import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zt0 implements wt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ List u;
    public final /* synthetic */ Object v;

    public /* synthetic */ zt0(List list, gt5 gt5Var, Object obj, byte b) {
        this.q = b;
        this.u = list;
        this.t = gt5Var;
        this.v = obj;
    }

    private final Object a(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        long jG;
        po5 po5Var;
        long j;
        qk7 qk7Var = (qk7) obj;
        int iIntValue = ((Number) obj2).intValue();
        uu5 uu5Var = (uu5) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        ut5 ut5Var = (ut5) this.t;
        if ((iIntValue2 & 6) == 0) {
            i = (uu5Var.g(qk7Var) ? 4 : 2) | iIntValue2;
        } else {
            i = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i |= uu5Var.e(iIntValue) ? 32 : 16;
        }
        if (uu5Var.Y(i & 1, (i & 147) != 146)) {
            w9h w9hVar = (w9h) this.u.get(iIntValue);
            uu5Var.i0(1325071606);
            gu3 gu3Var = gu3.a;
            String strA = x7g.a(gu3.i(w9hVar.b, false));
            boolean zEquals = w9hVar.equals((w9h) this.v);
            sr9 sr9VarG = b3.g(8.0f, 8.0f, 8.0f, 8.0f, pr9.q);
            if (zEquals) {
                uu5Var.i0(1325394377);
                jG = ((hc2) uu5Var.k(p6h.g)).j;
                uu5Var.r(false);
            } else {
                uu5Var.i0(1325515494);
                jG = qf2.g(wl2.c(0.5f, ((pl8) uu5Var.k(sl8.a)).a.r), uu5Var);
                uu5Var.r(false);
            }
            sr9 sr9VarW = v76.w(sr9VarG, jG, qt.e);
            boolean zG = uu5Var.g(ut5Var) | uu5Var.i(w9hVar);
            Object objT = uu5Var.T();
            if (zG || objT == a13.a) {
                objT = new rkc(ut5Var, w9hVar, (byte) 12);
                uu5Var.t0(objT);
            }
            sr9 sr9VarH0 = leg.H0(ayc.q(sr9VarW, false, null, null, (et5) objT, 15), 0.0f, 12.0f, 1);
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
            zk4 zk4Var = sl8.a;
            t5h t5hVar = ((pl8) uu5Var.k(zk4Var)).b.k;
            if (zEquals) {
                po5Var = po5.A;
                uu5Var.i0(1406192789);
                j = ((hc2) uu5Var.k(p6h.g)).k;
                uu5Var.r(false);
            } else {
                po5Var = po5.x;
                uu5Var.i0(1406306807);
                j = ((pl8) uu5Var.k(zk4Var)).a.q;
                uu5Var.r(false);
            }
            r4h.b(strA, null, j, null, 0L, null, po5Var, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var, 0, 0, 131002);
            uu5Var.r(true);
            uu5Var.r(false);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v9 */
    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        ?? r13;
        int i;
        long jG;
        long j;
        po5 po5Var;
        byte b = this.q;
        za7 za7Var = ci7.l0;
        pr9 pr9Var = pr9.q;
        Object obj5 = a13.a;
        woi woiVar = woi.a;
        List list = this.u;
        Object obj6 = this.t;
        Object obj7 = this.v;
        switch (b) {
            case 0:
                rl7 rl7Var = (rl7) obj;
                int iIntValue = ((Number) obj2).intValue();
                uu5 uu5Var = (uu5) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                gt5 gt5Var = (gt5) obj6;
                bu0 bu0Var = (bu0) obj7;
                int i2 = (iIntValue2 & 6) == 0 ? (uu5Var.g(rl7Var) ? 4 : 2) | iIntValue2 : iIntValue2;
                if ((iIntValue2 & 48) == 0) {
                    i2 |= uu5Var.e(iIntValue) ? 32 : 16;
                }
                if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
                    int iIntValue3 = ((Number) list.get(iIntValue)).intValue();
                    uu5Var.i0(1069505400);
                    bu0 bu0VarA = bu0.a((bu0) obj7, iIntValue3, 0, 0, 0, false, 61);
                    int iIntValue4 = ((Number) jk8.R(Integer.valueOf(iIntValue3), au0.a)).intValue();
                    boolean z = bu0Var.b == iIntValue3;
                    boolean zG = uu5Var.g(gt5Var) | uu5Var.i(bu0Var) | uu5Var.e(iIntValue3);
                    Object objT = uu5Var.T();
                    if (zG || objT == obj5) {
                        objT = new yt0(gt5Var, bu0Var, iIntValue3);
                        uu5Var.t0(objT);
                    }
                    au0.e(bu0VarA, iIntValue4, z, (et5) objT, uu5Var, 0);
                    uu5Var.r(false);
                } else {
                    uu5Var.b0();
                }
                return woiVar;
            case 1:
                qk7 qk7Var = (qk7) obj;
                int iIntValue5 = ((Number) obj2).intValue();
                uu5 uu5Var2 = (uu5) obj3;
                int iIntValue6 = ((Number) obj4).intValue();
                gt5 gt5Var2 = (gt5) obj7;
                gt5 gt5Var3 = (gt5) obj6;
                int i3 = (iIntValue6 & 6) == 0 ? (uu5Var2.g(qk7Var) ? 4 : 2) | iIntValue6 : iIntValue6;
                if ((iIntValue6 & 48) == 0) {
                    i3 |= uu5Var2.e(iIntValue5) ? 32 : 16;
                }
                if (uu5Var2.Y(i3 & 1, (i3 & 147) != 146)) {
                    ah3 ah3Var = (ah3) ((v2) list).get(iIntValue5);
                    uu5Var2.i0(-1138177765);
                    boolean zG2 = uu5Var2.g(gt5Var3) | uu5Var2.g(ah3Var);
                    Object objT2 = uu5Var2.T();
                    if (zG2 || objT2 == obj5) {
                        objT2 = new n12(gt5Var3, ah3Var, (byte) 0);
                        uu5Var2.t0(objT2);
                    }
                    et5 et5Var = (et5) objT2;
                    boolean zG3 = uu5Var2.g(gt5Var2) | uu5Var2.g(ah3Var);
                    Object objT3 = uu5Var2.T();
                    if (zG3 || objT3 == obj5) {
                        objT3 = new n12(gt5Var2, ah3Var, (byte) 1);
                        uu5Var2.t0(objT3);
                    }
                    cz1.D(ah3Var, et5Var, (et5) objT3, uu5Var2, 0);
                    uu5Var2.r(false);
                } else {
                    uu5Var2.b0();
                }
                return woiVar;
            case 2:
                qk7 qk7Var2 = (qk7) obj;
                int iIntValue7 = ((Number) obj2).intValue();
                uu5 uu5Var3 = (uu5) obj3;
                int iIntValue8 = ((Number) obj4).intValue();
                int i4 = (iIntValue8 & 6) == 0 ? (uu5Var3.g(qk7Var2) ? 4 : 2) | iIntValue8 : iIntValue8;
                if ((iIntValue8 & 48) == 0) {
                    i4 |= uu5Var3.e(iIntValue7) ? 32 : 16;
                }
                if (uu5Var3.Y(i4 & 1, (i4 & 147) != 146)) {
                    Object obj8 = list.get(iIntValue7);
                    uu5Var3.i0(638979036);
                    ((cz2) obj7).o(qk7Var2, Integer.valueOf(iIntValue7), obj8, ((gt5) obj6).j(Integer.valueOf(iIntValue7)), uu5Var3, Integer.valueOf(i4 & 126));
                    uu5Var3.r(false);
                } else {
                    uu5Var3.b0();
                }
                return woiVar;
            case 3:
                rl7 rl7Var2 = (rl7) obj;
                int iIntValue9 = ((Number) obj2).intValue();
                uu5 uu5Var4 = (uu5) obj3;
                int iIntValue10 = ((Number) obj4).intValue();
                vt5 vt5Var = (vt5) obj6;
                dw6 dw6Var = (dw6) obj7;
                int i5 = (iIntValue10 & 6) == 0 ? (uu5Var4.g(rl7Var2) ? 4 : 2) | iIntValue10 : iIntValue10;
                if ((iIntValue10 & 48) == 0) {
                    i5 |= uu5Var4.e(iIntValue9) ? 32 : 16;
                }
                if (uu5Var4.Y(i5 & 1, (i5 & 147) != 146)) {
                    ejh ejhVar = (ejh) list.get(iIntValue9);
                    uu5Var4.i0(203465490);
                    boolean zG4 = uu5Var4.g(vt5Var) | uu5Var4.e(dw6Var.ordinal()) | ((((i5 & 112) ^ 48) > 32 && uu5Var4.e(iIntValue9)) || (i5 & 48) == 32) | uu5Var4.i(ejhVar);
                    Object objT4 = uu5Var4.T();
                    if (zG4 || objT4 == obj5) {
                        objT4 = new pw6(vt5Var, iIntValue9, dw6Var, ejhVar, (byte) 0);
                        uu5Var4.t0(objT4);
                    }
                    lt4.k(ejhVar, dw6Var, (et5) objT4, uu5Var4, 0);
                    uu5Var4.r(false);
                } else {
                    uu5Var4.b0();
                }
                return woiVar;
            case 4:
                rl7 rl7Var3 = (rl7) obj;
                int iIntValue11 = ((Number) obj2).intValue();
                uu5 uu5Var5 = (uu5) obj3;
                int iIntValue12 = ((Number) obj4).intValue();
                Context context = (Context) obj6;
                String str = (String) obj7;
                int i6 = (iIntValue12 & 6) == 0 ? (uu5Var5.g(rl7Var3) ? 4 : 2) | iIntValue12 : iIntValue12;
                if ((iIntValue12 & 48) == 0) {
                    i6 |= uu5Var5.e(iIntValue11) ? 32 : 16;
                }
                if (uu5Var5.Y(i6 & 1, (i6 & 147) != 146)) {
                    b3j b3jVar = (b3j) list.get(iIntValue11);
                    uu5Var5.i0(-1240005753);
                    boolean zG5 = uu5Var5.g(str) | uu5Var5.i(context);
                    Object objT5 = uu5Var5.T();
                    if (zG5 || objT5 == obj5) {
                        objT5 = new zh(str, context, (byte) 20);
                        uu5Var5.t0(objT5);
                    }
                    wj7.p(b3jVar, (et5) objT5, uu5Var5, 0);
                    uu5Var5.r(false);
                } else {
                    uu5Var5.b0();
                }
                return woiVar;
            case 5:
                rl7 rl7Var4 = (rl7) obj;
                int iIntValue13 = ((Number) obj2).intValue();
                uu5 uu5Var6 = (uu5) obj3;
                int iIntValue14 = ((Number) obj4).intValue();
                gt5 gt5Var4 = (gt5) obj6;
                int i7 = (iIntValue14 & 6) == 0 ? (uu5Var6.g(rl7Var4) ? 4 : 2) | iIntValue14 : iIntValue14;
                if ((iIntValue14 & 48) == 0) {
                    i7 |= uu5Var6.e(iIntValue13) ? 32 : 16;
                }
                if (uu5Var6.Y(i7 & 1, (i7 & 147) != 146)) {
                    nx4 nx4Var = (nx4) list.get(iIntValue13);
                    uu5Var6.i0(-1684764755);
                    Integer num = (Integer) obj7;
                    boolean z2 = num != null && nx4Var.a == num.intValue();
                    boolean zG6 = uu5Var6.g(gt5Var4) | uu5Var6.i(nx4Var);
                    Object objT6 = uu5Var6.T();
                    if (zG6 || objT6 == obj5) {
                        r13 = 0;
                        objT6 = new v7a(gt5Var4, nx4Var, (byte) 0);
                        uu5Var6.t0(objT6);
                    } else {
                        r13 = 0;
                    }
                    uh7.c(nx4Var, z2, (et5) objT6, uu5Var6, r13);
                    uu5Var6.r(r13);
                } else {
                    uu5Var6.b0();
                }
                return woiVar;
            case 6:
                rl7 rl7Var5 = (rl7) obj;
                int iIntValue15 = ((Number) obj2).intValue();
                uu5 uu5Var7 = (uu5) obj3;
                int iIntValue16 = ((Number) obj4).intValue();
                gt5 gt5Var5 = (gt5) obj6;
                int i8 = (iIntValue16 & 6) == 0 ? (uu5Var7.g(rl7Var5) ? 4 : 2) | iIntValue16 : iIntValue16;
                if ((iIntValue16 & 48) == 0) {
                    i8 |= uu5Var7.e(iIntValue15) ? 32 : 16;
                }
                if (uu5Var7.Y(i8 & 1, (i8 & 147) != 146)) {
                    qh9 qh9Var = (qh9) list.get(iIntValue15);
                    uu5Var7.i0(-839884717);
                    Integer num2 = qh9Var.d;
                    boolean z3 = num2 != null && num2.equals(((ll8) obj7).a.e);
                    boolean zG7 = uu5Var7.g(gt5Var5) | uu5Var7.i(qh9Var);
                    Object objT7 = uu5Var7.T();
                    if (zG7 || objT7 == obj5) {
                        objT7 = new kz9(gt5Var5, qh9Var, (byte) 2);
                        uu5Var7.t0(objT7);
                    }
                    uh7.p(qh9Var, z3, (et5) objT7, uu5Var7, 0);
                    uu5Var7.r(false);
                } else {
                    uu5Var7.b0();
                }
                return woiVar;
            case 7:
                rl7 rl7Var6 = (rl7) obj;
                int iIntValue17 = ((Number) obj2).intValue();
                uu5 uu5Var8 = (uu5) obj3;
                int iIntValue18 = ((Number) obj4).intValue();
                gt5 gt5Var6 = (gt5) obj6;
                int i9 = (iIntValue18 & 6) == 0 ? (uu5Var8.g(rl7Var6) ? 4 : 2) | iIntValue18 : iIntValue18;
                if ((iIntValue18 & 48) == 0) {
                    i9 |= uu5Var8.e(iIntValue17) ? 32 : 16;
                }
                if (uu5Var8.Y(i9 & 1, (i9 & 147) != 146)) {
                    an5 an5Var = (an5) list.get(iIntValue17);
                    uu5Var8.i0(-430062378);
                    String strL = an5Var.b;
                    if (strL == null) {
                        i = 0;
                        strL = cg5.l(uu5Var8, 1094507071, R.string.followed_people_unresolved, uu5Var8, false);
                    } else {
                        i = 0;
                        uu5Var8.i0(1094504994);
                        uu5Var8.r(false);
                    }
                    String string = an5Var.d;
                    if (string == null) {
                        string = null;
                    } else if (string.length() > 0) {
                        StringBuilder sb = new StringBuilder();
                        String strValueOf = String.valueOf(string.charAt(i));
                        strValueOf.getClass();
                        String upperCase = strValueOf.toUpperCase(Locale.ROOT);
                        upperCase.getClass();
                        sb.append((Object) upperCase);
                        sb.append(string.substring(1));
                        string = sb.toString();
                    }
                    String str2 = string;
                    String str3 = an5Var.c;
                    boolean zG8 = uu5Var8.g(gt5Var6) | uu5Var8.g(an5Var);
                    Object objT8 = uu5Var8.T();
                    if (zG8 || objT8 == obj5) {
                        objT8 = new sm5(gt5Var6, an5Var, (byte) 1);
                        uu5Var8.t0(objT8);
                    }
                    et5 et5Var2 = (et5) objT8;
                    boolean zG9 = uu5Var8.g(strL) | uu5Var8.g(an5Var);
                    Object objT9 = uu5Var8.T();
                    if (zG9 || objT9 == obj5) {
                        objT9 = new tm5(strL, an5Var, (e4a) obj7);
                        uu5Var8.t0(objT9);
                    }
                    ry1.a(strL, str2, str3, et5Var2, (et5) objT9, null, Integer.valueOf(an5Var.a), uu5Var8, 0, 32);
                    uu5Var8.r(false);
                } else {
                    uu5Var8.b0();
                }
                return woiVar;
            case 8:
                rl7 rl7Var7 = (rl7) obj;
                int iIntValue19 = ((Number) obj2).intValue();
                uu5 uu5Var9 = (uu5) obj3;
                int iIntValue20 = ((Number) obj4).intValue();
                l8a l8aVar = (l8a) obj7;
                int i10 = (iIntValue20 & 6) == 0 ? (uu5Var9.g(rl7Var7) ? 4 : 2) | iIntValue20 : iIntValue20;
                if ((iIntValue20 & 48) == 0) {
                    i10 |= uu5Var9.e(iIntValue19) ? 32 : 16;
                }
                if (uu5Var9.Y(i10 & 1, (i10 & 147) != 146)) {
                    uv4 uv4Var = (uv4) list.get(iIntValue19);
                    uu5Var9.i0(1146567445);
                    wv0 wv0Var = l8aVar.g;
                    String str4 = (String) obj6;
                    boolean zI = uu5Var9.i(l8aVar) | ((((i10 & 112) ^ 48) > 32 && uu5Var9.e(iIntValue19)) || (i10 & 48) == 32);
                    Object objT10 = uu5Var9.T();
                    if (zI || objT10 == obj5) {
                        objT10 = new vib(l8aVar, iIntValue19);
                        uu5Var9.t0(objT10);
                    }
                    vbb.y(uv4Var, wv0Var, str4, (et5) objT10, uu5Var9, 0);
                    uu5Var9.r(false);
                } else {
                    uu5Var9.b0();
                }
                return woiVar;
            case 9:
                rl7 rl7Var8 = (rl7) obj;
                int iIntValue21 = ((Number) obj2).intValue();
                uu5 uu5Var10 = (uu5) obj3;
                int iIntValue22 = ((Number) obj4).intValue();
                gt5 gt5Var7 = (gt5) obj6;
                int i11 = (iIntValue22 & 6) == 0 ? (uu5Var10.g(rl7Var8) ? 4 : 2) | iIntValue22 : iIntValue22;
                if ((iIntValue22 & 48) == 0) {
                    i11 |= uu5Var10.e(iIntValue21) ? 32 : 16;
                }
                if (uu5Var10.Y(i11 & 1, (i11 & 147) != 146)) {
                    ka4 ka4Var = (ka4) list.get(iIntValue21);
                    uu5Var10.i0(-1999816141);
                    String str5 = ka4Var.c;
                    List list2 = (List) ((Map) obj7).get(ka4Var.a);
                    if (list2 == null) {
                        list2 = mp4.q;
                    }
                    qw7 qw7Var = new qw7(str5, list2, e77.i(ka4Var.e, "private"), null, ez1.H(ka4Var.f, 0, uu5Var10), null, null, 0, null, null, 2004);
                    boolean zG10 = uu5Var10.g(gt5Var7) | uu5Var10.i(ka4Var);
                    Object objT11 = uu5Var10.T();
                    if (zG10 || objT11 == obj5) {
                        objT11 = new vt7(gt5Var7, ka4Var, (byte) 1);
                        uu5Var10.t0(objT11);
                    }
                    yg7.e(392, 8, (et5) objT11, null, uu5Var10, qw7Var, ttf.t(pr9Var, 160.0f));
                    uu5Var10.r(false);
                } else {
                    uu5Var10.b0();
                }
                return woiVar;
            case 10:
                e00 e00Var = akd.w;
                e00 e00Var2 = akd.z;
                e00 e00Var3 = akd.x;
                e00 e00Var4 = akd.y;
                rl7 rl7Var9 = (rl7) obj;
                int iIntValue23 = ((Number) obj2).intValue();
                uu5 uu5Var11 = (uu5) obj3;
                int iIntValue24 = ((Number) obj4).intValue();
                gt5 gt5Var8 = (gt5) obj6;
                int i12 = (iIntValue24 & 6) == 0 ? iIntValue24 | (uu5Var11.g(rl7Var9) ? 4 : 2) : iIntValue24;
                if ((iIntValue24 & 48) == 0) {
                    i12 |= uu5Var11.e(iIntValue23) ? 32 : 16;
                }
                int i13 = i12;
                if (!uu5Var11.Y(i13 & 1, (i13 & 147) != 146)) {
                    uu5Var11.b0();
                    return woiVar;
                }
                List list3 = (List) ((ArrayList) list).get(iIntValue23);
                uu5Var11.i0(-2085049772);
                sr9 sr9VarJ0 = leg.J0(pr9.q, 0.0f, 0.0f, 0.0f, 8.0f, 7);
                xhd xhdVarA = uhd.a(new ee0(8.0f, true, new ds()), xe8.D, uu5Var11, 6);
                int iHashCode = Long.hashCode(uu5Var11.U);
                scb scbVarM = uu5Var11.m();
                sr9 sr9VarF0 = v7h.f0(uu5Var11, sr9VarJ0);
                u03.d.getClass();
                uu5Var11.m0();
                if (uu5Var11.T) {
                    uu5Var11.l(za7Var);
                } else {
                    uu5Var11.w0();
                }
                tl8.P(e00Var4, uu5Var11, xhdVarA);
                tl8.P(e00Var3, uu5Var11, scbVarM);
                tb2.x(iHashCode, uu5Var11, e00Var2, uu5Var11);
                Iterator itP = b3.p(uu5Var11, sr9VarF0, e00Var, -60644102, list3);
                while (true) {
                    if (!itP.hasNext()) {
                        woi woiVar2 = woiVar;
                        uu5Var11.r(false);
                        uu5Var11.i0(-60616548);
                        int size = 4 - list3.size();
                        for (int i14 = 0; i14 < size; i14++) {
                            if (1.0f <= 0.0d) {
                                h17.a("invalid weight; must be greater than zero");
                            }
                            ayc.k(uu5Var11, new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true));
                        }
                        lra.x(uu5Var11, false, true, false);
                        return woiVar2;
                    }
                    rgc rgcVar = (rgc) itP.next();
                    woi woiVar3 = woiVar;
                    List list4 = list3;
                    if (1.0f <= 0.0d) {
                        h17.a("invalid weight; must be greater than zero");
                    }
                    xj7 xj7Var = new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                    wa9 wa9VarC = tn1.c(xe8.u, false);
                    int iHashCode2 = Long.hashCode(uu5Var11.U);
                    scb scbVarM2 = uu5Var11.m();
                    sr9 sr9VarF1 = v7h.f0(uu5Var11, xj7Var);
                    u03.d.getClass();
                    uu5Var11.m0();
                    if (uu5Var11.T) {
                        uu5Var11.l(za7Var);
                    } else {
                        uu5Var11.w0();
                    }
                    tl8.P(e00Var4, uu5Var11, wa9VarC);
                    tl8.P(e00Var3, uu5Var11, scbVarM2);
                    tb2.x(iHashCode2, uu5Var11, e00Var2, uu5Var11);
                    tl8.P(e00Var, uu5Var11, sr9VarF1);
                    qgc qgcVar = new qgc(rgcVar.b, rgcVar.a, p7b.f0(rgcVar.c));
                    boolean zContains = ((deb) obj7).contains(Integer.valueOf(rgcVar.b));
                    boolean zG11 = uu5Var11.g(gt5Var8) | uu5Var11.i(rgcVar);
                    Object objT12 = uu5Var11.T();
                    if (zG11 || objT12 == obj5) {
                        objT12 = new zh(gt5Var8, rgcVar, (byte) 27);
                        uu5Var11.t0(objT12);
                    }
                    q7b.h(qgcVar, zContains, (et5) objT12, uu5Var11, 0);
                    uu5Var11.r(true);
                    list3 = list4;
                    woiVar = woiVar3;
                }
                break;
            case 11:
                qk7 qk7Var3 = (qk7) obj;
                int iIntValue25 = ((Number) obj2).intValue();
                uu5 uu5Var12 = (uu5) obj3;
                int iIntValue26 = ((Number) obj4).intValue();
                gt5 gt5Var9 = (gt5) obj6;
                int i15 = (iIntValue26 & 6) == 0 ? (uu5Var12.g(qk7Var3) ? 4 : 2) | iIntValue26 : iIntValue26;
                if ((iIntValue26 & 48) == 0) {
                    i15 |= uu5Var12.e(iIntValue25) ? 32 : 16;
                }
                if (uu5Var12.Y(i15 & 1, (i15 & 147) != 146)) {
                    nx4 nx4Var2 = (nx4) ((v2) list).get(iIntValue25);
                    uu5Var12.i0(-971105807);
                    b3c b3cVarA = ((w0f) obj7).a(nx4Var2);
                    boolean zG12 = uu5Var12.g(gt5Var9) | uu5Var12.i(nx4Var2);
                    Object objT13 = uu5Var12.T();
                    if (zG12 || objT13 == obj5) {
                        objT13 = new v7a(gt5Var9, nx4Var2, (byte) 1);
                        uu5Var12.t0(objT13);
                    }
                    et5 et5Var3 = (et5) objT13;
                    boolean zG13 = uu5Var12.g(gt5Var9) | uu5Var12.i(nx4Var2);
                    Object objT14 = uu5Var12.T();
                    if (zG13 || objT14 == obj5) {
                        objT14 = new v7a(gt5Var9, nx4Var2, (byte) 2);
                        uu5Var12.t0(objT14);
                    }
                    z6e.d(nx4Var2, b3cVarA, et5Var3, (et5) objT14, et9.a(qk7Var3, true), uu5Var12, 0);
                    uu5Var12.r(false);
                } else {
                    uu5Var12.b0();
                }
                return woiVar;
            case 12:
                return a(obj, obj2, obj3, obj4);
            default:
                qk7 qk7Var4 = (qk7) obj;
                int iIntValue27 = ((Number) obj2).intValue();
                uu5 uu5Var13 = (uu5) obj3;
                int iIntValue28 = ((Number) obj4).intValue();
                gt5 gt5Var10 = (gt5) obj6;
                int i16 = (iIntValue28 & 6) == 0 ? iIntValue28 | (uu5Var13.g(qk7Var4) ? 4 : 2) : iIntValue28;
                if ((iIntValue28 & 48) == 0) {
                    i16 |= uu5Var13.e(iIntValue27) ? 32 : 16;
                }
                if (uu5Var13.Y(i16 & 1, (i16 & 147) != 146)) {
                    x9h x9hVar = (x9h) list.get(iIntValue27);
                    uu5Var13.i0(-1851230851);
                    boolean zI2 = e77.i(x9hVar, (x9h) obj7);
                    sr9 sr9VarG = b3.g(8.0f, 8.0f, 8.0f, 8.0f, pr9Var);
                    if (zI2) {
                        uu5Var13.i0(-1851019122);
                        jG = ((hc2) uu5Var13.k(p6h.g)).j;
                        uu5Var13.r(false);
                    } else {
                        uu5Var13.i0(-1850905941);
                        jG = qf2.g(wl2.c(0.5f, ((pl8) uu5Var13.k(sl8.a)).a.r), uu5Var13);
                        uu5Var13.r(false);
                    }
                    sr9 sr9VarW = v76.w(sr9VarG, jG, qt.e);
                    boolean zG14 = uu5Var13.g(gt5Var10) | uu5Var13.i(x9hVar);
                    Object objT15 = uu5Var13.T();
                    if (zG14 || objT15 == obj5) {
                        objT15 = new rkc(gt5Var10, x9hVar, (byte) 13);
                        uu5Var13.t0(objT15);
                    }
                    sr9 sr9VarH0 = leg.H0(ayc.q(sr9VarW, false, null, null, (et5) objT15, 15), 0.0f, 12.0f, 1);
                    wa9 wa9VarC2 = tn1.c(xe8.y, false);
                    int iHashCode3 = Long.hashCode(uu5Var13.U);
                    scb scbVarM3 = uu5Var13.m();
                    sr9 sr9VarF2 = v7h.f0(uu5Var13, sr9VarH0);
                    u03.d.getClass();
                    uu5Var13.m0();
                    if (uu5Var13.T) {
                        uu5Var13.l(za7Var);
                    } else {
                        uu5Var13.w0();
                    }
                    tl8.P(akd.y, uu5Var13, wa9VarC2);
                    tl8.P(akd.x, uu5Var13, scbVarM3);
                    tl8.P(akd.z, uu5Var13, Integer.valueOf(iHashCode3));
                    tl8.K(uu5Var13);
                    tl8.P(akd.w, uu5Var13, sr9VarF2);
                    String strValueOf2 = String.valueOf(x9hVar.a);
                    zk4 zk4Var = sl8.a;
                    t5h t5hVar = ((pl8) uu5Var13.k(zk4Var)).b.k;
                    if (zI2) {
                        po5 po5Var2 = po5.A;
                        uu5Var13.i0(2046615118);
                        j = ((hc2) uu5Var13.k(p6h.g)).k;
                        uu5Var13.r(false);
                        po5Var = po5Var2;
                    } else {
                        po5 po5Var3 = po5.x;
                        uu5Var13.i0(2046721200);
                        j = ((pl8) uu5Var13.k(zk4Var)).a.q;
                        uu5Var13.r(false);
                        po5Var = po5Var3;
                    }
                    r4h.b(strValueOf2, null, j, null, 0L, null, po5Var, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var13, 0, 0, 131002);
                    uu5Var13.r(true);
                    uu5Var13.r(false);
                } else {
                    uu5Var13.b0();
                }
                return woiVar;
        }
    }

    public /* synthetic */ zt0(List list, Object obj, Object obj2, byte b) {
        this.q = b;
        this.u = list;
        this.v = obj;
        this.t = obj2;
    }
}
