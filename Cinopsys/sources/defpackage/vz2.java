package defpackage;

import com.cinopsys.movieshows.R;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class vz2 implements vt5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ vz2(byte b) {
        this.q = b;
    }

    private final Object a(Object obj, Object obj2, Object obj3) {
        mge mgeVar = (mge) obj;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        mgeVar.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= (iIntValue & 8) == 0 ? uu5Var.g(mgeVar) : uu5Var.i(mgeVar) ? 4 : 2;
        }
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 19) != 18)) {
            fn3 fn3Var = mgeVar.a.i0;
            if (fn3Var != null) {
                uu5Var.i0(1811223831);
                jz1.l(leg.H0(pr9.q, 16.0f, 0.0f, 2), 0.0f, ((pl8) uu5Var.k(sl8.a)).a.B, uu5Var, 6, 2);
                ry1.h(fn3Var, null, uu5Var, 0);
                uu5Var.r(false);
            } else {
                uu5Var.i0(1811473691);
                uu5Var.r(false);
            }
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object c(Object obj, Object obj2, Object obj3) {
        mge mgeVar = (mge) obj;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        mgeVar.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= (iIntValue & 8) == 0 ? uu5Var.g(mgeVar) : uu5Var.i(mgeVar) ? 4 : 2;
        }
        boolean z = true;
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 19) != 18)) {
            String strD0 = ual.d0(R.string.settings_clear_image_cache, uu5Var);
            String strD1 = ual.d0(R.string.settings_clear_image_cache_desc, uu5Var);
            if ((iIntValue & 14) != 4 && ((iIntValue & 8) == 0 || !uu5Var.i(mgeVar))) {
                z = false;
            }
            Object objT = uu5Var.T();
            if (z || objT == a13.a) {
                objT = new xz2(mgeVar, (byte) 0);
                uu5Var.t0(objT);
            }
            et5 et5Var = (et5) objT;
            lhe lheVar = mgeVar.a;
            a7e.i(strD0, strD1, et5Var, lheVar.j0, lheVar.k0, uu5Var, 0);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object e(Object obj, Object obj2, Object obj3) {
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((yhd) obj).getClass();
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
            r4h.b(ual.d0(R.string.settings_trakt_metadata_confirm_enable, uu5Var), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var, 0, 0, 262142);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object f(Object obj, Object obj2, Object obj3) {
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((yhd) obj).getClass();
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
            r4h.b(ual.d0(R.string.cancel, uu5Var), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var, 0, 0, 262142);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object h(Object obj, Object obj2, Object obj3) {
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((yhd) obj).getClass();
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
            r4h.b(ual.d0(R.string.reset_to_default, uu5Var), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var, 0, 0, 262142);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object k(Object obj, Object obj2, Object obj3) {
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((yhd) obj).getClass();
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
            r4h.b(ual.d0(R.string.cancel, uu5Var), null, 0L, null, 0L, null, po5.y, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(sl8.a)).b.m, uu5Var, 1572864, 0, 131006);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object l(Object obj, Object obj2, Object obj3) {
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((yhd) obj).getClass();
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
            r4h.b(ual.d0(R.string.settings_drive_disconnect_confirm, uu5Var), null, 0L, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(sl8.a)).b.m, uu5Var, 1572864, 0, 131006);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object m(Object obj, Object obj2, Object obj3) {
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((yhd) obj).getClass();
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
            r4h.b(ual.d0(R.string.settings_drive_retry, uu5Var), null, 0L, null, 0L, null, po5.y, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(sl8.a)).b.m, uu5Var, 1572864, 0, 131006);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object s(Object obj, Object obj2, Object obj3) {
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((yhd) obj).getClass();
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
            r4h.b(ual.d0(R.string.cancel, uu5Var), null, 0L, null, 0L, null, po5.y, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(sl8.a)).b.m, uu5Var, 1572864, 0, 131006);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object t(Object obj, Object obj2, Object obj3) {
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((yhd) obj).getClass();
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
            r4h.b(ual.d0(R.string.settings_drive_restore_action, uu5Var), null, 0L, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(sl8.a)).b.m, uu5Var, 1572864, 0, 131006);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object u(Object obj, Object obj2, Object obj3) {
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((yhd) obj).getClass();
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
            r4h.b(ual.d0(R.string.clear, uu5Var), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var, 0, 0, 262142);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object v(Object obj, Object obj2, Object obj3) {
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((yhd) obj).getClass();
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
            r4h.b(ual.d0(R.string.share_card_screen_done, uu5Var), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var, 0, 0, 262142);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object w(Object obj, Object obj2, Object obj3) {
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((qk7) obj).getClass();
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
            z6e.x(0, uu5Var);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object x(Object obj, Object obj2, Object obj3) {
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((yhd) obj).getClass();
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
            r4h.b(ual.d0(R.string.mark_as_watched, uu5Var), null, 0L, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(sl8.a)).b.m, uu5Var, 1572864, 0, 131006);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b;
        byte b2 = this.q;
        pr9 pr9Var = pr9.q;
        byte b3 = 16;
        jy1 jy1Var = a13.a;
        woi woiVar = woi.a;
        boolean z = false;
        boolean z2 = true;
        switch (b2) {
            case 0:
                int i = 2;
                mge mgeVar = (mge) obj;
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                mgeVar.getClass();
                if ((iIntValue & 6) == 0) {
                    if ((iIntValue & 8) == 0 ? uu5Var.g(mgeVar) : uu5Var.i(mgeVar)) {
                        i = 4;
                    }
                    iIntValue |= i;
                }
                if (uu5Var.Y(iIntValue & 1, (iIntValue & 19) != 18)) {
                    k2g.c(mgeVar.g.e, null, uu5Var, 0);
                } else {
                    uu5Var.b0();
                }
                return woiVar;
            case 1:
                mge mgeVar2 = (mge) obj;
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                mgeVar2.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= (iIntValue2 & 8) == 0 ? uu5Var2.g(mgeVar2) : uu5Var2.i(mgeVar2) ? 4 : 2;
                }
                if (uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    j7a j7aVar = mgeVar2.a.o;
                    boolean z3 = (iIntValue2 & 14) == 4 || ((iIntValue2 & 8) != 0 && uu5Var2.i(mgeVar2));
                    Object objT = uu5Var2.T();
                    if (z3 || objT == jy1Var) {
                        objT = new wz2(mgeVar2, b3);
                        uu5Var2.t0(objT);
                    }
                    a7e.G(j7aVar, (gt5) objT, uu5Var2, 0);
                } else {
                    uu5Var2.b0();
                }
                return woiVar;
            case 2:
                mge mgeVar3 = (mge) obj;
                uu5 uu5Var3 = (uu5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                mgeVar3.getClass();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= (iIntValue3 & 8) == 0 ? uu5Var3.g(mgeVar3) : uu5Var3.i(mgeVar3) ? 4 : 2;
                }
                if (uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    kb0 kb0Var = mgeVar3.a.p;
                    boolean z4 = (iIntValue3 & 14) == 4 || ((iIntValue3 & 8) != 0 && uu5Var3.i(mgeVar3));
                    Object objT2 = uu5Var3.T();
                    if (z4 || objT2 == jy1Var) {
                        objT2 = new wz2(mgeVar3, (byte) 15);
                        uu5Var3.t0(objT2);
                    }
                    a7e.B(kb0Var, (gt5) objT2, uu5Var3, 0);
                } else {
                    uu5Var3.b0();
                }
                return woiVar;
            case 3:
                mge mgeVar4 = (mge) obj;
                uu5 uu5Var4 = (uu5) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                mgeVar4.getClass();
                if ((iIntValue4 & 6) == 0) {
                    iIntValue4 |= (iIntValue4 & 8) == 0 ? uu5Var4.g(mgeVar4) : uu5Var4.i(mgeVar4) ? 4 : 2;
                }
                if (uu5Var4.Y(iIntValue4 & 1, (iIntValue4 & 19) != 18)) {
                    lhe lheVar = mgeVar4.a;
                    List list = lheVar.y;
                    String str = lheVar.z;
                    boolean z5 = (iIntValue4 & 14) == 4 || ((iIntValue4 & 8) != 0 && uu5Var4.i(mgeVar4));
                    Object objT3 = uu5Var4.T();
                    if (z5 || objT3 == jy1Var) {
                        objT3 = new xz2(mgeVar4, (byte) 2);
                        uu5Var4.t0(objT3);
                    }
                    a7e.Q(list, str, (et5) objT3, uu5Var4, 0);
                } else {
                    uu5Var4.b0();
                }
                return woiVar;
            case 4:
                mge mgeVar5 = (mge) obj;
                uu5 uu5Var5 = (uu5) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                mgeVar5.getClass();
                if ((iIntValue5 & 6) == 0) {
                    iIntValue5 |= (iIntValue5 & 8) == 0 ? uu5Var5.g(mgeVar5) : uu5Var5.i(mgeVar5) ? 4 : 2;
                }
                if (uu5Var5.Y(iIntValue5 & 1, (iIntValue5 & 19) != 18)) {
                    lw3 lw3Var = mgeVar5.a.w;
                    boolean z6 = (iIntValue5 & 14) == 4 || ((iIntValue5 & 8) != 0 && uu5Var5.i(mgeVar5));
                    Object objT4 = uu5Var5.T();
                    if (z6 || objT4 == jy1Var) {
                        objT4 = new wz2(mgeVar5, (byte) 11);
                        uu5Var5.t0(objT4);
                    }
                    a7e.l(lw3Var, (gt5) objT4, uu5Var5, 0);
                } else {
                    uu5Var5.b0();
                }
                return woiVar;
            case 5:
                mge mgeVar6 = (mge) obj;
                uu5 uu5Var6 = (uu5) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                mgeVar6.getClass();
                if ((iIntValue6 & 6) == 0) {
                    iIntValue6 |= (iIntValue6 & 8) == 0 ? uu5Var6.g(mgeVar6) : uu5Var6.i(mgeVar6) ? 4 : 2;
                }
                if (uu5Var6.Y(iIntValue6 & 1, (iIntValue6 & 19) != 18)) {
                    lhe lheVar2 = mgeVar6.a;
                    boolean z7 = lheVar2.Q;
                    boolean z8 = lheVar2.R;
                    boolean z9 = lheVar2.S;
                    boolean z10 = lheVar2.T;
                    boolean z11 = lheVar2.U;
                    boolean z12 = lheVar2.V;
                    boolean z13 = lheVar2.W;
                    boolean z14 = lheVar2.X;
                    boolean z15 = lheVar2.Y;
                    boolean z16 = lheVar2.Z;
                    int i2 = iIntValue6;
                    boolean z17 = lheVar2.a0;
                    boolean z18 = lheVar2.b0;
                    boolean z19 = lheVar2.P;
                    int i3 = i2 & 14;
                    boolean z20 = i3 == 4 || ((i2 & 8) != 0 && uu5Var6.i(mgeVar6));
                    Object objT5 = uu5Var6.T();
                    if (z20 || objT5 == jy1Var) {
                        objT5 = new wz2(mgeVar6, (byte) 17);
                        uu5Var6.t0(objT5);
                    }
                    gt5 gt5Var = (gt5) objT5;
                    boolean z21 = i3 == 4 || ((i2 & 8) != 0 && uu5Var6.i(mgeVar6));
                    Object objT6 = uu5Var6.T();
                    if (z21 || objT6 == jy1Var) {
                        objT6 = new wz2(mgeVar6, (byte) 19);
                        uu5Var6.t0(objT6);
                    }
                    gt5 gt5Var2 = (gt5) objT6;
                    boolean z22 = i3 == 4 || ((i2 & 8) != 0 && uu5Var6.i(mgeVar6));
                    Object objT7 = uu5Var6.T();
                    if (z22 || objT7 == jy1Var) {
                        objT7 = new wz2(mgeVar6, (byte) 20);
                        uu5Var6.t0(objT7);
                    }
                    gt5 gt5Var3 = (gt5) objT7;
                    boolean z23 = i3 == 4 || ((i2 & 8) != 0 && uu5Var6.i(mgeVar6));
                    Object objT8 = uu5Var6.T();
                    if (z23 || objT8 == jy1Var) {
                        objT8 = new wz2(mgeVar6, (byte) 21);
                        uu5Var6.t0(objT8);
                    }
                    gt5 gt5Var4 = (gt5) objT8;
                    boolean z24 = i3 == 4 || ((i2 & 8) != 0 && uu5Var6.i(mgeVar6));
                    Object objT9 = uu5Var6.T();
                    if (z24 || objT9 == jy1Var) {
                        objT9 = new wz2(mgeVar6, (byte) 22);
                        uu5Var6.t0(objT9);
                    }
                    gt5 gt5Var5 = (gt5) objT9;
                    boolean z25 = i3 == 4 || ((i2 & 8) != 0 && uu5Var6.i(mgeVar6));
                    Object objT10 = uu5Var6.T();
                    if (z25 || objT10 == jy1Var) {
                        objT10 = new wz2(mgeVar6, (byte) 23);
                        uu5Var6.t0(objT10);
                    }
                    gt5 gt5Var6 = (gt5) objT10;
                    boolean z26 = i3 == 4 || ((i2 & 8) != 0 && uu5Var6.i(mgeVar6));
                    Object objT11 = uu5Var6.T();
                    if (z26 || objT11 == jy1Var) {
                        objT11 = new wz2(mgeVar6, (byte) 24);
                        uu5Var6.t0(objT11);
                    }
                    gt5 gt5Var7 = (gt5) objT11;
                    boolean z27 = i3 == 4 || ((i2 & 8) != 0 && uu5Var6.i(mgeVar6));
                    Object objT12 = uu5Var6.T();
                    if (z27 || objT12 == jy1Var) {
                        objT12 = new wz2(mgeVar6, (byte) 25);
                        uu5Var6.t0(objT12);
                    }
                    gt5 gt5Var8 = (gt5) objT12;
                    boolean z28 = i3 == 4 || ((i2 & 8) != 0 && uu5Var6.i(mgeVar6));
                    Object objT13 = uu5Var6.T();
                    if (z28 || objT13 == jy1Var) {
                        objT13 = new wz2(mgeVar6, (byte) 26);
                        uu5Var6.t0(objT13);
                    }
                    gt5 gt5Var9 = (gt5) objT13;
                    boolean z29 = i3 == 4 || ((i2 & 8) != 0 && uu5Var6.i(mgeVar6));
                    Object objT14 = uu5Var6.T();
                    if (z29 || objT14 == jy1Var) {
                        objT14 = new wz2(mgeVar6, (byte) 27);
                        uu5Var6.t0(objT14);
                    }
                    gt5 gt5Var10 = (gt5) objT14;
                    boolean z30 = i3 == 4 || ((i2 & 8) != 0 && uu5Var6.i(mgeVar6));
                    Object objT15 = uu5Var6.T();
                    if (z30 || objT15 == jy1Var) {
                        objT15 = new wz2(mgeVar6, (byte) 18);
                        uu5Var6.t0(objT15);
                    }
                    a7e.q(z7, z8, z9, z10, z11, z12, z13, z14, z15, z16, z17, z18, z19, gt5Var, gt5Var2, gt5Var3, gt5Var4, gt5Var5, gt5Var6, gt5Var7, gt5Var8, gt5Var9, gt5Var10, (gt5) objT15, uu5Var6, 0);
                } else {
                    uu5Var6.b0();
                }
                return woiVar;
            case 6:
                mge mgeVar7 = (mge) obj;
                uu5 uu5Var7 = (uu5) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                mgeVar7.getClass();
                if ((iIntValue7 & 6) == 0) {
                    iIntValue7 |= (iIntValue7 & 8) == 0 ? uu5Var7.g(mgeVar7) : uu5Var7.i(mgeVar7) ? 4 : 2;
                }
                if (uu5Var7.Y(iIntValue7 & 1, (iIntValue7 & 19) != 18)) {
                    lhe lheVar3 = mgeVar7.a;
                    mx3 mx3Var = lheVar3.x;
                    boolean z31 = lheVar3.P;
                    boolean z32 = (iIntValue7 & 14) == 4 || ((iIntValue7 & 8) != 0 && uu5Var7.i(mgeVar7));
                    Object objT16 = uu5Var7.T();
                    if (z32 || objT16 == jy1Var) {
                        objT16 = new wz2(mgeVar7, (byte) 10);
                        uu5Var7.t0(objT16);
                    }
                    a7e.m(mx3Var, z31, (gt5) objT16, uu5Var7, 0);
                } else {
                    uu5Var7.b0();
                }
                return woiVar;
            case 7:
                mge mgeVar8 = (mge) obj;
                uu5 uu5Var8 = (uu5) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                mgeVar8.getClass();
                if ((iIntValue8 & 6) == 0) {
                    iIntValue8 |= (iIntValue8 & 8) == 0 ? uu5Var8.g(mgeVar8) : uu5Var8.i(mgeVar8) ? 4 : 2;
                }
                if (uu5Var8.Y(iIntValue8 & 1, (iIntValue8 & 19) != 18)) {
                    lhe lheVar4 = mgeVar8.a;
                    boolean z33 = lheVar4.D;
                    boolean z34 = lheVar4.E;
                    boolean z35 = lheVar4.F;
                    boolean z36 = lheVar4.G;
                    boolean z37 = lheVar4.H;
                    boolean z38 = lheVar4.I;
                    boolean z39 = lheVar4.J;
                    boolean z40 = lheVar4.K;
                    boolean z41 = lheVar4.L;
                    boolean z42 = lheVar4.M;
                    int i4 = iIntValue8;
                    boolean z43 = lheVar4.N;
                    boolean z44 = lheVar4.O;
                    int i5 = i4 & 14;
                    boolean z45 = i5 == 4 || ((i4 & 8) != 0 && uu5Var8.i(mgeVar8));
                    Object objT17 = uu5Var8.T();
                    if (z45 || objT17 == jy1Var) {
                        objT17 = new wz2(mgeVar8, (byte) 1);
                        uu5Var8.t0(objT17);
                    }
                    gt5 gt5Var11 = (gt5) objT17;
                    boolean z46 = i5 == 4 || ((i4 & 8) != 0 && uu5Var8.i(mgeVar8));
                    Object objT18 = uu5Var8.T();
                    if (z46 || objT18 == jy1Var) {
                        objT18 = new wz2(mgeVar8, (byte) 2);
                        uu5Var8.t0(objT18);
                    }
                    gt5 gt5Var12 = (gt5) objT18;
                    boolean z47 = i5 == 4 || ((i4 & 8) != 0 && uu5Var8.i(mgeVar8));
                    Object objT19 = uu5Var8.T();
                    if (z47 || objT19 == jy1Var) {
                        objT19 = new wz2(mgeVar8, (byte) 3);
                        uu5Var8.t0(objT19);
                    }
                    gt5 gt5Var13 = (gt5) objT19;
                    boolean z48 = i5 == 4 || ((i4 & 8) != 0 && uu5Var8.i(mgeVar8));
                    Object objT20 = uu5Var8.T();
                    if (z48 || objT20 == jy1Var) {
                        b = 4;
                        objT20 = new wz2(mgeVar8, b);
                        uu5Var8.t0(objT20);
                    } else {
                        b = 4;
                    }
                    gt5 gt5Var14 = (gt5) objT20;
                    boolean z49 = i5 == b || ((i4 & 8) != 0 && uu5Var8.i(mgeVar8));
                    Object objT21 = uu5Var8.T();
                    if (z49 || objT21 == jy1Var) {
                        objT21 = new wz2(mgeVar8, (byte) 5);
                        uu5Var8.t0(objT21);
                    }
                    gt5 gt5Var15 = (gt5) objT21;
                    boolean z50 = i5 == 4 || ((i4 & 8) != 0 && uu5Var8.i(mgeVar8));
                    Object objT22 = uu5Var8.T();
                    if (z50 || objT22 == jy1Var) {
                        objT22 = new wz2(mgeVar8, (byte) 6);
                        uu5Var8.t0(objT22);
                    }
                    gt5 gt5Var16 = (gt5) objT22;
                    boolean z51 = i5 == 4 || ((i4 & 8) != 0 && uu5Var8.i(mgeVar8));
                    Object objT23 = uu5Var8.T();
                    if (z51 || objT23 == jy1Var) {
                        objT23 = new wz2(mgeVar8, (byte) 7);
                        uu5Var8.t0(objT23);
                    }
                    gt5 gt5Var17 = (gt5) objT23;
                    boolean z52 = i5 == 4 || ((i4 & 8) != 0 && uu5Var8.i(mgeVar8));
                    Object objT24 = uu5Var8.T();
                    if (z52 || objT24 == jy1Var) {
                        objT24 = new wz2(mgeVar8, (byte) 8);
                        uu5Var8.t0(objT24);
                    }
                    gt5 gt5Var18 = (gt5) objT24;
                    boolean z53 = i5 == 4 || ((i4 & 8) != 0 && uu5Var8.i(mgeVar8));
                    Object objT25 = uu5Var8.T();
                    if (z53 || objT25 == jy1Var) {
                        objT25 = new wz2(mgeVar8, (byte) 9);
                        uu5Var8.t0(objT25);
                    }
                    a7e.k0(z33, z34, z35, z36, z37, z38, z39, z40, z41, z42, z43, z44, gt5Var11, gt5Var12, gt5Var13, gt5Var14, gt5Var15, gt5Var16, gt5Var17, gt5Var18, (gt5) objT25, uu5Var8, 0);
                } else {
                    uu5Var8.b0();
                }
                return woiVar;
            case 8:
                mge mgeVar9 = (mge) obj;
                uu5 uu5Var9 = (uu5) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                mgeVar9.getClass();
                if ((iIntValue9 & 6) == 0) {
                    iIntValue9 |= (iIntValue9 & 8) == 0 ? uu5Var9.g(mgeVar9) : uu5Var9.i(mgeVar9) ? 4 : 2;
                }
                if (uu5Var9.Y(iIntValue9 & 1, (iIntValue9 & 19) != 18)) {
                    v4c v4cVar = mgeVar9.a.g;
                    if ((iIntValue9 & 14) != 4 && ((iIntValue9 & 8) == 0 || !uu5Var9.i(mgeVar9))) {
                        z2 = false;
                    }
                    Object objT26 = uu5Var9.T();
                    if (z2 || objT26 == jy1Var) {
                        objT26 = new wz2(mgeVar9, (byte) 14);
                        uu5Var9.t0(objT26);
                    }
                    a7e.u0(v4cVar, (gt5) objT26, uu5Var9, 0);
                } else {
                    uu5Var9.b0();
                }
                return woiVar;
            case 9:
                mge mgeVar10 = (mge) obj;
                uu5 uu5Var10 = (uu5) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                mgeVar10.getClass();
                if ((iIntValue10 & 6) == 0) {
                    iIntValue10 |= (iIntValue10 & 8) == 0 ? uu5Var10.g(mgeVar10) : uu5Var10.i(mgeVar10) ? 4 : 2;
                }
                if (uu5Var10.Y(iIntValue10 & 1, (iIntValue10 & 19) != 18)) {
                    boolean z54 = mgeVar10.a.h;
                    if ((iIntValue10 & 14) != 4 && ((iIntValue10 & 8) == 0 || !uu5Var10.i(mgeVar10))) {
                        z2 = false;
                    }
                    Object objT27 = uu5Var10.T();
                    if (z2 || objT27 == jy1Var) {
                        objT27 = new wz2(mgeVar10, (byte) 13);
                        uu5Var10.t0(objT27);
                    }
                    a7e.y(z54, (gt5) objT27, uu5Var10, 0);
                } else {
                    uu5Var10.b0();
                }
                return woiVar;
            case 10:
                mge mgeVar11 = (mge) obj;
                uu5 uu5Var11 = (uu5) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                mgeVar11.getClass();
                if ((iIntValue11 & 6) == 0) {
                    iIntValue11 |= (iIntValue11 & 8) == 0 ? uu5Var11.g(mgeVar11) : uu5Var11.i(mgeVar11) ? 4 : 2;
                }
                if (uu5Var11.Y(iIntValue11 & 1, (iIntValue11 & 19) != 18)) {
                    jw6 jw6VarP = sy1.P();
                    String strD0 = ual.d0(R.string.settings_instant_sync, uu5Var11);
                    String strE0 = ual.e0(R.string.settings_instant_sync_desc, new Object[]{mgeVar11.d}, uu5Var11);
                    boolean z55 = mgeVar11.a.q;
                    if ((iIntValue11 & 14) == 4 || ((iIntValue11 & 8) != 0 && uu5Var11.i(mgeVar11))) {
                        z = true;
                    }
                    Object objT28 = uu5Var11.T();
                    if (z || objT28 == jy1Var) {
                        objT28 = new yz2(mgeVar11, (byte) 1);
                        uu5Var11.t0(objT28);
                    }
                    s6e.r(jw6VarP, strD0, strE0, z55, (gt5) objT28, false, uu5Var11, 0);
                } else {
                    uu5Var11.b0();
                }
                return woiVar;
            case 11:
                mge mgeVar12 = (mge) obj;
                uu5 uu5Var12 = (uu5) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                mgeVar12.getClass();
                if ((iIntValue12 & 6) == 0) {
                    iIntValue12 |= (iIntValue12 & 8) == 0 ? uu5Var12.g(mgeVar12) : uu5Var12.i(mgeVar12) ? 4 : 2;
                }
                if (uu5Var12.Y(iIntValue12 & 1, (iIntValue12 & 19) != 18)) {
                    jw6 jw6VarV = ez1.v();
                    String strD1 = ual.d0(R.string.settings_use_trakt_metadata, uu5Var12);
                    String strD2 = ual.d0(R.string.settings_use_trakt_metadata_subtitle, uu5Var12);
                    boolean z56 = mgeVar12.a.r == tl9.v;
                    if ((iIntValue12 & 14) == 4 || ((iIntValue12 & 8) != 0 && uu5Var12.i(mgeVar12))) {
                        z = true;
                    }
                    Object objT29 = uu5Var12.T();
                    if (z || objT29 == jy1Var) {
                        objT29 = new yz2(mgeVar12, (byte) 2);
                        uu5Var12.t0(objT29);
                    }
                    s6e.r(jw6VarV, strD1, strD2, z56, (gt5) objT29, false, uu5Var12, 0);
                } else {
                    uu5Var12.b0();
                }
                return woiVar;
            case 12:
                mge mgeVar13 = (mge) obj;
                uu5 uu5Var13 = (uu5) obj2;
                int iIntValue13 = ((Integer) obj3).intValue();
                mgeVar13.getClass();
                if ((iIntValue13 & 6) == 0) {
                    iIntValue13 |= (iIntValue13 & 8) == 0 ? uu5Var13.g(mgeVar13) : uu5Var13.i(mgeVar13) ? 4 : 2;
                }
                if (uu5Var13.Y(iIntValue13 & 1, (iIntValue13 & 19) != 18)) {
                    ws3 ws3Var = mgeVar13.a.s;
                    if ((iIntValue13 & 14) != 4 && ((iIntValue13 & 8) == 0 || !uu5Var13.i(mgeVar13))) {
                        z2 = false;
                    }
                    Object objT30 = uu5Var13.T();
                    if (z2 || objT30 == jy1Var) {
                        objT30 = new wz2(mgeVar13, (byte) 12);
                        uu5Var13.t0(objT30);
                    }
                    a7e.k(ws3Var, (gt5) objT30, uu5Var13, 0);
                } else {
                    uu5Var13.b0();
                }
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                mge mgeVar14 = (mge) obj;
                uu5 uu5Var14 = (uu5) obj2;
                int iIntValue14 = ((Integer) obj3).intValue();
                mgeVar14.getClass();
                if ((iIntValue14 & 6) == 0) {
                    iIntValue14 |= (iIntValue14 & 8) == 0 ? uu5Var14.g(mgeVar14) : uu5Var14.i(mgeVar14) ? 4 : 2;
                }
                if (uu5Var14.Y(iIntValue14 & 1, (iIntValue14 & 19) != 18)) {
                    iu7 iu7Var = mgeVar14.a.l0;
                    if (iu7Var != null) {
                        uu5Var14.i0(864064390);
                        jz1.l(leg.H0(pr9Var, 16.0f, 0.0f, 2), 0.0f, ((pl8) uu5Var14.k(sl8.a)).a.B, uu5Var14, 6, 2);
                        a7e.e(iu7Var, mgeVar14.g.n, uu5Var14, 0);
                        uu5Var14.r(false);
                    } else {
                        uu5Var14.i0(864362300);
                        uu5Var14.r(false);
                    }
                } else {
                    uu5Var14.b0();
                }
                return woiVar;
            case 14:
                return a(obj, obj2, obj3);
            case 15:
                return c(obj, obj2, obj3);
            case 16:
                return e(obj, obj2, obj3);
            case 17:
                return f(obj, obj2, obj3);
            case 18:
                return h(obj, obj2, obj3);
            case 19:
                return k(obj, obj2, obj3);
            case 20:
                return l(obj, obj2, obj3);
            case 21:
                return m(obj, obj2, obj3);
            case 22:
                return s(obj, obj2, obj3);
            case 23:
                return t(obj, obj2, obj3);
            case 24:
                return u(obj, obj2, obj3);
            case 25:
                return v(obj, obj2, obj3);
            case 26:
                uu5 uu5Var15 = (uu5) obj2;
                int iIntValue15 = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (uu5Var15.Y(iIntValue15 & 1, (iIntValue15 & 17) != 16)) {
                    ayc.k(uu5Var15, ttf.h(pr9Var, 100.0f));
                } else {
                    uu5Var15.b0();
                }
                return woiVar;
            case 27:
                return w(obj, obj2, obj3);
            case 28:
                return x(obj, obj2, obj3);
            default:
                uu5 uu5Var16 = (uu5) obj2;
                int iIntValue16 = ((Integer) obj3).intValue();
                ((qk7) obj).getClass();
                if (uu5Var16.Y(iIntValue16 & 1, (iIntValue16 & 17) != 16)) {
                    z6e.x(0, uu5Var16);
                } else {
                    uu5Var16.b0();
                }
                return woiVar;
        }
    }
}
