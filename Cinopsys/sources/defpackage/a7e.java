package defpackage;

import android.content.ActivityNotFoundException;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.util.Base64;
import android.view.KeyEvent;
import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a7e {
    public static jw6 a = null;
    public static jw6 b = null;
    public static jw6 c = null;
    public static jw6 d = null;
    public static jw6 e = null;
    public static jw6 f = null;
    public static final float g = 200.0f;

    public static final void A(mx6 mx6Var, deb debVar, String str, gt5 gt5Var, et5 et5Var, uu5 uu5Var, int i) {
        mx6Var.getClass();
        debVar.getClass();
        gt5Var.getClass();
        et5Var.getClass();
        uu5Var.k0(-1799872248);
        int i2 = i | (uu5Var.g(mx6Var) ? 4 : 2) | (uu5Var.g(debVar) ? 32 : 16) | (uu5Var.g(str) ? 256 : 128) | (uu5Var.i(gt5Var) ? 2048 : 1024);
        if (uu5Var.Y(i2 & 1, (i2 & 9363) != 9362)) {
            qf2.a(et5Var, null, null, 0L, null, null, null, ul8.N(-1009471345, new gne(mx6Var, str, debVar, gt5Var, (byte) 0), uu5Var), uu5Var, 12582918, 126);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new czb((List) mx6Var, (Object) debVar, (Object) str, (Object) gt5Var, et5Var, i, (byte) 13);
        }
    }

    public static final String A0(zkg zkgVar, uu5 uu5Var) {
        if (zkgVar.equals(xkg.a)) {
            return cg5.l(uu5Var, -1271401477, R.string.sync_picker_local_name, uu5Var, false);
        }
        if (!(zkgVar instanceof ykg)) {
            throw q8k.g(-1271402955, uu5Var, false);
        }
        uu5Var.i0(-1271398896);
        String strN = e77.n(((ykg) zkgVar).a, uu5Var);
        uu5Var.r(false);
        return strN;
    }

    public static final void B(kb0 kb0Var, gt5 gt5Var, uu5 uu5Var, int i) {
        uu5 uu5Var2;
        gt5Var.getClass();
        uu5Var.k0(1857363851);
        int i2 = (uu5Var.e(kb0Var.ordinal()) ? 4 : 2) | i | (uu5Var.i(gt5Var) ? 32 : 16);
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            uu5Var2 = uu5Var;
            v(as4.N(), ual.d0(R.string.settings_language, uu5Var), C0(kb0Var, uu5Var), ul8.N(248661534, new b6(kb0Var, gt5Var, (byte) 8), uu5Var), uu5Var2, 3072);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new nge(kb0Var, gt5Var, i, (byte) 5);
        }
    }

    public static final String B0(i4 i4Var, uu5 uu5Var) {
        int i;
        int i2;
        switch (i4Var.ordinal()) {
            case 0:
                i = R.string.settings_accent_default;
                i2 = -764650837;
                break;
            case 1:
                i = R.string.settings_accent_wallpaper;
                i2 = -764648339;
                break;
            case 2:
                i = R.string.settings_accent_red_carpet;
                i2 = -764645746;
                break;
            case 3:
                i = R.string.settings_accent_golden_hour;
                i2 = -764643089;
                break;
            case 4:
                i = R.string.settings_accent_green_room;
                i2 = -764640434;
                break;
            case 5:
                i = R.string.settings_accent_tidal_wave;
                i2 = -764637810;
                break;
            case 6:
                i = R.string.settings_accent_blue_velvet;
                i2 = -764635153;
                break;
            case 7:
                i = R.string.settings_accent_midnight_dusk;
                i2 = -764632399;
                break;
            case 8:
                i = R.string.settings_accent_neon_noir;
                i2 = -764629715;
                break;
            case 9:
                i = R.string.settings_accent_monochrome;
                i2 = -764627122;
                break;
            default:
                throw q8k.g(-764651362, uu5Var, false);
        }
        return cg5.l(uu5Var, i2, i, uu5Var, false);
    }

    public static final void C(kb0 kb0Var, kb0 kb0Var2, gt5 gt5Var, et5 et5Var, uu5 uu5Var, int i) {
        gt5Var.getClass();
        et5Var.getClass();
        uu5Var.k0(1122558858);
        int i2 = i | (uu5Var.e(kb0Var.ordinal()) ? 4 : 2) | (uu5Var.e(kb0Var2.ordinal()) ? 32 : 16) | (uu5Var.i(gt5Var) ? 256 : 128);
        if (uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            qf2.a(et5Var, null, null, 0L, null, null, null, ul8.N(-1614847855, new qa0(kb0Var2, kb0Var, gt5Var, false, (byte) 29), uu5Var), uu5Var, 12582918, 126);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ied((byte) 8, i, (Object) kb0Var, (Object) kb0Var2, (Object) gt5Var, (Object) et5Var);
        }
    }

    public static final String C0(kb0 kb0Var, uu5 uu5Var) {
        int i;
        int i2;
        kb0Var.getClass();
        switch (kb0Var.ordinal()) {
            case 0:
                i = R.string.settings_language_english;
                i2 = 1659769715;
                break;
            case 1:
                i = R.string.settings_language_french;
                i2 = 1659772178;
                break;
            case 2:
                i = R.string.settings_language_german;
                i2 = 1659774610;
                break;
            case 3:
                i = R.string.settings_language_spanish;
                i2 = 1659777075;
                break;
            case 4:
                i = R.string.settings_language_czech;
                i2 = 1659779505;
                break;
            case 5:
                i = R.string.settings_language_turkish;
                i2 = 1659781939;
                break;
            case 6:
                i = R.string.settings_language_italian;
                i2 = 1659784435;
                break;
            case 7:
                i = R.string.settings_language_danish;
                i2 = 1659786898;
                break;
            case 8:
                i = R.string.settings_language_dutch;
                i2 = 1659789297;
                break;
            case 9:
                i = R.string.settings_language_arabic;
                i2 = 1659791698;
                break;
            case 10:
                i = R.string.settings_language_polish;
                i2 = 1659794130;
                break;
            case 11:
                i = R.string.settings_language_russian;
                i2 = 1659796595;
                break;
            case 12:
                i = R.string.settings_language_portuguese_br;
                i2 = 1659799289;
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                i = R.string.settings_language_chinese_simplified;
                i2 = 1659802334;
                break;
            default:
                throw q8k.g(1659769476, uu5Var, false);
        }
        return cg5.l(uu5Var, i2, i, uu5Var, false);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x005d  */
    /* JADX WARN: Code duplicated, block: B:33:0x0062  */
    /* JADX WARN: Code duplicated, block: B:35:0x0066  */
    /* JADX WARN: Code duplicated, block: B:37:0x006e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0071  */
    /* JADX WARN: Code duplicated, block: B:42:0x007c  */
    /* JADX WARN: Code duplicated, block: B:43:0x007e  */
    /* JADX WARN: Code duplicated, block: B:46:0x0087  */
    /* JADX WARN: Code duplicated, block: B:48:0x008a  */
    /* JADX WARN: Code duplicated, block: B:49:0x008d  */
    /* JADX WARN: Code duplicated, block: B:51:0x0091  */
    /* JADX WARN: Code duplicated, block: B:52:0x0093  */
    /* JADX WARN: Code duplicated, block: B:54:0x0096  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:62:0x0101  */
    /* JADX WARN: Code duplicated, block: B:65:0x0132  */
    /* JADX WARN: Code duplicated, block: B:66:0x0138  */
    /* JADX WARN: Code duplicated, block: B:69:0x019b  */
    /* JADX WARN: Code duplicated, block: B:71:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:74:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:76:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:78:0x0214  */
    /* JADX WARN: Code duplicated, block: B:81:0x0221  */
    /* JADX WARN: Code duplicated, block: B:83:? A[RETURN, SYNTHETIC] */
    public static final void D(String str, sr9 sr9Var, String str2, cz2 cz2Var, cz2 cz2Var2, uu5 uu5Var, int i, int i2) {
        String str3;
        int i3;
        cz2 cz2Var3;
        int i4;
        cz2 cz2Var4;
        int i5;
        boolean z;
        uu5 uu5Var2;
        String str4;
        cz2 cz2Var5;
        cz2 cz2Var6;
        f0d f0dVarW;
        String str5;
        cz2 cz2Var7;
        boolean z2;
        za7 za7Var;
        zk4 zk4Var;
        int i6;
        cz2 cz2Var8;
        str.getClass();
        uu5Var.k0(1474068811);
        int i7 = (uu5Var.g(str) ? 4 : 2) | i | (uu5Var.g(sr9Var) ? 32 : 16);
        int i8 = i2 & 4;
        if (i8 != 0) {
            i3 = i7 | 384;
            str3 = str2;
        } else {
            str3 = str2;
            i3 = i7 | (uu5Var.g(str3) ? 256 : 128);
        }
        int i9 = i2 & 8;
        if (i9 == 0) {
            if ((i & 3072) == 0) {
                cz2Var3 = cz2Var;
                i3 |= uu5Var.i(cz2Var3) ? 2048 : 1024;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                if ((i & 24576) == 0) {
                    cz2Var4 = cz2Var2;
                    if (uu5Var.i(cz2Var4)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                    i3 |= i5;
                }
                if ((i3 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (uu5Var.Y(i3 & 1, z)) {
                    if (i8 != 0) {
                        str5 = null;
                    } else {
                        str5 = str3;
                    }
                    if (i9 != 0) {
                        cz2Var7 = null;
                    } else {
                        cz2Var7 = cz2Var3;
                    }
                    if (i4 != 0) {
                        cz2Var4 = null;
                    }
                    sr9 sr9VarG0 = leg.G0(ttf.f(sr9Var, 1.0f), 16.0f, 12.0f);
                    xhd xhdVarA = uhd.a(new ee0(16.0f, true, new ds()), xe8.E, uu5Var, 54);
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarG0);
                    u03.d.getClass();
                    uu5Var.m0();
                    z2 = uu5Var.T;
                    za7Var = ci7.l0;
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
                    if (cz2Var7 == null) {
                        uu5Var.i0(1958411218);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-352467441);
                        fk2.t((i3 >> 9) & 14, cz2Var7, uu5Var, false);
                    }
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
                    zk4Var = sl8.a;
                    i6 = i3;
                    cz2 cz2Var9 = cz2Var7;
                    cz2Var8 = cz2Var4;
                    r4h.b(str, null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.j, uu5Var, i3 & 14, 0, 131070);
                    uu5Var2 = uu5Var;
                    if (str5 == null) {
                        uu5Var2.i0(1689050365);
                        uu5Var2.r(false);
                        str4 = str5;
                    } else {
                        uu5Var2.i0(1689050366);
                        t5h t5hVar = ((pl8) uu5Var2.k(zk4Var)).b.k;
                        long j = ((pl8) uu5Var2.k(zk4Var)).a.s;
                        String str6 = str5;
                        r4h.b(str6, null, j, null, 0L, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, t5hVar, uu5Var2, 0, 24960, 110586);
                        str4 = str6;
                        uu5Var2 = uu5Var2;
                        uu5Var2.r(false);
                    }
                    uu5Var2.r(true);
                    if (cz2Var8 == null) {
                        uu5Var2.i0(1958879442);
                        uu5Var2.r(false);
                    } else {
                        uu5Var2.i0(-352452337);
                        fk2.t((i6 >> 12) & 14, cz2Var8, uu5Var2, false);
                    }
                    uu5Var2.r(true);
                    cz2Var6 = cz2Var8;
                    cz2Var5 = cz2Var9;
                } else {
                    uu5Var2 = uu5Var;
                    uu5Var2.b0();
                    str4 = str3;
                    cz2Var5 = cz2Var3;
                    cz2Var6 = cz2Var4;
                }
                f0dVarW = uu5Var2.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new mme(str, sr9Var, str4, cz2Var5, cz2Var6, i, i2);
                }
            }
            i3 |= 24576;
            cz2Var4 = cz2Var2;
            if ((i3 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var.Y(i3 & 1, z)) {
                if (i8 != 0) {
                    str5 = null;
                } else {
                    str5 = str3;
                }
                if (i9 != 0) {
                    cz2Var7 = null;
                } else {
                    cz2Var7 = cz2Var3;
                }
                if (i4 != 0) {
                    cz2Var4 = null;
                }
                sr9 sr9VarG1 = leg.G0(ttf.f(sr9Var, 1.0f), 16.0f, 12.0f);
                xhd xhdVarA2 = uhd.a(new ee0(16.0f, true, new ds()), xe8.E, uu5Var, 54);
                int iHashCode3 = Long.hashCode(uu5Var.U);
                scb scbVarM3 = uu5Var.m();
                sr9 sr9VarF2 = v7h.f0(uu5Var, sr9VarG1);
                u03.d.getClass();
                uu5Var.m0();
                z2 = uu5Var.T;
                za7Var = ci7.l0;
                if (z2) {
                    uu5Var.l(za7Var);
                } else {
                    uu5Var.w0();
                }
                e00 e00Var5 = akd.y;
                tl8.P(e00Var5, uu5Var, xhdVarA2);
                e00 e00Var6 = akd.x;
                tl8.P(e00Var6, uu5Var, scbVarM3);
                Integer numValueOf2 = Integer.valueOf(iHashCode3);
                e00 e00Var7 = akd.z;
                tl8.P(e00Var7, uu5Var, numValueOf2);
                tl8.K(uu5Var);
                e00 e00Var8 = akd.w;
                tl8.P(e00Var8, uu5Var, sr9VarF2);
                if (cz2Var7 == null) {
                    uu5Var.i0(1958411218);
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(-352467441);
                    fk2.t((i3 >> 9) & 14, cz2Var7, uu5Var, false);
                }
                xj7 xj7Var2 = new xj7(1.0f, true);
                bo2 bo2VarA2 = zn2.a(jn4.c, xe8.G, uu5Var, 0);
                int iHashCode4 = Long.hashCode(uu5Var.U);
                scb scbVarM4 = uu5Var.m();
                sr9 sr9VarF3 = v7h.f0(uu5Var, xj7Var2);
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(za7Var);
                } else {
                    uu5Var.w0();
                }
                tl8.P(e00Var5, uu5Var, bo2VarA2);
                tl8.P(e00Var6, uu5Var, scbVarM4);
                tb2.x(iHashCode4, uu5Var, e00Var7, uu5Var);
                tl8.P(e00Var8, uu5Var, sr9VarF3);
                zk4Var = sl8.a;
                i6 = i3;
                cz2 cz2Var10 = cz2Var7;
                cz2Var8 = cz2Var4;
                r4h.b(str, null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.j, uu5Var, i3 & 14, 0, 131070);
                uu5Var2 = uu5Var;
                if (str5 == null) {
                    uu5Var2.i0(1689050365);
                    uu5Var2.r(false);
                    str4 = str5;
                } else {
                    uu5Var2.i0(1689050366);
                    t5h t5hVar2 = ((pl8) uu5Var2.k(zk4Var)).b.k;
                    long j2 = ((pl8) uu5Var2.k(zk4Var)).a.s;
                    String str7 = str5;
                    r4h.b(str7, null, j2, null, 0L, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, t5hVar2, uu5Var2, 0, 24960, 110586);
                    str4 = str7;
                    uu5Var2 = uu5Var2;
                    uu5Var2.r(false);
                }
                uu5Var2.r(true);
                if (cz2Var8 == null) {
                    uu5Var2.i0(1958879442);
                    uu5Var2.r(false);
                } else {
                    uu5Var2.i0(-352452337);
                    fk2.t((i6 >> 12) & 14, cz2Var8, uu5Var2, false);
                }
                uu5Var2.r(true);
                cz2Var6 = cz2Var8;
                cz2Var5 = cz2Var10;
            } else {
                uu5Var2 = uu5Var;
                uu5Var2.b0();
                str4 = str3;
                cz2Var5 = cz2Var3;
                cz2Var6 = cz2Var4;
            }
            f0dVarW = uu5Var2.w();
            if (f0dVarW != null) {
                f0dVarW.d = new mme(str, sr9Var, str4, cz2Var5, cz2Var6, i, i2);
            }
        }
        i3 |= 3072;
        cz2Var3 = cz2Var;
        i4 = i2 & 16;
        if (i4 != 0) {
            if ((i & 24576) == 0) {
                cz2Var4 = cz2Var2;
                if (uu5Var.i(cz2Var4)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i3 |= i5;
            }
            if ((i3 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var.Y(i3 & 1, z)) {
                if (i8 != 0) {
                    str5 = null;
                } else {
                    str5 = str3;
                }
                if (i9 != 0) {
                    cz2Var7 = null;
                } else {
                    cz2Var7 = cz2Var3;
                }
                if (i4 != 0) {
                    cz2Var4 = null;
                }
                sr9 sr9VarG2 = leg.G0(ttf.f(sr9Var, 1.0f), 16.0f, 12.0f);
                xhd xhdVarA3 = uhd.a(new ee0(16.0f, true, new ds()), xe8.E, uu5Var, 54);
                int iHashCode5 = Long.hashCode(uu5Var.U);
                scb scbVarM5 = uu5Var.m();
                sr9 sr9VarF4 = v7h.f0(uu5Var, sr9VarG2);
                u03.d.getClass();
                uu5Var.m0();
                z2 = uu5Var.T;
                za7Var = ci7.l0;
                if (z2) {
                    uu5Var.l(za7Var);
                } else {
                    uu5Var.w0();
                }
                e00 e00Var9 = akd.y;
                tl8.P(e00Var9, uu5Var, xhdVarA3);
                e00 e00Var10 = akd.x;
                tl8.P(e00Var10, uu5Var, scbVarM5);
                Integer numValueOf3 = Integer.valueOf(iHashCode5);
                e00 e00Var11 = akd.z;
                tl8.P(e00Var11, uu5Var, numValueOf3);
                tl8.K(uu5Var);
                e00 e00Var12 = akd.w;
                tl8.P(e00Var12, uu5Var, sr9VarF4);
                if (cz2Var7 == null) {
                    uu5Var.i0(1958411218);
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(-352467441);
                    fk2.t((i3 >> 9) & 14, cz2Var7, uu5Var, false);
                }
                xj7 xj7Var3 = new xj7(1.0f, true);
                bo2 bo2VarA3 = zn2.a(jn4.c, xe8.G, uu5Var, 0);
                int iHashCode6 = Long.hashCode(uu5Var.U);
                scb scbVarM6 = uu5Var.m();
                sr9 sr9VarF5 = v7h.f0(uu5Var, xj7Var3);
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(za7Var);
                } else {
                    uu5Var.w0();
                }
                tl8.P(e00Var9, uu5Var, bo2VarA3);
                tl8.P(e00Var10, uu5Var, scbVarM6);
                tb2.x(iHashCode6, uu5Var, e00Var11, uu5Var);
                tl8.P(e00Var12, uu5Var, sr9VarF5);
                zk4Var = sl8.a;
                i6 = i3;
                cz2 cz2Var11 = cz2Var7;
                cz2Var8 = cz2Var4;
                r4h.b(str, null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.j, uu5Var, i3 & 14, 0, 131070);
                uu5Var2 = uu5Var;
                if (str5 == null) {
                    uu5Var2.i0(1689050365);
                    uu5Var2.r(false);
                    str4 = str5;
                } else {
                    uu5Var2.i0(1689050366);
                    t5h t5hVar3 = ((pl8) uu5Var2.k(zk4Var)).b.k;
                    long j3 = ((pl8) uu5Var2.k(zk4Var)).a.s;
                    String str8 = str5;
                    r4h.b(str8, null, j3, null, 0L, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, t5hVar3, uu5Var2, 0, 24960, 110586);
                    str4 = str8;
                    uu5Var2 = uu5Var2;
                    uu5Var2.r(false);
                }
                uu5Var2.r(true);
                if (cz2Var8 == null) {
                    uu5Var2.i0(1958879442);
                    uu5Var2.r(false);
                } else {
                    uu5Var2.i0(-352452337);
                    fk2.t((i6 >> 12) & 14, cz2Var8, uu5Var2, false);
                }
                uu5Var2.r(true);
                cz2Var6 = cz2Var8;
                cz2Var5 = cz2Var11;
            } else {
                uu5Var2 = uu5Var;
                uu5Var2.b0();
                str4 = str3;
                cz2Var5 = cz2Var3;
                cz2Var6 = cz2Var4;
            }
            f0dVarW = uu5Var2.w();
            if (f0dVarW != null) {
                f0dVarW.d = new mme(str, sr9Var, str4, cz2Var5, cz2Var6, i, i2);
            }
        }
        i3 |= 24576;
        cz2Var4 = cz2Var2;
        if ((i3 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (uu5Var.Y(i3 & 1, z)) {
            if (i8 != 0) {
                str5 = null;
            } else {
                str5 = str3;
            }
            if (i9 != 0) {
                cz2Var7 = null;
            } else {
                cz2Var7 = cz2Var3;
            }
            if (i4 != 0) {
                cz2Var4 = null;
            }
            sr9 sr9VarG3 = leg.G0(ttf.f(sr9Var, 1.0f), 16.0f, 12.0f);
            xhd xhdVarA4 = uhd.a(new ee0(16.0f, true, new ds()), xe8.E, uu5Var, 54);
            int iHashCode7 = Long.hashCode(uu5Var.U);
            scb scbVarM7 = uu5Var.m();
            sr9 sr9VarF6 = v7h.f0(uu5Var, sr9VarG3);
            u03.d.getClass();
            uu5Var.m0();
            z2 = uu5Var.T;
            za7Var = ci7.l0;
            if (z2) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            e00 e00Var13 = akd.y;
            tl8.P(e00Var13, uu5Var, xhdVarA4);
            e00 e00Var14 = akd.x;
            tl8.P(e00Var14, uu5Var, scbVarM7);
            Integer numValueOf4 = Integer.valueOf(iHashCode7);
            e00 e00Var15 = akd.z;
            tl8.P(e00Var15, uu5Var, numValueOf4);
            tl8.K(uu5Var);
            e00 e00Var16 = akd.w;
            tl8.P(e00Var16, uu5Var, sr9VarF6);
            if (cz2Var7 == null) {
                uu5Var.i0(1958411218);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-352467441);
                fk2.t((i3 >> 9) & 14, cz2Var7, uu5Var, false);
            }
            xj7 xj7Var4 = new xj7(1.0f, true);
            bo2 bo2VarA4 = zn2.a(jn4.c, xe8.G, uu5Var, 0);
            int iHashCode8 = Long.hashCode(uu5Var.U);
            scb scbVarM8 = uu5Var.m();
            sr9 sr9VarF7 = v7h.f0(uu5Var, xj7Var4);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var13, uu5Var, bo2VarA4);
            tl8.P(e00Var14, uu5Var, scbVarM8);
            tb2.x(iHashCode8, uu5Var, e00Var15, uu5Var);
            tl8.P(e00Var16, uu5Var, sr9VarF7);
            zk4Var = sl8.a;
            i6 = i3;
            cz2 cz2Var12 = cz2Var7;
            cz2Var8 = cz2Var4;
            r4h.b(str, null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.j, uu5Var, i3 & 14, 0, 131070);
            uu5Var2 = uu5Var;
            if (str5 == null) {
                uu5Var2.i0(1689050365);
                uu5Var2.r(false);
                str4 = str5;
            } else {
                uu5Var2.i0(1689050366);
                t5h t5hVar4 = ((pl8) uu5Var2.k(zk4Var)).b.k;
                long j4 = ((pl8) uu5Var2.k(zk4Var)).a.s;
                String str9 = str5;
                r4h.b(str9, null, j4, null, 0L, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, t5hVar4, uu5Var2, 0, 24960, 110586);
                str4 = str9;
                uu5Var2 = uu5Var2;
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
            if (cz2Var8 == null) {
                uu5Var2.i0(1958879442);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(-352452337);
                fk2.t((i6 >> 12) & 14, cz2Var8, uu5Var2, false);
            }
            uu5Var2.r(true);
            cz2Var6 = cz2Var8;
            cz2Var5 = cz2Var12;
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
            str4 = str3;
            cz2Var5 = cz2Var3;
            cz2Var6 = cz2Var4;
        }
        f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new mme(str, sr9Var, str4, cz2Var5, cz2Var6, i, i2);
        }
    }

    public static final String D0(ws3 ws3Var, uu5 uu5Var) {
        int i;
        int i2;
        int iOrdinal = ws3Var.ordinal();
        if (iOrdinal == 0) {
            i = R.string.settings_watch_date_current_time;
            i2 = 2033760306;
        } else if (iOrdinal == 1) {
            i = R.string.settings_watch_date_release;
            i2 = 2033763373;
        } else {
            if (iOrdinal != 2) {
                throw q8k.g(2033758934, uu5Var, false);
            }
            i = R.string.settings_watch_date_ask;
            i2 = 2033766217;
        }
        return cg5.l(uu5Var, i2, i, uu5Var, false);
    }

    public static final void E(float f2, int i, uu5 uu5Var) {
        int i2;
        uu5Var.k0(-1622313671);
        byte b2 = 2;
        if ((i & 6) == 0) {
            i2 = (uu5Var.d(f2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            boolean zW0 = W0(uu5Var);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarW = v76.w(dtk.g(ttf.p(pr9Var, f2), khd.b((0.22f * f2) + 0.0f)), zW0 ? wl2.c(0.08f, -4294967296L) : wl2.c(0.05f, -72057594037927936L), qt.e);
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
            jw6 jw6VarB = c;
            if (jw6VarB == null) {
                iw6 iw6Var = new iw6("Rounded.Smartphone", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                h1g h1gVar = new h1g(-72057594037927936L);
                q6b q6bVarE = cg5.e(17.0f, 1.01f, 7.0f, 1.0f);
                q6bVarE.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                q6bVarE.o(18.0f);
                q6bVarE.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                q6bVarE.g(10.0f);
                q6bVarE.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                q6bVarE.n(3.0f);
                q6bVarE.e(0.0f, -1.1f, -0.9f, -1.99f, -2.0f, -1.99f);
                q6bVarE.c();
                q6bVarE.j(17.0f, 19.0f);
                q6bVarE.f(7.0f);
                q6bVarE.n(5.0f);
                q6bVarE.g(10.0f);
                q6bVarE.o(14.0f);
                q6bVarE.c();
                iw6.a(iw6Var, q6bVarE.a, 0, h1gVar);
                jw6VarB = iw6Var.b();
                c = jw6VarB;
            }
            rs6.a(jw6VarB, null, ttf.p(pr9Var, (0.55f * f2) + 0.0f), ((pl8) uu5Var.k(sl8.a)).a.s, uu5Var, 48, 0);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new t7a(f2, i, b2);
        }
    }

    public static final String E0(lw3 lw3Var, uu5 uu5Var) {
        int i;
        int i2;
        int iOrdinal = lw3Var.ordinal();
        if (iOrdinal == 0) {
            i = R.string.tab_home;
            i2 = -910401898;
        } else {
            if (iOrdinal != 1) {
                throw q8k.g(-910403286, uu5Var, false);
            }
            i = R.string.progress;
            i2 = -910399754;
        }
        return cg5.l(uu5Var, i2, i, uu5Var, false);
    }

    public static final void F(pc5 pc5Var, boolean z, uu5 uu5Var, int i) {
        boolean z2;
        uu5Var.k0(832758044);
        int i2 = i | (uu5Var.g(pc5Var) ? 4 : 2) | (uu5Var.h(z) ? 32 : 16);
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            String strD0 = ual.d0(pc5Var.a, uu5Var);
            zk4 zk4Var = sl8.a;
            t5h t5hVar = ((pl8) uu5Var.k(zk4Var)).b.n;
            long j = ((pl8) uu5Var.k(zk4Var)).a.s;
            pr9 pr9Var = pr9.q;
            r4h.b(strD0, leg.J0(pr9Var, 0.0f, 0.0f, 0.0f, 4.0f, 7), j, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var, 48, 0, 131064);
            z2 = z;
            dq4.a(leg.J0(ttf.f(pr9Var, 1.0f), 0.0f, 0.0f, 0.0f, pc5Var.e, 7), new ee0(16.0f, true, new ds()), new ee0(8.0f, true, new ds()), null, 0, 0, ul8.N(465999895, new x65((Object) pc5Var, z2, (byte) 5), uu5Var), uu5Var, 1573296, 56);
        } else {
            z2 = z;
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new uh((Object) pc5Var, z2, i, (byte) 10);
        }
    }

    public static final String F0(mx3 mx3Var, uu5 uu5Var) {
        int i;
        int i2;
        int iOrdinal = mx3Var.ordinal();
        if (iOrdinal == 0) {
            i = R.string.movies;
            i2 = 2045716999;
        } else if (iOrdinal == 1) {
            i = R.string.shows;
            i2 = 2045718950;
        } else {
            if (iOrdinal != 2) {
                throw q8k.g(2045715757, uu5Var, false);
            }
            i = R.string.anime;
            i2 = 2045720870;
        }
        return cg5.l(uu5Var, i2, i, uu5Var, false);
    }

    public static final void G(j7a j7aVar, gt5 gt5Var, uu5 uu5Var, int i) {
        gt5Var.getClass();
        uu5Var.k0(877829382);
        int i2 = (uu5Var.e(j7aVar.ordinal()) ? 4 : 2) | i | (uu5Var.i(gt5Var) ? 32 : 16);
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            jw6 jw6VarB = yy1.f;
            if (jw6VarB == null) {
                iw6 iw6Var = new iw6("Outlined.Dashboard", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                h1g h1gVar = new h1g(-72057594037927936L);
                q6b q6bVar = new q6b();
                q6bVar.j(19.0f, 5.0f);
                q6bVar.o(2.0f);
                q6bVar.g(-4.0f);
                q6bVar.h(15.0f, 5.0f);
                q6bVar.g(4.0f);
                q6bVar.j(9.0f, 5.0f);
                q6bVar.o(6.0f);
                q6bVar.h(5.0f, 11.0f);
                q6bVar.h(5.0f, 5.0f);
                q6bVar.g(4.0f);
                q6bVar.k(10.0f, 8.0f);
                q6bVar.o(6.0f);
                q6bVar.g(-4.0f);
                q6bVar.o(-6.0f);
                q6bVar.g(4.0f);
                q6bVar.j(9.0f, 17.0f);
                q6bVar.o(2.0f);
                q6bVar.h(5.0f, 19.0f);
                q6bVar.o(-2.0f);
                q6bVar.g(4.0f);
                q6bVar.j(21.0f, 3.0f);
                q6bVar.g(-8.0f);
                q6bVar.o(6.0f);
                q6bVar.g(8.0f);
                q6bVar.h(21.0f, 3.0f);
                q6bVar.c();
                q6bVar.j(11.0f, 3.0f);
                q6bVar.h(3.0f, 3.0f);
                q6bVar.o(10.0f);
                q6bVar.g(8.0f);
                tb2.y(q6bVar, 11.0f, 3.0f, 21.0f, 11.0f);
                q6bVar.g(-8.0f);
                q6bVar.o(10.0f);
                q6bVar.g(8.0f);
                tb2.y(q6bVar, 21.0f, 11.0f, 11.0f, 15.0f);
                q6bVar.h(3.0f, 15.0f);
                q6bVar.o(6.0f);
                q6bVar.g(8.0f);
                q6bVar.o(-6.0f);
                q6bVar.c();
                iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
                jw6VarB = iw6Var.b();
                yy1.f = jw6VarB;
            }
            v(jw6VarB, ual.d0(R.string.settings_navigation_style, uu5Var), G0(j7aVar, uu5Var), ul8.N(430156947, new b6(j7aVar, gt5Var, (byte) 9), uu5Var), uu5Var, 3072);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new nge(j7aVar, gt5Var, i, (byte) 6);
        }
    }

    public static final String G0(j7a j7aVar, uu5 uu5Var) {
        int i;
        int i2;
        int iOrdinal = j7aVar.ordinal();
        if (iOrdinal == 0) {
            i = R.string.settings_navigation_style_bottom_bar;
            i2 = 650250490;
        } else {
            if (iOrdinal != 1) {
                throw q8k.g(650249098, uu5Var, false);
            }
            i = R.string.settings_navigation_style_side_rail;
            i2 = 650253529;
        }
        return cg5.l(uu5Var, i2, i, uu5Var, false);
    }

    public static final void H(String str, String str2, et5 et5Var, uu5 uu5Var, int i) {
        str.getClass();
        et5Var.getClass();
        uu5Var.k0(929775475);
        int i2 = i | (uu5Var.g(str) ? 4 : 2) | (uu5Var.g(str2) ? 32 : 16) | (uu5Var.i(et5Var) ? 256 : 128);
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            D(str, ayc.q(pr9.q, false, null, null, et5Var, 15), str2, null, null, uu5Var, (i2 & 14) | ((i2 << 3) & 896), 24);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new kja(str, str2, et5Var, i, (byte) 2);
        }
    }

    public static final String H0(v4c v4cVar, uu5 uu5Var) {
        int i;
        int i2;
        int iOrdinal = v4cVar.ordinal();
        if (iOrdinal == 0) {
            i = R.string.settings_track_progress_last_watched;
            i2 = -6359230;
        } else {
            if (iOrdinal != 1) {
                throw q8k.g(-6360922, uu5Var, false);
            }
            i = R.string.settings_track_progress_oldest;
            i2 = -6355716;
        }
        return cg5.l(uu5Var, i2, i, uu5Var, false);
    }

    public static final void I(String str, Integer num, uu5 uu5Var, int i) {
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(1263451712);
        int i2 = i | (uu5Var2.g(str) ? 4 : 2) | (uu5Var2.g(num) ? 32 : 16);
        if (uu5Var2.Y(i2 & 1, (i2 & 19) != 18)) {
            sr9 sr9VarF = ttf.f(pr9.q, 1.0f);
            xhd xhdVarA = uhd.a(new ee0(12.0f, true, new ds()), xe8.E, uu5Var2, 48);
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
            tl8.P(akd.w, uu5Var2, sr9VarF0);
            zk4 zk4Var = sl8.a;
            r4h.b(str, new xj7(1.0f, true), ((pl8) uu5Var2.k(zk4Var)).a.q, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5h.a(((pl8) uu5Var2.k(zk4Var)).b.h, 0L, 0L, po5.z, null, 0L, null, 0L, null, null, 0, 16777211), uu5Var, i2 & 14, 0, 131064);
            uu5Var2 = uu5Var;
            if (num != null) {
                uu5Var2.i0(-118820841);
                r4h.b(h9g.t(num.intValue(), uu5Var2), null, ((pl8) uu5Var2.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5h.a(((pl8) uu5Var2.k(zk4Var)).b.n, 0L, 0L, null, null, 0L, null, 0L, null, null, 0, 16777151), uu5Var, 0, 0, 131066);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(-118588930);
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new nge(str, num, i, (byte) 18);
        }
    }

    public static final String I0(q6h q6hVar, uu5 uu5Var) {
        int i;
        int i2;
        int iOrdinal = q6hVar.ordinal();
        if (iOrdinal == 0) {
            i = R.string.settings_theme_light;
            i2 = 356384923;
        } else if (iOrdinal == 1) {
            i = R.string.settings_theme_dark;
            i2 = 356387098;
        } else if (iOrdinal == 2) {
            i = R.string.settings_theme_amoled;
            i2 = 356389308;
        } else {
            if (iOrdinal != 3) {
                throw q8k.g(356383987, uu5Var, false);
            }
            i = R.string.settings_theme_system;
            i2 = 356391580;
        }
        return cg5.l(uu5Var, i2, i, uu5Var, false);
    }

    public static final void J(mgb mgbVar, l8g l8gVar, sr9 sr9Var, uu5 uu5Var, int i) {
        int i2;
        uu5Var.k0(-196200661);
        if ((i & 6) == 0) {
            i2 = (uu5Var.i(mgbVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.g(l8gVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.g(sr9Var) ? 256 : 128;
        }
        int i3 = i2;
        if (uu5Var.Y(i3 & 1, (i3 & 147) != 146)) {
            a6a a6aVar = (a6a) uu5Var.k(rh9.a);
            String strR = e77.R(e77.i(mgbVar.b, "movie") ? wh9.t : wh9.u, Integer.valueOf(mgbVar.a), mgbVar.d, mgbVar.e, uu5Var, 0);
            String str = mgbVar.c;
            boolean zI = ((i3 & 112) == 32) | uu5Var.i(a6aVar) | uu5Var.i(mgbVar);
            Object objT = uu5Var.T();
            if (zI || objT == a13.a) {
                objT = new etd((Object) l8gVar, (Object) a6aVar, (Object) mgbVar, (byte) 15);
                uu5Var.t0(objT);
            }
            fcb.i(strR, str, ayc.q(sr9Var, false, null, null, (et5) objT, 15), 80.0f, 0.0f, 0L, 0L, null, null, null, null, uu5Var, 3072, 4048);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new lu((Object) mgbVar, (Object) l8gVar, (Object) sr9Var, i, (byte) 26);
        }
    }

    public static final sr9 J0(sr9 sr9Var, boolean z, uu5 uu5Var) {
        sr9Var.getClass();
        zz zzVarB = b00.b(z ? 180.0f : 0.0f, ayc.o0(200, 0, null, 6), "expandArrow", null, uu5Var, 3072, 20);
        boolean zG = uu5Var.g(zzVarB);
        Object objT = uu5Var.T();
        if (zG || objT == a13.a) {
            objT = new cb(zzVarB, (byte) 20);
            uu5Var.t0(objT);
        }
        return ick.Z(sr9Var, (gt5) objT);
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00db  */
    public static final void K(String str, String str2, et5 et5Var, gt5 gt5Var, uu5 uu5Var, int i) {
        int i2;
        char cCharAt;
        Integer numValueOf;
        u47 u47VarB0;
        Object obj;
        u47 u47Var;
        int i3;
        str.getClass();
        et5Var.getClass();
        gt5Var.getClass();
        uu5Var.k0(1802319966);
        int i4 = i | (uu5Var.g(str) ? 4 : 2) | (uu5Var.g(str2) ? 32 : 16) | (uu5Var.i(gt5Var) ? 2048 : 1024);
        if (uu5Var.Y(i4 & 1, (i4 & 1171) != 1170)) {
            int i5 = i4 & 14;
            boolean z = i5 == 4;
            Object objT = uu5Var.T();
            Object obj2 = a13.a;
            if (z || objT == obj2) {
                ArrayList arrayList = new ArrayList();
                int iMax = 0;
                int iIntValue = 0;
                while (iMax <= str.length()) {
                    if (iMax == str.length() || (cCharAt = str.charAt(iMax)) == '\n') {
                        numValueOf = Integer.valueOf(iMax);
                    } else if (xcg.L0("。！？؟۔", cCharAt) || xcg.L0(".!?…", cCharAt)) {
                        int i6 = iMax + 1;
                        while (i6 < str.length() && (xcg.L0("。！？؟۔", str.charAt(i6)) || xcg.L0(".!?…", str.charAt(i6)) || xcg.L0("\"'”’」』)）]", str.charAt(i6)))) {
                            i6++;
                        }
                        Integer numValueOf2 = Integer.valueOf(i6);
                        if (xcg.L0("。！？؟۔", cCharAt) || i6 == str.length() || jn4.P(str.charAt(i6))) {
                            numValueOf = numValueOf2;
                        } else {
                            numValueOf = null;
                        }
                    } else {
                        numValueOf = null;
                    }
                    if (numValueOf != null) {
                        int iIntValue2 = numValueOf.intValue();
                        while (iIntValue < iIntValue2 && jn4.P(str.charAt(iIntValue))) {
                            iIntValue++;
                        }
                        while (true) {
                            if (iIntValue2 <= iIntValue) {
                                u47VarB0 = null;
                                break;
                            } else {
                                if (!jn4.P(str.charAt(iIntValue2 - 1))) {
                                    u47VarB0 = zsk.b0(iIntValue, iIntValue2);
                                    break;
                                }
                                iIntValue2--;
                            }
                        }
                        if (u47VarB0 != null) {
                            arrayList.add(u47VarB0);
                        }
                        iIntValue = numValueOf.intValue();
                        iMax = Math.max(numValueOf.intValue(), iMax + 1);
                    } else {
                        iMax++;
                    }
                }
                i2 = 1;
                uu5Var.t0(arrayList);
                obj = arrayList;
            } else {
                i2 = 1;
                obj = objT;
            }
            List list = (List) obj;
            int i7 = i5 == 4 ? i2 : 0;
            Object objT2 = uu5Var.T();
            if (i7 != 0 || objT2 == obj2) {
                list.getClass();
                if (str2 == null || str2.length() == 0) {
                    u47Var = null;
                    break;
                }
                int size = list.size();
                int i8 = 0;
                loop0: while (true) {
                    if (i8 >= size) {
                        u47Var = null;
                        break;
                    }
                    int size2 = list.size() - 1;
                    if (i8 <= size2) {
                        int i9 = i8;
                        while (true) {
                            i3 = i2;
                            if (!wj7.b0(str, list, new u47(i8, i9, i3)).equals(str2)) {
                                if (i9 == size2) {
                                    break;
                                }
                                i9++;
                                i2 = i3;
                            } else {
                                u47Var = new u47(i8, i9, i3);
                                break loop0;
                            }
                        }
                    } else {
                        i3 = i2;
                    }
                    i8++;
                    i2 = i3;
                }
                objT2 = tl8.B(u47Var);
                uu5Var.t0(objT2);
            }
            e4a e4aVar = (e4a) objT2;
            u47 u47Var2 = (u47) e4aVar.getValue();
            qf2.a(et5Var, null, null, 0L, null, null, null, ul8.N(534944183, new mi9(list, e4aVar, str, u47Var2 != null ? wj7.b0(str, list, u47Var2) : null, str2, gt5Var), uu5Var), uu5Var, 12582918, 126);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ied((byte) 9, i, str, str2, et5Var, gt5Var, false);
        }
    }

    public static final vx5 K0(vx5 vx5Var) {
        return L0(vx5Var).d(new nb6(f74.a));
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 9081. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public static final void L(defpackage.lgb r35, boolean r36, defpackage.xs9 r37, defpackage.et5 r38, defpackage.t8g r39, defpackage.uu5 r40, int r41) {
        /*
            Method dump skipped, instruction units count: 908
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a7e.L(lgb, boolean, xs9, et5, t8g, uu5, int):void");
    }

    public static final vx5 L0(vx5 vx5Var) {
        return vx5Var.d(new u8k(f74.a));
    }

    public static final void M(final String str, final v2 v2Var, final boolean z, final et5 et5Var, final l8g l8gVar, final sr9 sr9Var, uu5 uu5Var, final int i) {
        et5 et5Var2;
        str.getClass();
        l8gVar.getClass();
        uu5Var.k0(-1064840171);
        int i2 = (uu5Var.g(str) ? 4 : 2) | i | (uu5Var.i(v2Var) ? 32 : 16) | (uu5Var.h(z) ? 256 : 128);
        if ((i & 3072) == 0) {
            et5Var2 = et5Var;
            i2 |= uu5Var.i(et5Var2) ? 2048 : 1024;
        } else {
            et5Var2 = et5Var;
        }
        int i3 = i2 | (uu5Var.g(l8gVar) ? 16384 : 8192) | (uu5Var.g(sr9Var) ? 131072 : 65536);
        if (uu5Var.Y(i3 & 1, (74899 & i3) != 74898)) {
            t8g t8gVar = (t8g) uu5Var.k(w8g.a);
            h9g.j(t8gVar, leg.H0(sr9Var, 16.0f, 0.0f, 2), ul8.N(2067727871, new tx1(str, v2Var, z, ql2.q1(v2Var == null ? mp4.q : v2Var, 9), et5Var2, t8gVar, l8gVar), uu5Var), uu5Var, 384);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: c9g
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    a7e.M(str, v2Var, z, et5Var, l8gVar, sr9Var, (uu5) obj, nal.K(i | 1));
                    return woi.a;
                }
            };
        }
    }

    public static final List M0(h5h h5hVar, h4a h4aVar) {
        if (h4aVar != null && h4aVar.u != 0) {
            return ql2.y1(h4aVar.h());
        }
        if (h5hVar != null) {
            long j = h5hVar.a;
            if (!h5h.d(j)) {
                return bn1.N(new a40(h5h.g(j), h5h.f(j), new f2g(0L, 0L, (po5) null, (fo5) null, (io5) null, (gn5) null, (String) null, 0L, (ge1) null, (f4h) null, (pd8) null, 0L, j0h.c, (wie) null, 61439)));
            }
        }
        return mp4.q;
    }

    public static final void N(ome omeVar, tme tmeVar, uu5 uu5Var, int i) {
        tme tmeVar2;
        uu5 uu5Var2;
        np6 np6Var;
        kz1 kz1Var;
        uu5Var.k0(-1559522871);
        int i2 = (uu5Var.g(omeVar) ? 4 : 2) | i | (uu5Var.i(tmeVar) ? 32 : 16);
        byte b2 = 0;
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            Object objD0 = g06.f(uu5Var) ? ayc.d0() : ayc.o0(150, 0, null, 6);
            vke vkeVarC = omeVar.c();
            lke lkeVar = vkeVarC instanceof lke ? (lke) vkeVarC : null;
            if ((lkeVar != null ? lkeVar.f : null) != tub.v) {
                uu5Var.i0(-1084419934);
                List listO = bn1.O(kz1.u, kz1.t, kz1.q);
                kz1 kz1Var2 = omeVar.I;
                np6 np6Var2 = new np6((byte) 25);
                boolean zI = uu5Var.i(tmeVar);
                Object objT = uu5Var.T();
                if (zI || objT == a13.a) {
                    np6Var = np6Var2;
                    kz1Var = kz1Var2;
                    wfb wfbVar = new wfb(1, tmeVar, tme.class, "setPeriod", "setPeriod(Lcom/cinopsys/movieshows/domain/sharecard/CardPeriod;)V", 0, (byte) 23);
                    uu5Var.t0(wfbVar);
                    objT = wfbVar;
                } else {
                    kz1Var = kz1Var2;
                    np6Var = np6Var2;
                }
                uu5Var2 = uu5Var;
                tmeVar2 = tmeVar;
                S(listO, kz1Var, np6Var, (gt5) ((fu5) objT), null, false, uu5Var2, 196614, 16);
                uu5Var2.r(false);
            } else {
                tmeVar2 = tmeVar;
                uu5Var2 = uu5Var;
                uu5Var2.i0(-1084151815);
                uu5Var2.r(false);
            }
            dq4.a(leg.H0(pr9.q, 16.0f, 0.0f, 2), new ee0(8.0f, true, new ds()), null, null, 0, 0, ul8.N(838574084, new dne(omeVar, tmeVar2, objD0, b2), uu5Var2), uu5Var, 1572918, 60);
            boolean z = omeVar.K;
            ul8.d(z && z && ((k0) omeVar.L).b() > 1, null, null, null, null, ul8.N(-71584783, new ene(omeVar, tmeVar2, b2), uu5Var), uu5Var, 196608, 30);
        } else {
            tmeVar2 = tmeVar;
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new fne(omeVar, tmeVar2, i, b2);
        }
    }

    public static final boolean N0(h0e h0eVar) {
        boolean z = false;
        if (h0eVar != null && h0eVar.a()) {
            z = true;
        }
        return !z;
    }

    public static final void O(wb1 wb1Var, et5 et5Var, et5 et5Var2, uu5 uu5Var, int i) {
        long color;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(1545056018);
        int i2 = i | (uu5Var2.i(wb1Var) ? 4 : 2) | (uu5Var2.i(et5Var) ? 32 : 16) | (uu5Var2.i(et5Var2) ? 256 : 128);
        if (uu5Var2.Y(i2 & 1, (i2 & 147) != 146)) {
            wb1Var.getClass();
            try {
                color = ((long) Color.parseColor(wb1Var.e)) << 32;
            } catch (Exception unused) {
                color = -60328141431767040L;
            }
            uu5Var2.i0(-1259844745);
            Locale locale = Locale.getDefault();
            locale.getClass();
            String strH = h8e.H(wb1Var.g, locale);
            if (xcg.X0(strH)) {
                strH = ual.d0(R.string.support_banner_title, uu5Var2);
            }
            String str = strH;
            uu5Var2.r(false);
            uu5Var2.i0(-1259840934);
            Locale locale2 = Locale.getDefault();
            locale2.getClass();
            String strH2 = h8e.H(wb1Var.h, locale2);
            if (xcg.X0(strH2)) {
                strH2 = ual.d0(R.string.support_banner_subtitle, uu5Var2);
            }
            String str2 = strH2;
            uu5Var2.r(false);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF0 = leg.F0(ayc.q(v76.w(b3.h(16.0f, 16.0f, 16.0f, 16.0f, ttf.f(pr9Var, 1.0f)), wl2.c(Math.max(wb1Var.f, 0.25f), color), qt.e), false, null, null, et5Var, 15), 16.0f);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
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
            tl8.P(e00Var, uu5Var2, xhdVarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF1);
            r4h.b(wb1Var.d, null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var2).e, uu5Var, 0, 0, 131070);
            xj7 xj7VarH = fk2.h(pr9Var, 16.0f, uu5Var, 1.0f, true);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var, xj7VarH);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, bo2VarA);
            tl8.P(e00Var2, uu5Var, scbVarM2);
            tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF2);
            r4h.b(str, null, akd.n(uu5Var).q, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var).h, uu5Var, 1572864, 0, 131002);
            r4h.b(str2, null, akd.n(uu5Var).s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var).l, uu5Var, 0, 0, 131066);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
            rs6.a(lt4.H(), null, ttf.p(pr9Var, 24.0f), akd.n(uu5Var2).s, uu5Var2, 48, 0);
            if (et5Var2 != null) {
                uu5Var2.i0(-1251557191);
                ick.g(et5Var2, ttf.p(pr9Var, 32.0f), false, null, null, null, ihk.N, uu5Var, ((i2 >> 6) & 14) | 1572912, 60);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(-1251131468);
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new hed((Object) wb1Var, et5Var, (Object) et5Var2, i, (byte) 10);
        }
    }

    public static final String O0(long j) {
        if (j == 0) {
            return "";
        }
        double d2 = j / 1024.0d;
        return d2 > 1024.0d ? String.format(Locale.getDefault(), "%.1f MB", Arrays.copyOf(new Object[]{Double.valueOf(d2 / 1024.0d)}, 1)) : String.format(Locale.getDefault(), "%.0f KB", Arrays.copyOf(new Object[]{Double.valueOf(d2)}, 1));
    }

    public static final void P(int i, et5 et5Var, uu5 uu5Var, boolean z) {
        uu5Var.k0(384118969);
        int i2 = (uu5Var.h(z) ? 4 : 2) | i | (uu5Var.i(et5Var) ? 32 : 16);
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            Context context = (Context) uu5Var.k(st.b);
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean zI = ((i2 & 14) == 4) | ((i2 & 112) == 32) | uu5Var.i(context);
            Object objT = uu5Var.T();
            if (zI || objT == a13.a) {
                objT = new sbe(z, et5Var, context, (ja3) null);
                uu5Var.t0(objT);
            }
            jn4.h((ut5) objT, uu5Var, boolValueOf);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new o21(z, et5Var, i, (byte) 13);
        }
    }

    public static final String P0(long j) {
        if (j == 0) {
            return "Never";
        }
        gu3 gu3Var = gu3.a;
        o37 o37Var = o37.u;
        return gu3.j(rn3.z(j), gu3.f("yMMMd", "MMM d, yyyy"));
    }

    public static final void Q(List list, String str, et5 et5Var, uu5 uu5Var, int i) {
        Object next;
        uu5 uu5Var2 = uu5Var;
        et5Var.getClass();
        uu5Var2.k0(841159508);
        int i2 = i | (uu5Var2.g(list) ? 4 : 2) | (uu5Var2.g(str) ? 32 : 16) | (uu5Var2.i(et5Var) ? 256 : 128);
        if (uu5Var2.Y(i2 & 1, (i2 & 147) != 146)) {
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!e77.i(((nfh) next).a, str));
            nfh nfhVar = (nfh) next;
            String strL = nfhVar != null ? nfhVar.b : null;
            if (strL == null) {
                strL = cg5.l(uu5Var2, 900442017, R.string.settings_region_none, uu5Var2, false);
            } else {
                uu5Var2.i0(900439847);
                uu5Var2.r(false);
            }
            String str2 = strL;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF0 = leg.F0(ayc.q(ttf.f(pr9Var, 1.0f), false, null, null, et5Var, 15), 16.0f);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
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
            tl8.P(e00Var, uu5Var2, xhdVarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF1);
            rs6.a(as4.N(), null, ttf.p(pr9Var, 24.0f), akd.n(uu5Var2).s, uu5Var2, 48, 0);
            xj7 xj7VarH = fk2.h(pr9Var, 16.0f, uu5Var2, 1.0f, true);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var2, xj7VarH);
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
            r4h.b(ual.d0(R.string.settings_region, uu5Var2), null, akd.n(uu5Var2).q, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var2).j, uu5Var, 0, 0, 131066);
            r4h.b(ual.d0(R.string.settings_region_desc, uu5Var), null, akd.n(uu5Var).s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var).l, uu5Var, 0, 0, 131066);
            r4h.b(str2, null, ((hc2) uu5Var.k(p6h.g)).i, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var).l, uu5Var, 0, 0, 131066);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
            rs6.a(gq4.R(), null, ttf.p(pr9Var, 24.0f), akd.n(uu5Var2).s, uu5Var2, 48, 0);
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new hed((Object) list, (Object) str, (Object) et5Var, i, (byte) 8);
        }
    }

    public static final String Q0(Collection collection) {
        return !collection.isEmpty() ? ycg.l0(ql2.R0(collection, ",\n", "\n", "\n", null, 56), "    ").concat("},") : " }";
    }

    public static final void R(int i, gt5 gt5Var, uu5 uu5Var, sr9 sr9Var, boolean z) {
        sr9 sr9Var2;
        uu5 uu5Var2 = uu5Var;
        gt5Var.getClass();
        uu5Var2.k0(-164456658);
        int i2 = i | (uu5Var2.h(z) ? 4 : 2) | (uu5Var2.i(gt5Var) ? 32 : 16) | 384;
        if (uu5Var2.Y(i2 & 1, (i2 & 147) != 146)) {
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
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
            tl8.P(akd.y, uu5Var2, bo2VarA);
            tl8.P(akd.x, uu5Var2, scbVarM);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF0);
            int i3 = i2 << 3;
            x(ual.d0(R.string.backup_restore_settings_option, uu5Var2), z, gt5Var, ttf.f(pr9Var, 1.0f), uu5Var2, (i3 & 112) | 3072 | (i3 & 896), 0);
            String strD0 = ual.d0(R.string.backup_restore_settings_hint, uu5Var2);
            zk4 zk4Var = sl8.a;
            r4h.b(strD0, null, ((pl8) uu5Var2.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.l, uu5Var, 0, 0, 131066);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
            sr9Var2 = pr9Var;
        } else {
            uu5Var2.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new lxd(z, gt5Var, sr9Var2, i);
        }
    }

    public static f2f R0(String str) throws r87 {
        str.getClass();
        byte[] bArrDecode = Base64.decode(str, 0);
        e2f.Companion.getClass();
        int iB = 0;
        for (e2f e2fVar : e2f.values()) {
            iB += e2fVar.b();
        }
        if (bArrDecode.length != iB) {
            throw new r87(bjb.r(lra.t(iB, "Invalid signature size. Expected ", ", got "), bArrDecode.length, " bytes"));
        }
        e2f e2fVar2 = e2f.INTERMEDIATE_KEY;
        byte[] bArrE0 = ze0.E0(bArrDecode, e2fVar2.c(), e2fVar2.a());
        e2f e2fVar3 = e2f.INTERMEDIATE_KEY_EXPIRATION;
        byte[] bArrE1 = ze0.E0(bArrDecode, e2fVar3.c(), e2fVar3.a());
        e2f e2fVar4 = e2f.INTERMEDIATE_KEY_SIGNATURE;
        byte[] bArrE2 = ze0.E0(bArrDecode, e2fVar4.c(), e2fVar4.a());
        e2f e2fVar5 = e2f.SALT;
        byte[] bArrE3 = ze0.E0(bArrDecode, e2fVar5.c(), e2fVar5.a());
        e2f e2fVar6 = e2f.PAYLOAD;
        return new f2f(bArrE0, bArrE1, bArrE2, bArrE3, ze0.E0(bArrDecode, e2fVar6.c(), e2fVar6.a()));
    }

    /* JADX WARN: Code duplicated, block: B:36:0x006f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0073  */
    /* JADX WARN: Code duplicated, block: B:40:0x0076  */
    /* JADX WARN: Code duplicated, block: B:42:0x007e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0081  */
    /* JADX WARN: Code duplicated, block: B:47:0x008e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0090  */
    /* JADX WARN: Code duplicated, block: B:51:0x0098 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x009a  */
    /* JADX WARN: Code duplicated, block: B:53:0x009d  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:58:0x00de  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:63:? A[RETURN, SYNTHETIC] */
    public static final void S(List list, Object obj, vt5 vt5Var, gt5 gt5Var, gt5 gt5Var2, boolean z, uu5 uu5Var, int i, int i2) {
        int i3;
        gt5 gt5Var3;
        int i4;
        boolean z2;
        int i5;
        boolean z3;
        gt5 gt5Var4;
        f0d f0dVarW;
        gt5 gt5Var5;
        boolean z4;
        list.getClass();
        gt5Var.getClass();
        uu5Var.k0(-2079512444);
        if ((i & 6) == 0) {
            i3 = (uu5Var.g(list) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i6 = i3 | (uu5Var.g(obj) ? 32 : 16) | (uu5Var.i(vt5Var) ? 256 : 128) | (uu5Var.i(gt5Var) ? 2048 : 1024);
        int i7 = i2 & 16;
        if (i7 == 0) {
            if ((i & 24576) == 0) {
                gt5Var3 = gt5Var2;
                i6 |= uu5Var.i(gt5Var3) ? 16384 : 8192;
            }
            i4 = i2 & 32;
            if (i4 != 0) {
                if ((196608 & i) == 0) {
                    z2 = z;
                    if (uu5Var.h(z2)) {
                        i5 = 131072;
                    } else {
                        i5 = 65536;
                    }
                    i6 |= i5;
                }
                if ((74899 & i6) != 74898) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (uu5Var.Y(i6 & 1, z3)) {
                    if (i7 != 0) {
                        gt5Var5 = null;
                    } else {
                        gt5Var5 = gt5Var3;
                    }
                    if (i4 != 0) {
                        z4 = true;
                    } else {
                        z4 = z2;
                    }
                    dq4.a(leg.H0(ttf.f(pr9.q, 1.0f), 16.0f, 0.0f, 2), new ee0(8.0f, true, new ds()), null, null, 0, 0, ul8.N(215272383, new ld0(list, obj, gt5Var, gt5Var5, z4, vt5Var), uu5Var), uu5Var, 1572918, 60);
                    gt5Var4 = gt5Var5;
                    z2 = z4;
                } else {
                    uu5Var.b0();
                    gt5Var4 = gt5Var3;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new bh2(list, obj, vt5Var, gt5Var, gt5Var4, z2, i, i2, (byte) 3);
                }
            }
            i6 |= 196608;
            z2 = z;
            if ((74899 & i6) != 74898) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (uu5Var.Y(i6 & 1, z3)) {
                if (i7 != 0) {
                    gt5Var5 = null;
                } else {
                    gt5Var5 = gt5Var3;
                }
                if (i4 != 0) {
                    z4 = true;
                } else {
                    z4 = z2;
                }
                dq4.a(leg.H0(ttf.f(pr9.q, 1.0f), 16.0f, 0.0f, 2), new ee0(8.0f, true, new ds()), null, null, 0, 0, ul8.N(215272383, new ld0(list, obj, gt5Var, gt5Var5, z4, vt5Var), uu5Var), uu5Var, 1572918, 60);
                gt5Var4 = gt5Var5;
                z2 = z4;
            } else {
                uu5Var.b0();
                gt5Var4 = gt5Var3;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new bh2(list, obj, vt5Var, gt5Var, gt5Var4, z2, i, i2, (byte) 3);
            }
        }
        i6 |= 24576;
        gt5Var3 = gt5Var2;
        i4 = i2 & 32;
        if (i4 != 0) {
            if ((196608 & i) == 0) {
                z2 = z;
                if (uu5Var.h(z2)) {
                    i5 = 131072;
                } else {
                    i5 = 65536;
                }
                i6 |= i5;
            }
            if ((74899 & i6) != 74898) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (uu5Var.Y(i6 & 1, z3)) {
                if (i7 != 0) {
                    gt5Var5 = null;
                } else {
                    gt5Var5 = gt5Var3;
                }
                if (i4 != 0) {
                    z4 = true;
                } else {
                    z4 = z2;
                }
                dq4.a(leg.H0(ttf.f(pr9.q, 1.0f), 16.0f, 0.0f, 2), new ee0(8.0f, true, new ds()), null, null, 0, 0, ul8.N(215272383, new ld0(list, obj, gt5Var, gt5Var5, z4, vt5Var), uu5Var), uu5Var, 1572918, 60);
                gt5Var4 = gt5Var5;
                z2 = z4;
            } else {
                uu5Var.b0();
                gt5Var4 = gt5Var3;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new bh2(list, obj, vt5Var, gt5Var, gt5Var4, z2, i, i2, (byte) 3);
            }
        }
        i6 |= 196608;
        z2 = z;
        if ((74899 & i6) != 74898) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (uu5Var.Y(i6 & 1, z3)) {
            if (i7 != 0) {
                gt5Var5 = null;
            } else {
                gt5Var5 = gt5Var3;
            }
            if (i4 != 0) {
                z4 = true;
            } else {
                z4 = z2;
            }
            dq4.a(leg.H0(ttf.f(pr9.q, 1.0f), 16.0f, 0.0f, 2), new ee0(8.0f, true, new ds()), null, null, 0, 0, ul8.N(215272383, new ld0(list, obj, gt5Var, gt5Var5, z4, vt5Var), uu5Var), uu5Var, 1572918, 60);
            gt5Var4 = gt5Var5;
            z2 = z4;
        } else {
            uu5Var.b0();
            gt5Var4 = gt5Var3;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new bh2(list, obj, vt5Var, gt5Var, gt5Var4, z2, i, i2, (byte) 3);
        }
    }

    public static final long S0(u4h u4hVar, int i, boolean z, boolean z2) {
        q1a q1aVar = u4hVar.b;
        long j = u4hVar.c;
        int iD = q1aVar.d(i);
        if (iD >= q1aVar.f) {
            return 9205357640488583168L;
        }
        return (((long) Float.floatToRawIntBits(zsk.t(u4hVar.g(i, u4hVar.a((!z ? !z2 : z2) ? Math.max(i + (-1), 0) : i) == u4hVar.k(i)), 0.0f, (int) (j >> 32)))) << 32) | (((long) Float.floatToRawIntBits(zsk.t(q1aVar.b(iD), 0.0f, (int) (j & 4294967295L)))) & 4294967295L);
    }

    public static final void T(int i, int i2, et5 et5Var, uu5 uu5Var, sr9 sr9Var, String str, String str2, boolean z) {
        String str3;
        int i3;
        int i4;
        String str4;
        sr9 sr9Var2;
        long j;
        String str5;
        boolean z2;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(1554428950);
        int i5 = i | (uu5Var2.g(str) ? 4 : 2) | (uu5Var2.h(z) ? 32 : 16) | (uu5Var2.i(et5Var) ? 256 : 128);
        int i6 = i2 & 8;
        if (i6 != 0) {
            i3 = i5 | 3072;
            str3 = str2;
        } else {
            str3 = str2;
            i3 = i5 | (uu5Var2.g(str3) ? 2048 : 1024);
        }
        int i7 = i2 & 16;
        if (i7 != 0) {
            i4 = i3 | 24576;
        } else {
            i4 = i3 | (uu5Var.g(sr9Var) ? 16384 : 8192);
        }
        if (uu5Var2.Y(i4 & 1, (i4 & 9363) != 9362)) {
            String str6 = i6 != 0 ? null : str3;
            pr9 pr9Var = pr9.q;
            sr9 sr9Var3 = i7 != 0 ? pr9Var : sr9Var;
            sr9 sr9VarG0 = leg.G0(ayc.q(b3.h(12.0f, 12.0f, 12.0f, 12.0f, ttf.f(sr9Var3, 1.0f)), false, null, null, et5Var, 15), 12.0f, 12.0f);
            xhd xhdVarA = uhd.a(jn4.g, xe8.E, uu5Var2, 54);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarG0);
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
            xj7 xj7VarH = bvc.h(uu5Var2, sr9VarF0, e00Var4, 1.0f, true);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, xj7VarH);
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
            zk4 zk4Var = sl8.a;
            t5h t5hVar = ((pl8) uu5Var2.k(zk4Var)).b.k;
            if (z) {
                uu5Var2.i0(771245597);
                j = ((pl8) uu5Var2.k(zk4Var)).a.a;
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(771324027);
                j = ((pl8) uu5Var2.k(zk4Var)).a.q;
                uu5Var2.r(false);
            }
            sr9 sr9Var4 = sr9Var3;
            int i8 = i4;
            r4h.b(str, null, j, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var, i4 & 14, 0, 131066);
            uu5Var2 = uu5Var;
            if (str6 != null) {
                uu5Var2.i0(771471680);
                String str7 = str6;
                r4h.b(str7, null, ((pl8) uu5Var2.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.l, uu5Var, (i8 >> 9) & 14, 0, 131066);
                str5 = str7;
                uu5Var2 = uu5Var;
                z2 = false;
                uu5Var2.r(false);
            } else {
                str5 = str6;
                z2 = false;
                uu5Var2.i0(771675846);
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
            if (z) {
                uu5Var2.i0(-352936828);
                rs6.a(ez1.t(), ual.d0(R.string.item_selected, uu5Var2), ttf.p(pr9Var, 20.0f), ((hc2) uu5Var2.k(p6h.g)).i, uu5Var2, 0, 0);
                uu5Var2.r(z2);
            } else {
                uu5Var2.i0(-352669360);
                uu5Var2.r(z2);
            }
            uu5Var2.r(true);
            str4 = str5;
            sr9Var2 = sr9Var4;
        } else {
            uu5Var2.b0();
            str4 = str3;
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new vr3(i, i2, et5Var, sr9Var2, str, str4, z);
        }
    }

    public static final jw6 T0() {
        jw6 jw6Var = d;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Filled.Star", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVarE = cg5.e(12.0f, 17.27f, 18.18f, 21.0f);
        q6bVarE.i(-1.64f, -7.03f);
        q6bVarE.h(22.0f, 9.24f);
        q6bVarE.i(-7.19f, -0.61f);
        q6bVarE.h(12.0f, 2.0f);
        q6bVarE.h(9.19f, 8.63f);
        q6bVarE.h(2.0f, 9.24f);
        bvc.t(q6bVarE, 5.46f, 4.73f, 5.82f, 21.0f);
        iw6.a(iw6Var, q6bVarE.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        d = jw6VarB;
        return jw6VarB;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void U(mx6 mx6Var, long j, int i, uu5 uu5Var, int i2) {
        uu5Var.k0(-1432393742);
        int i3 = i2 | (uu5Var.g(mx6Var) ? 4 : 2) | (uu5Var.f(j) ? 32 : 16) | (uu5Var.e(i) ? 256 : 128);
        if (!uu5Var.Y(i3 & 1, (i3 & 147) != 146)) {
            uu5Var.b0();
        } else {
            if (((k0) mx6Var).isEmpty()) {
                f0d f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new a9e(mx6Var, j, i, i2, (byte) 0);
                    return;
                }
                return;
            }
            String strD0 = ual.d0(i, uu5Var);
            ee0 ee0Var = new ee0(8.0f, true, new ds());
            boolean zG = uu5Var.g(strD0);
            Object objT = uu5Var.T();
            if (zG || objT == a13.a) {
                objT = new bj9(strD0, (byte) 19);
                uu5Var.t0(objT);
            }
            sr9 sr9VarB = a8e.b(pr9.q, false, (gt5) objT);
            bo2 bo2VarA = zn2.a(ee0Var, xe8.G, uu5Var, 0);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarB);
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
            uu5Var.i0(848880923);
            Iterator it = ql2.q1(mx6Var, 3).iterator();
            while (it.hasNext()) {
                V((String) it.next(), j, uu5Var, i3 & 112);
            }
            uu5Var.r(false);
            uu5Var.r(true);
        }
        f0d f0dVarW2 = uu5Var.w();
        if (f0dVarW2 != null) {
            f0dVarW2.d = new a9e(mx6Var, j, i, i2, (byte) 1);
        }
    }

    public static final b4h U0(q0h q0hVar) {
        u5h u5hVar = q0hVar.v;
        if (u5hVar != null) {
            return new b4h(new u5h(u5hVar, false), q0hVar.u.length());
        }
        return null;
    }

    public static final void V(String str, long j, uu5 uu5Var, int i) {
        uu5 uu5Var2;
        uu5Var.k0(-148390905);
        int i2 = i | (uu5Var.g(str) ? 4 : 2) | (uu5Var.f(j) ? 32 : 16);
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            y67 y67Var = y67.q;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarW = lyb.w(pr9Var, y67Var);
            xhd xhdVarA = uhd.a(jn4.a, xe8.D, uu5Var, 0);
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
            tl8.P(akd.y, uu5Var, xhdVarA);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            ayc.k(uu5Var, v76.w(ttf.c(ttf.t(pr9Var, 3.0f), 1.0f), j, khd.b(2.0f)));
            ayc.k(uu5Var, ttf.t(pr9Var, 12.0f));
            zk4 zk4Var = sl8.a;
            r4h.b(str, null, ((pl8) uu5Var.k(zk4Var)).a.q, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.k, uu5Var, i2 & 14, 0, 131066);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ak0(str, j, i, (byte) 4);
        }
    }

    public static final vx5 V0(vx5 vx5Var, float f2) {
        return vx5Var.d(new nb6(new d74(f2)));
    }

    public static final void W(final mf9 mf9Var, final sr9 sr9Var, uu5 uu5Var, final int i) {
        final mf9 mf9Var2;
        final byte b2;
        uu5 uu5Var2 = uu5Var;
        j$.util.Collection collection = mf9Var.b;
        j$.util.Collection collection2 = mf9Var.a;
        uu5Var2.k0(1833459747);
        int i2 = (uu5Var2.g(mf9Var) ? 4 : 2) | i;
        final byte b3 = 0;
        if (!uu5Var2.Y(i2 & 1, (i2 & 19) != 18)) {
            mf9Var2 = mf9Var;
            b2 = 1;
            uu5Var2.b0();
        } else {
            if (((k0) collection2).isEmpty() && ((k0) collection).isEmpty()) {
                f0d f0dVarW = uu5Var2.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5(mf9Var, sr9Var, i, b3) { // from class: z8e
                        public final /* synthetic */ byte q;
                        public final /* synthetic */ mf9 t;
                        public final /* synthetic */ sr9 u;

                        {
                            this.q = b3;
                        }

                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            byte b4 = this.q;
                            woi woiVar = woi.a;
                            sr9 sr9Var2 = this.u;
                            mf9 mf9Var3 = this.t;
                            uu5 uu5Var3 = (uu5) obj;
                            ((Integer) obj2).getClass();
                            switch (b4) {
                                case 0:
                                    a7e.W(mf9Var3, sr9Var2, uu5Var3, nal.K(49));
                                    break;
                                default:
                                    a7e.W(mf9Var3, sr9Var2, uu5Var3, nal.K(49));
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    return;
                }
                return;
            }
            zk4 zk4Var = sl8.a;
            boolean z = rn3.I(((pl8) uu5Var2.k(zk4Var)).a.p) < 0.5f;
            sr9 sr9VarF = ttf.f(sr9Var, 1.0f);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
            boolean z2 = z;
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarF);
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
            tl8.P(e00Var, uu5Var2, bo2VarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF0);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarJ0 = leg.J0(ttf.f(pr9Var, 1.0f), 0.0f, 0.0f, 0.0f, 8.0f, 7);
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
            b2 = 1;
            r4h.b(ual.d0(R.string.sentiments_title, uu5Var2), null, ((pl8) uu5Var2.k(zk4Var)).a.q, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.g, uu5Var, 1572864, 0, 131002);
            uu5Var2 = uu5Var;
            ayc.k(uu5Var2, new xj7(1.0f, true));
            List listO = bn1.O(ql2.q1(collection2, 3), ql2.q1(collection, 3));
            ArrayList arrayList = new ArrayList();
            for (Object obj : listO) {
                if (!((List) obj).isEmpty()) {
                    arrayList.add(obj);
                }
            }
            nsh.b("en", ql2.R0(arrayList, "\n\n", null, null, new h1e((byte) 15), 30), null, null, 0.0f, 0.0f, uu5Var2, 6, 60);
            uu5Var2.r(true);
            mf9Var2 = mf9Var;
            gjg.a(ttf.f(pr9Var, 1.0f), new z3g(12.0f, 12.0f, 12.0f, 12.0f), qf2.g(wl2.c(0.5f, ((pl8) uu5Var2.k(sl8.a)).a.r), uu5Var2), 0L, 0.0f, 0.0f, null, ul8.N(-651971726, new uh(mf9Var2, z2, (byte) 8), uu5Var2), uu5Var2, 12582918, 120);
            uu5Var2.r(true);
        }
        f0d f0dVarW2 = uu5Var2.w();
        if (f0dVarW2 != null) {
            f0dVarW2.d = new ut5(mf9Var2, sr9Var, i, b2) { // from class: z8e
                public final /* synthetic */ byte q;
                public final /* synthetic */ mf9 t;
                public final /* synthetic */ sr9 u;

                {
                    this.q = b2;
                }

                @Override // defpackage.ut5
                public final Object p(Object obj2, Object obj3) {
                    byte b4 = this.q;
                    woi woiVar = woi.a;
                    sr9 sr9Var2 = this.u;
                    mf9 mf9Var3 = this.t;
                    uu5 uu5Var3 = (uu5) obj2;
                    ((Integer) obj3).getClass();
                    switch (b4) {
                        case 0:
                            a7e.W(mf9Var3, sr9Var2, uu5Var3, nal.K(49));
                            break;
                        default:
                            a7e.W(mf9Var3, sr9Var2, uu5Var3, nal.K(49));
                            break;
                    }
                    return woiVar;
                }
            };
        }
    }

    public static final boolean W0(uu5 uu5Var) {
        long j = ((pl8) uu5Var.k(sl8.a)).a.p;
        return (wl2.e(j) * 0.114f) + ((wl2.g(j) * 0.587f) + (wl2.h(j) * 0.299f)) < 0.5f;
    }

    public static final void X(wv0 wv0Var, boolean z, et5 et5Var, uu5 uu5Var, int i) {
        long j;
        uu5Var.k0(-1011956056);
        int i2 = i | (uu5Var.e(wv0Var.ordinal()) ? 4 : 2) | (uu5Var.h(z) ? 32 : 16) | (uu5Var.i(et5Var) ? 256 : 128);
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            if (z) {
                uu5Var.i0(-1827156271);
                j = ((pl8) uu5Var.k(sl8.a)).a.q;
                uu5Var.r(false);
            } else {
                uu5Var.i0(-1827155597);
                uu5Var.r(false);
                j = 0;
            }
            dq4.d(ck7.O(e77.o(wv0Var).d, 0, uu5Var), xw0.a(wv0Var).b, dtk.g(ttf.p(leg.F0(ual.d(ayc.q(dtk.g(pr9.q, khd.b(12.0f)), false, null, null, et5Var, 15), 2.0f, j, khd.b(12.0f)), 4.0f), 32.0f), khd.b(8.0f)), null, null, 0.0f, null, uu5Var, 8, 120);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new kd0((Object) wv0Var, z, (Object) et5Var, i, (byte) 18);
        }
    }

    public static final boolean X0(int i, KeyEvent keyEvent) {
        return ((int) (gq4.W(keyEvent) >> 32)) == i;
    }

    public static final void Y(et5 et5Var, uu5 uu5Var, int i) {
        et5Var.getClass();
        uu5Var.k0(2038342346);
        int i2 = (uu5Var.i(et5Var) ? 4 : 2) | i;
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            boolean zBooleanValue = ((Boolean) uu5Var.k(n86.a)).booleanValue();
            m26.f(leg.J0(pr9.q, zBooleanValue ? m26.e : 0.0f, 0.0f, 0.0f, 0.0f, 14), ul8.N(1959592600, new lx((byte) 7, et5Var, zBooleanValue), uu5Var), uu5Var, 48, 0);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new a6(et5Var, i, (byte) 29);
        }
    }

    public static final String Y0(cu7 cu7Var, uu5 uu5Var) {
        switch (hhe.a[cu7Var.ordinal()]) {
            case -1:
                uu5Var.i0(1130642184);
                uu5Var.r(false);
                return "";
            case 0:
            default:
                throw q8k.g(-517732897, uu5Var, false);
            case 1:
                return cg5.l(uu5Var, -517731800, R.string.limits_nudge_custom_lists, uu5Var, false);
            case 2:
                return cg5.l(uu5Var, -517729051, R.string.limits_nudge_watchlist, uu5Var, false);
            case 3:
                return cg5.l(uu5Var, -517726395, R.string.limits_nudge_favorites, uu5Var, false);
            case 4:
                return cg5.l(uu5Var, -517723706, R.string.limits_nudge_collection, uu5Var, false);
            case 5:
                return cg5.l(uu5Var, -517720863, R.string.usage_biggest_list, uu5Var, false);
            case 6:
                return cg5.l(uu5Var, -517718476, R.string.notes, uu5Var, false);
        }
    }

    public static final void Z(et5 et5Var, et5 et5Var2, et5 et5Var3, uu5 uu5Var, int i) {
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-1215239452);
        int i2 = i | (uu5Var2.g("2.2.114") ? 4 : 2) | (uu5Var2.e(2020114) ? 32 : 16) | (uu5Var2.i(et5Var) ? 256 : 128) | (uu5Var2.i(et5Var2) ? 2048 : 1024) | (uu5Var2.i(et5Var3) ? 16384 : 8192);
        if (uu5Var2.Y(i2 & 1, (i2 & 9363) != 9362)) {
            Context context = (Context) uu5Var2.k(st.b);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarH0 = leg.H0(ttf.f(pr9Var, 1.0f), 0.0f, 32.0f, 1);
            bo2 bo2VarA = zn2.a(new ee0(16.0f, true, new ds()), xe8.H, uu5Var2, 54);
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
            akd akdVar = jn4.f;
            qg1 qg1Var = xe8.E;
            xhd xhdVarA = uhd.a(akdVar, qg1Var, uu5Var2, 54);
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
            h3b h3bVarO = ck7.O(R.drawable.ic_trakt_icon_red, 0, uu5Var2);
            String strD0 = ual.d0(R.string.cd_trakt, uu5Var2);
            sr9 sr9VarH = b3.h(8.0f, 8.0f, 8.0f, 8.0f, ttf.p(pr9Var, 44.0f));
            boolean zI = uu5Var2.i(context);
            Object objT = uu5Var2.T();
            jy1 jy1Var = a13.a;
            if (zI || objT == jy1Var) {
                objT = new zf2(context, (byte) 4);
                uu5Var2.t0(objT);
            }
            dq4.d(h3bVarO, strD0, ayc.q(sr9VarH, false, null, null, (et5) objT, 15), null, null, 0.0f, null, uu5Var2, 8, 120);
            h3b h3bVarO2 = ck7.O(R.drawable.ic_simkl_brand_square, 0, uu5Var2);
            String strD1 = ual.d0(R.string.cd_simkl, uu5Var2);
            sr9 sr9VarH2 = b3.h(8.0f, 8.0f, 8.0f, 8.0f, ttf.p(pr9Var, 44.0f));
            boolean zI2 = uu5Var2.i(context);
            Object objT2 = uu5Var2.T();
            if (zI2 || objT2 == jy1Var) {
                objT2 = new zf2(context, (byte) 5);
                uu5Var2.t0(objT2);
            }
            dq4.d(h3bVarO2, strD1, ayc.q(sr9VarH2, false, null, null, (et5) objT2, 15), null, null, 0.0f, null, uu5Var2, 8, 120);
            h3b h3bVarO3 = ck7.O(R.drawable.ic_mdblist_brand_square, 0, uu5Var2);
            String strD2 = ual.d0(R.string.cd_mdblist, uu5Var2);
            sr9 sr9VarH3 = b3.h(8.0f, 8.0f, 8.0f, 8.0f, ttf.p(pr9Var, 44.0f));
            boolean zI3 = uu5Var2.i(context);
            Object objT3 = uu5Var2.T();
            if (zI3 || objT3 == jy1Var) {
                objT3 = new zf2(context, (byte) 6);
                uu5Var2.t0(objT3);
            }
            dq4.d(h3bVarO3, strD2, ayc.q(sr9VarH3, false, null, null, (et5) objT3, 15), null, null, 0.0f, null, uu5Var2, 8, 120);
            h3b h3bVarO4 = ck7.O(R.drawable.ic_wetrakr_brand_square, 0, uu5Var2);
            String strD3 = ual.d0(R.string.cd_wetrakr, uu5Var2);
            sr9 sr9VarH4 = b3.h(8.0f, 8.0f, 8.0f, 8.0f, ttf.p(pr9Var, 44.0f));
            boolean zI4 = uu5Var2.i(context);
            Object objT4 = uu5Var2.T();
            if (zI4 || objT4 == jy1Var) {
                objT4 = new zf2(context, (byte) 7);
                uu5Var2.t0(objT4);
            }
            dq4.d(h3bVarO4, strD3, ayc.q(sr9VarH4, false, null, null, (et5) objT4, 15), null, null, 0.0f, null, uu5Var2, 8, 120);
            h3b h3bVarO5 = ck7.O(R.drawable.ic_tmdb, 0, uu5Var2);
            String strD4 = ual.d0(R.string.cd_tmdb, uu5Var2);
            sr9 sr9VarH5 = b3.h(8.0f, 8.0f, 8.0f, 8.0f, ttf.p(pr9Var, 44.0f));
            boolean zI5 = uu5Var2.i(context);
            Object objT5 = uu5Var2.T();
            if (zI5 || objT5 == jy1Var) {
                objT5 = new zf2(context, (byte) 8);
                uu5Var2.t0(objT5);
            }
            dq4.d(h3bVarO5, strD4, ayc.q(sr9VarH5, false, null, null, (et5) objT5, 15), null, null, 0.0f, null, uu5Var2, 8, 120);
            uu5Var2.r(true);
            pp6 pp6Var = jn4.e;
            sr9 sr9VarG = b3.g(8.0f, 8.0f, 8.0f, 8.0f, pr9Var);
            boolean zI6 = uu5Var2.i(context);
            Object objT6 = uu5Var2.T();
            if (zI6 || objT6 == jy1Var) {
                objT6 = new zf2(context, (byte) 9);
                uu5Var2.t0(objT6);
            }
            sr9 sr9VarG0 = leg.G0(ayc.q(sr9VarG, false, null, null, (et5) objT6, 15), 8.0f, 4.0f);
            xhd xhdVarA2 = uhd.a(pp6Var, qg1Var, uu5Var2, 54);
            int iHashCode3 = Long.hashCode(uu5Var2.U);
            scb scbVarM3 = uu5Var2.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var2, sr9VarG0);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, xhdVarA2);
            tl8.P(e00Var2, uu5Var2, scbVarM3);
            tb2.x(iHashCode3, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF2);
            r4h.b(ual.d0(R.string.streaming_data_provided_by, uu5Var2), null, akd.n(uu5Var2).s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var2).l, uu5Var, 0, 0, 131066);
            ayc.k(uu5Var, ttf.t(pr9Var, 8.0f));
            dq4.d(ck7.O(R.drawable.ic_justwatch, 0, uu5Var), ual.d0(R.string.cd_justwatch, uu5Var), ttf.h(pr9Var, 20.0f), null, null, 0.0f, null, uu5Var, 392, 120);
            uu5Var.r(true);
            r4h.b(ual.e0(R.string.version_format, new Object[]{"2.2.114", 2020114}, uu5Var), null, akd.n(uu5Var).q, null, 0L, null, po5.y, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var).k, uu5Var, 1572864, 0, 131002);
            xhd xhdVarA3 = uhd.a(pp6Var, qg1Var, uu5Var, 54);
            int iHashCode4 = Long.hashCode(uu5Var.U);
            scb scbVarM4 = uu5Var.m();
            sr9 sr9VarF3 = v7h.f0(uu5Var, pr9Var);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, xhdVarA3);
            tl8.P(e00Var2, uu5Var, scbVarM4);
            tb2.x(iHashCode4, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF3);
            String strD5 = ual.d0(R.string.privacy_policy, uu5Var);
            t5h t5hVar = akd.o(uu5Var).l;
            zk4 zk4Var = p6h.g;
            r4h.b(strD5, leg.G0(ayc.q(dtk.g(pr9Var, khd.b(4.0f)), false, null, null, et5Var, 15), 8.0f, 4.0f), ((hc2) uu5Var.k(zk4Var)).i, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var, 0, 0, 131064);
            r4h.b("•", null, akd.n(uu5Var).s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var).l, uu5Var, 6, 0, 131066);
            r4h.b(ual.d0(R.string.terms_and_conditions, uu5Var), leg.G0(ayc.q(dtk.g(pr9Var, khd.b(4.0f)), false, null, null, et5Var2, 15), 8.0f, 4.0f), ((hc2) uu5Var.k(zk4Var)).i, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var).l, uu5Var, 0, 0, 131064);
            uu5Var.r(true);
            r4h.b(ual.d0(R.string.blocked_users_title, uu5Var), leg.G0(ayc.q(dtk.g(pr9Var, khd.b(4.0f)), false, null, null, et5Var3, 15), 8.0f, 4.0f), ((hc2) uu5Var.k(zk4Var)).i, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var).l, uu5Var, 0, 0, 131064);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new hed(et5Var, (Object) et5Var2, (Object) et5Var3, i, (byte) 6);
        }
    }

    public static final ArrayList Z0(List list, boolean z) {
        list.getClass();
        ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            o9f o9fVarA = (o9f) it.next();
            if (edg.x0(o9fVarA.c, "special", true)) {
                o9fVarA = o9f.a(o9fVarA, 0);
            } else if (z && o9fVarA.b == null) {
                o9fVarA = o9f.a(o9fVarA, 1);
            }
            arrayList.add(o9fVarA);
        }
        return arrayList;
    }

    public static final void a(i4 i4Var, gt5 gt5Var, boolean z, wv0 wv0Var, List list, Map map, gt5 gt5Var2, ut5 ut5Var, et5 et5Var, uu5 uu5Var, int i) {
        i4 i4Var2;
        String strB0;
        i4 i4Var3;
        uu5 uu5Var2 = uu5Var;
        gt5Var.getClass();
        uu5Var2.k0(-1204211279);
        int i2 = i | (uu5Var2.e(i4Var.ordinal()) ? 4 : 2) | (uu5Var2.i(gt5Var) ? 32 : 16) | (uu5Var2.h(z) ? 256 : 128) | (uu5Var2.e(wv0Var == null ? -1 : wv0Var.ordinal()) ? 2048 : 1024) | (uu5Var2.g(list) ? 16384 : 8192) | (uu5Var2.g(map) ? 131072 : 65536) | (uu5Var2.i(gt5Var2) ? 1048576 : 524288) | (uu5Var2.i(ut5Var) ? 8388608 : 4194304) | (uu5Var2.i(et5Var) ? 67108864 : 33554432);
        if (uu5Var2.Y(i2 & 1, (38347923 & i2) != 38347922)) {
            uu5Var2.d0();
            if ((i & 1) != 0 && !uu5Var2.D()) {
                uu5Var2.b0();
            }
            uu5Var2.s();
            Object objT = uu5Var2.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = tl8.B(Boolean.FALSE);
                uu5Var2.t0(objT);
            }
            e4a e4aVar = (e4a) objT;
            boolean z2 = (((i2 & 7168) ^ 3072) > 2048 && uu5Var2.e(wv0Var.ordinal())) || (i2 & 3072) == 2048;
            Object objT2 = uu5Var2.T();
            if (z2 || objT2 == jy1Var) {
                objT2 = tl8.B(wv0Var);
                uu5Var2.t0(objT2);
            }
            e4a e4aVar2 = (e4a) objT2;
            i4 i4Var4 = (!z || (i4Var3 = (i4) map.get((wv0) e4aVar2.getValue())) == null) ? i4Var : i4Var3;
            Object objT3 = uu5Var2.T();
            if (objT3 == jy1Var) {
                pw7 pw7VarW = bn1.w();
                if (Build.VERSION.SDK_INT >= 31) {
                    pw7VarW.add(i4.v);
                }
                pw7VarW.add(i4.u);
                pw7VarW.add(i4.w);
                pw7VarW.add(i4.x);
                pw7VarW.add(i4.y);
                pw7VarW.add(i4.z);
                pw7VarW.add(i4.A);
                pw7VarW.add(i4.B);
                pw7VarW.add(i4.C);
                pw7VarW.add(i4.D);
                objT3 = bn1.n(pw7VarW);
                uu5Var2.t0(objT3);
            }
            List list2 = (List) objT3;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
            be0 be0Var = jn4.c;
            pg1 pg1Var = xe8.G;
            bo2 bo2VarA = zn2.a(be0Var, pg1Var, uu5Var2, 0);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarF);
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
            tl8.P(e00Var, uu5Var2, bo2VarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF0);
            sr9 sr9VarF2 = ttf.f(pr9Var, 1.0f);
            Object objT4 = uu5Var2.T();
            if (objT4 == jy1Var) {
                objT4 = new atd(e4aVar, (byte) 24);
                uu5Var2.t0(objT4);
            }
            sr9 sr9VarF1 = leg.F0(ayc.q(sr9VarF2, false, null, null, (et5) objT4, 15), 16.0f);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF3 = v7h.f0(uu5Var2, sr9VarF1);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, xhdVarA);
            tl8.P(e00Var2, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF3);
            jw6 jw6VarB = sy1.g;
            if (jw6VarB == null) {
                iw6 iw6Var = new iw6("Outlined.Colorize", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                h1g h1gVar = new h1g(-72057594037927936L);
                q6b q6bVarJ = b3.j(17.66f, 5.41f, 0.92f, 0.92f);
                q6bVarJ.i(-2.69f, 2.69f);
                q6bVarJ.i(-0.92f, -0.92f);
                q6bVarJ.i(2.69f, -2.69f);
                q6bVarJ.j(17.67f, 3.0f);
                q6bVarJ.e(-0.26f, 0.0f, -0.51f, 0.1f, -0.71f, 0.29f);
                q6bVarJ.i(-3.12f, 3.12f);
                q6bVarJ.i(-1.93f, -1.91f);
                q6bVarJ.i(-1.41f, 1.41f);
                q6bVarJ.i(1.42f, 1.42f);
                q6bVarJ.h(3.0f, 16.25f);
                q6bVarJ.n(21.0f);
                q6bVarJ.g(4.75f);
                q6bVarJ.i(8.92f, -8.92f);
                q6bVarJ.i(1.42f, 1.42f);
                q6bVarJ.i(1.41f, -1.41f);
                q6bVarJ.i(-1.92f, -1.92f);
                q6bVarJ.i(3.12f, -3.12f);
                q6bVarJ.e(0.4f, -0.4f, 0.4f, -1.03f, 0.01f, -1.42f);
                q6bVarJ.i(-2.34f, -2.34f);
                q6bVarJ.e(-0.2f, -0.19f, -0.45f, -0.29f, -0.7f, -0.29f);
                lra.y(q6bVarJ, 6.92f, 19.0f, 5.0f, 17.08f);
                q6bVarJ.i(8.06f, -8.06f);
                bvc.t(q6bVarJ, 1.92f, 1.92f, 6.92f, 19.0f);
                iw6.a(iw6Var, q6bVarJ.a, 0, h1gVar);
                jw6VarB = iw6Var.b();
                sy1.g = jw6VarB;
            }
            zk4 zk4Var = sl8.a;
            rs6.a(jw6VarB, null, ttf.p(pr9Var, 24.0f), ((pl8) uu5Var2.k(zk4Var)).a.s, uu5Var2, 48, 0);
            xj7 xj7VarH = fk2.h(pr9Var, 16.0f, uu5Var2, 1.0f, true);
            bo2 bo2VarA2 = zn2.a(be0Var, pg1Var, uu5Var2, 0);
            int iHashCode3 = Long.hashCode(uu5Var2.U);
            scb scbVarM3 = uu5Var2.m();
            sr9 sr9VarF4 = v7h.f0(uu5Var2, xj7VarH);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, bo2VarA2);
            tl8.P(e00Var2, uu5Var2, scbVarM3);
            tb2.x(iHashCode3, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF4);
            r4h.b(ual.d0(R.string.settings_accent_color, uu5Var2), null, ((pl8) uu5Var2.k(zk4Var)).a.q, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.j, uu5Var, 0, 0, 131066);
            if (z) {
                uu5Var.i0(-1992730348);
                i4Var2 = i4Var;
                strB0 = ual.e0(R.string.settings_accent_per_service_summary, new Object[]{B0(i4Var2, uu5Var), xw0.a(wv0Var).b}, uu5Var);
                uu5Var.r(false);
            } else {
                i4Var2 = i4Var;
                uu5Var.i0(-1992555818);
                strB0 = B0(i4Var2, uu5Var);
                uu5Var.r(false);
            }
            r4h.b(strB0, null, ((hc2) uu5Var.k(p6h.g)).i, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.l, uu5Var, 0, 0, 131066);
            uu5Var.r(true);
            rs6.a(gq4.R(), null, J0(ttf.p(pr9Var, 24.0f), ((Boolean) e4aVar.getValue()).booleanValue(), uu5Var), ((pl8) uu5Var.k(zk4Var)).a.s, uu5Var, 48, 0);
            uu5Var.r(true);
            ul8.f(((Boolean) e4aVar.getValue()).booleanValue(), null, qr4.d(null, 15).a(qr4.f(ayc.o0(200, 0, null, 6), 0.0f, 2)), qr4.m(null, 15).a(qr4.g(ayc.o0(120, 0, et9.a, 2), 0.0f, 2)), null, ul8.N(-1736407425, new uf0(gt5Var2, z, i4Var2, map, et5Var, list, e4aVar2, list2, i4Var4, ut5Var, gt5Var, e4aVar), uu5Var), uu5Var, 1572870, 18);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new fk7(i4Var, gt5Var, z, wv0Var, list, map, gt5Var2, ut5Var, et5Var, i);
        }
    }

    public static final void a0(int i, gt5 gt5Var, uu5 uu5Var, String str, boolean z) {
        boolean z2;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(9291634);
        int i2 = i | (uu5Var2.h(z) ? 4 : 2) | (uu5Var.g(str) ? 32 : 16) | (uu5Var2.i(gt5Var) ? 256 : 128);
        if (uu5Var2.Y(i2 & 1, (i2 & 147) != 146)) {
            boolean zBooleanValue = ((Boolean) uu5Var2.k(n86.a)).booleanValue();
            sr9 sr9VarJ0 = pr9.q;
            if (zBooleanValue) {
                sr9VarJ0 = leg.J0(sr9VarJ0, m26.e, 0.0f, 0.0f, 0.0f, 14);
            }
            if (z) {
                uu5Var2.i0(1929514704);
                h7e.q(str, gt5Var, sr9VarJ0, uu5Var2, (i2 >> 3) & 126);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(1929695062);
                zk4 zk4Var = sl8.a;
                t5h t5hVarA = t5h.a(((pl8) uu5Var2.k(zk4Var)).b.g, 0L, 0L, null, null, 0L, new wie(wl2.c(0.6f, -72057594037927936L), 1065353216L, 4.0f), 0L, null, null, 0, 16769023);
                if (zBooleanValue) {
                    uu5Var2.i0(1929859362);
                    m26.d(ual.d0(R.string.settings, uu5Var2), sr9VarJ0, t5h.a(t5hVarA, ((pl8) uu5Var2.k(zk4Var)).a.o, 0L, null, null, 0L, null, 0L, null, null, 0, 16777214), null, uu5Var2, 0, 8);
                    uu5Var2.r(false);
                    z2 = false;
                } else {
                    uu5Var2.i0(1930114523);
                    z2 = false;
                    r4h.b(ual.d0(R.string.settings, uu5Var2), sr9VarJ0, ((pl8) uu5Var2.k(zk4Var)).a.o, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVarA, uu5Var, 0, 0, 131064);
                    uu5Var2 = uu5Var;
                    uu5Var2.r(false);
                }
                uu5Var2.r(z2);
            }
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new wge(z, str, gt5Var, i);
        }
    }

    public static jqh a1(uu5 uu5Var) {
        s1b s1bVar = hqh.a;
        int iN0 = ((w04) uu5Var.k(x13.e)).N0(4.0f);
        long jB = ((lp7) ((c9k) uu5Var.k(x13.q))).b();
        boolean zE = uu5Var.e(iN0) | uu5Var.e(1) | uu5Var.f(jB);
        Object objT = uu5Var.T();
        if (zE || objT == a13.a) {
            objT = new jqh(iN0, jB);
            uu5Var.t0(objT);
        }
        return (jqh) objT;
    }

    public static final void b(i4 i4Var, wv0 wv0Var, sr9 sr9Var, uu5 uu5Var, int i) {
        int i2;
        dl6 dl6Var = qt.e;
        uu5Var.k0(-1234589213);
        if ((i & 6) == 0) {
            i2 = (uu5Var.e(i4Var.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.e(wv0Var == null ? -1 : wv0Var.ordinal()) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.g(sr9Var) ? 256 : 128;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            sr9 sr9VarG = dtk.g(sr9Var, khd.a);
            if (i4Var == i4.v) {
                uu5Var.i0(-1029254416);
                tn1.a(0, uu5Var, v76.v(sr9VarG, new wjg(9205357640488583168L, j4.b, null, 0), null, 6));
                uu5Var.r(false);
            } else if (i4Var != i4.u) {
                uu5Var.i0(-1029243361);
                ArrayList arrayList = j4.a;
                i4Var.getClass();
                f4 f4VarK = dtk.k(i4Var, true);
                g4 g4Var = f4VarK != null ? new g4(f4VarK.a << 32, f4VarK.b << 32) : null;
                tn1.a(0, uu5Var, v76.w(sr9VarG, g4Var != null ? g4Var.a : -219507188563968L, dl6Var));
                uu5Var.r(false);
            } else if (wv0Var != null) {
                uu5Var.i0(-1029250072);
                tn1.a(0, uu5Var, v76.w(sr9VarG, xw0.a(wv0Var).e << 32, dl6Var));
                uu5Var.r(false);
            } else {
                uu5Var.i0(-1029246507);
                tn1.a(0, uu5Var, v76.v(sr9VarG, new fv7(j4.a, null, 0L, 9187343241974906880L), null, 6));
                uu5Var.r(false);
            }
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new lu((Object) i4Var, (Object) wv0Var, (Object) sr9Var, i, (byte) 24);
        }
    }

    public static final void b0(boolean z, String str, gt5 gt5Var, et5 et5Var, et5 et5Var2, et5 et5Var3, uu5 uu5Var, int i) {
        uu5Var.k0(633099216);
        int i2 = i | (uu5Var.h(z) ? 4 : 2) | (uu5Var.g(str) ? 32 : 16) | (uu5Var.i(gt5Var) ? 256 : 128) | (uu5Var.i(et5Var) ? 2048 : 1024) | (uu5Var.i(et5Var2) ? 16384 : 8192) | (uu5Var.i(et5Var3) ? 131072 : 65536);
        if (uu5Var.Y(i2 & 1, (74899 & i2) != 74898)) {
            boolean zBooleanValue = ((Boolean) uu5Var.k(n86.a)).booleanValue();
            cz2 cz2VarN = ul8.N(-1709492084, new wge(gt5Var, str, z), uu5Var);
            cz2 cz2VarN2 = ul8.N(1082376906, new m65(z, zBooleanValue, et5Var3, et5Var), uu5Var);
            cz2 cz2VarN3 = ul8.N(1372817729, new c2e(z, zBooleanValue, et5Var2), uu5Var);
            s1b s1bVar = nqh.a;
            v60.b(cz2VarN, null, cz2VarN2, cz2VarN3, 0.0f, null, m26.l(nqh.a(((pl8) uu5Var.k(sl8.a)).a.n, uu5Var, 62), uu5Var), null, uu5Var, 3462, 434);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ag(z, str, gt5Var, et5Var, et5Var2, et5Var3, i);
        }
    }

    public static final void b1(Context context, Uri uri) {
        context.getClass();
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("application/gzip");
        intent.putExtra("android.intent.extra.STREAM", uri);
        intent.setClipData(ClipData.newRawUri(null, uri));
        intent.addFlags(1);
        try {
            context.startActivity(Intent.createChooser(intent, null));
        } catch (ActivityNotFoundException unused) {
        }
    }

    public static final void c(i4 i4Var, boolean z, wv0 wv0Var, et5 et5Var, uu5 uu5Var, int i) {
        boolean z2;
        uu5Var.k0(1585381675);
        int i2 = i | (uu5Var.e(i4Var.ordinal()) ? 4 : 2) | (uu5Var.h(z) ? 32 : 16) | (uu5Var.e(wv0Var == null ? -1 : wv0Var.ordinal()) ? 256 : 128) | (uu5Var.i(et5Var) ? 2048 : 1024);
        if (uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            long j = ((pl8) uu5Var.k(sl8.a)).a.q;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarP = ttf.p(pr9Var, 40.0f);
            jhd jhdVar = khd.a;
            sr9 sr9VarQ = ayc.q(dtk.g(sr9VarP, jhdVar).K(z ? ual.d(pr9Var, 2.0f, j, jhdVar) : pr9Var), false, null, null, et5Var, 15);
            wa9 wa9VarC = tn1.c(xe8.y, false);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, pr9Var);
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
            b(i4Var, wv0Var, sr9VarQ, uu5Var, (i2 & 14) | ((i2 >> 3) & 112));
            if (z) {
                uu5Var.i0(-104478784);
                jw6 jw6VarT = ez1.t();
                String strD0 = ual.d0(R.string.item_selected, uu5Var);
                ArrayList arrayList = j4.a;
                i4Var.getClass();
                f4 f4VarK = dtk.k(i4Var, true);
                g4 g4Var = f4VarK != null ? new g4(f4VarK.a << 32, f4VarK.b << 32) : null;
                z2 = true;
                rs6.a(jw6VarT, strD0, ttf.p(pr9Var, 20.0f), g4Var != null ? g4Var.b : -4294967296L, uu5Var, 0, 0);
                uu5Var.r(false);
            } else {
                z2 = true;
                uu5Var.i0(-104225731);
                uu5Var.r(false);
            }
            uu5Var.r(z2);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new s9((Object) i4Var, z, (Object) wv0Var, (Object) et5Var, i, (byte) 23);
        }
    }

    public static final void c0(final do7 do7Var, final float f2, final wb1 wb1Var, final boolean z, final qfe qfeVar, final mge mgeVar, final gce gceVar, final et5 et5Var, final et5 et5Var2, final et5 et5Var3, uu5 uu5Var, final int i) {
        int i2;
        float f3;
        Object bb3Var;
        uu5Var.k0(1644441843);
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(do7Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.d(f2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.i(wb1Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var.h(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= (i & 32768) == 0 ? uu5Var.g(qfeVar) : uu5Var.i(qfeVar) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= (i & 262144) == 0 ? uu5Var.g(mgeVar) : uu5Var.i(mgeVar) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= uu5Var.e(gceVar == null ? -1 : gceVar.ordinal()) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= uu5Var.g("2.2.114") ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= uu5Var.e(2020114) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i2 |= uu5Var.i(et5Var) ? 536870912 : 268435456;
        }
        int i3 = (uu5Var.i(et5Var2) ? (char) 4 : (char) 2) | (uu5Var.i(et5Var3) ? ' ' : (char) 16);
        if (uu5Var.Y(i2 & 1, ((i2 & 306783379) == 306783378 && (i3 & 19) == 18) ? false : true)) {
            Context context = (Context) uu5Var.k(st.b);
            boolean zBooleanValue = ((Boolean) uu5Var.k(n86.a)).booleanValue();
            zk4 zk4Var = v8k.a;
            float f4 = ((Configuration) uu5Var.k(st.a)).screenWidthDp;
            boolean zD = uu5Var.d(f4);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (zD || objT == jy1Var) {
                if (cf4.b(f4, 840.0f) >= 0) {
                    f3 = 64.0f;
                } else {
                    f3 = cf4.b(f4, 600.0f) >= 0 ? 32.0f : 16.0f;
                }
                cf4 cf4Var = new cf4(f3);
                uu5Var.t0(cf4Var);
                objT = cf4Var;
            }
            sr9 sr9VarH0 = leg.H0(ttf.d(pr9.q, 1.0f), ((cf4) objT).q, 0.0f, 2);
            s1b s1bVarM = leg.M(0.0f, zBooleanValue ? f2 + 16.0f + 0.0f : 0.0f, 0.0f, 0.0f, 13);
            ee0 ee0Var = new ee0(24.0f, true, new ds());
            boolean zI = uu5Var.i(wb1Var) | ((i2 & 7168) == 2048) | ((1879048192 & i2) == 536870912) | ((i3 & 14) == 4) | ((3670016 & i2) == 1048576) | ((458752 & i2) == 131072 || ((i2 & 262144) != 0 && uu5Var.i(mgeVar))) | ((57344 & i2) == 16384 || ((i2 & 32768) != 0 && uu5Var.i(qfeVar))) | ((29360128 & i2) == 8388608) | ((234881024 & i2) == 67108864) | uu5Var.i(context) | ((i3 & 112) == 32);
            Object objT2 = uu5Var.T();
            if (zI || objT2 == jy1Var) {
                bb3Var = new bb3(wb1Var, z, et5Var, et5Var2, gceVar, mgeVar, qfeVar, context, et5Var3, (byte) 1);
                uu5Var.t0(bb3Var);
            } else {
                bb3Var = objT2;
            }
            gk7.b(sr9VarH0, do7Var, s1bVarM, ee0Var, null, null, false, null, null, (gt5) bb3Var, uu5Var, ((i2 << 3) & 112) | 24576, 0, 1000);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: vge
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    a7e.c0(do7Var, f2, wb1Var, z, qfeVar, mgeVar, gceVar, et5Var, et5Var2, et5Var3, (uu5) obj, nal.K(i | 1));
                    return woi.a;
                }
            };
        }
    }

    public static final vx5 c1(vx5 vx5Var, float f2) {
        return V0(i1(vx5Var, f2), f2);
    }

    public static final void d(ome omeVar, gt5 gt5Var, uu5 uu5Var, int i) {
        byte b2;
        omeVar.getClass();
        gt5Var.getClass();
        uu5Var.k0(2057342457);
        int i2 = 32;
        int i3 = (uu5Var.g(omeVar) ? 4 : 2) | i | (uu5Var.i(gt5Var) ? 32 : 16);
        boolean z = false;
        boolean z2 = true;
        if (uu5Var.Y(i3 & 1, (i3 & 19) != 18)) {
            sr9 sr9VarH0 = leg.H0(bf3.c0(ttf.f(pr9.q, 1.0f), bf3.a0(uu5Var), false), 16.0f, 0.0f, 2);
            xhd xhdVarA = uhd.a(new ee0(8.0f, true, new ds()), xe8.D, uu5Var, 6);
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
            uu5Var.i0(-2027647184);
            for (h4 h4Var : omeVar.S) {
                long j = (omeVar.f == nz1.q ? h4Var.b : h4Var.c) << i2;
                i4 i4Var = h4Var.a;
                boolean z3 = i4Var == omeVar.Q ? z2 : z;
                String strB0 = B0(i4Var, uu5Var);
                boolean zG = ((i3 & 112) == i2 ? z2 : z) | uu5Var.g(h4Var);
                Object objT = uu5Var.T();
                if (zG || objT == a13.a) {
                    objT = new ghe((Object) gt5Var, (Object) h4Var, (byte) 3);
                    uu5Var.t0(objT);
                }
                h7e.g(z3, (et5) objT, null, false, 3, null, new s1b(5.0f, 5.0f, 5.0f, 5.0f), ul8.N(207245682, new au2(j, strB0, z3), uu5Var), uu5Var, 113246208, 92);
                z = z;
                z2 = true;
                i2 = 32;
            }
            uu5Var.r(z);
            b2 = 1;
            uu5Var.r(true);
        } else {
            b2 = 1;
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ug0(omeVar, gt5Var, i, b2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:118:0x0336  */
    /* JADX WARN: Code duplicated, block: B:119:0x0340  */
    /* JADX WARN: Code duplicated, block: B:121:0x0343  */
    /* JADX WARN: Code duplicated, block: B:157:0x0346 A[SYNTHETIC] */
    public static final void d0(et5 et5Var, final qge qgeVar, final ut5 ut5Var, final kie kieVar, gl glVar, uu5 uu5Var, int i) {
        gl glVar2;
        gl glVar3;
        e4a e4aVar;
        e4a e4aVar2;
        String string;
        String string2;
        List listE1;
        qfe qfeVar;
        qfe qfeVar2;
        Iterator it;
        ArrayList arrayList;
        Integer numValueOf;
        jce jceVar;
        et5Var.getClass();
        qgeVar.getClass();
        ut5Var.getClass();
        uu5Var.k0(-938595748);
        int i2 = i | (uu5Var.i(et5Var) ? 4 : 2) | (uu5Var.g(qgeVar) ? 32 : 16) | (uu5Var.i(ut5Var) ? 256 : 128) | (uu5Var.i(kieVar) ? 2048 : 1024) | 8192;
        if (uu5Var.Y(i2 & 1, (i2 & 9363) != 9362)) {
            uu5Var.d0();
            if ((i & 1) == 0 || uu5Var.D()) {
                wzi wziVarA = zl9.a(uu5Var);
                glVar3 = (gl) d26.R(r1d.a(gl.class), wziVarA, null, (szi) uu5Var.k(zl9.a), v76.I(wziVarA), uu5Var);
            } else {
                uu5Var.b0();
                glVar3 = glVar;
            }
            uu5Var.s();
            e4a e4aVarB = zsk.B(kieVar.i0, uu5Var);
            e4a e4aVarB2 = zsk.B(kieVar.j0, uu5Var);
            e4a e4aVarB3 = zsk.B(glVar3.i, uu5Var);
            Context context = (Context) uu5Var.k(st.b);
            Object[] objArr = new Object[0];
            Object objT = uu5Var.T();
            Object obj = a13.a;
            if (objT == obj) {
                objT = new s1e((byte) 7);
                uu5Var.t0(objT);
            }
            e4a e4aVar3 = (e4a) bf3.W(objArr, (et5) objT, uu5Var, 48);
            Object[] objArr2 = new Object[0];
            Object objT2 = uu5Var.T();
            if (objT2 == obj) {
                objT2 = new s1e((byte) 8);
                uu5Var.t0(objT2);
            }
            final e4a e4aVar4 = (e4a) bf3.W(objArr2, (et5) objT2, uu5Var, 48);
            Object objT3 = uu5Var.T();
            if (objT3 == obj) {
                objT3 = tl8.B(null);
                uu5Var.t0(objT3);
            }
            final e4a e4aVar5 = (e4a) objT3;
            qfe qfeVarQ = q6e.Q((lhe) e4aVarB.getValue(), (rkg) e4aVarB2.getValue(), (zk) e4aVarB3.getValue(), uu5Var);
            boolean zG = uu5Var.g(context) | uu5Var.g(qfeVarQ);
            Object objT4 = uu5Var.T();
            List listN1 = mp4.q;
            if (zG || objT4 == obj) {
                ArrayList arrayList2 = age.a;
                context.getClass();
                ArrayList arrayList3 = age.a;
                ArrayList arrayList4 = new ArrayList();
                int size = arrayList3.size();
                int i3 = 0;
                while (true) {
                    e4aVar = e4aVar3;
                    if (i3 >= size) {
                        break;
                    }
                    Object obj2 = arrayList3.get(i3);
                    int i4 = i3 + 1;
                    ece eceVar = (ece) obj2;
                    ArrayList arrayList5 = arrayList3;
                    if (!age.c.contains(eceVar.a) && z6e.Z(eceVar, qfeVarQ)) {
                        arrayList4.add(obj2);
                    }
                    e4aVar3 = e4aVar;
                    i3 = i4;
                    arrayList3 = arrayList5;
                }
                ArrayList arrayList6 = new ArrayList(rl2.t0(arrayList4, 10));
                int size2 = arrayList4.size();
                int i5 = 0;
                while (i5 < size2) {
                    Object obj3 = arrayList4.get(i5);
                    int i6 = i5 + 1;
                    ece eceVar2 = (ece) obj3;
                    gt5 gt5Var = eceVar2.g;
                    List list = gt5Var != null ? (List) gt5Var.j(qfeVarQ) : null;
                    if (list == null) {
                        list = listN1;
                    }
                    int i7 = size2;
                    Object[] array = list.toArray(new Object[0]);
                    fce fceVar = (fce) jk8.R(eceVar2.a, age.b);
                    gt5 gt5Var2 = fceVar.b;
                    List list2 = gt5Var2 != null ? (List) gt5Var2.j(qfeVarQ) : null;
                    if (list2 == null) {
                        list2 = listN1;
                    }
                    ArrayList arrayList7 = arrayList4;
                    e4a e4aVar6 = e4aVarB;
                    Object[] array2 = list2.toArray(new Object[0]);
                    gce gceVar = eceVar2.a;
                    tge tgeVar = eceVar2.b;
                    Integer num = fceVar.a;
                    if (num != null) {
                        int iIntValue = num.intValue();
                        string = array2.length == 0 ? context.getString(iIntValue) : context.getString(iIntValue, Arrays.copyOf(array2, array2.length));
                    } else {
                        string = null;
                    }
                    String strH0 = z6e.h0(eceVar2, context, qfeVarQ);
                    Integer num2 = eceVar2.d;
                    if (num2 != null) {
                        int iIntValue2 = num2.intValue();
                        string2 = array.length == 0 ? context.getString(iIntValue2) : context.getString(iIntValue2, Arrays.copyOf(array, array.length));
                    } else {
                        string2 = null;
                    }
                    Integer num3 = eceVar2.e;
                    if (num3 != null) {
                        String[] stringArray = context.getResources().getStringArray(num3.intValue());
                        stringArray.getClass();
                        listE1 = ze0.e1(stringArray);
                    } else {
                        listE1 = listN1;
                    }
                    arrayList6.add(new wad(gceVar, tgeVar, strH0, string2, listE1, string));
                    size2 = i7;
                    i5 = i6;
                    arrayList4 = arrayList7;
                    e4aVarB = e4aVar6;
                }
                e4aVar2 = e4aVarB;
                uu5Var.t0(arrayList6);
                objT4 = arrayList6;
            } else {
                e4aVar = e4aVar3;
                e4aVar2 = e4aVarB;
            }
            List list3 = (List) objT4;
            boolean zG2 = uu5Var.g((String) e4aVar4.getValue()) | uu5Var.g(list3);
            Object objT5 = uu5Var.T();
            if (zG2 || objT5 == obj) {
                if (xcg.X0((String) e4aVar4.getValue())) {
                    qfeVar = qfeVarQ;
                } else {
                    z1d z1dVar = jhe.a;
                    String str = (String) e4aVar4.getValue();
                    str.getClass();
                    list3.getClass();
                    ArrayList arrayListB = jhe.b(str);
                    ArrayList arrayList8 = new ArrayList();
                    Iterator it2 = list3.iterator();
                    while (it2.hasNext()) {
                        wad wadVar = (wad) it2.next();
                        String str2 = wadVar.c;
                        String str3 = wadVar.d;
                        List list4 = wadVar.e;
                        z1d z1dVar2 = jhe.a;
                        if (arrayListB.isEmpty()) {
                            arrayList = arrayListB;
                            qfeVar2 = qfeVarQ;
                            it = it2;
                        } else {
                            qfeVar2 = qfeVarQ;
                            ArrayList arrayListB2 = jhe.b(str2);
                            it = it2;
                            ArrayList arrayList9 = new ArrayList();
                            Iterator it3 = list4.iterator();
                            while (it3.hasNext()) {
                                vl2.x0(arrayList9, jhe.b((String) it3.next()));
                                str2 = str2;
                            }
                            String str4 = str2;
                            List listB = str3 != null ? jhe.b(str3) : listN1;
                            int size3 = arrayListB.size();
                            int iIntValue3 = 0;
                            int i8 = 0;
                            while (true) {
                                if (i8 >= size3) {
                                    arrayList = arrayListB;
                                    numValueOf = Integer.valueOf((iIntValue3 * 1000) - str4.length());
                                    break;
                                }
                                Object obj4 = arrayListB.get(i8);
                                i8++;
                                arrayList = arrayListB;
                                String str5 = (String) obj4;
                                int i9 = size3;
                                ArrayList arrayList10 = arrayListB2;
                                ArrayList arrayList11 = arrayList9;
                                Integer num4 = (Integer) ql2.U0(ze0.M0(new Integer[]{jhe.a(300, str5, arrayListB2), jhe.a(200, str5, arrayList9), jhe.a(100, str5, listB)}));
                                if (num4 != null) {
                                    iIntValue3 += num4.intValue();
                                    size3 = i9;
                                    arrayListB = arrayList;
                                    arrayListB2 = arrayList10;
                                    arrayList9 = arrayList11;
                                }
                            }
                            if (numValueOf != null) {
                                jceVar = new jce(wadVar, numValueOf.intValue());
                            } else {
                                jceVar = null;
                            }
                            if (jceVar != null) {
                                arrayList8.add(jceVar);
                            }
                            qfeVarQ = qfeVar2;
                            it2 = it;
                            arrayListB = arrayList;
                        }
                        numValueOf = null;
                        if (numValueOf != null) {
                            jceVar = new jce(wadVar, numValueOf.intValue());
                        } else {
                            jceVar = null;
                        }
                        if (jceVar != null) {
                            arrayList8.add(jceVar);
                        }
                        qfeVarQ = qfeVar2;
                        it2 = it;
                        arrayListB = arrayList;
                    }
                    qfeVar = qfeVarQ;
                    listN1 = ql2.n1(arrayList8, new fvc((byte) 24));
                }
                Object obj5 = listN1;
                uu5Var.t0(obj5);
                objT5 = obj5;
            } else {
                qfeVar = qfeVarQ;
            }
            final List list5 = (List) objT5;
            boolean zI = uu5Var.i(kieVar) | uu5Var.i(context);
            Object objT6 = uu5Var.T();
            if (zI || objT6 == obj) {
                objT6 = new fhe(kieVar, context, null, (byte) 0);
                uu5Var.t0(objT6);
            }
            jn4.h((ut5) objT6, uu5Var, woi.a);
            boolean z = ((lhe) e4aVar2.getValue()).c;
            boolean zI2 = uu5Var.i(kieVar);
            Object objT7 = uu5Var.T();
            if (zI2 || objT7 == obj) {
                objT7 = new o31(kieVar, (byte) 10);
                uu5Var.t0(objT7);
            }
            P(0, (et5) objT7, uu5Var, z);
            final e4a e4aVar7 = e4aVar;
            final qfe qfeVar3 = qfeVar;
            final mge mgeVarO = q6e.O(kieVar, (lhe) e4aVar2.getValue(), qfeVar3, qgeVar, null, uu5Var);
            final do7 do7VarA = fo7.a(0, 3, uu5Var);
            gce gceVar2 = (gce) e4aVar5.getValue();
            Object objT8 = uu5Var.T();
            if (objT8 == obj) {
                objT8 = new atd(e4aVar5, (byte) 23);
                uu5Var.t0(objT8);
            }
            z(gceVar2, do7VarA, (et5) objT8, uu5Var, 384);
            final boolean zBooleanValue = ((Boolean) uu5Var.k(n86.a)).booleanValue();
            uu5Var.f0(-47317923, Boolean.valueOf(((Boolean) e4aVar7.getValue()).booleanValue() && !list5.isEmpty()));
            Object[] objArr3 = new Object[0];
            pq6 pq6Var = do7.w;
            Object objT9 = uu5Var.T();
            if (objT9 == obj) {
                objT9 = new s1e((byte) 10);
                uu5Var.t0(objT9);
            }
            final do7 do7Var = (do7) bf3.Y(objArr3, pq6Var, (et5) objT9, uu5Var, 384);
            uu5Var.r(false);
            final e4a e4aVar8 = e4aVar2;
            m26.b(n86.q(uu5Var), ((Boolean) e4aVar7.getValue()).booleanValue() ? do7Var : do7VarA, ul8.N(-1589150386, new hed(e4aVar4, e4aVar7, et5Var, (byte) 9), uu5Var), v76.w(ttf.d(pr9.q, 1.0f), ((pl8) uu5Var.k(sl8.a)).a.n, qt.e), ul8.N(2036618728, new wt5() { // from class: zge
                @Override // defpackage.wt5
                public final Object n(Object obj6, Object obj7, Object obj8, Object obj9) {
                    int i10;
                    kie kieVar2 = kieVar;
                    fc0 fc0Var = kieVar2.W;
                    do2 do2Var = (do2) obj6;
                    cf4 cf4Var = (cf4) obj7;
                    uu5 uu5Var2 = (uu5) obj8;
                    int iIntValue4 = ((Integer) obj9).intValue();
                    do2Var.getClass();
                    if ((iIntValue4 & 6) == 0) {
                        i10 = (uu5Var2.g(do2Var) ? 4 : 2) | iIntValue4;
                    } else {
                        i10 = iIntValue4;
                    }
                    if ((iIntValue4 & 48) == 0) {
                        i10 |= uu5Var2.d(cf4Var.q) ? 32 : 16;
                    }
                    boolean zY = uu5Var2.Y(i10 & 1, (i10 & 147) != 146);
                    woi woiVar = woi.a;
                    if (!zY) {
                        uu5Var2.b0();
                        return woiVar;
                    }
                    e4a e4aVar9 = e4aVar7;
                    boolean zBooleanValue2 = ((Boolean) e4aVar9.getValue()).booleanValue();
                    pr9 pr9Var = pr9.q;
                    e4a e4aVar10 = e4aVar5;
                    jy1 jy1Var = a13.a;
                    if (zBooleanValue2) {
                        uu5Var2.i0(-2094403889);
                        e4a e4aVar11 = e4aVar4;
                        String str6 = (String) e4aVar11.getValue();
                        boolean zG3 = uu5Var2.g(e4aVar9) | uu5Var2.g(e4aVar11);
                        ut5 ut5Var2 = ut5Var;
                        boolean zG4 = zG3 | uu5Var2.g(ut5Var2);
                        Object objT10 = uu5Var2.T();
                        if (zG4 || objT10 == jy1Var) {
                            objT10 = new gyb(ut5Var2, e4aVar9, e4aVar11, e4aVar10, false, (byte) 8);
                            uu5Var2.t0(objT10);
                        }
                        h7e.r(str6, list5, (gt5) objT10, do2Var.b(1.0f, pr9Var, true), do7Var, cf4Var.q, uu5Var2, (i10 << 12) & 458752);
                        uu5Var2.r(false);
                        return woiVar;
                    }
                    uu5Var2.i0(-2093716774);
                    uu5Var2.r(false);
                    if (zBooleanValue) {
                        uu5Var2.i0(-2093537222);
                    } else {
                        bvc.p(16.0f, -1314461184, uu5Var2, uu5Var2, pr9Var);
                    }
                    uu5Var2.r(false);
                    float f2 = cf4Var.q;
                    e4a e4aVar12 = e4aVar8;
                    wb1 wb1Var = ((lhe) e4aVar12.getValue()).a;
                    boolean z2 = ((lhe) e4aVar12.getValue()).b;
                    gce gceVar3 = (gce) e4aVar10.getValue();
                    fc0Var.getClass();
                    fc0Var.getClass();
                    boolean zI3 = uu5Var2.i(kieVar2) | uu5Var2.g(e4aVar12);
                    qge qgeVar2 = qgeVar;
                    boolean zI4 = zI3 | uu5Var2.i(qgeVar2);
                    Object objT11 = uu5Var2.T();
                    if (zI4 || objT11 == jy1Var) {
                        objT11 = new etd(kieVar2, qgeVar2, e4aVar12, (byte) 4);
                        uu5Var2.t0(objT11);
                    }
                    et5 et5Var2 = (et5) objT11;
                    boolean zI5 = uu5Var2.i(kieVar2);
                    Object objT12 = uu5Var2.T();
                    if (zI5 || objT12 == jy1Var) {
                        objT12 = new o31(kieVar2, (byte) 9);
                        uu5Var2.t0(objT12);
                    }
                    a7e.c0(do7VarA, f2, wb1Var, z2, qfeVar3, mgeVarO, gceVar3, et5Var2, (et5) objT12, qgeVar2.m, uu5Var2, i10 & 112);
                    return woiVar;
                }
            }, uu5Var), uu5Var, 24960);
            glVar2 = glVar3;
        } else {
            uu5Var.b0();
            glVar2 = glVar;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new czb(et5Var, qgeVar, ut5Var, kieVar, glVar2, i);
        }
    }

    public static final vx5 d1(vx5 vx5Var, float f2, float f3) {
        return V0(i1(vx5Var, f2), f3);
    }

    public static final void e(iu7 iu7Var, et5 et5Var, uu5 uu5Var, int i) {
        uu5 uu5Var2;
        byte b2;
        uja ujaVar;
        uja ujaVar2;
        String strL;
        long j;
        et5 et5Var2 = et5Var;
        iu7Var.getClass();
        v2 v2Var = iu7Var.a;
        uu5Var.k0(765323910);
        int i2 = i | (uu5Var.g(iu7Var) ? 4 : 2) | (uu5Var.i(et5Var2) ? 32 : 16);
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            Iterator<E> it = v2Var.iterator();
            Object next = null;
            if (it.hasNext()) {
                ujaVar = ((gu7) it.next()).d;
                while (it.hasNext()) {
                    uja ujaVar3 = ((gu7) it.next()).d;
                    if (ujaVar.compareTo(ujaVar3) < 0) {
                        ujaVar = ujaVar3;
                    }
                }
            } else {
                ujaVar = null;
            }
            if (ujaVar == null) {
                ujaVar = uja.q;
            }
            uja ujaVar4 = ujaVar;
            uu5Var.i0(1036877134);
            ArrayList arrayList = new ArrayList();
            Iterator<E> it2 = v2Var.iterator();
            while (true) {
                boolean zHasNext = it2.hasNext();
                ujaVar2 = uja.t;
                if (!zHasNext) {
                    break;
                }
                Object next2 = it2.next();
                gu7 gu7Var = (gu7) next2;
                if (gu7Var.b != null && gu7Var.d.compareTo(ujaVar2) >= 0) {
                    arrayList.add(next2);
                }
            }
            Iterator it3 = arrayList.iterator();
            if (it3.hasNext()) {
                next = it3.next();
                if (it3.hasNext()) {
                    uja ujaVar5 = ((gu7) next).d;
                    while (true) {
                        Object next3 = it3.next();
                        uja ujaVar6 = ((gu7) next3).d;
                        if (ujaVar5.compareTo(ujaVar6) < 0) {
                            next = next3;
                            ujaVar5 = ujaVar6;
                        }
                        if (!it3.hasNext()) {
                            break;
                        } else {
                            et5Var2 = et5Var;
                        }
                    }
                }
            }
            gu7 gu7Var2 = (gu7) next;
            if (gu7Var2 != null) {
                uu5Var.i0(713628075);
                strL = Y0(gu7Var2.a, uu5Var) + ": " + gu7Var2.b + " / " + gu7Var2.c;
                uu5Var.r(false);
            } else {
                strL = cg5.l(uu5Var, 713760910, R.string.usage_subtitle, uu5Var, false);
            }
            String str = strL;
            uu5Var.r(false);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF0 = leg.F0(ayc.q(ttf.f(pr9Var, 1.0f), false, null, null, et5Var2, 15), 16.0f);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var, 48);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarF0);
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
            tl8.P(e00Var, uu5Var, xhdVarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var, numValueOf);
            tl8.K(uu5Var);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var, sr9VarF1);
            rs6.a(ez1.w(), null, ttf.p(pr9Var, 24.0f), akd.n(uu5Var).s, uu5Var, 48, 0);
            xj7 xj7VarH = fk2.h(pr9Var, 16.0f, uu5Var, 1.0f, true);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var, xj7VarH);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, bo2VarA);
            tl8.P(e00Var2, uu5Var, scbVarM2);
            tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF2);
            r4h.b(ual.d0(R.string.usage_title, uu5Var), null, akd.n(uu5Var).q, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var).j, uu5Var, 0, 0, 131066);
            t5h t5hVar = akd.o(uu5Var).l;
            if (ujaVar4.compareTo(ujaVar2) >= 0) {
                uu5Var.i0(1230897904);
                uu5Var.r(false);
                j = ujaVar4.compareTo(uja.u) >= 0 ? -7536924575137792L : -114349209288704L;
            } else {
                uu5Var.i0(1231015952);
                j = akd.n(uu5Var).s;
                uu5Var.r(false);
            }
            r4h.b(str, null, j, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var, 0, 0, 131066);
            uu5Var2 = uu5Var;
            b2 = 1;
            uu5Var2.r(true);
            rs6.a(lt4.H(), null, ttf.p(pr9Var, 24.0f), akd.n(uu5Var2).s, uu5Var2, 48, 0);
            uu5Var2.r(true);
        } else {
            uu5Var2 = uu5Var;
            b2 = 1;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new nge(iu7Var, et5Var, i, b2);
        }
    }

    public static final void e0(String str, et5 et5Var, uu5 uu5Var, int i) {
        str.getClass();
        et5Var.getClass();
        uu5Var.k0(761740134);
        byte b2 = 4;
        int i2 = (uu5Var.g(str) ? 4 : 2) | i | (uu5Var.i(et5Var) ? 32 : 16);
        byte b3 = 0;
        byte b4 = 1;
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            zk4 zk4Var = sl8.a;
            cz2 cz2VarN = ul8.N(-2121561310, new i26(str, t5h.a(((pl8) uu5Var.k(zk4Var)).b.g, 0L, 0L, null, null, 0L, new wie(wl2.c(0.6f, -72057594037927936L), 1065353216L, 4.0f), 0L, null, null, 0, 16769023), b4), uu5Var);
            cz2 cz2VarN2 = ul8.N(1588634336, new dhe(et5Var, b3), uu5Var);
            s1b s1bVar = nqh.a;
            v60.b(cz2VarN, null, cz2VarN2, null, 0.0f, null, m26.l(nqh.a(((pl8) uu5Var.k(zk4Var)).a.n, uu5Var, 62), uu5Var), null, uu5Var, 390, 442);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new xz5(str, et5Var, i, b2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x006b  */
    public static final euf e1(int i, int i2, String str, List list, boolean z) {
        boolean z2;
        list.getClass();
        if (list.isEmpty()) {
            return null;
        }
        int iIntValue = ((Number) ((k3b) ql2.K0(list)).t).intValue();
        int iIntValue2 = ((Number) ((k3b) ql2.S0(list)).t).intValue();
        int size = list.size();
        if (2 <= size && size < 11) {
            if (list.isEmpty()) {
                z2 = (iIntValue2 - iIntValue) + 1 == list.size();
            } else {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        if ((iIntValue2 - iIntValue) + 1 == list.size()) {
                        }
                    } else if (((Number) ((k3b) it.next()).q).intValue() == ((Number) ((k3b) ql2.K0(list)).q).intValue()) {
                    }
                }
            }
        }
        return new euf(i, i2, str, z, list.size(), z2 ? Integer.valueOf(iIntValue) : null, z2 ? Integer.valueOf(iIntValue2) : null);
    }

    public static final void f(int i, int i2, et5 et5Var, uu5 uu5Var, sr9 sr9Var, boolean z) {
        int i3;
        sr9 sr9Var2;
        long jC;
        long jC2;
        uu5 uu5Var2 = uu5Var;
        et5Var.getClass();
        uu5Var2.k0(577775610);
        if ((i & 6) == 0) {
            i3 = (uu5Var2.h(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i3 | (uu5Var2.i(et5Var) ? 32 : 16);
        int i5 = i2 & 4;
        if (i5 != 0) {
            i4 |= 384;
        } else if ((i & 384) == 0) {
            i4 |= uu5Var.g(sr9Var) ? 256 : 128;
        }
        if (uu5Var2.Y(i4 & 1, (i4 & 147) != 146)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9Var3 = i5 != 0 ? pr9Var : sr9Var;
            boolean zW0 = W0(uu5Var2);
            if (z) {
                jC = wl2.c(0.4f, -62572747175231488L);
            } else {
                jC = zW0 ? wl2.c(0.13f, -4294967296L) : wl2.c(0.11f, -72057594037927936L);
            }
            long j = jC;
            if (z) {
                jC2 = wl2.c(0.07f, -62572747175231488L);
            } else {
                jC2 = zW0 ? wl2.c(0.022f, -4294967296L) : wl2.c(0.012f, -72057594037927936L);
            }
            sr9 sr9VarG0 = leg.G0(ayc.q(bv3.r(v76.w(b3.h(16.0f, 16.0f, 16.0f, 16.0f, ttf.f(sr9Var3, 1.0f)), jC2, qt.e), new xa(j, (byte) 24)), false, null, null, et5Var, 15), 15.0f, 14.0f);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarG0);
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
            s(6, uu5Var2);
            ayc.k(uu5Var2, ttf.t(pr9Var, 13.0f));
            xj7 xj7Var = new xj7(1.0f, true);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, xj7Var);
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
            String strD0 = ual.d0(R.string.sync_picker_drive_name, uu5Var2);
            zk4 zk4Var = sl8.a;
            r4h.b(strD0, null, ((pl8) uu5Var2.k(zk4Var)).a.q, null, qt.C(15.5d), null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var2, 1597440, 0, 262058);
            r4h.b(fk2.l(3.0f, R.string.sync_picker_drive_desc, uu5Var2, uu5Var2, pr9Var), null, ((pl8) uu5Var2.k(zk4Var)).a.s, null, qt.C(12.5d), null, null, 0L, null, null, qt.D(17), 0, false, 0, 0, null, null, uu5Var, 24576, 48, 260074);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
            ayc.k(uu5Var2, ttf.t(pr9Var, 13.0f));
            t(i4 & 14, uu5Var2, z);
            uu5Var2.r(true);
            sr9Var2 = sr9Var3;
        } else {
            uu5Var2.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new cda(z, et5Var, sr9Var2, i, i2);
        }
    }

    public static final void f0(boe boeVar, ome omeVar, tme tmeVar, et5 et5Var, sr9 sr9Var, et5 et5Var2, uu5 uu5Var, int i) {
        sr9 sr9Var2;
        ome omeVar2;
        tme tmeVar2;
        boeVar.getClass();
        omeVar.getClass();
        tmeVar.getClass();
        et5Var.getClass();
        uu5Var.k0(427958528);
        int i2 = i | (uu5Var.e(boeVar.ordinal()) ? 4 : 2) | (uu5Var.g(omeVar) ? 32 : 16) | (uu5Var.i(tmeVar) ? 256 : 128) | (uu5Var.i(et5Var2) ? 131072 : 65536);
        if (uu5Var.Y(i2 & 1, (74899 & i2) != 74898)) {
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = tl8.B(null);
                uu5Var.t0(objT);
            }
            e4a e4aVar = (e4a) objT;
            final boolean zF = g06.f(uu5Var);
            final int iN0 = ((w04) uu5Var.k(x13.e)).N0(4.0f);
            sr9Var2 = sr9Var;
            sr9 sr9VarJ = ttf.j(sr9Var2, 0.0f, 320.0f, 1);
            boolean zH = uu5Var.h(zF) | uu5Var.e(iN0);
            Object objT2 = uu5Var.T();
            if (zH || objT2 == jy1Var) {
                objT2 = new gt5() { // from class: cne
                    @Override // defpackage.gt5
                    public final Object j(Object obj) {
                        ((n00) obj).getClass();
                        return zF ? rn3.e0(wr4.b, h15.b) : rn3.e0(qr4.f(ayc.o0(180, 0, null, 6), 0.0f, 2).a(qr4.n(ayc.o0(180, 0, null, 6), new c06(iN0))), qr4.g(ayc.o0(90, 0, null, 6), 0.0f, 2));
                    }
                };
                uu5Var.t0(objT2);
            }
            omeVar2 = omeVar;
            tmeVar2 = tmeVar;
            rn3.b(boeVar, sr9VarJ, (gt5) objT2, null, "share-panel", null, ul8.N(-492616818, new rj1((Object) omeVar, (Object) tmeVar, (Object) et5Var, (Object) et5Var2, (Object) e4aVar, (byte) 12), uu5Var), uu5Var, (i2 & 14) | 1597440, 40);
            ick.c(n86.d.a(null), ul8.N(605008960, new hed(e4aVar, omeVar2, tmeVar2, (byte) 12), uu5Var), uu5Var, 56);
        } else {
            sr9Var2 = sr9Var;
            omeVar2 = omeVar;
            tmeVar2 = tmeVar;
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new pg0(boeVar, omeVar2, tmeVar2, et5Var, sr9Var2, et5Var2, i);
        }
    }

    public static final List f1(List list, List list2) {
        ArrayList arrayList;
        List listG1 = g1(list);
        if (!listG1.isEmpty()) {
            return listG1;
        }
        if (list2 != null) {
            arrayList = new ArrayList(rl2.t0(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((nlh) it.next()).a);
            }
        } else {
            arrayList = null;
        }
        return g1(arrayList);
    }

    public static final void g(String str, String str2, uu5 uu5Var, int i) {
        String str3;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-1635721296);
        int i2 = i | (uu5Var2.g(str) ? 4 : 2) | (uu5Var2.g(str2) ? 32 : 16);
        if (uu5Var2.Y(i2 & 1, (i2 & 19) != 18)) {
            sr9 sr9VarF = ttf.f(pr9.q, 1.0f);
            xhd xhdVarA = uhd.a(jn4.g, xe8.D, uu5Var2, 6);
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
            tl8.P(akd.w, uu5Var2, sr9VarF0);
            zk4 zk4Var = sl8.a;
            r4h.b(str, null, ((pl8) uu5Var2.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.l, uu5Var, i2 & 14, 0, 131066);
            str3 = str2;
            r4h.b(str3, null, ((pl8) uu5Var.k(zk4Var)).a.q, null, 0L, null, po5.y, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.l, uu5Var, ((i2 >> 3) & 14) | 1572864, 0, 131002);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
        } else {
            str3 = str2;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new hz0(str, str3, i, (byte) 6);
        }
    }

    public static final void g0(boe boeVar, boolean z, boolean z2, ea6 ea6Var, sr9 sr9Var, gt5 gt5Var, uu5 uu5Var, int i) {
        uu5 uu5Var2 = uu5Var;
        boeVar.getClass();
        gt5Var.getClass();
        uu5Var2.k0(2096711260);
        boolean z3 = z2;
        int i2 = i | (uu5Var2.e(boeVar.ordinal()) ? 4 : 2) | (uu5Var2.h(z) ? 32 : 16) | (uu5Var2.h(z3) ? 256 : 128) | (uu5Var2.g(ea6Var) ? 2048 : 1024) | (uu5Var2.g(sr9Var) ? 16384 : 8192) | (uu5Var2.i(gt5Var) ? 131072 : 65536);
        byte b2 = 1;
        if (uu5Var2.Y(i2 & 1, (74899 & i2) != 74898)) {
            cn2 cn2Var = ((pl8) uu5Var2.k(sl8.a)).a;
            uu5Var2 = uu5Var;
            sr9 sr9VarF0 = leg.F0(n86.k(dtk.g(ttf.h(sr9Var, 50.0f), khd.a), ea6Var, true, 25.0f, cn2Var.G, cn2Var.B, uu5Var, ((i2 >> 6) & 112) | 3456), 4.0f);
            xhd xhdVarA = uhd.a(new ee0(4.0f, true, new ds()), xe8.D, uu5Var2, 6);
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
            tl8.P(akd.y, uu5Var2, xhdVarA);
            tl8.P(akd.x, uu5Var2, scbVarM);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF1);
            uu5Var2.i0(1006472271);
            ws4 ws4Var = boe.u;
            g2 g2VarE = tb2.e(ws4Var, ws4Var);
            while (g2VarE.hasNext()) {
                boe boeVar2 = (boe) g2VarE.next();
                boolean z4 = z && boeVar2 == boeVar;
                boolean zE = ((458752 & i2) == 131072) | uu5Var2.e(boeVar2.ordinal());
                Object objT = uu5Var2.T();
                if (zE || objT == a13.a) {
                    objT = new ghe(gt5Var, boeVar2, b2);
                    uu5Var2.t0(objT);
                }
                t0(boeVar2, z3, z4, (et5) objT, uu5Var2, (i2 >> 3) & 112);
                z3 = z2;
            }
            uu5Var2.r(false);
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new vd(boeVar, z, z2, ea6Var, sr9Var, gt5Var, i);
        }
    }

    public static final List g1(List list) {
        if (list == null) {
            list = mp4.q;
        }
        ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String upperCase = xcg.y1((String) it.next()).toString().toUpperCase(Locale.ROOT);
            upperCase.getClass();
            arrayList.add(upperCase);
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            String str = (String) obj;
            if (str.length() == 2) {
                int i2 = 0;
                while (true) {
                    if (i2 >= str.length()) {
                        arrayList2.add(obj);
                        break;
                    }
                    char cCharAt = str.charAt(i2);
                    if ('A' > cCharAt || cCharAt >= '[') {
                        break;
                    }
                    i2++;
                }
            }
        }
        return ql2.F0(arrayList2);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0079  */
    /* JADX WARN: Code duplicated, block: B:39:0x007b  */
    /* JADX WARN: Code duplicated, block: B:42:0x0084 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x0086  */
    /* JADX WARN: Code duplicated, block: B:44:0x0089  */
    /* JADX WARN: Code duplicated, block: B:47:0x0098  */
    /* JADX WARN: Code duplicated, block: B:48:0x009a  */
    /* JADX WARN: Code duplicated, block: B:51:0x009f  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:57:0x00af  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:61:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:64:0x0157  */
    /* JADX WARN: Code duplicated, block: B:65:0x015b  */
    /* JADX WARN: Code duplicated, block: B:68:0x016c  */
    /* JADX WARN: Code duplicated, block: B:69:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:71:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:72:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:74:0x027a  */
    /* JADX WARN: Code duplicated, block: B:77:0x0284  */
    /* JADX WARN: Code duplicated, block: B:79:? A[RETURN, SYNTHETIC] */
    public static final void h(final long j, final jw6 jw6Var, final String str, final boolean z, final gt5 gt5Var, String str2, uu5 uu5Var, final int i, final int i2) {
        String str3;
        boolean z2;
        final String str4;
        f0d f0dVarW;
        String str5;
        pr9 pr9Var;
        boolean z3;
        boolean z4;
        boolean z5;
        Object objT;
        byte b2;
        int i3;
        boolean z6;
        za7 za7Var;
        String str6;
        boolean z7;
        pr9 pr9Var2;
        float f2;
        float f3;
        float f4;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-1055760795);
        int i4 = i | (uu5Var2.f(j) ? 4 : 2);
        if ((i & 48) == 0) {
            i4 |= uu5Var2.g(jw6Var) ? 32 : 16;
        }
        int i5 = i4 | (uu5Var2.g(str) ? 256 : 128) | (uu5Var2.h(z) ? 2048 : 1024) | (uu5Var2.i(gt5Var) ? 16384 : 8192);
        int i6 = i2 & 32;
        if (i6 == 0) {
            if ((i & 196608) == 0) {
                str3 = str2;
                i5 |= uu5Var2.g(str3) ? 131072 : 65536;
            }
            if ((74899 & i5) != 74898) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (uu5Var2.Y(i5 & 1, z2)) {
                if (i6 != 0) {
                    str5 = null;
                } else {
                    str5 = str3;
                }
                pr9Var = pr9.q;
                sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
                if ((57344 & i5) == 16384) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if ((i5 & 7168) == 2048) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = z3 | z4;
                objT = uu5Var2.T();
                b2 = 9;
                if (z5 || objT == a13.a) {
                    objT = new sk(b2, gt5Var, z);
                    uu5Var2.t0(objT);
                }
                i3 = i5;
                sr9 sr9VarH0 = leg.H0(ayc.q(sr9VarF, false, null, null, (et5) objT, 15), 0.0f, 12.0f, 1);
                xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
                int iHashCode = Long.hashCode(uu5Var2.U);
                scb scbVarM = uu5Var2.m();
                sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarH0);
                u03.d.getClass();
                uu5Var2.m0();
                z6 = uu5Var2.T;
                za7Var = ci7.l0;
                if (z6) {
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
                float f5 = r9g.a;
                sr9 sr9VarP = ttf.p(pr9Var, 20.0f);
                jhd jhdVar = khd.a;
                sr9 sr9VarD = ual.d(v76.w(sr9VarP, j, jhdVar), 1.5f, wl2.c(0.5f, -4294967296L), jhdVar);
                wa9 wa9VarC = tn1.c(xe8.y, false);
                int iHashCode2 = Long.hashCode(uu5Var2.U);
                scb scbVarM2 = uu5Var2.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarD);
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
                if (str5 != null) {
                    uu5Var2.i0(-453044203);
                    z7 = true;
                    r4h.b(str5, null, -4294967296L, null, qt.D(10), null, po5.A, 0L, null, new xyg(3), 0L, 0, false, 1, 0, null, null, uu5Var2, ((i3 >> 15) & 14) | 1597824, 24576, 244650);
                    str6 = str5;
                    uu5Var2.r(false);
                    pr9Var2 = pr9Var;
                    f2 = 1.0f;
                    f3 = 12.0f;
                    f4 = 20.0f;
                } else {
                    str6 = str5;
                    z7 = true;
                    if (jw6Var != null) {
                        uu5Var2.i0(-452718827);
                        pr9Var2 = pr9Var;
                        f3 = 12.0f;
                        f2 = 1.0f;
                        f4 = 20.0f;
                        rs6.a(jw6Var, null, ttf.p(pr9Var, 12.0f), -4294967296L, uu5Var2, ((i3 >> 3) & 14) | 3120, 0);
                        uu5Var2.r(false);
                    } else {
                        pr9Var2 = pr9Var;
                        f2 = 1.0f;
                        f3 = 12.0f;
                        f4 = 20.0f;
                        uu5Var2.i0(-452503129);
                        uu5Var2.r(false);
                    }
                }
                uu5Var2.r(z7);
                ayc.k(uu5Var2, ttf.t(pr9Var2, f3));
                zk4 zk4Var = sl8.a;
                r4h.b(str, new xj7(f2, z7), ((pl8) uu5Var2.k(zk4Var)).a.q, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.k, uu5Var2, (i3 >> 6) & 14, 0, 131064);
                int i7 = i3 >> 9;
                uu5Var2 = uu5Var;
                hoe.s(z, gt5Var, ttf.h(pr9Var2, f4), false, null, uu5Var2, (i7 & 14) | 384 | (i7 & 112), 120);
                uu5Var2.r(z7);
                str4 = str6;
            } else {
                uu5Var2.b0();
                str4 = str3;
            }
            f0dVarW = uu5Var2.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: uge
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        a7e.h(j, jw6Var, str, z, gt5Var, str4, (uu5) obj, nal.K(i | 1), i2);
                        return woi.a;
                    }
                };
            }
        }
        i5 |= 196608;
        str3 = str2;
        if ((74899 & i5) != 74898) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (uu5Var2.Y(i5 & 1, z2)) {
            if (i6 != 0) {
                str5 = null;
            } else {
                str5 = str3;
            }
            pr9Var = pr9.q;
            sr9 sr9VarF2 = ttf.f(pr9Var, 1.0f);
            if ((57344 & i5) == 16384) {
                z3 = true;
            } else {
                z3 = false;
            }
            if ((i5 & 7168) == 2048) {
                z4 = true;
            } else {
                z4 = false;
            }
            z5 = z3 | z4;
            objT = uu5Var2.T();
            b2 = 9;
            if (z5) {
                objT = new sk(b2, gt5Var, z);
                uu5Var2.t0(objT);
            } else {
                objT = new sk(b2, gt5Var, z);
                uu5Var2.t0(objT);
            }
            i3 = i5;
            sr9 sr9VarH1 = leg.H0(ayc.q(sr9VarF2, false, null, null, (et5) objT, 15), 0.0f, 12.0f, 1);
            xhd xhdVarA2 = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
            int iHashCode3 = Long.hashCode(uu5Var2.U);
            scb scbVarM3 = uu5Var2.m();
            sr9 sr9VarF3 = v7h.f0(uu5Var2, sr9VarH1);
            u03.d.getClass();
            uu5Var2.m0();
            z6 = uu5Var2.T;
            za7Var = ci7.l0;
            if (z6) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            e00 e00Var5 = akd.y;
            tl8.P(e00Var5, uu5Var2, xhdVarA2);
            e00 e00Var6 = akd.x;
            tl8.P(e00Var6, uu5Var2, scbVarM3);
            Integer numValueOf2 = Integer.valueOf(iHashCode3);
            e00 e00Var7 = akd.z;
            tl8.P(e00Var7, uu5Var2, numValueOf2);
            tl8.K(uu5Var2);
            e00 e00Var8 = akd.w;
            tl8.P(e00Var8, uu5Var2, sr9VarF3);
            float f6 = r9g.a;
            sr9 sr9VarP2 = ttf.p(pr9Var, 20.0f);
            jhd jhdVar2 = khd.a;
            sr9 sr9VarD2 = ual.d(v76.w(sr9VarP2, j, jhdVar2), 1.5f, wl2.c(0.5f, -4294967296L), jhdVar2);
            wa9 wa9VarC2 = tn1.c(xe8.y, false);
            int iHashCode4 = Long.hashCode(uu5Var2.U);
            scb scbVarM4 = uu5Var2.m();
            sr9 sr9VarF4 = v7h.f0(uu5Var2, sr9VarD2);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var5, uu5Var2, wa9VarC2);
            tl8.P(e00Var6, uu5Var2, scbVarM4);
            tb2.x(iHashCode4, uu5Var2, e00Var7, uu5Var2);
            tl8.P(e00Var8, uu5Var2, sr9VarF4);
            if (str5 != null) {
                uu5Var2.i0(-453044203);
                z7 = true;
                r4h.b(str5, null, -4294967296L, null, qt.D(10), null, po5.A, 0L, null, new xyg(3), 0L, 0, false, 1, 0, null, null, uu5Var2, ((i3 >> 15) & 14) | 1597824, 24576, 244650);
                str6 = str5;
                uu5Var2.r(false);
                pr9Var2 = pr9Var;
                f2 = 1.0f;
                f3 = 12.0f;
                f4 = 20.0f;
            } else {
                str6 = str5;
                z7 = true;
                if (jw6Var != null) {
                    uu5Var2.i0(-452718827);
                    pr9Var2 = pr9Var;
                    f3 = 12.0f;
                    f2 = 1.0f;
                    f4 = 20.0f;
                    rs6.a(jw6Var, null, ttf.p(pr9Var, 12.0f), -4294967296L, uu5Var2, ((i3 >> 3) & 14) | 3120, 0);
                    uu5Var2.r(false);
                } else {
                    pr9Var2 = pr9Var;
                    f2 = 1.0f;
                    f3 = 12.0f;
                    f4 = 20.0f;
                    uu5Var2.i0(-452503129);
                    uu5Var2.r(false);
                }
            }
            uu5Var2.r(z7);
            ayc.k(uu5Var2, ttf.t(pr9Var2, f3));
            zk4 zk4Var2 = sl8.a;
            r4h.b(str, new xj7(f2, z7), ((pl8) uu5Var2.k(zk4Var2)).a.q, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var2)).b.k, uu5Var2, (i3 >> 6) & 14, 0, 131064);
            int i8 = i3 >> 9;
            uu5Var2 = uu5Var;
            hoe.s(z, gt5Var, ttf.h(pr9Var2, f4), false, null, uu5Var2, (i8 & 14) | 384 | (i8 & 112), 120);
            uu5Var2.r(z7);
            str4 = str6;
        } else {
            uu5Var2.b0();
            str4 = str3;
        }
        f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: uge
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    a7e.h(j, jw6Var, str, z, gt5Var, str4, (uu5) obj, nal.K(i | 1), i2);
                    return woi.a;
                }
            };
        }
    }

    public static final void h0(int i, uu5 uu5Var, String str) {
        str.getClass();
        uu5Var.k0(1064295208);
        int i2 = (uu5Var.g(str) ? 4 : 2) | i;
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            r4h.b(str, leg.J0(leg.H0(pr9.q, 24.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 8.0f, 7), 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(sl8.a)).b.g, uu5Var, (i2 & 14) | 48, 0, 131068);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new bda(str, i, (byte) 18);
        }
    }

    public static final a40 h1(a40 a40Var) {
        Object obj = a40Var.a;
        obj.getClass();
        return new a40(a40Var.b, a40Var.c, ((jcg) obj).b, a40Var.d);
    }

    public static final void i(String str, String str2, et5 et5Var, boolean z, boolean z2, uu5 uu5Var, int i) {
        nh2 nh2Var;
        long jC;
        long jC2;
        uu5 uu5Var2 = uu5Var;
        str.getClass();
        str2.getClass();
        et5Var.getClass();
        uu5Var2.k0(-2090672680);
        int i2 = i | (uu5Var2.g(str) ? 4 : 2) | (uu5Var2.g(str2) ? 32 : 16) | (uu5Var2.i(et5Var) ? 256 : 128) | (uu5Var2.h(z) ? 2048 : 1024) | (uu5Var2.h(z2) ? 16384 : 8192);
        if (uu5Var2.Y(i2 & 1, (i2 & 9363) != 9362)) {
            boolean z3 = (z || z2) ? false : true;
            pr9 pr9Var = pr9.q;
            boolean z4 = z3;
            sr9 sr9VarF0 = leg.F0(ayc.q(ttf.f(pr9Var, 1.0f), z3, null, null, et5Var, 14), 16.0f);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarF0);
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
            tl8.P(e00Var, uu5Var2, xhdVarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF1);
            sr9 sr9VarP = ttf.p(pr9Var, 24.0f);
            wa9 wa9VarC = tn1.c(xe8.y, false);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var2, sr9VarP);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, wa9VarC);
            tl8.P(e00Var2, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF2);
            if (z) {
                nh2Var = nh2.t;
            } else {
                nh2Var = z2 ? nh2.u : nh2.q;
            }
            nh2 nh2Var2 = nh2Var;
            Object objT = uu5Var2.T();
            if (objT == a13.a) {
                objT = new kge((byte) 23);
                uu5Var2.t0(objT);
            }
            rn3.b(nh2Var2, null, (gt5) objT, null, "cache_icon", null, ihk.O, uu5Var2, 1597824, 42);
            uu5Var2.r(true);
            ayc.k(uu5Var2, ttf.t(pr9Var, 16.0f));
            xj7 xj7Var = new xj7(1.0f, true);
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
            tl8.P(e00Var, uu5Var2, bo2VarA);
            tl8.P(e00Var2, uu5Var2, scbVarM3);
            tb2.x(iHashCode3, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF3);
            t5h t5hVar = akd.o(uu5Var2).j;
            if (z4) {
                uu5Var2.i0(-1684093627);
                jC = akd.n(uu5Var2).q;
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(-1684012686);
                jC = wl2.c(0.5f, akd.n(uu5Var2).q);
                uu5Var2.r(false);
            }
            r4h.b(str, null, jC, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var, i2 & 14, 0, 131066);
            t5h t5hVar2 = akd.o(uu5Var).l;
            if (z4) {
                uu5Var.i0(-1683755138);
                jC2 = akd.n(uu5Var).s;
                uu5Var.r(false);
            } else {
                uu5Var.i0(-1683667253);
                jC2 = wl2.c(0.5f, akd.n(uu5Var).s);
                uu5Var.r(false);
            }
            r4h.b(str2, null, jC2, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar2, uu5Var, (i2 >> 3) & 14, 0, 131066);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new zx9(str, str2, et5Var, z, z2, i);
        }
    }

    public static final void i0(sre sreVar, id5 id5Var, uu5 uu5Var, int i) {
        uu5Var.k0(-938669724);
        int i2 = (uu5Var.g(sreVar) ? 4 : 2) | i | (uu5Var.g(id5Var) ? 32 : 16);
        byte b2 = 1;
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            boolean z = sreVar.d;
            boolean z2 = (i2 & 14) == 4;
            Object objT = uu5Var.T();
            if (z2 || objT == a13.a) {
                objT = new qie(sreVar, b2);
                uu5Var.t0(objT);
            }
            h7e.g(z, qgl.e0(z, (et5) objT, uu5Var), null, false, 1, null, null, ul8.N(-1229952638, new hne(sreVar, id5Var), uu5Var), uu5Var, 100663296, 220);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new hne(sreVar, id5Var, i);
        }
    }

    public static final vx5 i1(vx5 vx5Var, float f2) {
        return vx5Var.d(new u8k(new d74(f2)));
    }

    public static final void j(final jw6 jw6Var, final String str, final String str2, final et5 et5Var, final boolean z, final boolean z2, boolean z3, boolean z4, boolean z5, String str3, String str4, uu5 uu5Var, final int i, final int i2) {
        boolean z6;
        int i3;
        boolean z7;
        int i4;
        boolean z8;
        int i5;
        int i6;
        int i7;
        char c2;
        final String str5;
        final String str6;
        final boolean z9;
        final boolean z10;
        final boolean z11;
        on3 on3Var;
        long jC;
        boolean z12;
        String strL;
        long jC2;
        uu5 uu5Var2 = uu5Var;
        jw6Var.getClass();
        str.getClass();
        str2.getClass();
        et5Var.getClass();
        uu5Var2.k0(-1476947053);
        int i8 = (uu5Var2.g(jw6Var) ? 4 : 2) | i | (uu5Var2.g(str) ? 32 : 16) | (uu5Var2.g(str2) ? 256 : 128) | (uu5Var2.i(et5Var) ? 2048 : 1024);
        if ((i & 24576) == 0) {
            i8 |= uu5Var2.h(z) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i8 |= uu5Var2.h(z2) ? 131072 : 65536;
        }
        int i9 = i2 & 64;
        if (i9 != 0) {
            i3 = i8 | 1572864;
            z6 = z3;
        } else {
            z6 = z3;
            i3 = i8 | (uu5Var2.h(z6) ? 1048576 : 524288);
        }
        int i10 = i2 & 128;
        if (i10 != 0) {
            i4 = i3 | 12582912;
            z7 = z4;
        } else {
            z7 = z4;
            i4 = i3 | (uu5Var2.h(z7) ? 8388608 : 4194304);
        }
        int i11 = i2 & 256;
        if (i11 != 0) {
            i5 = i4 | 100663296;
            z8 = z5;
        } else {
            z8 = z5;
            i5 = i4 | (uu5Var2.h(z8) ? 67108864 : 33554432);
        }
        int i12 = i2 & 512;
        if (i12 != 0) {
            i6 = i5 | 805306368;
        } else {
            i6 = i5 | (uu5Var2.g(str3) ? 536870912 : 268435456);
        }
        int i13 = i2 & 1024;
        if (i13 != 0) {
            c2 = 6;
            i7 = i13;
        } else {
            i7 = i13;
            c2 = uu5Var2.g(str4) ? (char) 4 : (char) 2;
        }
        if (uu5Var2.Y(i6 & 1, ((i6 & 306783379) == 306783378 && (c2 & 3) == 2) ? false : true)) {
            boolean z13 = i9 != 0 ? false : z6;
            boolean z14 = i10 != 0 ? false : z7;
            boolean z15 = i11 != 0 ? false : z8;
            String str7 = i12 != 0 ? null : str3;
            String str8 = i7 != 0 ? null : str4;
            boolean z16 = (z || z2 || z13 || z14 || z15) ? false : true;
            pr9 pr9Var = pr9.q;
            boolean z17 = z16;
            sr9 sr9VarF0 = leg.F0(ayc.q(ttf.f(pr9Var, 1.0f), z16, null, null, et5Var, 14), 16.0f);
            be0 be0Var = jn4.c;
            pg1 pg1Var = xe8.G;
            bo2 bo2VarA = zn2.a(be0Var, pg1Var, uu5Var2, 0);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarF0);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z18 = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z18) {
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
            boolean z19 = z13;
            boolean z20 = z14;
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
            int i14 = i6;
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var2, pr9Var);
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
            sr9 sr9VarP = ttf.p(pr9Var, 24.0f);
            wa9 wa9VarC = tn1.c(xe8.y, false);
            boolean z21 = z15;
            int iHashCode3 = Long.hashCode(uu5Var2.U);
            scb scbVarM3 = uu5Var2.m();
            sr9 sr9VarF3 = v7h.f0(uu5Var2, sr9VarP);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, wa9VarC);
            tl8.P(e00Var2, uu5Var2, scbVarM3);
            tb2.x(iHashCode3, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF3);
            if (z) {
                on3Var = on3.t;
            } else if (z2) {
                on3Var = on3.u;
            } else if (z19) {
                on3Var = on3.v;
            } else {
                on3Var = z20 ? on3.w : on3.q;
            }
            Object objT = uu5Var2.T();
            if (objT == a13.a) {
                objT = new kge((byte) 22);
                uu5Var2.t0(objT);
            }
            rn3.b(on3Var, null, (gt5) objT, null, "data_action_icon", null, ul8.N(-171782465, new b53(z21, jw6Var), uu5Var2), uu5Var2, 1597824, 42);
            uu5Var2.r(true);
            ayc.k(uu5Var2, ttf.t(pr9Var, 16.0f));
            xj7 xj7Var = new xj7(1.0f, true);
            bo2 bo2VarA2 = zn2.a(be0Var, pg1Var, uu5Var2, 0);
            int iHashCode4 = Long.hashCode(uu5Var2.U);
            scb scbVarM4 = uu5Var2.m();
            sr9 sr9VarF4 = v7h.f0(uu5Var2, xj7Var);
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
            t5h t5hVar = akd.o(uu5Var2).j;
            if (z17) {
                uu5Var2.i0(-858519700);
                jC = akd.n(uu5Var2).q;
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(-858430823);
                jC = wl2.c(0.5f, akd.n(uu5Var2).q);
                uu5Var2.r(false);
            }
            r4h.b(str, null, jC, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var, (i14 >> 3) & 14, 0, 131066);
            if (!z || str7 == null) {
                z12 = false;
                if (z19 && str8 != null) {
                    uu5Var.i0(2050528719);
                    uu5Var.r(false);
                    strL = str8;
                } else if (z20) {
                    strL = cg5.l(uu5Var, 2050530361, R.string.settings_drive_backup_skipped, uu5Var, false);
                } else {
                    uu5Var.i0(2050533102);
                    uu5Var.r(false);
                    strL = str2;
                }
            } else {
                uu5Var.i0(2050526290);
                z12 = false;
                uu5Var.r(false);
                strL = str7;
            }
            t5h t5hVar2 = akd.o(uu5Var).l;
            if (z19 && str8 != null) {
                uu5Var.i0(2050540136);
                jC2 = akd.n(uu5Var).w;
                uu5Var.r(z12);
            } else if (z20) {
                uu5Var.i0(2050541518);
                uu5Var.r(z12);
                float f2 = r9g.a;
                jC2 = -93458488360960L;
            } else if (z17) {
                uu5Var.i0(2050543859);
                jC2 = akd.n(uu5Var).s;
                uu5Var.r(z12);
            } else {
                uu5Var.i0(2050546805);
                jC2 = wl2.c(0.5f, akd.n(uu5Var).s);
                uu5Var.r(z12);
            }
            r4h.b(strL, null, jC2, null, 0L, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, t5hVar2, uu5Var, 0, 24960, 110586);
            uu5Var2 = uu5Var;
            lra.x(uu5Var2, true, true, true);
            z9 = z21;
            str5 = str7;
            str6 = str8;
            z10 = z19;
            z11 = z20;
        } else {
            uu5Var2.b0();
            str5 = str3;
            str6 = str4;
            z9 = z8;
            z10 = z6;
            z11 = z7;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: yge
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(i | 1);
                    a7e.j(jw6Var, str, str2, et5Var, z, z2, z10, z11, z9, str5, str6, (uu5) obj, iK, i2);
                    return woi.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:103:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:106:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:108:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:111:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x0080  */
    /* JADX WARN: Code duplicated, block: B:45:0x0084  */
    /* JADX WARN: Code duplicated, block: B:47:0x0088  */
    /* JADX WARN: Code duplicated, block: B:49:0x0090  */
    /* JADX WARN: Code duplicated, block: B:50:0x0093  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:63:0x00bf A[PHI: r4 r11
      0x00bf: PHI (r4v8 sr9) = (r4v3 sr9), (r4v9 sr9) binds: [B:69:0x00ce, B:62:0x00bb] A[DONT_GENERATE, DONT_INLINE]
      0x00bf: PHI (r11v17 int) = (r11v5 int), (r11v3 int) binds: [B:69:0x00ce, B:62:0x00bb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:64:0x00c4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:73:0x00df  */
    /* JADX WARN: Code duplicated, block: B:76:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:79:0x0107  */
    /* JADX WARN: Code duplicated, block: B:82:0x0116  */
    /* JADX WARN: Code duplicated, block: B:85:0x0146 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:86:0x0148  */
    /* JADX WARN: Code duplicated, block: B:89:0x015e  */
    /* JADX WARN: Code duplicated, block: B:91:0x016b  */
    /* JADX WARN: Code duplicated, block: B:94:0x019f  */
    /* JADX WARN: Code duplicated, block: B:95:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:98:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:99:0x01d2  */
    public static final void j0(final String str, final boolean z, sr9 sr9Var, final t5h t5hVar, final long j, int i, int i2, uu5 uu5Var, final int i3, final int i4) {
        sr9 sr9Var2;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        byte b2;
        boolean z2;
        final sr9 sr9Var3;
        final int i10;
        final int i11;
        f0d f0dVarW;
        int i12;
        pr9 pr9Var;
        sr9 sr9Var4;
        int i13;
        int i14;
        Object objT;
        jy1 jy1Var;
        ea6 ea6Var;
        Object objT2;
        boolean z3;
        a3g a3gVar;
        long j2;
        boolean z4;
        boolean zF;
        Object objT3;
        String strL;
        sr9 sr9VarA;
        boolean z5;
        Object objT4;
        uu5 uu5Var2 = uu5Var;
        str.getClass();
        uu5Var2.k0(-1711407706);
        int i15 = i3 | (uu5Var2.g(str) ? 4 : 2);
        if ((i3 & 48) == 0) {
            i15 |= uu5Var2.h(z) ? 32 : 16;
        }
        int i16 = i4 & 4;
        if (i16 != 0) {
            i5 = i15 | 384;
            sr9Var2 = sr9Var;
        } else {
            sr9Var2 = sr9Var;
            i5 = i15 | (uu5Var2.g(sr9Var2) ? 256 : 128);
        }
        int i17 = i5 | (uu5Var2.g(t5hVar) ? 2048 : 1024) | (uu5Var2.f(j) ? 16384 : 8192);
        int i18 = i4 & 32;
        if (i18 == 0) {
            if ((i3 & 196608) == 0) {
                i6 = i;
                i17 |= uu5Var2.e(i6) ? 131072 : 65536;
            }
            i7 = i4 & 64;
            if (i7 != 0) {
                if ((i3 & 1572864) == 0) {
                    i8 = i2;
                    if (uu5Var2.e(i8)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                    i17 |= i9;
                }
                b2 = 1;
                if ((599187 & i17) != 599186) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (uu5Var2.Y(i17 & 1, z2)) {
                    uu5Var2.d0();
                    i12 = i3 & 1;
                    pr9Var = pr9.q;
                    if (i12 != 0 || uu5Var2.D()) {
                        if (i16 != 0) {
                            sr9Var2 = pr9Var;
                        }
                        if (i18 != 0) {
                            i6 = Integer.MAX_VALUE;
                        }
                        sr9Var4 = sr9Var2;
                        if (i7 != 0) {
                            i13 = 1;
                            i14 = i6;
                        }
                        uu5Var2.s();
                        objT = uu5Var2.T();
                        jy1Var = a13.a;
                        if (objT == jy1Var) {
                            objT = tb2.g(uu5Var2);
                        }
                        ea6Var = (ea6) objT;
                        Object[] objArr = {str};
                        objT2 = uu5Var2.T();
                        if (objT2 == jy1Var) {
                            objT2 = new anf((byte) 14);
                            uu5Var2.t0(objT2);
                        }
                        e4a e4aVar = (e4a) bf3.W(objArr, (et5) objT2, uu5Var2, 48);
                        if (z || ((Boolean) e4aVar.getValue()).booleanValue()) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                        a3gVar = (a3g) uu5Var2.k(zc8.a);
                        j2 = ((pl8) uu5Var2.k(sl8.a)).a.r;
                        z4 = ((hc2) uu5Var2.k(p6h.g)).m;
                        zF = uu5Var2.f(j2) | uu5Var2.h(z4);
                        objT3 = uu5Var2.T();
                        if (zF || objT3 == jy1Var) {
                            boolean z6 = g86.a;
                            objT3 = a86.a(new c86(b2, j2, z4));
                            uu5Var2.t0(objT3);
                        }
                        y76 y76Var = (y76) objT3;
                        if (a3gVar.e) {
                            strL = cg5.l(uu5Var2, 1010641937, R.string.spoiler_hidden_content_description, uu5Var2, false);
                        } else {
                            strL = cg5.l(uu5Var2, 1010722258, R.string.spoiler_hidden_simple_description, uu5Var2, false);
                        }
                        String str2 = strL;
                        String strD0 = ual.d0(R.string.spoiler_tap_to_reveal_hint, uu5Var2);
                        int i19 = i17 >> 6;
                        wa9 wa9VarC = tn1.c(xe8.u, false);
                        int iHashCode = Long.hashCode(uu5Var2.U);
                        scb scbVarM = uu5Var2.m();
                        sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9Var4);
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
                        uu5Var2.i0(820393513);
                        if (z) {
                            sr9VarA = d26.B(pr9Var, ea6Var, 0.0f, 6);
                        } else {
                            sr9VarA = pr9Var;
                        }
                        if (z3) {
                            uu5Var2.i0(1290878265);
                            objT4 = uu5Var2.T();
                            if (objT4 == jy1Var) {
                                objT4 = new k0g((byte) 5);
                                uu5Var2.t0(objT4);
                            }
                            sr9VarA = a8e.a(sr9VarA, (gt5) objT4);
                            z5 = false;
                        } else {
                            z5 = false;
                            uu5Var2.i0(1290879172);
                        }
                        uu5Var2.r(z5);
                        uu5Var2.r(z5);
                        boolean z7 = z5;
                        r4h.b(str, sr9VarA, j, null, 0L, null, null, 0L, null, null, 0L, i13, false, i14, 0, null, t5hVar, uu5Var, (i17 & 14) | (i19 & 896), ((i17 >> 12) & 896) | ((i17 >> 3) & 57344) | ((i17 << 12) & 29360128), 110584);
                        uu5Var2 = uu5Var;
                        ul8.d(z3, yn1.a.b(pr9Var), qr4.f(ayc.o0(z7 ? 1 : 0, z7 ? 1 : 0, null, 6), 0.0f, 2), qr4.g(ayc.o0(300, z7 ? 1 : 0, null, 6), 0.0f, 2), null, ul8.N(-1335177468, new v2g(ea6Var, y76Var, a3gVar, str2, strD0, e4aVar, (byte) 1), uu5Var2), uu5Var2, 196992, 16);
                        uu5Var2.r(true);
                        i11 = i13;
                        i10 = i14;
                        sr9Var3 = sr9Var4;
                    } else {
                        uu5Var2.b0();
                        sr9Var4 = sr9Var2;
                    }
                    i14 = i6;
                    i13 = i8;
                    uu5Var2.s();
                    objT = uu5Var2.T();
                    jy1Var = a13.a;
                    if (objT == jy1Var) {
                        objT = tb2.g(uu5Var2);
                    }
                    ea6Var = (ea6) objT;
                    Object[] objArr2 = {str};
                    objT2 = uu5Var2.T();
                    if (objT2 == jy1Var) {
                        objT2 = new anf((byte) 14);
                        uu5Var2.t0(objT2);
                    }
                    e4a e4aVar2 = (e4a) bf3.W(objArr2, (et5) objT2, uu5Var2, 48);
                    if (z) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    a3gVar = (a3g) uu5Var2.k(zc8.a);
                    j2 = ((pl8) uu5Var2.k(sl8.a)).a.r;
                    z4 = ((hc2) uu5Var2.k(p6h.g)).m;
                    zF = uu5Var2.f(j2) | uu5Var2.h(z4);
                    objT3 = uu5Var2.T();
                    if (zF) {
                        boolean z8 = g86.a;
                        objT3 = a86.a(new c86(b2, j2, z4));
                        uu5Var2.t0(objT3);
                    } else {
                        boolean z9 = g86.a;
                        objT3 = a86.a(new c86(b2, j2, z4));
                        uu5Var2.t0(objT3);
                    }
                    y76 y76Var2 = (y76) objT3;
                    if (a3gVar.e) {
                        strL = cg5.l(uu5Var2, 1010641937, R.string.spoiler_hidden_content_description, uu5Var2, false);
                    } else {
                        strL = cg5.l(uu5Var2, 1010722258, R.string.spoiler_hidden_simple_description, uu5Var2, false);
                    }
                    String str3 = strL;
                    String strD1 = ual.d0(R.string.spoiler_tap_to_reveal_hint, uu5Var2);
                    int i110 = i17 >> 6;
                    wa9 wa9VarC2 = tn1.c(xe8.u, false);
                    int iHashCode2 = Long.hashCode(uu5Var2.U);
                    scb scbVarM2 = uu5Var2.m();
                    sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9Var4);
                    u03.d.getClass();
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(ci7.l0);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(akd.y, uu5Var2, wa9VarC2);
                    tl8.P(akd.x, uu5Var2, scbVarM2);
                    tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode2));
                    tl8.K(uu5Var2);
                    tl8.P(akd.w, uu5Var2, sr9VarF1);
                    uu5Var2.i0(820393513);
                    if (z) {
                        sr9VarA = d26.B(pr9Var, ea6Var, 0.0f, 6);
                    } else {
                        sr9VarA = pr9Var;
                    }
                    if (z3) {
                        uu5Var2.i0(1290878265);
                        objT4 = uu5Var2.T();
                        if (objT4 == jy1Var) {
                            objT4 = new k0g((byte) 5);
                            uu5Var2.t0(objT4);
                        }
                        sr9VarA = a8e.a(sr9VarA, (gt5) objT4);
                        z5 = false;
                    } else {
                        z5 = false;
                        uu5Var2.i0(1290879172);
                    }
                    uu5Var2.r(z5);
                    uu5Var2.r(z5);
                    boolean z10 = z5;
                    r4h.b(str, sr9VarA, j, null, 0L, null, null, 0L, null, null, 0L, i13, false, i14, 0, null, t5hVar, uu5Var, (i17 & 14) | (i110 & 896), ((i17 >> 12) & 896) | ((i17 >> 3) & 57344) | ((i17 << 12) & 29360128), 110584);
                    uu5Var2 = uu5Var;
                    ul8.d(z3, yn1.a.b(pr9Var), qr4.f(ayc.o0(z10 ? 1 : 0, z10 ? 1 : 0, null, 6), 0.0f, 2), qr4.g(ayc.o0(300, z10 ? 1 : 0, null, 6), 0.0f, 2), null, ul8.N(-1335177468, new v2g(ea6Var, y76Var2, a3gVar, str3, strD1, e4aVar2, (byte) 1), uu5Var2), uu5Var2, 196992, 16);
                    uu5Var2.r(true);
                    i11 = i13;
                    i10 = i14;
                    sr9Var3 = sr9Var4;
                } else {
                    uu5Var2.b0();
                    sr9Var3 = sr9Var2;
                    i10 = i6;
                    i11 = i8;
                }
                f0dVarW = uu5Var2.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: x2g
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            a7e.j0(str, z, sr9Var3, t5hVar, j, i10, i11, (uu5) obj, nal.K(i3 | 1), i4);
                            return woi.a;
                        }
                    };
                }
            }
            i17 |= 1572864;
            i8 = i2;
            b2 = 1;
            if ((599187 & i17) != 599186) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (uu5Var2.Y(i17 & 1, z2)) {
                uu5Var2.d0();
                i12 = i3 & 1;
                pr9Var = pr9.q;
                if (i12 != 0) {
                    if (i16 != 0) {
                        sr9Var2 = pr9Var;
                    }
                    if (i18 != 0) {
                        i6 = Integer.MAX_VALUE;
                    }
                    sr9Var4 = sr9Var2;
                    if (i7 != 0) {
                        i13 = 1;
                        i14 = i6;
                    } else {
                        i14 = i6;
                        i13 = i8;
                    }
                } else {
                    if (i16 != 0) {
                        sr9Var2 = pr9Var;
                    }
                    if (i18 != 0) {
                        i6 = Integer.MAX_VALUE;
                    }
                    sr9Var4 = sr9Var2;
                    if (i7 != 0) {
                        i13 = 1;
                        i14 = i6;
                    } else {
                        i14 = i6;
                        i13 = i8;
                    }
                }
                uu5Var2.s();
                objT = uu5Var2.T();
                jy1Var = a13.a;
                if (objT == jy1Var) {
                    objT = tb2.g(uu5Var2);
                }
                ea6Var = (ea6) objT;
                Object[] objArr3 = {str};
                objT2 = uu5Var2.T();
                if (objT2 == jy1Var) {
                    objT2 = new anf((byte) 14);
                    uu5Var2.t0(objT2);
                }
                e4a e4aVar3 = (e4a) bf3.W(objArr3, (et5) objT2, uu5Var2, 48);
                if (z) {
                    z3 = false;
                } else {
                    z3 = false;
                }
                a3gVar = (a3g) uu5Var2.k(zc8.a);
                j2 = ((pl8) uu5Var2.k(sl8.a)).a.r;
                z4 = ((hc2) uu5Var2.k(p6h.g)).m;
                zF = uu5Var2.f(j2) | uu5Var2.h(z4);
                objT3 = uu5Var2.T();
                if (zF) {
                    boolean z11 = g86.a;
                    objT3 = a86.a(new c86(b2, j2, z4));
                    uu5Var2.t0(objT3);
                } else {
                    boolean z12 = g86.a;
                    objT3 = a86.a(new c86(b2, j2, z4));
                    uu5Var2.t0(objT3);
                }
                y76 y76Var3 = (y76) objT3;
                if (a3gVar.e) {
                    strL = cg5.l(uu5Var2, 1010641937, R.string.spoiler_hidden_content_description, uu5Var2, false);
                } else {
                    strL = cg5.l(uu5Var2, 1010722258, R.string.spoiler_hidden_simple_description, uu5Var2, false);
                }
                String str4 = strL;
                String strD2 = ual.d0(R.string.spoiler_tap_to_reveal_hint, uu5Var2);
                int i111 = i17 >> 6;
                wa9 wa9VarC3 = tn1.c(xe8.u, false);
                int iHashCode3 = Long.hashCode(uu5Var2.U);
                scb scbVarM3 = uu5Var2.m();
                sr9 sr9VarF2 = v7h.f0(uu5Var2, sr9Var4);
                u03.d.getClass();
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(ci7.l0);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(akd.y, uu5Var2, wa9VarC3);
                tl8.P(akd.x, uu5Var2, scbVarM3);
                tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode3));
                tl8.K(uu5Var2);
                tl8.P(akd.w, uu5Var2, sr9VarF2);
                uu5Var2.i0(820393513);
                if (z) {
                    sr9VarA = d26.B(pr9Var, ea6Var, 0.0f, 6);
                } else {
                    sr9VarA = pr9Var;
                }
                if (z3) {
                    uu5Var2.i0(1290878265);
                    objT4 = uu5Var2.T();
                    if (objT4 == jy1Var) {
                        objT4 = new k0g((byte) 5);
                        uu5Var2.t0(objT4);
                    }
                    sr9VarA = a8e.a(sr9VarA, (gt5) objT4);
                    z5 = false;
                } else {
                    z5 = false;
                    uu5Var2.i0(1290879172);
                }
                uu5Var2.r(z5);
                uu5Var2.r(z5);
                boolean z13 = z5;
                r4h.b(str, sr9VarA, j, null, 0L, null, null, 0L, null, null, 0L, i13, false, i14, 0, null, t5hVar, uu5Var, (i17 & 14) | (i111 & 896), ((i17 >> 12) & 896) | ((i17 >> 3) & 57344) | ((i17 << 12) & 29360128), 110584);
                uu5Var2 = uu5Var;
                ul8.d(z3, yn1.a.b(pr9Var), qr4.f(ayc.o0(z13 ? 1 : 0, z13 ? 1 : 0, null, 6), 0.0f, 2), qr4.g(ayc.o0(300, z13 ? 1 : 0, null, 6), 0.0f, 2), null, ul8.N(-1335177468, new v2g(ea6Var, y76Var3, a3gVar, str4, strD2, e4aVar3, (byte) 1), uu5Var2), uu5Var2, 196992, 16);
                uu5Var2.r(true);
                i11 = i13;
                i10 = i14;
                sr9Var3 = sr9Var4;
            } else {
                uu5Var2.b0();
                sr9Var3 = sr9Var2;
                i10 = i6;
                i11 = i8;
            }
            f0dVarW = uu5Var2.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: x2g
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        a7e.j0(str, z, sr9Var3, t5hVar, j, i10, i11, (uu5) obj, nal.K(i3 | 1), i4);
                        return woi.a;
                    }
                };
            }
        }
        i17 |= 196608;
        i6 = i;
        i7 = i4 & 64;
        if (i7 != 0) {
            if ((i3 & 1572864) == 0) {
                i8 = i2;
                if (uu5Var2.e(i8)) {
                    i9 = 1048576;
                } else {
                    i9 = 524288;
                }
                i17 |= i9;
            }
            b2 = 1;
            if ((599187 & i17) != 599186) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (uu5Var2.Y(i17 & 1, z2)) {
                uu5Var2.d0();
                i12 = i3 & 1;
                pr9Var = pr9.q;
                if (i12 != 0) {
                    if (i16 != 0) {
                        sr9Var2 = pr9Var;
                    }
                    if (i18 != 0) {
                        i6 = Integer.MAX_VALUE;
                    }
                    sr9Var4 = sr9Var2;
                    if (i7 != 0) {
                        i13 = 1;
                        i14 = i6;
                    } else {
                        i14 = i6;
                        i13 = i8;
                    }
                } else {
                    if (i16 != 0) {
                        sr9Var2 = pr9Var;
                    }
                    if (i18 != 0) {
                        i6 = Integer.MAX_VALUE;
                    }
                    sr9Var4 = sr9Var2;
                    if (i7 != 0) {
                        i13 = 1;
                        i14 = i6;
                    } else {
                        i14 = i6;
                        i13 = i8;
                    }
                }
                uu5Var2.s();
                objT = uu5Var2.T();
                jy1Var = a13.a;
                if (objT == jy1Var) {
                    objT = tb2.g(uu5Var2);
                }
                ea6Var = (ea6) objT;
                Object[] objArr4 = {str};
                objT2 = uu5Var2.T();
                if (objT2 == jy1Var) {
                    objT2 = new anf((byte) 14);
                    uu5Var2.t0(objT2);
                }
                e4a e4aVar4 = (e4a) bf3.W(objArr4, (et5) objT2, uu5Var2, 48);
                if (z) {
                    z3 = false;
                } else {
                    z3 = false;
                }
                a3gVar = (a3g) uu5Var2.k(zc8.a);
                j2 = ((pl8) uu5Var2.k(sl8.a)).a.r;
                z4 = ((hc2) uu5Var2.k(p6h.g)).m;
                zF = uu5Var2.f(j2) | uu5Var2.h(z4);
                objT3 = uu5Var2.T();
                if (zF) {
                    boolean z14 = g86.a;
                    objT3 = a86.a(new c86(b2, j2, z4));
                    uu5Var2.t0(objT3);
                } else {
                    boolean z15 = g86.a;
                    objT3 = a86.a(new c86(b2, j2, z4));
                    uu5Var2.t0(objT3);
                }
                y76 y76Var4 = (y76) objT3;
                if (a3gVar.e) {
                    strL = cg5.l(uu5Var2, 1010641937, R.string.spoiler_hidden_content_description, uu5Var2, false);
                } else {
                    strL = cg5.l(uu5Var2, 1010722258, R.string.spoiler_hidden_simple_description, uu5Var2, false);
                }
                String str5 = strL;
                String strD3 = ual.d0(R.string.spoiler_tap_to_reveal_hint, uu5Var2);
                int i112 = i17 >> 6;
                wa9 wa9VarC4 = tn1.c(xe8.u, false);
                int iHashCode4 = Long.hashCode(uu5Var2.U);
                scb scbVarM4 = uu5Var2.m();
                sr9 sr9VarF3 = v7h.f0(uu5Var2, sr9Var4);
                u03.d.getClass();
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(ci7.l0);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(akd.y, uu5Var2, wa9VarC4);
                tl8.P(akd.x, uu5Var2, scbVarM4);
                tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode4));
                tl8.K(uu5Var2);
                tl8.P(akd.w, uu5Var2, sr9VarF3);
                uu5Var2.i0(820393513);
                if (z) {
                    sr9VarA = d26.B(pr9Var, ea6Var, 0.0f, 6);
                } else {
                    sr9VarA = pr9Var;
                }
                if (z3) {
                    uu5Var2.i0(1290878265);
                    objT4 = uu5Var2.T();
                    if (objT4 == jy1Var) {
                        objT4 = new k0g((byte) 5);
                        uu5Var2.t0(objT4);
                    }
                    sr9VarA = a8e.a(sr9VarA, (gt5) objT4);
                    z5 = false;
                } else {
                    z5 = false;
                    uu5Var2.i0(1290879172);
                }
                uu5Var2.r(z5);
                uu5Var2.r(z5);
                boolean z16 = z5;
                r4h.b(str, sr9VarA, j, null, 0L, null, null, 0L, null, null, 0L, i13, false, i14, 0, null, t5hVar, uu5Var, (i17 & 14) | (i112 & 896), ((i17 >> 12) & 896) | ((i17 >> 3) & 57344) | ((i17 << 12) & 29360128), 110584);
                uu5Var2 = uu5Var;
                ul8.d(z3, yn1.a.b(pr9Var), qr4.f(ayc.o0(z16 ? 1 : 0, z16 ? 1 : 0, null, 6), 0.0f, 2), qr4.g(ayc.o0(300, z16 ? 1 : 0, null, 6), 0.0f, 2), null, ul8.N(-1335177468, new v2g(ea6Var, y76Var4, a3gVar, str5, strD3, e4aVar4, (byte) 1), uu5Var2), uu5Var2, 196992, 16);
                uu5Var2.r(true);
                i11 = i13;
                i10 = i14;
                sr9Var3 = sr9Var4;
            } else {
                uu5Var2.b0();
                sr9Var3 = sr9Var2;
                i10 = i6;
                i11 = i8;
            }
            f0dVarW = uu5Var2.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: x2g
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        a7e.j0(str, z, sr9Var3, t5hVar, j, i10, i11, (uu5) obj, nal.K(i3 | 1), i4);
                        return woi.a;
                    }
                };
            }
        }
        i17 |= 1572864;
        i8 = i2;
        b2 = 1;
        if ((599187 & i17) != 599186) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (uu5Var2.Y(i17 & 1, z2)) {
            uu5Var2.d0();
            i12 = i3 & 1;
            pr9Var = pr9.q;
            if (i12 != 0) {
                if (i16 != 0) {
                    sr9Var2 = pr9Var;
                }
                if (i18 != 0) {
                    i6 = Integer.MAX_VALUE;
                }
                sr9Var4 = sr9Var2;
                if (i7 != 0) {
                    i13 = 1;
                    i14 = i6;
                } else {
                    i14 = i6;
                    i13 = i8;
                }
            } else {
                if (i16 != 0) {
                    sr9Var2 = pr9Var;
                }
                if (i18 != 0) {
                    i6 = Integer.MAX_VALUE;
                }
                sr9Var4 = sr9Var2;
                if (i7 != 0) {
                    i13 = 1;
                    i14 = i6;
                } else {
                    i14 = i6;
                    i13 = i8;
                }
            }
            uu5Var2.s();
            objT = uu5Var2.T();
            jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = tb2.g(uu5Var2);
            }
            ea6Var = (ea6) objT;
            Object[] objArr5 = {str};
            objT2 = uu5Var2.T();
            if (objT2 == jy1Var) {
                objT2 = new anf((byte) 14);
                uu5Var2.t0(objT2);
            }
            e4a e4aVar5 = (e4a) bf3.W(objArr5, (et5) objT2, uu5Var2, 48);
            if (z) {
                z3 = false;
            } else {
                z3 = false;
            }
            a3gVar = (a3g) uu5Var2.k(zc8.a);
            j2 = ((pl8) uu5Var2.k(sl8.a)).a.r;
            z4 = ((hc2) uu5Var2.k(p6h.g)).m;
            zF = uu5Var2.f(j2) | uu5Var2.h(z4);
            objT3 = uu5Var2.T();
            if (zF) {
                boolean z17 = g86.a;
                objT3 = a86.a(new c86(b2, j2, z4));
                uu5Var2.t0(objT3);
            } else {
                boolean z18 = g86.a;
                objT3 = a86.a(new c86(b2, j2, z4));
                uu5Var2.t0(objT3);
            }
            y76 y76Var5 = (y76) objT3;
            if (a3gVar.e) {
                strL = cg5.l(uu5Var2, 1010641937, R.string.spoiler_hidden_content_description, uu5Var2, false);
            } else {
                strL = cg5.l(uu5Var2, 1010722258, R.string.spoiler_hidden_simple_description, uu5Var2, false);
            }
            String str6 = strL;
            String strD4 = ual.d0(R.string.spoiler_tap_to_reveal_hint, uu5Var2);
            int i113 = i17 >> 6;
            wa9 wa9VarC5 = tn1.c(xe8.u, false);
            int iHashCode5 = Long.hashCode(uu5Var2.U);
            scb scbVarM5 = uu5Var2.m();
            sr9 sr9VarF4 = v7h.f0(uu5Var2, sr9Var4);
            u03.d.getClass();
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(ci7.l0);
            } else {
                uu5Var2.w0();
            }
            tl8.P(akd.y, uu5Var2, wa9VarC5);
            tl8.P(akd.x, uu5Var2, scbVarM5);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode5));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF4);
            uu5Var2.i0(820393513);
            if (z) {
                sr9VarA = d26.B(pr9Var, ea6Var, 0.0f, 6);
            } else {
                sr9VarA = pr9Var;
            }
            if (z3) {
                uu5Var2.i0(1290878265);
                objT4 = uu5Var2.T();
                if (objT4 == jy1Var) {
                    objT4 = new k0g((byte) 5);
                    uu5Var2.t0(objT4);
                }
                sr9VarA = a8e.a(sr9VarA, (gt5) objT4);
                z5 = false;
            } else {
                z5 = false;
                uu5Var2.i0(1290879172);
            }
            uu5Var2.r(z5);
            uu5Var2.r(z5);
            boolean z19 = z5;
            r4h.b(str, sr9VarA, j, null, 0L, null, null, 0L, null, null, 0L, i13, false, i14, 0, null, t5hVar, uu5Var, (i17 & 14) | (i113 & 896), ((i17 >> 12) & 896) | ((i17 >> 3) & 57344) | ((i17 << 12) & 29360128), 110584);
            uu5Var2 = uu5Var;
            ul8.d(z3, yn1.a.b(pr9Var), qr4.f(ayc.o0(z19 ? 1 : 0, z19 ? 1 : 0, null, 6), 0.0f, 2), qr4.g(ayc.o0(300, z19 ? 1 : 0, null, 6), 0.0f, 2), null, ul8.N(-1335177468, new v2g(ea6Var, y76Var5, a3gVar, str6, strD4, e4aVar5, (byte) 1), uu5Var2), uu5Var2, 196992, 16);
            uu5Var2.r(true);
            i11 = i13;
            i10 = i14;
            sr9Var3 = sr9Var4;
        } else {
            uu5Var2.b0();
            sr9Var3 = sr9Var2;
            i10 = i6;
            i11 = i8;
        }
        f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: x2g
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    a7e.j0(str, z, sr9Var3, t5hVar, j, i10, i11, (uu5) obj, nal.K(i3 | 1), i4);
                    return woi.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object j1(vbd vbdVar, rzd rzdVar, la3 la3Var) {
        sbh sbhVar;
        if (la3Var instanceof sbh) {
            sbhVar = (sbh) la3Var;
            int i = sbhVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                sbhVar.x = i - Integer.MIN_VALUE;
            } else {
                sbhVar = new sbh(la3Var);
            }
        } else {
            sbhVar = new sbh(la3Var);
        }
        Object obj = sbhVar.w;
        int i2 = sbhVar.x;
        ja3 ja3Var = null;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                rzd rzdVar2 = sbhVar.v;
                d26.N(obj);
                return obj;
            }
            d26.N(obj);
            sbhVar.v = rzdVar;
            sbhVar.x = 1;
            Object objQ = bv3.q(sbhVar, new ttg((byte) 3, ja3Var, (Object) rzdVar, (Object) vbdVar));
            jc3 jc3Var = jc3.q;
            return objQ == jc3Var ? jc3Var : objQ;
        } catch (mbh e2) {
            if (e2.t == rzdVar.hashCode()) {
                return null;
            }
            throw e2;
        }
    }

    public static final void k(ws3 ws3Var, gt5 gt5Var, uu5 uu5Var, int i) {
        gt5Var.getClass();
        uu5Var.k0(409516969);
        int i2 = (uu5Var.e(ws3Var.ordinal()) ? 4 : 2) | i | (uu5Var.i(gt5Var) ? 32 : 16);
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            jw6 jw6VarB = ry1.e;
            if (jw6VarB == null) {
                iw6 iw6Var = new iw6("Outlined.DateRange", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                h1g h1gVar = new h1g(-72057594037927936L);
                q6b q6bVar = new q6b();
                q6bVar.j(7.0f, 11.0f);
                q6bVar.g(2.0f);
                q6bVar.o(2.0f);
                ee6.o(q6bVar, 7.0f, 13.0f, -2.0f);
                q6bVar.j(21.0f, 6.0f);
                q6bVar.o(14.0f);
                q6bVar.e(0.0f, 1.1f, -0.9f, 2.0f, -2.0f, 2.0f);
                q6bVar.h(5.0f, 22.0f);
                q6bVar.e(-1.11f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
                q6bVar.i(0.01f, -14.0f);
                q6bVar.e(0.0f, -1.1f, 0.88f, -2.0f, 1.99f, -2.0f);
                q6bVar.g(1.0f);
                q6bVar.h(6.0f, 2.0f);
                q6bVar.g(2.0f);
                q6bVar.o(2.0f);
                q6bVar.g(8.0f);
                q6bVar.h(16.0f, 2.0f);
                q6bVar.g(2.0f);
                q6bVar.o(2.0f);
                q6bVar.g(1.0f);
                q6bVar.e(1.1f, 0.0f, 2.0f, 0.9f, 2.0f, 2.0f);
                q6bVar.c();
                q6bVar.j(5.0f, 8.0f);
                q6bVar.g(14.0f);
                q6bVar.h(19.0f, 6.0f);
                ee6.o(q6bVar, 5.0f, 6.0f, 2.0f);
                q6bVar.j(19.0f, 20.0f);
                q6bVar.h(19.0f, 10.0f);
                q6bVar.h(5.0f, 10.0f);
                q6bVar.o(10.0f);
                q6bVar.g(14.0f);
                q6bVar.c();
                cg5.B(q6bVar, 15.0f, 13.0f, 2.0f, -2.0f);
                q6bVar.g(-2.0f);
                q6bVar.o(2.0f);
                q6bVar.c();
                q6bVar.j(11.0f, 13.0f);
                q6bVar.g(2.0f);
                q6bVar.o(-2.0f);
                q6bVar.g(-2.0f);
                q6bVar.o(2.0f);
                q6bVar.c();
                iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
                jw6VarB = iw6Var.b();
                ry1.e = jw6VarB;
            }
            v(jw6VarB, ual.d0(R.string.settings_watch_date, uu5Var), D0(ws3Var, uu5Var), ul8.N(-38155466, new b6(ws3Var, gt5Var, (byte) 6), uu5Var), uu5Var, 3072);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new nge(ws3Var, gt5Var, i, (byte) 2);
        }
    }

    /* JADX WARN: Type inference failed for: r6v12, types: [id5, ml4] */
    public static final void k0(final boolean z, final boolean z2, final boolean z3, final boolean z4, final boolean z5, final boolean z6, final boolean z7, final boolean z8, final boolean z9, final boolean z10, final boolean z11, final boolean z12, final gt5 gt5Var, final gt5 gt5Var2, final gt5 gt5Var3, final gt5 gt5Var4, final gt5 gt5Var5, final gt5 gt5Var6, final gt5 gt5Var7, final gt5 gt5Var8, final gt5 gt5Var9, uu5 uu5Var, final int i) {
        Object obj;
        int i2;
        String strL;
        long j;
        uu5 uu5Var2 = uu5Var;
        gt5Var.getClass();
        gt5Var2.getClass();
        gt5Var3.getClass();
        gt5Var4.getClass();
        gt5Var5.getClass();
        gt5Var6.getClass();
        gt5Var7.getClass();
        gt5Var8.getClass();
        gt5Var9.getClass();
        uu5Var2.k0(808814988);
        int i3 = i | (uu5Var2.h(z) ? 4 : 2) | (uu5Var2.h(z2) ? 32 : 16) | (uu5Var2.h(z3) ? 256 : 128) | (uu5Var2.h(z4) ? 2048 : 1024) | (uu5Var2.h(z5) ? 16384 : 8192) | (uu5Var2.h(z6) ? 131072 : 65536) | (uu5Var2.h(z7) ? 1048576 : 524288) | (uu5Var2.h(z8) ? 8388608 : 4194304) | (uu5Var2.h(z9) ? 67108864 : 33554432) | (uu5Var2.h(z10) ? 536870912 : 268435456);
        if (uu5Var2.Y(i3 & 1, ((i3 & 306783379) == 306783378 && (((((((((((uu5Var2.h(z11) ? (char) 4 : (char) 2) | (uu5Var2.h(z12) ? ' ' : (char) 16)) | (uu5Var2.i(gt5Var) ? (char) 256 : (char) 128)) | (uu5Var2.i(gt5Var2) ? (char) 2048 : (char) 1024)) | (uu5Var2.i(gt5Var3) ? (char) 16384 : (char) 8192)) | (uu5Var2.i(gt5Var4) ? (char) 0 : (char) 0)) | (uu5Var2.i(gt5Var5) ? (char) 0 : (char) 0)) | (uu5Var2.i(gt5Var6) ? (char) 0 : (char) 0)) | (uu5Var2.i(gt5Var7) ? (char) 0 : (char) 0)) | (uu5Var2.i(gt5Var8) ? (char) 0 : (char) 0)) & 306783379) == 306783378 && ((uu5Var2.i(gt5Var9) ? (char) 4 : (char) 2) & 3) == 2) ? false : true)) {
            Object objT = uu5Var2.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = tl8.B(Boolean.FALSE);
                uu5Var2.t0(objT);
            }
            e4a e4aVar = (e4a) objT;
            pw7 pw7VarW = bn1.w();
            pw7VarW.add(Boolean.valueOf(z));
            pw7VarW.add(Boolean.valueOf(z2));
            pw7VarW.add(Boolean.valueOf(z3));
            if (z10) {
                pw7VarW.add(Boolean.valueOf(z4));
            }
            if (z11) {
                pw7VarW.add(Boolean.valueOf(z5));
            }
            pw7VarW.add(Boolean.valueOf(z6));
            if (z12) {
                pw7VarW.add(Boolean.valueOf(z7));
            }
            pw7VarW.add(Boolean.valueOf(z8));
            pw7 pw7VarN = bn1.n(pw7VarW);
            if (pw7VarN == null || !pw7VarN.isEmpty()) {
                obj = null;
                ListIterator listIterator = pw7VarN.listIterator(0);
                i2 = 0;
                while (true) {
                    ow7 ow7Var = (ow7) listIterator;
                    if (!ow7Var.hasNext()) {
                        break;
                    }
                    if (!((Boolean) ow7Var.next()).booleanValue() && (i2 = i2 + 1) < 0) {
                        bn1.a0();
                        throw null;
                    }
                }
            } else {
                i2 = 0;
                obj = null;
            }
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
            be0 be0Var = jn4.c;
            pg1 pg1Var = xe8.G;
            bo2 bo2VarA = zn2.a(be0Var, pg1Var, uu5Var2, 0);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarF);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z13 = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z13) {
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
            sr9 sr9VarF2 = ttf.f(pr9Var, 1.0f);
            Object objT2 = uu5Var2.T();
            if (objT2 == jy1Var) {
                objT2 = new atd(e4aVar, (byte) 25);
                uu5Var2.t0(objT2);
            }
            sr9 sr9VarF1 = leg.F0(ayc.q(sr9VarF2, false, null, null, (et5) objT2, 15), 16.0f);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF3 = v7h.f0(uu5Var2, sr9VarF1);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, xhdVarA);
            tl8.P(e00Var2, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF3);
            int i4 = i2;
            rs6.a(s6e.G(), null, ttf.p(pr9Var, 24.0f), akd.n(uu5Var2).s, uu5Var2, 48, 0);
            xj7 xj7VarH = fk2.h(pr9Var, 16.0f, uu5Var2, 1.0f, true);
            bo2 bo2VarA2 = zn2.a(be0Var, pg1Var, uu5Var2, 0);
            int iHashCode3 = Long.hashCode(uu5Var2.U);
            scb scbVarM3 = uu5Var2.m();
            sr9 sr9VarF4 = v7h.f0(uu5Var2, xj7VarH);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, bo2VarA2);
            tl8.P(e00Var2, uu5Var2, scbVarM3);
            tb2.x(iHashCode3, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF4);
            ?? r6 = obj;
            r4h.b(ual.d0(R.string.settings_status_badges, uu5Var2), null, akd.n(uu5Var2).q, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var2).j, uu5Var2, 0, 0, 131066);
            if (i4 > 0) {
                uu5Var2.i0(-1178964760);
                strL = ual.V(R.plurals.badges_hidden_plural, i4, new Object[]{Integer.valueOf(i4)}, uu5Var2);
                uu5Var2.r(false);
            } else {
                strL = cg5.l(uu5Var2, -1178834622, R.string.settings_badges_all_visible, uu5Var2, false);
            }
            String str = strL;
            t5h t5hVar = akd.o(uu5Var2).l;
            if (i4 > 0) {
                uu5Var2.i0(-1178621931);
                j = akd.n(uu5Var2).a;
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(-1178535348);
                j = akd.n(uu5Var2).s;
                uu5Var2.r(false);
            }
            r4h.b(str, null, j, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var2, 0, 0, 131066);
            uu5Var2.r(true);
            rs6.a(gq4.R(), null, J0(ttf.p(pr9Var, 24.0f), ((Boolean) e4aVar.getValue()).booleanValue(), uu5Var2), akd.n(uu5Var2).s, uu5Var2, 48, 0);
            uu5Var2.r(true);
            ul8.f(((Boolean) e4aVar.getValue()).booleanValue(), null, qr4.d(r6, 15).a(qr4.f(ayc.o0(200, 0, r6, 6), 0.0f, 2)), qr4.m(r6, 15).a(qr4.g(ayc.o0(120, 0, et9.a, 2), 0.0f, 2)), null, ul8.N(1921725914, new vt5() { // from class: ahe
                @Override // defpackage.vt5
                public final Object g(Object obj2, Object obj3, Object obj4) {
                    uu5 uu5Var3 = (uu5) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    ((u20) obj2).getClass();
                    if (uu5Var3.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                        pr9 pr9Var2 = pr9.q;
                        sr9 sr9VarJ0 = leg.J0(pr9Var2, 56.0f, 0.0f, 16.0f, 8.0f, 2);
                        bo2 bo2VarA3 = zn2.a(jn4.c, xe8.G, uu5Var3, 0);
                        int iHashCode4 = Long.hashCode(uu5Var3.U);
                        scb scbVarM4 = uu5Var3.m();
                        sr9 sr9VarF5 = v7h.f0(uu5Var3, sr9VarJ0);
                        u03.d.getClass();
                        uu5Var3.m0();
                        if (uu5Var3.T) {
                            uu5Var3.l(ci7.l0);
                        } else {
                            uu5Var3.w0();
                        }
                        tl8.P(akd.y, uu5Var3, bo2VarA3);
                        tl8.P(akd.x, uu5Var3, scbVarM4);
                        tl8.P(akd.z, uu5Var3, Integer.valueOf(iHashCode4));
                        tl8.K(uu5Var3);
                        tl8.P(akd.w, uu5Var3, sr9VarF5);
                        r4h.b(ual.d0(R.string.settings_badges_tracking, uu5Var3), leg.J0(pr9Var2, 0.0f, 0.0f, 0.0f, 8.0f, 7), akd.n(uu5Var3).s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var3).n, uu5Var3, 48, 0, 131064);
                        float f2 = r9g.a;
                        a7e.h(-93458488360960L, nal.o(), ual.d0(R.string.settings_badge_watchlist, uu5Var3), z, gt5Var, null, uu5Var3, 0, 32);
                        a7e.h(-64890075304951808L, zsk.I(), ual.d0(R.string.settings_badge_watching, uu5Var3), z2, gt5Var2, null, uu5Var3, 0, 32);
                        a7e.h(-56138606992949248L, ul8.A(), ual.d0(R.string.settings_badge_watched, uu5Var3), z3, gt5Var3, null, uu5Var3, 0, 32);
                        r4h.b(fk2.l(16.0f, R.string.settings_badges_other, uu5Var3, uu5Var3, pr9Var2), leg.J0(pr9Var2, 0.0f, 0.0f, 0.0f, 8.0f, 7), akd.n(uu5Var3).s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var3).n, uu5Var3, 48, 0, 131064);
                        if (z10) {
                            uu5Var3.i0(711339512);
                            a7e.h(-71906432663945216L, uh7.P(), ual.d0(R.string.settings_badge_collected, uu5Var3), z4, gt5Var4, null, uu5Var3, 0, 32);
                            uu5Var3.r(false);
                        } else {
                            uu5Var3.i0(711702770);
                            uu5Var3.r(false);
                        }
                        if (z11) {
                            uu5Var3.i0(711752959);
                            a7e.h(-16281396385415168L, gq4.S(), ual.d0(R.string.settings_badge_favourite, uu5Var3), z5, gt5Var5, null, uu5Var3, 0, 32);
                            uu5Var3.r(false);
                        } else {
                            uu5Var3.i0(712109490);
                            uu5Var3.r(false);
                        }
                        a7e.h(-7236878159839232L, jn4.K(), ual.d0(R.string.settings_badge_note, uu5Var3), z6, gt5Var6, null, uu5Var3, 0, 32);
                        if (z12) {
                            uu5Var3.i0(712472624);
                            a7e.h(-37401391257354240L, k2a.E(), ual.d0(R.string.settings_badge_custom_list, uu5Var3), z7, gt5Var7, null, uu5Var3, 0, 32);
                            uu5Var3.r(false);
                        } else {
                            uu5Var3.i0(712843570);
                            uu5Var3.r(false);
                        }
                        a7e.h(-60739689493037056L, null, ual.d0(R.string.settings_badge_rating, uu5Var3), z8, gt5Var8, "10", uu5Var3, 196656, 0);
                        r4h.b(fk2.l(16.0f, R.string.settings_badges_progress_rows, uu5Var3, uu5Var3, pr9Var2), leg.J0(pr9Var2, 0.0f, 0.0f, 0.0f, 8.0f, 7), akd.n(uu5Var3).s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var3).n, uu5Var3, 48, 0, 131064);
                        a7e.h(-64890075304951808L, wj7.D(), ual.d0(R.string.settings_badge_streaming_services, uu5Var3), z9, gt5Var9, null, uu5Var3, 0, 32);
                        uu5Var3.r(true);
                    } else {
                        uu5Var3.b0();
                    }
                    return woi.a;
                }
            }, uu5Var), uu5Var, 1572870, 18);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(z, z2, z3, z4, z5, z6, z7, z8, z9, z10, z11, z12, gt5Var, gt5Var2, gt5Var3, gt5Var4, gt5Var5, gt5Var6, gt5Var7, gt5Var8, gt5Var9, i) { // from class: bhe
                public final /* synthetic */ boolean A;
                public final /* synthetic */ boolean B;
                public final /* synthetic */ boolean C;
                public final /* synthetic */ boolean D;
                public final /* synthetic */ gt5 E;
                public final /* synthetic */ gt5 F;
                public final /* synthetic */ gt5 G;
                public final /* synthetic */ gt5 H;
                public final /* synthetic */ gt5 I;
                public final /* synthetic */ gt5 J;
                public final /* synthetic */ gt5 K;
                public final /* synthetic */ gt5 L;
                public final /* synthetic */ gt5 M;
                public final /* synthetic */ boolean q;
                public final /* synthetic */ boolean t;
                public final /* synthetic */ boolean u;
                public final /* synthetic */ boolean v;
                public final /* synthetic */ boolean w;
                public final /* synthetic */ boolean x;
                public final /* synthetic */ boolean y;
                public final /* synthetic */ boolean z;

                @Override // defpackage.ut5
                public final Object p(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iK = nal.K(1);
                    a7e.k0(this.q, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, this.I, this.J, this.K, this.L, this.M, (uu5) obj2, iK);
                    return woi.a;
                }
            };
        }
    }

    public static final void l(lw3 lw3Var, gt5 gt5Var, uu5 uu5Var, int i) {
        gt5Var.getClass();
        uu5Var.k0(-195689822);
        int i2 = (uu5Var.e(lw3Var.ordinal()) ? 4 : 2) | i | (uu5Var.i(gt5Var) ? 32 : 16);
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            jw6 jw6VarB = lt4.j;
            if (jw6VarB == null) {
                iw6 iw6Var = new iw6("Outlined.Home", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                h1g h1gVar = new h1g(-72057594037927936L);
                q6b q6bVar = new q6b();
                q6bVar.j(12.0f, 5.69f);
                q6bVar.i(5.0f, 4.5f);
                q6bVar.n(18.0f);
                q6bVar.g(-2.0f);
                q6bVar.o(-6.0f);
                q6bVar.f(9.0f);
                q6bVar.o(6.0f);
                q6bVar.f(7.0f);
                q6bVar.o(-7.81f);
                q6bVar.i(5.0f, -4.5f);
                q6bVar.j(12.0f, 3.0f);
                q6bVar.h(2.0f, 12.0f);
                q6bVar.g(3.0f);
                q6bVar.o(8.0f);
                q6bVar.g(6.0f);
                q6bVar.o(-6.0f);
                q6bVar.g(2.0f);
                q6bVar.o(6.0f);
                q6bVar.g(6.0f);
                q6bVar.o(-8.0f);
                q6bVar.g(3.0f);
                q6bVar.h(12.0f, 3.0f);
                q6bVar.c();
                iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
                jw6VarB = iw6Var.b();
                lt4.j = jw6VarB;
            }
            v(jw6VarB, ual.d0(R.string.settings_default_bottom_tab, uu5Var), E0(lw3Var, uu5Var), ul8.N(-912170257, new b6(lw3Var, gt5Var, (byte) 10), uu5Var), uu5Var, 3072);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new nge(lw3Var, gt5Var, i, (byte) 7);
        }
    }

    public static final void l0(ome omeVar, tme tmeVar, uu5 uu5Var, int i) {
        ome omeVar2;
        boolean z;
        uu5Var.k0(-1920977842);
        byte b2 = 2;
        int i2 = i | (uu5Var.g(omeVar) ? 4 : 2) | (uu5Var.i(tmeVar) ? 32 : 16);
        byte b3 = 1;
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            pr9 pr9Var = pr9.q;
            dq4.a(leg.H0(pr9Var, 16.0f, 0.0f, 2), new ee0(8.0f, true, new ds()), null, null, 0, 0, ul8.N(355149747, new ene(omeVar, tmeVar, b3), uu5Var), uu5Var, 1572918, 60);
            omeVar2 = omeVar;
            dq4.a(leg.H0(pr9Var, 16.0f, 0.0f, 2), new ee0(8.0f, true, new ds()), null, null, 0, 0, ul8.N(-1036999766, new ene(omeVar2, tmeVar, b2), uu5Var), uu5Var, 1572918, 60);
            if (((k0) omeVar2.S).b() > 1) {
                uu5Var.i0(776316473);
                boolean zI = uu5Var.i(tmeVar);
                Object objT = uu5Var.T();
                if (zI || objT == a13.a) {
                    objT = new wfb(1, tmeVar, tme.class, "setAccent", "setAccent(Lcom/cinopsys/movieshows/core/database/preferences/AccentTheme;)V", 0, (byte) 26);
                    uu5Var.t0(objT);
                }
                d(omeVar2, (gt5) ((fu5) objT), uu5Var, i2 & 14);
                z = false;
            } else {
                z = false;
                uu5Var.i0(-1703951788);
            }
            uu5Var.r(z);
        } else {
            omeVar2 = omeVar;
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new fne(omeVar2, tmeVar, i, (byte) 1);
        }
    }

    public static final void m(mx3 mx3Var, boolean z, gt5 gt5Var, uu5 uu5Var, int i) {
        uu5 uu5Var2;
        gt5Var.getClass();
        uu5Var.k0(-1826559934);
        int i2 = (uu5Var.e(mx3Var.ordinal()) ? 4 : 2) | i | (uu5Var.h(z) ? 32 : 16) | (uu5Var.i(gt5Var) ? 256 : 128);
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            mx3 mx3Var2 = (mx3Var != mx3.u || z) ? mx3Var : mx3.t;
            uu5Var2 = uu5Var;
            v(uh7.S(), ual.d0(R.string.settings_default_media_tab, uu5Var), F0(mx3Var2, uu5Var), ul8.N(1134828239, new xt0(z, mx3Var2, gt5Var), uu5Var), uu5Var2, 3072);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new kd0((Object) mx3Var, z, (Object) gt5Var, i, (byte) 19);
        }
    }

    public static final void m0(xjg xjgVar, sr9 sr9Var, boolean z, boolean z2, boolean z3, gt5 gt5Var, cz2 cz2Var, uu5 uu5Var, int i) {
        int i2;
        cz2 cz2Var2;
        boolean z4;
        boolean z5;
        gt5 gt5Var2;
        gt5 gt5Var3;
        cz2 cz2Var3 = dok.n0;
        uu5Var.k0(-741495334);
        if ((i & 6) == 0) {
            i2 = (uu5Var.i(xjgVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.i(cz2Var3) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.g(sr9Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var.h(z) ? 2048 : 1024;
        }
        int i3 = i2 | 1794048;
        if ((12582912 & i) == 0) {
            i3 |= uu5Var.i(cz2Var) ? 8388608 : 4194304;
        }
        if (uu5Var.Y(i3 & 1, (4793491 & i3) != 4793490)) {
            Object objT = uu5Var.T();
            byte b2 = 13;
            Object obj = a13.a;
            if (objT == obj) {
                objT = new f9g(b2);
                uu5Var.t0(objT);
            }
            gt5 gt5Var4 = (gt5) objT;
            jr jrVar = xjgVar.a;
            jr jrVar2 = xjgVar.a;
            boolean z6 = ((yjg) jrVar.h.getValue()) == yjg.u;
            uu5Var.i0(-869697757);
            uu5Var.r(false);
            dsa dsaVar = dsa.t;
            sr9 sr9VarC = bn1.c(sr9Var, jrVar, dsaVar, z6, null);
            wa9 wa9VarC = tn1.c(xe8.u, true);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarC);
            u03.d.getClass();
            uu5Var.m0();
            boolean z7 = uu5Var.T;
            et5 et5Var = ci7.l0;
            if (z7) {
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
            yn1 yn1Var = yn1.a;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarB = yn1Var.b(pr9Var);
            int i4 = (i3 << 6) & 7168;
            ce0 ce0Var = jn4.a;
            qg1 qg1Var = xe8.D;
            xhd xhdVarA = uhd.a(ce0Var, qg1Var, uu5Var, 0);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarB);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(et5Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, xhdVarA);
            tl8.P(e00Var2, uu5Var, scbVarM2);
            tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF1);
            Integer numValueOf2 = Integer.valueOf(((i4 >> 6) & 112) | 6);
            aid aidVar = aid.a;
            cz2Var3.g(aidVar, uu5Var, numValueOf2);
            uu5Var.r(true);
            boolean zI = ((i3 & 7168) == 2048) | ((57344 & i3) == 16384) | uu5Var.i(xjgVar);
            Object objT2 = uu5Var.T();
            if (zI || objT2 == obj) {
                objT2 = new uh(xjgVar, z, (byte) 13);
                uu5Var.t0(objT2);
            }
            sr9 sr9VarE = f81.e(pr9Var, jrVar2, dsaVar, (ut5) objT2);
            int i5 = (i3 >> 12) & 7168;
            xhd xhdVarA2 = uhd.a(ce0Var, qg1Var, uu5Var, 0);
            int iHashCode3 = Long.hashCode(uu5Var.U);
            scb scbVarM3 = uu5Var.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var, sr9VarE);
            uu5Var.m0();
            int i6 = i3;
            if (uu5Var.T) {
                uu5Var.l(et5Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, xhdVarA2);
            tl8.P(e00Var2, uu5Var, scbVarM3);
            tb2.x(iHashCode3, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF2);
            cz2Var2 = cz2Var;
            cz2Var2.g(aidVar, uu5Var, Integer.valueOf(((i5 >> 6) & 112) | 6));
            z4 = true;
            uu5Var.r(true);
            uu5Var.r(true);
            yjg yjgVar = (yjg) jrVar2.h.getValue();
            boolean zI2 = uu5Var.i(xjgVar) | ((i6 & 3670016) == 1048576);
            Object objT3 = uu5Var.T();
            if (zI2 || objT3 == obj) {
                gt5Var3 = gt5Var4;
                objT3 = new lhg((byte) 2, null, xjgVar, gt5Var3);
                uu5Var.t0(objT3);
            } else {
                gt5Var3 = gt5Var4;
            }
            jn4.i(yjgVar, gt5Var3, (ut5) objT3, uu5Var);
            z5 = true;
            gt5Var2 = gt5Var3;
        } else {
            cz2Var2 = cz2Var;
            uu5Var.b0();
            z4 = z2;
            z5 = z3;
            gt5Var2 = gt5Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new p10(xjgVar, sr9Var, z, z4, z5, gt5Var2, cz2Var2, i);
        }
    }

    public static final void n(zkg zkgVar, float f2, uu5 uu5Var, int i) {
        int i2;
        uu5Var.k0(1960700197);
        byte b2 = 2;
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(zkgVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.d(f2) ? 32 : 16;
        }
        if (!uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            uu5Var.b0();
        } else if (zkgVar.equals(xkg.a)) {
            uu5Var.i0(-1257749759);
            E(f2, (i2 >> 3) & 14, uu5Var);
            uu5Var.r(false);
        } else {
            if (!(zkgVar instanceof ykg)) {
                throw q8k.g(-1257751164, uu5Var, false);
            }
            uu5Var.i0(-1257747450);
            dq4.d(ck7.O(e77.o(((ykg) zkgVar).a).d, 0, uu5Var), null, dtk.g(ttf.p(pr9.q, f2), khd.b((0.22f * f2) + 0.0f)), null, null, 0.0f, null, uu5Var, 56, 120);
            uu5Var.r(false);
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new r34(zkgVar, f2, i, b2);
        }
    }

    public static final void n0(int i, gt5 gt5Var, uu5 uu5Var, String str, boolean z) {
        uu5 uu5Var2;
        String str2;
        uu5Var.k0(-1159239344);
        int i2 = (uu5Var.g(str) ? 4 : 2) | i | (uu5Var.h(z) ? 32 : 16) | (uu5Var.i(gt5Var) ? 256 : 128);
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            uu5Var2 = uu5Var;
            str2 = str;
            D(str2, o7g.v0(pr9.q, z, new hgd(2), gt5Var), null, null, ul8.N(-751904107, new x10((byte) 24, z), uu5Var), uu5Var2, (i2 & 14) | 24576, 12);
        } else {
            uu5Var2 = uu5Var;
            str2 = str;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new wge(str2, z, gt5Var, i);
        }
    }

    public static final void o(cz2 cz2Var, uu5 uu5Var, int i) {
        uu5Var.k0(-1162635549);
        if (uu5Var.Y(i & 1, (i & 3) != 2)) {
            ick.c(o7e.a.a(null), cz2Var, uu5Var, 48);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new gm(cz2Var, i, (byte) 25);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0055  */
    /* JADX WARN: Code duplicated, block: B:28:0x0057  */
    /* JADX WARN: Code duplicated, block: B:31:0x0060 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0062  */
    /* JADX WARN: Code duplicated, block: B:33:0x0066  */
    /* JADX WARN: Code duplicated, block: B:36:0x006c  */
    /* JADX WARN: Code duplicated, block: B:37:0x006e  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:48:0x0192  */
    /* JADX WARN: Code duplicated, block: B:50:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:53:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:55:? A[RETURN, SYNTHETIC] */
    public static final void o0(String str, String str2, sr9 sr9Var, uu5 uu5Var, int i, int i2) {
        String str3;
        int i3;
        sr9 sr9Var2;
        boolean z;
        String str4;
        sr9 sr9Var3;
        f0d f0dVarW;
        String str5;
        pr9 pr9Var;
        sr9 sr9Var4;
        String str6;
        uu5 uu5Var2 = uu5Var;
        str.getClass();
        uu5Var2.k0(693116617);
        int i4 = (uu5Var2.g(str) ? 4 : 2) | i;
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 = i4 | 48;
            str3 = str2;
        } else {
            str3 = str2;
            i3 = i4 | (uu5Var2.g(str3) ? 32 : 16);
        }
        int i6 = i2 & 4;
        if (i6 == 0) {
            if ((i & 384) == 0) {
                sr9Var2 = sr9Var;
                i3 |= uu5Var2.g(sr9Var2) ? 256 : 128;
            }
            if ((i3 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var2.Y(i3 & 1, z)) {
                if (i5 != 0) {
                    str5 = null;
                } else {
                    str5 = str3;
                }
                pr9Var = pr9.q;
                if (i6 != 0) {
                    sr9Var4 = pr9Var;
                } else {
                    sr9Var4 = sr9Var2;
                }
                sr9 sr9VarJ0 = leg.J0(leg.H0(sr9Var4, 2.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 11.0f, 7);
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
                zk4 zk4Var = sl8.a;
                sr9 sr9Var5 = sr9Var4;
                int i7 = i3;
                r4h.b(str, null, ((pl8) uu5Var2.k(zk4Var)).a.q, null, qt.D(16), null, po5.A, qt.C(-0.2d), null, null, 0L, 0, false, 0, 0, null, null, uu5Var2, (i3 & 14) | 1597440, 0, 261802);
                uu5Var2 = uu5Var2;
                if (str5 != null || xcg.X0(str5)) {
                    str6 = str5;
                    uu5Var2.i0(56305871);
                    uu5Var2.r(false);
                } else {
                    bvc.p(3.0f, 56006039, uu5Var2, uu5Var2, pr9Var);
                    String str7 = str5;
                    r4h.b(str7, ttf.v(pr9Var, 0.0f, 320.0f, 1), ((pl8) uu5Var2.k(zk4Var)).a.s, null, qt.C(12.5d), null, null, 0L, null, null, qt.D(18), 0, false, 0, 0, null, null, uu5Var2, ((i7 >> 3) & 14) | 24624, 48, 260072);
                    str6 = str7;
                    uu5Var2 = uu5Var2;
                    uu5Var2.r(false);
                }
                uu5Var2.r(true);
                str4 = str6;
                sr9Var3 = sr9Var5;
            } else {
                uu5Var2.b0();
                str4 = str3;
                sr9Var3 = sr9Var2;
            }
            f0dVarW = uu5Var2.w();
            if (f0dVarW != null) {
                f0dVarW.d = new en4(str, str4, sr9Var3, i, i2, (byte) 2);
            }
        }
        i3 |= 384;
        sr9Var2 = sr9Var;
        if ((i3 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (uu5Var2.Y(i3 & 1, z)) {
            if (i5 != 0) {
                str5 = null;
            } else {
                str5 = str3;
            }
            pr9Var = pr9.q;
            if (i6 != 0) {
                sr9Var4 = pr9Var;
            } else {
                sr9Var4 = sr9Var2;
            }
            sr9 sr9VarJ1 = leg.J0(leg.H0(sr9Var4, 2.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 11.0f, 7);
            bo2 bo2VarA2 = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarJ1);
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
            zk4 zk4Var2 = sl8.a;
            sr9 sr9Var6 = sr9Var4;
            int i8 = i3;
            r4h.b(str, null, ((pl8) uu5Var2.k(zk4Var2)).a.q, null, qt.D(16), null, po5.A, qt.C(-0.2d), null, null, 0L, 0, false, 0, 0, null, null, uu5Var2, (i3 & 14) | 1597440, 0, 261802);
            uu5Var2 = uu5Var2;
            if (str5 != null) {
                str6 = str5;
                uu5Var2.i0(56305871);
                uu5Var2.r(false);
            } else {
                str6 = str5;
                uu5Var2.i0(56305871);
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
            str4 = str6;
            sr9Var3 = sr9Var6;
        } else {
            uu5Var2.b0();
            str4 = str3;
            sr9Var3 = sr9Var2;
        }
        f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new en4(str, str4, sr9Var3, i, i2, (byte) 2);
        }
    }

    public static final void p(int i, int i2, et5 et5Var, uu5 uu5Var, boolean z) {
        int i3;
        boolean z2;
        int i4;
        String strL;
        long j;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(1565523888);
        int i5 = i2 | (uu5Var.h(z) ? 4 : 2) | (uu5Var2.e(i) ? 32 : 16);
        if (uu5Var2.Y(i5 & 1, (i5 & 147) != 146)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF0 = leg.F0(ayc.q(ttf.f(pr9Var, 1.0f), false, null, null, et5Var, 15), 16.0f);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarF0);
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
            tl8.P(e00Var4, uu5Var2, sr9VarF1);
            rs6.a(nsh.j(), null, ttf.p(pr9Var, 24.0f), akd.n(uu5Var2).s, uu5Var2, 48, 0);
            xj7 xj7VarH = fk2.h(pr9Var, 16.0f, uu5Var2, 1.0f, true);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var2, xj7VarH);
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
            z2 = z;
            r4h.b(ual.d0(R.string.settings_discover_filters, uu5Var2), null, akd.n(uu5Var2).q, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var2).j, uu5Var, 0, 0, 131066);
            if (i > 0) {
                uu5Var.i0(-1681278354);
                i4 = i;
                strL = ual.V(R.plurals.discover_filters_active_plural, i4, new Object[]{Integer.valueOf(i)}, uu5Var);
                uu5Var.r(false);
            } else {
                i4 = i;
                strL = cg5.l(uu5Var, -1681044583, R.string.settings_discover_filters_none, uu5Var, false);
            }
            t5h t5hVar = akd.o(uu5Var).l;
            if (i4 > 0) {
                uu5Var.i0(-1680838929);
                j = akd.n(uu5Var).a;
                uu5Var.r(false);
            } else {
                uu5Var.i0(-1680760282);
                j = akd.n(uu5Var).s;
                uu5Var.r(false);
            }
            i3 = i;
            r4h.b(strL, null, j, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var, 0, 0, 131066);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
            rs6.a(gq4.R(), null, J0(ttf.p(pr9Var, 24.0f), z2, uu5Var2), akd.n(uu5Var2).s, uu5Var2, 48, 0);
            uu5Var2.r(true);
        } else {
            i3 = i;
            z2 = z;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new du2(i3, i2, et5Var, z2);
        }
    }

    public static final void p0(final String str, vx5 vx5Var, final s5h s5hVar, int i, uu5 uu5Var, final int i2, final int i3) {
        int i4;
        uu5Var.k0(-192911377);
        int i5 = (uu5Var.g(str) ? 4 : 2) | i2;
        int i6 = i3 & 2;
        byte b2 = 16;
        if (i6 != 0) {
            i4 = i5 | 48;
        } else {
            i4 = i5 | (uu5Var.g(vx5Var) ? 32 : 16);
        }
        int i7 = i4 | (uu5Var.g(s5hVar) ? 256 : 128);
        int i8 = i3 & 8;
        if (i8 != 0) {
            i7 |= 3072;
        } else if ((i2 & 3072) == 0) {
            i7 |= uu5Var.e(i) ? 2048 : 1024;
        }
        if ((i7 & 1171) == 1170 && uu5Var.G()) {
            uu5Var.b0();
        } else {
            uu5Var.d0();
            if ((i2 & 1) == 0 || uu5Var.D()) {
                if (i6 != 0) {
                    vx5Var = tx5.a;
                }
                if (i8 != 0) {
                    i = Integer.MAX_VALUE;
                }
            } else {
                uu5Var.b0();
            }
            uu5Var.s();
            uu5Var.j0(1849434622);
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                objT = q4h.z;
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
            tl8.P(new r8g((byte) 14), uu5Var, str);
            tl8.P(new r8g((byte) 15), uu5Var, vx5Var);
            tl8.P(new r8g(b2), uu5Var, s5hVar);
            r8g r8gVar = new r8g((byte) 17);
            if (uu5Var.T || !e77.i(uu5Var.T(), Integer.valueOf(i))) {
                uu5Var.t0(Integer.valueOf(i));
                uu5Var.b(r8gVar, Integer.valueOf(i));
            }
            lra.x(uu5Var, true, false, false);
        }
        final vx5 vx5Var2 = vx5Var;
        final int i9 = i;
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: o4h
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    a7e.p0(str, vx5Var2, s5hVar, i9, (uu5) obj, nal.K(i2 | 1), i3);
                    return woi.a;
                }
            };
        }
    }

    public static final void q(final boolean z, final boolean z2, final boolean z3, final boolean z4, final boolean z5, boolean z6, final boolean z7, final boolean z8, final boolean z9, final boolean z10, final boolean z11, final boolean z12, boolean z13, final gt5 gt5Var, final gt5 gt5Var2, final gt5 gt5Var3, final gt5 gt5Var4, final gt5 gt5Var5, final gt5 gt5Var6, final gt5 gt5Var7, final gt5 gt5Var8, final gt5 gt5Var9, final gt5 gt5Var10, final gt5 gt5Var11, uu5 uu5Var, final int i) {
        final boolean z14;
        boolean z15;
        int i2;
        gt5Var.getClass();
        gt5Var2.getClass();
        gt5Var3.getClass();
        gt5Var4.getClass();
        gt5Var5.getClass();
        gt5Var6.getClass();
        gt5Var7.getClass();
        gt5Var8.getClass();
        gt5Var9.getClass();
        gt5Var10.getClass();
        gt5Var11.getClass();
        uu5Var.k0(342527054);
        int i3 = i | (uu5Var.h(z) ? 4 : 2) | (uu5Var.h(z2) ? 32 : 16) | (uu5Var.h(z3) ? 256 : 128) | (uu5Var.h(z4) ? 2048 : 1024) | (uu5Var.h(z5) ? 16384 : 8192) | (uu5Var.h(z6) ? 131072 : 65536) | (uu5Var.h(z7) ? 1048576 : 524288) | (uu5Var.h(z8) ? 8388608 : 4194304) | (uu5Var.h(z9) ? 67108864 : 33554432) | (uu5Var.h(z10) ? 536870912 : 268435456);
        if (uu5Var.Y(i3 & 1, ((i3 & 306783379) == 306783378 && (((((((((((uu5Var.h(z11) ? (char) 4 : (char) 2) | (uu5Var.h(z12) ? ' ' : (char) 16)) | (uu5Var.h(z13) ? 256 : 128)) | (uu5Var.i(gt5Var) ? 2048 : 1024)) | (uu5Var.i(gt5Var2) ? (char) 16384 : (char) 8192)) | (uu5Var.i(gt5Var3) ? (char) 0 : (char) 0)) | (uu5Var.i(gt5Var4) ? (char) 0 : (char) 0)) | (uu5Var.i(gt5Var5) ? (char) 0 : (char) 0)) | (uu5Var.i(gt5Var6) ? (char) 0 : (char) 0)) | (uu5Var.i(gt5Var7) ? (char) 0 : (char) 0)) & 306783379) == 306783378 && (((((uu5Var.i(gt5Var8) ? (char) 4 : (char) 2) | (uu5Var.i(gt5Var9) ? ' ' : (char) 16)) | (uu5Var.i(gt5Var10) ? (char) 256 : (char) 128)) | (uu5Var.i(gt5Var11) ? (char) 2048 : (char) 1024)) & 1171) == 1170) ? false : true)) {
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = tl8.B(Boolean.FALSE);
                uu5Var.t0(objT);
            }
            e4a e4aVar = (e4a) objT;
            pw7 pw7VarW = bn1.w();
            pw7VarW.add(new pc5(R.string.settings_hide_watched, new bd5(gt5Var, z), new bd5(gt5Var2, z2), new bd5(gt5Var3, z3), 12.0f));
            pw7VarW.add(new pc5(R.string.settings_hide_watching, null, new bd5(gt5Var4, z4), new bd5(gt5Var5, z5), 12.0f));
            z14 = z6;
            pw7VarW.add(new pc5(R.string.settings_hide_watchlist, new bd5(gt5Var6, z14), new bd5(gt5Var7, z7), new bd5(gt5Var8, z8), 12.0f));
            if (z12) {
                pw7VarW.add(new pc5(R.string.settings_hide_collected, new bd5(gt5Var9, z9), new bd5(gt5Var10, z10), new bd5(gt5Var11, z11), 0.0f));
            }
            pw7 pw7VarN = bn1.n(pw7VarW);
            ListIterator listIterator = pw7VarN.listIterator(0);
            int i4 = 0;
            while (true) {
                ow7 ow7Var = (ow7) listIterator;
                if (!ow7Var.hasNext()) {
                    sr9 sr9VarF = ttf.f(pr9.q, 1.0f);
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
                    boolean zBooleanValue = ((Boolean) e4aVar.getValue()).booleanValue();
                    Object objT2 = uu5Var.T();
                    if (objT2 == jy1Var) {
                        objT2 = new atd(e4aVar, (byte) 26);
                        uu5Var.t0(objT2);
                    }
                    p(i4, 384, (et5) objT2, uu5Var, zBooleanValue);
                    z15 = z13;
                    ul8.f(((Boolean) e4aVar.getValue()).booleanValue(), null, qr4.d(null, 15).a(qr4.f(ayc.o0(200, 0, null, 6), 0.0f, 2)), qr4.m(null, 15).a(qr4.g(ayc.o0(120, 0, et9.a, 2), 0.0f, 2)), null, ul8.N(-1324165568, new x65((Object) pw7VarN, z15, (byte) 4), uu5Var), uu5Var, 1572870, 18);
                    uu5Var.r(true);
                    break;
                }
                pc5 pc5Var = (pc5) ow7Var.next();
                bd5 bd5Var = pc5Var.b;
                bd5 bd5Var2 = pc5Var.c;
                bd5 bd5Var3 = pc5Var.d;
                if (!z13) {
                    bd5Var3 = null;
                }
                ArrayList arrayList = (ArrayList) ze0.M0(new bd5[]{bd5Var, bd5Var2, bd5Var3});
                if (arrayList.isEmpty()) {
                    i2 = 0;
                } else {
                    int size = arrayList.size();
                    int i5 = 0;
                    i2 = 0;
                    while (i5 < size) {
                        Object obj = arrayList.get(i5);
                        i5++;
                        ArrayList arrayList2 = arrayList;
                        if (((bd5) obj).a && (i2 = i2 + 1) < 0) {
                            bn1.a0();
                            throw null;
                        }
                        arrayList = arrayList2;
                    }
                }
                i4 += i2;
            }
        } else {
            z14 = z6;
            z15 = z13;
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            final boolean z16 = z15;
            f0dVarW.d = new ut5(z, z2, z3, z4, z5, z14, z7, z8, z9, z10, z11, z12, z16, gt5Var, gt5Var2, gt5Var3, gt5Var4, gt5Var5, gt5Var6, gt5Var7, gt5Var8, gt5Var9, gt5Var10, gt5Var11, i) { // from class: che
                public final /* synthetic */ boolean A;
                public final /* synthetic */ boolean B;
                public final /* synthetic */ boolean C;
                public final /* synthetic */ boolean D;
                public final /* synthetic */ boolean E;
                public final /* synthetic */ gt5 F;
                public final /* synthetic */ gt5 G;
                public final /* synthetic */ gt5 H;
                public final /* synthetic */ gt5 I;
                public final /* synthetic */ gt5 J;
                public final /* synthetic */ gt5 K;
                public final /* synthetic */ gt5 L;
                public final /* synthetic */ gt5 M;
                public final /* synthetic */ gt5 N;
                public final /* synthetic */ gt5 O;
                public final /* synthetic */ gt5 P;
                public final /* synthetic */ boolean q;
                public final /* synthetic */ boolean t;
                public final /* synthetic */ boolean u;
                public final /* synthetic */ boolean v;
                public final /* synthetic */ boolean w;
                public final /* synthetic */ boolean x;
                public final /* synthetic */ boolean y;
                public final /* synthetic */ boolean z;

                @Override // defpackage.ut5
                public final Object p(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iK = nal.K(1);
                    a7e.q(this.q, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, this.I, this.J, this.K, this.L, this.M, this.N, this.O, this.P, (uu5) obj2, iK);
                    return woi.a;
                }
            };
        }
    }

    public static final void q0(q6h q6hVar, gt5 gt5Var, uu5 uu5Var, int i) {
        gt5Var.getClass();
        uu5Var.k0(-1713320951);
        byte b2 = 4;
        int i2 = (uu5Var.e(q6hVar.ordinal()) ? 4 : 2) | i | (uu5Var.i(gt5Var) ? 32 : 16);
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            o7h o7hVar = (o7h) uu5Var.k(p7h.a);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = jn4.B(uu5Var);
                uu5Var.t0(objT);
            }
            hc3 hc3Var = (hc3) objT;
            Object objT2 = uu5Var.T();
            if (objT2 == jy1Var) {
                objT2 = new LinkedHashMap();
                uu5Var.t0(objT2);
            }
            v(gk7.z(), ual.d0(R.string.settings_theme, uu5Var), I0(q6hVar, uu5Var), ul8.N(-128674410, new rj1((Object) q6hVar, objT2, (Object) o7hVar, (Object) hc3Var, (Object) gt5Var, (byte) 11), uu5Var), uu5Var, 3072);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new nge(q6hVar, gt5Var, i, b2);
        }
    }

    public static final void r(gt5 gt5Var, et5 et5Var, uu5 uu5Var, int i) {
        gt5Var.getClass();
        et5Var.getClass();
        uu5Var.k0(956080724);
        int i2 = (uu5Var.i(gt5Var) ? 4 : 2) | i | (uu5Var.i(et5Var) ? 32 : 16);
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            xqe xqeVarJ = i53.J(0, 3, null, uu5Var);
            Object[] objArr = new Object[0];
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                objT = new s1e((byte) 9);
                uu5Var.t0(objT);
            }
            qf2.a(et5Var, null, xqeVarJ, 0L, null, null, null, ul8.N(258215259, new qa0(bf3.W(objArr, (et5) objT, uu5Var, 48), et5Var, gt5Var, (byte) 27), uu5Var), uu5Var, ((i2 >> 3) & 14) | 12582912, 122);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new uwa(gt5Var, et5Var, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:60:0x012a  */
    public static final void r0(ome omeVar, tme tmeVar, et5 et5Var, uu5 uu5Var, int i) {
        f5h f5hVar;
        Object obj;
        jy1 jy1Var;
        Object obj2;
        boolean z;
        Object obj3;
        boolean z2;
        long j;
        char c2;
        boolean z3;
        boolean z4;
        boolean z5;
        Object obj4;
        boolean z6;
        uu5 uu5Var2;
        boolean z7;
        boolean z8;
        uu5 uu5Var3 = uu5Var;
        uu5Var3.k0(-1526992082);
        int i2 = i | (uu5Var3.g(omeVar) ? 4 : 2) | (uu5Var3.i(tmeVar) ? 32 : 16) | (uu5Var3.i(et5Var) ? 256 : 128);
        byte b2 = 1;
        if (uu5Var3.Y(i2 & 1, (i2 & 147) != 146)) {
            Object objD0 = g06.f(uu5Var3) ? ayc.d0() : ayc.o0(150, 0, null, 6);
            boolean z9 = omeVar.l;
            f5h f5hVar2 = omeVar.o;
            boolean z10 = omeVar.m;
            jy1 jy1Var2 = a13.a;
            if (z9 || z10) {
                vke vkeVarC = omeVar.c();
                rke rkeVar = vkeVarC instanceof rke ? (rke) vkeVarC : null;
                if (rkeVar != null) {
                    Map map = ldh.a;
                    if (rkeVar.f != hdh.t) {
                        uu5Var3.i0(1672747376);
                        f5h f5hVar3 = f5h.q;
                        List listM0 = ze0.M0(new f5h[]{z9 ? f5hVar3 : null, z10 ? f5h.t : null, f5h.u});
                        boolean zI = uu5Var3.i(tmeVar);
                        Object objT = uu5Var3.T();
                        if (zI || objT == jy1Var2) {
                            f5hVar = f5hVar3;
                            obj = objD0;
                            jy1Var = jy1Var2;
                            wfb wfbVar = new wfb(1, tmeVar, tme.class, "setTextOnCard", "setTextOnCard(Lcom/cinopsys/movieshows/domain/sharecard/TextOnCard;)V", 0, (byte) 27);
                            uu5Var3.t0(wfbVar);
                            objT = wfbVar;
                        } else {
                            obj = objD0;
                            jy1Var = jy1Var2;
                            f5hVar = f5hVar3;
                        }
                        np6 np6Var = new np6((byte) 26);
                        gt5 gt5Var = (gt5) ((fu5) objT);
                        Object objT2 = uu5Var3.T();
                        if (objT2 == jy1Var) {
                            objT2 = new kge((byte) 29);
                            uu5Var3.t0(objT2);
                        }
                        obj2 = tmeVar;
                        S(listM0, f5hVar2, np6Var, gt5Var, (gt5) objT2, false, uu5Var, 24576, 32);
                        ul8.d(f5hVar2 == f5hVar && z9 && f5hVar2 == f5hVar && (omeVar.H || omeVar.G != null), null, null, null, null, ul8.N(-369178789, new j21(omeVar, et5Var, b2), uu5Var), uu5Var, 196608, 30);
                        uu5Var3 = uu5Var;
                        uu5Var3.r(false);
                    } else {
                        obj = objD0;
                        obj2 = tmeVar;
                        jy1Var = jy1Var2;
                        uu5Var3.i0(1673427764);
                        uu5Var3.r(false);
                    }
                } else {
                    obj = objD0;
                    obj2 = tmeVar;
                    jy1Var = jy1Var2;
                    uu5Var3.i0(1673427764);
                    uu5Var3.r(false);
                }
            } else {
                obj = objD0;
                obj2 = tmeVar;
                jy1Var = jy1Var2;
                uu5Var3.i0(1673427764);
                uu5Var3.r(false);
            }
            boolean z11 = omeVar.p;
            jw6 jw6VarT = h7e.T();
            boolean z12 = omeVar.q;
            boolean zI2 = uu5Var3.i(obj2);
            Object objT3 = uu5Var3.T();
            if (zI2 || objT3 == jy1Var) {
                Object obj5 = obj2;
                z = z12;
                wfb wfbVar2 = new wfb(1, obj5, tme.class, "setShowRating", "setShowRating(Z)V", 0, (byte) 29);
                obj3 = obj5;
                uu5Var3.t0(wfbVar2);
                objT3 = wfbVar2;
            } else {
                obj3 = obj2;
                z = z12;
            }
            sre sreVar = new sre(z11, R.string.share_card_screen_my_rating, jw6VarT, z, (gt5) ((fu5) objT3));
            boolean z13 = omeVar.n && (omeVar.c() instanceof rke);
            jw6 jw6VarB = hoe.C;
            if (jw6VarB == null) {
                iw6 iw6Var = new iw6("Outlined.BarChart", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                h1g h1gVar = new h1g(-72057594037927936L);
                ArrayList arrayList = new ArrayList(32);
                arrayList.add(new x6b(4.0f, 9.0f));
                arrayList.add(new d7b(4.0f));
                arrayList.add(new j7b(11.0f));
                arrayList.add(new d7b(-4.0f));
                t6b t6bVar = t6b.c;
                arrayList.add(t6bVar);
                iw6.a(iw6Var, arrayList, 0, h1gVar);
                h1g h1gVar2 = new h1g(-72057594037927936L);
                ArrayList arrayList2 = new ArrayList(32);
                arrayList2.add(new x6b(16.0f, 13.0f));
                arrayList2.add(new d7b(4.0f));
                arrayList2.add(new j7b(7.0f));
                arrayList2.add(new d7b(-4.0f));
                arrayList2.add(t6bVar);
                iw6.a(iw6Var, arrayList2, 0, h1gVar2);
                h1g h1gVar3 = new h1g(-72057594037927936L);
                ArrayList arrayList3 = new ArrayList(32);
                arrayList3.add(new x6b(10.0f, 4.0f));
                arrayList3.add(new d7b(4.0f));
                arrayList3.add(new j7b(16.0f));
                arrayList3.add(new d7b(-4.0f));
                arrayList3.add(t6bVar);
                iw6.a(iw6Var, arrayList3, 0, h1gVar3);
                jw6VarB = iw6Var.b();
                hoe.C = jw6VarB;
            }
            jw6 jw6Var = jw6VarB;
            boolean z14 = omeVar.r;
            boolean zI3 = uu5Var3.i(obj3);
            Object objT4 = uu5Var3.T();
            if (zI3 || objT4 == jy1Var) {
                z2 = z14;
                j = -72057594037927936L;
                kne kneVar = new kne(1, tmeVar, tme.class, "setOtherRatings", "setOtherRatings(Z)V", 0, (byte) 0);
                obj3 = tmeVar;
                uu5Var3.t0(kneVar);
                objT4 = kneVar;
            } else {
                z2 = z14;
                j = -72057594037927936L;
            }
            sre sreVar2 = new sre(z13, R.string.share_card_screen_other_ratings, jw6Var, z2, (gt5) ((fu5) objT4));
            boolean z15 = omeVar.C;
            jw6 jw6VarB2 = h8e.j;
            if (jw6VarB2 != null) {
                c2 = 0;
            } else {
                iw6 iw6Var2 = new iw6("Outlined.CalendarToday", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                h1g h1gVar4 = new h1g(j);
                q6b q6bVar = new q6b();
                q6bVar.j(20.0f, 3.0f);
                q6bVar.g(-1.0f);
                q6bVar.h(19.0f, 1.0f);
                q6bVar.g(-2.0f);
                q6bVar.o(2.0f);
                q6bVar.h(7.0f, 3.0f);
                q6bVar.h(7.0f, 1.0f);
                q6bVar.h(5.0f, 1.0f);
                q6bVar.o(2.0f);
                q6bVar.h(4.0f, 3.0f);
                q6bVar.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                q6bVar.o(16.0f);
                q6bVar.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                q6bVar.g(16.0f);
                q6bVar.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                q6bVar.h(22.0f, 5.0f);
                q6bVar.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                lra.y(q6bVar, 20.0f, 21.0f, 4.0f, 21.0f);
                tb2.C(q6bVar, 4.0f, 10.0f, 16.0f, 11.0f);
                c2 = 0;
                q6bVar.j(20.0f, 8.0f);
                q6bVar.h(4.0f, 8.0f);
                tb2.C(q6bVar, 4.0f, 5.0f, 16.0f, 3.0f);
                iw6.a(iw6Var2, q6bVar.a, 0, h1gVar4);
                jw6VarB2 = iw6Var2.b();
                h8e.j = jw6VarB2;
            }
            jw6 jw6Var2 = jw6VarB2;
            boolean z16 = omeVar.D;
            boolean zI4 = uu5Var3.i(obj3);
            Object objT5 = uu5Var3.T();
            if (zI4 || objT5 == jy1Var) {
                z3 = z15;
                kne kneVar2 = new kne(1, tmeVar, tme.class, "setWatchedDate", "setWatchedDate(Z)V", 0, (byte) 1);
                obj3 = tmeVar;
                uu5Var3.t0(kneVar2);
                objT5 = kneVar2;
            } else {
                z3 = z15;
            }
            sre sreVar3 = new sre(z3, R.string.share_card_screen_watched_date, jw6Var2, z16, (gt5) ((fu5) objT5));
            if (omeVar.t) {
                vke vkeVarC2 = omeVar.c();
                rke rkeVar2 = vkeVarC2 instanceof rke ? (rke) vkeVarC2 : null;
                if (rkeVar2 != null) {
                    Map map2 = ldh.a;
                    if (!ldh.b.contains(rkeVar2.f)) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                } else {
                    z4 = false;
                }
            } else {
                z4 = false;
            }
            jw6 jw6VarI = cs4.I();
            boolean z17 = omeVar.u;
            boolean zI5 = uu5Var3.i(obj3);
            Object objT6 = uu5Var3.T();
            if (zI5 || objT6 == jy1Var) {
                z5 = z17;
                kne kneVar3 = new kne(1, tmeVar, tme.class, "setBackdrop", "setBackdrop(Z)V", 0, (byte) 2);
                obj4 = tmeVar;
                uu5Var3.t0(kneVar3);
                objT6 = kneVar3;
            } else {
                z5 = z17;
                obj4 = obj3;
            }
            sre sreVar4 = new sre(z4, R.string.share_card_screen_backdrop, jw6VarI, z5, (gt5) ((fu5) objT6));
            boolean z18 = omeVar.E;
            jw6 jw6VarE = fcb.E();
            boolean z19 = omeVar.J;
            boolean zI6 = uu5Var3.i(obj4);
            Object objT7 = uu5Var3.T();
            if (zI6 || objT7 == jy1Var) {
                z6 = z18;
                kne kneVar4 = new kne(1, tmeVar, tme.class, "setIdentity", "setIdentity(Z)V", 0, (byte) 3);
                uu5Var3.t0(kneVar4);
                objT7 = kneVar4;
            } else {
                z6 = z18;
            }
            List listO = bn1.O(sreVar, sreVar2, sreVar3, sreVar4, new sre(z6, R.string.share_card_screen_identity, jw6VarE, z19, (gt5) ((fu5) objT7)));
            ArrayList arrayList4 = new ArrayList();
            for (Object obj6 : listO) {
                if (((sre) obj6).a) {
                    arrayList4.add(obj6);
                }
            }
            if (arrayList4.isEmpty()) {
                uu5Var2 = uu5Var3;
                z7 = false;
                z8 = true;
                uu5Var2.i0(1674591380);
                uu5Var2.r(false);
            } else {
                uu5Var3.i0(1674422244);
                z8 = true;
                dq4.a(leg.H0(pr9.q, 16.0f, 0.0f, 2), new ee0(c2, true, new ds()), null, null, 0, 0, ul8.N(2019788887, new k08((Object) arrayList4, obj, (byte) 28), uu5Var3), uu5Var, 1572918, 60);
                uu5Var2 = uu5Var;
                z7 = false;
                uu5Var2.r(false);
            }
            ul8.d((omeVar.p && omeVar.q) ? z8 : z7, null, null, null, null, ul8.N(-1894027946, new ene(omeVar, tmeVar, (byte) 3), uu5Var2), uu5Var2, 196608, 30);
        } else {
            tmeVar = tmeVar;
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new r21(omeVar, tmeVar, et5Var, i, (byte) 1);
        }
    }

    public static final void s(int i, uu5 uu5Var) {
        uu5 uu5Var2;
        long j;
        float f2;
        uu5Var.k0(-527243408);
        if (uu5Var.Y(i & 1, (i & 3) != 2)) {
            boolean zW0 = W0(uu5Var);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarG = dtk.g(ttf.p(pr9Var, 44.0f), khd.b(9.68f));
            if (zW0) {
                j = -4294967296L;
                f2 = 0.08f;
            } else {
                j = -72057594037927936L;
                f2 = 0.05f;
            }
            sr9 sr9VarW = v76.w(sr9VarG, wl2.c(f2, j), qt.e);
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
            uu5Var2 = uu5Var;
            rs6.a(sy1.P(), null, ttf.p(pr9Var, 24.2f), ((pl8) uu5Var.k(sl8.a)).a.s, uu5Var2, 48, 0);
            uu5Var2.r(true);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new r8g(i, (byte) 8);
        }
    }

    public static final void s0(jw6 jw6Var, String str, String str2, boolean z, gt5 gt5Var, boolean z2, uu5 uu5Var, int i) {
        boolean z3;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-2060322420);
        int i2 = i | (uu5Var2.g(jw6Var) ? 4 : 2) | (uu5Var2.g(str) ? 32 : 16) | (uu5Var2.g(str2) ? 256 : 128) | (uu5Var2.h(z) ? 2048 : 1024) | (uu5Var2.i(gt5Var) ? 16384 : 8192) | 196608;
        if (uu5Var2.Y(i2 & 1, (74899 & i2) != 74898)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
            uu5Var2.i0(10088467);
            boolean z4 = ((57344 & i2) == 16384) | ((i2 & 7168) == 2048);
            Object objT = uu5Var2.T();
            if (z4 || objT == a13.a) {
                objT = new sk((byte) 11, gt5Var, z);
                uu5Var2.t0(objT);
            }
            sr9 sr9VarQ = ayc.q(pr9Var, false, null, null, (et5) objT, 15);
            uu5Var2.r(false);
            sr9 sr9VarF0 = leg.F0(h8e.k(sr9VarF.K(sr9VarQ), 1.0f), 16.0f);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarF0);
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
            tl8.P(e00Var, uu5Var2, xhdVarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF1);
            zk4 zk4Var = sl8.a;
            rs6.a(jw6Var, null, ttf.p(pr9Var, 24.0f), ((pl8) uu5Var2.k(zk4Var)).a.s, uu5Var, (i2 & 14) | 48, 0);
            xj7 xj7VarH = fk2.h(pr9Var, 16.0f, uu5Var, 1.0f, true);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var, xj7VarH);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, bo2VarA);
            tl8.P(e00Var2, uu5Var, scbVarM2);
            tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF2);
            r4h.b(str, null, ((pl8) uu5Var.k(zk4Var)).a.q, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.j, uu5Var, (i2 >> 3) & 14, 0, 131066);
            r4h.b(str2, null, ((pl8) uu5Var.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.l, uu5Var, (i2 >> 6) & 14, 0, 131066);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
            ayc.k(uu5Var2, ttf.t(pr9Var, 12.0f));
            lt4.g(z, gt5Var, null, true, uu5Var2, ((i2 >> 9) & 14) | 3072, 4);
            uu5Var2.r(true);
            z3 = true;
        } else {
            uu5Var2.b0();
            z3 = z2;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ice(jw6Var, str, str2, z, gt5Var, z3, i, (byte) 1);
        }
    }

    public static final void t(int i, uu5 uu5Var, boolean z) {
        int i2;
        long jC;
        uu5Var.k0(192891116);
        if ((i & 6) == 0) {
            i2 = (uu5Var.h(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            boolean zW0 = W0(uu5Var);
            if (z) {
                jC = -62572747175231488L;
            } else {
                jC = zW0 ? wl2.c(0.16f, -4294967296L) : wl2.c(0.16f, -72057594037927936L);
            }
            long j = jC;
            zz zzVarA = b00.a(z ? 21.0f : 3.0f, null, "drive-toggle", uu5Var, 384, 10);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarH = b3.h(14.0f, 14.0f, 14.0f, 14.0f, ttf.q(pr9Var, 46.0f, 28.0f));
            dl6 dl6Var = qt.e;
            sr9 sr9VarW = v76.w(sr9VarH, j, dl6Var);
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
            tn1.a(0, uu5Var, v76.w(dtk.g(ttf.p(leg.J0(pr9Var, ((cf4) zzVarA.getValue()).q, 3.0f, 0.0f, 0.0f, 12), 22.0f), khd.a), -4294967296L, dl6Var));
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new kz7(i, z);
        }
    }

    public static final void t0(boe boeVar, boolean z, boolean z2, et5 et5Var, uu5 uu5Var, int i) {
        int i2;
        int i3;
        jw6 jw6VarZ;
        boolean z3;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-90018312);
        if ((i & 6) == 0) {
            i2 = (uu5Var2.e(boeVar.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var2.h(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var2.h(z2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var2.i(et5Var) ? 2048 : 1024;
        }
        if (uu5Var2.Y(i2 & 1, (i2 & 1171) != 1170)) {
            cn2 cn2Var = ((pl8) uu5Var2.k(sl8.a)).a;
            b30 b30VarD0 = g06.f(uu5Var2) ? ayc.d0() : ayc.o0(200, 0, null, 6);
            zz zzVarA = lsf.a(z2 ? cn2Var.a : cn2Var.s, b30VarD0, "tool-tint", uu5Var2, 384, 8);
            zz zzVarA2 = lsf.a(z2 ? wl2.c(0.18f, cn2Var.a) : 0L, b30VarD0, "tool-fill", uu5Var, 384, 8);
            int iOrdinal = boeVar.ordinal();
            if (iOrdinal == 0) {
                i3 = R.string.share_card_screen_tool_style;
            } else if (iOrdinal == 1) {
                i3 = R.string.share_card_screen_tool_content;
            } else {
                if (iOrdinal != 2) {
                    qp3.c();
                    return;
                }
                i3 = z ? R.string.share_card_screen_artwork : R.string.share_card_screen_background;
            }
            String strD0 = ual.d0(i3, uu5Var);
            boolean z4 = ((w04) uu5Var.k(x13.e)).r0() > 1.5f;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarH0 = leg.H0(v76.w(u6e.i0(dtk.g(ttf.c(pr9Var, 1.0f), khd.a), z2, false, new hgd(4), et5Var, 10), ((wl2) zzVarA2.getValue()).a, qt.e), z4 ? 18.0f : 15.0f, 0.0f, 2);
            xhd xhdVarA = uhd.a(new ee0(7.0f, true, new ds()), xe8.E, uu5Var, 54);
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
            int iOrdinal2 = boeVar.ordinal();
            if (iOrdinal2 == 0) {
                jw6VarZ = gk7.z();
            } else if (iOrdinal2 == 1) {
                jw6VarZ = ual.K();
            } else {
                if (iOrdinal2 != 2) {
                    qp3.c();
                    return;
                }
                jw6VarZ = cs4.I();
            }
            uu5Var2 = uu5Var;
            rs6.a(jw6VarZ, z4 ? strD0 : null, ttf.p(pr9Var, 18.0f), ((wl2) zzVarA.getValue()).a, uu5Var2, 0, 0);
            if (z4) {
                z3 = true;
                uu5Var2.i0(-492635282);
            } else {
                uu5Var2.i0(-492718889);
                z3 = true;
                r4h.b(strD0, null, ((wl2) zzVarA.getValue()).a, null, 0L, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, t5h.a(h7e.h0(uu5Var2), 0L, qt.D(14), null, null, 0L, null, 0L, null, null, 0, 16777213), uu5Var, 0, 24576, 114682);
                uu5Var2 = uu5Var;
            }
            uu5Var2.r(false);
            uu5Var2.r(z3);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new g2e(boeVar, z, z2, et5Var, i);
        }
    }

    public static final void u(oi4 oi4Var, boolean z, boolean z2, gt5 gt5Var, et5 et5Var, et5 et5Var2, et5 et5Var3, uu5 uu5Var, int i) {
        gt5Var.getClass();
        et5Var.getClass();
        et5Var2.getClass();
        et5Var3.getClass();
        uu5Var.k0(2108257368);
        int i2 = i | (uu5Var.i(oi4Var) ? 4 : 2) | (uu5Var.h(z) ? 32 : 16) | (uu5Var.h(z2) ? 256 : 128) | (uu5Var.i(gt5Var) ? 2048 : 1024) | (uu5Var.i(et5Var) ? 16384 : 8192) | (uu5Var.i(et5Var2) ? 131072 : 65536) | (uu5Var.i(et5Var3) ? 1048576 : 524288);
        if (uu5Var.Y(i2 & 1, (599187 & i2) != 599186)) {
            qf2.a(et5Var3, null, null, 0L, null, null, null, ul8.N(-1036717007, new wy9(z, oi4Var, z2, gt5Var, et5Var2, et5Var3, et5Var), uu5Var), uu5Var, ((i2 >> 18) & 14) | 12582912, 126);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ms3(oi4Var, z, z2, gt5Var, et5Var, et5Var2, et5Var3, i);
        }
    }

    public static final void u0(v4c v4cVar, gt5 gt5Var, uu5 uu5Var, int i) {
        uu5 uu5Var2;
        v4cVar.getClass();
        gt5Var.getClass();
        uu5Var.k0(-105918653);
        int i2 = (uu5Var.e(v4cVar.ordinal()) ? 4 : 2) | i | (uu5Var.i(gt5Var) ? 32 : 16);
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            uu5Var2 = uu5Var;
            v(uh7.P(), ual.d0(R.string.settings_track_progress_title, uu5Var), H0(v4cVar, uu5Var), ul8.N(2122858768, new b6(v4cVar, gt5Var, (byte) 7), uu5Var), uu5Var2, 3072);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new nge(v4cVar, gt5Var, i, (byte) 3);
        }
    }

    public static final void v(jw6 jw6Var, String str, String str2, cz2 cz2Var, uu5 uu5Var, int i) {
        cz2 cz2Var2;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-1186185240);
        int i2 = i | (uu5Var2.g(jw6Var) ? 4 : 2) | (uu5Var2.g(str) ? 32 : 16) | (uu5Var2.g(str2) ? 256 : 128);
        if (uu5Var2.Y(i2 & 1, (i2 & 1171) != 1170)) {
            Object objT = uu5Var2.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = tl8.B(Boolean.FALSE);
                uu5Var2.t0(objT);
            }
            e4a e4aVar = (e4a) objT;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
            be0 be0Var = jn4.c;
            pg1 pg1Var = xe8.G;
            bo2 bo2VarA = zn2.a(be0Var, pg1Var, uu5Var2, 0);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarF);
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
            sr9 sr9VarF2 = ttf.f(pr9Var, 1.0f);
            Object objT2 = uu5Var2.T();
            if (objT2 == jy1Var) {
                objT2 = new atd(e4aVar, (byte) 20);
                uu5Var2.t0(objT2);
            }
            sr9 sr9VarF1 = leg.F0(ayc.q(sr9VarF2, false, null, null, (et5) objT2, 15), 16.0f);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF3 = v7h.f0(uu5Var2, sr9VarF1);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, xhdVarA);
            tl8.P(e00Var2, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF3);
            zk4 zk4Var = sl8.a;
            rs6.a(jw6Var, null, ttf.p(pr9Var, 24.0f), ((pl8) uu5Var2.k(zk4Var)).a.s, uu5Var2, (i2 & 14) | 48, 0);
            xj7 xj7VarH = fk2.h(pr9Var, 16.0f, uu5Var2, 1.0f, true);
            bo2 bo2VarA2 = zn2.a(be0Var, pg1Var, uu5Var2, 0);
            int iHashCode3 = Long.hashCode(uu5Var2.U);
            scb scbVarM3 = uu5Var2.m();
            sr9 sr9VarF4 = v7h.f0(uu5Var2, xj7VarH);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, bo2VarA2);
            tl8.P(e00Var2, uu5Var2, scbVarM3);
            tb2.x(iHashCode3, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF4);
            r4h.b(str, null, ((pl8) uu5Var2.k(zk4Var)).a.q, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.j, uu5Var, (i2 >> 3) & 14, 0, 131066);
            r4h.b(str2, null, ((hc2) uu5Var.k(p6h.g)).i, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.l, uu5Var, (i2 >> 6) & 14, 0, 131066);
            uu5Var.r(true);
            rs6.a(gq4.R(), null, J0(ttf.p(pr9Var, 24.0f), ((Boolean) e4aVar.getValue()).booleanValue(), uu5Var), ((pl8) uu5Var.k(zk4Var)).a.s, uu5Var, 48, 0);
            uu5Var.r(true);
            cz2Var2 = cz2Var;
            ul8.f(((Boolean) e4aVar.getValue()).booleanValue(), null, qr4.d(null, 15).a(qr4.f(ayc.o0(200, 0, null, 6), 0.0f, 2)), qr4.m(null, 15).a(qr4.g(ayc.o0(120, 0, et9.a, 2), 0.0f, 2)), null, ul8.N(824855734, new dn4(cz2Var2, e4aVar, (byte) 1), uu5Var), uu5Var, 1572870, 18);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
        } else {
            cz2Var2 = cz2Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ied((byte) 6, i, (Object) jw6Var, (Object) str, (Object) str2, (Object) cz2Var2);
        }
    }

    public static final void v0(mx6 mx6Var, n15 n15Var, xs9 xs9Var, gt5 gt5Var, t8g t8gVar, l8g l8gVar, uu5 uu5Var, int i) {
        Object next;
        uu5 uu5Var2 = uu5Var;
        mx6Var.getClass();
        gt5Var.getClass();
        t8gVar.getClass();
        l8gVar.getClass();
        uu5Var2.k0(-901899759);
        int i2 = i | (uu5Var2.i(mx6Var) ? 4 : 2) | (uu5Var2.g(n15Var) ? 32 : 16) | (uu5Var2.e(xs9Var.ordinal()) ? 256 : 128) | (uu5Var2.i(gt5Var) ? 2048 : 1024) | (uu5Var2.g(t8gVar) ? 16384 : 8192) | (uu5Var2.g(l8gVar) ? 131072 : 65536);
        if (uu5Var2.Y(i2 & 1, (74899 & i2) != 74898)) {
            Iterator<E> it = mx6Var.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                int i3 = ((lgb) next).a;
                Integer num = n15Var.a;
                if (num != null && i3 == num.intValue()) {
                    break;
                }
            }
            lgb lgbVar = (lgb) next;
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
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
            tl8.P(akd.y, uu5Var2, bo2VarA);
            tl8.P(akd.x, uu5Var2, scbVarM);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF0);
            s1b s1bVarL = leg.L(2, 16.0f);
            ee0 ee0Var = new ee0(12.0f, true, new ds());
            boolean zI = uu5Var2.i(mx6Var) | ((i2 & 112) == 32) | ((i2 & 896) == 256) | ((i2 & 7168) == 2048) | ((i2 & 57344) == 16384);
            Object objT = uu5Var2.T();
            if (zI || objT == a13.a) {
                objT = new p9((Object) mx6Var, (Object) n15Var, (Object) xs9Var, (Object) gt5Var, (Object) t8gVar, (byte) 21);
                uu5Var2.t0(objT);
            }
            gk7.d(null, null, s1bVarL, ee0Var, null, null, false, null, null, (gt5) objT, uu5Var, 0, 0, 1003);
            uu5Var2 = uu5Var;
            ul8.f(lgbVar != null, null, qr4.d(ayc.e0(1.0f, 400.0f, null, 4), 14), qr4.m(ayc.e0(1.0f, 400.0f, null, 4), 14), null, ul8.N(1461971587, new dne(lgbVar, n15Var, l8gVar, (byte) 7), uu5Var2), uu5Var2, 1572870, 18);
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new pg0(mx6Var, (Object) n15Var, (Object) xs9Var, (Object) gt5Var, (Object) t8gVar, (Object) l8gVar, i, (byte) 27);
        }
    }

    public static final void w(int i, cz2 cz2Var, uu5 uu5Var, int i2) {
        int i3;
        uu5 uu5Var2;
        uu5Var.k0(-959793469);
        if ((i2 & 6) == 0) {
            i3 = (uu5Var.e(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (uu5Var.Y(i3 & 1, (i3 & 19) != 18)) {
            uu5Var2 = uu5Var;
            qt.a(null, null, ul8.N(-1178180307, new ln7(i, cz2Var), uu5Var), uu5Var2, 3072, 7);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new iw4(i, cz2Var, i2);
        }
    }

    public static final Float w0(int i, int i2) {
        if (i2 > 0) {
            return Float.valueOf(zsk.t(i / i2, 0.0f, 1.0f));
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x006d  */
    /* JADX WARN: Code duplicated, block: B:39:0x006f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0078  */
    /* JADX WARN: Code duplicated, block: B:44:0x007c  */
    /* JADX WARN: Code duplicated, block: B:45:0x007e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0089  */
    /* JADX WARN: Code duplicated, block: B:49:0x008b  */
    /* JADX WARN: Code duplicated, block: B:52:0x0090  */
    /* JADX WARN: Code duplicated, block: B:53:0x0092  */
    /* JADX WARN: Code duplicated, block: B:58:0x009e  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:65:0x0133  */
    /* JADX WARN: Code duplicated, block: B:66:0x0147  */
    /* JADX WARN: Code duplicated, block: B:68:0x018b  */
    /* JADX WARN: Code duplicated, block: B:71:0x0195  */
    /* JADX WARN: Code duplicated, block: B:73:? A[RETURN, SYNTHETIC] */
    public static final void x(String str, boolean z, gt5 gt5Var, sr9 sr9Var, uu5 uu5Var, int i, int i2) {
        int i3;
        sr9 sr9Var2;
        int i4;
        boolean z2;
        sr9 sr9Var3;
        f0d f0dVarW;
        pr9 pr9Var;
        sr9 sr9Var4;
        boolean z3;
        boolean z4;
        boolean z5;
        Object objT;
        zk4 zk4Var;
        long j;
        uu5 uu5Var2 = uu5Var;
        str.getClass();
        gt5Var.getClass();
        uu5Var2.k0(-1614601993);
        if ((i & 6) == 0) {
            i3 = (uu5Var2.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= uu5Var2.h(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= uu5Var2.i(gt5Var) ? 256 : 128;
        }
        int i5 = i2 & 8;
        if (i5 == 0) {
            if ((i & 3072) == 0) {
                sr9Var2 = sr9Var;
                i3 |= uu5Var2.g(sr9Var2) ? 2048 : 1024;
            }
            i4 = i3;
            if ((i4 & 1171) != 1170) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (uu5Var2.Y(i4 & 1, z2)) {
                pr9Var = pr9.q;
                if (i5 != 0) {
                    sr9Var4 = pr9Var;
                } else {
                    sr9Var4 = sr9Var2;
                }
                sr9 sr9VarH = b3.h(12.0f, 12.0f, 12.0f, 12.0f, sr9Var4);
                if ((i4 & 896) == 256) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if ((i4 & 112) == 32) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = z3 | z4;
                objT = uu5Var2.T();
                if (z5 || objT == a13.a) {
                    objT = new sk((byte) 10, gt5Var, z);
                    uu5Var2.t0(objT);
                }
                sr9 sr9VarH0 = leg.H0(ayc.q(sr9VarH, false, null, null, (et5) objT, 15), 0.0f, 8.0f, 1);
                xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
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
                tl8.P(akd.y, uu5Var2, xhdVarA);
                tl8.P(akd.x, uu5Var2, scbVarM);
                tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
                tl8.K(uu5Var2);
                tl8.P(akd.w, uu5Var2, sr9VarF0);
                int i6 = i4 >> 3;
                hoe.s(z, gt5Var, ttf.h(pr9Var, 20.0f), false, null, uu5Var2, (i6 & 14) | 384 | (i6 & 112), 120);
                ayc.k(uu5Var2, ttf.t(pr9Var, 8.0f));
                zk4Var = sl8.a;
                t5h t5hVar = ((pl8) uu5Var2.k(zk4Var)).b.k;
                if (z) {
                    uu5Var2.i0(-2120733490);
                    j = ((pl8) uu5Var2.k(zk4Var)).a.a;
                    uu5Var2.r(false);
                } else {
                    uu5Var2.i0(-2120662996);
                    j = ((pl8) uu5Var2.k(zk4Var)).a.q;
                    uu5Var2.r(false);
                }
                r4h.b(str, null, j, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var, i4 & 14, 0, 131066);
                uu5Var2 = uu5Var;
                uu5Var2.r(true);
                sr9Var3 = sr9Var4;
            } else {
                uu5Var2.b0();
                sr9Var3 = sr9Var2;
            }
            f0dVarW = uu5Var2.w();
            if (f0dVarW != null) {
                f0dVarW.d = new xge(str, z, gt5Var, sr9Var3, i, i2);
            }
        }
        i3 |= 3072;
        sr9Var2 = sr9Var;
        i4 = i3;
        if ((i4 & 1171) != 1170) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (uu5Var2.Y(i4 & 1, z2)) {
            pr9Var = pr9.q;
            if (i5 != 0) {
                sr9Var4 = pr9Var;
            } else {
                sr9Var4 = sr9Var2;
            }
            sr9 sr9VarH2 = b3.h(12.0f, 12.0f, 12.0f, 12.0f, sr9Var4);
            if ((i4 & 896) == 256) {
                z3 = true;
            } else {
                z3 = false;
            }
            if ((i4 & 112) == 32) {
                z4 = true;
            } else {
                z4 = false;
            }
            z5 = z3 | z4;
            objT = uu5Var2.T();
            if (z5) {
                objT = new sk((byte) 10, gt5Var, z);
                uu5Var2.t0(objT);
            } else {
                objT = new sk((byte) 10, gt5Var, z);
                uu5Var2.t0(objT);
            }
            sr9 sr9VarH1 = leg.H0(ayc.q(sr9VarH2, false, null, null, (et5) objT, 15), 0.0f, 8.0f, 1);
            xhd xhdVarA2 = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarH1);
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
            int i7 = i4 >> 3;
            hoe.s(z, gt5Var, ttf.h(pr9Var, 20.0f), false, null, uu5Var2, (i7 & 14) | 384 | (i7 & 112), 120);
            ayc.k(uu5Var2, ttf.t(pr9Var, 8.0f));
            zk4Var = sl8.a;
            t5h t5hVar2 = ((pl8) uu5Var2.k(zk4Var)).b.k;
            if (z) {
                uu5Var2.i0(-2120733490);
                j = ((pl8) uu5Var2.k(zk4Var)).a.a;
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(-2120662996);
                j = ((pl8) uu5Var2.k(zk4Var)).a.q;
                uu5Var2.r(false);
            }
            r4h.b(str, null, j, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar2, uu5Var, i4 & 14, 0, 131066);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
            sr9Var3 = sr9Var4;
        } else {
            uu5Var2.b0();
            sr9Var3 = sr9Var2;
        }
        f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new xge(str, z, gt5Var, sr9Var3, i, i2);
        }
    }

    public static final int x0(int i, int i2) {
        Float fW0 = w0(i, i2);
        if (fW0 == null) {
            return 0;
        }
        int iR = ul8.R(fW0.floatValue() * 100.0f);
        return (1 > i || i >= i2) ? iR : zsk.u(iR, 1, 99);
    }

    public static final void y(boolean z, gt5 gt5Var, uu5 uu5Var, int i) {
        boolean z2;
        gt5 gt5Var2;
        uu5 uu5Var2;
        gt5Var.getClass();
        uu5Var.k0(1098717241);
        int i2 = (uu5Var.h(z) ? 4 : 2) | i | (uu5Var.i(gt5Var) ? 32 : 16);
        byte b2 = 9;
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            z2 = z;
            gt5Var2 = gt5Var;
            uu5Var2 = uu5Var;
            s0(nsh.j(), ual.d0(R.string.settings_hide_caught_up, uu5Var), ual.d0(R.string.settings_hide_caught_up_summary, uu5Var), z2, gt5Var2, false, uu5Var2, (i2 << 9) & 64512);
        } else {
            z2 = z;
            gt5Var2 = gt5Var;
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new uh(z2, gt5Var2, i, b2);
        }
    }

    public static final long y0() {
        return Thread.currentThread().getId();
    }

    public static final void z(gce gceVar, do7 do7Var, et5 et5Var, uu5 uu5Var, int i) {
        uu5Var.k0(878187114);
        int i2 = (uu5Var.e(gceVar == null ? -1 : gceVar.ordinal()) ? 4 : 2) | i | (uu5Var.g(do7Var) ? 32 : 16);
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            boolean z = ((i2 & 14) == 4) | ((i2 & 112) == 32);
            Object objT = uu5Var.T();
            if (z || objT == a13.a) {
                objT = new bm1(gceVar, do7Var, et5Var, (ja3) null);
                uu5Var.t0(objT);
            }
            jn4.h((ut5) objT, uu5Var, gceVar);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new hed((Object) gceVar, (Object) do7Var, (Object) et5Var, i, (byte) 7);
        }
    }

    public static final boolean z0(String str, String str2) {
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
}
