package defpackage;

import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j5 implements vt5 {
    public final /* synthetic */ byte q;

    private final Object a(Object obj, Object obj2, Object obj3) {
        ak akVar = (ak) obj;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        akVar.getClass();
        zk zkVar = akVar.a;
        String str = akVar.c;
        if ((iIntValue & 6) == 0) {
            iIntValue |= uu5Var.g(akVar) ? 4 : 2;
        }
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 19) != 18)) {
            jw6 jw6VarC = jz1.C();
            String strE0 = ual.e0(R.string.settings_sync_deletions, new Object[]{str}, uu5Var);
            String strE1 = ual.e0(R.string.settings_sync_deletions_desc, new Object[]{str}, uu5Var);
            boolean z = false;
            boolean z2 = zkVar.f;
            if ((iIntValue & 14) == 4) {
                z = true;
            }
            Object objT = uu5Var.T();
            if (z || objT == a13.a) {
                objT = new dz2(akVar, (byte) 7);
                uu5Var.t0(objT);
            }
            dbg.w(jw6VarC, strE0, strE1, z2, (gt5) objT, !zkVar.m, uu5Var, 0, 0);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object c(Object obj, Object obj2, Object obj3) {
        ak akVar = (ak) obj;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        akVar.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= uu5Var.g(akVar) ? 4 : 2;
        }
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 19) != 18)) {
            jw6 jw6VarB = h6e.e;
            if (jw6VarB == null) {
                iw6 iw6Var = new iw6("Outlined.Tab", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                h1g h1gVar = new h1g(-72057594037927936L);
                q6b q6bVarE = cg5.e(21.0f, 3.0f, 3.0f, 3.0f);
                q6bVarE.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                q6bVarE.o(14.0f);
                q6bVarE.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                q6bVarE.g(18.0f);
                q6bVarE.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                q6bVarE.h(23.0f, 5.0f);
                q6bVarE.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                lra.y(q6bVarE, 21.0f, 19.0f, 3.0f, 19.0f);
                q6bVarE.h(3.0f, 5.0f);
                q6bVarE.g(10.0f);
                q6bVarE.o(4.0f);
                q6bVarE.g(8.0f);
                q6bVarE.o(10.0f);
                q6bVarE.c();
                iw6.a(iw6Var, q6bVarE.a, 0, h1gVar);
                jw6VarB = iw6Var.b();
                h6e.e = jw6VarB;
            }
            dbg.o(jw6VarB, ual.d0(R.string.reorder_progress_tabs_title, uu5Var), ual.d0(R.string.reorder_progress_tabs_description, uu5Var), akVar.f.b, uu5Var, 0);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object e(Object obj, Object obj2, Object obj3) {
        ak akVar = (ak) obj;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        akVar.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= uu5Var.g(akVar) ? 4 : 2;
        }
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 19) != 18)) {
            dbg.o(fcb.E(), ual.d0(R.string.reorder_profile_sections_title, uu5Var), ual.d0(R.string.reorder_profile_sections_description, uu5Var), akVar.f.c, uu5Var, 0);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object f(Object obj, Object obj2, Object obj3) {
        ak akVar = (ak) obj;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        akVar.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= uu5Var.g(akVar) ? 4 : 2;
        }
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 19) != 18)) {
            dbg.o(s6e.G(), ual.d0(R.string.reorder_rating_sources_title, uu5Var), ual.d0(R.string.reorder_rating_sources_description, uu5Var), akVar.f.d, uu5Var, 0);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object h(Object obj, Object obj2, Object obj3) {
        ak akVar = (ak) obj;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        akVar.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= uu5Var.g(akVar) ? 4 : 2;
        }
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 19) != 18)) {
            jw6 jw6VarB = xuh.b;
            if (jw6VarB == null) {
                iw6 iw6Var = new iw6("Outlined.ViewAgenda", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                h1g h1gVar = new h1g(-72057594037927936L);
                q6b q6bVar = new q6b();
                q6bVar.j(19.0f, 13.0f);
                q6bVar.f(5.0f);
                q6bVar.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                q6bVar.o(4.0f);
                q6bVar.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                q6bVar.g(14.0f);
                q6bVar.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                q6bVar.o(-4.0f);
                q6bVar.d(21.0f, 13.9f, 20.1f, 13.0f, 19.0f, 13.0f);
                q6bVar.c();
                q6bVar.j(19.0f, 19.0f);
                q6bVar.f(5.0f);
                q6bVar.o(-4.0f);
                q6bVar.g(14.0f);
                q6bVar.n(19.0f);
                q6bVar.c();
                iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
                h1g h1gVar2 = new h1g(-72057594037927936L);
                q6b q6bVar2 = new q6b();
                q6bVar2.j(19.0f, 3.0f);
                q6bVar2.f(5.0f);
                q6bVar2.d(3.9f, 3.0f, 3.0f, 3.9f, 3.0f, 5.0f);
                q6bVar2.o(4.0f);
                q6bVar2.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                q6bVar2.g(14.0f);
                q6bVar2.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                q6bVar2.n(5.0f);
                q6bVar2.d(21.0f, 3.9f, 20.1f, 3.0f, 19.0f, 3.0f);
                q6bVar2.c();
                q6bVar2.j(19.0f, 9.0f);
                q6bVar2.f(5.0f);
                q6bVar2.n(5.0f);
                q6bVar2.g(14.0f);
                q6bVar2.n(9.0f);
                q6bVar2.c();
                iw6.a(iw6Var, q6bVar2.a, 0, h1gVar2);
                jw6VarB = iw6Var.b();
                xuh.b = jw6VarB;
            }
            dbg.o(jw6VarB, ual.d0(R.string.reorder_detail_sections_title, uu5Var), ual.d0(R.string.reorder_detail_sections_description, uu5Var), akVar.f.e, uu5Var, 0);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object k(Object obj, Object obj2, Object obj3) {
        ak akVar = (ak) obj;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        akVar.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= uu5Var.g(akVar) ? 4 : 2;
        }
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 19) != 18)) {
            jw6 jw6VarB = sy1.d;
            if (jw6VarB == null) {
                iw6 iw6Var = new iw6("Outlined.Category", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                h1g h1gVar = new h1g(-72057594037927936L);
                q6b q6bVar = new q6b();
                q6bVar.j(12.0f, 2.0f);
                q6bVar.i(-5.5f, 9.0f);
                q6bVar.g(11.0f);
                tb2.y(q6bVar, 12.0f, 2.0f, 12.0f, 5.84f);
                q6bVar.h(13.93f, 9.0f);
                q6bVar.g(-3.87f);
                q6bVar.h(12.0f, 5.84f);
                q6bVar.c();
                q6bVar.j(17.5f, 13.0f);
                q6bVar.e(-2.49f, 0.0f, -4.5f, 2.01f, -4.5f, 4.5f);
                q6bVar.m(2.01f, 4.5f, 4.5f, 4.5f);
                q6bVar.m(4.5f, -2.01f, 4.5f, -4.5f);
                q6bVar.m(-2.01f, -4.5f, -4.5f, -4.5f);
                q6bVar.c();
                q6bVar.j(17.5f, 20.0f);
                q6bVar.e(-1.38f, 0.0f, -2.5f, -1.12f, -2.5f, -2.5f);
                q6bVar.m(1.12f, -2.5f, 2.5f, -2.5f);
                q6bVar.m(2.5f, 1.12f, 2.5f, 2.5f);
                q6bVar.m(-1.12f, 2.5f, -2.5f, 2.5f);
                q6bVar.c();
                q6bVar.j(3.0f, 21.5f);
                q6bVar.g(8.0f);
                q6bVar.o(-8.0f);
                ee6.o(q6bVar, 3.0f, 13.5f, 8.0f);
                cg5.B(q6bVar, 5.0f, 15.5f, 4.0f, 4.0f);
                ee6.o(q6bVar, 5.0f, 19.5f, -4.0f);
                iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
                jw6VarB = iw6Var.b();
                sy1.d = jw6VarB;
            }
            dbg.o(jw6VarB, ual.d0(R.string.content_types_title, uu5Var), ual.d0(R.string.content_types_description, uu5Var), akVar.f.f, uu5Var, 0);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object l(Object obj, Object obj2, Object obj3) {
        String strE0;
        boolean z;
        ak akVar = (ak) obj;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        akVar.getClass();
        boolean z2 = akVar.e;
        if ((iIntValue & 6) == 0) {
            iIntValue |= uu5Var.g(akVar) ? 4 : 2;
        }
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 19) != 18)) {
            wp7 wp7Var = akVar.a.n;
            if (e77.i(wp7Var, vp7.a)) {
                uu5Var.i0(-1558467749);
                dbg.n(0, uu5Var, ual.d0(R.string.settings_legacy_backup_not_signed_in, uu5Var));
                uu5Var.r(false);
            } else if (e77.i(wp7Var, tp7.a)) {
                uu5Var.i0(-1558462890);
                dbg.n(0, uu5Var, ual.d0(R.string.settings_legacy_backup_checking, uu5Var));
                uu5Var.r(false);
            } else if (e77.i(wp7Var, up7.a)) {
                uu5Var.i0(-1558458153);
                dbg.n(0, uu5Var, ual.d0(R.string.settings_legacy_backup_not_found, uu5Var));
                uu5Var.r(false);
            } else {
                if (!(wp7Var instanceof sp7)) {
                    throw q8k.g(-1558468921, uu5Var, false);
                }
                uu5Var.i0(-1067371060);
                mj4 mj4Var = ((sp7) wp7Var).a;
                String str = mj4Var.e;
                long j = mj4Var.c;
                long j2 = mj4Var.d;
                if (str != null) {
                    uu5Var.i0(-1067231715);
                    strE0 = ual.e0(R.string.settings_legacy_backup_meta, new Object[]{str, a7e.O0(j2), a7e.P0(j)}, uu5Var);
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(-1066879586);
                    strE0 = ual.e0(R.string.settings_legacy_backup_meta_no_version, new Object[]{a7e.O0(j2), a7e.P0(j)}, uu5Var);
                    uu5Var.r(false);
                }
                dbg.n(0, uu5Var, strE0);
                jw6 jw6VarB = cs4.u;
                int i = iIntValue;
                if (jw6VarB != null) {
                    z = true;
                } else {
                    iw6 iw6Var = new iw6("Outlined.FileDownload", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    z = true;
                    h1g h1gVar = new h1g(-72057594037927936L);
                    q6b q6bVar = new q6b();
                    q6bVar.j(18.0f, 15.0f);
                    q6bVar.o(3.0f);
                    q6bVar.f(6.0f);
                    q6bVar.o(-3.0f);
                    q6bVar.f(4.0f);
                    q6bVar.o(3.0f);
                    q6bVar.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                    q6bVar.g(12.0f);
                    q6bVar.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                    q6bVar.o(-3.0f);
                    q6bVar.f(18.0f);
                    q6bVar.c();
                    q6bVar.j(17.0f, 11.0f);
                    q6bVar.i(-1.41f, -1.41f);
                    q6bVar.h(13.0f, 12.17f);
                    q6bVar.n(4.0f);
                    q6bVar.g(-2.0f);
                    q6bVar.o(8.17f);
                    q6bVar.h(8.41f, 9.59f);
                    q6bVar.h(7.0f, 11.0f);
                    bvc.t(q6bVar, 5.0f, 5.0f, 17.0f, 11.0f);
                    iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
                    jw6VarB = iw6Var.b();
                    cs4.u = jw6VarB;
                }
                String strD0 = ual.d0(R.string.settings_legacy_backup_export_title, uu5Var);
                String strD1 = ual.d0(R.string.settings_legacy_backup_export_desc, uu5Var);
                boolean z3 = !z2;
                boolean zI = ((i & 14) == 4 ? z : false) | uu5Var.i(mj4Var);
                Object objT = uu5Var.T();
                if (zI || objT == a13.a) {
                    objT = new m12(akVar, mj4Var, (byte) 7);
                    uu5Var.t0(objT);
                }
                dbg.a(0, (et5) objT, uu5Var, jw6VarB, strD0, strD1, z3);
                jw6 jw6VarB2 = a7e.a;
                if (jw6VarB2 == null) {
                    iw6 iw6Var2 = new iw6("Outlined.SettingsBackupRestore", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    h1g h1gVar2 = new h1g(-72057594037927936L);
                    q6b q6bVarI = tb2.i(14.0f, 12.0f);
                    q6bVarI.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                    q6bVarI.m(-2.0f, 0.9f, -2.0f, 2.0f);
                    q6bVarI.m(0.9f, 2.0f, 2.0f, 2.0f);
                    q6bVarI.m(2.0f, -0.9f, 2.0f, -2.0f);
                    q6bVarI.c();
                    q6bVarI.j(12.0f, 3.0f);
                    q6bVarI.e(-4.97f, 0.0f, -9.0f, 4.03f, -9.0f, 9.0f);
                    q6bVarI.h(0.0f, 12.0f);
                    q6bVarI.i(4.0f, 4.0f);
                    q6bVarI.i(4.0f, -4.0f);
                    q6bVarI.h(5.0f, 12.0f);
                    q6bVarI.e(0.0f, -3.87f, 3.13f, -7.0f, 7.0f, -7.0f);
                    q6bVarI.m(7.0f, 3.13f, 7.0f, 7.0f);
                    q6bVarI.m(-3.13f, 7.0f, -7.0f, 7.0f);
                    q6bVarI.e(-1.51f, 0.0f, -2.91f, -0.49f, -4.06f, -1.3f);
                    q6bVarI.i(-1.42f, 1.44f);
                    q6bVarI.d(8.04f, 20.3f, 9.94f, 21.0f, 12.0f, 21.0f);
                    q6bVarI.e(4.97f, 0.0f, 9.0f, -4.03f, 9.0f, -9.0f);
                    q6bVarI.m(-4.03f, -9.0f, -9.0f, -9.0f);
                    q6bVarI.c();
                    iw6.a(iw6Var2, q6bVarI.a, 0, h1gVar2);
                    jw6VarB2 = iw6Var2.b();
                    a7e.a = jw6VarB2;
                }
                dbg.a(0, akVar.h, uu5Var, jw6VarB2, ual.d0(R.string.settings_legacy_backup_restore_title, uu5Var), ual.d0(R.string.settings_legacy_backup_restore_desc, uu5Var), z3);
                uu5Var.r(false);
            }
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object m(Object obj, Object obj2, Object obj3) {
        boolean z;
        ak akVar = (ak) obj;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        akVar.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= uu5Var.g(akVar) ? 4 : 2;
        }
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 19) != 18)) {
            jw6 jw6VarB = as4.b;
            if (jw6VarB != null) {
                z = false;
            } else {
                iw6 iw6Var = new iw6("Outlined.Gradient", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                h1g h1gVar = new h1g(-72057594037927936L);
                q6b q6bVar = new q6b();
                q6bVar.j(11.0f, 9.0f);
                q6bVar.g(2.0f);
                q6bVar.o(2.0f);
                q6bVar.g(-2.0f);
                tb2.y(q6bVar, 11.0f, 9.0f, 9.0f, 11.0f);
                q6bVar.g(2.0f);
                q6bVar.o(2.0f);
                q6bVar.h(9.0f, 13.0f);
                q6bVar.o(-2.0f);
                q6bVar.c();
                q6bVar.j(13.0f, 11.0f);
                q6bVar.g(2.0f);
                q6bVar.o(2.0f);
                q6bVar.g(-2.0f);
                q6bVar.o(-2.0f);
                q6bVar.c();
                cg5.B(q6bVar, 15.0f, 9.0f, 2.0f, 2.0f);
                q6bVar.g(-2.0f);
                q6bVar.h(15.0f, 9.0f);
                q6bVar.c();
                cg5.B(q6bVar, 7.0f, 9.0f, 2.0f, 2.0f);
                cg5.x(q6bVar, 7.0f, 11.0f, 7.0f, 9.0f);
                q6bVar.j(19.0f, 3.0f);
                q6bVar.h(5.0f, 3.0f);
                q6bVar.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                q6bVar.o(14.0f);
                q6bVar.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                q6bVar.g(14.0f);
                q6bVar.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                q6bVar.h(21.0f, 5.0f);
                q6bVar.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                lra.y(q6bVar, 9.0f, 18.0f, 7.0f, 18.0f);
                q6bVar.o(-2.0f);
                q6bVar.g(2.0f);
                q6bVar.o(2.0f);
                q6bVar.c();
                cg5.B(q6bVar, 13.0f, 18.0f, -2.0f, -2.0f);
                q6bVar.g(2.0f);
                q6bVar.o(2.0f);
                q6bVar.c();
                q6bVar.j(17.0f, 18.0f);
                q6bVar.g(-2.0f);
                q6bVar.o(-2.0f);
                q6bVar.g(2.0f);
                q6bVar.o(2.0f);
                q6bVar.c();
                cg5.B(q6bVar, 19.0f, 11.0f, -2.0f, 2.0f);
                q6bVar.g(2.0f);
                q6bVar.o(2.0f);
                q6bVar.g(-2.0f);
                q6bVar.o(-2.0f);
                q6bVar.g(-2.0f);
                q6bVar.o(2.0f);
                q6bVar.g(-2.0f);
                q6bVar.o(-2.0f);
                q6bVar.g(-2.0f);
                q6bVar.o(2.0f);
                q6bVar.h(9.0f, 15.0f);
                q6bVar.o(-2.0f);
                q6bVar.h(7.0f, 13.0f);
                q6bVar.o(2.0f);
                q6bVar.h(5.0f, 15.0f);
                q6bVar.o(-2.0f);
                q6bVar.g(2.0f);
                q6bVar.o(-2.0f);
                q6bVar.h(5.0f, 11.0f);
                tb2.C(q6bVar, 5.0f, 5.0f, 14.0f, 6.0f);
                z = false;
                iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
                jw6VarB = iw6Var.b();
                as4.b = jw6VarB;
            }
            String strD0 = ual.d0(R.string.settings_show_gradients_title, uu5Var);
            String strD1 = ual.d0(R.string.settings_show_gradients_desc, uu5Var);
            boolean z2 = akVar.a.h;
            if ((iIntValue & 14) == 4) {
                z = true;
            }
            Object objT = uu5Var.T();
            if (z || objT == a13.a) {
                objT = new dz2(akVar, (byte) 4);
                uu5Var.t0(objT);
            }
            dbg.w(jw6VarB, strD0, strD1, z2, (gt5) objT, false, uu5Var, 0, 32);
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
            ayc.k(uu5Var, ttf.p(pr9.q, 18.0f));
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        boolean z;
        int i;
        int i2;
        boolean z2;
        boolean z3;
        String strL;
        byte b = this.q;
        pr9 pr9Var = pr9.q;
        jy1 jy1Var = a13.a;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ab9 ab9Var = (ab9) obj;
                int iN0 = ab9Var.N0(10.0f);
                int i3 = iN0 << 1;
                lib libVarI = ((sa9) obj2).I(h63.i(i3, 0, ((g63) obj3).a));
                return ab9Var.a0(libVarI.q - i3, libVarI.t, np4.q, new l5(libVarI, iN0, (byte) 0));
            case 1:
                ab9 ab9Var2 = (ab9) obj;
                int iN1 = ab9Var2.N0(10.0f);
                int i4 = iN1 << 1;
                lib libVarI2 = ((sa9) obj2).I(h63.i(0, i4, ((g63) obj3).a));
                return ab9Var2.a0(libVarI2.q, libVarI2.t - i4, np4.q, new l5(libVarI2, iN1, (byte) 1));
            case 2:
                dw6 dw6Var = (dw6) obj;
                uu5 uu5Var = (uu5) obj2;
                ((Integer) obj3).getClass();
                dw6Var.getClass();
                uu5Var.i0(539225494);
                int iOrdinal = dw6Var.ordinal();
                if (iOrdinal == 0) {
                    z = false;
                    i = -1495340810;
                    i2 = R.string.posters;
                } else {
                    if (iOrdinal != 1) {
                        throw q8k.g(-1495342327, uu5Var, false);
                    }
                    i = -1495338408;
                    i2 = R.string.backdrops;
                    z = false;
                }
                String strL2 = cg5.l(uu5Var, i, i2, uu5Var, z);
                uu5Var.r(z);
                return strL2;
            case 3:
                kf0 kf0Var = (kf0) obj;
                uu5 uu5Var2 = (uu5) obj2;
                ((Integer) obj3).intValue();
                kf0Var.getClass();
                uu5Var2.i0(-357473494);
                String strL0 = o7g.l0(kf0Var, uu5Var2);
                uu5Var2.r(false);
                return strL0;
            case 4:
                m71 m71Var = (m71) obj;
                uu5 uu5Var3 = (uu5) obj2;
                ((Integer) obj3).getClass();
                m71Var.getClass();
                uu5Var3.i0(-713330507);
                String strD0 = ual.d0(m71Var == m71.q ? R.string.backups_tab_device : R.string.backups_tab_drive, uu5Var3);
                uu5Var3.r(false);
                return strD0;
            case 5:
                lib libVarI3 = ((sa9) obj2).I(((g63) obj3).a);
                return ((ab9) obj).X(libVarI3.q, libVarI3.t, np4.q, new p60((byte) 26), new r20(libVarI3, (byte) 2));
            case 6:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                uu5 uu5Var4 = (uu5) obj2;
                ((Integer) obj3).getClass();
                uu5Var4.i0(667705766);
                String strD1 = ual.d0(zBooleanValue ? R.string.comments : R.string.blocked_tab_users, uu5Var4);
                uu5Var4.r(false);
                return strD1;
            case 7:
                uu5 uu5Var5 = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if (uu5Var5.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    ra2.i(uu5Var5);
                    Object objT = uu5Var5.T();
                    if (objT == jy1Var) {
                        objT = tl8.B(null);
                        uu5Var5.t0(objT);
                    }
                    e4a e4aVar = (e4a) objT;
                    wa9 wa9VarC = tn1.c(xe8.y, false);
                    int iHashCode = Long.hashCode(uu5Var5.U);
                    scb scbVarM = uu5Var5.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var5, pr9Var);
                    u03.d.getClass();
                    uu5Var5.m0();
                    if (uu5Var5.T) {
                        uu5Var5.l(ci7.l0);
                    } else {
                        uu5Var5.w0();
                    }
                    tl8.P(akd.y, uu5Var5, wa9VarC);
                    tl8.P(akd.x, uu5Var5, scbVarM);
                    tl8.P(akd.z, uu5Var5, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var5);
                    tl8.P(akd.w, uu5Var5, sr9VarF0);
                    ut5 ut5Var = (ut5) e4aVar.getValue();
                    if (ut5Var == null) {
                        uu5Var5.i0(-657207800);
                        z2 = false;
                    } else {
                        z2 = false;
                        uu5Var5.i0(671536409);
                        ut5Var.p(uu5Var5, 0);
                    }
                    uu5Var5.r(z2);
                    uu5Var5.r(true);
                } else {
                    uu5Var5.b0();
                }
                return woiVar;
            case 8:
                uu5 uu5Var6 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (uu5Var6.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    sr9 sr9VarG0 = leg.G0(pr9Var, 8.0f, 4.0f);
                    bo2 bo2VarA = zn2.a(new ee0(4.0f, true, new ds()), xe8.G, uu5Var6, 6);
                    int iHashCode2 = Long.hashCode(uu5Var6.U);
                    scb scbVarM2 = uu5Var6.m();
                    sr9 sr9VarF1 = v7h.f0(uu5Var6, sr9VarG0);
                    u03.d.getClass();
                    uu5Var6.m0();
                    if (uu5Var6.T) {
                        uu5Var6.l(ci7.l0);
                    } else {
                        uu5Var6.w0();
                    }
                    tl8.P(akd.y, uu5Var6, bo2VarA);
                    tl8.P(akd.x, uu5Var6, scbVarM2);
                    tl8.P(akd.z, uu5Var6, Integer.valueOf(iHashCode2));
                    tl8.K(uu5Var6);
                    tl8.P(akd.w, uu5Var6, sr9VarF1);
                    String strD2 = ual.d0(R.string.usage_footer, uu5Var6);
                    zk4 zk4Var = sl8.a;
                    r4h.b(strD2, null, ((pl8) uu5Var6.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var6.k(zk4Var)).b.l, uu5Var6, 0, 0, 131066);
                    r4h.b(ual.d0(R.string.limits_nudge_consequence, uu5Var6), null, ((pl8) uu5Var6.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var6.k(zk4Var)).b.l, uu5Var6, 0, 0, 131066);
                    uu5Var6.r(true);
                } else {
                    uu5Var6.b0();
                }
                return woiVar;
            case 9:
                uu5 uu5Var7 = (uu5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((yhd) obj).getClass();
                if (uu5Var7.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    r4h.b(ual.d0(R.string.retry, uu5Var7), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var7, 0, 0, 262142);
                } else {
                    uu5Var7.b0();
                }
                return woiVar;
            case 10:
                ak akVar = (ak) obj;
                uu5 uu5Var8 = (uu5) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                akVar.getClass();
                if ((iIntValue4 & 6) == 0) {
                    iIntValue4 |= uu5Var8.g(akVar) ? 4 : 2;
                }
                if (uu5Var8.Y(iIntValue4 & 1, (iIntValue4 & 19) != 18)) {
                    jw6 jw6VarB = s6e.e;
                    if (jw6VarB == null) {
                        iw6 iw6Var = new iw6("Outlined.SortByAlpha", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        h1g h1gVar = new h1g(-72057594037927936L);
                        q6b q6bVar = new q6b();
                        q6bVar.j(14.94f, 4.66f);
                        q6bVar.g(-4.72f);
                        q6bVar.i(2.36f, -2.36f);
                        q6bVar.i(2.36f, 2.36f);
                        q6bVar.c();
                        q6bVar.j(10.25f, 19.37f);
                        q6bVar.g(4.66f);
                        tb2.B(q6bVar, -2.33f, 2.33f, -2.33f, -2.33f);
                        q6bVar.j(6.1f, 6.27f);
                        q6bVar.h(1.6f, 17.73f);
                        q6bVar.g(1.84f);
                        q6bVar.i(0.92f, -2.45f);
                        q6bVar.g(5.11f);
                        q6bVar.i(0.92f, 2.45f);
                        q6bVar.g(1.84f);
                        cg5.x(q6bVar, 7.74f, 6.27f, 6.1f, 6.27f);
                        q6bVar.j(4.97f, 13.64f);
                        q6bVar.i(1.94f, -5.18f);
                        bvc.t(q6bVar, 1.94f, 5.18f, 4.97f, 13.64f);
                        cg5.B(q6bVar, 15.73f, 16.14f, 6.12f, 1.59f);
                        q6bVar.g(-8.53f);
                        q6bVar.o(-1.29f);
                        q6bVar.i(5.92f, -8.56f);
                        q6bVar.g(-5.88f);
                        q6bVar.o(-1.6f);
                        q6bVar.g(8.3f);
                        q6bVar.o(1.26f);
                        q6bVar.i(-5.93f, 8.6f);
                        q6bVar.c();
                        iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
                        jw6VarB = iw6Var.b();
                        s6e.e = jw6VarB;
                    }
                    String strD3 = ual.d0(R.string.pref_ignore_leading_articles_title, uu5Var8);
                    String strD4 = ual.d0(R.string.pref_ignore_leading_articles_description, uu5Var8);
                    boolean z4 = akVar.a.a;
                    boolean z5 = (iIntValue4 & 14) == 4;
                    Object objT2 = uu5Var8.T();
                    if (z5 || objT2 == jy1Var) {
                        objT2 = new dz2(akVar, (byte) 6);
                        uu5Var8.t0(objT2);
                    }
                    dbg.w(jw6VarB, strD3, strD4, z4, (gt5) objT2, false, uu5Var8, 0, 32);
                } else {
                    uu5Var8.b0();
                }
                return woiVar;
            case 11:
                ak akVar2 = (ak) obj;
                uu5 uu5Var9 = (uu5) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                akVar2.getClass();
                if ((iIntValue5 & 6) == 0) {
                    iIntValue5 |= uu5Var9.g(akVar2) ? 4 : 2;
                }
                if (uu5Var9.Y(iIntValue5 & 1, (iIntValue5 & 19) != 18)) {
                    jw6 jw6VarB2 = gk7.c;
                    if (jw6VarB2 == null) {
                        iw6 iw6Var2 = new iw6("Outlined.OndemandVideo", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        h1g h1gVar2 = new h1g(-72057594037927936L);
                        q6b q6bVar2 = new q6b();
                        q6bVar2.j(9.0f, 7.0f);
                        q6bVar2.o(8.0f);
                        q6bVar2.i(7.0f, -4.0f);
                        q6bVar2.c();
                        q6bVar2.j(21.0f, 3.0f);
                        q6bVar2.h(3.0f, 3.0f);
                        q6bVar2.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                        q6bVar2.o(12.0f);
                        q6bVar2.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                        q6bVar2.g(5.0f);
                        q6bVar2.o(2.0f);
                        q6bVar2.g(8.0f);
                        q6bVar2.o(-2.0f);
                        q6bVar2.g(5.0f);
                        q6bVar2.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                        q6bVar2.h(23.0f, 5.0f);
                        q6bVar2.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                        lra.y(q6bVar2, 21.0f, 17.0f, 3.0f, 17.0f);
                        tb2.C(q6bVar2, 3.0f, 5.0f, 18.0f, 12.0f);
                        iw6.a(iw6Var2, q6bVar2.a, 0, h1gVar2);
                        jw6VarB2 = iw6Var2.b();
                        gk7.c = jw6VarB2;
                    }
                    jw6 jw6Var = jw6VarB2;
                    String strD5 = ual.d0(R.string.settings_in_app_trailer_player_title, uu5Var9);
                    String strD6 = ual.d0(R.string.settings_in_app_trailer_player_desc, uu5Var9);
                    boolean z6 = akVar2.a.i;
                    boolean z7 = (iIntValue5 & 14) == 4;
                    Object objT3 = uu5Var9.T();
                    if (z7 || objT3 == jy1Var) {
                        objT3 = new dz2(akVar2, (byte) 8);
                        uu5Var9.t0(objT3);
                    }
                    dbg.w(jw6Var, strD5, strD6, z6, (gt5) objT3, false, uu5Var9, 0, 32);
                } else {
                    uu5Var9.b0();
                }
                return woiVar;
            case 12:
                ak akVar3 = (ak) obj;
                uu5 uu5Var10 = (uu5) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                akVar3.getClass();
                if ((iIntValue6 & 6) == 0) {
                    iIntValue6 |= uu5Var10.g(akVar3) ? 4 : 2;
                }
                if (uu5Var10.Y(iIntValue6 & 1, (iIntValue6 & 19) != 18)) {
                    jw6 jw6VarB3 = qqh.c;
                    if (jw6VarB3 == null) {
                        iw6 iw6Var3 = new iw6("Outlined.Vibration", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        h1g h1gVar3 = new h1g(-72057594037927936L);
                        q6b q6bVar3 = new q6b();
                        q6bVar3.j(0.0f, 15.0f);
                        q6bVar3.g(2.0f);
                        q6bVar3.h(2.0f, 9.0f);
                        ee6.o(q6bVar3, 0.0f, 9.0f, 6.0f);
                        q6bVar3.j(3.0f, 17.0f);
                        q6bVar3.g(2.0f);
                        q6bVar3.h(5.0f, 7.0f);
                        ee6.o(q6bVar3, 3.0f, 7.0f, 10.0f);
                        q6bVar3.j(22.0f, 9.0f);
                        q6bVar3.o(6.0f);
                        q6bVar3.g(2.0f);
                        q6bVar3.h(24.0f, 9.0f);
                        q6bVar3.g(-2.0f);
                        q6bVar3.c();
                        q6bVar3.j(19.0f, 17.0f);
                        q6bVar3.g(2.0f);
                        q6bVar3.h(21.0f, 7.0f);
                        q6bVar3.g(-2.0f);
                        q6bVar3.o(10.0f);
                        q6bVar3.c();
                        q6bVar3.j(16.5f, 3.0f);
                        q6bVar3.g(-9.0f);
                        q6bVar3.d(6.67f, 3.0f, 6.0f, 3.67f, 6.0f, 4.5f);
                        q6bVar3.o(15.0f);
                        q6bVar3.e(0.0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f);
                        q6bVar3.g(9.0f);
                        q6bVar3.e(0.83f, 0.0f, 1.5f, -0.67f, 1.5f, -1.5f);
                        q6bVar3.o(-15.0f);
                        q6bVar3.e(0.0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f);
                        lra.y(q6bVar3, 16.0f, 19.0f, 8.0f, 19.0f);
                        tb2.C(q6bVar3, 8.0f, 5.0f, 8.0f, 14.0f);
                        iw6.a(iw6Var3, q6bVar3.a, 0, h1gVar3);
                        jw6VarB3 = iw6Var3.b();
                        qqh.c = jw6VarB3;
                    }
                    jw6 jw6Var2 = jw6VarB3;
                    String strD7 = ual.d0(R.string.settings_haptics_title, uu5Var10);
                    String strD8 = ual.d0(R.string.settings_haptics_desc, uu5Var10);
                    boolean z8 = akVar3.a.j;
                    boolean z9 = (iIntValue6 & 14) == 4;
                    Object objT4 = uu5Var10.T();
                    if (z9 || objT4 == jy1Var) {
                        objT4 = new dz2(akVar3, (byte) 3);
                        uu5Var10.t0(objT4);
                    }
                    dbg.w(jw6Var2, strD7, strD8, z8, (gt5) objT4, false, uu5Var10, 0, 32);
                } else {
                    uu5Var10.b0();
                }
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                ak akVar4 = (ak) obj;
                uu5 uu5Var11 = (uu5) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                akVar4.getClass();
                if ((iIntValue7 & 6) == 0) {
                    iIntValue7 |= uu5Var11.g(akVar4) ? 4 : 2;
                }
                if (uu5Var11.Y(iIntValue7 & 1, (iIntValue7 & 19) != 18)) {
                    jw6 jw6VarB4 = cz1.g;
                    if (jw6VarB4 == null) {
                        iw6 iw6Var4 = new iw6("Outlined.EmojiEvents", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        h1g h1gVar4 = new h1g(-72057594037927936L);
                        q6b q6bVar4 = new q6b();
                        q6bVar4.j(19.0f, 5.0f);
                        q6bVar4.g(-2.0f);
                        q6bVar4.n(3.0f);
                        q6bVar4.f(7.0f);
                        q6bVar4.o(2.0f);
                        q6bVar4.f(5.0f);
                        q6bVar4.d(3.9f, 5.0f, 3.0f, 5.9f, 3.0f, 7.0f);
                        q6bVar4.o(1.0f);
                        q6bVar4.e(0.0f, 2.55f, 1.92f, 4.63f, 4.39f, 4.94f);
                        q6bVar4.e(0.63f, 1.5f, 1.98f, 2.63f, 3.61f, 2.96f);
                        q6bVar4.n(19.0f);
                        q6bVar4.f(7.0f);
                        q6bVar4.o(2.0f);
                        q6bVar4.g(10.0f);
                        q6bVar4.o(-2.0f);
                        q6bVar4.g(-4.0f);
                        q6bVar4.o(-3.1f);
                        q6bVar4.e(1.63f, -0.33f, 2.98f, -1.46f, 3.61f, -2.96f);
                        q6bVar4.d(19.08f, 12.63f, 21.0f, 10.55f, 21.0f, 8.0f);
                        q6bVar4.n(7.0f);
                        q6bVar4.d(21.0f, 5.9f, 20.1f, 5.0f, 19.0f, 5.0f);
                        q6bVar4.c();
                        q6bVar4.j(5.0f, 8.0f);
                        q6bVar4.n(7.0f);
                        q6bVar4.g(2.0f);
                        q6bVar4.o(3.82f);
                        q6bVar4.d(5.84f, 10.4f, 5.0f, 9.3f, 5.0f, 8.0f);
                        q6bVar4.c();
                        q6bVar4.j(12.0f, 14.0f);
                        q6bVar4.e(-1.65f, 0.0f, -3.0f, -1.35f, -3.0f, -3.0f);
                        q6bVar4.n(5.0f);
                        q6bVar4.g(6.0f);
                        q6bVar4.o(6.0f);
                        q6bVar4.d(15.0f, 12.65f, 13.65f, 14.0f, 12.0f, 14.0f);
                        q6bVar4.c();
                        q6bVar4.j(19.0f, 8.0f);
                        q6bVar4.e(0.0f, 1.3f, -0.84f, 2.4f, -2.0f, 2.82f);
                        q6bVar4.n(7.0f);
                        q6bVar4.g(2.0f);
                        q6bVar4.n(8.0f);
                        q6bVar4.c();
                        iw6.a(iw6Var4, q6bVar4.a, 0, h1gVar4);
                        jw6VarB4 = iw6Var4.b();
                        cz1.g = jw6VarB4;
                    }
                    jw6 jw6Var3 = jw6VarB4;
                    String strD9 = ual.d0(R.string.settings_celebrate_achievements_title, uu5Var11);
                    String strD10 = ual.d0(R.string.settings_celebrate_achievements_desc, uu5Var11);
                    boolean z10 = akVar4.a.k;
                    z3 = (iIntValue7 & 14) == 4;
                    Object objT5 = uu5Var11.T();
                    if (z3 || objT5 == jy1Var) {
                        objT5 = new dz2(akVar4, (byte) 5);
                        uu5Var11.t0(objT5);
                    }
                    dbg.w(jw6Var3, strD9, strD10, z10, (gt5) objT5, false, uu5Var11, 0, 32);
                } else {
                    uu5Var11.b0();
                }
                return woiVar;
            case 14:
                ak akVar5 = (ak) obj;
                uu5 uu5Var12 = (uu5) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                akVar5.getClass();
                if ((iIntValue8 & 6) == 0) {
                    iIntValue8 |= uu5Var12.g(akVar5) ? 4 : 2;
                }
                if (uu5Var12.Y(iIntValue8 & 1, (iIntValue8 & 19) != 18)) {
                    int i5 = akVar5.a.b;
                    boolean z11 = (iIntValue8 & 14) == 4;
                    Object objT6 = uu5Var12.T();
                    if (z11 || objT6 == jy1Var) {
                        objT6 = new dz2(akVar5, (byte) 1);
                        uu5Var12.t0(objT6);
                    }
                    dbg.x(i5, 0, (gt5) objT6, uu5Var12);
                } else {
                    uu5Var12.b0();
                }
                return woiVar;
            case 15:
                ak akVar6 = (ak) obj;
                uu5 uu5Var13 = (uu5) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                akVar6.getClass();
                if ((iIntValue9 & 6) == 0) {
                    iIntValue9 |= uu5Var13.g(akVar6) ? 4 : 2;
                }
                if (uu5Var13.Y(iIntValue9 & 1, (iIntValue9 & 19) != 18)) {
                    jw6 jw6VarE0 = o7g.e0();
                    String strD11 = ual.d0(R.string.settings_show_watchlist_in_watching, uu5Var13);
                    String strD12 = ual.d0(R.string.settings_show_watchlist_in_watching_desc, uu5Var13);
                    boolean z12 = akVar6.a.d;
                    z3 = (iIntValue9 & 14) == 4;
                    Object objT7 = uu5Var13.T();
                    if (z3 || objT7 == jy1Var) {
                        objT7 = new dz2(akVar6, (byte) 9);
                        uu5Var13.t0(objT7);
                    }
                    dbg.w(jw6VarE0, strD11, strD12, z12, (gt5) objT7, false, uu5Var13, 0, 32);
                } else {
                    uu5Var13.b0();
                }
                return woiVar;
            case 16:
                ak akVar7 = (ak) obj;
                uu5 uu5Var14 = (uu5) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                akVar7.getClass();
                if ((iIntValue10 & 6) == 0) {
                    iIntValue10 |= uu5Var14.g(akVar7) ? 4 : 2;
                }
                if (uu5Var14.Y(iIntValue10 & 1, (iIntValue10 & 19) != 18)) {
                    jw6 jw6VarD = hoe.D();
                    String strD13 = ual.d0(R.string.settings_exclude_hidden_from_stats, uu5Var14);
                    String strD14 = ual.d0(R.string.settings_exclude_hidden_from_stats_desc, uu5Var14);
                    boolean z13 = akVar7.a.c;
                    z3 = (iIntValue10 & 14) == 4;
                    Object objT8 = uu5Var14.T();
                    if (z3 || objT8 == jy1Var) {
                        objT8 = new dz2(akVar7, (byte) 0);
                        uu5Var14.t0(objT8);
                    }
                    dbg.w(jw6VarD, strD13, strD14, z13, (gt5) objT8, false, uu5Var14, 0, 32);
                } else {
                    uu5Var14.b0();
                }
                return woiVar;
            case 17:
                ak akVar8 = (ak) obj;
                uu5 uu5Var15 = (uu5) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                akVar8.getClass();
                if ((iIntValue11 & 6) == 0) {
                    iIntValue11 |= uu5Var15.g(akVar8) ? 4 : 2;
                }
                if (uu5Var15.Y(iIntValue11 & 1, (iIntValue11 & 19) != 18)) {
                    jw6 jw6VarX = ez1.x();
                    String strD15 = ual.d0(R.string.settings_confirm_deletions, uu5Var15);
                    if (akVar8.d) {
                        uu5Var15.i0(-1796839698);
                        strL = ual.e0(R.string.settings_confirm_deletions_desc, new Object[]{akVar8.c}, uu5Var15);
                        uu5Var15.r(false);
                    } else {
                        strL = cg5.l(uu5Var15, -1796720069, R.string.settings_confirm_deletions_desc_local, uu5Var15, false);
                    }
                    String str = strL;
                    boolean z14 = akVar8.a.e;
                    z3 = (iIntValue11 & 14) == 4;
                    Object objT9 = uu5Var15.T();
                    if (z3 || objT9 == jy1Var) {
                        objT9 = new dz2(akVar8, (byte) 10);
                        uu5Var15.t0(objT9);
                    }
                    dbg.w(jw6VarX, strD15, str, z14, (gt5) objT9, false, uu5Var15, 0, 32);
                } else {
                    uu5Var15.b0();
                }
                return woiVar;
            case 18:
                ak akVar9 = (ak) obj;
                uu5 uu5Var16 = (uu5) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                akVar9.getClass();
                if ((iIntValue12 & 6) == 0) {
                    iIntValue12 |= uu5Var16.g(akVar9) ? 4 : 2;
                }
                if (uu5Var16.Y(iIntValue12 & 1, (iIntValue12 & 19) != 18)) {
                    jw6 jw6VarT = sqh.t();
                    String strD16 = ual.d0(R.string.settings_include_adult_title, uu5Var16);
                    String strE0 = ual.e0(R.string.settings_include_adult_desc, new Object[]{akVar9.c}, uu5Var16);
                    boolean z15 = akVar9.a.g;
                    z3 = (iIntValue12 & 14) == 4;
                    Object objT10 = uu5Var16.T();
                    if (z3 || objT10 == jy1Var) {
                        objT10 = new dz2(akVar9, (byte) 2);
                        uu5Var16.t0(objT10);
                    }
                    dbg.w(jw6VarT, strD16, strE0, z15, (gt5) objT10, false, uu5Var16, 0, 32);
                } else {
                    uu5Var16.b0();
                }
                return woiVar;
            case 19:
                return a(obj, obj2, obj3);
            case 20:
                ak akVar10 = (ak) obj;
                uu5 uu5Var17 = (uu5) obj2;
                int iIntValue13 = ((Integer) obj3).intValue();
                akVar10.getClass();
                if ((iIntValue13 & 6) == 0) {
                    iIntValue13 |= uu5Var17.g(akVar10) ? 4 : 2;
                }
                if (uu5Var17.Y(iIntValue13 & 1, (iIntValue13 & 19) != 18)) {
                    dbg.o(s6e.H(), ual.d0(R.string.reorder_actions_title, uu5Var17), ual.d0(R.string.reorder_actions_description, uu5Var17), akVar10.f.a, uu5Var17, 0);
                } else {
                    uu5Var17.b0();
                }
                return woiVar;
            case 21:
                return c(obj, obj2, obj3);
            case 22:
                return e(obj, obj2, obj3);
            case 23:
                return f(obj, obj2, obj3);
            case 24:
                return h(obj, obj2, obj3);
            case 25:
                return k(obj, obj2, obj3);
            case 26:
                return l(obj, obj2, obj3);
            case 27:
                return m(obj, obj2, obj3);
            case 28:
                return s(obj, obj2, obj3);
            default:
                yhd yhdVar = (yhd) obj;
                uu5 uu5Var18 = (uu5) obj2;
                int iIntValue14 = ((Integer) obj3).intValue();
                yhdVar.getClass();
                if ((iIntValue14 & 6) == 0) {
                    iIntValue14 |= uu5Var18.g(yhdVar) ? 4 : 2;
                }
                if (uu5Var18.Y(iIntValue14 & 1, (iIntValue14 & 19) != 18)) {
                    sr9 sr9VarB = yhdVar.b(m20.w(uu5Var18), pr9Var, true);
                    Object objT11 = uu5Var18.T();
                    if (objT11 == jy1Var) {
                        objT11 = new by2((byte) 4);
                        uu5Var18.t0(objT11);
                    }
                    m20.k((et5) objT11, "", sr9VarB, null, false, false, null, null, null, null, d77.c, uu5Var18, 196662, 984);
                    Object objT12 = uu5Var18.T();
                    if (objT12 == jy1Var) {
                        objT12 = new by2((byte) 5);
                        uu5Var18.t0(objT12);
                    }
                    m20.m(yhdVar, "", (et5) objT12, null, null, 0.0f, null, false, false, null, null, null, d77.d, uu5Var18, (iIntValue14 & 14) | 100663728, 384, 1916);
                } else {
                    uu5Var18.b0();
                }
                return woiVar;
        }
    }

    public /* synthetic */ j5(byte b) {
        this.q = b;
    }
}
