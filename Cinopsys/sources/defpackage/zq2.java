package defpackage;

import com.cinopsys.movieshows.R;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zq2 {
    public static final Set a = ze0.f1(new String[]{"trakt", "simkl", "mdblist"});

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:29:0x004f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    /* JADX WARN: Code duplicated, block: B:33:0x005a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x005c  */
    /* JADX WARN: Code duplicated, block: B:35:0x005f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0063  */
    /* JADX WARN: Code duplicated, block: B:38:0x0066  */
    /* JADX WARN: Code duplicated, block: B:68:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:79:0x019a  */
    /* JADX WARN: Code duplicated, block: B:82:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:85:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:86:0x01be A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:87:? A[RETURN, SYNTHETIC] */
    public static final void a(float f, final int i, final int i2, uu5 uu5Var, sr9 sr9Var, final String str) {
        float f2;
        boolean z;
        final sr9 sr9Var2;
        final float f3;
        f0d f0dVarW;
        ut5 ut5Var;
        Integer numValueOf;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(1315063925);
        int i3 = (uu5Var2.g(str) ? 4 : 2) | i;
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= uu5Var.g(sr9Var) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 == 0) {
            if ((i & 384) == 0) {
                f2 = f;
                i3 |= uu5Var2.d(f2) ? 256 : 128;
            }
            if ((i3 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var2.Y(i3 & 1, z)) {
                if (i4 != 0) {
                    sr9Var2 = pr9.q;
                } else {
                    sr9Var2 = sr9Var;
                }
                if (i5 != 0) {
                    f3 = 14.0f;
                } else {
                    f3 = f2;
                }
                if (str != null || xcg.X0(str)) {
                    f0dVarW = uu5Var2.w();
                    if (f0dVarW == null) {
                        return;
                    }
                    final byte b = 0;
                    ut5Var = new ut5() { // from class: yq2
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            byte b2 = b;
                            woi woiVar = woi.a;
                            short s = i;
                            switch (b2) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iK = nal.K(s | 1);
                                    zq2.a(f3, iK, i2, (uu5) obj, sr9Var2, str);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iK2 = nal.K(s | 1);
                                    zq2.a(f3, iK2, i2, (uu5) obj, sr9Var2, str);
                                    break;
                            }
                            return woiVar;
                        }
                    };
                } else {
                    Locale locale = Locale.ROOT;
                    locale.getClass();
                    String lowerCase = str.toLowerCase(locale);
                    lowerCase.getClass();
                    switch (lowerCase) {
                        case "tvtime":
                            numValueOf = Integer.valueOf(R.drawable.ic_tvtime);
                            break;
                        case "imdb":
                            numValueOf = Integer.valueOf(R.drawable.ic_imdb);
                            break;
                        case "tmdb":
                            numValueOf = Integer.valueOf(R.drawable.ic_tmdb);
                            break;
                        case "simkl":
                            numValueOf = Integer.valueOf(R.drawable.ic_simkl_brand_square);
                            break;
                        case "trakt":
                            numValueOf = Integer.valueOf(R.drawable.ic_trakt_icon_red);
                            break;
                        case "mdblist":
                            numValueOf = Integer.valueOf(R.drawable.ic_mdblist_brand_square);
                            break;
                        case "wetrakr":
                            numValueOf = Integer.valueOf(R.drawable.ic_wetrakr_brand_square);
                            break;
                        case "letterboxd":
                            numValueOf = Integer.valueOf(R.drawable.ic_letterboxd);
                            break;
                        default:
                            numValueOf = null;
                            break;
                    }
                    if (numValueOf != null) {
                        uu5Var2.i0(-1622090623);
                        String lowerCase2 = str.toLowerCase(locale);
                        lowerCase2.getClass();
                        dq4.d(ck7.O(numValueOf.intValue(), 0, uu5Var2), str, dtk.g(ttf.p(sr9Var2, f3), a.contains(lowerCase2) ? khd.b((0.22f * f3) + 0.0f) : khd.a), null, null, 0.0f, null, uu5Var2, 8 | ((i3 << 3) & 112), 120);
                        uu5Var2.r(false);
                    } else {
                        uu5Var2.i0(-1621770796);
                        gjg.a(sr9Var2, khd.a, wl2.c(0.08f, ((pl8) uu5Var2.k(sl8.a)).a.q), 0L, 0.0f, 0.0f, null, ul8.N(113168127, new yk(str, (byte) 7), uu5Var2), uu5Var, ((i3 >> 3) & 14) | 12582912, 120);
                        uu5Var2 = uu5Var;
                        uu5Var2.r(false);
                    }
                }
                f0dVarW.d = ut5Var;
            }
            uu5Var2.b0();
            sr9Var2 = sr9Var;
            f3 = f2;
            f0dVarW = uu5Var2.w();
            if (f0dVarW != null) {
                final byte b2 = 1;
                ut5Var = new ut5() { // from class: yq2
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        byte b3 = b2;
                        woi woiVar = woi.a;
                        short s = i;
                        switch (b3) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iK = nal.K(s | 1);
                                zq2.a(f3, iK, i2, (uu5) obj, sr9Var2, str);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iK2 = nal.K(s | 1);
                                zq2.a(f3, iK2, i2, (uu5) obj, sr9Var2, str);
                                break;
                        }
                        return woiVar;
                    }
                };
                f0dVarW.d = ut5Var;
            }
        }
        i3 |= 384;
        f2 = f;
        if ((i3 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (uu5Var2.Y(i3 & 1, z)) {
            if (i4 != 0) {
                sr9Var2 = pr9.q;
            } else {
                sr9Var2 = sr9Var;
            }
            if (i5 != 0) {
                f3 = 14.0f;
            } else {
                f3 = f2;
            }
            if (str != null) {
            }
            f0dVarW = uu5Var2.w();
            if (f0dVarW == null) {
                final byte b3 = 0;
                ut5Var = new ut5() { // from class: yq2
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        byte b4 = b3;
                        woi woiVar = woi.a;
                        short s = i;
                        switch (b4) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iK = nal.K(s | 1);
                                zq2.a(f3, iK, i2, (uu5) obj, sr9Var2, str);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iK2 = nal.K(s | 1);
                                zq2.a(f3, iK2, i2, (uu5) obj, sr9Var2, str);
                                break;
                        }
                        return woiVar;
                    }
                };
                f0dVarW.d = ut5Var;
            }
            return;
        }
        uu5Var2.b0();
        sr9Var2 = sr9Var;
        f3 = f2;
        f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            final byte b4 = 1;
            ut5Var = new ut5() { // from class: yq2
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    byte b5 = b4;
                    woi woiVar = woi.a;
                    short s = i;
                    switch (b5) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iK = nal.K(s | 1);
                            zq2.a(f3, iK, i2, (uu5) obj, sr9Var2, str);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iK2 = nal.K(s | 1);
                            zq2.a(f3, iK2, i2, (uu5) obj, sr9Var2, str);
                            break;
                    }
                    return woiVar;
                }
            };
            f0dVarW.d = ut5Var;
        }
    }
}
