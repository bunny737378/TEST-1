package defpackage;

import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class oo2 implements ut5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ oo2(byte b) {
        this.q = b;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        pr9 pr9Var = pr9.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                String str = (String) obj;
                ux5 ux5Var = (ux5) obj2;
                if (str.length() == 0) {
                    return ux5Var.toString();
                }
                return str + ", " + ux5Var;
            case 1:
                StringBuilder sb = (StringBuilder) obj;
                qr9 qr9Var = (qr9) obj2;
                if (sb.length() > 1) {
                    sb.append(", ");
                }
                sb.append(qr9Var);
                return sb;
            case 2:
                ((Integer) obj2).getClass();
                ez1.h(nal.K(1), (uu5) obj);
                return woiVar;
            case 3:
                ((Integer) obj2).getClass();
                cz1.M(nal.K(1), (uu5) obj);
                return woiVar;
            case 4:
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                }
                return woiVar;
            case 5:
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    uu5Var2.b0();
                }
                return woiVar;
            case 6:
                uu5 uu5Var3 = (uu5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    ayc.k(uu5Var3, ttf.p(pr9Var, 18.0f));
                } else {
                    uu5Var3.b0();
                }
                return woiVar;
            case 7:
                uu5 uu5Var4 = (uu5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (uu5Var4.Y(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    rs6.a(ez1.t(), null, ttf.p(pr9Var, 18.0f), 0L, uu5Var4, 48, 8);
                } else {
                    uu5Var4.b0();
                }
                return woiVar;
            case 8:
                uu5 uu5Var5 = (uu5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                if (!uu5Var5.Y(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    uu5Var5.b0();
                }
                return woiVar;
            case 9:
                uu5 uu5Var6 = (uu5) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                if (uu5Var6.Y(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    rs6.a(uh7.Q(), ual.d0(R.string.app_icon_locked, uu5Var6), ttf.p(leg.F0(pr9Var, 3.0f), 14.0f), ((pl8) uu5Var6.k(sl8.a)).a.s, uu5Var6, 0, 0);
                } else {
                    uu5Var6.b0();
                }
                return woiVar;
            case 10:
                uu5 uu5Var7 = (uu5) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                if (uu5Var7.Y(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    jw6 jw6VarB = hoe.y;
                    if (jw6VarB == null) {
                        iw6 iw6Var = new iw6("Rounded.AddLink", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        h1g h1gVar = new h1g(-72057594037927936L);
                        q6b q6bVar = new q6b();
                        q6bVar.j(9.0f, 11.0f);
                        q6bVar.g(6.0f);
                        q6bVar.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
                        q6bVar.o(0.0f);
                        q6bVar.e(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
                        q6bVar.f(9.0f);
                        q6bVar.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
                        q6bVar.o(0.0f);
                        q6bVar.d(8.0f, 11.45f, 8.45f, 11.0f, 9.0f, 11.0f);
                        lra.y(q6bVar, 20.93f, 12.0f, 20.93f, 12.0f);
                        q6bVar.e(0.62f, 0.0f, 1.07f, -0.59f, 0.93f, -1.19f);
                        q6bVar.d(21.32f, 8.62f, 19.35f, 7.0f, 17.0f, 7.0f);
                        q6bVar.g(-3.05f);
                        q6bVar.d(13.43f, 7.0f, 13.0f, 7.43f, 13.0f, 7.95f);
                        q6bVar.o(0.0f);
                        q6bVar.e(0.0f, 0.52f, 0.43f, 0.95f, 0.95f, 0.95f);
                        q6bVar.f(17.0f);
                        q6bVar.e(1.45f, 0.0f, 2.67f, 1.0f, 3.01f, 2.34f);
                        q6bVar.d(20.12f, 11.68f, 20.48f, 12.0f, 20.93f, 12.0f);
                        q6bVar.c();
                        q6bVar.j(3.96f, 11.38f);
                        q6bVar.d(4.24f, 9.91f, 5.62f, 8.9f, 7.12f, 8.9f);
                        q6bVar.i(2.93f, 0.0f);
                        q6bVar.d(10.57f, 8.9f, 11.0f, 8.47f, 11.0f, 7.95f);
                        q6bVar.o(0.0f);
                        q6bVar.d(11.0f, 7.43f, 10.57f, 7.0f, 10.05f, 7.0f);
                        q6bVar.h(7.22f, 7.0f);
                        q6bVar.e(-2.61f, 0.0f, -4.94f, 1.91f, -5.19f, 4.51f);
                        q6bVar.d(1.74f, 14.49f, 4.08f, 17.0f, 7.0f, 17.0f);
                        q6bVar.g(3.05f);
                        q6bVar.e(0.52f, 0.0f, 0.95f, -0.43f, 0.95f, -0.95f);
                        q6bVar.o(0.0f);
                        q6bVar.e(0.0f, -0.52f, -0.43f, -0.95f, -0.95f, -0.95f);
                        q6bVar.f(7.0f);
                        q6bVar.d(5.09f, 15.1f, 3.58f, 13.36f, 3.96f, 11.38f);
                        lra.y(q6bVar, 18.0f, 12.0f, 18.0f, 12.0f);
                        q6bVar.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
                        q6bVar.o(2.0f);
                        q6bVar.g(-2.0f);
                        q6bVar.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
                        q6bVar.o(0.0f);
                        q6bVar.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
                        q6bVar.g(2.0f);
                        q6bVar.o(2.0f);
                        q6bVar.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
                        q6bVar.g(0.0f);
                        q6bVar.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
                        q6bVar.o(-2.0f);
                        q6bVar.g(2.0f);
                        q6bVar.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
                        q6bVar.o(0.0f);
                        q6bVar.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
                        q6bVar.g(-2.0f);
                        q6bVar.o(-2.0f);
                        q6bVar.d(19.0f, 12.45f, 18.55f, 12.0f, 18.0f, 12.0f);
                        q6bVar.c();
                        iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
                        jw6VarB = iw6Var.b();
                        hoe.y = jw6VarB;
                    }
                    rs6.a(jw6VarB, ual.d0(R.string.custom_image_use_url, uu5Var7), null, 0L, uu5Var7, 0, 12);
                } else {
                    uu5Var7.b0();
                }
                return woiVar;
            case 11:
                uu5 uu5Var8 = (uu5) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                if (uu5Var8.Y(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    rs6.a(hoe.H(), ual.d0(R.string.cd_back, uu5Var8), null, 0L, uu5Var8, 0, 12);
                } else {
                    uu5Var8.b0();
                }
                return woiVar;
            case 12:
                uu5 uu5Var9 = (uu5) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                if (!uu5Var9.Y(iIntValue9 & 1, (iIntValue9 & 3) != 2)) {
                    uu5Var9.b0();
                }
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                uu5 uu5Var10 = (uu5) obj;
                int iIntValue10 = ((Integer) obj2).intValue();
                if (!uu5Var10.Y(iIntValue10 & 1, (iIntValue10 & 3) != 2)) {
                    uu5Var10.b0();
                }
                return woiVar;
            case 14:
                uu5 uu5Var11 = (uu5) obj;
                int iIntValue11 = ((Integer) obj2).intValue();
                if (!uu5Var11.Y(iIntValue11 & 1, (iIntValue11 & 3) != 2)) {
                    uu5Var11.b0();
                }
                return woiVar;
            case 15:
                uu5 uu5Var12 = (uu5) obj;
                int iIntValue12 = ((Integer) obj2).intValue();
                if (uu5Var12.Y(iIntValue12 & 1, (iIntValue12 & 3) != 2)) {
                    rs6.a(cs4.K(), null, ttf.p(pr9Var, 20.0f), ((pl8) uu5Var12.k(sl8.a)).a.s, uu5Var12, 432, 0);
                } else {
                    uu5Var12.b0();
                }
                return woiVar;
            case 16:
                uu5 uu5Var13 = (uu5) obj;
                int iIntValue13 = ((Integer) obj2).intValue();
                if (uu5Var13.Y(iIntValue13 & 1, (iIntValue13 & 3) != 2)) {
                    rs6.a(cz1.f0(), ual.d0(R.string.clear, uu5Var13), ttf.p(pr9Var, 18.0f), 0L, uu5Var13, 0, 8);
                } else {
                    uu5Var13.b0();
                }
                return woiVar;
            case 17:
                uu5 uu5Var14 = (uu5) obj;
                int iIntValue14 = ((Integer) obj2).intValue();
                if (uu5Var14.Y(iIntValue14 & 1, (iIntValue14 & 3) != 2)) {
                    rs6.a(hoe.H(), ual.d0(R.string.cd_back, uu5Var14), null, 0L, uu5Var14, 0, 12);
                } else {
                    uu5Var14.b0();
                }
                return woiVar;
            case 18:
                uu5 uu5Var15 = (uu5) obj;
                int iIntValue15 = ((Integer) obj2).intValue();
                if (uu5Var15.Y(iIntValue15 & 1, (iIntValue15 & 3) != 2)) {
                    rs6.a(lt4.D(), ual.d0(R.string.settings_local_restore_from_file, uu5Var15), null, 0L, uu5Var15, 0, 12);
                } else {
                    uu5Var15.b0();
                }
                return woiVar;
            case 19:
                uu5 uu5Var16 = (uu5) obj;
                int iIntValue16 = ((Integer) obj2).intValue();
                if (uu5Var16.Y(iIntValue16 & 1, (iIntValue16 & 3) != 2)) {
                    r4h.b(ual.d0(R.string.settings_local_restore_confirm_title, uu5Var16), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var16, 0, 0, 262142);
                } else {
                    uu5Var16.b0();
                }
                return woiVar;
            case 20:
                uu5 uu5Var17 = (uu5) obj;
                int iIntValue17 = ((Integer) obj2).intValue();
                if (uu5Var17.Y(iIntValue17 & 1, (iIntValue17 & 3) != 2)) {
                    r4h.b(ual.d0(R.string.settings_local_backup_delete_title, uu5Var17), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var17, 0, 0, 262142);
                } else {
                    uu5Var17.b0();
                }
                return woiVar;
            case 21:
                uu5 uu5Var18 = (uu5) obj;
                int iIntValue18 = ((Integer) obj2).intValue();
                if (uu5Var18.Y(iIntValue18 & 1, (iIntValue18 & 3) != 2)) {
                    r4h.b(ual.d0(R.string.settings_local_backup_delete_message, uu5Var18), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var18, 0, 0, 262142);
                } else {
                    uu5Var18.b0();
                }
                return woiVar;
            case 22:
                uu5 uu5Var19 = (uu5) obj;
                int iIntValue19 = ((Integer) obj2).intValue();
                if (uu5Var19.Y(iIntValue19 & 1, (iIntValue19 & 3) != 2)) {
                    rs6.a(wj7.F(), ual.d0(R.string.more_options, uu5Var19), null, ((pl8) uu5Var19.k(sl8.a)).a.s, uu5Var19, 0, 4);
                } else {
                    uu5Var19.b0();
                }
                return woiVar;
            case 23:
                uu5 uu5Var20 = (uu5) obj;
                int iIntValue20 = ((Integer) obj2).intValue();
                if (uu5Var20.Y(iIntValue20 & 1, (iIntValue20 & 3) != 2)) {
                    r4h.b(ual.d0(R.string.share, uu5Var20), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var20, 0, 0, 262142);
                } else {
                    uu5Var20.b0();
                }
                return woiVar;
            case 24:
                uu5 uu5Var21 = (uu5) obj;
                int iIntValue21 = ((Integer) obj2).intValue();
                if (uu5Var21.Y(iIntValue21 & 1, (iIntValue21 & 3) != 2)) {
                    jw6 jw6VarB2 = s6e.b;
                    if (jw6VarB2 == null) {
                        iw6 iw6Var2 = new iw6("Outlined.Share", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        h1g h1gVar2 = new h1g(-72057594037927936L);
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
                        q6bVarI.m(2.92f, -1.31f, 2.92f, -2.92f);
                        q6bVarI.e(0.0f, -1.61f, -1.31f, -2.92f, -2.92f, -2.92f);
                        q6bVarI.c();
                        q6bVarI.j(18.0f, 4.0f);
                        q6bVarI.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
                        q6bVarI.m(-0.45f, 1.0f, -1.0f, 1.0f);
                        q6bVarI.m(-1.0f, -0.45f, -1.0f, -1.0f);
                        q6bVarI.m(0.45f, -1.0f, 1.0f, -1.0f);
                        q6bVarI.c();
                        q6bVarI.j(6.0f, 13.0f);
                        q6bVarI.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
                        q6bVarI.m(0.45f, -1.0f, 1.0f, -1.0f);
                        q6bVarI.m(1.0f, 0.45f, 1.0f, 1.0f);
                        q6bVarI.m(-0.45f, 1.0f, -1.0f, 1.0f);
                        q6bVarI.c();
                        q6bVarI.j(18.0f, 20.02f);
                        q6bVarI.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
                        q6bVarI.m(0.45f, -1.0f, 1.0f, -1.0f);
                        q6bVarI.m(1.0f, 0.45f, 1.0f, 1.0f);
                        q6bVarI.m(-0.45f, 1.0f, -1.0f, 1.0f);
                        q6bVarI.c();
                        iw6.a(iw6Var2, q6bVarI.a, 0, h1gVar2);
                        jw6VarB2 = iw6Var2.b();
                        s6e.b = jw6VarB2;
                    }
                    rs6.a(jw6VarB2, null, null, 0L, uu5Var21, 48, 12);
                } else {
                    uu5Var21.b0();
                }
                return woiVar;
            case 25:
                uu5 uu5Var22 = (uu5) obj;
                int iIntValue22 = ((Integer) obj2).intValue();
                if (uu5Var22.Y(iIntValue22 & 1, (iIntValue22 & 3) != 2)) {
                    r4h.b(ual.d0(R.string.backups_drive_download, uu5Var22), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var22, 0, 0, 262142);
                } else {
                    uu5Var22.b0();
                }
                return woiVar;
            case 26:
                uu5 uu5Var23 = (uu5) obj;
                int iIntValue23 = ((Integer) obj2).intValue();
                if (uu5Var23.Y(iIntValue23 & 1, (iIntValue23 & 3) != 2)) {
                    rs6.a(ez1.z(), null, null, 0L, uu5Var23, 48, 12);
                } else {
                    uu5Var23.b0();
                }
                return woiVar;
            case 27:
                uu5 uu5Var24 = (uu5) obj;
                int iIntValue24 = ((Integer) obj2).intValue();
                if (uu5Var24.Y(iIntValue24 & 1, (iIntValue24 & 3) != 2)) {
                    r4h.b(ual.d0(R.string.delete, uu5Var24), null, ((pl8) uu5Var24.k(sl8.a)).a.w, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var24, 0, 0, 262138);
                } else {
                    uu5Var24.b0();
                }
                return woiVar;
            case 28:
                uu5 uu5Var25 = (uu5) obj;
                int iIntValue25 = ((Integer) obj2).intValue();
                if (uu5Var25.Y(iIntValue25 & 1, (iIntValue25 & 3) != 2)) {
                    rs6.a(ez1.x(), null, null, ((pl8) uu5Var25.k(sl8.a)).a.w, uu5Var25, 48, 4);
                } else {
                    uu5Var25.b0();
                }
                return woiVar;
            default:
                uu5 uu5Var26 = (uu5) obj;
                int iIntValue26 = ((Integer) obj2).intValue();
                if (uu5Var26.Y(iIntValue26 & 1, (iIntValue26 & 3) != 2)) {
                    rs6.a(cz1.f0(), ual.d0(R.string.close, uu5Var26), null, -4294967296L, uu5Var26, 3072, 4);
                } else {
                    uu5Var26.b0();
                }
                return woiVar;
        }
    }

    public /* synthetic */ oo2(int i, byte b) {
        this.q = b;
    }
}
