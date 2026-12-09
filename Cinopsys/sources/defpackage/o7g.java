package defpackage;

import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.util.Log;
import android.view.View;
import com.cinopsys.movieshows.R;
import j$.time.DayOfWeek;
import j$.time.format.TextStyle;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class o7g {
    public static final float[] a = {0.72f, 0.82f, 0.91f, 1.0f};
    public static final Object b = new Object();
    public static final Object c = new Object();
    public static final Object d = new Object();
    public static final Object e = new Object();
    public static final Object f = new Object();
    public static final a85 g;
    public static final a85[] h;
    public static jw6 i;
    public static jw6 j;
    public static jw6 k;
    public static jw6 l;

    static {
        a85 a85Var = new a85(-1, 9L, "auth_api_credentials_begin_sign_in", true);
        a85 a85Var2 = new a85(-1, 2L, "auth_api_credentials_sign_out", true);
        a85 a85Var3 = new a85(-1, 1L, "auth_api_credentials_authorize", true);
        g = a85Var3;
        h = new a85[]{a85Var, a85Var2, a85Var3, new a85(-1, 1L, "auth_api_credentials_revoke_access", true), new a85(-1, 1L, "auth_api_credentials_clear_token", true), new a85(-1, 4L, "auth_api_credentials_save_password", true), new a85(-1, 6L, "auth_api_credentials_get_sign_in_intent", true), new a85(-1, 3L, "auth_api_credentials_save_account_linking_token", true), new a85(-1, 3L, "auth_api_credentials_get_phone_number_hint_intent", true), new a85(-1, 1L, "auth_api_credentials_verify_with_google", true), new a85(-1, 1L, "auth_api_credentials_credential_provider", true), new a85(-1, 1L, "auth_api_credentials_save_webauthn_credential_specifics", true), new a85(-1, 1L, "auth_api_credentials_delete_webauthn_credential_specifics", true), new a85(-1, 1L, "auth_api_credentials_delete_webauthn_credential_specifics_with_deletion_origin", true), new a85(-1, 1L, "auth_api_credentials_list_webauthn_credential_specifics", true), new a85(-1, 2L, "auth_api_credentials_get_google_passkey_for_export", true), new a85(-1, 1L, "auth_api_credentials_get_authentication_intent", true), new a85(-1, 1L, "auth_api_credentials_get_registration_intent", true), new a85(-1, 1L, "auth_api_credentials_check_key_availability", true), new a85(-1, 1L, "auth_api_credentials_has_discoverable_key", true), new a85(-1, 1L, "auth_api_credentials_validate_calling_browser", true), new a85(-1, 1L, "auth_api_credentials_validate_rp_id_and_calling_package", true), new a85(-1, 1L, "auth_api_credentials_get_credential_list_for_browser", true), new a85(-1, 1L, "auth_api_credentials_share_passwords_with_ai_agent", true), new a85(-1, 1L, "auth_api_credentials_update_webauthn_credential_specifics", true), new a85(-1, 1L, "auth_api_credentials_request_agent_password_sharing_intent", true)};
    }

    public static final void A(ome omeVar, String str, boolean z, gt5 gt5Var, et5 et5Var, et5 et5Var2, uu5 uu5Var, int i2) {
        uu5Var.k0(767338349);
        int i3 = i2 | (uu5Var.g(omeVar) ? 4 : 2) | (uu5Var.g(str) ? 32 : 16) | (uu5Var.h(z) ? 256 : 128) | (uu5Var.i(gt5Var) ? 2048 : 1024) | (uu5Var.i(et5Var) ? 16384 : 8192) | (uu5Var.i(et5Var2) ? 131072 : 65536);
        if (uu5Var.Y(i3 & 1, (74899 & i3) != 74898)) {
            w21 w21Var = omeVar.O;
            mx6 mx6Var = z ? w21Var.b : w21Var.c;
            boolean z2 = z && (w21Var.d || !e77.i(str, w21Var.a));
            sr9 sr9VarJ = ttf.j(ttf.f(pr9.q, 1.0f), 120.0f, 0.0f, 2);
            s1b s1bVarL = leg.L(2, 16.0f);
            ee0 ee0Var = new ee0(10.0f, true, new ds());
            boolean zH = ((i3 & 14) == 4) | ((57344 & i3) == 16384) | uu5Var.h(z2) | uu5Var.g(mx6Var) | ((i3 & 896) == 256) | uu5Var.g(w21Var) | ((458752 & i3) == 131072) | ((i3 & 7168) == 2048);
            Object objT = uu5Var.T();
            if (zH || objT == a13.a) {
                objT = new i21(z2, mx6Var, z, w21Var, omeVar, et5Var, et5Var2, gt5Var);
                uu5Var.t0(objT);
            }
            gk7.d(sr9VarJ, null, s1bVarL, ee0Var, null, null, false, null, null, (gt5) objT, uu5Var, 24966, 0, 1002);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ag((Object) omeVar, (Object) str, z, (Object) gt5Var, (Object) et5Var, (Object) et5Var2, i2, (byte) 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:56:0x028c  */
    /* JADX WARN: Code duplicated, block: B:58:0x029a  */
    /* JADX WARN: Code duplicated, block: B:59:0x029c  */
    /* JADX WARN: Code duplicated, block: B:64:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:67:0x02d3  */
    public static final void B(String str, String str2, gt5 gt5Var, uu5 uu5Var, int i2) {
        gt5 gt5Var2;
        cn2 cn2Var;
        pr9 pr9Var;
        boolean z;
        byte b2;
        jy1 jy1Var;
        boolean z2;
        Object objT;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(679479253);
        int i3 = i2 | (uu5Var2.g(str) ? 4 : 2) | (uu5Var2.g(str2) ? 32 : 16) | (uu5Var2.i(gt5Var) ? 256 : 128);
        if (uu5Var2.Y(i3 & 1, (i3 & 147) != 146)) {
            Object objT2 = uu5Var2.T();
            jy1 jy1Var2 = a13.a;
            if (objT2 == jy1Var2) {
                objT2 = fk2.g(uu5Var2);
            }
            ck5 ck5Var = (ck5) objT2;
            e1g e1gVar = (e1g) uu5Var2.k(x13.m);
            zk4 zk4Var = sl8.a;
            cn2 cn2Var2 = ((pl8) uu5Var2.k(zk4Var)).a;
            pr9 pr9Var2 = pr9.q;
            sr9 sr9VarJ = ttf.j(ttf.f(leg.H0(pr9Var2, 16.0f, 0.0f, 2), 1.0f), 44.0f, 0.0f, 2);
            jhd jhdVar = khd.a;
            sr9 sr9VarG = dtk.g(sr9VarJ, jhdVar);
            long j2 = cn2Var2.G;
            dl6 dl6Var = qt.e;
            sr9 sr9VarD = ual.d(v76.w(sr9VarG, j2, dl6Var), 1.0f, cn2Var2.B, jhdVar);
            Object objT3 = uu5Var2.T();
            if (objT3 == jy1Var2) {
                objT3 = tb2.h(uu5Var2);
            }
            c3a c3aVar = (c3a) objT3;
            boolean zG = uu5Var2.g(e1gVar);
            Object objT4 = uu5Var2.T();
            if (zG || objT4 == jy1Var2) {
                objT4 = new g21(ck5Var, e1gVar, (byte) 0);
                uu5Var2.t0(objT4);
            }
            sr9 sr9VarJ0 = leg.J0(ayc.p(sr9VarD, c3aVar, null, false, null, null, (et5) objT4, 28), str2 != null ? 6.0f : 14.0f, 0.0f, 4.0f, 0.0f, 10);
            xhd xhdVarA = uhd.a(new ee0(10.0f, true, new ds()), xe8.E, uu5Var2, 54);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarJ0);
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
            tl8.P(e00Var, uu5Var2, xhdVarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF0);
            if (str2 != null) {
                uu5Var2.i0(647161430);
                sr9 sr9VarW = v76.w(dtk.g(ttf.q(pr9Var2, 36.0f, 24.0f), jhdVar), cn2Var2.r, dl6Var);
                wa9 wa9VarC = tn1.c(xe8.u, false);
                int iHashCode2 = Long.hashCode(uu5Var2.U);
                scb scbVarM2 = uu5Var2.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarW);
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
                int i4 = ((i3 >> 3) & 14) | 48;
                pr9Var = pr9Var2;
                cn2Var = cn2Var2;
                c(str2, ttf.q(pr9Var2, 36.0f, 24.0f), null, uu5Var2, i4, 4);
                z = true;
                uu5Var2.r(true);
                b2 = 0;
                uu5Var2.r(false);
            } else {
                cn2Var = cn2Var2;
                pr9Var = pr9Var2;
                z = true;
                b2 = 0;
                uu5Var2.i0(647371889);
                uu5Var2.r(false);
            }
            byte b3 = b2;
            pr9 pr9Var3 = pr9Var;
            cn2 cn2Var3 = cn2Var;
            rs6.a(e77.E(), null, ttf.p(pr9Var, 18.0f), cn2Var.s, uu5Var2, 48, 0);
            sr9 sr9VarD2 = d77.d(new xj7(1.0f, z), ck5Var);
            t5h t5hVarA = t5h.a(((pl8) uu5Var2.k(zk4Var)).b.k, cn2Var3.q, 0L, null, null, 0L, null, 0L, null, null, 0, 16777214);
            h1g h1gVar = new h1g(cn2Var3.q);
            xd7 xd7Var = new xd7(b3, b3, 3, 116);
            boolean zG2 = uu5Var2.g(e1gVar);
            Object objT5 = uu5Var2.T();
            if (zG2) {
                jy1Var = jy1Var2;
            } else {
                jy1Var = jy1Var2;
                if (objT5 == jy1Var) {
                }
                jy1 jy1Var3 = jy1Var;
                dbg.i(str, gt5Var, sr9VarD2, false, t5hVarA, xd7Var, new vd7(null, null, (gt5) objT5, null, 47), true, 0, 0, null, null, null, h1gVar, ul8.N(-1039729516, new nb(str, cn2Var3, (byte) 6), uu5Var2), uu5Var, (i3 & 14) | 102236160 | ((i3 >> 3) & 112), 15896);
                gt5Var2 = gt5Var;
                uu5Var2 = uu5Var;
                if (str.length() > 0) {
                    uu5Var2.i0(648750304);
                    if ((i3 & 896) == 256) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objT = uu5Var2.T();
                    if (z2 || objT == jy1Var3) {
                        objT = new e5(gt5Var2, ck5Var, (byte) 19);
                        uu5Var2.t0(objT);
                    }
                    ick.g((et5) objT, ttf.p(pr9Var3, 40.0f), false, null, null, null, f81.m, uu5Var2, 1572912, 60);
                    uu5Var2.r(false);
                } else {
                    uu5Var2.i0(649043409);
                    uu5Var2.r(false);
                }
                uu5Var2.r(true);
            }
            objT5 = new h21(e1gVar, b3);
            uu5Var2.t0(objT5);
            jy1 jy1Var4 = jy1Var;
            dbg.i(str, gt5Var, sr9VarD2, false, t5hVarA, xd7Var, new vd7(null, null, (gt5) objT5, null, 47), true, 0, 0, null, null, null, h1gVar, ul8.N(-1039729516, new nb(str, cn2Var3, (byte) 6), uu5Var2), uu5Var, (i3 & 14) | 102236160 | ((i3 >> 3) & 112), 15896);
            gt5Var2 = gt5Var;
            uu5Var2 = uu5Var;
            if (str.length() > 0) {
                uu5Var2.i0(648750304);
                if ((i3 & 896) == 256) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objT = uu5Var2.T();
                if (z2) {
                    objT = new e5(gt5Var2, ck5Var, (byte) 19);
                    uu5Var2.t0(objT);
                } else {
                    objT = new e5(gt5Var2, ck5Var, (byte) 19);
                    uu5Var2.t0(objT);
                }
                ick.g((et5) objT, ttf.p(pr9Var3, 40.0f), false, null, null, null, f81.m, uu5Var2, 1572912, 60);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(649043409);
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
        } else {
            gt5Var2 = gt5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new g5(str, str2, gt5Var2, false, i2, (byte) 15);
        }
    }

    public static final void C(boolean z, boolean z2, uu5 uu5Var, int i2) {
        wr4 wr4VarA;
        h15 h15VarG;
        uu5Var.k0(627039098);
        int i3 = (uu5Var.h(z) ? 32 : 16) | i2 | (uu5Var.h(z2) ? 256 : 128);
        byte b2 = 0;
        if (uu5Var.Y(i3 & 1, (i3 & 147) != 146)) {
            sr9 sr9VarF0 = leg.F0(yn1.a.a(pr9.q, xe8.w), 6.0f);
            if (z2) {
                wr4VarA = wr4.b;
                h15VarG = h15.b;
            } else {
                wr4VarA = qr4.f(ayc.o0(150, 0, null, 6), 0.0f, 2).a(qr4.h(ayc.o0(150, 0, null, 6), 0.6f, 4));
                h15VarG = qr4.g(ayc.o0(75, 0, null, 6), 0.0f, 2);
            }
            ul8.d(z, sr9VarF0, wr4VarA, h15VarG, null, pyk.j, uu5Var, ((i3 >> 3) & 14) | 196608, 16);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new xg0(z, z2, i2, b2);
        }
    }

    public static final void D(final String str, final String str2, final long j2, String str3, uu5 uu5Var, final int i2, final int i3) {
        String str4;
        int i4;
        uu5 uu5Var2;
        final String str5;
        uu5Var.k0(1570932621);
        int i5 = i2 | (uu5Var.g(str) ? 4 : 2) | (uu5Var.g(str2) ? 32 : 16) | (uu5Var.f(j2) ? 256 : 128);
        int i6 = i3 & 8;
        if (i6 != 0) {
            i4 = i5 | 3072;
            str4 = str3;
        } else {
            str4 = str3;
            i4 = i5 | (uu5Var.g(str4) ? 2048 : 1024);
        }
        if (uu5Var.Y(i4 & 1, (i4 & 1171) != 1170)) {
            String str6 = i6 != 0 ? null : str4;
            xhd xhdVarA = uhd.a(new ee0(6.0f, true, new ds()), xe8.E, uu5Var, 54);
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
            tn1.a(0, uu5Var, v76.w(ttf.p(pr9Var, 12.0f), j2, khd.a));
            String str7 = str6;
            r4h.b(str, null, akd.n(uu5Var).s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var).k, uu5Var, i4 & 14, 0, 131066);
            r4h.b(str2, null, akd.n(uu5Var).q, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5h.a(akd.o(uu5Var).k, 0L, 0L, po5.z, null, 0L, null, 0L, null, null, 0, 16777211), uu5Var, (i4 >> 3) & 14, 0, 131066);
            uu5Var2 = uu5Var;
            if (str7 == null) {
                uu5Var2.i0(416003258);
            } else {
                uu5Var2.i0(416003259);
                r4h.b("· ".concat(str7), null, akd.n(uu5Var2).s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var2).k, uu5Var2, 0, 0, 131066);
            }
            uu5Var2.r(false);
            uu5Var2.r(true);
            str5 = str7;
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
            str5 = str4;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(str, str2, j2, str5, i2, i3) { // from class: l7g
                public final /* synthetic */ String q;
                public final /* synthetic */ String t;
                public final /* synthetic */ long u;
                public final /* synthetic */ String v;
                public final /* synthetic */ byte w;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.w = i3;
                }

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(1);
                    o7g.D(this.q, this.t, this.u, this.v, (uu5) obj, iK, this.w);
                    return woi.a;
                }
            };
        }
    }

    public static final void E(String str, t8g t8gVar, et5 et5Var, uu5 uu5Var, int i2) {
        uu5 uu5Var2 = uu5Var;
        str.getClass();
        t8gVar.getClass();
        et5Var.getClass();
        uu5Var2.k0(246186302);
        int i3 = i2 | (uu5Var2.g(str) ? 4 : 2) | (uu5Var2.g(t8gVar) ? 32 : 16) | (uu5Var2.i(et5Var) ? 256 : 128);
        if (uu5Var2.Y(i3 & 1, (i3 & 147) != 146)) {
            jhd jhdVar = khd.a;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarJ0 = leg.J0(ayc.q(dtk.g(pr9Var, jhdVar), false, null, new hgd(0), et5Var, 11), 8.0f, 8.0f, 0.0f, 8.0f, 4);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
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
            r4h.b(str, null, t8gVar.l, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(sl8.a)).b.m, uu5Var, i3 & 14, 0, 131066);
            uu5Var2 = uu5Var;
            rs6.a(cs4.K(), null, ttf.p(pr9Var, 18.0f), t8gVar.l, uu5Var2, 432, 0);
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new hed((Object) str, (Object) t8gVar, (Object) et5Var, i2, (byte) 24);
        }
    }

    public static final void F(j31 j31Var, et5 et5Var, uu5 uu5Var, int i2) {
        uu5 uu5Var2;
        uu5Var.k0(845695543);
        int i3 = i2 | (uu5Var.g(j31Var) ? 4 : 2) | (uu5Var.i(et5Var) ? 32 : 16);
        if (uu5Var.Y(i3 & 1, (i3 & 19) != 18)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarQ = ayc.q(ttf.t(pr9Var, 76.0f), false, null, new hgd(0), et5Var, 11);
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
            sr9 sr9VarG = dtk.g(d26.f(0.6666667f, ttf.f(pr9Var, 1.0f), false), khd.b(10.0f));
            zk4 zk4Var = sl8.a;
            sr9 sr9VarW = v76.w(sr9VarG, ((pl8) uu5Var.k(zk4Var)).a.r, qt.e);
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
            c(j31Var.e, d26.f(0.6666667f, ttf.f(pr9Var, 1.0f), false), null, uu5Var, 48, 4);
            uu5Var.r(true);
            r4h.b(j31Var.c, null, 0L, null, 0L, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, ((pl8) uu5Var.k(zk4Var)).b.n, uu5Var, 0, 24960, 110590);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new p21(j31Var, et5Var, i2, (byte) 0);
        }
    }

    public static final void G(zsi zsiVar, uu5 uu5Var, int i2) {
        byte b2;
        long j2;
        byte b3;
        long j3;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-1889326058);
        int i3 = i2 | (uu5Var2.g(zsiVar) ? 4 : 2);
        if (uu5Var2.Y(i3 & 1, (i3 & 3) != 2)) {
            uja ujaVar = zsiVar.d;
            uja ujaVar2 = zsiVar.d;
            int i4 = zsiVar.c;
            int i5 = zsiVar.b;
            int iCompareTo = ujaVar.compareTo(uja.u);
            uja ujaVar3 = uja.t;
            if (iCompareTo >= 0) {
                uu5Var2.i0(1128828131);
                uu5Var2.r(false);
                j2 = -7536924575137792L;
            } else if (ujaVar2.compareTo(ujaVar3) >= 0) {
                uu5Var2.i0(1128829442);
                uu5Var2.r(false);
                j2 = -114349209288704L;
            } else {
                uu5Var2.i0(1128831197);
                j2 = ((pl8) uu5Var2.k(sl8.a)).a.a;
                uu5Var2.r(false);
            }
            long j4 = j2;
            zz zzVarB = b00.b(zsk.t(i5 / i4, 0.0f, 1.0f), ayc.e0(1.0f, 1500.0f, null, 4), "usageProgress", null, uu5Var2, 3072, 20);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarG0 = leg.G0(v76.w(ttf.f(pr9Var, 1.0f), akd.n(uu5Var2).F, new z3g(12.0f, 12.0f, 12.0f, 12.0f)), 16.0f, 12.0f);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarG0);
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
            tl8.P(e00Var, uu5Var2, bo2VarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF0);
            sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
            xhd xhdVarA = uhd.a(jn4.g, xe8.E, uu5Var2, 54);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarF);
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
            r4h.b(a7e.Y0(zsiVar.a, uu5Var2), new xj7(1.0f, true), akd.n(uu5Var2).q, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var2).j, uu5Var, 0, 0, 131064);
            String str = i5 + " / " + i4;
            t5h t5hVar = akd.o(uu5Var).k;
            if (ujaVar2.compareTo(ujaVar3) >= 0) {
                uu5Var.i0(-676974603);
                b3 = 0;
                uu5Var.r(false);
                j3 = j4;
            } else {
                b3 = 0;
                uu5Var.i0(-676973408);
                j3 = akd.n(uu5Var).s;
                uu5Var.r(false);
            }
            b2 = b3;
            r4h.b(str, null, j3, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var, 0, 0, 131066);
            b3.t(uu5Var, true, pr9Var, 8.0f, uu5Var);
            boolean zG = uu5Var.g(zzVarB);
            Object objT = uu5Var.T();
            if (zG || objT == a13.a) {
                objT = new e6(zzVarB, b2);
                uu5Var.t0(objT);
            }
            r4c.c((et5) objT, dtk.g(ttf.h(ttf.f(pr9Var, 1.0f), 4.0f), khd.b(2.0f)), j4, wl2.c(0.12f, akd.n(uu5Var).s), 1, 0.0f, null, uu5Var, 0, 96);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
        } else {
            b2 = 0;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new f6(zsiVar, i2, b2);
        }
    }

    public static final void H(final int i2, final int i3, final t8g t8gVar, sr9 sr9Var, uu5 uu5Var, int i4) {
        sr9 sr9Var2;
        t8gVar.getClass();
        uu5Var.k0(471113712);
        int i5 = i4 | (uu5Var.e(i2) ? 4 : 2) | (uu5Var.e(i3) ? 32 : 16) | (uu5Var.g(t8gVar) ? 256 : 128) | 3072;
        if (uu5Var.Y(i5 & 1, (i5 & 1171) != 1170)) {
            int i6 = i2 + i3;
            if (i6 < 1) {
                i6 = 1;
            }
            float f2 = i6;
            final float f3 = i2 / f2;
            final float f4 = i3 / f2;
            final boolean z = i3 >= i2;
            final String strT = lyb.t(i3, 2, 0, uu5Var, true);
            final String strT2 = lyb.t(i2, 2, 0, uu5Var, true);
            String strD0 = ual.d0(R.string.shows, uu5Var);
            String strG = x7g.g(f4);
            String strD1 = ual.d0(R.string.movies, uu5Var);
            String strG2 = x7g.g(f3);
            StringBuilder sb = new StringBuilder();
            sb.append(strD0);
            sb.append(" ");
            sb.append(strG);
            sb.append(", ");
            sb.append(strT);
            tb2.A(sb, ", ", strD1, " ", strG2);
            final String strQ = tb2.q(sb, ", ", strT2);
            String strD2 = ual.d0(R.string.ov_watch_time_split, uu5Var);
            cz2 cz2VarN = ul8.N(-409229985, new vt5() { // from class: m7g
                @Override // defpackage.vt5
                public final Object g(Object obj, Object obj2, Object obj3) {
                    uu5 uu5Var2 = (uu5) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    ((do2) obj).getClass();
                    if (uu5Var2.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                        pr9 pr9Var = pr9.q;
                        sr9 sr9VarH0 = leg.H0(ttf.f(pr9Var, 1.0f), 0.0f, 16.0f, 1);
                        wa9 wa9VarC = tn1.c(xe8.y, false);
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
                        tl8.P(akd.y, uu5Var2, wa9VarC);
                        tl8.P(akd.x, uu5Var2, scbVarM);
                        tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
                        tl8.K(uu5Var2);
                        tl8.P(akd.w, uu5Var2, sr9VarF0);
                        float f5 = i3;
                        final t8g t8gVar2 = t8gVar;
                        v2 v2VarW = ayc.W(new he4(f5, t8gVar2.g), new he4(i2, t8gVar2.h));
                        long j2 = t8gVar2.c;
                        boolean z2 = z;
                        final float f6 = f4;
                        final float f7 = f3;
                        sy1.j(v2VarW, j2, x7g.g(z2 ? f6 : f7), ual.d0(z2 ? R.string.shows : R.string.movies, uu5Var2), strQ, ttf.t(pr9Var, 160.0f), 30.0f, null, uu5Var2, 1769472);
                        uu5Var2.r(true);
                        sr9 sr9VarH1 = leg.H0(ttf.f(pr9Var, 1.0f), 16.0f, 0.0f, 2);
                        ee0 ee0Var = new ee0(20.0f, true, new cc(xe8.H, (byte) 1));
                        ee0 ee0Var2 = new ee0(8.0f, true, new ds());
                        final String str = strT;
                        final String str2 = strT2;
                        dq4.a(sr9VarH1, ee0Var, ee0Var2, null, 0, 0, ul8.N(1450094874, new vt5() { // from class: k7g
                            @Override // defpackage.vt5
                            public final Object g(Object obj4, Object obj5, Object obj6) {
                                uu5 uu5Var3 = (uu5) obj5;
                                int iIntValue2 = ((Integer) obj6).intValue();
                                ((wi5) obj4).getClass();
                                if (uu5Var3.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                    String strD3 = ual.d0(R.string.shows, uu5Var3);
                                    String strG3 = x7g.g(f6);
                                    t8g t8gVar3 = t8gVar2;
                                    o7g.D(strD3, strG3, t8gVar3.g, str, uu5Var3, 0, 0);
                                    o7g.D(ual.d0(R.string.movies, uu5Var3), x7g.g(f7), t8gVar3.h, str2, uu5Var3, 0, 0);
                                } else {
                                    uu5Var3.b0();
                                }
                                return woi.a;
                            }
                        }, uu5Var2), uu5Var2, 1572864, 56);
                    } else {
                        uu5Var2.b0();
                    }
                    return woi.a;
                }
            }, uu5Var);
            pr9 pr9Var = pr9.q;
            h9g.f(196656, 28, null, cz2VarN, uu5Var, pr9Var, strD2);
            sr9Var2 = pr9Var;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new a20(i2, i3, t8gVar, sr9Var2, i4);
        }
    }

    public static final void I(float f2, int i2, uu5 uu5Var) {
        int i3;
        byte b2;
        float f3 = f2;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(1015902276);
        if ((i2 & 6) == 0) {
            i3 = (uu5Var2.d(f3) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (uu5Var2.Y(i3 & 1, (i3 & 3) != 2)) {
            Locale locale = Locale.getDefault();
            ee0 ee0Var = new ee0(3.0f, true, new ds());
            pr9 pr9Var = pr9.q;
            sr9 sr9VarJ0 = leg.J0(pr9Var, 0.0f, 0.0f, 0.0f, 3.0f, 7);
            pr9 pr9Var2 = pr9Var;
            Object objT = uu5Var2.T();
            if (objT == a13.a) {
                objT = new k0g((byte) 15);
                uu5Var2.t0(objT);
            }
            sr9 sr9VarA = a8e.a(sr9VarJ0, (gt5) objT);
            xhd xhdVarA = uhd.a(ee0Var, xe8.D, uu5Var2, 6);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarA);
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
            uu5Var2.i0(1354261180);
            DayOfWeek[] dayOfWeekArrValues = DayOfWeek.values();
            int length = dayOfWeekArrValues.length;
            int i4 = 0;
            while (i4 < length) {
                String displayName = dayOfWeekArrValues[i4].getDisplayName(TextStyle.NARROW, locale);
                displayName.getClass();
                zk4 zk4Var = sl8.a;
                r4h.b(displayName, ttf.t(pr9Var2, f3), ((pl8) uu5Var2.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, new xyg(3), 0L, 0, false, 1, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.o, uu5Var, 0, 24576, 113656);
                uu5Var2 = uu5Var;
                i4++;
                f3 = f2;
                length = length;
                pr9Var2 = pr9Var2;
                locale = locale;
                dayOfWeekArrValues = dayOfWeekArrValues;
            }
            uu5Var2.r(false);
            b2 = 1;
            uu5Var2.r(true);
        } else {
            b2 = 1;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new t7a(f2, i2, b2);
        }
    }

    public static final fv7 J(s96 s96Var, int i2, int i3) {
        s96Var.getClass();
        float f2 = i3;
        float f3 = i2;
        return pp6.r(new k3b[]{new k3b(Float.valueOf((f2 - 2.0f) / f3), new wl2(0L)), new k3b(Float.valueOf((f2 - 1.0f) / f3), new wl2(-72057594037927936L)), new k3b(Float.valueOf((0.0f + f2) / f3), new wl2(-72057594037927936L)), new k3b(Float.valueOf((f2 + 1.0f) / f3), new wl2(0L))}, s96Var.b, s96Var.c);
    }

    public static final re1 K(cz2 cz2Var, uu5 uu5Var, int i2) {
        boolean z = (((i2 & 14) ^ 6) > 4 && uu5Var.g(cz2Var)) || (i2 & 6) == 4;
        Object objT = uu5Var.T();
        Object obj = a13.a;
        if (z || objT == obj) {
            objT = new re1(cz2Var);
            uu5Var.t0(objT);
        }
        re1 re1Var = (re1) objT;
        boolean zG = uu5Var.g(re1Var);
        Object objT2 = uu5Var.T();
        if (zG || objT2 == obj) {
            objT2 = new j0((Object) re1Var, (byte) 11);
            uu5Var.t0(objT2);
        }
        jn4.c(re1Var, (gt5) objT2, uu5Var);
        return re1Var;
    }

    public static final Object L(pz3 pz3Var, et5 et5Var, la3 la3Var) {
        Object obj;
        gca gcaVarR;
        Object objF0;
        aca acaVar;
        if (((rr9) pz3Var).q.F) {
            rr9 rr9Var = (rr9) pz3Var;
            if (!rr9Var.q.F) {
                j17.c("visitAncestors called on an unattached node");
            }
            rr9 rr9Var2 = rr9Var.q.w;
            ci7 ci7VarS = rn3.S(pz3Var);
            loop0: while (true) {
                obj = null;
                if (ci7VarS == null) {
                    break;
                }
                if ((((rr9) ci7VarS.Y.g).v & 524288) != 0) {
                    while (rr9Var2 != null) {
                        if ((rr9Var2.u & 524288) != 0) {
                            rr9 rr9VarK = rr9Var2;
                            h4a h4aVar = null;
                            while (rr9VarK != null) {
                                if (rr9VarK instanceof eo1) {
                                    obj = rr9VarK;
                                    break loop0;
                                }
                                if ((rr9VarK.u & 524288) != 0 && (rr9VarK instanceof sz3)) {
                                    int i2 = 0;
                                    for (rr9 rr9Var3 = ((sz3) rr9VarK).H; rr9Var3 != null; rr9Var3 = rr9Var3.x) {
                                        if ((rr9Var3.u & 524288) != 0) {
                                            i2++;
                                            if (i2 == 1) {
                                                rr9VarK = rr9Var3;
                                            } else {
                                                if (h4aVar == null) {
                                                    h4aVar = new h4a(0, new rr9[16]);
                                                }
                                                if (rr9VarK != null) {
                                                    h4aVar.b(rr9VarK);
                                                    rr9VarK = null;
                                                }
                                                h4aVar.b(rr9Var3);
                                            }
                                        }
                                    }
                                    if (i2 != 1) {
                                    }
                                }
                                rr9VarK = rn3.K(h4aVar);
                            }
                        }
                        rr9Var2 = rr9Var2.w;
                    }
                }
                ci7VarS = ci7VarS.v();
                rr9Var2 = (ci7VarS == null || (acaVar = ci7VarS.Y) == null) ? null : (oxg) acaVar.f;
            }
            eo1 eo1Var = (eo1) obj;
            if (eo1Var != null && (objF0 = eo1Var.f0((gcaVarR = rn3.R(pz3Var)), new e5(et5Var, gcaVarR, (byte) 27), la3Var)) == jc3.q) {
                return objF0;
            }
        }
        return woi.a;
    }

    public static final vmb M(String str, Set set) throws rlc {
        Set set2 = set;
        ArrayList arrayList = new ArrayList(rl2.t0(set2, 10));
        Iterator it = set2.iterator();
        while (true) {
            if (!it.hasNext()) {
                try {
                    z8a z8aVar = new z8a((byte) 2);
                    z8aVar.s(arrayList);
                    if (((quk) z8aVar.t) != null) {
                        return new vmb(z8aVar);
                    }
                    throw new IllegalArgumentException("Product list must be set to a non empty list.");
                } catch (ExceptionInInitializerError e2) {
                    StringBuilder sb = new StringBuilder("Error while building QueryProductDetailsParams in Billing client: ");
                    sb.append(e2.getMessage());
                    sb.append(". Caused by: ");
                    Throwable cause = e2.getCause();
                    sb.append(cause != null ? cause.getMessage() : null);
                    Log.e("[Purchases] - ERROR", sb.toString(), e2);
                    throw new rlc("Error while building QueryProductDetailsParams in Billing client", e2.getCause());
                }
            }
            String str2 = (String) it.next();
            oj8 oj8Var = new oj8((byte) 23, false);
            oj8Var.t = str2;
            oj8Var.u = str;
            if ("first_party".equals(str)) {
                ds.i("Serialized doc id must be provided for first party products.");
                return null;
            }
            if (((String) oj8Var.t) == null) {
                ds.i("Product id must be provided.");
                return null;
            }
            arrayList.add(new qlc(oj8Var));
        }
    }

    public static final v1 N(String str) {
        if (!str.equals("inapp") && !str.equals("subs")) {
            return null;
        }
        zdl zdlVar = new zdl();
        zdlVar.q = str;
        v1 v1Var = new v1();
        v1Var.q = zdlVar.q;
        return v1Var;
    }

    public static final ArrayList O(ArrayList arrayList) {
        int iIntValue;
        ArrayList arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            yv1 yv1Var = (yv1) obj;
            int iB = ((k0) yv1Var.d).b();
            int[] iArr = new int[iB];
            for (int i3 = 0; i3 < iB; i3++) {
                if (yv1Var.d.get(i3) == lu3.q) {
                    iIntValue = 0;
                } else {
                    iIntValue = ((Number) yv1Var.f.get(i3)).intValue() + ((Number) yv1Var.e.get(i3)).intValue();
                    if (iIntValue < 1) {
                        iIntValue = 1;
                    }
                }
                iArr[i3] = iIntValue;
            }
            arrayList2.add(iArr);
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList2.get(i4);
            i4++;
            int[] iArr2 = (int[]) obj2;
            iArr2.getClass();
            vl2.x0(arrayList3, new af0(iArr2));
        }
        int[] iArrJ = h8e.J(ql2.x1(arrayList3));
        ArrayList arrayList4 = new ArrayList(rl2.t0(arrayList2, 10));
        int size3 = arrayList2.size();
        int i5 = 0;
        int i6 = 0;
        while (i6 < size3) {
            Object obj3 = arrayList2.get(i6);
            i6++;
            int length = ((int[]) obj3).length;
            int[] iArr3 = new int[length];
            int i7 = 0;
            while (i7 < length) {
                iArr3[i7] = iArrJ[i5];
                i7++;
                i5++;
            }
            arrayList4.add(iArr3);
        }
        return arrayList4;
    }

    public static int Q(byte[] bArr, int i2, ie0 ie0Var) {
        int iW = W(bArr, i2, ie0Var);
        int i3 = ie0Var.a;
        if (i3 < 0) {
            throw n87.d();
        }
        if (i3 > bArr.length - iW) {
            throw n87.f();
        }
        if (i3 == 0) {
            ie0Var.c = yt1.t;
            return iW;
        }
        ie0Var.c = yt1.e(bArr, iW, i3);
        return iW + i3;
    }

    public static int R(int i2, byte[] bArr) {
        return (bArr[i2] & 255) | ((bArr[i2 + 1] & 255) << 8) | ((bArr[i2 + 2] & 255) << 16) | ((bArr[i2 + 3] & 255) << 24);
    }

    public static long S(int i2, byte[] bArr) {
        return (((long) bArr[i2]) & 255) | ((((long) bArr[i2 + 1]) & 255) << 8) | ((((long) bArr[i2 + 2]) & 255) << 16) | ((((long) bArr[i2 + 3]) & 255) << 24) | ((((long) bArr[i2 + 4]) & 255) << 32) | ((((long) bArr[i2 + 5]) & 255) << 40) | ((((long) bArr[i2 + 6]) & 255) << 48) | ((((long) bArr[i2 + 7]) & 255) << 56);
    }

    public static int T(qod qodVar, int i2, byte[] bArr, int i3, int i4, h67 h67Var, ie0 ie0Var) {
        pv5 pv5VarD = qodVar.d();
        qod qodVar2 = qodVar;
        byte[] bArr2 = bArr;
        int i5 = i4;
        ie0 ie0Var2 = ie0Var;
        int iO0 = o0(pv5VarD, qodVar2, bArr2, i3, i5, ie0Var2);
        qodVar2.b(pv5VarD);
        ie0Var2.c = pv5VarD;
        h67Var.add(pv5VarD);
        while (iO0 < i5) {
            ie0 ie0Var3 = ie0Var2;
            int i6 = i5;
            int iW = W(bArr2, iO0, ie0Var3);
            if (i2 != ie0Var3.a) {
                break;
            }
            byte[] bArr3 = bArr2;
            qod qodVar3 = qodVar2;
            pv5 pv5VarD2 = qodVar3.d();
            iO0 = o0(pv5VarD2, qodVar3, bArr3, iW, i6, ie0Var3);
            qodVar2 = qodVar3;
            bArr2 = bArr3;
            i5 = i6;
            ie0Var2 = ie0Var3;
            qodVar2.b(pv5VarD2);
            ie0Var2.c = pv5VarD2;
            h67Var.add(pv5VarD2);
        }
        return iO0;
    }

    public static int U(int i2, byte[] bArr, int i3, int i4, zoi zoiVar, ie0 ie0Var) {
        if ((i2 >>> 3) == 0) {
            throw n87.a();
        }
        int i5 = i2 & 7;
        if (i5 == 0) {
            int iY = Y(bArr, i3, ie0Var);
            zoiVar.d(i2, Long.valueOf(ie0Var.b));
            return iY;
        }
        if (i5 == 1) {
            zoiVar.d(i2, Long.valueOf(S(i3, bArr)));
            return i3 + 8;
        }
        if (i5 == 2) {
            int iW = W(bArr, i3, ie0Var);
            int i6 = ie0Var.a;
            if (i6 < 0) {
                throw n87.d();
            }
            if (i6 > bArr.length - iW) {
                throw n87.f();
            }
            if (i6 == 0) {
                zoiVar.d(i2, yt1.t);
            } else {
                zoiVar.d(i2, yt1.e(bArr, iW, i6));
            }
            return iW + i6;
        }
        if (i5 != 3) {
            if (i5 != 5) {
                throw n87.a();
            }
            zoiVar.d(i2, Integer.valueOf(R(i3, bArr)));
            return i3 + 4;
        }
        zoi zoiVarC = zoi.c();
        int i7 = (i2 & (-8)) | 4;
        int i8 = ie0Var.d + 1;
        ie0Var.d = i8;
        if (i8 >= 100) {
            throw new n87("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i9 = 0;
        while (i3 < i4) {
            int iW2 = W(bArr, i3, ie0Var);
            i9 = ie0Var.a;
            if (i9 == i7) {
                i3 = iW2;
                break;
            }
            i3 = U(i9, bArr, iW2, i4, zoiVarC, ie0Var);
        }
        ie0Var.d--;
        if (i3 > i4 || i9 != i7) {
            throw n87.e();
        }
        zoiVar.d(i2, zoiVarC);
        return i3;
    }

    public static int V(int i2, int i3, ie0 ie0Var, byte[] bArr) {
        int i4 = i2 & 127;
        int i5 = i3 + 1;
        byte b2 = bArr[i3];
        if (b2 >= 0) {
            ie0Var.a = i4 | (b2 << 7);
            return i5;
        }
        int i6 = i4 | ((b2 & 127) << 7);
        int i7 = i3 + 2;
        byte b3 = bArr[i5];
        if (b3 >= 0) {
            ie0Var.a = i6 | (b3 << 14);
            return i7;
        }
        int i8 = i6 | ((b3 & 127) << 14);
        int i9 = i3 + 3;
        byte b4 = bArr[i7];
        if (b4 >= 0) {
            ie0Var.a = i8 | (b4 << 21);
            return i9;
        }
        int i10 = i8 | ((b4 & 127) << 21);
        int i11 = i3 + 4;
        byte b5 = bArr[i9];
        if (b5 >= 0) {
            ie0Var.a = i10 | (b5 << 28);
            return i11;
        }
        int i12 = i10 | ((b5 & 127) << 28);
        while (true) {
            int i13 = i11 + 1;
            if (bArr[i11] >= 0) {
                ie0Var.a = i12;
                return i13;
            }
            i11 = i13;
        }
    }

    public static int W(byte[] bArr, int i2, ie0 ie0Var) {
        int i3 = i2 + 1;
        byte b2 = bArr[i2];
        if (b2 < 0) {
            return V(b2, i3, ie0Var, bArr);
        }
        ie0Var.a = b2;
        return i3;
    }

    public static int X(int i2, byte[] bArr, int i3, int i4, h67 h67Var, ie0 ie0Var) {
        h47 h47Var = (h47) h67Var;
        int iW = W(bArr, i3, ie0Var);
        h47Var.d(ie0Var.a);
        while (iW < i4) {
            int iW2 = W(bArr, iW, ie0Var);
            if (i2 != ie0Var.a) {
                break;
            }
            iW = W(bArr, iW2, ie0Var);
            h47Var.d(ie0Var.a);
        }
        return iW;
    }

    public static int Y(byte[] bArr, int i2, ie0 ie0Var) {
        int i3 = i2 + 1;
        long j2 = bArr[i2];
        if (j2 >= 0) {
            ie0Var.b = j2;
            return i3;
        }
        int i4 = i2 + 2;
        byte b2 = bArr[i3];
        long j3 = (j2 & 127) | (((long) (b2 & 127)) << 7);
        int i5 = 7;
        while (b2 < 0) {
            int i6 = i4 + 1;
            byte b3 = bArr[i4];
            i5 += 7;
            j3 |= ((long) (b3 & 127)) << i5;
            b2 = b3;
            i4 = i6;
        }
        ie0Var.b = j3;
        return i4;
    }

    public static final void Z(ph4 ph4Var, lu3 lu3Var, long j2, float f2, long j3, long j4, long j5, long j6, float f3) {
        float f4 = 0.28f * f2;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f4)) << 32) | (((long) Float.floatToRawIntBits(f4)) & 4294967295L);
        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L);
        int iOrdinal = lu3Var.ordinal();
        if (iOrdinal == 0) {
            ph4.H(ph4Var, j6, j2, jFloatToRawIntBits2, jFloatToRawIntBits, null, 0.0f, 240);
            return;
        }
        if (iOrdinal == 1) {
            ph4.H(ph4Var, j3, j2, jFloatToRawIntBits2, jFloatToRawIntBits, null, f3, 208);
            return;
        }
        if (iOrdinal == 2) {
            ph4.H(ph4Var, j4, j2, jFloatToRawIntBits2, jFloatToRawIntBits, null, f3, 208);
        } else if (iOrdinal == 3) {
            ph4.H(ph4Var, j5, j2, jFloatToRawIntBits2, jFloatToRawIntBits, null, f3, 208);
        } else {
            qp3.c();
        }
    }

    public static final void a(et5 et5Var, r6 r6Var, uu5 uu5Var, int i2) {
        uu5 uu5Var2;
        et5Var.getClass();
        uu5Var.k0(-720139730);
        int i3 = (uu5Var.i(et5Var) ? 4 : 2) | i2 | 16;
        byte b2 = 0;
        if (uu5Var.Y(i3 & 1, (i3 & 19) != 18)) {
            uu5Var.d0();
            if ((i2 & 1) == 0 || uu5Var.D()) {
                wzi wziVarA = zl9.a(uu5Var);
                uu5Var2 = uu5Var;
                r6Var = (r6) d26.R(r1d.a(r6.class), wziVarA, null, (szi) uu5Var.k(zl9.a), v76.I(wziVarA), uu5Var2);
            } else {
                uu5Var.b0();
                uu5Var2 = uu5Var;
            }
            uu5Var2.s();
            e4a e4aVarB = zsk.B(r6Var.e, uu5Var2);
            do7 do7VarA = fo7.a(0, 3, uu5Var2);
            m26.b(n86.q(uu5Var2), do7VarA, ul8.N(-1018863620, new a6(et5Var, b2), uu5Var2), v76.w(ttf.d(pr9.q, 1.0f), ((pl8) uu5Var2.k(sl8.a)).a.n, qt.e), ul8.N(-991156446, new b6(do7VarA, e4aVarB, b2), uu5Var2), uu5Var2, 24960);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new c6(et5Var, r6Var, i2, b2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:18:0x002c A[RETURN] */
    public static final int a0(u47 u47Var, List list) {
        if (u47Var == null) {
            return 0;
        }
        Iterator it = list.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            u47 u47Var2 = ((v47) it.next()).c;
            if (u47Var2 != null && u47Var2.q == u47Var.q && u47Var2.t == u47Var.t) {
                if (i2 < 0) {
                    return 0;
                }
                return i2;
            }
            i2++;
        }
        i2 = -1;
        if (i2 < 0) {
            return 0;
        }
        return i2;
    }

    /* JADX WARN: Code duplicated, block: B:126:0x023c  */
    /* JADX WARN: Code duplicated, block: B:129:0x0246  */
    /* JADX WARN: Code duplicated, block: B:142:0x0255 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:143:0x0252 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:144:? A[LOOP:1: B:127:0x0240->B:144:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void b(final yc5 yc5Var, final rc5 rc5Var, final gt5 gt5Var, final et5 et5Var, uu5 uu5Var, int i2) {
        int i3;
        char c2;
        char c3;
        int i4;
        List listO;
        final boolean z;
        Iterator it;
        rc5Var.getClass();
        gt5Var.getClass();
        et5Var.getClass();
        uu5Var.k0(1986264829);
        int i5 = i2 | (uu5Var.g(yc5Var) ? 4 : 2) | (uu5Var.g(rc5Var) ? 32 : 16) | (uu5Var.i(gt5Var) ? 256 : 128);
        if (uu5Var.Y(i5 & 1, (i5 & 1171) != 1170)) {
            u47 u47Var = yc5Var.b;
            final List list = u47Var.t - u47Var.q < 20 ? (List) mc5.c.getValue() : (List) mc5.b.getValue();
            final List list2 = yc5Var.a ? mc5.e : mc5.d;
            int i6 = i5 & 112;
            boolean z2 = i6 == 32;
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (z2 || objT == jy1Var) {
                ti2 ti2Var = rc5Var.c;
                if (ti2Var == null) {
                    i3 = 0;
                    c2 = 2;
                    c3 = 4;
                    i4 = 0;
                } else {
                    Iterator it2 = mc5.a.iterator();
                    i3 = 0;
                    while (true) {
                        if (!it2.hasNext()) {
                            c2 = 2;
                            c3 = 4;
                            i4 = 0;
                            i3 = -1;
                            break;
                        }
                        c3 = 4;
                        ti2 ti2Var2 = ((utc) it2.next()).b;
                        if (ti2Var2 != null) {
                            c2 = 2;
                            i4 = 0;
                            if (ti2Var2.a == ti2Var.a && ti2Var2.b == ti2Var.b) {
                                break;
                            }
                        }
                        i3++;
                    }
                    if (i3 < 0) {
                        i3 = i4;
                    }
                }
                objT = new c4b(i3);
                uu5Var.t0(objT);
            } else {
                c2 = 2;
                c3 = 4;
                i4 = 0;
            }
            final c4b c4bVar = (c4b) objT;
            int i7 = i6 == 32 ? 1 : i4;
            Object objT2 = uu5Var.T();
            if (i7 != 0 || objT2 == jy1Var) {
                objT2 = new c4b(a0(rc5Var.d, list));
                uu5Var.t0(objT2);
            }
            final c4b c4bVar2 = (c4b) objT2;
            int i8 = i6 == 32 ? 1 : i4;
            Object objT3 = uu5Var.T();
            if (i8 != 0 || objT3 == jy1Var) {
                objT3 = new c4b(a0(rc5Var.e, list2));
                uu5Var.t0(objT3);
            }
            final c4b c4bVar3 = (c4b) objT3;
            rc5 rc5VarG = yc5Var.g ? rc5Var : rc5Var.g();
            int i9 = i6 == 32 ? 1 : i4;
            Object objT4 = uu5Var.T();
            if (i9 != 0 || objT4 == jy1Var) {
                objT4 = tl8.B(ql2.y1(rc5Var.f));
                uu5Var.t0(objT4);
            }
            final e4a e4aVar = (e4a) objT4;
            int i10 = i6 == 32 ? 1 : i4;
            Object objT5 = uu5Var.T();
            if (i10 != 0 || objT5 == jy1Var) {
                objT5 = tl8.B(ql2.y1(rc5VarG.g));
                uu5Var.t0(objT5);
            }
            final e4a e4aVar2 = (e4a) objT5;
            int i11 = i6 == 32 ? 1 : i4;
            Object objT6 = uu5Var.T();
            if (i11 != 0 || objT6 == jy1Var) {
                objT6 = tl8.B(ql2.y1(rc5VarG.h));
                uu5Var.t0(objT6);
            }
            final e4a e4aVar3 = (e4a) objT6;
            int i12 = i6 == 32 ? 1 : i4;
            Object objT7 = uu5Var.T();
            if (i12 != 0 || objT7 == jy1Var) {
                objT7 = tl8.B(ql2.y1(rc5VarG.i));
                uu5Var.t0(objT7);
            }
            final e4a e4aVar4 = (e4a) objT7;
            int i13 = i6 == 32 ? 1 : i4;
            Object objT8 = uu5Var.T();
            if (i13 != 0 || objT8 == jy1Var) {
                objT8 = tl8.B(ql2.y1(rc5Var.j));
                uu5Var.t0(objT8);
            }
            final e4a e4aVar5 = (e4a) objT8;
            List listO2 = bn1.O(Integer.valueOf(c4bVar.h()), Integer.valueOf(c4bVar2.h()), Integer.valueOf(c4bVar3.h()));
            if (listO2.isEmpty()) {
                List list3 = (List) e4aVar.getValue();
                List list4 = (List) e4aVar2.getValue();
                List list5 = (List) e4aVar3.getValue();
                List list6 = (List) e4aVar4.getValue();
                List list7 = (List) e4aVar5.getValue();
                List[] listArr = new List[5];
                listArr[i4] = list3;
                listArr[1] = list4;
                listArr[c2] = list5;
                listArr[3] = list6;
                listArr[c3] = list7;
                listO = bn1.O(listArr);
                if (!listO.isEmpty()) {
                    it = listO.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (!((List) it.next()).isEmpty()) {
                                z = 1;
                            }
                        }
                    }
                }
                z = i4;
            } else {
                Iterator it3 = listO2.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        List list8 = (List) e4aVar.getValue();
                        List list9 = (List) e4aVar2.getValue();
                        List list10 = (List) e4aVar3.getValue();
                        List list11 = (List) e4aVar4.getValue();
                        List list12 = (List) e4aVar5.getValue();
                        List[] listArr2 = new List[5];
                        listArr2[i4] = list8;
                        listArr2[1] = list9;
                        listArr2[c2] = list10;
                        listArr2[3] = list11;
                        listArr2[c3] = list12;
                        listO = bn1.O(listArr2);
                        if (!listO.isEmpty()) {
                            it = listO.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (!((List) it.next()).isEmpty()) {
                                    }
                                }
                            }
                        }
                        z = i4;
                    } else if (((Number) it3.next()).intValue() != 0) {
                    }
                    z = 1;
                }
            }
            qf2.a(et5Var, null, null, 0L, null, null, null, ul8.N(770305220, new vt5() { // from class: yi
                @Override // defpackage.vt5
                public final Object g(Object obj, Object obj2, Object obj3) {
                    c4b c4bVar4;
                    c4b c4bVar5;
                    e4a e4aVar6;
                    c4b c4bVar6;
                    List list13;
                    e4a e4aVar7;
                    boolean z3;
                    float f2;
                    jy1 jy1Var2;
                    yc5 yc5Var2;
                    List list14;
                    c4b c4bVar7;
                    c4b c4bVar8;
                    c4b c4bVar9;
                    e4a e4aVar8;
                    String strL;
                    String strL2;
                    uu5 uu5Var2 = (uu5) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    ((do2) obj).getClass();
                    if (uu5Var2.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                        pr9 pr9Var = pr9.q;
                        sr9 sr9VarJ0 = leg.J0(leg.H0(ttf.x(ttf.f(pr9Var, 1.0f), 3), 20.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 32.0f, 7);
                        be0 be0Var = jn4.c;
                        pg1 pg1Var = xe8.G;
                        bo2 bo2VarA = zn2.a(be0Var, pg1Var, uu5Var2, 0);
                        int iHashCode = Long.hashCode(uu5Var2.U);
                        scb scbVarM = uu5Var2.m();
                        sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarJ0);
                        u03.d.getClass();
                        uu5Var2.m0();
                        boolean z4 = uu5Var2.T;
                        za7 za7Var = ci7.l0;
                        if (z4) {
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
                        String strD0 = ual.d0(R.string.advanced_filters, uu5Var2);
                        String strD1 = ual.d0(R.string.clear_all, uu5Var2);
                        c4b c4bVar10 = c4bVar;
                        boolean zG = uu5Var2.g(c4bVar10);
                        c4b c4bVar11 = c4bVar2;
                        boolean zG2 = zG | uu5Var2.g(c4bVar11);
                        c4b c4bVar12 = c4bVar3;
                        boolean zG3 = zG2 | uu5Var2.g(c4bVar12);
                        e4a e4aVar9 = e4aVar;
                        boolean zG4 = zG3 | uu5Var2.g(e4aVar9);
                        final e4a e4aVar10 = e4aVar2;
                        boolean zG5 = zG4 | uu5Var2.g(e4aVar10);
                        final e4a e4aVar11 = e4aVar3;
                        boolean zG6 = zG5 | uu5Var2.g(e4aVar11);
                        e4a e4aVar12 = e4aVar4;
                        boolean zG7 = zG6 | uu5Var2.g(e4aVar12);
                        final e4a e4aVar13 = e4aVar5;
                        boolean zG8 = zG7 | uu5Var2.g(e4aVar13);
                        Object objT9 = uu5Var2.T();
                        jy1 jy1Var3 = a13.a;
                        if (zG8 || objT9 == jy1Var3) {
                            objT9 = new bj(c4bVar10, c4bVar11, c4bVar12, e4aVar9, e4aVar10, e4aVar11, e4aVar12, e4aVar13);
                            c4bVar4 = c4bVar10;
                            c4bVar5 = c4bVar12;
                            e4aVar6 = e4aVar9;
                            uu5Var2.t0(objT9);
                        } else {
                            c4bVar5 = c4bVar12;
                            c4bVar4 = c4bVar10;
                            e4aVar6 = e4aVar9;
                        }
                        c4b c4bVar13 = c4bVar5;
                        c4b c4bVar14 = c4bVar4;
                        qf2.d(0, 2, (et5) objT9, uu5Var2, null, strD0, strD1, z);
                        uu5 uu5Var3 = uu5Var2;
                        sr9 sr9VarC0 = bf3.c0(b3.i(1.0f, ttf.f(pr9Var, 1.0f), false), bf3.a0(uu5Var3), true);
                        bo2 bo2VarA2 = zn2.a(be0Var, pg1Var, uu5Var3, 0);
                        int iHashCode2 = Long.hashCode(uu5Var3.U);
                        scb scbVarM2 = uu5Var3.m();
                        sr9 sr9VarF1 = v7h.f0(uu5Var3, sr9VarC0);
                        uu5Var3.m0();
                        if (uu5Var3.T) {
                            uu5Var3.l(za7Var);
                        } else {
                            uu5Var3.w0();
                        }
                        tl8.P(e00Var, uu5Var3, bo2VarA2);
                        tl8.P(e00Var2, uu5Var3, scbVarM2);
                        tb2.x(iHashCode2, uu5Var3, e00Var3, uu5Var3);
                        tl8.P(e00Var4, uu5Var3, sr9VarF1);
                        String strD2 = ual.d0(R.string.calendar_filter_rating, uu5Var3);
                        uu5Var3.i0(-1996211373);
                        List list15 = mc5.a;
                        ArrayList arrayList = new ArrayList(rl2.t0(list15, 10));
                        Iterator it4 = list15.iterator();
                        while (it4.hasNext()) {
                            arrayList.add(ual.d0(((utc) it4.next()).a, uu5Var3));
                        }
                        uu5Var3.r(false);
                        int iH = c4bVar14.h();
                        boolean zG9 = uu5Var3.g(c4bVar14);
                        Object objT10 = uu5Var3.T();
                        if (zG9 || objT10 == jy1Var3) {
                            objT10 = new cj(c4bVar14, (byte) 0);
                            uu5Var3.t0(objT10);
                        }
                        zr4.q(strD2, arrayList, iH, (gt5) objT10, uu5Var3, 0);
                        yc5 yc5Var3 = yc5Var;
                        boolean z5 = yc5Var3.f;
                        boolean z6 = yc5Var3.a;
                        List<v47> list16 = list;
                        if (z5) {
                            uu5Var3.i0(-1752780583);
                            String strD3 = ual.d0(R.string.calendar_filter_year, uu5Var3);
                            uu5Var3.i0(-1996198822);
                            ArrayList arrayList2 = new ArrayList(rl2.t0(list16, 10));
                            for (v47 v47Var : list16) {
                                Integer num = v47Var.b;
                                int i14 = v47Var.a;
                                if (num != null) {
                                    uu5Var3.i0(465206670);
                                    strL2 = ual.e0(i14, new Object[]{v47Var.b}, uu5Var3);
                                    uu5Var3.r(false);
                                } else {
                                    strL2 = cg5.l(uu5Var3, 465321153, i14, uu5Var3, false);
                                }
                                arrayList2.add(strL2);
                            }
                            uu5Var3.r(false);
                            int iH2 = c4bVar11.h();
                            c4bVar6 = c4bVar11;
                            boolean zG10 = uu5Var3.g(c4bVar6);
                            Object objT11 = uu5Var3.T();
                            if (zG10 || objT11 == jy1Var3) {
                                objT11 = new cj(c4bVar6, (byte) 1);
                                uu5Var3.t0(objT11);
                            }
                            zr4.q(strD3, arrayList2, iH2, (gt5) objT11, uu5Var3, 0);
                            uu5Var3.r(false);
                        } else {
                            c4bVar6 = c4bVar11;
                            uu5Var3.i0(-1752172270);
                            uu5Var3.r(false);
                        }
                        String strD4 = ual.d0(R.string.calendar_filter_runtime, uu5Var3);
                        uu5Var3.i0(-1996178782);
                        List<v47> list17 = list2;
                        ArrayList arrayList3 = new ArrayList(rl2.t0(list17, 10));
                        for (v47 v47Var2 : list17) {
                            Integer num2 = v47Var2.b;
                            int i15 = v47Var2.a;
                            if (num2 != null) {
                                uu5Var3.i0(-1626626374);
                                strL = ual.e0(i15, new Object[]{v47Var2.b}, uu5Var3);
                                uu5Var3.r(false);
                            } else {
                                strL = cg5.l(uu5Var3, -1626519827, i15, uu5Var3, false);
                            }
                            arrayList3.add(strL);
                        }
                        uu5Var3.r(false);
                        int iH3 = c4bVar13.h();
                        boolean zG11 = uu5Var3.g(c4bVar13);
                        Object objT12 = uu5Var3.T();
                        if (zG11 || objT12 == jy1Var3) {
                            objT12 = new cj(c4bVar13, (byte) 2);
                            uu5Var3.t0(objT12);
                        }
                        zr4.q(strD4, arrayList3, iH3, (gt5) objT12, uu5Var3, 0);
                        jz1.l(leg.H0(pr9Var, 0.0f, 12.0f, 1), 0.0f, 0L, uu5Var3, 6, 6);
                        if (yc5Var3.d) {
                            uu5Var3.i0(-1751455767);
                            String strD5 = ual.d0(R.string.calendar_filter_languages, uu5Var3);
                            List list18 = mc5.f;
                            List list19 = (List) e4aVar6.getValue();
                            e4a e4aVar14 = e4aVar6;
                            boolean zG12 = uu5Var3.g(e4aVar14) | uu5Var3.g(yc5Var3);
                            Object objT13 = uu5Var3.T();
                            if (zG12 || objT13 == jy1Var3) {
                                objT13 = new z(yc5Var3, e4aVar14, (byte) 8);
                                uu5Var3.t0(objT13);
                            }
                            e4aVar7 = e4aVar14;
                            list13 = list17;
                            f2 = 16.0f;
                            zr4.b(strD5, list18, list19, (gt5) objT13, false, uu5Var3, 0, 16);
                            uu5Var3 = uu5Var3;
                            z3 = false;
                            bvc.s(pr9Var, 16.0f, uu5Var3, false);
                        } else {
                            list13 = list17;
                            e4aVar7 = e4aVar6;
                            z3 = false;
                            f2 = 16.0f;
                            uu5Var3.i0(-1750924334);
                            uu5Var3.r(false);
                        }
                        String strD6 = ual.d0(R.string.filter_countries, uu5Var3);
                        boolean z7 = z3;
                        List list20 = mc5.g;
                        List list21 = (List) r21.getValue();
                        boolean zG13 = uu5Var3.g(e4aVar10);
                        Object objT14 = uu5Var3.T();
                        if (zG13 || objT14 == jy1Var3) {
                            objT14 = new d6(e4aVar10, (byte) 1);
                            uu5Var3.t0(objT14);
                        }
                        uu5 uu5Var4 = uu5Var3;
                        zr4.b(strD6, list20, list21, (gt5) objT14, yc5Var3.g, uu5Var4, 0, 0);
                        String strL3 = fk2.l(f2, R.string.calendar_filter_certifications, uu5Var4, uu5Var4, pr9Var);
                        List list22 = z6 ? mc5.i : mc5.h;
                        List list23 = (List) r22.getValue();
                        boolean zG14 = uu5Var4.g(e4aVar11);
                        Object objT15 = uu5Var4.T();
                        if (zG14 || objT15 == jy1Var3) {
                            objT15 = new d6(e4aVar11, (byte) 2);
                            uu5Var4.t0(objT15);
                        }
                        zr4.b(strL3, list22, list23, (gt5) objT15, yc5Var3.g, uu5Var4, 0, 0);
                        uu5 uu5Var5 = uu5Var4;
                        if (z6) {
                            bvc.p(f2, -1749893677, uu5Var5, uu5Var5, pr9Var);
                            jz1.l(leg.H0(pr9Var, 0.0f, 4.0f, 1), 0.0f, 0L, uu5Var5, 6, 6);
                            String strD7 = ual.d0(R.string.calendar_filter_shows_only, uu5Var5);
                            zk4 zk4Var = sl8.a;
                            t5h t5hVar = ((pl8) uu5Var5.k(zk4Var)).b.n;
                            long j2 = ((pl8) uu5Var5.k(zk4Var)).a.s;
                            sr9 sr9VarH0 = leg.H0(pr9Var, 0.0f, 8.0f, 1);
                            jy1Var2 = jy1Var3;
                            c4bVar8 = c4bVar14;
                            c4bVar9 = c4bVar13;
                            list14 = list16;
                            c4bVar7 = c4bVar6;
                            r4h.b(strD7, sr9VarH0, j2, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var5, 48, 0, 131064);
                            String strD8 = ual.d0(R.string.calendar_filter_status, uu5Var5);
                            List list24 = mc5.j;
                            List list25 = (List) r23.getValue();
                            e4aVar8 = e4aVar12;
                            boolean zG15 = uu5Var5.g(e4aVar8);
                            Object objT16 = uu5Var5.T();
                            if (zG15 || objT16 == jy1Var2) {
                                objT16 = new d6(e4aVar8, (byte) 3);
                                uu5Var5.t0(objT16);
                            }
                            yc5Var2 = yc5Var3;
                            zr4.b(strD8, list24, list25, (gt5) objT16, yc5Var2.g, uu5Var5, 0, 0);
                            uu5Var5 = uu5Var5;
                            uu5Var5.i0(-1748559406);
                            uu5Var5.r(z7);
                            uu5Var5.r(z7);
                        } else {
                            jy1Var2 = jy1Var3;
                            yc5Var2 = yc5Var3;
                            list14 = list16;
                            c4bVar7 = c4bVar6;
                            c4bVar8 = r11;
                            c4bVar9 = c4bVar13;
                            e4aVar8 = r23;
                            uu5Var5.i0(-1748541550);
                            uu5Var5.r(z7);
                        }
                        uu5Var5.r(true);
                        final gt5 gt5Var2 = gt5Var;
                        boolean zG16 = uu5Var5.g(gt5Var2);
                        final rc5 rc5Var2 = rc5Var;
                        final c4b c4bVar15 = c4bVar8;
                        final List list26 = list14;
                        final c4b c4bVar16 = c4bVar7;
                        final List list27 = list13;
                        final c4b c4bVar17 = c4bVar9;
                        final e4a e4aVar15 = e4aVar7;
                        boolean zG17 = zG16 | uu5Var5.g(rc5Var2) | uu5Var5.g(c4bVar15) | uu5Var5.g(yc5Var2) | uu5Var5.i(list26) | uu5Var5.g(c4bVar16) | uu5Var5.i(list27) | uu5Var5.g(c4bVar17) | uu5Var5.g(e4aVar15) | uu5Var5.g(e4aVar10) | uu5Var5.g(e4aVar11) | uu5Var5.g(e4aVar8) | uu5Var5.g(e4aVar13);
                        final et5 et5Var2 = et5Var;
                        boolean zG18 = zG17 | uu5Var5.g(et5Var2);
                        Object objT17 = uu5Var5.T();
                        if (zG18 || objT17 == jy1Var2) {
                            final e4a e4aVar16 = e4aVar8;
                            final yc5 yc5Var4 = yc5Var2;
                            objT17 = new et5(et5Var2, rc5Var2, yc5Var4, list26, list27, c4bVar15, c4bVar16, c4bVar17, e4aVar15, e4aVar10, e4aVar11, e4aVar16, e4aVar13) { // from class: zi
                                public final /* synthetic */ c4b A;
                                public final /* synthetic */ e4a B;
                                public final /* synthetic */ e4a C;
                                public final /* synthetic */ e4a D;
                                public final /* synthetic */ e4a E;
                                public final /* synthetic */ et5 t;
                                public final /* synthetic */ rc5 u;
                                public final /* synthetic */ yc5 v;
                                public final /* synthetic */ List w;
                                public final /* synthetic */ List x;
                                public final /* synthetic */ c4b y;
                                public final /* synthetic */ c4b z;

                                @Override // defpackage.et5
                                public final Object b() {
                                    u47 u47Var2;
                                    ti2 ti2Var3 = ((utc) mc5.a.get(this.y.h())).b;
                                    yc5 yc5Var5 = this.v;
                                    if (yc5Var5.f) {
                                        u47Var2 = ((v47) this.w.get(this.z.h())).c;
                                    } else {
                                        u47Var2 = null;
                                    }
                                    this.q.j(rc5.a(this.u, null, null, ti2Var3, u47Var2, ((v47) this.x.get(this.A.h())).c, yc5Var5.d ? ayc.k0(ql2.y1((List) this.B.getValue())) : dvf.t, ayc.k0(ql2.y1((List) this.C.getValue())), ayc.k0(ql2.y1((List) this.D.getValue())), ayc.k0(ql2.y1((List) this.E.getValue())), dvf.t, null, 1027));
                                    this.t.b();
                                    return woi.a;
                                }
                            };
                            uu5Var5.t0(objT17);
                        }
                        qf2.c((et5) objT17, uu5Var5, 0);
                        uu5Var5.r(true);
                    } else {
                        uu5Var2.b0();
                    }
                    return woi.a;
                }
            }, uu5Var), uu5Var, 12582918, 126);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new aj((byte) 0, i2, (Object) yc5Var, (Object) rc5Var, (Object) gt5Var, (Object) et5Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0028 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    public static final Object b0(zt1 zt1Var, la3 la3Var) throws Throwable {
        Object objE;
        zt1Var.getClass();
        Throwable thB = zt1Var.b();
        if (thB != null) {
            throw thB;
        }
        if (zt1Var.j()) {
            objE = zt1Var.e(la3Var);
            if (objE == jc3.q) {
                return objE;
            }
        } else {
            ep1 ep1VarF = zt1Var.f();
            ep1VarF.getClass();
            ep1VarF.b();
            if (((int) ep1VarF.u) >= 1048576) {
                objE = zt1Var.e(la3Var);
                if (objE == jc3.q) {
                    return objE;
                }
            }
        }
        return woi.a;
    }

    public static final void c(final String str, final sr9 sr9Var, u73 u73Var, uu5 uu5Var, final int i2, final int i3) {
        int i4;
        final u73 u73Var2;
        uu5Var.k0(104683162);
        int i5 = (uu5Var.g(str) ? 4 : 2) | i2;
        if ((i2 & 48) == 0) {
            i5 |= uu5Var.g(sr9Var) ? 32 : 16;
        }
        int i6 = i3 & 4;
        if (i6 != 0) {
            i4 = i5 | 384;
        } else {
            i4 = i5 | (uu5Var.g(u73Var) ? 256 : 128);
        }
        if (uu5Var.Y(i4 & 1, (i4 & 147) != 146)) {
            u73 u73Var3 = i6 != 0 ? s73.a : u73Var;
            Context context = (Context) uu5Var.k(st.b);
            boolean zF = g06.f(uu5Var);
            boolean zH = ((i4 & 14) == 4) | uu5Var.h(zF);
            Object objT = uu5Var.T();
            if (zH || objT == a13.a) {
                hv6 hv6Var = new hv6(context);
                hv6Var.c = str;
                mv6.a(hv6Var, !zF);
                objT = hv6Var.a();
                uu5Var.t0(objT);
            }
            qgl.a((kv6) objT, null, sr9Var, u73Var3, uu5Var, ((i4 << 3) & 896) | 48 | ((i4 << 12) & 3670016), 1976);
            u73Var2 = u73Var3;
        } else {
            uu5Var.b0();
            u73Var2 = u73Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: rg0
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    o7g.c(str, sr9Var, u73Var2, (uu5) obj, nal.K(i2 | 1), i3);
                    return woi.a;
                }
            };
        }
    }

    public static final jw6 c0() {
        jw6 jw6Var = i;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Outlined.AppShortcut", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVar = new q6b();
        q6bVar.j(17.0f, 18.0f);
        q6bVar.f(7.0f);
        q6bVar.n(6.0f);
        q6bVar.g(10.0f);
        q6bVar.o(1.0f);
        q6bVar.g(2.0f);
        q6bVar.n(3.0f);
        q6bVar.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        q6bVar.f(7.0f);
        q6bVar.d(5.9f, 1.0f, 5.0f, 1.9f, 5.0f, 3.0f);
        q6bVar.o(18.0f);
        q6bVar.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        q6bVar.g(10.0f);
        q6bVar.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        q6bVar.o(-4.0f);
        q6bVar.g(-2.0f);
        q6bVar.n(18.0f);
        q6bVar.c();
        cg5.B(q6bVar, 7.0f, 3.0f, 10.0f, 1.0f);
        q6bVar.f(7.0f);
        q6bVar.n(3.0f);
        q6bVar.c();
        q6bVar.j(17.0f, 21.0f);
        q6bVar.f(7.0f);
        q6bVar.o(-1.0f);
        q6bVar.g(10.0f);
        q6bVar.n(21.0f);
        q6bVar.c();
        iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
        h1g h1gVar2 = new h1g(-72057594037927936L);
        q6b q6bVarJ = b3.j(20.38f, 9.62f, 0.62f, 1.38f);
        q6bVarJ.i(0.62f, -1.38f);
        q6bVarJ.i(1.38f, -0.62f);
        q6bVarJ.i(-1.38f, -0.62f);
        q6bVarJ.i(-0.62f, -1.38f);
        tb2.B(q6bVarJ, -0.62f, 1.38f, -1.38f, 0.62f);
        iw6.a(iw6Var, q6bVarJ.a, 0, h1gVar2);
        h1g h1gVar3 = new h1g(-72057594037927936L);
        q6b q6bVarJ2 = b3.j(16.0f, 8.0f, -1.25f, 2.75f);
        q6bVarJ2.i(-2.75f, 1.25f);
        q6bVarJ2.i(2.75f, 1.25f);
        q6bVarJ2.i(1.25f, 2.75f);
        q6bVarJ2.i(1.25f, -2.75f);
        tb2.B(q6bVarJ2, 2.75f, -1.25f, -2.75f, -1.25f);
        iw6.a(iw6Var, q6bVarJ2.a, 0, h1gVar3);
        h1g h1gVar4 = new h1g(-72057594037927936L);
        q6b q6bVarJ3 = b3.j(21.0f, 13.0f, -0.62f, 1.38f);
        q6bVarJ3.i(-1.38f, 0.62f);
        q6bVarJ3.i(1.38f, 0.62f);
        q6bVarJ3.i(0.62f, 1.38f);
        q6bVarJ3.i(0.62f, -1.38f);
        tb2.B(q6bVarJ3, 1.38f, -0.62f, -1.38f, -0.62f);
        iw6.a(iw6Var, q6bVarJ3.a, 0, h1gVar4);
        jw6 jw6VarB = iw6Var.b();
        i = jw6VarB;
        return jw6VarB;
    }

    public static final void d(ome omeVar, gt5 gt5Var, uu5 uu5Var, int i2) {
        omeVar.getClass();
        gt5Var.getClass();
        uu5Var.k0(-386769943);
        int i3 = (uu5Var.g(omeVar) ? 4 : 2) | i2;
        byte b2 = 0;
        if (uu5Var.Y(i3 & 1, (i3 & 19) != 18)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
            bo2 bo2VarA = zn2.a(new ee0(10.0f, true, new ds()), xe8.G, uu5Var, 6);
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
            dq4.a(leg.H0(pr9Var, 16.0f, 0.0f, 2), new ee0(8.0f, true, new ds()), null, null, 0, 0, ul8.N(1128349060, new nb(omeVar, gt5Var, (byte) 3), uu5Var), uu5Var, 1572918, 60);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ug0(omeVar, gt5Var, i2, b2);
        }
    }

    public static final jw6 d0() {
        jw6 jw6Var = k;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Outlined.AutoAwesome", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVarJ = b3.j(19.0f, 9.0f, 1.25f, -2.75f);
        q6bVarJ.i(2.75f, -1.25f);
        q6bVarJ.i(-2.75f, -1.25f);
        q6bVarJ.i(-1.25f, -2.75f);
        q6bVarJ.i(-1.25f, 2.75f);
        tb2.B(q6bVarJ, -2.75f, 1.25f, 2.75f, 1.25f);
        iw6.a(iw6Var, q6bVarJ.a, 0, h1gVar);
        h1g h1gVar2 = new h1g(-72057594037927936L);
        q6b q6bVarJ2 = b3.j(19.0f, 15.0f, -1.25f, 2.75f);
        q6bVarJ2.i(-2.75f, 1.25f);
        q6bVarJ2.i(2.75f, 1.25f);
        q6bVarJ2.i(1.25f, 2.75f);
        q6bVarJ2.i(1.25f, -2.75f);
        tb2.B(q6bVarJ2, 2.75f, -1.25f, -2.75f, -1.25f);
        iw6.a(iw6Var, q6bVarJ2.a, 0, h1gVar2);
        h1g h1gVar3 = new h1g(-72057594037927936L);
        q6b q6bVarE = cg5.e(11.5f, 9.5f, 9.0f, 4.0f);
        q6bVarE.h(6.5f, 9.5f);
        q6bVarE.h(1.0f, 12.0f);
        q6bVarE.i(5.5f, 2.5f);
        q6bVarE.h(9.0f, 20.0f);
        q6bVarE.i(2.5f, -5.5f);
        cg5.x(q6bVarE, 17.0f, 12.0f, 11.5f, 9.5f);
        q6bVarE.j(9.99f, 12.99f);
        q6bVarE.h(9.0f, 15.17f);
        q6bVarE.i(-0.99f, -2.18f);
        q6bVarE.h(5.83f, 12.0f);
        q6bVarE.i(2.18f, -0.99f);
        q6bVarE.h(9.0f, 8.83f);
        q6bVarE.i(0.99f, 2.18f);
        cg5.x(q6bVarE, 12.17f, 12.0f, 9.99f, 12.99f);
        iw6.a(iw6Var, q6bVarE.a, 0, h1gVar3);
        jw6 jw6VarB = iw6Var.b();
        k = jw6VarB;
        return jw6VarB;
    }

    public static final void e(final ome omeVar, final tme tmeVar, kf0 kf0Var, et5 et5Var, uu5 uu5Var, int i2) {
        String str;
        omeVar.getClass();
        tmeVar.getClass();
        et5Var.getClass();
        uu5Var.k0(1770577753);
        int i3 = i2 | (uu5Var.g(omeVar) ? 4 : 2) | (uu5Var.i(tmeVar) ? 32 : 16) | (uu5Var.e(kf0Var.ordinal()) ? 256 : 128);
        byte b2 = 0;
        if (uu5Var.Y(i3 & 1, (i3 & 1171) != 1170)) {
            Object[] objArr = new Object[0];
            boolean z = (i3 & 896) == 256;
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (z || objT == jy1Var) {
                objT = new qi((Object) kf0Var, (byte) 9);
                uu5Var.t0(objT);
            }
            final e4a e4aVar = (e4a) bf3.W(objArr, (et5) objT, uu5Var, 0);
            final boolean zF = g06.f(uu5Var);
            int i4 = zF ? 0 : 180;
            boolean zI = uu5Var.i(tmeVar);
            Object objT2 = uu5Var.T();
            if (zI || objT2 == jy1Var) {
                objT2 = new zg0(tmeVar, null, b2);
                uu5Var.t0(objT2);
            }
            jn4.h((ut5) objT2, uu5Var, woi.a);
            final jf0 jf0Var = omeVar.B;
            int iOrdinal = ((kf0) e4aVar.getValue()).ordinal();
            if (iOrdinal == 0) {
                str = omeVar.v;
            } else if (iOrdinal == 1) {
                str = omeVar.w;
            } else {
                if (iOrdinal != 2) {
                    qp3.c();
                    return;
                }
                str = omeVar.x;
            }
            final String str2 = str;
            final int i5 = i4;
            qf2.a(et5Var, null, null, 0L, null, null, null, ul8.N(801145888, new vt5() { // from class: yg0
                @Override // defpackage.vt5
                public final Object g(Object obj, Object obj2, Object obj3) {
                    h15 h15VarG;
                    wr4 wr4Var;
                    do2 do2Var = (do2) obj;
                    uu5 uu5Var2 = (uu5) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    do2Var.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= uu5Var2.g(do2Var) ? 4 : 2;
                    }
                    if (uu5Var2.Y(iIntValue & 1, (iIntValue & 19) != 18)) {
                        pr9 pr9Var = pr9.q;
                        sr9 sr9VarJ0 = leg.J0(ttf.j(ttf.f(pr9Var, 1.0f), 48.0f, 0.0f, 2), 0.0f, 0.0f, 12.0f, 0.0f, 11);
                        xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
                        int iHashCode = Long.hashCode(uu5Var2.U);
                        scb scbVarM = uu5Var2.m();
                        sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarJ0);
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
                        tl8.P(e00Var, uu5Var2, xhdVarA);
                        e00 e00Var2 = akd.x;
                        tl8.P(e00Var2, uu5Var2, scbVarM);
                        Integer numValueOf = Integer.valueOf(iHashCode);
                        e00 e00Var3 = akd.z;
                        tl8.P(e00Var3, uu5Var2, numValueOf);
                        tl8.K(uu5Var2);
                        e00 e00Var4 = akd.w;
                        tl8.P(e00Var4, uu5Var2, sr9VarF0);
                        if (1.0f <= 0.0d) {
                            h17.a("invalid weight; must be greater than zero");
                        }
                        xj7 xj7Var = new xj7(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true);
                        wa9 wa9VarC = tn1.c(xe8.u, false);
                        int iHashCode2 = Long.hashCode(uu5Var2.U);
                        scb scbVarM2 = uu5Var2.m();
                        sr9 sr9VarF1 = v7h.f0(uu5Var2, xj7Var);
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
                        a7e.h0(0, uu5Var2, ual.d0(R.string.share_card_screen_artwork, uu5Var2));
                        uu5Var2.r(true);
                        boolean z3 = str2 != null;
                        final short s = i5;
                        if (zF) {
                            wr4 wr4Var2 = wr4.b;
                            h15VarG = h15.b;
                            wr4Var = wr4Var2;
                        } else {
                            wr4 wr4VarF = qr4.f(ayc.o0(s, 0, null, 6), 0.0f, 2);
                            h15VarG = qr4.g(ayc.o0(s, 0, null, 6), 0.0f, 2);
                            wr4Var = wr4VarF;
                        }
                        e4a e4aVar2 = e4aVar;
                        tme tmeVar2 = tmeVar;
                        ul8.e(z3, null, wr4Var, h15VarG, null, ul8.N(-238294180, new nb(e4aVar2, tmeVar2, (byte) 4), uu5Var2), uu5Var2, 1572870, 18);
                        uu5Var2.r(true);
                        kf0 kf0Var2 = (kf0) e4aVar2.getValue();
                        j5 j5Var = new j5((byte) 3);
                        boolean zG = uu5Var2.g(e4aVar2);
                        Object objT3 = uu5Var2.T();
                        jy1 jy1Var2 = a13.a;
                        if (zG || objT3 == jy1Var2) {
                            objT3 = new d6(e4aVar2, (byte) 5);
                            uu5Var2.t0(objT3);
                        }
                        a7e.S(kf0.v, kf0Var2, j5Var, (gt5) objT3, null, false, uu5Var2, 0, 48);
                        kf0 kf0Var3 = (kf0) e4aVar2.getValue();
                        sr9 sr9VarB = do2Var.b(1.0f, pr9Var, false);
                        boolean zE = uu5Var2.e(s);
                        Object objT4 = uu5Var2.T();
                        if (zE || objT4 == jy1Var2) {
                            objT4 = new gt5() { // from class: ng0
                                @Override // defpackage.gt5
                                public final Object j(Object obj4) {
                                    ((n00) obj4).getClass();
                                    short s2 = s;
                                    return rn3.e0(qr4.f(ayc.o0(s2, 0, null, 6), 0.0f, 2), qr4.g(ayc.o0(s2, 0, null, 6), 0.0f, 2));
                                }
                            };
                            uu5Var2.t0(objT4);
                        }
                        rn3.b(kf0Var3, sr9VarB, (gt5) objT4, null, "artwork-kind", null, ul8.N(-302089885, new og0(jf0Var, omeVar, tmeVar2, e4aVar2, (byte) 0), uu5Var2), uu5Var2, 1597440, 40);
                    } else {
                        uu5Var2.b0();
                    }
                    return woi.a;
                }
            }, uu5Var), uu5Var, 12582918, 126);
        } else {
            kf0Var = kf0Var;
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new aj((byte) 4, i2, (Object) omeVar, (Object) tmeVar, (Object) kf0Var, (Object) et5Var);
        }
    }

    public static final jw6 e0() {
        jw6 jw6Var = l;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Outlined.Bookmark", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVar = new q6b();
        q6bVar.j(17.0f, 3.0f);
        q6bVar.f(7.0f);
        q6bVar.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        q6bVar.o(16.0f);
        q6bVar.i(7.0f, -3.0f);
        q6bVar.i(7.0f, 3.0f);
        q6bVar.n(5.0f);
        q6bVar.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        q6bVar.c();
        iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        l = jw6VarB;
        return jw6VarB;
    }

    public static final void f(tme tmeVar, e4a e4aVar, String str) {
        int iOrdinal = ((kf0) e4aVar.getValue()).ordinal();
        if (iOrdinal == 0) {
            tmeVar.getClass();
            tmeVar.l(null, new bj9(str, (byte) 24));
        } else if (iOrdinal == 1) {
            tmeVar.getClass();
            tmeVar.l(null, new bj9(str, (byte) 25));
        } else if (iOrdinal != 2) {
            qp3.c();
        } else {
            tmeVar.getClass();
            tmeVar.l(null, new bj9(str, (byte) 23));
        }
    }

    public static final int f0(ww1 ww1Var) {
        ww1Var.getClass();
        switch (ww1Var.ordinal()) {
            case 0:
                return R.string.yesterday;
            case 1:
                return R.string.last_7_days;
            case 2:
                return R.string.last_30_days;
            case 3:
                return R.string.last_90_days;
            case 4:
                return R.string.older;
            case 5:
                return R.string.today;
            case 6:
                return R.string.tomorrow;
            case 7:
                return R.string.this_week;
            case 8:
                return R.string.next_week;
            case 9:
                return R.string.this_month;
            case 10:
                return R.string.next_month;
            case 11:
                return R.string.next_90_days;
            case 12:
                return R.string.later;
            default:
                qp3.c();
                return 0;
        }
    }

    public static final void g(Uri uri, et5 et5Var, gt5 gt5Var, uu5 uu5Var, int i2) {
        Object kdVar;
        e4a e4aVar;
        et5Var.getClass();
        gt5Var.getClass();
        uu5Var.k0(-851338338);
        int i3 = i2 | (uu5Var.i(uri) ? 4 : 2) | (uu5Var.i(et5Var) ? 32 : 16) | (uu5Var.i(gt5Var) ? 256 : 128);
        byte b2 = 0;
        if (uu5Var.Y(i3 & 1, (i3 & 147) != 146)) {
            Context context = (Context) uu5Var.k(st.b);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = tl8.B(null);
                uu5Var.t0(objT);
            }
            e4a e4aVar2 = (e4a) objT;
            boolean zI = uu5Var.i(context) | uu5Var.i(uri) | ((i3 & 112) == 32);
            Object objT2 = uu5Var.T();
            if (zI || objT2 == jy1Var) {
                e4aVar = e4aVar2;
                kdVar = new kd((Object) context, (Object) uri, (Object) et5Var, (Object) e4aVar, (ja3) null, (byte) 5);
                uu5Var.t0(kdVar);
            } else {
                kdVar = objT2;
                e4aVar = e4aVar2;
            }
            jn4.h((ut5) kdVar, uu5Var, uri);
            h8e.h(et5Var, new v64(3), ul8.N(-364849177, new ct0(b2, et5Var, gt5Var, e4aVar), uu5Var), uu5Var, ((i3 >> 3) & 14) | 432);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new g5(uri, et5Var, gt5Var, false, i2, (byte) 11);
        }
    }

    public static final long g0(w81 w81Var) {
        w81Var.getClass();
        switch (w81Var.ordinal()) {
            case 0:
                return 4281998347L;
            case 1:
                return 4280231211L;
            case 2:
                return 4282001419L;
            case 3:
                return 4279185974L;
            case 4:
                return 4278916672L;
            case 5:
                return 4281993488L;
            case 6:
                return 4278593562L;
            case 7:
                return 4280099376L;
            case 8:
                return 4279637786L;
            default:
                qp3.c();
                return 0L;
        }
    }

    public static final void h(final wv0 wv0Var, final xy0 xy0Var, final boolean z, uu5 uu5Var, final int i2) {
        f0d f0dVarW;
        ut5 ut5Var;
        Integer numValueOf;
        float f2;
        String strE0;
        boolean z2;
        uu5 uu5Var2 = uu5Var;
        wv0Var.getClass();
        uu5Var2.k0(1644270966);
        int i3 = i2 | (uu5Var2.e(wv0Var.ordinal()) ? 4 : 2) | (uu5Var2.i(xy0Var) ? 32 : 16) | (uu5Var2.h(z) ? 256 : 128);
        if (uu5Var2.Y(i3 & 1, (i3 & 147) != 146)) {
            int iOrdinal = wv0Var.ordinal();
            if (iOrdinal != 1) {
                numValueOf = iOrdinal != 2 ? null : Integer.valueOf(R.string.settings_mdblist_quota_tiers);
            } else {
                numValueOf = Integer.valueOf(R.string.settings_simkl_quota_tiers);
            }
            xy0 xy0Var2 = (!z || wv0Var == wv0.u) ? null : xy0Var;
            if (wv0Var == wv0.u || (xy0Var2 == null && numValueOf == null)) {
                f0dVarW = uu5Var2.w();
                if (f0dVarW == null) {
                    return;
                }
                final byte b2 = 0;
                ut5Var = new ut5(wv0Var, xy0Var, z, i2, b2) { // from class: vy0
                    public final /* synthetic */ byte q;
                    public final /* synthetic */ wv0 t;
                    public final /* synthetic */ xy0 u;
                    public final /* synthetic */ boolean v;

                    {
                        this.q = b2;
                    }

                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        byte b3 = this.q;
                        woi woiVar = woi.a;
                        boolean z3 = this.v;
                        xy0 xy0Var3 = this.u;
                        wv0 wv0Var2 = this.t;
                        uu5 uu5Var3 = (uu5) obj;
                        ((Integer) obj2).getClass();
                        switch (b3) {
                            case 0:
                                o7g.h(wv0Var2, xy0Var3, z3, uu5Var3, nal.K(1));
                                break;
                            default:
                                o7g.h(wv0Var2, xy0Var3, z3, uu5Var3, nal.K(1));
                                break;
                        }
                        return woiVar;
                    }
                };
            } else {
                pr9 pr9Var = pr9.q;
                sr9 sr9VarH = b3.h(16.0f, 16.0f, 16.0f, 16.0f, ttf.f(pr9Var, 1.0f));
                zk4 zk4Var = sl8.a;
                sr9 sr9VarF0 = leg.F0(v76.w(sr9VarH, wl2.c(0.5f, ((pl8) uu5Var2.k(zk4Var)).a.r), qt.e), 16.0f);
                bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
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
                tl8.P(akd.y, uu5Var2, bo2VarA);
                tl8.P(akd.x, uu5Var2, scbVarM);
                tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
                tl8.K(uu5Var2);
                tl8.P(akd.w, uu5Var2, sr9VarF1);
                Integer num = numValueOf;
                r4h.b(ual.d0(R.string.settings_quota_title, uu5Var2), null, ((pl8) uu5Var2.k(zk4Var)).a.q, null, qt.D(14), null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var, 24576, 0, 262122);
                uu5Var2 = uu5Var;
                if (xy0Var2 != null) {
                    int i4 = xy0Var2.a;
                    uu5Var2.i0(-1997137120);
                    Integer num2 = xy0Var2.b;
                    ayc.k(uu5Var2, ttf.h(pr9Var, 4.0f));
                    if (num2 == null) {
                        uu5Var2.i0(74127528);
                        strE0 = ual.e0(R.string.settings_quota_per_day, new Object[]{Integer.valueOf(i4)}, uu5Var2);
                        uu5Var2.r(false);
                    } else if (xy0Var2.d) {
                        uu5Var2.i0(74130635);
                        strE0 = ual.e0(R.string.settings_quota_used, new Object[]{num2, Integer.valueOf(i4)}, uu5Var2);
                        uu5Var2.r(false);
                    } else {
                        uu5Var2.i0(74133584);
                        strE0 = ual.e0(R.string.settings_quota_last_seen, new Object[]{num2, Integer.valueOf(i4)}, uu5Var2);
                        uu5Var2.r(false);
                    }
                    f2 = 8.0f;
                    r4h.b(strE0, null, ((pl8) uu5Var2.k(zk4Var)).a.s, null, qt.D(13), null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var, 24576, 0, 262122);
                    uu5Var2 = uu5Var;
                    if (num2 == null || i4 <= 0) {
                        z2 = false;
                        uu5Var2.i0(-1995926570);
                        uu5Var2.r(false);
                    } else {
                        bvc.p(8.0f, -1996556986, uu5Var2, uu5Var2, pr9Var);
                        float fT = zsk.t(num2.intValue() / i4, 0.0f, 1.0f);
                        Object objT = uu5Var2.T();
                        jy1 jy1Var = a13.a;
                        if (objT == jy1Var) {
                            objT = bf3.a(0.0f);
                            uu5Var2.t0(objT);
                        }
                        yz yzVar = (yz) objT;
                        Float fValueOf = Float.valueOf(fT);
                        boolean zI = uu5Var2.i(yzVar) | uu5Var2.d(fT);
                        Object objT2 = uu5Var2.T();
                        if (zI || objT2 == jy1Var) {
                            objT2 = new wy0(yzVar, fT, null, (byte) 0);
                            uu5Var2.t0(objT2);
                        }
                        jn4.h((ut5) objT2, uu5Var2, fValueOf);
                        boolean zI2 = uu5Var2.i(yzVar);
                        Object objT3 = uu5Var2.T();
                        if (zI2 || objT3 == jy1Var) {
                            objT3 = new r9(yzVar, (byte) 3);
                            uu5Var2.t0(objT3);
                        }
                        r4c.c((et5) objT3, dtk.g(ttf.h(ttf.f(pr9Var, 1.0f), 6.0f), khd.b(3.0f)), 0L, 0L, 1, 0.0f, null, uu5Var2, 0, 108);
                        z2 = false;
                        uu5Var2.r(false);
                    }
                    uu5Var2.r(z2);
                } else {
                    f2 = 8.0f;
                    uu5Var2.i0(-1995916650);
                    uu5Var2.r(false);
                }
                if (num != null) {
                    bvc.p(f2, -1995879946, uu5Var2, uu5Var2, pr9Var);
                    r4h.b(ual.d0(num.intValue(), uu5Var2), null, wl2.c(0.8f, ((pl8) uu5Var2.k(zk4Var)).a.s), null, qt.D(12), null, null, 0L, null, null, qt.D(17), 0, false, 0, 0, null, null, uu5Var, 24576, 48, 260074);
                    uu5Var2 = uu5Var;
                    uu5Var2.r(false);
                } else {
                    uu5Var2.i0(-1995603178);
                    uu5Var2.r(false);
                }
                uu5Var2.r(true);
            }
            f0dVarW.d = ut5Var;
        }
        uu5Var2.b0();
        f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            final byte b3 = 1;
            ut5Var = new ut5(wv0Var, xy0Var, z, i2, b3) { // from class: vy0
                public final /* synthetic */ byte q;
                public final /* synthetic */ wv0 t;
                public final /* synthetic */ xy0 u;
                public final /* synthetic */ boolean v;

                {
                    this.q = b3;
                }

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    byte b4 = this.q;
                    woi woiVar = woi.a;
                    boolean z3 = this.v;
                    xy0 xy0Var3 = this.u;
                    wv0 wv0Var2 = this.t;
                    uu5 uu5Var3 = (uu5) obj;
                    ((Integer) obj2).getClass();
                    switch (b4) {
                        case 0:
                            o7g.h(wv0Var2, xy0Var3, z3, uu5Var3, nal.K(1));
                            break;
                        default:
                            o7g.h(wv0Var2, xy0Var3, z3, uu5Var3, nal.K(1));
                            break;
                    }
                    return woiVar;
                }
            };
            f0dVarW.d = ut5Var;
        }
    }

    public static q4 h0(Locale locale) {
        q4 q4Var = q4.e;
        if (q4Var != null) {
            return q4Var;
        }
        q4 q4Var2 = new q4((byte) 0);
        q4Var2.d = BreakIterator.getCharacterInstance(locale);
        q4.e = q4Var2;
        return q4Var2;
    }

    public static final void i(ome omeVar, tme tmeVar, et5 et5Var, uu5 uu5Var, int i2) {
        tme tmeVar2;
        omeVar.getClass();
        tmeVar.getClass();
        et5Var.getClass();
        uu5Var.k0(-1991141860);
        int i3 = i2 | (uu5Var.g(omeVar) ? 4 : 2) | (uu5Var.i(tmeVar) ? 32 : 16) | (uu5Var.i(et5Var) ? 256 : 128);
        byte b2 = 1;
        byte b3 = 0;
        if (uu5Var.Y(i3 & 1, (i3 & 147) != 146)) {
            w21 w21Var = omeVar.O;
            a21 a21Var = omeVar.P;
            boolean zF = g06.f(uu5Var);
            Object[] objArr = new Object[0];
            boolean zG = uu5Var.g(w21Var);
            Object objT = uu5Var.T();
            Object obj = a13.a;
            if (zG || objT == obj) {
                objT = new qi((Object) w21Var, (byte) 12);
                uu5Var.t0(objT);
            }
            e4a e4aVar = (e4a) bf3.W(objArr, (et5) objT, uu5Var, 0);
            Object objN = tl8.N(w21Var.a, uu5Var);
            boolean zI = uu5Var.i(tmeVar);
            Object objT2 = uu5Var.T();
            ja3 ja3Var = null;
            if (zI || objT2 == obj) {
                objT2 = new zg0(tmeVar, ja3Var, b2);
                uu5Var.t0(objT2);
            }
            woi woiVar = woi.a;
            jn4.h((ut5) objT2, uu5Var, woiVar);
            String str = (String) e4aVar.getValue();
            boolean zG2 = uu5Var.g(e4aVar) | uu5Var.g(objN) | uu5Var.i(tmeVar);
            Object objT3 = uu5Var.T();
            if (zG2 || objT3 == obj) {
                tmeVar2 = tmeVar;
                Object c0Var = new c0((Object) tmeVar2, (Object) e4aVar, objN, ja3Var, (byte) 10);
                uu5Var.t0(c0Var);
                objT3 = c0Var;
            } else {
                tmeVar2 = tmeVar;
            }
            jn4.h((ut5) objT3, uu5Var, str);
            boolean zI2 = uu5Var.i(tmeVar2);
            Object objT4 = uu5Var.T();
            if (zI2 || objT4 == obj) {
                objT4 = new l21(tmeVar2, b3);
                uu5Var.t0(objT4);
            }
            jn4.c(woiVar, (gt5) objT4, uu5Var);
            boolean z = a21Var.a != null;
            boolean zI3 = uu5Var.i(tmeVar2);
            Object objT5 = uu5Var.T();
            if (zI3 || objT5 == obj) {
                Object yhVar = new yh(0, tmeVar, tme.class, "closeBackgroundTitle", "closeBackgroundTitle()V", 0, (byte) 7);
                tmeVar2 = tmeVar;
                uu5Var.t0(yhVar);
                objT5 = yhVar;
            }
            d26.a(0, 0, (et5) ((fu5) objT5), uu5Var, z);
            String str2 = (String) e4aVar.getValue();
            String str3 = omeVar.N;
            boolean zG3 = uu5Var.g(e4aVar) | uu5Var.g(a21Var) | uu5Var.i(tmeVar2);
            Object objT6 = uu5Var.T();
            if (zG3 || objT6 == obj) {
                objT6 = new f5((Object) a21Var, (Object) tmeVar2, (Object) e4aVar, (byte) 13);
                uu5Var.t0(objT6);
            }
            B(str2, str3, (gt5) objT6, uu5Var, 0);
            j31 j31Var = a21Var.a;
            boolean zH = uu5Var.h(zF);
            Object objT7 = uu5Var.T();
            if (zH || objT7 == obj) {
                objT7 = new q21(b3, zF);
                uu5Var.t0(objT7);
            }
            rn3.b(j31Var, null, (gt5) objT7, null, "background-step", null, ul8.N(741548673, new og0(omeVar, tmeVar2, et5Var, e4aVar), uu5Var), uu5Var, 1597440, 42);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new r21(omeVar, tmeVar, et5Var, i2, (byte) 0);
        }
    }

    public static final ClipboardManager i0(fi2 fi2Var) {
        if (fi2Var instanceof ls) {
            return ((ls) fi2Var).a.y();
        }
        ds.g(bjb.p("Extracting native reference is only supported from androidx.compose.ui.platform.AndroidClipboard instances but received ", r1d.a(fi2Var.getClass()).c()));
        return null;
    }

    public static final void j(ArrayList arrayList, t8g t8gVar, ea8 ea8Var, zd9 zd9Var, et5 et5Var, uu5 uu5Var, int i2) {
        t8gVar.getClass();
        et5Var.getClass();
        uu5Var.k0(-1209329613);
        int i3 = i2 | (uu5Var.g(arrayList) ? 4 : 2) | (uu5Var.g(t8gVar) ? 32 : 16) | (uu5Var.i(ea8Var) ? 256 : 128) | (uu5Var.e(zd9Var.ordinal()) ? 2048 : 1024) | (uu5Var.i(et5Var) ? 16384 : 8192);
        if (uu5Var.Y(i3 & 1, (i3 & 9363) != 9362)) {
            boolean z = (i3 & 14) == 4;
            Object objT = uu5Var.T();
            if (z || objT == a13.a) {
                objT = O(arrayList);
                uu5Var.t0(objT);
            }
            i53.a(et5Var, null, i53.J(6, 2, null, uu5Var), 0.0f, false, null, 0L, 0L, 0L, null, null, null, ul8.N(1211840917, new tg0((Object) t8gVar, (Object) zd9Var, (Object) ea8Var, (Object) arrayList, objT, (byte) 19), uu5Var), uu5Var, (i3 >> 12) & 14, 3072, 8186);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new czb((List) arrayList, (Object) t8gVar, (Object) ea8Var, (Object) zd9Var, et5Var, i2, (byte) 16);
        }
    }

    public static final boolean j0(Integer num, String str) {
        String lowerCase;
        String string;
        if (str == null || (string = xcg.y1(str).toString()) == null) {
            lowerCase = null;
        } else {
            lowerCase = string.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        }
        if (e77.i(lowerCase, "movie")) {
            return (num != null ? num.intValue() : 1) == 1;
        }
        return false;
    }

    public static final void k(Bitmap bitmap, et5 et5Var, gt5 gt5Var, uu5 uu5Var, int i2) {
        uu5 uu5Var2;
        uu5Var.k0(2139367959);
        int i3 = (uu5Var.i(bitmap) ? 4 : 2) | i2 | (uu5Var.i(et5Var) ? 32 : 16) | (uu5Var.i(gt5Var) ? 256 : 128);
        if (uu5Var.Y(i3 & 1, (i3 & 147) != 146)) {
            uu5Var2 = uu5Var;
            qt.a(ttf.d(pr9.q, 1.0f), null, ul8.N(1401711361, new qa0((Object) bitmap, et5Var, gt5Var, (byte) 3), uu5Var), uu5Var2, 3078, 6);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new g5(bitmap, et5Var, gt5Var, false, i2, (byte) 12);
        }
    }

    public static final boolean k0(String str) {
        if (str == null || xcg.X0(str)) {
            return false;
        }
        String lowerCase = xcg.y1(str).toString().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return !lowerCase.equals("movie");
    }

    public static final void l(final t8g t8gVar, final zd9 zd9Var, final boolean z, sr9 sr9Var, uu5 uu5Var, int i2, int i3) {
        int i4;
        sr9 sr9Var2;
        uu5Var.k0(1317907363);
        int i5 = i2 | (uu5Var.g(t8gVar) ? 4 : 2) | (uu5Var.e(zd9Var.ordinal()) ? 32 : 16) | (uu5Var.h(z) ? 256 : 128);
        int i6 = i3 & 8;
        if (i6 != 0) {
            i4 = i5 | 3072;
        } else {
            i4 = i5 | (uu5Var.g(sr9Var) ? 2048 : 1024);
        }
        if (uu5Var.Y(i4 & 1, (i4 & 1171) != 1170)) {
            sr9 sr9Var3 = i6 != 0 ? pr9.q : sr9Var;
            final long j2 = ((pl8) uu5Var.k(sl8.a)).a.q;
            sr9 sr9VarF = ttf.f(sr9Var3, 1.0f);
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                objT = new k0g((byte) 13);
                uu5Var.t0(objT);
            }
            dq4.a(a8e.a(sr9VarF, (gt5) objT), new ee0(16.0f, true, new ds()), new ee0(8.0f, true, new ds()), null, 0, 0, ul8.N(-682275106, new vt5() { // from class: h7g
                @Override // defpackage.vt5
                public final Object g(Object obj, Object obj2, Object obj3) {
                    pr9 pr9Var;
                    jy1 jy1Var;
                    za7 za7Var;
                    e00 e00Var = akd.w;
                    e00 e00Var2 = akd.z;
                    e00 e00Var3 = akd.x;
                    e00 e00Var4 = akd.y;
                    uu5 uu5Var2 = (uu5) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    qg1 qg1Var = xe8.E;
                    ((wi5) obj).getClass();
                    boolean z2 = true;
                    if (uu5Var2.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                        uu5Var2.i0(1463633463);
                        k3b k3bVar = new k3b(lu3.t, ual.d0(R.string.ov_legend_movie, uu5Var2));
                        zd9 zd9Var2 = zd9.u;
                        zd9 zd9Var3 = zd9Var;
                        if (zd9Var3 == zd9Var2) {
                            k3bVar = null;
                        }
                        k3b k3bVar2 = new k3b(lu3.u, ual.d0(R.string.shows, uu5Var2));
                        if (zd9Var3 == zd9.t) {
                            k3bVar2 = null;
                        }
                        ArrayList arrayList = (ArrayList) ze0.M0(new k3b[]{k3bVar, k3bVar2, zd9Var3 == zd9.q ? new k3b(lu3.v, ual.d0(R.string.ov_legend_both, uu5Var2)) : null, new k3b(lu3.q, ual.d0(R.string.ov_legend_none, uu5Var2))});
                        int size = arrayList.size();
                        int i7 = 0;
                        while (true) {
                            pr9Var = pr9.q;
                            jy1Var = a13.a;
                            za7Var = ci7.l0;
                            if (i7 >= size) {
                                break;
                            }
                            int i8 = i7 + 1;
                            k3b k3bVar3 = (k3b) arrayList.get(i7);
                            lu3 lu3Var = (lu3) k3bVar3.q;
                            String str = (String) k3bVar3.t;
                            ArrayList arrayList2 = arrayList;
                            xhd xhdVarA = uhd.a(new ee0(6.0f, z2, new ds()), qg1Var, uu5Var2, 54);
                            int iHashCode = Long.hashCode(uu5Var2.U);
                            scb scbVarM = uu5Var2.m();
                            sr9 sr9VarF0 = v7h.f0(uu5Var2, pr9Var);
                            u03.d.getClass();
                            uu5Var2.m0();
                            int i9 = size;
                            if (uu5Var2.T) {
                                uu5Var2.l(za7Var);
                            } else {
                                uu5Var2.w0();
                            }
                            tl8.P(e00Var4, uu5Var2, xhdVarA);
                            tl8.P(e00Var3, uu5Var2, scbVarM);
                            tb2.x(iHashCode, uu5Var2, e00Var2, uu5Var2);
                            tl8.P(e00Var, uu5Var2, sr9VarF0);
                            sr9 sr9VarP = ttf.p(pr9Var, 12.0f);
                            boolean zE = uu5Var2.e(lu3Var.ordinal());
                            t8g t8gVar2 = t8gVar;
                            boolean zG = zE | uu5Var2.g(t8gVar2);
                            long j3 = j2;
                            boolean zF = zG | uu5Var2.f(j3);
                            Object objT2 = uu5Var2.T();
                            if (zF || objT2 == jy1Var) {
                                objT2 = new ek0((Object) lu3Var, (Object) t8gVar2, j3, (byte) 4);
                                uu5Var2.t0(objT2);
                            }
                            bn1.a(sr9VarP, (gt5) objT2, uu5Var2, 6);
                            zk4 zk4Var = sl8.a;
                            uu5 uu5Var3 = uu5Var2;
                            r4h.b(str, null, ((pl8) uu5Var2.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.n, uu5Var3, 0, 0, 131066);
                            uu5Var2 = uu5Var3;
                            uu5Var2.r(true);
                            z2 = true;
                            qg1Var = qg1Var;
                            i7 = i8;
                            arrayList = arrayList2;
                            size = i9;
                            e00Var = e00Var;
                            e00Var2 = e00Var2;
                        }
                        e00 e00Var5 = e00Var;
                        e00 e00Var6 = e00Var2;
                        qg1 qg1Var2 = qg1Var;
                        boolean z3 = z2;
                        uu5Var2.r(false);
                        if (z) {
                            uu5Var2.i0(-1871529407);
                            zk4 zk4Var2 = sl8.a;
                            long j4 = ((pl8) uu5Var2.k(zk4Var2)).a.q;
                            xhd xhdVarA2 = uhd.a(new ee0(6.0f, z3, new ds()), qg1Var2, uu5Var2, 54);
                            int iHashCode2 = Long.hashCode(uu5Var2.U);
                            scb scbVarM2 = uu5Var2.m();
                            sr9 sr9VarF1 = v7h.f0(uu5Var2, pr9Var);
                            u03.d.getClass();
                            uu5Var2.m0();
                            if (uu5Var2.T) {
                                uu5Var2.l(za7Var);
                            } else {
                                uu5Var2.w0();
                            }
                            tl8.P(e00Var4, uu5Var2, xhdVarA2);
                            tl8.P(e00Var3, uu5Var2, scbVarM2);
                            tb2.x(iHashCode2, uu5Var2, e00Var6, uu5Var2);
                            tl8.P(e00Var5, uu5Var2, sr9VarF1);
                            sr9 sr9VarP2 = ttf.p(pr9Var, 12.0f);
                            boolean zF2 = uu5Var2.f(j4);
                            Object objT3 = uu5Var2.T();
                            if (zF2 || objT3 == jy1Var) {
                                objT3 = new xa(j4, (byte) 23);
                                uu5Var2.t0(objT3);
                            }
                            bn1.a(sr9VarP2, (gt5) objT3, uu5Var2, 6);
                            uu5 uu5Var4 = uu5Var2;
                            r4h.b(ual.d0(R.string.stats_biggest_day, uu5Var2), null, ((pl8) uu5Var2.k(zk4Var2)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var2)).b.n, uu5Var4, 0, 0, 131066);
                            uu5Var4.r(z3);
                            uu5Var4.r(false);
                        } else {
                            uu5Var2.i0(-1870788476);
                            uu5Var2.r(false);
                        }
                    } else {
                        uu5Var2.b0();
                    }
                    return woi.a;
                }
            }, uu5Var), uu5Var, 1572864, 56);
            sr9Var2 = sr9Var3;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new yyb(t8gVar, zd9Var, z, sr9Var2, i2, i3);
        }
    }

    public static final String l0(kf0 kf0Var, uu5 uu5Var) {
        int i2;
        int iOrdinal = kf0Var.ordinal();
        if (iOrdinal == 0) {
            i2 = R.string.share_card_screen_artwork_poster;
        } else if (iOrdinal == 1) {
            i2 = R.string.share_card_screen_artwork_backdrop;
        } else {
            if (iOrdinal != 2) {
                qp3.c();
                return null;
            }
            i2 = R.string.share_card_screen_artwork_logo;
        }
        return ual.d0(i2, uu5Var);
    }

    public static final void m(ArrayList arrayList, y9h y9hVar, t8g t8gVar, ea8 ea8Var, zd9 zd9Var, gt5 gt5Var, uu5 uu5Var, int i2) {
        boolean z;
        float f2;
        int i3;
        float f3;
        pr9 pr9Var;
        uu5 uu5Var2 = uu5Var;
        y9hVar.getClass();
        t8gVar.getClass();
        gt5Var.getClass();
        uu5Var2.k0(1046761750);
        int i4 = i2 | (uu5Var2.g(arrayList) ? 4 : 2) | (uu5Var2.g(y9hVar) ? 32 : 16) | (uu5Var2.g(t8gVar) ? 256 : 128) | (uu5Var2.i(ea8Var) ? 2048 : 1024) | (uu5Var2.e(zd9Var.ordinal()) ? 16384 : 8192) | (uu5Var2.i(gt5Var) ? 131072 : 65536);
        if (uu5Var2.Y(i4 & 1, (74899 & i4) != 74898)) {
            int i5 = i4 & 14;
            boolean z2 = i5 == 4;
            Object objT = uu5Var2.T();
            jy1 jy1Var = a13.a;
            if (z2 || objT == jy1Var) {
                objT = O(arrayList);
                uu5Var2.t0(objT);
            }
            List list = (List) objT;
            pr9 pr9Var2 = pr9.q;
            sr9 sr9VarF = ttf.f(pr9Var2, 1.0f);
            bo2 bo2VarA = zn2.a(new ee0(12.0f, true, new ds()), xe8.G, uu5Var2, 0);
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
            tl8.P(akd.y, uu5Var2, bo2VarA);
            tl8.P(akd.x, uu5Var2, scbVarM);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF0);
            if (y9hVar.equals(v9h.a)) {
                uu5Var2.i0(101932189);
                do7 do7VarA = fo7.a(0, 3, uu5Var2);
                Integer numValueOf = Integer.valueOf(arrayList.size());
                boolean zG = (i5 == 4) | uu5Var2.g(do7VarA);
                Object objT2 = uu5Var2.T();
                if (zG || objT2 == jy1Var) {
                    objT2 = new sbe((byte) 18, (ja3) null, (Object) arrayList, (Object) do7VarA);
                    uu5Var2.t0(objT2);
                }
                jn4.h((ut5) objT2, uu5Var2, numValueOf);
                s1b s1bVarL = leg.L(2, 16.0f);
                ee0 ee0Var = new ee0(20.0f, true, new ds());
                boolean zI = (i5 == 4) | uu5Var2.i(list) | ((i4 & 896) == 256);
                Object objT3 = uu5Var2.T();
                if (zI || objT3 == jy1Var) {
                    objT3 = new qxb((Object) arrayList, (Object) list, (Object) t8gVar, (byte) 21);
                    uu5Var2.t0(objT3);
                }
                gk7.d(null, do7VarA, s1bVarL, ee0Var, null, null, false, null, null, (gt5) objT3, uu5Var, 24576, 0, 1001);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
                z = false;
                pr9Var = pr9Var2;
                f2 = 16.0f;
                i3 = 2;
                f3 = 0.0f;
            } else if (y9hVar instanceof w9h) {
                uu5Var2.i0(2081520698);
                sr9 sr9VarF2 = ttf.f(pr9Var2, 1.0f);
                f2 = 16.0f;
                i3 = 2;
                f3 = 0.0f;
                z = false;
                pr9Var = pr9Var2;
                qt.a(leg.H0(sr9VarF2, 16.0f, 0.0f, 2), null, ul8.N(-626462647, new vsd((Object) arrayList, (Object) list, (Object) t8gVar, (Object) ea8Var, (byte) 5), uu5Var2), uu5Var2, 3072, 6);
                uu5Var2.r(false);
            } else {
                z = false;
                f2 = 16.0f;
                i3 = 2;
                f3 = 0.0f;
                pr9Var = pr9Var2;
                if (!(y9hVar instanceof x9h)) {
                    throw q8k.g(2081497908, uu5Var2, false);
                }
                uu5Var2.i0(2081534478);
                qt.a(leg.H0(ttf.f(pr9Var, 1.0f), 16.0f, 0.0f, 2), null, ul8.N(845815946, new vsd((byte) 6, gt5Var, (Object) arrayList, (Object) list, (Object) t8gVar), uu5Var2), uu5Var2, 3072, 6);
                uu5Var2.r(false);
            }
            if ((y9hVar instanceof w9h) && ea8Var != null) {
                z = true;
            }
            l(t8gVar, zd9Var, z, leg.H0(pr9Var, f2, f3, i3), uu5Var2, ((i4 >> 6) & 14) | ((i4 >> 9) & 112), 0);
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new pg0((Object) arrayList, (Object) y9hVar, (Object) t8gVar, (Object) ea8Var, (Object) zd9Var, (Object) gt5Var, i2, (byte) 24);
        }
    }

    public static final int m0(rr7 rr7Var) {
        int iOrdinal = rr7Var.ordinal();
        if (iOrdinal == 0) {
            return R.string.ov_watched;
        }
        if (iOrdinal == 1) {
            return R.string.ov_status_watching;
        }
        if (iOrdinal == 2) {
            return R.string.ov_status_caught_up;
        }
        if (iOrdinal == 3) {
            return R.string.ov_status_finished;
        }
        if (iOrdinal == 4) {
            return R.string.ov_status_on_hold;
        }
        if (iOrdinal == 5) {
            return R.string.watchlist;
        }
        qp3.c();
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x011c  */
    /* JADX WARN: Code duplicated, block: B:104:0x0126  */
    /* JADX WARN: Code duplicated, block: B:106:0x013c  */
    /* JADX WARN: Code duplicated, block: B:121:0x016f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:122:0x0171  */
    /* JADX WARN: Code duplicated, block: B:123:0x0174  */
    /* JADX WARN: Code duplicated, block: B:125:0x0177  */
    /* JADX WARN: Code duplicated, block: B:126:0x017a  */
    /* JADX WARN: Code duplicated, block: B:129:0x0187  */
    /* JADX WARN: Code duplicated, block: B:132:0x0195  */
    /* JADX WARN: Code duplicated, block: B:135:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:136:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:139:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:140:0x01af  */
    /* JADX WARN: Code duplicated, block: B:144:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:147:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:150:0x0204  */
    /* JADX WARN: Code duplicated, block: B:152:0x0218  */
    /* JADX WARN: Code duplicated, block: B:155:0x0226 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:156:0x0228  */
    /* JADX WARN: Code duplicated, block: B:159:0x026e  */
    /* JADX WARN: Code duplicated, block: B:162:0x0281  */
    /* JADX WARN: Code duplicated, block: B:164:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x0052  */
    /* JADX WARN: Code duplicated, block: B:33:0x0057  */
    /* JADX WARN: Code duplicated, block: B:35:0x005b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0063  */
    /* JADX WARN: Code duplicated, block: B:38:0x0066  */
    /* JADX WARN: Code duplicated, block: B:42:0x006d  */
    /* JADX WARN: Code duplicated, block: B:45:0x0074  */
    /* JADX WARN: Code duplicated, block: B:48:0x007c  */
    /* JADX WARN: Code duplicated, block: B:50:0x0080  */
    /* JADX WARN: Code duplicated, block: B:52:0x0088  */
    /* JADX WARN: Code duplicated, block: B:53:0x008b  */
    /* JADX WARN: Code duplicated, block: B:56:0x0092  */
    /* JADX WARN: Code duplicated, block: B:59:0x009a  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:71:0x00be  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:82:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:88:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:91:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:93:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:94:0x0101  */
    /* JADX WARN: Code duplicated, block: B:98:0x0114  */
    public static final void n(final boolean z, final et5 et5Var, sr9 sr9Var, long j2, lqd lqdVar, rnb rnbVar, fje fjeVar, long j3, float f2, float f3, final cz2 cz2Var, uu5 uu5Var, final int i2, final int i3, final int i4) {
        int i5;
        et5 et5Var2;
        sr9 sr9Var2;
        int i6;
        long j4;
        int i7;
        fje fjeVarB;
        long jE;
        float f4;
        float f5;
        int i8;
        int i9;
        boolean z2;
        final sr9 sr9Var3;
        final long j5;
        final long j6;
        final float f6;
        final fje fjeVar2;
        final rnb rnbVar2;
        final float f7;
        final lqd lqdVar2;
        f0d f0dVarW;
        sr9 sr9Var4;
        long j7;
        int i10;
        float f8;
        float f9;
        sr9 sr9Var5;
        float f10;
        float f11;
        long j8;
        lqd lqdVar3;
        rnb rnbVar3;
        fje fjeVar3;
        int i11;
        Object objT;
        Object obj;
        f4a f4aVar;
        w04 w04Var;
        boolean zG;
        Object objT2;
        int i12;
        int i13;
        uu5Var.k0(1725609375);
        if ((i2 & 6) == 0) {
            i5 = (uu5Var.h(z) ? 4 : 2) | i2;
        } else {
            i5 = i2;
        }
        if ((i2 & 48) == 0) {
            et5Var2 = et5Var;
            i5 |= uu5Var.i(et5Var2) ? 32 : 16;
        } else {
            et5Var2 = et5Var;
        }
        int i14 = i4 & 4;
        if (i14 == 0) {
            if ((i2 & 384) == 0) {
                sr9Var2 = sr9Var;
                i5 |= uu5Var.g(sr9Var2) ? 256 : 128;
            }
            i6 = i4 & 8;
            if (i6 != 0) {
                if ((i2 & 3072) == 0) {
                    j4 = j2;
                    if (uu5Var.f(j4)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i5 |= i7;
                }
                if ((i2 & 24576) == 0) {
                    i5 |= 8192;
                }
                if ((196608 & i2) == 0) {
                    i5 |= 65536;
                }
                if ((1572864 & i2) == 0) {
                    if ((i4 & 64) == 0) {
                        fjeVarB = fjeVar;
                        int i15 = uu5Var.g(fjeVarB) ? 1048576 : 524288;
                        i5 |= i15;
                    } else {
                        fjeVarB = fjeVar;
                    }
                    i5 |= i15;
                } else {
                    fjeVarB = fjeVar;
                }
                if ((i2 & 12582912) == 0) {
                    jE = j3;
                    if ((i4 & 128) == 0 || !uu5Var.f(jE)) {
                        i13 = 4194304;
                    } else {
                        i13 = 8388608;
                    }
                    i5 |= i13;
                } else {
                    jE = j3;
                }
                if ((i2 & 100663296) == 0) {
                    if ((i4 & 256) == 0) {
                        f4 = f2;
                        int i16 = uu5Var.d(f4) ? 67108864 : 33554432;
                        i5 |= i16;
                    } else {
                        f4 = f2;
                    }
                    i5 |= i16;
                } else {
                    f4 = f2;
                }
                if ((i2 & 805306368) == 0) {
                    if ((i4 & 512) == 0) {
                        f5 = f3;
                        int i17 = uu5Var.d(f5) ? 536870912 : 268435456;
                        i5 |= i17;
                    } else {
                        f5 = f3;
                    }
                    i5 |= i17;
                } else {
                    f5 = f3;
                }
                i8 = i3 | 6;
                if ((i3 & 48) == 0) {
                    if (uu5Var.i(cz2Var)) {
                        i12 = 32;
                    } else {
                        i12 = 16;
                    }
                    i8 |= i12;
                }
                i9 = i5;
                if ((i5 & 306783379) == 306783378 || (i8 & 19) != 18) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (uu5Var.Y(i9 & 1, z2)) {
                    uu5Var.d0();
                    if ((i2 & 1) != 0 || uu5Var.D()) {
                        if (i14 != 0) {
                            sr9Var4 = pr9.q;
                        } else {
                            sr9Var4 = sr9Var2;
                        }
                        if (i6 != 0) {
                            j7 = 0;
                        } else {
                            j7 = j4;
                        }
                        lqd lqdVarA0 = bf3.a0(uu5Var);
                        rnb rnbVar4 = vj9.a;
                        i10 = i9 & (-516097);
                        if ((i4 & 64) != 0) {
                            i10 = i9 & (-4186113);
                            fjeVarB = kje.b(4, uu5Var);
                        }
                        if ((i4 & 128) != 0) {
                            jE = dn2.e(36, uu5Var);
                            i10 &= -29360129;
                        }
                        if ((i4 & 256) != 0) {
                            i10 &= -234881025;
                            f8 = 0.0f;
                        } else {
                            f8 = f4;
                        }
                        if ((i4 & 512) != 0) {
                            f9 = vj9.b;
                            i10 &= -1879048193;
                        } else {
                            f9 = f5;
                        }
                        sr9Var5 = sr9Var4;
                        f10 = f8;
                        f11 = f9;
                        j8 = jE;
                        lqdVar3 = lqdVarA0;
                        rnbVar3 = rnbVar4;
                        fjeVar3 = fjeVarB;
                        i11 = i10;
                        j4 = j7;
                    } else {
                        uu5Var.b0();
                        int i18 = i9 & (-516097);
                        if ((i4 & 64) != 0) {
                            i18 = i9 & (-4186113);
                        }
                        if ((i4 & 128) != 0) {
                            i18 &= -29360129;
                        }
                        if ((i4 & 256) != 0) {
                            i18 &= -234881025;
                        }
                        if ((i4 & 512) != 0) {
                            i18 &= -1879048193;
                        }
                        lqdVar3 = lqdVar;
                        i11 = i18;
                        f10 = f4;
                        j8 = jE;
                        sr9Var5 = sr9Var2;
                        f11 = f5;
                        fjeVar3 = fjeVarB;
                        rnbVar3 = rnbVar;
                    }
                    uu5Var.s();
                    objT = uu5Var.T();
                    obj = a13.a;
                    if (objT == obj) {
                        objT = new f4a(Boolean.FALSE);
                        uu5Var.t0(objT);
                    }
                    f4aVar = (f4a) objT;
                    f4aVar.b0(Boolean.valueOf(z));
                    if (!((Boolean) f4aVar.t.getValue()).booleanValue() || ((Boolean) f4aVar.u.getValue()).booleanValue()) {
                        uu5Var.i0(1165885407);
                        w04Var = (w04) uu5Var.k(x13.e);
                        zG = ((i11 & 7168) == 2048) | uu5Var.g(w04Var);
                        objT2 = uu5Var.T();
                        if (zG || objT2 == obj) {
                            objT2 = new hk4(j4, w04Var);
                            uu5Var.t0(objT2);
                        }
                        hk4 hk4Var = (hk4) objT2;
                        ww.a(hk4Var, et5Var2, rnbVar3, ul8.N(-917492520, new sv(sr9Var5, f4aVar, hk4Var, lqdVar3, fjeVar3, j8, f10, f11, cz2Var), uu5Var), uu5Var, (i11 & 112) | 3072, 0);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(1166904067);
                        uu5Var.r(false);
                    }
                    rnbVar2 = rnbVar3;
                    j5 = j4;
                    sr9Var3 = sr9Var5;
                    lqdVar2 = lqdVar3;
                    fjeVar2 = fjeVar3;
                    j6 = j8;
                    f7 = f10;
                    f6 = f11;
                } else {
                    uu5Var.b0();
                    sr9Var3 = sr9Var2;
                    j5 = j4;
                    j6 = jE;
                    f6 = f5;
                    fjeVar2 = fjeVarB;
                    rnbVar2 = rnbVar;
                    f7 = f4;
                    lqdVar2 = lqdVar;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5(z, et5Var, sr9Var3, j5, lqdVar2, rnbVar2, fjeVar2, j6, f7, f6, cz2Var, i2, i3, i4) { // from class: tv
                        public final /* synthetic */ float A;
                        public final /* synthetic */ float B;
                        public final /* synthetic */ cz2 C;
                        public final /* synthetic */ int D;
                        public final /* synthetic */ int E;
                        public final /* synthetic */ short F;
                        public final /* synthetic */ boolean q;
                        public final /* synthetic */ et5 t;
                        public final /* synthetic */ sr9 u;
                        public final /* synthetic */ int v;
                        public final /* synthetic */ lqd w;
                        public final /* synthetic */ rnb x;
                        public final /* synthetic */ fje y;
                        public final /* synthetic */ long z;

                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            this.v = (int) j5;
                            this.w = lqdVar2;
                            this.x = rnbVar2;
                            this.y = fjeVar2;
                            this.z = j6;
                            this.A = f7;
                            this.B = f6;
                            this.C = cz2Var;
                            this.D = i2;
                            this.E = i3;
                            this.F = i4;
                        }

                        @Override // defpackage.ut5
                        public final Object p(Object obj2, Object obj3) {
                            ((Integer) obj3).getClass();
                            o7g.n(this.q, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, (uu5) obj2, nal.K(this.D | 1), nal.K(this.E), this.F);
                            return woi.a;
                        }
                    };
                }
            }
            i5 |= 3072;
            j4 = j2;
            if ((i2 & 24576) == 0) {
                i5 |= 8192;
            }
            if ((196608 & i2) == 0) {
                i5 |= 65536;
            }
            if ((1572864 & i2) == 0) {
                if ((i4 & 64) == 0) {
                    fjeVarB = fjeVar;
                    if (uu5Var.g(fjeVarB)) {
                    }
                    i5 |= i15;
                } else {
                    fjeVarB = fjeVar;
                }
                i5 |= i15;
            } else {
                fjeVarB = fjeVar;
            }
            if ((i2 & 12582912) == 0) {
                jE = j3;
                if ((i4 & 128) == 0) {
                    i13 = 4194304;
                } else {
                    i13 = 4194304;
                }
                i5 |= i13;
            } else {
                jE = j3;
            }
            if ((i2 & 100663296) == 0) {
                if ((i4 & 256) == 0) {
                    f4 = f2;
                    if (uu5Var.d(f4)) {
                    }
                    i5 |= i16;
                } else {
                    f4 = f2;
                }
                i5 |= i16;
            } else {
                f4 = f2;
            }
            if ((i2 & 805306368) == 0) {
                if ((i4 & 512) == 0) {
                    f5 = f3;
                    if (uu5Var.d(f5)) {
                    }
                    i5 |= i17;
                } else {
                    f5 = f3;
                }
                i5 |= i17;
            } else {
                f5 = f3;
            }
            i8 = i3 | 6;
            if ((i3 & 48) == 0) {
                if (uu5Var.i(cz2Var)) {
                    i12 = 32;
                } else {
                    i12 = 16;
                }
                i8 |= i12;
            }
            i9 = i5;
            if ((i5 & 306783379) == 306783378) {
                z2 = true;
            } else {
                z2 = true;
            }
            if (uu5Var.Y(i9 & 1, z2)) {
                uu5Var.d0();
                if ((i2 & 1) != 0) {
                    if (i14 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if (i6 != 0) {
                        j7 = 0;
                    } else {
                        j7 = j4;
                    }
                    lqd lqdVarA1 = bf3.a0(uu5Var);
                    rnb rnbVar5 = vj9.a;
                    i10 = i9 & (-516097);
                    if ((i4 & 64) != 0) {
                        i10 = i9 & (-4186113);
                        fjeVarB = kje.b(4, uu5Var);
                    }
                    if ((i4 & 128) != 0) {
                        jE = dn2.e(36, uu5Var);
                        i10 &= -29360129;
                    }
                    if ((i4 & 256) != 0) {
                        i10 &= -234881025;
                        f8 = 0.0f;
                    } else {
                        f8 = f4;
                    }
                    if ((i4 & 512) != 0) {
                        f9 = vj9.b;
                        i10 &= -1879048193;
                    } else {
                        f9 = f5;
                    }
                    sr9Var5 = sr9Var4;
                    f10 = f8;
                    f11 = f9;
                    j8 = jE;
                    lqdVar3 = lqdVarA1;
                    rnbVar3 = rnbVar5;
                    fjeVar3 = fjeVarB;
                    i11 = i10;
                    j4 = j7;
                } else {
                    if (i14 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if (i6 != 0) {
                        j7 = 0;
                    } else {
                        j7 = j4;
                    }
                    lqd lqdVarA2 = bf3.a0(uu5Var);
                    rnb rnbVar6 = vj9.a;
                    i10 = i9 & (-516097);
                    if ((i4 & 64) != 0) {
                        i10 = i9 & (-4186113);
                        fjeVarB = kje.b(4, uu5Var);
                    }
                    if ((i4 & 128) != 0) {
                        jE = dn2.e(36, uu5Var);
                        i10 &= -29360129;
                    }
                    if ((i4 & 256) != 0) {
                        i10 &= -234881025;
                        f8 = 0.0f;
                    } else {
                        f8 = f4;
                    }
                    if ((i4 & 512) != 0) {
                        f9 = vj9.b;
                        i10 &= -1879048193;
                    } else {
                        f9 = f5;
                    }
                    sr9Var5 = sr9Var4;
                    f10 = f8;
                    f11 = f9;
                    j8 = jE;
                    lqdVar3 = lqdVarA2;
                    rnbVar3 = rnbVar6;
                    fjeVar3 = fjeVarB;
                    i11 = i10;
                    j4 = j7;
                }
                uu5Var.s();
                objT = uu5Var.T();
                obj = a13.a;
                if (objT == obj) {
                    objT = new f4a(Boolean.FALSE);
                    uu5Var.t0(objT);
                }
                f4aVar = (f4a) objT;
                f4aVar.b0(Boolean.valueOf(z));
                if (((Boolean) f4aVar.t.getValue()).booleanValue()) {
                    uu5Var.i0(1165885407);
                    w04Var = (w04) uu5Var.k(x13.e);
                    zG = ((i11 & 7168) == 2048) | uu5Var.g(w04Var);
                    objT2 = uu5Var.T();
                    if (zG) {
                        objT2 = new hk4(j4, w04Var);
                        uu5Var.t0(objT2);
                    } else {
                        objT2 = new hk4(j4, w04Var);
                        uu5Var.t0(objT2);
                    }
                    hk4 hk4Var2 = (hk4) objT2;
                    ww.a(hk4Var2, et5Var2, rnbVar3, ul8.N(-917492520, new sv(sr9Var5, f4aVar, hk4Var2, lqdVar3, fjeVar3, j8, f10, f11, cz2Var), uu5Var), uu5Var, (i11 & 112) | 3072, 0);
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(1165885407);
                    w04Var = (w04) uu5Var.k(x13.e);
                    zG = ((i11 & 7168) == 2048) | uu5Var.g(w04Var);
                    objT2 = uu5Var.T();
                    if (zG) {
                        objT2 = new hk4(j4, w04Var);
                        uu5Var.t0(objT2);
                    } else {
                        objT2 = new hk4(j4, w04Var);
                        uu5Var.t0(objT2);
                    }
                    hk4 hk4Var3 = (hk4) objT2;
                    ww.a(hk4Var3, et5Var2, rnbVar3, ul8.N(-917492520, new sv(sr9Var5, f4aVar, hk4Var3, lqdVar3, fjeVar3, j8, f10, f11, cz2Var), uu5Var), uu5Var, (i11 & 112) | 3072, 0);
                    uu5Var.r(false);
                }
                rnbVar2 = rnbVar3;
                j5 = j4;
                sr9Var3 = sr9Var5;
                lqdVar2 = lqdVar3;
                fjeVar2 = fjeVar3;
                j6 = j8;
                f7 = f10;
                f6 = f11;
            } else {
                uu5Var.b0();
                sr9Var3 = sr9Var2;
                j5 = j4;
                j6 = jE;
                f6 = f5;
                fjeVar2 = fjeVarB;
                rnbVar2 = rnbVar;
                f7 = f4;
                lqdVar2 = lqdVar;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5(z, et5Var, sr9Var3, j5, lqdVar2, rnbVar2, fjeVar2, j6, f7, f6, cz2Var, i2, i3, i4) { // from class: tv
                    public final /* synthetic */ float A;
                    public final /* synthetic */ float B;
                    public final /* synthetic */ cz2 C;
                    public final /* synthetic */ int D;
                    public final /* synthetic */ int E;
                    public final /* synthetic */ short F;
                    public final /* synthetic */ boolean q;
                    public final /* synthetic */ et5 t;
                    public final /* synthetic */ sr9 u;
                    public final /* synthetic */ int v;
                    public final /* synthetic */ lqd w;
                    public final /* synthetic */ rnb x;
                    public final /* synthetic */ fje y;
                    public final /* synthetic */ long z;

                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        this.v = (int) j5;
                        this.w = lqdVar2;
                        this.x = rnbVar2;
                        this.y = fjeVar2;
                        this.z = j6;
                        this.A = f7;
                        this.B = f6;
                        this.C = cz2Var;
                        this.D = i2;
                        this.E = i3;
                        this.F = i4;
                    }

                    @Override // defpackage.ut5
                    public final Object p(Object obj2, Object obj3) {
                        ((Integer) obj3).getClass();
                        o7g.n(this.q, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, (uu5) obj2, nal.K(this.D | 1), nal.K(this.E), this.F);
                        return woi.a;
                    }
                };
            }
        }
        i5 |= 384;
        sr9Var2 = sr9Var;
        i6 = i4 & 8;
        if (i6 != 0) {
            if ((i2 & 3072) == 0) {
                j4 = j2;
                if (uu5Var.f(j4)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i5 |= i7;
            }
            if ((i2 & 24576) == 0) {
                i5 |= 8192;
            }
            if ((196608 & i2) == 0) {
                i5 |= 65536;
            }
            if ((1572864 & i2) == 0) {
                if ((i4 & 64) == 0) {
                    fjeVarB = fjeVar;
                    if (uu5Var.g(fjeVarB)) {
                    }
                    i5 |= i15;
                } else {
                    fjeVarB = fjeVar;
                }
                i5 |= i15;
            } else {
                fjeVarB = fjeVar;
            }
            if ((i2 & 12582912) == 0) {
                jE = j3;
                if ((i4 & 128) == 0) {
                    i13 = 4194304;
                } else {
                    i13 = 4194304;
                }
                i5 |= i13;
            } else {
                jE = j3;
            }
            if ((i2 & 100663296) == 0) {
                if ((i4 & 256) == 0) {
                    f4 = f2;
                    if (uu5Var.d(f4)) {
                    }
                    i5 |= i16;
                } else {
                    f4 = f2;
                }
                i5 |= i16;
            } else {
                f4 = f2;
            }
            if ((i2 & 805306368) == 0) {
                if ((i4 & 512) == 0) {
                    f5 = f3;
                    if (uu5Var.d(f5)) {
                    }
                    i5 |= i17;
                } else {
                    f5 = f3;
                }
                i5 |= i17;
            } else {
                f5 = f3;
            }
            i8 = i3 | 6;
            if ((i3 & 48) == 0) {
                if (uu5Var.i(cz2Var)) {
                    i12 = 32;
                } else {
                    i12 = 16;
                }
                i8 |= i12;
            }
            i9 = i5;
            if ((i5 & 306783379) == 306783378) {
                z2 = true;
            } else {
                z2 = true;
            }
            if (uu5Var.Y(i9 & 1, z2)) {
                uu5Var.d0();
                if ((i2 & 1) != 0) {
                    if (i14 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if (i6 != 0) {
                        j7 = 0;
                    } else {
                        j7 = j4;
                    }
                    lqd lqdVarA3 = bf3.a0(uu5Var);
                    rnb rnbVar7 = vj9.a;
                    i10 = i9 & (-516097);
                    if ((i4 & 64) != 0) {
                        i10 = i9 & (-4186113);
                        fjeVarB = kje.b(4, uu5Var);
                    }
                    if ((i4 & 128) != 0) {
                        jE = dn2.e(36, uu5Var);
                        i10 &= -29360129;
                    }
                    if ((i4 & 256) != 0) {
                        i10 &= -234881025;
                        f8 = 0.0f;
                    } else {
                        f8 = f4;
                    }
                    if ((i4 & 512) != 0) {
                        f9 = vj9.b;
                        i10 &= -1879048193;
                    } else {
                        f9 = f5;
                    }
                    sr9Var5 = sr9Var4;
                    f10 = f8;
                    f11 = f9;
                    j8 = jE;
                    lqdVar3 = lqdVarA3;
                    rnbVar3 = rnbVar7;
                    fjeVar3 = fjeVarB;
                    i11 = i10;
                    j4 = j7;
                } else {
                    if (i14 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if (i6 != 0) {
                        j7 = 0;
                    } else {
                        j7 = j4;
                    }
                    lqd lqdVarA4 = bf3.a0(uu5Var);
                    rnb rnbVar8 = vj9.a;
                    i10 = i9 & (-516097);
                    if ((i4 & 64) != 0) {
                        i10 = i9 & (-4186113);
                        fjeVarB = kje.b(4, uu5Var);
                    }
                    if ((i4 & 128) != 0) {
                        jE = dn2.e(36, uu5Var);
                        i10 &= -29360129;
                    }
                    if ((i4 & 256) != 0) {
                        i10 &= -234881025;
                        f8 = 0.0f;
                    } else {
                        f8 = f4;
                    }
                    if ((i4 & 512) != 0) {
                        f9 = vj9.b;
                        i10 &= -1879048193;
                    } else {
                        f9 = f5;
                    }
                    sr9Var5 = sr9Var4;
                    f10 = f8;
                    f11 = f9;
                    j8 = jE;
                    lqdVar3 = lqdVarA4;
                    rnbVar3 = rnbVar8;
                    fjeVar3 = fjeVarB;
                    i11 = i10;
                    j4 = j7;
                }
                uu5Var.s();
                objT = uu5Var.T();
                obj = a13.a;
                if (objT == obj) {
                    objT = new f4a(Boolean.FALSE);
                    uu5Var.t0(objT);
                }
                f4aVar = (f4a) objT;
                f4aVar.b0(Boolean.valueOf(z));
                if (((Boolean) f4aVar.t.getValue()).booleanValue()) {
                    uu5Var.i0(1165885407);
                    w04Var = (w04) uu5Var.k(x13.e);
                    zG = ((i11 & 7168) == 2048) | uu5Var.g(w04Var);
                    objT2 = uu5Var.T();
                    if (zG) {
                        objT2 = new hk4(j4, w04Var);
                        uu5Var.t0(objT2);
                    } else {
                        objT2 = new hk4(j4, w04Var);
                        uu5Var.t0(objT2);
                    }
                    hk4 hk4Var4 = (hk4) objT2;
                    ww.a(hk4Var4, et5Var2, rnbVar3, ul8.N(-917492520, new sv(sr9Var5, f4aVar, hk4Var4, lqdVar3, fjeVar3, j8, f10, f11, cz2Var), uu5Var), uu5Var, (i11 & 112) | 3072, 0);
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(1165885407);
                    w04Var = (w04) uu5Var.k(x13.e);
                    zG = ((i11 & 7168) == 2048) | uu5Var.g(w04Var);
                    objT2 = uu5Var.T();
                    if (zG) {
                        objT2 = new hk4(j4, w04Var);
                        uu5Var.t0(objT2);
                    } else {
                        objT2 = new hk4(j4, w04Var);
                        uu5Var.t0(objT2);
                    }
                    hk4 hk4Var5 = (hk4) objT2;
                    ww.a(hk4Var5, et5Var2, rnbVar3, ul8.N(-917492520, new sv(sr9Var5, f4aVar, hk4Var5, lqdVar3, fjeVar3, j8, f10, f11, cz2Var), uu5Var), uu5Var, (i11 & 112) | 3072, 0);
                    uu5Var.r(false);
                }
                rnbVar2 = rnbVar3;
                j5 = j4;
                sr9Var3 = sr9Var5;
                lqdVar2 = lqdVar3;
                fjeVar2 = fjeVar3;
                j6 = j8;
                f7 = f10;
                f6 = f11;
            } else {
                uu5Var.b0();
                sr9Var3 = sr9Var2;
                j5 = j4;
                j6 = jE;
                f6 = f5;
                fjeVar2 = fjeVarB;
                rnbVar2 = rnbVar;
                f7 = f4;
                lqdVar2 = lqdVar;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5(z, et5Var, sr9Var3, j5, lqdVar2, rnbVar2, fjeVar2, j6, f7, f6, cz2Var, i2, i3, i4) { // from class: tv
                    public final /* synthetic */ float A;
                    public final /* synthetic */ float B;
                    public final /* synthetic */ cz2 C;
                    public final /* synthetic */ int D;
                    public final /* synthetic */ int E;
                    public final /* synthetic */ short F;
                    public final /* synthetic */ boolean q;
                    public final /* synthetic */ et5 t;
                    public final /* synthetic */ sr9 u;
                    public final /* synthetic */ int v;
                    public final /* synthetic */ lqd w;
                    public final /* synthetic */ rnb x;
                    public final /* synthetic */ fje y;
                    public final /* synthetic */ long z;

                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        this.v = (int) j5;
                        this.w = lqdVar2;
                        this.x = rnbVar2;
                        this.y = fjeVar2;
                        this.z = j6;
                        this.A = f7;
                        this.B = f6;
                        this.C = cz2Var;
                        this.D = i2;
                        this.E = i3;
                        this.F = i4;
                    }

                    @Override // defpackage.ut5
                    public final Object p(Object obj2, Object obj3) {
                        ((Integer) obj3).getClass();
                        o7g.n(this.q, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, (uu5) obj2, nal.K(this.D | 1), nal.K(this.E), this.F);
                        return woi.a;
                    }
                };
            }
        }
        i5 |= 3072;
        j4 = j2;
        if ((i2 & 24576) == 0) {
            i5 |= 8192;
        }
        if ((196608 & i2) == 0) {
            i5 |= 65536;
        }
        if ((1572864 & i2) == 0) {
            if ((i4 & 64) == 0) {
                fjeVarB = fjeVar;
                if (uu5Var.g(fjeVarB)) {
                }
                i5 |= i15;
            } else {
                fjeVarB = fjeVar;
            }
            i5 |= i15;
        } else {
            fjeVarB = fjeVar;
        }
        if ((i2 & 12582912) == 0) {
            jE = j3;
            if ((i4 & 128) == 0) {
                i13 = 4194304;
            } else {
                i13 = 4194304;
            }
            i5 |= i13;
        } else {
            jE = j3;
        }
        if ((i2 & 100663296) == 0) {
            if ((i4 & 256) == 0) {
                f4 = f2;
                if (uu5Var.d(f4)) {
                }
                i5 |= i16;
            } else {
                f4 = f2;
            }
            i5 |= i16;
        } else {
            f4 = f2;
        }
        if ((i2 & 805306368) == 0) {
            if ((i4 & 512) == 0) {
                f5 = f3;
                if (uu5Var.d(f5)) {
                }
                i5 |= i17;
            } else {
                f5 = f3;
            }
            i5 |= i17;
        } else {
            f5 = f3;
        }
        i8 = i3 | 6;
        if ((i3 & 48) == 0) {
            if (uu5Var.i(cz2Var)) {
                i12 = 32;
            } else {
                i12 = 16;
            }
            i8 |= i12;
        }
        i9 = i5;
        if ((i5 & 306783379) == 306783378) {
            z2 = true;
        } else {
            z2 = true;
        }
        if (uu5Var.Y(i9 & 1, z2)) {
            uu5Var.d0();
            if ((i2 & 1) != 0) {
                if (i14 != 0) {
                    sr9Var4 = pr9.q;
                } else {
                    sr9Var4 = sr9Var2;
                }
                if (i6 != 0) {
                    j7 = 0;
                } else {
                    j7 = j4;
                }
                lqd lqdVarA5 = bf3.a0(uu5Var);
                rnb rnbVar9 = vj9.a;
                i10 = i9 & (-516097);
                if ((i4 & 64) != 0) {
                    i10 = i9 & (-4186113);
                    fjeVarB = kje.b(4, uu5Var);
                }
                if ((i4 & 128) != 0) {
                    jE = dn2.e(36, uu5Var);
                    i10 &= -29360129;
                }
                if ((i4 & 256) != 0) {
                    i10 &= -234881025;
                    f8 = 0.0f;
                } else {
                    f8 = f4;
                }
                if ((i4 & 512) != 0) {
                    f9 = vj9.b;
                    i10 &= -1879048193;
                } else {
                    f9 = f5;
                }
                sr9Var5 = sr9Var4;
                f10 = f8;
                f11 = f9;
                j8 = jE;
                lqdVar3 = lqdVarA5;
                rnbVar3 = rnbVar9;
                fjeVar3 = fjeVarB;
                i11 = i10;
                j4 = j7;
            } else {
                if (i14 != 0) {
                    sr9Var4 = pr9.q;
                } else {
                    sr9Var4 = sr9Var2;
                }
                if (i6 != 0) {
                    j7 = 0;
                } else {
                    j7 = j4;
                }
                lqd lqdVarA6 = bf3.a0(uu5Var);
                rnb rnbVar10 = vj9.a;
                i10 = i9 & (-516097);
                if ((i4 & 64) != 0) {
                    i10 = i9 & (-4186113);
                    fjeVarB = kje.b(4, uu5Var);
                }
                if ((i4 & 128) != 0) {
                    jE = dn2.e(36, uu5Var);
                    i10 &= -29360129;
                }
                if ((i4 & 256) != 0) {
                    i10 &= -234881025;
                    f8 = 0.0f;
                } else {
                    f8 = f4;
                }
                if ((i4 & 512) != 0) {
                    f9 = vj9.b;
                    i10 &= -1879048193;
                } else {
                    f9 = f5;
                }
                sr9Var5 = sr9Var4;
                f10 = f8;
                f11 = f9;
                j8 = jE;
                lqdVar3 = lqdVarA6;
                rnbVar3 = rnbVar10;
                fjeVar3 = fjeVarB;
                i11 = i10;
                j4 = j7;
            }
            uu5Var.s();
            objT = uu5Var.T();
            obj = a13.a;
            if (objT == obj) {
                objT = new f4a(Boolean.FALSE);
                uu5Var.t0(objT);
            }
            f4aVar = (f4a) objT;
            f4aVar.b0(Boolean.valueOf(z));
            if (((Boolean) f4aVar.t.getValue()).booleanValue()) {
                uu5Var.i0(1165885407);
                w04Var = (w04) uu5Var.k(x13.e);
                zG = ((i11 & 7168) == 2048) | uu5Var.g(w04Var);
                objT2 = uu5Var.T();
                if (zG) {
                    objT2 = new hk4(j4, w04Var);
                    uu5Var.t0(objT2);
                } else {
                    objT2 = new hk4(j4, w04Var);
                    uu5Var.t0(objT2);
                }
                hk4 hk4Var6 = (hk4) objT2;
                ww.a(hk4Var6, et5Var2, rnbVar3, ul8.N(-917492520, new sv(sr9Var5, f4aVar, hk4Var6, lqdVar3, fjeVar3, j8, f10, f11, cz2Var), uu5Var), uu5Var, (i11 & 112) | 3072, 0);
                uu5Var.r(false);
            } else {
                uu5Var.i0(1165885407);
                w04Var = (w04) uu5Var.k(x13.e);
                zG = ((i11 & 7168) == 2048) | uu5Var.g(w04Var);
                objT2 = uu5Var.T();
                if (zG) {
                    objT2 = new hk4(j4, w04Var);
                    uu5Var.t0(objT2);
                } else {
                    objT2 = new hk4(j4, w04Var);
                    uu5Var.t0(objT2);
                }
                hk4 hk4Var7 = (hk4) objT2;
                ww.a(hk4Var7, et5Var2, rnbVar3, ul8.N(-917492520, new sv(sr9Var5, f4aVar, hk4Var7, lqdVar3, fjeVar3, j8, f10, f11, cz2Var), uu5Var), uu5Var, (i11 & 112) | 3072, 0);
                uu5Var.r(false);
            }
            rnbVar2 = rnbVar3;
            j5 = j4;
            sr9Var3 = sr9Var5;
            lqdVar2 = lqdVar3;
            fjeVar2 = fjeVar3;
            j6 = j8;
            f7 = f10;
            f6 = f11;
        } else {
            uu5Var.b0();
            sr9Var3 = sr9Var2;
            j5 = j4;
            j6 = jE;
            f6 = f5;
            fjeVar2 = fjeVarB;
            rnbVar2 = rnbVar;
            f7 = f4;
            lqdVar2 = lqdVar;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(z, et5Var, sr9Var3, j5, lqdVar2, rnbVar2, fjeVar2, j6, f7, f6, cz2Var, i2, i3, i4) { // from class: tv
                public final /* synthetic */ float A;
                public final /* synthetic */ float B;
                public final /* synthetic */ cz2 C;
                public final /* synthetic */ int D;
                public final /* synthetic */ int E;
                public final /* synthetic */ short F;
                public final /* synthetic */ boolean q;
                public final /* synthetic */ et5 t;
                public final /* synthetic */ sr9 u;
                public final /* synthetic */ int v;
                public final /* synthetic */ lqd w;
                public final /* synthetic */ rnb x;
                public final /* synthetic */ fje y;
                public final /* synthetic */ long z;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.v = (int) j5;
                    this.w = lqdVar2;
                    this.x = rnbVar2;
                    this.y = fjeVar2;
                    this.z = j6;
                    this.A = f7;
                    this.B = f6;
                    this.C = cz2Var;
                    this.D = i2;
                    this.E = i3;
                    this.F = i4;
                }

                @Override // defpackage.ut5
                public final Object p(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    o7g.n(this.q, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, (uu5) obj2, nal.K(this.D | 1), nal.K(this.E), this.F);
                    return woi.a;
                }
            };
        }
    }

    public static int n0(Object obj, qod qodVar, byte[] bArr, int i2, int i3, int i4, ie0 ie0Var) {
        cl9 cl9Var = (cl9) qodVar;
        int i5 = ie0Var.d + 1;
        ie0Var.d = i5;
        if (i5 >= 100) {
            throw new n87("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int iD = cl9Var.D(obj, bArr, i2, i3, i4, ie0Var);
        ie0Var.d--;
        ie0Var.c = obj;
        return iD;
    }

    /* JADX WARN: Code duplicated, block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x0052  */
    /* JADX WARN: Code duplicated, block: B:33:0x0057  */
    /* JADX WARN: Code duplicated, block: B:35:0x005b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0063  */
    /* JADX WARN: Code duplicated, block: B:38:0x0066  */
    /* JADX WARN: Code duplicated, block: B:42:0x006d  */
    /* JADX WARN: Code duplicated, block: B:44:0x0072  */
    /* JADX WARN: Code duplicated, block: B:46:0x0076  */
    /* JADX WARN: Code duplicated, block: B:48:0x007e  */
    /* JADX WARN: Code duplicated, block: B:49:0x0081  */
    /* JADX WARN: Code duplicated, block: B:53:0x008a  */
    /* JADX WARN: Code duplicated, block: B:55:0x008e  */
    /* JADX WARN: Code duplicated, block: B:57:0x0091  */
    /* JADX WARN: Code duplicated, block: B:59:0x0099  */
    /* JADX WARN: Code duplicated, block: B:60:0x009c  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:70:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:71:0x00be  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:82:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:92:0x0105  */
    /* JADX WARN: Code duplicated, block: B:93:0x013a  */
    /* JADX WARN: Code duplicated, block: B:96:0x015b  */
    /* JADX WARN: Code duplicated, block: B:99:0x016c  */
    public static final void o(ut5 ut5Var, et5 et5Var, sr9 sr9Var, ut5 ut5Var2, cz2 cz2Var, boolean z, xj9 xj9Var, s1b s1bVar, uu5 uu5Var, int i2, int i3) {
        ut5 ut5Var3;
        int i4;
        et5 et5Var2;
        sr9 sr9Var2;
        int i5;
        ut5 ut5Var4;
        int i6;
        int i7;
        cz2 cz2Var2;
        int i8;
        int i9;
        boolean z2;
        int i10;
        int i11;
        boolean z3;
        xj9 xj9Var2;
        s1b s1bVar2;
        sr9 sr9Var3;
        ut5 ut5Var5;
        cz2 cz2Var3;
        boolean z4;
        f0d f0dVarW;
        sr9 sr9Var4;
        cn2 cn2Var;
        xj9 xj9Var3;
        s1b s1bVar3;
        cz2 cz2Var4;
        int i12;
        xj9 xj9Var4;
        uu5Var.k0(-532959117);
        if ((i2 & 6) == 0) {
            ut5Var3 = ut5Var;
            i4 = (uu5Var.i(ut5Var3) ? 4 : 2) | i2;
        } else {
            ut5Var3 = ut5Var;
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            et5Var2 = et5Var;
            i4 |= uu5Var.i(et5Var2) ? 32 : 16;
        } else {
            et5Var2 = et5Var;
        }
        int i13 = i3 & 4;
        if (i13 == 0) {
            if ((i2 & 384) == 0) {
                sr9Var2 = sr9Var;
                i4 |= uu5Var.g(sr9Var2) ? 256 : 128;
            }
            i5 = i3 & 8;
            if (i5 != 0) {
                if ((i2 & 3072) == 0) {
                    ut5Var4 = ut5Var2;
                    if (uu5Var.i(ut5Var4)) {
                        i6 = 2048;
                    } else {
                        i6 = 1024;
                    }
                    i4 |= i6;
                }
                i7 = i3 & 16;
                if (i7 != 0) {
                    if ((i2 & 24576) == 0) {
                        cz2Var2 = cz2Var;
                        if (uu5Var.i(cz2Var2)) {
                            i8 = 16384;
                        } else {
                            i8 = 8192;
                        }
                        i4 |= i8;
                    }
                    i9 = i3 & 32;
                    if (i9 != 0) {
                        if ((196608 & i2) == 0) {
                            z2 = z;
                            if (uu5Var.h(z2)) {
                                i10 = 131072;
                            } else {
                                i10 = 65536;
                            }
                            i4 |= i10;
                        }
                        if ((1572864 & i2) == 0) {
                            i4 |= 524288;
                        }
                        if ((12582912 & i2) == 0) {
                            i4 |= 4194304;
                        }
                        i11 = i4 | 100663296;
                        if ((38347923 & i11) != 38347922) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (uu5Var.Y(i11 & 1, z3)) {
                            uu5Var.d0();
                            if ((i2 & 1) != 0 || uu5Var.D()) {
                                if (i13 != 0) {
                                    sr9Var4 = pr9.q;
                                } else {
                                    sr9Var4 = sr9Var2;
                                }
                                if (i5 != 0) {
                                    ut5Var4 = null;
                                }
                                if (i7 != 0) {
                                    cz2Var2 = null;
                                }
                                if (i9 != 0) {
                                    z2 = true;
                                }
                                rnb rnbVar = vj9.a;
                                cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
                                xj9Var3 = cn2Var.k0;
                                if (xj9Var3 == null) {
                                    xj9 xj9Var5 = new xj9(dn2.d(cn2Var, 17), dn2.d(cn2Var, 18), dn2.d(cn2Var, 18), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)));
                                    cn2Var.k0 = xj9Var5;
                                    xj9Var3 = xj9Var5;
                                }
                                s1bVar3 = vj9.c;
                                cz2Var4 = cz2Var2;
                                i12 = i11 & (-33030145);
                                xj9Var4 = xj9Var3;
                            } else {
                                uu5Var.b0();
                                s1bVar3 = s1bVar;
                                sr9Var4 = sr9Var2;
                                cz2Var4 = cz2Var2;
                                i12 = i11 & (-33030145);
                                xj9Var4 = xj9Var;
                            }
                            boolean z5 = z2;
                            uu5Var.s();
                            ut5 ut5Var6 = ut5Var4;
                            xj9 xj9Var6 = xj9Var4;
                            et5 et5Var3 = et5Var2;
                            sr9 sr9Var5 = sr9Var4;
                            ik9.b(ut5Var3, et5Var3, sr9Var5, ut5Var6, cz2Var4, z5, xj9Var6, s1bVar3, uu5Var, i12 & 268435454);
                            s1bVar2 = s1bVar3;
                            xj9Var2 = xj9Var6;
                            z4 = z5;
                            cz2Var3 = cz2Var4;
                            ut5Var5 = ut5Var6;
                            sr9Var3 = sr9Var5;
                        } else {
                            uu5Var.b0();
                            xj9Var2 = xj9Var;
                            s1bVar2 = s1bVar;
                            sr9Var3 = sr9Var2;
                            ut5Var5 = ut5Var4;
                            cz2Var3 = cz2Var2;
                            z4 = z2;
                        }
                        f0dVarW = uu5Var.w();
                        if (f0dVarW != null) {
                            f0dVarW.d = new uv(ut5Var, et5Var, sr9Var3, ut5Var5, cz2Var3, z4, xj9Var2, s1bVar2, i2, i3);
                        }
                    }
                    i4 |= 196608;
                    z2 = z;
                    if ((1572864 & i2) == 0) {
                        i4 |= 524288;
                    }
                    if ((12582912 & i2) == 0) {
                        i4 |= 4194304;
                    }
                    i11 = i4 | 100663296;
                    if ((38347923 & i11) != 38347922) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (uu5Var.Y(i11 & 1, z3)) {
                        uu5Var.d0();
                        if ((i2 & 1) != 0) {
                            if (i13 != 0) {
                                sr9Var4 = pr9.q;
                            } else {
                                sr9Var4 = sr9Var2;
                            }
                            if (i5 != 0) {
                                ut5Var4 = null;
                            }
                            if (i7 != 0) {
                                cz2Var2 = null;
                            }
                            if (i9 != 0) {
                                z2 = true;
                            }
                            rnb rnbVar2 = vj9.a;
                            cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
                            xj9Var3 = cn2Var.k0;
                            if (xj9Var3 == null) {
                                xj9 xj9Var7 = new xj9(dn2.d(cn2Var, 17), dn2.d(cn2Var, 18), dn2.d(cn2Var, 18), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)));
                                cn2Var.k0 = xj9Var7;
                                xj9Var3 = xj9Var7;
                            }
                            s1bVar3 = vj9.c;
                            cz2Var4 = cz2Var2;
                            i12 = i11 & (-33030145);
                            xj9Var4 = xj9Var3;
                        } else {
                            if (i13 != 0) {
                                sr9Var4 = pr9.q;
                            } else {
                                sr9Var4 = sr9Var2;
                            }
                            if (i5 != 0) {
                                ut5Var4 = null;
                            }
                            if (i7 != 0) {
                                cz2Var2 = null;
                            }
                            if (i9 != 0) {
                                z2 = true;
                            }
                            rnb rnbVar3 = vj9.a;
                            cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
                            xj9Var3 = cn2Var.k0;
                            if (xj9Var3 == null) {
                                xj9 xj9Var8 = new xj9(dn2.d(cn2Var, 17), dn2.d(cn2Var, 18), dn2.d(cn2Var, 18), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)));
                                cn2Var.k0 = xj9Var8;
                                xj9Var3 = xj9Var8;
                            }
                            s1bVar3 = vj9.c;
                            cz2Var4 = cz2Var2;
                            i12 = i11 & (-33030145);
                            xj9Var4 = xj9Var3;
                        }
                        boolean z6 = z2;
                        uu5Var.s();
                        ut5 ut5Var7 = ut5Var4;
                        xj9 xj9Var9 = xj9Var4;
                        et5 et5Var4 = et5Var2;
                        sr9 sr9Var6 = sr9Var4;
                        ik9.b(ut5Var3, et5Var4, sr9Var6, ut5Var7, cz2Var4, z6, xj9Var9, s1bVar3, uu5Var, i12 & 268435454);
                        s1bVar2 = s1bVar3;
                        xj9Var2 = xj9Var9;
                        z4 = z6;
                        cz2Var3 = cz2Var4;
                        ut5Var5 = ut5Var7;
                        sr9Var3 = sr9Var6;
                    } else {
                        uu5Var.b0();
                        xj9Var2 = xj9Var;
                        s1bVar2 = s1bVar;
                        sr9Var3 = sr9Var2;
                        ut5Var5 = ut5Var4;
                        cz2Var3 = cz2Var2;
                        z4 = z2;
                    }
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new uv(ut5Var, et5Var, sr9Var3, ut5Var5, cz2Var3, z4, xj9Var2, s1bVar2, i2, i3);
                    }
                }
                i4 |= 24576;
                cz2Var2 = cz2Var;
                i9 = i3 & 32;
                if (i9 != 0) {
                    if ((196608 & i2) == 0) {
                        z2 = z;
                        if (uu5Var.h(z2)) {
                            i10 = 131072;
                        } else {
                            i10 = 65536;
                        }
                        i4 |= i10;
                    }
                    if ((1572864 & i2) == 0) {
                        i4 |= 524288;
                    }
                    if ((12582912 & i2) == 0) {
                        i4 |= 4194304;
                    }
                    i11 = i4 | 100663296;
                    if ((38347923 & i11) != 38347922) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (uu5Var.Y(i11 & 1, z3)) {
                        uu5Var.d0();
                        if ((i2 & 1) != 0) {
                            if (i13 != 0) {
                                sr9Var4 = pr9.q;
                            } else {
                                sr9Var4 = sr9Var2;
                            }
                            if (i5 != 0) {
                                ut5Var4 = null;
                            }
                            if (i7 != 0) {
                                cz2Var2 = null;
                            }
                            if (i9 != 0) {
                                z2 = true;
                            }
                            rnb rnbVar4 = vj9.a;
                            cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
                            xj9Var3 = cn2Var.k0;
                            if (xj9Var3 == null) {
                                xj9 xj9Var10 = new xj9(dn2.d(cn2Var, 17), dn2.d(cn2Var, 18), dn2.d(cn2Var, 18), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)));
                                cn2Var.k0 = xj9Var10;
                                xj9Var3 = xj9Var10;
                            }
                            s1bVar3 = vj9.c;
                            cz2Var4 = cz2Var2;
                            i12 = i11 & (-33030145);
                            xj9Var4 = xj9Var3;
                        } else {
                            if (i13 != 0) {
                                sr9Var4 = pr9.q;
                            } else {
                                sr9Var4 = sr9Var2;
                            }
                            if (i5 != 0) {
                                ut5Var4 = null;
                            }
                            if (i7 != 0) {
                                cz2Var2 = null;
                            }
                            if (i9 != 0) {
                                z2 = true;
                            }
                            rnb rnbVar5 = vj9.a;
                            cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
                            xj9Var3 = cn2Var.k0;
                            if (xj9Var3 == null) {
                                xj9 xj9Var11 = new xj9(dn2.d(cn2Var, 17), dn2.d(cn2Var, 18), dn2.d(cn2Var, 18), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)));
                                cn2Var.k0 = xj9Var11;
                                xj9Var3 = xj9Var11;
                            }
                            s1bVar3 = vj9.c;
                            cz2Var4 = cz2Var2;
                            i12 = i11 & (-33030145);
                            xj9Var4 = xj9Var3;
                        }
                        boolean z7 = z2;
                        uu5Var.s();
                        ut5 ut5Var8 = ut5Var4;
                        xj9 xj9Var12 = xj9Var4;
                        et5 et5Var5 = et5Var2;
                        sr9 sr9Var7 = sr9Var4;
                        ik9.b(ut5Var3, et5Var5, sr9Var7, ut5Var8, cz2Var4, z7, xj9Var12, s1bVar3, uu5Var, i12 & 268435454);
                        s1bVar2 = s1bVar3;
                        xj9Var2 = xj9Var12;
                        z4 = z7;
                        cz2Var3 = cz2Var4;
                        ut5Var5 = ut5Var8;
                        sr9Var3 = sr9Var7;
                    } else {
                        uu5Var.b0();
                        xj9Var2 = xj9Var;
                        s1bVar2 = s1bVar;
                        sr9Var3 = sr9Var2;
                        ut5Var5 = ut5Var4;
                        cz2Var3 = cz2Var2;
                        z4 = z2;
                    }
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new uv(ut5Var, et5Var, sr9Var3, ut5Var5, cz2Var3, z4, xj9Var2, s1bVar2, i2, i3);
                    }
                }
                i4 |= 196608;
                z2 = z;
                if ((1572864 & i2) == 0) {
                    i4 |= 524288;
                }
                if ((12582912 & i2) == 0) {
                    i4 |= 4194304;
                }
                i11 = i4 | 100663296;
                if ((38347923 & i11) != 38347922) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (uu5Var.Y(i11 & 1, z3)) {
                    uu5Var.d0();
                    if ((i2 & 1) != 0) {
                        if (i13 != 0) {
                            sr9Var4 = pr9.q;
                        } else {
                            sr9Var4 = sr9Var2;
                        }
                        if (i5 != 0) {
                            ut5Var4 = null;
                        }
                        if (i7 != 0) {
                            cz2Var2 = null;
                        }
                        if (i9 != 0) {
                            z2 = true;
                        }
                        rnb rnbVar6 = vj9.a;
                        cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
                        xj9Var3 = cn2Var.k0;
                        if (xj9Var3 == null) {
                            xj9 xj9Var13 = new xj9(dn2.d(cn2Var, 17), dn2.d(cn2Var, 18), dn2.d(cn2Var, 18), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)));
                            cn2Var.k0 = xj9Var13;
                            xj9Var3 = xj9Var13;
                        }
                        s1bVar3 = vj9.c;
                        cz2Var4 = cz2Var2;
                        i12 = i11 & (-33030145);
                        xj9Var4 = xj9Var3;
                    } else {
                        if (i13 != 0) {
                            sr9Var4 = pr9.q;
                        } else {
                            sr9Var4 = sr9Var2;
                        }
                        if (i5 != 0) {
                            ut5Var4 = null;
                        }
                        if (i7 != 0) {
                            cz2Var2 = null;
                        }
                        if (i9 != 0) {
                            z2 = true;
                        }
                        rnb rnbVar7 = vj9.a;
                        cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
                        xj9Var3 = cn2Var.k0;
                        if (xj9Var3 == null) {
                            xj9 xj9Var14 = new xj9(dn2.d(cn2Var, 17), dn2.d(cn2Var, 18), dn2.d(cn2Var, 18), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)));
                            cn2Var.k0 = xj9Var14;
                            xj9Var3 = xj9Var14;
                        }
                        s1bVar3 = vj9.c;
                        cz2Var4 = cz2Var2;
                        i12 = i11 & (-33030145);
                        xj9Var4 = xj9Var3;
                    }
                    boolean z8 = z2;
                    uu5Var.s();
                    ut5 ut5Var9 = ut5Var4;
                    xj9 xj9Var15 = xj9Var4;
                    et5 et5Var6 = et5Var2;
                    sr9 sr9Var8 = sr9Var4;
                    ik9.b(ut5Var3, et5Var6, sr9Var8, ut5Var9, cz2Var4, z8, xj9Var15, s1bVar3, uu5Var, i12 & 268435454);
                    s1bVar2 = s1bVar3;
                    xj9Var2 = xj9Var15;
                    z4 = z8;
                    cz2Var3 = cz2Var4;
                    ut5Var5 = ut5Var9;
                    sr9Var3 = sr9Var8;
                } else {
                    uu5Var.b0();
                    xj9Var2 = xj9Var;
                    s1bVar2 = s1bVar;
                    sr9Var3 = sr9Var2;
                    ut5Var5 = ut5Var4;
                    cz2Var3 = cz2Var2;
                    z4 = z2;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new uv(ut5Var, et5Var, sr9Var3, ut5Var5, cz2Var3, z4, xj9Var2, s1bVar2, i2, i3);
                }
            }
            i4 |= 3072;
            ut5Var4 = ut5Var2;
            i7 = i3 & 16;
            if (i7 != 0) {
                if ((i2 & 24576) == 0) {
                    cz2Var2 = cz2Var;
                    if (uu5Var.i(cz2Var2)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i4 |= i8;
                }
                i9 = i3 & 32;
                if (i9 != 0) {
                    if ((196608 & i2) == 0) {
                        z2 = z;
                        if (uu5Var.h(z2)) {
                            i10 = 131072;
                        } else {
                            i10 = 65536;
                        }
                        i4 |= i10;
                    }
                    if ((1572864 & i2) == 0) {
                        i4 |= 524288;
                    }
                    if ((12582912 & i2) == 0) {
                        i4 |= 4194304;
                    }
                    i11 = i4 | 100663296;
                    if ((38347923 & i11) != 38347922) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (uu5Var.Y(i11 & 1, z3)) {
                        uu5Var.d0();
                        if ((i2 & 1) != 0) {
                            if (i13 != 0) {
                                sr9Var4 = pr9.q;
                            } else {
                                sr9Var4 = sr9Var2;
                            }
                            if (i5 != 0) {
                                ut5Var4 = null;
                            }
                            if (i7 != 0) {
                                cz2Var2 = null;
                            }
                            if (i9 != 0) {
                                z2 = true;
                            }
                            rnb rnbVar8 = vj9.a;
                            cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
                            xj9Var3 = cn2Var.k0;
                            if (xj9Var3 == null) {
                                xj9 xj9Var16 = new xj9(dn2.d(cn2Var, 17), dn2.d(cn2Var, 18), dn2.d(cn2Var, 18), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)));
                                cn2Var.k0 = xj9Var16;
                                xj9Var3 = xj9Var16;
                            }
                            s1bVar3 = vj9.c;
                            cz2Var4 = cz2Var2;
                            i12 = i11 & (-33030145);
                            xj9Var4 = xj9Var3;
                        } else {
                            if (i13 != 0) {
                                sr9Var4 = pr9.q;
                            } else {
                                sr9Var4 = sr9Var2;
                            }
                            if (i5 != 0) {
                                ut5Var4 = null;
                            }
                            if (i7 != 0) {
                                cz2Var2 = null;
                            }
                            if (i9 != 0) {
                                z2 = true;
                            }
                            rnb rnbVar9 = vj9.a;
                            cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
                            xj9Var3 = cn2Var.k0;
                            if (xj9Var3 == null) {
                                xj9 xj9Var17 = new xj9(dn2.d(cn2Var, 17), dn2.d(cn2Var, 18), dn2.d(cn2Var, 18), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)));
                                cn2Var.k0 = xj9Var17;
                                xj9Var3 = xj9Var17;
                            }
                            s1bVar3 = vj9.c;
                            cz2Var4 = cz2Var2;
                            i12 = i11 & (-33030145);
                            xj9Var4 = xj9Var3;
                        }
                        boolean z9 = z2;
                        uu5Var.s();
                        ut5 ut5Var10 = ut5Var4;
                        xj9 xj9Var18 = xj9Var4;
                        et5 et5Var7 = et5Var2;
                        sr9 sr9Var9 = sr9Var4;
                        ik9.b(ut5Var3, et5Var7, sr9Var9, ut5Var10, cz2Var4, z9, xj9Var18, s1bVar3, uu5Var, i12 & 268435454);
                        s1bVar2 = s1bVar3;
                        xj9Var2 = xj9Var18;
                        z4 = z9;
                        cz2Var3 = cz2Var4;
                        ut5Var5 = ut5Var10;
                        sr9Var3 = sr9Var9;
                    } else {
                        uu5Var.b0();
                        xj9Var2 = xj9Var;
                        s1bVar2 = s1bVar;
                        sr9Var3 = sr9Var2;
                        ut5Var5 = ut5Var4;
                        cz2Var3 = cz2Var2;
                        z4 = z2;
                    }
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new uv(ut5Var, et5Var, sr9Var3, ut5Var5, cz2Var3, z4, xj9Var2, s1bVar2, i2, i3);
                    }
                }
                i4 |= 196608;
                z2 = z;
                if ((1572864 & i2) == 0) {
                    i4 |= 524288;
                }
                if ((12582912 & i2) == 0) {
                    i4 |= 4194304;
                }
                i11 = i4 | 100663296;
                if ((38347923 & i11) != 38347922) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (uu5Var.Y(i11 & 1, z3)) {
                    uu5Var.d0();
                    if ((i2 & 1) != 0) {
                        if (i13 != 0) {
                            sr9Var4 = pr9.q;
                        } else {
                            sr9Var4 = sr9Var2;
                        }
                        if (i5 != 0) {
                            ut5Var4 = null;
                        }
                        if (i7 != 0) {
                            cz2Var2 = null;
                        }
                        if (i9 != 0) {
                            z2 = true;
                        }
                        rnb rnbVar10 = vj9.a;
                        cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
                        xj9Var3 = cn2Var.k0;
                        if (xj9Var3 == null) {
                            xj9 xj9Var19 = new xj9(dn2.d(cn2Var, 17), dn2.d(cn2Var, 18), dn2.d(cn2Var, 18), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)));
                            cn2Var.k0 = xj9Var19;
                            xj9Var3 = xj9Var19;
                        }
                        s1bVar3 = vj9.c;
                        cz2Var4 = cz2Var2;
                        i12 = i11 & (-33030145);
                        xj9Var4 = xj9Var3;
                    } else {
                        if (i13 != 0) {
                            sr9Var4 = pr9.q;
                        } else {
                            sr9Var4 = sr9Var2;
                        }
                        if (i5 != 0) {
                            ut5Var4 = null;
                        }
                        if (i7 != 0) {
                            cz2Var2 = null;
                        }
                        if (i9 != 0) {
                            z2 = true;
                        }
                        rnb rnbVar11 = vj9.a;
                        cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
                        xj9Var3 = cn2Var.k0;
                        if (xj9Var3 == null) {
                            xj9 xj9Var110 = new xj9(dn2.d(cn2Var, 17), dn2.d(cn2Var, 18), dn2.d(cn2Var, 18), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)));
                            cn2Var.k0 = xj9Var110;
                            xj9Var3 = xj9Var110;
                        }
                        s1bVar3 = vj9.c;
                        cz2Var4 = cz2Var2;
                        i12 = i11 & (-33030145);
                        xj9Var4 = xj9Var3;
                    }
                    boolean z10 = z2;
                    uu5Var.s();
                    ut5 ut5Var11 = ut5Var4;
                    xj9 xj9Var111 = xj9Var4;
                    et5 et5Var8 = et5Var2;
                    sr9 sr9Var10 = sr9Var4;
                    ik9.b(ut5Var3, et5Var8, sr9Var10, ut5Var11, cz2Var4, z10, xj9Var111, s1bVar3, uu5Var, i12 & 268435454);
                    s1bVar2 = s1bVar3;
                    xj9Var2 = xj9Var111;
                    z4 = z10;
                    cz2Var3 = cz2Var4;
                    ut5Var5 = ut5Var11;
                    sr9Var3 = sr9Var10;
                } else {
                    uu5Var.b0();
                    xj9Var2 = xj9Var;
                    s1bVar2 = s1bVar;
                    sr9Var3 = sr9Var2;
                    ut5Var5 = ut5Var4;
                    cz2Var3 = cz2Var2;
                    z4 = z2;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new uv(ut5Var, et5Var, sr9Var3, ut5Var5, cz2Var3, z4, xj9Var2, s1bVar2, i2, i3);
                }
            }
            i4 |= 24576;
            cz2Var2 = cz2Var;
            i9 = i3 & 32;
            if (i9 != 0) {
                if ((196608 & i2) == 0) {
                    z2 = z;
                    if (uu5Var.h(z2)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i4 |= i10;
                }
                if ((1572864 & i2) == 0) {
                    i4 |= 524288;
                }
                if ((12582912 & i2) == 0) {
                    i4 |= 4194304;
                }
                i11 = i4 | 100663296;
                if ((38347923 & i11) != 38347922) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (uu5Var.Y(i11 & 1, z3)) {
                    uu5Var.d0();
                    if ((i2 & 1) != 0) {
                        if (i13 != 0) {
                            sr9Var4 = pr9.q;
                        } else {
                            sr9Var4 = sr9Var2;
                        }
                        if (i5 != 0) {
                            ut5Var4 = null;
                        }
                        if (i7 != 0) {
                            cz2Var2 = null;
                        }
                        if (i9 != 0) {
                            z2 = true;
                        }
                        rnb rnbVar12 = vj9.a;
                        cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
                        xj9Var3 = cn2Var.k0;
                        if (xj9Var3 == null) {
                            xj9 xj9Var112 = new xj9(dn2.d(cn2Var, 17), dn2.d(cn2Var, 18), dn2.d(cn2Var, 18), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)));
                            cn2Var.k0 = xj9Var112;
                            xj9Var3 = xj9Var112;
                        }
                        s1bVar3 = vj9.c;
                        cz2Var4 = cz2Var2;
                        i12 = i11 & (-33030145);
                        xj9Var4 = xj9Var3;
                    } else {
                        if (i13 != 0) {
                            sr9Var4 = pr9.q;
                        } else {
                            sr9Var4 = sr9Var2;
                        }
                        if (i5 != 0) {
                            ut5Var4 = null;
                        }
                        if (i7 != 0) {
                            cz2Var2 = null;
                        }
                        if (i9 != 0) {
                            z2 = true;
                        }
                        rnb rnbVar13 = vj9.a;
                        cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
                        xj9Var3 = cn2Var.k0;
                        if (xj9Var3 == null) {
                            xj9 xj9Var113 = new xj9(dn2.d(cn2Var, 17), dn2.d(cn2Var, 18), dn2.d(cn2Var, 18), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)));
                            cn2Var.k0 = xj9Var113;
                            xj9Var3 = xj9Var113;
                        }
                        s1bVar3 = vj9.c;
                        cz2Var4 = cz2Var2;
                        i12 = i11 & (-33030145);
                        xj9Var4 = xj9Var3;
                    }
                    boolean z11 = z2;
                    uu5Var.s();
                    ut5 ut5Var12 = ut5Var4;
                    xj9 xj9Var114 = xj9Var4;
                    et5 et5Var9 = et5Var2;
                    sr9 sr9Var11 = sr9Var4;
                    ik9.b(ut5Var3, et5Var9, sr9Var11, ut5Var12, cz2Var4, z11, xj9Var114, s1bVar3, uu5Var, i12 & 268435454);
                    s1bVar2 = s1bVar3;
                    xj9Var2 = xj9Var114;
                    z4 = z11;
                    cz2Var3 = cz2Var4;
                    ut5Var5 = ut5Var12;
                    sr9Var3 = sr9Var11;
                } else {
                    uu5Var.b0();
                    xj9Var2 = xj9Var;
                    s1bVar2 = s1bVar;
                    sr9Var3 = sr9Var2;
                    ut5Var5 = ut5Var4;
                    cz2Var3 = cz2Var2;
                    z4 = z2;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new uv(ut5Var, et5Var, sr9Var3, ut5Var5, cz2Var3, z4, xj9Var2, s1bVar2, i2, i3);
                }
            }
            i4 |= 196608;
            z2 = z;
            if ((1572864 & i2) == 0) {
                i4 |= 524288;
            }
            if ((12582912 & i2) == 0) {
                i4 |= 4194304;
            }
            i11 = i4 | 100663296;
            if ((38347923 & i11) != 38347922) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (uu5Var.Y(i11 & 1, z3)) {
                uu5Var.d0();
                if ((i2 & 1) != 0) {
                    if (i13 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if (i5 != 0) {
                        ut5Var4 = null;
                    }
                    if (i7 != 0) {
                        cz2Var2 = null;
                    }
                    if (i9 != 0) {
                        z2 = true;
                    }
                    rnb rnbVar14 = vj9.a;
                    cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
                    xj9Var3 = cn2Var.k0;
                    if (xj9Var3 == null) {
                        xj9 xj9Var115 = new xj9(dn2.d(cn2Var, 17), dn2.d(cn2Var, 18), dn2.d(cn2Var, 18), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)));
                        cn2Var.k0 = xj9Var115;
                        xj9Var3 = xj9Var115;
                    }
                    s1bVar3 = vj9.c;
                    cz2Var4 = cz2Var2;
                    i12 = i11 & (-33030145);
                    xj9Var4 = xj9Var3;
                } else {
                    if (i13 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if (i5 != 0) {
                        ut5Var4 = null;
                    }
                    if (i7 != 0) {
                        cz2Var2 = null;
                    }
                    if (i9 != 0) {
                        z2 = true;
                    }
                    rnb rnbVar15 = vj9.a;
                    cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
                    xj9Var3 = cn2Var.k0;
                    if (xj9Var3 == null) {
                        xj9 xj9Var116 = new xj9(dn2.d(cn2Var, 17), dn2.d(cn2Var, 18), dn2.d(cn2Var, 18), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)));
                        cn2Var.k0 = xj9Var116;
                        xj9Var3 = xj9Var116;
                    }
                    s1bVar3 = vj9.c;
                    cz2Var4 = cz2Var2;
                    i12 = i11 & (-33030145);
                    xj9Var4 = xj9Var3;
                }
                boolean z12 = z2;
                uu5Var.s();
                ut5 ut5Var13 = ut5Var4;
                xj9 xj9Var117 = xj9Var4;
                et5 et5Var10 = et5Var2;
                sr9 sr9Var12 = sr9Var4;
                ik9.b(ut5Var3, et5Var10, sr9Var12, ut5Var13, cz2Var4, z12, xj9Var117, s1bVar3, uu5Var, i12 & 268435454);
                s1bVar2 = s1bVar3;
                xj9Var2 = xj9Var117;
                z4 = z12;
                cz2Var3 = cz2Var4;
                ut5Var5 = ut5Var13;
                sr9Var3 = sr9Var12;
            } else {
                uu5Var.b0();
                xj9Var2 = xj9Var;
                s1bVar2 = s1bVar;
                sr9Var3 = sr9Var2;
                ut5Var5 = ut5Var4;
                cz2Var3 = cz2Var2;
                z4 = z2;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new uv(ut5Var, et5Var, sr9Var3, ut5Var5, cz2Var3, z4, xj9Var2, s1bVar2, i2, i3);
            }
        }
        i4 |= 384;
        sr9Var2 = sr9Var;
        i5 = i3 & 8;
        if (i5 != 0) {
            if ((i2 & 3072) == 0) {
                ut5Var4 = ut5Var2;
                if (uu5Var.i(ut5Var4)) {
                    i6 = 2048;
                } else {
                    i6 = 1024;
                }
                i4 |= i6;
            }
            i7 = i3 & 16;
            if (i7 != 0) {
                if ((i2 & 24576) == 0) {
                    cz2Var2 = cz2Var;
                    if (uu5Var.i(cz2Var2)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i4 |= i8;
                }
                i9 = i3 & 32;
                if (i9 != 0) {
                    if ((196608 & i2) == 0) {
                        z2 = z;
                        if (uu5Var.h(z2)) {
                            i10 = 131072;
                        } else {
                            i10 = 65536;
                        }
                        i4 |= i10;
                    }
                    if ((1572864 & i2) == 0) {
                        i4 |= 524288;
                    }
                    if ((12582912 & i2) == 0) {
                        i4 |= 4194304;
                    }
                    i11 = i4 | 100663296;
                    if ((38347923 & i11) != 38347922) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (uu5Var.Y(i11 & 1, z3)) {
                        uu5Var.d0();
                        if ((i2 & 1) != 0) {
                            if (i13 != 0) {
                                sr9Var4 = pr9.q;
                            } else {
                                sr9Var4 = sr9Var2;
                            }
                            if (i5 != 0) {
                                ut5Var4 = null;
                            }
                            if (i7 != 0) {
                                cz2Var2 = null;
                            }
                            if (i9 != 0) {
                                z2 = true;
                            }
                            rnb rnbVar16 = vj9.a;
                            cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
                            xj9Var3 = cn2Var.k0;
                            if (xj9Var3 == null) {
                                xj9 xj9Var118 = new xj9(dn2.d(cn2Var, 17), dn2.d(cn2Var, 18), dn2.d(cn2Var, 18), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)));
                                cn2Var.k0 = xj9Var118;
                                xj9Var3 = xj9Var118;
                            }
                            s1bVar3 = vj9.c;
                            cz2Var4 = cz2Var2;
                            i12 = i11 & (-33030145);
                            xj9Var4 = xj9Var3;
                        } else {
                            if (i13 != 0) {
                                sr9Var4 = pr9.q;
                            } else {
                                sr9Var4 = sr9Var2;
                            }
                            if (i5 != 0) {
                                ut5Var4 = null;
                            }
                            if (i7 != 0) {
                                cz2Var2 = null;
                            }
                            if (i9 != 0) {
                                z2 = true;
                            }
                            rnb rnbVar17 = vj9.a;
                            cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
                            xj9Var3 = cn2Var.k0;
                            if (xj9Var3 == null) {
                                xj9 xj9Var119 = new xj9(dn2.d(cn2Var, 17), dn2.d(cn2Var, 18), dn2.d(cn2Var, 18), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)));
                                cn2Var.k0 = xj9Var119;
                                xj9Var3 = xj9Var119;
                            }
                            s1bVar3 = vj9.c;
                            cz2Var4 = cz2Var2;
                            i12 = i11 & (-33030145);
                            xj9Var4 = xj9Var3;
                        }
                        boolean z13 = z2;
                        uu5Var.s();
                        ut5 ut5Var14 = ut5Var4;
                        xj9 xj9Var1110 = xj9Var4;
                        et5 et5Var11 = et5Var2;
                        sr9 sr9Var13 = sr9Var4;
                        ik9.b(ut5Var3, et5Var11, sr9Var13, ut5Var14, cz2Var4, z13, xj9Var1110, s1bVar3, uu5Var, i12 & 268435454);
                        s1bVar2 = s1bVar3;
                        xj9Var2 = xj9Var1110;
                        z4 = z13;
                        cz2Var3 = cz2Var4;
                        ut5Var5 = ut5Var14;
                        sr9Var3 = sr9Var13;
                    } else {
                        uu5Var.b0();
                        xj9Var2 = xj9Var;
                        s1bVar2 = s1bVar;
                        sr9Var3 = sr9Var2;
                        ut5Var5 = ut5Var4;
                        cz2Var3 = cz2Var2;
                        z4 = z2;
                    }
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new uv(ut5Var, et5Var, sr9Var3, ut5Var5, cz2Var3, z4, xj9Var2, s1bVar2, i2, i3);
                    }
                }
                i4 |= 196608;
                z2 = z;
                if ((1572864 & i2) == 0) {
                    i4 |= 524288;
                }
                if ((12582912 & i2) == 0) {
                    i4 |= 4194304;
                }
                i11 = i4 | 100663296;
                if ((38347923 & i11) != 38347922) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (uu5Var.Y(i11 & 1, z3)) {
                    uu5Var.d0();
                    if ((i2 & 1) != 0) {
                        if (i13 != 0) {
                            sr9Var4 = pr9.q;
                        } else {
                            sr9Var4 = sr9Var2;
                        }
                        if (i5 != 0) {
                            ut5Var4 = null;
                        }
                        if (i7 != 0) {
                            cz2Var2 = null;
                        }
                        if (i9 != 0) {
                            z2 = true;
                        }
                        rnb rnbVar18 = vj9.a;
                        cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
                        xj9Var3 = cn2Var.k0;
                        if (xj9Var3 == null) {
                            xj9 xj9Var1111 = new xj9(dn2.d(cn2Var, 17), dn2.d(cn2Var, 18), dn2.d(cn2Var, 18), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)));
                            cn2Var.k0 = xj9Var1111;
                            xj9Var3 = xj9Var1111;
                        }
                        s1bVar3 = vj9.c;
                        cz2Var4 = cz2Var2;
                        i12 = i11 & (-33030145);
                        xj9Var4 = xj9Var3;
                    } else {
                        if (i13 != 0) {
                            sr9Var4 = pr9.q;
                        } else {
                            sr9Var4 = sr9Var2;
                        }
                        if (i5 != 0) {
                            ut5Var4 = null;
                        }
                        if (i7 != 0) {
                            cz2Var2 = null;
                        }
                        if (i9 != 0) {
                            z2 = true;
                        }
                        rnb rnbVar19 = vj9.a;
                        cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
                        xj9Var3 = cn2Var.k0;
                        if (xj9Var3 == null) {
                            xj9 xj9Var1112 = new xj9(dn2.d(cn2Var, 17), dn2.d(cn2Var, 18), dn2.d(cn2Var, 18), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)));
                            cn2Var.k0 = xj9Var1112;
                            xj9Var3 = xj9Var1112;
                        }
                        s1bVar3 = vj9.c;
                        cz2Var4 = cz2Var2;
                        i12 = i11 & (-33030145);
                        xj9Var4 = xj9Var3;
                    }
                    boolean z14 = z2;
                    uu5Var.s();
                    ut5 ut5Var15 = ut5Var4;
                    xj9 xj9Var1113 = xj9Var4;
                    et5 et5Var12 = et5Var2;
                    sr9 sr9Var14 = sr9Var4;
                    ik9.b(ut5Var3, et5Var12, sr9Var14, ut5Var15, cz2Var4, z14, xj9Var1113, s1bVar3, uu5Var, i12 & 268435454);
                    s1bVar2 = s1bVar3;
                    xj9Var2 = xj9Var1113;
                    z4 = z14;
                    cz2Var3 = cz2Var4;
                    ut5Var5 = ut5Var15;
                    sr9Var3 = sr9Var14;
                } else {
                    uu5Var.b0();
                    xj9Var2 = xj9Var;
                    s1bVar2 = s1bVar;
                    sr9Var3 = sr9Var2;
                    ut5Var5 = ut5Var4;
                    cz2Var3 = cz2Var2;
                    z4 = z2;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new uv(ut5Var, et5Var, sr9Var3, ut5Var5, cz2Var3, z4, xj9Var2, s1bVar2, i2, i3);
                }
            }
            i4 |= 24576;
            cz2Var2 = cz2Var;
            i9 = i3 & 32;
            if (i9 != 0) {
                if ((196608 & i2) == 0) {
                    z2 = z;
                    if (uu5Var.h(z2)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i4 |= i10;
                }
                if ((1572864 & i2) == 0) {
                    i4 |= 524288;
                }
                if ((12582912 & i2) == 0) {
                    i4 |= 4194304;
                }
                i11 = i4 | 100663296;
                if ((38347923 & i11) != 38347922) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (uu5Var.Y(i11 & 1, z3)) {
                    uu5Var.d0();
                    if ((i2 & 1) != 0) {
                        if (i13 != 0) {
                            sr9Var4 = pr9.q;
                        } else {
                            sr9Var4 = sr9Var2;
                        }
                        if (i5 != 0) {
                            ut5Var4 = null;
                        }
                        if (i7 != 0) {
                            cz2Var2 = null;
                        }
                        if (i9 != 0) {
                            z2 = true;
                        }
                        rnb rnbVar110 = vj9.a;
                        cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
                        xj9Var3 = cn2Var.k0;
                        if (xj9Var3 == null) {
                            xj9 xj9Var1114 = new xj9(dn2.d(cn2Var, 17), dn2.d(cn2Var, 18), dn2.d(cn2Var, 18), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)));
                            cn2Var.k0 = xj9Var1114;
                            xj9Var3 = xj9Var1114;
                        }
                        s1bVar3 = vj9.c;
                        cz2Var4 = cz2Var2;
                        i12 = i11 & (-33030145);
                        xj9Var4 = xj9Var3;
                    } else {
                        if (i13 != 0) {
                            sr9Var4 = pr9.q;
                        } else {
                            sr9Var4 = sr9Var2;
                        }
                        if (i5 != 0) {
                            ut5Var4 = null;
                        }
                        if (i7 != 0) {
                            cz2Var2 = null;
                        }
                        if (i9 != 0) {
                            z2 = true;
                        }
                        rnb rnbVar111 = vj9.a;
                        cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
                        xj9Var3 = cn2Var.k0;
                        if (xj9Var3 == null) {
                            xj9 xj9Var1115 = new xj9(dn2.d(cn2Var, 17), dn2.d(cn2Var, 18), dn2.d(cn2Var, 18), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)));
                            cn2Var.k0 = xj9Var1115;
                            xj9Var3 = xj9Var1115;
                        }
                        s1bVar3 = vj9.c;
                        cz2Var4 = cz2Var2;
                        i12 = i11 & (-33030145);
                        xj9Var4 = xj9Var3;
                    }
                    boolean z15 = z2;
                    uu5Var.s();
                    ut5 ut5Var16 = ut5Var4;
                    xj9 xj9Var1116 = xj9Var4;
                    et5 et5Var13 = et5Var2;
                    sr9 sr9Var15 = sr9Var4;
                    ik9.b(ut5Var3, et5Var13, sr9Var15, ut5Var16, cz2Var4, z15, xj9Var1116, s1bVar3, uu5Var, i12 & 268435454);
                    s1bVar2 = s1bVar3;
                    xj9Var2 = xj9Var1116;
                    z4 = z15;
                    cz2Var3 = cz2Var4;
                    ut5Var5 = ut5Var16;
                    sr9Var3 = sr9Var15;
                } else {
                    uu5Var.b0();
                    xj9Var2 = xj9Var;
                    s1bVar2 = s1bVar;
                    sr9Var3 = sr9Var2;
                    ut5Var5 = ut5Var4;
                    cz2Var3 = cz2Var2;
                    z4 = z2;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new uv(ut5Var, et5Var, sr9Var3, ut5Var5, cz2Var3, z4, xj9Var2, s1bVar2, i2, i3);
                }
            }
            i4 |= 196608;
            z2 = z;
            if ((1572864 & i2) == 0) {
                i4 |= 524288;
            }
            if ((12582912 & i2) == 0) {
                i4 |= 4194304;
            }
            i11 = i4 | 100663296;
            if ((38347923 & i11) != 38347922) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (uu5Var.Y(i11 & 1, z3)) {
                uu5Var.d0();
                if ((i2 & 1) != 0) {
                    if (i13 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if (i5 != 0) {
                        ut5Var4 = null;
                    }
                    if (i7 != 0) {
                        cz2Var2 = null;
                    }
                    if (i9 != 0) {
                        z2 = true;
                    }
                    rnb rnbVar112 = vj9.a;
                    cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
                    xj9Var3 = cn2Var.k0;
                    if (xj9Var3 == null) {
                        xj9 xj9Var1117 = new xj9(dn2.d(cn2Var, 17), dn2.d(cn2Var, 18), dn2.d(cn2Var, 18), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)));
                        cn2Var.k0 = xj9Var1117;
                        xj9Var3 = xj9Var1117;
                    }
                    s1bVar3 = vj9.c;
                    cz2Var4 = cz2Var2;
                    i12 = i11 & (-33030145);
                    xj9Var4 = xj9Var3;
                } else {
                    if (i13 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if (i5 != 0) {
                        ut5Var4 = null;
                    }
                    if (i7 != 0) {
                        cz2Var2 = null;
                    }
                    if (i9 != 0) {
                        z2 = true;
                    }
                    rnb rnbVar113 = vj9.a;
                    cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
                    xj9Var3 = cn2Var.k0;
                    if (xj9Var3 == null) {
                        xj9 xj9Var1118 = new xj9(dn2.d(cn2Var, 17), dn2.d(cn2Var, 18), dn2.d(cn2Var, 18), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)));
                        cn2Var.k0 = xj9Var1118;
                        xj9Var3 = xj9Var1118;
                    }
                    s1bVar3 = vj9.c;
                    cz2Var4 = cz2Var2;
                    i12 = i11 & (-33030145);
                    xj9Var4 = xj9Var3;
                }
                boolean z16 = z2;
                uu5Var.s();
                ut5 ut5Var17 = ut5Var4;
                xj9 xj9Var1119 = xj9Var4;
                et5 et5Var14 = et5Var2;
                sr9 sr9Var16 = sr9Var4;
                ik9.b(ut5Var3, et5Var14, sr9Var16, ut5Var17, cz2Var4, z16, xj9Var1119, s1bVar3, uu5Var, i12 & 268435454);
                s1bVar2 = s1bVar3;
                xj9Var2 = xj9Var1119;
                z4 = z16;
                cz2Var3 = cz2Var4;
                ut5Var5 = ut5Var17;
                sr9Var3 = sr9Var16;
            } else {
                uu5Var.b0();
                xj9Var2 = xj9Var;
                s1bVar2 = s1bVar;
                sr9Var3 = sr9Var2;
                ut5Var5 = ut5Var4;
                cz2Var3 = cz2Var2;
                z4 = z2;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new uv(ut5Var, et5Var, sr9Var3, ut5Var5, cz2Var3, z4, xj9Var2, s1bVar2, i2, i3);
            }
        }
        i4 |= 3072;
        ut5Var4 = ut5Var2;
        i7 = i3 & 16;
        if (i7 != 0) {
            if ((i2 & 24576) == 0) {
                cz2Var2 = cz2Var;
                if (uu5Var.i(cz2Var2)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i4 |= i8;
            }
            i9 = i3 & 32;
            if (i9 != 0) {
                if ((196608 & i2) == 0) {
                    z2 = z;
                    if (uu5Var.h(z2)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i4 |= i10;
                }
                if ((1572864 & i2) == 0) {
                    i4 |= 524288;
                }
                if ((12582912 & i2) == 0) {
                    i4 |= 4194304;
                }
                i11 = i4 | 100663296;
                if ((38347923 & i11) != 38347922) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (uu5Var.Y(i11 & 1, z3)) {
                    uu5Var.d0();
                    if ((i2 & 1) != 0) {
                        if (i13 != 0) {
                            sr9Var4 = pr9.q;
                        } else {
                            sr9Var4 = sr9Var2;
                        }
                        if (i5 != 0) {
                            ut5Var4 = null;
                        }
                        if (i7 != 0) {
                            cz2Var2 = null;
                        }
                        if (i9 != 0) {
                            z2 = true;
                        }
                        rnb rnbVar114 = vj9.a;
                        cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
                        xj9Var3 = cn2Var.k0;
                        if (xj9Var3 == null) {
                            xj9 xj9Var11110 = new xj9(dn2.d(cn2Var, 17), dn2.d(cn2Var, 18), dn2.d(cn2Var, 18), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)));
                            cn2Var.k0 = xj9Var11110;
                            xj9Var3 = xj9Var11110;
                        }
                        s1bVar3 = vj9.c;
                        cz2Var4 = cz2Var2;
                        i12 = i11 & (-33030145);
                        xj9Var4 = xj9Var3;
                    } else {
                        if (i13 != 0) {
                            sr9Var4 = pr9.q;
                        } else {
                            sr9Var4 = sr9Var2;
                        }
                        if (i5 != 0) {
                            ut5Var4 = null;
                        }
                        if (i7 != 0) {
                            cz2Var2 = null;
                        }
                        if (i9 != 0) {
                            z2 = true;
                        }
                        rnb rnbVar115 = vj9.a;
                        cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
                        xj9Var3 = cn2Var.k0;
                        if (xj9Var3 == null) {
                            xj9 xj9Var11111 = new xj9(dn2.d(cn2Var, 17), dn2.d(cn2Var, 18), dn2.d(cn2Var, 18), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)));
                            cn2Var.k0 = xj9Var11111;
                            xj9Var3 = xj9Var11111;
                        }
                        s1bVar3 = vj9.c;
                        cz2Var4 = cz2Var2;
                        i12 = i11 & (-33030145);
                        xj9Var4 = xj9Var3;
                    }
                    boolean z17 = z2;
                    uu5Var.s();
                    ut5 ut5Var18 = ut5Var4;
                    xj9 xj9Var11112 = xj9Var4;
                    et5 et5Var15 = et5Var2;
                    sr9 sr9Var17 = sr9Var4;
                    ik9.b(ut5Var3, et5Var15, sr9Var17, ut5Var18, cz2Var4, z17, xj9Var11112, s1bVar3, uu5Var, i12 & 268435454);
                    s1bVar2 = s1bVar3;
                    xj9Var2 = xj9Var11112;
                    z4 = z17;
                    cz2Var3 = cz2Var4;
                    ut5Var5 = ut5Var18;
                    sr9Var3 = sr9Var17;
                } else {
                    uu5Var.b0();
                    xj9Var2 = xj9Var;
                    s1bVar2 = s1bVar;
                    sr9Var3 = sr9Var2;
                    ut5Var5 = ut5Var4;
                    cz2Var3 = cz2Var2;
                    z4 = z2;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new uv(ut5Var, et5Var, sr9Var3, ut5Var5, cz2Var3, z4, xj9Var2, s1bVar2, i2, i3);
                }
            }
            i4 |= 196608;
            z2 = z;
            if ((1572864 & i2) == 0) {
                i4 |= 524288;
            }
            if ((12582912 & i2) == 0) {
                i4 |= 4194304;
            }
            i11 = i4 | 100663296;
            if ((38347923 & i11) != 38347922) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (uu5Var.Y(i11 & 1, z3)) {
                uu5Var.d0();
                if ((i2 & 1) != 0) {
                    if (i13 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if (i5 != 0) {
                        ut5Var4 = null;
                    }
                    if (i7 != 0) {
                        cz2Var2 = null;
                    }
                    if (i9 != 0) {
                        z2 = true;
                    }
                    rnb rnbVar116 = vj9.a;
                    cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
                    xj9Var3 = cn2Var.k0;
                    if (xj9Var3 == null) {
                        xj9 xj9Var11113 = new xj9(dn2.d(cn2Var, 17), dn2.d(cn2Var, 18), dn2.d(cn2Var, 18), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)));
                        cn2Var.k0 = xj9Var11113;
                        xj9Var3 = xj9Var11113;
                    }
                    s1bVar3 = vj9.c;
                    cz2Var4 = cz2Var2;
                    i12 = i11 & (-33030145);
                    xj9Var4 = xj9Var3;
                } else {
                    if (i13 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if (i5 != 0) {
                        ut5Var4 = null;
                    }
                    if (i7 != 0) {
                        cz2Var2 = null;
                    }
                    if (i9 != 0) {
                        z2 = true;
                    }
                    rnb rnbVar117 = vj9.a;
                    cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
                    xj9Var3 = cn2Var.k0;
                    if (xj9Var3 == null) {
                        xj9 xj9Var11114 = new xj9(dn2.d(cn2Var, 17), dn2.d(cn2Var, 18), dn2.d(cn2Var, 18), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)));
                        cn2Var.k0 = xj9Var11114;
                        xj9Var3 = xj9Var11114;
                    }
                    s1bVar3 = vj9.c;
                    cz2Var4 = cz2Var2;
                    i12 = i11 & (-33030145);
                    xj9Var4 = xj9Var3;
                }
                boolean z18 = z2;
                uu5Var.s();
                ut5 ut5Var19 = ut5Var4;
                xj9 xj9Var11115 = xj9Var4;
                et5 et5Var16 = et5Var2;
                sr9 sr9Var18 = sr9Var4;
                ik9.b(ut5Var3, et5Var16, sr9Var18, ut5Var19, cz2Var4, z18, xj9Var11115, s1bVar3, uu5Var, i12 & 268435454);
                s1bVar2 = s1bVar3;
                xj9Var2 = xj9Var11115;
                z4 = z18;
                cz2Var3 = cz2Var4;
                ut5Var5 = ut5Var19;
                sr9Var3 = sr9Var18;
            } else {
                uu5Var.b0();
                xj9Var2 = xj9Var;
                s1bVar2 = s1bVar;
                sr9Var3 = sr9Var2;
                ut5Var5 = ut5Var4;
                cz2Var3 = cz2Var2;
                z4 = z2;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new uv(ut5Var, et5Var, sr9Var3, ut5Var5, cz2Var3, z4, xj9Var2, s1bVar2, i2, i3);
            }
        }
        i4 |= 24576;
        cz2Var2 = cz2Var;
        i9 = i3 & 32;
        if (i9 != 0) {
            if ((196608 & i2) == 0) {
                z2 = z;
                if (uu5Var.h(z2)) {
                    i10 = 131072;
                } else {
                    i10 = 65536;
                }
                i4 |= i10;
            }
            if ((1572864 & i2) == 0) {
                i4 |= 524288;
            }
            if ((12582912 & i2) == 0) {
                i4 |= 4194304;
            }
            i11 = i4 | 100663296;
            if ((38347923 & i11) != 38347922) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (uu5Var.Y(i11 & 1, z3)) {
                uu5Var.d0();
                if ((i2 & 1) != 0) {
                    if (i13 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if (i5 != 0) {
                        ut5Var4 = null;
                    }
                    if (i7 != 0) {
                        cz2Var2 = null;
                    }
                    if (i9 != 0) {
                        z2 = true;
                    }
                    rnb rnbVar118 = vj9.a;
                    cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
                    xj9Var3 = cn2Var.k0;
                    if (xj9Var3 == null) {
                        xj9 xj9Var11116 = new xj9(dn2.d(cn2Var, 17), dn2.d(cn2Var, 18), dn2.d(cn2Var, 18), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)));
                        cn2Var.k0 = xj9Var11116;
                        xj9Var3 = xj9Var11116;
                    }
                    s1bVar3 = vj9.c;
                    cz2Var4 = cz2Var2;
                    i12 = i11 & (-33030145);
                    xj9Var4 = xj9Var3;
                } else {
                    if (i13 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if (i5 != 0) {
                        ut5Var4 = null;
                    }
                    if (i7 != 0) {
                        cz2Var2 = null;
                    }
                    if (i9 != 0) {
                        z2 = true;
                    }
                    rnb rnbVar119 = vj9.a;
                    cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
                    xj9Var3 = cn2Var.k0;
                    if (xj9Var3 == null) {
                        xj9 xj9Var11117 = new xj9(dn2.d(cn2Var, 17), dn2.d(cn2Var, 18), dn2.d(cn2Var, 18), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)));
                        cn2Var.k0 = xj9Var11117;
                        xj9Var3 = xj9Var11117;
                    }
                    s1bVar3 = vj9.c;
                    cz2Var4 = cz2Var2;
                    i12 = i11 & (-33030145);
                    xj9Var4 = xj9Var3;
                }
                boolean z19 = z2;
                uu5Var.s();
                ut5 ut5Var110 = ut5Var4;
                xj9 xj9Var11118 = xj9Var4;
                et5 et5Var17 = et5Var2;
                sr9 sr9Var19 = sr9Var4;
                ik9.b(ut5Var3, et5Var17, sr9Var19, ut5Var110, cz2Var4, z19, xj9Var11118, s1bVar3, uu5Var, i12 & 268435454);
                s1bVar2 = s1bVar3;
                xj9Var2 = xj9Var11118;
                z4 = z19;
                cz2Var3 = cz2Var4;
                ut5Var5 = ut5Var110;
                sr9Var3 = sr9Var19;
            } else {
                uu5Var.b0();
                xj9Var2 = xj9Var;
                s1bVar2 = s1bVar;
                sr9Var3 = sr9Var2;
                ut5Var5 = ut5Var4;
                cz2Var3 = cz2Var2;
                z4 = z2;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new uv(ut5Var, et5Var, sr9Var3, ut5Var5, cz2Var3, z4, xj9Var2, s1bVar2, i2, i3);
            }
        }
        i4 |= 196608;
        z2 = z;
        if ((1572864 & i2) == 0) {
            i4 |= 524288;
        }
        if ((12582912 & i2) == 0) {
            i4 |= 4194304;
        }
        i11 = i4 | 100663296;
        if ((38347923 & i11) != 38347922) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (uu5Var.Y(i11 & 1, z3)) {
            uu5Var.d0();
            if ((i2 & 1) != 0) {
                if (i13 != 0) {
                    sr9Var4 = pr9.q;
                } else {
                    sr9Var4 = sr9Var2;
                }
                if (i5 != 0) {
                    ut5Var4 = null;
                }
                if (i7 != 0) {
                    cz2Var2 = null;
                }
                if (i9 != 0) {
                    z2 = true;
                }
                rnb rnbVar1110 = vj9.a;
                cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
                xj9Var3 = cn2Var.k0;
                if (xj9Var3 == null) {
                    xj9 xj9Var11119 = new xj9(dn2.d(cn2Var, 17), dn2.d(cn2Var, 18), dn2.d(cn2Var, 18), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)));
                    cn2Var.k0 = xj9Var11119;
                    xj9Var3 = xj9Var11119;
                }
                s1bVar3 = vj9.c;
                cz2Var4 = cz2Var2;
                i12 = i11 & (-33030145);
                xj9Var4 = xj9Var3;
            } else {
                if (i13 != 0) {
                    sr9Var4 = pr9.q;
                } else {
                    sr9Var4 = sr9Var2;
                }
                if (i5 != 0) {
                    ut5Var4 = null;
                }
                if (i7 != 0) {
                    cz2Var2 = null;
                }
                if (i9 != 0) {
                    z2 = true;
                }
                rnb rnbVar1111 = vj9.a;
                cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
                xj9Var3 = cn2Var.k0;
                if (xj9Var3 == null) {
                    xj9 xj9Var111110 = new xj9(dn2.d(cn2Var, 17), dn2.d(cn2Var, 18), dn2.d(cn2Var, 18), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)));
                    cn2Var.k0 = xj9Var111110;
                    xj9Var3 = xj9Var111110;
                }
                s1bVar3 = vj9.c;
                cz2Var4 = cz2Var2;
                i12 = i11 & (-33030145);
                xj9Var4 = xj9Var3;
            }
            boolean z110 = z2;
            uu5Var.s();
            ut5 ut5Var111 = ut5Var4;
            xj9 xj9Var111111 = xj9Var4;
            et5 et5Var18 = et5Var2;
            sr9 sr9Var110 = sr9Var4;
            ik9.b(ut5Var3, et5Var18, sr9Var110, ut5Var111, cz2Var4, z110, xj9Var111111, s1bVar3, uu5Var, i12 & 268435454);
            s1bVar2 = s1bVar3;
            xj9Var2 = xj9Var111111;
            z4 = z110;
            cz2Var3 = cz2Var4;
            ut5Var5 = ut5Var111;
            sr9Var3 = sr9Var110;
        } else {
            uu5Var.b0();
            xj9Var2 = xj9Var;
            s1bVar2 = s1bVar;
            sr9Var3 = sr9Var2;
            ut5Var5 = ut5Var4;
            cz2Var3 = cz2Var2;
            z4 = z2;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new uv(ut5Var, et5Var, sr9Var3, ut5Var5, cz2Var3, z4, xj9Var2, s1bVar2, i2, i3);
        }
    }

    public static int o0(Object obj, qod qodVar, byte[] bArr, int i2, int i3, ie0 ie0Var) {
        int iV = i2 + 1;
        int i4 = bArr[i2];
        if (i4 < 0) {
            iV = V(i4, iV, ie0Var, bArr);
            i4 = ie0Var.a;
        }
        int i5 = iV;
        if (i4 < 0 || i4 > i3 - i5) {
            throw n87.f();
        }
        int i6 = ie0Var.d + 1;
        ie0Var.d = i6;
        if (i6 >= 100) {
            throw new n87("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i7 = i5 + i4;
        qodVar.i(obj, bArr, i5, i7, ie0Var);
        ie0Var.d--;
        ie0Var.c = obj;
        return i7;
    }

    public static final void p(boolean z, boolean z2, boolean z3, et5 et5Var, sr9 sr9Var, String str, cz2 cz2Var, uu5 uu5Var, int i2) {
        cz2 cz2Var2;
        String str2;
        int i3;
        String strD0;
        sr9 sr9Var2;
        boolean z4;
        String str3;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-102389136);
        int i4 = i2 | (uu5Var2.h(z) ? 4 : 2) | (uu5Var2.h(z2) ? 32 : 16) | (uu5Var2.h(z3) ? 256 : 128) | (uu5Var2.i(et5Var) ? 2048 : 1024) | 90112;
        if (uu5Var2.Y(i4 & 1, (599187 & i4) != 599186)) {
            uu5Var2.d0();
            int i5 = i2 & 1;
            pr9 pr9Var = pr9.q;
            if (i5 == 0 || uu5Var2.D()) {
                i3 = i4 & (-458753);
                strD0 = ual.d0(R.string.share_card_screen_artwork_empty, uu5Var2);
                sr9Var2 = pr9Var;
            } else {
                uu5Var2.b0();
                strD0 = str;
                i3 = i4 & (-458753);
                sr9Var2 = sr9Var;
            }
            uu5Var2.s();
            sr9 sr9VarJ = ttf.j(ttf.f(sr9Var2, 1.0f), 320.0f, 0.0f, 2);
            wa9 wa9VarC = tn1.c(xe8.y, false);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarJ);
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
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF0);
            if (z) {
                uu5Var2.i0(1559761169);
                r4c.a(null, 0L, 0.0f, 0L, 0, 0.0f, uu5Var, 0, 63);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
                cz2Var2 = cz2Var;
                sr9Var = sr9Var2;
                str3 = strD0;
                z4 = true;
            } else if (z2) {
                uu5Var2.i0(1559763158);
                bo2 bo2VarA = zn2.a(jn4.c, xe8.H, uu5Var2, 48);
                int iHashCode2 = Long.hashCode(uu5Var2.U);
                scb scbVarM2 = uu5Var2.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var2, pr9Var);
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(za7Var);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(e00Var, uu5Var2, bo2VarA);
                tl8.P(e00Var2, uu5Var2, scbVarM2);
                tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
                tl8.P(e00Var4, uu5Var2, sr9VarF1);
                String strD1 = ual.d0(R.string.share_card_screen_artwork_failed, uu5Var2);
                zk4 zk4Var = sl8.a;
                sr9Var = sr9Var2;
                r4h.b(strD1, null, ((pl8) uu5Var2.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.k, uu5Var, 0, 0, 131066);
                uu5Var2 = uu5Var;
                rpe.y(et5Var, null, false, null, null, null, pyk.i, uu5Var2, ((i3 >> 9) & 14) | 805306368, 510);
                uu5Var2.r(true);
                uu5Var2.r(false);
                cz2Var2 = cz2Var;
                z4 = true;
                str3 = strD0;
            } else {
                sr9Var = sr9Var2;
                if (z3) {
                    uu5Var2.i0(1108444638);
                    zk4 zk4Var2 = sl8.a;
                    z4 = true;
                    str3 = strD0;
                    r4h.b(str3, null, ((pl8) uu5Var2.k(zk4Var2)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var2)).b.k, uu5Var, 0, 0, 131066);
                    uu5Var2 = uu5Var;
                    uu5Var2.r(false);
                    cz2Var2 = cz2Var;
                } else {
                    z4 = true;
                    str3 = strD0;
                    cz2Var2 = cz2Var;
                    bvc.r(uu5Var2, 1559783007, 6, cz2Var2, uu5Var2);
                    uu5Var2.r(false);
                }
            }
            uu5Var2.r(z4);
            str2 = str3;
        } else {
            cz2Var2 = cz2Var;
            uu5Var2.b0();
            str2 = str;
        }
        sr9 sr9Var3 = sr9Var;
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new sg0(z, z2, z3, et5Var, sr9Var3, str2, cz2Var2, i2);
        }
    }

    public static final fy p0(et5 et5Var, uu5 uu5Var, int i2) {
        View view = (View) uu5Var.k(st.f);
        boolean zG = uu5Var.g(view);
        Object objT = uu5Var.T();
        Object obj = a13.a;
        if (zG || objT == obj) {
            objT = new fy(view, null, et5Var);
            uu5Var.t0(objT);
        }
        fy fyVar = (fy) objT;
        boolean zI = uu5Var.i(fyVar);
        Object objT2 = uu5Var.T();
        if (zI || objT2 == obj) {
            objT2 = new wx(fyVar, (byte) 3);
            uu5Var.t0(objT2);
        }
        jn4.c(fyVar, (gt5) objT2, uu5Var);
        return fyVar;
    }

    public static final void q(final List list, final String str, final float f2, final float f3, final String str2, final gt5 gt5Var, uu5 uu5Var, final int i2) {
        int i3;
        String str3;
        float f4;
        float f5;
        String str4;
        gt5 gt5Var2;
        uu5Var.k0(-530236585);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? uu5Var.g(list) : uu5Var.i(list) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            str3 = str;
            i3 |= uu5Var.g(str3) ? 32 : 16;
        } else {
            str3 = str;
        }
        if ((i2 & 384) == 0) {
            f4 = f2;
            i3 |= uu5Var.d(f4) ? 256 : 128;
        } else {
            f4 = f2;
        }
        if ((i2 & 3072) == 0) {
            f5 = f3;
            i3 |= uu5Var.d(f5) ? 2048 : 1024;
        } else {
            f5 = f3;
        }
        if ((i2 & 24576) == 0) {
            str4 = str2;
            i3 |= uu5Var.g(str4) ? 16384 : 8192;
        } else {
            str4 = str2;
        }
        if ((196608 & i2) == 0) {
            gt5Var2 = gt5Var;
            i3 |= uu5Var.i(gt5Var2) ? 131072 : 65536;
        } else {
            gt5Var2 = gt5Var;
        }
        if (!uu5Var.Y(i3 & 1, (i3 & 74899) != 74898)) {
            uu5Var.b0();
        } else {
            if (list.isEmpty()) {
                f0d f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    final byte b2 = 0;
                    final String str5 = str3;
                    final float f6 = f4;
                    final float f7 = f5;
                    final String str6 = str4;
                    final gt5 gt5Var3 = gt5Var2;
                    f0dVarW.d = new ut5() { // from class: m21
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            byte b3 = b2;
                            woi woiVar = woi.a;
                            int i4 = i2;
                            switch (b3) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iK = nal.K(i4 | 1);
                                    o7g.q(list, str5, f6, f7, str6, gt5Var3, (uu5) obj, iK);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iK2 = nal.K(i4 | 1);
                                    o7g.q(list, str5, f6, f7, str6, gt5Var3, (uu5) obj, iK2);
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    return;
                }
                return;
            }
            s1b s1bVarL = leg.L(2, 16.0f);
            ee0 ee0Var = new ee0(8.0f, true, new ds());
            boolean z = ((i3 & 14) == 4 || ((i3 & 8) != 0 && uu5Var.i(list))) | ((i3 & 896) == 256) | ((i3 & 112) == 32) | ((i3 & 7168) == 2048) | ((57344 & i3) == 16384) | ((i3 & 458752) == 131072);
            Object objT = uu5Var.T();
            if (z || objT == a13.a) {
                objT = new gt5() { // from class: n21
                    @Override // defpackage.gt5
                    public final Object j(Object obj) {
                        mn7 mn7Var = (mn7) obj;
                        mn7Var.getClass();
                        nz nzVar = new nz((byte) 13);
                        List list2 = list;
                        mn7Var.u0(list2.size(), new h6(nzVar, list2, (byte) 8), new h6(list2, (byte) 9), new cz2(2039820996, true, new s21(list2, f2, str, f3, str2, gt5Var)));
                        return woi.a;
                    }
                };
                uu5Var.t0(objT);
            }
            gk7.d(null, null, s1bVarL, ee0Var, null, null, false, null, null, (gt5) objT, uu5Var, 24960, 0, 1003);
        }
        f0d f0dVarW2 = uu5Var.w();
        if (f0dVarW2 != null) {
            final byte b3 = 1;
            f0dVarW2.d = new ut5() { // from class: m21
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    byte b4 = b3;
                    woi woiVar = woi.a;
                    int i4 = i2;
                    switch (b4) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iK = nal.K(i4 | 1);
                            o7g.q(list, str, f2, f3, str2, gt5Var, (uu5) obj, iK);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iK2 = nal.K(i4 | 1);
                            o7g.q(list, str, f2, f3, str2, gt5Var, (uu5) obj, iK2);
                            break;
                    }
                    return woiVar;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final ArrayList q0(pw7 pw7Var, List list) {
        pw7Var.getClass();
        list.getClass();
        nz6 nz6VarE1 = ql2.E1(list);
        int iQ = kk8.Q(rl2.t0(nz6VarE1, 10));
        if (iQ < 16) {
            iQ = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iQ);
        Iterator it = nz6VarE1.iterator();
        while (true) {
            oz6 oz6Var = (oz6) it;
            if (!oz6Var.u.hasNext()) {
                break;
            }
            mz6 mz6Var = (mz6) oz6Var.next();
            linkedHashMap.put((uc) mz6Var.b, Integer.valueOf(mz6Var.a));
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i2 = 0;
        Object[] objArr = 0;
        ListIterator listIterator = pw7Var.listIterator(0);
        while (true) {
            ow7 ow7Var = (ow7) listIterator;
            if (!ow7Var.hasNext()) {
                break;
            }
            Object next = ow7Var.next();
            uc ucVar = ((yd) next).a;
            if (ucVar == null || !linkedHashMap.containsKey(ucVar)) {
                arrayList2.add(next);
            } else {
                arrayList.add(next);
            }
        }
        List listN1 = ql2.n1(arrayList, new me(linkedHashMap, objArr == true ? 1 : 0));
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList2.size();
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            if (((yd) obj).a == null) {
                arrayList3.add(obj);
            }
        }
        return ql2.f1(listN1, arrayList3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void r(ome omeVar, j31 j31Var, et5 et5Var, et5 et5Var2, gt5 gt5Var, uu5 uu5Var, int i2) {
        int i3;
        ome omeVar2;
        boolean z;
        uu5 uu5Var2 = uu5Var;
        rg1 rg1Var = xe8.y;
        uu5Var2.k0(-1879773430);
        if ((i2 & 6) == 0) {
            i3 = (uu5Var2.g(omeVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= uu5Var2.g(j31Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= uu5Var2.i(et5Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= uu5Var2.i(et5Var2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= uu5Var2.i(gt5Var) ? 16384 : 8192;
        }
        if (uu5Var2.Y(i3 & 1, (i3 & 9363) != 9362)) {
            a21 a21Var = omeVar.P;
            mx6 mx6Var = a21Var.c;
            mx6 mx6Var2 = a21Var.b;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
            bo2 bo2VarA = zn2.a(new ee0(8.0f, true, new ds()), xe8.G, uu5Var2, 6);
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
            sr9 sr9VarJ0 = leg.J0(ttf.f(pr9Var, 1.0f), 0.0f, 0.0f, 16.0f, 0.0f, 11);
            int i4 = i3;
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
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
            ick.g(et5Var, null, false, null, null, null, f81.q, uu5Var, ((i4 >> 6) & 14) | 1572864, 62);
            String str = j31Var.c;
            zk4 zk4Var = sl8.a;
            r4h.b(str, null, 0L, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((pl8) uu5Var.k(zk4Var)).b.h, uu5Var, 0, 24960, 110590);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
            if (a21Var.d) {
                uu5Var2.i0(1189734281);
                sr9 sr9VarJ = ttf.j(ttf.f(pr9Var, 1.0f), 120.0f, 0.0f, 2);
                wa9 wa9VarC = tn1.c(rg1Var, false);
                int iHashCode3 = Long.hashCode(uu5Var2.U);
                scb scbVarM3 = uu5Var2.m();
                sr9 sr9VarF2 = v7h.f0(uu5Var2, sr9VarJ);
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(za7Var);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(e00Var, uu5Var2, wa9VarC);
                tl8.P(e00Var2, uu5Var2, scbVarM3);
                tb2.x(iHashCode3, uu5Var2, e00Var3, uu5Var2);
                tl8.P(e00Var4, uu5Var2, sr9VarF2);
                r4c.a(ttf.p(pr9Var, 24.0f), 0L, 0.0f, 0L, 0, 0.0f, uu5Var, 6, 62);
                uu5Var2 = uu5Var;
                uu5Var2.r(true);
                uu5Var2.r(false);
                omeVar2 = omeVar;
                z = true;
            } else {
                if (a21Var.e) {
                    uu5Var2.i0(1189740333);
                    sr9 sr9VarF3 = ttf.f(pr9Var, 1.0f);
                    bo2 bo2VarA2 = zn2.a(jn4.c, xe8.H, uu5Var2, 48);
                    int iHashCode4 = Long.hashCode(uu5Var2.U);
                    scb scbVarM4 = uu5Var2.m();
                    sr9 sr9VarF4 = v7h.f0(uu5Var2, sr9VarF3);
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(za7Var);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(e00Var, uu5Var2, bo2VarA2);
                    tl8.P(e00Var2, uu5Var2, scbVarM4);
                    tb2.x(iHashCode4, uu5Var2, e00Var3, uu5Var2);
                    tl8.P(e00Var4, uu5Var2, sr9VarF4);
                    z = true;
                    r4h.b(ual.d0(R.string.share_card_screen_artwork_failed, uu5Var2), null, ((pl8) uu5Var2.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.k, uu5Var, 0, 0, 131066);
                    rpe.y(et5Var2, null, false, null, null, null, f81.r, uu5Var, ((i4 >> 9) & 14) | 805306368, 510);
                    uu5Var2 = uu5Var;
                    uu5Var2.r(true);
                    uu5Var2.r(false);
                } else if (((k0) mx6Var2).isEmpty() && ((k0) mx6Var).isEmpty()) {
                    uu5Var2.i0(1189756725);
                    sr9 sr9VarJ2 = ttf.j(ttf.f(pr9Var, 1.0f), 120.0f, 0.0f, 2);
                    wa9 wa9VarC2 = tn1.c(rg1Var, false);
                    int iHashCode5 = Long.hashCode(uu5Var2.U);
                    scb scbVarM5 = uu5Var2.m();
                    sr9 sr9VarF5 = v7h.f0(uu5Var2, sr9VarJ2);
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(za7Var);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(e00Var, uu5Var2, wa9VarC2);
                    tl8.P(e00Var2, uu5Var2, scbVarM5);
                    tb2.x(iHashCode5, uu5Var2, e00Var3, uu5Var2);
                    tl8.P(e00Var4, uu5Var2, sr9VarF5);
                    z = true;
                    r4h.b(ual.d0(R.string.share_card_screen_artwork_empty, uu5Var2), null, ((pl8) uu5Var2.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.k, uu5Var, 0, 0, 131066);
                    uu5Var2 = uu5Var;
                    uu5Var2.r(true);
                    uu5Var2.r(false);
                } else {
                    z = true;
                    uu5Var2.i0(-1771846264);
                    omeVar2 = omeVar;
                    int i5 = ((i4 << 3) & 458752) | 3456;
                    q(mx6Var2, ual.d0(R.string.share_card_screen_artwork_backdrop, uu5Var2), 128.0f, 1.7777778f, omeVar2.N, gt5Var, uu5Var2, i5);
                    q(mx6Var, ual.d0(R.string.share_card_screen_artwork_poster, uu5Var2), 64.0f, 0.6666667f, omeVar2.N, gt5Var, uu5Var2, i5);
                    uu5Var2.r(false);
                }
                omeVar2 = omeVar;
            }
            uu5Var2.r(z);
        } else {
            omeVar2 = omeVar;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new mz0((Object) omeVar2, (Object) j31Var, (Object) et5Var, (qt5) et5Var2, (Object) gt5Var, i2, (byte) 1);
        }
    }

    public static final boolean r0(Integer num, Integer num2, String str, String str2) {
        if (str2 != null && !xcg.X0(str2) && str != null && !xcg.X0(str)) {
            return e77.i(str, str2);
        }
        if (num2 == null || num == null) {
            return true;
        }
        return num.equals(num2);
    }

    public static final void s(final mx6 mx6Var, final t8g t8gVar, sr9 sr9Var, uu5 uu5Var, final int i2) {
        final sr9 sr9Var2;
        f0d f0dVarW;
        ut5 ut5Var;
        long j2;
        final t8g t8gVar2 = t8gVar;
        uu5 uu5Var2 = uu5Var;
        mx6Var.getClass();
        t8gVar2.getClass();
        uu5Var2.k0(168565887);
        int i3 = i2 | (uu5Var2.g(mx6Var) ? 4 : 2) | (uu5Var2.g(t8gVar2) ? 32 : 16) | 384;
        int i4 = 0;
        if (uu5Var2.Y(i3 & 1, (i3 & 147) != 146)) {
            final ArrayList arrayList = new ArrayList();
            for (Object obj : mx6Var) {
                if (((pr7) obj).b > 0) {
                    arrayList.add(obj);
                }
            }
            boolean zIsEmpty = arrayList.isEmpty();
            final pr9 pr9Var = pr9.q;
            if (zIsEmpty) {
                f0dVarW = uu5Var2.w();
                if (f0dVarW == null) {
                    return;
                }
                final byte b2 = 1;
                ut5Var = new ut5(mx6Var, t8gVar2, pr9Var, i2, b2) { // from class: g7g
                    public final /* synthetic */ byte q;
                    public final /* synthetic */ mx6 t;
                    public final /* synthetic */ t8g u;
                    public final /* synthetic */ sr9 v;

                    {
                        this.q = b2;
                    }

                    @Override // defpackage.ut5
                    public final Object p(Object obj2, Object obj3) {
                        byte b3 = this.q;
                        woi woiVar = woi.a;
                        sr9 sr9Var3 = this.v;
                        t8g t8gVar3 = this.u;
                        mx6 mx6Var2 = this.t;
                        uu5 uu5Var3 = (uu5) obj2;
                        ((Integer) obj3).getClass();
                        switch (b3) {
                            case 0:
                                o7g.s(mx6Var2, t8gVar3, sr9Var3, uu5Var3, nal.K(1));
                                break;
                            default:
                                o7g.s(mx6Var2, t8gVar3, sr9Var3, uu5Var3, nal.K(1));
                                break;
                        }
                        return woiVar;
                    }
                };
            } else {
                int size = arrayList.size();
                int i5 = 0;
                int i6 = 0;
                while (i6 < size) {
                    Object obj2 = arrayList.get(i6);
                    i6++;
                    i5 += ((pr7) obj2).b;
                }
                if (i5 < 1) {
                    i5 = 1;
                }
                Iterator it = arrayList.iterator();
                if (!it.hasNext()) {
                    w46.b();
                    return;
                }
                Object next = it.next();
                if (it.hasNext()) {
                    int i7 = ((pr7) next).b;
                    while (true) {
                        Object next2 = it.next();
                        int i8 = ((pr7) next2).b;
                        if (i7 < i8) {
                            next = next2;
                            i7 = i8;
                        }
                        if (!it.hasNext()) {
                            break;
                        }
                        t8gVar2 = t8gVar;
                        uu5Var2 = uu5Var;
                    }
                }
                final pr7 pr7Var = (pr7) next;
                uu5Var2.i0(-1216929714);
                final ArrayList arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
                int size2 = arrayList.size();
                int i9 = 0;
                while (i9 < size2) {
                    Object obj3 = arrayList.get(i9);
                    i9++;
                    arrayList2.add(ual.d0(m0(((pr7) obj3).a), uu5Var2));
                }
                uu5Var2.r(false);
                final ArrayList arrayList3 = new ArrayList(rl2.t0(arrayList, 10));
                int size3 = arrayList.size();
                while (i4 < size3) {
                    Object obj4 = arrayList.get(i4);
                    i4++;
                    int iOrdinal = ((pr7) obj4).a.ordinal();
                    if (iOrdinal == 0) {
                        j2 = t8gVar2.h;
                    } else if (iOrdinal == 1) {
                        j2 = -55306577338433536L;
                    } else if (iOrdinal == 2) {
                        j2 = -62311063407820800L;
                    } else if (iOrdinal == 3) {
                        j2 = -32830360643436544L;
                    } else if (iOrdinal == 4) {
                        j2 = -2922454661988352L;
                    } else {
                        if (iOrdinal != 5) {
                            qp3.c();
                            return;
                        }
                        j2 = t8gVar2.e;
                    }
                    arrayList3.add(new wl2(j2));
                }
                u47 u47VarE = bn1.E(arrayList);
                boolean zI = uu5Var2.i(arrayList2) | uu5Var2.i(arrayList) | uu5Var2.e(i5);
                Object objT = uu5Var2.T();
                if (zI || objT == a13.a) {
                    objT = new i32((Object) arrayList2, (Object) arrayList, i5, (byte) 6);
                    uu5Var2.t0(objT);
                }
                final String strR0 = ql2.R0(u47VarE, ", ", null, null, (gt5) objT, 30);
                final int i10 = i5;
                h9g.f(196656, 28, null, ul8.N(1528115566, new vt5() { // from class: n7g
                    @Override // defpackage.vt5
                    public final Object g(Object obj5, Object obj6, Object obj7) {
                        uu5 uu5Var3 = (uu5) obj6;
                        int iIntValue = ((Integer) obj7).intValue();
                        ((do2) obj5).getClass();
                        int i11 = 0;
                        if (uu5Var3.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                            pr9 pr9Var2 = pr9.q;
                            sr9 sr9VarH0 = leg.H0(ttf.f(pr9Var2, 1.0f), 0.0f, 16.0f, 1);
                            wa9 wa9VarC = tn1.c(xe8.y, false);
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
                            tl8.P(akd.y, uu5Var3, wa9VarC);
                            tl8.P(akd.x, uu5Var3, scbVarM);
                            tl8.P(akd.z, uu5Var3, Integer.valueOf(iHashCode));
                            tl8.K(uu5Var3);
                            tl8.P(akd.w, uu5Var3, sr9VarF0);
                            ArrayList arrayList4 = arrayList;
                            ArrayList arrayList5 = new ArrayList(rl2.t0(arrayList4, 10));
                            int size4 = arrayList4.size();
                            int i12 = 0;
                            while (true) {
                                ArrayList arrayList6 = arrayList3;
                                if (i12 < size4) {
                                    Object obj8 = arrayList4.get(i12);
                                    i12++;
                                    int i13 = i11 + 1;
                                    if (i11 < 0) {
                                        bn1.b0();
                                        throw null;
                                    }
                                    arrayList5.add(new he4(((pr7) obj8).b, ((wl2) arrayList6.get(i11)).a));
                                    i11 = i13;
                                } else {
                                    mx6 mx6VarH0 = ayc.h0(arrayList5);
                                    long j3 = t8gVar2.c;
                                    pr7 pr7Var2 = pr7Var;
                                    float f2 = pr7Var2.b;
                                    int i14 = i10;
                                    sy1.j(mx6VarH0, j3, x7g.g(f2 / i14), ual.d0(o7g.m0(pr7Var2.a), uu5Var3), strR0, ttf.t(pr9Var2, 160.0f), 30.0f, null, uu5Var3, 1769472);
                                    uu5Var3.r(true);
                                    dq4.a(leg.H0(ttf.f(pr9Var2, 1.0f), 16.0f, 0.0f, 2), new ee0(16.0f, true, new cc(xe8.H, (byte) 1)), new ee0(8.0f, true, new ds()), null, 0, 0, ul8.N(463557289, new g20(arrayList4, i14, arrayList2, arrayList6, (byte) 3), uu5Var3), uu5Var3, 1572864, 56);
                                }
                            }
                        } else {
                            uu5Var3.b0();
                        }
                        return woi.a;
                    }
                }, uu5Var2), uu5Var2, pr9Var, ual.d0(R.string.ov_library_status, uu5Var2));
                sr9Var2 = pr9Var;
            }
            f0dVarW.d = ut5Var;
        }
        uu5Var.b0();
        sr9Var2 = sr9Var;
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            final byte b3 = 0;
            ut5Var = new ut5(mx6Var, t8gVar, sr9Var2, i2, b3) { // from class: g7g
                public final /* synthetic */ byte q;
                public final /* synthetic */ mx6 t;
                public final /* synthetic */ t8g u;
                public final /* synthetic */ sr9 v;

                {
                    this.q = b3;
                }

                @Override // defpackage.ut5
                public final Object p(Object obj5, Object obj6) {
                    byte b4 = this.q;
                    woi woiVar = woi.a;
                    sr9 sr9Var3 = this.v;
                    t8g t8gVar3 = this.u;
                    mx6 mx6Var2 = this.t;
                    uu5 uu5Var3 = (uu5) obj5;
                    ((Integer) obj6).getClass();
                    switch (b4) {
                        case 0:
                            o7g.s(mx6Var2, t8gVar3, sr9Var3, uu5Var3, nal.K(1));
                            break;
                        default:
                            o7g.s(mx6Var2, t8gVar3, sr9Var3, uu5Var3, nal.K(1));
                            break;
                    }
                    return woiVar;
                }
            };
            f0dVarW.d = ut5Var;
        }
    }

    public static final pz7 s0(d8j d8jVar, wh9 wh9Var) {
        return new pz7(d8jVar.a, wh9Var, d8jVar.j, d8jVar.b, d8jVar.c, d8jVar.k, null, d8jVar.l, d8jVar.h, d8jVar.i, null, null, null, null, d8jVar.e, d8jVar.d, d8jVar.g, d8jVar.f, null, null, null, null, null, 8141888);
    }

    public static final void t(List list, l8g l8gVar, sr9 sr9Var, uu5 uu5Var, int i2) {
        sr9 sr9Var2;
        list.getClass();
        l8gVar.getClass();
        uu5Var.k0(1523224348);
        int i3 = (uu5Var.g(list) ? 4 : 2) | i2 | (uu5Var.g(l8gVar) ? 32 : 16) | 384;
        if (uu5Var.Y(i3 & 1, (i3 & 147) != 146)) {
            a6a a6aVar = (a6a) uu5Var.k(rh9.a);
            cn2 cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
            String strD0 = ual.d0(R.string.ov_longest_marathons, uu5Var);
            cz2 cz2VarN = ul8.N(1289986125, new vsd((Object) list, (Object) l8gVar, (Object) a6aVar, (Object) cn2Var, (byte) 4), uu5Var);
            pr9 pr9Var = pr9.q;
            h9g.f(196656, 28, null, cz2VarN, uu5Var, pr9Var, strD0);
            sr9Var2 = pr9Var;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new hed((Object) list, (Object) l8gVar, (Object) sr9Var2, i2, (byte) 23);
        }
    }

    public static final sr9 t0(sr9 sr9Var, boolean z, c3a c3aVar, fgd fgdVar, boolean z2, hgd hgdVar, gt5 gt5Var) {
        sr9 sr9VarK;
        if (fgdVar != null) {
            sr9VarK = new moh(z, c3aVar, fgdVar, false, z2, hgdVar, gt5Var);
        } else if (fgdVar == null) {
            sr9VarK = new moh(z, c3aVar, null, false, z2, hgdVar, gt5Var);
        } else {
            pr9 pr9Var = pr9.q;
            sr9VarK = c3aVar != null ? pz6.a(pr9Var, c3aVar, fgdVar).K(new moh(z, c3aVar, null, false, z2, hgdVar, gt5Var)) : v7h.O(pr9Var, new t6e(fgdVar, z, z2, hgdVar, gt5Var, (byte) 1));
        }
        return sr9Var.K(sr9VarK);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0126  */
    /* JADX WARN: Code duplicated, block: B:104:0x0171  */
    /* JADX WARN: Code duplicated, block: B:105:0x0174  */
    /* JADX WARN: Code duplicated, block: B:107:0x0177  */
    /* JADX WARN: Code duplicated, block: B:108:0x0179  */
    /* JADX WARN: Code duplicated, block: B:113:0x018f  */
    /* JADX WARN: Code duplicated, block: B:115:0x0192  */
    /* JADX WARN: Code duplicated, block: B:117:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:120:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:122:0x0202  */
    /* JADX WARN: Code duplicated, block: B:125:0x0232  */
    /* JADX WARN: Code duplicated, block: B:126:0x0238  */
    /* JADX WARN: Code duplicated, block: B:129:0x0258  */
    /* JADX WARN: Code duplicated, block: B:131:0x0260  */
    /* JADX WARN: Code duplicated, block: B:132:0x0263  */
    /* JADX WARN: Code duplicated, block: B:134:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:137:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:139:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:142:0x0325  */
    /* JADX WARN: Code duplicated, block: B:145:0x033e  */
    /* JADX WARN: Code duplicated, block: B:147:0x0342  */
    /* JADX WARN: Code duplicated, block: B:149:0x0346  */
    /* JADX WARN: Code duplicated, block: B:150:0x0349  */
    /* JADX WARN: Code duplicated, block: B:153:0x03a5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:155:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:157:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:160:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:162:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x0067  */
    /* JADX WARN: Code duplicated, block: B:36:0x006b  */
    /* JADX WARN: Code duplicated, block: B:38:0x006e  */
    /* JADX WARN: Code duplicated, block: B:40:0x0076  */
    /* JADX WARN: Code duplicated, block: B:41:0x0079  */
    /* JADX WARN: Code duplicated, block: B:45:0x0082  */
    /* JADX WARN: Code duplicated, block: B:47:0x0086  */
    /* JADX WARN: Code duplicated, block: B:49:0x0089  */
    /* JADX WARN: Code duplicated, block: B:51:0x0091  */
    /* JADX WARN: Code duplicated, block: B:52:0x0094  */
    /* JADX WARN: Code duplicated, block: B:56:0x009c  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:65:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:72:0x00da  */
    /* JADX WARN: Code duplicated, block: B:73:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:80:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:86:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:88:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:89:0x0101  */
    /* JADX WARN: Code duplicated, block: B:92:0x010c  */
    /* JADX WARN: Code duplicated, block: B:93:0x010f  */
    /* JADX WARN: Code duplicated, block: B:96:0x011d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:97:0x011f  */
    /* JADX WARN: Code duplicated, block: B:99:0x0123  */
    public static final void u(final yv1 yv1Var, final int[] iArr, final t8g t8gVar, final boolean z, float f2, sr9 sr9Var, boolean z2, ea8 ea8Var, et5 et5Var, uu5 uu5Var, final int i2, final int i3) {
        float f3;
        int i4;
        sr9 sr9Var2;
        int i5;
        int i6;
        boolean z3;
        int i7;
        int i8;
        ea8 ea8Var2;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        boolean z4;
        final et5 et5Var2;
        final ea8 ea8Var3;
        final float f4;
        final sr9 sr9Var3;
        final boolean z5;
        f0d f0dVarW;
        pr9 pr9Var;
        sr9 sr9Var4;
        boolean z6;
        et5 et5Var3;
        boolean zN;
        int i14;
        boolean z7;
        boolean zH;
        Object objT;
        jy1 jy1Var;
        TextStyle textStyle;
        String str;
        int i15;
        String string;
        boolean z8;
        Integer numValueOf;
        final c5h c5hVarS;
        final Integer num;
        final long j2;
        final long j3;
        final boolean z9;
        final long j4;
        final t5h t5hVarA;
        sr9 sr9VarQ;
        int i16;
        boolean z10;
        final long j5;
        final long j6;
        final long j7;
        final long j8;
        Object objT2;
        boolean z11;
        boolean z12;
        boolean zF;
        Object objT3;
        final float f5;
        String str2;
        ea8 ea8Var4;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(2060933041);
        int i17 = (uu5Var2.g(yv1Var) ? 4 : 2) | i2 | (uu5Var2.i(iArr) ? 32 : 16) | (uu5Var2.g(t8gVar) ? 256 : 128);
        if ((i2 & 3072) == 0) {
            i17 |= uu5Var2.h(z) ? 2048 : 1024;
        }
        int i18 = i3 & 16;
        if (i18 == 0) {
            if ((i2 & 24576) == 0) {
                f3 = f2;
                i17 |= uu5Var2.d(f3) ? 16384 : 8192;
            }
            i4 = i3 & 32;
            if (i4 != 0) {
                if ((196608 & i2) == 0) {
                    sr9Var2 = sr9Var;
                    if (uu5Var2.g(sr9Var2)) {
                        i5 = 131072;
                    } else {
                        i5 = 65536;
                    }
                    i17 |= i5;
                }
                i6 = i3 & 64;
                if (i6 != 0) {
                    if ((1572864 & i2) == 0) {
                        z3 = z2;
                        if (uu5Var2.h(z3)) {
                            i7 = 1048576;
                        } else {
                            i7 = 524288;
                        }
                        i17 |= i7;
                    }
                    i8 = i3 & 128;
                    if (i8 != 0) {
                        i10 = i17 | 12582912;
                        ea8Var2 = ea8Var;
                    } else {
                        ea8Var2 = ea8Var;
                        if (uu5Var2.i(ea8Var2)) {
                            i9 = 8388608;
                        } else {
                            i9 = 4194304;
                        }
                        i10 = i17 | i9;
                    }
                    i11 = i3 & 256;
                    if (i11 != 0) {
                        i13 = i10 | 100663296;
                    } else {
                        if (uu5Var2.i(et5Var)) {
                            i12 = 67108864;
                        } else {
                            i12 = 33554432;
                        }
                        i13 = i10 | i12;
                    }
                    if ((i13 & 38347923) != 38347922) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (uu5Var2.Y(i13 & 1, z4)) {
                        if (i18 != 0) {
                            f3 = 15.0f;
                        }
                        pr9Var = pr9.q;
                        if (i4 != 0) {
                            sr9Var4 = pr9Var;
                        } else {
                            sr9Var4 = sr9Var2;
                        }
                        if (i6 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                        if (i8 != 0) {
                            ea8Var2 = null;
                        }
                        if (i11 != 0) {
                            et5Var3 = null;
                        } else {
                            et5Var3 = et5Var;
                        }
                        zN = h9g.n(uu5Var2);
                        i14 = i13 & 14;
                        if (i14 == 4) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        zH = z7 | uu5Var2.h(zN);
                        objT = uu5Var2.T();
                        jy1Var = a13.a;
                        if (zH || objT == jy1Var) {
                            int i19 = yv1Var.b;
                            if (zN) {
                                textStyle = TextStyle.SHORT_STANDALONE;
                            } else {
                                textStyle = TextStyle.FULL_STANDALONE;
                            }
                            objT = x7g.a(x7g.k(i19, textStyle));
                            uu5Var2.t0(objT);
                        }
                        str = (String) objT;
                        int i20 = yv1Var.c;
                        int i21 = yv1Var.a;
                        int iB = ((((k0) yv1Var.d).b() + i20) + 6) / 7;
                        float f6 = (7.0f * f3) + 0.0f + 18.0f + 0.0f;
                        StringBuilder sb = new StringBuilder();
                        sb.append(str);
                        i15 = i13;
                        sb.append(" ");
                        sb.append(i21);
                        string = sb.toString();
                        if (cf4.b(f3, 36.0f) >= 0) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (ea8Var2 == null) {
                            numValueOf = null;
                        } else {
                            if (!z8 && ea8Var2.q.getYear() == i21 && gk7.x(ea8Var2.c()) == yv1Var.b) {
                                ea8Var4 = ea8Var2;
                            } else {
                                ea8Var4 = null;
                            }
                            if (ea8Var4 != null) {
                                numValueOf = Integer.valueOf(ea8Var4.q.getDayOfMonth() - 1);
                            } else {
                                numValueOf = null;
                            }
                        }
                        ea8 ea8Var5 = ea8Var2;
                        c5hVarS = zsk.S(0, 1, uu5Var2);
                        num = numValueOf;
                        j2 = akd.n(uu5Var2).s;
                        j3 = akd.n(uu5Var2).q;
                        z9 = z8;
                        j4 = akd.n(uu5Var2).p;
                        t5hVarA = t5h.a(akd.o(uu5Var2).o, 0L, 0L, po5.z, null, 0L, null, 0L, null, null, 0, 16777211);
                        sr9 sr9VarT = ttf.t(sr9Var4, f6);
                        if (et5Var3 != null) {
                            sr9VarQ = ayc.q(b3.g(8.0f, 8.0f, 8.0f, 8.0f, pr9Var), false, string, null, et5Var3, 13);
                        } else {
                            sr9VarQ = pr9Var;
                        }
                        et5 et5Var4 = et5Var3;
                        sr9 sr9VarK = sr9VarT.K(sr9VarQ);
                        sr9 sr9Var5 = sr9Var4;
                        bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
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
                        tl8.P(akd.y, uu5Var2, bo2VarA);
                        tl8.P(akd.x, uu5Var2, scbVarM);
                        tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
                        tl8.K(uu5Var2);
                        tl8.P(akd.w, uu5Var2, sr9VarF0);
                        if (z6) {
                            uu5Var2.i0(1593797336);
                            if (z) {
                                str2 = string;
                            } else {
                                str2 = str;
                            }
                            i16 = i14;
                            r4h.b(str2, leg.J0(pr9Var, 0.0f, 0.0f, 0.0f, 8.0f, 7), akd.n(uu5Var2).q, null, 0L, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, akd.o(uu5Var2).m, uu5Var2, 0, 27648, 106488);
                            z10 = false;
                            uu5Var2.r(false);
                        } else {
                            i16 = i14;
                            z10 = false;
                            uu5Var2.i0(1594129191);
                            uu5Var2.r(false);
                        }
                        if (z9) {
                            uu5Var2.i0(882708270);
                            I(f3, (i15 >> 12) & 14, uu5Var2);
                        } else {
                            uu5Var2.i0(1594170855);
                        }
                        uu5Var2.r(z10);
                        j5 = t8gVar.h;
                        j6 = t8gVar.g;
                        j7 = t8gVar.c;
                        j8 = akd.n(uu5Var2).q;
                        sr9 sr9VarQ2 = ttf.q(pr9Var, f6, (3.0f * (iB - 1)) + 0.0f + (iB * f3) + 0.0f + 0.0f);
                        objT2 = uu5Var2.T();
                        if (objT2 == jy1Var) {
                            objT2 = new k0g((byte) 14);
                            uu5Var2.t0(objT2);
                        }
                        sr9 sr9VarA = a8e.a(sr9VarQ2, (gt5) objT2);
                        if ((i15 & 57344) == 16384) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (i16 == 4) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        zF = z11 | z12 | uu5Var2.f(j5) | uu5Var2.f(j6) | uu5Var2.f(j3) | uu5Var2.f(j7) | uu5Var2.i(iArr) | uu5Var2.h(z9) | uu5Var2.g(c5hVarS) | uu5Var2.f(j2) | uu5Var2.f(j4) | uu5Var2.g(t5hVarA) | uu5Var2.g(num) | uu5Var2.f(j8);
                        objT3 = uu5Var2.T();
                        if (!zF || objT3 == jy1Var) {
                            f5 = f3;
                            objT3 = new gt5() { // from class: i7g
                                @Override // defpackage.gt5
                                public final Object j(Object obj) {
                                    ph4 ph4Var = (ph4) obj;
                                    ph4Var.getClass();
                                    float fY0 = ph4Var.y0(f5);
                                    float fY1 = ph4Var.y0(3.0f);
                                    yv1 yv1Var2 = yv1Var;
                                    int i22 = 0;
                                    for (Object obj2 : yv1Var2.d) {
                                        int i23 = i22 + 1;
                                        if (i22 < 0) {
                                            bn1.b0();
                                            throw null;
                                        }
                                        lu3 lu3Var = (lu3) obj2;
                                        int i24 = yv1Var2.c + i22;
                                        float f7 = fY0 + fY1;
                                        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((i24 % 7) * f7)) << 32) | (((long) Float.floatToRawIntBits((i24 / 7) * f7)) & 4294967295L);
                                        yv1 yv1Var3 = yv1Var2;
                                        int i25 = i22;
                                        float f8 = fY1;
                                        o7g.Z(ph4Var, lu3Var, jFloatToRawIntBits, fY0, j5, j6, j3, j7, o7g.a[zsk.u(iArr[i22], 1, 4) - 1]);
                                        float f9 = fY0;
                                        if (z9) {
                                            String strValueOf = String.valueOf(i23);
                                            long jB0 = ph4Var.b0(f9 * 0.36f);
                                            int iOrdinal = lu3Var.ordinal();
                                            u4h u4hVarA = c5h.a(c5hVarS, strValueOf, t5h.a(t5hVarA, iOrdinal != 0 ? iOrdinal != 3 ? -4294967296L : j4 : j2, jB0, null, null, 0L, null, 0L, null, null, 0, 16777212), false, 0, 0L, null, null, 2044);
                                            long j9 = u4hVarA.c;
                                            nal.k(ph4Var, u4hVarA, 0L, rma.i(jFloatToRawIntBits, (((long) Float.floatToRawIntBits((f9 - ((int) (j9 >> 32))) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits((f9 - ((int) (j9 & 4294967295L))) / 2.0f)) & 4294967295L)), 0.0f, null, 250);
                                        }
                                        Integer num2 = num;
                                        if (num2 != null && i25 == num2.intValue()) {
                                            float f10 = f9 * 0.28f;
                                            ph4.H(ph4Var, j8, jFloatToRawIntBits, (((long) Float.floatToRawIntBits(f9)) << 32) | (((long) Float.floatToRawIntBits(f9)) & 4294967295L), (((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(f10)) & 4294967295L), new gdg(ph4Var.y0(2.0f), 0.0f, 0, 0, null, 30), 0.0f, 224);
                                        }
                                        fY1 = f8;
                                        fY0 = f9;
                                        i22 = i23;
                                        yv1Var2 = yv1Var3;
                                    }
                                    return woi.a;
                                }
                            };
                            uu5Var2 = uu5Var;
                            uu5Var2.t0(objT3);
                        } else {
                            f5 = f3;
                        }
                        bn1.a(sr9VarA, (gt5) objT3, uu5Var2, 0);
                        uu5Var2.r(true);
                        f4 = f5;
                        ea8Var3 = ea8Var5;
                        z5 = z6;
                        et5Var2 = et5Var4;
                        sr9Var3 = sr9Var5;
                    } else {
                        uu5Var2.b0();
                        et5Var2 = et5Var;
                        ea8Var3 = ea8Var2;
                        f4 = f3;
                        sr9Var3 = sr9Var2;
                        z5 = z3;
                    }
                    f0dVarW = uu5Var2.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new ut5() { // from class: j7g
                            @Override // defpackage.ut5
                            public final Object p(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                o7g.u(yv1Var, iArr, t8gVar, z, f4, sr9Var3, z5, ea8Var3, et5Var2, (uu5) obj, nal.K(i2 | 1), i3);
                                return woi.a;
                            }
                        };
                    }
                }
                i17 |= 1572864;
                z3 = z2;
                i8 = i3 & 128;
                if (i8 != 0) {
                    i10 = i17 | 12582912;
                    ea8Var2 = ea8Var;
                } else {
                    ea8Var2 = ea8Var;
                    if (uu5Var2.i(ea8Var2)) {
                        i9 = 8388608;
                    } else {
                        i9 = 4194304;
                    }
                    i10 = i17 | i9;
                }
                i11 = i3 & 256;
                if (i11 != 0) {
                    i13 = i10 | 100663296;
                } else {
                    if (uu5Var2.i(et5Var)) {
                        i12 = 67108864;
                    } else {
                        i12 = 33554432;
                    }
                    i13 = i10 | i12;
                }
                if ((i13 & 38347923) != 38347922) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (uu5Var2.Y(i13 & 1, z4)) {
                    if (i18 != 0) {
                        f3 = 15.0f;
                    }
                    pr9Var = pr9.q;
                    if (i4 != 0) {
                        sr9Var4 = pr9Var;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if (i6 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                    if (i8 != 0) {
                        ea8Var2 = null;
                    }
                    if (i11 != 0) {
                        et5Var3 = null;
                    } else {
                        et5Var3 = et5Var;
                    }
                    zN = h9g.n(uu5Var2);
                    i14 = i13 & 14;
                    if (i14 == 4) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    zH = z7 | uu5Var2.h(zN);
                    objT = uu5Var2.T();
                    jy1Var = a13.a;
                    if (zH) {
                        int i110 = yv1Var.b;
                        if (zN) {
                            textStyle = TextStyle.SHORT_STANDALONE;
                        } else {
                            textStyle = TextStyle.FULL_STANDALONE;
                        }
                        objT = x7g.a(x7g.k(i110, textStyle));
                        uu5Var2.t0(objT);
                    } else {
                        int i111 = yv1Var.b;
                        if (zN) {
                            textStyle = TextStyle.SHORT_STANDALONE;
                        } else {
                            textStyle = TextStyle.FULL_STANDALONE;
                        }
                        objT = x7g.a(x7g.k(i111, textStyle));
                        uu5Var2.t0(objT);
                    }
                    str = (String) objT;
                    int i22 = yv1Var.c;
                    int i23 = yv1Var.a;
                    int iB2 = ((((k0) yv1Var.d).b() + i22) + 6) / 7;
                    float f7 = (7.0f * f3) + 0.0f + 18.0f + 0.0f;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(str);
                    i15 = i13;
                    sb2.append(" ");
                    sb2.append(i23);
                    string = sb2.toString();
                    if (cf4.b(f3, 36.0f) >= 0) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (ea8Var2 == null) {
                        numValueOf = null;
                    } else {
                        if (!z8) {
                            ea8Var4 = null;
                        } else {
                            ea8Var4 = null;
                        }
                        if (ea8Var4 != null) {
                            numValueOf = Integer.valueOf(ea8Var4.q.getDayOfMonth() - 1);
                        } else {
                            numValueOf = null;
                        }
                    }
                    ea8 ea8Var6 = ea8Var2;
                    c5hVarS = zsk.S(0, 1, uu5Var2);
                    num = numValueOf;
                    j2 = akd.n(uu5Var2).s;
                    j3 = akd.n(uu5Var2).q;
                    z9 = z8;
                    j4 = akd.n(uu5Var2).p;
                    t5hVarA = t5h.a(akd.o(uu5Var2).o, 0L, 0L, po5.z, null, 0L, null, 0L, null, null, 0, 16777211);
                    sr9 sr9VarT2 = ttf.t(sr9Var4, f7);
                    if (et5Var3 != null) {
                        sr9VarQ = ayc.q(b3.g(8.0f, 8.0f, 8.0f, 8.0f, pr9Var), false, string, null, et5Var3, 13);
                    } else {
                        sr9VarQ = pr9Var;
                    }
                    et5 et5Var5 = et5Var3;
                    sr9 sr9VarK2 = sr9VarT2.K(sr9VarQ);
                    sr9 sr9Var6 = sr9Var4;
                    bo2 bo2VarA2 = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
                    int iHashCode2 = Long.hashCode(uu5Var2.U);
                    scb scbVarM2 = uu5Var2.m();
                    sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarK2);
                    u03.d.getClass();
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(ci7.l0);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(akd.y, uu5Var2, bo2VarA2);
                    tl8.P(akd.x, uu5Var2, scbVarM2);
                    tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode2));
                    tl8.K(uu5Var2);
                    tl8.P(akd.w, uu5Var2, sr9VarF1);
                    if (z6) {
                        uu5Var2.i0(1593797336);
                        if (z) {
                            str2 = string;
                        } else {
                            str2 = str;
                        }
                        i16 = i14;
                        r4h.b(str2, leg.J0(pr9Var, 0.0f, 0.0f, 0.0f, 8.0f, 7), akd.n(uu5Var2).q, null, 0L, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, akd.o(uu5Var2).m, uu5Var2, 0, 27648, 106488);
                        z10 = false;
                        uu5Var2.r(false);
                    } else {
                        i16 = i14;
                        z10 = false;
                        uu5Var2.i0(1594129191);
                        uu5Var2.r(false);
                    }
                    if (z9) {
                        uu5Var2.i0(882708270);
                        I(f3, (i15 >> 12) & 14, uu5Var2);
                    } else {
                        uu5Var2.i0(1594170855);
                    }
                    uu5Var2.r(z10);
                    j5 = t8gVar.h;
                    j6 = t8gVar.g;
                    j7 = t8gVar.c;
                    j8 = akd.n(uu5Var2).q;
                    sr9 sr9VarQ3 = ttf.q(pr9Var, f7, (3.0f * (iB2 - 1)) + 0.0f + (iB2 * f3) + 0.0f + 0.0f);
                    objT2 = uu5Var2.T();
                    if (objT2 == jy1Var) {
                        objT2 = new k0g((byte) 14);
                        uu5Var2.t0(objT2);
                    }
                    sr9 sr9VarA2 = a8e.a(sr9VarQ3, (gt5) objT2);
                    if ((i15 & 57344) == 16384) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (i16 == 4) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    zF = z11 | z12 | uu5Var2.f(j5) | uu5Var2.f(j6) | uu5Var2.f(j3) | uu5Var2.f(j7) | uu5Var2.i(iArr) | uu5Var2.h(z9) | uu5Var2.g(c5hVarS) | uu5Var2.f(j2) | uu5Var2.f(j4) | uu5Var2.g(t5hVarA) | uu5Var2.g(num) | uu5Var2.f(j8);
                    objT3 = uu5Var2.T();
                    if (zF) {
                        f5 = f3;
                        objT3 = new gt5() { // from class: i7g
                            @Override // defpackage.gt5
                            public final Object j(Object obj) {
                                ph4 ph4Var = (ph4) obj;
                                ph4Var.getClass();
                                float fY0 = ph4Var.y0(f5);
                                float fY1 = ph4Var.y0(3.0f);
                                yv1 yv1Var2 = yv1Var;
                                int i24 = 0;
                                for (Object obj2 : yv1Var2.d) {
                                    int i25 = i24 + 1;
                                    if (i24 < 0) {
                                        bn1.b0();
                                        throw null;
                                    }
                                    lu3 lu3Var = (lu3) obj2;
                                    int i26 = yv1Var2.c + i24;
                                    float f8 = fY0 + fY1;
                                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((i26 % 7) * f8)) << 32) | (((long) Float.floatToRawIntBits((i26 / 7) * f8)) & 4294967295L);
                                    yv1 yv1Var3 = yv1Var2;
                                    int i27 = i24;
                                    float f9 = fY1;
                                    o7g.Z(ph4Var, lu3Var, jFloatToRawIntBits, fY0, j5, j6, j3, j7, o7g.a[zsk.u(iArr[i24], 1, 4) - 1]);
                                    float f10 = fY0;
                                    if (z9) {
                                        String strValueOf = String.valueOf(i25);
                                        long jB0 = ph4Var.b0(f10 * 0.36f);
                                        int iOrdinal = lu3Var.ordinal();
                                        u4h u4hVarA = c5h.a(c5hVarS, strValueOf, t5h.a(t5hVarA, iOrdinal != 0 ? iOrdinal != 3 ? -4294967296L : j4 : j2, jB0, null, null, 0L, null, 0L, null, null, 0, 16777212), false, 0, 0L, null, null, 2044);
                                        long j9 = u4hVarA.c;
                                        nal.k(ph4Var, u4hVarA, 0L, rma.i(jFloatToRawIntBits, (((long) Float.floatToRawIntBits((f10 - ((int) (j9 >> 32))) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits((f10 - ((int) (j9 & 4294967295L))) / 2.0f)) & 4294967295L)), 0.0f, null, 250);
                                    }
                                    Integer num2 = num;
                                    if (num2 != null && i27 == num2.intValue()) {
                                        float f11 = f10 * 0.28f;
                                        ph4.H(ph4Var, j8, jFloatToRawIntBits, (((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(f10)) & 4294967295L), (((long) Float.floatToRawIntBits(f11)) << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L), new gdg(ph4Var.y0(2.0f), 0.0f, 0, 0, null, 30), 0.0f, 224);
                                    }
                                    fY1 = f9;
                                    fY0 = f10;
                                    i24 = i25;
                                    yv1Var2 = yv1Var3;
                                }
                                return woi.a;
                            }
                        };
                        uu5Var2 = uu5Var;
                        uu5Var2.t0(objT3);
                    } else {
                        f5 = f3;
                        objT3 = new gt5() { // from class: i7g
                            @Override // defpackage.gt5
                            public final Object j(Object obj) {
                                ph4 ph4Var = (ph4) obj;
                                ph4Var.getClass();
                                float fY0 = ph4Var.y0(f5);
                                float fY1 = ph4Var.y0(3.0f);
                                yv1 yv1Var2 = yv1Var;
                                int i24 = 0;
                                for (Object obj2 : yv1Var2.d) {
                                    int i25 = i24 + 1;
                                    if (i24 < 0) {
                                        bn1.b0();
                                        throw null;
                                    }
                                    lu3 lu3Var = (lu3) obj2;
                                    int i26 = yv1Var2.c + i24;
                                    float f8 = fY0 + fY1;
                                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((i26 % 7) * f8)) << 32) | (((long) Float.floatToRawIntBits((i26 / 7) * f8)) & 4294967295L);
                                    yv1 yv1Var3 = yv1Var2;
                                    int i27 = i24;
                                    float f9 = fY1;
                                    o7g.Z(ph4Var, lu3Var, jFloatToRawIntBits, fY0, j5, j6, j3, j7, o7g.a[zsk.u(iArr[i24], 1, 4) - 1]);
                                    float f10 = fY0;
                                    if (z9) {
                                        String strValueOf = String.valueOf(i25);
                                        long jB0 = ph4Var.b0(f10 * 0.36f);
                                        int iOrdinal = lu3Var.ordinal();
                                        u4h u4hVarA = c5h.a(c5hVarS, strValueOf, t5h.a(t5hVarA, iOrdinal != 0 ? iOrdinal != 3 ? -4294967296L : j4 : j2, jB0, null, null, 0L, null, 0L, null, null, 0, 16777212), false, 0, 0L, null, null, 2044);
                                        long j9 = u4hVarA.c;
                                        nal.k(ph4Var, u4hVarA, 0L, rma.i(jFloatToRawIntBits, (((long) Float.floatToRawIntBits((f10 - ((int) (j9 >> 32))) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits((f10 - ((int) (j9 & 4294967295L))) / 2.0f)) & 4294967295L)), 0.0f, null, 250);
                                    }
                                    Integer num2 = num;
                                    if (num2 != null && i27 == num2.intValue()) {
                                        float f11 = f10 * 0.28f;
                                        ph4.H(ph4Var, j8, jFloatToRawIntBits, (((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(f10)) & 4294967295L), (((long) Float.floatToRawIntBits(f11)) << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L), new gdg(ph4Var.y0(2.0f), 0.0f, 0, 0, null, 30), 0.0f, 224);
                                    }
                                    fY1 = f9;
                                    fY0 = f10;
                                    i24 = i25;
                                    yv1Var2 = yv1Var3;
                                }
                                return woi.a;
                            }
                        };
                        uu5Var2 = uu5Var;
                        uu5Var2.t0(objT3);
                    }
                    bn1.a(sr9VarA2, (gt5) objT3, uu5Var2, 0);
                    uu5Var2.r(true);
                    f4 = f5;
                    ea8Var3 = ea8Var6;
                    z5 = z6;
                    et5Var2 = et5Var5;
                    sr9Var3 = sr9Var6;
                } else {
                    uu5Var2.b0();
                    et5Var2 = et5Var;
                    ea8Var3 = ea8Var2;
                    f4 = f3;
                    sr9Var3 = sr9Var2;
                    z5 = z3;
                }
                f0dVarW = uu5Var2.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: j7g
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            o7g.u(yv1Var, iArr, t8gVar, z, f4, sr9Var3, z5, ea8Var3, et5Var2, (uu5) obj, nal.K(i2 | 1), i3);
                            return woi.a;
                        }
                    };
                }
            }
            i17 |= 196608;
            sr9Var2 = sr9Var;
            i6 = i3 & 64;
            if (i6 != 0) {
                if ((1572864 & i2) == 0) {
                    z3 = z2;
                    if (uu5Var2.h(z3)) {
                        i7 = 1048576;
                    } else {
                        i7 = 524288;
                    }
                    i17 |= i7;
                }
                i8 = i3 & 128;
                if (i8 != 0) {
                    i10 = i17 | 12582912;
                    ea8Var2 = ea8Var;
                } else {
                    ea8Var2 = ea8Var;
                    if (uu5Var2.i(ea8Var2)) {
                        i9 = 8388608;
                    } else {
                        i9 = 4194304;
                    }
                    i10 = i17 | i9;
                }
                i11 = i3 & 256;
                if (i11 != 0) {
                    i13 = i10 | 100663296;
                } else {
                    if (uu5Var2.i(et5Var)) {
                        i12 = 67108864;
                    } else {
                        i12 = 33554432;
                    }
                    i13 = i10 | i12;
                }
                if ((i13 & 38347923) != 38347922) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (uu5Var2.Y(i13 & 1, z4)) {
                    if (i18 != 0) {
                        f3 = 15.0f;
                    }
                    pr9Var = pr9.q;
                    if (i4 != 0) {
                        sr9Var4 = pr9Var;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if (i6 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                    if (i8 != 0) {
                        ea8Var2 = null;
                    }
                    if (i11 != 0) {
                        et5Var3 = null;
                    } else {
                        et5Var3 = et5Var;
                    }
                    zN = h9g.n(uu5Var2);
                    i14 = i13 & 14;
                    if (i14 == 4) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    zH = z7 | uu5Var2.h(zN);
                    objT = uu5Var2.T();
                    jy1Var = a13.a;
                    if (zH) {
                        int i112 = yv1Var.b;
                        if (zN) {
                            textStyle = TextStyle.SHORT_STANDALONE;
                        } else {
                            textStyle = TextStyle.FULL_STANDALONE;
                        }
                        objT = x7g.a(x7g.k(i112, textStyle));
                        uu5Var2.t0(objT);
                    } else {
                        int i113 = yv1Var.b;
                        if (zN) {
                            textStyle = TextStyle.SHORT_STANDALONE;
                        } else {
                            textStyle = TextStyle.FULL_STANDALONE;
                        }
                        objT = x7g.a(x7g.k(i113, textStyle));
                        uu5Var2.t0(objT);
                    }
                    str = (String) objT;
                    int i24 = yv1Var.c;
                    int i25 = yv1Var.a;
                    int iB3 = ((((k0) yv1Var.d).b() + i24) + 6) / 7;
                    float f8 = (7.0f * f3) + 0.0f + 18.0f + 0.0f;
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(str);
                    i15 = i13;
                    sb3.append(" ");
                    sb3.append(i25);
                    string = sb3.toString();
                    if (cf4.b(f3, 36.0f) >= 0) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (ea8Var2 == null) {
                        numValueOf = null;
                    } else {
                        if (!z8) {
                            ea8Var4 = null;
                        } else {
                            ea8Var4 = null;
                        }
                        if (ea8Var4 != null) {
                            numValueOf = Integer.valueOf(ea8Var4.q.getDayOfMonth() - 1);
                        } else {
                            numValueOf = null;
                        }
                    }
                    ea8 ea8Var7 = ea8Var2;
                    c5hVarS = zsk.S(0, 1, uu5Var2);
                    num = numValueOf;
                    j2 = akd.n(uu5Var2).s;
                    j3 = akd.n(uu5Var2).q;
                    z9 = z8;
                    j4 = akd.n(uu5Var2).p;
                    t5hVarA = t5h.a(akd.o(uu5Var2).o, 0L, 0L, po5.z, null, 0L, null, 0L, null, null, 0, 16777211);
                    sr9 sr9VarT3 = ttf.t(sr9Var4, f8);
                    if (et5Var3 != null) {
                        sr9VarQ = ayc.q(b3.g(8.0f, 8.0f, 8.0f, 8.0f, pr9Var), false, string, null, et5Var3, 13);
                    } else {
                        sr9VarQ = pr9Var;
                    }
                    et5 et5Var6 = et5Var3;
                    sr9 sr9VarK3 = sr9VarT3.K(sr9VarQ);
                    sr9 sr9Var7 = sr9Var4;
                    bo2 bo2VarA3 = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
                    int iHashCode3 = Long.hashCode(uu5Var2.U);
                    scb scbVarM3 = uu5Var2.m();
                    sr9 sr9VarF2 = v7h.f0(uu5Var2, sr9VarK3);
                    u03.d.getClass();
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(ci7.l0);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(akd.y, uu5Var2, bo2VarA3);
                    tl8.P(akd.x, uu5Var2, scbVarM3);
                    tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode3));
                    tl8.K(uu5Var2);
                    tl8.P(akd.w, uu5Var2, sr9VarF2);
                    if (z6) {
                        uu5Var2.i0(1593797336);
                        if (z) {
                            str2 = string;
                        } else {
                            str2 = str;
                        }
                        i16 = i14;
                        r4h.b(str2, leg.J0(pr9Var, 0.0f, 0.0f, 0.0f, 8.0f, 7), akd.n(uu5Var2).q, null, 0L, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, akd.o(uu5Var2).m, uu5Var2, 0, 27648, 106488);
                        z10 = false;
                        uu5Var2.r(false);
                    } else {
                        i16 = i14;
                        z10 = false;
                        uu5Var2.i0(1594129191);
                        uu5Var2.r(false);
                    }
                    if (z9) {
                        uu5Var2.i0(882708270);
                        I(f3, (i15 >> 12) & 14, uu5Var2);
                    } else {
                        uu5Var2.i0(1594170855);
                    }
                    uu5Var2.r(z10);
                    j5 = t8gVar.h;
                    j6 = t8gVar.g;
                    j7 = t8gVar.c;
                    j8 = akd.n(uu5Var2).q;
                    sr9 sr9VarQ4 = ttf.q(pr9Var, f8, (3.0f * (iB3 - 1)) + 0.0f + (iB3 * f3) + 0.0f + 0.0f);
                    objT2 = uu5Var2.T();
                    if (objT2 == jy1Var) {
                        objT2 = new k0g((byte) 14);
                        uu5Var2.t0(objT2);
                    }
                    sr9 sr9VarA3 = a8e.a(sr9VarQ4, (gt5) objT2);
                    if ((i15 & 57344) == 16384) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (i16 == 4) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    zF = z11 | z12 | uu5Var2.f(j5) | uu5Var2.f(j6) | uu5Var2.f(j3) | uu5Var2.f(j7) | uu5Var2.i(iArr) | uu5Var2.h(z9) | uu5Var2.g(c5hVarS) | uu5Var2.f(j2) | uu5Var2.f(j4) | uu5Var2.g(t5hVarA) | uu5Var2.g(num) | uu5Var2.f(j8);
                    objT3 = uu5Var2.T();
                    if (zF) {
                        f5 = f3;
                        objT3 = new gt5() { // from class: i7g
                            @Override // defpackage.gt5
                            public final Object j(Object obj) {
                                ph4 ph4Var = (ph4) obj;
                                ph4Var.getClass();
                                float fY0 = ph4Var.y0(f5);
                                float fY1 = ph4Var.y0(3.0f);
                                yv1 yv1Var2 = yv1Var;
                                int i26 = 0;
                                for (Object obj2 : yv1Var2.d) {
                                    int i27 = i26 + 1;
                                    if (i26 < 0) {
                                        bn1.b0();
                                        throw null;
                                    }
                                    lu3 lu3Var = (lu3) obj2;
                                    int i28 = yv1Var2.c + i26;
                                    float f9 = fY0 + fY1;
                                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((i28 % 7) * f9)) << 32) | (((long) Float.floatToRawIntBits((i28 / 7) * f9)) & 4294967295L);
                                    yv1 yv1Var3 = yv1Var2;
                                    int i29 = i26;
                                    float f10 = fY1;
                                    o7g.Z(ph4Var, lu3Var, jFloatToRawIntBits, fY0, j5, j6, j3, j7, o7g.a[zsk.u(iArr[i26], 1, 4) - 1]);
                                    float f11 = fY0;
                                    if (z9) {
                                        String strValueOf = String.valueOf(i27);
                                        long jB0 = ph4Var.b0(f11 * 0.36f);
                                        int iOrdinal = lu3Var.ordinal();
                                        u4h u4hVarA = c5h.a(c5hVarS, strValueOf, t5h.a(t5hVarA, iOrdinal != 0 ? iOrdinal != 3 ? -4294967296L : j4 : j2, jB0, null, null, 0L, null, 0L, null, null, 0, 16777212), false, 0, 0L, null, null, 2044);
                                        long j9 = u4hVarA.c;
                                        nal.k(ph4Var, u4hVarA, 0L, rma.i(jFloatToRawIntBits, (((long) Float.floatToRawIntBits((f11 - ((int) (j9 >> 32))) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits((f11 - ((int) (j9 & 4294967295L))) / 2.0f)) & 4294967295L)), 0.0f, null, 250);
                                    }
                                    Integer num2 = num;
                                    if (num2 != null && i29 == num2.intValue()) {
                                        float f12 = f11 * 0.28f;
                                        ph4.H(ph4Var, j8, jFloatToRawIntBits, (((long) Float.floatToRawIntBits(f11)) << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L), (((long) Float.floatToRawIntBits(f12)) << 32) | (((long) Float.floatToRawIntBits(f12)) & 4294967295L), new gdg(ph4Var.y0(2.0f), 0.0f, 0, 0, null, 30), 0.0f, 224);
                                    }
                                    fY1 = f10;
                                    fY0 = f11;
                                    i26 = i27;
                                    yv1Var2 = yv1Var3;
                                }
                                return woi.a;
                            }
                        };
                        uu5Var2 = uu5Var;
                        uu5Var2.t0(objT3);
                    } else {
                        f5 = f3;
                        objT3 = new gt5() { // from class: i7g
                            @Override // defpackage.gt5
                            public final Object j(Object obj) {
                                ph4 ph4Var = (ph4) obj;
                                ph4Var.getClass();
                                float fY0 = ph4Var.y0(f5);
                                float fY1 = ph4Var.y0(3.0f);
                                yv1 yv1Var2 = yv1Var;
                                int i26 = 0;
                                for (Object obj2 : yv1Var2.d) {
                                    int i27 = i26 + 1;
                                    if (i26 < 0) {
                                        bn1.b0();
                                        throw null;
                                    }
                                    lu3 lu3Var = (lu3) obj2;
                                    int i28 = yv1Var2.c + i26;
                                    float f9 = fY0 + fY1;
                                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((i28 % 7) * f9)) << 32) | (((long) Float.floatToRawIntBits((i28 / 7) * f9)) & 4294967295L);
                                    yv1 yv1Var3 = yv1Var2;
                                    int i29 = i26;
                                    float f10 = fY1;
                                    o7g.Z(ph4Var, lu3Var, jFloatToRawIntBits, fY0, j5, j6, j3, j7, o7g.a[zsk.u(iArr[i26], 1, 4) - 1]);
                                    float f11 = fY0;
                                    if (z9) {
                                        String strValueOf = String.valueOf(i27);
                                        long jB0 = ph4Var.b0(f11 * 0.36f);
                                        int iOrdinal = lu3Var.ordinal();
                                        u4h u4hVarA = c5h.a(c5hVarS, strValueOf, t5h.a(t5hVarA, iOrdinal != 0 ? iOrdinal != 3 ? -4294967296L : j4 : j2, jB0, null, null, 0L, null, 0L, null, null, 0, 16777212), false, 0, 0L, null, null, 2044);
                                        long j9 = u4hVarA.c;
                                        nal.k(ph4Var, u4hVarA, 0L, rma.i(jFloatToRawIntBits, (((long) Float.floatToRawIntBits((f11 - ((int) (j9 >> 32))) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits((f11 - ((int) (j9 & 4294967295L))) / 2.0f)) & 4294967295L)), 0.0f, null, 250);
                                    }
                                    Integer num2 = num;
                                    if (num2 != null && i29 == num2.intValue()) {
                                        float f12 = f11 * 0.28f;
                                        ph4.H(ph4Var, j8, jFloatToRawIntBits, (((long) Float.floatToRawIntBits(f11)) << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L), (((long) Float.floatToRawIntBits(f12)) << 32) | (((long) Float.floatToRawIntBits(f12)) & 4294967295L), new gdg(ph4Var.y0(2.0f), 0.0f, 0, 0, null, 30), 0.0f, 224);
                                    }
                                    fY1 = f10;
                                    fY0 = f11;
                                    i26 = i27;
                                    yv1Var2 = yv1Var3;
                                }
                                return woi.a;
                            }
                        };
                        uu5Var2 = uu5Var;
                        uu5Var2.t0(objT3);
                    }
                    bn1.a(sr9VarA3, (gt5) objT3, uu5Var2, 0);
                    uu5Var2.r(true);
                    f4 = f5;
                    ea8Var3 = ea8Var7;
                    z5 = z6;
                    et5Var2 = et5Var6;
                    sr9Var3 = sr9Var7;
                } else {
                    uu5Var2.b0();
                    et5Var2 = et5Var;
                    ea8Var3 = ea8Var2;
                    f4 = f3;
                    sr9Var3 = sr9Var2;
                    z5 = z3;
                }
                f0dVarW = uu5Var2.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: j7g
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            o7g.u(yv1Var, iArr, t8gVar, z, f4, sr9Var3, z5, ea8Var3, et5Var2, (uu5) obj, nal.K(i2 | 1), i3);
                            return woi.a;
                        }
                    };
                }
            }
            i17 |= 1572864;
            z3 = z2;
            i8 = i3 & 128;
            if (i8 != 0) {
                i10 = i17 | 12582912;
                ea8Var2 = ea8Var;
            } else {
                ea8Var2 = ea8Var;
                if (uu5Var2.i(ea8Var2)) {
                    i9 = 8388608;
                } else {
                    i9 = 4194304;
                }
                i10 = i17 | i9;
            }
            i11 = i3 & 256;
            if (i11 != 0) {
                i13 = i10 | 100663296;
            } else {
                if (uu5Var2.i(et5Var)) {
                    i12 = 67108864;
                } else {
                    i12 = 33554432;
                }
                i13 = i10 | i12;
            }
            if ((i13 & 38347923) != 38347922) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (uu5Var2.Y(i13 & 1, z4)) {
                if (i18 != 0) {
                    f3 = 15.0f;
                }
                pr9Var = pr9.q;
                if (i4 != 0) {
                    sr9Var4 = pr9Var;
                } else {
                    sr9Var4 = sr9Var2;
                }
                if (i6 != 0) {
                    z6 = true;
                } else {
                    z6 = z3;
                }
                if (i8 != 0) {
                    ea8Var2 = null;
                }
                if (i11 != 0) {
                    et5Var3 = null;
                } else {
                    et5Var3 = et5Var;
                }
                zN = h9g.n(uu5Var2);
                i14 = i13 & 14;
                if (i14 == 4) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                zH = z7 | uu5Var2.h(zN);
                objT = uu5Var2.T();
                jy1Var = a13.a;
                if (zH) {
                    int i114 = yv1Var.b;
                    if (zN) {
                        textStyle = TextStyle.SHORT_STANDALONE;
                    } else {
                        textStyle = TextStyle.FULL_STANDALONE;
                    }
                    objT = x7g.a(x7g.k(i114, textStyle));
                    uu5Var2.t0(objT);
                } else {
                    int i115 = yv1Var.b;
                    if (zN) {
                        textStyle = TextStyle.SHORT_STANDALONE;
                    } else {
                        textStyle = TextStyle.FULL_STANDALONE;
                    }
                    objT = x7g.a(x7g.k(i115, textStyle));
                    uu5Var2.t0(objT);
                }
                str = (String) objT;
                int i26 = yv1Var.c;
                int i27 = yv1Var.a;
                int iB4 = ((((k0) yv1Var.d).b() + i26) + 6) / 7;
                float f9 = (7.0f * f3) + 0.0f + 18.0f + 0.0f;
                StringBuilder sb4 = new StringBuilder();
                sb4.append(str);
                i15 = i13;
                sb4.append(" ");
                sb4.append(i27);
                string = sb4.toString();
                if (cf4.b(f3, 36.0f) >= 0) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (ea8Var2 == null) {
                    numValueOf = null;
                } else {
                    if (!z8) {
                        ea8Var4 = null;
                    } else {
                        ea8Var4 = null;
                    }
                    if (ea8Var4 != null) {
                        numValueOf = Integer.valueOf(ea8Var4.q.getDayOfMonth() - 1);
                    } else {
                        numValueOf = null;
                    }
                }
                ea8 ea8Var8 = ea8Var2;
                c5hVarS = zsk.S(0, 1, uu5Var2);
                num = numValueOf;
                j2 = akd.n(uu5Var2).s;
                j3 = akd.n(uu5Var2).q;
                z9 = z8;
                j4 = akd.n(uu5Var2).p;
                t5hVarA = t5h.a(akd.o(uu5Var2).o, 0L, 0L, po5.z, null, 0L, null, 0L, null, null, 0, 16777211);
                sr9 sr9VarT4 = ttf.t(sr9Var4, f9);
                if (et5Var3 != null) {
                    sr9VarQ = ayc.q(b3.g(8.0f, 8.0f, 8.0f, 8.0f, pr9Var), false, string, null, et5Var3, 13);
                } else {
                    sr9VarQ = pr9Var;
                }
                et5 et5Var7 = et5Var3;
                sr9 sr9VarK4 = sr9VarT4.K(sr9VarQ);
                sr9 sr9Var8 = sr9Var4;
                bo2 bo2VarA4 = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
                int iHashCode4 = Long.hashCode(uu5Var2.U);
                scb scbVarM4 = uu5Var2.m();
                sr9 sr9VarF3 = v7h.f0(uu5Var2, sr9VarK4);
                u03.d.getClass();
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(ci7.l0);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(akd.y, uu5Var2, bo2VarA4);
                tl8.P(akd.x, uu5Var2, scbVarM4);
                tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode4));
                tl8.K(uu5Var2);
                tl8.P(akd.w, uu5Var2, sr9VarF3);
                if (z6) {
                    uu5Var2.i0(1593797336);
                    if (z) {
                        str2 = string;
                    } else {
                        str2 = str;
                    }
                    i16 = i14;
                    r4h.b(str2, leg.J0(pr9Var, 0.0f, 0.0f, 0.0f, 8.0f, 7), akd.n(uu5Var2).q, null, 0L, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, akd.o(uu5Var2).m, uu5Var2, 0, 27648, 106488);
                    z10 = false;
                    uu5Var2.r(false);
                } else {
                    i16 = i14;
                    z10 = false;
                    uu5Var2.i0(1594129191);
                    uu5Var2.r(false);
                }
                if (z9) {
                    uu5Var2.i0(882708270);
                    I(f3, (i15 >> 12) & 14, uu5Var2);
                } else {
                    uu5Var2.i0(1594170855);
                }
                uu5Var2.r(z10);
                j5 = t8gVar.h;
                j6 = t8gVar.g;
                j7 = t8gVar.c;
                j8 = akd.n(uu5Var2).q;
                sr9 sr9VarQ5 = ttf.q(pr9Var, f9, (3.0f * (iB4 - 1)) + 0.0f + (iB4 * f3) + 0.0f + 0.0f);
                objT2 = uu5Var2.T();
                if (objT2 == jy1Var) {
                    objT2 = new k0g((byte) 14);
                    uu5Var2.t0(objT2);
                }
                sr9 sr9VarA4 = a8e.a(sr9VarQ5, (gt5) objT2);
                if ((i15 & 57344) == 16384) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (i16 == 4) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                zF = z11 | z12 | uu5Var2.f(j5) | uu5Var2.f(j6) | uu5Var2.f(j3) | uu5Var2.f(j7) | uu5Var2.i(iArr) | uu5Var2.h(z9) | uu5Var2.g(c5hVarS) | uu5Var2.f(j2) | uu5Var2.f(j4) | uu5Var2.g(t5hVarA) | uu5Var2.g(num) | uu5Var2.f(j8);
                objT3 = uu5Var2.T();
                if (zF) {
                    f5 = f3;
                    objT3 = new gt5() { // from class: i7g
                        @Override // defpackage.gt5
                        public final Object j(Object obj) {
                            ph4 ph4Var = (ph4) obj;
                            ph4Var.getClass();
                            float fY0 = ph4Var.y0(f5);
                            float fY1 = ph4Var.y0(3.0f);
                            yv1 yv1Var2 = yv1Var;
                            int i28 = 0;
                            for (Object obj2 : yv1Var2.d) {
                                int i29 = i28 + 1;
                                if (i28 < 0) {
                                    bn1.b0();
                                    throw null;
                                }
                                lu3 lu3Var = (lu3) obj2;
                                int i210 = yv1Var2.c + i28;
                                float f10 = fY0 + fY1;
                                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((i210 % 7) * f10)) << 32) | (((long) Float.floatToRawIntBits((i210 / 7) * f10)) & 4294967295L);
                                yv1 yv1Var3 = yv1Var2;
                                int i211 = i28;
                                float f11 = fY1;
                                o7g.Z(ph4Var, lu3Var, jFloatToRawIntBits, fY0, j5, j6, j3, j7, o7g.a[zsk.u(iArr[i28], 1, 4) - 1]);
                                float f12 = fY0;
                                if (z9) {
                                    String strValueOf = String.valueOf(i29);
                                    long jB0 = ph4Var.b0(f12 * 0.36f);
                                    int iOrdinal = lu3Var.ordinal();
                                    u4h u4hVarA = c5h.a(c5hVarS, strValueOf, t5h.a(t5hVarA, iOrdinal != 0 ? iOrdinal != 3 ? -4294967296L : j4 : j2, jB0, null, null, 0L, null, 0L, null, null, 0, 16777212), false, 0, 0L, null, null, 2044);
                                    long j9 = u4hVarA.c;
                                    nal.k(ph4Var, u4hVarA, 0L, rma.i(jFloatToRawIntBits, (((long) Float.floatToRawIntBits((f12 - ((int) (j9 >> 32))) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits((f12 - ((int) (j9 & 4294967295L))) / 2.0f)) & 4294967295L)), 0.0f, null, 250);
                                }
                                Integer num2 = num;
                                if (num2 != null && i211 == num2.intValue()) {
                                    float f13 = f12 * 0.28f;
                                    ph4.H(ph4Var, j8, jFloatToRawIntBits, (((long) Float.floatToRawIntBits(f12)) << 32) | (((long) Float.floatToRawIntBits(f12)) & 4294967295L), (((long) Float.floatToRawIntBits(f13)) << 32) | (((long) Float.floatToRawIntBits(f13)) & 4294967295L), new gdg(ph4Var.y0(2.0f), 0.0f, 0, 0, null, 30), 0.0f, 224);
                                }
                                fY1 = f11;
                                fY0 = f12;
                                i28 = i29;
                                yv1Var2 = yv1Var3;
                            }
                            return woi.a;
                        }
                    };
                    uu5Var2 = uu5Var;
                    uu5Var2.t0(objT3);
                } else {
                    f5 = f3;
                    objT3 = new gt5() { // from class: i7g
                        @Override // defpackage.gt5
                        public final Object j(Object obj) {
                            ph4 ph4Var = (ph4) obj;
                            ph4Var.getClass();
                            float fY0 = ph4Var.y0(f5);
                            float fY1 = ph4Var.y0(3.0f);
                            yv1 yv1Var2 = yv1Var;
                            int i28 = 0;
                            for (Object obj2 : yv1Var2.d) {
                                int i29 = i28 + 1;
                                if (i28 < 0) {
                                    bn1.b0();
                                    throw null;
                                }
                                lu3 lu3Var = (lu3) obj2;
                                int i210 = yv1Var2.c + i28;
                                float f10 = fY0 + fY1;
                                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((i210 % 7) * f10)) << 32) | (((long) Float.floatToRawIntBits((i210 / 7) * f10)) & 4294967295L);
                                yv1 yv1Var3 = yv1Var2;
                                int i211 = i28;
                                float f11 = fY1;
                                o7g.Z(ph4Var, lu3Var, jFloatToRawIntBits, fY0, j5, j6, j3, j7, o7g.a[zsk.u(iArr[i28], 1, 4) - 1]);
                                float f12 = fY0;
                                if (z9) {
                                    String strValueOf = String.valueOf(i29);
                                    long jB0 = ph4Var.b0(f12 * 0.36f);
                                    int iOrdinal = lu3Var.ordinal();
                                    u4h u4hVarA = c5h.a(c5hVarS, strValueOf, t5h.a(t5hVarA, iOrdinal != 0 ? iOrdinal != 3 ? -4294967296L : j4 : j2, jB0, null, null, 0L, null, 0L, null, null, 0, 16777212), false, 0, 0L, null, null, 2044);
                                    long j9 = u4hVarA.c;
                                    nal.k(ph4Var, u4hVarA, 0L, rma.i(jFloatToRawIntBits, (((long) Float.floatToRawIntBits((f12 - ((int) (j9 >> 32))) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits((f12 - ((int) (j9 & 4294967295L))) / 2.0f)) & 4294967295L)), 0.0f, null, 250);
                                }
                                Integer num2 = num;
                                if (num2 != null && i211 == num2.intValue()) {
                                    float f13 = f12 * 0.28f;
                                    ph4.H(ph4Var, j8, jFloatToRawIntBits, (((long) Float.floatToRawIntBits(f12)) << 32) | (((long) Float.floatToRawIntBits(f12)) & 4294967295L), (((long) Float.floatToRawIntBits(f13)) << 32) | (((long) Float.floatToRawIntBits(f13)) & 4294967295L), new gdg(ph4Var.y0(2.0f), 0.0f, 0, 0, null, 30), 0.0f, 224);
                                }
                                fY1 = f11;
                                fY0 = f12;
                                i28 = i29;
                                yv1Var2 = yv1Var3;
                            }
                            return woi.a;
                        }
                    };
                    uu5Var2 = uu5Var;
                    uu5Var2.t0(objT3);
                }
                bn1.a(sr9VarA4, (gt5) objT3, uu5Var2, 0);
                uu5Var2.r(true);
                f4 = f5;
                ea8Var3 = ea8Var8;
                z5 = z6;
                et5Var2 = et5Var7;
                sr9Var3 = sr9Var8;
            } else {
                uu5Var2.b0();
                et5Var2 = et5Var;
                ea8Var3 = ea8Var2;
                f4 = f3;
                sr9Var3 = sr9Var2;
                z5 = z3;
            }
            f0dVarW = uu5Var2.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: j7g
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        o7g.u(yv1Var, iArr, t8gVar, z, f4, sr9Var3, z5, ea8Var3, et5Var2, (uu5) obj, nal.K(i2 | 1), i3);
                        return woi.a;
                    }
                };
            }
        }
        i17 |= 24576;
        f3 = f2;
        i4 = i3 & 32;
        if (i4 != 0) {
            if ((196608 & i2) == 0) {
                sr9Var2 = sr9Var;
                if (uu5Var2.g(sr9Var2)) {
                    i5 = 131072;
                } else {
                    i5 = 65536;
                }
                i17 |= i5;
            }
            i6 = i3 & 64;
            if (i6 != 0) {
                if ((1572864 & i2) == 0) {
                    z3 = z2;
                    if (uu5Var2.h(z3)) {
                        i7 = 1048576;
                    } else {
                        i7 = 524288;
                    }
                    i17 |= i7;
                }
                i8 = i3 & 128;
                if (i8 != 0) {
                    i10 = i17 | 12582912;
                    ea8Var2 = ea8Var;
                } else {
                    ea8Var2 = ea8Var;
                    if (uu5Var2.i(ea8Var2)) {
                        i9 = 8388608;
                    } else {
                        i9 = 4194304;
                    }
                    i10 = i17 | i9;
                }
                i11 = i3 & 256;
                if (i11 != 0) {
                    i13 = i10 | 100663296;
                } else {
                    if (uu5Var2.i(et5Var)) {
                        i12 = 67108864;
                    } else {
                        i12 = 33554432;
                    }
                    i13 = i10 | i12;
                }
                if ((i13 & 38347923) != 38347922) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (uu5Var2.Y(i13 & 1, z4)) {
                    if (i18 != 0) {
                        f3 = 15.0f;
                    }
                    pr9Var = pr9.q;
                    if (i4 != 0) {
                        sr9Var4 = pr9Var;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if (i6 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                    if (i8 != 0) {
                        ea8Var2 = null;
                    }
                    if (i11 != 0) {
                        et5Var3 = null;
                    } else {
                        et5Var3 = et5Var;
                    }
                    zN = h9g.n(uu5Var2);
                    i14 = i13 & 14;
                    if (i14 == 4) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    zH = z7 | uu5Var2.h(zN);
                    objT = uu5Var2.T();
                    jy1Var = a13.a;
                    if (zH) {
                        int i116 = yv1Var.b;
                        if (zN) {
                            textStyle = TextStyle.SHORT_STANDALONE;
                        } else {
                            textStyle = TextStyle.FULL_STANDALONE;
                        }
                        objT = x7g.a(x7g.k(i116, textStyle));
                        uu5Var2.t0(objT);
                    } else {
                        int i117 = yv1Var.b;
                        if (zN) {
                            textStyle = TextStyle.SHORT_STANDALONE;
                        } else {
                            textStyle = TextStyle.FULL_STANDALONE;
                        }
                        objT = x7g.a(x7g.k(i117, textStyle));
                        uu5Var2.t0(objT);
                    }
                    str = (String) objT;
                    int i28 = yv1Var.c;
                    int i29 = yv1Var.a;
                    int iB5 = ((((k0) yv1Var.d).b() + i28) + 6) / 7;
                    float f10 = (7.0f * f3) + 0.0f + 18.0f + 0.0f;
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append(str);
                    i15 = i13;
                    sb5.append(" ");
                    sb5.append(i29);
                    string = sb5.toString();
                    if (cf4.b(f3, 36.0f) >= 0) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (ea8Var2 == null) {
                        numValueOf = null;
                    } else {
                        if (!z8) {
                            ea8Var4 = null;
                        } else {
                            ea8Var4 = null;
                        }
                        if (ea8Var4 != null) {
                            numValueOf = Integer.valueOf(ea8Var4.q.getDayOfMonth() - 1);
                        } else {
                            numValueOf = null;
                        }
                    }
                    ea8 ea8Var9 = ea8Var2;
                    c5hVarS = zsk.S(0, 1, uu5Var2);
                    num = numValueOf;
                    j2 = akd.n(uu5Var2).s;
                    j3 = akd.n(uu5Var2).q;
                    z9 = z8;
                    j4 = akd.n(uu5Var2).p;
                    t5hVarA = t5h.a(akd.o(uu5Var2).o, 0L, 0L, po5.z, null, 0L, null, 0L, null, null, 0, 16777211);
                    sr9 sr9VarT5 = ttf.t(sr9Var4, f10);
                    if (et5Var3 != null) {
                        sr9VarQ = ayc.q(b3.g(8.0f, 8.0f, 8.0f, 8.0f, pr9Var), false, string, null, et5Var3, 13);
                    } else {
                        sr9VarQ = pr9Var;
                    }
                    et5 et5Var8 = et5Var3;
                    sr9 sr9VarK5 = sr9VarT5.K(sr9VarQ);
                    sr9 sr9Var9 = sr9Var4;
                    bo2 bo2VarA5 = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
                    int iHashCode5 = Long.hashCode(uu5Var2.U);
                    scb scbVarM5 = uu5Var2.m();
                    sr9 sr9VarF4 = v7h.f0(uu5Var2, sr9VarK5);
                    u03.d.getClass();
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(ci7.l0);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(akd.y, uu5Var2, bo2VarA5);
                    tl8.P(akd.x, uu5Var2, scbVarM5);
                    tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode5));
                    tl8.K(uu5Var2);
                    tl8.P(akd.w, uu5Var2, sr9VarF4);
                    if (z6) {
                        uu5Var2.i0(1593797336);
                        if (z) {
                            str2 = string;
                        } else {
                            str2 = str;
                        }
                        i16 = i14;
                        r4h.b(str2, leg.J0(pr9Var, 0.0f, 0.0f, 0.0f, 8.0f, 7), akd.n(uu5Var2).q, null, 0L, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, akd.o(uu5Var2).m, uu5Var2, 0, 27648, 106488);
                        z10 = false;
                        uu5Var2.r(false);
                    } else {
                        i16 = i14;
                        z10 = false;
                        uu5Var2.i0(1594129191);
                        uu5Var2.r(false);
                    }
                    if (z9) {
                        uu5Var2.i0(882708270);
                        I(f3, (i15 >> 12) & 14, uu5Var2);
                    } else {
                        uu5Var2.i0(1594170855);
                    }
                    uu5Var2.r(z10);
                    j5 = t8gVar.h;
                    j6 = t8gVar.g;
                    j7 = t8gVar.c;
                    j8 = akd.n(uu5Var2).q;
                    sr9 sr9VarQ6 = ttf.q(pr9Var, f10, (3.0f * (iB5 - 1)) + 0.0f + (iB5 * f3) + 0.0f + 0.0f);
                    objT2 = uu5Var2.T();
                    if (objT2 == jy1Var) {
                        objT2 = new k0g((byte) 14);
                        uu5Var2.t0(objT2);
                    }
                    sr9 sr9VarA5 = a8e.a(sr9VarQ6, (gt5) objT2);
                    if ((i15 & 57344) == 16384) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (i16 == 4) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    zF = z11 | z12 | uu5Var2.f(j5) | uu5Var2.f(j6) | uu5Var2.f(j3) | uu5Var2.f(j7) | uu5Var2.i(iArr) | uu5Var2.h(z9) | uu5Var2.g(c5hVarS) | uu5Var2.f(j2) | uu5Var2.f(j4) | uu5Var2.g(t5hVarA) | uu5Var2.g(num) | uu5Var2.f(j8);
                    objT3 = uu5Var2.T();
                    if (zF) {
                        f5 = f3;
                        objT3 = new gt5() { // from class: i7g
                            @Override // defpackage.gt5
                            public final Object j(Object obj) {
                                ph4 ph4Var = (ph4) obj;
                                ph4Var.getClass();
                                float fY0 = ph4Var.y0(f5);
                                float fY1 = ph4Var.y0(3.0f);
                                yv1 yv1Var2 = yv1Var;
                                int i210 = 0;
                                for (Object obj2 : yv1Var2.d) {
                                    int i211 = i210 + 1;
                                    if (i210 < 0) {
                                        bn1.b0();
                                        throw null;
                                    }
                                    lu3 lu3Var = (lu3) obj2;
                                    int i212 = yv1Var2.c + i210;
                                    float f11 = fY0 + fY1;
                                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((i212 % 7) * f11)) << 32) | (((long) Float.floatToRawIntBits((i212 / 7) * f11)) & 4294967295L);
                                    yv1 yv1Var3 = yv1Var2;
                                    int i213 = i210;
                                    float f12 = fY1;
                                    o7g.Z(ph4Var, lu3Var, jFloatToRawIntBits, fY0, j5, j6, j3, j7, o7g.a[zsk.u(iArr[i210], 1, 4) - 1]);
                                    float f13 = fY0;
                                    if (z9) {
                                        String strValueOf = String.valueOf(i211);
                                        long jB0 = ph4Var.b0(f13 * 0.36f);
                                        int iOrdinal = lu3Var.ordinal();
                                        u4h u4hVarA = c5h.a(c5hVarS, strValueOf, t5h.a(t5hVarA, iOrdinal != 0 ? iOrdinal != 3 ? -4294967296L : j4 : j2, jB0, null, null, 0L, null, 0L, null, null, 0, 16777212), false, 0, 0L, null, null, 2044);
                                        long j9 = u4hVarA.c;
                                        nal.k(ph4Var, u4hVarA, 0L, rma.i(jFloatToRawIntBits, (((long) Float.floatToRawIntBits((f13 - ((int) (j9 >> 32))) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits((f13 - ((int) (j9 & 4294967295L))) / 2.0f)) & 4294967295L)), 0.0f, null, 250);
                                    }
                                    Integer num2 = num;
                                    if (num2 != null && i213 == num2.intValue()) {
                                        float f14 = f13 * 0.28f;
                                        ph4.H(ph4Var, j8, jFloatToRawIntBits, (((long) Float.floatToRawIntBits(f13)) << 32) | (((long) Float.floatToRawIntBits(f13)) & 4294967295L), (((long) Float.floatToRawIntBits(f14)) << 32) | (((long) Float.floatToRawIntBits(f14)) & 4294967295L), new gdg(ph4Var.y0(2.0f), 0.0f, 0, 0, null, 30), 0.0f, 224);
                                    }
                                    fY1 = f12;
                                    fY0 = f13;
                                    i210 = i211;
                                    yv1Var2 = yv1Var3;
                                }
                                return woi.a;
                            }
                        };
                        uu5Var2 = uu5Var;
                        uu5Var2.t0(objT3);
                    } else {
                        f5 = f3;
                        objT3 = new gt5() { // from class: i7g
                            @Override // defpackage.gt5
                            public final Object j(Object obj) {
                                ph4 ph4Var = (ph4) obj;
                                ph4Var.getClass();
                                float fY0 = ph4Var.y0(f5);
                                float fY1 = ph4Var.y0(3.0f);
                                yv1 yv1Var2 = yv1Var;
                                int i210 = 0;
                                for (Object obj2 : yv1Var2.d) {
                                    int i211 = i210 + 1;
                                    if (i210 < 0) {
                                        bn1.b0();
                                        throw null;
                                    }
                                    lu3 lu3Var = (lu3) obj2;
                                    int i212 = yv1Var2.c + i210;
                                    float f11 = fY0 + fY1;
                                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((i212 % 7) * f11)) << 32) | (((long) Float.floatToRawIntBits((i212 / 7) * f11)) & 4294967295L);
                                    yv1 yv1Var3 = yv1Var2;
                                    int i213 = i210;
                                    float f12 = fY1;
                                    o7g.Z(ph4Var, lu3Var, jFloatToRawIntBits, fY0, j5, j6, j3, j7, o7g.a[zsk.u(iArr[i210], 1, 4) - 1]);
                                    float f13 = fY0;
                                    if (z9) {
                                        String strValueOf = String.valueOf(i211);
                                        long jB0 = ph4Var.b0(f13 * 0.36f);
                                        int iOrdinal = lu3Var.ordinal();
                                        u4h u4hVarA = c5h.a(c5hVarS, strValueOf, t5h.a(t5hVarA, iOrdinal != 0 ? iOrdinal != 3 ? -4294967296L : j4 : j2, jB0, null, null, 0L, null, 0L, null, null, 0, 16777212), false, 0, 0L, null, null, 2044);
                                        long j9 = u4hVarA.c;
                                        nal.k(ph4Var, u4hVarA, 0L, rma.i(jFloatToRawIntBits, (((long) Float.floatToRawIntBits((f13 - ((int) (j9 >> 32))) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits((f13 - ((int) (j9 & 4294967295L))) / 2.0f)) & 4294967295L)), 0.0f, null, 250);
                                    }
                                    Integer num2 = num;
                                    if (num2 != null && i213 == num2.intValue()) {
                                        float f14 = f13 * 0.28f;
                                        ph4.H(ph4Var, j8, jFloatToRawIntBits, (((long) Float.floatToRawIntBits(f13)) << 32) | (((long) Float.floatToRawIntBits(f13)) & 4294967295L), (((long) Float.floatToRawIntBits(f14)) << 32) | (((long) Float.floatToRawIntBits(f14)) & 4294967295L), new gdg(ph4Var.y0(2.0f), 0.0f, 0, 0, null, 30), 0.0f, 224);
                                    }
                                    fY1 = f12;
                                    fY0 = f13;
                                    i210 = i211;
                                    yv1Var2 = yv1Var3;
                                }
                                return woi.a;
                            }
                        };
                        uu5Var2 = uu5Var;
                        uu5Var2.t0(objT3);
                    }
                    bn1.a(sr9VarA5, (gt5) objT3, uu5Var2, 0);
                    uu5Var2.r(true);
                    f4 = f5;
                    ea8Var3 = ea8Var9;
                    z5 = z6;
                    et5Var2 = et5Var8;
                    sr9Var3 = sr9Var9;
                } else {
                    uu5Var2.b0();
                    et5Var2 = et5Var;
                    ea8Var3 = ea8Var2;
                    f4 = f3;
                    sr9Var3 = sr9Var2;
                    z5 = z3;
                }
                f0dVarW = uu5Var2.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: j7g
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            o7g.u(yv1Var, iArr, t8gVar, z, f4, sr9Var3, z5, ea8Var3, et5Var2, (uu5) obj, nal.K(i2 | 1), i3);
                            return woi.a;
                        }
                    };
                }
            }
            i17 |= 1572864;
            z3 = z2;
            i8 = i3 & 128;
            if (i8 != 0) {
                i10 = i17 | 12582912;
                ea8Var2 = ea8Var;
            } else {
                ea8Var2 = ea8Var;
                if (uu5Var2.i(ea8Var2)) {
                    i9 = 8388608;
                } else {
                    i9 = 4194304;
                }
                i10 = i17 | i9;
            }
            i11 = i3 & 256;
            if (i11 != 0) {
                i13 = i10 | 100663296;
            } else {
                if (uu5Var2.i(et5Var)) {
                    i12 = 67108864;
                } else {
                    i12 = 33554432;
                }
                i13 = i10 | i12;
            }
            if ((i13 & 38347923) != 38347922) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (uu5Var2.Y(i13 & 1, z4)) {
                if (i18 != 0) {
                    f3 = 15.0f;
                }
                pr9Var = pr9.q;
                if (i4 != 0) {
                    sr9Var4 = pr9Var;
                } else {
                    sr9Var4 = sr9Var2;
                }
                if (i6 != 0) {
                    z6 = true;
                } else {
                    z6 = z3;
                }
                if (i8 != 0) {
                    ea8Var2 = null;
                }
                if (i11 != 0) {
                    et5Var3 = null;
                } else {
                    et5Var3 = et5Var;
                }
                zN = h9g.n(uu5Var2);
                i14 = i13 & 14;
                if (i14 == 4) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                zH = z7 | uu5Var2.h(zN);
                objT = uu5Var2.T();
                jy1Var = a13.a;
                if (zH) {
                    int i118 = yv1Var.b;
                    if (zN) {
                        textStyle = TextStyle.SHORT_STANDALONE;
                    } else {
                        textStyle = TextStyle.FULL_STANDALONE;
                    }
                    objT = x7g.a(x7g.k(i118, textStyle));
                    uu5Var2.t0(objT);
                } else {
                    int i119 = yv1Var.b;
                    if (zN) {
                        textStyle = TextStyle.SHORT_STANDALONE;
                    } else {
                        textStyle = TextStyle.FULL_STANDALONE;
                    }
                    objT = x7g.a(x7g.k(i119, textStyle));
                    uu5Var2.t0(objT);
                }
                str = (String) objT;
                int i210 = yv1Var.c;
                int i211 = yv1Var.a;
                int iB6 = ((((k0) yv1Var.d).b() + i210) + 6) / 7;
                float f11 = (7.0f * f3) + 0.0f + 18.0f + 0.0f;
                StringBuilder sb6 = new StringBuilder();
                sb6.append(str);
                i15 = i13;
                sb6.append(" ");
                sb6.append(i211);
                string = sb6.toString();
                if (cf4.b(f3, 36.0f) >= 0) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (ea8Var2 == null) {
                    numValueOf = null;
                } else {
                    if (!z8) {
                        ea8Var4 = null;
                    } else {
                        ea8Var4 = null;
                    }
                    if (ea8Var4 != null) {
                        numValueOf = Integer.valueOf(ea8Var4.q.getDayOfMonth() - 1);
                    } else {
                        numValueOf = null;
                    }
                }
                ea8 ea8Var10 = ea8Var2;
                c5hVarS = zsk.S(0, 1, uu5Var2);
                num = numValueOf;
                j2 = akd.n(uu5Var2).s;
                j3 = akd.n(uu5Var2).q;
                z9 = z8;
                j4 = akd.n(uu5Var2).p;
                t5hVarA = t5h.a(akd.o(uu5Var2).o, 0L, 0L, po5.z, null, 0L, null, 0L, null, null, 0, 16777211);
                sr9 sr9VarT6 = ttf.t(sr9Var4, f11);
                if (et5Var3 != null) {
                    sr9VarQ = ayc.q(b3.g(8.0f, 8.0f, 8.0f, 8.0f, pr9Var), false, string, null, et5Var3, 13);
                } else {
                    sr9VarQ = pr9Var;
                }
                et5 et5Var9 = et5Var3;
                sr9 sr9VarK6 = sr9VarT6.K(sr9VarQ);
                sr9 sr9Var10 = sr9Var4;
                bo2 bo2VarA6 = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
                int iHashCode6 = Long.hashCode(uu5Var2.U);
                scb scbVarM6 = uu5Var2.m();
                sr9 sr9VarF5 = v7h.f0(uu5Var2, sr9VarK6);
                u03.d.getClass();
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(ci7.l0);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(akd.y, uu5Var2, bo2VarA6);
                tl8.P(akd.x, uu5Var2, scbVarM6);
                tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode6));
                tl8.K(uu5Var2);
                tl8.P(akd.w, uu5Var2, sr9VarF5);
                if (z6) {
                    uu5Var2.i0(1593797336);
                    if (z) {
                        str2 = string;
                    } else {
                        str2 = str;
                    }
                    i16 = i14;
                    r4h.b(str2, leg.J0(pr9Var, 0.0f, 0.0f, 0.0f, 8.0f, 7), akd.n(uu5Var2).q, null, 0L, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, akd.o(uu5Var2).m, uu5Var2, 0, 27648, 106488);
                    z10 = false;
                    uu5Var2.r(false);
                } else {
                    i16 = i14;
                    z10 = false;
                    uu5Var2.i0(1594129191);
                    uu5Var2.r(false);
                }
                if (z9) {
                    uu5Var2.i0(882708270);
                    I(f3, (i15 >> 12) & 14, uu5Var2);
                } else {
                    uu5Var2.i0(1594170855);
                }
                uu5Var2.r(z10);
                j5 = t8gVar.h;
                j6 = t8gVar.g;
                j7 = t8gVar.c;
                j8 = akd.n(uu5Var2).q;
                sr9 sr9VarQ7 = ttf.q(pr9Var, f11, (3.0f * (iB6 - 1)) + 0.0f + (iB6 * f3) + 0.0f + 0.0f);
                objT2 = uu5Var2.T();
                if (objT2 == jy1Var) {
                    objT2 = new k0g((byte) 14);
                    uu5Var2.t0(objT2);
                }
                sr9 sr9VarA6 = a8e.a(sr9VarQ7, (gt5) objT2);
                if ((i15 & 57344) == 16384) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (i16 == 4) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                zF = z11 | z12 | uu5Var2.f(j5) | uu5Var2.f(j6) | uu5Var2.f(j3) | uu5Var2.f(j7) | uu5Var2.i(iArr) | uu5Var2.h(z9) | uu5Var2.g(c5hVarS) | uu5Var2.f(j2) | uu5Var2.f(j4) | uu5Var2.g(t5hVarA) | uu5Var2.g(num) | uu5Var2.f(j8);
                objT3 = uu5Var2.T();
                if (zF) {
                    f5 = f3;
                    objT3 = new gt5() { // from class: i7g
                        @Override // defpackage.gt5
                        public final Object j(Object obj) {
                            ph4 ph4Var = (ph4) obj;
                            ph4Var.getClass();
                            float fY0 = ph4Var.y0(f5);
                            float fY1 = ph4Var.y0(3.0f);
                            yv1 yv1Var2 = yv1Var;
                            int i212 = 0;
                            for (Object obj2 : yv1Var2.d) {
                                int i213 = i212 + 1;
                                if (i212 < 0) {
                                    bn1.b0();
                                    throw null;
                                }
                                lu3 lu3Var = (lu3) obj2;
                                int i214 = yv1Var2.c + i212;
                                float f12 = fY0 + fY1;
                                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((i214 % 7) * f12)) << 32) | (((long) Float.floatToRawIntBits((i214 / 7) * f12)) & 4294967295L);
                                yv1 yv1Var3 = yv1Var2;
                                int i215 = i212;
                                float f13 = fY1;
                                o7g.Z(ph4Var, lu3Var, jFloatToRawIntBits, fY0, j5, j6, j3, j7, o7g.a[zsk.u(iArr[i212], 1, 4) - 1]);
                                float f14 = fY0;
                                if (z9) {
                                    String strValueOf = String.valueOf(i213);
                                    long jB0 = ph4Var.b0(f14 * 0.36f);
                                    int iOrdinal = lu3Var.ordinal();
                                    u4h u4hVarA = c5h.a(c5hVarS, strValueOf, t5h.a(t5hVarA, iOrdinal != 0 ? iOrdinal != 3 ? -4294967296L : j4 : j2, jB0, null, null, 0L, null, 0L, null, null, 0, 16777212), false, 0, 0L, null, null, 2044);
                                    long j9 = u4hVarA.c;
                                    nal.k(ph4Var, u4hVarA, 0L, rma.i(jFloatToRawIntBits, (((long) Float.floatToRawIntBits((f14 - ((int) (j9 >> 32))) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits((f14 - ((int) (j9 & 4294967295L))) / 2.0f)) & 4294967295L)), 0.0f, null, 250);
                                }
                                Integer num2 = num;
                                if (num2 != null && i215 == num2.intValue()) {
                                    float f15 = f14 * 0.28f;
                                    ph4.H(ph4Var, j8, jFloatToRawIntBits, (((long) Float.floatToRawIntBits(f14)) << 32) | (((long) Float.floatToRawIntBits(f14)) & 4294967295L), (((long) Float.floatToRawIntBits(f15)) << 32) | (((long) Float.floatToRawIntBits(f15)) & 4294967295L), new gdg(ph4Var.y0(2.0f), 0.0f, 0, 0, null, 30), 0.0f, 224);
                                }
                                fY1 = f13;
                                fY0 = f14;
                                i212 = i213;
                                yv1Var2 = yv1Var3;
                            }
                            return woi.a;
                        }
                    };
                    uu5Var2 = uu5Var;
                    uu5Var2.t0(objT3);
                } else {
                    f5 = f3;
                    objT3 = new gt5() { // from class: i7g
                        @Override // defpackage.gt5
                        public final Object j(Object obj) {
                            ph4 ph4Var = (ph4) obj;
                            ph4Var.getClass();
                            float fY0 = ph4Var.y0(f5);
                            float fY1 = ph4Var.y0(3.0f);
                            yv1 yv1Var2 = yv1Var;
                            int i212 = 0;
                            for (Object obj2 : yv1Var2.d) {
                                int i213 = i212 + 1;
                                if (i212 < 0) {
                                    bn1.b0();
                                    throw null;
                                }
                                lu3 lu3Var = (lu3) obj2;
                                int i214 = yv1Var2.c + i212;
                                float f12 = fY0 + fY1;
                                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((i214 % 7) * f12)) << 32) | (((long) Float.floatToRawIntBits((i214 / 7) * f12)) & 4294967295L);
                                yv1 yv1Var3 = yv1Var2;
                                int i215 = i212;
                                float f13 = fY1;
                                o7g.Z(ph4Var, lu3Var, jFloatToRawIntBits, fY0, j5, j6, j3, j7, o7g.a[zsk.u(iArr[i212], 1, 4) - 1]);
                                float f14 = fY0;
                                if (z9) {
                                    String strValueOf = String.valueOf(i213);
                                    long jB0 = ph4Var.b0(f14 * 0.36f);
                                    int iOrdinal = lu3Var.ordinal();
                                    u4h u4hVarA = c5h.a(c5hVarS, strValueOf, t5h.a(t5hVarA, iOrdinal != 0 ? iOrdinal != 3 ? -4294967296L : j4 : j2, jB0, null, null, 0L, null, 0L, null, null, 0, 16777212), false, 0, 0L, null, null, 2044);
                                    long j9 = u4hVarA.c;
                                    nal.k(ph4Var, u4hVarA, 0L, rma.i(jFloatToRawIntBits, (((long) Float.floatToRawIntBits((f14 - ((int) (j9 >> 32))) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits((f14 - ((int) (j9 & 4294967295L))) / 2.0f)) & 4294967295L)), 0.0f, null, 250);
                                }
                                Integer num2 = num;
                                if (num2 != null && i215 == num2.intValue()) {
                                    float f15 = f14 * 0.28f;
                                    ph4.H(ph4Var, j8, jFloatToRawIntBits, (((long) Float.floatToRawIntBits(f14)) << 32) | (((long) Float.floatToRawIntBits(f14)) & 4294967295L), (((long) Float.floatToRawIntBits(f15)) << 32) | (((long) Float.floatToRawIntBits(f15)) & 4294967295L), new gdg(ph4Var.y0(2.0f), 0.0f, 0, 0, null, 30), 0.0f, 224);
                                }
                                fY1 = f13;
                                fY0 = f14;
                                i212 = i213;
                                yv1Var2 = yv1Var3;
                            }
                            return woi.a;
                        }
                    };
                    uu5Var2 = uu5Var;
                    uu5Var2.t0(objT3);
                }
                bn1.a(sr9VarA6, (gt5) objT3, uu5Var2, 0);
                uu5Var2.r(true);
                f4 = f5;
                ea8Var3 = ea8Var10;
                z5 = z6;
                et5Var2 = et5Var9;
                sr9Var3 = sr9Var10;
            } else {
                uu5Var2.b0();
                et5Var2 = et5Var;
                ea8Var3 = ea8Var2;
                f4 = f3;
                sr9Var3 = sr9Var2;
                z5 = z3;
            }
            f0dVarW = uu5Var2.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: j7g
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        o7g.u(yv1Var, iArr, t8gVar, z, f4, sr9Var3, z5, ea8Var3, et5Var2, (uu5) obj, nal.K(i2 | 1), i3);
                        return woi.a;
                    }
                };
            }
        }
        i17 |= 196608;
        sr9Var2 = sr9Var;
        i6 = i3 & 64;
        if (i6 != 0) {
            if ((1572864 & i2) == 0) {
                z3 = z2;
                if (uu5Var2.h(z3)) {
                    i7 = 1048576;
                } else {
                    i7 = 524288;
                }
                i17 |= i7;
            }
            i8 = i3 & 128;
            if (i8 != 0) {
                i10 = i17 | 12582912;
                ea8Var2 = ea8Var;
            } else {
                ea8Var2 = ea8Var;
                if (uu5Var2.i(ea8Var2)) {
                    i9 = 8388608;
                } else {
                    i9 = 4194304;
                }
                i10 = i17 | i9;
            }
            i11 = i3 & 256;
            if (i11 != 0) {
                i13 = i10 | 100663296;
            } else {
                if (uu5Var2.i(et5Var)) {
                    i12 = 67108864;
                } else {
                    i12 = 33554432;
                }
                i13 = i10 | i12;
            }
            if ((i13 & 38347923) != 38347922) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (uu5Var2.Y(i13 & 1, z4)) {
                if (i18 != 0) {
                    f3 = 15.0f;
                }
                pr9Var = pr9.q;
                if (i4 != 0) {
                    sr9Var4 = pr9Var;
                } else {
                    sr9Var4 = sr9Var2;
                }
                if (i6 != 0) {
                    z6 = true;
                } else {
                    z6 = z3;
                }
                if (i8 != 0) {
                    ea8Var2 = null;
                }
                if (i11 != 0) {
                    et5Var3 = null;
                } else {
                    et5Var3 = et5Var;
                }
                zN = h9g.n(uu5Var2);
                i14 = i13 & 14;
                if (i14 == 4) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                zH = z7 | uu5Var2.h(zN);
                objT = uu5Var2.T();
                jy1Var = a13.a;
                if (zH) {
                    int i1110 = yv1Var.b;
                    if (zN) {
                        textStyle = TextStyle.SHORT_STANDALONE;
                    } else {
                        textStyle = TextStyle.FULL_STANDALONE;
                    }
                    objT = x7g.a(x7g.k(i1110, textStyle));
                    uu5Var2.t0(objT);
                } else {
                    int i1111 = yv1Var.b;
                    if (zN) {
                        textStyle = TextStyle.SHORT_STANDALONE;
                    } else {
                        textStyle = TextStyle.FULL_STANDALONE;
                    }
                    objT = x7g.a(x7g.k(i1111, textStyle));
                    uu5Var2.t0(objT);
                }
                str = (String) objT;
                int i212 = yv1Var.c;
                int i213 = yv1Var.a;
                int iB7 = ((((k0) yv1Var.d).b() + i212) + 6) / 7;
                float f12 = (7.0f * f3) + 0.0f + 18.0f + 0.0f;
                StringBuilder sb7 = new StringBuilder();
                sb7.append(str);
                i15 = i13;
                sb7.append(" ");
                sb7.append(i213);
                string = sb7.toString();
                if (cf4.b(f3, 36.0f) >= 0) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (ea8Var2 == null) {
                    numValueOf = null;
                } else {
                    if (!z8) {
                        ea8Var4 = null;
                    } else {
                        ea8Var4 = null;
                    }
                    if (ea8Var4 != null) {
                        numValueOf = Integer.valueOf(ea8Var4.q.getDayOfMonth() - 1);
                    } else {
                        numValueOf = null;
                    }
                }
                ea8 ea8Var11 = ea8Var2;
                c5hVarS = zsk.S(0, 1, uu5Var2);
                num = numValueOf;
                j2 = akd.n(uu5Var2).s;
                j3 = akd.n(uu5Var2).q;
                z9 = z8;
                j4 = akd.n(uu5Var2).p;
                t5hVarA = t5h.a(akd.o(uu5Var2).o, 0L, 0L, po5.z, null, 0L, null, 0L, null, null, 0, 16777211);
                sr9 sr9VarT7 = ttf.t(sr9Var4, f12);
                if (et5Var3 != null) {
                    sr9VarQ = ayc.q(b3.g(8.0f, 8.0f, 8.0f, 8.0f, pr9Var), false, string, null, et5Var3, 13);
                } else {
                    sr9VarQ = pr9Var;
                }
                et5 et5Var10 = et5Var3;
                sr9 sr9VarK7 = sr9VarT7.K(sr9VarQ);
                sr9 sr9Var11 = sr9Var4;
                bo2 bo2VarA7 = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
                int iHashCode7 = Long.hashCode(uu5Var2.U);
                scb scbVarM7 = uu5Var2.m();
                sr9 sr9VarF6 = v7h.f0(uu5Var2, sr9VarK7);
                u03.d.getClass();
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(ci7.l0);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(akd.y, uu5Var2, bo2VarA7);
                tl8.P(akd.x, uu5Var2, scbVarM7);
                tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode7));
                tl8.K(uu5Var2);
                tl8.P(akd.w, uu5Var2, sr9VarF6);
                if (z6) {
                    uu5Var2.i0(1593797336);
                    if (z) {
                        str2 = string;
                    } else {
                        str2 = str;
                    }
                    i16 = i14;
                    r4h.b(str2, leg.J0(pr9Var, 0.0f, 0.0f, 0.0f, 8.0f, 7), akd.n(uu5Var2).q, null, 0L, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, akd.o(uu5Var2).m, uu5Var2, 0, 27648, 106488);
                    z10 = false;
                    uu5Var2.r(false);
                } else {
                    i16 = i14;
                    z10 = false;
                    uu5Var2.i0(1594129191);
                    uu5Var2.r(false);
                }
                if (z9) {
                    uu5Var2.i0(882708270);
                    I(f3, (i15 >> 12) & 14, uu5Var2);
                } else {
                    uu5Var2.i0(1594170855);
                }
                uu5Var2.r(z10);
                j5 = t8gVar.h;
                j6 = t8gVar.g;
                j7 = t8gVar.c;
                j8 = akd.n(uu5Var2).q;
                sr9 sr9VarQ8 = ttf.q(pr9Var, f12, (3.0f * (iB7 - 1)) + 0.0f + (iB7 * f3) + 0.0f + 0.0f);
                objT2 = uu5Var2.T();
                if (objT2 == jy1Var) {
                    objT2 = new k0g((byte) 14);
                    uu5Var2.t0(objT2);
                }
                sr9 sr9VarA7 = a8e.a(sr9VarQ8, (gt5) objT2);
                if ((i15 & 57344) == 16384) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (i16 == 4) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                zF = z11 | z12 | uu5Var2.f(j5) | uu5Var2.f(j6) | uu5Var2.f(j3) | uu5Var2.f(j7) | uu5Var2.i(iArr) | uu5Var2.h(z9) | uu5Var2.g(c5hVarS) | uu5Var2.f(j2) | uu5Var2.f(j4) | uu5Var2.g(t5hVarA) | uu5Var2.g(num) | uu5Var2.f(j8);
                objT3 = uu5Var2.T();
                if (zF) {
                    f5 = f3;
                    objT3 = new gt5() { // from class: i7g
                        @Override // defpackage.gt5
                        public final Object j(Object obj) {
                            ph4 ph4Var = (ph4) obj;
                            ph4Var.getClass();
                            float fY0 = ph4Var.y0(f5);
                            float fY1 = ph4Var.y0(3.0f);
                            yv1 yv1Var2 = yv1Var;
                            int i214 = 0;
                            for (Object obj2 : yv1Var2.d) {
                                int i215 = i214 + 1;
                                if (i214 < 0) {
                                    bn1.b0();
                                    throw null;
                                }
                                lu3 lu3Var = (lu3) obj2;
                                int i216 = yv1Var2.c + i214;
                                float f13 = fY0 + fY1;
                                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((i216 % 7) * f13)) << 32) | (((long) Float.floatToRawIntBits((i216 / 7) * f13)) & 4294967295L);
                                yv1 yv1Var3 = yv1Var2;
                                int i217 = i214;
                                float f14 = fY1;
                                o7g.Z(ph4Var, lu3Var, jFloatToRawIntBits, fY0, j5, j6, j3, j7, o7g.a[zsk.u(iArr[i214], 1, 4) - 1]);
                                float f15 = fY0;
                                if (z9) {
                                    String strValueOf = String.valueOf(i215);
                                    long jB0 = ph4Var.b0(f15 * 0.36f);
                                    int iOrdinal = lu3Var.ordinal();
                                    u4h u4hVarA = c5h.a(c5hVarS, strValueOf, t5h.a(t5hVarA, iOrdinal != 0 ? iOrdinal != 3 ? -4294967296L : j4 : j2, jB0, null, null, 0L, null, 0L, null, null, 0, 16777212), false, 0, 0L, null, null, 2044);
                                    long j9 = u4hVarA.c;
                                    nal.k(ph4Var, u4hVarA, 0L, rma.i(jFloatToRawIntBits, (((long) Float.floatToRawIntBits((f15 - ((int) (j9 >> 32))) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits((f15 - ((int) (j9 & 4294967295L))) / 2.0f)) & 4294967295L)), 0.0f, null, 250);
                                }
                                Integer num2 = num;
                                if (num2 != null && i217 == num2.intValue()) {
                                    float f16 = f15 * 0.28f;
                                    ph4.H(ph4Var, j8, jFloatToRawIntBits, (((long) Float.floatToRawIntBits(f15)) << 32) | (((long) Float.floatToRawIntBits(f15)) & 4294967295L), (((long) Float.floatToRawIntBits(f16)) << 32) | (((long) Float.floatToRawIntBits(f16)) & 4294967295L), new gdg(ph4Var.y0(2.0f), 0.0f, 0, 0, null, 30), 0.0f, 224);
                                }
                                fY1 = f14;
                                fY0 = f15;
                                i214 = i215;
                                yv1Var2 = yv1Var3;
                            }
                            return woi.a;
                        }
                    };
                    uu5Var2 = uu5Var;
                    uu5Var2.t0(objT3);
                } else {
                    f5 = f3;
                    objT3 = new gt5() { // from class: i7g
                        @Override // defpackage.gt5
                        public final Object j(Object obj) {
                            ph4 ph4Var = (ph4) obj;
                            ph4Var.getClass();
                            float fY0 = ph4Var.y0(f5);
                            float fY1 = ph4Var.y0(3.0f);
                            yv1 yv1Var2 = yv1Var;
                            int i214 = 0;
                            for (Object obj2 : yv1Var2.d) {
                                int i215 = i214 + 1;
                                if (i214 < 0) {
                                    bn1.b0();
                                    throw null;
                                }
                                lu3 lu3Var = (lu3) obj2;
                                int i216 = yv1Var2.c + i214;
                                float f13 = fY0 + fY1;
                                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((i216 % 7) * f13)) << 32) | (((long) Float.floatToRawIntBits((i216 / 7) * f13)) & 4294967295L);
                                yv1 yv1Var3 = yv1Var2;
                                int i217 = i214;
                                float f14 = fY1;
                                o7g.Z(ph4Var, lu3Var, jFloatToRawIntBits, fY0, j5, j6, j3, j7, o7g.a[zsk.u(iArr[i214], 1, 4) - 1]);
                                float f15 = fY0;
                                if (z9) {
                                    String strValueOf = String.valueOf(i215);
                                    long jB0 = ph4Var.b0(f15 * 0.36f);
                                    int iOrdinal = lu3Var.ordinal();
                                    u4h u4hVarA = c5h.a(c5hVarS, strValueOf, t5h.a(t5hVarA, iOrdinal != 0 ? iOrdinal != 3 ? -4294967296L : j4 : j2, jB0, null, null, 0L, null, 0L, null, null, 0, 16777212), false, 0, 0L, null, null, 2044);
                                    long j9 = u4hVarA.c;
                                    nal.k(ph4Var, u4hVarA, 0L, rma.i(jFloatToRawIntBits, (((long) Float.floatToRawIntBits((f15 - ((int) (j9 >> 32))) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits((f15 - ((int) (j9 & 4294967295L))) / 2.0f)) & 4294967295L)), 0.0f, null, 250);
                                }
                                Integer num2 = num;
                                if (num2 != null && i217 == num2.intValue()) {
                                    float f16 = f15 * 0.28f;
                                    ph4.H(ph4Var, j8, jFloatToRawIntBits, (((long) Float.floatToRawIntBits(f15)) << 32) | (((long) Float.floatToRawIntBits(f15)) & 4294967295L), (((long) Float.floatToRawIntBits(f16)) << 32) | (((long) Float.floatToRawIntBits(f16)) & 4294967295L), new gdg(ph4Var.y0(2.0f), 0.0f, 0, 0, null, 30), 0.0f, 224);
                                }
                                fY1 = f14;
                                fY0 = f15;
                                i214 = i215;
                                yv1Var2 = yv1Var3;
                            }
                            return woi.a;
                        }
                    };
                    uu5Var2 = uu5Var;
                    uu5Var2.t0(objT3);
                }
                bn1.a(sr9VarA7, (gt5) objT3, uu5Var2, 0);
                uu5Var2.r(true);
                f4 = f5;
                ea8Var3 = ea8Var11;
                z5 = z6;
                et5Var2 = et5Var10;
                sr9Var3 = sr9Var11;
            } else {
                uu5Var2.b0();
                et5Var2 = et5Var;
                ea8Var3 = ea8Var2;
                f4 = f3;
                sr9Var3 = sr9Var2;
                z5 = z3;
            }
            f0dVarW = uu5Var2.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: j7g
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        o7g.u(yv1Var, iArr, t8gVar, z, f4, sr9Var3, z5, ea8Var3, et5Var2, (uu5) obj, nal.K(i2 | 1), i3);
                        return woi.a;
                    }
                };
            }
        }
        i17 |= 1572864;
        z3 = z2;
        i8 = i3 & 128;
        if (i8 != 0) {
            i10 = i17 | 12582912;
            ea8Var2 = ea8Var;
        } else {
            ea8Var2 = ea8Var;
            if (uu5Var2.i(ea8Var2)) {
                i9 = 8388608;
            } else {
                i9 = 4194304;
            }
            i10 = i17 | i9;
        }
        i11 = i3 & 256;
        if (i11 != 0) {
            i13 = i10 | 100663296;
        } else {
            if (uu5Var2.i(et5Var)) {
                i12 = 67108864;
            } else {
                i12 = 33554432;
            }
            i13 = i10 | i12;
        }
        if ((i13 & 38347923) != 38347922) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (uu5Var2.Y(i13 & 1, z4)) {
            if (i18 != 0) {
                f3 = 15.0f;
            }
            pr9Var = pr9.q;
            if (i4 != 0) {
                sr9Var4 = pr9Var;
            } else {
                sr9Var4 = sr9Var2;
            }
            if (i6 != 0) {
                z6 = true;
            } else {
                z6 = z3;
            }
            if (i8 != 0) {
                ea8Var2 = null;
            }
            if (i11 != 0) {
                et5Var3 = null;
            } else {
                et5Var3 = et5Var;
            }
            zN = h9g.n(uu5Var2);
            i14 = i13 & 14;
            if (i14 == 4) {
                z7 = true;
            } else {
                z7 = false;
            }
            zH = z7 | uu5Var2.h(zN);
            objT = uu5Var2.T();
            jy1Var = a13.a;
            if (zH) {
                int i1112 = yv1Var.b;
                if (zN) {
                    textStyle = TextStyle.SHORT_STANDALONE;
                } else {
                    textStyle = TextStyle.FULL_STANDALONE;
                }
                objT = x7g.a(x7g.k(i1112, textStyle));
                uu5Var2.t0(objT);
            } else {
                int i1113 = yv1Var.b;
                if (zN) {
                    textStyle = TextStyle.SHORT_STANDALONE;
                } else {
                    textStyle = TextStyle.FULL_STANDALONE;
                }
                objT = x7g.a(x7g.k(i1113, textStyle));
                uu5Var2.t0(objT);
            }
            str = (String) objT;
            int i214 = yv1Var.c;
            int i215 = yv1Var.a;
            int iB8 = ((((k0) yv1Var.d).b() + i214) + 6) / 7;
            float f13 = (7.0f * f3) + 0.0f + 18.0f + 0.0f;
            StringBuilder sb8 = new StringBuilder();
            sb8.append(str);
            i15 = i13;
            sb8.append(" ");
            sb8.append(i215);
            string = sb8.toString();
            if (cf4.b(f3, 36.0f) >= 0) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (ea8Var2 == null) {
                numValueOf = null;
            } else {
                if (!z8) {
                    ea8Var4 = null;
                } else {
                    ea8Var4 = null;
                }
                if (ea8Var4 != null) {
                    numValueOf = Integer.valueOf(ea8Var4.q.getDayOfMonth() - 1);
                } else {
                    numValueOf = null;
                }
            }
            ea8 ea8Var12 = ea8Var2;
            c5hVarS = zsk.S(0, 1, uu5Var2);
            num = numValueOf;
            j2 = akd.n(uu5Var2).s;
            j3 = akd.n(uu5Var2).q;
            z9 = z8;
            j4 = akd.n(uu5Var2).p;
            t5hVarA = t5h.a(akd.o(uu5Var2).o, 0L, 0L, po5.z, null, 0L, null, 0L, null, null, 0, 16777211);
            sr9 sr9VarT8 = ttf.t(sr9Var4, f13);
            if (et5Var3 != null) {
                sr9VarQ = ayc.q(b3.g(8.0f, 8.0f, 8.0f, 8.0f, pr9Var), false, string, null, et5Var3, 13);
            } else {
                sr9VarQ = pr9Var;
            }
            et5 et5Var11 = et5Var3;
            sr9 sr9VarK8 = sr9VarT8.K(sr9VarQ);
            sr9 sr9Var12 = sr9Var4;
            bo2 bo2VarA8 = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
            int iHashCode8 = Long.hashCode(uu5Var2.U);
            scb scbVarM8 = uu5Var2.m();
            sr9 sr9VarF7 = v7h.f0(uu5Var2, sr9VarK8);
            u03.d.getClass();
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(ci7.l0);
            } else {
                uu5Var2.w0();
            }
            tl8.P(akd.y, uu5Var2, bo2VarA8);
            tl8.P(akd.x, uu5Var2, scbVarM8);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode8));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF7);
            if (z6) {
                uu5Var2.i0(1593797336);
                if (z) {
                    str2 = string;
                } else {
                    str2 = str;
                }
                i16 = i14;
                r4h.b(str2, leg.J0(pr9Var, 0.0f, 0.0f, 0.0f, 8.0f, 7), akd.n(uu5Var2).q, null, 0L, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, akd.o(uu5Var2).m, uu5Var2, 0, 27648, 106488);
                z10 = false;
                uu5Var2.r(false);
            } else {
                i16 = i14;
                z10 = false;
                uu5Var2.i0(1594129191);
                uu5Var2.r(false);
            }
            if (z9) {
                uu5Var2.i0(882708270);
                I(f3, (i15 >> 12) & 14, uu5Var2);
            } else {
                uu5Var2.i0(1594170855);
            }
            uu5Var2.r(z10);
            j5 = t8gVar.h;
            j6 = t8gVar.g;
            j7 = t8gVar.c;
            j8 = akd.n(uu5Var2).q;
            sr9 sr9VarQ9 = ttf.q(pr9Var, f13, (3.0f * (iB8 - 1)) + 0.0f + (iB8 * f3) + 0.0f + 0.0f);
            objT2 = uu5Var2.T();
            if (objT2 == jy1Var) {
                objT2 = new k0g((byte) 14);
                uu5Var2.t0(objT2);
            }
            sr9 sr9VarA8 = a8e.a(sr9VarQ9, (gt5) objT2);
            if ((i15 & 57344) == 16384) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (i16 == 4) {
                z12 = true;
            } else {
                z12 = false;
            }
            zF = z11 | z12 | uu5Var2.f(j5) | uu5Var2.f(j6) | uu5Var2.f(j3) | uu5Var2.f(j7) | uu5Var2.i(iArr) | uu5Var2.h(z9) | uu5Var2.g(c5hVarS) | uu5Var2.f(j2) | uu5Var2.f(j4) | uu5Var2.g(t5hVarA) | uu5Var2.g(num) | uu5Var2.f(j8);
            objT3 = uu5Var2.T();
            if (zF) {
                f5 = f3;
                objT3 = new gt5() { // from class: i7g
                    @Override // defpackage.gt5
                    public final Object j(Object obj) {
                        ph4 ph4Var = (ph4) obj;
                        ph4Var.getClass();
                        float fY0 = ph4Var.y0(f5);
                        float fY1 = ph4Var.y0(3.0f);
                        yv1 yv1Var2 = yv1Var;
                        int i216 = 0;
                        for (Object obj2 : yv1Var2.d) {
                            int i217 = i216 + 1;
                            if (i216 < 0) {
                                bn1.b0();
                                throw null;
                            }
                            lu3 lu3Var = (lu3) obj2;
                            int i218 = yv1Var2.c + i216;
                            float f14 = fY0 + fY1;
                            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((i218 % 7) * f14)) << 32) | (((long) Float.floatToRawIntBits((i218 / 7) * f14)) & 4294967295L);
                            yv1 yv1Var3 = yv1Var2;
                            int i219 = i216;
                            float f15 = fY1;
                            o7g.Z(ph4Var, lu3Var, jFloatToRawIntBits, fY0, j5, j6, j3, j7, o7g.a[zsk.u(iArr[i216], 1, 4) - 1]);
                            float f16 = fY0;
                            if (z9) {
                                String strValueOf = String.valueOf(i217);
                                long jB0 = ph4Var.b0(f16 * 0.36f);
                                int iOrdinal = lu3Var.ordinal();
                                u4h u4hVarA = c5h.a(c5hVarS, strValueOf, t5h.a(t5hVarA, iOrdinal != 0 ? iOrdinal != 3 ? -4294967296L : j4 : j2, jB0, null, null, 0L, null, 0L, null, null, 0, 16777212), false, 0, 0L, null, null, 2044);
                                long j9 = u4hVarA.c;
                                nal.k(ph4Var, u4hVarA, 0L, rma.i(jFloatToRawIntBits, (((long) Float.floatToRawIntBits((f16 - ((int) (j9 >> 32))) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits((f16 - ((int) (j9 & 4294967295L))) / 2.0f)) & 4294967295L)), 0.0f, null, 250);
                            }
                            Integer num2 = num;
                            if (num2 != null && i219 == num2.intValue()) {
                                float f17 = f16 * 0.28f;
                                ph4.H(ph4Var, j8, jFloatToRawIntBits, (((long) Float.floatToRawIntBits(f16)) << 32) | (((long) Float.floatToRawIntBits(f16)) & 4294967295L), (((long) Float.floatToRawIntBits(f17)) << 32) | (((long) Float.floatToRawIntBits(f17)) & 4294967295L), new gdg(ph4Var.y0(2.0f), 0.0f, 0, 0, null, 30), 0.0f, 224);
                            }
                            fY1 = f15;
                            fY0 = f16;
                            i216 = i217;
                            yv1Var2 = yv1Var3;
                        }
                        return woi.a;
                    }
                };
                uu5Var2 = uu5Var;
                uu5Var2.t0(objT3);
            } else {
                f5 = f3;
                objT3 = new gt5() { // from class: i7g
                    @Override // defpackage.gt5
                    public final Object j(Object obj) {
                        ph4 ph4Var = (ph4) obj;
                        ph4Var.getClass();
                        float fY0 = ph4Var.y0(f5);
                        float fY1 = ph4Var.y0(3.0f);
                        yv1 yv1Var2 = yv1Var;
                        int i216 = 0;
                        for (Object obj2 : yv1Var2.d) {
                            int i217 = i216 + 1;
                            if (i216 < 0) {
                                bn1.b0();
                                throw null;
                            }
                            lu3 lu3Var = (lu3) obj2;
                            int i218 = yv1Var2.c + i216;
                            float f14 = fY0 + fY1;
                            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((i218 % 7) * f14)) << 32) | (((long) Float.floatToRawIntBits((i218 / 7) * f14)) & 4294967295L);
                            yv1 yv1Var3 = yv1Var2;
                            int i219 = i216;
                            float f15 = fY1;
                            o7g.Z(ph4Var, lu3Var, jFloatToRawIntBits, fY0, j5, j6, j3, j7, o7g.a[zsk.u(iArr[i216], 1, 4) - 1]);
                            float f16 = fY0;
                            if (z9) {
                                String strValueOf = String.valueOf(i217);
                                long jB0 = ph4Var.b0(f16 * 0.36f);
                                int iOrdinal = lu3Var.ordinal();
                                u4h u4hVarA = c5h.a(c5hVarS, strValueOf, t5h.a(t5hVarA, iOrdinal != 0 ? iOrdinal != 3 ? -4294967296L : j4 : j2, jB0, null, null, 0L, null, 0L, null, null, 0, 16777212), false, 0, 0L, null, null, 2044);
                                long j9 = u4hVarA.c;
                                nal.k(ph4Var, u4hVarA, 0L, rma.i(jFloatToRawIntBits, (((long) Float.floatToRawIntBits((f16 - ((int) (j9 >> 32))) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits((f16 - ((int) (j9 & 4294967295L))) / 2.0f)) & 4294967295L)), 0.0f, null, 250);
                            }
                            Integer num2 = num;
                            if (num2 != null && i219 == num2.intValue()) {
                                float f17 = f16 * 0.28f;
                                ph4.H(ph4Var, j8, jFloatToRawIntBits, (((long) Float.floatToRawIntBits(f16)) << 32) | (((long) Float.floatToRawIntBits(f16)) & 4294967295L), (((long) Float.floatToRawIntBits(f17)) << 32) | (((long) Float.floatToRawIntBits(f17)) & 4294967295L), new gdg(ph4Var.y0(2.0f), 0.0f, 0, 0, null, 30), 0.0f, 224);
                            }
                            fY1 = f15;
                            fY0 = f16;
                            i216 = i217;
                            yv1Var2 = yv1Var3;
                        }
                        return woi.a;
                    }
                };
                uu5Var2 = uu5Var;
                uu5Var2.t0(objT3);
            }
            bn1.a(sr9VarA8, (gt5) objT3, uu5Var2, 0);
            uu5Var2.r(true);
            f4 = f5;
            ea8Var3 = ea8Var12;
            z5 = z6;
            et5Var2 = et5Var11;
            sr9Var3 = sr9Var12;
        } else {
            uu5Var2.b0();
            et5Var2 = et5Var;
            ea8Var3 = ea8Var2;
            f4 = f3;
            sr9Var3 = sr9Var2;
            z5 = z3;
        }
        f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: j7g
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    o7g.u(yv1Var, iArr, t8gVar, z, f4, sr9Var3, z5, ea8Var3, et5Var2, (uu5) obj, nal.K(i2 | 1), i3);
                    return woi.a;
                }
            };
        }
    }

    public static /* synthetic */ sr9 u0(sr9 sr9Var, boolean z, c3a c3aVar, fgd fgdVar, boolean z2, hgd hgdVar, gt5 gt5Var, int i2) {
        if ((i2 & 8) != 0) {
            z2 = true;
        }
        boolean z3 = z2;
        if ((i2 & 16) != 0) {
            hgdVar = null;
        }
        return t0(sr9Var, z, c3aVar, fgdVar, z3, hgdVar, gt5Var);
    }

    public static final void v(int i2, et5 et5Var, uu5 uu5Var, boolean z) {
        uu5 uu5Var2;
        uu5Var.k0(-1452591971);
        int i3 = i2 | (uu5Var.h(z) ? 4 : 2) | (uu5Var.i(et5Var) ? 32 : 16);
        if (uu5Var.Y(i3 & 1, (i3 & 19) != 18)) {
            zk4 zk4Var = sl8.a;
            cn2 cn2Var = ((pl8) uu5Var.k(zk4Var)).a;
            jhd jhdVarB = khd.b(10.0f);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarT = ttf.t(pr9Var, 76.0f);
            bo2 bo2VarA = zn2.a(new ee0(4.0f, true, new ds()), xe8.G, uu5Var, 6);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarT);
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
            tl8.P(e00Var, uu5Var, bo2VarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var, numValueOf);
            tl8.K(uu5Var);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var, sr9VarF0);
            sr9 sr9VarQ = ayc.q(v76.w(dtk.g(d26.f(0.6666667f, ttf.f(pr9Var, 1.0f), false), jhdVarB), cn2Var.r, qt.e).K(z ? ual.d(pr9Var, 2.0f, cn2Var.a, jhdVarB) : pr9Var), false, null, new hgd(3), et5Var, 11);
            wa9 wa9VarC = tn1.c(xe8.y, false);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarQ);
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
            rs6.a(h8e.E(), null, ttf.p(pr9Var, 22.0f), cn2Var.s, uu5Var, 48, 0);
            uu5Var.r(true);
            r4h.b(ual.d0(R.string.share_card_screen_background_none, uu5Var), ttf.f(pr9Var, 1.0f), 0L, null, 0L, null, null, 0L, null, new xyg(3), 0L, 2, false, 1, 0, null, ((pl8) uu5Var.k(zk4Var)).b.n, uu5Var, 48, 24960, 109564);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new o21(z, et5Var, i2, (byte) 0);
        }
    }

    public static sr9 v0(sr9 sr9Var, boolean z, hgd hgdVar, gt5 gt5Var) {
        return sr9Var.K(new moh(z, null, null, true, true, hgdVar, gt5Var));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r26v0, types: [uu5] */
    /* JADX WARN: Type inference failed for: r8v1, types: [uu5] */
    /* JADX WARN: Type inference failed for: r8v13, types: [uu5] */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v2, types: [uu5] */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    public static final void w(final hf0 hf0Var, final String str, final float f2, final boolean z, boolean z2, final et5 et5Var, uu5 uu5Var, final int i2) {
        boolean z3;
        ?? r8;
        Object ch0Var;
        yz yzVar;
        ?? r12;
        long j2;
        sr9 sr9VarD;
        str.getClass();
        et5Var.getClass();
        uu5Var.k0(1088562804);
        int i3 = (uu5Var.g(hf0Var) ? 4 : 2) | i2 | (uu5Var.g(str) ? 32 : 16) | (uu5Var.d(f2) ? 256 : 128);
        if ((i2 & 3072) == 0) {
            i3 |= uu5Var.h(z) ? 2048 : 1024;
        }
        int i4 = i3 | (uu5Var.h(z2) ? 16384 : 8192) | (uu5Var.i(et5Var) ? 131072 : 65536);
        if (uu5Var.Y(i4 & 1, (i4 & 74899) != 74898)) {
            boolean zF = g06.f(uu5Var);
            l76 l76Var = (l76) uu5Var.k(x13.h);
            jhd jhdVarB = khd.b(10.0f);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            Object obj = objT;
            if (objT == jy1Var) {
                yz yzVarA = bf3.a(1.0f);
                uu5Var.t0(yzVarA);
                obj = yzVarA;
            }
            yz yzVar2 = (yz) obj;
            Object objT2 = uu5Var.T();
            Object obj2 = objT2;
            if (objT2 == jy1Var) {
                f4b f4bVarB = tl8.B(Boolean.valueOf(z2));
                uu5Var.t0(f4bVarB);
                obj2 = f4bVarB;
            }
            e4a e4aVar = (e4a) obj2;
            Boolean boolValueOf = Boolean.valueOf(z2);
            boolean zH = ((i4 & 57344) == 16384) | uu5Var.h(zF) | uu5Var.i(yzVar2);
            Object objT3 = uu5Var.T();
            if (zH || objT3 == jy1Var) {
                yzVar = yzVar2;
                r12 = 0;
                ch0Var = new ch0(z2, zF, yzVar, e4aVar, null);
                uu5Var.t0(ch0Var);
            } else {
                ch0Var = objT3;
                yzVar = yzVar2;
                r12 = 0;
            }
            jn4.h((ut5) ch0Var, uu5Var, boolValueOf);
            boolean zI = uu5Var.i(yzVar);
            Object objT4 = uu5Var.T();
            Object obj3 = objT4;
            if (zI || objT4 == jy1Var) {
                gb0 gb0Var = new gb0(yzVar, (byte) 2);
                uu5Var.t0(gb0Var);
                obj3 = gb0Var;
            }
            sr9 sr9VarF0 = pr9.q;
            sr9 sr9VarG = dtk.g(d26.f(f2, ttf.f(ick.Z(sr9VarF0, (gt5) obj3), 1.0f), r12), jhdVarB);
            if (z) {
                uu5Var.i0(-1863137856);
                uu5Var.r(r12);
                j2 = -59624110392606720L;
            } else {
                uu5Var.i0(-1863136446);
                j2 = ((pl8) uu5Var.k(sl8.a)).a.r;
                uu5Var.r(r12);
            }
            sr9 sr9VarW = v76.w(sr9VarG, j2, qt.e);
            if (z2) {
                uu5Var.i0(-1863134582);
                sr9VarD = ual.d(sr9VarF0, 2.0f, ((pl8) uu5Var.k(sl8.a)).a.a, jhdVarB);
                uu5Var.r(r12);
            } else {
                uu5Var.i0(-1863132708);
                uu5Var.r(r12);
                sr9VarD = sr9VarF0;
            }
            sr9 sr9VarK = sr9VarW.K(sr9VarD);
            hgd hgdVar = new hgd(3);
            int i5 = (uu5Var.i(l76Var) ? 1 : 0) | ((i4 & 458752) == 131072 ? 1 : r12);
            Object objT5 = uu5Var.T();
            Object obj4 = objT5;
            if (i5 != 0 || objT5 == jy1Var) {
                vg0 vg0Var = new vg0(l76Var, et5Var, r12);
                uu5Var.t0(vg0Var);
                obj4 = vg0Var;
            }
            sr9 sr9VarI0 = u6e.i0(sr9VarK, z2, false, hgdVar, (et5) obj4, 10);
            z3 = z2;
            ?? r9 = (i4 & 112) == 32 ? 1 : r12;
            Object objT6 = uu5Var.T();
            Object obj5 = objT6;
            if (r9 != 0 || objT6 == jy1Var) {
                u6 u6Var = new u6(str, (byte) 7);
                uu5Var.t0(u6Var);
                obj5 = u6Var;
            }
            sr9 sr9VarB = a8e.b(sr9VarI0, r12, (gt5) obj5);
            wa9 wa9VarC = tn1.c(xe8.u, r12);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarB);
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
            String str2 = hf0Var.a;
            sr9 sr9VarF = d26.f(f2, ttf.f(sr9VarF0, 1.0f), r12);
            if (z) {
                sr9VarF0 = leg.F0(sr9VarF0, 12.0f);
            }
            ?? r10 = uu5Var;
            c(str2, sr9VarF.K(sr9VarF0), z ? s73.b : s73.a, r10, 0, 0);
            C(z3, zF, r10, 6 | ((i4 >> 9) & 112));
            r10.r(true);
            r8 = r10;
        } else {
            z3 = z2;
            ?? r11 = uu5Var;
            r11.b0();
            r8 = r11;
        }
        f0d f0dVarW = r8.w();
        if (f0dVarW != null) {
            final boolean z4 = z3;
            f0dVarW.d = new ut5() { // from class: wg0
                @Override // defpackage.ut5
                public final Object p(Object obj6, Object obj7) {
                    ((Integer) obj7).getClass();
                    o7g.w(hf0Var, str, f2, z, z4, et5Var, (uu5) obj6, nal.K(i2 | 1));
                    return woi.a;
                }
            };
        }
    }

    public static final sr9 w0(pr9 pr9Var, poh pohVar, fgd fgdVar, boolean z, hgd hgdVar, y82 y82Var) {
        if (fgdVar != null) {
            return new aii(pohVar, null, fgdVar, false, z, hgdVar, y82Var);
        }
        if (fgdVar == null) {
            return new aii(pohVar, null, null, false, z, hgdVar, y82Var);
        }
        return v7h.O(pr9.q, new noh(fgdVar, pohVar, z, hgdVar, y82Var));
    }

    public static final void x(sr9 sr9Var, zk4 zk4Var, cz2 cz2Var, uu5 uu5Var, int i2) {
        int i3;
        cz2 cz2Var2 = pyk.u;
        uu5Var.k0(-714464401);
        if ((i2 & 6) == 0) {
            i3 = (uu5Var.g(sr9Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= uu5Var.g(zk4Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= uu5Var.i(cz2Var2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= uu5Var.i(cz2Var) ? 2048 : 1024;
        }
        if (uu5Var.Y(i3 & 1, (i3 & 1171) != 1170)) {
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                Object f4bVar = new f4b(null, pp6.H);
                uu5Var.t0(f4bVar);
                objT = f4bVar;
            }
            re1 re1VarK = K(cz2Var2, uu5Var, (i3 >> 6) & 14);
            ick.c(zk4Var.a(re1VarK), ul8.N(274270255, new aj((Object) sr9Var, objT, (Object) cz2Var, (Object) re1VarK, (byte) 7), uu5Var), uu5Var, 48);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new lu((Object) sr9Var, (Object) zk4Var, (Object) cz2Var, i2, (byte) 5);
        }
    }

    public static sr9 x0(poh pohVar, hgd hgdVar, et5 et5Var) {
        return new aii(pohVar, null, null, true, true, hgdVar, et5Var);
    }

    public static final void y(sr9 sr9Var, cz2 cz2Var, uu5 uu5Var, int i2) {
        int i3;
        uu5Var.k0(2064964257);
        if ((i2 & 6) == 0) {
            i3 = (uu5Var.g(sr9Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= uu5Var.i(cz2Var) ? 32 : 16;
        }
        byte b2 = 0;
        if (uu5Var.Y(i3 & 1, (i3 & 19) != 18)) {
            z(sr9Var, cz2Var, uu5Var, (i3 & 14) | 48 | ((i3 << 3) & 896));
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new gy(sr9Var, cz2Var, i2, b2);
        }
    }

    public static final void z(sr9 sr9Var, cz2 cz2Var, uu5 uu5Var, int i2) {
        int i3;
        uu5Var.k0(771959668);
        byte b2 = 2;
        if ((i2 & 6) == 0) {
            i3 = (uu5Var.g(sr9Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= uu5Var.i(null) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= uu5Var.i(cz2Var) ? 256 : 128;
        }
        byte b3 = 1;
        if (uu5Var.Y(i3 & 1, (i3 & 147) != 146)) {
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                f4b f4bVar = new f4b(null, pp6.H);
                uu5Var.t0(f4bVar);
                objT = f4bVar;
            }
            e4a e4aVar = (e4a) objT;
            Object objT2 = uu5Var.T();
            if (objT2 == jy1Var) {
                objT2 = new rd(e4aVar, b2);
                uu5Var.t0(objT2);
            }
            ick.c(d0h.b.a(p0((et5) objT2, uu5Var, 0)), ul8.N(-291176396, new g5((Object) sr9Var, (Object) e4aVar, (Object) cz2Var, (byte) 3), uu5Var), uu5Var, 48);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new gy(sr9Var, cz2Var, i2, b3);
        }
    }
}
