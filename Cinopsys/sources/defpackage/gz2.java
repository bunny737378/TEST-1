package defpackage;

import com.cinopsys.movieshows.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gz2 implements ut5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ gz2(byte b) {
        this.q = b;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        pr9 pr9Var = pr9.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    r4h.b(ual.d0(R.string.edit, uu5Var), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var, 0, 0, 262142);
                }
                break;
            case 1:
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    uu5Var2.b0();
                } else {
                    rs6.a(sy1.S(), null, null, 0L, uu5Var2, 48, 12);
                }
                break;
            case 2:
                uu5 uu5Var3 = (uu5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (!uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    uu5Var3.b0();
                } else {
                    r4h.b(ual.d0(R.string.delete, uu5Var3), null, ((pl8) uu5Var3.k(sl8.a)).a.w, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var3, 0, 0, 262138);
                }
                break;
            case 3:
                uu5 uu5Var4 = (uu5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (!uu5Var4.Y(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    uu5Var4.b0();
                } else {
                    rs6.a(ez1.x(), null, null, ((pl8) uu5Var4.k(sl8.a)).a.w, uu5Var4, 48, 4);
                }
                break;
            case 4:
                uu5 uu5Var5 = (uu5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                if (!uu5Var5.Y(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    uu5Var5.b0();
                } else {
                    rs6.a(q7b.Q(), ual.d0(R.string.search, uu5Var5), null, 0L, uu5Var5, 0, 12);
                }
                break;
            case 5:
                uu5 uu5Var6 = (uu5) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                if (!uu5Var6.Y(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    uu5Var6.b0();
                } else {
                    jw6 jw6VarB = a7e.e;
                    if (jw6VarB == null) {
                        iw6 iw6Var = new iw6("Filled.Stop", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        h1g h1gVar = new h1g(-72057594037927936L);
                        ArrayList arrayList = new ArrayList(32);
                        arrayList.add(new x6b(6.0f, 6.0f));
                        arrayList.add(new d7b(12.0f));
                        arrayList.add(new j7b(12.0f));
                        arrayList.add(new v6b(6.0f));
                        arrayList.add(t6b.c);
                        iw6.a(iw6Var, arrayList, 0, h1gVar);
                        jw6VarB = iw6Var.b();
                        a7e.e = jw6VarB;
                    }
                    rs6.a(jw6VarB, ual.d0(R.string.check_in_stop, uu5Var6), ttf.p(pr9Var, 20.0f), ((pl8) uu5Var6.k(sl8.a)).a.w, uu5Var6, 384, 0);
                }
                break;
            case 6:
                uu5 uu5Var7 = (uu5) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                if (!uu5Var7.Y(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    uu5Var7.b0();
                } else {
                    r4h.b(ual.d0(R.string.check_in_message_label, uu5Var7), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var7, 0, 0, 262142);
                }
                break;
            case 7:
                uu5 uu5Var8 = (uu5) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                if (!uu5Var8.Y(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    uu5Var8.b0();
                } else {
                    r4h.b(ual.d0(R.string.check_in_message_placeholder, uu5Var8), null, wl2.c(0.4f, ((pl8) uu5Var8.k(sl8.a)).a.q), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var8, 0, 0, 262138);
                }
                break;
            case 8:
                uu5 uu5Var9 = (uu5) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                if (!uu5Var9.Y(iIntValue9 & 1, (iIntValue9 & 3) != 2)) {
                    uu5Var9.b0();
                } else {
                    wa9 wa9VarC = tn1.c(xe8.y, false);
                    int iHashCode = Long.hashCode(uu5Var9.U);
                    scb scbVarM = uu5Var9.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var9, pr9Var);
                    u03.d.getClass();
                    uu5Var9.m0();
                    if (uu5Var9.T) {
                        uu5Var9.l(ci7.l0);
                    } else {
                        uu5Var9.w0();
                    }
                    tl8.P(akd.y, uu5Var9, wa9VarC);
                    tl8.P(akd.x, uu5Var9, scbVarM);
                    tl8.P(akd.z, uu5Var9, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var9);
                    tl8.P(akd.w, uu5Var9, sr9VarF0);
                    rs6.a(cz1.f0(), ual.d0(R.string.check_in_cancel, uu5Var9), ttf.p(pr9Var, 14.0f), ((pl8) uu5Var9.k(sl8.a)).a.w, uu5Var9, 384, 0);
                    uu5Var9.r(true);
                }
                break;
            case 9:
                uu5 uu5Var10 = (uu5) obj;
                int iIntValue10 = ((Integer) obj2).intValue();
                if (!uu5Var10.Y(iIntValue10 & 1, (iIntValue10 & 3) != 2)) {
                    uu5Var10.b0();
                } else {
                    r4h.b(ual.d0(R.string.backup_prompt_title, uu5Var10), null, 0L, null, 0L, null, po5.A, 0L, null, new xyg(3), 0L, 0, false, 0, 0, null, ((pl8) uu5Var10.k(sl8.a)).b.g, uu5Var10, 1572864, 0, 129982);
                }
                break;
            case 10:
                uu5 uu5Var11 = (uu5) obj;
                int iIntValue11 = ((Integer) obj2).intValue();
                if (!uu5Var11.Y(iIntValue11 & 1, (iIntValue11 & 3) != 2)) {
                    uu5Var11.b0();
                } else {
                    String strD0 = ual.d0(R.string.backup_prompt_body, uu5Var11);
                    zk4 zk4Var = sl8.a;
                    r4h.b(strD0, null, ((pl8) uu5Var11.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, new xyg(3), 0L, 0, false, 0, 0, null, ((pl8) uu5Var11.k(zk4Var)).b.k, uu5Var11, 0, 0, 130042);
                }
                break;
            case 11:
                uu5 uu5Var12 = (uu5) obj;
                int iIntValue12 = ((Integer) obj2).intValue();
                if (!uu5Var12.Y(iIntValue12 & 1, (iIntValue12 & 3) != 2)) {
                    uu5Var12.b0();
                } else {
                    pp6.u.c(null, 0.0f, 0.0f, null, 0L, uu5Var12, 196608);
                }
                break;
            case 12:
                uu5 uu5Var13 = (uu5) obj;
                int iIntValue13 = ((Integer) obj2).intValue();
                if (!uu5Var13.Y(iIntValue13 & 1, (iIntValue13 & 3) != 2)) {
                    uu5Var13.b0();
                } else {
                    String strD1 = ual.d0(R.string.add_comment_hint, uu5Var13);
                    zk4 zk4Var2 = sl8.a;
                    r4h.b(strD1, null, wl2.c(0.6f, ((pl8) uu5Var13.k(zk4Var2)).a.s), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var13.k(zk4Var2)).b.k, uu5Var13, 0, 0, 131066);
                }
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                uu5 uu5Var14 = (uu5) obj;
                int iIntValue14 = ((Integer) obj2).intValue();
                if (!uu5Var14.Y(iIntValue14 & 1, (iIntValue14 & 3) != 2)) {
                    uu5Var14.b0();
                } else {
                    rs6.a(cz1.f0(), ual.d0(R.string.gif_remove, uu5Var14), ttf.p(pr9Var, 14.0f), 0L, uu5Var14, 384, 8);
                }
                break;
            case 14:
                uu5 uu5Var15 = (uu5) obj;
                int iIntValue15 = ((Integer) obj2).intValue();
                if (!uu5Var15.Y(iIntValue15 & 1, (iIntValue15 & 3) != 2)) {
                    uu5Var15.b0();
                } else {
                    rs6.a(cz1.f0(), ual.d0(R.string.cancel, uu5Var15), ttf.p(pr9Var, 18.0f), ((pl8) uu5Var15.k(sl8.a)).a.s, uu5Var15, 0, 0);
                }
                break;
            case 15:
                uu5 uu5Var16 = (uu5) obj;
                int iIntValue16 = ((Integer) obj2).intValue();
                if (!uu5Var16.Y(iIntValue16 & 1, (iIntValue16 & 3) != 2)) {
                    uu5Var16.b0();
                } else {
                    jw6 jw6VarB2 = uh7.g;
                    if (jw6VarB2 == null) {
                        iw6 iw6Var2 = new iw6("Outlined.OpenInFull", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        h1g h1gVar2 = new h1g(-72057594037927936L);
                        q6b q6bVarJ = b3.j(21.0f, 11.0f, 0.0f, -8.0f);
                        q6bVarJ.i(-8.0f, 0.0f);
                        q6bVarJ.i(3.29f, 3.29f);
                        q6bVarJ.i(-10.0f, 10.0f);
                        q6bVarJ.i(-3.29f, -3.29f);
                        q6bVarJ.i(0.0f, 8.0f);
                        q6bVarJ.i(8.0f, 0.0f);
                        tb2.B(q6bVarJ, -3.29f, -3.29f, 10.0f, -10.0f);
                        iw6.a(iw6Var2, q6bVarJ.a, 0, h1gVar2);
                        jw6VarB2 = iw6Var2.b();
                        uh7.g = jw6VarB2;
                    }
                    rs6.a(jw6VarB2, ual.d0(R.string.expand, uu5Var16), ttf.p(pr9Var, 18.0f), ((pl8) uu5Var16.k(sl8.a)).a.s, uu5Var16, 0, 0);
                }
                break;
            case 16:
                uu5 uu5Var17 = (uu5) obj;
                int iIntValue17 = ((Integer) obj2).intValue();
                if (!uu5Var17.Y(iIntValue17 & 1, (iIntValue17 & 3) != 2)) {
                    uu5Var17.b0();
                } else {
                    rs6.a(as4.N(), null, ttf.p(pr9Var, 20.0f), ((pl8) uu5Var17.k(sl8.a)).a.s, uu5Var17, 432, 0);
                }
                break;
            case 17:
                uu5 uu5Var18 = (uu5) obj;
                int iIntValue18 = ((Integer) obj2).intValue();
                if (!uu5Var18.Y(iIntValue18 & 1, (iIntValue18 & 3) != 2)) {
                    uu5Var18.b0();
                } else {
                    r4h.b(ual.d0(R.string.comment_report, uu5Var18), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var18, 0, 0, 262142);
                }
                break;
            case 18:
                uu5 uu5Var19 = (uu5) obj;
                int iIntValue19 = ((Integer) obj2).intValue();
                if (!uu5Var19.Y(iIntValue19 & 1, (iIntValue19 & 3) != 2)) {
                    uu5Var19.b0();
                } else {
                    jw6 jw6VarB3 = zr4.a;
                    if (jw6VarB3 == null) {
                        iw6 iw6Var3 = new iw6("Outlined.Flag", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        h1g h1gVar3 = new h1g(-72057594037927936L);
                        q6b q6bVar = new q6b();
                        q6bVar.j(12.36f, 6.0f);
                        q6bVar.i(0.4f, 2.0f);
                        q6bVar.f(18.0f);
                        q6bVar.o(6.0f);
                        q6bVar.g(-3.36f);
                        q6bVar.i(-0.4f, -2.0f);
                        q6bVar.f(7.0f);
                        q6bVar.n(6.0f);
                        q6bVar.g(5.36f);
                        q6bVar.j(14.0f, 4.0f);
                        q6bVar.f(5.0f);
                        q6bVar.o(17.0f);
                        q6bVar.g(2.0f);
                        q6bVar.o(-7.0f);
                        q6bVar.g(5.6f);
                        q6bVar.i(0.4f, 2.0f);
                        q6bVar.g(7.0f);
                        q6bVar.n(6.0f);
                        q6bVar.g(-5.6f);
                        q6bVar.h(14.0f, 4.0f);
                        q6bVar.c();
                        iw6.a(iw6Var3, q6bVar.a, 0, h1gVar3);
                        jw6VarB3 = iw6Var3.b();
                        zr4.a = jw6VarB3;
                    }
                    rs6.a(jw6VarB3, null, null, 0L, uu5Var19, 48, 12);
                }
                break;
            case 19:
                uu5 uu5Var20 = (uu5) obj;
                int iIntValue20 = ((Integer) obj2).intValue();
                if (!uu5Var20.Y(iIntValue20 & 1, (iIntValue20 & 3) != 2)) {
                    uu5Var20.b0();
                } else {
                    rs6.a(h8e.E(), null, null, ((pl8) uu5Var20.k(sl8.a)).a.w, uu5Var20, 48, 4);
                }
                break;
            case 20:
                uu5 uu5Var21 = (uu5) obj;
                int iIntValue21 = ((Integer) obj2).intValue();
                if (!uu5Var21.Y(iIntValue21 & 1, (iIntValue21 & 3) != 2)) {
                    uu5Var21.b0();
                } else {
                    rs6.a(hoe.H(), ual.d0(R.string.cd_back, uu5Var21), null, 0L, uu5Var21, 0, 12);
                }
                break;
            case 21:
                uu5 uu5Var22 = (uu5) obj;
                int iIntValue22 = ((Integer) obj2).intValue();
                if (!uu5Var22.Y(iIntValue22 & 1, (iIntValue22 & 3) != 2)) {
                    uu5Var22.b0();
                } else {
                    r4c.a(ttf.p(pr9Var, 28.0f), 0L, 0.0f, 0L, 0, 0.0f, uu5Var22, 6, 62);
                }
                break;
            case 22:
                uu5 uu5Var23 = (uu5) obj;
                int iIntValue23 = ((Integer) obj2).intValue();
                if (!uu5Var23.Y(iIntValue23 & 1, (iIntValue23 & 3) != 2)) {
                    uu5Var23.b0();
                } else {
                    String strD2 = ual.d0(R.string.no_results_found, uu5Var23);
                    zk4 zk4Var3 = sl8.a;
                    r4h.b(strD2, null, ((pl8) uu5Var23.k(zk4Var3)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var23.k(zk4Var3)).b.k, uu5Var23, 0, 0, 131066);
                }
                break;
            case 23:
                uu5 uu5Var24 = (uu5) obj;
                int iIntValue24 = ((Integer) obj2).intValue();
                if (!uu5Var24.Y(iIntValue24 & 1, (iIntValue24 & 3) != 2)) {
                    uu5Var24.b0();
                } else {
                    r4c.a(ttf.p(pr9Var, 28.0f), 0L, 0.0f, 0L, 0, 0.0f, uu5Var24, 6, 62);
                }
                break;
            case 24:
                uu5 uu5Var25 = (uu5) obj;
                int iIntValue25 = ((Integer) obj2).intValue();
                if (!uu5Var25.Y(iIntValue25 & 1, (iIntValue25 & 3) != 2)) {
                    uu5Var25.b0();
                } else {
                    String strD3 = ual.d0(R.string.share_card_screen_artwork_empty, uu5Var25);
                    zk4 zk4Var4 = sl8.a;
                    r4h.b(strD3, null, ((pl8) uu5Var25.k(zk4Var4)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var25.k(zk4Var4)).b.k, uu5Var25, 0, 0, 131066);
                }
                break;
            case 25:
                uu5 uu5Var26 = (uu5) obj;
                int iIntValue26 = ((Integer) obj2).intValue();
                if (!uu5Var26.Y(iIntValue26 & 1, (iIntValue26 & 3) != 2)) {
                    uu5Var26.b0();
                } else {
                    r4h.b("https://...", null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var26, 6, 0, 262142);
                }
                break;
            case 26:
                uu5 uu5Var27 = (uu5) obj;
                int iIntValue27 = ((Integer) obj2).intValue();
                if (!uu5Var27.Y(iIntValue27 & 1, (iIntValue27 & 3) != 2)) {
                    uu5Var27.b0();
                } else {
                    rs6.a(cs4.J(), ual.d0(R.string.section_information, uu5Var27), ttf.p(pr9Var, 20.0f), ((pl8) uu5Var27.k(sl8.a)).a.q, uu5Var27, 384, 0);
                }
                break;
            case 27:
                uu5 uu5Var28 = (uu5) obj;
                int iIntValue28 = ((Integer) obj2).intValue();
                if (!uu5Var28.Y(iIntValue28 & 1, (iIntValue28 & 3) != 2)) {
                    uu5Var28.b0();
                } else {
                    rs6.a(hoe.H(), ual.d0(R.string.back, uu5Var28), null, 0L, uu5Var28, 0, 12);
                }
                break;
            case 28:
                uu5 uu5Var29 = (uu5) obj;
                int iIntValue29 = ((Integer) obj2).intValue();
                if (!uu5Var29.Y(iIntValue29 & 1, (iIntValue29 & 3) != 2)) {
                    uu5Var29.b0();
                } else {
                    r4h.b(ual.d0(R.string.backups_drive_restore_confirm_title, uu5Var29), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var29, 0, 0, 262142);
                }
                break;
            default:
                uu5 uu5Var30 = (uu5) obj;
                int iIntValue30 = ((Integer) obj2).intValue();
                if (!uu5Var30.Y(iIntValue30 & 1, (iIntValue30 & 3) != 2)) {
                    uu5Var30.b0();
                } else {
                    r4h.b(ual.d0(R.string.backups_drive_delete_title, uu5Var30), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var30, 0, 0, 262142);
                }
                break;
        }
        return woiVar;
    }
}
